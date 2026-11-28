.class public final Lk8/u1;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Loi/l;LSb/B3;Lz0/n;I)V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p3

    .line 6
    .line 7
    sget-object v3, LO0/i$a;->a:LO0/i$a;

    .line 8
    .line 9
    const-string v4, "onUpdateSelection"

    .line 10
    .line 11
    invoke-static {v0, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const v4, 0x4b9088f5    # 1.894449E7f

    .line 15
    .line 16
    .line 17
    move-object/from16 v5, p2

    .line 18
    .line 19
    invoke-interface {v5, v4}, Lz0/n;->i(I)Lz0/q;

    .line 20
    .line 21
    .line 22
    move-result-object v14

    .line 23
    invoke-virtual {v14, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v4

    .line 27
    const/16 v5, 0x20

    .line 28
    .line 29
    if-eqz v4, :cond_0

    .line 30
    .line 31
    move v4, v5

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    const/16 v4, 0x10

    .line 34
    .line 35
    :goto_0
    or-int/2addr v4, v2

    .line 36
    invoke-virtual {v14, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v6

    .line 40
    const/16 v7, 0x100

    .line 41
    .line 42
    if-eqz v6, :cond_1

    .line 43
    .line 44
    move v6, v7

    .line 45
    goto :goto_1

    .line 46
    :cond_1
    const/16 v6, 0x80

    .line 47
    .line 48
    :goto_1
    or-int/2addr v4, v6

    .line 49
    and-int/lit16 v6, v4, 0x93

    .line 50
    .line 51
    const/16 v8, 0x92

    .line 52
    .line 53
    if-ne v6, v8, :cond_3

    .line 54
    .line 55
    invoke-virtual {v14}, Lz0/q;->j()Z

    .line 56
    .line 57
    .line 58
    move-result v6

    .line 59
    if-nez v6, :cond_2

    .line 60
    .line 61
    goto :goto_2

    .line 62
    :cond_2
    invoke-virtual {v14}, Lz0/q;->I()V

    .line 63
    .line 64
    .line 65
    goto :goto_5

    .line 66
    :cond_3
    :goto_2
    const-string v6, "concert_hub_location_search_results"

    .line 67
    .line 68
    invoke-static {v3, v6, v14}, Lcom/apple/android/music/utils/ExtensionsKt;->b(LO0/i;Ljava/lang/String;Lz0/n;)LO0/i;

    .line 69
    .line 70
    .line 71
    move-result-object v3

    .line 72
    const v6, 0x47170afe

    .line 73
    .line 74
    .line 75
    invoke-virtual {v14, v6}, Lz0/q;->P(I)V

    .line 76
    .line 77
    .line 78
    and-int/lit16 v6, v4, 0x380

    .line 79
    .line 80
    const/4 v8, 0x0

    .line 81
    const/4 v9, 0x1

    .line 82
    if-ne v6, v7, :cond_4

    .line 83
    .line 84
    move v6, v9

    .line 85
    goto :goto_3

    .line 86
    :cond_4
    move v6, v8

    .line 87
    :goto_3
    and-int/lit8 v4, v4, 0x70

    .line 88
    .line 89
    if-ne v4, v5, :cond_5

    .line 90
    .line 91
    goto :goto_4

    .line 92
    :cond_5
    move v9, v8

    .line 93
    :goto_4
    or-int v4, v6, v9

    .line 94
    .line 95
    invoke-virtual {v14}, Lz0/q;->A()Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v5

    .line 99
    if-nez v4, :cond_6

    .line 100
    .line 101
    sget-object v4, Lz0/n$a;->a:Lz0/n$a$a;

    .line 102
    .line 103
    if-ne v5, v4, :cond_7

    .line 104
    .line 105
    :cond_6
    new-instance v5, Lcom/apple/mediaservices/amsuikit/pageview/b;

    .line 106
    .line 107
    const/4 v4, 0x1

    .line 108
    invoke-direct {v5, v1, v4, v0}, Lcom/apple/mediaservices/amsuikit/pageview/b;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v14, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    :cond_7
    move-object v13, v5

    .line 115
    check-cast v13, Loi/l;

    .line 116
    .line 117
    invoke-virtual {v14, v8}, Lz0/q;->Y(Z)V

    .line 118
    .line 119
    .line 120
    const/4 v11, 0x0

    .line 121
    const/4 v12, 0x0

    .line 122
    const/4 v6, 0x0

    .line 123
    const/4 v7, 0x0

    .line 124
    const/4 v8, 0x0

    .line 125
    const/4 v9, 0x0

    .line 126
    const/4 v10, 0x0

    .line 127
    const/4 v15, 0x0

    .line 128
    const/16 v16, 0x1fe

    .line 129
    .line 130
    move-object v5, v3

    .line 131
    invoke-static/range {v5 .. v16}, LU/c;->a(LO0/i;LU/L;LS/T0;LS/e$m;LO0/e$a;LO/C;ZLK/X0;Loi/l;Lz0/n;II)V

    .line 132
    .line 133
    .line 134
    :goto_5
    invoke-virtual {v14}, Lz0/q;->a0()Lz0/S0;

    .line 135
    .line 136
    .line 137
    move-result-object v3

    .line 138
    if-eqz v3, :cond_8

    .line 139
    .line 140
    new-instance v4, LN/e;

    .line 141
    .line 142
    const/4 v5, 0x2

    .line 143
    invoke-direct {v4, v2, v5, v0, v1}, LN/e;-><init>(IILjava/lang/Object;Ljava/lang/Object;)V

    .line 144
    .line 145
    .line 146
    iput-object v4, v3, Lz0/S0;->d:Loi/p;

    .line 147
    .line 148
    :cond_8
    return-void
.end method
