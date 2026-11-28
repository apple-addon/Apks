.class public final Lvf/j;
.super Lvf/g;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<S:",
        "Lvf/c;",
        ">",
        "Lvf/g;"
    }
.end annotation


# instance fields
.field public x:Lvf/k;

.field public y:Lvf/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lvf/i<",
            "Landroid/animation/ObjectAnimator;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method


# virtual methods
.method public final d(ZZZ)Z
    .locals 3

    .line 1
    invoke-super {p0, p1, p2, p3}, Lvf/g;->d(ZZZ)Z

    .line 2
    .line 3
    .line 4
    move-result p2

    .line 5
    iget-object v0, p0, Lvf/g;->c:Lvf/a;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lvf/g;->a:Landroid/content/Context;

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const-string v1, "animator_duration_scale"

    .line 16
    .line 17
    const/high16 v2, 0x3f800000    # 1.0f

    .line 18
    .line 19
    invoke-static {v0, v1, v2}, Landroid/provider/Settings$Global;->getFloat(Landroid/content/ContentResolver;Ljava/lang/String;F)F

    .line 20
    .line 21
    .line 22
    :cond_0
    invoke-virtual {p0}, Lvf/g;->isRunning()Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-nez v0, :cond_1

    .line 27
    .line 28
    iget-object v0, p0, Lvf/j;->y:Lvf/i;

    .line 29
    .line 30
    invoke-virtual {v0}, Lvf/i;->a()V

    .line 31
    .line 32
    .line 33
    :cond_1
    if-eqz p1, :cond_3

    .line 34
    .line 35
    if-nez p3, :cond_2

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_2
    iget-object p0, p0, Lvf/j;->y:Lvf/i;

    .line 39
    .line 40
    invoke-virtual {p0}, Lvf/i;->e()V

    .line 41
    .line 42
    .line 43
    :cond_3
    :goto_0
    return p2
.end method

.method public final draw(Landroid/graphics/Canvas;)V
    .locals 13

    .line 1
    new-instance v0, Landroid/graphics/Rect;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v1}, Landroid/graphics/Rect;->isEmpty()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-nez v1, :cond_a

    .line 15
    .line 16
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->isVisible()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_a

    .line 21
    .line 22
    invoke-virtual {p1, v0}, Landroid/graphics/Canvas;->getClipBounds(Landroid/graphics/Rect;)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-nez v0, :cond_0

    .line 27
    .line 28
    goto/16 :goto_8

    .line 29
    .line 30
    :cond_0
    iget-object v0, p0, Lvf/g;->c:Lvf/a;

    .line 31
    .line 32
    const/high16 v1, 0x3f800000    # 1.0f

    .line 33
    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    iget-object v0, p0, Lvf/g;->a:Landroid/content/Context;

    .line 37
    .line 38
    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    const-string v2, "animator_duration_scale"

    .line 43
    .line 44
    invoke-static {v0, v2, v1}, Landroid/provider/Settings$Global;->getFloat(Landroid/content/ContentResolver;Ljava/lang/String;F)F

    .line 45
    .line 46
    .line 47
    :cond_1
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 48
    .line 49
    .line 50
    iget-object v2, p0, Lvf/j;->x:Lvf/k;

    .line 51
    .line 52
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 53
    .line 54
    .line 55
    move-result-object v4

    .line 56
    invoke-virtual {p0}, Lvf/g;->b()F

    .line 57
    .line 58
    .line 59
    move-result v5

    .line 60
    iget-object v0, p0, Lvf/g;->d:Landroid/animation/ObjectAnimator;

    .line 61
    .line 62
    const/4 v10, 0x0

    .line 63
    const/4 v8, 0x1

    .line 64
    if-eqz v0, :cond_3

    .line 65
    .line 66
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->isRunning()Z

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    if-nez v0, :cond_2

    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_2
    move v6, v8

    .line 74
    goto :goto_1

    .line 75
    :cond_3
    :goto_0
    move v6, v10

    .line 76
    :goto_1
    iget-object v0, p0, Lvf/g;->e:Landroid/animation/ObjectAnimator;

    .line 77
    .line 78
    if-eqz v0, :cond_5

    .line 79
    .line 80
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->isRunning()Z

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    if-nez v0, :cond_4

    .line 85
    .line 86
    goto :goto_3

    .line 87
    :cond_4
    move v7, v8

    .line 88
    :goto_2
    move-object v3, p1

    .line 89
    goto :goto_4

    .line 90
    :cond_5
    :goto_3
    move v7, v10

    .line 91
    goto :goto_2

    .line 92
    :goto_4
    invoke-virtual/range {v2 .. v7}, Lvf/h;->a(Landroid/graphics/Canvas;Landroid/graphics/Rect;FZZ)V

    .line 93
    .line 94
    .line 95
    iget-object v0, p0, Lvf/g;->b:Lvf/c;

    .line 96
    .line 97
    iget v11, v0, Lvf/c;->g:I

    .line 98
    .line 99
    move v2, v8

    .line 100
    iget v8, p0, Lvf/g;->k:I

    .line 101
    .line 102
    iget-object v4, p0, Lvf/g;->j:Landroid/graphics/Paint;

    .line 103
    .line 104
    if-nez v11, :cond_6

    .line 105
    .line 106
    iget-object v2, p0, Lvf/j;->x:Lvf/k;

    .line 107
    .line 108
    iget v7, v0, Lvf/c;->d:I

    .line 109
    .line 110
    const/4 v5, 0x0

    .line 111
    const/high16 v6, 0x3f800000    # 1.0f

    .line 112
    .line 113
    const/4 v9, 0x0

    .line 114
    move-object v3, p1

    .line 115
    invoke-virtual/range {v2 .. v9}, Lvf/k;->d(Landroid/graphics/Canvas;Landroid/graphics/Paint;FFIII)V

    .line 116
    .line 117
    .line 118
    move v9, v11

    .line 119
    goto/16 :goto_7

    .line 120
    .line 121
    :cond_6
    iget-object v3, p0, Lvf/j;->y:Lvf/i;

    .line 122
    .line 123
    iget-object v3, v3, Lvf/i;->b:Ljava/util/ArrayList;

    .line 124
    .line 125
    invoke-virtual {v3, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object v3

    .line 129
    check-cast v3, Lvf/h$a;

    .line 130
    .line 131
    iget-object v5, p0, Lvf/j;->y:Lvf/i;

    .line 132
    .line 133
    iget-object v5, v5, Lvf/i;->b:Ljava/util/ArrayList;

    .line 134
    .line 135
    invoke-static {v2, v5}, LJ3/c;->b(ILjava/util/ArrayList;)Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object v2

    .line 139
    move-object v12, v2

    .line 140
    check-cast v12, Lvf/h$a;

    .line 141
    .line 142
    iget-object v2, p0, Lvf/j;->x:Lvf/k;

    .line 143
    .line 144
    if-eqz v2, :cond_7

    .line 145
    .line 146
    iget v6, v3, Lvf/h$a;->a:F

    .line 147
    .line 148
    iget v7, v0, Lvf/c;->d:I

    .line 149
    .line 150
    const/4 v5, 0x0

    .line 151
    move-object v3, p1

    .line 152
    move v9, v11

    .line 153
    invoke-virtual/range {v2 .. v9}, Lvf/k;->d(Landroid/graphics/Canvas;Landroid/graphics/Paint;FFIII)V

    .line 154
    .line 155
    .line 156
    iget-object v2, p0, Lvf/j;->x:Lvf/k;

    .line 157
    .line 158
    iget v5, v12, Lvf/h$a;->b:F

    .line 159
    .line 160
    const/high16 v6, 0x3f800000    # 1.0f

    .line 161
    .line 162
    iget v7, v0, Lvf/c;->d:I

    .line 163
    .line 164
    invoke-virtual/range {v2 .. v9}, Lvf/k;->d(Landroid/graphics/Canvas;Landroid/graphics/Paint;FFIII)V

    .line 165
    .line 166
    .line 167
    goto/16 :goto_7

    .line 168
    .line 169
    :cond_7
    move v9, v11

    .line 170
    iget v5, v12, Lvf/h$a;->b:F

    .line 171
    .line 172
    iget v3, v3, Lvf/h$a;->a:F

    .line 173
    .line 174
    add-float v6, v3, v1

    .line 175
    .line 176
    iget v7, v0, Lvf/c;->d:I

    .line 177
    .line 178
    const/4 v8, 0x0

    .line 179
    move-object v3, p1

    .line 180
    invoke-virtual/range {v2 .. v9}, Lvf/k;->d(Landroid/graphics/Canvas;Landroid/graphics/Paint;FFIII)V

    .line 181
    .line 182
    .line 183
    move v1, v9

    .line 184
    move v11, v8

    .line 185
    :goto_5
    iget-object v2, p0, Lvf/j;->y:Lvf/i;

    .line 186
    .line 187
    iget-object v2, v2, Lvf/i;->b:Ljava/util/ArrayList;

    .line 188
    .line 189
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 190
    .line 191
    .line 192
    move-result v2

    .line 193
    if-ge v10, v2, :cond_9

    .line 194
    .line 195
    iget-object v2, p0, Lvf/j;->y:Lvf/i;

    .line 196
    .line 197
    iget-object v2, v2, Lvf/i;->b:Ljava/util/ArrayList;

    .line 198
    .line 199
    invoke-virtual {v2, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 200
    .line 201
    .line 202
    move-result-object v2

    .line 203
    move-object v12, v2

    .line 204
    check-cast v12, Lvf/h$a;

    .line 205
    .line 206
    iget-object v2, p0, Lvf/j;->x:Lvf/k;

    .line 207
    .line 208
    iget v3, p0, Lvf/g;->k:I

    .line 209
    .line 210
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 211
    .line 212
    .line 213
    iget v5, v12, Lvf/h$a;->c:I

    .line 214
    .line 215
    invoke-static {v5, v3}, LF2/a;->d(II)I

    .line 216
    .line 217
    .line 218
    move-result v7

    .line 219
    iget v5, v12, Lvf/h$a;->a:F

    .line 220
    .line 221
    iget v6, v12, Lvf/h$a;->b:F

    .line 222
    .line 223
    iget v8, v12, Lvf/h$a;->d:I

    .line 224
    .line 225
    move v9, v8

    .line 226
    move-object v3, p1

    .line 227
    invoke-virtual/range {v2 .. v9}, Lvf/k;->b(Landroid/graphics/Canvas;Landroid/graphics/Paint;FFIII)V

    .line 228
    .line 229
    .line 230
    if-lez v10, :cond_8

    .line 231
    .line 232
    if-lez v1, :cond_8

    .line 233
    .line 234
    iget-object v2, p0, Lvf/j;->y:Lvf/i;

    .line 235
    .line 236
    iget-object v2, v2, Lvf/i;->b:Ljava/util/ArrayList;

    .line 237
    .line 238
    add-int/lit8 v3, v10, -0x1

    .line 239
    .line 240
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 241
    .line 242
    .line 243
    move-result-object v2

    .line 244
    check-cast v2, Lvf/h$a;

    .line 245
    .line 246
    iget-object v3, p0, Lvf/j;->x:Lvf/k;

    .line 247
    .line 248
    iget v5, v2, Lvf/h$a;->b:F

    .line 249
    .line 250
    iget v6, v12, Lvf/h$a;->a:F

    .line 251
    .line 252
    iget v7, v0, Lvf/c;->d:I

    .line 253
    .line 254
    move v9, v1

    .line 255
    move-object v2, v3

    .line 256
    move v8, v11

    .line 257
    move-object v3, p1

    .line 258
    invoke-virtual/range {v2 .. v9}, Lvf/k;->d(Landroid/graphics/Canvas;Landroid/graphics/Paint;FFIII)V

    .line 259
    .line 260
    .line 261
    goto :goto_6

    .line 262
    :cond_8
    move v9, v1

    .line 263
    move v8, v11

    .line 264
    :goto_6
    add-int/lit8 v10, v10, 0x1

    .line 265
    .line 266
    :goto_7
    move v11, v8

    .line 267
    move v1, v9

    .line 268
    goto :goto_5

    .line 269
    :cond_9
    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    .line 270
    .line 271
    .line 272
    :cond_a
    :goto_8
    return-void
.end method

.method public final getIntrinsicHeight()I
    .locals 0

    .line 1
    iget-object p0, p0, Lvf/j;->x:Lvf/k;

    .line 2
    .line 3
    iget-object p0, p0, Lvf/h;->a:Lvf/c;

    .line 4
    .line 5
    check-cast p0, Lvf/q;

    .line 6
    .line 7
    iget p0, p0, Lvf/c;->a:I

    .line 8
    .line 9
    return p0
.end method

.method public final getIntrinsicWidth()I
    .locals 0

    .line 1
    iget-object p0, p0, Lvf/j;->x:Lvf/k;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    const/4 p0, -0x1

    .line 7
    return p0
.end method
