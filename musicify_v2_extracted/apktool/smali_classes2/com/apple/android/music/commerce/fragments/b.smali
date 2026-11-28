.class public Lcom/apple/android/music/commerce/fragments/b;
.super Landroidx/fragment/app/DialogFragment;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/commerce/fragments/b$c;,
        Lcom/apple/android/music/commerce/fragments/b$e;,
        Lcom/apple/android/music/commerce/fragments/b$d;
    }
.end annotation


# static fields
.field public static final synthetic b:I


# instance fields
.field public a:Landroid/content/DialogInterface$OnDismissListener;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroidx/fragment/app/DialogFragment;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static e1(Lcom/apple/android/music/commerce/fragments/b$c;)Lcom/apple/android/music/commerce/fragments/b;
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/android/music/commerce/fragments/b;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/commerce/fragments/b;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Landroid/os/Bundle;

    .line 7
    .line 8
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 9
    .line 10
    .line 11
    iget-object v2, p0, Lcom/apple/android/music/commerce/fragments/b$c;->a:Ljava/lang/String;

    .line 12
    .line 13
    const-string v3, "dialog_title"

    .line 14
    .line 15
    invoke-virtual {v1, v3, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    iget-object v2, p0, Lcom/apple/android/music/commerce/fragments/b$c;->b:Ljava/lang/String;

    .line 19
    .line 20
    const-string v3, "dialog_message"

    .line 21
    .line 22
    invoke-virtual {v1, v3, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    iget-object v2, p0, Lcom/apple/android/music/commerce/fragments/b$c;->c:Ljava/util/ArrayList;

    .line 26
    .line 27
    const-string v3, "dialog_buttons"

    .line 28
    .line 29
    invoke-virtual {v1, v3, v2}, Landroid/os/Bundle;->putParcelableArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 30
    .line 31
    .line 32
    iget-object v2, p0, Lcom/apple/android/music/commerce/fragments/b$c;->f:Lcom/apple/android/music/commerce/fragments/b$e;

    .line 33
    .line 34
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    const-string v3, "dialog_display_position"

    .line 39
    .line 40
    invoke-virtual {v1, v3, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 41
    .line 42
    .line 43
    iget-boolean v2, p0, Lcom/apple/android/music/commerce/fragments/b$c;->d:Z

    .line 44
    .line 45
    const-string v3, "dialog_cancelable"

    .line 46
    .line 47
    invoke-virtual {v1, v3, v2}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 48
    .line 49
    .line 50
    const-string v2, "dialog_buttons_start_align"

    .line 51
    .line 52
    const/4 v3, 0x0

    .line 53
    invoke-virtual {v1, v2, v3}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v0, v1}, Landroidx/fragment/app/o;->setArguments(Landroid/os/Bundle;)V

    .line 57
    .line 58
    .line 59
    iget-boolean v1, p0, Lcom/apple/android/music/commerce/fragments/b$c;->d:Z

    .line 60
    .line 61
    invoke-virtual {v0, v1}, Landroidx/fragment/app/DialogFragment;->setCancelable(Z)V

    .line 62
    .line 63
    .line 64
    iget-object p0, p0, Lcom/apple/android/music/commerce/fragments/b$c;->e:Landroid/content/DialogInterface$OnDismissListener;

    .line 65
    .line 66
    iput-object p0, v0, Lcom/apple/android/music/commerce/fragments/b;->a:Landroid/content/DialogInterface$OnDismissListener;

    .line 67
    .line 68
    return-object v0
.end method


# virtual methods
.method public final d1(Landroid/widget/LinearLayout;Landroid/widget/LinearLayout$LayoutParams;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/widget/LinearLayout;->getOrientation()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const v0, 0x7f0705a5

    .line 6
    .line 7
    .line 8
    if-nez p1, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-virtual {p0, v0}, Landroid/content/res/Resources;->getDimension(I)F

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    float-to-int p0, p0

    .line 19
    invoke-virtual {p2, p0}, Landroid/view/ViewGroup$MarginLayoutParams;->setMarginStart(I)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    invoke-virtual {p0, v0}, Landroid/content/res/Resources;->getDimension(I)F

    .line 28
    .line 29
    .line 30
    move-result p0

    .line 31
    float-to-int p0, p0

    .line 32
    const/4 p1, 0x0

    .line 33
    invoke-virtual {p2, p1, p0, p1, p1}, Landroid/view/ViewGroup$MarginLayoutParams;->setMargins(IIII)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public final onCancel(Landroid/content/DialogInterface;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/DialogFragment;->onCancel(Landroid/content/DialogInterface;)V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/commerce/fragments/b;->a:Landroid/content/DialogInterface$OnDismissListener;

    .line 5
    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    invoke-interface {p0, p1}, Landroid/content/DialogInterface$OnDismissListener;->onDismiss(Landroid/content/DialogInterface;)V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public final onCreateDialog(Landroid/os/Bundle;)Landroid/app/Dialog;
    .locals 24

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    new-instance v2, Landroid/app/Dialog;

    .line 8
    .line 9
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    invoke-direct {v2, v3}, Landroid/app/Dialog;-><init>(Landroid/content/Context;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v2}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    const/4 v4, 0x1

    .line 21
    invoke-virtual {v3, v4}, Landroid/view/Window;->requestFeature(I)Z

    .line 22
    .line 23
    .line 24
    const v3, 0x7f0d01ef

    .line 25
    .line 26
    .line 27
    invoke-virtual {v2, v3}, Landroid/app/Dialog;->setContentView(I)V

    .line 28
    .line 29
    .line 30
    const-string v3, "dialog_cancelable"

    .line 31
    .line 32
    invoke-virtual {v1, v3}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    invoke-virtual {v2, v3}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 37
    .line 38
    .line 39
    const v3, 0x7f0a0ad7

    .line 40
    .line 41
    .line 42
    invoke-virtual {v2, v3}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    check-cast v3, Lcom/apple/android/music/common/views/CustomTextView;

    .line 47
    .line 48
    const-string v5, "dialog_title"

    .line 49
    .line 50
    invoke-virtual {v1, v5}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v5

    .line 54
    const/16 v6, 0x8

    .line 55
    .line 56
    if-eqz v5, :cond_0

    .line 57
    .line 58
    invoke-virtual {v5}, Ljava/lang/String;->isEmpty()Z

    .line 59
    .line 60
    .line 61
    move-result v7

    .line 62
    if-nez v7, :cond_0

    .line 63
    .line 64
    invoke-virtual {v3, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 65
    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_0
    invoke-virtual {v3, v6}, Landroid/view/View;->setVisibility(I)V

    .line 69
    .line 70
    .line 71
    :goto_0
    const v3, 0x7f0a0776

    .line 72
    .line 73
    .line 74
    invoke-virtual {v2, v3}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 75
    .line 76
    .line 77
    move-result-object v3

    .line 78
    check-cast v3, Lcom/apple/android/music/common/views/CustomTextView;

    .line 79
    .line 80
    new-instance v5, Landroid/text/method/ScrollingMovementMethod;

    .line 81
    .line 82
    invoke-direct {v5}, Landroid/text/method/ScrollingMovementMethod;-><init>()V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v3, v5}, Landroid/widget/TextView;->setMovementMethod(Landroid/text/method/MovementMethod;)V

    .line 86
    .line 87
    .line 88
    const-string v5, "dialog_message"

    .line 89
    .line 90
    invoke-virtual {v1, v5}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v7

    .line 94
    if-eqz v7, :cond_1

    .line 95
    .line 96
    invoke-virtual {v7}, Ljava/lang/String;->isEmpty()Z

    .line 97
    .line 98
    .line 99
    move-result v8

    .line 100
    if-nez v8, :cond_1

    .line 101
    .line 102
    invoke-virtual {v3, v7}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 103
    .line 104
    .line 105
    goto :goto_1

    .line 106
    :cond_1
    invoke-virtual {v3, v6}, Landroid/view/View;->setVisibility(I)V

    .line 107
    .line 108
    .line 109
    :goto_1
    invoke-virtual {v1, v5}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v5

    .line 113
    invoke-virtual {v3, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 114
    .line 115
    .line 116
    const v3, 0x7f0a01b2

    .line 117
    .line 118
    .line 119
    invoke-virtual {v2, v3}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 120
    .line 121
    .line 122
    move-result-object v3

    .line 123
    check-cast v3, Landroid/widget/LinearLayout;

    .line 124
    .line 125
    const-string v5, "dialog_display_position"

    .line 126
    .line 127
    invoke-virtual {v1, v5}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 128
    .line 129
    .line 130
    move-result v5

    .line 131
    sget-object v7, Lcom/apple/android/music/commerce/fragments/b$e;->HORIZONTAL:Lcom/apple/android/music/commerce/fragments/b$e;

    .line 132
    .line 133
    invoke-virtual {v7}, Ljava/lang/Enum;->ordinal()I

    .line 134
    .line 135
    .line 136
    move-result v7

    .line 137
    if-ne v5, v7, :cond_2

    .line 138
    .line 139
    const/4 v5, 0x0

    .line 140
    goto :goto_2

    .line 141
    :cond_2
    move v5, v4

    .line 142
    :goto_2
    invoke-virtual {v3, v5}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 143
    .line 144
    .line 145
    const-string v5, "dialog_buttons_start_align"

    .line 146
    .line 147
    invoke-virtual {v1, v5}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 148
    .line 149
    .line 150
    move-result v7

    .line 151
    if-ne v7, v4, :cond_3

    .line 152
    .line 153
    const v7, 0x800003

    .line 154
    .line 155
    .line 156
    goto :goto_3

    .line 157
    :cond_3
    const v7, 0x800005

    .line 158
    .line 159
    .line 160
    :goto_3
    invoke-virtual {v3, v7}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 161
    .line 162
    .line 163
    const-string v7, "dialog_buttons"

    .line 164
    .line 165
    invoke-virtual {v1, v7}, Landroid/os/Bundle;->getParcelableArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 166
    .line 167
    .line 168
    move-result-object v7

    .line 169
    const/4 v11, 0x0

    .line 170
    if-nez v7, :cond_4

    .line 171
    .line 172
    new-instance v7, Ljava/util/ArrayList;

    .line 173
    .line 174
    invoke-direct {v7, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 175
    .line 176
    .line 177
    new-instance v12, Lcom/apple/android/music/commerce/fragments/b$d;

    .line 178
    .line 179
    const v13, 0x7f1407a7

    .line 180
    .line 181
    .line 182
    invoke-virtual {v0, v13}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object v13

    .line 186
    invoke-direct {v12, v13, v11}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 187
    .line 188
    .line 189
    invoke-virtual {v7, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 190
    .line 191
    .line 192
    :cond_4
    new-instance v12, Landroid/widget/LinearLayout$LayoutParams;

    .line 193
    .line 194
    const/4 v13, -0x2

    .line 195
    invoke-direct {v12, v13, v13}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 196
    .line 197
    .line 198
    new-instance v14, Landroid/widget/LinearLayout$LayoutParams;

    .line 199
    .line 200
    invoke-direct {v14, v13, v13}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 201
    .line 202
    .line 203
    const/high16 v13, 0x41000000    # 8.0f

    .line 204
    .line 205
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 206
    .line 207
    .line 208
    move-result-object v15

    .line 209
    invoke-static {v13, v15}, Lcom/apple/android/music/utils/f1;->b(FLandroid/content/Context;)F

    .line 210
    .line 211
    .line 212
    move-result v13

    .line 213
    float-to-int v13, v13

    .line 214
    const/4 v15, 0x0

    .line 215
    :goto_4
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 216
    .line 217
    .line 218
    move-result v9

    .line 219
    if-ge v15, v9, :cond_b

    .line 220
    .line 221
    invoke-virtual {v7, v15}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 222
    .line 223
    .line 224
    move-result-object v9

    .line 225
    check-cast v9, Lcom/apple/android/music/commerce/fragments/b$d;

    .line 226
    .line 227
    new-instance v10, Lcom/apple/android/music/common/views/CustomTextButton;

    .line 228
    .line 229
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 230
    .line 231
    .line 232
    move-result-object v6

    .line 233
    invoke-direct {v10, v6}, Lcom/apple/android/music/common/views/CustomTextButton;-><init>(Landroid/content/Context;)V

    .line 234
    .line 235
    .line 236
    iget-boolean v6, v9, Lcom/apple/android/music/commerce/fragments/b$d;->d:Z

    .line 237
    .line 238
    if-nez v6, :cond_5

    .line 239
    .line 240
    const v6, 0x7f1501a5

    .line 241
    .line 242
    .line 243
    invoke-virtual {v10, v6}, Landroid/widget/TextView;->setTextAppearance(I)V

    .line 244
    .line 245
    .line 246
    goto :goto_5

    .line 247
    :cond_5
    const v6, 0x7f1501a4

    .line 248
    .line 249
    .line 250
    invoke-virtual {v10, v6}, Landroid/widget/TextView;->setTextAppearance(I)V

    .line 251
    .line 252
    .line 253
    :goto_5
    iget-boolean v6, v9, Lcom/apple/android/music/commerce/fragments/b$d;->d:Z

    .line 254
    .line 255
    iget-object v8, v9, Lcom/apple/android/music/commerce/fragments/b$d;->a:Ljava/lang/String;

    .line 256
    .line 257
    if-eqz v6, :cond_6

    .line 258
    .line 259
    invoke-virtual {v8}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 260
    .line 261
    .line 262
    move-result-object v8

    .line 263
    :cond_6
    invoke-virtual {v10, v8}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 264
    .line 265
    .line 266
    iget-object v6, v9, Lcom/apple/android/music/commerce/fragments/b$d;->c:Ljava/lang/Integer;

    .line 267
    .line 268
    if-eqz v6, :cond_7

    .line 269
    .line 270
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 271
    .line 272
    .line 273
    move-result v6

    .line 274
    invoke-virtual {v10, v6}, Landroid/widget/TextView;->setTextColor(I)V

    .line 275
    .line 276
    .line 277
    :cond_7
    invoke-virtual {v1, v5}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 278
    .line 279
    .line 280
    move-result v6

    .line 281
    if-ne v6, v4, :cond_8

    .line 282
    .line 283
    const v6, 0x800003

    .line 284
    .line 285
    .line 286
    goto :goto_6

    .line 287
    :cond_8
    const v6, 0x800005

    .line 288
    .line 289
    .line 290
    :goto_6
    invoke-virtual {v10, v6}, Landroid/widget/TextView;->setGravity(I)V

    .line 291
    .line 292
    .line 293
    new-instance v16, Lg8/a;

    .line 294
    .line 295
    invoke-virtual {v10}, Landroid/widget/TextView;->getTextSize()F

    .line 296
    .line 297
    .line 298
    move-result v6

    .line 299
    invoke-virtual {v10}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 300
    .line 301
    .line 302
    move-result-object v8

    .line 303
    invoke-static {v6, v8}, Lcom/apple/android/music/utils/f1;->c(FLandroid/content/Context;)F

    .line 304
    .line 305
    .line 306
    move-result v6

    .line 307
    move-object/from16 v23, v5

    .line 308
    .line 309
    const-wide v4, 0x100000000L

    .line 310
    .line 311
    .line 312
    .line 313
    .line 314
    invoke-static {v4, v5, v6}, LO1/q;->p(JF)J

    .line 315
    .line 316
    .line 317
    move-result-wide v17

    .line 318
    const v19, 0x7f09001f

    .line 319
    .line 320
    .line 321
    const-wide/16 v21, 0x0

    .line 322
    .line 323
    const/16 v20, 0x1c

    .line 324
    .line 325
    invoke-direct/range {v16 .. v22}, Lg8/a;-><init>(JIIJ)V

    .line 326
    .line 327
    .line 328
    move-object/from16 v4, v16

    .line 329
    .line 330
    const/16 v5, 0x8

    .line 331
    .line 332
    const/4 v6, 0x0

    .line 333
    invoke-static {v10, v11, v4, v6, v5}, Lcom/apple/android/music/utils/i1;->q(Landroid/widget/TextView;Landroid/util/AttributeSet;Lg8/a;ZI)V

    .line 334
    .line 335
    .line 336
    new-instance v4, Lcom/apple/android/music/commerce/fragments/b$a;

    .line 337
    .line 338
    invoke-direct {v4, v0, v9}, Lcom/apple/android/music/commerce/fragments/b$a;-><init>(Lcom/apple/android/music/commerce/fragments/b;Lcom/apple/android/music/commerce/fragments/b$d;)V

    .line 339
    .line 340
    .line 341
    invoke-virtual {v10, v4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 342
    .line 343
    .line 344
    if-nez v15, :cond_a

    .line 345
    .line 346
    invoke-virtual {v3}, Landroid/widget/LinearLayout;->getOrientation()I

    .line 347
    .line 348
    .line 349
    move-result v4

    .line 350
    if-nez v4, :cond_9

    .line 351
    .line 352
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 353
    .line 354
    .line 355
    move-result-object v4

    .line 356
    const v6, 0x7f0705a5

    .line 357
    .line 358
    .line 359
    invoke-virtual {v4, v6}, Landroid/content/res/Resources;->getDimension(I)F

    .line 360
    .line 361
    .line 362
    move-result v4

    .line 363
    float-to-int v4, v4

    .line 364
    invoke-virtual {v12, v4}, Landroid/view/ViewGroup$MarginLayoutParams;->setMarginStart(I)V

    .line 365
    .line 366
    .line 367
    const/4 v6, 0x0

    .line 368
    goto :goto_7

    .line 369
    :cond_9
    const/4 v6, 0x0

    .line 370
    invoke-virtual {v12, v6, v6, v6, v6}, Landroid/view/ViewGroup$MarginLayoutParams;->setMargins(IIII)V

    .line 371
    .line 372
    .line 373
    :goto_7
    invoke-virtual {v3, v10, v12}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 374
    .line 375
    .line 376
    goto :goto_8

    .line 377
    :cond_a
    const/4 v6, 0x0

    .line 378
    invoke-virtual {v0, v3, v14}, Lcom/apple/android/music/commerce/fragments/b;->d1(Landroid/widget/LinearLayout;Landroid/widget/LinearLayout$LayoutParams;)V

    .line 379
    .line 380
    .line 381
    invoke-virtual {v3, v10, v14}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 382
    .line 383
    .line 384
    :goto_8
    invoke-virtual {v10, v13, v13, v13, v13}, Landroid/view/View;->setPadding(IIII)V

    .line 385
    .line 386
    .line 387
    add-int/lit8 v15, v15, 0x1

    .line 388
    .line 389
    move v6, v5

    .line 390
    move-object/from16 v5, v23

    .line 391
    .line 392
    const/4 v4, 0x1

    .line 393
    goto/16 :goto_4

    .line 394
    .line 395
    :cond_b
    invoke-virtual {v2}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 396
    .line 397
    .line 398
    move-result-object v1

    .line 399
    invoke-virtual {v1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 400
    .line 401
    .line 402
    move-result-object v1

    .line 403
    invoke-virtual {v1}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 404
    .line 405
    .line 406
    move-result-object v1

    .line 407
    new-instance v4, Lcom/apple/android/music/commerce/fragments/b$b;

    .line 408
    .line 409
    invoke-direct {v4, v0, v3, v12, v14}, Lcom/apple/android/music/commerce/fragments/b$b;-><init>(Lcom/apple/android/music/commerce/fragments/b;Landroid/widget/LinearLayout;Landroid/widget/LinearLayout$LayoutParams;Landroid/widget/LinearLayout$LayoutParams;)V

    .line 410
    .line 411
    .line 412
    invoke-virtual {v1, v4}, Landroid/view/ViewTreeObserver;->addOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V

    .line 413
    .line 414
    .line 415
    invoke-virtual {v2}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 416
    .line 417
    .line 418
    move-result-object v0

    .line 419
    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 420
    .line 421
    .line 422
    move-result-object v0

    .line 423
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 424
    .line 425
    .line 426
    return-object v2
.end method

.method public final show(Landroidx/fragment/app/G;Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroidx/fragment/app/a;

    .line 5
    .line 6
    invoke-direct {v0, p1}, Landroidx/fragment/app/a;-><init>(Landroidx/fragment/app/G;)V

    .line 7
    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    const/4 v1, 0x1

    .line 11
    invoke-virtual {v0, p1, p0, p2, v1}, Landroidx/fragment/app/a;->d(ILandroidx/fragment/app/o;Ljava/lang/String;I)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, v1}, Landroidx/fragment/app/a;->h(Z)I

    .line 15
    .line 16
    .line 17
    return-void
.end method
