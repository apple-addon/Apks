.class public final Lׅ/mv0;
.super Landroid/widget/BaseAdapter;
.source "_"

# interfaces
.implements Landroid/widget/ListAdapter;


# instance fields
.field public A:Landroid/graphics/drawable/Drawable;

.field public B:I

.field public final K:Lׅ/bd;

.field public final X:I

.field public final x:F

.field public final y:F

.field public А:Landroid/graphics/drawable/Drawable;

.field public final В:Lׅ/ue0;

.field public final К:Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;

.field public final Х:Lׅ/od;

.field public у:I

.field public х:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Lׅ/ue0;Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroid/widget/BaseAdapter;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lׅ/mv0;->В:Lׅ/ue0;

    .line 5
    .line 6
    const/4 p2, 0x0

    .line 7
    iput-object p2, p0, Lׅ/mv0;->А:Landroid/graphics/drawable/Drawable;

    .line 8
    .line 9
    iput-object p2, p0, Lׅ/mv0;->A:Landroid/graphics/drawable/Drawable;

    .line 10
    .line 11
    new-instance p2, Lׅ/bd;

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    invoke-direct {p2, v0, p0}, Lׅ/bd;-><init>(ILjava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    iput-object p2, p0, Lׅ/mv0;->K:Lׅ/bd;

    .line 18
    .line 19
    invoke-static {p1}, Lcom/maxmpz/utils/AUtils;->H(Landroid/content/Context;)Landroid/app/Activity;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    invoke-virtual {p2}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    check-cast p2, Lׅ/od;

    .line 28
    .line 29
    iput-object p2, p0, Lׅ/mv0;->Х:Lׅ/od;

    .line 30
    .line 31
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 32
    .line 33
    .line 34
    move-result-object p2

    .line 35
    const v0, 0x7f0b0406

    .line 36
    .line 37
    .line 38
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 39
    .line 40
    .line 41
    move-result p2

    .line 42
    iput p2, p0, Lׅ/mv0;->X:I

    .line 43
    .line 44
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    const v0, 0x7f0b0405

    .line 49
    .line 50
    .line 51
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 52
    .line 53
    .line 54
    move-result p2

    .line 55
    int-to-float p2, p2

    .line 56
    iput p2, p0, Lׅ/mv0;->x:F

    .line 57
    .line 58
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    const p2, 0x7f0b0404

    .line 63
    .line 64
    .line 65
    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 66
    .line 67
    .line 68
    move-result p1

    .line 69
    int-to-float p1, p1

    .line 70
    iput p1, p0, Lׅ/mv0;->y:F

    .line 71
    .line 72
    iput-object p3, p0, Lׅ/mv0;->К:Lcom/maxmpz/audioplayer/widget/musicfolders/MusicFoldersLayout;

    .line 73
    .line 74
    return-void
.end method


# virtual methods
.method public final B(Lcom/maxmpz/widget/base/FastLayout;Lׅ/te0;Lׅ/m40;)V
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    invoke-virtual {v1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v4

    .line 13
    check-cast v4, Lׅ/lv0;

    .line 14
    .line 15
    iget-object v5, v4, Lׅ/lv0;->x:Lׅ/m40;

    .line 16
    .line 17
    const/4 v6, 0x1

    .line 18
    const/4 v7, 0x0

    .line 19
    if-eqz v5, :cond_1

    .line 20
    .line 21
    iget v5, v5, Lׅ/m40;->B:I

    .line 22
    .line 23
    iget v8, v3, Lׅ/m40;->B:I

    .line 24
    .line 25
    if-eq v5, v8, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v5, 0x0

    .line 29
    goto :goto_1

    .line 30
    :cond_1
    :goto_0
    const/4 v5, 0x1

    .line 31
    :goto_1
    iput-object v3, v4, Lׅ/lv0;->x:Lׅ/m40;

    .line 32
    .line 33
    iget v8, v2, Lׅ/te0;->A:I

    .line 34
    .line 35
    iget-object v2, v2, Lׅ/te0;->y:Ljava/util/LinkedList;

    .line 36
    .line 37
    iget v9, v0, Lׅ/mv0;->X:I

    .line 38
    .line 39
    mul-int v9, v9, v8

    .line 40
    .line 41
    invoke-virtual {v1}, Landroid/view/View;->getPaddingTop()I

    .line 42
    .line 43
    .line 44
    move-result v8

    .line 45
    invoke-virtual {v1}, Landroid/view/View;->getPaddingRight()I

    .line 46
    .line 47
    .line 48
    move-result v10

    .line 49
    invoke-virtual {v1}, Landroid/view/View;->getPaddingBottom()I

    .line 50
    .line 51
    .line 52
    move-result v11

    .line 53
    invoke-virtual {v1, v9, v8, v10, v11}, Landroid/view/View;->setPadding(IIII)V

    .line 54
    .line 55
    .line 56
    iget-boolean v8, v3, Lׅ/m40;->р:Z

    .line 57
    .line 58
    iget-object v9, v3, Lׅ/m40;->y:Ljava/lang/String;

    .line 59
    .line 60
    iget-object v10, v4, Lׅ/lv0;->A:Landroid/widget/CheckBox;

    .line 61
    .line 62
    invoke-virtual {v10, v8}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 63
    .line 64
    .line 65
    iget-object v8, v4, Lׅ/lv0;->y:Lcom/maxmpz/widget/base/FastButton;

    .line 66
    .line 67
    iget-object v11, v4, Lׅ/lv0;->у:Lcom/maxmpz/widget/base/FastButton;

    .line 68
    .line 69
    const/16 v12, 0x8

    .line 70
    .line 71
    invoke-virtual {v11, v12}, Landroid/view/View;->setVisibility(I)V

    .line 72
    .line 73
    .line 74
    instance-of v11, v3, Lׅ/l40;

    .line 75
    .line 76
    if-eqz v11, :cond_5

    .line 77
    .line 78
    move-object v11, v3

    .line 79
    check-cast v11, Lׅ/l40;

    .line 80
    .line 81
    iget-boolean v13, v11, Lׅ/l40;->C:Z

    .line 82
    .line 83
    iget-object v14, v4, Lׅ/lv0;->К:Lcom/maxmpz/widget/base/FastButton;

    .line 84
    .line 85
    iget-boolean v15, v11, Lׅ/l40;->o:Z

    .line 86
    .line 87
    if-eqz v15, :cond_2

    .line 88
    .line 89
    const/4 v15, 0x0

    .line 90
    goto :goto_2

    .line 91
    :cond_2
    const/16 v15, 0x8

    .line 92
    .line 93
    :goto_2
    invoke-virtual {v14, v15}, Landroid/view/View;->setVisibility(I)V

    .line 94
    .line 95
    .line 96
    iget-object v14, v4, Lׅ/lv0;->В:Lcom/maxmpz/widget/base/FastTextView;

    .line 97
    .line 98
    xor-int/lit8 v15, v13, 0x1

    .line 99
    .line 100
    invoke-virtual {v14, v15}, Lcom/maxmpz/widget/base/FastTextView;->setEnabled(Z)V

    .line 101
    .line 102
    .line 103
    iget-object v14, v4, Lׅ/lv0;->B:Landroid/widget/TextView;

    .line 104
    .line 105
    invoke-virtual {v14, v15}, Landroid/widget/TextView;->setEnabled(Z)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {v10, v15}, Landroid/view/View;->setEnabled(Z)V

    .line 109
    .line 110
    .line 111
    if-eqz v13, :cond_3

    .line 112
    .line 113
    invoke-virtual {v8, v12}, Landroid/view/View;->setVisibility(I)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {v10, v7}, Landroid/view/View;->setVisibility(I)V

    .line 117
    .line 118
    .line 119
    goto :goto_3

    .line 120
    :cond_3
    iget-boolean v11, v11, Lׅ/l40;->о:Z

    .line 121
    .line 122
    if-eqz v11, :cond_4

    .line 123
    .line 124
    invoke-virtual {v8, v7}, Landroid/view/View;->setVisibility(I)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {v10, v12}, Landroid/view/View;->setVisibility(I)V

    .line 128
    .line 129
    .line 130
    const/4 v8, 0x1

    .line 131
    goto :goto_4

    .line 132
    :cond_4
    invoke-virtual {v10, v7}, Landroid/view/View;->setVisibility(I)V

    .line 133
    .line 134
    .line 135
    invoke-virtual {v8, v12}, Landroid/view/View;->setVisibility(I)V

    .line 136
    .line 137
    .line 138
    goto :goto_3

    .line 139
    :cond_5
    invoke-virtual {v8, v12}, Landroid/view/View;->setVisibility(I)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {v10, v7}, Landroid/view/View;->setVisibility(I)V

    .line 143
    .line 144
    .line 145
    iget-object v8, v4, Lׅ/lv0;->К:Lcom/maxmpz/widget/base/FastButton;

    .line 146
    .line 147
    invoke-virtual {v8, v12}, Landroid/view/View;->setVisibility(I)V

    .line 148
    .line 149
    .line 150
    iget-object v8, v4, Lׅ/lv0;->В:Lcom/maxmpz/widget/base/FastTextView;

    .line 151
    .line 152
    invoke-virtual {v8, v6}, Lcom/maxmpz/widget/base/FastTextView;->setEnabled(Z)V

    .line 153
    .line 154
    .line 155
    iget-object v8, v4, Lׅ/lv0;->B:Landroid/widget/TextView;

    .line 156
    .line 157
    invoke-virtual {v8, v6}, Landroid/widget/TextView;->setEnabled(Z)V

    .line 158
    .line 159
    .line 160
    invoke-virtual {v10, v6}, Landroid/view/View;->setEnabled(Z)V

    .line 161
    .line 162
    .line 163
    :goto_3
    const/4 v8, 0x0

    .line 164
    :goto_4
    iget-boolean v10, v3, Lׅ/m40;->Р:Z

    .line 165
    .line 166
    const/4 v11, 0x4

    .line 167
    const/4 v13, 0x0

    .line 168
    if-nez v10, :cond_b

    .line 169
    .line 170
    if-eqz v8, :cond_6

    .line 171
    .line 172
    goto :goto_6

    .line 173
    :cond_6
    iget-boolean v8, v0, Lׅ/mv0;->х:Z

    .line 174
    .line 175
    if-eqz v8, :cond_a

    .line 176
    .line 177
    invoke-virtual {v2}, Ljava/util/LinkedList;->size()I

    .line 178
    .line 179
    .line 180
    move-result v8

    .line 181
    if-lez v8, :cond_a

    .line 182
    .line 183
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    .line 184
    .line 185
    .line 186
    move-result v8

    .line 187
    const-wide/16 v14, 0x64

    .line 188
    .line 189
    if-nez v8, :cond_8

    .line 190
    .line 191
    invoke-virtual {v2, v7}, Ljava/util/LinkedList;->get(I)Ljava/lang/Object;

    .line 192
    .line 193
    .line 194
    move-result-object v2

    .line 195
    check-cast v2, Lׅ/te0;

    .line 196
    .line 197
    iget-boolean v2, v2, Lׅ/te0;->X:Z

    .line 198
    .line 199
    if-eqz v2, :cond_8

    .line 200
    .line 201
    const/high16 v2, 0x42b40000    # 90.0f

    .line 202
    .line 203
    if-eqz v5, :cond_7

    .line 204
    .line 205
    iget-object v5, v4, Lׅ/lv0;->X:Lcom/maxmpz/widget/base/FastTextView;

    .line 206
    .line 207
    invoke-virtual {v5}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 208
    .line 209
    .line 210
    move-result-object v5

    .line 211
    invoke-virtual {v5}, Landroid/view/ViewPropertyAnimator;->cancel()V

    .line 212
    .line 213
    .line 214
    iget-object v5, v4, Lׅ/lv0;->X:Lcom/maxmpz/widget/base/FastTextView;

    .line 215
    .line 216
    invoke-virtual {v5, v2}, Landroid/view/View;->setRotation(F)V

    .line 217
    .line 218
    .line 219
    goto :goto_5

    .line 220
    :cond_7
    iget-object v5, v4, Lׅ/lv0;->X:Lcom/maxmpz/widget/base/FastTextView;

    .line 221
    .line 222
    invoke-virtual {v5}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 223
    .line 224
    .line 225
    move-result-object v5

    .line 226
    invoke-virtual {v5, v14, v15}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    .line 227
    .line 228
    .line 229
    move-result-object v5

    .line 230
    invoke-virtual {v5, v2}, Landroid/view/ViewPropertyAnimator;->rotation(F)Landroid/view/ViewPropertyAnimator;

    .line 231
    .line 232
    .line 233
    goto :goto_5

    .line 234
    :cond_8
    if-eqz v5, :cond_9

    .line 235
    .line 236
    iget-object v2, v4, Lׅ/lv0;->X:Lcom/maxmpz/widget/base/FastTextView;

    .line 237
    .line 238
    invoke-virtual {v2}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 239
    .line 240
    .line 241
    move-result-object v2

    .line 242
    invoke-virtual {v2}, Landroid/view/ViewPropertyAnimator;->cancel()V

    .line 243
    .line 244
    .line 245
    iget-object v2, v4, Lׅ/lv0;->X:Lcom/maxmpz/widget/base/FastTextView;

    .line 246
    .line 247
    invoke-virtual {v2, v13}, Landroid/view/View;->setRotation(F)V

    .line 248
    .line 249
    .line 250
    goto :goto_5

    .line 251
    :cond_9
    iget-object v2, v4, Lׅ/lv0;->X:Lcom/maxmpz/widget/base/FastTextView;

    .line 252
    .line 253
    invoke-virtual {v2}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 254
    .line 255
    .line 256
    move-result-object v2

    .line 257
    invoke-virtual {v2, v14, v15}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    .line 258
    .line 259
    .line 260
    move-result-object v2

    .line 261
    invoke-virtual {v2, v13}, Landroid/view/ViewPropertyAnimator;->rotation(F)Landroid/view/ViewPropertyAnimator;

    .line 262
    .line 263
    .line 264
    :goto_5
    iget-object v2, v4, Lׅ/lv0;->X:Lcom/maxmpz/widget/base/FastTextView;

    .line 265
    .line 266
    invoke-virtual {v2, v7}, Landroid/view/View;->setVisibility(I)V

    .line 267
    .line 268
    .line 269
    iget-object v2, v4, Lׅ/lv0;->X:Lcom/maxmpz/widget/base/FastTextView;

    .line 270
    .line 271
    invoke-virtual {v2, v6}, Lcom/maxmpz/widget/base/FastTextView;->setEnabled(Z)V

    .line 272
    .line 273
    .line 274
    goto :goto_7

    .line 275
    :cond_a
    iget-object v2, v4, Lׅ/lv0;->X:Lcom/maxmpz/widget/base/FastTextView;

    .line 276
    .line 277
    invoke-virtual {v2, v11}, Landroid/view/View;->setVisibility(I)V

    .line 278
    .line 279
    .line 280
    goto :goto_7

    .line 281
    :cond_b
    :goto_6
    iget-object v2, v4, Lׅ/lv0;->X:Lcom/maxmpz/widget/base/FastTextView;

    .line 282
    .line 283
    invoke-virtual {v2, v7}, Landroid/view/View;->setVisibility(I)V

    .line 284
    .line 285
    .line 286
    iget-object v2, v4, Lׅ/lv0;->X:Lcom/maxmpz/widget/base/FastTextView;

    .line 287
    .line 288
    invoke-virtual {v2, v7}, Lcom/maxmpz/widget/base/FastTextView;->setEnabled(Z)V

    .line 289
    .line 290
    .line 291
    :goto_7
    instance-of v2, v3, Lׅ/k40;

    .line 292
    .line 293
    if-eqz v2, :cond_d

    .line 294
    .line 295
    iget-object v2, v4, Lׅ/lv0;->Х:Lׅ/kv0;

    .line 296
    .line 297
    if-eqz v2, :cond_c

    .line 298
    .line 299
    invoke-virtual {v2, v6, v6}, Lׅ/e5;->Н(ZZ)Lׅ/e5;

    .line 300
    .line 301
    .line 302
    :cond_c
    iget-object v2, v4, Lׅ/lv0;->B:Landroid/widget/TextView;

    .line 303
    .line 304
    invoke-virtual {v2, v12}, Landroid/view/View;->setVisibility(I)V

    .line 305
    .line 306
    .line 307
    iget-object v2, v4, Lׅ/lv0;->х:Landroid/widget/ProgressBar;

    .line 308
    .line 309
    invoke-virtual {v2, v12}, Landroid/view/View;->setVisibility(I)V

    .line 310
    .line 311
    .line 312
    invoke-virtual {v0, v1, v13, v7}, Lׅ/mv0;->А(Lcom/maxmpz/widget/base/FastLayout;FZ)V

    .line 313
    .line 314
    .line 315
    invoke-virtual {v1, v11}, Landroid/view/View;->setVisibility(I)V

    .line 316
    .line 317
    .line 318
    return-void

    .line 319
    :cond_d
    invoke-virtual {v1, v7}, Landroid/view/View;->setVisibility(I)V

    .line 320
    .line 321
    .line 322
    iget-object v2, v4, Lׅ/lv0;->А:Lcom/maxmpz/widget/base/FastTextView;

    .line 323
    .line 324
    iget-object v5, v3, Lׅ/m40;->О:Landroid/graphics/drawable/Drawable;

    .line 325
    .line 326
    if-eqz v5, :cond_e

    .line 327
    .line 328
    invoke-virtual {v2, v5, v7}, Lcom/maxmpz/widget/base/FastTextView;->w(Landroid/graphics/drawable/Drawable;I)V

    .line 329
    .line 330
    .line 331
    invoke-virtual {v2, v7}, Landroid/view/View;->setVisibility(I)V

    .line 332
    .line 333
    .line 334
    goto :goto_8

    .line 335
    :cond_e
    iget v5, v3, Lׅ/m40;->p:I

    .line 336
    .line 337
    if-eqz v5, :cond_f

    .line 338
    .line 339
    invoke-virtual {v2, v5}, Lcom/maxmpz/widget/base/FastTextView;->e0(I)V

    .line 340
    .line 341
    .line 342
    invoke-virtual {v2, v7}, Landroid/view/View;->setVisibility(I)V

    .line 343
    .line 344
    .line 345
    goto :goto_8

    .line 346
    :cond_f
    invoke-virtual {v2, v7}, Lcom/maxmpz/widget/base/FastTextView;->e0(I)V

    .line 347
    .line 348
    .line 349
    invoke-virtual {v2, v12}, Landroid/view/View;->setVisibility(I)V

    .line 350
    .line 351
    .line 352
    :goto_8
    iget-object v2, v4, Lׅ/lv0;->В:Lcom/maxmpz/widget/base/FastTextView;

    .line 353
    .line 354
    iget-boolean v5, v3, Lׅ/m40;->P:Z

    .line 355
    .line 356
    if-eqz v5, :cond_10

    .line 357
    .line 358
    iget v5, v0, Lׅ/mv0;->у:I

    .line 359
    .line 360
    or-int/2addr v5, v12

    .line 361
    goto :goto_9

    .line 362
    :cond_10
    iget v5, v0, Lׅ/mv0;->у:I

    .line 363
    .line 364
    :goto_9
    iget-object v2, v2, Lcom/maxmpz/widget/base/FastTextView;->N:Landroid/graphics/Paint;

    .line 365
    .line 366
    invoke-virtual {v2, v5}, Landroid/graphics/Paint;->setFlags(I)V

    .line 367
    .line 368
    .line 369
    iget-object v2, v4, Lׅ/lv0;->В:Lcom/maxmpz/widget/base/FastTextView;

    .line 370
    .line 371
    iget-object v5, v3, Lׅ/m40;->x:Ljava/lang/String;

    .line 372
    .line 373
    invoke-virtual {v2, v5}, Lcom/maxmpz/widget/base/FastTextView;->L(Ljava/lang/String;)V

    .line 374
    .line 375
    .line 376
    invoke-static {v9}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 377
    .line 378
    .line 379
    move-result v2

    .line 380
    if-nez v2, :cond_11

    .line 381
    .line 382
    iget-object v2, v4, Lׅ/lv0;->B:Landroid/widget/TextView;

    .line 383
    .line 384
    invoke-virtual {v2, v9}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 385
    .line 386
    .line 387
    iget-object v2, v4, Lׅ/lv0;->B:Landroid/widget/TextView;

    .line 388
    .line 389
    invoke-virtual {v2, v7}, Landroid/view/View;->setVisibility(I)V

    .line 390
    .line 391
    .line 392
    goto :goto_a

    .line 393
    :cond_11
    iget-object v2, v4, Lׅ/lv0;->B:Landroid/widget/TextView;

    .line 394
    .line 395
    invoke-virtual {v2, v12}, Landroid/view/View;->setVisibility(I)V

    .line 396
    .line 397
    .line 398
    const/4 v6, 0x0

    .line 399
    :goto_a
    iget-boolean v2, v3, Lׅ/m40;->Р:Z

    .line 400
    .line 401
    if-eqz v2, :cond_12

    .line 402
    .line 403
    iget-object v2, v4, Lׅ/lv0;->х:Landroid/widget/ProgressBar;

    .line 404
    .line 405
    invoke-virtual {v2, v7}, Landroid/view/View;->setVisibility(I)V

    .line 406
    .line 407
    .line 408
    goto :goto_b

    .line 409
    :cond_12
    iget-object v2, v4, Lׅ/lv0;->х:Landroid/widget/ProgressBar;

    .line 410
    .line 411
    invoke-virtual {v2, v12}, Landroid/view/View;->setVisibility(I)V

    .line 412
    .line 413
    .line 414
    :goto_b
    invoke-static {}, Landroid/view/animation/AnimationUtils;->currentAnimationTimeMillis()J

    .line 415
    .line 416
    .line 417
    move-result-wide v7

    .line 418
    iget-wide v2, v3, Lׅ/m40;->O:J

    .line 419
    .line 420
    const-wide/16 v9, 0xfa

    .line 421
    .line 422
    add-long/2addr v2, v9

    .line 423
    sub-long/2addr v2, v7

    .line 424
    const-wide/16 v7, 0x0

    .line 425
    .line 426
    const/high16 v5, 0x3f800000    # 1.0f

    .line 427
    .line 428
    cmp-long v9, v2, v7

    .line 429
    .line 430
    if-lez v9, :cond_14

    .line 431
    .line 432
    iget-object v7, v4, Lׅ/lv0;->Х:Lׅ/kv0;

    .line 433
    .line 434
    if-nez v7, :cond_13

    .line 435
    .line 436
    new-instance v7, Lׅ/kv0;

    .line 437
    .line 438
    invoke-direct {v7, v0}, Lׅ/kv0;-><init>(Lׅ/mv0;)V

    .line 439
    .line 440
    .line 441
    iput-object v7, v4, Lׅ/lv0;->Х:Lׅ/kv0;

    .line 442
    .line 443
    :goto_c
    move-object v14, v7

    .line 444
    goto :goto_d

    .line 445
    :cond_13
    invoke-virtual {v7}, Lׅ/e5;->B()Lׅ/e5;

    .line 446
    .line 447
    .line 448
    goto :goto_c

    .line 449
    :goto_d
    iput-object v1, v14, Lׅ/kv0;->P:Lcom/maxmpz/widget/base/FastLayout;

    .line 450
    .line 451
    iput-boolean v6, v14, Lׅ/kv0;->р:Z

    .line 452
    .line 453
    long-to-float v4, v2

    .line 454
    const/high16 v7, 0x437a0000    # 250.0f

    .line 455
    .line 456
    div-float/2addr v4, v7

    .line 457
    sub-float/2addr v5, v4

    .line 458
    invoke-virtual {v0, v1, v13, v6}, Lׅ/mv0;->А(Lcom/maxmpz/widget/base/FastLayout;FZ)V

    .line 459
    .line 460
    .line 461
    long-to-int v1, v2

    .line 462
    int-to-long v1, v1

    .line 463
    float-to-double v3, v5

    .line 464
    const/16 v17, 0x1

    .line 465
    .line 466
    move-wide v15, v1

    .line 467
    move-wide/from16 v18, v3

    .line 468
    .line 469
    invoke-virtual/range {v14 .. v19}, Lׅ/e5;->y(JZD)V

    .line 470
    .line 471
    .line 472
    return-void

    .line 473
    :cond_14
    iget-object v2, v4, Lׅ/lv0;->Х:Lׅ/kv0;

    .line 474
    .line 475
    if-eqz v2, :cond_15

    .line 476
    .line 477
    invoke-virtual {v2}, Lׅ/e5;->B()Lׅ/e5;

    .line 478
    .line 479
    .line 480
    :cond_15
    invoke-virtual {v0, v1, v5, v6}, Lׅ/mv0;->А(Lcom/maxmpz/widget/base/FastLayout;FZ)V

    .line 481
    .line 482
    .line 483
    return-void
.end method

.method public final areAllItemsEnabled()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public final getCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/mv0;->В:Lׅ/ue0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/ue0;->X()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public final getItem(I)Ljava/lang/Object;
    .locals 2

    .line 1
    invoke-virtual {p0, p1}, Lׅ/mv0;->getItemId(I)J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final getItemId(I)J
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/mv0;->В:Lׅ/ue0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/ue0;->X()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Lׅ/m40;

    .line 12
    .line 13
    iget p1, p1, Lׅ/m40;->B:I

    .line 14
    .line 15
    int-to-long v0, p1

    .line 16
    return-wide v0
.end method

.method public final getItemViewType(I)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public final getView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/mv0;->В:Lׅ/ue0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/ue0;->X()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-interface {v1, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Lׅ/m40;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Lׅ/ue0;->А(Ljava/lang/Object;)Lׅ/te0;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-nez p2, :cond_0

    .line 18
    .line 19
    iget-object p2, p0, Lׅ/mv0;->Х:Lׅ/od;

    .line 20
    .line 21
    const v1, 0x7f0400b1

    .line 22
    .line 23
    .line 24
    const/4 v2, 0x0

    .line 25
    invoke-virtual {p2, v1, p3, v2}, Lׅ/od;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    check-cast p2, Lcom/maxmpz/widget/base/FastLayout;

    .line 30
    .line 31
    new-instance p3, Lׅ/lv0;

    .line 32
    .line 33
    invoke-direct {p3}, Ljava/lang/Object;-><init>()V

    .line 34
    .line 35
    .line 36
    const v1, 0x7f0d0238

    .line 37
    .line 38
    .line 39
    invoke-virtual {p2, v1}, Lcom/maxmpz/widget/base/FastLayout;->j1(I)Landroid/view/View;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    check-cast v1, Lcom/maxmpz/widget/base/FastTextView;

    .line 44
    .line 45
    iput-object v1, p3, Lׅ/lv0;->В:Lcom/maxmpz/widget/base/FastTextView;

    .line 46
    .line 47
    const v1, 0x7f0d001e

    .line 48
    .line 49
    .line 50
    invoke-virtual {p2, v1}, Lcom/maxmpz/widget/base/FastLayout;->j1(I)Landroid/view/View;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    check-cast v1, Landroid/widget/TextView;

    .line 55
    .line 56
    iput-object v1, p3, Lׅ/lv0;->B:Landroid/widget/TextView;

    .line 57
    .line 58
    iget-object v1, p3, Lׅ/lv0;->В:Lcom/maxmpz/widget/base/FastTextView;

    .line 59
    .line 60
    iget-object v1, v1, Lcom/maxmpz/widget/base/FastTextView;->N:Landroid/graphics/Paint;

    .line 61
    .line 62
    invoke-virtual {v1}, Landroid/graphics/Paint;->getFlags()I

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    iput v1, p0, Lׅ/mv0;->у:I

    .line 67
    .line 68
    const v1, 0x7f0d01e1

    .line 69
    .line 70
    .line 71
    invoke-virtual {p2, v1}, Lcom/maxmpz/widget/base/FastLayout;->j1(I)Landroid/view/View;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    check-cast v1, Lcom/maxmpz/widget/base/FastTextView;

    .line 76
    .line 77
    iput-object v1, p3, Lׅ/lv0;->А:Lcom/maxmpz/widget/base/FastTextView;

    .line 78
    .line 79
    const v1, 0x7f0d01f0

    .line 80
    .line 81
    .line 82
    invoke-virtual {p2, v1}, Lcom/maxmpz/widget/base/FastLayout;->j1(I)Landroid/view/View;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    check-cast v1, Landroid/widget/CheckBox;

    .line 87
    .line 88
    iput-object v1, p3, Lׅ/lv0;->A:Landroid/widget/CheckBox;

    .line 89
    .line 90
    const v1, 0x7f0d026f

    .line 91
    .line 92
    .line 93
    invoke-virtual {p2, v1}, Lcom/maxmpz/widget/base/FastLayout;->j1(I)Landroid/view/View;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    check-cast v1, Landroid/widget/ProgressBar;

    .line 98
    .line 99
    iput-object v1, p3, Lׅ/lv0;->х:Landroid/widget/ProgressBar;

    .line 100
    .line 101
    const v1, 0x7f0d0640

    .line 102
    .line 103
    .line 104
    invoke-virtual {p2, v1}, Lcom/maxmpz/widget/base/FastLayout;->j1(I)Landroid/view/View;

    .line 105
    .line 106
    .line 107
    move-result-object v1

    .line 108
    check-cast v1, Lcom/maxmpz/widget/base/FastButton;

    .line 109
    .line 110
    iput-object v1, p3, Lׅ/lv0;->К:Lcom/maxmpz/widget/base/FastButton;

    .line 111
    .line 112
    const v1, 0x7f0d0265

    .line 113
    .line 114
    .line 115
    invoke-virtual {p2, v1}, Lcom/maxmpz/widget/base/FastLayout;->j1(I)Landroid/view/View;

    .line 116
    .line 117
    .line 118
    move-result-object v1

    .line 119
    check-cast v1, Lcom/maxmpz/widget/base/FastButton;

    .line 120
    .line 121
    iput-object v1, p3, Lׅ/lv0;->y:Lcom/maxmpz/widget/base/FastButton;

    .line 122
    .line 123
    const v1, 0x7f0d0641

    .line 124
    .line 125
    .line 126
    invoke-virtual {p2, v1}, Lcom/maxmpz/widget/base/FastLayout;->j1(I)Landroid/view/View;

    .line 127
    .line 128
    .line 129
    move-result-object v1

    .line 130
    check-cast v1, Lcom/maxmpz/widget/base/FastButton;

    .line 131
    .line 132
    iput-object v1, p3, Lׅ/lv0;->у:Lcom/maxmpz/widget/base/FastButton;

    .line 133
    .line 134
    iget-object v1, p3, Lׅ/lv0;->y:Lcom/maxmpz/widget/base/FastButton;

    .line 135
    .line 136
    iget-object v3, p0, Lׅ/mv0;->K:Lׅ/bd;

    .line 137
    .line 138
    invoke-virtual {v1, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 139
    .line 140
    .line 141
    iget-object v1, p3, Lׅ/lv0;->у:Lcom/maxmpz/widget/base/FastButton;

    .line 142
    .line 143
    invoke-virtual {v1, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 144
    .line 145
    .line 146
    iget-object v1, p3, Lׅ/lv0;->К:Lcom/maxmpz/widget/base/FastButton;

    .line 147
    .line 148
    invoke-virtual {v1, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 149
    .line 150
    .line 151
    const v1, 0x7f0d0288

    .line 152
    .line 153
    .line 154
    invoke-virtual {p2, v1}, Lcom/maxmpz/widget/base/FastLayout;->j1(I)Landroid/view/View;

    .line 155
    .line 156
    .line 157
    move-result-object v1

    .line 158
    check-cast v1, Lcom/maxmpz/widget/base/FastTextView;

    .line 159
    .line 160
    iput-object v1, p3, Lׅ/lv0;->X:Lcom/maxmpz/widget/base/FastTextView;

    .line 161
    .line 162
    iget-object v4, p0, Lׅ/mv0;->А:Landroid/graphics/drawable/Drawable;

    .line 163
    .line 164
    invoke-virtual {v1, v4, v2}, Lcom/maxmpz/widget/base/FastTextView;->w(Landroid/graphics/drawable/Drawable;I)V

    .line 165
    .line 166
    .line 167
    iget-object v1, p3, Lׅ/lv0;->A:Landroid/widget/CheckBox;

    .line 168
    .line 169
    invoke-virtual {v1, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 170
    .line 171
    .line 172
    iget-object v1, p3, Lׅ/lv0;->X:Lcom/maxmpz/widget/base/FastTextView;

    .line 173
    .line 174
    iget-object v3, p0, Lׅ/mv0;->А:Landroid/graphics/drawable/Drawable;

    .line 175
    .line 176
    invoke-virtual {v1, v3, v2}, Lcom/maxmpz/widget/base/FastTextView;->w(Landroid/graphics/drawable/Drawable;I)V

    .line 177
    .line 178
    .line 179
    invoke-virtual {p2, p3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 180
    .line 181
    .line 182
    invoke-virtual {p0, p2, v0, p1}, Lׅ/mv0;->B(Lcom/maxmpz/widget/base/FastLayout;Lׅ/te0;Lׅ/m40;)V

    .line 183
    .line 184
    .line 185
    return-object p2

    .line 186
    :cond_0
    check-cast p2, Lcom/maxmpz/widget/base/FastLayout;

    .line 187
    .line 188
    invoke-virtual {p0, p2, v0, p1}, Lׅ/mv0;->B(Lcom/maxmpz/widget/base/FastLayout;Lׅ/te0;Lׅ/m40;)V

    .line 189
    .line 190
    .line 191
    return-object p2
.end method

.method public final getViewTypeCount()I
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public final hasStableIds()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public final isEmpty()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/mv0;->В:Lׅ/ue0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/ue0;->X()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    return v0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    return v0
.end method

.method public final isEnabled(I)Z
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    return p1
.end method

.method public final registerDataSetObserver(Landroid/database/DataSetObserver;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/mv0;->В:Lׅ/ue0;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/ue0;->K:Ljava/util/HashSet;

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public final unregisterDataSetObserver(Landroid/database/DataSetObserver;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/mv0;->В:Lׅ/ue0;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/ue0;->K:Ljava/util/HashSet;

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public final А(Lcom/maxmpz/widget/base/FastLayout;FZ)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    cmpg-float v1, p2, v0

    .line 3
    .line 4
    if-gez v1, :cond_0

    .line 5
    .line 6
    const/4 p2, 0x0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/high16 v0, 0x3f800000    # 1.0f

    .line 9
    .line 10
    cmpl-float v1, p2, v0

    .line 11
    .line 12
    if-lez v1, :cond_1

    .line 13
    .line 14
    const/high16 p2, 0x3f800000    # 1.0f

    .line 15
    .line 16
    :cond_1
    :goto_0
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    if-eqz v0, :cond_4

    .line 21
    .line 22
    if-eqz p3, :cond_2

    .line 23
    .line 24
    iget p3, p0, Lׅ/mv0;->y:F

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_2
    iget p3, p0, Lׅ/mv0;->x:F

    .line 28
    .line 29
    :goto_1
    mul-float p3, p3, p2

    .line 30
    .line 31
    const/high16 p2, 0x3f000000    # 0.5f

    .line 32
    .line 33
    add-float/2addr p3, p2

    .line 34
    float-to-int p2, p3

    .line 35
    iput p2, v0, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 36
    .line 37
    const/4 p3, 0x1

    .line 38
    if-ge p2, p3, :cond_3

    .line 39
    .line 40
    iput p3, v0, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 41
    .line 42
    :cond_3
    invoke-virtual {p1, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 43
    .line 44
    .line 45
    :cond_4
    return-void
.end method

.method public final В()V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/mv0;->A:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget v1, p0, Lׅ/mv0;->B:I

    .line 6
    .line 7
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    iput v0, p0, Lׅ/mv0;->B:I

    .line 16
    .line 17
    :cond_0
    iget-object v0, p0, Lׅ/mv0;->А:Landroid/graphics/drawable/Drawable;

    .line 18
    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    iget v1, p0, Lׅ/mv0;->B:I

    .line 22
    .line 23
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    iput v0, p0, Lׅ/mv0;->B:I

    .line 32
    .line 33
    :cond_1
    return-void
.end method
