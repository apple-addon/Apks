.class public final synthetic Lcom/apple/android/music/playback/queue/h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider;

.field public final synthetic b:Lcom/apple/android/music/playback/model/RadioMediaItem;

.field public final synthetic c:Lcom/apple/android/music/playback/model/StoreMediaItem;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider;Lcom/apple/android/music/playback/model/RadioMediaItem;Lcom/apple/android/music/playback/model/StoreMediaItem;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/h;->a:Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/playback/queue/h;->b:Lcom/apple/android/music/playback/model/RadioMediaItem;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/playback/queue/h;->c:Lcom/apple/android/music/playback/model/StoreMediaItem;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, Lkotlin/Unit;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/h;->a:Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/h;->b:Lcom/apple/android/music/playback/model/RadioMediaItem;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/h;->c:Lcom/apple/android/music/playback/model/StoreMediaItem;

    .line 8
    .line 9
    invoke-static {v0, v1, p0, p1}, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider;->b(Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider;Lcom/apple/android/music/playback/model/RadioMediaItem;Lcom/apple/android/music/playback/model/StoreMediaItem;Lkotlin/Unit;)Lkotlin/Unit;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method
