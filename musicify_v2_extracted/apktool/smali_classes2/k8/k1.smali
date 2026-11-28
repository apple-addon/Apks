.class public final Lk8/k1;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Lj8/c;Loi/a;Loi/a;Lz0/n;I)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lj8/c;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    const v0, -0x3dcf017f

    .line 2
    .line 3
    .line 4
    invoke-interface {p3, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object v6

    .line 8
    and-int/lit8 p3, p4, 0x6

    .line 9
    .line 10
    if-nez p3, :cond_1

    .line 11
    .line 12
    invoke-virtual {v6, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result p3

    .line 16
    if-eqz p3, :cond_0

    .line 17
    .line 18
    const/4 p3, 0x4

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 p3, 0x2

    .line 21
    :goto_0
    or-int/2addr p3, p4

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    move p3, p4

    .line 24
    :goto_1
    and-int/lit8 v0, p4, 0x30

    .line 25
    .line 26
    if-nez v0, :cond_3

    .line 27
    .line 28
    invoke-virtual {v6, p1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_2

    .line 33
    .line 34
    const/16 v0, 0x20

    .line 35
    .line 36
    goto :goto_2

    .line 37
    :cond_2
    const/16 v0, 0x10

    .line 38
    .line 39
    :goto_2
    or-int/2addr p3, v0

    .line 40
    :cond_3
    and-int/lit16 v0, p4, 0x180

    .line 41
    .line 42
    if-nez v0, :cond_5

    .line 43
    .line 44
    invoke-virtual {v6, p2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    if-eqz v0, :cond_4

    .line 49
    .line 50
    const/16 v0, 0x100

    .line 51
    .line 52
    goto :goto_3

    .line 53
    :cond_4
    const/16 v0, 0x80

    .line 54
    .line 55
    :goto_3
    or-int/2addr p3, v0

    .line 56
    :cond_5
    and-int/lit16 v0, p3, 0x93

    .line 57
    .line 58
    const/16 v1, 0x92

    .line 59
    .line 60
    if-ne v0, v1, :cond_7

    .line 61
    .line 62
    invoke-virtual {v6}, Lz0/q;->j()Z

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    if-nez v0, :cond_6

    .line 67
    .line 68
    goto :goto_4

    .line 69
    :cond_6
    invoke-virtual {v6}, Lz0/q;->I()V

    .line 70
    .line 71
    .line 72
    move-object v1, p1

    .line 73
    move-object v2, p2

    .line 74
    goto :goto_5

    .line 75
    :cond_7
    :goto_4
    new-instance v0, Lk8/k1$a;

    .line 76
    .line 77
    invoke-direct {v0, p0}, Lk8/k1$a;-><init>(Lj8/c;)V

    .line 78
    .line 79
    .line 80
    const v1, -0x6e2195f6

    .line 81
    .line 82
    .line 83
    const/4 v2, 0x1

    .line 84
    invoke-static {v1, v2, v0, v6}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 85
    .line 86
    .line 87
    move-result-object v5

    .line 88
    shr-int/lit8 p3, p3, 0x3

    .line 89
    .line 90
    and-int/lit8 v0, p3, 0xe

    .line 91
    .line 92
    or-int/lit16 v0, v0, 0xc00

    .line 93
    .line 94
    and-int/lit8 p3, p3, 0x70

    .line 95
    .line 96
    or-int v7, v0, p3

    .line 97
    .line 98
    const-wide/16 v3, 0x0

    .line 99
    .line 100
    move-object v1, p1

    .line 101
    move-object v2, p2

    .line 102
    invoke-static/range {v1 .. v7}, LEi/k0;->c(Loi/a;Loi/a;JLH0/h;Lz0/n;I)V

    .line 103
    .line 104
    .line 105
    :goto_5
    invoke-virtual {v6}, Lz0/q;->a0()Lz0/S0;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    if-eqz p1, :cond_8

    .line 110
    .line 111
    new-instance p2, Lk8/j1;

    .line 112
    .line 113
    invoke-direct {p2, p0, v1, v2, p4}, Lk8/j1;-><init>(Lj8/c;Loi/a;Loi/a;I)V

    .line 114
    .line 115
    .line 116
    iput-object p2, p1, Lz0/S0;->d:Loi/p;

    .line 117
    .line 118
    :cond_8
    return-void
.end method

.method public static final b(Lj8/c;Loi/a;Loi/a;Lz0/n;I)V
    .locals 18
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lj8/c;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v3, p2

    .line 6
    .line 7
    move/from16 v4, p4

    .line 8
    .line 9
    const v0, 0x1fc04b49

    .line 10
    .line 11
    .line 12
    move-object/from16 v5, p3

    .line 13
    .line 14
    invoke-interface {v5, v0}, Lz0/n;->i(I)Lz0/q;

    .line 15
    .line 16
    .line 17
    move-result-object v9

    .line 18
    and-int/lit8 v0, v4, 0x6

    .line 19
    .line 20
    if-nez v0, :cond_1

    .line 21
    .line 22
    invoke-virtual {v9, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    const/4 v0, 0x4

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 v0, 0x2

    .line 31
    :goto_0
    or-int/2addr v0, v4

    .line 32
    goto :goto_1

    .line 33
    :cond_1
    move v0, v4

    .line 34
    :goto_1
    and-int/lit8 v5, v4, 0x30

    .line 35
    .line 36
    const/16 v6, 0x20

    .line 37
    .line 38
    if-nez v5, :cond_3

    .line 39
    .line 40
    invoke-virtual {v9, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v5

    .line 44
    if-eqz v5, :cond_2

    .line 45
    .line 46
    move v5, v6

    .line 47
    goto :goto_2

    .line 48
    :cond_2
    const/16 v5, 0x10

    .line 49
    .line 50
    :goto_2
    or-int/2addr v0, v5

    .line 51
    :cond_3
    and-int/lit16 v5, v4, 0x180

    .line 52
    .line 53
    const/16 v7, 0x100

    .line 54
    .line 55
    if-nez v5, :cond_5

    .line 56
    .line 57
    invoke-virtual {v9, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v5

    .line 61
    if-eqz v5, :cond_4

    .line 62
    .line 63
    move v5, v7

    .line 64
    goto :goto_3

    .line 65
    :cond_4
    const/16 v5, 0x80

    .line 66
    .line 67
    :goto_3
    or-int/2addr v0, v5

    .line 68
    :cond_5
    and-int/lit16 v5, v0, 0x93

    .line 69
    .line 70
    const/16 v8, 0x92

    .line 71
    .line 72
    if-ne v5, v8, :cond_7

    .line 73
    .line 74
    invoke-virtual {v9}, Lz0/q;->j()Z

    .line 75
    .line 76
    .line 77
    move-result v5

    .line 78
    if-nez v5, :cond_6

    .line 79
    .line 80
    goto :goto_4

    .line 81
    :cond_6
    invoke-virtual {v9}, Lz0/q;->I()V

    .line 82
    .line 83
    .line 84
    goto :goto_7

    .line 85
    :cond_7
    :goto_4
    const v5, -0x6ffe4e95

    .line 86
    .line 87
    .line 88
    invoke-virtual {v9, v5}, Lz0/q;->P(I)V

    .line 89
    .line 90
    .line 91
    and-int/lit8 v5, v0, 0x70

    .line 92
    .line 93
    const/4 v8, 0x0

    .line 94
    const/4 v10, 0x1

    .line 95
    if-ne v5, v6, :cond_8

    .line 96
    .line 97
    move v5, v10

    .line 98
    goto :goto_5

    .line 99
    :cond_8
    move v5, v8

    .line 100
    :goto_5
    and-int/lit16 v0, v0, 0x380

    .line 101
    .line 102
    if-ne v0, v7, :cond_9

    .line 103
    .line 104
    move v0, v10

    .line 105
    goto :goto_6

    .line 106
    :cond_9
    move v0, v8

    .line 107
    :goto_6
    or-int/2addr v0, v5

    .line 108
    invoke-virtual {v9}, Lz0/q;->A()Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object v5

    .line 112
    if-nez v0, :cond_a

    .line 113
    .line 114
    sget-object v0, Lz0/n$a;->a:Lz0/n$a$a;

    .line 115
    .line 116
    if-ne v5, v0, :cond_b

    .line 117
    .line 118
    :cond_a
    new-instance v5, Lcb/H0;

    .line 119
    .line 120
    const/4 v0, 0x2

    .line 121
    invoke-direct {v5, v2, v0, v3}, Lcb/H0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 122
    .line 123
    .line 124
    invoke-virtual {v9, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 125
    .line 126
    .line 127
    :cond_b
    check-cast v5, Loi/a;

    .line 128
    .line 129
    invoke-virtual {v9, v8}, Lz0/q;->Y(Z)V

    .line 130
    .line 131
    .line 132
    new-instance v11, LS1/H;

    .line 133
    .line 134
    const/4 v15, 0x0

    .line 135
    const/16 v16, 0x0

    .line 136
    .line 137
    const/4 v12, 0x0

    .line 138
    const/4 v13, 0x0

    .line 139
    const/4 v14, 0x0

    .line 140
    const/16 v17, 0x2f

    .line 141
    .line 142
    invoke-direct/range {v11 .. v17}, LS1/H;-><init>(ZZLS1/U;ZZI)V

    .line 143
    .line 144
    .line 145
    new-instance v0, Lk8/k1$b;

    .line 146
    .line 147
    invoke-direct {v0, v1, v2}, Lk8/k1$b;-><init>(Lj8/c;Loi/a;)V

    .line 148
    .line 149
    .line 150
    const v6, 0x2bff2acf

    .line 151
    .line 152
    .line 153
    invoke-static {v6, v10, v0, v9}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 154
    .line 155
    .line 156
    move-result-object v8

    .line 157
    move-object v7, v11

    .line 158
    const/4 v11, 0x2

    .line 159
    const/4 v6, 0x0

    .line 160
    const/16 v10, 0xd80

    .line 161
    .line 162
    invoke-static/range {v5 .. v11}, Lw0/l;->d(Loi/a;LO0/i;LS1/H;LH0/h;Lz0/n;II)V

    .line 163
    .line 164
    .line 165
    :goto_7
    invoke-virtual {v9}, Lz0/q;->a0()Lz0/S0;

    .line 166
    .line 167
    .line 168
    move-result-object v6

    .line 169
    if-eqz v6, :cond_c

    .line 170
    .line 171
    new-instance v0, Lcom/apple/android/music/library3/S;

    .line 172
    .line 173
    const/4 v5, 0x1

    .line 174
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/library3/S;-><init>(Ljava/lang/Object;Lai/f;Loi/a;II)V

    .line 175
    .line 176
    .line 177
    iput-object v0, v6, Lz0/S0;->d:Loi/p;

    .line 178
    .line 179
    :cond_c
    return-void
.end method

.method public static final c(Lj8/c;Loi/a;Loi/a;Lz0/n;I)V
    .locals 3

    .line 1
    const-string v0, "locationPickerState"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "onDismiss"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const v0, -0x49b113d

    .line 12
    .line 13
    .line 14
    invoke-interface {p3, v0}, Lz0/n;->i(I)Lz0/q;

    .line 15
    .line 16
    .line 17
    move-result-object p3

    .line 18
    invoke-virtual {p3, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    const/4 v0, 0x4

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v0, 0x2

    .line 27
    :goto_0
    or-int/2addr v0, p4

    .line 28
    invoke-virtual {p3, p1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_1

    .line 33
    .line 34
    const/16 v1, 0x20

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_1
    const/16 v1, 0x10

    .line 38
    .line 39
    :goto_1
    or-int/2addr v0, v1

    .line 40
    or-int/lit16 v0, v0, 0x180

    .line 41
    .line 42
    and-int/lit16 v1, v0, 0x93

    .line 43
    .line 44
    const/16 v2, 0x92

    .line 45
    .line 46
    if-ne v1, v2, :cond_3

    .line 47
    .line 48
    invoke-virtual {p3}, Lz0/q;->j()Z

    .line 49
    .line 50
    .line 51
    move-result v1

    .line 52
    if-nez v1, :cond_2

    .line 53
    .line 54
    goto :goto_2

    .line 55
    :cond_2
    invoke-virtual {p3}, Lz0/q;->I()V

    .line 56
    .line 57
    .line 58
    goto :goto_3

    .line 59
    :cond_3
    :goto_2
    const p2, 0x71e6c734

    .line 60
    .line 61
    .line 62
    invoke-virtual {p3, p2}, Lz0/q;->P(I)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p3}, Lz0/q;->A()Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object p2

    .line 69
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 70
    .line 71
    if-ne p2, v1, :cond_4

    .line 72
    .line 73
    new-instance p2, LBa/k0;

    .line 74
    .line 75
    const/4 v1, 0x4

    .line 76
    invoke-direct {p2, v1}, LBa/k0;-><init>(I)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {p3, p2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    :cond_4
    check-cast p2, Loi/a;

    .line 83
    .line 84
    const/4 v1, 0x0

    .line 85
    invoke-virtual {p3, v1}, Lz0/q;->Y(Z)V

    .line 86
    .line 87
    .line 88
    invoke-static {p3}, LRb/I;->a(Lz0/n;)Z

    .line 89
    .line 90
    .line 91
    move-result v2

    .line 92
    if-eqz v2, :cond_5

    .line 93
    .line 94
    const v2, -0x350d5687    # -7951548.5f

    .line 95
    .line 96
    .line 97
    invoke-virtual {p3, v2}, Lz0/q;->P(I)V

    .line 98
    .line 99
    .line 100
    and-int/lit16 v0, v0, 0x3fe

    .line 101
    .line 102
    invoke-static {p0, p1, p2, p3, v0}, Lk8/k1;->b(Lj8/c;Loi/a;Loi/a;Lz0/n;I)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {p3, v1}, Lz0/q;->Y(Z)V

    .line 106
    .line 107
    .line 108
    goto :goto_3

    .line 109
    :cond_5
    const v2, -0x350bed8c    # -7997754.0f

    .line 110
    .line 111
    .line 112
    invoke-virtual {p3, v2}, Lz0/q;->P(I)V

    .line 113
    .line 114
    .line 115
    and-int/lit16 v0, v0, 0x3fe

    .line 116
    .line 117
    invoke-static {p0, p1, p2, p3, v0}, Lk8/k1;->a(Lj8/c;Loi/a;Loi/a;Lz0/n;I)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {p3, v1}, Lz0/q;->Y(Z)V

    .line 121
    .line 122
    .line 123
    :goto_3
    invoke-virtual {p3}, Lz0/q;->a0()Lz0/S0;

    .line 124
    .line 125
    .line 126
    move-result-object p3

    .line 127
    if-eqz p3, :cond_6

    .line 128
    .line 129
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/fragment/J0;

    .line 130
    .line 131
    invoke-direct {v0, p0, p1, p2, p4}, Lcom/apple/android/music/collection/mediaapi/fragment/J0;-><init>(Lj8/c;Loi/a;Loi/a;I)V

    .line 132
    .line 133
    .line 134
    iput-object v0, p3, Lz0/S0;->d:Loi/p;

    .line 135
    .line 136
    :cond_6
    return-void
.end method
