.class Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lra/g<",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$1:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;


# direct methods
.method public constructor <init>(Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread$1;->this$1:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public accept(Ljava/lang/Boolean;)V
    .locals 1
    .param p1    # Ljava/lang/Boolean;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 2
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread$1;->this$1:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;

    iget-object v0, v0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;->this$0:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;

    invoke-static {v0}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->access$400(Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;)Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$OnBtPermissionListener;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread$1;->this$1:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;

    iget-object v0, v0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;->this$0:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;

    invoke-static {v0}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->access$400(Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;)Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$OnBtPermissionListener;

    move-result-object v0

    invoke-interface {v0}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$OnBtPermissionListener;->onRequestCompleted()V

    .line 3
    :cond_0
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    const/4 v0, 0x1

    if-eqz p1, :cond_3

    .line 4
    invoke-static {}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->isBluetoothEnable()Z

    move-result p1

    if-nez p1, :cond_2

    .line 5
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread$1;->this$1:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;

    invoke-static {p1}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;->access$500(Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;)Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$ScanServerCallback;

    move-result-object p1

    if-eqz p1, :cond_1

    .line 6
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread$1;->this$1:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;

    invoke-static {p1}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;->access$500(Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;)Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$ScanServerCallback;

    move-result-object p1

    invoke-interface {p1, v0}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$ScanServerCallback;->onFail(I)V

    .line 7
    :cond_1
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread$1;->this$1:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;

    iget-object p1, p1, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;->this$0:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;

    invoke-static {p1}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->access$100(Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;)Landroid/app/Activity;

    move-result-object p1

    invoke-static {p1, v0}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->turnOnBluetooth(Landroid/content/Context;I)V

    return-void

    .line 8
    :cond_2
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread$1;->this$1:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;

    invoke-virtual {p1}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;->startDiscovery()V

    goto :goto_0

    .line 9
    :cond_3
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread$1;->this$1:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;

    invoke-static {p1}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;->access$500(Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;)Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$ScanServerCallback;

    move-result-object p1

    if-eqz p1, :cond_4

    .line 10
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread$1;->this$1:Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;

    invoke-static {p1}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;->access$500(Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread;)Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$ScanServerCallback;

    move-result-object p1

    invoke-interface {p1, v0}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$ScanServerCallback;->onFail(I)V

    :cond_4
    :goto_0
    return-void
.end method

.method public bridge synthetic accept(Ljava/lang/Object;)V
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p0, p1}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil$SearchBtThread$1;->accept(Ljava/lang/Boolean;)V

    return-void
.end method
