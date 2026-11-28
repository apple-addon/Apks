.class public final LRe/z0;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Landroid/os/Bundle;

.field public c:Landroid/os/Bundle;

.field public final synthetic d:LRe/x0;


# direct methods
.method public constructor <init>(LRe/x0;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LRe/z0;->d:LRe/x0;

    .line 5
    .line 6
    invoke-static {p2}, Lne/m;->e(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    iput-object p2, p0, LRe/z0;->a:Ljava/lang/String;

    .line 10
    .line 11
    new-instance p1, Landroid/os/Bundle;

    .line 12
    .line 13
    invoke-direct {p1}, Landroid/os/Bundle;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object p1, p0, LRe/z0;->b:Landroid/os/Bundle;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final a()Landroid/os/Bundle;
    .locals 15

    .line 1
    iget-object v0, p0, LRe/z0;->c:Landroid/os/Bundle;

    .line 2
    .line 3
    if-nez v0, :cond_10

    .line 4
    .line 5
    iget-object v0, p0, LRe/z0;->d:LRe/x0;

    .line 6
    .line 7
    invoke-virtual {v0}, LRe/x0;->q()Landroid/content/SharedPreferences;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    iget-object v2, p0, LRe/z0;->a:Ljava/lang/String;

    .line 12
    .line 13
    const/4 v3, 0x0

    .line 14
    invoke-interface {v1, v2, v3}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    if-eqz v1, :cond_f

    .line 19
    .line 20
    :try_start_0
    new-instance v2, Landroid/os/Bundle;

    .line 21
    .line 22
    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 23
    .line 24
    .line 25
    new-instance v4, Lorg/json/JSONArray;

    .line 26
    .line 27
    invoke-direct {v4, v1}, Lorg/json/JSONArray;-><init>(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    const/4 v1, 0x0

    .line 31
    move v5, v1

    .line 32
    :goto_0
    invoke-virtual {v4}, Lorg/json/JSONArray;->length()I

    .line 33
    .line 34
    .line 35
    move-result v6
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_1

    .line 36
    if-ge v5, v6, :cond_e

    .line 37
    .line 38
    :try_start_1
    invoke-virtual {v4, v5}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 39
    .line 40
    .line 41
    move-result-object v6

    .line 42
    const-string v7, "n"

    .line 43
    .line 44
    invoke-virtual {v6, v7}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v7

    .line 48
    const-string v8, "t"

    .line 49
    .line 50
    invoke-virtual {v6, v8}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v8

    .line 54
    invoke-virtual {v8}, Ljava/lang/String;->hashCode()I

    .line 55
    .line 56
    .line 57
    move-result v9

    .line 58
    const/4 v10, 0x1

    .line 59
    const/16 v11, 0x64

    .line 60
    .line 61
    const/4 v12, 0x2

    .line 62
    const/4 v13, 0x3

    .line 63
    const/4 v14, 0x4

    .line 64
    if-eq v9, v11, :cond_4

    .line 65
    .line 66
    const/16 v11, 0x6c

    .line 67
    .line 68
    if-eq v9, v11, :cond_3

    .line 69
    .line 70
    const/16 v11, 0x73

    .line 71
    .line 72
    if-eq v9, v11, :cond_2

    .line 73
    .line 74
    const/16 v11, 0xd18

    .line 75
    .line 76
    if-eq v9, v11, :cond_1

    .line 77
    .line 78
    const/16 v11, 0xd75

    .line 79
    .line 80
    if-eq v9, v11, :cond_0

    .line 81
    .line 82
    goto :goto_1

    .line 83
    :cond_0
    const-string v9, "la"

    .line 84
    .line 85
    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    move-result v9

    .line 89
    if-eqz v9, :cond_5

    .line 90
    .line 91
    move v9, v14

    .line 92
    goto :goto_2

    .line 93
    :cond_1
    const-string v9, "ia"

    .line 94
    .line 95
    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    move-result v9

    .line 99
    if-eqz v9, :cond_5

    .line 100
    .line 101
    move v9, v13

    .line 102
    goto :goto_2

    .line 103
    :cond_2
    const-string v9, "s"

    .line 104
    .line 105
    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    move-result v9

    .line 109
    if-eqz v9, :cond_5

    .line 110
    .line 111
    move v9, v1

    .line 112
    goto :goto_2

    .line 113
    :cond_3
    const-string v9, "l"

    .line 114
    .line 115
    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    move-result v9

    .line 119
    if-eqz v9, :cond_5

    .line 120
    .line 121
    move v9, v12

    .line 122
    goto :goto_2

    .line 123
    :cond_4
    const-string v9, "d"

    .line 124
    .line 125
    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 126
    .line 127
    .line 128
    move-result v9
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/lang/NumberFormatException; {:try_start_1 .. :try_end_1} :catch_0

    .line 129
    if-eqz v9, :cond_5

    .line 130
    .line 131
    move v9, v10

    .line 132
    goto :goto_2

    .line 133
    :cond_5
    :goto_1
    const/4 v9, -0x1

    .line 134
    :goto_2
    const-string v11, "v"

    .line 135
    .line 136
    if-eqz v9, :cond_c

    .line 137
    .line 138
    if-eq v9, v10, :cond_b

    .line 139
    .line 140
    if-eq v9, v12, :cond_a

    .line 141
    .line 142
    iget-object v10, v0, LRe/u1;->a:LRe/R0;

    .line 143
    .line 144
    if-eq v9, v13, :cond_8

    .line 145
    .line 146
    if-eq v9, v14, :cond_6

    .line 147
    .line 148
    :try_start_2
    invoke-virtual {v0}, LRe/u1;->j()LRe/m0;

    .line 149
    .line 150
    .line 151
    move-result-object v6

    .line 152
    iget-object v6, v6, LRe/m0;->f:LRe/o0;

    .line 153
    .line 154
    const-string v7, "Unrecognized persisted bundle type. Type"

    .line 155
    .line 156
    invoke-virtual {v6, v8, v7}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 157
    .line 158
    .line 159
    goto/16 :goto_5

    .line 160
    .line 161
    :cond_6
    invoke-static {}, Lcom/google/android/gms/internal/measurement/t5;->a()Z

    .line 162
    .line 163
    .line 164
    iget-object v8, v10, LRe/R0;->g:LRe/j;

    .line 165
    .line 166
    sget-object v9, LRe/I;->V0:LRe/S;

    .line 167
    .line 168
    invoke-virtual {v8, v3, v9}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 169
    .line 170
    .line 171
    move-result v8

    .line 172
    if-eqz v8, :cond_d

    .line 173
    .line 174
    new-instance v8, Lorg/json/JSONArray;

    .line 175
    .line 176
    invoke-virtual {v6, v11}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 177
    .line 178
    .line 179
    move-result-object v6

    .line 180
    invoke-direct {v8, v6}, Lorg/json/JSONArray;-><init>(Ljava/lang/String;)V

    .line 181
    .line 182
    .line 183
    invoke-virtual {v8}, Lorg/json/JSONArray;->length()I

    .line 184
    .line 185
    .line 186
    move-result v6

    .line 187
    new-array v9, v6, [J

    .line 188
    .line 189
    move v10, v1

    .line 190
    :goto_3
    if-ge v10, v6, :cond_7

    .line 191
    .line 192
    invoke-virtual {v8, v10}, Lorg/json/JSONArray;->optLong(I)J

    .line 193
    .line 194
    .line 195
    move-result-wide v11

    .line 196
    aput-wide v11, v9, v10

    .line 197
    .line 198
    add-int/lit8 v10, v10, 0x1

    .line 199
    .line 200
    goto :goto_3

    .line 201
    :cond_7
    invoke-virtual {v2, v7, v9}, Landroid/os/BaseBundle;->putLongArray(Ljava/lang/String;[J)V

    .line 202
    .line 203
    .line 204
    goto :goto_5

    .line 205
    :cond_8
    invoke-static {}, Lcom/google/android/gms/internal/measurement/t5;->a()Z

    .line 206
    .line 207
    .line 208
    iget-object v8, v10, LRe/R0;->g:LRe/j;

    .line 209
    .line 210
    sget-object v9, LRe/I;->V0:LRe/S;

    .line 211
    .line 212
    invoke-virtual {v8, v3, v9}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 213
    .line 214
    .line 215
    move-result v8

    .line 216
    if-eqz v8, :cond_d

    .line 217
    .line 218
    new-instance v8, Lorg/json/JSONArray;

    .line 219
    .line 220
    invoke-virtual {v6, v11}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 221
    .line 222
    .line 223
    move-result-object v6

    .line 224
    invoke-direct {v8, v6}, Lorg/json/JSONArray;-><init>(Ljava/lang/String;)V

    .line 225
    .line 226
    .line 227
    invoke-virtual {v8}, Lorg/json/JSONArray;->length()I

    .line 228
    .line 229
    .line 230
    move-result v6

    .line 231
    new-array v9, v6, [I

    .line 232
    .line 233
    move v10, v1

    .line 234
    :goto_4
    if-ge v10, v6, :cond_9

    .line 235
    .line 236
    invoke-virtual {v8, v10}, Lorg/json/JSONArray;->optInt(I)I

    .line 237
    .line 238
    .line 239
    move-result v11

    .line 240
    aput v11, v9, v10

    .line 241
    .line 242
    add-int/lit8 v10, v10, 0x1

    .line 243
    .line 244
    goto :goto_4

    .line 245
    :cond_9
    invoke-virtual {v2, v7, v9}, Landroid/os/BaseBundle;->putIntArray(Ljava/lang/String;[I)V

    .line 246
    .line 247
    .line 248
    goto :goto_5

    .line 249
    :cond_a
    invoke-virtual {v6, v11}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 250
    .line 251
    .line 252
    move-result-object v6

    .line 253
    invoke-static {v6}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 254
    .line 255
    .line 256
    move-result-wide v8

    .line 257
    invoke-virtual {v2, v7, v8, v9}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 258
    .line 259
    .line 260
    goto :goto_5

    .line 261
    :cond_b
    invoke-virtual {v6, v11}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 262
    .line 263
    .line 264
    move-result-object v6

    .line 265
    invoke-static {v6}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 266
    .line 267
    .line 268
    move-result-wide v8

    .line 269
    invoke-virtual {v2, v7, v8, v9}, Landroid/os/BaseBundle;->putDouble(Ljava/lang/String;D)V

    .line 270
    .line 271
    .line 272
    goto :goto_5

    .line 273
    :cond_c
    invoke-virtual {v6, v11}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 274
    .line 275
    .line 276
    move-result-object v6

    .line 277
    invoke-virtual {v2, v7, v6}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_2
    .catch Lorg/json/JSONException; {:try_start_2 .. :try_end_2} :catch_0
    .catch Ljava/lang/NumberFormatException; {:try_start_2 .. :try_end_2} :catch_0

    .line 278
    .line 279
    .line 280
    goto :goto_5

    .line 281
    :catch_0
    :try_start_3
    invoke-virtual {v0}, LRe/u1;->j()LRe/m0;

    .line 282
    .line 283
    .line 284
    move-result-object v6

    .line 285
    iget-object v6, v6, LRe/m0;->f:LRe/o0;

    .line 286
    .line 287
    const-string v7, "Error reading value from SharedPreferences. Value dropped"

    .line 288
    .line 289
    invoke-virtual {v6, v7}, LRe/o0;->b(Ljava/lang/String;)V

    .line 290
    .line 291
    .line 292
    :cond_d
    :goto_5
    add-int/lit8 v5, v5, 0x1

    .line 293
    .line 294
    goto/16 :goto_0

    .line 295
    .line 296
    :cond_e
    iput-object v2, p0, LRe/z0;->c:Landroid/os/Bundle;
    :try_end_3
    .catch Lorg/json/JSONException; {:try_start_3 .. :try_end_3} :catch_1

    .line 297
    .line 298
    goto :goto_6

    .line 299
    :catch_1
    invoke-virtual {v0}, LRe/u1;->j()LRe/m0;

    .line 300
    .line 301
    .line 302
    move-result-object v0

    .line 303
    const-string v1, "Error loading bundle from SharedPreferences. Values will be lost"

    .line 304
    .line 305
    iget-object v0, v0, LRe/m0;->f:LRe/o0;

    .line 306
    .line 307
    invoke-virtual {v0, v1}, LRe/o0;->b(Ljava/lang/String;)V

    .line 308
    .line 309
    .line 310
    :cond_f
    :goto_6
    iget-object v0, p0, LRe/z0;->c:Landroid/os/Bundle;

    .line 311
    .line 312
    if-nez v0, :cond_10

    .line 313
    .line 314
    iget-object v0, p0, LRe/z0;->b:Landroid/os/Bundle;

    .line 315
    .line 316
    iput-object v0, p0, LRe/z0;->c:Landroid/os/Bundle;

    .line 317
    .line 318
    :cond_10
    new-instance v0, Landroid/os/Bundle;

    .line 319
    .line 320
    iget-object p0, p0, LRe/z0;->c:Landroid/os/Bundle;

    .line 321
    .line 322
    invoke-static {p0}, Lne/m;->h(Ljava/lang/Object;)V

    .line 323
    .line 324
    .line 325
    invoke-direct {v0, p0}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 326
    .line 327
    .line 328
    return-object v0
.end method

.method public final b(Landroid/os/Bundle;)V
    .locals 14

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    new-instance p1, Landroid/os/Bundle;

    .line 4
    .line 5
    invoke-direct {p1}, Landroid/os/Bundle;-><init>()V

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    new-instance v0, Landroid/os/Bundle;

    .line 10
    .line 11
    invoke-direct {v0, p1}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 12
    .line 13
    .line 14
    move-object p1, v0

    .line 15
    :goto_0
    iget-object v0, p0, LRe/z0;->d:LRe/x0;

    .line 16
    .line 17
    invoke-virtual {v0}, LRe/x0;->q()Landroid/content/SharedPreferences;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-interface {v1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {p1}, Landroid/os/BaseBundle;->size()I

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    iget-object v3, p0, LRe/z0;->a:Ljava/lang/String;

    .line 30
    .line 31
    if-nez v2, :cond_1

    .line 32
    .line 33
    invoke-interface {v1, v3}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 34
    .line 35
    .line 36
    goto/16 :goto_4

    .line 37
    .line 38
    :cond_1
    new-instance v2, Lorg/json/JSONArray;

    .line 39
    .line 40
    invoke-direct {v2}, Lorg/json/JSONArray;-><init>()V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p1}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    .line 44
    .line 45
    .line 46
    move-result-object v4

    .line 47
    invoke-interface {v4}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    :cond_2
    :goto_1
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 52
    .line 53
    .line 54
    move-result v5

    .line 55
    if-eqz v5, :cond_c

    .line 56
    .line 57
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v5

    .line 61
    check-cast v5, Ljava/lang/String;

    .line 62
    .line 63
    invoke-virtual {p1, v5}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v6

    .line 67
    if-eqz v6, :cond_2

    .line 68
    .line 69
    :try_start_0
    new-instance v7, Lorg/json/JSONObject;

    .line 70
    .line 71
    invoke-direct {v7}, Lorg/json/JSONObject;-><init>()V

    .line 72
    .line 73
    .line 74
    const-string v8, "n"

    .line 75
    .line 76
    invoke-virtual {v7, v8, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 77
    .line 78
    .line 79
    invoke-static {}, Lcom/google/android/gms/internal/measurement/t5;->a()Z

    .line 80
    .line 81
    .line 82
    iget-object v5, v0, LRe/u1;->a:LRe/R0;

    .line 83
    .line 84
    iget-object v5, v5, LRe/R0;->g:LRe/j;

    .line 85
    .line 86
    sget-object v8, LRe/I;->V0:LRe/S;

    .line 87
    .line 88
    const/4 v9, 0x0

    .line 89
    invoke-virtual {v5, v9, v8}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 90
    .line 91
    .line 92
    move-result v5
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 93
    const-string v8, "Cannot serialize bundle value to SharedPreferences. Type"

    .line 94
    .line 95
    const-string v9, "d"

    .line 96
    .line 97
    const-string v10, "l"

    .line 98
    .line 99
    const-string v11, "s"

    .line 100
    .line 101
    const-string v12, "v"

    .line 102
    .line 103
    const-string v13, "t"

    .line 104
    .line 105
    if-eqz v5, :cond_8

    .line 106
    .line 107
    :try_start_1
    instance-of v5, v6, Ljava/lang/String;

    .line 108
    .line 109
    if-eqz v5, :cond_3

    .line 110
    .line 111
    invoke-static {v6}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v5

    .line 115
    invoke-virtual {v7, v12, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 116
    .line 117
    .line 118
    invoke-virtual {v7, v13, v11}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 119
    .line 120
    .line 121
    goto/16 :goto_2

    .line 122
    .line 123
    :catch_0
    move-exception v5

    .line 124
    goto/16 :goto_3

    .line 125
    .line 126
    :cond_3
    instance-of v5, v6, Ljava/lang/Long;

    .line 127
    .line 128
    if-eqz v5, :cond_4

    .line 129
    .line 130
    invoke-static {v6}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v5

    .line 134
    invoke-virtual {v7, v12, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 135
    .line 136
    .line 137
    invoke-virtual {v7, v13, v10}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 138
    .line 139
    .line 140
    goto :goto_2

    .line 141
    :cond_4
    instance-of v5, v6, [I

    .line 142
    .line 143
    if-eqz v5, :cond_5

    .line 144
    .line 145
    check-cast v6, [I

    .line 146
    .line 147
    invoke-static {v6}, Ljava/util/Arrays;->toString([I)Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v5

    .line 151
    invoke-virtual {v7, v12, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 152
    .line 153
    .line 154
    const-string v5, "ia"

    .line 155
    .line 156
    invoke-virtual {v7, v13, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 157
    .line 158
    .line 159
    goto :goto_2

    .line 160
    :cond_5
    instance-of v5, v6, [J

    .line 161
    .line 162
    if-eqz v5, :cond_6

    .line 163
    .line 164
    check-cast v6, [J

    .line 165
    .line 166
    invoke-static {v6}, Ljava/util/Arrays;->toString([J)Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object v5

    .line 170
    invoke-virtual {v7, v12, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 171
    .line 172
    .line 173
    const-string v5, "la"

    .line 174
    .line 175
    invoke-virtual {v7, v13, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 176
    .line 177
    .line 178
    goto :goto_2

    .line 179
    :cond_6
    instance-of v5, v6, Ljava/lang/Double;

    .line 180
    .line 181
    if-eqz v5, :cond_7

    .line 182
    .line 183
    invoke-static {v6}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object v5

    .line 187
    invoke-virtual {v7, v12, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 188
    .line 189
    .line 190
    invoke-virtual {v7, v13, v9}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 191
    .line 192
    .line 193
    goto :goto_2

    .line 194
    :cond_7
    invoke-virtual {v0}, LRe/u1;->j()LRe/m0;

    .line 195
    .line 196
    .line 197
    move-result-object v5

    .line 198
    iget-object v5, v5, LRe/m0;->f:LRe/o0;

    .line 199
    .line 200
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 201
    .line 202
    .line 203
    move-result-object v6

    .line 204
    invoke-virtual {v5, v6, v8}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 205
    .line 206
    .line 207
    goto/16 :goto_1

    .line 208
    .line 209
    :cond_8
    invoke-static {v6}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 210
    .line 211
    .line 212
    move-result-object v5

    .line 213
    invoke-virtual {v7, v12, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 214
    .line 215
    .line 216
    instance-of v5, v6, Ljava/lang/String;

    .line 217
    .line 218
    if-eqz v5, :cond_9

    .line 219
    .line 220
    invoke-virtual {v7, v13, v11}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 221
    .line 222
    .line 223
    goto :goto_2

    .line 224
    :cond_9
    instance-of v5, v6, Ljava/lang/Long;

    .line 225
    .line 226
    if-eqz v5, :cond_a

    .line 227
    .line 228
    invoke-virtual {v7, v13, v10}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 229
    .line 230
    .line 231
    goto :goto_2

    .line 232
    :cond_a
    instance-of v5, v6, Ljava/lang/Double;

    .line 233
    .line 234
    if-eqz v5, :cond_b

    .line 235
    .line 236
    invoke-virtual {v7, v13, v9}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 237
    .line 238
    .line 239
    :goto_2
    invoke-virtual {v2, v7}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    .line 240
    .line 241
    .line 242
    goto/16 :goto_1

    .line 243
    .line 244
    :cond_b
    invoke-virtual {v0}, LRe/u1;->j()LRe/m0;

    .line 245
    .line 246
    .line 247
    move-result-object v5

    .line 248
    iget-object v5, v5, LRe/m0;->f:LRe/o0;

    .line 249
    .line 250
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 251
    .line 252
    .line 253
    move-result-object v6

    .line 254
    invoke-virtual {v5, v6, v8}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_0

    .line 255
    .line 256
    .line 257
    goto/16 :goto_1

    .line 258
    .line 259
    :goto_3
    invoke-virtual {v0}, LRe/u1;->j()LRe/m0;

    .line 260
    .line 261
    .line 262
    move-result-object v6

    .line 263
    const-string v7, "Cannot serialize bundle value to SharedPreferences"

    .line 264
    .line 265
    iget-object v6, v6, LRe/m0;->f:LRe/o0;

    .line 266
    .line 267
    invoke-virtual {v6, v5, v7}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 268
    .line 269
    .line 270
    goto/16 :goto_1

    .line 271
    .line 272
    :cond_c
    invoke-virtual {v2}, Lorg/json/JSONArray;->toString()Ljava/lang/String;

    .line 273
    .line 274
    .line 275
    move-result-object v0

    .line 276
    invoke-interface {v1, v3, v0}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 277
    .line 278
    .line 279
    :goto_4
    invoke-interface {v1}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 280
    .line 281
    .line 282
    iput-object p1, p0, LRe/z0;->c:Landroid/os/Bundle;

    .line 283
    .line 284
    return-void
.end method
