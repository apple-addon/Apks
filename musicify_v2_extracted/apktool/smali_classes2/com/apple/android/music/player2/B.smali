.class public final Lcom/apple/android/music/player2/B;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;ZLcom/apple/android/music/player2/H$a;Loi/a;ZLz0/n;I)V
    .locals 14

    .line 1
    move-object/from16 v3, p2

    .line 2
    .line 3
    move-object/from16 v9, p3

    .line 4
    .line 5
    const-string v0, "onClick"

    .line 6
    .line 7
    invoke-static {v9, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const v0, 0x3224c838

    .line 11
    .line 12
    .line 13
    move-object/from16 v1, p5

    .line 14
    .line 15
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 16
    .line 17
    .line 18
    move-result-object v11

    .line 19
    invoke-virtual {v11, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    const/4 v0, 0x4

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 v0, 0x2

    .line 28
    :goto_0
    or-int v0, p6, v0

    .line 29
    .line 30
    invoke-virtual {v11, p1}, Lz0/q;->c(Z)Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-eqz v1, :cond_1

    .line 35
    .line 36
    const/16 v1, 0x20

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_1
    const/16 v1, 0x10

    .line 40
    .line 41
    :goto_1
    or-int/2addr v0, v1

    .line 42
    invoke-virtual {v11, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    if-eqz v1, :cond_2

    .line 47
    .line 48
    const/16 v1, 0x100

    .line 49
    .line 50
    goto :goto_2

    .line 51
    :cond_2
    const/16 v1, 0x80

    .line 52
    .line 53
    :goto_2
    or-int/2addr v0, v1

    .line 54
    invoke-virtual {v11, v9}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    if-eqz v1, :cond_3

    .line 59
    .line 60
    const/16 v1, 0x800

    .line 61
    .line 62
    goto :goto_3

    .line 63
    :cond_3
    const/16 v1, 0x400

    .line 64
    .line 65
    :goto_3
    or-int/2addr v0, v1

    .line 66
    move/from16 v5, p4

    .line 67
    .line 68
    invoke-virtual {v11, v5}, Lz0/q;->c(Z)Z

    .line 69
    .line 70
    .line 71
    move-result v1

    .line 72
    if-eqz v1, :cond_4

    .line 73
    .line 74
    const/16 v1, 0x4000

    .line 75
    .line 76
    goto :goto_4

    .line 77
    :cond_4
    const/16 v1, 0x2000

    .line 78
    .line 79
    :goto_4
    or-int/2addr v0, v1

    .line 80
    and-int/lit16 v1, v0, 0x2493

    .line 81
    .line 82
    const/16 v2, 0x2492

    .line 83
    .line 84
    if-ne v1, v2, :cond_6

    .line 85
    .line 86
    invoke-virtual {v11}, Lz0/q;->j()Z

    .line 87
    .line 88
    .line 89
    move-result v1

    .line 90
    if-nez v1, :cond_5

    .line 91
    .line 92
    goto :goto_5

    .line 93
    :cond_5
    invoke-virtual {v11}, Lz0/q;->I()V

    .line 94
    .line 95
    .line 96
    goto :goto_6

    .line 97
    :cond_6
    :goto_5
    const/4 v6, 0x0

    .line 98
    const/4 v8, 0x0

    .line 99
    const/4 v5, 0x0

    .line 100
    const/16 v10, 0x18

    .line 101
    .line 102
    move-object v4, p0

    .line 103
    move/from16 v7, p4

    .line 104
    .line 105
    invoke-static/range {v4 .. v10}, LK/U;->b(LO0/i;LQ/k;LK/I0;ZLw1/l;Loi/a;I)LO0/i;

    .line 106
    .line 107
    .line 108
    move-result-object v5

    .line 109
    sget-object v7, LO0/c$a;->e:LO0/e;

    .line 110
    .line 111
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 112
    .line 113
    .line 114
    move-result-object v4

    .line 115
    new-instance v1, Lcom/apple/android/music/player2/A;

    .line 116
    .line 117
    invoke-direct {v1, v3}, Lcom/apple/android/music/player2/A;-><init>(Lcom/apple/android/music/player2/H$a;)V

    .line 118
    .line 119
    .line 120
    const v2, -0x4e97d3c5

    .line 121
    .line 122
    .line 123
    const/4 v6, 0x1

    .line 124
    invoke-static {v2, v6, v1, v11}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 125
    .line 126
    .line 127
    move-result-object v10

    .line 128
    shr-int/lit8 v0, v0, 0x3

    .line 129
    .line 130
    and-int/lit8 v0, v0, 0xe

    .line 131
    .line 132
    const v1, 0x186c00

    .line 133
    .line 134
    .line 135
    or-int v12, v0, v1

    .line 136
    .line 137
    const-string v8, "play_pause_switcher"

    .line 138
    .line 139
    const/4 v9, 0x0

    .line 140
    const/4 v6, 0x0

    .line 141
    const/16 v13, 0x24

    .line 142
    .line 143
    invoke-static/range {v4 .. v13}, LH/c;->b(Ljava/lang/Object;LO0/i;Loi/l;LO0/c;Ljava/lang/String;Loi/l;Loi/r;Lz0/n;II)V

    .line 144
    .line 145
    .line 146
    :goto_6
    invoke-virtual {v11}, Lz0/q;->a0()Lz0/S0;

    .line 147
    .line 148
    .line 149
    move-result-object v7

    .line 150
    if-eqz v7, :cond_7

    .line 151
    .line 152
    new-instance v0, Lcom/apple/android/music/player2/z;

    .line 153
    .line 154
    move-object v1, p0

    .line 155
    move v2, p1

    .line 156
    move-object/from16 v4, p3

    .line 157
    .line 158
    move/from16 v5, p4

    .line 159
    .line 160
    move/from16 v6, p6

    .line 161
    .line 162
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/player2/z;-><init>(LO0/i;ZLcom/apple/android/music/player2/H$a;Loi/a;ZI)V

    .line 163
    .line 164
    .line 165
    iput-object v0, v7, Lz0/S0;->d:Loi/p;

    .line 166
    .line 167
    :cond_7
    return-void
.end method
