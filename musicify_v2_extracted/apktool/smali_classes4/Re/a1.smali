.class public final synthetic LRe/a1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public synthetic a:LRe/V0;

.field public synthetic b:Landroid/os/Bundle;

.field public synthetic c:Ljava/lang/String;

.field public synthetic d:LRe/k4;


# virtual methods
.method public final run()V
    .locals 15

    .line 1
    iget-object v0, p0, LRe/a1;->a:LRe/V0;

    .line 2
    .line 3
    iget-object v1, v0, LRe/V0;->f:LRe/c4;

    .line 4
    .line 5
    invoke-virtual {v1}, LRe/c4;->Y()LRe/j;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    sget-object v2, LRe/I;->c1:LRe/S;

    .line 10
    .line 11
    const/4 v3, 0x0

    .line 12
    invoke-virtual {v1, v3, v2}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    iget-object v2, v0, LRe/V0;->f:LRe/c4;

    .line 17
    .line 18
    invoke-virtual {v2}, LRe/c4;->Y()LRe/j;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    sget-object v4, LRe/I;->e1:LRe/S;

    .line 23
    .line 24
    invoke-virtual {v0, v3, v4}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 25
    .line 26
    .line 27
    move-result v4

    .line 28
    iget-object v14, p0, LRe/a1;->b:Landroid/os/Bundle;

    .line 29
    .line 30
    invoke-virtual {v14}, Landroid/os/BaseBundle;->isEmpty()Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    iget-object v8, p0, LRe/a1;->c:Ljava/lang/String;

    .line 35
    .line 36
    if-eqz v0, :cond_0

    .line 37
    .line 38
    if-eqz v1, :cond_0

    .line 39
    .line 40
    iget-object p0, v2, LRe/c4;->c:LRe/o;

    .line 41
    .line 42
    invoke-static {p0}, LRe/c4;->t(LRe/Y3;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p0}, LRe/u1;->g()V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0}, LRe/Y3;->m()V

    .line 49
    .line 50
    .line 51
    :try_start_0
    invoke-virtual {p0}, LRe/o;->p()Landroid/database/sqlite/SQLiteDatabase;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    const-string v1, "delete from default_event_params where app_id=?"

    .line 56
    .line 57
    filled-new-array {v8}, [Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    invoke-virtual {v0, v1, v2}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;[Ljava/lang/Object;)V
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 62
    .line 63
    .line 64
    return-void

    .line 65
    :catch_0
    move-exception v0

    .line 66
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    const-string v1, "Error clearing default event params"

    .line 71
    .line 72
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 73
    .line 74
    invoke-virtual {p0, v0, v1}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    goto/16 :goto_1

    .line 78
    .line 79
    :cond_0
    iget-object v1, v2, LRe/c4;->c:LRe/o;

    .line 80
    .line 81
    invoke-static {v1}, LRe/c4;->t(LRe/Y3;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v1}, LRe/u1;->g()V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v1}, LRe/Y3;->m()V

    .line 88
    .line 89
    .line 90
    new-instance v5, LRe/D;

    .line 91
    .line 92
    const-string v7, ""

    .line 93
    .line 94
    const-string v9, "dep"

    .line 95
    .line 96
    iget-object v6, v1, LRe/u1;->a:LRe/R0;

    .line 97
    .line 98
    const-wide/16 v10, 0x0

    .line 99
    .line 100
    const-wide/16 v12, 0x0

    .line 101
    .line 102
    invoke-direct/range {v5 .. v14}, LRe/D;-><init>(LRe/R0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJLandroid/os/Bundle;)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {v1}, LRe/T3;->h()LRe/j4;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    invoke-virtual {v0, v5}, LRe/j4;->w(LRe/D;)Lcom/google/android/gms/internal/measurement/J1;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/Q2;->j()[B

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    invoke-virtual {v1}, LRe/u1;->j()LRe/m0;

    .line 118
    .line 119
    .line 120
    move-result-object v5

    .line 121
    iget-object v6, v1, LRe/u1;->a:LRe/R0;

    .line 122
    .line 123
    iget-object v6, v6, LRe/R0;->y:LRe/f0;

    .line 124
    .line 125
    invoke-virtual {v6, v8}, LRe/f0;->c(Ljava/lang/String;)Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v6

    .line 129
    array-length v7, v0

    .line 130
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 131
    .line 132
    .line 133
    move-result-object v7

    .line 134
    iget-object v5, v5, LRe/m0;->H:LRe/o0;

    .line 135
    .line 136
    const-string v9, "Saving default event parameters, appId, data size"

    .line 137
    .line 138
    invoke-virtual {v5, v9, v6, v7}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 139
    .line 140
    .line 141
    new-instance v5, Landroid/content/ContentValues;

    .line 142
    .line 143
    invoke-direct {v5}, Landroid/content/ContentValues;-><init>()V

    .line 144
    .line 145
    .line 146
    const-string v6, "app_id"

    .line 147
    .line 148
    invoke-virtual {v5, v6, v8}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 149
    .line 150
    .line 151
    const-string v6, "parameters"

    .line 152
    .line 153
    invoke-virtual {v5, v6, v0}, Landroid/content/ContentValues;->put(Ljava/lang/String;[B)V

    .line 154
    .line 155
    .line 156
    :try_start_1
    invoke-virtual {v1}, LRe/o;->p()Landroid/database/sqlite/SQLiteDatabase;

    .line 157
    .line 158
    .line 159
    move-result-object v0

    .line 160
    const-string v6, "default_event_params"

    .line 161
    .line 162
    const/4 v7, 0x5

    .line 163
    invoke-virtual {v0, v6, v3, v5, v7}, Landroid/database/sqlite/SQLiteDatabase;->insertWithOnConflict(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;I)J

    .line 164
    .line 165
    .line 166
    move-result-wide v5

    .line 167
    const-wide/16 v9, -0x1

    .line 168
    .line 169
    cmp-long v0, v5, v9

    .line 170
    .line 171
    if-nez v0, :cond_1

    .line 172
    .line 173
    invoke-virtual {v1}, LRe/u1;->j()LRe/m0;

    .line 174
    .line 175
    .line 176
    move-result-object v0

    .line 177
    iget-object v0, v0, LRe/m0;->f:LRe/o0;

    .line 178
    .line 179
    const-string v5, "Failed to insert default event parameters (got -1). appId"

    .line 180
    .line 181
    invoke-static {v8}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 182
    .line 183
    .line 184
    move-result-object v6

    .line 185
    invoke-virtual {v0, v6, v5}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_1
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_1 .. :try_end_1} :catch_1

    .line 186
    .line 187
    .line 188
    goto :goto_0

    .line 189
    :catch_1
    move-exception v0

    .line 190
    invoke-virtual {v1}, LRe/u1;->j()LRe/m0;

    .line 191
    .line 192
    .line 193
    move-result-object v1

    .line 194
    invoke-static {v8}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 195
    .line 196
    .line 197
    move-result-object v5

    .line 198
    iget-object v1, v1, LRe/m0;->f:LRe/o0;

    .line 199
    .line 200
    const-string v6, "Error storing default event parameters. appId"

    .line 201
    .line 202
    invoke-virtual {v1, v6, v5, v0}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 203
    .line 204
    .line 205
    :cond_1
    :goto_0
    iget-object v1, v2, LRe/c4;->c:LRe/o;

    .line 206
    .line 207
    invoke-static {v1}, LRe/c4;->t(LRe/Y3;)V

    .line 208
    .line 209
    .line 210
    iget-object p0, p0, LRe/a1;->d:LRe/k4;

    .line 211
    .line 212
    iget-wide v5, p0, LRe/k4;->h0:J

    .line 213
    .line 214
    iget-object v0, v1, LRe/u1;->a:LRe/R0;

    .line 215
    .line 216
    iget-object v7, v0, LRe/R0;->g:LRe/j;

    .line 217
    .line 218
    sget-object v9, LRe/I;->e1:LRe/S;

    .line 219
    .line 220
    invoke-virtual {v7, v3, v9}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 221
    .line 222
    .line 223
    move-result v7

    .line 224
    if-nez v7, :cond_2

    .line 225
    .line 226
    iget-object v0, v0, LRe/R0;->H:Lse/a;

    .line 227
    .line 228
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 229
    .line 230
    .line 231
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 232
    .line 233
    .line 234
    move-result-wide v9

    .line 235
    const-wide/16 v11, 0x3a98

    .line 236
    .line 237
    add-long/2addr v11, v5

    .line 238
    cmp-long v0, v9, v11

    .line 239
    .line 240
    if-lez v0, :cond_2

    .line 241
    .line 242
    goto :goto_1

    .line 243
    :cond_2
    :try_start_2
    const-string v0, "select count(*) from raw_events where app_id=? and timestamp >= ? and name not like \'!_%\' escape \'!\' limit 1;"

    .line 244
    .line 245
    invoke-static {v5, v6}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 246
    .line 247
    .line 248
    move-result-object v7

    .line 249
    filled-new-array {v8, v7}, [Ljava/lang/String;

    .line 250
    .line 251
    .line 252
    move-result-object v7

    .line 253
    const-wide/16 v9, 0x0

    .line 254
    .line 255
    invoke-virtual {v1, v9, v10, v0, v7}, LRe/o;->r(JLjava/lang/String;[Ljava/lang/String;)J

    .line 256
    .line 257
    .line 258
    move-result-wide v11

    .line 259
    cmp-long v0, v11, v9

    .line 260
    .line 261
    if-lez v0, :cond_3

    .line 262
    .line 263
    goto :goto_1

    .line 264
    :cond_3
    const-string v0, "select count(*) from raw_events where app_id=? and timestamp >= ? and name like \'!_%\' escape \'!\' limit 1;"

    .line 265
    .line 266
    invoke-static {v5, v6}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 267
    .line 268
    .line 269
    move-result-object v5

    .line 270
    filled-new-array {v8, v5}, [Ljava/lang/String;

    .line 271
    .line 272
    .line 273
    move-result-object v5

    .line 274
    invoke-virtual {v1, v9, v10, v0, v5}, LRe/o;->r(JLjava/lang/String;[Ljava/lang/String;)J

    .line 275
    .line 276
    .line 277
    move-result-wide v0
    :try_end_2
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_2 .. :try_end_2} :catch_2

    .line 278
    cmp-long v0, v0, v9

    .line 279
    .line 280
    if-lez v0, :cond_5

    .line 281
    .line 282
    if-eqz v4, :cond_4

    .line 283
    .line 284
    iget-object v0, v2, LRe/c4;->c:LRe/o;

    .line 285
    .line 286
    invoke-static {v0}, LRe/c4;->t(LRe/Y3;)V

    .line 287
    .line 288
    .line 289
    iget-wide v1, p0, LRe/k4;->h0:J

    .line 290
    .line 291
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 292
    .line 293
    .line 294
    move-result-object p0

    .line 295
    invoke-virtual {v0, v8, p0, v3, v14}, LRe/o;->M(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 296
    .line 297
    .line 298
    goto :goto_1

    .line 299
    :cond_4
    iget-object p0, v2, LRe/c4;->c:LRe/o;

    .line 300
    .line 301
    invoke-static {p0}, LRe/c4;->t(LRe/Y3;)V

    .line 302
    .line 303
    .line 304
    invoke-virtual {p0, v8, v3, v3, v14}, LRe/o;->M(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 305
    .line 306
    .line 307
    goto :goto_1

    .line 308
    :catch_2
    move-exception v0

    .line 309
    move-object p0, v0

    .line 310
    invoke-virtual {v1}, LRe/u1;->j()LRe/m0;

    .line 311
    .line 312
    .line 313
    move-result-object v0

    .line 314
    const-string v1, "Error checking backfill conditions"

    .line 315
    .line 316
    iget-object v0, v0, LRe/m0;->f:LRe/o0;

    .line 317
    .line 318
    invoke-virtual {v0, p0, v1}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 319
    .line 320
    .line 321
    :cond_5
    :goto_1
    return-void
.end method
