.class public final synthetic LRe/L1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public synthetic a:LRe/I1;

.field public synthetic b:Ljava/util/concurrent/atomic/AtomicReference;


# virtual methods
.method public final run()V
    .locals 6

    .line 1
    iget-object v0, p0, LRe/L1;->a:LRe/I1;

    .line 2
    .line 3
    invoke-virtual {v0}, LRe/u1;->d()LRe/x0;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    iget-object v1, v1, LRe/x0;->L:LRe/z0;

    .line 8
    .line 9
    invoke-virtual {v1}, LRe/z0;->a()Landroid/os/Bundle;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    iget-object v0, v0, LRe/u1;->a:LRe/R0;

    .line 14
    .line 15
    invoke-static {v0}, LJ3/j;->d(LRe/R0;)LRe/K2;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const/4 v2, 0x0

    .line 20
    invoke-virtual {v0, v2}, LRe/K2;->B(Z)LRe/k4;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    iget-object v3, v0, LRe/u1;->a:LRe/R0;

    .line 25
    .line 26
    iget-object v3, v3, LRe/R0;->g:LRe/j;

    .line 27
    .line 28
    sget-object v4, LRe/I;->i1:LRe/S;

    .line 29
    .line 30
    const/4 v5, 0x0

    .line 31
    invoke-virtual {v3, v5, v4}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 32
    .line 33
    .line 34
    move-result v3

    .line 35
    iget-object p0, p0, LRe/L1;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 36
    .line 37
    if-eqz v3, :cond_0

    .line 38
    .line 39
    new-instance v3, LRe/O2;

    .line 40
    .line 41
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 42
    .line 43
    .line 44
    iput-object v0, v3, LRe/O2;->a:LRe/K2;

    .line 45
    .line 46
    iput-object p0, v3, LRe/O2;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 47
    .line 48
    iput-object v2, v3, LRe/O2;->c:LRe/k4;

    .line 49
    .line 50
    iput-object v1, v3, LRe/O2;->d:Landroid/os/Bundle;

    .line 51
    .line 52
    invoke-virtual {v0, v3}, LRe/K2;->t(Ljava/lang/Runnable;)V

    .line 53
    .line 54
    .line 55
    return-void

    .line 56
    :cond_0
    new-instance v3, LRe/T2;

    .line 57
    .line 58
    invoke-direct {v3, v0, p0, v2, v1}, LRe/T2;-><init>(LRe/K2;Ljava/util/concurrent/atomic/AtomicReference;LRe/k4;Landroid/os/Bundle;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v0, v3}, LRe/K2;->t(Ljava/lang/Runnable;)V

    .line 62
    .line 63
    .line 64
    return-void
.end method
