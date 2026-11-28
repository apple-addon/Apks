.class public abstract Lcom/maxmpz/audioplayer/preference/BuyPrefBase;
.super Lcom/maxmpz/audioplayer/preference/RawTextPreference;
.source "_"

# interfaces
.implements Lcom/maxmpz/widget/MsgBusSubscriber;


# static fields
.field public static final synthetic w:I


# instance fields
.field public final h:Lׅ/kd;

.field public final i:Landroid/os/Handler;

.field public final j:Lׅ/Н;

.field public k:Z

.field public final l:Z

.field public m:Z

.field public n:Lׅ/dw1;

.field public q:Ljava/lang/CharSequence;

.field public r:Z

.field public s:Z

.field public t:Z

.field public u:Z

.field public final v:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;Lׅ/kd;)V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;Z)V

    .line 3
    .line 4
    .line 5
    iput-object p3, p0, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->h:Lׅ/kd;

    .line 6
    .line 7
    new-instance p3, Landroid/os/Handler;

    .line 8
    .line 9
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-direct {p3, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 14
    .line 15
    .line 16
    iput-object p3, p0, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->i:Landroid/os/Handler;

    .line 17
    .line 18
    new-instance p3, Lׅ/Н;

    .line 19
    .line 20
    const/16 v1, 0xe

    .line 21
    .line 22
    invoke-direct {p3, v1, p0}, Lׅ/Н;-><init>(ILjava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    iput-object p3, p0, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->j:Lׅ/Н;

    .line 26
    .line 27
    const p3, 0x7f040126

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0, p3}, Landroid/preference/Preference;->setLayoutResource(I)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0, v0}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setKeepPaddings(Z)V

    .line 34
    .line 35
    .line 36
    sget-object p3, Lׅ/m91;->u:[I

    .line 37
    .line 38
    invoke-virtual {p1, p2, p3}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    const/4 p2, 0x0

    .line 43
    invoke-virtual {p1, p2, p2}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 44
    .line 45
    .line 46
    move-result p3

    .line 47
    iput-boolean p3, p0, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->l:Z

    .line 48
    .line 49
    invoke-virtual {p1, v0, p2}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 50
    .line 51
    .line 52
    move-result p2

    .line 53
    iput-boolean p2, p0, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->v:Z

    .line 54
    .line 55
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 56
    .line 57
    .line 58
    invoke-static {p0, v0}, Lׅ/qf0;->H(Landroid/preference/Preference;Z)V

    .line 59
    .line 60
    .line 61
    return-void
.end method


# virtual methods
.method public final B()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->i:Landroid/os/Handler;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->k:Z

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-boolean v0, p0, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->k:Z

    .line 13
    .line 14
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->h:Lׅ/kd;

    .line 15
    .line 16
    invoke-virtual {v0}, Lׅ/kd;->X()V

    .line 17
    .line 18
    .line 19
    :cond_0
    invoke-super {p0}, Lcom/maxmpz/audioplayer/preference/PrefBase;->B()V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public abstract X()Z
.end method

.method public bridge synthetic getDp(I)I
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lׅ/hw1;->В(Lׅ/gv;I)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public bridge synthetic onActivityResume()V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic onActivityStart()V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic onActivityStop()V
    .locals 0

    .line 1
    return-void
.end method

.method public final onBindView(Landroid/view/View;)V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    instance-of v2, v1, Lcom/maxmpz/widget/base/FastLayout;

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    move-object v2, v1

    .line 10
    check-cast v2, Lcom/maxmpz/widget/base/FastLayout;

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v2, 0x0

    .line 14
    :goto_0
    if-nez v2, :cond_1

    .line 15
    .line 16
    new-instance v2, Ljava/lang/StringBuilder;

    .line 17
    .line 18
    const-string v3, "BAD view="

    .line 19
    .line 20
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    const-string v3, "BuyPrefBase"

    .line 31
    .line 32
    invoke-static {v3, v2}, Lׅ/cz0;->о(Ljava/lang/String;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    invoke-super/range {p0 .. p1}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->onBindView(Landroid/view/View;)V

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :cond_1
    const/4 v3, 0x0

    .line 40
    const/16 v4, 0x8

    .line 41
    .line 42
    iget-boolean v5, v0, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->l:Z

    .line 43
    .line 44
    if-eqz v5, :cond_2

    .line 45
    .line 46
    const/16 v6, 0x8

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_2
    const/4 v6, 0x0

    .line 50
    :goto_1
    const v7, 0x1020016

    .line 51
    .line 52
    .line 53
    invoke-virtual {v2, v7}, Lcom/maxmpz/widget/base/FastLayout;->l1(I)Landroid/view/View;

    .line 54
    .line 55
    .line 56
    move-result-object v7

    .line 57
    check-cast v7, Landroid/widget/TextView;

    .line 58
    .line 59
    invoke-virtual {v7, v3}, Landroid/widget/TextView;->setIncludeFontPadding(Z)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v7, v6}, Landroid/view/View;->setVisibility(I)V

    .line 63
    .line 64
    .line 65
    const v8, 0x1020010

    .line 66
    .line 67
    .line 68
    invoke-virtual {v2, v8}, Lcom/maxmpz/widget/base/FastLayout;->l1(I)Landroid/view/View;

    .line 69
    .line 70
    .line 71
    move-result-object v8

    .line 72
    check-cast v8, Landroid/widget/TextView;

    .line 73
    .line 74
    invoke-virtual {v8, v6}, Landroid/view/View;->setVisibility(I)V

    .line 75
    .line 76
    .line 77
    const v9, 0x7f0d05ba

    .line 78
    .line 79
    .line 80
    invoke-virtual {v2, v9}, Lcom/maxmpz/widget/base/FastLayout;->l1(I)Landroid/view/View;

    .line 81
    .line 82
    .line 83
    move-result-object v9

    .line 84
    check-cast v9, Lcom/maxmpz/widget/base/BusActionButton;

    .line 85
    .line 86
    invoke-virtual {v9, v6}, Lcom/maxmpz/widget/base/BusActionButton;->setVisibility(I)V

    .line 87
    .line 88
    .line 89
    const v10, 0x7f0d02e7

    .line 90
    .line 91
    .line 92
    invoke-virtual {v2, v10}, Lcom/maxmpz/widget/base/FastLayout;->l1(I)Landroid/view/View;

    .line 93
    .line 94
    .line 95
    move-result-object v10

    .line 96
    check-cast v10, Lcom/maxmpz/widget/base/BusActionButton;

    .line 97
    .line 98
    invoke-virtual {v10, v6}, Lcom/maxmpz/widget/base/BusActionButton;->setVisibility(I)V

    .line 99
    .line 100
    .line 101
    invoke-super/range {p0 .. p1}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->onBindView(Landroid/view/View;)V

    .line 102
    .line 103
    .line 104
    const v1, 0x7f0d04b5

    .line 105
    .line 106
    .line 107
    invoke-virtual {v2, v1}, Lcom/maxmpz/widget/base/FastLayout;->l1(I)Landroid/view/View;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    check-cast v1, Lcom/maxmpz/widget/base/BusActionButton;

    .line 112
    .line 113
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 114
    .line 115
    .line 116
    move-result-object v11

    .line 117
    const-string v12, "null cannot be cast to non-null type com.maxmpz.widget.base.FastLayoutParams"

    .line 118
    .line 119
    invoke-static {v11, v12}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    check-cast v11, Lׅ/f30;

    .line 123
    .line 124
    const/4 v13, 0x1

    .line 125
    iput v13, v11, Lׅ/f30;->X:I

    .line 126
    .line 127
    const/4 v14, 0x4

    .line 128
    if-eqz v5, :cond_3

    .line 129
    .line 130
    invoke-virtual {v0, v14}, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->getDp(I)I

    .line 131
    .line 132
    .line 133
    move-result v15

    .line 134
    goto :goto_2

    .line 135
    :cond_3
    invoke-virtual {v0, v4}, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->getDp(I)I

    .line 136
    .line 137
    .line 138
    move-result v15

    .line 139
    :goto_2
    iput v15, v11, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 140
    .line 141
    const/16 v15, 0x10

    .line 142
    .line 143
    if-eqz v5, :cond_4

    .line 144
    .line 145
    invoke-virtual {v0, v15}, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->getDp(I)I

    .line 146
    .line 147
    .line 148
    move-result v16

    .line 149
    :goto_3
    move/from16 v3, v16

    .line 150
    .line 151
    goto :goto_4

    .line 152
    :cond_4
    invoke-virtual {v0, v4}, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->getDp(I)I

    .line 153
    .line 154
    .line 155
    move-result v16

    .line 156
    goto :goto_3

    .line 157
    :goto_4
    iput v3, v11, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 158
    .line 159
    if-eqz v5, :cond_5

    .line 160
    .line 161
    invoke-virtual {v0, v15}, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->getDp(I)I

    .line 162
    .line 163
    .line 164
    move-result v3

    .line 165
    goto :goto_5

    .line 166
    :cond_5
    invoke-virtual {v0, v4}, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->getDp(I)I

    .line 167
    .line 168
    .line 169
    move-result v3

    .line 170
    :goto_5
    iput v3, v11, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 171
    .line 172
    iget v3, v1, Lcom/maxmpz/widget/base/FastTextView;->b:I

    .line 173
    .line 174
    if-nez v3, :cond_6

    .line 175
    .line 176
    const/4 v3, -0x1

    .line 177
    iput v3, v1, Lcom/maxmpz/widget/base/FastTextView;->b:I

    .line 178
    .line 179
    :cond_6
    iget-object v3, v0, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->q:Ljava/lang/CharSequence;

    .line 180
    .line 181
    invoke-virtual {v1, v3}, Lcom/maxmpz/widget/base/FastTextView;->p(Ljava/lang/CharSequence;)V

    .line 182
    .line 183
    .line 184
    if-eqz v5, :cond_7

    .line 185
    .line 186
    invoke-virtual {v0, v4}, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->getDp(I)I

    .line 187
    .line 188
    .line 189
    move-result v3

    .line 190
    goto :goto_6

    .line 191
    :cond_7
    const/16 v3, 0xa

    .line 192
    .line 193
    invoke-virtual {v0, v3}, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->getDp(I)I

    .line 194
    .line 195
    .line 196
    move-result v3

    .line 197
    :goto_6
    const/16 v11, 0xe

    .line 198
    .line 199
    if-eqz v5, :cond_8

    .line 200
    .line 201
    invoke-virtual {v0, v15}, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->getDp(I)I

    .line 202
    .line 203
    .line 204
    move-result v16

    .line 205
    :goto_7
    move/from16 v4, v16

    .line 206
    .line 207
    goto :goto_8

    .line 208
    :cond_8
    invoke-virtual {v0, v11}, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->getDp(I)I

    .line 209
    .line 210
    .line 211
    move-result v16

    .line 212
    goto :goto_7

    .line 213
    :goto_8
    const/16 v14, 0x14

    .line 214
    .line 215
    if-eqz v5, :cond_9

    .line 216
    .line 217
    const/16 v13, 0x18

    .line 218
    .line 219
    invoke-virtual {v0, v13}, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->getDp(I)I

    .line 220
    .line 221
    .line 222
    move-result v13

    .line 223
    goto :goto_9

    .line 224
    :cond_9
    invoke-virtual {v0, v14}, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->getDp(I)I

    .line 225
    .line 226
    .line 227
    move-result v13

    .line 228
    :goto_9
    if-eqz v5, :cond_a

    .line 229
    .line 230
    invoke-virtual {v0, v15}, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->getDp(I)I

    .line 231
    .line 232
    .line 233
    move-result v11

    .line 234
    goto :goto_a

    .line 235
    :cond_a
    invoke-virtual {v0, v11}, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->getDp(I)I

    .line 236
    .line 237
    .line 238
    move-result v11

    .line 239
    :goto_a
    invoke-virtual {v1, v3, v4, v13, v11}, Landroid/view/View;->setPadding(IIII)V

    .line 240
    .line 241
    .line 242
    invoke-virtual {v0, v14}, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->getDp(I)I

    .line 243
    .line 244
    .line 245
    move-result v3

    .line 246
    iput v3, v1, Lcom/maxmpz/widget/base/FastTextView;->O:I

    .line 247
    .line 248
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->y()Z

    .line 249
    .line 250
    .line 251
    move-result v3

    .line 252
    invoke-virtual {v1, v3}, Lcom/maxmpz/widget/base/BusActionButton;->setEnabled(Z)V

    .line 253
    .line 254
    .line 255
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->у()Z

    .line 256
    .line 257
    .line 258
    move-result v3

    .line 259
    if-eqz v3, :cond_b

    .line 260
    .line 261
    const/4 v3, 0x0

    .line 262
    goto :goto_b

    .line 263
    :cond_b
    const/16 v3, 0x8

    .line 264
    .line 265
    :goto_b
    invoke-virtual {v1, v3}, Lcom/maxmpz/widget/base/BusActionButton;->setVisibility(I)V

    .line 266
    .line 267
    .line 268
    const v3, 0x7f0d06e2

    .line 269
    .line 270
    .line 271
    invoke-virtual {v2, v3}, Lcom/maxmpz/widget/base/FastLayout;->l1(I)Landroid/view/View;

    .line 272
    .line 273
    .line 274
    move-result-object v3

    .line 275
    check-cast v3, Landroid/widget/TextView;

    .line 276
    .line 277
    invoke-virtual {v3}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 278
    .line 279
    .line 280
    move-result-object v4

    .line 281
    invoke-static {v4, v12}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 282
    .line 283
    .line 284
    check-cast v4, Lׅ/f30;

    .line 285
    .line 286
    const/4 v11, 0x1

    .line 287
    iput v11, v4, Lׅ/f30;->X:I

    .line 288
    .line 289
    if-eqz v5, :cond_c

    .line 290
    .line 291
    const/4 v5, 0x4

    .line 292
    :goto_c
    invoke-virtual {v0, v5}, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->getDp(I)I

    .line 293
    .line 294
    .line 295
    move-result v5

    .line 296
    goto :goto_d

    .line 297
    :cond_c
    const/16 v5, 0xc

    .line 298
    .line 299
    goto :goto_c

    .line 300
    :goto_d
    iput v5, v4, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 301
    .line 302
    invoke-virtual {v3, v11}, Landroid/widget/TextView;->setGravity(I)V

    .line 303
    .line 304
    .line 305
    iget-boolean v4, v0, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->t:Z

    .line 306
    .line 307
    if-eqz v4, :cond_f

    .line 308
    .line 309
    iget-object v4, v0, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->h:Lׅ/kd;

    .line 310
    .line 311
    iget-object v5, v4, Lׅ/kd;->d:Ljava/lang/String;

    .line 312
    .line 313
    if-eqz v5, :cond_e

    .line 314
    .line 315
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 316
    .line 317
    .line 318
    move-result v5

    .line 319
    if-nez v5, :cond_d

    .line 320
    .line 321
    goto :goto_e

    .line 322
    :cond_d
    iget-object v4, v4, Lׅ/kd;->d:Ljava/lang/String;

    .line 323
    .line 324
    goto :goto_f

    .line 325
    :cond_e
    :goto_e
    invoke-virtual {v0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 326
    .line 327
    .line 328
    move-result-object v4

    .line 329
    const v5, 0x7f0803e3

    .line 330
    .line 331
    .line 332
    invoke-virtual {v4, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 333
    .line 334
    .line 335
    move-result-object v4

    .line 336
    goto :goto_f

    .line 337
    :cond_f
    iget-object v4, v0, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->n:Lׅ/dw1;

    .line 338
    .line 339
    :goto_f
    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 340
    .line 341
    .line 342
    invoke-static {}, Landroid/text/method/LinkMovementMethod;->getInstance()Landroid/text/method/MovementMethod;

    .line 343
    .line 344
    .line 345
    move-result-object v4

    .line 346
    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setMovementMethod(Landroid/text/method/MovementMethod;)V

    .line 347
    .line 348
    .line 349
    const v4, 0x7f0d06e3

    .line 350
    .line 351
    .line 352
    invoke-virtual {v2, v4}, Lcom/maxmpz/widget/base/FastLayout;->l1(I)Landroid/view/View;

    .line 353
    .line 354
    .line 355
    move-result-object v4

    .line 356
    check-cast v4, Lcom/maxmpz/widget/base/ProgressBar;

    .line 357
    .line 358
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->К()Z

    .line 359
    .line 360
    .line 361
    move-result v5

    .line 362
    if-eqz v5, :cond_10

    .line 363
    .line 364
    invoke-virtual {v4}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 365
    .line 366
    .line 367
    move-result-object v5

    .line 368
    invoke-static {v5, v12}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 369
    .line 370
    .line 371
    check-cast v5, Lׅ/f30;

    .line 372
    .line 373
    const/4 v11, 0x1

    .line 374
    iput v11, v5, Lׅ/f30;->X:I

    .line 375
    .line 376
    const/4 v5, 0x0

    .line 377
    invoke-virtual {v4, v5}, Landroid/view/View;->setVisibility(I)V

    .line 378
    .line 379
    .line 380
    :goto_10
    move v4, v6

    .line 381
    move-object v6, v1

    .line 382
    move-object v1, v2

    .line 383
    move v2, v4

    .line 384
    move-object v4, v8

    .line 385
    move-object v5, v10

    .line 386
    move-object v8, v3

    .line 387
    move-object v3, v7

    .line 388
    move-object v7, v9

    .line 389
    goto :goto_11

    .line 390
    :cond_10
    const/16 v5, 0x8

    .line 391
    .line 392
    invoke-virtual {v4, v5}, Landroid/view/View;->setVisibility(I)V

    .line 393
    .line 394
    .line 395
    goto :goto_10

    .line 396
    :goto_11
    invoke-virtual/range {v0 .. v8}, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->x(Lcom/maxmpz/widget/base/FastLayout;ILandroid/widget/TextView;Landroid/widget/TextView;Lcom/maxmpz/widget/base/BusActionButton;Lcom/maxmpz/widget/base/BusActionButton;Lcom/maxmpz/widget/base/BusActionButton;Landroid/widget/TextView;)V

    .line 397
    .line 398
    .line 399
    move-object v2, v1

    .line 400
    check-cast v2, Lcom/maxmpz/widget/base/SceneFastLayout;

    .line 401
    .line 402
    iget-object v1, v2, Lcom/maxmpz/widget/base/SceneFastLayout;->u:Lׅ/rm1;

    .line 403
    .line 404
    iget-boolean v2, v0, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->m:Z

    .line 405
    .line 406
    if-eqz v2, :cond_11

    .line 407
    .line 408
    iget-boolean v2, v0, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->r:Z

    .line 409
    .line 410
    if-eqz v2, :cond_11

    .line 411
    .line 412
    sget-object v2, Lׅ/m90;->INSTANCE:Lׅ/u90;

    .line 413
    .line 414
    new-instance v3, Lׅ/ka;

    .line 415
    .line 416
    const/4 v4, 0x5

    .line 417
    invoke-direct {v3, v1, v4, v0}, Lׅ/ka;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 418
    .line 419
    .line 420
    const-wide/16 v4, 0x1f4

    .line 421
    .line 422
    invoke-virtual {v2, v3, v4, v5}, Lׅ/u90;->B(Ljava/lang/Runnable;J)V

    .line 423
    .line 424
    .line 425
    :cond_11
    return-void
.end method

.method public abstract update()V
.end method

.method public abstract x(Lcom/maxmpz/widget/base/FastLayout;ILandroid/widget/TextView;Landroid/widget/TextView;Lcom/maxmpz/widget/base/BusActionButton;Lcom/maxmpz/widget/base/BusActionButton;Lcom/maxmpz/widget/base/BusActionButton;Landroid/widget/TextView;)V
.end method

.method public abstract y()Z
.end method

.method public final В()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->X()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/PrefBase;->removePreference()V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    invoke-super {p0}, Lcom/maxmpz/audioplayer/preference/PrefBase;->В()V

    .line 12
    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    iput-boolean v0, p0, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->k:Z

    .line 16
    .line 17
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->h:Lׅ/kd;

    .line 18
    .line 19
    invoke-virtual {v0}, Lׅ/kd;->x()V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->update()V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public К()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->t:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/preference/BuyPrefBase;->u:Z

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    return v0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    return v0
.end method

.method public abstract у()Z
.end method
