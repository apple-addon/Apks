.class Lcom/auraudio/music/smartplayer/medialist/MediaListTool$7;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/medialist/MediaListTool;->getAudioListInAudioCollectionsFakeAsyc(Ljava/lang/String;Lcom/auraudio/music/smartplayer/event/ComeFrom;Ljava/util/List;Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioListCallBack;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lra/g<",
        "Ljava/util/List<",
        "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
        ">;>;"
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
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/medialist/MediaListTool$7;->val$callback:Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioListCallBack;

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
    .param p1    # Ljava/lang/Object;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    check-cast p1, Ljava/util/List;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaListTool$7;->accept(Ljava/util/List;)V

    return-void
.end method

.method public accept(Ljava/util/List;)V
    .locals 1
    .param p1    # Ljava/util/List;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/medialist/MediaListTool$7;->val$callback:Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioListCallBack;

    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioListCallBack;->callback(Ljava/util/List;)V

    return-void
.end method
