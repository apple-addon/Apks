.class public final Li6/r;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Li6/m;


# instance fields
.field public final a:LX5/n;

.field public final b:Li6/g;

.field public final c:Lk6/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lk6/b<",
            "*>;"
        }
    .end annotation
.end field

.field public final d:Landroidx/lifecycle/u;

.field public final e:LNj/r0;


# direct methods
.method public constructor <init>(LX5/n;Li6/g;Lk6/b;Landroidx/lifecycle/u;LNj/r0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Li6/r;->a:LX5/n;

    .line 5
    .line 6
    iput-object p2, p0, Li6/r;->b:Li6/g;

    .line 7
    .line 8
    iput-object p3, p0, Li6/r;->c:Lk6/b;

    .line 9
    .line 10
    iput-object p4, p0, Li6/r;->d:Landroidx/lifecycle/u;

    .line 11
    .line 12
    iput-object p5, p0, Li6/r;->e:LNj/r0;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final m()V
    .locals 5

    .line 1
    iget-object v0, p0, Li6/r;->c:Lk6/b;

    .line 2
    .line 3
    invoke-interface {v0}, Lk6/b;->getView()Landroid/view/View;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1}, Landroid/view/View;->isAttachedToWindow()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    invoke-interface {v0}, Lk6/b;->getView()Landroid/view/View;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-static {v0}, Ln6/g;->c(Landroid/view/View;)Li6/t;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iget-object v1, v0, Li6/t;->d:Li6/r;

    .line 23
    .line 24
    if-eqz v1, :cond_2

    .line 25
    .line 26
    iget-object v2, v1, Li6/r;->e:LNj/r0;

    .line 27
    .line 28
    const/4 v3, 0x0

    .line 29
    invoke-interface {v2, v3}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 30
    .line 31
    .line 32
    iget-object v2, v1, Li6/r;->c:Lk6/b;

    .line 33
    .line 34
    instance-of v3, v2, Landroidx/lifecycle/B;

    .line 35
    .line 36
    iget-object v4, v1, Li6/r;->d:Landroidx/lifecycle/u;

    .line 37
    .line 38
    if-eqz v3, :cond_1

    .line 39
    .line 40
    check-cast v2, Landroidx/lifecycle/B;

    .line 41
    .line 42
    invoke-virtual {v4, v2}, Landroidx/lifecycle/u;->d(Landroidx/lifecycle/B;)V

    .line 43
    .line 44
    .line 45
    :cond_1
    invoke-virtual {v4, v1}, Landroidx/lifecycle/u;->d(Landroidx/lifecycle/B;)V

    .line 46
    .line 47
    .line 48
    :cond_2
    iput-object p0, v0, Li6/t;->d:Li6/r;

    .line 49
    .line 50
    new-instance p0, Ljava/util/concurrent/CancellationException;

    .line 51
    .line 52
    const-string v0, "\'ViewTarget.view\' must be attached to a window."

    .line 53
    .line 54
    invoke-direct {p0, v0}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    throw p0
.end method

.method public final onDestroy(Landroidx/lifecycle/C;)V
    .locals 4

    .line 1
    iget-object p0, p0, Li6/r;->c:Lk6/b;

    .line 2
    .line 3
    invoke-interface {p0}, Lk6/b;->getView()Landroid/view/View;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-static {p0}, Ln6/g;->c(Landroid/view/View;)Li6/t;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    monitor-enter p0

    .line 12
    :try_start_0
    iget-object p1, p0, Li6/t;->c:LNj/r0;

    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    invoke-interface {p1, v0}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    sget-object p1, LNj/k0;->a:LNj/k0;

    .line 21
    .line 22
    sget-object v1, LNj/Y;->a:LXj/c;

    .line 23
    .line 24
    sget-object v1, LUj/q;->a:LOj/e;

    .line 25
    .line 26
    invoke-virtual {v1}, LOj/e;->z0()LOj/e;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    new-instance v2, Li6/s;

    .line 31
    .line 32
    invoke-direct {v2, p0, v0}, Li6/s;-><init>(Li6/t;Lkotlin/coroutines/Continuation;)V

    .line 33
    .line 34
    .line 35
    const/4 v3, 0x2

    .line 36
    invoke-static {p1, v1, v0, v2, v3}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    iput-object p1, p0, Li6/t;->c:LNj/r0;

    .line 41
    .line 42
    iput-object v0, p0, Li6/t;->b:Li6/q;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 43
    .line 44
    monitor-exit p0

    .line 45
    return-void

    .line 46
    :catchall_0
    move-exception p1

    .line 47
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 48
    throw p1
.end method

.method public final start()V
    .locals 5

    .line 1
    iget-object v0, p0, Li6/r;->d:Landroidx/lifecycle/u;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Landroidx/lifecycle/u;->a(Landroidx/lifecycle/B;)V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Li6/r;->c:Lk6/b;

    .line 7
    .line 8
    instance-of v2, v1, Landroidx/lifecycle/B;

    .line 9
    .line 10
    if-eqz v2, :cond_0

    .line 11
    .line 12
    move-object v2, v1

    .line 13
    check-cast v2, Landroidx/lifecycle/B;

    .line 14
    .line 15
    invoke-virtual {v0, v2}, Landroidx/lifecycle/u;->d(Landroidx/lifecycle/B;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v2}, Landroidx/lifecycle/u;->a(Landroidx/lifecycle/B;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    invoke-interface {v1}, Lk6/b;->getView()Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-static {v0}, Ln6/g;->c(Landroid/view/View;)Li6/t;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    iget-object v1, v0, Li6/t;->d:Li6/r;

    .line 30
    .line 31
    if-eqz v1, :cond_2

    .line 32
    .line 33
    iget-object v2, v1, Li6/r;->e:LNj/r0;

    .line 34
    .line 35
    const/4 v3, 0x0

    .line 36
    invoke-interface {v2, v3}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 37
    .line 38
    .line 39
    iget-object v2, v1, Li6/r;->c:Lk6/b;

    .line 40
    .line 41
    instance-of v3, v2, Landroidx/lifecycle/B;

    .line 42
    .line 43
    iget-object v4, v1, Li6/r;->d:Landroidx/lifecycle/u;

    .line 44
    .line 45
    if-eqz v3, :cond_1

    .line 46
    .line 47
    check-cast v2, Landroidx/lifecycle/B;

    .line 48
    .line 49
    invoke-virtual {v4, v2}, Landroidx/lifecycle/u;->d(Landroidx/lifecycle/B;)V

    .line 50
    .line 51
    .line 52
    :cond_1
    invoke-virtual {v4, v1}, Landroidx/lifecycle/u;->d(Landroidx/lifecycle/B;)V

    .line 53
    .line 54
    .line 55
    :cond_2
    iput-object p0, v0, Li6/t;->d:Li6/r;

    .line 56
    .line 57
    return-void
.end method
