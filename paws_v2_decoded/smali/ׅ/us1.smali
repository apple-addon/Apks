.class public final Lׅ/us1;
.super Lׅ/cd;
.source "_"


# instance fields
.field public final a:Ljava/util/HashMap;

.field public final b:I

.field public final synthetic d:Lcom/maxmpz/audioplayer/preference/SettingsSearchLayout;

.field public final с:Landroid/content/pm/PackageManager;


# direct methods
.method public constructor <init>(Lcom/maxmpz/audioplayer/preference/SettingsSearchLayout;Landroid/content/Context;Lׅ/u62;Lcom/maxmpz/widget/list/PowerList;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/us1;->d:Lcom/maxmpz/audioplayer/preference/SettingsSearchLayout;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p2, p3, p4, p1}, Lׅ/cd;-><init>(Landroid/content/Context;Lׅ/u62;Lcom/maxmpz/widget/list/PowerList;I)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p2}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    iput-object p1, p0, Lׅ/us1;->с:Landroid/content/pm/PackageManager;

    .line 12
    .line 13
    new-instance p1, Ljava/util/HashMap;

    .line 14
    .line 15
    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 16
    .line 17
    .line 18
    iput-object p1, p0, Lׅ/us1;->a:Ljava/util/HashMap;

    .line 19
    .line 20
    const p1, 0x7f0104ff

    .line 21
    .line 22
    .line 23
    invoke-static {p2, p1}, Lcom/maxmpz/utils/AUtils;->E(Landroid/content/Context;I)I

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    iput p1, p0, Lׅ/us1;->b:I

    .line 28
    .line 29
    return-void
.end method


# virtual methods
.method public final b(Lׅ/yq;)Lׅ/ez0;
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/cd;->о:Lׅ/bf1;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/bf1;->getSettings()Lׅ/bi1;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Lׅ/nc;

    .line 8
    .line 9
    iget-object v2, p1, Lׅ/yq;->В:Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 10
    .line 11
    invoke-direct {v1, v2, v0}, Lׅ/nc;-><init>(Lcom/maxmpz/audioplayer/rest/RestProvider;Lׅ/df1;)V

    .line 12
    .line 13
    .line 14
    iget-object p1, p1, Lׅ/yq;->А:Lׅ/e10;

    .line 15
    .line 16
    invoke-virtual {p1}, Lׅ/e10;->В()Lׅ/d10;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iput-object p1, v1, Lׅ/ez0;->X:Lׅ/a10;

    .line 21
    .line 22
    return-object v1
.end method

.method public final d()J
    .locals 2

    .line 1
    const-wide/16 v0, -0x1

    .line 2
    .line 3
    return-wide v0
.end method

.method public final e(I)Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/cd;->O:Landroid/database/Cursor;

    .line 2
    .line 3
    if-ltz p1, :cond_0

    .line 4
    .line 5
    iget v1, p0, Lׅ/a61;->x:I

    .line 6
    .line 7
    if-ge p1, v1, :cond_0

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-interface {v0, p1}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    invoke-interface {v0}, Landroid/database/Cursor;->getColumnCount()I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    const/4 v1, 0x1

    .line 22
    if-ge v1, p1, :cond_0

    .line 23
    .line 24
    invoke-interface {v0, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    return-object p1

    .line 29
    :cond_0
    const/4 p1, 0x0

    .line 30
    return-object p1
.end method

.method public final o(I)I
    .locals 5

    .line 1
    if-ltz p1, :cond_2

    .line 2
    .line 3
    iget-object v0, p0, Lׅ/cd;->O:Landroid/database/Cursor;

    .line 4
    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    invoke-interface {v0, p1}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-interface {v0, v1}, Landroid/database/Cursor;->getLong(I)J

    .line 15
    .line 16
    .line 17
    move-result-wide v0

    .line 18
    const-wide/16 v2, -0x3

    .line 19
    .line 20
    cmp-long v4, v0, v2

    .line 21
    .line 22
    if-nez v4, :cond_1

    .line 23
    .line 24
    iget v0, p0, Lׅ/a61;->x:I

    .line 25
    .line 26
    add-int/lit8 v0, v0, -0x1

    .line 27
    .line 28
    if-ne p1, v0, :cond_0

    .line 29
    .line 30
    const p1, 0x7f0400cf

    .line 31
    .line 32
    .line 33
    return p1

    .line 34
    :cond_0
    const p1, 0x7f0400d6

    .line 35
    .line 36
    .line 37
    return p1

    .line 38
    :cond_1
    const p1, 0x7f0400b6

    .line 39
    .line 40
    .line 41
    return p1

    .line 42
    :cond_2
    const/4 v0, -0x4

    .line 43
    if-ne p1, v0, :cond_3

    .line 44
    .line 45
    const p1, 0x7f04006e

    .line 46
    .line 47
    .line 48
    return p1

    .line 49
    :cond_3
    invoke-super {p0, p1}, Lׅ/cd;->o(I)I

    .line 50
    .line 51
    .line 52
    move-result p1

    .line 53
    return p1
.end method

.method public final О(Lׅ/s51;Landroid/view/View;II)V
    .locals 10

    .line 1
    instance-of p1, p2, Lׅ/d61;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    move-object p1, p2

    .line 6
    check-cast p1, Lׅ/d61;

    .line 7
    .line 8
    invoke-interface {p1, p4}, Lׅ/d61;->A(I)V

    .line 9
    .line 10
    .line 11
    :cond_0
    const/4 p1, -0x4

    .line 12
    const/4 v0, 0x0

    .line 13
    if-ne p4, p1, :cond_3

    .line 14
    .line 15
    iget-object p1, p0, Lׅ/us1;->d:Lcom/maxmpz/audioplayer/preference/SettingsSearchLayout;

    .line 16
    .line 17
    iget-object p1, p1, Lcom/maxmpz/audioplayer/preference/SettingsSearchLayout;->F:Ljava/lang/String;

    .line 18
    .line 19
    const-string p3, "null cannot be cast to non-null type com.maxmpz.widget.base.FastTextView"

    .line 20
    .line 21
    const p4, 0x7f0d027f

    .line 22
    .line 23
    .line 24
    if-eqz p1, :cond_2

    .line 25
    .line 26
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    if-nez p1, :cond_1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    invoke-virtual {p2, p4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-static {p1, p3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    check-cast p1, Lcom/maxmpz/widget/base/FastTextView;

    .line 41
    .line 42
    const p2, 0x7f080479

    .line 43
    .line 44
    .line 45
    invoke-virtual {p1, p2}, Lcom/maxmpz/widget/base/FastTextView;->G(I)V

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :cond_2
    :goto_0
    invoke-virtual {p2, p4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    invoke-static {p1, p3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    check-cast p1, Lcom/maxmpz/widget/base/FastTextView;

    .line 57
    .line 58
    invoke-virtual {p1, v0}, Lcom/maxmpz/widget/base/FastTextView;->L(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    return-void

    .line 62
    :cond_3
    iget-object p1, p0, Lׅ/cd;->O:Landroid/database/Cursor;

    .line 63
    .line 64
    if-nez p1, :cond_4

    .line 65
    .line 66
    goto/16 :goto_6

    .line 67
    .line 68
    :cond_4
    const v1, 0x7f0400d6

    .line 69
    .line 70
    .line 71
    const-wide/16 v2, -0x3

    .line 72
    .line 73
    const/4 v4, 0x1

    .line 74
    const/4 v5, 0x0

    .line 75
    if-ne p3, v1, :cond_5

    .line 76
    .line 77
    invoke-interface {p1, v5}, Landroid/database/Cursor;->getLong(I)J

    .line 78
    .line 79
    .line 80
    move-result-wide v5

    .line 81
    cmp-long p3, v5, v2

    .line 82
    .line 83
    if-nez p3, :cond_13

    .line 84
    .line 85
    instance-of p3, p2, Lcom/maxmpz/widget/player/list/SeparatorItemView;

    .line 86
    .line 87
    if-eqz p3, :cond_13

    .line 88
    .line 89
    invoke-interface {p1, v4}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    check-cast p2, Lcom/maxmpz/widget/player/list/SeparatorItemView;

    .line 94
    .line 95
    iget p3, p0, Lׅ/us1;->b:I

    .line 96
    .line 97
    invoke-virtual {p2, p4, p1, p3, v0}, Lcom/maxmpz/widget/player/list/SeparatorItemView;->u1(ILjava/lang/String;ILjava/lang/String;)V

    .line 98
    .line 99
    .line 100
    return-void

    .line 101
    :cond_5
    const v1, 0x7f0400cf

    .line 102
    .line 103
    .line 104
    if-ne p3, v1, :cond_6

    .line 105
    .line 106
    invoke-interface {p1, v5}, Landroid/database/Cursor;->getLong(I)J

    .line 107
    .line 108
    .line 109
    move-result-wide v6

    .line 110
    cmp-long p3, v6, v2

    .line 111
    .line 112
    if-nez p3, :cond_13

    .line 113
    .line 114
    instance-of p3, p2, Lcom/maxmpz/widget/player/list/SeparatorItemView;

    .line 115
    .line 116
    if-eqz p3, :cond_13

    .line 117
    .line 118
    invoke-interface {p1, v4}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    check-cast p2, Lcom/maxmpz/widget/player/list/SeparatorItemView;

    .line 123
    .line 124
    invoke-virtual {p2, p4, v0, v5, p1}, Lcom/maxmpz/widget/player/list/SeparatorItemView;->u1(ILjava/lang/String;ILjava/lang/String;)V

    .line 125
    .line 126
    .line 127
    return-void

    .line 128
    :cond_6
    instance-of p3, p2, Lcom/maxmpz/audioplayer/preference/SearchItemView;

    .line 129
    .line 130
    if-eqz p3, :cond_13

    .line 131
    .line 132
    if-ltz p4, :cond_13

    .line 133
    .line 134
    invoke-interface {p1, p4}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 135
    .line 136
    .line 137
    move-result p3

    .line 138
    if-eqz p3, :cond_13

    .line 139
    .line 140
    invoke-interface {p1, v5}, Landroid/database/Cursor;->getLong(I)J

    .line 141
    .line 142
    .line 143
    move-result-wide v1

    .line 144
    const-wide/16 v6, -0x2

    .line 145
    .line 146
    cmp-long p3, v1, v6

    .line 147
    .line 148
    if-nez p3, :cond_7

    .line 149
    .line 150
    goto/16 :goto_6

    .line 151
    .line 152
    :cond_7
    invoke-interface {p1, v4}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object p3

    .line 156
    const/4 v1, 0x2

    .line 157
    invoke-interface {p1, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object v1

    .line 161
    const/4 v2, 0x3

    .line 162
    invoke-interface {p1, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v2

    .line 166
    const/4 v3, 0x4

    .line 167
    invoke-interface {p1, v3}, Landroid/database/Cursor;->getInt(I)I

    .line 168
    .line 169
    .line 170
    move-result v4

    .line 171
    const/4 v6, 0x5

    .line 172
    invoke-interface {p1, v6}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    const/4 v6, 0x6

    .line 176
    invoke-interface {p1, v6}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 177
    .line 178
    .line 179
    move-result-object v7

    .line 180
    const/4 v8, 0x7

    .line 181
    invoke-interface {p1, v8}, Landroid/database/Cursor;->getInt(I)I

    .line 182
    .line 183
    .line 184
    move-result p1

    .line 185
    const/16 v8, 0xa

    .line 186
    .line 187
    if-eq p1, v8, :cond_8

    .line 188
    .line 189
    const/16 v9, 0xb

    .line 190
    .line 191
    if-eq p1, v9, :cond_8

    .line 192
    .line 193
    goto :goto_3

    .line 194
    :cond_8
    const-string p1, "theme_pak="

    .line 195
    .line 196
    invoke-static {v7, p1, v5, v6}, Lkotlin/text/StringsKt;->р(Ljava/lang/CharSequence;Ljava/lang/String;II)I

    .line 197
    .line 198
    .line 199
    move-result p1

    .line 200
    const/4 v6, -0x1

    .line 201
    if-eq p1, v6, :cond_b

    .line 202
    .line 203
    add-int/2addr p1, v8

    .line 204
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 205
    .line 206
    .line 207
    move-result v8

    .line 208
    if-ge p1, v8, :cond_b

    .line 209
    .line 210
    const/16 v8, 0x26

    .line 211
    .line 212
    invoke-static {v7, v8, p1, v3}, Lkotlin/text/StringsKt;->P(Ljava/lang/CharSequence;CII)I

    .line 213
    .line 214
    .line 215
    move-result v3

    .line 216
    if-eq v3, v6, :cond_b

    .line 217
    .line 218
    invoke-virtual {v7, p1, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 219
    .line 220
    .line 221
    move-result-object p1

    .line 222
    iget-object v3, p0, Lׅ/us1;->a:Ljava/util/HashMap;

    .line 223
    .line 224
    invoke-virtual {v3, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 225
    .line 226
    .line 227
    move-result-object v6

    .line 228
    check-cast v6, Landroid/graphics/drawable/Drawable;

    .line 229
    .line 230
    if-nez v6, :cond_a

    .line 231
    .line 232
    :try_start_0
    iget-object v7, p0, Lׅ/us1;->с:Landroid/content/pm/PackageManager;

    .line 233
    .line 234
    invoke-virtual {v7, p1}, Landroid/content/pm/PackageManager;->getApplicationIcon(Ljava/lang/String;)Landroid/graphics/drawable/Drawable;

    .line 235
    .line 236
    .line 237
    move-result-object v7

    .line 238
    invoke-virtual {v7}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 239
    .line 240
    .line 241
    move-result-object v6
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 242
    goto :goto_1

    .line 243
    :catchall_0
    move-exception v7

    .line 244
    invoke-virtual {v7}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 245
    .line 246
    .line 247
    move-result-object v7

    .line 248
    const-string v8, "pak="

    .line 249
    .line 250
    const-string v9, " th="

    .line 251
    .line 252
    invoke-static {v8, p1, v9, v7}, Lׅ/hw1;->Р(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 253
    .line 254
    .line 255
    move-result-object v7

    .line 256
    const-string v8, "SettingsSearchLayout"

    .line 257
    .line 258
    invoke-static {v8, v7, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 259
    .line 260
    .line 261
    :goto_1
    invoke-virtual {v3}, Ljava/util/HashMap;->size()I

    .line 262
    .line 263
    .line 264
    move-result v7

    .line 265
    const/16 v8, 0x40

    .line 266
    .line 267
    if-ge v7, v8, :cond_c

    .line 268
    .line 269
    if-nez v6, :cond_9

    .line 270
    .line 271
    sget-object v7, Lׅ/ox0;->В:Lׅ/bg;

    .line 272
    .line 273
    goto :goto_2

    .line 274
    :cond_9
    move-object v7, v6

    .line 275
    :goto_2
    invoke-virtual {v3, p1, v7}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 276
    .line 277
    .line 278
    goto :goto_4

    .line 279
    :cond_a
    sget-object p1, Lׅ/ox0;->В:Lׅ/bg;

    .line 280
    .line 281
    if-ne v6, p1, :cond_c

    .line 282
    .line 283
    :cond_b
    :goto_3
    move-object v6, v0

    .line 284
    :cond_c
    :goto_4
    check-cast p2, Lcom/maxmpz/audioplayer/preference/SearchItemView;

    .line 285
    .line 286
    iget-object p1, p2, Lcom/maxmpz/audioplayer/preference/SearchItemView;->D:Lcom/maxmpz/widget/base/FastTextView;

    .line 287
    .line 288
    if-eqz p1, :cond_d

    .line 289
    .line 290
    invoke-virtual {p1, v2}, Lcom/maxmpz/widget/base/FastTextView;->L(Ljava/lang/String;)V

    .line 291
    .line 292
    .line 293
    :cond_d
    iput p4, p2, Lcom/maxmpz/audioplayer/preference/SearchItemView;->u:I

    .line 294
    .line 295
    iget-object p1, p2, Lcom/maxmpz/audioplayer/preference/SearchItemView;->w:Lcom/maxmpz/widget/base/FastTextView;

    .line 296
    .line 297
    if-eqz p1, :cond_e

    .line 298
    .line 299
    invoke-virtual {p1, p3}, Lcom/maxmpz/widget/base/FastTextView;->L(Ljava/lang/String;)V

    .line 300
    .line 301
    .line 302
    :cond_e
    iget-object p1, p2, Lcom/maxmpz/audioplayer/preference/SearchItemView;->z:Lcom/maxmpz/widget/base/FastTextView;

    .line 303
    .line 304
    if-eqz p1, :cond_f

    .line 305
    .line 306
    invoke-virtual {p1, v1}, Lcom/maxmpz/widget/base/FastTextView;->L(Ljava/lang/String;)V

    .line 307
    .line 308
    .line 309
    :cond_f
    iget-object p1, p2, Lcom/maxmpz/audioplayer/preference/SearchItemView;->v:Lcom/maxmpz/widget/base/FastTextView;

    .line 310
    .line 311
    if-eqz p1, :cond_12

    .line 312
    .line 313
    if-eqz v6, :cond_10

    .line 314
    .line 315
    invoke-virtual {p1, v6, v5}, Lcom/maxmpz/widget/base/FastTextView;->w(Landroid/graphics/drawable/Drawable;I)V

    .line 316
    .line 317
    .line 318
    goto :goto_5

    .line 319
    :cond_10
    const/high16 p3, 0x10000

    .line 320
    .line 321
    and-int/2addr p3, v4

    .line 322
    if-eqz p3, :cond_11

    .line 323
    .line 324
    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 325
    .line 326
    .line 327
    move-result-object p1

    .line 328
    invoke-static {p1, v4}, Lcom/maxmpz/utils/AUtils;->E(Landroid/content/Context;I)I

    .line 329
    .line 330
    .line 331
    move-result p1

    .line 332
    iget-object p3, p2, Lcom/maxmpz/audioplayer/preference/SearchItemView;->v:Lcom/maxmpz/widget/base/FastTextView;

    .line 333
    .line 334
    invoke-virtual {p3, p1}, Lcom/maxmpz/widget/base/FastTextView;->D(I)V

    .line 335
    .line 336
    .line 337
    goto :goto_5

    .line 338
    :cond_11
    invoke-virtual {p1, v0, v5}, Lcom/maxmpz/widget/base/FastTextView;->w(Landroid/graphics/drawable/Drawable;I)V

    .line 339
    .line 340
    .line 341
    :cond_12
    :goto_5
    invoke-virtual {p2}, Landroid/view/View;->jumpDrawablesToCurrentState()V

    .line 342
    .line 343
    .line 344
    :cond_13
    :goto_6
    return-void
.end method

.method public final с()Lׅ/kl0;
    .locals 8

    .line 1
    iget-object v0, p0, Lׅ/cd;->о:Lׅ/bf1;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/bf1;->getSettings()Lׅ/bi1;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    iget-object v2, p0, Lׅ/us1;->d:Lcom/maxmpz/audioplayer/preference/SettingsSearchLayout;

    .line 12
    .line 13
    iget-object v3, v2, Lcom/maxmpz/audioplayer/preference/SettingsSearchLayout;->F:Ljava/lang/String;

    .line 14
    .line 15
    if-eqz v3, :cond_1

    .line 16
    .line 17
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    if-nez v3, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-virtual {v1}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v1}, Landroid/net/Uri$Builder;->clearQuery()Landroid/net/Uri$Builder;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    const-string v3, "s"

    .line 33
    .line 34
    iget-object v2, v2, Lcom/maxmpz/audioplayer/preference/SettingsSearchLayout;->F:Ljava/lang/String;

    .line 35
    .line 36
    invoke-virtual {v1, v3, v2}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-virtual {v1}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    :cond_1
    :goto_0
    move-object v3, v1

    .line 45
    new-instance v2, Lׅ/in1;

    .line 46
    .line 47
    invoke-virtual {v0}, Lׅ/bf1;->getSettings()Lׅ/bi1;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    const/4 v1, 0x1

    .line 52
    new-array v4, v1, [Lׅ/ai1;

    .line 53
    .line 54
    const/4 v5, 0x0

    .line 55
    aput-object v0, v4, v5

    .line 56
    .line 57
    new-array v0, v1, [[Ljava/lang/String;

    .line 58
    .line 59
    sget-object v1, Lcom/maxmpz/audioplayer/preference/SettingsSearchLayout;->J:[Ljava/lang/String;

    .line 60
    .line 61
    aput-object v1, v0, v5

    .line 62
    .line 63
    const/4 v6, 0x0

    .line 64
    const/4 v7, 0x0

    .line 65
    move-object v5, v0

    .line 66
    invoke-direct/range {v2 .. v7}, Lׅ/in1;-><init>(Landroid/net/Uri;[Lׅ/ai1;[[Ljava/lang/String;Z[I)V

    .line 67
    .line 68
    .line 69
    return-object v2
.end method
