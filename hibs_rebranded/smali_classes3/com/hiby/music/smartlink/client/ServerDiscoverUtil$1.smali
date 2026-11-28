.class Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$ScanServerCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->startWifiThread()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;


# direct methods
.method public constructor <init>(Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$1;->this$0:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;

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
    .locals 0

    return-void
.end method

.method public onDiscover(Lcom/hiby/music/smartlink/source/Address;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$1;->this$0:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->access$000(Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;)Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$ScanServerCallback;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$1;->this$0:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;

    .line 10
    .line 11
    invoke-static {v0}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->access$000(Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;)Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$ScanServerCallback;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-interface {v0, p1}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$ScanServerCallback;->onDiscover(Lcom/hiby/music/smartlink/source/Address;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public onFail(I)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$1;->this$0:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->access$200(Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onFinish(I)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$1;->this$0:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->access$100(Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;)Landroid/app/Activity;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$1;->this$0:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;

    .line 10
    .line 11
    invoke-static {p1}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->access$100(Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;)Landroid/app/Activity;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p1}, Landroid/app/Activity;->isFinishing()Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-nez p1, :cond_0

    .line 20
    .line 21
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$1;->this$0:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;

    .line 22
    .line 23
    invoke-static {p1}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->access$200(Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const-string p1, "ServerDiscoverUtil"

    .line 28
    .line 29
    const-string v0, "ScanWifiThread onFinish, startNextScan error, activity is finished!"

    .line 30
    .line 31
    invoke-static {p1, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 32
    .line 33
    .line 34
    :goto_0
    return-void
.end method

.method public onStart()V
    .locals 0

    return-void
.end method
