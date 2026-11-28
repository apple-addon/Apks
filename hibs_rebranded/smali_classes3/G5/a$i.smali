.class public LG5/a$i;
.super Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkSimpleListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LG5/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "i"
.end annotation


# instance fields
.field public final synthetic a:LG5/a;


# direct methods
.method public constructor <init>(LG5/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, LG5/a$i;->a:LG5/a;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/hiby/music/smartlink/client/ControllerModelImpl$OnSmartLinkSimpleListener;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onConnect()V
    .locals 2

    .line 1
    iget-object v0, p0, LG5/a$i;->a:LG5/a;

    .line 2
    .line 3
    invoke-static {v0}, LG5/a;->g(LG5/a;)Landroid/os/Handler;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x2

    .line 8
    invoke-virtual {v0, v1}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onDeviceInfoDataUpdate(Lcom/hiby/music/smartlink/source/DeviceInfo;Lcom/hiby/music/smartlink/client/SmartLinkUI;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onDisconnected(Lcom/hiby/music/smartlink/source/ActionMsg;)V
    .locals 1

    .line 1
    iget-object p1, p0, LG5/a$i;->a:LG5/a;

    .line 2
    .line 3
    invoke-static {p1}, LG5/a;->g(LG5/a;)Landroid/os/Handler;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const/4 v0, 0x3

    .line 8
    invoke-virtual {p1, v0}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onGetDescription(Z)V
    .locals 0

    .line 1
    return-void
.end method
