.class public final Lk2/k;
.super Lk2/o;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lk2/k$b;,
        Lk2/k$a;
    }
.end annotation


# instance fields
.field public b:Landroidx/core/graphics/drawable/IconCompat;

.field public c:Landroidx/core/graphics/drawable/IconCompat;

.field public d:Z


# virtual methods
.method public final b(Lk2/p;)V
    .locals 14

    .line 1
    iget-object p1, p1, Lk2/p;->a:Landroid/app/Notification$Builder;

    .line 2
    .line 3
    new-instance v0, Landroid/app/Notification$BigPictureStyle;

    .line 4
    .line 5
    invoke-direct {v0, p1}, Landroid/app/Notification$BigPictureStyle;-><init>(Landroid/app/Notification$Builder;)V

    .line 6
    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    invoke-virtual {v0, p1}, Landroid/app/Notification$BigPictureStyle;->setBigContentTitle(Ljava/lang/CharSequence;)Landroid/app/Notification$BigPictureStyle;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget-object v1, p0, Lk2/k;->b:Landroidx/core/graphics/drawable/IconCompat;

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    const/16 v3, 0x1f

    .line 17
    .line 18
    if-eqz v1, :cond_5

    .line 19
    .line 20
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 21
    .line 22
    if-lt v4, v3, :cond_0

    .line 23
    .line 24
    invoke-virtual {v1}, Landroidx/core/graphics/drawable/IconCompat;->i()Landroid/graphics/drawable/Icon;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-static {v0, v1}, Lk2/k$b;->a(Landroid/app/Notification$BigPictureStyle;Landroid/graphics/drawable/Icon;)V

    .line 29
    .line 30
    .line 31
    goto/16 :goto_1

    .line 32
    .line 33
    :cond_0
    invoke-virtual {v1}, Landroidx/core/graphics/drawable/IconCompat;->f()I

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    const/4 v4, 0x1

    .line 38
    if-ne v1, v4, :cond_5

    .line 39
    .line 40
    iget-object v1, p0, Lk2/k;->b:Landroidx/core/graphics/drawable/IconCompat;

    .line 41
    .line 42
    iget v5, v1, Landroidx/core/graphics/drawable/IconCompat;->a:I

    .line 43
    .line 44
    const/4 v6, -0x1

    .line 45
    if-ne v5, v6, :cond_2

    .line 46
    .line 47
    iget-object v1, v1, Landroidx/core/graphics/drawable/IconCompat;->b:Ljava/lang/Object;

    .line 48
    .line 49
    instance-of v4, v1, Landroid/graphics/Bitmap;

    .line 50
    .line 51
    if-eqz v4, :cond_1

    .line 52
    .line 53
    check-cast v1, Landroid/graphics/Bitmap;

    .line 54
    .line 55
    goto/16 :goto_0

    .line 56
    .line 57
    :cond_1
    move-object v1, p1

    .line 58
    goto/16 :goto_0

    .line 59
    .line 60
    :cond_2
    if-ne v5, v4, :cond_3

    .line 61
    .line 62
    iget-object v1, v1, Landroidx/core/graphics/drawable/IconCompat;->b:Ljava/lang/Object;

    .line 63
    .line 64
    check-cast v1, Landroid/graphics/Bitmap;

    .line 65
    .line 66
    goto/16 :goto_0

    .line 67
    .line 68
    :cond_3
    const/4 v4, 0x5

    .line 69
    if-ne v5, v4, :cond_4

    .line 70
    .line 71
    iget-object v1, v1, Landroidx/core/graphics/drawable/IconCompat;->b:Ljava/lang/Object;

    .line 72
    .line 73
    check-cast v1, Landroid/graphics/Bitmap;

    .line 74
    .line 75
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 76
    .line 77
    .line 78
    move-result v4

    .line 79
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 80
    .line 81
    .line 82
    move-result v5

    .line 83
    invoke-static {v4, v5}, Ljava/lang/Math;->min(II)I

    .line 84
    .line 85
    .line 86
    move-result v4

    .line 87
    int-to-float v4, v4

    .line 88
    const v5, 0x3f2aaaab

    .line 89
    .line 90
    .line 91
    mul-float/2addr v4, v5

    .line 92
    float-to-int v4, v4

    .line 93
    sget-object v5, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 94
    .line 95
    invoke-static {v4, v4, v5}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 96
    .line 97
    .line 98
    move-result-object v5

    .line 99
    new-instance v6, Landroid/graphics/Canvas;

    .line 100
    .line 101
    invoke-direct {v6, v5}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 102
    .line 103
    .line 104
    new-instance v7, Landroid/graphics/Paint;

    .line 105
    .line 106
    const/4 v8, 0x3

    .line 107
    invoke-direct {v7, v8}, Landroid/graphics/Paint;-><init>(I)V

    .line 108
    .line 109
    .line 110
    int-to-float v8, v4

    .line 111
    const/high16 v9, 0x3f000000    # 0.5f

    .line 112
    .line 113
    mul-float/2addr v9, v8

    .line 114
    const v10, 0x3f6aaaab

    .line 115
    .line 116
    .line 117
    mul-float/2addr v10, v9

    .line 118
    const v11, 0x3c2aaaab

    .line 119
    .line 120
    .line 121
    mul-float/2addr v11, v8

    .line 122
    invoke-virtual {v7, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 123
    .line 124
    .line 125
    const v12, 0x3caaaaab

    .line 126
    .line 127
    .line 128
    mul-float/2addr v8, v12

    .line 129
    const/4 v12, 0x0

    .line 130
    const/high16 v13, 0x3d000000    # 0.03125f

    .line 131
    .line 132
    invoke-virtual {v7, v11, v12, v8, v13}, Landroid/graphics/Paint;->setShadowLayer(FFFI)V

    .line 133
    .line 134
    .line 135
    invoke-virtual {v6, v9, v9, v10, v7}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 136
    .line 137
    .line 138
    const/high16 v8, 0x1e000000

    .line 139
    .line 140
    invoke-virtual {v7, v11, v12, v12, v8}, Landroid/graphics/Paint;->setShadowLayer(FFFI)V

    .line 141
    .line 142
    .line 143
    invoke-virtual {v6, v9, v9, v10, v7}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {v7}, Landroid/graphics/Paint;->clearShadowLayer()V

    .line 147
    .line 148
    .line 149
    const/high16 v8, -0x1000000

    .line 150
    .line 151
    invoke-virtual {v7, v8}, Landroid/graphics/Paint;->setColor(I)V

    .line 152
    .line 153
    .line 154
    new-instance v8, Landroid/graphics/BitmapShader;

    .line 155
    .line 156
    sget-object v11, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    .line 157
    .line 158
    invoke-direct {v8, v1, v11, v11}, Landroid/graphics/BitmapShader;-><init>(Landroid/graphics/Bitmap;Landroid/graphics/Shader$TileMode;Landroid/graphics/Shader$TileMode;)V

    .line 159
    .line 160
    .line 161
    new-instance v11, Landroid/graphics/Matrix;

    .line 162
    .line 163
    invoke-direct {v11}, Landroid/graphics/Matrix;-><init>()V

    .line 164
    .line 165
    .line 166
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 167
    .line 168
    .line 169
    move-result v12

    .line 170
    sub-int/2addr v12, v4

    .line 171
    neg-int v12, v12

    .line 172
    int-to-float v12, v12

    .line 173
    const/high16 v13, 0x40000000    # 2.0f

    .line 174
    .line 175
    div-float/2addr v12, v13

    .line 176
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 177
    .line 178
    .line 179
    move-result v1

    .line 180
    sub-int/2addr v1, v4

    .line 181
    neg-int v1, v1

    .line 182
    int-to-float v1, v1

    .line 183
    div-float/2addr v1, v13

    .line 184
    invoke-virtual {v11, v12, v1}, Landroid/graphics/Matrix;->setTranslate(FF)V

    .line 185
    .line 186
    .line 187
    invoke-virtual {v8, v11}, Landroid/graphics/Shader;->setLocalMatrix(Landroid/graphics/Matrix;)V

    .line 188
    .line 189
    .line 190
    invoke-virtual {v7, v8}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 191
    .line 192
    .line 193
    invoke-virtual {v6, v9, v9, v10, v7}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 194
    .line 195
    .line 196
    invoke-virtual {v6, p1}, Landroid/graphics/Canvas;->setBitmap(Landroid/graphics/Bitmap;)V

    .line 197
    .line 198
    .line 199
    move-object v1, v5

    .line 200
    :goto_0
    invoke-virtual {v0, v1}, Landroid/app/Notification$BigPictureStyle;->bigPicture(Landroid/graphics/Bitmap;)Landroid/app/Notification$BigPictureStyle;

    .line 201
    .line 202
    .line 203
    move-result-object v0

    .line 204
    goto :goto_1

    .line 205
    :cond_4
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 206
    .line 207
    new-instance p1, Ljava/lang/StringBuilder;

    .line 208
    .line 209
    const-string v0, "called getBitmap() on "

    .line 210
    .line 211
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 212
    .line 213
    .line 214
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 215
    .line 216
    .line 217
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object p1

    .line 221
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 222
    .line 223
    .line 224
    throw p0

    .line 225
    :cond_5
    :goto_1
    iget-boolean v1, p0, Lk2/k;->d:Z

    .line 226
    .line 227
    if-eqz v1, :cond_7

    .line 228
    .line 229
    iget-object p0, p0, Lk2/k;->c:Landroidx/core/graphics/drawable/IconCompat;

    .line 230
    .line 231
    if-nez p0, :cond_6

    .line 232
    .line 233
    invoke-virtual {v0, p1}, Landroid/app/Notification$BigPictureStyle;->bigLargeIcon(Landroid/graphics/Bitmap;)Landroid/app/Notification$BigPictureStyle;

    .line 234
    .line 235
    .line 236
    goto :goto_2

    .line 237
    :cond_6
    invoke-virtual {p0}, Landroidx/core/graphics/drawable/IconCompat;->i()Landroid/graphics/drawable/Icon;

    .line 238
    .line 239
    .line 240
    move-result-object p0

    .line 241
    invoke-static {v0, p0}, Lk2/k$a;->a(Landroid/app/Notification$BigPictureStyle;Landroid/graphics/drawable/Icon;)V

    .line 242
    .line 243
    .line 244
    :cond_7
    :goto_2
    sget p0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 245
    .line 246
    if-lt p0, v3, :cond_8

    .line 247
    .line 248
    invoke-static {v0, v2}, Lk2/k$b;->c(Landroid/app/Notification$BigPictureStyle;Z)V

    .line 249
    .line 250
    .line 251
    invoke-static {v0, p1}, Lk2/k$b;->b(Landroid/app/Notification$BigPictureStyle;Ljava/lang/CharSequence;)V

    .line 252
    .line 253
    .line 254
    :cond_8
    return-void
.end method

.method public final c()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "androidx.core.app.NotificationCompat$BigPictureStyle"

    .line 2
    .line 3
    return-object p0
.end method
