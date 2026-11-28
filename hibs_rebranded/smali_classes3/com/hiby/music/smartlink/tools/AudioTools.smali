.class public Lcom/hiby/music/smartlink/tools/AudioTools;
.super Ljava/lang/Object;
.source "SourceFile"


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

.method private static getAudioManager(Landroid/content/Context;)Landroid/media/AudioManager;
    .locals 1

    .line 1
    const-string v0, "audio"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Landroid/media/AudioManager;

    .line 8
    .line 9
    return-object p0
.end method

.method public static getCurMusicVolume(Landroid/content/Context;)I
    .locals 1

    .line 1
    invoke-static {p0}, Lcom/hiby/music/smartlink/tools/AudioTools;->getAudioManager(Landroid/content/Context;)Landroid/media/AudioManager;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x3

    .line 6
    invoke-virtual {p0, v0}, Landroid/media/AudioManager;->getStreamVolume(I)I

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    return p0
.end method

.method public static getMaxMusicVolume(Landroid/content/Context;)I
    .locals 1

    .line 1
    invoke-static {p0}, Lcom/hiby/music/smartlink/tools/AudioTools;->getAudioManager(Landroid/content/Context;)Landroid/media/AudioManager;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x3

    .line 6
    invoke-virtual {p0, v0}, Landroid/media/AudioManager;->getStreamMaxVolume(I)I

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    return p0
.end method

.method public static setCurMusicVolume(Landroid/content/Context;I)I
    .locals 2

    .line 1
    invoke-static {p0}, Lcom/hiby/music/smartlink/tools/AudioTools;->getAudioManager(Landroid/content/Context;)Landroid/media/AudioManager;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x3

    .line 6
    invoke-virtual {p0, v0}, Landroid/media/AudioManager;->getStreamMaxVolume(I)I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-gez p1, :cond_0

    .line 11
    .line 12
    const/4 p1, 0x0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    if-le p1, v1, :cond_1

    .line 15
    .line 16
    move p1, v1

    .line 17
    :cond_1
    :goto_0
    const/4 v1, 0x5

    .line 18
    invoke-virtual {p0, v0, p1, v1}, Landroid/media/AudioManager;->setStreamVolume(III)V

    .line 19
    .line 20
    .line 21
    return p1
.end method

.method public static setMusicVolumeDown(Landroid/content/Context;)V
    .locals 3

    .line 1
    invoke-static {p0}, Lcom/hiby/music/smartlink/tools/AudioTools;->getAudioManager(Landroid/content/Context;)Landroid/media/AudioManager;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 v0, -0x1

    .line 6
    const/4 v1, 0x5

    .line 7
    const/4 v2, 0x3

    .line 8
    invoke-virtual {p0, v2, v0, v1}, Landroid/media/AudioManager;->adjustStreamVolume(III)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public static setMusicVolumeUp(Landroid/content/Context;)V
    .locals 3

    .line 1
    invoke-static {p0}, Lcom/hiby/music/smartlink/tools/AudioTools;->getAudioManager(Landroid/content/Context;)Landroid/media/AudioManager;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x1

    .line 6
    const/4 v1, 0x5

    .line 7
    const/4 v2, 0x3

    .line 8
    invoke-virtual {p0, v2, v0, v1}, Landroid/media/AudioManager;->adjustStreamVolume(III)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
