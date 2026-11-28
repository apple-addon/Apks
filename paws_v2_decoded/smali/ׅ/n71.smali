.class public final Lׅ/n71;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/view/View$OnClickListener;
.implements Landroid/view/View$OnTouchListener;
.implements Lׅ/gv;


# instance fields
.field public final A:Z

.field public final B:Landroid/preference/Preference;

.field public final C:I

.field public final H:Ljava/lang/String;

.field public final K:Ljava/lang/String;

.field public O:Landroid/text/SpannableStringBuilder;

.field public P:Ljava/lang/CharSequence;

.field public final X:Z

.field public a:F

.field public b:F

.field public final c:Z

.field public d:Z

.field public final o:Ljava/lang/String;

.field public final p:I

.field public final x:Z

.field public y:Ljava/lang/String;

.field public О:Lׅ/hc1;

.field public final Р:Ljava/lang/String;

.field public final С:Ljava/lang/String;

.field public final о:Landroid/graphics/drawable/Drawable;

.field public р:Ljava/lang/CharSequence;

.field public final с:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;Landroid/preference/Preference;Ljava/lang/CharSequence;Z)V
    .locals 0

    .line 24
    invoke-direct {p0, p1, p2, p3, p5}, Lׅ/n71;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;Landroid/preference/Preference;Z)V

    .line 25
    iget-object p1, p0, Lׅ/n71;->o:Ljava/lang/String;

    if-eqz p1, :cond_2

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p1

    if-nez p1, :cond_0

    goto :goto_0

    .line 26
    :cond_0
    const-string p1, ""

    if-eqz p4, :cond_1

    .line 27
    invoke-virtual {p4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    iget-object p3, p0, Lׅ/n71;->o:Ljava/lang/String;

    invoke-static {p2, p3, p1}, Lkotlin/text/StringsKt;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p4

    .line 28
    :cond_1
    iget-object p2, p0, Lׅ/n71;->P:Ljava/lang/CharSequence;

    if-eqz p2, :cond_2

    .line 29
    invoke-static {p2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p2

    iget-object p3, p0, Lׅ/n71;->o:Ljava/lang/String;

    invoke-static {p2, p3, p1}, Lkotlin/text/StringsKt;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lׅ/n71;->P:Ljava/lang/CharSequence;

    .line 30
    :cond_2
    :goto_0
    invoke-virtual {p0, p4}, Lׅ/n71;->Х(Ljava/lang/CharSequence;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;Landroid/preference/Preference;Z)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p3, p0, Lׅ/n71;->B:Landroid/preference/Preference;

    .line 3
    iput-boolean p4, p0, Lׅ/n71;->A:Z

    .line 4
    sget-object p4, Lׅ/m91;->b0:[I

    const/4 v0, 0x0

    invoke-virtual {p1, p2, p4, v0, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object p2

    const/4 p4, 0x1

    .line 5
    invoke-virtual {p2, p4}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lׅ/n71;->P:Ljava/lang/CharSequence;

    const/4 v1, 0x3

    .line 6
    invoke-virtual {p2, v1}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lׅ/n71;->y:Ljava/lang/String;

    const/4 v1, 0x4

    .line 7
    invoke-virtual {p2, v1}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lׅ/n71;->K:Ljava/lang/String;

    const/16 v1, 0xa

    .line 8
    invoke-virtual {p2, v1}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lׅ/n71;->H:Ljava/lang/String;

    const/16 v1, 0xb

    .line 9
    invoke-virtual {p2, v1}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lׅ/n71;->Р:Ljava/lang/String;

    const/high16 v1, -0x10000

    .line 10
    invoke-virtual {p2, v0, v1}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result v1

    iput v1, p0, Lׅ/n71;->p:I

    const/4 v1, 0x5

    .line 11
    invoke-virtual {p2, v1}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v1

    iput-object v1, p0, Lׅ/n71;->о:Landroid/graphics/drawable/Drawable;

    const/4 v1, 0x6

    .line 12
    invoke-virtual {p2, v1}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lׅ/n71;->o:Ljava/lang/String;

    const/4 v1, 0x2

    .line 13
    invoke-virtual {p2, v1, v0}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v1

    iput-boolean v1, p0, Lׅ/n71;->X:Z

    const/16 v1, 0x9

    .line 14
    invoke-virtual {p2, v1, v0}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v1

    iput-boolean v1, p0, Lׅ/n71;->x:Z

    const/4 v1, 0x7

    .line 15
    invoke-virtual {p2, v1, v0}, Landroid/content/res/TypedArray;->getInteger(II)I

    move-result v1

    .line 16
    iput v1, p0, Lׅ/n71;->C:I

    if-lez v1, :cond_1

    if-ne v1, p4, :cond_0

    const p4, 0x7f08027b

    goto :goto_0

    :cond_0
    const/4 p4, 0x0

    .line 17
    :goto_0
    invoke-virtual {p1, p4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p1

    goto :goto_1

    :cond_1
    const/4 p1, 0x0

    .line 18
    :goto_1
    iput-object p1, p0, Lׅ/n71;->С:Ljava/lang/String;

    const/16 p1, 0x8

    .line 19
    invoke-virtual {p2, p1, v0}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p1

    iput-boolean p1, p0, Lׅ/n71;->с:Z

    if-eqz p1, :cond_2

    .line 20
    sget p4, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v0, 0x1a

    if-lt p4, v0, :cond_2

    .line 21
    invoke-virtual {p3, p1}, Landroid/preference/Preference;->setIconSpaceReserved(Z)V

    .line 22
    :cond_2
    invoke-virtual {p2}, Landroid/content/res/TypedArray;->recycle()V

    .line 23
    invoke-static {v1, p3}, Lׅ/s21;->K(ILandroid/preference/Preference;)Z

    move-result p1

    iput-boolean p1, p0, Lׅ/n71;->c:Z

    return-void
.end method

.method public static A(Lׅ/n71;Landroid/view/View;Landroid/widget/TextView;Landroid/widget/TextView;ZZI)Lׅ/m71;
    .locals 8

    .line 1
    and-int/lit8 v0, p6, 0x2

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    move-object p2, v1

    .line 7
    :cond_0
    and-int/lit8 v0, p6, 0x4

    .line 8
    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    move-object p3, v1

    .line 12
    :cond_1
    and-int/lit8 v0, p6, 0x8

    .line 13
    .line 14
    const/4 v2, 0x1

    .line 15
    if-eqz v0, :cond_2

    .line 16
    .line 17
    const/4 p4, 0x1

    .line 18
    :cond_2
    and-int/lit8 v0, p6, 0x10

    .line 19
    .line 20
    const/high16 v3, 0x60000

    .line 21
    .line 22
    if-eqz v0, :cond_3

    .line 23
    .line 24
    const/high16 v0, 0x20000

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_3
    const/high16 v0, 0x60000

    .line 28
    .line 29
    :goto_0
    and-int/lit8 p6, p6, 0x20

    .line 30
    .line 31
    const/4 v4, 0x0

    .line 32
    if-eqz p6, :cond_4

    .line 33
    .line 34
    const/4 p5, 0x0

    .line 35
    :cond_4
    iget-boolean p6, p0, Lׅ/n71;->x:Z

    .line 36
    .line 37
    iget-boolean v5, p0, Lׅ/n71;->с:Z

    .line 38
    .line 39
    if-nez p2, :cond_5

    .line 40
    .line 41
    const p2, 0x1020010

    .line 42
    .line 43
    .line 44
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    check-cast p2, Landroid/widget/TextView;

    .line 49
    .line 50
    :cond_5
    if-eqz p5, :cond_a

    .line 51
    .line 52
    if-eqz p2, :cond_a

    .line 53
    .line 54
    invoke-virtual {p2}, Landroid/view/View;->getVisibility()I

    .line 55
    .line 56
    .line 57
    move-result p5

    .line 58
    if-eqz p5, :cond_6

    .line 59
    .line 60
    :goto_1
    const/4 p5, 0x0

    .line 61
    goto :goto_4

    .line 62
    :cond_6
    invoke-virtual {p2}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 63
    .line 64
    .line 65
    move-result-object p5

    .line 66
    instance-of v6, p5, Landroid/text/Spanned;

    .line 67
    .line 68
    if-eqz v6, :cond_7

    .line 69
    .line 70
    check-cast p5, Landroid/text/Spanned;

    .line 71
    .line 72
    goto :goto_2

    .line 73
    :cond_7
    move-object p5, v1

    .line 74
    :goto_2
    if-nez p5, :cond_8

    .line 75
    .line 76
    goto :goto_1

    .line 77
    :cond_8
    invoke-interface {p5}, Ljava/lang/CharSequence;->length()I

    .line 78
    .line 79
    .line 80
    move-result v6

    .line 81
    const-class v7, Landroid/text/style/ClickableSpan;

    .line 82
    .line 83
    invoke-interface {p5, v4, v6, v7}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object p5

    .line 87
    array-length p5, p5

    .line 88
    if-nez p5, :cond_9

    .line 89
    .line 90
    const/4 p5, 0x1

    .line 91
    goto :goto_3

    .line 92
    :cond_9
    const/4 p5, 0x0

    .line 93
    :goto_3
    xor-int/2addr p5, v2

    .line 94
    :goto_4
    if-eqz p5, :cond_a

    .line 95
    .line 96
    const/4 p5, 0x1

    .line 97
    goto :goto_5

    .line 98
    :cond_a
    const/4 p5, 0x0

    .line 99
    :goto_5
    iget-object v6, p0, Lׅ/n71;->y:Ljava/lang/String;

    .line 100
    .line 101
    const-string v7, "null cannot be cast to non-null type android.view.ViewGroup"

    .line 102
    .line 103
    if-eqz v6, :cond_b

    .line 104
    .line 105
    iget-object v6, p0, Lׅ/n71;->K:Ljava/lang/String;

    .line 106
    .line 107
    if-nez v6, :cond_f

    .line 108
    .line 109
    :cond_b
    iget-object v6, p0, Lׅ/n71;->H:Ljava/lang/String;

    .line 110
    .line 111
    if-eqz v6, :cond_c

    .line 112
    .line 113
    iget-object v6, p0, Lׅ/n71;->Р:Ljava/lang/String;

    .line 114
    .line 115
    if-nez v6, :cond_f

    .line 116
    .line 117
    :cond_c
    iget-boolean v6, p0, Lׅ/n71;->X:Z

    .line 118
    .line 119
    if-nez v6, :cond_f

    .line 120
    .line 121
    if-eqz p5, :cond_d

    .line 122
    .line 123
    goto :goto_6

    .line 124
    :cond_d
    if-eqz p2, :cond_e

    .line 125
    .line 126
    invoke-virtual {p2, v1}, Landroid/widget/TextView;->setMovementMethod(Landroid/text/method/MovementMethod;)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {p2, v1}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {p2, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 133
    .line 134
    .line 135
    invoke-virtual {p2, v4}, Landroid/view/View;->setClickable(Z)V

    .line 136
    .line 137
    .line 138
    :cond_e
    invoke-static {p1, v7}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    move-object p2, p1

    .line 142
    check-cast p2, Landroid/view/ViewGroup;

    .line 143
    .line 144
    invoke-virtual {p2, v0}, Landroid/view/ViewGroup;->setDescendantFocusability(I)V

    .line 145
    .line 146
    .line 147
    goto :goto_7

    .line 148
    :cond_f
    :goto_6
    if-eqz p2, :cond_10

    .line 149
    .line 150
    invoke-static {}, Landroid/text/method/LinkMovementMethod;->getInstance()Landroid/text/method/MovementMethod;

    .line 151
    .line 152
    .line 153
    move-result-object p5

    .line 154
    invoke-virtual {p2, p5}, Landroid/widget/TextView;->setMovementMethod(Landroid/text/method/MovementMethod;)V

    .line 155
    .line 156
    .line 157
    invoke-virtual {p2, p0}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 158
    .line 159
    .line 160
    invoke-virtual {p2, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 161
    .line 162
    .line 163
    :cond_10
    invoke-static {p1, v7}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 164
    .line 165
    .line 166
    move-object p2, p1

    .line 167
    check-cast p2, Landroid/view/ViewGroup;

    .line 168
    .line 169
    invoke-virtual {p2, v3}, Landroid/view/ViewGroup;->setDescendantFocusability(I)V

    .line 170
    .line 171
    .line 172
    :goto_7
    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 173
    .line 174
    const/16 p5, 0x1a

    .line 175
    .line 176
    if-gt p2, p5, :cond_14

    .line 177
    .line 178
    if-eqz v5, :cond_14

    .line 179
    .line 180
    iget-object p2, p0, Lׅ/n71;->B:Landroid/preference/Preference;

    .line 181
    .line 182
    invoke-virtual {p2}, Landroid/preference/Preference;->getIcon()Landroid/graphics/drawable/Drawable;

    .line 183
    .line 184
    .line 185
    move-result-object p2

    .line 186
    if-nez p2, :cond_14

    .line 187
    .line 188
    const p2, 0x1020006

    .line 189
    .line 190
    .line 191
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 192
    .line 193
    .line 194
    move-result-object p2

    .line 195
    check-cast p2, Landroid/widget/ImageView;

    .line 196
    .line 197
    if-eqz p2, :cond_14

    .line 198
    .line 199
    const/16 p5, 0x8

    .line 200
    .line 201
    const/4 v0, 0x4

    .line 202
    if-eqz v5, :cond_11

    .line 203
    .line 204
    const/4 v3, 0x4

    .line 205
    goto :goto_8

    .line 206
    :cond_11
    const/16 v3, 0x8

    .line 207
    .line 208
    :goto_8
    invoke-virtual {p2, v3}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 209
    .line 210
    .line 211
    invoke-virtual {p2}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 212
    .line 213
    .line 214
    move-result-object p2

    .line 215
    instance-of v3, p2, Landroid/view/View;

    .line 216
    .line 217
    if-eqz v3, :cond_12

    .line 218
    .line 219
    move-object v1, p2

    .line 220
    check-cast v1, Landroid/view/View;

    .line 221
    .line 222
    :cond_12
    if-eqz v1, :cond_14

    .line 223
    .line 224
    if-eqz v5, :cond_13

    .line 225
    .line 226
    const/4 p5, 0x4

    .line 227
    :cond_13
    invoke-virtual {v1, p5}, Landroid/view/View;->setVisibility(I)V

    .line 228
    .line 229
    .line 230
    :cond_14
    if-nez p3, :cond_15

    .line 231
    .line 232
    const p2, 0x1020016

    .line 233
    .line 234
    .line 235
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 236
    .line 237
    .line 238
    move-result-object p2

    .line 239
    move-object p3, p2

    .line 240
    check-cast p3, Landroid/widget/TextView;

    .line 241
    .line 242
    :cond_15
    if-eqz p3, :cond_17

    .line 243
    .line 244
    iget p2, p0, Lׅ/n71;->C:I

    .line 245
    .line 246
    if-lez p2, :cond_16

    .line 247
    .line 248
    const/4 v4, 0x1

    .line 249
    :cond_16
    iget-boolean p2, p0, Lׅ/n71;->c:Z

    .line 250
    .line 251
    invoke-static {p3, v4, p2, p0, p0}, Lׅ/s21;->A(Landroid/widget/TextView;ZZLׅ/n71;Landroid/view/View$OnClickListener;)V

    .line 252
    .line 253
    .line 254
    :cond_17
    const p0, 0x7f0d06e4

    .line 255
    .line 256
    .line 257
    invoke-virtual {p1, p0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 258
    .line 259
    .line 260
    move-result-object p0

    .line 261
    check-cast p0, Lׅ/m71;

    .line 262
    .line 263
    if-nez p0, :cond_18

    .line 264
    .line 265
    sget-object p0, Lׅ/m71;->х:Lׅ/m71;

    .line 266
    .line 267
    :cond_18
    instance-of p2, p1, Landroid/widget/LinearLayout;

    .line 268
    .line 269
    if-eqz p2, :cond_1b

    .line 270
    .line 271
    check-cast p1, Landroid/widget/LinearLayout;

    .line 272
    .line 273
    invoke-virtual {p1, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 274
    .line 275
    .line 276
    move-result-object p1

    .line 277
    instance-of p2, p1, Landroid/widget/RelativeLayout;

    .line 278
    .line 279
    if-eqz p2, :cond_1b

    .line 280
    .line 281
    iget p2, p0, Lׅ/m71;->А:I

    .line 282
    .line 283
    iget p3, p0, Lׅ/m71;->A:I

    .line 284
    .line 285
    if-eqz p4, :cond_19

    .line 286
    .line 287
    if-eqz p6, :cond_19

    .line 288
    .line 289
    div-int/lit8 p2, p2, 0x2

    .line 290
    .line 291
    :cond_19
    if-eqz p4, :cond_1a

    .line 292
    .line 293
    if-eqz p6, :cond_1a

    .line 294
    .line 295
    div-int/lit8 p3, p3, 0x2

    .line 296
    .line 297
    :cond_1a
    check-cast p1, Landroid/widget/RelativeLayout;

    .line 298
    .line 299
    invoke-virtual {p1}, Landroid/view/View;->getPaddingLeft()I

    .line 300
    .line 301
    .line 302
    move-result p4

    .line 303
    invoke-virtual {p1}, Landroid/view/View;->getPaddingRight()I

    .line 304
    .line 305
    .line 306
    move-result p5

    .line 307
    invoke-virtual {p1, p4, p2, p5, p3}, Landroid/view/View;->setPadding(IIII)V

    .line 308
    .line 309
    .line 310
    :cond_1b
    return-object p0
.end method

.method public static х(Landroid/view/View;)V
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1a

    .line 4
    .line 5
    if-ge v0, v1, :cond_0

    .line 6
    .line 7
    const v0, 0x1020016

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Landroid/widget/TextView;

    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setSingleLine(Z)V

    .line 20
    .line 21
    .line 22
    :cond_0
    new-instance v0, Lׅ/m71;

    .line 23
    .line 24
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 25
    .line 26
    .line 27
    const v1, 0x7f0d06e4

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0, v1, v0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0}, Landroid/view/View;->getPaddingStart()I

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    iput v1, v0, Lׅ/m71;->В:I

    .line 38
    .line 39
    instance-of v1, p0, Landroid/widget/LinearLayout;

    .line 40
    .line 41
    if-eqz v1, :cond_1

    .line 42
    .line 43
    check-cast p0, Landroid/widget/LinearLayout;

    .line 44
    .line 45
    const/4 v1, 0x1

    .line 46
    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    instance-of v1, p0, Landroid/widget/RelativeLayout;

    .line 51
    .line 52
    if-eqz v1, :cond_1

    .line 53
    .line 54
    check-cast p0, Landroid/widget/RelativeLayout;

    .line 55
    .line 56
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    iput v1, v0, Lׅ/m71;->А:I

    .line 61
    .line 62
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 63
    .line 64
    .line 65
    move-result p0

    .line 66
    iput p0, v0, Lׅ/m71;->A:I

    .line 67
    .line 68
    :cond_1
    return-void
.end method


# virtual methods
.method public final B(Landroid/view/View;)V
    .locals 7

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, Lׅ/k71;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    check-cast v0, Lׅ/k71;

    .line 10
    .line 11
    iget-object v0, v0, Lׅ/k71;->B:Landroid/graphics/drawable/Drawable;

    .line 12
    .line 13
    :cond_0
    move-object v5, v0

    .line 14
    :try_start_0
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    instance-of v1, v0, Landroid/widget/ListView;

    .line 19
    .line 20
    const/4 v2, 0x0

    .line 21
    if-eqz v1, :cond_1

    .line 22
    .line 23
    check-cast v0, Landroid/widget/ListView;

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :catchall_0
    move-exception v0

    .line 27
    move-object p1, v0

    .line 28
    goto/16 :goto_2

    .line 29
    .line 30
    :cond_1
    move-object v0, v2

    .line 31
    :goto_0
    if-eqz v0, :cond_4

    .line 32
    .line 33
    invoke-virtual {v0}, Landroid/widget/AbsListView;->getSelector()Landroid/graphics/drawable/Drawable;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    if-eqz v0, :cond_4

    .line 38
    .line 39
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getConstantState()Landroid/graphics/drawable/Drawable$ConstantState;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    if-eqz v0, :cond_2

    .line 44
    .line 45
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable$ConstantState;->newDrawable()Landroid/graphics/drawable/Drawable;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    goto :goto_1

    .line 50
    :cond_2
    move-object v0, v2

    .line 51
    :goto_1
    if-eqz v0, :cond_4

    .line 52
    .line 53
    invoke-virtual {p1, v2}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 54
    .line 55
    .line 56
    new-instance v3, Lׅ/k71;

    .line 57
    .line 58
    invoke-direct {v3, v0, v5}, Lׅ/k71;-><init>(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p1}, Landroid/view/View;->getPaddingLeft()I

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    invoke-virtual {p1}, Landroid/view/View;->getPaddingTop()I

    .line 66
    .line 67
    .line 68
    move-result v2

    .line 69
    invoke-virtual {p1}, Landroid/view/View;->getPaddingRight()I

    .line 70
    .line 71
    .line 72
    move-result v4

    .line 73
    invoke-virtual {p1}, Landroid/view/View;->getPaddingBottom()I

    .line 74
    .line 75
    .line 76
    move-result v6

    .line 77
    invoke-virtual {p1, v3}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {p1, v1, v2, v4, v6}, Landroid/view/View;->setPadding(IIII)V

    .line 81
    .line 82
    .line 83
    const/4 v1, 0x1

    .line 84
    invoke-virtual {p1, v1}, Landroid/view/View;->setPressed(Z)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getCurrent()Landroid/graphics/drawable/Drawable;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    instance-of v4, v2, Landroid/graphics/drawable/TransitionDrawable;

    .line 92
    .line 93
    if-eqz v4, :cond_3

    .line 94
    .line 95
    check-cast v2, Landroid/graphics/drawable/TransitionDrawable;

    .line 96
    .line 97
    invoke-static {}, Landroid/view/ViewConfiguration;->getPressedStateDuration()I

    .line 98
    .line 99
    .line 100
    move-result v4

    .line 101
    invoke-virtual {v2, v4}, Landroid/graphics/drawable/TransitionDrawable;->startTransition(I)V

    .line 102
    .line 103
    .line 104
    :cond_3
    sget-object v2, Lׅ/kx1;->х:[I

    .line 105
    .line 106
    invoke-virtual {p1, v2}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 107
    .line 108
    .line 109
    iget v4, p0, Lׅ/n71;->a:F

    .line 110
    .line 111
    const/4 v6, 0x0

    .line 112
    aget v6, v2, v6

    .line 113
    .line 114
    int-to-float v6, v6

    .line 115
    sub-float/2addr v4, v6

    .line 116
    iget v6, p0, Lׅ/n71;->b:F

    .line 117
    .line 118
    aget v1, v2, v1

    .line 119
    .line 120
    int-to-float v1, v1

    .line 121
    sub-float/2addr v6, v1

    .line 122
    invoke-virtual {v0, v4, v6}, Landroid/graphics/drawable/Drawable;->setHotspot(FF)V

    .line 123
    .line 124
    .line 125
    new-instance v1, Lׅ/m;

    .line 126
    .line 127
    const/16 v6, 0xd

    .line 128
    .line 129
    move-object v4, p0

    .line 130
    move-object v2, p1

    .line 131
    invoke-direct/range {v1 .. v6}, Lׅ/m;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 132
    .line 133
    .line 134
    const-wide/16 v3, 0x3e8

    .line 135
    .line 136
    invoke-virtual {v2, v1, v3, v4}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 137
    .line 138
    .line 139
    :cond_4
    return-void

    .line 140
    :goto_2
    const-string v0, "PreferenceHelper"

    .line 141
    .line 142
    const-string v1, ""

    .line 143
    .line 144
    invoke-static {v0, v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 145
    .line 146
    .line 147
    return-void
.end method

.method public final X(Ljava/lang/String;)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lׅ/n71;->P:Ljava/lang/CharSequence;

    .line 4
    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    :cond_0
    if-eqz p1, :cond_2

    .line 8
    .line 9
    iget-object v0, p0, Lׅ/n71;->P:Ljava/lang/CharSequence;

    .line 10
    .line 11
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_2

    .line 16
    .line 17
    :cond_1
    iput-object p1, p0, Lׅ/n71;->P:Ljava/lang/CharSequence;

    .line 18
    .line 19
    const/4 p1, 0x0

    .line 20
    iput-object p1, p0, Lׅ/n71;->O:Landroid/text/SpannableStringBuilder;

    .line 21
    .line 22
    iget-object p1, p0, Lׅ/n71;->B:Landroid/preference/Preference;

    .line 23
    .line 24
    check-cast p1, Lׅ/l71;

    .line 25
    .line 26
    invoke-interface {p1}, Lׅ/l71;->notifyChanged2()V

    .line 27
    .line 28
    .line 29
    :cond_2
    return-void
.end method

.method public final getContext()Landroid/content/Context;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/n71;->B:Landroid/preference/Preference;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final onClick(Landroid/view/View;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/n71;->B:Landroid/preference/Preference;

    .line 2
    .line 3
    iget-boolean v1, p0, Lׅ/n71;->d:Z

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    iput-boolean v2, p0, Lׅ/n71;->d:Z

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    :try_start_0
    new-instance v1, Lׅ/sv;

    .line 12
    .line 13
    const/4 v3, 0x2

    .line 14
    invoke-direct {v1, v3}, Lׅ/sv;-><init>(I)V

    .line 15
    .line 16
    .line 17
    invoke-static {p1, v1}, Lcom/maxmpz/utils/AUtils;->О(Landroid/view/View;Ljava/util/function/Predicate;)Landroid/view/View;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    if-eqz p1, :cond_1

    .line 22
    .line 23
    invoke-virtual {p0, p1}, Lׅ/n71;->B(Landroid/view/View;)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :catchall_0
    move-exception p1

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    :goto_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    const-string v1, "performClick"

    .line 34
    .line 35
    const/4 v3, 0x1

    .line 36
    new-array v4, v3, [Ljava/lang/Class;

    .line 37
    .line 38
    const-class v5, Landroid/preference/PreferenceScreen;

    .line 39
    .line 40
    aput-object v5, v4, v2

    .line 41
    .line 42
    invoke-virtual {p1, v1, v4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    new-array v1, v3, [Ljava/lang/Object;

    .line 47
    .line 48
    const/4 v3, 0x0

    .line 49
    aput-object v3, v1, v2

    .line 50
    .line 51
    invoke-virtual {p1, v0, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 52
    .line 53
    .line 54
    return-void

    .line 55
    :goto_1
    const-string v0, "PreferenceHelper"

    .line 56
    .line 57
    const-string v1, ""

    .line 58
    .line 59
    invoke-static {v0, v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 60
    .line 61
    .line 62
    return-void
.end method

.method public final onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 7

    .line 1
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_a

    .line 7
    .line 8
    const/4 v2, 0x1

    .line 9
    if-eq v0, v2, :cond_0

    .line 10
    .line 11
    goto/16 :goto_5

    .line 12
    .line 13
    :cond_0
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getRawX()F

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    iput v0, p0, Lׅ/n71;->a:F

    .line 18
    .line 19
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getRawY()F

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    iput v0, p0, Lׅ/n71;->b:F

    .line 24
    .line 25
    instance-of v0, p1, Landroid/widget/TextView;

    .line 26
    .line 27
    if-eqz v0, :cond_9

    .line 28
    .line 29
    check-cast p1, Landroid/widget/TextView;

    .line 30
    .line 31
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getX()F

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    .line 36
    .line 37
    .line 38
    move-result p2

    .line 39
    invoke-virtual {p1}, Landroid/widget/TextView;->getMovementMethod()Landroid/text/method/MovementMethod;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    instance-of v3, v3, Landroid/text/method/LinkMovementMethod;

    .line 44
    .line 45
    if-nez v3, :cond_2

    .line 46
    .line 47
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 48
    goto :goto_3

    .line 49
    :cond_2
    invoke-virtual {p1}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    instance-of v4, v3, Landroid/text/Spannable;

    .line 54
    .line 55
    if-eqz v4, :cond_3

    .line 56
    .line 57
    check-cast v3, Landroid/text/Spannable;

    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_3
    const/4 v3, 0x0

    .line 61
    :goto_1
    if-nez v3, :cond_4

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_4
    invoke-virtual {p1}, Landroid/widget/TextView;->getLayout()Landroid/text/Layout;

    .line 65
    .line 66
    .line 67
    move-result-object v4

    .line 68
    if-nez v4, :cond_5

    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_5
    float-to-int v0, v0

    .line 72
    invoke-virtual {p1}, Landroid/widget/TextView;->getTotalPaddingLeft()I

    .line 73
    .line 74
    .line 75
    move-result v5

    .line 76
    sub-int/2addr v0, v5

    .line 77
    invoke-virtual {p1}, Landroid/view/View;->getScrollX()I

    .line 78
    .line 79
    .line 80
    move-result v5

    .line 81
    add-int/2addr v5, v0

    .line 82
    float-to-int p2, p2

    .line 83
    invoke-virtual {p1}, Landroid/widget/TextView;->getTotalPaddingTop()I

    .line 84
    .line 85
    .line 86
    move-result v0

    .line 87
    sub-int/2addr p2, v0

    .line 88
    invoke-virtual {p1}, Landroid/view/View;->getScrollY()I

    .line 89
    .line 90
    .line 91
    move-result p1

    .line 92
    add-int/2addr p1, p2

    .line 93
    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 94
    .line 95
    const/16 v0, 0x23

    .line 96
    .line 97
    if-lt p2, v0, :cond_6

    .line 98
    .line 99
    if-ltz p1, :cond_1

    .line 100
    .line 101
    invoke-virtual {v4}, Landroid/text/Layout;->getHeight()I

    .line 102
    .line 103
    .line 104
    move-result v6

    .line 105
    if-le p1, v6, :cond_6

    .line 106
    .line 107
    goto :goto_0

    .line 108
    :cond_6
    invoke-virtual {v4, p1}, Landroid/text/Layout;->getLineForVertical(I)I

    .line 109
    .line 110
    .line 111
    move-result p1

    .line 112
    if-lt p2, v0, :cond_7

    .line 113
    .line 114
    int-to-float p2, v5

    .line 115
    invoke-virtual {v4, p1}, Landroid/text/Layout;->getLineLeft(I)F

    .line 116
    .line 117
    .line 118
    move-result v0

    .line 119
    cmpg-float v0, p2, v0

    .line 120
    .line 121
    if-ltz v0, :cond_1

    .line 122
    .line 123
    invoke-virtual {v4, p1}, Landroid/text/Layout;->getLineRight(I)F

    .line 124
    .line 125
    .line 126
    move-result v0

    .line 127
    cmpl-float p2, p2, v0

    .line 128
    .line 129
    if-lez p2, :cond_7

    .line 130
    .line 131
    goto :goto_0

    .line 132
    :cond_7
    int-to-float p2, v5

    .line 133
    invoke-virtual {v4, p1, p2}, Landroid/text/Layout;->getOffsetForHorizontal(IF)I

    .line 134
    .line 135
    .line 136
    move-result p1

    .line 137
    const-class p2, Landroid/text/style/ClickableSpan;

    .line 138
    .line 139
    invoke-interface {v3, p1, p1, p2}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object p1

    .line 143
    array-length p1, p1

    .line 144
    if-nez p1, :cond_8

    .line 145
    .line 146
    const/4 p1, 0x1

    .line 147
    goto :goto_2

    .line 148
    :cond_8
    const/4 p1, 0x0

    .line 149
    :goto_2
    xor-int/2addr p1, v2

    .line 150
    :goto_3
    if-eqz p1, :cond_9

    .line 151
    .line 152
    goto :goto_4

    .line 153
    :cond_9
    const/4 v2, 0x0

    .line 154
    :goto_4
    iput-boolean v2, p0, Lׅ/n71;->d:Z

    .line 155
    .line 156
    goto :goto_5

    .line 157
    :cond_a
    iput-boolean v1, p0, Lׅ/n71;->d:Z

    .line 158
    .line 159
    :goto_5
    return v1
.end method

.method public final А(Ljava/lang/Object;)Ljava/lang/CharSequence;
    .locals 7

    .line 1
    iget-object v0, p0, Lׅ/n71;->O:Landroid/text/SpannableStringBuilder;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    new-instance v0, Landroid/text/SpannableStringBuilder;

    .line 7
    .line 8
    invoke-direct {v0}, Landroid/text/SpannableStringBuilder;-><init>()V

    .line 9
    .line 10
    .line 11
    const/16 v1, 0x21

    .line 12
    .line 13
    iget-object v2, p0, Lׅ/n71;->о:Landroid/graphics/drawable/Drawable;

    .line 14
    .line 15
    if-eqz v2, :cond_1

    .line 16
    .line 17
    invoke-virtual {v2}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    invoke-virtual {v2}, Landroid/graphics/drawable/Drawable;->getIntrinsicHeight()I

    .line 22
    .line 23
    .line 24
    move-result v4

    .line 25
    const/4 v5, 0x0

    .line 26
    invoke-virtual {v2, v5, v5, v3, v4}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 27
    .line 28
    .line 29
    new-instance v3, Landroid/text/style/ImageSpan;

    .line 30
    .line 31
    const-string v4, ""

    .line 32
    .line 33
    invoke-direct {v3, v2, v4, v5}, Landroid/text/style/ImageSpan;-><init>(Landroid/graphics/drawable/Drawable;Ljava/lang/String;I)V

    .line 34
    .line 35
    .line 36
    const-string v2, "\ufffc"

    .line 37
    .line 38
    invoke-virtual {v0, v5, v2}, Landroid/text/SpannableStringBuilder;->insert(ILjava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 39
    .line 40
    .line 41
    const/4 v2, 0x1

    .line 42
    invoke-virtual {v0, v3, v5, v2, v1}, Landroid/text/SpannableStringBuilder;->setSpan(Ljava/lang/Object;III)V

    .line 43
    .line 44
    .line 45
    const-string v3, "  "

    .line 46
    .line 47
    invoke-virtual {v0, v2, v3}, Landroid/text/SpannableStringBuilder;->insert(ILjava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 48
    .line 49
    .line 50
    :cond_1
    const-string v2, "\n"

    .line 51
    .line 52
    const v3, 0x3f4ccccd    # 0.8f

    .line 53
    .line 54
    .line 55
    iget-object v4, p0, Lׅ/n71;->H:Ljava/lang/String;

    .line 56
    .line 57
    if-eqz v4, :cond_3

    .line 58
    .line 59
    invoke-virtual {v0}, Landroid/text/SpannableStringBuilder;->length()I

    .line 60
    .line 61
    .line 62
    move-result v5

    .line 63
    new-instance v6, Landroid/text/style/RelativeSizeSpan;

    .line 64
    .line 65
    invoke-direct {v6, v3}, Landroid/text/style/RelativeSizeSpan;-><init>(F)V

    .line 66
    .line 67
    .line 68
    invoke-static {v0, v4, v6}, Lcom/maxmpz/utils/AUtils;->B(Landroid/text/SpannableStringBuilder;Ljava/lang/CharSequence;Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    new-instance v4, Landroid/text/style/SuperscriptSpan;

    .line 72
    .line 73
    invoke-direct {v4}, Landroid/text/style/SuperscriptSpan;-><init>()V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v0}, Landroid/text/SpannableStringBuilder;->length()I

    .line 77
    .line 78
    .line 79
    move-result v6

    .line 80
    invoke-virtual {v0, v4, v5, v6, v1}, Landroid/text/SpannableStringBuilder;->setSpan(Ljava/lang/Object;III)V

    .line 81
    .line 82
    .line 83
    iget-object v4, p0, Lׅ/n71;->Р:Ljava/lang/String;

    .line 84
    .line 85
    if-eqz v4, :cond_2

    .line 86
    .line 87
    new-instance v6, Lcom/pixplicity/htmlcompat/HtmlCompat$DefensiveURLSpan;

    .line 88
    .line 89
    invoke-direct {v6, v4}, Landroid/text/style/URLSpan;-><init>(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {v0}, Landroid/text/SpannableStringBuilder;->length()I

    .line 93
    .line 94
    .line 95
    move-result v4

    .line 96
    invoke-virtual {v0, v6, v5, v4, v1}, Landroid/text/SpannableStringBuilder;->setSpan(Ljava/lang/Object;III)V

    .line 97
    .line 98
    .line 99
    :cond_2
    invoke-virtual {v0, v2}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 100
    .line 101
    .line 102
    :cond_3
    iget-object v4, p0, Lׅ/n71;->y:Ljava/lang/String;

    .line 103
    .line 104
    if-eqz v4, :cond_5

    .line 105
    .line 106
    invoke-virtual {v0}, Landroid/text/SpannableStringBuilder;->length()I

    .line 107
    .line 108
    .line 109
    move-result v4

    .line 110
    iget-object v5, p0, Lׅ/n71;->y:Ljava/lang/String;

    .line 111
    .line 112
    new-instance v6, Landroid/text/style/RelativeSizeSpan;

    .line 113
    .line 114
    invoke-direct {v6, v3}, Landroid/text/style/RelativeSizeSpan;-><init>(F)V

    .line 115
    .line 116
    .line 117
    invoke-static {v0, v5, v6}, Lcom/maxmpz/utils/AUtils;->B(Landroid/text/SpannableStringBuilder;Ljava/lang/CharSequence;Ljava/lang/Object;)V

    .line 118
    .line 119
    .line 120
    new-instance v3, Landroid/text/style/SuperscriptSpan;

    .line 121
    .line 122
    invoke-direct {v3}, Landroid/text/style/SuperscriptSpan;-><init>()V

    .line 123
    .line 124
    .line 125
    invoke-virtual {v0}, Landroid/text/SpannableStringBuilder;->length()I

    .line 126
    .line 127
    .line 128
    move-result v5

    .line 129
    invoke-virtual {v0, v3, v4, v5, v1}, Landroid/text/SpannableStringBuilder;->setSpan(Ljava/lang/Object;III)V

    .line 130
    .line 131
    .line 132
    iget-object v3, p0, Lׅ/n71;->K:Ljava/lang/String;

    .line 133
    .line 134
    if-eqz v3, :cond_4

    .line 135
    .line 136
    new-instance v5, Lcom/pixplicity/htmlcompat/HtmlCompat$DefensiveURLSpan;

    .line 137
    .line 138
    invoke-direct {v5, v3}, Landroid/text/style/URLSpan;-><init>(Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    invoke-virtual {v0}, Landroid/text/SpannableStringBuilder;->length()I

    .line 142
    .line 143
    .line 144
    move-result v3

    .line 145
    invoke-virtual {v0, v5, v4, v3, v1}, Landroid/text/SpannableStringBuilder;->setSpan(Ljava/lang/Object;III)V

    .line 146
    .line 147
    .line 148
    :cond_4
    invoke-virtual {v0, v2}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 149
    .line 150
    .line 151
    :cond_5
    iget-object v1, p0, Lׅ/n71;->р:Ljava/lang/CharSequence;

    .line 152
    .line 153
    iget-object v2, p0, Lׅ/n71;->P:Ljava/lang/CharSequence;

    .line 154
    .line 155
    if-eqz p1, :cond_9

    .line 156
    .line 157
    if-eqz v1, :cond_7

    .line 158
    .line 159
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    .line 160
    .line 161
    .line 162
    move-result v3

    .line 163
    if-nez v3, :cond_6

    .line 164
    .line 165
    goto :goto_0

    .line 166
    :cond_6
    invoke-static {v1}, Lcom/maxmpz/utils/TUtils;->x(Ljava/lang/CharSequence;)Z

    .line 167
    .line 168
    .line 169
    move-result v3

    .line 170
    if-eqz v3, :cond_7

    .line 171
    .line 172
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object v1

    .line 176
    invoke-static {p1, v1}, Lcom/maxmpz/utils/AUtils;->C(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    .line 177
    .line 178
    .line 179
    move-result-object v1

    .line 180
    :cond_7
    :goto_0
    if-eqz v2, :cond_9

    .line 181
    .line 182
    invoke-interface {v2}, Ljava/lang/CharSequence;->length()I

    .line 183
    .line 184
    .line 185
    move-result v3

    .line 186
    if-nez v3, :cond_8

    .line 187
    .line 188
    goto :goto_1

    .line 189
    :cond_8
    invoke-static {v2}, Lcom/maxmpz/utils/TUtils;->x(Ljava/lang/CharSequence;)Z

    .line 190
    .line 191
    .line 192
    move-result v3

    .line 193
    if-eqz v3, :cond_9

    .line 194
    .line 195
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object v2

    .line 199
    invoke-static {p1, v2}, Lcom/maxmpz/utils/AUtils;->C(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object v2

    .line 203
    :cond_9
    :goto_1
    if-eqz v1, :cond_c

    .line 204
    .line 205
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    .line 206
    .line 207
    .line 208
    move-result p1

    .line 209
    if-nez p1, :cond_a

    .line 210
    .line 211
    goto :goto_2

    .line 212
    :cond_a
    instance-of p1, v1, Landroid/text/Spanned;

    .line 213
    .line 214
    if-nez p1, :cond_b

    .line 215
    .line 216
    invoke-static {v1}, Lcom/maxmpz/utils/TUtils;->А(Ljava/lang/CharSequence;)Z

    .line 217
    .line 218
    .line 219
    move-result p1

    .line 220
    if-eqz p1, :cond_b

    .line 221
    .line 222
    invoke-virtual {p0, v0, v1}, Lׅ/n71;->В(Landroid/text/SpannableStringBuilder;Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 223
    .line 224
    .line 225
    goto :goto_2

    .line 226
    :cond_b
    invoke-virtual {v0, v1}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 227
    .line 228
    .line 229
    :cond_c
    :goto_2
    if-eqz v2, :cond_11

    .line 230
    .line 231
    invoke-interface {v2}, Ljava/lang/CharSequence;->length()I

    .line 232
    .line 233
    .line 234
    move-result p1

    .line 235
    if-nez p1, :cond_d

    .line 236
    .line 237
    goto :goto_3

    .line 238
    :cond_d
    const/16 p1, 0xa

    .line 239
    .line 240
    invoke-virtual {v0, p1}, Landroid/text/SpannableStringBuilder;->append(C)Landroid/text/SpannableStringBuilder;

    .line 241
    .line 242
    .line 243
    iget-boolean v1, p0, Lׅ/n71;->A:Z

    .line 244
    .line 245
    if-eqz v1, :cond_e

    .line 246
    .line 247
    invoke-virtual {v0, p1}, Landroid/text/SpannableStringBuilder;->append(C)Landroid/text/SpannableStringBuilder;

    .line 248
    .line 249
    .line 250
    :cond_e
    iget-object p1, p0, Lׅ/n71;->B:Landroid/preference/Preference;

    .line 251
    .line 252
    invoke-virtual {p1}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 253
    .line 254
    .line 255
    move-result-object p1

    .line 256
    const v1, 0x7f0e0788

    .line 257
    .line 258
    .line 259
    invoke-static {p1, v1}, Lcom/maxmpz/utils/AUtils;->safeNewTextAppearanceSpan(Landroid/content/Context;I)Ljava/lang/Object;

    .line 260
    .line 261
    .line 262
    move-result-object p1

    .line 263
    instance-of v1, v2, Landroid/text/Spanned;

    .line 264
    .line 265
    if-nez v1, :cond_f

    .line 266
    .line 267
    invoke-static {v2}, Lcom/maxmpz/utils/TUtils;->А(Ljava/lang/CharSequence;)Z

    .line 268
    .line 269
    .line 270
    move-result v1

    .line 271
    if-eqz v1, :cond_f

    .line 272
    .line 273
    invoke-virtual {p0, v0, v2}, Lׅ/n71;->В(Landroid/text/SpannableStringBuilder;Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 274
    .line 275
    .line 276
    goto :goto_3

    .line 277
    :cond_f
    if-eqz p1, :cond_10

    .line 278
    .line 279
    invoke-static {v0, v2, p1}, Lcom/maxmpz/utils/AUtils;->B(Landroid/text/SpannableStringBuilder;Ljava/lang/CharSequence;Ljava/lang/Object;)V

    .line 280
    .line 281
    .line 282
    goto :goto_3

    .line 283
    :cond_10
    invoke-virtual {v0, v2}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 284
    .line 285
    .line 286
    :cond_11
    :goto_3
    iput-object v0, p0, Lׅ/n71;->O:Landroid/text/SpannableStringBuilder;

    .line 287
    .line 288
    return-object v0
.end method

.method public final В(Landroid/text/SpannableStringBuilder;Ljava/lang/CharSequence;)Ljava/lang/CharSequence;
    .locals 5

    .line 1
    if-eqz p2, :cond_2

    .line 2
    .line 3
    invoke-interface {p2}, Ljava/lang/CharSequence;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object v0, p0, Lׅ/n71;->B:Landroid/preference/Preference;

    .line 11
    .line 12
    invoke-virtual {v0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iget-object v1, p0, Lׅ/n71;->О:Lׅ/hc1;

    .line 17
    .line 18
    if-nez v1, :cond_1

    .line 19
    .line 20
    sget-object v1, Lׅ/m91;->J0:[I

    .line 21
    .line 22
    const v2, 0x1010034

    .line 23
    .line 24
    .line 25
    const/4 v3, 0x0

    .line 26
    const/4 v4, 0x0

    .line 27
    invoke-virtual {v0, v3, v1, v2, v4}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-virtual {v1, v4, v4}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    new-instance v3, Lׅ/hc1;

    .line 36
    .line 37
    iget v4, p0, Lׅ/n71;->p:I

    .line 38
    .line 39
    invoke-direct {v3, v0, v4}, Lׅ/hc1;-><init>(Landroid/content/Context;I)V

    .line 40
    .line 41
    .line 42
    iput v2, v3, Lׅ/hc1;->Х:I

    .line 43
    .line 44
    iput v2, v3, Lׅ/hc1;->X:I

    .line 45
    .line 46
    iput-object v3, p0, Lׅ/n71;->О:Lׅ/hc1;

    .line 47
    .line 48
    invoke-virtual {v1}, Landroid/content/res/TypedArray;->recycle()V

    .line 49
    .line 50
    .line 51
    :cond_1
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p2

    .line 55
    const/16 v1, 0x3f

    .line 56
    .line 57
    iget-object v2, p0, Lׅ/n71;->О:Lׅ/hc1;

    .line 58
    .line 59
    invoke-static {v0, p2, v1, v2, p1}, Lׅ/s21;->О(Landroid/content/Context;Ljava/lang/String;ILׅ/hc1;Landroid/text/SpannableStringBuilder;)Landroid/text/SpannableStringBuilder;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    return-object p1

    .line 64
    :cond_2
    :goto_0
    if-eqz p1, :cond_3

    .line 65
    .line 66
    return-object p1

    .line 67
    :cond_3
    return-object p2
.end method

.method public final Х(Ljava/lang/CharSequence;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/n71;->р:Ljava/lang/CharSequence;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    iput-object p1, p0, Lׅ/n71;->O:Landroid/text/SpannableStringBuilder;

    .line 5
    .line 6
    return-void
.end method
