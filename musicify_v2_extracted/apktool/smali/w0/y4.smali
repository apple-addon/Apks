.class public final Lw0/y4;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Lw0/y4;

.field public static final b:F

.field public static final c:F

.field public static final d:LV0/k;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lw0/y4;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lw0/y4;->a:Lw0/y4;

    .line 7
    .line 8
    sget v0, Ly0/M;->o:F

    .line 9
    .line 10
    sput v0, Lw0/y4;->b:F

    .line 11
    .line 12
    sput v0, Lw0/y4;->c:F

    .line 13
    .line 14
    invoke-static {}, LV0/m;->a()LV0/k;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    sput-object v0, Lw0/y4;->d:LV0/k;

    .line 19
    .line 20
    return-void
.end method

.method public static d(Lz0/n;)Lw0/r4;
    .locals 1

    .line 1
    sget-object v0, Lw0/q0;->a:Lz0/E1;

    .line 2
    .line 3
    invoke-interface {p0, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lw0/o0;

    .line 8
    .line 9
    invoke-static {p0}, Lw0/y4;->g(Lw0/o0;)Lw0/r4;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static e(JJJJJJJJJJLz0/n;I)Lw0/r4;
    .locals 16

    .line 1
    move/from16 v0, p21

    .line 2
    .line 3
    and-int/lit8 v1, v0, 0x4

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    sget-wide v1, LV0/y;->i:J

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move-wide/from16 v1, p4

    .line 11
    .line 12
    :goto_0
    and-int/lit8 v3, v0, 0x10

    .line 13
    .line 14
    if-eqz v3, :cond_1

    .line 15
    .line 16
    sget-wide v3, LV0/y;->i:J

    .line 17
    .line 18
    goto :goto_1

    .line 19
    :cond_1
    move-wide/from16 v3, p8

    .line 20
    .line 21
    :goto_1
    and-int/lit16 v5, v0, 0x80

    .line 22
    .line 23
    if-eqz v5, :cond_2

    .line 24
    .line 25
    sget-wide v5, LV0/y;->i:J

    .line 26
    .line 27
    goto :goto_2

    .line 28
    :cond_2
    move-wide/from16 v5, p14

    .line 29
    .line 30
    :goto_2
    and-int/lit16 v0, v0, 0x200

    .line 31
    .line 32
    if-eqz v0, :cond_3

    .line 33
    .line 34
    sget-wide v7, LV0/y;->i:J

    .line 35
    .line 36
    goto :goto_3

    .line 37
    :cond_3
    move-wide/from16 v7, p18

    .line 38
    .line 39
    :goto_3
    sget-object v0, Lw0/q0;->a:Lz0/E1;

    .line 40
    .line 41
    move-object/from16 v9, p20

    .line 42
    .line 43
    invoke-interface {v9, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    check-cast v0, Lw0/o0;

    .line 48
    .line 49
    invoke-static {v0}, Lw0/y4;->g(Lw0/o0;)Lw0/r4;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    const-wide/16 v9, 0x10

    .line 54
    .line 55
    cmp-long v11, p0, v9

    .line 56
    .line 57
    if-eqz v11, :cond_4

    .line 58
    .line 59
    move-wide/from16 v11, p0

    .line 60
    .line 61
    goto :goto_4

    .line 62
    :cond_4
    iget-wide v11, v0, Lw0/r4;->a:J

    .line 63
    .line 64
    :goto_4
    cmp-long v13, p2, v9

    .line 65
    .line 66
    if-eqz v13, :cond_5

    .line 67
    .line 68
    move-wide/from16 v13, p2

    .line 69
    .line 70
    goto :goto_5

    .line 71
    :cond_5
    iget-wide v13, v0, Lw0/r4;->b:J

    .line 72
    .line 73
    :goto_5
    cmp-long v15, v1, v9

    .line 74
    .line 75
    if-eqz v15, :cond_6

    .line 76
    .line 77
    goto :goto_6

    .line 78
    :cond_6
    iget-wide v1, v0, Lw0/r4;->c:J

    .line 79
    .line 80
    :goto_6
    cmp-long v15, p6, v9

    .line 81
    .line 82
    if-eqz v15, :cond_7

    .line 83
    .line 84
    move-wide/from16 p4, v9

    .line 85
    .line 86
    move-wide/from16 v9, p6

    .line 87
    .line 88
    goto :goto_7

    .line 89
    :cond_7
    move-wide/from16 p4, v9

    .line 90
    .line 91
    iget-wide v9, v0, Lw0/r4;->d:J

    .line 92
    .line 93
    :goto_7
    cmp-long v15, v3, p4

    .line 94
    .line 95
    if-eqz v15, :cond_8

    .line 96
    .line 97
    goto :goto_8

    .line 98
    :cond_8
    iget-wide v3, v0, Lw0/r4;->e:J

    .line 99
    .line 100
    :goto_8
    cmp-long v15, p10, p4

    .line 101
    .line 102
    if-eqz v15, :cond_9

    .line 103
    .line 104
    move-wide/from16 p0, v1

    .line 105
    .line 106
    move-wide/from16 v1, p10

    .line 107
    .line 108
    goto :goto_9

    .line 109
    :cond_9
    move-wide/from16 p0, v1

    .line 110
    .line 111
    iget-wide v1, v0, Lw0/r4;->f:J

    .line 112
    .line 113
    :goto_9
    cmp-long v15, p12, p4

    .line 114
    .line 115
    if-eqz v15, :cond_a

    .line 116
    .line 117
    move-wide/from16 p2, v1

    .line 118
    .line 119
    move-wide/from16 v1, p12

    .line 120
    .line 121
    goto :goto_a

    .line 122
    :cond_a
    move-wide/from16 p2, v1

    .line 123
    .line 124
    iget-wide v1, v0, Lw0/r4;->g:J

    .line 125
    .line 126
    :goto_a
    cmp-long v15, v5, p4

    .line 127
    .line 128
    if-eqz v15, :cond_b

    .line 129
    .line 130
    goto :goto_b

    .line 131
    :cond_b
    iget-wide v5, v0, Lw0/r4;->h:J

    .line 132
    .line 133
    :goto_b
    cmp-long v15, p16, p4

    .line 134
    .line 135
    if-eqz v15, :cond_c

    .line 136
    .line 137
    move-wide/from16 p13, v1

    .line 138
    .line 139
    move-wide/from16 v1, p16

    .line 140
    .line 141
    goto :goto_c

    .line 142
    :cond_c
    move-wide/from16 p13, v1

    .line 143
    .line 144
    iget-wide v1, v0, Lw0/r4;->i:J

    .line 145
    .line 146
    :goto_c
    cmp-long v15, v7, p4

    .line 147
    .line 148
    if-eqz v15, :cond_d

    .line 149
    .line 150
    goto :goto_d

    .line 151
    :cond_d
    iget-wide v7, v0, Lw0/r4;->j:J

    .line 152
    .line 153
    :goto_d
    new-instance v0, Lw0/r4;

    .line 154
    .line 155
    move-wide/from16 p5, p0

    .line 156
    .line 157
    move-wide/from16 p11, p2

    .line 158
    .line 159
    move-object/from16 p0, v0

    .line 160
    .line 161
    move-wide/from16 p17, v1

    .line 162
    .line 163
    move-wide/from16 p9, v3

    .line 164
    .line 165
    move-wide/from16 p15, v5

    .line 166
    .line 167
    move-wide/from16 p19, v7

    .line 168
    .line 169
    move-wide/from16 p7, v9

    .line 170
    .line 171
    move-wide/from16 p1, v11

    .line 172
    .line 173
    move-wide/from16 p3, v13

    .line 174
    .line 175
    invoke-direct/range {p0 .. p20}, Lw0/r4;-><init>(JJJJJJJJJJ)V

    .line 176
    .line 177
    .line 178
    return-object v0
.end method

.method public static f(LX0/e;LO/D0;JJJFF)V
    .locals 18

    .line 1
    move-wide/from16 v0, p2

    .line 2
    .line 3
    invoke-static/range {p8 .. p8}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 4
    .line 5
    .line 6
    move-result v2

    .line 7
    int-to-long v2, v2

    .line 8
    invoke-static/range {p8 .. p8}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 9
    .line 10
    .line 11
    move-result v4

    .line 12
    int-to-long v4, v4

    .line 13
    const/16 v6, 0x20

    .line 14
    .line 15
    shl-long/2addr v2, v6

    .line 16
    const-wide v7, 0xffffffffL

    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    and-long/2addr v4, v7

    .line 22
    or-long v10, v2, v4

    .line 23
    .line 24
    invoke-static/range {p9 .. p9}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    int-to-long v2, v2

    .line 29
    invoke-static/range {p9 .. p9}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 30
    .line 31
    .line 32
    move-result v4

    .line 33
    int-to-long v4, v4

    .line 34
    shl-long/2addr v2, v6

    .line 35
    and-long/2addr v4, v7

    .line 36
    or-long v12, v2, v4

    .line 37
    .line 38
    sget-object v2, LO/D0;->Vertical:LO/D0;

    .line 39
    .line 40
    move-object/from16 v3, p1

    .line 41
    .line 42
    if-ne v3, v2, :cond_0

    .line 43
    .line 44
    shr-long v2, p4, v6

    .line 45
    .line 46
    long-to-int v2, v2

    .line 47
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    and-long v3, p4, v7

    .line 52
    .line 53
    long-to-int v3, v3

    .line 54
    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 55
    .line 56
    .line 57
    move-result v3

    .line 58
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 59
    .line 60
    .line 61
    move-result v2

    .line 62
    int-to-long v4, v2

    .line 63
    invoke-static {v3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 64
    .line 65
    .line 66
    move-result v2

    .line 67
    int-to-long v2, v2

    .line 68
    shl-long/2addr v4, v6

    .line 69
    and-long/2addr v2, v7

    .line 70
    or-long/2addr v2, v4

    .line 71
    invoke-static {v0, v1, v2, v3}, LL0/a;->e(JJ)LU0/d;

    .line 72
    .line 73
    .line 74
    move-result-object v9

    .line 75
    move-wide v14, v12

    .line 76
    move-wide v12, v10

    .line 77
    move-wide/from16 v16, v14

    .line 78
    .line 79
    invoke-static/range {v9 .. v17}, LEi/N;->a(LU0/d;JJJJ)LU0/e;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    goto :goto_0

    .line 84
    :cond_0
    move-wide v14, v12

    .line 85
    shr-long v2, p4, v6

    .line 86
    .line 87
    long-to-int v2, v2

    .line 88
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 89
    .line 90
    .line 91
    move-result v2

    .line 92
    and-long v3, p4, v7

    .line 93
    .line 94
    long-to-int v3, v3

    .line 95
    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 96
    .line 97
    .line 98
    move-result v3

    .line 99
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 100
    .line 101
    .line 102
    move-result v2

    .line 103
    int-to-long v4, v2

    .line 104
    invoke-static {v3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 105
    .line 106
    .line 107
    move-result v2

    .line 108
    int-to-long v2, v2

    .line 109
    shl-long/2addr v4, v6

    .line 110
    and-long/2addr v2, v7

    .line 111
    or-long/2addr v2, v4

    .line 112
    invoke-static {v0, v1, v2, v3}, LL0/a;->e(JJ)LU0/d;

    .line 113
    .line 114
    .line 115
    move-result-object v9

    .line 116
    move-wide v12, v14

    .line 117
    move-wide/from16 v16, v10

    .line 118
    .line 119
    invoke-static/range {v9 .. v17}, LEi/N;->a(LU0/d;JJJJ)LU0/e;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    :goto_0
    sget-object v2, Lw0/y4;->d:LV0/k;

    .line 124
    .line 125
    invoke-static {v2, v0}, LV0/X;->F(LV0/X;LU0/e;)V

    .line 126
    .line 127
    .line 128
    const/4 v5, 0x0

    .line 129
    const/4 v6, 0x0

    .line 130
    const/16 v7, 0x3c

    .line 131
    .line 132
    move-object/from16 v1, p0

    .line 133
    .line 134
    move-wide/from16 v3, p6

    .line 135
    .line 136
    invoke-static/range {v1 .. v7}, LX0/e;->g0(LX0/e;LV0/X;JFLX0/f;I)V

    .line 137
    .line 138
    .line 139
    invoke-virtual {v2}, LV0/k;->t()V

    .line 140
    .line 141
    .line 142
    return-void
.end method

.method public static g(Lw0/o0;)Lw0/r4;
    .locals 25

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lw0/o0;->i0:Lw0/r4;

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    new-instance v2, Lw0/r4;

    .line 8
    .line 9
    sget-object v1, Ly0/M;->i:Ly0/m;

    .line 10
    .line 11
    invoke-static {v0, v1}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 12
    .line 13
    .line 14
    move-result-wide v3

    .line 15
    sget-object v1, Ly0/M;->b:Ly0/m;

    .line 16
    .line 17
    invoke-static {v0, v1}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 18
    .line 19
    .line 20
    move-result-wide v5

    .line 21
    sget-object v7, Ly0/M;->m:Ly0/m;

    .line 22
    .line 23
    invoke-static {v0, v7}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 24
    .line 25
    .line 26
    move-result-wide v8

    .line 27
    invoke-static {v0, v7}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 28
    .line 29
    .line 30
    move-result-wide v10

    .line 31
    invoke-static {v0, v1}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 32
    .line 33
    .line 34
    move-result-wide v12

    .line 35
    sget-object v1, Ly0/M;->e:Ly0/m;

    .line 36
    .line 37
    invoke-static {v0, v1}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 38
    .line 39
    .line 40
    move-result-wide v14

    .line 41
    sget v1, Ly0/M;->f:F

    .line 42
    .line 43
    invoke-static {v14, v15, v1}, LV0/y;->b(JF)J

    .line 44
    .line 45
    .line 46
    move-result-wide v14

    .line 47
    move-object v7, v2

    .line 48
    iget-wide v1, v0, Lw0/o0;->p:J

    .line 49
    .line 50
    invoke-static {v14, v15, v1, v2}, LF3/m;->A(JJ)J

    .line 51
    .line 52
    .line 53
    move-result-wide v1

    .line 54
    sget-object v14, Ly0/M;->c:Ly0/m;

    .line 55
    .line 56
    move-wide v15, v1

    .line 57
    invoke-static {v0, v14}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 58
    .line 59
    .line 60
    move-result-wide v1

    .line 61
    move-wide/from16 v17, v3

    .line 62
    .line 63
    sget v3, Ly0/M;->d:F

    .line 64
    .line 65
    invoke-static {v1, v2, v3}, LV0/y;->b(JF)J

    .line 66
    .line 67
    .line 68
    move-result-wide v1

    .line 69
    sget-object v4, Ly0/M;->g:Ly0/m;

    .line 70
    .line 71
    move-wide/from16 v19, v1

    .line 72
    .line 73
    invoke-static {v0, v4}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 74
    .line 75
    .line 76
    move-result-wide v1

    .line 77
    move-wide/from16 v21, v5

    .line 78
    .line 79
    sget v5, Ly0/M;->h:F

    .line 80
    .line 81
    invoke-static {v1, v2, v5}, LV0/y;->b(JF)J

    .line 82
    .line 83
    .line 84
    move-result-wide v1

    .line 85
    move-wide/from16 v23, v1

    .line 86
    .line 87
    invoke-static {v0, v4}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 88
    .line 89
    .line 90
    move-result-wide v1

    .line 91
    invoke-static {v1, v2, v5}, LV0/y;->b(JF)J

    .line 92
    .line 93
    .line 94
    move-result-wide v1

    .line 95
    invoke-static {v0, v14}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 96
    .line 97
    .line 98
    move-result-wide v4

    .line 99
    invoke-static {v4, v5, v3}, LV0/y;->b(JF)J

    .line 100
    .line 101
    .line 102
    move-result-wide v3

    .line 103
    move-wide v5, v1

    .line 104
    move-object v2, v7

    .line 105
    move-wide v7, v8

    .line 106
    move-wide v9, v10

    .line 107
    move-wide v11, v12

    .line 108
    move-wide v13, v15

    .line 109
    move-wide/from16 v15, v19

    .line 110
    .line 111
    move-wide/from16 v19, v5

    .line 112
    .line 113
    move-wide/from16 v5, v21

    .line 114
    .line 115
    move-wide/from16 v21, v3

    .line 116
    .line 117
    move-wide/from16 v3, v17

    .line 118
    .line 119
    move-wide/from16 v17, v23

    .line 120
    .line 121
    invoke-direct/range {v2 .. v22}, Lw0/r4;-><init>(JJJJJJJJJJ)V

    .line 122
    .line 123
    .line 124
    iput-object v2, v0, Lw0/o0;->i0:Lw0/r4;

    .line 125
    .line 126
    return-object v2

    .line 127
    :cond_0
    return-object v1
.end method


# virtual methods
.method public final a(LQ/k;LO0/i;Lw0/r4;ZJLz0/n;II)V
    .locals 17

    .line 1
    move-object/from16 v2, p1

    .line 2
    .line 3
    move/from16 v8, p8

    .line 4
    .line 5
    const v0, -0x114d4821

    .line 6
    .line 7
    .line 8
    move-object/from16 v1, p7

    .line 9
    .line 10
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    and-int/lit8 v1, v8, 0x6

    .line 15
    .line 16
    const/4 v3, 0x2

    .line 17
    const/4 v4, 0x4

    .line 18
    if-nez v1, :cond_1

    .line 19
    .line 20
    invoke-virtual {v0, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_0

    .line 25
    .line 26
    move v1, v4

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    move v1, v3

    .line 29
    :goto_0
    or-int/2addr v1, v8

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    move v1, v8

    .line 32
    :goto_1
    and-int/lit8 v5, p9, 0x2

    .line 33
    .line 34
    if-eqz v5, :cond_3

    .line 35
    .line 36
    or-int/lit8 v1, v1, 0x30

    .line 37
    .line 38
    :cond_2
    move-object/from16 v6, p2

    .line 39
    .line 40
    goto :goto_3

    .line 41
    :cond_3
    and-int/lit8 v6, v8, 0x30

    .line 42
    .line 43
    if-nez v6, :cond_2

    .line 44
    .line 45
    move-object/from16 v6, p2

    .line 46
    .line 47
    invoke-virtual {v0, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v7

    .line 51
    if-eqz v7, :cond_4

    .line 52
    .line 53
    const/16 v7, 0x20

    .line 54
    .line 55
    goto :goto_2

    .line 56
    :cond_4
    const/16 v7, 0x10

    .line 57
    .line 58
    :goto_2
    or-int/2addr v1, v7

    .line 59
    :goto_3
    and-int/lit8 v7, p9, 0x4

    .line 60
    .line 61
    if-nez v7, :cond_5

    .line 62
    .line 63
    move-object/from16 v7, p3

    .line 64
    .line 65
    invoke-virtual {v0, v7}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result v9

    .line 69
    if-eqz v9, :cond_6

    .line 70
    .line 71
    const/16 v9, 0x100

    .line 72
    .line 73
    goto :goto_4

    .line 74
    :cond_5
    move-object/from16 v7, p3

    .line 75
    .line 76
    :cond_6
    const/16 v9, 0x80

    .line 77
    .line 78
    :goto_4
    or-int/2addr v1, v9

    .line 79
    and-int/lit8 v9, p9, 0x8

    .line 80
    .line 81
    if-eqz v9, :cond_7

    .line 82
    .line 83
    or-int/lit16 v1, v1, 0xc00

    .line 84
    .line 85
    move/from16 v10, p4

    .line 86
    .line 87
    goto :goto_6

    .line 88
    :cond_7
    move/from16 v10, p4

    .line 89
    .line 90
    invoke-virtual {v0, v10}, Lz0/q;->c(Z)Z

    .line 91
    .line 92
    .line 93
    move-result v11

    .line 94
    if-eqz v11, :cond_8

    .line 95
    .line 96
    const/16 v11, 0x800

    .line 97
    .line 98
    goto :goto_5

    .line 99
    :cond_8
    const/16 v11, 0x400

    .line 100
    .line 101
    :goto_5
    or-int/2addr v1, v11

    .line 102
    :goto_6
    and-int/lit8 v11, p9, 0x10

    .line 103
    .line 104
    if-eqz v11, :cond_a

    .line 105
    .line 106
    or-int/lit16 v1, v1, 0x6000

    .line 107
    .line 108
    :cond_9
    move-wide/from16 v12, p5

    .line 109
    .line 110
    goto :goto_8

    .line 111
    :cond_a
    and-int/lit16 v12, v8, 0x6000

    .line 112
    .line 113
    if-nez v12, :cond_9

    .line 114
    .line 115
    move-wide/from16 v12, p5

    .line 116
    .line 117
    invoke-virtual {v0, v12, v13}, Lz0/q;->f(J)Z

    .line 118
    .line 119
    .line 120
    move-result v14

    .line 121
    if-eqz v14, :cond_b

    .line 122
    .line 123
    const/16 v14, 0x4000

    .line 124
    .line 125
    goto :goto_7

    .line 126
    :cond_b
    const/16 v14, 0x2000

    .line 127
    .line 128
    :goto_7
    or-int/2addr v1, v14

    .line 129
    :goto_8
    const v14, 0x12493

    .line 130
    .line 131
    .line 132
    and-int/2addr v14, v1

    .line 133
    const v15, 0x12492

    .line 134
    .line 135
    .line 136
    const/16 v16, 0x0

    .line 137
    .line 138
    if-eq v14, v15, :cond_c

    .line 139
    .line 140
    const/4 v14, 0x1

    .line 141
    goto :goto_9

    .line 142
    :cond_c
    move/from16 v14, v16

    .line 143
    .line 144
    :goto_9
    and-int/lit8 v15, v1, 0x1

    .line 145
    .line 146
    invoke-virtual {v0, v15, v14}, Lz0/q;->s(IZ)Z

    .line 147
    .line 148
    .line 149
    move-result v14

    .line 150
    if-eqz v14, :cond_19

    .line 151
    .line 152
    invoke-virtual {v0}, Lz0/q;->z0()V

    .line 153
    .line 154
    .line 155
    and-int/lit8 v14, v8, 0x1

    .line 156
    .line 157
    if-eqz v14, :cond_e

    .line 158
    .line 159
    invoke-virtual {v0}, Lz0/q;->g0()Z

    .line 160
    .line 161
    .line 162
    move-result v14

    .line 163
    if-eqz v14, :cond_d

    .line 164
    .line 165
    goto :goto_a

    .line 166
    :cond_d
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 167
    .line 168
    .line 169
    and-int/lit8 v5, p9, 0x4

    .line 170
    .line 171
    if-eqz v5, :cond_12

    .line 172
    .line 173
    and-int/lit16 v1, v1, -0x381

    .line 174
    .line 175
    goto :goto_b

    .line 176
    :cond_e
    :goto_a
    if-eqz v5, :cond_f

    .line 177
    .line 178
    sget-object v5, LO0/i$a;->a:LO0/i$a;

    .line 179
    .line 180
    move-object v6, v5

    .line 181
    :cond_f
    and-int/lit8 v5, p9, 0x4

    .line 182
    .line 183
    if-eqz v5, :cond_10

    .line 184
    .line 185
    invoke-static {v0}, Lw0/y4;->d(Lz0/n;)Lw0/r4;

    .line 186
    .line 187
    .line 188
    move-result-object v5

    .line 189
    and-int/lit16 v1, v1, -0x381

    .line 190
    .line 191
    move-object v7, v5

    .line 192
    :cond_10
    if-eqz v9, :cond_11

    .line 193
    .line 194
    const/4 v10, 0x1

    .line 195
    :cond_11
    if-eqz v11, :cond_12

    .line 196
    .line 197
    sget-wide v11, Lw0/D4;->c:J

    .line 198
    .line 199
    move-wide v12, v11

    .line 200
    :cond_12
    :goto_b
    invoke-virtual {v0}, Lz0/q;->Z()V

    .line 201
    .line 202
    .line 203
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 204
    .line 205
    .line 206
    move-result-object v5

    .line 207
    sget-object v9, Lz0/n$a;->a:Lz0/n$a$a;

    .line 208
    .line 209
    if-ne v5, v9, :cond_13

    .line 210
    .line 211
    new-instance v5, LM0/q;

    .line 212
    .line 213
    invoke-direct {v5}, LM0/q;-><init>()V

    .line 214
    .line 215
    .line 216
    invoke-virtual {v0, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 217
    .line 218
    .line 219
    :cond_13
    check-cast v5, LM0/q;

    .line 220
    .line 221
    and-int/lit8 v1, v1, 0xe

    .line 222
    .line 223
    if-ne v1, v4, :cond_14

    .line 224
    .line 225
    const/4 v15, 0x1

    .line 226
    goto :goto_c

    .line 227
    :cond_14
    move/from16 v15, v16

    .line 228
    .line 229
    :goto_c
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 230
    .line 231
    .line 232
    move-result-object v1

    .line 233
    if-nez v15, :cond_15

    .line 234
    .line 235
    if-ne v1, v9, :cond_16

    .line 236
    .line 237
    :cond_15
    new-instance v1, Lw0/y4$a;

    .line 238
    .line 239
    const/4 v4, 0x0

    .line 240
    invoke-direct {v1, v2, v5, v4}, Lw0/y4$a;-><init>(LQ/k;LM0/q;Lkotlin/coroutines/Continuation;)V

    .line 241
    .line 242
    .line 243
    invoke-virtual {v0, v1}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 244
    .line 245
    .line 246
    :cond_16
    check-cast v1, Loi/p;

    .line 247
    .line 248
    invoke-static {v2, v1, v0}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 249
    .line 250
    .line 251
    invoke-virtual {v5}, LM0/q;->isEmpty()Z

    .line 252
    .line 253
    .line 254
    move-result v1

    .line 255
    if-nez v1, :cond_17

    .line 256
    .line 257
    invoke-static {v12, v13}, LO1/h;->c(J)F

    .line 258
    .line 259
    .line 260
    move-result v1

    .line 261
    int-to-float v4, v3

    .line 262
    div-float/2addr v1, v4

    .line 263
    const/4 v4, 0x0

    .line 264
    invoke-static {v1, v4, v3, v12, v13}, LO1/h;->a(FFIJ)J

    .line 265
    .line 266
    .line 267
    move-result-wide v3

    .line 268
    goto :goto_d

    .line 269
    :cond_17
    move-wide v3, v12

    .line 270
    :goto_d
    invoke-static {v3, v4, v6}, LS/f1;->o(JLO0/i;)LO0/i;

    .line 271
    .line 272
    .line 273
    move-result-object v1

    .line 274
    invoke-static {v1, v2}, LK/s0;->a(LO0/i;LQ/k;)LO0/i;

    .line 275
    .line 276
    .line 277
    move-result-object v1

    .line 278
    if-eqz v10, :cond_18

    .line 279
    .line 280
    iget-wide v3, v7, Lw0/r4;->a:J

    .line 281
    .line 282
    goto :goto_e

    .line 283
    :cond_18
    iget-wide v3, v7, Lw0/r4;->f:J

    .line 284
    .line 285
    :goto_e
    sget-object v5, Ly0/M;->k:Ly0/J;

    .line 286
    .line 287
    invoke-static {v5, v0}, Lw0/d4;->b(Ly0/J;Lz0/n;)LV0/f0;

    .line 288
    .line 289
    .line 290
    move-result-object v5

    .line 291
    invoke-static {v1, v3, v4, v5}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 292
    .line 293
    .line 294
    move-result-object v1

    .line 295
    invoke-static {v1, v0}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 296
    .line 297
    .line 298
    :goto_f
    move-object v3, v6

    .line 299
    move-object v4, v7

    .line 300
    move v5, v10

    .line 301
    move-wide v6, v12

    .line 302
    goto :goto_10

    .line 303
    :cond_19
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 304
    .line 305
    .line 306
    goto :goto_f

    .line 307
    :goto_10
    invoke-virtual {v0}, Lz0/q;->a0()Lz0/S0;

    .line 308
    .line 309
    .line 310
    move-result-object v10

    .line 311
    if-eqz v10, :cond_1a

    .line 312
    .line 313
    new-instance v0, Lw0/v4;

    .line 314
    .line 315
    move-object/from16 v1, p0

    .line 316
    .line 317
    move/from16 v9, p9

    .line 318
    .line 319
    invoke-direct/range {v0 .. v9}, Lw0/v4;-><init>(Lw0/y4;LQ/k;LO0/i;Lw0/r4;ZJII)V

    .line 320
    .line 321
    .line 322
    iput-object v0, v10, Lz0/S0;->d:Loi/p;

    .line 323
    .line 324
    :cond_1a
    return-void
.end method

.method public final b(Lw0/M4;LO0/i;ZLw0/r4;Loi/p;Loi/q;FFLz0/n;II)V
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lw0/M4;",
            "LO0/i;",
            "Z",
            "Lw0/r4;",
            "Loi/p<",
            "-",
            "LX0/e;",
            "-",
            "LU0/c;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/q<",
            "-",
            "LX0/e;",
            "-",
            "LU0/c;",
            "-",
            "LV0/y;",
            "Lkotlin/Unit;",
            ">;FF",
            "Lz0/n;",
            "II)V"
        }
    .end annotation

    .line 1
    move/from16 v4, p3

    .line 2
    .line 3
    move-object/from16 v5, p4

    .line 4
    .line 5
    move/from16 v12, p10

    .line 6
    .line 7
    const v0, 0x2fab503

    .line 8
    .line 9
    .line 10
    move-object/from16 v1, p9

    .line 11
    .line 12
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 13
    .line 14
    .line 15
    move-result-object v9

    .line 16
    and-int/lit8 v0, v12, 0x6

    .line 17
    .line 18
    move-object/from16 v1, p1

    .line 19
    .line 20
    if-nez v0, :cond_1

    .line 21
    .line 22
    invoke-virtual {v9, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    const/4 v0, 0x4

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 v0, 0x2

    .line 31
    :goto_0
    or-int/2addr v0, v12

    .line 32
    goto :goto_1

    .line 33
    :cond_1
    move v0, v12

    .line 34
    :goto_1
    and-int/lit8 v2, p11, 0x2

    .line 35
    .line 36
    if-eqz v2, :cond_3

    .line 37
    .line 38
    or-int/lit8 v0, v0, 0x30

    .line 39
    .line 40
    :cond_2
    move-object/from16 v3, p2

    .line 41
    .line 42
    goto :goto_3

    .line 43
    :cond_3
    and-int/lit8 v3, v12, 0x30

    .line 44
    .line 45
    if-nez v3, :cond_2

    .line 46
    .line 47
    move-object/from16 v3, p2

    .line 48
    .line 49
    invoke-virtual {v9, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result v6

    .line 53
    if-eqz v6, :cond_4

    .line 54
    .line 55
    const/16 v6, 0x20

    .line 56
    .line 57
    goto :goto_2

    .line 58
    :cond_4
    const/16 v6, 0x10

    .line 59
    .line 60
    :goto_2
    or-int/2addr v0, v6

    .line 61
    :goto_3
    and-int/lit16 v6, v12, 0x180

    .line 62
    .line 63
    const/16 v7, 0x100

    .line 64
    .line 65
    if-nez v6, :cond_6

    .line 66
    .line 67
    invoke-virtual {v9, v4}, Lz0/q;->c(Z)Z

    .line 68
    .line 69
    .line 70
    move-result v6

    .line 71
    if-eqz v6, :cond_5

    .line 72
    .line 73
    move v6, v7

    .line 74
    goto :goto_4

    .line 75
    :cond_5
    const/16 v6, 0x80

    .line 76
    .line 77
    :goto_4
    or-int/2addr v0, v6

    .line 78
    :cond_6
    and-int/lit16 v6, v12, 0xc00

    .line 79
    .line 80
    const/16 v8, 0x800

    .line 81
    .line 82
    if-nez v6, :cond_8

    .line 83
    .line 84
    invoke-virtual {v9, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    move-result v6

    .line 88
    if-eqz v6, :cond_7

    .line 89
    .line 90
    move v6, v8

    .line 91
    goto :goto_5

    .line 92
    :cond_7
    const/16 v6, 0x400

    .line 93
    .line 94
    :goto_5
    or-int/2addr v0, v6

    .line 95
    :cond_8
    and-int/lit16 v6, v12, 0x6000

    .line 96
    .line 97
    if-nez v6, :cond_b

    .line 98
    .line 99
    and-int/lit8 v6, p11, 0x10

    .line 100
    .line 101
    if-nez v6, :cond_9

    .line 102
    .line 103
    move-object/from16 v6, p5

    .line 104
    .line 105
    invoke-virtual {v9, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    move-result v10

    .line 109
    if-eqz v10, :cond_a

    .line 110
    .line 111
    const/16 v10, 0x4000

    .line 112
    .line 113
    goto :goto_6

    .line 114
    :cond_9
    move-object/from16 v6, p5

    .line 115
    .line 116
    :cond_a
    const/16 v10, 0x2000

    .line 117
    .line 118
    :goto_6
    or-int/2addr v0, v10

    .line 119
    goto :goto_7

    .line 120
    :cond_b
    move-object/from16 v6, p5

    .line 121
    .line 122
    :goto_7
    const/high16 v10, 0x30000

    .line 123
    .line 124
    or-int/2addr v10, v0

    .line 125
    and-int/lit8 v11, p11, 0x40

    .line 126
    .line 127
    if-eqz v11, :cond_d

    .line 128
    .line 129
    const/high16 v10, 0x1b0000

    .line 130
    .line 131
    or-int/2addr v10, v0

    .line 132
    :cond_c
    move/from16 v0, p7

    .line 133
    .line 134
    goto :goto_9

    .line 135
    :cond_d
    const/high16 v0, 0x180000

    .line 136
    .line 137
    and-int/2addr v0, v12

    .line 138
    if-nez v0, :cond_c

    .line 139
    .line 140
    move/from16 v0, p7

    .line 141
    .line 142
    invoke-virtual {v9, v0}, Lz0/q;->d(F)Z

    .line 143
    .line 144
    .line 145
    move-result v13

    .line 146
    if-eqz v13, :cond_e

    .line 147
    .line 148
    const/high16 v13, 0x100000

    .line 149
    .line 150
    goto :goto_8

    .line 151
    :cond_e
    const/high16 v13, 0x80000

    .line 152
    .line 153
    :goto_8
    or-int/2addr v10, v13

    .line 154
    :goto_9
    const/high16 v13, 0xc00000

    .line 155
    .line 156
    or-int/2addr v10, v13

    .line 157
    const/high16 v13, 0x6000000

    .line 158
    .line 159
    and-int/2addr v13, v12

    .line 160
    if-nez v13, :cond_10

    .line 161
    .line 162
    move-object/from16 v13, p0

    .line 163
    .line 164
    invoke-virtual {v9, v13}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 165
    .line 166
    .line 167
    move-result v14

    .line 168
    if-eqz v14, :cond_f

    .line 169
    .line 170
    const/high16 v14, 0x4000000

    .line 171
    .line 172
    goto :goto_a

    .line 173
    :cond_f
    const/high16 v14, 0x2000000

    .line 174
    .line 175
    :goto_a
    or-int/2addr v10, v14

    .line 176
    goto :goto_b

    .line 177
    :cond_10
    move-object/from16 v13, p0

    .line 178
    .line 179
    :goto_b
    const v14, 0x2492493

    .line 180
    .line 181
    .line 182
    and-int/2addr v14, v10

    .line 183
    const v15, 0x2492492

    .line 184
    .line 185
    .line 186
    const/16 v16, 0x0

    .line 187
    .line 188
    if-eq v14, v15, :cond_11

    .line 189
    .line 190
    const/4 v14, 0x1

    .line 191
    goto :goto_c

    .line 192
    :cond_11
    move/from16 v14, v16

    .line 193
    .line 194
    :goto_c
    and-int/lit8 v15, v10, 0x1

    .line 195
    .line 196
    invoke-virtual {v9, v15, v14}, Lz0/q;->s(IZ)Z

    .line 197
    .line 198
    .line 199
    move-result v14

    .line 200
    if-eqz v14, :cond_1f

    .line 201
    .line 202
    invoke-virtual {v9}, Lz0/q;->z0()V

    .line 203
    .line 204
    .line 205
    and-int/lit8 v14, v12, 0x1

    .line 206
    .line 207
    const v15, -0xe001

    .line 208
    .line 209
    .line 210
    if-eqz v14, :cond_14

    .line 211
    .line 212
    invoke-virtual {v9}, Lz0/q;->g0()Z

    .line 213
    .line 214
    .line 215
    move-result v14

    .line 216
    if-eqz v14, :cond_12

    .line 217
    .line 218
    goto :goto_d

    .line 219
    :cond_12
    invoke-virtual {v9}, Lz0/q;->I()V

    .line 220
    .line 221
    .line 222
    and-int/lit8 v2, p11, 0x10

    .line 223
    .line 224
    if-eqz v2, :cond_13

    .line 225
    .line 226
    and-int/2addr v10, v15

    .line 227
    :cond_13
    move/from16 v8, p8

    .line 228
    .line 229
    move v7, v0

    .line 230
    move-object v2, v3

    .line 231
    move-object v5, v6

    .line 232
    move-object/from16 v6, p6

    .line 233
    .line 234
    goto :goto_10

    .line 235
    :cond_14
    :goto_d
    if-eqz v2, :cond_15

    .line 236
    .line 237
    sget-object v2, LO0/i$a;->a:LO0/i$a;

    .line 238
    .line 239
    goto :goto_e

    .line 240
    :cond_15
    move-object v2, v3

    .line 241
    :goto_e
    and-int/lit8 v3, p11, 0x10

    .line 242
    .line 243
    sget-object v14, Lz0/n$a;->a:Lz0/n$a$a;

    .line 244
    .line 245
    if-eqz v3, :cond_1c

    .line 246
    .line 247
    and-int/lit16 v3, v10, 0x1c00

    .line 248
    .line 249
    xor-int/lit16 v3, v3, 0xc00

    .line 250
    .line 251
    if-le v3, v8, :cond_16

    .line 252
    .line 253
    invoke-virtual {v9, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 254
    .line 255
    .line 256
    move-result v3

    .line 257
    if-nez v3, :cond_17

    .line 258
    .line 259
    :cond_16
    and-int/lit16 v3, v10, 0xc00

    .line 260
    .line 261
    if-ne v3, v8, :cond_18

    .line 262
    .line 263
    :cond_17
    const/4 v3, 0x1

    .line 264
    goto :goto_f

    .line 265
    :cond_18
    move/from16 v3, v16

    .line 266
    .line 267
    :goto_f
    and-int/lit16 v6, v10, 0x380

    .line 268
    .line 269
    if-ne v6, v7, :cond_19

    .line 270
    .line 271
    const/16 v16, 0x1

    .line 272
    .line 273
    :cond_19
    or-int v3, v3, v16

    .line 274
    .line 275
    invoke-virtual {v9}, Lz0/q;->A()Ljava/lang/Object;

    .line 276
    .line 277
    .line 278
    move-result-object v6

    .line 279
    if-nez v3, :cond_1a

    .line 280
    .line 281
    if-ne v6, v14, :cond_1b

    .line 282
    .line 283
    :cond_1a
    new-instance v6, Lw0/t4;

    .line 284
    .line 285
    invoke-direct {v6, v5, v4}, Lw0/t4;-><init>(Lw0/r4;Z)V

    .line 286
    .line 287
    .line 288
    invoke-virtual {v9, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 289
    .line 290
    .line 291
    :cond_1b
    move-object v3, v6

    .line 292
    check-cast v3, Loi/p;

    .line 293
    .line 294
    and-int/2addr v10, v15

    .line 295
    move-object v6, v3

    .line 296
    :cond_1c
    invoke-virtual {v9}, Lz0/q;->A()Ljava/lang/Object;

    .line 297
    .line 298
    .line 299
    move-result-object v3

    .line 300
    if-ne v3, v14, :cond_1d

    .line 301
    .line 302
    sget-object v3, Lw0/y4$b;->a:Lw0/y4$b;

    .line 303
    .line 304
    invoke-virtual {v9, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 305
    .line 306
    .line 307
    :cond_1d
    check-cast v3, Loi/q;

    .line 308
    .line 309
    if-eqz v11, :cond_1e

    .line 310
    .line 311
    sget v0, Lw0/D4;->d:F

    .line 312
    .line 313
    :cond_1e
    sget v7, Lw0/D4;->e:F

    .line 314
    .line 315
    move-object v5, v6

    .line 316
    move v8, v7

    .line 317
    move v7, v0

    .line 318
    move-object v6, v3

    .line 319
    :goto_10
    invoke-virtual {v9}, Lz0/q;->Z()V

    .line 320
    .line 321
    .line 322
    and-int/lit8 v0, v10, 0xe

    .line 323
    .line 324
    const v3, 0x30000030

    .line 325
    .line 326
    .line 327
    or-int/2addr v0, v3

    .line 328
    shl-int/lit8 v3, v10, 0x3

    .line 329
    .line 330
    and-int/lit16 v11, v3, 0x380

    .line 331
    .line 332
    or-int/2addr v0, v11

    .line 333
    and-int/lit16 v11, v3, 0x1c00

    .line 334
    .line 335
    or-int/2addr v0, v11

    .line 336
    const v11, 0xe000

    .line 337
    .line 338
    .line 339
    and-int/2addr v11, v3

    .line 340
    or-int/2addr v0, v11

    .line 341
    const/high16 v11, 0x70000

    .line 342
    .line 343
    and-int/2addr v11, v3

    .line 344
    or-int/2addr v0, v11

    .line 345
    const/high16 v11, 0x380000

    .line 346
    .line 347
    and-int/2addr v11, v3

    .line 348
    or-int/2addr v0, v11

    .line 349
    const/high16 v11, 0x1c00000

    .line 350
    .line 351
    and-int/2addr v11, v3

    .line 352
    or-int/2addr v0, v11

    .line 353
    const/high16 v11, 0xe000000

    .line 354
    .line 355
    and-int/2addr v3, v11

    .line 356
    or-int/2addr v0, v3

    .line 357
    shr-int/lit8 v3, v10, 0x15

    .line 358
    .line 359
    and-int/lit8 v3, v3, 0x70

    .line 360
    .line 361
    or-int/lit8 v11, v3, 0x6

    .line 362
    .line 363
    move v10, v0

    .line 364
    move v3, v4

    .line 365
    move-object v0, v13

    .line 366
    move-object/from16 v4, p4

    .line 367
    .line 368
    invoke-virtual/range {v0 .. v11}, Lw0/y4;->c(Lw0/M4;LO0/i;ZLw0/r4;Loi/p;Loi/q;FFLz0/n;II)V

    .line 369
    .line 370
    .line 371
    move-object v3, v2

    .line 372
    move-object v0, v9

    .line 373
    move v9, v8

    .line 374
    move v8, v7

    .line 375
    move-object v7, v6

    .line 376
    move-object v6, v5

    .line 377
    goto :goto_11

    .line 378
    :cond_1f
    invoke-virtual {v9}, Lz0/q;->I()V

    .line 379
    .line 380
    .line 381
    move-object/from16 v7, p6

    .line 382
    .line 383
    move v8, v0

    .line 384
    move-object v0, v9

    .line 385
    move/from16 v9, p8

    .line 386
    .line 387
    :goto_11
    invoke-virtual {v0}, Lz0/q;->a0()Lz0/S0;

    .line 388
    .line 389
    .line 390
    move-result-object v13

    .line 391
    if-eqz v13, :cond_20

    .line 392
    .line 393
    new-instance v0, Lw0/u4;

    .line 394
    .line 395
    move-object/from16 v1, p0

    .line 396
    .line 397
    move-object/from16 v2, p1

    .line 398
    .line 399
    move/from16 v4, p3

    .line 400
    .line 401
    move-object/from16 v5, p4

    .line 402
    .line 403
    move/from16 v11, p11

    .line 404
    .line 405
    move v10, v12

    .line 406
    invoke-direct/range {v0 .. v11}, Lw0/u4;-><init>(Lw0/y4;Lw0/M4;LO0/i;ZLw0/r4;Loi/p;Loi/q;FFII)V

    .line 407
    .line 408
    .line 409
    iput-object v0, v13, Lz0/S0;->d:Loi/p;

    .line 410
    .line 411
    :cond_20
    return-void
.end method

.method public final c(Lw0/M4;LO0/i;ZLw0/r4;Loi/p;Loi/q;FFLz0/n;II)V
    .locals 25

    .line 1
    move-object/from16 v1, p1

    .line 2
    .line 3
    move-object/from16 v14, p2

    .line 4
    .line 5
    move/from16 v15, p3

    .line 6
    .line 7
    move-object/from16 v0, p4

    .line 8
    .line 9
    move/from16 v2, p10

    .line 10
    .line 11
    const v3, 0x7f37829    # 3.66332E-34f

    .line 12
    .line 13
    .line 14
    move-object/from16 v4, p9

    .line 15
    .line 16
    invoke-interface {v4, v3}, Lz0/n;->i(I)Lz0/q;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    and-int/lit8 v4, v2, 0x6

    .line 21
    .line 22
    const/4 v5, 0x2

    .line 23
    if-nez v4, :cond_1

    .line 24
    .line 25
    invoke-virtual {v3, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v4

    .line 29
    if-eqz v4, :cond_0

    .line 30
    .line 31
    const/4 v4, 0x4

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    move v4, v5

    .line 34
    :goto_0
    or-int/2addr v4, v2

    .line 35
    goto :goto_1

    .line 36
    :cond_1
    move v4, v2

    .line 37
    :goto_1
    and-int/lit8 v7, v2, 0x30

    .line 38
    .line 39
    if-nez v7, :cond_3

    .line 40
    .line 41
    const/high16 v7, 0x7fc00000    # Float.NaN

    .line 42
    .line 43
    invoke-virtual {v3, v7}, Lz0/q;->d(F)Z

    .line 44
    .line 45
    .line 46
    move-result v7

    .line 47
    if-eqz v7, :cond_2

    .line 48
    .line 49
    const/16 v7, 0x20

    .line 50
    .line 51
    goto :goto_2

    .line 52
    :cond_2
    const/16 v7, 0x10

    .line 53
    .line 54
    :goto_2
    or-int/2addr v4, v7

    .line 55
    :cond_3
    and-int/lit16 v7, v2, 0x180

    .line 56
    .line 57
    if-nez v7, :cond_5

    .line 58
    .line 59
    invoke-virtual {v3, v14}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v7

    .line 63
    if-eqz v7, :cond_4

    .line 64
    .line 65
    const/16 v7, 0x100

    .line 66
    .line 67
    goto :goto_3

    .line 68
    :cond_4
    const/16 v7, 0x80

    .line 69
    .line 70
    :goto_3
    or-int/2addr v4, v7

    .line 71
    :cond_5
    and-int/lit16 v7, v2, 0xc00

    .line 72
    .line 73
    if-nez v7, :cond_7

    .line 74
    .line 75
    invoke-virtual {v3, v15}, Lz0/q;->c(Z)Z

    .line 76
    .line 77
    .line 78
    move-result v7

    .line 79
    if-eqz v7, :cond_6

    .line 80
    .line 81
    const/16 v7, 0x800

    .line 82
    .line 83
    goto :goto_4

    .line 84
    :cond_6
    const/16 v7, 0x400

    .line 85
    .line 86
    :goto_4
    or-int/2addr v4, v7

    .line 87
    :cond_7
    and-int/lit16 v7, v2, 0x6000

    .line 88
    .line 89
    if-nez v7, :cond_9

    .line 90
    .line 91
    invoke-virtual {v3, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result v7

    .line 95
    if-eqz v7, :cond_8

    .line 96
    .line 97
    const/16 v7, 0x4000

    .line 98
    .line 99
    goto :goto_5

    .line 100
    :cond_8
    const/16 v7, 0x2000

    .line 101
    .line 102
    :goto_5
    or-int/2addr v4, v7

    .line 103
    :cond_9
    const/high16 v7, 0x30000

    .line 104
    .line 105
    and-int/2addr v7, v2

    .line 106
    move-object/from16 v12, p5

    .line 107
    .line 108
    if-nez v7, :cond_b

    .line 109
    .line 110
    invoke-virtual {v3, v12}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    move-result v7

    .line 114
    if-eqz v7, :cond_a

    .line 115
    .line 116
    const/high16 v7, 0x20000

    .line 117
    .line 118
    goto :goto_6

    .line 119
    :cond_a
    const/high16 v7, 0x10000

    .line 120
    .line 121
    :goto_6
    or-int/2addr v4, v7

    .line 122
    :cond_b
    const/high16 v7, 0x180000

    .line 123
    .line 124
    and-int/2addr v7, v2

    .line 125
    if-nez v7, :cond_d

    .line 126
    .line 127
    move-object/from16 v7, p6

    .line 128
    .line 129
    invoke-virtual {v3, v7}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 130
    .line 131
    .line 132
    move-result v11

    .line 133
    if-eqz v11, :cond_c

    .line 134
    .line 135
    const/high16 v11, 0x100000

    .line 136
    .line 137
    goto :goto_7

    .line 138
    :cond_c
    const/high16 v11, 0x80000

    .line 139
    .line 140
    :goto_7
    or-int/2addr v4, v11

    .line 141
    goto :goto_8

    .line 142
    :cond_d
    move-object/from16 v7, p6

    .line 143
    .line 144
    :goto_8
    const/high16 v11, 0xc00000

    .line 145
    .line 146
    and-int/2addr v11, v2

    .line 147
    if-nez v11, :cond_f

    .line 148
    .line 149
    move/from16 v11, p7

    .line 150
    .line 151
    invoke-virtual {v3, v11}, Lz0/q;->d(F)Z

    .line 152
    .line 153
    .line 154
    move-result v16

    .line 155
    if-eqz v16, :cond_e

    .line 156
    .line 157
    const/high16 v16, 0x800000

    .line 158
    .line 159
    goto :goto_9

    .line 160
    :cond_e
    const/high16 v16, 0x400000

    .line 161
    .line 162
    :goto_9
    or-int v4, v4, v16

    .line 163
    .line 164
    goto :goto_a

    .line 165
    :cond_f
    move/from16 v11, p7

    .line 166
    .line 167
    :goto_a
    const/high16 v16, 0x6000000

    .line 168
    .line 169
    and-int v16, v2, v16

    .line 170
    .line 171
    move/from16 v10, p8

    .line 172
    .line 173
    if-nez v16, :cond_11

    .line 174
    .line 175
    invoke-virtual {v3, v10}, Lz0/q;->d(F)Z

    .line 176
    .line 177
    .line 178
    move-result v17

    .line 179
    if-eqz v17, :cond_10

    .line 180
    .line 181
    const/high16 v17, 0x4000000

    .line 182
    .line 183
    goto :goto_b

    .line 184
    :cond_10
    const/high16 v17, 0x2000000

    .line 185
    .line 186
    :goto_b
    or-int v4, v4, v17

    .line 187
    .line 188
    :cond_11
    const/high16 v17, 0x30000000

    .line 189
    .line 190
    and-int v17, v2, v17

    .line 191
    .line 192
    const/4 v9, 0x0

    .line 193
    if-nez v17, :cond_13

    .line 194
    .line 195
    invoke-virtual {v3, v9}, Lz0/q;->c(Z)Z

    .line 196
    .line 197
    .line 198
    move-result v17

    .line 199
    if-eqz v17, :cond_12

    .line 200
    .line 201
    const/high16 v17, 0x20000000

    .line 202
    .line 203
    goto :goto_c

    .line 204
    :cond_12
    const/high16 v17, 0x10000000

    .line 205
    .line 206
    :goto_c
    or-int v4, v4, v17

    .line 207
    .line 208
    :cond_13
    and-int/lit8 v17, p11, 0x6

    .line 209
    .line 210
    if-nez v17, :cond_15

    .line 211
    .line 212
    invoke-virtual {v3, v9}, Lz0/q;->c(Z)Z

    .line 213
    .line 214
    .line 215
    move-result v17

    .line 216
    if-eqz v17, :cond_14

    .line 217
    .line 218
    const/16 v17, 0x4

    .line 219
    .line 220
    goto :goto_d

    .line 221
    :cond_14
    move/from16 v17, v5

    .line 222
    .line 223
    :goto_d
    or-int v17, p11, v17

    .line 224
    .line 225
    goto :goto_e

    .line 226
    :cond_15
    move/from16 v17, p11

    .line 227
    .line 228
    :goto_e
    const v18, 0x12492493

    .line 229
    .line 230
    .line 231
    and-int v6, v4, v18

    .line 232
    .line 233
    const v13, 0x12492492

    .line 234
    .line 235
    .line 236
    const/4 v8, 0x1

    .line 237
    if-ne v6, v13, :cond_17

    .line 238
    .line 239
    and-int/lit8 v6, v17, 0x3

    .line 240
    .line 241
    if-eq v6, v5, :cond_16

    .line 242
    .line 243
    goto :goto_f

    .line 244
    :cond_16
    move v5, v9

    .line 245
    goto :goto_10

    .line 246
    :cond_17
    :goto_f
    move v5, v8

    .line 247
    :goto_10
    and-int/lit8 v6, v4, 0x1

    .line 248
    .line 249
    invoke-virtual {v3, v6, v5}, Lz0/q;->s(IZ)Z

    .line 250
    .line 251
    .line 252
    move-result v5

    .line 253
    if-eqz v5, :cond_27

    .line 254
    .line 255
    invoke-virtual {v0, v15, v9}, Lw0/r4;->a(ZZ)J

    .line 256
    .line 257
    .line 258
    move-result-wide v5

    .line 259
    invoke-virtual {v0, v15, v8}, Lw0/r4;->a(ZZ)J

    .line 260
    .line 261
    .line 262
    move-result-wide v9

    .line 263
    if-eqz v15, :cond_18

    .line 264
    .line 265
    move-wide/from16 v20, v9

    .line 266
    .line 267
    iget-wide v8, v0, Lw0/r4;->e:J

    .line 268
    .line 269
    goto :goto_11

    .line 270
    :cond_18
    move-wide/from16 v20, v9

    .line 271
    .line 272
    iget-wide v8, v0, Lw0/r4;->j:J

    .line 273
    .line 274
    :goto_11
    if-eqz v15, :cond_19

    .line 275
    .line 276
    iget-wide v13, v0, Lw0/r4;->c:J

    .line 277
    .line 278
    goto :goto_12

    .line 279
    :cond_19
    iget-wide v13, v0, Lw0/r4;->h:J

    .line 280
    .line 281
    :goto_12
    iget-object v10, v1, Lw0/M4;->m:LO/D0;

    .line 282
    .line 283
    sget-object v0, LO/D0;->Vertical:LO/D0;

    .line 284
    .line 285
    const/high16 v2, 0x3f800000    # 1.0f

    .line 286
    .line 287
    if-ne v10, v0, :cond_1a

    .line 288
    .line 289
    sget v0, Lw0/D4;->a:F

    .line 290
    .line 291
    move-object/from16 v10, p2

    .line 292
    .line 293
    invoke-static {v10, v0}, LS/f1;->s(LO0/i;F)LO0/i;

    .line 294
    .line 295
    .line 296
    move-result-object v0

    .line 297
    invoke-static {v0, v2}, LS/f1;->c(LO0/i;F)LO0/i;

    .line 298
    .line 299
    .line 300
    move-result-object v0

    .line 301
    goto :goto_13

    .line 302
    :cond_1a
    move-object/from16 v10, p2

    .line 303
    .line 304
    invoke-static {v10, v2}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 305
    .line 306
    .line 307
    move-result-object v0

    .line 308
    sget v2, Lw0/D4;->a:F

    .line 309
    .line 310
    invoke-static {v0, v2}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 311
    .line 312
    .line 313
    move-result-object v0

    .line 314
    :goto_13
    sget-object v2, LO0/i$a;->a:LO0/i$a;

    .line 315
    .line 316
    move/from16 v22, v4

    .line 317
    .line 318
    and-int/lit8 v4, v22, 0x70

    .line 319
    .line 320
    const/16 v7, 0x20

    .line 321
    .line 322
    if-ne v4, v7, :cond_1b

    .line 323
    .line 324
    const/4 v7, 0x1

    .line 325
    goto :goto_14

    .line 326
    :cond_1b
    const/4 v7, 0x0

    .line 327
    :goto_14
    invoke-virtual {v3, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 328
    .line 329
    .line 330
    move-result v23

    .line 331
    or-int v7, v7, v23

    .line 332
    .line 333
    move/from16 v23, v7

    .line 334
    .line 335
    invoke-virtual {v3}, Lz0/q;->A()Ljava/lang/Object;

    .line 336
    .line 337
    .line 338
    move-result-object v7

    .line 339
    sget-object v10, Lz0/n$a;->a:Lz0/n$a$a;

    .line 340
    .line 341
    if-nez v23, :cond_1c

    .line 342
    .line 343
    if-ne v7, v10, :cond_1d

    .line 344
    .line 345
    :cond_1c
    new-instance v7, LU/C;

    .line 346
    .line 347
    const/4 v11, 0x1

    .line 348
    invoke-direct {v7, v1, v11}, LU/C;-><init>(Ljava/lang/Object;I)V

    .line 349
    .line 350
    .line 351
    invoke-virtual {v3, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 352
    .line 353
    .line 354
    :cond_1d
    check-cast v7, Loi/q;

    .line 355
    .line 356
    invoke-static {v2, v7}, Lm1/O;->a(LO0/i;Loi/q;)LO0/i;

    .line 357
    .line 358
    .line 359
    move-result-object v2

    .line 360
    invoke-interface {v0, v2}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 361
    .line 362
    .line 363
    move-result-object v0

    .line 364
    const/16 v7, 0x20

    .line 365
    .line 366
    if-ne v4, v7, :cond_1e

    .line 367
    .line 368
    const/4 v2, 0x1

    .line 369
    goto :goto_15

    .line 370
    :cond_1e
    const/4 v2, 0x0

    .line 371
    :goto_15
    invoke-virtual {v3, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 372
    .line 373
    .line 374
    move-result v4

    .line 375
    or-int/2addr v2, v4

    .line 376
    invoke-virtual {v3, v5, v6}, Lz0/q;->f(J)Z

    .line 377
    .line 378
    .line 379
    move-result v4

    .line 380
    or-int/2addr v2, v4

    .line 381
    move-object v4, v0

    .line 382
    move-wide/from16 v0, v20

    .line 383
    .line 384
    invoke-virtual {v3, v0, v1}, Lz0/q;->f(J)Z

    .line 385
    .line 386
    .line 387
    move-result v7

    .line 388
    or-int/2addr v2, v7

    .line 389
    invoke-virtual {v3, v8, v9}, Lz0/q;->f(J)Z

    .line 390
    .line 391
    .line 392
    move-result v7

    .line 393
    or-int/2addr v2, v7

    .line 394
    invoke-virtual {v3, v13, v14}, Lz0/q;->f(J)Z

    .line 395
    .line 396
    .line 397
    move-result v7

    .line 398
    or-int/2addr v2, v7

    .line 399
    const/high16 v7, 0x1c00000

    .line 400
    .line 401
    and-int v7, v22, v7

    .line 402
    .line 403
    const/high16 v11, 0x800000

    .line 404
    .line 405
    if-ne v7, v11, :cond_1f

    .line 406
    .line 407
    const/4 v7, 0x1

    .line 408
    goto :goto_16

    .line 409
    :cond_1f
    const/4 v7, 0x0

    .line 410
    :goto_16
    or-int/2addr v2, v7

    .line 411
    const/high16 v7, 0xe000000

    .line 412
    .line 413
    and-int v7, v22, v7

    .line 414
    .line 415
    const/high16 v11, 0x4000000

    .line 416
    .line 417
    if-ne v7, v11, :cond_20

    .line 418
    .line 419
    const/4 v7, 0x1

    .line 420
    goto :goto_17

    .line 421
    :cond_20
    const/4 v7, 0x0

    .line 422
    :goto_17
    or-int/2addr v2, v7

    .line 423
    const/high16 v7, 0x70000

    .line 424
    .line 425
    and-int v7, v22, v7

    .line 426
    .line 427
    const/high16 v11, 0x20000

    .line 428
    .line 429
    if-ne v7, v11, :cond_21

    .line 430
    .line 431
    const/4 v7, 0x1

    .line 432
    goto :goto_18

    .line 433
    :cond_21
    const/4 v7, 0x0

    .line 434
    :goto_18
    or-int/2addr v2, v7

    .line 435
    const/high16 v7, 0x380000

    .line 436
    .line 437
    and-int v7, v22, v7

    .line 438
    .line 439
    const/high16 v11, 0x100000

    .line 440
    .line 441
    if-ne v7, v11, :cond_22

    .line 442
    .line 443
    const/4 v7, 0x1

    .line 444
    goto :goto_19

    .line 445
    :cond_22
    const/4 v7, 0x0

    .line 446
    :goto_19
    or-int/2addr v2, v7

    .line 447
    const/high16 v7, 0x70000000

    .line 448
    .line 449
    and-int v7, v22, v7

    .line 450
    .line 451
    const/high16 v11, 0x20000000

    .line 452
    .line 453
    if-ne v7, v11, :cond_23

    .line 454
    .line 455
    const/4 v7, 0x1

    .line 456
    goto :goto_1a

    .line 457
    :cond_23
    const/4 v7, 0x0

    .line 458
    :goto_1a
    or-int/2addr v2, v7

    .line 459
    and-int/lit8 v7, v17, 0xe

    .line 460
    .line 461
    const/4 v11, 0x4

    .line 462
    if-ne v7, v11, :cond_24

    .line 463
    .line 464
    const/16 v19, 0x1

    .line 465
    .line 466
    goto :goto_1b

    .line 467
    :cond_24
    const/16 v19, 0x0

    .line 468
    .line 469
    :goto_1b
    or-int v2, v2, v19

    .line 470
    .line 471
    invoke-virtual {v3}, Lz0/q;->A()Ljava/lang/Object;

    .line 472
    .line 473
    .line 474
    move-result-object v7

    .line 475
    if-nez v2, :cond_25

    .line 476
    .line 477
    if-ne v7, v10, :cond_26

    .line 478
    .line 479
    :cond_25
    move-wide/from16 v20, v0

    .line 480
    .line 481
    goto :goto_1c

    .line 482
    :cond_26
    move-object v14, v3

    .line 483
    move-object/from16 v24, v4

    .line 484
    .line 485
    const/4 v15, 0x0

    .line 486
    goto :goto_1d

    .line 487
    :goto_1c
    new-instance v0, Lw0/w4;

    .line 488
    .line 489
    move-wide v10, v13

    .line 490
    move-object v14, v3

    .line 491
    move-wide v2, v5

    .line 492
    move-wide v6, v8

    .line 493
    move-wide v8, v10

    .line 494
    move-object/from16 v1, p1

    .line 495
    .line 496
    move-object/from16 v13, p6

    .line 497
    .line 498
    move/from16 v10, p7

    .line 499
    .line 500
    move/from16 v11, p8

    .line 501
    .line 502
    move-object/from16 v24, v4

    .line 503
    .line 504
    move-wide/from16 v4, v20

    .line 505
    .line 506
    const/4 v15, 0x0

    .line 507
    invoke-direct/range {v0 .. v13}, Lw0/w4;-><init>(Lw0/M4;JJJJFFLoi/p;Loi/q;)V

    .line 508
    .line 509
    .line 510
    invoke-virtual {v14, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 511
    .line 512
    .line 513
    move-object v7, v0

    .line 514
    :goto_1d
    check-cast v7, Loi/l;

    .line 515
    .line 516
    move-object/from16 v4, v24

    .line 517
    .line 518
    invoke-static {v4, v7, v14, v15}, LH1/n;->c(LO0/i;Loi/l;Lz0/n;I)V

    .line 519
    .line 520
    .line 521
    goto :goto_1e

    .line 522
    :cond_27
    move-object v14, v3

    .line 523
    invoke-virtual {v14}, Lz0/q;->I()V

    .line 524
    .line 525
    .line 526
    :goto_1e
    invoke-virtual {v14}, Lz0/q;->a0()Lz0/S0;

    .line 527
    .line 528
    .line 529
    move-result-object v12

    .line 530
    if-eqz v12, :cond_28

    .line 531
    .line 532
    new-instance v0, Lw0/x4;

    .line 533
    .line 534
    move-object/from16 v1, p0

    .line 535
    .line 536
    move-object/from16 v2, p1

    .line 537
    .line 538
    move-object/from16 v3, p2

    .line 539
    .line 540
    move/from16 v4, p3

    .line 541
    .line 542
    move-object/from16 v5, p4

    .line 543
    .line 544
    move-object/from16 v6, p5

    .line 545
    .line 546
    move-object/from16 v7, p6

    .line 547
    .line 548
    move/from16 v8, p7

    .line 549
    .line 550
    move/from16 v9, p8

    .line 551
    .line 552
    move/from16 v10, p10

    .line 553
    .line 554
    move/from16 v11, p11

    .line 555
    .line 556
    invoke-direct/range {v0 .. v11}, Lw0/x4;-><init>(Lw0/y4;Lw0/M4;LO0/i;ZLw0/r4;Loi/p;Loi/q;FFII)V

    .line 557
    .line 558
    .line 559
    iput-object v0, v12, Lz0/S0;->d:Loi/p;

    .line 560
    .line 561
    :cond_28
    return-void
.end method
