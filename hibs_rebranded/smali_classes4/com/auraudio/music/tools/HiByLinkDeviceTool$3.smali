.class Lcom/auraudio/music/tools/HiByLinkDeviceTool$3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$ScanServerCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/HiByLinkDeviceTool;->startScanDevice()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/tools/HiByLinkDeviceTool;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/HiByLinkDeviceTool;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool$3;->this$0:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onCancel()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool$3;->this$0:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->access$200(Lcom/auraudio/music/tools/HiByLinkDeviceTool;)Lcom/auraudio/music/tools/HiByLinkDeviceTool$OnScanCallBack;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool$3;->this$0:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 10
    .line 11
    invoke-static {v0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->access$200(Lcom/auraudio/music/tools/HiByLinkDeviceTool;)Lcom/auraudio/music/tools/HiByLinkDeviceTool$OnScanCallBack;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-interface {v0, v1}, Lcom/auraudio/music/tools/HiByLinkDeviceTool$OnScanCallBack;->callback(Z)V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public onDiscover(Lcom/hiby/music/smartlink/source/Address;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool$3;->this$0:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->access$300(Lcom/auraudio/music/tools/HiByLinkDeviceTool;Lcom/hiby/music/smartlink/source/Address;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onFail(I)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool$3;->this$0:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->access$200(Lcom/auraudio/music/tools/HiByLinkDeviceTool;)Lcom/auraudio/music/tools/HiByLinkDeviceTool$OnScanCallBack;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool$3;->this$0:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 10
    .line 11
    invoke-static {p1}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->access$200(Lcom/auraudio/music/tools/HiByLinkDeviceTool;)Lcom/auraudio/music/tools/HiByLinkDeviceTool$OnScanCallBack;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    const/4 v0, 0x0

    .line 16
    invoke-interface {p1, v0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool$OnScanCallBack;->callback(Z)V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public onFinish(I)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool$3;->this$0:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->access$200(Lcom/auraudio/music/tools/HiByLinkDeviceTool;)Lcom/auraudio/music/tools/HiByLinkDeviceTool$OnScanCallBack;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool$3;->this$0:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 10
    .line 11
    invoke-static {p1}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->access$200(Lcom/auraudio/music/tools/HiByLinkDeviceTool;)Lcom/auraudio/music/tools/HiByLinkDeviceTool$OnScanCallBack;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    const/4 v0, 0x0

    .line 16
    invoke-interface {p1, v0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool$OnScanCallBack;->callback(Z)V

    .line 17
    .line 18
    .line 19
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool$3;->this$0:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 20
    .line 21
    invoke-static {p1}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->access$400(Lcom/auraudio/music/tools/HiByLinkDeviceTool;)Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->stopScan()V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public onStart()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool$3;->this$0:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->access$200(Lcom/auraudio/music/tools/HiByLinkDeviceTool;)Lcom/auraudio/music/tools/HiByLinkDeviceTool$OnScanCallBack;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByLinkDeviceTool$3;->this$0:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 10
    .line 11
    invoke-static {v0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->access$200(Lcom/auraudio/music/tools/HiByLinkDeviceTool;)Lcom/auraudio/music/tools/HiByLinkDeviceTool$OnScanCallBack;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const/4 v1, 0x1

    .line 16
    invoke-interface {v0, v1}, Lcom/auraudio/music/tools/HiByLinkDeviceTool$OnScanCallBack;->callback(Z)V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method
