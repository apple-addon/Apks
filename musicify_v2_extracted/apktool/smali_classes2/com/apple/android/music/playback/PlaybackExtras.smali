.class public final Lcom/apple/android/music/playback/PlaybackExtras;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\n\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u00c7\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u001a\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0008\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0007J\u0014\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0007J%\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018H\u0007\u00a2\u0006\u0002\u0010\u001aJ\u001f\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00182\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0007\u00a2\u0006\u0002\u0010\u001cR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0008\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000c\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001d"
    }
    d2 = {
        "Lcom/apple/android/music/playback/PlaybackExtras;",
        "",
        "<init>",
        "()V",
        "PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_BIT_DEPTH",
        "",
        "PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_BIT_RATE",
        "PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_SAMPLE_RATE",
        "PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_CODEC_MIME_TYPE",
        "PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_CODECS",
        "PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_CHANNEL_COUNT",
        "PLAYBACK_STATE_EXTRA_AVAILABLE_TRACKS_TYPE",
        "PLAYBACK_STATE_EXTRA_AVAILABLE_TRACKS_ID",
        "PLAYBACK_STATE_EXTRA_AVAILABLE_TRACKS_LANGUAGE_TAG",
        "PLAYBACK_STATE_EXTRA_AVAILABLE_TRACKS_ROLE_FLAGS",
        "putPlaybackFormat",
        "",
        "bundle",
        "Landroid/os/Bundle;",
        "format",
        "Lcom/apple/android/music/playback/player/PlaybackFormat;",
        "readPlaybackFormat",
        "putAvailableTracks",
        "tracks",
        "",
        "Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;",
        "(Landroid/os/Bundle;[Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;)V",
        "readAvailableTracks",
        "(Landroid/os/Bundle;)[Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;",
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


# static fields
.field public static final $stable:I = 0x0

.field public static final INSTANCE:Lcom/apple/android/music/playback/PlaybackExtras;

.field public static final PLAYBACK_STATE_EXTRA_AVAILABLE_TRACKS_ID:Ljava/lang/String; = "com.apple.android.music.playback.playbackstate.EXTRA_AVAILABLE_TRACKS_ID"

.field public static final PLAYBACK_STATE_EXTRA_AVAILABLE_TRACKS_LANGUAGE_TAG:Ljava/lang/String; = "com.apple.android.music.playback.playbackstate.EXTRA_AVAILABLE_TRACKS_LANGUAGE_TAG"

.field public static final PLAYBACK_STATE_EXTRA_AVAILABLE_TRACKS_ROLE_FLAGS:Ljava/lang/String; = "com.apple.android.music.playback.playbackstate.EXTRA_AVAILABLE_TRACKS_ROLE_FLAGS"

.field public static final PLAYBACK_STATE_EXTRA_AVAILABLE_TRACKS_TYPE:Ljava/lang/String; = "com.apple.android.music.playback.playbackstate.EXTRA_AVAILABLE_TRACKS_TYPE"

.field public static final PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_BIT_DEPTH:Ljava/lang/String; = "com.apple.android.music.playback.playbackstate.PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_BIT_DEPTH"

.field public static final PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_BIT_RATE:Ljava/lang/String; = "com.apple.android.music.playback.playbackstate.PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_BIT_RATE"

.field public static final PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_CHANNEL_COUNT:Ljava/lang/String; = "com.apple.android.music.playback.playbackstate.PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_CHANNEL_COUNT"

.field public static final PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_CODECS:Ljava/lang/String; = "com.apple.android.music.playback.playbackstate.PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_CODECS"

.field public static final PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_CODEC_MIME_TYPE:Ljava/lang/String; = "com.apple.android.music.playback.playbackstate.PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_CODEC_MIME_TYPE"

.field public static final PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_SAMPLE_RATE:Ljava/lang/String; = "com.apple.android.music.playback.playbackstate.PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_SAMPLE_RATE"


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/PlaybackExtras;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/playback/PlaybackExtras;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/playback/PlaybackExtras;->INSTANCE:Lcom/apple/android/music/playback/PlaybackExtras;

    .line 7
    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final putAvailableTracks(Landroid/os/Bundle;[Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;)V
    .locals 5

    .line 1
    const-string v0, "bundle"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    array-length v0, p1

    .line 10
    new-array v1, v0, [I

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    move v3, v2

    .line 14
    :goto_0
    if-ge v3, v0, :cond_1

    .line 15
    .line 16
    aget-object v4, p1, v3

    .line 17
    .line 18
    invoke-virtual {v4}, Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;->getType()I

    .line 19
    .line 20
    .line 21
    move-result v4

    .line 22
    aput v4, v1, v3

    .line 23
    .line 24
    add-int/lit8 v3, v3, 0x1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    const-string v0, "com.apple.android.music.playback.playbackstate.EXTRA_AVAILABLE_TRACKS_TYPE"

    .line 28
    .line 29
    invoke-virtual {p0, v0, v1}, Landroid/os/BaseBundle;->putIntArray(Ljava/lang/String;[I)V

    .line 30
    .line 31
    .line 32
    array-length v0, p1

    .line 33
    new-array v1, v0, [I

    .line 34
    .line 35
    move v3, v2

    .line 36
    :goto_1
    if-ge v3, v0, :cond_2

    .line 37
    .line 38
    aget-object v4, p1, v3

    .line 39
    .line 40
    invoke-virtual {v4}, Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;->getId()I

    .line 41
    .line 42
    .line 43
    move-result v4

    .line 44
    aput v4, v1, v3

    .line 45
    .line 46
    add-int/lit8 v3, v3, 0x1

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_2
    const-string v0, "com.apple.android.music.playback.playbackstate.EXTRA_AVAILABLE_TRACKS_ID"

    .line 50
    .line 51
    invoke-virtual {p0, v0, v1}, Landroid/os/BaseBundle;->putIntArray(Ljava/lang/String;[I)V

    .line 52
    .line 53
    .line 54
    array-length v0, p1

    .line 55
    new-array v1, v0, [Ljava/lang/String;

    .line 56
    .line 57
    move v3, v2

    .line 58
    :goto_2
    if-ge v3, v0, :cond_3

    .line 59
    .line 60
    aget-object v4, p1, v3

    .line 61
    .line 62
    invoke-virtual {v4}, Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;->getLanguageTag()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v4

    .line 66
    aput-object v4, v1, v3

    .line 67
    .line 68
    add-int/lit8 v3, v3, 0x1

    .line 69
    .line 70
    goto :goto_2

    .line 71
    :cond_3
    const-string v0, "com.apple.android.music.playback.playbackstate.EXTRA_AVAILABLE_TRACKS_LANGUAGE_TAG"

    .line 72
    .line 73
    invoke-virtual {p0, v0, v1}, Landroid/os/BaseBundle;->putStringArray(Ljava/lang/String;[Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    array-length v0, p1

    .line 77
    new-array v1, v0, [I

    .line 78
    .line 79
    :goto_3
    if-ge v2, v0, :cond_4

    .line 80
    .line 81
    aget-object v3, p1, v2

    .line 82
    .line 83
    invoke-virtual {v3}, Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;->getRoleFlags()I

    .line 84
    .line 85
    .line 86
    move-result v3

    .line 87
    aput v3, v1, v2

    .line 88
    .line 89
    add-int/lit8 v2, v2, 0x1

    .line 90
    .line 91
    goto :goto_3

    .line 92
    :cond_4
    const-string p1, "com.apple.android.music.playback.playbackstate.EXTRA_AVAILABLE_TRACKS_ROLE_FLAGS"

    .line 93
    .line 94
    invoke-virtual {p0, p1, v1}, Landroid/os/BaseBundle;->putIntArray(Ljava/lang/String;[I)V

    .line 95
    .line 96
    .line 97
    return-void
.end method

.method public static final putPlaybackFormat(Landroid/os/Bundle;Lcom/apple/android/music/playback/player/PlaybackFormat;)V
    .locals 2

    .line 1
    const-string v0, "bundle"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    const-string v0, "com.apple.android.music.playback.playbackstate.PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_BIT_DEPTH"

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/apple/android/music/playback/player/PlaybackFormat;->getBitDepth()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    invoke-virtual {p0, v0, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 16
    .line 17
    .line 18
    const-string v0, "com.apple.android.music.playback.playbackstate.PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_BIT_RATE"

    .line 19
    .line 20
    invoke-virtual {p1}, Lcom/apple/android/music/playback/player/PlaybackFormat;->getBitRate()I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    invoke-virtual {p0, v0, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 25
    .line 26
    .line 27
    const-string v0, "com.apple.android.music.playback.playbackstate.PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_SAMPLE_RATE"

    .line 28
    .line 29
    invoke-virtual {p1}, Lcom/apple/android/music/playback/player/PlaybackFormat;->getSampleRate()I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    invoke-virtual {p0, v0, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 34
    .line 35
    .line 36
    const-string v0, "com.apple.android.music.playback.playbackstate.PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_CODEC_MIME_TYPE"

    .line 37
    .line 38
    invoke-virtual {p1}, Lcom/apple/android/music/playback/player/PlaybackFormat;->getCodecMimeType()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-virtual {p0, v0, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    const-string v0, "com.apple.android.music.playback.playbackstate.PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_CODECS"

    .line 46
    .line 47
    invoke-virtual {p1}, Lcom/apple/android/music/playback/player/PlaybackFormat;->getCodecs()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-virtual {p0, v0, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    const-string v0, "com.apple.android.music.playback.playbackstate.PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_CHANNEL_COUNT"

    .line 55
    .line 56
    invoke-virtual {p1}, Lcom/apple/android/music/playback/player/PlaybackFormat;->getChannelCount()I

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    invoke-virtual {p0, v0, p1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 61
    .line 62
    .line 63
    return-void
.end method

.method public static final readAvailableTracks(Landroid/os/Bundle;)[Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;
    .locals 11

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p0, :cond_0

    .line 3
    .line 4
    return-object v0

    .line 5
    :cond_0
    const-string v1, "com.apple.android.music.playback.playbackstate.EXTRA_AVAILABLE_TRACKS_TYPE"

    .line 6
    .line 7
    invoke-virtual {p0, v1}, Landroid/os/BaseBundle;->getIntArray(Ljava/lang/String;)[I

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    if-nez v1, :cond_1

    .line 12
    .line 13
    return-object v0

    .line 14
    :cond_1
    const-string v2, "com.apple.android.music.playback.playbackstate.EXTRA_AVAILABLE_TRACKS_ID"

    .line 15
    .line 16
    invoke-virtual {p0, v2}, Landroid/os/BaseBundle;->getIntArray(Ljava/lang/String;)[I

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    if-nez v2, :cond_2

    .line 21
    .line 22
    return-object v0

    .line 23
    :cond_2
    const-string v3, "com.apple.android.music.playback.playbackstate.EXTRA_AVAILABLE_TRACKS_LANGUAGE_TAG"

    .line 24
    .line 25
    invoke-virtual {p0, v3}, Landroid/os/BaseBundle;->getStringArray(Ljava/lang/String;)[Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    if-nez v3, :cond_3

    .line 30
    .line 31
    return-object v0

    .line 32
    :cond_3
    const-string v4, "com.apple.android.music.playback.playbackstate.EXTRA_AVAILABLE_TRACKS_ROLE_FLAGS"

    .line 33
    .line 34
    invoke-virtual {p0, v4}, Landroid/os/BaseBundle;->getIntArray(Ljava/lang/String;)[I

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    if-nez p0, :cond_4

    .line 39
    .line 40
    return-object v0

    .line 41
    :cond_4
    array-length v4, v1

    .line 42
    array-length v5, v2

    .line 43
    if-ne v5, v4, :cond_6

    .line 44
    .line 45
    array-length v5, v3

    .line 46
    if-ne v5, v4, :cond_6

    .line 47
    .line 48
    array-length v5, p0

    .line 49
    if-eq v5, v4, :cond_5

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_5
    new-array v0, v4, [Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;

    .line 53
    .line 54
    const/4 v5, 0x0

    .line 55
    :goto_0
    if-ge v5, v4, :cond_6

    .line 56
    .line 57
    new-instance v6, Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;

    .line 58
    .line 59
    aget v7, v1, v5

    .line 60
    .line 61
    aget v8, v2, v5

    .line 62
    .line 63
    aget-object v9, v3, v5

    .line 64
    .line 65
    aget v10, p0, v5

    .line 66
    .line 67
    invoke-direct {v6, v7, v8, v9, v10}, Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;-><init>(IILjava/lang/String;I)V

    .line 68
    .line 69
    .line 70
    aput-object v6, v0, v5

    .line 71
    .line 72
    add-int/lit8 v5, v5, 0x1

    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_6
    :goto_1
    return-object v0
.end method

.method public static final readPlaybackFormat(Landroid/os/Bundle;)Lcom/apple/android/music/playback/player/PlaybackFormat;
    .locals 3

    .line 1
    if-eqz p0, :cond_3

    .line 2
    .line 3
    const-string v0, "com.apple.android.music.playback.playbackstate.PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_CODEC_MIME_TYPE"

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    goto :goto_1

    .line 12
    :cond_0
    new-instance v1, Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;

    .line 13
    .line 14
    invoke-direct {v1}, Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;-><init>()V

    .line 15
    .line 16
    .line 17
    const-string v2, "com.apple.android.music.playback.playbackstate.PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_BIT_DEPTH"

    .line 18
    .line 19
    invoke-virtual {p0, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    invoke-virtual {v1, v2}, Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;->bitDepth(I)Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;

    .line 24
    .line 25
    .line 26
    const-string v2, "com.apple.android.music.playback.playbackstate.PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_BIT_RATE"

    .line 27
    .line 28
    invoke-virtual {p0, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    invoke-virtual {v1, v2}, Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;->bitRate(I)Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;

    .line 33
    .line 34
    .line 35
    const-string v2, "com.apple.android.music.playback.playbackstate.PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_SAMPLE_RATE"

    .line 36
    .line 37
    invoke-virtual {p0, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    invoke-virtual {v1, v2}, Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;->sampleRate(I)Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    const-string v2, ""

    .line 49
    .line 50
    if-nez v0, :cond_1

    .line 51
    .line 52
    move-object v0, v2

    .line 53
    :cond_1
    invoke-virtual {v1, v0}, Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;->codecMimeType(Ljava/lang/String;)Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;

    .line 54
    .line 55
    .line 56
    const-string v0, "com.apple.android.music.playback.playbackstate.PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_CODECS"

    .line 57
    .line 58
    invoke-virtual {p0, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    if-nez v0, :cond_2

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_2
    move-object v2, v0

    .line 66
    :goto_0
    invoke-virtual {v1, v2}, Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;->codecs(Ljava/lang/String;)Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;

    .line 67
    .line 68
    .line 69
    const-string v0, "com.apple.android.music.playback.playbackstate.PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_CHANNEL_COUNT"

    .line 70
    .line 71
    invoke-virtual {p0, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 72
    .line 73
    .line 74
    move-result p0

    .line 75
    invoke-virtual {v1, p0}, Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;->channelCount(I)Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;

    .line 76
    .line 77
    .line 78
    invoke-virtual {v1}, Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;->build()Lcom/apple/android/music/playback/player/PlaybackFormat;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    return-object p0

    .line 83
    :cond_3
    :goto_1
    const/4 p0, 0x0

    .line 84
    return-object p0
.end method
