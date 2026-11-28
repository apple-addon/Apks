.class public final Lcom/apple/android/music/model/subscription/MusicStatus$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/model/subscription/MusicStatus;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0002\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\u00052\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u0005\u00a8\u0006\t"
    }
    d2 = {
        "Lcom/apple/android/music/model/subscription/MusicStatus$Companion;",
        "",
        "<init>",
        "()V",
        "fromString",
        "Lcom/apple/android/music/model/subscription/MusicStatus;",
        "value",
        "",
        "default",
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
    invoke-direct {p0}, Lcom/apple/android/music/model/subscription/MusicStatus$Companion;-><init>()V

    return-void
.end method

.method public static synthetic fromString$default(Lcom/apple/android/music/model/subscription/MusicStatus$Companion;Ljava/lang/String;Lcom/apple/android/music/model/subscription/MusicStatus;ILjava/lang/Object;)Lcom/apple/android/music/model/subscription/MusicStatus;
    .locals 0

    .line 1
    and-int/lit8 p3, p3, 0x2

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    sget-object p2, Lcom/apple/android/music/model/subscription/MusicStatus;->DISABLED:Lcom/apple/android/music/model/subscription/MusicStatus;

    .line 6
    .line 7
    :cond_0
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/model/subscription/MusicStatus$Companion;->fromString(Ljava/lang/String;Lcom/apple/android/music/model/subscription/MusicStatus;)Lcom/apple/android/music/model/subscription/MusicStatus;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method


# virtual methods
.method public final fromString(Ljava/lang/String;Lcom/apple/android/music/model/subscription/MusicStatus;)Lcom/apple/android/music/model/subscription/MusicStatus;
    .locals 0

    .line 1
    const-string p0, "default"

    .line 2
    .line 3
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-eqz p1, :cond_4

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    sparse-switch p0, :sswitch_data_0

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :sswitch_0
    const-string p0, "Disabled"

    .line 17
    .line 18
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    if-nez p0, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    sget-object p0, Lcom/apple/android/music/model/subscription/MusicStatus;->DISABLED:Lcom/apple/android/music/model/subscription/MusicStatus;

    .line 26
    .line 27
    return-object p0

    .line 28
    :sswitch_1
    const-string p0, "Glide"

    .line 29
    .line 30
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result p0

    .line 34
    if-nez p0, :cond_1

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    sget-object p0, Lcom/apple/android/music/model/subscription/MusicStatus;->GLIDE:Lcom/apple/android/music/model/subscription/MusicStatus;

    .line 38
    .line 39
    return-object p0

    .line 40
    :sswitch_2
    const-string p0, "Enabled"

    .line 41
    .line 42
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result p0

    .line 46
    if-nez p0, :cond_2

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_2
    sget-object p0, Lcom/apple/android/music/model/subscription/MusicStatus;->ENABLED:Lcom/apple/android/music/model/subscription/MusicStatus;

    .line 50
    .line 51
    return-object p0

    .line 52
    :sswitch_3
    const-string p0, "Unlinked"

    .line 53
    .line 54
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result p0

    .line 58
    if-nez p0, :cond_3

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_3
    sget-object p0, Lcom/apple/android/music/model/subscription/MusicStatus;->UNLINKED:Lcom/apple/android/music/model/subscription/MusicStatus;

    .line 62
    .line 63
    return-object p0

    .line 64
    :cond_4
    :goto_0
    return-object p2

    .line 65
    :sswitch_data_0
    .sparse-switch
        -0x907fdee -> :sswitch_3
        0x3482321 -> :sswitch_2
        0x41b3385 -> :sswitch_1
        0x14009e9c -> :sswitch_0
    .end sparse-switch
.end method
