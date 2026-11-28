.class public final synthetic LU5/M;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;I)V
    .locals 0

    .line 1
    iput p2, p0, LU5/M;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LU5/M;->b:Ljava/lang/String;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v1, v0, LU5/M;->a:I

    .line 4
    .line 5
    packed-switch v1, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    const-string v1, "<set-?>"

    .line 9
    .line 10
    iget-object v0, v0, LU5/M;->b:Ljava/lang/String;

    .line 11
    .line 12
    move-object/from16 v2, p1

    .line 13
    .line 14
    check-cast v2, Lo5/a;

    .line 15
    .line 16
    const-string v3, "_connection"

    .line 17
    .line 18
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v3, "SELECT * FROM cached_recommendation WHERE parentId = ?  ORDER BY `index` ASC"

    .line 22
    .line 23
    invoke-interface {v2, v3}, Lo5/a;->J0(Ljava/lang/String;)Lo5/c;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    const/4 v3, 0x1

    .line 28
    :try_start_0
    invoke-interface {v2, v3, v0}, Lo5/c;->J(ILjava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const-string v0, "id"

    .line 32
    .line 33
    invoke-static {v2, v0}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    const-string v3, "type"

    .line 38
    .line 39
    invoke-static {v2, v3}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    const-string v4, "parentId"

    .line 44
    .line 45
    invoke-static {v2, v4}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 46
    .line 47
    .line 48
    move-result v4

    .line 49
    const-string v5, "index"

    .line 50
    .line 51
    invoke-static {v2, v5}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 52
    .line 53
    .line 54
    move-result v5

    .line 55
    const-string v6, "urlParamsHash"

    .line 56
    .line 57
    invoke-static {v2, v6}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 58
    .line 59
    .line 60
    move-result v6

    .line 61
    const-string v7, "expiration"

    .line 62
    .line 63
    invoke-static {v2, v7}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 64
    .line 65
    .line 66
    move-result v7

    .line 67
    const-string v8, "parentExpiration"

    .line 68
    .line 69
    invoke-static {v2, v8}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 70
    .line 71
    .line 72
    move-result v8

    .line 73
    const-string v9, "parentMeta"

    .line 74
    .line 75
    invoke-static {v2, v9}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 76
    .line 77
    .line 78
    move-result v9

    .line 79
    const-string v10, "data"

    .line 80
    .line 81
    invoke-static {v2, v10}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 82
    .line 83
    .line 84
    move-result v10

    .line 85
    const-string v11, "dataSize"

    .line 86
    .line 87
    invoke-static {v2, v11}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 88
    .line 89
    .line 90
    move-result v11

    .line 91
    new-instance v12, Ljava/util/ArrayList;

    .line 92
    .line 93
    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    .line 94
    .line 95
    .line 96
    :goto_0
    invoke-interface {v2}, Lo5/c;->H0()Z

    .line 97
    .line 98
    .line 99
    move-result v13

    .line 100
    if-eqz v13, :cond_5

    .line 101
    .line 102
    new-instance v13, Lp9/b;

    .line 103
    .line 104
    invoke-direct {v13}, Lp9/b;-><init>()V

    .line 105
    .line 106
    .line 107
    invoke-interface {v2, v0}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v14

    .line 111
    invoke-static {v14, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    iput-object v14, v13, Lp9/b;->a:Ljava/lang/String;

    .line 115
    .line 116
    invoke-interface {v2, v3}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v14

    .line 120
    invoke-static {v14, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    iput-object v14, v13, Lp9/b;->b:Ljava/lang/String;

    .line 124
    .line 125
    invoke-interface {v2, v4}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v14

    .line 129
    invoke-static {v14, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    iput-object v14, v13, Lp9/b;->c:Ljava/lang/String;

    .line 133
    .line 134
    invoke-interface {v2, v5}, Lo5/c;->n0(I)J

    .line 135
    .line 136
    .line 137
    move-result-wide v14

    .line 138
    long-to-int v14, v14

    .line 139
    iput v14, v13, Lp9/b;->d:I

    .line 140
    .line 141
    invoke-interface {v2, v6}, Lo5/c;->n0(I)J

    .line 142
    .line 143
    .line 144
    move-result-wide v14

    .line 145
    long-to-int v14, v14

    .line 146
    iput v14, v13, Lp9/b;->e:I

    .line 147
    .line 148
    invoke-interface {v2, v7}, Lo5/c;->N(I)Z

    .line 149
    .line 150
    .line 151
    move-result v14

    .line 152
    const/4 v15, 0x0

    .line 153
    if-eqz v14, :cond_0

    .line 154
    .line 155
    iput-object v15, v13, Lp9/b;->f:Ljava/lang/Long;

    .line 156
    .line 157
    goto :goto_1

    .line 158
    :cond_0
    invoke-interface {v2, v7}, Lo5/c;->n0(I)J

    .line 159
    .line 160
    .line 161
    move-result-wide v16

    .line 162
    invoke-static/range {v16 .. v17}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 163
    .line 164
    .line 165
    move-result-object v14

    .line 166
    iput-object v14, v13, Lp9/b;->f:Ljava/lang/Long;

    .line 167
    .line 168
    :goto_1
    invoke-interface {v2, v8}, Lo5/c;->N(I)Z

    .line 169
    .line 170
    .line 171
    move-result v14

    .line 172
    if-eqz v14, :cond_1

    .line 173
    .line 174
    iput-object v15, v13, Lp9/b;->g:Ljava/lang/Long;

    .line 175
    .line 176
    goto :goto_2

    .line 177
    :cond_1
    invoke-interface {v2, v8}, Lo5/c;->n0(I)J

    .line 178
    .line 179
    .line 180
    move-result-wide v16

    .line 181
    invoke-static/range {v16 .. v17}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 182
    .line 183
    .line 184
    move-result-object v14

    .line 185
    iput-object v14, v13, Lp9/b;->g:Ljava/lang/Long;

    .line 186
    .line 187
    :goto_2
    invoke-interface {v2, v9}, Lo5/c;->N(I)Z

    .line 188
    .line 189
    .line 190
    move-result v14

    .line 191
    if-eqz v14, :cond_2

    .line 192
    .line 193
    iput-object v15, v13, Lp9/b;->h:Ljava/lang/String;

    .line 194
    .line 195
    goto :goto_3

    .line 196
    :cond_2
    invoke-interface {v2, v9}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 197
    .line 198
    .line 199
    move-result-object v14

    .line 200
    iput-object v14, v13, Lp9/b;->h:Ljava/lang/String;

    .line 201
    .line 202
    :goto_3
    invoke-interface {v2, v10}, Lo5/c;->N(I)Z

    .line 203
    .line 204
    .line 205
    move-result v14

    .line 206
    if-eqz v14, :cond_3

    .line 207
    .line 208
    iput-object v15, v13, Lp9/b;->i:Ljava/lang/String;

    .line 209
    .line 210
    goto :goto_4

    .line 211
    :cond_3
    invoke-interface {v2, v10}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 212
    .line 213
    .line 214
    move-result-object v14

    .line 215
    iput-object v14, v13, Lp9/b;->i:Ljava/lang/String;

    .line 216
    .line 217
    :goto_4
    invoke-interface {v2, v11}, Lo5/c;->N(I)Z

    .line 218
    .line 219
    .line 220
    move-result v14

    .line 221
    if-eqz v14, :cond_4

    .line 222
    .line 223
    iput-object v15, v13, Lp9/b;->j:Ljava/lang/Integer;

    .line 224
    .line 225
    goto :goto_5

    .line 226
    :cond_4
    invoke-interface {v2, v11}, Lo5/c;->n0(I)J

    .line 227
    .line 228
    .line 229
    move-result-wide v14

    .line 230
    long-to-int v14, v14

    .line 231
    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 232
    .line 233
    .line 234
    move-result-object v14

    .line 235
    iput-object v14, v13, Lp9/b;->j:Ljava/lang/Integer;

    .line 236
    .line 237
    :goto_5
    invoke-virtual {v12, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 238
    .line 239
    .line 240
    goto/16 :goto_0

    .line 241
    .line 242
    :catchall_0
    move-exception v0

    .line 243
    goto :goto_6

    .line 244
    :cond_5
    invoke-interface {v2}, Ljava/lang/AutoCloseable;->close()V

    .line 245
    .line 246
    .line 247
    return-object v12

    .line 248
    :goto_6
    invoke-interface {v2}, Ljava/lang/AutoCloseable;->close()V

    .line 249
    .line 250
    .line 251
    throw v0

    .line 252
    :pswitch_0
    move-object/from16 v1, p1

    .line 253
    .line 254
    check-cast v1, Lw1/L;

    .line 255
    .line 256
    const-string v2, "$this$semantics"

    .line 257
    .line 258
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 259
    .line 260
    .line 261
    iget-object v0, v0, LU5/M;->b:Ljava/lang/String;

    .line 262
    .line 263
    invoke-static {v0, v1}, Lw1/H;->h(Ljava/lang/String;Lw1/L;)V

    .line 264
    .line 265
    .line 266
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 267
    .line 268
    return-object v0

    .line 269
    :pswitch_1
    iget-object v0, v0, LU5/M;->b:Ljava/lang/String;

    .line 270
    .line 271
    move-object/from16 v1, p1

    .line 272
    .line 273
    check-cast v1, Lo5/a;

    .line 274
    .line 275
    const-string v2, "_connection"

    .line 276
    .line 277
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 278
    .line 279
    .line 280
    const-string v2, "UPDATE workspec SET period_count=period_count+1 WHERE id=?"

    .line 281
    .line 282
    invoke-interface {v1, v2}, Lo5/a;->J0(Ljava/lang/String;)Lo5/c;

    .line 283
    .line 284
    .line 285
    move-result-object v1

    .line 286
    const/4 v2, 0x1

    .line 287
    :try_start_1
    invoke-interface {v1, v2, v0}, Lo5/c;->J(ILjava/lang/String;)V

    .line 288
    .line 289
    .line 290
    invoke-interface {v1}, Lo5/c;->H0()Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 291
    .line 292
    .line 293
    invoke-interface {v1}, Ljava/lang/AutoCloseable;->close()V

    .line 294
    .line 295
    .line 296
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 297
    .line 298
    return-object v0

    .line 299
    :catchall_1
    move-exception v0

    .line 300
    invoke-interface {v1}, Ljava/lang/AutoCloseable;->close()V

    .line 301
    .line 302
    .line 303
    throw v0

    .line 304
    nop

    .line 305
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
