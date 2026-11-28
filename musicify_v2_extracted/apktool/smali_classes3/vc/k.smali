.class public final Lvc/k;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Ljava/util/ArrayList;Lz0/n;I)V
    .locals 8
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    const v0, -0x16d4ed2

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object v5

    .line 8
    and-int/lit8 p1, p2, 0x1

    .line 9
    .line 10
    if-nez p1, :cond_1

    .line 11
    .line 12
    invoke-virtual {v5}, Lz0/q;->j()Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    if-nez p1, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    invoke-virtual {v5}, Lz0/q;->I()V

    .line 20
    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_1
    :goto_0
    sget-object p1, LX2/s$a;->a:LX2/s$a;

    .line 24
    .line 25
    invoke-static {p1}, Lg3/B;->g(LX2/s;)LX2/s;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-static {p1}, Lg3/B;->c(LX2/s;)LX2/s;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    sget-object v4, Lvc/c;->a:LH0/h;

    .line 34
    .line 35
    const/4 v2, 0x0

    .line 36
    const/4 v3, 0x0

    .line 37
    const/16 v6, 0xc00

    .line 38
    .line 39
    const/4 v7, 0x6

    .line 40
    invoke-static/range {v1 .. v7}, Lg3/y;->a(LX2/s;IILH0/h;Lz0/n;II)V

    .line 41
    .line 42
    .line 43
    :goto_1
    invoke-virtual {v5}, Lz0/q;->a0()Lz0/S0;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    if-eqz p1, :cond_2

    .line 48
    .line 49
    new-instance v0, Ll0/W0;

    .line 50
    .line 51
    invoke-direct {v0, p2, p0}, Ll0/W0;-><init>(ILjava/util/ArrayList;)V

    .line 52
    .line 53
    .line 54
    iput-object v0, p1, Lz0/S0;->d:Loi/p;

    .line 55
    .line 56
    :cond_2
    return-void
.end method

.method public static final b(ZLjava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;Lz0/n;II)V
    .locals 16

    .line 1
    move-object/from16 v3, p2

    .line 2
    .line 3
    move/from16 v5, p5

    .line 4
    .line 5
    const v0, 0x3d7f2c63

    .line 6
    .line 7
    .line 8
    move-object/from16 v1, p4

    .line 9
    .line 10
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 11
    .line 12
    .line 13
    move-result-object v13

    .line 14
    move/from16 v1, p0

    .line 15
    .line 16
    invoke-virtual {v13, v1}, Lz0/q;->c(Z)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    const/4 v0, 0x4

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 v0, 0x2

    .line 25
    :goto_0
    or-int/2addr v0, v5

    .line 26
    move-object/from16 v2, p1

    .line 27
    .line 28
    invoke-virtual {v13, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v4

    .line 32
    if-eqz v4, :cond_1

    .line 33
    .line 34
    const/16 v4, 0x20

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_1
    const/16 v4, 0x10

    .line 38
    .line 39
    :goto_1
    or-int/2addr v0, v4

    .line 40
    and-int/lit16 v4, v5, 0x180

    .line 41
    .line 42
    if-nez v4, :cond_3

    .line 43
    .line 44
    invoke-virtual {v13, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v4

    .line 48
    if-eqz v4, :cond_2

    .line 49
    .line 50
    const/16 v4, 0x100

    .line 51
    .line 52
    goto :goto_2

    .line 53
    :cond_2
    const/16 v4, 0x80

    .line 54
    .line 55
    :goto_2
    or-int/2addr v0, v4

    .line 56
    :cond_3
    and-int/lit8 v4, p6, 0x8

    .line 57
    .line 58
    if-eqz v4, :cond_4

    .line 59
    .line 60
    or-int/lit16 v0, v0, 0xc00

    .line 61
    .line 62
    move-object/from16 v6, p3

    .line 63
    .line 64
    goto :goto_4

    .line 65
    :cond_4
    move-object/from16 v6, p3

    .line 66
    .line 67
    invoke-virtual {v13, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result v7

    .line 71
    if-eqz v7, :cond_5

    .line 72
    .line 73
    const/16 v7, 0x800

    .line 74
    .line 75
    goto :goto_3

    .line 76
    :cond_5
    const/16 v7, 0x400

    .line 77
    .line 78
    :goto_3
    or-int/2addr v0, v7

    .line 79
    :goto_4
    and-int/lit16 v7, v0, 0x493

    .line 80
    .line 81
    const/16 v8, 0x492

    .line 82
    .line 83
    if-ne v7, v8, :cond_7

    .line 84
    .line 85
    invoke-virtual {v13}, Lz0/q;->j()Z

    .line 86
    .line 87
    .line 88
    move-result v7

    .line 89
    if-nez v7, :cond_6

    .line 90
    .line 91
    goto :goto_5

    .line 92
    :cond_6
    invoke-virtual {v13}, Lz0/q;->I()V

    .line 93
    .line 94
    .line 95
    move-object v4, v6

    .line 96
    goto :goto_7

    .line 97
    :cond_7
    :goto_5
    if-eqz v4, :cond_8

    .line 98
    .line 99
    const/4 v4, 0x0

    .line 100
    move-object v11, v4

    .line 101
    goto :goto_6

    .line 102
    :cond_8
    move-object v11, v6

    .line 103
    :goto_6
    new-instance v4, Lvc/j;

    .line 104
    .line 105
    invoke-direct {v4, v11, v3}, Lvc/j;-><init>(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 106
    .line 107
    .line 108
    const v6, 0x7378a6e8

    .line 109
    .line 110
    .line 111
    const/4 v7, 0x1

    .line 112
    invoke-static {v6, v7, v4, v13}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 113
    .line 114
    .line 115
    move-result-object v12

    .line 116
    and-int/lit8 v4, v0, 0xe

    .line 117
    .line 118
    const/high16 v6, 0x180000

    .line 119
    .line 120
    or-int/2addr v4, v6

    .line 121
    and-int/lit8 v6, v0, 0x70

    .line 122
    .line 123
    or-int/2addr v4, v6

    .line 124
    shl-int/lit8 v0, v0, 0x6

    .line 125
    .line 126
    const/high16 v6, 0x70000

    .line 127
    .line 128
    and-int/2addr v0, v6

    .line 129
    or-int v14, v4, v0

    .line 130
    .line 131
    const/4 v9, 0x0

    .line 132
    const/4 v10, 0x0

    .line 133
    const/4 v8, 0x0

    .line 134
    const/16 v15, 0x1c

    .line 135
    .line 136
    move v6, v1

    .line 137
    move-object v7, v2

    .line 138
    invoke-static/range {v6 .. v15}, Lpc/l;->a(ZLjava/lang/String;ZZFLjava/lang/String;LH0/h;Lz0/n;II)V

    .line 139
    .line 140
    .line 141
    move-object v4, v11

    .line 142
    :goto_7
    invoke-virtual {v13}, Lz0/q;->a0()Lz0/S0;

    .line 143
    .line 144
    .line 145
    move-result-object v7

    .line 146
    if-eqz v7, :cond_9

    .line 147
    .line 148
    new-instance v0, Lvc/i;

    .line 149
    .line 150
    move/from16 v1, p0

    .line 151
    .line 152
    move-object/from16 v2, p1

    .line 153
    .line 154
    move/from16 v6, p6

    .line 155
    .line 156
    invoke-direct/range {v0 .. v6}, Lvc/i;-><init>(ZLjava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;II)V

    .line 157
    .line 158
    .line 159
    iput-object v0, v7, Lz0/S0;->d:Loi/p;

    .line 160
    .line 161
    :cond_9
    return-void
.end method

.method public static final c(Ljava/util/ArrayList;Lz0/n;I)V
    .locals 7

    .line 1
    const v0, -0x3ea27e81

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object v5

    .line 8
    invoke-virtual {v5, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    const/4 v0, 0x2

    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    const/4 p1, 0x4

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move p1, v0

    .line 18
    :goto_0
    or-int/2addr p1, p2

    .line 19
    and-int/lit8 v1, p1, 0x3

    .line 20
    .line 21
    if-ne v1, v0, :cond_2

    .line 22
    .line 23
    invoke-virtual {v5}, Lz0/q;->j()Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-nez v0, :cond_1

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_1
    invoke-virtual {v5}, Lz0/q;->I()V

    .line 31
    .line 32
    .line 33
    goto :goto_4

    .line 34
    :cond_2
    :goto_1
    const/4 v0, 0x0

    .line 35
    if-eqz p0, :cond_4

    .line 36
    .line 37
    invoke-interface {p0}, Ljava/util/Collection;->isEmpty()Z

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    if-eqz v1, :cond_3

    .line 42
    .line 43
    goto :goto_2

    .line 44
    :cond_3
    const v1, 0x41561100

    .line 45
    .line 46
    .line 47
    invoke-virtual {v5, v1}, Lz0/q;->P(I)V

    .line 48
    .line 49
    .line 50
    sget-object v4, Lvc/c;->c:LH0/h;

    .line 51
    .line 52
    and-int/lit8 p1, p1, 0xe

    .line 53
    .line 54
    or-int/lit16 v6, p1, 0x6000

    .line 55
    .line 56
    const/4 v2, 0x0

    .line 57
    const/4 v3, 0x0

    .line 58
    move-object v1, p0

    .line 59
    invoke-static/range {v1 .. v6}, Lpc/c0;->a(Ljava/util/List;LX2/s;LO1/f;Loi/q;Lz0/n;I)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v5, v0}, Lz0/q;->Y(Z)V

    .line 63
    .line 64
    .line 65
    goto :goto_4

    .line 66
    :cond_4
    :goto_2
    const p1, 0x4153311d

    .line 67
    .line 68
    .line 69
    invoke-virtual {v5, p1}, Lz0/q;->P(I)V

    .line 70
    .line 71
    .line 72
    new-instance v1, Ljava/util/ArrayList;

    .line 73
    .line 74
    const/16 p1, 0x8

    .line 75
    .line 76
    invoke-direct {v1, p1}, Ljava/util/ArrayList;-><init>(I)V

    .line 77
    .line 78
    .line 79
    move v2, v0

    .line 80
    :goto_3
    if-ge v2, p1, :cond_5

    .line 81
    .line 82
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 83
    .line 84
    .line 85
    move-result-object v3

    .line 86
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    add-int/lit8 v2, v2, 0x1

    .line 90
    .line 91
    goto :goto_3

    .line 92
    :cond_5
    sget-object v4, Lvc/c;->b:LH0/h;

    .line 93
    .line 94
    const/4 v2, 0x0

    .line 95
    const/4 v3, 0x0

    .line 96
    const/16 v6, 0x6000

    .line 97
    .line 98
    invoke-static/range {v1 .. v6}, Lpc/c0;->a(Ljava/util/List;LX2/s;LO1/f;Loi/q;Lz0/n;I)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v5, v0}, Lz0/q;->Y(Z)V

    .line 102
    .line 103
    .line 104
    :goto_4
    invoke-virtual {v5}, Lz0/q;->a0()Lz0/S0;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    if-eqz p1, :cond_6

    .line 109
    .line 110
    new-instance v0, Lb0/P;

    .line 111
    .line 112
    invoke-direct {v0, p2, p0}, Lb0/P;-><init>(ILjava/util/ArrayList;)V

    .line 113
    .line 114
    .line 115
    iput-object v0, p1, Lz0/S0;->d:Loi/p;

    .line 116
    .line 117
    :cond_6
    return-void
.end method
