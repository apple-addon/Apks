.class public Lorg/teleal/cling/model/message/discovery/OutgoingSearchResponse;
.super Lorg/teleal/cling/model/message/OutgoingDatagramMessage;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lorg/teleal/cling/model/message/OutgoingDatagramMessage<",
        "Lorg/teleal/cling/model/message/UpnpResponse;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>(Lorg/teleal/cling/model/message/IncomingDatagramMessage;Lorg/teleal/cling/model/Location;Lorg/teleal/cling/model/meta/LocalDevice;)V
    .locals 2

    .line 1
    new-instance v0, Lorg/teleal/cling/model/message/UpnpResponse;

    .line 2
    .line 3
    sget-object v1, Lorg/teleal/cling/model/message/UpnpResponse$Status;->OK:Lorg/teleal/cling/model/message/UpnpResponse$Status;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lorg/teleal/cling/model/message/UpnpResponse;-><init>(Lorg/teleal/cling/model/message/UpnpResponse$Status;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1}, Lorg/teleal/cling/model/message/IncomingDatagramMessage;->getSourceAddress()Ljava/net/InetAddress;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {p1}, Lorg/teleal/cling/model/message/IncomingDatagramMessage;->getSourcePort()I

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    invoke-direct {p0, v0, v1, p1}, Lorg/teleal/cling/model/message/OutgoingDatagramMessage;-><init>(Lorg/teleal/cling/model/message/UpnpOperation;Ljava/net/InetAddress;I)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, Lorg/teleal/cling/model/message/UpnpMessage;->getHeaders()Lorg/teleal/cling/model/message/UpnpHeaders;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    sget-object v0, Lorg/teleal/cling/model/message/header/UpnpHeader$Type;->MAX_AGE:Lorg/teleal/cling/model/message/header/UpnpHeader$Type;

    .line 24
    .line 25
    new-instance v1, Lorg/teleal/cling/model/message/header/MaxAgeHeader;

    .line 26
    .line 27
    invoke-virtual {p3}, Lorg/teleal/cling/model/meta/Device;->getIdentity()Lorg/teleal/cling/model/meta/DeviceIdentity;

    .line 28
    .line 29
    .line 30
    move-result-object p3

    .line 31
    invoke-virtual {p3}, Lorg/teleal/cling/model/meta/DeviceIdentity;->getMaxAgeSeconds()Ljava/lang/Integer;

    .line 32
    .line 33
    .line 34
    move-result-object p3

    .line 35
    invoke-direct {v1, p3}, Lorg/teleal/cling/model/message/header/MaxAgeHeader;-><init>(Ljava/lang/Integer;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p1, v0, v1}, Lorg/teleal/cling/model/message/UpnpHeaders;->add(Lorg/teleal/cling/model/message/header/UpnpHeader$Type;Lorg/teleal/cling/model/message/header/UpnpHeader;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0}, Lorg/teleal/cling/model/message/UpnpMessage;->getHeaders()Lorg/teleal/cling/model/message/UpnpHeaders;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    sget-object p3, Lorg/teleal/cling/model/message/header/UpnpHeader$Type;->LOCATION:Lorg/teleal/cling/model/message/header/UpnpHeader$Type;

    .line 46
    .line 47
    new-instance v0, Lorg/teleal/cling/model/message/header/LocationHeader;

    .line 48
    .line 49
    invoke-virtual {p2}, Lorg/teleal/cling/model/Location;->getURL()Ljava/net/URL;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-direct {v0, v1}, Lorg/teleal/cling/model/message/header/LocationHeader;-><init>(Ljava/net/URL;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p1, p3, v0}, Lorg/teleal/cling/model/message/UpnpHeaders;->add(Lorg/teleal/cling/model/message/header/UpnpHeader$Type;Lorg/teleal/cling/model/message/header/UpnpHeader;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0}, Lorg/teleal/cling/model/message/UpnpMessage;->getHeaders()Lorg/teleal/cling/model/message/UpnpHeaders;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    sget-object p3, Lorg/teleal/cling/model/message/header/UpnpHeader$Type;->SERVER:Lorg/teleal/cling/model/message/header/UpnpHeader$Type;

    .line 64
    .line 65
    new-instance v0, Lorg/teleal/cling/model/message/header/ServerHeader;

    .line 66
    .line 67
    invoke-direct {v0}, Lorg/teleal/cling/model/message/header/ServerHeader;-><init>()V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p1, p3, v0}, Lorg/teleal/cling/model/message/UpnpHeaders;->add(Lorg/teleal/cling/model/message/header/UpnpHeader$Type;Lorg/teleal/cling/model/message/header/UpnpHeader;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {p0}, Lorg/teleal/cling/model/message/UpnpMessage;->getHeaders()Lorg/teleal/cling/model/message/UpnpHeaders;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    sget-object p3, Lorg/teleal/cling/model/message/header/UpnpHeader$Type;->EXT:Lorg/teleal/cling/model/message/header/UpnpHeader$Type;

    .line 78
    .line 79
    new-instance v0, Lorg/teleal/cling/model/message/header/EXTHeader;

    .line 80
    .line 81
    invoke-direct {v0}, Lorg/teleal/cling/model/message/header/EXTHeader;-><init>()V

    .line 82
    .line 83
    .line 84
    invoke-virtual {p1, p3, v0}, Lorg/teleal/cling/model/message/UpnpHeaders;->add(Lorg/teleal/cling/model/message/header/UpnpHeader$Type;Lorg/teleal/cling/model/message/header/UpnpHeader;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p2}, Lorg/teleal/cling/model/Location;->getNetworkAddress()Lorg/teleal/cling/model/NetworkAddress;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    invoke-virtual {p1}, Lorg/teleal/cling/model/NetworkAddress;->getHardwareAddress()[B

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    if-eqz p1, :cond_0

    .line 96
    .line 97
    invoke-virtual {p0}, Lorg/teleal/cling/model/message/UpnpMessage;->getHeaders()Lorg/teleal/cling/model/message/UpnpHeaders;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    sget-object p3, Lorg/teleal/cling/model/message/header/UpnpHeader$Type;->EXT_IFACE_MAC:Lorg/teleal/cling/model/message/header/UpnpHeader$Type;

    .line 102
    .line 103
    new-instance v0, Lorg/teleal/cling/model/message/header/InterfaceMacHeader;

    .line 104
    .line 105
    invoke-virtual {p2}, Lorg/teleal/cling/model/Location;->getNetworkAddress()Lorg/teleal/cling/model/NetworkAddress;

    .line 106
    .line 107
    .line 108
    move-result-object p2

    .line 109
    invoke-virtual {p2}, Lorg/teleal/cling/model/NetworkAddress;->getHardwareAddress()[B

    .line 110
    .line 111
    .line 112
    move-result-object p2

    .line 113
    invoke-direct {v0, p2}, Lorg/teleal/cling/model/message/header/InterfaceMacHeader;-><init>([B)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {p1, p3, v0}, Lorg/teleal/cling/model/message/UpnpHeaders;->add(Lorg/teleal/cling/model/message/header/UpnpHeader$Type;Lorg/teleal/cling/model/message/header/UpnpHeader;)V

    .line 117
    .line 118
    .line 119
    :cond_0
    return-void
.end method
