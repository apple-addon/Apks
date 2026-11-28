.class public final Le3/d;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Landroid/widget/RemoteViews;LZ2/o1;ILjava/lang/String;Ll3/f;II)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p2

    .line 6
    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    move-object/from16 v4, p4

    .line 10
    .line 11
    move/from16 v5, p5

    .line 12
    .line 13
    const v6, 0x7fffffff

    .line 14
    .line 15
    .line 16
    if-eq v5, v6, :cond_0

    .line 17
    .line 18
    const-string v6, "setMaxLines"

    .line 19
    .line 20
    invoke-virtual {v0, v2, v6, v5}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 21
    .line 22
    .line 23
    :cond_0
    if-nez v4, :cond_1

    .line 24
    .line 25
    invoke-virtual {v0, v2, v3}, Landroid/widget/RemoteViews;->setTextViewText(ILjava/lang/CharSequence;)V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :cond_1
    new-instance v5, Landroid/text/SpannableString;

    .line 30
    .line 31
    invoke-direct {v5, v3}, Landroid/text/SpannableString;-><init>(Ljava/lang/CharSequence;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v5}, Landroid/text/SpannableString;->length()I

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    const/4 v6, 0x2

    .line 39
    iget-object v7, v4, Ll3/f;->b:LO1/p;

    .line 40
    .line 41
    if-eqz v7, :cond_3

    .line 42
    .line 43
    iget-wide v7, v7, LO1/p;->a:J

    .line 44
    .line 45
    invoke-static {v7, v8}, LO1/p;->d(J)Z

    .line 46
    .line 47
    .line 48
    move-result v9

    .line 49
    if-eqz v9, :cond_2

    .line 50
    .line 51
    invoke-static {v7, v8}, LO1/p;->c(J)F

    .line 52
    .line 53
    .line 54
    move-result v7

    .line 55
    invoke-virtual {v0, v2, v6, v7}, Landroid/widget/RemoteViews;->setTextViewTextSize(IIF)V

    .line 56
    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_2
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 60
    .line 61
    const-string v1, "Only Sp is currently supported for font sizes"

    .line 62
    .line 63
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    throw v0

    .line 67
    :cond_3
    :goto_0
    new-instance v7, Ljava/util/ArrayList;

    .line 68
    .line 69
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 70
    .line 71
    .line 72
    iget-object v8, v1, LZ2/o1;->a:Landroid/content/Context;

    .line 73
    .line 74
    iget-object v9, v4, Ll3/f;->c:Ll3/b;

    .line 75
    .line 76
    if-eqz v9, :cond_6

    .line 77
    .line 78
    const/16 v10, 0x2bc

    .line 79
    .line 80
    iget v9, v9, Ll3/b;->a:I

    .line 81
    .line 82
    if-ne v9, v10, :cond_4

    .line 83
    .line 84
    const v9, 0x7f1501ff

    .line 85
    .line 86
    .line 87
    goto :goto_1

    .line 88
    :cond_4
    const/16 v10, 0x1f4

    .line 89
    .line 90
    if-ne v9, v10, :cond_5

    .line 91
    .line 92
    const v9, 0x7f150201

    .line 93
    .line 94
    .line 95
    goto :goto_1

    .line 96
    :cond_5
    const v9, 0x7f150202

    .line 97
    .line 98
    .line 99
    :goto_1
    new-instance v10, Landroid/text/style/TextAppearanceSpan;

    .line 100
    .line 101
    invoke-direct {v10, v8, v9}, Landroid/text/style/TextAppearanceSpan;-><init>(Landroid/content/Context;I)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {v7, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    :cond_6
    const/16 v9, 0x1f

    .line 108
    .line 109
    iget-object v10, v4, Ll3/f;->d:Ll3/c;

    .line 110
    .line 111
    if-eqz v10, :cond_15

    .line 112
    .line 113
    sget v11, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 114
    .line 115
    const/4 v12, 0x4

    .line 116
    const/4 v13, 0x5

    .line 117
    const/4 v14, 0x3

    .line 118
    const/4 v15, 0x1

    .line 119
    iget v10, v10, Ll3/c;->a:I

    .line 120
    .line 121
    if-lt v11, v9, :cond_d

    .line 122
    .line 123
    if-ne v10, v14, :cond_7

    .line 124
    .line 125
    move v13, v15

    .line 126
    goto :goto_2

    .line 127
    :cond_7
    if-ne v10, v15, :cond_8

    .line 128
    .line 129
    move v13, v14

    .line 130
    goto :goto_2

    .line 131
    :cond_8
    if-ne v10, v6, :cond_9

    .line 132
    .line 133
    goto :goto_2

    .line 134
    :cond_9
    const v1, 0x800003

    .line 135
    .line 136
    .line 137
    if-ne v10, v12, :cond_b

    .line 138
    .line 139
    :cond_a
    move v13, v1

    .line 140
    goto :goto_2

    .line 141
    :cond_b
    if-ne v10, v13, :cond_a

    .line 142
    .line 143
    const v13, 0x800005

    .line 144
    .line 145
    .line 146
    :goto_2
    or-int v1, v13, p6

    .line 147
    .line 148
    if-lt v11, v9, :cond_c

    .line 149
    .line 150
    const-string v6, "setGravity"

    .line 151
    .line 152
    invoke-virtual {v0, v2, v6, v1}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    .line 153
    .line 154
    .line 155
    goto :goto_4

    .line 156
    :cond_c
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 157
    .line 158
    const-string v1, "setGravity is only available on SDK 31 and higher"

    .line 159
    .line 160
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 161
    .line 162
    .line 163
    throw v0

    .line 164
    :cond_d
    new-instance v11, Landroid/text/style/AlignmentSpan$Standard;

    .line 165
    .line 166
    if-ne v10, v14, :cond_e

    .line 167
    .line 168
    sget-object v1, Landroid/text/Layout$Alignment;->ALIGN_CENTER:Landroid/text/Layout$Alignment;

    .line 169
    .line 170
    goto :goto_3

    .line 171
    :cond_e
    iget-boolean v1, v1, LZ2/o1;->c:Z

    .line 172
    .line 173
    if-ne v10, v15, :cond_10

    .line 174
    .line 175
    if-eqz v1, :cond_f

    .line 176
    .line 177
    sget-object v1, Landroid/text/Layout$Alignment;->ALIGN_OPPOSITE:Landroid/text/Layout$Alignment;

    .line 178
    .line 179
    goto :goto_3

    .line 180
    :cond_f
    sget-object v1, Landroid/text/Layout$Alignment;->ALIGN_NORMAL:Landroid/text/Layout$Alignment;

    .line 181
    .line 182
    goto :goto_3

    .line 183
    :cond_10
    if-ne v10, v6, :cond_12

    .line 184
    .line 185
    if-eqz v1, :cond_11

    .line 186
    .line 187
    sget-object v1, Landroid/text/Layout$Alignment;->ALIGN_NORMAL:Landroid/text/Layout$Alignment;

    .line 188
    .line 189
    goto :goto_3

    .line 190
    :cond_11
    sget-object v1, Landroid/text/Layout$Alignment;->ALIGN_OPPOSITE:Landroid/text/Layout$Alignment;

    .line 191
    .line 192
    goto :goto_3

    .line 193
    :cond_12
    if-ne v10, v12, :cond_13

    .line 194
    .line 195
    sget-object v1, Landroid/text/Layout$Alignment;->ALIGN_NORMAL:Landroid/text/Layout$Alignment;

    .line 196
    .line 197
    goto :goto_3

    .line 198
    :cond_13
    if-ne v10, v13, :cond_14

    .line 199
    .line 200
    sget-object v1, Landroid/text/Layout$Alignment;->ALIGN_OPPOSITE:Landroid/text/Layout$Alignment;

    .line 201
    .line 202
    goto :goto_3

    .line 203
    :cond_14
    sget-object v1, Landroid/text/Layout$Alignment;->ALIGN_NORMAL:Landroid/text/Layout$Alignment;

    .line 204
    .line 205
    :goto_3
    invoke-direct {v11, v1}, Landroid/text/style/AlignmentSpan$Standard;-><init>(Landroid/text/Layout$Alignment;)V

    .line 206
    .line 207
    .line 208
    invoke-virtual {v7, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 209
    .line 210
    .line 211
    :cond_15
    :goto_4
    invoke-virtual {v7}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 212
    .line 213
    .line 214
    move-result-object v1

    .line 215
    :goto_5
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 216
    .line 217
    .line 218
    move-result v6

    .line 219
    if-eqz v6, :cond_16

    .line 220
    .line 221
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 222
    .line 223
    .line 224
    move-result-object v6

    .line 225
    check-cast v6, Landroid/text/ParcelableSpan;

    .line 226
    .line 227
    const/4 v7, 0x0

    .line 228
    const/16 v10, 0x11

    .line 229
    .line 230
    invoke-virtual {v5, v6, v7, v3, v10}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 231
    .line 232
    .line 233
    goto :goto_5

    .line 234
    :cond_16
    invoke-virtual {v0, v2, v5}, Landroid/widget/RemoteViews;->setTextViewText(ILjava/lang/CharSequence;)V

    .line 235
    .line 236
    .line 237
    iget-object v1, v4, Ll3/f;->a:Lm3/a;

    .line 238
    .line 239
    instance-of v3, v1, Lm3/c;

    .line 240
    .line 241
    if-eqz v3, :cond_17

    .line 242
    .line 243
    check-cast v1, Lm3/c;

    .line 244
    .line 245
    iget-wide v3, v1, Lm3/c;->a:J

    .line 246
    .line 247
    invoke-static {v3, v4}, LF3/m;->L(J)I

    .line 248
    .line 249
    .line 250
    move-result v1

    .line 251
    invoke-virtual {v0, v2, v1}, Landroid/widget/RemoteViews;->setTextColor(II)V

    .line 252
    .line 253
    .line 254
    return-void

    .line 255
    :cond_17
    instance-of v3, v1, Lm3/d;

    .line 256
    .line 257
    const-string v4, "setTextColor"

    .line 258
    .line 259
    if-eqz v3, :cond_19

    .line 260
    .line 261
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 262
    .line 263
    if-lt v3, v9, :cond_18

    .line 264
    .line 265
    check-cast v1, Lm3/d;

    .line 266
    .line 267
    iget v1, v1, Lm3/d;->a:I

    .line 268
    .line 269
    invoke-static {v0, v2, v4, v1}, LB2/d;->g(Landroid/widget/RemoteViews;ILjava/lang/String;I)V

    .line 270
    .line 271
    .line 272
    return-void

    .line 273
    :cond_18
    check-cast v1, Lm3/d;

    .line 274
    .line 275
    iget v1, v1, Lm3/d;->a:I

    .line 276
    .line 277
    invoke-virtual {v8, v1}, Landroid/content/Context;->getColor(I)I

    .line 278
    .line 279
    .line 280
    move-result v1

    .line 281
    invoke-static {v1}, LF3/m;->c(I)J

    .line 282
    .line 283
    .line 284
    move-result-wide v3

    .line 285
    invoke-static {v3, v4}, LF3/m;->L(J)I

    .line 286
    .line 287
    .line 288
    move-result v1

    .line 289
    invoke-virtual {v0, v2, v1}, Landroid/widget/RemoteViews;->setTextColor(II)V

    .line 290
    .line 291
    .line 292
    return-void

    .line 293
    :cond_19
    instance-of v3, v1, Lf3/c;

    .line 294
    .line 295
    if-eqz v3, :cond_1b

    .line 296
    .line 297
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 298
    .line 299
    if-lt v3, v9, :cond_1a

    .line 300
    .line 301
    check-cast v1, Lf3/c;

    .line 302
    .line 303
    iget-wide v5, v1, Lf3/c;->a:J

    .line 304
    .line 305
    invoke-static {v5, v6}, LF3/m;->L(J)I

    .line 306
    .line 307
    .line 308
    move-result v3

    .line 309
    iget-wide v5, v1, Lf3/c;->b:J

    .line 310
    .line 311
    invoke-static {v5, v6}, LF3/m;->L(J)I

    .line 312
    .line 313
    .line 314
    move-result v1

    .line 315
    invoke-static {v0, v2, v4, v3, v1}, LB2/d;->f(Landroid/widget/RemoteViews;ILjava/lang/String;II)V

    .line 316
    .line 317
    .line 318
    return-void

    .line 319
    :cond_1a
    check-cast v1, Lf3/c;

    .line 320
    .line 321
    invoke-virtual {v1, v8}, Lf3/c;->a(Landroid/content/Context;)J

    .line 322
    .line 323
    .line 324
    move-result-wide v3

    .line 325
    invoke-static {v3, v4}, LF3/m;->L(J)I

    .line 326
    .line 327
    .line 328
    move-result v1

    .line 329
    invoke-virtual {v0, v2, v1}, Landroid/widget/RemoteViews;->setTextColor(II)V

    .line 330
    .line 331
    .line 332
    return-void

    .line 333
    :cond_1b
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 334
    .line 335
    .line 336
    return-void
.end method
