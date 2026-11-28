.class public final LS5/l;
.super LS5/i;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LS5/i<",
        "LQ5/f;",
        ">;"
    }
.end annotation


# instance fields
.field public final f:Landroid/net/ConnectivityManager;

.field public final g:Ljava/lang/Object;

.field public volatile h:Z

.field public final i:LS5/k;


# direct methods
.method public constructor <init>(Landroid/content/Context;LV5/c;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LS5/i;-><init>(Landroid/content/Context;LV5/c;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, LS5/i;->b:Landroid/content/Context;

    .line 5
    .line 6
    const-string p2, "connectivity"

    .line 7
    .line 8
    invoke-virtual {p1, p2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    const-string p2, "null cannot be cast to non-null type android.net.ConnectivityManager"

    .line 13
    .line 14
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    check-cast p1, Landroid/net/ConnectivityManager;

    .line 18
    .line 19
    iput-object p1, p0, LS5/l;->f:Landroid/net/ConnectivityManager;

    .line 20
    .line 21
    new-instance p1, Ljava/lang/Object;

    .line 22
    .line 23
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 24
    .line 25
    .line 26
    iput-object p1, p0, LS5/l;->g:Ljava/lang/Object;

    .line 27
    .line 28
    new-instance p1, LS5/k;

    .line 29
    .line 30
    invoke-direct {p1, p0}, LS5/k;-><init>(LS5/l;)V

    .line 31
    .line 32
    .line 33
    iput-object p1, p0, LS5/l;->i:LS5/k;

    .line 34
    .line 35
    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 7

    .line 1
    iget-object v0, p0, LS5/l;->f:Landroid/net/ConnectivityManager;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/net/ConnectivityManager;->getActiveNetwork()Landroid/net/Network;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0, v1}, Landroid/net/ConnectivityManager;->getNetworkCapabilities(Landroid/net/Network;)Landroid/net/NetworkCapabilities;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-boolean p0, p0, LS5/l;->h:Z

    .line 14
    .line 15
    invoke-static {v0, p0}, LS5/m;->a(Landroid/net/NetworkCapabilities;Z)LQ5/f;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0

    .line 20
    :cond_0
    iget-object v0, p0, LS5/l;->f:Landroid/net/ConnectivityManager;

    .line 21
    .line 22
    iget-boolean v6, p0, LS5/l;->h:Z

    .line 23
    .line 24
    const-string p0, "connectivityManager"

    .line 25
    .line 26
    invoke-static {v0, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    :try_start_0
    invoke-virtual {v0}, Landroid/net/ConnectivityManager;->getActiveNetworkInfo()Landroid/net/NetworkInfo;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    const/4 v1, 0x1

    .line 34
    const/4 v2, 0x0

    .line 35
    if-eqz p0, :cond_1

    .line 36
    .line 37
    invoke-virtual {p0}, Landroid/net/NetworkInfo;->isConnected()Z

    .line 38
    .line 39
    .line 40
    move-result v3
    :try_end_0
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_1

    .line 41
    if-eqz v3, :cond_1

    .line 42
    .line 43
    move v3, v2

    .line 44
    move v2, v1

    .line 45
    goto :goto_0

    .line 46
    :cond_1
    move v3, v2

    .line 47
    :goto_0
    :try_start_1
    invoke-virtual {v0}, Landroid/net/ConnectivityManager;->getActiveNetwork()Landroid/net/Network;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    invoke-virtual {v0, v4}, Landroid/net/ConnectivityManager;->getNetworkCapabilities(Landroid/net/Network;)Landroid/net/NetworkCapabilities;

    .line 52
    .line 53
    .line 54
    move-result-object v4

    .line 55
    if-eqz v4, :cond_2

    .line 56
    .line 57
    const/16 v5, 0x10

    .line 58
    .line 59
    invoke-virtual {v4, v5}, Landroid/net/NetworkCapabilities;->hasCapability(I)Z

    .line 60
    .line 61
    .line 62
    move-result v4
    :try_end_1
    .catch Ljava/lang/SecurityException; {:try_start_1 .. :try_end_1} :catch_0

    .line 63
    goto :goto_2

    .line 64
    :cond_2
    :goto_1
    move v4, v3

    .line 65
    goto :goto_2

    .line 66
    :catch_0
    :try_start_2
    invoke-static {}, LM5/r;->a()LM5/r;

    .line 67
    .line 68
    .line 69
    move-result-object v4

    .line 70
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 71
    .line 72
    .line 73
    goto :goto_1

    .line 74
    :goto_2
    invoke-virtual {v0}, Landroid/net/ConnectivityManager;->isActiveNetworkMetered()Z

    .line 75
    .line 76
    .line 77
    move-result v0

    .line 78
    if-eqz p0, :cond_3

    .line 79
    .line 80
    invoke-virtual {p0}, Landroid/net/NetworkInfo;->isRoaming()Z

    .line 81
    .line 82
    .line 83
    move-result p0

    .line 84
    if-nez p0, :cond_3

    .line 85
    .line 86
    move v5, v1

    .line 87
    goto :goto_3

    .line 88
    :cond_3
    move v5, v3

    .line 89
    :goto_3
    new-instance v1, LQ5/f;

    .line 90
    .line 91
    move v3, v4

    .line 92
    move v4, v0

    .line 93
    invoke-direct/range {v1 .. v6}, LQ5/f;-><init>(ZZZZZ)V
    :try_end_2
    .catch Ljava/lang/SecurityException; {:try_start_2 .. :try_end_2} :catch_1

    .line 94
    .line 95
    .line 96
    goto :goto_4

    .line 97
    :catch_1
    invoke-static {}, LM5/r;->a()LM5/r;

    .line 98
    .line 99
    .line 100
    move-result-object p0

    .line 101
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 102
    .line 103
    .line 104
    new-instance v1, LQ5/f;

    .line 105
    .line 106
    const/4 v4, 0x0

    .line 107
    const/4 v5, 0x1

    .line 108
    const/4 v2, 0x0

    .line 109
    const/4 v3, 0x0

    .line 110
    invoke-direct/range {v1 .. v6}, LQ5/f;-><init>(ZZZZZ)V

    .line 111
    .line 112
    .line 113
    :goto_4
    return-object v1
.end method

.method public final c()V
    .locals 2

    .line 1
    :try_start_0
    invoke-static {}, LM5/r;->a()LM5/r;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget v1, LS5/m;->a:I

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, LS5/l;->f:Landroid/net/ConnectivityManager;

    .line 11
    .line 12
    iget-object p0, p0, LS5/l;->i:LS5/k;

    .line 13
    .line 14
    const-string v1, "<this>"

    .line 15
    .line 16
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    const-string v1, "networkCallback"

    .line 20
    .line 21
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, p0}, Landroid/net/ConnectivityManager;->registerDefaultNetworkCallback(Landroid/net/ConnectivityManager$NetworkCallback;)V
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_0

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :catch_0
    invoke-static {}, LM5/r;->a()LM5/r;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    sget v0, LS5/m;->a:I

    .line 33
    .line 34
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :catch_1
    invoke-static {}, LM5/r;->a()LM5/r;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    sget v0, LS5/m;->a:I

    .line 43
    .line 44
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 45
    .line 46
    .line 47
    :goto_0
    return-void
.end method

.method public final d()V
    .locals 2

    .line 1
    :try_start_0
    invoke-static {}, LM5/r;->a()LM5/r;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget v1, LS5/m;->a:I

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, LS5/l;->f:Landroid/net/ConnectivityManager;

    .line 11
    .line 12
    iget-object p0, p0, LS5/l;->i:LS5/k;

    .line 13
    .line 14
    invoke-virtual {v0, p0}, Landroid/net/ConnectivityManager;->unregisterNetworkCallback(Landroid/net/ConnectivityManager$NetworkCallback;)V
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_0

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :catch_0
    invoke-static {}, LM5/r;->a()LM5/r;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    sget v0, LS5/m;->a:I

    .line 23
    .line 24
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :catch_1
    invoke-static {}, LM5/r;->a()LM5/r;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    sget v0, LS5/m;->a:I

    .line 33
    .line 34
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    .line 36
    .line 37
    :goto_0
    return-void
.end method
