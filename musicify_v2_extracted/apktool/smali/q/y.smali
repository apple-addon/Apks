.class public final Lq/y;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lq/y$c;,
        Lq/y$b;,
        Lq/y$d;
    }
.end annotation


# instance fields
.field public final a:Landroid/widget/TextView;

.field public b:Lq/V;

.field public c:Lq/V;

.field public d:Lq/V;

.field public e:Lq/V;

.field public f:Lq/V;

.field public g:Lq/V;

.field public h:Lq/V;

.field public final i:Lq/B;

.field public j:I

.field public k:I

.field public l:Landroid/graphics/Typeface;

.field public m:Z


# direct methods
.method public constructor <init>(Landroid/widget/TextView;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lq/y;->j:I

    .line 6
    .line 7
    const/4 v0, -0x1

    .line 8
    iput v0, p0, Lq/y;->k:I

    .line 9
    .line 10
    iput-object p1, p0, Lq/y;->a:Landroid/widget/TextView;

    .line 11
    .line 12
    new-instance v0, Lq/B;

    .line 13
    .line 14
    invoke-direct {v0, p1}, Lq/B;-><init>(Landroid/widget/TextView;)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lq/y;->i:Lq/B;

    .line 18
    .line 19
    return-void
.end method

.method public static c(Landroid/content/Context;Lq/j;I)Lq/V;
    .locals 1

    .line 1
    monitor-enter p1

    .line 2
    :try_start_0
    iget-object v0, p1, Lq/j;->a:Lq/N;

    .line 3
    .line 4
    invoke-virtual {v0, p0, p2}, Lq/N;->f(Landroid/content/Context;I)Landroid/content/res/ColorStateList;

    .line 5
    .line 6
    .line 7
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    monitor-exit p1

    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    new-instance p1, Lq/V;

    .line 12
    .line 13
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 14
    .line 15
    .line 16
    const/4 p2, 0x1

    .line 17
    iput-boolean p2, p1, Lq/V;->d:Z

    .line 18
    .line 19
    iput-object p0, p1, Lq/V;->a:Landroid/content/res/ColorStateList;

    .line 20
    .line 21
    return-object p1

    .line 22
    :cond_0
    const/4 p0, 0x0

    .line 23
    return-object p0

    .line 24
    :catchall_0
    move-exception p0

    .line 25
    :try_start_1
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 26
    throw p0
.end method


# virtual methods
.method public final a(Landroid/graphics/drawable/Drawable;Lq/V;)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lq/y;->a:Landroid/widget/TextView;

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/view/View;->getDrawableState()[I

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-static {p1, p2, p0}, Lq/j;->e(Landroid/graphics/drawable/Drawable;Lq/V;[I)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public final b()V
    .locals 6

    .line 1
    iget-object v0, p0, Lq/y;->b:Lq/V;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x0

    .line 5
    iget-object v3, p0, Lq/y;->a:Landroid/widget/TextView;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lq/y;->c:Lq/V;

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lq/y;->d:Lq/V;

    .line 14
    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    iget-object v0, p0, Lq/y;->e:Lq/V;

    .line 18
    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    :cond_0
    invoke-virtual {v3}, Landroid/widget/TextView;->getCompoundDrawables()[Landroid/graphics/drawable/Drawable;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    aget-object v4, v0, v2

    .line 26
    .line 27
    iget-object v5, p0, Lq/y;->b:Lq/V;

    .line 28
    .line 29
    invoke-virtual {p0, v4, v5}, Lq/y;->a(Landroid/graphics/drawable/Drawable;Lq/V;)V

    .line 30
    .line 31
    .line 32
    const/4 v4, 0x1

    .line 33
    aget-object v4, v0, v4

    .line 34
    .line 35
    iget-object v5, p0, Lq/y;->c:Lq/V;

    .line 36
    .line 37
    invoke-virtual {p0, v4, v5}, Lq/y;->a(Landroid/graphics/drawable/Drawable;Lq/V;)V

    .line 38
    .line 39
    .line 40
    aget-object v4, v0, v1

    .line 41
    .line 42
    iget-object v5, p0, Lq/y;->d:Lq/V;

    .line 43
    .line 44
    invoke-virtual {p0, v4, v5}, Lq/y;->a(Landroid/graphics/drawable/Drawable;Lq/V;)V

    .line 45
    .line 46
    .line 47
    const/4 v4, 0x3

    .line 48
    aget-object v0, v0, v4

    .line 49
    .line 50
    iget-object v4, p0, Lq/y;->e:Lq/V;

    .line 51
    .line 52
    invoke-virtual {p0, v0, v4}, Lq/y;->a(Landroid/graphics/drawable/Drawable;Lq/V;)V

    .line 53
    .line 54
    .line 55
    :cond_1
    iget-object v0, p0, Lq/y;->f:Lq/V;

    .line 56
    .line 57
    if-nez v0, :cond_3

    .line 58
    .line 59
    iget-object v0, p0, Lq/y;->g:Lq/V;

    .line 60
    .line 61
    if-eqz v0, :cond_2

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_2
    return-void

    .line 65
    :cond_3
    :goto_0
    invoke-virtual {v3}, Landroid/widget/TextView;->getCompoundDrawablesRelative()[Landroid/graphics/drawable/Drawable;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    aget-object v2, v0, v2

    .line 70
    .line 71
    iget-object v3, p0, Lq/y;->f:Lq/V;

    .line 72
    .line 73
    invoke-virtual {p0, v2, v3}, Lq/y;->a(Landroid/graphics/drawable/Drawable;Lq/V;)V

    .line 74
    .line 75
    .line 76
    aget-object v0, v0, v1

    .line 77
    .line 78
    iget-object v1, p0, Lq/y;->g:Lq/V;

    .line 79
    .line 80
    invoke-virtual {p0, v0, v1}, Lq/y;->a(Landroid/graphics/drawable/Drawable;Lq/V;)V

    .line 81
    .line 82
    .line 83
    return-void
.end method

.method public final d()Landroid/content/res/ColorStateList;
    .locals 0

    .line 1
    iget-object p0, p0, Lq/y;->h:Lq/V;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lq/V;->a:Landroid/content/res/ColorStateList;

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    const/4 p0, 0x0

    .line 9
    return-object p0
.end method

.method public final e()Landroid/graphics/PorterDuff$Mode;
    .locals 0

    .line 1
    iget-object p0, p0, Lq/y;->h:Lq/V;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lq/V;->b:Landroid/graphics/PorterDuff$Mode;

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    const/4 p0, 0x0

    .line 9
    return-object p0
.end method

.method public final f(Landroid/util/AttributeSet;I)V
    .locals 27
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "NewApi"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v3, p1

    .line 4
    .line 5
    move/from16 v5, p2

    .line 6
    .line 7
    const/16 v8, 0xf

    .line 8
    .line 9
    const/4 v9, 0x1

    .line 10
    iget-object v1, v0, Lq/y;->a:Landroid/widget/TextView;

    .line 11
    .line 12
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 13
    .line 14
    .line 15
    move-result-object v10

    .line 16
    invoke-static {}, Lq/j;->a()Lq/j;

    .line 17
    .line 18
    .line 19
    move-result-object v11

    .line 20
    sget-object v2, Lj/a;->h:[I

    .line 21
    .line 22
    invoke-static {v10, v3, v2, v5}, Lq/X;->f(Landroid/content/Context;Landroid/util/AttributeSet;[II)Lq/X;

    .line 23
    .line 24
    .line 25
    move-result-object v12

    .line 26
    move-object v3, v2

    .line 27
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    sget-object v4, Lx2/E;->a:Ljava/util/WeakHashMap;

    .line 32
    .line 33
    iget-object v5, v12, Lq/X;->b:Landroid/content/res/TypedArray;

    .line 34
    .line 35
    const/4 v7, 0x0

    .line 36
    move-object/from16 v4, p1

    .line 37
    .line 38
    move/from16 v6, p2

    .line 39
    .line 40
    invoke-static/range {v1 .. v7}, Lx2/E$i;->b(Landroid/view/View;Landroid/content/Context;[ILandroid/util/AttributeSet;Landroid/content/res/TypedArray;II)V

    .line 41
    .line 42
    .line 43
    move-object v7, v1

    .line 44
    move-object v3, v4

    .line 45
    move v5, v6

    .line 46
    iget-object v1, v12, Lq/X;->b:Landroid/content/res/TypedArray;

    .line 47
    .line 48
    const/4 v13, 0x0

    .line 49
    const/4 v14, -0x1

    .line 50
    invoke-virtual {v1, v13, v14}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 51
    .line 52
    .line 53
    move-result v2

    .line 54
    const/4 v15, 0x3

    .line 55
    invoke-virtual {v1, v15}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 56
    .line 57
    .line 58
    move-result v4

    .line 59
    if-eqz v4, :cond_0

    .line 60
    .line 61
    invoke-virtual {v1, v15, v13}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 62
    .line 63
    .line 64
    move-result v4

    .line 65
    invoke-static {v10, v11, v4}, Lq/y;->c(Landroid/content/Context;Lq/j;I)Lq/V;

    .line 66
    .line 67
    .line 68
    move-result-object v4

    .line 69
    iput-object v4, v0, Lq/y;->b:Lq/V;

    .line 70
    .line 71
    :cond_0
    invoke-virtual {v1, v9}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 72
    .line 73
    .line 74
    move-result v4

    .line 75
    if-eqz v4, :cond_1

    .line 76
    .line 77
    invoke-virtual {v1, v9, v13}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 78
    .line 79
    .line 80
    move-result v4

    .line 81
    invoke-static {v10, v11, v4}, Lq/y;->c(Landroid/content/Context;Lq/j;I)Lq/V;

    .line 82
    .line 83
    .line 84
    move-result-object v4

    .line 85
    iput-object v4, v0, Lq/y;->c:Lq/V;

    .line 86
    .line 87
    :cond_1
    const/4 v4, 0x4

    .line 88
    invoke-virtual {v1, v4}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 89
    .line 90
    .line 91
    move-result v6

    .line 92
    if-eqz v6, :cond_2

    .line 93
    .line 94
    invoke-virtual {v1, v4, v13}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 95
    .line 96
    .line 97
    move-result v6

    .line 98
    invoke-static {v10, v11, v6}, Lq/y;->c(Landroid/content/Context;Lq/j;I)Lq/V;

    .line 99
    .line 100
    .line 101
    move-result-object v6

    .line 102
    iput-object v6, v0, Lq/y;->d:Lq/V;

    .line 103
    .line 104
    :cond_2
    const/4 v6, 0x2

    .line 105
    invoke-virtual {v1, v6}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 106
    .line 107
    .line 108
    move-result v16

    .line 109
    if-eqz v16, :cond_3

    .line 110
    .line 111
    invoke-virtual {v1, v6, v13}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 112
    .line 113
    .line 114
    move-result v4

    .line 115
    invoke-static {v10, v11, v4}, Lq/y;->c(Landroid/content/Context;Lq/j;I)Lq/V;

    .line 116
    .line 117
    .line 118
    move-result-object v4

    .line 119
    iput-object v4, v0, Lq/y;->e:Lq/V;

    .line 120
    .line 121
    :cond_3
    const/4 v4, 0x5

    .line 122
    invoke-virtual {v1, v4}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 123
    .line 124
    .line 125
    move-result v17

    .line 126
    if-eqz v17, :cond_4

    .line 127
    .line 128
    invoke-virtual {v1, v4, v13}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 129
    .line 130
    .line 131
    move-result v6

    .line 132
    invoke-static {v10, v11, v6}, Lq/y;->c(Landroid/content/Context;Lq/j;I)Lq/V;

    .line 133
    .line 134
    .line 135
    move-result-object v6

    .line 136
    iput-object v6, v0, Lq/y;->f:Lq/V;

    .line 137
    .line 138
    :cond_4
    const/4 v6, 0x6

    .line 139
    invoke-virtual {v1, v6}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 140
    .line 141
    .line 142
    move-result v18

    .line 143
    if-eqz v18, :cond_5

    .line 144
    .line 145
    invoke-virtual {v1, v6, v13}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 146
    .line 147
    .line 148
    move-result v1

    .line 149
    invoke-static {v10, v11, v1}, Lq/y;->c(Landroid/content/Context;Lq/j;I)Lq/V;

    .line 150
    .line 151
    .line 152
    move-result-object v1

    .line 153
    iput-object v1, v0, Lq/y;->g:Lq/V;

    .line 154
    .line 155
    :cond_5
    invoke-virtual {v12}, Lq/X;->g()V

    .line 156
    .line 157
    .line 158
    invoke-virtual {v7}, Landroid/widget/TextView;->getTransformationMethod()Landroid/text/method/TransformationMethod;

    .line 159
    .line 160
    .line 161
    move-result-object v1

    .line 162
    instance-of v1, v1, Landroid/text/method/PasswordTransformationMethod;

    .line 163
    .line 164
    sget-object v12, Lj/a;->y:[I

    .line 165
    .line 166
    const/16 v4, 0xe

    .line 167
    .line 168
    const/16 v15, 0xd

    .line 169
    .line 170
    if-eq v2, v14, :cond_9

    .line 171
    .line 172
    new-instance v6, Lq/X;

    .line 173
    .line 174
    invoke-virtual {v10, v2, v12}, Landroid/content/Context;->obtainStyledAttributes(I[I)Landroid/content/res/TypedArray;

    .line 175
    .line 176
    .line 177
    move-result-object v2

    .line 178
    invoke-direct {v6, v10, v2}, Lq/X;-><init>(Landroid/content/Context;Landroid/content/res/TypedArray;)V

    .line 179
    .line 180
    .line 181
    if-nez v1, :cond_6

    .line 182
    .line 183
    invoke-virtual {v2, v4}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 184
    .line 185
    .line 186
    move-result v22

    .line 187
    if-eqz v22, :cond_6

    .line 188
    .line 189
    invoke-virtual {v2, v4, v13}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 190
    .line 191
    .line 192
    move-result v22

    .line 193
    move/from16 v23, v22

    .line 194
    .line 195
    const/16 v22, 0x1

    .line 196
    .line 197
    goto :goto_0

    .line 198
    :cond_6
    move/from16 v22, v13

    .line 199
    .line 200
    move/from16 v23, v22

    .line 201
    .line 202
    :goto_0
    invoke-virtual {v0, v10, v6}, Lq/y;->j(Landroid/content/Context;Lq/X;)V

    .line 203
    .line 204
    .line 205
    invoke-virtual {v2, v8}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 206
    .line 207
    .line 208
    move-result v24

    .line 209
    if-eqz v24, :cond_7

    .line 210
    .line 211
    invoke-virtual {v2, v8}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 212
    .line 213
    .line 214
    move-result-object v24

    .line 215
    goto :goto_1

    .line 216
    :cond_7
    const/16 v24, 0x0

    .line 217
    .line 218
    :goto_1
    invoke-virtual {v2, v15}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 219
    .line 220
    .line 221
    move-result v25

    .line 222
    if-eqz v25, :cond_8

    .line 223
    .line 224
    invoke-virtual {v2, v15}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 225
    .line 226
    .line 227
    move-result-object v2

    .line 228
    goto :goto_2

    .line 229
    :cond_8
    const/4 v2, 0x0

    .line 230
    :goto_2
    invoke-virtual {v6}, Lq/X;->g()V

    .line 231
    .line 232
    .line 233
    goto :goto_3

    .line 234
    :cond_9
    move/from16 v22, v13

    .line 235
    .line 236
    move/from16 v23, v22

    .line 237
    .line 238
    const/4 v2, 0x0

    .line 239
    const/16 v24, 0x0

    .line 240
    .line 241
    :goto_3
    new-instance v6, Lq/X;

    .line 242
    .line 243
    invoke-virtual {v10, v3, v12, v5, v13}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 244
    .line 245
    .line 246
    move-result-object v12

    .line 247
    invoke-direct {v6, v10, v12}, Lq/X;-><init>(Landroid/content/Context;Landroid/content/res/TypedArray;)V

    .line 248
    .line 249
    .line 250
    if-nez v1, :cond_a

    .line 251
    .line 252
    invoke-virtual {v12, v4}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 253
    .line 254
    .line 255
    move-result v25

    .line 256
    if-eqz v25, :cond_a

    .line 257
    .line 258
    invoke-virtual {v12, v4, v13}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 259
    .line 260
    .line 261
    move-result v23

    .line 262
    const/16 v22, 0x1

    .line 263
    .line 264
    :cond_a
    move/from16 v4, v23

    .line 265
    .line 266
    invoke-virtual {v12, v8}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 267
    .line 268
    .line 269
    move-result v23

    .line 270
    if-eqz v23, :cond_b

    .line 271
    .line 272
    invoke-virtual {v12, v8}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 273
    .line 274
    .line 275
    move-result-object v24

    .line 276
    :cond_b
    invoke-virtual {v12, v15}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 277
    .line 278
    .line 279
    move-result v23

    .line 280
    if-eqz v23, :cond_c

    .line 281
    .line 282
    invoke-virtual {v12, v15}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 283
    .line 284
    .line 285
    move-result-object v2

    .line 286
    :cond_c
    invoke-virtual {v12, v13}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 287
    .line 288
    .line 289
    move-result v23

    .line 290
    const/4 v8, 0x0

    .line 291
    if-eqz v23, :cond_d

    .line 292
    .line 293
    invoke-virtual {v12, v13, v14}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 294
    .line 295
    .line 296
    move-result v12

    .line 297
    if-nez v12, :cond_d

    .line 298
    .line 299
    invoke-virtual {v7, v13, v8}, Landroid/widget/TextView;->setTextSize(IF)V

    .line 300
    .line 301
    .line 302
    :cond_d
    invoke-virtual {v0, v10, v6}, Lq/y;->j(Landroid/content/Context;Lq/X;)V

    .line 303
    .line 304
    .line 305
    invoke-virtual {v6}, Lq/X;->g()V

    .line 306
    .line 307
    .line 308
    if-nez v1, :cond_e

    .line 309
    .line 310
    if-eqz v22, :cond_e

    .line 311
    .line 312
    invoke-virtual {v7, v4}, Landroid/widget/TextView;->setAllCaps(Z)V

    .line 313
    .line 314
    .line 315
    :cond_e
    iget-object v1, v0, Lq/y;->l:Landroid/graphics/Typeface;

    .line 316
    .line 317
    if-eqz v1, :cond_10

    .line 318
    .line 319
    iget v4, v0, Lq/y;->k:I

    .line 320
    .line 321
    if-ne v4, v14, :cond_f

    .line 322
    .line 323
    iget v4, v0, Lq/y;->j:I

    .line 324
    .line 325
    invoke-virtual {v7, v1, v4}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;I)V

    .line 326
    .line 327
    .line 328
    goto :goto_4

    .line 329
    :cond_f
    invoke-virtual {v7, v1}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    .line 330
    .line 331
    .line 332
    :cond_10
    :goto_4
    if-eqz v2, :cond_11

    .line 333
    .line 334
    invoke-static {v7, v2}, Lq/y$c;->d(Landroid/widget/TextView;Ljava/lang/String;)Z

    .line 335
    .line 336
    .line 337
    :cond_11
    if-eqz v24, :cond_12

    .line 338
    .line 339
    invoke-static/range {v24 .. v24}, Lq/y$b;->a(Ljava/lang/String;)Landroid/os/LocaleList;

    .line 340
    .line 341
    .line 342
    move-result-object v1

    .line 343
    invoke-static {v7, v1}, Lq/y$b;->b(Landroid/widget/TextView;Landroid/os/LocaleList;)V

    .line 344
    .line 345
    .line 346
    :cond_12
    sget-object v2, Lj/a;->i:[I

    .line 347
    .line 348
    iget-object v12, v0, Lq/y;->i:Lq/B;

    .line 349
    .line 350
    iget-object v0, v12, Lq/B;->h:Landroid/content/Context;

    .line 351
    .line 352
    invoke-virtual {v0, v3, v2, v5, v13}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 353
    .line 354
    .line 355
    move-result-object v4

    .line 356
    move-object v1, v0

    .line 357
    iget-object v0, v12, Lq/B;->g:Landroid/widget/TextView;

    .line 358
    .line 359
    move-object v6, v1

    .line 360
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 361
    .line 362
    .line 363
    move-result-object v1

    .line 364
    move-object/from16 v22, v6

    .line 365
    .line 366
    const/4 v6, 0x0

    .line 367
    move/from16 v23, v8

    .line 368
    .line 369
    const/4 v8, 0x4

    .line 370
    const/4 v9, 0x2

    .line 371
    const/4 v15, 0x5

    .line 372
    invoke-static/range {v0 .. v6}, Lx2/E$i;->b(Landroid/view/View;Landroid/content/Context;[ILandroid/util/AttributeSet;Landroid/content/res/TypedArray;II)V

    .line 373
    .line 374
    .line 375
    invoke-virtual {v4, v15}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 376
    .line 377
    .line 378
    move-result v0

    .line 379
    if-eqz v0, :cond_13

    .line 380
    .line 381
    invoke-virtual {v4, v15, v13}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 382
    .line 383
    .line 384
    move-result v0

    .line 385
    iput v0, v12, Lq/B;->a:I

    .line 386
    .line 387
    :cond_13
    invoke-virtual {v4, v8}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 388
    .line 389
    .line 390
    move-result v0

    .line 391
    const/high16 v1, -0x40800000    # -1.0f

    .line 392
    .line 393
    if-eqz v0, :cond_14

    .line 394
    .line 395
    invoke-virtual {v4, v8, v1}, Landroid/content/res/TypedArray;->getDimension(IF)F

    .line 396
    .line 397
    .line 398
    move-result v0

    .line 399
    goto :goto_5

    .line 400
    :cond_14
    move v0, v1

    .line 401
    :goto_5
    invoke-virtual {v4, v9}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 402
    .line 403
    .line 404
    move-result v5

    .line 405
    if-eqz v5, :cond_15

    .line 406
    .line 407
    invoke-virtual {v4, v9, v1}, Landroid/content/res/TypedArray;->getDimension(IF)F

    .line 408
    .line 409
    .line 410
    move-result v5

    .line 411
    :goto_6
    const/4 v6, 0x1

    .line 412
    goto :goto_7

    .line 413
    :cond_15
    move v5, v1

    .line 414
    goto :goto_6

    .line 415
    :goto_7
    invoke-virtual {v4, v6}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 416
    .line 417
    .line 418
    move-result v8

    .line 419
    if-eqz v8, :cond_16

    .line 420
    .line 421
    invoke-virtual {v4, v6, v1}, Landroid/content/res/TypedArray;->getDimension(IF)F

    .line 422
    .line 423
    .line 424
    move-result v8

    .line 425
    :goto_8
    const/4 v6, 0x3

    .line 426
    goto :goto_9

    .line 427
    :cond_16
    move v8, v1

    .line 428
    goto :goto_8

    .line 429
    :goto_9
    invoke-virtual {v4, v6}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 430
    .line 431
    .line 432
    move-result v18

    .line 433
    if-eqz v18, :cond_1a

    .line 434
    .line 435
    invoke-virtual {v4, v6, v13}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 436
    .line 437
    .line 438
    move-result v15

    .line 439
    if-lez v15, :cond_1a

    .line 440
    .line 441
    invoke-virtual {v4}, Landroid/content/res/TypedArray;->getResources()Landroid/content/res/Resources;

    .line 442
    .line 443
    .line 444
    move-result-object v6

    .line 445
    invoke-virtual {v6, v15}, Landroid/content/res/Resources;->obtainTypedArray(I)Landroid/content/res/TypedArray;

    .line 446
    .line 447
    .line 448
    move-result-object v6

    .line 449
    invoke-virtual {v6}, Landroid/content/res/TypedArray;->length()I

    .line 450
    .line 451
    .line 452
    move-result v15

    .line 453
    move/from16 v21, v13

    .line 454
    .line 455
    new-array v13, v15, [I

    .line 456
    .line 457
    if-lez v15, :cond_19

    .line 458
    .line 459
    move/from16 v9, v21

    .line 460
    .line 461
    :goto_a
    if-ge v9, v15, :cond_17

    .line 462
    .line 463
    invoke-virtual {v6, v9, v14}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 464
    .line 465
    .line 466
    move-result v26

    .line 467
    aput v26, v13, v9

    .line 468
    .line 469
    const/4 v14, 0x1

    .line 470
    add-int/2addr v9, v14

    .line 471
    const/4 v14, -0x1

    .line 472
    goto :goto_a

    .line 473
    :cond_17
    const/4 v14, 0x1

    .line 474
    invoke-static {v13}, Lq/B;->a([I)[I

    .line 475
    .line 476
    .line 477
    move-result-object v9

    .line 478
    iput-object v9, v12, Lq/B;->e:[I

    .line 479
    .line 480
    array-length v13, v9

    .line 481
    if-lez v13, :cond_18

    .line 482
    .line 483
    move v15, v14

    .line 484
    goto :goto_b

    .line 485
    :cond_18
    move/from16 v15, v21

    .line 486
    .line 487
    :goto_b
    iput-boolean v15, v12, Lq/B;->f:Z

    .line 488
    .line 489
    if-eqz v15, :cond_19

    .line 490
    .line 491
    iput v14, v12, Lq/B;->a:I

    .line 492
    .line 493
    aget v15, v9, v21

    .line 494
    .line 495
    int-to-float v15, v15

    .line 496
    iput v15, v12, Lq/B;->c:F

    .line 497
    .line 498
    sub-int/2addr v13, v14

    .line 499
    aget v9, v9, v13

    .line 500
    .line 501
    int-to-float v9, v9

    .line 502
    iput v9, v12, Lq/B;->d:F

    .line 503
    .line 504
    iput v1, v12, Lq/B;->b:F

    .line 505
    .line 506
    :cond_19
    invoke-virtual {v6}, Landroid/content/res/TypedArray;->recycle()V

    .line 507
    .line 508
    .line 509
    goto :goto_c

    .line 510
    :cond_1a
    move/from16 v21, v13

    .line 511
    .line 512
    :goto_c
    invoke-virtual {v4}, Landroid/content/res/TypedArray;->recycle()V

    .line 513
    .line 514
    .line 515
    invoke-virtual {v12}, Lq/B;->b()Z

    .line 516
    .line 517
    .line 518
    move-result v4

    .line 519
    if-eqz v4, :cond_24

    .line 520
    .line 521
    iget v4, v12, Lq/B;->a:I

    .line 522
    .line 523
    const/4 v14, 0x1

    .line 524
    if-ne v4, v14, :cond_25

    .line 525
    .line 526
    iget-boolean v4, v12, Lq/B;->f:Z

    .line 527
    .line 528
    if-nez v4, :cond_21

    .line 529
    .line 530
    invoke-virtual/range {v22 .. v22}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 531
    .line 532
    .line 533
    move-result-object v4

    .line 534
    invoke-virtual {v4}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 535
    .line 536
    .line 537
    move-result-object v4

    .line 538
    cmpl-float v6, v5, v1

    .line 539
    .line 540
    if-nez v6, :cond_1b

    .line 541
    .line 542
    const/high16 v5, 0x41400000    # 12.0f

    .line 543
    .line 544
    const/4 v9, 0x2

    .line 545
    invoke-static {v9, v5, v4}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    .line 546
    .line 547
    .line 548
    move-result v5

    .line 549
    goto :goto_d

    .line 550
    :cond_1b
    const/4 v9, 0x2

    .line 551
    :goto_d
    cmpl-float v6, v8, v1

    .line 552
    .line 553
    if-nez v6, :cond_1c

    .line 554
    .line 555
    const/high16 v6, 0x42e00000    # 112.0f

    .line 556
    .line 557
    invoke-static {v9, v6, v4}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    .line 558
    .line 559
    .line 560
    move-result v8

    .line 561
    :cond_1c
    cmpl-float v4, v0, v1

    .line 562
    .line 563
    if-nez v4, :cond_1d

    .line 564
    .line 565
    const/high16 v0, 0x3f800000    # 1.0f

    .line 566
    .line 567
    :cond_1d
    cmpg-float v4, v5, v23

    .line 568
    .line 569
    const-string v6, "px) is less or equal to (0px)"

    .line 570
    .line 571
    if-lez v4, :cond_20

    .line 572
    .line 573
    cmpg-float v4, v8, v5

    .line 574
    .line 575
    if-lez v4, :cond_1f

    .line 576
    .line 577
    cmpg-float v4, v0, v23

    .line 578
    .line 579
    if-lez v4, :cond_1e

    .line 580
    .line 581
    const/4 v14, 0x1

    .line 582
    iput v14, v12, Lq/B;->a:I

    .line 583
    .line 584
    iput v5, v12, Lq/B;->c:F

    .line 585
    .line 586
    iput v8, v12, Lq/B;->d:F

    .line 587
    .line 588
    iput v0, v12, Lq/B;->b:F

    .line 589
    .line 590
    move/from16 v0, v21

    .line 591
    .line 592
    iput-boolean v0, v12, Lq/B;->f:Z

    .line 593
    .line 594
    goto :goto_e

    .line 595
    :cond_1e
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 596
    .line 597
    new-instance v2, Ljava/lang/StringBuilder;

    .line 598
    .line 599
    const-string v3, "The auto-size step granularity ("

    .line 600
    .line 601
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 602
    .line 603
    .line 604
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 605
    .line 606
    .line 607
    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 608
    .line 609
    .line 610
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 611
    .line 612
    .line 613
    move-result-object v0

    .line 614
    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 615
    .line 616
    .line 617
    throw v1

    .line 618
    :cond_1f
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 619
    .line 620
    new-instance v1, Ljava/lang/StringBuilder;

    .line 621
    .line 622
    const-string v2, "Maximum auto-size text size ("

    .line 623
    .line 624
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 625
    .line 626
    .line 627
    invoke-virtual {v1, v8}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 628
    .line 629
    .line 630
    const-string v2, "px) is less or equal to minimum auto-size text size ("

    .line 631
    .line 632
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 633
    .line 634
    .line 635
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 636
    .line 637
    .line 638
    const-string v2, "px)"

    .line 639
    .line 640
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 641
    .line 642
    .line 643
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 644
    .line 645
    .line 646
    move-result-object v1

    .line 647
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 648
    .line 649
    .line 650
    throw v0

    .line 651
    :cond_20
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 652
    .line 653
    new-instance v1, Ljava/lang/StringBuilder;

    .line 654
    .line 655
    const-string v2, "Minimum auto-size text size ("

    .line 656
    .line 657
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 658
    .line 659
    .line 660
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 661
    .line 662
    .line 663
    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 664
    .line 665
    .line 666
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 667
    .line 668
    .line 669
    move-result-object v1

    .line 670
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 671
    .line 672
    .line 673
    throw v0

    .line 674
    :cond_21
    :goto_e
    invoke-virtual {v12}, Lq/B;->b()Z

    .line 675
    .line 676
    .line 677
    move-result v0

    .line 678
    if-eqz v0, :cond_25

    .line 679
    .line 680
    iget v0, v12, Lq/B;->a:I

    .line 681
    .line 682
    const/4 v14, 0x1

    .line 683
    if-ne v0, v14, :cond_25

    .line 684
    .line 685
    iget-boolean v0, v12, Lq/B;->f:Z

    .line 686
    .line 687
    if-eqz v0, :cond_22

    .line 688
    .line 689
    iget-object v0, v12, Lq/B;->e:[I

    .line 690
    .line 691
    array-length v0, v0

    .line 692
    if-nez v0, :cond_25

    .line 693
    .line 694
    :cond_22
    iget v0, v12, Lq/B;->d:F

    .line 695
    .line 696
    iget v4, v12, Lq/B;->c:F

    .line 697
    .line 698
    sub-float/2addr v0, v4

    .line 699
    iget v4, v12, Lq/B;->b:F

    .line 700
    .line 701
    div-float/2addr v0, v4

    .line 702
    float-to-double v4, v0

    .line 703
    invoke-static {v4, v5}, Ljava/lang/Math;->floor(D)D

    .line 704
    .line 705
    .line 706
    move-result-wide v4

    .line 707
    double-to-int v0, v4

    .line 708
    const/16 v20, 0x1

    .line 709
    .line 710
    add-int/lit8 v0, v0, 0x1

    .line 711
    .line 712
    new-array v4, v0, [I

    .line 713
    .line 714
    const/4 v5, 0x0

    .line 715
    :goto_f
    if-ge v5, v0, :cond_23

    .line 716
    .line 717
    iget v6, v12, Lq/B;->c:F

    .line 718
    .line 719
    int-to-float v8, v5

    .line 720
    iget v9, v12, Lq/B;->b:F

    .line 721
    .line 722
    mul-float/2addr v8, v9

    .line 723
    add-float/2addr v8, v6

    .line 724
    invoke-static {v8}, Ljava/lang/Math;->round(F)I

    .line 725
    .line 726
    .line 727
    move-result v6

    .line 728
    aput v6, v4, v5

    .line 729
    .line 730
    add-int/lit8 v5, v5, 0x1

    .line 731
    .line 732
    const/16 v20, 0x1

    .line 733
    .line 734
    goto :goto_f

    .line 735
    :cond_23
    invoke-static {v4}, Lq/B;->a([I)[I

    .line 736
    .line 737
    .line 738
    move-result-object v0

    .line 739
    iput-object v0, v12, Lq/B;->e:[I

    .line 740
    .line 741
    goto :goto_10

    .line 742
    :cond_24
    move/from16 v0, v21

    .line 743
    .line 744
    iput v0, v12, Lq/B;->a:I

    .line 745
    .line 746
    :cond_25
    :goto_10
    iget v0, v12, Lq/B;->a:I

    .line 747
    .line 748
    if-eqz v0, :cond_27

    .line 749
    .line 750
    iget-object v0, v12, Lq/B;->e:[I

    .line 751
    .line 752
    array-length v4, v0

    .line 753
    if-lez v4, :cond_27

    .line 754
    .line 755
    invoke-static {v7}, Lq/y$c;->a(Landroid/widget/TextView;)I

    .line 756
    .line 757
    .line 758
    move-result v4

    .line 759
    int-to-float v4, v4

    .line 760
    cmpl-float v4, v4, v1

    .line 761
    .line 762
    if-eqz v4, :cond_26

    .line 763
    .line 764
    iget v0, v12, Lq/B;->c:F

    .line 765
    .line 766
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 767
    .line 768
    .line 769
    move-result v0

    .line 770
    iget v4, v12, Lq/B;->d:F

    .line 771
    .line 772
    invoke-static {v4}, Ljava/lang/Math;->round(F)I

    .line 773
    .line 774
    .line 775
    move-result v4

    .line 776
    iget v5, v12, Lq/B;->b:F

    .line 777
    .line 778
    invoke-static {v5}, Ljava/lang/Math;->round(F)I

    .line 779
    .line 780
    .line 781
    move-result v5

    .line 782
    const/4 v6, 0x0

    .line 783
    invoke-static {v7, v0, v4, v5, v6}, Lq/y$c;->b(Landroid/widget/TextView;IIII)V

    .line 784
    .line 785
    .line 786
    goto :goto_11

    .line 787
    :cond_26
    const/4 v6, 0x0

    .line 788
    invoke-static {v7, v0, v6}, Lq/y$c;->c(Landroid/widget/TextView;[II)V

    .line 789
    .line 790
    .line 791
    :cond_27
    :goto_11
    invoke-virtual {v10, v3, v2}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 792
    .line 793
    .line 794
    move-result-object v0

    .line 795
    const/16 v2, 0x8

    .line 796
    .line 797
    const/4 v3, -0x1

    .line 798
    invoke-virtual {v0, v2, v3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 799
    .line 800
    .line 801
    move-result v2

    .line 802
    if-eq v2, v3, :cond_28

    .line 803
    .line 804
    invoke-virtual {v11, v10, v2}, Lq/j;->b(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 805
    .line 806
    .line 807
    move-result-object v2

    .line 808
    :goto_12
    const/16 v4, 0xd

    .line 809
    .line 810
    goto :goto_13

    .line 811
    :cond_28
    const/4 v2, 0x0

    .line 812
    goto :goto_12

    .line 813
    :goto_13
    invoke-virtual {v0, v4, v3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 814
    .line 815
    .line 816
    move-result v4

    .line 817
    if-eq v4, v3, :cond_29

    .line 818
    .line 819
    invoke-virtual {v11, v10, v4}, Lq/j;->b(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 820
    .line 821
    .line 822
    move-result-object v4

    .line 823
    goto :goto_14

    .line 824
    :cond_29
    const/4 v4, 0x0

    .line 825
    :goto_14
    const/16 v5, 0x9

    .line 826
    .line 827
    invoke-virtual {v0, v5, v3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 828
    .line 829
    .line 830
    move-result v5

    .line 831
    if-eq v5, v3, :cond_2a

    .line 832
    .line 833
    invoke-virtual {v11, v10, v5}, Lq/j;->b(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 834
    .line 835
    .line 836
    move-result-object v5

    .line 837
    :goto_15
    const/4 v6, 0x6

    .line 838
    goto :goto_16

    .line 839
    :cond_2a
    const/4 v5, 0x0

    .line 840
    goto :goto_15

    .line 841
    :goto_16
    invoke-virtual {v0, v6, v3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 842
    .line 843
    .line 844
    move-result v6

    .line 845
    if-eq v6, v3, :cond_2b

    .line 846
    .line 847
    invoke-virtual {v11, v10, v6}, Lq/j;->b(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 848
    .line 849
    .line 850
    move-result-object v6

    .line 851
    goto :goto_17

    .line 852
    :cond_2b
    const/4 v6, 0x0

    .line 853
    :goto_17
    const/16 v8, 0xa

    .line 854
    .line 855
    invoke-virtual {v0, v8, v3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 856
    .line 857
    .line 858
    move-result v8

    .line 859
    if-eq v8, v3, :cond_2c

    .line 860
    .line 861
    invoke-virtual {v11, v10, v8}, Lq/j;->b(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 862
    .line 863
    .line 864
    move-result-object v8

    .line 865
    goto :goto_18

    .line 866
    :cond_2c
    const/4 v8, 0x0

    .line 867
    :goto_18
    const/4 v9, 0x7

    .line 868
    invoke-virtual {v0, v9, v3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 869
    .line 870
    .line 871
    move-result v9

    .line 872
    if-eq v9, v3, :cond_2d

    .line 873
    .line 874
    invoke-virtual {v11, v10, v9}, Lq/j;->b(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 875
    .line 876
    .line 877
    move-result-object v3

    .line 878
    goto :goto_19

    .line 879
    :cond_2d
    const/4 v3, 0x0

    .line 880
    :goto_19
    if-nez v8, :cond_38

    .line 881
    .line 882
    if-eqz v3, :cond_2e

    .line 883
    .line 884
    goto :goto_22

    .line 885
    :cond_2e
    if-nez v2, :cond_2f

    .line 886
    .line 887
    if-nez v4, :cond_2f

    .line 888
    .line 889
    if-nez v5, :cond_2f

    .line 890
    .line 891
    if-eqz v6, :cond_3d

    .line 892
    .line 893
    :cond_2f
    invoke-virtual {v7}, Landroid/widget/TextView;->getCompoundDrawablesRelative()[Landroid/graphics/drawable/Drawable;

    .line 894
    .line 895
    .line 896
    move-result-object v3

    .line 897
    const/16 v21, 0x0

    .line 898
    .line 899
    aget-object v8, v3, v21

    .line 900
    .line 901
    if-nez v8, :cond_30

    .line 902
    .line 903
    const/16 v24, 0x2

    .line 904
    .line 905
    aget-object v9, v3, v24

    .line 906
    .line 907
    if-eqz v9, :cond_31

    .line 908
    .line 909
    :cond_30
    const/16 v19, 0x3

    .line 910
    .line 911
    goto :goto_1e

    .line 912
    :cond_31
    invoke-virtual {v7}, Landroid/widget/TextView;->getCompoundDrawables()[Landroid/graphics/drawable/Drawable;

    .line 913
    .line 914
    .line 915
    move-result-object v3

    .line 916
    if-eqz v2, :cond_32

    .line 917
    .line 918
    goto :goto_1a

    .line 919
    :cond_32
    aget-object v2, v3, v21

    .line 920
    .line 921
    :goto_1a
    if-eqz v4, :cond_33

    .line 922
    .line 923
    goto :goto_1b

    .line 924
    :cond_33
    const/16 v20, 0x1

    .line 925
    .line 926
    aget-object v4, v3, v20

    .line 927
    .line 928
    :goto_1b
    if-eqz v5, :cond_34

    .line 929
    .line 930
    goto :goto_1c

    .line 931
    :cond_34
    const/16 v24, 0x2

    .line 932
    .line 933
    aget-object v5, v3, v24

    .line 934
    .line 935
    :goto_1c
    if-eqz v6, :cond_35

    .line 936
    .line 937
    goto :goto_1d

    .line 938
    :cond_35
    const/16 v19, 0x3

    .line 939
    .line 940
    aget-object v6, v3, v19

    .line 941
    .line 942
    :goto_1d
    invoke-virtual {v7, v2, v4, v5, v6}, Landroid/widget/TextView;->setCompoundDrawablesWithIntrinsicBounds(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 943
    .line 944
    .line 945
    goto :goto_27

    .line 946
    :goto_1e
    if-eqz v4, :cond_36

    .line 947
    .line 948
    goto :goto_1f

    .line 949
    :cond_36
    const/16 v20, 0x1

    .line 950
    .line 951
    aget-object v4, v3, v20

    .line 952
    .line 953
    :goto_1f
    if-eqz v6, :cond_37

    .line 954
    .line 955
    :goto_20
    const/16 v24, 0x2

    .line 956
    .line 957
    goto :goto_21

    .line 958
    :cond_37
    aget-object v6, v3, v19

    .line 959
    .line 960
    goto :goto_20

    .line 961
    :goto_21
    aget-object v2, v3, v24

    .line 962
    .line 963
    invoke-virtual {v7, v8, v4, v2, v6}, Landroid/widget/TextView;->setCompoundDrawablesRelativeWithIntrinsicBounds(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 964
    .line 965
    .line 966
    goto :goto_27

    .line 967
    :cond_38
    :goto_22
    invoke-virtual {v7}, Landroid/widget/TextView;->getCompoundDrawablesRelative()[Landroid/graphics/drawable/Drawable;

    .line 968
    .line 969
    .line 970
    move-result-object v2

    .line 971
    if-eqz v8, :cond_39

    .line 972
    .line 973
    goto :goto_23

    .line 974
    :cond_39
    const/16 v21, 0x0

    .line 975
    .line 976
    aget-object v8, v2, v21

    .line 977
    .line 978
    :goto_23
    if-eqz v4, :cond_3a

    .line 979
    .line 980
    goto :goto_24

    .line 981
    :cond_3a
    const/16 v20, 0x1

    .line 982
    .line 983
    aget-object v4, v2, v20

    .line 984
    .line 985
    :goto_24
    if-eqz v3, :cond_3b

    .line 986
    .line 987
    goto :goto_25

    .line 988
    :cond_3b
    const/16 v24, 0x2

    .line 989
    .line 990
    aget-object v3, v2, v24

    .line 991
    .line 992
    :goto_25
    if-eqz v6, :cond_3c

    .line 993
    .line 994
    goto :goto_26

    .line 995
    :cond_3c
    const/16 v19, 0x3

    .line 996
    .line 997
    aget-object v6, v2, v19

    .line 998
    .line 999
    :goto_26
    invoke-virtual {v7, v8, v4, v3, v6}, Landroid/widget/TextView;->setCompoundDrawablesRelativeWithIntrinsicBounds(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 1000
    .line 1001
    .line 1002
    :cond_3d
    :goto_27
    const/16 v2, 0xb

    .line 1003
    .line 1004
    invoke-virtual {v0, v2}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 1005
    .line 1006
    .line 1007
    move-result v3

    .line 1008
    if-eqz v3, :cond_3f

    .line 1009
    .line 1010
    invoke-virtual {v0, v2}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 1011
    .line 1012
    .line 1013
    move-result v3

    .line 1014
    if-eqz v3, :cond_3e

    .line 1015
    .line 1016
    const/4 v6, 0x0

    .line 1017
    invoke-virtual {v0, v2, v6}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 1018
    .line 1019
    .line 1020
    move-result v3

    .line 1021
    if-eqz v3, :cond_3e

    .line 1022
    .line 1023
    invoke-static {v10, v3}, Ll2/a;->b(Landroid/content/Context;I)Landroid/content/res/ColorStateList;

    .line 1024
    .line 1025
    .line 1026
    move-result-object v3

    .line 1027
    if-eqz v3, :cond_3e

    .line 1028
    .line 1029
    goto :goto_28

    .line 1030
    :cond_3e
    invoke-virtual {v0, v2}, Landroid/content/res/TypedArray;->getColorStateList(I)Landroid/content/res/ColorStateList;

    .line 1031
    .line 1032
    .line 1033
    move-result-object v3

    .line 1034
    :goto_28
    invoke-virtual {v7, v3}, Landroid/widget/TextView;->setCompoundDrawableTintList(Landroid/content/res/ColorStateList;)V

    .line 1035
    .line 1036
    .line 1037
    :cond_3f
    const/16 v2, 0xc

    .line 1038
    .line 1039
    invoke-virtual {v0, v2}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 1040
    .line 1041
    .line 1042
    move-result v3

    .line 1043
    if-eqz v3, :cond_40

    .line 1044
    .line 1045
    const/4 v3, -0x1

    .line 1046
    invoke-virtual {v0, v2, v3}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 1047
    .line 1048
    .line 1049
    move-result v2

    .line 1050
    const/4 v4, 0x0

    .line 1051
    invoke-static {v2, v4}, Lq/F;->c(ILandroid/graphics/PorterDuff$Mode;)Landroid/graphics/PorterDuff$Mode;

    .line 1052
    .line 1053
    .line 1054
    move-result-object v2

    .line 1055
    invoke-virtual {v7, v2}, Landroid/widget/TextView;->setCompoundDrawableTintMode(Landroid/graphics/PorterDuff$Mode;)V

    .line 1056
    .line 1057
    .line 1058
    :goto_29
    const/16 v2, 0xf

    .line 1059
    .line 1060
    goto :goto_2a

    .line 1061
    :cond_40
    const/4 v3, -0x1

    .line 1062
    goto :goto_29

    .line 1063
    :goto_2a
    invoke-virtual {v0, v2, v3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 1064
    .line 1065
    .line 1066
    move-result v4

    .line 1067
    const/16 v2, 0x12

    .line 1068
    .line 1069
    invoke-virtual {v0, v2, v3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 1070
    .line 1071
    .line 1072
    move-result v2

    .line 1073
    const/16 v3, 0x13

    .line 1074
    .line 1075
    invoke-virtual {v0, v3}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 1076
    .line 1077
    .line 1078
    move-result v5

    .line 1079
    if-eqz v5, :cond_42

    .line 1080
    .line 1081
    invoke-virtual {v0, v3}, Landroid/content/res/TypedArray;->peekValue(I)Landroid/util/TypedValue;

    .line 1082
    .line 1083
    .line 1084
    move-result-object v5

    .line 1085
    if-eqz v5, :cond_41

    .line 1086
    .line 1087
    iget v6, v5, Landroid/util/TypedValue;->type:I

    .line 1088
    .line 1089
    const/4 v15, 0x5

    .line 1090
    if-ne v6, v15, :cond_41

    .line 1091
    .line 1092
    iget v3, v5, Landroid/util/TypedValue;->data:I

    .line 1093
    .line 1094
    const/16 v25, 0xf

    .line 1095
    .line 1096
    and-int/lit8 v5, v3, 0xf

    .line 1097
    .line 1098
    invoke-static {v3}, Landroid/util/TypedValue;->complexToFloat(I)F

    .line 1099
    .line 1100
    .line 1101
    move-result v3

    .line 1102
    move v6, v5

    .line 1103
    const/4 v5, -0x1

    .line 1104
    goto :goto_2c

    .line 1105
    :cond_41
    const/4 v5, -0x1

    .line 1106
    invoke-virtual {v0, v3, v5}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 1107
    .line 1108
    .line 1109
    move-result v3

    .line 1110
    int-to-float v3, v3

    .line 1111
    :goto_2b
    move v6, v5

    .line 1112
    goto :goto_2c

    .line 1113
    :cond_42
    const/4 v5, -0x1

    .line 1114
    move v3, v1

    .line 1115
    goto :goto_2b

    .line 1116
    :goto_2c
    invoke-virtual {v0}, Landroid/content/res/TypedArray;->recycle()V

    .line 1117
    .line 1118
    .line 1119
    if-eq v4, v5, :cond_43

    .line 1120
    .line 1121
    invoke-static {v4}, Lg1/c;->e(I)V

    .line 1122
    .line 1123
    .line 1124
    invoke-virtual {v7, v4}, Landroid/widget/TextView;->setFirstBaselineToTopHeight(I)V

    .line 1125
    .line 1126
    .line 1127
    :cond_43
    if-eq v2, v5, :cond_45

    .line 1128
    .line 1129
    invoke-static {v2}, Lg1/c;->e(I)V

    .line 1130
    .line 1131
    .line 1132
    invoke-virtual {v7}, Landroid/widget/TextView;->getPaint()Landroid/text/TextPaint;

    .line 1133
    .line 1134
    .line 1135
    move-result-object v0

    .line 1136
    invoke-virtual {v0}, Landroid/graphics/Paint;->getFontMetricsInt()Landroid/graphics/Paint$FontMetricsInt;

    .line 1137
    .line 1138
    .line 1139
    move-result-object v0

    .line 1140
    invoke-virtual {v7}, Landroid/widget/TextView;->getIncludeFontPadding()Z

    .line 1141
    .line 1142
    .line 1143
    move-result v4

    .line 1144
    if-eqz v4, :cond_44

    .line 1145
    .line 1146
    iget v0, v0, Landroid/graphics/Paint$FontMetricsInt;->bottom:I

    .line 1147
    .line 1148
    goto :goto_2d

    .line 1149
    :cond_44
    iget v0, v0, Landroid/graphics/Paint$FontMetricsInt;->descent:I

    .line 1150
    .line 1151
    :goto_2d
    invoke-static {v0}, Ljava/lang/Math;->abs(I)I

    .line 1152
    .line 1153
    .line 1154
    move-result v4

    .line 1155
    if-le v2, v4, :cond_45

    .line 1156
    .line 1157
    sub-int/2addr v2, v0

    .line 1158
    invoke-virtual {v7}, Landroid/view/View;->getPaddingLeft()I

    .line 1159
    .line 1160
    .line 1161
    move-result v0

    .line 1162
    invoke-virtual {v7}, Landroid/view/View;->getPaddingTop()I

    .line 1163
    .line 1164
    .line 1165
    move-result v4

    .line 1166
    invoke-virtual {v7}, Landroid/view/View;->getPaddingRight()I

    .line 1167
    .line 1168
    .line 1169
    move-result v5

    .line 1170
    invoke-virtual {v7, v0, v4, v5, v2}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 1171
    .line 1172
    .line 1173
    :cond_45
    cmpl-float v0, v3, v1

    .line 1174
    .line 1175
    if-eqz v0, :cond_48

    .line 1176
    .line 1177
    const/4 v5, -0x1

    .line 1178
    if-ne v6, v5, :cond_46

    .line 1179
    .line 1180
    float-to-int v0, v3

    .line 1181
    invoke-static {v7, v0}, LB2/f;->b(Landroid/widget/TextView;I)V

    .line 1182
    .line 1183
    .line 1184
    return-void

    .line 1185
    :cond_46
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 1186
    .line 1187
    const/16 v1, 0x22

    .line 1188
    .line 1189
    if-lt v0, v1, :cond_47

    .line 1190
    .line 1191
    invoke-static {v7, v6, v3}, LB2/f$a;->a(Landroid/widget/TextView;IF)V

    .line 1192
    .line 1193
    .line 1194
    return-void

    .line 1195
    :cond_47
    invoke-virtual {v7}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 1196
    .line 1197
    .line 1198
    move-result-object v0

    .line 1199
    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 1200
    .line 1201
    .line 1202
    move-result-object v0

    .line 1203
    invoke-static {v6, v3, v0}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    .line 1204
    .line 1205
    .line 1206
    move-result v0

    .line 1207
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 1208
    .line 1209
    .line 1210
    move-result v0

    .line 1211
    invoke-static {v7, v0}, LB2/f;->b(Landroid/widget/TextView;I)V

    .line 1212
    .line 1213
    .line 1214
    :cond_48
    return-void
.end method

.method public final g(Landroid/content/Context;I)V
    .locals 5

    .line 1
    sget-object v0, Lj/a;->y:[I

    .line 2
    .line 3
    new-instance v1, Lq/X;

    .line 4
    .line 5
    invoke-virtual {p1, p2, v0}, Landroid/content/Context;->obtainStyledAttributes(I[I)Landroid/content/res/TypedArray;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    invoke-direct {v1, p1, p2}, Lq/X;-><init>(Landroid/content/Context;Landroid/content/res/TypedArray;)V

    .line 10
    .line 11
    .line 12
    const/16 v0, 0xe

    .line 13
    .line 14
    invoke-virtual {p2, v0}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    iget-object v3, p0, Lq/y;->a:Landroid/widget/TextView;

    .line 19
    .line 20
    const/4 v4, 0x0

    .line 21
    if-eqz v2, :cond_0

    .line 22
    .line 23
    invoke-virtual {p2, v0, v4}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    invoke-virtual {v3, v0}, Landroid/widget/TextView;->setAllCaps(Z)V

    .line 28
    .line 29
    .line 30
    :cond_0
    invoke-virtual {p2, v4}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    const/4 v0, -0x1

    .line 37
    invoke-virtual {p2, v4, v0}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-nez v0, :cond_1

    .line 42
    .line 43
    const/4 v0, 0x0

    .line 44
    invoke-virtual {v3, v4, v0}, Landroid/widget/TextView;->setTextSize(IF)V

    .line 45
    .line 46
    .line 47
    :cond_1
    invoke-virtual {p0, p1, v1}, Lq/y;->j(Landroid/content/Context;Lq/X;)V

    .line 48
    .line 49
    .line 50
    const/16 p1, 0xd

    .line 51
    .line 52
    invoke-virtual {p2, p1}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    if-eqz v0, :cond_2

    .line 57
    .line 58
    invoke-virtual {p2, p1}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    if-eqz p1, :cond_2

    .line 63
    .line 64
    invoke-static {v3, p1}, Lq/y$c;->d(Landroid/widget/TextView;Ljava/lang/String;)Z

    .line 65
    .line 66
    .line 67
    :cond_2
    invoke-virtual {v1}, Lq/X;->g()V

    .line 68
    .line 69
    .line 70
    iget-object p1, p0, Lq/y;->l:Landroid/graphics/Typeface;

    .line 71
    .line 72
    if-eqz p1, :cond_3

    .line 73
    .line 74
    iget p0, p0, Lq/y;->j:I

    .line 75
    .line 76
    invoke-virtual {v3, p1, p0}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;I)V

    .line 77
    .line 78
    .line 79
    :cond_3
    return-void
.end method

.method public final h(Landroid/content/res/ColorStateList;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lq/y;->h:Lq/V;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lq/V;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lq/y;->h:Lq/V;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lq/y;->h:Lq/V;

    .line 13
    .line 14
    iput-object p1, v0, Lq/V;->a:Landroid/content/res/ColorStateList;

    .line 15
    .line 16
    if-eqz p1, :cond_1

    .line 17
    .line 18
    const/4 p1, 0x1

    .line 19
    goto :goto_0

    .line 20
    :cond_1
    const/4 p1, 0x0

    .line 21
    :goto_0
    iput-boolean p1, v0, Lq/V;->d:Z

    .line 22
    .line 23
    iput-object v0, p0, Lq/y;->b:Lq/V;

    .line 24
    .line 25
    iput-object v0, p0, Lq/y;->c:Lq/V;

    .line 26
    .line 27
    iput-object v0, p0, Lq/y;->d:Lq/V;

    .line 28
    .line 29
    iput-object v0, p0, Lq/y;->e:Lq/V;

    .line 30
    .line 31
    iput-object v0, p0, Lq/y;->f:Lq/V;

    .line 32
    .line 33
    iput-object v0, p0, Lq/y;->g:Lq/V;

    .line 34
    .line 35
    return-void
.end method

.method public final i(Landroid/graphics/PorterDuff$Mode;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lq/y;->h:Lq/V;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lq/V;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lq/y;->h:Lq/V;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lq/y;->h:Lq/V;

    .line 13
    .line 14
    iput-object p1, v0, Lq/V;->b:Landroid/graphics/PorterDuff$Mode;

    .line 15
    .line 16
    if-eqz p1, :cond_1

    .line 17
    .line 18
    const/4 p1, 0x1

    .line 19
    goto :goto_0

    .line 20
    :cond_1
    const/4 p1, 0x0

    .line 21
    :goto_0
    iput-boolean p1, v0, Lq/V;->c:Z

    .line 22
    .line 23
    iput-object v0, p0, Lq/y;->b:Lq/V;

    .line 24
    .line 25
    iput-object v0, p0, Lq/y;->c:Lq/V;

    .line 26
    .line 27
    iput-object v0, p0, Lq/y;->d:Lq/V;

    .line 28
    .line 29
    iput-object v0, p0, Lq/y;->e:Lq/V;

    .line 30
    .line 31
    iput-object v0, p0, Lq/y;->f:Lq/V;

    .line 32
    .line 33
    iput-object v0, p0, Lq/y;->g:Lq/V;

    .line 34
    .line 35
    return-void
.end method

.method public final j(Landroid/content/Context;Lq/X;)V
    .locals 9

    .line 1
    iget v0, p0, Lq/y;->j:I

    .line 2
    .line 3
    iget-object v1, p2, Lq/X;->b:Landroid/content/res/TypedArray;

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    invoke-virtual {v1, v2, v0}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    iput v0, p0, Lq/y;->j:I

    .line 11
    .line 12
    const/16 v0, 0xb

    .line 13
    .line 14
    const/4 v3, -0x1

    .line 15
    invoke-virtual {v1, v0, v3}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    iput v0, p0, Lq/y;->k:I

    .line 20
    .line 21
    if-eq v0, v3, :cond_0

    .line 22
    .line 23
    iget v0, p0, Lq/y;->j:I

    .line 24
    .line 25
    and-int/2addr v0, v2

    .line 26
    iput v0, p0, Lq/y;->j:I

    .line 27
    .line 28
    :cond_0
    const/16 v0, 0xa

    .line 29
    .line 30
    invoke-virtual {v1, v0}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 31
    .line 32
    .line 33
    move-result v4

    .line 34
    const/16 v5, 0xc

    .line 35
    .line 36
    const/4 v6, 0x0

    .line 37
    const/4 v7, 0x1

    .line 38
    if-nez v4, :cond_5

    .line 39
    .line 40
    invoke-virtual {v1, v5}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 41
    .line 42
    .line 43
    move-result v4

    .line 44
    if-eqz v4, :cond_1

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_1
    invoke-virtual {v1, v7}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    if-eqz p1, :cond_e

    .line 52
    .line 53
    iput-boolean v6, p0, Lq/y;->m:Z

    .line 54
    .line 55
    invoke-virtual {v1, v7, v7}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 56
    .line 57
    .line 58
    move-result p1

    .line 59
    if-eq p1, v7, :cond_4

    .line 60
    .line 61
    if-eq p1, v2, :cond_3

    .line 62
    .line 63
    const/4 p2, 0x3

    .line 64
    if-eq p1, p2, :cond_2

    .line 65
    .line 66
    goto/16 :goto_4

    .line 67
    .line 68
    :cond_2
    sget-object p1, Landroid/graphics/Typeface;->MONOSPACE:Landroid/graphics/Typeface;

    .line 69
    .line 70
    iput-object p1, p0, Lq/y;->l:Landroid/graphics/Typeface;

    .line 71
    .line 72
    return-void

    .line 73
    :cond_3
    sget-object p1, Landroid/graphics/Typeface;->SERIF:Landroid/graphics/Typeface;

    .line 74
    .line 75
    iput-object p1, p0, Lq/y;->l:Landroid/graphics/Typeface;

    .line 76
    .line 77
    return-void

    .line 78
    :cond_4
    sget-object p1, Landroid/graphics/Typeface;->SANS_SERIF:Landroid/graphics/Typeface;

    .line 79
    .line 80
    iput-object p1, p0, Lq/y;->l:Landroid/graphics/Typeface;

    .line 81
    .line 82
    return-void

    .line 83
    :cond_5
    :goto_0
    const/4 v4, 0x0

    .line 84
    iput-object v4, p0, Lq/y;->l:Landroid/graphics/Typeface;

    .line 85
    .line 86
    invoke-virtual {v1, v5}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 87
    .line 88
    .line 89
    move-result v4

    .line 90
    if-eqz v4, :cond_6

    .line 91
    .line 92
    move v0, v5

    .line 93
    :cond_6
    iget v4, p0, Lq/y;->k:I

    .line 94
    .line 95
    iget v5, p0, Lq/y;->j:I

    .line 96
    .line 97
    invoke-virtual {p1}, Landroid/content/Context;->isRestricted()Z

    .line 98
    .line 99
    .line 100
    move-result p1

    .line 101
    if-nez p1, :cond_b

    .line 102
    .line 103
    new-instance p1, Ljava/lang/ref/WeakReference;

    .line 104
    .line 105
    iget-object v8, p0, Lq/y;->a:Landroid/widget/TextView;

    .line 106
    .line 107
    invoke-direct {p1, v8}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 108
    .line 109
    .line 110
    new-instance v8, Lq/y$a;

    .line 111
    .line 112
    invoke-direct {v8, p0, v4, v5, p1}, Lq/y$a;-><init>(Lq/y;IILjava/lang/ref/WeakReference;)V

    .line 113
    .line 114
    .line 115
    :try_start_0
    iget p1, p0, Lq/y;->j:I

    .line 116
    .line 117
    invoke-virtual {p2, v0, p1, v8}, Lq/X;->d(IILq/y$a;)Landroid/graphics/Typeface;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    if-eqz p1, :cond_9

    .line 122
    .line 123
    iget p2, p0, Lq/y;->k:I

    .line 124
    .line 125
    if-eq p2, v3, :cond_8

    .line 126
    .line 127
    invoke-static {p1, v6}, Landroid/graphics/Typeface;->create(Landroid/graphics/Typeface;I)Landroid/graphics/Typeface;

    .line 128
    .line 129
    .line 130
    move-result-object p1

    .line 131
    iget p2, p0, Lq/y;->k:I

    .line 132
    .line 133
    iget v4, p0, Lq/y;->j:I

    .line 134
    .line 135
    and-int/2addr v4, v2

    .line 136
    if-eqz v4, :cond_7

    .line 137
    .line 138
    move v4, v7

    .line 139
    goto :goto_1

    .line 140
    :cond_7
    move v4, v6

    .line 141
    :goto_1
    invoke-static {p1, p2, v4}, Lq/y$d;->a(Landroid/graphics/Typeface;IZ)Landroid/graphics/Typeface;

    .line 142
    .line 143
    .line 144
    move-result-object p1

    .line 145
    iput-object p1, p0, Lq/y;->l:Landroid/graphics/Typeface;

    .line 146
    .line 147
    goto :goto_2

    .line 148
    :cond_8
    iput-object p1, p0, Lq/y;->l:Landroid/graphics/Typeface;

    .line 149
    .line 150
    :cond_9
    :goto_2
    iget-object p1, p0, Lq/y;->l:Landroid/graphics/Typeface;

    .line 151
    .line 152
    if-nez p1, :cond_a

    .line 153
    .line 154
    move p1, v7

    .line 155
    goto :goto_3

    .line 156
    :cond_a
    move p1, v6

    .line 157
    :goto_3
    iput-boolean p1, p0, Lq/y;->m:Z
    :try_end_0
    .catch Ljava/lang/UnsupportedOperationException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 158
    .line 159
    :catch_0
    :cond_b
    iget-object p1, p0, Lq/y;->l:Landroid/graphics/Typeface;

    .line 160
    .line 161
    if-nez p1, :cond_e

    .line 162
    .line 163
    invoke-virtual {v1, v0}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object p1

    .line 167
    if-eqz p1, :cond_e

    .line 168
    .line 169
    iget p2, p0, Lq/y;->k:I

    .line 170
    .line 171
    if-eq p2, v3, :cond_d

    .line 172
    .line 173
    invoke-static {p1, v6}, Landroid/graphics/Typeface;->create(Ljava/lang/String;I)Landroid/graphics/Typeface;

    .line 174
    .line 175
    .line 176
    move-result-object p1

    .line 177
    iget p2, p0, Lq/y;->k:I

    .line 178
    .line 179
    iget v0, p0, Lq/y;->j:I

    .line 180
    .line 181
    and-int/2addr v0, v2

    .line 182
    if-eqz v0, :cond_c

    .line 183
    .line 184
    move v6, v7

    .line 185
    :cond_c
    invoke-static {p1, p2, v6}, Lq/y$d;->a(Landroid/graphics/Typeface;IZ)Landroid/graphics/Typeface;

    .line 186
    .line 187
    .line 188
    move-result-object p1

    .line 189
    iput-object p1, p0, Lq/y;->l:Landroid/graphics/Typeface;

    .line 190
    .line 191
    goto :goto_4

    .line 192
    :cond_d
    iget p2, p0, Lq/y;->j:I

    .line 193
    .line 194
    invoke-static {p1, p2}, Landroid/graphics/Typeface;->create(Ljava/lang/String;I)Landroid/graphics/Typeface;

    .line 195
    .line 196
    .line 197
    move-result-object p1

    .line 198
    iput-object p1, p0, Lq/y;->l:Landroid/graphics/Typeface;

    .line 199
    .line 200
    :cond_e
    :goto_4
    return-void
.end method
