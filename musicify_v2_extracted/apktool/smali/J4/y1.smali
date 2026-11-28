.class public final synthetic LJ4/y1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LJ4/z1$a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LJ4/r4;

.field public final synthetic c:Landroid/os/Bundle;


# direct methods
.method public synthetic constructor <init>(ILJ4/r4;Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LJ4/y1;->a:I

    .line 5
    .line 6
    iput-object p2, p0, LJ4/y1;->b:LJ4/r4;

    .line 7
    .line 8
    iput-object p3, p0, LJ4/y1;->c:Landroid/os/Bundle;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final f(LJ4/e1;)V
    .locals 4

    .line 1
    invoke-virtual {p1}, LJ4/e1;->k()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-virtual {p1}, LJ4/e1;->t0()LJ4/B;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iget-object v1, p0, LJ4/y1;->b:LJ4/r4;

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    iget-object v3, v0, LJ4/B;->e:Landroid/os/Handler;

    .line 22
    .line 23
    invoke-virtual {v3}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    if-ne v2, v3, :cond_1

    .line 28
    .line 29
    const/4 v2, 0x1

    .line 30
    goto :goto_0

    .line 31
    :cond_1
    const/4 v2, 0x0

    .line 32
    :goto_0
    invoke-static {v2}, LF3/m;->y(Z)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p1}, LJ4/e1;->t0()LJ4/B;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    iget-object v0, v0, LJ4/B;->d:LJ4/B$a;

    .line 40
    .line 41
    iget-object v3, p0, LJ4/y1;->c:Landroid/os/Bundle;

    .line 42
    .line 43
    invoke-interface {v0, v2, v1, v3}, LJ4/B$a;->i(LJ4/B;LJ4/r4;Landroid/os/Bundle;)LZf/q;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    const-string v1, "ControllerCallback#onCustomCommand() must not return null"

    .line 48
    .line 49
    invoke-static {v0, v1}, LF3/m;->u(Ljava/lang/Object;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    iget p0, p0, LJ4/y1;->a:I

    .line 53
    .line 54
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 55
    .line 56
    .line 57
    new-instance v1, LJ4/O;

    .line 58
    .line 59
    invoke-direct {v1, p1, v0, p0}, LJ4/O;-><init>(LJ4/e1;LZf/q;I)V

    .line 60
    .line 61
    .line 62
    sget-object p0, LZf/h;->INSTANCE:LZf/h;

    .line 63
    .line 64
    invoke-interface {v0, v1, p0}, LZf/q;->o(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 65
    .line 66
    .line 67
    return-void
.end method
