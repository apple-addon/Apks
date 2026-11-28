.class Lcom/auraudio/music/smartplayer/analysis/CIAS_Policy$IncreaseAudioCountListener;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG2/o$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/analysis/CIAS_Policy;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "IncreaseAudioCountListener"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LG2/o$b<",
        "Lorg/json/JSONObject;",
        ">;"
    }
.end annotation


# instance fields
.field cias:Lcom/auraudio/music/smartplayer/analysis/IStatisticalRecord;

.field email:Ljava/lang/String;

.field mListener:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$ResponseListener;

.field notifyObj:Ljava/lang/Object;

.field final synthetic this$0:Lcom/auraudio/music/smartplayer/analysis/CIAS_Policy;

.field token:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/analysis/CIAS_Policy;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/analysis/IStatisticalRecord;Ljava/lang/Object;Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$ResponseListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/analysis/CIAS_Policy$IncreaseAudioCountListener;->this$0:Lcom/auraudio/music/smartplayer/analysis/CIAS_Policy;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/analysis/CIAS_Policy$IncreaseAudioCountListener;->email:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/analysis/CIAS_Policy$IncreaseAudioCountListener;->token:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/auraudio/music/smartplayer/analysis/CIAS_Policy$IncreaseAudioCountListener;->cias:Lcom/auraudio/music/smartplayer/analysis/IStatisticalRecord;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/auraudio/music/smartplayer/analysis/CIAS_Policy$IncreaseAudioCountListener;->notifyObj:Ljava/lang/Object;

    .line 13
    .line 14
    iput-object p6, p0, Lcom/auraudio/music/smartplayer/analysis/CIAS_Policy$IncreaseAudioCountListener;->mListener:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$ResponseListener;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public bridge synthetic onResponse(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lorg/json/JSONObject;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/analysis/CIAS_Policy$IncreaseAudioCountListener;->onResponse(Lorg/json/JSONObject;)V

    return-void
.end method

.method public onResponse(Lorg/json/JSONObject;)V
    .locals 4

    .line 2
    sget-object v0, Lcom/auraudio/music/smartplayer/analysis/CIAS_Policy;->logger:Lorg/apache/log4j/Logger;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "increaseAudioCountDirectly: audio="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, p0, Lcom/auraudio/music/smartplayer/analysis/CIAS_Policy$IncreaseAudioCountListener;->cias:Lcom/auraudio/music/smartplayer/analysis/IStatisticalRecord;

    invoke-interface {v2}, Lcom/auraudio/music/smartplayer/analysis/IStatisticalRecord;->getId()Ljava/lang/Long;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, ", "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 3
    :try_start_0
    const-string v0, "resultCode"

    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    move-result v0

    const/16 v1, -0xb

    if-ne v0, v1, :cond_0

    .line 4
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/analysis/CIAS_Policy$IncreaseAudioCountListener;->this$0:Lcom/auraudio/music/smartplayer/analysis/CIAS_Policy;

    iget-object v0, p0, Lcom/auraudio/music/smartplayer/analysis/CIAS_Policy$IncreaseAudioCountListener;->token:Ljava/lang/String;

    iget-object v1, p0, Lcom/auraudio/music/smartplayer/analysis/CIAS_Policy$IncreaseAudioCountListener;->cias:Lcom/auraudio/music/smartplayer/analysis/IStatisticalRecord;

    iget-object v2, p0, Lcom/auraudio/music/smartplayer/analysis/CIAS_Policy$IncreaseAudioCountListener;->notifyObj:Ljava/lang/Object;

    iget-object v3, p0, Lcom/auraudio/music/smartplayer/analysis/CIAS_Policy$IncreaseAudioCountListener;->mListener:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$ResponseListener;

    invoke-virtual {p1, v0, v1, v2, v3}, Lcom/auraudio/music/smartplayer/analysis/CIAS_Policy;->addAudio(Ljava/lang/String;Lcom/auraudio/music/smartplayer/analysis/IStatisticalRecord;Ljava/lang/Object;Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$ResponseListener;)V

    goto :goto_2

    :catch_0
    move-exception p1

    goto :goto_0

    :cond_0
    if-nez v0, :cond_1

    .line 5
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/analysis/CIAS_Policy$IncreaseAudioCountListener;->mListener:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$ResponseListener;

    if-eqz p1, :cond_2

    .line 6
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$ResponseListener;->onSuccess()V

    goto :goto_1

    .line 7
    :cond_1
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/analysis/CIAS_Policy$IncreaseAudioCountListener;->mListener:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$ResponseListener;

    if-eqz v1, :cond_2

    .line 8
    const-string v2, "result"

    invoke-virtual {p1, v2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const/16 v2, -0x3ec

    invoke-interface {v1, v2, v0, p1}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$ResponseListener;->onError(IILjava/lang/String;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    .line 9
    :goto_0
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 10
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/analysis/CIAS_Policy$IncreaseAudioCountListener;->mListener:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$ResponseListener;

    if-eqz p1, :cond_2

    const/4 v0, -0x1

    const/4 v1, 0x0

    const/16 v2, -0x3eb

    .line 11
    invoke-interface {p1, v2, v0, v1}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$ResponseListener;->onError(IILjava/lang/String;)V

    .line 12
    :cond_2
    :goto_1
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/analysis/CIAS_Policy$IncreaseAudioCountListener;->notifyObj:Ljava/lang/Object;

    if-eqz p1, :cond_3

    .line 13
    monitor-enter p1

    .line 14
    :try_start_1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/analysis/CIAS_Policy$IncreaseAudioCountListener;->notifyObj:Ljava/lang/Object;

    invoke-virtual {v0}, Ljava/lang/Object;->notify()V

    .line 15
    monitor-exit p1

    goto :goto_2

    :catchall_0
    move-exception v0

    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0

    :cond_3
    :goto_2
    return-void
.end method
