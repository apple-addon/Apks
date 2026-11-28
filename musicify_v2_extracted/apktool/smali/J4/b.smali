.class public final synthetic LJ4/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LJ4/b;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LJ4/b;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget-object v0, p0, LJ4/b;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p0, p0, LJ4/b;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast v0, Landroidx/compose/ui/platform/a;

    .line 9
    .line 10
    const-string p0, "AndroidOwner:outOfFrameExecutor"

    .line 11
    .line 12
    invoke-static {p0}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    :goto_0
    :try_start_0
    iget-object p0, v0, Landroidx/compose/ui/platform/a;->h:Lbi/l;

    .line 16
    .line 17
    invoke-virtual {p0}, Lbi/l;->isEmpty()Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    if-nez p0, :cond_0

    .line 22
    .line 23
    iget-object p0, v0, Landroidx/compose/ui/platform/a;->h:Lbi/l;

    .line 24
    .line 25
    invoke-virtual {p0}, Lbi/l;->removeLast()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    check-cast p0, Loi/a;

    .line 30
    .line 31
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 36
    .line 37
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :catchall_0
    move-exception p0

    .line 42
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 43
    .line 44
    .line 45
    throw p0

    .line 46
    :pswitch_0
    check-cast v0, LN4/m$e;

    .line 47
    .line 48
    invoke-virtual {v0}, LN4/m$e;->b()V

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    :pswitch_1
    check-cast v0, LJ4/d;

    .line 53
    .line 54
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 55
    .line 56
    .line 57
    new-instance p0, Landroid/content/IntentFilter;

    .line 58
    .line 59
    const-string v1, "androidx.car.app.connection.action.CAR_CONNECTION_UPDATED"

    .line 60
    .line 61
    invoke-direct {p0, v1}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 65
    .line 66
    const/16 v2, 0x21

    .line 67
    .line 68
    iget-object v3, v0, LJ4/d;->d:LJ4/d$a;

    .line 69
    .line 70
    iget-object v4, v0, LJ4/d;->a:Landroid/content/Context;

    .line 71
    .line 72
    if-lt v1, v2, :cond_1

    .line 73
    .line 74
    const/4 v1, 0x2

    .line 75
    invoke-virtual {v4, v3, p0, v1}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;I)Landroid/content/Intent;

    .line 76
    .line 77
    .line 78
    goto :goto_1

    .line 79
    :cond_1
    invoke-virtual {v4, v3, p0}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    .line 80
    .line 81
    .line 82
    :goto_1
    invoke-virtual {v0}, LJ4/d;->a()V

    .line 83
    .line 84
    .line 85
    return-void

    .line 86
    nop

    .line 87
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
