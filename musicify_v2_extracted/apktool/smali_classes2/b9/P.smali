.class public final Lb9/P;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Ljava/lang/String;Loi/a;Lz0/n;I)V
    .locals 25
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v5, p1

    .line 4
    .line 5
    const v1, -0x3a31b704

    .line 6
    .line 7
    .line 8
    move-object/from16 v2, p2

    .line 9
    .line 10
    invoke-interface {v2, v1}, Lz0/n;->i(I)Lz0/q;

    .line 11
    .line 12
    .line 13
    move-result-object v7

    .line 14
    invoke-virtual {v7, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    const/4 v1, 0x4

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v1, 0x2

    .line 23
    :goto_0
    or-int v1, p3, v1

    .line 24
    .line 25
    invoke-virtual {v7, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-eqz v2, :cond_1

    .line 30
    .line 31
    const/16 v2, 0x20

    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_1
    const/16 v2, 0x10

    .line 35
    .line 36
    :goto_1
    or-int v8, v1, v2

    .line 37
    .line 38
    and-int/lit8 v1, v8, 0x13

    .line 39
    .line 40
    const/16 v2, 0x12

    .line 41
    .line 42
    if-ne v1, v2, :cond_3

    .line 43
    .line 44
    invoke-virtual {v7}, Lz0/q;->j()Z

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    if-nez v1, :cond_2

    .line 49
    .line 50
    goto :goto_2

    .line 51
    :cond_2
    invoke-virtual {v7}, Lz0/q;->I()V

    .line 52
    .line 53
    .line 54
    move-object/from16 v21, v7

    .line 55
    .line 56
    goto :goto_3

    .line 57
    :cond_3
    :goto_2
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 58
    .line 59
    const/4 v3, 0x0

    .line 60
    const/4 v4, 0x0

    .line 61
    const/4 v2, 0x0

    .line 62
    const/16 v6, 0xf

    .line 63
    .line 64
    invoke-static/range {v1 .. v6}, LK/U;->c(LO0/i;ZLjava/lang/String;Lw1/l;Loi/a;I)LO0/i;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    const v2, 0x7f0700e6

    .line 69
    .line 70
    .line 71
    invoke-static {v7, v2}, LE1/M;->f(Lz0/n;I)F

    .line 72
    .line 73
    .line 74
    move-result v2

    .line 75
    invoke-static {v1, v2}, LS/O0;->f(LO0/i;F)LO0/i;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    sget-object v2, LRb/n;->e:Lz0/E1;

    .line 80
    .line 81
    invoke-virtual {v7, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v2

    .line 85
    check-cast v2, Lbc/g;

    .line 86
    .line 87
    iget-object v2, v2, Lbc/g;->n:Lg8/a;

    .line 88
    .line 89
    invoke-virtual {v2, v7}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 90
    .line 91
    .line 92
    move-result-object v20

    .line 93
    sget-object v2, LRb/n;->d:Lz0/E1;

    .line 94
    .line 95
    invoke-virtual {v7, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v2

    .line 99
    check-cast v2, Lbc/a;

    .line 100
    .line 101
    iget-wide v2, v2, Lbc/a;->J:J

    .line 102
    .line 103
    and-int/lit8 v22, v8, 0xe

    .line 104
    .line 105
    const/16 v18, 0x0

    .line 106
    .line 107
    const/16 v19, 0x0

    .line 108
    .line 109
    const-wide/16 v4, 0x0

    .line 110
    .line 111
    const/4 v6, 0x0

    .line 112
    move-object/from16 v21, v7

    .line 113
    .line 114
    const/4 v7, 0x0

    .line 115
    const/4 v8, 0x0

    .line 116
    const-wide/16 v9, 0x0

    .line 117
    .line 118
    const/4 v11, 0x0

    .line 119
    const/4 v12, 0x0

    .line 120
    const-wide/16 v13, 0x0

    .line 121
    .line 122
    const/4 v15, 0x0

    .line 123
    const/16 v16, 0x0

    .line 124
    .line 125
    const/16 v17, 0x0

    .line 126
    .line 127
    const/16 v23, 0x0

    .line 128
    .line 129
    const v24, 0x1fff8

    .line 130
    .line 131
    .line 132
    invoke-static/range {v0 .. v24}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 133
    .line 134
    .line 135
    :goto_3
    invoke-virtual/range {v21 .. v21}, Lz0/q;->a0()Lz0/S0;

    .line 136
    .line 137
    .line 138
    move-result-object v1

    .line 139
    if-eqz v1, :cond_4

    .line 140
    .line 141
    new-instance v2, Lb9/O;

    .line 142
    .line 143
    move-object/from16 v5, p1

    .line 144
    .line 145
    move/from16 v3, p3

    .line 146
    .line 147
    invoke-direct {v2, v0, v5, v3}, Lb9/O;-><init>(Ljava/lang/String;Loi/a;I)V

    .line 148
    .line 149
    .line 150
    iput-object v2, v1, Lz0/S0;->d:Loi/p;

    .line 151
    .line 152
    :cond_4
    return-void
.end method
