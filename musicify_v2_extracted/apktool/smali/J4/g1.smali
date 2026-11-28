.class public final synthetic LJ4/g1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LJ4/g1;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LJ4/g1;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LJ4/g1;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    const/4 v0, 0x1

    .line 2
    iget v1, p0, LJ4/g1;->a:I

    .line 3
    .line 4
    packed-switch v1, :pswitch_data_0

    .line 5
    .line 6
    .line 7
    iget-object v1, p0, LJ4/g1;->b:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v1, Lvg/z;

    .line 10
    .line 11
    iget-object p0, p0, LJ4/g1;->c:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast p0, Ljava/lang/String;

    .line 14
    .line 15
    iget-object v1, v1, Lvg/z;->h:Lvg/u;

    .line 16
    .line 17
    iget-object v1, v1, Lvg/u;->d:Lxg/o;

    .line 18
    .line 19
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    .line 21
    .line 22
    const/16 v2, 0x400

    .line 23
    .line 24
    invoke-static {v2, p0}, Lxg/e;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    iget-object v2, v1, Lxg/o;->g:Ljava/util/concurrent/atomic/AtomicMarkableReference;

    .line 29
    .line 30
    monitor-enter v2

    .line 31
    :try_start_0
    iget-object v3, v1, Lxg/o;->g:Ljava/util/concurrent/atomic/AtomicMarkableReference;

    .line 32
    .line 33
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicMarkableReference;->getReference()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    check-cast v3, Ljava/lang/String;

    .line 38
    .line 39
    if-nez p0, :cond_1

    .line 40
    .line 41
    if-nez v3, :cond_0

    .line 42
    .line 43
    move v3, v0

    .line 44
    goto :goto_0

    .line 45
    :cond_0
    const/4 v3, 0x0

    .line 46
    goto :goto_0

    .line 47
    :cond_1
    invoke-virtual {p0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v3

    .line 51
    :goto_0
    if-eqz v3, :cond_2

    .line 52
    .line 53
    monitor-exit v2

    .line 54
    goto :goto_1

    .line 55
    :catchall_0
    move-exception p0

    .line 56
    goto :goto_2

    .line 57
    :cond_2
    iget-object v3, v1, Lxg/o;->g:Ljava/util/concurrent/atomic/AtomicMarkableReference;

    .line 58
    .line 59
    invoke-virtual {v3, p0, v0}, Ljava/util/concurrent/atomic/AtomicMarkableReference;->set(Ljava/lang/Object;Z)V

    .line 60
    .line 61
    .line 62
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 63
    iget-object p0, v1, Lxg/o;->b:Lwg/i;

    .line 64
    .line 65
    iget-object p0, p0, Lwg/i;->b:Lwg/b;

    .line 66
    .line 67
    new-instance v0, LJ4/m0;

    .line 68
    .line 69
    const/4 v2, 0x3

    .line 70
    invoke-direct {v0, v1, v2}, LJ4/m0;-><init>(Ljava/lang/Object;I)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {p0, v0}, Lwg/b;->a(Ljava/lang/Runnable;)LVe/k;

    .line 74
    .line 75
    .line 76
    :goto_1
    return-void

    .line 77
    :goto_2
    :try_start_1
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 78
    throw p0

    .line 79
    :pswitch_0
    iget-object v0, p0, LJ4/g1;->b:Ljava/lang/Object;

    .line 80
    .line 81
    check-cast v0, Le/i;

    .line 82
    .line 83
    iget-object p0, p0, LJ4/g1;->c:Ljava/lang/Object;

    .line 84
    .line 85
    check-cast p0, Le/y;

    .line 86
    .line 87
    sget v1, Le/i;->V:I

    .line 88
    .line 89
    new-instance v1, Le/h;

    .line 90
    .line 91
    invoke-direct {v1, p0, v0}, Le/h;-><init>(Le/y;Le/i;)V

    .line 92
    .line 93
    .line 94
    iget-object p0, v0, Lk2/f;->a:Landroidx/lifecycle/D;

    .line 95
    .line 96
    invoke-virtual {p0, v1}, Landroidx/lifecycle/D;->a(Landroidx/lifecycle/B;)V

    .line 97
    .line 98
    .line 99
    return-void

    .line 100
    :pswitch_1
    iget-object v1, p0, LJ4/g1;->b:Ljava/lang/Object;

    .line 101
    .line 102
    check-cast v1, LK3/x$b;

    .line 103
    .line 104
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 105
    .line 106
    .line 107
    iget-object p0, p0, LJ4/g1;->c:Ljava/lang/Object;

    .line 108
    .line 109
    check-cast p0, Landroid/media/AudioRouting;

    .line 110
    .line 111
    invoke-interface {p0}, Landroid/media/AudioRouting;->getRoutedDevice()Landroid/media/AudioDeviceInfo;

    .line 112
    .line 113
    .line 114
    move-result-object p0

    .line 115
    if-eqz p0, :cond_3

    .line 116
    .line 117
    iget-object v2, v1, LK3/x$b;->c:Landroid/os/Handler;

    .line 118
    .line 119
    new-instance v3, LJ4/V2;

    .line 120
    .line 121
    invoke-direct {v3, v1, v0, p0}, LJ4/V2;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 122
    .line 123
    .line 124
    invoke-virtual {v2, v3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 125
    .line 126
    .line 127
    :cond_3
    return-void

    .line 128
    :pswitch_2
    iget-object v0, p0, LJ4/g1;->b:Ljava/lang/Object;

    .line 129
    .line 130
    check-cast v0, LJ4/o1;

    .line 131
    .line 132
    iget-object p0, p0, LJ4/g1;->c:Ljava/lang/Object;

    .line 133
    .line 134
    check-cast p0, LK4/A$h;

    .line 135
    .line 136
    new-instance v1, LK4/x;

    .line 137
    .line 138
    iget-object v2, v0, LJ4/o1;->a:Landroid/content/Context;

    .line 139
    .line 140
    invoke-direct {v1, v2, p0}, LK4/x;-><init>(Landroid/content/Context;LK4/A$h;)V

    .line 141
    .line 142
    .line 143
    iput-object v1, v0, LJ4/o1;->i:LK4/x;

    .line 144
    .line 145
    iget-object p0, v0, LJ4/o1;->e:LJ4/o1$b;

    .line 146
    .line 147
    invoke-virtual {v0}, LJ4/o1;->h()LJ4/B;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    iget-object v0, v0, LJ4/B;->e:Landroid/os/Handler;

    .line 152
    .line 153
    iget-object v2, v1, LK4/x;->b:Ljava/util/Set;

    .line 154
    .line 155
    invoke-interface {v2, p0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 156
    .line 157
    .line 158
    move-result v2

    .line 159
    if-nez v2, :cond_4

    .line 160
    .line 161
    const-string p0, "the callback has already been registered"

    .line 162
    .line 163
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 164
    .line 165
    .line 166
    goto :goto_4

    .line 167
    :cond_4
    if-nez v0, :cond_5

    .line 168
    .line 169
    new-instance v0, Landroid/os/Handler;

    .line 170
    .line 171
    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    .line 172
    .line 173
    .line 174
    :cond_5
    invoke-virtual {p0, v0}, LK4/x$a;->n(Landroid/os/Handler;)V

    .line 175
    .line 176
    .line 177
    iget-object v1, v1, LK4/x;->a:LK4/x$c;

    .line 178
    .line 179
    iget-object v2, v1, LK4/x$b;->a:Landroid/media/session/MediaController;

    .line 180
    .line 181
    iget-object v3, p0, LK4/x$a;->a:LK4/x$a$b;

    .line 182
    .line 183
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 184
    .line 185
    .line 186
    invoke-virtual {v2, v3, v0}, Landroid/media/session/MediaController;->registerCallback(Landroid/media/session/MediaController$Callback;Landroid/os/Handler;)V

    .line 187
    .line 188
    .line 189
    iget-object v0, v1, LK4/x$b;->b:Ljava/lang/Object;

    .line 190
    .line 191
    monitor-enter v0

    .line 192
    :try_start_2
    iget-object v2, v1, LK4/x$b;->e:LK4/A$h;

    .line 193
    .line 194
    invoke-virtual {v2}, LK4/A$h;->a()LK4/b;

    .line 195
    .line 196
    .line 197
    move-result-object v2

    .line 198
    const/4 v3, 0x0

    .line 199
    if-eqz v2, :cond_6

    .line 200
    .line 201
    new-instance v4, LK4/x$a$a;

    .line 202
    .line 203
    invoke-direct {v4, p0}, LK4/x$a$a;-><init>(LK4/x$a;)V

    .line 204
    .line 205
    .line 206
    iget-object v1, v1, LK4/x$b;->d:Ljava/util/HashMap;

    .line 207
    .line 208
    invoke-virtual {v1, p0, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 209
    .line 210
    .line 211
    iput-object v4, p0, LK4/x$a;->c:LK4/x$a$a;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 212
    .line 213
    :try_start_3
    invoke-interface {v2, v4}, LK4/b;->O1(LK4/a;)V

    .line 214
    .line 215
    .line 216
    const/16 v1, 0xd

    .line 217
    .line 218
    invoke-virtual {p0, v1, v3}, LK4/x$a;->m(ILjava/lang/Object;)V
    :try_end_3
    .catch Landroid/os/RemoteException; {:try_start_3 .. :try_end_3} :catch_0
    .catch Ljava/lang/SecurityException; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 219
    .line 220
    .line 221
    goto :goto_3

    .line 222
    :catchall_1
    move-exception p0

    .line 223
    goto :goto_5

    .line 224
    :catch_0
    move-exception p0

    .line 225
    :try_start_4
    const-string v1, "Dead object in registerCallback."

    .line 226
    .line 227
    invoke-static {v1, p0}, LC3/x;->e(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 228
    .line 229
    .line 230
    goto :goto_3

    .line 231
    :cond_6
    iput-object v3, p0, LK4/x$a;->c:LK4/x$a$a;

    .line 232
    .line 233
    iget-object v1, v1, LK4/x$b;->c:Ljava/util/ArrayList;

    .line 234
    .line 235
    invoke-virtual {v1, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 236
    .line 237
    .line 238
    :goto_3
    monitor-exit v0

    .line 239
    :goto_4
    return-void

    .line 240
    :goto_5
    monitor-exit v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 241
    throw p0

    .line 242
    nop

    .line 243
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
