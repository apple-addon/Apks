.class public Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter$Listener;
    }
.end annotation


# static fields
.field private static final MINIMUM_TIME_TOLERANCE:I = 0x1f4

.field public static final PLAYACTIVITY_FEATURENAME_MESSAGES_SHARE:Ljava/lang/String; = "Messages_Share"

.field private static final PLAYACTIVITY_FEATURENAME_NOWPLAYING:Ljava/lang/String; = "now_playing"

.field public static final PLAYACTIVITY_FEATURENAME_SOCIAL_SHARE:Ljava/lang/String; = "Social_Share"

.field private static final TAG:Ljava/lang/String; = "PlayActivityEventsReporter"

.field private static final TRANSIENT_FEATURE_NAME:Ljava/lang/String; = "transient"

.field private static sInstance:Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;


# instance fields
.field private clientAppPackageName:Ljava/lang/String;

.field private clientAppVersion:Ljava/lang/String;

.field private endBeforePauseTime:J

.field formatChangesByPid:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/Long;",
            "Lcom/google/android/exoplayer2/Format;",
            ">;"
        }
    .end annotation
.end field

.field private hlsLastEvent:Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

.field private isPronunciationDisplayed:Z

.field private isTranslationDisplayed:Z

.field private lastStartEventBuilder:Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

.field private lastStartEventPeriodId:J

.field private listeners:Ljava/util/concurrent/CopyOnWriteArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/CopyOnWriteArrayList<",
            "Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter$Listener;",
            ">;"
        }
    .end annotation
.end field

.field private lyricsLastEvent:Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

.field private lyricsStartViewingTimestamp:J

.field private playbackQueueManager:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Lcom/apple/android/music/playback/queue/PlaybackQueueManager;",
            ">;"
        }
    .end annotation
.end field

.field private preSkipScreenTime:J

.field private prevPlayStartEvent:Lcom/apple/android/music/playback/reporting/PlayActivityEvent;

.field private previousEvent:Lcom/apple/android/music/playback/reporting/PlayActivityEvent;

.field private startTime:J

.field private vocalAttenuationDuration:I

.field private vocalAttenuationState:I


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-wide/16 v0, 0x0

    .line 5
    .line 6
    iput-wide v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->startTime:J

    .line 7
    .line 8
    iput-wide v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->endBeforePauseTime:J

    .line 9
    .line 10
    iput-wide v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->lastStartEventPeriodId:J

    .line 11
    .line 12
    const/4 v2, 0x2

    .line 13
    iput v2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->vocalAttenuationState:I

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    iput v2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->vocalAttenuationDuration:I

    .line 17
    .line 18
    iput-wide v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->preSkipScreenTime:J

    .line 19
    .line 20
    iput-wide v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->lyricsStartViewingTimestamp:J

    .line 21
    .line 22
    new-instance v0, Ljava/util/HashMap;

    .line 23
    .line 24
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 25
    .line 26
    .line 27
    iput-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->formatChangesByPid:Ljava/util/HashMap;

    .line 28
    .line 29
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0}, Llb/a;->a()LCk/b0;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    iget-object v0, v0, LCk/b0;->a:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast v0, Landroid/content/Context;

    .line 40
    .line 41
    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    iput-object v1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->clientAppPackageName:Ljava/lang/String;

    .line 46
    .line 47
    :try_start_0
    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    iget-object v1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->clientAppPackageName:Ljava/lang/String;

    .line 52
    .line 53
    invoke-virtual {v0, v1, v2}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    iget-object v0, v0, Landroid/content/pm/PackageInfo;->versionName:Ljava/lang/String;

    .line 58
    .line 59
    iput-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->clientAppVersion:Ljava/lang/String;
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 60
    .line 61
    :catch_0
    return-void
.end method

.method private declared-synchronized addEvent(Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;)V
    .locals 1

    monitor-enter p0

    const/4 v0, 0x1

    .line 1
    :try_start_0
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->addEvent(Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 2
    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method private declared-synchronized addEvent(Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;Z)V
    .locals 8

    monitor-enter p0

    .line 3
    :try_start_0
    iget v0, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->eventType:I

    .line 4
    iget-wide v0, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemSubscriptionId:J

    const-wide/16 v2, 0x0

    cmp-long v0, v0, v2

    if-nez v0, :cond_1

    iget-wide v0, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemPurchaseId:J

    cmp-long v0, v0, v2

    if-nez v0, :cond_1

    iget-object v0, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemLyricsId:Ljava/lang/String;

    if-nez v0, :cond_1

    iget-object v0, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->stationId:Ljava/lang/String;

    if-nez v0, :cond_1

    iget-wide v0, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemCloudId:J

    cmp-long v0, v0, v2

    if-nez v0, :cond_1

    iget-object v0, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemCloudLibraryUniversalId:Ljava/lang/String;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v0, :cond_1

    goto :goto_0

    :catchall_0
    move-exception p1

    goto/16 :goto_3

    .line 5
    :cond_0
    :goto_0
    monitor-exit p0

    return-void

    .line 6
    :cond_1
    :try_start_1
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->getContainerIdFromBuilder(Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;)Ljava/lang/String;

    move-result-object v0

    .line 7
    iget v1, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->eventType:I

    const/4 v4, 0x0

    const/4 v5, 0x1

    if-ne v1, v5, :cond_2

    move v1, v5

    goto :goto_1

    :cond_2
    move v1, v4

    .line 8
    :goto_1
    iget-object v6, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->prevPlayStartEvent:Lcom/apple/android/music/playback/reporting/PlayActivityEvent;

    const/4 v7, 0x0

    if-eqz v6, :cond_3

    .line 9
    invoke-direct {p0, v6}, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->getContainerIdFromEvent(Lcom/apple/android/music/playback/reporting/PlayActivityEvent;)Ljava/lang/String;

    move-result-object v6

    goto :goto_2

    :cond_3
    move-object v6, v7

    :goto_2
    if-eqz v1, :cond_5

    if-eqz v6, :cond_4

    .line 10
    invoke-virtual {v6, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_5

    .line 11
    :cond_4
    invoke-virtual {p1, v5}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->eventReasonHintType(I)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 12
    :cond_5
    iget v0, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemType:I

    const/16 v1, 0x9

    if-ne v0, v1, :cond_6

    .line 13
    invoke-virtual {p1, v2, v3}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemSubscriptionId(J)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 14
    invoke-virtual {p1, v2, v3}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->containerAdamId(J)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 15
    invoke-virtual {p1, v4}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->containerType(I)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 16
    invoke-virtual {p1, v1}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemType(I)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 17
    invoke-virtual {p1, v7}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->stationId(Ljava/lang/String;)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 18
    invoke-virtual {p1, v7}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->stationHash(Ljava/lang/String;)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 19
    invoke-virtual {p1, v7}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->playlistVersionHash(Ljava/lang/String;)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 20
    invoke-virtual {p1, v2, v3}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemCloudId(J)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 21
    invoke-virtual {p1, v2, v3}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->playlistCloudId(J)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 22
    invoke-virtual {p1, v7}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->containerCloudAlbumId(Ljava/lang/String;)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 23
    invoke-virtual {p1, v2, v3}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemPurchaseId(J)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 24
    invoke-virtual {p1, v7}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->featureName(Ljava/lang/String;)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 25
    invoke-virtual {p1, v7}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->recommendationId(Ljava/lang/String;)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 26
    invoke-virtual {p1, v4}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->eventEndReasonType(I)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 27
    iget-wide v0, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemEndPosition:J

    iget-wide v6, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemStartPosition:J

    sub-long/2addr v0, v6

    invoke-static {v0, v1}, Ljava/lang/Math;->abs(J)J

    move-result-wide v0

    .line 28
    invoke-virtual {p1, v2, v3}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemStartPosition(J)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 29
    invoke-virtual {p1, v0, v1}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemEndPosition(J)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 30
    invoke-virtual {p1, v2, v3}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->persistentId(J)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 31
    invoke-virtual {p1, v2, v3}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->timestamp(J)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    :cond_6
    if-eqz p2, :cond_7

    .line 32
    new-instance p2, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;

    invoke-direct {p2, p1}, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;-><init>(Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;)V

    iput-object p2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->previousEvent:Lcom/apple/android/music/playback/reporting/PlayActivityEvent;

    .line 33
    iget v0, p2, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->eventType:I

    if-ne v0, v5, :cond_7

    .line 34
    iput-object p2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->prevPlayStartEvent:Lcom/apple/android/music/playback/reporting/PlayActivityEvent;

    .line 35
    :cond_7
    invoke-virtual {p1}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->build()Lcom/apple/android/music/playback/reporting/PlayActivityEvent;

    move-result-object p1

    invoke-static {p1}, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->recordPlayActivityEvent(Lcom/apple/android/music/playback/reporting/PlayActivityEvent;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 36
    monitor-exit p0

    return-void

    :goto_3
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw p1
.end method

.method private getContainerIdFromBuilder(Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;)Ljava/lang/String;
    .locals 4

    .line 1
    iget-wide v0, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->containerAdamId:J

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    cmp-long p0, v0, v2

    .line 6
    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    invoke-static {v0, v1}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    iget-object p0, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->playlistGlobalId:Ljava/lang/String;

    .line 15
    .line 16
    if-eqz p0, :cond_1

    .line 17
    .line 18
    return-object p0

    .line 19
    :cond_1
    iget-object p0, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->stationId:Ljava/lang/String;

    .line 20
    .line 21
    if-eqz p0, :cond_2

    .line 22
    .line 23
    return-object p0

    .line 24
    :cond_2
    iget-wide v0, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->playlistCloudId:J

    .line 25
    .line 26
    cmp-long p0, v0, v2

    .line 27
    .line 28
    if-eqz p0, :cond_3

    .line 29
    .line 30
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    invoke-virtual {p0}, Ljava/lang/Long;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    return-object p0

    .line 39
    :cond_3
    iget-object p0, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->containerCloudAlbumId:Ljava/lang/String;

    .line 40
    .line 41
    if-eqz p0, :cond_4

    .line 42
    .line 43
    return-object p0

    .line 44
    :cond_4
    const/4 p0, 0x0

    .line 45
    return-object p0
.end method

.method private getContainerIdFromEvent(Lcom/apple/android/music/playback/reporting/PlayActivityEvent;)Ljava/lang/String;
    .locals 4

    .line 1
    iget-wide v0, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->containerAdamId:J

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    cmp-long p0, v0, v2

    .line 6
    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    invoke-static {v0, v1}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    iget-object p0, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->playlistGlobalId:Ljava/lang/String;

    .line 15
    .line 16
    if-eqz p0, :cond_1

    .line 17
    .line 18
    return-object p0

    .line 19
    :cond_1
    iget-object p0, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->stationId:Ljava/lang/String;

    .line 20
    .line 21
    if-eqz p0, :cond_2

    .line 22
    .line 23
    return-object p0

    .line 24
    :cond_2
    iget-wide v0, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->playlistCloudId:J

    .line 25
    .line 26
    cmp-long p0, v0, v2

    .line 27
    .line 28
    if-eqz p0, :cond_3

    .line 29
    .line 30
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    invoke-virtual {p0}, Ljava/lang/Long;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    return-object p0

    .line 39
    :cond_3
    iget-object p0, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->containerCloudAlbumId:Ljava/lang/String;

    .line 40
    .line 41
    if-eqz p0, :cond_4

    .line 42
    .line 43
    return-object p0

    .line 44
    :cond_4
    const/4 p0, 0x0

    .line 45
    return-object p0
.end method

.method private getDisplayType(ZLcom/apple/android/music/playback/reporting/LyricsSongInfo;)J
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    invoke-interface {p2}, Lcom/apple/android/music/playback/reporting/LyricsSongInfo;->getAvailableTiming()LDk/a;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    sget-object v0, LDk/a;->Line:LDk/a;

    .line 8
    .line 9
    if-ne p0, v0, :cond_0

    .line 10
    .line 11
    const-wide/16 p0, 0x2

    .line 12
    .line 13
    return-wide p0

    .line 14
    :cond_0
    if-nez p1, :cond_1

    .line 15
    .line 16
    invoke-interface {p2}, Lcom/apple/android/music/playback/reporting/LyricsSongInfo;->getAvailableTiming()LDk/a;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    sget-object p1, LDk/a;->Word:LDk/a;

    .line 21
    .line 22
    if-ne p0, p1, :cond_1

    .line 23
    .line 24
    const-wide/16 p0, 0x3

    .line 25
    .line 26
    return-wide p0

    .line 27
    :cond_1
    const-wide/16 p0, 0x1

    .line 28
    .line 29
    return-wide p0
.end method

.method public static declared-synchronized getInstance()Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;
    .locals 2

    .line 1
    const-class v0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->sInstance:Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;

    .line 5
    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    new-instance v1, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;

    .line 9
    .line 10
    invoke-direct {v1}, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v1, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->sInstance:Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :catchall_0
    move-exception v1

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    :goto_0
    sget-object v1, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->sInstance:Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    .line 20
    monitor-exit v0

    .line 21
    return-object v1

    .line 22
    :goto_1
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 23
    throw v1
.end method

.method private getPeriodIdForItemAtIndex(I)J
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->playbackQueueManager:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 8
    .line 9
    const-wide/16 v0, 0x0

    .line 10
    .line 11
    if-nez p0, :cond_0

    .line 12
    .line 13
    return-wide v0

    .line 14
    :cond_0
    invoke-interface {p0, p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getItemAtIndex(I)Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    if-eqz p0, :cond_1

    .line 19
    .line 20
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getPlaybackQueueId()J

    .line 21
    .line 22
    .line 23
    move-result-wide p0

    .line 24
    return-wide p0

    .line 25
    :cond_1
    return-wide v0
.end method

.method private isOffline(Lcom/apple/android/music/playback/player/MediaPlayerContext;)Z
    .locals 0

    .line 1
    invoke-interface {p1}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->getConnectivityChecker()Lcom/apple/android/music/playback/connectivity/ConnectivityChecker;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, Lcom/apple/android/music/playback/connectivity/ConnectivityChecker;->isConnectedToInternet()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    xor-int/lit8 p0, p0, 0x1

    .line 10
    .line 11
    return p0
.end method

.method private populateFieldsPlayEvent(Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/apple/android/music/playback/player/MediaPlayerContextFactory;->createPlayerContext()Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-wide v1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->startTime:J

    .line 6
    .line 7
    invoke-virtual {p1, v1, v2}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemStartPosition(J)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 8
    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-virtual {p1, v1}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemLyricsId(Ljava/lang/String;)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 12
    .line 13
    .line 14
    invoke-interface {v0}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->isSubscriptionEnabled()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    invoke-virtual {p1, v1}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->subscriptionEnabled(Z)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 19
    .line 20
    .line 21
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getInstance()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v1}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->isPrivateListeningEnabled()Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    invoke-virtual {p1, v1}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->privateEnabled(Z)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 30
    .line 31
    .line 32
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->isOffline(Lcom/apple/android/music/playback/player/MediaPlayerContext;)Z

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    invoke-virtual {p1, v1}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->offline(Z)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 37
    .line 38
    .line 39
    invoke-interface {v0}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->getStoreFront()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-virtual {p1, v0}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->storeFrontId(Ljava/lang/String;)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 44
    .line 45
    .line 46
    iget-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->clientAppPackageName:Ljava/lang/String;

    .line 47
    .line 48
    iput-object v0, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->clientAppPackageName:Ljava/lang/String;

    .line 49
    .line 50
    iget-object p0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->clientAppVersion:Ljava/lang/String;

    .line 51
    .line 52
    iput-object p0, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->clientAppVersion:Ljava/lang/String;

    .line 53
    .line 54
    return-void
.end method

.method public static recordPlayActivityEvent(Lcom/apple/android/music/playback/reporting/PlayActivityEvent;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/playback/reporting/ReportingServiceApi26;->enqueueWork(Lcom/apple/android/music/playback/reporting/PlayActivityEvent;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private setDurationHLS(Lcom/apple/android/music/playback/player/MediaPlayer;Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;)V
    .locals 1

    .line 1
    iget p0, p2, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemType:I

    .line 2
    .line 3
    const/4 v0, 0x4

    .line 4
    if-eq p0, v0, :cond_1

    .line 5
    .line 6
    const/4 v0, 0x7

    .line 7
    if-ne p0, v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    return-void

    .line 11
    :cond_1
    :goto_0
    invoke-interface {p1}, Lcom/apple/android/music/playback/player/MediaPlayer;->isLiveStream()Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    if-eqz p0, :cond_2

    .line 16
    .line 17
    const-wide/16 p0, 0x0

    .line 18
    .line 19
    goto :goto_1

    .line 20
    :cond_2
    invoke-interface {p1}, Lcom/apple/android/music/playback/player/MediaPlayer;->getDuration()J

    .line 21
    .line 22
    .line 23
    move-result-wide p0

    .line 24
    :goto_1
    invoke-virtual {p2, p0, p1}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemDuration(J)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method private setVocalAttenuationFields(Lcom/apple/android/music/playback/player/MediaPlayer;Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;)V
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    invoke-virtual {p2, p1}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->attenuationAvailable(I)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 3
    .line 4
    .line 5
    iget p0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->vocalAttenuationDuration:I

    .line 6
    .line 7
    invoke-virtual {p2, p0}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->vocalAttenuationDurationMs(I)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method private updateEndPlayEventStartPosition(Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;)V
    .locals 2

    .line 1
    iget v0, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemType:I

    .line 2
    .line 3
    const/16 v1, 0x9

    .line 4
    .line 5
    if-eq v0, v1, :cond_0

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->previousEvent:Lcom/apple/android/music/playback/reporting/PlayActivityEvent;

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->eventType:I

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    iget-wide v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->itemEndPosition:J

    .line 16
    .line 17
    invoke-virtual {p1, v0, v1}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemStartPosition(J)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method


# virtual methods
.method public addEndPlayEventManualPlayback(Lcom/apple/android/music/playback/player/MediaPlayer;IJZ[BI)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->lastStartEventBuilder:Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v1, 0x0

    .line 7
    invoke-virtual {v0, v1}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->eventType(I)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->lastStartEventBuilder:Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 11
    .line 12
    invoke-virtual {v0, p3, p4}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemEndPosition(J)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 13
    .line 14
    .line 15
    iget-object p3, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->lastStartEventBuilder:Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 16
    .line 17
    invoke-virtual {p3, p2}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->eventEndReasonType(I)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 18
    .line 19
    .line 20
    if-eqz p6, :cond_1

    .line 21
    .line 22
    iget-object p2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->lastStartEventBuilder:Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 23
    .line 24
    invoke-virtual {p2, p6}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->timeMetadata([B)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 25
    .line 26
    .line 27
    :cond_1
    if-ltz p7, :cond_2

    .line 28
    .line 29
    iget-object p2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->lastStartEventBuilder:Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 30
    .line 31
    invoke-interface {p1, p2, p7}, Lcom/apple/android/music/playback/player/MediaPlayer;->populatePlayActivityEventForIndex(Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;I)V

    .line 32
    .line 33
    .line 34
    :cond_2
    iget-object p2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->formatChangesByPid:Ljava/util/HashMap;

    .line 35
    .line 36
    iget-wide p3, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->lastStartEventPeriodId:J

    .line 37
    .line 38
    invoke-static {p3, p4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 39
    .line 40
    .line 41
    move-result-object p3

    .line 42
    invoke-virtual {p2, p3}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result p2

    .line 46
    const/4 p3, 0x0

    .line 47
    if-eqz p2, :cond_3

    .line 48
    .line 49
    iget-object p2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->formatChangesByPid:Ljava/util/HashMap;

    .line 50
    .line 51
    iget-wide p6, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->lastStartEventPeriodId:J

    .line 52
    .line 53
    invoke-static {p6, p7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 54
    .line 55
    .line 56
    move-result-object p4

    .line 57
    invoke-virtual {p2, p4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object p2

    .line 61
    check-cast p2, Lcom/google/android/exoplayer2/Format;

    .line 62
    .line 63
    invoke-static {p2}, Lcom/apple/android/music/playback/player/PlaybackFormat;->fromFormat(Lcom/google/android/exoplayer2/Format;)Lcom/apple/android/music/playback/player/PlaybackFormat;

    .line 64
    .line 65
    .line 66
    move-result-object p2

    .line 67
    goto :goto_0

    .line 68
    :cond_3
    move-object p2, p3

    .line 69
    :goto_0
    invoke-interface {p1}, Lcom/apple/android/music/playback/player/MediaPlayer;->getCurrentPlaybackFormat()Lcom/apple/android/music/playback/player/PlaybackFormat;

    .line 70
    .line 71
    .line 72
    move-result-object p4

    .line 73
    if-nez p2, :cond_4

    .line 74
    .line 75
    goto :goto_1

    .line 76
    :cond_4
    invoke-virtual {p2}, Lcom/apple/android/music/playback/player/PlaybackFormat;->toString()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    :goto_1
    if-nez p4, :cond_5

    .line 80
    .line 81
    goto :goto_2

    .line 82
    :cond_5
    invoke-virtual {p4}, Lcom/apple/android/music/playback/player/PlaybackFormat;->toString()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    :goto_2
    iget-object p6, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->lastStartEventBuilder:Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 86
    .line 87
    if-nez p2, :cond_6

    .line 88
    .line 89
    move-object p2, p4

    .line 90
    :cond_6
    invoke-virtual {p6, p2}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->setAudioQualityProvided(Lcom/apple/android/music/playback/player/PlaybackFormat;)V

    .line 91
    .line 92
    .line 93
    iget-object p2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->lastStartEventBuilder:Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 94
    .line 95
    iget-wide p6, p2, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemSubscriptionId:J

    .line 96
    .line 97
    invoke-interface {p1, p6, p7}, Lcom/apple/android/music/playback/player/MediaPlayer;->getTargetedPlaybackFormat(J)Lcom/apple/android/music/playback/player/PlaybackFormat;

    .line 98
    .line 99
    .line 100
    move-result-object p4

    .line 101
    invoke-virtual {p2, p4}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->setAudioQualityTargeted(Lcom/apple/android/music/playback/player/PlaybackFormat;)V

    .line 102
    .line 103
    .line 104
    iget-object p2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->lastStartEventBuilder:Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 105
    .line 106
    invoke-direct {p0, p2}, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->populateFieldsPlayEvent(Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;)V

    .line 107
    .line 108
    .line 109
    iget-object p2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->lastStartEventBuilder:Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 110
    .line 111
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->setDurationHLS(Lcom/apple/android/music/playback/player/MediaPlayer;Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;)V

    .line 112
    .line 113
    .line 114
    if-nez p5, :cond_7

    .line 115
    .line 116
    iget-object p2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->lastStartEventBuilder:Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 117
    .line 118
    invoke-direct {p0, p2}, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->updateEndPlayEventStartPosition(Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;)V

    .line 119
    .line 120
    .line 121
    :cond_7
    iget-object p2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->lastStartEventBuilder:Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 122
    .line 123
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->setVocalAttenuationFields(Lcom/apple/android/music/playback/player/MediaPlayer;Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;)V

    .line 124
    .line 125
    .line 126
    iget-object p1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->lastStartEventBuilder:Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 127
    .line 128
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->addEvent(Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;)V

    .line 129
    .line 130
    .line 131
    iput-object p3, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->lastStartEventBuilder:Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 132
    .line 133
    return-void
.end method

.method public addEndPlayEventSameQueue(Lcom/apple/android/music/playback/player/MediaPlayer;IJJZ[BI)V
    .locals 0

    .line 2
    iput-wide p3, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->startTime:J

    .line 3
    new-instance p3, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    invoke-direct {p3}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;-><init>()V

    const/4 p4, 0x0

    .line 4
    invoke-virtual {p3, p4}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->eventType(I)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 5
    invoke-virtual {p3, p5, p6}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemEndPosition(J)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 6
    invoke-virtual {p3, p2}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->eventEndReasonType(I)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    if-eqz p8, :cond_0

    .line 7
    invoke-virtual {p3, p8}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->timeMetadata([B)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 8
    :cond_0
    invoke-interface {p1, p3, p9}, Lcom/apple/android/music/playback/player/MediaPlayer;->populatePlayActivityEventForIndex(Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;I)V

    .line 9
    invoke-direct {p0, p3}, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->populateFieldsPlayEvent(Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;)V

    .line 10
    invoke-direct {p0, p1, p3}, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->setDurationHLS(Lcom/apple/android/music/playback/player/MediaPlayer;Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;)V

    if-nez p7, :cond_1

    .line 11
    invoke-direct {p0, p3}, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->updateEndPlayEventStartPosition(Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;)V

    .line 12
    :cond_1
    invoke-direct {p0, p9}, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->getPeriodIdForItemAtIndex(I)J

    move-result-wide p4

    .line 13
    iget-object p2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->formatChangesByPid:Ljava/util/HashMap;

    invoke-static {p4, p5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p6

    invoke-virtual {p2, p6}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_2

    .line 14
    iget-object p2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->formatChangesByPid:Ljava/util/HashMap;

    invoke-static {p4, p5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p4

    invoke-virtual {p2, p4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lcom/google/android/exoplayer2/Format;

    .line 15
    invoke-static {p2}, Lcom/apple/android/music/playback/player/PlaybackFormat;->fromFormat(Lcom/google/android/exoplayer2/Format;)Lcom/apple/android/music/playback/player/PlaybackFormat;

    move-result-object p2

    goto :goto_0

    :cond_2
    const/4 p2, 0x0

    .line 16
    :goto_0
    invoke-interface {p1}, Lcom/apple/android/music/playback/player/MediaPlayer;->getCurrentPlaybackFormat()Lcom/apple/android/music/playback/player/PlaybackFormat;

    move-result-object p4

    if-nez p2, :cond_3

    goto :goto_1

    .line 17
    :cond_3
    invoke-virtual {p2}, Lcom/apple/android/music/playback/player/PlaybackFormat;->toString()Ljava/lang/String;

    :goto_1
    if-nez p4, :cond_4

    goto :goto_2

    .line 18
    :cond_4
    invoke-virtual {p4}, Lcom/apple/android/music/playback/player/PlaybackFormat;->toString()Ljava/lang/String;

    :goto_2
    if-nez p2, :cond_5

    move-object p2, p4

    .line 19
    :cond_5
    invoke-virtual {p3, p2}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->setAudioQualityProvided(Lcom/apple/android/music/playback/player/PlaybackFormat;)V

    .line 20
    iget-wide p4, p3, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemSubscriptionId:J

    invoke-interface {p1, p4, p5}, Lcom/apple/android/music/playback/player/MediaPlayer;->getTargetedPlaybackFormat(J)Lcom/apple/android/music/playback/player/PlaybackFormat;

    move-result-object p2

    invoke-virtual {p3, p2}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->setAudioQualityTargeted(Lcom/apple/android/music/playback/player/PlaybackFormat;)V

    .line 21
    invoke-direct {p0, p1, p3}, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->setVocalAttenuationFields(Lcom/apple/android/music/playback/player/MediaPlayer;Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;)V

    .line 22
    invoke-direct {p0, p3}, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->addEvent(Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;)V

    return-void
.end method

.method public addEndPlayEventSameQueue(Lcom/apple/android/music/playback/player/MediaPlayer;IJZ[BI)V
    .locals 10

    .line 1
    iget-wide v3, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->startTime:J

    move-object v0, p0

    move-object v1, p1

    move v2, p2

    move-wide v5, p3

    move v7, p5

    move-object/from16 v8, p6

    move/from16 v9, p7

    invoke-virtual/range {v0 .. v9}, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->addEndPlayEventSameQueue(Lcom/apple/android/music/playback/player/MediaPlayer;IJJZ[BI)V

    return-void
.end method

.method public addListener(Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter$Listener;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->listeners:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->listeners:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->listeners:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 13
    .line 14
    invoke-virtual {p0, p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public addLyricsPlayEvent(Lcom/apple/android/music/playback/reporting/LyricsSongInfo;JJIZ)V
    .locals 9

    .line 1
    const-string v8, "now_playing"

    move-object v0, p0

    move-object v1, p1

    move-wide v2, p2

    move-wide v4, p4

    move v6, p6

    move/from16 v7, p7

    invoke-virtual/range {v0 .. v8}, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->addLyricsPlayEvent(Lcom/apple/android/music/playback/reporting/LyricsSongInfo;JJIZLjava/lang/String;)V

    return-void
.end method

.method public addLyricsPlayEvent(Lcom/apple/android/music/playback/reporting/LyricsSongInfo;JJIZLjava/lang/String;)V
    .locals 7

    .line 2
    invoke-interface {p1}, Lcom/apple/android/music/playback/reporting/LyricsSongInfo;->getAdamId()J

    move-result-wide p2

    .line 3
    invoke-interface {p1}, Lcom/apple/android/music/playback/reporting/LyricsSongInfo;->getQueueId()J

    move-result-wide v0

    .line 4
    invoke-interface {p1}, Lcom/apple/android/music/playback/reporting/LyricsSongInfo;->getLyricsId()Ljava/lang/String;

    .line 5
    invoke-interface {p1}, Lcom/apple/android/music/playback/reporting/LyricsSongInfo;->getLanguage()Ljava/lang/String;

    .line 6
    invoke-interface {p1}, Lcom/apple/android/music/playback/reporting/LyricsSongInfo;->isTimingLineType()Z

    const-wide/16 v2, 0x0

    cmp-long v4, p2, v2

    if-nez v4, :cond_0

    return-void

    :cond_0
    const/16 v4, 0xc

    if-eq p6, v4, :cond_1

    const/16 v4, 0xd

    if-eq p6, v4, :cond_1

    const/16 v4, 0xf

    if-eq p6, v4, :cond_1

    .line 7
    new-instance p4, Ljava/util/Date;

    invoke-direct {p4}, Ljava/util/Date;-><init>()V

    invoke-virtual {p4}, Ljava/util/Date;->getTime()J

    move-result-wide p4

    iget-wide v4, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->lyricsStartViewingTimestamp:J

    sub-long/2addr p4, v4

    .line 8
    :cond_1
    new-instance p6, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    invoke-direct {p6}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;-><init>()V

    .line 9
    invoke-direct {p0, p6}, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->populateFieldsPlayEvent(Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;)V

    const/4 v4, 0x2

    .line 10
    invoke-virtual {p6, v4}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->eventType(I)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 11
    iget-object v5, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->playbackQueueManager:Ljava/lang/ref/WeakReference;

    if-eqz v5, :cond_2

    invoke-virtual {v5}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    goto :goto_0

    :cond_2
    const/4 v5, 0x0

    :goto_0
    if-eqz v5, :cond_3

    .line 12
    invoke-interface {v5, v0, v1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->indexOfId(J)I

    move-result v0

    const/4 v1, -0x1

    if-eq v0, v1, :cond_4

    .line 13
    invoke-interface {v5, p6, v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->populatePlayActivityEventForIndex(Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;I)V

    goto :goto_1

    .line 14
    :cond_3
    iget-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->lyricsLastEvent:Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    if-eqz v0, :cond_4

    iget-wide v5, v0, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemSubscriptionId:J

    cmp-long v1, v5, p2

    if-nez v1, :cond_4

    .line 15
    iget v0, v0, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->containerType:I

    invoke-virtual {p6, v0}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->containerType(I)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 16
    iget-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->lyricsLastEvent:Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    iget-wide v0, v0, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->containerAdamId:J

    invoke-virtual {p6, v0, v1}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->containerAdamId(J)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 17
    iget-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->lyricsLastEvent:Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    iget-object v0, v0, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->playlistGlobalId:Ljava/lang/String;

    invoke-virtual {p6, v0}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->playlistGlobalId(Ljava/lang/String;)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 18
    iget-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->lyricsLastEvent:Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    iget-object v0, v0, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->stationId:Ljava/lang/String;

    invoke-virtual {p6, v0}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->stationId(Ljava/lang/String;)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 19
    iget-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->lyricsLastEvent:Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    iget-wide v0, v0, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemSubscriptionId:J

    invoke-virtual {p6, v0, v1}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemSubscriptionId(J)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 20
    iget-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->lyricsLastEvent:Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    iget v0, v0, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemType:I

    invoke-virtual {p6, v0}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemType(I)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 21
    iget-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->lyricsLastEvent:Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    iget-object v0, v0, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->containerCloudAlbumId:Ljava/lang/String;

    invoke-virtual {p6, v0}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->containerCloudAlbumId(Ljava/lang/String;)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 22
    iget-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->lyricsLastEvent:Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    iget-wide v0, v0, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->playlistCloudId:J

    invoke-virtual {p6, v0, v1}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->playlistCloudId(J)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 23
    iget-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->lyricsLastEvent:Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    iget-object v0, v0, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->storeFrontId:Ljava/lang/String;

    invoke-virtual {p6, v0}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->storeFrontId(Ljava/lang/String;)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 24
    iget-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->lyricsLastEvent:Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    iget-wide v0, v0, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemPurchaseId:J

    invoke-virtual {p6, v0, v1}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemPurchaseId(J)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 25
    :cond_4
    :goto_1
    iget-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->lyricsLastEvent:Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    if-eqz v0, :cond_5

    iget-wide v5, v0, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemSubscriptionId:J

    cmp-long v1, v5, p2

    if-nez v1, :cond_5

    .line 26
    iget-wide v0, v0, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemCloudId:J

    invoke-virtual {p6, v0, v1}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemCloudId(J)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 27
    iget-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->lyricsLastEvent:Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    iget v0, v0, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemMediaType:I

    invoke-virtual {p6, v0}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemMediaType(I)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 28
    :cond_5
    invoke-virtual {p6, p2, p3}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemSubscriptionId(J)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 29
    invoke-static {}, Ljava/util/TimeZone;->getDefault()Ljava/util/TimeZone;

    move-result-object p2

    new-instance p3, Ljava/util/Date;

    invoke-direct {p3}, Ljava/util/Date;-><init>()V

    invoke-virtual {p3}, Ljava/util/Date;->getTime()J

    move-result-wide v0

    invoke-virtual {p2, v0, v1}, Ljava/util/TimeZone;->getOffset(J)I

    move-result p2

    div-int/lit16 p2, p2, 0x3e8

    invoke-virtual {p6, p2}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->timeZoneOffset(I)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    const/4 p2, 0x0

    .line 30
    invoke-virtual {p6, p2}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->eventEndReasonType(I)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 31
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    invoke-virtual {p6, v0, v1}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->timestamp(J)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 32
    invoke-virtual {p6, v2, v3}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemStartPosition(J)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 33
    invoke-virtual {p6, p4, p5}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemEndPosition(J)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 34
    invoke-virtual {p6, v4}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->eventType(I)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    const/4 p3, 0x1

    .line 35
    invoke-virtual {p6, p3}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemType(I)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    if-eqz p8, :cond_6

    goto :goto_2

    .line 36
    :cond_6
    const-string p8, "now_playing"

    :goto_2
    invoke-virtual {p6, p8}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->featureName(Ljava/lang/String;)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 37
    invoke-interface {p1}, Lcom/apple/android/music/playback/reporting/LyricsSongInfo;->getLyricsId()Ljava/lang/String;

    move-result-object p3

    invoke-virtual {p6, p3}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemLyricsId(Ljava/lang/String;)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 38
    invoke-interface {p1}, Lcom/apple/android/music/playback/reporting/LyricsSongInfo;->getLanguage()Ljava/lang/String;

    move-result-object p3

    invoke-virtual {p6, p3}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->lyricsLanguage(Ljava/lang/String;)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 39
    invoke-direct {p0, p7, p1}, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->getDisplayType(ZLcom/apple/android/music/playback/reporting/LyricsSongInfo;)J

    move-result-wide p3

    invoke-virtual {p6, p3, p4}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->displayType(J)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 40
    invoke-virtual {p6, v2, v3}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemDuration(J)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 41
    invoke-virtual {p6, v4}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->userPreferenceLyricsSyllable(I)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 42
    iget-boolean p1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->isPronunciationDisplayed:Z

    invoke-virtual {p6, p1}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->displayTransliteration(Z)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 43
    iget-boolean p1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->isTranslationDisplayed:Z

    invoke-virtual {p6, p1}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->displayTranslation(Z)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 44
    invoke-direct {p0, p6, p2}, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->addEvent(Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;Z)V

    return-void
.end method

.method public addStartPlayEvent(Lcom/apple/android/music/playback/player/MediaPlayer;JJZLcom/apple/android/music/playback/model/PlayerQueueItem;)V
    .locals 7

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    iput-wide v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->endBeforePauseTime:J

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    iput v2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->vocalAttenuationDuration:I

    .line 7
    .line 8
    new-instance v2, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 9
    .line 10
    invoke-direct {v2}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;-><init>()V

    .line 11
    .line 12
    .line 13
    const/4 v3, 0x1

    .line 14
    invoke-virtual {v2, v3}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->eventType(I)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 15
    .line 16
    .line 17
    invoke-interface {p1}, Lcom/apple/android/music/playback/player/MediaPlayer;->getPlaybackQueueIndex()I

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    invoke-interface {p1, v2, v3}, Lcom/apple/android/music/playback/player/MediaPlayer;->populatePlayActivityEventForIndex(Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;I)V

    .line 22
    .line 23
    .line 24
    const-wide/16 v3, 0x1f4

    .line 25
    .line 26
    if-eqz p6, :cond_0

    .line 27
    .line 28
    iput-wide v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->startTime:J

    .line 29
    .line 30
    invoke-interface {p1}, Lcom/apple/android/music/playback/player/MediaPlayer;->getCurrentItem()Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 31
    .line 32
    .line 33
    move-result-object p4

    .line 34
    if-eqz p4, :cond_3

    .line 35
    .line 36
    invoke-interface {p4}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 37
    .line 38
    .line 39
    move-result-object p4

    .line 40
    if-eqz p4, :cond_3

    .line 41
    .line 42
    invoke-interface {p4}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->shouldBookmarkPlayPosition()Z

    .line 43
    .line 44
    .line 45
    move-result p4

    .line 46
    if-eqz p4, :cond_3

    .line 47
    .line 48
    iput-wide p2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->startTime:J

    .line 49
    .line 50
    cmp-long p2, p2, v3

    .line 51
    .line 52
    if-gtz p2, :cond_3

    .line 53
    .line 54
    iput-wide v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->startTime:J

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_0
    const-wide/16 v5, -0x1

    .line 58
    .line 59
    cmp-long p6, p4, v5

    .line 60
    .line 61
    if-eqz p6, :cond_2

    .line 62
    .line 63
    iget-object p2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->lastStartEventBuilder:Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 64
    .line 65
    if-eqz p2, :cond_1

    .line 66
    .line 67
    iput-wide p4, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->startTime:J

    .line 68
    .line 69
    iget-wide p2, p2, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemEndPosition:J

    .line 70
    .line 71
    iput-wide p2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->endBeforePauseTime:J

    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_1
    iput-wide v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->startTime:J

    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_2
    iput-wide p2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->startTime:J

    .line 78
    .line 79
    cmp-long p2, p2, v3

    .line 80
    .line 81
    if-gtz p2, :cond_3

    .line 82
    .line 83
    iput-wide v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->startTime:J

    .line 84
    .line 85
    :cond_3
    :goto_0
    invoke-direct {p0, v2}, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->populateFieldsPlayEvent(Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;)V

    .line 86
    .line 87
    .line 88
    iput-object v2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->lastStartEventBuilder:Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 89
    .line 90
    if-nez p7, :cond_4

    .line 91
    .line 92
    goto :goto_1

    .line 93
    :cond_4
    invoke-interface {p7}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getPlaybackQueueId()J

    .line 94
    .line 95
    .line 96
    move-result-wide v0

    .line 97
    :goto_1
    iput-wide v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->lastStartEventPeriodId:J

    .line 98
    .line 99
    invoke-direct {p0, v2}, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->addEvent(Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;)V

    .line 100
    .line 101
    .line 102
    invoke-interface {p1}, Lcom/apple/android/music/playback/player/MediaPlayer;->getCurrentPosition()J

    .line 103
    .line 104
    .line 105
    return-void
.end method

.method public addTimedMetadataEvent(Lcom/apple/android/music/playback/player/MediaPlayer;JZ[B)V
    .locals 9

    .line 1
    if-nez p5, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->lastStartEventBuilder:Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 5
    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    iget-object v1, v0, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->stationId:Ljava/lang/String;

    .line 9
    .line 10
    iput-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->hlsLastEvent:Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 11
    .line 12
    :cond_1
    iget-object v1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->hlsLastEvent:Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 13
    .line 14
    if-eqz v1, :cond_8

    .line 15
    .line 16
    const/4 v1, 0x7

    .line 17
    if-eqz v0, :cond_2

    .line 18
    .line 19
    iget v0, v0, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemType:I

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_2
    move v0, v1

    .line 23
    :goto_0
    invoke-interface {p1}, Lcom/apple/android/music/playback/player/MediaPlayer;->isLiveStream()Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    const-wide/16 v3, 0x0

    .line 28
    .line 29
    if-eqz v2, :cond_3

    .line 30
    .line 31
    move-wide v5, v3

    .line 32
    goto :goto_1

    .line 33
    :cond_3
    iget-object v2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->hlsLastEvent:Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 34
    .line 35
    iget-wide v5, v2, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemStartPosition:J

    .line 36
    .line 37
    :goto_1
    invoke-interface {p1}, Lcom/apple/android/music/playback/player/MediaPlayer;->isLiveStream()Z

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    if-nez v2, :cond_5

    .line 42
    .line 43
    iget-wide v7, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->endBeforePauseTime:J

    .line 44
    .line 45
    cmp-long v2, v7, v3

    .line 46
    .line 47
    if-nez v2, :cond_4

    .line 48
    .line 49
    iget-object v2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->hlsLastEvent:Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 50
    .line 51
    iget-wide v2, v2, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemEndPosition:J

    .line 52
    .line 53
    add-long/2addr v2, p2

    .line 54
    move-wide p2, v2

    .line 55
    goto :goto_2

    .line 56
    :cond_4
    add-long/2addr v7, p2

    .line 57
    move-wide p2, v7

    .line 58
    :cond_5
    :goto_2
    iget-object v2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->hlsLastEvent:Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 59
    .line 60
    iget-object v2, v2, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->stationId:Ljava/lang/String;

    .line 61
    .line 62
    invoke-interface {p1}, Lcom/apple/android/music/playback/player/MediaPlayer;->isLiveStream()Z

    .line 63
    .line 64
    .line 65
    iget-object v2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->hlsLastEvent:Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 66
    .line 67
    const/4 v3, 0x0

    .line 68
    invoke-virtual {v2, v3}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->eventType(I)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 69
    .line 70
    .line 71
    iget-object v2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->hlsLastEvent:Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 72
    .line 73
    invoke-virtual {v2, p5}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->timeMetadata([B)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 74
    .line 75
    .line 76
    iget-object p5, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->hlsLastEvent:Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 77
    .line 78
    invoke-virtual {p5, v1}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemType(I)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 79
    .line 80
    .line 81
    iget-object p5, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->hlsLastEvent:Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 82
    .line 83
    invoke-virtual {p5, v3}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->eventEndReasonType(I)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 84
    .line 85
    .line 86
    iget-object p5, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->hlsLastEvent:Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 87
    .line 88
    invoke-virtual {p5, v5, v6}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemStartPosition(J)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 89
    .line 90
    .line 91
    iget-object p5, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->hlsLastEvent:Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 92
    .line 93
    invoke-virtual {p5, p2, p3}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemEndPosition(J)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 94
    .line 95
    .line 96
    iget-object p5, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->hlsLastEvent:Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 97
    .line 98
    invoke-direct {p0, p1, p5}, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->setDurationHLS(Lcom/apple/android/music/playback/player/MediaPlayer;Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;)V

    .line 99
    .line 100
    .line 101
    if-nez p4, :cond_6

    .line 102
    .line 103
    iget-object p5, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->hlsLastEvent:Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 104
    .line 105
    invoke-direct {p0, p5}, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->updateEndPlayEventStartPosition(Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;)V

    .line 106
    .line 107
    .line 108
    :cond_6
    iget-object p5, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->hlsLastEvent:Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 109
    .line 110
    invoke-direct {p0, p1, p5}, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->setVocalAttenuationFields(Lcom/apple/android/music/playback/player/MediaPlayer;Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;)V

    .line 111
    .line 112
    .line 113
    iget-object p1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->hlsLastEvent:Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 114
    .line 115
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->addEvent(Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;)V

    .line 116
    .line 117
    .line 118
    iget-object p1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->listeners:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 119
    .line 120
    if-eqz p1, :cond_7

    .line 121
    .line 122
    invoke-virtual {p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    :goto_3
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 127
    .line 128
    .line 129
    move-result p5

    .line 130
    if-eqz p5, :cond_7

    .line 131
    .line 132
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    move-result-object p5

    .line 136
    check-cast p5, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter$Listener;

    .line 137
    .line 138
    invoke-interface {p5, p2, p3, p4}, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter$Listener;->onTimeMetaDataPlayEndEventFired(JZ)V

    .line 139
    .line 140
    .line 141
    goto :goto_3

    .line 142
    :cond_7
    iget-object p0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->lastStartEventBuilder:Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 143
    .line 144
    if-eqz p0, :cond_8

    .line 145
    .line 146
    invoke-virtual {p0, v0}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemType(I)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 147
    .line 148
    .line 149
    :cond_8
    return-void
.end method

.method public onPlaybackAudioVariantChanged(Lcom/apple/android/music/playback/player/MediaPlayer;IJLcom/google/android/exoplayer2/Format;Lcom/google/android/exoplayer2/Format;)V
    .locals 0

    .line 1
    invoke-static {p6}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->formatChangesByPid:Ljava/util/HashMap;

    .line 5
    .line 6
    invoke-static {p3, p4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p0, p1, p6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public removeListener(Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter$Listener;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->listeners:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-virtual {p0, p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public resetStartEvent()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->lastStartEventBuilder:Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 3
    .line 4
    return-void
.end method

.method public setIsPronunciationDisplayed(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->isPronunciationDisplayed:Z

    .line 2
    .line 3
    return-void
.end method

.method public setIsTranslationDisplayed(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->isTranslationDisplayed:Z

    .line 2
    .line 3
    return-void
.end method

.method public setPlaybackQueueManager(Ljava/lang/ref/WeakReference;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/ref/WeakReference<",
            "Lcom/apple/android/music/playback/queue/PlaybackQueueManager;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->playbackQueueManager:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    return-void
.end method

.method public startLyricsPlayEvent()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->lastStartEventBuilder:Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 2
    .line 3
    iput-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->lyricsLastEvent:Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 4
    .line 5
    const-wide/16 v0, 0x0

    .line 6
    .line 7
    iput-wide v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->preSkipScreenTime:J

    .line 8
    .line 9
    new-instance v0, Ljava/util/Date;

    .line 10
    .line 11
    invoke-direct {v0}, Ljava/util/Date;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/util/Date;->getTime()J

    .line 15
    .line 16
    .line 17
    move-result-wide v0

    .line 18
    iput-wide v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->lyricsStartViewingTimestamp:J

    .line 19
    .line 20
    return-void
.end method

.method public updateVocalAttenuationDuration(Lcom/apple/android/music/playback/player/MediaPlayer;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->vocalAttenuationDuration:I

    .line 2
    .line 3
    return-void
.end method

.method public updateVocalAttenuationState(Lcom/apple/android/music/playback/player/MediaPlayer;)V
    .locals 0

    .line 1
    invoke-interface {p1}, Lcom/apple/android/music/playback/player/MediaPlayer;->getVocalAttenuationState()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    iput p1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->vocalAttenuationState:I

    .line 6
    .line 7
    return-void
.end method
