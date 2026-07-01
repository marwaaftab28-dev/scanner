package com.example.scanner.domain.model

object QrTypeConfig {
    val config = mapOf(
        QrType.TEXT to listOf(
            QrFieldSpec("Text", "Enter text", "text", isMultiLine = true)
        ),
        QrType.WEBSITE to listOf(
            QrFieldSpec("Website URL", "Enter website URL", "url")
        ),
        QrType.WIFI to listOf(
            QrFieldSpec("Network", "Enter network name", "ssid"),
            QrFieldSpec("Password", "Enter password", "password")
        ),
        QrType.EVENT to listOf(
            QrFieldSpec("Event Name", "Enter name", "name"),
            QrFieldSpec("Start Date and Time", "31 Dec 2024, 12:40 pm", "start"),
            QrFieldSpec("End Date and Time", "31 Dec 2024, 12:40 pm", "end"),
            QrFieldSpec("Event Location", "Enter location", "location"),
            QrFieldSpec("Description", "Enter description", "description", isMultiLine = true)
        ),
        QrType.CONTACT to listOf(
            QrFieldSpec("First Name", "Enter name", "firstName"),
            QrFieldSpec("Last Name", "Enter name", "lastName"),
            QrFieldSpec("Company", "Enter company", "company"),
            QrFieldSpec("Job", "Enter job", "job"),
            QrFieldSpec("Phone", "Enter phone", "phone"),
            QrFieldSpec("Email", "Enter email", "email"),
            QrFieldSpec("Website", "Enter website", "website"),
            QrFieldSpec("Address", "Enter address", "address"),
            QrFieldSpec("City", "Enter city", "city"),
            QrFieldSpec("Country", "Enter country", "country")
        ),
        QrType.BUSINESS to listOf(
            QrFieldSpec("Company Name", "Enter name", "company"),
            QrFieldSpec("Industry", "Logistics/Factory", "industry"),
            QrFieldSpec("Phone", "Enter phone", "phone"),
            QrFieldSpec("Email", "Enter email", "email"),
            QrFieldSpec("Website", "Enter website", "website"),
            QrFieldSpec("Address", "Enter address", "address"),
            QrFieldSpec("City", "Enter city", "city"),
            QrFieldSpec("Country", "Enter country", "country")
        ),
        QrType.WHATSAPP to listOf(
            QrFieldSpec("WhatsApp Number", "Enter number", "number")
        ),
        QrType.TWITTER to listOf(
            QrFieldSpec("Username", "Enter Twitter username", "username")
        ),
        QrType.EMAIL to listOf(
            QrFieldSpec("Email", "Enter your address", "email")
        ),
        QrType.INSTAGRAM to listOf(
            QrFieldSpec("Username", "Enter Instagram username", "username")
        ),
        QrType.PHONE to listOf(
            QrFieldSpec("Phone Number", "Enter phone", "phone")
        )
    )
}
