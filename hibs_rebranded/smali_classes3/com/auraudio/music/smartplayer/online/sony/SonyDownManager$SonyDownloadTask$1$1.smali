.class Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1$1;
.super Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1;->onSuccess(Ljava/lang/Object;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1$1;->this$1:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onCompleted()V
    .locals 4

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;->onCompleted()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1$1;->this$1:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1;

    .line 5
    .line 6
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;

    .line 7
    .line 8
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;->access$800(Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;)Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1$1;->this$1:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1;

    .line 15
    .line 16
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;

    .line 17
    .line 18
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;->access$800(Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;)Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;->onCompleted()V

    .line 23
    .line 24
    .line 25
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->getInstance()Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->getOnDownloadCompletedListener()Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$OnDownloadCompletedListener;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    if-eqz v0, :cond_1

    .line 34
    .line 35
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->getInstance()Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->getOnDownloadCompletedListener()Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$OnDownloadCompletedListener;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1$1;->this$1:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1;

    .line 44
    .line 45
    iget-object v1, v1, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;

    .line 46
    .line 47
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;->access$700(Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;)Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;->getDownInfo()Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$OnDownloadCompletedListener;->onCompleted(Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;)V

    .line 56
    .line 57
    .line 58
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1$1;->this$1:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1;

    .line 59
    .line 60
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;

    .line 61
    .line 62
    const/4 v1, 0x1

    .line 63
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;->access$902(Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;Z)Z

    .line 64
    .line 65
    .line 66
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->getInstance()Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1$1;->this$1:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1;

    .line 71
    .line 72
    iget-object v1, v1, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;

    .line 73
    .line 74
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;->access$600(Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1$1;->this$1:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1;

    .line 79
    .line 80
    iget-object v2, v2, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;

    .line 81
    .line 82
    invoke-static {v2}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;->access$700(Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;)Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;->getDownInfo()Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;

    .line 87
    .line 88
    .line 89
    move-result-object v2

    .line 90
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1$1;->this$1:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1;

    .line 91
    .line 92
    iget-object v3, v3, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1;->val$key:Ljava/lang/String;

    .line 93
    .line 94
    invoke-virtual {v0, v1, v2, v3}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->addCompleteDownload(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->getInstance()Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->queueDownTask()V

    .line 102
    .line 103
    .line 104
    return-void
.end method

.method public onErroe(Ljava/lang/String;I)V
    .locals 1

    .line 1
    invoke-super {p0, p1, p2}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;->onErroe(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1$1;->this$1:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1;

    .line 5
    .line 6
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;

    .line 7
    .line 8
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;->access$800(Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;)Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1$1;->this$1:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1;

    .line 15
    .line 16
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;

    .line 17
    .line 18
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;->access$800(Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;)Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0, p1, p2}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;->onErroe(Ljava/lang/String;I)V

    .line 23
    .line 24
    .line 25
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1$1;->this$1:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1;

    .line 26
    .line 27
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;

    .line 28
    .line 29
    const/4 p2, 0x1

    .line 30
    invoke-static {p1, p2}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;->access$1002(Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;Z)Z

    .line 31
    .line 32
    .line 33
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->getInstance()Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->queueDownTask()V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public onLoading(JJ)V
    .locals 3

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;->onLoading(JJ)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1$1;->this$1:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1;

    .line 5
    .line 6
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;

    .line 7
    .line 8
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;->access$800(Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;)Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1$1;->this$1:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1;

    .line 15
    .line 16
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;

    .line 17
    .line 18
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;->access$800(Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;)Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    const-wide/16 v1, 0x32

    .line 23
    .line 24
    mul-long p1, p1, v1

    .line 25
    .line 26
    const-wide/16 v1, 0x64

    .line 27
    .line 28
    div-long/2addr p1, v1

    .line 29
    invoke-virtual {v0, p1, p2, p3, p4}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;->onLoading(JJ)V

    .line 30
    .line 31
    .line 32
    :cond_0
    return-void
.end method

.method public onPause()V
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;->onPause()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1$1;->this$1:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1;

    .line 5
    .line 6
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;

    .line 7
    .line 8
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;->access$800(Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;)Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1$1;->this$1:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1;

    .line 15
    .line 16
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;

    .line 17
    .line 18
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;->access$800(Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;)Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;->onPause()V

    .line 23
    .line 24
    .line 25
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1$1;->this$1:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1;

    .line 26
    .line 27
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;

    .line 28
    .line 29
    const/4 v1, 0x1

    .line 30
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;->access$1002(Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;Z)Z

    .line 31
    .line 32
    .line 33
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->getInstance()Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->queueDownTask()V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public onStart()V
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;->onStart()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1$1;->this$1:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1;

    .line 5
    .line 6
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;

    .line 7
    .line 8
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;->access$800(Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;)Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1$1;->this$1:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1;

    .line 15
    .line 16
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;

    .line 17
    .line 18
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;->access$800(Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;)Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;->onStart()V

    .line 23
    .line 24
    .line 25
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1$1;->this$1:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1;

    .line 26
    .line 27
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;

    .line 28
    .line 29
    const/4 v1, 0x1

    .line 30
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;->access$1102(Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;Z)Z

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public onStop()V
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;->onStop()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1$1;->this$1:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1;

    .line 5
    .line 6
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;

    .line 7
    .line 8
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;->access$800(Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;)Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1$1;->this$1:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1;

    .line 15
    .line 16
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;

    .line 17
    .line 18
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;->access$800(Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;)Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;->onStop()V

    .line 23
    .line 24
    .line 25
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1$1;->this$1:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1;

    .line 26
    .line 27
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;

    .line 28
    .line 29
    const/4 v1, 0x1

    .line 30
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;->access$1002(Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;Z)Z

    .line 31
    .line 32
    .line 33
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->getInstance()Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->queueDownTask()V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public onSuccess(Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;->onSuccess(Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1$1;->this$1:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1;

    .line 5
    .line 6
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;

    .line 7
    .line 8
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;->access$800(Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;)Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1$1;->this$1:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1;

    .line 15
    .line 16
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask$1;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;

    .line 17
    .line 18
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;->access$800(Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;)Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;->onSuccess(Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;)V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
.end method
