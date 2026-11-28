.class public final LRe/r2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/app/Application$ActivityLifecycleCallbacks;


# instance fields
.field public final synthetic a:LRe/I1;


# direct methods
.method public constructor <init>(LRe/I1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LRe/r2;->a:LRe/I1;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(Lcom/google/android/gms/internal/measurement/A0;)V
    .locals 2

    .line 1
    iget-object p0, p0, LRe/r2;->a:LRe/I1;

    .line 2
    .line 3
    invoke-virtual {p0}, LRe/O;->i()LRe/F2;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    iget-object v0, p0, LRe/F2;->x:Ljava/lang/Object;

    .line 8
    .line 9
    monitor-enter v0

    .line 10
    :try_start_0
    iget-object v1, p0, LRe/F2;->g:Lcom/google/android/gms/internal/measurement/A0;

    .line 11
    .line 12
    invoke-static {v1, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    iput-object v1, p0, LRe/F2;->g:Lcom/google/android/gms/internal/measurement/A0;

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :catchall_0
    move-exception p0

    .line 23
    goto :goto_1

    .line 24
    :cond_0
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    iget-object v0, p0, LRe/u1;->a:LRe/R0;

    .line 26
    .line 27
    iget-object v0, v0, LRe/R0;->g:LRe/j;

    .line 28
    .line 29
    invoke-virtual {v0}, LRe/j;->t()Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-nez v0, :cond_1

    .line 34
    .line 35
    return-void

    .line 36
    :cond_1
    iget-object p0, p0, LRe/F2;->f:Ljava/util/concurrent/ConcurrentHashMap;

    .line 37
    .line 38
    iget p1, p1, Lcom/google/android/gms/internal/measurement/A0;->a:I

    .line 39
    .line 40
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-virtual {p0, p1}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    :goto_1
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 49
    throw p0
.end method

.method public final b(Lcom/google/android/gms/internal/measurement/A0;Landroid/os/Bundle;)V
    .locals 9

    .line 1
    iget-object v1, p0, LRe/r2;->a:LRe/I1;

    .line 2
    .line 3
    :try_start_0
    invoke-virtual {v1}, LRe/u1;->j()LRe/m0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v0, v0, LRe/m0;->H:LRe/o0;

    .line 8
    .line 9
    const-string v2, "onActivityCreated"

    .line 10
    .line 11
    invoke-virtual {v0, v2}, LRe/o0;->b(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p1, Lcom/google/android/gms/internal/measurement/A0;->c:Landroid/content/Intent;
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    invoke-virtual {v1}, LRe/O;->i()LRe/F2;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-virtual {p0, p1, p2}, LRe/F2;->s(Lcom/google/android/gms/internal/measurement/A0;Landroid/os/Bundle;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    :try_start_1
    invoke-virtual {v0}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    if-eqz v2, :cond_1

    .line 31
    .line 32
    invoke-virtual {v2}, Landroid/net/Uri;->isHierarchical()Z

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    if-eqz v3, :cond_1

    .line 37
    .line 38
    :goto_0
    move-object v6, v2

    .line 39
    goto :goto_1

    .line 40
    :catchall_0
    move-exception v0

    .line 41
    move-object p0, v0

    .line 42
    goto/16 :goto_8

    .line 43
    .line 44
    :catch_0
    move-exception v0

    .line 45
    move-object p0, v0

    .line 46
    goto :goto_7

    .line 47
    :cond_1
    invoke-virtual {v0}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    if-eqz v2, :cond_2

    .line 52
    .line 53
    const-string v3, "com.android.vending.referral_url"

    .line 54
    .line 55
    invoke-virtual {v2, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 60
    .line 61
    .line 62
    move-result v3

    .line 63
    if-nez v3, :cond_2

    .line 64
    .line 65
    invoke-static {v2}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    goto :goto_0

    .line 70
    :cond_2
    const/4 v2, 0x0

    .line 71
    goto :goto_0

    .line 72
    :goto_1
    if-eqz v6, :cond_6

    .line 73
    .line 74
    invoke-virtual {v6}, Landroid/net/Uri;->isHierarchical()Z

    .line 75
    .line 76
    .line 77
    move-result v2

    .line 78
    if-nez v2, :cond_3

    .line 79
    .line 80
    goto :goto_6

    .line 81
    :cond_3
    invoke-virtual {v1}, LRe/u1;->e()LRe/o4;

    .line 82
    .line 83
    .line 84
    invoke-static {v0}, LRe/o4;->S(Landroid/content/Intent;)Z

    .line 85
    .line 86
    .line 87
    move-result v0

    .line 88
    if-eqz v0, :cond_4

    .line 89
    .line 90
    const-string v0, "gs"

    .line 91
    .line 92
    :goto_2
    move-object v7, v0

    .line 93
    goto :goto_3

    .line 94
    :cond_4
    const-string v0, "auto"

    .line 95
    .line 96
    goto :goto_2

    .line 97
    :goto_3
    const-string v0, "referrer"

    .line 98
    .line 99
    invoke-virtual {v6, v0}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v8

    .line 103
    if-nez p2, :cond_5

    .line 104
    .line 105
    const/4 v0, 0x1

    .line 106
    :goto_4
    move v5, v0

    .line 107
    goto :goto_5

    .line 108
    :cond_5
    const/4 v0, 0x0

    .line 109
    goto :goto_4

    .line 110
    :goto_5
    invoke-virtual {v1}, LRe/u1;->k()LRe/O0;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    new-instance v3, LRe/t2;

    .line 115
    .line 116
    move-object v4, p0

    .line 117
    invoke-direct/range {v3 .. v8}, LRe/t2;-><init>(LRe/r2;ZLandroid/net/Uri;Ljava/lang/String;Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {v0, v3}, LRe/O0;->r(Ljava/lang/Runnable;)V
    :try_end_1
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 121
    .line 122
    .line 123
    invoke-virtual {v1}, LRe/O;->i()LRe/F2;

    .line 124
    .line 125
    .line 126
    move-result-object p0

    .line 127
    invoke-virtual {p0, p1, p2}, LRe/F2;->s(Lcom/google/android/gms/internal/measurement/A0;Landroid/os/Bundle;)V

    .line 128
    .line 129
    .line 130
    return-void

    .line 131
    :cond_6
    :goto_6
    invoke-virtual {v1}, LRe/O;->i()LRe/F2;

    .line 132
    .line 133
    .line 134
    move-result-object p0

    .line 135
    invoke-virtual {p0, p1, p2}, LRe/F2;->s(Lcom/google/android/gms/internal/measurement/A0;Landroid/os/Bundle;)V

    .line 136
    .line 137
    .line 138
    return-void

    .line 139
    :goto_7
    :try_start_2
    invoke-virtual {v1}, LRe/u1;->j()LRe/m0;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    iget-object v0, v0, LRe/m0;->f:LRe/o0;

    .line 144
    .line 145
    const-string v2, "Throwable caught in onActivityCreated"

    .line 146
    .line 147
    invoke-virtual {v0, p0, v2}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 148
    .line 149
    .line 150
    invoke-virtual {v1}, LRe/O;->i()LRe/F2;

    .line 151
    .line 152
    .line 153
    move-result-object p0

    .line 154
    invoke-virtual {p0, p1, p2}, LRe/F2;->s(Lcom/google/android/gms/internal/measurement/A0;Landroid/os/Bundle;)V

    .line 155
    .line 156
    .line 157
    return-void

    .line 158
    :goto_8
    invoke-virtual {v1}, LRe/O;->i()LRe/F2;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    invoke-virtual {v0, p1, p2}, LRe/F2;->s(Lcom/google/android/gms/internal/measurement/A0;Landroid/os/Bundle;)V

    .line 163
    .line 164
    .line 165
    throw p0
.end method

.method public final c(Lcom/google/android/gms/internal/measurement/A0;)V
    .locals 5

    .line 1
    iget-object v0, p0, LRe/r2;->a:LRe/I1;

    .line 2
    .line 3
    invoke-virtual {v0}, LRe/O;->i()LRe/F2;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, v0, LRe/F2;->x:Ljava/lang/Object;

    .line 8
    .line 9
    monitor-enter v1

    .line 10
    const/4 v2, 0x0

    .line 11
    :try_start_0
    iput-boolean v2, v0, LRe/F2;->l:Z

    .line 12
    .line 13
    const/4 v2, 0x1

    .line 14
    iput-boolean v2, v0, LRe/F2;->h:Z

    .line 15
    .line 16
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    iget-object v1, v0, LRe/u1;->a:LRe/R0;

    .line 18
    .line 19
    iget-object v1, v1, LRe/R0;->H:Lse/a;

    .line 20
    .line 21
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    .line 23
    .line 24
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 25
    .line 26
    .line 27
    move-result-wide v1

    .line 28
    iget-object v3, v0, LRe/u1;->a:LRe/R0;

    .line 29
    .line 30
    iget-object v3, v3, LRe/R0;->g:LRe/j;

    .line 31
    .line 32
    invoke-virtual {v3}, LRe/j;->t()Z

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    const/4 v4, 0x0

    .line 37
    if-nez v3, :cond_0

    .line 38
    .line 39
    iput-object v4, v0, LRe/F2;->c:LRe/D2;

    .line 40
    .line 41
    invoke-virtual {v0}, LRe/u1;->k()LRe/O0;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    new-instance v3, LRe/J2;

    .line 46
    .line 47
    invoke-direct {v3, v0, v1, v2}, LRe/J2;-><init>(LRe/F2;J)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p1, v3}, LRe/O0;->r(Ljava/lang/Runnable;)V

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_0
    invoke-virtual {v0, p1}, LRe/F2;->v(Lcom/google/android/gms/internal/measurement/A0;)LRe/D2;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    iget-object v3, v0, LRe/F2;->c:LRe/D2;

    .line 59
    .line 60
    iput-object v3, v0, LRe/F2;->d:LRe/D2;

    .line 61
    .line 62
    iput-object v4, v0, LRe/F2;->c:LRe/D2;

    .line 63
    .line 64
    invoke-virtual {v0}, LRe/u1;->k()LRe/O0;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    new-instance v4, LRe/I2;

    .line 69
    .line 70
    invoke-direct {v4, v0, p1, v1, v2}, LRe/I2;-><init>(LRe/F2;LRe/D2;J)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v3, v4}, LRe/O0;->r(Ljava/lang/Runnable;)V

    .line 74
    .line 75
    .line 76
    :goto_0
    iget-object p0, p0, LRe/r2;->a:LRe/I1;

    .line 77
    .line 78
    invoke-virtual {p0}, LRe/O;->l()LRe/B3;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    iget-object p1, p0, LRe/u1;->a:LRe/R0;

    .line 83
    .line 84
    iget-object p1, p1, LRe/R0;->H:Lse/a;

    .line 85
    .line 86
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 87
    .line 88
    .line 89
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 90
    .line 91
    .line 92
    move-result-wide v0

    .line 93
    invoke-virtual {p0}, LRe/u1;->k()LRe/O0;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    new-instance v2, LRe/D3;

    .line 98
    .line 99
    invoke-direct {v2, p0, v0, v1}, LRe/D3;-><init>(LRe/B3;J)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {p1, v2}, LRe/O0;->r(Ljava/lang/Runnable;)V

    .line 103
    .line 104
    .line 105
    return-void

    .line 106
    :catchall_0
    move-exception p0

    .line 107
    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 108
    throw p0
.end method

.method public final d(Lcom/google/android/gms/internal/measurement/A0;Landroid/os/Bundle;)V
    .locals 3

    .line 1
    iget-object p0, p0, LRe/r2;->a:LRe/I1;

    .line 2
    .line 3
    invoke-virtual {p0}, LRe/O;->i()LRe/F2;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    iget-object v0, p0, LRe/u1;->a:LRe/R0;

    .line 8
    .line 9
    iget-object v0, v0, LRe/R0;->g:LRe/j;

    .line 10
    .line 11
    invoke-virtual {v0}, LRe/j;->t()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    if-nez p2, :cond_1

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    iget-object p0, p0, LRe/F2;->f:Ljava/util/concurrent/ConcurrentHashMap;

    .line 22
    .line 23
    iget p1, p1, Lcom/google/android/gms/internal/measurement/A0;->a:I

    .line 24
    .line 25
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {p0, p1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    check-cast p0, LRe/D2;

    .line 34
    .line 35
    if-nez p0, :cond_2

    .line 36
    .line 37
    :goto_0
    return-void

    .line 38
    :cond_2
    new-instance p1, Landroid/os/Bundle;

    .line 39
    .line 40
    invoke-direct {p1}, Landroid/os/Bundle;-><init>()V

    .line 41
    .line 42
    .line 43
    const-string v0, "id"

    .line 44
    .line 45
    iget-wide v1, p0, LRe/D2;->c:J

    .line 46
    .line 47
    invoke-virtual {p1, v0, v1, v2}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 48
    .line 49
    .line 50
    const-string v0, "name"

    .line 51
    .line 52
    iget-object v1, p0, LRe/D2;->a:Ljava/lang/String;

    .line 53
    .line 54
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    const-string v0, "referrer_name"

    .line 58
    .line 59
    iget-object p0, p0, LRe/D2;->b:Ljava/lang/String;

    .line 60
    .line 61
    invoke-virtual {p1, v0, p0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    const-string p0, "com.google.app_measurement.screen_service"

    .line 65
    .line 66
    invoke-virtual {p2, p0, p1}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 67
    .line 68
    .line 69
    return-void
.end method

.method public final e(Lcom/google/android/gms/internal/measurement/A0;)V
    .locals 5

    .line 1
    iget-object v0, p0, LRe/r2;->a:LRe/I1;

    .line 2
    .line 3
    invoke-virtual {v0}, LRe/O;->l()LRe/B3;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, v0, LRe/u1;->a:LRe/R0;

    .line 8
    .line 9
    iget-object v1, v1, LRe/R0;->H:Lse/a;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 15
    .line 16
    .line 17
    move-result-wide v1

    .line 18
    invoke-virtual {v0}, LRe/u1;->k()LRe/O0;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    new-instance v4, LRe/A3;

    .line 23
    .line 24
    invoke-direct {v4, v0, v1, v2}, LRe/A3;-><init>(LRe/B3;J)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v3, v4}, LRe/O0;->r(Ljava/lang/Runnable;)V

    .line 28
    .line 29
    .line 30
    iget-object p0, p0, LRe/r2;->a:LRe/I1;

    .line 31
    .line 32
    invoke-virtual {p0}, LRe/O;->i()LRe/F2;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    iget-object v0, p0, LRe/F2;->x:Ljava/lang/Object;

    .line 37
    .line 38
    monitor-enter v0

    .line 39
    const/4 v1, 0x1

    .line 40
    :try_start_0
    iput-boolean v1, p0, LRe/F2;->l:Z

    .line 41
    .line 42
    iget-object v1, p0, LRe/F2;->g:Lcom/google/android/gms/internal/measurement/A0;

    .line 43
    .line 44
    invoke-static {p1, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    const/4 v2, 0x0

    .line 49
    if-nez v1, :cond_0

    .line 50
    .line 51
    iget-object v1, p0, LRe/F2;->x:Ljava/lang/Object;

    .line 52
    .line 53
    monitor-enter v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 54
    :try_start_1
    iput-object p1, p0, LRe/F2;->g:Lcom/google/android/gms/internal/measurement/A0;

    .line 55
    .line 56
    iput-boolean v2, p0, LRe/F2;->h:Z

    .line 57
    .line 58
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 59
    :try_start_2
    iget-object v1, p0, LRe/u1;->a:LRe/R0;

    .line 60
    .line 61
    iget-object v1, v1, LRe/R0;->g:LRe/j;

    .line 62
    .line 63
    invoke-virtual {v1}, LRe/j;->t()Z

    .line 64
    .line 65
    .line 66
    move-result v1

    .line 67
    if-eqz v1, :cond_0

    .line 68
    .line 69
    const/4 v1, 0x0

    .line 70
    iput-object v1, p0, LRe/F2;->j:LRe/D2;

    .line 71
    .line 72
    invoke-virtual {p0}, LRe/u1;->k()LRe/O0;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    new-instance v3, LRe/L2;

    .line 77
    .line 78
    invoke-direct {v3, p0}, LRe/L2;-><init>(LRe/F2;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v1, v3}, LRe/O0;->r(Ljava/lang/Runnable;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 82
    .line 83
    .line 84
    goto :goto_0

    .line 85
    :catchall_0
    move-exception p0

    .line 86
    goto :goto_1

    .line 87
    :catchall_1
    move-exception p0

    .line 88
    :try_start_3
    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 89
    :try_start_4
    throw p0

    .line 90
    :cond_0
    :goto_0
    monitor-exit v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 91
    iget-object v0, p0, LRe/u1;->a:LRe/R0;

    .line 92
    .line 93
    iget-object v0, v0, LRe/R0;->g:LRe/j;

    .line 94
    .line 95
    invoke-virtual {v0}, LRe/j;->t()Z

    .line 96
    .line 97
    .line 98
    move-result v0

    .line 99
    if-nez v0, :cond_1

    .line 100
    .line 101
    iget-object p1, p0, LRe/F2;->j:LRe/D2;

    .line 102
    .line 103
    iput-object p1, p0, LRe/F2;->c:LRe/D2;

    .line 104
    .line 105
    invoke-virtual {p0}, LRe/u1;->k()LRe/O0;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    new-instance v0, LRe/G2;

    .line 110
    .line 111
    const/4 v1, 0x0

    .line 112
    invoke-direct {v0, p0, v1}, LRe/G2;-><init>(Ljava/lang/Object;I)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {p1, v0}, LRe/O0;->r(Ljava/lang/Runnable;)V

    .line 116
    .line 117
    .line 118
    return-void

    .line 119
    :cond_1
    invoke-virtual {p0, p1}, LRe/F2;->v(Lcom/google/android/gms/internal/measurement/A0;)LRe/D2;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    iget-object p1, p1, Lcom/google/android/gms/internal/measurement/A0;->b:Ljava/lang/String;

    .line 124
    .line 125
    invoke-virtual {p0, p1, v0, v2}, LRe/F2;->t(Ljava/lang/String;LRe/D2;Z)V

    .line 126
    .line 127
    .line 128
    iget-object p0, p0, LRe/u1;->a:LRe/R0;

    .line 129
    .line 130
    iget-object p0, p0, LRe/R0;->Q:LRe/w;

    .line 131
    .line 132
    invoke-static {p0}, LRe/R0;->d(LRe/O;)V

    .line 133
    .line 134
    .line 135
    iget-object p1, p0, LRe/u1;->a:LRe/R0;

    .line 136
    .line 137
    iget-object p1, p1, LRe/R0;->H:Lse/a;

    .line 138
    .line 139
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 140
    .line 141
    .line 142
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 143
    .line 144
    .line 145
    move-result-wide v0

    .line 146
    invoke-virtual {p0}, LRe/u1;->k()LRe/O0;

    .line 147
    .line 148
    .line 149
    move-result-object p1

    .line 150
    new-instance v2, LRe/L;

    .line 151
    .line 152
    invoke-direct {v2, p0, v0, v1}, LRe/L;-><init>(LRe/w;J)V

    .line 153
    .line 154
    .line 155
    invoke-virtual {p1, v2}, LRe/O0;->r(Ljava/lang/Runnable;)V

    .line 156
    .line 157
    .line 158
    return-void

    .line 159
    :goto_1
    :try_start_5
    monitor-exit v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 160
    throw p0
.end method

.method public final onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-static {p1}, Lcom/google/android/gms/internal/measurement/A0;->a0(Landroid/app/Activity;)Lcom/google/android/gms/internal/measurement/A0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1, p2}, LRe/r2;->b(Lcom/google/android/gms/internal/measurement/A0;Landroid/os/Bundle;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final onActivityDestroyed(Landroid/app/Activity;)V
    .locals 0

    .line 1
    invoke-static {p1}, Lcom/google/android/gms/internal/measurement/A0;->a0(Landroid/app/Activity;)Lcom/google/android/gms/internal/measurement/A0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, LRe/r2;->a(Lcom/google/android/gms/internal/measurement/A0;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final onActivityPaused(Landroid/app/Activity;)V
    .locals 0

    .line 1
    invoke-static {p1}, Lcom/google/android/gms/internal/measurement/A0;->a0(Landroid/app/Activity;)Lcom/google/android/gms/internal/measurement/A0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, LRe/r2;->c(Lcom/google/android/gms/internal/measurement/A0;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final onActivityResumed(Landroid/app/Activity;)V
    .locals 0

    .line 1
    invoke-static {p1}, Lcom/google/android/gms/internal/measurement/A0;->a0(Landroid/app/Activity;)Lcom/google/android/gms/internal/measurement/A0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, LRe/r2;->e(Lcom/google/android/gms/internal/measurement/A0;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-static {p1}, Lcom/google/android/gms/internal/measurement/A0;->a0(Landroid/app/Activity;)Lcom/google/android/gms/internal/measurement/A0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1, p2}, LRe/r2;->d(Lcom/google/android/gms/internal/measurement/A0;Landroid/os/Bundle;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final onActivityStarted(Landroid/app/Activity;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onActivityStopped(Landroid/app/Activity;)V
    .locals 0

    .line 1
    return-void
.end method
