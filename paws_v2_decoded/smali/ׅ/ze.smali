.class public abstract Lׅ/ze;
.super Lcom/maxmpz/widget/base/FastLayout;
.source "_"

# interfaces
.implements Lcom/maxmpz/widget/MsgBusSubscriber;
.implements Lׅ/dm;
.implements Lׅ/im1;
.implements Lׅ/rl;


# instance fields
.field public final D:I

.field public E:Z

.field public F:Z

.field public G:Z

.field public I:Z

.field public final J:I

.field public L:[Ljava/lang/CharSequence;

.field public M:J

.field public N:Z

.field public final Q:I

.field public R:I

.field public S:Z

.field public final T:Lׅ/bx;

.field public U:Z

.field public V:Z

.field public final W:I

.field public final a0:I

.field public b0:F

.field public c0:Z

.field public d0:Lׅ/xe;

.field public final e0:Lׅ/ve;

.field public final f0:Lׅ/we;

.field public final g0:Lׅ/ve;

.field public final t:Lׅ/hm;

.field public u:Lcom/maxmpz/widget/MsgBus;

.field public v:Lcom/maxmpz/widget/base/FastTextView;

.field public w:Landroid/view/View;

.field public z:Landroid/view/View;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 9

    .line 1
    const/4 v3, 0x0

    .line 2
    const/4 v4, 0x0

    .line 3
    invoke-direct {p0, p1, p2, v3, v4}, Lcom/maxmpz/widget/base/FastLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 4
    .line 5
    .line 6
    sget-object p3, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 7
    .line 8
    iput-object p3, p0, Lׅ/ze;->u:Lcom/maxmpz/widget/MsgBus;

    .line 9
    .line 10
    new-instance p3, Lׅ/ve;

    .line 11
    .line 12
    const/4 v7, 0x0

    .line 13
    invoke-direct {p3, p0, v7}, Lׅ/ve;-><init>(Lׅ/ze;I)V

    .line 14
    .line 15
    .line 16
    iput-object p3, p0, Lׅ/ze;->e0:Lׅ/ve;

    .line 17
    .line 18
    new-instance p3, Lׅ/we;

    .line 19
    .line 20
    invoke-direct {p3, p0, v7}, Lׅ/we;-><init>(Lcom/maxmpz/widget/MsgBusSubscriber;I)V

    .line 21
    .line 22
    .line 23
    iput-object p3, p0, Lׅ/ze;->f0:Lׅ/we;

    .line 24
    .line 25
    new-instance p3, Lׅ/ve;

    .line 26
    .line 27
    const/4 v8, 0x1

    .line 28
    invoke-direct {p3, p0, v8}, Lׅ/ve;-><init>(Lׅ/ze;I)V

    .line 29
    .line 30
    .line 31
    iput-object p3, p0, Lׅ/ze;->g0:Lׅ/ve;

    .line 32
    .line 33
    new-instance v0, Lׅ/hm;

    .line 34
    .line 35
    move-object v6, p0

    .line 36
    move-object v5, p0

    .line 37
    move-object v1, p1

    .line 38
    move-object v2, p2

    .line 39
    invoke-direct/range {v0 .. v6}, Lׅ/hm;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IILandroid/view/View;Lׅ/dm;)V

    .line 40
    .line 41
    .line 42
    iput-object v0, v5, Lׅ/ze;->t:Lׅ/hm;

    .line 43
    .line 44
    sget-object p1, Lׅ/m91;->N0:[I

    .line 45
    .line 46
    invoke-virtual {v1, v2, p1, v3, v4}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    const/16 p2, 0xfa

    .line 51
    .line 52
    invoke-virtual {p1, v7, p2}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 53
    .line 54
    .line 55
    move-result p2

    .line 56
    iput p2, v5, Lׅ/ze;->D:I

    .line 57
    .line 58
    const p2, 0x7f0d0056

    .line 59
    .line 60
    .line 61
    invoke-virtual {p1, v8, p2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 62
    .line 63
    .line 64
    move-result p2

    .line 65
    iput p2, v5, Lׅ/ze;->J:I

    .line 66
    .line 67
    const/4 p2, 0x2

    .line 68
    const/4 p3, -0x1

    .line 69
    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 70
    .line 71
    .line 72
    move-result p2

    .line 73
    iput p2, v5, Lׅ/ze;->Q:I

    .line 74
    .line 75
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 76
    .line 77
    .line 78
    if-ltz p2, :cond_0

    .line 79
    .line 80
    new-instance p1, Lׅ/bx;

    .line 81
    .line 82
    const-class p2, Lׅ/ye;

    .line 83
    .line 84
    invoke-direct {p1, p2}, Lׅ/bx;-><init>(Ljava/lang/Class;)V

    .line 85
    .line 86
    .line 87
    iput-object p1, v5, Lׅ/ze;->T:Lׅ/bx;

    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_0
    const/4 p1, 0x0

    .line 91
    iput-object p1, v5, Lׅ/ze;->T:Lׅ/bx;

    .line 92
    .line 93
    :goto_0
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 94
    .line 95
    const/16 p2, 0x1c

    .line 96
    .line 97
    if-lt p1, p2, :cond_1

    .line 98
    .line 99
    sget-object p1, Lׅ/iz0;->В:Lׅ/у;

    .line 100
    .line 101
    invoke-virtual {p0, p1}, Landroid/view/View;->setOutlineProvider(Landroid/view/ViewOutlineProvider;)V

    .line 102
    .line 103
    .line 104
    :cond_1
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    iget p1, p1, Landroid/util/DisplayMetrics;->density:F

    .line 113
    .line 114
    const/high16 p2, 0x41400000    # 12.0f

    .line 115
    .line 116
    mul-float p1, p1, p2

    .line 117
    .line 118
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    .line 119
    .line 120
    .line 121
    move-result p1

    .line 122
    iput p1, v5, Lׅ/ze;->W:I

    .line 123
    .line 124
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 129
    .line 130
    .line 131
    move-result-object p1

    .line 132
    iget p1, p1, Landroid/util/DisplayMetrics;->density:F

    .line 133
    .line 134
    const/high16 p2, 0x43160000    # 150.0f

    .line 135
    .line 136
    mul-float p1, p1, p2

    .line 137
    .line 138
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    .line 139
    .line 140
    .line 141
    move-result p1

    .line 142
    iput p1, v5, Lׅ/ze;->a0:I

    .line 143
    .line 144
    return-void
.end method


# virtual methods
.method public final A1(IILjava/lang/CharSequence;Ljava/lang/CharSequence;I[Ljava/lang/CharSequence;Z)V
    .locals 6

    .line 1
    iput p5, p0, Lׅ/ze;->R:I

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    iput-boolean v0, p0, Lׅ/ze;->E:Z

    .line 5
    .line 6
    iget-object v1, p0, Lׅ/ze;->v:Lcom/maxmpz/widget/base/FastTextView;

    .line 7
    .line 8
    iget-object v2, p0, Lׅ/ze;->t:Lׅ/hm;

    .line 9
    .line 10
    const/4 v3, 0x0

    .line 11
    const/4 v4, 0x0

    .line 12
    if-eqz p1, :cond_7

    .line 13
    .line 14
    iget-boolean v5, p0, Lׅ/ze;->U:Z

    .line 15
    .line 16
    if-nez v5, :cond_1

    .line 17
    .line 18
    if-eqz p7, :cond_0

    .line 19
    .line 20
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 21
    .line 22
    .line 23
    move-result-object p7

    .line 24
    const v5, 0x7f010460

    .line 25
    .line 26
    .line 27
    invoke-static {p7, v5}, Lcom/maxmpz/utils/AUtils;->u(Landroid/content/Context;I)I

    .line 28
    .line 29
    .line 30
    move-result p7

    .line 31
    invoke-static {p7}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 32
    .line 33
    .line 34
    move-result-object p7

    .line 35
    iput-object p7, v1, Lcom/maxmpz/widget/base/FastTextView;->C:Landroid/content/res/ColorStateList;

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    iput-object v3, v1, Lcom/maxmpz/widget/base/FastTextView;->C:Landroid/content/res/ColorStateList;

    .line 39
    .line 40
    :cond_1
    :goto_0
    sget-object p7, Lׅ/kx1;->A:[I

    .line 41
    .line 42
    aput p1, p7, v4

    .line 43
    .line 44
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 45
    .line 46
    .line 47
    move-result-object v5

    .line 48
    invoke-virtual {v5, p7}, Landroid/content/Context;->obtainStyledAttributes([I)Landroid/content/res/TypedArray;

    .line 49
    .line 50
    .line 51
    move-result-object p7

    .line 52
    invoke-virtual {p7, v4, v4}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 53
    .line 54
    .line 55
    move-result v5

    .line 56
    if-eqz v5, :cond_2

    .line 57
    .line 58
    move p1, v5

    .line 59
    :cond_2
    invoke-virtual {p7}, Landroid/content/res/TypedArray;->recycle()V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v2}, Lׅ/hm;->А()Z

    .line 63
    .line 64
    .line 65
    move-result p7

    .line 66
    if-eqz p7, :cond_3

    .line 67
    .line 68
    const/4 p7, 0x0

    .line 69
    goto :goto_1

    .line 70
    :cond_3
    const/16 p7, 0xfa

    .line 71
    .line 72
    :goto_1
    invoke-virtual {v1}, Lcom/maxmpz/widget/base/FastTextView;->e()I

    .line 73
    .line 74
    .line 75
    move-result v5

    .line 76
    if-ne v5, p1, :cond_5

    .line 77
    .line 78
    iget-object p1, v1, Lcom/maxmpz/widget/base/FastTextView;->l0:Landroid/graphics/drawable/Drawable;

    .line 79
    .line 80
    if-eqz p1, :cond_6

    .line 81
    .line 82
    instance-of v5, p1, Landroid/graphics/drawable/DrawableContainer;

    .line 83
    .line 84
    if-eqz v5, :cond_4

    .line 85
    .line 86
    move-object v5, p1

    .line 87
    check-cast v5, Landroid/graphics/drawable/DrawableContainer;

    .line 88
    .line 89
    invoke-virtual {v5, p7}, Landroid/graphics/drawable/DrawableContainer;->setEnterFadeDuration(I)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {v5, p7}, Landroid/graphics/drawable/DrawableContainer;->setExitFadeDuration(I)V

    .line 93
    .line 94
    .line 95
    :cond_4
    invoke-virtual {p1, p2}, Landroid/graphics/drawable/Drawable;->setLevel(I)Z

    .line 96
    .line 97
    .line 98
    iget-object p1, v1, Lcom/maxmpz/widget/base/FastTextView;->q0:Lׅ/q30;

    .line 99
    .line 100
    if-eqz p1, :cond_6

    .line 101
    .line 102
    iget-object p1, p1, Lׅ/q30;->A:Landroid/graphics/drawable/Drawable;

    .line 103
    .line 104
    if-eqz p1, :cond_6

    .line 105
    .line 106
    invoke-virtual {p1, p2}, Landroid/graphics/drawable/Drawable;->setLevel(I)Z

    .line 107
    .line 108
    .line 109
    goto :goto_2

    .line 110
    :cond_5
    invoke-virtual {v1, p1, p2, p7, v0}, Lcom/maxmpz/widget/base/FastTextView;->F(IIIZ)V

    .line 111
    .line 112
    .line 113
    :cond_6
    :goto_2
    iput-boolean v0, p0, Lׅ/ze;->G:Z

    .line 114
    .line 115
    goto :goto_3

    .line 116
    :cond_7
    iput-boolean v4, p0, Lׅ/ze;->G:Z

    .line 117
    .line 118
    :goto_3
    iput-boolean v4, p0, Lׅ/ze;->E:Z

    .line 119
    .line 120
    iget-object p1, p0, Lׅ/ze;->w:Landroid/view/View;

    .line 121
    .line 122
    invoke-static {p1, p3}, Lׅ/t02;->Х(Landroid/view/View;Ljava/lang/CharSequence;)V

    .line 123
    .line 124
    .line 125
    instance-of p2, p1, Lcom/maxmpz/widget/base/TextView;

    .line 126
    .line 127
    if-eqz p2, :cond_8

    .line 128
    .line 129
    check-cast p1, Lcom/maxmpz/widget/base/TextView;

    .line 130
    .line 131
    invoke-static {}, Landroid/text/method/LinkMovementMethod;->getInstance()Landroid/text/method/MovementMethod;

    .line 132
    .line 133
    .line 134
    move-result-object p2

    .line 135
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setMovementMethod(Landroid/text/method/MovementMethod;)V

    .line 136
    .line 137
    .line 138
    :cond_8
    iget-object p1, p0, Lׅ/ze;->z:Landroid/view/View;

    .line 139
    .line 140
    if-eqz p4, :cond_b

    .line 141
    .line 142
    invoke-interface {p4}, Ljava/lang/CharSequence;->length()I

    .line 143
    .line 144
    .line 145
    move-result p2

    .line 146
    if-nez p2, :cond_9

    .line 147
    .line 148
    goto :goto_4

    .line 149
    :cond_9
    instance-of p2, p4, Ljava/lang/String;

    .line 150
    .line 151
    if-eqz p2, :cond_a

    .line 152
    .line 153
    move-object p2, p4

    .line 154
    check-cast p2, Ljava/lang/String;

    .line 155
    .line 156
    invoke-static {p2}, Lcom/maxmpz/utils/TUtils;->A(Ljava/lang/String;)Z

    .line 157
    .line 158
    .line 159
    move-result p3

    .line 160
    if-eqz p3, :cond_a

    .line 161
    .line 162
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 163
    .line 164
    .line 165
    move-result-object p3

    .line 166
    invoke-static {p3, p2, v4, v3, v3}, Lׅ/s21;->О(Landroid/content/Context;Ljava/lang/String;ILׅ/hc1;Landroid/text/SpannableStringBuilder;)Landroid/text/SpannableStringBuilder;

    .line 167
    .line 168
    .line 169
    move-result-object p4

    .line 170
    :cond_a
    invoke-static {p1, p4}, Lׅ/t02;->Х(Landroid/view/View;Ljava/lang/CharSequence;)V

    .line 171
    .line 172
    .line 173
    goto :goto_5

    .line 174
    :cond_b
    :goto_4
    invoke-static {p1, v3}, Lׅ/t02;->Х(Landroid/view/View;Ljava/lang/CharSequence;)V

    .line 175
    .line 176
    .line 177
    :goto_5
    instance-of p2, p1, Lcom/maxmpz/widget/base/TextView;

    .line 178
    .line 179
    if-eqz p2, :cond_c

    .line 180
    .line 181
    check-cast p1, Lcom/maxmpz/widget/base/TextView;

    .line 182
    .line 183
    invoke-static {}, Landroid/text/method/LinkMovementMethod;->getInstance()Landroid/text/method/MovementMethod;

    .line 184
    .line 185
    .line 186
    move-result-object p2

    .line 187
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setMovementMethod(Landroid/text/method/MovementMethod;)V

    .line 188
    .line 189
    .line 190
    iget-object p2, p0, Lׅ/ze;->f0:Lׅ/we;

    .line 191
    .line 192
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 193
    .line 194
    .line 195
    :cond_c
    invoke-virtual {p0}, Landroid/view/View;->getVisibility()I

    .line 196
    .line 197
    .line 198
    move-result p1

    .line 199
    const/16 p2, 0x8

    .line 200
    .line 201
    if-ne p1, p2, :cond_d

    .line 202
    .line 203
    const/4 p1, 0x4

    .line 204
    invoke-virtual {p0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 205
    .line 206
    .line 207
    const p2, 0x7f0d0133

    .line 208
    .line 209
    .line 210
    invoke-virtual {p0, p2}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 211
    .line 212
    .line 213
    move-result-object p2

    .line 214
    check-cast p2, Lׅ/nm1;

    .line 215
    .line 216
    invoke-virtual {p2, p1}, Lׅ/nm1;->А(I)V

    .line 217
    .line 218
    .line 219
    :cond_d
    iget-object p1, v2, Lׅ/hm;->x:Lׅ/mm1;

    .line 220
    .line 221
    check-cast p1, Lׅ/rm1;

    .line 222
    .line 223
    iget p2, p1, Lׅ/rm1;->X:I

    .line 224
    .line 225
    iput-boolean v4, p0, Lׅ/ze;->I:Z

    .line 226
    .line 227
    const p3, 0x7f0d021c

    .line 228
    .line 229
    .line 230
    if-eqz p2, :cond_13

    .line 231
    .line 232
    if-ne p2, p3, :cond_e

    .line 233
    .line 234
    goto :goto_7

    .line 235
    :cond_e
    iget-boolean p3, p0, Lׅ/ze;->G:Z

    .line 236
    .line 237
    const p4, 0x7f0d021b

    .line 238
    .line 239
    .line 240
    const p7, 0x7f0d021a

    .line 241
    .line 242
    .line 243
    if-eqz p3, :cond_f

    .line 244
    .line 245
    const v1, 0x7f0d021a

    .line 246
    .line 247
    .line 248
    goto :goto_6

    .line 249
    :cond_f
    const v1, 0x7f0d021b

    .line 250
    .line 251
    .line 252
    :goto_6
    if-eq p2, v1, :cond_11

    .line 253
    .line 254
    if-eqz p3, :cond_10

    .line 255
    .line 256
    const p4, 0x7f0d021a

    .line 257
    .line 258
    .line 259
    :cond_10
    invoke-virtual {p1, p4}, Lׅ/rm1;->f(I)Z

    .line 260
    .line 261
    .line 262
    goto :goto_8

    .line 263
    :cond_11
    iget p1, p1, Lׅ/rm1;->B:I

    .line 264
    .line 265
    if-eqz p1, :cond_12

    .line 266
    .line 267
    iput-boolean v0, p0, Lׅ/ze;->I:Z

    .line 268
    .line 269
    goto :goto_8

    .line 270
    :cond_12
    invoke-virtual {p0}, Lcom/maxmpz/widget/base/FastLayout;->forceLayout()V

    .line 271
    .line 272
    .line 273
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 274
    .line 275
    .line 276
    move-result-object p1

    .line 277
    check-cast p1, Landroid/view/View;

    .line 278
    .line 279
    invoke-static {p1}, Lcom/maxmpz/utils/AUtils;->о(Landroid/view/View;)V

    .line 280
    .line 281
    .line 282
    goto :goto_8

    .line 283
    :cond_13
    :goto_7
    iget-boolean p2, p0, Lׅ/ze;->G:Z

    .line 284
    .line 285
    if-eqz p2, :cond_14

    .line 286
    .line 287
    const/4 p3, 0x0

    .line 288
    :cond_14
    invoke-virtual {p1, p0, p3, v0, v3}, Lׅ/rm1;->g(Landroid/view/ViewGroup;IZLׅ/bx;)Z

    .line 289
    .line 290
    .line 291
    invoke-virtual {v2}, Lׅ/hm;->B()V

    .line 292
    .line 293
    .line 294
    :goto_8
    iget-boolean p1, p0, Lׅ/ze;->V:Z

    .line 295
    .line 296
    const p2, 0x7fffffff

    .line 297
    .line 298
    .line 299
    if-eqz p1, :cond_1a

    .line 300
    .line 301
    invoke-virtual {p0}, Landroid/view/View;->getRootView()Landroid/view/View;

    .line 302
    .line 303
    .line 304
    move-result-object p1

    .line 305
    invoke-virtual {p0}, Lׅ/ze;->w1()Lׅ/f30;

    .line 306
    .line 307
    .line 308
    move-result-object p3

    .line 309
    if-eqz p3, :cond_19

    .line 310
    .line 311
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 312
    .line 313
    .line 314
    move-result-object p3

    .line 315
    instance-of p4, p3, Landroid/view/WindowManager$LayoutParams;

    .line 316
    .line 317
    if-eqz p4, :cond_15

    .line 318
    .line 319
    check-cast p3, Landroid/view/WindowManager$LayoutParams;

    .line 320
    .line 321
    iget p3, p3, Landroid/view/WindowManager$LayoutParams;->softInputMode:I

    .line 322
    .line 323
    and-int/lit16 p3, p3, 0xf0

    .line 324
    .line 325
    const/16 p4, 0x10

    .line 326
    .line 327
    if-ne p3, p4, :cond_15

    .line 328
    .line 329
    goto :goto_a

    .line 330
    :cond_15
    const/high16 p3, -0x80000000

    .line 331
    .line 332
    iput p3, p0, Lcom/maxmpz/widget/base/FastLayout;->j:I

    .line 333
    .line 334
    sget p3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 335
    .line 336
    const/16 p4, 0x1e

    .line 337
    .line 338
    if-lt p3, p4, :cond_17

    .line 339
    .line 340
    invoke-virtual {p1}, Landroid/view/View;->getRootWindowInsets()Landroid/view/WindowInsets;

    .line 341
    .line 342
    .line 343
    move-result-object p7

    .line 344
    if-eqz p7, :cond_16

    .line 345
    .line 346
    invoke-static {p1, p7}, Lׅ/xe;->В(Landroid/view/View;Landroid/view/WindowInsets;)I

    .line 347
    .line 348
    .line 349
    move-result p1

    .line 350
    goto :goto_9

    .line 351
    :cond_16
    const p1, 0x7fffffff

    .line 352
    .line 353
    .line 354
    goto :goto_9

    .line 355
    :cond_17
    sget-object p7, Lׅ/kx1;->В:Landroid/graphics/Rect;

    .line 356
    .line 357
    invoke-virtual {p1, p7}, Landroid/view/View;->getWindowVisibleDisplayFrame(Landroid/graphics/Rect;)V

    .line 358
    .line 359
    .line 360
    sget-object v1, Lׅ/kx1;->х:[I

    .line 361
    .line 362
    invoke-virtual {p1, v1}, Landroid/view/View;->getLocationInWindow([I)V

    .line 363
    .line 364
    .line 365
    aget v2, v1, v0

    .line 366
    .line 367
    invoke-virtual {p1, v1}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 368
    .line 369
    .line 370
    iget p7, p7, Landroid/graphics/Rect;->bottom:I

    .line 371
    .line 372
    aget v1, v1, v0

    .line 373
    .line 374
    sub-int/2addr v1, v2

    .line 375
    sub-int/2addr p7, v1

    .line 376
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 377
    .line 378
    .line 379
    move-result p1

    .line 380
    sub-int/2addr p1, p7

    .line 381
    iget v1, p0, Lׅ/ze;->a0:I

    .line 382
    .line 383
    if-lt p1, v1, :cond_16

    .line 384
    .line 385
    move p1, p7

    .line 386
    :goto_9
    invoke-virtual {p0, p1}, Lׅ/ze;->u1(I)V

    .line 387
    .line 388
    .line 389
    if-lt p3, p4, :cond_1a

    .line 390
    .line 391
    iget-boolean p1, p0, Lׅ/ze;->c0:Z

    .line 392
    .line 393
    if-nez p1, :cond_1a

    .line 394
    .line 395
    iget-object p1, p0, Lׅ/ze;->d0:Lׅ/xe;

    .line 396
    .line 397
    if-nez p1, :cond_18

    .line 398
    .line 399
    new-instance p1, Lׅ/xe;

    .line 400
    .line 401
    invoke-direct {p1, p0}, Lׅ/xe;-><init>(Lׅ/ze;)V

    .line 402
    .line 403
    .line 404
    iput-object p1, p0, Lׅ/ze;->d0:Lׅ/xe;

    .line 405
    .line 406
    :cond_18
    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->setWindowInsetsAnimationCallback(Landroid/view/WindowInsetsAnimation$Callback;)V

    .line 407
    .line 408
    .line 409
    iput-boolean v0, p0, Lׅ/ze;->c0:Z

    .line 410
    .line 411
    goto :goto_b

    .line 412
    :cond_19
    :goto_a
    invoke-virtual {p0}, Lׅ/ze;->y1()V

    .line 413
    .line 414
    .line 415
    :cond_1a
    :goto_b
    iput-object p6, p0, Lׅ/ze;->L:[Ljava/lang/CharSequence;

    .line 416
    .line 417
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 418
    .line 419
    .line 420
    move-result-wide p3

    .line 421
    iput-wide p3, p0, Lׅ/ze;->M:J

    .line 422
    .line 423
    iput-boolean v4, p0, Lׅ/ze;->N:Z

    .line 424
    .line 425
    iget-object p1, p0, Lׅ/ze;->e0:Lׅ/ve;

    .line 426
    .line 427
    if-eq p5, p2, :cond_1c

    .line 428
    .line 429
    if-lez p5, :cond_1b

    .line 430
    .line 431
    goto :goto_c

    .line 432
    :cond_1b
    iget p5, p0, Lׅ/ze;->D:I

    .line 433
    .line 434
    :goto_c
    iput-boolean v4, p0, Lׅ/ze;->F:Z

    .line 435
    .line 436
    invoke-virtual {p0, p1}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 437
    .line 438
    .line 439
    int-to-long p2, p5

    .line 440
    invoke-virtual {p0, p1, p2, p3}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 441
    .line 442
    .line 443
    return-void

    .line 444
    :cond_1c
    invoke-virtual {p0, p1}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 445
    .line 446
    .line 447
    return-void
.end method

.method public final I0(Lׅ/nm1;IZ)V
    .locals 0

    .line 1
    return-void
.end method

.method public final J0(Landroid/view/View;)I
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const v0, 0x7f0d02e7

    .line 6
    .line 7
    .line 8
    if-ne p1, v0, :cond_0

    .line 9
    .line 10
    const/4 p1, 0x1

    .line 11
    iput-boolean p1, p0, Lׅ/ze;->N:Z

    .line 12
    .line 13
    invoke-virtual {p0}, Lׅ/ze;->v1()V

    .line 14
    .line 15
    .line 16
    :cond_0
    const/4 p1, 0x2

    .line 17
    return p1
.end method

.method public final Q(Lׅ/nm1;ZII)V
    .locals 0

    .line 1
    iget-boolean p1, p0, Lׅ/ze;->I:Z

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    iput-boolean p1, p0, Lׅ/ze;->I:Z

    .line 7
    .line 8
    iget-object p1, p0, Lׅ/ze;->g0:Lׅ/ve;

    .line 9
    .line 10
    invoke-virtual {p0, p1}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public final l(Landroid/view/View;)I
    .locals 0

    .line 1
    const/4 p1, 0x2

    .line 2
    return p1
.end method

.method public onAttachedToWindow()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lׅ/ze;->t:Lׅ/hm;

    .line 5
    .line 6
    invoke-virtual {v0, p0}, Lׅ/hm;->onViewAttachedToWindow(Landroid/view/View;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const v1, 0x7f0d015d

    .line 14
    .line 15
    .line 16
    invoke-static {v0, v1}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iput-object v0, p0, Lׅ/ze;->u:Lcom/maxmpz/widget/MsgBus;

    .line 21
    .line 22
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 10

    .line 1
    iget v3, p0, Lׅ/ze;->J:I

    .line 2
    .line 3
    if-ne p2, v3, :cond_e

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Lcom/maxmpz/utils/AUtils;->Н(Landroid/content/Context;)Landroid/app/Activity;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 14
    .line 15
    .line 16
    move-result-object v4

    .line 17
    invoke-virtual {v4}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 18
    .line 19
    .line 20
    move-result-object v4

    .line 21
    check-cast v4, Lcom/maxmpz/widget/StateBus;

    .line 22
    .line 23
    const v5, 0x7f0d030b

    .line 24
    .line 25
    .line 26
    invoke-interface {v4, v5}, Lcom/maxmpz/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v5

    .line 30
    check-cast v5, Landroid/app/Activity;

    .line 31
    .line 32
    if-eq v3, v5, :cond_0

    .line 33
    .line 34
    const v6, 0x7f0d03ec

    .line 35
    .line 36
    .line 37
    invoke-interface {v4, v6}, Lcom/maxmpz/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v4

    .line 41
    check-cast v4, Landroid/app/Activity;

    .line 42
    .line 43
    if-eqz v4, :cond_0

    .line 44
    .line 45
    move-object v5, v4

    .line 46
    :cond_0
    const/4 v4, 0x2

    .line 47
    const/4 v6, 0x0

    .line 48
    const/4 v7, 0x0

    .line 49
    const/4 v8, 0x1

    .line 50
    if-ne v3, v5, :cond_6

    .line 51
    .line 52
    instance-of v3, p5, [I

    .line 53
    .line 54
    if-eqz v3, :cond_2

    .line 55
    .line 56
    move-object v2, p5

    .line 57
    check-cast v2, [I

    .line 58
    .line 59
    array-length v3, v2

    .line 60
    new-array v3, v3, [Ljava/lang/CharSequence;

    .line 61
    .line 62
    const/4 v5, 0x0

    .line 63
    :goto_0
    array-length v9, v2

    .line 64
    if-ge v5, v9, :cond_1

    .line 65
    .line 66
    aget v9, v2, v5

    .line 67
    .line 68
    invoke-virtual {v0, v9}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v9

    .line 72
    aput-object v9, v3, v5

    .line 73
    .line 74
    add-int/lit8 v5, v5, 0x1

    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_1
    move-object v2, v3

    .line 78
    goto :goto_1

    .line 79
    :cond_2
    move-object v2, p5

    .line 80
    :goto_1
    instance-of v0, v2, Ljava/lang/CharSequence;

    .line 81
    .line 82
    const/4 v3, 0x1

    .line 83
    const/4 v8, 0x0

    .line 84
    if-eqz v0, :cond_3

    .line 85
    .line 86
    check-cast v2, Ljava/lang/CharSequence;

    .line 87
    .line 88
    const/4 v0, 0x0

    .line 89
    new-array v7, v4, [Ljava/lang/CharSequence;

    .line 90
    .line 91
    aput-object v2, v7, v0

    .line 92
    .line 93
    const/4 v5, 0x0

    .line 94
    aput-object v5, v7, v3

    .line 95
    .line 96
    const/4 v3, 0x0

    .line 97
    move-object v1, p0

    .line 98
    move v6, p4

    .line 99
    move-object v4, v2

    .line 100
    move v2, p3

    .line 101
    invoke-virtual/range {v1 .. v8}, Lׅ/ze;->z1(IILjava/lang/CharSequence;Ljava/lang/CharSequence;I[Ljava/lang/CharSequence;Z)V

    .line 102
    .line 103
    .line 104
    return-void

    .line 105
    :cond_3
    const/4 v0, 0x0

    .line 106
    instance-of v1, v2, [Ljava/lang/CharSequence;

    .line 107
    .line 108
    if-eqz v1, :cond_5

    .line 109
    .line 110
    move-object v7, v2

    .line 111
    check-cast v7, [Ljava/lang/CharSequence;

    .line 112
    .line 113
    array-length v1, v7

    .line 114
    if-lt v1, v3, :cond_10

    .line 115
    .line 116
    aget-object v4, v7, v0

    .line 117
    .line 118
    array-length v0, v7

    .line 119
    if-le v0, v3, :cond_4

    .line 120
    .line 121
    aget-object v6, v7, v3

    .line 122
    .line 123
    :cond_4
    move-object v5, v6

    .line 124
    const/4 v3, 0x0

    .line 125
    move-object v1, p0

    .line 126
    move v2, p3

    .line 127
    move v6, p4

    .line 128
    invoke-virtual/range {v1 .. v8}, Lׅ/ze;->z1(IILjava/lang/CharSequence;Ljava/lang/CharSequence;I[Ljava/lang/CharSequence;Z)V

    .line 129
    .line 130
    .line 131
    return-void

    .line 132
    :cond_5
    instance-of v0, v2, Lׅ/n12;

    .line 133
    .line 134
    if-eqz v0, :cond_10

    .line 135
    .line 136
    check-cast v2, Lׅ/n12;

    .line 137
    .line 138
    iget-object v4, v2, Lׅ/n12;->В:Ljava/lang/String;

    .line 139
    .line 140
    iget-object v5, v2, Lׅ/n12;->B:Ljava/lang/String;

    .line 141
    .line 142
    const/4 v7, 0x0

    .line 143
    const/4 v8, 0x1

    .line 144
    const/4 v3, 0x0

    .line 145
    move-object v1, p0

    .line 146
    move v2, p3

    .line 147
    move v6, p4

    .line 148
    invoke-virtual/range {v1 .. v8}, Lׅ/ze;->z1(IILjava/lang/CharSequence;Ljava/lang/CharSequence;I[Ljava/lang/CharSequence;Z)V

    .line 149
    .line 150
    .line 151
    return-void

    .line 152
    :cond_6
    const/4 v0, 0x0

    .line 153
    const/4 v3, 0x1

    .line 154
    new-instance v7, Ljava/lang/StringBuilder;

    .line 155
    .line 156
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 157
    .line 158
    .line 159
    instance-of v8, p5, Ljava/lang/CharSequence;

    .line 160
    .line 161
    if-eqz v8, :cond_7

    .line 162
    .line 163
    invoke-virtual {p5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v2

    .line 167
    invoke-static {v2}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 168
    .line 169
    .line 170
    move-result v4

    .line 171
    if-nez v4, :cond_a

    .line 172
    .line 173
    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 174
    .line 175
    .line 176
    goto :goto_2

    .line 177
    :cond_7
    instance-of v8, p5, [Ljava/lang/CharSequence;

    .line 178
    .line 179
    if-eqz v8, :cond_a

    .line 180
    .line 181
    move-object v2, p5

    .line 182
    check-cast v2, [Ljava/lang/CharSequence;

    .line 183
    .line 184
    array-length v8, v2

    .line 185
    if-lt v8, v3, :cond_8

    .line 186
    .line 187
    aget-object v8, v2, v0

    .line 188
    .line 189
    invoke-static {v8}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 190
    .line 191
    .line 192
    move-result v8

    .line 193
    if-nez v8, :cond_8

    .line 194
    .line 195
    aget-object v8, v2, v0

    .line 196
    .line 197
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/StringBuilder;

    .line 198
    .line 199
    .line 200
    :cond_8
    array-length v8, v2

    .line 201
    if-lt v8, v4, :cond_a

    .line 202
    .line 203
    aget-object v4, v2, v3

    .line 204
    .line 205
    invoke-static {v4}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 206
    .line 207
    .line 208
    move-result v4

    .line 209
    if-nez v4, :cond_a

    .line 210
    .line 211
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->length()I

    .line 212
    .line 213
    .line 214
    move-result v4

    .line 215
    if-lez v4, :cond_9

    .line 216
    .line 217
    const-string v4, "\n"

    .line 218
    .line 219
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 220
    .line 221
    .line 222
    :cond_9
    aget-object v2, v2, v3

    .line 223
    .line 224
    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/StringBuilder;

    .line 225
    .line 226
    .line 227
    :cond_a
    :goto_2
    iget-boolean v2, p0, Lׅ/ze;->S:Z

    .line 228
    .line 229
    const-string v4, ""

    .line 230
    .line 231
    const-string v8, "ToastFrameLayout"

    .line 232
    .line 233
    if-nez v2, :cond_d

    .line 234
    .line 235
    if-eqz v5, :cond_d

    .line 236
    .line 237
    invoke-static {v7}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 238
    .line 239
    .line 240
    move-result v2

    .line 241
    if-nez v2, :cond_10

    .line 242
    .line 243
    :try_start_0
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 244
    .line 245
    .line 246
    move-result-object v2

    .line 247
    invoke-static {v7}, Lcom/maxmpz/utils/TUtils;->А(Ljava/lang/CharSequence;)Z

    .line 248
    .line 249
    .line 250
    move-result v9

    .line 251
    if-eqz v9, :cond_b

    .line 252
    .line 253
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 254
    .line 255
    .line 256
    move-result-object v9

    .line 257
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 258
    .line 259
    .line 260
    move-result-object v7

    .line 261
    invoke-static {v9, v7, v0, v6, v6}, Lׅ/s21;->О(Landroid/content/Context;Ljava/lang/String;ILׅ/hc1;Landroid/text/SpannableStringBuilder;)Landroid/text/SpannableStringBuilder;

    .line 262
    .line 263
    .line 264
    move-result-object v6

    .line 265
    if-eqz v6, :cond_b

    .line 266
    .line 267
    invoke-virtual {v6}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 268
    .line 269
    .line 270
    move-result-object v2

    .line 271
    goto :goto_3

    .line 272
    :catchall_0
    move-exception v0

    .line 273
    goto :goto_5

    .line 274
    :cond_b
    :goto_3
    const/16 v6, 0x7d0

    .line 275
    .line 276
    if-lt p4, v6, :cond_c

    .line 277
    .line 278
    const/4 v7, 0x1

    .line 279
    goto :goto_4

    .line 280
    :cond_c
    const/4 v7, 0x0

    .line 281
    :goto_4
    invoke-static {v5, v2, v7}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 282
    .line 283
    .line 284
    move-result-object v0

    .line 285
    invoke-virtual {v0}, Landroid/widget/Toast;->show()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 286
    .line 287
    .line 288
    return-void

    .line 289
    :goto_5
    invoke-static {v8, v4, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 290
    .line 291
    .line 292
    return-void

    .line 293
    :cond_d
    new-instance v0, Ljava/lang/StringBuilder;

    .line 294
    .line 295
    const-string v2, "FAILED to show toast="

    .line 296
    .line 297
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 298
    .line 299
    .line 300
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 301
    .line 302
    .line 303
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 304
    .line 305
    .line 306
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 307
    .line 308
    .line 309
    move-result-object v0

    .line 310
    invoke-static {v8, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 311
    .line 312
    .line 313
    return-void

    .line 314
    :cond_e
    const v3, 0x7f0d0433

    .line 315
    .line 316
    .line 317
    if-ne p2, v3, :cond_10

    .line 318
    .line 319
    iget-object v0, p0, Lׅ/ze;->t:Lׅ/hm;

    .line 320
    .line 321
    invoke-virtual {v0}, Lׅ/hm;->А()Z

    .line 322
    .line 323
    .line 324
    move-result v0

    .line 325
    if-nez v0, :cond_10

    .line 326
    .line 327
    instance-of v0, p5, [Ljava/lang/CharSequence;

    .line 328
    .line 329
    if-eqz v0, :cond_10

    .line 330
    .line 331
    iget-object v0, p0, Lׅ/ze;->L:[Ljava/lang/CharSequence;

    .line 332
    .line 333
    move-object v2, p5

    .line 334
    check-cast v2, [Ljava/lang/CharSequence;

    .line 335
    .line 336
    invoke-static {v0, v2}, Ljava/util/Arrays;->equals([Ljava/lang/Object;[Ljava/lang/Object;)Z

    .line 337
    .line 338
    .line 339
    move-result v0

    .line 340
    if-nez v0, :cond_f

    .line 341
    .line 342
    goto :goto_6

    .line 343
    :cond_f
    invoke-virtual {p0}, Lׅ/ze;->v1()V

    .line 344
    .line 345
    .line 346
    :cond_10
    :goto_6
    return-void
.end method

.method public onDetachedFromWindow()V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ze;->t:Lׅ/hm;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/ze;->u:Lcom/maxmpz/widget/MsgBus;

    .line 7
    .line 8
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-object v0, p0, Lׅ/ze;->L:[Ljava/lang/CharSequence;

    .line 13
    .line 14
    iget-object v0, p0, Lׅ/ze;->e0:Lׅ/ve;

    .line 15
    .line 16
    invoke-virtual {p0, v0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lׅ/ze;->g0:Lׅ/ve;

    .line 20
    .line 21
    invoke-virtual {p0, v0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0}, Lׅ/ze;->y1()V

    .line 25
    .line 26
    .line 27
    invoke-super {p0}, Lcom/maxmpz/widget/base/FastLayout;->onDetachedFromWindow()V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final onFinishInflate()V
    .locals 7

    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->onFinishInflate()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    const/4 v1, 0x0

    .line 9
    :goto_0
    if-ge v1, v0, :cond_4

    .line 10
    .line 11
    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-virtual {v2}, Landroid/view/View;->getId()I

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    const v4, 0x7f0d01e1

    .line 20
    .line 21
    .line 22
    if-ne v3, v4, :cond_0

    .line 23
    .line 24
    check-cast v2, Lcom/maxmpz/widget/base/FastTextView;

    .line 25
    .line 26
    iput-object v2, p0, Lׅ/ze;->v:Lcom/maxmpz/widget/base/FastTextView;

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_0
    const v4, 0x7f0d001d

    .line 30
    .line 31
    .line 32
    if-ne v3, v4, :cond_1

    .line 33
    .line 34
    iput-object v2, p0, Lׅ/ze;->w:Landroid/view/View;

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_1
    const v5, 0x7f0d001e

    .line 38
    .line 39
    .line 40
    if-ne v3, v5, :cond_2

    .line 41
    .line 42
    iput-object v2, p0, Lׅ/ze;->z:Landroid/view/View;

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_2
    const v6, 0x7f0d021d

    .line 46
    .line 47
    .line 48
    if-ne v3, v6, :cond_3

    .line 49
    .line 50
    check-cast v2, Lcom/maxmpz/widget/base/FastLayout;

    .line 51
    .line 52
    invoke-virtual {v2, v4}, Lcom/maxmpz/widget/base/FastLayout;->j1(I)Landroid/view/View;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    iput-object v3, p0, Lׅ/ze;->w:Landroid/view/View;

    .line 57
    .line 58
    invoke-virtual {v2, v5}, Lcom/maxmpz/widget/base/FastLayout;->j1(I)Landroid/view/View;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    iput-object v2, p0, Lׅ/ze;->z:Landroid/view/View;

    .line 63
    .line 64
    :cond_3
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_4
    return-void
.end method

.method public final onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ze;->t:Lׅ/hm;

    .line 2
    .line 3
    invoke-virtual {v0, p0, p1}, Lׅ/hm;->onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    return p1
.end method

.method public final requestLayout()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lׅ/ze;->E:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-super {p0}, Lcom/maxmpz/widget/base/FastLayout;->requestLayout()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final u1(I)V
    .locals 6

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Landroid/view/View;

    .line 6
    .line 7
    invoke-virtual {v0}, Landroid/view/View;->getTranslationY()F

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    instance-of v3, v2, Lׅ/dm1;

    .line 16
    .line 17
    const/4 v4, 0x0

    .line 18
    if-eqz v3, :cond_0

    .line 19
    .line 20
    check-cast v2, Lׅ/dm1;

    .line 21
    .line 22
    check-cast v2, Lcom/maxmpz/widget/base/SceneFastLayout;

    .line 23
    .line 24
    iget-object v2, v2, Lcom/maxmpz/widget/base/SceneFastLayout;->u:Lׅ/rm1;

    .line 25
    .line 26
    iget v2, v2, Lׅ/rm1;->B:I

    .line 27
    .line 28
    if-nez v2, :cond_1

    .line 29
    .line 30
    :cond_0
    cmpl-float v2, v1, v4

    .line 31
    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    iget v2, p0, Lׅ/ze;->b0:F

    .line 35
    .line 36
    cmpl-float v2, v1, v2

    .line 37
    .line 38
    if-eqz v2, :cond_2

    .line 39
    .line 40
    :cond_1
    iput v4, p0, Lׅ/ze;->b0:F

    .line 41
    .line 42
    return-void

    .line 43
    :cond_2
    const v2, 0x7fffffff

    .line 44
    .line 45
    .line 46
    if-eq p1, v2, :cond_3

    .line 47
    .line 48
    invoke-virtual {p0}, Lׅ/ze;->w1()Lׅ/f30;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    goto :goto_0

    .line 53
    :cond_3
    const/4 v2, 0x0

    .line 54
    :goto_0
    if-eqz v2, :cond_4

    .line 55
    .line 56
    invoke-virtual {p0}, Lcom/maxmpz/widget/base/FastLayout;->f1()Z

    .line 57
    .line 58
    .line 59
    sget-object v3, Lׅ/kx1;->х:[I

    .line 60
    .line 61
    invoke-virtual {v0, v3}, Landroid/view/View;->getLocationInWindow([I)V

    .line 62
    .line 63
    .line 64
    const/4 v5, 0x1

    .line 65
    aget v3, v3, v5

    .line 66
    .line 67
    int-to-float v3, v3

    .line 68
    sub-float/2addr v3, v1

    .line 69
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 70
    .line 71
    .line 72
    move-result v5

    .line 73
    int-to-float v5, v5

    .line 74
    add-float/2addr v3, v5

    .line 75
    invoke-virtual {v0}, Landroid/view/View;->getPaddingBottom()I

    .line 76
    .line 77
    .line 78
    move-result v5

    .line 79
    int-to-float v5, v5

    .line 80
    sub-float/2addr v3, v5

    .line 81
    iget v5, p0, Lcom/maxmpz/widget/base/FastLayout;->m:I

    .line 82
    .line 83
    int-to-float v5, v5

    .line 84
    sub-float/2addr v3, v5

    .line 85
    iget v2, v2, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 86
    .line 87
    invoke-virtual {p0, v2}, Lcom/maxmpz/widget/base/FastLayout;->p1(I)I

    .line 88
    .line 89
    .line 90
    move-result v2

    .line 91
    int-to-float v2, v2

    .line 92
    sub-float/2addr v3, v2

    .line 93
    iget v2, p0, Lcom/maxmpz/widget/base/FastLayout;->k:I

    .line 94
    .line 95
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredHeight()I

    .line 96
    .line 97
    .line 98
    move-result v5

    .line 99
    add-int/2addr v5, v2

    .line 100
    int-to-float v2, v5

    .line 101
    sub-float/2addr v2, v3

    .line 102
    iget v5, p0, Lׅ/ze;->W:I

    .line 103
    .line 104
    sub-int/2addr p1, v5

    .line 105
    int-to-float p1, p1

    .line 106
    sub-float/2addr p1, v3

    .line 107
    invoke-static {v2, p1}, Ljava/lang/Math;->max(FF)F

    .line 108
    .line 109
    .line 110
    move-result p1

    .line 111
    invoke-static {v4, p1}, Ljava/lang/Math;->min(FF)F

    .line 112
    .line 113
    .line 114
    move-result v4

    .line 115
    :cond_4
    cmpl-float p1, v4, v1

    .line 116
    .line 117
    if-eqz p1, :cond_5

    .line 118
    .line 119
    invoke-virtual {v0, v4}, Landroid/view/View;->setTranslationY(F)V

    .line 120
    .line 121
    .line 122
    :cond_5
    iput v4, p0, Lׅ/ze;->b0:F

    .line 123
    .line 124
    return-void
.end method

.method public final v1()V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/ze;->e0:Lׅ/ve;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lׅ/ze;->F:Z

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    iput v1, p0, Lׅ/ze;->R:I

    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-static {v2}, Lcom/maxmpz/utils/AUtils;->Н(Landroid/content/Context;)Landroid/app/Activity;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    if-eqz v2, :cond_0

    .line 21
    .line 22
    instance-of v3, v2, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;

    .line 23
    .line 24
    if-eqz v3, :cond_1

    .line 25
    .line 26
    check-cast v2, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;

    .line 27
    .line 28
    invoke-virtual {v2}, Lcom/maxmpz/widget/app/BasePowerWidgetActivity;->isActivityStarted()Z

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    if-eqz v2, :cond_0

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    const/4 v0, 0x0

    .line 36
    :cond_1
    :goto_0
    iget-object v2, p0, Lׅ/ze;->t:Lׅ/hm;

    .line 37
    .line 38
    invoke-virtual {v2, v1, v0}, Lׅ/hm;->d(ZZ)V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public final w1()Lׅ/f30;
    .locals 3

    .line 1
    iget-boolean v0, p0, Lׅ/ze;->G:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const v0, 0x7f0d021a

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const v0, 0x7f0d021b

    .line 10
    .line 11
    .line 12
    :goto_0
    invoke-virtual {p0, v0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    instance-of v1, v0, Lׅ/nm1;

    .line 17
    .line 18
    if-eqz v1, :cond_1

    .line 19
    .line 20
    check-cast v0, Lׅ/nm1;

    .line 21
    .line 22
    iget-object v0, v0, Lׅ/nm1;->p:Landroid/view/ViewGroup$LayoutParams;

    .line 23
    .line 24
    instance-of v1, v0, Lׅ/f30;

    .line 25
    .line 26
    if-eqz v1, :cond_1

    .line 27
    .line 28
    check-cast v0, Lׅ/f30;

    .line 29
    .line 30
    iget v1, v0, Lׅ/f30;->х:I

    .line 31
    .line 32
    const/4 v2, -0x2

    .line 33
    if-ne v1, v2, :cond_1

    .line 34
    .line 35
    return-object v0

    .line 36
    :cond_1
    const/4 v0, 0x0

    .line 37
    return-object v0
.end method

.method public final x1()V
    .locals 13

    .line 1
    iget-object v0, p0, Lׅ/ze;->T:Lׅ/bx;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    :goto_0
    move-object v5, p0

    .line 6
    goto :goto_2

    .line 7
    :cond_0
    iget v1, v0, Lׅ/bx;->A:I

    .line 8
    .line 9
    if-nez v1, :cond_1

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_1
    const/4 v1, 0x0

    .line 13
    invoke-virtual {v0, v1}, Lׅ/bx;->х(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    check-cast v2, Lׅ/ye;

    .line 18
    .line 19
    iget v0, v0, Lׅ/bx;->A:I

    .line 20
    .line 21
    if-lez v0, :cond_2

    .line 22
    .line 23
    const/4 v0, 0x1

    .line 24
    goto :goto_1

    .line 25
    :cond_2
    const/4 v0, 0x0

    .line 26
    :goto_1
    iget v3, v2, Lׅ/ye;->х:I

    .line 27
    .line 28
    iget v4, p0, Lׅ/ze;->Q:I

    .line 29
    .line 30
    if-lez v4, :cond_3

    .line 31
    .line 32
    if-eqz v0, :cond_3

    .line 33
    .line 34
    invoke-static {v4, v3}, Ljava/lang/Math;->min(II)I

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    :cond_3
    move v10, v3

    .line 39
    iget v6, v2, Lׅ/ye;->В:I

    .line 40
    .line 41
    iget v7, v2, Lׅ/ye;->B:I

    .line 42
    .line 43
    iget-object v8, v2, Lׅ/ye;->А:Ljava/lang/CharSequence;

    .line 44
    .line 45
    iget-object v9, v2, Lׅ/ye;->A:Ljava/lang/CharSequence;

    .line 46
    .line 47
    iget-object v2, v2, Lׅ/ye;->Х:[Ljava/lang/CharSequence;

    .line 48
    .line 49
    move-object v11, v2

    .line 50
    check-cast v11, [Ljava/lang/CharSequence;

    .line 51
    .line 52
    const/4 v12, 0x0

    .line 53
    move-object v5, p0

    .line 54
    invoke-virtual/range {v5 .. v12}, Lׅ/ze;->A1(IILjava/lang/CharSequence;Ljava/lang/CharSequence;I[Ljava/lang/CharSequence;Z)V

    .line 55
    .line 56
    .line 57
    if-eqz v0, :cond_4

    .line 58
    .line 59
    if-lez v4, :cond_4

    .line 60
    .line 61
    iput-boolean v1, v5, Lׅ/ze;->F:Z

    .line 62
    .line 63
    iget-object v0, v5, Lׅ/ze;->e0:Lׅ/ve;

    .line 64
    .line 65
    invoke-virtual {p0, v0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 66
    .line 67
    .line 68
    int-to-long v1, v4

    .line 69
    invoke-virtual {p0, v0, v1, v2}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 70
    .line 71
    .line 72
    :cond_4
    :goto_2
    return-void
.end method

.method public final y1()V
    .locals 4

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1e

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    iget-boolean v0, p0, Lׅ/ze;->c0:Z

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-boolean v0, p0, Lׅ/ze;->c0:Z

    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->setWindowInsetsAnimationCallback(Landroid/view/WindowInsetsAnimation$Callback;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    iget v0, p0, Lׅ/ze;->b0:F

    .line 19
    .line 20
    const/4 v1, 0x0

    .line 21
    iput v1, p0, Lׅ/ze;->b0:F

    .line 22
    .line 23
    cmpl-float v2, v0, v1

    .line 24
    .line 25
    if-eqz v2, :cond_1

    .line 26
    .line 27
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    instance-of v3, v2, Landroid/view/View;

    .line 32
    .line 33
    if-eqz v3, :cond_1

    .line 34
    .line 35
    check-cast v2, Landroid/view/View;

    .line 36
    .line 37
    invoke-virtual {v2}, Landroid/view/View;->getTranslationY()F

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    cmpl-float v0, v3, v0

    .line 42
    .line 43
    if-nez v0, :cond_1

    .line 44
    .line 45
    invoke-virtual {v2, v1}, Landroid/view/View;->setTranslationY(F)V

    .line 46
    .line 47
    .line 48
    :cond_1
    return-void
.end method

.method public final z1(IILjava/lang/CharSequence;Ljava/lang/CharSequence;I[Ljava/lang/CharSequence;Z)V
    .locals 10

    .line 1
    move-object/from16 v0, p6

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    const/4 v6, 0x2

    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    array-length v7, v0

    .line 9
    if-eq v7, v6, :cond_0

    .line 10
    .line 11
    goto :goto_1

    .line 12
    :cond_0
    :goto_0
    move-object v6, v0

    .line 13
    goto :goto_2

    .line 14
    :cond_1
    :goto_1
    new-array v0, v6, [Ljava/lang/CharSequence;

    .line 15
    .line 16
    aput-object p3, v0, v1

    .line 17
    .line 18
    aput-object p4, v0, v2

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :goto_2
    iget v0, p0, Lׅ/ze;->Q:I

    .line 22
    .line 23
    if-ltz v0, :cond_2

    .line 24
    .line 25
    iget-object v7, p0, Lׅ/ze;->t:Lׅ/hm;

    .line 26
    .line 27
    invoke-virtual {v7}, Lׅ/hm;->А()Z

    .line 28
    .line 29
    .line 30
    move-result v8

    .line 31
    iget-object v9, p0, Lׅ/ze;->T:Lׅ/bx;

    .line 32
    .line 33
    if-eqz v8, :cond_3

    .line 34
    .line 35
    if-eqz v9, :cond_2

    .line 36
    .line 37
    iget v8, v9, Lׅ/bx;->A:I

    .line 38
    .line 39
    if-nez v8, :cond_3

    .line 40
    .line 41
    :cond_2
    move-object v0, p0

    .line 42
    move v1, p1

    .line 43
    move v2, p2

    .line 44
    move-object v3, p3

    .line 45
    move-object v4, p4

    .line 46
    move v5, p5

    .line 47
    move/from16 v7, p7

    .line 48
    .line 49
    goto/16 :goto_5

    .line 50
    .line 51
    :cond_3
    if-nez v0, :cond_5

    .line 52
    .line 53
    if-nez v9, :cond_4

    .line 54
    .line 55
    goto :goto_4

    .line 56
    :cond_4
    new-instance v0, Lׅ/ye;

    .line 57
    .line 58
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 59
    .line 60
    .line 61
    iput p1, v0, Lׅ/ye;->В:I

    .line 62
    .line 63
    iput p2, v0, Lׅ/ye;->B:I

    .line 64
    .line 65
    iput-object p3, v0, Lׅ/ye;->А:Ljava/lang/CharSequence;

    .line 66
    .line 67
    iput-object p4, v0, Lׅ/ye;->A:Ljava/lang/CharSequence;

    .line 68
    .line 69
    iput p5, v0, Lׅ/ye;->х:I

    .line 70
    .line 71
    iput-object v6, v0, Lׅ/ye;->Х:[Ljava/lang/CharSequence;

    .line 72
    .line 73
    invoke-virtual {v9, v0}, Lׅ/bx;->B(Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    return-void

    .line 77
    :cond_5
    if-nez v9, :cond_6

    .line 78
    .line 79
    goto :goto_4

    .line 80
    :cond_6
    if-nez v9, :cond_7

    .line 81
    .line 82
    goto :goto_3

    .line 83
    :cond_7
    new-instance v8, Lׅ/ye;

    .line 84
    .line 85
    invoke-direct {v8}, Ljava/lang/Object;-><init>()V

    .line 86
    .line 87
    .line 88
    iput p1, v8, Lׅ/ye;->В:I

    .line 89
    .line 90
    iput p2, v8, Lׅ/ye;->B:I

    .line 91
    .line 92
    iput-object p3, v8, Lׅ/ye;->А:Ljava/lang/CharSequence;

    .line 93
    .line 94
    iput-object p4, v8, Lׅ/ye;->A:Ljava/lang/CharSequence;

    .line 95
    .line 96
    iput p5, v8, Lׅ/ye;->х:I

    .line 97
    .line 98
    iput-object v6, v8, Lׅ/ye;->Х:[Ljava/lang/CharSequence;

    .line 99
    .line 100
    invoke-virtual {v9, v8}, Lׅ/bx;->B(Ljava/lang/Object;)V

    .line 101
    .line 102
    .line 103
    :goto_3
    iget p1, v9, Lׅ/bx;->A:I

    .line 104
    .line 105
    if-ne p1, v2, :cond_8

    .line 106
    .line 107
    invoke-virtual {v7}, Lׅ/hm;->А()Z

    .line 108
    .line 109
    .line 110
    move-result p1

    .line 111
    if-nez p1, :cond_8

    .line 112
    .line 113
    iget-object p1, p0, Lׅ/ze;->L:[Ljava/lang/CharSequence;

    .line 114
    .line 115
    invoke-static {p1, v6}, Ljava/util/Arrays;->equals([Ljava/lang/Object;[Ljava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    move-result p1

    .line 119
    if-eqz p1, :cond_8

    .line 120
    .line 121
    invoke-virtual {p0}, Lׅ/ze;->x1()V

    .line 122
    .line 123
    .line 124
    return-void

    .line 125
    :cond_8
    iget p1, p0, Lׅ/ze;->R:I

    .line 126
    .line 127
    const p2, 0x7fffffff

    .line 128
    .line 129
    .line 130
    if-eq p1, p2, :cond_a

    .line 131
    .line 132
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 133
    .line 134
    .line 135
    move-result-wide p1

    .line 136
    iget-wide v2, p0, Lׅ/ze;->M:J

    .line 137
    .line 138
    sub-long/2addr p1, v2

    .line 139
    int-to-long v2, v0

    .line 140
    sub-long/2addr v2, p1

    .line 141
    long-to-int p1, v2

    .line 142
    invoke-virtual {v7}, Lׅ/hm;->А()Z

    .line 143
    .line 144
    .line 145
    move-result p2

    .line 146
    if-nez p2, :cond_9

    .line 147
    .line 148
    if-lez p1, :cond_9

    .line 149
    .line 150
    iput-boolean v1, p0, Lׅ/ze;->F:Z

    .line 151
    .line 152
    iget-object p2, p0, Lׅ/ze;->e0:Lׅ/ve;

    .line 153
    .line 154
    invoke-virtual {p0, p2}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 155
    .line 156
    .line 157
    int-to-long v0, p1

    .line 158
    invoke-virtual {p0, p2, v0, v1}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 159
    .line 160
    .line 161
    return-void

    .line 162
    :cond_9
    invoke-virtual {p0}, Lׅ/ze;->v1()V

    .line 163
    .line 164
    .line 165
    :cond_a
    :goto_4
    return-void

    .line 166
    :goto_5
    invoke-virtual/range {v0 .. v7}, Lׅ/ze;->A1(IILjava/lang/CharSequence;Ljava/lang/CharSequence;I[Ljava/lang/CharSequence;Z)V

    .line 167
    .line 168
    .line 169
    return-void
.end method
