.class public final LO/w;
.super LO0/i$c;
.source "MusicApp"

# interfaces
.implements Lo1/h;
.implements Lo1/A;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LO/w$a;,
        LO/w$b;
    }
.end annotation


# instance fields
.field public L:LO/D0;

.field public final M:LO/m1;

.field public Q:Z

.field public T:LX/p;

.field public final U:LF7/m;

.field public final V:LO/s;

.field public W:Z

.field public X:J

.field public Y:Z


# direct methods
.method public constructor <init>(LO/D0;LO/m1;ZLX/p;LF7/m;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LO0/i$c;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LO/w;->L:LO/D0;

    .line 5
    .line 6
    iput-object p2, p0, LO/w;->M:LO/m1;

    .line 7
    .line 8
    iput-boolean p3, p0, LO/w;->Q:Z

    .line 9
    .line 10
    iput-object p4, p0, LO/w;->T:LX/p;

    .line 11
    .line 12
    iput-object p5, p0, LO/w;->U:LF7/m;

    .line 13
    .line 14
    new-instance p1, LO/s;

    .line 15
    .line 16
    invoke-direct {p1}, LO/s;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, LO/w;->V:LO/s;

    .line 20
    .line 21
    const-wide/16 p1, 0x0

    .line 22
    .line 23
    iput-wide p1, p0, LO/w;->X:J

    .line 24
    .line 25
    return-void
.end method

.method public static final r2(LO/w;LO/t;J)F
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-wide v2, v0, LO/w;->X:J

    .line 6
    .line 7
    const-wide/16 v4, 0x0

    .line 8
    .line 9
    invoke-static {v2, v3, v4, v5}, LO1/l;->b(JJ)Z

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    if-eqz v2, :cond_0

    .line 14
    .line 15
    goto/16 :goto_5

    .line 16
    .line 17
    :cond_0
    iget-object v2, v0, LO/w;->V:LO/s;

    .line 18
    .line 19
    iget-object v2, v2, LO/s;->a:LB0/c;

    .line 20
    .line 21
    iget v3, v2, LB0/c;->c:I

    .line 22
    .line 23
    const/4 v4, 0x1

    .line 24
    sub-int/2addr v3, v4

    .line 25
    iget-object v2, v2, LB0/c;->a:[Ljava/lang/Object;

    .line 26
    .line 27
    array-length v5, v2

    .line 28
    const/4 v6, 0x2

    .line 29
    const-wide v8, 0xffffffffL

    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    const/16 v10, 0x20

    .line 35
    .line 36
    if-ge v3, v5, :cond_5

    .line 37
    .line 38
    const/4 v5, 0x0

    .line 39
    :goto_0
    if-ltz v3, :cond_6

    .line 40
    .line 41
    aget-object v11, v2, v3

    .line 42
    .line 43
    check-cast v11, LO/w$a;

    .line 44
    .line 45
    iget-object v11, v11, LO/w$a;->a:LY/h$a$a;

    .line 46
    .line 47
    invoke-virtual {v11}, LY/h$a$a;->invoke()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v11

    .line 51
    check-cast v11, LU0/d;

    .line 52
    .line 53
    if-eqz v11, :cond_4

    .line 54
    .line 55
    invoke-virtual {v11}, LU0/d;->e()J

    .line 56
    .line 57
    .line 58
    move-result-wide v12

    .line 59
    iget-wide v14, v0, LO/w;->X:J

    .line 60
    .line 61
    invoke-static {v14, v15}, LO1/m;->c(J)J

    .line 62
    .line 63
    .line 64
    move-result-wide v14

    .line 65
    iget-object v7, v0, LO/w;->L:LO/D0;

    .line 66
    .line 67
    sget-object v16, LO/w$b;->a:[I

    .line 68
    .line 69
    invoke-virtual {v7}, Ljava/lang/Enum;->ordinal()I

    .line 70
    .line 71
    .line 72
    move-result v7

    .line 73
    aget v7, v16, v7

    .line 74
    .line 75
    if-eq v7, v4, :cond_2

    .line 76
    .line 77
    if-ne v7, v6, :cond_1

    .line 78
    .line 79
    shr-long/2addr v12, v10

    .line 80
    long-to-int v7, v12

    .line 81
    invoke-static {v7}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 82
    .line 83
    .line 84
    move-result v7

    .line 85
    shr-long v12, v14, v10

    .line 86
    .line 87
    long-to-int v12, v12

    .line 88
    invoke-static {v12}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 89
    .line 90
    .line 91
    move-result v12

    .line 92
    invoke-static {v7, v12}, Ljava/lang/Float;->compare(FF)I

    .line 93
    .line 94
    .line 95
    move-result v7

    .line 96
    goto :goto_1

    .line 97
    :cond_1
    new-instance v0, Lai/n;

    .line 98
    .line 99
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 100
    .line 101
    .line 102
    throw v0

    .line 103
    :cond_2
    and-long/2addr v12, v8

    .line 104
    long-to-int v7, v12

    .line 105
    invoke-static {v7}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 106
    .line 107
    .line 108
    move-result v7

    .line 109
    and-long v12, v14, v8

    .line 110
    .line 111
    long-to-int v12, v12

    .line 112
    invoke-static {v12}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 113
    .line 114
    .line 115
    move-result v12

    .line 116
    invoke-static {v7, v12}, Ljava/lang/Float;->compare(FF)I

    .line 117
    .line 118
    .line 119
    move-result v7

    .line 120
    :goto_1
    if-gtz v7, :cond_3

    .line 121
    .line 122
    move-object v5, v11

    .line 123
    goto :goto_2

    .line 124
    :cond_3
    if-nez v5, :cond_6

    .line 125
    .line 126
    move-object v5, v11

    .line 127
    goto :goto_3

    .line 128
    :cond_4
    :goto_2
    add-int/lit8 v3, v3, -0x1

    .line 129
    .line 130
    goto :goto_0

    .line 131
    :cond_5
    const/4 v5, 0x0

    .line 132
    :cond_6
    :goto_3
    if-nez v5, :cond_9

    .line 133
    .line 134
    iget-boolean v2, v0, LO/w;->W:Z

    .line 135
    .line 136
    if-eqz v2, :cond_7

    .line 137
    .line 138
    iget-object v2, v0, LO/w;->U:LF7/m;

    .line 139
    .line 140
    invoke-virtual {v2}, LF7/m;->invoke()Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object v2

    .line 144
    move-object v7, v2

    .line 145
    check-cast v7, LU0/d;

    .line 146
    .line 147
    goto :goto_4

    .line 148
    :cond_7
    const/4 v7, 0x0

    .line 149
    :goto_4
    if-nez v7, :cond_8

    .line 150
    .line 151
    :goto_5
    const/4 v0, 0x0

    .line 152
    return v0

    .line 153
    :cond_8
    move-object v5, v7

    .line 154
    :cond_9
    iget-wide v2, v0, LO/w;->X:J

    .line 155
    .line 156
    invoke-static {v2, v3}, LO1/m;->c(J)J

    .line 157
    .line 158
    .line 159
    move-result-wide v2

    .line 160
    iget-object v0, v0, LO/w;->L:LO/D0;

    .line 161
    .line 162
    sget-object v7, LO/w$b;->a:[I

    .line 163
    .line 164
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 165
    .line 166
    .line 167
    move-result v0

    .line 168
    aget v0, v7, v0

    .line 169
    .line 170
    if-eq v0, v4, :cond_b

    .line 171
    .line 172
    if-ne v0, v6, :cond_a

    .line 173
    .line 174
    shr-long v6, p2, v10

    .line 175
    .line 176
    long-to-int v0, v6

    .line 177
    int-to-float v0, v0

    .line 178
    iget v4, v5, LU0/d;->a:F

    .line 179
    .line 180
    sub-float v0, v4, v0

    .line 181
    .line 182
    iget v5, v5, LU0/d;->c:F

    .line 183
    .line 184
    sub-float/2addr v5, v4

    .line 185
    shr-long/2addr v2, v10

    .line 186
    long-to-int v2, v2

    .line 187
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 188
    .line 189
    .line 190
    move-result v2

    .line 191
    invoke-interface {v1, v0, v5, v2}, LO/t;->a(FFF)F

    .line 192
    .line 193
    .line 194
    move-result v0

    .line 195
    return v0

    .line 196
    :cond_a
    new-instance v0, Lai/n;

    .line 197
    .line 198
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 199
    .line 200
    .line 201
    throw v0

    .line 202
    :cond_b
    and-long v6, p2, v8

    .line 203
    .line 204
    long-to-int v0, v6

    .line 205
    int-to-float v0, v0

    .line 206
    iget v4, v5, LU0/d;->b:F

    .line 207
    .line 208
    sub-float v0, v4, v0

    .line 209
    .line 210
    iget v5, v5, LU0/d;->d:F

    .line 211
    .line 212
    sub-float/2addr v5, v4

    .line 213
    and-long/2addr v2, v8

    .line 214
    long-to-int v2, v2

    .line 215
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 216
    .line 217
    .line 218
    move-result v2

    .line 219
    invoke-interface {v1, v0, v5, v2}, LO/t;->a(FFF)F

    .line 220
    .line 221
    .line 222
    move-result v0

    .line 223
    return v0
.end method

.method public static s2(LO/w;LU0/d;JJI)Z
    .locals 6

    .line 1
    and-int/lit8 v0, p6, 0x1

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-wide p2, p0, LO/w;->X:J

    .line 6
    .line 7
    :cond_0
    move-wide v2, p2

    .line 8
    and-int/lit8 p2, p6, 0x2

    .line 9
    .line 10
    if-eqz p2, :cond_1

    .line 11
    .line 12
    const-wide/16 p4, 0x0

    .line 13
    .line 14
    :cond_1
    move-object v0, p0

    .line 15
    move-object v1, p1

    .line 16
    move-wide v4, p4

    .line 17
    invoke-virtual/range {v0 .. v5}, LO/w;->u2(LU0/d;JJ)J

    .line 18
    .line 19
    .line 20
    move-result-wide p0

    .line 21
    const/16 p2, 0x20

    .line 22
    .line 23
    shr-long p2, p0, p2

    .line 24
    .line 25
    long-to-int p2, p2

    .line 26
    invoke-static {p2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 27
    .line 28
    .line 29
    move-result p2

    .line 30
    invoke-static {p2}, Ljava/lang/Math;->abs(F)F

    .line 31
    .line 32
    .line 33
    move-result p2

    .line 34
    const/high16 p3, 0x3f000000    # 0.5f

    .line 35
    .line 36
    cmpg-float p2, p2, p3

    .line 37
    .line 38
    if-gtz p2, :cond_2

    .line 39
    .line 40
    const-wide p4, 0xffffffffL

    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    and-long/2addr p0, p4

    .line 46
    long-to-int p0, p0

    .line 47
    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 48
    .line 49
    .line 50
    move-result p0

    .line 51
    invoke-static {p0}, Ljava/lang/Math;->abs(F)F

    .line 52
    .line 53
    .line 54
    move-result p0

    .line 55
    cmpg-float p0, p0, p3

    .line 56
    .line 57
    if-gtz p0, :cond_2

    .line 58
    .line 59
    const/4 p0, 0x1

    .line 60
    return p0

    .line 61
    :cond_2
    const/4 p0, 0x0

    .line 62
    return p0
.end method


# virtual methods
.method public final f(J)V
    .locals 14

    .line 1
    move-wide v1, p1

    .line 2
    iget-wide v3, p0, LO/w;->X:J

    .line 3
    .line 4
    iput-wide v1, p0, LO/w;->X:J

    .line 5
    .line 6
    iget-object v5, p0, LO/w;->L:LO/D0;

    .line 7
    .line 8
    sget-object v6, LO/w$b;->a:[I

    .line 9
    .line 10
    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    .line 11
    .line 12
    .line 13
    move-result v5

    .line 14
    aget v5, v6, v5

    .line 15
    .line 16
    const-wide v6, 0xffffffffL

    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    const/16 v8, 0x20

    .line 22
    .line 23
    const/4 v9, 0x1

    .line 24
    if-eq v5, v9, :cond_1

    .line 25
    .line 26
    const/4 v10, 0x2

    .line 27
    if-ne v5, v10, :cond_0

    .line 28
    .line 29
    shr-long v10, v1, v8

    .line 30
    .line 31
    long-to-int v5, v10

    .line 32
    shr-long v10, v3, v8

    .line 33
    .line 34
    long-to-int v10, v10

    .line 35
    invoke-static {v5, v10}, Lkotlin/jvm/internal/l;->h(II)I

    .line 36
    .line 37
    .line 38
    move-result v5

    .line 39
    goto :goto_0

    .line 40
    :cond_0
    new-instance v0, Lai/n;

    .line 41
    .line 42
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 43
    .line 44
    .line 45
    throw v0

    .line 46
    :cond_1
    and-long v10, v1, v6

    .line 47
    .line 48
    long-to-int v5, v10

    .line 49
    and-long v10, v3, v6

    .line 50
    .line 51
    long-to-int v10, v10

    .line 52
    invoke-static {v5, v10}, Lkotlin/jvm/internal/l;->h(II)I

    .line 53
    .line 54
    .line 55
    move-result v5

    .line 56
    :goto_0
    if-ltz v5, :cond_2

    .line 57
    .line 58
    goto :goto_4

    .line 59
    :cond_2
    iget-boolean v5, p0, LO/w;->Q:Z

    .line 60
    .line 61
    if-nez v5, :cond_4

    .line 62
    .line 63
    iget-object v5, p0, LO/w;->L:LO/D0;

    .line 64
    .line 65
    sget-object v10, LO/D0;->Vertical:LO/D0;

    .line 66
    .line 67
    const/4 v11, 0x0

    .line 68
    if-ne v5, v10, :cond_3

    .line 69
    .line 70
    and-long v12, v3, v6

    .line 71
    .line 72
    long-to-int v5, v12

    .line 73
    and-long/2addr v1, v6

    .line 74
    long-to-int v1, v1

    .line 75
    sub-int/2addr v5, v1

    .line 76
    int-to-long v1, v11

    .line 77
    shl-long/2addr v1, v8

    .line 78
    int-to-long v10, v5

    .line 79
    :goto_1
    and-long v5, v10, v6

    .line 80
    .line 81
    or-long/2addr v1, v5

    .line 82
    :goto_2
    move-wide v7, v1

    .line 83
    goto :goto_3

    .line 84
    :cond_3
    shr-long v12, v3, v8

    .line 85
    .line 86
    long-to-int v5, v12

    .line 87
    shr-long/2addr v1, v8

    .line 88
    long-to-int v1, v1

    .line 89
    sub-int/2addr v5, v1

    .line 90
    int-to-long v1, v5

    .line 91
    shl-long/2addr v1, v8

    .line 92
    int-to-long v10, v11

    .line 93
    goto :goto_1

    .line 94
    :cond_4
    const-wide/16 v1, 0x0

    .line 95
    .line 96
    goto :goto_2

    .line 97
    :goto_3
    iget-object v1, p0, LO/w;->U:LF7/m;

    .line 98
    .line 99
    invoke-virtual {v1}, LF7/m;->invoke()Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    check-cast v1, LU0/d;

    .line 104
    .line 105
    if-eqz v1, :cond_5

    .line 106
    .line 107
    iget-boolean v2, p0, LO/w;->Y:Z

    .line 108
    .line 109
    if-nez v2, :cond_5

    .line 110
    .line 111
    iget-boolean v2, p0, LO/w;->W:Z

    .line 112
    .line 113
    if-nez v2, :cond_5

    .line 114
    .line 115
    const/4 v6, 0x2

    .line 116
    move-wide v2, v3

    .line 117
    const-wide/16 v4, 0x0

    .line 118
    .line 119
    move-object v0, p0

    .line 120
    invoke-static/range {v0 .. v6}, LO/w;->s2(LO/w;LU0/d;JJI)Z

    .line 121
    .line 122
    .line 123
    move-result v2

    .line 124
    if-eqz v2, :cond_5

    .line 125
    .line 126
    const/4 v6, 0x1

    .line 127
    const-wide/16 v2, 0x0

    .line 128
    .line 129
    move-object v0, p0

    .line 130
    move-wide v4, v7

    .line 131
    invoke-static/range {v0 .. v6}, LO/w;->s2(LO/w;LU0/d;JJI)Z

    .line 132
    .line 133
    .line 134
    move-result v1

    .line 135
    if-nez v1, :cond_5

    .line 136
    .line 137
    iput-boolean v9, p0, LO/w;->W:Z

    .line 138
    .line 139
    invoke-virtual {p0, v4, v5}, LO/w;->t2(J)V

    .line 140
    .line 141
    .line 142
    :cond_5
    :goto_4
    return-void
.end method

.method public final g2()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final t2(J)V
    .locals 9

    .line 1
    iget-object v0, p0, LO/w;->T:LX/p;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object v0, LO/v;->a:Lz0/J;

    .line 6
    .line 7
    invoke-static {p0, v0}, Lo1/i;->a(Lo1/h;Lz0/C;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, LO/t;

    .line 12
    .line 13
    :cond_0
    move-object v4, v0

    .line 14
    iget-boolean v0, p0, LO/w;->Y:Z

    .line 15
    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    const-string v0, "launchAnimation called when previous animation was running"

    .line 19
    .line 20
    invoke-static {v0}, LR/d;->c(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    :cond_1
    new-instance v3, LO/B1;

    .line 24
    .line 25
    iget-object v0, p0, LO/w;->T:LX/p;

    .line 26
    .line 27
    if-nez v0, :cond_2

    .line 28
    .line 29
    sget-object v0, LO/v;->a:Lz0/J;

    .line 30
    .line 31
    invoke-static {p0, v0}, Lo1/i;->a(Lo1/h;Lz0/C;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    check-cast v0, LO/t;

    .line 36
    .line 37
    :cond_2
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 38
    .line 39
    .line 40
    sget-object v0, LO/t;->a:LO/t$a;

    .line 41
    .line 42
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 43
    .line 44
    .line 45
    sget-object v0, LO/t$a;->b:LI/l0;

    .line 46
    .line 47
    invoke-direct {v3, v0}, LO/B1;-><init>(LI/l;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p0}, LO0/i$c;->f2()LNj/G;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    sget-object v8, LNj/I;->UNDISPATCHED:LNj/I;

    .line 55
    .line 56
    new-instance v1, LO/w$c;

    .line 57
    .line 58
    const/4 v7, 0x0

    .line 59
    move-object v2, p0

    .line 60
    move-wide v5, p1

    .line 61
    invoke-direct/range {v1 .. v7}, LO/w$c;-><init>(LO/w;LO/B1;LO/t;JLkotlin/coroutines/Continuation;)V

    .line 62
    .line 63
    .line 64
    const/4 p0, 0x1

    .line 65
    const/4 p1, 0x0

    .line 66
    invoke-static {v0, p1, v8, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 67
    .line 68
    .line 69
    return-void
.end method

.method public final u2(LU0/d;JJ)J
    .locals 6

    .line 1
    invoke-static {p2, p3}, LO1/m;->c(J)J

    .line 2
    .line 3
    .line 4
    move-result-wide p2

    .line 5
    iget-object v0, p0, LO/w;->L:LO/D0;

    .line 6
    .line 7
    sget-object v1, LO/w$b;->a:[I

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    aget v0, v1, v0

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    const/4 v2, 0x0

    .line 17
    const-wide v3, 0xffffffffL

    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    const/16 v5, 0x20

    .line 23
    .line 24
    if-eq v0, v1, :cond_2

    .line 25
    .line 26
    const/4 v1, 0x2

    .line 27
    if-ne v0, v1, :cond_1

    .line 28
    .line 29
    iget-object v0, p0, LO/w;->T:LX/p;

    .line 30
    .line 31
    if-nez v0, :cond_0

    .line 32
    .line 33
    sget-object v0, LO/v;->a:Lz0/J;

    .line 34
    .line 35
    invoke-static {p0, v0}, Lo1/i;->a(Lo1/h;Lz0/C;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    move-object v0, p0

    .line 40
    check-cast v0, LO/t;

    .line 41
    .line 42
    :cond_0
    shr-long/2addr p4, v5

    .line 43
    long-to-int p0, p4

    .line 44
    int-to-float p0, p0

    .line 45
    iget p4, p1, LU0/d;->a:F

    .line 46
    .line 47
    sub-float p0, p4, p0

    .line 48
    .line 49
    iget p1, p1, LU0/d;->c:F

    .line 50
    .line 51
    sub-float/2addr p1, p4

    .line 52
    shr-long/2addr p2, v5

    .line 53
    long-to-int p2, p2

    .line 54
    invoke-static {p2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 55
    .line 56
    .line 57
    move-result p2

    .line 58
    invoke-interface {v0, p0, p1, p2}, LO/t;->a(FFF)F

    .line 59
    .line 60
    .line 61
    move-result p0

    .line 62
    invoke-static {p0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 63
    .line 64
    .line 65
    move-result p0

    .line 66
    int-to-long p0, p0

    .line 67
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 68
    .line 69
    .line 70
    move-result p2

    .line 71
    int-to-long p2, p2

    .line 72
    shl-long/2addr p0, v5

    .line 73
    and-long/2addr p2, v3

    .line 74
    :goto_0
    or-long/2addr p0, p2

    .line 75
    return-wide p0

    .line 76
    :cond_1
    new-instance p0, Lai/n;

    .line 77
    .line 78
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 79
    .line 80
    .line 81
    throw p0

    .line 82
    :cond_2
    iget-object v0, p0, LO/w;->T:LX/p;

    .line 83
    .line 84
    if-nez v0, :cond_3

    .line 85
    .line 86
    sget-object v0, LO/v;->a:Lz0/J;

    .line 87
    .line 88
    invoke-static {p0, v0}, Lo1/i;->a(Lo1/h;Lz0/C;)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object p0

    .line 92
    move-object v0, p0

    .line 93
    check-cast v0, LO/t;

    .line 94
    .line 95
    :cond_3
    and-long/2addr p4, v3

    .line 96
    long-to-int p0, p4

    .line 97
    int-to-float p0, p0

    .line 98
    iget p4, p1, LU0/d;->b:F

    .line 99
    .line 100
    sub-float p0, p4, p0

    .line 101
    .line 102
    iget p1, p1, LU0/d;->d:F

    .line 103
    .line 104
    sub-float/2addr p1, p4

    .line 105
    and-long/2addr p2, v3

    .line 106
    long-to-int p2, p2

    .line 107
    invoke-static {p2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 108
    .line 109
    .line 110
    move-result p2

    .line 111
    invoke-interface {v0, p0, p1, p2}, LO/t;->a(FFF)F

    .line 112
    .line 113
    .line 114
    move-result p0

    .line 115
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 116
    .line 117
    .line 118
    move-result p1

    .line 119
    int-to-long p1, p1

    .line 120
    invoke-static {p0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 121
    .line 122
    .line 123
    move-result p0

    .line 124
    int-to-long p3, p0

    .line 125
    shl-long p0, p1, v5

    .line 126
    .line 127
    and-long p2, p3, v3

    .line 128
    .line 129
    goto :goto_0
.end method
