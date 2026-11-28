.class public final Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0003\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\u0008H\u0007\u00a2\u0006\u0004\u0008\u000b\u0010\u000c\u00a8\u0006\r"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener$Companion;",
        "",
        "<init>",
        "()V",
        "LHj/a;",
        "now-UwyO8pc",
        "()J",
        "now",
        "Landroid/content/Context;",
        "context",
        "",
        "getCellId",
        "(Landroid/content/Context;)Ljava/lang/String;",
        "AMSKit_fullRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener$Companion;-><init>()V

    return-void
.end method

.method public static final synthetic access$now-UwyO8pc(Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener$Companion;)J
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener$Companion;->now-UwyO8pc()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method

.method private static final getCellId$lambda$0(Landroid/content/Context;Ljava/lang/String;)Z
    .locals 1

    .line 1
    const-string v0, "name"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, Landroid/content/Context;->checkSelfPermission(Ljava/lang/String;)I

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    if-nez p0, :cond_0

    .line 11
    .line 12
    const/4 p0, 0x1

    .line 13
    return p0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    return p0
.end method

.method private final now-UwyO8pc()J
    .locals 2

    .line 1
    sget p0, LHj/a;->d:I

    .line 2
    .line 3
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    sget-object p0, LHj/c;->MILLISECONDS:LHj/c;

    .line 8
    .line 9
    invoke-static {v0, v1, p0}, LGj/a;->v(JLHj/c;)J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    return-wide v0
.end method


# virtual methods
.method public final getCellId(Landroid/content/Context;)Ljava/lang/String;
    .locals 2
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "MissingPermission"
        }
    .end annotation

    .line 1
    const-string p0, "context"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget p0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 7
    .line 8
    const/16 v0, 0x21

    .line 9
    .line 10
    const-string v1, "android.permission.ACCESS_NETWORK_STATE"

    .line 11
    .line 12
    if-lt p0, v0, :cond_0

    .line 13
    .line 14
    invoke-static {p1, v1}, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener$Companion;->getCellId$lambda$0(Landroid/content/Context;Ljava/lang/String;)Z

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    if-eqz p0, :cond_2

    .line 19
    .line 20
    const-string p0, "android.permission.READ_BASIC_PHONE_STATE"

    .line 21
    .line 22
    invoke-static {p1, p0}, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener$Companion;->getCellId$lambda$0(Landroid/content/Context;Ljava/lang/String;)Z

    .line 23
    .line 24
    .line 25
    move-result p0

    .line 26
    if-eqz p0, :cond_2

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    invoke-static {p1, v1}, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener$Companion;->getCellId$lambda$0(Landroid/content/Context;Ljava/lang/String;)Z

    .line 30
    .line 31
    .line 32
    move-result p0

    .line 33
    if-eqz p0, :cond_2

    .line 34
    .line 35
    const-string p0, "android.permission.READ_PHONE_STATE"

    .line 36
    .line 37
    invoke-static {p1, p0}, Lcom/apple/mediaservices/amskit/network/AMSOKHTTPMetricsListener$Companion;->getCellId$lambda$0(Landroid/content/Context;Ljava/lang/String;)Z

    .line 38
    .line 39
    .line 40
    move-result p0

    .line 41
    if-eqz p0, :cond_2

    .line 42
    .line 43
    :goto_0
    const-string p0, "connectivity"

    .line 44
    .line 45
    invoke-virtual {p1, p0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    const-string v0, "null cannot be cast to non-null type android.net.ConnectivityManager"

    .line 50
    .line 51
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    check-cast p0, Landroid/net/ConnectivityManager;

    .line 55
    .line 56
    invoke-virtual {p0}, Landroid/net/ConnectivityManager;->getActiveNetwork()Landroid/net/Network;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    invoke-virtual {p0, v0}, Landroid/net/ConnectivityManager;->getNetworkCapabilities(Landroid/net/Network;)Landroid/net/NetworkCapabilities;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    if-eqz p0, :cond_1

    .line 65
    .line 66
    const/4 v0, 0x1

    .line 67
    invoke-virtual {p0, v0}, Landroid/net/NetworkCapabilities;->hasTransport(I)Z

    .line 68
    .line 69
    .line 70
    move-result p0

    .line 71
    if-ne p0, v0, :cond_1

    .line 72
    .line 73
    const-string p0, "wifi"

    .line 74
    .line 75
    return-object p0

    .line 76
    :cond_1
    const-string p0, "phone"

    .line 77
    .line 78
    invoke-virtual {p1, p0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    const-string p1, "null cannot be cast to non-null type android.telephony.TelephonyManager"

    .line 83
    .line 84
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    check-cast p0, Landroid/telephony/TelephonyManager;

    .line 88
    .line 89
    invoke-virtual {p0}, Landroid/telephony/TelephonyManager;->getDataNetworkType()I

    .line 90
    .line 91
    .line 92
    move-result p0

    .line 93
    packed-switch p0, :pswitch_data_0

    .line 94
    .line 95
    .line 96
    :pswitch_0
    goto :goto_1

    .line 97
    :pswitch_1
    const-string p0, "cell_nr"

    .line 98
    .line 99
    return-object p0

    .line 100
    :pswitch_2
    const-string p0, "cell_iwlan"

    .line 101
    .line 102
    return-object p0

    .line 103
    :pswitch_3
    const-string p0, "cell_scdma"

    .line 104
    .line 105
    return-object p0

    .line 106
    :pswitch_4
    const-string p0, "cell_gsm"

    .line 107
    .line 108
    return-object p0

    .line 109
    :pswitch_5
    const-string p0, "cell_hspap"

    .line 110
    .line 111
    return-object p0

    .line 112
    :pswitch_6
    const-string p0, "cell_ehrpd"

    .line 113
    .line 114
    return-object p0

    .line 115
    :pswitch_7
    const-string p0, "cell_lte"

    .line 116
    .line 117
    return-object p0

    .line 118
    :pswitch_8
    const-string p0, "cell_b"

    .line 119
    .line 120
    return-object p0

    .line 121
    :pswitch_9
    const-string p0, "cell_iden"

    .line 122
    .line 123
    return-object p0

    .line 124
    :pswitch_a
    const-string p0, "cell_hspa"

    .line 125
    .line 126
    return-object p0

    .line 127
    :pswitch_b
    const-string p0, "cell_hsupa"

    .line 128
    .line 129
    return-object p0

    .line 130
    :pswitch_c
    const-string p0, "cell_hsdpa"

    .line 131
    .line 132
    return-object p0

    .line 133
    :pswitch_d
    const-string p0, "cell_1xrtt"

    .line 134
    .line 135
    return-object p0

    .line 136
    :pswitch_e
    const-string p0, "cell_a"

    .line 137
    .line 138
    return-object p0

    .line 139
    :pswitch_f
    const-string p0, "cell_0"

    .line 140
    .line 141
    return-object p0

    .line 142
    :pswitch_10
    const-string p0, "cell_cdma"

    .line 143
    .line 144
    return-object p0

    .line 145
    :pswitch_11
    const-string p0, "cell_umts"

    .line 146
    .line 147
    return-object p0

    .line 148
    :pswitch_12
    const-string p0, "cell_edge"

    .line 149
    .line 150
    return-object p0

    .line 151
    :pswitch_13
    const-string p0, "cell_gprs"

    .line 152
    .line 153
    return-object p0

    .line 154
    :pswitch_14
    const-string p0, "cell_unknown"

    .line 155
    .line 156
    return-object p0

    .line 157
    :cond_2
    :goto_1
    const/4 p0, 0x0

    .line 158
    return-object p0

    .line 159
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_0
        :pswitch_1
    .end packed-switch
.end method
