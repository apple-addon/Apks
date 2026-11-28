.class public final synthetic Lk8/E;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/concerts/l;

.field public final synthetic b:Lz0/t0;

.field public final synthetic c:LN8/q;

.field public final synthetic d:Loi/l;

.field public final synthetic e:Loi/l;

.field public final synthetic f:Loi/s;

.field public final synthetic g:Loi/l;

.field public final synthetic h:Loi/l;

.field public final synthetic j:LN8/d;

.field public final synthetic k:Loi/p;

.field public final synthetic l:Loi/q;

.field public final synthetic x:Loi/q;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/concerts/l;Lz0/t0;LN8/q;Loi/l;Loi/l;Loi/s;Loi/l;Loi/l;LN8/d;Loi/p;Loi/q;Loi/q;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lk8/E;->a:Lcom/apple/android/music/concerts/l;

    .line 5
    .line 6
    iput-object p2, p0, Lk8/E;->b:Lz0/t0;

    .line 7
    .line 8
    iput-object p3, p0, Lk8/E;->c:LN8/q;

    .line 9
    .line 10
    iput-object p4, p0, Lk8/E;->d:Loi/l;

    .line 11
    .line 12
    iput-object p5, p0, Lk8/E;->e:Loi/l;

    .line 13
    .line 14
    iput-object p6, p0, Lk8/E;->f:Loi/s;

    .line 15
    .line 16
    iput-object p7, p0, Lk8/E;->g:Loi/l;

    .line 17
    .line 18
    iput-object p8, p0, Lk8/E;->h:Loi/l;

    .line 19
    .line 20
    iput-object p9, p0, Lk8/E;->j:LN8/d;

    .line 21
    .line 22
    iput-object p10, p0, Lk8/E;->k:Loi/p;

    .line 23
    .line 24
    iput-object p11, p0, Lk8/E;->l:Loi/q;

    .line 25
    .line 26
    iput-object p12, p0, Lk8/E;->x:Loi/q;

    .line 27
    .line 28
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 24

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, LU/E;

    .line 6
    .line 7
    const-string v2, "$this$LazyColumn"

    .line 8
    .line 9
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    iget-object v4, v0, Lk8/E;->a:Lcom/apple/android/music/concerts/l;

    .line 13
    .line 14
    move-object v2, v4

    .line 15
    check-cast v2, Lcom/apple/android/music/concerts/l$c;

    .line 16
    .line 17
    iget-object v10, v2, Lcom/apple/android/music/concerts/l$c;->h:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 18
    .line 19
    new-instance v3, Lk8/G;

    .line 20
    .line 21
    invoke-direct {v3, v4}, Lk8/G;-><init>(Lcom/apple/android/music/concerts/l;)V

    .line 22
    .line 23
    .line 24
    new-instance v5, LH0/h;

    .line 25
    .line 26
    const v6, -0x56cfe9ea

    .line 27
    .line 28
    .line 29
    const/4 v14, 0x1

    .line 30
    invoke-direct {v5, v6, v3, v14}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 31
    .line 32
    .line 33
    const/4 v15, 0x0

    .line 34
    const/4 v12, 0x3

    .line 35
    invoke-static {v1, v15, v5, v12}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 36
    .line 37
    .line 38
    new-instance v3, Lk8/K;

    .line 39
    .line 40
    iget-object v6, v0, Lk8/E;->c:LN8/q;

    .line 41
    .line 42
    move-object v11, v4

    .line 43
    iget-object v4, v2, Lcom/apple/android/music/concerts/l$c;->i:Ljava/util/List;

    .line 44
    .line 45
    iget-object v5, v2, Lcom/apple/android/music/concerts/l$c;->g:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 46
    .line 47
    move-object v7, v6

    .line 48
    iget-object v6, v0, Lk8/E;->b:Lz0/t0;

    .line 49
    .line 50
    iget-object v8, v0, Lk8/E;->d:Loi/l;

    .line 51
    .line 52
    iget-object v9, v0, Lk8/E;->e:Loi/l;

    .line 53
    .line 54
    invoke-direct/range {v3 .. v11}, Lk8/K;-><init>(Ljava/util/List;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lz0/t0;LN8/q;Loi/l;Loi/l;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/concerts/l;)V

    .line 55
    .line 56
    .line 57
    new-instance v4, LH0/h;

    .line 58
    .line 59
    const v5, 0x1e96c33f

    .line 60
    .line 61
    .line 62
    invoke-direct {v4, v5, v3, v14}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 63
    .line 64
    .line 65
    invoke-static {v1, v15, v4, v12}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 66
    .line 67
    .line 68
    new-instance v3, Lk8/M;

    .line 69
    .line 70
    iget-object v5, v0, Lk8/E;->f:Loi/s;

    .line 71
    .line 72
    move-object v6, v7

    .line 73
    iget-object v7, v0, Lk8/E;->g:Loi/l;

    .line 74
    .line 75
    move-object v4, v11

    .line 76
    invoke-direct/range {v3 .. v8}, Lk8/M;-><init>(Lcom/apple/android/music/concerts/l;Loi/s;LN8/q;Loi/l;Loi/l;)V

    .line 77
    .line 78
    .line 79
    new-instance v4, LH0/h;

    .line 80
    .line 81
    const v5, -0x43fe5222

    .line 82
    .line 83
    .line 84
    invoke-direct {v4, v5, v3, v14}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 85
    .line 86
    .line 87
    invoke-static {v1, v15, v4, v12}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 88
    .line 89
    .line 90
    iget-object v3, v0, Lk8/E;->j:LN8/d;

    .line 91
    .line 92
    if-eqz v10, :cond_0

    .line 93
    .line 94
    new-instance v4, Lk8/P;

    .line 95
    .line 96
    iget-object v5, v0, Lk8/E;->h:Loi/l;

    .line 97
    .line 98
    invoke-direct {v4, v10, v5, v9, v3}, Lk8/P;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Loi/l;Loi/l;LN8/d;)V

    .line 99
    .line 100
    .line 101
    new-instance v5, LH0/h;

    .line 102
    .line 103
    const v6, -0x757b2865

    .line 104
    .line 105
    .line 106
    invoke-direct {v5, v6, v4, v14}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 107
    .line 108
    .line 109
    invoke-static {v1, v15, v5, v12}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 110
    .line 111
    .line 112
    :cond_0
    iget-object v2, v2, Lcom/apple/android/music/concerts/l$c;->m:Ljava/util/ArrayList;

    .line 113
    .line 114
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 115
    .line 116
    .line 117
    move-result-object v22

    .line 118
    const/4 v2, 0x0

    .line 119
    move/from16 v20, v2

    .line 120
    .line 121
    :goto_0
    invoke-interface/range {v22 .. v22}, Ljava/util/Iterator;->hasNext()Z

    .line 122
    .line 123
    .line 124
    move-result v2

    .line 125
    if-eqz v2, :cond_7

    .line 126
    .line 127
    invoke-interface/range {v22 .. v22}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    move-result-object v2

    .line 131
    add-int/lit8 v23, v20, 0x1

    .line 132
    .line 133
    if-ltz v20, :cond_6

    .line 134
    .line 135
    check-cast v2, Lkotlin/Pair;

    .line 136
    .line 137
    invoke-virtual {v2}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    move-result-object v4

    .line 141
    move-object v6, v4

    .line 142
    check-cast v6, Ljava/lang/String;

    .line 143
    .line 144
    invoke-virtual {v2}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object v2

    .line 148
    move-object/from16 v21, v2

    .line 149
    .line 150
    check-cast v21, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 151
    .line 152
    invoke-virtual/range {v21 .. v21}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 153
    .line 154
    .line 155
    move-result-object v2

    .line 156
    if-eqz v2, :cond_1

    .line 157
    .line 158
    invoke-static {v2}, Lbi/n;->m0([Ljava/lang/Object;)Ljava/util/List;

    .line 159
    .line 160
    .line 161
    move-result-object v2

    .line 162
    move-object/from16 v18, v2

    .line 163
    .line 164
    goto :goto_1

    .line 165
    :cond_1
    move-object/from16 v18, v15

    .line 166
    .line 167
    :goto_1
    invoke-virtual/range {v21 .. v21}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getHref()Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object v2

    .line 171
    move-object/from16 v4, v18

    .line 172
    .line 173
    check-cast v4, Ljava/util/Collection;

    .line 174
    .line 175
    if-eqz v4, :cond_2

    .line 176
    .line 177
    invoke-interface {v4}, Ljava/util/Collection;->isEmpty()Z

    .line 178
    .line 179
    .line 180
    move-result v4

    .line 181
    if-eqz v4, :cond_3

    .line 182
    .line 183
    :cond_2
    move-object/from16 v17, v3

    .line 184
    .line 185
    goto :goto_4

    .line 186
    :cond_3
    invoke-virtual/range {v21 .. v21}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getTitle()Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v4

    .line 190
    if-eqz v2, :cond_5

    .line 191
    .line 192
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 193
    .line 194
    .line 195
    move-result v5

    .line 196
    if-nez v5, :cond_4

    .line 197
    .line 198
    goto :goto_2

    .line 199
    :cond_4
    new-instance v5, Lk8/F;

    .line 200
    .line 201
    iget-object v7, v0, Lk8/E;->k:Loi/p;

    .line 202
    .line 203
    invoke-direct {v5, v7, v6, v2}, Lk8/F;-><init>(Loi/p;Ljava/lang/String;Ljava/lang/String;)V

    .line 204
    .line 205
    .line 206
    move-object v10, v5

    .line 207
    goto :goto_3

    .line 208
    :cond_5
    :goto_2
    move-object v10, v15

    .line 209
    :goto_3
    new-instance v11, LAa/n;

    .line 210
    .line 211
    iget-object v2, v0, Lk8/E;->l:Loi/q;

    .line 212
    .line 213
    const/4 v5, 0x3

    .line 214
    invoke-direct {v11, v2, v5}, LAa/n;-><init>(Ljava/lang/Object;I)V

    .line 215
    .line 216
    .line 217
    move v2, v12

    .line 218
    new-instance v12, LAa/o;

    .line 219
    .line 220
    iget-object v5, v0, Lk8/E;->x:Loi/q;

    .line 221
    .line 222
    const/4 v7, 0x4

    .line 223
    invoke-direct {v12, v5, v7}, LAa/o;-><init>(Ljava/lang/Object;I)V

    .line 224
    .line 225
    .line 226
    const/4 v8, 0x0

    .line 227
    const/4 v9, 0x0

    .line 228
    move v5, v2

    .line 229
    const/4 v2, 0x0

    .line 230
    move-object/from16 v17, v3

    .line 231
    .line 232
    const/4 v3, 0x0

    .line 233
    const/4 v7, 0x0

    .line 234
    const/16 v13, 0x1cb

    .line 235
    .line 236
    move-object/from16 v5, v18

    .line 237
    .line 238
    invoke-static/range {v1 .. v13}, LSb/R3;->a(LU/E;LO0/i;LO0/i;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;LRb/A;IFLoi/a;Loi/q;Loi/p;I)V

    .line 239
    .line 240
    .line 241
    :goto_4
    move-object/from16 v19, v6

    .line 242
    .line 243
    new-instance v16, Lk8/S;

    .line 244
    .line 245
    invoke-direct/range {v16 .. v21}, Lk8/S;-><init>(LN8/d;Ljava/util/List;Ljava/lang/String;ILcom/apple/android/music/mediaapi/models/internals/Relationship;)V

    .line 246
    .line 247
    .line 248
    move-object/from16 v2, v16

    .line 249
    .line 250
    new-instance v3, LH0/h;

    .line 251
    .line 252
    const v4, 0x4a8d4218    # 4628748.0f

    .line 253
    .line 254
    .line 255
    invoke-direct {v3, v4, v2, v14}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 256
    .line 257
    .line 258
    const/4 v2, 0x3

    .line 259
    invoke-static {v1, v15, v3, v2}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 260
    .line 261
    .line 262
    move v12, v2

    .line 263
    move-object/from16 v3, v17

    .line 264
    .line 265
    move/from16 v20, v23

    .line 266
    .line 267
    goto/16 :goto_0

    .line 268
    .line 269
    :cond_6
    invoke-static {}, Lbi/o;->z()V

    .line 270
    .line 271
    .line 272
    throw v15

    .line 273
    :cond_7
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 274
    .line 275
    return-object v0
.end method
