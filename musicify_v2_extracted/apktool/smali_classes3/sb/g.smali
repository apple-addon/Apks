.class public final Lsb/g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lsb/c;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lsb/g$a;
    }
.end annotation


# static fields
.field public static final synthetic c:I


# instance fields
.field public final a:Ljk/y;

.field public final b:Ljk/y;


# direct methods
.method public constructor <init>()V
    .locals 6

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljk/y$a;

    .line 5
    .line 6
    invoke-direct {v0}, Ljk/y$a;-><init>()V

    .line 7
    .line 8
    .line 9
    new-instance v1, LI/k1;

    .line 10
    .line 11
    sget-object v2, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 12
    .line 13
    const/16 v3, 0x14

    .line 14
    .line 15
    invoke-direct {v1, v3, v2}, LI/k1;-><init>(ILjava/util/concurrent/TimeUnit;)V

    .line 16
    .line 17
    .line 18
    iput-object v1, v0, Ljk/y$a;->b:LI/k1;

    .line 19
    .line 20
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v1}, Llb/a;->m()Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-eqz v1, :cond_0

    .line 29
    .line 30
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {v1}, Llb/a;->n()Z

    .line 35
    .line 36
    .line 37
    :cond_0
    iget-object v1, v0, Ljk/y$a;->m:Ljava/net/Proxy;

    .line 38
    .line 39
    const/4 v3, 0x0

    .line 40
    invoke-static {v3, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    if-nez v1, :cond_1

    .line 45
    .line 46
    iput-object v3, v0, Ljk/y$a;->C:LV0/m0;

    .line 47
    .line 48
    :cond_1
    iput-object v3, v0, Ljk/y$a;->m:Ljava/net/Proxy;

    .line 49
    .line 50
    new-instance v1, Lsb/k;

    .line 51
    .line 52
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 53
    .line 54
    .line 55
    iput-object v1, v0, Ljk/y$a;->j:Ljk/m;

    .line 56
    .line 57
    iput-object v3, v0, Ljk/y$a;->k:Ljk/c;

    .line 58
    .line 59
    const-wide/16 v4, 0x3c

    .line 60
    .line 61
    invoke-virtual {v0, v4, v5, v2}, Ljk/y$a;->a(JLjava/util/concurrent/TimeUnit;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v0, v4, v5, v2}, Ljk/y$a;->b(JLjava/util/concurrent/TimeUnit;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v0, v4, v5, v2}, Ljk/y$a;->c(JLjava/util/concurrent/TimeUnit;)V

    .line 68
    .line 69
    .line 70
    sget-object v1, Ljk/k;->e:Ljk/k;

    .line 71
    .line 72
    filled-new-array {v1}, [Ljk/k;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    invoke-static {v1}, Lbi/o;->p([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    iget-object v2, v0, Ljk/y$a;->s:Ljava/util/List;

    .line 81
    .line 82
    invoke-virtual {v1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result v2

    .line 86
    if-nez v2, :cond_2

    .line 87
    .line 88
    iput-object v3, v0, Ljk/y$a;->C:LV0/m0;

    .line 89
    .line 90
    :cond_2
    invoke-static {v1}, Lkk/b;->x(Ljava/util/List;)Ljava/util/List;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    iput-object v1, v0, Ljk/y$a;->s:Ljava/util/List;

    .line 95
    .line 96
    new-instance v1, Lsb/l;

    .line 97
    .line 98
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 99
    .line 100
    .line 101
    iget-object v2, v0, Ljk/y$a;->c:Ljava/util/ArrayList;

    .line 102
    .line 103
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    new-instance v1, Lsb/a;

    .line 107
    .line 108
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 109
    .line 110
    .line 111
    iget-object v2, v0, Ljk/y$a;->d:Ljava/util/ArrayList;

    .line 112
    .line 113
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 114
    .line 115
    .line 116
    new-instance v1, Ljk/y;

    .line 117
    .line 118
    invoke-direct {v1, v0}, Ljk/y;-><init>(Ljk/y$a;)V

    .line 119
    .line 120
    .line 121
    iput-object v1, p0, Lsb/g;->a:Ljk/y;

    .line 122
    .line 123
    invoke-virtual {v1}, Ljk/y;->b()Ljk/y$a;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    new-instance v1, Ljk/c;

    .line 128
    .line 129
    new-instance v2, Ljava/io/File;

    .line 130
    .line 131
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 132
    .line 133
    .line 134
    move-result-object v3

    .line 135
    invoke-virtual {v3}, Llb/a;->a()LCk/b0;

    .line 136
    .line 137
    .line 138
    move-result-object v3

    .line 139
    iget-object v3, v3, LCk/b0;->a:Ljava/lang/Object;

    .line 140
    .line 141
    check-cast v3, Landroid/content/Context;

    .line 142
    .line 143
    invoke-virtual {v3}, Landroid/content/Context;->getCacheDir()Ljava/io/File;

    .line 144
    .line 145
    .line 146
    move-result-object v3

    .line 147
    const-string v4, "OkHttpCache"

    .line 148
    .line 149
    invoke-direct {v2, v3, v4}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    const-wide/32 v3, 0x3200000

    .line 153
    .line 154
    .line 155
    invoke-direct {v1, v2, v3, v4}, Ljk/c;-><init>(Ljava/io/File;J)V

    .line 156
    .line 157
    .line 158
    iput-object v1, v0, Ljk/y$a;->k:Ljk/c;

    .line 159
    .line 160
    new-instance v1, Ljk/y;

    .line 161
    .line 162
    invoke-direct {v1, v0}, Ljk/y;-><init>(Ljk/y$a;)V

    .line 163
    .line 164
    .line 165
    iput-object v1, p0, Lsb/g;->b:Ljk/y;

    .line 166
    .line 167
    return-void
.end method


# virtual methods
.method public final a(Lcom/apple/android/music/storeapi/modelprivate/Request;Lgi/c;)Ljava/lang/Object;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v4, p1

    .line 4
    .line 5
    move-object/from16 v1, p2

    .line 6
    .line 7
    const/4 v2, 0x2

    .line 8
    instance-of v3, v1, Lsb/h;

    .line 9
    .line 10
    if-eqz v3, :cond_0

    .line 11
    .line 12
    move-object v3, v1

    .line 13
    check-cast v3, Lsb/h;

    .line 14
    .line 15
    iget v5, v3, Lsb/h;->h:I

    .line 16
    .line 17
    const/high16 v6, -0x80000000

    .line 18
    .line 19
    and-int v7, v5, v6

    .line 20
    .line 21
    if-eqz v7, :cond_0

    .line 22
    .line 23
    sub-int/2addr v5, v6

    .line 24
    iput v5, v3, Lsb/h;->h:I

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    new-instance v3, Lsb/h;

    .line 28
    .line 29
    invoke-direct {v3, v0, v1}, Lsb/h;-><init>(Lsb/g;Lgi/c;)V

    .line 30
    .line 31
    .line 32
    :goto_0
    iget-object v1, v3, Lsb/h;->f:Ljava/lang/Object;

    .line 33
    .line 34
    sget-object v7, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 35
    .line 36
    iget v5, v3, Lsb/h;->h:I

    .line 37
    .line 38
    const/4 v6, 0x1

    .line 39
    if-eqz v5, :cond_2

    .line 40
    .line 41
    if-ne v5, v6, :cond_1

    .line 42
    .line 43
    iget-object v0, v3, Lsb/h;->e:Lkotlin/jvm/internal/F;

    .line 44
    .line 45
    iget-object v2, v3, Lsb/h;->d:Lkotlin/jvm/internal/F;

    .line 46
    .line 47
    iget-object v4, v3, Lsb/h;->c:Ljk/A;

    .line 48
    .line 49
    iget-object v5, v3, Lsb/h;->b:Lcom/apple/android/music/storeapi/modelprivate/Request;

    .line 50
    .line 51
    iget-object v3, v3, Lsb/h;->a:Lsb/g;

    .line 52
    .line 53
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    move-object v6, v2

    .line 57
    move-object v2, v1

    .line 58
    move-object v1, v0

    .line 59
    move-object v0, v3

    .line 60
    goto/16 :goto_c

    .line 61
    .line 62
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 63
    .line 64
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 65
    .line 66
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    throw v0

    .line 70
    :cond_2
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    new-instance v1, Ljk/t$a;

    .line 74
    .line 75
    invoke-direct {v1}, Ljk/t$a;-><init>()V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v4}, Lcom/apple/android/music/storeapi/modelprivate/Request;->getHeaders()Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 79
    .line 80
    .line 81
    move-result-object v5

    .line 82
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 83
    .line 84
    .line 85
    move-result-object v5

    .line 86
    :cond_3
    :goto_1
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 87
    .line 88
    .line 89
    move-result v8

    .line 90
    if-eqz v8, :cond_4

    .line 91
    .line 92
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v8

    .line 96
    check-cast v8, Lkotlin/Pair;

    .line 97
    .line 98
    invoke-virtual {v8}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v9

    .line 102
    invoke-virtual {v9}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v9

    .line 106
    invoke-virtual {v9}, Ljava/lang/String;->length()I

    .line 107
    .line 108
    .line 109
    move-result v10

    .line 110
    if-lez v10, :cond_3

    .line 111
    .line 112
    invoke-virtual {v8}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object v8

    .line 116
    check-cast v8, Ljava/lang/String;

    .line 117
    .line 118
    invoke-virtual {v1, v8, v9}, Ljk/t$a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    goto :goto_1

    .line 122
    :cond_4
    invoke-virtual {v4}, Lcom/apple/android/music/storeapi/modelprivate/Request;->getHeaders()Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 123
    .line 124
    .line 125
    move-result-object v5

    .line 126
    invoke-virtual {v5}, Lcom/apple/android/music/storeapi/modelprivate/Headers;->getHeaders$StoreApi_musicRelease()Ljava/util/List;

    .line 127
    .line 128
    .line 129
    move-result-object v5

    .line 130
    check-cast v5, Ljava/lang/Iterable;

    .line 131
    .line 132
    instance-of v8, v5, Ljava/util/Collection;

    .line 133
    .line 134
    const-string v9, "User-Agent"

    .line 135
    .line 136
    if-eqz v8, :cond_5

    .line 137
    .line 138
    move-object v8, v5

    .line 139
    check-cast v8, Ljava/util/Collection;

    .line 140
    .line 141
    invoke-interface {v8}, Ljava/util/Collection;->isEmpty()Z

    .line 142
    .line 143
    .line 144
    move-result v8

    .line 145
    if-eqz v8, :cond_5

    .line 146
    .line 147
    goto :goto_2

    .line 148
    :cond_5
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 149
    .line 150
    .line 151
    move-result-object v5

    .line 152
    :cond_6
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 153
    .line 154
    .line 155
    move-result v8

    .line 156
    if-eqz v8, :cond_7

    .line 157
    .line 158
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    move-result-object v8

    .line 162
    check-cast v8, Lkotlin/Pair;

    .line 163
    .line 164
    invoke-virtual {v8}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    move-result-object v8

    .line 168
    check-cast v8, Ljava/lang/String;

    .line 169
    .line 170
    invoke-static {v8, v9, v6}, LGj/w;->y(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 171
    .line 172
    .line 173
    move-result v8

    .line 174
    if-eqz v8, :cond_6

    .line 175
    .line 176
    goto :goto_3

    .line 177
    :cond_7
    :goto_2
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 178
    .line 179
    .line 180
    invoke-static {}, Llb/a;->j()Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    move-result-object v5

    .line 184
    invoke-virtual {v1, v9, v5}, Ljk/t$a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 185
    .line 186
    .line 187
    :goto_3
    invoke-virtual {v4}, Lcom/apple/android/music/storeapi/modelprivate/Request;->getParams()Ljava/util/Map;

    .line 188
    .line 189
    .line 190
    move-result-object v5

    .line 191
    new-instance v8, Ljava/util/ArrayList;

    .line 192
    .line 193
    invoke-interface {v5}, Ljava/util/Map;->size()I

    .line 194
    .line 195
    .line 196
    move-result v9

    .line 197
    invoke-direct {v8, v9}, Ljava/util/ArrayList;-><init>(I)V

    .line 198
    .line 199
    .line 200
    invoke-interface {v5}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 201
    .line 202
    .line 203
    move-result-object v5

    .line 204
    invoke-interface {v5}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 205
    .line 206
    .line 207
    move-result-object v5

    .line 208
    :goto_4
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 209
    .line 210
    .line 211
    move-result v9

    .line 212
    if-eqz v9, :cond_8

    .line 213
    .line 214
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 215
    .line 216
    .line 217
    move-result-object v9

    .line 218
    check-cast v9, Ljava/util/Map$Entry;

    .line 219
    .line 220
    invoke-interface {v9}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 221
    .line 222
    .line 223
    move-result-object v10

    .line 224
    invoke-interface {v9}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 225
    .line 226
    .line 227
    move-result-object v9

    .line 228
    new-instance v11, Ljava/lang/StringBuilder;

    .line 229
    .line 230
    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    .line 231
    .line 232
    .line 233
    invoke-virtual {v11, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 234
    .line 235
    .line 236
    const-string v10, "="

    .line 237
    .line 238
    invoke-virtual {v11, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 239
    .line 240
    .line 241
    invoke-virtual {v11, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 242
    .line 243
    .line 244
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 245
    .line 246
    .line 247
    move-result-object v9

    .line 248
    invoke-virtual {v8, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 249
    .line 250
    .line 251
    goto :goto_4

    .line 252
    :cond_8
    const/4 v11, 0x0

    .line 253
    const/4 v12, 0x0

    .line 254
    const-string v9, "&"

    .line 255
    .line 256
    const/4 v10, 0x0

    .line 257
    const/16 v13, 0x3e

    .line 258
    .line 259
    invoke-static/range {v8 .. v13}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 260
    .line 261
    .line 262
    move-result-object v5

    .line 263
    const-string v8, "<this>"

    .line 264
    .line 265
    invoke-static {v5, v8}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 266
    .line 267
    .line 268
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 269
    .line 270
    .line 271
    move-result v9

    .line 272
    const/4 v10, 0x0

    .line 273
    if-lez v9, :cond_9

    .line 274
    .line 275
    move-object v9, v5

    .line 276
    goto :goto_5

    .line 277
    :cond_9
    move-object v9, v10

    .line 278
    :goto_5
    if-eqz v9, :cond_a

    .line 279
    .line 280
    const-string v11, "?"

    .line 281
    .line 282
    invoke-virtual {v11, v9}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 283
    .line 284
    .line 285
    move-result-object v9

    .line 286
    if-eqz v9, :cond_a

    .line 287
    .line 288
    move-object v5, v9

    .line 289
    :cond_a
    new-instance v9, Ljk/A$a;

    .line 290
    .line 291
    invoke-direct {v9}, Ljk/A$a;-><init>()V

    .line 292
    .line 293
    .line 294
    invoke-virtual {v4}, Lcom/apple/android/music/storeapi/modelprivate/Request;->getUri()Landroid/net/Uri;

    .line 295
    .line 296
    .line 297
    move-result-object v11

    .line 298
    new-instance v12, Ljava/lang/StringBuilder;

    .line 299
    .line 300
    invoke-direct {v12}, Ljava/lang/StringBuilder;-><init>()V

    .line 301
    .line 302
    .line 303
    invoke-virtual {v12, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 304
    .line 305
    .line 306
    invoke-virtual {v12, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 307
    .line 308
    .line 309
    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 310
    .line 311
    .line 312
    move-result-object v5

    .line 313
    invoke-virtual {v9, v5}, Ljk/A$a;->h(Ljava/lang/String;)V

    .line 314
    .line 315
    .line 316
    invoke-virtual {v1}, Ljk/t$a;->e()Ljk/t;

    .line 317
    .line 318
    .line 319
    move-result-object v1

    .line 320
    invoke-virtual {v9, v1}, Ljk/A$a;->e(Ljk/t;)V

    .line 321
    .line 322
    .line 323
    const-class v1, Ljava/lang/Object;

    .line 324
    .line 325
    invoke-virtual {v9, v1, v4}, Ljk/A$a;->g(Ljava/lang/Class;Ljava/lang/Object;)V

    .line 326
    .line 327
    .line 328
    invoke-virtual {v4}, Lcom/apple/android/music/storeapi/modelprivate/Request;->getMethod()Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 329
    .line 330
    .line 331
    move-result-object v1

    .line 332
    invoke-static {v1, v8}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 333
    .line 334
    .line 335
    sget-object v5, Lsb/g$a;->a:[I

    .line 336
    .line 337
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 338
    .line 339
    .line 340
    move-result v1

    .line 341
    aget v1, v5, v1

    .line 342
    .line 343
    packed-switch v1, :pswitch_data_0

    .line 344
    .line 345
    .line 346
    new-instance v0, Lai/n;

    .line 347
    .line 348
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 349
    .line 350
    .line 351
    throw v0

    .line 352
    :pswitch_0
    const-string v1, "TRACE"

    .line 353
    .line 354
    goto :goto_6

    .line 355
    :pswitch_1
    const-string v1, "OPTIONS"

    .line 356
    .line 357
    goto :goto_6

    .line 358
    :pswitch_2
    const-string v1, "HEAD"

    .line 359
    .line 360
    goto :goto_6

    .line 361
    :pswitch_3
    const-string v1, "DELETE"

    .line 362
    .line 363
    goto :goto_6

    .line 364
    :pswitch_4
    const-string v1, "CONNECT"

    .line 365
    .line 366
    goto :goto_6

    .line 367
    :pswitch_5
    const-string v1, "GET"

    .line 368
    .line 369
    goto :goto_6

    .line 370
    :pswitch_6
    const-string v1, "PATCH"

    .line 371
    .line 372
    goto :goto_6

    .line 373
    :pswitch_7
    const-string v1, "PUT"

    .line 374
    .line 375
    goto :goto_6

    .line 376
    :pswitch_8
    const-string v1, "POST"

    .line 377
    .line 378
    :goto_6
    invoke-virtual {v4}, Lcom/apple/android/music/storeapi/modelprivate/Request;->getMethod()Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 379
    .line 380
    .line 381
    move-result-object v11

    .line 382
    invoke-static {v11, v8}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 383
    .line 384
    .line 385
    invoke-virtual {v11}, Ljava/lang/Enum;->ordinal()I

    .line 386
    .line 387
    .line 388
    move-result v8

    .line 389
    aget v5, v5, v8

    .line 390
    .line 391
    if-eq v5, v6, :cond_b

    .line 392
    .line 393
    if-eq v5, v2, :cond_b

    .line 394
    .line 395
    const/4 v8, 0x3

    .line 396
    if-eq v5, v8, :cond_b

    .line 397
    .line 398
    move-object v5, v10

    .line 399
    goto :goto_7

    .line 400
    :cond_b
    invoke-virtual {v4}, Lcom/apple/android/music/storeapi/modelprivate/Request;->getBody()[B

    .line 401
    .line 402
    .line 403
    move-result-object v5

    .line 404
    const-string v8, "content"

    .line 405
    .line 406
    invoke-static {v5, v8}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 407
    .line 408
    .line 409
    array-length v8, v5

    .line 410
    invoke-static {v8, v10, v5}, Ljk/C$a;->a(ILjk/w;[B)Ljk/B;

    .line 411
    .line 412
    .line 413
    move-result-object v5

    .line 414
    :goto_7
    invoke-virtual {v9, v1, v5}, Ljk/A$a;->f(Ljava/lang/String;Ljk/C;)V

    .line 415
    .line 416
    .line 417
    invoke-virtual {v9}, Ljk/A$a;->b()Ljk/A;

    .line 418
    .line 419
    .line 420
    move-result-object v8

    .line 421
    new-instance v1, Lkotlin/jvm/internal/F;

    .line 422
    .line 423
    invoke-direct {v1}, Lkotlin/jvm/internal/F;-><init>()V

    .line 424
    .line 425
    .line 426
    const/4 v5, 0x0

    .line 427
    new-array v9, v5, [B

    .line 428
    .line 429
    iput-object v9, v1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 430
    .line 431
    new-instance v9, Lkotlin/jvm/internal/F;

    .line 432
    .line 433
    invoke-direct {v9}, Lkotlin/jvm/internal/F;-><init>()V

    .line 434
    .line 435
    .line 436
    new-instance v11, Ljava/io/ByteArrayInputStream;

    .line 437
    .line 438
    new-array v12, v5, [B

    .line 439
    .line 440
    invoke-direct {v11, v12}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    .line 441
    .line 442
    .line 443
    iput-object v11, v9, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 444
    .line 445
    invoke-virtual {v4}, Lcom/apple/android/music/storeapi/modelprivate/Request;->getTagger()Ljava/util/Map;

    .line 446
    .line 447
    .line 448
    move-result-object v11

    .line 449
    const-string v12, "okhttp3_listener"

    .line 450
    .line 451
    invoke-interface {v11, v12}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 452
    .line 453
    .line 454
    move-result-object v11

    .line 455
    instance-of v12, v11, Ljk/p;

    .line 456
    .line 457
    if-eqz v12, :cond_c

    .line 458
    .line 459
    check-cast v11, Ljk/p;

    .line 460
    .line 461
    goto :goto_8

    .line 462
    :cond_c
    move-object v11, v10

    .line 463
    :goto_8
    if-nez v11, :cond_e

    .line 464
    .line 465
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 466
    .line 467
    .line 468
    move-result-object v11

    .line 469
    iget-object v11, v11, Llb/a;->c:Lcom/apple/android/music/metrics/f;

    .line 470
    .line 471
    if-eqz v11, :cond_d

    .line 472
    .line 473
    new-instance v11, Lsb/b;

    .line 474
    .line 475
    invoke-direct {v11}, Lsb/b;-><init>()V

    .line 476
    .line 477
    .line 478
    goto :goto_9

    .line 479
    :cond_d
    move-object v11, v10

    .line 480
    :cond_e
    :goto_9
    new-instance v12, Lkotlin/jvm/internal/F;

    .line 481
    .line 482
    invoke-direct {v12}, Lkotlin/jvm/internal/F;-><init>()V

    .line 483
    .line 484
    .line 485
    iget-object v13, v0, Lsb/g;->a:Ljk/y;

    .line 486
    .line 487
    iput-object v13, v12, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 488
    .line 489
    invoke-virtual {v4}, Lcom/apple/android/music/storeapi/modelprivate/Request;->getShouldCache()Z

    .line 490
    .line 491
    .line 492
    move-result v13

    .line 493
    if-eqz v13, :cond_f

    .line 494
    .line 495
    iget-object v13, v0, Lsb/g;->b:Ljk/y;

    .line 496
    .line 497
    iput-object v13, v12, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 498
    .line 499
    :cond_f
    invoke-virtual {v4}, Lcom/apple/android/music/storeapi/modelprivate/Request;->getEnforceIdmsOidPinning()Z

    .line 500
    .line 501
    .line 502
    move-result v13

    .line 503
    if-eqz v13, :cond_11

    .line 504
    .line 505
    iget-object v13, v12, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 506
    .line 507
    check-cast v13, Ljk/y;

    .line 508
    .line 509
    invoke-virtual {v13}, Ljk/y;->b()Ljk/y$a;

    .line 510
    .line 511
    .line 512
    move-result-object v13

    .line 513
    invoke-static {}, Ljavax/net/ssl/HttpsURLConnection;->getDefaultHostnameVerifier()Ljavax/net/ssl/HostnameVerifier;

    .line 514
    .line 515
    .line 516
    move-result-object v14

    .line 517
    new-instance v15, Lsb/j;

    .line 518
    .line 519
    invoke-direct {v15, v14}, Lsb/j;-><init>(Ljavax/net/ssl/HostnameVerifier;)V

    .line 520
    .line 521
    .line 522
    iget-object v14, v13, Ljk/y$a;->u:Ljavax/net/ssl/HostnameVerifier;

    .line 523
    .line 524
    invoke-virtual {v15, v14}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 525
    .line 526
    .line 527
    move-result v14

    .line 528
    if-nez v14, :cond_10

    .line 529
    .line 530
    iput-object v10, v13, Ljk/y$a;->C:LV0/m0;

    .line 531
    .line 532
    :cond_10
    iput-object v15, v13, Ljk/y$a;->u:Ljavax/net/ssl/HostnameVerifier;

    .line 533
    .line 534
    new-instance v10, Ljk/y;

    .line 535
    .line 536
    invoke-direct {v10, v13}, Ljk/y;-><init>(Ljk/y$a;)V

    .line 537
    .line 538
    .line 539
    iput-object v10, v12, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 540
    .line 541
    :cond_11
    if-eqz v11, :cond_12

    .line 542
    .line 543
    iget-object v10, v12, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 544
    .line 545
    check-cast v10, Ljk/y;

    .line 546
    .line 547
    invoke-virtual {v10}, Ljk/y;->b()Ljk/y$a;

    .line 548
    .line 549
    .line 550
    move-result-object v10

    .line 551
    sget-object v12, Lkk/b;->a:[B

    .line 552
    .line 553
    new-instance v12, LJ4/R2;

    .line 554
    .line 555
    invoke-direct {v12, v11}, LJ4/R2;-><init>(Ljava/lang/Object;)V

    .line 556
    .line 557
    .line 558
    iput-object v12, v10, Ljk/y$a;->e:LJ4/R2;

    .line 559
    .line 560
    new-instance v11, Ljk/y;

    .line 561
    .line 562
    invoke-direct {v11, v10}, Ljk/y;-><init>(Ljk/y$a;)V

    .line 563
    .line 564
    .line 565
    goto :goto_a

    .line 566
    :cond_12
    iget-object v10, v12, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 567
    .line 568
    move-object v11, v10

    .line 569
    check-cast v11, Ljk/y;

    .line 570
    .line 571
    :goto_a
    iput-object v0, v3, Lsb/h;->a:Lsb/g;

    .line 572
    .line 573
    iput-object v4, v3, Lsb/h;->b:Lcom/apple/android/music/storeapi/modelprivate/Request;

    .line 574
    .line 575
    iput-object v8, v3, Lsb/h;->c:Ljk/A;

    .line 576
    .line 577
    iput-object v1, v3, Lsb/h;->d:Lkotlin/jvm/internal/F;

    .line 578
    .line 579
    iput-object v9, v3, Lsb/h;->e:Lkotlin/jvm/internal/F;

    .line 580
    .line 581
    iput v6, v3, Lsb/h;->h:I

    .line 582
    .line 583
    new-instance v10, LNj/l;

    .line 584
    .line 585
    invoke-static {v3}, Lcom/apple/android/music/library3/W;->c(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 586
    .line 587
    .line 588
    move-result-object v3

    .line 589
    invoke-direct {v10, v6, v3}, LNj/l;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 590
    .line 591
    .line 592
    invoke-virtual {v10}, LNj/l;->s()V

    .line 593
    .line 594
    .line 595
    invoke-virtual {v4}, Lcom/apple/android/music/storeapi/modelprivate/Request;->getFollowRedirects()Z

    .line 596
    .line 597
    .line 598
    move-result v3

    .line 599
    if-eqz v3, :cond_13

    .line 600
    .line 601
    goto :goto_b

    .line 602
    :cond_13
    invoke-virtual {v11}, Ljk/y;->b()Ljk/y$a;

    .line 603
    .line 604
    .line 605
    move-result-object v3

    .line 606
    iput-boolean v5, v3, Ljk/y$a;->h:Z

    .line 607
    .line 608
    new-instance v11, Ljk/y;

    .line 609
    .line 610
    invoke-direct {v11, v3}, Ljk/y;-><init>(Ljk/y$a;)V

    .line 611
    .line 612
    .line 613
    :goto_b
    invoke-virtual {v11, v8}, Ljk/y;->a(Ljk/A;)Lnk/e;

    .line 614
    .line 615
    .line 616
    move-result-object v11

    .line 617
    new-instance v3, Ljava/lang/Throwable;

    .line 618
    .line 619
    const-string v5, "sendRequest called here"

    .line 620
    .line 621
    invoke-direct {v3, v5}, Ljava/lang/Throwable;-><init>(Ljava/lang/String;)V

    .line 622
    .line 623
    .line 624
    new-instance v5, LVi/E;

    .line 625
    .line 626
    invoke-direct {v5, v11, v2}, LVi/E;-><init>(Ljava/lang/Object;I)V

    .line 627
    .line 628
    .line 629
    invoke-virtual {v10, v5}, LNj/l;->u(Loi/l;)V

    .line 630
    .line 631
    .line 632
    move-object v6, v1

    .line 633
    new-instance v1, Lsb/i;

    .line 634
    .line 635
    move-object v5, v9

    .line 636
    move-object v2, v10

    .line 637
    invoke-direct/range {v1 .. v6}, Lsb/i;-><init>(LNj/l;Ljava/lang/Throwable;Lcom/apple/android/music/storeapi/modelprivate/Request;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;)V

    .line 638
    .line 639
    .line 640
    invoke-virtual {v11, v1}, Lnk/e;->z0(Ljk/f;)V

    .line 641
    .line 642
    .line 643
    invoke-virtual {v2}, LNj/l;->r()Ljava/lang/Object;

    .line 644
    .line 645
    .line 646
    move-result-object v1

    .line 647
    sget-object v2, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 648
    .line 649
    if-ne v1, v7, :cond_14

    .line 650
    .line 651
    return-object v7

    .line 652
    :cond_14
    move-object v2, v1

    .line 653
    move-object v1, v5

    .line 654
    move-object v4, v8

    .line 655
    move-object/from16 v5, p1

    .line 656
    .line 657
    :goto_c
    check-cast v2, Ljk/D;

    .line 658
    .line 659
    new-instance v3, Lcom/apple/android/music/storeapi/modelprivate/Response;

    .line 660
    .line 661
    invoke-direct {v3}, Lcom/apple/android/music/storeapi/modelprivate/Response;-><init>()V

    .line 662
    .line 663
    .line 664
    iget-object v6, v6, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 665
    .line 666
    check-cast v6, [B

    .line 667
    .line 668
    invoke-virtual {v3, v6}, Lcom/apple/android/music/storeapi/modelprivate/Response;->setBody([B)V

    .line 669
    .line 670
    .line 671
    iget-object v1, v1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 672
    .line 673
    check-cast v1, Ljava/io/InputStream;

    .line 674
    .line 675
    invoke-virtual {v3, v1}, Lcom/apple/android/music/storeapi/modelprivate/Response;->setBodyStream(Ljava/io/InputStream;)V

    .line 676
    .line 677
    .line 678
    iget v1, v2, Ljk/D;->d:I

    .line 679
    .line 680
    invoke-virtual {v3, v1}, Lcom/apple/android/music/storeapi/modelprivate/Response;->setStatusCode(I)V

    .line 681
    .line 682
    .line 683
    iget-object v1, v2, Ljk/D;->f:Ljk/t;

    .line 684
    .line 685
    invoke-virtual {v1}, Ljk/t;->g()Ljava/util/TreeMap;

    .line 686
    .line 687
    .line 688
    move-result-object v6

    .line 689
    new-instance v7, Ljava/util/TreeMap;

    .line 690
    .line 691
    invoke-direct {v7, v6}, Ljava/util/TreeMap;-><init>(Ljava/util/Map;)V

    .line 692
    .line 693
    .line 694
    invoke-virtual {v3}, Lcom/apple/android/music/storeapi/modelprivate/Response;->getHeaders()Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 695
    .line 696
    .line 697
    move-result-object v6

    .line 698
    invoke-virtual {v6, v7}, Lcom/apple/android/music/storeapi/modelprivate/Headers;->putAll(Ljava/util/Map;)V

    .line 699
    .line 700
    .line 701
    invoke-virtual {v3}, Lcom/apple/android/music/storeapi/modelprivate/Response;->getStatusCode()I

    .line 702
    .line 703
    .line 704
    move-result v6

    .line 705
    const/16 v7, 0x12e

    .line 706
    .line 707
    iget-object v2, v2, Ljk/D;->h:Ljk/D;

    .line 708
    .line 709
    if-eq v6, v7, :cond_15

    .line 710
    .line 711
    if-eqz v2, :cond_15

    .line 712
    .line 713
    iget-object v6, v2, Ljk/D;->a:Ljk/A;

    .line 714
    .line 715
    if-eqz v6, :cond_15

    .line 716
    .line 717
    iget-object v6, v6, Ljk/A;->c:Ljk/t;

    .line 718
    .line 719
    invoke-virtual {v6}, Ljk/t;->g()Ljava/util/TreeMap;

    .line 720
    .line 721
    .line 722
    move-result-object v6

    .line 723
    invoke-virtual {v5}, Lcom/apple/android/music/storeapi/modelprivate/Request;->getHeaders()Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 724
    .line 725
    .line 726
    move-result-object v7

    .line 727
    invoke-virtual {v7}, Lcom/apple/android/music/storeapi/modelprivate/Headers;->clear()V

    .line 728
    .line 729
    .line 730
    invoke-virtual {v5}, Lcom/apple/android/music/storeapi/modelprivate/Request;->getHeaders()Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 731
    .line 732
    .line 733
    move-result-object v5

    .line 734
    invoke-virtual {v5, v6}, Lcom/apple/android/music/storeapi/modelprivate/Headers;->putAll(Ljava/util/Map;)V

    .line 735
    .line 736
    .line 737
    :cond_15
    invoke-static {v4}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 738
    .line 739
    .line 740
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 741
    .line 742
    .line 743
    iget-object v0, v4, Ljk/A;->a:Ljk/u;

    .line 744
    .line 745
    invoke-virtual {v0}, Ljk/u;->i()Ljava/net/URI;

    .line 746
    .line 747
    .line 748
    move-result-object v4

    .line 749
    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 750
    .line 751
    .line 752
    if-eqz v2, :cond_16

    .line 753
    .line 754
    iget-object v2, v2, Ljk/D;->a:Ljk/A;

    .line 755
    .line 756
    if-eqz v2, :cond_16

    .line 757
    .line 758
    iget-object v2, v2, Ljk/A;->c:Ljk/t;

    .line 759
    .line 760
    invoke-virtual {v2}, Ljk/t;->g()Ljava/util/TreeMap;

    .line 761
    .line 762
    .line 763
    move-result-object v2

    .line 764
    new-instance v4, Ljava/util/TreeMap;

    .line 765
    .line 766
    invoke-direct {v4, v2}, Ljava/util/TreeMap;-><init>(Ljava/util/Map;)V

    .line 767
    .line 768
    .line 769
    invoke-virtual {v4}, Ljava/util/TreeMap;->entrySet()Ljava/util/Set;

    .line 770
    .line 771
    .line 772
    move-result-object v2

    .line 773
    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 774
    .line 775
    .line 776
    move-result-object v2

    .line 777
    :goto_d
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 778
    .line 779
    .line 780
    move-result v4

    .line 781
    if-eqz v4, :cond_16

    .line 782
    .line 783
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 784
    .line 785
    .line 786
    move-result-object v4

    .line 787
    check-cast v4, Ljava/util/Map$Entry;

    .line 788
    .line 789
    invoke-interface {v4}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 790
    .line 791
    .line 792
    move-result-object v5

    .line 793
    invoke-interface {v4}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 794
    .line 795
    .line 796
    move-result-object v4

    .line 797
    invoke-static {v5}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 798
    .line 799
    .line 800
    invoke-static {v4}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 801
    .line 802
    .line 803
    goto :goto_d

    .line 804
    :cond_16
    invoke-virtual {v0}, Ljk/u;->i()Ljava/net/URI;

    .line 805
    .line 806
    .line 807
    move-result-object v0

    .line 808
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 809
    .line 810
    .line 811
    invoke-virtual {v1}, Ljk/t;->g()Ljava/util/TreeMap;

    .line 812
    .line 813
    .line 814
    move-result-object v0

    .line 815
    new-instance v1, Ljava/util/TreeMap;

    .line 816
    .line 817
    invoke-direct {v1, v0}, Ljava/util/TreeMap;-><init>(Ljava/util/Map;)V

    .line 818
    .line 819
    .line 820
    invoke-virtual {v1}, Ljava/util/TreeMap;->entrySet()Ljava/util/Set;

    .line 821
    .line 822
    .line 823
    move-result-object v0

    .line 824
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 825
    .line 826
    .line 827
    move-result-object v0

    .line 828
    :goto_e
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 829
    .line 830
    .line 831
    move-result v1

    .line 832
    if-eqz v1, :cond_17

    .line 833
    .line 834
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 835
    .line 836
    .line 837
    move-result-object v1

    .line 838
    check-cast v1, Ljava/util/Map$Entry;

    .line 839
    .line 840
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 841
    .line 842
    .line 843
    move-result-object v2

    .line 844
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 845
    .line 846
    .line 847
    move-result-object v1

    .line 848
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 849
    .line 850
    .line 851
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 852
    .line 853
    .line 854
    goto :goto_e

    .line 855
    :cond_17
    return-object v3

    .line 856
    nop

    .line 857
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
