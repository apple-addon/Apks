.class public final Li7/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LIc/m;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LIc/m<",
        "Landroid/graphics/Bitmap;",
        ">;"
    }
.end annotation


# static fields
.field public static final d:[B


# instance fields
.field public b:I

.field public c:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-string v0, "com.apple.android.music.cache.FitCenterCropToViewTransformation"

    .line 2
    .line 3
    sget-object v1, LIc/f;->a:Ljava/nio/charset/Charset;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sput-object v0, Li7/c;->d:[B

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a(Landroid/content/Context;LKc/v;II)LKc/v;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "LKc/v<",
            "Landroid/graphics/Bitmap;",
            ">;II)",
            "LKc/v<",
            "Landroid/graphics/Bitmap;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Lcom/bumptech/glide/c;->a(Landroid/content/Context;)Lcom/bumptech/glide/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v0, v0, Lcom/bumptech/glide/c;->a:LLc/b;

    .line 6
    .line 7
    invoke-interface {p2}, LKc/v;->get()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    check-cast v1, Landroid/graphics/Bitmap;

    .line 12
    .line 13
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    int-to-float v2, v2

    .line 18
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 19
    .line 20
    .line 21
    move-result v3

    .line 22
    int-to-float v3, v3

    .line 23
    div-float/2addr v2, v3

    .line 24
    int-to-float v3, p3

    .line 25
    int-to-float v4, p4

    .line 26
    div-float/2addr v3, v4

    .line 27
    const/high16 v5, 0x3f800000    # 1.0f

    .line 28
    .line 29
    cmpg-float v2, v2, v5

    .line 30
    .line 31
    if-gtz v2, :cond_0

    .line 32
    .line 33
    cmpl-float v2, v3, v5

    .line 34
    .line 35
    if-lez v2, :cond_0

    .line 36
    .line 37
    new-instance p0, LRc/r;

    .line 38
    .line 39
    invoke-direct {p0}, LRc/f;-><init>()V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 43
    .line 44
    .line 45
    move-result-object p4

    .line 46
    sget v0, LL8/a;->q:I

    .line 47
    .line 48
    const v0, 0x7f0701bf

    .line 49
    .line 50
    .line 51
    invoke-virtual {p4, v0}, Landroid/content/res/Resources;->getDimension(I)F

    .line 52
    .line 53
    .line 54
    move-result p4

    .line 55
    sub-float/2addr v4, p4

    .line 56
    float-to-int p4, v4

    .line 57
    invoke-virtual {p0, p1, p2, p3, p4}, LRc/f;->a(Landroid/content/Context;LKc/v;II)LKc/v;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    return-object p0

    .line 62
    :cond_0
    const/high16 v2, -0x80000000

    .line 63
    .line 64
    if-ne p3, v2, :cond_1

    .line 65
    .line 66
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 67
    .line 68
    .line 69
    :cond_1
    if-ne p4, v2, :cond_2

    .line 70
    .line 71
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 72
    .line 73
    .line 74
    :cond_2
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 75
    .line 76
    .line 77
    iget p1, p0, Li7/c;->b:I

    .line 78
    .line 79
    if-eqz p1, :cond_4

    .line 80
    .line 81
    iget p0, p0, Li7/c;->c:I

    .line 82
    .line 83
    if-nez p0, :cond_3

    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_3
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 87
    .line 88
    .line 89
    move-result p3

    .line 90
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 91
    .line 92
    .line 93
    move-result p4

    .line 94
    if-ne p1, p3, :cond_5

    .line 95
    .line 96
    if-ne p4, p0, :cond_5

    .line 97
    .line 98
    :cond_4
    :goto_0
    move-object v2, v1

    .line 99
    goto/16 :goto_3

    .line 100
    .line 101
    :cond_5
    sub-int v2, p1, p3

    .line 102
    .line 103
    invoke-static {v2}, Ljava/lang/Math;->abs(I)I

    .line 104
    .line 105
    .line 106
    move-result v2

    .line 107
    int-to-float v2, v2

    .line 108
    sub-int v3, p0, p4

    .line 109
    .line 110
    invoke-static {v3}, Ljava/lang/Math;->abs(I)I

    .line 111
    .line 112
    .line 113
    move-result v3

    .line 114
    int-to-float v3, v3

    .line 115
    int-to-float v4, p1

    .line 116
    div-float v5, v2, v4

    .line 117
    .line 118
    int-to-float v6, p0

    .line 119
    div-float v7, v3, v6

    .line 120
    .line 121
    const/high16 v8, 0x41200000    # 10.0f

    .line 122
    .line 123
    cmpg-float v2, v2, v8

    .line 124
    .line 125
    if-gez v2, :cond_6

    .line 126
    .line 127
    cmpg-float v2, v3, v8

    .line 128
    .line 129
    if-gez v2, :cond_6

    .line 130
    .line 131
    const v2, 0x3d4ccccd    # 0.05f

    .line 132
    .line 133
    .line 134
    cmpg-float v3, v5, v2

    .line 135
    .line 136
    if-gez v3, :cond_6

    .line 137
    .line 138
    cmpg-float v2, v7, v2

    .line 139
    .line 140
    if-gez v2, :cond_6

    .line 141
    .line 142
    goto :goto_0

    .line 143
    :cond_6
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getConfig()Landroid/graphics/Bitmap$Config;

    .line 144
    .line 145
    .line 146
    move-result-object v2

    .line 147
    if-eqz v2, :cond_7

    .line 148
    .line 149
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getConfig()Landroid/graphics/Bitmap$Config;

    .line 150
    .line 151
    .line 152
    move-result-object v2

    .line 153
    goto :goto_1

    .line 154
    :cond_7
    sget-object v2, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 155
    .line 156
    :goto_1
    invoke-interface {v0, p1, p0, v2}, LLc/b;->e(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 157
    .line 158
    .line 159
    move-result-object v2

    .line 160
    const/4 v3, 0x1

    .line 161
    invoke-virtual {v2, v3}, Landroid/graphics/Bitmap;->setHasAlpha(Z)V

    .line 162
    .line 163
    .line 164
    sub-int v3, p3, p1

    .line 165
    .line 166
    div-int/lit8 v3, v3, 0x2

    .line 167
    .line 168
    const/4 v5, 0x0

    .line 169
    invoke-static {v5, v3}, Ljava/lang/Math;->max(II)I

    .line 170
    .line 171
    .line 172
    move-result v3

    .line 173
    sub-int v7, p4, p0

    .line 174
    .line 175
    div-int/lit8 v7, v7, 0x2

    .line 176
    .line 177
    invoke-static {v5, v7}, Ljava/lang/Math;->max(II)I

    .line 178
    .line 179
    .line 180
    move-result v7

    .line 181
    invoke-static {p1, p3}, Ljava/lang/Math;->min(II)I

    .line 182
    .line 183
    .line 184
    move-result v8

    .line 185
    invoke-static {p0, p4}, Ljava/lang/Math;->min(II)I

    .line 186
    .line 187
    .line 188
    move-result v9

    .line 189
    if-le p3, p1, :cond_9

    .line 190
    .line 191
    if-le p4, p0, :cond_9

    .line 192
    .line 193
    int-to-float v3, p3

    .line 194
    div-float/2addr v3, v4

    .line 195
    int-to-float v7, p4

    .line 196
    div-float/2addr v7, v6

    .line 197
    cmpg-float v8, v3, v7

    .line 198
    .line 199
    if-gez v8, :cond_8

    .line 200
    .line 201
    mul-float/2addr v6, v3

    .line 202
    float-to-int v3, v6

    .line 203
    sub-int/2addr p4, v3

    .line 204
    div-int/lit8 v7, p4, 0x2

    .line 205
    .line 206
    move p4, v3

    .line 207
    move v3, v5

    .line 208
    goto :goto_2

    .line 209
    :cond_8
    mul-float/2addr v4, v7

    .line 210
    float-to-int v3, v4

    .line 211
    sub-int/2addr p3, v3

    .line 212
    div-int/lit8 p3, p3, 0x2

    .line 213
    .line 214
    move v7, v3

    .line 215
    move v3, p3

    .line 216
    move p3, v7

    .line 217
    move v7, v5

    .line 218
    goto :goto_2

    .line 219
    :cond_9
    move p3, v8

    .line 220
    move p4, v9

    .line 221
    :goto_2
    new-instance v4, Landroid/graphics/Rect;

    .line 222
    .line 223
    add-int/2addr p3, v3

    .line 224
    add-int/2addr p4, v7

    .line 225
    invoke-direct {v4, v3, v7, p3, p4}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 226
    .line 227
    .line 228
    new-instance p3, Landroid/graphics/Rect;

    .line 229
    .line 230
    invoke-direct {p3, v5, v5, p1, p0}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 231
    .line 232
    .line 233
    new-instance p0, Landroid/graphics/Canvas;

    .line 234
    .line 235
    invoke-direct {p0, v2}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 236
    .line 237
    .line 238
    const/4 p1, 0x0

    .line 239
    invoke-virtual {p0, v1, v4, p3, p1}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/Rect;Landroid/graphics/Paint;)V

    .line 240
    .line 241
    .line 242
    :goto_3
    invoke-virtual {v1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 243
    .line 244
    .line 245
    move-result p0

    .line 246
    if-eqz p0, :cond_a

    .line 247
    .line 248
    return-object p2

    .line 249
    :cond_a
    invoke-static {v0, v2}, LRc/e;->d(LLc/b;Landroid/graphics/Bitmap;)LRc/e;

    .line 250
    .line 251
    .line 252
    move-result-object p0

    .line 253
    return-object p0
.end method

.method public final b(Ljava/security/MessageDigest;)V
    .locals 0

    .line 1
    sget-object p0, Li7/c;->d:[B

    .line 2
    .line 3
    invoke-virtual {p1, p0}, Ljava/security/MessageDigest;->update([B)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 3

    .line 1
    instance-of v0, p1, Li7/c;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    check-cast p1, Li7/c;

    .line 8
    .line 9
    iget v0, p1, Li7/c;->b:I

    .line 10
    .line 11
    iget v2, p0, Li7/c;->b:I

    .line 12
    .line 13
    if-ne v2, v0, :cond_1

    .line 14
    .line 15
    iget p0, p0, Li7/c;->c:I

    .line 16
    .line 17
    iget p1, p1, Li7/c;->c:I

    .line 18
    .line 19
    if-ne p0, p1, :cond_1

    .line 20
    .line 21
    const/4 p0, 0x1

    .line 22
    return p0

    .line 23
    :cond_1
    return v1
.end method

.method public final hashCode()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method
