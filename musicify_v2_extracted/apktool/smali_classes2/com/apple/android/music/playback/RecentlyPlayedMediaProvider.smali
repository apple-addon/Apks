.class public final Lcom/apple/android/music/playback/RecentlyPlayedMediaProvider;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/playback/BrowserMediaProvider;
.implements Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/RecentlyPlayedMediaProvider$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u0008\n\u0002\u0008\t\n\u0002\u0010\t\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u000f\u0008\u0007\u0018\u0000 G2\u00020\u00012\u00020\u0002:\u0001GB\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J%\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u00072\u0008\u0010\t\u001a\u0004\u0018\u00010\u0007H\u0002\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u001e\u0010\u0012\u001a\u0008\u0012\u0004\u0012\u00020\n0\u00112\u0006\u0010\r\u001a\u00020\u0007H\u0096@\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J+\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u00142\u0008\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0008\u0010\u0018\u001a\u0004\u0018\u00010\u0016H\u0016\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u001f\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0016H\u0016\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u0014H\u0016\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\'\u0010#\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020 H\u0016\u00a2\u0006\u0004\u0008#\u0010$J\u0017\u0010%\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u0014H\u0016\u00a2\u0006\u0004\u0008%\u0010\u001fJ\u001f\u0010\'\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010&\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\'\u0010(J\'\u0010,\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010)\u001a\u00020\u00162\u0006\u0010+\u001a\u00020*H\u0016\u00a2\u0006\u0004\u0008,\u0010-J\'\u0010/\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u00142\u000e\u0010.\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0011H\u0016\u00a2\u0006\u0004\u0008/\u00100J\u001f\u00103\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u00102\u001a\u000201H\u0016\u00a2\u0006\u0004\u00083\u00104J\u001f\u00107\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u00106\u001a\u000205H\u0016\u00a2\u0006\u0004\u00087\u00108J!\u0010;\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u00142\u0008\u0010:\u001a\u0004\u0018\u000109H\u0016\u00a2\u0006\u0004\u0008;\u0010<J\u001f\u0010>\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010=\u001a\u00020 H\u0016\u00a2\u0006\u0004\u0008>\u0010?J\u001f\u0010A\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010@\u001a\u00020 H\u0016\u00a2\u0006\u0004\u0008A\u0010?R\u0017\u0010\u0004\u001a\u00020\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0004\u0010B\u001a\u0004\u0008C\u0010DR\u0018\u0010E\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008E\u0010F\u00a8\u0006H"
    }
    d2 = {
        "Lcom/apple/android/music/playback/RecentlyPlayedMediaProvider;",
        "Lcom/apple/android/music/playback/BrowserMediaProvider;",
        "Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;",
        "Landroid/content/Context;",
        "context",
        "<init>",
        "(Landroid/content/Context;)V",
        "",
        "id",
        "title",
        "Lz3/w;",
        "createPlayableMediaItem",
        "(Ljava/lang/String;Ljava/lang/String;)Lz3/w;",
        "parentId",
        "",
        "canProvideMediaForParentId",
        "(Ljava/lang/String;)Z",
        "",
        "provideMediaForParentId",
        "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Lcom/apple/android/music/playback/controller/MediaPlayerController;",
        "playerController",
        "Lcom/apple/android/music/playback/model/PlayerQueueItem;",
        "previousItem",
        "currentItem",
        "",
        "onCurrentItemChanged",
        "(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/model/PlayerQueueItem;Lcom/apple/android/music/playback/model/PlayerQueueItem;)V",
        "onMetadataUpdated",
        "(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/model/PlayerQueueItem;)V",
        "onPlayerStateRestored",
        "(Lcom/apple/android/music/playback/controller/MediaPlayerController;)V",
        "",
        "previousState",
        "currentState",
        "onPlaybackStateChanged",
        "(Lcom/apple/android/music/playback/controller/MediaPlayerController;II)V",
        "onPlaybackStateUpdated",
        "buffering",
        "onBufferingStateChanged",
        "(Lcom/apple/android/music/playback/controller/MediaPlayerController;Z)V",
        "queueItem",
        "",
        "endPosition",
        "onItemEnded",
        "(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/model/PlayerQueueItem;J)V",
        "playbackQueueItems",
        "onPlaybackQueueChanged",
        "(Lcom/apple/android/music/playback/controller/MediaPlayerController;Ljava/util/List;)V",
        "Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded;",
        "playbackQueueItemsAdded",
        "onPlaybackQueueItemsAdded",
        "(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded;)V",
        "Lcom/apple/android/music/playback/model/MediaPlayerException;",
        "error",
        "onPlaybackError",
        "(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/model/MediaPlayerException;)V",
        "Lcom/apple/android/music/playback/queue/PlaybackModeContainer;",
        "playbackModeContainer",
        "onPlaybackModeChanged",
        "(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/queue/PlaybackModeContainer;)V",
        "currentRepeatMode",
        "onPlaybackRepeatModeChanged",
        "(Lcom/apple/android/music/playback/controller/MediaPlayerController;I)V",
        "currentShuffleMode",
        "onPlaybackShuffleModeChanged",
        "Landroid/content/Context;",
        "getContext",
        "()Landroid/content/Context;",
        "recentlyPlayedItem",
        "Lcom/apple/android/music/playback/model/PlayerQueueItem;",
        "Companion",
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
.field public static final $stable:I

.field public static final Companion:Lcom/apple/android/music/playback/RecentlyPlayedMediaProvider$Companion;

.field public static final MEDIA_ID_RECENTS_ROOT:Ljava/lang/String; = "__RECENTS_ROOT__"

.field private static final TAG:Ljava/lang/String;


# instance fields
.field private final context:Landroid/content/Context;

.field private recentlyPlayedItem:Lcom/apple/android/music/playback/model/PlayerQueueItem;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/RecentlyPlayedMediaProvider$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/playback/RecentlyPlayedMediaProvider$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/playback/RecentlyPlayedMediaProvider;->Companion:Lcom/apple/android/music/playback/RecentlyPlayedMediaProvider$Companion;

    .line 8
    .line 9
    const/16 v0, 0x8

    .line 10
    .line 11
    sput v0, Lcom/apple/android/music/playback/RecentlyPlayedMediaProvider;->$stable:I

    .line 12
    .line 13
    const-string v0, "RecentlyPlayedMediaProvider"

    .line 14
    .line 15
    sput-object v0, Lcom/apple/android/music/playback/RecentlyPlayedMediaProvider;->TAG:Ljava/lang/String;

    .line 16
    .line 17
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/apple/android/music/playback/RecentlyPlayedMediaProvider;->context:Landroid/content/Context;

    .line 10
    .line 11
    return-void
.end method

.method public static final synthetic access$getTAG$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/playback/RecentlyPlayedMediaProvider;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method private final createPlayableMediaItem(Ljava/lang/String;Ljava/lang/String;)Lz3/w;
    .locals 8

    .line 1
    const/4 p0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    goto :goto_0

    .line 5
    :cond_0
    if-nez p2, :cond_1

    .line 6
    .line 7
    :goto_0
    return-object p0

    .line 8
    :cond_1
    new-instance v0, Lz3/y$a;

    .line 9
    .line 10
    invoke-direct {v0}, Lz3/y$a;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object p2, v0, Lz3/y$a;->a:Ljava/lang/CharSequence;

    .line 14
    .line 15
    sget-object p2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 16
    .line 17
    iput-object p2, v0, Lz3/y$a;->s:Ljava/lang/Boolean;

    .line 18
    .line 19
    sget-object p2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 20
    .line 21
    iput-object p2, v0, Lz3/y$a;->r:Ljava/lang/Boolean;

    .line 22
    .line 23
    iput-object p0, v0, Lz3/y$a;->n:Landroid/net/Uri;

    .line 24
    .line 25
    new-instance p0, Lz3/t;

    .line 26
    .line 27
    const/4 p2, 0x0

    .line 28
    invoke-direct {p0, p2}, Lz3/t;-><init>(Z)V

    .line 29
    .line 30
    .line 31
    iput-object p0, v0, Lz3/y$a;->i:Lz3/G;

    .line 32
    .line 33
    new-instance v6, Lz3/y;

    .line 34
    .line 35
    invoke-direct {v6, v0}, Lz3/y;-><init>(Lz3/y$a;)V

    .line 36
    .line 37
    .line 38
    new-instance p0, Lz3/w$c$a;

    .line 39
    .line 40
    invoke-direct {p0}, Lz3/w$c$a;-><init>()V

    .line 41
    .line 42
    .line 43
    sget-object p2, LUf/m0;->g:LUf/m0;

    .line 44
    .line 45
    sget-object p2, LUf/E;->b:LUf/E$b;

    .line 46
    .line 47
    sget-object p2, LUf/l0;->e:LUf/l0;

    .line 48
    .line 49
    sget-object p2, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 50
    .line 51
    sget-object p2, LUf/l0;->e:LUf/l0;

    .line 52
    .line 53
    new-instance p2, Lz3/w$f$a;

    .line 54
    .line 55
    invoke-direct {p2}, Lz3/w$f$a;-><init>()V

    .line 56
    .line 57
    .line 58
    sget-object v7, Lz3/w$h;->d:Lz3/w$h;

    .line 59
    .line 60
    new-instance v1, Lz3/w;

    .line 61
    .line 62
    new-instance v3, Lz3/w$d;

    .line 63
    .line 64
    invoke-direct {v3, p0}, Lz3/w$c;-><init>(Lz3/w$c$a;)V

    .line 65
    .line 66
    .line 67
    new-instance v5, Lz3/w$f;

    .line 68
    .line 69
    invoke-direct {v5, p2}, Lz3/w$f;-><init>(Lz3/w$f$a;)V

    .line 70
    .line 71
    .line 72
    const/4 v4, 0x0

    .line 73
    move-object v2, p1

    .line 74
    invoke-direct/range {v1 .. v7}, Lz3/w;-><init>(Ljava/lang/String;Lz3/w$d;Lz3/w$g;Lz3/w$f;Lz3/y;Lz3/w$h;)V

    .line 75
    .line 76
    .line 77
    return-object v1
.end method


# virtual methods
.method public canProvideMediaForParentId(Ljava/lang/String;)Z
    .locals 1

    .line 1
    const-string p0, "parentId"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 p0, 0x0

    .line 7
    const-string v0, "__RECENTS_ROOT__"

    .line 8
    .line 9
    invoke-static {p1, v0, p0}, LGj/w;->E(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public final getContext()Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/RecentlyPlayedMediaProvider;->context:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public onBufferingStateChanged(Lcom/apple/android/music/playback/controller/MediaPlayerController;Z)V
    .locals 0

    .line 1
    const-string p0, "playerController"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onCurrentItemChanged(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/model/PlayerQueueItem;Lcom/apple/android/music/playback/model/PlayerQueueItem;)V
    .locals 4

    .line 1
    const-string p2, "playerController"

    .line 2
    .line 3
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p2, p0, Lcom/apple/android/music/playback/RecentlyPlayedMediaProvider;->recentlyPlayedItem:Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 7
    .line 8
    const-wide/16 v0, -0x1

    .line 9
    .line 10
    if-eqz p2, :cond_0

    .line 11
    .line 12
    invoke-interface {p2}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getPlaybackQueueId()J

    .line 13
    .line 14
    .line 15
    move-result-wide v2

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move-wide v2, v0

    .line 18
    :goto_0
    if-eqz p3, :cond_1

    .line 19
    .line 20
    invoke-interface {p3}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getPlaybackQueueId()J

    .line 21
    .line 22
    .line 23
    move-result-wide v0

    .line 24
    :cond_1
    invoke-interface {p1}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->getRepeatMode()I

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    if-eqz p1, :cond_2

    .line 29
    .line 30
    const/4 p1, 0x1

    .line 31
    goto :goto_1

    .line 32
    :cond_2
    const/4 p1, 0x0

    .line 33
    :goto_1
    cmp-long p2, v2, v0

    .line 34
    .line 35
    if-nez p2, :cond_3

    .line 36
    .line 37
    if-nez p1, :cond_3

    .line 38
    .line 39
    return-void

    .line 40
    :cond_3
    iput-object p3, p0, Lcom/apple/android/music/playback/RecentlyPlayedMediaProvider;->recentlyPlayedItem:Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 41
    .line 42
    return-void
.end method

.method public onItemEnded(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/model/PlayerQueueItem;J)V
    .locals 0

    .line 1
    const-string p0, "playerController"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "queueItem"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onMetadataUpdated(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/model/PlayerQueueItem;)V
    .locals 4

    .line 1
    const-string v0, "playerController"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "currentItem"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/playback/RecentlyPlayedMediaProvider;->recentlyPlayedItem:Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getPlaybackQueueId()J

    .line 16
    .line 17
    .line 18
    move-result-wide v0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const-wide/16 v0, -0x1

    .line 21
    .line 22
    :goto_0
    invoke-interface {p2}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getPlaybackQueueId()J

    .line 23
    .line 24
    .line 25
    move-result-wide v2

    .line 26
    invoke-interface {p1}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->getRepeatMode()I

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    if-eqz p1, :cond_1

    .line 31
    .line 32
    const/4 p1, 0x1

    .line 33
    goto :goto_1

    .line 34
    :cond_1
    const/4 p1, 0x0

    .line 35
    :goto_1
    cmp-long v0, v0, v2

    .line 36
    .line 37
    if-nez v0, :cond_2

    .line 38
    .line 39
    if-nez p1, :cond_2

    .line 40
    .line 41
    return-void

    .line 42
    :cond_2
    iput-object p2, p0, Lcom/apple/android/music/playback/RecentlyPlayedMediaProvider;->recentlyPlayedItem:Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 43
    .line 44
    return-void
.end method

.method public onPlaybackError(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/model/MediaPlayerException;)V
    .locals 0

    .line 1
    const-string p0, "playerController"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "error"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onPlaybackModeChanged(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/queue/PlaybackModeContainer;)V
    .locals 0

    .line 1
    const-string p0, "playerController"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onPlaybackQueueChanged(Lcom/apple/android/music/playback/controller/MediaPlayerController;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/playback/controller/MediaPlayerController;",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/playback/model/PlayerQueueItem;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string p0, "playerController"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "playbackQueueItems"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onPlaybackQueueItemsAdded(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded;)V
    .locals 0

    .line 1
    const-string p0, "playerController"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "playbackQueueItemsAdded"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onPlaybackRepeatModeChanged(Lcom/apple/android/music/playback/controller/MediaPlayerController;I)V
    .locals 0

    .line 1
    const-string p0, "playerController"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onPlaybackShuffleModeChanged(Lcom/apple/android/music/playback/controller/MediaPlayerController;I)V
    .locals 0

    .line 1
    const-string p0, "playerController"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onPlaybackStateChanged(Lcom/apple/android/music/playback/controller/MediaPlayerController;II)V
    .locals 0

    .line 1
    const-string p0, "playerController"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onPlaybackStateUpdated(Lcom/apple/android/music/playback/controller/MediaPlayerController;)V
    .locals 0

    .line 1
    const-string p0, "playerController"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onPlayerStateRestored(Lcom/apple/android/music/playback/controller/MediaPlayerController;)V
    .locals 0

    .line 1
    const-string p0, "playerController"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public provideMediaForParentId(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/util/List<",
            "Lz3/w;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lcom/apple/android/music/playback/RecentlyPlayedMediaProvider;->recentlyPlayedItem:Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 2
    .line 3
    sget-object p2, Lbi/x;->a:Lbi/x;

    .line 4
    .line 5
    if-eqz p1, :cond_5

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move-object p1, v0

    .line 16
    :goto_0
    if-nez p1, :cond_1

    .line 17
    .line 18
    goto :goto_3

    .line 19
    :cond_1
    iget-object p1, p0, Lcom/apple/android/music/playback/RecentlyPlayedMediaProvider;->recentlyPlayedItem:Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 20
    .line 21
    if-eqz p1, :cond_2

    .line 22
    .line 23
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    goto :goto_1

    .line 28
    :cond_2
    move-object p1, v0

    .line 29
    :goto_1
    if-eqz p1, :cond_3

    .line 30
    .line 31
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPlaybackStoreId()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    goto :goto_2

    .line 36
    :cond_3
    move-object v1, v0

    .line 37
    :goto_2
    if-eqz p1, :cond_4

    .line 38
    .line 39
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getTitle()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    :cond_4
    invoke-direct {p0, v1, v0}, Lcom/apple/android/music/playback/RecentlyPlayedMediaProvider;->createPlayableMediaItem(Ljava/lang/String;Ljava/lang/String;)Lz3/w;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    if-eqz p0, :cond_5

    .line 48
    .line 49
    invoke-static {p0}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    return-object p0

    .line 54
    :cond_5
    :goto_3
    return-object p2
.end method
