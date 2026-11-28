.class public final Lׅ/yl;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final synthetic B:Lׅ/x00;

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(Lׅ/x00;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/yl;->В:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/yl;->B:Lׅ/x00;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final В(Lcom/google/android/material/textfield/TextInputLayout;)V
    .locals 13

    .line 1
    iget v0, p0, Lׅ/yl;->В:I

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/yl;->B:Lׅ/x00;

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    const/4 v3, 0x0

    .line 7
    packed-switch v0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    iget-object v0, p1, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 11
    .line 12
    invoke-virtual {p1, v2}, Lcom/google/android/material/textfield/TextInputLayout;->р(Z)V

    .line 13
    .line 14
    .line 15
    iget-object p1, p1, Lcom/google/android/material/textfield/TextInputLayout;->a0:Lcom/google/android/material/internal/CheckableImageButton;

    .line 16
    .line 17
    iget-boolean v4, p1, Lcom/google/android/material/internal/CheckableImageButton;->K:Z

    .line 18
    .line 19
    if-eq v4, v2, :cond_0

    .line 20
    .line 21
    iput-boolean v2, p1, Lcom/google/android/material/internal/CheckableImageButton;->K:Z

    .line 22
    .line 23
    invoke-virtual {p1, v3}, Landroid/view/View;->sendAccessibilityEvent(I)V

    .line 24
    .line 25
    .line 26
    :cond_0
    check-cast v1, Lׅ/c41;

    .line 27
    .line 28
    iget-object p1, v1, Lׅ/c41;->х:Lׅ/ey;

    .line 29
    .line 30
    iget-object v3, v1, Lׅ/x00;->А:Lcom/google/android/material/internal/CheckableImageButton;

    .line 31
    .line 32
    invoke-static {v1}, Lׅ/c41;->A(Lׅ/c41;)Z

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    xor-int/2addr v1, v2

    .line 37
    invoke-virtual {v3, v1}, Lcom/google/android/material/internal/CheckableImageButton;->setChecked(Z)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->removeTextChangedListener(Landroid/text/TextWatcher;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->addTextChangedListener(Landroid/text/TextWatcher;)V

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :pswitch_0
    iget-object v0, p1, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 48
    .line 49
    instance-of v4, v0, Landroid/widget/AutoCompleteTextView;

    .line 50
    .line 51
    if-eqz v4, :cond_b

    .line 52
    .line 53
    check-cast v0, Landroid/widget/AutoCompleteTextView;

    .line 54
    .line 55
    check-cast v1, Lׅ/jy;

    .line 56
    .line 57
    iget-object v4, v1, Lׅ/jy;->х:Lׅ/ey;

    .line 58
    .line 59
    iget-object v5, v1, Lׅ/x00;->В:Lcom/google/android/material/textfield/TextInputLayout;

    .line 60
    .line 61
    iget v6, v5, Lcom/google/android/material/textfield/TextInputLayout;->u:I

    .line 62
    .line 63
    const/4 v7, 0x2

    .line 64
    if-ne v6, v7, :cond_1

    .line 65
    .line 66
    iget-object v6, v1, Lׅ/jy;->H:Lׅ/nq0;

    .line 67
    .line 68
    invoke-virtual {v0, v6}, Landroid/widget/AutoCompleteTextView;->setDropDownBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 69
    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_1
    if-ne v6, v2, :cond_2

    .line 73
    .line 74
    iget-object v6, v1, Lׅ/jy;->Н:Landroid/graphics/drawable/StateListDrawable;

    .line 75
    .line 76
    invoke-virtual {v0, v6}, Landroid/widget/AutoCompleteTextView;->setDropDownBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 77
    .line 78
    .line 79
    :cond_2
    :goto_0
    invoke-virtual {v0}, Landroid/widget/TextView;->getKeyListener()Landroid/text/method/KeyListener;

    .line 80
    .line 81
    .line 82
    move-result-object v6

    .line 83
    if-eqz v6, :cond_3

    .line 84
    .line 85
    goto/16 :goto_2

    .line 86
    .line 87
    :cond_3
    iget v6, v5, Lcom/google/android/material/textfield/TextInputLayout;->u:I

    .line 88
    .line 89
    if-eq v6, v2, :cond_5

    .line 90
    .line 91
    if-ne v6, v7, :cond_4

    .line 92
    .line 93
    goto :goto_1

    .line 94
    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 95
    .line 96
    invoke-direct {p1}, Ljava/lang/IllegalStateException;-><init>()V

    .line 97
    .line 98
    .line 99
    throw p1

    .line 100
    :cond_5
    :goto_1
    iget-object v8, v5, Lcom/google/android/material/textfield/TextInputLayout;->q:Lׅ/nq0;

    .line 101
    .line 102
    const v9, 0x7f010058

    .line 103
    .line 104
    .line 105
    invoke-static {v0, v9}, Lׅ/vs;->р(Landroid/view/View;I)I

    .line 106
    .line 107
    .line 108
    move-result v9

    .line 109
    new-array v10, v3, [I

    .line 110
    .line 111
    new-array v11, v7, [[I

    .line 112
    .line 113
    const v12, 0x10100a7

    .line 114
    .line 115
    .line 116
    filled-new-array {v12}, [I

    .line 117
    .line 118
    .line 119
    move-result-object v12

    .line 120
    aput-object v12, v11, v3

    .line 121
    .line 122
    aput-object v10, v11, v2

    .line 123
    .line 124
    const v10, 0x3dcccccd    # 0.1f

    .line 125
    .line 126
    .line 127
    if-ne v6, v7, :cond_6

    .line 128
    .line 129
    const v5, 0x7f01099b

    .line 130
    .line 131
    .line 132
    invoke-static {v0, v5}, Lׅ/vs;->р(Landroid/view/View;I)I

    .line 133
    .line 134
    .line 135
    move-result v5

    .line 136
    new-instance v6, Lׅ/nq0;

    .line 137
    .line 138
    iget-object v12, v8, Lׅ/nq0;->B:Lׅ/mq0;

    .line 139
    .line 140
    iget-object v12, v12, Lׅ/mq0;->В:Lׅ/lu1;

    .line 141
    .line 142
    invoke-direct {v6, v12}, Lׅ/nq0;-><init>(Lׅ/lu1;)V

    .line 143
    .line 144
    .line 145
    invoke-static {v9, v5, v10}, Lׅ/vs;->с(IIF)I

    .line 146
    .line 147
    .line 148
    move-result v9

    .line 149
    filled-new-array {v9, v3}, [I

    .line 150
    .line 151
    .line 152
    move-result-object v10

    .line 153
    new-instance v12, Landroid/content/res/ColorStateList;

    .line 154
    .line 155
    invoke-direct {v12, v11, v10}, Landroid/content/res/ColorStateList;-><init>([[I[I)V

    .line 156
    .line 157
    .line 158
    invoke-virtual {v6, v12}, Lׅ/nq0;->К(Landroid/content/res/ColorStateList;)V

    .line 159
    .line 160
    .line 161
    invoke-virtual {v6, v5}, Lׅ/nq0;->setTint(I)V

    .line 162
    .line 163
    .line 164
    filled-new-array {v9, v5}, [I

    .line 165
    .line 166
    .line 167
    move-result-object v5

    .line 168
    new-instance v9, Landroid/content/res/ColorStateList;

    .line 169
    .line 170
    invoke-direct {v9, v11, v5}, Landroid/content/res/ColorStateList;-><init>([[I[I)V

    .line 171
    .line 172
    .line 173
    new-instance v5, Lׅ/nq0;

    .line 174
    .line 175
    iget-object v10, v8, Lׅ/nq0;->B:Lׅ/mq0;

    .line 176
    .line 177
    iget-object v10, v10, Lׅ/mq0;->В:Lׅ/lu1;

    .line 178
    .line 179
    invoke-direct {v5, v10}, Lׅ/nq0;-><init>(Lׅ/lu1;)V

    .line 180
    .line 181
    .line 182
    const/4 v10, -0x1

    .line 183
    invoke-virtual {v5, v10}, Lׅ/nq0;->setTint(I)V

    .line 184
    .line 185
    .line 186
    new-instance v10, Landroid/graphics/drawable/RippleDrawable;

    .line 187
    .line 188
    invoke-direct {v10, v9, v6, v5}, Landroid/graphics/drawable/RippleDrawable;-><init>(Landroid/content/res/ColorStateList;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 189
    .line 190
    .line 191
    new-array v5, v7, [Landroid/graphics/drawable/Drawable;

    .line 192
    .line 193
    aput-object v10, v5, v3

    .line 194
    .line 195
    aput-object v8, v5, v2

    .line 196
    .line 197
    new-instance v6, Landroid/graphics/drawable/LayerDrawable;

    .line 198
    .line 199
    invoke-direct {v6, v5}, Landroid/graphics/drawable/LayerDrawable;-><init>([Landroid/graphics/drawable/Drawable;)V

    .line 200
    .line 201
    .line 202
    sget-object v5, Lׅ/t72;->В:Ljava/lang/reflect/Method;

    .line 203
    .line 204
    invoke-virtual {v0, v6}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 205
    .line 206
    .line 207
    goto :goto_2

    .line 208
    :cond_6
    if-ne v6, v2, :cond_7

    .line 209
    .line 210
    iget v5, v5, Lcom/google/android/material/textfield/TextInputLayout;->F:I

    .line 211
    .line 212
    invoke-static {v9, v5, v10}, Lׅ/vs;->с(IIF)I

    .line 213
    .line 214
    .line 215
    move-result v6

    .line 216
    filled-new-array {v6, v5}, [I

    .line 217
    .line 218
    .line 219
    move-result-object v5

    .line 220
    new-instance v6, Landroid/content/res/ColorStateList;

    .line 221
    .line 222
    invoke-direct {v6, v11, v5}, Landroid/content/res/ColorStateList;-><init>([[I[I)V

    .line 223
    .line 224
    .line 225
    new-instance v5, Landroid/graphics/drawable/RippleDrawable;

    .line 226
    .line 227
    invoke-direct {v5, v6, v8, v8}, Landroid/graphics/drawable/RippleDrawable;-><init>(Landroid/content/res/ColorStateList;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 228
    .line 229
    .line 230
    sget-object v6, Lׅ/t72;->В:Ljava/lang/reflect/Method;

    .line 231
    .line 232
    invoke-virtual {v0, v5}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 233
    .line 234
    .line 235
    :cond_7
    :goto_2
    new-instance v5, Lׅ/gy;

    .line 236
    .line 237
    invoke-direct {v5, v1, v0}, Lׅ/gy;-><init>(Lׅ/jy;Landroid/widget/AutoCompleteTextView;)V

    .line 238
    .line 239
    .line 240
    invoke-virtual {v0, v5}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 241
    .line 242
    .line 243
    iget-object v5, v1, Lׅ/jy;->Х:Lׅ/xl;

    .line 244
    .line 245
    invoke-virtual {v0, v5}, Landroid/view/View;->setOnFocusChangeListener(Landroid/view/View$OnFocusChangeListener;)V

    .line 246
    .line 247
    .line 248
    new-instance v5, Lׅ/hy;

    .line 249
    .line 250
    invoke-direct {v5, v1}, Lׅ/hy;-><init>(Lׅ/jy;)V

    .line 251
    .line 252
    .line 253
    invoke-virtual {v0, v5}, Landroid/widget/AutoCompleteTextView;->setOnDismissListener(Landroid/widget/AutoCompleteTextView$OnDismissListener;)V

    .line 254
    .line 255
    .line 256
    invoke-virtual {v0, v3}, Landroid/widget/AutoCompleteTextView;->setThreshold(I)V

    .line 257
    .line 258
    .line 259
    invoke-virtual {v0, v4}, Landroid/widget/TextView;->removeTextChangedListener(Landroid/text/TextWatcher;)V

    .line 260
    .line 261
    .line 262
    invoke-virtual {v0, v4}, Landroid/widget/TextView;->addTextChangedListener(Landroid/text/TextWatcher;)V

    .line 263
    .line 264
    .line 265
    iget-object v4, p1, Lcom/google/android/material/textfield/TextInputLayout;->a0:Lcom/google/android/material/internal/CheckableImageButton;

    .line 266
    .line 267
    iget-boolean v5, v4, Lcom/google/android/material/internal/CheckableImageButton;->K:Z

    .line 268
    .line 269
    if-eq v5, v2, :cond_8

    .line 270
    .line 271
    iput-boolean v2, v4, Lcom/google/android/material/internal/CheckableImageButton;->K:Z

    .line 272
    .line 273
    invoke-virtual {v4, v3}, Landroid/view/View;->sendAccessibilityEvent(I)V

    .line 274
    .line 275
    .line 276
    :cond_8
    const/4 v4, 0x0

    .line 277
    iget-object v5, p1, Lcom/google/android/material/textfield/TextInputLayout;->j0:Lcom/google/android/material/internal/CheckableImageButton;

    .line 278
    .line 279
    invoke-virtual {v5, v4}, Lׅ/d7;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 280
    .line 281
    .line 282
    invoke-virtual {p1, v3}, Lcom/google/android/material/textfield/TextInputLayout;->O(Z)V

    .line 283
    .line 284
    .line 285
    invoke-virtual {v0}, Landroid/widget/TextView;->getKeyListener()Landroid/text/method/KeyListener;

    .line 286
    .line 287
    .line 288
    move-result-object v0

    .line 289
    if-eqz v0, :cond_9

    .line 290
    .line 291
    goto :goto_3

    .line 292
    :cond_9
    iget-object v0, v1, Lׅ/x00;->А:Lcom/google/android/material/internal/CheckableImageButton;

    .line 293
    .line 294
    sget-object v3, Lׅ/t72;->В:Ljava/lang/reflect/Method;

    .line 295
    .line 296
    invoke-virtual {v0, v7}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 297
    .line 298
    .line 299
    :goto_3
    iget-object v0, v1, Lׅ/jy;->X:Lׅ/fy;

    .line 300
    .line 301
    iget-object v1, p1, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 302
    .line 303
    if-eqz v1, :cond_a

    .line 304
    .line 305
    invoke-static {v1, v0}, Lׅ/t72;->О(Landroid/view/View;Lׅ/i1;)V

    .line 306
    .line 307
    .line 308
    :cond_a
    invoke-virtual {p1, v2}, Lcom/google/android/material/textfield/TextInputLayout;->р(Z)V

    .line 309
    .line 310
    .line 311
    return-void

    .line 312
    :cond_b
    new-instance p1, Ljava/lang/RuntimeException;

    .line 313
    .line 314
    const-string v0, "EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used."

    .line 315
    .line 316
    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 317
    .line 318
    .line 319
    throw p1

    .line 320
    :pswitch_1
    iget-object v0, p1, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 321
    .line 322
    check-cast v1, Lׅ/cm;

    .line 323
    .line 324
    iget-object v2, v1, Lׅ/cm;->х:Lׅ/wl;

    .line 325
    .line 326
    iget-object v4, v1, Lׅ/cm;->Х:Lׅ/xl;

    .line 327
    .line 328
    invoke-static {v1}, Lׅ/cm;->A(Lׅ/cm;)Z

    .line 329
    .line 330
    .line 331
    move-result v5

    .line 332
    invoke-virtual {p1, v5}, Lcom/google/android/material/textfield/TextInputLayout;->р(Z)V

    .line 333
    .line 334
    .line 335
    iget-object p1, p1, Lcom/google/android/material/textfield/TextInputLayout;->a0:Lcom/google/android/material/internal/CheckableImageButton;

    .line 336
    .line 337
    iget-boolean v5, p1, Lcom/google/android/material/internal/CheckableImageButton;->K:Z

    .line 338
    .line 339
    if-eqz v5, :cond_c

    .line 340
    .line 341
    iput-boolean v3, p1, Lcom/google/android/material/internal/CheckableImageButton;->K:Z

    .line 342
    .line 343
    invoke-virtual {p1, v3}, Landroid/view/View;->sendAccessibilityEvent(I)V

    .line 344
    .line 345
    .line 346
    :cond_c
    invoke-virtual {v0, v4}, Landroid/view/View;->setOnFocusChangeListener(Landroid/view/View$OnFocusChangeListener;)V

    .line 347
    .line 348
    .line 349
    iget-object p1, v1, Lׅ/x00;->А:Lcom/google/android/material/internal/CheckableImageButton;

    .line 350
    .line 351
    invoke-virtual {p1, v4}, Landroid/view/View;->setOnFocusChangeListener(Landroid/view/View$OnFocusChangeListener;)V

    .line 352
    .line 353
    .line 354
    invoke-virtual {v0, v2}, Landroid/widget/TextView;->removeTextChangedListener(Landroid/text/TextWatcher;)V

    .line 355
    .line 356
    .line 357
    invoke-virtual {v0, v2}, Landroid/widget/TextView;->addTextChangedListener(Landroid/text/TextWatcher;)V

    .line 358
    .line 359
    .line 360
    return-void

    .line 361
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
