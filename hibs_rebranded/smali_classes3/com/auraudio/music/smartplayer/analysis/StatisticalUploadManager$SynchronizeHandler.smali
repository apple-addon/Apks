.class Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeHandler;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "SynchronizeHandler"
.end annotation


# instance fields
.field backToDbCount:I

.field beginTime:Ljava/util/Date;

.field concurrentCount:I

.field concurrentFinishedCount:I

.field currentPos:I

.field deleteCount:I

.field needToBeDelete:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/analysis/IStatisticalRecord;",
            ">;"
        }
    .end annotation
.end field

.field size:I

.field successCount:I

.field final synthetic this$0:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;ILjava/util/Date;I)V
    .locals 1

    .line 12
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeHandler;->this$0:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;

    .line 13
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 p1, 0x0

    .line 14
    iput p1, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeHandler;->currentPos:I

    const/16 v0, 0xa

    .line 15
    iput v0, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeHandler;->concurrentCount:I

    .line 16
    iput p1, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeHandler;->successCount:I

    .line 17
    iput p1, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeHandler;->backToDbCount:I

    .line 18
    iput p1, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeHandler;->deleteCount:I

    .line 19
    iput p1, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeHandler;->concurrentFinishedCount:I

    .line 20
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeHandler;->needToBeDelete:Ljava/util/List;

    .line 21
    iput p2, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeHandler;->concurrentCount:I

    .line 22
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeHandler;->beginTime:Ljava/util/Date;

    .line 23
    iput p4, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeHandler;->size:I

    return-void
.end method

.method public constructor <init>(Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;Ljava/util/Date;I)V
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeHandler;->this$0:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 p1, 0x0

    .line 3
    iput p1, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeHandler;->currentPos:I

    const/16 v0, 0xa

    .line 4
    iput v0, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeHandler;->concurrentCount:I

    .line 5
    iput p1, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeHandler;->successCount:I

    .line 6
    iput p1, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeHandler;->backToDbCount:I

    .line 7
    iput p1, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeHandler;->deleteCount:I

    .line 8
    iput p1, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeHandler;->concurrentFinishedCount:I

    .line 9
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeHandler;->needToBeDelete:Ljava/util/List;

    .line 10
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeHandler;->beginTime:Ljava/util/Date;

    .line 11
    iput p3, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeHandler;->size:I

    return-void
.end method
