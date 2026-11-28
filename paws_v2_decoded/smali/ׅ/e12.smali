.class public abstract Lׅ/e12;
.super Landroid/service/quicksettings/TileService;
.source "_"

# interfaces
.implements Lcom/maxmpz/widget/MsgBusSubscriber;


# static fields
.field public static X:Z

.field public static x:Z

.field public static y:Landroid/content/ComponentName;


# instance fields
.field public A:Lcom/maxmpz/widget/MsgBus;

.field public B:Lcom/maxmpz/widget/StateBus;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroid/service/quicksettings/TileService;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/maxmpz/widget/StateBus;->А:Lׅ/rw0;

    .line 5
    .line 6
    iput-object v0, p0, Lׅ/e12;->B:Lcom/maxmpz/widget/StateBus;

    .line 7
    .line 8
    sget-object v0, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 9
    .line 10
    iput-object v0, p0, Lׅ/e12;->A:Lcom/maxmpz/widget/MsgBus;

    .line 11
    .line 12
    return-void
.end method

.method public static В()V
    .locals 3

    .line 1
    :try_start_0
    sget-object v0, Lׅ/p20;->A1:Lׅ/gh;

    .line 2
    .line 3
    iget-boolean v1, v0, Lׅ/hh;->А:Z

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-virtual {v0, v1}, Lׅ/hh;->у(Z)V

    .line 9
    .line 10
    .line 11
    sget-object v0, Lׅ/p20;->Н:Lׅ/p20;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-virtual {v0, v1}, Lׅ/m30;->c(Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :catchall_0
    move-exception v0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    return-void

    .line 21
    :goto_0
    const-string v1, "TileService"

    .line 22
    .line 23
    const-string v2, ""

    .line 24
    .line 25
    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 26
    .line 27
    .line 28
    return-void
.end method


# virtual methods
.method public final B()V
    .locals 3

    .line 1
    sget-boolean v0, Lׅ/e12;->X:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-virtual {p0, v0}, Lׅ/e12;->А(Z)V

    .line 7
    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    :try_start_0
    invoke-static {p0}, Lׅ/kg;->К(Landroid/app/Service;)Landroid/content/ComponentName;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-static {p0, v0}, Landroid/service/quicksettings/TileService;->requestListeningState(Landroid/content/Context;Landroid/content/ComponentName;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :catchall_0
    move-exception v0

    .line 19
    const-string v1, "TileService"

    .line 20
    .line 21
    const-string v2, ""

    .line 22
    .line 23
    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final onBind(Landroid/content/Intent;)Landroid/os/IBinder;
    .locals 0

    .line 1
    :try_start_0
    invoke-super {p0, p1}, Landroid/service/quicksettings/TileService;->onBind(Landroid/content/Intent;)Landroid/os/IBinder;

    .line 2
    .line 3
    .line 4
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    return-object p1

    .line 6
    :catchall_0
    const/4 p1, 0x0

    .line 7
    return-object p1
.end method

.method public final onCreate()V
    .locals 3

    .line 1
    invoke-super {p0}, Landroid/service/quicksettings/TileService;->onCreate()V

    .line 2
    .line 3
    .line 4
    const-class v0, Lcom/maxmpz/app/base/BaseApplication;

    .line 5
    .line 6
    invoke-static {p0, v0}, Lcom/maxmpz/utils/AUtils;->с(Landroid/app/Service;Ljava/lang/Class;)Landroid/app/Application;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Lcom/maxmpz/app/base/BaseApplication;

    .line 11
    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, Landroid/app/Service;->getApplication()Landroid/app/Application;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    new-instance v1, Ljava/lang/StringBuilder;

    .line 19
    .line 20
    const-string v2, "bad application="

    .line 21
    .line 22
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    const-string v1, "TileService"

    .line 33
    .line 34
    invoke-static {v1, v0}, Lׅ/cz0;->о(Ljava/lang/String;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :cond_0
    iget-object v0, v0, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;->A:Lׅ/ex1;

    .line 39
    .line 40
    iget-object v0, v0, Lׅ/ex1;->y:Lׅ/bx1;

    .line 41
    .line 42
    check-cast v0, Lׅ/dx1;

    .line 43
    .line 44
    const v1, 0x7f0d0033

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0, v1}, Lׅ/dx1;->B(I)Lcom/maxmpz/widget/StateBus;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    iput-object v0, p0, Lׅ/e12;->B:Lcom/maxmpz/widget/StateBus;

    .line 52
    .line 53
    invoke-interface {v0}, Lcom/maxmpz/widget/StateBus;->getStateMsgBus()Lcom/maxmpz/widget/MsgBus;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    iput-object v0, p0, Lׅ/e12;->A:Lcom/maxmpz/widget/MsgBus;

    .line 58
    .line 59
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 60
    .line 61
    .line 62
    const/4 v0, 0x1

    .line 63
    sput-boolean v0, Lׅ/e12;->x:Z

    .line 64
    .line 65
    return-void
.end method

.method public final onDestroy()V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/e12;->A:Lcom/maxmpz/widget/MsgBus;

    .line 2
    .line 3
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 7
    .line 8
    iput-object v0, p0, Lׅ/e12;->A:Lcom/maxmpz/widget/MsgBus;

    .line 9
    .line 10
    sget-object v0, Lcom/maxmpz/widget/StateBus;->А:Lׅ/rw0;

    .line 11
    .line 12
    iput-object v0, p0, Lׅ/e12;->B:Lcom/maxmpz/widget/StateBus;

    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    sput-boolean v0, Lׅ/e12;->x:Z

    .line 16
    .line 17
    invoke-super {p0}, Landroid/service/quicksettings/TileService;->onDestroy()V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final onStartListening()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    sput-boolean v0, Lׅ/e12;->X:Z

    .line 3
    .line 4
    invoke-super {p0}, Landroid/service/quicksettings/TileService;->onStartListening()V

    .line 5
    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-virtual {p0, v0}, Lׅ/e12;->А(Z)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final onStopListening()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    sput-boolean v0, Lׅ/e12;->X:Z

    .line 3
    .line 4
    invoke-super {p0}, Landroid/service/quicksettings/TileService;->onStopListening()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final onTileAdded()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/service/quicksettings/TileService;->onTileAdded()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lׅ/e12;->В()V

    .line 5
    .line 6
    .line 7
    sget-boolean v0, Lׅ/e12;->X:Z

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    invoke-virtual {p0, v0}, Lׅ/e12;->А(Z)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    const/4 v0, 0x1

    .line 17
    invoke-static {p0, v0}, Lׅ/kg;->H(Landroid/app/Service;Z)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final onTileRemoved()V
    .locals 3

    .line 1
    invoke-super {p0}, Landroid/service/quicksettings/TileService;->onTileRemoved()V

    .line 2
    .line 3
    .line 4
    :try_start_0
    sget-object v0, Lׅ/p20;->A1:Lׅ/gh;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-virtual {v0, v1}, Lׅ/hh;->у(Z)V

    .line 8
    .line 9
    .line 10
    sget-object v0, Lׅ/p20;->Н:Lׅ/p20;

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Lׅ/m30;->c(Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :catchall_0
    move-exception v0

    .line 17
    const-string v1, "TileService"

    .line 18
    .line 19
    const-string v2, ""

    .line 20
    .line 21
    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public abstract А(Z)V
.end method
