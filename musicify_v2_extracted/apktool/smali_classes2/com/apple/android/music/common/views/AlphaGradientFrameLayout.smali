.class public Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;
.super Landroid/widget/FrameLayout;
.source "MusicApp"


# static fields
.field public static final p0:[I

.field public static final q0:[I


# instance fields
.field public H:I

.field public L:I

.field public M:I

.field public Q:F

.field public T:F

.field public U:Z

.field public V:Z

.field public W:Z

.field public a:[I

.field public a0:Z

.field public b:[I

.field public b0:I

.field public c:[I

.field public c0:I

.field public d:[I

.field public d0:I

.field public e:[F

.field public e0:I

.field public f:[F

.field public f0:Landroid/graphics/Paint;

.field public g:[F

.field public g0:Landroid/graphics/Paint;

.field public h:[F

.field public h0:Landroid/graphics/Paint;

.field public i0:Landroid/graphics/Paint;

.field public j:I

.field public j0:Landroid/graphics/Rect;

.field public k:I

.field public k0:Landroid/graphics/Rect;

.field public l:I

.field public l0:Landroid/graphics/RectF;

.field public m0:Landroid/graphics/RectF;

.field public n0:I

.field public o0:Landroid/graphics/Paint;

.field public x:I

.field public y:I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    const/high16 v1, -0x1000000

    .line 3
    .line 4
    filled-new-array {v0, v1}, [I

    .line 5
    .line 6
    .line 7
    move-result-object v2

    .line 8
    sput-object v2, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->p0:[I

    .line 9
    .line 10
    filled-new-array {v1, v0}, [I

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sput-object v0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->q0:[I

    .line 15
    .line 16
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    .line 2
    sget-object p1, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->p0:[I

    iput-object p1, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->a:[I

    .line 3
    sget-object v0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->q0:[I

    iput-object v0, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->b:[I

    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->c:[I

    .line 5
    iput-object v0, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->d:[I

    const/4 p1, -0x1

    .line 6
    iput p1, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->j:I

    iput p1, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->k:I

    iput p1, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->l:I

    iput p1, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->x:I

    .line 7
    iput p1, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->y:I

    iput p1, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->H:I

    iput p1, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->L:I

    iput p1, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->M:I

    const/4 p1, 0x0

    .line 8
    iput p1, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->Q:F

    .line 9
    iput p1, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->T:F

    const/4 p1, 0x0

    const/4 v0, 0x0

    .line 10
    invoke-virtual {p0, p1, v0}, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->a(Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    .line 11
    invoke-direct {p0, p1, p2}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 12
    sget-object p1, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->p0:[I

    iput-object p1, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->a:[I

    .line 13
    sget-object v0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->q0:[I

    iput-object v0, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->b:[I

    .line 14
    iput-object p1, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->c:[I

    .line 15
    iput-object v0, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->d:[I

    const/4 p1, -0x1

    .line 16
    iput p1, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->j:I

    iput p1, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->k:I

    iput p1, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->l:I

    iput p1, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->x:I

    .line 17
    iput p1, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->y:I

    iput p1, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->H:I

    iput p1, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->L:I

    iput p1, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->M:I

    const/4 p1, 0x0

    .line 18
    iput p1, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->Q:F

    .line 19
    iput p1, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->T:F

    const/4 p1, 0x0

    .line 20
    invoke-virtual {p0, p2, p1}, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->a(Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 1

    .line 21
    invoke-direct {p0, p1, p2, p3}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 22
    sget-object p1, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->p0:[I

    iput-object p1, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->a:[I

    .line 23
    sget-object v0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->q0:[I

    iput-object v0, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->b:[I

    .line 24
    iput-object p1, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->c:[I

    .line 25
    iput-object v0, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->d:[I

    const/4 p1, -0x1

    .line 26
    iput p1, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->j:I

    iput p1, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->k:I

    iput p1, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->l:I

    iput p1, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->x:I

    .line 27
    iput p1, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->y:I

    iput p1, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->H:I

    iput p1, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->L:I

    iput p1, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->M:I

    const/4 p1, 0x0

    .line 28
    iput p1, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->Q:F

    .line 29
    iput p1, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->T:F

    .line 30
    invoke-virtual {p0, p2, p3}, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->a(Landroid/util/AttributeSet;I)V

    return-void
.end method


# virtual methods
.method public final a(Landroid/util/AttributeSet;I)V
    .locals 6

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x1

    .line 10
    const/4 v2, 0x0

    .line 11
    invoke-static {v1, v2, v0}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    float-to-int v0, v0

    .line 16
    if-eqz p1, :cond_8

    .line 17
    .line 18
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    sget-object v3, Lcom/apple/android/music/P0;->a:[I

    .line 23
    .line 24
    const/4 v4, 0x0

    .line 25
    invoke-virtual {v2, p1, v3, p2, v4}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {p1, v4, v4}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 30
    .line 31
    .line 32
    move-result p2

    .line 33
    and-int/lit8 v2, p2, 0x1

    .line 34
    .line 35
    if-ne v2, v1, :cond_0

    .line 36
    .line 37
    move v2, v1

    .line 38
    goto :goto_0

    .line 39
    :cond_0
    move v2, v4

    .line 40
    :goto_0
    iput-boolean v2, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->U:Z

    .line 41
    .line 42
    and-int/lit8 v2, p2, 0x2

    .line 43
    .line 44
    const/4 v3, 0x2

    .line 45
    if-ne v2, v3, :cond_1

    .line 46
    .line 47
    move v2, v1

    .line 48
    goto :goto_1

    .line 49
    :cond_1
    move v2, v4

    .line 50
    :goto_1
    iput-boolean v2, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->V:Z

    .line 51
    .line 52
    and-int/lit8 v2, p2, 0x4

    .line 53
    .line 54
    const/4 v5, 0x4

    .line 55
    if-ne v2, v5, :cond_2

    .line 56
    .line 57
    move v2, v1

    .line 58
    goto :goto_2

    .line 59
    :cond_2
    move v2, v4

    .line 60
    :goto_2
    iput-boolean v2, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->W:Z

    .line 61
    .line 62
    const/16 v2, 0x8

    .line 63
    .line 64
    and-int/2addr p2, v2

    .line 65
    if-ne p2, v2, :cond_3

    .line 66
    .line 67
    move v4, v1

    .line 68
    :cond_3
    iput-boolean v4, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->a0:Z

    .line 69
    .line 70
    invoke-virtual {p1, v5, v0}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 71
    .line 72
    .line 73
    move-result p2

    .line 74
    iput p2, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->b0:I

    .line 75
    .line 76
    invoke-virtual {p1, v1, v0}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 77
    .line 78
    .line 79
    move-result p2

    .line 80
    iput p2, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->c0:I

    .line 81
    .line 82
    invoke-virtual {p1, v3, v0}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 83
    .line 84
    .line 85
    move-result p2

    .line 86
    iput p2, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->d0:I

    .line 87
    .line 88
    const/4 p2, 0x3

    .line 89
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 90
    .line 91
    .line 92
    move-result p2

    .line 93
    iput p2, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->e0:I

    .line 94
    .line 95
    iget-boolean v0, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->U:Z

    .line 96
    .line 97
    if-eqz v0, :cond_4

    .line 98
    .line 99
    iget v0, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->b0:I

    .line 100
    .line 101
    if-lez v0, :cond_4

    .line 102
    .line 103
    iget v0, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->n0:I

    .line 104
    .line 105
    or-int/2addr v0, v1

    .line 106
    iput v0, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->n0:I

    .line 107
    .line 108
    :cond_4
    iget-boolean v0, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->W:Z

    .line 109
    .line 110
    if-eqz v0, :cond_5

    .line 111
    .line 112
    iget v0, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->d0:I

    .line 113
    .line 114
    if-lez v0, :cond_5

    .line 115
    .line 116
    iget v0, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->n0:I

    .line 117
    .line 118
    or-int/2addr v0, v5

    .line 119
    iput v0, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->n0:I

    .line 120
    .line 121
    :cond_5
    iget-boolean v0, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->V:Z

    .line 122
    .line 123
    if-eqz v0, :cond_6

    .line 124
    .line 125
    iget v0, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->c0:I

    .line 126
    .line 127
    if-lez v0, :cond_6

    .line 128
    .line 129
    iget v0, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->n0:I

    .line 130
    .line 131
    or-int/2addr v0, v3

    .line 132
    iput v0, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->n0:I

    .line 133
    .line 134
    :cond_6
    iget-boolean v0, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->a0:Z

    .line 135
    .line 136
    if-eqz v0, :cond_7

    .line 137
    .line 138
    if-lez p2, :cond_7

    .line 139
    .line 140
    iget p2, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->n0:I

    .line 141
    .line 142
    or-int/2addr p2, v2

    .line 143
    iput p2, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->n0:I

    .line 144
    .line 145
    :cond_7
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 146
    .line 147
    .line 148
    goto :goto_3

    .line 149
    :cond_8
    iput v0, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->e0:I

    .line 150
    .line 151
    iput v0, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->d0:I

    .line 152
    .line 153
    iput v0, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->c0:I

    .line 154
    .line 155
    iput v0, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->b0:I

    .line 156
    .line 157
    :goto_3
    new-instance p1, Landroid/graphics/PorterDuffXfermode;

    .line 158
    .line 159
    sget-object p2, Landroid/graphics/PorterDuff$Mode;->DST_IN:Landroid/graphics/PorterDuff$Mode;

    .line 160
    .line 161
    invoke-direct {p1, p2}, Landroid/graphics/PorterDuffXfermode;-><init>(Landroid/graphics/PorterDuff$Mode;)V

    .line 162
    .line 163
    .line 164
    new-instance p2, Landroid/graphics/Paint;

    .line 165
    .line 166
    invoke-direct {p2, v1}, Landroid/graphics/Paint;-><init>(I)V

    .line 167
    .line 168
    .line 169
    iput-object p2, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->f0:Landroid/graphics/Paint;

    .line 170
    .line 171
    invoke-virtual {p2, p1}, Landroid/graphics/Paint;->setXfermode(Landroid/graphics/Xfermode;)Landroid/graphics/Xfermode;

    .line 172
    .line 173
    .line 174
    new-instance p2, Landroid/graphics/Paint;

    .line 175
    .line 176
    invoke-direct {p2, v1}, Landroid/graphics/Paint;-><init>(I)V

    .line 177
    .line 178
    .line 179
    iput-object p2, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->g0:Landroid/graphics/Paint;

    .line 180
    .line 181
    invoke-virtual {p2, p1}, Landroid/graphics/Paint;->setXfermode(Landroid/graphics/Xfermode;)Landroid/graphics/Xfermode;

    .line 182
    .line 183
    .line 184
    new-instance p2, Landroid/graphics/Paint;

    .line 185
    .line 186
    invoke-direct {p2, v1}, Landroid/graphics/Paint;-><init>(I)V

    .line 187
    .line 188
    .line 189
    iput-object p2, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->h0:Landroid/graphics/Paint;

    .line 190
    .line 191
    invoke-virtual {p2, p1}, Landroid/graphics/Paint;->setXfermode(Landroid/graphics/Xfermode;)Landroid/graphics/Xfermode;

    .line 192
    .line 193
    .line 194
    new-instance p2, Landroid/graphics/Paint;

    .line 195
    .line 196
    invoke-direct {p2, v1}, Landroid/graphics/Paint;-><init>(I)V

    .line 197
    .line 198
    .line 199
    iput-object p2, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->i0:Landroid/graphics/Paint;

    .line 200
    .line 201
    invoke-virtual {p2, p1}, Landroid/graphics/Paint;->setXfermode(Landroid/graphics/Xfermode;)Landroid/graphics/Xfermode;

    .line 202
    .line 203
    .line 204
    new-instance p1, Landroid/graphics/Rect;

    .line 205
    .line 206
    invoke-direct {p1}, Landroid/graphics/Rect;-><init>()V

    .line 207
    .line 208
    .line 209
    iput-object p1, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->j0:Landroid/graphics/Rect;

    .line 210
    .line 211
    new-instance p1, Landroid/graphics/RectF;

    .line 212
    .line 213
    invoke-direct {p1}, Landroid/graphics/RectF;-><init>()V

    .line 214
    .line 215
    .line 216
    iput-object p1, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->l0:Landroid/graphics/RectF;

    .line 217
    .line 218
    new-instance p1, Landroid/graphics/Rect;

    .line 219
    .line 220
    invoke-direct {p1}, Landroid/graphics/Rect;-><init>()V

    .line 221
    .line 222
    .line 223
    iput-object p1, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->k0:Landroid/graphics/Rect;

    .line 224
    .line 225
    new-instance p1, Landroid/graphics/RectF;

    .line 226
    .line 227
    invoke-direct {p1}, Landroid/graphics/RectF;-><init>()V

    .line 228
    .line 229
    .line 230
    iput-object p1, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->m0:Landroid/graphics/RectF;

    .line 231
    .line 232
    return-void
.end method

.method public final b([I[F)V
    .locals 3

    .line 1
    array-length v0, p1

    .line 2
    const/4 v1, 0x2

    .line 3
    if-lt v0, v1, :cond_2

    .line 4
    .line 5
    array-length v0, p1

    .line 6
    array-length v2, p2

    .line 7
    if-ne v0, v2, :cond_1

    .line 8
    .line 9
    iput-object p1, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->b:[I

    .line 10
    .line 11
    iput-object p2, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->f:[F

    .line 12
    .line 13
    iget p1, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->n0:I

    .line 14
    .line 15
    or-int/2addr p1, v1

    .line 16
    iput p1, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->n0:I

    .line 17
    .line 18
    if-eqz p1, :cond_0

    .line 19
    .line 20
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void

    .line 24
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 25
    .line 26
    const-string p1, "color and position arrays must be of equal length"

    .line 27
    .line 28
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    throw p0

    .line 32
    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 33
    .line 34
    const-string p1, "needs >= 2 number of colors"

    .line 35
    .line 36
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    throw p0
.end method

.method public final c([I[F)V
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const v1, 0x7f050016

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const-string v1, "needs >= 2 number of colors"

    .line 13
    .line 14
    const-string v2, "color and position arrays must be of equal length"

    .line 15
    .line 16
    const/4 v3, 0x2

    .line 17
    if-eqz v0, :cond_3

    .line 18
    .line 19
    array-length v0, p1

    .line 20
    if-lt v0, v3, :cond_2

    .line 21
    .line 22
    if-eqz p2, :cond_1

    .line 23
    .line 24
    array-length v0, p1

    .line 25
    array-length v1, p2

    .line 26
    if-ne v0, v1, :cond_0

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 30
    .line 31
    invoke-direct {p0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    throw p0

    .line 35
    :cond_1
    :goto_0
    iput-object p1, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->c:[I

    .line 36
    .line 37
    iput-object p2, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->g:[F

    .line 38
    .line 39
    iget p1, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->n0:I

    .line 40
    .line 41
    or-int/lit8 p1, p1, 0x4

    .line 42
    .line 43
    iput p1, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->n0:I

    .line 44
    .line 45
    if-eqz p1, :cond_6

    .line 46
    .line 47
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 52
    .line 53
    invoke-direct {p0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw p0

    .line 57
    :cond_3
    array-length v0, p1

    .line 58
    if-lt v0, v3, :cond_7

    .line 59
    .line 60
    if-eqz p2, :cond_5

    .line 61
    .line 62
    array-length v0, p1

    .line 63
    array-length v1, p2

    .line 64
    if-ne v0, v1, :cond_4

    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_4
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 68
    .line 69
    invoke-direct {p0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    throw p0

    .line 73
    :cond_5
    :goto_1
    iput-object p1, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->d:[I

    .line 74
    .line 75
    iput-object p2, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->h:[F

    .line 76
    .line 77
    iget p1, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->n0:I

    .line 78
    .line 79
    or-int/lit8 p1, p1, 0x8

    .line 80
    .line 81
    iput p1, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->n0:I

    .line 82
    .line 83
    if-eqz p1, :cond_6

    .line 84
    .line 85
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 86
    .line 87
    .line 88
    :cond_6
    return-void

    .line 89
    :cond_7
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 90
    .line 91
    invoke-direct {p0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    throw p0
.end method

.method public final d(II)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->b0:I

    .line 2
    .line 3
    if-eq v0, p1, :cond_0

    .line 4
    .line 5
    iput p1, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->b0:I

    .line 6
    .line 7
    iget p1, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->n0:I

    .line 8
    .line 9
    or-int/lit8 p1, p1, 0x1

    .line 10
    .line 11
    iput p1, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->n0:I

    .line 12
    .line 13
    :cond_0
    iget p1, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->d0:I

    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    if-eqz p1, :cond_1

    .line 17
    .line 18
    iput v0, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->d0:I

    .line 19
    .line 20
    iget p1, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->n0:I

    .line 21
    .line 22
    or-int/lit8 p1, p1, 0x4

    .line 23
    .line 24
    iput p1, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->n0:I

    .line 25
    .line 26
    :cond_1
    iget p1, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->c0:I

    .line 27
    .line 28
    if-eq p1, p2, :cond_2

    .line 29
    .line 30
    iput p2, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->c0:I

    .line 31
    .line 32
    iget p1, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->n0:I

    .line 33
    .line 34
    or-int/lit8 p1, p1, 0x2

    .line 35
    .line 36
    iput p1, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->n0:I

    .line 37
    .line 38
    :cond_2
    iget p1, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->e0:I

    .line 39
    .line 40
    if-eqz p1, :cond_3

    .line 41
    .line 42
    iput v0, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->e0:I

    .line 43
    .line 44
    iget p1, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->n0:I

    .line 45
    .line 46
    or-int/lit8 p1, p1, 0x8

    .line 47
    .line 48
    iput p1, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->n0:I

    .line 49
    .line 50
    :cond_3
    iget p1, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->n0:I

    .line 51
    .line 52
    if-eqz p1, :cond_4

    .line 53
    .line 54
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 55
    .line 56
    .line 57
    :cond_4
    return-void
.end method

.method public final dispatchDraw(Landroid/graphics/Canvas;)V
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    iget-boolean v3, v0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->U:Z

    .line 12
    .line 13
    const/4 v8, 0x0

    .line 14
    const/4 v9, 0x1

    .line 15
    if-nez v3, :cond_1

    .line 16
    .line 17
    iget-boolean v3, v0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->V:Z

    .line 18
    .line 19
    if-nez v3, :cond_1

    .line 20
    .line 21
    iget-boolean v3, v0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->W:Z

    .line 22
    .line 23
    if-nez v3, :cond_1

    .line 24
    .line 25
    iget-boolean v3, v0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->a0:Z

    .line 26
    .line 27
    if-eqz v3, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    move v3, v8

    .line 31
    goto :goto_1

    .line 32
    :cond_1
    :goto_0
    move v3, v9

    .line 33
    :goto_1
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 34
    .line 35
    .line 36
    move-result v4

    .line 37
    const/16 v5, 0x8

    .line 38
    .line 39
    if-eq v4, v5, :cond_2

    .line 40
    .line 41
    if-eqz v1, :cond_2

    .line 42
    .line 43
    if-eqz v2, :cond_2

    .line 44
    .line 45
    if-nez v3, :cond_3

    .line 46
    .line 47
    :cond_2
    move-object/from16 v1, p1

    .line 48
    .line 49
    goto/16 :goto_4

    .line 50
    .line 51
    :cond_3
    iget v1, v0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->n0:I

    .line 52
    .line 53
    and-int/lit8 v2, v1, 0x1

    .line 54
    .line 55
    if-ne v2, v9, :cond_4

    .line 56
    .line 57
    and-int/lit8 v1, v1, -0x2

    .line 58
    .line 59
    iput v1, v0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->n0:I

    .line 60
    .line 61
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    invoke-virtual {v0}, Landroid/view/View;->getPaddingTop()I

    .line 66
    .line 67
    .line 68
    move-result v2

    .line 69
    sub-int/2addr v1, v2

    .line 70
    invoke-virtual {v0}, Landroid/view/View;->getPaddingBottom()I

    .line 71
    .line 72
    .line 73
    move-result v2

    .line 74
    sub-int/2addr v1, v2

    .line 75
    iget v2, v0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->b0:I

    .line 76
    .line 77
    invoke-static {v2, v1}, Ljava/lang/Math;->min(II)I

    .line 78
    .line 79
    .line 80
    move-result v1

    .line 81
    invoke-virtual {v0}, Landroid/view/View;->getPaddingLeft()I

    .line 82
    .line 83
    .line 84
    move-result v2

    .line 85
    invoke-virtual {v0}, Landroid/view/View;->getPaddingTop()I

    .line 86
    .line 87
    .line 88
    move-result v3

    .line 89
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 90
    .line 91
    .line 92
    move-result v4

    .line 93
    invoke-virtual {v0}, Landroid/view/View;->getPaddingRight()I

    .line 94
    .line 95
    .line 96
    move-result v6

    .line 97
    sub-int/2addr v4, v6

    .line 98
    add-int/2addr v1, v3

    .line 99
    iget-object v6, v0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->j0:Landroid/graphics/Rect;

    .line 100
    .line 101
    invoke-virtual {v6, v2, v3, v4, v1}, Landroid/graphics/Rect;->set(IIII)V

    .line 102
    .line 103
    .line 104
    new-instance v10, Landroid/graphics/LinearGradient;

    .line 105
    .line 106
    int-to-float v11, v2

    .line 107
    int-to-float v12, v3

    .line 108
    int-to-float v14, v1

    .line 109
    iget-object v15, v0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->a:[I

    .line 110
    .line 111
    iget-object v1, v0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->e:[F

    .line 112
    .line 113
    sget-object v17, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    .line 114
    .line 115
    move v13, v11

    .line 116
    move-object/from16 v16, v1

    .line 117
    .line 118
    invoke-direct/range {v10 .. v17}, Landroid/graphics/LinearGradient;-><init>(FFFF[I[FLandroid/graphics/Shader$TileMode;)V

    .line 119
    .line 120
    .line 121
    iget-object v1, v0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->f0:Landroid/graphics/Paint;

    .line 122
    .line 123
    invoke-virtual {v1, v10}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 124
    .line 125
    .line 126
    :cond_4
    iget v1, v0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->n0:I

    .line 127
    .line 128
    and-int/lit8 v2, v1, 0x4

    .line 129
    .line 130
    const/4 v3, -0x1

    .line 131
    const/4 v4, 0x4

    .line 132
    if-ne v2, v4, :cond_9

    .line 133
    .line 134
    and-int/lit8 v1, v1, -0x5

    .line 135
    .line 136
    iput v1, v0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->n0:I

    .line 137
    .line 138
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 139
    .line 140
    .line 141
    move-result v1

    .line 142
    invoke-virtual {v0}, Landroid/view/View;->getPaddingLeft()I

    .line 143
    .line 144
    .line 145
    move-result v2

    .line 146
    sub-int/2addr v1, v2

    .line 147
    invoke-virtual {v0}, Landroid/view/View;->getPaddingRight()I

    .line 148
    .line 149
    .line 150
    move-result v2

    .line 151
    sub-int/2addr v1, v2

    .line 152
    iget v2, v0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->d0:I

    .line 153
    .line 154
    invoke-static {v2, v1}, Ljava/lang/Math;->min(II)I

    .line 155
    .line 156
    .line 157
    move-result v1

    .line 158
    iget v2, v0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->l:I

    .line 159
    .line 160
    if-ne v2, v3, :cond_5

    .line 161
    .line 162
    invoke-virtual {v0}, Landroid/view/View;->getPaddingLeft()I

    .line 163
    .line 164
    .line 165
    move-result v2

    .line 166
    :cond_5
    iget v4, v0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->j:I

    .line 167
    .line 168
    if-ne v4, v3, :cond_6

    .line 169
    .line 170
    invoke-virtual {v0}, Landroid/view/View;->getPaddingTop()I

    .line 171
    .line 172
    .line 173
    move-result v4

    .line 174
    :cond_6
    iget v6, v0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->x:I

    .line 175
    .line 176
    if-ne v6, v3, :cond_7

    .line 177
    .line 178
    add-int v6, v2, v1

    .line 179
    .line 180
    :cond_7
    iget v1, v0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->k:I

    .line 181
    .line 182
    if-ne v1, v3, :cond_8

    .line 183
    .line 184
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 185
    .line 186
    .line 187
    move-result v1

    .line 188
    invoke-virtual {v0}, Landroid/view/View;->getPaddingBottom()I

    .line 189
    .line 190
    .line 191
    move-result v7

    .line 192
    sub-int/2addr v1, v7

    .line 193
    :cond_8
    iget-object v7, v0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->l0:Landroid/graphics/RectF;

    .line 194
    .line 195
    int-to-float v11, v2

    .line 196
    int-to-float v12, v4

    .line 197
    int-to-float v13, v6

    .line 198
    int-to-float v1, v1

    .line 199
    invoke-virtual {v7, v11, v12, v13, v1}, Landroid/graphics/RectF;->set(FFFF)V

    .line 200
    .line 201
    .line 202
    new-instance v10, Landroid/graphics/LinearGradient;

    .line 203
    .line 204
    iget-object v15, v0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->c:[I

    .line 205
    .line 206
    iget-object v1, v0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->g:[F

    .line 207
    .line 208
    sget-object v17, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    .line 209
    .line 210
    move v14, v12

    .line 211
    move-object/from16 v16, v1

    .line 212
    .line 213
    invoke-direct/range {v10 .. v17}, Landroid/graphics/LinearGradient;-><init>(FFFF[I[FLandroid/graphics/Shader$TileMode;)V

    .line 214
    .line 215
    .line 216
    iget-object v1, v0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->h0:Landroid/graphics/Paint;

    .line 217
    .line 218
    invoke-virtual {v1, v10}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 219
    .line 220
    .line 221
    :cond_9
    iget v1, v0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->n0:I

    .line 222
    .line 223
    and-int/lit8 v2, v1, 0x2

    .line 224
    .line 225
    const/4 v4, 0x2

    .line 226
    if-ne v2, v4, :cond_a

    .line 227
    .line 228
    and-int/lit8 v1, v1, -0x3

    .line 229
    .line 230
    iput v1, v0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->n0:I

    .line 231
    .line 232
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 233
    .line 234
    .line 235
    move-result v1

    .line 236
    invoke-virtual {v0}, Landroid/view/View;->getPaddingTop()I

    .line 237
    .line 238
    .line 239
    move-result v2

    .line 240
    sub-int/2addr v1, v2

    .line 241
    invoke-virtual {v0}, Landroid/view/View;->getPaddingBottom()I

    .line 242
    .line 243
    .line 244
    move-result v2

    .line 245
    sub-int/2addr v1, v2

    .line 246
    iget v2, v0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->c0:I

    .line 247
    .line 248
    invoke-static {v2, v1}, Ljava/lang/Math;->min(II)I

    .line 249
    .line 250
    .line 251
    move-result v2

    .line 252
    invoke-virtual {v0}, Landroid/view/View;->getPaddingLeft()I

    .line 253
    .line 254
    .line 255
    move-result v4

    .line 256
    invoke-virtual {v0}, Landroid/view/View;->getPaddingTop()I

    .line 257
    .line 258
    .line 259
    move-result v6

    .line 260
    add-int/2addr v6, v1

    .line 261
    sub-int/2addr v6, v2

    .line 262
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 263
    .line 264
    .line 265
    move-result v1

    .line 266
    invoke-virtual {v0}, Landroid/view/View;->getPaddingRight()I

    .line 267
    .line 268
    .line 269
    move-result v7

    .line 270
    sub-int/2addr v1, v7

    .line 271
    add-int/2addr v2, v6

    .line 272
    iget-object v7, v0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->k0:Landroid/graphics/Rect;

    .line 273
    .line 274
    invoke-virtual {v7, v4, v6, v1, v2}, Landroid/graphics/Rect;->set(IIII)V

    .line 275
    .line 276
    .line 277
    new-instance v10, Landroid/graphics/LinearGradient;

    .line 278
    .line 279
    int-to-float v11, v4

    .line 280
    int-to-float v12, v6

    .line 281
    int-to-float v14, v2

    .line 282
    iget-object v15, v0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->b:[I

    .line 283
    .line 284
    iget-object v1, v0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->f:[F

    .line 285
    .line 286
    sget-object v17, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    .line 287
    .line 288
    move v13, v11

    .line 289
    move-object/from16 v16, v1

    .line 290
    .line 291
    invoke-direct/range {v10 .. v17}, Landroid/graphics/LinearGradient;-><init>(FFFF[I[FLandroid/graphics/Shader$TileMode;)V

    .line 292
    .line 293
    .line 294
    iget-object v1, v0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->g0:Landroid/graphics/Paint;

    .line 295
    .line 296
    invoke-virtual {v1, v10}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 297
    .line 298
    .line 299
    :cond_a
    iget v1, v0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->n0:I

    .line 300
    .line 301
    and-int/lit8 v2, v1, 0x8

    .line 302
    .line 303
    if-ne v2, v5, :cond_f

    .line 304
    .line 305
    and-int/lit8 v1, v1, -0x9

    .line 306
    .line 307
    iput v1, v0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->n0:I

    .line 308
    .line 309
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 310
    .line 311
    .line 312
    move-result v1

    .line 313
    invoke-virtual {v0}, Landroid/view/View;->getPaddingLeft()I

    .line 314
    .line 315
    .line 316
    move-result v2

    .line 317
    sub-int/2addr v1, v2

    .line 318
    invoke-virtual {v0}, Landroid/view/View;->getPaddingRight()I

    .line 319
    .line 320
    .line 321
    move-result v2

    .line 322
    sub-int/2addr v1, v2

    .line 323
    iget v2, v0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->e0:I

    .line 324
    .line 325
    invoke-static {v2, v1}, Ljava/lang/Math;->min(II)I

    .line 326
    .line 327
    .line 328
    move-result v2

    .line 329
    iget v4, v0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->L:I

    .line 330
    .line 331
    if-ne v4, v3, :cond_b

    .line 332
    .line 333
    invoke-virtual {v0}, Landroid/view/View;->getPaddingLeft()I

    .line 334
    .line 335
    .line 336
    move-result v4

    .line 337
    add-int/2addr v4, v1

    .line 338
    sub-int/2addr v4, v2

    .line 339
    :cond_b
    iget v1, v0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->y:I

    .line 340
    .line 341
    if-ne v1, v3, :cond_c

    .line 342
    .line 343
    invoke-virtual {v0}, Landroid/view/View;->getPaddingTop()I

    .line 344
    .line 345
    .line 346
    move-result v1

    .line 347
    :cond_c
    iget v5, v0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->M:I

    .line 348
    .line 349
    if-ne v5, v3, :cond_d

    .line 350
    .line 351
    add-int v5, v4, v2

    .line 352
    .line 353
    :cond_d
    iget v2, v0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->H:I

    .line 354
    .line 355
    if-ne v2, v3, :cond_e

    .line 356
    .line 357
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 358
    .line 359
    .line 360
    move-result v2

    .line 361
    invoke-virtual {v0}, Landroid/view/View;->getPaddingBottom()I

    .line 362
    .line 363
    .line 364
    move-result v3

    .line 365
    sub-int/2addr v2, v3

    .line 366
    :cond_e
    iget-object v3, v0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->m0:Landroid/graphics/RectF;

    .line 367
    .line 368
    int-to-float v11, v4

    .line 369
    int-to-float v12, v1

    .line 370
    int-to-float v13, v5

    .line 371
    int-to-float v1, v2

    .line 372
    invoke-virtual {v3, v11, v12, v13, v1}, Landroid/graphics/RectF;->set(FFFF)V

    .line 373
    .line 374
    .line 375
    new-instance v10, Landroid/graphics/LinearGradient;

    .line 376
    .line 377
    iget-object v15, v0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->d:[I

    .line 378
    .line 379
    iget-object v1, v0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->h:[F

    .line 380
    .line 381
    sget-object v17, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    .line 382
    .line 383
    move v14, v12

    .line 384
    move-object/from16 v16, v1

    .line 385
    .line 386
    invoke-direct/range {v10 .. v17}, Landroid/graphics/LinearGradient;-><init>(FFFF[I[FLandroid/graphics/Shader$TileMode;)V

    .line 387
    .line 388
    .line 389
    iget-object v1, v0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->i0:Landroid/graphics/Paint;

    .line 390
    .line 391
    invoke-virtual {v1, v10}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 392
    .line 393
    .line 394
    :cond_f
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 395
    .line 396
    .line 397
    move-result v1

    .line 398
    int-to-float v4, v1

    .line 399
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 400
    .line 401
    .line 402
    move-result v1

    .line 403
    int-to-float v5, v1

    .line 404
    iget-object v6, v0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->o0:Landroid/graphics/Paint;

    .line 405
    .line 406
    const/16 v7, 0x1f

    .line 407
    .line 408
    const/4 v2, 0x0

    .line 409
    const/4 v3, 0x0

    .line 410
    move-object/from16 v1, p1

    .line 411
    .line 412
    invoke-virtual/range {v1 .. v7}, Landroid/graphics/Canvas;->saveLayer(FFFFLandroid/graphics/Paint;I)I

    .line 413
    .line 414
    .line 415
    move-result v2

    .line 416
    invoke-super/range {p0 .. p1}, Landroid/view/View;->dispatchDraw(Landroid/graphics/Canvas;)V

    .line 417
    .line 418
    .line 419
    iget-boolean v3, v0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->U:Z

    .line 420
    .line 421
    if-eqz v3, :cond_10

    .line 422
    .line 423
    iget v3, v0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->b0:I

    .line 424
    .line 425
    if-lez v3, :cond_10

    .line 426
    .line 427
    iget-object v3, v0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->j0:Landroid/graphics/Rect;

    .line 428
    .line 429
    iget-object v4, v0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->f0:Landroid/graphics/Paint;

    .line 430
    .line 431
    invoke-virtual {v1, v3, v4}, Landroid/graphics/Canvas;->drawRect(Landroid/graphics/Rect;Landroid/graphics/Paint;)V

    .line 432
    .line 433
    .line 434
    :cond_10
    iget-boolean v3, v0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->V:Z

    .line 435
    .line 436
    if-eqz v3, :cond_11

    .line 437
    .line 438
    iget v3, v0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->c0:I

    .line 439
    .line 440
    if-lez v3, :cond_11

    .line 441
    .line 442
    iget-object v3, v0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->k0:Landroid/graphics/Rect;

    .line 443
    .line 444
    iget-object v4, v0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->g0:Landroid/graphics/Paint;

    .line 445
    .line 446
    invoke-virtual {v1, v3, v4}, Landroid/graphics/Canvas;->drawRect(Landroid/graphics/Rect;Landroid/graphics/Paint;)V

    .line 447
    .line 448
    .line 449
    :cond_11
    iget v3, v0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->l:I

    .line 450
    .line 451
    iget v4, v0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->x:I

    .line 452
    .line 453
    if-ge v3, v4, :cond_13

    .line 454
    .line 455
    iget v3, v0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->j:I

    .line 456
    .line 457
    iget v4, v0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->k:I

    .line 458
    .line 459
    if-lt v3, v4, :cond_12

    .line 460
    .line 461
    goto :goto_2

    .line 462
    :cond_12
    move v3, v8

    .line 463
    goto :goto_3

    .line 464
    :cond_13
    :goto_2
    move v3, v9

    .line 465
    :goto_3
    iget-boolean v4, v0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->W:Z

    .line 466
    .line 467
    if-eqz v4, :cond_15

    .line 468
    .line 469
    iget v4, v0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->d0:I

    .line 470
    .line 471
    if-gtz v4, :cond_14

    .line 472
    .line 473
    if-nez v3, :cond_15

    .line 474
    .line 475
    :cond_14
    iget-object v3, v0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->l0:Landroid/graphics/RectF;

    .line 476
    .line 477
    iget v4, v0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->Q:F

    .line 478
    .line 479
    iget-object v5, v0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->h0:Landroid/graphics/Paint;

    .line 480
    .line 481
    invoke-virtual {v1, v3, v4, v4, v5}, Landroid/graphics/Canvas;->drawRoundRect(Landroid/graphics/RectF;FFLandroid/graphics/Paint;)V

    .line 482
    .line 483
    .line 484
    :cond_15
    iget v3, v0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->L:I

    .line 485
    .line 486
    iget v4, v0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->M:I

    .line 487
    .line 488
    if-ge v3, v4, :cond_16

    .line 489
    .line 490
    iget v3, v0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->y:I

    .line 491
    .line 492
    iget v4, v0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->H:I

    .line 493
    .line 494
    if-lt v3, v4, :cond_17

    .line 495
    .line 496
    :cond_16
    move v8, v9

    .line 497
    :cond_17
    iget-boolean v3, v0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->a0:Z

    .line 498
    .line 499
    if-eqz v3, :cond_19

    .line 500
    .line 501
    iget v3, v0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->e0:I

    .line 502
    .line 503
    if-gtz v3, :cond_18

    .line 504
    .line 505
    if-nez v8, :cond_19

    .line 506
    .line 507
    :cond_18
    iget-object v3, v0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->m0:Landroid/graphics/RectF;

    .line 508
    .line 509
    iget v4, v0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->T:F

    .line 510
    .line 511
    iget-object v0, v0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->i0:Landroid/graphics/Paint;

    .line 512
    .line 513
    invoke-virtual {v1, v3, v4, v4, v0}, Landroid/graphics/Canvas;->drawRoundRect(Landroid/graphics/RectF;FFLandroid/graphics/Paint;)V

    .line 514
    .line 515
    .line 516
    :cond_19
    invoke-virtual {v1, v2}, Landroid/graphics/Canvas;->restoreToCount(I)V

    .line 517
    .line 518
    .line 519
    return-void

    .line 520
    :goto_4
    invoke-super/range {p0 .. p1}, Landroid/view/View;->dispatchDraw(Landroid/graphics/Canvas;)V

    .line 521
    .line 522
    .line 523
    return-void
.end method

.method public getBottomFadeColors()[I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->b:[I

    .line 2
    .line 3
    return-object p0
.end method

.method public getBottomFadePositions()[F
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->f:[F

    .line 2
    .line 3
    return-object p0
.end method

.method public getEndFadeColors()[I
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const v1, 0x7f050016

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->getLeftFadeColors()[I

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0

    .line 19
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->getRightFadeColors()[I

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0
.end method

.method public getEndFadePositions()[F
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const v1, 0x7f050016

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->getLeftFadePositions()[F

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0

    .line 19
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->getRightFadePositions()[F

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0
.end method

.method public getFadeSizes()Landroid/graphics/Rect;
    .locals 4

    .line 1
    new-instance v0, Landroid/graphics/Rect;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->d0:I

    .line 4
    .line 5
    iget v2, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->b0:I

    .line 6
    .line 7
    iget v3, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->e0:I

    .line 8
    .line 9
    iget p0, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->c0:I

    .line 10
    .line 11
    invoke-direct {v0, v1, v2, v3, p0}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method

.method public getLeftFadeColors()[I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->c:[I

    .line 2
    .line 3
    return-object p0
.end method

.method public getLeftFadePositions()[F
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->g:[F

    .line 2
    .line 3
    return-object p0
.end method

.method public getRightFadeColors()[I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->d:[I

    .line 2
    .line 3
    return-object p0
.end method

.method public getRightFadePositions()[F
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->h:[F

    .line 2
    .line 3
    return-object p0
.end method

.method public getTopFadeColors()[I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->a:[I

    .line 2
    .line 3
    return-object p0
.end method

.method public getTopFadePositions()[F
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->e:[F

    .line 2
    .line 3
    return-object p0
.end method

.method public final onSizeChanged(IIII)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroid/view/View;->onSizeChanged(IIII)V

    .line 2
    .line 3
    .line 4
    if-eq p1, p3, :cond_0

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->n0:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0xc

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->n0:I

    .line 11
    .line 12
    :cond_0
    if-eq p2, p4, :cond_1

    .line 13
    .line 14
    iget p1, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->n0:I

    .line 15
    .line 16
    or-int/lit8 p1, p1, 0x3

    .line 17
    .line 18
    iput p1, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->n0:I

    .line 19
    .line 20
    :cond_1
    return-void
.end method

.method public setCanvasLayerPaint(Landroid/graphics/Paint;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->o0:Landroid/graphics/Paint;

    .line 2
    .line 3
    return-void
.end method

.method public setEndGradientCornerRadius(F)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const v1, 0x7f050016

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->setLeftGradientCornerRadius(F)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->setRightGradientCornerRadius(F)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public setFadeSizeEnd(I)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const v1, 0x7f050016

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    iget v0, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->d0:I

    .line 15
    .line 16
    if-eq v0, p1, :cond_1

    .line 17
    .line 18
    iput p1, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->d0:I

    .line 19
    .line 20
    iget p1, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->n0:I

    .line 21
    .line 22
    or-int/lit8 p1, p1, 0x4

    .line 23
    .line 24
    iput p1, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->n0:I

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    iget v0, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->e0:I

    .line 28
    .line 29
    if-eq v0, p1, :cond_1

    .line 30
    .line 31
    iput p1, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->e0:I

    .line 32
    .line 33
    iget p1, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->n0:I

    .line 34
    .line 35
    or-int/lit8 p1, p1, 0x8

    .line 36
    .line 37
    iput p1, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->n0:I

    .line 38
    .line 39
    :cond_1
    :goto_0
    iget p1, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->n0:I

    .line 40
    .line 41
    if-eqz p1, :cond_2

    .line 42
    .line 43
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 44
    .line 45
    .line 46
    :cond_2
    return-void
.end method

.method public setLeftGradientCornerRadius(F)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->Q:F

    .line 2
    .line 3
    cmpl-float v0, v0, p1

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->Q:F

    .line 8
    .line 9
    iget p1, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->n0:I

    .line 10
    .line 11
    or-int/lit8 p1, p1, 0x4

    .line 12
    .line 13
    iput p1, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->n0:I

    .line 14
    .line 15
    :cond_0
    iget p1, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->n0:I

    .line 16
    .line 17
    if-eqz p1, :cond_1

    .line 18
    .line 19
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 20
    .line 21
    .line 22
    :cond_1
    return-void
.end method

.method public final setPadding(IIII)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eq v0, p1, :cond_0

    .line 6
    .line 7
    iget v0, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->n0:I

    .line 8
    .line 9
    or-int/lit8 v0, v0, 0x4

    .line 10
    .line 11
    iput v0, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->n0:I

    .line 12
    .line 13
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eq v0, p2, :cond_1

    .line 18
    .line 19
    iget v0, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->n0:I

    .line 20
    .line 21
    or-int/lit8 v0, v0, 0x1

    .line 22
    .line 23
    iput v0, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->n0:I

    .line 24
    .line 25
    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eq v0, p3, :cond_2

    .line 30
    .line 31
    iget v0, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->n0:I

    .line 32
    .line 33
    or-int/lit8 v0, v0, 0x8

    .line 34
    .line 35
    iput v0, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->n0:I

    .line 36
    .line 37
    :cond_2
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-eq v0, p4, :cond_3

    .line 42
    .line 43
    iget v0, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->n0:I

    .line 44
    .line 45
    or-int/lit8 v0, v0, 0x2

    .line 46
    .line 47
    iput v0, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->n0:I

    .line 48
    .line 49
    :cond_3
    invoke-super {p0, p1, p2, p3, p4}, Landroid/view/View;->setPadding(IIII)V

    .line 50
    .line 51
    .line 52
    return-void
.end method

.method public setRightGradientCornerRadius(F)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->T:F

    .line 2
    .line 3
    cmpl-float v0, v0, p1

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->T:F

    .line 8
    .line 9
    iget p1, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->n0:I

    .line 10
    .line 11
    or-int/lit8 p1, p1, 0x8

    .line 12
    .line 13
    iput p1, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->n0:I

    .line 14
    .line 15
    :cond_0
    iget p1, p0, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->n0:I

    .line 16
    .line 17
    if-eqz p1, :cond_1

    .line 18
    .line 19
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 20
    .line 21
    .line 22
    :cond_1
    return-void
.end method
