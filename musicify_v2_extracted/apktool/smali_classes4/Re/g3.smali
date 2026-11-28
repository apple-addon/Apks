.class public final LRe/g3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LRe/G;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Lcom/google/android/gms/internal/measurement/p0;

.field public final synthetic d:LRe/K2;


# direct methods
.method public constructor <init>(LRe/K2;LRe/G;Ljava/lang/String;Lcom/google/android/gms/internal/measurement/p0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LRe/g3;->a:LRe/G;

    .line 5
    .line 6
    iput-object p3, p0, LRe/g3;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p4, p0, LRe/g3;->c:Lcom/google/android/gms/internal/measurement/p0;

    .line 9
    .line 10
    iput-object p1, p0, LRe/g3;->d:LRe/K2;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget-object v0, p0, LRe/g3;->c:Lcom/google/android/gms/internal/measurement/p0;

    .line 2
    .line 3
    iget-object v1, p0, LRe/g3;->d:LRe/K2;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    :try_start_0
    iget-object v3, v1, LRe/K2;->d:LRe/U;

    .line 7
    .line 8
    if-nez v3, :cond_0

    .line 9
    .line 10
    invoke-virtual {v1}, LRe/u1;->j()LRe/m0;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 15
    .line 16
    const-string v3, "Discarding data. Failed to send event to service to bundle"

    .line 17
    .line 18
    invoke-virtual {p0, v3}, LRe/o0;->b(Ljava/lang/String;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1}, LRe/u1;->e()LRe/o4;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    invoke-virtual {p0, v0, v2}, LRe/o4;->K(Lcom/google/android/gms/internal/measurement/p0;[B)V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :catchall_0
    move-exception p0

    .line 30
    goto :goto_1

    .line 31
    :catch_0
    move-exception p0

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    :try_start_1
    iget-object v4, p0, LRe/g3;->a:LRe/G;

    .line 34
    .line 35
    iget-object p0, p0, LRe/g3;->b:Ljava/lang/String;

    .line 36
    .line 37
    invoke-interface {v3, v4, p0}, LRe/U;->m3(LRe/G;Ljava/lang/String;)[B

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    invoke-virtual {v1}, LRe/K2;->A()V
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 42
    .line 43
    .line 44
    invoke-virtual {v1}, LRe/u1;->e()LRe/o4;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    invoke-virtual {p0, v0, v2}, LRe/o4;->K(Lcom/google/android/gms/internal/measurement/p0;[B)V

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    :goto_0
    :try_start_2
    invoke-virtual {v1}, LRe/u1;->j()LRe/m0;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    iget-object v3, v3, LRe/m0;->f:LRe/o0;

    .line 57
    .line 58
    const-string v4, "Failed to send event to the service to bundle"

    .line 59
    .line 60
    invoke-virtual {v3, p0, v4}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 61
    .line 62
    .line 63
    invoke-virtual {v1}, LRe/u1;->e()LRe/o4;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    invoke-virtual {p0, v0, v2}, LRe/o4;->K(Lcom/google/android/gms/internal/measurement/p0;[B)V

    .line 68
    .line 69
    .line 70
    return-void

    .line 71
    :goto_1
    invoke-virtual {v1}, LRe/u1;->e()LRe/o4;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    invoke-virtual {v1, v0, v2}, LRe/o4;->K(Lcom/google/android/gms/internal/measurement/p0;[B)V

    .line 76
    .line 77
    .line 78
    throw p0
.end method
