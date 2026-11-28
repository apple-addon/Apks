.class Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner$FileBatchTask;
.super Ljava/util/concurrent/RecursiveTask;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "FileBatchTask"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/util/concurrent/RecursiveTask<",
        "Ljava/lang/Integer;",
        ">;"
    }
.end annotation


# instance fields
.field files:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner$FileBatchTask;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/util/concurrent/RecursiveTask;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner$FileBatchTask;->files:Ljava/util/List;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public compute()Ljava/lang/Integer;
    .locals 5

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner$FileBatchTask;->files:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    .line 3
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner$FileBatchTask;->files:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/io/File;

    .line 4
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner$FileBatchTask;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;

    invoke-static {v3}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->access$000(Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;)Z

    move-result v3

    if-eqz v3, :cond_1

    const/4 v0, 0x0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0

    .line 5
    :cond_1
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner$FileBatchTask;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;

    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService;->getProvider()Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;

    move-result-object v4

    invoke-static {v3, v2, v4}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;->access$100(Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner;Ljava/io/File;Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;)Z

    move-result v2

    if-nez v2, :cond_0

    add-int/lit8 v0, v0, -0x1

    goto :goto_0

    .line 6
    :cond_2
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic compute()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/plugin/localesource/ParallelMediaInfoScanner$FileBatchTask;->compute()Ljava/lang/Integer;

    move-result-object v0

    return-object v0
.end method
