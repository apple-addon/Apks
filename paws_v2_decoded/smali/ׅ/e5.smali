.class public abstract Lׅ/e5;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;
.implements Landroid/view/Choreographer$FrameCallback;


# instance fields
.field public A:D

.field public B:Landroid/animation/TimeInterpolator;

.field public final H:Landroid/view/Choreographer;

.field public K:I

.field public X:D

.field public x:J

.field public y:J

.field public Р:D


# direct methods
.method public constructor <init>(Landroid/animation/TimeInterpolator;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-wide/high16 v0, 0x3ff0000000000000L    # 1.0

    .line 5
    .line 6
    iput-wide v0, p0, Lׅ/e5;->Р:D

    .line 7
    .line 8
    invoke-static {}, Landroid/view/Choreographer;->getInstance()Landroid/view/Choreographer;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iput-object v0, p0, Lׅ/e5;->H:Landroid/view/Choreographer;

    .line 13
    .line 14
    iput-object p1, p0, Lׅ/e5;->B:Landroid/animation/TimeInterpolator;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final A()Z
    .locals 1

    .line 1
    iget v0, p0, Lׅ/e5;->K:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, 0x4

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    return v0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    return v0
.end method

.method public B()Lׅ/e5;
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    invoke-virtual {p0, v0, v1}, Lׅ/e5;->Н(ZZ)Lׅ/e5;

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public H()Lׅ/e5;
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0, v0}, Lׅ/e5;->Н(ZZ)Lׅ/e5;

    .line 3
    .line 4
    .line 5
    return-object p0
.end method

.method public K()V
    .locals 0

    .line 1
    return-void
.end method

.method public abstract P(D)V
.end method

.method public final X(J)V
    .locals 6

    .line 1
    const/4 v3, 0x1

    .line 2
    const-wide/16 v4, 0x0

    .line 3
    .line 4
    move-object v0, p0

    .line 5
    move-wide v1, p1

    .line 6
    invoke-virtual/range {v0 .. v5}, Lׅ/e5;->y(JZD)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final doFrame(J)V
    .locals 2

    .line 1
    const-wide/32 v0, 0xf4240

    .line 2
    .line 3
    .line 4
    div-long/2addr p1, v0

    .line 5
    invoke-virtual {p0, p1, p2}, Lׅ/e5;->В(J)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final run()V
    .locals 2

    .line 1
    invoke-static {}, Landroid/view/animation/AnimationUtils;->currentAnimationTimeMillis()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-virtual {p0, v0, v1}, Lׅ/e5;->В(J)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, " running="

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, Lׅ/e5;->A()Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    return-object v0
.end method

.method public final x(JZ)V
    .locals 16

    .line 1
    const-wide/high16 v0, 0x3ff0000000000000L    # 1.0

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    if-eqz p3, :cond_0

    .line 6
    .line 7
    move-wide v9, v2

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move-wide v9, v0

    .line 10
    :goto_0
    if-eqz p3, :cond_1

    .line 11
    .line 12
    move-wide v11, v0

    .line 13
    goto :goto_1

    .line 14
    :cond_1
    move-wide v11, v2

    .line 15
    :goto_1
    const/4 v13, 0x0

    .line 16
    const-wide/16 v14, 0x0

    .line 17
    .line 18
    const/4 v8, 0x1

    .line 19
    move-object/from16 v4, p0

    .line 20
    .line 21
    move-wide/from16 v5, p1

    .line 22
    .line 23
    move/from16 v7, p3

    .line 24
    .line 25
    invoke-virtual/range {v4 .. v15}, Lׅ/e5;->Х(JZZDDZJ)Lׅ/e5;

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public final y(JZD)V
    .locals 14

    .line 1
    if-eqz p3, :cond_0

    .line 2
    .line 3
    const-wide/high16 v0, 0x3ff0000000000000L    # 1.0

    .line 4
    .line 5
    :goto_0
    move-wide v9, v0

    .line 6
    goto :goto_1

    .line 7
    :cond_0
    const-wide/16 v0, 0x0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :goto_1
    const/4 v11, 0x1

    .line 11
    const-wide/16 v12, 0x0

    .line 12
    .line 13
    const/4 v6, 0x1

    .line 14
    move-object v2, p0

    .line 15
    move-wide v3, p1

    .line 16
    move/from16 v5, p3

    .line 17
    .line 18
    move-wide/from16 v7, p4

    .line 19
    .line 20
    invoke-virtual/range {v2 .. v13}, Lׅ/e5;->Х(JZZDDZJ)Lׅ/e5;

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public А(Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public В(J)V
    .locals 8

    .line 1
    iget v0, p0, Lׅ/e5;->K:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, 0x4

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-wide v0, p0, Lׅ/e5;->x:J

    .line 9
    .line 10
    const-wide/16 v2, 0x0

    .line 11
    .line 12
    cmp-long v4, v0, v2

    .line 13
    .line 14
    if-nez v4, :cond_1

    .line 15
    .line 16
    iput-wide p1, p0, Lׅ/e5;->x:J

    .line 17
    .line 18
    invoke-virtual {p0, p1, p2}, Lׅ/e5;->К(J)V

    .line 19
    .line 20
    .line 21
    :cond_1
    iget-wide v0, p0, Lׅ/e5;->x:J

    .line 22
    .line 23
    sub-long v0, p1, v0

    .line 24
    .line 25
    iget-wide v2, p0, Lׅ/e5;->y:J

    .line 26
    .line 27
    cmp-long v4, v0, v2

    .line 28
    .line 29
    if-ltz v4, :cond_2

    .line 30
    .line 31
    const-wide/high16 v0, 0x3ff0000000000000L    # 1.0

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_2
    long-to-double v0, v0

    .line 35
    long-to-double v2, v2

    .line 36
    div-double/2addr v0, v2

    .line 37
    :goto_0
    iget-object v2, p0, Lׅ/e5;->B:Landroid/animation/TimeInterpolator;

    .line 38
    .line 39
    if-eqz v2, :cond_3

    .line 40
    .line 41
    double-to-float v0, v0

    .line 42
    invoke-interface {v2, v0}, Landroid/animation/TimeInterpolator;->getInterpolation(F)F

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    float-to-double v0, v0

    .line 47
    :cond_3
    iget-wide v2, p0, Lׅ/e5;->A:D

    .line 48
    .line 49
    iget-wide v4, p0, Lׅ/e5;->X:D

    .line 50
    .line 51
    sub-double/2addr v4, v2

    .line 52
    mul-double v4, v4, v0

    .line 53
    .line 54
    add-double/2addr v4, v2

    .line 55
    iget-wide v2, p0, Lׅ/e5;->x:J

    .line 56
    .line 57
    iget-wide v6, p0, Lׅ/e5;->y:J

    .line 58
    .line 59
    add-long/2addr v2, v6

    .line 60
    cmp-long v6, p1, v2

    .line 61
    .line 62
    if-gez v6, :cond_5

    .line 63
    .line 64
    iget p1, p0, Lׅ/e5;->K:I

    .line 65
    .line 66
    and-int/lit8 p1, p1, 0x10

    .line 67
    .line 68
    if-eqz p1, :cond_4

    .line 69
    .line 70
    iget-wide p1, p0, Lׅ/e5;->Р:D

    .line 71
    .line 72
    cmpg-double v2, v0, p1

    .line 73
    .line 74
    if-gtz v2, :cond_5

    .line 75
    .line 76
    :cond_4
    invoke-virtual {p0, v4, v5}, Lׅ/e5;->P(D)V

    .line 77
    .line 78
    .line 79
    iget-object p1, p0, Lׅ/e5;->H:Landroid/view/Choreographer;

    .line 80
    .line 81
    invoke-virtual {p1, p0}, Landroid/view/Choreographer;->postFrameCallback(Landroid/view/Choreographer$FrameCallback;)V

    .line 82
    .line 83
    .line 84
    return-void

    .line 85
    :cond_5
    const/4 p1, 0x1

    .line 86
    const/4 p2, 0x0

    .line 87
    invoke-virtual {p0, p1, p2}, Lׅ/e5;->Н(ZZ)Lׅ/e5;

    .line 88
    .line 89
    .line 90
    return-void
.end method

.method public К(J)V
    .locals 0

    .line 1
    return-void
.end method

.method public final Н(ZZ)Lׅ/e5;
    .locals 2

    .line 1
    iget v0, p0, Lׅ/e5;->K:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, 0x4

    .line 4
    .line 5
    if-eqz v0, :cond_4

    .line 6
    .line 7
    if-eqz p2, :cond_0

    .line 8
    .line 9
    iget-object p2, p0, Lׅ/e5;->H:Landroid/view/Choreographer;

    .line 10
    .line 11
    invoke-virtual {p2, p0}, Landroid/view/Choreographer;->removeFrameCallback(Landroid/view/Choreographer$FrameCallback;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    iget p2, p0, Lׅ/e5;->K:I

    .line 15
    .line 16
    and-int/lit8 v0, p2, 0x1

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    const/4 v0, 0x1

    .line 21
    goto :goto_0

    .line 22
    :cond_1
    const/4 v0, 0x0

    .line 23
    :goto_0
    and-int/lit8 v1, p2, -0x5

    .line 24
    .line 25
    iput v1, p0, Lׅ/e5;->K:I

    .line 26
    .line 27
    if-eqz p1, :cond_3

    .line 28
    .line 29
    and-int/lit8 p1, p2, 0x2

    .line 30
    .line 31
    if-eqz p1, :cond_2

    .line 32
    .line 33
    iget-wide p1, p0, Lׅ/e5;->X:D

    .line 34
    .line 35
    invoke-virtual {p0, p1, p2}, Lׅ/e5;->P(D)V

    .line 36
    .line 37
    .line 38
    :cond_2
    invoke-virtual {p0, v0}, Lׅ/e5;->А(Z)V

    .line 39
    .line 40
    .line 41
    :cond_3
    invoke-virtual {p0}, Lׅ/e5;->Р()V

    .line 42
    .line 43
    .line 44
    :cond_4
    return-object p0
.end method

.method public Р()V
    .locals 0

    .line 1
    return-void
.end method

.method public final Х(JZZDDZJ)Lׅ/e5;
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-wide/from16 v1, p1

    .line 4
    .line 5
    move-wide/from16 v3, p5

    .line 6
    .line 7
    move-wide/from16 v5, p7

    .line 8
    .line 9
    move-wide/from16 v7, p10

    .line 10
    .line 11
    iget v9, v0, Lׅ/e5;->K:I

    .line 12
    .line 13
    and-int/lit8 v9, v9, 0x4

    .line 14
    .line 15
    iget-object v10, v0, Lׅ/e5;->H:Landroid/view/Choreographer;

    .line 16
    .line 17
    if-eqz v9, :cond_0

    .line 18
    .line 19
    invoke-virtual {v10, v0}, Landroid/view/Choreographer;->removeFrameCallback(Landroid/view/Choreographer$FrameCallback;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    const/4 v9, 0x1

    .line 23
    cmpl-double v11, v5, v3

    .line 24
    .line 25
    if-ltz v11, :cond_1

    .line 26
    .line 27
    const/4 v11, 0x1

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    const/4 v11, 0x0

    .line 30
    :goto_0
    const-wide/16 v12, 0x0

    .line 31
    .line 32
    if-eqz p9, :cond_8

    .line 33
    .line 34
    const-wide/16 v14, 0x1

    .line 35
    .line 36
    const-wide/high16 v16, 0x3ff0000000000000L    # 1.0

    .line 37
    .line 38
    const-wide/16 v18, 0x0

    .line 39
    .line 40
    if-eqz v11, :cond_4

    .line 41
    .line 42
    cmpl-double v20, v3, v18

    .line 43
    .line 44
    if-nez v20, :cond_2

    .line 45
    .line 46
    cmpl-double v20, v5, v16

    .line 47
    .line 48
    if-eqz v20, :cond_4

    .line 49
    .line 50
    :cond_2
    sub-double v16, v5, v3

    .line 51
    .line 52
    long-to-double v1, v1

    .line 53
    mul-double v16, v16, v1

    .line 54
    .line 55
    invoke-static/range {v16 .. v17}, Ljava/lang/Math;->round(D)J

    .line 56
    .line 57
    .line 58
    move-result-wide v1

    .line 59
    iput-wide v1, v0, Lׅ/e5;->y:J

    .line 60
    .line 61
    cmp-long v16, v1, v7

    .line 62
    .line 63
    if-gez v16, :cond_3

    .line 64
    .line 65
    iput-wide v7, v0, Lׅ/e5;->y:J

    .line 66
    .line 67
    :cond_3
    iget-wide v1, v0, Lׅ/e5;->y:J

    .line 68
    .line 69
    cmp-long v7, v1, v12

    .line 70
    .line 71
    if-nez v7, :cond_9

    .line 72
    .line 73
    iput-wide v14, v0, Lׅ/e5;->y:J

    .line 74
    .line 75
    goto :goto_1

    .line 76
    :cond_4
    if-nez v11, :cond_7

    .line 77
    .line 78
    cmpl-double v20, v3, v16

    .line 79
    .line 80
    if-nez v20, :cond_5

    .line 81
    .line 82
    cmpl-double v16, v5, v18

    .line 83
    .line 84
    if-eqz v16, :cond_7

    .line 85
    .line 86
    :cond_5
    sub-double v16, v3, v5

    .line 87
    .line 88
    long-to-double v1, v1

    .line 89
    mul-double v16, v16, v1

    .line 90
    .line 91
    invoke-static/range {v16 .. v17}, Ljava/lang/Math;->round(D)J

    .line 92
    .line 93
    .line 94
    move-result-wide v1

    .line 95
    iput-wide v1, v0, Lׅ/e5;->y:J

    .line 96
    .line 97
    cmp-long v16, v1, v7

    .line 98
    .line 99
    if-gez v16, :cond_6

    .line 100
    .line 101
    iput-wide v7, v0, Lׅ/e5;->y:J

    .line 102
    .line 103
    :cond_6
    iget-wide v1, v0, Lׅ/e5;->y:J

    .line 104
    .line 105
    cmp-long v7, v1, v12

    .line 106
    .line 107
    if-nez v7, :cond_9

    .line 108
    .line 109
    iput-wide v14, v0, Lׅ/e5;->y:J

    .line 110
    .line 111
    goto :goto_1

    .line 112
    :cond_7
    iput-wide v1, v0, Lׅ/e5;->y:J

    .line 113
    .line 114
    goto :goto_1

    .line 115
    :cond_8
    iput-wide v1, v0, Lׅ/e5;->y:J

    .line 116
    .line 117
    :cond_9
    :goto_1
    iput-wide v3, v0, Lׅ/e5;->A:D

    .line 118
    .line 119
    iput-wide v5, v0, Lׅ/e5;->X:D

    .line 120
    .line 121
    iput-wide v12, v0, Lׅ/e5;->x:J

    .line 122
    .line 123
    if-eqz v11, :cond_a

    .line 124
    .line 125
    iget v1, v0, Lׅ/e5;->K:I

    .line 126
    .line 127
    or-int/lit8 v1, v1, 0x8

    .line 128
    .line 129
    iput v1, v0, Lׅ/e5;->K:I

    .line 130
    .line 131
    goto :goto_2

    .line 132
    :cond_a
    iget v1, v0, Lׅ/e5;->K:I

    .line 133
    .line 134
    and-int/lit8 v1, v1, -0x9

    .line 135
    .line 136
    iput v1, v0, Lׅ/e5;->K:I

    .line 137
    .line 138
    :goto_2
    if-eqz p3, :cond_b

    .line 139
    .line 140
    iget v1, v0, Lׅ/e5;->K:I

    .line 141
    .line 142
    or-int/2addr v1, v9

    .line 143
    iput v1, v0, Lׅ/e5;->K:I

    .line 144
    .line 145
    goto :goto_3

    .line 146
    :cond_b
    iget v1, v0, Lׅ/e5;->K:I

    .line 147
    .line 148
    and-int/lit8 v1, v1, -0x2

    .line 149
    .line 150
    iput v1, v0, Lׅ/e5;->K:I

    .line 151
    .line 152
    :goto_3
    if-eqz p4, :cond_c

    .line 153
    .line 154
    iget v1, v0, Lׅ/e5;->K:I

    .line 155
    .line 156
    or-int/lit8 v1, v1, 0x2

    .line 157
    .line 158
    iput v1, v0, Lׅ/e5;->K:I

    .line 159
    .line 160
    goto :goto_4

    .line 161
    :cond_c
    iget v1, v0, Lׅ/e5;->K:I

    .line 162
    .line 163
    and-int/lit8 v1, v1, -0x3

    .line 164
    .line 165
    iput v1, v0, Lׅ/e5;->K:I

    .line 166
    .line 167
    :goto_4
    invoke-virtual {v0}, Lׅ/e5;->K()V

    .line 168
    .line 169
    .line 170
    iget v1, v0, Lׅ/e5;->K:I

    .line 171
    .line 172
    or-int/lit8 v1, v1, 0x4

    .line 173
    .line 174
    iput v1, v0, Lׅ/e5;->K:I

    .line 175
    .line 176
    invoke-virtual {v10, v0}, Landroid/view/Choreographer;->postFrameCallback(Landroid/view/Choreographer$FrameCallback;)V

    .line 177
    .line 178
    .line 179
    return-object v0
.end method

.method public final у(J)V
    .locals 12

    .line 1
    const/4 v9, 0x0

    .line 2
    const-wide/16 v10, 0x0

    .line 3
    .line 4
    const/4 v3, 0x1

    .line 5
    const/4 v4, 0x0

    .line 6
    const-wide/16 v5, 0x0

    .line 7
    .line 8
    const-wide/high16 v7, 0x3ff0000000000000L    # 1.0

    .line 9
    .line 10
    move-object v0, p0

    .line 11
    move-wide v1, p1

    .line 12
    invoke-virtual/range {v0 .. v11}, Lׅ/e5;->Х(JZZDDZJ)Lׅ/e5;

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final х(D)V
    .locals 5

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    const-wide/high16 v2, 0x3ff0000000000000L    # 1.0

    .line 4
    .line 5
    cmpl-double v4, p1, v2

    .line 6
    .line 7
    if-lez v4, :cond_0

    .line 8
    .line 9
    move-wide p1, v2

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    cmpg-double v4, p1, v0

    .line 12
    .line 13
    if-gez v4, :cond_1

    .line 14
    .line 15
    move-wide p1, v0

    .line 16
    :cond_1
    :goto_0
    sub-double/2addr v2, p1

    .line 17
    iput-wide v2, p0, Lׅ/e5;->Р:D

    .line 18
    .line 19
    cmpl-double v2, p1, v0

    .line 20
    .line 21
    if-eqz v2, :cond_2

    .line 22
    .line 23
    iget p1, p0, Lׅ/e5;->K:I

    .line 24
    .line 25
    or-int/lit8 p1, p1, 0x10

    .line 26
    .line 27
    iput p1, p0, Lׅ/e5;->K:I

    .line 28
    .line 29
    return-void

    .line 30
    :cond_2
    iget p1, p0, Lׅ/e5;->K:I

    .line 31
    .line 32
    and-int/lit8 p1, p1, -0x11

    .line 33
    .line 34
    iput p1, p0, Lׅ/e5;->K:I

    .line 35
    .line 36
    return-void
.end method
