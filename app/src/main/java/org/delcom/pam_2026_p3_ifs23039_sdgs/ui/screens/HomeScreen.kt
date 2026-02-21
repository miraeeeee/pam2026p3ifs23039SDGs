package org.delcom.pam_2026_p3_ifs23039_sdgs.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import org.delcom.pam_2026_p3_ifs23039_sdgs.ui.components.BottomNavComponent
import org.delcom.pam_2026_p3_ifs23039_sdgs.ui.components.TopAppBarComponent

@Composable
fun HomeScreen(
    navController: NavHostController
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {

        TopAppBarComponent(
            navController = navController,
            title = "SDGs Goals",
            showBackButton = false
        )

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier
                .weight(1f)
                .padding(8.dp)
        ) {

            items(getSDGsList()) { item ->

                Card(
                    modifier = Modifier
                        .padding(8.dp)
                        .fillMaxWidth()
                        .height(120.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = item.color
                    )
                ) {

                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = androidx.compose.ui.Alignment.Center
                    ) {

                        Text(
                            text = item.name,
                            color = Color.White,
                            textAlign = TextAlign.Center,
                            style = MaterialTheme.typography.bodyLarge,
                            modifier = Modifier.padding(8.dp)
                        )

                    }

                }

            }

        }

        BottomNavComponent(navController)

    }

}

data class SDGs(
    val name: String,
    val color: Color
)

fun getSDGsList(): List<SDGs> {

    return listOf(

        SDGs("No Poverty", Color(0xFFE5243B)),
        SDGs("Zero Hunger", Color(0xFFDDA63A)),
        SDGs("Good Health", Color(0xFF4C9F38)),
        SDGs("Quality Education", Color(0xFFC5192D)),
        SDGs("Gender Equality", Color(0xFFFF3A21)),
        SDGs("Clean Water", Color(0xFF26BDE2)),
        SDGs("Clean Energy", Color(0xFFFCC30B)),
        SDGs("Decent Work", Color(0xFFA21942)),
        SDGs("Industry Innovation", Color(0xFFFD6925)),
        SDGs("Reduced Inequality", Color(0xFFDD1367)),
        SDGs("Sustainable Cities", Color(0xFFFD9D24)),
        SDGs("Responsible Consumption", Color(0xFFBF8B2E)),
        SDGs("Climate Action", Color(0xFF3F7E44)),
        SDGs("Life Below Water", Color(0xFF0A97D9)),
        SDGs("Life on Land", Color(0xFF56C02B)),
        SDGs("Peace & Justice", Color(0xFF00689D)),
        SDGs("Partnership", Color(0xFF19486A))

    )

}
