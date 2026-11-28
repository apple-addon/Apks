.class public final Lsc/p;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(ILO0/i$a;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lz0/n;)V
    .locals 14

    .line 1
    move-object/from16 v5, p4

    .line 2
    .line 3
    const-string v0, "items"

    .line 4
    .line 5
    invoke-static {v5, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const v0, 0x6f1b593e

    .line 9
    .line 10
    .line 11
    move-object/from16 v1, p5

    .line 12
    .line 13
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 14
    .line 15
    .line 16
    move-result-object v11

    .line 17
    move-object/from16 v3, p2

    .line 18
    .line 19
    invoke-virtual {v11, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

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
    or-int/2addr v0, p0

    .line 29
    invoke-virtual {v11, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-eqz v1, :cond_1

    .line 34
    .line 35
    const/16 v1, 0x20

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_1
    const/16 v1, 0x10

    .line 39
    .line 40
    :goto_1
    or-int/2addr v0, v1

    .line 41
    or-int/lit16 v0, v0, 0x180

    .line 42
    .line 43
    move-object/from16 v4, p3

    .line 44
    .line 45
    invoke-virtual {v11, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    if-eqz v1, :cond_2

    .line 50
    .line 51
    const/16 v1, 0x800

    .line 52
    .line 53
    goto :goto_2

    .line 54
    :cond_2
    const/16 v1, 0x400

    .line 55
    .line 56
    :goto_2
    or-int/2addr v0, v1

    .line 57
    and-int/lit16 v1, v0, 0x493

    .line 58
    .line 59
    const/16 v2, 0x492

    .line 60
    .line 61
    if-ne v1, v2, :cond_4

    .line 62
    .line 63
    invoke-virtual {v11}, Lz0/q;->j()Z

    .line 64
    .line 65
    .line 66
    move-result v1

    .line 67
    if-nez v1, :cond_3

    .line 68
    .line 69
    goto :goto_4

    .line 70
    :cond_3
    invoke-virtual {v11}, Lz0/q;->I()V

    .line 71
    .line 72
    .line 73
    :goto_3
    move-object v2, p1

    .line 74
    goto :goto_5

    .line 75
    :cond_4
    :goto_4
    sget-object p1, LO0/i$a;->a:LO0/i$a;

    .line 76
    .line 77
    new-instance v1, Lsc/o;

    .line 78
    .line 79
    invoke-direct {v1, v5}, Lsc/o;-><init>(Ljava/util/List;)V

    .line 80
    .line 81
    .line 82
    const v2, 0x2db9981e

    .line 83
    .line 84
    .line 85
    const/4 v6, 0x1

    .line 86
    invoke-static {v2, v6, v1, v11}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 87
    .line 88
    .line 89
    move-result-object v10

    .line 90
    shl-int/lit8 v0, v0, 0x3

    .line 91
    .line 92
    and-int/lit8 v1, v0, 0x70

    .line 93
    .line 94
    const v2, 0x30006

    .line 95
    .line 96
    .line 97
    or-int/2addr v1, v2

    .line 98
    const v2, 0xe000

    .line 99
    .line 100
    .line 101
    and-int/2addr v0, v2

    .line 102
    or-int v12, v1, v0

    .line 103
    .line 104
    const/4 v7, 0x0

    .line 105
    const/4 v8, 0x0

    .line 106
    const/16 v13, 0xc

    .line 107
    .line 108
    move-object v6, v3

    .line 109
    move-object v9, v4

    .line 110
    invoke-static/range {v6 .. v13}, Lsc/y;->b(Ljava/lang/String;ZZLjava/lang/String;LH0/h;Lz0/n;II)V

    .line 111
    .line 112
    .line 113
    goto :goto_3

    .line 114
    :goto_5
    invoke-virtual {v11}, Lz0/q;->a0()Lz0/S0;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    if-eqz p1, :cond_5

    .line 119
    .line 120
    new-instance v0, Lcb/o0;

    .line 121
    .line 122
    move v1, p0

    .line 123
    move-object/from16 v3, p2

    .line 124
    .line 125
    move-object/from16 v4, p3

    .line 126
    .line 127
    invoke-direct/range {v0 .. v5}, Lcb/o0;-><init>(ILO0/i$a;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V

    .line 128
    .line 129
    .line 130
    iput-object v0, p1, Lz0/S0;->d:Loi/p;

    .line 131
    .line 132
    :cond_5
    return-void
.end method
