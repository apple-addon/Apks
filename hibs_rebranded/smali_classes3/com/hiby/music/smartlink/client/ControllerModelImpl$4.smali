.class Lcom/hiby/music/smartlink/client/ControllerModelImpl$4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/hiby/music/smartlink/client/ControllerModelImpl;->doAction(Lcom/hiby/music/smartlink/hl/HlAction;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hiby/music/smartlink/client/ControllerModelImpl;


# direct methods
.method public constructor <init>(Lcom/hiby/music/smartlink/client/ControllerModelImpl;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl$4;->this$0:Lcom/hiby/music/smartlink/client/ControllerModelImpl;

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
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl$4;->this$0:Lcom/hiby/music/smartlink/client/ControllerModelImpl;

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
    iget-object v1, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl$4;->this$0:Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 9
    .line 10
    iget-object v1, v1, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->mHlClientManager:Lcom/hiby/music/smartlink/client/HlClientManager;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    iget-object v1, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl$4;->this$0:Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 15
    .line 16
    iget-object v1, v1, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->mHlClientManager:Lcom/hiby/music/smartlink/client/HlClientManager;

    .line 17
    .line 18
    iget-object v2, p0, Lcom/hiby/music/smartlink/client/ControllerModelImpl$4;->this$0:Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 19
    .line 20
    invoke-static {v2}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->access$300(Lcom/hiby/music/smartlink/client/ControllerModelImpl;)Lcom/hiby/music/smartlink/hl/HlAction;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-virtual {v1, v2}, Lcom/hiby/music/smartlink/client/HlClientManager;->doAction(Lcom/hiby/music/smartlink/hl/HlAction;)I

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :catchall_0
    move-exception v1

    .line 29
    goto :goto_1

    .line 30
    :cond_0
    :goto_0
    monitor-exit v0

    .line 31
    return-void

    .line 32
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 33
    throw v1
.end method
