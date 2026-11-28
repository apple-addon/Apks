.class public final synthetic LJ4/Q2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LJ4/a3$g;


# instance fields
.field public final synthetic a:LJ4/a3;

.field public final synthetic b:LJ4/r4;

.field public final synthetic c:Landroid/os/Bundle;

.field public final synthetic d:Landroid/os/ResultReceiver;


# direct methods
.method public synthetic constructor <init>(LJ4/a3;LJ4/r4;Landroid/os/Bundle;Landroid/os/ResultReceiver;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/Q2;->a:LJ4/a3;

    .line 5
    .line 6
    iput-object p2, p0, LJ4/Q2;->b:LJ4/r4;

    .line 7
    .line 8
    iput-object p3, p0, LJ4/Q2;->c:Landroid/os/Bundle;

    .line 9
    .line 10
    iput-object p4, p0, LJ4/Q2;->d:Landroid/os/ResultReceiver;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final f(LJ4/q2$e;)V
    .locals 3

    .line 1
    iget-object v0, p0, LJ4/Q2;->a:LJ4/a3;

    .line 2
    .line 3
    iget-object v1, p0, LJ4/Q2;->c:Landroid/os/Bundle;

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    sget-object v1, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 11
    .line 12
    :cond_0
    iget-object v0, v0, LJ4/a3;->f:LJ4/G2;

    .line 13
    .line 14
    iget-object v2, p0, LJ4/Q2;->b:LJ4/r4;

    .line 15
    .line 16
    invoke-virtual {v0, p1, v2, v1}, LJ4/G2;->t(LJ4/q2$e;LJ4/r4;Landroid/os/Bundle;)LZf/q;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iget-object p0, p0, LJ4/Q2;->d:Landroid/os/ResultReceiver;

    .line 21
    .line 22
    if-eqz p0, :cond_1

    .line 23
    .line 24
    new-instance v0, LJ4/U2;

    .line 25
    .line 26
    const/4 v1, 0x0

    .line 27
    invoke-direct {v0, p1, v1, p0}, LJ4/U2;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    sget-object p0, LZf/h;->INSTANCE:LZf/h;

    .line 31
    .line 32
    invoke-interface {p1, v0, p0}, LZf/q;->o(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 33
    .line 34
    .line 35
    :cond_1
    return-void
.end method
