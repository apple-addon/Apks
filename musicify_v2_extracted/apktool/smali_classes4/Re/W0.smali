.class public final synthetic LRe/W0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public synthetic a:LRe/V0;

.field public synthetic b:LRe/k4;

.field public synthetic c:Landroid/os/Bundle;

.field public synthetic d:LRe/V;

.field public synthetic e:Ljava/lang/String;


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, LRe/W0;->d:LRe/V;

    .line 2
    .line 3
    iget-object v1, p0, LRe/W0;->a:LRe/V0;

    .line 4
    .line 5
    iget-object v2, v1, LRe/V0;->f:LRe/c4;

    .line 6
    .line 7
    invoke-virtual {v2}, LRe/c4;->i0()V

    .line 8
    .line 9
    .line 10
    iget-object v2, p0, LRe/W0;->b:LRe/k4;

    .line 11
    .line 12
    iget-object v3, p0, LRe/W0;->c:Landroid/os/Bundle;

    .line 13
    .line 14
    iget-object v1, v1, LRe/V0;->f:LRe/c4;

    .line 15
    .line 16
    invoke-virtual {v1, v2, v3}, LRe/c4;->o(LRe/k4;Landroid/os/Bundle;)Ljava/util/List;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    :try_start_0
    invoke-interface {v0, v2}, LRe/V;->H2(Ljava/util/List;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :catch_0
    move-exception v0

    .line 25
    invoke-virtual {v1}, LRe/c4;->j()LRe/m0;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    iget-object v1, v1, LRe/m0;->f:LRe/o0;

    .line 30
    .line 31
    iget-object p0, p0, LRe/W0;->e:Ljava/lang/String;

    .line 32
    .line 33
    const-string v2, "Failed to return trigger URIs for app"

    .line 34
    .line 35
    invoke-virtual {v1, v2, p0, v0}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method
