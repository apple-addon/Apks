.class public final Lvg/S;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Lvg/B;

.field public final b:LBg/e;

.field public final c:LCg/b;

.field public final d:Lxg/f;

.field public final e:Lxg/o;

.field public final f:Lvg/K;

.field public final g:Lwg/i;


# direct methods
.method public constructor <init>(Lvg/B;LBg/e;LCg/b;Lxg/f;Lxg/o;Lvg/K;Lwg/i;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lvg/S;->a:Lvg/B;

    .line 5
    .line 6
    iput-object p2, p0, Lvg/S;->b:LBg/e;

    .line 7
    .line 8
    iput-object p3, p0, Lvg/S;->c:LCg/b;

    .line 9
    .line 10
    iput-object p4, p0, Lvg/S;->d:Lxg/f;

    .line 11
    .line 12
    iput-object p5, p0, Lvg/S;->e:Lxg/o;

    .line 13
    .line 14
    iput-object p6, p0, Lvg/S;->f:Lvg/K;

    .line 15
    .line 16
    iput-object p7, p0, Lvg/S;->g:Lwg/i;

    .line 17
    .line 18
    return-void
.end method

.method public static a(Lyg/l;Lxg/f;Lxg/o;Ljava/util/Map;)Lyg/l;
    .locals 9

    .line 1
    invoke-virtual {p0}, Lyg/l;->g()Lyg/l$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object p1, p1, Lxg/f;->b:Lxg/d;

    .line 6
    .line 7
    invoke-interface {p1}, Lxg/d;->b()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    new-instance v1, Lyg/v;

    .line 14
    .line 15
    invoke-direct {v1, p1}, Lyg/v;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    iput-object v1, v0, Lyg/l$a;->e:Lyg/F$e$d$d;

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const-string p1, "FirebaseCrashlytics"

    .line 22
    .line 23
    const/4 v1, 0x2

    .line 24
    invoke-static {p1, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 25
    .line 26
    .line 27
    :goto_0
    invoke-interface {p3}, Ljava/util/Map;->isEmpty()Z

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    iget-object v1, p2, Lxg/o;->d:Lxg/o$a;

    .line 32
    .line 33
    if-eqz p1, :cond_1

    .line 34
    .line 35
    iget-object p1, v1, Lxg/o$a;->a:Ljava/util/concurrent/atomic/AtomicMarkableReference;

    .line 36
    .line 37
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicMarkableReference;->getReference()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    check-cast p1, Lxg/e;

    .line 42
    .line 43
    monitor-enter p1

    .line 44
    :try_start_0
    new-instance p3, Ljava/util/HashMap;

    .line 45
    .line 46
    iget-object v1, p1, Lxg/e;->a:Ljava/util/HashMap;

    .line 47
    .line 48
    invoke-direct {p3, v1}, Ljava/util/HashMap;-><init>(Ljava/util/Map;)V

    .line 49
    .line 50
    .line 51
    invoke-static {p3}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    .line 52
    .line 53
    .line 54
    move-result-object p3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 55
    monitor-exit p1

    .line 56
    goto :goto_2

    .line 57
    :catchall_0
    move-exception v0

    .line 58
    move-object p0, v0

    .line 59
    :try_start_1
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 60
    throw p0

    .line 61
    :cond_1
    iget-object p1, v1, Lxg/o$a;->a:Ljava/util/concurrent/atomic/AtomicMarkableReference;

    .line 62
    .line 63
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicMarkableReference;->getReference()Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    check-cast p1, Lxg/e;

    .line 68
    .line 69
    monitor-enter p1

    .line 70
    :try_start_2
    new-instance v1, Ljava/util/HashMap;

    .line 71
    .line 72
    iget-object v2, p1, Lxg/e;->a:Ljava/util/HashMap;

    .line 73
    .line 74
    invoke-direct {v1, v2}, Ljava/util/HashMap;-><init>(Ljava/util/Map;)V

    .line 75
    .line 76
    .line 77
    invoke-static {v1}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    .line 78
    .line 79
    .line 80
    move-result-object v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 81
    monitor-exit p1

    .line 82
    new-instance p1, Ljava/util/HashMap;

    .line 83
    .line 84
    invoke-direct {p1, v1}, Ljava/util/HashMap;-><init>(Ljava/util/Map;)V

    .line 85
    .line 86
    .line 87
    invoke-interface {p3}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 88
    .line 89
    .line 90
    move-result-object p3

    .line 91
    invoke-interface {p3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 92
    .line 93
    .line 94
    move-result-object p3

    .line 95
    :cond_2
    :goto_1
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    .line 96
    .line 97
    .line 98
    move-result v1

    .line 99
    if-eqz v1, :cond_4

    .line 100
    .line 101
    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    check-cast v1, Ljava/util/Map$Entry;

    .line 106
    .line 107
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v2

    .line 111
    check-cast v2, Ljava/lang/String;

    .line 112
    .line 113
    const/16 v3, 0x400

    .line 114
    .line 115
    invoke-static {v3, v2}, Lxg/e;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v2

    .line 119
    invoke-virtual {p1}, Ljava/util/HashMap;->size()I

    .line 120
    .line 121
    .line 122
    move-result v4

    .line 123
    const/16 v5, 0x40

    .line 124
    .line 125
    if-lt v4, v5, :cond_3

    .line 126
    .line 127
    invoke-virtual {p1, v2}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 128
    .line 129
    .line 130
    move-result v4

    .line 131
    if-eqz v4, :cond_2

    .line 132
    .line 133
    :cond_3
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object v1

    .line 137
    check-cast v1, Ljava/lang/String;

    .line 138
    .line 139
    invoke-static {v3, v1}, Lxg/e;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v1

    .line 143
    invoke-virtual {p1, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    goto :goto_1

    .line 147
    :cond_4
    invoke-static {p1}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    .line 148
    .line 149
    .line 150
    move-result-object p3

    .line 151
    :goto_2
    invoke-static {p3}, Lvg/S;->d(Ljava/util/Map;)Ljava/util/List;

    .line 152
    .line 153
    .line 154
    move-result-object v3

    .line 155
    iget-object p1, p2, Lxg/o;->e:Lxg/o$a;

    .line 156
    .line 157
    iget-object p1, p1, Lxg/o$a;->a:Ljava/util/concurrent/atomic/AtomicMarkableReference;

    .line 158
    .line 159
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicMarkableReference;->getReference()Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    move-result-object p1

    .line 163
    move-object p2, p1

    .line 164
    check-cast p2, Lxg/e;

    .line 165
    .line 166
    monitor-enter p2

    .line 167
    :try_start_3
    new-instance p1, Ljava/util/HashMap;

    .line 168
    .line 169
    iget-object p3, p2, Lxg/e;->a:Ljava/util/HashMap;

    .line 170
    .line 171
    invoke-direct {p1, p3}, Ljava/util/HashMap;-><init>(Ljava/util/Map;)V

    .line 172
    .line 173
    .line 174
    invoke-static {p1}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    .line 175
    .line 176
    .line 177
    move-result-object p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 178
    monitor-exit p2

    .line 179
    invoke-static {p1}, Lvg/S;->d(Ljava/util/Map;)Ljava/util/List;

    .line 180
    .line 181
    .line 182
    move-result-object v4

    .line 183
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    .line 184
    .line 185
    .line 186
    move-result p1

    .line 187
    if-eqz p1, :cond_5

    .line 188
    .line 189
    invoke-interface {v4}, Ljava/util/List;->isEmpty()Z

    .line 190
    .line 191
    .line 192
    move-result p1

    .line 193
    if-nez p1, :cond_7

    .line 194
    .line 195
    :cond_5
    iget-object p0, p0, Lyg/l;->c:Lyg/F$e$d$a;

    .line 196
    .line 197
    invoke-virtual {p0}, Lyg/F$e$d$a;->h()Lyg/m$a;

    .line 198
    .line 199
    .line 200
    move-result-object p0

    .line 201
    iput-object v3, p0, Lyg/m$a;->b:Ljava/util/List;

    .line 202
    .line 203
    iput-object v4, p0, Lyg/m$a;->c:Ljava/util/List;

    .line 204
    .line 205
    iget-byte p1, p0, Lyg/m$a;->h:B

    .line 206
    .line 207
    const/4 p2, 0x1

    .line 208
    if-ne p1, p2, :cond_8

    .line 209
    .line 210
    iget-object v2, p0, Lyg/m$a;->a:Lyg/F$e$d$a$b;

    .line 211
    .line 212
    if-nez v2, :cond_6

    .line 213
    .line 214
    goto :goto_3

    .line 215
    :cond_6
    new-instance v1, Lyg/m;

    .line 216
    .line 217
    iget-object v5, p0, Lyg/m$a;->d:Ljava/lang/Boolean;

    .line 218
    .line 219
    iget-object v6, p0, Lyg/m$a;->e:Lyg/F$e$d$a$c;

    .line 220
    .line 221
    iget-object v7, p0, Lyg/m$a;->f:Ljava/util/List;

    .line 222
    .line 223
    iget v8, p0, Lyg/m$a;->g:I

    .line 224
    .line 225
    invoke-direct/range {v1 .. v8}, Lyg/m;-><init>(Lyg/F$e$d$a$b;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;Lyg/F$e$d$a$c;Ljava/util/List;I)V

    .line 226
    .line 227
    .line 228
    iput-object v1, v0, Lyg/l$a;->c:Lyg/F$e$d$a;

    .line 229
    .line 230
    :cond_7
    invoke-virtual {v0}, Lyg/l$a;->a()Lyg/l;

    .line 231
    .line 232
    .line 233
    move-result-object p0

    .line 234
    return-object p0

    .line 235
    :cond_8
    :goto_3
    new-instance p1, Ljava/lang/StringBuilder;

    .line 236
    .line 237
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 238
    .line 239
    .line 240
    iget-object p3, p0, Lyg/m$a;->a:Lyg/F$e$d$a$b;

    .line 241
    .line 242
    if-nez p3, :cond_9

    .line 243
    .line 244
    const-string p3, " execution"

    .line 245
    .line 246
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 247
    .line 248
    .line 249
    :cond_9
    iget-byte p0, p0, Lyg/m$a;->h:B

    .line 250
    .line 251
    and-int/2addr p0, p2

    .line 252
    if-nez p0, :cond_a

    .line 253
    .line 254
    const-string p0, " uiOrientation"

    .line 255
    .line 256
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 257
    .line 258
    .line 259
    :cond_a
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 260
    .line 261
    const-string p2, "Missing required properties:"

    .line 262
    .line 263
    invoke-static {p2, p1}, LA3/f;->d(Ljava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 264
    .line 265
    .line 266
    move-result-object p1

    .line 267
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 268
    .line 269
    .line 270
    throw p0

    .line 271
    :catchall_1
    move-exception v0

    .line 272
    move-object p0, v0

    .line 273
    :try_start_4
    monitor-exit p2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 274
    throw p0

    .line 275
    :catchall_2
    move-exception v0

    .line 276
    move-object p0, v0

    .line 277
    :try_start_5
    monitor-exit p1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 278
    throw p0
.end method

.method public static b(Lyg/l;Lxg/o;)Lyg/F$e$d;
    .locals 7

    .line 1
    iget-object p1, p1, Lxg/o;->f:Lxg/m;

    .line 2
    .line 3
    monitor-enter p1

    .line 4
    :try_start_0
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    iget-object v1, p1, Lxg/m;->a:Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    monitor-exit p1

    .line 16
    new-instance p1, Ljava/util/ArrayList;

    .line 17
    .line 18
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 19
    .line 20
    .line 21
    const/4 v1, 0x0

    .line 22
    :goto_0
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    if-ge v1, v2, :cond_4

    .line 27
    .line 28
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    check-cast v2, Lxg/l;

    .line 33
    .line 34
    new-instance v3, Lyg/w$a;

    .line 35
    .line 36
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v2}, Lxg/l;->f()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v4

    .line 43
    if-eqz v4, :cond_3

    .line 44
    .line 45
    invoke-virtual {v2}, Lxg/l;->d()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v5

    .line 49
    if-eqz v5, :cond_2

    .line 50
    .line 51
    new-instance v6, Lyg/x;

    .line 52
    .line 53
    invoke-direct {v6, v5, v4}, Lyg/x;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    iput-object v6, v3, Lyg/w$a;->a:Lyg/x;

    .line 57
    .line 58
    invoke-virtual {v2}, Lxg/l;->b()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v4

    .line 62
    if-eqz v4, :cond_1

    .line 63
    .line 64
    iput-object v4, v3, Lyg/w$a;->b:Ljava/lang/String;

    .line 65
    .line 66
    invoke-virtual {v2}, Lxg/l;->c()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v4

    .line 70
    if-eqz v4, :cond_0

    .line 71
    .line 72
    iput-object v4, v3, Lyg/w$a;->c:Ljava/lang/String;

    .line 73
    .line 74
    invoke-virtual {v2}, Lxg/l;->e()J

    .line 75
    .line 76
    .line 77
    move-result-wide v4

    .line 78
    iput-wide v4, v3, Lyg/w$a;->d:J

    .line 79
    .line 80
    iget-byte v2, v3, Lyg/w$a;->e:B

    .line 81
    .line 82
    or-int/lit8 v2, v2, 0x1

    .line 83
    .line 84
    int-to-byte v2, v2

    .line 85
    iput-byte v2, v3, Lyg/w$a;->e:B

    .line 86
    .line 87
    invoke-virtual {v3}, Lyg/w$a;->a()Lyg/w;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    add-int/lit8 v1, v1, 0x1

    .line 95
    .line 96
    goto :goto_0

    .line 97
    :cond_0
    new-instance p0, Ljava/lang/NullPointerException;

    .line 98
    .line 99
    const-string p1, "Null parameterValue"

    .line 100
    .line 101
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    throw p0

    .line 105
    :cond_1
    new-instance p0, Ljava/lang/NullPointerException;

    .line 106
    .line 107
    const-string p1, "Null parameterKey"

    .line 108
    .line 109
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    throw p0

    .line 113
    :cond_2
    new-instance p0, Ljava/lang/NullPointerException;

    .line 114
    .line 115
    const-string p1, "Null rolloutId"

    .line 116
    .line 117
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    throw p0

    .line 121
    :cond_3
    new-instance p0, Ljava/lang/NullPointerException;

    .line 122
    .line 123
    const-string p1, "Null variantId"

    .line 124
    .line 125
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    throw p0

    .line 129
    :cond_4
    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 130
    .line 131
    .line 132
    move-result v0

    .line 133
    if-eqz v0, :cond_5

    .line 134
    .line 135
    return-object p0

    .line 136
    :cond_5
    invoke-virtual {p0}, Lyg/l;->g()Lyg/l$a;

    .line 137
    .line 138
    .line 139
    move-result-object p0

    .line 140
    new-instance v0, Lyg/y;

    .line 141
    .line 142
    invoke-direct {v0, p1}, Lyg/y;-><init>(Ljava/util/List;)V

    .line 143
    .line 144
    .line 145
    iput-object v0, p0, Lyg/l$a;->f:Lyg/F$e$d$f;

    .line 146
    .line 147
    invoke-virtual {p0}, Lyg/l$a;->a()Lyg/l;

    .line 148
    .line 149
    .line 150
    move-result-object p0

    .line 151
    return-object p0

    .line 152
    :catchall_0
    move-exception p0

    .line 153
    :try_start_1
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 154
    throw p0
.end method

.method public static c(Landroid/content/Context;Lvg/K;LBg/g;Lvg/a;Lxg/f;Lxg/o;LEg/a;LDg/h;LRe/C3;Lvg/l;Lwg/i;)Lvg/S;
    .locals 8

    .line 1
    new-instance v0, Lvg/B;

    .line 2
    .line 3
    move-object v1, p0

    .line 4
    move-object v2, p1

    .line 5
    move-object v3, p3

    .line 6
    move-object v4, p6

    .line 7
    move-object v5, p7

    .line 8
    invoke-direct/range {v0 .. v5}, Lvg/B;-><init>(Landroid/content/Context;Lvg/K;Lvg/a;LEg/a;LDg/h;)V

    .line 9
    .line 10
    .line 11
    new-instance v2, LBg/e;

    .line 12
    .line 13
    move-object/from16 p3, p9

    .line 14
    .line 15
    invoke-direct {v2, p2, p7, p3}, LBg/e;-><init>(LBg/g;LDg/h;Lvg/l;)V

    .line 16
    .line 17
    .line 18
    sget-object p2, LCg/b;->b:Lzg/a;

    .line 19
    .line 20
    invoke-static {p0}, LHd/y;->b(Landroid/content/Context;)V

    .line 21
    .line 22
    .line 23
    invoke-static {}, LHd/y;->a()LHd/y;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    new-instance p2, LFd/a;

    .line 28
    .line 29
    sget-object p3, LCg/b;->c:Ljava/lang/String;

    .line 30
    .line 31
    sget-object p6, LCg/b;->d:Ljava/lang/String;

    .line 32
    .line 33
    invoke-direct {p2, p3, p6}, LFd/a;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0, p2}, LHd/y;->c(LFd/a;)LHd/v;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    new-instance p2, LEd/c;

    .line 41
    .line 42
    const-string p3, "json"

    .line 43
    .line 44
    invoke-direct {p2, p3}, LEd/c;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    sget-object p3, LCg/b;->e:LCg/a;

    .line 48
    .line 49
    const-string p6, "FIREBASE_CRASHLYTICS_REPORT"

    .line 50
    .line 51
    invoke-virtual {p0, p6, p2, p3}, LHd/v;->a(Ljava/lang/String;LEd/c;LEd/g;)LHd/x;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    new-instance p2, LCg/e;

    .line 56
    .line 57
    invoke-virtual {p7}, LDg/h;->b()LDg/d;

    .line 58
    .line 59
    .line 60
    move-result-object p3

    .line 61
    move-object/from16 p6, p8

    .line 62
    .line 63
    invoke-direct {p2, p0, p3, p6}, LCg/e;-><init>(LEd/h;LDg/d;LRe/C3;)V

    .line 64
    .line 65
    .line 66
    new-instance v3, LCg/b;

    .line 67
    .line 68
    invoke-direct {v3, p2}, LCg/b;-><init>(LCg/e;)V

    .line 69
    .line 70
    .line 71
    move-object v1, v0

    .line 72
    new-instance v0, Lvg/S;

    .line 73
    .line 74
    move-object v6, p1

    .line 75
    move-object v4, p4

    .line 76
    move-object v5, p5

    .line 77
    move-object/from16 v7, p10

    .line 78
    .line 79
    invoke-direct/range {v0 .. v7}, Lvg/S;-><init>(Lvg/B;LBg/e;LCg/b;Lxg/f;Lxg/o;Lvg/K;Lwg/i;)V

    .line 80
    .line 81
    .line 82
    return-object v0
.end method

.method public static d(Ljava/util/Map;)Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/util/List<",
            "Lyg/F$c;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0}, Ljava/util/Map;->size()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->ensureCapacity(I)V

    .line 11
    .line 12
    .line 13
    invoke-interface {p0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_2

    .line 26
    .line 27
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    check-cast v1, Ljava/util/Map$Entry;

    .line 32
    .line 33
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    check-cast v2, Ljava/lang/String;

    .line 38
    .line 39
    if-eqz v2, :cond_1

    .line 40
    .line 41
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    check-cast v1, Ljava/lang/String;

    .line 46
    .line 47
    if-eqz v1, :cond_0

    .line 48
    .line 49
    new-instance v3, Lyg/e;

    .line 50
    .line 51
    invoke-direct {v3, v2, v1}, Lyg/e;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_0
    new-instance p0, Ljava/lang/NullPointerException;

    .line 59
    .line 60
    const-string v0, "Null value"

    .line 61
    .line 62
    invoke-direct {p0, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    throw p0

    .line 66
    :cond_1
    new-instance p0, Ljava/lang/NullPointerException;

    .line 67
    .line 68
    const-string v0, "Null key"

    .line 69
    .line 70
    invoke-direct {p0, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    throw p0

    .line 74
    :cond_2
    new-instance p0, Lvg/Q;

    .line 75
    .line 76
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 77
    .line 78
    .line 79
    invoke-static {v0, p0}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 80
    .line 81
    .line 82
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    return-object p0
.end method


# virtual methods
.method public final e(Ljava/lang/Throwable;Ljava/lang/Thread;Ljava/lang/String;Lxg/c;Z)V
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p3

    .line 4
    .line 5
    move-object/from16 v2, p4

    .line 6
    .line 7
    const-string v3, "crash"

    .line 8
    .line 9
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v3

    .line 13
    iget-object v4, v0, Lvg/S;->a:Lvg/B;

    .line 14
    .line 15
    iget-object v5, v4, Lvg/B;->a:Landroid/content/Context;

    .line 16
    .line 17
    invoke-virtual {v5}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 18
    .line 19
    .line 20
    move-result-object v6

    .line 21
    invoke-virtual {v6}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 22
    .line 23
    .line 24
    move-result-object v6

    .line 25
    iget v14, v6, Landroid/content/res/Configuration;->orientation:I

    .line 26
    .line 27
    new-instance v6, Ljava/util/Stack;

    .line 28
    .line 29
    invoke-direct {v6}, Ljava/util/Stack;-><init>()V

    .line 30
    .line 31
    .line 32
    move-object/from16 v7, p1

    .line 33
    .line 34
    :goto_0
    if-eqz v7, :cond_0

    .line 35
    .line 36
    invoke-virtual {v6, v7}, Ljava/util/Stack;->push(Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v7}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 40
    .line 41
    .line 42
    move-result-object v7

    .line 43
    goto :goto_0

    .line 44
    :cond_0
    const/4 v7, 0x0

    .line 45
    move-object v8, v7

    .line 46
    :goto_1
    invoke-virtual {v6}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 47
    .line 48
    .line 49
    move-result v9

    .line 50
    iget-object v10, v4, Lvg/B;->d:LEg/a;

    .line 51
    .line 52
    if-nez v9, :cond_1

    .line 53
    .line 54
    invoke-virtual {v6}, Ljava/util/Stack;->pop()Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v9

    .line 58
    check-cast v9, Ljava/lang/Throwable;

    .line 59
    .line 60
    new-instance v11, LEg/d;

    .line 61
    .line 62
    invoke-virtual {v9}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v12

    .line 66
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 67
    .line 68
    .line 69
    move-result-object v13

    .line 70
    invoke-virtual {v13}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v13

    .line 74
    invoke-virtual {v9}, Ljava/lang/Throwable;->getStackTrace()[Ljava/lang/StackTraceElement;

    .line 75
    .line 76
    .line 77
    move-result-object v9

    .line 78
    invoke-virtual {v10, v9}, LEg/a;->b([Ljava/lang/StackTraceElement;)[Ljava/lang/StackTraceElement;

    .line 79
    .line 80
    .line 81
    move-result-object v9

    .line 82
    invoke-direct {v11, v12, v13, v9, v8}, LEg/d;-><init>(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/StackTraceElement;LEg/d;)V

    .line 83
    .line 84
    .line 85
    move-object v8, v11

    .line 86
    goto :goto_1

    .line 87
    :cond_1
    new-instance v6, Lyg/l$a;

    .line 88
    .line 89
    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    .line 90
    .line 91
    .line 92
    iput-object v1, v6, Lyg/l$a;->b:Ljava/lang/String;

    .line 93
    .line 94
    iget-wide v11, v2, Lxg/c;->b:J

    .line 95
    .line 96
    iput-wide v11, v6, Lyg/l$a;->a:J

    .line 97
    .line 98
    iget-byte v1, v6, Lyg/l$a;->g:B

    .line 99
    .line 100
    const/4 v9, 0x1

    .line 101
    or-int/2addr v1, v9

    .line 102
    int-to-byte v1, v1

    .line 103
    iput-byte v1, v6, Lyg/l$a;->g:B

    .line 104
    .line 105
    sget-object v1, Lsg/g;->a:Lsg/g;

    .line 106
    .line 107
    invoke-virtual {v1, v5}, Lsg/g;->c(Landroid/content/Context;)Lyg/F$e$d$a$c;

    .line 108
    .line 109
    .line 110
    move-result-object v12

    .line 111
    invoke-virtual {v12}, Lyg/F$e$d$a$c;->a()I

    .line 112
    .line 113
    .line 114
    move-result v1

    .line 115
    if-lez v1, :cond_3

    .line 116
    .line 117
    invoke-virtual {v12}, Lyg/F$e$d$a$c;->a()I

    .line 118
    .line 119
    .line 120
    move-result v1

    .line 121
    const/16 v7, 0x64

    .line 122
    .line 123
    if-eq v1, v7, :cond_2

    .line 124
    .line 125
    move v1, v9

    .line 126
    goto :goto_2

    .line 127
    :cond_2
    const/4 v1, 0x0

    .line 128
    :goto_2
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 129
    .line 130
    .line 131
    move-result-object v7

    .line 132
    :cond_3
    invoke-static {v5}, Lsg/g;->b(Landroid/content/Context;)Ljava/util/ArrayList;

    .line 133
    .line 134
    .line 135
    move-result-object v13

    .line 136
    int-to-byte v1, v9

    .line 137
    new-instance v5, Ljava/util/ArrayList;

    .line 138
    .line 139
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 140
    .line 141
    .line 142
    iget-object v15, v8, LEg/d;->c:[Ljava/lang/StackTraceElement;

    .line 143
    .line 144
    invoke-virtual/range {p2 .. p2}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v11

    .line 148
    move-object/from16 p3, v7

    .line 149
    .line 150
    const-string v7, "Null name"

    .line 151
    .line 152
    if-eqz v11, :cond_11

    .line 153
    .line 154
    move-object/from16 v16, v12

    .line 155
    .line 156
    int-to-byte v12, v9

    .line 157
    const/4 v9, 0x4

    .line 158
    invoke-static {v15, v9}, Lvg/B;->d([Ljava/lang/StackTraceElement;I)Ljava/util/List;

    .line 159
    .line 160
    .line 161
    move-result-object v15

    .line 162
    const-string v9, "Null frames"

    .line 163
    .line 164
    if-eqz v15, :cond_10

    .line 165
    .line 166
    move-object/from16 v18, v13

    .line 167
    .line 168
    const-string v13, " importance"

    .line 169
    .line 170
    move/from16 v19, v14

    .line 171
    .line 172
    const-string v14, "Missing required properties:"

    .line 173
    .line 174
    move/from16 v20, v3

    .line 175
    .line 176
    const/4 v3, 0x1

    .line 177
    if-ne v12, v3, :cond_e

    .line 178
    .line 179
    new-instance v3, Lyg/r;

    .line 180
    .line 181
    const/4 v2, 0x4

    .line 182
    invoke-direct {v3, v2, v11, v15}, Lyg/r;-><init>(ILjava/lang/String;Ljava/util/List;)V

    .line 183
    .line 184
    .line 185
    invoke-virtual {v5, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 186
    .line 187
    .line 188
    if-eqz p5, :cond_9

    .line 189
    .line 190
    invoke-static {}, Ljava/lang/Thread;->getAllStackTraces()Ljava/util/Map;

    .line 191
    .line 192
    .line 193
    move-result-object v2

    .line 194
    invoke-interface {v2}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 195
    .line 196
    .line 197
    move-result-object v2

    .line 198
    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 199
    .line 200
    .line 201
    move-result-object v2

    .line 202
    :goto_3
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 203
    .line 204
    .line 205
    move-result v3

    .line 206
    if-eqz v3, :cond_9

    .line 207
    .line 208
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 209
    .line 210
    .line 211
    move-result-object v3

    .line 212
    check-cast v3, Ljava/util/Map$Entry;

    .line 213
    .line 214
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 215
    .line 216
    .line 217
    move-result-object v11

    .line 218
    check-cast v11, Ljava/lang/Thread;

    .line 219
    .line 220
    move-object/from16 v15, p2

    .line 221
    .line 222
    invoke-virtual {v11, v15}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 223
    .line 224
    .line 225
    move-result v17

    .line 226
    if-nez v17, :cond_8

    .line 227
    .line 228
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 229
    .line 230
    .line 231
    move-result-object v3

    .line 232
    check-cast v3, [Ljava/lang/StackTraceElement;

    .line 233
    .line 234
    invoke-virtual {v10, v3}, LEg/a;->b([Ljava/lang/StackTraceElement;)[Ljava/lang/StackTraceElement;

    .line 235
    .line 236
    .line 237
    move-result-object v3

    .line 238
    invoke-virtual {v11}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 239
    .line 240
    .line 241
    move-result-object v11

    .line 242
    if-eqz v11, :cond_7

    .line 243
    .line 244
    move-object/from16 v17, v2

    .line 245
    .line 246
    const/4 v2, 0x0

    .line 247
    invoke-static {v3, v2}, Lvg/B;->d([Ljava/lang/StackTraceElement;I)Ljava/util/List;

    .line 248
    .line 249
    .line 250
    move-result-object v3

    .line 251
    if-eqz v3, :cond_6

    .line 252
    .line 253
    const/4 v2, 0x1

    .line 254
    if-ne v12, v2, :cond_4

    .line 255
    .line 256
    new-instance v2, Lyg/r;

    .line 257
    .line 258
    move-object/from16 v21, v10

    .line 259
    .line 260
    const/4 v10, 0x0

    .line 261
    invoke-direct {v2, v10, v11, v3}, Lyg/r;-><init>(ILjava/lang/String;Ljava/util/List;)V

    .line 262
    .line 263
    .line 264
    invoke-virtual {v5, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 265
    .line 266
    .line 267
    goto :goto_4

    .line 268
    :cond_4
    new-instance v0, Ljava/lang/StringBuilder;

    .line 269
    .line 270
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 271
    .line 272
    .line 273
    if-nez v12, :cond_5

    .line 274
    .line 275
    invoke-virtual {v0, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 276
    .line 277
    .line 278
    :cond_5
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 279
    .line 280
    invoke-static {v14, v0}, LA3/f;->d(Ljava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 281
    .line 282
    .line 283
    move-result-object v0

    .line 284
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 285
    .line 286
    .line 287
    throw v1

    .line 288
    :cond_6
    new-instance v0, Ljava/lang/NullPointerException;

    .line 289
    .line 290
    invoke-direct {v0, v9}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 291
    .line 292
    .line 293
    throw v0

    .line 294
    :cond_7
    new-instance v0, Ljava/lang/NullPointerException;

    .line 295
    .line 296
    invoke-direct {v0, v7}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 297
    .line 298
    .line 299
    throw v0

    .line 300
    :cond_8
    move-object/from16 v17, v2

    .line 301
    .line 302
    move-object/from16 v21, v10

    .line 303
    .line 304
    :goto_4
    move-object/from16 v2, v17

    .line 305
    .line 306
    move-object/from16 v10, v21

    .line 307
    .line 308
    goto :goto_3

    .line 309
    :cond_9
    invoke-static {v5}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 310
    .line 311
    .line 312
    move-result-object v9

    .line 313
    const/4 v10, 0x0

    .line 314
    invoke-static {v8, v10}, Lvg/B;->c(LEg/d;I)Lyg/p;

    .line 315
    .line 316
    .line 317
    move-result-object v10

    .line 318
    invoke-static {}, Lvg/B;->e()Lyg/q;

    .line 319
    .line 320
    .line 321
    move-result-object v12

    .line 322
    invoke-virtual {v4}, Lvg/B;->a()Ljava/util/List;

    .line 323
    .line 324
    .line 325
    move-result-object v13

    .line 326
    if-eqz v13, :cond_d

    .line 327
    .line 328
    new-instance v8, Lyg/n;

    .line 329
    .line 330
    const/4 v11, 0x0

    .line 331
    invoke-direct/range {v8 .. v13}, Lyg/n;-><init>(Ljava/util/List;Lyg/p;Lyg/F$a;Lyg/q;Ljava/util/List;)V

    .line 332
    .line 333
    .line 334
    const/4 v2, 0x1

    .line 335
    if-ne v1, v2, :cond_b

    .line 336
    .line 337
    new-instance v7, Lyg/m;

    .line 338
    .line 339
    const/4 v10, 0x0

    .line 340
    const/4 v9, 0x0

    .line 341
    move-object/from16 v11, p3

    .line 342
    .line 343
    move-object/from16 v12, v16

    .line 344
    .line 345
    move-object/from16 v13, v18

    .line 346
    .line 347
    move/from16 v14, v19

    .line 348
    .line 349
    invoke-direct/range {v7 .. v14}, Lyg/m;-><init>(Lyg/F$e$d$a$b;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;Lyg/F$e$d$a$c;Ljava/util/List;I)V

    .line 350
    .line 351
    .line 352
    iput-object v7, v6, Lyg/l$a;->c:Lyg/F$e$d$a;

    .line 353
    .line 354
    invoke-virtual {v4, v14}, Lvg/B;->b(I)Lyg/u;

    .line 355
    .line 356
    .line 357
    move-result-object v1

    .line 358
    iput-object v1, v6, Lyg/l$a;->d:Lyg/F$e$d$c;

    .line 359
    .line 360
    invoke-virtual {v6}, Lyg/l$a;->a()Lyg/l;

    .line 361
    .line 362
    .line 363
    move-result-object v1

    .line 364
    iget-object v2, v0, Lvg/S;->d:Lxg/f;

    .line 365
    .line 366
    iget-object v3, v0, Lvg/S;->e:Lxg/o;

    .line 367
    .line 368
    move-object/from16 v4, p4

    .line 369
    .line 370
    iget-object v5, v4, Lxg/c;->c:Ljava/util/Map;

    .line 371
    .line 372
    invoke-static {v1, v2, v3, v5}, Lvg/S;->a(Lyg/l;Lxg/f;Lxg/o;Ljava/util/Map;)Lyg/l;

    .line 373
    .line 374
    .line 375
    move-result-object v1

    .line 376
    invoke-static {v1, v3}, Lvg/S;->b(Lyg/l;Lxg/o;)Lyg/F$e$d;

    .line 377
    .line 378
    .line 379
    move-result-object v1

    .line 380
    if-nez p5, :cond_a

    .line 381
    .line 382
    iget-object v2, v0, Lvg/S;->g:Lwg/i;

    .line 383
    .line 384
    iget-object v2, v2, Lwg/i;->b:Lwg/b;

    .line 385
    .line 386
    new-instance v3, Lvg/P;

    .line 387
    .line 388
    move/from16 v5, v20

    .line 389
    .line 390
    invoke-direct {v3, v0, v1, v4, v5}, Lvg/P;-><init>(Lvg/S;Lyg/F$e$d;Lxg/c;Z)V

    .line 391
    .line 392
    .line 393
    invoke-virtual {v2, v3}, Lwg/b;->a(Ljava/lang/Runnable;)LVe/k;

    .line 394
    .line 395
    .line 396
    return-void

    .line 397
    :cond_a
    move/from16 v5, v20

    .line 398
    .line 399
    iget-object v0, v0, Lvg/S;->b:LBg/e;

    .line 400
    .line 401
    iget-object v2, v4, Lxg/c;->a:Ljava/lang/String;

    .line 402
    .line 403
    invoke-virtual {v0, v1, v2, v5}, LBg/e;->d(Lyg/F$e$d;Ljava/lang/String;Z)V

    .line 404
    .line 405
    .line 406
    return-void

    .line 407
    :cond_b
    new-instance v0, Ljava/lang/StringBuilder;

    .line 408
    .line 409
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 410
    .line 411
    .line 412
    if-nez v1, :cond_c

    .line 413
    .line 414
    const-string v1, " uiOrientation"

    .line 415
    .line 416
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 417
    .line 418
    .line 419
    :cond_c
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 420
    .line 421
    invoke-static {v14, v0}, LA3/f;->d(Ljava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 422
    .line 423
    .line 424
    move-result-object v0

    .line 425
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 426
    .line 427
    .line 428
    throw v1

    .line 429
    :cond_d
    new-instance v0, Ljava/lang/NullPointerException;

    .line 430
    .line 431
    const-string v1, "Null binaries"

    .line 432
    .line 433
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 434
    .line 435
    .line 436
    throw v0

    .line 437
    :cond_e
    new-instance v0, Ljava/lang/StringBuilder;

    .line 438
    .line 439
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 440
    .line 441
    .line 442
    if-nez v12, :cond_f

    .line 443
    .line 444
    invoke-virtual {v0, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 445
    .line 446
    .line 447
    :cond_f
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 448
    .line 449
    invoke-static {v14, v0}, LA3/f;->d(Ljava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 450
    .line 451
    .line 452
    move-result-object v0

    .line 453
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 454
    .line 455
    .line 456
    throw v1

    .line 457
    :cond_10
    new-instance v0, Ljava/lang/NullPointerException;

    .line 458
    .line 459
    invoke-direct {v0, v9}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 460
    .line 461
    .line 462
    throw v0

    .line 463
    :cond_11
    new-instance v0, Ljava/lang/NullPointerException;

    .line 464
    .line 465
    invoke-direct {v0, v7}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 466
    .line 467
    .line 468
    throw v0
.end method

.method public final f(Ljava/lang/String;Ljava/util/concurrent/Executor;)LVe/F;
    .locals 10

    .line 1
    iget-object v0, p0, Lvg/S;->b:LBg/e;

    .line 2
    .line 3
    invoke-virtual {v0}, LBg/e;->b()Ljava/util/ArrayList;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Ljava/util/ArrayList;

    .line 8
    .line 9
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-eqz v2, :cond_0

    .line 21
    .line 22
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    check-cast v2, Ljava/io/File;

    .line 27
    .line 28
    :try_start_0
    sget-object v3, LBg/e;->g:Lzg/a;

    .line 29
    .line 30
    invoke-static {v2}, LBg/e;->e(Ljava/io/File;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v4

    .line 34
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    .line 36
    .line 37
    invoke-static {v4}, Lzg/a;->i(Ljava/lang/String;)Lyg/b;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    invoke-virtual {v2}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v4

    .line 45
    new-instance v5, Lvg/b;

    .line 46
    .line 47
    invoke-direct {v5, v3, v4, v2}, Lvg/b;-><init>(Lyg/b;Ljava/lang/String;Ljava/io/File;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :catch_0
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    invoke-virtual {v2}, Ljava/io/File;->delete()Z

    .line 58
    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 62
    .line 63
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    :cond_1
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 71
    .line 72
    .line 73
    move-result v2

    .line 74
    if-eqz v2, :cond_9

    .line 75
    .line 76
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    check-cast v2, Lvg/C;

    .line 81
    .line 82
    if-eqz p1, :cond_2

    .line 83
    .line 84
    invoke-virtual {v2}, Lvg/C;->c()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v3

    .line 88
    invoke-virtual {p1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 89
    .line 90
    .line 91
    move-result v3

    .line 92
    if-eqz v3, :cond_1

    .line 93
    .line 94
    :cond_2
    iget-object v3, p0, Lvg/S;->c:LCg/b;

    .line 95
    .line 96
    invoke-virtual {v2}, Lvg/C;->a()Lyg/F;

    .line 97
    .line 98
    .line 99
    move-result-object v4

    .line 100
    invoke-virtual {v4}, Lyg/F;->f()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v4

    .line 104
    const/4 v5, 0x1

    .line 105
    if-eqz v4, :cond_3

    .line 106
    .line 107
    invoke-virtual {v2}, Lvg/C;->a()Lyg/F;

    .line 108
    .line 109
    .line 110
    move-result-object v4

    .line 111
    invoke-virtual {v4}, Lyg/F;->e()Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v4

    .line 115
    if-nez v4, :cond_4

    .line 116
    .line 117
    :cond_3
    iget-object v4, p0, Lvg/S;->f:Lvg/K;

    .line 118
    .line 119
    invoke-virtual {v4, v5}, Lvg/K;->b(Z)Lvg/J;

    .line 120
    .line 121
    .line 122
    move-result-object v4

    .line 123
    invoke-virtual {v2}, Lvg/C;->a()Lyg/F;

    .line 124
    .line 125
    .line 126
    move-result-object v6

    .line 127
    invoke-virtual {v6}, Lyg/F;->m()Lyg/b$a;

    .line 128
    .line 129
    .line 130
    move-result-object v6

    .line 131
    iget-object v7, v4, Lvg/J;->a:Ljava/lang/String;

    .line 132
    .line 133
    iput-object v7, v6, Lyg/b$a;->e:Ljava/lang/String;

    .line 134
    .line 135
    invoke-virtual {v6}, Lyg/b$a;->a()Lyg/b;

    .line 136
    .line 137
    .line 138
    move-result-object v6

    .line 139
    invoke-virtual {v6}, Lyg/b;->m()Lyg/b$a;

    .line 140
    .line 141
    .line 142
    move-result-object v6

    .line 143
    iget-object v4, v4, Lvg/J;->b:Ljava/lang/String;

    .line 144
    .line 145
    iput-object v4, v6, Lyg/b$a;->f:Ljava/lang/String;

    .line 146
    .line 147
    invoke-virtual {v6}, Lyg/b$a;->a()Lyg/b;

    .line 148
    .line 149
    .line 150
    move-result-object v4

    .line 151
    invoke-virtual {v2}, Lvg/C;->c()Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v6

    .line 155
    invoke-virtual {v2}, Lvg/C;->b()Ljava/io/File;

    .line 156
    .line 157
    .line 158
    move-result-object v2

    .line 159
    new-instance v7, Lvg/b;

    .line 160
    .line 161
    invoke-direct {v7, v4, v6, v2}, Lvg/b;-><init>(Lyg/b;Ljava/lang/String;Ljava/io/File;)V

    .line 162
    .line 163
    .line 164
    move-object v2, v7

    .line 165
    :cond_4
    const/4 v4, 0x0

    .line 166
    if-eqz p1, :cond_5

    .line 167
    .line 168
    move v6, v5

    .line 169
    goto :goto_2

    .line 170
    :cond_5
    move v6, v4

    .line 171
    :goto_2
    iget-object v3, v3, LCg/b;->a:LCg/e;

    .line 172
    .line 173
    iget-object v7, v3, LCg/e;->f:Ljava/util/concurrent/ArrayBlockingQueue;

    .line 174
    .line 175
    monitor-enter v7

    .line 176
    :try_start_1
    new-instance v8, LVe/l;

    .line 177
    .line 178
    invoke-direct {v8}, LVe/l;-><init>()V

    .line 179
    .line 180
    .line 181
    if-eqz v6, :cond_8

    .line 182
    .line 183
    iget-object v6, v3, LCg/e;->i:LRe/C3;

    .line 184
    .line 185
    iget-object v6, v6, LRe/C3;->a:Ljava/lang/Object;

    .line 186
    .line 187
    check-cast v6, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 188
    .line 189
    invoke-virtual {v6}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 190
    .line 191
    .line 192
    iget-object v6, v3, LCg/e;->f:Ljava/util/concurrent/ArrayBlockingQueue;

    .line 193
    .line 194
    invoke-virtual {v6}, Ljava/util/concurrent/ArrayBlockingQueue;->size()I

    .line 195
    .line 196
    .line 197
    move-result v6

    .line 198
    iget v9, v3, LCg/e;->e:I

    .line 199
    .line 200
    if-ge v6, v9, :cond_6

    .line 201
    .line 202
    goto :goto_3

    .line 203
    :cond_6
    move v5, v4

    .line 204
    :goto_3
    const/4 v4, 0x3

    .line 205
    if-eqz v5, :cond_7

    .line 206
    .line 207
    const-string v5, "FirebaseCrashlytics"

    .line 208
    .line 209
    invoke-static {v5, v4}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 210
    .line 211
    .line 212
    iget-object v5, v3, LCg/e;->f:Ljava/util/concurrent/ArrayBlockingQueue;

    .line 213
    .line 214
    invoke-virtual {v5}, Ljava/util/concurrent/ArrayBlockingQueue;->size()I

    .line 215
    .line 216
    .line 217
    const-string v5, "FirebaseCrashlytics"

    .line 218
    .line 219
    invoke-static {v5, v4}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 220
    .line 221
    .line 222
    iget-object v5, v3, LCg/e;->g:Ljava/util/concurrent/ThreadPoolExecutor;

    .line 223
    .line 224
    new-instance v6, LCg/e$a;

    .line 225
    .line 226
    invoke-direct {v6, v3, v2, v8}, LCg/e$a;-><init>(LCg/e;Lvg/C;LVe/l;)V

    .line 227
    .line 228
    .line 229
    invoke-virtual {v5, v6}, Ljava/util/concurrent/ThreadPoolExecutor;->execute(Ljava/lang/Runnable;)V

    .line 230
    .line 231
    .line 232
    const-string v3, "FirebaseCrashlytics"

    .line 233
    .line 234
    invoke-static {v3, v4}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 235
    .line 236
    .line 237
    invoke-virtual {v8, v2}, LVe/l;->d(Ljava/lang/Object;)V

    .line 238
    .line 239
    .line 240
    monitor-exit v7

    .line 241
    goto :goto_4

    .line 242
    :catchall_0
    move-exception p0

    .line 243
    goto :goto_5

    .line 244
    :cond_7
    invoke-virtual {v3}, LCg/e;->a()I

    .line 245
    .line 246
    .line 247
    const-string v5, "FirebaseCrashlytics"

    .line 248
    .line 249
    invoke-static {v5, v4}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 250
    .line 251
    .line 252
    iget-object v3, v3, LCg/e;->i:LRe/C3;

    .line 253
    .line 254
    iget-object v3, v3, LRe/C3;->b:Ljava/lang/Object;

    .line 255
    .line 256
    check-cast v3, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 257
    .line 258
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 259
    .line 260
    .line 261
    invoke-virtual {v8, v2}, LVe/l;->d(Ljava/lang/Object;)V

    .line 262
    .line 263
    .line 264
    monitor-exit v7

    .line 265
    goto :goto_4

    .line 266
    :cond_8
    invoke-virtual {v3, v2, v8}, LCg/e;->b(Lvg/C;LVe/l;)V

    .line 267
    .line 268
    .line 269
    monitor-exit v7
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 270
    :goto_4
    iget-object v2, v8, LVe/l;->a:LVe/F;

    .line 271
    .line 272
    new-instance v3, LC2/e;

    .line 273
    .line 274
    const/4 v4, 0x7

    .line 275
    invoke-direct {v3, p0, v4}, LC2/e;-><init>(Ljava/lang/Object;I)V

    .line 276
    .line 277
    .line 278
    invoke-virtual {v2, p2, v3}, LVe/F;->h(Ljava/util/concurrent/Executor;LVe/b;)LVe/k;

    .line 279
    .line 280
    .line 281
    move-result-object v2

    .line 282
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 283
    .line 284
    .line 285
    goto/16 :goto_1

    .line 286
    .line 287
    :goto_5
    :try_start_2
    monitor-exit v7
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 288
    throw p0

    .line 289
    :cond_9
    invoke-static {v0}, LVe/n;->f(Ljava/util/List;)LVe/F;

    .line 290
    .line 291
    .line 292
    move-result-object p0

    .line 293
    return-object p0
.end method
