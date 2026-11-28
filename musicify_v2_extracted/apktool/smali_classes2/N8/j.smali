.class public LN8/j;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static volatile h:LHd/b;

.field public static i:LN8/j;

.field public static final j:Ljava/util/concurrent/ConcurrentLinkedQueue;

.field public static k:Ljava/lang/String;

.field public static l:Ljava/lang/String;

.field public static m:Ljava/lang/String;

.field public static n:Z

.field public static o:Z

.field public static volatile p:LF/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/a<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final a:Ljava/util/concurrent/ScheduledExecutorService;

.field public final b:LN8/n;

.field public c:LN8/m;

.field public final d:LN8/j$e;

.field public final e:LN8/j$f;

.field public final f:LN8/j$a;

.field public final g:LN8/j$b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ljava/util/concurrent/ConcurrentLinkedQueue;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentLinkedQueue;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LN8/j;->j:Ljava/util/concurrent/ConcurrentLinkedQueue;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    sput-boolean v0, LN8/j;->o:Z

    .line 10
    .line 11
    return-void
.end method

.method public constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Ljava/util/concurrent/Executors;->newSingleThreadScheduledExecutor()Ljava/util/concurrent/ScheduledExecutorService;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, LN8/j;->a:Ljava/util/concurrent/ScheduledExecutorService;

    .line 9
    .line 10
    new-instance v0, LN8/j$e;

    .line 11
    .line 12
    invoke-direct {v0, p0}, LN8/j$e;-><init>(LN8/j;)V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, LN8/j;->d:LN8/j$e;

    .line 16
    .line 17
    new-instance v0, LN8/j$f;

    .line 18
    .line 19
    invoke-direct {v0, p0}, LN8/j$f;-><init>(LN8/j;)V

    .line 20
    .line 21
    .line 22
    iput-object v0, p0, LN8/j;->e:LN8/j$f;

    .line 23
    .line 24
    new-instance v0, LN8/j$a;

    .line 25
    .line 26
    invoke-direct {v0, p0}, LN8/j$a;-><init>(LN8/j;)V

    .line 27
    .line 28
    .line 29
    iput-object v0, p0, LN8/j;->f:LN8/j$a;

    .line 30
    .line 31
    new-instance v0, LN8/j$b;

    .line 32
    .line 33
    invoke-direct {v0, p0}, LN8/j$b;-><init>(LN8/j;)V

    .line 34
    .line 35
    .line 36
    iput-object v0, p0, LN8/j;->g:LN8/j$b;

    .line 37
    .line 38
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-virtual {v0}, Llb/a;->a()LCk/b0;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    iget-object v0, v0, LCk/b0;->a:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast v0, Landroid/content/Context;

    .line 49
    .line 50
    :try_start_0
    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    sput-object v2, LN8/j;->k:Ljava/lang/String;

    .line 59
    .line 60
    const/4 v3, 0x0

    .line 61
    invoke-virtual {v1, v2, v3}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    iget-object v2, v1, Landroid/content/pm/PackageInfo;->versionName:Ljava/lang/String;

    .line 66
    .line 67
    sput-object v2, LN8/j;->l:Ljava/lang/String;

    .line 68
    .line 69
    invoke-virtual {v1}, Landroid/content/pm/PackageInfo;->getLongVersionCode()J

    .line 70
    .line 71
    .line 72
    move-result-wide v1

    .line 73
    invoke-static {v1, v2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    sput-object v1, LN8/j;->m:Ljava/lang/String;
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 78
    .line 79
    :catch_0
    new-instance v1, LN8/n;

    .line 80
    .line 81
    const-string v2, "events.db"

    .line 82
    .line 83
    const/4 v3, 0x0

    .line 84
    const/4 v4, 0x1

    .line 85
    invoke-direct {v1, v0, v2, v3, v4}, Landroid/database/sqlite/SQLiteOpenHelper;-><init>(Landroid/content/Context;Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase$CursorFactory;I)V

    .line 86
    .line 87
    .line 88
    iput-object v1, p0, LN8/j;->b:LN8/n;

    .line 89
    .line 90
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 91
    .line 92
    .line 93
    invoke-static {}, Llb/b;->c()LPb/a;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    new-instance v2, LN8/g;

    .line 98
    .line 99
    invoke-direct {v2, p0, v0}, LN8/g;-><init>(LN8/j;Landroid/content/Context;)V

    .line 100
    .line 101
    .line 102
    iput-object v2, v1, LPb/a;->b:Lw2/a;

    .line 103
    .line 104
    new-instance p0, LN8/h;

    .line 105
    .line 106
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 107
    .line 108
    .line 109
    iput-object p0, v1, LPb/a;->c:Lw2/a;

    .line 110
    .line 111
    invoke-virtual {v1}, LPb/a;->b()V

    .line 112
    .line 113
    .line 114
    return-void
.end method

.method public static a(LN8/j;)V
    .locals 13

    .line 1
    iget-object v0, p0, LN8/j;->c:LN8/m;

    .line 2
    .line 3
    if-eqz v0, :cond_17

    .line 4
    .line 5
    sget-boolean v0, LN8/m;->h:Z

    .line 6
    .line 7
    if-nez v0, :cond_17

    .line 8
    .line 9
    sget-boolean v0, LN8/m;->g:Z

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    goto/16 :goto_8

    .line 14
    .line 15
    :cond_0
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Llb/a;->a()LCk/b0;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iget-object v0, v0, LCk/b0;->a:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast v0, Landroid/content/Context;

    .line 26
    .line 27
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    invoke-static {}, Lmb/a;->f()Lmb/a;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    check-cast v1, Lmb/b;

    .line 35
    .line 36
    invoke-virtual {v1, v0}, Lmb/b;->g(Landroid/content/Context;)Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-nez v0, :cond_1

    .line 41
    .line 42
    goto/16 :goto_8

    .line 43
    .line 44
    :cond_1
    iget-object v0, p0, LN8/j;->b:LN8/n;

    .line 45
    .line 46
    invoke-virtual {v0}, LN8/n;->b()Ljava/util/LinkedHashMap;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    if-eqz v1, :cond_2

    .line 55
    .line 56
    goto/16 :goto_8

    .line 57
    .line 58
    :cond_2
    new-instance v1, Ljava/util/LinkedHashMap;

    .line 59
    .line 60
    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->keySet()Ljava/util/Set;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 72
    .line 73
    .line 74
    move-result v3

    .line 75
    if-eqz v3, :cond_6

    .line 76
    .line 77
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v3

    .line 81
    check-cast v3, Ljava/lang/Integer;

    .line 82
    .line 83
    invoke-virtual {v0, v3}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v4

    .line 87
    check-cast v4, Ljava/util/Map;

    .line 88
    .line 89
    const-string v5, "topic"

    .line 90
    .line 91
    invoke-interface {v4, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v5

    .line 95
    const-string v6, "xp_ase_music"

    .line 96
    .line 97
    invoke-virtual {v6, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 98
    .line 99
    .line 100
    move-result v6

    .line 101
    if-eqz v6, :cond_3

    .line 102
    .line 103
    goto :goto_0

    .line 104
    :cond_3
    if-nez v5, :cond_4

    .line 105
    .line 106
    iget-object v6, p0, LN8/j;->c:LN8/m;

    .line 107
    .line 108
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 109
    .line 110
    .line 111
    const-string v6, "xp_its_music_main"

    .line 112
    .line 113
    goto :goto_1

    .line 114
    :cond_4
    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v6

    .line 118
    :goto_1
    invoke-static {v5}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    invoke-virtual {v1, v6}, Ljava/util/AbstractMap;->containsKey(Ljava/lang/Object;)Z

    .line 122
    .line 123
    .line 124
    move-result v5

    .line 125
    if-nez v5, :cond_5

    .line 126
    .line 127
    new-instance v5, Ljava/util/LinkedHashMap;

    .line 128
    .line 129
    invoke-direct {v5}, Ljava/util/LinkedHashMap;-><init>()V

    .line 130
    .line 131
    .line 132
    invoke-virtual {v1, v6, v5}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    :cond_5
    invoke-virtual {v1, v6}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object v5

    .line 139
    check-cast v5, Ljava/util/Map;

    .line 140
    .line 141
    invoke-interface {v5, v3, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    goto :goto_0

    .line 145
    :cond_6
    iget-object v0, p0, LN8/j;->c:LN8/m;

    .line 146
    .line 147
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 148
    .line 149
    .line 150
    invoke-virtual {v1}, Ljava/util/AbstractMap;->isEmpty()Z

    .line 151
    .line 152
    .line 153
    invoke-virtual {v1}, Ljava/util/AbstractMap;->isEmpty()Z

    .line 154
    .line 155
    .line 156
    move-result v0

    .line 157
    if-nez v0, :cond_17

    .line 158
    .line 159
    invoke-virtual {v1}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    .line 160
    .line 161
    .line 162
    move-result-object v0

    .line 163
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 168
    .line 169
    .line 170
    move-result v1

    .line 171
    if-eqz v1, :cond_17

    .line 172
    .line 173
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 174
    .line 175
    .line 176
    move-result-object v1

    .line 177
    check-cast v1, Ljava/util/Map$Entry;

    .line 178
    .line 179
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    move-result-object v2

    .line 183
    check-cast v2, Ljava/lang/String;

    .line 184
    .line 185
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 186
    .line 187
    .line 188
    move-result-object v1

    .line 189
    check-cast v1, Ljava/util/Map;

    .line 190
    .line 191
    new-instance v3, Ljava/util/ArrayList;

    .line 192
    .line 193
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 194
    .line 195
    .line 196
    invoke-interface {v1}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 197
    .line 198
    .line 199
    move-result-object v4

    .line 200
    invoke-interface {v4}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 201
    .line 202
    .line 203
    move-result-object v4

    .line 204
    const/4 v5, 0x0

    .line 205
    :goto_3
    move-object v6, v5

    .line 206
    :cond_7
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 207
    .line 208
    .line 209
    move-result v7

    .line 210
    if-eqz v7, :cond_9

    .line 211
    .line 212
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 213
    .line 214
    .line 215
    move-result-object v7

    .line 216
    check-cast v7, Ljava/lang/Integer;

    .line 217
    .line 218
    if-nez v6, :cond_8

    .line 219
    .line 220
    new-instance v6, Ljava/util/HashMap;

    .line 221
    .line 222
    invoke-direct {v6}, Ljava/util/HashMap;-><init>()V

    .line 223
    .line 224
    .line 225
    :cond_8
    invoke-interface {v1, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 226
    .line 227
    .line 228
    move-result-object v8

    .line 229
    check-cast v8, Ljava/util/Map;

    .line 230
    .line 231
    invoke-virtual {v6, v7, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 232
    .line 233
    .line 234
    invoke-virtual {v6}, Ljava/util/HashMap;->size()I

    .line 235
    .line 236
    .line 237
    move-result v7

    .line 238
    const/16 v8, 0x19

    .line 239
    .line 240
    if-lt v7, v8, :cond_7

    .line 241
    .line 242
    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 243
    .line 244
    .line 245
    goto :goto_3

    .line 246
    :cond_9
    if-eqz v6, :cond_a

    .line 247
    .line 248
    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 249
    .line 250
    .line 251
    :cond_a
    invoke-interface {v1}, Ljava/util/Map;->size()I

    .line 252
    .line 253
    .line 254
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 255
    .line 256
    .line 257
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 258
    .line 259
    .line 260
    move-result-object v1

    .line 261
    :cond_b
    :goto_4
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 262
    .line 263
    .line 264
    move-result v3

    .line 265
    const/4 v4, 0x0

    .line 266
    if-eqz v3, :cond_16

    .line 267
    .line 268
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 269
    .line 270
    .line 271
    move-result-object v3

    .line 272
    check-cast v3, Ljava/util/Map;

    .line 273
    .line 274
    invoke-interface {v3}, Ljava/util/Map;->size()I

    .line 275
    .line 276
    .line 277
    sget-object v5, LN8/j;->h:LHd/b;

    .line 278
    .line 279
    if-nez v5, :cond_c

    .line 280
    .line 281
    goto :goto_6

    .line 282
    :cond_c
    :try_start_0
    sget-object v5, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 283
    .line 284
    sget-object v5, Lcom/apple/mediaservices/amsfacade/MetricsClientId;->INSTANCE:Lcom/apple/mediaservices/amsfacade/MetricsClientId;

    .line 285
    .line 286
    invoke-virtual {v5}, Lcom/apple/mediaservices/amsfacade/MetricsClientId;->getCachedId()Ljava/lang/String;

    .line 287
    .line 288
    .line 289
    move-result-object v5
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 290
    invoke-static {v5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 291
    .line 292
    .line 293
    move-result v6

    .line 294
    if-eqz v6, :cond_d

    .line 295
    .line 296
    goto :goto_6

    .line 297
    :cond_d
    invoke-interface {v3}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 298
    .line 299
    .line 300
    move-result-object v6

    .line 301
    invoke-interface {v6}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 302
    .line 303
    .line 304
    move-result-object v6

    .line 305
    :cond_e
    :goto_5
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 306
    .line 307
    .line 308
    move-result v7

    .line 309
    if-eqz v7, :cond_f

    .line 310
    .line 311
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 312
    .line 313
    .line 314
    move-result-object v7

    .line 315
    check-cast v7, Ljava/util/Map;

    .line 316
    .line 317
    const-string v8, "clientId"

    .line 318
    .line 319
    invoke-interface {v7, v8}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 320
    .line 321
    .line 322
    move-result v9

    .line 323
    if-eqz v9, :cond_e

    .line 324
    .line 325
    invoke-interface {v7, v8, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 326
    .line 327
    .line 328
    goto :goto_5

    .line 329
    :catch_0
    :cond_f
    :goto_6
    new-instance v5, Ljava/util/HashMap;

    .line 330
    .line 331
    invoke-direct {v5}, Ljava/util/HashMap;-><init>()V

    .line 332
    .line 333
    .line 334
    invoke-static {}, Lcom/apple/android/music/figarometrics/events/Event;->getTimeStamp()J

    .line 335
    .line 336
    .line 337
    move-result-wide v6

    .line 338
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 339
    .line 340
    .line 341
    move-result-object v6

    .line 342
    const-string v7, "postTime"

    .line 343
    .line 344
    invoke-virtual {v5, v7, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 345
    .line 346
    .line 347
    const-string v6, "deliveryVersion"

    .line 348
    .line 349
    const-string v7, "1.0"

    .line 350
    .line 351
    invoke-virtual {v5, v6, v7}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 352
    .line 353
    .line 354
    new-instance v6, Ljava/util/HashMap;

    .line 355
    .line 356
    invoke-direct {v6}, Ljava/util/HashMap;-><init>()V

    .line 357
    .line 358
    .line 359
    invoke-virtual {v6, v5}, Ljava/util/HashMap;->putAll(Ljava/util/Map;)V

    .line 360
    .line 361
    .line 362
    invoke-interface {v3}, Ljava/util/Map;->isEmpty()Z

    .line 363
    .line 364
    .line 365
    move-result v7

    .line 366
    if-nez v7, :cond_b

    .line 367
    .line 368
    invoke-interface {v3}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 369
    .line 370
    .line 371
    move-result-object v7

    .line 372
    const-string v8, "events"

    .line 373
    .line 374
    invoke-virtual {v5, v8, v7}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 375
    .line 376
    .line 377
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 378
    .line 379
    .line 380
    move-result-object v7

    .line 381
    invoke-virtual {v7}, Llb/a;->a()LCk/b0;

    .line 382
    .line 383
    .line 384
    move-result-object v7

    .line 385
    iget-object v7, v7, LCk/b0;->a:Ljava/lang/Object;

    .line 386
    .line 387
    check-cast v7, Landroid/content/Context;

    .line 388
    .line 389
    invoke-static {v7}, LO8/a$a;->a(Landroid/content/Context;)Landroid/content/SharedPreferences;

    .line 390
    .line 391
    .line 392
    move-result-object v7

    .line 393
    const-string v9, "key_save_page_render_metrics_disk"

    .line 394
    .line 395
    invoke-interface {v7, v9, v4}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 396
    .line 397
    .line 398
    move-result v7

    .line 399
    if-eqz v7, :cond_14

    .line 400
    .line 401
    new-instance v7, Ljava/util/HashMap;

    .line 402
    .line 403
    invoke-direct {v7}, Ljava/util/HashMap;-><init>()V

    .line 404
    .line 405
    .line 406
    invoke-interface {v3}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 407
    .line 408
    .line 409
    move-result-object v9

    .line 410
    invoke-interface {v9}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 411
    .line 412
    .line 413
    move-result-object v9

    .line 414
    :cond_10
    :goto_7
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    .line 415
    .line 416
    .line 417
    move-result v10

    .line 418
    if-eqz v10, :cond_11

    .line 419
    .line 420
    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 421
    .line 422
    .line 423
    move-result-object v10

    .line 424
    check-cast v10, Ljava/util/Map;

    .line 425
    .line 426
    const-string v11, "eventType"

    .line 427
    .line 428
    invoke-interface {v10, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 429
    .line 430
    .line 431
    move-result-object v12

    .line 432
    invoke-static {v12}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 433
    .line 434
    .line 435
    invoke-interface {v10, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 436
    .line 437
    .line 438
    move-result-object v11

    .line 439
    sget-object v12, Lcom/apple/android/music/figarometrics/events/Event$EventType;->pageRender:Lcom/apple/android/music/figarometrics/events/Event$EventType;

    .line 440
    .line 441
    invoke-virtual {v12}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 442
    .line 443
    .line 444
    move-result-object v12

    .line 445
    invoke-virtual {v11, v12}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 446
    .line 447
    .line 448
    move-result v11

    .line 449
    if-eqz v11, :cond_10

    .line 450
    .line 451
    invoke-virtual {v7, v10}, Ljava/util/HashMap;->putAll(Ljava/util/Map;)V

    .line 452
    .line 453
    .line 454
    goto :goto_7

    .line 455
    :cond_11
    invoke-virtual {v7}, Ljava/util/HashMap;->size()I

    .line 456
    .line 457
    .line 458
    invoke-virtual {v7}, Ljava/util/HashMap;->isEmpty()Z

    .line 459
    .line 460
    .line 461
    move-result v9

    .line 462
    if-nez v9, :cond_14

    .line 463
    .line 464
    invoke-virtual {v6, v8, v7}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 465
    .line 466
    .line 467
    invoke-static {v6}, LO8/b;->d(Ljava/util/HashMap;)Ljava/lang/String;

    .line 468
    .line 469
    .line 470
    move-result-object v6

    .line 471
    :try_start_1
    new-instance v7, Ljava/io/File;

    .line 472
    .line 473
    invoke-static {}, Landroid/os/Environment;->getExternalStorageDirectory()Ljava/io/File;

    .line 474
    .line 475
    .line 476
    move-result-object v8

    .line 477
    invoke-virtual {v8}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 478
    .line 479
    .line 480
    move-result-object v8

    .line 481
    sget-object v9, Ljava/io/File;->separator:Ljava/lang/String;

    .line 482
    .line 483
    new-instance v10, Ljava/lang/StringBuilder;

    .line 484
    .line 485
    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    .line 486
    .line 487
    .line 488
    invoke-virtual {v10, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 489
    .line 490
    .line 491
    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 492
    .line 493
    .line 494
    const-string v8, "Fuse"

    .line 495
    .line 496
    invoke-virtual {v10, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 497
    .line 498
    .line 499
    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 500
    .line 501
    .line 502
    const-string v8, "PerfPageRender"

    .line 503
    .line 504
    invoke-virtual {v10, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 505
    .line 506
    .line 507
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 508
    .line 509
    .line 510
    move-result-object v8

    .line 511
    invoke-direct {v7, v8}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 512
    .line 513
    .line 514
    invoke-virtual {v7}, Ljava/io/File;->exists()Z

    .line 515
    .line 516
    .line 517
    move-result v8

    .line 518
    if-nez v8, :cond_12

    .line 519
    .line 520
    invoke-virtual {v7}, Ljava/io/File;->mkdirs()Z

    .line 521
    .line 522
    .line 523
    :cond_12
    invoke-virtual {v7}, Ljava/io/File;->listFiles()[Ljava/io/File;

    .line 524
    .line 525
    .line 526
    move-result-object v8

    .line 527
    if-eqz v8, :cond_13

    .line 528
    .line 529
    invoke-virtual {v7}, Ljava/io/File;->listFiles()[Ljava/io/File;

    .line 530
    .line 531
    .line 532
    move-result-object v4

    .line 533
    array-length v4, v4

    .line 534
    :cond_13
    new-instance v8, Ljava/io/File;

    .line 535
    .line 536
    invoke-virtual {v7}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 537
    .line 538
    .line 539
    move-result-object v7

    .line 540
    new-instance v10, Ljava/lang/StringBuilder;

    .line 541
    .line 542
    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    .line 543
    .line 544
    .line 545
    invoke-virtual {v10, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 546
    .line 547
    .line 548
    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 549
    .line 550
    .line 551
    const-string v7, "perf_metrics_page_render"

    .line 552
    .line 553
    invoke-virtual {v10, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 554
    .line 555
    .line 556
    invoke-virtual {v10, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 557
    .line 558
    .line 559
    const-string v4, ".json"

    .line 560
    .line 561
    invoke-virtual {v10, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 562
    .line 563
    .line 564
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 565
    .line 566
    .line 567
    move-result-object v4

    .line 568
    invoke-direct {v8, v4}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 569
    .line 570
    .line 571
    new-instance v4, Ljava/io/BufferedWriter;

    .line 572
    .line 573
    new-instance v7, Ljava/io/FileWriter;

    .line 574
    .line 575
    invoke-direct {v7, v8}, Ljava/io/FileWriter;-><init>(Ljava/io/File;)V

    .line 576
    .line 577
    .line 578
    invoke-direct {v4, v7}, Ljava/io/BufferedWriter;-><init>(Ljava/io/Writer;)V

    .line 579
    .line 580
    .line 581
    invoke-virtual {v4, v6}, Ljava/io/Writer;->write(Ljava/lang/String;)V

    .line 582
    .line 583
    .line 584
    invoke-virtual {v4}, Ljava/io/BufferedWriter;->close()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 585
    .line 586
    .line 587
    :catch_1
    :cond_14
    invoke-static {v5}, LO8/b;->d(Ljava/util/HashMap;)Ljava/lang/String;

    .line 588
    .line 589
    .line 590
    move-result-object v4

    .line 591
    const-string v5, "xp_amp_music_cs_unidentified"

    .line 592
    .line 593
    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 594
    .line 595
    .line 596
    move-result v5

    .line 597
    new-instance v6, Ljava/util/HashSet;

    .line 598
    .line 599
    invoke-direct {v6}, Ljava/util/HashSet;-><init>()V

    .line 600
    .line 601
    .line 602
    if-eqz v5, :cond_15

    .line 603
    .line 604
    const-string v7, "X-Dsid"

    .line 605
    .line 606
    invoke-virtual {v6, v7}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 607
    .line 608
    .line 609
    const-string v7, "X-Token"

    .line 610
    .line 611
    invoke-virtual {v6, v7}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 612
    .line 613
    .line 614
    :cond_15
    new-instance v7, Ljava/lang/StringBuilder;

    .line 615
    .line 616
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 617
    .line 618
    .line 619
    iget-object v8, p0, LN8/j;->c:LN8/m;

    .line 620
    .line 621
    iget-object v8, v8, LN8/m;->a:Ljava/lang/String;

    .line 622
    .line 623
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 624
    .line 625
    .line 626
    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 627
    .line 628
    .line 629
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 630
    .line 631
    .line 632
    move-result-object v7

    .line 633
    const-string v8, "url"

    .line 634
    .line 635
    invoke-static {v7, v8}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 636
    .line 637
    .line 638
    new-instance v8, LN8/o;

    .line 639
    .line 640
    invoke-direct {v8, v7, v4, v5, v6}, LN8/o;-><init>(Ljava/lang/String;Ljava/lang/String;ZLjava/util/HashSet;)V

    .line 641
    .line 642
    .line 643
    new-instance v4, LMh/a;

    .line 644
    .line 645
    invoke-direct {v4, v8}, LMh/a;-><init>(Lzh/p;)V

    .line 646
    .line 647
    .line 648
    new-instance v5, LCg/a;

    .line 649
    .line 650
    const/4 v6, 0x2

    .line 651
    invoke-direct {v5, v6}, LCg/a;-><init>(I)V

    .line 652
    .line 653
    .line 654
    invoke-virtual {v4, v5}, Lzh/m;->h(LDh/g;)LMh/l;

    .line 655
    .line 656
    .line 657
    move-result-object v4

    .line 658
    new-instance v5, LN8/k;

    .line 659
    .line 660
    invoke-direct {v5, p0, v2, v3}, LN8/k;-><init>(LN8/j;Ljava/lang/String;Ljava/util/Map;)V

    .line 661
    .line 662
    .line 663
    new-instance v3, LN8/l;

    .line 664
    .line 665
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 666
    .line 667
    .line 668
    invoke-virtual {v4, v5, v3}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 669
    .line 670
    .line 671
    goto/16 :goto_4

    .line 672
    .line 673
    :cond_16
    sput-boolean v4, LN8/j;->n:Z

    .line 674
    .line 675
    goto/16 :goto_2

    .line 676
    .line 677
    :cond_17
    :goto_8
    return-void
.end method

.method public static declared-synchronized c()LN8/j;
    .locals 2

    .line 1
    const-class v0, LN8/j;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, LN8/j;->i:LN8/j;

    .line 5
    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    new-instance v1, LN8/j;

    .line 9
    .line 10
    invoke-direct {v1}, LN8/j;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v1, LN8/j;->i:LN8/j;

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :catchall_0
    move-exception v1

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    :goto_0
    sget-object v1, LN8/j;->i:LN8/j;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    .line 20
    monitor-exit v0

    .line 21
    return-object v1

    .line 22
    :goto_1
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 23
    throw v1
.end method


# virtual methods
.method public b(Lcom/apple/android/music/figarometrics/events/Event$EventType;)Lzh/m;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/figarometrics/events/Event$EventType;",
            ")",
            "Lzh/m<",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;>;"
        }
    .end annotation

    .line 1
    new-instance p1, LN8/i;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-direct {p1, p0, v0}, LN8/i;-><init>(Ljava/lang/Object;I)V

    .line 5
    .line 6
    .line 7
    new-instance p0, LMh/j;

    .line 8
    .line 9
    invoke-direct {p0, p1}, LMh/j;-><init>(Ljava/util/concurrent/Callable;)V

    .line 10
    .line 11
    .line 12
    sget-object p1, LWh/a;->c:LOh/f;

    .line 13
    .line 14
    invoke-virtual {p0, p1}, Lzh/m;->l(Lzh/l;)LMh/o;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method public final d(Lcom/apple/android/music/figarometrics/events/Event;)V
    .locals 3

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/figarometrics/events/Event;->getEventType()Lcom/apple/android/music/figarometrics/events/Event$EventType;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, LN8/j;->c:LN8/m;

    .line 9
    .line 10
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, p1}, LN8/j;->e(Lcom/apple/android/music/figarometrics/events/Event;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_2

    .line 18
    .line 19
    iget-object v0, p0, LN8/j;->c:LN8/m;

    .line 20
    .line 21
    iget-object v0, v0, LN8/m;->c:Ljava/util/Map;

    .line 22
    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    invoke-virtual {p1}, Lcom/apple/android/music/figarometrics/events/Event;->getEventData()Ljava/util/HashMap;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v1, v0}, Ljava/util/HashMap;->putAll(Ljava/util/Map;)V

    .line 30
    .line 31
    .line 32
    :cond_0
    sget-object v0, LN8/j;->p:LF/a;

    .line 33
    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    invoke-virtual {p1}, Lcom/apple/android/music/figarometrics/events/Event;->getEventData()Ljava/util/HashMap;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    sget-object v1, LN8/j;->p:LF/a;

    .line 41
    .line 42
    const-string v2, "subscriptions"

    .line 43
    .line 44
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    :cond_1
    invoke-virtual {p1}, Lcom/apple/android/music/figarometrics/events/Event;->getEventType()Lcom/apple/android/music/figarometrics/events/Event$EventType;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-virtual {p0, v0}, LN8/j;->b(Lcom/apple/android/music/figarometrics/events/Event$EventType;)Lzh/m;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    new-instance v1, LN8/j$d;

    .line 56
    .line 57
    invoke-direct {v1, p0, p1}, LN8/j$d;-><init>(LN8/j;Lcom/apple/android/music/figarometrics/events/Event;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v0, v1}, Lzh/m;->h(LDh/g;)LMh/l;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    sget-object v1, LWh/a;->c:LOh/f;

    .line 65
    .line 66
    invoke-virtual {v0, v1}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    iget-object v1, p0, LN8/j;->a:Ljava/util/concurrent/ScheduledExecutorService;

    .line 71
    .line 72
    new-instance v2, LOh/d;

    .line 73
    .line 74
    invoke-direct {v2, v1}, LOh/d;-><init>(Ljava/util/concurrent/Executor;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v0, v2}, Lzh/m;->l(Lzh/l;)LMh/o;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    iget-object p0, p0, LN8/j;->d:LN8/j$e;

    .line 82
    .line 83
    invoke-virtual {v0, p0}, Lzh/m;->h(LDh/g;)LMh/l;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    new-instance v0, LG4/f;

    .line 88
    .line 89
    const/4 v1, 0x2

    .line 90
    invoke-direct {v0, v1}, LG4/f;-><init>(I)V

    .line 91
    .line 92
    .line 93
    new-instance v1, LN8/j$c;

    .line 94
    .line 95
    invoke-direct {v1, p1}, LN8/j$c;-><init>(Lcom/apple/android/music/figarometrics/events/Event;)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {p0, v0, v1}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 99
    .line 100
    .line 101
    :cond_2
    return-void
.end method

.method public declared-synchronized e(Lcom/apple/android/music/figarometrics/events/Event;)Z
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    sget-boolean v0, LN8/m;->g:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    monitor-exit p0

    .line 8
    return v1

    .line 9
    :cond_0
    if-nez p1, :cond_1

    .line 10
    .line 11
    monitor-exit p0

    .line 12
    return v1

    .line 13
    :cond_1
    :try_start_1
    iget-object v0, p0, LN8/j;->b:LN8/n;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 14
    .line 15
    if-nez v0, :cond_2

    .line 16
    .line 17
    monitor-exit p0

    .line 18
    return v1

    .line 19
    :cond_2
    :try_start_2
    iget-object v0, p0, LN8/j;->c:LN8/m;

    .line 20
    .line 21
    if-nez v0, :cond_3

    .line 22
    .line 23
    sget-object v0, LN8/j;->j:Ljava/util/concurrent/ConcurrentLinkedQueue;

    .line 24
    .line 25
    invoke-virtual {v0, p1}, Ljava/util/concurrent/ConcurrentLinkedQueue;->add(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0}, Ljava/util/concurrent/ConcurrentLinkedQueue;->size()I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 29
    .line 30
    .line 31
    monitor-exit p0

    .line 32
    return v1

    .line 33
    :catchall_0
    move-exception p1

    .line 34
    goto :goto_0

    .line 35
    :cond_3
    :try_start_3
    iget-object p1, v0, LN8/m;->a:Ljava/lang/String;

    .line 36
    .line 37
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    .line 38
    .line 39
    .line 40
    move-result p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 41
    if-eqz p1, :cond_4

    .line 42
    .line 43
    monitor-exit p0

    .line 44
    return v1

    .line 45
    :cond_4
    monitor-exit p0

    .line 46
    const/4 p0, 0x1

    .line 47
    return p0

    .line 48
    :goto_0
    :try_start_4
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 49
    throw p1
.end method
