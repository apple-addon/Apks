.class public final LRe/Y2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Ljava/util/concurrent/atomic/AtomicReference;

.field public final synthetic b:LRe/k4;

.field public final synthetic c:LRe/K2;


# direct methods
.method public constructor <init>(LRe/K2;Ljava/util/concurrent/atomic/AtomicReference;LRe/k4;)V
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
    iput-object p2, p0, LRe/Y2;->a:Ljava/util/concurrent/atomic/AtomicReference;

    .line 5
    .line 6
    iput-object p3, p0, LRe/Y2;->b:LRe/k4;

    .line 7
    .line 8
    iput-object p1, p0, LRe/Y2;->c:LRe/K2;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, LRe/Y2;->a:Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, LRe/Y2;->c:LRe/K2;

    .line 5
    .line 6
    invoke-virtual {v1}, LRe/u1;->d()LRe/x0;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v1}, LRe/x0;->s()LRe/y1;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    sget-object v2, LRe/y1$a;->zzb:LRe/y1$a;

    .line 15
    .line 16
    invoke-virtual {v1, v2}, LRe/y1;->i(LRe/y1$a;)Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-nez v1, :cond_0

    .line 21
    .line 22
    iget-object v1, p0, LRe/Y2;->c:LRe/K2;

    .line 23
    .line 24
    invoke-virtual {v1}, LRe/u1;->j()LRe/m0;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    iget-object v1, v1, LRe/m0;->l:LRe/o0;

    .line 29
    .line 30
    const-string v2, "Analytics storage consent denied; will not get app instance id"

    .line 31
    .line 32
    invoke-virtual {v1, v2}, LRe/o0;->b(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    iget-object v1, p0, LRe/Y2;->c:LRe/K2;

    .line 36
    .line 37
    invoke-virtual {v1}, LRe/O;->h()LRe/I1;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    const/4 v2, 0x0

    .line 42
    invoke-virtual {v1, v2}, LRe/I1;->J(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    iget-object v1, p0, LRe/Y2;->c:LRe/K2;

    .line 46
    .line 47
    invoke-virtual {v1}, LRe/u1;->d()LRe/x0;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    iget-object v1, v1, LRe/x0;->h:LRe/A0;

    .line 52
    .line 53
    invoke-virtual {v1, v2}, LRe/A0;->b(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    iget-object v1, p0, LRe/Y2;->a:Ljava/util/concurrent/atomic/AtomicReference;

    .line 57
    .line 58
    invoke-virtual {v1, v2}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 59
    .line 60
    .line 61
    :try_start_1
    iget-object p0, p0, LRe/Y2;->a:Ljava/util/concurrent/atomic/AtomicReference;

    .line 62
    .line 63
    invoke-virtual {p0}, Ljava/lang/Object;->notify()V

    .line 64
    .line 65
    .line 66
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 67
    return-void

    .line 68
    :catchall_0
    move-exception p0

    .line 69
    goto :goto_3

    .line 70
    :catchall_1
    move-exception v1

    .line 71
    goto :goto_2

    .line 72
    :catch_0
    move-exception v1

    .line 73
    goto :goto_0

    .line 74
    :cond_0
    :try_start_2
    iget-object v1, p0, LRe/Y2;->c:LRe/K2;

    .line 75
    .line 76
    iget-object v2, v1, LRe/K2;->d:LRe/U;

    .line 77
    .line 78
    if-nez v2, :cond_1

    .line 79
    .line 80
    invoke-virtual {v1}, LRe/u1;->j()LRe/m0;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    iget-object v1, v1, LRe/m0;->f:LRe/o0;

    .line 85
    .line 86
    const-string v2, "Failed to get app instance id"

    .line 87
    .line 88
    invoke-virtual {v1, v2}, LRe/o0;->b(Ljava/lang/String;)V
    :try_end_2
    .catch Landroid/os/RemoteException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 89
    .line 90
    .line 91
    :try_start_3
    iget-object p0, p0, LRe/Y2;->a:Ljava/util/concurrent/atomic/AtomicReference;

    .line 92
    .line 93
    invoke-virtual {p0}, Ljava/lang/Object;->notify()V

    .line 94
    .line 95
    .line 96
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 97
    return-void

    .line 98
    :cond_1
    :try_start_4
    iget-object v1, p0, LRe/Y2;->b:LRe/k4;

    .line 99
    .line 100
    iget-object v3, p0, LRe/Y2;->a:Ljava/util/concurrent/atomic/AtomicReference;

    .line 101
    .line 102
    invoke-interface {v2, v1}, LRe/U;->x0(LRe/k4;)Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    invoke-virtual {v3, v1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 107
    .line 108
    .line 109
    iget-object v1, p0, LRe/Y2;->a:Ljava/util/concurrent/atomic/AtomicReference;

    .line 110
    .line 111
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object v1

    .line 115
    check-cast v1, Ljava/lang/String;

    .line 116
    .line 117
    if-eqz v1, :cond_2

    .line 118
    .line 119
    iget-object v2, p0, LRe/Y2;->c:LRe/K2;

    .line 120
    .line 121
    invoke-virtual {v2}, LRe/O;->h()LRe/I1;

    .line 122
    .line 123
    .line 124
    move-result-object v2

    .line 125
    invoke-virtual {v2, v1}, LRe/I1;->J(Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    iget-object v2, p0, LRe/Y2;->c:LRe/K2;

    .line 129
    .line 130
    invoke-virtual {v2}, LRe/u1;->d()LRe/x0;

    .line 131
    .line 132
    .line 133
    move-result-object v2

    .line 134
    iget-object v2, v2, LRe/x0;->h:LRe/A0;

    .line 135
    .line 136
    invoke-virtual {v2, v1}, LRe/A0;->b(Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    :cond_2
    iget-object v1, p0, LRe/Y2;->c:LRe/K2;

    .line 140
    .line 141
    invoke-virtual {v1}, LRe/K2;->A()V
    :try_end_4
    .catch Landroid/os/RemoteException; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 142
    .line 143
    .line 144
    :try_start_5
    iget-object p0, p0, LRe/Y2;->a:Ljava/util/concurrent/atomic/AtomicReference;

    .line 145
    .line 146
    invoke-virtual {p0}, Ljava/lang/Object;->notify()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 147
    .line 148
    .line 149
    goto :goto_1

    .line 150
    :goto_0
    :try_start_6
    iget-object v2, p0, LRe/Y2;->c:LRe/K2;

    .line 151
    .line 152
    invoke-virtual {v2}, LRe/u1;->j()LRe/m0;

    .line 153
    .line 154
    .line 155
    move-result-object v2

    .line 156
    iget-object v2, v2, LRe/m0;->f:LRe/o0;

    .line 157
    .line 158
    const-string v3, "Failed to get app instance id"

    .line 159
    .line 160
    invoke-virtual {v2, v1, v3}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 161
    .line 162
    .line 163
    :try_start_7
    iget-object p0, p0, LRe/Y2;->a:Ljava/util/concurrent/atomic/AtomicReference;

    .line 164
    .line 165
    invoke-virtual {p0}, Ljava/lang/Object;->notify()V

    .line 166
    .line 167
    .line 168
    :goto_1
    monitor-exit v0

    .line 169
    return-void

    .line 170
    :goto_2
    iget-object p0, p0, LRe/Y2;->a:Ljava/util/concurrent/atomic/AtomicReference;

    .line 171
    .line 172
    invoke-virtual {p0}, Ljava/lang/Object;->notify()V

    .line 173
    .line 174
    .line 175
    throw v1

    .line 176
    :goto_3
    monitor-exit v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 177
    throw p0
.end method
