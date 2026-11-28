.class Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$UnblockRequestExecutor$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$ResponseListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$UnblockRequestExecutor;-><init>(Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;Lcom/auraudio/music/smartplayer/analysis/IStatisticalRecord;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$UnblockRequestExecutor;

.field final synthetic val$this$0:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$UnblockRequestExecutor;Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$UnblockRequestExecutor$1;->this$1:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$UnblockRequestExecutor;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$UnblockRequestExecutor$1;->val$this$0:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onError(IILjava/lang/String;)V
    .locals 1

    .line 1
    packed-switch p1, :pswitch_data_0

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;->access$200()Lorg/apache/log4j/Logger;

    .line 5
    .line 6
    .line 7
    move-result-object p2

    .line 8
    new-instance p3, Ljava/lang/StringBuilder;

    .line 9
    .line 10
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 11
    .line 12
    .line 13
    const-string v0, "unknow err status : "

    .line 14
    .line 15
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {p2, p1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :pswitch_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$UnblockRequestExecutor$1;->this$1:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$UnblockRequestExecutor;

    .line 30
    .line 31
    iget-object p2, p1, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$UnblockRequestExecutor;->this$0:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;

    .line 32
    .line 33
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$RequestExecutor;->record:Lcom/auraudio/music/smartplayer/analysis/IStatisticalRecord;

    .line 34
    .line 35
    invoke-static {p2, p1}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;->access$500(Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;Lcom/auraudio/music/smartplayer/analysis/IStatisticalRecord;)V

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :pswitch_1
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$UnblockRequestExecutor$1;->this$1:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$UnblockRequestExecutor;

    .line 40
    .line 41
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$RequestExecutor;->record:Lcom/auraudio/music/smartplayer/analysis/IStatisticalRecord;

    .line 42
    .line 43
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/analysis/IStatisticalRecord;->getId()Ljava/lang/Long;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    if-eqz p1, :cond_0

    .line 48
    .line 49
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$UnblockRequestExecutor$1;->this$1:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$UnblockRequestExecutor;

    .line 50
    .line 51
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$RequestExecutor;->record:Lcom/auraudio/music/smartplayer/analysis/IStatisticalRecord;

    .line 52
    .line 53
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/analysis/IStatisticalRecord;->delete()V

    .line 54
    .line 55
    .line 56
    :cond_0
    :goto_0
    return-void

    .line 57
    :pswitch_data_0
    .packed-switch -0x3ec
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public onSuccess()V
    .locals 0

    return-void
.end method
