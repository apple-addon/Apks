.class public final synthetic LJ4/J1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LJ4/R1;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:LJ4/q2$e;

.field public final synthetic d:LK4/j;

.field public final synthetic e:Landroid/os/Bundle;


# direct methods
.method public synthetic constructor <init>(LJ4/R1;Ljava/lang/String;LJ4/q2$e;LK4/j;Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/J1;->a:LJ4/R1;

    .line 5
    .line 6
    iput-object p2, p0, LJ4/J1;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, LJ4/J1;->c:LJ4/q2$e;

    .line 9
    .line 10
    iput-object p4, p0, LJ4/J1;->d:LK4/j;

    .line 11
    .line 12
    iput-object p5, p0, LJ4/J1;->e:Landroid/os/Bundle;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget-object v0, p0, LJ4/J1;->a:LJ4/R1;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    new-instance v1, LJ4/r4;

    .line 7
    .line 8
    sget-object v2, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 9
    .line 10
    iget-object v3, p0, LJ4/J1;->b:Ljava/lang/String;

    .line 11
    .line 12
    invoke-direct {v1, v3, v2}, LJ4/r4;-><init>(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 13
    .line 14
    .line 15
    iget-object v2, p0, LJ4/J1;->c:LJ4/q2$e;

    .line 16
    .line 17
    iget-object v3, v0, LJ4/n3;->l:LJ4/k;

    .line 18
    .line 19
    invoke-virtual {v3, v2, v1}, LJ4/k;->n(LJ4/q2$e;LJ4/r4;)Z

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    iget-object v4, p0, LJ4/J1;->d:LK4/j;

    .line 24
    .line 25
    if-nez v3, :cond_0

    .line 26
    .line 27
    invoke-virtual {v4}, LK4/g$g;->e()V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_0
    iget-object v0, v0, LJ4/R1;->x:LJ4/b2;

    .line 32
    .line 33
    iget-object p0, p0, LJ4/J1;->e:Landroid/os/Bundle;

    .line 34
    .line 35
    invoke-virtual {v0, v2, v1, p0}, LJ4/G2;->t(LJ4/q2$e;LJ4/r4;Landroid/os/Bundle;)LZf/q;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    new-instance v0, LJ4/D1;

    .line 40
    .line 41
    const/4 v1, 0x0

    .line 42
    invoke-direct {v0, p0, v1, v4}, LJ4/D1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    sget-object v1, LZf/h;->INSTANCE:LZf/h;

    .line 46
    .line 47
    invoke-interface {p0, v0, v1}, LZf/q;->o(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 48
    .line 49
    .line 50
    return-void
.end method
