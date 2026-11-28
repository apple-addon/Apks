.class public final Lu0/h;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:F

.field public static final b:La0/g;

.field public static final c:F

.field public static final d:F

.field public static final e:F

.field public static final f:F

.field public static final g:F

.field public static final h:LI/R0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/R0<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    const/16 v0, 0x28

    .line 2
    .line 3
    int-to-float v0, v0

    .line 4
    sput v0, Lu0/h;->a:F

    .line 5
    .line 6
    sget-object v0, La0/h;->a:La0/g;

    .line 7
    .line 8
    sput-object v0, Lu0/h;->b:La0/g;

    .line 9
    .line 10
    const-wide/high16 v0, 0x401e000000000000L    # 7.5

    .line 11
    .line 12
    double-to-float v0, v0

    .line 13
    sput v0, Lu0/h;->c:F

    .line 14
    .line 15
    const-wide/high16 v0, 0x4004000000000000L    # 2.5

    .line 16
    .line 17
    double-to-float v0, v0

    .line 18
    sput v0, Lu0/h;->d:F

    .line 19
    .line 20
    const/16 v0, 0xa

    .line 21
    .line 22
    int-to-float v0, v0

    .line 23
    sput v0, Lu0/h;->e:F

    .line 24
    .line 25
    const/4 v0, 0x5

    .line 26
    int-to-float v0, v0

    .line 27
    sput v0, Lu0/h;->f:F

    .line 28
    .line 29
    const/4 v0, 0x6

    .line 30
    int-to-float v0, v0

    .line 31
    sput v0, Lu0/h;->g:F

    .line 32
    .line 33
    sget-object v0, LI/D;->d:LI/C;

    .line 34
    .line 35
    const/16 v1, 0x12c

    .line 36
    .line 37
    const/4 v2, 0x0

    .line 38
    const/4 v3, 0x2

    .line 39
    invoke-static {v1, v2, v0, v3}, LI/m;->f(IILI/B;I)LI/R0;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    sput-object v0, Lu0/h;->h:LI/R0;

    .line 44
    .line 45
    return-void
.end method

.method public static final a(Lu0/m;JLO0/i;Lz0/n;I)V
    .locals 16

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    const v0, -0x1cf807d5

    .line 4
    .line 5
    .line 6
    move-object/from16 v2, p4

    .line 7
    .line 8
    invoke-interface {v2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 9
    .line 10
    .line 11
    move-result-object v5

    .line 12
    invoke-virtual {v5, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    const/4 v0, 0x4

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v0, 0x2

    .line 21
    :goto_0
    or-int v0, p5, v0

    .line 22
    .line 23
    move-wide/from16 v8, p1

    .line 24
    .line 25
    invoke-virtual {v5, v8, v9}, Lz0/q;->f(J)Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    const/16 v10, 0x20

    .line 30
    .line 31
    if-eqz v2, :cond_1

    .line 32
    .line 33
    move v2, v10

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    const/16 v2, 0x10

    .line 36
    .line 37
    :goto_1
    or-int/2addr v0, v2

    .line 38
    and-int/lit16 v2, v0, 0x93

    .line 39
    .line 40
    const/16 v3, 0x92

    .line 41
    .line 42
    const/4 v11, 0x1

    .line 43
    const/4 v12, 0x0

    .line 44
    if-eq v2, v3, :cond_2

    .line 45
    .line 46
    move v2, v11

    .line 47
    goto :goto_2

    .line 48
    :cond_2
    move v2, v12

    .line 49
    :goto_2
    and-int/lit8 v3, v0, 0x1

    .line 50
    .line 51
    invoke-virtual {v5, v3, v2}, Lz0/q;->s(IZ)Z

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    if-eqz v2, :cond_a

    .line 56
    .line 57
    invoke-virtual {v5}, Lz0/q;->A()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    sget-object v13, Lz0/n$a;->a:Lz0/n$a$a;

    .line 62
    .line 63
    if-ne v2, v13, :cond_3

    .line 64
    .line 65
    invoke-static {}, LV0/m;->a()LV0/k;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    invoke-virtual {v2, v11}, LV0/k;->y(I)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v5, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    :cond_3
    move-object v14, v2

    .line 76
    check-cast v14, LV0/X;

    .line 77
    .line 78
    invoke-virtual {v5, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    move-result v2

    .line 82
    invoke-virtual {v5}, Lz0/q;->A()Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v3

    .line 86
    if-nez v2, :cond_4

    .line 87
    .line 88
    if-ne v3, v13, :cond_5

    .line 89
    .line 90
    :cond_4
    new-instance v2, LO4/A;

    .line 91
    .line 92
    const/16 v3, 0x8

    .line 93
    .line 94
    invoke-direct {v2, v1, v3}, LO4/A;-><init>(Ljava/lang/Object;I)V

    .line 95
    .line 96
    .line 97
    invoke-static {v2}, LC4/f;->f(Loi/a;)Lz0/M;

    .line 98
    .line 99
    .line 100
    move-result-object v3

    .line 101
    invoke-virtual {v5, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    :cond_5
    check-cast v3, Lz0/D1;

    .line 105
    .line 106
    invoke-interface {v3}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v2

    .line 110
    check-cast v2, Ljava/lang/Number;

    .line 111
    .line 112
    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    .line 113
    .line 114
    .line 115
    move-result v2

    .line 116
    sget-object v3, Lu0/h;->h:LI/R0;

    .line 117
    .line 118
    const/4 v4, 0x0

    .line 119
    const/16 v6, 0x30

    .line 120
    .line 121
    const/16 v7, 0x1c

    .line 122
    .line 123
    invoke-static/range {v2 .. v7}, LI/g;->b(FLI/E;Ljava/lang/String;Lz0/n;II)Lz0/D1;

    .line 124
    .line 125
    .line 126
    move-result-object v2

    .line 127
    move-object v6, v5

    .line 128
    invoke-virtual {v6}, Lz0/q;->A()Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object v3

    .line 132
    if-ne v3, v13, :cond_6

    .line 133
    .line 134
    new-instance v3, LI/U0;

    .line 135
    .line 136
    const/16 v4, 0x8

    .line 137
    .line 138
    invoke-direct {v3, v4}, LI/U0;-><init>(I)V

    .line 139
    .line 140
    .line 141
    invoke-virtual {v6, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 142
    .line 143
    .line 144
    :cond_6
    check-cast v3, Loi/l;

    .line 145
    .line 146
    move-object/from16 v7, p3

    .line 147
    .line 148
    invoke-static {v7, v12, v3}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    .line 149
    .line 150
    .line 151
    move-result-object v15

    .line 152
    invoke-virtual {v6, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 153
    .line 154
    .line 155
    move-result v3

    .line 156
    invoke-virtual {v6, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 157
    .line 158
    .line 159
    move-result v4

    .line 160
    or-int/2addr v3, v4

    .line 161
    and-int/lit8 v0, v0, 0x70

    .line 162
    .line 163
    if-ne v0, v10, :cond_7

    .line 164
    .line 165
    goto :goto_3

    .line 166
    :cond_7
    move v11, v12

    .line 167
    :goto_3
    or-int v0, v3, v11

    .line 168
    .line 169
    invoke-virtual {v6, v14}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 170
    .line 171
    .line 172
    move-result v3

    .line 173
    or-int/2addr v0, v3

    .line 174
    invoke-virtual {v6}, Lz0/q;->A()Ljava/lang/Object;

    .line 175
    .line 176
    .line 177
    move-result-object v3

    .line 178
    if-nez v0, :cond_8

    .line 179
    .line 180
    if-ne v3, v13, :cond_9

    .line 181
    .line 182
    :cond_8
    new-instance v0, Lu0/f;

    .line 183
    .line 184
    move-wide v3, v8

    .line 185
    move-object v5, v14

    .line 186
    invoke-direct/range {v0 .. v5}, Lu0/f;-><init>(Lu0/m;Lz0/D1;JLV0/X;)V

    .line 187
    .line 188
    .line 189
    invoke-virtual {v6, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 190
    .line 191
    .line 192
    move-object v3, v0

    .line 193
    :cond_9
    check-cast v3, Loi/l;

    .line 194
    .line 195
    invoke-static {v15, v3, v6, v12}, LH1/n;->c(LO0/i;Loi/l;Lz0/n;I)V

    .line 196
    .line 197
    .line 198
    goto :goto_4

    .line 199
    :cond_a
    move-object/from16 v7, p3

    .line 200
    .line 201
    move-object v6, v5

    .line 202
    invoke-virtual {v6}, Lz0/q;->I()V

    .line 203
    .line 204
    .line 205
    :goto_4
    invoke-virtual {v6}, Lz0/q;->a0()Lz0/S0;

    .line 206
    .line 207
    .line 208
    move-result-object v6

    .line 209
    if-eqz v6, :cond_b

    .line 210
    .line 211
    new-instance v0, Lu0/g;

    .line 212
    .line 213
    move-object/from16 v1, p0

    .line 214
    .line 215
    move-wide/from16 v2, p1

    .line 216
    .line 217
    move/from16 v5, p5

    .line 218
    .line 219
    move-object v4, v7

    .line 220
    invoke-direct/range {v0 .. v5}, Lu0/g;-><init>(Lu0/m;JLO0/i;I)V

    .line 221
    .line 222
    .line 223
    iput-object v0, v6, Lz0/S0;->d:Loi/p;

    .line 224
    .line 225
    :cond_b
    return-void
.end method

.method public static final b(ZLu0/m;LO0/i;JJLz0/n;I)V
    .locals 25

    .line 1
    move/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v3, p2

    .line 6
    .line 7
    const v0, 0x1266a45c

    .line 8
    .line 9
    .line 10
    move-object/from16 v4, p7

    .line 11
    .line 12
    invoke-interface {v4, v0}, Lz0/n;->i(I)Lz0/q;

    .line 13
    .line 14
    .line 15
    move-result-object v8

    .line 16
    invoke-virtual {v8, v1}, Lz0/q;->c(Z)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    const/4 v4, 0x4

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    move v0, v4

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 v0, 0x2

    .line 26
    :goto_0
    or-int v0, p8, v0

    .line 27
    .line 28
    invoke-virtual {v8, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v5

    .line 32
    if-eqz v5, :cond_1

    .line 33
    .line 34
    const/16 v5, 0x20

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_1
    const/16 v5, 0x10

    .line 38
    .line 39
    :goto_1
    or-int/2addr v0, v5

    .line 40
    invoke-virtual {v8, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v5

    .line 44
    if-eqz v5, :cond_2

    .line 45
    .line 46
    const/16 v5, 0x100

    .line 47
    .line 48
    goto :goto_2

    .line 49
    :cond_2
    const/16 v5, 0x80

    .line 50
    .line 51
    :goto_2
    or-int/2addr v0, v5

    .line 52
    const v5, 0x32400

    .line 53
    .line 54
    .line 55
    or-int/2addr v0, v5

    .line 56
    const v5, 0x12493

    .line 57
    .line 58
    .line 59
    and-int/2addr v5, v0

    .line 60
    const v6, 0x12492

    .line 61
    .line 62
    .line 63
    const/4 v10, 0x0

    .line 64
    if-eq v5, v6, :cond_3

    .line 65
    .line 66
    const/4 v5, 0x1

    .line 67
    goto :goto_3

    .line 68
    :cond_3
    move v5, v10

    .line 69
    :goto_3
    and-int/lit8 v6, v0, 0x1

    .line 70
    .line 71
    invoke-virtual {v8, v6, v5}, Lz0/q;->s(IZ)Z

    .line 72
    .line 73
    .line 74
    move-result v5

    .line 75
    if-eqz v5, :cond_f

    .line 76
    .line 77
    invoke-virtual {v8}, Lz0/q;->z0()V

    .line 78
    .line 79
    .line 80
    and-int/lit8 v5, p8, 0x1

    .line 81
    .line 82
    const v6, -0xfc01

    .line 83
    .line 84
    .line 85
    if-eqz v5, :cond_5

    .line 86
    .line 87
    invoke-virtual {v8}, Lz0/q;->g0()Z

    .line 88
    .line 89
    .line 90
    move-result v5

    .line 91
    if-eqz v5, :cond_4

    .line 92
    .line 93
    goto :goto_4

    .line 94
    :cond_4
    invoke-virtual {v8}, Lz0/q;->I()V

    .line 95
    .line 96
    .line 97
    and-int/2addr v0, v6

    .line 98
    move-wide/from16 v5, p3

    .line 99
    .line 100
    move-wide/from16 v13, p5

    .line 101
    .line 102
    goto :goto_5

    .line 103
    :cond_5
    :goto_4
    sget-object v5, Lq0/p;->a:Lz0/E1;

    .line 104
    .line 105
    invoke-virtual {v8, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v5

    .line 109
    check-cast v5, Lq0/o;

    .line 110
    .line 111
    invoke-virtual {v5}, Lq0/o;->c()J

    .line 112
    .line 113
    .line 114
    move-result-wide v13

    .line 115
    invoke-static {v13, v14, v8}, Lq0/p;->a(JLz0/n;)J

    .line 116
    .line 117
    .line 118
    move-result-wide v15

    .line 119
    and-int/2addr v0, v6

    .line 120
    move-wide v5, v13

    .line 121
    move-wide v13, v15

    .line 122
    :goto_5
    invoke-virtual {v8}, Lz0/q;->Z()V

    .line 123
    .line 124
    .line 125
    and-int/lit8 v0, v0, 0xe

    .line 126
    .line 127
    if-ne v0, v4, :cond_6

    .line 128
    .line 129
    const/4 v4, 0x1

    .line 130
    goto :goto_6

    .line 131
    :cond_6
    move v4, v10

    .line 132
    :goto_6
    invoke-virtual {v8, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    move-result v7

    .line 136
    or-int/2addr v4, v7

    .line 137
    invoke-virtual {v8}, Lz0/q;->A()Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    move-result-object v7

    .line 141
    if-nez v4, :cond_7

    .line 142
    .line 143
    sget-object v4, Lz0/n$a;->a:Lz0/n$a$a;

    .line 144
    .line 145
    if-ne v7, v4, :cond_8

    .line 146
    .line 147
    :cond_7
    new-instance v4, Lu0/c;

    .line 148
    .line 149
    invoke-direct {v4, v2, v1}, Lu0/c;-><init>(Lu0/m;Z)V

    .line 150
    .line 151
    .line 152
    invoke-static {v4}, LC4/f;->f(Loi/a;)Lz0/M;

    .line 153
    .line 154
    .line 155
    move-result-object v7

    .line 156
    invoke-virtual {v8, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 157
    .line 158
    .line 159
    :cond_8
    move-object v11, v7

    .line 160
    check-cast v11, Lz0/D1;

    .line 161
    .line 162
    sget-object v4, Lq0/Q;->a:Lz0/E1;

    .line 163
    .line 164
    invoke-virtual {v8, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    move-result-object v4

    .line 168
    check-cast v4, Lq0/P;

    .line 169
    .line 170
    const/4 v15, 0x0

    .line 171
    if-nez v4, :cond_9

    .line 172
    .line 173
    const v4, 0x569b9a90

    .line 174
    .line 175
    .line 176
    invoke-virtual {v8, v4}, Lz0/q;->P(I)V

    .line 177
    .line 178
    .line 179
    invoke-virtual {v8, v10}, Lz0/q;->Y(Z)V

    .line 180
    .line 181
    .line 182
    move-wide/from16 v16, v5

    .line 183
    .line 184
    move-wide/from16 p3, v13

    .line 185
    .line 186
    move-object v4, v15

    .line 187
    goto :goto_7

    .line 188
    :cond_9
    const v7, 0x134f5791

    .line 189
    .line 190
    .line 191
    invoke-virtual {v8, v7}, Lz0/q;->P(I)V

    .line 192
    .line 193
    .line 194
    const/16 v9, 0x30

    .line 195
    .line 196
    sget v7, Lu0/h;->g:F

    .line 197
    .line 198
    move-wide/from16 p3, v13

    .line 199
    .line 200
    invoke-interface/range {v4 .. v9}, Lq0/P;->a(JFLz0/n;I)J

    .line 201
    .line 202
    .line 203
    move-result-wide v12

    .line 204
    move-wide/from16 v16, v5

    .line 205
    .line 206
    invoke-virtual {v8, v10}, Lz0/q;->Y(Z)V

    .line 207
    .line 208
    .line 209
    new-instance v4, LV0/y;

    .line 210
    .line 211
    invoke-direct {v4, v12, v13}, LV0/y;-><init>(J)V

    .line 212
    .line 213
    .line 214
    :goto_7
    if-eqz v4, :cond_a

    .line 215
    .line 216
    iget-wide v5, v4, LV0/y;->a:J

    .line 217
    .line 218
    goto :goto_8

    .line 219
    :cond_a
    move-wide/from16 v5, v16

    .line 220
    .line 221
    :goto_8
    sget v4, Lu0/h;->a:F

    .line 222
    .line 223
    invoke-static {v3, v4}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 224
    .line 225
    .line 226
    move-result-object v4

    .line 227
    new-instance v7, LI/X0;

    .line 228
    .line 229
    const/4 v9, 0x5

    .line 230
    invoke-direct {v7, v9}, LI/X0;-><init>(I)V

    .line 231
    .line 232
    .line 233
    invoke-static {v4, v7}, LS0/l;->c(LO0/i;Loi/l;)LO0/i;

    .line 234
    .line 235
    .line 236
    move-result-object v4

    .line 237
    new-instance v7, LU5/N;

    .line 238
    .line 239
    const/4 v9, 0x7

    .line 240
    invoke-direct {v7, v2, v9}, LU5/N;-><init>(Ljava/lang/Object;I)V

    .line 241
    .line 242
    .line 243
    invoke-static {v4, v7}, LV0/L;->a(LO0/i;Loi/l;)LO0/i;

    .line 244
    .line 245
    .line 246
    move-result-object v18

    .line 247
    invoke-interface {v11}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 248
    .line 249
    .line 250
    move-result-object v4

    .line 251
    check-cast v4, Ljava/lang/Boolean;

    .line 252
    .line 253
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 254
    .line 255
    .line 256
    move-result v4

    .line 257
    if-eqz v4, :cond_b

    .line 258
    .line 259
    sget v4, Lu0/h;->g:F

    .line 260
    .line 261
    :goto_9
    move/from16 v19, v4

    .line 262
    .line 263
    goto :goto_a

    .line 264
    :cond_b
    int-to-float v4, v10

    .line 265
    goto :goto_9

    .line 266
    :goto_a
    const/16 v21, 0x1

    .line 267
    .line 268
    const-wide/16 v22, 0x0

    .line 269
    .line 270
    sget-object v20, Lu0/h;->b:La0/g;

    .line 271
    .line 272
    const/16 v24, 0x18

    .line 273
    .line 274
    invoke-static/range {v18 .. v24}, LS0/w;->a(LO0/i;FLV0/f0;ZJI)LO0/i;

    .line 275
    .line 276
    .line 277
    move-result-object v4

    .line 278
    move-object/from16 v7, v20

    .line 279
    .line 280
    invoke-static {v4, v5, v6, v7}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 281
    .line 282
    .line 283
    move-result-object v4

    .line 284
    sget-object v5, LO0/c$a;->a:LO0/e;

    .line 285
    .line 286
    invoke-static {v5, v10}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 287
    .line 288
    .line 289
    move-result-object v5

    .line 290
    invoke-interface {v8}, Lz0/n;->K()I

    .line 291
    .line 292
    .line 293
    move-result v6

    .line 294
    invoke-virtual {v8}, Lz0/q;->T()Lz0/J0;

    .line 295
    .line 296
    .line 297
    move-result-object v7

    .line 298
    invoke-static {v4, v8}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 299
    .line 300
    .line 301
    move-result-object v4

    .line 302
    sget-object v9, Lo1/g;->I:Lo1/g$a;

    .line 303
    .line 304
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 305
    .line 306
    .line 307
    sget-object v9, Lo1/g$a;->b:Lo1/E$a;

    .line 308
    .line 309
    invoke-virtual {v8}, Lz0/q;->G()V

    .line 310
    .line 311
    .line 312
    iget-boolean v11, v8, Lz0/q;->S:Z

    .line 313
    .line 314
    if-eqz v11, :cond_c

    .line 315
    .line 316
    invoke-virtual {v8, v9}, Lz0/q;->H(Loi/a;)V

    .line 317
    .line 318
    .line 319
    goto :goto_b

    .line 320
    :cond_c
    invoke-virtual {v8}, Lz0/q;->r()V

    .line 321
    .line 322
    .line 323
    :goto_b
    sget-object v9, Lo1/g$a;->f:Lo1/g$a$c;

    .line 324
    .line 325
    invoke-static {v5, v9, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 326
    .line 327
    .line 328
    sget-object v5, Lo1/g$a;->e:Lo1/g$a$e;

    .line 329
    .line 330
    invoke-static {v7, v5, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 331
    .line 332
    .line 333
    sget-object v5, Lo1/g$a;->g:Lo1/g$a$b;

    .line 334
    .line 335
    iget-boolean v7, v8, Lz0/q;->S:Z

    .line 336
    .line 337
    if-nez v7, :cond_d

    .line 338
    .line 339
    invoke-virtual {v8}, Lz0/q;->A()Ljava/lang/Object;

    .line 340
    .line 341
    .line 342
    move-result-object v7

    .line 343
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 344
    .line 345
    .line 346
    move-result-object v9

    .line 347
    invoke-static {v7, v9}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 348
    .line 349
    .line 350
    move-result v7

    .line 351
    if-nez v7, :cond_e

    .line 352
    .line 353
    :cond_d
    invoke-static {v6, v8, v6, v5}, LF9/b;->b(ILz0/q;ILo1/g$a$b;)V

    .line 354
    .line 355
    .line 356
    :cond_e
    sget-object v5, Lo1/g$a;->d:Lo1/g$a$d;

    .line 357
    .line 358
    invoke-static {v4, v5, v8}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 359
    .line 360
    .line 361
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 362
    .line 363
    .line 364
    move-result-object v4

    .line 365
    const/16 v5, 0x64

    .line 366
    .line 367
    const/4 v6, 0x6

    .line 368
    invoke-static {v5, v10, v15, v6}, LI/m;->f(IILI/B;I)LI/R0;

    .line 369
    .line 370
    .line 371
    move-result-object v6

    .line 372
    new-instance v5, Lu0/d;

    .line 373
    .line 374
    move-wide/from16 v12, p3

    .line 375
    .line 376
    invoke-direct {v5, v12, v13, v2}, Lu0/d;-><init>(JLu0/m;)V

    .line 377
    .line 378
    .line 379
    const v7, 0x6e7db0f7

    .line 380
    .line 381
    .line 382
    const/4 v14, 0x1

    .line 383
    invoke-static {v7, v14, v5, v8}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 384
    .line 385
    .line 386
    move-result-object v5

    .line 387
    or-int/lit16 v10, v0, 0x6180

    .line 388
    .line 389
    move-object v9, v8

    .line 390
    move-object v8, v5

    .line 391
    const/4 v5, 0x0

    .line 392
    const/4 v7, 0x0

    .line 393
    const/16 v11, 0xa

    .line 394
    .line 395
    invoke-static/range {v4 .. v11}, LH/l0;->b(Ljava/lang/Object;LO0/i;LI/E;Ljava/lang/String;LH0/h;Lz0/n;II)V

    .line 396
    .line 397
    .line 398
    move-object v8, v9

    .line 399
    invoke-virtual {v8, v14}, Lz0/q;->Y(Z)V

    .line 400
    .line 401
    .line 402
    move-wide v6, v12

    .line 403
    move-wide/from16 v4, v16

    .line 404
    .line 405
    goto :goto_c

    .line 406
    :cond_f
    invoke-virtual {v8}, Lz0/q;->I()V

    .line 407
    .line 408
    .line 409
    move-wide/from16 v4, p3

    .line 410
    .line 411
    move-wide/from16 v6, p5

    .line 412
    .line 413
    :goto_c
    invoke-virtual {v8}, Lz0/q;->a0()Lz0/S0;

    .line 414
    .line 415
    .line 416
    move-result-object v9

    .line 417
    if-eqz v9, :cond_10

    .line 418
    .line 419
    new-instance v0, Lu0/e;

    .line 420
    .line 421
    move/from16 v8, p8

    .line 422
    .line 423
    invoke-direct/range {v0 .. v8}, Lu0/e;-><init>(ZLu0/m;LO0/i;JJI)V

    .line 424
    .line 425
    .line 426
    iput-object v0, v9, Lz0/S0;->d:Loi/p;

    .line 427
    .line 428
    :cond_10
    return-void
.end method

.method public static final c(LX0/e;LV0/X;LU0/d;JFLu0/a;)V
    .locals 12

    .line 1
    move-object/from16 v3, p6

    .line 2
    .line 3
    invoke-interface {p1}, LV0/X;->reset()V

    .line 4
    .line 5
    .line 6
    const/4 v4, 0x0

    .line 7
    invoke-interface {p1, v4, v4}, LV0/X;->J(FF)V

    .line 8
    .line 9
    .line 10
    sget v5, Lu0/h;->e:F

    .line 11
    .line 12
    invoke-interface {p0, v5}, LO1/c;->A1(F)F

    .line 13
    .line 14
    .line 15
    move-result v6

    .line 16
    iget v7, v3, Lu0/a;->b:F

    .line 17
    .line 18
    mul-float/2addr v6, v7

    .line 19
    invoke-interface {p1, v6, v4}, LV0/X;->M(FF)V

    .line 20
    .line 21
    .line 22
    invoke-interface {p0, v5}, LO1/c;->A1(F)F

    .line 23
    .line 24
    .line 25
    move-result v4

    .line 26
    mul-float/2addr v4, v7

    .line 27
    const/4 v6, 0x2

    .line 28
    int-to-float v6, v6

    .line 29
    div-float/2addr v4, v6

    .line 30
    sget v6, Lu0/h;->f:F

    .line 31
    .line 32
    invoke-interface {p0, v6}, LO1/c;->A1(F)F

    .line 33
    .line 34
    .line 35
    move-result v6

    .line 36
    mul-float/2addr v6, v7

    .line 37
    invoke-interface {p1, v4, v6}, LV0/X;->M(FF)V

    .line 38
    .line 39
    .line 40
    iget v4, p2, LU0/d;->a:F

    .line 41
    .line 42
    iget v6, p2, LU0/d;->c:F

    .line 43
    .line 44
    sub-float/2addr v6, v4

    .line 45
    iget v4, p2, LU0/d;->d:F

    .line 46
    .line 47
    iget v8, p2, LU0/d;->b:F

    .line 48
    .line 49
    sub-float/2addr v4, v8

    .line 50
    invoke-static {v6, v4}, Ljava/lang/Math;->min(FF)F

    .line 51
    .line 52
    .line 53
    move-result v4

    .line 54
    const/high16 v6, 0x40000000    # 2.0f

    .line 55
    .line 56
    div-float/2addr v4, v6

    .line 57
    invoke-interface {p0, v5}, LO1/c;->A1(F)F

    .line 58
    .line 59
    .line 60
    move-result v5

    .line 61
    mul-float/2addr v5, v7

    .line 62
    div-float/2addr v5, v6

    .line 63
    invoke-virtual {p2}, LU0/d;->d()J

    .line 64
    .line 65
    .line 66
    move-result-wide v7

    .line 67
    const/16 v9, 0x20

    .line 68
    .line 69
    shr-long/2addr v7, v9

    .line 70
    long-to-int v7, v7

    .line 71
    invoke-static {v7}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 72
    .line 73
    .line 74
    move-result v7

    .line 75
    add-float/2addr v7, v4

    .line 76
    sub-float/2addr v7, v5

    .line 77
    invoke-virtual {p2}, LU0/d;->d()J

    .line 78
    .line 79
    .line 80
    move-result-wide v4

    .line 81
    const-wide v10, 0xffffffffL

    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    and-long/2addr v4, v10

    .line 87
    long-to-int v2, v4

    .line 88
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 89
    .line 90
    .line 91
    move-result v2

    .line 92
    sget v4, Lu0/h;->d:F

    .line 93
    .line 94
    invoke-interface {p0, v4}, LO1/c;->A1(F)F

    .line 95
    .line 96
    .line 97
    move-result v4

    .line 98
    div-float/2addr v4, v6

    .line 99
    add-float/2addr v4, v2

    .line 100
    invoke-static {v7}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 101
    .line 102
    .line 103
    move-result v2

    .line 104
    int-to-long v5, v2

    .line 105
    invoke-static {v4}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 106
    .line 107
    .line 108
    move-result v2

    .line 109
    int-to-long v7, v2

    .line 110
    shl-long v4, v5, v9

    .line 111
    .line 112
    and-long v6, v7, v10

    .line 113
    .line 114
    or-long/2addr v4, v6

    .line 115
    invoke-interface {p1, v4, v5}, LV0/X;->C(J)V

    .line 116
    .line 117
    .line 118
    invoke-interface {p1}, LV0/X;->close()V

    .line 119
    .line 120
    .line 121
    iget v2, v3, Lu0/a;->a:F

    .line 122
    .line 123
    invoke-interface {p0}, LX0/e;->t()J

    .line 124
    .line 125
    .line 126
    move-result-wide v3

    .line 127
    invoke-interface {p0}, LX0/e;->E1()LX0/a$b;

    .line 128
    .line 129
    .line 130
    move-result-object v7

    .line 131
    invoke-virtual {v7}, LX0/a$b;->d()J

    .line 132
    .line 133
    .line 134
    move-result-wide v8

    .line 135
    invoke-virtual {v7}, LX0/a$b;->a()LV0/x;

    .line 136
    .line 137
    .line 138
    move-result-object v5

    .line 139
    invoke-interface {v5}, LV0/x;->save()V

    .line 140
    .line 141
    .line 142
    :try_start_0
    iget-object v5, v7, LX0/a$b;->a:LX0/b;

    .line 143
    .line 144
    invoke-virtual {v5, v3, v4, v2}, LX0/b;->d(JF)V

    .line 145
    .line 146
    .line 147
    const/16 v6, 0x38

    .line 148
    .line 149
    const/4 v5, 0x0

    .line 150
    move-object v0, p0

    .line 151
    move-object v1, p1

    .line 152
    move-wide v2, p3

    .line 153
    move/from16 v4, p5

    .line 154
    .line 155
    invoke-static/range {v0 .. v6}, LX0/e;->g0(LX0/e;LV0/X;JFLX0/f;I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 156
    .line 157
    .line 158
    invoke-static {v7, v8, v9}, LH/a;->i(LX0/a$b;J)V

    .line 159
    .line 160
    .line 161
    return-void

    .line 162
    :catchall_0
    move-exception v0

    .line 163
    invoke-static {v7, v8, v9}, LH/a;->i(LX0/a$b;J)V

    .line 164
    .line 165
    .line 166
    throw v0
.end method
