.class public final LRe/D0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/content/ServiceConnection;


# instance fields
.field public final a:Ljava/lang/String;

.field public final synthetic b:LRe/C0;


# direct methods
.method public constructor <init>(LRe/C0;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LRe/D0;->b:LRe/C0;

    .line 5
    .line 6
    iput-object p2, p0, LRe/D0;->a:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onServiceConnected(Landroid/content/ComponentName;Landroid/os/IBinder;)V
    .locals 3

    .line 1
    iget-object p1, p0, LRe/D0;->b:LRe/C0;

    .line 2
    .line 3
    if-nez p2, :cond_0

    .line 4
    .line 5
    iget-object p0, p1, LRe/C0;->a:LRe/R0;

    .line 6
    .line 7
    iget-object p0, p0, LRe/R0;->j:LRe/m0;

    .line 8
    .line 9
    invoke-static {p0}, LRe/R0;->h(LRe/x1;)V

    .line 10
    .line 11
    .line 12
    const-string p1, "Install Referrer connection returned with null binder"

    .line 13
    .line 14
    iget-object p0, p0, LRe/m0;->j:LRe/o0;

    .line 15
    .line 16
    invoke-virtual {p0, p1}, LRe/o0;->b(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    :try_start_0
    sget v0, Lcom/google/android/gms/internal/measurement/W;->f:I

    .line 21
    .line 22
    const-string v0, "com.google.android.finsky.externalreferrer.IGetInstallReferrerService"

    .line 23
    .line 24
    invoke-interface {p2, v0}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    instance-of v2, v1, Lcom/google/android/gms/internal/measurement/X;

    .line 29
    .line 30
    if-eqz v2, :cond_1

    .line 31
    .line 32
    check-cast v1, Lcom/google/android/gms/internal/measurement/X;

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    new-instance v1, Lcom/google/android/gms/internal/measurement/Z;

    .line 36
    .line 37
    invoke-direct {v1, p2, v0}, Lcom/google/android/gms/internal/measurement/S;-><init>(Landroid/os/IBinder;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    :goto_0
    if-nez v1, :cond_2

    .line 41
    .line 42
    iget-object p0, p1, LRe/C0;->a:LRe/R0;

    .line 43
    .line 44
    iget-object p0, p0, LRe/R0;->j:LRe/m0;

    .line 45
    .line 46
    invoke-static {p0}, LRe/R0;->h(LRe/x1;)V

    .line 47
    .line 48
    .line 49
    iget-object p0, p0, LRe/m0;->j:LRe/o0;

    .line 50
    .line 51
    const-string p2, "Install Referrer Service implementation was not found"

    .line 52
    .line 53
    invoke-virtual {p0, p2}, LRe/o0;->b(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    return-void

    .line 57
    :catch_0
    move-exception p0

    .line 58
    goto :goto_1

    .line 59
    :cond_2
    iget-object p2, p1, LRe/C0;->a:LRe/R0;

    .line 60
    .line 61
    iget-object p2, p2, LRe/R0;->j:LRe/m0;

    .line 62
    .line 63
    invoke-static {p2}, LRe/R0;->h(LRe/x1;)V

    .line 64
    .line 65
    .line 66
    iget-object p2, p2, LRe/m0;->H:LRe/o0;

    .line 67
    .line 68
    const-string v0, "Install Referrer Service connected"

    .line 69
    .line 70
    invoke-virtual {p2, v0}, LRe/o0;->b(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    iget-object p2, p1, LRe/C0;->a:LRe/R0;

    .line 74
    .line 75
    iget-object p2, p2, LRe/R0;->k:LRe/O0;

    .line 76
    .line 77
    invoke-static {p2}, LRe/R0;->h(LRe/x1;)V

    .line 78
    .line 79
    .line 80
    new-instance v0, LRe/z;

    .line 81
    .line 82
    invoke-direct {v0, p0, v1, p0}, LRe/z;-><init>(LRe/D0;Lcom/google/android/gms/internal/measurement/X;LRe/D0;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {p2, v0}, LRe/O0;->r(Ljava/lang/Runnable;)V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 86
    .line 87
    .line 88
    return-void

    .line 89
    :goto_1
    iget-object p1, p1, LRe/C0;->a:LRe/R0;

    .line 90
    .line 91
    iget-object p1, p1, LRe/R0;->j:LRe/m0;

    .line 92
    .line 93
    invoke-static {p1}, LRe/R0;->h(LRe/x1;)V

    .line 94
    .line 95
    .line 96
    const-string p2, "Exception occurred while calling Install Referrer API"

    .line 97
    .line 98
    iget-object p1, p1, LRe/m0;->j:LRe/o0;

    .line 99
    .line 100
    invoke-virtual {p1, p0, p2}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    return-void
.end method

.method public final onServiceDisconnected(Landroid/content/ComponentName;)V
    .locals 0

    .line 1
    iget-object p0, p0, LRe/D0;->b:LRe/C0;

    .line 2
    .line 3
    iget-object p0, p0, LRe/C0;->a:LRe/R0;

    .line 4
    .line 5
    iget-object p0, p0, LRe/R0;->j:LRe/m0;

    .line 6
    .line 7
    invoke-static {p0}, LRe/R0;->h(LRe/x1;)V

    .line 8
    .line 9
    .line 10
    const-string p1, "Install Referrer Service disconnected"

    .line 11
    .line 12
    iget-object p0, p0, LRe/m0;->H:LRe/o0;

    .line 13
    .line 14
    invoke-virtual {p0, p1}, LRe/o0;->b(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method
