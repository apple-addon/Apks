.class Lcom/hiby/music/smartlink/server/HeartbeatServer$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/hiby/music/smartlink/server/HeartbeatServer;->openHeartbeatListener()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hiby/music/smartlink/server/HeartbeatServer;


# direct methods
.method public constructor <init>(Lcom/hiby/music/smartlink/server/HeartbeatServer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/server/HeartbeatServer$1;->this$0:Lcom/hiby/music/smartlink/server/HeartbeatServer;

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
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/server/HeartbeatServer$1;->this$0:Lcom/hiby/music/smartlink/server/HeartbeatServer;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v0, v1}, Lcom/hiby/music/smartlink/server/HeartbeatServer;->access$002(Lcom/hiby/music/smartlink/server/HeartbeatServer;I)I

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/hiby/music/smartlink/server/HeartbeatServer$1;->this$0:Lcom/hiby/music/smartlink/server/HeartbeatServer;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/hiby/music/smartlink/server/HeartbeatServer;->access$100(Lcom/hiby/music/smartlink/server/HeartbeatServer;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, Lcom/hiby/music/smartlink/server/HeartbeatServer$1;->this$0:Lcom/hiby/music/smartlink/server/HeartbeatServer;

    .line 16
    .line 17
    const/4 v2, 0x2

    .line 18
    invoke-static {v0, v2}, Lcom/hiby/music/smartlink/server/HeartbeatServer;->access$202(Lcom/hiby/music/smartlink/server/HeartbeatServer;I)I

    .line 19
    .line 20
    .line 21
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 22
    .line 23
    const-string v2, "tag-n debug 1-21 sendEmptyMessage: 1"

    .line 24
    .line 25
    invoke-virtual {v0, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Lcom/hiby/music/smartlink/server/HeartbeatServer$1;->this$0:Lcom/hiby/music/smartlink/server/HeartbeatServer;

    .line 29
    .line 30
    invoke-static {v0}, Lcom/hiby/music/smartlink/server/HeartbeatServer;->access$300(Lcom/hiby/music/smartlink/server/HeartbeatServer;)Landroid/os/Handler;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {v0, v1}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    iget-object v0, p0, Lcom/hiby/music/smartlink/server/HeartbeatServer$1;->this$0:Lcom/hiby/music/smartlink/server/HeartbeatServer;

    .line 39
    .line 40
    const/4 v1, 0x0

    .line 41
    invoke-static {v0, v1}, Lcom/hiby/music/smartlink/server/HeartbeatServer;->access$402(Lcom/hiby/music/smartlink/server/HeartbeatServer;I)I

    .line 42
    .line 43
    .line 44
    :goto_0
    return-void
.end method
