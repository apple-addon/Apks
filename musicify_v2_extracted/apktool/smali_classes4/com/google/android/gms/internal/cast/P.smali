.class public final Lcom/google/android/gms/internal/cast/P;
.super LN4/m$a;
.source "MusicApp"


# static fields
.field public static final d:Lge/b;


# instance fields
.field public final a:Lcom/google/android/gms/internal/cast/O;

.field public final b:Lcom/google/android/gms/internal/cast/Z;

.field public final c:Lcom/google/android/gms/internal/cast/d0;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lge/b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "MediaRouterCallback"

    .line 5
    .line 6
    invoke-direct {v0, v2, v1}, Lge/b;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/google/android/gms/internal/cast/P;->d:Lge/b;

    .line 10
    .line 11
    return-void
.end method

.method public constructor <init>(Lcom/google/android/gms/internal/cast/O;Lcom/google/android/gms/internal/cast/Z;Lcom/google/android/gms/internal/cast/d0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LN4/m$a;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Lne/m;->h(Ljava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    iput-object p1, p0, Lcom/google/android/gms/internal/cast/P;->a:Lcom/google/android/gms/internal/cast/O;

    .line 8
    .line 9
    iput-object p2, p0, Lcom/google/android/gms/internal/cast/P;->b:Lcom/google/android/gms/internal/cast/Z;

    .line 10
    .line 11
    iput-object p3, p0, Lcom/google/android/gms/internal/cast/P;->c:Lcom/google/android/gms/internal/cast/d0;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final a(LN4/m;)V
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/P;->c:Lcom/google/android/gms/internal/cast/d0;

    .line 2
    .line 3
    if-eqz p0, :cond_4

    .line 4
    .line 5
    iget-boolean v0, p0, Lcom/google/android/gms/internal/cast/d0;->f:Z

    .line 6
    .line 7
    if-eqz v0, :cond_4

    .line 8
    .line 9
    iget-object v0, p0, Lcom/google/android/gms/internal/cast/d0;->a:Lce/c;

    .line 10
    .line 11
    iget-boolean v0, v0, Lce/c;->Q:Z

    .line 12
    .line 13
    if-eqz v0, :cond_4

    .line 14
    .line 15
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/d0;->g:Lce/j;

    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    if-eqz p0, :cond_0

    .line 19
    .line 20
    invoke-virtual {p0}, Lce/j;->c()Lce/e;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    move-object p0, v0

    .line 26
    :goto_0
    if-nez p0, :cond_1

    .line 27
    .line 28
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    .line 30
    .line 31
    invoke-static {v0}, LN4/m;->k(LN4/y;)V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :cond_1
    new-instance p0, Ljava/util/ArrayList;

    .line 36
    .line 37
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 41
    .line 42
    .line 43
    invoke-static {}, LN4/m;->f()Ljava/util/ArrayList;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    :cond_2
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    if-eqz v0, :cond_3

    .line 56
    .line 57
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    check-cast v0, LN4/m$g;

    .line 62
    .line 63
    iget-object v1, v0, LN4/m$g;->s:Landroid/os/Bundle;

    .line 64
    .line 65
    invoke-static {v1}, Lcom/google/android/gms/cast/CastDevice;->a0(Landroid/os/Bundle;)Lcom/google/android/gms/cast/CastDevice;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    if-eqz v1, :cond_2

    .line 70
    .line 71
    new-instance v1, LN4/y$c$a;

    .line 72
    .line 73
    iget-object v0, v0, LN4/m$g;->c:Ljava/lang/String;

    .line 74
    .line 75
    invoke-direct {v1, v0}, LN4/y$c$a;-><init>(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    new-instance v0, LN4/y$c;

    .line 79
    .line 80
    invoke-direct {v0, v1}, LN4/y$c;-><init>(LN4/y$c$a;)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    goto :goto_1

    .line 87
    :cond_3
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 88
    .line 89
    .line 90
    move-result p1

    .line 91
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    const-string v0, "updateRouteListingPreference with %d available routes"

    .line 100
    .line 101
    sget-object v1, Lcom/google/android/gms/internal/cast/d0;->j:Lge/b;

    .line 102
    .line 103
    invoke-virtual {v1, v0, p1}, Lge/b;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 104
    .line 105
    .line 106
    new-instance p1, LN4/y$b;

    .line 107
    .line 108
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 109
    .line 110
    .line 111
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 112
    .line 113
    iput-object v0, p1, LN4/y$b;->a:Ljava/util/List;

    .line 114
    .line 115
    const/4 v0, 0x1

    .line 116
    iput-boolean v0, p1, LN4/y$b;->b:Z

    .line 117
    .line 118
    new-instance v0, Ljava/util/ArrayList;

    .line 119
    .line 120
    invoke-direct {v0, p0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 121
    .line 122
    .line 123
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 124
    .line 125
    .line 126
    move-result-object p0

    .line 127
    iput-object p0, p1, LN4/y$b;->a:Ljava/util/List;

    .line 128
    .line 129
    new-instance p0, LN4/y;

    .line 130
    .line 131
    invoke-direct {p0, p1}, LN4/y;-><init>(LN4/y$b;)V

    .line 132
    .line 133
    .line 134
    invoke-static {p0}, LN4/m;->k(LN4/y;)V

    .line 135
    .line 136
    .line 137
    :cond_4
    return-void
.end method

.method public final onRouteAdded(LN4/m;LN4/m$g;)V
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/google/android/gms/internal/cast/P;->a:Lcom/google/android/gms/internal/cast/O;

    .line 2
    .line 3
    iget-object v1, p2, LN4/m$g;->c:Ljava/lang/String;

    .line 4
    .line 5
    iget-object p2, p2, LN4/m$g;->s:Landroid/os/Bundle;

    .line 6
    .line 7
    invoke-interface {v0, v1, p2}, Lcom/google/android/gms/internal/cast/O;->D0(Ljava/lang/String;Landroid/os/Bundle;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :catch_0
    const-class p2, Lcom/google/android/gms/internal/cast/O;

    .line 12
    .line 13
    invoke-virtual {p2}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    const-string v0, "onRouteAdded"

    .line 18
    .line 19
    filled-new-array {v0, p2}, [Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    const-string v0, "Unable to call %s on %s."

    .line 24
    .line 25
    sget-object v1, Lcom/google/android/gms/internal/cast/P;->d:Lge/b;

    .line 26
    .line 27
    invoke-virtual {v1, v0, p2}, Lge/b;->b(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    :goto_0
    invoke-virtual {p0, p1}, Lcom/google/android/gms/internal/cast/P;->a(LN4/m;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public final onRouteChanged(LN4/m;LN4/m$g;)V
    .locals 2

    .line 1
    invoke-virtual {p2}, LN4/m$g;->g()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    :try_start_0
    iget-object v0, p0, Lcom/google/android/gms/internal/cast/P;->a:Lcom/google/android/gms/internal/cast/O;

    .line 9
    .line 10
    iget-object v1, p2, LN4/m$g;->c:Ljava/lang/String;

    .line 11
    .line 12
    iget-object p2, p2, LN4/m$g;->s:Landroid/os/Bundle;

    .line 13
    .line 14
    invoke-interface {v0, v1, p2}, Lcom/google/android/gms/internal/cast/O;->s0(Ljava/lang/String;Landroid/os/Bundle;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :catch_0
    const-class p2, Lcom/google/android/gms/internal/cast/O;

    .line 19
    .line 20
    invoke-virtual {p2}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    const-string v0, "onRouteChanged"

    .line 25
    .line 26
    filled-new-array {v0, p2}, [Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    const-string v0, "Unable to call %s on %s."

    .line 31
    .line 32
    sget-object v1, Lcom/google/android/gms/internal/cast/P;->d:Lge/b;

    .line 33
    .line 34
    invoke-virtual {v1, v0, p2}, Lge/b;->b(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    :goto_0
    invoke-virtual {p0, p1}, Lcom/google/android/gms/internal/cast/P;->a(LN4/m;)V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public final onRouteConnected(LN4/m;LN4/m$g;LN4/m$g;)V
    .locals 4

    .line 1
    iget p1, p2, LN4/m$g;->l:I

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    sget-object v1, Lcom/google/android/gms/internal/cast/P;->d:Lge/b;

    .line 5
    .line 6
    iget-object v2, p2, LN4/m$g;->c:Ljava/lang/String;

    .line 7
    .line 8
    if-eq p1, v0, :cond_0

    .line 9
    .line 10
    filled-new-array {v2}, [Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    const-string p1, "ignore onRouteConnected for non-remote connected routeId: %s"

    .line 15
    .line 16
    invoke-virtual {v1, p1, p0}, Lge/b;->c(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    filled-new-array {v2}, [Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    const-string v3, "onRouteConnected with connectedRouteId = %s"

    .line 25
    .line 26
    invoke-virtual {v1, v3, p1}, Lge/b;->c(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    iget-object p1, p0, Lcom/google/android/gms/internal/cast/P;->b:Lcom/google/android/gms/internal/cast/Z;

    .line 30
    .line 31
    iput-boolean v0, p1, Lcom/google/android/gms/internal/cast/Z;->l:Z

    .line 32
    .line 33
    :try_start_0
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/P;->a:Lcom/google/android/gms/internal/cast/O;

    .line 34
    .line 35
    invoke-interface {p0}, Lcom/google/android/gms/internal/cast/O;->d()I

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    const v0, 0xeff1c80

    .line 40
    .line 41
    .line 42
    if-lt p1, v0, :cond_1

    .line 43
    .line 44
    iget-object p1, p3, LN4/m$g;->c:Ljava/lang/String;

    .line 45
    .line 46
    iget-object p2, p2, LN4/m$g;->s:Landroid/os/Bundle;

    .line 47
    .line 48
    invoke-interface {p0, p1, v2, p2}, Lcom/google/android/gms/internal/cast/O;->V1(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    :cond_1
    iget-object p1, p3, LN4/m$g;->c:Ljava/lang/String;

    .line 53
    .line 54
    iget-object p2, p2, LN4/m$g;->s:Landroid/os/Bundle;

    .line 55
    .line 56
    invoke-interface {p0, p1, v2, p2}, Lcom/google/android/gms/internal/cast/O;->i2(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 57
    .line 58
    .line 59
    return-void

    .line 60
    :catch_0
    const-class p0, Lcom/google/android/gms/internal/cast/O;

    .line 61
    .line 62
    invoke-virtual {p0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    const-string p1, "onRouteConnected"

    .line 67
    .line 68
    filled-new-array {p1, p0}, [Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    const-string p1, "Unable to call %s on %s."

    .line 73
    .line 74
    invoke-virtual {v1, p1, p0}, Lge/b;->b(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    return-void
.end method

.method public final onRouteDisconnected(LN4/m;LN4/m$g;LN4/m$g;I)V
    .locals 4

    .line 1
    const/4 p1, 0x0

    .line 2
    sget-object v0, Lcom/google/android/gms/internal/cast/P;->d:Lge/b;

    .line 3
    .line 4
    if-eqz p2, :cond_2

    .line 5
    .line 6
    iget v1, p2, LN4/m$g;->l:I

    .line 7
    .line 8
    const/4 v2, 0x1

    .line 9
    if-eq v1, v2, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v1, p3, LN4/m$g;->c:Ljava/lang/String;

    .line 13
    .line 14
    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    iget-object v3, p2, LN4/m$g;->c:Ljava/lang/String;

    .line 19
    .line 20
    filled-new-array {v3, v1, v2}, [Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    const-string v2, "onRouteDisconnected with disconnectedRouteId = %s, requestedRouteId = %s, reason = %d"

    .line 25
    .line 26
    invoke-virtual {v0, v2, v1}, Lge/b;->c(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    iget-object v1, p0, Lcom/google/android/gms/internal/cast/P;->b:Lcom/google/android/gms/internal/cast/Z;

    .line 30
    .line 31
    iput-boolean p1, v1, Lcom/google/android/gms/internal/cast/Z;->l:Z

    .line 32
    .line 33
    :try_start_0
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/P;->a:Lcom/google/android/gms/internal/cast/O;

    .line 34
    .line 35
    invoke-interface {p0}, Lcom/google/android/gms/internal/cast/O;->d()I

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    const v1, 0xeff1c80

    .line 40
    .line 41
    .line 42
    if-lt p1, v1, :cond_1

    .line 43
    .line 44
    iget-object p1, p3, LN4/m$g;->c:Ljava/lang/String;

    .line 45
    .line 46
    iget-object p2, p2, LN4/m$g;->s:Landroid/os/Bundle;

    .line 47
    .line 48
    invoke-interface {p0, p4, p2, p1, v3}, Lcom/google/android/gms/internal/cast/O;->L2(ILandroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    :cond_1
    iget-object p1, p2, LN4/m$g;->s:Landroid/os/Bundle;

    .line 53
    .line 54
    invoke-interface {p0, v3, p4, p1}, Lcom/google/android/gms/internal/cast/O;->s1(Ljava/lang/String;ILandroid/os/Bundle;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    :catch_0
    const-class p0, Lcom/google/android/gms/internal/cast/O;

    .line 59
    .line 60
    invoke-virtual {p0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    const-string p1, "onRouteDisconnected"

    .line 65
    .line 66
    filled-new-array {p1, p0}, [Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    const-string p1, "Unable to call %s on %s."

    .line 71
    .line 72
    invoke-virtual {v0, p1, p0}, Lge/b;->b(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    return-void

    .line 76
    :cond_2
    :goto_0
    new-array p0, p1, [Ljava/lang/Object;

    .line 77
    .line 78
    const-string p1, "ignore onRouteDisconnected for invalid or non-remote disconnected route"

    .line 79
    .line 80
    invoke-virtual {v0, p1, p0}, Lge/b;->c(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    return-void
.end method

.method public final onRouteRemoved(LN4/m;LN4/m$g;)V
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/google/android/gms/internal/cast/P;->a:Lcom/google/android/gms/internal/cast/O;

    .line 2
    .line 3
    iget-object v1, p2, LN4/m$g;->c:Ljava/lang/String;

    .line 4
    .line 5
    iget-object p2, p2, LN4/m$g;->s:Landroid/os/Bundle;

    .line 6
    .line 7
    invoke-interface {v0, v1, p2}, Lcom/google/android/gms/internal/cast/O;->g0(Ljava/lang/String;Landroid/os/Bundle;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :catch_0
    const-class p2, Lcom/google/android/gms/internal/cast/O;

    .line 12
    .line 13
    invoke-virtual {p2}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    const-string v0, "onRouteRemoved"

    .line 18
    .line 19
    filled-new-array {v0, p2}, [Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    const-string v0, "Unable to call %s on %s."

    .line 24
    .line 25
    sget-object v1, Lcom/google/android/gms/internal/cast/P;->d:Lge/b;

    .line 26
    .line 27
    invoke-virtual {v1, v0, p2}, Lge/b;->b(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    :goto_0
    invoke-virtual {p0, p1}, Lcom/google/android/gms/internal/cast/P;->a(LN4/m;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public final onRouteSelected(LN4/m;LN4/m$g;ILN4/m$g;)V
    .locals 4

    .line 1
    iget v0, p2, LN4/m$g;->l:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    sget-object v2, Lcom/google/android/gms/internal/cast/P;->d:Lge/b;

    .line 5
    .line 6
    iget-object v3, p2, LN4/m$g;->c:Ljava/lang/String;

    .line 7
    .line 8
    if-eq v0, v1, :cond_0

    .line 9
    .line 10
    filled-new-array {v3}, [Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    const-string p1, "ignore onRouteSelected for non-remote selected routeId: %s"

    .line 15
    .line 16
    invoke-virtual {v2, p1, p0}, Lge/b;->c(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 21
    .line 22
    .line 23
    move-result-object p3

    .line 24
    filled-new-array {p3, v3}, [Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p3

    .line 28
    const-string v0, "onRouteSelected with reason = %d, routeId = %s"

    .line 29
    .line 30
    invoke-virtual {v2, v0, p3}, Lge/b;->c(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    :try_start_0
    iget-object p3, p0, Lcom/google/android/gms/internal/cast/P;->a:Lcom/google/android/gms/internal/cast/O;

    .line 34
    .line 35
    invoke-interface {p3}, Lcom/google/android/gms/internal/cast/O;->d()I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    const v1, 0xd230980

    .line 40
    .line 41
    .line 42
    if-lt v0, v1, :cond_1

    .line 43
    .line 44
    iget-object p4, p4, LN4/m$g;->c:Ljava/lang/String;

    .line 45
    .line 46
    iget-object p2, p2, LN4/m$g;->s:Landroid/os/Bundle;

    .line 47
    .line 48
    invoke-interface {p3, p4, v3, p2}, Lcom/google/android/gms/internal/cast/O;->i2(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_1
    iget-object p4, p4, LN4/m$g;->c:Ljava/lang/String;

    .line 53
    .line 54
    iget-object p2, p2, LN4/m$g;->s:Landroid/os/Bundle;

    .line 55
    .line 56
    invoke-interface {p3, p4, p2}, Lcom/google/android/gms/internal/cast/O;->I(Ljava/lang/String;Landroid/os/Bundle;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 57
    .line 58
    .line 59
    goto :goto_0

    .line 60
    :catch_0
    const-class p2, Lcom/google/android/gms/internal/cast/O;

    .line 61
    .line 62
    invoke-virtual {p2}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object p2

    .line 66
    const-string p3, "onRouteSelected"

    .line 67
    .line 68
    filled-new-array {p3, p2}, [Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object p2

    .line 72
    const-string p3, "Unable to call %s on %s."

    .line 73
    .line 74
    invoke-virtual {v2, p3, p2}, Lge/b;->b(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    :goto_0
    invoke-virtual {p0, p1}, Lcom/google/android/gms/internal/cast/P;->a(LN4/m;)V

    .line 78
    .line 79
    .line 80
    return-void
.end method

.method public final onRouteUnselected(LN4/m;LN4/m$g;I)V
    .locals 4

    .line 1
    iget v0, p2, LN4/m$g;->l:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    sget-object v2, Lcom/google/android/gms/internal/cast/P;->d:Lge/b;

    .line 5
    .line 6
    iget-object v3, p2, LN4/m$g;->c:Ljava/lang/String;

    .line 7
    .line 8
    if-eq v0, v1, :cond_0

    .line 9
    .line 10
    filled-new-array {v3}, [Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    const-string p1, "ignore onRouteUnselected for non-remote routeId: %s"

    .line 15
    .line 16
    invoke-virtual {v2, p1, p0}, Lge/b;->c(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    const-string v1, "onRouteUnselected with reason = %d, routeId = %s"

    .line 29
    .line 30
    invoke-virtual {v2, v1, v0}, Lge/b;->c(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    :try_start_0
    iget-object v0, p0, Lcom/google/android/gms/internal/cast/P;->a:Lcom/google/android/gms/internal/cast/O;

    .line 34
    .line 35
    iget-object p2, p2, LN4/m$g;->s:Landroid/os/Bundle;

    .line 36
    .line 37
    invoke-interface {v0, v3, p3, p2}, Lcom/google/android/gms/internal/cast/O;->s1(Ljava/lang/String;ILandroid/os/Bundle;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :catch_0
    const-class p2, Lcom/google/android/gms/internal/cast/O;

    .line 42
    .line 43
    invoke-virtual {p2}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p2

    .line 47
    const-string p3, "onRouteUnselected"

    .line 48
    .line 49
    filled-new-array {p3, p2}, [Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object p2

    .line 53
    const-string p3, "Unable to call %s on %s."

    .line 54
    .line 55
    invoke-virtual {v2, p3, p2}, Lge/b;->b(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    :goto_0
    invoke-virtual {p0, p1}, Lcom/google/android/gms/internal/cast/P;->a(LN4/m;)V

    .line 59
    .line 60
    .line 61
    return-void
.end method
