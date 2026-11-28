.class Lcom/auraudio/music/smartplayer/medialist/MediaListTool$5;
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
        "Ljava/lang/Throwable;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic val$cachedMap:Landroid/util/SparseArray;

.field final synthetic val$callback:Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioMapCallBack;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioMapCallBack;Landroid/util/SparseArray;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/medialist/MediaListTool$5;->val$callback:Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioMapCallBack;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/medialist/MediaListTool$5;->val$cachedMap:Landroid/util/SparseArray;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public bridge synthetic accept(Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaListTool$5;->accept(Ljava/lang/Throwable;)V

    return-void
.end method

.method public accept(Ljava/lang/Throwable;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 2
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 3
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/medialist/MediaListTool$5;->val$callback:Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioMapCallBack;

    iget-object v0, p0, Lcom/auraudio/music/smartplayer/medialist/MediaListTool$5;->val$cachedMap:Landroid/util/SparseArray;

    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioMapCallBack;->callback(Landroid/util/SparseArray;)V

    return-void
.end method
