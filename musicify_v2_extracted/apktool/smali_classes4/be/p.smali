.class public final Lbe/p;
.super Loe/a;
.source "MusicApp"


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lbe/p;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public H:Ljava/lang/String;

.field public L:Lorg/json/JSONObject;

.field public M:I

.field public final Q:Ljava/util/ArrayList;

.field public T:Z

.field public U:Lbe/c;

.field public V:Lbe/t;

.field public W:Lbe/i;

.field public X:Lbe/m;

.field public Y:Z

.field public final Z:Landroid/util/SparseArray;

.field public a:Lcom/google/android/gms/cast/MediaInfo;

.field public b:J

.field public c:I

.field public d:D

.field public e:I

.field public f:I

.field public g:J

.field public h:J

.field public j:D

.field public k:Z

.field public l:[J

.field public x:I

.field public y:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-string v0, "The log tag cannot be null or empty."

    .line 2
    .line 3
    const-string v1, "MediaStatus"

    .line 4
    .line 5
    invoke-static {v1, v0}, Lne/m;->f(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    new-instance v0, Lbe/b0;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lbe/p;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 14
    .line 15
    return-void
.end method

.method public constructor <init>(Lcom/google/android/gms/cast/MediaInfo;JIDIIJJDZ[JIILjava/lang/String;ILjava/util/ArrayList;ZLbe/c;Lbe/t;Lbe/i;Lbe/m;)V
    .locals 4
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "NonSdkVisibleApi"
        }
    .end annotation

    move-object/from16 v0, p19

    move-object/from16 v1, p21

    move-object/from16 v2, p26

    .line 1
    invoke-direct {p0}, Loe/a;-><init>()V

    new-instance v3, Ljava/util/ArrayList;

    .line 2
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    iput-object v3, p0, Lbe/p;->Q:Ljava/util/ArrayList;

    new-instance v3, Landroid/util/SparseArray;

    .line 3
    invoke-direct {v3}, Landroid/util/SparseArray;-><init>()V

    iput-object v3, p0, Lbe/p;->Z:Landroid/util/SparseArray;

    .line 4
    iput-object p1, p0, Lbe/p;->a:Lcom/google/android/gms/cast/MediaInfo;

    iput-wide p2, p0, Lbe/p;->b:J

    iput p4, p0, Lbe/p;->c:I

    iput-wide p5, p0, Lbe/p;->d:D

    iput p7, p0, Lbe/p;->e:I

    iput p8, p0, Lbe/p;->f:I

    iput-wide p9, p0, Lbe/p;->g:J

    move-wide p1, p11

    iput-wide p1, p0, Lbe/p;->h:J

    move-wide/from16 p1, p13

    iput-wide p1, p0, Lbe/p;->j:D

    move/from16 p1, p15

    iput-boolean p1, p0, Lbe/p;->k:Z

    move-object/from16 p1, p16

    iput-object p1, p0, Lbe/p;->l:[J

    move/from16 p1, p17

    iput p1, p0, Lbe/p;->x:I

    move/from16 p1, p18

    iput p1, p0, Lbe/p;->y:I

    iput-object v0, p0, Lbe/p;->H:Ljava/lang/String;

    const/4 p1, 0x0

    if-eqz v0, :cond_0

    .line 5
    :try_start_0
    new-instance p2, Lorg/json/JSONObject;

    iget-object p3, p0, Lbe/p;->H:Ljava/lang/String;

    invoke-direct {p2, p3}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    iput-object p2, p0, Lbe/p;->L:Lorg/json/JSONObject;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    :goto_0
    move/from16 p1, p20

    goto :goto_1

    .line 6
    :catch_0
    iput-object p1, p0, Lbe/p;->L:Lorg/json/JSONObject;

    iput-object p1, p0, Lbe/p;->H:Ljava/lang/String;

    goto :goto_0

    :cond_0
    iput-object p1, p0, Lbe/p;->L:Lorg/json/JSONObject;

    goto :goto_0

    .line 7
    :goto_1
    iput p1, p0, Lbe/p;->M:I

    if-eqz v1, :cond_1

    .line 8
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    move-result p1

    if-nez p1, :cond_1

    .line 9
    invoke-virtual {p0, v1}, Lbe/p;->d0(Ljava/util/ArrayList;)V

    :cond_1
    move/from16 p1, p22

    iput-boolean p1, p0, Lbe/p;->T:Z

    move-object/from16 p1, p23

    iput-object p1, p0, Lbe/p;->U:Lbe/c;

    move-object/from16 p1, p24

    iput-object p1, p0, Lbe/p;->V:Lbe/t;

    move-object/from16 p1, p25

    iput-object p1, p0, Lbe/p;->W:Lbe/i;

    iput-object v2, p0, Lbe/p;->X:Lbe/m;

    const/4 p1, 0x0

    if-eqz v2, :cond_2

    .line 10
    iget-boolean p2, v2, Lbe/m;->k:Z

    if-eqz p2, :cond_2

    const/4 p1, 0x1

    .line 11
    :cond_2
    iput-boolean p1, p0, Lbe/p;->Y:Z

    return-void
.end method


# virtual methods
.method public final a0(I)Lbe/n;
    .locals 1

    .line 1
    iget-object v0, p0, Lbe/p;->Z:Landroid/util/SparseArray;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Ljava/lang/Integer;

    .line 8
    .line 9
    if-nez p1, :cond_0

    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    return-object p0

    .line 13
    :cond_0
    iget-object p0, p0, Lbe/p;->Q:Ljava/util/ArrayList;

    .line 14
    .line 15
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    invoke-virtual {p0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    check-cast p0, Lbe/n;

    .line 24
    .line 25
    return-object p0
.end method

.method public final b0(ILorg/json/JSONObject;)I
    .locals 32
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    const/4 v2, 0x4

    .line 6
    const/4 v4, 0x1

    .line 7
    const/4 v5, 0x2

    .line 8
    const-string v6, "extendedStatus"

    .line 9
    .line 10
    invoke-virtual {v1, v6}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 11
    .line 12
    .line 13
    move-result-object v7

    .line 14
    const/4 v8, 0x0

    .line 15
    if-eqz v7, :cond_2

    .line 16
    .line 17
    :try_start_0
    new-instance v9, Ljava/util/ArrayList;

    .line 18
    .line 19
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v1}, Lorg/json/JSONObject;->keys()Ljava/util/Iterator;

    .line 23
    .line 24
    .line 25
    move-result-object v10

    .line 26
    :goto_0
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    .line 27
    .line 28
    .line 29
    move-result v11

    .line 30
    if-eqz v11, :cond_0

    .line 31
    .line 32
    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v11

    .line 36
    check-cast v11, Ljava/lang/String;

    .line 37
    .line 38
    invoke-virtual {v9, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    new-instance v10, Lorg/json/JSONObject;

    .line 43
    .line 44
    new-array v11, v8, [Ljava/lang/String;

    .line 45
    .line 46
    invoke-virtual {v9, v11}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v9

    .line 50
    check-cast v9, [Ljava/lang/String;

    .line 51
    .line 52
    invoke-direct {v10, v1, v9}, Lorg/json/JSONObject;-><init>(Lorg/json/JSONObject;[Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v7}, Lorg/json/JSONObject;->keys()Ljava/util/Iterator;

    .line 56
    .line 57
    .line 58
    move-result-object v9

    .line 59
    :goto_1
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    .line 60
    .line 61
    .line 62
    move-result v11

    .line 63
    if-eqz v11, :cond_1

    .line 64
    .line 65
    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v11

    .line 69
    check-cast v11, Ljava/lang/String;

    .line 70
    .line 71
    invoke-virtual {v7, v11}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v12

    .line 75
    invoke-virtual {v10, v11, v12}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 76
    .line 77
    .line 78
    goto :goto_1

    .line 79
    :cond_1
    invoke-virtual {v10, v6}, Lorg/json/JSONObject;->remove(Ljava/lang/String;)Ljava/lang/Object;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 80
    .line 81
    .line 82
    move-object v1, v10

    .line 83
    :catch_0
    :cond_2
    const-string v6, "mediaSessionId"

    .line 84
    .line 85
    invoke-virtual {v1, v6}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 86
    .line 87
    .line 88
    move-result-wide v6

    .line 89
    iget-wide v9, v0, Lbe/p;->b:J

    .line 90
    .line 91
    cmp-long v9, v6, v9

    .line 92
    .line 93
    if-eqz v9, :cond_3

    .line 94
    .line 95
    iput-wide v6, v0, Lbe/p;->b:J

    .line 96
    .line 97
    move v6, v4

    .line 98
    goto :goto_2

    .line 99
    :cond_3
    move v6, v8

    .line 100
    :goto_2
    const-string v7, "playerState"

    .line 101
    .line 102
    invoke-virtual {v1, v7}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 103
    .line 104
    .line 105
    move-result v9

    .line 106
    const/4 v10, 0x3

    .line 107
    if-eqz v9, :cond_e

    .line 108
    .line 109
    invoke-virtual {v1, v7}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v7

    .line 113
    const-string v9, "IDLE"

    .line 114
    .line 115
    invoke-virtual {v7, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    move-result v9

    .line 119
    if-eqz v9, :cond_4

    .line 120
    .line 121
    move v7, v4

    .line 122
    goto :goto_3

    .line 123
    :cond_4
    const-string v9, "PLAYING"

    .line 124
    .line 125
    invoke-virtual {v7, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 126
    .line 127
    .line 128
    move-result v9

    .line 129
    if-eqz v9, :cond_5

    .line 130
    .line 131
    move v7, v5

    .line 132
    goto :goto_3

    .line 133
    :cond_5
    const-string v9, "PAUSED"

    .line 134
    .line 135
    invoke-virtual {v7, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 136
    .line 137
    .line 138
    move-result v9

    .line 139
    if-eqz v9, :cond_6

    .line 140
    .line 141
    move v7, v10

    .line 142
    goto :goto_3

    .line 143
    :cond_6
    const-string v9, "BUFFERING"

    .line 144
    .line 145
    invoke-virtual {v7, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 146
    .line 147
    .line 148
    move-result v9

    .line 149
    if-eqz v9, :cond_7

    .line 150
    .line 151
    move v7, v2

    .line 152
    goto :goto_3

    .line 153
    :cond_7
    const-string v9, "LOADING"

    .line 154
    .line 155
    invoke-virtual {v7, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 156
    .line 157
    .line 158
    move-result v7

    .line 159
    if-eqz v7, :cond_8

    .line 160
    .line 161
    const/4 v7, 0x5

    .line 162
    goto :goto_3

    .line 163
    :cond_8
    move v7, v8

    .line 164
    :goto_3
    iget v9, v0, Lbe/p;->e:I

    .line 165
    .line 166
    if-eq v7, v9, :cond_9

    .line 167
    .line 168
    iput v7, v0, Lbe/p;->e:I

    .line 169
    .line 170
    or-int/2addr v6, v5

    .line 171
    :cond_9
    if-ne v7, v4, :cond_e

    .line 172
    .line 173
    const-string v7, "idleReason"

    .line 174
    .line 175
    invoke-virtual {v1, v7}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 176
    .line 177
    .line 178
    move-result v9

    .line 179
    if-eqz v9, :cond_e

    .line 180
    .line 181
    invoke-virtual {v1, v7}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v7

    .line 185
    const-string v9, "CANCELLED"

    .line 186
    .line 187
    invoke-virtual {v7, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 188
    .line 189
    .line 190
    move-result v9

    .line 191
    if-eqz v9, :cond_a

    .line 192
    .line 193
    move v7, v5

    .line 194
    goto :goto_4

    .line 195
    :cond_a
    const-string v9, "INTERRUPTED"

    .line 196
    .line 197
    invoke-virtual {v7, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 198
    .line 199
    .line 200
    move-result v9

    .line 201
    if-eqz v9, :cond_b

    .line 202
    .line 203
    move v7, v10

    .line 204
    goto :goto_4

    .line 205
    :cond_b
    const-string v9, "FINISHED"

    .line 206
    .line 207
    invoke-virtual {v7, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 208
    .line 209
    .line 210
    move-result v9

    .line 211
    if-eqz v9, :cond_c

    .line 212
    .line 213
    move v7, v4

    .line 214
    goto :goto_4

    .line 215
    :cond_c
    const-string v9, "ERROR"

    .line 216
    .line 217
    invoke-virtual {v7, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 218
    .line 219
    .line 220
    move-result v7

    .line 221
    if-eqz v7, :cond_d

    .line 222
    .line 223
    move v7, v2

    .line 224
    goto :goto_4

    .line 225
    :cond_d
    move v7, v8

    .line 226
    :goto_4
    iget v9, v0, Lbe/p;->f:I

    .line 227
    .line 228
    if-eq v7, v9, :cond_e

    .line 229
    .line 230
    iput v7, v0, Lbe/p;->f:I

    .line 231
    .line 232
    or-int/2addr v6, v5

    .line 233
    :cond_e
    const-string v7, "playbackRate"

    .line 234
    .line 235
    invoke-virtual {v1, v7}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 236
    .line 237
    .line 238
    move-result v9

    .line 239
    if-eqz v9, :cond_f

    .line 240
    .line 241
    invoke-virtual {v1, v7}, Lorg/json/JSONObject;->getDouble(Ljava/lang/String;)D

    .line 242
    .line 243
    .line 244
    move-result-wide v12

    .line 245
    iget-wide v14, v0, Lbe/p;->d:D

    .line 246
    .line 247
    cmpl-double v7, v14, v12

    .line 248
    .line 249
    if-eqz v7, :cond_f

    .line 250
    .line 251
    iput-wide v12, v0, Lbe/p;->d:D

    .line 252
    .line 253
    or-int/2addr v6, v5

    .line 254
    :cond_f
    const-string v7, "currentTime"

    .line 255
    .line 256
    invoke-virtual {v1, v7}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 257
    .line 258
    .line 259
    move-result v9

    .line 260
    const-wide v12, 0x408f400000000000L    # 1000.0

    .line 261
    .line 262
    .line 263
    .line 264
    .line 265
    if-eqz v9, :cond_11

    .line 266
    .line 267
    invoke-virtual {v1, v7}, Lorg/json/JSONObject;->getDouble(Ljava/lang/String;)D

    .line 268
    .line 269
    .line 270
    move-result-wide v14

    .line 271
    sget-object v7, Lge/a;->a:Ljava/util/regex/Pattern;

    .line 272
    .line 273
    mul-double/2addr v14, v12

    .line 274
    double-to-long v14, v14

    .line 275
    move-wide/from16 v16, v12

    .line 276
    .line 277
    iget-wide v12, v0, Lbe/p;->g:J

    .line 278
    .line 279
    cmp-long v7, v14, v12

    .line 280
    .line 281
    if-eqz v7, :cond_10

    .line 282
    .line 283
    iput-wide v14, v0, Lbe/p;->g:J

    .line 284
    .line 285
    or-int/2addr v6, v5

    .line 286
    :cond_10
    or-int/lit16 v6, v6, 0x80

    .line 287
    .line 288
    goto :goto_5

    .line 289
    :cond_11
    move-wide/from16 v16, v12

    .line 290
    .line 291
    :goto_5
    const-string v7, "supportedMediaCommands"

    .line 292
    .line 293
    invoke-virtual {v1, v7}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 294
    .line 295
    .line 296
    move-result v9

    .line 297
    if-eqz v9, :cond_12

    .line 298
    .line 299
    invoke-virtual {v1, v7}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 300
    .line 301
    .line 302
    move-result-wide v12

    .line 303
    iget-wide v14, v0, Lbe/p;->h:J

    .line 304
    .line 305
    cmp-long v7, v12, v14

    .line 306
    .line 307
    if-eqz v7, :cond_12

    .line 308
    .line 309
    iput-wide v12, v0, Lbe/p;->h:J

    .line 310
    .line 311
    or-int/2addr v6, v5

    .line 312
    :cond_12
    const-string v7, "volume"

    .line 313
    .line 314
    invoke-virtual {v1, v7}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 315
    .line 316
    .line 317
    move-result v9

    .line 318
    if-eqz v9, :cond_14

    .line 319
    .line 320
    if-nez p1, :cond_14

    .line 321
    .line 322
    invoke-virtual {v1, v7}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 323
    .line 324
    .line 325
    move-result-object v7

    .line 326
    const-string v9, "level"

    .line 327
    .line 328
    invoke-virtual {v7, v9}, Lorg/json/JSONObject;->getDouble(Ljava/lang/String;)D

    .line 329
    .line 330
    .line 331
    move-result-wide v12

    .line 332
    iget-wide v14, v0, Lbe/p;->j:D

    .line 333
    .line 334
    cmpl-double v9, v12, v14

    .line 335
    .line 336
    if-eqz v9, :cond_13

    .line 337
    .line 338
    iput-wide v12, v0, Lbe/p;->j:D

    .line 339
    .line 340
    or-int/2addr v6, v5

    .line 341
    :cond_13
    const-string v9, "muted"

    .line 342
    .line 343
    invoke-virtual {v7, v9}, Lorg/json/JSONObject;->getBoolean(Ljava/lang/String;)Z

    .line 344
    .line 345
    .line 346
    move-result v7

    .line 347
    iget-boolean v9, v0, Lbe/p;->k:Z

    .line 348
    .line 349
    if-eq v7, v9, :cond_14

    .line 350
    .line 351
    iput-boolean v7, v0, Lbe/p;->k:Z

    .line 352
    .line 353
    or-int/2addr v6, v5

    .line 354
    :cond_14
    const-string v7, "activeTrackIds"

    .line 355
    .line 356
    invoke-virtual {v1, v7}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 357
    .line 358
    .line 359
    move-result v9

    .line 360
    const/4 v12, 0x0

    .line 361
    if-eqz v9, :cond_15

    .line 362
    .line 363
    invoke-virtual {v1, v7}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 364
    .line 365
    .line 366
    move-result-object v7

    .line 367
    goto :goto_6

    .line 368
    :cond_15
    move-object v7, v12

    .line 369
    :goto_6
    sget-object v9, Lge/a;->a:Ljava/util/regex/Pattern;

    .line 370
    .line 371
    if-nez v7, :cond_16

    .line 372
    .line 373
    move-object v9, v12

    .line 374
    goto :goto_8

    .line 375
    :cond_16
    invoke-virtual {v7}, Lorg/json/JSONArray;->length()I

    .line 376
    .line 377
    .line 378
    move-result v9

    .line 379
    new-array v9, v9, [J

    .line 380
    .line 381
    move v13, v8

    .line 382
    :goto_7
    invoke-virtual {v7}, Lorg/json/JSONArray;->length()I

    .line 383
    .line 384
    .line 385
    move-result v14

    .line 386
    if-ge v13, v14, :cond_17

    .line 387
    .line 388
    invoke-virtual {v7, v13}, Lorg/json/JSONArray;->getLong(I)J

    .line 389
    .line 390
    .line 391
    move-result-wide v14

    .line 392
    aput-wide v14, v9, v13

    .line 393
    .line 394
    add-int/2addr v13, v4

    .line 395
    goto :goto_7

    .line 396
    :cond_17
    :goto_8
    if-eqz v9, :cond_19

    .line 397
    .line 398
    iget-object v7, v0, Lbe/p;->l:[J

    .line 399
    .line 400
    if-nez v7, :cond_18

    .line 401
    .line 402
    goto :goto_a

    .line 403
    :cond_18
    array-length v13, v9

    .line 404
    array-length v7, v7

    .line 405
    if-ne v7, v13, :cond_1a

    .line 406
    .line 407
    move v7, v8

    .line 408
    :goto_9
    array-length v13, v9

    .line 409
    if-ge v7, v13, :cond_1b

    .line 410
    .line 411
    iget-object v13, v0, Lbe/p;->l:[J

    .line 412
    .line 413
    aget-wide v13, v13, v7

    .line 414
    .line 415
    aget-wide v18, v9, v7

    .line 416
    .line 417
    cmp-long v13, v13, v18

    .line 418
    .line 419
    if-nez v13, :cond_1a

    .line 420
    .line 421
    add-int/2addr v7, v4

    .line 422
    goto :goto_9

    .line 423
    :cond_19
    iget-object v7, v0, Lbe/p;->l:[J

    .line 424
    .line 425
    if-eqz v7, :cond_1b

    .line 426
    .line 427
    :cond_1a
    :goto_a
    iput-object v9, v0, Lbe/p;->l:[J

    .line 428
    .line 429
    or-int/2addr v6, v5

    .line 430
    :cond_1b
    const-string v7, "customData"

    .line 431
    .line 432
    invoke-virtual {v1, v7}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 433
    .line 434
    .line 435
    move-result v9

    .line 436
    if-eqz v9, :cond_1c

    .line 437
    .line 438
    invoke-virtual {v1, v7}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 439
    .line 440
    .line 441
    move-result-object v7

    .line 442
    iput-object v7, v0, Lbe/p;->L:Lorg/json/JSONObject;

    .line 443
    .line 444
    iput-object v12, v0, Lbe/p;->H:Ljava/lang/String;

    .line 445
    .line 446
    or-int/2addr v6, v5

    .line 447
    :cond_1c
    const-string v7, "media"

    .line 448
    .line 449
    invoke-virtual {v1, v7}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 450
    .line 451
    .line 452
    move-result v9

    .line 453
    if-eqz v9, :cond_1f

    .line 454
    .line 455
    invoke-virtual {v1, v7}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 456
    .line 457
    .line 458
    move-result-object v7

    .line 459
    new-instance v9, Lcom/google/android/gms/cast/MediaInfo;

    .line 460
    .line 461
    invoke-direct {v9, v7}, Lcom/google/android/gms/cast/MediaInfo;-><init>(Lorg/json/JSONObject;)V

    .line 462
    .line 463
    .line 464
    iget-object v13, v0, Lbe/p;->a:Lcom/google/android/gms/cast/MediaInfo;

    .line 465
    .line 466
    if-eqz v13, :cond_1d

    .line 467
    .line 468
    invoke-virtual {v13, v9}, Lcom/google/android/gms/cast/MediaInfo;->equals(Ljava/lang/Object;)Z

    .line 469
    .line 470
    .line 471
    move-result v13

    .line 472
    if-nez v13, :cond_1e

    .line 473
    .line 474
    :cond_1d
    iput-object v9, v0, Lbe/p;->a:Lcom/google/android/gms/cast/MediaInfo;

    .line 475
    .line 476
    or-int/2addr v6, v5

    .line 477
    :cond_1e
    const-string v9, "metadata"

    .line 478
    .line 479
    invoke-virtual {v7, v9}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 480
    .line 481
    .line 482
    move-result v7

    .line 483
    if-eqz v7, :cond_1f

    .line 484
    .line 485
    or-int/2addr v6, v2

    .line 486
    :cond_1f
    const-string v7, "currentItemId"

    .line 487
    .line 488
    invoke-virtual {v1, v7}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 489
    .line 490
    .line 491
    move-result v9

    .line 492
    if-eqz v9, :cond_20

    .line 493
    .line 494
    invoke-virtual {v1, v7}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 495
    .line 496
    .line 497
    move-result v7

    .line 498
    iget v9, v0, Lbe/p;->c:I

    .line 499
    .line 500
    if-eq v9, v7, :cond_20

    .line 501
    .line 502
    iput v7, v0, Lbe/p;->c:I

    .line 503
    .line 504
    or-int/2addr v6, v5

    .line 505
    :cond_20
    const-string v7, "preloadedItemId"

    .line 506
    .line 507
    invoke-virtual {v1, v7, v8}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 508
    .line 509
    .line 510
    move-result v7

    .line 511
    iget v9, v0, Lbe/p;->y:I

    .line 512
    .line 513
    if-eq v9, v7, :cond_21

    .line 514
    .line 515
    iput v7, v0, Lbe/p;->y:I

    .line 516
    .line 517
    or-int/lit8 v6, v6, 0x10

    .line 518
    .line 519
    :cond_21
    const-string v7, "loadingItemId"

    .line 520
    .line 521
    invoke-virtual {v1, v7, v8}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 522
    .line 523
    .line 524
    move-result v7

    .line 525
    iget v9, v0, Lbe/p;->x:I

    .line 526
    .line 527
    if-eq v9, v7, :cond_22

    .line 528
    .line 529
    iput v7, v0, Lbe/p;->x:I

    .line 530
    .line 531
    or-int/2addr v6, v5

    .line 532
    :cond_22
    iget-object v7, v0, Lbe/p;->a:Lcom/google/android/gms/cast/MediaInfo;

    .line 533
    .line 534
    if-nez v7, :cond_23

    .line 535
    .line 536
    const/4 v7, -0x1

    .line 537
    goto :goto_b

    .line 538
    :cond_23
    iget v7, v7, Lcom/google/android/gms/cast/MediaInfo;->b:I

    .line 539
    .line 540
    :goto_b
    iget v13, v0, Lbe/p;->e:I

    .line 541
    .line 542
    iget v14, v0, Lbe/p;->f:I

    .line 543
    .line 544
    iget v15, v0, Lbe/p;->x:I

    .line 545
    .line 546
    if-eq v13, v4, :cond_24

    .line 547
    .line 548
    :goto_c
    move v7, v8

    .line 549
    goto :goto_d

    .line 550
    :cond_24
    if-eq v14, v4, :cond_27

    .line 551
    .line 552
    if-eq v14, v5, :cond_26

    .line 553
    .line 554
    if-eq v14, v10, :cond_27

    .line 555
    .line 556
    :cond_25
    move v7, v4

    .line 557
    goto :goto_d

    .line 558
    :cond_26
    if-ne v7, v5, :cond_25

    .line 559
    .line 560
    goto :goto_c

    .line 561
    :cond_27
    if-eqz v15, :cond_25

    .line 562
    .line 563
    goto :goto_c

    .line 564
    :goto_d
    iget-object v13, v0, Lbe/p;->Q:Ljava/util/ArrayList;

    .line 565
    .line 566
    iget-object v14, v0, Lbe/p;->Z:Landroid/util/SparseArray;

    .line 567
    .line 568
    const-string v15, "items"

    .line 569
    .line 570
    const-string v9, "repeatMode"

    .line 571
    .line 572
    if-nez v7, :cond_31

    .line 573
    .line 574
    invoke-virtual {v1, v9}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 575
    .line 576
    .line 577
    move-result v7

    .line 578
    if-eqz v7, :cond_29

    .line 579
    .line 580
    invoke-virtual {v1, v9}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 581
    .line 582
    .line 583
    move-result-object v7

    .line 584
    invoke-static {v7}, LE0/x;->p(Ljava/lang/String;)Ljava/lang/Integer;

    .line 585
    .line 586
    .line 587
    move-result-object v7

    .line 588
    if-nez v7, :cond_28

    .line 589
    .line 590
    iget v7, v0, Lbe/p;->M:I

    .line 591
    .line 592
    goto :goto_e

    .line 593
    :cond_28
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    .line 594
    .line 595
    .line 596
    move-result v7

    .line 597
    :goto_e
    iget v12, v0, Lbe/p;->M:I

    .line 598
    .line 599
    if-eq v12, v7, :cond_29

    .line 600
    .line 601
    iput v7, v0, Lbe/p;->M:I

    .line 602
    .line 603
    move v7, v4

    .line 604
    goto :goto_f

    .line 605
    :cond_29
    move v7, v8

    .line 606
    :goto_f
    invoke-virtual {v1, v15}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 607
    .line 608
    .line 609
    move-result v12

    .line 610
    if-eqz v12, :cond_30

    .line 611
    .line 612
    invoke-virtual {v1, v15}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 613
    .line 614
    .line 615
    move-result-object v12

    .line 616
    invoke-virtual {v12}, Lorg/json/JSONArray;->length()I

    .line 617
    .line 618
    .line 619
    move-result v2

    .line 620
    new-instance v11, Landroid/util/SparseArray;

    .line 621
    .line 622
    invoke-direct {v11}, Landroid/util/SparseArray;-><init>()V

    .line 623
    .line 624
    .line 625
    move v3, v8

    .line 626
    const/16 v20, 0x8

    .line 627
    .line 628
    :goto_10
    if-ge v3, v2, :cond_2a

    .line 629
    .line 630
    invoke-virtual {v12, v3}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 631
    .line 632
    .line 633
    move-result-object v10

    .line 634
    const-string v5, "itemId"

    .line 635
    .line 636
    invoke-virtual {v10, v5}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 637
    .line 638
    .line 639
    move-result v5

    .line 640
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 641
    .line 642
    .line 643
    move-result-object v5

    .line 644
    invoke-virtual {v11, v3, v5}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 645
    .line 646
    .line 647
    add-int/2addr v3, v4

    .line 648
    const/4 v5, 0x2

    .line 649
    const/4 v10, 0x3

    .line 650
    goto :goto_10

    .line 651
    :cond_2a
    new-instance v3, Ljava/util/ArrayList;

    .line 652
    .line 653
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 654
    .line 655
    .line 656
    move v5, v8

    .line 657
    :goto_11
    if-ge v5, v2, :cond_2e

    .line 658
    .line 659
    invoke-virtual {v11, v5}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 660
    .line 661
    .line 662
    move-result-object v10

    .line 663
    check-cast v10, Ljava/lang/Integer;

    .line 664
    .line 665
    move/from16 v22, v4

    .line 666
    .line 667
    invoke-virtual {v12, v5}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 668
    .line 669
    .line 670
    move-result-object v4

    .line 671
    invoke-virtual {v10}, Ljava/lang/Integer;->intValue()I

    .line 672
    .line 673
    .line 674
    move-result v8

    .line 675
    invoke-virtual {v0, v8}, Lbe/p;->a0(I)Lbe/n;

    .line 676
    .line 677
    .line 678
    move-result-object v8

    .line 679
    if-eqz v8, :cond_2c

    .line 680
    .line 681
    invoke-virtual {v8, v4}, Lbe/n;->a0(Lorg/json/JSONObject;)Z

    .line 682
    .line 683
    .line 684
    move-result v4

    .line 685
    or-int/2addr v4, v7

    .line 686
    invoke-virtual {v3, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 687
    .line 688
    .line 689
    invoke-virtual {v10}, Ljava/lang/Integer;->intValue()I

    .line 690
    .line 691
    .line 692
    move-result v7

    .line 693
    invoke-virtual {v14, v7}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 694
    .line 695
    .line 696
    move-result-object v7

    .line 697
    check-cast v7, Ljava/lang/Integer;

    .line 698
    .line 699
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    .line 700
    .line 701
    .line 702
    move-result v7

    .line 703
    if-eq v5, v7, :cond_2b

    .line 704
    .line 705
    :goto_12
    move/from16 v7, v22

    .line 706
    .line 707
    goto :goto_13

    .line 708
    :cond_2b
    move v7, v4

    .line 709
    goto :goto_13

    .line 710
    :cond_2c
    invoke-virtual {v10}, Ljava/lang/Integer;->intValue()I

    .line 711
    .line 712
    .line 713
    move-result v7

    .line 714
    iget v8, v0, Lbe/p;->c:I

    .line 715
    .line 716
    if-ne v7, v8, :cond_2d

    .line 717
    .line 718
    iget-object v7, v0, Lbe/p;->a:Lcom/google/android/gms/cast/MediaInfo;

    .line 719
    .line 720
    if-eqz v7, :cond_2d

    .line 721
    .line 722
    new-instance v8, Lbe/n$a;

    .line 723
    .line 724
    invoke-direct {v8, v7}, Lbe/n$a;-><init>(Lcom/google/android/gms/cast/MediaInfo;)V

    .line 725
    .line 726
    .line 727
    invoke-virtual {v8}, Lbe/n$a;->a()Lbe/n;

    .line 728
    .line 729
    .line 730
    move-result-object v7

    .line 731
    invoke-virtual {v7, v4}, Lbe/n;->a0(Lorg/json/JSONObject;)Z

    .line 732
    .line 733
    .line 734
    invoke-virtual {v3, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 735
    .line 736
    .line 737
    goto :goto_12

    .line 738
    :cond_2d
    new-instance v7, Lbe/n;

    .line 739
    .line 740
    invoke-direct {v7, v4}, Lbe/n;-><init>(Lorg/json/JSONObject;)V

    .line 741
    .line 742
    .line 743
    invoke-virtual {v3, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 744
    .line 745
    .line 746
    goto :goto_12

    .line 747
    :goto_13
    add-int/lit8 v5, v5, 0x1

    .line 748
    .line 749
    move/from16 v4, v22

    .line 750
    .line 751
    const/4 v8, 0x0

    .line 752
    goto :goto_11

    .line 753
    :cond_2e
    move/from16 v22, v4

    .line 754
    .line 755
    invoke-virtual {v13}, Ljava/util/ArrayList;->size()I

    .line 756
    .line 757
    .line 758
    move-result v4

    .line 759
    if-eq v4, v2, :cond_2f

    .line 760
    .line 761
    const/4 v2, 0x0

    .line 762
    goto :goto_14

    .line 763
    :cond_2f
    move/from16 v2, v22

    .line 764
    .line 765
    :goto_14
    xor-int/lit8 v2, v2, 0x1

    .line 766
    .line 767
    or-int/2addr v7, v2

    .line 768
    invoke-virtual {v0, v3}, Lbe/p;->d0(Ljava/util/ArrayList;)V

    .line 769
    .line 770
    .line 771
    goto :goto_15

    .line 772
    :cond_30
    move/from16 v22, v4

    .line 773
    .line 774
    const/16 v20, 0x8

    .line 775
    .line 776
    :goto_15
    if-eqz v7, :cond_32

    .line 777
    .line 778
    or-int/lit8 v6, v6, 0x8

    .line 779
    .line 780
    goto :goto_16

    .line 781
    :cond_31
    move/from16 v22, v4

    .line 782
    .line 783
    move v2, v8

    .line 784
    const/16 v20, 0x8

    .line 785
    .line 786
    iput v2, v0, Lbe/p;->c:I

    .line 787
    .line 788
    iput v2, v0, Lbe/p;->x:I

    .line 789
    .line 790
    iput v2, v0, Lbe/p;->y:I

    .line 791
    .line 792
    invoke-virtual {v13}, Ljava/util/ArrayList;->isEmpty()Z

    .line 793
    .line 794
    .line 795
    move-result v3

    .line 796
    if-nez v3, :cond_32

    .line 797
    .line 798
    or-int/lit8 v6, v6, 0x8

    .line 799
    .line 800
    iput v2, v0, Lbe/p;->M:I

    .line 801
    .line 802
    invoke-virtual {v13}, Ljava/util/ArrayList;->clear()V

    .line 803
    .line 804
    .line 805
    invoke-virtual {v14}, Landroid/util/SparseArray;->clear()V

    .line 806
    .line 807
    .line 808
    :cond_32
    :goto_16
    const-string v2, "breakStatus"

    .line 809
    .line 810
    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 811
    .line 812
    .line 813
    move-result-object v2

    .line 814
    sget-object v3, Lbe/c;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 815
    .line 816
    if-nez v2, :cond_34

    .line 817
    .line 818
    :cond_33
    :goto_17
    const/4 v2, 0x0

    .line 819
    goto :goto_18

    .line 820
    :cond_34
    const-string v3, "currentBreakTime"

    .line 821
    .line 822
    invoke-virtual {v2, v3}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 823
    .line 824
    .line 825
    move-result v4

    .line 826
    if-eqz v4, :cond_33

    .line 827
    .line 828
    const-string v4, "currentBreakClipTime"

    .line 829
    .line 830
    invoke-virtual {v2, v4}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 831
    .line 832
    .line 833
    move-result v5

    .line 834
    if-nez v5, :cond_35

    .line 835
    .line 836
    goto :goto_17

    .line 837
    :cond_35
    :try_start_1
    invoke-virtual {v2, v3}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 838
    .line 839
    .line 840
    move-result-wide v7

    .line 841
    sget-object v3, Lge/a;->a:Ljava/util/regex/Pattern;

    .line 842
    .line 843
    const-wide/16 v10, 0x3e8

    .line 844
    .line 845
    mul-long v24, v7, v10

    .line 846
    .line 847
    invoke-virtual {v2, v4}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 848
    .line 849
    .line 850
    move-result-wide v3

    .line 851
    mul-long v26, v3, v10

    .line 852
    .line 853
    const-string v3, "breakId"

    .line 854
    .line 855
    invoke-static {v2, v3}, Lge/a;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 856
    .line 857
    .line 858
    move-result-object v28

    .line 859
    const-string v3, "breakClipId"

    .line 860
    .line 861
    invoke-static {v2, v3}, Lge/a;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 862
    .line 863
    .line 864
    move-result-object v29

    .line 865
    const-string v3, "whenSkippable"

    .line 866
    .line 867
    const-wide/16 v4, -0x1

    .line 868
    .line 869
    invoke-virtual {v2, v3, v4, v5}, Lorg/json/JSONObject;->optLong(Ljava/lang/String;J)J

    .line 870
    .line 871
    .line 872
    move-result-wide v2

    .line 873
    cmp-long v4, v2, v4

    .line 874
    .line 875
    if-eqz v4, :cond_36

    .line 876
    .line 877
    mul-long/2addr v2, v10

    .line 878
    :cond_36
    move-wide/from16 v30, v2

    .line 879
    .line 880
    new-instance v23, Lbe/c;

    .line 881
    .line 882
    invoke-direct/range {v23 .. v31}, Lbe/c;-><init>(JJLjava/lang/String;Ljava/lang/String;J)V
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_1

    .line 883
    .line 884
    .line 885
    move-object/from16 v2, v23

    .line 886
    .line 887
    goto :goto_18

    .line 888
    :catch_1
    const/4 v2, 0x0

    .line 889
    new-array v3, v2, [Ljava/lang/Object;

    .line 890
    .line 891
    sget-object v2, Lbe/c;->f:Lge/b;

    .line 892
    .line 893
    const-string v4, "Error while creating an AdBreakClipInfo from JSON"

    .line 894
    .line 895
    invoke-virtual {v2, v4, v3}, Lge/b;->c(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 896
    .line 897
    .line 898
    goto :goto_17

    .line 899
    :goto_18
    iget-object v3, v0, Lbe/p;->U:Lbe/c;

    .line 900
    .line 901
    if-nez v3, :cond_37

    .line 902
    .line 903
    if-nez v2, :cond_38

    .line 904
    .line 905
    :cond_37
    if-eqz v3, :cond_3b

    .line 906
    .line 907
    invoke-virtual {v3, v2}, Lbe/c;->equals(Ljava/lang/Object;)Z

    .line 908
    .line 909
    .line 910
    move-result v3

    .line 911
    if-nez v3, :cond_3b

    .line 912
    .line 913
    :cond_38
    if-eqz v2, :cond_3a

    .line 914
    .line 915
    iget-object v3, v2, Lbe/c;->c:Ljava/lang/String;

    .line 916
    .line 917
    if-nez v3, :cond_39

    .line 918
    .line 919
    iget-object v3, v2, Lbe/c;->d:Ljava/lang/String;

    .line 920
    .line 921
    if-eqz v3, :cond_3a

    .line 922
    .line 923
    :cond_39
    move/from16 v3, v22

    .line 924
    .line 925
    goto :goto_19

    .line 926
    :cond_3a
    const/4 v3, 0x0

    .line 927
    :goto_19
    iput-boolean v3, v0, Lbe/p;->T:Z

    .line 928
    .line 929
    iput-object v2, v0, Lbe/p;->U:Lbe/c;

    .line 930
    .line 931
    or-int/lit8 v6, v6, 0x20

    .line 932
    .line 933
    :cond_3b
    const-string v2, "videoInfo"

    .line 934
    .line 935
    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 936
    .line 937
    .line 938
    move-result-object v2

    .line 939
    sget-object v3, Lbe/t;->d:Lge/b;

    .line 940
    .line 941
    if-nez v2, :cond_3c

    .line 942
    .line 943
    :goto_1a
    const/4 v5, 0x0

    .line 944
    goto/16 :goto_1f

    .line 945
    .line 946
    :cond_3c
    :try_start_2
    const-string v4, "hdrType"

    .line 947
    .line 948
    invoke-virtual {v2, v4}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 949
    .line 950
    .line 951
    move-result-object v4

    .line 952
    invoke-virtual {v4}, Ljava/lang/String;->hashCode()I

    .line 953
    .line 954
    .line 955
    move-result v5
    :try_end_2
    .catch Lorg/json/JSONException; {:try_start_2 .. :try_end_2} :catch_2

    .line 956
    const/16 v7, 0xc92

    .line 957
    .line 958
    if-eq v5, v7, :cond_40

    .line 959
    .line 960
    const v7, 0x192f6

    .line 961
    .line 962
    .line 963
    if-eq v5, v7, :cond_3f

    .line 964
    .line 965
    const v7, 0x1bc41

    .line 966
    .line 967
    .line 968
    if-eq v5, v7, :cond_3e

    .line 969
    .line 970
    const v7, 0x5e8b395

    .line 971
    .line 972
    .line 973
    if-eq v5, v7, :cond_3d

    .line 974
    .line 975
    goto :goto_1b

    .line 976
    :cond_3d
    const-string v5, "hdr10"

    .line 977
    .line 978
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 979
    .line 980
    .line 981
    move-result v5

    .line 982
    if-eqz v5, :cond_41

    .line 983
    .line 984
    move/from16 v5, v22

    .line 985
    .line 986
    goto :goto_1c

    .line 987
    :cond_3e
    const-string v5, "sdr"

    .line 988
    .line 989
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 990
    .line 991
    .line 992
    move-result v5

    .line 993
    if-eqz v5, :cond_41

    .line 994
    .line 995
    const/4 v5, 0x3

    .line 996
    goto :goto_1c

    .line 997
    :cond_3f
    const-string v5, "hdr"

    .line 998
    .line 999
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1000
    .line 1001
    .line 1002
    move-result v5

    .line 1003
    if-eqz v5, :cond_41

    .line 1004
    .line 1005
    const/4 v5, 0x2

    .line 1006
    goto :goto_1c

    .line 1007
    :cond_40
    const-string v5, "dv"

    .line 1008
    .line 1009
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1010
    .line 1011
    .line 1012
    move-result v5

    .line 1013
    if-eqz v5, :cond_41

    .line 1014
    .line 1015
    const/4 v5, 0x0

    .line 1016
    goto :goto_1c

    .line 1017
    :cond_41
    :goto_1b
    const/4 v5, -0x1

    .line 1018
    :goto_1c
    if-eqz v5, :cond_45

    .line 1019
    .line 1020
    move/from16 v7, v22

    .line 1021
    .line 1022
    if-eq v5, v7, :cond_44

    .line 1023
    .line 1024
    const/4 v7, 0x2

    .line 1025
    if-eq v5, v7, :cond_43

    .line 1026
    .line 1027
    const/4 v7, 0x3

    .line 1028
    if-eq v5, v7, :cond_42

    .line 1029
    .line 1030
    :try_start_3
    const-string v5, "Unknown HDR type: %s"

    .line 1031
    .line 1032
    filled-new-array {v4}, [Ljava/lang/Object;

    .line 1033
    .line 1034
    .line 1035
    move-result-object v4

    .line 1036
    invoke-virtual {v3, v5, v4}, Lge/b;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 1037
    .line 1038
    .line 1039
    const/4 v4, 0x0

    .line 1040
    goto :goto_1d

    .line 1041
    :catch_2
    const/4 v2, 0x0

    .line 1042
    goto :goto_1e

    .line 1043
    :cond_42
    const/4 v4, 0x1

    .line 1044
    goto :goto_1d

    .line 1045
    :cond_43
    const/4 v4, 0x4

    .line 1046
    goto :goto_1d

    .line 1047
    :cond_44
    const/4 v4, 0x2

    .line 1048
    goto :goto_1d

    .line 1049
    :cond_45
    const/4 v4, 0x3

    .line 1050
    :goto_1d
    new-instance v5, Lbe/t;

    .line 1051
    .line 1052
    const-string v7, "width"

    .line 1053
    .line 1054
    invoke-virtual {v2, v7}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 1055
    .line 1056
    .line 1057
    move-result v7

    .line 1058
    const-string v8, "height"

    .line 1059
    .line 1060
    invoke-virtual {v2, v8}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 1061
    .line 1062
    .line 1063
    move-result v2

    .line 1064
    invoke-direct {v5, v7, v2, v4}, Lbe/t;-><init>(III)V
    :try_end_3
    .catch Lorg/json/JSONException; {:try_start_3 .. :try_end_3} :catch_2

    .line 1065
    .line 1066
    .line 1067
    goto :goto_1f

    .line 1068
    :goto_1e
    new-array v4, v2, [Ljava/lang/Object;

    .line 1069
    .line 1070
    const-string v2, "Error while creating a VideoInfo instance from JSON"

    .line 1071
    .line 1072
    invoke-virtual {v3, v2, v4}, Lge/b;->b(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 1073
    .line 1074
    .line 1075
    goto/16 :goto_1a

    .line 1076
    .line 1077
    :goto_1f
    iget-object v2, v0, Lbe/p;->V:Lbe/t;

    .line 1078
    .line 1079
    if-nez v2, :cond_46

    .line 1080
    .line 1081
    if-nez v5, :cond_47

    .line 1082
    .line 1083
    :cond_46
    if-eqz v2, :cond_48

    .line 1084
    .line 1085
    invoke-virtual {v2, v5}, Lbe/t;->equals(Ljava/lang/Object;)Z

    .line 1086
    .line 1087
    .line 1088
    move-result v2

    .line 1089
    if-nez v2, :cond_48

    .line 1090
    .line 1091
    :cond_47
    iput-object v5, v0, Lbe/p;->V:Lbe/t;

    .line 1092
    .line 1093
    or-int/lit8 v6, v6, 0x40

    .line 1094
    .line 1095
    :cond_48
    const-string v2, "breakInfo"

    .line 1096
    .line 1097
    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 1098
    .line 1099
    .line 1100
    move-result v3

    .line 1101
    if-eqz v3, :cond_49

    .line 1102
    .line 1103
    iget-object v3, v0, Lbe/p;->a:Lcom/google/android/gms/cast/MediaInfo;

    .line 1104
    .line 1105
    if-eqz v3, :cond_49

    .line 1106
    .line 1107
    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 1108
    .line 1109
    .line 1110
    move-result-object v2

    .line 1111
    invoke-virtual {v3, v2}, Lcom/google/android/gms/cast/MediaInfo;->a0(Lorg/json/JSONObject;)V

    .line 1112
    .line 1113
    .line 1114
    const/16 v21, 0x2

    .line 1115
    .line 1116
    or-int/lit8 v6, v6, 0x2

    .line 1117
    .line 1118
    :cond_49
    const-string v2, "queueData"

    .line 1119
    .line 1120
    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 1121
    .line 1122
    .line 1123
    move-result v3

    .line 1124
    if-eqz v3, :cond_5a

    .line 1125
    .line 1126
    new-instance v3, Lbe/m;

    .line 1127
    .line 1128
    invoke-direct {v3}, Loe/a;-><init>()V

    .line 1129
    .line 1130
    .line 1131
    invoke-virtual {v3}, Lbe/m;->b0()V

    .line 1132
    .line 1133
    .line 1134
    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 1135
    .line 1136
    .line 1137
    move-result-object v2

    .line 1138
    invoke-virtual {v3}, Lbe/m;->b0()V

    .line 1139
    .line 1140
    .line 1141
    if-nez v2, :cond_4a

    .line 1142
    .line 1143
    goto/16 :goto_2b

    .line 1144
    .line 1145
    :cond_4a
    const-string v4, "id"

    .line 1146
    .line 1147
    invoke-static {v2, v4}, Lge/a;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 1148
    .line 1149
    .line 1150
    move-result-object v4

    .line 1151
    iput-object v4, v3, Lbe/m;->a:Ljava/lang/String;

    .line 1152
    .line 1153
    const-string v4, "entity"

    .line 1154
    .line 1155
    invoke-static {v2, v4}, Lge/a;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 1156
    .line 1157
    .line 1158
    move-result-object v4

    .line 1159
    iput-object v4, v3, Lbe/m;->b:Ljava/lang/String;

    .line 1160
    .line 1161
    const-string v4, "queueType"

    .line 1162
    .line 1163
    invoke-virtual {v2, v4}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 1164
    .line 1165
    .line 1166
    move-result-object v4

    .line 1167
    invoke-virtual {v4}, Ljava/lang/String;->hashCode()I

    .line 1168
    .line 1169
    .line 1170
    move-result v5

    .line 1171
    const/4 v7, 0x6

    .line 1172
    const/4 v8, 0x7

    .line 1173
    sparse-switch v5, :sswitch_data_0

    .line 1174
    .line 1175
    .line 1176
    goto :goto_20

    .line 1177
    :sswitch_0
    const-string v5, "LIVE_TV"

    .line 1178
    .line 1179
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1180
    .line 1181
    .line 1182
    move-result v4

    .line 1183
    if-eqz v4, :cond_4b

    .line 1184
    .line 1185
    move v4, v8

    .line 1186
    goto :goto_21

    .line 1187
    :sswitch_1
    const-string v5, "VIDEO_PLAYLIST"

    .line 1188
    .line 1189
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1190
    .line 1191
    .line 1192
    move-result v4

    .line 1193
    if-eqz v4, :cond_4b

    .line 1194
    .line 1195
    move v4, v7

    .line 1196
    goto :goto_21

    .line 1197
    :sswitch_2
    const-string v5, "MOVIE"

    .line 1198
    .line 1199
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1200
    .line 1201
    .line 1202
    move-result v4

    .line 1203
    if-eqz v4, :cond_4b

    .line 1204
    .line 1205
    move/from16 v4, v20

    .line 1206
    .line 1207
    goto :goto_21

    .line 1208
    :sswitch_3
    const-string v5, "ALBUM"

    .line 1209
    .line 1210
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1211
    .line 1212
    .line 1213
    move-result v4

    .line 1214
    if-eqz v4, :cond_4b

    .line 1215
    .line 1216
    const/4 v4, 0x0

    .line 1217
    goto :goto_21

    .line 1218
    :sswitch_4
    const-string v5, "TV_SERIES"

    .line 1219
    .line 1220
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1221
    .line 1222
    .line 1223
    move-result v4

    .line 1224
    if-eqz v4, :cond_4b

    .line 1225
    .line 1226
    const/4 v4, 0x5

    .line 1227
    goto :goto_21

    .line 1228
    :sswitch_5
    const-string v5, "AUDIOBOOK"

    .line 1229
    .line 1230
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1231
    .line 1232
    .line 1233
    move-result v4

    .line 1234
    if-eqz v4, :cond_4b

    .line 1235
    .line 1236
    const/4 v4, 0x2

    .line 1237
    goto :goto_21

    .line 1238
    :sswitch_6
    const-string v5, "PLAYLIST"

    .line 1239
    .line 1240
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1241
    .line 1242
    .line 1243
    move-result v4

    .line 1244
    if-eqz v4, :cond_4b

    .line 1245
    .line 1246
    const/4 v4, 0x1

    .line 1247
    goto :goto_21

    .line 1248
    :sswitch_7
    const-string v5, "RADIO_STATION"

    .line 1249
    .line 1250
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1251
    .line 1252
    .line 1253
    move-result v4

    .line 1254
    if-eqz v4, :cond_4b

    .line 1255
    .line 1256
    const/4 v4, 0x3

    .line 1257
    goto :goto_21

    .line 1258
    :sswitch_8
    const-string v5, "PODCAST_SERIES"

    .line 1259
    .line 1260
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1261
    .line 1262
    .line 1263
    move-result v4

    .line 1264
    if-eqz v4, :cond_4b

    .line 1265
    .line 1266
    const/4 v4, 0x4

    .line 1267
    goto :goto_21

    .line 1268
    :cond_4b
    :goto_20
    const/4 v4, -0x1

    .line 1269
    :goto_21
    packed-switch v4, :pswitch_data_0

    .line 1270
    .line 1271
    .line 1272
    goto :goto_24

    .line 1273
    :pswitch_0
    const/16 v4, 0x9

    .line 1274
    .line 1275
    :goto_22
    iput v4, v3, Lbe/m;->c:I

    .line 1276
    .line 1277
    goto :goto_24

    .line 1278
    :pswitch_1
    move/from16 v4, v20

    .line 1279
    .line 1280
    goto :goto_22

    .line 1281
    :pswitch_2
    iput v8, v3, Lbe/m;->c:I

    .line 1282
    .line 1283
    goto :goto_24

    .line 1284
    :goto_23
    :pswitch_3
    iput v7, v3, Lbe/m;->c:I

    .line 1285
    .line 1286
    goto :goto_24

    .line 1287
    :pswitch_4
    const/4 v4, 0x5

    .line 1288
    goto :goto_22

    .line 1289
    :pswitch_5
    const/4 v4, 0x4

    .line 1290
    goto :goto_22

    .line 1291
    :pswitch_6
    const/4 v7, 0x3

    .line 1292
    goto :goto_23

    .line 1293
    :pswitch_7
    const/4 v7, 0x2

    .line 1294
    goto :goto_23

    .line 1295
    :pswitch_8
    const/4 v7, 0x1

    .line 1296
    goto :goto_23

    .line 1297
    :goto_24
    const-string v4, "name"

    .line 1298
    .line 1299
    invoke-static {v2, v4}, Lge/a;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 1300
    .line 1301
    .line 1302
    move-result-object v4

    .line 1303
    iput-object v4, v3, Lbe/m;->d:Ljava/lang/String;

    .line 1304
    .line 1305
    const-string v4, "containerMetadata"

    .line 1306
    .line 1307
    invoke-virtual {v2, v4}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 1308
    .line 1309
    .line 1310
    move-result v5

    .line 1311
    if-eqz v5, :cond_4c

    .line 1312
    .line 1313
    invoke-virtual {v2, v4}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 1314
    .line 1315
    .line 1316
    move-result-object v4

    .line 1317
    goto :goto_25

    .line 1318
    :cond_4c
    const/4 v4, 0x0

    .line 1319
    :goto_25
    if-eqz v4, :cond_55

    .line 1320
    .line 1321
    new-instance v5, Lbe/l;

    .line 1322
    .line 1323
    invoke-direct {v5}, Loe/a;-><init>()V

    .line 1324
    .line 1325
    .line 1326
    const/4 v7, 0x0

    .line 1327
    iput v7, v5, Lbe/l;->a:I

    .line 1328
    .line 1329
    const/4 v7, 0x0

    .line 1330
    iput-object v7, v5, Lbe/l;->b:Ljava/lang/String;

    .line 1331
    .line 1332
    iput-object v7, v5, Lbe/l;->c:Ljava/util/ArrayList;

    .line 1333
    .line 1334
    iput-object v7, v5, Lbe/l;->d:Ljava/util/ArrayList;

    .line 1335
    .line 1336
    const-wide/16 v7, 0x0

    .line 1337
    .line 1338
    iput-wide v7, v5, Lbe/l;->e:D

    .line 1339
    .line 1340
    const-string v7, "containerType"

    .line 1341
    .line 1342
    const-string v8, ""

    .line 1343
    .line 1344
    invoke-virtual {v4, v7, v8}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 1345
    .line 1346
    .line 1347
    move-result-object v7

    .line 1348
    invoke-virtual {v7}, Ljava/lang/String;->hashCode()I

    .line 1349
    .line 1350
    .line 1351
    move-result v8

    .line 1352
    const v10, 0x69a7c1

    .line 1353
    .line 1354
    .line 1355
    if-eq v8, v10, :cond_4e

    .line 1356
    .line 1357
    const v10, 0x316473d9

    .line 1358
    .line 1359
    .line 1360
    if-eq v8, v10, :cond_4d

    .line 1361
    .line 1362
    goto :goto_26

    .line 1363
    :cond_4d
    const-string v8, "GENERIC_CONTAINER"

    .line 1364
    .line 1365
    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1366
    .line 1367
    .line 1368
    move-result v7

    .line 1369
    if-eqz v7, :cond_4f

    .line 1370
    .line 1371
    const/4 v7, 0x0

    .line 1372
    goto :goto_27

    .line 1373
    :cond_4e
    const-string v8, "AUDIOBOOK_CONTAINER"

    .line 1374
    .line 1375
    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1376
    .line 1377
    .line 1378
    move-result v7

    .line 1379
    if-eqz v7, :cond_4f

    .line 1380
    .line 1381
    const/4 v7, 0x1

    .line 1382
    goto :goto_27

    .line 1383
    :cond_4f
    :goto_26
    const/4 v7, -0x1

    .line 1384
    :goto_27
    if-eqz v7, :cond_51

    .line 1385
    .line 1386
    const/4 v8, 0x1

    .line 1387
    if-eq v7, v8, :cond_50

    .line 1388
    .line 1389
    goto :goto_28

    .line 1390
    :cond_50
    iput v8, v5, Lbe/l;->a:I

    .line 1391
    .line 1392
    goto :goto_28

    .line 1393
    :cond_51
    const/4 v7, 0x0

    .line 1394
    iput v7, v5, Lbe/l;->a:I

    .line 1395
    .line 1396
    :goto_28
    const-string v7, "title"

    .line 1397
    .line 1398
    invoke-static {v4, v7}, Lge/a;->b(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 1399
    .line 1400
    .line 1401
    move-result-object v7

    .line 1402
    iput-object v7, v5, Lbe/l;->b:Ljava/lang/String;

    .line 1403
    .line 1404
    const-string v7, "sections"

    .line 1405
    .line 1406
    invoke-virtual {v4, v7}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 1407
    .line 1408
    .line 1409
    move-result-object v7

    .line 1410
    if-eqz v7, :cond_53

    .line 1411
    .line 1412
    new-instance v8, Ljava/util/ArrayList;

    .line 1413
    .line 1414
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 1415
    .line 1416
    .line 1417
    iput-object v8, v5, Lbe/l;->c:Ljava/util/ArrayList;

    .line 1418
    .line 1419
    const/4 v10, 0x0

    .line 1420
    :goto_29
    invoke-virtual {v7}, Lorg/json/JSONArray;->length()I

    .line 1421
    .line 1422
    .line 1423
    move-result v11

    .line 1424
    if-ge v10, v11, :cond_53

    .line 1425
    .line 1426
    invoke-virtual {v7, v10}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    .line 1427
    .line 1428
    .line 1429
    move-result-object v11

    .line 1430
    if-eqz v11, :cond_52

    .line 1431
    .line 1432
    new-instance v12, Lbe/k;

    .line 1433
    .line 1434
    invoke-direct {v12}, Lbe/k;-><init>()V

    .line 1435
    .line 1436
    .line 1437
    invoke-virtual {v12, v11}, Lbe/k;->f0(Lorg/json/JSONObject;)V

    .line 1438
    .line 1439
    .line 1440
    invoke-virtual {v8, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1441
    .line 1442
    .line 1443
    :cond_52
    const/16 v22, 0x1

    .line 1444
    .line 1445
    add-int/lit8 v10, v10, 0x1

    .line 1446
    .line 1447
    goto :goto_29

    .line 1448
    :cond_53
    const-string v7, "containerImages"

    .line 1449
    .line 1450
    invoke-virtual {v4, v7}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 1451
    .line 1452
    .line 1453
    move-result-object v7

    .line 1454
    if-eqz v7, :cond_54

    .line 1455
    .line 1456
    new-instance v8, Ljava/util/ArrayList;

    .line 1457
    .line 1458
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 1459
    .line 1460
    .line 1461
    iput-object v8, v5, Lbe/l;->d:Ljava/util/ArrayList;

    .line 1462
    .line 1463
    invoke-static {v8, v7}, Lhe/a;->a(Ljava/util/ArrayList;Lorg/json/JSONArray;)V

    .line 1464
    .line 1465
    .line 1466
    :cond_54
    iget-wide v7, v5, Lbe/l;->e:D

    .line 1467
    .line 1468
    const-string v10, "containerDuration"

    .line 1469
    .line 1470
    invoke-virtual {v4, v10, v7, v8}, Lorg/json/JSONObject;->optDouble(Ljava/lang/String;D)D

    .line 1471
    .line 1472
    .line 1473
    move-result-wide v7

    .line 1474
    iput-wide v7, v5, Lbe/l;->e:D

    .line 1475
    .line 1476
    new-instance v4, Lbe/l;

    .line 1477
    .line 1478
    invoke-direct {v4}, Loe/a;-><init>()V

    .line 1479
    .line 1480
    .line 1481
    iget v7, v5, Lbe/l;->a:I

    .line 1482
    .line 1483
    iput v7, v4, Lbe/l;->a:I

    .line 1484
    .line 1485
    iget-object v7, v5, Lbe/l;->b:Ljava/lang/String;

    .line 1486
    .line 1487
    iput-object v7, v4, Lbe/l;->b:Ljava/lang/String;

    .line 1488
    .line 1489
    iget-object v7, v5, Lbe/l;->c:Ljava/util/ArrayList;

    .line 1490
    .line 1491
    iput-object v7, v4, Lbe/l;->c:Ljava/util/ArrayList;

    .line 1492
    .line 1493
    iget-object v7, v5, Lbe/l;->d:Ljava/util/ArrayList;

    .line 1494
    .line 1495
    iput-object v7, v4, Lbe/l;->d:Ljava/util/ArrayList;

    .line 1496
    .line 1497
    iget-wide v7, v5, Lbe/l;->e:D

    .line 1498
    .line 1499
    iput-wide v7, v4, Lbe/l;->e:D

    .line 1500
    .line 1501
    iput-object v4, v3, Lbe/m;->e:Lbe/l;

    .line 1502
    .line 1503
    :cond_55
    invoke-virtual {v2, v9}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 1504
    .line 1505
    .line 1506
    move-result-object v4

    .line 1507
    invoke-static {v4}, LE0/x;->p(Ljava/lang/String;)Ljava/lang/Integer;

    .line 1508
    .line 1509
    .line 1510
    move-result-object v4

    .line 1511
    if-eqz v4, :cond_56

    .line 1512
    .line 1513
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 1514
    .line 1515
    .line 1516
    move-result v4

    .line 1517
    iput v4, v3, Lbe/m;->f:I

    .line 1518
    .line 1519
    :cond_56
    invoke-virtual {v2, v15}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 1520
    .line 1521
    .line 1522
    move-result-object v4

    .line 1523
    if-eqz v4, :cond_58

    .line 1524
    .line 1525
    new-instance v5, Ljava/util/ArrayList;

    .line 1526
    .line 1527
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 1528
    .line 1529
    .line 1530
    iput-object v5, v3, Lbe/m;->g:Ljava/util/ArrayList;

    .line 1531
    .line 1532
    const/4 v7, 0x0

    .line 1533
    :goto_2a
    invoke-virtual {v4}, Lorg/json/JSONArray;->length()I

    .line 1534
    .line 1535
    .line 1536
    move-result v8

    .line 1537
    if-ge v7, v8, :cond_58

    .line 1538
    .line 1539
    invoke-virtual {v4, v7}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    .line 1540
    .line 1541
    .line 1542
    move-result-object v8

    .line 1543
    if-eqz v8, :cond_57

    .line 1544
    .line 1545
    :try_start_4
    new-instance v9, Lbe/n;

    .line 1546
    .line 1547
    invoke-direct {v9, v8}, Lbe/n;-><init>(Lorg/json/JSONObject;)V

    .line 1548
    .line 1549
    .line 1550
    invoke-virtual {v5, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_4
    .catch Lorg/json/JSONException; {:try_start_4 .. :try_end_4} :catch_3

    .line 1551
    .line 1552
    .line 1553
    :catch_3
    :cond_57
    const/16 v22, 0x1

    .line 1554
    .line 1555
    add-int/lit8 v7, v7, 0x1

    .line 1556
    .line 1557
    goto :goto_2a

    .line 1558
    :cond_58
    iget v4, v3, Lbe/m;->h:I

    .line 1559
    .line 1560
    const-string v5, "startIndex"

    .line 1561
    .line 1562
    invoke-virtual {v2, v5, v4}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 1563
    .line 1564
    .line 1565
    move-result v4

    .line 1566
    iput v4, v3, Lbe/m;->h:I

    .line 1567
    .line 1568
    const-string v4, "startTime"

    .line 1569
    .line 1570
    invoke-virtual {v2, v4}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 1571
    .line 1572
    .line 1573
    move-result v5

    .line 1574
    if-eqz v5, :cond_59

    .line 1575
    .line 1576
    iget-wide v7, v3, Lbe/m;->j:J

    .line 1577
    .line 1578
    long-to-double v7, v7

    .line 1579
    invoke-virtual {v2, v4, v7, v8}, Lorg/json/JSONObject;->optDouble(Ljava/lang/String;D)D

    .line 1580
    .line 1581
    .line 1582
    move-result-wide v4

    .line 1583
    mul-double v4, v4, v16

    .line 1584
    .line 1585
    double-to-long v4, v4

    .line 1586
    iput-wide v4, v3, Lbe/m;->j:J

    .line 1587
    .line 1588
    :cond_59
    const-string v4, "shuffle"

    .line 1589
    .line 1590
    invoke-virtual {v2, v4}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;)Z

    .line 1591
    .line 1592
    .line 1593
    move-result v2

    .line 1594
    iput-boolean v2, v3, Lbe/m;->k:Z

    .line 1595
    .line 1596
    :goto_2b
    new-instance v2, Lbe/m;

    .line 1597
    .line 1598
    invoke-direct {v2}, Loe/a;-><init>()V

    .line 1599
    .line 1600
    .line 1601
    iget-object v4, v3, Lbe/m;->a:Ljava/lang/String;

    .line 1602
    .line 1603
    iput-object v4, v2, Lbe/m;->a:Ljava/lang/String;

    .line 1604
    .line 1605
    iget-object v4, v3, Lbe/m;->b:Ljava/lang/String;

    .line 1606
    .line 1607
    iput-object v4, v2, Lbe/m;->b:Ljava/lang/String;

    .line 1608
    .line 1609
    iget v4, v3, Lbe/m;->c:I

    .line 1610
    .line 1611
    iput v4, v2, Lbe/m;->c:I

    .line 1612
    .line 1613
    iget-object v4, v3, Lbe/m;->d:Ljava/lang/String;

    .line 1614
    .line 1615
    iput-object v4, v2, Lbe/m;->d:Ljava/lang/String;

    .line 1616
    .line 1617
    iget-object v4, v3, Lbe/m;->e:Lbe/l;

    .line 1618
    .line 1619
    iput-object v4, v2, Lbe/m;->e:Lbe/l;

    .line 1620
    .line 1621
    iget v4, v3, Lbe/m;->f:I

    .line 1622
    .line 1623
    iput v4, v2, Lbe/m;->f:I

    .line 1624
    .line 1625
    iget-object v4, v3, Lbe/m;->g:Ljava/util/ArrayList;

    .line 1626
    .line 1627
    iput-object v4, v2, Lbe/m;->g:Ljava/util/ArrayList;

    .line 1628
    .line 1629
    iget v4, v3, Lbe/m;->h:I

    .line 1630
    .line 1631
    iput v4, v2, Lbe/m;->h:I

    .line 1632
    .line 1633
    iget-wide v4, v3, Lbe/m;->j:J

    .line 1634
    .line 1635
    iput-wide v4, v2, Lbe/m;->j:J

    .line 1636
    .line 1637
    iget-boolean v3, v3, Lbe/m;->k:Z

    .line 1638
    .line 1639
    iput-boolean v3, v2, Lbe/m;->k:Z

    .line 1640
    .line 1641
    iput-object v2, v0, Lbe/p;->X:Lbe/m;

    .line 1642
    .line 1643
    iget-boolean v2, v0, Lbe/p;->Y:Z

    .line 1644
    .line 1645
    if-eq v2, v3, :cond_5a

    .line 1646
    .line 1647
    iput-boolean v3, v0, Lbe/p;->Y:Z

    .line 1648
    .line 1649
    const/16 v20, 0x8

    .line 1650
    .line 1651
    or-int/lit8 v6, v6, 0x8

    .line 1652
    .line 1653
    :cond_5a
    const-string v2, "liveSeekableRange"

    .line 1654
    .line 1655
    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 1656
    .line 1657
    .line 1658
    move-result v3

    .line 1659
    if-eqz v3, :cond_5e

    .line 1660
    .line 1661
    const/16 v21, 0x2

    .line 1662
    .line 1663
    or-int/lit8 v3, v6, 0x2

    .line 1664
    .line 1665
    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 1666
    .line 1667
    .line 1668
    move-result-object v1

    .line 1669
    sget-object v2, Lbe/i;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1670
    .line 1671
    if-nez v1, :cond_5c

    .line 1672
    .line 1673
    :cond_5b
    :goto_2c
    const/4 v12, 0x0

    .line 1674
    goto :goto_2d

    .line 1675
    :cond_5c
    const-string v2, "start"

    .line 1676
    .line 1677
    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 1678
    .line 1679
    .line 1680
    move-result v4

    .line 1681
    if-eqz v4, :cond_5b

    .line 1682
    .line 1683
    const-string v4, "end"

    .line 1684
    .line 1685
    invoke-virtual {v1, v4}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 1686
    .line 1687
    .line 1688
    move-result v5

    .line 1689
    if-nez v5, :cond_5d

    .line 1690
    .line 1691
    goto :goto_2c

    .line 1692
    :cond_5d
    :try_start_5
    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->getDouble(Ljava/lang/String;)D

    .line 1693
    .line 1694
    .line 1695
    move-result-wide v5

    .line 1696
    sget-object v2, Lge/a;->a:Ljava/util/regex/Pattern;

    .line 1697
    .line 1698
    mul-double v5, v5, v16

    .line 1699
    .line 1700
    double-to-long v8, v5

    .line 1701
    invoke-virtual {v1, v4}, Lorg/json/JSONObject;->getDouble(Ljava/lang/String;)D

    .line 1702
    .line 1703
    .line 1704
    move-result-wide v4

    .line 1705
    mul-double v4, v4, v16

    .line 1706
    .line 1707
    double-to-long v10, v4

    .line 1708
    const-string v2, "isMovingWindow"

    .line 1709
    .line 1710
    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;)Z

    .line 1711
    .line 1712
    .line 1713
    move-result v12

    .line 1714
    const-string v2, "isLiveDone"

    .line 1715
    .line 1716
    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;)Z

    .line 1717
    .line 1718
    .line 1719
    move-result v13

    .line 1720
    new-instance v7, Lbe/i;

    .line 1721
    .line 1722
    invoke-direct/range {v7 .. v13}, Lbe/i;-><init>(JJZZ)V
    :try_end_5
    .catch Lorg/json/JSONException; {:try_start_5 .. :try_end_5} :catch_4

    .line 1723
    .line 1724
    .line 1725
    move-object v12, v7

    .line 1726
    goto :goto_2d

    .line 1727
    :catch_4
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 1728
    .line 1729
    .line 1730
    move-result-object v1

    .line 1731
    const-string v2, "Ignoring Malformed MediaLiveSeekableRange: "

    .line 1732
    .line 1733
    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 1734
    .line 1735
    .line 1736
    move-result-object v1

    .line 1737
    const/4 v2, 0x0

    .line 1738
    new-array v2, v2, [Ljava/lang/Object;

    .line 1739
    .line 1740
    sget-object v4, Lbe/i;->e:Lge/b;

    .line 1741
    .line 1742
    invoke-virtual {v4, v1, v2}, Lge/b;->c(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 1743
    .line 1744
    .line 1745
    goto :goto_2c

    .line 1746
    :goto_2d
    iput-object v12, v0, Lbe/p;->W:Lbe/i;

    .line 1747
    .line 1748
    goto :goto_2e

    .line 1749
    :cond_5e
    iget-object v1, v0, Lbe/p;->W:Lbe/i;

    .line 1750
    .line 1751
    if-eqz v1, :cond_5f

    .line 1752
    .line 1753
    const/16 v21, 0x2

    .line 1754
    .line 1755
    or-int/lit8 v6, v6, 0x2

    .line 1756
    .line 1757
    :cond_5f
    const/4 v7, 0x0

    .line 1758
    iput-object v7, v0, Lbe/p;->W:Lbe/i;

    .line 1759
    .line 1760
    move v3, v6

    .line 1761
    :goto_2e
    return v3

    .line 1762
    nop

    .line 1763
    :sswitch_data_0
    .sparse-switch
        -0x6b79e7ce -> :sswitch_8
        -0x68d6bb50 -> :sswitch_7
        -0x61538e2e -> :sswitch_6
        -0x4ea9f461 -> :sswitch_5
        -0x40e1912c -> :sswitch_4
        0x3b7864f -> :sswitch_3
        0x4624710 -> :sswitch_2
        0x176e3d36 -> :sswitch_1
        0x35c80eb5 -> :sswitch_0
    .end sparse-switch

    .line 1764
    .line 1765
    .line 1766
    .line 1767
    .line 1768
    .line 1769
    .line 1770
    .line 1771
    .line 1772
    .line 1773
    .line 1774
    .line 1775
    .line 1776
    .line 1777
    .line 1778
    .line 1779
    .line 1780
    .line 1781
    .line 1782
    .line 1783
    .line 1784
    .line 1785
    .line 1786
    .line 1787
    .line 1788
    .line 1789
    .line 1790
    .line 1791
    .line 1792
    .line 1793
    .line 1794
    .line 1795
    .line 1796
    .line 1797
    .line 1798
    .line 1799
    .line 1800
    .line 1801
    :pswitch_data_0
    .packed-switch 0x0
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

.method public final d0(Ljava/util/ArrayList;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lbe/p;->Q:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lbe/p;->Z:Landroid/util/SparseArray;

    .line 7
    .line 8
    invoke-virtual {p0}, Landroid/util/SparseArray;->clear()V

    .line 9
    .line 10
    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    if-ge v1, v2, :cond_0

    .line 19
    .line 20
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    check-cast v2, Lbe/n;

    .line 25
    .line 26
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    iget v2, v2, Lbe/n;->b:I

    .line 30
    .line 31
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    invoke-virtual {p0, v2, v3}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    add-int/lit8 v1, v1, 0x1

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    return-void
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    goto/16 :goto_2

    .line 5
    .line 6
    :cond_0
    instance-of v1, p1, Lbe/p;

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    if-nez v1, :cond_1

    .line 10
    .line 11
    goto/16 :goto_3

    .line 12
    .line 13
    :cond_1
    check-cast p1, Lbe/p;

    .line 14
    .line 15
    iget-object v1, p0, Lbe/p;->L:Lorg/json/JSONObject;

    .line 16
    .line 17
    if-eqz v1, :cond_2

    .line 18
    .line 19
    move v1, v2

    .line 20
    goto :goto_0

    .line 21
    :cond_2
    move v1, v0

    .line 22
    :goto_0
    iget-object v3, p1, Lbe/p;->L:Lorg/json/JSONObject;

    .line 23
    .line 24
    if-eqz v3, :cond_3

    .line 25
    .line 26
    move v3, v2

    .line 27
    goto :goto_1

    .line 28
    :cond_3
    move v3, v0

    .line 29
    :goto_1
    if-eq v1, v3, :cond_4

    .line 30
    .line 31
    goto/16 :goto_3

    .line 32
    .line 33
    :cond_4
    iget-wide v3, p0, Lbe/p;->b:J

    .line 34
    .line 35
    iget-wide v5, p1, Lbe/p;->b:J

    .line 36
    .line 37
    cmp-long v1, v3, v5

    .line 38
    .line 39
    if-nez v1, :cond_6

    .line 40
    .line 41
    iget v1, p0, Lbe/p;->c:I

    .line 42
    .line 43
    iget v3, p1, Lbe/p;->c:I

    .line 44
    .line 45
    if-ne v1, v3, :cond_6

    .line 46
    .line 47
    iget-wide v3, p0, Lbe/p;->d:D

    .line 48
    .line 49
    iget-wide v5, p1, Lbe/p;->d:D

    .line 50
    .line 51
    cmpl-double v1, v3, v5

    .line 52
    .line 53
    if-nez v1, :cond_6

    .line 54
    .line 55
    iget v1, p0, Lbe/p;->e:I

    .line 56
    .line 57
    iget v3, p1, Lbe/p;->e:I

    .line 58
    .line 59
    if-ne v1, v3, :cond_6

    .line 60
    .line 61
    iget v1, p0, Lbe/p;->f:I

    .line 62
    .line 63
    iget v3, p1, Lbe/p;->f:I

    .line 64
    .line 65
    if-ne v1, v3, :cond_6

    .line 66
    .line 67
    iget-wide v3, p0, Lbe/p;->g:J

    .line 68
    .line 69
    iget-wide v5, p1, Lbe/p;->g:J

    .line 70
    .line 71
    cmp-long v1, v3, v5

    .line 72
    .line 73
    if-nez v1, :cond_6

    .line 74
    .line 75
    iget-wide v3, p0, Lbe/p;->j:D

    .line 76
    .line 77
    iget-wide v5, p1, Lbe/p;->j:D

    .line 78
    .line 79
    cmpl-double v1, v3, v5

    .line 80
    .line 81
    if-nez v1, :cond_6

    .line 82
    .line 83
    iget-boolean v1, p0, Lbe/p;->k:Z

    .line 84
    .line 85
    iget-boolean v3, p1, Lbe/p;->k:Z

    .line 86
    .line 87
    if-ne v1, v3, :cond_6

    .line 88
    .line 89
    iget v1, p0, Lbe/p;->x:I

    .line 90
    .line 91
    iget v3, p1, Lbe/p;->x:I

    .line 92
    .line 93
    if-ne v1, v3, :cond_6

    .line 94
    .line 95
    iget v1, p0, Lbe/p;->y:I

    .line 96
    .line 97
    iget v3, p1, Lbe/p;->y:I

    .line 98
    .line 99
    if-ne v1, v3, :cond_6

    .line 100
    .line 101
    iget v1, p0, Lbe/p;->M:I

    .line 102
    .line 103
    iget v3, p1, Lbe/p;->M:I

    .line 104
    .line 105
    if-ne v1, v3, :cond_6

    .line 106
    .line 107
    iget-object v1, p0, Lbe/p;->l:[J

    .line 108
    .line 109
    iget-object v3, p1, Lbe/p;->l:[J

    .line 110
    .line 111
    invoke-static {v1, v3}, Ljava/util/Arrays;->equals([J[J)Z

    .line 112
    .line 113
    .line 114
    move-result v1

    .line 115
    if-eqz v1, :cond_6

    .line 116
    .line 117
    iget-wide v3, p0, Lbe/p;->h:J

    .line 118
    .line 119
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 120
    .line 121
    .line 122
    move-result-object v1

    .line 123
    iget-wide v3, p1, Lbe/p;->h:J

    .line 124
    .line 125
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 126
    .line 127
    .line 128
    move-result-object v3

    .line 129
    invoke-static {v1, v3}, Lge/a;->d(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 130
    .line 131
    .line 132
    move-result v1

    .line 133
    if-eqz v1, :cond_6

    .line 134
    .line 135
    iget-object v1, p0, Lbe/p;->Q:Ljava/util/ArrayList;

    .line 136
    .line 137
    iget-object v3, p1, Lbe/p;->Q:Ljava/util/ArrayList;

    .line 138
    .line 139
    invoke-static {v1, v3}, Lge/a;->d(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 140
    .line 141
    .line 142
    move-result v1

    .line 143
    if-eqz v1, :cond_6

    .line 144
    .line 145
    iget-object v1, p0, Lbe/p;->a:Lcom/google/android/gms/cast/MediaInfo;

    .line 146
    .line 147
    iget-object v3, p1, Lbe/p;->a:Lcom/google/android/gms/cast/MediaInfo;

    .line 148
    .line 149
    invoke-static {v1, v3}, Lge/a;->d(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 150
    .line 151
    .line 152
    move-result v1

    .line 153
    if-eqz v1, :cond_6

    .line 154
    .line 155
    iget-object v1, p0, Lbe/p;->L:Lorg/json/JSONObject;

    .line 156
    .line 157
    if-eqz v1, :cond_5

    .line 158
    .line 159
    iget-object v3, p1, Lbe/p;->L:Lorg/json/JSONObject;

    .line 160
    .line 161
    if-eqz v3, :cond_5

    .line 162
    .line 163
    invoke-static {v1, v3}, Lse/d;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 164
    .line 165
    .line 166
    move-result v1

    .line 167
    if-eqz v1, :cond_6

    .line 168
    .line 169
    :cond_5
    iget-boolean v1, p0, Lbe/p;->T:Z

    .line 170
    .line 171
    iget-boolean v3, p1, Lbe/p;->T:Z

    .line 172
    .line 173
    if-ne v1, v3, :cond_6

    .line 174
    .line 175
    iget-object v1, p0, Lbe/p;->U:Lbe/c;

    .line 176
    .line 177
    iget-object v3, p1, Lbe/p;->U:Lbe/c;

    .line 178
    .line 179
    invoke-static {v1, v3}, Lge/a;->d(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 180
    .line 181
    .line 182
    move-result v1

    .line 183
    if-eqz v1, :cond_6

    .line 184
    .line 185
    iget-object v1, p0, Lbe/p;->V:Lbe/t;

    .line 186
    .line 187
    iget-object v3, p1, Lbe/p;->V:Lbe/t;

    .line 188
    .line 189
    invoke-static {v1, v3}, Lge/a;->d(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 190
    .line 191
    .line 192
    move-result v1

    .line 193
    if-eqz v1, :cond_6

    .line 194
    .line 195
    iget-object v1, p0, Lbe/p;->W:Lbe/i;

    .line 196
    .line 197
    iget-object v3, p1, Lbe/p;->W:Lbe/i;

    .line 198
    .line 199
    invoke-static {v1, v3}, Lge/a;->d(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 200
    .line 201
    .line 202
    move-result v1

    .line 203
    if-eqz v1, :cond_6

    .line 204
    .line 205
    iget-object v1, p0, Lbe/p;->X:Lbe/m;

    .line 206
    .line 207
    iget-object v3, p1, Lbe/p;->X:Lbe/m;

    .line 208
    .line 209
    invoke-static {v1, v3}, Lne/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 210
    .line 211
    .line 212
    move-result v1

    .line 213
    if-eqz v1, :cond_6

    .line 214
    .line 215
    iget-boolean p0, p0, Lbe/p;->Y:Z

    .line 216
    .line 217
    iget-boolean p1, p1, Lbe/p;->Y:Z

    .line 218
    .line 219
    if-ne p0, p1, :cond_6

    .line 220
    .line 221
    :goto_2
    return v0

    .line 222
    :cond_6
    :goto_3
    return v2
.end method

.method public final hashCode()I
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lbe/p;->a:Lcom/google/android/gms/cast/MediaInfo;

    .line 4
    .line 5
    iget-wide v2, v0, Lbe/p;->b:J

    .line 6
    .line 7
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    iget v3, v0, Lbe/p;->c:I

    .line 12
    .line 13
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    iget-wide v4, v0, Lbe/p;->d:D

    .line 18
    .line 19
    invoke-static {v4, v5}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 20
    .line 21
    .line 22
    move-result-object v4

    .line 23
    iget v5, v0, Lbe/p;->e:I

    .line 24
    .line 25
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 26
    .line 27
    .line 28
    move-result-object v5

    .line 29
    iget v6, v0, Lbe/p;->f:I

    .line 30
    .line 31
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 32
    .line 33
    .line 34
    move-result-object v6

    .line 35
    iget-wide v7, v0, Lbe/p;->g:J

    .line 36
    .line 37
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 38
    .line 39
    .line 40
    move-result-object v7

    .line 41
    iget-wide v8, v0, Lbe/p;->h:J

    .line 42
    .line 43
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 44
    .line 45
    .line 46
    move-result-object v8

    .line 47
    iget-wide v9, v0, Lbe/p;->j:D

    .line 48
    .line 49
    invoke-static {v9, v10}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 50
    .line 51
    .line 52
    move-result-object v9

    .line 53
    iget-boolean v10, v0, Lbe/p;->k:Z

    .line 54
    .line 55
    invoke-static {v10}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 56
    .line 57
    .line 58
    move-result-object v10

    .line 59
    iget-object v11, v0, Lbe/p;->l:[J

    .line 60
    .line 61
    invoke-static {v11}, Ljava/util/Arrays;->hashCode([J)I

    .line 62
    .line 63
    .line 64
    move-result v11

    .line 65
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 66
    .line 67
    .line 68
    move-result-object v11

    .line 69
    iget v12, v0, Lbe/p;->x:I

    .line 70
    .line 71
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 72
    .line 73
    .line 74
    move-result-object v12

    .line 75
    iget v13, v0, Lbe/p;->y:I

    .line 76
    .line 77
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 78
    .line 79
    .line 80
    move-result-object v13

    .line 81
    iget-object v14, v0, Lbe/p;->L:Lorg/json/JSONObject;

    .line 82
    .line 83
    invoke-static {v14}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v14

    .line 87
    iget v15, v0, Lbe/p;->M:I

    .line 88
    .line 89
    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 90
    .line 91
    .line 92
    move-result-object v15

    .line 93
    move-object/from16 v16, v1

    .line 94
    .line 95
    iget-object v1, v0, Lbe/p;->Q:Ljava/util/ArrayList;

    .line 96
    .line 97
    move-object/from16 v17, v1

    .line 98
    .line 99
    iget-boolean v1, v0, Lbe/p;->T:Z

    .line 100
    .line 101
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    move-object/from16 v18, v1

    .line 106
    .line 107
    iget-object v1, v0, Lbe/p;->U:Lbe/c;

    .line 108
    .line 109
    move-object/from16 v19, v1

    .line 110
    .line 111
    iget-object v1, v0, Lbe/p;->V:Lbe/t;

    .line 112
    .line 113
    move-object/from16 v20, v1

    .line 114
    .line 115
    iget-object v1, v0, Lbe/p;->W:Lbe/i;

    .line 116
    .line 117
    iget-object v0, v0, Lbe/p;->X:Lbe/m;

    .line 118
    .line 119
    move-object/from16 v21, v20

    .line 120
    .line 121
    move-object/from16 v20, v1

    .line 122
    .line 123
    move-object/from16 v1, v16

    .line 124
    .line 125
    move-object/from16 v16, v17

    .line 126
    .line 127
    move-object/from16 v17, v18

    .line 128
    .line 129
    move-object/from16 v18, v19

    .line 130
    .line 131
    move-object/from16 v19, v21

    .line 132
    .line 133
    move-object/from16 v21, v0

    .line 134
    .line 135
    filled-new-array/range {v1 .. v21}, [Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    invoke-static {v0}, Ljava/util/Arrays;->hashCode([Ljava/lang/Object;)I

    .line 140
    .line 141
    .line 142
    move-result v0

    .line 143
    return v0
.end method

.method public final writeToParcel(Landroid/os/Parcel;I)V
    .locals 7

    .line 1
    iget-object v0, p0, Lbe/p;->L:Lorg/json/JSONObject;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    invoke-virtual {v0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    :goto_0
    iput-object v0, p0, Lbe/p;->H:Ljava/lang/String;

    .line 12
    .line 13
    const/16 v0, 0x4f45

    .line 14
    .line 15
    invoke-static {p1, v0}, Lcom/google/android/gms/internal/measurement/h0;->x(Landroid/os/Parcel;I)I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    iget-object v1, p0, Lbe/p;->a:Lcom/google/android/gms/cast/MediaInfo;

    .line 20
    .line 21
    const/4 v2, 0x2

    .line 22
    invoke-static {p1, v2, v1, p2}, Lcom/google/android/gms/internal/measurement/h0;->r(Landroid/os/Parcel;ILandroid/os/Parcelable;I)V

    .line 23
    .line 24
    .line 25
    iget-wide v1, p0, Lbe/p;->b:J

    .line 26
    .line 27
    const/4 v3, 0x3

    .line 28
    const/16 v4, 0x8

    .line 29
    .line 30
    invoke-static {p1, v3, v4}, Lcom/google/android/gms/internal/measurement/h0;->w(Landroid/os/Parcel;II)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1, v1, v2}, Landroid/os/Parcel;->writeLong(J)V

    .line 34
    .line 35
    .line 36
    iget v1, p0, Lbe/p;->c:I

    .line 37
    .line 38
    const/4 v2, 0x4

    .line 39
    invoke-static {p1, v2, v2}, Lcom/google/android/gms/internal/measurement/h0;->w(Landroid/os/Parcel;II)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 43
    .line 44
    .line 45
    iget-wide v5, p0, Lbe/p;->d:D

    .line 46
    .line 47
    const/4 v1, 0x5

    .line 48
    invoke-static {p1, v1, v4}, Lcom/google/android/gms/internal/measurement/h0;->w(Landroid/os/Parcel;II)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p1, v5, v6}, Landroid/os/Parcel;->writeDouble(D)V

    .line 52
    .line 53
    .line 54
    iget v1, p0, Lbe/p;->e:I

    .line 55
    .line 56
    const/4 v3, 0x6

    .line 57
    invoke-static {p1, v3, v2}, Lcom/google/android/gms/internal/measurement/h0;->w(Landroid/os/Parcel;II)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 61
    .line 62
    .line 63
    iget v1, p0, Lbe/p;->f:I

    .line 64
    .line 65
    const/4 v3, 0x7

    .line 66
    invoke-static {p1, v3, v2}, Lcom/google/android/gms/internal/measurement/h0;->w(Landroid/os/Parcel;II)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 70
    .line 71
    .line 72
    iget-wide v5, p0, Lbe/p;->g:J

    .line 73
    .line 74
    invoke-static {p1, v4, v4}, Lcom/google/android/gms/internal/measurement/h0;->w(Landroid/os/Parcel;II)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {p1, v5, v6}, Landroid/os/Parcel;->writeLong(J)V

    .line 78
    .line 79
    .line 80
    iget-wide v5, p0, Lbe/p;->h:J

    .line 81
    .line 82
    const/16 v1, 0x9

    .line 83
    .line 84
    invoke-static {p1, v1, v4}, Lcom/google/android/gms/internal/measurement/h0;->w(Landroid/os/Parcel;II)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p1, v5, v6}, Landroid/os/Parcel;->writeLong(J)V

    .line 88
    .line 89
    .line 90
    iget-wide v5, p0, Lbe/p;->j:D

    .line 91
    .line 92
    const/16 v1, 0xa

    .line 93
    .line 94
    invoke-static {p1, v1, v4}, Lcom/google/android/gms/internal/measurement/h0;->w(Landroid/os/Parcel;II)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {p1, v5, v6}, Landroid/os/Parcel;->writeDouble(D)V

    .line 98
    .line 99
    .line 100
    iget-boolean v1, p0, Lbe/p;->k:Z

    .line 101
    .line 102
    const/16 v3, 0xb

    .line 103
    .line 104
    invoke-static {p1, v3, v2}, Lcom/google/android/gms/internal/measurement/h0;->w(Landroid/os/Parcel;II)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 108
    .line 109
    .line 110
    iget-object v1, p0, Lbe/p;->l:[J

    .line 111
    .line 112
    const/16 v3, 0xc

    .line 113
    .line 114
    invoke-static {p1, v3, v1}, Lcom/google/android/gms/internal/measurement/h0;->q(Landroid/os/Parcel;I[J)V

    .line 115
    .line 116
    .line 117
    iget v1, p0, Lbe/p;->x:I

    .line 118
    .line 119
    const/16 v3, 0xd

    .line 120
    .line 121
    invoke-static {p1, v3, v2}, Lcom/google/android/gms/internal/measurement/h0;->w(Landroid/os/Parcel;II)V

    .line 122
    .line 123
    .line 124
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 125
    .line 126
    .line 127
    iget v1, p0, Lbe/p;->y:I

    .line 128
    .line 129
    const/16 v3, 0xe

    .line 130
    .line 131
    invoke-static {p1, v3, v2}, Lcom/google/android/gms/internal/measurement/h0;->w(Landroid/os/Parcel;II)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 135
    .line 136
    .line 137
    const/16 v1, 0xf

    .line 138
    .line 139
    iget-object v3, p0, Lbe/p;->H:Ljava/lang/String;

    .line 140
    .line 141
    invoke-static {p1, v1, v3}, Lcom/google/android/gms/internal/measurement/h0;->s(Landroid/os/Parcel;ILjava/lang/String;)V

    .line 142
    .line 143
    .line 144
    iget v1, p0, Lbe/p;->M:I

    .line 145
    .line 146
    const/16 v3, 0x10

    .line 147
    .line 148
    invoke-static {p1, v3, v2}, Lcom/google/android/gms/internal/measurement/h0;->w(Landroid/os/Parcel;II)V

    .line 149
    .line 150
    .line 151
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 152
    .line 153
    .line 154
    iget-object v1, p0, Lbe/p;->Q:Ljava/util/ArrayList;

    .line 155
    .line 156
    const/16 v3, 0x11

    .line 157
    .line 158
    invoke-static {p1, v3, v1}, Lcom/google/android/gms/internal/measurement/h0;->v(Landroid/os/Parcel;ILjava/util/List;)V

    .line 159
    .line 160
    .line 161
    iget-boolean v1, p0, Lbe/p;->T:Z

    .line 162
    .line 163
    const/16 v3, 0x12

    .line 164
    .line 165
    invoke-static {p1, v3, v2}, Lcom/google/android/gms/internal/measurement/h0;->w(Landroid/os/Parcel;II)V

    .line 166
    .line 167
    .line 168
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 169
    .line 170
    .line 171
    iget-object v1, p0, Lbe/p;->U:Lbe/c;

    .line 172
    .line 173
    const/16 v2, 0x13

    .line 174
    .line 175
    invoke-static {p1, v2, v1, p2}, Lcom/google/android/gms/internal/measurement/h0;->r(Landroid/os/Parcel;ILandroid/os/Parcelable;I)V

    .line 176
    .line 177
    .line 178
    iget-object v1, p0, Lbe/p;->V:Lbe/t;

    .line 179
    .line 180
    const/16 v2, 0x14

    .line 181
    .line 182
    invoke-static {p1, v2, v1, p2}, Lcom/google/android/gms/internal/measurement/h0;->r(Landroid/os/Parcel;ILandroid/os/Parcelable;I)V

    .line 183
    .line 184
    .line 185
    iget-object v1, p0, Lbe/p;->W:Lbe/i;

    .line 186
    .line 187
    const/16 v2, 0x15

    .line 188
    .line 189
    invoke-static {p1, v2, v1, p2}, Lcom/google/android/gms/internal/measurement/h0;->r(Landroid/os/Parcel;ILandroid/os/Parcelable;I)V

    .line 190
    .line 191
    .line 192
    iget-object p0, p0, Lbe/p;->X:Lbe/m;

    .line 193
    .line 194
    const/16 v1, 0x16

    .line 195
    .line 196
    invoke-static {p1, v1, p0, p2}, Lcom/google/android/gms/internal/measurement/h0;->r(Landroid/os/Parcel;ILandroid/os/Parcelable;I)V

    .line 197
    .line 198
    .line 199
    invoke-static {p1, v0}, Lcom/google/android/gms/internal/measurement/h0;->y(Landroid/os/Parcel;I)V

    .line 200
    .line 201
    .line 202
    return-void
.end method
