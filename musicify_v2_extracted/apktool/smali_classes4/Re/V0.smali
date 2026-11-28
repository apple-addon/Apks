.class public final LRe/V0;
.super LRe/T;
.source "MusicApp"


# instance fields
.field public final f:LRe/c4;

.field public g:Ljava/lang/Boolean;

.field public h:Ljava/lang/String;


# direct methods
.method public constructor <init>(LRe/c4;)V
    .locals 1

    .line 1
    const-string v0, "com.google.android.gms.measurement.internal.IMeasurementService"

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/google/android/gms/internal/measurement/V;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lne/m;->h(Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LRe/V0;->f:LRe/c4;

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    iput-object p1, p0, LRe/V0;->h:Ljava/lang/String;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final A(Ljava/lang/Runnable;)V
    .locals 1

    .line 1
    iget-object p0, p0, LRe/V0;->f:LRe/c4;

    .line 2
    .line 3
    invoke-virtual {p0}, LRe/c4;->k()LRe/O0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, LRe/O0;->t()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-interface {p1}, Ljava/lang/Runnable;->run()V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    invoke-virtual {p0}, LRe/c4;->k()LRe/O0;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    invoke-virtual {p0, p1}, LRe/O0;->s(Ljava/lang/Runnable;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final B0(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 7

    .line 1
    new-instance v0, LRe/e1;

    .line 2
    .line 3
    move-object v1, p0

    .line 4
    move-wide v5, p1

    .line 5
    move-object v4, p3

    .line 6
    move-object v2, p4

    .line 7
    move-object v3, p5

    .line 8
    invoke-direct/range {v0 .. v6}, LRe/e1;-><init>(LRe/V0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v1, v0}, LRe/V0;->N3(Ljava/lang/Runnable;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final C(LRe/k4;Landroid/os/Bundle;)Ljava/util/List;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LRe/k4;",
            "Landroid/os/Bundle;",
            ")",
            "Ljava/util/List<",
            "LRe/O3;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LRe/V0;->M3(LRe/k4;)V

    .line 2
    iget-object v0, p1, LRe/k4;->a:Ljava/lang/String;

    invoke-static {v0}, Lne/m;->h(Ljava/lang/Object;)V

    .line 3
    iget-object v1, p0, LRe/V0;->f:LRe/c4;

    invoke-virtual {v1}, LRe/c4;->Y()LRe/j;

    move-result-object v2

    sget-object v3, LRe/I;->h1:LRe/S;

    const/4 v4, 0x0

    .line 4
    invoke-virtual {v2, v4, v3}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    move-result v2

    .line 5
    const-string v3, "Failed to get trigger URIs. appId"

    if-eqz v2, :cond_0

    .line 6
    invoke-virtual {v1}, LRe/c4;->k()LRe/O0;

    move-result-object v2

    new-instance v4, LRe/s1;

    invoke-direct {v4, p0, p1, p2}, LRe/s1;-><init>(LRe/V0;LRe/k4;Landroid/os/Bundle;)V

    .line 7
    invoke-virtual {v2, v4}, LRe/O0;->q(Ljava/util/concurrent/Callable;)LRe/P0;

    move-result-object p0

    .line 8
    :try_start_0
    sget-object p1, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    const-wide/16 v4, 0x2710

    invoke-virtual {p0, v4, v5, p1}, Ljava/util/concurrent/FutureTask;->get(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/util/List;
    :try_end_0
    .catch Ljava/util/concurrent/TimeoutException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p0

    :catch_0
    move-exception p0

    .line 9
    invoke-virtual {v1}, LRe/c4;->j()LRe/m0;

    move-result-object p1

    .line 10
    invoke-static {v0}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    move-result-object p2

    .line 11
    iget-object p1, p1, LRe/m0;->f:LRe/o0;

    invoke-virtual {p1, v3, p2, p0}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 12
    sget-object p0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    return-object p0

    .line 13
    :cond_0
    invoke-virtual {v1}, LRe/c4;->k()LRe/O0;

    move-result-object v2

    new-instance v4, LRe/v1;

    invoke-direct {v4, p0, p1, p2}, LRe/v1;-><init>(LRe/V0;LRe/k4;Landroid/os/Bundle;)V

    .line 14
    invoke-virtual {v2, v4}, LRe/O0;->m(Ljava/util/concurrent/Callable;)LRe/P0;

    move-result-object p0

    .line 15
    :try_start_1
    invoke-virtual {p0}, Ljava/util/concurrent/FutureTask;->get()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/util/List;
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_1 .. :try_end_1} :catch_1

    return-object p0

    :catch_1
    move-exception p0

    .line 16
    invoke-virtual {v1}, LRe/c4;->j()LRe/m0;

    move-result-object p1

    .line 17
    invoke-static {v0}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    move-result-object p2

    .line 18
    iget-object p1, p1, LRe/m0;->f:LRe/o0;

    invoke-virtual {p1, v3, p2, p0}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 19
    sget-object p0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    return-object p0
.end method

.method public final C(LRe/k4;Landroid/os/Bundle;)V
    .locals 2

    .line 20
    invoke-virtual {p0, p1}, LRe/V0;->M3(LRe/k4;)V

    .line 21
    iget-object v0, p1, LRe/k4;->a:Ljava/lang/String;

    invoke-static {v0}, Lne/m;->h(Ljava/lang/Object;)V

    .line 22
    new-instance v1, LRe/a1;

    .line 23
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    iput-object p0, v1, LRe/a1;->a:LRe/V0;

    iput-object p2, v1, LRe/a1;->b:Landroid/os/Bundle;

    iput-object v0, v1, LRe/a1;->c:Ljava/lang/String;

    iput-object p1, v1, LRe/a1;->d:LRe/k4;

    .line 24
    invoke-virtual {p0, v1}, LRe/V0;->N3(Ljava/lang/Runnable;)V

    return-void
.end method

.method public final C2(LRe/G;LRe/k4;)V
    .locals 1

    .line 1
    invoke-static {p1}, Lne/m;->h(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p2}, LRe/V0;->M3(LRe/k4;)V

    .line 5
    .line 6
    .line 7
    new-instance v0, LRe/o1;

    .line 8
    .line 9
    invoke-direct {v0, p0, p1, p2}, LRe/o1;-><init>(LRe/V0;LRe/G;LRe/k4;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, v0}, LRe/V0;->N3(Ljava/lang/Runnable;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final E0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "LRe/i;",
            ">;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, p1, v0}, LRe/V0;->j1(Ljava/lang/String;Z)V

    .line 3
    .line 4
    .line 5
    iget-object v0, p0, LRe/V0;->f:LRe/c4;

    .line 6
    .line 7
    invoke-virtual {v0}, LRe/c4;->k()LRe/O0;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    new-instance v2, LRe/k1;

    .line 12
    .line 13
    invoke-direct {v2, p0, p1, p2, p3}, LRe/k1;-><init>(LRe/V0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1, v2}, LRe/O0;->m(Ljava/util/concurrent/Callable;)LRe/P0;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    :try_start_0
    invoke-virtual {p0}, Ljava/util/concurrent/FutureTask;->get()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    check-cast p0, Ljava/util/List;
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    .line 25
    .line 26
    return-object p0

    .line 27
    :catch_0
    move-exception p0

    .line 28
    invoke-virtual {v0}, LRe/c4;->j()LRe/m0;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    const-string p2, "Failed to get conditional user properties as"

    .line 33
    .line 34
    iget-object p1, p1, LRe/m0;->f:LRe/o0;

    .line 35
    .line 36
    invoke-virtual {p1, p0, p2}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    sget-object p0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 40
    .line 41
    return-object p0
.end method

.method public final E3(Ljava/lang/String;Ljava/lang/String;ZLRe/k4;)Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Z",
            "LRe/k4;",
            ")",
            "Ljava/util/List<",
            "LRe/i4;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p4}, LRe/V0;->M3(LRe/k4;)V

    .line 2
    .line 3
    .line 4
    iget-object p4, p4, LRe/k4;->a:Ljava/lang/String;

    .line 5
    .line 6
    invoke-static {p4}, Lne/m;->h(Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, LRe/V0;->f:LRe/c4;

    .line 10
    .line 11
    invoke-virtual {v0}, LRe/c4;->k()LRe/O0;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    new-instance v2, LRe/j1;

    .line 16
    .line 17
    invoke-direct {v2, p0, p4, p1, p2}, LRe/j1;-><init>(LRe/V0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1, v2}, LRe/O0;->m(Ljava/util/concurrent/Callable;)LRe/P0;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    :try_start_0
    invoke-virtual {p0}, Ljava/util/concurrent/FutureTask;->get()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    check-cast p0, Ljava/util/List;

    .line 29
    .line 30
    new-instance p1, Ljava/util/ArrayList;

    .line 31
    .line 32
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 33
    .line 34
    .line 35
    move-result p2

    .line 36
    invoke-direct {p1, p2}, Ljava/util/ArrayList;-><init>(I)V

    .line 37
    .line 38
    .line 39
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 44
    .line 45
    .line 46
    move-result p2

    .line 47
    if-eqz p2, :cond_2

    .line 48
    .line 49
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object p2

    .line 53
    check-cast p2, LRe/l4;

    .line 54
    .line 55
    if-nez p3, :cond_1

    .line 56
    .line 57
    iget-object v1, p2, LRe/l4;->c:Ljava/lang/String;

    .line 58
    .line 59
    invoke-static {v1}, LRe/o4;->m0(Ljava/lang/String;)Z

    .line 60
    .line 61
    .line 62
    move-result v1

    .line 63
    if-nez v1, :cond_0

    .line 64
    .line 65
    goto :goto_1

    .line 66
    :catch_0
    move-exception p0

    .line 67
    goto :goto_2

    .line 68
    :cond_1
    :goto_1
    new-instance v1, LRe/i4;

    .line 69
    .line 70
    invoke-direct {v1, p2}, LRe/i4;-><init>(LRe/l4;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    .line 74
    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_2
    return-object p1

    .line 78
    :goto_2
    invoke-virtual {v0}, LRe/c4;->j()LRe/m0;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    invoke-static {p4}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 83
    .line 84
    .line 85
    move-result-object p2

    .line 86
    iget-object p1, p1, LRe/m0;->f:LRe/o0;

    .line 87
    .line 88
    const-string p3, "Failed to query user properties. appId"

    .line 89
    .line 90
    invoke-virtual {p1, p3, p2, p0}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 91
    .line 92
    .line 93
    sget-object p0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 94
    .line 95
    return-object p0
.end method

.method public final G3(LRe/k4;LRe/U3;LRe/a0;)V
    .locals 4

    .line 1
    iget-object v0, p0, LRe/V0;->f:LRe/c4;

    .line 2
    .line 3
    invoke-virtual {v0}, LRe/c4;->Y()LRe/j;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    sget-object v2, LRe/I;->O0:LRe/S;

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    invoke-virtual {v1, v3, v2}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-nez v1, :cond_0

    .line 15
    .line 16
    :try_start_0
    new-instance p0, LRe/W3;

    .line 17
    .line 18
    sget-object p1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 19
    .line 20
    invoke-direct {p0, p1}, LRe/W3;-><init>(Ljava/util/List;)V

    .line 21
    .line 22
    .line 23
    invoke-interface {p3, p0}, LRe/a0;->r1(LRe/W3;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0}, LRe/c4;->j()LRe/m0;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    iget-object p0, p0, LRe/m0;->H:LRe/o0;

    .line 31
    .line 32
    const-string p1, "[sgtm] Client upload is not enabled on the service side."

    .line 33
    .line 34
    invoke-virtual {p0, p1}, LRe/o0;->b(Ljava/lang/String;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :catch_0
    move-exception p0

    .line 39
    invoke-virtual {v0}, LRe/c4;->j()LRe/m0;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    const-string p2, "[sgtm] UploadBatchesCallback failed."

    .line 44
    .line 45
    iget-object p1, p1, LRe/m0;->j:LRe/o0;

    .line 46
    .line 47
    invoke-virtual {p1, p0, p2}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :cond_0
    invoke-virtual {p0, p1}, LRe/V0;->M3(LRe/k4;)V

    .line 52
    .line 53
    .line 54
    iget-object p1, p1, LRe/k4;->a:Ljava/lang/String;

    .line 55
    .line 56
    invoke-static {p1}, Lne/m;->h(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v0}, LRe/c4;->k()LRe/O0;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    new-instance v1, LRe/Y0;

    .line 64
    .line 65
    invoke-direct {v1}, LRe/Y0;-><init>()V

    .line 66
    .line 67
    .line 68
    iput-object p0, v1, LRe/Y0;->c:Ljava/lang/Object;

    .line 69
    .line 70
    iput-object p1, v1, LRe/Y0;->b:Ljava/lang/String;

    .line 71
    .line 72
    iput-object p2, v1, LRe/Y0;->d:Landroid/os/Parcelable;

    .line 73
    .line 74
    iput-object p3, v1, LRe/Y0;->e:Ljava/lang/Object;

    .line 75
    .line 76
    invoke-virtual {v0, v1}, LRe/O0;->r(Ljava/lang/Runnable;)V

    .line 77
    .line 78
    .line 79
    return-void
.end method

.method public final J(LRe/k4;LRe/g;)V
    .locals 3

    .line 1
    iget-object v0, p0, LRe/V0;->f:LRe/c4;

    .line 2
    .line 3
    invoke-virtual {v0}, LRe/c4;->Y()LRe/j;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, LRe/I;->O0:LRe/S;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-virtual {v0, v2, v1}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    invoke-virtual {p0, p1}, LRe/V0;->M3(LRe/k4;)V

    .line 18
    .line 19
    .line 20
    new-instance v0, LRe/U0;

    .line 21
    .line 22
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 23
    .line 24
    .line 25
    iput-object p0, v0, LRe/U0;->a:LRe/V0;

    .line 26
    .line 27
    iput-object p1, v0, LRe/U0;->b:LRe/k4;

    .line 28
    .line 29
    iput-object p2, v0, LRe/U0;->c:LRe/g;

    .line 30
    .line 31
    invoke-virtual {p0, v0}, LRe/V0;->N3(Ljava/lang/Runnable;)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public final J3(Ljava/lang/String;Ljava/lang/String;LRe/k4;)Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "LRe/k4;",
            ")",
            "Ljava/util/List<",
            "LRe/i;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p3}, LRe/V0;->M3(LRe/k4;)V

    .line 2
    .line 3
    .line 4
    iget-object p3, p3, LRe/k4;->a:Ljava/lang/String;

    .line 5
    .line 6
    invoke-static {p3}, Lne/m;->h(Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, LRe/V0;->f:LRe/c4;

    .line 10
    .line 11
    invoke-virtual {v0}, LRe/c4;->k()LRe/O0;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    new-instance v2, LRe/l1;

    .line 16
    .line 17
    invoke-direct {v2, p0, p3, p1, p2}, LRe/l1;-><init>(LRe/V0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1, v2}, LRe/O0;->m(Ljava/util/concurrent/Callable;)LRe/P0;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    :try_start_0
    invoke-virtual {p0}, Ljava/util/concurrent/FutureTask;->get()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    check-cast p0, Ljava/util/List;
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    .line 29
    .line 30
    return-object p0

    .line 31
    :catch_0
    move-exception p0

    .line 32
    invoke-virtual {v0}, LRe/c4;->j()LRe/m0;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    const-string p2, "Failed to get conditional user properties"

    .line 37
    .line 38
    iget-object p1, p1, LRe/m0;->f:LRe/o0;

    .line 39
    .line 40
    invoke-virtual {p1, p0, p2}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    sget-object p0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 44
    .line 45
    return-object p0
.end method

.method public final K2(LRe/k4;)V
    .locals 1

    .line 1
    iget-object v0, p1, LRe/k4;->a:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {v0}, Lne/m;->e(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p1, LRe/k4;->W:Ljava/lang/String;

    .line 7
    .line 8
    invoke-static {v0}, Lne/m;->h(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, LO5/a;

    .line 12
    .line 13
    invoke-direct {v0}, LO5/a;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object p0, v0, LO5/a;->b:Ljava/lang/Object;

    .line 17
    .line 18
    iput-object p1, v0, LO5/a;->c:Ljava/lang/Object;

    .line 19
    .line 20
    invoke-virtual {p0, v0}, LRe/V0;->A(Ljava/lang/Runnable;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public final K3(LRe/k4;)V
    .locals 2

    .line 1
    iget-object v0, p1, LRe/k4;->a:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {v0}, Lne/m;->e(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p1, LRe/k4;->a:Ljava/lang/String;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-virtual {p0, v0, v1}, LRe/V0;->j1(Ljava/lang/String;Z)V

    .line 10
    .line 11
    .line 12
    new-instance v0, LRe/m1;

    .line 13
    .line 14
    invoke-direct {v0, p0, p1}, LRe/m1;-><init>(LRe/V0;LRe/k4;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0, v0}, LRe/V0;->N3(Ljava/lang/Runnable;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final L0(LRe/k4;)LRe/m;
    .locals 4

    .line 1
    invoke-virtual {p0, p1}, LRe/V0;->M3(LRe/k4;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p1, LRe/k4;->a:Ljava/lang/String;

    .line 5
    .line 6
    invoke-static {v0}, Lne/m;->e(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    iget-object v1, p0, LRe/V0;->f:LRe/c4;

    .line 10
    .line 11
    invoke-virtual {v1}, LRe/c4;->k()LRe/O0;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    new-instance v3, LRe/p1;

    .line 16
    .line 17
    invoke-direct {v3, p0, p1}, LRe/p1;-><init>(LRe/V0;LRe/k4;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v2, v3}, LRe/O0;->q(Ljava/util/concurrent/Callable;)LRe/P0;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    :try_start_0
    sget-object p1, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 25
    .line 26
    const-wide/16 v2, 0x2710

    .line 27
    .line 28
    invoke-virtual {p0, v2, v3, p1}, Ljava/util/concurrent/FutureTask;->get(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    check-cast p0, LRe/m;
    :try_end_0
    .catch Ljava/util/concurrent/TimeoutException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    .line 33
    .line 34
    return-object p0

    .line 35
    :catch_0
    move-exception p0

    .line 36
    invoke-virtual {v1}, LRe/c4;->j()LRe/m0;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-static {v0}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    iget-object p1, p1, LRe/m0;->f:LRe/o0;

    .line 45
    .line 46
    const-string v1, "Failed to get consent. appId"

    .line 47
    .line 48
    invoke-virtual {p1, v1, v0, p0}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    new-instance p0, LRe/m;

    .line 52
    .line 53
    const/4 p1, 0x0

    .line 54
    invoke-direct {p0, p1}, LRe/m;-><init>(Landroid/os/Bundle;)V

    .line 55
    .line 56
    .line 57
    return-object p0
.end method

.method public final M0(LRe/i4;LRe/k4;)V
    .locals 1

    .line 1
    invoke-static {p1}, Lne/m;->h(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p2}, LRe/V0;->M3(LRe/k4;)V

    .line 5
    .line 6
    .line 7
    new-instance v0, LRe/t1;

    .line 8
    .line 9
    invoke-direct {v0, p0, p1, p2}, LRe/t1;-><init>(LRe/V0;LRe/i4;LRe/k4;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, v0}, LRe/V0;->N3(Ljava/lang/Runnable;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final M3(LRe/k4;)V
    .locals 2

    .line 1
    invoke-static {p1}, Lne/m;->h(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p1, LRe/k4;->a:Ljava/lang/String;

    .line 5
    .line 6
    invoke-static {v0}, Lne/m;->e(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-virtual {p0, v0, v1}, LRe/V0;->j1(Ljava/lang/String;Z)V

    .line 11
    .line 12
    .line 13
    iget-object p0, p0, LRe/V0;->f:LRe/c4;

    .line 14
    .line 15
    invoke-virtual {p0}, LRe/c4;->h0()LRe/o4;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    iget-object v0, p1, LRe/k4;->b:Ljava/lang/String;

    .line 20
    .line 21
    iget-object p1, p1, LRe/k4;->M:Ljava/lang/String;

    .line 22
    .line 23
    invoke-virtual {p0, v0, p1}, LRe/o4;->U(Ljava/lang/String;Ljava/lang/String;)Z

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final N3(Ljava/lang/Runnable;)V
    .locals 1

    .line 1
    iget-object p0, p0, LRe/V0;->f:LRe/c4;

    .line 2
    .line 3
    invoke-virtual {p0}, LRe/c4;->k()LRe/O0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, LRe/O0;->t()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-interface {p1}, Ljava/lang/Runnable;->run()V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    invoke-virtual {p0}, LRe/c4;->k()LRe/O0;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    invoke-virtual {p0, p1}, LRe/O0;->r(Ljava/lang/Runnable;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final O3(LRe/G;LRe/k4;)V
    .locals 0

    .line 1
    iget-object p0, p0, LRe/V0;->f:LRe/c4;

    .line 2
    .line 3
    invoke-virtual {p0}, LRe/c4;->i0()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1, p2}, LRe/c4;->q(LRe/G;LRe/k4;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final Q(LRe/k4;)V
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, LRe/V0;->M3(LRe/k4;)V

    .line 2
    .line 3
    .line 4
    new-instance v0, LRe/b1;

    .line 5
    .line 6
    invoke-direct {v0, p0, p1}, LRe/b1;-><init>(LRe/V0;LRe/k4;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0, v0}, LRe/V0;->N3(Ljava/lang/Runnable;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final V2(LRe/k4;)V
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, LRe/V0;->M3(LRe/k4;)V

    .line 2
    .line 3
    .line 4
    new-instance v0, LRe/Z0;

    .line 5
    .line 6
    invoke-direct {v0, p0, p1}, LRe/Z0;-><init>(LRe/V0;LRe/k4;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0, v0}, LRe/V0;->N3(Ljava/lang/Runnable;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final b0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Z)",
            "Ljava/util/List<",
            "LRe/i4;",
            ">;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, p1, v0}, LRe/V0;->j1(Ljava/lang/String;Z)V

    .line 3
    .line 4
    .line 5
    iget-object v0, p0, LRe/V0;->f:LRe/c4;

    .line 6
    .line 7
    invoke-virtual {v0}, LRe/c4;->k()LRe/O0;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    new-instance v2, LRe/i1;

    .line 12
    .line 13
    invoke-direct {v2, p0, p1, p2, p3}, LRe/i1;-><init>(LRe/V0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1, v2}, LRe/O0;->m(Ljava/util/concurrent/Callable;)LRe/P0;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    :try_start_0
    invoke-virtual {p0}, Ljava/util/concurrent/FutureTask;->get()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    check-cast p0, Ljava/util/List;

    .line 25
    .line 26
    new-instance p2, Ljava/util/ArrayList;

    .line 27
    .line 28
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 29
    .line 30
    .line 31
    move-result p3

    .line 32
    invoke-direct {p2, p3}, Ljava/util/ArrayList;-><init>(I)V

    .line 33
    .line 34
    .line 35
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 40
    .line 41
    .line 42
    move-result p3

    .line 43
    if-eqz p3, :cond_2

    .line 44
    .line 45
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object p3

    .line 49
    check-cast p3, LRe/l4;

    .line 50
    .line 51
    if-nez p4, :cond_1

    .line 52
    .line 53
    iget-object v1, p3, LRe/l4;->c:Ljava/lang/String;

    .line 54
    .line 55
    invoke-static {v1}, LRe/o4;->m0(Ljava/lang/String;)Z

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    if-nez v1, :cond_0

    .line 60
    .line 61
    goto :goto_1

    .line 62
    :catch_0
    move-exception p0

    .line 63
    goto :goto_2

    .line 64
    :cond_1
    :goto_1
    new-instance v1, LRe/i4;

    .line 65
    .line 66
    invoke-direct {v1, p3}, LRe/i4;-><init>(LRe/l4;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    .line 70
    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_2
    return-object p2

    .line 74
    :goto_2
    invoke-virtual {v0}, LRe/c4;->j()LRe/m0;

    .line 75
    .line 76
    .line 77
    move-result-object p2

    .line 78
    invoke-static {p1}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    iget-object p2, p2, LRe/m0;->f:LRe/o0;

    .line 83
    .line 84
    const-string p3, "Failed to get user properties as. appId"

    .line 85
    .line 86
    invoke-virtual {p2, p3, p1, p0}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    sget-object p0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 90
    .line 91
    return-object p0
.end method

.method public final j1(Ljava/lang/String;Z)V
    .locals 4

    .line 1
    const-string v0, "Unknown calling package name \'"

    .line 2
    .line 3
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    iget-object v2, p0, LRe/V0;->f:LRe/c4;

    .line 8
    .line 9
    if-nez v1, :cond_7

    .line 10
    .line 11
    if-eqz p2, :cond_3

    .line 12
    .line 13
    :try_start_0
    iget-object p2, p0, LRe/V0;->g:Ljava/lang/Boolean;

    .line 14
    .line 15
    if-nez p2, :cond_2

    .line 16
    .line 17
    const-string p2, "com.google.android.gms"

    .line 18
    .line 19
    iget-object v1, p0, LRe/V0;->h:Ljava/lang/String;

    .line 20
    .line 21
    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result p2

    .line 25
    if-nez p2, :cond_1

    .line 26
    .line 27
    iget-object p2, v2, LRe/c4;->x:LRe/R0;

    .line 28
    .line 29
    iget-object p2, p2, LRe/R0;->a:Landroid/content/Context;

    .line 30
    .line 31
    invoke-static {}, Landroid/os/Binder;->getCallingUid()I

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    invoke-static {p2, v1}, Lse/h;->a(Landroid/content/Context;I)Z

    .line 36
    .line 37
    .line 38
    move-result p2

    .line 39
    if-nez p2, :cond_1

    .line 40
    .line 41
    iget-object p2, v2, LRe/c4;->x:LRe/R0;

    .line 42
    .line 43
    iget-object p2, p2, LRe/R0;->a:Landroid/content/Context;

    .line 44
    .line 45
    invoke-static {p2}, Lje/j;->a(Landroid/content/Context;)Lje/j;

    .line 46
    .line 47
    .line 48
    move-result-object p2

    .line 49
    invoke-static {}, Landroid/os/Binder;->getCallingUid()I

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    invoke-virtual {p2, v1}, Lje/j;->b(I)Z

    .line 54
    .line 55
    .line 56
    move-result p2

    .line 57
    if-eqz p2, :cond_0

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_0
    const/4 p2, 0x0

    .line 61
    goto :goto_1

    .line 62
    :catch_0
    move-exception p0

    .line 63
    goto :goto_2

    .line 64
    :cond_1
    :goto_0
    const/4 p2, 0x1

    .line 65
    :goto_1
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 66
    .line 67
    .line 68
    move-result-object p2

    .line 69
    iput-object p2, p0, LRe/V0;->g:Ljava/lang/Boolean;

    .line 70
    .line 71
    :cond_2
    iget-object p2, p0, LRe/V0;->g:Ljava/lang/Boolean;

    .line 72
    .line 73
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 74
    .line 75
    .line 76
    move-result p2

    .line 77
    if-nez p2, :cond_5

    .line 78
    .line 79
    :cond_3
    iget-object p2, p0, LRe/V0;->h:Ljava/lang/String;

    .line 80
    .line 81
    if-nez p2, :cond_4

    .line 82
    .line 83
    iget-object p2, v2, LRe/c4;->x:LRe/R0;

    .line 84
    .line 85
    iget-object p2, p2, LRe/R0;->a:Landroid/content/Context;

    .line 86
    .line 87
    invoke-static {}, Landroid/os/Binder;->getCallingUid()I

    .line 88
    .line 89
    .line 90
    move-result v1

    .line 91
    sget-object v3, Lje/i;->a:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 92
    .line 93
    invoke-static {v1, p2, p1}, Lse/h;->b(ILandroid/content/Context;Ljava/lang/String;)Z

    .line 94
    .line 95
    .line 96
    move-result p2

    .line 97
    if-eqz p2, :cond_4

    .line 98
    .line 99
    iput-object p1, p0, LRe/V0;->h:Ljava/lang/String;

    .line 100
    .line 101
    :cond_4
    iget-object p0, p0, LRe/V0;->h:Ljava/lang/String;

    .line 102
    .line 103
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    move-result p0

    .line 107
    if-eqz p0, :cond_6

    .line 108
    .line 109
    :cond_5
    return-void

    .line 110
    :cond_6
    new-instance p0, Ljava/lang/SecurityException;

    .line 111
    .line 112
    new-instance p2, Ljava/lang/StringBuilder;

    .line 113
    .line 114
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    const-string v0, "\'."

    .line 121
    .line 122
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 123
    .line 124
    .line 125
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object p2

    .line 129
    invoke-direct {p0, p2}, Ljava/lang/SecurityException;-><init>(Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    throw p0
    :try_end_0
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_0

    .line 133
    :goto_2
    invoke-virtual {v2}, LRe/c4;->j()LRe/m0;

    .line 134
    .line 135
    .line 136
    move-result-object p2

    .line 137
    invoke-static {p1}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    iget-object p2, p2, LRe/m0;->f:LRe/o0;

    .line 142
    .line 143
    const-string v0, "Measurement Service called with invalid calling package. appId"

    .line 144
    .line 145
    invoke-virtual {p2, p1, v0}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    throw p0

    .line 149
    :cond_7
    invoke-virtual {v2}, LRe/c4;->j()LRe/m0;

    .line 150
    .line 151
    .line 152
    move-result-object p0

    .line 153
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 154
    .line 155
    const-string p1, "Measurement Service called without app package"

    .line 156
    .line 157
    invoke-virtual {p0, p1}, LRe/o0;->b(Ljava/lang/String;)V

    .line 158
    .line 159
    .line 160
    new-instance p0, Ljava/lang/SecurityException;

    .line 161
    .line 162
    invoke-direct {p0, p1}, Ljava/lang/SecurityException;-><init>(Ljava/lang/String;)V

    .line 163
    .line 164
    .line 165
    throw p0
.end method

.method public final k3(LRe/k4;)V
    .locals 1

    .line 1
    iget-object v0, p1, LRe/k4;->a:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {v0}, Lne/m;->e(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p1, LRe/k4;->W:Ljava/lang/String;

    .line 7
    .line 8
    invoke-static {v0}, Lne/m;->h(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, LRe/X0;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object p0, v0, LRe/X0;->a:LRe/V0;

    .line 17
    .line 18
    iput-object p1, v0, LRe/X0;->b:LRe/k4;

    .line 19
    .line 20
    invoke-virtual {p0, v0}, LRe/V0;->A(Ljava/lang/Runnable;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public final l0(LRe/k4;)V
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, LRe/V0;->M3(LRe/k4;)V

    .line 2
    .line 3
    .line 4
    new-instance v0, LRe/f1;

    .line 5
    .line 6
    invoke-direct {v0, p0, p1}, LRe/f1;-><init>(LRe/V0;LRe/k4;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0, v0}, LRe/V0;->N3(Ljava/lang/Runnable;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final m3(LRe/G;Ljava/lang/String;)[B
    .locals 11

    .line 1
    invoke-static {p2}, Lne/m;->e(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Lne/m;->h(Ljava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    invoke-virtual {p0, p2, v0}, LRe/V0;->j1(Ljava/lang/String;Z)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LRe/V0;->f:LRe/c4;

    .line 12
    .line 13
    invoke-virtual {v0}, LRe/c4;->j()LRe/m0;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    iget-object v2, v0, LRe/c4;->x:LRe/R0;

    .line 18
    .line 19
    iget-object v3, v2, LRe/R0;->y:LRe/f0;

    .line 20
    .line 21
    iget-object v4, p1, LRe/G;->a:Ljava/lang/String;

    .line 22
    .line 23
    invoke-virtual {v3, v4}, LRe/f0;->c(Ljava/lang/String;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    iget-object v1, v1, LRe/m0;->y:LRe/o0;

    .line 28
    .line 29
    const-string v5, "Log and bundle. event"

    .line 30
    .line 31
    invoke-virtual {v1, v3, v5}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0}, LRe/c4;->b()Lse/a;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 39
    .line 40
    .line 41
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 42
    .line 43
    .line 44
    move-result-wide v5

    .line 45
    const-wide/32 v7, 0xf4240

    .line 46
    .line 47
    .line 48
    div-long/2addr v5, v7

    .line 49
    invoke-virtual {v0}, LRe/c4;->k()LRe/O0;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    new-instance v3, LRe/q1;

    .line 54
    .line 55
    invoke-direct {v3, p0, p1, p2}, LRe/q1;-><init>(LRe/V0;LRe/G;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v1, v3}, LRe/O0;->q(Ljava/util/concurrent/Callable;)LRe/P0;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    :try_start_0
    invoke-virtual {p0}, Ljava/util/concurrent/FutureTask;->get()Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    check-cast p0, [B

    .line 67
    .line 68
    if-nez p0, :cond_0

    .line 69
    .line 70
    invoke-virtual {v0}, LRe/c4;->j()LRe/m0;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 75
    .line 76
    const-string p1, "Log and bundle returned null. appId"

    .line 77
    .line 78
    invoke-static {p2}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    invoke-virtual {p0, v1, p1}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    const/4 p0, 0x0

    .line 86
    new-array p0, p0, [B

    .line 87
    .line 88
    goto :goto_0

    .line 89
    :catch_0
    move-exception p0

    .line 90
    goto :goto_1

    .line 91
    :cond_0
    :goto_0
    invoke-virtual {v0}, LRe/c4;->b()Lse/a;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 96
    .line 97
    .line 98
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 99
    .line 100
    .line 101
    move-result-wide v9

    .line 102
    div-long/2addr v9, v7

    .line 103
    invoke-virtual {v0}, LRe/c4;->j()LRe/m0;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    iget-object p1, p1, LRe/m0;->y:LRe/o0;

    .line 108
    .line 109
    const-string v1, "Log and bundle processed. event, size, time_ms"

    .line 110
    .line 111
    iget-object v3, v2, LRe/R0;->y:LRe/f0;

    .line 112
    .line 113
    invoke-virtual {v3, v4}, LRe/f0;->c(Ljava/lang/String;)Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v3

    .line 117
    array-length v7, p0

    .line 118
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 119
    .line 120
    .line 121
    move-result-object v7

    .line 122
    sub-long/2addr v9, v5

    .line 123
    invoke-static {v9, v10}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 124
    .line 125
    .line 126
    move-result-object v5

    .line 127
    invoke-virtual {p1, v1, v3, v7, v5}, LRe/o0;->d(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    .line 128
    .line 129
    .line 130
    return-object p0

    .line 131
    :goto_1
    invoke-virtual {v0}, LRe/c4;->j()LRe/m0;

    .line 132
    .line 133
    .line 134
    move-result-object p1

    .line 135
    invoke-static {p2}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 136
    .line 137
    .line 138
    move-result-object p2

    .line 139
    iget-object v0, v2, LRe/R0;->y:LRe/f0;

    .line 140
    .line 141
    invoke-virtual {v0, v4}, LRe/f0;->c(Ljava/lang/String;)Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    iget-object p1, p1, LRe/m0;->f:LRe/o0;

    .line 146
    .line 147
    const-string v1, "Failed to log and bundle. appId, event, error"

    .line 148
    .line 149
    invoke-virtual {p1, v1, p2, v0, p0}, LRe/o0;->d(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 150
    .line 151
    .line 152
    const/4 p0, 0x0

    .line 153
    return-object p0
.end method

.method public final o2(LRe/i;LRe/k4;)V
    .locals 1

    .line 1
    invoke-static {p1}, Lne/m;->h(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p1, LRe/i;->c:LRe/i4;

    .line 5
    .line 6
    invoke-static {v0}, Lne/m;->h(Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0, p2}, LRe/V0;->M3(LRe/k4;)V

    .line 10
    .line 11
    .line 12
    new-instance v0, LRe/i;

    .line 13
    .line 14
    invoke-direct {v0, p1}, LRe/i;-><init>(LRe/i;)V

    .line 15
    .line 16
    .line 17
    iget-object p1, p2, LRe/k4;->a:Ljava/lang/String;

    .line 18
    .line 19
    iput-object p1, v0, LRe/i;->a:Ljava/lang/String;

    .line 20
    .line 21
    new-instance p1, LRe/h1;

    .line 22
    .line 23
    invoke-direct {p1, p0, v0, p2}, LRe/h1;-><init>(LRe/V0;LRe/i;LRe/k4;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0, p1}, LRe/V0;->N3(Ljava/lang/Runnable;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public final r3(LRe/k4;)V
    .locals 1

    .line 1
    iget-object v0, p1, LRe/k4;->a:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {v0}, Lne/m;->e(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p1, LRe/k4;->W:Ljava/lang/String;

    .line 7
    .line 8
    invoke-static {v0}, Lne/m;->h(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, LRe/n1;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1}, LRe/n1;-><init>(LRe/V0;LRe/k4;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, v0}, LRe/V0;->A(Ljava/lang/Runnable;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final x0(LRe/k4;)Ljava/lang/String;
    .locals 4

    .line 1
    invoke-virtual {p0, p1}, LRe/V0;->M3(LRe/k4;)V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LRe/V0;->f:LRe/c4;

    .line 5
    .line 6
    invoke-virtual {p0}, LRe/c4;->k()LRe/O0;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    new-instance v1, LRe/f4;

    .line 11
    .line 12
    invoke-direct {v1, p0, p1}, LRe/f4;-><init>(LRe/c4;LRe/k4;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, v1}, LRe/O0;->m(Ljava/util/concurrent/Callable;)LRe/P0;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    :try_start_0
    sget-object v1, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 20
    .line 21
    const-wide/16 v2, 0x7530

    .line 22
    .line 23
    invoke-virtual {v0, v2, v3, v1}, Ljava/util/concurrent/FutureTask;->get(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Ljava/lang/String;
    :try_end_0
    .catch Ljava/util/concurrent/TimeoutException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    .line 28
    .line 29
    return-object v0

    .line 30
    :catch_0
    move-exception v0

    .line 31
    invoke-virtual {p0}, LRe/c4;->j()LRe/m0;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    iget-object p1, p1, LRe/k4;->a:Ljava/lang/String;

    .line 36
    .line 37
    invoke-static {p1}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 42
    .line 43
    const-string v1, "Failed to get app instance id. appId"

    .line 44
    .line 45
    invoke-virtual {p0, v1, p1, v0}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    const/4 p0, 0x0

    .line 49
    return-object p0
.end method

.method public final y1(LRe/k4;Landroid/os/Bundle;LRe/V;)V
    .locals 3

    .line 1
    invoke-virtual {p0, p1}, LRe/V0;->M3(LRe/k4;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p1, LRe/k4;->a:Ljava/lang/String;

    .line 5
    .line 6
    invoke-static {v0}, Lne/m;->h(Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    iget-object v1, p0, LRe/V0;->f:LRe/c4;

    .line 10
    .line 11
    invoke-virtual {v1}, LRe/c4;->k()LRe/O0;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    new-instance v2, LRe/W0;

    .line 16
    .line 17
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 18
    .line 19
    .line 20
    iput-object p0, v2, LRe/W0;->a:LRe/V0;

    .line 21
    .line 22
    iput-object p1, v2, LRe/W0;->b:LRe/k4;

    .line 23
    .line 24
    iput-object p2, v2, LRe/W0;->c:Landroid/os/Bundle;

    .line 25
    .line 26
    iput-object p3, v2, LRe/W0;->d:LRe/V;

    .line 27
    .line 28
    iput-object v0, v2, LRe/W0;->e:Ljava/lang/String;

    .line 29
    .line 30
    invoke-virtual {v1, v2}, LRe/O0;->r(Ljava/lang/Runnable;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method
