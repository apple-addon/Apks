.class public Ls9/q;
.super Ls9/r;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ls9/r;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public m()Ljava/util/ArrayList;
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ArrayList<",
            "Landroid/animation/ValueAnimator;",
            ">;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x4

    .line 4
    const/4 v2, 0x3

    .line 5
    const/4 v3, 0x5

    .line 6
    const/4 v4, 0x2

    .line 7
    const/4 v5, 0x1

    .line 8
    new-instance v6, Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 11
    .line 12
    .line 13
    invoke-virtual/range {p0 .. p0}, Lr9/b;->k()I

    .line 14
    .line 15
    .line 16
    move-result v7

    .line 17
    div-int/lit8 v7, v7, 0x6

    .line 18
    .line 19
    int-to-float v7, v7

    .line 20
    invoke-virtual/range {p0 .. p0}, Lr9/b;->k()I

    .line 21
    .line 22
    .line 23
    move-result v8

    .line 24
    div-int/lit8 v8, v8, 0x6

    .line 25
    .line 26
    int-to-float v8, v8

    .line 27
    const/4 v9, 0x0

    .line 28
    const/4 v10, 0x0

    .line 29
    :goto_0
    if-ge v10, v4, :cond_2

    .line 30
    .line 31
    invoke-virtual/range {p0 .. p0}, Lr9/b;->k()I

    .line 32
    .line 33
    .line 34
    move-result v11

    .line 35
    int-to-float v11, v11

    .line 36
    sub-float/2addr v11, v7

    .line 37
    invoke-virtual/range {p0 .. p0}, Lr9/b;->k()I

    .line 38
    .line 39
    .line 40
    move-result v12

    .line 41
    int-to-float v12, v12

    .line 42
    sub-float/2addr v12, v7

    .line 43
    new-array v13, v3, [F

    .line 44
    .line 45
    aput v7, v13, v9

    .line 46
    .line 47
    aput v11, v13, v5

    .line 48
    .line 49
    aput v7, v13, v4

    .line 50
    .line 51
    aput v12, v13, v2

    .line 52
    .line 53
    aput v7, v13, v1

    .line 54
    .line 55
    invoke-static {v13}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 56
    .line 57
    .line 58
    move-result-object v11

    .line 59
    if-ne v10, v5, :cond_0

    .line 60
    .line 61
    invoke-virtual/range {p0 .. p0}, Lr9/b;->k()I

    .line 62
    .line 63
    .line 64
    move-result v11

    .line 65
    int-to-float v11, v11

    .line 66
    sub-float/2addr v11, v7

    .line 67
    invoke-virtual/range {p0 .. p0}, Lr9/b;->k()I

    .line 68
    .line 69
    .line 70
    move-result v12

    .line 71
    int-to-float v12, v12

    .line 72
    sub-float/2addr v12, v7

    .line 73
    invoke-virtual/range {p0 .. p0}, Lr9/b;->k()I

    .line 74
    .line 75
    .line 76
    move-result v13

    .line 77
    int-to-float v13, v13

    .line 78
    sub-float/2addr v13, v7

    .line 79
    new-array v14, v3, [F

    .line 80
    .line 81
    aput v11, v14, v9

    .line 82
    .line 83
    aput v7, v14, v5

    .line 84
    .line 85
    aput v12, v14, v4

    .line 86
    .line 87
    aput v7, v14, v2

    .line 88
    .line 89
    aput v13, v14, v1

    .line 90
    .line 91
    invoke-static {v14}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 92
    .line 93
    .line 94
    move-result-object v11

    .line 95
    :cond_0
    invoke-virtual/range {p0 .. p0}, Lr9/b;->j()I

    .line 96
    .line 97
    .line 98
    move-result v12

    .line 99
    int-to-float v12, v12

    .line 100
    sub-float/2addr v12, v8

    .line 101
    invoke-virtual/range {p0 .. p0}, Lr9/b;->j()I

    .line 102
    .line 103
    .line 104
    move-result v13

    .line 105
    int-to-float v13, v13

    .line 106
    sub-float/2addr v13, v8

    .line 107
    new-array v14, v3, [F

    .line 108
    .line 109
    aput v8, v14, v9

    .line 110
    .line 111
    aput v8, v14, v5

    .line 112
    .line 113
    aput v12, v14, v4

    .line 114
    .line 115
    aput v13, v14, v2

    .line 116
    .line 117
    aput v8, v14, v1

    .line 118
    .line 119
    invoke-static {v14}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 120
    .line 121
    .line 122
    move-result-object v12

    .line 123
    if-ne v10, v5, :cond_1

    .line 124
    .line 125
    invoke-virtual/range {p0 .. p0}, Lr9/b;->j()I

    .line 126
    .line 127
    .line 128
    move-result v12

    .line 129
    int-to-float v12, v12

    .line 130
    sub-float/2addr v12, v8

    .line 131
    invoke-virtual/range {p0 .. p0}, Lr9/b;->j()I

    .line 132
    .line 133
    .line 134
    move-result v13

    .line 135
    int-to-float v13, v13

    .line 136
    sub-float/2addr v13, v8

    .line 137
    invoke-virtual/range {p0 .. p0}, Lr9/b;->j()I

    .line 138
    .line 139
    .line 140
    move-result v14

    .line 141
    int-to-float v14, v14

    .line 142
    sub-float/2addr v14, v8

    .line 143
    new-array v15, v3, [F

    .line 144
    .line 145
    aput v12, v15, v9

    .line 146
    .line 147
    aput v13, v15, v5

    .line 148
    .line 149
    aput v8, v15, v4

    .line 150
    .line 151
    aput v8, v15, v2

    .line 152
    .line 153
    aput v14, v15, v1

    .line 154
    .line 155
    invoke-static {v15}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 156
    .line 157
    .line 158
    move-result-object v12

    .line 159
    :cond_1
    const-wide/16 v13, 0x7d0

    .line 160
    .line 161
    invoke-virtual {v11, v13, v14}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 162
    .line 163
    .line 164
    new-instance v15, Landroid/view/animation/LinearInterpolator;

    .line 165
    .line 166
    invoke-direct {v15}, Landroid/view/animation/LinearInterpolator;-><init>()V

    .line 167
    .line 168
    .line 169
    invoke-virtual {v11, v15}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 170
    .line 171
    .line 172
    const/4 v15, -0x1

    .line 173
    invoke-virtual {v11, v15}, Landroid/animation/ValueAnimator;->setRepeatCount(I)V

    .line 174
    .line 175
    .line 176
    new-instance v1, Ls9/q$a;

    .line 177
    .line 178
    invoke-direct {v1, v0, v10}, Ls9/q$a;-><init>(Ls9/q;I)V

    .line 179
    .line 180
    .line 181
    invoke-virtual {v0, v11, v1}, Lr9/b;->a(Landroid/animation/ValueAnimator;Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 182
    .line 183
    .line 184
    invoke-virtual {v12, v13, v14}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 185
    .line 186
    .line 187
    new-instance v1, Landroid/view/animation/LinearInterpolator;

    .line 188
    .line 189
    invoke-direct {v1}, Landroid/view/animation/LinearInterpolator;-><init>()V

    .line 190
    .line 191
    .line 192
    invoke-virtual {v12, v1}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 193
    .line 194
    .line 195
    invoke-virtual {v12, v15}, Landroid/animation/ValueAnimator;->setRepeatCount(I)V

    .line 196
    .line 197
    .line 198
    new-instance v1, Ls9/q$b;

    .line 199
    .line 200
    invoke-direct {v1, v0, v10}, Ls9/q$b;-><init>(Ls9/q;I)V

    .line 201
    .line 202
    .line 203
    invoke-virtual {v0, v12, v1}, Lr9/b;->a(Landroid/animation/ValueAnimator;Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 204
    .line 205
    .line 206
    invoke-virtual {v6, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 207
    .line 208
    .line 209
    invoke-virtual {v6, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 210
    .line 211
    .line 212
    add-int/2addr v10, v5

    .line 213
    const/4 v1, 0x4

    .line 214
    goto/16 :goto_0

    .line 215
    .line 216
    :cond_2
    return-object v6
.end method
