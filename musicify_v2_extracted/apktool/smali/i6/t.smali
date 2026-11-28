.class public final Li6/t;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnAttachStateChangeListener;


# instance fields
.field public final a:Landroid/view/View;

.field public b:Li6/q;

.field public c:LNj/r0;

.field public d:Li6/r;

.field public e:Z


# direct methods
.method public constructor <init>(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Li6/t;->a:Landroid/view/View;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final declared-synchronized a(LNj/O;)Li6/q;
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Li6/t;->b:Li6/q;

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    sget-object v1, Ln6/g;->a:[Landroid/graphics/Bitmap$Config;

    .line 7
    .line 8
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_0

    .line 21
    .line 22
    iget-boolean v1, p0, Li6/t;->e:Z

    .line 23
    .line 24
    if-eqz v1, :cond_0

    .line 25
    .line 26
    const/4 p1, 0x0

    .line 27
    iput-boolean p1, p0, Li6/t;->e:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    .line 29
    monitor-exit p0

    .line 30
    return-object v0

    .line 31
    :catchall_0
    move-exception p1

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    :try_start_1
    iget-object v0, p0, Li6/t;->c:LNj/r0;

    .line 34
    .line 35
    const/4 v1, 0x0

    .line 36
    if-eqz v0, :cond_1

    .line 37
    .line 38
    invoke-interface {v0, v1}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 39
    .line 40
    .line 41
    :cond_1
    iput-object v1, p0, Li6/t;->c:LNj/r0;

    .line 42
    .line 43
    new-instance v0, Li6/q;

    .line 44
    .line 45
    iget-object v1, p0, Li6/t;->a:Landroid/view/View;

    .line 46
    .line 47
    invoke-direct {v0, v1, p1}, Li6/q;-><init>(Landroid/view/View;LNj/O;)V

    .line 48
    .line 49
    .line 50
    iput-object v0, p0, Li6/t;->b:Li6/q;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 51
    .line 52
    monitor-exit p0

    .line 53
    return-object v0

    .line 54
    :goto_0
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 55
    throw p1
.end method

.method public final onViewAttachedToWindow(Landroid/view/View;)V
    .locals 3

    .line 1
    iget-object p1, p0, Li6/t;->d:Li6/r;

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Li6/t;->e:Z

    .line 8
    .line 9
    iget-object p0, p1, Li6/r;->a:LX5/n;

    .line 10
    .line 11
    new-instance v0, LX5/i;

    .line 12
    .line 13
    iget-object p1, p1, Li6/r;->b:Li6/g;

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-direct {v0, p0, p1, v1}, LX5/i;-><init>(LX5/n;Li6/g;Lkotlin/coroutines/Continuation;)V

    .line 17
    .line 18
    .line 19
    const/4 v2, 0x3

    .line 20
    iget-object p0, p0, LX5/n;->f:LUj/d;

    .line 21
    .line 22
    invoke-static {p0, v1, v1, v0, v2}, LNj/g;->a(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/O;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    iget-object p1, p1, Li6/g;->c:Lk6/a;

    .line 27
    .line 28
    instance-of v0, p1, Lk6/b;

    .line 29
    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    check-cast p1, Lk6/b;

    .line 33
    .line 34
    invoke-interface {p1}, Lk6/b;->getView()Landroid/view/View;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-static {p1}, Ln6/g;->c(Landroid/view/View;)Li6/t;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-virtual {p1, p0}, Li6/t;->a(LNj/O;)Li6/q;

    .line 43
    .line 44
    .line 45
    :cond_1
    return-void
.end method

.method public final onViewDetachedFromWindow(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object p0, p0, Li6/t;->d:Li6/r;

    .line 2
    .line 3
    if-eqz p0, :cond_1

    .line 4
    .line 5
    iget-object p1, p0, Li6/r;->e:LNj/r0;

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-interface {p1, v0}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Li6/r;->c:Lk6/b;

    .line 12
    .line 13
    instance-of v0, p1, Landroidx/lifecycle/B;

    .line 14
    .line 15
    iget-object v1, p0, Li6/r;->d:Landroidx/lifecycle/u;

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    check-cast p1, Landroidx/lifecycle/B;

    .line 20
    .line 21
    invoke-virtual {v1, p1}, Landroidx/lifecycle/u;->d(Landroidx/lifecycle/B;)V

    .line 22
    .line 23
    .line 24
    :cond_0
    invoke-virtual {v1, p0}, Landroidx/lifecycle/u;->d(Landroidx/lifecycle/B;)V

    .line 25
    .line 26
    .line 27
    :cond_1
    return-void
.end method
