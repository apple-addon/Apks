.class public final LRe/l2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LRe/I1;Lcom/google/android/gms/internal/measurement/p0;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LRe/l2;->a:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LRe/l2;->b:Ljava/lang/Object;

    iput-object p1, p0, LRe/l2;->c:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lie/t;Landroid/os/IBinder;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LRe/l2;->a:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LRe/l2;->b:Ljava/lang/Object;

    iput-object p2, p0, LRe/l2;->c:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 8

    .line 1
    iget v0, p0, LRe/l2;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LRe/l2;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lie/t;

    .line 9
    .line 10
    iget-object p0, p0, LRe/l2;->c:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast p0, Landroid/os/IBinder;

    .line 13
    .line 14
    monitor-enter v0

    .line 15
    if-nez p0, :cond_0

    .line 16
    .line 17
    :try_start_0
    const-string p0, "Null service connection"

    .line 18
    .line 19
    invoke-virtual {v0, p0}, Lie/t;->a(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    goto :goto_0

    .line 24
    :catchall_0
    move-exception p0

    .line 25
    goto :goto_1

    .line 26
    :cond_0
    :try_start_1
    new-instance v1, Lie/u;

    .line 27
    .line 28
    invoke-direct {v1, p0}, Lie/u;-><init>(Landroid/os/IBinder;)V

    .line 29
    .line 30
    .line 31
    iput-object v1, v0, Lie/t;->c:Lie/u;
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 32
    .line 33
    const/4 p0, 0x2

    .line 34
    :try_start_2
    iput p0, v0, Lie/t;->a:I

    .line 35
    .line 36
    iget-object p0, v0, Lie/t;->f:Lie/z;

    .line 37
    .line 38
    iget-object p0, p0, Lie/z;->b:Ljava/util/concurrent/ScheduledExecutorService;

    .line 39
    .line 40
    new-instance v1, Lie/p;

    .line 41
    .line 42
    const/4 v2, 0x0

    .line 43
    invoke-direct {v1, v0, v2}, Lie/p;-><init>(Ljava/lang/Object;I)V

    .line 44
    .line 45
    .line 46
    invoke-interface {p0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 47
    .line 48
    .line 49
    monitor-exit v0

    .line 50
    goto :goto_0

    .line 51
    :catch_0
    move-exception p0

    .line 52
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    invoke-virtual {v0, p0}, Lie/t;->a(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    monitor-exit v0

    .line 60
    :goto_0
    return-void

    .line 61
    :goto_1
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 62
    throw p0

    .line 63
    :pswitch_0
    iget-object v0, p0, LRe/l2;->c:Ljava/lang/Object;

    .line 64
    .line 65
    check-cast v0, LRe/I1;

    .line 66
    .line 67
    invoke-virtual {v0}, LRe/O;->l()LRe/B3;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    invoke-virtual {v1}, LRe/u1;->d()LRe/x0;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    invoke-virtual {v2}, LRe/x0;->s()LRe/y1;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    sget-object v3, LRe/y1$a;->zzb:LRe/y1$a;

    .line 80
    .line 81
    invoke-virtual {v2, v3}, LRe/y1;->i(LRe/y1$a;)Z

    .line 82
    .line 83
    .line 84
    move-result v2

    .line 85
    const/4 v3, 0x0

    .line 86
    if-nez v2, :cond_2

    .line 87
    .line 88
    invoke-virtual {v1}, LRe/u1;->j()LRe/m0;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    const-string v2, "Analytics storage consent denied; will not get session id"

    .line 93
    .line 94
    iget-object v1, v1, LRe/m0;->l:LRe/o0;

    .line 95
    .line 96
    invoke-virtual {v1, v2}, LRe/o0;->b(Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    :cond_1
    :goto_2
    move-object v1, v3

    .line 100
    goto :goto_3

    .line 101
    :cond_2
    invoke-virtual {v1}, LRe/u1;->d()LRe/x0;

    .line 102
    .line 103
    .line 104
    move-result-object v2

    .line 105
    iget-object v4, v1, LRe/u1;->a:LRe/R0;

    .line 106
    .line 107
    iget-object v4, v4, LRe/R0;->H:Lse/a;

    .line 108
    .line 109
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 110
    .line 111
    .line 112
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 113
    .line 114
    .line 115
    move-result-wide v4

    .line 116
    invoke-virtual {v2, v4, v5}, LRe/x0;->m(J)Z

    .line 117
    .line 118
    .line 119
    move-result v2

    .line 120
    if-nez v2, :cond_1

    .line 121
    .line 122
    invoke-virtual {v1}, LRe/u1;->d()LRe/x0;

    .line 123
    .line 124
    .line 125
    move-result-object v2

    .line 126
    iget-object v2, v2, LRe/x0;->T:LRe/y0;

    .line 127
    .line 128
    invoke-virtual {v2}, LRe/y0;->a()J

    .line 129
    .line 130
    .line 131
    move-result-wide v4

    .line 132
    const-wide/16 v6, 0x0

    .line 133
    .line 134
    cmp-long v2, v4, v6

    .line 135
    .line 136
    if-nez v2, :cond_3

    .line 137
    .line 138
    goto :goto_2

    .line 139
    :cond_3
    invoke-virtual {v1}, LRe/u1;->d()LRe/x0;

    .line 140
    .line 141
    .line 142
    move-result-object v1

    .line 143
    iget-object v1, v1, LRe/x0;->T:LRe/y0;

    .line 144
    .line 145
    invoke-virtual {v1}, LRe/y0;->a()J

    .line 146
    .line 147
    .line 148
    move-result-wide v1

    .line 149
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 150
    .line 151
    .line 152
    move-result-object v1

    .line 153
    :goto_3
    iget-object v0, v0, LRe/u1;->a:LRe/R0;

    .line 154
    .line 155
    iget-object p0, p0, LRe/l2;->b:Ljava/lang/Object;

    .line 156
    .line 157
    check-cast p0, Lcom/google/android/gms/internal/measurement/p0;

    .line 158
    .line 159
    if-eqz v1, :cond_4

    .line 160
    .line 161
    iget-object v0, v0, LRe/R0;->x:LRe/o4;

    .line 162
    .line 163
    invoke-static {v0}, LRe/R0;->g(LRe/u1;)V

    .line 164
    .line 165
    .line 166
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 167
    .line 168
    .line 169
    move-result-wide v1

    .line 170
    invoke-virtual {v0, p0, v1, v2}, LRe/o4;->G(Lcom/google/android/gms/internal/measurement/p0;J)V

    .line 171
    .line 172
    .line 173
    goto :goto_4

    .line 174
    :cond_4
    :try_start_3
    invoke-interface {p0, v3}, Lcom/google/android/gms/internal/measurement/p0;->o(Landroid/os/Bundle;)V
    :try_end_3
    .catch Landroid/os/RemoteException; {:try_start_3 .. :try_end_3} :catch_1

    .line 175
    .line 176
    .line 177
    goto :goto_4

    .line 178
    :catch_1
    move-exception p0

    .line 179
    iget-object v0, v0, LRe/R0;->j:LRe/m0;

    .line 180
    .line 181
    invoke-static {v0}, LRe/R0;->h(LRe/x1;)V

    .line 182
    .line 183
    .line 184
    const-string v1, "getSessionId failed with exception"

    .line 185
    .line 186
    iget-object v0, v0, LRe/m0;->f:LRe/o0;

    .line 187
    .line 188
    invoke-virtual {v0, p0, v1}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 189
    .line 190
    .line 191
    :goto_4
    return-void

    .line 192
    nop

    .line 193
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
