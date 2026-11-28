.class abstract Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$RequestExecutor;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x401
    name = "RequestExecutor"
.end annotation


# instance fields
.field protected mShouldBlock:Z

.field protected record:Lcom/auraudio/music/smartplayer/analysis/IStatisticalRecord;

.field final synthetic this$0:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;Lcom/auraudio/music/smartplayer/analysis/IStatisticalRecord;Z)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$RequestExecutor;->this$0:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$RequestExecutor;->record:Lcom/auraudio/music/smartplayer/analysis/IStatisticalRecord;

    .line 7
    .line 8
    iput-boolean p3, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$RequestExecutor;->mShouldBlock:Z

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public abstract getListener()Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$ResponseListener;
.end method

.method public run()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$RequestExecutor;->this$0:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$RequestExecutor;->record:Lcom/auraudio/music/smartplayer/analysis/IStatisticalRecord;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$RequestExecutor;->getListener()Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$ResponseListener;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    iget-boolean v3, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$RequestExecutor;->mShouldBlock:Z

    .line 10
    .line 11
    invoke-static {v0, v1, v2, v3}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;->access$700(Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;Lcom/auraudio/music/smartplayer/analysis/IStatisticalRecord;Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$ResponseListener;Z)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
