package com.example.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FastForward
import androidx.compose.material.icons.filled.FastRewind
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.Notes
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.ui.theme.*
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.draw.shadow
import androidx.compose.foundation.border
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.ui.graphics.Brush

@Composable
fun HomeScreen() {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(top = WindowInsets.statusBars.asPaddingValues().calculateTopPadding() + 24.dp, bottom = 120.dp)
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp, vertical = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "MEYX PREMIUM",
                        style = MaterialTheme.typography.labelMedium.copy(
                            fontSize = 10.sp,
                            letterSpacing = 0.2.em,
                            fontWeight = FontWeight.Bold
                        ),
                        color = SecondaryText
                    )
                    Spacer(Modifier.height(2.dp))
                    Text(
                        text = "Discover",
                        style = MaterialTheme.typography.headlineMedium.copy(
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = (-0.03).em
                        ),
                        color = PrimaryText
                    )
                }
                Box(modifier = Modifier.size(40.dp).clip(CircleShape).background(Color.White).border(1.dp, DividerColor, CircleShape)) {
                    AsyncImage(
                        model = ImageRequest.Builder(LocalContext.current)
                            .data("https://api.dicebear.com/7.x/avataaars/svg?seed=Felix")
                            .crossfade(true).build(),
                        contentDescription = "Profile",
                        modifier = Modifier.fillMaxSize()
                    )
                }
            }
        }
        item {
            EditorialCard(modifier = Modifier.padding(horizontal = 24.dp))
        }
        item {
            Spacer(Modifier.height(24.dp))
            Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "For You",
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    ),
                    color = PrimaryText
                )
                Text(
                    "SEE ALL",
                    style = MaterialTheme.typography.labelMedium.copy(
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 0.1.em
                    ),
                    color = AccentColor,
                    modifier = Modifier.clickable { }
                )
            }
            Spacer(Modifier.height(16.dp))
        }
        items(4) {
            RecentlyPlayedRow(modifier = Modifier.padding(horizontal = 24.dp, vertical = 6.dp))
        }
    }
}

@Composable
fun EditorialCard(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .aspectRatio(0.8f)
            .shadow(elevation = 20.dp, shape = RoundedCornerShape(24.dp), ambientColor = Color(0x140A0A0A), spotColor = Color(0x140A0A0A))
            .background(Color.White, RoundedCornerShape(24.dp))
    ) {
        AsyncImage(
            model = ImageRequest.Builder(LocalContext.current)
                .data("https://images.unsplash.com/photo-1614613535308-eb5fbd3d2c17?q=80&w=1000&auto=format&fit=crop")
                .crossfade(true).build(),
            contentDescription = "Album Art",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize().clip(RoundedCornerShape(24.dp))
        )
        Box(
            modifier = Modifier.fillMaxSize().background(
                Brush.verticalGradient(
                    colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.6f)),
                    startY = 100f
                )
            )
        )
        Column(
            modifier = Modifier.align(Alignment.BottomStart).padding(24.dp)
        ) {
            Box(
                modifier = Modifier
                    .background(AccentColor, RoundedCornerShape(50))
                    .padding(horizontal = 12.dp, vertical = 4.dp)
            ) {
                Text(
                    "DAILY PICK",
                    style = MaterialTheme.typography.labelMedium.copy(
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 0.1.em
                    ),
                    color = Color.White
                )
            }
            Spacer(Modifier.height(12.dp))
            Text(
                "Midnight City Sketches",
                style = MaterialTheme.typography.headlineMedium.copy(
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Bold,
                    lineHeight = 34.sp
                ),
                color = Color.White
            )
            Spacer(Modifier.height(4.dp))
            Text(
                "An exclusive mix by Aris Thorne",
                style = MaterialTheme.typography.bodyMedium.copy(
                    fontWeight = FontWeight.Medium
                ),
                color = Color.White.copy(alpha = 0.8f)
            )
        }
    }
}

@Composable
fun RecentlyPlayedRow(modifier: Modifier = Modifier) {
    Row(
        verticalAlignment = Alignment.CenterVertically, 
        modifier = modifier
            .fillMaxWidth()
            .shadow(elevation = 2.dp, shape = RoundedCornerShape(16.dp), spotColor = DividerColor)
            .background(Color.White, RoundedCornerShape(16.dp))
            .border(1.dp, DividerColor, RoundedCornerShape(16.dp))
            .padding(12.dp)
            .clickable { }
    ) {
        Box(modifier = Modifier.size(48.dp).clip(RoundedCornerShape(8.dp)).background(Color(0xFFE2E8F0))) {
            AsyncImage(
                model = ImageRequest.Builder(LocalContext.current)
                    .data("https://images.unsplash.com/photo-1493225255756-d9584f8606e9?q=80&w=200&auto=format&fit=crop")
                    .crossfade(true).build(),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
        }
        Spacer(Modifier.width(16.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text("After Hours Resonance", style = MaterialTheme.typography.bodyLarge.copy(fontSize = 14.sp), fontWeight = FontWeight.SemiBold, color = PrimaryText, maxLines = 1)
            Text("Vibe Curators • 12 Tracks", style = MaterialTheme.typography.bodyMedium.copy(fontSize = 12.sp), color = SecondaryText, maxLines = 1)
        }
        Spacer(Modifier.width(16.dp))
        Icon(Icons.Filled.PlayArrow, contentDescription = "Play", tint = PrimaryText, modifier = Modifier.size(24.dp))
    }
}

@Composable
fun LibraryScreen() {
    var selectedTab by remember { mutableStateOf(0) }
    val tabs = listOf("Playlists", "Albums", "Artists", "Downloads")
    
    Column(
        modifier = Modifier.fillMaxSize().padding(top = WindowInsets.statusBars.asPaddingValues().calculateTopPadding() + 16.dp)
    ) {
        Text(
            "Library",
            style = MaterialTheme.typography.displayMedium,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
            color = PrimaryText
        )
        
        ScrollableTabRow(
            selectedTabIndex = selectedTab,
            containerColor = BackgroundMeyx,
            contentColor = AccentColor,
            edgePadding = 16.dp,
            divider = {},
            indicator = {}
        ) {
            tabs.forEachIndexed { index, title ->
                Tab(
                    selected = selectedTab == index,
                    onClick = { selectedTab = index },
                    text = { 
                        Text(
                            title, 
                            style = MaterialTheme.typography.bodyLarge, 
                            fontWeight = if (selectedTab == index) FontWeight.Bold else FontWeight.Medium,
                            color = if (selectedTab == index) PrimaryText else SecondaryText
                        ) 
                    }
                )
            }
        }
        
        Spacer(Modifier.height(24.dp))
        
        LazyColumn(
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 120.dp)
        ) {
            items(10) {
                RecentlyPlayedRow()
                Spacer(Modifier.height(16.dp))
            }
        }
    }
}

@Composable
fun SearchScreen() {
    Column(
        modifier = Modifier.fillMaxSize().padding(top = WindowInsets.statusBars.asPaddingValues().calculateTopPadding() + 16.dp)
    ) {
        Text(
            "Search",
            style = MaterialTheme.typography.displayMedium,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
            color = PrimaryText
        )
        
        OutlinedTextField(
            value = "",
            onValueChange = {},
            placeholder = { Text("Search songs, artists, or albums", color = SecondaryText) },
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = SurfaceMeyx,
                unfocusedContainerColor = SurfaceMeyx,
                focusedBorderColor = AccentColor,
                unfocusedBorderColor = DividerColor
            )
        )
        
        Spacer(Modifier.height(32.dp))
        Text(
            "Browse Genres",
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.padding(horizontal = 16.dp),
            color = PrimaryText
        )
        Spacer(Modifier.height(16.dp))
        
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 120.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(8) { idx ->
                Box(
                    modifier = Modifier.fillMaxWidth().aspectRatio(1.5f).clip(RoundedCornerShape(12.dp)).background(if (idx % 2 == 0) DividerColor else SurfaceMeyx).padding(16.dp),
                    contentAlignment = Alignment.BottomStart
                ) {
                    Text("Genre ${idx + 1}", style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Bold, color = PrimaryText)
                }
            }
        }
    }
}

@Composable
fun NowPlayingScreen(
    title: String,
    artist: String,
    artworkUri: String?,
    isPlaying: Boolean,
    onPlayPause: () -> Unit,
    onClose: () -> Unit,
    onNext: () -> Unit,
    onPrevious: () -> Unit
) {
    var showLyrics by remember { mutableStateOf(false) }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = BackgroundMeyx
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp)
                .padding(top = WindowInsets.statusBars.asPaddingValues().calculateTopPadding(), bottom = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier.fillMaxWidth().height(56.dp),
                contentAlignment = Alignment.CenterStart
            ) {
                IconButton(onClick = onClose) {
                    Icon(
                        imageVector = Icons.Filled.KeyboardArrowDown,
                        contentDescription = "Close",
                        tint = PrimaryText,
                        modifier = Modifier.size(32.dp)
                    )
                }
                IconButton(onClick = { showLyrics = !showLyrics }, modifier = Modifier.align(Alignment.CenterEnd)) {
                    Icon(
                        imageVector = Icons.Filled.Notes,
                        contentDescription = "Lyrics Toggle",
                        tint = if (showLyrics) AccentColor else PrimaryText
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(32.dp))
            
            if (showLyrics) {
                LyricsView(modifier = Modifier.weight(1f).fillMaxWidth())
            } else {
                AsyncImage(
                    model = ImageRequest.Builder(LocalContext.current)
                        .data(artworkUri)
                        .crossfade(true)
                        .build(),
                    contentDescription = "Artwork",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(1f)
                        .clip(RoundedCornerShape(24.dp))
                        .background(DividerColor)
                )
                
                Spacer(modifier = Modifier.height(48.dp))
                
                Column(modifier = Modifier.fillMaxWidth(), horizontalAlignment = Alignment.Start) {
                    Text(text = title, style = MaterialTheme.typography.headlineMedium, color = PrimaryText, maxLines = 1)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(text = artist, style = MaterialTheme.typography.titleLarge, color = AccentColor, maxLines = 1)
                }
                
                Spacer(modifier = Modifier.weight(1f))
            }
            
            // Simple Scrubber Placeholder
            Slider(
                value = 0.3f, 
                onValueChange = {}, 
                modifier = Modifier.fillMaxWidth(),
                colors = SliderDefaults.colors(
                    thumbColor = PrimaryText,
                    activeTrackColor = PrimaryText,
                    inactiveTrackColor = DividerColor
                )
            )
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("0:45", style = MaterialTheme.typography.labelMedium, color = SecondaryText)
                Text("-3:12", style = MaterialTheme.typography.labelMedium, color = SecondaryText)
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onPrevious, modifier = Modifier.size(64.dp)) {
                    Icon(Icons.Filled.FastRewind, contentDescription = "Previous", tint = PrimaryText, modifier = Modifier.size(36.dp))
                }
                
                Surface(
                    modifier = Modifier.size(80.dp),
                    shape = RoundedCornerShape(24.dp),
                    color = AccentColor,
                    onClick = onPlayPause
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            if (isPlaying) Icons.Filled.Pause else Icons.Filled.PlayArrow,
                            contentDescription = if (isPlaying) "Pause" else "Play",
                            tint = SurfaceMeyx,
                            modifier = Modifier.size(40.dp)
                        )
                    }
                }
                
                IconButton(onClick = onNext, modifier = Modifier.size(64.dp)) {
                    Icon(Icons.Filled.FastForward, contentDescription = "Next", tint = PrimaryText, modifier = Modifier.size(36.dp))
                }
            }
            
            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}

@Composable
fun LyricsView(modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = modifier,
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        items(10) { idx ->
            Text(
                "Sample synced lyrics line ${idx + 1}",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = if (idx == 3) FontWeight.Bold else FontWeight.SemiBold,
                color = if (idx == 3) PrimaryText else SecondaryText,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}
