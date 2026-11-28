.class Lcom/auraudio/music/smartplayer/analysis/CIAS_Policy$AddAudioErrtListener;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG2/o$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/analysis/CIAS_Policy;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "AddAudioErrtListener"
.end annotation


# instance fields
.field cias:Lcom/auraudio/music/smartplayer/analysis/IStatisticalRecord;

.field mListener:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$ResponseListener;

.field notifyObj:Ljava/lang/Object;

.field final synthetic this$0:Lcom/auraudio/music/smartplayer/analysis/CIAS_Policy;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/analysis/CIAS_Policy;Lcom/auraudio/music/smartplayer/analysis/IStatisticalRecord;Ljava/lang/Object;Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$ResponseListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/analysis/CIAS_Policy$AddAudioErrtListener;->this$0:Lcom/auraudio/music/smartplayer/analysis/CIAS_Policy;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/analysis/CIAS_Policy$AddAudioErrtListener;->cias:Lcom/auraudio/music/smartplayer/analysis/IStatisticalRecord;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/analysis/CIAS_Policy$AddAudioErrtListener;->notifyObj:Ljava/lang/Object;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/auraudio/music/smartplayer/analysis/CIAS_Policy$AddAudioErrtListener;->mListener:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$ResponseListener;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public onErrorResponse(LG2/t;)V
    .locals 3

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/analysis/CIAS_Policy;->logger:Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v2, "AddAudioErrtListener err : "

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/analysis/CIAS_Policy$AddAudioErrtListener;->mListener:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$ResponseListener;

    .line 28
    .line 29
    if-eqz v0, :cond_0

    .line 30
    .line 31
    const/4 v1, -0x1

    .line 32
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    const/16 v2, -0x3ea

    .line 37
    .line 38
    invoke-interface {v0, v2, v1, p1}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$ResponseListener;->onError(IILjava/lang/String;)V

    .line 39
    .line 40
    .line 41
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/analysis/CIAS_Policy$AddAudioErrtListener;->notifyObj:Ljava/lang/Object;

    .line 42
    .line 43
    if-eqz p1, :cond_1

    .line 44
    .line 45
    monitor-enter p1

    .line 46
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/analysis/CIAS_Policy$AddAudioErrtListener;->notifyObj:Ljava/lang/Object;

    .line 47
    .line 48
    invoke-virtual {v0}, Ljava/lang/Object;->notify()V

    .line 49
    .line 50
    .line 51
    monitor-exit p1

    .line 52
    goto :goto_0

    .line 53
    :catchall_0
    move-exception v0

    .line 54
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 55
    throw v0

    .line 56
    :cond_1
    :goto_0
    return-void
.end method
