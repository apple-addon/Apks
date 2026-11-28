.class public Lp5/a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lp5/a$b;
    }
.end annotation


# instance fields
.field public a:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

.field public b:Lcom/hiby/music/smartlink/server/HotspotsServer;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lp5/a$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lp5/a;-><init>()V

    return-void
.end method

.method public static e()Lp5/a;
    .locals 1

    .line 1
    invoke-static {}, Lp5/a$b;->a()Lp5/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method


# virtual methods
.method public a()V
    .locals 1

    .line 1
    iget-object v0, p0, Lp5/a;->a:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->checkLastDevice()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public b()V
    .locals 1

    .line 1
    iget-object v0, p0, Lp5/a;->a:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->clearAllCallBack()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public c(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lp5/a;->a:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->deleteHibyLinkDevice(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public d()V
    .locals 1

    .line 1
    iget-object v0, p0, Lp5/a;->a:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->disconnect()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public f(Landroid/content/Context;)Z
    .locals 3

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x17

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-lt v0, v1, :cond_1

    .line 7
    .line 8
    const-string v0, "android.permission.ACCESS_COARSE_LOCATION"

    .line 9
    .line 10
    invoke-static {p1, v0}, LJ/d;->checkSelfPermission(Landroid/content/Context;Ljava/lang/String;)I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    const-string v0, "android.permission.BLUETOOTH"

    .line 17
    .line 18
    invoke-static {p1, v0}, LJ/d;->checkSelfPermission(Landroid/content/Context;Ljava/lang/String;)I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-nez v0, :cond_0

    .line 23
    .line 24
    const-string v0, "android.permission.BLUETOOTH_ADMIN"

    .line 25
    .line 26
    invoke-static {p1, v0}, LJ/d;->checkSelfPermission(Landroid/content/Context;Ljava/lang/String;)I

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    if-nez p1, :cond_0

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    const/4 v2, 0x0

    .line 34
    :cond_1
    :goto_0
    return v2
.end method

.method public g(Landroid/content/Context;)Z
    .locals 3

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x17

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-lt v0, v1, :cond_1

    .line 7
    .line 8
    const-string v0, "android.permission.ACCESS_FINE_LOCATION"

    .line 9
    .line 10
    invoke-static {p1, v0}, LJ/d;->checkSelfPermission(Landroid/content/Context;Ljava/lang/String;)I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    const-string v0, "android.permission.BLUETOOTH"

    .line 17
    .line 18
    invoke-static {p1, v0}, LJ/d;->checkSelfPermission(Landroid/content/Context;Ljava/lang/String;)I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-nez v0, :cond_0

    .line 23
    .line 24
    const-string v0, "android.permission.BLUETOOTH_ADMIN"

    .line 25
    .line 26
    invoke-static {p1, v0}, LJ/d;->checkSelfPermission(Landroid/content/Context;Ljava/lang/String;)I

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    if-nez p1, :cond_0

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    const/4 v2, 0x0

    .line 34
    :cond_1
    :goto_0
    return v2
.end method

.method public h()V
    .locals 0

    .line 1
    return-void
.end method

.method public i(Landroid/app/Activity;Lcom/auraudio/music/tools/HiByLinkDeviceTool$OnDeviceList;Lcom/auraudio/music/tools/HiByLinkDeviceTool$OnDeviceList;Lcom/auraudio/music/tools/HiByLinkDeviceTool$OnDeviceList;Lcom/auraudio/music/tools/HiByLinkDeviceTool$OnScanCallBack;)V
    .locals 0

    .line 1
    invoke-static {p1}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->getInstance(Landroid/app/Activity;)Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, Lp5/a;->a:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 6
    .line 7
    invoke-virtual {p1, p2}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->addConnectDeviceCallBack(Lcom/auraudio/music/tools/HiByLinkDeviceTool$OnDeviceList;)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lp5/a;->a:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 11
    .line 12
    invoke-virtual {p1, p3}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->addPairedDeviceCallBack(Lcom/auraudio/music/tools/HiByLinkDeviceTool$OnDeviceList;)V

    .line 13
    .line 14
    .line 15
    iget-object p1, p0, Lp5/a;->a:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 16
    .line 17
    invoke-virtual {p1, p4}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->addUnPairedDeviceCallBack(Lcom/auraudio/music/tools/HiByLinkDeviceTool$OnDeviceList;)V

    .line 18
    .line 19
    .line 20
    iget-object p1, p0, Lp5/a;->a:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 21
    .line 22
    invoke-virtual {p1, p5}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->setOnScanCallBack(Lcom/auraudio/music/tools/HiByLinkDeviceTool$OnScanCallBack;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public final j(Landroid/content/Context;Ljava/lang/String;)Z
    .locals 0

    .line 1
    invoke-static {p1}, Lr5/A;->d(Landroid/content/Context;)Lr5/A;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Lr5/A;->f()Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-nez p1, :cond_2

    .line 10
    .line 11
    const-string p1, "192.168.43"

    .line 12
    .line 13
    invoke-virtual {p2, p1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    const-string p1, "192.168.43.1"

    .line 20
    .line 21
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    if-eqz p1, :cond_2

    .line 26
    .line 27
    :cond_0
    const-string p1, "172.20.10"

    .line 28
    .line 29
    invoke-virtual {p2, p1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    if-eqz p1, :cond_1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    const/4 p1, 0x0

    .line 37
    goto :goto_1

    .line 38
    :cond_2
    :goto_0
    const/4 p1, 0x1

    .line 39
    :goto_1
    return p1
.end method

.method public k()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lp5/a;->a:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->isClientConnect()Z

    .line 6
    .line 7
    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    return v0
.end method

.method public l(Landroid/content/Context;)Z
    .locals 3

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1f

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-lt v0, v1, :cond_1

    .line 7
    .line 8
    const-string v0, "android.permission.BLUETOOTH_CONNECT"

    .line 9
    .line 10
    invoke-static {p1, v0}, LJ/d;->checkSelfPermission(Landroid/content/Context;Ljava/lang/String;)I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    const-string v0, "android.permission.BLUETOOTH_SCAN"

    .line 17
    .line 18
    invoke-static {p1, v0}, LJ/d;->checkSelfPermission(Landroid/content/Context;Ljava/lang/String;)I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-nez v0, :cond_0

    .line 23
    .line 24
    const-string v0, "android.permission.BLUETOOTH_ADVERTISE"

    .line 25
    .line 26
    invoke-static {p1, v0}, LJ/d;->checkSelfPermission(Landroid/content/Context;Ljava/lang/String;)I

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    if-nez p1, :cond_0

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    const/4 v2, 0x0

    .line 34
    :cond_1
    :goto_0
    return v2
.end method

.method public m()Z
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->getInstance()Lcom/hiby/music/smartlink/server/JNIManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/server/JNIManager;->haveClien()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public n(II)V
    .locals 1

    .line 1
    iget-object v0, p0, Lp5/a;->a:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1, p2}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->onConnectDevice(II)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public o()V
    .locals 1

    .line 1
    iget-object v0, p0, Lp5/a;->a:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->onDisConnectDevice()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public p(Landroid/content/Context;Z)V
    .locals 1

    .line 1
    invoke-static {p1}, Lr5/e;->i(Landroid/content/Context;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    if-eqz p2, :cond_1

    .line 8
    .line 9
    invoke-virtual {p0, p1, v0}, Lp5/a;->j(Landroid/content/Context;Ljava/lang/String;)Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    if-eqz p1, :cond_2

    .line 14
    .line 15
    iget-object p1, p0, Lp5/a;->b:Lcom/hiby/music/smartlink/server/HotspotsServer;

    .line 16
    .line 17
    if-nez p1, :cond_0

    .line 18
    .line 19
    new-instance p1, Lcom/hiby/music/smartlink/server/HotspotsServer;

    .line 20
    .line 21
    invoke-direct {p1}, Lcom/hiby/music/smartlink/server/HotspotsServer;-><init>()V

    .line 22
    .line 23
    .line 24
    iput-object p1, p0, Lp5/a;->b:Lcom/hiby/music/smartlink/server/HotspotsServer;

    .line 25
    .line 26
    :cond_0
    iget-object p1, p0, Lp5/a;->b:Lcom/hiby/music/smartlink/server/HotspotsServer;

    .line 27
    .line 28
    invoke-virtual {p1}, Ljava/lang/Thread;->isAlive()Z

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    if-nez p1, :cond_2

    .line 33
    .line 34
    iget-object p1, p0, Lp5/a;->b:Lcom/hiby/music/smartlink/server/HotspotsServer;

    .line 35
    .line 36
    invoke-virtual {p1}, Ljava/lang/Thread;->start()V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    iget-object p1, p0, Lp5/a;->b:Lcom/hiby/music/smartlink/server/HotspotsServer;

    .line 41
    .line 42
    if-eqz p1, :cond_2

    .line 43
    .line 44
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/server/HotspotsServer;->stopServer()V

    .line 45
    .line 46
    .line 47
    const/4 p1, 0x0

    .line 48
    iput-object p1, p0, Lp5/a;->b:Lcom/hiby/music/smartlink/server/HotspotsServer;

    .line 49
    .line 50
    :cond_2
    :goto_0
    return-void
.end method

.method public q()V
    .locals 1

    .line 1
    iget-object v0, p0, Lp5/a;->a:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->startScanDevice()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public r()V
    .locals 1

    .line 1
    iget-object v0, p0, Lp5/a;->a:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->stopScanDevice()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method
