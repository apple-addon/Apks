.class public final synthetic LRe/P2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public synthetic a:LRe/K2;

.field public synthetic b:LRe/k4;

.field public synthetic c:LRe/g;


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, LRe/P2;->b:LRe/k4;

    .line 2
    .line 3
    iget-object v1, p0, LRe/P2;->c:LRe/g;

    .line 4
    .line 5
    iget-object p0, p0, LRe/P2;->a:LRe/K2;

    .line 6
    .line 7
    iget-object v2, p0, LRe/K2;->d:LRe/U;

    .line 8
    .line 9
    if-nez v2, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    const-string v0, "[sgtm] Discarding data. Failed to update batch upload status."

    .line 16
    .line 17
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 18
    .line 19
    invoke-virtual {p0, v0}, LRe/o0;->b(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    :try_start_0
    invoke-interface {v2, v0, v1}, LRe/U;->J(LRe/k4;LRe/g;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0}, LRe/K2;->A()V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :catch_0
    move-exception v0

    .line 31
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    iget-wide v1, v1, LRe/g;->a:J

    .line 36
    .line 37
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 42
    .line 43
    const-string v2, "[sgtm] Failed to update batch upload status, rowId, exception"

    .line 44
    .line 45
    invoke-virtual {p0, v2, v1, v0}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    return-void
.end method
