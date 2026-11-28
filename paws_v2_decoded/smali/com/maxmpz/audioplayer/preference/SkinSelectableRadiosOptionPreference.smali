.class public Lcom/maxmpz/audioplayer/preference/SkinSelectableRadiosOptionPreference;
.super Lcom/maxmpz/audioplayer/preference/BaseSkinSelectableOptionPreference;
.source "_"


# static fields
.field public static final synthetic X:I


# instance fields
.field public A:Landroid/content/res/ColorStateList;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/maxmpz/audioplayer/preference/BaseSkinSelectableOptionPreference;-><init>(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final onCreateView(Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-super/range {p0 .. p1}, Landroid/preference/Preference;->onCreateView(Landroid/view/ViewGroup;)Landroid/view/View;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    check-cast v1, Lcom/maxmpz/widget/base/FastLayout;

    .line 8
    .line 9
    const v2, 0x7f0d0237

    .line 10
    .line 11
    .line 12
    invoke-virtual {v1, v2}, Lcom/maxmpz/widget/base/FastLayout;->l1(I)Landroid/view/View;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    check-cast v2, Lcom/maxmpz/widget/base/FastLayout;

    .line 17
    .line 18
    invoke-virtual {v0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    new-instance v4, Ljava/util/ArrayList;

    .line 23
    .line 24
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 25
    .line 26
    .line 27
    new-instance v5, Lׅ/wk0;

    .line 28
    .line 29
    const/4 v6, 0x4

    .line 30
    invoke-direct {v5, v0, v6, v4}, Lׅ/wk0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    iget-object v6, v0, Lcom/maxmpz/audioplayer/preference/BaseSkinSelectableOptionPreference;->B:Lׅ/av1;

    .line 34
    .line 35
    iget-object v7, v6, Lׅ/av1;->A:Lcom/maxmpz/audioplayer/plugin/SkinSelectableSkinOptions;

    .line 36
    .line 37
    iget-object v7, v7, Lcom/maxmpz/audioplayer/plugin/SkinSelectableSkinOptions;->р:Ljava/util/ArrayList;

    .line 38
    .line 39
    invoke-static {v3}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 40
    .line 41
    .line 42
    move-result-object v8

    .line 43
    invoke-interface {v7}, Ljava/util/List;->size()I

    .line 44
    .line 45
    .line 46
    move-result v9

    .line 47
    const/4 v10, 0x0

    .line 48
    const/4 v11, 0x0

    .line 49
    :goto_0
    if-ge v11, v9, :cond_c

    .line 50
    .line 51
    invoke-interface {v7, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v12

    .line 55
    check-cast v12, Lcom/maxmpz/audioplayer/plugin/SkinOption;

    .line 56
    .line 57
    if-nez v12, :cond_0

    .line 58
    .line 59
    move-object/from16 p1, v1

    .line 60
    .line 61
    move-object/from16 v18, v2

    .line 62
    .line 63
    move-object/from16 v16, v7

    .line 64
    .line 65
    goto/16 :goto_8

    .line 66
    .line 67
    :cond_0
    const/4 v13, 0x0

    .line 68
    if-eqz v11, :cond_1

    .line 69
    .line 70
    invoke-virtual {v0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 71
    .line 72
    .line 73
    move-result-object v14

    .line 74
    new-instance v15, Landroid/view/View;

    .line 75
    .line 76
    move-object/from16 p1, v1

    .line 77
    .line 78
    const v1, 0x7f0e03b7

    .line 79
    .line 80
    .line 81
    invoke-direct {v15, v14, v13, v10, v1}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 82
    .line 83
    .line 84
    move-object/from16 v16, v7

    .line 85
    .line 86
    new-instance v7, Lׅ/f30;

    .line 87
    .line 88
    invoke-direct {v7, v14, v13, v10, v1}, Lׅ/f30;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 89
    .line 90
    .line 91
    const/high16 v1, 0x6000000

    .line 92
    .line 93
    iput v1, v7, Lׅ/f30;->C:I

    .line 94
    .line 95
    invoke-virtual {v2, v15, v7}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 96
    .line 97
    .line 98
    goto :goto_1

    .line 99
    :cond_1
    move-object/from16 p1, v1

    .line 100
    .line 101
    move-object/from16 v16, v7

    .line 102
    .line 103
    :goto_1
    const v1, 0x7f040130

    .line 104
    .line 105
    .line 106
    invoke-virtual {v8, v1, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 107
    .line 108
    .line 109
    invoke-virtual {v2}, Landroid/view/ViewGroup;->getChildCount()I

    .line 110
    .line 111
    .line 112
    move-result v1

    .line 113
    const/4 v7, 0x1

    .line 114
    sub-int/2addr v1, v7

    .line 115
    invoke-virtual {v2, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 116
    .line 117
    .line 118
    move-result-object v1

    .line 119
    check-cast v1, Lcom/maxmpz/widget/base/FastLayout;

    .line 120
    .line 121
    const v14, 0x7f0d01f2

    .line 122
    .line 123
    .line 124
    invoke-virtual {v1, v14}, Lcom/maxmpz/widget/base/FastLayout;->j1(I)Landroid/view/View;

    .line 125
    .line 126
    .line 127
    move-result-object v14

    .line 128
    check-cast v14, Landroid/widget/RadioButton;

    .line 129
    .line 130
    invoke-virtual {v12, v3}, Lcom/maxmpz/audioplayer/plugin/SkinOption;->В(Landroid/content/Context;)Ljava/lang/CharSequence;

    .line 131
    .line 132
    .line 133
    move-result-object v15

    .line 134
    invoke-virtual {v14, v15}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {v14, v12}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 138
    .line 139
    .line 140
    if-nez v11, :cond_2

    .line 141
    .line 142
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 143
    .line 144
    .line 145
    move-result-object v15

    .line 146
    check-cast v15, Lׅ/f30;

    .line 147
    .line 148
    iget v10, v15, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 149
    .line 150
    invoke-virtual {v3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 151
    .line 152
    .line 153
    move-result-object v17

    .line 154
    invoke-virtual/range {v17 .. v17}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 155
    .line 156
    .line 157
    move-result-object v13

    .line 158
    iget v13, v13, Landroid/util/DisplayMetrics;->density:F

    .line 159
    .line 160
    const/high16 v17, 0x41000000    # 8.0f

    .line 161
    .line 162
    mul-float v13, v13, v17

    .line 163
    .line 164
    const/high16 v17, 0x3f000000    # 0.5f

    .line 165
    .line 166
    add-float v13, v13, v17

    .line 167
    .line 168
    float-to-int v13, v13

    .line 169
    add-int/2addr v10, v13

    .line 170
    iput v10, v15, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 171
    .line 172
    :cond_2
    iget v10, v6, Lׅ/av1;->X:I

    .line 173
    .line 174
    invoke-virtual {v12, v10}, Lcom/maxmpz/audioplayer/plugin/SkinOption;->A(I)Z

    .line 175
    .line 176
    .line 177
    move-result v10

    .line 178
    if-eqz v10, :cond_3

    .line 179
    .line 180
    invoke-virtual {v14, v7}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 181
    .line 182
    .line 183
    :cond_3
    invoke-virtual {v14, v5}, Landroid/widget/CompoundButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 184
    .line 185
    .line 186
    invoke-virtual {v4, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 187
    .line 188
    .line 189
    const v10, 0x7f0d0596

    .line 190
    .line 191
    .line 192
    invoke-virtual {v1, v10}, Lcom/maxmpz/widget/base/FastLayout;->l1(I)Landroid/view/View;

    .line 193
    .line 194
    .line 195
    move-result-object v10

    .line 196
    check-cast v10, Lcom/maxmpz/widget/base/FastLayout;

    .line 197
    .line 198
    const v13, 0x7f0d01e1

    .line 199
    .line 200
    .line 201
    invoke-virtual {v10, v13}, Lcom/maxmpz/widget/base/FastLayout;->l1(I)Landroid/view/View;

    .line 202
    .line 203
    .line 204
    move-result-object v13

    .line 205
    check-cast v13, Landroid/widget/ImageView;

    .line 206
    .line 207
    iget-object v14, v12, Lcom/maxmpz/audioplayer/plugin/SkinOption;->y:Lׅ/yq0;

    .line 208
    .line 209
    if-eqz v14, :cond_9

    .line 210
    .line 211
    iget-object v15, v12, Lcom/maxmpz/audioplayer/plugin/SkinOption;->В:Ljava/lang/String;

    .line 212
    .line 213
    iget-object v7, v6, Lׅ/av1;->x:Lcom/maxmpz/audioplayer/plugin/SkinInfo;

    .line 214
    .line 215
    invoke-virtual {v14, v15, v7}, Lׅ/yq0;->В(Ljava/lang/String;Lcom/maxmpz/audioplayer/plugin/SkinInfo;)Landroid/graphics/drawable/Drawable;

    .line 216
    .line 217
    .line 218
    move-result-object v7

    .line 219
    invoke-virtual {v13, v7}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 220
    .line 221
    .line 222
    iget-object v7, v0, Lcom/maxmpz/audioplayer/preference/SkinSelectableRadiosOptionPreference;->A:Landroid/content/res/ColorStateList;

    .line 223
    .line 224
    if-eqz v7, :cond_4

    .line 225
    .line 226
    move-object/from16 v18, v2

    .line 227
    .line 228
    goto :goto_4

    .line 229
    :cond_4
    invoke-virtual {v0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 230
    .line 231
    .line 232
    move-result-object v7

    .line 233
    const v14, 0x1010038

    .line 234
    .line 235
    .line 236
    invoke-static {v7, v14}, Lcom/maxmpz/utils/AUtils;->E(Landroid/content/Context;I)I

    .line 237
    .line 238
    .line 239
    move-result v14

    .line 240
    if-eqz v14, :cond_6

    .line 241
    .line 242
    sget v15, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 243
    .line 244
    move-object/from16 v18, v2

    .line 245
    .line 246
    const/16 v2, 0x17

    .line 247
    .line 248
    if-lt v15, v2, :cond_5

    .line 249
    .line 250
    invoke-virtual {v7}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 251
    .line 252
    .line 253
    move-result-object v2

    .line 254
    invoke-virtual {v7}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 255
    .line 256
    .line 257
    move-result-object v7

    .line 258
    invoke-virtual {v2, v14, v7}, Landroid/content/res/Resources;->getColorStateList(ILandroid/content/res/Resources$Theme;)Landroid/content/res/ColorStateList;

    .line 259
    .line 260
    .line 261
    move-result-object v2

    .line 262
    goto :goto_2

    .line 263
    :cond_5
    invoke-static {v7, v14}, Lׅ/t8;->А(Landroid/content/Context;I)Landroid/content/res/ColorStateList;

    .line 264
    .line 265
    .line 266
    move-result-object v2

    .line 267
    :goto_2
    iput-object v2, v0, Lcom/maxmpz/audioplayer/preference/SkinSelectableRadiosOptionPreference;->A:Landroid/content/res/ColorStateList;

    .line 268
    .line 269
    goto :goto_3

    .line 270
    :cond_6
    move-object/from16 v18, v2

    .line 271
    .line 272
    :goto_3
    iget-object v7, v0, Lcom/maxmpz/audioplayer/preference/SkinSelectableRadiosOptionPreference;->A:Landroid/content/res/ColorStateList;

    .line 273
    .line 274
    :goto_4
    iget v2, v12, Lcom/maxmpz/audioplayer/plugin/SkinOption;->у:I

    .line 275
    .line 276
    const/4 v14, 0x1

    .line 277
    if-ne v2, v14, :cond_7

    .line 278
    .line 279
    move-object v2, v7

    .line 280
    goto :goto_5

    .line 281
    :cond_7
    if-nez v2, :cond_8

    .line 282
    .line 283
    const/4 v2, 0x0

    .line 284
    goto :goto_5

    .line 285
    :cond_8
    invoke-static {v2}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 286
    .line 287
    .line 288
    move-result-object v2

    .line 289
    :goto_5
    invoke-virtual {v13, v2}, Landroid/widget/ImageView;->setImageTintList(Landroid/content/res/ColorStateList;)V

    .line 290
    .line 291
    .line 292
    goto :goto_6

    .line 293
    :cond_9
    move-object/from16 v18, v2

    .line 294
    .line 295
    const/4 v2, 0x0

    .line 296
    invoke-virtual {v13, v2}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 297
    .line 298
    .line 299
    invoke-virtual {v13, v2}, Landroid/widget/ImageView;->setImageTintList(Landroid/content/res/ColorStateList;)V

    .line 300
    .line 301
    .line 302
    :goto_6
    const v2, 0x7f0d038f

    .line 303
    .line 304
    .line 305
    invoke-virtual {v1, v2}, Lcom/maxmpz/widget/base/FastLayout;->j1(I)Landroid/view/View;

    .line 306
    .line 307
    .line 308
    move-result-object v2

    .line 309
    check-cast v2, Landroid/widget/TextView;

    .line 310
    .line 311
    iget-object v7, v12, Lcom/maxmpz/audioplayer/plugin/SkinOption;->B:Ljava/lang/String;

    .line 312
    .line 313
    invoke-static {v7}, Lcom/maxmpz/utils/TUtils;->X(Ljava/lang/CharSequence;)Z

    .line 314
    .line 315
    .line 316
    move-result v7

    .line 317
    if-eqz v7, :cond_a

    .line 318
    .line 319
    invoke-virtual {v12, v3}, Lcom/maxmpz/audioplayer/plugin/SkinOption;->B(Landroid/content/Context;)Ljava/lang/CharSequence;

    .line 320
    .line 321
    .line 322
    move-result-object v7

    .line 323
    invoke-virtual {v2, v7}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 324
    .line 325
    .line 326
    goto :goto_7

    .line 327
    :cond_a
    const/16 v7, 0x8

    .line 328
    .line 329
    invoke-virtual {v2, v7}, Landroid/view/View;->setVisibility(I)V

    .line 330
    .line 331
    .line 332
    iget-object v2, v12, Lcom/maxmpz/audioplayer/plugin/SkinOption;->y:Lׅ/yq0;

    .line 333
    .line 334
    if-nez v2, :cond_b

    .line 335
    .line 336
    invoke-virtual {v10, v7}, Landroid/view/View;->setVisibility(I)V

    .line 337
    .line 338
    .line 339
    :cond_b
    :goto_7
    new-instance v2, Lׅ/cv1;

    .line 340
    .line 341
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 342
    .line 343
    .line 344
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 345
    .line 346
    .line 347
    :goto_8
    add-int/lit8 v11, v11, 0x1

    .line 348
    .line 349
    move-object/from16 v1, p1

    .line 350
    .line 351
    move-object/from16 v7, v16

    .line 352
    .line 353
    move-object/from16 v2, v18

    .line 354
    .line 355
    const/4 v10, 0x0

    .line 356
    goto/16 :goto_0

    .line 357
    .line 358
    :cond_c
    move-object/from16 p1, v1

    .line 359
    .line 360
    return-object p1
.end method

.method public setSkinOptions(Lׅ/c20;Lcom/maxmpz/audioplayer/plugin/SkinInfo;Lcom/maxmpz/audioplayer/plugin/SkinSelectableSkinOptions;I)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Lcom/maxmpz/audioplayer/preference/BaseSkinSelectableOptionPreference;->setSkinOptions(Lׅ/c20;Lcom/maxmpz/audioplayer/plugin/SkinInfo;Lcom/maxmpz/audioplayer/plugin/SkinSelectableSkinOptions;I)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    invoke-virtual {p3, p1}, Lcom/maxmpz/audioplayer/plugin/SkinOption;->B(Landroid/content/Context;)Ljava/lang/CharSequence;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p0, p1}, Landroid/preference/Preference;->setSummary(Ljava/lang/CharSequence;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
