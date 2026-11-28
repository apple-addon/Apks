.class public final LY0/e;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final y:LY0/i;


# instance fields
.field public final a:LY0/h;

.field public b:LO1/c;

.field public c:LO1/n;

.field public d:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "-",
            "LX0/e;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final e:LY0/b;

.field public f:Landroid/graphics/Outline;

.field public g:Z

.field public h:J

.field public i:J

.field public j:F

.field public k:LV0/U;

.field public l:LV0/k;

.field public m:LV0/k;

.field public n:Z

.field public o:LX0/a;

.field public p:LV0/i;

.field public q:I

.field public final r:LY0/a;

.field public s:Z

.field public t:J

.field public u:J

.field public v:J

.field public w:Z

.field public x:Landroid/graphics/RectF;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget-object v0, Landroid/os/Build;->FINGERPRINT:Ljava/lang/String;

    .line 2
    .line 3
    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "toLowerCase(...)"

    .line 10
    .line 11
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string v1, "robolectric"

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    sget-object v0, LY0/j;->a:LY0/j;

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    sget-object v0, LY0/k;->a:LY0/k;

    .line 26
    .line 27
    :goto_0
    sput-object v0, LY0/e;->y:LY0/i;

    .line 28
    .line 29
    return-void
.end method

.method public constructor <init>(LY0/h;)V
    .locals 5

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LY0/e;->a:LY0/h;

    .line 5
    .line 6
    sget-object v0, LX0/d;->a:LO1/d;

    .line 7
    .line 8
    iput-object v0, p0, LY0/e;->b:LO1/c;

    .line 9
    .line 10
    sget-object v0, LO1/n;->Ltr:LO1/n;

    .line 11
    .line 12
    iput-object v0, p0, LY0/e;->c:LO1/n;

    .line 13
    .line 14
    sget-object v0, LY0/c;->a:LY0/c;

    .line 15
    .line 16
    iput-object v0, p0, LY0/e;->d:Loi/l;

    .line 17
    .line 18
    new-instance v0, LY0/b;

    .line 19
    .line 20
    const/4 v1, 0x0

    .line 21
    invoke-direct {v0, p0, v1}, LY0/b;-><init>(Ljava/lang/Object;I)V

    .line 22
    .line 23
    .line 24
    iput-object v0, p0, LY0/e;->e:LY0/b;

    .line 25
    .line 26
    const/4 v0, 0x1

    .line 27
    iput-boolean v0, p0, LY0/e;->g:Z

    .line 28
    .line 29
    const-wide/16 v0, 0x0

    .line 30
    .line 31
    iput-wide v0, p0, LY0/e;->h:J

    .line 32
    .line 33
    const-wide v2, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    iput-wide v2, p0, LY0/e;->i:J

    .line 39
    .line 40
    new-instance v4, LY0/a;

    .line 41
    .line 42
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 43
    .line 44
    .line 45
    iput-object v4, p0, LY0/e;->r:LY0/a;

    .line 46
    .line 47
    const/4 v4, 0x0

    .line 48
    invoke-virtual {p1, v4}, LY0/h;->d(Z)V

    .line 49
    .line 50
    .line 51
    iput-wide v0, p0, LY0/e;->t:J

    .line 52
    .line 53
    iput-wide v0, p0, LY0/e;->u:J

    .line 54
    .line 55
    iput-wide v2, p0, LY0/e;->v:J

    .line 56
    .line 57
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-boolean v1, v0, LY0/e;->g:Z

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-eqz v1, :cond_8

    .line 7
    .line 8
    iget-boolean v1, v0, LY0/e;->w:Z

    .line 9
    .line 10
    iget-object v3, v0, LY0/e;->a:LY0/h;

    .line 11
    .line 12
    if-nez v1, :cond_1

    .line 13
    .line 14
    iget v4, v3, LY0/h;->n:F

    .line 15
    .line 16
    const/4 v5, 0x0

    .line 17
    cmpl-float v4, v4, v5

    .line 18
    .line 19
    if-lez v4, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-virtual {v3, v2}, LY0/h;->d(Z)V

    .line 23
    .line 24
    .line 25
    const/4 v1, 0x0

    .line 26
    const-wide/16 v4, 0x0

    .line 27
    .line 28
    invoke-virtual {v3, v1, v4, v5}, LY0/h;->e(Landroid/graphics/Outline;J)V

    .line 29
    .line 30
    .line 31
    goto/16 :goto_2

    .line 32
    .line 33
    :cond_1
    :goto_0
    iget-object v4, v0, LY0/e;->l:LV0/k;

    .line 34
    .line 35
    const-wide v5, 0xffffffffL

    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    const/16 v7, 0x20

    .line 41
    .line 42
    if-eqz v4, :cond_5

    .line 43
    .line 44
    iget-object v1, v0, LY0/e;->x:Landroid/graphics/RectF;

    .line 45
    .line 46
    if-nez v1, :cond_2

    .line 47
    .line 48
    new-instance v1, Landroid/graphics/RectF;

    .line 49
    .line 50
    invoke-direct {v1}, Landroid/graphics/RectF;-><init>()V

    .line 51
    .line 52
    .line 53
    iput-object v1, v0, LY0/e;->x:Landroid/graphics/RectF;

    .line 54
    .line 55
    :cond_2
    iget-object v8, v4, LV0/k;->a:Landroid/graphics/Path;

    .line 56
    .line 57
    invoke-virtual {v8, v1, v2}, Landroid/graphics/Path;->computeBounds(Landroid/graphics/RectF;Z)V

    .line 58
    .line 59
    .line 60
    iget-object v9, v0, LY0/e;->f:Landroid/graphics/Outline;

    .line 61
    .line 62
    if-nez v9, :cond_3

    .line 63
    .line 64
    new-instance v9, Landroid/graphics/Outline;

    .line 65
    .line 66
    invoke-direct {v9}, Landroid/graphics/Outline;-><init>()V

    .line 67
    .line 68
    .line 69
    iput-object v9, v0, LY0/e;->f:Landroid/graphics/Outline;

    .line 70
    .line 71
    :cond_3
    invoke-virtual {v9, v8}, Landroid/graphics/Outline;->setPath(Landroid/graphics/Path;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v9}, Landroid/graphics/Outline;->canClip()Z

    .line 75
    .line 76
    .line 77
    move-result v8

    .line 78
    xor-int/lit8 v8, v8, 0x1

    .line 79
    .line 80
    iput-boolean v8, v0, LY0/e;->n:Z

    .line 81
    .line 82
    iput-object v4, v0, LY0/e;->l:LV0/k;

    .line 83
    .line 84
    iget v4, v3, LY0/h;->h:F

    .line 85
    .line 86
    invoke-virtual {v9, v4}, Landroid/graphics/Outline;->setAlpha(F)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {v1}, Landroid/graphics/RectF;->width()F

    .line 90
    .line 91
    .line 92
    move-result v4

    .line 93
    invoke-static {v4}, Ljava/lang/Math;->round(F)I

    .line 94
    .line 95
    .line 96
    move-result v4

    .line 97
    invoke-virtual {v1}, Landroid/graphics/RectF;->height()F

    .line 98
    .line 99
    .line 100
    move-result v1

    .line 101
    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    .line 102
    .line 103
    .line 104
    move-result v1

    .line 105
    int-to-long v10, v4

    .line 106
    shl-long v7, v10, v7

    .line 107
    .line 108
    int-to-long v10, v1

    .line 109
    and-long v4, v10, v5

    .line 110
    .line 111
    or-long/2addr v4, v7

    .line 112
    invoke-virtual {v3, v9, v4, v5}, LY0/h;->e(Landroid/graphics/Outline;J)V

    .line 113
    .line 114
    .line 115
    iget-boolean v1, v0, LY0/e;->n:Z

    .line 116
    .line 117
    if-eqz v1, :cond_4

    .line 118
    .line 119
    iget-boolean v1, v0, LY0/e;->w:Z

    .line 120
    .line 121
    if-eqz v1, :cond_4

    .line 122
    .line 123
    invoke-virtual {v3, v2}, LY0/h;->d(Z)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {v3}, LY0/h;->c()V

    .line 127
    .line 128
    .line 129
    goto/16 :goto_2

    .line 130
    .line 131
    :cond_4
    iget-boolean v1, v0, LY0/e;->w:Z

    .line 132
    .line 133
    invoke-virtual {v3, v1}, LY0/h;->d(Z)V

    .line 134
    .line 135
    .line 136
    goto :goto_2

    .line 137
    :cond_5
    invoke-virtual {v3, v1}, LY0/h;->d(Z)V

    .line 138
    .line 139
    .line 140
    iget-object v1, v0, LY0/e;->f:Landroid/graphics/Outline;

    .line 141
    .line 142
    if-nez v1, :cond_6

    .line 143
    .line 144
    new-instance v1, Landroid/graphics/Outline;

    .line 145
    .line 146
    invoke-direct {v1}, Landroid/graphics/Outline;-><init>()V

    .line 147
    .line 148
    .line 149
    iput-object v1, v0, LY0/e;->f:Landroid/graphics/Outline;

    .line 150
    .line 151
    :cond_6
    move-object v8, v1

    .line 152
    iget-wide v9, v0, LY0/e;->u:J

    .line 153
    .line 154
    invoke-static {v9, v10}, LO1/m;->c(J)J

    .line 155
    .line 156
    .line 157
    move-result-wide v9

    .line 158
    iget-wide v11, v0, LY0/e;->h:J

    .line 159
    .line 160
    iget-wide v13, v0, LY0/e;->i:J

    .line 161
    .line 162
    const-wide v15, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    cmp-long v1, v13, v15

    .line 168
    .line 169
    if-nez v1, :cond_7

    .line 170
    .line 171
    move-wide v14, v9

    .line 172
    goto :goto_1

    .line 173
    :cond_7
    move-wide v14, v13

    .line 174
    :goto_1
    shr-long v9, v11, v7

    .line 175
    .line 176
    long-to-int v1, v9

    .line 177
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 178
    .line 179
    .line 180
    move-result v4

    .line 181
    invoke-static {v4}, Ljava/lang/Math;->round(F)I

    .line 182
    .line 183
    .line 184
    move-result v9

    .line 185
    and-long v10, v11, v5

    .line 186
    .line 187
    long-to-int v4, v10

    .line 188
    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 189
    .line 190
    .line 191
    move-result v10

    .line 192
    invoke-static {v10}, Ljava/lang/Math;->round(F)I

    .line 193
    .line 194
    .line 195
    move-result v10

    .line 196
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 197
    .line 198
    .line 199
    move-result v1

    .line 200
    shr-long v11, v14, v7

    .line 201
    .line 202
    long-to-int v7, v11

    .line 203
    invoke-static {v7}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 204
    .line 205
    .line 206
    move-result v7

    .line 207
    add-float/2addr v7, v1

    .line 208
    invoke-static {v7}, Ljava/lang/Math;->round(F)I

    .line 209
    .line 210
    .line 211
    move-result v11

    .line 212
    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 213
    .line 214
    .line 215
    move-result v1

    .line 216
    and-long v4, v14, v5

    .line 217
    .line 218
    long-to-int v4, v4

    .line 219
    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 220
    .line 221
    .line 222
    move-result v4

    .line 223
    add-float/2addr v4, v1

    .line 224
    invoke-static {v4}, Ljava/lang/Math;->round(F)I

    .line 225
    .line 226
    .line 227
    move-result v12

    .line 228
    iget v13, v0, LY0/e;->j:F

    .line 229
    .line 230
    invoke-virtual/range {v8 .. v13}, Landroid/graphics/Outline;->setRoundRect(IIIIF)V

    .line 231
    .line 232
    .line 233
    iget v1, v3, LY0/h;->h:F

    .line 234
    .line 235
    invoke-virtual {v8, v1}, Landroid/graphics/Outline;->setAlpha(F)V

    .line 236
    .line 237
    .line 238
    invoke-static {v14, v15}, LO1/m;->a(J)J

    .line 239
    .line 240
    .line 241
    move-result-wide v4

    .line 242
    invoke-virtual {v3, v8, v4, v5}, LY0/h;->e(Landroid/graphics/Outline;J)V

    .line 243
    .line 244
    .line 245
    :cond_8
    :goto_2
    iput-boolean v2, v0, LY0/e;->g:Z

    .line 246
    .line 247
    return-void
.end method

.method public final b()V
    .locals 15

    .line 1
    iget-boolean v0, p0, LY0/e;->s:Z

    .line 2
    .line 3
    if-eqz v0, :cond_6

    .line 4
    .line 5
    iget v0, p0, LY0/e;->q:I

    .line 6
    .line 7
    if-nez v0, :cond_6

    .line 8
    .line 9
    iget-object v0, p0, LY0/e;->r:LY0/a;

    .line 10
    .line 11
    iget-object v1, v0, LY0/a;->a:LY0/e;

    .line 12
    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    invoke-virtual {v1}, LY0/e;->f()V

    .line 16
    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    iput-object v1, v0, LY0/a;->a:LY0/e;

    .line 20
    .line 21
    :cond_0
    iget-object v0, v0, LY0/a;->c:LF/L;

    .line 22
    .line 23
    if-eqz v0, :cond_5

    .line 24
    .line 25
    iget-object v1, v0, LF/X;->b:[Ljava/lang/Object;

    .line 26
    .line 27
    iget-object v2, v0, LF/X;->a:[J

    .line 28
    .line 29
    array-length v3, v2

    .line 30
    add-int/lit8 v3, v3, -0x2

    .line 31
    .line 32
    if-ltz v3, :cond_4

    .line 33
    .line 34
    const/4 v4, 0x0

    .line 35
    move v5, v4

    .line 36
    :goto_0
    aget-wide v6, v2, v5

    .line 37
    .line 38
    not-long v8, v6

    .line 39
    const/4 v10, 0x7

    .line 40
    shl-long/2addr v8, v10

    .line 41
    and-long/2addr v8, v6

    .line 42
    const-wide v10, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    and-long/2addr v8, v10

    .line 48
    cmp-long v8, v8, v10

    .line 49
    .line 50
    if-eqz v8, :cond_3

    .line 51
    .line 52
    sub-int v8, v5, v3

    .line 53
    .line 54
    not-int v8, v8

    .line 55
    ushr-int/lit8 v8, v8, 0x1f

    .line 56
    .line 57
    const/16 v9, 0x8

    .line 58
    .line 59
    rsub-int/lit8 v8, v8, 0x8

    .line 60
    .line 61
    move v10, v4

    .line 62
    :goto_1
    if-ge v10, v8, :cond_2

    .line 63
    .line 64
    const-wide/16 v11, 0xff

    .line 65
    .line 66
    and-long/2addr v11, v6

    .line 67
    const-wide/16 v13, 0x80

    .line 68
    .line 69
    cmp-long v11, v11, v13

    .line 70
    .line 71
    if-gez v11, :cond_1

    .line 72
    .line 73
    shl-int/lit8 v11, v5, 0x3

    .line 74
    .line 75
    add-int/2addr v11, v10

    .line 76
    aget-object v11, v1, v11

    .line 77
    .line 78
    check-cast v11, LY0/e;

    .line 79
    .line 80
    invoke-virtual {v11}, LY0/e;->f()V

    .line 81
    .line 82
    .line 83
    :cond_1
    shr-long/2addr v6, v9

    .line 84
    add-int/lit8 v10, v10, 0x1

    .line 85
    .line 86
    goto :goto_1

    .line 87
    :cond_2
    if-ne v8, v9, :cond_4

    .line 88
    .line 89
    :cond_3
    if-eq v5, v3, :cond_4

    .line 90
    .line 91
    add-int/lit8 v5, v5, 0x1

    .line 92
    .line 93
    goto :goto_0

    .line 94
    :cond_4
    invoke-virtual {v0}, LF/L;->e()V

    .line 95
    .line 96
    .line 97
    :cond_5
    iget-object p0, p0, LY0/e;->a:LY0/h;

    .line 98
    .line 99
    invoke-virtual {p0}, LY0/h;->c()V

    .line 100
    .line 101
    .line 102
    :cond_6
    return-void
.end method

.method public final c(LV0/x;LY0/e;)V
    .locals 21

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v3, p2

    .line 6
    .line 7
    iget-boolean v0, v1, LY0/e;->s:Z

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    goto/16 :goto_a

    .line 12
    .line 13
    :cond_0
    invoke-virtual {v1}, LY0/e;->a()V

    .line 14
    .line 15
    .line 16
    iget-object v4, v1, LY0/e;->a:LY0/h;

    .line 17
    .line 18
    iget-object v5, v4, LY0/h;->c:Landroid/graphics/RenderNode;

    .line 19
    .line 20
    invoke-virtual {v5}, Landroid/graphics/RenderNode;->hasDisplayList()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-nez v0, :cond_1

    .line 25
    .line 26
    :try_start_0
    iget-object v0, v1, LY0/e;->b:LO1/c;

    .line 27
    .line 28
    iget-object v6, v1, LY0/e;->c:LO1/n;

    .line 29
    .line 30
    iget-object v7, v1, LY0/e;->e:LY0/b;

    .line 31
    .line 32
    iget-object v8, v4, LY0/h;->b:LX0/a;

    .line 33
    .line 34
    iget-object v9, v4, LY0/h;->c:Landroid/graphics/RenderNode;

    .line 35
    .line 36
    invoke-virtual {v9}, Landroid/graphics/RenderNode;->beginRecording()Landroid/graphics/RecordingCanvas;

    .line 37
    .line 38
    .line 39
    move-result-object v10
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 40
    :try_start_1
    iget-object v11, v4, LY0/h;->a:Llh/f;

    .line 41
    .line 42
    iget-object v12, v11, Llh/f;->a:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast v12, LV0/b;

    .line 45
    .line 46
    iget-object v13, v12, LV0/b;->a:Landroid/graphics/Canvas;

    .line 47
    .line 48
    iput-object v10, v12, LV0/b;->a:Landroid/graphics/Canvas;

    .line 49
    .line 50
    iget-object v10, v8, LX0/a;->b:LX0/a$b;

    .line 51
    .line 52
    invoke-virtual {v10, v0}, LX0/a$b;->f(LO1/c;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v10, v6}, LX0/a$b;->g(LO1/n;)V

    .line 56
    .line 57
    .line 58
    iput-object v1, v10, LX0/a$b;->b:LY0/e;

    .line 59
    .line 60
    iget-wide v14, v4, LY0/h;->d:J

    .line 61
    .line 62
    invoke-virtual {v10, v14, v15}, LX0/a$b;->h(J)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v10, v12}, LX0/a$b;->e(LV0/x;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v7, v8}, LY0/b;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    iget-object v0, v11, Llh/f;->a:Ljava/lang/Object;

    .line 72
    .line 73
    check-cast v0, LV0/b;

    .line 74
    .line 75
    iput-object v13, v0, LV0/b;->a:Landroid/graphics/Canvas;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 76
    .line 77
    :try_start_2
    invoke-virtual {v9}, Landroid/graphics/RenderNode;->endRecording()V

    .line 78
    .line 79
    .line 80
    goto :goto_0

    .line 81
    :catchall_0
    move-exception v0

    .line 82
    invoke-virtual {v9}, Landroid/graphics/RenderNode;->endRecording()V

    .line 83
    .line 84
    .line 85
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 86
    :catchall_1
    :cond_1
    :goto_0
    iget v0, v4, LY0/h;->n:F

    .line 87
    .line 88
    const/4 v6, 0x0

    .line 89
    cmpl-float v0, v0, v6

    .line 90
    .line 91
    if-lez v0, :cond_2

    .line 92
    .line 93
    const/4 v0, 0x1

    .line 94
    goto :goto_1

    .line 95
    :cond_2
    const/4 v0, 0x0

    .line 96
    :goto_1
    if-eqz v0, :cond_3

    .line 97
    .line 98
    invoke-interface {v2}, LV0/x;->i()V

    .line 99
    .line 100
    .line 101
    :cond_3
    invoke-static {v2}, LV0/c;->b(LV0/x;)Landroid/graphics/Canvas;

    .line 102
    .line 103
    .line 104
    move-result-object v8

    .line 105
    invoke-virtual {v8}, Landroid/graphics/Canvas;->isHardwareAccelerated()Z

    .line 106
    .line 107
    .line 108
    move-result v14

    .line 109
    if-nez v14, :cond_8

    .line 110
    .line 111
    iget-wide v9, v1, LY0/e;->t:J

    .line 112
    .line 113
    const/16 v11, 0x20

    .line 114
    .line 115
    shr-long v12, v9, v11

    .line 116
    .line 117
    long-to-int v12, v12

    .line 118
    int-to-float v12, v12

    .line 119
    const-wide v16, 0xffffffffL

    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    and-long v9, v9, v16

    .line 125
    .line 126
    long-to-int v9, v9

    .line 127
    int-to-float v10, v9

    .line 128
    move-object v9, v8

    .line 129
    iget-wide v7, v1, LY0/e;->u:J

    .line 130
    .line 131
    move-wide/from16 v19, v7

    .line 132
    .line 133
    shr-long v6, v19, v11

    .line 134
    .line 135
    long-to-int v6, v6

    .line 136
    int-to-float v6, v6

    .line 137
    add-float v11, v12, v6

    .line 138
    .line 139
    and-long v6, v19, v16

    .line 140
    .line 141
    long-to-int v6, v6

    .line 142
    int-to-float v6, v6

    .line 143
    add-float/2addr v6, v10

    .line 144
    iget v7, v4, LY0/h;->h:F

    .line 145
    .line 146
    iget v8, v4, LY0/h;->i:I

    .line 147
    .line 148
    const/high16 v13, 0x3f800000    # 1.0f

    .line 149
    .line 150
    cmpg-float v13, v7, v13

    .line 151
    .line 152
    if-ltz v13, :cond_5

    .line 153
    .line 154
    const/4 v13, 0x3

    .line 155
    if-ne v8, v13, :cond_5

    .line 156
    .line 157
    iget v13, v4, LY0/h;->y:I

    .line 158
    .line 159
    const/4 v15, 0x1

    .line 160
    if-ne v13, v15, :cond_4

    .line 161
    .line 162
    goto :goto_2

    .line 163
    :cond_4
    invoke-virtual {v9}, Landroid/graphics/Canvas;->save()I

    .line 164
    .line 165
    .line 166
    move-object v8, v9

    .line 167
    move v9, v12

    .line 168
    goto :goto_3

    .line 169
    :cond_5
    :goto_2
    iget-object v13, v1, LY0/e;->p:LV0/i;

    .line 170
    .line 171
    if-nez v13, :cond_6

    .line 172
    .line 173
    invoke-static {}, LV0/j;->a()LV0/i;

    .line 174
    .line 175
    .line 176
    move-result-object v13

    .line 177
    iput-object v13, v1, LY0/e;->p:LV0/i;

    .line 178
    .line 179
    :cond_6
    invoke-virtual {v13, v7}, LV0/i;->r(F)V

    .line 180
    .line 181
    .line 182
    invoke-virtual {v13, v8}, LV0/i;->e(I)V

    .line 183
    .line 184
    .line 185
    const/4 v7, 0x0

    .line 186
    invoke-virtual {v13, v7}, LV0/i;->l(LV0/z;)V

    .line 187
    .line 188
    .line 189
    iget-object v13, v13, LV0/i;->a:Landroid/graphics/Paint;

    .line 190
    .line 191
    move-object v8, v9

    .line 192
    move v9, v12

    .line 193
    move v12, v6

    .line 194
    invoke-virtual/range {v8 .. v13}, Landroid/graphics/Canvas;->saveLayer(FFFFLandroid/graphics/Paint;)I

    .line 195
    .line 196
    .line 197
    :goto_3
    invoke-virtual {v8, v9, v10}, Landroid/graphics/Canvas;->translate(FF)V

    .line 198
    .line 199
    .line 200
    iget-object v6, v4, LY0/h;->f:Landroid/graphics/Matrix;

    .line 201
    .line 202
    if-nez v6, :cond_7

    .line 203
    .line 204
    new-instance v6, Landroid/graphics/Matrix;

    .line 205
    .line 206
    invoke-direct {v6}, Landroid/graphics/Matrix;-><init>()V

    .line 207
    .line 208
    .line 209
    iput-object v6, v4, LY0/h;->f:Landroid/graphics/Matrix;

    .line 210
    .line 211
    :cond_7
    invoke-virtual {v5, v6}, Landroid/graphics/RenderNode;->getMatrix(Landroid/graphics/Matrix;)V

    .line 212
    .line 213
    .line 214
    invoke-virtual {v8, v6}, Landroid/graphics/Canvas;->concat(Landroid/graphics/Matrix;)V

    .line 215
    .line 216
    .line 217
    :cond_8
    if-nez v14, :cond_9

    .line 218
    .line 219
    iget-boolean v4, v1, LY0/e;->w:Z

    .line 220
    .line 221
    if-eqz v4, :cond_9

    .line 222
    .line 223
    const/4 v15, 0x1

    .line 224
    goto :goto_4

    .line 225
    :cond_9
    const/4 v15, 0x0

    .line 226
    :goto_4
    if-eqz v15, :cond_e

    .line 227
    .line 228
    invoke-interface {v2}, LV0/x;->save()V

    .line 229
    .line 230
    .line 231
    invoke-virtual {v1}, LY0/e;->e()LV0/U;

    .line 232
    .line 233
    .line 234
    move-result-object v4

    .line 235
    instance-of v6, v4, LV0/U$b;

    .line 236
    .line 237
    if-eqz v6, :cond_a

    .line 238
    .line 239
    check-cast v4, LV0/U$b;

    .line 240
    .line 241
    iget-object v4, v4, LV0/U$b;->a:LU0/d;

    .line 242
    .line 243
    invoke-interface {v2, v4}, LV0/x;->r(LU0/d;)V

    .line 244
    .line 245
    .line 246
    goto :goto_6

    .line 247
    :cond_a
    instance-of v6, v4, LV0/U$c;

    .line 248
    .line 249
    if-eqz v6, :cond_c

    .line 250
    .line 251
    iget-object v6, v1, LY0/e;->m:LV0/k;

    .line 252
    .line 253
    if-eqz v6, :cond_b

    .line 254
    .line 255
    invoke-virtual {v6}, LV0/k;->t()V

    .line 256
    .line 257
    .line 258
    goto :goto_5

    .line 259
    :cond_b
    invoke-static {}, LV0/m;->a()LV0/k;

    .line 260
    .line 261
    .line 262
    move-result-object v6

    .line 263
    iput-object v6, v1, LY0/e;->m:LV0/k;

    .line 264
    .line 265
    :goto_5
    check-cast v4, LV0/U$c;

    .line 266
    .line 267
    iget-object v4, v4, LV0/U$c;->a:LU0/e;

    .line 268
    .line 269
    invoke-static {v6, v4}, LV0/X;->F(LV0/X;LU0/e;)V

    .line 270
    .line 271
    .line 272
    const/4 v7, 0x1

    .line 273
    invoke-interface {v2, v6, v7}, LV0/x;->j(LV0/X;I)V

    .line 274
    .line 275
    .line 276
    goto :goto_6

    .line 277
    :cond_c
    const/4 v7, 0x1

    .line 278
    instance-of v6, v4, LV0/U$a;

    .line 279
    .line 280
    if-eqz v6, :cond_d

    .line 281
    .line 282
    check-cast v4, LV0/U$a;

    .line 283
    .line 284
    iget-object v4, v4, LV0/U$a;->a:LV0/k;

    .line 285
    .line 286
    invoke-interface {v2, v4, v7}, LV0/x;->j(LV0/X;I)V

    .line 287
    .line 288
    .line 289
    goto :goto_6

    .line 290
    :cond_d
    new-instance v0, Lai/n;

    .line 291
    .line 292
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 293
    .line 294
    .line 295
    throw v0

    .line 296
    :cond_e
    :goto_6
    if-eqz v3, :cond_14

    .line 297
    .line 298
    iget-object v3, v3, LY0/e;->r:LY0/a;

    .line 299
    .line 300
    iget-boolean v4, v3, LY0/a;->e:Z

    .line 301
    .line 302
    if-nez v4, :cond_f

    .line 303
    .line 304
    const-string v4, "Only add dependencies during a tracking"

    .line 305
    .line 306
    invoke-static {v4}, LV0/Q;->a(Ljava/lang/String;)V

    .line 307
    .line 308
    .line 309
    :cond_f
    iget-object v4, v3, LY0/a;->c:LF/L;

    .line 310
    .line 311
    if-eqz v4, :cond_10

    .line 312
    .line 313
    invoke-virtual {v4, v1}, LF/L;->d(Ljava/lang/Object;)Z

    .line 314
    .line 315
    .line 316
    goto :goto_7

    .line 317
    :cond_10
    iget-object v4, v3, LY0/a;->a:LY0/e;

    .line 318
    .line 319
    if-eqz v4, :cond_11

    .line 320
    .line 321
    invoke-static {}, LF/Y;->a()LF/L;

    .line 322
    .line 323
    .line 324
    move-result-object v4

    .line 325
    iget-object v6, v3, LY0/a;->a:LY0/e;

    .line 326
    .line 327
    invoke-static {v6}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 328
    .line 329
    .line 330
    invoke-virtual {v4, v6}, LF/L;->d(Ljava/lang/Object;)Z

    .line 331
    .line 332
    .line 333
    invoke-virtual {v4, v1}, LF/L;->d(Ljava/lang/Object;)Z

    .line 334
    .line 335
    .line 336
    iput-object v4, v3, LY0/a;->c:LF/L;

    .line 337
    .line 338
    const/4 v7, 0x0

    .line 339
    iput-object v7, v3, LY0/a;->a:LY0/e;

    .line 340
    .line 341
    goto :goto_7

    .line 342
    :cond_11
    iput-object v1, v3, LY0/a;->a:LY0/e;

    .line 343
    .line 344
    :goto_7
    iget-object v4, v3, LY0/a;->d:LF/L;

    .line 345
    .line 346
    if-eqz v4, :cond_12

    .line 347
    .line 348
    invoke-virtual {v4, v1}, LF/L;->l(Ljava/lang/Object;)Z

    .line 349
    .line 350
    .line 351
    move-result v3

    .line 352
    const/16 v18, 0x1

    .line 353
    .line 354
    xor-int/lit8 v7, v3, 0x1

    .line 355
    .line 356
    goto :goto_8

    .line 357
    :cond_12
    const/16 v18, 0x1

    .line 358
    .line 359
    iget-object v4, v3, LY0/a;->b:LY0/e;

    .line 360
    .line 361
    if-eq v4, v1, :cond_13

    .line 362
    .line 363
    move/from16 v7, v18

    .line 364
    .line 365
    goto :goto_8

    .line 366
    :cond_13
    const/4 v7, 0x0

    .line 367
    iput-object v7, v3, LY0/a;->b:LY0/e;

    .line 368
    .line 369
    const/4 v7, 0x0

    .line 370
    :goto_8
    if-eqz v7, :cond_14

    .line 371
    .line 372
    iget v3, v1, LY0/e;->q:I

    .line 373
    .line 374
    add-int/lit8 v3, v3, 0x1

    .line 375
    .line 376
    iput v3, v1, LY0/e;->q:I

    .line 377
    .line 378
    :cond_14
    invoke-static {v2}, LV0/c;->b(LV0/x;)Landroid/graphics/Canvas;

    .line 379
    .line 380
    .line 381
    move-result-object v3

    .line 382
    invoke-virtual {v3}, Landroid/graphics/Canvas;->isHardwareAccelerated()Z

    .line 383
    .line 384
    .line 385
    move-result v3

    .line 386
    if-nez v3, :cond_16

    .line 387
    .line 388
    iget-object v3, v1, LY0/e;->o:LX0/a;

    .line 389
    .line 390
    if-nez v3, :cond_15

    .line 391
    .line 392
    new-instance v3, LX0/a;

    .line 393
    .line 394
    invoke-direct {v3}, LX0/a;-><init>()V

    .line 395
    .line 396
    .line 397
    iput-object v3, v1, LY0/e;->o:LX0/a;

    .line 398
    .line 399
    :cond_15
    iget-object v4, v1, LY0/e;->b:LO1/c;

    .line 400
    .line 401
    iget-object v5, v1, LY0/e;->c:LO1/n;

    .line 402
    .line 403
    iget-wide v6, v1, LY0/e;->u:J

    .line 404
    .line 405
    invoke-static {v6, v7}, LO1/m;->c(J)J

    .line 406
    .line 407
    .line 408
    move-result-wide v6

    .line 409
    iget-object v9, v3, LX0/a;->b:LX0/a$b;

    .line 410
    .line 411
    invoke-virtual {v9}, LX0/a$b;->b()LO1/c;

    .line 412
    .line 413
    .line 414
    move-result-object v10

    .line 415
    invoke-virtual {v9}, LX0/a$b;->c()LO1/n;

    .line 416
    .line 417
    .line 418
    move-result-object v11

    .line 419
    invoke-virtual {v9}, LX0/a$b;->a()LV0/x;

    .line 420
    .line 421
    .line 422
    move-result-object v12

    .line 423
    move/from16 v16, v14

    .line 424
    .line 425
    invoke-virtual {v9}, LX0/a$b;->d()J

    .line 426
    .line 427
    .line 428
    move-result-wide v13

    .line 429
    move-object/from16 v17, v8

    .line 430
    .line 431
    iget-object v8, v9, LX0/a$b;->b:LY0/e;

    .line 432
    .line 433
    invoke-virtual {v9, v4}, LX0/a$b;->f(LO1/c;)V

    .line 434
    .line 435
    .line 436
    invoke-virtual {v9, v5}, LX0/a$b;->g(LO1/n;)V

    .line 437
    .line 438
    .line 439
    invoke-virtual {v9, v2}, LX0/a$b;->e(LV0/x;)V

    .line 440
    .line 441
    .line 442
    invoke-virtual {v9, v6, v7}, LX0/a$b;->h(J)V

    .line 443
    .line 444
    .line 445
    iput-object v1, v9, LX0/a$b;->b:LY0/e;

    .line 446
    .line 447
    invoke-interface {v2}, LV0/x;->save()V

    .line 448
    .line 449
    .line 450
    :try_start_3
    invoke-virtual {v1, v3}, LY0/e;->d(LX0/e;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 451
    .line 452
    .line 453
    invoke-interface {v2}, LV0/x;->g()V

    .line 454
    .line 455
    .line 456
    invoke-virtual {v9, v10}, LX0/a$b;->f(LO1/c;)V

    .line 457
    .line 458
    .line 459
    invoke-virtual {v9, v11}, LX0/a$b;->g(LO1/n;)V

    .line 460
    .line 461
    .line 462
    invoke-virtual {v9, v12}, LX0/a$b;->e(LV0/x;)V

    .line 463
    .line 464
    .line 465
    invoke-virtual {v9, v13, v14}, LX0/a$b;->h(J)V

    .line 466
    .line 467
    .line 468
    iput-object v8, v9, LX0/a$b;->b:LY0/e;

    .line 469
    .line 470
    goto :goto_9

    .line 471
    :catchall_2
    move-exception v0

    .line 472
    invoke-interface {v2}, LV0/x;->g()V

    .line 473
    .line 474
    .line 475
    invoke-virtual {v9, v10}, LX0/a$b;->f(LO1/c;)V

    .line 476
    .line 477
    .line 478
    invoke-virtual {v9, v11}, LX0/a$b;->g(LO1/n;)V

    .line 479
    .line 480
    .line 481
    invoke-virtual {v9, v12}, LX0/a$b;->e(LV0/x;)V

    .line 482
    .line 483
    .line 484
    invoke-virtual {v9, v13, v14}, LX0/a$b;->h(J)V

    .line 485
    .line 486
    .line 487
    iput-object v8, v9, LX0/a$b;->b:LY0/e;

    .line 488
    .line 489
    throw v0

    .line 490
    :cond_16
    move-object/from16 v17, v8

    .line 491
    .line 492
    move/from16 v16, v14

    .line 493
    .line 494
    invoke-static {v2}, LV0/c;->b(LV0/x;)Landroid/graphics/Canvas;

    .line 495
    .line 496
    .line 497
    move-result-object v1

    .line 498
    invoke-virtual {v1, v5}, Landroid/graphics/Canvas;->drawRenderNode(Landroid/graphics/RenderNode;)V

    .line 499
    .line 500
    .line 501
    :goto_9
    if-eqz v15, :cond_17

    .line 502
    .line 503
    invoke-interface {v2}, LV0/x;->g()V

    .line 504
    .line 505
    .line 506
    :cond_17
    if-eqz v0, :cond_18

    .line 507
    .line 508
    invoke-interface {v2}, LV0/x;->p()V

    .line 509
    .line 510
    .line 511
    :cond_18
    if-nez v16, :cond_19

    .line 512
    .line 513
    invoke-virtual/range {v17 .. v17}, Landroid/graphics/Canvas;->restore()V

    .line 514
    .line 515
    .line 516
    :cond_19
    :goto_a
    return-void
.end method

.method public final d(LX0/e;)V
    .locals 13

    .line 1
    iget-object v0, p0, LY0/e;->r:LY0/a;

    .line 2
    .line 3
    iget-object v1, v0, LY0/a;->a:LY0/e;

    .line 4
    .line 5
    iput-object v1, v0, LY0/a;->b:LY0/e;

    .line 6
    .line 7
    iget-object v1, v0, LY0/a;->c:LF/L;

    .line 8
    .line 9
    if-eqz v1, :cond_1

    .line 10
    .line 11
    invoke-virtual {v1}, LF/X;->c()Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-eqz v2, :cond_1

    .line 16
    .line 17
    iget-object v2, v0, LY0/a;->d:LF/L;

    .line 18
    .line 19
    if-nez v2, :cond_0

    .line 20
    .line 21
    invoke-static {}, LF/Y;->a()LF/L;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    iput-object v2, v0, LY0/a;->d:LF/L;

    .line 26
    .line 27
    :cond_0
    invoke-virtual {v2, v1}, LF/L;->j(LF/X;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v1}, LF/L;->e()V

    .line 31
    .line 32
    .line 33
    :cond_1
    const/4 v1, 0x1

    .line 34
    iput-boolean v1, v0, LY0/a;->e:Z

    .line 35
    .line 36
    iget-object p0, p0, LY0/e;->d:Loi/l;

    .line 37
    .line 38
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    const/4 p0, 0x0

    .line 42
    iput-boolean p0, v0, LY0/a;->e:Z

    .line 43
    .line 44
    iget-object p1, v0, LY0/a;->b:LY0/e;

    .line 45
    .line 46
    if-eqz p1, :cond_2

    .line 47
    .line 48
    invoke-virtual {p1}, LY0/e;->f()V

    .line 49
    .line 50
    .line 51
    :cond_2
    iget-object p1, v0, LY0/a;->d:LF/L;

    .line 52
    .line 53
    if-eqz p1, :cond_7

    .line 54
    .line 55
    invoke-virtual {p1}, LF/X;->c()Z

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    if-eqz v0, :cond_7

    .line 60
    .line 61
    iget-object v0, p1, LF/X;->b:[Ljava/lang/Object;

    .line 62
    .line 63
    iget-object v1, p1, LF/X;->a:[J

    .line 64
    .line 65
    array-length v2, v1

    .line 66
    add-int/lit8 v2, v2, -0x2

    .line 67
    .line 68
    if-ltz v2, :cond_6

    .line 69
    .line 70
    move v3, p0

    .line 71
    :goto_0
    aget-wide v4, v1, v3

    .line 72
    .line 73
    not-long v6, v4

    .line 74
    const/4 v8, 0x7

    .line 75
    shl-long/2addr v6, v8

    .line 76
    and-long/2addr v6, v4

    .line 77
    const-wide v8, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    and-long/2addr v6, v8

    .line 83
    cmp-long v6, v6, v8

    .line 84
    .line 85
    if-eqz v6, :cond_5

    .line 86
    .line 87
    sub-int v6, v3, v2

    .line 88
    .line 89
    not-int v6, v6

    .line 90
    ushr-int/lit8 v6, v6, 0x1f

    .line 91
    .line 92
    const/16 v7, 0x8

    .line 93
    .line 94
    rsub-int/lit8 v6, v6, 0x8

    .line 95
    .line 96
    move v8, p0

    .line 97
    :goto_1
    if-ge v8, v6, :cond_4

    .line 98
    .line 99
    const-wide/16 v9, 0xff

    .line 100
    .line 101
    and-long/2addr v9, v4

    .line 102
    const-wide/16 v11, 0x80

    .line 103
    .line 104
    cmp-long v9, v9, v11

    .line 105
    .line 106
    if-gez v9, :cond_3

    .line 107
    .line 108
    shl-int/lit8 v9, v3, 0x3

    .line 109
    .line 110
    add-int/2addr v9, v8

    .line 111
    aget-object v9, v0, v9

    .line 112
    .line 113
    check-cast v9, LY0/e;

    .line 114
    .line 115
    invoke-virtual {v9}, LY0/e;->f()V

    .line 116
    .line 117
    .line 118
    :cond_3
    shr-long/2addr v4, v7

    .line 119
    add-int/lit8 v8, v8, 0x1

    .line 120
    .line 121
    goto :goto_1

    .line 122
    :cond_4
    if-ne v6, v7, :cond_6

    .line 123
    .line 124
    :cond_5
    if-eq v3, v2, :cond_6

    .line 125
    .line 126
    add-int/lit8 v3, v3, 0x1

    .line 127
    .line 128
    goto :goto_0

    .line 129
    :cond_6
    invoke-virtual {p1}, LF/L;->e()V

    .line 130
    .line 131
    .line 132
    :cond_7
    return-void
.end method

.method public final e()LV0/U;
    .locals 14

    .line 1
    iget-object v0, p0, LY0/e;->k:LV0/U;

    .line 2
    .line 3
    iget-object v1, p0, LY0/e;->l:LV0/k;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-object v0

    .line 8
    :cond_0
    if-eqz v1, :cond_1

    .line 9
    .line 10
    new-instance v0, LV0/U$a;

    .line 11
    .line 12
    invoke-direct {v0, v1}, LV0/U$a;-><init>(LV0/k;)V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, LY0/e;->k:LV0/U;

    .line 16
    .line 17
    return-object v0

    .line 18
    :cond_1
    iget-wide v0, p0, LY0/e;->u:J

    .line 19
    .line 20
    invoke-static {v0, v1}, LO1/m;->c(J)J

    .line 21
    .line 22
    .line 23
    move-result-wide v0

    .line 24
    iget-wide v2, p0, LY0/e;->h:J

    .line 25
    .line 26
    iget-wide v4, p0, LY0/e;->i:J

    .line 27
    .line 28
    const-wide v6, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    cmp-long v6, v4, v6

    .line 34
    .line 35
    if-nez v6, :cond_2

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_2
    move-wide v0, v4

    .line 39
    :goto_0
    const/16 v4, 0x20

    .line 40
    .line 41
    shr-long v5, v2, v4

    .line 42
    .line 43
    long-to-int v5, v5

    .line 44
    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 45
    .line 46
    .line 47
    move-result v6

    .line 48
    const-wide v7, 0xffffffffL

    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    and-long/2addr v2, v7

    .line 54
    long-to-int v2, v2

    .line 55
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 56
    .line 57
    .line 58
    move-result v2

    .line 59
    shr-long v9, v0, v4

    .line 60
    .line 61
    long-to-int v3, v9

    .line 62
    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 63
    .line 64
    .line 65
    move-result v3

    .line 66
    add-float/2addr v3, v6

    .line 67
    and-long/2addr v0, v7

    .line 68
    long-to-int v0, v0

    .line 69
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    add-float v9, v0, v2

    .line 74
    .line 75
    iget v0, p0, LY0/e;->j:F

    .line 76
    .line 77
    const/4 v1, 0x0

    .line 78
    cmpl-float v1, v0, v1

    .line 79
    .line 80
    if-lez v1, :cond_3

    .line 81
    .line 82
    new-instance v1, LV0/U$c;

    .line 83
    .line 84
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 85
    .line 86
    .line 87
    move-result v5

    .line 88
    int-to-long v10, v5

    .line 89
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 90
    .line 91
    .line 92
    move-result v0

    .line 93
    int-to-long v12, v0

    .line 94
    shl-long v4, v10, v4

    .line 95
    .line 96
    and-long/2addr v7, v12

    .line 97
    or-long v10, v4, v7

    .line 98
    .line 99
    move v7, v2

    .line 100
    move v8, v3

    .line 101
    invoke-static/range {v6 .. v11}, LEi/N;->b(FFFFJ)LU0/e;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    invoke-direct {v1, v0}, LV0/U$c;-><init>(LU0/e;)V

    .line 106
    .line 107
    .line 108
    goto :goto_1

    .line 109
    :cond_3
    move v7, v2

    .line 110
    move v8, v3

    .line 111
    new-instance v1, LV0/U$b;

    .line 112
    .line 113
    new-instance v0, LU0/d;

    .line 114
    .line 115
    invoke-direct {v0, v6, v7, v8, v9}, LU0/d;-><init>(FFFF)V

    .line 116
    .line 117
    .line 118
    invoke-direct {v1, v0}, LV0/U$b;-><init>(LU0/d;)V

    .line 119
    .line 120
    .line 121
    :goto_1
    iput-object v1, p0, LY0/e;->k:LV0/U;

    .line 122
    .line 123
    return-object v1
.end method

.method public final f()V
    .locals 1

    .line 1
    iget v0, p0, LY0/e;->q:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, -0x1

    .line 4
    .line 5
    iput v0, p0, LY0/e;->q:I

    .line 6
    .line 7
    invoke-virtual {p0}, LY0/e;->b()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final g(LO1/c;LO1/n;JLoi/l;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO1/c;",
            "LO1/n;",
            "J",
            "Loi/l<",
            "-",
            "LX0/e;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-wide v0, p0, LY0/e;->u:J

    .line 2
    .line 3
    invoke-static {v0, v1, p3, p4}, LO1/l;->b(JJ)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, LY0/e;->a:LY0/h;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iput-wide p3, p0, LY0/e;->u:J

    .line 12
    .line 13
    iget-wide v2, p0, LY0/e;->t:J

    .line 14
    .line 15
    const/16 v0, 0x20

    .line 16
    .line 17
    shr-long v4, v2, v0

    .line 18
    .line 19
    long-to-int v4, v4

    .line 20
    const-wide v5, 0xffffffffL

    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    and-long/2addr v2, v5

    .line 26
    long-to-int v2, v2

    .line 27
    shr-long v7, p3, v0

    .line 28
    .line 29
    long-to-int v0, v7

    .line 30
    add-int/2addr v0, v4

    .line 31
    and-long/2addr v5, p3

    .line 32
    long-to-int v3, v5

    .line 33
    add-int/2addr v3, v2

    .line 34
    iget-object v5, v1, LY0/h;->c:Landroid/graphics/RenderNode;

    .line 35
    .line 36
    invoke-virtual {v5, v4, v2, v0, v3}, Landroid/graphics/RenderNode;->setPosition(IIII)Z

    .line 37
    .line 38
    .line 39
    invoke-static {p3, p4}, LO1/m;->c(J)J

    .line 40
    .line 41
    .line 42
    move-result-wide p3

    .line 43
    iput-wide p3, v1, LY0/h;->d:J

    .line 44
    .line 45
    iget-wide p3, p0, LY0/e;->i:J

    .line 46
    .line 47
    const-wide v2, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    cmp-long p3, p3, v2

    .line 53
    .line 54
    if-nez p3, :cond_0

    .line 55
    .line 56
    const/4 p3, 0x1

    .line 57
    iput-boolean p3, p0, LY0/e;->g:Z

    .line 58
    .line 59
    invoke-virtual {p0}, LY0/e;->a()V

    .line 60
    .line 61
    .line 62
    :cond_0
    iput-object p1, p0, LY0/e;->b:LO1/c;

    .line 63
    .line 64
    iput-object p2, p0, LY0/e;->c:LO1/n;

    .line 65
    .line 66
    iput-object p5, p0, LY0/e;->d:Loi/l;

    .line 67
    .line 68
    iget-object p3, p0, LY0/e;->e:LY0/b;

    .line 69
    .line 70
    iget-object p4, v1, LY0/h;->b:LX0/a;

    .line 71
    .line 72
    iget-object p5, v1, LY0/h;->c:Landroid/graphics/RenderNode;

    .line 73
    .line 74
    invoke-virtual {p5}, Landroid/graphics/RenderNode;->beginRecording()Landroid/graphics/RecordingCanvas;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    :try_start_0
    iget-object v2, v1, LY0/h;->a:Llh/f;

    .line 79
    .line 80
    iget-object v3, v2, Llh/f;->a:Ljava/lang/Object;

    .line 81
    .line 82
    check-cast v3, LV0/b;

    .line 83
    .line 84
    iget-object v4, v3, LV0/b;->a:Landroid/graphics/Canvas;

    .line 85
    .line 86
    iput-object v0, v3, LV0/b;->a:Landroid/graphics/Canvas;

    .line 87
    .line 88
    iget-object v0, p4, LX0/a;->b:LX0/a$b;

    .line 89
    .line 90
    invoke-virtual {v0, p1}, LX0/a$b;->f(LO1/c;)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {v0, p2}, LX0/a$b;->g(LO1/n;)V

    .line 94
    .line 95
    .line 96
    iput-object p0, v0, LX0/a$b;->b:LY0/e;

    .line 97
    .line 98
    iget-wide p0, v1, LY0/h;->d:J

    .line 99
    .line 100
    invoke-virtual {v0, p0, p1}, LX0/a$b;->h(J)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v0, v3}, LX0/a$b;->e(LV0/x;)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {p3, p4}, LY0/b;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    iget-object p0, v2, Llh/f;->a:Ljava/lang/Object;

    .line 110
    .line 111
    check-cast p0, LV0/b;

    .line 112
    .line 113
    iput-object v4, p0, LV0/b;->a:Landroid/graphics/Canvas;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 114
    .line 115
    invoke-virtual {p5}, Landroid/graphics/RenderNode;->endRecording()V

    .line 116
    .line 117
    .line 118
    return-void

    .line 119
    :catchall_0
    move-exception p0

    .line 120
    invoke-virtual {p5}, Landroid/graphics/RenderNode;->endRecording()V

    .line 121
    .line 122
    .line 123
    throw p0
.end method

.method public final h(F)V
    .locals 1

    .line 1
    iget-object p0, p0, LY0/e;->a:LY0/h;

    .line 2
    .line 3
    iget v0, p0, LY0/h;->h:F

    .line 4
    .line 5
    cmpg-float v0, v0, p1

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iput p1, p0, LY0/h;->h:F

    .line 11
    .line 12
    iget-object p0, p0, LY0/h;->c:Landroid/graphics/RenderNode;

    .line 13
    .line 14
    invoke-virtual {p0, p1}, Landroid/graphics/RenderNode;->setAlpha(F)Z

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final i(Z)V
    .locals 1

    .line 1
    iget-boolean v0, p0, LY0/e;->w:Z

    .line 2
    .line 3
    if-eq v0, p1, :cond_0

    .line 4
    .line 5
    iput-boolean p1, p0, LY0/e;->w:Z

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    iput-boolean p1, p0, LY0/e;->g:Z

    .line 9
    .line 10
    invoke-virtual {p0}, LY0/e;->a()V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public final j(LV0/b0;)V
    .locals 2

    .line 1
    iget-object p0, p0, LY0/e;->a:LY0/h;

    .line 2
    .line 3
    iget-object v0, p0, LY0/h;->x:LV0/b0;

    .line 4
    .line 5
    invoke-static {v0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_2

    .line 10
    .line 11
    iput-object p1, p0, LY0/h;->x:LV0/b0;

    .line 12
    .line 13
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 14
    .line 15
    const/16 v1, 0x1f

    .line 16
    .line 17
    if-lt v0, v1, :cond_2

    .line 18
    .line 19
    if-eqz p1, :cond_0

    .line 20
    .line 21
    iget-object v0, p1, LV0/b0;->a:Landroid/graphics/RenderEffect;

    .line 22
    .line 23
    if-nez v0, :cond_1

    .line 24
    .line 25
    invoke-virtual {p1}, LV0/b0;->a()Landroid/graphics/RenderEffect;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    iput-object v0, p1, LV0/b0;->a:Landroid/graphics/RenderEffect;

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const/4 v0, 0x0

    .line 33
    :cond_1
    :goto_0
    iget-object p0, p0, LY0/h;->c:Landroid/graphics/RenderNode;

    .line 34
    .line 35
    invoke-static {p0, v0}, LY0/l;->a(Landroid/graphics/RenderNode;Landroid/graphics/RenderEffect;)V

    .line 36
    .line 37
    .line 38
    :cond_2
    return-void
.end method

.method public final k(JJF)V
    .locals 2

    .line 1
    iget-wide v0, p0, LY0/e;->h:J

    .line 2
    .line 3
    invoke-static {v0, v1, p1, p2}, LU0/c;->b(JJ)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    iget-wide v0, p0, LY0/e;->i:J

    .line 10
    .line 11
    invoke-static {v0, v1, p3, p4}, LU0/f;->a(JJ)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    iget v0, p0, LY0/e;->j:F

    .line 18
    .line 19
    cmpg-float v0, v0, p5

    .line 20
    .line 21
    if-nez v0, :cond_1

    .line 22
    .line 23
    iget-object v0, p0, LY0/e;->l:LV0/k;

    .line 24
    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    return-void

    .line 29
    :cond_1
    :goto_0
    const/4 v0, 0x0

    .line 30
    iput-object v0, p0, LY0/e;->k:LV0/U;

    .line 31
    .line 32
    iput-object v0, p0, LY0/e;->l:LV0/k;

    .line 33
    .line 34
    const/4 v0, 0x1

    .line 35
    iput-boolean v0, p0, LY0/e;->g:Z

    .line 36
    .line 37
    const/4 v0, 0x0

    .line 38
    iput-boolean v0, p0, LY0/e;->n:Z

    .line 39
    .line 40
    iput-wide p1, p0, LY0/e;->h:J

    .line 41
    .line 42
    iput-wide p3, p0, LY0/e;->i:J

    .line 43
    .line 44
    iput p5, p0, LY0/e;->j:F

    .line 45
    .line 46
    invoke-virtual {p0}, LY0/e;->a()V

    .line 47
    .line 48
    .line 49
    return-void
.end method

.method public final l(Lgi/c;)Ljava/lang/Object;
    .locals 4

    .line 1
    instance-of v0, p1, LY0/d;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, LY0/d;

    .line 7
    .line 8
    iget v1, v0, LY0/d;->c:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LY0/d;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LY0/d;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, LY0/d;-><init>(LY0/e;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, LY0/d;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LY0/d;->c:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 41
    .line 42
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 43
    .line 44
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw p0

    .line 48
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    iput v3, v0, LY0/d;->c:I

    .line 52
    .line 53
    sget-object p1, LY0/e;->y:LY0/i;

    .line 54
    .line 55
    invoke-interface {p1, p0, v0}, LY0/i;->a(LY0/e;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    if-ne p1, v1, :cond_3

    .line 60
    .line 61
    return-object v1

    .line 62
    :cond_3
    :goto_1
    check-cast p1, Landroid/graphics/Bitmap;

    .line 63
    .line 64
    new-instance p0, LV0/g;

    .line 65
    .line 66
    invoke-direct {p0, p1}, LV0/g;-><init>(Landroid/graphics/Bitmap;)V

    .line 67
    .line 68
    .line 69
    return-object p0
.end method
