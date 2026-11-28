.class public Lcom/apple/android/music/playback/player/PlayerTrackSelector;
.super Lcom/google/android/exoplayer2/trackselection/DefaultTrackSelector;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/player/PlayerTrackSelector$FormatScore;
    }
.end annotation


# static fields
.field private static final FORMAT_HIGH_BITRATE_LIMIT:I = 0x927c0

.field private static final FORMAT_SUPPORT_MASK:I = 0x7

.field public static final SECURITY_LEVEL_PROPERTY_KEY:Ljava/lang/String; = "securityLevel"

.field private static final TAG:Ljava/lang/String; = "PlayerTrackSelector"

.field public static final WIDEVINE_L3:Ljava/lang/String; = "L3"


# instance fields
.field private final audioCapabilities:Lcom/google/android/exoplayer2/audio/AudioCapabilities;

.field private final fadeControl:Lcom/google/android/exoplayer2/AudioFadeControl;

.field private player:Lcom/apple/android/music/playback/player/MediaPlayer;

.field private final playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

.field private queueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

.field private final renderers:[Lcom/google/android/exoplayer2/Renderer;

.field private targetedTrackFormat:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/Long;",
            "Lcom/google/android/exoplayer2/Format;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;Lcom/google/android/exoplayer2/AudioFadeControl;[Lcom/google/android/exoplayer2/Renderer;Lcom/google/android/exoplayer2/audio/AudioCapabilities;)V
    .locals 2

    .line 1
    invoke-interface {p1}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->getApplicationContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {p1}, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->buildAdaptiveTrackSelectionFactory(Lcom/apple/android/music/playback/player/MediaPlayerContext;)Lcom/google/android/exoplayer2/trackselection/TrackSelection$Factory;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-direct {p0, v0, v1}, Lcom/google/android/exoplayer2/trackselection/DefaultTrackSelector;-><init>(Landroid/content/Context;Lcom/google/android/exoplayer2/trackselection/TrackSelection$Factory;)V

    .line 10
    .line 11
    .line 12
    new-instance v0, Ljava/util/HashMap;

    .line 13
    .line 14
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->targetedTrackFormat:Ljava/util/HashMap;

    .line 18
    .line 19
    iput-object p1, p0, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 20
    .line 21
    iput-object p2, p0, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->fadeControl:Lcom/google/android/exoplayer2/AudioFadeControl;

    .line 22
    .line 23
    iput-object p3, p0, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->renderers:[Lcom/google/android/exoplayer2/Renderer;

    .line 24
    .line 25
    const/4 p1, 0x0

    .line 26
    iput-object p1, p0, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 27
    .line 28
    iput-object p1, p0, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->queueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 29
    .line 30
    iput-object p4, p0, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->audioCapabilities:Lcom/google/android/exoplayer2/audio/AudioCapabilities;

    .line 31
    .line 32
    return-void
.end method

.method public static synthetic a(Lcom/apple/android/music/playback/player/PlayerTrackSelector;Lcom/google/android/exoplayer2/Format;)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->isDolbyAtmosStream(Lcom/google/android/exoplayer2/Format;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic b(Lcom/google/android/exoplayer2/util/Predicate;Lcom/google/android/exoplayer2/Format;)Z
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->lambda$getSpatialAudioAdaptiveTracks$1(Lcom/google/android/exoplayer2/util/Predicate;Lcom/google/android/exoplayer2/Format;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static buildAdaptiveTrackSelectionFactory(Lcom/apple/android/music/playback/player/MediaPlayerContext;)Lcom/google/android/exoplayer2/trackselection/TrackSelection$Factory;
    .locals 0

    .line 1
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getInstance()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->isAdaptiveVariantSelectionEnabled()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    new-instance p0, Lcom/google/android/exoplayer2/trackselection/AdaptiveTrackSelection$Factory;

    .line 12
    .line 13
    invoke-direct {p0}, Lcom/google/android/exoplayer2/trackselection/AdaptiveTrackSelection$Factory;-><init>()V

    .line 14
    .line 15
    .line 16
    return-object p0

    .line 17
    :cond_0
    new-instance p0, Lcom/apple/android/music/playback/player/BandwidthFixedTrackSelectionFactory;

    .line 18
    .line 19
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/BandwidthFixedTrackSelectionFactory;-><init>()V

    .line 20
    .line 21
    .line 22
    return-object p0
.end method

.method public static synthetic c(Lcom/google/android/exoplayer2/Format;)Z
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->isAac(Lcom/google/android/exoplayer2/Format;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private containsVariant(Lcom/google/android/exoplayer2/source/TrackGroup;Lcom/google/android/exoplayer2/util/Predicate;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/android/exoplayer2/source/TrackGroup;",
            "Lcom/google/android/exoplayer2/util/Predicate<",
            "Lcom/google/android/exoplayer2/Format;",
            ">;)Z"
        }
    .end annotation

    .line 1
    const/4 p0, 0x0

    .line 2
    move v0, p0

    .line 3
    :goto_0
    iget v1, p1, Lcom/google/android/exoplayer2/source/TrackGroup;->length:I

    .line 4
    .line 5
    if-ge v0, v1, :cond_1

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Lcom/google/android/exoplayer2/source/TrackGroup;->getFormat(I)Lcom/google/android/exoplayer2/Format;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-interface {p2, v1}, Lcom/google/android/exoplayer2/util/Predicate;->evaluate(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    const/4 p0, 0x1

    .line 18
    return p0

    .line 19
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    return p0
.end method

.method public static synthetic d(ZLcom/google/android/exoplayer2/Format;)Z
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->lambda$getLosslessAdaptiveVariants$3(ZLcom/google/android/exoplayer2/Format;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic e(Lcom/apple/android/music/playback/player/PlayerTrackSelector;Lcom/google/android/exoplayer2/Format;)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->lambda$getDolbyAudioPredicate$2(Lcom/google/android/exoplayer2/Format;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic f(Ljava/util/Set;Lcom/google/android/exoplayer2/Format;)Z
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->lambda$getForcedVariantSelections$6(Ljava/util/Set;Lcom/google/android/exoplayer2/Format;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic g(Lcom/apple/android/music/playback/player/PlayerTrackSelector;Lcom/google/android/exoplayer2/Format;)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->isDolbyAudioStream(Lcom/google/android/exoplayer2/Format;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private getAacAdaptiveVariants(Lcom/google/android/exoplayer2/source/TrackGroup;[ILcom/google/android/exoplayer2/trackselection/DefaultTrackSelector$Parameters;)Ljava/util/ArrayList;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/android/exoplayer2/source/TrackGroup;",
            "[I",
            "Lcom/google/android/exoplayer2/trackselection/DefaultTrackSelector$Parameters;",
            ")",
            "Ljava/util/ArrayList<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, LH4/a;

    .line 7
    .line 8
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 9
    .line 10
    .line 11
    iget-object v2, p0, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 12
    .line 13
    const/4 v3, 0x0

    .line 14
    invoke-interface {v2, v3}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->getPreferredVariant(Z)I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    const/4 v4, 0x1

    .line 19
    if-lt v2, v4, :cond_0

    .line 20
    .line 21
    move v3, v4

    .line 22
    :cond_0
    new-instance v2, LJ4/C3;

    .line 23
    .line 24
    invoke-direct {v2, v3}, LJ4/C3;-><init>(Z)V

    .line 25
    .line 26
    .line 27
    invoke-direct {p0, p1, v1}, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->containsVariant(Lcom/google/android/exoplayer2/source/TrackGroup;Lcom/google/android/exoplayer2/util/Predicate;)Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-eqz v1, :cond_1

    .line 32
    .line 33
    invoke-direct {p0, p1, p2, p3, v2}, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->selectVariants(Lcom/google/android/exoplayer2/source/TrackGroup;[ILcom/google/android/exoplayer2/trackselection/DefaultTrackSelector$Parameters;Lcom/google/android/exoplayer2/util/Predicate;)Ljava/util/ArrayList;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    :cond_1
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 38
    .line 39
    .line 40
    return-object v0
.end method

.method private getCurrentItem(Lcom/google/android/exoplayer2/source/MediaSource$MediaPeriodId;)Lcom/apple/android/music/playback/model/PlayerMediaItem;
    .locals 3

    .line 1
    iget-object p1, p1, Lcom/google/android/exoplayer2/source/MediaSource$MediaPeriodId;->periodUid:Ljava/lang/Object;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-nez p1, :cond_0

    .line 5
    .line 6
    return-object v0

    .line 7
    :cond_0
    :try_start_0
    check-cast p1, Ljava/lang/Long;

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 10
    .line 11
    .line 12
    move-result-wide v1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 13
    iget-object p1, p0, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->queueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 14
    .line 15
    invoke-interface {p1, v1, v2}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->indexOfId(J)I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-ltz p1, :cond_3

    .line 20
    .line 21
    iget-object v1, p0, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->queueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 22
    .line 23
    invoke-interface {v1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getItemCount()I

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-lt p1, v1, :cond_1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->queueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 31
    .line 32
    invoke-interface {p0, p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getItemAtIndex(I)Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    if-nez p0, :cond_2

    .line 37
    .line 38
    return-object v0

    .line 39
    :cond_2
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    return-object p0

    .line 44
    :cond_3
    :goto_0
    return-object v0

    .line 45
    :catch_0
    move-exception p0

    .line 46
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    return-object v0
.end method

.method private getDolbyAudioPredicate(Lcom/google/android/exoplayer2/source/TrackGroup;)Lcom/google/android/exoplayer2/util/Predicate;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/android/exoplayer2/source/TrackGroup;",
            ")",
            "Lcom/google/android/exoplayer2/util/Predicate<",
            "Lcom/google/android/exoplayer2/Format;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->isHighBitrateAtmosEnabled()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    new-instance v1, LG8/i;

    .line 8
    .line 9
    const/4 v2, 0x5

    .line 10
    invoke-direct {v1, p0, v2}, LG8/i;-><init>(Ljava/lang/Object;I)V

    .line 11
    .line 12
    .line 13
    invoke-direct {p0, p1, v1}, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->containsVariant(Lcom/google/android/exoplayer2/source/TrackGroup;Lcom/google/android/exoplayer2/util/Predicate;)Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    new-instance v2, LJ4/U;

    .line 18
    .line 19
    invoke-direct {v2, p0}, LJ4/U;-><init>(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    invoke-direct {p0, p1, v2}, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->containsVariant(Lcom/google/android/exoplayer2/source/TrackGroup;Lcom/google/android/exoplayer2/util/Predicate;)Z

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->isDolbyAtmosEnabled()Z

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    if-eqz v2, :cond_1

    .line 31
    .line 32
    if-eqz v1, :cond_1

    .line 33
    .line 34
    if-eqz v0, :cond_0

    .line 35
    .line 36
    new-instance p1, LG8/i;

    .line 37
    .line 38
    const/4 v0, 0x5

    .line 39
    invoke-direct {p1, p0, v0}, LG8/i;-><init>(Ljava/lang/Object;I)V

    .line 40
    .line 41
    .line 42
    return-object p1

    .line 43
    :cond_0
    new-instance p1, LG8/k;

    .line 44
    .line 45
    invoke-direct {p1, p0}, LG8/k;-><init>(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    return-object p1

    .line 49
    :cond_1
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->isDolbyAudioEnabled()Z

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    if-eqz v0, :cond_2

    .line 54
    .line 55
    if-eqz p1, :cond_2

    .line 56
    .line 57
    new-instance p1, LJ4/U;

    .line 58
    .line 59
    invoke-direct {p1, p0}, LJ4/U;-><init>(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    return-object p1

    .line 63
    :cond_2
    const/4 p0, 0x0

    .line 64
    return-object p0
.end method

.method private getDownloadedAdaptiveVariants(Lcom/google/android/exoplayer2/source/TrackGroup;[ILcom/google/android/exoplayer2/trackselection/DefaultTrackSelector$Parameters;)Ljava/util/ArrayList;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/android/exoplayer2/source/TrackGroup;",
            "[I",
            "Lcom/google/android/exoplayer2/trackselection/DefaultTrackSelector$Parameters;",
            ")",
            "Ljava/util/ArrayList<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/player/u;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2, p3}, Lcom/apple/android/music/playback/player/u;-><init>(Lcom/apple/android/music/playback/player/PlayerTrackSelector;Lcom/google/android/exoplayer2/source/TrackGroup;[ILcom/google/android/exoplayer2/trackselection/DefaultTrackSelector$Parameters;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1, p2, p3, v0}, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->selectVariants(Lcom/google/android/exoplayer2/source/TrackGroup;[ILcom/google/android/exoplayer2/trackselection/DefaultTrackSelector$Parameters;Lcom/google/android/exoplayer2/util/Predicate;)Ljava/util/ArrayList;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method private getForcedVariantSelections(Lcom/google/android/exoplayer2/source/TrackGroup;[ILcom/google/android/exoplayer2/trackselection/DefaultTrackSelector$Parameters;)Ljava/util/ArrayList;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/android/exoplayer2/source/TrackGroup;",
            "[I",
            "Lcom/google/android/exoplayer2/trackselection/DefaultTrackSelector$Parameters;",
            ")",
            "Ljava/util/ArrayList<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 7
    .line 8
    invoke-interface {v1}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->getForceSelectedTrackVariants()Ljava/util/Set;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    const-string v2, ", "

    .line 13
    .line 14
    invoke-static {v2, v1}, Ljava/lang/String;->join(Ljava/lang/CharSequence;Ljava/lang/Iterable;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    iget-object v2, p0, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 18
    .line 19
    invoke-interface {v2}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->isForceTrackSelectionEnabled()Z

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    if-eqz v2, :cond_1

    .line 24
    .line 25
    invoke-interface {v1}, Ljava/util/Set;->isEmpty()Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-eqz v2, :cond_0

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    new-instance v0, LJ4/N0;

    .line 33
    .line 34
    const/16 v2, 0x9

    .line 35
    .line 36
    invoke-direct {v0, v1, v2}, LJ4/N0;-><init>(Ljava/lang/Object;I)V

    .line 37
    .line 38
    .line 39
    invoke-direct {p0, p1, p2, p3, v0}, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->selectVariants(Lcom/google/android/exoplayer2/source/TrackGroup;[ILcom/google/android/exoplayer2/trackselection/DefaultTrackSelector$Parameters;Lcom/google/android/exoplayer2/util/Predicate;)Ljava/util/ArrayList;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 44
    .line 45
    .line 46
    return-object p0

    .line 47
    :cond_1
    :goto_0
    return-object v0
.end method

.method public static getFormatSupport(I)I
    .locals 0
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "WrongConstant"
        }
    .end annotation

    .line 1
    and-int/lit8 p0, p0, 0x7

    .line 2
    .line 3
    return p0
.end method

.method private getLosslessAdaptiveVariants(Lcom/google/android/exoplayer2/source/TrackGroup;[ILcom/google/android/exoplayer2/trackselection/DefaultTrackSelector$Parameters;)Ljava/util/ArrayList;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/android/exoplayer2/source/TrackGroup;",
            "[I",
            "Lcom/google/android/exoplayer2/trackselection/DefaultTrackSelector$Parameters;",
            ")",
            "Ljava/util/ArrayList<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    invoke-interface {v1, v2}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->getPreferredVariant(Z)I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    const/4 v3, 0x2

    .line 14
    const/4 v4, 0x1

    .line 15
    const/4 v5, 0x3

    .line 16
    if-eq v1, v3, :cond_1

    .line 17
    .line 18
    if-ne v1, v5, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move v3, v2

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    :goto_0
    move v3, v4

    .line 24
    :goto_1
    if-ne v1, v5, :cond_2

    .line 25
    .line 26
    move v2, v4

    .line 27
    :cond_2
    if-nez v3, :cond_3

    .line 28
    .line 29
    return-object v0

    .line 30
    :cond_3
    new-instance v1, Lcom/apple/android/music/playback/player/v;

    .line 31
    .line 32
    invoke-direct {v1, v2}, Lcom/apple/android/music/playback/player/v;-><init>(Z)V

    .line 33
    .line 34
    .line 35
    invoke-direct {p0, p1, v1}, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->containsVariant(Lcom/google/android/exoplayer2/source/TrackGroup;Lcom/google/android/exoplayer2/util/Predicate;)Z

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    if-eqz v2, :cond_4

    .line 40
    .line 41
    new-instance v0, LJ4/Z;

    .line 42
    .line 43
    const/4 v2, 0x6

    .line 44
    invoke-direct {v0, v1, v2}, LJ4/Z;-><init>(Ljava/lang/Object;I)V

    .line 45
    .line 46
    .line 47
    invoke-direct {p0, p1, p2, p3, v0}, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->selectVariants(Lcom/google/android/exoplayer2/source/TrackGroup;[ILcom/google/android/exoplayer2/trackselection/DefaultTrackSelector$Parameters;Lcom/google/android/exoplayer2/util/Predicate;)Ljava/util/ArrayList;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    :cond_4
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 52
    .line 53
    .line 54
    return-object v0
.end method

.method private getSpatialAudioAdaptiveTracks(Lcom/google/android/exoplayer2/source/TrackGroup;[ILcom/google/android/exoplayer2/trackselection/DefaultTrackSelector$Parameters;)Ljava/util/ArrayList;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/android/exoplayer2/source/TrackGroup;",
            "[I",
            "Lcom/google/android/exoplayer2/trackselection/DefaultTrackSelector$Parameters;",
            ")",
            "Ljava/util/ArrayList<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->getDolbyAudioPredicate(Lcom/google/android/exoplayer2/source/TrackGroup;)Lcom/google/android/exoplayer2/util/Predicate;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    new-instance v0, LG8/l;

    .line 13
    .line 14
    const/4 v2, 0x5

    .line 15
    invoke-direct {v0, v1, v2}, LG8/l;-><init>(Ljava/lang/Object;I)V

    .line 16
    .line 17
    .line 18
    invoke-direct {p0, p1, p2, p3, v0}, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->selectVariants(Lcom/google/android/exoplayer2/source/TrackGroup;[ILcom/google/android/exoplayer2/trackselection/DefaultTrackSelector$Parameters;Lcom/google/android/exoplayer2/util/Predicate;)Ljava/util/ArrayList;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    :cond_0
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 23
    .line 24
    .line 25
    return-object v0
.end method

.method private getTargetTrackIndex(Lcom/google/android/exoplayer2/source/TrackGroup;Ljava/util/ArrayList;)I
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/android/exoplayer2/source/TrackGroup;",
            "Ljava/util/ArrayList<",
            "Ljava/lang/Integer;",
            ">;)I"
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 p2, 0x0

    .line 6
    const/4 v0, -0x1

    .line 7
    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_2

    .line 12
    .line 13
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Ljava/lang/Integer;

    .line 18
    .line 19
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    invoke-virtual {p1, v1}, Lcom/google/android/exoplayer2/source/TrackGroup;->getFormat(I)Lcom/google/android/exoplayer2/Format;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    new-instance v3, Lcom/apple/android/music/playback/player/PlayerTrackSelector$FormatScore;

    .line 28
    .line 29
    invoke-direct {v3, v2}, Lcom/apple/android/music/playback/player/PlayerTrackSelector$FormatScore;-><init>(Lcom/google/android/exoplayer2/Format;)V

    .line 30
    .line 31
    .line 32
    if-eqz p2, :cond_1

    .line 33
    .line 34
    invoke-virtual {v3, p2}, Lcom/apple/android/music/playback/player/PlayerTrackSelector$FormatScore;->compareTo(Lcom/apple/android/music/playback/player/PlayerTrackSelector$FormatScore;)I

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    if-lez v2, :cond_0

    .line 39
    .line 40
    :cond_1
    move v0, v1

    .line 41
    move-object p2, v3

    .line 42
    goto :goto_0

    .line 43
    :cond_2
    return v0
.end method

.method public static synthetic h(Lcom/apple/android/music/playback/player/v;Lcom/google/android/exoplayer2/Format;)Z
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->lambda$getLosslessAdaptiveVariants$4(Lcom/google/android/exoplayer2/util/Predicate;Lcom/google/android/exoplayer2/Format;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic i(Lcom/apple/android/music/playback/player/PlayerTrackSelector;Lcom/google/android/exoplayer2/source/TrackGroup;[ILcom/google/android/exoplayer2/trackselection/DefaultTrackSelector$Parameters;Lcom/google/android/exoplayer2/Format;)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->lambda$getDownloadedAdaptiveVariants$0(Lcom/google/android/exoplayer2/source/TrackGroup;[ILcom/google/android/exoplayer2/trackselection/DefaultTrackSelector$Parameters;Lcom/google/android/exoplayer2/Format;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static isAac(Lcom/google/android/exoplayer2/Format;)Z
    .locals 3

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/playback/util/MediaPlayerUtil;->getAudioGroupIdFromFormat(Lcom/google/android/exoplayer2/Format;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    const-string v2, "downmix"

    .line 9
    .line 10
    invoke-virtual {v0, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    if-nez v2, :cond_0

    .line 15
    .line 16
    const-string v2, "binaural"

    .line 17
    .line 18
    invoke-virtual {v0, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    :cond_0
    return v1

    .line 25
    :cond_1
    iget-object v0, p0, Lcom/google/android/exoplayer2/Format;->codecs:Ljava/lang/String;

    .line 26
    .line 27
    const-string v2, "mp4a.40.2"

    .line 28
    .line 29
    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-nez v0, :cond_3

    .line 34
    .line 35
    const-string v0, "mp4a.40.5"

    .line 36
    .line 37
    iget-object v2, p0, Lcom/google/android/exoplayer2/Format;->codecs:Ljava/lang/String;

    .line 38
    .line 39
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-nez v0, :cond_3

    .line 44
    .line 45
    const-string v0, "audio/mp4a-latm"

    .line 46
    .line 47
    iget-object p0, p0, Lcom/google/android/exoplayer2/Format;->sampleMimeType:Ljava/lang/String;

    .line 48
    .line 49
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result p0

    .line 53
    if-eqz p0, :cond_2

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_2
    return v1

    .line 57
    :cond_3
    :goto_0
    const/4 p0, 0x1

    .line 58
    return p0
.end method

.method private static isAlac(Lcom/google/android/exoplayer2/Format;)Z
    .locals 1

    .line 1
    const-string v0, "alac"

    .line 2
    .line 3
    iget-object p0, p0, Lcom/google/android/exoplayer2/Format;->codecs:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method private static isBinaural(Lcom/google/android/exoplayer2/Format;)Z
    .locals 1

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/playback/util/MediaPlayerUtil;->getAudioGroupIdFromFormat(Lcom/google/android/exoplayer2/Format;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-nez p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x0

    .line 8
    return p0

    .line 9
    :cond_0
    const-string v0, "binaural"

    .line 10
    .line 11
    invoke-virtual {p0, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    return p0
.end method

.method private isDolbyAtmosEnabled()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->audioCapabilities:Lcom/google/android/exoplayer2/audio/AudioCapabilities;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/apple/android/music/util/AudioDeviceCapabilities;->isDolbyAtmosAvailable(Lcom/google/android/exoplayer2/audio/AudioCapabilities;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x0

    .line 10
    return p0

    .line 11
    :cond_0
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->isSpatialAudioSettingEnabled()Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    return p0
.end method

.method private isDolbyAtmosStream(Lcom/google/android/exoplayer2/Format;)Z
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    return p0

    .line 5
    :cond_0
    const-string p0, "audio/eac3-joc"

    .line 6
    .line 7
    iget-object p1, p1, Lcom/google/android/exoplayer2/Format;->sampleMimeType:Ljava/lang/String;

    .line 8
    .line 9
    invoke-virtual {p0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method private isDolbyAudioEnabled()Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->audioCapabilities:Lcom/google/android/exoplayer2/audio/AudioCapabilities;

    .line 2
    .line 3
    const-string v1, "audio/eac3"

    .line 4
    .line 5
    invoke-static {v1, v0}, Lcom/apple/android/music/util/AudioDeviceCapabilities;->b(Ljava/lang/String;Lcom/google/android/exoplayer2/audio/AudioCapabilities;)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const-string v2, "audio/ac3"

    .line 10
    .line 11
    invoke-static {v2, v0}, Lcom/apple/android/music/util/AudioDeviceCapabilities;->b(Ljava/lang/String;Lcom/google/android/exoplayer2/audio/AudioCapabilities;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->isSpatialAudioSettingEnabled()Z

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    return p0

    .line 24
    :cond_0
    const/4 p0, 0x0

    .line 25
    return p0
.end method

.method private isDolbyAudioStream(Lcom/google/android/exoplayer2/Format;)Z
    .locals 2

    .line 1
    const/4 p0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return p0

    .line 5
    :cond_0
    const-string v0, "audio/ac3"

    .line 6
    .line 7
    iget-object v1, p1, Lcom/google/android/exoplayer2/Format;->sampleMimeType:Ljava/lang/String;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_2

    .line 14
    .line 15
    const-string v0, "audio/eac3"

    .line 16
    .line 17
    iget-object p1, p1, Lcom/google/android/exoplayer2/Format;->sampleMimeType:Ljava/lang/String;

    .line 18
    .line 19
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    if-eqz p1, :cond_1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    return p0

    .line 27
    :cond_2
    :goto_0
    const/4 p0, 0x1

    .line 28
    return p0
.end method

.method private static isDownmix(Lcom/google/android/exoplayer2/Format;)Z
    .locals 1

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/playback/util/MediaPlayerUtil;->getAudioGroupIdFromFormat(Lcom/google/android/exoplayer2/Format;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-nez p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x0

    .line 8
    return p0

    .line 9
    :cond_0
    const-string v0, "downmix"

    .line 10
    .line 11
    invoke-virtual {p0, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    return p0
.end method

.method private static isEac3joc(Lcom/google/android/exoplayer2/Format;)Z
    .locals 1

    .line 1
    const-string v0, "ec+3"

    .line 2
    .line 3
    iget-object p0, p0, Lcom/google/android/exoplayer2/Format;->codecs:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method private isSpatialAudioSettingEnabled()Z
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->getDolbyAtmosState()Lcom/apple/android/music/playback/model/DolbyAtmosState;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    sget-object v0, Lcom/apple/android/music/playback/model/DolbyAtmosState;->ALWAYS_ON:Lcom/apple/android/music/playback/model/DolbyAtmosState;

    .line 11
    .line 12
    if-eq v0, p0, :cond_1

    .line 13
    .line 14
    sget-object v0, Lcom/apple/android/music/playback/model/DolbyAtmosState;->AUTOMATIC:Lcom/apple/android/music/playback/model/DolbyAtmosState;

    .line 15
    .line 16
    if-ne v0, p0, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 p0, 0x0

    .line 20
    return p0

    .line 21
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 22
    return p0
.end method

.method public static synthetic j(ZLcom/google/android/exoplayer2/Format;)Z
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->lambda$getAacAdaptiveVariants$5(ZLcom/google/android/exoplayer2/Format;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static bridge synthetic k(Lcom/google/android/exoplayer2/Format;)Z
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->isAac(Lcom/google/android/exoplayer2/Format;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static bridge synthetic l(Lcom/google/android/exoplayer2/Format;)Z
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->isAlac(Lcom/google/android/exoplayer2/Format;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static synthetic lambda$getAacAdaptiveVariants$5(ZLcom/google/android/exoplayer2/Format;)Z
    .locals 1

    .line 1
    invoke-static {p1}, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->isAac(Lcom/google/android/exoplayer2/Format;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    iget p1, p1, Lcom/google/android/exoplayer2/Format;->bitrate:I

    .line 8
    .line 9
    const v0, 0x3e800

    .line 10
    .line 11
    .line 12
    if-lt p1, v0, :cond_0

    .line 13
    .line 14
    return p0

    .line 15
    :cond_0
    const/4 p0, 0x1

    .line 16
    return p0

    .line 17
    :cond_1
    const/4 p0, 0x0

    .line 18
    return p0
.end method

.method private synthetic lambda$getDolbyAudioPredicate$2(Lcom/google/android/exoplayer2/Format;)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->isDolbyAtmosStream(Lcom/google/android/exoplayer2/Format;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    iget p0, p1, Lcom/google/android/exoplayer2/Format;->bitrate:I

    .line 8
    .line 9
    const p1, 0x927c0

    .line 10
    .line 11
    .line 12
    if-ge p0, p1, :cond_0

    .line 13
    .line 14
    const/4 p0, 0x1

    .line 15
    return p0

    .line 16
    :cond_0
    const/4 p0, 0x0

    .line 17
    return p0
.end method

.method private synthetic lambda$getDownloadedAdaptiveVariants$0(Lcom/google/android/exoplayer2/source/TrackGroup;[ILcom/google/android/exoplayer2/trackselection/DefaultTrackSelector$Parameters;Lcom/google/android/exoplayer2/Format;)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->getSpatialAudioAdaptiveTracks(Lcom/google/android/exoplayer2/source/TrackGroup;[ILcom/google/android/exoplayer2/trackselection/DefaultTrackSelector$Parameters;)Ljava/util/ArrayList;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    invoke-direct {p0, p4}, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->isDolbyAtmosStream(Lcom/google/android/exoplayer2/Format;)Z

    .line 10
    .line 11
    .line 12
    move-result p2

    .line 13
    if-eqz p2, :cond_0

    .line 14
    .line 15
    iget-object p2, p0, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 16
    .line 17
    invoke-interface {p2}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->isAtmosEnabled()Z

    .line 18
    .line 19
    .line 20
    move-result p2

    .line 21
    if-nez p2, :cond_2

    .line 22
    .line 23
    :cond_0
    invoke-static {p4}, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->isAlac(Lcom/google/android/exoplayer2/Format;)Z

    .line 24
    .line 25
    .line 26
    move-result p2

    .line 27
    if-eqz p2, :cond_1

    .line 28
    .line 29
    if-eqz p1, :cond_1

    .line 30
    .line 31
    iget-object p0, p0, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 32
    .line 33
    invoke-interface {p0}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->isLosslessEnabled()Z

    .line 34
    .line 35
    .line 36
    move-result p0

    .line 37
    if-nez p0, :cond_2

    .line 38
    .line 39
    :cond_1
    invoke-static {p4}, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->isAac(Lcom/google/android/exoplayer2/Format;)Z

    .line 40
    .line 41
    .line 42
    move-result p0

    .line 43
    if-eqz p0, :cond_3

    .line 44
    .line 45
    :cond_2
    const/4 p0, 0x1

    .line 46
    goto :goto_0

    .line 47
    :cond_3
    const/4 p0, 0x0

    .line 48
    :goto_0
    invoke-static {p4}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    return p0
.end method

.method private static synthetic lambda$getForcedVariantSelections$6(Ljava/util/Set;Lcom/google/android/exoplayer2/Format;)Z
    .locals 2

    .line 1
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Ljava/lang/String;

    .line 16
    .line 17
    invoke-static {p1}, Lcom/apple/android/music/playback/util/MediaPlayerUtil;->getAudioGroupIdFromFormat(Lcom/google/android/exoplayer2/Format;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    invoke-virtual {v1, v0}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_0

    .line 28
    .line 29
    const/4 p0, 0x1

    .line 30
    return p0

    .line 31
    :cond_1
    const/4 p0, 0x0

    .line 32
    return p0
.end method

.method private static synthetic lambda$getLosslessAdaptiveVariants$3(ZLcom/google/android/exoplayer2/Format;)Z
    .locals 1

    .line 1
    invoke-static {p1}, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->isAlac(Lcom/google/android/exoplayer2/Format;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    iget p1, p1, Lcom/google/android/exoplayer2/Format;->sampleRate:I

    .line 8
    .line 9
    const v0, 0xbb80

    .line 10
    .line 11
    .line 12
    if-le p1, v0, :cond_0

    .line 13
    .line 14
    return p0

    .line 15
    :cond_0
    const/4 p0, 0x1

    .line 16
    return p0

    .line 17
    :cond_1
    const/4 p0, 0x0

    .line 18
    return p0
.end method

.method private static synthetic lambda$getLosslessAdaptiveVariants$4(Lcom/google/android/exoplayer2/util/Predicate;Lcom/google/android/exoplayer2/Format;)Z
    .locals 0

    .line 1
    invoke-interface {p0, p1}, Lcom/google/android/exoplayer2/util/Predicate;->evaluate(Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-nez p0, :cond_1

    .line 6
    .line 7
    invoke-static {p1}, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->isAac(Lcom/google/android/exoplayer2/Format;)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    return p0

    .line 16
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 17
    return p0
.end method

.method private static synthetic lambda$getSpatialAudioAdaptiveTracks$1(Lcom/google/android/exoplayer2/util/Predicate;Lcom/google/android/exoplayer2/Format;)Z
    .locals 0

    .line 1
    invoke-interface {p0, p1}, Lcom/google/android/exoplayer2/util/Predicate;->evaluate(Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-nez p0, :cond_1

    .line 6
    .line 7
    invoke-static {p1}, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->isDownmix(Lcom/google/android/exoplayer2/Format;)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    return p0

    .line 16
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 17
    return p0
.end method

.method public static bridge synthetic m(Lcom/google/android/exoplayer2/Format;)Z
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->isEac3joc(Lcom/google/android/exoplayer2/Format;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private selectAudioTrackWithSettings(Lcom/google/android/exoplayer2/source/TrackGroupArray;[[ILcom/google/android/exoplayer2/trackselection/DefaultTrackSelector$Parameters;Lcom/google/android/exoplayer2/source/MediaSource$MediaPeriodId;)Landroid/util/Pair;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/android/exoplayer2/source/TrackGroupArray;",
            "[[I",
            "Lcom/google/android/exoplayer2/trackselection/DefaultTrackSelector$Parameters;",
            "Lcom/google/android/exoplayer2/source/MediaSource$MediaPeriodId;",
            ")",
            "Landroid/util/Pair<",
            "Lcom/google/android/exoplayer2/trackselection/TrackSelection$Definition;",
            "Lcom/google/android/exoplayer2/trackselection/DefaultTrackSelector$AudioTrackScore;",
            ">;"
        }
    .end annotation

    .line 1
    iget v0, p1, Lcom/google/android/exoplayer2/source/TrackGroupArray;->length:I

    .line 2
    .line 3
    if-nez p4, :cond_0

    .line 4
    .line 5
    const-string v0, "null"

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object v0, p4, Lcom/google/android/exoplayer2/source/MediaSource$MediaPeriodId;->periodUid:Ljava/lang/Object;

    .line 9
    .line 10
    :goto_0
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    invoke-direct {p0, p4}, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->getCurrentItem(Lcom/google/android/exoplayer2/source/MediaSource$MediaPeriodId;)Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 14
    .line 15
    .line 16
    move-result-object p4

    .line 17
    const/4 v0, 0x0

    .line 18
    if-eqz p4, :cond_a

    .line 19
    .line 20
    invoke-interface {p4}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getType()I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    const/4 v2, 0x1

    .line 25
    if-eq v1, v2, :cond_1

    .line 26
    .line 27
    goto/16 :goto_4

    .line 28
    .line 29
    :cond_1
    invoke-interface {p4}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPlaybackStoreId()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    invoke-interface {p4}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getTitle()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    invoke-interface {p4}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getArtistName()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    invoke-interface {p4}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getDownloadMediaAssetType()I

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    const/4 v3, 0x2

    .line 43
    const/4 v4, 0x0

    .line 44
    if-ne v1, v3, :cond_2

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_2
    move v2, v4

    .line 48
    :goto_1
    new-instance v1, Ljava/util/ArrayList;

    .line 49
    .line 50
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 51
    .line 52
    .line 53
    move v3, v4

    .line 54
    :goto_2
    iget v5, p1, Lcom/google/android/exoplayer2/source/TrackGroupArray;->length:I

    .line 55
    .line 56
    if-ge v3, v5, :cond_a

    .line 57
    .line 58
    invoke-virtual {p1, v3}, Lcom/google/android/exoplayer2/source/TrackGroupArray;->get(I)Lcom/google/android/exoplayer2/source/TrackGroup;

    .line 59
    .line 60
    .line 61
    move-result-object v5

    .line 62
    aget-object v6, p2, v3

    .line 63
    .line 64
    iget v7, v5, Lcom/google/android/exoplayer2/source/TrackGroup;->length:I

    .line 65
    .line 66
    if-eqz v2, :cond_3

    .line 67
    .line 68
    invoke-direct {p0, v5, v6, p3}, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->getDownloadedAdaptiveVariants(Lcom/google/android/exoplayer2/source/TrackGroup;[ILcom/google/android/exoplayer2/trackselection/DefaultTrackSelector$Parameters;)Ljava/util/ArrayList;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    :cond_3
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 73
    .line 74
    .line 75
    move-result v7

    .line 76
    if-eqz v7, :cond_4

    .line 77
    .line 78
    iget-object v7, p0, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 79
    .line 80
    invoke-interface {v7}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->isAtmosEnabled()Z

    .line 81
    .line 82
    .line 83
    move-result v7

    .line 84
    if-eqz v7, :cond_4

    .line 85
    .line 86
    invoke-direct {p0, v5, v6, p3}, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->getSpatialAudioAdaptiveTracks(Lcom/google/android/exoplayer2/source/TrackGroup;[ILcom/google/android/exoplayer2/trackselection/DefaultTrackSelector$Parameters;)Ljava/util/ArrayList;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    :cond_4
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 91
    .line 92
    .line 93
    move-result v7

    .line 94
    if-eqz v7, :cond_5

    .line 95
    .line 96
    iget-object v7, p0, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 97
    .line 98
    invoke-interface {v7}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->isLosslessEnabled()Z

    .line 99
    .line 100
    .line 101
    move-result v7

    .line 102
    if-eqz v7, :cond_5

    .line 103
    .line 104
    invoke-direct {p0, v5, v6, p3}, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->getLosslessAdaptiveVariants(Lcom/google/android/exoplayer2/source/TrackGroup;[ILcom/google/android/exoplayer2/trackselection/DefaultTrackSelector$Parameters;)Ljava/util/ArrayList;

    .line 105
    .line 106
    .line 107
    move-result-object v1

    .line 108
    :cond_5
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 109
    .line 110
    .line 111
    move-result v7

    .line 112
    if-eqz v7, :cond_6

    .line 113
    .line 114
    invoke-direct {p0, v5, v6, p3}, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->getAacAdaptiveVariants(Lcom/google/android/exoplayer2/source/TrackGroup;[ILcom/google/android/exoplayer2/trackselection/DefaultTrackSelector$Parameters;)Ljava/util/ArrayList;

    .line 115
    .line 116
    .line 117
    move-result-object v1

    .line 118
    :cond_6
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 119
    .line 120
    .line 121
    move-result v7

    .line 122
    if-nez v7, :cond_9

    .line 123
    .line 124
    invoke-direct {p0, v5, v1}, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->getTargetTrackIndex(Lcom/google/android/exoplayer2/source/TrackGroup;Ljava/util/ArrayList;)I

    .line 125
    .line 126
    .line 127
    move-result p2

    .line 128
    invoke-virtual {v5, p2}, Lcom/google/android/exoplayer2/source/TrackGroup;->getFormat(I)Lcom/google/android/exoplayer2/Format;

    .line 129
    .line 130
    .line 131
    move-result-object v0

    .line 132
    iget-object v2, p0, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->targetedTrackFormat:Ljava/util/HashMap;

    .line 133
    .line 134
    invoke-interface {p4}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getSubscriptionStoreId()Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v5

    .line 138
    invoke-virtual {p0, v5}, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->parseLong(Ljava/lang/String;)J

    .line 139
    .line 140
    .line 141
    move-result-wide v7

    .line 142
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 143
    .line 144
    .line 145
    move-result-object v5

    .line 146
    invoke-virtual {v2, v5, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    invoke-interface {p4}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getSubscriptionStoreId()Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    invoke-interface {p4}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getTitle()Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    invoke-static {v0}, Lcom/apple/android/music/playback/util/MediaPlayerUtil;->getAudioGroupIdFromFormat(Lcom/google/android/exoplayer2/Format;)Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    new-instance p4, Lcom/google/android/exoplayer2/trackselection/DefaultTrackSelector$AudioTrackScore;

    .line 162
    .line 163
    aget v2, v6, p2

    .line 164
    .line 165
    invoke-direct {p4, v0, p3, v2}, Lcom/google/android/exoplayer2/trackselection/DefaultTrackSelector$AudioTrackScore;-><init>(Lcom/google/android/exoplayer2/Format;Lcom/google/android/exoplayer2/trackselection/DefaultTrackSelector$Parameters;I)V

    .line 166
    .line 167
    .line 168
    iget-object p0, p0, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 169
    .line 170
    invoke-interface {p0}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->isBitStreamSwitchingEnabled()Z

    .line 171
    .line 172
    .line 173
    move-result p0

    .line 174
    if-nez p0, :cond_7

    .line 175
    .line 176
    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    .line 177
    .line 178
    .line 179
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 180
    .line 181
    .line 182
    move-result-object p0

    .line 183
    invoke-virtual {v1, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 184
    .line 185
    .line 186
    :cond_7
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 187
    .line 188
    .line 189
    move-result p0

    .line 190
    new-array p0, p0, [I

    .line 191
    .line 192
    :goto_3
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 193
    .line 194
    .line 195
    move-result p2

    .line 196
    if-ge v4, p2, :cond_8

    .line 197
    .line 198
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 199
    .line 200
    .line 201
    move-result-object p2

    .line 202
    check-cast p2, Ljava/lang/Integer;

    .line 203
    .line 204
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 205
    .line 206
    .line 207
    move-result p2

    .line 208
    aput p2, p0, v4

    .line 209
    .line 210
    add-int/lit8 v4, v4, 0x1

    .line 211
    .line 212
    goto :goto_3

    .line 213
    :cond_8
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 214
    .line 215
    .line 216
    invoke-virtual {p1, v3}, Lcom/google/android/exoplayer2/source/TrackGroupArray;->get(I)Lcom/google/android/exoplayer2/source/TrackGroup;

    .line 217
    .line 218
    .line 219
    move-result-object p1

    .line 220
    new-instance p2, Lcom/google/android/exoplayer2/trackselection/TrackSelection$Definition;

    .line 221
    .line 222
    invoke-direct {p2, p1, p0}, Lcom/google/android/exoplayer2/trackselection/TrackSelection$Definition;-><init>(Lcom/google/android/exoplayer2/source/TrackGroup;[I)V

    .line 223
    .line 224
    .line 225
    invoke-static {p4}, Lcom/google/android/exoplayer2/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 226
    .line 227
    .line 228
    move-result-object p0

    .line 229
    check-cast p0, Lcom/google/android/exoplayer2/trackselection/DefaultTrackSelector$AudioTrackScore;

    .line 230
    .line 231
    invoke-static {p2, p0}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 232
    .line 233
    .line 234
    move-result-object p0

    .line 235
    return-object p0

    .line 236
    :cond_9
    add-int/lit8 v3, v3, 0x1

    .line 237
    .line 238
    goto/16 :goto_2

    .line 239
    .line 240
    :cond_a
    :goto_4
    return-object v0
.end method

.method private selectVariants(Lcom/google/android/exoplayer2/source/TrackGroup;[ILcom/google/android/exoplayer2/trackselection/DefaultTrackSelector$Parameters;Lcom/google/android/exoplayer2/util/Predicate;)Ljava/util/ArrayList;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/android/exoplayer2/source/TrackGroup;",
            "[I",
            "Lcom/google/android/exoplayer2/trackselection/DefaultTrackSelector$Parameters;",
            "Lcom/google/android/exoplayer2/util/Predicate<",
            "Lcom/google/android/exoplayer2/Format;",
            ">;)",
            "Ljava/util/ArrayList<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance p0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    :goto_0
    iget v1, p1, Lcom/google/android/exoplayer2/source/TrackGroup;->length:I

    .line 8
    .line 9
    if-ge v0, v1, :cond_3

    .line 10
    .line 11
    aget v1, p2, v0

    .line 12
    .line 13
    iget-boolean v2, p3, Lcom/google/android/exoplayer2/trackselection/DefaultTrackSelector$Parameters;->exceedRendererCapabilitiesIfNecessary:Z

    .line 14
    .line 15
    invoke-static {v1, v2}, Lcom/google/android/exoplayer2/trackselection/DefaultTrackSelector;->isSupported(IZ)Z

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1, v0}, Lcom/google/android/exoplayer2/source/TrackGroup;->getFormat(I)Lcom/google/android/exoplayer2/Format;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    new-instance v2, Lcom/google/android/exoplayer2/trackselection/DefaultTrackSelector$AudioTrackScore;

    .line 23
    .line 24
    aget v3, p2, v0

    .line 25
    .line 26
    invoke-direct {v2, v1, p3, v3}, Lcom/google/android/exoplayer2/trackselection/DefaultTrackSelector$AudioTrackScore;-><init>(Lcom/google/android/exoplayer2/Format;Lcom/google/android/exoplayer2/trackselection/DefaultTrackSelector$Parameters;I)V

    .line 27
    .line 28
    .line 29
    iget-boolean v2, v2, Lcom/google/android/exoplayer2/trackselection/DefaultTrackSelector$AudioTrackScore;->isWithinConstraints:Z

    .line 30
    .line 31
    if-nez v2, :cond_0

    .line 32
    .line 33
    iget-boolean v2, p3, Lcom/google/android/exoplayer2/trackselection/DefaultTrackSelector$Parameters;->exceedAudioConstraintsIfNecessary:Z

    .line 34
    .line 35
    if-nez v2, :cond_0

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_0
    if-eqz p4, :cond_1

    .line 39
    .line 40
    invoke-interface {p4, v1}, Lcom/google/android/exoplayer2/util/Predicate;->evaluate(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    if-eqz v2, :cond_2

    .line 45
    .line 46
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-virtual {p0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_1
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    invoke-virtual {p0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    :cond_2
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_3
    return-object p0
.end method

.method private shouldCrossFadeToNextItem()Z
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/apple/android/music/playback/player/MediaPlayer;->getPlaybackState()I

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    return v1

    .line 12
    :cond_0
    iget-object v2, p0, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->queueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 13
    .line 14
    if-nez v2, :cond_1

    .line 15
    .line 16
    return v1

    .line 17
    :cond_1
    invoke-interface {v0}, Lcom/apple/android/music/playback/player/MediaPlayer;->getRepeatMode()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    const/4 v2, 0x1

    .line 22
    if-eq v0, v2, :cond_8

    .line 23
    .line 24
    iget-object v3, p0, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->queueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 25
    .line 26
    invoke-interface {v3}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getItemCount()I

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    if-ne v3, v2, :cond_2

    .line 31
    .line 32
    const/4 v3, 0x2

    .line 33
    if-ne v0, v3, :cond_2

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 37
    .line 38
    invoke-interface {v0}, Lcom/apple/android/music/playback/player/MediaPlayer;->getCurrentItem()Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    if-nez v0, :cond_3

    .line 43
    .line 44
    return v1

    .line 45
    :cond_3
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 46
    .line 47
    .line 48
    iget-object v3, p0, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->queueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 49
    .line 50
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getPlaybackQueueId()J

    .line 51
    .line 52
    .line 53
    move-result-wide v4

    .line 54
    invoke-interface {v3, v4, v5}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->indexOfId(J)I

    .line 55
    .line 56
    .line 57
    move-result v3

    .line 58
    const/4 v4, -0x1

    .line 59
    if-ne v3, v4, :cond_4

    .line 60
    .line 61
    return v1

    .line 62
    :cond_4
    iget-object v4, p0, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->queueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 63
    .line 64
    invoke-interface {v4, v3}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->nextItemIndexForIndex(I)I

    .line 65
    .line 66
    .line 67
    move-result v3

    .line 68
    iget-object p0, p0, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->queueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 69
    .line 70
    invoke-interface {p0, v3}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getItemAtIndex(I)Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    if-nez p0, :cond_5

    .line 75
    .line 76
    return v1

    .line 77
    :cond_5
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getType()I

    .line 82
    .line 83
    .line 84
    move-result v3

    .line 85
    if-eq v3, v2, :cond_6

    .line 86
    .line 87
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getType()I

    .line 88
    .line 89
    .line 90
    return v1

    .line 91
    :cond_6
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getType()I

    .line 96
    .line 97
    .line 98
    move-result v3

    .line 99
    if-eq v3, v2, :cond_7

    .line 100
    .line 101
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getType()I

    .line 102
    .line 103
    .line 104
    return v1

    .line 105
    :cond_7
    invoke-static {v0, p0}, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->areSequentialItems(Lcom/apple/android/music/playback/model/PlayerMediaItem;Lcom/apple/android/music/playback/model/PlayerMediaItem;)Z

    .line 106
    .line 107
    .line 108
    move-result p0

    .line 109
    xor-int/2addr p0, v2

    .line 110
    return p0

    .line 111
    :cond_8
    :goto_0
    return v1
.end method


# virtual methods
.method public findRenderer([Lcom/google/android/exoplayer2/RendererCapabilities;Lcom/google/android/exoplayer2/source/TrackGroup;[IZ)I
    .locals 17
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/android/exoplayer2/ExoPlaybackException;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    array-length v3, v1

    .line 8
    iget-object v4, v0, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->fadeControl:Lcom/google/android/exoplayer2/AudioFadeControl;

    .line 9
    .line 10
    invoke-interface {v4}, Lcom/google/android/exoplayer2/AudioFadeControl;->isCrossFadeEnabled()Z

    .line 11
    .line 12
    .line 13
    move-result v4

    .line 14
    if-eqz v4, :cond_0

    .line 15
    .line 16
    invoke-direct {v0}, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->shouldCrossFadeToNextItem()Z

    .line 17
    .line 18
    .line 19
    move-result v4

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v4, 0x0

    .line 22
    :goto_0
    invoke-direct {v0}, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->isDolbyAtmosEnabled()Z

    .line 23
    .line 24
    .line 25
    move-result v6

    .line 26
    invoke-direct {v0}, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->isDolbyAudioEnabled()Z

    .line 27
    .line 28
    .line 29
    move-result v7

    .line 30
    iget-object v8, v0, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->fadeControl:Lcom/google/android/exoplayer2/AudioFadeControl;

    .line 31
    .line 32
    invoke-interface {v8}, Lcom/google/android/exoplayer2/AudioFadeControl;->isCrossFadeEnabled()Z

    .line 33
    .line 34
    .line 35
    iget-object v8, v0, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->fadeControl:Lcom/google/android/exoplayer2/AudioFadeControl;

    .line 36
    .line 37
    invoke-interface {v8}, Lcom/google/android/exoplayer2/AudioFadeControl;->getCrossFadeState()I

    .line 38
    .line 39
    .line 40
    const/4 v9, 0x0

    .line 41
    const/4 v10, 0x0

    .line 42
    const/4 v11, 0x1

    .line 43
    :goto_1
    array-length v12, v1

    .line 44
    if-ge v9, v12, :cond_b

    .line 45
    .line 46
    aget-object v12, v1, v9

    .line 47
    .line 48
    iget-object v13, v0, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->renderers:[Lcom/google/android/exoplayer2/Renderer;

    .line 49
    .line 50
    aget-object v13, v13, v9

    .line 51
    .line 52
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 53
    .line 54
    .line 55
    instance-of v14, v13, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;

    .line 56
    .line 57
    if-eqz v14, :cond_1

    .line 58
    .line 59
    move-object v14, v13

    .line 60
    check-cast v14, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;

    .line 61
    .line 62
    invoke-virtual {v14}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->name()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    :cond_1
    invoke-interface {v13}, Lcom/google/android/exoplayer2/Renderer;->getState()I

    .line 66
    .line 67
    .line 68
    const/4 v14, 0x0

    .line 69
    const/4 v15, 0x0

    .line 70
    :goto_2
    iget v5, v2, Lcom/google/android/exoplayer2/source/TrackGroup;->length:I

    .line 71
    .line 72
    if-ge v14, v5, :cond_5

    .line 73
    .line 74
    invoke-virtual {v2, v14}, Lcom/google/android/exoplayer2/source/TrackGroup;->getFormat(I)Lcom/google/android/exoplayer2/Format;

    .line 75
    .line 76
    .line 77
    move-result-object v5

    .line 78
    invoke-virtual {v2, v14}, Lcom/google/android/exoplayer2/source/TrackGroup;->getFormat(I)Lcom/google/android/exoplayer2/Format;

    .line 79
    .line 80
    .line 81
    move-result-object v8

    .line 82
    invoke-interface {v12, v8}, Lcom/google/android/exoplayer2/RendererCapabilities;->supportsFormat(Lcom/google/android/exoplayer2/Format;)I

    .line 83
    .line 84
    .line 85
    move-result v8

    .line 86
    invoke-static {v8}, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->getFormatSupport(I)I

    .line 87
    .line 88
    .line 89
    move-result v8

    .line 90
    if-eqz v6, :cond_2

    .line 91
    .line 92
    invoke-direct {v0, v5}, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->isDolbyAtmosStream(Lcom/google/android/exoplayer2/Format;)Z

    .line 93
    .line 94
    .line 95
    move-result v16

    .line 96
    if-nez v16, :cond_3

    .line 97
    .line 98
    :cond_2
    if-eqz v7, :cond_4

    .line 99
    .line 100
    invoke-direct {v0, v5}, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->isDolbyAudioStream(Lcom/google/android/exoplayer2/Format;)Z

    .line 101
    .line 102
    .line 103
    move-result v5

    .line 104
    if-eqz v5, :cond_4

    .line 105
    .line 106
    :cond_3
    const/4 v5, 0x4

    .line 107
    if-ne v8, v5, :cond_4

    .line 108
    .line 109
    add-int/lit8 v8, v8, 0x1

    .line 110
    .line 111
    :cond_4
    invoke-static {v15, v8}, Ljava/lang/Math;->max(II)I

    .line 112
    .line 113
    .line 114
    move-result v15

    .line 115
    invoke-virtual {v2, v14}, Lcom/google/android/exoplayer2/source/TrackGroup;->getFormat(I)Lcom/google/android/exoplayer2/Format;

    .line 116
    .line 117
    .line 118
    move-result-object v5

    .line 119
    iget-object v5, v5, Lcom/google/android/exoplayer2/Format;->sampleMimeType:Ljava/lang/String;

    .line 120
    .line 121
    invoke-virtual {v2, v14}, Lcom/google/android/exoplayer2/source/TrackGroup;->getFormat(I)Lcom/google/android/exoplayer2/Format;

    .line 122
    .line 123
    .line 124
    move-result-object v5

    .line 125
    invoke-static {v5}, Lcom/apple/android/music/playback/util/MediaPlayerUtil;->getAudioGroupIdFromFormat(Lcom/google/android/exoplayer2/Format;)Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    add-int/lit8 v14, v14, 0x1

    .line 129
    .line 130
    goto :goto_2

    .line 131
    :cond_5
    aget v5, p3, v9

    .line 132
    .line 133
    if-nez v5, :cond_6

    .line 134
    .line 135
    const/4 v5, 0x1

    .line 136
    goto :goto_3

    .line 137
    :cond_6
    const/4 v5, 0x0

    .line 138
    :goto_3
    invoke-interface {v13}, Lcom/google/android/exoplayer2/Renderer;->getState()I

    .line 139
    .line 140
    .line 141
    move-result v8

    .line 142
    if-nez v8, :cond_7

    .line 143
    .line 144
    const/4 v8, 0x1

    .line 145
    goto :goto_4

    .line 146
    :cond_7
    const/4 v8, 0x0

    .line 147
    :goto_4
    if-gt v15, v10, :cond_8

    .line 148
    .line 149
    if-ne v15, v10, :cond_a

    .line 150
    .line 151
    if-eqz p4, :cond_a

    .line 152
    .line 153
    if-nez v11, :cond_a

    .line 154
    .line 155
    if-eqz v5, :cond_a

    .line 156
    .line 157
    :cond_8
    if-eqz v4, :cond_9

    .line 158
    .line 159
    if-nez v8, :cond_9

    .line 160
    .line 161
    goto :goto_5

    .line 162
    :cond_9
    move v11, v5

    .line 163
    move v3, v9

    .line 164
    move v10, v15

    .line 165
    :cond_a
    :goto_5
    add-int/lit8 v9, v9, 0x1

    .line 166
    .line 167
    goto :goto_1

    .line 168
    :cond_b
    return v3
.end method

.method public getTargetTrackFormat(J)Lcom/google/android/exoplayer2/Format;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->targetedTrackFormat:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->targetedTrackFormat:Ljava/util/HashMap;

    .line 14
    .line 15
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {p0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    check-cast p0, Lcom/google/android/exoplayer2/Format;

    .line 24
    .line 25
    return-object p0

    .line 26
    :cond_0
    const/4 p0, 0x0

    .line 27
    return-object p0
.end method

.method public parseLong(Ljava/lang/String;)J
    .locals 0

    .line 1
    :try_start_0
    invoke-static {p1}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 2
    .line 3
    .line 4
    move-result-wide p0
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    return-wide p0

    .line 6
    :catch_0
    const-wide/16 p0, 0x0

    .line 7
    .line 8
    return-wide p0
.end method

.method public selectAudioTrack(Lcom/google/android/exoplayer2/source/TrackGroupArray;[[IILcom/google/android/exoplayer2/trackselection/DefaultTrackSelector$Parameters;ZLcom/google/android/exoplayer2/source/MediaSource$MediaPeriodId;)Landroid/util/Pair;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/android/exoplayer2/source/TrackGroupArray;",
            "[[II",
            "Lcom/google/android/exoplayer2/trackselection/DefaultTrackSelector$Parameters;",
            "Z",
            "Lcom/google/android/exoplayer2/source/MediaSource$MediaPeriodId;",
            ")",
            "Landroid/util/Pair<",
            "Lcom/google/android/exoplayer2/trackselection/TrackSelection$Definition;",
            "Lcom/google/android/exoplayer2/trackselection/DefaultTrackSelector$AudioTrackScore;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/android/exoplayer2/ExoPlaybackException;
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2, p4, p6}, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->selectAudioTrackWithSettings(Lcom/google/android/exoplayer2/source/TrackGroupArray;[[ILcom/google/android/exoplayer2/trackselection/DefaultTrackSelector$Parameters;Lcom/google/android/exoplayer2/source/MediaSource$MediaPeriodId;)Landroid/util/Pair;

    .line 2
    .line 3
    .line 4
    move-result-object p5

    .line 5
    if-eqz p5, :cond_0

    .line 6
    .line 7
    return-object p5

    .line 8
    :cond_0
    const/4 v5, 0x0

    .line 9
    move-object v0, p0

    .line 10
    move-object v1, p1

    .line 11
    move-object v2, p2

    .line 12
    move v3, p3

    .line 13
    move-object v4, p4

    .line 14
    move-object v6, p6

    .line 15
    invoke-super/range {v0 .. v6}, Lcom/google/android/exoplayer2/trackselection/DefaultTrackSelector;->selectAudioTrack(Lcom/google/android/exoplayer2/source/TrackGroupArray;[[IILcom/google/android/exoplayer2/trackselection/DefaultTrackSelector$Parameters;ZLcom/google/android/exoplayer2/source/MediaSource$MediaPeriodId;)Landroid/util/Pair;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method

.method public setMediaPlayer(Lcom/apple/android/music/playback/player/MediaPlayer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->player:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 2
    .line 3
    return-void
.end method

.method public setQueueManager(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->queueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    return-void
.end method
