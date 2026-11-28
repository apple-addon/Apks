.class public final Lcom/apple/android/music/ui/modal/b0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Lcom/apple/android/music/ui/modal/c0;Lz0/n;I)V
    .locals 28

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p2

    .line 4
    .line 5
    const-string v2, "contextMenuTextState"

    .line 6
    .line 7
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const v2, 0x48c77bce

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
    invoke-virtual {v2, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    const/4 v4, 0x2

    .line 24
    if-eqz v3, :cond_0

    .line 25
    .line 26
    const/4 v3, 0x4

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    move v3, v4

    .line 29
    :goto_0
    or-int/2addr v3, v1

    .line 30
    and-int/lit8 v3, v3, 0x3

    .line 31
    .line 32
    if-ne v3, v4, :cond_2

    .line 33
    .line 34
    invoke-virtual {v2}, Lz0/q;->j()Z

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    if-nez v3, :cond_1

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_1
    invoke-virtual {v2}, Lz0/q;->I()V

    .line 42
    .line 43
    .line 44
    move-object/from16 v24, v2

    .line 45
    .line 46
    goto :goto_2

    .line 47
    :cond_2
    :goto_1
    iget-object v3, v0, Lcom/apple/android/music/ui/modal/c0;->b:Ljava/lang/String;

    .line 48
    .line 49
    if-nez v3, :cond_3

    .line 50
    .line 51
    const-string v3, ""

    .line 52
    .line 53
    :cond_3
    const v4, -0x7430d7f

    .line 54
    .line 55
    .line 56
    invoke-virtual {v2, v4}, Lz0/q;->P(I)V

    .line 57
    .line 58
    .line 59
    iget-object v4, v0, Lcom/apple/android/music/ui/modal/c0;->d:Lz1/X;

    .line 60
    .line 61
    if-nez v4, :cond_4

    .line 62
    .line 63
    sget-object v4, LRb/n;->e:Lz0/E1;

    .line 64
    .line 65
    invoke-virtual {v2, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v4

    .line 69
    check-cast v4, Lbc/g;

    .line 70
    .line 71
    iget-object v4, v4, Lbc/g;->n:Lg8/a;

    .line 72
    .line 73
    invoke-virtual {v4, v2}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 74
    .line 75
    .line 76
    move-result-object v4

    .line 77
    :cond_4
    move-object/from16 v23, v4

    .line 78
    .line 79
    const/4 v4, 0x0

    .line 80
    invoke-virtual {v2, v4}, Lz0/q;->Y(Z)V

    .line 81
    .line 82
    .line 83
    const v5, -0x742fff1

    .line 84
    .line 85
    .line 86
    invoke-virtual {v2, v5}, Lz0/q;->P(I)V

    .line 87
    .line 88
    .line 89
    sget-wide v5, LV0/y;->i:J

    .line 90
    .line 91
    iget-wide v7, v0, Lcom/apple/android/music/ui/modal/c0;->c:J

    .line 92
    .line 93
    invoke-static {v7, v8, v5, v6}, LV0/y;->c(JJ)Z

    .line 94
    .line 95
    .line 96
    move-result v5

    .line 97
    if-eqz v5, :cond_5

    .line 98
    .line 99
    sget-object v5, LRb/n;->d:Lz0/E1;

    .line 100
    .line 101
    invoke-virtual {v2, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object v5

    .line 105
    check-cast v5, Lbc/a;

    .line 106
    .line 107
    iget-wide v7, v5, Lbc/a;->z:J

    .line 108
    .line 109
    :cond_5
    move-wide v5, v7

    .line 110
    invoke-virtual {v2, v4}, Lz0/q;->Y(Z)V

    .line 111
    .line 112
    .line 113
    const/16 v22, 0x0

    .line 114
    .line 115
    const/16 v25, 0x0

    .line 116
    .line 117
    iget-object v4, v0, Lcom/apple/android/music/ui/modal/c0;->a:LO0/i;

    .line 118
    .line 119
    const/4 v9, 0x0

    .line 120
    const/4 v10, 0x0

    .line 121
    const/4 v11, 0x0

    .line 122
    const-wide/16 v12, 0x0

    .line 123
    .line 124
    const/4 v14, 0x0

    .line 125
    const/4 v15, 0x0

    .line 126
    const-wide/16 v16, 0x0

    .line 127
    .line 128
    iget v7, v0, Lcom/apple/android/music/ui/modal/c0;->f:I

    .line 129
    .line 130
    move/from16 v18, v7

    .line 131
    .line 132
    const-wide/16 v7, 0x0

    .line 133
    .line 134
    const/16 v19, 0x0

    .line 135
    .line 136
    iget v7, v0, Lcom/apple/android/music/ui/modal/c0;->e:I

    .line 137
    .line 138
    move/from16 v20, v7

    .line 139
    .line 140
    const-wide/16 v7, 0x0

    .line 141
    .line 142
    const/16 v21, 0x0

    .line 143
    .line 144
    const/16 v26, 0x0

    .line 145
    .line 146
    const v27, 0x1abf8

    .line 147
    .line 148
    .line 149
    move-object/from16 v24, v2

    .line 150
    .line 151
    invoke-static/range {v3 .. v27}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 152
    .line 153
    .line 154
    :goto_2
    invoke-virtual/range {v24 .. v24}, Lz0/q;->a0()Lz0/S0;

    .line 155
    .line 156
    .line 157
    move-result-object v2

    .line 158
    if-eqz v2, :cond_6

    .line 159
    .line 160
    new-instance v3, Lcom/apple/android/music/player/o;

    .line 161
    .line 162
    invoke-direct {v3, v0, v1}, Lcom/apple/android/music/player/o;-><init>(Lcom/apple/android/music/ui/modal/c0;I)V

    .line 163
    .line 164
    .line 165
    iput-object v3, v2, Lz0/S0;->d:Loi/p;

    .line 166
    .line 167
    :cond_6
    return-void
.end method

.method public static final b(Lcom/apple/android/music/ui/modal/c0;Lz0/n;I)V
    .locals 28

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p2

    .line 4
    .line 5
    const-string v2, "contextMenuTextState"

    .line 6
    .line 7
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const v2, 0x4e59b40d    # 9.131139E8f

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
    invoke-virtual {v2, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    const/4 v4, 0x2

    .line 24
    if-eqz v3, :cond_0

    .line 25
    .line 26
    const/4 v3, 0x4

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    move v3, v4

    .line 29
    :goto_0
    or-int/2addr v3, v1

    .line 30
    and-int/lit8 v3, v3, 0x3

    .line 31
    .line 32
    if-ne v3, v4, :cond_2

    .line 33
    .line 34
    invoke-virtual {v2}, Lz0/q;->j()Z

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    if-nez v3, :cond_1

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_1
    invoke-virtual {v2}, Lz0/q;->I()V

    .line 42
    .line 43
    .line 44
    move-object/from16 v24, v2

    .line 45
    .line 46
    goto :goto_2

    .line 47
    :cond_2
    :goto_1
    iget-object v3, v0, Lcom/apple/android/music/ui/modal/c0;->b:Ljava/lang/String;

    .line 48
    .line 49
    if-nez v3, :cond_3

    .line 50
    .line 51
    const-string v3, ""

    .line 52
    .line 53
    :cond_3
    const v4, 0x198d8be9

    .line 54
    .line 55
    .line 56
    invoke-virtual {v2, v4}, Lz0/q;->P(I)V

    .line 57
    .line 58
    .line 59
    iget-object v4, v0, Lcom/apple/android/music/ui/modal/c0;->d:Lz1/X;

    .line 60
    .line 61
    if-nez v4, :cond_4

    .line 62
    .line 63
    sget-object v4, LRb/n;->e:Lz0/E1;

    .line 64
    .line 65
    invoke-virtual {v2, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v4

    .line 69
    check-cast v4, Lbc/g;

    .line 70
    .line 71
    iget-object v4, v4, Lbc/g;->t:Lg8/a;

    .line 72
    .line 73
    invoke-virtual {v4, v2}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 74
    .line 75
    .line 76
    move-result-object v4

    .line 77
    :cond_4
    move-object/from16 v23, v4

    .line 78
    .line 79
    const/4 v4, 0x0

    .line 80
    invoke-virtual {v2, v4}, Lz0/q;->Y(Z)V

    .line 81
    .line 82
    .line 83
    const v5, 0x198d9958

    .line 84
    .line 85
    .line 86
    invoke-virtual {v2, v5}, Lz0/q;->P(I)V

    .line 87
    .line 88
    .line 89
    sget-wide v5, LV0/y;->i:J

    .line 90
    .line 91
    iget-wide v7, v0, Lcom/apple/android/music/ui/modal/c0;->c:J

    .line 92
    .line 93
    invoke-static {v7, v8, v5, v6}, LV0/y;->c(JJ)Z

    .line 94
    .line 95
    .line 96
    move-result v5

    .line 97
    if-eqz v5, :cond_5

    .line 98
    .line 99
    sget-object v5, LRb/n;->d:Lz0/E1;

    .line 100
    .line 101
    invoke-virtual {v2, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object v5

    .line 105
    check-cast v5, Lbc/a;

    .line 106
    .line 107
    iget-wide v7, v5, Lbc/a;->z:J

    .line 108
    .line 109
    :cond_5
    move-wide v5, v7

    .line 110
    invoke-virtual {v2, v4}, Lz0/q;->Y(Z)V

    .line 111
    .line 112
    .line 113
    const/16 v22, 0x0

    .line 114
    .line 115
    const/16 v25, 0x0

    .line 116
    .line 117
    iget-object v4, v0, Lcom/apple/android/music/ui/modal/c0;->a:LO0/i;

    .line 118
    .line 119
    const/4 v9, 0x0

    .line 120
    const/4 v10, 0x0

    .line 121
    const/4 v11, 0x0

    .line 122
    const-wide/16 v12, 0x0

    .line 123
    .line 124
    const/4 v14, 0x0

    .line 125
    const/4 v15, 0x0

    .line 126
    const-wide/16 v16, 0x0

    .line 127
    .line 128
    iget v7, v0, Lcom/apple/android/music/ui/modal/c0;->f:I

    .line 129
    .line 130
    move/from16 v18, v7

    .line 131
    .line 132
    const-wide/16 v7, 0x0

    .line 133
    .line 134
    const/16 v19, 0x0

    .line 135
    .line 136
    iget v7, v0, Lcom/apple/android/music/ui/modal/c0;->e:I

    .line 137
    .line 138
    move/from16 v20, v7

    .line 139
    .line 140
    const-wide/16 v7, 0x0

    .line 141
    .line 142
    const/16 v21, 0x0

    .line 143
    .line 144
    const/16 v26, 0x0

    .line 145
    .line 146
    const v27, 0x1abf8

    .line 147
    .line 148
    .line 149
    move-object/from16 v24, v2

    .line 150
    .line 151
    invoke-static/range {v3 .. v27}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 152
    .line 153
    .line 154
    :goto_2
    invoke-virtual/range {v24 .. v24}, Lz0/q;->a0()Lz0/S0;

    .line 155
    .line 156
    .line 157
    move-result-object v2

    .line 158
    if-eqz v2, :cond_6

    .line 159
    .line 160
    new-instance v3, Lcom/apple/android/music/ui/modal/a0;

    .line 161
    .line 162
    invoke-direct {v3, v0, v1}, Lcom/apple/android/music/ui/modal/a0;-><init>(Lcom/apple/android/music/ui/modal/c0;I)V

    .line 163
    .line 164
    .line 165
    iput-object v3, v2, Lz0/S0;->d:Loi/p;

    .line 166
    .line 167
    :cond_6
    return-void
.end method
