
package com.example.nallanudi
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material3.Icon
import android.os.Bundle
import android.speech.tts.TextToSpeech
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.util.*

class MainActivity : ComponentActivity() {

    private lateinit var tts: TextToSpeech

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        tts = TextToSpeech(this) {
            tts.language = Locale.US
        }

        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color(0xFFEDE7F6)
                ) {
                    NallaNudiApp(
                        onSpeak = { word ->
                            tts.speak(word, TextToSpeech.QUEUE_FLUSH, null, null)
                        }
                    )
                }
            }
        }
    }

    override fun onDestroy() {
        tts.stop()
        tts.shutdown()
        super.onDestroy()
    }
}

data class WordItem(
    val english: String,
    val subject: String,
    val meaning: String
)

@Composable
fun NallaNudiApp(onSpeak: (String) -> Unit) {

    val wordList = listOf(
        WordItem("Electricity", "Science", "ವಿದ್ಯುತ್ - Flow of electric charge."),
        WordItem("Evolution", "Science", "ವಿಕಾಸ - Gradual development of species."),
        WordItem("Molecule", "Science", "ಅಣುಸಮೂಹ - Group of atoms."),
        WordItem("Oxygen", "Science", "ಆಮ್ಲಜನಕ - Gas needed for breathing."),
        WordItem("Respiration", "Science", "ಉಸಿರಾಟ - Process of breathing."),
        WordItem("Thermodynamics", "Science", "ತಾಪಗತವಿಜ್ಞಾನ - Study of heat and energy."),
        WordItem("Magnetism", "Science", "ಚುಂಬಕತ್ವ - Magnetic force property."),
        WordItem("Friction", "Science", "ಘರ್ಷಣೆ - Resistance between surfaces."),
        WordItem("Acceleration", "Science", "ವೇಗವರ್ಧನೆ - Increase in speed."),
        WordItem("Voltage", "Science", "ವೋಲ್ಟೇಜ್ - Electrical potential difference."),

        WordItem("Fraction", "Math", "ಭಾಗಲಬ್ಧ - Part of a whole."),
        WordItem("Probability", "Math", "ಸಂಭಾವ್ಯತೆ - Chance of occurrence."),
        WordItem("Statistics", "Math", "ಅಂಕಿಅಂಶಶಾಸ್ತ್ರ - Study of data."),
        WordItem("Matrix", "Math", "ಮ್ಯಾಟ್ರಿಕ್ಸ್ - Rectangular arrangement of numbers."),
        WordItem("Vector", "Math", "ವೇಕ್ಟರ್ - Quantity with magnitude and direction."),
        WordItem("Calculus", "Math", "ಕ್ಯಾಲ್ಕುಲಸ್ - Study of continuous change."),
        WordItem("Decimal", "Math", "ದಶಮಾಂಶ - Fraction using base 10."),
        WordItem("Integer", "Math", "ಪೂರ್ಣಾಂಕ - Whole number."),
        WordItem("Ratio", "Math", "ಅನುಪಾತ - Comparison between quantities."),
        WordItem("Graph", "Math", "ಗ್ರಾಫ್ - Visual representation of data."),

        WordItem("Demand", "Commerce", "ಬೇಡಿಕೆ - Desire for a product."),
        WordItem("Supply", "Commerce", "ಪೂರೈಕೆ - Availability of goods."),
        WordItem("Capital", "Commerce", "ಮುಡಿಗೆ - Money used for business."),
        WordItem("Revenue", "Commerce", "ಆದಾಯ - Income from business."),
        WordItem("Investment", "Commerce", "ಹೂಡಿಕೆ - Putting money into assets."),
        WordItem("Assets", "Commerce", "ಆಸ್ತಿ - Valuable resources."),
        WordItem("Liability", "Commerce", "ಬಾಧ್ಯತೆ - Financial obligation."),
        WordItem("Marketing", "Commerce", "ಮಾರ್ಕೆಟಿಂಗ್ - Promoting products."),
        WordItem("Inflation", "Commerce", "ದುಬಾರಿ - Rise in prices."),
        WordItem("Entrepreneur", "Commerce", "ಉದ್ಯಮಿ - Person who starts business."),

        WordItem("Software", "Technology", "ಸಾಫ್ಟ್‌ವೇರ್ - Programs used by computers."),
        WordItem("Hardware", "Technology", "ಹಾರ್ಡ್‌ವೇರ್ - Physical parts of computer."),
        WordItem("Internet", "Technology", "ಇಂಟರ್ನೆಟ್ - Global computer network."),
        WordItem("Programming", "Technology", "ಪ್ರೋಗ್ರಾಮಿಂಗ್ - Writing computer instructions."),
        WordItem("Cybersecurity", "Technology", "ಸೈಬರ್ ಸುರಕ್ಷತೆ - Protection of systems online."),
        WordItem("Artificial Intelligence", "Technology", "ಕೃತಕ ಬುದ್ಧಿಮತ್ತೆ - Machine-based intelligence."),
        WordItem("Machine Learning", "Technology", "ಯಂತ್ರ ಅಧ್ಯಯನ - Systems learning from data."),
        WordItem("Cloud Computing", "Technology", "ಕ್ಲೌಡ್ ಕಂಪ್ಯೂಟಿಂಗ್ - Internet-based computing."),
        WordItem("Encryption", "Technology", "ಗುಪ್ತೀಕರಣ - Securing data."),
        WordItem("Blockchain", "Technology", "ಬ್ಲಾಕ್‌ಚೈನ್ - Distributed digital ledger."),
    )
    var searchText by remember {
        mutableStateOf("")
    }

    var selectedSubject by remember {
        mutableStateOf("All")
    }
    var statusMessage by remember {
        mutableStateOf("Showing all subjects")
    }

    var searchedWords by remember {
        mutableStateOf(listOf<WordItem>())
    }

    var savedWords by remember {
        mutableStateOf(listOf<String>())
    }



    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Nalla-Nudi (ನಲ್ಲ ನುಡಿ)",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF4A148C)
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = "Bridge Dictionary for Technical Terms",
            fontSize = 16.sp,
            color = Color.DarkGray
        )

        Spacer(modifier = Modifier.height(10.dp))

        Card(
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFFEDE7F6)
            )
        ) {
            Text(
                text = "Word of the Day: Photosynthesis",
                modifier = Modifier.padding(12.dp),
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Current Subject: $selectedSubject",
            color = Color(0xFF311B92),
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp
        )

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = searchText,
            onValueChange = {
                searchText = it
            },
            label = {
                Text("Search Technical Word")
            },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(14.dp)
        )

        Spacer(modifier = Modifier.height(14.dp))
        Button(
            onClick = {

                searchedWords = wordList.filter {

                    (selectedSubject == "All" ||
                            it.subject == selectedSubject) &&

                            it.english.lowercase()
                                .contains(searchText.lowercase())
                }

                statusMessage = if (searchedWords.isEmpty()) {
                    "No matching word found"
                } else {
                    "${searchedWords.size} words found"
                }
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF5E35B1)
            )
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = "Search"
                )

                Spacer(modifier = Modifier.width(6.dp))

                Text("Search")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Column {

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {

                FilterButton(
                    text = "All",
                    selected = selectedSubject == "All"
                ) {
                    selectedSubject = "All"
                }

                FilterButton(
                    text = "Science",
                    selected = selectedSubject == "Science"
                ) {
                    selectedSubject = "Science"
                }

                FilterButton(
                    text = "Math",
                    selected = selectedSubject == "Math"
                ) {
                    selectedSubject = "Math"
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {

                FilterButton(
                    text = "Commerce",
                    selected = selectedSubject == "Commerce"
                ) {
                    selectedSubject = "Commerce"
                }

                FilterButton(
                    text = "Tech",
                    selected = selectedSubject == "Technology"
                ) {
                    selectedSubject = "Technology"
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
        if (statusMessage == "No matching word found") {

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 12.dp),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFFEDE7F6)
                ),
                elevation = CardDefaults.cardElevation(6.dp)
            ) {

                Column(
                    modifier = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    Text(
                        text = "No Word Found",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF512DA8)
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Try searching another technical word",
                        fontSize = 14.sp,
                        color = Color.DarkGray
                    )
                }
            }

        } else {

            Text(
                text = statusMessage,
                modifier = Modifier.padding(top = 10.dp)
            )
        }

        Spacer(modifier = Modifier.height(10.dp))
        LazyColumn(
            modifier = Modifier.weight(1f)
        ) {

            items(searchedWords) { item ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 12.dp),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFFFFFFFF)
                    ),
                    elevation = CardDefaults.cardElevation(6.dp)
                ) {

                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {

                        Text(
                            text = item.english,
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF311B92)
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = item.subject,
                            color = Color(0xFF673AB7),
                            fontWeight = FontWeight.Medium
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        Text(
                            text = item.meaning,
                            fontSize = 16.sp
                        )

                        Spacer(modifier = Modifier.height(14.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {

                            Button(
                                onClick = {
                                    onSpeak(item.english)
                                },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = Color(0xFF7E57C2)
                                )
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically
                                ) {

                                    Icon(
                                        imageVector = Icons.Default.VolumeUp,
                                        contentDescription = "Speak"
                                    )

                                    Spacer(modifier = Modifier.width(4.dp))

                                    Text("Pronounce")
                                }
                            }

                            Button(
                                onClick = {
                                    if (!savedWords.contains(item.english)) {
                                        savedWords = savedWords + item.english
                                    }
                                },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = Color(0xFF43A047)
                                )
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically
                                ) {

                                    Icon(
                                        imageVector = Icons.Default.Bookmark,
                                        contentDescription = "Save"
                                    )

                                    Spacer(modifier = Modifier.width(4.dp))

                                    Text("Save")
                                }
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFFD1C4E9)
            )
        ) {
            Column(
                modifier = Modifier.padding(14.dp)
            ) {

                Text(
                    text = "Saved Revision Words",
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )

                Spacer(modifier = Modifier.height(8.dp))

                Column {

                    if (savedWords.isEmpty()) {

                        Text("No saved words yet")

                    } else {

                        savedWords.forEach { word ->

                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(top = 8.dp),
                                colors = CardDefaults.cardColors(
                                    containerColor = Color.White
                                )
                            ) {

                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(12.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {

                                    Text(
                                        text = word,
                                        fontWeight = FontWeight.Bold
                                    )

                                    Button(
                                        onClick = {
                                            onSpeak(word)
                                        },
                                        colors = ButtonDefaults.buttonColors(
                                            containerColor = Color(0xFF7E57C2)
                                        )
                                    ) {
                                        Text("Speak")
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
@Composable
fun FilterButton(
    text: String,
    selected: Boolean,
    onClick: () -> Unit
) {

    Button(
        onClick = onClick,
        shape = RoundedCornerShape(50.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = if (selected)
                Color(0xFF311B92)
            else
                Color(0xFF9575CD)
        )
    ) {
        Text(text)
    }
}

