.class public final synthetic LA3/f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LC3/w$a;
.implements Lpg/d;
.implements Lt/a;
.implements LTf/e;
.implements Lv5/p$e;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, LA3/f;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(LJ3/b$a;LI3/e;)V
    .locals 0

    .line 2
    const/4 p1, 0x1

    iput p1, p0, LA3/f;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static a(III)I
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/google/crypto/tink/shaded/protobuf/k;->q1(I)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    add-int/2addr p0, p1

    .line 6
    add-int/2addr p0, p2

    .line 7
    return p0
.end method

.method public static b(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2}, Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;-><init>(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;->value()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static d(Ljava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static f(ILjava/lang/String;)V
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 30

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    move-object/from16 v2, p0

    .line 4
    .line 5
    iget v2, v2, LA3/f;->a:I

    .line 6
    .line 7
    packed-switch v2, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    move-object/from16 v2, p1

    .line 11
    .line 12
    check-cast v2, Ljava/lang/String;

    .line 13
    .line 14
    sget-object v3, LXf/a;->g:LTf/c$a;

    .line 15
    .line 16
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 20
    .line 21
    .line 22
    move-result v4

    .line 23
    sub-int/2addr v4, v1

    .line 24
    :goto_0
    if-ltz v4, :cond_1

    .line 25
    .line 26
    invoke-virtual {v2, v4}, Ljava/lang/String;->charAt(I)C

    .line 27
    .line 28
    .line 29
    move-result v5

    .line 30
    invoke-virtual {v3, v5}, LTf/c$a;->c(C)Z

    .line 31
    .line 32
    .line 33
    move-result v5

    .line 34
    if-nez v5, :cond_0

    .line 35
    .line 36
    move v3, v0

    .line 37
    goto :goto_1

    .line 38
    :cond_0
    add-int/lit8 v4, v4, -0x1

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_1
    move v3, v1

    .line 42
    :goto_1
    if-eqz v3, :cond_2

    .line 43
    .line 44
    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    if-nez v3, :cond_2

    .line 49
    .line 50
    goto :goto_3

    .line 51
    :cond_2
    new-instance v3, Ljava/lang/StringBuilder;

    .line 52
    .line 53
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 54
    .line 55
    .line 56
    move-result v4

    .line 57
    add-int/lit8 v4, v4, 0x10

    .line 58
    .line 59
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 60
    .line 61
    .line 62
    const/16 v4, 0x22

    .line 63
    .line 64
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    :goto_2
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 68
    .line 69
    .line 70
    move-result v5

    .line 71
    if-ge v0, v5, :cond_5

    .line 72
    .line 73
    invoke-virtual {v2, v0}, Ljava/lang/String;->charAt(I)C

    .line 74
    .line 75
    .line 76
    move-result v5

    .line 77
    const/16 v6, 0xd

    .line 78
    .line 79
    const/16 v7, 0x5c

    .line 80
    .line 81
    if-eq v5, v6, :cond_3

    .line 82
    .line 83
    if-eq v5, v7, :cond_3

    .line 84
    .line 85
    if-ne v5, v4, :cond_4

    .line 86
    .line 87
    :cond_3
    invoke-virtual {v3, v7}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    :cond_4
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    add-int/2addr v0, v1

    .line 94
    goto :goto_2

    .line 95
    :cond_5
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v2

    .line 102
    :goto_3
    return-object v2

    .line 103
    :pswitch_0
    move-object/from16 v2, p1

    .line 104
    .line 105
    check-cast v2, Ljava/util/List;

    .line 106
    .line 107
    if-eqz v2, :cond_c

    .line 108
    .line 109
    check-cast v2, Ljava/lang/Iterable;

    .line 110
    .line 111
    new-instance v4, Ljava/util/ArrayList;

    .line 112
    .line 113
    const/16 v5, 0xa

    .line 114
    .line 115
    invoke-static {v2, v5}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 116
    .line 117
    .line 118
    move-result v5

    .line 119
    invoke-direct {v4, v5}, Ljava/util/ArrayList;-><init>(I)V

    .line 120
    .line 121
    .line 122
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 123
    .line 124
    .line 125
    move-result-object v2

    .line 126
    :goto_4
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 127
    .line 128
    .line 129
    move-result v5

    .line 130
    if-eqz v5, :cond_b

    .line 131
    .line 132
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    move-result-object v5

    .line 136
    check-cast v5, LU5/z$c;

    .line 137
    .line 138
    iget-object v6, v5, LU5/z$c;->q:Ljava/util/List;

    .line 139
    .line 140
    move-object v7, v6

    .line 141
    check-cast v7, Ljava/util/Collection;

    .line 142
    .line 143
    invoke-interface {v7}, Ljava/util/Collection;->isEmpty()Z

    .line 144
    .line 145
    .line 146
    move-result v7

    .line 147
    if-nez v7, :cond_6

    .line 148
    .line 149
    invoke-interface {v6, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 150
    .line 151
    .line 152
    move-result-object v6

    .line 153
    check-cast v6, Landroidx/work/b;

    .line 154
    .line 155
    :goto_5
    move-object v12, v6

    .line 156
    goto :goto_6

    .line 157
    :cond_6
    sget-object v6, Landroidx/work/b;->b:Landroidx/work/b;

    .line 158
    .line 159
    goto :goto_5

    .line 160
    :goto_6
    new-instance v7, LM5/C;

    .line 161
    .line 162
    iget-object v6, v5, LU5/z$c;->a:Ljava/lang/String;

    .line 163
    .line 164
    invoke-static {v6}, Ljava/util/UUID;->fromString(Ljava/lang/String;)Ljava/util/UUID;

    .line 165
    .line 166
    .line 167
    move-result-object v8

    .line 168
    const-string v6, "fromString(...)"

    .line 169
    .line 170
    invoke-static {v8, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 171
    .line 172
    .line 173
    new-instance v10, Ljava/util/HashSet;

    .line 174
    .line 175
    iget-object v6, v5, LU5/z$c;->p:Ljava/util/List;

    .line 176
    .line 177
    check-cast v6, Ljava/util/Collection;

    .line 178
    .line 179
    invoke-direct {v10, v6}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 180
    .line 181
    .line 182
    iget-wide v13, v5, LU5/z$c;->e:J

    .line 183
    .line 184
    const-wide/16 v15, 0x0

    .line 185
    .line 186
    cmp-long v6, v13, v15

    .line 187
    .line 188
    if-eqz v6, :cond_7

    .line 189
    .line 190
    new-instance v9, LM5/C$a;

    .line 191
    .line 192
    iget-wide v0, v5, LU5/z$c;->f:J

    .line 193
    .line 194
    invoke-direct {v9, v13, v14, v0, v1}, LM5/C$a;-><init>(JJ)V

    .line 195
    .line 196
    .line 197
    goto :goto_7

    .line 198
    :cond_7
    const/4 v9, 0x0

    .line 199
    :goto_7
    sget-object v0, LM5/C$b;->ENQUEUED:LM5/C$b;

    .line 200
    .line 201
    move-wide/from16 v26, v13

    .line 202
    .line 203
    iget v14, v5, LU5/z$c;->h:I

    .line 204
    .line 205
    move-object/from16 p1, v4

    .line 206
    .line 207
    iget-wide v3, v5, LU5/z$c;->d:J

    .line 208
    .line 209
    iget-object v1, v5, LU5/z$c;->b:LM5/C$b;

    .line 210
    .line 211
    if-ne v1, v0, :cond_a

    .line 212
    .line 213
    sget-object v11, LU5/z;->z:LA3/f;

    .line 214
    .line 215
    if-ne v1, v0, :cond_8

    .line 216
    .line 217
    if-lez v14, :cond_8

    .line 218
    .line 219
    const/4 v13, 0x1

    .line 220
    goto :goto_8

    .line 221
    :cond_8
    const/4 v13, 0x0

    .line 222
    :goto_8
    if-eqz v6, :cond_9

    .line 223
    .line 224
    const/16 v21, 0x1

    .line 225
    .line 226
    goto :goto_9

    .line 227
    :cond_9
    const/16 v21, 0x0

    .line 228
    .line 229
    :goto_9
    iget-object v15, v5, LU5/z$c;->i:LM5/a;

    .line 230
    .line 231
    iget-wide v0, v5, LU5/z$c;->j:J

    .line 232
    .line 233
    move-wide/from16 v16, v0

    .line 234
    .line 235
    iget-wide v0, v5, LU5/z$c;->k:J

    .line 236
    .line 237
    iget v6, v5, LU5/z$c;->l:I

    .line 238
    .line 239
    move-wide/from16 v18, v0

    .line 240
    .line 241
    iget-wide v0, v5, LU5/z$c;->f:J

    .line 242
    .line 243
    move-wide/from16 v24, v0

    .line 244
    .line 245
    iget-wide v0, v5, LU5/z$c;->n:J

    .line 246
    .line 247
    move-wide/from16 v28, v0

    .line 248
    .line 249
    move-wide/from16 v22, v3

    .line 250
    .line 251
    move/from16 v20, v6

    .line 252
    .line 253
    invoke-static/range {v13 .. v29}, LU5/z$a;->a(ZILM5/a;JJIZJJJJ)J

    .line 254
    .line 255
    .line 256
    move-result-wide v0

    .line 257
    move-wide/from16 v16, v22

    .line 258
    .line 259
    :goto_a
    move-wide/from16 v19, v0

    .line 260
    .line 261
    goto :goto_b

    .line 262
    :cond_a
    move-wide/from16 v16, v3

    .line 263
    .line 264
    const-wide v0, 0x7fffffffffffffffL

    .line 265
    .line 266
    .line 267
    .line 268
    .line 269
    goto :goto_a

    .line 270
    :goto_b
    iget-object v15, v5, LU5/z$c;->g:LM5/e;

    .line 271
    .line 272
    iget-object v11, v5, LU5/z$c;->c:Landroidx/work/b;

    .line 273
    .line 274
    iget v0, v5, LU5/z$c;->o:I

    .line 275
    .line 276
    move-object/from16 v18, v9

    .line 277
    .line 278
    iget-object v9, v5, LU5/z$c;->b:LM5/C$b;

    .line 279
    .line 280
    iget v1, v5, LU5/z$c;->m:I

    .line 281
    .line 282
    move/from16 v21, v0

    .line 283
    .line 284
    move v13, v14

    .line 285
    move v14, v1

    .line 286
    invoke-direct/range {v7 .. v21}, LM5/C;-><init>(Ljava/util/UUID;LM5/C$b;Ljava/util/HashSet;Landroidx/work/b;Landroidx/work/b;IILM5/e;JLM5/C$a;JI)V

    .line 287
    .line 288
    .line 289
    move-object/from16 v0, p1

    .line 290
    .line 291
    invoke-virtual {v0, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 292
    .line 293
    .line 294
    move-object v4, v0

    .line 295
    const/4 v0, 0x0

    .line 296
    const/4 v1, 0x1

    .line 297
    goto/16 :goto_4

    .line 298
    .line 299
    :cond_b
    move-object v0, v4

    .line 300
    move-object v3, v0

    .line 301
    goto :goto_c

    .line 302
    :cond_c
    const/4 v3, 0x0

    .line 303
    :goto_c
    return-object v3

    .line 304
    nop

    .line 305
    :pswitch_data_0
    .packed-switch 0x3
        :pswitch_0
    .end packed-switch
.end method

.method public c(Lpg/v;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-static {p1}, Lcom/google/firebase/installations/FirebaseInstallationsRegistrar;->a(Lpg/v;)LQg/g;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public e(Lv5/p$d;Lv5/p;)V
    .locals 0

    .line 1
    invoke-interface {p1}, Lv5/p$d;->a()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public invoke(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, LJ3/b;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    return-void
.end method
