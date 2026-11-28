.class public final Ls6/D;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/content/ServiceConnection;


# instance fields
.field public final a:Ls6/d;

.field public final b:Lcom/google/android/gms/internal/play_billing/t;

.field public final c:Lcom/google/android/gms/internal/play_billing/t;

.field public final synthetic d:Lcom/android/billingclient/api/b;


# direct methods
.method public constructor <init>(Lcom/android/billingclient/api/b;Ls6/d;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    iput-object p1, p0, Ls6/D;->d:Lcom/android/billingclient/api/b;

    .line 8
    .line 9
    new-instance v0, Lcom/google/android/gms/internal/play_billing/t;

    .line 10
    .line 11
    iget-object p1, p1, Lcom/android/billingclient/api/b;->H:Lcom/google/android/gms/internal/play_billing/w;

    .line 12
    .line 13
    invoke-direct {v0, p1}, Lcom/google/android/gms/internal/play_billing/t;-><init>(Lcom/google/android/gms/internal/play_billing/w;)V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Ls6/D;->b:Lcom/google/android/gms/internal/play_billing/t;

    .line 17
    .line 18
    new-instance v0, Lcom/google/android/gms/internal/play_billing/t;

    .line 19
    .line 20
    invoke-direct {v0, p1}, Lcom/google/android/gms/internal/play_billing/t;-><init>(Lcom/google/android/gms/internal/play_billing/w;)V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Ls6/D;->c:Lcom/google/android/gms/internal/play_billing/t;

    .line 24
    .line 25
    iput-object p2, p0, Ls6/D;->a:Ls6/d;

    .line 26
    .line 27
    return-void
.end method


# virtual methods
.method public final a(Z)Ljava/lang/Long;
    .locals 8

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    if-eqz p1, :cond_2

    .line 4
    .line 5
    :try_start_0
    iget-object p1, p0, Ls6/D;->d:Lcom/android/billingclient/api/b;

    .line 6
    .line 7
    iget-object p1, p1, Lcom/android/billingclient/api/b;->a:Ljava/lang/Object;

    .line 8
    .line 9
    monitor-enter p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 10
    :try_start_1
    iget-object p0, p0, Ls6/D;->b:Lcom/google/android/gms/internal/play_billing/t;

    .line 11
    .line 12
    iget-boolean v2, p0, Lcom/google/android/gms/internal/play_billing/t;->b:Z

    .line 13
    .line 14
    if-eqz v2, :cond_1

    .line 15
    .line 16
    iget-object v2, p0, Lcom/google/android/gms/internal/play_billing/t;->a:Lcom/google/android/gms/internal/play_billing/w;

    .line 17
    .line 18
    invoke-virtual {v2}, Lcom/google/android/gms/internal/play_billing/w;->a()J

    .line 19
    .line 20
    .line 21
    move-result-wide v2

    .line 22
    iget-boolean v4, p0, Lcom/google/android/gms/internal/play_billing/t;->b:Z

    .line 23
    .line 24
    if-eqz v4, :cond_0

    .line 25
    .line 26
    iput-boolean v0, p0, Lcom/google/android/gms/internal/play_billing/t;->b:Z

    .line 27
    .line 28
    iget-wide v4, p0, Lcom/google/android/gms/internal/play_billing/t;->c:J

    .line 29
    .line 30
    iget-wide v6, p0, Lcom/google/android/gms/internal/play_billing/t;->d:J

    .line 31
    .line 32
    sub-long/2addr v2, v6

    .line 33
    add-long/2addr v2, v4

    .line 34
    iput-wide v2, p0, Lcom/google/android/gms/internal/play_billing/t;->c:J

    .line 35
    .line 36
    sget-object p0, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 37
    .line 38
    sget-object v0, Ljava/util/concurrent/TimeUnit;->NANOSECONDS:Ljava/util/concurrent/TimeUnit;

    .line 39
    .line 40
    invoke-virtual {p0, v2, v3, v0}, Ljava/util/concurrent/TimeUnit;->convert(JLjava/util/concurrent/TimeUnit;)J

    .line 41
    .line 42
    .line 43
    move-result-wide v2

    .line 44
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    monitor-exit p1

    .line 49
    return-object p0

    .line 50
    :catchall_0
    move-exception p0

    .line 51
    goto :goto_0

    .line 52
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 53
    .line 54
    const-string v0, "This stopwatch is already stopped."

    .line 55
    .line 56
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    throw p0

    .line 60
    :cond_1
    monitor-exit p1

    .line 61
    return-object v1

    .line 62
    :goto_0
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 63
    :try_start_2
    throw p0

    .line 64
    :cond_2
    iget-object p1, p0, Ls6/D;->d:Lcom/android/billingclient/api/b;

    .line 65
    .line 66
    iget-object p1, p1, Lcom/android/billingclient/api/b;->a:Ljava/lang/Object;

    .line 67
    .line 68
    monitor-enter p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 69
    :try_start_3
    iget-object p0, p0, Ls6/D;->c:Lcom/google/android/gms/internal/play_billing/t;

    .line 70
    .line 71
    iget-boolean v2, p0, Lcom/google/android/gms/internal/play_billing/t;->b:Z

    .line 72
    .line 73
    if-eqz v2, :cond_4

    .line 74
    .line 75
    iget-object v2, p0, Lcom/google/android/gms/internal/play_billing/t;->a:Lcom/google/android/gms/internal/play_billing/w;

    .line 76
    .line 77
    invoke-virtual {v2}, Lcom/google/android/gms/internal/play_billing/w;->a()J

    .line 78
    .line 79
    .line 80
    move-result-wide v2

    .line 81
    iget-boolean v4, p0, Lcom/google/android/gms/internal/play_billing/t;->b:Z

    .line 82
    .line 83
    if-eqz v4, :cond_3

    .line 84
    .line 85
    iput-boolean v0, p0, Lcom/google/android/gms/internal/play_billing/t;->b:Z

    .line 86
    .line 87
    iget-wide v4, p0, Lcom/google/android/gms/internal/play_billing/t;->c:J

    .line 88
    .line 89
    iget-wide v6, p0, Lcom/google/android/gms/internal/play_billing/t;->d:J

    .line 90
    .line 91
    sub-long/2addr v2, v6

    .line 92
    add-long/2addr v2, v4

    .line 93
    iput-wide v2, p0, Lcom/google/android/gms/internal/play_billing/t;->c:J

    .line 94
    .line 95
    sget-object p0, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 96
    .line 97
    sget-object v0, Ljava/util/concurrent/TimeUnit;->NANOSECONDS:Ljava/util/concurrent/TimeUnit;

    .line 98
    .line 99
    invoke-virtual {p0, v2, v3, v0}, Ljava/util/concurrent/TimeUnit;->convert(JLjava/util/concurrent/TimeUnit;)J

    .line 100
    .line 101
    .line 102
    move-result-wide v2

    .line 103
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 104
    .line 105
    .line 106
    move-result-object p0

    .line 107
    monitor-exit p1

    .line 108
    return-object p0

    .line 109
    :catchall_1
    move-exception p0

    .line 110
    goto :goto_1

    .line 111
    :cond_3
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 112
    .line 113
    const-string v0, "This stopwatch is already stopped."

    .line 114
    .line 115
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    throw p0

    .line 119
    :cond_4
    monitor-exit p1

    .line 120
    return-object v1

    .line 121
    :goto_1
    monitor-exit p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 122
    :try_start_4
    throw p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 123
    :catchall_2
    const-string p0, "BillingClient"

    .line 124
    .line 125
    invoke-static {p0}, Lcom/google/android/gms/internal/play_billing/C;->h(Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    return-object v1
.end method

.method public final b(Lcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;Ljava/lang/String;ZI)V
    .locals 2

    .line 1
    :try_start_0
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/B2;->u()Lcom/google/android/gms/internal/play_billing/y2;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p1, Lcom/android/billingclient/api/d;->a:I

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/google/android/gms/internal/play_billing/y2;->h(I)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p1, Lcom/android/billingclient/api/d;->c:Ljava/lang/String;

    .line 11
    .line 12
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/l1;->e()V

    .line 13
    .line 14
    .line 15
    iget-object v1, v0, Lcom/google/android/gms/internal/play_billing/l1;->b:Lcom/google/android/gms/internal/play_billing/p1;

    .line 16
    .line 17
    check-cast v1, Lcom/google/android/gms/internal/play_billing/B2;

    .line 18
    .line 19
    invoke-static {v1, p1}, Lcom/google/android/gms/internal/play_billing/B2;->w(Lcom/google/android/gms/internal/play_billing/B2;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, p2}, Lcom/google/android/gms/internal/play_billing/y2;->g(Lcom/google/android/gms/internal/play_billing/A2;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/l1;->e()V

    .line 26
    .line 27
    .line 28
    iget-object p1, v0, Lcom/google/android/gms/internal/play_billing/l1;->b:Lcom/google/android/gms/internal/play_billing/p1;

    .line 29
    .line 30
    check-cast p1, Lcom/google/android/gms/internal/play_billing/B2;

    .line 31
    .line 32
    invoke-static {p1, p5}, Lcom/google/android/gms/internal/play_billing/B2;->x(Lcom/google/android/gms/internal/play_billing/B2;I)V

    .line 33
    .line 34
    .line 35
    if-eqz p3, :cond_0

    .line 36
    .line 37
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/l1;->e()V

    .line 38
    .line 39
    .line 40
    iget-object p1, v0, Lcom/google/android/gms/internal/play_billing/l1;->b:Lcom/google/android/gms/internal/play_billing/p1;

    .line 41
    .line 42
    check-cast p1, Lcom/google/android/gms/internal/play_billing/B2;

    .line 43
    .line 44
    invoke-static {p1, p3}, Lcom/google/android/gms/internal/play_billing/B2;->v(Lcom/google/android/gms/internal/play_billing/B2;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    :cond_0
    invoke-virtual {p0, p4}, Ls6/D;->a(Z)Ljava/lang/Long;

    .line 48
    .line 49
    .line 50
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 51
    iget-object p0, p0, Ls6/D;->d:Lcom/android/billingclient/api/b;

    .line 52
    .line 53
    if-eqz p4, :cond_2

    .line 54
    .line 55
    :try_start_1
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/k3;->t()Lcom/google/android/gms/internal/play_billing/j3;

    .line 56
    .line 57
    .line 58
    move-result-object p2

    .line 59
    const/4 p3, 0x0

    .line 60
    invoke-virtual {p2, p3}, Lcom/google/android/gms/internal/play_billing/j3;->g(Z)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p2}, Lcom/google/android/gms/internal/play_billing/j3;->h()V

    .line 64
    .line 65
    .line 66
    invoke-virtual {p2}, Lcom/google/android/gms/internal/play_billing/l1;->e()V

    .line 67
    .line 68
    .line 69
    iget-object p3, p2, Lcom/google/android/gms/internal/play_billing/l1;->b:Lcom/google/android/gms/internal/play_billing/p1;

    .line 70
    .line 71
    check-cast p3, Lcom/google/android/gms/internal/play_billing/k3;

    .line 72
    .line 73
    invoke-static {p3, p5}, Lcom/google/android/gms/internal/play_billing/k3;->x(Lcom/google/android/gms/internal/play_billing/k3;I)V

    .line 74
    .line 75
    .line 76
    if-eqz p1, :cond_1

    .line 77
    .line 78
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 79
    .line 80
    .line 81
    move-result-wide p3

    .line 82
    invoke-virtual {p2}, Lcom/google/android/gms/internal/play_billing/l1;->e()V

    .line 83
    .line 84
    .line 85
    iget-object p1, p2, Lcom/google/android/gms/internal/play_billing/l1;->b:Lcom/google/android/gms/internal/play_billing/p1;

    .line 86
    .line 87
    check-cast p1, Lcom/google/android/gms/internal/play_billing/k3;

    .line 88
    .line 89
    invoke-static {p1, p3, p4}, Lcom/google/android/gms/internal/play_billing/k3;->w(Lcom/google/android/gms/internal/play_billing/k3;J)V

    .line 90
    .line 91
    .line 92
    :cond_1
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/u2;->w()Lcom/google/android/gms/internal/play_billing/t2;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    invoke-virtual {p1, v0}, Lcom/google/android/gms/internal/play_billing/t2;->g(Lcom/google/android/gms/internal/play_billing/y2;)V

    .line 97
    .line 98
    .line 99
    const/4 p3, 0x6

    .line 100
    invoke-virtual {p1, p3}, Lcom/google/android/gms/internal/play_billing/t2;->i(I)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {p1, p2}, Lcom/google/android/gms/internal/play_billing/t2;->h(Lcom/google/android/gms/internal/play_billing/j3;)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {p1}, Lcom/google/android/gms/internal/play_billing/l1;->b()Lcom/google/android/gms/internal/play_billing/p1;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    check-cast p1, Lcom/google/android/gms/internal/play_billing/u2;

    .line 111
    .line 112
    invoke-virtual {p0, p1}, Lcom/android/billingclient/api/b;->B(Lcom/google/android/gms/internal/play_billing/u2;)V

    .line 113
    .line 114
    .line 115
    return-void

    .line 116
    :cond_2
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/f3;->t()Lcom/google/android/gms/internal/play_billing/e3;

    .line 117
    .line 118
    .line 119
    move-result-object p2

    .line 120
    invoke-virtual {p2}, Lcom/google/android/gms/internal/play_billing/l1;->e()V

    .line 121
    .line 122
    .line 123
    iget-object p3, p2, Lcom/google/android/gms/internal/play_billing/l1;->b:Lcom/google/android/gms/internal/play_billing/p1;

    .line 124
    .line 125
    check-cast p3, Lcom/google/android/gms/internal/play_billing/f3;

    .line 126
    .line 127
    invoke-virtual {v0}, Lcom/google/android/gms/internal/play_billing/l1;->b()Lcom/google/android/gms/internal/play_billing/p1;

    .line 128
    .line 129
    .line 130
    move-result-object p4

    .line 131
    check-cast p4, Lcom/google/android/gms/internal/play_billing/B2;

    .line 132
    .line 133
    invoke-static {p3, p4}, Lcom/google/android/gms/internal/play_billing/f3;->u(Lcom/google/android/gms/internal/play_billing/f3;Lcom/google/android/gms/internal/play_billing/B2;)V

    .line 134
    .line 135
    .line 136
    if-eqz p1, :cond_3

    .line 137
    .line 138
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 139
    .line 140
    .line 141
    move-result-wide p3

    .line 142
    invoke-virtual {p2}, Lcom/google/android/gms/internal/play_billing/l1;->e()V

    .line 143
    .line 144
    .line 145
    iget-object p1, p2, Lcom/google/android/gms/internal/play_billing/l1;->b:Lcom/google/android/gms/internal/play_billing/p1;

    .line 146
    .line 147
    check-cast p1, Lcom/google/android/gms/internal/play_billing/f3;

    .line 148
    .line 149
    invoke-static {p1, p3, p4}, Lcom/google/android/gms/internal/play_billing/f3;->v(Lcom/google/android/gms/internal/play_billing/f3;J)V

    .line 150
    .line 151
    .line 152
    :cond_3
    iget-object p0, p0, Lcom/android/billingclient/api/b;->h:Ls6/T;

    .line 153
    .line 154
    invoke-virtual {p2}, Lcom/google/android/gms/internal/play_billing/l1;->b()Lcom/google/android/gms/internal/play_billing/p1;

    .line 155
    .line 156
    .line 157
    move-result-object p1

    .line 158
    check-cast p1, Lcom/google/android/gms/internal/play_billing/f3;

    .line 159
    .line 160
    invoke-virtual {p0, p1}, Ls6/T;->h(Lcom/google/android/gms/internal/play_billing/f3;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 161
    .line 162
    .line 163
    return-void

    .line 164
    :catchall_0
    const-string p0, "BillingClient"

    .line 165
    .line 166
    invoke-static {p0}, Lcom/google/android/gms/internal/play_billing/C;->h(Ljava/lang/String;)V

    .line 167
    .line 168
    .line 169
    return-void
.end method

.method public final c(IZ)V
    .locals 4

    .line 1
    :try_start_0
    invoke-virtual {p0, p2}, Ls6/D;->a(Z)Ljava/lang/Long;

    .line 2
    .line 3
    .line 4
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    const/4 v1, 0x0

    .line 6
    iget-object p0, p0, Ls6/D;->d:Lcom/android/billingclient/api/b;

    .line 7
    .line 8
    if-eqz p2, :cond_1

    .line 9
    .line 10
    :try_start_1
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/x2;->u()Lcom/google/android/gms/internal/play_billing/w2;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    invoke-virtual {p2}, Lcom/google/android/gms/internal/play_billing/l1;->e()V

    .line 15
    .line 16
    .line 17
    iget-object v2, p2, Lcom/google/android/gms/internal/play_billing/l1;->b:Lcom/google/android/gms/internal/play_billing/p1;

    .line 18
    .line 19
    check-cast v2, Lcom/google/android/gms/internal/play_billing/x2;

    .line 20
    .line 21
    const/4 v3, 0x6

    .line 22
    invoke-static {v2, v3}, Lcom/google/android/gms/internal/play_billing/x2;->t(Lcom/google/android/gms/internal/play_billing/x2;I)V

    .line 23
    .line 24
    .line 25
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/k3;->t()Lcom/google/android/gms/internal/play_billing/j3;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-virtual {v2, v1}, Lcom/google/android/gms/internal/play_billing/j3;->g(Z)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v2}, Lcom/google/android/gms/internal/play_billing/j3;->h()V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v2}, Lcom/google/android/gms/internal/play_billing/l1;->e()V

    .line 36
    .line 37
    .line 38
    iget-object v1, v2, Lcom/google/android/gms/internal/play_billing/l1;->b:Lcom/google/android/gms/internal/play_billing/p1;

    .line 39
    .line 40
    check-cast v1, Lcom/google/android/gms/internal/play_billing/k3;

    .line 41
    .line 42
    invoke-static {v1, p1}, Lcom/google/android/gms/internal/play_billing/k3;->x(Lcom/google/android/gms/internal/play_billing/k3;I)V

    .line 43
    .line 44
    .line 45
    if-eqz v0, :cond_0

    .line 46
    .line 47
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 48
    .line 49
    .line 50
    move-result-wide v0

    .line 51
    invoke-virtual {v2}, Lcom/google/android/gms/internal/play_billing/l1;->e()V

    .line 52
    .line 53
    .line 54
    iget-object p1, v2, Lcom/google/android/gms/internal/play_billing/l1;->b:Lcom/google/android/gms/internal/play_billing/p1;

    .line 55
    .line 56
    check-cast p1, Lcom/google/android/gms/internal/play_billing/k3;

    .line 57
    .line 58
    invoke-static {p1, v0, v1}, Lcom/google/android/gms/internal/play_billing/k3;->w(Lcom/google/android/gms/internal/play_billing/k3;J)V

    .line 59
    .line 60
    .line 61
    :cond_0
    invoke-virtual {p2}, Lcom/google/android/gms/internal/play_billing/l1;->e()V

    .line 62
    .line 63
    .line 64
    iget-object p1, p2, Lcom/google/android/gms/internal/play_billing/l1;->b:Lcom/google/android/gms/internal/play_billing/p1;

    .line 65
    .line 66
    check-cast p1, Lcom/google/android/gms/internal/play_billing/x2;

    .line 67
    .line 68
    invoke-virtual {v2}, Lcom/google/android/gms/internal/play_billing/l1;->b()Lcom/google/android/gms/internal/play_billing/p1;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    check-cast v0, Lcom/google/android/gms/internal/play_billing/k3;

    .line 73
    .line 74
    invoke-static {p1, v0}, Lcom/google/android/gms/internal/play_billing/x2;->z(Lcom/google/android/gms/internal/play_billing/x2;Lcom/google/android/gms/internal/play_billing/k3;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {p2}, Lcom/google/android/gms/internal/play_billing/l1;->b()Lcom/google/android/gms/internal/play_billing/p1;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    check-cast p1, Lcom/google/android/gms/internal/play_billing/x2;

    .line 82
    .line 83
    invoke-virtual {p0, p1}, Lcom/android/billingclient/api/b;->C(Lcom/google/android/gms/internal/play_billing/x2;)V

    .line 84
    .line 85
    .line 86
    return-void

    .line 87
    :cond_1
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/f3;->t()Lcom/google/android/gms/internal/play_billing/e3;

    .line 88
    .line 89
    .line 90
    move-result-object p2

    .line 91
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/B2;->u()Lcom/google/android/gms/internal/play_billing/y2;

    .line 92
    .line 93
    .line 94
    move-result-object v2

    .line 95
    invoke-virtual {v2, v1}, Lcom/google/android/gms/internal/play_billing/y2;->h(I)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {v2}, Lcom/google/android/gms/internal/play_billing/l1;->e()V

    .line 99
    .line 100
    .line 101
    iget-object v1, v2, Lcom/google/android/gms/internal/play_billing/l1;->b:Lcom/google/android/gms/internal/play_billing/p1;

    .line 102
    .line 103
    check-cast v1, Lcom/google/android/gms/internal/play_billing/B2;

    .line 104
    .line 105
    invoke-static {v1, p1}, Lcom/google/android/gms/internal/play_billing/B2;->x(Lcom/google/android/gms/internal/play_billing/B2;I)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {p2}, Lcom/google/android/gms/internal/play_billing/l1;->e()V

    .line 109
    .line 110
    .line 111
    iget-object p1, p2, Lcom/google/android/gms/internal/play_billing/l1;->b:Lcom/google/android/gms/internal/play_billing/p1;

    .line 112
    .line 113
    check-cast p1, Lcom/google/android/gms/internal/play_billing/f3;

    .line 114
    .line 115
    invoke-virtual {v2}, Lcom/google/android/gms/internal/play_billing/l1;->b()Lcom/google/android/gms/internal/play_billing/p1;

    .line 116
    .line 117
    .line 118
    move-result-object v1

    .line 119
    check-cast v1, Lcom/google/android/gms/internal/play_billing/B2;

    .line 120
    .line 121
    invoke-static {p1, v1}, Lcom/google/android/gms/internal/play_billing/f3;->u(Lcom/google/android/gms/internal/play_billing/f3;Lcom/google/android/gms/internal/play_billing/B2;)V

    .line 122
    .line 123
    .line 124
    if-eqz v0, :cond_2

    .line 125
    .line 126
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 127
    .line 128
    .line 129
    move-result-wide v0

    .line 130
    invoke-virtual {p2}, Lcom/google/android/gms/internal/play_billing/l1;->e()V

    .line 131
    .line 132
    .line 133
    iget-object p1, p2, Lcom/google/android/gms/internal/play_billing/l1;->b:Lcom/google/android/gms/internal/play_billing/p1;

    .line 134
    .line 135
    check-cast p1, Lcom/google/android/gms/internal/play_billing/f3;

    .line 136
    .line 137
    invoke-static {p1, v0, v1}, Lcom/google/android/gms/internal/play_billing/f3;->v(Lcom/google/android/gms/internal/play_billing/f3;J)V

    .line 138
    .line 139
    .line 140
    :cond_2
    iget-object p0, p0, Lcom/android/billingclient/api/b;->h:Ls6/T;

    .line 141
    .line 142
    invoke-virtual {p2}, Lcom/google/android/gms/internal/play_billing/l1;->b()Lcom/google/android/gms/internal/play_billing/p1;

    .line 143
    .line 144
    .line 145
    move-result-object p1

    .line 146
    check-cast p1, Lcom/google/android/gms/internal/play_billing/f3;

    .line 147
    .line 148
    invoke-virtual {p0, p1}, Ls6/T;->h(Lcom/google/android/gms/internal/play_billing/f3;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 149
    .line 150
    .line 151
    return-void

    .line 152
    :catchall_0
    const-string p0, "BillingClient"

    .line 153
    .line 154
    invoke-static {p0}, Lcom/google/android/gms/internal/play_billing/C;->h(Ljava/lang/String;)V

    .line 155
    .line 156
    .line 157
    return-void
.end method

.method public final d(Lcom/android/billingclient/api/d;)V
    .locals 3

    .line 1
    iget-object v0, p0, Ls6/D;->d:Lcom/android/billingclient/api/b;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/android/billingclient/api/b;->a:Ljava/lang/Object;

    .line 4
    .line 5
    monitor-enter v1

    .line 6
    :try_start_0
    iget v0, v0, Lcom/android/billingclient/api/b;->b:I

    .line 7
    .line 8
    const/4 v2, 0x3

    .line 9
    if-ne v0, v2, :cond_0

    .line 10
    .line 11
    monitor-exit v1

    .line 12
    return-void

    .line 13
    :catchall_0
    move-exception p0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    :try_start_1
    iget-object p0, p0, Ls6/D;->a:Ls6/d;

    .line 17
    .line 18
    invoke-interface {p0, p1}, Ls6/d;->onBillingSetupFinished(Lcom/android/billingclient/api/d;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :catchall_1
    const-string p0, "BillingClient"

    .line 23
    .line 24
    invoke-static {p0}, Lcom/google/android/gms/internal/play_billing/C;->h(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :goto_0
    :try_start_2
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 29
    throw p0
.end method

.method public final e(Ljava/lang/Exception;ZI)V
    .locals 8

    .line 1
    const-string v0, "BillingClient"

    .line 2
    .line 3
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/C;->h(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of v0, p1, Landroid/os/DeadObjectException;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    sget-object v1, Lcom/google/android/gms/internal/play_billing/A2;->zzbB:Lcom/google/android/gms/internal/play_billing/A2;

    .line 11
    .line 12
    :goto_0
    move-object v4, v1

    .line 13
    goto :goto_1

    .line 14
    :cond_0
    instance-of v1, p1, Landroid/os/RemoteException;

    .line 15
    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    sget-object v1, Lcom/google/android/gms/internal/play_billing/A2;->zzbD:Lcom/google/android/gms/internal/play_billing/A2;

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    instance-of v1, p1, Ljava/lang/SecurityException;

    .line 22
    .line 23
    if-eqz v1, :cond_2

    .line 24
    .line 25
    sget-object v1, Lcom/google/android/gms/internal/play_billing/A2;->zzbC:Lcom/google/android/gms/internal/play_billing/A2;

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_2
    sget-object v1, Lcom/google/android/gms/internal/play_billing/A2;->zzbA:Lcom/google/android/gms/internal/play_billing/A2;

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :goto_1
    invoke-static {p1}, Ls6/O;->a(Ljava/lang/Exception;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v5

    .line 35
    const/4 p1, 0x0

    .line 36
    iget-object v1, p0, Ls6/D;->d:Lcom/android/billingclient/api/b;

    .line 37
    .line 38
    invoke-virtual {v1, p1}, Lcom/android/billingclient/api/b;->E(I)V

    .line 39
    .line 40
    .line 41
    if-eqz v0, :cond_3

    .line 42
    .line 43
    sget-object p1, Lcom/android/billingclient/api/i;->j:Lcom/android/billingclient/api/d;

    .line 44
    .line 45
    :goto_2
    move-object v2, p0

    .line 46
    move-object v3, p1

    .line 47
    move v6, p2

    .line 48
    move v7, p3

    .line 49
    goto :goto_3

    .line 50
    :cond_3
    sget-object p1, Lcom/android/billingclient/api/i;->h:Lcom/android/billingclient/api/d;

    .line 51
    .line 52
    goto :goto_2

    .line 53
    :goto_3
    invoke-virtual/range {v2 .. v7}, Ls6/D;->b(Lcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;Ljava/lang/String;ZI)V

    .line 54
    .line 55
    .line 56
    if-eqz v0, :cond_4

    .line 57
    .line 58
    sget-object p0, Lcom/android/billingclient/api/i;->j:Lcom/android/billingclient/api/d;

    .line 59
    .line 60
    goto :goto_4

    .line 61
    :cond_4
    sget-object p0, Lcom/android/billingclient/api/i;->h:Lcom/android/billingclient/api/d;

    .line 62
    .line 63
    :goto_4
    invoke-virtual {v2, p0}, Ls6/D;->d(Lcom/android/billingclient/api/d;)V

    .line 64
    .line 65
    .line 66
    return-void
.end method

.method public final f(Ljava/lang/Exception;Z)V
    .locals 8

    .line 1
    const-string v0, "BillingClient"

    .line 2
    .line 3
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/C;->h(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of v0, p1, Landroid/os/DeadObjectException;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    sget-object v1, Lcom/google/android/gms/internal/play_billing/A2;->zzaM:Lcom/google/android/gms/internal/play_billing/A2;

    .line 11
    .line 12
    :goto_0
    move-object v4, v1

    .line 13
    goto :goto_1

    .line 14
    :cond_0
    instance-of v1, p1, Landroid/os/RemoteException;

    .line 15
    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    sget-object v1, Lcom/google/android/gms/internal/play_billing/A2;->zzaL:Lcom/google/android/gms/internal/play_billing/A2;

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    instance-of v1, p1, Ljava/lang/SecurityException;

    .line 22
    .line 23
    if-eqz v1, :cond_2

    .line 24
    .line 25
    sget-object v1, Lcom/google/android/gms/internal/play_billing/A2;->zzaN:Lcom/google/android/gms/internal/play_billing/A2;

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_2
    sget-object v1, Lcom/google/android/gms/internal/play_billing/A2;->zzP:Lcom/google/android/gms/internal/play_billing/A2;

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :goto_1
    sget-object v1, Lcom/google/android/gms/internal/play_billing/A2;->zzP:Lcom/google/android/gms/internal/play_billing/A2;

    .line 32
    .line 33
    invoke-virtual {v4, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    if-eqz v1, :cond_3

    .line 38
    .line 39
    invoke-static {p1}, Ls6/O;->a(Ljava/lang/Exception;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    :goto_2
    move-object v5, p1

    .line 44
    goto :goto_3

    .line 45
    :cond_3
    const/4 p1, 0x0

    .line 46
    goto :goto_2

    .line 47
    :goto_3
    const/4 p1, 0x0

    .line 48
    iget-object v1, p0, Ls6/D;->d:Lcom/android/billingclient/api/b;

    .line 49
    .line 50
    invoke-virtual {v1, p1}, Lcom/android/billingclient/api/b;->E(I)V

    .line 51
    .line 52
    .line 53
    if-eqz v0, :cond_4

    .line 54
    .line 55
    sget-object p1, Lcom/android/billingclient/api/i;->j:Lcom/android/billingclient/api/d;

    .line 56
    .line 57
    :goto_4
    move-object v3, p1

    .line 58
    goto :goto_5

    .line 59
    :cond_4
    sget-object p1, Lcom/android/billingclient/api/i;->h:Lcom/android/billingclient/api/d;

    .line 60
    .line 61
    goto :goto_4

    .line 62
    :goto_5
    const/4 v7, 0x0

    .line 63
    move-object v2, p0

    .line 64
    move v6, p2

    .line 65
    invoke-virtual/range {v2 .. v7}, Ls6/D;->b(Lcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;Ljava/lang/String;ZI)V

    .line 66
    .line 67
    .line 68
    if-eqz v0, :cond_5

    .line 69
    .line 70
    sget-object p0, Lcom/android/billingclient/api/i;->j:Lcom/android/billingclient/api/d;

    .line 71
    .line 72
    goto :goto_6

    .line 73
    :cond_5
    sget-object p0, Lcom/android/billingclient/api/i;->h:Lcom/android/billingclient/api/d;

    .line 74
    .line 75
    :goto_6
    invoke-virtual {v2, p0}, Ls6/D;->d(Lcom/android/billingclient/api/d;)V

    .line 76
    .line 77
    .line 78
    return-void
.end method

.method public final onBindingDied(Landroid/content/ComponentName;)V
    .locals 4

    .line 1
    const-string p1, "BillingClient"

    .line 2
    .line 3
    sget v0, Lcom/google/android/gms/internal/play_billing/C;->a:I

    .line 4
    .line 5
    const/4 v0, 0x5

    .line 6
    invoke-static {p1, v0}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 7
    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    :try_start_0
    iget-object v0, p0, Ls6/D;->d:Lcom/android/billingclient/api/b;

    .line 11
    .line 12
    iget-object v1, v0, Lcom/android/billingclient/api/b;->a:Ljava/lang/Object;

    .line 13
    .line 14
    monitor-enter v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 15
    :try_start_1
    iget v2, v0, Lcom/android/billingclient/api/b;->b:I

    .line 16
    .line 17
    const/4 v3, 0x1

    .line 18
    if-ne v2, v3, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move v3, p1

    .line 22
    :goto_0
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 23
    if-eqz v3, :cond_1

    .line 24
    .line 25
    :try_start_2
    iget-object v0, v0, Lcom/android/billingclient/api/b;->h:Ls6/T;

    .line 26
    .line 27
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/u2;->w()Lcom/google/android/gms/internal/play_billing/t2;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    const/4 v2, 0x6

    .line 32
    invoke-virtual {v1, v2}, Lcom/google/android/gms/internal/play_billing/t2;->i(I)V

    .line 33
    .line 34
    .line 35
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/B2;->u()Lcom/google/android/gms/internal/play_billing/y2;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    sget-object v3, Lcom/google/android/gms/internal/play_billing/A2;->zzbf:Lcom/google/android/gms/internal/play_billing/A2;

    .line 40
    .line 41
    invoke-virtual {v2, v3}, Lcom/google/android/gms/internal/play_billing/y2;->g(Lcom/google/android/gms/internal/play_billing/A2;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v1, v2}, Lcom/google/android/gms/internal/play_billing/t2;->g(Lcom/google/android/gms/internal/play_billing/y2;)V

    .line 45
    .line 46
    .line 47
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/k3;->t()Lcom/google/android/gms/internal/play_billing/j3;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    invoke-virtual {v2, p1}, Lcom/google/android/gms/internal/play_billing/j3;->g(Z)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v2}, Lcom/google/android/gms/internal/play_billing/j3;->h()V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v1, v2}, Lcom/google/android/gms/internal/play_billing/t2;->h(Lcom/google/android/gms/internal/play_billing/j3;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v1}, Lcom/google/android/gms/internal/play_billing/l1;->b()Lcom/google/android/gms/internal/play_billing/p1;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    check-cast v1, Lcom/google/android/gms/internal/play_billing/u2;

    .line 65
    .line 66
    invoke-virtual {v0, v1}, Ls6/T;->a(Lcom/google/android/gms/internal/play_billing/u2;)V

    .line 67
    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_1
    iget-object v0, v0, Lcom/android/billingclient/api/b;->h:Ls6/T;

    .line 71
    .line 72
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/D2;->t()Lcom/google/android/gms/internal/play_billing/D2;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 77
    .line 78
    .line 79
    :try_start_3
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/X2;->v()Lcom/google/android/gms/internal/play_billing/W2;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    iget-object v3, v0, Ls6/T;->b:Lcom/google/android/gms/internal/play_billing/L2;

    .line 84
    .line 85
    invoke-virtual {v2, v3}, Lcom/google/android/gms/internal/play_billing/W2;->g(Lcom/google/android/gms/internal/play_billing/L2;)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v2}, Lcom/google/android/gms/internal/play_billing/l1;->e()V

    .line 89
    .line 90
    .line 91
    iget-object v3, v2, Lcom/google/android/gms/internal/play_billing/l1;->b:Lcom/google/android/gms/internal/play_billing/p1;

    .line 92
    .line 93
    check-cast v3, Lcom/google/android/gms/internal/play_billing/X2;

    .line 94
    .line 95
    invoke-static {v3, v1}, Lcom/google/android/gms/internal/play_billing/X2;->y(Lcom/google/android/gms/internal/play_billing/X2;Lcom/google/android/gms/internal/play_billing/D2;)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {v2}, Lcom/google/android/gms/internal/play_billing/l1;->b()Lcom/google/android/gms/internal/play_billing/p1;

    .line 99
    .line 100
    .line 101
    move-result-object v1

    .line 102
    check-cast v1, Lcom/google/android/gms/internal/play_billing/X2;

    .line 103
    .line 104
    iget-object v0, v0, Ls6/T;->c:Ls6/U;

    .line 105
    .line 106
    invoke-virtual {v0, v1}, Ls6/U;->a(Lcom/google/android/gms/internal/play_billing/X2;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 107
    .line 108
    .line 109
    goto :goto_1

    .line 110
    :catchall_0
    :try_start_4
    const-string v0, "BillingLogger"

    .line 111
    .line 112
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/C;->h(Ljava/lang/String;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 113
    .line 114
    .line 115
    goto :goto_1

    .line 116
    :catchall_1
    move-exception v0

    .line 117
    :try_start_5
    monitor-exit v1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 118
    :try_start_6
    throw v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 119
    :catchall_2
    const-string v0, "BillingClient"

    .line 120
    .line 121
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/C;->h(Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    :goto_1
    iget-object v0, p0, Ls6/D;->d:Lcom/android/billingclient/api/b;

    .line 125
    .line 126
    iget-object v1, v0, Lcom/android/billingclient/api/b;->a:Ljava/lang/Object;

    .line 127
    .line 128
    monitor-enter v1

    .line 129
    :try_start_7
    iget v2, v0, Lcom/android/billingclient/api/b;->b:I

    .line 130
    .line 131
    const/4 v3, 0x3

    .line 132
    if-eq v2, v3, :cond_3

    .line 133
    .line 134
    iget v2, v0, Lcom/android/billingclient/api/b;->b:I

    .line 135
    .line 136
    if-nez v2, :cond_2

    .line 137
    .line 138
    goto :goto_2

    .line 139
    :cond_2
    invoke-virtual {v0, p1}, Lcom/android/billingclient/api/b;->E(I)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {v0}, Lcom/android/billingclient/api/b;->G()V

    .line 143
    .line 144
    .line 145
    monitor-exit v1
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_4

    .line 146
    :try_start_8
    iget-object p0, p0, Ls6/D;->a:Ls6/d;

    .line 147
    .line 148
    invoke-interface {p0}, Ls6/d;->onBillingServiceDisconnected()V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_3

    .line 149
    .line 150
    .line 151
    goto :goto_3

    .line 152
    :catchall_3
    const-string p0, "BillingClient"

    .line 153
    .line 154
    invoke-static {p0}, Lcom/google/android/gms/internal/play_billing/C;->h(Ljava/lang/String;)V

    .line 155
    .line 156
    .line 157
    return-void

    .line 158
    :catchall_4
    move-exception p0

    .line 159
    goto :goto_4

    .line 160
    :cond_3
    :goto_2
    :try_start_9
    monitor-exit v1

    .line 161
    :goto_3
    return-void

    .line 162
    :goto_4
    monitor-exit v1
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 163
    throw p0
.end method

.method public final onServiceConnected(Landroid/content/ComponentName;Landroid/os/IBinder;)V
    .locals 8

    .line 1
    const-string p1, "BillingClient"

    .line 2
    .line 3
    const-string v0, "Billing service connected."

    .line 4
    .line 5
    invoke-static {p1, v0}, Lcom/google/android/gms/internal/play_billing/C;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Ls6/D;->d:Lcom/android/billingclient/api/b;

    .line 9
    .line 10
    iget-object v1, p1, Lcom/android/billingclient/api/b;->a:Ljava/lang/Object;

    .line 11
    .line 12
    monitor-enter v1

    .line 13
    :try_start_0
    iget v0, p1, Lcom/android/billingclient/api/b;->b:I

    .line 14
    .line 15
    const/4 v2, 0x3

    .line 16
    if-ne v0, v2, :cond_0

    .line 17
    .line 18
    monitor-exit v1

    .line 19
    return-void

    .line 20
    :catchall_0
    move-exception v0

    .line 21
    move-object p0, v0

    .line 22
    goto :goto_1

    .line 23
    :cond_0
    sget v0, Lcom/google/android/gms/internal/play_billing/e;->f:I

    .line 24
    .line 25
    if-nez p2, :cond_1

    .line 26
    .line 27
    const/4 p2, 0x0

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    const-string v0, "com.android.vending.billing.IInAppBillingService"

    .line 30
    .line 31
    invoke-interface {p2, v0}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    instance-of v3, v2, Lcom/google/android/gms/internal/play_billing/f;

    .line 36
    .line 37
    if-eqz v3, :cond_2

    .line 38
    .line 39
    move-object p2, v2

    .line 40
    check-cast p2, Lcom/google/android/gms/internal/play_billing/f;

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_2
    new-instance v2, Lcom/google/android/gms/internal/play_billing/d;

    .line 44
    .line 45
    invoke-direct {v2, p2, v0}, Lcom/google/android/gms/internal/play_billing/h;-><init>(Landroid/os/IBinder;Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    move-object p2, v2

    .line 49
    :goto_0
    iput-object p2, p1, Lcom/android/billingclient/api/b;->i:Lcom/google/android/gms/internal/play_billing/f;

    .line 50
    .line 51
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 52
    new-instance v2, Ls6/B;

    .line 53
    .line 54
    invoke-direct {v2, p0}, Ls6/B;-><init>(Ls6/D;)V

    .line 55
    .line 56
    .line 57
    new-instance v5, Ls6/C;

    .line 58
    .line 59
    invoke-direct {v5, p0}, Ls6/C;-><init>(Ls6/D;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p1}, Lcom/android/billingclient/api/b;->i()Landroid/os/Handler;

    .line 63
    .line 64
    .line 65
    move-result-object v6

    .line 66
    invoke-virtual {p1}, Lcom/android/billingclient/api/b;->g()Ljava/util/concurrent/ExecutorService;

    .line 67
    .line 68
    .line 69
    move-result-object v7

    .line 70
    const-wide/16 v3, 0x7530

    .line 71
    .line 72
    invoke-static/range {v2 .. v7}, Lcom/android/billingclient/api/b;->h(Ljava/util/concurrent/Callable;JLjava/lang/Runnable;Landroid/os/Handler;Ljava/util/concurrent/ExecutorService;)Ljava/util/concurrent/Future;

    .line 73
    .line 74
    .line 75
    move-result-object p2

    .line 76
    if-nez p2, :cond_3

    .line 77
    .line 78
    invoke-virtual {p1}, Lcom/android/billingclient/api/b;->l()Lcom/android/billingclient/api/d;

    .line 79
    .line 80
    .line 81
    move-result-object p2

    .line 82
    sget-object v0, Lcom/google/android/gms/internal/play_billing/A2;->zzy:Lcom/google/android/gms/internal/play_billing/A2;

    .line 83
    .line 84
    invoke-virtual {p1, p2, v0}, Lcom/android/billingclient/api/b;->D(Lcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p0, p2}, Ls6/D;->d(Lcom/android/billingclient/api/d;)V

    .line 88
    .line 89
    .line 90
    :cond_3
    return-void

    .line 91
    :goto_1
    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 92
    throw p0
.end method

.method public final onServiceDisconnected(Landroid/content/ComponentName;)V
    .locals 6

    .line 1
    const-string p1, "BillingClient"

    .line 2
    .line 3
    sget v0, Lcom/google/android/gms/internal/play_billing/C;->a:I

    .line 4
    .line 5
    const/4 v0, 0x5

    .line 6
    invoke-static {p1, v0}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 7
    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    :try_start_0
    iget-object v0, p0, Ls6/D;->d:Lcom/android/billingclient/api/b;

    .line 11
    .line 12
    iget-object v1, v0, Lcom/android/billingclient/api/b;->a:Ljava/lang/Object;

    .line 13
    .line 14
    monitor-enter v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 15
    :try_start_1
    iget v2, v0, Lcom/android/billingclient/api/b;->b:I

    .line 16
    .line 17
    const/4 v3, 0x1

    .line 18
    if-ne v2, v3, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move v3, p1

    .line 22
    :goto_0
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 23
    if-eqz v3, :cond_1

    .line 24
    .line 25
    :try_start_2
    iget-object v0, v0, Lcom/android/billingclient/api/b;->h:Ls6/T;

    .line 26
    .line 27
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/u2;->w()Lcom/google/android/gms/internal/play_billing/t2;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    const/4 v2, 0x6

    .line 32
    invoke-virtual {v1, v2}, Lcom/google/android/gms/internal/play_billing/t2;->i(I)V

    .line 33
    .line 34
    .line 35
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/B2;->u()Lcom/google/android/gms/internal/play_billing/y2;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    sget-object v3, Lcom/google/android/gms/internal/play_billing/A2;->zzbe:Lcom/google/android/gms/internal/play_billing/A2;

    .line 40
    .line 41
    invoke-virtual {v2, v3}, Lcom/google/android/gms/internal/play_billing/y2;->g(Lcom/google/android/gms/internal/play_billing/A2;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v1, v2}, Lcom/google/android/gms/internal/play_billing/t2;->g(Lcom/google/android/gms/internal/play_billing/y2;)V

    .line 45
    .line 46
    .line 47
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/k3;->t()Lcom/google/android/gms/internal/play_billing/j3;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    invoke-virtual {v2, p1}, Lcom/google/android/gms/internal/play_billing/j3;->g(Z)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v2}, Lcom/google/android/gms/internal/play_billing/j3;->h()V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v1, v2}, Lcom/google/android/gms/internal/play_billing/t2;->h(Lcom/google/android/gms/internal/play_billing/j3;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v1}, Lcom/google/android/gms/internal/play_billing/l1;->b()Lcom/google/android/gms/internal/play_billing/p1;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    check-cast v1, Lcom/google/android/gms/internal/play_billing/u2;

    .line 65
    .line 66
    invoke-virtual {v0, v1}, Ls6/T;->a(Lcom/google/android/gms/internal/play_billing/u2;)V

    .line 67
    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_1
    iget-object v0, v0, Lcom/android/billingclient/api/b;->h:Ls6/T;

    .line 71
    .line 72
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/i3;->t()Lcom/google/android/gms/internal/play_billing/i3;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 77
    .line 78
    .line 79
    if-nez v1, :cond_2

    .line 80
    .line 81
    goto :goto_1

    .line 82
    :cond_2
    :try_start_3
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/X2;->v()Lcom/google/android/gms/internal/play_billing/W2;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    iget-object v3, v0, Ls6/T;->b:Lcom/google/android/gms/internal/play_billing/L2;

    .line 87
    .line 88
    invoke-virtual {v2, v3}, Lcom/google/android/gms/internal/play_billing/W2;->g(Lcom/google/android/gms/internal/play_billing/L2;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {v2}, Lcom/google/android/gms/internal/play_billing/l1;->e()V

    .line 92
    .line 93
    .line 94
    iget-object v3, v2, Lcom/google/android/gms/internal/play_billing/l1;->b:Lcom/google/android/gms/internal/play_billing/p1;

    .line 95
    .line 96
    check-cast v3, Lcom/google/android/gms/internal/play_billing/X2;

    .line 97
    .line 98
    invoke-static {v3, v1}, Lcom/google/android/gms/internal/play_billing/X2;->u(Lcom/google/android/gms/internal/play_billing/X2;Lcom/google/android/gms/internal/play_billing/i3;)V

    .line 99
    .line 100
    .line 101
    iget-object v0, v0, Ls6/T;->c:Ls6/U;

    .line 102
    .line 103
    invoke-virtual {v2}, Lcom/google/android/gms/internal/play_billing/l1;->b()Lcom/google/android/gms/internal/play_billing/p1;

    .line 104
    .line 105
    .line 106
    move-result-object v1

    .line 107
    check-cast v1, Lcom/google/android/gms/internal/play_billing/X2;

    .line 108
    .line 109
    invoke-virtual {v0, v1}, Ls6/U;->a(Lcom/google/android/gms/internal/play_billing/X2;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 110
    .line 111
    .line 112
    goto :goto_1

    .line 113
    :catchall_0
    :try_start_4
    const-string v0, "BillingLogger"

    .line 114
    .line 115
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/C;->h(Ljava/lang/String;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 116
    .line 117
    .line 118
    goto :goto_1

    .line 119
    :catchall_1
    move-exception v0

    .line 120
    :try_start_5
    monitor-exit v1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 121
    :try_start_6
    throw v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 122
    :catchall_2
    const-string v0, "BillingClient"

    .line 123
    .line 124
    invoke-static {v0}, Lcom/google/android/gms/internal/play_billing/C;->h(Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    :goto_1
    iget-object v0, p0, Ls6/D;->d:Lcom/android/billingclient/api/b;

    .line 128
    .line 129
    iget-object v1, v0, Lcom/android/billingclient/api/b;->a:Ljava/lang/Object;

    .line 130
    .line 131
    monitor-enter v1

    .line 132
    :try_start_7
    sget-boolean v2, LGj/a;->e:Z

    .line 133
    .line 134
    const-wide/16 v3, 0x0

    .line 135
    .line 136
    const/4 v5, 0x3

    .line 137
    if-eqz v2, :cond_5

    .line 138
    .line 139
    iget v2, v0, Lcom/android/billingclient/api/b;->b:I

    .line 140
    .line 141
    if-eq v2, v5, :cond_4

    .line 142
    .line 143
    iget v2, v0, Lcom/android/billingclient/api/b;->b:I

    .line 144
    .line 145
    if-nez v2, :cond_3

    .line 146
    .line 147
    goto :goto_2

    .line 148
    :cond_3
    iget-object v2, p0, Ls6/D;->c:Lcom/google/android/gms/internal/play_billing/t;

    .line 149
    .line 150
    iput-wide v3, v2, Lcom/google/android/gms/internal/play_billing/t;->c:J

    .line 151
    .line 152
    iput-boolean p1, v2, Lcom/google/android/gms/internal/play_billing/t;->b:Z

    .line 153
    .line 154
    invoke-virtual {v2}, Lcom/google/android/gms/internal/play_billing/t;->a()V

    .line 155
    .line 156
    .line 157
    goto :goto_3

    .line 158
    :catchall_3
    move-exception p0

    .line 159
    goto :goto_5

    .line 160
    :cond_4
    :goto_2
    monitor-exit v1

    .line 161
    goto :goto_4

    .line 162
    :cond_5
    iget-object v2, p0, Ls6/D;->c:Lcom/google/android/gms/internal/play_billing/t;

    .line 163
    .line 164
    iput-wide v3, v2, Lcom/google/android/gms/internal/play_billing/t;->c:J

    .line 165
    .line 166
    iput-boolean p1, v2, Lcom/google/android/gms/internal/play_billing/t;->b:Z

    .line 167
    .line 168
    invoke-virtual {v2}, Lcom/google/android/gms/internal/play_billing/t;->a()V

    .line 169
    .line 170
    .line 171
    iget v2, v0, Lcom/android/billingclient/api/b;->b:I

    .line 172
    .line 173
    if-ne v2, v5, :cond_6

    .line 174
    .line 175
    monitor-exit v1

    .line 176
    goto :goto_4

    .line 177
    :cond_6
    :goto_3
    invoke-virtual {v0, p1}, Lcom/android/billingclient/api/b;->E(I)V

    .line 178
    .line 179
    .line 180
    monitor-exit v1
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 181
    :try_start_8
    iget-object p0, p0, Ls6/D;->a:Ls6/d;

    .line 182
    .line 183
    invoke-interface {p0}, Ls6/d;->onBillingServiceDisconnected()V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 184
    .line 185
    .line 186
    :goto_4
    return-void

    .line 187
    :catchall_4
    const-string p0, "BillingClient"

    .line 188
    .line 189
    invoke-static {p0}, Lcom/google/android/gms/internal/play_billing/C;->h(Ljava/lang/String;)V

    .line 190
    .line 191
    .line 192
    return-void

    .line 193
    :goto_5
    :try_start_9
    monitor-exit v1
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_3

    .line 194
    throw p0
.end method
