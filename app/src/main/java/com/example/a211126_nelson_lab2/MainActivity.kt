package com.example.a211126_nelson_lab2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.QrCodeScanner
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.a211126_nelson_lab2.ui.theme.A211126_Nelson_Lab2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            A211126_Nelson_Lab2Theme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    bottomBar = { BottomNavBar() }
                ) {padding ->
                    EcoBuyApp(padding)
                }
            }
        }
    }
}
@Composable
fun EcoBuyApp(padding: PaddingValues){
    var userName by remember { mutableStateOf("") }
    var isVerified by remember { mutableStateOf(false) }
    var searchText by remember { mutableStateOf("") }
    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        Image(
            painter = painterResource(id = R.drawable.ecobuymodel),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        // Overlay
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.3f))
        )
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ){
            Text(
                text = if (isVerified) "${userName}'s EcoBuy" else "EcoBuy",
                color = Color.White,
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 16.dp)
            )
            SearchSection(
                searchText = searchText,
                onSearchChange = { searchText = it },
                userName = userName,
                onNameChange = { userName = it },
                isVerified = isVerified,
                onVerify = { isVerified = true }
            )
            Spacer(modifier = Modifier.height(16.dp))

            ProductList(searchText)
        }
    }
}

@Composable
fun SearchSection(
    searchText: String,
    onSearchChange: (String) -> Unit,
    userName: String,
    onNameChange: (String) -> Unit,
    isVerified: Boolean,
    onVerify: () -> Unit
) {

    var selectedCategory by remember { mutableStateOf("") }

    Column(modifier = Modifier.padding(16.dp)) {

        if (!isVerified) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {

                TextField(
                    value = userName,
                    onValueChange = onNameChange,
                    label = { Text("Enter Name") },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp),
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.Person,
                            contentDescription = "Name Icon"
                        )
                    }
                )

                Spacer(modifier = Modifier.width(8.dp))

                TextButton(
                    onClick = { onVerify() },
                    enabled = userName.isNotBlank(),
                    modifier = Modifier
                        .background(
                            if (userName.isNotBlank()) Color(0xFF4CAF50) else Color.Gray,
                            shape = RoundedCornerShape(8.dp)
                        )
                        .padding(horizontal = 12.dp)
                ) {
                    Text("Verify", color = Color.White)
                }
            }

        }
        Spacer(modifier = Modifier.height(16.dp))

        TextField(
            value = searchText,
            onValueChange = onSearchChange,
            label = { Text("Search Product") },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = "Search Icon"
                )
            }
        )

        Spacer(modifier = Modifier.height(8.dp))

        Column(modifier = Modifier.padding(16.dp)) {

            var isClicked by remember { mutableStateOf(false) }
            val buttonColor = if (isClicked) Color(0xFF1B5E20) else Color(0xFF4CAF50)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFF4CAF50), shape = RoundedCornerShape(8.dp))
            ) {
                TextButton(
                    onClick = { isClicked = !isClicked },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "Browse by category",
                        color = Color.White,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // 🔹 SHOW SELECTED CATEGORY (dynamic UI)
        if (selectedCategory.isNotEmpty()) {
            Text(
                text = "Selected: $selectedCategory",
                color = Color.White
            )
        }
    }
}

data class EcoProduct(
    val name: String,
    val category: String
)

val ecoProducts = listOf(
    EcoProduct("Bamboo Toothbrush", "Personal Care"),
    EcoProduct("Reusable Straw Set", "Kitchen"),
    EcoProduct("Eco Tote Bag", "Lifestyle"),
    EcoProduct("Organic Soap", "Personal Care"),
    EcoProduct("Glass Water Bottle", "Lifestyle")
)

@Composable
fun ProductItem(product: EcoProduct) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(5.dp)
            .background(
                Color.White.copy(alpha = 0.9f),
                shape = RoundedCornerShape(12.dp)
            )
            .padding(12.dp)
    ) {
        Text(text = product.name, color = Color.Black)
        Text(text = product.category, color = Color.Gray)
    }
}

@Composable
fun ProductList(searchText: String) {

    val filteredList = if (searchText.isBlank()) {
        ecoProducts
    } else {
        ecoProducts.filter {
            it.name.contains(searchText, ignoreCase = true)
        }
    }

    LazyColumn(
        contentPadding = PaddingValues(16.dp)
    ) {
        items(filteredList) { product ->
            ProductItem(product)
        }
    }
}

@Composable
fun BottomNavBar() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFF2E7D32))
            .padding(vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {

        BottomItem(Icons.Default.Home, "")
        BottomItem(Icons.Default.Favorite, "")
        BottomItem(Icons.Default.QrCodeScanner, "")
        BottomItem(Icons.Default.Notifications, "")
        BottomItem(Icons.Default.Person, "")

    }
}

@Composable
fun BottomItem(icon: ImageVector, label: String) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = Color.White
        )
        Text(
            text = label,
            color = Color.White,
            fontSize = 12.sp
        )
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    A211126_Nelson_Lab2Theme {

    }
}