.class public Lcom/google/android/gms/cast/framework/ReconnectionService;
.super Landroid/app/Service;
.source "MusicApp"


# static fields
.field public static final b:Lge/b;


# instance fields
.field public a:Lce/A;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lge/b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "ReconnectionService"

    .line 5
    .line 6
    invoke-direct {v0, v2, v1}, Lge/b;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/google/android/gms/cast/framework/ReconnectionService;->b:Lge/b;

    .line 10
    .line 11
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroid/app/Service;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final onBind(Landroid/content/Intent;)Landroid/os/IBinder;
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/google/android/gms/cast/framework/ReconnectionService;->a:Lce/A;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p0, :cond_0

    .line 5
    .line 6
    :try_start_0
    invoke-interface {p0, p1}, Lce/A;->n0(Landroid/content/Intent;)Landroid/os/IBinder;

    .line 7
    .line 8
    .line 9
    move-result-object p0
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 10
    return-object p0

    .line 11
    :catch_0
    const-class p0, Lce/A;

    .line 12
    .line 13
    invoke-virtual {p0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    const-string p1, "onBind"

    .line 18
    .line 19
    filled-new-array {p1, p0}, [Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    const-string p1, "Unable to call %s on %s."

    .line 24
    .line 25
    sget-object v1, Lcom/google/android/gms/cast/framework/ReconnectionService;->b:Lge/b;

    .line 26
    .line 27
    invoke-virtual {v1, p1, p0}, Lge/b;->b(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    :cond_0
    return-object v0
.end method

.method public final onCreate()V
    .locals 6

    .line 1
    const-string v0, "getWrappedThis"

    .line 2
    .line 3
    const-string v1, "Unable to call %s on %s."

    .line 4
    .line 5
    invoke-static {p0}, Lce/b;->e(Landroid/content/Context;)Lce/b;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    invoke-virtual {v2}, Lce/b;->c()Lce/j;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    const/4 v4, 0x0

    .line 17
    :try_start_0
    iget-object v3, v3, Lce/j;->a:Lce/F;

    .line 18
    .line 19
    invoke-interface {v3}, Lce/F;->n()Lve/a;

    .line 20
    .line 21
    .line 22
    move-result-object v3
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 23
    goto :goto_0

    .line 24
    :catch_0
    const-class v3, Lce/F;

    .line 25
    .line 26
    invoke-virtual {v3}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    filled-new-array {v0, v3}, [Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    sget-object v5, Lce/j;->c:Lge/b;

    .line 35
    .line 36
    invoke-virtual {v5, v1, v3}, Lge/b;->b(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    move-object v3, v4

    .line 40
    :goto_0
    const-string v5, "Must be called from the main thread."

    .line 41
    .line 42
    invoke-static {v5}, Lne/m;->d(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    iget-object v2, v2, Lce/b;->d:Lce/n;

    .line 46
    .line 47
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 48
    .line 49
    .line 50
    :try_start_1
    iget-object v2, v2, Lce/n;->a:Lce/x;

    .line 51
    .line 52
    invoke-interface {v2}, Lce/x;->d()Lve/a;

    .line 53
    .line 54
    .line 55
    move-result-object v0
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_1

    .line 56
    goto :goto_1

    .line 57
    :catch_1
    const-class v2, Lce/x;

    .line 58
    .line 59
    invoke-virtual {v2}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    sget-object v2, Lce/n;->b:Lge/b;

    .line 68
    .line 69
    invoke-virtual {v2, v1, v0}, Lge/b;->b(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    move-object v0, v4

    .line 73
    :goto_1
    sget-object v2, Lcom/google/android/gms/internal/cast/G;->a:Lge/b;

    .line 74
    .line 75
    if-eqz v3, :cond_1

    .line 76
    .line 77
    if-nez v0, :cond_0

    .line 78
    .line 79
    goto :goto_2

    .line 80
    :cond_0
    :try_start_2
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    invoke-static {v2}, Lcom/google/android/gms/internal/cast/G;->a(Landroid/content/Context;)Lcom/google/android/gms/internal/cast/L;

    .line 85
    .line 86
    .line 87
    move-result-object v2

    .line 88
    new-instance v5, Lve/b;

    .line 89
    .line 90
    invoke-direct {v5, p0}, Lve/b;-><init>(Ljava/lang/Object;)V

    .line 91
    .line 92
    .line 93
    invoke-interface {v2, v5, v3, v0}, Lcom/google/android/gms/internal/cast/L;->h0(Lve/b;Lve/a;Lve/a;)Lce/A;

    .line 94
    .line 95
    .line 96
    move-result-object v4
    :try_end_2
    .catch Landroid/os/RemoteException; {:try_start_2 .. :try_end_2} :catch_2
    .catch Lce/f; {:try_start_2 .. :try_end_2} :catch_2

    .line 97
    goto :goto_2

    .line 98
    :catch_2
    const-class v0, Lcom/google/android/gms/internal/cast/L;

    .line 99
    .line 100
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    const-string v2, "newReconnectionServiceImpl"

    .line 105
    .line 106
    filled-new-array {v2, v0}, [Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    sget-object v2, Lcom/google/android/gms/internal/cast/G;->a:Lge/b;

    .line 111
    .line 112
    invoke-virtual {v2, v1, v0}, Lge/b;->b(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    :cond_1
    :goto_2
    iput-object v4, p0, Lcom/google/android/gms/cast/framework/ReconnectionService;->a:Lce/A;

    .line 116
    .line 117
    if-eqz v4, :cond_2

    .line 118
    .line 119
    :try_start_3
    invoke-interface {v4}, Lce/A;->y3()V
    :try_end_3
    .catch Landroid/os/RemoteException; {:try_start_3 .. :try_end_3} :catch_3

    .line 120
    .line 121
    .line 122
    goto :goto_3

    .line 123
    :catch_3
    const-class v0, Lce/A;

    .line 124
    .line 125
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    const-string v2, "onCreate"

    .line 130
    .line 131
    filled-new-array {v2, v0}, [Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    sget-object v2, Lcom/google/android/gms/cast/framework/ReconnectionService;->b:Lge/b;

    .line 136
    .line 137
    invoke-virtual {v2, v1, v0}, Lge/b;->b(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 138
    .line 139
    .line 140
    :goto_3
    invoke-super {p0}, Landroid/app/Service;->onCreate()V

    .line 141
    .line 142
    .line 143
    :cond_2
    return-void
.end method

.method public final onDestroy()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/cast/framework/ReconnectionService;->a:Lce/A;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    :try_start_0
    invoke-interface {v0}, Lce/A;->g()V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :catch_0
    const-class v0, Lce/A;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const-string v1, "onDestroy"

    .line 16
    .line 17
    filled-new-array {v1, v0}, [Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    const-string v1, "Unable to call %s on %s."

    .line 22
    .line 23
    sget-object v2, Lcom/google/android/gms/cast/framework/ReconnectionService;->b:Lge/b;

    .line 24
    .line 25
    invoke-virtual {v2, v1, v0}, Lge/b;->b(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    :goto_0
    invoke-super {p0}, Landroid/app/Service;->onDestroy()V

    .line 29
    .line 30
    .line 31
    :cond_0
    return-void
.end method

.method public final onStartCommand(Landroid/content/Intent;II)I
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/google/android/gms/cast/framework/ReconnectionService;->a:Lce/A;

    .line 2
    .line 3
    const/4 v0, 0x2

    .line 4
    if-eqz p0, :cond_0

    .line 5
    .line 6
    :try_start_0
    invoke-interface {p0, p2, p3, p1}, Lce/A;->S1(IILandroid/content/Intent;)I

    .line 7
    .line 8
    .line 9
    move-result p0
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 10
    return p0

    .line 11
    :catch_0
    const-class p0, Lce/A;

    .line 12
    .line 13
    invoke-virtual {p0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    const-string p1, "onStartCommand"

    .line 18
    .line 19
    filled-new-array {p1, p0}, [Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    const-string p1, "Unable to call %s on %s."

    .line 24
    .line 25
    sget-object p2, Lcom/google/android/gms/cast/framework/ReconnectionService;->b:Lge/b;

    .line 26
    .line 27
    invoke-virtual {p2, p1, p0}, Lge/b;->b(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    :cond_0
    return v0
.end method
