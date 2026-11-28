.class public Lׅ/hf;
.super Lׅ/m1;
.source "_"


# instance fields
.field public final synthetic A:I

.field public final х:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/hf;->A:I

    iput-object p2, p0, Lׅ/hf;->х:Ljava/lang/Object;

    invoke-direct {p0}, Lׅ/m1;-><init>()V

    return-void
.end method

.method public constructor <init>(Lcom/google/android/material/textfield/TextInputLayout;)V
    .locals 1

    const/4 v0, 0x3

    iput v0, p0, Lׅ/hf;->A:I

    .line 2
    invoke-direct {p0}, Lׅ/m1;-><init>()V

    .line 3
    iput-object p1, p0, Lׅ/hf;->х:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public A(Landroid/view/View;Lׅ/q1;)V
    .locals 18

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
    iget v3, v0, Lׅ/hf;->A:I

    .line 8
    .line 9
    const/high16 v4, 0x100000

    .line 10
    .line 11
    const/4 v5, -0x1

    .line 12
    const/4 v6, 0x0

    .line 13
    iget-object v7, v0, Lׅ/hf;->х:Ljava/lang/Object;

    .line 14
    .line 15
    const/4 v8, 0x1

    .line 16
    iget-object v9, v0, Lׅ/m1;->В:Landroid/view/View$AccessibilityDelegate;

    .line 17
    .line 18
    packed-switch v3, :pswitch_data_0

    .line 19
    .line 20
    .line 21
    iget-object v3, v2, Lׅ/q1;->В:Landroid/view/accessibility/AccessibilityNodeInfo;

    .line 22
    .line 23
    invoke-virtual {v9, v1, v3}, Landroid/view/View$AccessibilityDelegate;->onInitializeAccessibilityNodeInfo(Landroid/view/View;Landroid/view/accessibility/AccessibilityNodeInfo;)V

    .line 24
    .line 25
    .line 26
    const-string v1, "androidx.viewpager.widget.ViewPager"

    .line 27
    .line 28
    invoke-virtual {v3, v1}, Landroid/view/accessibility/AccessibilityNodeInfo;->setClassName(Ljava/lang/CharSequence;)V

    .line 29
    .line 30
    .line 31
    check-cast v7, Landroidx/viewpager/widget/ViewPager;

    .line 32
    .line 33
    iget-object v1, v7, Landroidx/viewpager/widget/ViewPager;->K:Lׅ/w60;

    .line 34
    .line 35
    if-eqz v1, :cond_0

    .line 36
    .line 37
    invoke-virtual {v1}, Lׅ/w60;->А()I

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    if-le v1, v8, :cond_0

    .line 42
    .line 43
    const/4 v6, 0x1

    .line 44
    :cond_0
    invoke-virtual {v3, v6}, Landroid/view/accessibility/AccessibilityNodeInfo;->setScrollable(Z)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v7, v8}, Landroidx/viewpager/widget/ViewPager;->canScrollHorizontally(I)Z

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    if-eqz v1, :cond_1

    .line 52
    .line 53
    const/16 v1, 0x1000

    .line 54
    .line 55
    invoke-virtual {v2, v1}, Lׅ/q1;->В(I)V

    .line 56
    .line 57
    .line 58
    :cond_1
    invoke-virtual {v7, v5}, Landroidx/viewpager/widget/ViewPager;->canScrollHorizontally(I)Z

    .line 59
    .line 60
    .line 61
    move-result v1

    .line 62
    if-eqz v1, :cond_2

    .line 63
    .line 64
    const/16 v1, 0x2000

    .line 65
    .line 66
    invoke-virtual {v2, v1}, Lׅ/q1;->В(I)V

    .line 67
    .line 68
    .line 69
    :cond_2
    return-void

    .line 70
    :pswitch_0
    iget-object v3, v2, Lׅ/q1;->В:Landroid/view/accessibility/AccessibilityNodeInfo;

    .line 71
    .line 72
    invoke-virtual {v9, v1, v3}, Landroid/view/View$AccessibilityDelegate;->onInitializeAccessibilityNodeInfo(Landroid/view/View;Landroid/view/accessibility/AccessibilityNodeInfo;)V

    .line 73
    .line 74
    .line 75
    check-cast v7, Lcom/google/android/material/textfield/TextInputLayout;

    .line 76
    .line 77
    iget-object v1, v7, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 78
    .line 79
    const/4 v4, 0x0

    .line 80
    if-eqz v1, :cond_3

    .line 81
    .line 82
    invoke-virtual {v1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 83
    .line 84
    .line 85
    move-result-object v9

    .line 86
    goto :goto_0

    .line 87
    :cond_3
    move-object v9, v4

    .line 88
    :goto_0
    invoke-virtual {v7}, Lcom/google/android/material/textfield/TextInputLayout;->X()Ljava/lang/CharSequence;

    .line 89
    .line 90
    .line 91
    move-result-object v10

    .line 92
    iget-object v11, v7, Lcom/google/android/material/textfield/TextInputLayout;->р:Lׅ/df0;

    .line 93
    .line 94
    iget-boolean v12, v11, Lׅ/df0;->К:Z

    .line 95
    .line 96
    if-eqz v12, :cond_4

    .line 97
    .line 98
    iget-object v11, v11, Lׅ/df0;->у:Ljava/lang/CharSequence;

    .line 99
    .line 100
    goto :goto_1

    .line 101
    :cond_4
    move-object v11, v4

    .line 102
    :goto_1
    iget-boolean v12, v7, Lcom/google/android/material/textfield/TextInputLayout;->c:Z

    .line 103
    .line 104
    if-eqz v12, :cond_5

    .line 105
    .line 106
    iget-object v12, v7, Lcom/google/android/material/textfield/TextInputLayout;->С:Ljava/lang/CharSequence;

    .line 107
    .line 108
    goto :goto_2

    .line 109
    :cond_5
    move-object v12, v4

    .line 110
    :goto_2
    iget v13, v7, Lcom/google/android/material/textfield/TextInputLayout;->О:I

    .line 111
    .line 112
    iget-boolean v14, v7, Lcom/google/android/material/textfield/TextInputLayout;->p:Z

    .line 113
    .line 114
    if-eqz v14, :cond_6

    .line 115
    .line 116
    iget-boolean v14, v7, Lcom/google/android/material/textfield/TextInputLayout;->O:Z

    .line 117
    .line 118
    if-eqz v14, :cond_6

    .line 119
    .line 120
    iget-object v14, v7, Lcom/google/android/material/textfield/TextInputLayout;->о:Lׅ/e8;

    .line 121
    .line 122
    if-eqz v14, :cond_6

    .line 123
    .line 124
    invoke-virtual {v14}, Landroid/view/View;->getContentDescription()Ljava/lang/CharSequence;

    .line 125
    .line 126
    .line 127
    move-result-object v4

    .line 128
    :cond_6
    invoke-static {v9}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 129
    .line 130
    .line 131
    move-result v14

    .line 132
    invoke-static {v10}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 133
    .line 134
    .line 135
    move-result v15

    .line 136
    iget-boolean v7, v7, Lcom/google/android/material/textfield/TextInputLayout;->w0:Z

    .line 137
    .line 138
    invoke-static {v11}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 139
    .line 140
    .line 141
    move-result v16

    .line 142
    if-eqz v16, :cond_7

    .line 143
    .line 144
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 145
    .line 146
    .line 147
    move-result v17

    .line 148
    if-nez v17, :cond_8

    .line 149
    .line 150
    :cond_7
    const/4 v6, 0x1

    .line 151
    :cond_8
    if-nez v15, :cond_9

    .line 152
    .line 153
    invoke-interface {v10}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v8

    .line 157
    goto :goto_3

    .line 158
    :cond_9
    const-string v8, ""

    .line 159
    .line 160
    :goto_3
    const-string v10, ", "

    .line 161
    .line 162
    if-nez v14, :cond_a

    .line 163
    .line 164
    invoke-virtual {v3, v9}, Landroid/view/accessibility/AccessibilityNodeInfo;->setText(Ljava/lang/CharSequence;)V

    .line 165
    .line 166
    .line 167
    goto :goto_4

    .line 168
    :cond_a
    invoke-static {v8}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 169
    .line 170
    .line 171
    move-result v15

    .line 172
    if-nez v15, :cond_b

    .line 173
    .line 174
    invoke-virtual {v3, v8}, Landroid/view/accessibility/AccessibilityNodeInfo;->setText(Ljava/lang/CharSequence;)V

    .line 175
    .line 176
    .line 177
    if-nez v7, :cond_c

    .line 178
    .line 179
    if-eqz v12, :cond_c

    .line 180
    .line 181
    new-instance v7, Ljava/lang/StringBuilder;

    .line 182
    .line 183
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 184
    .line 185
    .line 186
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 187
    .line 188
    .line 189
    invoke-virtual {v7, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 190
    .line 191
    .line 192
    invoke-virtual {v7, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 193
    .line 194
    .line 195
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object v7

    .line 199
    invoke-virtual {v3, v7}, Landroid/view/accessibility/AccessibilityNodeInfo;->setText(Ljava/lang/CharSequence;)V

    .line 200
    .line 201
    .line 202
    goto :goto_4

    .line 203
    :cond_b
    if-eqz v12, :cond_c

    .line 204
    .line 205
    invoke-virtual {v3, v12}, Landroid/view/accessibility/AccessibilityNodeInfo;->setText(Ljava/lang/CharSequence;)V

    .line 206
    .line 207
    .line 208
    :cond_c
    :goto_4
    invoke-static {v8}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 209
    .line 210
    .line 211
    move-result v7

    .line 212
    if-nez v7, :cond_f

    .line 213
    .line 214
    sget v7, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 215
    .line 216
    const/16 v12, 0x1a

    .line 217
    .line 218
    if-lt v7, v12, :cond_d

    .line 219
    .line 220
    invoke-virtual {v2, v8}, Lׅ/q1;->x(Ljava/lang/String;)V

    .line 221
    .line 222
    .line 223
    goto :goto_5

    .line 224
    :cond_d
    if-nez v14, :cond_e

    .line 225
    .line 226
    new-instance v7, Ljava/lang/StringBuilder;

    .line 227
    .line 228
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 229
    .line 230
    .line 231
    invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 232
    .line 233
    .line 234
    invoke-virtual {v7, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 235
    .line 236
    .line 237
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 238
    .line 239
    .line 240
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 241
    .line 242
    .line 243
    move-result-object v8

    .line 244
    :cond_e
    invoke-virtual {v3, v8}, Landroid/view/accessibility/AccessibilityNodeInfo;->setText(Ljava/lang/CharSequence;)V

    .line 245
    .line 246
    .line 247
    :goto_5
    invoke-virtual {v2, v14}, Lׅ/q1;->К(Z)V

    .line 248
    .line 249
    .line 250
    :cond_f
    if-eqz v9, :cond_10

    .line 251
    .line 252
    invoke-interface {v9}, Ljava/lang/CharSequence;->length()I

    .line 253
    .line 254
    .line 255
    move-result v2

    .line 256
    if-ne v2, v13, :cond_10

    .line 257
    .line 258
    move v5, v13

    .line 259
    :cond_10
    invoke-virtual {v3, v5}, Landroid/view/accessibility/AccessibilityNodeInfo;->setMaxTextLength(I)V

    .line 260
    .line 261
    .line 262
    if-eqz v6, :cond_12

    .line 263
    .line 264
    if-nez v16, :cond_11

    .line 265
    .line 266
    goto :goto_6

    .line 267
    :cond_11
    move-object v11, v4

    .line 268
    :goto_6
    invoke-virtual {v3, v11}, Landroid/view/accessibility/AccessibilityNodeInfo;->setError(Ljava/lang/CharSequence;)V

    .line 269
    .line 270
    .line 271
    :cond_12
    if-eqz v1, :cond_13

    .line 272
    .line 273
    const v2, 0x7f0d07e9

    .line 274
    .line 275
    .line 276
    invoke-virtual {v1, v2}, Landroid/view/View;->setLabelFor(I)V

    .line 277
    .line 278
    .line 279
    :cond_13
    return-void

    .line 280
    :pswitch_1
    iget-object v2, v2, Lׅ/q1;->В:Landroid/view/accessibility/AccessibilityNodeInfo;

    .line 281
    .line 282
    invoke-virtual {v9, v1, v2}, Landroid/view/View$AccessibilityDelegate;->onInitializeAccessibilityNodeInfo(Landroid/view/View;Landroid/view/accessibility/AccessibilityNodeInfo;)V

    .line 283
    .line 284
    .line 285
    check-cast v7, Lcom/google/android/material/internal/CheckableImageButton;

    .line 286
    .line 287
    iget-boolean v1, v7, Lcom/google/android/material/internal/CheckableImageButton;->K:Z

    .line 288
    .line 289
    invoke-virtual {v2, v1}, Landroid/view/accessibility/AccessibilityNodeInfo;->setCheckable(Z)V

    .line 290
    .line 291
    .line 292
    iget-boolean v1, v7, Lcom/google/android/material/internal/CheckableImageButton;->y:Z

    .line 293
    .line 294
    invoke-virtual {v2, v1}, Landroid/view/accessibility/AccessibilityNodeInfo;->setChecked(Z)V

    .line 295
    .line 296
    .line 297
    return-void

    .line 298
    :pswitch_2
    iget-object v3, v2, Lׅ/q1;->В:Landroid/view/accessibility/AccessibilityNodeInfo;

    .line 299
    .line 300
    invoke-virtual {v9, v1, v3}, Landroid/view/View$AccessibilityDelegate;->onInitializeAccessibilityNodeInfo(Landroid/view/View;Landroid/view/accessibility/AccessibilityNodeInfo;)V

    .line 301
    .line 302
    .line 303
    check-cast v7, Lׅ/ph;

    .line 304
    .line 305
    iget-boolean v1, v7, Lׅ/ph;->р:Z

    .line 306
    .line 307
    if-eqz v1, :cond_14

    .line 308
    .line 309
    invoke-virtual {v2, v4}, Lׅ/q1;->В(I)V

    .line 310
    .line 311
    .line 312
    invoke-virtual {v3, v8}, Landroid/view/accessibility/AccessibilityNodeInfo;->setDismissable(Z)V

    .line 313
    .line 314
    .line 315
    goto :goto_7

    .line 316
    :cond_14
    invoke-virtual {v3, v6}, Landroid/view/accessibility/AccessibilityNodeInfo;->setDismissable(Z)V

    .line 317
    .line 318
    .line 319
    :goto_7
    return-void

    .line 320
    :pswitch_3
    iget-object v3, v2, Lׅ/q1;->В:Landroid/view/accessibility/AccessibilityNodeInfo;

    .line 321
    .line 322
    invoke-virtual {v9, v1, v3}, Landroid/view/View$AccessibilityDelegate;->onInitializeAccessibilityNodeInfo(Landroid/view/View;Landroid/view/accessibility/AccessibilityNodeInfo;)V

    .line 323
    .line 324
    .line 325
    invoke-virtual {v2, v4}, Lׅ/q1;->В(I)V

    .line 326
    .line 327
    .line 328
    invoke-virtual {v3, v8}, Landroid/view/accessibility/AccessibilityNodeInfo;->setDismissable(Z)V

    .line 329
    .line 330
    .line 331
    return-void

    .line 332
    nop

    .line 333
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public X(Landroid/view/View;ILandroid/os/Bundle;)Z
    .locals 2

    .line 1
    iget v0, p0, Lׅ/hf;->A:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    :pswitch_0
    invoke-super {p0, p1, p2, p3}, Lׅ/m1;->X(Landroid/view/View;ILandroid/os/Bundle;)Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    return p1

    .line 11
    :pswitch_1
    iget-object v0, p0, Lׅ/hf;->х:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v0, Landroidx/viewpager/widget/ViewPager;

    .line 14
    .line 15
    invoke-super {p0, p1, p2, p3}, Lׅ/m1;->X(Landroid/view/View;ILandroid/os/Bundle;)Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    const/4 p3, 0x1

    .line 20
    if-eqz p1, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/16 p1, 0x1000

    .line 24
    .line 25
    const/4 v1, 0x0

    .line 26
    if-eq p2, p1, :cond_3

    .line 27
    .line 28
    const/16 p1, 0x2000

    .line 29
    .line 30
    if-eq p2, p1, :cond_2

    .line 31
    .line 32
    :cond_1
    const/4 p3, 0x0

    .line 33
    goto :goto_0

    .line 34
    :cond_2
    const/4 p1, -0x1

    .line 35
    invoke-virtual {v0, p1}, Landroidx/viewpager/widget/ViewPager;->canScrollHorizontally(I)Z

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    if-eqz p1, :cond_1

    .line 40
    .line 41
    iget p1, v0, Landroidx/viewpager/widget/ViewPager;->H:I

    .line 42
    .line 43
    sub-int/2addr p1, p3

    .line 44
    invoke-virtual {v0, p1}, Landroidx/viewpager/widget/ViewPager;->a(I)V

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_3
    invoke-virtual {v0, p3}, Landroidx/viewpager/widget/ViewPager;->canScrollHorizontally(I)Z

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    if-eqz p1, :cond_1

    .line 53
    .line 54
    iget p1, v0, Landroidx/viewpager/widget/ViewPager;->H:I

    .line 55
    .line 56
    add-int/2addr p1, p3

    .line 57
    invoke-virtual {v0, p1}, Landroidx/viewpager/widget/ViewPager;->a(I)V

    .line 58
    .line 59
    .line 60
    :goto_0
    return p3

    .line 61
    :pswitch_2
    const/high16 v0, 0x100000

    .line 62
    .line 63
    if-ne p2, v0, :cond_4

    .line 64
    .line 65
    iget-object v0, p0, Lׅ/hf;->х:Ljava/lang/Object;

    .line 66
    .line 67
    check-cast v0, Lׅ/ph;

    .line 68
    .line 69
    iget-boolean v1, v0, Lׅ/ph;->р:Z

    .line 70
    .line 71
    if-eqz v1, :cond_4

    .line 72
    .line 73
    invoke-virtual {v0}, Lׅ/ph;->cancel()V

    .line 74
    .line 75
    .line 76
    const/4 p1, 0x1

    .line 77
    goto :goto_1

    .line 78
    :cond_4
    invoke-super {p0, p1, p2, p3}, Lׅ/m1;->X(Landroid/view/View;ILandroid/os/Bundle;)Z

    .line 79
    .line 80
    .line 81
    move-result p1

    .line 82
    :goto_1
    return p1

    .line 83
    :pswitch_3
    const/high16 v0, 0x100000

    .line 84
    .line 85
    if-ne p2, v0, :cond_5

    .line 86
    .line 87
    iget-object p1, p0, Lׅ/hf;->х:Ljava/lang/Object;

    .line 88
    .line 89
    check-cast p1, Lׅ/nf;

    .line 90
    .line 91
    check-cast p1, Lׅ/vv1;

    .line 92
    .line 93
    const/4 p2, 0x3

    .line 94
    invoke-virtual {p1, p2}, Lׅ/nf;->В(I)V

    .line 95
    .line 96
    .line 97
    const/4 p1, 0x1

    .line 98
    goto :goto_2

    .line 99
    :cond_5
    invoke-super {p0, p1, p2, p3}, Lׅ/m1;->X(Landroid/view/View;ILandroid/os/Bundle;)Z

    .line 100
    .line 101
    .line 102
    move-result p1

    .line 103
    :goto_2
    return p1

    .line 104
    nop

    .line 105
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_0
        :pswitch_0
        :pswitch_1
    .end packed-switch
.end method

.method public А(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)V
    .locals 2

    .line 1
    iget v0, p0, Lׅ/hf;->A:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    :pswitch_0
    invoke-super {p0, p1, p2}, Lׅ/m1;->А(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)V

    .line 7
    .line 8
    .line 9
    return-void

    .line 10
    :pswitch_1
    iget-object v0, p0, Lׅ/hf;->х:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v0, Landroidx/viewpager/widget/ViewPager;

    .line 13
    .line 14
    invoke-super {p0, p1, p2}, Lׅ/m1;->А(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)V

    .line 15
    .line 16
    .line 17
    const-class p1, Landroidx/viewpager/widget/ViewPager;

    .line 18
    .line 19
    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p2, p1}, Landroid/view/accessibility/AccessibilityRecord;->setClassName(Ljava/lang/CharSequence;)V

    .line 24
    .line 25
    .line 26
    iget-object p1, v0, Landroidx/viewpager/widget/ViewPager;->K:Lׅ/w60;

    .line 27
    .line 28
    if-eqz p1, :cond_0

    .line 29
    .line 30
    invoke-virtual {p1}, Lׅ/w60;->А()I

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    const/4 v1, 0x1

    .line 35
    if-le p1, v1, :cond_0

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    const/4 v1, 0x0

    .line 39
    :goto_0
    invoke-virtual {p2, v1}, Landroid/view/accessibility/AccessibilityRecord;->setScrollable(Z)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p2}, Landroid/view/accessibility/AccessibilityEvent;->getEventType()I

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    const/16 v1, 0x1000

    .line 47
    .line 48
    if-ne p1, v1, :cond_1

    .line 49
    .line 50
    iget-object p1, v0, Landroidx/viewpager/widget/ViewPager;->K:Lׅ/w60;

    .line 51
    .line 52
    if-eqz p1, :cond_1

    .line 53
    .line 54
    invoke-virtual {p1}, Lׅ/w60;->А()I

    .line 55
    .line 56
    .line 57
    move-result p1

    .line 58
    invoke-virtual {p2, p1}, Landroid/view/accessibility/AccessibilityRecord;->setItemCount(I)V

    .line 59
    .line 60
    .line 61
    iget p1, v0, Landroidx/viewpager/widget/ViewPager;->H:I

    .line 62
    .line 63
    invoke-virtual {p2, p1}, Landroid/view/accessibility/AccessibilityRecord;->setFromIndex(I)V

    .line 64
    .line 65
    .line 66
    iget p1, v0, Landroidx/viewpager/widget/ViewPager;->H:I

    .line 67
    .line 68
    invoke-virtual {p2, p1}, Landroid/view/accessibility/AccessibilityRecord;->setToIndex(I)V

    .line 69
    .line 70
    .line 71
    :cond_1
    return-void

    .line 72
    :pswitch_2
    invoke-super {p0, p1, p2}, Lׅ/m1;->А(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)V

    .line 73
    .line 74
    .line 75
    iget-object p1, p0, Lׅ/hf;->х:Ljava/lang/Object;

    .line 76
    .line 77
    check-cast p1, Lcom/google/android/material/internal/CheckableImageButton;

    .line 78
    .line 79
    iget-boolean p1, p1, Lcom/google/android/material/internal/CheckableImageButton;->y:Z

    .line 80
    .line 81
    invoke-virtual {p2, p1}, Landroid/view/accessibility/AccessibilityRecord;->setChecked(Z)V

    .line 82
    .line 83
    .line 84
    return-void

    .line 85
    :pswitch_data_0
    .packed-switch 0x2
        :pswitch_2
        :pswitch_0
        :pswitch_1
    .end packed-switch
.end method
