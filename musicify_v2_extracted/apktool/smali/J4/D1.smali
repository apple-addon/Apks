.class public final synthetic LJ4/D1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LJ4/D1;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LJ4/D1;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LJ4/D1;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, LJ4/D1;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, LJ4/D1;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, LJ4/D1;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast v1, LK3/q;

    .line 11
    .line 12
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    sget p0, LC3/d0;->a:I

    .line 16
    .line 17
    iget-object p0, v1, LK3/q;->b:Landroidx/media3/exoplayer/c$b;

    .line 18
    .line 19
    check-cast v0, Ljava/lang/Exception;

    .line 20
    .line 21
    iget-object p0, p0, Landroidx/media3/exoplayer/c$b;->a:Landroidx/media3/exoplayer/c;

    .line 22
    .line 23
    iget-object p0, p0, Landroidx/media3/exoplayer/c;->s:LJ3/a;

    .line 24
    .line 25
    invoke-interface {p0, v0}, LJ3/a;->B(Ljava/lang/Exception;)V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :pswitch_0
    check-cast v1, LJ4/a3;

    .line 30
    .line 31
    check-cast v0, LJ4/n4;

    .line 32
    .line 33
    invoke-virtual {v1, v0}, LJ4/a3;->E(LJ4/n4;)LK4/C;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    iget-object v0, v1, LJ4/a3;->l:LK4/A;

    .line 38
    .line 39
    invoke-virtual {v0, p0}, LK4/A;->b(LK4/C;)V

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :pswitch_1
    check-cast v1, LZf/q;

    .line 44
    .line 45
    check-cast v0, LK4/j;

    .line 46
    .line 47
    :try_start_0
    invoke-interface {v1}, Ljava/util/concurrent/Future;->get()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    check-cast p0, LJ4/v4;

    .line 52
    .line 53
    const-string v1, "SessionResult must not be null"

    .line 54
    .line 55
    invoke-static {p0, v1}, LF3/m;->u(Ljava/lang/Object;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    iget-object p0, p0, LJ4/v4;->b:Landroid/os/Bundle;

    .line 59
    .line 60
    invoke-virtual {v0, p0}, LK4/g$g;->f(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :catch_0
    move-exception p0

    .line 65
    const-string v1, "Custom action failed"

    .line 66
    .line 67
    invoke-static {v1, p0}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v0}, LK4/g$g;->e()V

    .line 71
    .line 72
    .line 73
    :goto_0
    return-void

    .line 74
    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
