.class public final LV/P;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public a:Ljava/lang/Object;

.field public b:Ljava/io/Serializable;


# direct methods
.method public constructor <init>([I[I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LV/P;->a:Ljava/lang/Object;

    .line 5
    .line 6
    iput-object p2, p0, LV/P;->b:Ljava/io/Serializable;

    .line 7
    .line 8
    return-void
.end method

.method public static a(Lo1/E;)V
    .locals 10

    .line 1
    iget v0, p0, Lo1/E;->s0:I

    .line 2
    .line 3
    if-lez v0, :cond_b

    .line 4
    .line 5
    iget-object v0, p0, Lo1/E;->j0:Lo1/J;

    .line 6
    .line 7
    iget-object v0, v0, Lo1/J;->d:Lo1/E$d;

    .line 8
    .line 9
    sget-object v1, Lo1/E$d;->Idle:Lo1/E$d;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    if-ne v0, v1, :cond_a

    .line 13
    .line 14
    invoke-virtual {p0}, Lo1/E;->C()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-nez v0, :cond_a

    .line 19
    .line 20
    invoke-virtual {p0}, Lo1/E;->D()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-nez v0, :cond_a

    .line 25
    .line 26
    iget-boolean v0, p0, Lo1/E;->t0:Z

    .line 27
    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    goto/16 :goto_5

    .line 31
    .line 32
    :cond_0
    invoke-virtual {p0}, Lo1/E;->h()Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-nez v0, :cond_1

    .line 37
    .line 38
    goto/16 :goto_5

    .line 39
    .line 40
    :cond_1
    iget-object v0, p0, Lo1/E;->i0:Lo1/b0;

    .line 41
    .line 42
    iget-object v0, v0, Lo1/b0;->f:LO0/i$c;

    .line 43
    .line 44
    iget v1, v0, LO0/i$c;->d:I

    .line 45
    .line 46
    const/16 v3, 0x100

    .line 47
    .line 48
    and-int/2addr v1, v3

    .line 49
    if-eqz v1, :cond_a

    .line 50
    .line 51
    :goto_0
    if-eqz v0, :cond_a

    .line 52
    .line 53
    iget v1, v0, LO0/i$c;->c:I

    .line 54
    .line 55
    and-int/2addr v1, v3

    .line 56
    if-eqz v1, :cond_9

    .line 57
    .line 58
    const/4 v1, 0x0

    .line 59
    move-object v4, v0

    .line 60
    move-object v5, v1

    .line 61
    :goto_1
    if-eqz v4, :cond_9

    .line 62
    .line 63
    instance-of v6, v4, Lo1/t;

    .line 64
    .line 65
    if-eqz v6, :cond_2

    .line 66
    .line 67
    check-cast v4, Lo1/t;

    .line 68
    .line 69
    invoke-static {v4, v3}, Lo1/k;->e(Lo1/j;I)Lo1/d0;

    .line 70
    .line 71
    .line 72
    move-result-object v6

    .line 73
    invoke-interface {v4, v6}, Lo1/t;->m(Lo1/d0;)V

    .line 74
    .line 75
    .line 76
    goto :goto_4

    .line 77
    :cond_2
    iget v6, v4, LO0/i$c;->c:I

    .line 78
    .line 79
    and-int/2addr v6, v3

    .line 80
    if-eqz v6, :cond_8

    .line 81
    .line 82
    instance-of v6, v4, Lo1/m;

    .line 83
    .line 84
    if-eqz v6, :cond_8

    .line 85
    .line 86
    move-object v6, v4

    .line 87
    check-cast v6, Lo1/m;

    .line 88
    .line 89
    iget-object v6, v6, Lo1/m;->M:LO0/i$c;

    .line 90
    .line 91
    move v7, v2

    .line 92
    :goto_2
    const/4 v8, 0x1

    .line 93
    if-eqz v6, :cond_7

    .line 94
    .line 95
    iget v9, v6, LO0/i$c;->c:I

    .line 96
    .line 97
    and-int/2addr v9, v3

    .line 98
    if-eqz v9, :cond_6

    .line 99
    .line 100
    add-int/lit8 v7, v7, 0x1

    .line 101
    .line 102
    if-ne v7, v8, :cond_3

    .line 103
    .line 104
    move-object v4, v6

    .line 105
    goto :goto_3

    .line 106
    :cond_3
    if-nez v5, :cond_4

    .line 107
    .line 108
    new-instance v5, LB0/c;

    .line 109
    .line 110
    const/16 v8, 0x10

    .line 111
    .line 112
    new-array v8, v8, [LO0/i$c;

    .line 113
    .line 114
    invoke-direct {v5, v2, v8}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 115
    .line 116
    .line 117
    :cond_4
    if-eqz v4, :cond_5

    .line 118
    .line 119
    invoke-virtual {v5, v4}, LB0/c;->e(Ljava/lang/Object;)V

    .line 120
    .line 121
    .line 122
    move-object v4, v1

    .line 123
    :cond_5
    invoke-virtual {v5, v6}, LB0/c;->e(Ljava/lang/Object;)V

    .line 124
    .line 125
    .line 126
    :cond_6
    :goto_3
    iget-object v6, v6, LO0/i$c;->f:LO0/i$c;

    .line 127
    .line 128
    goto :goto_2

    .line 129
    :cond_7
    if-ne v7, v8, :cond_8

    .line 130
    .line 131
    goto :goto_1

    .line 132
    :cond_8
    :goto_4
    invoke-static {v5}, Lo1/k;->b(LB0/c;)LO0/i$c;

    .line 133
    .line 134
    .line 135
    move-result-object v4

    .line 136
    goto :goto_1

    .line 137
    :cond_9
    iget v1, v0, LO0/i$c;->d:I

    .line 138
    .line 139
    and-int/2addr v1, v3

    .line 140
    if-eqz v1, :cond_a

    .line 141
    .line 142
    iget-object v0, v0, LO0/i$c;->f:LO0/i$c;

    .line 143
    .line 144
    goto :goto_0

    .line 145
    :cond_a
    :goto_5
    iput-boolean v2, p0, Lo1/E;->r0:Z

    .line 146
    .line 147
    invoke-virtual {p0}, Lo1/E;->K()LB0/c;

    .line 148
    .line 149
    .line 150
    move-result-object p0

    .line 151
    iget-object v0, p0, LB0/c;->a:[Ljava/lang/Object;

    .line 152
    .line 153
    iget p0, p0, LB0/c;->c:I

    .line 154
    .line 155
    :goto_6
    if-ge v2, p0, :cond_b

    .line 156
    .line 157
    aget-object v1, v0, v2

    .line 158
    .line 159
    check-cast v1, Lo1/E;

    .line 160
    .line 161
    invoke-static {v1}, LV/P;->a(Lo1/E;)V

    .line 162
    .line 163
    .line 164
    add-int/lit8 v2, v2, 0x1

    .line 165
    .line 166
    goto :goto_6

    .line 167
    :cond_b
    return-void
.end method


# virtual methods
.method public b()Ljava/lang/Object;
    .locals 9

    .line 1
    iget-object v0, p0, LV/P;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lcom/google/android/gms/internal/measurement/x2;

    .line 4
    .line 5
    iget-object p0, p0, LV/P;->b:Ljava/io/Serializable;

    .line 6
    .line 7
    check-cast p0, Ljava/lang/String;

    .line 8
    .line 9
    iget-object v0, v0, Lcom/google/android/gms/internal/measurement/x2;->a:Landroid/content/Context;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    sget-object v1, Lcom/google/android/gms/internal/measurement/i2;->a:Lcom/google/android/gms/internal/measurement/k2;

    .line 19
    .line 20
    if-eqz v0, :cond_e

    .line 21
    .line 22
    monitor-enter v1

    .line 23
    :try_start_0
    iget-object v2, v1, Lcom/google/android/gms/internal/measurement/k2;->b:Ljava/util/HashMap;

    .line 24
    .line 25
    const/4 v3, 0x1

    .line 26
    const/4 v4, 0x0

    .line 27
    if-nez v2, :cond_0

    .line 28
    .line 29
    iget-object v2, v1, Lcom/google/android/gms/internal/measurement/k2;->a:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 30
    .line 31
    invoke-virtual {v2, v4}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 32
    .line 33
    .line 34
    new-instance v2, Ljava/util/HashMap;

    .line 35
    .line 36
    const/16 v5, 0x10

    .line 37
    .line 38
    const/high16 v6, 0x3f800000    # 1.0f

    .line 39
    .line 40
    invoke-direct {v2, v5, v6}, Ljava/util/HashMap;-><init>(IF)V

    .line 41
    .line 42
    .line 43
    iput-object v2, v1, Lcom/google/android/gms/internal/measurement/k2;->b:Ljava/util/HashMap;

    .line 44
    .line 45
    new-instance v2, Ljava/lang/Object;

    .line 46
    .line 47
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 48
    .line 49
    .line 50
    iput-object v2, v1, Lcom/google/android/gms/internal/measurement/k2;->g:Ljava/lang/Object;

    .line 51
    .line 52
    sget-object v2, Lcom/google/android/gms/internal/measurement/h2;->a:Landroid/net/Uri;

    .line 53
    .line 54
    new-instance v5, Lcom/google/android/gms/internal/measurement/n2;

    .line 55
    .line 56
    invoke-direct {v5, v1}, Lcom/google/android/gms/internal/measurement/n2;-><init>(Lcom/google/android/gms/internal/measurement/k2;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v0, v2, v3, v5}, Landroid/content/ContentResolver;->registerContentObserver(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V

    .line 60
    .line 61
    .line 62
    goto :goto_0

    .line 63
    :catchall_0
    move-exception p0

    .line 64
    goto/16 :goto_6

    .line 65
    .line 66
    :cond_0
    iget-object v2, v1, Lcom/google/android/gms/internal/measurement/k2;->a:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 67
    .line 68
    invoke-virtual {v2, v4}, Ljava/util/concurrent/atomic/AtomicBoolean;->getAndSet(Z)Z

    .line 69
    .line 70
    .line 71
    move-result v2

    .line 72
    if-eqz v2, :cond_1

    .line 73
    .line 74
    iget-object v2, v1, Lcom/google/android/gms/internal/measurement/k2;->b:Ljava/util/HashMap;

    .line 75
    .line 76
    invoke-virtual {v2}, Ljava/util/HashMap;->clear()V

    .line 77
    .line 78
    .line 79
    iget-object v2, v1, Lcom/google/android/gms/internal/measurement/k2;->c:Ljava/util/HashMap;

    .line 80
    .line 81
    invoke-virtual {v2}, Ljava/util/HashMap;->clear()V

    .line 82
    .line 83
    .line 84
    iget-object v2, v1, Lcom/google/android/gms/internal/measurement/k2;->d:Ljava/util/HashMap;

    .line 85
    .line 86
    invoke-virtual {v2}, Ljava/util/HashMap;->clear()V

    .line 87
    .line 88
    .line 89
    iget-object v2, v1, Lcom/google/android/gms/internal/measurement/k2;->e:Ljava/util/HashMap;

    .line 90
    .line 91
    invoke-virtual {v2}, Ljava/util/HashMap;->clear()V

    .line 92
    .line 93
    .line 94
    iget-object v2, v1, Lcom/google/android/gms/internal/measurement/k2;->f:Ljava/util/HashMap;

    .line 95
    .line 96
    invoke-virtual {v2}, Ljava/util/HashMap;->clear()V

    .line 97
    .line 98
    .line 99
    new-instance v2, Ljava/lang/Object;

    .line 100
    .line 101
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 102
    .line 103
    .line 104
    iput-object v2, v1, Lcom/google/android/gms/internal/measurement/k2;->g:Ljava/lang/Object;

    .line 105
    .line 106
    iput-boolean v4, v1, Lcom/google/android/gms/internal/measurement/k2;->h:Z

    .line 107
    .line 108
    :cond_1
    :goto_0
    iget-object v2, v1, Lcom/google/android/gms/internal/measurement/k2;->g:Ljava/lang/Object;

    .line 109
    .line 110
    iget-object v5, v1, Lcom/google/android/gms/internal/measurement/k2;->b:Ljava/util/HashMap;

    .line 111
    .line 112
    invoke-virtual {v5, p0}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 113
    .line 114
    .line 115
    move-result v5

    .line 116
    const/4 v6, 0x0

    .line 117
    if-eqz v5, :cond_3

    .line 118
    .line 119
    iget-object v0, v1, Lcom/google/android/gms/internal/measurement/k2;->b:Ljava/util/HashMap;

    .line 120
    .line 121
    invoke-virtual {v0, p0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object p0

    .line 125
    check-cast p0, Ljava/lang/String;

    .line 126
    .line 127
    if-eqz p0, :cond_2

    .line 128
    .line 129
    move-object v6, p0

    .line 130
    :cond_2
    monitor-exit v1

    .line 131
    return-object v6

    .line 132
    :cond_3
    iget-object v5, v1, Lcom/google/android/gms/internal/measurement/k2;->i:[Ljava/lang/String;

    .line 133
    .line 134
    array-length v7, v5

    .line 135
    :goto_1
    if-ge v4, v7, :cond_a

    .line 136
    .line 137
    aget-object v8, v5, v4

    .line 138
    .line 139
    invoke-virtual {p0, v8}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 140
    .line 141
    .line 142
    move-result v8

    .line 143
    if-eqz v8, :cond_9

    .line 144
    .line 145
    iget-boolean v2, v1, Lcom/google/android/gms/internal/measurement/k2;->h:Z

    .line 146
    .line 147
    if-nez v2, :cond_8

    .line 148
    .line 149
    iget-object v2, v1, Lcom/google/android/gms/internal/measurement/k2;->i:[Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 150
    .line 151
    :try_start_1
    iget-object v4, v1, Lcom/google/android/gms/internal/measurement/k2;->j:Lcom/google/android/gms/internal/measurement/l2;

    .line 152
    .line 153
    new-instance v5, Lcom/apple/android/music/library3/X0;

    .line 154
    .line 155
    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    .line 156
    .line 157
    .line 158
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 159
    .line 160
    .line 161
    invoke-static {v0, v2, v5}, Lcom/google/android/gms/internal/measurement/l2;->b(Landroid/content/ContentResolver;[Ljava/lang/String;Lcom/apple/android/music/library3/X0;)Ljava/util/HashMap;

    .line 162
    .line 163
    .line 164
    move-result-object v0
    :try_end_1
    .catch Lcom/google/android/gms/internal/measurement/p2; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 165
    :try_start_2
    invoke-virtual {v0}, Ljava/util/HashMap;->isEmpty()Z

    .line 166
    .line 167
    .line 168
    move-result v2

    .line 169
    if-nez v2, :cond_4

    .line 170
    .line 171
    invoke-virtual {v0}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 172
    .line 173
    .line 174
    move-result-object v2

    .line 175
    iget-object v4, v1, Lcom/google/android/gms/internal/measurement/k2;->c:Ljava/util/HashMap;

    .line 176
    .line 177
    invoke-virtual {v4}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 178
    .line 179
    .line 180
    move-result-object v4

    .line 181
    invoke-interface {v2, v4}, Ljava/util/Set;->removeAll(Ljava/util/Collection;)Z

    .line 182
    .line 183
    .line 184
    iget-object v4, v1, Lcom/google/android/gms/internal/measurement/k2;->d:Ljava/util/HashMap;

    .line 185
    .line 186
    invoke-virtual {v4}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 187
    .line 188
    .line 189
    move-result-object v4

    .line 190
    invoke-interface {v2, v4}, Ljava/util/Set;->removeAll(Ljava/util/Collection;)Z

    .line 191
    .line 192
    .line 193
    iget-object v4, v1, Lcom/google/android/gms/internal/measurement/k2;->e:Ljava/util/HashMap;

    .line 194
    .line 195
    invoke-virtual {v4}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 196
    .line 197
    .line 198
    move-result-object v4

    .line 199
    invoke-interface {v2, v4}, Ljava/util/Set;->removeAll(Ljava/util/Collection;)Z

    .line 200
    .line 201
    .line 202
    iget-object v4, v1, Lcom/google/android/gms/internal/measurement/k2;->f:Ljava/util/HashMap;

    .line 203
    .line 204
    invoke-virtual {v4}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 205
    .line 206
    .line 207
    move-result-object v4

    .line 208
    invoke-interface {v2, v4}, Ljava/util/Set;->removeAll(Ljava/util/Collection;)Z

    .line 209
    .line 210
    .line 211
    :cond_4
    invoke-virtual {v0}, Ljava/util/HashMap;->isEmpty()Z

    .line 212
    .line 213
    .line 214
    move-result v2

    .line 215
    if-nez v2, :cond_6

    .line 216
    .line 217
    iget-object v2, v1, Lcom/google/android/gms/internal/measurement/k2;->b:Ljava/util/HashMap;

    .line 218
    .line 219
    invoke-virtual {v2}, Ljava/util/HashMap;->isEmpty()Z

    .line 220
    .line 221
    .line 222
    move-result v2

    .line 223
    if-eqz v2, :cond_5

    .line 224
    .line 225
    iput-object v0, v1, Lcom/google/android/gms/internal/measurement/k2;->b:Ljava/util/HashMap;

    .line 226
    .line 227
    goto :goto_2

    .line 228
    :cond_5
    iget-object v2, v1, Lcom/google/android/gms/internal/measurement/k2;->b:Ljava/util/HashMap;

    .line 229
    .line 230
    invoke-virtual {v2, v0}, Ljava/util/HashMap;->putAll(Ljava/util/Map;)V

    .line 231
    .line 232
    .line 233
    :cond_6
    :goto_2
    iput-boolean v3, v1, Lcom/google/android/gms/internal/measurement/k2;->h:Z

    .line 234
    .line 235
    :catch_0
    iget-object v0, v1, Lcom/google/android/gms/internal/measurement/k2;->b:Ljava/util/HashMap;

    .line 236
    .line 237
    invoke-virtual {v0, p0}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 238
    .line 239
    .line 240
    move-result v0

    .line 241
    if-eqz v0, :cond_8

    .line 242
    .line 243
    iget-object v0, v1, Lcom/google/android/gms/internal/measurement/k2;->b:Ljava/util/HashMap;

    .line 244
    .line 245
    invoke-virtual {v0, p0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 246
    .line 247
    .line 248
    move-result-object p0

    .line 249
    check-cast p0, Ljava/lang/String;

    .line 250
    .line 251
    if-eqz p0, :cond_7

    .line 252
    .line 253
    move-object v6, p0

    .line 254
    :cond_7
    monitor-exit v1

    .line 255
    goto :goto_5

    .line 256
    :cond_8
    monitor-exit v1

    .line 257
    goto :goto_5

    .line 258
    :cond_9
    add-int/lit8 v4, v4, 0x1

    .line 259
    .line 260
    goto :goto_1

    .line 261
    :cond_a
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 262
    :try_start_3
    iget-object v3, v1, Lcom/google/android/gms/internal/measurement/k2;->j:Lcom/google/android/gms/internal/measurement/l2;

    .line 263
    .line 264
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 265
    .line 266
    .line 267
    invoke-static {v0, p0}, Lcom/google/android/gms/internal/measurement/l2;->a(Landroid/content/ContentResolver;Ljava/lang/String;)Ljava/lang/String;

    .line 268
    .line 269
    .line 270
    move-result-object v0
    :try_end_3
    .catch Lcom/google/android/gms/internal/measurement/p2; {:try_start_3 .. :try_end_3} :catch_1

    .line 271
    if-eqz v0, :cond_b

    .line 272
    .line 273
    invoke-virtual {v0, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 274
    .line 275
    .line 276
    move-result v3

    .line 277
    if-eqz v3, :cond_b

    .line 278
    .line 279
    move-object v0, v6

    .line 280
    :cond_b
    monitor-enter v1

    .line 281
    :try_start_4
    iget-object v3, v1, Lcom/google/android/gms/internal/measurement/k2;->g:Ljava/lang/Object;

    .line 282
    .line 283
    if-ne v2, v3, :cond_c

    .line 284
    .line 285
    iget-object v2, v1, Lcom/google/android/gms/internal/measurement/k2;->b:Ljava/util/HashMap;

    .line 286
    .line 287
    invoke-virtual {v2, p0, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 288
    .line 289
    .line 290
    goto :goto_3

    .line 291
    :catchall_1
    move-exception p0

    .line 292
    goto :goto_4

    .line 293
    :cond_c
    :goto_3
    monitor-exit v1

    .line 294
    if-eqz v0, :cond_d

    .line 295
    .line 296
    return-object v0

    .line 297
    :cond_d
    return-object v6

    .line 298
    :goto_4
    monitor-exit v1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 299
    throw p0

    .line 300
    :catch_1
    :goto_5
    return-object v6

    .line 301
    :goto_6
    :try_start_5
    monitor-exit v1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 302
    throw p0

    .line 303
    :cond_e
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 304
    .line 305
    .line 306
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 307
    .line 308
    const-string v0, "ContentResolver needed with GservicesDelegateSupplier.init()"

    .line 309
    .line 310
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 311
    .line 312
    .line 313
    throw p0
.end method
