.class public final LSb/Z1;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;JFLz0/n;I)V
    .locals 11

    .line 1
    const v0, 0x7b9c02fc

    .line 2
    .line 3
    .line 4
    invoke-interface {p4, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object v7

    .line 8
    invoke-virtual {v7, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    const/4 v0, 0x4

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x2

    .line 17
    :goto_0
    or-int v0, p5, v0

    .line 18
    .line 19
    invoke-virtual {v7, p1, p2}, Lz0/q;->f(J)Z

    .line 20
    .line 21
    .line 22
    move-result v4

    .line 23
    if-eqz v4, :cond_1

    .line 24
    .line 25
    const/16 v4, 0x20

    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_1
    const/16 v4, 0x10

    .line 29
    .line 30
    :goto_1
    or-int/2addr v0, v4

    .line 31
    or-int/lit16 v0, v0, 0x80

    .line 32
    .line 33
    and-int/lit16 v4, v0, 0x93

    .line 34
    .line 35
    const/16 v5, 0x92

    .line 36
    .line 37
    if-ne v4, v5, :cond_3

    .line 38
    .line 39
    invoke-virtual {v7}, Lz0/q;->j()Z

    .line 40
    .line 41
    .line 42
    move-result v4

    .line 43
    if-nez v4, :cond_2

    .line 44
    .line 45
    goto :goto_2

    .line 46
    :cond_2
    invoke-virtual {v7}, Lz0/q;->I()V

    .line 47
    .line 48
    .line 49
    move v4, p3

    .line 50
    goto :goto_5

    .line 51
    :cond_3
    :goto_2
    invoke-virtual {v7}, Lz0/q;->z0()V

    .line 52
    .line 53
    .line 54
    and-int/lit8 v4, p5, 0x1

    .line 55
    .line 56
    if-eqz v4, :cond_5

    .line 57
    .line 58
    invoke-virtual {v7}, Lz0/q;->g0()Z

    .line 59
    .line 60
    .line 61
    move-result v4

    .line 62
    if-eqz v4, :cond_4

    .line 63
    .line 64
    goto :goto_3

    .line 65
    :cond_4
    invoke-virtual {v7}, Lz0/q;->I()V

    .line 66
    .line 67
    .line 68
    and-int/lit16 v0, v0, -0x381

    .line 69
    .line 70
    move v4, v0

    .line 71
    move v0, p3

    .line 72
    goto :goto_4

    .line 73
    :cond_5
    :goto_3
    sget v4, LSb/X1;->a:F

    .line 74
    .line 75
    invoke-static {v4, v7}, Lcom/apple/android/music/utils/ExtensionsKt;->h(FLz0/n;)F

    .line 76
    .line 77
    .line 78
    move-result v4

    .line 79
    and-int/lit16 v0, v0, -0x381

    .line 80
    .line 81
    move v10, v4

    .line 82
    move v4, v0

    .line 83
    move v0, v10

    .line 84
    :goto_4
    invoke-virtual {v7}, Lz0/q;->Z()V

    .line 85
    .line 86
    .line 87
    move v5, v4

    .line 88
    invoke-static {p0, v0}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 89
    .line 90
    .line 91
    move-result-object v4

    .line 92
    const v6, 0x7f080681

    .line 93
    .line 94
    .line 95
    const/4 v8, 0x6

    .line 96
    invoke-static {v6, v7, v8}, Lu1/c;->a(ILz0/n;I)LZ0/c;

    .line 97
    .line 98
    .line 99
    move-result-object v6

    .line 100
    const v9, 0x7f140bcc

    .line 101
    .line 102
    .line 103
    invoke-static {v7, v9}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v9

    .line 107
    shl-int/2addr v5, v8

    .line 108
    and-int/lit16 v5, v5, 0x1c00

    .line 109
    .line 110
    const/16 v8, 0x8

    .line 111
    .line 112
    or-int/2addr v8, v5

    .line 113
    move-object v3, v9

    .line 114
    const/4 v9, 0x0

    .line 115
    move-object v2, v6

    .line 116
    move-wide v5, p1

    .line 117
    invoke-static/range {v2 .. v9}, Lw0/R1;->b(LZ0/c;Ljava/lang/String;LO0/i;JLz0/n;II)V

    .line 118
    .line 119
    .line 120
    move v4, v0

    .line 121
    :goto_5
    invoke-virtual {v7}, Lz0/q;->a0()Lz0/S0;

    .line 122
    .line 123
    .line 124
    move-result-object v6

    .line 125
    if-eqz v6, :cond_6

    .line 126
    .line 127
    new-instance v0, LSb/Y1;

    .line 128
    .line 129
    move-object v1, p0

    .line 130
    move-wide v2, p1

    .line 131
    move/from16 v5, p5

    .line 132
    .line 133
    invoke-direct/range {v0 .. v5}, LSb/Y1;-><init>(LO0/i;JFI)V

    .line 134
    .line 135
    .line 136
    iput-object v0, v6, Lz0/S0;->d:Loi/p;

    .line 137
    .line 138
    :cond_6
    return-void
.end method
