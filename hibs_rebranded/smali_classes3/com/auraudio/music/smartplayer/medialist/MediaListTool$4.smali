.class Lcom/auraudio/music/smartplayer/medialist/MediaListTool$4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/medialist/MediaListTool;->getAudioMapFromSlidingWindow(Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;Ljava/util/List;Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioMapCallBack;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lra/g<",
        "Landroid/util/SparseArray<",
        "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
        ">;>;"
    }
.end annotation


# instance fields
.field final synthetic val$cachedMap:Landroid/util/SparseArray;

.field final synthetic val$callback:Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioMapCallBack;


# direct methods
.method public constructor <init>(Landroid/util/SparseArray;Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioMapCallBack;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/medialist/MediaListTool$4;->val$cachedMap:Landroid/util/SparseArray;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/medialist/MediaListTool$4;->val$callback:Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioMapCallBack;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public accept(Landroid/util/SparseArray;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/util/SparseArray<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    const/4 v0, 0x0

    .line 2
    :goto_0
    invoke-virtual {p1}, Landroid/util/SparseArray;->size()I

    move-result v1

    if-ge v0, v1, :cond_0

    .line 3
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/medialist/MediaListTool$4;->val$cachedMap:Landroid/util/SparseArray;

    invoke-virtual {p1, v0}, Landroid/util/SparseArray;->keyAt(I)I

    move-result v2

    invoke-virtual {p1, v0}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    invoke-virtual {v1, v2, v3}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    .line 4
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/medialist/MediaListTool$4;->val$callback:Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioMapCallBack;

    iget-object v0, p0, Lcom/auraudio/music/smartplayer/medialist/MediaListTool$4;->val$cachedMap:Landroid/util/SparseArray;

    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioMapCallBack;->callback(Landroid/util/SparseArray;)V

    return-void
.end method

.method public bridge synthetic accept(Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    check-cast p1, Landroid/util/SparseArray;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaListTool$4;->accept(Landroid/util/SparseArray;)V

    return-void
.end method
