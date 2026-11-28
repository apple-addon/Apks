.class Lcom/hiby/music/smartlink/client/wifi/HeartbeatService$HandlerCallback;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/Handler$Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "HandlerCallback"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;


# direct methods
.method public constructor <init>(Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService$HandlerCallback;->this$0:Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public handleMessage(Landroid/os/Message;)Z
    .locals 2

    .line 1
    iget p1, p1, Landroid/os/Message;->what:I

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    if-eq p1, v0, :cond_1

    .line 5
    .line 6
    const/4 v1, 0x2

    .line 7
    if-eq p1, v1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const-string p1, "HeartbeatService"

    .line 11
    .line 12
    const-string v1, "Receive timeout, close socket."

    .line 13
    .line 14
    invoke-static {p1, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 15
    .line 16
    .line 17
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService$HandlerCallback;->this$0:Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;

    .line 18
    .line 19
    const/4 v1, 0x5

    .line 20
    iput v1, p1, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->mState_Failed:I

    .line 21
    .line 22
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->closeHeartbeatConnection()V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService$HandlerCallback;->this$0:Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;

    .line 27
    .line 28
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->startReceiveThread()V

    .line 29
    .line 30
    .line 31
    :goto_0
    return v0
.end method
