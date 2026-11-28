.class public Lcom/maxmpz/audioplayer/dialogs/ListOptsActivity;
.super Lcom/maxmpz/audioplayer/BaseDialogActivity;
.source "_"


# static fields
.field public static final synthetic h:I


# instance fields
.field public f:Lׅ/bf1;

.field public g:Z


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/maxmpz/audioplayer/BaseDialogActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final H(Landroid/view/ViewParent;Landroid/widget/CompoundButton;)V
    .locals 4

    .line 1
    instance-of v0, p1, Landroid/view/ViewGroup;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    check-cast p1, Landroid/view/ViewGroup;

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    iput-boolean v0, p0, Lcom/maxmpz/audioplayer/dialogs/ListOptsActivity;->g:Z

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    const/4 v1, 0x0

    .line 12
    :goto_0
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getChildCount()I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    if-ge v1, v2, :cond_1

    .line 17
    .line 18
    invoke-virtual {p1, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    instance-of v3, v2, Landroid/widget/RadioButton;

    .line 23
    .line 24
    if-eqz v3, :cond_0

    .line 25
    .line 26
    if-eq v2, p2, :cond_0

    .line 27
    .line 28
    check-cast v2, Landroid/widget/RadioButton;

    .line 29
    .line 30
    invoke-virtual {v2, v0}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 31
    .line 32
    .line 33
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    iput-boolean v0, p0, Lcom/maxmpz/audioplayer/dialogs/ListOptsActivity;->g:Z

    .line 37
    .line 38
    :cond_2
    return-void
.end method

.method public final K(Lcom/maxmpz/widget/base/FastButton;)V
    .locals 9

    .line 1
    const v0, 0x7f0d01e0

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, v0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    instance-of v1, v0, Lׅ/ug1;

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    check-cast v0, Lׅ/ug1;

    .line 14
    .line 15
    sget-object v1, Lׅ/p20;->J0:Lׅ/ci0;

    .line 16
    .line 17
    iget v3, v1, Lׅ/zf0;->А:I

    .line 18
    .line 19
    iget v0, v0, Lׅ/ug1;->В:I

    .line 20
    .line 21
    if-ne v3, v0, :cond_0

    .line 22
    .line 23
    const/4 v0, -0x1

    .line 24
    invoke-virtual {v1, v0}, Lׅ/zf0;->у(I)V

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, Lcom/maxmpz/audioplayer/dialogs/ListOptsActivity;->f:Lׅ/bf1;

    .line 28
    .line 29
    invoke-virtual {p0, v2, v0}, Lcom/maxmpz/audioplayer/dialogs/ListOptsActivity;->Н(ILjava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    const/4 v0, 0x0

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    invoke-virtual {v1, v0}, Lׅ/zf0;->у(I)V

    .line 35
    .line 36
    .line 37
    :cond_1
    const/4 v0, 0x1

    .line 38
    :goto_0
    invoke-virtual {p1}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    const-wide/16 v3, 0xfa

    .line 43
    .line 44
    invoke-virtual {v1, v3, v4}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    const v5, 0x3dcccccd    # 0.1f

    .line 49
    .line 50
    .line 51
    if-eqz v0, :cond_2

    .line 52
    .line 53
    const/high16 v0, 0x3f800000    # 1.0f

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_2
    const v0, 0x3dcccccd    # 0.1f

    .line 57
    .line 58
    .line 59
    :goto_1
    invoke-virtual {v1, v0}, Landroid/view/ViewPropertyAnimator;->alpha(F)Landroid/view/ViewPropertyAnimator;

    .line 60
    .line 61
    .line 62
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    check-cast v0, Lcom/maxmpz/widget/base/FastLayout;

    .line 67
    .line 68
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 69
    .line 70
    .line 71
    move-result v1

    .line 72
    :goto_2
    if-ge v2, v1, :cond_4

    .line 73
    .line 74
    invoke-virtual {v0, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 75
    .line 76
    .line 77
    move-result-object v6

    .line 78
    if-eq v6, p1, :cond_3

    .line 79
    .line 80
    const-string v7, "home"

    .line 81
    .line 82
    invoke-virtual {v6}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v8

    .line 86
    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v7

    .line 90
    if-eqz v7, :cond_3

    .line 91
    .line 92
    invoke-virtual {v6}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 93
    .line 94
    .line 95
    move-result-object v6

    .line 96
    invoke-virtual {v6, v3, v4}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    .line 97
    .line 98
    .line 99
    move-result-object v6

    .line 100
    invoke-virtual {v6, v5}, Landroid/view/ViewPropertyAnimator;->alpha(F)Landroid/view/ViewPropertyAnimator;

    .line 101
    .line 102
    .line 103
    :cond_3
    add-int/lit8 v2, v2, 0x1

    .line 104
    .line 105
    goto :goto_2

    .line 106
    :cond_4
    return-void
.end method

.method public onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const v0, 0x7f0d0234

    .line 6
    .line 7
    .line 8
    if-ne p1, v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->collapseDialog()V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 23

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    invoke-super/range {p0 .. p1}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->onCreate(Landroid/os/Bundle;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v1}, Landroid/app/Activity;->isFinishing()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    invoke-virtual {v1}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 14
    .line 15
    .line 16
    move-result-object v6

    .line 17
    invoke-virtual {v6}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    if-nez v0, :cond_2

    .line 22
    .line 23
    const-string v0, "obj"

    .line 24
    .line 25
    invoke-virtual {v6, v0}, Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    check-cast v2, Landroid/net/Uri;

    .line 30
    .line 31
    if-nez v2, :cond_3

    .line 32
    .line 33
    invoke-virtual {v6, v0}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-static {v0}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    if-eqz v2, :cond_1

    .line 42
    .line 43
    invoke-virtual {v1}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->collapseDialog()V

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :cond_1
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    :cond_2
    move-object v2, v0

    .line 52
    :cond_3
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    const-string v3, "RestLibrary"

    .line 57
    .line 58
    invoke-virtual {v0, v3}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    move-object v7, v0

    .line 63
    check-cast v7, Lׅ/bf1;

    .line 64
    .line 65
    if-eqz v7, :cond_24

    .line 66
    .line 67
    iput-object v7, v1, Lcom/maxmpz/audioplayer/dialogs/ListOptsActivity;->f:Lׅ/bf1;

    .line 68
    .line 69
    invoke-virtual {v7, v2}, Lׅ/bf1;->у(Landroid/net/Uri;)Lׅ/rg1;

    .line 70
    .line 71
    .line 72
    move-result-object v8

    .line 73
    if-nez v8, :cond_4

    .line 74
    .line 75
    invoke-virtual {v1}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->collapseDialog()V

    .line 76
    .line 77
    .line 78
    return-void

    .line 79
    :cond_4
    invoke-interface {v8}, Lׅ/ae1;->E0()I

    .line 80
    .line 81
    .line 82
    move-result v9

    .line 83
    instance-of v0, v8, Lׅ/bf1;

    .line 84
    .line 85
    const/4 v12, 0x1

    .line 86
    const/4 v13, 0x0

    .line 87
    if-eqz v0, :cond_9

    .line 88
    .line 89
    iget-object v0, v1, Lcom/maxmpz/audioplayer/dialogs/ListOptsActivity;->f:Lׅ/bf1;

    .line 90
    .line 91
    iget-object v0, v0, Lׅ/bf1;->t:Lkotlin/Lazy;

    .line 92
    .line 93
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    check-cast v0, Lׅ/vg1;

    .line 98
    .line 99
    iget-object v0, v0, Lׅ/vg1;->В:[Lׅ/ug1;

    .line 100
    .line 101
    sget-object v5, Lׅ/p20;->I0:Lׅ/ci0;

    .line 102
    .line 103
    iget v5, v5, Lׅ/zf0;->А:I

    .line 104
    .line 105
    const v14, 0x7f0d0266

    .line 106
    .line 107
    .line 108
    invoke-virtual {v1, v14}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 109
    .line 110
    .line 111
    move-result-object v14

    .line 112
    check-cast v14, Lcom/maxmpz/widget/base/FastLayout;

    .line 113
    .line 114
    new-instance v15, Lׅ/vk0;

    .line 115
    .line 116
    invoke-direct {v15, v1, v13}, Lׅ/vk0;-><init>(Lcom/maxmpz/audioplayer/dialogs/ListOptsActivity;I)V

    .line 117
    .line 118
    .line 119
    const/high16 p1, 0x2000000

    .line 120
    .line 121
    new-instance v3, Lׅ/xk0;

    .line 122
    .line 123
    invoke-direct {v3, v1, v13}, Lׅ/xk0;-><init>(Lcom/maxmpz/audioplayer/dialogs/ListOptsActivity;I)V

    .line 124
    .line 125
    .line 126
    new-instance v4, Lׅ/xk0;

    .line 127
    .line 128
    invoke-direct {v4, v1, v12}, Lׅ/xk0;-><init>(Lcom/maxmpz/audioplayer/dialogs/ListOptsActivity;I)V

    .line 129
    .line 130
    .line 131
    array-length v12, v0

    .line 132
    const/4 v11, 0x0

    .line 133
    :goto_0
    if-ge v11, v12, :cond_8

    .line 134
    .line 135
    aget-object v10, v0, v11

    .line 136
    .line 137
    move-object/from16 v17, v0

    .line 138
    .line 139
    new-instance v0, Lcom/maxmpz/widget/base/FastButton;

    .line 140
    .line 141
    move/from16 v18, v5

    .line 142
    .line 143
    const v5, 0x7f0e03b8

    .line 144
    .line 145
    .line 146
    move-object/from16 v19, v7

    .line 147
    .line 148
    const/4 v7, 0x0

    .line 149
    invoke-direct {v0, v1, v7, v13, v5}, Lcom/maxmpz/widget/base/FastButton;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 150
    .line 151
    .line 152
    move/from16 v20, v11

    .line 153
    .line 154
    new-instance v11, Lׅ/f30;

    .line 155
    .line 156
    invoke-direct {v11, v1, v7, v13, v5}, Lׅ/f30;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 157
    .line 158
    .line 159
    invoke-virtual {v14, v0, v11}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 160
    .line 161
    .line 162
    sget-object v5, Lׅ/p20;->J0:Lׅ/ci0;

    .line 163
    .line 164
    iget v5, v5, Lׅ/zf0;->А:I

    .line 165
    .line 166
    iget v7, v10, Lׅ/ug1;->В:I

    .line 167
    .line 168
    if-ne v5, v7, :cond_5

    .line 169
    .line 170
    const/high16 v5, 0x3f800000    # 1.0f

    .line 171
    .line 172
    goto :goto_1

    .line 173
    :cond_5
    const v5, 0x3dcccccd    # 0.1f

    .line 174
    .line 175
    .line 176
    :goto_1
    invoke-virtual {v0, v5}, Lcom/maxmpz/widget/base/FastTextView;->setAlpha(F)V

    .line 177
    .line 178
    .line 179
    invoke-virtual {v0, v4}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 180
    .line 181
    .line 182
    const-string v5, "home"

    .line 183
    .line 184
    invoke-virtual {v0, v5}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 185
    .line 186
    .line 187
    const v5, 0x7f0d01e0

    .line 188
    .line 189
    .line 190
    invoke-virtual {v0, v5, v10}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 191
    .line 192
    .line 193
    new-instance v0, Landroid/widget/CheckBox;

    .line 194
    .line 195
    const v5, 0x7f0e03b9

    .line 196
    .line 197
    .line 198
    const/4 v7, 0x0

    .line 199
    invoke-direct {v0, v1, v7, v13, v5}, Landroid/widget/CheckBox;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 200
    .line 201
    .line 202
    iget-object v7, v10, Lׅ/ug1;->А:Ljava/util/function/Supplier;

    .line 203
    .line 204
    invoke-interface {v7}, Ljava/util/function/Supplier;->get()Ljava/lang/Object;

    .line 205
    .line 206
    .line 207
    move-result-object v7

    .line 208
    check-cast v7, Lׅ/ig1;

    .line 209
    .line 210
    invoke-interface {v7}, Lׅ/ae1;->E0()I

    .line 211
    .line 212
    .line 213
    move-result v11

    .line 214
    invoke-virtual {v0, v11}, Landroid/widget/TextView;->setText(I)V

    .line 215
    .line 216
    .line 217
    iget v11, v10, Lׅ/ug1;->B:I

    .line 218
    .line 219
    and-int v11, v18, v11

    .line 220
    .line 221
    if-eqz v11, :cond_6

    .line 222
    .line 223
    const/4 v11, 0x1

    .line 224
    goto :goto_2

    .line 225
    :cond_6
    const/4 v11, 0x0

    .line 226
    :goto_2
    invoke-virtual {v0, v11}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 227
    .line 228
    .line 229
    invoke-virtual {v0, v15}, Landroid/widget/CompoundButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 230
    .line 231
    .line 232
    invoke-virtual {v0, v10}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 233
    .line 234
    .line 235
    invoke-virtual {v0, v3}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 236
    .line 237
    .line 238
    new-instance v10, Lׅ/f30;

    .line 239
    .line 240
    const/4 v11, 0x0

    .line 241
    invoke-direct {v10, v1, v11, v13, v5}, Lׅ/f30;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 242
    .line 243
    .line 244
    invoke-virtual {v14, v0, v10}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 245
    .line 246
    .line 247
    invoke-interface {v7}, Lׅ/ig1;->c()I

    .line 248
    .line 249
    .line 250
    move-result v5

    .line 251
    if-eqz v5, :cond_7

    .line 252
    .line 253
    const/4 v7, -0x1

    .line 254
    invoke-virtual {v1, v14, v0, v5, v7}, Lcom/maxmpz/audioplayer/dialogs/ListOptsActivity;->К(Lcom/maxmpz/widget/base/FastLayout;Landroid/widget/CompoundButton;II)V

    .line 255
    .line 256
    .line 257
    :cond_7
    add-int/lit8 v11, v20, 0x1

    .line 258
    .line 259
    move-object/from16 v0, v17

    .line 260
    .line 261
    move/from16 v5, v18

    .line 262
    .line 263
    move-object/from16 v7, v19

    .line 264
    .line 265
    goto/16 :goto_0

    .line 266
    .line 267
    :cond_8
    move-object/from16 v19, v7

    .line 268
    .line 269
    invoke-virtual {v14, v13}, Landroid/view/View;->setVisibility(I)V

    .line 270
    .line 271
    .line 272
    goto :goto_5

    .line 273
    :cond_9
    move-object/from16 v19, v7

    .line 274
    .line 275
    const/high16 p1, 0x2000000

    .line 276
    .line 277
    instance-of v0, v8, Lׅ/yh1;

    .line 278
    .line 279
    if-eqz v0, :cond_c

    .line 280
    .line 281
    const v0, 0x7f0d0215

    .line 282
    .line 283
    .line 284
    invoke-virtual {v1, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 285
    .line 286
    .line 287
    move-result-object v0

    .line 288
    check-cast v0, Lcom/maxmpz/widget/base/FastLayout;

    .line 289
    .line 290
    new-instance v3, Lׅ/vk0;

    .line 291
    .line 292
    const/4 v4, 0x1

    .line 293
    invoke-direct {v3, v1, v4}, Lׅ/vk0;-><init>(Lcom/maxmpz/audioplayer/dialogs/ListOptsActivity;I)V

    .line 294
    .line 295
    .line 296
    iget-object v5, v1, Lcom/maxmpz/audioplayer/dialogs/ListOptsActivity;->f:Lׅ/bf1;

    .line 297
    .line 298
    invoke-virtual {v5}, Lׅ/bf1;->getSearch()Lׅ/yh1;

    .line 299
    .line 300
    .line 301
    move-result-object v5

    .line 302
    sget-object v7, Lׅ/n20;->H:Lׅ/yf0;

    .line 303
    .line 304
    iget v7, v7, Lׅ/zf0;->А:I

    .line 305
    .line 306
    invoke-virtual {v5}, Lׅ/yh1;->w1()[Lׅ/ai1;

    .line 307
    .line 308
    .line 309
    move-result-object v5

    .line 310
    const/4 v10, 0x0

    .line 311
    :goto_3
    array-length v11, v5

    .line 312
    if-ge v10, v11, :cond_b

    .line 313
    .line 314
    aget-object v11, v5, v10

    .line 315
    .line 316
    check-cast v11, Lׅ/rg1;

    .line 317
    .line 318
    shl-int v12, v4, v10

    .line 319
    .line 320
    new-instance v4, Landroid/widget/CheckBox;

    .line 321
    .line 322
    invoke-direct {v4, v1}, Landroid/widget/CheckBox;-><init>(Landroid/content/Context;)V

    .line 323
    .line 324
    .line 325
    invoke-interface {v11}, Lׅ/ae1;->E0()I

    .line 326
    .line 327
    .line 328
    move-result v11

    .line 329
    invoke-virtual {v4, v11}, Landroid/widget/TextView;->setText(I)V

    .line 330
    .line 331
    .line 332
    and-int v11, v7, v12

    .line 333
    .line 334
    if-eqz v11, :cond_a

    .line 335
    .line 336
    const/4 v11, 0x1

    .line 337
    goto :goto_4

    .line 338
    :cond_a
    const/4 v11, 0x0

    .line 339
    :goto_4
    invoke-virtual {v4, v11}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 340
    .line 341
    .line 342
    invoke-virtual {v4, v3}, Landroid/widget/CompoundButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 343
    .line 344
    .line 345
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 346
    .line 347
    .line 348
    move-result-object v11

    .line 349
    invoke-virtual {v4, v11}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 350
    .line 351
    .line 352
    new-instance v11, Lׅ/f30;

    .line 353
    .line 354
    const/4 v12, -0x2

    .line 355
    const/4 v14, -0x1

    .line 356
    invoke-direct {v11, v14, v12}, Lׅ/f30;-><init>(II)V

    .line 357
    .line 358
    .line 359
    iget v12, v11, Lׅ/f30;->C:I

    .line 360
    .line 361
    or-int v12, v12, p1

    .line 362
    .line 363
    iput v12, v11, Lׅ/f30;->C:I

    .line 364
    .line 365
    invoke-virtual {v0, v4, v11}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 366
    .line 367
    .line 368
    add-int/lit8 v10, v10, 0x1

    .line 369
    .line 370
    const/4 v4, 0x1

    .line 371
    goto :goto_3

    .line 372
    :cond_b
    invoke-virtual {v0, v13}, Landroid/view/View;->setVisibility(I)V

    .line 373
    .line 374
    .line 375
    :cond_c
    :goto_5
    invoke-interface {v8}, Lׅ/ae1;->i0()Lׅ/rg1;

    .line 376
    .line 377
    .line 378
    instance-of v0, v8, Lׅ/gg1;

    .line 379
    .line 380
    const/4 v10, 0x3

    .line 381
    if-eqz v0, :cond_13

    .line 382
    .line 383
    move-object v0, v8

    .line 384
    check-cast v0, Lׅ/gg1;

    .line 385
    .line 386
    invoke-interface {v0}, Lׅ/gg1;->b()I

    .line 387
    .line 388
    .line 389
    move-result v3

    .line 390
    const/4 v14, -0x1

    .line 391
    if-ne v3, v14, :cond_d

    .line 392
    .line 393
    goto :goto_6

    .line 394
    :cond_d
    invoke-interface {v0}, Lׅ/gg1;->f()[I

    .line 395
    .line 396
    .line 397
    move-result-object v4

    .line 398
    sget-object v5, Lׅ/pl2;->X:[I

    .line 399
    .line 400
    if-ne v4, v5, :cond_e

    .line 401
    .line 402
    :goto_6
    goto/16 :goto_a

    .line 403
    .line 404
    :cond_e
    const v5, -0x40000001    # -1.9999999f

    .line 405
    .line 406
    .line 407
    and-int/2addr v5, v3

    .line 408
    const v11, 0x7f0d0268

    .line 409
    .line 410
    .line 411
    invoke-virtual {v1, v11}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 412
    .line 413
    .line 414
    move-result-object v11

    .line 415
    check-cast v11, Lcom/maxmpz/widget/base/FastLayout;

    .line 416
    .line 417
    if-eqz v4, :cond_11

    .line 418
    .line 419
    array-length v12, v4

    .line 420
    rem-int/2addr v12, v10

    .line 421
    if-nez v12, :cond_11

    .line 422
    .line 423
    new-instance v12, Lׅ/zk0;

    .line 424
    .line 425
    invoke-direct {v12, v1, v0, v13}, Lׅ/zk0;-><init>(Lcom/maxmpz/audioplayer/dialogs/ListOptsActivity;Lׅ/gg1;I)V

    .line 426
    .line 427
    .line 428
    const/4 v14, 0x0

    .line 429
    :goto_7
    array-length v15, v4

    .line 430
    div-int/2addr v15, v10

    .line 431
    if-ge v14, v15, :cond_11

    .line 432
    .line 433
    mul-int/lit8 v15, v14, 0x3

    .line 434
    .line 435
    const/16 v17, 0x3

    .line 436
    .line 437
    aget v10, v4, v15

    .line 438
    .line 439
    add-int/lit8 v18, v15, 0x1

    .line 440
    .line 441
    const/16 v20, 0x2

    .line 442
    .line 443
    aget v7, v4, v18

    .line 444
    .line 445
    add-int/lit8 v15, v15, 0x2

    .line 446
    .line 447
    aget v15, v4, v15

    .line 448
    .line 449
    move/from16 v18, v3

    .line 450
    .line 451
    new-instance v3, Landroid/widget/RadioButton;

    .line 452
    .line 453
    move-object/from16 v21, v4

    .line 454
    .line 455
    const v4, 0x7f0e044d

    .line 456
    .line 457
    .line 458
    move/from16 v22, v14

    .line 459
    .line 460
    const/4 v14, 0x0

    .line 461
    invoke-direct {v3, v1, v14, v13, v4}, Landroid/widget/RadioButton;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 462
    .line 463
    .line 464
    invoke-virtual {v3, v10}, Landroid/widget/TextView;->setText(I)V

    .line 465
    .line 466
    .line 467
    if-ne v5, v7, :cond_f

    .line 468
    .line 469
    const/4 v4, 0x1

    .line 470
    goto :goto_8

    .line 471
    :cond_f
    const/4 v4, 0x0

    .line 472
    :goto_8
    invoke-virtual {v3, v4}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 473
    .line 474
    .line 475
    invoke-virtual {v3, v12}, Landroid/widget/CompoundButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 476
    .line 477
    .line 478
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 479
    .line 480
    .line 481
    move-result-object v4

    .line 482
    invoke-virtual {v3, v4}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 483
    .line 484
    .line 485
    new-instance v4, Lׅ/f30;

    .line 486
    .line 487
    const/4 v7, -0x2

    .line 488
    const/4 v14, -0x1

    .line 489
    invoke-direct {v4, v14, v7}, Lׅ/f30;-><init>(II)V

    .line 490
    .line 491
    .line 492
    iget v7, v4, Lׅ/f30;->C:I

    .line 493
    .line 494
    or-int v7, v7, p1

    .line 495
    .line 496
    iput v7, v4, Lׅ/f30;->C:I

    .line 497
    .line 498
    invoke-virtual {v11, v3, v4}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 499
    .line 500
    .line 501
    if-eqz v15, :cond_10

    .line 502
    .line 503
    invoke-virtual {v1, v11, v3, v15, v14}, Lcom/maxmpz/audioplayer/dialogs/ListOptsActivity;->К(Lcom/maxmpz/widget/base/FastLayout;Landroid/widget/CompoundButton;II)V

    .line 504
    .line 505
    .line 506
    :cond_10
    add-int/lit8 v14, v22, 0x1

    .line 507
    .line 508
    move/from16 v3, v18

    .line 509
    .line 510
    move-object/from16 v4, v21

    .line 511
    .line 512
    const/4 v10, 0x3

    .line 513
    goto :goto_7

    .line 514
    :cond_11
    move/from16 v18, v3

    .line 515
    .line 516
    const/16 v17, 0x3

    .line 517
    .line 518
    const/16 v20, 0x2

    .line 519
    .line 520
    const/high16 v3, 0x40000000    # 2.0f

    .line 521
    .line 522
    and-int v3, v18, v3

    .line 523
    .line 524
    new-instance v4, Landroid/widget/CheckBox;

    .line 525
    .line 526
    invoke-direct {v4, v1}, Landroid/widget/CheckBox;-><init>(Landroid/content/Context;)V

    .line 527
    .line 528
    .line 529
    const v5, 0x7f0808a9

    .line 530
    .line 531
    .line 532
    invoke-virtual {v4, v5}, Landroid/widget/TextView;->setText(I)V

    .line 533
    .line 534
    .line 535
    if-eqz v3, :cond_12

    .line 536
    .line 537
    const/4 v3, 0x1

    .line 538
    goto :goto_9

    .line 539
    :cond_12
    const/4 v3, 0x0

    .line 540
    :goto_9
    invoke-virtual {v4, v3}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 541
    .line 542
    .line 543
    new-instance v3, Lׅ/zk0;

    .line 544
    .line 545
    const/4 v5, 0x1

    .line 546
    invoke-direct {v3, v1, v0, v5}, Lׅ/zk0;-><init>(Lcom/maxmpz/audioplayer/dialogs/ListOptsActivity;Lׅ/gg1;I)V

    .line 547
    .line 548
    .line 549
    invoke-virtual {v4, v3}, Landroid/widget/CompoundButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 550
    .line 551
    .line 552
    new-instance v0, Lׅ/f30;

    .line 553
    .line 554
    const/4 v7, -0x2

    .line 555
    const/4 v14, -0x1

    .line 556
    invoke-direct {v0, v14, v7}, Lׅ/f30;-><init>(II)V

    .line 557
    .line 558
    .line 559
    iget v3, v0, Lׅ/f30;->C:I

    .line 560
    .line 561
    or-int v3, v3, p1

    .line 562
    .line 563
    iput v3, v0, Lׅ/f30;->C:I

    .line 564
    .line 565
    invoke-virtual {v11, v4, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 566
    .line 567
    .line 568
    invoke-virtual {v11, v13}, Landroid/view/View;->setVisibility(I)V

    .line 569
    .line 570
    .line 571
    goto :goto_b

    .line 572
    :cond_13
    :goto_a
    const/16 v17, 0x3

    .line 573
    .line 574
    const/16 v20, 0x2

    .line 575
    .line 576
    :goto_b
    instance-of v0, v8, Lׅ/xf1;

    .line 577
    .line 578
    if-eqz v0, :cond_16

    .line 579
    .line 580
    move-object v0, v8

    .line 581
    check-cast v0, Lׅ/xf1;

    .line 582
    .line 583
    const v3, 0x7f0d0267

    .line 584
    .line 585
    .line 586
    invoke-virtual {v1, v3}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 587
    .line 588
    .line 589
    move-result-object v3

    .line 590
    check-cast v3, Lcom/maxmpz/widget/base/FastLayout;

    .line 591
    .line 592
    invoke-virtual {v3, v13}, Landroid/view/View;->setVisibility(I)V

    .line 593
    .line 594
    .line 595
    invoke-interface {v0}, Lׅ/xf1;->с()I

    .line 596
    .line 597
    .line 598
    move-result v4

    .line 599
    invoke-static {v4}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 600
    .line 601
    .line 602
    move-result-object v4

    .line 603
    invoke-virtual {v3, v4}, Landroid/view/View;->findViewWithTag(Ljava/lang/Object;)Landroid/view/View;

    .line 604
    .line 605
    .line 606
    move-result-object v4

    .line 607
    check-cast v4, Landroid/widget/RadioButton;

    .line 608
    .line 609
    const/4 v5, 0x1

    .line 610
    if-eqz v4, :cond_14

    .line 611
    .line 612
    invoke-virtual {v4, v5}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 613
    .line 614
    .line 615
    :cond_14
    new-instance v4, Lׅ/wk0;

    .line 616
    .line 617
    invoke-direct {v4, v1, v5, v0}, Lׅ/wk0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 618
    .line 619
    .line 620
    const/4 v0, 0x0

    .line 621
    :goto_c
    invoke-virtual {v3}, Landroid/view/ViewGroup;->getChildCount()I

    .line 622
    .line 623
    .line 624
    move-result v5

    .line 625
    if-ge v0, v5, :cond_16

    .line 626
    .line 627
    invoke-virtual {v3, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 628
    .line 629
    .line 630
    move-result-object v5

    .line 631
    instance-of v7, v5, Landroid/widget/RadioButton;

    .line 632
    .line 633
    if-eqz v7, :cond_15

    .line 634
    .line 635
    check-cast v5, Landroid/widget/RadioButton;

    .line 636
    .line 637
    invoke-virtual {v5, v4}, Landroid/widget/CompoundButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 638
    .line 639
    .line 640
    :cond_15
    add-int/lit8 v0, v0, 0x1

    .line 641
    .line 642
    goto :goto_c

    .line 643
    :cond_16
    instance-of v0, v8, Lׅ/wg1;

    .line 644
    .line 645
    if-eqz v0, :cond_17

    .line 646
    .line 647
    const v0, 0x7f0d0416

    .line 648
    .line 649
    .line 650
    invoke-virtual {v1, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 651
    .line 652
    .line 653
    move-result-object v0

    .line 654
    check-cast v0, Lcom/maxmpz/widget/base/FastLayout;

    .line 655
    .line 656
    invoke-virtual {v0, v13}, Landroid/view/View;->setVisibility(I)V

    .line 657
    .line 658
    .line 659
    const v3, 0x7f0d02f2

    .line 660
    .line 661
    .line 662
    invoke-virtual {v0, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 663
    .line 664
    .line 665
    move-result-object v3

    .line 666
    check-cast v3, Landroid/widget/TextView;

    .line 667
    .line 668
    new-instance v4, Ljava/lang/StringBuilder;

    .line 669
    .line 670
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 671
    .line 672
    .line 673
    sget-object v5, Lׅ/a20;->b1:Lׅ/ci0;

    .line 674
    .line 675
    iget v7, v5, Lׅ/zf0;->А:I

    .line 676
    .line 677
    invoke-static {v4, v7, v13}, Lcom/maxmpz/utils/Utils;->A(Ljava/lang/StringBuilder;IZ)V

    .line 678
    .line 679
    .line 680
    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 681
    .line 682
    .line 683
    const v7, 0x7f0d02e2

    .line 684
    .line 685
    .line 686
    invoke-virtual {v0, v7}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 687
    .line 688
    .line 689
    move-result-object v0

    .line 690
    check-cast v0, Landroid/widget/SeekBar;

    .line 691
    .line 692
    const/16 v7, 0x77

    .line 693
    .line 694
    invoke-virtual {v0, v7}, Landroid/widget/ProgressBar;->setMax(I)V

    .line 695
    .line 696
    .line 697
    iget v5, v5, Lׅ/zf0;->А:I

    .line 698
    .line 699
    const v7, 0xea60

    .line 700
    .line 701
    .line 702
    div-int/2addr v5, v7

    .line 703
    const/4 v7, 0x1

    .line 704
    sub-int/2addr v5, v7

    .line 705
    invoke-static {v7, v5}, Ljava/lang/Math;->max(II)I

    .line 706
    .line 707
    .line 708
    move-result v5

    .line 709
    invoke-virtual {v0, v5}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 710
    .line 711
    .line 712
    new-instance v5, Lׅ/bl0;

    .line 713
    .line 714
    invoke-direct {v5, v1, v8, v4, v3}, Lׅ/bl0;-><init>(Lcom/maxmpz/audioplayer/dialogs/ListOptsActivity;Lׅ/rg1;Ljava/lang/StringBuilder;Landroid/widget/TextView;)V

    .line 715
    .line 716
    .line 717
    invoke-virtual {v0, v5}, Landroid/widget/SeekBar;->setOnSeekBarChangeListener(Landroid/widget/SeekBar$OnSeekBarChangeListener;)V

    .line 718
    .line 719
    .line 720
    :cond_17
    invoke-interface {v8}, Lׅ/ae1;->i0()Lׅ/rg1;

    .line 721
    .line 722
    .line 723
    move-result-object v0

    .line 724
    instance-of v0, v0, Lׅ/yf1;

    .line 725
    .line 726
    if-eqz v0, :cond_19

    .line 727
    .line 728
    invoke-interface {v8}, Lׅ/ae1;->i0()Lׅ/rg1;

    .line 729
    .line 730
    .line 731
    move-result-object v0

    .line 732
    check-cast v0, Lׅ/yf1;

    .line 733
    .line 734
    move-object v3, v0

    .line 735
    check-cast v3, Lׅ/rg1;

    .line 736
    .line 737
    invoke-interface {v3, v2}, Lׅ/rg1;->P(Landroid/net/Uri;)J

    .line 738
    .line 739
    .line 740
    move-result-wide v3

    .line 741
    const-wide/16 v10, 0x0

    .line 742
    .line 743
    cmp-long v5, v3, v10

    .line 744
    .line 745
    if-nez v5, :cond_18

    .line 746
    .line 747
    goto :goto_d

    .line 748
    :cond_18
    const v5, 0x7f0d04d8

    .line 749
    .line 750
    .line 751
    invoke-virtual {v1, v5}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 752
    .line 753
    .line 754
    move-result-object v5

    .line 755
    check-cast v5, Lcom/maxmpz/widget/base/FastLayout;

    .line 756
    .line 757
    invoke-virtual {v5, v13}, Landroid/view/View;->setVisibility(I)V

    .line 758
    .line 759
    .line 760
    const v7, 0x7f0d04d9

    .line 761
    .line 762
    .line 763
    invoke-virtual {v5, v7}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 764
    .line 765
    .line 766
    move-result-object v7

    .line 767
    check-cast v7, Landroid/widget/CheckBox;

    .line 768
    .line 769
    const v10, 0x7f0d04da

    .line 770
    .line 771
    .line 772
    invoke-virtual {v5, v10}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 773
    .line 774
    .line 775
    move-result-object v5

    .line 776
    move-object v10, v5

    .line 777
    check-cast v10, Landroid/widget/CheckBox;

    .line 778
    .line 779
    invoke-virtual {v7, v13}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 780
    .line 781
    .line 782
    invoke-virtual {v10, v13}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 783
    .line 784
    .line 785
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 786
    .line 787
    .line 788
    move-result-object v5

    .line 789
    const-string v11, "__Executors"

    .line 790
    .line 791
    invoke-virtual {v5, v11}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 792
    .line 793
    .line 794
    move-result-object v11

    .line 795
    check-cast v11, Lׅ/e10;

    .line 796
    .line 797
    const-string v12, "__DbAPI"

    .line 798
    .line 799
    invoke-virtual {v5, v12}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 800
    .line 801
    .line 802
    move-result-object v5

    .line 803
    check-cast v5, Lׅ/hr;

    .line 804
    .line 805
    invoke-interface {v5}, Lׅ/hr;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 806
    .line 807
    .line 808
    move-result-object v5

    .line 809
    new-instance v12, Lׅ/e00;

    .line 810
    .line 811
    invoke-direct {v12, v0, v5, v2}, Lׅ/e00;-><init>(Lׅ/yf1;Landroid/database/sqlite/SQLiteDatabase;Landroid/net/Uri;)V

    .line 812
    .line 813
    .line 814
    invoke-virtual {v11}, Lׅ/e10;->В()Lׅ/d10;

    .line 815
    .line 816
    .line 817
    move-result-object v0

    .line 818
    iput-object v0, v12, Lׅ/ez0;->X:Lׅ/a10;

    .line 819
    .line 820
    new-instance v0, Lׅ/nc;

    .line 821
    .line 822
    const/4 v5, 0x2

    .line 823
    invoke-direct {v0, v7, v5, v10}, Lׅ/nc;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 824
    .line 825
    .line 826
    invoke-virtual {v12, v0}, Lׅ/ez0;->А(Lׅ/ez0;)V

    .line 827
    .line 828
    .line 829
    iget-object v5, v11, Lׅ/e10;->В:Lׅ/gd;

    .line 830
    .line 831
    invoke-virtual {v0, v5}, Lׅ/ez0;->y(Lׅ/a10;)V

    .line 832
    .line 833
    .line 834
    new-instance v5, Lׅ/al0;

    .line 835
    .line 836
    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    .line 837
    .line 838
    .line 839
    invoke-virtual {v0, v5}, Lׅ/ez0;->х(Ljava/lang/Object;)Lׅ/ez0;

    .line 840
    .line 841
    .line 842
    new-instance v0, Lׅ/yk0;

    .line 843
    .line 844
    const/4 v5, 0x0

    .line 845
    invoke-direct/range {v0 .. v5}, Lׅ/yk0;-><init>(Lcom/maxmpz/audioplayer/dialogs/ListOptsActivity;Landroid/net/Uri;JI)V

    .line 846
    .line 847
    .line 848
    invoke-virtual {v7, v0}, Landroid/widget/CompoundButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 849
    .line 850
    .line 851
    new-instance v0, Lׅ/yk0;

    .line 852
    .line 853
    const/4 v5, 0x1

    .line 854
    move-object/from16 v1, p0

    .line 855
    .line 856
    invoke-direct/range {v0 .. v5}, Lׅ/yk0;-><init>(Lcom/maxmpz/audioplayer/dialogs/ListOptsActivity;Landroid/net/Uri;JI)V

    .line 857
    .line 858
    .line 859
    invoke-virtual {v10, v0}, Landroid/widget/CompoundButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 860
    .line 861
    .line 862
    :cond_19
    :goto_d
    instance-of v0, v8, Lׅ/lg1;

    .line 863
    .line 864
    if-eqz v0, :cond_22

    .line 865
    .line 866
    instance-of v0, v8, Lׅ/te1;

    .line 867
    .line 868
    if-eqz v0, :cond_1a

    .line 869
    .line 870
    const-string v0, "only_files"

    .line 871
    .line 872
    invoke-virtual {v2, v0}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 873
    .line 874
    .line 875
    move-result-object v0

    .line 876
    const-string v2, "1"

    .line 877
    .line 878
    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 879
    .line 880
    .line 881
    move-result v0

    .line 882
    if-eqz v0, :cond_1a

    .line 883
    .line 884
    invoke-virtual/range {v19 .. v19}, Lׅ/bf1;->getFolders()Lׅ/ne1;

    .line 885
    .line 886
    .line 887
    move-result-object v0

    .line 888
    iget-object v0, v0, Lׅ/ne1;->Р:Lkotlin/Lazy;

    .line 889
    .line 890
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 891
    .line 892
    .line 893
    move-result-object v0

    .line 894
    check-cast v0, Lׅ/pe1;

    .line 895
    .line 896
    goto :goto_e

    .line 897
    :cond_1a
    move-object v0, v8

    .line 898
    check-cast v0, Lׅ/lg1;

    .line 899
    .line 900
    :goto_e
    const v2, 0x7f0d0269

    .line 901
    .line 902
    .line 903
    invoke-virtual {v1, v2}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 904
    .line 905
    .line 906
    move-result-object v2

    .line 907
    check-cast v2, Lcom/maxmpz/widget/base/FastLayout;

    .line 908
    .line 909
    invoke-virtual {v2, v13}, Landroid/view/View;->setVisibility(I)V

    .line 910
    .line 911
    .line 912
    invoke-interface {v0}, Lׅ/lg1;->p0()I

    .line 913
    .line 914
    .line 915
    move-result v4

    .line 916
    invoke-interface {v0}, Lׅ/lg1;->A()[I

    .line 917
    .line 918
    .line 919
    move-result-object v5

    .line 920
    array-length v7, v5

    .line 921
    rem-int/lit8 v7, v7, 0x3

    .line 922
    .line 923
    if-nez v7, :cond_1d

    .line 924
    .line 925
    new-instance v7, Lׅ/wk0;

    .line 926
    .line 927
    const/4 v8, 0x2

    .line 928
    invoke-direct {v7, v1, v8, v0}, Lׅ/wk0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 929
    .line 930
    .line 931
    const/4 v10, 0x0

    .line 932
    :goto_f
    array-length v11, v5

    .line 933
    div-int/lit8 v11, v11, 0x3

    .line 934
    .line 935
    if-ge v10, v11, :cond_1d

    .line 936
    .line 937
    mul-int/lit8 v11, v10, 0x3

    .line 938
    .line 939
    aget v12, v5, v11

    .line 940
    .line 941
    add-int/lit8 v14, v11, 0x1

    .line 942
    .line 943
    aget v14, v5, v14

    .line 944
    .line 945
    add-int/2addr v11, v8

    .line 946
    aget v11, v5, v11

    .line 947
    .line 948
    new-instance v15, Landroid/widget/RadioButton;

    .line 949
    .line 950
    const v8, 0x7f0e0562

    .line 951
    .line 952
    .line 953
    const/4 v3, 0x0

    .line 954
    invoke-direct {v15, v1, v3, v13, v8}, Landroid/widget/RadioButton;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 955
    .line 956
    .line 957
    invoke-virtual {v15, v12}, Landroid/widget/TextView;->setText(I)V

    .line 958
    .line 959
    .line 960
    if-ne v14, v4, :cond_1b

    .line 961
    .line 962
    const/4 v12, 0x1

    .line 963
    goto :goto_10

    .line 964
    :cond_1b
    const/4 v12, 0x0

    .line 965
    :goto_10
    invoke-virtual {v15, v12}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 966
    .line 967
    .line 968
    invoke-virtual {v15, v7}, Landroid/widget/CompoundButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 969
    .line 970
    .line 971
    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 972
    .line 973
    .line 974
    move-result-object v12

    .line 975
    invoke-virtual {v15, v12}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 976
    .line 977
    .line 978
    new-instance v12, Lׅ/f30;

    .line 979
    .line 980
    invoke-direct {v12, v1, v3, v13, v8}, Lׅ/f30;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 981
    .line 982
    .line 983
    invoke-virtual {v2, v15, v12}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 984
    .line 985
    .line 986
    if-eqz v11, :cond_1c

    .line 987
    .line 988
    const/4 v14, -0x1

    .line 989
    invoke-virtual {v1, v2, v15, v11, v14}, Lcom/maxmpz/audioplayer/dialogs/ListOptsActivity;->К(Lcom/maxmpz/widget/base/FastLayout;Landroid/widget/CompoundButton;II)V

    .line 990
    .line 991
    .line 992
    :cond_1c
    add-int/lit8 v10, v10, 0x1

    .line 993
    .line 994
    const/4 v8, 0x2

    .line 995
    goto :goto_f

    .line 996
    :cond_1d
    const v2, 0x7f0d0699

    .line 997
    .line 998
    .line 999
    invoke-virtual {v1, v2}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 1000
    .line 1001
    .line 1002
    move-result-object v3

    .line 1003
    check-cast v3, Lcom/maxmpz/widget/base/FastLayout;

    .line 1004
    .line 1005
    const v4, 0x7f0d069b

    .line 1006
    .line 1007
    .line 1008
    invoke-virtual {v3, v4}, Lcom/maxmpz/widget/base/FastLayout;->l1(I)Landroid/view/View;

    .line 1009
    .line 1010
    .line 1011
    move-result-object v5

    .line 1012
    check-cast v5, Landroid/widget/CheckBox;

    .line 1013
    .line 1014
    instance-of v7, v0, Lׅ/kg1;

    .line 1015
    .line 1016
    if-eqz v7, :cond_1f

    .line 1017
    .line 1018
    move-object v7, v0

    .line 1019
    check-cast v7, Lׅ/kg1;

    .line 1020
    .line 1021
    move-object v8, v7

    .line 1022
    check-cast v8, Lׅ/ie;

    .line 1023
    .line 1024
    sget-object v10, Lׅ/a20;->j:Lׅ/ci0;

    .line 1025
    .line 1026
    iget v10, v10, Lׅ/zf0;->А:I

    .line 1027
    .line 1028
    invoke-virtual {v8}, Lׅ/ie;->C()I

    .line 1029
    .line 1030
    .line 1031
    move-result v8

    .line 1032
    const/16 v16, 0x1

    .line 1033
    .line 1034
    shl-int v8, v16, v8

    .line 1035
    .line 1036
    and-int/2addr v8, v10

    .line 1037
    if-eqz v8, :cond_1e

    .line 1038
    .line 1039
    const/4 v8, 0x1

    .line 1040
    goto :goto_11

    .line 1041
    :cond_1e
    const/4 v8, 0x0

    .line 1042
    :goto_11
    invoke-virtual {v5, v8}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 1043
    .line 1044
    .line 1045
    new-instance v8, Lׅ/wk0;

    .line 1046
    .line 1047
    const/4 v10, 0x3

    .line 1048
    invoke-direct {v8, v1, v10, v7}, Lׅ/wk0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 1049
    .line 1050
    .line 1051
    invoke-virtual {v5, v8}, Landroid/widget/CompoundButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 1052
    .line 1053
    .line 1054
    invoke-virtual {v1, v2}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 1055
    .line 1056
    .line 1057
    move-result-object v2

    .line 1058
    check-cast v2, Lcom/maxmpz/widget/base/FastLayout;

    .line 1059
    .line 1060
    invoke-virtual {v2, v4}, Lcom/maxmpz/widget/base/FastLayout;->l1(I)Landroid/view/View;

    .line 1061
    .line 1062
    .line 1063
    move-result-object v2

    .line 1064
    check-cast v2, Landroid/widget/CheckBox;

    .line 1065
    .line 1066
    invoke-interface {v7}, Lׅ/lg1;->p0()I

    .line 1067
    .line 1068
    .line 1069
    move-result v4

    .line 1070
    invoke-interface {v7, v4}, Lׅ/kg1;->X(I)Z

    .line 1071
    .line 1072
    .line 1073
    move-result v4

    .line 1074
    const/16 v16, 0x1

    .line 1075
    .line 1076
    xor-int/lit8 v4, v4, 0x1

    .line 1077
    .line 1078
    invoke-virtual {v2, v4}, Landroid/view/View;->setEnabled(Z)V

    .line 1079
    .line 1080
    .line 1081
    const/4 v2, 0x1

    .line 1082
    goto :goto_12

    .line 1083
    :cond_1f
    const/16 v2, 0x8

    .line 1084
    .line 1085
    invoke-virtual {v5, v2}, Landroid/view/View;->setVisibility(I)V

    .line 1086
    .line 1087
    .line 1088
    const/4 v2, 0x0

    .line 1089
    :goto_12
    const v4, 0x7f010218

    .line 1090
    .line 1091
    .line 1092
    filled-new-array {v4}, [I

    .line 1093
    .line 1094
    .line 1095
    move-result-object v4

    .line 1096
    const v5, 0x7f0103ce

    .line 1097
    .line 1098
    .line 1099
    const/4 v7, 0x0

    .line 1100
    invoke-virtual {v1, v7, v4, v5, v13}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 1101
    .line 1102
    .line 1103
    move-result-object v4

    .line 1104
    invoke-virtual {v4, v13, v13}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 1105
    .line 1106
    .line 1107
    move-result v5

    .line 1108
    invoke-virtual {v4}, Landroid/content/res/TypedArray;->recycle()V

    .line 1109
    .line 1110
    .line 1111
    new-instance v4, Lׅ/nk0;

    .line 1112
    .line 1113
    invoke-direct {v4, v1, v5}, Lׅ/nk0;-><init>(Landroid/content/Context;I)V

    .line 1114
    .line 1115
    .line 1116
    const v5, 0x7f0d069a

    .line 1117
    .line 1118
    .line 1119
    invoke-virtual {v3, v5}, Lcom/maxmpz/widget/base/FastLayout;->l1(I)Landroid/view/View;

    .line 1120
    .line 1121
    .line 1122
    move-result-object v5

    .line 1123
    check-cast v5, Landroid/widget/CheckBox;

    .line 1124
    .line 1125
    instance-of v7, v0, Lׅ/mg1;

    .line 1126
    .line 1127
    if-eqz v7, :cond_21

    .line 1128
    .line 1129
    check-cast v0, Lׅ/mg1;

    .line 1130
    .line 1131
    move-object v7, v0

    .line 1132
    check-cast v7, Lׅ/ie;

    .line 1133
    .line 1134
    invoke-virtual {v7}, Lׅ/ie;->W0()Z

    .line 1135
    .line 1136
    .line 1137
    move-result v7

    .line 1138
    invoke-virtual {v5, v7}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 1139
    .line 1140
    .line 1141
    new-instance v7, Lׅ/wk0;

    .line 1142
    .line 1143
    invoke-direct {v7, v1, v13, v0}, Lׅ/wk0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 1144
    .line 1145
    .line 1146
    invoke-virtual {v5, v7}, Landroid/widget/CompoundButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 1147
    .line 1148
    .line 1149
    iget-boolean v0, v4, Lׅ/nk0;->L:Z

    .line 1150
    .line 1151
    if-nez v0, :cond_20

    .line 1152
    .line 1153
    invoke-virtual {v3, v5}, Landroid/view/ViewGroup;->indexOfChild(Landroid/view/View;)I

    .line 1154
    .line 1155
    .line 1156
    move-result v0

    .line 1157
    const/16 v16, 0x1

    .line 1158
    .line 1159
    add-int/lit8 v0, v0, 0x1

    .line 1160
    .line 1161
    const v4, 0x7f080495

    .line 1162
    .line 1163
    .line 1164
    invoke-virtual {v1, v3, v5, v4, v0}, Lcom/maxmpz/audioplayer/dialogs/ListOptsActivity;->К(Lcom/maxmpz/widget/base/FastLayout;Landroid/widget/CompoundButton;II)V

    .line 1165
    .line 1166
    .line 1167
    invoke-virtual {v5, v13}, Landroid/view/View;->setEnabled(Z)V

    .line 1168
    .line 1169
    .line 1170
    :cond_20
    add-int/lit8 v2, v2, 0x1

    .line 1171
    .line 1172
    goto :goto_13

    .line 1173
    :cond_21
    const/16 v0, 0x8

    .line 1174
    .line 1175
    invoke-virtual {v5, v0}, Landroid/view/View;->setVisibility(I)V

    .line 1176
    .line 1177
    .line 1178
    :goto_13
    if-lez v2, :cond_22

    .line 1179
    .line 1180
    invoke-virtual {v3, v13}, Landroid/view/View;->setVisibility(I)V

    .line 1181
    .line 1182
    .line 1183
    :cond_22
    invoke-virtual {v1, v9}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1184
    .line 1185
    .line 1186
    move-result-object v0

    .line 1187
    const/4 v5, 0x1

    .line 1188
    new-array v2, v5, [Ljava/lang/Object;

    .line 1189
    .line 1190
    aput-object v0, v2, v13

    .line 1191
    .line 1192
    const v0, 0x7f080394

    .line 1193
    .line 1194
    .line 1195
    invoke-virtual {v1, v0, v2}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 1196
    .line 1197
    .line 1198
    move-result-object v0

    .line 1199
    invoke-virtual {v1, v0}, Landroid/app/Activity;->setTitle(Ljava/lang/CharSequence;)V

    .line 1200
    .line 1201
    .line 1202
    const v0, 0x7f0d0234

    .line 1203
    .line 1204
    .line 1205
    invoke-virtual {v1, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 1206
    .line 1207
    .line 1208
    move-result-object v0

    .line 1209
    check-cast v0, Lcom/maxmpz/widget/base/FastButton;

    .line 1210
    .line 1211
    invoke-virtual {v0, v13}, Landroid/view/View;->setVisibility(I)V

    .line 1212
    .line 1213
    .line 1214
    const v2, 0x7f080205

    .line 1215
    .line 1216
    .line 1217
    invoke-virtual {v0, v2}, Lcom/maxmpz/widget/base/FastTextView;->G(I)V

    .line 1218
    .line 1219
    .line 1220
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 1221
    .line 1222
    .line 1223
    const v0, 0x7f0d0233

    .line 1224
    .line 1225
    .line 1226
    invoke-virtual {v1, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 1227
    .line 1228
    .line 1229
    move-result-object v0

    .line 1230
    const/16 v2, 0x8

    .line 1231
    .line 1232
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 1233
    .line 1234
    .line 1235
    const v0, 0x7f0d0232

    .line 1236
    .line 1237
    .line 1238
    invoke-virtual {v1, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 1239
    .line 1240
    .line 1241
    move-result-object v0

    .line 1242
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 1243
    .line 1244
    .line 1245
    const-string v0, "arg1"

    .line 1246
    .line 1247
    invoke-virtual {v6, v0, v13}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 1248
    .line 1249
    .line 1250
    move-result v0

    .line 1251
    const/4 v5, 0x1

    .line 1252
    if-ne v0, v5, :cond_23

    .line 1253
    .line 1254
    const v0, 0x7f0d0265

    .line 1255
    .line 1256
    .line 1257
    invoke-virtual {v1, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 1258
    .line 1259
    .line 1260
    move-result-object v0

    .line 1261
    const/4 v2, 0x4

    .line 1262
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 1263
    .line 1264
    .line 1265
    :cond_23
    const/4 v14, -0x1

    .line 1266
    invoke-virtual {v1, v14}, Landroid/app/Activity;->setResult(I)V

    .line 1267
    .line 1268
    .line 1269
    return-void

    .line 1270
    :cond_24
    new-instance v0, Ljava/lang/AssertionError;

    .line 1271
    .line 1272
    invoke-direct {v0}, Ljava/lang/AssertionError;-><init>()V

    .line 1273
    .line 1274
    .line 1275
    throw v0
.end method

.method public final onStop()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "__prefs"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lׅ/l3;

    .line 12
    .line 13
    iget-object v0, v0, Lׅ/l3;->А:Lׅ/m3;

    .line 14
    .line 15
    invoke-virtual {v0}, Lׅ/m3;->В()V

    .line 16
    .line 17
    .line 18
    sget-object v0, Lׅ/n20;->INSTANCE:Lׅ/n20;

    .line 19
    .line 20
    const/4 v1, 0x0

    .line 21
    invoke-virtual {v0, v1}, Lׅ/m30;->c(Z)V

    .line 22
    .line 23
    .line 24
    invoke-super {p0}, Lcom/maxmpz/audioplayer/common/BaseActivity;->onStop()V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public final К(Lcom/maxmpz/widget/base/FastLayout;Landroid/widget/CompoundButton;II)V
    .locals 3

    .line 1
    new-instance v0, Landroid/widget/TextView;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const v2, 0x7f01011d

    .line 5
    .line 6
    .line 7
    invoke-direct {v0, p0, v1, v2}, Landroid/widget/TextView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, p3}, Landroid/widget/TextView;->setText(I)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p2}, Landroid/widget/CompoundButton;->getCompoundPaddingLeft()I

    .line 14
    .line 15
    .line 16
    move-result p2

    .line 17
    new-instance p3, Lׅ/f30;

    .line 18
    .line 19
    const/4 v1, -0x1

    .line 20
    const/4 v2, -0x2

    .line 21
    invoke-direct {p3, v1, v2}, Lׅ/f30;-><init>(II)V

    .line 22
    .line 23
    .line 24
    iput p2, p3, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->getResources()Landroid/content/res/Resources;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    invoke-virtual {p2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    iget p2, p2, Landroid/util/DisplayMetrics;->density:F

    .line 35
    .line 36
    const/high16 v1, 0x40800000    # 4.0f

    .line 37
    .line 38
    mul-float p2, p2, v1

    .line 39
    .line 40
    const/high16 v1, 0x3f000000    # 0.5f

    .line 41
    .line 42
    add-float/2addr p2, v1

    .line 43
    float-to-int p2, p2

    .line 44
    iput p2, p3, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 45
    .line 46
    iget p2, p3, Lׅ/f30;->C:I

    .line 47
    .line 48
    const/high16 v1, 0x2000000

    .line 49
    .line 50
    or-int/2addr p2, v1

    .line 51
    iput p2, p3, Lׅ/f30;->C:I

    .line 52
    .line 53
    invoke-virtual {p1, v0, p4, p3}, Landroid/view/ViewGroup;->addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method public final Н(ILjava/lang/Object;)V
    .locals 7

    .line 1
    const v0, 0x7f0d015b

    .line 2
    .line 3
    .line 4
    invoke-static {p0, v0}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    const v3, 0x7f0d0049

    .line 9
    .line 10
    .line 11
    const/4 v5, 0x0

    .line 12
    move-object v2, p0

    .line 13
    move v4, p1

    .line 14
    move-object v6, p2

    .line 15
    invoke-interface/range {v1 .. v6}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method
