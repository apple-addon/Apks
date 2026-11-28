.class public final Landroidx/constraintlayout/widget/ConstraintLayout$c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ld2/b$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/constraintlayout/widget/ConstraintLayout;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "c"
.end annotation


# instance fields
.field public final a:Landroidx/constraintlayout/widget/ConstraintLayout;

.field public b:I

.field public c:I

.field public d:I

.field public e:I

.field public f:I

.field public g:I

.field public final synthetic h:Landroidx/constraintlayout/widget/ConstraintLayout;


# direct methods
.method public constructor <init>(Landroidx/constraintlayout/widget/ConstraintLayout;Landroidx/constraintlayout/widget/ConstraintLayout;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/constraintlayout/widget/ConstraintLayout$c;->h:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 5
    .line 6
    iput-object p2, p0, Landroidx/constraintlayout/widget/ConstraintLayout$c;->a:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 7
    .line 8
    return-void
.end method

.method public static c(III)Z
    .locals 2

    .line 1
    if-ne p0, p1, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    invoke-static {p0}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    invoke-static {p0}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 9
    .line 10
    .line 11
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    const/high16 v1, 0x40000000    # 2.0f

    .line 20
    .line 21
    if-ne p0, v1, :cond_2

    .line 22
    .line 23
    const/high16 p0, -0x80000000

    .line 24
    .line 25
    if-eq v0, p0, :cond_1

    .line 26
    .line 27
    if-nez v0, :cond_2

    .line 28
    .line 29
    :cond_1
    if-ne p2, p1, :cond_2

    .line 30
    .line 31
    :goto_0
    const/4 p0, 0x1

    .line 32
    return p0

    .line 33
    :cond_2
    const/4 p0, 0x0

    .line 34
    return p0
.end method


# virtual methods
.method public final a()V
    .locals 9

    .line 1
    iget-object p0, p0, Landroidx/constraintlayout/widget/ConstraintLayout$c;->a:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    move v2, v1

    .line 9
    :goto_0
    if-ge v2, v0, :cond_4

    .line 10
    .line 11
    invoke-virtual {p0, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    instance-of v4, v3, Landroidx/constraintlayout/widget/e;

    .line 16
    .line 17
    if-eqz v4, :cond_3

    .line 18
    .line 19
    check-cast v3, Landroidx/constraintlayout/widget/e;

    .line 20
    .line 21
    iget-object v4, v3, Landroidx/constraintlayout/widget/e;->b:Landroid/view/View;

    .line 22
    .line 23
    if-nez v4, :cond_0

    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_0
    invoke-virtual {v3}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    check-cast v4, Landroidx/constraintlayout/widget/ConstraintLayout$b;

    .line 31
    .line 32
    iget-object v3, v3, Landroidx/constraintlayout/widget/e;->b:Landroid/view/View;

    .line 33
    .line 34
    invoke-virtual {v3}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    check-cast v3, Landroidx/constraintlayout/widget/ConstraintLayout$b;

    .line 39
    .line 40
    iget-object v5, v3, Landroidx/constraintlayout/widget/ConstraintLayout$b;->q0:Lc2/e;

    .line 41
    .line 42
    iput v1, v5, Lc2/e;->j0:I

    .line 43
    .line 44
    iget-object v6, v4, Landroidx/constraintlayout/widget/ConstraintLayout$b;->q0:Lc2/e;

    .line 45
    .line 46
    iget-object v7, v6, Lc2/e;->V:[Lc2/e$b;

    .line 47
    .line 48
    aget-object v7, v7, v1

    .line 49
    .line 50
    sget-object v8, Lc2/e$b;->FIXED:Lc2/e$b;

    .line 51
    .line 52
    if-eq v7, v8, :cond_1

    .line 53
    .line 54
    invoke-virtual {v5}, Lc2/e;->v()I

    .line 55
    .line 56
    .line 57
    move-result v5

    .line 58
    invoke-virtual {v6, v5}, Lc2/e;->W(I)V

    .line 59
    .line 60
    .line 61
    :cond_1
    iget-object v4, v4, Landroidx/constraintlayout/widget/ConstraintLayout$b;->q0:Lc2/e;

    .line 62
    .line 63
    iget-object v5, v4, Lc2/e;->V:[Lc2/e$b;

    .line 64
    .line 65
    const/4 v6, 0x1

    .line 66
    aget-object v5, v5, v6

    .line 67
    .line 68
    if-eq v5, v8, :cond_2

    .line 69
    .line 70
    iget-object v5, v3, Landroidx/constraintlayout/widget/ConstraintLayout$b;->q0:Lc2/e;

    .line 71
    .line 72
    invoke-virtual {v5}, Lc2/e;->p()I

    .line 73
    .line 74
    .line 75
    move-result v5

    .line 76
    invoke-virtual {v4, v5}, Lc2/e;->R(I)V

    .line 77
    .line 78
    .line 79
    :cond_2
    iget-object v3, v3, Landroidx/constraintlayout/widget/ConstraintLayout$b;->q0:Lc2/e;

    .line 80
    .line 81
    const/16 v4, 0x8

    .line 82
    .line 83
    iput v4, v3, Lc2/e;->j0:I

    .line 84
    .line 85
    :cond_3
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 86
    .line 87
    goto :goto_0

    .line 88
    :cond_4
    iget-object v0, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->b:Ljava/util/ArrayList;

    .line 89
    .line 90
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 91
    .line 92
    .line 93
    move-result v0

    .line 94
    if-lez v0, :cond_5

    .line 95
    .line 96
    :goto_2
    if-ge v1, v0, :cond_5

    .line 97
    .line 98
    iget-object v2, p0, Landroidx/constraintlayout/widget/ConstraintLayout;->b:Ljava/util/ArrayList;

    .line 99
    .line 100
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v2

    .line 104
    check-cast v2, Landroidx/constraintlayout/widget/b;

    .line 105
    .line 106
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 107
    .line 108
    .line 109
    add-int/lit8 v1, v1, 0x1

    .line 110
    .line 111
    goto :goto_2

    .line 112
    :cond_5
    return-void
.end method

.method public final b(Lc2/e;Ld2/b$a;)V
    .locals 16
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "WrongCall"
        }
    .end annotation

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
    if-nez v1, :cond_0

    .line 8
    .line 9
    goto/16 :goto_11

    .line 10
    .line 11
    :cond_0
    iget v3, v1, Lc2/e;->j0:I

    .line 12
    .line 13
    const/16 v4, 0x8

    .line 14
    .line 15
    const/4 v5, 0x0

    .line 16
    if-ne v3, v4, :cond_1

    .line 17
    .line 18
    iget-boolean v3, v1, Lc2/e;->G:Z

    .line 19
    .line 20
    if-nez v3, :cond_1

    .line 21
    .line 22
    iput v5, v2, Ld2/b$a;->e:I

    .line 23
    .line 24
    iput v5, v2, Ld2/b$a;->f:I

    .line 25
    .line 26
    iput v5, v2, Ld2/b$a;->g:I

    .line 27
    .line 28
    return-void

    .line 29
    :cond_1
    iget-object v3, v1, Lc2/e;->W:Lc2/e;

    .line 30
    .line 31
    if-nez v3, :cond_2

    .line 32
    .line 33
    goto/16 :goto_11

    .line 34
    .line 35
    :cond_2
    iget-object v3, v2, Ld2/b$a;->a:Lc2/e$b;

    .line 36
    .line 37
    iget-object v4, v2, Ld2/b$a;->b:Lc2/e$b;

    .line 38
    .line 39
    iget v6, v2, Ld2/b$a;->c:I

    .line 40
    .line 41
    iget v7, v2, Ld2/b$a;->d:I

    .line 42
    .line 43
    iget v8, v0, Landroidx/constraintlayout/widget/ConstraintLayout$c;->b:I

    .line 44
    .line 45
    iget v9, v0, Landroidx/constraintlayout/widget/ConstraintLayout$c;->c:I

    .line 46
    .line 47
    add-int/2addr v8, v9

    .line 48
    iget v9, v0, Landroidx/constraintlayout/widget/ConstraintLayout$c;->d:I

    .line 49
    .line 50
    iget-object v10, v1, Lc2/e;->i0:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast v10, Landroid/view/View;

    .line 53
    .line 54
    sget-object v11, Landroidx/constraintlayout/widget/ConstraintLayout$a;->a:[I

    .line 55
    .line 56
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 57
    .line 58
    .line 59
    move-result v12

    .line 60
    aget v12, v11, v12

    .line 61
    .line 62
    iget-object v13, v1, Lc2/e;->M:Lc2/d;

    .line 63
    .line 64
    iget-object v14, v1, Lc2/e;->K:Lc2/d;

    .line 65
    .line 66
    const/4 v15, 0x2

    .line 67
    const/4 v5, 0x1

    .line 68
    if-eq v12, v5, :cond_d

    .line 69
    .line 70
    if-eq v12, v15, :cond_c

    .line 71
    .line 72
    const/4 v6, 0x3

    .line 73
    if-eq v12, v6, :cond_9

    .line 74
    .line 75
    const/4 v6, 0x4

    .line 76
    if-eq v12, v6, :cond_3

    .line 77
    .line 78
    const/4 v6, 0x0

    .line 79
    goto/16 :goto_4

    .line 80
    .line 81
    :cond_3
    iget v6, v0, Landroidx/constraintlayout/widget/ConstraintLayout$c;->f:I

    .line 82
    .line 83
    const/4 v12, -0x2

    .line 84
    invoke-static {v6, v9, v12}, Landroid/view/ViewGroup;->getChildMeasureSpec(III)I

    .line 85
    .line 86
    .line 87
    move-result v6

    .line 88
    iget v9, v1, Lc2/e;->s:I

    .line 89
    .line 90
    if-ne v9, v5, :cond_4

    .line 91
    .line 92
    move v9, v5

    .line 93
    goto :goto_0

    .line 94
    :cond_4
    const/4 v9, 0x0

    .line 95
    :goto_0
    iget v12, v2, Ld2/b$a;->j:I

    .line 96
    .line 97
    if-eq v12, v5, :cond_5

    .line 98
    .line 99
    if-ne v12, v15, :cond_e

    .line 100
    .line 101
    :cond_5
    invoke-virtual {v10}, Landroid/view/View;->getMeasuredHeight()I

    .line 102
    .line 103
    .line 104
    move-result v12

    .line 105
    invoke-virtual {v1}, Lc2/e;->p()I

    .line 106
    .line 107
    .line 108
    move-result v5

    .line 109
    if-ne v12, v5, :cond_6

    .line 110
    .line 111
    const/4 v5, 0x1

    .line 112
    goto :goto_1

    .line 113
    :cond_6
    const/4 v5, 0x0

    .line 114
    :goto_1
    iget v12, v2, Ld2/b$a;->j:I

    .line 115
    .line 116
    if-eq v12, v15, :cond_8

    .line 117
    .line 118
    if-eqz v9, :cond_8

    .line 119
    .line 120
    if-eqz v9, :cond_7

    .line 121
    .line 122
    if-nez v5, :cond_8

    .line 123
    .line 124
    :cond_7
    instance-of v5, v10, Landroidx/constraintlayout/widget/e;

    .line 125
    .line 126
    if-nez v5, :cond_8

    .line 127
    .line 128
    invoke-virtual {v1}, Lc2/e;->F()Z

    .line 129
    .line 130
    .line 131
    move-result v5

    .line 132
    if-eqz v5, :cond_e

    .line 133
    .line 134
    :cond_8
    invoke-virtual {v1}, Lc2/e;->v()I

    .line 135
    .line 136
    .line 137
    move-result v5

    .line 138
    const/high16 v6, 0x40000000    # 2.0f

    .line 139
    .line 140
    invoke-static {v5, v6}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 141
    .line 142
    .line 143
    move-result v5

    .line 144
    :goto_2
    move v6, v5

    .line 145
    goto :goto_4

    .line 146
    :cond_9
    iget v5, v0, Landroidx/constraintlayout/widget/ConstraintLayout$c;->f:I

    .line 147
    .line 148
    if-eqz v14, :cond_a

    .line 149
    .line 150
    iget v6, v14, Lc2/d;->g:I

    .line 151
    .line 152
    goto :goto_3

    .line 153
    :cond_a
    const/4 v6, 0x0

    .line 154
    :goto_3
    if-eqz v13, :cond_b

    .line 155
    .line 156
    iget v12, v13, Lc2/d;->g:I

    .line 157
    .line 158
    add-int/2addr v6, v12

    .line 159
    :cond_b
    add-int/2addr v9, v6

    .line 160
    const/4 v6, -0x1

    .line 161
    invoke-static {v5, v9, v6}, Landroid/view/ViewGroup;->getChildMeasureSpec(III)I

    .line 162
    .line 163
    .line 164
    move-result v5

    .line 165
    goto :goto_2

    .line 166
    :cond_c
    iget v5, v0, Landroidx/constraintlayout/widget/ConstraintLayout$c;->f:I

    .line 167
    .line 168
    const/4 v12, -0x2

    .line 169
    invoke-static {v5, v9, v12}, Landroid/view/ViewGroup;->getChildMeasureSpec(III)I

    .line 170
    .line 171
    .line 172
    move-result v5

    .line 173
    goto :goto_2

    .line 174
    :cond_d
    const/high16 v5, 0x40000000    # 2.0f

    .line 175
    .line 176
    invoke-static {v6, v5}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 177
    .line 178
    .line 179
    move-result v6

    .line 180
    :cond_e
    :goto_4
    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    .line 181
    .line 182
    .line 183
    move-result v5

    .line 184
    aget v5, v11, v5

    .line 185
    .line 186
    const/4 v9, 0x1

    .line 187
    if-eq v5, v9, :cond_19

    .line 188
    .line 189
    if-eq v5, v15, :cond_18

    .line 190
    .line 191
    const/4 v7, 0x3

    .line 192
    if-eq v5, v7, :cond_15

    .line 193
    .line 194
    const/4 v7, 0x4

    .line 195
    if-eq v5, v7, :cond_f

    .line 196
    .line 197
    const/4 v5, 0x0

    .line 198
    goto/16 :goto_8

    .line 199
    .line 200
    :cond_f
    iget v5, v0, Landroidx/constraintlayout/widget/ConstraintLayout$c;->g:I

    .line 201
    .line 202
    const/4 v12, -0x2

    .line 203
    invoke-static {v5, v8, v12}, Landroid/view/ViewGroup;->getChildMeasureSpec(III)I

    .line 204
    .line 205
    .line 206
    move-result v5

    .line 207
    iget v7, v1, Lc2/e;->t:I

    .line 208
    .line 209
    if-ne v7, v9, :cond_10

    .line 210
    .line 211
    move v7, v9

    .line 212
    goto :goto_5

    .line 213
    :cond_10
    const/4 v7, 0x0

    .line 214
    :goto_5
    iget v8, v2, Ld2/b$a;->j:I

    .line 215
    .line 216
    if-eq v8, v9, :cond_11

    .line 217
    .line 218
    if-ne v8, v15, :cond_1a

    .line 219
    .line 220
    :cond_11
    invoke-virtual {v10}, Landroid/view/View;->getMeasuredWidth()I

    .line 221
    .line 222
    .line 223
    move-result v8

    .line 224
    invoke-virtual {v1}, Lc2/e;->v()I

    .line 225
    .line 226
    .line 227
    move-result v9

    .line 228
    if-ne v8, v9, :cond_12

    .line 229
    .line 230
    const/4 v8, 0x1

    .line 231
    goto :goto_6

    .line 232
    :cond_12
    const/4 v8, 0x0

    .line 233
    :goto_6
    iget v9, v2, Ld2/b$a;->j:I

    .line 234
    .line 235
    if-eq v9, v15, :cond_14

    .line 236
    .line 237
    if-eqz v7, :cond_14

    .line 238
    .line 239
    if-eqz v7, :cond_13

    .line 240
    .line 241
    if-nez v8, :cond_14

    .line 242
    .line 243
    :cond_13
    instance-of v7, v10, Landroidx/constraintlayout/widget/e;

    .line 244
    .line 245
    if-nez v7, :cond_14

    .line 246
    .line 247
    invoke-virtual {v1}, Lc2/e;->G()Z

    .line 248
    .line 249
    .line 250
    move-result v7

    .line 251
    if-eqz v7, :cond_1a

    .line 252
    .line 253
    :cond_14
    invoke-virtual {v1}, Lc2/e;->p()I

    .line 254
    .line 255
    .line 256
    move-result v5

    .line 257
    const/high16 v7, 0x40000000    # 2.0f

    .line 258
    .line 259
    invoke-static {v5, v7}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 260
    .line 261
    .line 262
    move-result v5

    .line 263
    goto :goto_8

    .line 264
    :cond_15
    iget v5, v0, Landroidx/constraintlayout/widget/ConstraintLayout$c;->g:I

    .line 265
    .line 266
    if-eqz v14, :cond_16

    .line 267
    .line 268
    iget-object v7, v1, Lc2/e;->L:Lc2/d;

    .line 269
    .line 270
    iget v7, v7, Lc2/d;->g:I

    .line 271
    .line 272
    goto :goto_7

    .line 273
    :cond_16
    const/4 v7, 0x0

    .line 274
    :goto_7
    if-eqz v13, :cond_17

    .line 275
    .line 276
    iget-object v9, v1, Lc2/e;->N:Lc2/d;

    .line 277
    .line 278
    iget v9, v9, Lc2/d;->g:I

    .line 279
    .line 280
    add-int/2addr v7, v9

    .line 281
    :cond_17
    add-int/2addr v8, v7

    .line 282
    const/4 v7, -0x1

    .line 283
    invoke-static {v5, v8, v7}, Landroid/view/ViewGroup;->getChildMeasureSpec(III)I

    .line 284
    .line 285
    .line 286
    move-result v5

    .line 287
    goto :goto_8

    .line 288
    :cond_18
    iget v5, v0, Landroidx/constraintlayout/widget/ConstraintLayout$c;->g:I

    .line 289
    .line 290
    const/4 v12, -0x2

    .line 291
    invoke-static {v5, v8, v12}, Landroid/view/ViewGroup;->getChildMeasureSpec(III)I

    .line 292
    .line 293
    .line 294
    move-result v5

    .line 295
    goto :goto_8

    .line 296
    :cond_19
    const/high16 v5, 0x40000000    # 2.0f

    .line 297
    .line 298
    invoke-static {v7, v5}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 299
    .line 300
    .line 301
    move-result v7

    .line 302
    move v5, v7

    .line 303
    :cond_1a
    :goto_8
    iget-object v7, v1, Lc2/e;->W:Lc2/e;

    .line 304
    .line 305
    check-cast v7, Lc2/f;

    .line 306
    .line 307
    iget-object v0, v0, Landroidx/constraintlayout/widget/ConstraintLayout$c;->h:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 308
    .line 309
    if-eqz v7, :cond_1b

    .line 310
    .line 311
    iget v8, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->j:I

    .line 312
    .line 313
    const/16 v9, 0x100

    .line 314
    .line 315
    invoke-static {v8, v9}, Lc2/k;->b(II)Z

    .line 316
    .line 317
    .line 318
    move-result v8

    .line 319
    if-eqz v8, :cond_1b

    .line 320
    .line 321
    invoke-virtual {v10}, Landroid/view/View;->getMeasuredWidth()I

    .line 322
    .line 323
    .line 324
    move-result v8

    .line 325
    invoke-virtual {v1}, Lc2/e;->v()I

    .line 326
    .line 327
    .line 328
    move-result v9

    .line 329
    if-ne v8, v9, :cond_1b

    .line 330
    .line 331
    invoke-virtual {v10}, Landroid/view/View;->getMeasuredWidth()I

    .line 332
    .line 333
    .line 334
    move-result v8

    .line 335
    invoke-virtual {v7}, Lc2/e;->v()I

    .line 336
    .line 337
    .line 338
    move-result v9

    .line 339
    if-ge v8, v9, :cond_1b

    .line 340
    .line 341
    invoke-virtual {v10}, Landroid/view/View;->getMeasuredHeight()I

    .line 342
    .line 343
    .line 344
    move-result v8

    .line 345
    invoke-virtual {v1}, Lc2/e;->p()I

    .line 346
    .line 347
    .line 348
    move-result v9

    .line 349
    if-ne v8, v9, :cond_1b

    .line 350
    .line 351
    invoke-virtual {v10}, Landroid/view/View;->getMeasuredHeight()I

    .line 352
    .line 353
    .line 354
    move-result v8

    .line 355
    invoke-virtual {v7}, Lc2/e;->p()I

    .line 356
    .line 357
    .line 358
    move-result v7

    .line 359
    if-ge v8, v7, :cond_1b

    .line 360
    .line 361
    invoke-virtual {v10}, Landroid/view/View;->getBaseline()I

    .line 362
    .line 363
    .line 364
    move-result v7

    .line 365
    iget v8, v1, Lc2/e;->d0:I

    .line 366
    .line 367
    if-ne v7, v8, :cond_1b

    .line 368
    .line 369
    invoke-virtual {v1}, Lc2/e;->E()Z

    .line 370
    .line 371
    .line 372
    move-result v7

    .line 373
    if-nez v7, :cond_1b

    .line 374
    .line 375
    iget v7, v1, Lc2/e;->I:I

    .line 376
    .line 377
    invoke-virtual {v1}, Lc2/e;->v()I

    .line 378
    .line 379
    .line 380
    move-result v8

    .line 381
    invoke-static {v7, v6, v8}, Landroidx/constraintlayout/widget/ConstraintLayout$c;->c(III)Z

    .line 382
    .line 383
    .line 384
    move-result v7

    .line 385
    if-eqz v7, :cond_1b

    .line 386
    .line 387
    iget v7, v1, Lc2/e;->J:I

    .line 388
    .line 389
    invoke-virtual {v1}, Lc2/e;->p()I

    .line 390
    .line 391
    .line 392
    move-result v8

    .line 393
    invoke-static {v7, v5, v8}, Landroidx/constraintlayout/widget/ConstraintLayout$c;->c(III)Z

    .line 394
    .line 395
    .line 396
    move-result v7

    .line 397
    if-eqz v7, :cond_1b

    .line 398
    .line 399
    invoke-virtual {v1}, Lc2/e;->v()I

    .line 400
    .line 401
    .line 402
    move-result v0

    .line 403
    iput v0, v2, Ld2/b$a;->e:I

    .line 404
    .line 405
    invoke-virtual {v1}, Lc2/e;->p()I

    .line 406
    .line 407
    .line 408
    move-result v0

    .line 409
    iput v0, v2, Ld2/b$a;->f:I

    .line 410
    .line 411
    iget v0, v1, Lc2/e;->d0:I

    .line 412
    .line 413
    iput v0, v2, Ld2/b$a;->g:I

    .line 414
    .line 415
    return-void

    .line 416
    :cond_1b
    sget-object v7, Lc2/e$b;->MATCH_CONSTRAINT:Lc2/e$b;

    .line 417
    .line 418
    if-ne v3, v7, :cond_1c

    .line 419
    .line 420
    const/4 v8, 0x1

    .line 421
    goto :goto_9

    .line 422
    :cond_1c
    const/4 v8, 0x0

    .line 423
    :goto_9
    if-ne v4, v7, :cond_1d

    .line 424
    .line 425
    const/4 v7, 0x1

    .line 426
    goto :goto_a

    .line 427
    :cond_1d
    const/4 v7, 0x0

    .line 428
    :goto_a
    sget-object v9, Lc2/e$b;->MATCH_PARENT:Lc2/e$b;

    .line 429
    .line 430
    if-eq v4, v9, :cond_1f

    .line 431
    .line 432
    sget-object v11, Lc2/e$b;->FIXED:Lc2/e$b;

    .line 433
    .line 434
    if-ne v4, v11, :cond_1e

    .line 435
    .line 436
    goto :goto_b

    .line 437
    :cond_1e
    const/4 v4, 0x0

    .line 438
    goto :goto_c

    .line 439
    :cond_1f
    :goto_b
    const/4 v4, 0x1

    .line 440
    :goto_c
    if-eq v3, v9, :cond_21

    .line 441
    .line 442
    sget-object v9, Lc2/e$b;->FIXED:Lc2/e$b;

    .line 443
    .line 444
    if-ne v3, v9, :cond_20

    .line 445
    .line 446
    goto :goto_d

    .line 447
    :cond_20
    const/4 v9, 0x0

    .line 448
    goto :goto_e

    .line 449
    :cond_21
    :goto_d
    const/4 v9, 0x1

    .line 450
    :goto_e
    const/4 v3, 0x0

    .line 451
    if-eqz v8, :cond_22

    .line 452
    .line 453
    iget v11, v1, Lc2/e;->Z:F

    .line 454
    .line 455
    cmpl-float v11, v11, v3

    .line 456
    .line 457
    if-lez v11, :cond_22

    .line 458
    .line 459
    const/4 v11, 0x1

    .line 460
    goto :goto_f

    .line 461
    :cond_22
    const/4 v11, 0x0

    .line 462
    :goto_f
    if-eqz v7, :cond_23

    .line 463
    .line 464
    iget v12, v1, Lc2/e;->Z:F

    .line 465
    .line 466
    cmpl-float v3, v12, v3

    .line 467
    .line 468
    if-lez v3, :cond_23

    .line 469
    .line 470
    const/4 v3, 0x1

    .line 471
    goto :goto_10

    .line 472
    :cond_23
    const/4 v3, 0x0

    .line 473
    :goto_10
    if-nez v10, :cond_24

    .line 474
    .line 475
    :goto_11
    return-void

    .line 476
    :cond_24
    invoke-virtual {v10}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 477
    .line 478
    .line 479
    move-result-object v12

    .line 480
    check-cast v12, Landroidx/constraintlayout/widget/ConstraintLayout$b;

    .line 481
    .line 482
    iget v13, v2, Ld2/b$a;->j:I

    .line 483
    .line 484
    const/4 v14, 0x1

    .line 485
    if-eq v13, v14, :cond_26

    .line 486
    .line 487
    if-eq v13, v15, :cond_26

    .line 488
    .line 489
    if-eqz v8, :cond_26

    .line 490
    .line 491
    iget v8, v1, Lc2/e;->s:I

    .line 492
    .line 493
    if-nez v8, :cond_26

    .line 494
    .line 495
    if-eqz v7, :cond_26

    .line 496
    .line 497
    iget v7, v1, Lc2/e;->t:I

    .line 498
    .line 499
    if-eqz v7, :cond_25

    .line 500
    .line 501
    goto :goto_12

    .line 502
    :cond_25
    const/4 v6, -0x1

    .line 503
    const/4 v7, 0x0

    .line 504
    const/4 v13, 0x0

    .line 505
    const/4 v14, 0x0

    .line 506
    const/4 v15, 0x0

    .line 507
    goto/16 :goto_1a

    .line 508
    .line 509
    :cond_26
    :goto_12
    instance-of v7, v10, Lg2/g;

    .line 510
    .line 511
    if-eqz v7, :cond_27

    .line 512
    .line 513
    instance-of v7, v1, Lc2/m;

    .line 514
    .line 515
    if-eqz v7, :cond_27

    .line 516
    .line 517
    move-object v7, v1

    .line 518
    check-cast v7, Lc2/m;

    .line 519
    .line 520
    move-object v8, v10

    .line 521
    check-cast v8, Lg2/g;

    .line 522
    .line 523
    invoke-virtual {v8, v7, v6, v5}, Lg2/g;->l(Lc2/m;II)V

    .line 524
    .line 525
    .line 526
    goto :goto_13

    .line 527
    :cond_27
    invoke-virtual {v10, v6, v5}, Landroid/view/View;->measure(II)V

    .line 528
    .line 529
    .line 530
    :goto_13
    iput v6, v1, Lc2/e;->I:I

    .line 531
    .line 532
    iput v5, v1, Lc2/e;->J:I

    .line 533
    .line 534
    const/4 v7, 0x0

    .line 535
    iput-boolean v7, v1, Lc2/e;->g:Z

    .line 536
    .line 537
    invoke-virtual {v10}, Landroid/view/View;->getMeasuredWidth()I

    .line 538
    .line 539
    .line 540
    move-result v7

    .line 541
    invoke-virtual {v10}, Landroid/view/View;->getMeasuredHeight()I

    .line 542
    .line 543
    .line 544
    move-result v8

    .line 545
    invoke-virtual {v10}, Landroid/view/View;->getBaseline()I

    .line 546
    .line 547
    .line 548
    move-result v13

    .line 549
    iget v14, v1, Lc2/e;->v:I

    .line 550
    .line 551
    if-lez v14, :cond_28

    .line 552
    .line 553
    invoke-static {v14, v7}, Ljava/lang/Math;->max(II)I

    .line 554
    .line 555
    .line 556
    move-result v14

    .line 557
    goto :goto_14

    .line 558
    :cond_28
    move v14, v7

    .line 559
    :goto_14
    iget v15, v1, Lc2/e;->w:I

    .line 560
    .line 561
    if-lez v15, :cond_29

    .line 562
    .line 563
    invoke-static {v15, v14}, Ljava/lang/Math;->min(II)I

    .line 564
    .line 565
    .line 566
    move-result v14

    .line 567
    :cond_29
    iget v15, v1, Lc2/e;->y:I

    .line 568
    .line 569
    if-lez v15, :cond_2a

    .line 570
    .line 571
    invoke-static {v15, v8}, Ljava/lang/Math;->max(II)I

    .line 572
    .line 573
    .line 574
    move-result v15

    .line 575
    :goto_15
    move/from16 p0, v3

    .line 576
    .line 577
    goto :goto_16

    .line 578
    :cond_2a
    move v15, v8

    .line 579
    goto :goto_15

    .line 580
    :goto_16
    iget v3, v1, Lc2/e;->z:I

    .line 581
    .line 582
    if-lez v3, :cond_2b

    .line 583
    .line 584
    invoke-static {v3, v15}, Ljava/lang/Math;->min(II)I

    .line 585
    .line 586
    .line 587
    move-result v15

    .line 588
    :cond_2b
    iget v0, v0, Landroidx/constraintlayout/widget/ConstraintLayout;->j:I

    .line 589
    .line 590
    const/4 v3, 0x1

    .line 591
    invoke-static {v0, v3}, Lc2/k;->b(II)Z

    .line 592
    .line 593
    .line 594
    move-result v0

    .line 595
    if-nez v0, :cond_2d

    .line 596
    .line 597
    const/high16 v0, 0x3f000000    # 0.5f

    .line 598
    .line 599
    if-eqz v11, :cond_2c

    .line 600
    .line 601
    if-eqz v4, :cond_2c

    .line 602
    .line 603
    iget v3, v1, Lc2/e;->Z:F

    .line 604
    .line 605
    int-to-float v4, v15

    .line 606
    mul-float/2addr v4, v3

    .line 607
    add-float/2addr v4, v0

    .line 608
    float-to-int v0, v4

    .line 609
    move v14, v0

    .line 610
    goto :goto_17

    .line 611
    :cond_2c
    if-eqz p0, :cond_2d

    .line 612
    .line 613
    if-eqz v9, :cond_2d

    .line 614
    .line 615
    iget v3, v1, Lc2/e;->Z:F

    .line 616
    .line 617
    int-to-float v4, v14

    .line 618
    div-float/2addr v4, v3

    .line 619
    add-float/2addr v4, v0

    .line 620
    float-to-int v0, v4

    .line 621
    move v15, v0

    .line 622
    :cond_2d
    :goto_17
    if-ne v7, v14, :cond_2f

    .line 623
    .line 624
    if-eq v8, v15, :cond_2e

    .line 625
    .line 626
    goto :goto_18

    .line 627
    :cond_2e
    const/4 v6, -0x1

    .line 628
    const/4 v7, 0x0

    .line 629
    goto :goto_1a

    .line 630
    :cond_2f
    :goto_18
    if-eq v7, v14, :cond_30

    .line 631
    .line 632
    const/high16 v7, 0x40000000    # 2.0f

    .line 633
    .line 634
    invoke-static {v14, v7}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 635
    .line 636
    .line 637
    move-result v6

    .line 638
    goto :goto_19

    .line 639
    :cond_30
    const/high16 v7, 0x40000000    # 2.0f

    .line 640
    .line 641
    :goto_19
    if-eq v8, v15, :cond_31

    .line 642
    .line 643
    invoke-static {v15, v7}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 644
    .line 645
    .line 646
    move-result v5

    .line 647
    :cond_31
    invoke-virtual {v10, v6, v5}, Landroid/view/View;->measure(II)V

    .line 648
    .line 649
    .line 650
    iput v6, v1, Lc2/e;->I:I

    .line 651
    .line 652
    iput v5, v1, Lc2/e;->J:I

    .line 653
    .line 654
    const/4 v7, 0x0

    .line 655
    iput-boolean v7, v1, Lc2/e;->g:Z

    .line 656
    .line 657
    invoke-virtual {v10}, Landroid/view/View;->getMeasuredWidth()I

    .line 658
    .line 659
    .line 660
    move-result v0

    .line 661
    invoke-virtual {v10}, Landroid/view/View;->getMeasuredHeight()I

    .line 662
    .line 663
    .line 664
    move-result v3

    .line 665
    invoke-virtual {v10}, Landroid/view/View;->getBaseline()I

    .line 666
    .line 667
    .line 668
    move-result v4

    .line 669
    move v14, v0

    .line 670
    move v15, v3

    .line 671
    move v13, v4

    .line 672
    const/4 v6, -0x1

    .line 673
    :goto_1a
    if-eq v13, v6, :cond_32

    .line 674
    .line 675
    const/4 v9, 0x1

    .line 676
    goto :goto_1b

    .line 677
    :cond_32
    move v9, v7

    .line 678
    :goto_1b
    iget v0, v2, Ld2/b$a;->c:I

    .line 679
    .line 680
    if-ne v14, v0, :cond_34

    .line 681
    .line 682
    iget v0, v2, Ld2/b$a;->d:I

    .line 683
    .line 684
    if-eq v15, v0, :cond_33

    .line 685
    .line 686
    goto :goto_1c

    .line 687
    :cond_33
    move v5, v7

    .line 688
    goto :goto_1d

    .line 689
    :cond_34
    :goto_1c
    const/4 v5, 0x1

    .line 690
    :goto_1d
    iput-boolean v5, v2, Ld2/b$a;->i:Z

    .line 691
    .line 692
    iget-boolean v0, v12, Landroidx/constraintlayout/widget/ConstraintLayout$b;->c0:Z

    .line 693
    .line 694
    if-eqz v0, :cond_35

    .line 695
    .line 696
    const/4 v9, 0x1

    .line 697
    :cond_35
    if-eqz v9, :cond_36

    .line 698
    .line 699
    const/4 v6, -0x1

    .line 700
    if-eq v13, v6, :cond_36

    .line 701
    .line 702
    iget v0, v1, Lc2/e;->d0:I

    .line 703
    .line 704
    if-eq v0, v13, :cond_36

    .line 705
    .line 706
    const/4 v3, 0x1

    .line 707
    iput-boolean v3, v2, Ld2/b$a;->i:Z

    .line 708
    .line 709
    :cond_36
    iput v14, v2, Ld2/b$a;->e:I

    .line 710
    .line 711
    iput v15, v2, Ld2/b$a;->f:I

    .line 712
    .line 713
    iput-boolean v9, v2, Ld2/b$a;->h:Z

    .line 714
    .line 715
    iput v13, v2, Ld2/b$a;->g:I

    .line 716
    .line 717
    return-void
.end method
