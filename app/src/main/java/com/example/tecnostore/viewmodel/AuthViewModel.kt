package com.example.tecnostore.viewmodel

import android.R
import androidx.lifecycle.ViewModel
import com.example.tecnostore.model.UserModel
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import com.google.firebase.firestore.firestore

class AuthViewModel: ViewModel() {

    private val auth = Firebase.auth
    private val firestore = Firebase.firestore


    fun login(email: String,password: String, onResult:(Boolean, String?) -> Unit){
        auth.signInWithEmailAndPassword(email,password)
            .addOnCompleteListener {
                if (it.isSuccessful){
                    onResult(true,null)
                } else{
                    it.exception?.localizedMessage?.let { p2 -> onResult(false,p2) }
                }
        }
    }

    fun signup(email: String,name:String,lastname: String,password: String, onResult : (Boolean, String?)->Unit){
            auth.createUserWithEmailAndPassword(email,password)
                .addOnCompleteListener {
                    if (it.isSuccessful){
                        val userModel = UserModel(name,lastname,email)
                        firestore.collection("users").document()
                            .set(userModel)
                            .addOnCompleteListener { dbTask ->
                                if (dbTask.isSuccessful){
                                    onResult(true,null)
                                }else {
                                    onResult(false,"Error al insertar registro")
                                 }
                            }

                    }else{
                        it.exception?.localizedMessage?.let { p2 -> onResult(false,p2) }
                    }
                }
    }

}