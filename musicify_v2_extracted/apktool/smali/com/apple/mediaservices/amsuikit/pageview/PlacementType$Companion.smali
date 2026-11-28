.class public final Lcom/apple/mediaservices/amsuikit/pageview/PlacementType$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007\u00a8\u0006\u0008"
    }
    d2 = {
        "Lcom/apple/mediaservices/amsuikit/pageview/PlacementType$Companion;",
        "",
        "<init>",
        "()V",
        "fromUrl",
        "Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;",
        "uri",
        "Landroid/net/Uri;",
        "AMSUIKit_release"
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
    invoke-direct {p0}, Lcom/apple/mediaservices/amsuikit/pageview/PlacementType$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final fromUrl(Landroid/net/Uri;)Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;
    .locals 6

    .line 1
    const-string p0, "uri"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Landroid/net/Uri;->getHost()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    const-string v0, "."

    .line 13
    .line 14
    invoke-static {p0, v0}, LGj/A;->i0(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 p0, 0x0

    .line 20
    :goto_0
    if-eqz p0, :cond_2

    .line 21
    .line 22
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    sparse-switch v0, :sswitch_data_0

    .line 27
    .line 28
    .line 29
    goto :goto_2

    .line 30
    :sswitch_0
    const-string v0, "connect"

    .line 31
    .line 32
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result p0

    .line 36
    if-eqz p0, :cond_2

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :sswitch_1
    const-string v0, "music"

    .line 40
    .line 41
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result p0

    .line 45
    if-eqz p0, :cond_2

    .line 46
    .line 47
    sget-object p0, Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;->Music:Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;

    .line 48
    .line 49
    return-object p0

    .line 50
    :sswitch_2
    const-string v0, "link"

    .line 51
    .line 52
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result p0

    .line 56
    if-eqz p0, :cond_2

    .line 57
    .line 58
    :goto_1
    sget-object p0, Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;->ICloud:Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;

    .line 59
    .line 60
    return-object p0

    .line 61
    :sswitch_3
    const-string v0, "apps"

    .line 62
    .line 63
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result p0

    .line 67
    if-eqz p0, :cond_2

    .line 68
    .line 69
    sget-object p0, Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;->Arcade:Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;

    .line 70
    .line 71
    return-object p0

    .line 72
    :sswitch_4
    const-string v0, "tv"

    .line 73
    .line 74
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result p0

    .line 78
    if-eqz p0, :cond_2

    .line 79
    .line 80
    const-string p0, "tvc"

    .line 81
    .line 82
    invoke-virtual {p1, p0}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    if-eqz p0, :cond_1

    .line 87
    .line 88
    sget-object p0, Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;->TvChannels:Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;

    .line 89
    .line 90
    return-object p0

    .line 91
    :cond_1
    sget-object p0, Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;->TvPlus:Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;

    .line 92
    .line 93
    return-object p0

    .line 94
    :sswitch_5
    const-string v0, "fitness"

    .line 95
    .line 96
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    move-result p0

    .line 100
    if-eqz p0, :cond_2

    .line 101
    .line 102
    sget-object p0, Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;->FitnessPlus:Lcom/apple/mediaservices/amsuikit/pageview/PlacementType;

    .line 103
    .line 104
    return-object p0

    .line 105
    :cond_2
    :goto_2
    sget-object v1, Lcom/apple/mediaservices/amskit/AMSErrorCode$ChannelLink;->ChannelLinkFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$ChannelLink;

    .line 106
    .line 107
    const-string p0, "unknown placement for uri="

    .line 108
    .line 109
    invoke-static {p1, p0}, LJ3/C;->e(Landroid/net/Uri;Ljava/lang/String;)Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v2

    .line 113
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSException;

    .line 114
    .line 115
    const/4 v4, 0x0

    .line 116
    const/4 v5, 0x0

    .line 117
    const-string v3, ""

    .line 118
    .line 119
    invoke-direct/range {v0 .. v5}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSErrorCode;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V

    .line 120
    .line 121
    .line 122
    throw v0

    .line 123
    :sswitch_data_0
    .sparse-switch
        -0x32815a18 -> :sswitch_5
        0xe82 -> :sswitch_4
        0x2dca72 -> :sswitch_3
        0x32affa -> :sswitch_2
        0x636ee25 -> :sswitch_1
        0x38b478ea -> :sswitch_0
    .end sparse-switch
.end method
