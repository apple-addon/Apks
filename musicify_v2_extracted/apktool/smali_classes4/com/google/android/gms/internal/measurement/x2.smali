.class public final Lcom/google/android/gms/internal/measurement/x2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/google/android/gms/internal/measurement/w2;


# static fields
.field public static d:Lcom/google/android/gms/internal/measurement/x2;


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Lcom/google/android/gms/internal/measurement/y2;

.field public c:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/google/android/gms/internal/measurement/x2;->c:Z

    const/4 v0, 0x0

    .line 3
    iput-object v0, p0, Lcom/google/android/gms/internal/measurement/x2;->a:Landroid/content/Context;

    .line 4
    iput-object v0, p0, Lcom/google/android/gms/internal/measurement/x2;->b:Lcom/google/android/gms/internal/measurement/y2;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 6
    iput-boolean v0, p0, Lcom/google/android/gms/internal/measurement/x2;->c:Z

    .line 7
    iput-object p1, p0, Lcom/google/android/gms/internal/measurement/x2;->a:Landroid/content/Context;

    .line 8
    new-instance p1, Lcom/google/android/gms/internal/measurement/y2;

    const/4 v0, 0x0

    .line 9
    invoke-direct {p1, v0}, Landroid/database/ContentObserver;-><init>(Landroid/os/Handler;)V

    .line 10
    iput-object p1, p0, Lcom/google/android/gms/internal/measurement/x2;->b:Lcom/google/android/gms/internal/measurement/y2;

    return-void
.end method


# virtual methods
.method public final n(Ljava/lang/String;)Ljava/lang/Object;
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/measurement/x2;->a:Landroid/content/Context;

    .line 2
    .line 3
    if-eqz v0, :cond_9

    .line 4
    .line 5
    sget-boolean v1, Lcom/google/android/gms/internal/measurement/o2;->b:Z

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    goto :goto_3

    .line 11
    :cond_0
    const-class v1, Lcom/google/android/gms/internal/measurement/o2;

    .line 12
    .line 13
    monitor-enter v1

    .line 14
    :try_start_0
    sget-boolean v3, Lcom/google/android/gms/internal/measurement/o2;->b:Z

    .line 15
    .line 16
    if-eqz v3, :cond_1

    .line 17
    .line 18
    monitor-exit v1

    .line 19
    goto :goto_3

    .line 20
    :catchall_0
    move-exception p0

    .line 21
    goto :goto_5

    .line 22
    :cond_1
    move v3, v2

    .line 23
    :goto_0
    const/4 v4, 0x2

    .line 24
    const/4 v5, 0x0

    .line 25
    const/4 v6, 0x0

    .line 26
    if-gt v3, v4, :cond_4

    .line 27
    .line 28
    sget-object v4, Lcom/google/android/gms/internal/measurement/o2;->a:Landroid/os/UserManager;

    .line 29
    .line 30
    if-nez v4, :cond_2

    .line 31
    .line 32
    const-class v4, Landroid/os/UserManager;

    .line 33
    .line 34
    invoke-virtual {v0, v4}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v4

    .line 38
    check-cast v4, Landroid/os/UserManager;

    .line 39
    .line 40
    sput-object v4, Lcom/google/android/gms/internal/measurement/o2;->a:Landroid/os/UserManager;

    .line 41
    .line 42
    :cond_2
    sget-object v4, Lcom/google/android/gms/internal/measurement/o2;->a:Landroid/os/UserManager;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 43
    .line 44
    if-nez v4, :cond_3

    .line 45
    .line 46
    goto :goto_2

    .line 47
    :cond_3
    :try_start_1
    invoke-virtual {v4}, Landroid/os/UserManager;->isUserUnlocked()Z

    .line 48
    .line 49
    .line 50
    move-result v7

    .line 51
    if-nez v7, :cond_5

    .line 52
    .line 53
    invoke-static {}, Landroid/os/Process;->myUserHandle()Landroid/os/UserHandle;

    .line 54
    .line 55
    .line 56
    move-result-object v7

    .line 57
    invoke-virtual {v4, v7}, Landroid/os/UserManager;->isUserRunning(Landroid/os/UserHandle;)Z

    .line 58
    .line 59
    .line 60
    move-result v0
    :try_end_1
    .catch Ljava/lang/NullPointerException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 61
    if-nez v0, :cond_4

    .line 62
    .line 63
    goto :goto_1

    .line 64
    :catch_0
    :try_start_2
    sput-object v5, Lcom/google/android/gms/internal/measurement/o2;->a:Landroid/os/UserManager;

    .line 65
    .line 66
    add-int/lit8 v3, v3, 0x1

    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_4
    move v2, v6

    .line 70
    :cond_5
    :goto_1
    if-eqz v2, :cond_6

    .line 71
    .line 72
    sput-object v5, Lcom/google/android/gms/internal/measurement/o2;->a:Landroid/os/UserManager;

    .line 73
    .line 74
    :cond_6
    :goto_2
    if-eqz v2, :cond_7

    .line 75
    .line 76
    sput-boolean v2, Lcom/google/android/gms/internal/measurement/o2;->b:Z

    .line 77
    .line 78
    :cond_7
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 79
    :goto_3
    if-nez v2, :cond_8

    .line 80
    .line 81
    goto :goto_6

    .line 82
    :cond_8
    :try_start_3
    new-instance v0, LV/P;

    .line 83
    .line 84
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 85
    .line 86
    .line 87
    iput-object p0, v0, LV/P;->a:Ljava/lang/Object;

    .line 88
    .line 89
    iput-object p1, v0, LV/P;->b:Ljava/io/Serializable;
    :try_end_3
    .catch Ljava/lang/IllegalStateException; {:try_start_3 .. :try_end_3} :catch_2
    .catch Ljava/lang/SecurityException; {:try_start_3 .. :try_end_3} :catch_2
    .catch Ljava/lang/NullPointerException; {:try_start_3 .. :try_end_3} :catch_2

    .line 90
    .line 91
    :try_start_4
    invoke-virtual {v0}, LV/P;->b()Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object p0
    :try_end_4
    .catch Ljava/lang/SecurityException; {:try_start_4 .. :try_end_4} :catch_1
    .catch Ljava/lang/IllegalStateException; {:try_start_4 .. :try_end_4} :catch_2
    .catch Ljava/lang/NullPointerException; {:try_start_4 .. :try_end_4} :catch_2

    .line 95
    goto :goto_4

    .line 96
    :catch_1
    :try_start_5
    invoke-static {}, Landroid/os/Binder;->clearCallingIdentity()J

    .line 97
    .line 98
    .line 99
    move-result-wide p0
    :try_end_5
    .catch Ljava/lang/IllegalStateException; {:try_start_5 .. :try_end_5} :catch_2
    .catch Ljava/lang/SecurityException; {:try_start_5 .. :try_end_5} :catch_2
    .catch Ljava/lang/NullPointerException; {:try_start_5 .. :try_end_5} :catch_2

    .line 100
    :try_start_6
    invoke-virtual {v0}, LV/P;->b()Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 104
    :try_start_7
    invoke-static {p0, p1}, Landroid/os/Binder;->restoreCallingIdentity(J)V

    .line 105
    .line 106
    .line 107
    move-object p0, v0

    .line 108
    :goto_4
    check-cast p0, Ljava/lang/String;

    .line 109
    .line 110
    return-object p0

    .line 111
    :catchall_1
    move-exception v0

    .line 112
    invoke-static {p0, p1}, Landroid/os/Binder;->restoreCallingIdentity(J)V

    .line 113
    .line 114
    .line 115
    throw v0
    :try_end_7
    .catch Ljava/lang/IllegalStateException; {:try_start_7 .. :try_end_7} :catch_2
    .catch Ljava/lang/SecurityException; {:try_start_7 .. :try_end_7} :catch_2
    .catch Ljava/lang/NullPointerException; {:try_start_7 .. :try_end_7} :catch_2

    .line 116
    :goto_5
    :try_start_8
    monitor-exit v1
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 117
    throw p0

    .line 118
    :catch_2
    :cond_9
    :goto_6
    const/4 p0, 0x0

    .line 119
    return-object p0
.end method
