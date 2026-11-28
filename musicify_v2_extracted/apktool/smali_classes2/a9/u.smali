.class public final La9/u;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(ILO0/i$a;Ljava/lang/String;Lz0/n;)V
    .locals 29

    .line 1
    move/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    const-string v2, "text"

    .line 6
    .line 7
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const v2, -0x2ba9c6fa

    .line 11
    .line 12
    .line 13
    move-object/from16 v3, p3

    .line 14
    .line 15
    invoke-interface {v3, v2}, Lz0/n;->i(I)Lz0/q;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {v2, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    if-eqz v3, :cond_0

    .line 24
    .line 25
    const/4 v3, 0x4

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 v3, 0x2

    .line 28
    :goto_0
    or-int/2addr v3, v0

    .line 29
    or-int/lit8 v3, v3, 0x30

    .line 30
    .line 31
    and-int/lit8 v4, v3, 0x13

    .line 32
    .line 33
    const/16 v5, 0x12

    .line 34
    .line 35
    if-ne v4, v5, :cond_2

    .line 36
    .line 37
    invoke-virtual {v2}, Lz0/q;->j()Z

    .line 38
    .line 39
    .line 40
    move-result v4

    .line 41
    if-nez v4, :cond_1

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_1
    invoke-virtual {v2}, Lz0/q;->I()V

    .line 45
    .line 46
    .line 47
    move-object/from16 v22, v2

    .line 48
    .line 49
    move-object/from16 v2, p1

    .line 50
    .line 51
    goto/16 :goto_2

    .line 52
    .line 53
    :cond_2
    :goto_1
    sget-object v4, LO0/i$a;->a:LO0/i$a;

    .line 54
    .line 55
    const/high16 v5, 0x3f800000    # 1.0f

    .line 56
    .line 57
    invoke-static {v4, v5}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 58
    .line 59
    .line 60
    move-result-object v5

    .line 61
    const v6, 0x7f0700e6

    .line 62
    .line 63
    .line 64
    invoke-static {v2, v6}, LE1/M;->f(Lz0/n;I)F

    .line 65
    .line 66
    .line 67
    move-result v6

    .line 68
    const v7, 0x7f07050d

    .line 69
    .line 70
    .line 71
    invoke-static {v2, v7}, LE1/M;->f(Lz0/n;I)F

    .line 72
    .line 73
    .line 74
    move-result v7

    .line 75
    invoke-static {v5, v6, v7}, LS/O0;->g(LO0/i;FF)LO0/i;

    .line 76
    .line 77
    .line 78
    move-result-object v5

    .line 79
    sget-object v6, LRb/n;->e:Lz0/E1;

    .line 80
    .line 81
    invoke-virtual {v2, v6}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v6

    .line 85
    check-cast v6, Lbc/g;

    .line 86
    .line 87
    iget-object v6, v6, Lbc/g;->t:Lg8/a;

    .line 88
    .line 89
    invoke-virtual {v6, v2}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 90
    .line 91
    .line 92
    move-result-object v21

    .line 93
    sget-object v6, LRb/n;->d:Lz0/E1;

    .line 94
    .line 95
    invoke-virtual {v2, v6}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v6

    .line 99
    check-cast v6, Lbc/a;

    .line 100
    .line 101
    iget-wide v6, v6, Lbc/a;->A:J

    .line 102
    .line 103
    and-int/lit8 v23, v3, 0xe

    .line 104
    .line 105
    const/16 v19, 0x0

    .line 106
    .line 107
    const/16 v20, 0x0

    .line 108
    .line 109
    move-wide/from16 v27, v6

    .line 110
    .line 111
    move-object v7, v4

    .line 112
    move-wide/from16 v3, v27

    .line 113
    .line 114
    move-object/from16 v22, v2

    .line 115
    .line 116
    move-object v2, v5

    .line 117
    const-wide/16 v5, 0x0

    .line 118
    .line 119
    move-object v8, v7

    .line 120
    const/4 v7, 0x0

    .line 121
    move-object v9, v8

    .line 122
    const/4 v8, 0x0

    .line 123
    move-object v10, v9

    .line 124
    const/4 v9, 0x0

    .line 125
    move-object v12, v10

    .line 126
    const-wide/16 v10, 0x0

    .line 127
    .line 128
    move-object v13, v12

    .line 129
    const/4 v12, 0x0

    .line 130
    move-object v14, v13

    .line 131
    const/4 v13, 0x0

    .line 132
    move-object/from16 v16, v14

    .line 133
    .line 134
    const-wide/16 v14, 0x0

    .line 135
    .line 136
    move-object/from16 v17, v16

    .line 137
    .line 138
    const/16 v16, 0x0

    .line 139
    .line 140
    move-object/from16 v18, v17

    .line 141
    .line 142
    const/16 v17, 0x0

    .line 143
    .line 144
    move-object/from16 v24, v18

    .line 145
    .line 146
    const/16 v18, 0x0

    .line 147
    .line 148
    move-object/from16 v25, v24

    .line 149
    .line 150
    const/16 v24, 0x0

    .line 151
    .line 152
    move-object/from16 v26, v25

    .line 153
    .line 154
    const v25, 0x1fff8

    .line 155
    .line 156
    .line 157
    invoke-static/range {v1 .. v25}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 158
    .line 159
    .line 160
    move-object/from16 v2, v26

    .line 161
    .line 162
    :goto_2
    invoke-virtual/range {v22 .. v22}, Lz0/q;->a0()Lz0/S0;

    .line 163
    .line 164
    .line 165
    move-result-object v3

    .line 166
    if-eqz v3, :cond_3

    .line 167
    .line 168
    new-instance v4, La9/t;

    .line 169
    .line 170
    invoke-direct {v4, v1, v2, v0}, La9/t;-><init>(Ljava/lang/String;LO0/i$a;I)V

    .line 171
    .line 172
    .line 173
    iput-object v4, v3, Lz0/S0;->d:Loi/p;

    .line 174
    .line 175
    :cond_3
    return-void
.end method
