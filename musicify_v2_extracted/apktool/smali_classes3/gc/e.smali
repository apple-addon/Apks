.class public final Lgc/e;
.super Landroid/content/BroadcastReceiver;
.source "MusicApp"


# instance fields
.field public a:Z


# virtual methods
.method public final onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 1

    .line 1
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    iget-object p2, p0, Lgc/d;->e:Ljava/util/concurrent/atomic/AtomicReference;

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-virtual {p2, v0}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lgc/d;->f:Ljava/util/concurrent/atomic/AtomicReference;

    .line 12
    .line 13
    invoke-virtual {p0, v0}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    .line 22
    .line 23
    invoke-static {p1}, Lgc/d;->f(Landroid/content/Context;)Z

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    if-eqz p0, :cond_2

    .line 28
    .line 29
    :try_start_0
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    iget-object p2, p0, Lgc/d;->d:Ljava/lang/Object;

    .line 34
    .line 35
    monitor-enter p2
    :try_end_0
    .catch Ljava/lang/IllegalMonitorStateException; {:try_start_0 .. :try_end_0} :catch_0

    .line 36
    :try_start_1
    iget-object p0, p0, Lgc/d;->d:Ljava/lang/Object;

    .line 37
    .line 38
    invoke-virtual {p0}, Ljava/lang/Object;->notifyAll()V

    .line 39
    .line 40
    .line 41
    monitor-exit p2

    .line 42
    goto :goto_0

    .line 43
    :catchall_0
    move-exception p0

    .line 44
    monitor-exit p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 45
    :try_start_2
    throw p0
    :try_end_2
    .catch Ljava/lang/IllegalMonitorStateException; {:try_start_2 .. :try_end_2} :catch_0

    .line 46
    :catch_0
    :goto_0
    new-instance p0, LP9/a;

    .line 47
    .line 48
    sget-object p2, Lcom/apple/android/music/viewmodel/e;->NETWORK_AVAILABILITY_CHANGE:Lcom/apple/android/music/viewmodel/e;

    .line 49
    .line 50
    invoke-direct {p0, p2}, LP9/a;-><init>(Lcom/apple/android/music/viewmodel/e;)V

    .line 51
    .line 52
    .line 53
    invoke-static {p0}, LP9/f;->a(Lcom/apple/android/music/viewmodel/f;)V

    .line 54
    .line 55
    .line 56
    :try_start_3
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 61
    .line 62
    .line 63
    invoke-static {}, Lgc/d;->g()Z

    .line 64
    .line 65
    .line 66
    move-result p0

    .line 67
    if-eqz p0, :cond_0

    .line 68
    .line 69
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    iget-object p2, p0, Lgc/d;->b:Ljava/lang/Object;

    .line 74
    .line 75
    monitor-enter p2
    :try_end_3
    .catch Ljava/lang/IllegalMonitorStateException; {:try_start_3 .. :try_end_3} :catch_1

    .line 76
    :try_start_4
    iget-object p0, p0, Lgc/d;->b:Ljava/lang/Object;

    .line 77
    .line 78
    invoke-virtual {p0}, Ljava/lang/Object;->notifyAll()V

    .line 79
    .line 80
    .line 81
    monitor-exit p2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 82
    :try_start_5
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    new-instance p2, Lcom/apple/android/music/events/ConnectedToWifiEvent;

    .line 87
    .line 88
    invoke-direct {p2}, Lcom/apple/android/music/events/ConnectedToWifiEvent;-><init>()V

    .line 89
    .line 90
    .line 91
    invoke-virtual {p0, p2}, Llh/b;->f(Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    sget-object p0, Lec/b;->INSTANCE:Lec/b;

    .line 95
    .line 96
    invoke-virtual {p0}, Lec/b;->t()V
    :try_end_5
    .catch Ljava/lang/IllegalMonitorStateException; {:try_start_5 .. :try_end_5} :catch_1

    .line 97
    .line 98
    .line 99
    goto :goto_1

    .line 100
    :catchall_1
    move-exception p0

    .line 101
    :try_start_6
    monitor-exit p2
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 102
    :try_start_7
    throw p0
    :try_end_7
    .catch Ljava/lang/IllegalMonitorStateException; {:try_start_7 .. :try_end_7} :catch_1

    .line 103
    :catch_1
    :cond_0
    :goto_1
    :try_start_8
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 104
    .line 105
    .line 106
    move-result-object p0

    .line 107
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 108
    .line 109
    .line 110
    invoke-static {p1}, Lgc/d;->e(Landroid/content/Context;)Z

    .line 111
    .line 112
    .line 113
    move-result p0

    .line 114
    if-eqz p0, :cond_1

    .line 115
    .line 116
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 117
    .line 118
    .line 119
    move-result-object p0

    .line 120
    iget-object p1, p0, Lgc/d;->c:Ljava/lang/Object;

    .line 121
    .line 122
    monitor-enter p1
    :try_end_8
    .catch Ljava/lang/IllegalMonitorStateException; {:try_start_8 .. :try_end_8} :catch_2

    .line 123
    :try_start_9
    iget-object p0, p0, Lgc/d;->c:Ljava/lang/Object;

    .line 124
    .line 125
    invoke-virtual {p0}, Ljava/lang/Object;->notifyAll()V

    .line 126
    .line 127
    .line 128
    monitor-exit p1
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_2

    .line 129
    :try_start_a
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 130
    .line 131
    .line 132
    move-result-object p0

    .line 133
    new-instance p1, Lcom/apple/android/music/events/ConnectedToCellularEvent;

    .line 134
    .line 135
    invoke-direct {p1}, Lcom/apple/android/music/events/ConnectedToCellularEvent;-><init>()V

    .line 136
    .line 137
    .line 138
    invoke-virtual {p0, p1}, Llh/b;->f(Ljava/lang/Object;)V

    .line 139
    .line 140
    .line 141
    sget-object p0, Lec/b;->INSTANCE:Lec/b;

    .line 142
    .line 143
    invoke-virtual {p0}, Lec/b;->s()V
    :try_end_a
    .catch Ljava/lang/IllegalMonitorStateException; {:try_start_a .. :try_end_a} :catch_2

    .line 144
    .line 145
    .line 146
    goto :goto_2

    .line 147
    :catchall_2
    move-exception p0

    .line 148
    :try_start_b
    monitor-exit p1
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_2

    .line 149
    :try_start_c
    throw p0
    :try_end_c
    .catch Ljava/lang/IllegalMonitorStateException; {:try_start_c .. :try_end_c} :catch_2

    .line 150
    :catch_2
    :cond_1
    :goto_2
    return-void

    .line 151
    :cond_2
    new-instance p0, LP9/a;

    .line 152
    .line 153
    sget-object p1, Lcom/apple/android/music/viewmodel/e;->NETWORK_AVAILABILITY_CHANGE:Lcom/apple/android/music/viewmodel/e;

    .line 154
    .line 155
    invoke-direct {p0, p1}, LP9/a;-><init>(Lcom/apple/android/music/viewmodel/e;)V

    .line 156
    .line 157
    .line 158
    invoke-static {p0}, LP9/f;->a(Lcom/apple/android/music/viewmodel/f;)V

    .line 159
    .line 160
    .line 161
    sget-object p0, Lec/b;->INSTANCE:Lec/b;

    .line 162
    .line 163
    invoke-virtual {p0}, Lec/b;->t()V

    .line 164
    .line 165
    .line 166
    return-void
.end method
