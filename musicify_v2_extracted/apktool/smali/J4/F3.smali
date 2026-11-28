.class public final synthetic LJ4/F3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LJ4/i4;

.field public final synthetic b:LJ4/q2$e;

.field public final synthetic c:LJ4/G2;

.field public final synthetic d:LJ4/q;


# direct methods
.method public synthetic constructor <init>(LJ4/i4;LJ4/q2$e;LJ4/G2;LJ4/q;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/F3;->a:LJ4/i4;

    .line 5
    .line 6
    iput-object p2, p0, LJ4/F3;->b:LJ4/q2$e;

    .line 7
    .line 8
    iput-object p3, p0, LJ4/F3;->c:LJ4/G2;

    .line 9
    .line 10
    iput-object p4, p0, LJ4/F3;->d:LJ4/q;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, LJ4/F3;->b:LJ4/q2$e;

    .line 4
    .line 5
    iget-object v2, v0, LJ4/F3;->c:LJ4/G2;

    .line 6
    .line 7
    iget-object v3, v0, LJ4/F3;->d:LJ4/q;

    .line 8
    .line 9
    iget-object v7, v0, LJ4/F3;->a:LJ4/i4;

    .line 10
    .line 11
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    iget-object v0, v7, LJ4/i4;->h:LJ4/k;

    .line 15
    .line 16
    const-string v4, "Controller "

    .line 17
    .line 18
    const/16 v19, 0x0

    .line 19
    .line 20
    :try_start_0
    iget-object v5, v7, LJ4/i4;->i:Ljava/util/Set;

    .line 21
    .line 22
    invoke-interface {v5, v1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    invoke-virtual {v2}, LJ4/G2;->p()Z

    .line 26
    .line 27
    .line 28
    move-result v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 29
    if-eqz v5, :cond_0

    .line 30
    .line 31
    invoke-static {v3}, Lcom/apple/android/music/library3/librarypin/o;->h(LJ4/q;)V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :cond_0
    :try_start_1
    iget-object v5, v1, LJ4/q2$e;->d:LJ4/q2$d;

    .line 36
    .line 37
    check-cast v5, LJ4/i4$a;

    .line 38
    .line 39
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 40
    .line 41
    .line 42
    iget-object v5, v5, LJ4/i4$a;->a:LJ4/q;

    .line 43
    .line 44
    invoke-interface {v5}, Landroid/os/IInterface;->asBinder()Landroid/os/IBinder;

    .line 45
    .line 46
    .line 47
    move-result-object v5

    .line 48
    invoke-virtual {v2, v1}, LJ4/G2;->s(LJ4/q2$e;)LJ4/q2$c;

    .line 49
    .line 50
    .line 51
    move-result-object v6

    .line 52
    invoke-virtual {v0, v1}, LJ4/k;->k(LJ4/q2$e;)Z

    .line 53
    .line 54
    .line 55
    move-result v8

    .line 56
    if-eqz v8, :cond_1

    .line 57
    .line 58
    new-instance v8, Ljava/lang/StringBuilder;

    .line 59
    .line 60
    invoke-direct {v8, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v8, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    const-string v4, " has sent connection request multiple times"

    .line 67
    .line 68
    invoke-virtual {v8, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v4

    .line 75
    invoke-static {v4}, LC3/x;->g(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    goto :goto_0

    .line 79
    :catchall_0
    move-exception v0

    .line 80
    goto/16 :goto_5

    .line 81
    .line 82
    :cond_1
    :goto_0
    iget-object v4, v6, LJ4/q2$c;->a:LJ4/s4;

    .line 83
    .line 84
    iget-object v8, v6, LJ4/q2$c;->b:Lz3/F$a;

    .line 85
    .line 86
    invoke-virtual {v0, v5, v1, v4, v8}, LJ4/k;->a(Ljava/lang/Object;LJ4/q2$e;LJ4/s4;Lz3/F$a;)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {v0, v1}, LJ4/k;->j(LJ4/q2$e;)LJ4/q4;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    if-nez v0, :cond_2

    .line 94
    .line 95
    const-string v0, "Ignoring connection request from unknown controller info"

    .line 96
    .line 97
    invoke-static {v0}, LC3/x;->g(Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 98
    .line 99
    .line 100
    invoke-static {v3}, Lcom/apple/android/music/library3/librarypin/o;->h(LJ4/q;)V

    .line 101
    .line 102
    .line 103
    return-void

    .line 104
    :cond_2
    :try_start_2
    iget-object v4, v2, LJ4/G2;->t:LJ4/n4;

    .line 105
    .line 106
    iget-object v5, v2, LJ4/G2;->s:LJ4/m4;

    .line 107
    .line 108
    iget-object v13, v6, LJ4/q2$c;->b:Lz3/F$a;

    .line 109
    .line 110
    invoke-virtual {v7, v5}, LJ4/i4;->S3(LJ4/m4;)LJ4/m4;

    .line 111
    .line 112
    .line 113
    move-result-object v17

    .line 114
    invoke-virtual {v2}, LJ4/G2;->j()Landroid/media/session/MediaSession$Token;

    .line 115
    .line 116
    .line 117
    move-result-object v18

    .line 118
    move-object v5, v4

    .line 119
    new-instance v4, LJ4/m;

    .line 120
    .line 121
    iget-object v8, v2, LJ4/G2;->u:Landroid/app/PendingIntent;

    .line 122
    .line 123
    iget-object v9, v6, LJ4/q2$c;->c:LUf/E;

    .line 124
    .line 125
    if-eqz v9, :cond_3

    .line 126
    .line 127
    goto :goto_1

    .line 128
    :cond_3
    iget-object v9, v2, LJ4/G2;->B:LUf/l0;

    .line 129
    .line 130
    :goto_1
    iget-object v10, v6, LJ4/q2$c;->d:LUf/E;

    .line 131
    .line 132
    if-eqz v10, :cond_4

    .line 133
    .line 134
    goto :goto_2

    .line 135
    :cond_4
    iget-object v10, v2, LJ4/G2;->C:LUf/l0;

    .line 136
    .line 137
    :goto_2
    iget-object v11, v2, LJ4/G2;->r:LUf/l0;

    .line 138
    .line 139
    iget-object v12, v6, LJ4/q2$c;->a:LJ4/s4;

    .line 140
    .line 141
    invoke-virtual {v5}, LJ4/n4;->L()Lz3/F$a;

    .line 142
    .line 143
    .line 144
    move-result-object v14

    .line 145
    iget-object v5, v2, LJ4/G2;->j:LJ4/w4;

    .line 146
    .line 147
    iget-object v5, v5, LJ4/w4;->a:LJ4/w4$a;

    .line 148
    .line 149
    invoke-interface {v5}, LJ4/w4$a;->u()Landroid/os/Bundle;

    .line 150
    .line 151
    .line 152
    move-result-object v15

    .line 153
    iget-object v5, v2, LJ4/G2;->D:Landroid/os/Bundle;

    .line 154
    .line 155
    move-object/from16 v16, v5

    .line 156
    .line 157
    const v5, 0x3c336594

    .line 158
    .line 159
    .line 160
    const/16 v6, 0x9

    .line 161
    .line 162
    invoke-direct/range {v4 .. v18}, LJ4/m;-><init>(IILJ4/r;Landroid/app/PendingIntent;LUf/E;LUf/E;LUf/l0;LJ4/s4;Lz3/F$a;Lz3/F$a;Landroid/os/Bundle;Landroid/os/Bundle;LJ4/m4;Landroid/media/session/MediaSession$Token;)V

    .line 163
    .line 164
    .line 165
    invoke-virtual {v2}, LJ4/G2;->p()Z

    .line 166
    .line 167
    .line 168
    move-result v5
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 169
    if-eqz v5, :cond_5

    .line 170
    .line 171
    invoke-static {v3}, Lcom/apple/android/music/library3/librarypin/o;->h(LJ4/q;)V

    .line 172
    .line 173
    .line 174
    return-void

    .line 175
    :cond_5
    :try_start_3
    invoke-virtual {v0}, LJ4/q4;->b()I

    .line 176
    .line 177
    .line 178
    move-result v0

    .line 179
    instance-of v5, v3, LJ4/z1;

    .line 180
    .line 181
    if-eqz v5, :cond_6

    .line 182
    .line 183
    new-instance v5, Landroid/os/Bundle;

    .line 184
    .line 185
    invoke-direct {v5}, Landroid/os/Bundle;-><init>()V

    .line 186
    .line 187
    .line 188
    new-instance v6, LJ4/m$a;

    .line 189
    .line 190
    invoke-direct {v6, v4}, LJ4/m$a;-><init>(LJ4/m;)V

    .line 191
    .line 192
    .line 193
    sget-object v4, LJ4/m;->B:Ljava/lang/String;

    .line 194
    .line 195
    invoke-virtual {v5, v4, v6}, Landroid/os/Bundle;->putBinder(Ljava/lang/String;Landroid/os/IBinder;)V

    .line 196
    .line 197
    .line 198
    goto :goto_3

    .line 199
    :cond_6
    iget v5, v1, LJ4/q2$e;->c:I

    .line 200
    .line 201
    invoke-virtual {v4, v5}, LJ4/m;->b(I)Landroid/os/Bundle;

    .line 202
    .line 203
    .line 204
    move-result-object v5

    .line 205
    :goto_3
    invoke-interface {v3, v0, v5}, LJ4/q;->o0(ILandroid/os/Bundle;)V
    :try_end_3
    .catch Landroid/os/RemoteException; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 206
    .line 207
    .line 208
    const/16 v19, 0x1

    .line 209
    .line 210
    :catch_0
    if-eqz v19, :cond_8

    .line 211
    .line 212
    :try_start_4
    iget-boolean v0, v2, LJ4/G2;->A:Z

    .line 213
    .line 214
    if-eqz v0, :cond_7

    .line 215
    .line 216
    invoke-static {v1}, LJ4/G2;->q(LJ4/q2$e;)Z

    .line 217
    .line 218
    .line 219
    move-result v0

    .line 220
    if-eqz v0, :cond_7

    .line 221
    .line 222
    goto :goto_4

    .line 223
    :cond_7
    iget-object v0, v2, LJ4/G2;->e:LJ4/q2$b;

    .line 224
    .line 225
    iget-object v2, v2, LJ4/G2;->k:LJ4/q2;

    .line 226
    .line 227
    invoke-interface {v0, v2, v1}, LJ4/q2$b;->p(LJ4/q2;LJ4/q2$e;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 228
    .line 229
    .line 230
    :cond_8
    :goto_4
    if-nez v19, :cond_9

    .line 231
    .line 232
    invoke-static {v3}, Lcom/apple/android/music/library3/librarypin/o;->h(LJ4/q;)V

    .line 233
    .line 234
    .line 235
    :cond_9
    return-void

    .line 236
    :goto_5
    if-nez v19, :cond_a

    .line 237
    .line 238
    invoke-static {v3}, Lcom/apple/android/music/library3/librarypin/o;->h(LJ4/q;)V

    .line 239
    .line 240
    .line 241
    :cond_a
    throw v0
.end method
