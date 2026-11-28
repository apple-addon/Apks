.class public final Lle/W;
.super Lle/H;
.source "MusicApp"


# instance fields
.field public final b:Lle/P;

.field public final c:LVe/l;

.field public final d:LEi/k0;


# direct methods
.method public constructor <init>(ILle/P;LVe/l;LEi/k0;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lle/Y;-><init>(I)V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Lle/W;->c:LVe/l;

    .line 5
    .line 6
    iput-object p2, p0, Lle/W;->b:Lle/P;

    .line 7
    .line 8
    iput-object p4, p0, Lle/W;->d:LEi/k0;

    .line 9
    .line 10
    const/4 p0, 0x2

    .line 11
    if-ne p1, p0, :cond_1

    .line 12
    .line 13
    iget-boolean p0, p2, Lle/p;->b:Z

    .line 14
    .line 15
    if-nez p0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 19
    .line 20
    const-string p1, "Best-effort write calls cannot pass methods that should auto-resolve missing features."

    .line 21
    .line 22
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p0

    .line 26
    :cond_1
    :goto_0
    return-void
.end method


# virtual methods
.method public final a(Lcom/google/android/gms/common/api/Status;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lle/W;->d:LEi/k0;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, LO2/j;->g(Lcom/google/android/gms/common/api/Status;)Lke/b;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iget-object p0, p0, Lle/W;->c:LVe/l;

    .line 11
    .line 12
    invoke-virtual {p0, p1}, LVe/l;->c(Ljava/lang/Exception;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final b(Ljava/lang/RuntimeException;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lle/W;->c:LVe/l;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LVe/l;->c(Ljava/lang/Exception;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final c(Lle/r;Z)V
    .locals 1

    .line 1
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    iget-object v0, p1, Lle/r;->b:Ljava/util/Map;

    .line 6
    .line 7
    iget-object p0, p0, Lle/W;->c:LVe/l;

    .line 8
    .line 9
    invoke-interface {v0, p0, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    new-instance p2, LN5/w;

    .line 13
    .line 14
    invoke-direct {p2, p1, p0}, LN5/w;-><init>(Lle/r;LVe/l;)V

    .line 15
    .line 16
    .line 17
    iget-object p0, p0, LVe/l;->a:LVe/F;

    .line 18
    .line 19
    invoke-virtual {p0, p2}, LVe/F;->b(LVe/e;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final d(Lle/y;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/DeadObjectException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lle/W;->c:LVe/l;

    .line 2
    .line 3
    :try_start_0
    iget-object v1, p0, Lle/W;->b:Lle/P;

    .line 4
    .line 5
    iget-object p1, p1, Lle/y;->g:Lke/a$f;

    .line 6
    .line 7
    iget-object v1, v1, Lle/P;->d:Lle/p$a;

    .line 8
    .line 9
    iget-object v1, v1, Lle/p$a;->a:Lle/n;

    .line 10
    .line 11
    invoke-interface {v1, p1, v0}, Lle/n;->accept(Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_0
    .catch Landroid/os/DeadObjectException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :catch_0
    move-exception p0

    .line 16
    invoke-virtual {v0, p0}, LVe/l;->c(Ljava/lang/Exception;)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :catch_1
    move-exception p1

    .line 21
    invoke-static {p1}, Lle/Y;->e(Landroid/os/RemoteException;)Lcom/google/android/gms/common/api/Status;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {p0, p1}, Lle/W;->a(Lcom/google/android/gms/common/api/Status;)V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :catch_2
    move-exception p0

    .line 30
    throw p0
.end method

.method public final f(Lle/y;)[Lje/d;
    .locals 0

    .line 1
    iget-object p0, p0, Lle/W;->b:Lle/P;

    .line 2
    .line 3
    iget-object p0, p0, Lle/p;->a:[Lje/d;

    .line 4
    .line 5
    return-object p0
.end method

.method public final g(Lle/y;)Z
    .locals 0

    .line 1
    iget-object p0, p0, Lle/W;->b:Lle/P;

    .line 2
    .line 3
    iget-boolean p0, p0, Lle/p;->b:Z

    .line 4
    .line 5
    return p0
.end method
