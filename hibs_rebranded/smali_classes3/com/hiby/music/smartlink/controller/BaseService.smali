.class public Lcom/hiby/music/smartlink/controller/BaseService;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final Current_Version:I = 0x1

.field public static final VERSION_V1:I = 0x1


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static connect()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getInstance()Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->connect()Z

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public static disconnect()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getInstance()Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->disconnect()Z

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public static write(Lcom/hiby/music/smartlink/hl/HlAction;)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getInstance()Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->doAction(Lcom/hiby/music/smartlink/hl/HlAction;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
