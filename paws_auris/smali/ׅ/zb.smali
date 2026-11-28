.class public final Lׅ/zb;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/window/OnBackAnimationCallback;


# instance fields
.field public A:I

.field public B:F

.field public А:J

.field public final В:Landroid/graphics/PointF;

.field public final synthetic х:Lׅ/ac;


# direct methods
.method public constructor <init>(Lׅ/ac;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/zb;->х:Lׅ/ac;

    .line 5
    .line 6
    new-instance p1, Landroid/graphics/PointF;

    .line 7
    .line 8
    invoke-direct {p1}, Landroid/graphics/PointF;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lׅ/zb;->В:Landroid/graphics/PointF;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final onBackCancelled()V
    .locals 5

    .line 1
    iget v0, p0, Lׅ/zb;->A:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_1

    .line 5
    .line 6
    iget-object v0, p0, Lׅ/zb;->х:Lׅ/ac;

    .line 7
    .line 8
    invoke-virtual {v0}, Lׅ/ac;->А()V

    .line 9
    .line 10
    .line 11
    iget-object v2, v0, Lׅ/ac;->H:Lׅ/yb;

    .line 12
    .line 13
    const/4 v3, 0x0

    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    const/4 v4, 0x0

    .line 17
    invoke-interface {v2, v4, v4, v3}, Lׅ/yb;->T(FFZ)V

    .line 18
    .line 19
    .line 20
    :cond_0
    iput-object v1, v0, Lׅ/ac;->H:Lׅ/yb;

    .line 21
    .line 22
    iput v3, p0, Lׅ/zb;->A:I

    .line 23
    .line 24
    :cond_1
    iget-object v0, p0, Lׅ/zb;->х:Lׅ/ac;

    .line 25
    .line 26
    iget-object v0, v0, Lׅ/ac;->X:Landroid/view/VelocityTracker;

    .line 27
    .line 28
    if-eqz v0, :cond_2

    .line 29
    .line 30
    invoke-virtual {v0}, Landroid/view/VelocityTracker;->recycle()V

    .line 31
    .line 32
    .line 33
    :cond_2
    iget-object v0, p0, Lׅ/zb;->х:Lׅ/ac;

    .line 34
    .line 35
    iput-object v1, v0, Lׅ/ac;->X:Landroid/view/VelocityTracker;

    .line 36
    .line 37
    return-void
.end method

.method public final onBackInvoked()V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/zb;->х:Lׅ/ac;

    .line 4
    .line 5
    iget-object v2, v1, Lׅ/ac;->A:Lׅ/xp;

    .line 6
    .line 7
    if-nez v2, :cond_0

    .line 8
    .line 9
    new-instance v2, Lׅ/xp;

    .line 10
    .line 11
    iget-object v3, v1, Lׅ/ac;->B:Landroid/app/Activity;

    .line 12
    .line 13
    invoke-direct {v2, v3}, Lׅ/xp;-><init>(Landroid/content/Context;)V

    .line 14
    .line 15
    .line 16
    iput-object v2, v1, Lׅ/ac;->A:Lׅ/xp;

    .line 17
    .line 18
    :cond_0
    iget-object v1, v2, Lׅ/xp;->B:Landroid/view/ViewConfiguration;

    .line 19
    .line 20
    invoke-virtual {v1}, Landroid/view/ViewConfiguration;->getScaledMaximumFlingVelocity()I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    int-to-float v1, v1

    .line 25
    iget-object v2, v0, Lׅ/zb;->х:Lׅ/ac;

    .line 26
    .line 27
    iget-object v3, v2, Lׅ/ac;->X:Landroid/view/VelocityTracker;

    .line 28
    .line 29
    const/4 v4, 0x0

    .line 30
    const/4 v5, 0x0

    .line 31
    if-eqz v3, :cond_2

    .line 32
    .line 33
    iget-object v6, v0, Lׅ/zb;->В:Landroid/graphics/PointF;

    .line 34
    .line 35
    iget v7, v6, Landroid/graphics/PointF;->x:F

    .line 36
    .line 37
    iget v8, v0, Lׅ/zb;->B:F

    .line 38
    .line 39
    sub-float v14, v7, v8

    .line 40
    .line 41
    iget v6, v6, Landroid/graphics/PointF;->y:F

    .line 42
    .line 43
    sub-float v15, v6, v8

    .line 44
    .line 45
    iget-wide v9, v0, Lׅ/zb;->А:J

    .line 46
    .line 47
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 48
    .line 49
    .line 50
    move-result-wide v11

    .line 51
    const/4 v13, 0x2

    .line 52
    const/16 v16, 0x0

    .line 53
    .line 54
    invoke-static/range {v9 .. v16}, Landroid/view/MotionEvent;->obtain(JJIFFI)Landroid/view/MotionEvent;

    .line 55
    .line 56
    .line 57
    move-result-object v6

    .line 58
    iget-object v7, v2, Lׅ/ac;->X:Landroid/view/VelocityTracker;

    .line 59
    .line 60
    if-eqz v7, :cond_1

    .line 61
    .line 62
    invoke-virtual {v7, v6}, Landroid/view/VelocityTracker;->addMovement(Landroid/view/MotionEvent;)V

    .line 63
    .line 64
    .line 65
    :cond_1
    invoke-virtual {v6, v5}, Landroid/view/MotionEvent;->getPointerId(I)I

    .line 66
    .line 67
    .line 68
    move-result v7

    .line 69
    invoke-virtual {v6}, Landroid/view/MotionEvent;->recycle()V

    .line 70
    .line 71
    .line 72
    const/16 v6, 0x3e8

    .line 73
    .line 74
    invoke-virtual {v3, v6, v1}, Landroid/view/VelocityTracker;->computeCurrentVelocity(IF)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v3, v7}, Landroid/view/VelocityTracker;->getXVelocity(I)F

    .line 78
    .line 79
    .line 80
    move-result v1

    .line 81
    const/high16 v6, 0x40900000    # 4.5f

    .line 82
    .line 83
    mul-float v1, v1, v6

    .line 84
    .line 85
    invoke-virtual {v3, v7}, Landroid/view/VelocityTracker;->getYVelocity(I)F

    .line 86
    .line 87
    .line 88
    move-result v6

    .line 89
    invoke-virtual {v3}, Landroid/view/VelocityTracker;->recycle()V

    .line 90
    .line 91
    .line 92
    iput-object v4, v2, Lׅ/ac;->X:Landroid/view/VelocityTracker;

    .line 93
    .line 94
    goto :goto_0

    .line 95
    :cond_2
    const/4 v1, 0x0

    .line 96
    const/4 v6, 0x0

    .line 97
    :goto_0
    iget-object v2, v0, Lׅ/zb;->х:Lׅ/ac;

    .line 98
    .line 99
    invoke-virtual {v2}, Lׅ/ac;->А()V

    .line 100
    .line 101
    .line 102
    iget-object v3, v2, Lׅ/ac;->H:Lׅ/yb;

    .line 103
    .line 104
    const/4 v7, 0x1

    .line 105
    if-eqz v3, :cond_3

    .line 106
    .line 107
    invoke-interface {v3, v1, v6, v7}, Lׅ/yb;->T(FFZ)V

    .line 108
    .line 109
    .line 110
    goto :goto_3

    .line 111
    :cond_3
    iget-object v1, v2, Lׅ/ac;->y:Lׅ/sm0;

    .line 112
    .line 113
    iget v3, v1, Lׅ/oy;->A:I

    .line 114
    .line 115
    sub-int/2addr v3, v7

    .line 116
    :goto_1
    const/4 v6, -0x1

    .line 117
    if-ge v6, v3, :cond_5

    .line 118
    .line 119
    iget-object v6, v1, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 120
    .line 121
    check-cast v6, [Lׅ/yb;

    .line 122
    .line 123
    aget-object v6, v6, v3

    .line 124
    .line 125
    if-eqz v6, :cond_4

    .line 126
    .line 127
    invoke-interface {v6}, Lׅ/yb;->r0()Z

    .line 128
    .line 129
    .line 130
    move-result v6

    .line 131
    if-eqz v6, :cond_4

    .line 132
    .line 133
    goto :goto_2

    .line 134
    :cond_4
    add-int/lit8 v3, v3, -0x1

    .line 135
    .line 136
    goto :goto_1

    .line 137
    :cond_5
    :goto_2
    invoke-virtual {v1}, Lׅ/sm0;->y()V

    .line 138
    .line 139
    .line 140
    :goto_3
    iput-object v4, v2, Lׅ/ac;->H:Lׅ/yb;

    .line 141
    .line 142
    iput v5, v0, Lׅ/zb;->A:I

    .line 143
    .line 144
    return-void
.end method

.method public final onBackProgressed(Landroid/window/BackEvent;)V
    .locals 10

    .line 1
    iget v0, p0, Lׅ/zb;->A:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto/16 :goto_4

    .line 6
    .line 7
    :cond_0
    iget-object v0, p0, Lׅ/zb;->В:Landroid/graphics/PointF;

    .line 8
    .line 9
    invoke-virtual {p1}, Landroid/window/BackEvent;->getTouchY()F

    .line 10
    .line 11
    .line 12
    move-result v7

    .line 13
    invoke-virtual {p1}, Landroid/window/BackEvent;->getTouchX()F

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    iget-object v2, p0, Lׅ/zb;->х:Lׅ/ac;

    .line 18
    .line 19
    iget-object v2, v2, Lׅ/ac;->B:Landroid/app/Activity;

    .line 20
    .line 21
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-virtual {v2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    iget v2, v2, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 30
    .line 31
    int-to-float v2, v2

    .line 32
    invoke-virtual {p1}, Landroid/window/BackEvent;->getSwipeEdge()I

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    const/4 v9, 0x1

    .line 37
    if-ne v3, v9, :cond_1

    .line 38
    .line 39
    const/high16 v3, 0x3f800000    # 1.0f

    .line 40
    .line 41
    invoke-virtual {p1}, Landroid/window/BackEvent;->getProgress()F

    .line 42
    .line 43
    .line 44
    move-result v4

    .line 45
    sub-float/2addr v3, v4

    .line 46
    goto :goto_0

    .line 47
    :cond_1
    invoke-virtual {p1}, Landroid/window/BackEvent;->getProgress()F

    .line 48
    .line 49
    .line 50
    move-result v3

    .line 51
    :goto_0
    mul-float v6, v2, v3

    .line 52
    .line 53
    iget v2, p0, Lׅ/zb;->A:I

    .line 54
    .line 55
    const/4 v3, 0x2

    .line 56
    if-ne v2, v9, :cond_7

    .line 57
    .line 58
    iget-object v2, p0, Lׅ/zb;->х:Lׅ/ac;

    .line 59
    .line 60
    iget-object v4, v2, Lׅ/ac;->A:Lׅ/xp;

    .line 61
    .line 62
    if-nez v4, :cond_2

    .line 63
    .line 64
    new-instance v4, Lׅ/xp;

    .line 65
    .line 66
    iget-object v5, v2, Lׅ/ac;->B:Landroid/app/Activity;

    .line 67
    .line 68
    invoke-direct {v4, v5}, Lׅ/xp;-><init>(Landroid/content/Context;)V

    .line 69
    .line 70
    .line 71
    iput-object v4, v2, Lׅ/ac;->A:Lׅ/xp;

    .line 72
    .line 73
    :cond_2
    iget v2, v0, Landroid/graphics/PointF;->x:F

    .line 74
    .line 75
    sub-float/2addr v1, v2

    .line 76
    iget-object v2, v4, Lׅ/xp;->B:Landroid/view/ViewConfiguration;

    .line 77
    .line 78
    invoke-virtual {v2}, Landroid/view/ViewConfiguration;->getScaledTouchSlop()I

    .line 79
    .line 80
    .line 81
    move-result v2

    .line 82
    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    .line 83
    .line 84
    .line 85
    move-result v1

    .line 86
    int-to-float v2, v2

    .line 87
    cmpl-float v1, v1, v2

    .line 88
    .line 89
    if-lez v1, :cond_b

    .line 90
    .line 91
    iput v6, v0, Landroid/graphics/PointF;->x:F

    .line 92
    .line 93
    iput v6, v0, Landroid/graphics/PointF;->y:F

    .line 94
    .line 95
    iput v3, p0, Lׅ/zb;->A:I

    .line 96
    .line 97
    iget-wide v1, p0, Lׅ/zb;->А:J

    .line 98
    .line 99
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 100
    .line 101
    .line 102
    move-result-wide v3

    .line 103
    const/4 v5, 0x2

    .line 104
    const/4 v8, 0x0

    .line 105
    invoke-static/range {v1 .. v8}, Landroid/view/MotionEvent;->obtain(JJIFFI)Landroid/view/MotionEvent;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    iget-object v2, p0, Lׅ/zb;->х:Lׅ/ac;

    .line 110
    .line 111
    iget-object v2, v2, Lׅ/ac;->X:Landroid/view/VelocityTracker;

    .line 112
    .line 113
    if-eqz v2, :cond_3

    .line 114
    .line 115
    invoke-virtual {v2, v1}, Landroid/view/VelocityTracker;->addMovement(Landroid/view/MotionEvent;)V

    .line 116
    .line 117
    .line 118
    :cond_3
    invoke-virtual {v1}, Landroid/view/MotionEvent;->recycle()V

    .line 119
    .line 120
    .line 121
    iget-object v1, p0, Lׅ/zb;->х:Lׅ/ac;

    .line 122
    .line 123
    invoke-virtual {p1}, Landroid/window/BackEvent;->getProgress()F

    .line 124
    .line 125
    .line 126
    iget v2, v0, Landroid/graphics/PointF;->x:F

    .line 127
    .line 128
    iget v0, v0, Landroid/graphics/PointF;->y:F

    .line 129
    .line 130
    invoke-virtual {p1}, Landroid/window/BackEvent;->getSwipeEdge()I

    .line 131
    .line 132
    .line 133
    move-result p1

    .line 134
    if-ne p1, v9, :cond_4

    .line 135
    .line 136
    const/4 p1, 0x1

    .line 137
    goto :goto_1

    .line 138
    :cond_4
    const/4 p1, 0x0

    .line 139
    :goto_1
    invoke-virtual {v1}, Lׅ/ac;->А()V

    .line 140
    .line 141
    .line 142
    iget-object v3, v1, Lׅ/ac;->y:Lׅ/sm0;

    .line 143
    .line 144
    iget v4, v3, Lׅ/oy;->A:I

    .line 145
    .line 146
    sub-int/2addr v4, v9

    .line 147
    :goto_2
    const/4 v5, -0x1

    .line 148
    if-ge v5, v4, :cond_6

    .line 149
    .line 150
    iget-object v5, v3, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 151
    .line 152
    check-cast v5, [Lׅ/yb;

    .line 153
    .line 154
    aget-object v5, v5, v4

    .line 155
    .line 156
    if-eqz v5, :cond_5

    .line 157
    .line 158
    invoke-interface {v5, v2, v0, p1}, Lׅ/yb;->V(FFZ)Z

    .line 159
    .line 160
    .line 161
    move-result v6

    .line 162
    if-eqz v6, :cond_5

    .line 163
    .line 164
    goto :goto_3

    .line 165
    :cond_5
    add-int/lit8 v4, v4, -0x1

    .line 166
    .line 167
    goto :goto_2

    .line 168
    :cond_6
    const/4 v5, 0x0

    .line 169
    :goto_3
    invoke-virtual {v3}, Lׅ/sm0;->y()V

    .line 170
    .line 171
    .line 172
    iput-object v5, v1, Lׅ/ac;->H:Lׅ/yb;

    .line 173
    .line 174
    return-void

    .line 175
    :cond_7
    if-ne v2, v3, :cond_b

    .line 176
    .line 177
    iget v1, v0, Landroid/graphics/PointF;->x:F

    .line 178
    .line 179
    sub-float/2addr v1, v6

    .line 180
    iget v2, v0, Landroid/graphics/PointF;->y:F

    .line 181
    .line 182
    sub-float/2addr v2, v7

    .line 183
    const/4 v3, 0x0

    .line 184
    cmpg-float v4, v1, v3

    .line 185
    .line 186
    if-nez v4, :cond_8

    .line 187
    .line 188
    cmpg-float v2, v2, v3

    .line 189
    .line 190
    if-nez v2, :cond_8

    .line 191
    .line 192
    goto :goto_4

    .line 193
    :cond_8
    iput v1, p0, Lׅ/zb;->B:F

    .line 194
    .line 195
    iget-wide v1, p0, Lׅ/zb;->А:J

    .line 196
    .line 197
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 198
    .line 199
    .line 200
    move-result-wide v3

    .line 201
    const/4 v5, 0x2

    .line 202
    const/4 v8, 0x0

    .line 203
    invoke-static/range {v1 .. v8}, Landroid/view/MotionEvent;->obtain(JJIFFI)Landroid/view/MotionEvent;

    .line 204
    .line 205
    .line 206
    move-result-object v1

    .line 207
    iget-object v2, p0, Lׅ/zb;->х:Lׅ/ac;

    .line 208
    .line 209
    iget-object v2, v2, Lׅ/ac;->X:Landroid/view/VelocityTracker;

    .line 210
    .line 211
    if-eqz v2, :cond_9

    .line 212
    .line 213
    invoke-virtual {v2, v1}, Landroid/view/VelocityTracker;->addMovement(Landroid/view/MotionEvent;)V

    .line 214
    .line 215
    .line 216
    :cond_9
    invoke-virtual {v1}, Landroid/view/MotionEvent;->recycle()V

    .line 217
    .line 218
    .line 219
    iget-object v1, p0, Lׅ/zb;->х:Lׅ/ac;

    .line 220
    .line 221
    invoke-virtual {p1}, Landroid/window/BackEvent;->getProgress()F

    .line 222
    .line 223
    .line 224
    invoke-virtual {p1}, Landroid/window/BackEvent;->getSwipeEdge()I

    .line 225
    .line 226
    .line 227
    invoke-virtual {v1}, Lׅ/ac;->А()V

    .line 228
    .line 229
    .line 230
    iget-object p1, v1, Lׅ/ac;->H:Lׅ/yb;

    .line 231
    .line 232
    if-eqz p1, :cond_a

    .line 233
    .line 234
    invoke-interface {p1, v6, v7}, Lׅ/yb;->g0(FF)V

    .line 235
    .line 236
    .line 237
    :cond_a
    invoke-virtual {v0, v6, v7}, Landroid/graphics/PointF;->set(FF)V

    .line 238
    .line 239
    .line 240
    :cond_b
    :goto_4
    return-void
.end method

.method public final onBackStarted(Landroid/window/BackEvent;)V
    .locals 9

    .line 1
    iget v0, p0, Lׅ/zb;->A:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    iput v0, p0, Lׅ/zb;->A:I

    .line 8
    .line 9
    invoke-virtual {p1}, Landroid/window/BackEvent;->getTouchX()F

    .line 10
    .line 11
    .line 12
    move-result v6

    .line 13
    invoke-virtual {p1}, Landroid/window/BackEvent;->getTouchY()F

    .line 14
    .line 15
    .line 16
    move-result v7

    .line 17
    iget-object p1, p0, Lׅ/zb;->В:Landroid/graphics/PointF;

    .line 18
    .line 19
    invoke-virtual {p1, v6, v7}, Landroid/graphics/PointF;->set(FF)V

    .line 20
    .line 21
    .line 22
    iget-object p1, p0, Lׅ/zb;->х:Lׅ/ac;

    .line 23
    .line 24
    iget-object p1, p1, Lׅ/ac;->X:Landroid/view/VelocityTracker;

    .line 25
    .line 26
    if-eqz p1, :cond_1

    .line 27
    .line 28
    invoke-virtual {p1}, Landroid/view/VelocityTracker;->recycle()V

    .line 29
    .line 30
    .line 31
    :cond_1
    invoke-static {}, Landroid/view/VelocityTracker;->obtain()Landroid/view/VelocityTracker;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    iget-object v0, p0, Lׅ/zb;->х:Lׅ/ac;

    .line 36
    .line 37
    iput-object p1, v0, Lׅ/ac;->X:Landroid/view/VelocityTracker;

    .line 38
    .line 39
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 40
    .line 41
    .line 42
    move-result-wide v1

    .line 43
    iput-wide v1, p0, Lׅ/zb;->А:J

    .line 44
    .line 45
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 46
    .line 47
    .line 48
    move-result-wide v3

    .line 49
    const/4 v5, 0x5

    .line 50
    const/4 v8, 0x0

    .line 51
    invoke-static/range {v1 .. v8}, Landroid/view/MotionEvent;->obtain(JJIFFI)Landroid/view/MotionEvent;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-virtual {p1, v0}, Landroid/view/VelocityTracker;->addMovement(Landroid/view/MotionEvent;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v0}, Landroid/view/MotionEvent;->recycle()V

    .line 59
    .line 60
    .line 61
    return-void
.end method
