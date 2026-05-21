package com.example.jatrenammapride.screens.ai

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

val culturalStories = listOf(

    "🪔 The Legend of Mysuru Dasara\n\n" +
            "Mysuru Dasara is one of Karnataka's most celebrated festivals, dating back over 400 years to the Wadiyar dynasty. " +
            "Legend says that Goddess Chamundeshwari slew the demon Mahishasura on the Chamundi Hills after a fierce battle lasting nine days. " +
            "The tenth day, Vijayadashami, marks her glorious victory. " +
            "Today, a grand procession of decorated elephants carries the golden idol of the goddess through the streets of Mysuru, " +
            "watched by millions. The entire city glows with thousands of lights, making it a breathtaking spectacle of culture and devotion.",

    "🥁 The Spirit of Karaga Jatre\n\n" +
            "The Karaga festival of Bengaluru is one of the oldest Jatre traditions in Karnataka. " +
            "It celebrates the power of Draupadi, the heroine of the Mahabharata. " +
            "A priest, dressed as a woman and representing Draupadi, carries a tall pyramid of flowers on his head and walks barefoot through the city streets at midnight. " +
            "Thousands of devotees follow with torches and swords, chanting ancient prayers. " +
            "The procession winds through the old pete area of Bengaluru, connecting the city to its ancient roots in a single magical night.",

    "🐘 The Sacred Elephants of Karnataka\n\n" +
            "In Karnataka's Jatre festivals, elephants are considered living gods. " +
            "The most famous is Arjuna, the lead elephant of Mysuru Dasara, trained for decades to lead the golden procession. " +
            "Locals believe that elephants bless the land with prosperity when they walk in the festival procession. " +
            "Before the festival, each elephant is ritually bathed in the river, adorned with golden ornaments, and blessed by priests. " +
            "To touch an elephant during Jatre is considered a great blessing, believed to bring good fortune for the entire year.",

    "🌺 The Folk Legend of Yellamma Devi\n\n" +
            "The Yellamma Jatre in Saundatti, northern Karnataka, draws hundreds of thousands of devotees every year. " +
            "Yellamma Devi is believed to be a powerful mother goddess who protects the poor and the helpless. " +
            "Legend says she was a devoted wife who was wronged but was restored to power by her faith and virtue. " +
            "During the Jatre, devotees walk miles barefoot carrying pots of water on their heads as an offering. " +
            "The festival is a powerful display of faith, color, and community that has continued for over a thousand years.",

    "🎭 The Dance of the Folk Artists\n\n" +
            "Karnataka's Jatre festivals are incomplete without Dollu Kunitha and Yakshagana performances. " +
            "Dollu Kunitha features groups of men beating giant drums tied to their bodies, dancing in perfect rhythm under the open sky. " +
            "Yakshagana is an ancient theater form combining dance, music, and mythology — performers wear towering colorful headdresses and dramatic makeup. " +
            "These art forms have been passed down for generations within families. " +
            "Watching them at a Jatre festival is like stepping back in time, witnessing living history performed under starlit Karnataka skies.",

    "🌾 The Harvest Festival of Sankranti\n\n" +
            "Makara Sankranti is celebrated across Karnataka as a grand Jatre marking the end of the harvest season. " +
            "Farmers decorate their cattle with colorful beads, bells, and paint, then parade them through the village in a ceremony called Kichchu Haayisuvudu. " +
            "Young men leap over bonfires to prove their courage. " +
            "Women draw giant rangoli patterns at their doorsteps to welcome prosperity. " +
            "The air is filled with the smell of freshly harvested sugarcane and sesame sweets called Ellu Bella, shared between neighbors as a symbol of sweet relationships and new beginnings."
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AiScreen(navController: NavController) {

    var currentStory by remember { mutableStateOf("") }
    var storyIndex by remember { mutableStateOf(0) }
    var buttonText by remember { mutableStateOf("Generate Cultural Story") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFF3E0))
            .verticalScroll(rememberScrollState())
    ) {

        CenterAlignedTopAppBar(
            title = { Text("Know the Legend") },
            navigationIcon = {
                IconButton(onClick = { navController.popBackStack() }) {
                    Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                }
            }
        )

        Column(modifier = Modifier.padding(16.dp)) {

            Text(
                text = "Know the Legend",
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFFB71C1C)
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Discover the rich legends of Karnataka Jatre festivals",
                fontSize = 14.sp,
                color = Color.Gray
            )

            Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = {
                    currentStory = culturalStories[storyIndex % culturalStories.size]
                    storyIndex++
                    buttonText = "Generate Another Story ✨"
                },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFD84315)
                )
            ) {
                Text(text = buttonText, fontSize = 16.sp)
            }

            Spacer(modifier = Modifier.height(20.dp))

            if (currentStory.isNotEmpty()) {

                // Story counter
                Text(
                    text = "Story ${((storyIndex - 1) % culturalStories.size) + 1} of ${culturalStories.size}",
                    fontSize = 12.sp,
                    color = Color.Gray,
                    modifier = Modifier.padding(bottom = 8.dp)
                )

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Text(
                        text = currentStory,
                        modifier = Modifier.padding(20.dp),
                        fontSize = 16.sp,
                        color = Color.Black,
                        lineHeight = 26.sp
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Next story hint
                if (storyIndex < culturalStories.size) {
                    Text(
                        text = "${culturalStories.size - storyIndex} more stories to explore!",
                        fontSize = 12.sp,
                        color = Color(0xFFD84315),
                        modifier = Modifier.padding(start = 4.dp)
                    )
                } else {
                    Text(
                        text = "You've read all stories! Tap to start again 🔄",
                        fontSize = 12.sp,
                        color = Color(0xFF2E7D32),
                        modifier = Modifier.padding(start = 4.dp)
                    )
                }
            }
        }
    }
}