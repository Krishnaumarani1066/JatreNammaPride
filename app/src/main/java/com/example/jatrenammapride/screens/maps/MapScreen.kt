package com.example.jatrenammapride.screens.maps

import android.preference.PreferenceManager
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.viewinterop.AndroidView
import androidx.navigation.NavController
import org.osmdroid.config.Configuration
import org.osmdroid.tileprovider.tilesource.TileSourceFactory
import org.osmdroid.util.GeoPoint
import org.osmdroid.views.MapView
import org.osmdroid.views.overlay.Marker

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MapScreen(
    navController: NavController
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFF3E0))
    ) {

        CenterAlignedTopAppBar(
            title = { Text("Festival Map") },
            navigationIcon = {
                IconButton(onClick = { navController.popBackStack() }) {
                    Icon(
                        imageVector = Icons.Default.ArrowBack,
                        contentDescription = "Back"
                    )
                }
            }
        )

        AndroidView(
            modifier = Modifier.fillMaxSize(),
            factory = { context ->

                // Initialize OSMDroid config
                Configuration.getInstance().load(
                    context,
                    PreferenceManager.getDefaultSharedPreferences(context)
                )

                val mapView = MapView(context)
                mapView.setTileSource(TileSourceFactory.MAPNIK)
                mapView.setMultiTouchControls(true)

                // Set camera to festival location (Bangalore)
                val festivalPoint = GeoPoint(12.9716, 77.5946)
                mapView.controller.setZoom(15.0)
                mapView.controller.setCenter(festivalPoint)

                // Add Festival Main Stage marker
                val marker1 = Marker(mapView)
                marker1.position = GeoPoint(12.9716, 77.5946)
                marker1.title = "🎪 Festival Main Stage"
                marker1.snippet = "Jatre Namma Pride - Main Event"
                marker1.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM)
                mapView.overlays.add(marker1)

                // Add Parking marker
                val marker2 = Marker(mapView)
                marker2.position = GeoPoint(12.9725, 77.5960)
                marker2.title = "🅿️ Parking Area"
                marker2.snippet = "Festival Parking Zone"
                marker2.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM)
                mapView.overlays.add(marker2)

                // Add Food Court marker
                val marker3 = Marker(mapView)
                marker3.position = GeoPoint(12.9708, 77.5935)
                marker3.title = "🍽️ Food Court"
                marker3.snippet = "Traditional Karnataka Cuisine"
                marker3.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM)
                mapView.overlays.add(marker3)

                // Add Cultural Stage marker
                val marker4 = Marker(mapView)
                marker4.position = GeoPoint(12.9730, 77.5940)
                marker4.title = "🎭 Cultural Stage"
                marker4.snippet = "Folk Arts & Dance Performances"
                marker4.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM)
                mapView.overlays.add(marker4)

                mapView
            }
        )
    }
}