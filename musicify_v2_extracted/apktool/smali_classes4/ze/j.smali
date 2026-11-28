.class public final Lze/j;
.super Lze/q;
.source "MusicApp"


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lze/j;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final a:Lze/m;

.field public final b:Lze/o;

.field public final c:[B

.field public final d:Ljava/util/ArrayList;

.field public final e:Ljava/lang/Double;

.field public final f:Ljava/util/ArrayList;

.field public final g:Lze/e;

.field public final h:Ljava/lang/Integer;

.field public final j:Lze/s;

.field public final k:Lze/c;

.field public final l:Lze/d;

.field public final x:Ljava/lang/String;

.field public final y:Landroid/os/ResultReceiver;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lze/I;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lze/j;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Lze/m;Lze/o;[BLjava/util/ArrayList;Ljava/lang/Double;Ljava/util/ArrayList;Lze/e;Ljava/lang/Integer;Lze/s;Ljava/lang/String;Lze/d;Ljava/lang/String;Landroid/os/ResultReceiver;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Loe/a;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p13, p0, Lze/j;->y:Landroid/os/ResultReceiver;

    .line 5
    .line 6
    if-eqz p12, :cond_0

    .line 7
    .line 8
    :try_start_0
    new-instance p1, Lorg/json/JSONObject;

    .line 9
    .line 10
    invoke-direct {p1, p12}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    invoke-static {p1}, Lze/j;->a0(Lorg/json/JSONObject;)Lze/j;

    .line 14
    .line 15
    .line 16
    move-result-object p1
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 17
    iget-object p2, p1, Lze/j;->a:Lze/m;

    .line 18
    .line 19
    iput-object p2, p0, Lze/j;->a:Lze/m;

    .line 20
    .line 21
    iget-object p2, p1, Lze/j;->b:Lze/o;

    .line 22
    .line 23
    iput-object p2, p0, Lze/j;->b:Lze/o;

    .line 24
    .line 25
    iget-object p2, p1, Lze/j;->c:[B

    .line 26
    .line 27
    iput-object p2, p0, Lze/j;->c:[B

    .line 28
    .line 29
    iget-object p2, p1, Lze/j;->d:Ljava/util/ArrayList;

    .line 30
    .line 31
    iput-object p2, p0, Lze/j;->d:Ljava/util/ArrayList;

    .line 32
    .line 33
    iget-object p2, p1, Lze/j;->e:Ljava/lang/Double;

    .line 34
    .line 35
    iput-object p2, p0, Lze/j;->e:Ljava/lang/Double;

    .line 36
    .line 37
    iget-object p2, p1, Lze/j;->f:Ljava/util/ArrayList;

    .line 38
    .line 39
    iput-object p2, p0, Lze/j;->f:Ljava/util/ArrayList;

    .line 40
    .line 41
    iget-object p2, p1, Lze/j;->g:Lze/e;

    .line 42
    .line 43
    iput-object p2, p0, Lze/j;->g:Lze/e;

    .line 44
    .line 45
    iget-object p2, p1, Lze/j;->h:Ljava/lang/Integer;

    .line 46
    .line 47
    iput-object p2, p0, Lze/j;->h:Ljava/lang/Integer;

    .line 48
    .line 49
    iget-object p2, p1, Lze/j;->j:Lze/s;

    .line 50
    .line 51
    iput-object p2, p0, Lze/j;->j:Lze/s;

    .line 52
    .line 53
    iget-object p2, p1, Lze/j;->k:Lze/c;

    .line 54
    .line 55
    iput-object p2, p0, Lze/j;->k:Lze/c;

    .line 56
    .line 57
    iget-object p1, p1, Lze/j;->l:Lze/d;

    .line 58
    .line 59
    iput-object p1, p0, Lze/j;->l:Lze/d;

    .line 60
    .line 61
    iput-object p12, p0, Lze/j;->x:Ljava/lang/String;

    .line 62
    .line 63
    return-void

    .line 64
    :catch_0
    move-exception p0

    .line 65
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 66
    .line 67
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/Throwable;)V

    .line 68
    .line 69
    .line 70
    throw p1

    .line 71
    :cond_0
    invoke-static {p1}, Lne/m;->h(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    iput-object p1, p0, Lze/j;->a:Lze/m;

    .line 75
    .line 76
    invoke-static {p2}, Lne/m;->h(Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    iput-object p2, p0, Lze/j;->b:Lze/o;

    .line 80
    .line 81
    invoke-static {p3}, Lne/m;->h(Ljava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    iput-object p3, p0, Lze/j;->c:[B

    .line 85
    .line 86
    invoke-static {p4}, Lne/m;->h(Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    iput-object p4, p0, Lze/j;->d:Ljava/util/ArrayList;

    .line 90
    .line 91
    iput-object p5, p0, Lze/j;->e:Ljava/lang/Double;

    .line 92
    .line 93
    iput-object p6, p0, Lze/j;->f:Ljava/util/ArrayList;

    .line 94
    .line 95
    iput-object p7, p0, Lze/j;->g:Lze/e;

    .line 96
    .line 97
    iput-object p8, p0, Lze/j;->h:Ljava/lang/Integer;

    .line 98
    .line 99
    iput-object p9, p0, Lze/j;->j:Lze/s;

    .line 100
    .line 101
    const/4 p1, 0x0

    .line 102
    if-eqz p10, :cond_1

    .line 103
    .line 104
    :try_start_1
    invoke-static {p10}, Lze/c;->a(Ljava/lang/String;)Lze/c;

    .line 105
    .line 106
    .line 107
    move-result-object p2

    .line 108
    iput-object p2, p0, Lze/j;->k:Lze/c;
    :try_end_1
    .catch Lze/c$a; {:try_start_1 .. :try_end_1} :catch_1

    .line 109
    .line 110
    goto :goto_0

    .line 111
    :catch_1
    move-exception p0

    .line 112
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 113
    .line 114
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/Throwable;)V

    .line 115
    .line 116
    .line 117
    throw p1

    .line 118
    :cond_1
    iput-object p1, p0, Lze/j;->k:Lze/c;

    .line 119
    .line 120
    :goto_0
    iput-object p11, p0, Lze/j;->l:Lze/d;

    .line 121
    .line 122
    iput-object p1, p0, Lze/j;->x:Ljava/lang/String;

    .line 123
    .line 124
    return-void
.end method

.method public static a0(Lorg/json/JSONObject;)Lze/j;
    .locals 33
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const-string v2, "rp"

    .line 5
    .line 6
    invoke-virtual {v0, v2}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 7
    .line 8
    .line 9
    move-result-object v2

    .line 10
    const-string v3, "id"

    .line 11
    .line 12
    invoke-virtual {v2, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v4

    .line 16
    const-string v5, "name"

    .line 17
    .line 18
    invoke-virtual {v2, v5}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v6

    .line 22
    const-string v7, "icon"

    .line 23
    .line 24
    invoke-virtual {v2, v7}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 25
    .line 26
    .line 27
    move-result v8

    .line 28
    if-eqz v8, :cond_0

    .line 29
    .line 30
    invoke-virtual {v2, v7}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    const/4 v2, 0x0

    .line 36
    :goto_0
    new-instance v11, Lze/m;

    .line 37
    .line 38
    invoke-direct {v11, v4, v6, v2}, Lze/m;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    const-string v2, "user"

    .line 42
    .line 43
    invoke-virtual {v0, v2}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    invoke-virtual {v2, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    invoke-static {v4}, Lcom/apple/android/music/library3/librarypin/j;->d(Ljava/lang/String;)[B

    .line 52
    .line 53
    .line 54
    move-result-object v4

    .line 55
    invoke-virtual {v2, v5}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v5

    .line 59
    const-string v6, "displayName"

    .line 60
    .line 61
    invoke-virtual {v2, v6}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v6

    .line 65
    invoke-virtual {v2, v7}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 66
    .line 67
    .line 68
    move-result v8

    .line 69
    if-eqz v8, :cond_1

    .line 70
    .line 71
    invoke-virtual {v2, v7}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    goto :goto_1

    .line 76
    :cond_1
    const/4 v2, 0x0

    .line 77
    :goto_1
    new-instance v12, Lze/o;

    .line 78
    .line 79
    invoke-direct {v12, v5, v2, v6, v4}, Lze/o;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[B)V

    .line 80
    .line 81
    .line 82
    const-string v2, "challenge"

    .line 83
    .line 84
    invoke-virtual {v0, v2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v2

    .line 88
    invoke-static {v2}, Lcom/apple/android/music/library3/librarypin/j;->d(Ljava/lang/String;)[B

    .line 89
    .line 90
    .line 91
    move-result-object v13

    .line 92
    invoke-static {v13}, Lne/m;->h(Ljava/lang/Object;)V

    .line 93
    .line 94
    .line 95
    const-string v2, "pubKeyCredParams"

    .line 96
    .line 97
    invoke-virtual {v0, v2}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 98
    .line 99
    .line 100
    move-result-object v2

    .line 101
    new-instance v14, Ljava/util/ArrayList;

    .line 102
    .line 103
    invoke-direct {v14}, Ljava/util/ArrayList;-><init>()V

    .line 104
    .line 105
    .line 106
    const/4 v5, 0x0

    .line 107
    :goto_2
    invoke-virtual {v2}, Lorg/json/JSONArray;->length()I

    .line 108
    .line 109
    .line 110
    move-result v6

    .line 111
    const-string v7, "type"

    .line 112
    .line 113
    if-ge v5, v6, :cond_3

    .line 114
    .line 115
    invoke-virtual {v2, v5}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 116
    .line 117
    .line 118
    move-result-object v6

    .line 119
    :try_start_0
    new-instance v8, Lze/l;

    .line 120
    .line 121
    invoke-virtual {v6, v7}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v7

    .line 125
    const-string v10, "alg"

    .line 126
    .line 127
    invoke-virtual {v6, v10}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 128
    .line 129
    .line 130
    move-result v6

    .line 131
    invoke-direct {v8, v7, v6}, Lze/l;-><init>(Ljava/lang/String;I)V

    .line 132
    .line 133
    .line 134
    new-instance v6, LJe/k;

    .line 135
    .line 136
    invoke-direct {v6, v8}, LJe/k;-><init>(Lze/l;)V
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 137
    .line 138
    .line 139
    goto :goto_3

    .line 140
    :catch_0
    sget-object v6, LJe/g;->a:LJe/g;

    .line 141
    .line 142
    :goto_3
    invoke-virtual {v6}, LJe/i;->b()Z

    .line 143
    .line 144
    .line 145
    move-result v7

    .line 146
    if-eqz v7, :cond_2

    .line 147
    .line 148
    invoke-virtual {v6}, LJe/i;->a()Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    move-result-object v6

    .line 152
    invoke-virtual {v14, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 153
    .line 154
    .line 155
    :cond_2
    add-int/2addr v5, v1

    .line 156
    goto :goto_2

    .line 157
    :cond_3
    const-string v2, "timeout"

    .line 158
    .line 159
    invoke-virtual {v0, v2}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 160
    .line 161
    .line 162
    move-result v5

    .line 163
    if-eqz v5, :cond_4

    .line 164
    .line 165
    invoke-virtual {v0, v2}, Lorg/json/JSONObject;->getDouble(Ljava/lang/String;)D

    .line 166
    .line 167
    .line 168
    move-result-wide v5

    .line 169
    const-wide v15, 0x408f400000000000L    # 1000.0

    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
    div-double/2addr v5, v15

    .line 175
    invoke-static {v5, v6}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 176
    .line 177
    .line 178
    move-result-object v2

    .line 179
    move-object v15, v2

    .line 180
    goto :goto_4

    .line 181
    :cond_4
    const/4 v15, 0x0

    .line 182
    :goto_4
    const-string v2, "excludeCredentials"

    .line 183
    .line 184
    invoke-virtual {v0, v2}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 185
    .line 186
    .line 187
    move-result v5

    .line 188
    const/16 v6, 0xb

    .line 189
    .line 190
    if-eqz v5, :cond_a

    .line 191
    .line 192
    invoke-virtual {v0, v2}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 193
    .line 194
    .line 195
    move-result-object v2

    .line 196
    new-instance v5, Ljava/util/ArrayList;

    .line 197
    .line 198
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 199
    .line 200
    .line 201
    const/4 v8, 0x0

    .line 202
    :goto_5
    invoke-virtual {v2}, Lorg/json/JSONArray;->length()I

    .line 203
    .line 204
    .line 205
    move-result v10

    .line 206
    if-ge v8, v10, :cond_9

    .line 207
    .line 208
    invoke-virtual {v2, v8}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 209
    .line 210
    .line 211
    move-result-object v10

    .line 212
    sget-object v16, Lze/k;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 213
    .line 214
    invoke-virtual {v10, v7}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    move-result-object v9

    .line 218
    move/from16 v17, v1

    .line 219
    .line 220
    invoke-virtual {v10, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 221
    .line 222
    .line 223
    move-result-object v1

    .line 224
    invoke-static {v1, v6}, Landroid/util/Base64;->decode(Ljava/lang/String;I)[B

    .line 225
    .line 226
    .line 227
    move-result-object v1

    .line 228
    const-string v6, "transports"

    .line 229
    .line 230
    invoke-virtual {v10, v6}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 231
    .line 232
    .line 233
    move-result v19

    .line 234
    if-eqz v19, :cond_8

    .line 235
    .line 236
    invoke-virtual {v10, v6}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 237
    .line 238
    .line 239
    move-result-object v6

    .line 240
    if-nez v6, :cond_5

    .line 241
    .line 242
    goto :goto_8

    .line 243
    :cond_5
    new-instance v10, Ljava/util/HashSet;

    .line 244
    .line 245
    invoke-virtual {v6}, Lorg/json/JSONArray;->length()I

    .line 246
    .line 247
    .line 248
    move-result v4

    .line 249
    invoke-direct {v10, v4}, Ljava/util/HashSet;-><init>(I)V

    .line 250
    .line 251
    .line 252
    move-object/from16 v20, v2

    .line 253
    .line 254
    const/4 v4, 0x0

    .line 255
    :goto_6
    invoke-virtual {v6}, Lorg/json/JSONArray;->length()I

    .line 256
    .line 257
    .line 258
    move-result v2

    .line 259
    if-ge v4, v2, :cond_7

    .line 260
    .line 261
    invoke-virtual {v6, v4}, Lorg/json/JSONArray;->getString(I)Ljava/lang/String;

    .line 262
    .line 263
    .line 264
    move-result-object v2

    .line 265
    if-eqz v2, :cond_6

    .line 266
    .line 267
    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    .line 268
    .line 269
    .line 270
    move-result v21

    .line 271
    if-nez v21, :cond_6

    .line 272
    .line 273
    move-object/from16 v21, v3

    .line 274
    .line 275
    :try_start_1
    invoke-static {v2}, Lcom/google/android/gms/fido/common/Transport;->a(Ljava/lang/String;)Lcom/google/android/gms/fido/common/Transport;

    .line 276
    .line 277
    .line 278
    move-result-object v3

    .line 279
    invoke-virtual {v10, v3}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catch Lcom/google/android/gms/fido/common/Transport$a; {:try_start_1 .. :try_end_1} :catch_1

    .line 280
    .line 281
    .line 282
    goto :goto_7

    .line 283
    :catch_1
    const-string v3, "Ignoring unrecognized transport "

    .line 284
    .line 285
    invoke-virtual {v3, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 286
    .line 287
    .line 288
    goto :goto_7

    .line 289
    :cond_6
    move-object/from16 v21, v3

    .line 290
    .line 291
    :goto_7
    add-int/lit8 v4, v4, 0x1

    .line 292
    .line 293
    move-object/from16 v3, v21

    .line 294
    .line 295
    goto :goto_6

    .line 296
    :cond_7
    move-object/from16 v21, v3

    .line 297
    .line 298
    new-instance v2, Ljava/util/ArrayList;

    .line 299
    .line 300
    invoke-direct {v2, v10}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 301
    .line 302
    .line 303
    goto :goto_9

    .line 304
    :cond_8
    :goto_8
    move-object/from16 v20, v2

    .line 305
    .line 306
    move-object/from16 v21, v3

    .line 307
    .line 308
    const/4 v2, 0x0

    .line 309
    :goto_9
    new-instance v3, Lze/k;

    .line 310
    .line 311
    invoke-direct {v3, v9, v1, v2}, Lze/k;-><init>(Ljava/lang/String;[BLjava/util/ArrayList;)V

    .line 312
    .line 313
    .line 314
    invoke-virtual {v5, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 315
    .line 316
    .line 317
    add-int/lit8 v8, v8, 0x1

    .line 318
    .line 319
    move/from16 v1, v17

    .line 320
    .line 321
    move-object/from16 v2, v20

    .line 322
    .line 323
    move-object/from16 v3, v21

    .line 324
    .line 325
    const/16 v6, 0xb

    .line 326
    .line 327
    goto :goto_5

    .line 328
    :cond_9
    :goto_a
    move/from16 v17, v1

    .line 329
    .line 330
    goto :goto_b

    .line 331
    :cond_a
    const/4 v5, 0x0

    .line 332
    goto :goto_a

    .line 333
    :goto_b
    const-string v1, "authenticatorSelection"

    .line 334
    .line 335
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 336
    .line 337
    .line 338
    move-result v2

    .line 339
    if-eqz v2, :cond_f

    .line 340
    .line 341
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 342
    .line 343
    .line 344
    move-result-object v1

    .line 345
    const-string v2, "authenticatorAttachment"

    .line 346
    .line 347
    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 348
    .line 349
    .line 350
    move-result v3

    .line 351
    if-eqz v3, :cond_b

    .line 352
    .line 353
    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 354
    .line 355
    .line 356
    move-result-object v2

    .line 357
    goto :goto_c

    .line 358
    :cond_b
    const/4 v2, 0x0

    .line 359
    :goto_c
    const-string v3, "residentKey"

    .line 360
    .line 361
    invoke-virtual {v1, v3}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 362
    .line 363
    .line 364
    move-result v4

    .line 365
    if-eqz v4, :cond_c

    .line 366
    .line 367
    invoke-virtual {v1, v3}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 368
    .line 369
    .line 370
    move-result-object v3

    .line 371
    goto :goto_d

    .line 372
    :cond_c
    const/4 v3, 0x0

    .line 373
    :goto_d
    const-string v4, "requireResidentKey"

    .line 374
    .line 375
    invoke-virtual {v1, v4}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 376
    .line 377
    .line 378
    move-result v6

    .line 379
    if-eqz v6, :cond_d

    .line 380
    .line 381
    invoke-virtual {v1, v4}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;)Z

    .line 382
    .line 383
    .line 384
    move-result v4

    .line 385
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 386
    .line 387
    .line 388
    move-result-object v4

    .line 389
    goto :goto_e

    .line 390
    :cond_d
    const/4 v4, 0x0

    .line 391
    :goto_e
    const-string v6, "userVerification"

    .line 392
    .line 393
    invoke-virtual {v1, v6}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 394
    .line 395
    .line 396
    move-result v7

    .line 397
    if-eqz v7, :cond_e

    .line 398
    .line 399
    invoke-virtual {v1, v6}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 400
    .line 401
    .line 402
    move-result-object v1

    .line 403
    goto :goto_f

    .line 404
    :cond_e
    const/4 v1, 0x0

    .line 405
    :goto_f
    new-instance v6, Lze/e;

    .line 406
    .line 407
    invoke-direct {v6, v2, v4, v1, v3}, Lze/e;-><init>(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)V

    .line 408
    .line 409
    .line 410
    goto :goto_10

    .line 411
    :cond_f
    const/4 v6, 0x0

    .line 412
    :goto_10
    const-string v1, "extensions"

    .line 413
    .line 414
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 415
    .line 416
    .line 417
    move-result v2

    .line 418
    if-eqz v2, :cond_1f

    .line 419
    .line 420
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 421
    .line 422
    .line 423
    move-result-object v1

    .line 424
    const-string v2, "fidoAppIdExtension"

    .line 425
    .line 426
    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 427
    .line 428
    .line 429
    move-result v3

    .line 430
    const-string v4, "appid"

    .line 431
    .line 432
    if-eqz v3, :cond_10

    .line 433
    .line 434
    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 435
    .line 436
    .line 437
    move-result-object v2

    .line 438
    new-instance v3, Lze/h;

    .line 439
    .line 440
    invoke-virtual {v2, v4}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 441
    .line 442
    .line 443
    move-result-object v2

    .line 444
    invoke-direct {v3, v2}, Lze/h;-><init>(Ljava/lang/String;)V

    .line 445
    .line 446
    .line 447
    goto :goto_11

    .line 448
    :cond_10
    const/4 v3, 0x0

    .line 449
    :goto_11
    invoke-virtual {v1, v4}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 450
    .line 451
    .line 452
    move-result v2

    .line 453
    if-eqz v2, :cond_11

    .line 454
    .line 455
    invoke-virtual {v1, v4}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 456
    .line 457
    .line 458
    move-result-object v2

    .line 459
    new-instance v3, Lze/h;

    .line 460
    .line 461
    invoke-direct {v3, v2}, Lze/h;-><init>(Ljava/lang/String;)V

    .line 462
    .line 463
    .line 464
    :cond_11
    move-object/from16 v21, v3

    .line 465
    .line 466
    const-string v2, "prf"

    .line 467
    .line 468
    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 469
    .line 470
    .line 471
    move-result v3

    .line 472
    const-string v4, "prfAlreadyHashed"

    .line 473
    .line 474
    if-eqz v3, :cond_13

    .line 475
    .line 476
    invoke-virtual {v1, v4}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 477
    .line 478
    .line 479
    move-result v3

    .line 480
    if-nez v3, :cond_12

    .line 481
    .line 482
    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 483
    .line 484
    .line 485
    move-result-object v2

    .line 486
    const/4 v3, 0x0

    .line 487
    invoke-static {v2, v3}, Lze/G;->a0(Lorg/json/JSONObject;Z)Lze/G;

    .line 488
    .line 489
    .line 490
    move-result-object v2

    .line 491
    :goto_12
    move-object/from16 v30, v2

    .line 492
    .line 493
    goto :goto_13

    .line 494
    :cond_12
    new-instance v0, Lorg/json/JSONException;

    .line 495
    .line 496
    const-string v1, "both prf and prfAlreadyHashed extensions found"

    .line 497
    .line 498
    invoke-direct {v0, v1}, Lorg/json/JSONException;-><init>(Ljava/lang/String;)V

    .line 499
    .line 500
    .line 501
    throw v0

    .line 502
    :cond_13
    const/4 v3, 0x0

    .line 503
    invoke-virtual {v1, v4}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 504
    .line 505
    .line 506
    move-result v2

    .line 507
    if-eqz v2, :cond_14

    .line 508
    .line 509
    invoke-virtual {v1, v4}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 510
    .line 511
    .line 512
    move-result-object v2

    .line 513
    move/from16 v4, v17

    .line 514
    .line 515
    invoke-static {v2, v4}, Lze/G;->a0(Lorg/json/JSONObject;Z)Lze/G;

    .line 516
    .line 517
    .line 518
    move-result-object v2

    .line 519
    goto :goto_12

    .line 520
    :cond_14
    const/16 v30, 0x0

    .line 521
    .line 522
    :goto_13
    const-string v2, "cableAuthenticationExtension"

    .line 523
    .line 524
    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 525
    .line 526
    .line 527
    move-result v4

    .line 528
    if-eqz v4, :cond_16

    .line 529
    .line 530
    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 531
    .line 532
    .line 533
    move-result-object v2

    .line 534
    new-instance v4, Ljava/util/ArrayList;

    .line 535
    .line 536
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 537
    .line 538
    .line 539
    :goto_14
    invoke-virtual {v2}, Lorg/json/JSONArray;->length()I

    .line 540
    .line 541
    .line 542
    move-result v7

    .line 543
    if-ge v3, v7, :cond_15

    .line 544
    .line 545
    invoke-virtual {v2, v3}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 546
    .line 547
    .line 548
    move-result-object v7

    .line 549
    new-instance v22, Lze/b0;

    .line 550
    .line 551
    const-string v8, "version"

    .line 552
    .line 553
    invoke-virtual {v7, v8}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 554
    .line 555
    .line 556
    move-result-wide v23

    .line 557
    const-string v8, "clientEid"

    .line 558
    .line 559
    invoke-virtual {v7, v8}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 560
    .line 561
    .line 562
    move-result-object v8

    .line 563
    const/16 v9, 0xb

    .line 564
    .line 565
    invoke-static {v8, v9}, Landroid/util/Base64;->decode(Ljava/lang/String;I)[B

    .line 566
    .line 567
    .line 568
    move-result-object v25

    .line 569
    const-string v8, "authenticatorEid"

    .line 570
    .line 571
    invoke-virtual {v7, v8}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 572
    .line 573
    .line 574
    move-result-object v8

    .line 575
    invoke-static {v8, v9}, Landroid/util/Base64;->decode(Ljava/lang/String;I)[B

    .line 576
    .line 577
    .line 578
    move-result-object v26

    .line 579
    const-string v8, "sessionPreKey"

    .line 580
    .line 581
    invoke-virtual {v7, v8}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 582
    .line 583
    .line 584
    move-result-object v7

    .line 585
    invoke-static {v7, v9}, Landroid/util/Base64;->decode(Ljava/lang/String;I)[B

    .line 586
    .line 587
    .line 588
    move-result-object v27

    .line 589
    invoke-direct/range {v22 .. v27}, Lze/b0;-><init>(J[B[B[B)V

    .line 590
    .line 591
    .line 592
    move-object/from16 v7, v22

    .line 593
    .line 594
    invoke-virtual {v4, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 595
    .line 596
    .line 597
    const/16 v17, 0x1

    .line 598
    .line 599
    add-int/lit8 v3, v3, 0x1

    .line 600
    .line 601
    goto :goto_14

    .line 602
    :cond_15
    new-instance v2, Lze/d0;

    .line 603
    .line 604
    invoke-direct {v2, v4}, Lze/d0;-><init>(Ljava/util/ArrayList;)V

    .line 605
    .line 606
    .line 607
    move-object/from16 v22, v2

    .line 608
    .line 609
    goto :goto_15

    .line 610
    :cond_16
    const/16 v22, 0x0

    .line 611
    .line 612
    :goto_15
    const-string v2, "userVerificationMethodExtension"

    .line 613
    .line 614
    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 615
    .line 616
    .line 617
    move-result v3

    .line 618
    if-eqz v3, :cond_17

    .line 619
    .line 620
    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 621
    .line 622
    .line 623
    move-result-object v2

    .line 624
    new-instance v3, Lze/t;

    .line 625
    .line 626
    const-string v4, "uvm"

    .line 627
    .line 628
    invoke-virtual {v2, v4}, Lorg/json/JSONObject;->getBoolean(Ljava/lang/String;)Z

    .line 629
    .line 630
    .line 631
    move-result v2

    .line 632
    invoke-direct {v3, v2}, Lze/t;-><init>(Z)V

    .line 633
    .line 634
    .line 635
    move-object/from16 v23, v3

    .line 636
    .line 637
    goto :goto_16

    .line 638
    :cond_17
    const/16 v23, 0x0

    .line 639
    .line 640
    :goto_16
    const-string v2, "google_multiAssertionExtension"

    .line 641
    .line 642
    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 643
    .line 644
    .line 645
    move-result v3

    .line 646
    if-eqz v3, :cond_18

    .line 647
    .line 648
    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 649
    .line 650
    .line 651
    move-result-object v2

    .line 652
    new-instance v3, Lze/i0;

    .line 653
    .line 654
    const-string v4, "requestForMultiAssertion"

    .line 655
    .line 656
    invoke-virtual {v2, v4}, Lorg/json/JSONObject;->getBoolean(Ljava/lang/String;)Z

    .line 657
    .line 658
    .line 659
    move-result v2

    .line 660
    invoke-direct {v3, v2}, Lze/i0;-><init>(Z)V

    .line 661
    .line 662
    .line 663
    move-object/from16 v24, v3

    .line 664
    .line 665
    goto :goto_17

    .line 666
    :cond_18
    const/16 v24, 0x0

    .line 667
    .line 668
    :goto_17
    const-string v2, "google_sessionIdExtension"

    .line 669
    .line 670
    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 671
    .line 672
    .line 673
    move-result v3

    .line 674
    if-eqz v3, :cond_19

    .line 675
    .line 676
    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 677
    .line 678
    .line 679
    move-result-object v2

    .line 680
    new-instance v3, Lze/x;

    .line 681
    .line 682
    const-string v4, "sessionId"

    .line 683
    .line 684
    invoke-virtual {v2, v4}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 685
    .line 686
    .line 687
    move-result v2

    .line 688
    int-to-long v7, v2

    .line 689
    invoke-direct {v3, v7, v8}, Lze/x;-><init>(J)V

    .line 690
    .line 691
    .line 692
    move-object/from16 v25, v3

    .line 693
    .line 694
    goto :goto_18

    .line 695
    :cond_19
    const/16 v25, 0x0

    .line 696
    .line 697
    :goto_18
    const-string v2, "google_silentVerificationExtension"

    .line 698
    .line 699
    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 700
    .line 701
    .line 702
    move-result v3

    .line 703
    if-eqz v3, :cond_1a

    .line 704
    .line 705
    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 706
    .line 707
    .line 708
    move-result-object v2

    .line 709
    new-instance v3, Lze/z;

    .line 710
    .line 711
    const-string v4, "silentVerification"

    .line 712
    .line 713
    invoke-virtual {v2, v4}, Lorg/json/JSONObject;->getBoolean(Ljava/lang/String;)Z

    .line 714
    .line 715
    .line 716
    move-result v2

    .line 717
    invoke-direct {v3, v2}, Lze/z;-><init>(Z)V

    .line 718
    .line 719
    .line 720
    move-object/from16 v26, v3

    .line 721
    .line 722
    goto :goto_19

    .line 723
    :cond_1a
    const/16 v26, 0x0

    .line 724
    .line 725
    :goto_19
    const-string v2, "devicePublicKeyExtension"

    .line 726
    .line 727
    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 728
    .line 729
    .line 730
    move-result v3

    .line 731
    if-eqz v3, :cond_1b

    .line 732
    .line 733
    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 734
    .line 735
    .line 736
    move-result-object v2

    .line 737
    new-instance v3, Lze/f0;

    .line 738
    .line 739
    const-string v4, "devicePublicKey"

    .line 740
    .line 741
    invoke-virtual {v2, v4}, Lorg/json/JSONObject;->getBoolean(Ljava/lang/String;)Z

    .line 742
    .line 743
    .line 744
    invoke-direct {v3}, Loe/a;-><init>()V

    .line 745
    .line 746
    .line 747
    move-object/from16 v27, v3

    .line 748
    .line 749
    goto :goto_1a

    .line 750
    :cond_1b
    const/16 v27, 0x0

    .line 751
    .line 752
    :goto_1a
    const-string v2, "google_tunnelServerIdExtension"

    .line 753
    .line 754
    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 755
    .line 756
    .line 757
    move-result v3

    .line 758
    if-eqz v3, :cond_1c

    .line 759
    .line 760
    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 761
    .line 762
    .line 763
    move-result-object v2

    .line 764
    new-instance v3, Lze/C;

    .line 765
    .line 766
    const-string v4, "tunnelServerId"

    .line 767
    .line 768
    invoke-virtual {v2, v4}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 769
    .line 770
    .line 771
    move-result-object v2

    .line 772
    invoke-direct {v3, v2}, Lze/C;-><init>(Ljava/lang/String;)V

    .line 773
    .line 774
    .line 775
    move-object/from16 v28, v3

    .line 776
    .line 777
    goto :goto_1b

    .line 778
    :cond_1c
    const/16 v28, 0x0

    .line 779
    .line 780
    :goto_1b
    const-string v2, "google_thirdPartyPaymentExtension"

    .line 781
    .line 782
    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 783
    .line 784
    .line 785
    move-result v3

    .line 786
    if-eqz v3, :cond_1d

    .line 787
    .line 788
    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 789
    .line 790
    .line 791
    move-result-object v2

    .line 792
    new-instance v3, Lze/i;

    .line 793
    .line 794
    const-string v4, "thirdPartyPayment"

    .line 795
    .line 796
    invoke-virtual {v2, v4}, Lorg/json/JSONObject;->getBoolean(Ljava/lang/String;)Z

    .line 797
    .line 798
    .line 799
    move-result v2

    .line 800
    invoke-direct {v3, v2}, Lze/i;-><init>(Z)V

    .line 801
    .line 802
    .line 803
    move-object/from16 v29, v3

    .line 804
    .line 805
    goto :goto_1c

    .line 806
    :cond_1d
    const/16 v29, 0x0

    .line 807
    .line 808
    :goto_1c
    const-string v2, "txAuthSimple"

    .line 809
    .line 810
    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 811
    .line 812
    .line 813
    move-result v3

    .line 814
    if-eqz v3, :cond_1e

    .line 815
    .line 816
    new-instance v3, Lze/P;

    .line 817
    .line 818
    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 819
    .line 820
    .line 821
    move-result-object v1

    .line 822
    invoke-direct {v3, v1}, Lze/P;-><init>(Ljava/lang/String;)V

    .line 823
    .line 824
    .line 825
    move-object/from16 v31, v3

    .line 826
    .line 827
    goto :goto_1d

    .line 828
    :cond_1e
    const/16 v31, 0x0

    .line 829
    .line 830
    :goto_1d
    new-instance v20, Lze/d;

    .line 831
    .line 832
    const/16 v32, 0x0

    .line 833
    .line 834
    invoke-direct/range {v20 .. v32}, Lze/d;-><init>(Lze/h;Lze/d0;Lze/t;Lze/i0;Lze/x;Lze/z;Lze/f0;Lze/C;Lze/i;Lze/G;Lze/P;Lze/E;)V

    .line 835
    .line 836
    .line 837
    move-object/from16 v21, v20

    .line 838
    .line 839
    goto :goto_1e

    .line 840
    :cond_1f
    const/16 v21, 0x0

    .line 841
    .line 842
    :goto_1e
    const-string v1, "attestation"

    .line 843
    .line 844
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 845
    .line 846
    .line 847
    move-result v2

    .line 848
    if-eqz v2, :cond_20

    .line 849
    .line 850
    :try_start_2
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 851
    .line 852
    .line 853
    move-result-object v0

    .line 854
    invoke-static {v0}, Lze/c;->a(Ljava/lang/String;)Lze/c;

    .line 855
    .line 856
    .line 857
    move-result-object v0
    :try_end_2
    .catch Lze/c$a; {:try_start_2 .. :try_end_2} :catch_2

    .line 858
    goto :goto_1f

    .line 859
    :catch_2
    sget-object v0, Lze/c;->NONE:Lze/c;

    .line 860
    .line 861
    goto :goto_1f

    .line 862
    :cond_20
    const/4 v0, 0x0

    .line 863
    :goto_1f
    new-instance v10, Lze/j;

    .line 864
    .line 865
    if-nez v0, :cond_21

    .line 866
    .line 867
    const/16 v20, 0x0

    .line 868
    .line 869
    goto :goto_20

    .line 870
    :cond_21
    invoke-virtual {v0}, Lze/c;->toString()Ljava/lang/String;

    .line 871
    .line 872
    .line 873
    move-result-object v9

    .line 874
    move-object/from16 v20, v9

    .line 875
    .line 876
    :goto_20
    const/16 v18, 0x0

    .line 877
    .line 878
    const/16 v19, 0x0

    .line 879
    .line 880
    const/16 v22, 0x0

    .line 881
    .line 882
    const/16 v23, 0x0

    .line 883
    .line 884
    move-object/from16 v16, v5

    .line 885
    .line 886
    move-object/from16 v17, v6

    .line 887
    .line 888
    invoke-direct/range {v10 .. v23}, Lze/j;-><init>(Lze/m;Lze/o;[BLjava/util/ArrayList;Ljava/lang/Double;Ljava/util/ArrayList;Lze/e;Ljava/lang/Integer;Lze/s;Ljava/lang/String;Lze/d;Ljava/lang/String;Landroid/os/ResultReceiver;)V

    .line 889
    .line 890
    .line 891
    return-object v10
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 3

    .line 1
    instance-of v0, p1, Lze/j;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto/16 :goto_0

    .line 6
    .line 7
    :cond_0
    check-cast p1, Lze/j;

    .line 8
    .line 9
    iget-object v0, p1, Lze/j;->a:Lze/m;

    .line 10
    .line 11
    iget-object v1, p0, Lze/j;->a:Lze/m;

    .line 12
    .line 13
    invoke-static {v1, v0}, Lne/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_3

    .line 18
    .line 19
    iget-object v0, p0, Lze/j;->b:Lze/o;

    .line 20
    .line 21
    iget-object v1, p1, Lze/j;->b:Lze/o;

    .line 22
    .line 23
    invoke-static {v0, v1}, Lne/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_3

    .line 28
    .line 29
    iget-object v0, p0, Lze/j;->c:[B

    .line 30
    .line 31
    iget-object v1, p1, Lze/j;->c:[B

    .line 32
    .line 33
    invoke-static {v0, v1}, Ljava/util/Arrays;->equals([B[B)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_3

    .line 38
    .line 39
    iget-object v0, p0, Lze/j;->e:Ljava/lang/Double;

    .line 40
    .line 41
    iget-object v1, p1, Lze/j;->e:Ljava/lang/Double;

    .line 42
    .line 43
    invoke-static {v0, v1}, Lne/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    if-eqz v0, :cond_3

    .line 48
    .line 49
    iget-object v0, p0, Lze/j;->d:Ljava/util/ArrayList;

    .line 50
    .line 51
    iget-object v1, p1, Lze/j;->d:Ljava/util/ArrayList;

    .line 52
    .line 53
    invoke-interface {v0, v1}, Ljava/util/List;->containsAll(Ljava/util/Collection;)Z

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    if-eqz v2, :cond_3

    .line 58
    .line 59
    invoke-interface {v1, v0}, Ljava/util/List;->containsAll(Ljava/util/Collection;)Z

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    if-eqz v0, :cond_3

    .line 64
    .line 65
    iget-object v0, p0, Lze/j;->f:Ljava/util/ArrayList;

    .line 66
    .line 67
    iget-object v1, p1, Lze/j;->f:Ljava/util/ArrayList;

    .line 68
    .line 69
    if-nez v0, :cond_1

    .line 70
    .line 71
    if-eqz v1, :cond_2

    .line 72
    .line 73
    :cond_1
    if-eqz v0, :cond_3

    .line 74
    .line 75
    if-eqz v1, :cond_3

    .line 76
    .line 77
    invoke-interface {v0, v1}, Ljava/util/List;->containsAll(Ljava/util/Collection;)Z

    .line 78
    .line 79
    .line 80
    move-result v2

    .line 81
    if-eqz v2, :cond_3

    .line 82
    .line 83
    invoke-interface {v1, v0}, Ljava/util/List;->containsAll(Ljava/util/Collection;)Z

    .line 84
    .line 85
    .line 86
    move-result v0

    .line 87
    if-eqz v0, :cond_3

    .line 88
    .line 89
    :cond_2
    iget-object v0, p0, Lze/j;->g:Lze/e;

    .line 90
    .line 91
    iget-object v1, p1, Lze/j;->g:Lze/e;

    .line 92
    .line 93
    invoke-static {v0, v1}, Lne/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result v0

    .line 97
    if-eqz v0, :cond_3

    .line 98
    .line 99
    iget-object v0, p0, Lze/j;->h:Ljava/lang/Integer;

    .line 100
    .line 101
    iget-object v1, p1, Lze/j;->h:Ljava/lang/Integer;

    .line 102
    .line 103
    invoke-static {v0, v1}, Lne/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    move-result v0

    .line 107
    if-eqz v0, :cond_3

    .line 108
    .line 109
    iget-object v0, p0, Lze/j;->j:Lze/s;

    .line 110
    .line 111
    iget-object v1, p1, Lze/j;->j:Lze/s;

    .line 112
    .line 113
    invoke-static {v0, v1}, Lne/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 114
    .line 115
    .line 116
    move-result v0

    .line 117
    if-eqz v0, :cond_3

    .line 118
    .line 119
    iget-object v0, p0, Lze/j;->k:Lze/c;

    .line 120
    .line 121
    iget-object v1, p1, Lze/j;->k:Lze/c;

    .line 122
    .line 123
    invoke-static {v0, v1}, Lne/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 124
    .line 125
    .line 126
    move-result v0

    .line 127
    if-eqz v0, :cond_3

    .line 128
    .line 129
    iget-object v0, p0, Lze/j;->l:Lze/d;

    .line 130
    .line 131
    iget-object v1, p1, Lze/j;->l:Lze/d;

    .line 132
    .line 133
    invoke-static {v0, v1}, Lne/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 134
    .line 135
    .line 136
    move-result v0

    .line 137
    if-eqz v0, :cond_3

    .line 138
    .line 139
    iget-object p0, p0, Lze/j;->x:Ljava/lang/String;

    .line 140
    .line 141
    iget-object p1, p1, Lze/j;->x:Ljava/lang/String;

    .line 142
    .line 143
    invoke-static {p0, p1}, Lne/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 144
    .line 145
    .line 146
    move-result p0

    .line 147
    if-eqz p0, :cond_3

    .line 148
    .line 149
    const/4 p0, 0x1

    .line 150
    return p0

    .line 151
    :cond_3
    :goto_0
    const/4 p0, 0x0

    .line 152
    return p0
.end method

.method public final hashCode()I
    .locals 13

    .line 1
    iget-object v0, p0, Lze/j;->c:[B

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/Arrays;->hashCode([B)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    iget-object v9, p0, Lze/j;->j:Lze/s;

    .line 12
    .line 13
    iget-object v10, p0, Lze/j;->k:Lze/c;

    .line 14
    .line 15
    iget-object v1, p0, Lze/j;->a:Lze/m;

    .line 16
    .line 17
    iget-object v2, p0, Lze/j;->b:Lze/o;

    .line 18
    .line 19
    iget-object v4, p0, Lze/j;->d:Ljava/util/ArrayList;

    .line 20
    .line 21
    iget-object v5, p0, Lze/j;->e:Ljava/lang/Double;

    .line 22
    .line 23
    iget-object v6, p0, Lze/j;->f:Ljava/util/ArrayList;

    .line 24
    .line 25
    iget-object v7, p0, Lze/j;->g:Lze/e;

    .line 26
    .line 27
    iget-object v8, p0, Lze/j;->h:Ljava/lang/Integer;

    .line 28
    .line 29
    iget-object v11, p0, Lze/j;->l:Lze/d;

    .line 30
    .line 31
    iget-object v12, p0, Lze/j;->x:Ljava/lang/String;

    .line 32
    .line 33
    filled-new-array/range {v1 .. v12}, [Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    invoke-static {p0}, Ljava/util/Arrays;->hashCode([Ljava/lang/Object;)I

    .line 38
    .line 39
    .line 40
    move-result p0

    .line 41
    return p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 12

    .line 1
    iget-object v0, p0, Lze/j;->a:Lze/m;

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lze/j;->b:Lze/o;

    .line 8
    .line 9
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    iget-object v2, p0, Lze/j;->c:[B

    .line 14
    .line 15
    invoke-static {v2}, Lcom/apple/android/music/library3/librarypin/j;->e([B)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    iget-object v3, p0, Lze/j;->d:Ljava/util/ArrayList;

    .line 20
    .line 21
    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    iget-object v4, p0, Lze/j;->f:Ljava/util/ArrayList;

    .line 26
    .line 27
    invoke-static {v4}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v4

    .line 31
    iget-object v5, p0, Lze/j;->g:Lze/e;

    .line 32
    .line 33
    invoke-static {v5}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v5

    .line 37
    iget-object v6, p0, Lze/j;->j:Lze/s;

    .line 38
    .line 39
    invoke-static {v6}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v6

    .line 43
    iget-object v7, p0, Lze/j;->k:Lze/c;

    .line 44
    .line 45
    invoke-static {v7}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v7

    .line 49
    iget-object v8, p0, Lze/j;->l:Lze/d;

    .line 50
    .line 51
    invoke-static {v8}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v8

    .line 55
    const-string v9, "PublicKeyCredentialCreationOptions{\n rp="

    .line 56
    .line 57
    const-string v10, ", \n user="

    .line 58
    .line 59
    const-string v11, ", \n challenge="

    .line 60
    .line 61
    invoke-static {v9, v0, v10, v1, v11}, LA6/m;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    const-string v1, ", \n parameters="

    .line 66
    .line 67
    const-string v9, ", \n timeoutSeconds="

    .line 68
    .line 69
    invoke-static {v0, v2, v1, v3, v9}, LG4/A;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    iget-object v1, p0, Lze/j;->e:Ljava/lang/Double;

    .line 73
    .line 74
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    const-string v1, ", \n excludeList="

    .line 78
    .line 79
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    const-string v1, ", \n authenticatorSelection="

    .line 86
    .line 87
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    const-string v1, ", \n requestId="

    .line 94
    .line 95
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    iget-object p0, p0, Lze/j;->h:Ljava/lang/Integer;

    .line 99
    .line 100
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    const-string p0, ", \n tokenBinding="

    .line 104
    .line 105
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    const-string p0, ", \n attestationConveyancePreference="

    .line 112
    .line 113
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    const-string p0, ", \n authenticationExtensions="

    .line 117
    .line 118
    const-string v1, "}"

    .line 119
    .line 120
    invoke-static {v0, v7, p0, v8, v1}, LI3/d;->e(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object p0

    .line 124
    return-object p0
.end method

.method public final writeToParcel(Landroid/os/Parcel;I)V
    .locals 4

    .line 1
    const/16 v0, 0x4f45

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/google/android/gms/internal/measurement/h0;->x(Landroid/os/Parcel;I)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x2

    .line 8
    iget-object v2, p0, Lze/j;->a:Lze/m;

    .line 9
    .line 10
    invoke-static {p1, v1, v2, p2}, Lcom/google/android/gms/internal/measurement/h0;->r(Landroid/os/Parcel;ILandroid/os/Parcelable;I)V

    .line 11
    .line 12
    .line 13
    const/4 v1, 0x3

    .line 14
    iget-object v2, p0, Lze/j;->b:Lze/o;

    .line 15
    .line 16
    invoke-static {p1, v1, v2, p2}, Lcom/google/android/gms/internal/measurement/h0;->r(Landroid/os/Parcel;ILandroid/os/Parcelable;I)V

    .line 17
    .line 18
    .line 19
    const/4 v1, 0x4

    .line 20
    iget-object v2, p0, Lze/j;->c:[B

    .line 21
    .line 22
    invoke-static {p1, v1, v2}, Lcom/google/android/gms/internal/measurement/h0;->l(Landroid/os/Parcel;I[B)V

    .line 23
    .line 24
    .line 25
    const/4 v1, 0x5

    .line 26
    iget-object v2, p0, Lze/j;->d:Ljava/util/ArrayList;

    .line 27
    .line 28
    invoke-static {p1, v1, v2}, Lcom/google/android/gms/internal/measurement/h0;->v(Landroid/os/Parcel;ILjava/util/List;)V

    .line 29
    .line 30
    .line 31
    const/16 v1, 0x8

    .line 32
    .line 33
    iget-object v2, p0, Lze/j;->e:Ljava/lang/Double;

    .line 34
    .line 35
    if-nez v2, :cond_0

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    const/4 v3, 0x6

    .line 39
    invoke-static {p1, v3, v1}, Lcom/google/android/gms/internal/measurement/h0;->w(Landroid/os/Parcel;II)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v2}, Ljava/lang/Double;->doubleValue()D

    .line 43
    .line 44
    .line 45
    move-result-wide v2

    .line 46
    invoke-virtual {p1, v2, v3}, Landroid/os/Parcel;->writeDouble(D)V

    .line 47
    .line 48
    .line 49
    :goto_0
    const/4 v2, 0x7

    .line 50
    iget-object v3, p0, Lze/j;->f:Ljava/util/ArrayList;

    .line 51
    .line 52
    invoke-static {p1, v2, v3}, Lcom/google/android/gms/internal/measurement/h0;->v(Landroid/os/Parcel;ILjava/util/List;)V

    .line 53
    .line 54
    .line 55
    iget-object v2, p0, Lze/j;->g:Lze/e;

    .line 56
    .line 57
    invoke-static {p1, v1, v2, p2}, Lcom/google/android/gms/internal/measurement/h0;->r(Landroid/os/Parcel;ILandroid/os/Parcelable;I)V

    .line 58
    .line 59
    .line 60
    const/16 v1, 0x9

    .line 61
    .line 62
    iget-object v2, p0, Lze/j;->h:Ljava/lang/Integer;

    .line 63
    .line 64
    invoke-static {p1, v1, v2}, Lcom/google/android/gms/internal/measurement/h0;->p(Landroid/os/Parcel;ILjava/lang/Integer;)V

    .line 65
    .line 66
    .line 67
    const/16 v1, 0xa

    .line 68
    .line 69
    iget-object v2, p0, Lze/j;->j:Lze/s;

    .line 70
    .line 71
    invoke-static {p1, v1, v2, p2}, Lcom/google/android/gms/internal/measurement/h0;->r(Landroid/os/Parcel;ILandroid/os/Parcelable;I)V

    .line 72
    .line 73
    .line 74
    iget-object v1, p0, Lze/j;->k:Lze/c;

    .line 75
    .line 76
    if-nez v1, :cond_1

    .line 77
    .line 78
    const/4 v1, 0x0

    .line 79
    goto :goto_1

    .line 80
    :cond_1
    invoke-virtual {v1}, Lze/c;->toString()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    :goto_1
    const/16 v2, 0xb

    .line 85
    .line 86
    invoke-static {p1, v2, v1}, Lcom/google/android/gms/internal/measurement/h0;->s(Landroid/os/Parcel;ILjava/lang/String;)V

    .line 87
    .line 88
    .line 89
    const/16 v1, 0xc

    .line 90
    .line 91
    iget-object v2, p0, Lze/j;->l:Lze/d;

    .line 92
    .line 93
    invoke-static {p1, v1, v2, p2}, Lcom/google/android/gms/internal/measurement/h0;->r(Landroid/os/Parcel;ILandroid/os/Parcelable;I)V

    .line 94
    .line 95
    .line 96
    const/16 v1, 0xd

    .line 97
    .line 98
    iget-object v2, p0, Lze/j;->x:Ljava/lang/String;

    .line 99
    .line 100
    invoke-static {p1, v1, v2}, Lcom/google/android/gms/internal/measurement/h0;->s(Landroid/os/Parcel;ILjava/lang/String;)V

    .line 101
    .line 102
    .line 103
    const/16 v1, 0xe

    .line 104
    .line 105
    iget-object p0, p0, Lze/j;->y:Landroid/os/ResultReceiver;

    .line 106
    .line 107
    invoke-static {p1, v1, p0, p2}, Lcom/google/android/gms/internal/measurement/h0;->r(Landroid/os/Parcel;ILandroid/os/Parcelable;I)V

    .line 108
    .line 109
    .line 110
    invoke-static {p1, v0}, Lcom/google/android/gms/internal/measurement/h0;->y(Landroid/os/Parcel;I)V

    .line 111
    .line 112
    .line 113
    return-void
.end method
