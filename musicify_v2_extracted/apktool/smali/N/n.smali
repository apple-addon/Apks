.class public final LN/n;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:LN/d;


# direct methods
.method static constructor <clinit>()V
    .locals 12

    .line 1
    sget-object v0, LS1/U;->Inherit:LS1/U;

    .line 2
    .line 3
    sget-object v0, LS1/k;->a:Lz0/T;

    .line 4
    .line 5
    sget-object v0, LS1/U;->Inherit:LS1/U;

    .line 6
    .line 7
    sget-object v0, LS1/U;->Inherit:LS1/U;

    .line 8
    .line 9
    new-instance v1, LN/d;

    .line 10
    .line 11
    sget-wide v2, LV0/y;->e:J

    .line 12
    .line 13
    sget-wide v4, LV0/y;->b:J

    .line 14
    .line 15
    const v0, 0x3ec28f5c    # 0.38f

    .line 16
    .line 17
    .line 18
    invoke-static {v4, v5, v0}, LV0/y;->b(JF)J

    .line 19
    .line 20
    .line 21
    move-result-wide v8

    .line 22
    invoke-static {v4, v5, v0}, LV0/y;->b(JF)J

    .line 23
    .line 24
    .line 25
    move-result-wide v10

    .line 26
    move-wide v6, v4

    .line 27
    invoke-direct/range {v1 .. v11}, LN/d;-><init>(JJJJJ)V

    .line 28
    .line 29
    .line 30
    sput-object v1, LN/n;->a:LN/d;

    .line 31
    .line 32
    return-void
.end method

.method public static final a(LN/d;LO0/i;LH0/h;Lz0/n;I)V
    .locals 13

    .line 1
    move-object v7, p2

    .line 2
    move/from16 v8, p4

    .line 3
    .line 4
    const v1, -0x1f76910f

    .line 5
    .line 6
    .line 7
    move-object/from16 v2, p3

    .line 8
    .line 9
    invoke-interface {v2, v1}, Lz0/n;->i(I)Lz0/q;

    .line 10
    .line 11
    .line 12
    move-result-object v9

    .line 13
    and-int/lit8 v1, v8, 0x6

    .line 14
    .line 15
    if-nez v1, :cond_1

    .line 16
    .line 17
    invoke-virtual {v9, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    const/4 v1, 0x4

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 v1, 0x2

    .line 26
    :goto_0
    or-int/2addr v1, v8

    .line 27
    goto :goto_1

    .line 28
    :cond_1
    move v1, v8

    .line 29
    :goto_1
    and-int/lit8 v2, v8, 0x30

    .line 30
    .line 31
    if-nez v2, :cond_3

    .line 32
    .line 33
    invoke-virtual {v9, p1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    if-eqz v2, :cond_2

    .line 38
    .line 39
    const/16 v2, 0x20

    .line 40
    .line 41
    goto :goto_2

    .line 42
    :cond_2
    const/16 v2, 0x10

    .line 43
    .line 44
    :goto_2
    or-int/2addr v1, v2

    .line 45
    :cond_3
    and-int/lit16 v2, v8, 0x180

    .line 46
    .line 47
    if-nez v2, :cond_5

    .line 48
    .line 49
    invoke-virtual {v9, p2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result v2

    .line 53
    if-eqz v2, :cond_4

    .line 54
    .line 55
    const/16 v2, 0x100

    .line 56
    .line 57
    goto :goto_3

    .line 58
    :cond_4
    const/16 v2, 0x80

    .line 59
    .line 60
    :goto_3
    or-int/2addr v1, v2

    .line 61
    :cond_5
    move v10, v1

    .line 62
    and-int/lit16 v1, v10, 0x93

    .line 63
    .line 64
    const/4 v11, 0x1

    .line 65
    const/16 v2, 0x92

    .line 66
    .line 67
    const/4 v12, 0x0

    .line 68
    if-eq v1, v2, :cond_6

    .line 69
    .line 70
    move v1, v11

    .line 71
    goto :goto_4

    .line 72
    :cond_6
    move v1, v12

    .line 73
    :goto_4
    and-int/lit8 v2, v10, 0x1

    .line 74
    .line 75
    invoke-virtual {v9, v2, v1}, Lz0/q;->s(IZ)Z

    .line 76
    .line 77
    .line 78
    move-result v1

    .line 79
    if-eqz v1, :cond_8

    .line 80
    .line 81
    sget v1, LN/h;->d:F

    .line 82
    .line 83
    sget v2, LN/h;->e:F

    .line 84
    .line 85
    invoke-static {v2}, La0/h;->a(F)La0/g;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    const/4 v3, 0x0

    .line 90
    const-wide/16 v4, 0x0

    .line 91
    .line 92
    const/16 v6, 0x1c

    .line 93
    .line 94
    move-object v0, p1

    .line 95
    invoke-static/range {v0 .. v6}, LS0/w;->a(LO0/i;FLV0/f0;ZJI)LO0/i;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    iget-wide v2, p0, LN/d;->a:J

    .line 100
    .line 101
    sget-object v4, LV0/a0;->a:LV0/a0$a;

    .line 102
    .line 103
    invoke-static {v1, v2, v3, v4}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 104
    .line 105
    .line 106
    move-result-object v1

    .line 107
    sget-object v2, LS/r0;->Max:LS/r0;

    .line 108
    .line 109
    invoke-static {v1, v2}, LS/q0;->b(LO0/i;LS/r0;)LO0/i;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    sget v2, LN/h;->i:F

    .line 114
    .line 115
    const/4 v3, 0x0

    .line 116
    invoke-static {v1, v3, v2, v11}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 117
    .line 118
    .line 119
    move-result-object v1

    .line 120
    invoke-static {v9}, LK/i1;->b(Lz0/n;)LK/p1;

    .line 121
    .line 122
    .line 123
    move-result-object v2

    .line 124
    invoke-static {v1, v2, v11, v11}, LK/i1;->c(LO0/i;LK/p1;ZZ)LO0/i;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    shl-int/lit8 v2, v10, 0x3

    .line 129
    .line 130
    and-int/lit16 v2, v2, 0x1c00

    .line 131
    .line 132
    sget-object v3, LS/e;->c:LS/e$l;

    .line 133
    .line 134
    sget-object v4, LO0/c$a;->m:LO0/e$a;

    .line 135
    .line 136
    invoke-static {v3, v4, v9, v12}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 137
    .line 138
    .line 139
    move-result-object v3

    .line 140
    iget-wide v4, v9, Lz0/q;->T:J

    .line 141
    .line 142
    invoke-static {v4, v5}, Ljava/lang/Long;->hashCode(J)I

    .line 143
    .line 144
    .line 145
    move-result v4

    .line 146
    invoke-virtual {v9}, Lz0/q;->T()Lz0/J0;

    .line 147
    .line 148
    .line 149
    move-result-object v5

    .line 150
    invoke-static {v1, v9}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 151
    .line 152
    .line 153
    move-result-object v1

    .line 154
    sget-object v6, Lo1/g;->I:Lo1/g$a;

    .line 155
    .line 156
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 157
    .line 158
    .line 159
    sget-object v6, Lo1/g$a;->b:Lo1/E$a;

    .line 160
    .line 161
    invoke-virtual {v9}, Lz0/q;->G()V

    .line 162
    .line 163
    .line 164
    iget-boolean v10, v9, Lz0/q;->S:Z

    .line 165
    .line 166
    if-eqz v10, :cond_7

    .line 167
    .line 168
    invoke-virtual {v9, v6}, Lz0/q;->H(Loi/a;)V

    .line 169
    .line 170
    .line 171
    goto :goto_5

    .line 172
    :cond_7
    invoke-virtual {v9}, Lz0/q;->r()V

    .line 173
    .line 174
    .line 175
    :goto_5
    sget-object v6, Lo1/g$a;->f:Lo1/g$a$c;

    .line 176
    .line 177
    invoke-static {v3, v6, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 178
    .line 179
    .line 180
    sget-object v3, Lo1/g$a;->e:Lo1/g$a$e;

    .line 181
    .line 182
    invoke-static {v5, v3, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 183
    .line 184
    .line 185
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 186
    .line 187
    .line 188
    move-result-object v3

    .line 189
    sget-object v4, Lo1/g$a;->g:Lo1/g$a$b;

    .line 190
    .line 191
    invoke-static {v9, v3, v4}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 192
    .line 193
    .line 194
    sget-object v3, Lo1/g$a;->h:Lo1/g$a$a;

    .line 195
    .line 196
    invoke-static {v9, v3}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 197
    .line 198
    .line 199
    sget-object v3, Lo1/g$a;->d:Lo1/g$a$d;

    .line 200
    .line 201
    invoke-static {v1, v3, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 202
    .line 203
    .line 204
    sget-object v1, LS/B;->a:LS/B;

    .line 205
    .line 206
    shr-int/lit8 v2, v2, 0x6

    .line 207
    .line 208
    and-int/lit8 v2, v2, 0x70

    .line 209
    .line 210
    or-int/lit8 v2, v2, 0x6

    .line 211
    .line 212
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 213
    .line 214
    .line 215
    move-result-object v2

    .line 216
    invoke-virtual {p2, v1, v9, v2}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 217
    .line 218
    .line 219
    invoke-virtual {v9, v11}, Lz0/q;->Y(Z)V

    .line 220
    .line 221
    .line 222
    goto :goto_6

    .line 223
    :cond_8
    invoke-virtual {v9}, Lz0/q;->I()V

    .line 224
    .line 225
    .line 226
    :goto_6
    invoke-virtual {v9}, Lz0/q;->a0()Lz0/S0;

    .line 227
    .line 228
    .line 229
    move-result-object v1

    .line 230
    if-eqz v1, :cond_9

    .line 231
    .line 232
    new-instance v2, LN/k;

    .line 233
    .line 234
    invoke-direct {v2, p0, p1, p2, v8}, LN/k;-><init>(LN/d;LO0/i;LH0/h;I)V

    .line 235
    .line 236
    .line 237
    iput-object v2, v1, Lz0/S0;->d:Loi/p;

    .line 238
    .line 239
    :cond_9
    return-void
.end method

.method public static final b(LO0/i;LN/d;Loi/l;Lz0/n;II)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO0/i;",
            "LN/d;",
            "Loi/l<",
            "-",
            "LN/g;",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "II)V"
        }
    .end annotation

    .line 1
    const v0, -0x2548d191

    .line 2
    .line 3
    .line 4
    invoke-interface {p3, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object p3

    .line 8
    and-int/lit8 v0, p5, 0x1

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    or-int/lit8 v1, p4, 0x6

    .line 13
    .line 14
    goto :goto_1

    .line 15
    :cond_0
    invoke-virtual {p3, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_1

    .line 20
    .line 21
    const/4 v1, 0x4

    .line 22
    goto :goto_0

    .line 23
    :cond_1
    const/4 v1, 0x2

    .line 24
    :goto_0
    or-int/2addr v1, p4

    .line 25
    :goto_1
    and-int/lit8 v2, p5, 0x2

    .line 26
    .line 27
    if-eqz v2, :cond_2

    .line 28
    .line 29
    or-int/lit8 v1, v1, 0x30

    .line 30
    .line 31
    goto :goto_3

    .line 32
    :cond_2
    invoke-virtual {p3, p1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    if-eqz v3, :cond_3

    .line 37
    .line 38
    const/16 v3, 0x20

    .line 39
    .line 40
    goto :goto_2

    .line 41
    :cond_3
    const/16 v3, 0x10

    .line 42
    .line 43
    :goto_2
    or-int/2addr v1, v3

    .line 44
    :goto_3
    invoke-virtual {p3, p2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    if-eqz v3, :cond_4

    .line 49
    .line 50
    const/16 v3, 0x100

    .line 51
    .line 52
    goto :goto_4

    .line 53
    :cond_4
    const/16 v3, 0x80

    .line 54
    .line 55
    :goto_4
    or-int/2addr v1, v3

    .line 56
    and-int/lit16 v3, v1, 0x93

    .line 57
    .line 58
    const/16 v4, 0x92

    .line 59
    .line 60
    const/4 v5, 0x1

    .line 61
    if-eq v3, v4, :cond_5

    .line 62
    .line 63
    move v3, v5

    .line 64
    goto :goto_5

    .line 65
    :cond_5
    const/4 v3, 0x0

    .line 66
    :goto_5
    and-int/lit8 v4, v1, 0x1

    .line 67
    .line 68
    invoke-virtual {p3, v4, v3}, Lz0/q;->s(IZ)Z

    .line 69
    .line 70
    .line 71
    move-result v3

    .line 72
    if-eqz v3, :cond_8

    .line 73
    .line 74
    if-eqz v0, :cond_6

    .line 75
    .line 76
    sget-object p0, LO0/i$a;->a:LO0/i$a;

    .line 77
    .line 78
    :cond_6
    if-eqz v2, :cond_7

    .line 79
    .line 80
    sget-object p1, LN/n;->a:LN/d;

    .line 81
    .line 82
    :cond_7
    new-instance v0, LN/i;

    .line 83
    .line 84
    invoke-direct {v0, p2, p1}, LN/i;-><init>(Loi/l;LN/d;)V

    .line 85
    .line 86
    .line 87
    const v2, -0xeebf658

    .line 88
    .line 89
    .line 90
    invoke-static {v2, v5, v0, p3}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    shr-int/lit8 v2, v1, 0x3

    .line 95
    .line 96
    and-int/lit8 v2, v2, 0xe

    .line 97
    .line 98
    or-int/lit16 v2, v2, 0x180

    .line 99
    .line 100
    shl-int/lit8 v1, v1, 0x3

    .line 101
    .line 102
    and-int/lit8 v1, v1, 0x70

    .line 103
    .line 104
    or-int/2addr v1, v2

    .line 105
    invoke-static {p1, p0, v0, p3, v1}, LN/n;->a(LN/d;LO0/i;LH0/h;Lz0/n;I)V

    .line 106
    .line 107
    .line 108
    :goto_6
    move-object v3, p0

    .line 109
    move-object v4, p1

    .line 110
    goto :goto_7

    .line 111
    :cond_8
    invoke-virtual {p3}, Lz0/q;->I()V

    .line 112
    .line 113
    .line 114
    goto :goto_6

    .line 115
    :goto_7
    invoke-virtual {p3}, Lz0/q;->a0()Lz0/S0;

    .line 116
    .line 117
    .line 118
    move-result-object p0

    .line 119
    if-eqz p0, :cond_9

    .line 120
    .line 121
    new-instance v2, LN/j;

    .line 122
    .line 123
    move-object v5, p2

    .line 124
    move v6, p4

    .line 125
    move v7, p5

    .line 126
    invoke-direct/range {v2 .. v7}, LN/j;-><init>(LO0/i;LN/d;Loi/l;II)V

    .line 127
    .line 128
    .line 129
    iput-object v2, p0, Lz0/S0;->d:Loi/p;

    .line 130
    .line 131
    :cond_9
    return-void
.end method

.method public static final c(Ljava/lang/String;ZLN/d;LO0/i;Loi/q;Loi/a;Lz0/n;I)V
    .locals 39

    .line 1
    move/from16 v1, p1

    .line 2
    .line 3
    move-object/from16 v6, p2

    .line 4
    .line 5
    move-object/from16 v7, p4

    .line 6
    .line 7
    move-object/from16 v8, p5

    .line 8
    .line 9
    move/from16 v9, p7

    .line 10
    .line 11
    const/4 v10, 0x1

    .line 12
    const v0, -0x774762b3

    .line 13
    .line 14
    .line 15
    move-object/from16 v2, p6

    .line 16
    .line 17
    invoke-interface {v2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 18
    .line 19
    .line 20
    move-result-object v11

    .line 21
    and-int/lit8 v0, v9, 0x6

    .line 22
    .line 23
    const/4 v12, 0x2

    .line 24
    move-object/from16 v2, p0

    .line 25
    .line 26
    if-nez v0, :cond_1

    .line 27
    .line 28
    invoke-virtual {v11, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_0

    .line 33
    .line 34
    const/4 v0, 0x4

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    move v0, v12

    .line 37
    :goto_0
    or-int/2addr v0, v9

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    move v0, v9

    .line 40
    :goto_1
    and-int/lit8 v3, v9, 0x30

    .line 41
    .line 42
    const/16 v4, 0x20

    .line 43
    .line 44
    if-nez v3, :cond_3

    .line 45
    .line 46
    invoke-virtual {v11, v1}, Lz0/q;->c(Z)Z

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    if-eqz v3, :cond_2

    .line 51
    .line 52
    move v3, v4

    .line 53
    goto :goto_2

    .line 54
    :cond_2
    const/16 v3, 0x10

    .line 55
    .line 56
    :goto_2
    or-int/2addr v0, v3

    .line 57
    :cond_3
    and-int/lit16 v3, v9, 0x180

    .line 58
    .line 59
    if-nez v3, :cond_5

    .line 60
    .line 61
    invoke-virtual {v11, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v3

    .line 65
    if-eqz v3, :cond_4

    .line 66
    .line 67
    const/16 v3, 0x100

    .line 68
    .line 69
    goto :goto_3

    .line 70
    :cond_4
    const/16 v3, 0x80

    .line 71
    .line 72
    :goto_3
    or-int/2addr v0, v3

    .line 73
    :cond_5
    and-int/lit16 v3, v9, 0xc00

    .line 74
    .line 75
    if-nez v3, :cond_7

    .line 76
    .line 77
    move-object/from16 v3, p3

    .line 78
    .line 79
    invoke-virtual {v11, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    move-result v5

    .line 83
    if-eqz v5, :cond_6

    .line 84
    .line 85
    const/16 v5, 0x800

    .line 86
    .line 87
    goto :goto_4

    .line 88
    :cond_6
    const/16 v5, 0x400

    .line 89
    .line 90
    :goto_4
    or-int/2addr v0, v5

    .line 91
    goto :goto_5

    .line 92
    :cond_7
    move-object/from16 v3, p3

    .line 93
    .line 94
    :goto_5
    and-int/lit16 v5, v9, 0x6000

    .line 95
    .line 96
    if-nez v5, :cond_9

    .line 97
    .line 98
    invoke-virtual {v11, v7}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 99
    .line 100
    .line 101
    move-result v5

    .line 102
    if-eqz v5, :cond_8

    .line 103
    .line 104
    const/16 v5, 0x4000

    .line 105
    .line 106
    goto :goto_6

    .line 107
    :cond_8
    const/16 v5, 0x2000

    .line 108
    .line 109
    :goto_6
    or-int/2addr v0, v5

    .line 110
    :cond_9
    const/high16 v5, 0x30000

    .line 111
    .line 112
    and-int/2addr v5, v9

    .line 113
    const/high16 v13, 0x20000

    .line 114
    .line 115
    if-nez v5, :cond_b

    .line 116
    .line 117
    invoke-virtual {v11, v8}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    move-result v5

    .line 121
    if-eqz v5, :cond_a

    .line 122
    .line 123
    move v5, v13

    .line 124
    goto :goto_7

    .line 125
    :cond_a
    const/high16 v5, 0x10000

    .line 126
    .line 127
    :goto_7
    or-int/2addr v0, v5

    .line 128
    :cond_b
    move v14, v0

    .line 129
    const v0, 0x12493

    .line 130
    .line 131
    .line 132
    and-int/2addr v0, v14

    .line 133
    const v5, 0x12492

    .line 134
    .line 135
    .line 136
    if-eq v0, v5, :cond_c

    .line 137
    .line 138
    move v0, v10

    .line 139
    goto :goto_8

    .line 140
    :cond_c
    const/4 v0, 0x0

    .line 141
    :goto_8
    and-int/lit8 v5, v14, 0x1

    .line 142
    .line 143
    invoke-virtual {v11, v5, v0}, Lz0/q;->s(IZ)Z

    .line 144
    .line 145
    .line 146
    move-result v0

    .line 147
    if-eqz v0, :cond_17

    .line 148
    .line 149
    sget-object v0, LN/h;->f:LO0/e$b;

    .line 150
    .line 151
    sget-object v5, LS/e;->a:LS/e$k;

    .line 152
    .line 153
    sget v5, LN/h;->h:F

    .line 154
    .line 155
    invoke-static {v5}, LS/e;->g(F)LS/e$j;

    .line 156
    .line 157
    .line 158
    move-result-object v10

    .line 159
    and-int/lit8 v15, v14, 0x70

    .line 160
    .line 161
    if-ne v15, v4, :cond_d

    .line 162
    .line 163
    const/4 v4, 0x1

    .line 164
    goto :goto_9

    .line 165
    :cond_d
    const/4 v4, 0x0

    .line 166
    :goto_9
    const/high16 v15, 0x70000

    .line 167
    .line 168
    and-int/2addr v15, v14

    .line 169
    if-ne v15, v13, :cond_e

    .line 170
    .line 171
    const/4 v13, 0x1

    .line 172
    goto :goto_a

    .line 173
    :cond_e
    const/4 v13, 0x0

    .line 174
    :goto_a
    or-int/2addr v4, v13

    .line 175
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    move-result-object v13

    .line 179
    if-nez v4, :cond_f

    .line 180
    .line 181
    sget-object v4, Lz0/n$a;->a:Lz0/n$a$a;

    .line 182
    .line 183
    if-ne v13, v4, :cond_10

    .line 184
    .line 185
    :cond_f
    new-instance v13, LN/l;

    .line 186
    .line 187
    invoke-direct {v13, v8, v1}, LN/l;-><init>(Loi/a;Z)V

    .line 188
    .line 189
    .line 190
    invoke-virtual {v11, v13}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 191
    .line 192
    .line 193
    :cond_10
    move-object v4, v13

    .line 194
    check-cast v4, Loi/a;

    .line 195
    .line 196
    move v13, v5

    .line 197
    const/16 v5, 0xc

    .line 198
    .line 199
    const/4 v3, 0x0

    .line 200
    move v15, v13

    .line 201
    move-object v13, v0

    .line 202
    move-object/from16 v0, p3

    .line 203
    .line 204
    invoke-static/range {v0 .. v5}, LK/U;->c(LO0/i;ZLjava/lang/String;Lw1/l;Loi/a;I)LO0/i;

    .line 205
    .line 206
    .line 207
    move-result-object v3

    .line 208
    const/high16 v0, 0x3f800000    # 1.0f

    .line 209
    .line 210
    invoke-static {v3, v0}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 211
    .line 212
    .line 213
    move-result-object v1

    .line 214
    sget v2, LN/h;->a:F

    .line 215
    .line 216
    sget v3, LN/h;->b:F

    .line 217
    .line 218
    sget v4, LN/h;->c:F

    .line 219
    .line 220
    invoke-static {v1, v2, v4, v3, v4}, LS/f1;->q(LO0/i;FFFF)LO0/i;

    .line 221
    .line 222
    .line 223
    move-result-object v1

    .line 224
    const/4 v2, 0x0

    .line 225
    invoke-static {v1, v15, v2, v12}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 226
    .line 227
    .line 228
    move-result-object v1

    .line 229
    const/16 v2, 0x36

    .line 230
    .line 231
    invoke-static {v10, v13, v11, v2}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 232
    .line 233
    .line 234
    move-result-object v2

    .line 235
    iget-wide v3, v11, Lz0/q;->T:J

    .line 236
    .line 237
    invoke-static {v3, v4}, Ljava/lang/Long;->hashCode(J)I

    .line 238
    .line 239
    .line 240
    move-result v3

    .line 241
    invoke-virtual {v11}, Lz0/q;->T()Lz0/J0;

    .line 242
    .line 243
    .line 244
    move-result-object v4

    .line 245
    invoke-static {v1, v11}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 246
    .line 247
    .line 248
    move-result-object v1

    .line 249
    sget-object v5, Lo1/g;->I:Lo1/g$a;

    .line 250
    .line 251
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 252
    .line 253
    .line 254
    sget-object v5, Lo1/g$a;->b:Lo1/E$a;

    .line 255
    .line 256
    invoke-virtual {v11}, Lz0/q;->G()V

    .line 257
    .line 258
    .line 259
    iget-boolean v10, v11, Lz0/q;->S:Z

    .line 260
    .line 261
    if-eqz v10, :cond_11

    .line 262
    .line 263
    invoke-virtual {v11, v5}, Lz0/q;->H(Loi/a;)V

    .line 264
    .line 265
    .line 266
    goto :goto_b

    .line 267
    :cond_11
    invoke-virtual {v11}, Lz0/q;->r()V

    .line 268
    .line 269
    .line 270
    :goto_b
    sget-object v10, Lo1/g$a;->f:Lo1/g$a$c;

    .line 271
    .line 272
    invoke-static {v2, v10, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 273
    .line 274
    .line 275
    sget-object v2, Lo1/g$a;->e:Lo1/g$a$e;

    .line 276
    .line 277
    invoke-static {v4, v2, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 278
    .line 279
    .line 280
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 281
    .line 282
    .line 283
    move-result-object v3

    .line 284
    sget-object v4, Lo1/g$a;->g:Lo1/g$a$b;

    .line 285
    .line 286
    invoke-static {v11, v3, v4}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 287
    .line 288
    .line 289
    sget-object v3, Lo1/g$a;->h:Lo1/g$a$a;

    .line 290
    .line 291
    invoke-static {v11, v3}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 292
    .line 293
    .line 294
    sget-object v12, Lo1/g$a;->d:Lo1/g$a$d;

    .line 295
    .line 296
    invoke-static {v1, v12, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 297
    .line 298
    .line 299
    if-nez v7, :cond_12

    .line 300
    .line 301
    const v1, -0x5f3ebcd6

    .line 302
    .line 303
    .line 304
    invoke-virtual {v11, v1}, Lz0/q;->P(I)V

    .line 305
    .line 306
    .line 307
    const/4 v1, 0x0

    .line 308
    invoke-virtual {v11, v1}, Lz0/q;->Y(Z)V

    .line 309
    .line 310
    .line 311
    goto :goto_e

    .line 312
    :cond_12
    const v1, -0x5f3ebcd5

    .line 313
    .line 314
    .line 315
    invoke-virtual {v11, v1}, Lz0/q;->P(I)V

    .line 316
    .line 317
    .line 318
    sget-object v15, LO0/i$a;->a:LO0/i$a;

    .line 319
    .line 320
    sget v16, LN/h;->j:F

    .line 321
    .line 322
    const/16 v20, 0x2

    .line 323
    .line 324
    const/16 v17, 0x0

    .line 325
    .line 326
    move/from16 v18, v16

    .line 327
    .line 328
    move/from16 v19, v16

    .line 329
    .line 330
    invoke-static/range {v15 .. v20}, LS/f1;->m(LO0/i;FFFFI)LO0/i;

    .line 331
    .line 332
    .line 333
    move-result-object v1

    .line 334
    sget-object v13, LO0/c$a;->a:LO0/e;

    .line 335
    .line 336
    const/4 v15, 0x0

    .line 337
    invoke-static {v13, v15}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 338
    .line 339
    .line 340
    move-result-object v13

    .line 341
    move-object/from16 v16, v1

    .line 342
    .line 343
    iget-wide v0, v11, Lz0/q;->T:J

    .line 344
    .line 345
    invoke-static {v0, v1}, Ljava/lang/Long;->hashCode(J)I

    .line 346
    .line 347
    .line 348
    move-result v0

    .line 349
    invoke-virtual {v11}, Lz0/q;->T()Lz0/J0;

    .line 350
    .line 351
    .line 352
    move-result-object v1

    .line 353
    move-object/from16 v15, v16

    .line 354
    .line 355
    invoke-static {v15, v11}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 356
    .line 357
    .line 358
    move-result-object v15

    .line 359
    invoke-virtual {v11}, Lz0/q;->G()V

    .line 360
    .line 361
    .line 362
    iget-boolean v8, v11, Lz0/q;->S:Z

    .line 363
    .line 364
    if-eqz v8, :cond_13

    .line 365
    .line 366
    invoke-virtual {v11, v5}, Lz0/q;->H(Loi/a;)V

    .line 367
    .line 368
    .line 369
    goto :goto_c

    .line 370
    :cond_13
    invoke-virtual {v11}, Lz0/q;->r()V

    .line 371
    .line 372
    .line 373
    :goto_c
    invoke-static {v13, v10, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 374
    .line 375
    .line 376
    invoke-static {v1, v2, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 377
    .line 378
    .line 379
    invoke-static {v0, v11, v4, v11, v3}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 380
    .line 381
    .line 382
    invoke-static {v15, v12, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 383
    .line 384
    .line 385
    if-eqz p1, :cond_14

    .line 386
    .line 387
    iget-wide v0, v6, LN/d;->c:J

    .line 388
    .line 389
    goto :goto_d

    .line 390
    :cond_14
    iget-wide v0, v6, LN/d;->e:J

    .line 391
    .line 392
    :goto_d
    new-instance v2, LV0/y;

    .line 393
    .line 394
    invoke-direct {v2, v0, v1}, LV0/y;-><init>(J)V

    .line 395
    .line 396
    .line 397
    const/4 v15, 0x0

    .line 398
    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 399
    .line 400
    .line 401
    move-result-object v0

    .line 402
    invoke-interface {v7, v2, v11, v0}, Loi/q;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 403
    .line 404
    .line 405
    const/4 v0, 0x1

    .line 406
    invoke-virtual {v11, v0}, Lz0/q;->Y(Z)V

    .line 407
    .line 408
    .line 409
    invoke-virtual {v11, v15}, Lz0/q;->Y(Z)V

    .line 410
    .line 411
    .line 412
    :goto_e
    if-eqz p1, :cond_15

    .line 413
    .line 414
    iget-wide v0, v6, LN/d;->b:J

    .line 415
    .line 416
    :goto_f
    move-wide/from16 v24, v0

    .line 417
    .line 418
    goto :goto_10

    .line 419
    :cond_15
    iget-wide v0, v6, LN/d;->d:J

    .line 420
    .line 421
    goto :goto_f

    .line 422
    :goto_10
    new-instance v23, Lz1/X;

    .line 423
    .line 424
    sget-wide v26, LN/h;->m:J

    .line 425
    .line 426
    sget-object v28, LN/h;->n:LD1/p;

    .line 427
    .line 428
    sget-wide v32, LN/h;->p:J

    .line 429
    .line 430
    sget v34, LN/h;->g:I

    .line 431
    .line 432
    sget-wide v36, LN/h;->o:J

    .line 433
    .line 434
    const/16 v35, 0x0

    .line 435
    .line 436
    const v38, 0xfd7f78

    .line 437
    .line 438
    .line 439
    const/16 v29, 0x0

    .line 440
    .line 441
    const/16 v30, 0x0

    .line 442
    .line 443
    const/16 v31, 0x0

    .line 444
    .line 445
    invoke-direct/range {v23 .. v38}, Lz1/X;-><init>(JJLD1/p;LD1/n;LD1/f;Ljava/lang/String;JIIJI)V

    .line 446
    .line 447
    .line 448
    const/high16 v15, 0x3f800000    # 1.0f

    .line 449
    .line 450
    float-to-double v0, v15

    .line 451
    const-wide/16 v2, 0x0

    .line 452
    .line 453
    cmpl-double v0, v0, v2

    .line 454
    .line 455
    if-lez v0, :cond_16

    .line 456
    .line 457
    goto :goto_11

    .line 458
    :cond_16
    const-string v0, "invalid weight; must be greater than zero"

    .line 459
    .line 460
    invoke-static {v0}, LT/a;->a(Ljava/lang/String;)V

    .line 461
    .line 462
    .line 463
    :goto_11
    new-instance v12, LS/x0;

    .line 464
    .line 465
    const/4 v0, 0x1

    .line 466
    invoke-direct {v12, v15, v0}, LS/x0;-><init>(FZ)V

    .line 467
    .line 468
    .line 469
    and-int/lit8 v0, v14, 0xe

    .line 470
    .line 471
    const/high16 v1, 0x180000

    .line 472
    .line 473
    or-int v21, v0, v1

    .line 474
    .line 475
    const/16 v18, 0x0

    .line 476
    .line 477
    const/16 v19, 0x0

    .line 478
    .line 479
    const/4 v14, 0x0

    .line 480
    const/4 v15, 0x0

    .line 481
    const/16 v16, 0x0

    .line 482
    .line 483
    const/16 v17, 0x1

    .line 484
    .line 485
    const/16 v22, 0x3b8

    .line 486
    .line 487
    move-object/from16 v20, v11

    .line 488
    .line 489
    move-object/from16 v13, v23

    .line 490
    .line 491
    move-object/from16 v11, p0

    .line 492
    .line 493
    invoke-static/range {v11 .. v22}, Lb0/S;->b(Ljava/lang/String;LO0/i;Lz1/X;Loi/l;IZIILV0/C;Lz0/n;II)V

    .line 494
    .line 495
    .line 496
    move-object/from16 v0, v20

    .line 497
    .line 498
    const/4 v1, 0x1

    .line 499
    invoke-virtual {v0, v1}, Lz0/q;->Y(Z)V

    .line 500
    .line 501
    .line 502
    goto :goto_12

    .line 503
    :cond_17
    move-object v0, v11

    .line 504
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 505
    .line 506
    .line 507
    :goto_12
    invoke-virtual {v0}, Lz0/q;->a0()Lz0/S0;

    .line 508
    .line 509
    .line 510
    move-result-object v8

    .line 511
    if-eqz v8, :cond_18

    .line 512
    .line 513
    new-instance v0, LN/m;

    .line 514
    .line 515
    move-object/from16 v1, p0

    .line 516
    .line 517
    move/from16 v2, p1

    .line 518
    .line 519
    move-object/from16 v4, p3

    .line 520
    .line 521
    move-object v3, v6

    .line 522
    move-object v5, v7

    .line 523
    move v7, v9

    .line 524
    move-object/from16 v6, p5

    .line 525
    .line 526
    invoke-direct/range {v0 .. v7}, LN/m;-><init>(Ljava/lang/String;ZLN/d;LO0/i;Loi/q;Loi/a;I)V

    .line 527
    .line 528
    .line 529
    iput-object v0, v8, Lz0/S0;->d:Loi/p;

    .line 530
    .line 531
    :cond_18
    return-void
.end method
