.class public final Lac/g;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i$a;Ljava/lang/String;Lz1/X;JLz0/n;I)V
    .locals 25

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    const-string v1, "text"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const v1, 0x7b4c650b

    .line 9
    .line 10
    .line 11
    move-object/from16 v2, p5

    .line 12
    .line 13
    invoke-interface {v2, v1}, Lz0/n;->i(I)Lz0/q;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    or-int/lit8 v2, p6, 0x6

    .line 18
    .line 19
    invoke-virtual {v1, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    if-eqz v3, :cond_0

    .line 24
    .line 25
    const/16 v3, 0x20

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/16 v3, 0x10

    .line 29
    .line 30
    :goto_0
    or-int/2addr v2, v3

    .line 31
    or-int/lit16 v2, v2, 0x480

    .line 32
    .line 33
    and-int/lit16 v3, v2, 0x493

    .line 34
    .line 35
    const/16 v4, 0x492

    .line 36
    .line 37
    if-ne v3, v4, :cond_2

    .line 38
    .line 39
    invoke-virtual {v1}, Lz0/q;->j()Z

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    if-nez v3, :cond_1

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_1
    invoke-virtual {v1}, Lz0/q;->I()V

    .line 47
    .line 48
    .line 49
    move-object/from16 v3, p2

    .line 50
    .line 51
    move-wide/from16 v4, p3

    .line 52
    .line 53
    move-object/from16 v21, v1

    .line 54
    .line 55
    move-object/from16 v1, p0

    .line 56
    .line 57
    goto :goto_4

    .line 58
    :cond_2
    :goto_1
    invoke-virtual {v1}, Lz0/q;->z0()V

    .line 59
    .line 60
    .line 61
    and-int/lit8 v3, p6, 0x1

    .line 62
    .line 63
    if-eqz v3, :cond_4

    .line 64
    .line 65
    invoke-virtual {v1}, Lz0/q;->g0()Z

    .line 66
    .line 67
    .line 68
    move-result v3

    .line 69
    if-eqz v3, :cond_3

    .line 70
    .line 71
    goto :goto_2

    .line 72
    :cond_3
    invoke-virtual {v1}, Lz0/q;->I()V

    .line 73
    .line 74
    .line 75
    and-int/lit16 v2, v2, -0x1f81

    .line 76
    .line 77
    move-object/from16 v3, p0

    .line 78
    .line 79
    move-object/from16 v20, p2

    .line 80
    .line 81
    move-wide/from16 v5, p3

    .line 82
    .line 83
    goto :goto_3

    .line 84
    :cond_4
    :goto_2
    sget-object v3, LO0/i$a;->a:LO0/i$a;

    .line 85
    .line 86
    sget-object v4, LRb/n;->e:Lz0/E1;

    .line 87
    .line 88
    invoke-virtual {v1, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v4

    .line 92
    check-cast v4, Lbc/g;

    .line 93
    .line 94
    iget-object v4, v4, Lbc/g;->l:Lg8/a;

    .line 95
    .line 96
    invoke-virtual {v4, v1}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 97
    .line 98
    .line 99
    move-result-object v4

    .line 100
    invoke-static {v1}, LRb/a;->f(Lz0/n;)J

    .line 101
    .line 102
    .line 103
    move-result-wide v5

    .line 104
    and-int/lit16 v2, v2, -0x1f81

    .line 105
    .line 106
    move-object/from16 v20, v4

    .line 107
    .line 108
    :goto_3
    invoke-virtual {v1}, Lz0/q;->Z()V

    .line 109
    .line 110
    .line 111
    shr-int/lit8 v2, v2, 0x3

    .line 112
    .line 113
    and-int/lit8 v2, v2, 0xe

    .line 114
    .line 115
    or-int/lit8 v22, v2, 0x30

    .line 116
    .line 117
    const/16 v18, 0x0

    .line 118
    .line 119
    const/16 v19, 0x0

    .line 120
    .line 121
    move-object/from16 v21, v1

    .line 122
    .line 123
    move-object v1, v3

    .line 124
    move-wide v2, v5

    .line 125
    const-wide/16 v4, 0x0

    .line 126
    .line 127
    const/4 v6, 0x0

    .line 128
    const/4 v7, 0x0

    .line 129
    const/4 v8, 0x0

    .line 130
    const-wide/16 v9, 0x0

    .line 131
    .line 132
    const/4 v11, 0x0

    .line 133
    const/4 v12, 0x0

    .line 134
    const-wide/16 v13, 0x0

    .line 135
    .line 136
    const/4 v15, 0x0

    .line 137
    const/16 v16, 0x0

    .line 138
    .line 139
    const/16 v17, 0x0

    .line 140
    .line 141
    const/16 v23, 0x0

    .line 142
    .line 143
    const v24, 0x1fff8

    .line 144
    .line 145
    .line 146
    invoke-static/range {v0 .. v24}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 147
    .line 148
    .line 149
    move-wide v4, v2

    .line 150
    move-object/from16 v3, v20

    .line 151
    .line 152
    :goto_4
    invoke-virtual/range {v21 .. v21}, Lz0/q;->a0()Lz0/S0;

    .line 153
    .line 154
    .line 155
    move-result-object v7

    .line 156
    if-eqz v7, :cond_5

    .line 157
    .line 158
    new-instance v0, Lac/f;

    .line 159
    .line 160
    move-object/from16 v2, p1

    .line 161
    .line 162
    move/from16 v6, p6

    .line 163
    .line 164
    invoke-direct/range {v0 .. v6}, Lac/f;-><init>(LO0/i$a;Ljava/lang/String;Lz1/X;JI)V

    .line 165
    .line 166
    .line 167
    iput-object v0, v7, Lz0/S0;->d:Loi/p;

    .line 168
    .line 169
    :cond_5
    return-void
.end method
