.class Lcom/hiby/music/smartlink/client/wifi/HeartbeatClient$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/hiby/music/smartlink/client/wifi/HeartbeatClient;->openHeartbeatConnection(Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hiby/music/smartlink/client/wifi/HeartbeatClient;


# direct methods
.method public constructor <init>(Lcom/hiby/music/smartlink/client/wifi/HeartbeatClient;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatClient$1;->this$0:Lcom/hiby/music/smartlink/client/wifi/HeartbeatClient;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatClient$1;->this$0:Lcom/hiby/music/smartlink/client/wifi/HeartbeatClient;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/hiby/music/smartlink/client/wifi/HeartbeatClient;->access$000(Lcom/hiby/music/smartlink/client/wifi/HeartbeatClient;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const-string v1, "HeartbeatClient"

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const-string v0, "open Heartbeat connect success."

    .line 12
    .line 13
    invoke-static {v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatClient$1;->this$0:Lcom/hiby/music/smartlink/client/wifi/HeartbeatClient;

    .line 17
    .line 18
    const/4 v1, 0x2

    .line 19
    iput v1, v0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->mState_Current:I

    .line 20
    .line 21
    iget-object v0, v0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->mHandler:Landroid/os/Handler;

    .line 22
    .line 23
    const/4 v1, 0x1

    .line 24
    const-wide/16 v2, 0x3e8

    .line 25
    .line 26
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const-string v0, "open Heartbeat connect Failed."

    .line 31
    .line 32
    invoke-static {v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 33
    .line 34
    .line 35
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatClient$1;->this$0:Lcom/hiby/music/smartlink/client/wifi/HeartbeatClient;

    .line 36
    .line 37
    const/4 v1, 0x0

    .line 38
    iput v1, v0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->mState_Current:I

    .line 39
    .line 40
    const/4 v1, 0x4

    .line 41
    iput v1, v0, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->mState_Failed:I

    .line 42
    .line 43
    :goto_0
    return-void
.end method
