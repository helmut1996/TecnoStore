package com.example.tecnostore.ui.component

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore

@Composable
fun BannerView(modifier: Modifier) {
    var bannerList by remember {
        mutableStateOf<List<String>>(emptyList())
    }
        LaunchedEffect(Unit) {
            Firebase.firestore.collection("data")
                .document("banners")
                .get().addOnCompleteListener {
                    bannerList = it.result.get("urls") as List<String>
                }
        }

            Column(
                modifier = modifier
            ) {
                val pagerState = rememberPagerState(0) {
                    bannerList.size
                }
                HorizontalPager(
                    state = pagerState,
                    pageSpacing = 24.dp
                ) {
                    AsyncImage(
                        model = bannerList[it],
                        contentDescription = "banner image",
                        modifier = Modifier.size(150.dp)
                    )
                }
            }
        }
