.class public final Lcom/apple/android/music/download/controller/a$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/content/ServiceConnection;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/download/controller/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# virtual methods
.method public final onServiceConnected(Landroid/content/ComponentName;Landroid/os/IBinder;)V
    .locals 3

    .line 1
    const-string p0, "name"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "service"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    instance-of p0, p2, Lcom/apple/android/music/download/controller/DownloadService$d;

    .line 12
    .line 13
    if-eqz p0, :cond_0

    .line 14
    .line 15
    check-cast p2, Lcom/apple/android/music/download/controller/DownloadService$d;

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p2, 0x0

    .line 19
    :goto_0
    const/4 p0, 0x0

    .line 20
    if-nez p2, :cond_1

    .line 21
    .line 22
    sget-object p1, Lcom/apple/android/music/download/controller/a;->j:Ljava/lang/Object;

    .line 23
    .line 24
    monitor-enter p1

    .line 25
    :try_start_0
    sput-boolean p0, Lcom/apple/android/music/download/controller/a;->h:Z

    .line 26
    .line 27
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    .line 29
    monitor-exit p1

    .line 30
    return-void

    .line 31
    :catchall_0
    move-exception p0

    .line 32
    monitor-exit p1

    .line 33
    throw p0

    .line 34
    :cond_1
    sget-object p1, Lcom/apple/android/music/download/controller/a;->j:Ljava/lang/Object;

    .line 35
    .line 36
    monitor-enter p1

    .line 37
    :try_start_1
    sput-object p2, Lcom/apple/android/music/download/controller/a;->c:Lcom/apple/android/music/download/controller/DownloadService$d;

    .line 38
    .line 39
    invoke-virtual {p2}, Lcom/apple/android/music/download/controller/DownloadService$d;->e()V

    .line 40
    .line 41
    .line 42
    sput-boolean p0, Lcom/apple/android/music/download/controller/a;->h:Z

    .line 43
    .line 44
    sget-object p0, Lcom/apple/android/music/download/controller/a;->f:Ljava/util/concurrent/ConcurrentLinkedQueue;

    .line 45
    .line 46
    invoke-virtual {p0}, Ljava/util/concurrent/ConcurrentLinkedQueue;->iterator()Ljava/util/Iterator;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    const-string v0, "iterator(...)"

    .line 51
    .line 52
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    if-eqz v0, :cond_2

    .line 60
    .line 61
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    check-cast v0, Lt8/c;

    .line 66
    .line 67
    invoke-virtual {p2, v0}, Lcom/apple/android/music/download/controller/DownloadService$d;->d(Lt8/c;)V

    .line 68
    .line 69
    .line 70
    goto :goto_1

    .line 71
    :catchall_1
    move-exception p0

    .line 72
    goto/16 :goto_4

    .line 73
    .line 74
    :cond_2
    sget-object p0, Lcom/apple/android/music/download/controller/a;->f:Ljava/util/concurrent/ConcurrentLinkedQueue;

    .line 75
    .line 76
    invoke-virtual {p0}, Ljava/util/concurrent/ConcurrentLinkedQueue;->clear()V

    .line 77
    .line 78
    .line 79
    sget-object p0, Lt8/e;->b:Lt8/e$a;

    .line 80
    .line 81
    invoke-virtual {p0}, Lt8/e$a;->a()Lt8/e;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    invoke-virtual {p2, p0}, Lcom/apple/android/music/download/controller/DownloadService$d;->d(Lt8/c;)V

    .line 86
    .line 87
    .line 88
    sget-object p0, Lcom/apple/android/music/download/controller/a;->d:Ljava/util/concurrent/ConcurrentLinkedQueue;

    .line 89
    .line 90
    invoke-virtual {p0}, Ljava/util/concurrent/ConcurrentLinkedQueue;->isEmpty()Z

    .line 91
    .line 92
    .line 93
    move-result v0

    .line 94
    invoke-virtual {p0}, Ljava/util/concurrent/ConcurrentLinkedQueue;->iterator()Ljava/util/Iterator;

    .line 95
    .line 96
    .line 97
    move-result-object p0

    .line 98
    :goto_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 99
    .line 100
    .line 101
    move-result v1

    .line 102
    if-eqz v1, :cond_3

    .line 103
    .line 104
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object v1

    .line 108
    check-cast v1, Lcom/apple/android/music/model/BaseContentItem;

    .line 109
    .line 110
    sget-boolean v2, Lcom/apple/android/music/download/controller/a;->i:Z

    .line 111
    .line 112
    invoke-virtual {p2, v1, v2}, Lcom/apple/android/music/download/controller/DownloadService$d;->a(Lcom/apple/android/music/model/BaseContentItem;Z)V

    .line 113
    .line 114
    .line 115
    goto :goto_2

    .line 116
    :cond_3
    sget-object p0, Lcom/apple/android/music/download/controller/a;->d:Ljava/util/concurrent/ConcurrentLinkedQueue;

    .line 117
    .line 118
    invoke-virtual {p0}, Ljava/util/concurrent/ConcurrentLinkedQueue;->clear()V

    .line 119
    .line 120
    .line 121
    sget-object p0, Lcom/apple/android/music/download/controller/a;->e:Ljava/util/concurrent/ConcurrentLinkedQueue;

    .line 122
    .line 123
    invoke-virtual {p0}, Ljava/util/concurrent/ConcurrentLinkedQueue;->iterator()Ljava/util/Iterator;

    .line 124
    .line 125
    .line 126
    move-result-object p0

    .line 127
    :goto_3
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 128
    .line 129
    .line 130
    move-result v1

    .line 131
    if-eqz v1, :cond_4

    .line 132
    .line 133
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object v1

    .line 137
    check-cast v1, LB8/b;

    .line 138
    .line 139
    invoke-virtual {p2, v1}, Lcom/apple/android/music/download/controller/DownloadService$d;->c(LB8/b;)V

    .line 140
    .line 141
    .line 142
    goto :goto_3

    .line 143
    :cond_4
    sget-object p0, Lcom/apple/android/music/download/controller/a;->e:Ljava/util/concurrent/ConcurrentLinkedQueue;

    .line 144
    .line 145
    invoke-virtual {p0}, Ljava/util/concurrent/ConcurrentLinkedQueue;->clear()V

    .line 146
    .line 147
    .line 148
    sget-object p0, Lja/J;->a:Lja/J;

    .line 149
    .line 150
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 151
    .line 152
    .line 153
    invoke-static {}, Lja/J;->g()Lja/E0;

    .line 154
    .line 155
    .line 156
    move-result-object p0

    .line 157
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 158
    .line 159
    sget-object v2, Lja/J;->j:LO2/e$a;

    .line 160
    .line 161
    invoke-virtual {p0, v2, v1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 162
    .line 163
    .line 164
    if-eqz v0, :cond_5

    .line 165
    .line 166
    invoke-static {}, Lcom/apple/android/music/download/controller/a;->k()Z

    .line 167
    .line 168
    .line 169
    move-result p0

    .line 170
    invoke-virtual {p2, p0}, Lcom/apple/android/music/download/controller/DownloadService$d;->b(Z)V

    .line 171
    .line 172
    .line 173
    :cond_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 174
    .line 175
    monitor-exit p1

    .line 176
    sget-object p0, Lcom/apple/android/music/utils/s;->c:Lcom/apple/android/music/utils/s$b;

    .line 177
    .line 178
    invoke-virtual {p0}, Lcom/apple/android/music/utils/s$b;->a()Lcom/apple/android/music/utils/s;

    .line 179
    .line 180
    .line 181
    move-result-object p1

    .line 182
    iget-object p1, p1, Lcom/apple/android/music/utils/s;->b:Lcom/apple/android/music/utils/s$c;

    .line 183
    .line 184
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    invoke-virtual {p0}, Lcom/apple/android/music/utils/s$b;->a()Lcom/apple/android/music/utils/s;

    .line 188
    .line 189
    .line 190
    move-result-object p1

    .line 191
    iget-object p1, p1, Lcom/apple/android/music/utils/s;->b:Lcom/apple/android/music/utils/s$c;

    .line 192
    .line 193
    sget-object v0, Lcom/apple/android/music/utils/s$c;->WAITING_TO_DOWNLOAD:Lcom/apple/android/music/utils/s$c;

    .line 194
    .line 195
    if-ne p1, v0, :cond_6

    .line 196
    .line 197
    invoke-virtual {p0}, Lcom/apple/android/music/utils/s$b;->a()Lcom/apple/android/music/utils/s;

    .line 198
    .line 199
    .line 200
    move-result-object p0

    .line 201
    invoke-virtual {p2, p0}, Lcom/apple/android/music/download/controller/DownloadService$d;->d(Lt8/c;)V

    .line 202
    .line 203
    .line 204
    :cond_6
    return-void

    .line 205
    :goto_4
    monitor-exit p1

    .line 206
    throw p0
.end method

.method public final onServiceDisconnected(Landroid/content/ComponentName;)V
    .locals 0

    .line 1
    const-string p0, "name"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object p0, Lcom/apple/android/music/download/controller/a;->j:Ljava/lang/Object;

    .line 7
    .line 8
    monitor-enter p0

    .line 9
    const/4 p1, 0x0

    .line 10
    :try_start_0
    sput-object p1, Lcom/apple/android/music/download/controller/a;->c:Lcom/apple/android/music/download/controller/DownloadService$d;

    .line 11
    .line 12
    const/4 p1, 0x0

    .line 13
    sput-boolean p1, Lcom/apple/android/music/download/controller/a;->h:Z

    .line 14
    .line 15
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    .line 17
    monitor-exit p0

    .line 18
    return-void

    .line 19
    :catchall_0
    move-exception p1

    .line 20
    monitor-exit p0

    .line 21
    throw p1
.end method
