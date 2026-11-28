.class Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult$ChangedListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;->audioList()Lcom/auraudio/music/smartplayer/medialist/MediaList;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult$ChangedListener<",
        "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo$2;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onChangeStart(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo$2;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;->access$000(Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;)Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult$ChangedListener;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo$2;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;

    .line 10
    .line 11
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;->access$000(Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;)Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult$ChangedListener;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult$ChangedListener;->onChangeStart(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public onChanged(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo$2;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->realSize()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    iput v1, v0, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;->mAudioCount:I

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo$2;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;

    .line 10
    .line 11
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;->access$000(Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;)Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult$ChangedListener;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo$2;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;

    .line 18
    .line 19
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;->access$000(Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;)Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult$ChangedListener;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult$ChangedListener;->onChanged(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V

    .line 24
    .line 25
    .line 26
    :cond_0
    return-void
.end method

.method public onChangedError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo$2;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;->access$000(Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;)Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult$ChangedListener;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo$2;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;

    .line 10
    .line 11
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;->access$000(Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;)Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult$ChangedListener;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult$ChangedListener;->onChangedError(Ljava/lang/Throwable;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method
