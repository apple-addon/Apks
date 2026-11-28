.class Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189QueryResult$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189QueryResult;->loadFileAsync()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lra/g<",
        "Ljava/util/Map<",
        "Ljava/lang/String;",
        "Ljava/util/List<",
        "Lcom/auraudio/cloudpan189/entity/action/ActionInfo$CommonFileInfo;",
        ">;>;>;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189QueryResult;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189QueryResult;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189QueryResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189QueryResult;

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
    check-cast p1, Ljava/util/Map;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189QueryResult$1;->accept(Ljava/util/Map;)V

    return-void
.end method

.method public accept(Ljava/util/Map;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/auraudio/cloudpan189/entity/action/ActionInfo$CommonFileInfo;",
            ">;>;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    if-eqz p1, :cond_0

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189QueryResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189QueryResult;

    const-string v1, "dir_list"

    invoke-interface {p1, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/List;

    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189QueryResult;->access$002(Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189QueryResult;Ljava/util/List;)Ljava/util/List;

    .line 3
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189QueryResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189QueryResult;

    const-string v1, "file_list"

    invoke-interface {p1, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/List;

    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189QueryResult;->access$102(Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189QueryResult;Ljava/util/List;)Ljava/util/List;

    .line 4
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189QueryResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189QueryResult;

    const-string v1, "everything"

    invoke-interface {p1, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/List;

    invoke-static {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189QueryResult;->access$202(Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189QueryResult;Ljava/util/List;)Ljava/util/List;

    .line 5
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189QueryResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189QueryResult;

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189QueryResult;->access$300(Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189QueryResult;)Landroid/util/SparseArray;

    move-result-object p1

    invoke-virtual {p1}, Landroid/util/SparseArray;->clear()V

    .line 6
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189QueryResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189QueryResult;

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189QueryResult;->access$400(Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189QueryResult;)V

    return-void
.end method
