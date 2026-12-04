package com.example.p10.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.p10.modeldata.DetailSiswa
import com.example.p10.modeldata.UIStateSiswa
import com.example.p10.modeldata.toDataSiswa
import com.example.p10.repositori.RepositoryDataSiswa
import retrofit2.HttpException
import retrofit2.Response
import java.io.IOException

class EntryViewModel(private val repositoryDataSiswa: RepositoryDataSiswa) : ViewModel() {
    var uiStateSiswa by mutableStateOf(UIStateSiswa())
        private set

    private fun validasiInput(uiState: DetailSiswa = uiStateSiswa.detailSiswa): Boolean {
        return with(uiState) {
            nama.isNotBlank() && alamat.isNotBlank() && telpon.isNotBlank()
        }
    }

    fun updateUiState(detailSiswa: DetailSiswa) {
        uiStateSiswa = UIStateSiswa(
            detailSiswa = detailSiswa,
            isEntryValid = validasiInput(detailSiswa)
        )
    }

    suspend fun addSiswa(): Boolean {
        if (!validasiInput()) return false
        return try {
            val sip: Response<Void> = repositoryDataSiswa.postDataSiswa(
                uiStateSiswa.detailSiswa.toDataSiswa()
            )
            if (sip.isSuccessful) {
                println("Sukses Tambah Data: ${sip.message()}")
                true
            } else {
                println("Gagal tambah data: ${sip.code()} ${sip.errorBody()?.string()}")
                false
            }
        } catch (e: IOException) {
            println("Error jaringan saat tambah data: ${e.message}")
            false
        } catch (e: HttpException) {
            println("Error HTTP saat tambah data: ${e.message}")
            false
        }
    }
}