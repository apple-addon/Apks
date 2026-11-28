.class Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$26;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->loadAudioItem(II)V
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
        "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
        ">;>;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;

.field final synthetic val$page:I


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$26;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;

    .line 2
    .line 3
    iput p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$26;->val$page:I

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

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$26;->accept(Ljava/util/List;)V

    return-void
.end method

.method public accept(Ljava/util/List;)V
    .locals 3
    .param p1    # Ljava/util/List;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$26;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->getCurrentMinPage()I

    move-result v0

    iget v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$26;->val$page:I

    const/4 v2, 0x0

    if-le v0, v1, :cond_0

    .line 3
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$26;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;

    iget-object v0, v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mAudioItems:Ljava/util/List;

    invoke-interface {v0, v2, p1}, Ljava/util/List;->addAll(ILjava/util/Collection;)Z

    goto :goto_0

    .line 4
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$26;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;

    iget-object v0, v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mAudioItems:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 5
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    move-result p1

    if-nez p1, :cond_1

    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$26;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->access$1800(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;)Ljava/util/Set;

    move-result-object p1

    iget v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$26;->val$page:I

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 6
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$26;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->access$500(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;)V

    .line 7
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$26;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;

    invoke-static {p1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->access$1902(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;Z)Z

    return-void
.end method
