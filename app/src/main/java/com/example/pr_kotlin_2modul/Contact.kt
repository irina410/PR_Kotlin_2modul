package com.example.pr_kotlin_2modul

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.pr_kotlin_2modul.ui.theme.PR_Kotlin_2modulTheme

data class Contact(
    val name: String,
    val patronymic: String,
    val surname: String,
    val phone: String?,
    val address: String
)


val sampleContacts = listOf(
    Contact(
        name = "Евгений",
        patronymic = "Андреевич",
        surname = "Лукашин",
        phone = "+7 495 495 95 95",
        address = "г. Москва, 3-я улица Строителей, д. 25, кв. 12"
    ),
    Contact(
        name = "Василий",
        patronymic = "Егорович",
        surname = "Кузякин",
        phone = null,
        address = "Ивановская область, дер. Крутово, д. 4"
    ),
    Contact(
        name = "Людмила",
        patronymic = "Прокофьевна",
        surname = "Калугина",
        phone = "+7 495 788 78 78",
        address = "Москва, Большая Никитская, д. 43, кв. 290"
    )
)

@Composable
private fun ContactLines(
    contact: Contact,
    textAlign: TextAlign = TextAlign.Unspecified
) {
    Text(text = "Имя: ${contact.name}", textAlign = textAlign)
    Text(text = "Отчество: ${contact.patronymic}", textAlign = textAlign)
    Text(text = "Фамилия: ${contact.surname}", textAlign = textAlign)
    Text(
        text = "Мобильный телефон: ${contact.phone ?: "—"}",
        textAlign = textAlign
    )
    Text(text = "Адрес: ${contact.address}", textAlign = textAlign)
}


@Composable
fun ContactColumn(contact: Contact, modifier: Modifier = Modifier) {
    Column(modifier = modifier) {
        ContactLines(contact)
    }
}

@Preview(name = "portrait", widthDp = 400, heightDp = 600, showBackground = true)
@Composable
fun ContactColumnPreview() {
    PR_Kotlin_2modulTheme {
        ContactColumn(sampleContacts[0])
    }
}

@Composable
fun ContactCard(contact: Contact, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(Color(0xFFB4AFAF))
            .padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        ContactLines(contact, TextAlign.Center)
    }
}

@Composable
fun ContactList(contacts: List<Contact>, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(8.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        contacts.forEach { contact ->
            ContactCard(contact)
        }
    }
}

@Preview(name = "portrait", widthDp = 400, heightDp = 600, showBackground = true)
@Composable
fun ListPreview() {
    PR_Kotlin_2modulTheme {
        ContactList(sampleContacts)
    }
}

@Composable
fun ContactRow(contact: Contact, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(Color(0xFFB4AFAF))
            .padding(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(
            modifier = Modifier.weight(1f),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            ContactLines(contact, TextAlign.Center)
        }
        Image(
            painter = painterResource(id = R.drawable.circle),
            contentDescription = "Избранный контакт",
            modifier = Modifier.size(32.dp)
        )
    }
}

@Preview(name = "portrait", widthDp = 400, heightDp = 600, showBackground = true)
@Composable
fun ContactRowPreview() {
    PR_Kotlin_2modulTheme {
        Box(Modifier.fillMaxSize()) {
            ContactRow(
                contact = sampleContacts[0],
                modifier = Modifier.padding(8.dp)
            )
        }
    }
}
