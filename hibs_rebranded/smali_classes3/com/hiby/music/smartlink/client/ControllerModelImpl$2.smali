.class Lcom/hiby/music/smartlink/client/ControllerModelImpl$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/hiby/music/smartlink/client/ControllerModelImpl;->closeForAnotherConnect(Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkSimpleListener;)Z
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hiby/music/smartlink/client/ControllerModelImpl;

.field final synthetic val$listener:Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkSimpleListener;


# direct methods
.method public constructor <init>(Lcom/hiby/music/smartlink/client/ControllerModelImpl;Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkSimpleListener;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl$2;->this$0:Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl$2;->val$listener:Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkSimpleListener;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl$2;->this$0:Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->access$000(Lcom/hiby/music/smartlink/client/ControllerModelImpl;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    iget-object v1, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl$2;->this$0:Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 9
    .line 10
    iget-object v1, v1, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->mHlClientManager:Lcom/hiby/music/smartlink/client/HlClientManager;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    iget-object v1, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl$2;->this$0:Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 15
    .line 16
    iget-object v1, v1, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->mHlClientManager:Lcom/hiby/music/smartlink/client/HlClientManager;

    .line 17
    .line 18
    invoke-virtual {v1}, Lcom/hiby/music/smartlink/client/HlClientManager;->closeConnection()I

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :catchall_0
    move-exception v1

    .line 23
    goto :goto_1

    .line 24
    :cond_0
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl$2;->this$0:Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 26
    .line 27
    invoke-static {v0}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->access$100(Lcom/hiby/music/smartlink/client/ControllerModelImpl;)V

    .line 28
    .line 29
    .line 30
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl$2;->this$0:Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 31
    .line 32
    sget-object v1, Lcom/hiby/music/smartlink/client/ControllerModelImpl$ConnectState;->Disconnected:Lcom/hiby/music/smartlink/client/ControllerModelImpl$ConnectState;

    .line 33
    .line 34
    invoke-static {v0, v1}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->access$202(Lcom/hiby/music/smartlink/client/ControllerModelImpl;Lcom/hiby/music/smartlink/client/ControllerModelImpl$ConnectState;)Lcom/hiby/music/smartlink/client/ControllerModelImpl$ConnectState;

    .line 35
    .line 36
    .line 37
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl$2;->this$0:Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 38
    .line 39
    sget-object v1, Lcom/hiby/music/smartlink/source/ActionMsg;->Disconnect_Another_Connect:Lcom/hiby/music/smartlink/source/ActionMsg;

    .line 40
    .line 41
    invoke-virtual {v0, v1}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->notifyDisconnected(Lcom/hiby/music/smartlink/source/ActionMsg;)V

    .line 42
    .line 43
    .line 44
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl$2;->val$listener:Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkSimpleListener;

    .line 45
    .line 46
    if-eqz v0, :cond_1

    .line 47
    .line 48
    const/4 v1, 0x0

    .line 49
    invoke-virtual {v0, v1}, Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkSimpleListener;->onDisconnected(Lcom/hiby/music/smartlink/source/ActionMsg;)V

    .line 50
    .line 51
    .line 52
    :cond_1
    return-void

    .line 53
    :goto_1
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 54
    throw v1
.end method
