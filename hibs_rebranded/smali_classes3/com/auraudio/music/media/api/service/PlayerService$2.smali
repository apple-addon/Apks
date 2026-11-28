.class Lcom/auraudio/music/media/api/service/PlayerService$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/media/api/service/PlayerService;->getQueue(II)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/media/api/service/PlayerService;

.field final synthetic val$countDownLatch:Ljava/util/concurrent/CountDownLatch;

.field final synthetic val$resultList:Ljava/util/List;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/media/api/service/PlayerService;Ljava/util/List;Ljava/util/concurrent/CountDownLatch;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/media/api/service/PlayerService$2;->this$0:Lcom/auraudio/music/media/api/service/PlayerService;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/media/api/service/PlayerService$2;->val$resultList:Ljava/util/List;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/media/api/service/PlayerService$2;->val$countDownLatch:Ljava/util/concurrent/CountDownLatch;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onChangeStart(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;",
            ">(",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "TT;>;)V"
        }
    .end annotation

    return-void
.end method

.method public onChanged(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;",
            ">(",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    :goto_0
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-ge v0, v1, :cond_0

    .line 9
    .line 10
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    check-cast v1, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;

    .line 15
    .line 16
    iget-object v2, p0, Lcom/auraudio/music/media/api/service/PlayerService$2;->val$resultList:Ljava/util/List;

    .line 17
    .line 18
    iget-object v3, p0, Lcom/auraudio/music/media/api/service/PlayerService$2;->this$0:Lcom/auraudio/music/media/api/service/PlayerService;

    .line 19
    .line 20
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;->audioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-static {v3, v1}, Lcom/auraudio/music/media/api/service/PlayerService;->access$200(Lcom/auraudio/music/media/api/service/PlayerService;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-interface {v2, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    add-int/lit8 v0, v0, 0x1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/media/api/service/PlayerService$2;->val$countDownLatch:Ljava/util/concurrent/CountDownLatch;

    .line 35
    .line 36
    invoke-virtual {p1}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 0

    return-void
.end method
