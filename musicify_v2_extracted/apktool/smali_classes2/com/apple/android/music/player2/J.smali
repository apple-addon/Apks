.class public final Lcom/apple/android/music/player2/J;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(IJLO0/i;Loi/a;Lz0/n;)V
    .locals 12

    .line 1
    move-object/from16 v3, p4

    .line 2
    .line 3
    const-string v0, "onClick"

    .line 4
    .line 5
    invoke-static {v3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const v0, -0x713f0f1e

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
    move-result-object v10

    .line 17
    invoke-virtual {v10, p1, p2}, Lz0/q;->f(J)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    const/4 v0, 0x4

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 v0, 0x2

    .line 26
    :goto_0
    or-int/2addr v0, p0

    .line 27
    invoke-virtual {v10, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-eqz v1, :cond_1

    .line 32
    .line 33
    const/16 v1, 0x20

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_1
    const/16 v1, 0x10

    .line 37
    .line 38
    :goto_1
    or-int/2addr v0, v1

    .line 39
    invoke-virtual {v10, p3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-eqz v1, :cond_2

    .line 44
    .line 45
    const/16 v1, 0x100

    .line 46
    .line 47
    goto :goto_2

    .line 48
    :cond_2
    const/16 v1, 0x80

    .line 49
    .line 50
    :goto_2
    or-int/2addr v0, v1

    .line 51
    and-int/lit16 v1, v0, 0x93

    .line 52
    .line 53
    const/16 v2, 0x92

    .line 54
    .line 55
    if-ne v1, v2, :cond_4

    .line 56
    .line 57
    invoke-virtual {v10}, Lz0/q;->j()Z

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    if-nez v1, :cond_3

    .line 62
    .line 63
    goto :goto_3

    .line 64
    :cond_3
    invoke-virtual {v10}, Lz0/q;->I()V

    .line 65
    .line 66
    .line 67
    goto :goto_4

    .line 68
    :cond_4
    :goto_3
    sget v1, Lcom/apple/android/music/player2/H;->a:F

    .line 69
    .line 70
    sget v4, Lcom/apple/android/music/player2/n;->a:F

    .line 71
    .line 72
    shl-int/lit8 v1, v0, 0x6

    .line 73
    .line 74
    const/4 v5, 0x0

    .line 75
    const-wide/16 v8, 0x0

    .line 76
    .line 77
    const/16 v11, 0x3a

    .line 78
    .line 79
    move-wide v6, p1

    .line 80
    invoke-static/range {v4 .. v11}, Lcom/apple/android/music/player2/H;->a(FFJJLz0/n;I)Lcom/apple/android/music/player2/H$a;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    const v4, 0x7f140259

    .line 85
    .line 86
    .line 87
    invoke-static {v10, v4}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v5

    .line 91
    shr-int/lit8 v0, v0, 0x6

    .line 92
    .line 93
    and-int/lit8 v0, v0, 0xe

    .line 94
    .line 95
    or-int/lit8 v0, v0, 0x30

    .line 96
    .line 97
    and-int/lit16 v1, v1, 0x1c00

    .line 98
    .line 99
    or-int v7, v0, v1

    .line 100
    .line 101
    const v1, 0x7f08064e

    .line 102
    .line 103
    .line 104
    const/4 v4, 0x0

    .line 105
    const/16 v8, 0x10

    .line 106
    .line 107
    move-object v0, p3

    .line 108
    move-object v6, v10

    .line 109
    invoke-static/range {v0 .. v8}, Lcom/apple/android/music/player2/G;->a(LO0/i;ILcom/apple/android/music/player2/H$a;Loi/a;ZLjava/lang/String;Lz0/n;II)V

    .line 110
    .line 111
    .line 112
    :goto_4
    invoke-virtual {v10}, Lz0/q;->a0()Lz0/S0;

    .line 113
    .line 114
    .line 115
    move-result-object v6

    .line 116
    if-eqz v6, :cond_5

    .line 117
    .line 118
    new-instance v0, Lcom/apple/android/music/player2/I;

    .line 119
    .line 120
    move v1, p0

    .line 121
    move-wide v2, p1

    .line 122
    move-object v4, p3

    .line 123
    move-object/from16 v5, p4

    .line 124
    .line 125
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/player2/I;-><init>(IJLO0/i;Loi/a;)V

    .line 126
    .line 127
    .line 128
    iput-object v0, v6, Lz0/S0;->d:Loi/p;

    .line 129
    .line 130
    :cond_5
    return-void
.end method
