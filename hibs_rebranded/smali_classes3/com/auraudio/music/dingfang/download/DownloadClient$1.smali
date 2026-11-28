.class Lcom/auraudio/music/dingfang/download/DownloadClient$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/dingfang/download/DownloadManagerService2$DownloadStartListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/download/DownloadClient;->startDownloadClientService()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/download/DownloadClient;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/download/DownloadClient;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/download/DownloadClient$1;->this$0:Lcom/auraudio/music/dingfang/download/DownloadClient;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public callBackDownload(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJZZ)V
    .locals 11

    .line 1
    move-object v0, p0

    .line 2
    iget-object v1, v0, Lcom/auraudio/music/dingfang/download/DownloadClient$1;->this$0:Lcom/auraudio/music/dingfang/download/DownloadClient;

    .line 3
    .line 4
    move-object v2, p1

    .line 5
    move-object v3, p2

    .line 6
    move-object v4, p3

    .line 7
    move-object v5, p4

    .line 8
    move-object/from16 v6, p5

    .line 9
    .line 10
    move/from16 v7, p6

    .line 11
    .line 12
    move-wide/from16 v8, p7

    .line 13
    .line 14
    move/from16 v10, p10

    .line 15
    .line 16
    invoke-static/range {v1 .. v10}, Lcom/auraudio/music/dingfang/download/DownloadClient;->access$000(Lcom/auraudio/music/dingfang/download/DownloadClient;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJZ)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public onDownloadCompleted(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/download/DownloadClient$1;->this$0:Lcom/auraudio/music/dingfang/download/DownloadClient;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/dingfang/download/DownloadClient;->access$100(Lcom/auraudio/music/dingfang/download/DownloadClient;)Lcom/auraudio/music/dingfang/download/DownloadClient$OnDownloadListener;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/dingfang/download/DownloadClient$1;->this$0:Lcom/auraudio/music/dingfang/download/DownloadClient;

    .line 10
    .line 11
    invoke-static {v0}, Lcom/auraudio/music/dingfang/download/DownloadClient;->access$100(Lcom/auraudio/music/dingfang/download/DownloadClient;)Lcom/auraudio/music/dingfang/download/DownloadClient$OnDownloadListener;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-interface {v0, p1}, Lcom/auraudio/music/dingfang/download/DownloadClient$OnDownloadListener;->onSuccess(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/dingfang/download/DownloadClient$1;->this$0:Lcom/auraudio/music/dingfang/download/DownloadClient;

    .line 19
    .line 20
    invoke-static {v0}, Lcom/auraudio/music/dingfang/download/DownloadClient;->access$100(Lcom/auraudio/music/dingfang/download/DownloadClient;)Lcom/auraudio/music/dingfang/download/DownloadClient$OnDownloadListener;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    iget-object v0, p0, Lcom/auraudio/music/dingfang/download/DownloadClient$1;->this$0:Lcom/auraudio/music/dingfang/download/DownloadClient;

    .line 27
    .line 28
    invoke-static {v0}, Lcom/auraudio/music/dingfang/download/DownloadClient;->access$100(Lcom/auraudio/music/dingfang/download/DownloadClient;)Lcom/auraudio/music/dingfang/download/DownloadClient$OnDownloadListener;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-interface {v0, p1}, Lcom/auraudio/music/dingfang/download/DownloadClient$OnDownloadListener;->onComplete(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/download/DownloadClient$1;->this$0:Lcom/auraudio/music/dingfang/download/DownloadClient;

    .line 36
    .line 37
    invoke-static {v0}, Lcom/auraudio/music/dingfang/download/DownloadClient;->access$200(Lcom/auraudio/music/dingfang/download/DownloadClient;)Lcom/auraudio/music/dingfang/download/DownloadList;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {v0, p1}, Lcom/auraudio/music/dingfang/download/DownloadList;->downloadCompleted(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method public onDownloadFiled(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/download/DownloadClient$1;->this$0:Lcom/auraudio/music/dingfang/download/DownloadClient;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/dingfang/download/DownloadClient;->access$100(Lcom/auraudio/music/dingfang/download/DownloadClient;)Lcom/auraudio/music/dingfang/download/DownloadClient$OnDownloadListener;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/dingfang/download/DownloadClient$1;->this$0:Lcom/auraudio/music/dingfang/download/DownloadClient;

    .line 10
    .line 11
    invoke-static {v0}, Lcom/auraudio/music/dingfang/download/DownloadClient;->access$100(Lcom/auraudio/music/dingfang/download/DownloadClient;)Lcom/auraudio/music/dingfang/download/DownloadClient$OnDownloadListener;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    new-instance v1, Ljava/lang/Exception;

    .line 16
    .line 17
    invoke-direct {v1}, Ljava/lang/Exception;-><init>()V

    .line 18
    .line 19
    .line 20
    invoke-interface {v0, v1, p1}, Lcom/auraudio/music/dingfang/download/DownloadClient$OnDownloadListener;->onFailed(Ljava/lang/Throwable;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/dingfang/download/DownloadClient$1;->this$0:Lcom/auraudio/music/dingfang/download/DownloadClient;

    .line 24
    .line 25
    invoke-static {v0}, Lcom/auraudio/music/dingfang/download/DownloadClient;->access$100(Lcom/auraudio/music/dingfang/download/DownloadClient;)Lcom/auraudio/music/dingfang/download/DownloadClient$OnDownloadListener;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    iget-object v0, p0, Lcom/auraudio/music/dingfang/download/DownloadClient$1;->this$0:Lcom/auraudio/music/dingfang/download/DownloadClient;

    .line 32
    .line 33
    invoke-static {v0}, Lcom/auraudio/music/dingfang/download/DownloadClient;->access$100(Lcom/auraudio/music/dingfang/download/DownloadClient;)Lcom/auraudio/music/dingfang/download/DownloadClient$OnDownloadListener;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-interface {v0, p1}, Lcom/auraudio/music/dingfang/download/DownloadClient$OnDownloadListener;->onComplete(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/download/DownloadClient$1;->this$0:Lcom/auraudio/music/dingfang/download/DownloadClient;

    .line 41
    .line 42
    invoke-static {v0}, Lcom/auraudio/music/dingfang/download/DownloadClient;->access$200(Lcom/auraudio/music/dingfang/download/DownloadClient;)Lcom/auraudio/music/dingfang/download/DownloadList;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-virtual {v0, p1}, Lcom/auraudio/music/dingfang/download/DownloadList;->downloadCompletedForFailed(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    return-void
.end method

.method public onDownloadPause(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/download/DownloadClient$1;->this$0:Lcom/auraudio/music/dingfang/download/DownloadClient;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/dingfang/download/DownloadClient;->access$200(Lcom/auraudio/music/dingfang/download/DownloadClient;)Lcom/auraudio/music/dingfang/download/DownloadList;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1}, Lcom/auraudio/music/dingfang/download/DownloadList;->downloadPause(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public onStartDownload(Ljava/lang/String;J)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/download/DownloadClient$1;->this$0:Lcom/auraudio/music/dingfang/download/DownloadClient;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/dingfang/download/DownloadClient;->access$100(Lcom/auraudio/music/dingfang/download/DownloadClient;)Lcom/auraudio/music/dingfang/download/DownloadClient$OnDownloadListener;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/dingfang/download/DownloadClient$1;->this$0:Lcom/auraudio/music/dingfang/download/DownloadClient;

    .line 10
    .line 11
    invoke-static {v0}, Lcom/auraudio/music/dingfang/download/DownloadClient;->access$100(Lcom/auraudio/music/dingfang/download/DownloadClient;)Lcom/auraudio/music/dingfang/download/DownloadClient$OnDownloadListener;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-interface {v0, p1, p2, p3}, Lcom/auraudio/music/dingfang/download/DownloadClient$OnDownloadListener;->onStart(Ljava/lang/String;J)V

    .line 16
    .line 17
    .line 18
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/dingfang/download/DownloadClient$1;->this$0:Lcom/auraudio/music/dingfang/download/DownloadClient;

    .line 19
    .line 20
    invoke-static {v0}, Lcom/auraudio/music/dingfang/download/DownloadClient;->access$200(Lcom/auraudio/music/dingfang/download/DownloadClient;)Lcom/auraudio/music/dingfang/download/DownloadList;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v0, p1, p2, p3}, Lcom/auraudio/music/dingfang/download/DownloadList;->UpdateDownloadWaitList(Ljava/lang/String;J)V

    .line 25
    .line 26
    .line 27
    return-void
.end method
