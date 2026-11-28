.class Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$BlockedRequestExecutor$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$ResponseListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$BlockedRequestExecutor;-><init>(Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;Lcom/auraudio/music/smartplayer/analysis/IStatisticalRecord;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$BlockedRequestExecutor;

.field final synthetic val$this$0:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$BlockedRequestExecutor;Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$BlockedRequestExecutor$1;->this$1:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$BlockedRequestExecutor;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$BlockedRequestExecutor$1;->val$this$0:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;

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
    invoke-static {}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;->access$200()Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    new-instance p3, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    const-string v0, "BlockedRequestExecutor err : status="

    .line 11
    .line 12
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p3

    .line 22
    invoke-virtual {p2, p3}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$BlockedRequestExecutor$1;->this$1:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$BlockedRequestExecutor;

    .line 26
    .line 27
    iget-object p2, p2, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$BlockedRequestExecutor;->this$0:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;

    .line 28
    .line 29
    invoke-static {p2}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;->access$400(Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;)Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;->getSynchronizeHandler()Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeHandler;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    if-nez p2, :cond_0

    .line 38
    .line 39
    return-void

    .line 40
    :cond_0
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$BlockedRequestExecutor$1;->this$1:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$BlockedRequestExecutor;

    .line 41
    .line 42
    iget-object p2, p2, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$BlockedRequestExecutor;->this$0:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;

    .line 43
    .line 44
    invoke-static {p2}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;->access$400(Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;)Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;->getSynchronizeHandler()Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeHandler;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    iget p3, p2, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeHandler;->concurrentFinishedCount:I

    .line 53
    .line 54
    add-int/lit8 p3, p3, 0x1

    .line 55
    .line 56
    iput p3, p2, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeHandler;->concurrentFinishedCount:I

    .line 57
    .line 58
    packed-switch p1, :pswitch_data_0

    .line 59
    .line 60
    .line 61
    invoke-static {}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;->access$200()Lorg/apache/log4j/Logger;

    .line 62
    .line 63
    .line 64
    move-result-object p2

    .line 65
    new-instance p3, Ljava/lang/StringBuilder;

    .line 66
    .line 67
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 68
    .line 69
    .line 70
    const-string v0, "unknow err status : "

    .line 71
    .line 72
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    invoke-virtual {p2, p1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    goto :goto_0

    .line 86
    :pswitch_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$BlockedRequestExecutor$1;->this$1:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$BlockedRequestExecutor;

    .line 87
    .line 88
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$BlockedRequestExecutor;->this$0:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;

    .line 89
    .line 90
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;->access$400(Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;)Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;->getSynchronizeHandler()Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeHandler;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    iget p2, p1, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeHandler;->backToDbCount:I

    .line 99
    .line 100
    add-int/lit8 p2, p2, 0x1

    .line 101
    .line 102
    iput p2, p1, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeHandler;->backToDbCount:I

    .line 103
    .line 104
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$BlockedRequestExecutor$1;->this$1:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$BlockedRequestExecutor;

    .line 105
    .line 106
    iget-object p2, p1, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$BlockedRequestExecutor;->this$0:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;

    .line 107
    .line 108
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$RequestExecutor;->record:Lcom/auraudio/music/smartplayer/analysis/IStatisticalRecord;

    .line 109
    .line 110
    invoke-static {p2, p1}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;->access$500(Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;Lcom/auraudio/music/smartplayer/analysis/IStatisticalRecord;)V

    .line 111
    .line 112
    .line 113
    goto :goto_0

    .line 114
    :pswitch_1
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$BlockedRequestExecutor$1;->this$1:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$BlockedRequestExecutor;

    .line 115
    .line 116
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$BlockedRequestExecutor;->this$0:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;

    .line 117
    .line 118
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;->access$400(Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;)Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;->getSynchronizeHandler()Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeHandler;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    iget p2, p1, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeHandler;->deleteCount:I

    .line 127
    .line 128
    add-int/lit8 p2, p2, 0x1

    .line 129
    .line 130
    iput p2, p1, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeHandler;->deleteCount:I

    .line 131
    .line 132
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$BlockedRequestExecutor$1;->this$1:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$BlockedRequestExecutor;

    .line 133
    .line 134
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$RequestExecutor;->record:Lcom/auraudio/music/smartplayer/analysis/IStatisticalRecord;

    .line 135
    .line 136
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/analysis/IStatisticalRecord;->getId()Ljava/lang/Long;

    .line 137
    .line 138
    .line 139
    move-result-object p1

    .line 140
    if-eqz p1, :cond_1

    .line 141
    .line 142
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$BlockedRequestExecutor$1;->this$1:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$BlockedRequestExecutor;

    .line 143
    .line 144
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$BlockedRequestExecutor;->this$0:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;

    .line 145
    .line 146
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;->access$400(Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;)Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;

    .line 147
    .line 148
    .line 149
    move-result-object p1

    .line 150
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;->getSynchronizeHandler()Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeHandler;

    .line 151
    .line 152
    .line 153
    move-result-object p1

    .line 154
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeHandler;->needToBeDelete:Ljava/util/List;

    .line 155
    .line 156
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$BlockedRequestExecutor$1;->this$1:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$BlockedRequestExecutor;

    .line 157
    .line 158
    iget-object p2, p2, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$RequestExecutor;->record:Lcom/auraudio/music/smartplayer/analysis/IStatisticalRecord;

    .line 159
    .line 160
    invoke-interface {p1, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 161
    .line 162
    .line 163
    :cond_1
    :goto_0
    :pswitch_2
    return-void

    .line 164
    nop

    .line 165
    :pswitch_data_0
    .packed-switch -0x3ec
        :pswitch_1
        :pswitch_2
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public onSuccess()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;->access$200()Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    const-string v2, "BlockedRequestExecutor : audio="

    .line 11
    .line 12
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$BlockedRequestExecutor$1;->this$1:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$BlockedRequestExecutor;

    .line 16
    .line 17
    iget-object v2, v2, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$RequestExecutor;->record:Lcom/auraudio/music/smartplayer/analysis/IStatisticalRecord;

    .line 18
    .line 19
    invoke-interface {v2}, Lcom/auraudio/music/smartplayer/analysis/IStatisticalRecord;->getId()Ljava/lang/Long;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const-string v2, " success."

    .line 27
    .line 28
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$BlockedRequestExecutor$1;->this$1:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$BlockedRequestExecutor;

    .line 39
    .line 40
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$BlockedRequestExecutor;->this$0:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;

    .line 41
    .line 42
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;->access$400(Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;)Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;->getSynchronizeHandler()Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeHandler;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    if-nez v0, :cond_0

    .line 51
    .line 52
    return-void

    .line 53
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$BlockedRequestExecutor$1;->this$1:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$BlockedRequestExecutor;

    .line 54
    .line 55
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$BlockedRequestExecutor;->this$0:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;

    .line 56
    .line 57
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;->access$400(Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;)Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;->getSynchronizeHandler()Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeHandler;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    iget v1, v0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeHandler;->concurrentFinishedCount:I

    .line 66
    .line 67
    add-int/lit8 v1, v1, 0x1

    .line 68
    .line 69
    iput v1, v0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeHandler;->concurrentFinishedCount:I

    .line 70
    .line 71
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$BlockedRequestExecutor$1;->this$1:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$BlockedRequestExecutor;

    .line 72
    .line 73
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$RequestExecutor;->record:Lcom/auraudio/music/smartplayer/analysis/IStatisticalRecord;

    .line 74
    .line 75
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/analysis/IStatisticalRecord;->delete()V

    .line 76
    .line 77
    .line 78
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$BlockedRequestExecutor$1;->this$1:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$BlockedRequestExecutor;

    .line 79
    .line 80
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$BlockedRequestExecutor;->this$0:Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;

    .line 81
    .line 82
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;->access$400(Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager;)Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeThread;->getSynchronizeHandler()Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeHandler;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    iget v1, v0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeHandler;->successCount:I

    .line 91
    .line 92
    add-int/lit8 v1, v1, 0x1

    .line 93
    .line 94
    iput v1, v0, Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$SynchronizeHandler;->successCount:I

    .line 95
    .line 96
    return-void
.end method
