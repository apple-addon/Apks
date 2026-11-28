.class public final synthetic LRe/N2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public synthetic a:LRe/K2;


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object p0, p0, LRe/N2;->a:LRe/K2;

    .line 2
    .line 3
    iget-object v0, p0, LRe/K2;->d:LRe/U;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    const-string v0, "Failed to send storage consent settings to service"

    .line 12
    .line 13
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 14
    .line 15
    invoke-virtual {p0, v0}, LRe/o0;->b(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    const/4 v1, 0x0

    .line 20
    :try_start_0
    invoke-virtual {p0, v1}, LRe/K2;->B(Z)LRe/k4;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-interface {v0, v1}, LRe/U;->K2(LRe/k4;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0}, LRe/K2;->A()V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :catch_0
    move-exception v0

    .line 32
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    const-string v1, "Failed to send storage consent settings to the service"

    .line 37
    .line 38
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 39
    .line 40
    invoke-virtual {p0, v0, v1}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    return-void
.end method
