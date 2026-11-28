.class public Ls9/r;
.super Lr9/b;
.source "SourceFile"


# instance fields
.field public h:[F

.field public i:[F


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lr9/b;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x2

    .line 5
    new-array v1, v0, [F

    .line 6
    .line 7
    iput-object v1, p0, Ls9/r;->h:[F

    .line 8
    .line 9
    new-array v0, v0, [F

    .line 10
    .line 11
    iput-object v0, p0, Ls9/r;->i:[F

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public d(Landroid/graphics/Canvas;Landroid/graphics/Paint;)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    const/4 v1, 0x2

    .line 3
    if-ge v0, v1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Ls9/r;->h:[F

    .line 9
    .line 10
    aget v1, v1, v0

    .line 11
    .line 12
    iget-object v2, p0, Ls9/r;->i:[F

    .line 13
    .line 14
    aget v2, v2, v0

    .line 15
    .line 16
    invoke-virtual {p1, v1, v2}, Landroid/graphics/Canvas;->translate(FF)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, Lr9/b;->k()I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    div-int/lit8 v1, v1, 0xa

    .line 24
    .line 25
    int-to-float v1, v1

    .line 26
    const/4 v2, 0x0

    .line 27
    invoke-virtual {p1, v2, v2, v1, p2}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    .line 31
    .line 32
    .line 33
    add-int/lit8 v0, v0, 0x1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    return-void
.end method

.method public m()Ljava/util/ArrayList;
    .locals 15
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ArrayList<",
            "Landroid/animation/ValueAnimator;",
            ">;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x3

    .line 2
    const/4 v1, 0x4

    .line 3
    const/4 v2, 0x2

    .line 4
    const/4 v3, 0x1

    .line 5
    new-instance v4, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Lr9/b;->k()I

    .line 11
    .line 12
    .line 13
    move-result v5

    .line 14
    div-int/lit8 v5, v5, 0x6

    .line 15
    .line 16
    int-to-float v5, v5

    .line 17
    invoke-virtual {p0}, Lr9/b;->k()I

    .line 18
    .line 19
    .line 20
    move-result v6

    .line 21
    div-int/lit8 v6, v6, 0x6

    .line 22
    .line 23
    int-to-float v6, v6

    .line 24
    const/4 v7, 0x0

    .line 25
    const/4 v8, 0x0

    .line 26
    :goto_0
    if-ge v8, v2, :cond_2

    .line 27
    .line 28
    invoke-virtual {p0}, Lr9/b;->k()I

    .line 29
    .line 30
    .line 31
    move-result v9

    .line 32
    int-to-float v9, v9

    .line 33
    sub-float/2addr v9, v5

    .line 34
    invoke-virtual {p0}, Lr9/b;->k()I

    .line 35
    .line 36
    .line 37
    move-result v10

    .line 38
    div-int/2addr v10, v2

    .line 39
    int-to-float v10, v10

    .line 40
    new-array v11, v1, [F

    .line 41
    .line 42
    aput v5, v11, v7

    .line 43
    .line 44
    aput v9, v11, v3

    .line 45
    .line 46
    aput v10, v11, v2

    .line 47
    .line 48
    aput v5, v11, v0

    .line 49
    .line 50
    invoke-static {v11}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 51
    .line 52
    .line 53
    move-result-object v9

    .line 54
    if-ne v8, v3, :cond_0

    .line 55
    .line 56
    invoke-virtual {p0}, Lr9/b;->k()I

    .line 57
    .line 58
    .line 59
    move-result v9

    .line 60
    int-to-float v9, v9

    .line 61
    sub-float/2addr v9, v5

    .line 62
    invoke-virtual {p0}, Lr9/b;->k()I

    .line 63
    .line 64
    .line 65
    move-result v10

    .line 66
    div-int/2addr v10, v2

    .line 67
    int-to-float v10, v10

    .line 68
    invoke-virtual {p0}, Lr9/b;->k()I

    .line 69
    .line 70
    .line 71
    move-result v11

    .line 72
    int-to-float v11, v11

    .line 73
    sub-float/2addr v11, v5

    .line 74
    new-array v12, v1, [F

    .line 75
    .line 76
    aput v9, v12, v7

    .line 77
    .line 78
    aput v5, v12, v3

    .line 79
    .line 80
    aput v10, v12, v2

    .line 81
    .line 82
    aput v11, v12, v0

    .line 83
    .line 84
    invoke-static {v12}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 85
    .line 86
    .line 87
    move-result-object v9

    .line 88
    :cond_0
    invoke-virtual {p0}, Lr9/b;->j()I

    .line 89
    .line 90
    .line 91
    move-result v10

    .line 92
    div-int/2addr v10, v2

    .line 93
    int-to-float v10, v10

    .line 94
    new-array v11, v1, [F

    .line 95
    .line 96
    aput v6, v11, v7

    .line 97
    .line 98
    aput v6, v11, v3

    .line 99
    .line 100
    aput v10, v11, v2

    .line 101
    .line 102
    aput v6, v11, v0

    .line 103
    .line 104
    invoke-static {v11}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 105
    .line 106
    .line 107
    move-result-object v10

    .line 108
    if-ne v8, v3, :cond_1

    .line 109
    .line 110
    invoke-virtual {p0}, Lr9/b;->j()I

    .line 111
    .line 112
    .line 113
    move-result v10

    .line 114
    int-to-float v10, v10

    .line 115
    sub-float/2addr v10, v6

    .line 116
    invoke-virtual {p0}, Lr9/b;->j()I

    .line 117
    .line 118
    .line 119
    move-result v11

    .line 120
    int-to-float v11, v11

    .line 121
    sub-float/2addr v11, v6

    .line 122
    invoke-virtual {p0}, Lr9/b;->j()I

    .line 123
    .line 124
    .line 125
    move-result v12

    .line 126
    div-int/2addr v12, v2

    .line 127
    int-to-float v12, v12

    .line 128
    invoke-virtual {p0}, Lr9/b;->j()I

    .line 129
    .line 130
    .line 131
    move-result v13

    .line 132
    int-to-float v13, v13

    .line 133
    sub-float/2addr v13, v6

    .line 134
    new-array v14, v1, [F

    .line 135
    .line 136
    aput v10, v14, v7

    .line 137
    .line 138
    aput v11, v14, v3

    .line 139
    .line 140
    aput v12, v14, v2

    .line 141
    .line 142
    aput v13, v14, v0

    .line 143
    .line 144
    invoke-static {v14}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 145
    .line 146
    .line 147
    move-result-object v10

    .line 148
    :cond_1
    const-wide/16 v11, 0x3e8

    .line 149
    .line 150
    invoke-virtual {v9, v11, v12}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 151
    .line 152
    .line 153
    new-instance v13, Landroid/view/animation/LinearInterpolator;

    .line 154
    .line 155
    invoke-direct {v13}, Landroid/view/animation/LinearInterpolator;-><init>()V

    .line 156
    .line 157
    .line 158
    invoke-virtual {v9, v13}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 159
    .line 160
    .line 161
    const/4 v13, -0x1

    .line 162
    invoke-virtual {v9, v13}, Landroid/animation/ValueAnimator;->setRepeatCount(I)V

    .line 163
    .line 164
    .line 165
    new-instance v14, Ls9/r$a;

    .line 166
    .line 167
    invoke-direct {v14, p0, v8}, Ls9/r$a;-><init>(Ls9/r;I)V

    .line 168
    .line 169
    .line 170
    invoke-virtual {p0, v9, v14}, Lr9/b;->a(Landroid/animation/ValueAnimator;Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 171
    .line 172
    .line 173
    invoke-virtual {v10, v11, v12}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 174
    .line 175
    .line 176
    new-instance v11, Landroid/view/animation/LinearInterpolator;

    .line 177
    .line 178
    invoke-direct {v11}, Landroid/view/animation/LinearInterpolator;-><init>()V

    .line 179
    .line 180
    .line 181
    invoke-virtual {v10, v11}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 182
    .line 183
    .line 184
    invoke-virtual {v10, v13}, Landroid/animation/ValueAnimator;->setRepeatCount(I)V

    .line 185
    .line 186
    .line 187
    new-instance v11, Ls9/r$b;

    .line 188
    .line 189
    invoke-direct {v11, p0, v8}, Ls9/r$b;-><init>(Ls9/r;I)V

    .line 190
    .line 191
    .line 192
    invoke-virtual {p0, v10, v11}, Lr9/b;->a(Landroid/animation/ValueAnimator;Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 193
    .line 194
    .line 195
    invoke-virtual {v4, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 196
    .line 197
    .line 198
    invoke-virtual {v4, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 199
    .line 200
    .line 201
    add-int/2addr v8, v3

    .line 202
    goto/16 :goto_0

    .line 203
    .line 204
    :cond_2
    return-object v4
.end method
