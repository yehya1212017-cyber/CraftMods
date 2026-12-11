package com.craftmods.app

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Green = Color(0xFF76E344)
private val Background = Color(0xFF101510)
private val Card = Color(0xFF1B241C)

data class ModItem(
    val id: Int,
    val titleEn: String,
    val titleAr: String,
    val game: String,
    val category: String,
    val descriptionEn: String,
    val descriptionAr: String,
    val url: String
)

private val sampleMods = listOf(
    ModItem(1, "Better Animals", "حيوانات أفضل", "Bedrock", "Animals",
        "Discover enhanced animal models and animations.",
        "اكتشف نماذج ورسوم متحركة محسّنة للحيوانات.",
        "https://www.curseforge.com/minecraft-bedrock"),
    ModItem(2, "Adventure Tools", "أدوات المغامرة", "Java", "Tools",
        "A collection of useful adventure tools.",
        "مجموعة من أدوات المغامرات المفيدة.",
        "https://www.curseforge.com/minecraft"),
    ModItem(3, "Cozy Furniture", "أثاث مريح", "Bedrock", "Furniture",
        "Give your builds a warmer, more detailed look.",
        "أضف لمبانيك مظهراً أكثر دفئاً وتفصيلاً.",
        "https://mcpedl.com/"),
    ModItem(4, "Visual Enhancements", "تحسينات بصرية", "Java", "Shaders",
        "Explore visual enhancements for supported setups.",
        "استكشف تحسينات بصرية للأجهزة والإصدارات المدعومة.",
        "https://www.curseforge.com/minecraft")
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { CraftModsApp() }
    }
}

@Composable
fun CraftModsApp() {
    var arabic by remember { mutableStateOf(false) }
    var tab by remember { mutableStateOf("home") }
    var query by remember { mutableStateOf("") }
    var selectedGame by remember { mutableStateOf("All") }
    val favorites = remember { mutableStateListOf<Int>() }

    val visibleMods = sampleMods.filter { mod ->
        val name = if (arabic) mod.titleAr else mod.titleEn
        val matchesQuery = name.contains(query, ignoreCase = true) ||
            mod.category.contains(query, ignoreCase = true)
        val matchesGame = selectedGame == "All" || mod.game == selectedGame
        val matchesTab = tab != "favorites" || favorites.contains(mod.id)
        matchesQuery && matchesGame && matchesTab
    }

    MaterialTheme(colorScheme = darkColorScheme(
        primary = Green,
        background = Background,
        surface = Card,
        onPrimary = Color.Black,
        onBackground = Color.White,
        onSurface = Color.White
    )) {
        Scaffold(
            containerColor = Background,
            bottomBar = {
                NavigationBar(containerColor = Card, contentColor = Green) {
                    NavigationBarItem(
                        selected = tab == "home",
                        onClick = { tab = "home" },
                        icon = { Icon(Icons.Default.Home, null) },
                        label = { Text(if (arabic) "الرئيسية" else "Home") }
                    )
                    NavigationBarItem(
                        selected = tab == "explore",
                        onClick = { tab = "explore" },
                        icon = { Icon(Icons.Default.Search, null) },
                        label = { Text(if (arabic) "استكشاف" else "Explore") }
                    )
                    NavigationBarItem(
                        selected = tab == "favorites",
                        onClick = { tab = "favorites" },
                        icon = { Icon(Icons.Default.Favorite, null) },
                        label = { Text(if (arabic) "المفضلة" else "Favorites") }
                    )
                }
            }
        ) { padding ->
            Column(
                Modifier.fillMaxSize().padding(padding).padding(horizontal = 18.dp)
            ) {
                Row(
                    Modifier.fillMaxWidth().padding(top = 18.dp, bottom = 14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text("CRAFTMODS", color = Green, fontSize = 25.sp, fontWeight = FontWeight.Black)
                        Text(if (arabic) "اكتشف إضافات ماينكرافت" else "Discover Minecraft mods",
                            color = Color.LightGray, fontSize = 12.sp)
                    }
                    OutlinedButton(onClick = { arabic = !arabic }) {
                        Text(if (arabic) "EN" else "عربي", color = Green)
                    }
                }

                if (tab == "home" || tab == "explore") {
                    OutlinedTextField(
                        value = query,
                        onValueChange = { query = it },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        leadingIcon = { Icon(Icons.Default.Search, null) },
                        placeholder = { Text(if (arabic) "ابحث عن إضافة..." else "Search mods...") },
                        shape = RoundedCornerShape(16.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Green,
                            unfocusedBorderColor = Color.DarkGray,
                            focusedTextColor = Color.White,
                            unfocusedTextColor = Color.White
                        )
                    )
                    Spacer(Modifier.height(12.dp))
                    Text(if (arabic) "إصدار اللعبة" else "GAME EDITION",
                        color = Green, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf("All", "Bedrock", "Java").forEach { game ->
                            FilterChip(
                                selected = selectedGame == game,
                                onClick = { selectedGame = game },
                                label = { Text(when {
                                    arabic && game == "All" -> "الكل"
                                    arabic && game == "Bedrock" -> "بيدروك"
                                    arabic && game == "Java" -> "جافا"
                                    else -> game
                                }) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = Green,
                                    selectedLabelColor = Color.Black
                                )
                            )
                        }
                    }
                }

                Spacer(Modifier.height(14.dp))
                Text(
                    when (tab) {
                        "favorites" -> if (arabic) "إضافاتي المفضلة" else "Your Favorites"
                        "explore" -> if (arabic) "استكشف الإضافات" else "Explore Mods"
                        else -> if (arabic) "إضافات مميزة" else "Featured Mods"
                    },
                    color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.height(10.dp))

                if (visibleMods.isEmpty()) {
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text(if (arabic) "لا توجد إضافات هنا بعد" else "No mods found yet",
                            color = Color.LightGray)
                    }
                } else {
                    LazyColumn(
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                        contentPadding = PaddingValues(bottom = 18.dp)
                    ) {
                        items(visibleMods) { mod ->
                            ModCard(
                                mod = mod,
                                arabic = arabic,
                                isFavorite = favorites.contains(mod.id),
                                onFavorite = {
                                    if (favorites.contains(mod.id)) favorites.remove(mod.id)
                                    else favorites.add(mod.id)
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ModCard(mod: ModItem, arabic: Boolean, isFavorite: Boolean, onFavorite: () -> Unit) {
    val context = LocalContext.current
    Card(
        colors = CardDefaults.cardColors(containerColor = Card),
        shape = RoundedCornerShape(18.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    Modifier.size(54.dp).background(Color(0xFF304A2A), RoundedCornerShape(12.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Text("▦", color = Green, fontSize = 30.sp, fontWeight = FontWeight.Bold)
                }
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f)) {
                    Text(if (arabic) mod.titleAr else mod.titleEn,
                        color = Color.White, fontWeight = FontWeight.Bold, fontSize = 17.sp)
                    Text("${mod.game} • ${mod.category}", color = Green, fontSize = 12.sp)
                }
                IconButton(onClick = onFavorite) {
                    Icon(
                        if (isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                        contentDescription = "Favorite",
                        tint = if (isFavorite) Green else Color.LightGray
                    )
                }
            }
            Spacer(Modifier.height(10.dp))
            Text(if (arabic) mod.descriptionAr else mod.descriptionEn,
                color = Color.LightGray, fontSize = 13.sp)
            Spacer(Modifier.height(12.dp))
            Button(
                onClick = {
                    val intent = Intent(Intent.ACTION_VIEW, Uri.parse(mod.url))
                    context.startActivity(intent)
                },
                colors = ButtonDefaults.buttonColors(containerColor = Green),
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(if (arabic) "زيارة صفحة التحميل" else "Visit download page",
                    color = Color.Black, fontWeight = FontWeight.Bold)
            }
        }
    }
}

