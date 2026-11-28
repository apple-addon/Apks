.class public final Lf2/x$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lf2/x;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# instance fields
.field public final a:I

.field public final b:I

.field public final c:Lf2/n;

.field public final d:I

.field public final e:LM0/k;

.field public final f:Lf2/y;

.field public final g:Landroid/view/animation/Interpolator;

.field public h:Z

.field public i:F

.field public j:F

.field public k:J

.field public final l:Landroid/graphics/Rect;

.field public final m:Z


# direct methods
.method public constructor <init>(Lf2/y;Lf2/n;IIILandroid/view/animation/Interpolator;II)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LM0/k;

    .line 5
    .line 6
    invoke-direct {v0}, LM0/k;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lf2/x$a;->e:LM0/k;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-boolean v0, p0, Lf2/x$a;->h:Z

    .line 13
    .line 14
    new-instance v1, Landroid/graphics/Rect;

    .line 15
    .line 16
    invoke-direct {v1}, Landroid/graphics/Rect;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object v1, p0, Lf2/x$a;->l:Landroid/graphics/Rect;

    .line 20
    .line 21
    iput-boolean v0, p0, Lf2/x$a;->m:Z

    .line 22
    .line 23
    iput-object p1, p0, Lf2/x$a;->f:Lf2/y;

    .line 24
    .line 25
    iput-object p2, p0, Lf2/x$a;->c:Lf2/n;

    .line 26
    .line 27
    iput p4, p0, Lf2/x$a;->d:I

    .line 28
    .line 29
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 30
    .line 31
    .line 32
    move-result-wide v0

    .line 33
    iput-wide v0, p0, Lf2/x$a;->k:J

    .line 34
    .line 35
    iget-object p2, p1, Lf2/y;->d:Ljava/util/ArrayList;

    .line 36
    .line 37
    if-nez p2, :cond_0

    .line 38
    .line 39
    new-instance p2, Ljava/util/ArrayList;

    .line 40
    .line 41
    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 42
    .line 43
    .line 44
    iput-object p2, p1, Lf2/y;->d:Ljava/util/ArrayList;

    .line 45
    .line 46
    :cond_0
    iget-object p1, p1, Lf2/y;->d:Ljava/util/ArrayList;

    .line 47
    .line 48
    invoke-virtual {p1, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    iput-object p6, p0, Lf2/x$a;->g:Landroid/view/animation/Interpolator;

    .line 52
    .line 53
    iput p7, p0, Lf2/x$a;->a:I

    .line 54
    .line 55
    iput p8, p0, Lf2/x$a;->b:I

    .line 56
    .line 57
    const/4 p1, 0x3

    .line 58
    if-ne p5, p1, :cond_1

    .line 59
    .line 60
    const/4 p1, 0x1

    .line 61
    iput-boolean p1, p0, Lf2/x$a;->m:Z

    .line 62
    .line 63
    :cond_1
    if-nez p3, :cond_2

    .line 64
    .line 65
    const p1, 0x7f7fffff    # Float.MAX_VALUE

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_2
    const/high16 p1, 0x3f800000    # 1.0f

    .line 70
    .line 71
    int-to-float p2, p3

    .line 72
    div-float/2addr p1, p2

    .line 73
    :goto_0
    iput p1, p0, Lf2/x$a;->j:F

    .line 74
    .line 75
    invoke-virtual {p0}, Lf2/x$a;->a()V

    .line 76
    .line 77
    .line 78
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 15

    .line 1
    iget-boolean v0, p0, Lf2/x$a;->h:Z

    .line 2
    .line 3
    iget-object v1, p0, Lf2/x$a;->f:Lf2/y;

    .line 4
    .line 5
    iget-object v2, p0, Lf2/x$a;->g:Landroid/view/animation/Interpolator;

    .line 6
    .line 7
    iget-object v3, p0, Lf2/x$a;->c:Lf2/n;

    .line 8
    .line 9
    const/4 v9, 0x0

    .line 10
    iget v10, p0, Lf2/x$a;->b:I

    .line 11
    .line 12
    iget v11, p0, Lf2/x$a;->a:I

    .line 13
    .line 14
    const/4 v12, -0x1

    .line 15
    const-wide v4, 0x3eb0c6f7a0b5ed8dL    # 1.0E-6

    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    if-eqz v0, :cond_6

    .line 21
    .line 22
    move-wide v7, v4

    .line 23
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 24
    .line 25
    .line 26
    move-result-wide v5

    .line 27
    iget-wide v13, p0, Lf2/x$a;->k:J

    .line 28
    .line 29
    sub-long v13, v5, v13

    .line 30
    .line 31
    iput-wide v5, p0, Lf2/x$a;->k:J

    .line 32
    .line 33
    iget v0, p0, Lf2/x$a;->i:F

    .line 34
    .line 35
    long-to-double v13, v13

    .line 36
    mul-double/2addr v13, v7

    .line 37
    double-to-float v4, v13

    .line 38
    iget v7, p0, Lf2/x$a;->j:F

    .line 39
    .line 40
    mul-float/2addr v4, v7

    .line 41
    sub-float/2addr v0, v4

    .line 42
    iput v0, p0, Lf2/x$a;->i:F

    .line 43
    .line 44
    const/4 v13, 0x0

    .line 45
    cmpg-float v0, v0, v13

    .line 46
    .line 47
    if-gez v0, :cond_0

    .line 48
    .line 49
    iput v13, p0, Lf2/x$a;->i:F

    .line 50
    .line 51
    :cond_0
    iget v0, p0, Lf2/x$a;->i:F

    .line 52
    .line 53
    if-nez v2, :cond_1

    .line 54
    .line 55
    :goto_0
    move v4, v0

    .line 56
    goto :goto_1

    .line 57
    :cond_1
    invoke-interface {v2, v0}, Landroid/animation/TimeInterpolator;->getInterpolation(F)F

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    goto :goto_0

    .line 62
    :goto_1
    iget-object v8, v3, Lf2/n;->b:Landroid/view/View;

    .line 63
    .line 64
    iget-object v7, p0, Lf2/x$a;->e:LM0/k;

    .line 65
    .line 66
    invoke-virtual/range {v3 .. v8}, Lf2/n;->d(FJLM0/k;Landroid/view/View;)Z

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    iget v2, p0, Lf2/x$a;->i:F

    .line 71
    .line 72
    cmpg-float v2, v2, v13

    .line 73
    .line 74
    if-gtz v2, :cond_4

    .line 75
    .line 76
    if-eq v11, v12, :cond_2

    .line 77
    .line 78
    iget-object v2, v3, Lf2/n;->b:Landroid/view/View;

    .line 79
    .line 80
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 81
    .line 82
    .line 83
    move-result-wide v4

    .line 84
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 85
    .line 86
    .line 87
    move-result-object v4

    .line 88
    invoke-virtual {v2, v11, v4}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    :cond_2
    if-eq v10, v12, :cond_3

    .line 92
    .line 93
    iget-object v2, v3, Lf2/n;->b:Landroid/view/View;

    .line 94
    .line 95
    invoke-virtual {v2, v10, v9}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    :cond_3
    iget-object v2, v1, Lf2/y;->e:Ljava/util/ArrayList;

    .line 99
    .line 100
    invoke-virtual {v2, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    :cond_4
    iget p0, p0, Lf2/x$a;->i:F

    .line 104
    .line 105
    cmpl-float p0, p0, v13

    .line 106
    .line 107
    if-gtz p0, :cond_5

    .line 108
    .line 109
    if-eqz v0, :cond_c

    .line 110
    .line 111
    :cond_5
    iget-object p0, v1, Lf2/y;->a:Lf2/q;

    .line 112
    .line 113
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 114
    .line 115
    .line 116
    return-void

    .line 117
    :cond_6
    move-wide v7, v4

    .line 118
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 119
    .line 120
    .line 121
    move-result-wide v5

    .line 122
    iget-wide v13, p0, Lf2/x$a;->k:J

    .line 123
    .line 124
    sub-long v13, v5, v13

    .line 125
    .line 126
    iput-wide v5, p0, Lf2/x$a;->k:J

    .line 127
    .line 128
    iget v0, p0, Lf2/x$a;->i:F

    .line 129
    .line 130
    long-to-double v13, v13

    .line 131
    mul-double/2addr v13, v7

    .line 132
    double-to-float v4, v13

    .line 133
    iget v7, p0, Lf2/x$a;->j:F

    .line 134
    .line 135
    mul-float/2addr v4, v7

    .line 136
    add-float/2addr v4, v0

    .line 137
    iput v4, p0, Lf2/x$a;->i:F

    .line 138
    .line 139
    const/high16 v0, 0x3f800000    # 1.0f

    .line 140
    .line 141
    cmpl-float v4, v4, v0

    .line 142
    .line 143
    if-ltz v4, :cond_7

    .line 144
    .line 145
    iput v0, p0, Lf2/x$a;->i:F

    .line 146
    .line 147
    :cond_7
    if-nez v2, :cond_8

    .line 148
    .line 149
    iget v2, p0, Lf2/x$a;->i:F

    .line 150
    .line 151
    :goto_2
    move v4, v2

    .line 152
    goto :goto_3

    .line 153
    :cond_8
    iget v4, p0, Lf2/x$a;->i:F

    .line 154
    .line 155
    invoke-interface {v2, v4}, Landroid/animation/TimeInterpolator;->getInterpolation(F)F

    .line 156
    .line 157
    .line 158
    move-result v2

    .line 159
    goto :goto_2

    .line 160
    :goto_3
    iget-object v8, v3, Lf2/n;->b:Landroid/view/View;

    .line 161
    .line 162
    iget-object v7, p0, Lf2/x$a;->e:LM0/k;

    .line 163
    .line 164
    invoke-virtual/range {v3 .. v8}, Lf2/n;->d(FJLM0/k;Landroid/view/View;)Z

    .line 165
    .line 166
    .line 167
    move-result v2

    .line 168
    iget v4, p0, Lf2/x$a;->i:F

    .line 169
    .line 170
    cmpl-float v4, v4, v0

    .line 171
    .line 172
    if-ltz v4, :cond_b

    .line 173
    .line 174
    if-eq v11, v12, :cond_9

    .line 175
    .line 176
    iget-object v4, v3, Lf2/n;->b:Landroid/view/View;

    .line 177
    .line 178
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 179
    .line 180
    .line 181
    move-result-wide v5

    .line 182
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 183
    .line 184
    .line 185
    move-result-object v5

    .line 186
    invoke-virtual {v4, v11, v5}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 187
    .line 188
    .line 189
    :cond_9
    if-eq v10, v12, :cond_a

    .line 190
    .line 191
    iget-object v3, v3, Lf2/n;->b:Landroid/view/View;

    .line 192
    .line 193
    invoke-virtual {v3, v10, v9}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 194
    .line 195
    .line 196
    :cond_a
    iget-boolean v3, p0, Lf2/x$a;->m:Z

    .line 197
    .line 198
    if-nez v3, :cond_b

    .line 199
    .line 200
    iget-object v3, v1, Lf2/y;->e:Ljava/util/ArrayList;

    .line 201
    .line 202
    invoke-virtual {v3, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 203
    .line 204
    .line 205
    :cond_b
    iget p0, p0, Lf2/x$a;->i:F

    .line 206
    .line 207
    cmpg-float p0, p0, v0

    .line 208
    .line 209
    if-ltz p0, :cond_d

    .line 210
    .line 211
    if-eqz v2, :cond_c

    .line 212
    .line 213
    goto :goto_4

    .line 214
    :cond_c
    return-void

    .line 215
    :cond_d
    :goto_4
    iget-object p0, v1, Lf2/y;->a:Lf2/q;

    .line 216
    .line 217
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 218
    .line 219
    .line 220
    return-void
.end method

.method public final b()V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lf2/x$a;->h:Z

    .line 3
    .line 4
    iget v0, p0, Lf2/x$a;->d:I

    .line 5
    .line 6
    const/4 v1, -0x1

    .line 7
    if-eq v0, v1, :cond_1

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    const v0, 0x7f7fffff    # Float.MAX_VALUE

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/high16 v1, 0x3f800000    # 1.0f

    .line 16
    .line 17
    int-to-float v0, v0

    .line 18
    div-float v0, v1, v0

    .line 19
    .line 20
    :goto_0
    iput v0, p0, Lf2/x$a;->j:F

    .line 21
    .line 22
    :cond_1
    iget-object v0, p0, Lf2/x$a;->f:Lf2/y;

    .line 23
    .line 24
    iget-object v0, v0, Lf2/y;->a:Lf2/q;

    .line 25
    .line 26
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 27
    .line 28
    .line 29
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 30
    .line 31
    .line 32
    move-result-wide v0

    .line 33
    iput-wide v0, p0, Lf2/x$a;->k:J

    .line 34
    .line 35
    return-void
.end method
