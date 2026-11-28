.class public final La9/s;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;LH0/h;Lz0/n;II)V
    .locals 6

    .line 1
    const v0, 0x39a9747

    .line 2
    .line 3
    .line 4
    invoke-interface {p2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object p2

    .line 8
    and-int/lit8 v0, p4, 0x1

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    or-int/lit8 v1, p3, 0x6

    .line 13
    .line 14
    goto :goto_1

    .line 15
    :cond_0
    invoke-virtual {p2, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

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
    or-int/2addr v1, p3

    .line 25
    :goto_1
    and-int/lit8 v1, v1, 0x13

    .line 26
    .line 27
    const/16 v2, 0x12

    .line 28
    .line 29
    if-ne v1, v2, :cond_3

    .line 30
    .line 31
    invoke-virtual {p2}, Lz0/q;->j()Z

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    if-nez v1, :cond_2

    .line 36
    .line 37
    goto :goto_2

    .line 38
    :cond_2
    invoke-virtual {p2}, Lz0/q;->I()V

    .line 39
    .line 40
    .line 41
    goto/16 :goto_4

    .line 42
    .line 43
    :cond_3
    :goto_2
    if-eqz v0, :cond_4

    .line 44
    .line 45
    sget-object p0, LO0/i$a;->a:LO0/i$a;

    .line 46
    .line 47
    :cond_4
    const/high16 v0, 0x3f800000    # 1.0f

    .line 48
    .line 49
    invoke-static {p0, v0}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    sget-object v1, LRb/n;->f:Lz0/E1;

    .line 54
    .line 55
    invoke-virtual {p2, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    check-cast v1, Lbc/f;

    .line 60
    .line 61
    iget-object v1, v1, Lbc/f;->i:La0/g;

    .line 62
    .line 63
    invoke-static {v0, v1}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    sget-object v1, LRb/n;->d:Lz0/E1;

    .line 68
    .line 69
    invoke-virtual {p2, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    check-cast v1, Lbc/a;

    .line 74
    .line 75
    iget-wide v1, v1, Lbc/a;->q:J

    .line 76
    .line 77
    sget-object v3, LV0/a0;->a:LV0/a0$a;

    .line 78
    .line 79
    invoke-static {v0, v1, v2, v3}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    sget-object v1, LS/e;->c:LS/e$l;

    .line 84
    .line 85
    sget-object v2, LO0/c$a;->m:LO0/e$a;

    .line 86
    .line 87
    const/4 v3, 0x0

    .line 88
    invoke-static {v1, v2, p2, v3}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    iget-wide v2, p2, Lz0/q;->T:J

    .line 93
    .line 94
    invoke-static {v2, v3}, Ljava/lang/Long;->hashCode(J)I

    .line 95
    .line 96
    .line 97
    move-result v2

    .line 98
    invoke-virtual {p2}, Lz0/q;->T()Lz0/J0;

    .line 99
    .line 100
    .line 101
    move-result-object v3

    .line 102
    invoke-static {v0, p2}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    sget-object v4, Lo1/g;->I:Lo1/g$a;

    .line 107
    .line 108
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 109
    .line 110
    .line 111
    sget-object v4, Lo1/g$a;->b:Lo1/E$a;

    .line 112
    .line 113
    invoke-virtual {p2}, Lz0/q;->G()V

    .line 114
    .line 115
    .line 116
    iget-boolean v5, p2, Lz0/q;->S:Z

    .line 117
    .line 118
    if-eqz v5, :cond_5

    .line 119
    .line 120
    invoke-virtual {p2, v4}, Lz0/q;->H(Loi/a;)V

    .line 121
    .line 122
    .line 123
    goto :goto_3

    .line 124
    :cond_5
    invoke-virtual {p2}, Lz0/q;->r()V

    .line 125
    .line 126
    .line 127
    :goto_3
    sget-object v4, Lo1/g$a;->f:Lo1/g$a$c;

    .line 128
    .line 129
    invoke-static {v1, v4, p2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 130
    .line 131
    .line 132
    sget-object v1, Lo1/g$a;->e:Lo1/g$a$e;

    .line 133
    .line 134
    invoke-static {v3, v1, p2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 135
    .line 136
    .line 137
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 138
    .line 139
    .line 140
    move-result-object v1

    .line 141
    sget-object v2, Lo1/g$a;->g:Lo1/g$a$b;

    .line 142
    .line 143
    invoke-static {p2, v1, v2}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 144
    .line 145
    .line 146
    sget-object v1, Lo1/g$a;->h:Lo1/g$a$a;

    .line 147
    .line 148
    invoke-static {p2, v1}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 149
    .line 150
    .line 151
    sget-object v1, Lo1/g$a;->d:Lo1/g$a$d;

    .line 152
    .line 153
    invoke-static {v0, v1, p2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 154
    .line 155
    .line 156
    sget-object v0, LS/B;->a:LS/B;

    .line 157
    .line 158
    const/16 v1, 0x36

    .line 159
    .line 160
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 161
    .line 162
    .line 163
    move-result-object v1

    .line 164
    invoke-virtual {p1, v0, p2, v1}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    const/4 v0, 0x1

    .line 168
    invoke-virtual {p2, v0}, Lz0/q;->Y(Z)V

    .line 169
    .line 170
    .line 171
    :goto_4
    invoke-virtual {p2}, Lz0/q;->a0()Lz0/S0;

    .line 172
    .line 173
    .line 174
    move-result-object p2

    .line 175
    if-eqz p2, :cond_6

    .line 176
    .line 177
    new-instance v0, La9/q;

    .line 178
    .line 179
    invoke-direct {v0, p0, p1, p3, p4}, La9/q;-><init>(LO0/i;LH0/h;II)V

    .line 180
    .line 181
    .line 182
    iput-object v0, p2, Lz0/S0;->d:Loi/p;

    .line 183
    .line 184
    :cond_6
    return-void
.end method

.method public static final b(Lz0/n;I)V
    .locals 12

    .line 1
    const v0, -0x24d36bb7

    .line 2
    .line 3
    .line 4
    invoke-interface {p0, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object v5

    .line 8
    if-nez p1, :cond_1

    .line 9
    .line 10
    invoke-virtual {v5}, Lz0/q;->j()Z

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    if-nez p0, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-virtual {v5}, Lz0/q;->I()V

    .line 18
    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_1
    :goto_0
    sget-object v6, LO0/i$a;->a:LO0/i$a;

    .line 22
    .line 23
    const p0, 0x7f070585

    .line 24
    .line 25
    .line 26
    invoke-static {v5, p0}, LE1/M;->f(Lz0/n;I)F

    .line 27
    .line 28
    .line 29
    move-result v7

    .line 30
    const/4 v9, 0x0

    .line 31
    const/4 v10, 0x0

    .line 32
    const/4 v8, 0x0

    .line 33
    const/16 v11, 0xe

    .line 34
    .line 35
    invoke-static/range {v6 .. v11}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    sget-object p0, LRb/n;->d:Lz0/E1;

    .line 40
    .line 41
    invoke-virtual {v5, p0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    check-cast p0, Lbc/a;

    .line 46
    .line 47
    iget-wide v3, p0, Lbc/a;->G:J

    .line 48
    .line 49
    const p0, 0x7f0701be

    .line 50
    .line 51
    .line 52
    invoke-static {v5, p0}, LE1/M;->f(Lz0/n;I)F

    .line 53
    .line 54
    .line 55
    move-result v2

    .line 56
    const/4 v6, 0x0

    .line 57
    const/4 v7, 0x0

    .line 58
    invoke-static/range {v1 .. v7}, Lw0/C1;->a(LO0/i;FJLz0/n;II)V

    .line 59
    .line 60
    .line 61
    :goto_1
    invoke-virtual {v5}, Lz0/q;->a0()Lz0/S0;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    if-eqz p0, :cond_2

    .line 66
    .line 67
    new-instance v0, La9/p;

    .line 68
    .line 69
    invoke-direct {v0, p1}, La9/p;-><init>(I)V

    .line 70
    .line 71
    .line 72
    iput-object v0, p0, Lz0/S0;->d:Loi/p;

    .line 73
    .line 74
    :cond_2
    return-void
.end method

.method public static final c(Ljava/lang/String;Loi/l;LO0/i$a;LO0/i;Ljava/lang/String;Ljava/lang/String;ZIILoi/a;LH0/h;Lz0/n;III)V
    .locals 40

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move/from16 v0, p14

    const-string v3, "value"

    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "onValueChange"

    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const v3, -0x72def728

    move-object/from16 v4, p11

    .line 1
    invoke-interface {v4, v3}, Lz0/n;->i(I)Lz0/q;

    move-result-object v15

    invoke-virtual {v15, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_0

    const/4 v3, 0x4

    goto :goto_0

    :cond_0
    const/4 v3, 0x2

    :goto_0
    or-int v3, p12, v3

    invoke-virtual {v15, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_1

    const/16 v6, 0x20

    goto :goto_1

    :cond_1
    const/16 v6, 0x10

    :goto_1
    or-int/2addr v3, v6

    or-int/lit16 v6, v3, 0x180

    and-int/lit8 v7, v0, 0x8

    if-eqz v7, :cond_2

    or-int/lit16 v3, v3, 0xd80

    move v6, v3

    move-object/from16 v3, p3

    goto :goto_3

    :cond_2
    move-object/from16 v3, p3

    invoke-virtual {v15, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_3

    const/16 v8, 0x800

    goto :goto_2

    :cond_3
    const/16 v8, 0x400

    :goto_2
    or-int/2addr v6, v8

    :goto_3
    and-int/lit8 v8, v0, 0x10

    if-eqz v8, :cond_4

    or-int/lit16 v6, v6, 0x6000

    move-object/from16 v9, p4

    goto :goto_5

    :cond_4
    move-object/from16 v9, p4

    invoke-virtual {v15, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_5

    const/16 v10, 0x4000

    goto :goto_4

    :cond_5
    const/16 v10, 0x2000

    :goto_4
    or-int/2addr v6, v10

    :goto_5
    and-int/lit8 v10, v0, 0x20

    if-eqz v10, :cond_6

    const/high16 v11, 0x30000

    or-int/2addr v6, v11

    move-object/from16 v11, p5

    goto :goto_7

    :cond_6
    move-object/from16 v11, p5

    invoke-virtual {v15, v11}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_7

    const/high16 v12, 0x20000

    goto :goto_6

    :cond_7
    const/high16 v12, 0x10000

    :goto_6
    or-int/2addr v6, v12

    :goto_7
    and-int/lit8 v12, v0, 0x40

    const/high16 v13, 0x180000

    if-eqz v12, :cond_9

    or-int/2addr v6, v13

    :cond_8
    move/from16 v13, p6

    goto :goto_9

    :cond_9
    and-int v13, p12, v13

    if-nez v13, :cond_8

    move/from16 v13, p6

    invoke-virtual {v15, v13}, Lz0/q;->c(Z)Z

    move-result v14

    if-eqz v14, :cond_a

    const/high16 v14, 0x100000

    goto :goto_8

    :cond_a
    const/high16 v14, 0x80000

    :goto_8
    or-int/2addr v6, v14

    :goto_9
    and-int/lit16 v14, v0, 0x80

    const/high16 v16, 0xc00000

    if-eqz v14, :cond_b

    or-int v6, v6, v16

    move/from16 v4, p7

    goto :goto_b

    :cond_b
    and-int v16, p12, v16

    move/from16 v4, p7

    if-nez v16, :cond_d

    invoke-virtual {v15, v4}, Lz0/q;->e(I)Z

    move-result v16

    if-eqz v16, :cond_c

    const/high16 v16, 0x800000

    goto :goto_a

    :cond_c
    const/high16 v16, 0x400000

    :goto_a
    or-int v6, v6, v16

    :cond_d
    :goto_b
    and-int/lit16 v5, v0, 0x100

    const/high16 v29, 0x6000000

    if-eqz v5, :cond_e

    or-int v6, v6, v29

    move/from16 v1, p8

    goto :goto_d

    :cond_e
    and-int v17, p12, v29

    move/from16 v1, p8

    if-nez v17, :cond_10

    invoke-virtual {v15, v1}, Lz0/q;->e(I)Z

    move-result v17

    if-eqz v17, :cond_f

    const/high16 v17, 0x4000000

    goto :goto_c

    :cond_f
    const/high16 v17, 0x2000000

    :goto_c
    or-int v6, v6, v17

    :cond_10
    :goto_d
    and-int/lit16 v1, v0, 0x200

    if-eqz v1, :cond_11

    const/high16 v17, 0x30000000

    or-int v6, v6, v17

    move/from16 v17, v1

    move-object/from16 v1, p9

    :goto_e
    move/from16 v30, v6

    goto :goto_10

    :cond_11
    move/from16 v17, v1

    move-object/from16 v1, p9

    invoke-virtual {v15, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v18

    if-eqz v18, :cond_12

    const/high16 v18, 0x20000000

    goto :goto_f

    :cond_12
    const/high16 v18, 0x10000000

    :goto_f
    or-int v6, v6, v18

    goto :goto_e

    :goto_10
    and-int/lit16 v6, v0, 0x400

    if-eqz v6, :cond_13

    move-object/from16 v0, p10

    const/16 v31, 0x6

    goto :goto_12

    :cond_13
    and-int/lit8 v18, p13, 0x6

    move-object/from16 v0, p10

    if-nez v18, :cond_15

    invoke-virtual {v15, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v19

    if-eqz v19, :cond_14

    const/16 v19, 0x4

    goto :goto_11

    :cond_14
    const/16 v19, 0x2

    :goto_11
    or-int v19, p13, v19

    move/from16 v31, v19

    goto :goto_12

    :cond_15
    move/from16 v31, p13

    :goto_12
    const v19, 0x12492493

    and-int v0, v30, v19

    const v1, 0x12492492

    if-ne v0, v1, :cond_17

    and-int/lit8 v0, v31, 0x3

    const/4 v1, 0x2

    if-ne v0, v1, :cond_17

    invoke-virtual {v15}, Lz0/q;->j()Z

    move-result v0

    if-nez v0, :cond_16

    goto :goto_13

    .line 2
    :cond_16
    invoke-virtual {v15}, Lz0/q;->I()V

    move-object/from16 v10, p9

    move v8, v4

    move-object v5, v9

    move-object v6, v11

    move v7, v13

    move/from16 v9, p8

    move-object/from16 v11, p10

    move-object v4, v3

    move-object/from16 v3, p2

    goto/16 :goto_1d

    .line 3
    :cond_17
    :goto_13
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    if-eqz v7, :cond_18

    move-object v1, v0

    goto :goto_14

    :cond_18
    move-object v1, v3

    :goto_14
    const/4 v3, 0x0

    if-eqz v8, :cond_19

    move-object v9, v3

    :cond_19
    if-eqz v10, :cond_1a

    move-object/from16 v32, v3

    goto :goto_15

    :cond_1a
    move-object/from16 v32, v11

    :goto_15
    const/4 v7, 0x0

    if-eqz v12, :cond_1b

    move/from16 v33, v7

    goto :goto_16

    :cond_1b
    move/from16 v33, v13

    :goto_16
    const/4 v8, 0x1

    if-eqz v14, :cond_1c

    move/from16 v34, v8

    goto :goto_17

    :cond_1c
    move/from16 v34, v4

    :goto_17
    if-eqz v5, :cond_1d

    const/16 v35, 0x6

    goto :goto_18

    :cond_1d
    move/from16 v35, p8

    :goto_18
    if-eqz v17, :cond_1e

    move-object/from16 v36, v3

    goto :goto_19

    :cond_1e
    move-object/from16 v36, p9

    :goto_19
    if-eqz v6, :cond_1f

    goto :goto_1a

    :cond_1f
    move-object/from16 v3, p10

    :goto_1a
    const/high16 v4, 0x3f800000    # 1.0f

    .line 4
    invoke-static {v0, v4}, LS/f1;->e(LO0/i;F)LO0/i;

    move-result-object v5

    const v6, 0x7f070543

    .line 5
    invoke-static {v15, v6}, LE1/M;->f(Lz0/n;I)F

    move-result v6

    const/4 v10, 0x0

    const/4 v11, 0x2

    invoke-static {v5, v6, v10, v11}, LS/f1;->h(LO0/i;FFI)LO0/i;

    move-result-object v5

    const v6, 0x7f070585

    .line 6
    invoke-static {v15, v6}, LE1/M;->f(Lz0/n;I)F

    move-result v6

    const v10, 0x7f070586

    .line 7
    invoke-static {v15, v10}, LE1/M;->f(Lz0/n;I)F

    move-result v10

    .line 8
    invoke-static {v5, v6, v10}, LS/O0;->g(LO0/i;FF)LO0/i;

    move-result-object v5

    .line 9
    sget-object v6, LS/e;->e:LS/e$c;

    .line 10
    sget-object v10, LO0/c$a;->m:LO0/e$a;

    const/4 v11, 0x6

    .line 11
    invoke-static {v6, v10, v15, v11}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    move-result-object v6

    .line 12
    iget-wide v10, v15, Lz0/q;->T:J

    .line 13
    invoke-static {v10, v11}, Ljava/lang/Long;->hashCode(J)I

    move-result v10

    .line 14
    invoke-virtual {v15}, Lz0/q;->T()Lz0/J0;

    move-result-object v11

    .line 15
    invoke-static {v5, v15}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    move-result-object v5

    .line 16
    sget-object v12, Lo1/g;->I:Lo1/g$a;

    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    sget-object v12, Lo1/g$a;->b:Lo1/E$a;

    .line 18
    invoke-virtual {v15}, Lz0/q;->G()V

    .line 19
    iget-boolean v13, v15, Lz0/q;->S:Z

    if-eqz v13, :cond_20

    .line 20
    invoke-virtual {v15, v12}, Lz0/q;->H(Loi/a;)V

    goto :goto_1b

    .line 21
    :cond_20
    invoke-virtual {v15}, Lz0/q;->r()V

    .line 22
    :goto_1b
    sget-object v12, Lo1/g$a;->f:Lo1/g$a$c;

    .line 23
    invoke-static {v6, v12, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 24
    sget-object v6, Lo1/g$a;->e:Lo1/g$a$e;

    .line 25
    invoke-static {v11, v6, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 26
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    .line 27
    sget-object v10, Lo1/g$a;->g:Lo1/g$a$b;

    .line 28
    invoke-static {v15, v6, v10}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 29
    sget-object v6, Lo1/g$a;->h:Lo1/g$a$a;

    .line 30
    invoke-static {v15, v6}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 31
    sget-object v6, Lo1/g$a;->d:Lo1/g$a$d;

    .line 32
    invoke-static {v5, v6, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    const v5, -0x62aaef1

    .line 33
    invoke-virtual {v15, v5}, Lz0/q;->P(I)V

    if-nez v9, :cond_21

    move v2, v7

    move-object/from16 v19, v9

    goto/16 :goto_1c

    .line 34
    :cond_21
    sget-object v5, LRb/n;->e:Lz0/E1;

    .line 35
    invoke-virtual {v15, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v5

    .line 36
    check-cast v5, Lbc/g;

    .line 37
    iget-object v5, v5, Lbc/g;->w:Lg8/a;

    .line 38
    invoke-virtual {v5, v15}, Lg8/a;->d(Lz0/n;)Lz1/X;

    move-result-object v24

    .line 39
    sget-object v5, LRb/n;->d:Lz0/E1;

    .line 40
    invoke-virtual {v15, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v5

    .line 41
    check-cast v5, Lbc/a;

    .line 42
    iget-wide v5, v5, Lbc/a;->A:J

    const/16 v23, 0x0

    const/16 v26, 0x0

    move v10, v7

    move-wide v6, v5

    const/4 v5, 0x0

    move v12, v4

    move v11, v8

    move-object v4, v9

    const-wide/16 v8, 0x0

    move v13, v10

    const/4 v10, 0x0

    move v14, v11

    const/4 v11, 0x0

    move/from16 v16, v12

    const/4 v12, 0x0

    move/from16 v17, v13

    move/from16 v18, v14

    const-wide/16 v13, 0x0

    move-object/from16 v25, v15

    const/4 v15, 0x0

    move/from16 v19, v16

    const/16 v16, 0x0

    move/from16 v20, v17

    move/from16 v21, v18

    const-wide/16 v17, 0x0

    move/from16 v22, v19

    const/16 v19, 0x0

    move/from16 v27, v20

    const/16 v20, 0x0

    move/from16 v28, v21

    const/16 v21, 0x0

    move/from16 v37, v22

    const/16 v22, 0x0

    move/from16 v38, v27

    const/16 v27, 0x0

    move/from16 v39, v28

    const v28, 0x1fffa

    move/from16 v2, v38

    .line 43
    invoke-static/range {v4 .. v28}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    move-object/from16 v19, v4

    move-object/from16 v15, v25

    const v4, 0x7f0705a8

    .line 44
    invoke-static {v15, v4}, LE1/M;->f(Lz0/n;I)F

    move-result v4

    invoke-static {v0, v4}, LS/f1;->f(LO0/i;F)LO0/i;

    move-result-object v4

    invoke-static {v4, v15}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 45
    :goto_1c
    invoke-virtual {v15, v2}, Lz0/q;->Y(Z)V

    const/high16 v12, 0x3f800000    # 1.0f

    .line 46
    invoke-static {v1, v12}, LS/f1;->e(LO0/i;F)LO0/i;

    move-result-object v2

    .line 47
    sget-object v4, LRb/n;->e:Lz0/E1;

    .line 48
    invoke-virtual {v15, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v4

    .line 49
    check-cast v4, Lbc/g;

    .line 50
    iget-object v4, v4, Lbc/g;->l:Lg8/a;

    .line 51
    invoke-virtual {v4, v15}, Lg8/a;->d(Lz0/n;)Lz1/X;

    move-result-object v4

    shl-int/lit8 v5, v30, 0x3

    and-int/lit8 v6, v5, 0x70

    or-int v6, v6, v29

    and-int/lit16 v5, v5, 0x380

    or-int/2addr v5, v6

    const/high16 v6, 0x70000

    and-int v6, v30, v6

    or-int/2addr v5, v6

    shl-int/lit8 v6, v30, 0x9

    const/high16 v7, 0x70000000

    and-int/2addr v6, v7

    or-int v16, v5, v6

    shr-int/lit8 v5, v30, 0x15

    and-int/lit16 v5, v5, 0x3fe

    shl-int/lit8 v6, v31, 0x9

    and-int/lit16 v6, v6, 0x1c00

    or-int v17, v5, v6

    const/4 v8, 0x1

    const/4 v14, 0x0

    move-object v13, v3

    move-object v3, v4

    const/4 v4, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/16 v18, 0x40d0

    move-object/from16 v20, v0

    move-object/from16 v21, v1

    move-object v0, v2

    move-object/from16 v5, v32

    move/from16 v9, v33

    move/from16 v10, v34

    move/from16 v11, v35

    move-object/from16 v12, v36

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    .line 52
    invoke-static/range {v0 .. v18}, LXb/m;->a(LO0/i;Ljava/lang/String;Loi/l;Lz1/X;ILjava/lang/String;LH0/h;ZZZIILoi/a;Loi/p;Lw0/u5;Lz0/n;III)V

    const/4 v14, 0x1

    .line 53
    invoke-virtual {v15, v14}, Lz0/q;->Y(Z)V

    move-object v6, v5

    move v7, v9

    move v8, v10

    move v9, v11

    move-object v10, v12

    move-object v11, v13

    move-object/from16 v5, v19

    move-object/from16 v3, v20

    move-object/from16 v4, v21

    .line 54
    :goto_1d
    invoke-virtual {v15}, Lz0/q;->a0()Lz0/S0;

    move-result-object v15

    if-eqz v15, :cond_22

    new-instance v0, La9/r;

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move/from16 v12, p12

    move/from16 v13, p13

    move/from16 v14, p14

    invoke-direct/range {v0 .. v14}, La9/r;-><init>(Ljava/lang/String;Loi/l;LO0/i$a;LO0/i;Ljava/lang/String;Ljava/lang/String;ZIILoi/a;LH0/h;III)V

    .line 55
    iput-object v0, v15, Lz0/S0;->d:Loi/p;

    :cond_22
    return-void
.end method
