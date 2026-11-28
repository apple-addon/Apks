.class public final Lk8/l1;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Loi/a;Lz0/n;I)V
    .locals 24
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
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
    move/from16 v1, p2

    .line 4
    .line 5
    const-string v2, "onDismiss"

    .line 6
    .line 7
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const v2, 0x1af3d8f6

    .line 11
    .line 12
    .line 13
    move-object/from16 v3, p1

    .line 14
    .line 15
    invoke-interface {v3, v2}, Lz0/n;->i(I)Lz0/q;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    and-int/lit8 v3, v1, 0x3

    .line 20
    .line 21
    const/4 v4, 0x2

    .line 22
    if-ne v3, v4, :cond_1

    .line 23
    .line 24
    invoke-virtual {v2}, Lz0/q;->j()Z

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    if-nez v3, :cond_0

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    invoke-virtual {v2}, Lz0/q;->I()V

    .line 32
    .line 33
    .line 34
    move-object/from16 v20, v2

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_1
    :goto_0
    sget-object v3, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 38
    .line 39
    invoke-virtual {v2, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    check-cast v3, Landroid/content/Context;

    .line 44
    .line 45
    sget-object v4, LO0/i$a;->a:LO0/i$a;

    .line 46
    .line 47
    const-string v5, "concert_hub_location_prompt"

    .line 48
    .line 49
    invoke-static {v4, v5, v2}, Lcom/apple/android/music/utils/ExtensionsKt;->b(LO0/i;Ljava/lang/String;Lz0/n;)LO0/i;

    .line 50
    .line 51
    .line 52
    move-result-object v5

    .line 53
    const v4, 0x629a25ea

    .line 54
    .line 55
    .line 56
    invoke-virtual {v2, v4}, Lz0/q;->P(I)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v2}, Lz0/q;->A()Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v4

    .line 63
    sget-object v6, Lz0/n$a;->a:Lz0/n$a$a;

    .line 64
    .line 65
    if-ne v4, v6, :cond_2

    .line 66
    .line 67
    new-instance v4, LRb/g;

    .line 68
    .line 69
    const/4 v6, 0x6

    .line 70
    invoke-direct {v4, v6}, LRb/g;-><init>(I)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v2, v4}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    :cond_2
    check-cast v4, Loi/a;

    .line 77
    .line 78
    const/4 v6, 0x0

    .line 79
    invoke-virtual {v2, v6}, Lz0/q;->Y(Z)V

    .line 80
    .line 81
    .line 82
    move-object v6, v4

    .line 83
    sget-object v4, Lk8/n;->a:LH0/h;

    .line 84
    .line 85
    new-instance v7, Lk8/l1$a;

    .line 86
    .line 87
    invoke-direct {v7, v0, v3}, Lk8/l1$a;-><init>(Loi/a;Landroid/content/Context;)V

    .line 88
    .line 89
    .line 90
    const v3, 0x1211ad6c

    .line 91
    .line 92
    .line 93
    const/4 v8, 0x1

    .line 94
    invoke-static {v3, v8, v7, v2}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 95
    .line 96
    .line 97
    move-result-object v3

    .line 98
    sget-object v8, Lk8/n;->d:LH0/h;

    .line 99
    .line 100
    const/16 v19, 0x0

    .line 101
    .line 102
    const v21, 0x180c36

    .line 103
    .line 104
    .line 105
    const/4 v7, 0x0

    .line 106
    const/4 v9, 0x0

    .line 107
    const-wide/16 v10, 0x0

    .line 108
    .line 109
    const-wide/16 v12, 0x0

    .line 110
    .line 111
    const-wide/16 v14, 0x0

    .line 112
    .line 113
    const-wide/16 v16, 0x0

    .line 114
    .line 115
    const/16 v18, 0x0

    .line 116
    .line 117
    const/16 v22, 0x0

    .line 118
    .line 119
    const/16 v23, 0x3fb0

    .line 120
    .line 121
    move-object/from16 v20, v6

    .line 122
    .line 123
    move-object v6, v3

    .line 124
    move-object/from16 v3, v20

    .line 125
    .line 126
    move-object/from16 v20, v2

    .line 127
    .line 128
    invoke-static/range {v3 .. v23}, Lw0/n;->a(Loi/a;LH0/h;LO0/i;Loi/p;Loi/p;LH0/h;LV0/f0;JJJJFLS1/H;Lz0/n;III)V

    .line 129
    .line 130
    .line 131
    :goto_1
    invoke-virtual/range {v20 .. v20}, Lz0/q;->a0()Lz0/S0;

    .line 132
    .line 133
    .line 134
    move-result-object v2

    .line 135
    if-eqz v2, :cond_3

    .line 136
    .line 137
    new-instance v3, Lcom/apple/android/music/profiles/A;

    .line 138
    .line 139
    const/4 v4, 0x1

    .line 140
    invoke-direct {v3, v1, v4, v0}, Lcom/apple/android/music/profiles/A;-><init>(IILjava/lang/Object;)V

    .line 141
    .line 142
    .line 143
    iput-object v3, v2, Lz0/S0;->d:Loi/p;

    .line 144
    .line 145
    :cond_3
    return-void
.end method
