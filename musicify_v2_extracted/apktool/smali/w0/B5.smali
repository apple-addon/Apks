.class public final Lw0/B5;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Lw0/B5;

.field public static final b:F

.field public static final c:F

.field public static final d:F

.field public static final e:F


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lw0/B5;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lw0/B5;->a:Lw0/B5;

    .line 7
    .line 8
    const/16 v0, 0x38

    .line 9
    .line 10
    int-to-float v0, v0

    .line 11
    sput v0, Lw0/B5;->b:F

    .line 12
    .line 13
    const/16 v0, 0x118

    .line 14
    .line 15
    int-to-float v0, v0

    .line 16
    sput v0, Lw0/B5;->c:F

    .line 17
    .line 18
    const/4 v0, 0x1

    .line 19
    int-to-float v0, v0

    .line 20
    sput v0, Lw0/B5;->d:F

    .line 21
    .line 22
    const/4 v0, 0x2

    .line 23
    int-to-float v0, v0

    .line 24
    sput v0, Lw0/B5;->e:F

    .line 25
    .line 26
    return-void
.end method

.method public static c(Lz0/n;)Lw0/u5;
    .locals 2

    .line 1
    sget-object v0, Lw0/q0;->a:Lz0/E1;

    .line 2
    .line 3
    invoke-interface {p0, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lw0/o0;

    .line 8
    .line 9
    sget-object v1, Lp0/B0;->a:Lz0/T;

    .line 10
    .line 11
    invoke-interface {p0, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    check-cast p0, Lp0/A0;

    .line 16
    .line 17
    invoke-static {v0, p0}, Lw0/B5;->f(Lw0/o0;Lp0/A0;)Lw0/u5;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method

.method public static d(JJJJJJJJJJJJJJJJJLz0/n;II)Lw0/u5;
    .locals 90

    .line 1
    move-object/from16 v0, p34

    .line 2
    .line 3
    move/from16 v1, p35

    .line 4
    .line 5
    and-int/lit8 v2, v1, 0x1

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    sget-wide v2, LV0/y;->i:J

    .line 10
    .line 11
    move-wide v5, v2

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move-wide/from16 v5, p0

    .line 14
    .line 15
    :goto_0
    and-int/lit8 v2, v1, 0x2

    .line 16
    .line 17
    if-eqz v2, :cond_1

    .line 18
    .line 19
    sget-wide v2, LV0/y;->i:J

    .line 20
    .line 21
    move-wide v7, v2

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    move-wide/from16 v7, p2

    .line 24
    .line 25
    :goto_1
    sget-wide v9, LV0/y;->i:J

    .line 26
    .line 27
    and-int/lit8 v2, v1, 0x40

    .line 28
    .line 29
    if-eqz v2, :cond_2

    .line 30
    .line 31
    move-wide/from16 v17, v9

    .line 32
    .line 33
    goto :goto_2

    .line 34
    :cond_2
    move-wide/from16 v17, p8

    .line 35
    .line 36
    :goto_2
    and-int/lit16 v2, v1, 0x80

    .line 37
    .line 38
    if-eqz v2, :cond_3

    .line 39
    .line 40
    move-wide/from16 v19, v9

    .line 41
    .line 42
    goto :goto_3

    .line 43
    :cond_3
    move-wide/from16 v19, p10

    .line 44
    .line 45
    :goto_3
    and-int/lit16 v2, v1, 0x100

    .line 46
    .line 47
    if-eqz v2, :cond_4

    .line 48
    .line 49
    move-wide/from16 v21, v9

    .line 50
    .line 51
    goto :goto_4

    .line 52
    :cond_4
    move-wide/from16 v21, p12

    .line 53
    .line 54
    :goto_4
    and-int/lit16 v2, v1, 0x2000

    .line 55
    .line 56
    if-eqz v2, :cond_5

    .line 57
    .line 58
    move-wide/from16 v30, v9

    .line 59
    .line 60
    goto :goto_5

    .line 61
    :cond_5
    move-wide/from16 v30, p18

    .line 62
    .line 63
    :goto_5
    and-int/lit16 v2, v1, 0x4000

    .line 64
    .line 65
    if-eqz v2, :cond_6

    .line 66
    .line 67
    move-wide/from16 v32, v9

    .line 68
    .line 69
    goto :goto_6

    .line 70
    :cond_6
    move-wide/from16 v32, p20

    .line 71
    .line 72
    :goto_6
    const/high16 v2, 0x800000

    .line 73
    .line 74
    and-int/2addr v2, v1

    .line 75
    if-eqz v2, :cond_7

    .line 76
    .line 77
    move-wide/from16 v50, v9

    .line 78
    .line 79
    goto :goto_7

    .line 80
    :cond_7
    move-wide/from16 v50, p22

    .line 81
    .line 82
    :goto_7
    const/high16 v2, 0x1000000

    .line 83
    .line 84
    and-int/2addr v2, v1

    .line 85
    if-eqz v2, :cond_8

    .line 86
    .line 87
    move-wide/from16 v52, v9

    .line 88
    .line 89
    goto :goto_8

    .line 90
    :cond_8
    move-wide/from16 v52, p24

    .line 91
    .line 92
    :goto_8
    const/high16 v2, 0x8000000

    .line 93
    .line 94
    and-int/2addr v2, v1

    .line 95
    if-eqz v2, :cond_9

    .line 96
    .line 97
    move-wide/from16 v58, v9

    .line 98
    .line 99
    goto :goto_9

    .line 100
    :cond_9
    move-wide/from16 v58, p26

    .line 101
    .line 102
    :goto_9
    const/high16 v2, 0x10000000

    .line 103
    .line 104
    and-int/2addr v1, v2

    .line 105
    if-eqz v1, :cond_a

    .line 106
    .line 107
    move-wide/from16 v60, v9

    .line 108
    .line 109
    goto :goto_a

    .line 110
    :cond_a
    move-wide/from16 v60, p28

    .line 111
    .line 112
    :goto_a
    and-int/lit8 v1, p36, 0x10

    .line 113
    .line 114
    if-eqz v1, :cond_b

    .line 115
    .line 116
    move-wide/from16 v74, v9

    .line 117
    .line 118
    goto :goto_b

    .line 119
    :cond_b
    move-wide/from16 v74, p30

    .line 120
    .line 121
    :goto_b
    and-int/lit8 v1, p36, 0x20

    .line 122
    .line 123
    if-eqz v1, :cond_c

    .line 124
    .line 125
    move-wide/from16 v76, v9

    .line 126
    .line 127
    goto :goto_c

    .line 128
    :cond_c
    move-wide/from16 v76, p32

    .line 129
    .line 130
    :goto_c
    sget-object v1, Lw0/q0;->a:Lz0/E1;

    .line 131
    .line 132
    invoke-interface {v0, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    move-result-object v1

    .line 136
    check-cast v1, Lw0/o0;

    .line 137
    .line 138
    sget-object v2, Lp0/B0;->a:Lz0/T;

    .line 139
    .line 140
    invoke-interface {v0, v2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    check-cast v0, Lp0/A0;

    .line 145
    .line 146
    invoke-static {v1, v0}, Lw0/B5;->f(Lw0/o0;Lp0/A0;)Lw0/u5;

    .line 147
    .line 148
    .line 149
    move-result-object v4

    .line 150
    const/16 v25, 0x0

    .line 151
    .line 152
    move-wide v11, v9

    .line 153
    move-wide/from16 v23, v9

    .line 154
    .line 155
    move-wide/from16 v34, v9

    .line 156
    .line 157
    move-wide/from16 v36, v9

    .line 158
    .line 159
    move-wide/from16 v38, v9

    .line 160
    .line 161
    move-wide/from16 v40, v9

    .line 162
    .line 163
    move-wide/from16 v42, v9

    .line 164
    .line 165
    move-wide/from16 v44, v9

    .line 166
    .line 167
    move-wide/from16 v46, v9

    .line 168
    .line 169
    move-wide/from16 v48, v9

    .line 170
    .line 171
    move-wide/from16 v54, v9

    .line 172
    .line 173
    move-wide/from16 v56, v9

    .line 174
    .line 175
    move-wide/from16 v62, v9

    .line 176
    .line 177
    move-wide/from16 v64, v9

    .line 178
    .line 179
    move-wide/from16 v66, v9

    .line 180
    .line 181
    move-wide/from16 v68, v9

    .line 182
    .line 183
    move-wide/from16 v70, v9

    .line 184
    .line 185
    move-wide/from16 v72, v9

    .line 186
    .line 187
    move-wide/from16 v78, v9

    .line 188
    .line 189
    move-wide/from16 v80, v9

    .line 190
    .line 191
    move-wide/from16 v82, v9

    .line 192
    .line 193
    move-wide/from16 v84, v9

    .line 194
    .line 195
    move-wide/from16 v86, v9

    .line 196
    .line 197
    move-wide/from16 v88, v9

    .line 198
    .line 199
    move-wide/from16 v13, p4

    .line 200
    .line 201
    move-wide/from16 v15, p6

    .line 202
    .line 203
    move-wide/from16 v26, p14

    .line 204
    .line 205
    move-wide/from16 v28, p16

    .line 206
    .line 207
    invoke-virtual/range {v4 .. v89}, Lw0/u5;->a(JJJJJJJJJJLp0/A0;JJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJ)Lw0/u5;

    .line 208
    .line 209
    .line 210
    move-result-object v0

    .line 211
    return-object v0
.end method

.method public static e(Lw0/B5;)LS/T0;
    .locals 1

    .line 1
    sget v0, Lx0/G0;->a:F

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    new-instance p0, LS/T0;

    .line 7
    .line 8
    invoke-direct {p0, v0, v0, v0, v0}, LS/T0;-><init>(FFFF)V

    .line 9
    .line 10
    .line 11
    return-object p0
.end method

.method public static f(Lw0/o0;Lp0/A0;)Lw0/u5;
    .locals 89

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v0, Lw0/o0;->l0:Lw0/u5;

    .line 6
    .line 7
    if-eqz v2, :cond_1

    .line 8
    .line 9
    iget-object v3, v2, Lw0/u5;->k:Lp0/A0;

    .line 10
    .line 11
    invoke-static {v3, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v3

    .line 15
    if-eqz v3, :cond_0

    .line 16
    .line 17
    return-object v2

    .line 18
    :cond_0
    const-wide/16 v3, 0x0

    .line 19
    .line 20
    const/16 v5, -0x401

    .line 21
    .line 22
    invoke-static {v2, v3, v4, v1, v5}, Lw0/u5;->b(Lw0/u5;JLp0/A0;I)Lw0/u5;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    iput-object v1, v0, Lw0/o0;->l0:Lw0/u5;

    .line 27
    .line 28
    return-object v1

    .line 29
    :cond_1
    new-instance v1, Lw0/u5;

    .line 30
    .line 31
    sget-object v2, Ly0/t;->y:Ly0/m;

    .line 32
    .line 33
    invoke-static {v0, v2}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 34
    .line 35
    .line 36
    move-result-wide v2

    .line 37
    sget-object v4, Ly0/t;->D:Ly0/m;

    .line 38
    .line 39
    invoke-static {v0, v4}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 40
    .line 41
    .line 42
    move-result-wide v4

    .line 43
    sget-object v6, Ly0/t;->g:Ly0/m;

    .line 44
    .line 45
    invoke-static {v0, v6}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 46
    .line 47
    .line 48
    move-result-wide v7

    .line 49
    sget v9, Ly0/t;->h:F

    .line 50
    .line 51
    invoke-static {v7, v8, v9}, LV0/y;->b(JF)J

    .line 52
    .line 53
    .line 54
    move-result-wide v7

    .line 55
    sget-object v10, Ly0/t;->s:Ly0/m;

    .line 56
    .line 57
    invoke-static {v0, v10}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 58
    .line 59
    .line 60
    move-result-wide v10

    .line 61
    sget-object v12, Ly0/t;->c:Ly0/m;

    .line 62
    .line 63
    move-wide v13, v10

    .line 64
    invoke-static {v0, v12}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 65
    .line 66
    .line 67
    move-result-wide v10

    .line 68
    invoke-static {v0, v12}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 69
    .line 70
    .line 71
    move-result-wide v15

    .line 72
    move-wide/from16 v18, v15

    .line 73
    .line 74
    move-wide/from16 v16, v13

    .line 75
    .line 76
    invoke-static {v0, v12}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 77
    .line 78
    .line 79
    move-result-wide v14

    .line 80
    invoke-static {v0, v12}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 81
    .line 82
    .line 83
    move-result-wide v12

    .line 84
    move-object/from16 v20, v1

    .line 85
    .line 86
    sget-object v1, Ly0/t;->b:Ly0/m;

    .line 87
    .line 88
    invoke-static {v0, v1}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 89
    .line 90
    .line 91
    move-result-wide v21

    .line 92
    sget-object v1, Ly0/t;->r:Ly0/m;

    .line 93
    .line 94
    invoke-static {v0, v1}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 95
    .line 96
    .line 97
    move-result-wide v23

    .line 98
    sget-object v1, Ly0/t;->x:Ly0/m;

    .line 99
    .line 100
    invoke-static {v0, v1}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 101
    .line 102
    .line 103
    move-result-wide v25

    .line 104
    sget-object v1, Ly0/t;->a:Ly0/m;

    .line 105
    .line 106
    invoke-static {v0, v1}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 107
    .line 108
    .line 109
    move-result-wide v27

    .line 110
    sget-object v1, Ly0/t;->e:Ly0/m;

    .line 111
    .line 112
    move-wide/from16 v29, v2

    .line 113
    .line 114
    invoke-static {v0, v1}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 115
    .line 116
    .line 117
    move-result-wide v1

    .line 118
    sget v3, Ly0/t;->f:F

    .line 119
    .line 120
    invoke-static {v1, v2, v3}, LV0/y;->b(JF)J

    .line 121
    .line 122
    .line 123
    move-result-wide v1

    .line 124
    sget-object v3, Ly0/t;->q:Ly0/m;

    .line 125
    .line 126
    invoke-static {v0, v3}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 127
    .line 128
    .line 129
    move-result-wide v31

    .line 130
    sget-object v3, Ly0/t;->A:Ly0/m;

    .line 131
    .line 132
    invoke-static {v0, v3}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 133
    .line 134
    .line 135
    move-result-wide v33

    .line 136
    sget-object v3, Ly0/t;->I:Ly0/m;

    .line 137
    .line 138
    invoke-static {v0, v3}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 139
    .line 140
    .line 141
    move-result-wide v35

    .line 142
    sget-object v3, Ly0/t;->k:Ly0/m;

    .line 143
    .line 144
    move-wide/from16 v37, v1

    .line 145
    .line 146
    invoke-static {v0, v3}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 147
    .line 148
    .line 149
    move-result-wide v1

    .line 150
    sget v3, Ly0/t;->l:F

    .line 151
    .line 152
    invoke-static {v1, v2, v3}, LV0/y;->b(JF)J

    .line 153
    .line 154
    .line 155
    move-result-wide v1

    .line 156
    sget-object v3, Ly0/t;->u:Ly0/m;

    .line 157
    .line 158
    invoke-static {v0, v3}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 159
    .line 160
    .line 161
    move-result-wide v39

    .line 162
    sget-object v3, Ly0/t;->C:Ly0/m;

    .line 163
    .line 164
    invoke-static {v0, v3}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 165
    .line 166
    .line 167
    move-result-wide v41

    .line 168
    sget-object v3, Ly0/t;->K:Ly0/m;

    .line 169
    .line 170
    invoke-static {v0, v3}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 171
    .line 172
    .line 173
    move-result-wide v43

    .line 174
    sget-object v3, Ly0/t;->o:Ly0/m;

    .line 175
    .line 176
    move-wide/from16 v45, v1

    .line 177
    .line 178
    invoke-static {v0, v3}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 179
    .line 180
    .line 181
    move-result-wide v1

    .line 182
    sget v3, Ly0/t;->p:F

    .line 183
    .line 184
    invoke-static {v1, v2, v3}, LV0/y;->b(JF)J

    .line 185
    .line 186
    .line 187
    move-result-wide v1

    .line 188
    sget-object v3, Ly0/t;->w:Ly0/m;

    .line 189
    .line 190
    invoke-static {v0, v3}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 191
    .line 192
    .line 193
    move-result-wide v47

    .line 194
    sget-object v3, Ly0/t;->z:Ly0/m;

    .line 195
    .line 196
    invoke-static {v0, v3}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 197
    .line 198
    .line 199
    move-result-wide v49

    .line 200
    sget-object v3, Ly0/t;->H:Ly0/m;

    .line 201
    .line 202
    invoke-static {v0, v3}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 203
    .line 204
    .line 205
    move-result-wide v51

    .line 206
    sget-object v3, Ly0/t;->i:Ly0/m;

    .line 207
    .line 208
    move-wide/from16 v53, v1

    .line 209
    .line 210
    invoke-static {v0, v3}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 211
    .line 212
    .line 213
    move-result-wide v1

    .line 214
    sget v3, Ly0/t;->j:F

    .line 215
    .line 216
    invoke-static {v1, v2, v3}, LV0/y;->b(JF)J

    .line 217
    .line 218
    .line 219
    move-result-wide v1

    .line 220
    sget-object v3, Ly0/t;->t:Ly0/m;

    .line 221
    .line 222
    invoke-static {v0, v3}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 223
    .line 224
    .line 225
    move-result-wide v55

    .line 226
    sget-object v3, Ly0/t;->E:Ly0/m;

    .line 227
    .line 228
    move-wide/from16 v57, v16

    .line 229
    .line 230
    move-wide/from16 v59, v29

    .line 231
    .line 232
    move-wide/from16 v29, v31

    .line 233
    .line 234
    move-wide/from16 v31, v33

    .line 235
    .line 236
    move-wide/from16 v33, v35

    .line 237
    .line 238
    move-wide/from16 v35, v45

    .line 239
    .line 240
    move-wide/from16 v45, v47

    .line 241
    .line 242
    move-wide/from16 v47, v49

    .line 243
    .line 244
    move-wide/from16 v49, v51

    .line 245
    .line 246
    move-wide/from16 v51, v1

    .line 247
    .line 248
    move-wide/from16 v16, v12

    .line 249
    .line 250
    move-wide/from16 v12, v18

    .line 251
    .line 252
    move-object/from16 v1, v20

    .line 253
    .line 254
    move-wide/from16 v18, v21

    .line 255
    .line 256
    move-wide/from16 v20, v23

    .line 257
    .line 258
    move-wide/from16 v23, v25

    .line 259
    .line 260
    move-wide/from16 v25, v27

    .line 261
    .line 262
    move-wide/from16 v27, v37

    .line 263
    .line 264
    move-wide/from16 v37, v39

    .line 265
    .line 266
    move-wide/from16 v39, v41

    .line 267
    .line 268
    move-wide/from16 v41, v43

    .line 269
    .line 270
    move-wide/from16 v43, v53

    .line 271
    .line 272
    move-wide/from16 v53, v55

    .line 273
    .line 274
    invoke-static {v0, v3}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 275
    .line 276
    .line 277
    move-result-wide v55

    .line 278
    move-wide/from16 v61, v57

    .line 279
    .line 280
    invoke-static {v0, v3}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 281
    .line 282
    .line 283
    move-result-wide v57

    .line 284
    move-object/from16 v22, v1

    .line 285
    .line 286
    invoke-static {v0, v6}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 287
    .line 288
    .line 289
    move-result-wide v1

    .line 290
    invoke-static {v1, v2, v9}, LV0/y;->b(JF)J

    .line 291
    .line 292
    .line 293
    move-result-wide v1

    .line 294
    invoke-static {v0, v3}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 295
    .line 296
    .line 297
    move-result-wide v63

    .line 298
    sget-object v3, Ly0/t;->B:Ly0/m;

    .line 299
    .line 300
    invoke-static {v0, v3}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 301
    .line 302
    .line 303
    move-result-wide v65

    .line 304
    sget-object v3, Ly0/t;->J:Ly0/m;

    .line 305
    .line 306
    invoke-static {v0, v3}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 307
    .line 308
    .line 309
    move-result-wide v67

    .line 310
    sget-object v3, Ly0/t;->m:Ly0/m;

    .line 311
    .line 312
    move-wide/from16 v69, v1

    .line 313
    .line 314
    invoke-static {v0, v3}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 315
    .line 316
    .line 317
    move-result-wide v1

    .line 318
    sget v3, Ly0/t;->n:F

    .line 319
    .line 320
    invoke-static {v1, v2, v3}, LV0/y;->b(JF)J

    .line 321
    .line 322
    .line 323
    move-result-wide v1

    .line 324
    sget-object v3, Ly0/t;->v:Ly0/m;

    .line 325
    .line 326
    invoke-static {v0, v3}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 327
    .line 328
    .line 329
    move-result-wide v71

    .line 330
    sget-object v3, Ly0/t;->F:Ly0/m;

    .line 331
    .line 332
    move-wide/from16 v73, v59

    .line 333
    .line 334
    move-wide/from16 v59, v69

    .line 335
    .line 336
    move-wide/from16 v69, v71

    .line 337
    .line 338
    invoke-static {v0, v3}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 339
    .line 340
    .line 341
    move-result-wide v71

    .line 342
    move-wide/from16 v75, v73

    .line 343
    .line 344
    invoke-static {v0, v3}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 345
    .line 346
    .line 347
    move-result-wide v73

    .line 348
    move-wide/from16 v77, v1

    .line 349
    .line 350
    invoke-static {v0, v3}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 351
    .line 352
    .line 353
    move-result-wide v1

    .line 354
    invoke-static {v1, v2, v9}, LV0/y;->b(JF)J

    .line 355
    .line 356
    .line 357
    move-result-wide v1

    .line 358
    invoke-static {v0, v3}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 359
    .line 360
    .line 361
    move-result-wide v79

    .line 362
    sget-object v3, Ly0/t;->G:Ly0/m;

    .line 363
    .line 364
    move-wide/from16 v81, v61

    .line 365
    .line 366
    move-wide/from16 v61, v63

    .line 367
    .line 368
    move-wide/from16 v63, v65

    .line 369
    .line 370
    move-wide/from16 v65, v67

    .line 371
    .line 372
    move-wide/from16 v67, v77

    .line 373
    .line 374
    move-wide/from16 v77, v79

    .line 375
    .line 376
    invoke-static {v0, v3}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 377
    .line 378
    .line 379
    move-result-wide v79

    .line 380
    move-wide/from16 v83, v81

    .line 381
    .line 382
    invoke-static {v0, v3}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 383
    .line 384
    .line 385
    move-result-wide v81

    .line 386
    move-wide/from16 v85, v1

    .line 387
    .line 388
    invoke-static {v0, v3}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 389
    .line 390
    .line 391
    move-result-wide v1

    .line 392
    invoke-static {v1, v2, v9}, LV0/y;->b(JF)J

    .line 393
    .line 394
    .line 395
    move-result-wide v1

    .line 396
    invoke-static {v0, v3}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 397
    .line 398
    .line 399
    move-result-wide v87

    .line 400
    move-wide v6, v7

    .line 401
    move-wide/from16 v8, v83

    .line 402
    .line 403
    move-wide/from16 v83, v1

    .line 404
    .line 405
    move-object/from16 v1, v22

    .line 406
    .line 407
    move-wide/from16 v2, v75

    .line 408
    .line 409
    move-wide/from16 v75, v85

    .line 410
    .line 411
    move-wide/from16 v85, v87

    .line 412
    .line 413
    move-object/from16 v22, p1

    .line 414
    .line 415
    invoke-direct/range {v1 .. v86}, Lw0/u5;-><init>(JJJJJJJJJJLp0/A0;JJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJ)V

    .line 416
    .line 417
    .line 418
    iput-object v1, v0, Lw0/o0;->l0:Lw0/u5;

    .line 419
    .line 420
    return-object v1
.end method

.method public static g()LS/T0;
    .locals 4

    .line 1
    sget v0, Lx0/G0;->a:F

    .line 2
    .line 3
    sget v1, Lx0/G0;->d:F

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    int-to-float v2, v2

    .line 7
    new-instance v3, LS/T0;

    .line 8
    .line 9
    invoke-direct {v3, v0, v1, v0, v2}, LS/T0;-><init>(FFFF)V

    .line 10
    .line 11
    .line 12
    return-object v3
.end method


# virtual methods
.method public final a(ZZLQ/k;LO0/i$a;Lw0/u5;LV0/f0;FFLz0/n;II)V
    .locals 24

    .line 1
    move/from16 v1, p1

    .line 2
    .line 3
    move/from16 v2, p2

    .line 4
    .line 5
    move-object/from16 v4, p3

    .line 6
    .line 7
    move-object/from16 v6, p5

    .line 8
    .line 9
    move-object/from16 v5, p6

    .line 10
    .line 11
    move/from16 v10, p10

    .line 12
    .line 13
    move/from16 v11, p11

    .line 14
    .line 15
    const/16 v7, 0x80

    .line 16
    .line 17
    const v8, -0x30cbc77a    # -3.0236032E9f

    .line 18
    .line 19
    .line 20
    move-object/from16 v9, p9

    .line 21
    .line 22
    invoke-interface {v9, v8}, Lz0/n;->i(I)Lz0/q;

    .line 23
    .line 24
    .line 25
    move-result-object v8

    .line 26
    invoke-virtual {v8, v1}, Lz0/q;->c(Z)Z

    .line 27
    .line 28
    .line 29
    move-result v9

    .line 30
    if-eqz v9, :cond_0

    .line 31
    .line 32
    const/4 v9, 0x4

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const/4 v9, 0x2

    .line 35
    :goto_0
    or-int/2addr v9, v10

    .line 36
    invoke-virtual {v8, v2}, Lz0/q;->c(Z)Z

    .line 37
    .line 38
    .line 39
    move-result v12

    .line 40
    if-eqz v12, :cond_1

    .line 41
    .line 42
    const/16 v12, 0x20

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_1
    const/16 v12, 0x10

    .line 46
    .line 47
    :goto_1
    or-int/2addr v9, v12

    .line 48
    invoke-virtual {v8, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v12

    .line 52
    if-eqz v12, :cond_2

    .line 53
    .line 54
    const/16 v12, 0x100

    .line 55
    .line 56
    goto :goto_2

    .line 57
    :cond_2
    move v12, v7

    .line 58
    :goto_2
    or-int/2addr v9, v12

    .line 59
    and-int/lit8 v12, v11, 0x8

    .line 60
    .line 61
    if-eqz v12, :cond_4

    .line 62
    .line 63
    or-int/lit16 v9, v9, 0xc00

    .line 64
    .line 65
    :cond_3
    move-object/from16 v13, p4

    .line 66
    .line 67
    goto :goto_4

    .line 68
    :cond_4
    and-int/lit16 v13, v10, 0xc00

    .line 69
    .line 70
    if-nez v13, :cond_3

    .line 71
    .line 72
    move-object/from16 v13, p4

    .line 73
    .line 74
    invoke-virtual {v8, v13}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v14

    .line 78
    if-eqz v14, :cond_5

    .line 79
    .line 80
    const/16 v14, 0x800

    .line 81
    .line 82
    goto :goto_3

    .line 83
    :cond_5
    const/16 v14, 0x400

    .line 84
    .line 85
    :goto_3
    or-int/2addr v9, v14

    .line 86
    :goto_4
    invoke-virtual {v8, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v14

    .line 90
    if-eqz v14, :cond_6

    .line 91
    .line 92
    const/16 v14, 0x4000

    .line 93
    .line 94
    goto :goto_5

    .line 95
    :cond_6
    const/16 v14, 0x2000

    .line 96
    .line 97
    :goto_5
    or-int/2addr v9, v14

    .line 98
    invoke-virtual {v8, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 99
    .line 100
    .line 101
    move-result v14

    .line 102
    if-eqz v14, :cond_7

    .line 103
    .line 104
    const/high16 v14, 0x20000

    .line 105
    .line 106
    goto :goto_6

    .line 107
    :cond_7
    const/high16 v14, 0x10000

    .line 108
    .line 109
    :goto_6
    or-int/2addr v9, v14

    .line 110
    const/high16 v14, 0x180000

    .line 111
    .line 112
    and-int/2addr v14, v10

    .line 113
    if-nez v14, :cond_a

    .line 114
    .line 115
    and-int/lit8 v14, v11, 0x40

    .line 116
    .line 117
    if-nez v14, :cond_8

    .line 118
    .line 119
    move/from16 v14, p7

    .line 120
    .line 121
    invoke-virtual {v8, v14}, Lz0/q;->d(F)Z

    .line 122
    .line 123
    .line 124
    move-result v15

    .line 125
    if-eqz v15, :cond_9

    .line 126
    .line 127
    const/high16 v15, 0x100000

    .line 128
    .line 129
    goto :goto_7

    .line 130
    :cond_8
    move/from16 v14, p7

    .line 131
    .line 132
    :cond_9
    const/high16 v15, 0x80000

    .line 133
    .line 134
    :goto_7
    or-int/2addr v9, v15

    .line 135
    goto :goto_8

    .line 136
    :cond_a
    move/from16 v14, p7

    .line 137
    .line 138
    :goto_8
    const/high16 v15, 0xc00000

    .line 139
    .line 140
    and-int/2addr v15, v10

    .line 141
    if-nez v15, :cond_d

    .line 142
    .line 143
    and-int/lit16 v15, v11, 0x80

    .line 144
    .line 145
    if-nez v15, :cond_b

    .line 146
    .line 147
    move/from16 v15, p8

    .line 148
    .line 149
    invoke-virtual {v8, v15}, Lz0/q;->d(F)Z

    .line 150
    .line 151
    .line 152
    move-result v16

    .line 153
    if-eqz v16, :cond_c

    .line 154
    .line 155
    const/high16 v16, 0x800000

    .line 156
    .line 157
    goto :goto_9

    .line 158
    :cond_b
    move/from16 v15, p8

    .line 159
    .line 160
    :cond_c
    const/high16 v16, 0x400000

    .line 161
    .line 162
    :goto_9
    or-int v9, v9, v16

    .line 163
    .line 164
    goto :goto_a

    .line 165
    :cond_d
    move/from16 v15, p8

    .line 166
    .line 167
    :goto_a
    const v16, 0x2492493

    .line 168
    .line 169
    .line 170
    const/16 v17, 0x1

    .line 171
    .line 172
    and-int v3, v9, v16

    .line 173
    .line 174
    const v0, 0x2492492

    .line 175
    .line 176
    .line 177
    const/4 v7, 0x0

    .line 178
    if-eq v3, v0, :cond_e

    .line 179
    .line 180
    move/from16 v0, v17

    .line 181
    .line 182
    goto :goto_b

    .line 183
    :cond_e
    move v0, v7

    .line 184
    :goto_b
    and-int/lit8 v3, v9, 0x1

    .line 185
    .line 186
    invoke-virtual {v8, v3, v0}, Lz0/q;->s(IZ)Z

    .line 187
    .line 188
    .line 189
    move-result v0

    .line 190
    if-eqz v0, :cond_18

    .line 191
    .line 192
    invoke-virtual {v8}, Lz0/q;->z0()V

    .line 193
    .line 194
    .line 195
    and-int/lit8 v0, v10, 0x1

    .line 196
    .line 197
    const v3, -0x1c00001

    .line 198
    .line 199
    .line 200
    const v17, -0x380001

    .line 201
    .line 202
    .line 203
    if-eqz v0, :cond_12

    .line 204
    .line 205
    invoke-virtual {v8}, Lz0/q;->g0()Z

    .line 206
    .line 207
    .line 208
    move-result v0

    .line 209
    if-eqz v0, :cond_f

    .line 210
    .line 211
    goto :goto_c

    .line 212
    :cond_f
    invoke-virtual {v8}, Lz0/q;->I()V

    .line 213
    .line 214
    .line 215
    and-int/lit8 v0, v11, 0x40

    .line 216
    .line 217
    if-eqz v0, :cond_10

    .line 218
    .line 219
    and-int v9, v9, v17

    .line 220
    .line 221
    :cond_10
    const/16 v0, 0x80

    .line 222
    .line 223
    and-int/2addr v0, v11

    .line 224
    if-eqz v0, :cond_11

    .line 225
    .line 226
    and-int/2addr v9, v3

    .line 227
    :cond_11
    move v0, v7

    .line 228
    move v7, v15

    .line 229
    goto :goto_d

    .line 230
    :cond_12
    :goto_c
    if-eqz v12, :cond_13

    .line 231
    .line 232
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    .line 233
    .line 234
    move-object v13, v0

    .line 235
    :cond_13
    and-int/lit8 v0, v11, 0x40

    .line 236
    .line 237
    if-eqz v0, :cond_14

    .line 238
    .line 239
    and-int v9, v9, v17

    .line 240
    .line 241
    sget v0, Lw0/B5;->e:F

    .line 242
    .line 243
    move v14, v0

    .line 244
    :cond_14
    const/16 v0, 0x80

    .line 245
    .line 246
    and-int/2addr v0, v11

    .line 247
    if-eqz v0, :cond_11

    .line 248
    .line 249
    and-int/2addr v9, v3

    .line 250
    sget v0, Lw0/B5;->d:F

    .line 251
    .line 252
    move/from16 v23, v7

    .line 253
    .line 254
    move v7, v0

    .line 255
    move/from16 v0, v23

    .line 256
    .line 257
    :goto_d
    invoke-virtual {v8}, Lz0/q;->Z()V

    .line 258
    .line 259
    .line 260
    shr-int/lit8 v3, v9, 0x6

    .line 261
    .line 262
    and-int/lit8 v3, v3, 0xe

    .line 263
    .line 264
    invoke-static {v4, v8, v3}, LG4/L;->c(LQ/k;Lz0/n;I)Lz0/t0;

    .line 265
    .line 266
    .line 267
    move-result-object v3

    .line 268
    invoke-interface {v3}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 269
    .line 270
    .line 271
    move-result-object v3

    .line 272
    check-cast v3, Ljava/lang/Boolean;

    .line 273
    .line 274
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 275
    .line 276
    .line 277
    move-result v3

    .line 278
    if-nez v1, :cond_15

    .line 279
    .line 280
    iget-wide v0, v6, Lw0/u5;->g:J

    .line 281
    .line 282
    goto :goto_e

    .line 283
    :cond_15
    if-eqz v2, :cond_16

    .line 284
    .line 285
    iget-wide v0, v6, Lw0/u5;->h:J

    .line 286
    .line 287
    goto :goto_e

    .line 288
    :cond_16
    if-eqz v3, :cond_17

    .line 289
    .line 290
    iget-wide v0, v6, Lw0/u5;->e:J

    .line 291
    .line 292
    goto :goto_e

    .line 293
    :cond_17
    iget-wide v0, v6, Lw0/u5;->f:J

    .line 294
    .line 295
    :goto_e
    sget-object v3, Ly0/A;->FastEffects:Ly0/A;

    .line 296
    .line 297
    invoke-static {v3, v8}, Lw0/U2;->b(Ly0/A;Lz0/n;)LI/E;

    .line 298
    .line 299
    .line 300
    move-result-object v3

    .line 301
    invoke-static {v0, v1, v3, v8}, LH/W0;->a(JLI/E;Lz0/n;)Lz0/D1;

    .line 302
    .line 303
    .line 304
    move-result-object v18

    .line 305
    new-instance v17, Lw0/x5;

    .line 306
    .line 307
    const-class v19, Lz0/D1;

    .line 308
    .line 309
    const-string v20, "value"

    .line 310
    .line 311
    const-string v21, "getValue()Ljava/lang/Object;"

    .line 312
    .line 313
    const/16 v22, 0x0

    .line 314
    .line 315
    invoke-direct/range {v17 .. v22}, Lkotlin/jvm/internal/A;-><init>(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 316
    .line 317
    .line 318
    move-object/from16 v0, v17

    .line 319
    .line 320
    new-instance v1, Lw0/B5$a;

    .line 321
    .line 322
    invoke-direct {v1, v0}, Lw0/B5$a;-><init>(Lkotlin/jvm/internal/v;)V

    .line 323
    .line 324
    .line 325
    sget v0, Lx0/G0;->a:F

    .line 326
    .line 327
    new-instance v0, La9/c;

    .line 328
    .line 329
    const/4 v3, 0x2

    .line 330
    invoke-direct {v0, v5, v3, v1}, La9/c;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 331
    .line 332
    .line 333
    invoke-static {v13, v0}, LS0/l;->b(LO0/i;Loi/l;)LO0/i;

    .line 334
    .line 335
    .line 336
    move-result-object v9

    .line 337
    new-instance v0, Lw0/S1;

    .line 338
    .line 339
    move/from16 v1, p1

    .line 340
    .line 341
    move-object v3, v4

    .line 342
    move-object v4, v6

    .line 343
    move v6, v14

    .line 344
    const/4 v12, 0x0

    .line 345
    invoke-direct/range {v0 .. v7}, Lw0/S1;-><init>(ZZLQ/k;Lw0/u5;LV0/f0;FF)V

    .line 346
    .line 347
    .line 348
    invoke-interface {v9, v0}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 349
    .line 350
    .line 351
    move-result-object v0

    .line 352
    invoke-static {v0, v8, v12}, LS/l;->a(LO0/i;Lz0/n;I)V

    .line 353
    .line 354
    .line 355
    move v9, v7

    .line 356
    move-object v0, v8

    .line 357
    move v8, v6

    .line 358
    :goto_f
    move-object v5, v13

    .line 359
    goto :goto_10

    .line 360
    :cond_18
    invoke-virtual {v8}, Lz0/q;->I()V

    .line 361
    .line 362
    .line 363
    move-object v0, v8

    .line 364
    move v8, v14

    .line 365
    move v9, v15

    .line 366
    goto :goto_f

    .line 367
    :goto_10
    invoke-virtual {v0}, Lz0/q;->a0()Lz0/S0;

    .line 368
    .line 369
    .line 370
    move-result-object v12

    .line 371
    if-eqz v12, :cond_19

    .line 372
    .line 373
    new-instance v0, Lw0/v5;

    .line 374
    .line 375
    move-object/from16 v1, p0

    .line 376
    .line 377
    move/from16 v2, p1

    .line 378
    .line 379
    move/from16 v3, p2

    .line 380
    .line 381
    move-object/from16 v4, p3

    .line 382
    .line 383
    move-object/from16 v6, p5

    .line 384
    .line 385
    move-object/from16 v7, p6

    .line 386
    .line 387
    invoke-direct/range {v0 .. v11}, Lw0/v5;-><init>(Lw0/B5;ZZLQ/k;LO0/i$a;Lw0/u5;LV0/f0;FFII)V

    .line 388
    .line 389
    .line 390
    iput-object v0, v12, Lz0/S0;->d:Loi/p;

    .line 391
    .line 392
    :cond_19
    return-void
.end method

.method public final b(Ljava/lang/String;Loi/p;ZZLE1/Z;LQ/k;ZLH0/h;Loi/p;LH0/h;Loi/p;Loi/p;LV0/f0;Lw0/u5;LS/T0;LH0/h;Lz0/n;III)V
    .locals 35

    move-object/from16 v2, p1

    move-object/from16 v6, p5

    move/from16 v0, p18

    move/from16 v1, p20

    const v3, 0x6bb456c1

    move-object/from16 v4, p17

    .line 1
    invoke-interface {v4, v3}, Lz0/n;->i(I)Lz0/q;

    move-result-object v3

    and-int/lit8 v4, v0, 0x6

    if-nez v4, :cond_1

    invoke-virtual {v3, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_0

    const/4 v4, 0x4

    goto :goto_0

    :cond_0
    const/4 v4, 0x2

    :goto_0
    or-int/2addr v4, v0

    goto :goto_1

    :cond_1
    move v4, v0

    :goto_1
    and-int/lit8 v8, v0, 0x30

    if-nez v8, :cond_3

    move-object/from16 v8, p2

    invoke-virtual {v3, v8}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_2

    const/16 v11, 0x20

    goto :goto_2

    :cond_2
    const/16 v11, 0x10

    :goto_2
    or-int/2addr v4, v11

    goto :goto_3

    :cond_3
    move-object/from16 v8, p2

    :goto_3
    and-int/lit16 v11, v0, 0x180

    if-nez v11, :cond_5

    move/from16 v11, p3

    invoke-virtual {v3, v11}, Lz0/q;->c(Z)Z

    move-result v14

    if-eqz v14, :cond_4

    const/16 v14, 0x100

    goto :goto_4

    :cond_4
    const/16 v14, 0x80

    :goto_4
    or-int/2addr v4, v14

    goto :goto_5

    :cond_5
    move/from16 v11, p3

    :goto_5
    and-int/lit16 v14, v0, 0xc00

    const/16 v16, 0x400

    if-nez v14, :cond_7

    move/from16 v14, p4

    invoke-virtual {v3, v14}, Lz0/q;->c(Z)Z

    move-result v17

    if-eqz v17, :cond_6

    const/16 v17, 0x800

    goto :goto_6

    :cond_6
    move/from16 v17, v16

    :goto_6
    or-int v4, v4, v17

    goto :goto_7

    :cond_7
    move/from16 v14, p4

    :goto_7
    and-int/lit16 v5, v0, 0x6000

    const/16 v17, 0x2000

    if-nez v5, :cond_9

    invoke-virtual {v3, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_8

    const/16 v5, 0x4000

    goto :goto_8

    :cond_8
    move/from16 v5, v17

    :goto_8
    or-int/2addr v4, v5

    :cond_9
    const/high16 v5, 0x30000

    and-int/2addr v5, v0

    const/high16 v19, 0x20000

    const/high16 v20, 0x10000

    if-nez v5, :cond_b

    move-object/from16 v5, p6

    invoke-virtual {v3, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v21

    if-eqz v21, :cond_a

    move/from16 v21, v19

    goto :goto_9

    :cond_a
    move/from16 v21, v20

    :goto_9
    or-int v4, v4, v21

    goto :goto_a

    :cond_b
    move-object/from16 v5, p6

    :goto_a
    and-int/lit8 v21, v1, 0x40

    const/high16 v22, 0x80000

    const/high16 v23, 0x100000

    const/high16 v24, 0x180000

    if-eqz v21, :cond_c

    or-int v4, v4, v24

    move/from16 v10, p7

    goto :goto_c

    :cond_c
    and-int v24, v0, v24

    move/from16 v10, p7

    if-nez v24, :cond_e

    invoke-virtual {v3, v10}, Lz0/q;->c(Z)Z

    move-result v25

    if-eqz v25, :cond_d

    move/from16 v25, v23

    goto :goto_b

    :cond_d
    move/from16 v25, v22

    :goto_b
    or-int v4, v4, v25

    :cond_e
    :goto_c
    and-int/lit16 v12, v1, 0x80

    const/high16 v26, 0xc00000

    if-eqz v12, :cond_f

    or-int v4, v4, v26

    move-object/from16 v13, p8

    goto :goto_e

    :cond_f
    and-int v27, v0, v26

    move-object/from16 v13, p8

    if-nez v27, :cond_11

    invoke-virtual {v3, v13}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v28

    if-eqz v28, :cond_10

    const/high16 v28, 0x800000

    goto :goto_d

    :cond_10
    const/high16 v28, 0x400000

    :goto_d
    or-int v4, v4, v28

    :cond_11
    :goto_e
    and-int/lit16 v15, v1, 0x100

    const/high16 v29, 0x6000000

    if-eqz v15, :cond_12

    or-int v4, v4, v29

    move-object/from16 v9, p9

    goto :goto_10

    :cond_12
    and-int v29, v0, v29

    move-object/from16 v9, p9

    if-nez v29, :cond_14

    invoke-virtual {v3, v9}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v30

    if-eqz v30, :cond_13

    const/high16 v30, 0x4000000

    goto :goto_f

    :cond_13
    const/high16 v30, 0x2000000

    :goto_f
    or-int v4, v4, v30

    :cond_14
    :goto_10
    and-int/lit16 v7, v1, 0x200

    const/high16 v31, 0x30000000

    if-eqz v7, :cond_15

    or-int v4, v4, v31

    move-object/from16 v0, p10

    goto :goto_12

    :cond_15
    and-int v31, v0, v31

    move-object/from16 v0, p10

    if-nez v31, :cond_17

    invoke-virtual {v3, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v31

    if-eqz v31, :cond_16

    const/high16 v31, 0x20000000

    goto :goto_11

    :cond_16
    const/high16 v31, 0x10000000

    :goto_11
    or-int v4, v4, v31

    :cond_17
    :goto_12
    and-int/lit16 v0, v1, 0x400

    if-eqz v0, :cond_18

    const v31, 0x6000006

    move/from16 v32, v31

    move/from16 v31, v0

    move-object/from16 v0, p11

    goto :goto_14

    :cond_18
    and-int/lit8 v31, p19, 0x6

    if-nez v31, :cond_1a

    move/from16 v31, v0

    move-object/from16 v0, p11

    invoke-virtual {v3, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v32

    if-eqz v32, :cond_19

    const/16 v32, 0x4

    goto :goto_13

    :cond_19
    const/16 v32, 0x2

    :goto_13
    or-int v32, p19, v32

    goto :goto_14

    :cond_1a
    move/from16 v31, v0

    move-object/from16 v0, p11

    move/from16 v32, p19

    :goto_14
    and-int/lit16 v0, v1, 0x800

    if-eqz v0, :cond_1b

    or-int/lit8 v18, v32, 0x30

    move/from16 p17, v0

    :goto_15
    move/from16 v0, v18

    goto :goto_17

    :cond_1b
    move/from16 p17, v0

    move-object/from16 v0, p12

    invoke-virtual {v3, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v33

    if-eqz v33, :cond_1c

    const/16 v18, 0x20

    goto :goto_16

    :cond_1c
    const/16 v18, 0x10

    :goto_16
    or-int v18, v32, v18

    goto :goto_15

    :goto_17
    and-int/lit16 v5, v1, 0x1000

    move/from16 v18, v5

    const/4 v5, 0x0

    if-eqz v18, :cond_1d

    or-int/lit16 v0, v0, 0x180

    goto :goto_19

    :cond_1d
    invoke-virtual {v3, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v18

    if-eqz v18, :cond_1e

    const/16 v27, 0x100

    goto :goto_18

    :cond_1e
    const/16 v27, 0x80

    :goto_18
    or-int v0, v0, v27

    :goto_19
    and-int/lit16 v5, v1, 0x2000

    if-eqz v5, :cond_1f

    or-int/lit16 v0, v0, 0xc00

    const/4 v5, 0x0

    goto :goto_1b

    :cond_1f
    const/4 v5, 0x0

    invoke-virtual {v3, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v18

    if-eqz v18, :cond_20

    const/16 v28, 0x800

    goto :goto_1a

    :cond_20
    move/from16 v28, v16

    :goto_1a
    or-int v0, v0, v28

    :goto_1b
    and-int/lit16 v5, v1, 0x4000

    if-nez v5, :cond_21

    move-object/from16 v5, p13

    invoke-virtual {v3, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v16

    if-eqz v16, :cond_22

    const/16 v17, 0x4000

    goto :goto_1c

    :cond_21
    move-object/from16 v5, p13

    :cond_22
    :goto_1c
    or-int v0, v0, v17

    move/from16 v16, v0

    move-object/from16 v0, p14

    invoke-virtual {v3, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v17

    if-eqz v17, :cond_23

    goto :goto_1d

    :cond_23
    move/from16 v19, v20

    :goto_1d
    or-int v16, v16, v19

    and-int v17, v1, v20

    move-object/from16 v0, p15

    if-nez v17, :cond_24

    invoke-virtual {v3, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v17

    if-eqz v17, :cond_24

    move/from16 v22, v23

    :cond_24
    or-int v16, v16, v22

    or-int v16, v16, v26

    const v17, 0x12492493

    and-int v0, v4, v17

    const v5, 0x12492492

    move/from16 v17, v7

    if-ne v0, v5, :cond_26

    const v0, 0x2492493

    and-int v0, v16, v0

    const v5, 0x2492492

    if-eq v0, v5, :cond_25

    goto :goto_1e

    :cond_25
    const/4 v0, 0x0

    goto :goto_1f

    :cond_26
    :goto_1e
    const/4 v0, 0x1

    :goto_1f
    and-int/lit8 v5, v4, 0x1

    invoke-virtual {v3, v5, v0}, Lz0/q;->s(IZ)Z

    move-result v0

    if-eqz v0, :cond_39

    invoke-virtual {v3}, Lz0/q;->z0()V

    and-int/lit8 v0, p18, 0x1

    const v5, -0x380001

    const v22, -0xe001

    if-eqz v0, :cond_2a

    invoke-virtual {v3}, Lz0/q;->g0()Z

    move-result v0

    if-eqz v0, :cond_27

    goto :goto_20

    .line 2
    :cond_27
    invoke-virtual {v3}, Lz0/q;->I()V

    and-int/lit16 v0, v1, 0x4000

    if-eqz v0, :cond_28

    and-int v16, v16, v22

    :cond_28
    and-int v0, v1, v20

    if-eqz v0, :cond_29

    and-int v16, v16, v5

    :cond_29
    move-object/from16 v14, p11

    move-object/from16 v15, p12

    move-object/from16 v5, p13

    move-object/from16 v21, p15

    move-object/from16 v23, p16

    move-object v12, v9

    move-object v0, v13

    move-object/from16 v13, p10

    goto/16 :goto_27

    :cond_2a
    :goto_20
    if-eqz v21, :cond_2b

    const/4 v10, 0x0

    :cond_2b
    if-eqz v12, :cond_2c

    const/4 v13, 0x0

    :cond_2c
    if-eqz v15, :cond_2d

    const/4 v9, 0x0

    :cond_2d
    if-eqz v17, :cond_2e

    const/4 v0, 0x0

    goto :goto_21

    :cond_2e
    move-object/from16 v0, p10

    :goto_21
    if-eqz v31, :cond_2f

    const/4 v12, 0x0

    goto :goto_22

    :cond_2f
    move-object/from16 v12, p11

    :goto_22
    if-eqz p17, :cond_30

    const/4 v15, 0x0

    goto :goto_23

    :cond_30
    move-object/from16 v15, p12

    :goto_23
    move/from16 p17, v5

    and-int/lit16 v5, v1, 0x4000

    if-eqz v5, :cond_31

    .line 3
    sget-object v5, Ly0/t;->d:Ly0/J;

    .line 4
    invoke-static {v5, v3}, Lw0/d4;->b(Ly0/J;Lz0/n;)LV0/f0;

    move-result-object v5

    and-int v16, v16, v22

    goto :goto_24

    :cond_31
    move-object/from16 v5, p13

    :goto_24
    and-int v17, v1, v20

    if-eqz v17, :cond_33

    if-nez v13, :cond_32

    .line 5
    invoke-static/range {p0 .. p0}, Lw0/B5;->e(Lw0/B5;)LS/T0;

    move-result-object v17

    move-object/from16 p16, v0

    move-object/from16 v1, v17

    goto :goto_25

    .line 6
    :cond_32
    sget v7, Lx0/G0;->a:F

    move-object/from16 p16, v0

    .line 7
    sget v0, Lw0/I5;->a:F

    .line 8
    new-instance v1, LS/T0;

    invoke-direct {v1, v7, v0, v7, v0}, LS/T0;-><init>(FFFF)V

    :goto_25
    and-int v0, v16, p17

    move/from16 v16, v0

    goto :goto_26

    :cond_33
    move-object/from16 p16, v0

    move-object/from16 v1, p15

    .line 9
    :goto_26
    new-instance v0, Lw0/y5;

    move-object/from16 p10, p6

    move-object/from16 p11, p14

    move-object/from16 p7, v0

    move-object/from16 p12, v5

    move/from16 p9, v10

    move/from16 p8, v11

    invoke-direct/range {p7 .. p12}, Lw0/y5;-><init>(ZZLQ/k;Lw0/u5;LV0/f0;)V

    move/from16 v7, p9

    const v10, 0x18e8c5b6

    const/4 v11, 0x1

    invoke-static {v10, v11, v0, v3}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    move-result-object v0

    move-object/from16 v23, v0

    move-object/from16 v21, v1

    move v10, v7

    move-object v14, v12

    move-object v0, v13

    move-object/from16 v13, p16

    move-object v12, v9

    .line 10
    :goto_27
    invoke-virtual {v3}, Lz0/q;->Z()V

    and-int/lit8 v1, v4, 0xe

    const/4 v7, 0x4

    if-ne v1, v7, :cond_34

    const/4 v11, 0x1

    goto :goto_28

    :cond_34
    const/4 v11, 0x0

    :goto_28
    const v1, 0xe000

    and-int/2addr v1, v4

    const/16 v7, 0x4000

    if-ne v1, v7, :cond_35

    const/4 v1, 0x1

    goto :goto_29

    :cond_35
    const/4 v1, 0x0

    :goto_29
    or-int/2addr v1, v11

    .line 11
    invoke-virtual {v3}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v7

    if-nez v1, :cond_36

    .line 12
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    if-ne v7, v1, :cond_37

    .line 13
    :cond_36
    new-instance v1, Lz1/c;

    invoke-direct {v1, v2}, Lz1/c;-><init>(Ljava/lang/String;)V

    invoke-interface {v6, v1}, LE1/Z;->a(Lz1/c;)LE1/Y;

    move-result-object v7

    .line 14
    invoke-virtual {v3, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 15
    :cond_37
    check-cast v7, LE1/Y;

    .line 16
    iget-object v1, v7, LE1/Y;->a:Lz1/c;

    .line 17
    iget-object v1, v1, Lz1/c;->b:Ljava/lang/String;

    .line 18
    sget-object v7, Lx0/H0;->Filled:Lx0/H0;

    move/from16 v19, v10

    const/4 v11, 0x1

    .line 19
    new-instance v10, Lw0/J5$b;

    const/4 v9, 0x0

    invoke-direct {v10, v9}, Lw0/J5$b;-><init>(I)V

    if-nez v0, :cond_38

    const v11, -0x50a724b7

    .line 20
    invoke-virtual {v3, v11}, Lz0/q;->P(I)V

    .line 21
    invoke-virtual {v3, v9}, Lz0/q;->Y(Z)V

    move-object/from16 p8, v0

    const/4 v11, 0x0

    goto :goto_2a

    :cond_38
    const v11, -0x50a724b6

    .line 22
    invoke-virtual {v3, v11}, Lz0/q;->P(I)V

    new-instance v11, Lw0/z5;

    invoke-direct {v11, v0}, Lw0/z5;-><init>(Loi/p;)V

    const v9, 0x422a2601

    move-object/from16 p8, v0

    const/4 v0, 0x1

    invoke-static {v9, v0, v11, v3}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    move-result-object v0

    const/4 v9, 0x0

    .line 23
    invoke-virtual {v3, v9}, Lz0/q;->Y(Z)V

    move-object v11, v0

    :goto_2a
    shl-int/lit8 v0, v4, 0x3

    and-int/lit16 v0, v0, 0x380

    or-int/lit8 v0, v0, 0x6

    shr-int/lit8 v9, v4, 0x9

    const/high16 v17, 0x70000

    and-int v17, v9, v17

    or-int v0, v0, v17

    const/high16 v17, 0x380000

    and-int v17, v9, v17

    or-int v0, v0, v17

    shl-int/lit8 v17, v16, 0x15

    const/high16 v18, 0x1c00000

    and-int v18, v17, v18

    or-int v0, v0, v18

    const/high16 v18, 0xe000000

    and-int v18, v17, v18

    or-int v0, v0, v18

    const/high16 v18, 0x70000000

    and-int v17, v17, v18

    or-int v25, v0, v17

    shr-int/lit8 v0, v16, 0x9

    and-int/lit8 v0, v0, 0xe

    shr-int/lit8 v17, v4, 0x6

    and-int/lit8 v17, v17, 0x70

    or-int v0, v0, v17

    move/from16 p7, v0

    and-int/lit16 v0, v4, 0x380

    or-int v0, p7, v0

    and-int/lit16 v9, v9, 0x1c00

    or-int/2addr v0, v9

    const v9, 0xe000

    shr-int/lit8 v4, v4, 0x3

    and-int/2addr v4, v9

    or-int/2addr v0, v4

    shr-int/lit8 v4, v16, 0x3

    const/high16 v9, 0x70000

    and-int/2addr v4, v9

    or-int/2addr v0, v4

    shl-int/lit8 v4, v16, 0x3

    const/high16 v9, 0x380000

    and-int/2addr v4, v9

    or-int/2addr v0, v4

    or-int v26, v0, v26

    const/16 v16, 0x0

    move/from16 v18, p3

    move/from16 v17, p4

    move-object/from16 v20, p6

    move-object/from16 v22, p14

    move-object/from16 v24, v3

    move-object v9, v8

    move-object v8, v1

    .line 24
    invoke-static/range {v7 .. v26}, Lx0/G0;->a(Lx0/H0;Ljava/lang/CharSequence;Loi/p;Lw0/J5$b;LH0/h;Loi/p;LH0/h;Loi/p;Loi/p;LH0/h;ZZZLQ/k;LS/T0;Lw0/u5;LH0/h;Lz0/n;II)V

    move-object/from16 v9, p8

    move-object v10, v12

    move-object v11, v13

    move-object v12, v14

    move-object v13, v15

    move/from16 v8, v19

    move-object/from16 v16, v21

    move-object/from16 v17, v23

    move-object v14, v5

    goto :goto_2b

    :cond_39
    move-object/from16 v24, v3

    .line 25
    invoke-virtual/range {v24 .. v24}, Lz0/q;->I()V

    move-object/from16 v11, p10

    move-object/from16 v12, p11

    move-object/from16 v14, p13

    move-object/from16 v16, p15

    move-object/from16 v17, p16

    move v8, v10

    move-object v10, v9

    move-object v9, v13

    move-object/from16 v13, p12

    .line 26
    :goto_2b
    invoke-virtual/range {v24 .. v24}, Lz0/q;->a0()Lz0/S0;

    move-result-object v0

    if-eqz v0, :cond_3a

    move-object v1, v0

    new-instance v0, Lw0/w5;

    move-object/from16 v3, p2

    move/from16 v4, p3

    move/from16 v5, p4

    move-object/from16 v7, p6

    move-object/from16 v15, p14

    move/from16 v18, p18

    move/from16 v19, p19

    move/from16 v20, p20

    move-object/from16 v34, v1

    move-object/from16 v1, p0

    invoke-direct/range {v0 .. v20}, Lw0/w5;-><init>(Lw0/B5;Ljava/lang/String;Loi/p;ZZLE1/Z;LQ/k;ZLH0/h;Loi/p;LH0/h;Loi/p;Loi/p;LV0/f0;Lw0/u5;LS/T0;LH0/h;III)V

    move-object/from16 v1, v34

    .line 27
    iput-object v0, v1, Lz0/S0;->d:Loi/p;

    :cond_3a
    return-void
.end method
