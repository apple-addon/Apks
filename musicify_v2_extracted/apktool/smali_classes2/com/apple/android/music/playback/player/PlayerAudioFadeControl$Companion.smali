.class public final Lcom/apple/android/music/playback/player/PlayerAudioFadeControl$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\t\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u001c\u0010\u000f\u001a\u00020\u00102\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0008\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0008\u001a\u00020\u0007X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u000cX\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000cX\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000cX\u0082T\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0014\u001a\u00020\u0010\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0015\u0010\u0016\u00a8\u0006\u0017"
    }
    d2 = {
        "Lcom/apple/android/music/playback/player/PlayerAudioFadeControl$Companion;",
        "",
        "<init>",
        "()V",
        "TAG",
        "",
        "MAX_VOLUME",
        "",
        "MIN_VOLUME",
        "NUM_MESSAGES",
        "",
        "MAX_MS_BETWEEN_MESSAGES",
        "",
        "MIN_MS_BETWEEN_MESSAGES",
        "CROSS_POINT_TOLERANCE_US",
        "areSequentialItems",
        "",
        "fadeOutMediaItem",
        "Lcom/apple/android/music/playback/model/PlayerMediaItem;",
        "fadeInMediaItem",
        "supportsCrossFade",
        "getSupportsCrossFade",
        "()Z",
        "SV_MediaPlayback_fuseRelease"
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
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final areSequentialItems(Lcom/apple/android/music/playback/model/PlayerMediaItem;Lcom/apple/android/music/playback/model/PlayerMediaItem;)Z
    .locals 4

    .line 1
    const/4 p0, 0x0

    .line 2
    if-eqz p1, :cond_4

    .line 3
    .line 4
    if-eqz p2, :cond_4

    .line 5
    .line 6
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getAlbumSubscriptionStoreId()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-interface {p2}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getAlbumSubscriptionStoreId()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    if-eqz v0, :cond_4

    .line 15
    .line 16
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-nez v2, :cond_0

    .line 21
    .line 22
    return p0

    .line 23
    :cond_0
    if-eqz v1, :cond_4

    .line 24
    .line 25
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-nez v2, :cond_1

    .line 30
    .line 31
    return p0

    .line 32
    :cond_1
    invoke-virtual {v0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getAlbumDiscNumber()I

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    invoke-interface {p2}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getAlbumDiscNumber()I

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    const/4 v3, 0x1

    .line 45
    if-ne v1, v2, :cond_2

    .line 46
    .line 47
    move v1, v3

    .line 48
    goto :goto_0

    .line 49
    :cond_2
    move v1, p0

    .line 50
    :goto_0
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getAlbumTrackNumber()I

    .line 51
    .line 52
    .line 53
    move-result p1

    .line 54
    add-int/2addr p1, v3

    .line 55
    invoke-interface {p2}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getAlbumTrackNumber()I

    .line 56
    .line 57
    .line 58
    move-result p2

    .line 59
    if-ne p1, p2, :cond_3

    .line 60
    .line 61
    move p1, v3

    .line 62
    goto :goto_1

    .line 63
    :cond_3
    move p1, p0

    .line 64
    :goto_1
    if-eqz v0, :cond_4

    .line 65
    .line 66
    if-eqz v1, :cond_4

    .line 67
    .line 68
    if-eqz p1, :cond_4

    .line 69
    .line 70
    return v3

    .line 71
    :cond_4
    return p0
.end method

.method public final getSupportsCrossFade()Z
    .locals 0

    .line 1
    invoke-static {}, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->access$getSupportsCrossFade$cp()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method
