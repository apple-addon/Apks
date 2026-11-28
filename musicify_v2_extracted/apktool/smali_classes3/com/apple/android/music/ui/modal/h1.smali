.class public final Lcom/apple/android/music/ui/modal/h1;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(ILO0/i;Ljava/lang/String;Loi/a;Lz0/n;Z)V
    .locals 25

    .line 1
    move-object/from16 v3, p2

    .line 2
    .line 3
    move-object/from16 v4, p3

    .line 4
    .line 5
    move/from16 v0, p5

    .line 6
    .line 7
    const-string v1, "text"

    .line 8
    .line 9
    invoke-static {v3, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v1, "onDismiss"

    .line 13
    .line 14
    invoke-static {v4, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const v1, 0x614a92bf

    .line 18
    .line 19
    .line 20
    move-object/from16 v2, p4

    .line 21
    .line 22
    invoke-interface {v2, v1}, Lz0/n;->i(I)Lz0/q;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    move-object/from16 v2, p1

    .line 27
    .line 28
    invoke-virtual {v1, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v5

    .line 32
    const/4 v6, 0x2

    .line 33
    if-eqz v5, :cond_0

    .line 34
    .line 35
    const/4 v5, 0x4

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    move v5, v6

    .line 38
    :goto_0
    or-int v5, p0, v5

    .line 39
    .line 40
    const/4 v7, 0x0

    .line 41
    invoke-virtual {v1, v7}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v7

    .line 45
    if-eqz v7, :cond_1

    .line 46
    .line 47
    const/16 v7, 0x20

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_1
    const/16 v7, 0x10

    .line 51
    .line 52
    :goto_1
    or-int/2addr v5, v7

    .line 53
    invoke-virtual {v1, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result v7

    .line 57
    if-eqz v7, :cond_2

    .line 58
    .line 59
    const/16 v7, 0x100

    .line 60
    .line 61
    goto :goto_2

    .line 62
    :cond_2
    const/16 v7, 0x80

    .line 63
    .line 64
    :goto_2
    or-int/2addr v5, v7

    .line 65
    invoke-virtual {v1, v0}, Lz0/q;->c(Z)Z

    .line 66
    .line 67
    .line 68
    move-result v7

    .line 69
    if-eqz v7, :cond_3

    .line 70
    .line 71
    const/16 v7, 0x800

    .line 72
    .line 73
    goto :goto_3

    .line 74
    :cond_3
    const/16 v7, 0x400

    .line 75
    .line 76
    :goto_3
    or-int/2addr v5, v7

    .line 77
    invoke-virtual {v1, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    move-result v7

    .line 81
    if-eqz v7, :cond_4

    .line 82
    .line 83
    const/16 v7, 0x4000

    .line 84
    .line 85
    goto :goto_4

    .line 86
    :cond_4
    const/16 v7, 0x2000

    .line 87
    .line 88
    :goto_4
    or-int/2addr v5, v7

    .line 89
    and-int/lit16 v7, v5, 0x2493

    .line 90
    .line 91
    const/16 v8, 0x2492

    .line 92
    .line 93
    if-ne v7, v8, :cond_6

    .line 94
    .line 95
    invoke-virtual {v1}, Lz0/q;->j()Z

    .line 96
    .line 97
    .line 98
    move-result v7

    .line 99
    if-nez v7, :cond_5

    .line 100
    .line 101
    goto :goto_5

    .line 102
    :cond_5
    invoke-virtual {v1}, Lz0/q;->I()V

    .line 103
    .line 104
    .line 105
    move-object/from16 v21, v1

    .line 106
    .line 107
    goto :goto_6

    .line 108
    :cond_6
    :goto_5
    shr-int/lit8 v7, v5, 0x9

    .line 109
    .line 110
    and-int/lit8 v7, v7, 0xe

    .line 111
    .line 112
    invoke-static {v0, v1, v7, v6}, Lw0/N2;->f(ZLz0/n;II)Lw0/n4;

    .line 113
    .line 114
    .line 115
    move-result-object v6

    .line 116
    new-instance v7, Lcom/apple/android/music/ui/modal/g1;

    .line 117
    .line 118
    invoke-direct {v7, v3}, Lcom/apple/android/music/ui/modal/g1;-><init>(Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    const v8, -0x7eec4df

    .line 122
    .line 123
    .line 124
    const/4 v9, 0x1

    .line 125
    invoke-static {v8, v9, v7, v1}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 126
    .line 127
    .line 128
    move-result-object v20

    .line 129
    shr-int/lit8 v7, v5, 0xc

    .line 130
    .line 131
    and-int/lit8 v7, v7, 0xe

    .line 132
    .line 133
    shl-int/lit8 v5, v5, 0x3

    .line 134
    .line 135
    and-int/lit8 v5, v5, 0x70

    .line 136
    .line 137
    or-int v22, v7, v5

    .line 138
    .line 139
    const/16 v18, 0x0

    .line 140
    .line 141
    const/16 v19, 0x0

    .line 142
    .line 143
    const/4 v7, 0x0

    .line 144
    const/4 v8, 0x0

    .line 145
    const/4 v9, 0x0

    .line 146
    const-wide/16 v10, 0x0

    .line 147
    .line 148
    const-wide/16 v12, 0x0

    .line 149
    .line 150
    const/4 v14, 0x0

    .line 151
    const-wide/16 v15, 0x0

    .line 152
    .line 153
    const/16 v17, 0x0

    .line 154
    .line 155
    const/16 v23, 0xc00

    .line 156
    .line 157
    const/16 v24, 0x1ff8

    .line 158
    .line 159
    move-object/from16 v21, v1

    .line 160
    .line 161
    move-object v5, v2

    .line 162
    invoke-static/range {v4 .. v24}, Lw0/N2;->a(Loi/a;LO0/i;Lw0/n4;FZLV0/f0;JJFJLoi/p;Lw0/x2;Lw0/O2;LH0/h;Lz0/n;III)V

    .line 163
    .line 164
    .line 165
    :goto_6
    invoke-virtual/range {v21 .. v21}, Lz0/q;->a0()Lz0/S0;

    .line 166
    .line 167
    .line 168
    move-result-object v6

    .line 169
    if-eqz v6, :cond_7

    .line 170
    .line 171
    new-instance v0, Lcom/apple/android/music/ui/modal/f1;

    .line 172
    .line 173
    move/from16 v1, p0

    .line 174
    .line 175
    move-object/from16 v2, p1

    .line 176
    .line 177
    move-object/from16 v4, p3

    .line 178
    .line 179
    move/from16 v5, p5

    .line 180
    .line 181
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/ui/modal/f1;-><init>(ILO0/i;Ljava/lang/String;Loi/a;Z)V

    .line 182
    .line 183
    .line 184
    iput-object v0, v6, Lz0/S0;->d:Loi/p;

    .line 185
    .line 186
    :cond_7
    return-void
.end method
