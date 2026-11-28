.class Lcom/auraudio/music/tools/AudioOption$22$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG6/e$l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/AudioOption$22;->createAudioInfoList()Ljava/util/List;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/tools/AudioOption$22;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/AudioOption$22;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/AudioOption$22$1;->this$0:Lcom/auraudio/music/tools/AudioOption$22;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public updateUI(Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/AudioOption$22$1;->this$0:Lcom/auraudio/music/tools/AudioOption$22;

    .line 2
    .line 3
    iget v1, v0, Lcom/auraudio/music/tools/AudioOption$22;->count:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    sub-int/2addr v1, v2

    .line 7
    iput v1, v0, Lcom/auraudio/music/tools/AudioOption$22;->count:I

    .line 8
    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-ne v0, v2, :cond_0

    .line 16
    .line 17
    iget-object v0, p0, Lcom/auraudio/music/tools/AudioOption$22$1;->this$0:Lcom/auraudio/music/tools/AudioOption$22;

    .line 18
    .line 19
    iget-object v0, v0, Lcom/auraudio/music/tools/AudioOption$22;->list_audioItem:Ljava/util/List;

    .line 20
    .line 21
    new-instance v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 22
    .line 23
    const/4 v2, 0x0

    .line 24
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 29
    .line 30
    invoke-direct {v1, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;-><init>(Lcom/auraudio/music/smartplayer/meta/AudioItem;)V

    .line 31
    .line 32
    .line 33
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    :cond_0
    return-void
.end method
