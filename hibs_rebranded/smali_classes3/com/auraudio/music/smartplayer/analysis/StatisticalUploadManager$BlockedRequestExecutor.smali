.class Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$BlockedRequestExecutor;
.super Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$RequestExecutor;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "BlockedRequestExecutor"
.end annotation


# instance fields
.field mListener:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$ResponseListener;

.field final synthetic this$0:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;Lcom/auraudio/music/smartplayer/analysis/IStatisticalRecord;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$BlockedRequestExecutor;->this$0:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    invoke-direct {p0, p1, p2, v0}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$RequestExecutor;-><init>(Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;Lcom/auraudio/music/smartplayer/analysis/IStatisticalRecord;Z)V

    .line 5
    .line 6
    .line 7
    new-instance p2, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$BlockedRequestExecutor$1;

    .line 8
    .line 9
    invoke-direct {p2, p0, p1}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$BlockedRequestExecutor$1;-><init>(Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$BlockedRequestExecutor;Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;)V

    .line 10
    .line 11
    .line 12
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$BlockedRequestExecutor;->mListener:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$ResponseListener;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public getListener()Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$ResponseListener;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$BlockedRequestExecutor;->mListener:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$ResponseListener;

    .line 2
    .line 3
    return-object v0
.end method
