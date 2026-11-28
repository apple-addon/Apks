.class public Lcom/apple/android/music/common/F0;
.super Landroidx/recyclerview/widget/RecyclerView$m;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/common/F0$d;,
        Lcom/apple/android/music/common/F0$b;,
        Lcom/apple/android/music/common/F0$c;
    }
.end annotation


# static fields
.field public static final k:Lcom/apple/android/music/common/F0$a;


# instance fields
.field public a:I

.field public b:I

.field public c:I

.field public d:I

.field public e:I

.field public f:I

.field public g:Ljava/util/HashSet;

.field public h:[I

.field public i:Lcom/apple/android/music/common/F0$d;

.field public j:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/common/F0$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/common/F0;->k:Lcom/apple/android/music/common/F0$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(III)V
    .locals 1

    .line 7
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$m;-><init>()V

    const/4 v0, -0x1

    .line 8
    iput v0, p0, Lcom/apple/android/music/common/F0;->f:I

    .line 9
    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    iput-object v0, p0, Lcom/apple/android/music/common/F0;->g:Ljava/util/HashSet;

    .line 10
    sget-object v0, Lcom/apple/android/music/common/F0;->k:Lcom/apple/android/music/common/F0$a;

    iput-object v0, p0, Lcom/apple/android/music/common/F0;->i:Lcom/apple/android/music/common/F0$d;

    const/4 v0, 0x1

    .line 11
    iput-boolean v0, p0, Lcom/apple/android/music/common/F0;->j:Z

    .line 12
    invoke-virtual {p0, p1, p3, p2, p3}, Lcom/apple/android/music/common/F0;->i(IIII)V

    return-void
.end method

.method public constructor <init>(IIII)V
    .locals 1

    .line 13
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$m;-><init>()V

    const/4 v0, -0x1

    .line 14
    iput v0, p0, Lcom/apple/android/music/common/F0;->f:I

    .line 15
    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    iput-object v0, p0, Lcom/apple/android/music/common/F0;->g:Ljava/util/HashSet;

    .line 16
    sget-object v0, Lcom/apple/android/music/common/F0;->k:Lcom/apple/android/music/common/F0$a;

    iput-object v0, p0, Lcom/apple/android/music/common/F0;->i:Lcom/apple/android/music/common/F0$d;

    const/4 v0, 0x1

    .line 17
    iput-boolean v0, p0, Lcom/apple/android/music/common/F0;->j:Z

    .line 18
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/apple/android/music/common/F0;->i(IIII)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;I)V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$m;-><init>()V

    const/4 v0, -0x1

    .line 2
    iput v0, p0, Lcom/apple/android/music/common/F0;->f:I

    .line 3
    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    iput-object v0, p0, Lcom/apple/android/music/common/F0;->g:Ljava/util/HashSet;

    .line 4
    sget-object v0, Lcom/apple/android/music/common/F0;->k:Lcom/apple/android/music/common/F0$a;

    iput-object v0, p0, Lcom/apple/android/music/common/F0;->i:Lcom/apple/android/music/common/F0$d;

    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lcom/apple/android/music/common/F0;->j:Z

    .line 6
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/common/F0;->j(Landroid/content/Context;I)V

    return-void
.end method


# virtual methods
.method public f(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$z;)V
    .locals 5

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroidx/recyclerview/widget/RecyclerView$m;->f(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$z;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 5
    .line 6
    .line 7
    move-result-object p4

    .line 8
    instance-of p4, p4, Landroidx/recyclerview/widget/GridLayoutManager$b;

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    const/4 v1, 0x1

    .line 12
    if-eqz p4, :cond_3

    .line 13
    .line 14
    invoke-virtual {p2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 15
    .line 16
    .line 17
    move-result-object p4

    .line 18
    check-cast p4, Landroidx/recyclerview/widget/GridLayoutManager$b;

    .line 19
    .line 20
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    .line 22
    .line 23
    invoke-static {p2}, Landroidx/recyclerview/widget/RecyclerView;->M(Landroid/view/View;)I

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    iget-boolean v3, p0, Lcom/apple/android/music/common/F0;->j:Z

    .line 28
    .line 29
    if-eqz v3, :cond_2

    .line 30
    .line 31
    iget p4, p4, Landroidx/recyclerview/widget/GridLayoutManager$b;->f:I

    .line 32
    .line 33
    iget v3, p0, Lcom/apple/android/music/common/F0;->a:I

    .line 34
    .line 35
    if-ne p4, v3, :cond_0

    .line 36
    .line 37
    iget-object p1, p0, Lcom/apple/android/music/common/F0;->i:Lcom/apple/android/music/common/F0$d;

    .line 38
    .line 39
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 40
    .line 41
    .line 42
    move p1, v1

    .line 43
    :goto_0
    iget p2, p0, Lcom/apple/android/music/common/F0;->a:I

    .line 44
    .line 45
    if-gt p1, p2, :cond_f

    .line 46
    .line 47
    iget-object p2, p0, Lcom/apple/android/music/common/F0;->g:Ljava/util/HashSet;

    .line 48
    .line 49
    add-int p3, v2, p1

    .line 50
    .line 51
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 52
    .line 53
    .line 54
    move-result-object p3

    .line 55
    invoke-virtual {p2, p3}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    add-int/2addr p1, v1

    .line 59
    goto :goto_0

    .line 60
    :cond_0
    iget-object p4, p0, Lcom/apple/android/music/common/F0;->g:Ljava/util/HashSet;

    .line 61
    .line 62
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    invoke-virtual {p4, v2}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result p4

    .line 70
    if-eqz p4, :cond_1

    .line 71
    .line 72
    iput v0, p1, Landroid/graphics/Rect;->top:I

    .line 73
    .line 74
    goto :goto_1

    .line 75
    :cond_1
    iget p4, p0, Lcom/apple/android/music/common/F0;->e:I

    .line 76
    .line 77
    iput p4, p1, Landroid/graphics/Rect;->top:I

    .line 78
    .line 79
    goto :goto_1

    .line 80
    :cond_2
    iget-object p4, p0, Lcom/apple/android/music/common/F0;->i:Lcom/apple/android/music/common/F0$d;

    .line 81
    .line 82
    invoke-interface {p4, v2}, Lcom/apple/android/music/common/F0$d;->a(I)Z

    .line 83
    .line 84
    .line 85
    move-result p4

    .line 86
    if-eqz p4, :cond_3

    .line 87
    .line 88
    iget p4, p0, Lcom/apple/android/music/common/F0;->e:I

    .line 89
    .line 90
    iput p4, p1, Landroid/graphics/Rect;->top:I

    .line 91
    .line 92
    :cond_3
    :goto_1
    invoke-virtual {p3}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$n;

    .line 93
    .line 94
    .line 95
    move-result-object p3

    .line 96
    instance-of p4, p3, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 97
    .line 98
    const/4 v2, -0x1

    .line 99
    if-eqz p4, :cond_4

    .line 100
    .line 101
    check-cast p3, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 102
    .line 103
    invoke-virtual {p2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 104
    .line 105
    .line 106
    move-result-object p4

    .line 107
    check-cast p4, Landroidx/recyclerview/widget/GridLayoutManager$b;

    .line 108
    .line 109
    new-instance v0, Lcom/apple/android/music/common/F0$c;

    .line 110
    .line 111
    iget p3, p3, Landroidx/recyclerview/widget/GridLayoutManager;->i0:I

    .line 112
    .line 113
    iget v3, p4, Landroidx/recyclerview/widget/GridLayoutManager$b;->e:I

    .line 114
    .line 115
    iget p4, p4, Landroidx/recyclerview/widget/GridLayoutManager$b;->f:I

    .line 116
    .line 117
    invoke-direct {v0, p3, v3, p4}, Lcom/apple/android/music/common/F0$c;-><init>(III)V

    .line 118
    .line 119
    .line 120
    goto :goto_4

    .line 121
    :cond_4
    instance-of p4, p3, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 122
    .line 123
    if-eqz p4, :cond_5

    .line 124
    .line 125
    new-instance p3, Lcom/apple/android/music/common/F0$c;

    .line 126
    .line 127
    invoke-direct {p3, v1, v0, v1}, Lcom/apple/android/music/common/F0$c;-><init>(III)V

    .line 128
    .line 129
    .line 130
    move-object v0, p3

    .line 131
    goto :goto_4

    .line 132
    :cond_5
    instance-of p4, p3, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;

    .line 133
    .line 134
    if-eqz p4, :cond_15

    .line 135
    .line 136
    check-cast p3, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;

    .line 137
    .line 138
    invoke-virtual {p2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 139
    .line 140
    .line 141
    move-result-object p4

    .line 142
    check-cast p4, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$c;

    .line 143
    .line 144
    new-instance v0, Lcom/apple/android/music/common/F0$c;

    .line 145
    .line 146
    iget p3, p3, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->M:I

    .line 147
    .line 148
    iget-object v3, p4, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$c;->e:Landroidx/recyclerview/widget/StaggeredGridLayoutManager$f;

    .line 149
    .line 150
    if-nez v3, :cond_6

    .line 151
    .line 152
    move v3, v2

    .line 153
    goto :goto_2

    .line 154
    :cond_6
    iget v3, v3, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$f;->e:I

    .line 155
    .line 156
    :goto_2
    iget-boolean p4, p4, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$c;->f:Z

    .line 157
    .line 158
    if-eqz p4, :cond_7

    .line 159
    .line 160
    move p4, p3

    .line 161
    goto :goto_3

    .line 162
    :cond_7
    move p4, v1

    .line 163
    :goto_3
    invoke-direct {v0, p3, v3, p4}, Lcom/apple/android/music/common/F0$c;-><init>(III)V

    .line 164
    .line 165
    .line 166
    :goto_4
    iget p3, v0, Lcom/apple/android/music/common/F0$c;->c:I

    .line 167
    .line 168
    iget p4, v0, Lcom/apple/android/music/common/F0$c;->b:I

    .line 169
    .line 170
    iget v0, v0, Lcom/apple/android/music/common/F0$c;->a:I

    .line 171
    .line 172
    if-ne v0, p3, :cond_8

    .line 173
    .line 174
    sget-object v0, Lcom/apple/android/music/common/F0$b;->SOLO:Lcom/apple/android/music/common/F0$b;

    .line 175
    .line 176
    goto :goto_5

    .line 177
    :cond_8
    if-nez p4, :cond_9

    .line 178
    .line 179
    sget-object v0, Lcom/apple/android/music/common/F0$b;->START:Lcom/apple/android/music/common/F0$b;

    .line 180
    .line 181
    goto :goto_5

    .line 182
    :cond_9
    add-int v3, p4, p3

    .line 183
    .line 184
    if-ne v3, v0, :cond_a

    .line 185
    .line 186
    sget-object v0, Lcom/apple/android/music/common/F0$b;->END:Lcom/apple/android/music/common/F0$b;

    .line 187
    .line 188
    goto :goto_5

    .line 189
    :cond_a
    sget-object v0, Lcom/apple/android/music/common/F0$b;->MIDDLE:Lcom/apple/android/music/common/F0$b;

    .line 190
    .line 191
    :goto_5
    sget-object v3, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 192
    .line 193
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 194
    .line 195
    .line 196
    move-result-object v3

    .line 197
    invoke-virtual {v3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 198
    .line 199
    .line 200
    move-result-object v3

    .line 201
    const v4, 0x7f050016

    .line 202
    .line 203
    .line 204
    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 205
    .line 206
    .line 207
    move-result v3

    .line 208
    sub-int/2addr p3, v1

    .line 209
    sget-object v4, Lcom/apple/android/music/common/F0$b;->START:Lcom/apple/android/music/common/F0$b;

    .line 210
    .line 211
    if-ne v0, v4, :cond_c

    .line 212
    .line 213
    if-eqz v3, :cond_b

    .line 214
    .line 215
    iget p2, p0, Lcom/apple/android/music/common/F0;->b:I

    .line 216
    .line 217
    iput p2, p1, Landroid/graphics/Rect;->right:I

    .line 218
    .line 219
    iget-object p0, p0, Lcom/apple/android/music/common/F0;->h:[I

    .line 220
    .line 221
    aget p0, p0, p3

    .line 222
    .line 223
    iput p0, p1, Landroid/graphics/Rect;->left:I

    .line 224
    .line 225
    return-void

    .line 226
    :cond_b
    iget p2, p0, Lcom/apple/android/music/common/F0;->b:I

    .line 227
    .line 228
    iput p2, p1, Landroid/graphics/Rect;->left:I

    .line 229
    .line 230
    iget-object p0, p0, Lcom/apple/android/music/common/F0;->h:[I

    .line 231
    .line 232
    aget p0, p0, p3

    .line 233
    .line 234
    iput p0, p1, Landroid/graphics/Rect;->right:I

    .line 235
    .line 236
    return-void

    .line 237
    :cond_c
    sget-object v4, Lcom/apple/android/music/common/F0$b;->SOLO:Lcom/apple/android/music/common/F0$b;

    .line 238
    .line 239
    if-ne v0, v4, :cond_e

    .line 240
    .line 241
    invoke-static {p2}, Landroidx/recyclerview/widget/RecyclerView;->M(Landroid/view/View;)I

    .line 242
    .line 243
    .line 244
    move-result p2

    .line 245
    iget v4, p0, Lcom/apple/android/music/common/F0;->f:I

    .line 246
    .line 247
    if-lt p2, v4, :cond_e

    .line 248
    .line 249
    if-eq v4, v2, :cond_e

    .line 250
    .line 251
    if-eqz v3, :cond_d

    .line 252
    .line 253
    iget p2, p0, Lcom/apple/android/music/common/F0;->c:I

    .line 254
    .line 255
    iput p2, p1, Landroid/graphics/Rect;->right:I

    .line 256
    .line 257
    iget p0, p0, Lcom/apple/android/music/common/F0;->b:I

    .line 258
    .line 259
    iput p0, p1, Landroid/graphics/Rect;->left:I

    .line 260
    .line 261
    return-void

    .line 262
    :cond_d
    iget p2, p0, Lcom/apple/android/music/common/F0;->c:I

    .line 263
    .line 264
    iput p2, p1, Landroid/graphics/Rect;->left:I

    .line 265
    .line 266
    iget p0, p0, Lcom/apple/android/music/common/F0;->b:I

    .line 267
    .line 268
    iput p0, p1, Landroid/graphics/Rect;->right:I

    .line 269
    .line 270
    return-void

    .line 271
    :cond_e
    sget-object p2, Lcom/apple/android/music/common/F0$b;->END:Lcom/apple/android/music/common/F0$b;

    .line 272
    .line 273
    if-eq v0, p2, :cond_10

    .line 274
    .line 275
    sget-object v2, Lcom/apple/android/music/common/F0$b;->MIDDLE:Lcom/apple/android/music/common/F0$b;

    .line 276
    .line 277
    if-ne v0, v2, :cond_f

    .line 278
    .line 279
    goto :goto_6

    .line 280
    :cond_f
    return-void

    .line 281
    :cond_10
    :goto_6
    if-ne v0, p2, :cond_12

    .line 282
    .line 283
    if-eqz v3, :cond_11

    .line 284
    .line 285
    iget p2, p0, Lcom/apple/android/music/common/F0;->b:I

    .line 286
    .line 287
    iput p2, p1, Landroid/graphics/Rect;->left:I

    .line 288
    .line 289
    goto :goto_7

    .line 290
    :cond_11
    iget p2, p0, Lcom/apple/android/music/common/F0;->b:I

    .line 291
    .line 292
    iput p2, p1, Landroid/graphics/Rect;->right:I

    .line 293
    .line 294
    goto :goto_7

    .line 295
    :cond_12
    if-eqz v3, :cond_13

    .line 296
    .line 297
    add-int/2addr p3, p4

    .line 298
    iget-object p2, p0, Lcom/apple/android/music/common/F0;->h:[I

    .line 299
    .line 300
    aget p2, p2, p3

    .line 301
    .line 302
    iput p2, p1, Landroid/graphics/Rect;->left:I

    .line 303
    .line 304
    goto :goto_7

    .line 305
    :cond_13
    add-int/2addr p3, p4

    .line 306
    iget-object p2, p0, Lcom/apple/android/music/common/F0;->h:[I

    .line 307
    .line 308
    aget p2, p2, p3

    .line 309
    .line 310
    iput p2, p1, Landroid/graphics/Rect;->right:I

    .line 311
    .line 312
    :goto_7
    if-eqz v3, :cond_14

    .line 313
    .line 314
    iget p2, p0, Lcom/apple/android/music/common/F0;->d:I

    .line 315
    .line 316
    mul-int/lit8 p2, p2, 0x2

    .line 317
    .line 318
    sub-int/2addr p4, v1

    .line 319
    iget-object p0, p0, Lcom/apple/android/music/common/F0;->h:[I

    .line 320
    .line 321
    aget p0, p0, p4

    .line 322
    .line 323
    sub-int/2addr p2, p0

    .line 324
    iput p2, p1, Landroid/graphics/Rect;->right:I

    .line 325
    .line 326
    return-void

    .line 327
    :cond_14
    iget p2, p0, Lcom/apple/android/music/common/F0;->d:I

    .line 328
    .line 329
    mul-int/lit8 p2, p2, 0x2

    .line 330
    .line 331
    sub-int/2addr p4, v1

    .line 332
    iget-object p0, p0, Lcom/apple/android/music/common/F0;->h:[I

    .line 333
    .line 334
    aget p0, p0, p4

    .line 335
    .line 336
    sub-int/2addr p2, p0

    .line 337
    iput p2, p1, Landroid/graphics/Rect;->left:I

    .line 338
    .line 339
    return-void

    .line 340
    :cond_15
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 341
    .line 342
    const-string p1, "Bad layout params"

    .line 343
    .line 344
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 345
    .line 346
    .line 347
    throw p0
.end method

.method public final g(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$z;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final i(IIII)V
    .locals 6

    .line 1
    const/4 v0, 0x1

    .line 2
    iput p1, p0, Lcom/apple/android/music/common/F0;->a:I

    .line 3
    .line 4
    iput p2, p0, Lcom/apple/android/music/common/F0;->c:I

    .line 5
    .line 6
    iput p4, p0, Lcom/apple/android/music/common/F0;->b:I

    .line 7
    .line 8
    div-int/lit8 p3, p3, 0x2

    .line 9
    .line 10
    iput p3, p0, Lcom/apple/android/music/common/F0;->d:I

    .line 11
    .line 12
    iput p3, p0, Lcom/apple/android/music/common/F0;->e:I

    .line 13
    .line 14
    sget-object p1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 15
    .line 16
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    iget p1, p1, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 29
    .line 30
    iget p2, p0, Lcom/apple/android/music/common/F0;->a:I

    .line 31
    .line 32
    new-array p3, p2, [I

    .line 33
    .line 34
    iput-object p3, p0, Lcom/apple/android/music/common/F0;->h:[I

    .line 35
    .line 36
    const/4 p4, 0x0

    .line 37
    if-gt p2, v0, :cond_0

    .line 38
    .line 39
    iget p0, p0, Lcom/apple/android/music/common/F0;->b:I

    .line 40
    .line 41
    aput p0, p3, p4

    .line 42
    .line 43
    return-void

    .line 44
    :cond_0
    iget v1, p0, Lcom/apple/android/music/common/F0;->b:I

    .line 45
    .line 46
    mul-int/lit8 v2, v1, 0x2

    .line 47
    .line 48
    sub-int v2, p1, v2

    .line 49
    .line 50
    iget v3, p0, Lcom/apple/android/music/common/F0;->d:I

    .line 51
    .line 52
    mul-int/lit8 v4, v3, 0x2

    .line 53
    .line 54
    add-int/lit8 v5, p2, -0x1

    .line 55
    .line 56
    mul-int/2addr v5, v4

    .line 57
    sub-int/2addr v2, v5

    .line 58
    div-int/2addr v2, p2

    .line 59
    div-int/2addr p1, p2

    .line 60
    add-int/2addr v1, v2

    .line 61
    add-int/2addr v1, v3

    .line 62
    sub-int p2, p1, v1

    .line 63
    .line 64
    add-int/2addr p2, v3

    .line 65
    aput p2, p3, p4

    .line 66
    .line 67
    move p2, v0

    .line 68
    :goto_0
    iget p3, p0, Lcom/apple/android/music/common/F0;->a:I

    .line 69
    .line 70
    if-ge p2, p3, :cond_1

    .line 71
    .line 72
    iget p3, p0, Lcom/apple/android/music/common/F0;->d:I

    .line 73
    .line 74
    mul-int/lit8 p4, p3, 0x2

    .line 75
    .line 76
    add-int/2addr p4, v2

    .line 77
    add-int/2addr v1, p4

    .line 78
    iget-object p4, p0, Lcom/apple/android/music/common/F0;->h:[I

    .line 79
    .line 80
    add-int/lit8 v3, p2, 0x1

    .line 81
    .line 82
    mul-int v4, v3, p1

    .line 83
    .line 84
    sub-int/2addr v4, v1

    .line 85
    add-int/2addr v4, p3

    .line 86
    aput v4, p4, p2

    .line 87
    .line 88
    move p2, v3

    .line 89
    goto :goto_0

    .line 90
    :cond_1
    return-void
.end method

.method public final j(Landroid/content/Context;I)V
    .locals 2

    .line 1
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 2
    .line 3
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Lcom/apple/android/music/utils/f1;->j(Landroid/content/Context;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const v1, 0x7f0703f3

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getDimension(I)F

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    float-to-int v0, v0

    .line 25
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    const v1, 0x7f07013a

    .line 30
    .line 31
    .line 32
    invoke-virtual {p1, v1}, Landroid/content/res/Resources;->getDimension(I)F

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    float-to-int p1, p1

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    const v0, 0x7f0700e6

    .line 43
    .line 44
    .line 45
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getDimension(I)F

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    float-to-int v0, p1

    .line 50
    move p1, v0

    .line 51
    :goto_0
    invoke-virtual {p0, p2, p1, v0, p1}, Lcom/apple/android/music/common/F0;->i(IIII)V

    .line 52
    .line 53
    .line 54
    return-void
.end method
