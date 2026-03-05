package org.example.app.model

data class TransportationsPrice(
    val oneWayTicketLocalTransport: Float?,
    val monthlyPassRegularPrice: Float?,
    val taxiStartNormalTariff: Float?,
    val taxi1KmNormalTariff: Float?,
    val taxi1HourWaitingNormalTariff: Float?,
    val gasoline1L: Float?,
)
