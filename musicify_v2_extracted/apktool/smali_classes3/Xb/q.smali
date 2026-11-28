.class public final LXb/q;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Ljava/lang/String;Lz0/n;I)V
    .locals 25

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const-string v1, "text"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const v1, 0x2db567c4

    .line 9
    .line 10
    .line 11
    move-object/from16 v2, p1

    .line 12
    .line 13
    invoke-interface {v2, v1}, Lz0/n;->i(I)Lz0/q;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v1, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    const/4 v3, 0x2

    .line 22
    if-eqz v2, :cond_0

    .line 23
    .line 24
    const/4 v2, 0x4

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    move v2, v3

    .line 27
    :goto_0
    or-int v2, p2, v2

    .line 28
    .line 29
    and-int/lit8 v4, v2, 0x3

    .line 30
    .line 31
    if-ne v4, v3, :cond_2

    .line 32
    .line 33
    invoke-virtual {v1}, Lz0/q;->j()Z

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    if-nez v3, :cond_1

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    invoke-virtual {v1}, Lz0/q;->I()V

    .line 41
    .line 42
    .line 43
    move-object/from16 v21, v1

    .line 44
    .line 45
    goto :goto_2

    .line 46
    :cond_2
    :goto_1
    sget-object v3, LO0/i$a;->a:LO0/i$a;

    .line 47
    .line 48
    sget v4, LXb/p;->b:F

    .line 49
    .line 50
    sget v5, LXb/p;->a:F

    .line 51
    .line 52
    invoke-static {v3, v5, v4}, LS/O0;->g(LO0/i;FF)LO0/i;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    sget-object v4, LRb/n;->d:Lz0/E1;

    .line 57
    .line 58
    invoke-virtual {v1, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v4

    .line 62
    check-cast v4, Lbc/a;

    .line 63
    .line 64
    iget-wide v4, v4, Lbc/a;->A:J

    .line 65
    .line 66
    sget-object v6, LRb/n;->e:Lz0/E1;

    .line 67
    .line 68
    invoke-virtual {v1, v6}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v6

    .line 72
    check-cast v6, Lbc/g;

    .line 73
    .line 74
    iget-object v6, v6, Lbc/g;->w:Lg8/a;

    .line 75
    .line 76
    invoke-virtual {v6, v1}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 77
    .line 78
    .line 79
    move-result-object v20

    .line 80
    and-int/lit8 v22, v2, 0xe

    .line 81
    .line 82
    const/16 v18, 0x0

    .line 83
    .line 84
    const/16 v19, 0x0

    .line 85
    .line 86
    move-object/from16 v21, v1

    .line 87
    .line 88
    move-object v1, v3

    .line 89
    move-wide v2, v4

    .line 90
    const-wide/16 v4, 0x0

    .line 91
    .line 92
    const/4 v6, 0x0

    .line 93
    const/4 v7, 0x0

    .line 94
    const/4 v8, 0x0

    .line 95
    const-wide/16 v9, 0x0

    .line 96
    .line 97
    const/4 v11, 0x0

    .line 98
    const/4 v12, 0x0

    .line 99
    const-wide/16 v13, 0x0

    .line 100
    .line 101
    const/4 v15, 0x0

    .line 102
    const/16 v16, 0x0

    .line 103
    .line 104
    const/16 v17, 0x0

    .line 105
    .line 106
    const/16 v23, 0x0

    .line 107
    .line 108
    const v24, 0x1fff8

    .line 109
    .line 110
    .line 111
    invoke-static/range {v0 .. v24}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 112
    .line 113
    .line 114
    :goto_2
    invoke-virtual/range {v21 .. v21}, Lz0/q;->a0()Lz0/S0;

    .line 115
    .line 116
    .line 117
    move-result-object v1

    .line 118
    if-eqz v1, :cond_3

    .line 119
    .line 120
    new-instance v2, LSb/b3;

    .line 121
    .line 122
    const/4 v3, 0x1

    .line 123
    move/from16 v4, p2

    .line 124
    .line 125
    invoke-direct {v2, v0, v4, v3}, LSb/b3;-><init>(Ljava/lang/String;II)V

    .line 126
    .line 127
    .line 128
    iput-object v2, v1, Lz0/S0;->d:Loi/p;

    .line 129
    .line 130
    :cond_3
    return-void
.end method
