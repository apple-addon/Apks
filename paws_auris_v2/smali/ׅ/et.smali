.class public final Lׅ/et;
.super Lׅ/cw;
.source "_"


# static fields
.field public static final С:Lׅ/dt;


# instance fields
.field public C:Z

.field public final O:Lׅ/kw1;

.field public o:F

.field public final О:Lׅ/zk;

.field public final о:Lׅ/jw1;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lׅ/dt;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lׅ/et;->С:Lׅ/dt;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lׅ/cl;Lׅ/zk;)V
    .locals 2

    .line 1
    invoke-direct {p0, p1, p2}, Lׅ/cw;-><init>(Landroid/content/Context;Lׅ/cl;)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    iput-boolean p1, p0, Lׅ/et;->C:Z

    .line 6
    .line 7
    iput-object p3, p0, Lׅ/et;->О:Lׅ/zk;

    .line 8
    .line 9
    iput-object p0, p3, Lׅ/zk;->B:Lׅ/cw;

    .line 10
    .line 11
    new-instance p2, Lׅ/kw1;

    .line 12
    .line 13
    invoke-direct {p2}, Lׅ/kw1;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object p2, p0, Lׅ/et;->O:Lׅ/kw1;

    .line 17
    .line 18
    const/high16 p3, 0x3f800000    # 1.0f

    .line 19
    .line 20
    float-to-double v0, p3

    .line 21
    iput-wide v0, p2, Lׅ/kw1;->B:D

    .line 22
    .line 23
    iput-boolean p1, p2, Lׅ/kw1;->А:Z

    .line 24
    .line 25
    const/high16 v0, 0x42480000    # 50.0f

    .line 26
    .line 27
    float-to-double v0, v0

    .line 28
    invoke-static {v0, v1}, Ljava/lang/Math;->sqrt(D)D

    .line 29
    .line 30
    .line 31
    move-result-wide v0

    .line 32
    iput-wide v0, p2, Lׅ/kw1;->В:D

    .line 33
    .line 34
    iput-boolean p1, p2, Lׅ/kw1;->А:Z

    .line 35
    .line 36
    new-instance p1, Lׅ/jw1;

    .line 37
    .line 38
    invoke-direct {p1, p0}, Lׅ/jw1;-><init>(Lׅ/et;)V

    .line 39
    .line 40
    .line 41
    iput-object p1, p0, Lׅ/et;->о:Lׅ/jw1;

    .line 42
    .line 43
    iput-object p2, p1, Lׅ/jw1;->К:Lׅ/kw1;

    .line 44
    .line 45
    iget p1, p0, Lׅ/cw;->Р:F

    .line 46
    .line 47
    cmpl-float p1, p1, p3

    .line 48
    .line 49
    if-eqz p1, :cond_0

    .line 50
    .line 51
    iput p3, p0, Lׅ/cw;->Р:F

    .line 52
    .line 53
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 54
    .line 55
    .line 56
    :cond_0
    return-void
.end method


# virtual methods
.method public final A(ZZZ)Z
    .locals 3

    .line 1
    invoke-super {p0, p1, p2, p3}, Lׅ/cw;->A(ZZZ)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    iget-object p2, p0, Lׅ/cw;->B:Landroid/content/Context;

    .line 6
    .line 7
    invoke-virtual {p2}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    iget-object p3, p0, Lׅ/cw;->X:Lׅ/es2;

    .line 12
    .line 13
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    const-string p3, "animator_duration_scale"

    .line 17
    .line 18
    const/high16 v0, 0x3f800000    # 1.0f

    .line 19
    .line 20
    invoke-static {p2, p3, v0}, Landroid/provider/Settings$Global;->getFloat(Landroid/content/ContentResolver;Ljava/lang/String;F)F

    .line 21
    .line 22
    .line 23
    move-result p2

    .line 24
    const/4 p3, 0x0

    .line 25
    cmpl-float v0, p2, p3

    .line 26
    .line 27
    if-nez v0, :cond_0

    .line 28
    .line 29
    const/4 p2, 0x1

    .line 30
    iput-boolean p2, p0, Lׅ/et;->C:Z

    .line 31
    .line 32
    return p1

    .line 33
    :cond_0
    const/4 v0, 0x0

    .line 34
    iput-boolean v0, p0, Lׅ/et;->C:Z

    .line 35
    .line 36
    const/high16 v1, 0x42480000    # 50.0f

    .line 37
    .line 38
    div-float/2addr v1, p2

    .line 39
    iget-object p2, p0, Lׅ/et;->O:Lׅ/kw1;

    .line 40
    .line 41
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 42
    .line 43
    .line 44
    cmpg-float p3, v1, p3

    .line 45
    .line 46
    if-lez p3, :cond_1

    .line 47
    .line 48
    float-to-double v1, v1

    .line 49
    invoke-static {v1, v2}, Ljava/lang/Math;->sqrt(D)D

    .line 50
    .line 51
    .line 52
    move-result-wide v1

    .line 53
    iput-wide v1, p2, Lׅ/kw1;->В:D

    .line 54
    .line 55
    iput-boolean v0, p2, Lׅ/kw1;->А:Z

    .line 56
    .line 57
    return p1

    .line 58
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 59
    .line 60
    const-string p2, "Spring stiffness constant must be positive."

    .line 61
    .line 62
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    throw p1
.end method

.method public final draw(Landroid/graphics/Canvas;)V
    .locals 7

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
    if-nez v1, :cond_1

    .line 15
    .line 16
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->isVisible()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_1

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
    goto :goto_0

    .line 29
    :cond_0
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 30
    .line 31
    .line 32
    iget-object v0, p0, Lׅ/et;->О:Lׅ/zk;

    .line 33
    .line 34
    invoke-virtual {p0}, Lׅ/cw;->B()F

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    invoke-virtual {v0, p1, v1}, Lׅ/zk;->х(Landroid/graphics/Canvas;F)V

    .line 39
    .line 40
    .line 41
    iget-object v0, p0, Lׅ/et;->О:Lׅ/zk;

    .line 42
    .line 43
    iget-object v3, p0, Lׅ/cw;->P:Landroid/graphics/Paint;

    .line 44
    .line 45
    invoke-virtual {v0, p1, v3}, Lׅ/zk;->А(Landroid/graphics/Canvas;Landroid/graphics/Paint;)V

    .line 46
    .line 47
    .line 48
    iget-object v0, p0, Lׅ/cw;->A:Lׅ/cl;

    .line 49
    .line 50
    iget-object v0, v0, Lׅ/cl;->А:[I

    .line 51
    .line 52
    const/4 v1, 0x0

    .line 53
    aget v0, v0, v1

    .line 54
    .line 55
    iget v1, p0, Lׅ/cw;->р:I

    .line 56
    .line 57
    invoke-static {v0, v1}, Lׅ/tt0;->X(II)I

    .line 58
    .line 59
    .line 60
    move-result v6

    .line 61
    const/4 v4, 0x0

    .line 62
    iget v5, p0, Lׅ/et;->o:F

    .line 63
    .line 64
    iget-object v1, p0, Lׅ/et;->О:Lׅ/zk;

    .line 65
    .line 66
    move-object v2, p1

    .line 67
    invoke-virtual/range {v1 .. v6}, Lׅ/zk;->B(Landroid/graphics/Canvas;Landroid/graphics/Paint;FFI)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v2}, Landroid/graphics/Canvas;->restore()V

    .line 71
    .line 72
    .line 73
    :cond_1
    :goto_0
    return-void
.end method

.method public final getIntrinsicHeight()I
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/et;->О:Lׅ/zk;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/zk;->A()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final getIntrinsicWidth()I
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/et;->О:Lׅ/zk;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/zk;->A()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final jumpToCurrentState()V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/et;->о:Lׅ/jw1;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/jw1;->B()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getLevel()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    int-to-float v0, v0

    .line 11
    const v1, 0x461c4000    # 10000.0f

    .line 12
    .line 13
    .line 14
    div-float/2addr v0, v1

    .line 15
    iput v0, p0, Lׅ/et;->o:F

    .line 16
    .line 17
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final onLevelChange(I)Z
    .locals 10

    .line 1
    iget-boolean v0, p0, Lׅ/et;->C:Z

    .line 2
    .line 3
    const v1, 0x461c4000    # 10000.0f

    .line 4
    .line 5
    .line 6
    iget-object v2, p0, Lׅ/et;->о:Lׅ/jw1;

    .line 7
    .line 8
    const/4 v3, 0x1

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {v2}, Lׅ/jw1;->B()V

    .line 12
    .line 13
    .line 14
    int-to-float p1, p1

    .line 15
    div-float/2addr p1, v1

    .line 16
    iput p1, p0, Lׅ/et;->o:F

    .line 17
    .line 18
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 19
    .line 20
    .line 21
    return v3

    .line 22
    :cond_0
    iget v0, p0, Lׅ/et;->o:F

    .line 23
    .line 24
    mul-float v0, v0, v1

    .line 25
    .line 26
    iput v0, v2, Lׅ/jw1;->B:F

    .line 27
    .line 28
    iput-boolean v3, v2, Lׅ/jw1;->А:Z

    .line 29
    .line 30
    int-to-float p1, p1

    .line 31
    iget-boolean v0, v2, Lׅ/jw1;->Х:Z

    .line 32
    .line 33
    if-eqz v0, :cond_1

    .line 34
    .line 35
    iput p1, v2, Lׅ/jw1;->K:F

    .line 36
    .line 37
    return v3

    .line 38
    :cond_1
    iget-object v0, v2, Lׅ/jw1;->К:Lׅ/kw1;

    .line 39
    .line 40
    if-nez v0, :cond_2

    .line 41
    .line 42
    new-instance v0, Lׅ/kw1;

    .line 43
    .line 44
    invoke-direct {v0, p1}, Lׅ/kw1;-><init>(F)V

    .line 45
    .line 46
    .line 47
    iput-object v0, v2, Lׅ/jw1;->К:Lׅ/kw1;

    .line 48
    .line 49
    :cond_2
    iget-object v0, v2, Lׅ/jw1;->К:Lׅ/kw1;

    .line 50
    .line 51
    float-to-double v4, p1

    .line 52
    iput-wide v4, v0, Lׅ/kw1;->y:D

    .line 53
    .line 54
    double-to-float p1, v4

    .line 55
    float-to-double v4, p1

    .line 56
    const p1, 0x7f7fffff    # Float.MAX_VALUE

    .line 57
    .line 58
    .line 59
    float-to-double v6, p1

    .line 60
    cmpl-double v8, v4, v6

    .line 61
    .line 62
    if-gtz v8, :cond_b

    .line 63
    .line 64
    const v6, -0x800001

    .line 65
    .line 66
    .line 67
    float-to-double v7, v6

    .line 68
    cmpg-double v9, v4, v7

    .line 69
    .line 70
    if-ltz v9, :cond_a

    .line 71
    .line 72
    iget v4, v2, Lׅ/jw1;->x:F

    .line 73
    .line 74
    const/high16 v5, 0x3f400000    # 0.75f

    .line 75
    .line 76
    mul-float v4, v4, v5

    .line 77
    .line 78
    float-to-double v4, v4

    .line 79
    invoke-static {v4, v5}, Ljava/lang/Math;->abs(D)D

    .line 80
    .line 81
    .line 82
    move-result-wide v4

    .line 83
    iput-wide v4, v0, Lׅ/kw1;->A:D

    .line 84
    .line 85
    const-wide v7, 0x404f400000000000L    # 62.5

    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    mul-double v4, v4, v7

    .line 91
    .line 92
    iput-wide v4, v0, Lׅ/kw1;->х:D

    .line 93
    .line 94
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 99
    .line 100
    .line 101
    move-result-object v4

    .line 102
    if-ne v0, v4, :cond_9

    .line 103
    .line 104
    iget-boolean v0, v2, Lׅ/jw1;->Х:Z

    .line 105
    .line 106
    if-nez v0, :cond_8

    .line 107
    .line 108
    if-nez v0, :cond_8

    .line 109
    .line 110
    iput-boolean v3, v2, Lׅ/jw1;->Х:Z

    .line 111
    .line 112
    iget-boolean v0, v2, Lׅ/jw1;->А:Z

    .line 113
    .line 114
    if-nez v0, :cond_3

    .line 115
    .line 116
    iget-object v0, v2, Lׅ/jw1;->х:Lׅ/dt;

    .line 117
    .line 118
    iget-object v4, v2, Lׅ/jw1;->A:Lׅ/et;

    .line 119
    .line 120
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 121
    .line 122
    .line 123
    iget v0, v4, Lׅ/et;->o:F

    .line 124
    .line 125
    mul-float v0, v0, v1

    .line 126
    .line 127
    iput v0, v2, Lׅ/jw1;->B:F

    .line 128
    .line 129
    :cond_3
    iget v0, v2, Lׅ/jw1;->B:F

    .line 130
    .line 131
    cmpl-float p1, v0, p1

    .line 132
    .line 133
    if-gtz p1, :cond_7

    .line 134
    .line 135
    cmpg-float p1, v0, v6

    .line 136
    .line 137
    if-ltz p1, :cond_7

    .line 138
    .line 139
    sget-object p1, Lׅ/q5;->Х:Ljava/lang/ThreadLocal;

    .line 140
    .line 141
    invoke-virtual {p1}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    if-nez v0, :cond_4

    .line 146
    .line 147
    new-instance v0, Lׅ/q5;

    .line 148
    .line 149
    invoke-direct {v0}, Lׅ/q5;-><init>()V

    .line 150
    .line 151
    .line 152
    invoke-virtual {p1, v0}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    .line 153
    .line 154
    .line 155
    :cond_4
    invoke-virtual {p1}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    move-result-object p1

    .line 159
    check-cast p1, Lׅ/q5;

    .line 160
    .line 161
    iget-object v0, p1, Lׅ/q5;->B:Ljava/util/ArrayList;

    .line 162
    .line 163
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 164
    .line 165
    .line 166
    move-result v1

    .line 167
    if-nez v1, :cond_6

    .line 168
    .line 169
    iget-object v1, p1, Lׅ/q5;->A:Lׅ/ls0;

    .line 170
    .line 171
    if-nez v1, :cond_5

    .line 172
    .line 173
    new-instance v1, Lׅ/ls0;

    .line 174
    .line 175
    iget-object v4, p1, Lׅ/q5;->А:Lׅ/z4;

    .line 176
    .line 177
    invoke-direct {v1, v4}, Lׅ/ls0;-><init>(Lׅ/z4;)V

    .line 178
    .line 179
    .line 180
    iput-object v1, p1, Lׅ/q5;->A:Lׅ/ls0;

    .line 181
    .line 182
    :cond_5
    iget-object p1, p1, Lׅ/q5;->A:Lׅ/ls0;

    .line 183
    .line 184
    iget-object v1, p1, Lׅ/ls0;->X:Ljava/lang/Object;

    .line 185
    .line 186
    check-cast v1, Landroid/view/Choreographer;

    .line 187
    .line 188
    iget-object p1, p1, Lׅ/ls0;->x:Ljava/lang/Object;

    .line 189
    .line 190
    check-cast p1, Lׅ/p5;

    .line 191
    .line 192
    invoke-virtual {v1, p1}, Landroid/view/Choreographer;->postFrameCallback(Landroid/view/Choreographer$FrameCallback;)V

    .line 193
    .line 194
    .line 195
    :cond_6
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 196
    .line 197
    .line 198
    move-result p1

    .line 199
    if-nez p1, :cond_8

    .line 200
    .line 201
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 202
    .line 203
    .line 204
    return v3

    .line 205
    :cond_7
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 206
    .line 207
    const-string v0, "Starting value need to be in between min value and max value"

    .line 208
    .line 209
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 210
    .line 211
    .line 212
    throw p1

    .line 213
    :cond_8
    return v3

    .line 214
    :cond_9
    new-instance p1, Landroid/util/AndroidRuntimeException;

    .line 215
    .line 216
    const-string v0, "Animations may only be started on the main thread"

    .line 217
    .line 218
    invoke-direct {p1, v0}, Landroid/util/AndroidRuntimeException;-><init>(Ljava/lang/String;)V

    .line 219
    .line 220
    .line 221
    throw p1

    .line 222
    :cond_a
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 223
    .line 224
    const-string v0, "Final position of the spring cannot be less than the min value."

    .line 225
    .line 226
    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 227
    .line 228
    .line 229
    throw p1

    .line 230
    :cond_b
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 231
    .line 232
    const-string v0, "Final position of the spring cannot be greater than the max value."

    .line 233
    .line 234
    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 235
    .line 236
    .line 237
    throw p1
.end method
