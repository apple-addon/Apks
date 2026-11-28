.class public final Lcom/apple/android/music/model/subscription/MusicReason$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/model/subscription/MusicReason;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a8\u0006\u0008"
    }
    d2 = {
        "Lcom/apple/android/music/model/subscription/MusicReason$Companion;",
        "",
        "<init>",
        "()V",
        "fromString",
        "Lcom/apple/android/music/model/subscription/MusicReason;",
        "value",
        "",
        "app_fuseRelease"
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
    invoke-direct {p0}, Lcom/apple/android/music/model/subscription/MusicReason$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final fromString(Ljava/lang/String;)Lcom/apple/android/music/model/subscription/MusicReason;
    .locals 0

    .line 1
    if-eqz p1, :cond_7

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    sparse-switch p0, :sswitch_data_0

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :sswitch_0
    const-string p0, "Family"

    .line 12
    .line 13
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    if-nez p0, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    sget-object p0, Lcom/apple/android/music/model/subscription/MusicReason;->FAMILY:Lcom/apple/android/music/model/subscription/MusicReason;

    .line 21
    .line 22
    return-object p0

    .line 23
    :sswitch_1
    const-string p0, "Individual"

    .line 24
    .line 25
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    if-nez p0, :cond_1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    sget-object p0, Lcom/apple/android/music/model/subscription/MusicReason;->INDIVIDUAL:Lcom/apple/android/music/model/subscription/MusicReason;

    .line 33
    .line 34
    return-object p0

    .line 35
    :sswitch_2
    const-string p0, "InvalidToken"

    .line 36
    .line 37
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result p0

    .line 41
    if-nez p0, :cond_2

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_2
    sget-object p0, Lcom/apple/android/music/model/subscription/MusicReason;->INVALID_TOKEN:Lcom/apple/android/music/model/subscription/MusicReason;

    .line 45
    .line 46
    return-object p0

    .line 47
    :sswitch_3
    const-string p0, "StudentIndividual"

    .line 48
    .line 49
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result p0

    .line 53
    if-nez p0, :cond_3

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_3
    sget-object p0, Lcom/apple/android/music/model/subscription/MusicReason;->STUDENT_INDIVIDUAL:Lcom/apple/android/music/model/subscription/MusicReason;

    .line 57
    .line 58
    return-object p0

    .line 59
    :sswitch_4
    const-string p0, "NotLoggedIn"

    .line 60
    .line 61
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result p0

    .line 65
    if-nez p0, :cond_4

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_4
    sget-object p0, Lcom/apple/android/music/model/subscription/MusicReason;->NOT_LOGGED_IN:Lcom/apple/android/music/model/subscription/MusicReason;

    .line 69
    .line 70
    return-object p0

    .line 71
    :sswitch_5
    const-string p0, "Member"

    .line 72
    .line 73
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result p0

    .line 77
    if-nez p0, :cond_5

    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_5
    sget-object p0, Lcom/apple/android/music/model/subscription/MusicReason;->MEMBER:Lcom/apple/android/music/model/subscription/MusicReason;

    .line 81
    .line 82
    return-object p0

    .line 83
    :sswitch_6
    const-string p0, "Carrier"

    .line 84
    .line 85
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    move-result p0

    .line 89
    if-nez p0, :cond_6

    .line 90
    .line 91
    goto :goto_0

    .line 92
    :cond_6
    sget-object p0, Lcom/apple/android/music/model/subscription/MusicReason;->CARRIER:Lcom/apple/android/music/model/subscription/MusicReason;

    .line 93
    .line 94
    return-object p0

    .line 95
    :cond_7
    :goto_0
    const/4 p0, 0x0

    .line 96
    return-object p0

    .line 97
    :sswitch_data_0
    .sparse-switch
        -0x7bbc8928 -> :sswitch_6
        -0x76d88946 -> :sswitch_5
        -0xb2c25e6 -> :sswitch_4
        -0x3330cec -> :sswitch_3
        0x289ace62 -> :sswitch_2
        0x740f7eb9 -> :sswitch_1
        0x7cfd4784 -> :sswitch_0
    .end sparse-switch
.end method
