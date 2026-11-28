.class public final Lcom/google/android/gms/internal/measurement/F0;
.super Lcom/google/android/gms/internal/measurement/C0$a;
.source "MusicApp"


# instance fields
.field public final synthetic e:Landroid/content/Context;

.field public final synthetic f:Landroid/os/Bundle;

.field public final synthetic g:Lcom/google/android/gms/internal/measurement/C0;


# direct methods
.method public constructor <init>(Lcom/google/android/gms/internal/measurement/C0;Landroid/content/Context;Landroid/os/Bundle;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lcom/google/android/gms/internal/measurement/F0;->e:Landroid/content/Context;

    .line 2
    .line 3
    iput-object p3, p0, Lcom/google/android/gms/internal/measurement/F0;->f:Landroid/os/Bundle;

    .line 4
    .line 5
    iput-object p1, p0, Lcom/google/android/gms/internal/measurement/F0;->g:Lcom/google/android/gms/internal/measurement/C0;

    .line 6
    .line 7
    const/4 p2, 0x1

    .line 8
    invoke-direct {p0, p1, p2}, Lcom/google/android/gms/internal/measurement/C0$a;-><init>(Lcom/google/android/gms/internal/measurement/C0;Z)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 17

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    const-string v2, "com.google.android.gms.measurement.dynamite"

    .line 4
    .line 5
    const/4 v3, 0x1

    .line 6
    const/4 v4, 0x0

    .line 7
    :try_start_0
    iget-object v0, v1, Lcom/google/android/gms/internal/measurement/F0;->g:Lcom/google/android/gms/internal/measurement/C0;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    iget-object v0, v1, Lcom/google/android/gms/internal/measurement/F0;->e:Landroid/content/Context;

    .line 13
    .line 14
    invoke-static {v0}, Lne/m;->h(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    iget-object v5, v1, Lcom/google/android/gms/internal/measurement/F0;->g:Lcom/google/android/gms/internal/measurement/C0;

    .line 18
    .line 19
    iget-object v0, v1, Lcom/google/android/gms/internal/measurement/F0;->e:Landroid/content/Context;

    .line 20
    .line 21
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    .line 22
    .line 23
    .line 24
    const/4 v12, 0x0

    .line 25
    :try_start_1
    sget-object v6, Lcom/google/android/gms/dynamite/DynamiteModule;->c:Lcom/google/android/gms/dynamite/c;

    .line 26
    .line 27
    invoke-static {v0, v6, v2}, Lcom/google/android/gms/dynamite/DynamiteModule;->c(Landroid/content/Context;Lcom/google/android/gms/dynamite/DynamiteModule$b;Ljava/lang/String;)Lcom/google/android/gms/dynamite/DynamiteModule;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    const-string v6, "com.google.android.gms.measurement.internal.AppMeasurementDynamiteService"

    .line 32
    .line 33
    invoke-virtual {v0, v6}, Lcom/google/android/gms/dynamite/DynamiteModule;->b(Ljava/lang/String;)Landroid/os/IBinder;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/n0;->asInterface(Landroid/os/IBinder;)Lcom/google/android/gms/internal/measurement/k0;

    .line 38
    .line 39
    .line 40
    move-result-object v0
    :try_end_1
    .catch Lcom/google/android/gms/dynamite/DynamiteModule$a; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 41
    goto :goto_0

    .line 42
    :catch_0
    move-exception v0

    .line 43
    :try_start_2
    invoke-virtual {v5, v0, v3, v4}, Lcom/google/android/gms/internal/measurement/C0;->c(Ljava/lang/Exception;ZZ)V

    .line 44
    .line 45
    .line 46
    move-object v0, v12

    .line 47
    :goto_0
    iput-object v0, v5, Lcom/google/android/gms/internal/measurement/C0;->h:Lcom/google/android/gms/internal/measurement/k0;

    .line 48
    .line 49
    iget-object v0, v1, Lcom/google/android/gms/internal/measurement/F0;->g:Lcom/google/android/gms/internal/measurement/C0;

    .line 50
    .line 51
    iget-object v0, v0, Lcom/google/android/gms/internal/measurement/C0;->h:Lcom/google/android/gms/internal/measurement/k0;

    .line 52
    .line 53
    if-nez v0, :cond_0

    .line 54
    .line 55
    iget-object v0, v1, Lcom/google/android/gms/internal/measurement/F0;->g:Lcom/google/android/gms/internal/measurement/C0;

    .line 56
    .line 57
    iget-object v0, v0, Lcom/google/android/gms/internal/measurement/C0;->a:Ljava/lang/String;

    .line 58
    .line 59
    goto :goto_3

    .line 60
    :catch_1
    move-exception v0

    .line 61
    goto :goto_2

    .line 62
    :cond_0
    iget-object v0, v1, Lcom/google/android/gms/internal/measurement/F0;->e:Landroid/content/Context;

    .line 63
    .line 64
    invoke-static {v0, v2}, Lcom/google/android/gms/dynamite/DynamiteModule;->a(Landroid/content/Context;Ljava/lang/String;)I

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    iget-object v5, v1, Lcom/google/android/gms/internal/measurement/F0;->e:Landroid/content/Context;

    .line 69
    .line 70
    invoke-static {v5, v2, v4}, Lcom/google/android/gms/dynamite/DynamiteModule;->d(Landroid/content/Context;Ljava/lang/String;Z)I

    .line 71
    .line 72
    .line 73
    move-result v2

    .line 74
    invoke-static {v0, v2}, Ljava/lang/Math;->max(II)I

    .line 75
    .line 76
    .line 77
    move-result v5

    .line 78
    if-ge v2, v0, :cond_1

    .line 79
    .line 80
    move v11, v3

    .line 81
    goto :goto_1

    .line 82
    :cond_1
    move v11, v4

    .line 83
    :goto_1
    new-instance v6, Lcom/google/android/gms/internal/measurement/x0;

    .line 84
    .line 85
    int-to-long v9, v5

    .line 86
    iget-object v15, v1, Lcom/google/android/gms/internal/measurement/F0;->f:Landroid/os/Bundle;

    .line 87
    .line 88
    iget-object v0, v1, Lcom/google/android/gms/internal/measurement/F0;->e:Landroid/content/Context;

    .line 89
    .line 90
    invoke-static {v0}, LRe/M0;->a(Landroid/content/Context;)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v16

    .line 94
    const-wide/32 v7, 0x1ccf3

    .line 95
    .line 96
    .line 97
    const/4 v14, 0x0

    .line 98
    const/4 v13, 0x0

    .line 99
    invoke-direct/range {v6 .. v16}, Lcom/google/android/gms/internal/measurement/x0;-><init>(JJZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    iget-object v0, v1, Lcom/google/android/gms/internal/measurement/F0;->g:Lcom/google/android/gms/internal/measurement/C0;

    .line 103
    .line 104
    iget-object v0, v0, Lcom/google/android/gms/internal/measurement/C0;->h:Lcom/google/android/gms/internal/measurement/k0;

    .line 105
    .line 106
    invoke-static {v0}, Lne/m;->h(Ljava/lang/Object;)V

    .line 107
    .line 108
    .line 109
    iget-object v2, v1, Lcom/google/android/gms/internal/measurement/F0;->e:Landroid/content/Context;

    .line 110
    .line 111
    new-instance v5, Lve/b;

    .line 112
    .line 113
    invoke-direct {v5, v2}, Lve/b;-><init>(Ljava/lang/Object;)V

    .line 114
    .line 115
    .line 116
    iget-wide v7, v1, Lcom/google/android/gms/internal/measurement/C0$a;->a:J

    .line 117
    .line 118
    invoke-interface {v0, v5, v6, v7, v8}, Lcom/google/android/gms/internal/measurement/k0;->initialize(Lve/a;Lcom/google/android/gms/internal/measurement/x0;J)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    .line 119
    .line 120
    .line 121
    goto :goto_3

    .line 122
    :goto_2
    iget-object v1, v1, Lcom/google/android/gms/internal/measurement/F0;->g:Lcom/google/android/gms/internal/measurement/C0;

    .line 123
    .line 124
    invoke-virtual {v1, v0, v3, v4}, Lcom/google/android/gms/internal/measurement/C0;->c(Ljava/lang/Exception;ZZ)V

    .line 125
    .line 126
    .line 127
    :goto_3
    return-void
.end method
