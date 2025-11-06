@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.tecnostore.ui.home

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import com.example.tecnostore.navigation.NavItem
import com.example.tecnostore.ui.pages.CartPages
import com.example.tecnostore.ui.pages.FavoritePages
import com.example.tecnostore.ui.pages.HomePages
import com.example.tecnostore.ui.pages.ProfilePages

@Composable
fun HomeScreen(modifier: Modifier = Modifier, navController: NavHostController){
//

    val navItemList = listOf(
        NavItem("Home", Icons.Default.Home),
        NavItem("Favorite", Icons.Default.Favorite),
        NavItem("cart", Icons.Default.ShoppingCart),
        NavItem("Profile", Icons.Default.Person),
    )
    var selectedIndex by remember {
        mutableIntStateOf(0)
    }

    Scaffold(
        bottomBar = {
            NavigationBar {
                navItemList.forEachIndexed { index, item ->
                    NavigationBarItem(
                        selected = index == selectedIndex,
                        onClick = {selectedIndex = index},
                        icon = {
                            Icon(imageVector=item.icon, contentDescription = item.label)
                        },
                        label = {
                            Text(text = item.label)
                        }

                    )
                }
            }
        }
    ) {
        ContentScreen(modifier=Modifier.padding(it),selectedIndex)
    }



}

@Composable
fun ContentScreen(modifier: Modifier = Modifier,selectedIndex: Int) {
  when(selectedIndex){
      0 -> HomePages(modifier)
      1 -> FavoritePages(modifier)
      2 -> CartPages(modifier)
      3 -> ProfilePages(modifier)
  }
}