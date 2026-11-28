.class public Lcom/google/android/material/button/MaterialButton;
.super Lׅ/f6;
.source "_"

# interfaces
.implements Landroid/widget/Checkable;
.implements Lׅ/wu1;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/android/material/button/MaterialButton$SavedState;
    }
.end annotation


# static fields
.field public static final c:[I

.field public static final с:[I


# instance fields
.field public C:Z

.field public H:Lׅ/yf0;

.field public final K:Ljava/util/LinkedHashSet;

.field public O:I

.field public final P:Landroid/content/res/ColorStateList;

.field public o:Z

.field public final p:I

.field public final y:Lׅ/aq0;

.field public О:I

.field public final Р:Landroid/graphics/PorterDuff$Mode;

.field public final С:I

.field public final о:I

.field public р:Landroid/graphics/drawable/Drawable;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const v0, 0x101009f

    .line 2
    .line 3
    .line 4
    filled-new-array {v0}, [I

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    sput-object v0, Lcom/google/android/material/button/MaterialButton;->c:[I

    .line 9
    .line 10
    const v0, 0x10100a0

    .line 11
    .line 12
    .line 13
    filled-new-array {v0}, [I

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sput-object v0, Lcom/google/android/material/button/MaterialButton;->с:[I

    .line 18
    .line 19
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 9

    .line 1
    const v3, 0x7f010b2d

    .line 2
    .line 3
    .line 4
    const v6, 0x7f0e0a4c

    .line 5
    .line 6
    .line 7
    invoke-static {p1, p2, v3, v6}, Lׅ/u31;->v(Landroid/content/Context;Landroid/util/AttributeSet;II)Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-direct {p0, p1, p2, v3}, Lׅ/f6;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 12
    .line 13
    .line 14
    new-instance p1, Ljava/util/LinkedHashSet;

    .line 15
    .line 16
    invoke-direct {p1}, Ljava/util/LinkedHashSet;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lcom/google/android/material/button/MaterialButton;->K:Ljava/util/LinkedHashSet;

    .line 20
    .line 21
    const/4 p1, 0x0

    .line 22
    iput-boolean p1, p0, Lcom/google/android/material/button/MaterialButton;->o:Z

    .line 23
    .line 24
    iput-boolean p1, p0, Lcom/google/android/material/button/MaterialButton;->C:Z

    .line 25
    .line 26
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    const v4, 0x7f0e0a4c

    .line 31
    .line 32
    .line 33
    new-array v5, p1, [I

    .line 34
    .line 35
    sget-object v2, Lׅ/va1;->H:[I

    .line 36
    .line 37
    move-object v1, p2

    .line 38
    invoke-static/range {v0 .. v5}, Lׅ/uh;->T(Landroid/content/Context;Landroid/util/AttributeSet;[III[I)Landroid/content/res/TypedArray;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    const/16 v2, 0x10

    .line 43
    .line 44
    invoke-virtual {p2, v2, p1}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    iput v2, p0, Lcom/google/android/material/button/MaterialButton;->о:I

    .line 49
    .line 50
    const/16 v4, 0xd

    .line 51
    .line 52
    const/4 v5, -0x1

    .line 53
    invoke-virtual {p2, v4, v5}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 54
    .line 55
    .line 56
    move-result v4

    .line 57
    sget-object v7, Landroid/graphics/PorterDuff$Mode;->SRC_IN:Landroid/graphics/PorterDuff$Mode;

    .line 58
    .line 59
    invoke-static {v4, v7}, Lׅ/g12;->у(ILandroid/graphics/PorterDuff$Mode;)Landroid/graphics/PorterDuff$Mode;

    .line 60
    .line 61
    .line 62
    move-result-object v4

    .line 63
    iput-object v4, p0, Lcom/google/android/material/button/MaterialButton;->Р:Landroid/graphics/PorterDuff$Mode;

    .line 64
    .line 65
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 66
    .line 67
    .line 68
    move-result-object v4

    .line 69
    const/16 v8, 0xc

    .line 70
    .line 71
    invoke-static {v8, v4, p2}, Lׅ/qq0;->с(ILandroid/content/Context;Landroid/content/res/TypedArray;)Landroid/content/res/ColorStateList;

    .line 72
    .line 73
    .line 74
    move-result-object v4

    .line 75
    iput-object v4, p0, Lcom/google/android/material/button/MaterialButton;->P:Landroid/content/res/ColorStateList;

    .line 76
    .line 77
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 78
    .line 79
    .line 80
    move-result-object v4

    .line 81
    const/4 v8, 0x6

    .line 82
    invoke-static {v8, v4, p2}, Lׅ/qq0;->g(ILandroid/content/Context;Landroid/content/res/TypedArray;)Landroid/graphics/drawable/Drawable;

    .line 83
    .line 84
    .line 85
    move-result-object v4

    .line 86
    iput-object v4, p0, Lcom/google/android/material/button/MaterialButton;->р:Landroid/graphics/drawable/Drawable;

    .line 87
    .line 88
    const/16 v4, 0xf

    .line 89
    .line 90
    const/4 v8, 0x1

    .line 91
    invoke-virtual {p2, v4, v8}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 92
    .line 93
    .line 94
    move-result v4

    .line 95
    iput v4, p0, Lcom/google/android/material/button/MaterialButton;->С:I

    .line 96
    .line 97
    const/16 v4, 0x11

    .line 98
    .line 99
    invoke-virtual {p2, v4, p1}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 100
    .line 101
    .line 102
    move-result v4

    .line 103
    iput v4, p0, Lcom/google/android/material/button/MaterialButton;->p:I

    .line 104
    .line 105
    invoke-static {v0, v1, v3, v6}, Lׅ/lu1;->А(Landroid/content/Context;Landroid/util/AttributeSet;II)Lׅ/lu1;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    invoke-virtual {v0}, Lׅ/lu1;->В()Lׅ/lu1;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    new-instance v1, Lׅ/aq0;

    .line 114
    .line 115
    invoke-direct {v1, p0, v0}, Lׅ/aq0;-><init>(Lcom/google/android/material/button/MaterialButton;Lׅ/lu1;)V

    .line 116
    .line 117
    .line 118
    iput-object v1, p0, Lcom/google/android/material/button/MaterialButton;->y:Lׅ/aq0;

    .line 119
    .line 120
    invoke-virtual {p2, v8, p1}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    .line 121
    .line 122
    .line 123
    move-result v0

    .line 124
    iput v0, v1, Lׅ/aq0;->А:I

    .line 125
    .line 126
    const/4 v0, 0x2

    .line 127
    invoke-virtual {p2, v0, p1}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    .line 128
    .line 129
    .line 130
    move-result v0

    .line 131
    iput v0, v1, Lׅ/aq0;->A:I

    .line 132
    .line 133
    const/4 v0, 0x3

    .line 134
    invoke-virtual {p2, v0, p1}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    .line 135
    .line 136
    .line 137
    move-result v0

    .line 138
    iput v0, v1, Lׅ/aq0;->х:I

    .line 139
    .line 140
    const/4 v0, 0x4

    .line 141
    invoke-virtual {p2, v0, p1}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    .line 142
    .line 143
    .line 144
    move-result v0

    .line 145
    iput v0, v1, Lׅ/aq0;->Х:I

    .line 146
    .line 147
    const/16 v0, 0xe

    .line 148
    .line 149
    invoke-virtual {p2, v0}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 150
    .line 151
    .line 152
    move-result v3

    .line 153
    if-eqz v3, :cond_0

    .line 154
    .line 155
    invoke-virtual {p2, v0, v5}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 156
    .line 157
    .line 158
    move-result v0

    .line 159
    iget-object v3, v1, Lׅ/aq0;->B:Lׅ/lu1;

    .line 160
    .line 161
    int-to-float v0, v0

    .line 162
    invoke-virtual {v3}, Lׅ/lu1;->Х()Lׅ/lu1;

    .line 163
    .line 164
    .line 165
    move-result-object v3

    .line 166
    new-instance v4, Lׅ/t0;

    .line 167
    .line 168
    invoke-direct {v4, v0}, Lׅ/t0;-><init>(F)V

    .line 169
    .line 170
    .line 171
    iput-object v4, v3, Lׅ/lu1;->х:Lׅ/fq;

    .line 172
    .line 173
    new-instance v4, Lׅ/t0;

    .line 174
    .line 175
    invoke-direct {v4, v0}, Lׅ/t0;-><init>(F)V

    .line 176
    .line 177
    .line 178
    iput-object v4, v3, Lׅ/lu1;->Х:Lׅ/fq;

    .line 179
    .line 180
    new-instance v4, Lׅ/t0;

    .line 181
    .line 182
    invoke-direct {v4, v0}, Lׅ/t0;-><init>(F)V

    .line 183
    .line 184
    .line 185
    iput-object v4, v3, Lׅ/lu1;->X:Lׅ/fq;

    .line 186
    .line 187
    new-instance v4, Lׅ/t0;

    .line 188
    .line 189
    invoke-direct {v4, v0}, Lׅ/t0;-><init>(F)V

    .line 190
    .line 191
    .line 192
    iput-object v4, v3, Lׅ/lu1;->x:Lׅ/fq;

    .line 193
    .line 194
    invoke-virtual {v3}, Lׅ/lu1;->В()Lׅ/lu1;

    .line 195
    .line 196
    .line 197
    move-result-object v0

    .line 198
    invoke-virtual {v1, v0}, Lׅ/aq0;->А(Lׅ/lu1;)V

    .line 199
    .line 200
    .line 201
    :cond_0
    const/16 v0, 0xa

    .line 202
    .line 203
    invoke-virtual {p2, v0, p1}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 204
    .line 205
    .line 206
    move-result v0

    .line 207
    iput v0, v1, Lׅ/aq0;->X:I

    .line 208
    .line 209
    const/16 v0, 0x9

    .line 210
    .line 211
    invoke-virtual {p2, v0, v5}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 212
    .line 213
    .line 214
    move-result v0

    .line 215
    invoke-static {v0, v7}, Lׅ/g12;->у(ILandroid/graphics/PorterDuff$Mode;)Landroid/graphics/PorterDuff$Mode;

    .line 216
    .line 217
    .line 218
    move-result-object v0

    .line 219
    iput-object v0, v1, Lׅ/aq0;->x:Landroid/graphics/PorterDuff$Mode;

    .line 220
    .line 221
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 222
    .line 223
    .line 224
    move-result-object v0

    .line 225
    const/16 v3, 0x8

    .line 226
    .line 227
    invoke-static {v3, v0, p2}, Lׅ/qq0;->с(ILandroid/content/Context;Landroid/content/res/TypedArray;)Landroid/content/res/ColorStateList;

    .line 228
    .line 229
    .line 230
    move-result-object v0

    .line 231
    iput-object v0, v1, Lׅ/aq0;->y:Landroid/content/res/ColorStateList;

    .line 232
    .line 233
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 234
    .line 235
    .line 236
    move-result-object v0

    .line 237
    const/16 v3, 0xb

    .line 238
    .line 239
    invoke-static {v3, v0, p2}, Lׅ/qq0;->с(ILandroid/content/Context;Landroid/content/res/TypedArray;)Landroid/content/res/ColorStateList;

    .line 240
    .line 241
    .line 242
    move-result-object v0

    .line 243
    iput-object v0, v1, Lׅ/aq0;->у:Landroid/content/res/ColorStateList;

    .line 244
    .line 245
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 246
    .line 247
    .line 248
    move-result-object v0

    .line 249
    const/16 v3, 0x12

    .line 250
    .line 251
    invoke-static {v3, v0, p2}, Lׅ/qq0;->с(ILandroid/content/Context;Landroid/content/res/TypedArray;)Landroid/content/res/ColorStateList;

    .line 252
    .line 253
    .line 254
    move-result-object v0

    .line 255
    iput-object v0, v1, Lׅ/aq0;->К:Landroid/content/res/ColorStateList;

    .line 256
    .line 257
    const/4 v0, 0x5

    .line 258
    invoke-virtual {p2, v0, p1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 259
    .line 260
    .line 261
    move-result v0

    .line 262
    iput-boolean v0, v1, Lׅ/aq0;->Р:Z

    .line 263
    .line 264
    const/4 v0, 0x7

    .line 265
    invoke-virtual {p2, v0, p1}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 266
    .line 267
    .line 268
    move-result v0

    .line 269
    iput v0, v1, Lׅ/aq0;->р:I

    .line 270
    .line 271
    sget-object v0, Lׅ/t72;->В:Ljava/lang/reflect/Method;

    .line 272
    .line 273
    invoke-virtual {p0}, Landroid/view/View;->getPaddingStart()I

    .line 274
    .line 275
    .line 276
    move-result v0

    .line 277
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 278
    .line 279
    .line 280
    move-result v3

    .line 281
    invoke-virtual {p0}, Landroid/view/View;->getPaddingEnd()I

    .line 282
    .line 283
    .line 284
    move-result v4

    .line 285
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 286
    .line 287
    .line 288
    move-result v5

    .line 289
    invoke-virtual {p2, p1}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 290
    .line 291
    .line 292
    move-result v6

    .line 293
    if-eqz v6, :cond_1

    .line 294
    .line 295
    iput-boolean v8, v1, Lׅ/aq0;->H:Z

    .line 296
    .line 297
    iget-object v6, v1, Lׅ/aq0;->y:Landroid/content/res/ColorStateList;

    .line 298
    .line 299
    invoke-virtual {p0, v6}, Lcom/google/android/material/button/MaterialButton;->X(Landroid/content/res/ColorStateList;)V

    .line 300
    .line 301
    .line 302
    iget-object v6, v1, Lׅ/aq0;->x:Landroid/graphics/PorterDuff$Mode;

    .line 303
    .line 304
    invoke-virtual {p0, v6}, Lcom/google/android/material/button/MaterialButton;->x(Landroid/graphics/PorterDuff$Mode;)V

    .line 305
    .line 306
    .line 307
    goto :goto_0

    .line 308
    :cond_1
    invoke-virtual {v1}, Lׅ/aq0;->A()V

    .line 309
    .line 310
    .line 311
    :goto_0
    iget v6, v1, Lׅ/aq0;->А:I

    .line 312
    .line 313
    add-int/2addr v0, v6

    .line 314
    iget v6, v1, Lׅ/aq0;->х:I

    .line 315
    .line 316
    add-int/2addr v3, v6

    .line 317
    iget v6, v1, Lׅ/aq0;->A:I

    .line 318
    .line 319
    add-int/2addr v4, v6

    .line 320
    iget v1, v1, Lׅ/aq0;->Х:I

    .line 321
    .line 322
    add-int/2addr v5, v1

    .line 323
    invoke-virtual {p0, v0, v3, v4, v5}, Landroid/view/View;->setPaddingRelative(IIII)V

    .line 324
    .line 325
    .line 326
    invoke-virtual {p2}, Landroid/content/res/TypedArray;->recycle()V

    .line 327
    .line 328
    .line 329
    invoke-virtual {p0, v2}, Landroid/widget/TextView;->setCompoundDrawablePadding(I)V

    .line 330
    .line 331
    .line 332
    iget-object p2, p0, Lcom/google/android/material/button/MaterialButton;->р:Landroid/graphics/drawable/Drawable;

    .line 333
    .line 334
    if-eqz p2, :cond_2

    .line 335
    .line 336
    const/4 p1, 0x1

    .line 337
    :cond_2
    invoke-virtual {p0, p1}, Lcom/google/android/material/button/MaterialButton;->y(Z)V

    .line 338
    .line 339
    .line 340
    return-void
.end method


# virtual methods
.method public final A()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/button/MaterialButton;->y:Lׅ/aq0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-boolean v0, v0, Lׅ/aq0;->H:Z

    .line 6
    .line 7
    if-nez v0, :cond_0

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

.method public final X(Landroid/content/res/ColorStateList;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/button/MaterialButton;->A()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/google/android/material/button/MaterialButton;->y:Lׅ/aq0;

    .line 8
    .line 9
    iget-object v1, v0, Lׅ/aq0;->y:Landroid/content/res/ColorStateList;

    .line 10
    .line 11
    if-eq v1, p1, :cond_2

    .line 12
    .line 13
    iput-object p1, v0, Lׅ/aq0;->y:Landroid/content/res/ColorStateList;

    .line 14
    .line 15
    const/4 p1, 0x0

    .line 16
    invoke-virtual {v0, p1}, Lׅ/aq0;->B(Z)Lׅ/nq0;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    if-eqz v1, :cond_2

    .line 21
    .line 22
    invoke-virtual {v0, p1}, Lׅ/aq0;->B(Z)Lׅ/nq0;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    iget-object v0, v0, Lׅ/aq0;->y:Landroid/content/res/ColorStateList;

    .line 27
    .line 28
    invoke-virtual {p1, v0}, Lׅ/nq0;->setTintList(Landroid/content/res/ColorStateList;)V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :cond_0
    iget-object v0, p0, Lׅ/f6;->B:Lׅ/e3;

    .line 33
    .line 34
    if-eqz v0, :cond_2

    .line 35
    .line 36
    iget-object v1, v0, Lׅ/e3;->х:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast v1, Lׅ/q12;

    .line 39
    .line 40
    if-nez v1, :cond_1

    .line 41
    .line 42
    new-instance v1, Lׅ/q12;

    .line 43
    .line 44
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 45
    .line 46
    .line 47
    iput-object v1, v0, Lׅ/e3;->х:Ljava/lang/Object;

    .line 48
    .line 49
    :cond_1
    iget-object v1, v0, Lׅ/e3;->х:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast v1, Lׅ/q12;

    .line 52
    .line 53
    iput-object p1, v1, Lׅ/q12;->В:Landroid/content/res/ColorStateList;

    .line 54
    .line 55
    const/4 p1, 0x1

    .line 56
    iput-boolean p1, v1, Lׅ/q12;->A:Z

    .line 57
    .line 58
    invoke-virtual {v0}, Lׅ/e3;->В()V

    .line 59
    .line 60
    .line 61
    :cond_2
    return-void
.end method

.method public final getBackgroundTintList()Landroid/content/res/ColorStateList;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/button/MaterialButton;->A()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/google/android/material/button/MaterialButton;->y:Lׅ/aq0;

    .line 8
    .line 9
    iget-object v0, v0, Lׅ/aq0;->y:Landroid/content/res/ColorStateList;

    .line 10
    .line 11
    return-object v0

    .line 12
    :cond_0
    iget-object v0, p0, Lׅ/f6;->B:Lׅ/e3;

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    iget-object v0, v0, Lׅ/e3;->х:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast v0, Lׅ/q12;

    .line 19
    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    iget-object v0, v0, Lׅ/q12;->В:Landroid/content/res/ColorStateList;

    .line 23
    .line 24
    return-object v0

    .line 25
    :cond_1
    const/4 v0, 0x0

    .line 26
    return-object v0
.end method

.method public final getBackgroundTintMode()Landroid/graphics/PorterDuff$Mode;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/button/MaterialButton;->A()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/google/android/material/button/MaterialButton;->y:Lׅ/aq0;

    .line 8
    .line 9
    iget-object v0, v0, Lׅ/aq0;->x:Landroid/graphics/PorterDuff$Mode;

    .line 10
    .line 11
    return-object v0

    .line 12
    :cond_0
    iget-object v0, p0, Lׅ/f6;->B:Lׅ/e3;

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    iget-object v0, v0, Lׅ/e3;->х:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast v0, Lׅ/q12;

    .line 19
    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    iget-object v0, v0, Lׅ/q12;->B:Landroid/graphics/PorterDuff$Mode;

    .line 23
    .line 24
    return-object v0

    .line 25
    :cond_1
    const/4 v0, 0x0

    .line 26
    return-object v0
.end method

.method public final isChecked()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/button/MaterialButton;->o:Z

    .line 2
    .line 3
    return v0
.end method

.method public final onAttachedToWindow()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/widget/Button;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/google/android/material/button/MaterialButton;->A()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, Lcom/google/android/material/button/MaterialButton;->y:Lׅ/aq0;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-virtual {v0, v1}, Lׅ/aq0;->B(Z)Lׅ/nq0;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-static {p0, v0}, Lׅ/yu0;->E(Landroid/view/View;Lׅ/nq0;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public final onCreateDrawableState(I)[I
    .locals 1

    .line 1
    add-int/lit8 p1, p1, 0x2

    .line 2
    .line 3
    invoke-super {p0, p1}, Landroid/widget/Button;->onCreateDrawableState(I)[I

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object v0, p0, Lcom/google/android/material/button/MaterialButton;->y:Lׅ/aq0;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-boolean v0, v0, Lׅ/aq0;->Р:Z

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    sget-object v0, Lcom/google/android/material/button/MaterialButton;->c:[I

    .line 16
    .line 17
    invoke-static {p1, v0}, Landroid/view/View;->mergeDrawableStates([I[I)[I

    .line 18
    .line 19
    .line 20
    :cond_0
    iget-boolean v0, p0, Lcom/google/android/material/button/MaterialButton;->o:Z

    .line 21
    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    sget-object v0, Lcom/google/android/material/button/MaterialButton;->с:[I

    .line 25
    .line 26
    invoke-static {p1, v0}, Landroid/view/View;->mergeDrawableStates([I[I)[I

    .line 27
    .line 28
    .line 29
    :cond_1
    return-object p1
.end method

.method public final onInitializeAccessibilityEvent(Landroid/view/accessibility/AccessibilityEvent;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lׅ/f6;->onInitializeAccessibilityEvent(Landroid/view/accessibility/AccessibilityEvent;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/google/android/material/button/MaterialButton;->y:Lׅ/aq0;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iget-boolean v0, v0, Lׅ/aq0;->Р:Z

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    const-class v0, Landroid/widget/CompoundButton;

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const-class v0, Landroid/widget/Button;

    .line 16
    .line 17
    :goto_0
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityRecord;->setClassName(Ljava/lang/CharSequence;)V

    .line 22
    .line 23
    .line 24
    iget-boolean v0, p0, Lcom/google/android/material/button/MaterialButton;->o:Z

    .line 25
    .line 26
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityRecord;->setChecked(Z)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public final onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Lׅ/f6;->onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/google/android/material/button/MaterialButton;->y:Lׅ/aq0;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iget-boolean v1, v0, Lׅ/aq0;->Р:Z

    .line 9
    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    const-class v1, Landroid/widget/CompoundButton;

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const-class v1, Landroid/widget/Button;

    .line 16
    .line 17
    :goto_0
    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {p1, v1}, Landroid/view/accessibility/AccessibilityNodeInfo;->setClassName(Ljava/lang/CharSequence;)V

    .line 22
    .line 23
    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    iget-boolean v0, v0, Lׅ/aq0;->Р:Z

    .line 27
    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    const/4 v0, 0x1

    .line 31
    goto :goto_1

    .line 32
    :cond_1
    const/4 v0, 0x0

    .line 33
    :goto_1
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityNodeInfo;->setCheckable(Z)V

    .line 34
    .line 35
    .line 36
    iget-boolean v0, p0, Lcom/google/android/material/button/MaterialButton;->o:Z

    .line 37
    .line 38
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityNodeInfo;->setChecked(Z)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0}, Landroid/view/View;->isClickable()Z

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityNodeInfo;->setClickable(Z)V

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method public final onLayout(ZIIII)V
    .locals 3

    .line 1
    invoke-super/range {p0 .. p5}, Lׅ/f6;->onLayout(ZIIII)V

    .line 2
    .line 3
    .line 4
    move-object p1, p0

    .line 5
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 6
    .line 7
    const/16 v1, 0x15

    .line 8
    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    iget-object v0, p1, Lcom/google/android/material/button/MaterialButton;->y:Lׅ/aq0;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    sub-int/2addr p5, p3

    .line 16
    sub-int/2addr p4, p2

    .line 17
    iget-object p2, v0, Lׅ/aq0;->K:Landroid/graphics/drawable/Drawable;

    .line 18
    .line 19
    if-eqz p2, :cond_0

    .line 20
    .line 21
    iget p3, v0, Lׅ/aq0;->А:I

    .line 22
    .line 23
    iget v1, v0, Lׅ/aq0;->х:I

    .line 24
    .line 25
    iget v2, v0, Lׅ/aq0;->A:I

    .line 26
    .line 27
    sub-int/2addr p4, v2

    .line 28
    iget v0, v0, Lׅ/aq0;->Х:I

    .line 29
    .line 30
    sub-int/2addr p5, v0

    .line 31
    invoke-virtual {p2, p3, v1, p4, p5}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 32
    .line 33
    .line 34
    :cond_0
    return-void
.end method

.method public final onRestoreInstanceState(Landroid/os/Parcelable;)V
    .locals 1

    .line 1
    instance-of v0, p1, Lcom/google/android/material/button/MaterialButton$SavedState;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-super {p0, p1}, Landroid/widget/Button;->onRestoreInstanceState(Landroid/os/Parcelable;)V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    check-cast p1, Lcom/google/android/material/button/MaterialButton$SavedState;

    .line 10
    .line 11
    iget-object v0, p1, Landroidx/customview/view/AbsSavedState;->B:Landroid/os/Parcelable;

    .line 12
    .line 13
    invoke-super {p0, v0}, Landroid/widget/Button;->onRestoreInstanceState(Landroid/os/Parcelable;)V

    .line 14
    .line 15
    .line 16
    iget-boolean p1, p1, Lcom/google/android/material/button/MaterialButton$SavedState;->X:Z

    .line 17
    .line 18
    invoke-virtual {p0, p1}, Lcom/google/android/material/button/MaterialButton;->setChecked(Z)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final onSaveInstanceState()Landroid/os/Parcelable;
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/widget/Button;->onSaveInstanceState()Landroid/os/Parcelable;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/google/android/material/button/MaterialButton$SavedState;

    .line 6
    .line 7
    invoke-direct {v1, v0}, Landroidx/customview/view/AbsSavedState;-><init>(Landroid/os/Parcelable;)V

    .line 8
    .line 9
    .line 10
    iget-boolean v0, p0, Lcom/google/android/material/button/MaterialButton;->o:Z

    .line 11
    .line 12
    iput-boolean v0, v1, Lcom/google/android/material/button/MaterialButton$SavedState;->X:Z

    .line 13
    .line 14
    return-object v1
.end method

.method public final onSizeChanged(IIII)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroid/widget/Button;->onSizeChanged(IIII)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1, p2}, Lcom/google/android/material/button/MaterialButton;->у(II)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final onTextChanged(Ljava/lang/CharSequence;III)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Lׅ/f6;->onTextChanged(Ljava/lang/CharSequence;III)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredWidth()I

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredHeight()I

    .line 9
    .line 10
    .line 11
    move-result p2

    .line 12
    invoke-virtual {p0, p1, p2}, Lcom/google/android/material/button/MaterialButton;->у(II)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final performClick()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/button/MaterialButton;->toggle()V

    .line 2
    .line 3
    .line 4
    invoke-super {p0}, Landroid/widget/Button;->performClick()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    return v0
.end method

.method public final refreshDrawableState()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/widget/Button;->refreshDrawableState()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/google/android/material/button/MaterialButton;->р:Landroid/graphics/drawable/Drawable;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Landroid/view/View;->getDrawableState()[I

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iget-object v1, p0, Lcom/google/android/material/button/MaterialButton;->р:Landroid/graphics/drawable/Drawable;

    .line 13
    .line 14
    invoke-virtual {v1, v0}, Landroid/graphics/drawable/Drawable;->setState([I)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void
.end method

.method public final setBackground(Landroid/graphics/drawable/Drawable;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/google/android/material/button/MaterialButton;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final setBackgroundColor(I)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/button/MaterialButton;->A()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    iget-object v0, p0, Lcom/google/android/material/button/MaterialButton;->y:Lׅ/aq0;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-virtual {v0, v1}, Lׅ/aq0;->B(Z)Lׅ/nq0;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Lׅ/aq0;->B(Z)Lׅ/nq0;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0, p1}, Lׅ/nq0;->setTint(I)V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void

    .line 24
    :cond_1
    invoke-super {p0, p1}, Landroid/widget/Button;->setBackgroundColor(I)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public final setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/button/MaterialButton;->A()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eq p1, v0, :cond_0

    .line 12
    .line 13
    const-string v0, "MaterialButton"

    .line 14
    .line 15
    const-string v1, "MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled"

    .line 16
    .line 17
    invoke-static {v0, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 18
    .line 19
    .line 20
    const/4 v0, 0x1

    .line 21
    iget-object v1, p0, Lcom/google/android/material/button/MaterialButton;->y:Lׅ/aq0;

    .line 22
    .line 23
    iput-boolean v0, v1, Lׅ/aq0;->H:Z

    .line 24
    .line 25
    iget-object v0, v1, Lׅ/aq0;->В:Lcom/google/android/material/button/MaterialButton;

    .line 26
    .line 27
    iget-object v2, v1, Lׅ/aq0;->y:Landroid/content/res/ColorStateList;

    .line 28
    .line 29
    invoke-virtual {v0, v2}, Lcom/google/android/material/button/MaterialButton;->X(Landroid/content/res/ColorStateList;)V

    .line 30
    .line 31
    .line 32
    iget-object v1, v1, Lׅ/aq0;->x:Landroid/graphics/PorterDuff$Mode;

    .line 33
    .line 34
    invoke-virtual {v0, v1}, Lcom/google/android/material/button/MaterialButton;->x(Landroid/graphics/PorterDuff$Mode;)V

    .line 35
    .line 36
    .line 37
    invoke-super {p0, p1}, Lׅ/f6;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->getState()[I

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/Drawable;->setState([I)Z

    .line 50
    .line 51
    .line 52
    return-void

    .line 53
    :cond_1
    invoke-super {p0, p1}, Lׅ/f6;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method public final setBackgroundResource(I)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0, p1}, Lׅ/cy0;->О(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    :goto_0
    invoke-virtual {p0, p1}, Lcom/google/android/material/button/MaterialButton;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final setBackgroundTintList(Landroid/content/res/ColorStateList;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/google/android/material/button/MaterialButton;->X(Landroid/content/res/ColorStateList;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final setBackgroundTintMode(Landroid/graphics/PorterDuff$Mode;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/google/android/material/button/MaterialButton;->x(Landroid/graphics/PorterDuff$Mode;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final setChecked(Z)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/google/android/material/button/MaterialButton;->y:Lׅ/aq0;

    .line 2
    .line 3
    if-eqz v0, :cond_6

    .line 4
    .line 5
    iget-boolean v0, v0, Lׅ/aq0;->Р:Z

    .line 6
    .line 7
    if-eqz v0, :cond_6

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/view/View;->isEnabled()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_6

    .line 14
    .line 15
    iget-boolean v0, p0, Lcom/google/android/material/button/MaterialButton;->o:Z

    .line 16
    .line 17
    if-eq v0, p1, :cond_6

    .line 18
    .line 19
    iput-boolean p1, p0, Lcom/google/android/material/button/MaterialButton;->o:Z

    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/google/android/material/button/MaterialButton;->refreshDrawableState()V

    .line 22
    .line 23
    .line 24
    iget-boolean p1, p0, Lcom/google/android/material/button/MaterialButton;->C:Z

    .line 25
    .line 26
    if-eqz p1, :cond_0

    .line 27
    .line 28
    goto :goto_2

    .line 29
    :cond_0
    const/4 p1, 0x1

    .line 30
    iput-boolean p1, p0, Lcom/google/android/material/button/MaterialButton;->C:Z

    .line 31
    .line 32
    iget-object p1, p0, Lcom/google/android/material/button/MaterialButton;->K:Ljava/util/LinkedHashSet;

    .line 33
    .line 34
    invoke-virtual {p1}, Ljava/util/AbstractCollection;->iterator()Ljava/util/Iterator;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    if-eqz v0, :cond_5

    .line 43
    .line 44
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    check-cast v0, Lׅ/cq0;

    .line 49
    .line 50
    iget-boolean v1, p0, Lcom/google/android/material/button/MaterialButton;->o:Z

    .line 51
    .line 52
    iget-object v0, v0, Lׅ/cq0;->В:Lcom/google/android/material/button/MaterialButtonToggleGroup;

    .line 53
    .line 54
    iget-boolean v2, v0, Lcom/google/android/material/button/MaterialButtonToggleGroup;->Р:Z

    .line 55
    .line 56
    if-eqz v2, :cond_1

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_1
    iget-boolean v2, v0, Lcom/google/android/material/button/MaterialButtonToggleGroup;->P:Z

    .line 60
    .line 61
    if-eqz v2, :cond_3

    .line 62
    .line 63
    if-eqz v1, :cond_2

    .line 64
    .line 65
    invoke-virtual {p0}, Landroid/view/View;->getId()I

    .line 66
    .line 67
    .line 68
    move-result v2

    .line 69
    goto :goto_1

    .line 70
    :cond_2
    const/4 v2, -0x1

    .line 71
    :goto_1
    iput v2, v0, Lcom/google/android/material/button/MaterialButtonToggleGroup;->p:I

    .line 72
    .line 73
    :cond_3
    invoke-virtual {p0}, Landroid/view/View;->getId()I

    .line 74
    .line 75
    .line 76
    move-result v2

    .line 77
    invoke-virtual {v0, v2, v1}, Lcom/google/android/material/button/MaterialButtonToggleGroup;->A(IZ)Z

    .line 78
    .line 79
    .line 80
    move-result v1

    .line 81
    if-eqz v1, :cond_4

    .line 82
    .line 83
    invoke-virtual {p0}, Landroid/view/View;->getId()I

    .line 84
    .line 85
    .line 86
    invoke-virtual {v0}, Lcom/google/android/material/button/MaterialButtonToggleGroup;->B()V

    .line 87
    .line 88
    .line 89
    :cond_4
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 90
    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_5
    const/4 p1, 0x0

    .line 94
    iput-boolean p1, p0, Lcom/google/android/material/button/MaterialButton;->C:Z

    .line 95
    .line 96
    :cond_6
    :goto_2
    return-void
.end method

.method public final setElevation(F)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Landroid/widget/Button;->setElevation(F)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/google/android/material/button/MaterialButton;->A()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, Lcom/google/android/material/button/MaterialButton;->y:Lׅ/aq0;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-virtual {v0, v1}, Lׅ/aq0;->B(Z)Lׅ/nq0;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0, p1}, Lׅ/nq0;->у(F)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public final setPressed(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/button/MaterialButton;->H:Lׅ/yf0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, v0, Lׅ/yf0;->A:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v0, Lcom/google/android/material/button/MaterialButtonToggleGroup;

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 10
    .line 11
    .line 12
    :cond_0
    invoke-super {p0, p1}, Landroid/widget/Button;->setPressed(Z)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final toggle()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/button/MaterialButton;->o:Z

    .line 2
    .line 3
    xor-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Lcom/google/android/material/button/MaterialButton;->setChecked(Z)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final x(Landroid/graphics/PorterDuff$Mode;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/button/MaterialButton;->A()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/google/android/material/button/MaterialButton;->y:Lׅ/aq0;

    .line 8
    .line 9
    iget-object v1, v0, Lׅ/aq0;->x:Landroid/graphics/PorterDuff$Mode;

    .line 10
    .line 11
    if-eq v1, p1, :cond_2

    .line 12
    .line 13
    iput-object p1, v0, Lׅ/aq0;->x:Landroid/graphics/PorterDuff$Mode;

    .line 14
    .line 15
    const/4 p1, 0x0

    .line 16
    invoke-virtual {v0, p1}, Lׅ/aq0;->B(Z)Lׅ/nq0;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    if-eqz v1, :cond_2

    .line 21
    .line 22
    iget-object v1, v0, Lׅ/aq0;->x:Landroid/graphics/PorterDuff$Mode;

    .line 23
    .line 24
    if-eqz v1, :cond_2

    .line 25
    .line 26
    invoke-virtual {v0, p1}, Lׅ/aq0;->B(Z)Lׅ/nq0;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    iget-object v0, v0, Lׅ/aq0;->x:Landroid/graphics/PorterDuff$Mode;

    .line 31
    .line 32
    invoke-virtual {p1, v0}, Lׅ/nq0;->setTintMode(Landroid/graphics/PorterDuff$Mode;)V

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    :cond_0
    iget-object v0, p0, Lׅ/f6;->B:Lׅ/e3;

    .line 37
    .line 38
    if-eqz v0, :cond_2

    .line 39
    .line 40
    iget-object v1, v0, Lׅ/e3;->х:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast v1, Lׅ/q12;

    .line 43
    .line 44
    if-nez v1, :cond_1

    .line 45
    .line 46
    new-instance v1, Lׅ/q12;

    .line 47
    .line 48
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 49
    .line 50
    .line 51
    iput-object v1, v0, Lׅ/e3;->х:Ljava/lang/Object;

    .line 52
    .line 53
    :cond_1
    iget-object v1, v0, Lׅ/e3;->х:Ljava/lang/Object;

    .line 54
    .line 55
    check-cast v1, Lׅ/q12;

    .line 56
    .line 57
    iput-object p1, v1, Lׅ/q12;->B:Landroid/graphics/PorterDuff$Mode;

    .line 58
    .line 59
    const/4 p1, 0x1

    .line 60
    iput-boolean p1, v1, Lׅ/q12;->А:Z

    .line 61
    .line 62
    invoke-virtual {v0}, Lׅ/e3;->В()V

    .line 63
    .line 64
    .line 65
    :cond_2
    return-void
.end method

.method public final y(Z)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/google/android/material/button/MaterialButton;->р:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_3

    .line 5
    .line 6
    invoke-static {v0}, Lׅ/cm2;->E(Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iput-object v0, p0, Lcom/google/android/material/button/MaterialButton;->р:Landroid/graphics/drawable/Drawable;

    .line 15
    .line 16
    iget-object v2, p0, Lcom/google/android/material/button/MaterialButton;->P:Landroid/content/res/ColorStateList;

    .line 17
    .line 18
    invoke-virtual {v0, v2}, Landroid/graphics/drawable/Drawable;->setTintList(Landroid/content/res/ColorStateList;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/google/android/material/button/MaterialButton;->Р:Landroid/graphics/PorterDuff$Mode;

    .line 22
    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    iget-object v2, p0, Lcom/google/android/material/button/MaterialButton;->р:Landroid/graphics/drawable/Drawable;

    .line 26
    .line 27
    invoke-virtual {v2, v0}, Landroid/graphics/drawable/Drawable;->setTintMode(Landroid/graphics/PorterDuff$Mode;)V

    .line 28
    .line 29
    .line 30
    :cond_0
    iget v0, p0, Lcom/google/android/material/button/MaterialButton;->p:I

    .line 31
    .line 32
    if-eqz v0, :cond_1

    .line 33
    .line 34
    move v2, v0

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    iget-object v2, p0, Lcom/google/android/material/button/MaterialButton;->р:Landroid/graphics/drawable/Drawable;

    .line 37
    .line 38
    invoke-virtual {v2}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    :goto_0
    if-eqz v0, :cond_2

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_2
    iget-object v0, p0, Lcom/google/android/material/button/MaterialButton;->р:Landroid/graphics/drawable/Drawable;

    .line 46
    .line 47
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getIntrinsicHeight()I

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    :goto_1
    iget-object v3, p0, Lcom/google/android/material/button/MaterialButton;->р:Landroid/graphics/drawable/Drawable;

    .line 52
    .line 53
    iget v4, p0, Lcom/google/android/material/button/MaterialButton;->О:I

    .line 54
    .line 55
    iget v5, p0, Lcom/google/android/material/button/MaterialButton;->O:I

    .line 56
    .line 57
    add-int/2addr v2, v4

    .line 58
    add-int/2addr v0, v5

    .line 59
    invoke-virtual {v3, v4, v5, v2, v0}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 60
    .line 61
    .line 62
    iget-object v0, p0, Lcom/google/android/material/button/MaterialButton;->р:Landroid/graphics/drawable/Drawable;

    .line 63
    .line 64
    invoke-virtual {v0, v1, p1}, Landroid/graphics/drawable/Drawable;->setVisible(ZZ)Z

    .line 65
    .line 66
    .line 67
    :cond_3
    if-eqz p1, :cond_4

    .line 68
    .line 69
    invoke-virtual {p0}, Lcom/google/android/material/button/MaterialButton;->х()V

    .line 70
    .line 71
    .line 72
    return-void

    .line 73
    :cond_4
    invoke-virtual {p0}, Landroid/widget/TextView;->getCompoundDrawablesRelative()[Landroid/graphics/drawable/Drawable;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    const/4 v0, 0x0

    .line 78
    aget-object v0, p1, v0

    .line 79
    .line 80
    aget-object v2, p1, v1

    .line 81
    .line 82
    const/4 v3, 0x2

    .line 83
    aget-object p1, p1, v3

    .line 84
    .line 85
    iget v4, p0, Lcom/google/android/material/button/MaterialButton;->С:I

    .line 86
    .line 87
    if-eq v4, v1, :cond_5

    .line 88
    .line 89
    if-ne v4, v3, :cond_6

    .line 90
    .line 91
    :cond_5
    iget-object v1, p0, Lcom/google/android/material/button/MaterialButton;->р:Landroid/graphics/drawable/Drawable;

    .line 92
    .line 93
    if-ne v0, v1, :cond_c

    .line 94
    .line 95
    :cond_6
    const/4 v0, 0x3

    .line 96
    if-eq v4, v0, :cond_7

    .line 97
    .line 98
    const/4 v0, 0x4

    .line 99
    if-ne v4, v0, :cond_8

    .line 100
    .line 101
    :cond_7
    iget-object v0, p0, Lcom/google/android/material/button/MaterialButton;->р:Landroid/graphics/drawable/Drawable;

    .line 102
    .line 103
    if-ne p1, v0, :cond_c

    .line 104
    .line 105
    :cond_8
    const/16 p1, 0x10

    .line 106
    .line 107
    if-eq v4, p1, :cond_a

    .line 108
    .line 109
    const/16 p1, 0x20

    .line 110
    .line 111
    if-ne v4, p1, :cond_9

    .line 112
    .line 113
    goto :goto_2

    .line 114
    :cond_9
    return-void

    .line 115
    :cond_a
    :goto_2
    iget-object p1, p0, Lcom/google/android/material/button/MaterialButton;->р:Landroid/graphics/drawable/Drawable;

    .line 116
    .line 117
    if-eq v2, p1, :cond_b

    .line 118
    .line 119
    goto :goto_3

    .line 120
    :cond_b
    return-void

    .line 121
    :cond_c
    :goto_3
    invoke-virtual {p0}, Lcom/google/android/material/button/MaterialButton;->х()V

    .line 122
    .line 123
    .line 124
    return-void
.end method

.method public final В(Lׅ/lu1;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/button/MaterialButton;->A()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/google/android/material/button/MaterialButton;->y:Lׅ/aq0;

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Lׅ/aq0;->А(Lׅ/lu1;)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 14
    .line 15
    const-string v0, "Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background."

    .line 16
    .line 17
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    throw p1
.end method

.method public final Х(Landroid/graphics/drawable/Drawable;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lׅ/f6;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final у(II)V
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/google/android/material/button/MaterialButton;->р:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    if-eqz v0, :cond_10

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/widget/TextView;->getLayout()Landroid/text/Layout;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto/16 :goto_5

    .line 12
    .line 13
    :cond_0
    const/4 v0, 0x4

    .line 14
    const/4 v1, 0x3

    .line 15
    const/4 v2, 0x2

    .line 16
    iget v3, p0, Lcom/google/android/material/button/MaterialButton;->о:I

    .line 17
    .line 18
    iget v4, p0, Lcom/google/android/material/button/MaterialButton;->p:I

    .line 19
    .line 20
    const/4 v5, 0x1

    .line 21
    iget v6, p0, Lcom/google/android/material/button/MaterialButton;->С:I

    .line 22
    .line 23
    const/4 v7, 0x0

    .line 24
    if-eq v6, v5, :cond_8

    .line 25
    .line 26
    if-ne v6, v2, :cond_1

    .line 27
    .line 28
    goto/16 :goto_1

    .line 29
    .line 30
    :cond_1
    if-eq v6, v1, :cond_8

    .line 31
    .line 32
    if-ne v6, v0, :cond_2

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_2
    const/16 p1, 0x10

    .line 36
    .line 37
    if-eq v6, p1, :cond_4

    .line 38
    .line 39
    const/16 v0, 0x20

    .line 40
    .line 41
    if-ne v6, v0, :cond_3

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_3
    return-void

    .line 45
    :cond_4
    :goto_0
    iput v7, p0, Lcom/google/android/material/button/MaterialButton;->О:I

    .line 46
    .line 47
    if-ne v6, p1, :cond_5

    .line 48
    .line 49
    iput v7, p0, Lcom/google/android/material/button/MaterialButton;->O:I

    .line 50
    .line 51
    invoke-virtual {p0, v7}, Lcom/google/android/material/button/MaterialButton;->y(Z)V

    .line 52
    .line 53
    .line 54
    return-void

    .line 55
    :cond_5
    if-nez v4, :cond_6

    .line 56
    .line 57
    iget-object p1, p0, Lcom/google/android/material/button/MaterialButton;->р:Landroid/graphics/drawable/Drawable;

    .line 58
    .line 59
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->getIntrinsicHeight()I

    .line 60
    .line 61
    .line 62
    move-result v4

    .line 63
    :cond_6
    invoke-virtual {p0}, Landroid/widget/TextView;->getPaint()Landroid/text/TextPaint;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    invoke-virtual {p0}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-interface {v0}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    invoke-virtual {p0}, Landroid/widget/TextView;->getTransformationMethod()Landroid/text/method/TransformationMethod;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    if-eqz v1, :cond_7

    .line 80
    .line 81
    invoke-virtual {p0}, Landroid/widget/TextView;->getTransformationMethod()Landroid/text/method/TransformationMethod;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    invoke-interface {v1, v0, p0}, Landroid/text/method/TransformationMethod;->getTransformation(Ljava/lang/CharSequence;Landroid/view/View;)Ljava/lang/CharSequence;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    invoke-interface {v0}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    :cond_7
    new-instance v1, Landroid/graphics/Rect;

    .line 94
    .line 95
    invoke-direct {v1}, Landroid/graphics/Rect;-><init>()V

    .line 96
    .line 97
    .line 98
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 99
    .line 100
    .line 101
    move-result v5

    .line 102
    invoke-virtual {p1, v0, v7, v5, v1}, Landroid/graphics/Paint;->getTextBounds(Ljava/lang/String;IILandroid/graphics/Rect;)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {v1}, Landroid/graphics/Rect;->height()I

    .line 106
    .line 107
    .line 108
    move-result p1

    .line 109
    invoke-virtual {p0}, Landroid/widget/TextView;->getLayout()Landroid/text/Layout;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    invoke-virtual {v0}, Landroid/text/Layout;->getHeight()I

    .line 114
    .line 115
    .line 116
    move-result v0

    .line 117
    invoke-static {p1, v0}, Ljava/lang/Math;->min(II)I

    .line 118
    .line 119
    .line 120
    move-result p1

    .line 121
    sub-int/2addr p2, p1

    .line 122
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 123
    .line 124
    .line 125
    move-result p1

    .line 126
    sub-int/2addr p2, p1

    .line 127
    sub-int/2addr p2, v4

    .line 128
    sub-int/2addr p2, v3

    .line 129
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 130
    .line 131
    .line 132
    move-result p1

    .line 133
    sub-int/2addr p2, p1

    .line 134
    div-int/2addr p2, v2

    .line 135
    iget p1, p0, Lcom/google/android/material/button/MaterialButton;->O:I

    .line 136
    .line 137
    if-eq p1, p2, :cond_10

    .line 138
    .line 139
    iput p2, p0, Lcom/google/android/material/button/MaterialButton;->O:I

    .line 140
    .line 141
    invoke-virtual {p0, v7}, Lcom/google/android/material/button/MaterialButton;->y(Z)V

    .line 142
    .line 143
    .line 144
    return-void

    .line 145
    :cond_8
    :goto_1
    iput v7, p0, Lcom/google/android/material/button/MaterialButton;->O:I

    .line 146
    .line 147
    if-eq v6, v5, :cond_f

    .line 148
    .line 149
    if-ne v6, v1, :cond_9

    .line 150
    .line 151
    goto :goto_4

    .line 152
    :cond_9
    if-nez v4, :cond_a

    .line 153
    .line 154
    iget-object p2, p0, Lcom/google/android/material/button/MaterialButton;->р:Landroid/graphics/drawable/Drawable;

    .line 155
    .line 156
    invoke-virtual {p2}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    .line 157
    .line 158
    .line 159
    move-result v4

    .line 160
    :cond_a
    invoke-virtual {p0}, Landroid/widget/TextView;->getPaint()Landroid/text/TextPaint;

    .line 161
    .line 162
    .line 163
    move-result-object p2

    .line 164
    invoke-virtual {p0}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 165
    .line 166
    .line 167
    move-result-object v1

    .line 168
    invoke-interface {v1}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object v1

    .line 172
    invoke-virtual {p0}, Landroid/widget/TextView;->getTransformationMethod()Landroid/text/method/TransformationMethod;

    .line 173
    .line 174
    .line 175
    move-result-object v8

    .line 176
    if-eqz v8, :cond_b

    .line 177
    .line 178
    invoke-virtual {p0}, Landroid/widget/TextView;->getTransformationMethod()Landroid/text/method/TransformationMethod;

    .line 179
    .line 180
    .line 181
    move-result-object v8

    .line 182
    invoke-interface {v8, v1, p0}, Landroid/text/method/TransformationMethod;->getTransformation(Ljava/lang/CharSequence;Landroid/view/View;)Ljava/lang/CharSequence;

    .line 183
    .line 184
    .line 185
    move-result-object v1

    .line 186
    invoke-interface {v1}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v1

    .line 190
    :cond_b
    invoke-virtual {p2, v1}, Landroid/graphics/Paint;->measureText(Ljava/lang/String;)F

    .line 191
    .line 192
    .line 193
    move-result p2

    .line 194
    float-to-int p2, p2

    .line 195
    invoke-virtual {p0}, Landroid/widget/TextView;->getLayout()Landroid/text/Layout;

    .line 196
    .line 197
    .line 198
    move-result-object v1

    .line 199
    invoke-virtual {v1}, Landroid/text/Layout;->getEllipsizedWidth()I

    .line 200
    .line 201
    .line 202
    move-result v1

    .line 203
    invoke-static {p2, v1}, Ljava/lang/Math;->min(II)I

    .line 204
    .line 205
    .line 206
    move-result p2

    .line 207
    sub-int/2addr p1, p2

    .line 208
    sget-object p2, Lׅ/t72;->В:Ljava/lang/reflect/Method;

    .line 209
    .line 210
    invoke-virtual {p0}, Landroid/view/View;->getPaddingEnd()I

    .line 211
    .line 212
    .line 213
    move-result p2

    .line 214
    sub-int/2addr p1, p2

    .line 215
    sub-int/2addr p1, v4

    .line 216
    sub-int/2addr p1, v3

    .line 217
    invoke-virtual {p0}, Landroid/view/View;->getPaddingStart()I

    .line 218
    .line 219
    .line 220
    move-result p2

    .line 221
    sub-int/2addr p1, p2

    .line 222
    div-int/2addr p1, v2

    .line 223
    invoke-virtual {p0}, Landroid/view/View;->getLayoutDirection()I

    .line 224
    .line 225
    .line 226
    move-result p2

    .line 227
    if-ne p2, v5, :cond_c

    .line 228
    .line 229
    const/4 p2, 0x1

    .line 230
    goto :goto_2

    .line 231
    :cond_c
    const/4 p2, 0x0

    .line 232
    :goto_2
    if-ne v6, v0, :cond_d

    .line 233
    .line 234
    goto :goto_3

    .line 235
    :cond_d
    const/4 v5, 0x0

    .line 236
    :goto_3
    if-eq p2, v5, :cond_e

    .line 237
    .line 238
    neg-int p1, p1

    .line 239
    :cond_e
    iget p2, p0, Lcom/google/android/material/button/MaterialButton;->О:I

    .line 240
    .line 241
    if-eq p2, p1, :cond_10

    .line 242
    .line 243
    iput p1, p0, Lcom/google/android/material/button/MaterialButton;->О:I

    .line 244
    .line 245
    invoke-virtual {p0, v7}, Lcom/google/android/material/button/MaterialButton;->y(Z)V

    .line 246
    .line 247
    .line 248
    return-void

    .line 249
    :cond_f
    :goto_4
    iput v7, p0, Lcom/google/android/material/button/MaterialButton;->О:I

    .line 250
    .line 251
    invoke-virtual {p0, v7}, Lcom/google/android/material/button/MaterialButton;->y(Z)V

    .line 252
    .line 253
    .line 254
    :cond_10
    :goto_5
    return-void
.end method

.method public final х()V
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    iget v2, p0, Lcom/google/android/material/button/MaterialButton;->С:I

    .line 4
    .line 5
    if-eq v2, v0, :cond_5

    .line 6
    .line 7
    const/4 v0, 0x2

    .line 8
    if-ne v2, v0, :cond_0

    .line 9
    .line 10
    goto :goto_2

    .line 11
    :cond_0
    const/4 v0, 0x3

    .line 12
    if-eq v2, v0, :cond_4

    .line 13
    .line 14
    const/4 v0, 0x4

    .line 15
    if-ne v2, v0, :cond_1

    .line 16
    .line 17
    goto :goto_1

    .line 18
    :cond_1
    const/16 v0, 0x10

    .line 19
    .line 20
    if-eq v2, v0, :cond_3

    .line 21
    .line 22
    const/16 v0, 0x20

    .line 23
    .line 24
    if-ne v2, v0, :cond_2

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_2
    return-void

    .line 28
    :cond_3
    :goto_0
    iget-object v0, p0, Lcom/google/android/material/button/MaterialButton;->р:Landroid/graphics/drawable/Drawable;

    .line 29
    .line 30
    invoke-virtual {p0, v1, v0, v1, v1}, Landroid/widget/TextView;->setCompoundDrawablesRelative(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :cond_4
    :goto_1
    iget-object v0, p0, Lcom/google/android/material/button/MaterialButton;->р:Landroid/graphics/drawable/Drawable;

    .line 35
    .line 36
    invoke-virtual {p0, v1, v1, v0, v1}, Landroid/widget/TextView;->setCompoundDrawablesRelative(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :cond_5
    :goto_2
    iget-object v0, p0, Lcom/google/android/material/button/MaterialButton;->р:Landroid/graphics/drawable/Drawable;

    .line 41
    .line 42
    invoke-virtual {p0, v0, v1, v1, v1}, Landroid/widget/TextView;->setCompoundDrawablesRelative(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 43
    .line 44
    .line 45
    return-void
.end method
