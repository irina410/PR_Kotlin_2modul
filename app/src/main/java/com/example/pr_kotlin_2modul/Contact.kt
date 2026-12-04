package com.example.pr_kotlin_2modul

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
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

@Preview(name = "portrait", showSystemUi = true)
@Composable
fun ContactColumnPreview() {
    PR_Kotlin_2modulTheme {
        ContactColumn(sampleContacts[0])
    }
}

