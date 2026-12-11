package com.bilgebahce.feature.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.bilgebahce.core.ui.adaptiveClickable

private data class LearningActivity(
    val title: String,
    val instruction: String,
    val options: List<String>,
    val answer: Int,
    val support: String
)

private data class LearningTrack(
    val title: String,
    val icon: String,
    val description: String,
    val activities: List<LearningActivity>
)

private val learningTracks = listOf(
    LearningTrack("Disleksi dostu okuma", "📖", "Kısa yönergeler, heceleme ve ses farkındalığı. Yazı ve renk ayarlarını ebeveyn panelinden düzenleyin.", listOf(
        LearningActivity("İlk sesi bul", "“Masa” kelimesi hangi sesle başlar?", listOf("M", "S", "A"), 0, "M sesiyle başlar. Mmm diye uzatarak tekrar edebilirsiniz."),
        LearningActivity("Heceyi tamamla", "“Ki-tap” kelimesi kaç hecedir?", listOf("1", "2", "3"), 1, "Ki-tap: iki hece. Kelimeyi yavaşça iki parçaya ayır."),
        LearningActivity("Kelimeyi seç", "Hangisi bir meyvedir?", listOf("Elma", "Masa", "Kalem"), 0, "Elma bir meyvedir. Resimlerle eşleştirerek tekrar edin.")
    )),
    LearningTrack("Görsel öğrenme ve günlük rutin", "🧩", "Adım adım yönergeler, eşleştirme ve görsel günlük plan. Otizmli çocuklarda öngörülebilir rutinleri desteklemek için.", listOf(
        LearningActivity("Sıradaki adım", "Diş fırçalamadan sonra ne yaparız?", listOf("Ağzımızı çalkalarız", "Ayakkabı giyeriz", "Yemek pişiririz"), 0, "Önce fırçala, sonra ağzını çalkala. Günlük sırayı resim kartlarıyla gösterin."),
        LearningActivity("Duyguyu tanı", "Gülen bir yüz genellikle hangi duyguyu anlatır?", listOf("Mutlu", "Üzgün", "Kızgın"), 0, "Yüz ifadeleri kişiden kişiye değişebilir. Çocuğun kendi duygusunu anlatmasına da zaman verin."),
        LearningActivity("Eşleştir", "Yağmur yağarken hangisi işe yarar?", listOf("Şemsiye", "Güneş gözlüğü", "Plaj topu"), 0, "Şemsiye yağmurdan korunmaya yardımcı olur.")
    )),
    LearningTrack("Down sendromu için temel beceriler", "🌈", "Tek kavram, tekrar, görsel destek ve olumlu geri bildirimle sayı, renk ve kelime etkinlikleri.", listOf(
        LearningActivity("Rengi bul", "Gökyüzü açık havada genellikle hangi renktir?", listOf("Mavi", "Mor", "Kahverengi"), 0, "Mavi. Mavi renkte başka nesneler bulun."),
        LearningActivity("Sayıları tanı", "1'den sonra hangi sayı gelir?", listOf("2", "4", "5"), 0, "Bir, iki. Nesneleri sayarak birlikte tekrar edin."),
        LearningActivity("Günlük kelime", "Hangisi içmek için kullanılır?", listOf("Bardak", "Ayakkabı", "Kitap"), 0, "Bardak. Gerçek nesneyi gösterip adını söyleyin.")
    )),
    LearningTrack("İletişim kartları", "💬", "Konuşma yerine veya konuşmayı desteklemek için temel istek kartları. Çocuğun seçimini bekleyin.", listOf(
        LearningActivity("Bir isteğini seç", "Şu anda neye ihtiyacın var?", listOf("Su istiyorum", "Yardım et", "Mola istiyorum"), 0, "Seçilen kartı çocuğun iletişim biçimi olarak kabul edin; cevabı zorlamayın.")
    )),
    LearningTrack("İslami ve ahlaki değerler", "🌙", "Günlük yaşamda nezaket, paylaşma, şükür ve temel ibadet kavramları. İçerikler eğitim amaçlıdır.", listOf(
        LearningActivity("Güzel davranış", "Bir arkadaşımız yardım istediğinde ne yapabiliriz?", listOf("Yardım ederiz", "Alay ederiz", "Görmezden geliriz"), 0, "Yardımlaşma güzel bir davranıştır."),
        LearningActivity("Selamlaşma", "Birisi bize selam verdiğinde ne söyleyebiliriz?", listOf("Ve aleyküm selam", "Hoşça kal", "Günaydın"), 0, "Selamı güzel bir şekilde almak nezaket örneğidir."),
        LearningActivity("Paylaşmak", "Oyuncağını sırayla paylaşmak hangi değeri gösterir?", listOf("Paylaşma", "Kızgınlık", "İsraf"), 0, "Paylaşmak ve sıraya uymak güzel davranışlardır.")
    ))
)

@Composable
fun SpecialEducationScreen(onBack: () -> Unit) {
    var selectedTrack by remember { mutableIntStateOf(-1) }
    var activityIndex by remember { mutableIntStateOf(0) }
    var selectedAnswer by remember { mutableIntStateOf(-1) }
    var completed by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background).padding(16.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            OutlinedButton(onClick = onBack, modifier = Modifier.adaptiveClickable(onClick = onBack)) { Text("← Geri") }
            Text("Özel Eğitim Bahçesi", style = MaterialTheme.typography.headlineMedium)
        }
        Spacer(Modifier.height(8.dp))
        Text("Çocuğun hızına göre ilerleyin. Yanlış cevapta ceza yok; birlikte tekrar edin.", style = MaterialTheme.typography.bodyLarge)
        Spacer(Modifier.height(12.dp))

        if (selectedTrack < 0) {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(learningTracks) { track ->
                    Card(
                        modifier = Modifier.fillMaxWidth().adaptiveClickable {
                            selectedTrack = learningTracks.indexOf(track)
                            activityIndex = 0
                            selectedAnswer = -1
                            completed = false
                        },
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                    ) {
                        Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text("${track.icon}  ${track.title}", style = MaterialTheme.typography.titleLarge)
                            Text(track.description, style = MaterialTheme.typography.bodyLarge)
                            Text("${track.activities.size} kısa etkinlik • Başlamak için seçin", style = MaterialTheme.typography.labelLarge)
                        }
                    }
                }
            }
        } else {
            val track = learningTracks[selectedTrack]
            if (completed) {
                Text("🌟 Etkinlik tamamlandı!", style = MaterialTheme.typography.headlineMedium)
                Text("Harika çaba! İsterseniz tekrar edebilir veya başka bir öğrenme alanı seçebilirsiniz.")
                Spacer(Modifier.height(16.dp))
                Button(onClick = { activityIndex = 0; selectedAnswer = -1; completed = false }, modifier = Modifier.adaptiveClickable { activityIndex = 0; selectedAnswer = -1; completed = false }) { Text("Tekrar et") }
                OutlinedButton(onClick = { selectedTrack = -1; completed = false }, modifier = Modifier.adaptiveClickable { selectedTrack = -1; completed = false }) { Text("Diğer alanlar") }
            } else {
                val activity = track.activities[activityIndex]
                Text(track.title, style = MaterialTheme.typography.titleLarge)
                Text("Etkinlik ${activityIndex + 1} / ${track.activities.size}", style = MaterialTheme.typography.labelLarge)
                Spacer(Modifier.height(12.dp))
                Card(shape = RoundedCornerShape(20.dp), modifier = Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                        Text(activity.title, style = MaterialTheme.typography.headlineSmall)
                        Text(activity.instruction, style = MaterialTheme.typography.titleLarge)
                        activity.options.forEachIndexed { index, option ->
                            OutlinedButton(
                                onClick = { selectedAnswer = index },
                                modifier = Modifier.fillMaxWidth().adaptiveClickable { selectedAnswer = index },
                                enabled = selectedAnswer < 0
                            ) { Text(option, style = MaterialTheme.typography.titleMedium) }
                        }
                        if (selectedAnswer >= 0) {
                            val correct = selectedAnswer == activity.answer
                            Text(if (correct) "✓ Aferin! ${activity.support}" else "Birlikte tekrar deneyelim. Doğru cevabı gösterelim: ${activity.options[activity.answer]}. ${activity.support}", style = MaterialTheme.typography.bodyLarge)
                            Button(
                                onClick = {
                                    if (activityIndex + 1 < track.activities.size) {
                                        activityIndex++
                                        selectedAnswer = -1
                                    } else completed = true
                                },
                                modifier = Modifier.adaptiveClickable {
                                    if (activityIndex + 1 < track.activities.size) {
                                        activityIndex++
                                        selectedAnswer = -1
                                    } else completed = true
                                }
                            ) { Text(if (activityIndex + 1 < track.activities.size) "Sonraki etkinlik" else "Bitir") }
                        }
                    }
                }
                Spacer(Modifier.height(12.dp))
                OutlinedButton(onClick = { selectedTrack = -1 }, modifier = Modifier.adaptiveClickable { selectedTrack = -1 }) { Text("Öğrenme alanlarına dön") }
            }
        }
    }
}
