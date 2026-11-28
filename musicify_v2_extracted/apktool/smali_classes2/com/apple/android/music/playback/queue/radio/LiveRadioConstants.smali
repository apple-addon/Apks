.class public Lcom/apple/android/music/playback/queue/radio/LiveRadioConstants;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static AMR_4:Ljava/lang/String; = "ra.1740613859"

.field public static AMR_5:Ljava/lang/String; = "ra.1740613864"

.field public static AMR_6:Ljava/lang/String; = "ra.1740614260"

.field public static APPLE_MUSIC_1_STATION_ID:Ljava/lang/String; = "ra.978194965"

.field public static APPLE_MUSIC_COUNTRY_STATION_ID:Ljava/lang/String; = "ra.1498157166"

.field public static APPLE_MUSIC_HITS_STATION_ID:Ljava/lang/String; = "ra.1498155548"

.field public static APPLE_MUSIC_WIDEVINE_DRM:Ljava/lang/String; = "widevine"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static isAppleMusicLiveRadio(Ljava/lang/String;)Z
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/playback/queue/radio/LiveRadioConstants;->APPLE_MUSIC_1_STATION_ID:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    sget-object v0, Lcom/apple/android/music/playback/queue/radio/LiveRadioConstants;->APPLE_MUSIC_COUNTRY_STATION_ID:Ljava/lang/String;

    .line 10
    .line 11
    invoke-virtual {v0, p0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_1

    .line 16
    .line 17
    sget-object v0, Lcom/apple/android/music/playback/queue/radio/LiveRadioConstants;->APPLE_MUSIC_HITS_STATION_ID:Ljava/lang/String;

    .line 18
    .line 19
    invoke-virtual {v0, p0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_1

    .line 24
    .line 25
    sget-object v0, Lcom/apple/android/music/playback/queue/radio/LiveRadioConstants;->AMR_4:Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {v0, p0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-nez v0, :cond_1

    .line 32
    .line 33
    sget-object v0, Lcom/apple/android/music/playback/queue/radio/LiveRadioConstants;->AMR_5:Ljava/lang/String;

    .line 34
    .line 35
    invoke-virtual {v0, p0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-nez v0, :cond_1

    .line 40
    .line 41
    sget-object v0, Lcom/apple/android/music/playback/queue/radio/LiveRadioConstants;->AMR_6:Ljava/lang/String;

    .line 42
    .line 43
    invoke-virtual {v0, p0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 44
    .line 45
    .line 46
    move-result p0

    .line 47
    if-eqz p0, :cond_0

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_0
    const/4 p0, 0x0

    .line 51
    return p0

    .line 52
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 53
    return p0
.end method
