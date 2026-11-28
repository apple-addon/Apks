.class Lcom/auraudio/music/smartplayer/medialist/MediaListTool$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/medialist/MediaListTool;->getAudioListFromSlidingWindow(Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;Ljava/util/List;Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioListCallBack;)V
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
.field final synthetic val$callback:Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioListCallBack;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioListCallBack;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/medialist/MediaListTool$2;->val$callback:Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioListCallBack;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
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

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaListTool$2;->accept(Ljava/lang/Throwable;)V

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
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/medialist/MediaListTool$2;->val$callback:Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioListCallBack;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioListCallBack;->callback(Ljava/util/List;)V

    return-void
.end method
