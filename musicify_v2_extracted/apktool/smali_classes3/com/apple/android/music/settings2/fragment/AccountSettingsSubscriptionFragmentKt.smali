.class public final Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragmentKt;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Ljava/lang/String;LF7/g;Lz0/n;I)V
    .locals 25

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v5, p1

    .line 4
    .line 5
    const v1, 0x36f25e25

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
    const/high16 v2, 0x3f800000    # 1.0f

    .line 60
    .line 61
    invoke-static {v1, v2}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    sget-object v2, LRb/n;->f:Lz0/E1;

    .line 66
    .line 67
    invoke-virtual {v7, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    check-cast v2, Lbc/f;

    .line 72
    .line 73
    iget-object v2, v2, Lbc/f;->i:La0/g;

    .line 74
    .line 75
    invoke-static {v1, v2}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    const/4 v3, 0x0

    .line 80
    const/4 v4, 0x0

    .line 81
    const/4 v2, 0x0

    .line 82
    const/16 v6, 0xf

    .line 83
    .line 84
    invoke-static/range {v1 .. v6}, LK/U;->c(LO0/i;ZLjava/lang/String;Lw1/l;Loi/a;I)LO0/i;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    const v2, 0x7f070586

    .line 89
    .line 90
    .line 91
    invoke-static {v7, v2}, LE1/M;->f(Lz0/n;I)F

    .line 92
    .line 93
    .line 94
    move-result v2

    .line 95
    const/4 v3, 0x0

    .line 96
    const/4 v4, 0x1

    .line 97
    invoke-static {v1, v3, v2, v4}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    sget-object v2, LRb/n;->e:Lz0/E1;

    .line 102
    .line 103
    invoke-virtual {v7, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object v2

    .line 107
    check-cast v2, Lbc/g;

    .line 108
    .line 109
    iget-object v2, v2, Lbc/g;->n:Lg8/a;

    .line 110
    .line 111
    invoke-virtual {v2, v7}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 112
    .line 113
    .line 114
    move-result-object v20

    .line 115
    sget-object v2, LRb/n;->d:Lz0/E1;

    .line 116
    .line 117
    invoke-virtual {v7, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object v2

    .line 121
    check-cast v2, Lbc/a;

    .line 122
    .line 123
    iget-wide v2, v2, Lbc/a;->J:J

    .line 124
    .line 125
    new-instance v12, LK1/h;

    .line 126
    .line 127
    const/4 v4, 0x3

    .line 128
    invoke-direct {v12, v4}, LK1/h;-><init>(I)V

    .line 129
    .line 130
    .line 131
    and-int/lit8 v22, v8, 0xe

    .line 132
    .line 133
    const/16 v18, 0x0

    .line 134
    .line 135
    const/16 v19, 0x0

    .line 136
    .line 137
    const-wide/16 v4, 0x0

    .line 138
    .line 139
    const/4 v6, 0x0

    .line 140
    move-object/from16 v21, v7

    .line 141
    .line 142
    const/4 v7, 0x0

    .line 143
    const/4 v8, 0x0

    .line 144
    const-wide/16 v9, 0x0

    .line 145
    .line 146
    const/4 v11, 0x0

    .line 147
    const-wide/16 v13, 0x0

    .line 148
    .line 149
    const/4 v15, 0x0

    .line 150
    const/16 v16, 0x0

    .line 151
    .line 152
    const/16 v17, 0x0

    .line 153
    .line 154
    const/16 v23, 0x0

    .line 155
    .line 156
    const v24, 0x1fbf8

    .line 157
    .line 158
    .line 159
    invoke-static/range {v0 .. v24}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 160
    .line 161
    .line 162
    :goto_3
    invoke-virtual/range {v21 .. v21}, Lz0/q;->a0()Lz0/S0;

    .line 163
    .line 164
    .line 165
    move-result-object v1

    .line 166
    if-eqz v1, :cond_4

    .line 167
    .line 168
    new-instance v2, LZ2/k;

    .line 169
    .line 170
    const/4 v3, 0x1

    .line 171
    move-object/from16 v5, p1

    .line 172
    .line 173
    move/from16 v4, p3

    .line 174
    .line 175
    invoke-direct {v2, v4, v3, v0, v5}, LZ2/k;-><init>(IILjava/lang/Object;Ljava/lang/Object;)V

    .line 176
    .line 177
    .line 178
    iput-object v2, v1, Lz0/S0;->d:Loi/p;

    .line 179
    .line 180
    :cond_4
    return-void
.end method

.method public static final b(LH0/h;Lz0/n;I)V
    .locals 6

    .line 1
    const v0, 0x6c7cf7f0

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    and-int/lit8 v0, p2, 0x3

    .line 9
    .line 10
    const/4 v1, 0x2

    .line 11
    if-ne v0, v1, :cond_1

    .line 12
    .line 13
    invoke-virtual {p1}, Lz0/q;->j()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-virtual {p1}, Lz0/q;->I()V

    .line 21
    .line 22
    .line 23
    goto :goto_2

    .line 24
    :cond_1
    :goto_0
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    .line 25
    .line 26
    sget-object v1, LRb/n;->f:Lz0/E1;

    .line 27
    .line 28
    invoke-virtual {p1, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    check-cast v1, Lbc/f;

    .line 33
    .line 34
    iget-object v1, v1, Lbc/f;->i:La0/g;

    .line 35
    .line 36
    invoke-static {v0, v1}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    sget-object v1, LRb/n;->d:Lz0/E1;

    .line 41
    .line 42
    invoke-virtual {p1, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    check-cast v1, Lbc/a;

    .line 47
    .line 48
    iget-wide v1, v1, Lbc/a;->q:J

    .line 49
    .line 50
    sget-object v3, LV0/a0;->a:LV0/a0$a;

    .line 51
    .line 52
    invoke-static {v0, v1, v2, v3}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    sget-object v1, LS/e;->c:LS/e$l;

    .line 57
    .line 58
    sget-object v2, LO0/c$a;->m:LO0/e$a;

    .line 59
    .line 60
    const/4 v3, 0x0

    .line 61
    invoke-static {v1, v2, p1, v3}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    iget-wide v2, p1, Lz0/q;->T:J

    .line 66
    .line 67
    invoke-static {v2, v3}, Ljava/lang/Long;->hashCode(J)I

    .line 68
    .line 69
    .line 70
    move-result v2

    .line 71
    invoke-virtual {p1}, Lz0/q;->T()Lz0/J0;

    .line 72
    .line 73
    .line 74
    move-result-object v3

    .line 75
    invoke-static {v0, p1}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    sget-object v4, Lo1/g;->I:Lo1/g$a;

    .line 80
    .line 81
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 82
    .line 83
    .line 84
    sget-object v4, Lo1/g$a;->b:Lo1/E$a;

    .line 85
    .line 86
    invoke-virtual {p1}, Lz0/q;->G()V

    .line 87
    .line 88
    .line 89
    iget-boolean v5, p1, Lz0/q;->S:Z

    .line 90
    .line 91
    if-eqz v5, :cond_2

    .line 92
    .line 93
    invoke-virtual {p1, v4}, Lz0/q;->H(Loi/a;)V

    .line 94
    .line 95
    .line 96
    goto :goto_1

    .line 97
    :cond_2
    invoke-virtual {p1}, Lz0/q;->r()V

    .line 98
    .line 99
    .line 100
    :goto_1
    sget-object v4, Lo1/g$a;->f:Lo1/g$a$c;

    .line 101
    .line 102
    invoke-static {v1, v4, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 103
    .line 104
    .line 105
    sget-object v1, Lo1/g$a;->e:Lo1/g$a$e;

    .line 106
    .line 107
    invoke-static {v3, v1, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 108
    .line 109
    .line 110
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    sget-object v2, Lo1/g$a;->g:Lo1/g$a$b;

    .line 115
    .line 116
    invoke-static {p1, v1, v2}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 117
    .line 118
    .line 119
    sget-object v1, Lo1/g$a;->h:Lo1/g$a$a;

    .line 120
    .line 121
    invoke-static {p1, v1}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 122
    .line 123
    .line 124
    sget-object v1, Lo1/g$a;->d:Lo1/g$a$d;

    .line 125
    .line 126
    invoke-static {v0, v1, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 127
    .line 128
    .line 129
    sget-object v0, LS/B;->a:LS/B;

    .line 130
    .line 131
    const/16 v1, 0x36

    .line 132
    .line 133
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 134
    .line 135
    .line 136
    move-result-object v1

    .line 137
    invoke-virtual {p0, v0, p1, v1}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    const/4 v0, 0x1

    .line 141
    invoke-virtual {p1, v0}, Lz0/q;->Y(Z)V

    .line 142
    .line 143
    .line 144
    :goto_2
    invoke-virtual {p1}, Lz0/q;->a0()Lz0/S0;

    .line 145
    .line 146
    .line 147
    move-result-object p1

    .line 148
    if-eqz p1, :cond_3

    .line 149
    .line 150
    new-instance v0, LO/W0;

    .line 151
    .line 152
    const/4 v1, 0x1

    .line 153
    invoke-direct {v0, p0, p2, v1}, LO/W0;-><init>(Lai/f;II)V

    .line 154
    .line 155
    .line 156
    iput-object v0, p1, Lz0/S0;->d:Loi/p;

    .line 157
    .line 158
    :cond_3
    return-void
.end method

.method public static final c(LSa/O;ZLoi/a;Lz0/n;I)V
    .locals 36
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LSa/O;",
            "Z",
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
    move/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v6, p2

    .line 6
    .line 7
    const v2, -0x12f88f63

    .line 8
    .line 9
    .line 10
    move-object/from16 v3, p3

    .line 11
    .line 12
    invoke-interface {v3, v2}, Lz0/n;->i(I)Lz0/q;

    .line 13
    .line 14
    .line 15
    move-result-object v13

    .line 16
    invoke-virtual {v13, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    const/4 v3, 0x2

    .line 21
    if-eqz v2, :cond_0

    .line 22
    .line 23
    const/4 v2, 0x4

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    move v2, v3

    .line 26
    :goto_0
    or-int v2, p4, v2

    .line 27
    .line 28
    invoke-virtual {v13, v1}, Lz0/q;->c(Z)Z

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
    or-int/2addr v2, v4

    .line 40
    invoke-virtual {v13, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v4

    .line 44
    if-eqz v4, :cond_2

    .line 45
    .line 46
    const/16 v4, 0x100

    .line 47
    .line 48
    goto :goto_2

    .line 49
    :cond_2
    const/16 v4, 0x80

    .line 50
    .line 51
    :goto_2
    or-int/2addr v2, v4

    .line 52
    and-int/lit16 v2, v2, 0x93

    .line 53
    .line 54
    const/16 v4, 0x92

    .line 55
    .line 56
    if-ne v2, v4, :cond_4

    .line 57
    .line 58
    invoke-virtual {v13}, Lz0/q;->j()Z

    .line 59
    .line 60
    .line 61
    move-result v2

    .line 62
    if-nez v2, :cond_3

    .line 63
    .line 64
    goto :goto_3

    .line 65
    :cond_3
    invoke-virtual {v13}, Lz0/q;->I()V

    .line 66
    .line 67
    .line 68
    goto/16 :goto_d

    .line 69
    .line 70
    :cond_4
    :goto_3
    sget-object v9, LO0/i$a;->a:LO0/i$a;

    .line 71
    .line 72
    const/high16 v10, 0x3f800000    # 1.0f

    .line 73
    .line 74
    invoke-static {v9, v10}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    const v4, 0x7f070543

    .line 79
    .line 80
    .line 81
    invoke-static {v13, v4}, LE1/M;->f(Lz0/n;I)F

    .line 82
    .line 83
    .line 84
    move-result v4

    .line 85
    const/4 v5, 0x0

    .line 86
    invoke-static {v2, v4, v5, v3}, LS/f1;->h(LO0/i;FFI)LO0/i;

    .line 87
    .line 88
    .line 89
    move-result-object v2

    .line 90
    const/4 v4, 0x0

    .line 91
    const/4 v5, 0x0

    .line 92
    const/4 v3, 0x0

    .line 93
    const/16 v7, 0xf

    .line 94
    .line 95
    invoke-static/range {v2 .. v7}, LK/U;->c(LO0/i;ZLjava/lang/String;Lw1/l;Loi/a;I)LO0/i;

    .line 96
    .line 97
    .line 98
    move-result-object v2

    .line 99
    const v3, 0x7f070585

    .line 100
    .line 101
    .line 102
    invoke-static {v13, v3}, LE1/M;->f(Lz0/n;I)F

    .line 103
    .line 104
    .line 105
    move-result v3

    .line 106
    const v4, 0x7f070586

    .line 107
    .line 108
    .line 109
    invoke-static {v13, v4}, LE1/M;->f(Lz0/n;I)F

    .line 110
    .line 111
    .line 112
    move-result v4

    .line 113
    invoke-static {v2, v3, v4}, LS/O0;->g(LO0/i;FF)LO0/i;

    .line 114
    .line 115
    .line 116
    move-result-object v2

    .line 117
    sget-object v3, LO0/c$a;->k:LO0/e$b;

    .line 118
    .line 119
    sget-object v4, LS/e;->a:LS/e$k;

    .line 120
    .line 121
    const/16 v5, 0x30

    .line 122
    .line 123
    invoke-static {v4, v3, v13, v5}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 124
    .line 125
    .line 126
    move-result-object v3

    .line 127
    iget-wide v4, v13, Lz0/q;->T:J

    .line 128
    .line 129
    invoke-static {v4, v5}, Ljava/lang/Long;->hashCode(J)I

    .line 130
    .line 131
    .line 132
    move-result v4

    .line 133
    invoke-virtual {v13}, Lz0/q;->T()Lz0/J0;

    .line 134
    .line 135
    .line 136
    move-result-object v5

    .line 137
    invoke-static {v2, v13}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 138
    .line 139
    .line 140
    move-result-object v2

    .line 141
    sget-object v7, Lo1/g;->I:Lo1/g$a;

    .line 142
    .line 143
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 144
    .line 145
    .line 146
    sget-object v7, Lo1/g$a;->b:Lo1/E$a;

    .line 147
    .line 148
    invoke-virtual {v13}, Lz0/q;->G()V

    .line 149
    .line 150
    .line 151
    iget-boolean v11, v13, Lz0/q;->S:Z

    .line 152
    .line 153
    if-eqz v11, :cond_5

    .line 154
    .line 155
    invoke-virtual {v13, v7}, Lz0/q;->H(Loi/a;)V

    .line 156
    .line 157
    .line 158
    goto :goto_4

    .line 159
    :cond_5
    invoke-virtual {v13}, Lz0/q;->r()V

    .line 160
    .line 161
    .line 162
    :goto_4
    sget-object v11, Lo1/g$a;->f:Lo1/g$a$c;

    .line 163
    .line 164
    invoke-static {v3, v11, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 165
    .line 166
    .line 167
    sget-object v3, Lo1/g$a;->e:Lo1/g$a$e;

    .line 168
    .line 169
    invoke-static {v5, v3, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 170
    .line 171
    .line 172
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 173
    .line 174
    .line 175
    move-result-object v4

    .line 176
    sget-object v5, Lo1/g$a;->g:Lo1/g$a$b;

    .line 177
    .line 178
    invoke-static {v13, v4, v5}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 179
    .line 180
    .line 181
    sget-object v4, Lo1/g$a;->h:Lo1/g$a$a;

    .line 182
    .line 183
    invoke-static {v13, v4}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 184
    .line 185
    .line 186
    sget-object v12, Lo1/g$a;->d:Lo1/g$a$d;

    .line 187
    .line 188
    invoke-static {v2, v12, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 189
    .line 190
    .line 191
    float-to-double v14, v10

    .line 192
    const-wide/16 v16, 0x0

    .line 193
    .line 194
    cmpl-double v2, v14, v16

    .line 195
    .line 196
    if-lez v2, :cond_6

    .line 197
    .line 198
    goto :goto_5

    .line 199
    :cond_6
    const-string v2, "invalid weight; must be greater than zero"

    .line 200
    .line 201
    invoke-static {v2}, LT/a;->a(Ljava/lang/String;)V

    .line 202
    .line 203
    .line 204
    :goto_5
    new-instance v2, LS/x0;

    .line 205
    .line 206
    const/4 v14, 0x1

    .line 207
    invoke-direct {v2, v10, v14}, LS/x0;-><init>(FZ)V

    .line 208
    .line 209
    .line 210
    sget-object v10, LS/e;->c:LS/e$l;

    .line 211
    .line 212
    sget-object v15, LO0/c$a;->m:LO0/e$a;

    .line 213
    .line 214
    const/4 v14, 0x0

    .line 215
    invoke-static {v10, v15, v13, v14}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 216
    .line 217
    .line 218
    move-result-object v10

    .line 219
    iget-wide v14, v13, Lz0/q;->T:J

    .line 220
    .line 221
    invoke-static {v14, v15}, Ljava/lang/Long;->hashCode(J)I

    .line 222
    .line 223
    .line 224
    move-result v14

    .line 225
    invoke-virtual {v13}, Lz0/q;->T()Lz0/J0;

    .line 226
    .line 227
    .line 228
    move-result-object v15

    .line 229
    invoke-static {v2, v13}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 230
    .line 231
    .line 232
    move-result-object v2

    .line 233
    invoke-virtual {v13}, Lz0/q;->G()V

    .line 234
    .line 235
    .line 236
    move-object/from16 v17, v9

    .line 237
    .line 238
    iget-boolean v9, v13, Lz0/q;->S:Z

    .line 239
    .line 240
    if-eqz v9, :cond_7

    .line 241
    .line 242
    invoke-virtual {v13, v7}, Lz0/q;->H(Loi/a;)V

    .line 243
    .line 244
    .line 245
    goto :goto_6

    .line 246
    :cond_7
    invoke-virtual {v13}, Lz0/q;->r()V

    .line 247
    .line 248
    .line 249
    :goto_6
    invoke-static {v10, v11, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 250
    .line 251
    .line 252
    invoke-static {v15, v3, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 253
    .line 254
    .line 255
    invoke-static {v14, v13, v5, v13, v4}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 256
    .line 257
    .line 258
    invoke-static {v2, v12, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 259
    .line 260
    .line 261
    iget-object v9, v0, LSa/O;->b:Ljava/lang/String;

    .line 262
    .line 263
    invoke-static {v13}, LE0/x;->n(Lz0/n;)Lbc/g;

    .line 264
    .line 265
    .line 266
    move-result-object v2

    .line 267
    iget-object v2, v2, Lbc/g;->l:Lg8/a;

    .line 268
    .line 269
    invoke-virtual {v2, v13}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 270
    .line 271
    .line 272
    move-result-object v29

    .line 273
    invoke-static {v13}, LE0/x;->m(Lz0/n;)Lbc/a;

    .line 274
    .line 275
    .line 276
    move-result-object v2

    .line 277
    iget-wide v11, v2, Lbc/a;->z:J

    .line 278
    .line 279
    const/16 v28, 0x0

    .line 280
    .line 281
    const/16 v31, 0x0

    .line 282
    .line 283
    const/4 v10, 0x0

    .line 284
    move-object/from16 v30, v13

    .line 285
    .line 286
    const-wide/16 v13, 0x0

    .line 287
    .line 288
    const/4 v15, 0x0

    .line 289
    const/4 v2, 0x0

    .line 290
    const/16 v16, 0x0

    .line 291
    .line 292
    move-object/from16 v3, v17

    .line 293
    .line 294
    const/16 v17, 0x0

    .line 295
    .line 296
    const-wide/16 v18, 0x0

    .line 297
    .line 298
    const/16 v20, 0x0

    .line 299
    .line 300
    const/16 v21, 0x0

    .line 301
    .line 302
    const-wide/16 v22, 0x0

    .line 303
    .line 304
    const/16 v24, 0x0

    .line 305
    .line 306
    const/16 v25, 0x0

    .line 307
    .line 308
    const/16 v26, 0x0

    .line 309
    .line 310
    const/16 v27, 0x0

    .line 311
    .line 312
    const/16 v32, 0x0

    .line 313
    .line 314
    const v33, 0x1fffa

    .line 315
    .line 316
    .line 317
    move v4, v2

    .line 318
    const/4 v2, 0x1

    .line 319
    invoke-static/range {v9 .. v33}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 320
    .line 321
    .line 322
    move-object/from16 v13, v30

    .line 323
    .line 324
    const v5, -0x7fee25a3

    .line 325
    .line 326
    .line 327
    invoke-virtual {v13, v5}, Lz0/q;->P(I)V

    .line 328
    .line 329
    .line 330
    iget-object v9, v0, LSa/O;->c:Ljava/lang/String;

    .line 331
    .line 332
    if-nez v9, :cond_8

    .line 333
    .line 334
    goto/16 :goto_a

    .line 335
    .line 336
    :cond_8
    const v5, 0x7f0705a7

    .line 337
    .line 338
    .line 339
    invoke-static {v13, v5}, LE1/M;->f(Lz0/n;I)F

    .line 340
    .line 341
    .line 342
    move-result v5

    .line 343
    invoke-static {v3, v5}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 344
    .line 345
    .line 346
    move-result-object v5

    .line 347
    invoke-static {v5, v13}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 348
    .line 349
    .line 350
    invoke-static {v13}, LE0/x;->n(Lz0/n;)Lbc/g;

    .line 351
    .line 352
    .line 353
    move-result-object v5

    .line 354
    iget-object v5, v5, Lbc/g;->w:Lg8/a;

    .line 355
    .line 356
    invoke-static {v13}, LE0/x;->n(Lz0/n;)Lbc/g;

    .line 357
    .line 358
    .line 359
    move-result-object v7

    .line 360
    iget-object v7, v7, Lbc/g;->w:Lg8/a;

    .line 361
    .line 362
    invoke-virtual {v7, v13}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 363
    .line 364
    .line 365
    move-result-object v29

    .line 366
    const v7, -0x7fedf426

    .line 367
    .line 368
    .line 369
    invoke-virtual {v13, v7}, Lz0/q;->P(I)V

    .line 370
    .line 371
    .line 372
    iget-object v7, v0, LSa/O;->d:Ljava/lang/Integer;

    .line 373
    .line 374
    if-nez v7, :cond_9

    .line 375
    .line 376
    const/4 v7, 0x0

    .line 377
    goto :goto_7

    .line 378
    :cond_9
    invoke-virtual {v7}, Ljava/lang/Number;->intValue()I

    .line 379
    .line 380
    .line 381
    move-result v7

    .line 382
    invoke-static {v13, v7}, Lu1/a;->a(Lz0/n;I)J

    .line 383
    .line 384
    .line 385
    move-result-wide v10

    .line 386
    new-instance v7, LV0/y;

    .line 387
    .line 388
    invoke-direct {v7, v10, v11}, LV0/y;-><init>(J)V

    .line 389
    .line 390
    .line 391
    :goto_7
    invoke-virtual {v13, v4}, Lz0/q;->Y(Z)V

    .line 392
    .line 393
    .line 394
    const v10, -0x7fedf744

    .line 395
    .line 396
    .line 397
    invoke-virtual {v13, v10}, Lz0/q;->P(I)V

    .line 398
    .line 399
    .line 400
    if-nez v7, :cond_a

    .line 401
    .line 402
    invoke-static {v13}, LE0/x;->m(Lz0/n;)Lbc/a;

    .line 403
    .line 404
    .line 405
    move-result-object v7

    .line 406
    iget-wide v10, v7, Lbc/a;->A:J

    .line 407
    .line 408
    :goto_8
    move-wide v11, v10

    .line 409
    goto :goto_9

    .line 410
    :cond_a
    iget-wide v10, v7, LV0/y;->a:J

    .line 411
    .line 412
    goto :goto_8

    .line 413
    :goto_9
    invoke-virtual {v13, v4}, Lz0/q;->Y(Z)V

    .line 414
    .line 415
    .line 416
    const/16 v28, 0x0

    .line 417
    .line 418
    const/16 v31, 0x0

    .line 419
    .line 420
    move-object/from16 v30, v13

    .line 421
    .line 422
    const-wide/16 v13, 0x0

    .line 423
    .line 424
    const/4 v15, 0x0

    .line 425
    const/16 v16, 0x0

    .line 426
    .line 427
    const/16 v17, 0x0

    .line 428
    .line 429
    const-wide/16 v18, 0x0

    .line 430
    .line 431
    const/16 v20, 0x0

    .line 432
    .line 433
    const/16 v21, 0x0

    .line 434
    .line 435
    move-wide/from16 v22, v11

    .line 436
    .line 437
    iget-wide v10, v5, Lg8/a;->b:J

    .line 438
    .line 439
    const/16 v24, 0x0

    .line 440
    .line 441
    const/16 v25, 0x0

    .line 442
    .line 443
    const/16 v26, 0x0

    .line 444
    .line 445
    const/16 v27, 0x0

    .line 446
    .line 447
    const/16 v32, 0x0

    .line 448
    .line 449
    const v33, 0x1f7fa

    .line 450
    .line 451
    .line 452
    move-wide/from16 v34, v22

    .line 453
    .line 454
    move-wide/from16 v22, v10

    .line 455
    .line 456
    move-wide/from16 v11, v34

    .line 457
    .line 458
    const/4 v10, 0x0

    .line 459
    invoke-static/range {v9 .. v33}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 460
    .line 461
    .line 462
    move-object/from16 v13, v30

    .line 463
    .line 464
    sget-object v5, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 465
    .line 466
    :goto_a
    invoke-virtual {v13, v4}, Lz0/q;->Y(Z)V

    .line 467
    .line 468
    .line 469
    invoke-virtual {v13, v2}, Lz0/q;->Y(Z)V

    .line 470
    .line 471
    .line 472
    const v5, -0x7f4ecf8

    .line 473
    .line 474
    .line 475
    invoke-virtual {v13, v5}, Lz0/q;->P(I)V

    .line 476
    .line 477
    .line 478
    const v5, 0x7f07050d

    .line 479
    .line 480
    .line 481
    iget-object v9, v0, LSa/O;->e:Ljava/lang/String;

    .line 482
    .line 483
    if-nez v9, :cond_b

    .line 484
    .line 485
    goto :goto_b

    .line 486
    :cond_b
    invoke-static {v13, v5}, LE1/M;->f(Lz0/n;I)F

    .line 487
    .line 488
    .line 489
    move-result v15

    .line 490
    const/16 v17, 0x0

    .line 491
    .line 492
    const/16 v18, 0x0

    .line 493
    .line 494
    const/16 v16, 0x0

    .line 495
    .line 496
    const/16 v19, 0xe

    .line 497
    .line 498
    move-object v14, v3

    .line 499
    invoke-static/range {v14 .. v19}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 500
    .line 501
    .line 502
    move-result-object v10

    .line 503
    invoke-static {v13}, LE0/x;->n(Lz0/n;)Lbc/g;

    .line 504
    .line 505
    .line 506
    move-result-object v7

    .line 507
    iget-object v7, v7, Lbc/g;->l:Lg8/a;

    .line 508
    .line 509
    invoke-virtual {v7, v13}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 510
    .line 511
    .line 512
    move-result-object v29

    .line 513
    invoke-static {v13}, LE0/x;->m(Lz0/n;)Lbc/a;

    .line 514
    .line 515
    .line 516
    move-result-object v7

    .line 517
    iget-wide v11, v7, Lbc/a;->z:J

    .line 518
    .line 519
    const/16 v28, 0x0

    .line 520
    .line 521
    const/16 v31, 0x0

    .line 522
    .line 523
    move-object/from16 v30, v13

    .line 524
    .line 525
    const-wide/16 v13, 0x0

    .line 526
    .line 527
    const/4 v15, 0x0

    .line 528
    const/16 v16, 0x0

    .line 529
    .line 530
    const/16 v17, 0x0

    .line 531
    .line 532
    const-wide/16 v18, 0x0

    .line 533
    .line 534
    const/16 v20, 0x0

    .line 535
    .line 536
    const/16 v21, 0x0

    .line 537
    .line 538
    const-wide/16 v22, 0x0

    .line 539
    .line 540
    const/16 v24, 0x0

    .line 541
    .line 542
    const/16 v25, 0x0

    .line 543
    .line 544
    const/16 v26, 0x0

    .line 545
    .line 546
    const/16 v27, 0x0

    .line 547
    .line 548
    const/16 v32, 0x0

    .line 549
    .line 550
    const v33, 0x1fff8

    .line 551
    .line 552
    .line 553
    invoke-static/range {v9 .. v33}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 554
    .line 555
    .line 556
    move-object/from16 v13, v30

    .line 557
    .line 558
    sget-object v7, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 559
    .line 560
    :goto_b
    invoke-virtual {v13, v4}, Lz0/q;->Y(Z)V

    .line 561
    .line 562
    .line 563
    const v7, -0x7f4c1e6

    .line 564
    .line 565
    .line 566
    invoke-virtual {v13, v7}, Lz0/q;->P(I)V

    .line 567
    .line 568
    .line 569
    if-eqz v1, :cond_c

    .line 570
    .line 571
    invoke-static {v13, v5}, LE1/M;->f(Lz0/n;I)F

    .line 572
    .line 573
    .line 574
    move-result v15

    .line 575
    const/16 v17, 0x0

    .line 576
    .line 577
    const/16 v18, 0x0

    .line 578
    .line 579
    const/16 v16, 0x0

    .line 580
    .line 581
    const/16 v19, 0xe

    .line 582
    .line 583
    move-object v14, v3

    .line 584
    invoke-static/range {v14 .. v19}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 585
    .line 586
    .line 587
    move-result-object v10

    .line 588
    new-instance v12, Lw0/x3;

    .line 589
    .line 590
    invoke-static {v13}, LE0/x;->m(Lz0/n;)Lbc/a;

    .line 591
    .line 592
    .line 593
    move-result-object v3

    .line 594
    iget-wide v14, v3, Lbc/a;->J:J

    .line 595
    .line 596
    invoke-static {v13}, LE0/x;->m(Lz0/n;)Lbc/a;

    .line 597
    .line 598
    .line 599
    move-result-object v3

    .line 600
    iget-wide v2, v3, Lbc/a;->w:J

    .line 601
    .line 602
    invoke-static {v13}, LE0/x;->m(Lz0/n;)Lbc/a;

    .line 603
    .line 604
    .line 605
    move-result-object v5

    .line 606
    iget-wide v4, v5, Lbc/a;->w:J

    .line 607
    .line 608
    invoke-static {v13}, LE0/x;->m(Lz0/n;)Lbc/a;

    .line 609
    .line 610
    .line 611
    move-result-object v9

    .line 612
    iget-wide v7, v9, Lbc/a;->w:J

    .line 613
    .line 614
    move-wide/from16 v17, v2

    .line 615
    .line 616
    move-wide/from16 v19, v4

    .line 617
    .line 618
    move-wide/from16 v21, v7

    .line 619
    .line 620
    move-wide v15, v14

    .line 621
    move-object v14, v12

    .line 622
    invoke-direct/range {v14 .. v22}, Lw0/x3;-><init>(JJJJ)V

    .line 623
    .line 624
    .line 625
    move-object v12, v14

    .line 626
    iget-boolean v9, v0, LSa/O;->f:Z

    .line 627
    .line 628
    const/4 v11, 0x0

    .line 629
    const/16 v14, 0x30

    .line 630
    .line 631
    const/16 v15, 0x28

    .line 632
    .line 633
    invoke-static/range {v9 .. v15}, Lw0/z3;->a(ZLO0/i;ZLw0/x3;Lz0/n;II)V

    .line 634
    .line 635
    .line 636
    const/4 v2, 0x0

    .line 637
    goto :goto_c

    .line 638
    :cond_c
    move v2, v4

    .line 639
    :goto_c
    invoke-virtual {v13, v2}, Lz0/q;->Y(Z)V

    .line 640
    .line 641
    .line 642
    const/4 v2, 0x1

    .line 643
    invoke-virtual {v13, v2}, Lz0/q;->Y(Z)V

    .line 644
    .line 645
    .line 646
    :goto_d
    invoke-virtual {v13}, Lz0/q;->a0()Lz0/S0;

    .line 647
    .line 648
    .line 649
    move-result-object v2

    .line 650
    if-eqz v2, :cond_d

    .line 651
    .line 652
    new-instance v3, Lcom/apple/android/music/settings2/fragment/d;

    .line 653
    .line 654
    move/from16 v8, p4

    .line 655
    .line 656
    invoke-direct {v3, v0, v1, v6, v8}, Lcom/apple/android/music/settings2/fragment/d;-><init>(LSa/O;ZLoi/a;I)V

    .line 657
    .line 658
    .line 659
    iput-object v3, v2, Lz0/S0;->d:Loi/p;

    .line 660
    .line 661
    :cond_d
    return-void
.end method

.method public static final d(Lz0/n;I)V
    .locals 12

    .line 1
    const v0, 0x69af0dd2

    .line 2
    .line 3
    .line 4
    invoke-interface {p0, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object v5

    .line 8
    if-nez p1, :cond_1

    .line 9
    .line 10
    invoke-virtual {v5}, Lz0/q;->j()Z

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    if-nez p0, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-virtual {v5}, Lz0/q;->I()V

    .line 18
    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_1
    :goto_0
    sget-object v6, LO0/i$a;->a:LO0/i$a;

    .line 22
    .line 23
    const p0, 0x7f070585

    .line 24
    .line 25
    .line 26
    invoke-static {v5, p0}, LE1/M;->f(Lz0/n;I)F

    .line 27
    .line 28
    .line 29
    move-result v7

    .line 30
    const/4 v9, 0x0

    .line 31
    const/4 v10, 0x0

    .line 32
    const/4 v8, 0x0

    .line 33
    const/16 v11, 0xe

    .line 34
    .line 35
    invoke-static/range {v6 .. v11}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    sget-object p0, LRb/n;->d:Lz0/E1;

    .line 40
    .line 41
    invoke-virtual {v5, p0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    check-cast p0, Lbc/a;

    .line 46
    .line 47
    iget-wide v3, p0, Lbc/a;->G:J

    .line 48
    .line 49
    const p0, 0x7f0701be

    .line 50
    .line 51
    .line 52
    invoke-static {v5, p0}, LE1/M;->f(Lz0/n;I)F

    .line 53
    .line 54
    .line 55
    move-result v2

    .line 56
    const/4 v6, 0x0

    .line 57
    const/4 v7, 0x0

    .line 58
    invoke-static/range {v1 .. v7}, Lw0/C1;->a(LO0/i;FJLz0/n;II)V

    .line 59
    .line 60
    .line 61
    :goto_1
    invoke-virtual {v5}, Lz0/q;->a0()Lz0/S0;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    if-eqz p0, :cond_2

    .line 66
    .line 67
    new-instance p1, Lcom/apple/android/music/settings2/fragment/c;

    .line 68
    .line 69
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 70
    .line 71
    .line 72
    iput-object p1, p0, Lz0/S0;->d:Loi/p;

    .line 73
    .line 74
    :cond_2
    return-void
.end method

.method public static final e(Lz1/c;Lz0/n;I)V
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const v1, -0x2ec9d076

    .line 4
    .line 5
    .line 6
    move-object/from16 v2, p1

    .line 7
    .line 8
    invoke-interface {v2, v1}, Lz0/n;->i(I)Lz0/q;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v1, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    const/4 v3, 0x2

    .line 17
    if-eqz v2, :cond_0

    .line 18
    .line 19
    const/4 v2, 0x4

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move v2, v3

    .line 22
    :goto_0
    or-int v2, p2, v2

    .line 23
    .line 24
    and-int/lit8 v4, v2, 0x3

    .line 25
    .line 26
    if-ne v4, v3, :cond_2

    .line 27
    .line 28
    invoke-virtual {v1}, Lz0/q;->j()Z

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    if-nez v3, :cond_1

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_1
    invoke-virtual {v1}, Lz0/q;->I()V

    .line 36
    .line 37
    .line 38
    move-object/from16 v18, v1

    .line 39
    .line 40
    goto :goto_2

    .line 41
    :cond_2
    :goto_1
    sget-object v3, LO0/i$a;->a:LO0/i$a;

    .line 42
    .line 43
    const-string v4, "preference_summary"

    .line 44
    .line 45
    invoke-static {v3, v4, v1}, Lcom/apple/android/music/utils/ExtensionsKt;->b(LO0/i;Ljava/lang/String;Lz0/n;)LO0/i;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    const v4, 0x7f0700e6

    .line 50
    .line 51
    .line 52
    invoke-static {v1, v4}, LE1/M;->f(Lz0/n;I)F

    .line 53
    .line 54
    .line 55
    move-result v4

    .line 56
    const v5, 0x7f07050d

    .line 57
    .line 58
    .line 59
    invoke-static {v1, v5}, LE1/M;->f(Lz0/n;I)F

    .line 60
    .line 61
    .line 62
    move-result v5

    .line 63
    invoke-static {v3, v4, v5}, LS/O0;->g(LO0/i;FF)LO0/i;

    .line 64
    .line 65
    .line 66
    move-result-object v3

    .line 67
    sget-object v4, LRb/n;->e:Lz0/E1;

    .line 68
    .line 69
    invoke-virtual {v1, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v4

    .line 73
    check-cast v4, Lbc/g;

    .line 74
    .line 75
    iget-object v4, v4, Lbc/g;->t:Lg8/a;

    .line 76
    .line 77
    invoke-virtual {v4, v1}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 78
    .line 79
    .line 80
    move-result-object v17

    .line 81
    sget-object v4, LRb/n;->d:Lz0/E1;

    .line 82
    .line 83
    invoke-virtual {v1, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v4

    .line 87
    check-cast v4, Lbc/a;

    .line 88
    .line 89
    iget-wide v4, v4, Lbc/a;->A:J

    .line 90
    .line 91
    and-int/lit8 v19, v2, 0xe

    .line 92
    .line 93
    const/4 v15, 0x0

    .line 94
    const/16 v16, 0x0

    .line 95
    .line 96
    move-object/from16 v18, v1

    .line 97
    .line 98
    move-object v1, v3

    .line 99
    move-wide v2, v4

    .line 100
    const-wide/16 v4, 0x0

    .line 101
    .line 102
    const-wide/16 v6, 0x0

    .line 103
    .line 104
    const/4 v8, 0x0

    .line 105
    const-wide/16 v9, 0x0

    .line 106
    .line 107
    const/4 v11, 0x0

    .line 108
    const/4 v12, 0x0

    .line 109
    const/4 v13, 0x0

    .line 110
    const/4 v14, 0x0

    .line 111
    const/16 v20, 0x0

    .line 112
    .line 113
    const v21, 0x3fff8

    .line 114
    .line 115
    .line 116
    invoke-static/range {v0 .. v21}, Lw0/S5;->c(Lz1/c;LO0/i;JJJLK1/h;JIZIILjava/util/Map;Loi/l;Lz1/X;Lz0/n;III)V

    .line 117
    .line 118
    .line 119
    :goto_2
    invoke-virtual/range {v18 .. v18}, Lz0/q;->a0()Lz0/S0;

    .line 120
    .line 121
    .line 122
    move-result-object v1

    .line 123
    if-eqz v1, :cond_3

    .line 124
    .line 125
    new-instance v2, Lb0/n0;

    .line 126
    .line 127
    const/4 v3, 0x2

    .line 128
    move/from16 v4, p2

    .line 129
    .line 130
    invoke-direct {v2, v4, v3, v0}, Lb0/n0;-><init>(IILjava/lang/Object;)V

    .line 131
    .line 132
    .line 133
    iput-object v2, v1, Lz0/S0;->d:Loi/p;

    .line 134
    .line 135
    :cond_3
    return-void
.end method

.method public static final f(Ljava/lang/String;Lz0/n;I)V
    .locals 28

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p2

    .line 4
    .line 5
    const v2, -0x110aaf4

    .line 6
    .line 7
    .line 8
    move-object/from16 v3, p1

    .line 9
    .line 10
    invoke-interface {v3, v2}, Lz0/n;->i(I)Lz0/q;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    invoke-virtual {v2, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    const/4 v4, 0x2

    .line 19
    if-eqz v3, :cond_0

    .line 20
    .line 21
    const/4 v3, 0x4

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    move v3, v4

    .line 24
    :goto_0
    or-int/2addr v3, v1

    .line 25
    and-int/lit8 v3, v3, 0x3

    .line 26
    .line 27
    if-ne v3, v4, :cond_2

    .line 28
    .line 29
    invoke-virtual {v2}, Lz0/q;->j()Z

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    if-nez v3, :cond_1

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_1
    invoke-virtual {v2}, Lz0/q;->I()V

    .line 37
    .line 38
    .line 39
    move-object/from16 v24, v2

    .line 40
    .line 41
    goto :goto_2

    .line 42
    :cond_2
    :goto_1
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    const-string v4, "getDefault(...)"

    .line 47
    .line 48
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0, v3}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    const-string v4, "toUpperCase(...)"

    .line 56
    .line 57
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    sget-object v4, LO0/i$a;->a:LO0/i$a;

    .line 61
    .line 62
    const-string v5, "preference_category_"

    .line 63
    .line 64
    invoke-virtual {v5, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v5

    .line 68
    invoke-static {v4, v5, v2}, Lcom/apple/android/music/utils/ExtensionsKt;->b(LO0/i;Ljava/lang/String;Lz0/n;)LO0/i;

    .line 69
    .line 70
    .line 71
    move-result-object v4

    .line 72
    const v5, 0x7f0700e6

    .line 73
    .line 74
    .line 75
    invoke-static {v2, v5}, LE1/M;->f(Lz0/n;I)F

    .line 76
    .line 77
    .line 78
    move-result v5

    .line 79
    const v6, 0x7f07050d

    .line 80
    .line 81
    .line 82
    invoke-static {v2, v6}, LE1/M;->f(Lz0/n;I)F

    .line 83
    .line 84
    .line 85
    move-result v6

    .line 86
    invoke-static {v4, v5, v6}, LS/O0;->g(LO0/i;FF)LO0/i;

    .line 87
    .line 88
    .line 89
    move-result-object v4

    .line 90
    sget-object v5, LRb/n;->e:Lz0/E1;

    .line 91
    .line 92
    invoke-virtual {v2, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v5

    .line 96
    check-cast v5, Lbc/g;

    .line 97
    .line 98
    iget-object v5, v5, Lbc/g;->t:Lg8/a;

    .line 99
    .line 100
    invoke-virtual {v5, v2}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 101
    .line 102
    .line 103
    move-result-object v23

    .line 104
    sget-object v5, LRb/n;->d:Lz0/E1;

    .line 105
    .line 106
    invoke-virtual {v2, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v5

    .line 110
    check-cast v5, Lbc/a;

    .line 111
    .line 112
    iget-wide v5, v5, Lbc/a;->A:J

    .line 113
    .line 114
    const/16 v22, 0x0

    .line 115
    .line 116
    const/16 v25, 0x0

    .line 117
    .line 118
    const-wide/16 v7, 0x0

    .line 119
    .line 120
    const/4 v9, 0x0

    .line 121
    const/4 v10, 0x0

    .line 122
    const/4 v11, 0x0

    .line 123
    const-wide/16 v12, 0x0

    .line 124
    .line 125
    const/4 v14, 0x0

    .line 126
    const/4 v15, 0x0

    .line 127
    const-wide/16 v16, 0x0

    .line 128
    .line 129
    const/16 v18, 0x0

    .line 130
    .line 131
    const/16 v19, 0x0

    .line 132
    .line 133
    const/16 v20, 0x0

    .line 134
    .line 135
    const/16 v21, 0x0

    .line 136
    .line 137
    const/16 v26, 0x0

    .line 138
    .line 139
    const v27, 0x1fff8

    .line 140
    .line 141
    .line 142
    move-object/from16 v24, v2

    .line 143
    .line 144
    invoke-static/range {v3 .. v27}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 145
    .line 146
    .line 147
    :goto_2
    invoke-virtual/range {v24 .. v24}, Lz0/q;->a0()Lz0/S0;

    .line 148
    .line 149
    .line 150
    move-result-object v2

    .line 151
    if-eqz v2, :cond_3

    .line 152
    .line 153
    new-instance v3, Lcom/apple/android/music/settings2/fragment/b;

    .line 154
    .line 155
    invoke-direct {v3, v0, v1}, Lcom/apple/android/music/settings2/fragment/b;-><init>(Ljava/lang/String;I)V

    .line 156
    .line 157
    .line 158
    iput-object v3, v2, Lz0/S0;->d:Loi/p;

    .line 159
    .line 160
    :cond_3
    return-void
.end method

.method public static final g(Lz0/n;I)V
    .locals 2

    .line 1
    const v0, -0xe302de4

    .line 2
    .line 3
    .line 4
    invoke-interface {p0, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    if-nez p1, :cond_1

    .line 9
    .line 10
    invoke-virtual {p0}, Lz0/q;->j()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-virtual {p0}, Lz0/q;->I()V

    .line 18
    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_1
    :goto_0
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    .line 22
    .line 23
    const v1, 0x7f0700e6

    .line 24
    .line 25
    .line 26
    invoke-static {p0, v1}, LE1/M;->f(Lz0/n;I)F

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    invoke-static {v0, v1}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-static {v0, p0}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 35
    .line 36
    .line 37
    :goto_1
    invoke-virtual {p0}, Lz0/q;->a0()Lz0/S0;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    if-eqz p0, :cond_2

    .line 42
    .line 43
    new-instance v0, LNj/z;

    .line 44
    .line 45
    invoke-direct {v0, p1}, LNj/z;-><init>(I)V

    .line 46
    .line 47
    .line 48
    iput-object v0, p0, Lz0/S0;->d:Loi/p;

    .line 49
    .line 50
    :cond_2
    return-void
.end method

.method public static final h(LSa/d0;Lz0/n;I)V
    .locals 30

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const v2, 0x17054510

    .line 4
    .line 5
    .line 6
    move-object/from16 v3, p1

    .line 7
    .line 8
    invoke-interface {v3, v2}, Lz0/n;->i(I)Lz0/q;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    invoke-virtual {v2, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    const/4 v4, 0x2

    .line 17
    if-eqz v3, :cond_0

    .line 18
    .line 19
    const/4 v3, 0x4

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move v3, v4

    .line 22
    :goto_0
    or-int v3, p2, v3

    .line 23
    .line 24
    and-int/lit8 v3, v3, 0x3

    .line 25
    .line 26
    if-ne v3, v4, :cond_2

    .line 27
    .line 28
    invoke-virtual {v2}, Lz0/q;->j()Z

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    if-nez v3, :cond_1

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_1
    invoke-virtual {v2}, Lz0/q;->I()V

    .line 36
    .line 37
    .line 38
    move-object v3, v2

    .line 39
    goto/16 :goto_5

    .line 40
    .line 41
    :cond_2
    :goto_1
    sget-object v3, LO0/i$a;->a:LO0/i$a;

    .line 42
    .line 43
    const/high16 v4, 0x3f800000    # 1.0f

    .line 44
    .line 45
    invoke-static {v3, v4}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 46
    .line 47
    .line 48
    move-result-object v4

    .line 49
    const v5, 0x7f070585

    .line 50
    .line 51
    .line 52
    invoke-static {v2, v5}, LE1/M;->f(Lz0/n;I)F

    .line 53
    .line 54
    .line 55
    move-result v5

    .line 56
    const v6, 0x7f070586

    .line 57
    .line 58
    .line 59
    invoke-static {v2, v6}, LE1/M;->f(Lz0/n;I)F

    .line 60
    .line 61
    .line 62
    move-result v6

    .line 63
    invoke-static {v4, v5, v6}, LS/O0;->g(LO0/i;FF)LO0/i;

    .line 64
    .line 65
    .line 66
    move-result-object v4

    .line 67
    sget-object v5, LS/e;->c:LS/e$l;

    .line 68
    .line 69
    sget-object v6, LO0/c$a;->m:LO0/e$a;

    .line 70
    .line 71
    const/4 v7, 0x0

    .line 72
    invoke-static {v5, v6, v2, v7}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 73
    .line 74
    .line 75
    move-result-object v5

    .line 76
    iget-wide v8, v2, Lz0/q;->T:J

    .line 77
    .line 78
    invoke-static {v8, v9}, Ljava/lang/Long;->hashCode(J)I

    .line 79
    .line 80
    .line 81
    move-result v6

    .line 82
    invoke-virtual {v2}, Lz0/q;->T()Lz0/J0;

    .line 83
    .line 84
    .line 85
    move-result-object v8

    .line 86
    invoke-static {v4, v2}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 87
    .line 88
    .line 89
    move-result-object v4

    .line 90
    sget-object v9, Lo1/g;->I:Lo1/g$a;

    .line 91
    .line 92
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 93
    .line 94
    .line 95
    sget-object v9, Lo1/g$a;->b:Lo1/E$a;

    .line 96
    .line 97
    invoke-virtual {v2}, Lz0/q;->G()V

    .line 98
    .line 99
    .line 100
    iget-boolean v10, v2, Lz0/q;->S:Z

    .line 101
    .line 102
    if-eqz v10, :cond_3

    .line 103
    .line 104
    invoke-virtual {v2, v9}, Lz0/q;->H(Loi/a;)V

    .line 105
    .line 106
    .line 107
    goto :goto_2

    .line 108
    :cond_3
    invoke-virtual {v2}, Lz0/q;->r()V

    .line 109
    .line 110
    .line 111
    :goto_2
    sget-object v9, Lo1/g$a;->f:Lo1/g$a$c;

    .line 112
    .line 113
    invoke-static {v5, v9, v2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 114
    .line 115
    .line 116
    sget-object v5, Lo1/g$a;->e:Lo1/g$a$e;

    .line 117
    .line 118
    invoke-static {v8, v5, v2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 119
    .line 120
    .line 121
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 122
    .line 123
    .line 124
    move-result-object v5

    .line 125
    sget-object v6, Lo1/g$a;->g:Lo1/g$a$b;

    .line 126
    .line 127
    invoke-static {v2, v5, v6}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 128
    .line 129
    .line 130
    sget-object v5, Lo1/g$a;->h:Lo1/g$a$a;

    .line 131
    .line 132
    invoke-static {v2, v5}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 133
    .line 134
    .line 135
    sget-object v5, Lo1/g$a;->d:Lo1/g$a$d;

    .line 136
    .line 137
    invoke-static {v4, v5, v2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 138
    .line 139
    .line 140
    const v4, -0x2dfb408f

    .line 141
    .line 142
    .line 143
    invoke-virtual {v2, v4}, Lz0/q;->P(I)V

    .line 144
    .line 145
    .line 146
    iget-object v4, v0, LSa/d0;->a:Ljava/lang/String;

    .line 147
    .line 148
    iget-object v5, v0, LSa/d0;->b:Ljava/lang/String;

    .line 149
    .line 150
    filled-new-array {v4, v5}, [Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v4

    .line 154
    invoke-static {v4}, Lbi/n;->P([Ljava/lang/Object;)Ljava/util/List;

    .line 155
    .line 156
    .line 157
    move-result-object v4

    .line 158
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 159
    .line 160
    .line 161
    move-result-object v28

    .line 162
    :goto_3
    invoke-interface/range {v28 .. v28}, Ljava/util/Iterator;->hasNext()Z

    .line 163
    .line 164
    .line 165
    move-result v4

    .line 166
    if-eqz v4, :cond_4

    .line 167
    .line 168
    invoke-interface/range {v28 .. v28}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    move-result-object v4

    .line 172
    check-cast v4, Ljava/lang/String;

    .line 173
    .line 174
    sget-object v5, LRb/n;->e:Lz0/E1;

    .line 175
    .line 176
    invoke-virtual {v2, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 177
    .line 178
    .line 179
    move-result-object v5

    .line 180
    check-cast v5, Lbc/g;

    .line 181
    .line 182
    iget-object v5, v5, Lbc/g;->l:Lg8/a;

    .line 183
    .line 184
    invoke-virtual {v5, v2}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 185
    .line 186
    .line 187
    move-result-object v23

    .line 188
    sget-object v5, LRb/n;->d:Lz0/E1;

    .line 189
    .line 190
    invoke-virtual {v2, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 191
    .line 192
    .line 193
    move-result-object v5

    .line 194
    check-cast v5, Lbc/a;

    .line 195
    .line 196
    iget-wide v5, v5, Lbc/a;->z:J

    .line 197
    .line 198
    const/16 v22, 0x0

    .line 199
    .line 200
    const/16 v25, 0x0

    .line 201
    .line 202
    move-object v8, v3

    .line 203
    move-object v3, v4

    .line 204
    const/4 v4, 0x0

    .line 205
    move v10, v7

    .line 206
    move-object v9, v8

    .line 207
    const-wide/16 v7, 0x0

    .line 208
    .line 209
    move-object v11, v9

    .line 210
    const/4 v9, 0x0

    .line 211
    move v12, v10

    .line 212
    const/4 v10, 0x0

    .line 213
    move-object v13, v11

    .line 214
    const/4 v11, 0x0

    .line 215
    move v15, v12

    .line 216
    move-object v14, v13

    .line 217
    const-wide/16 v12, 0x0

    .line 218
    .line 219
    move-object/from16 v16, v14

    .line 220
    .line 221
    const/4 v14, 0x0

    .line 222
    move/from16 v17, v15

    .line 223
    .line 224
    const/4 v15, 0x0

    .line 225
    move-object/from16 v18, v16

    .line 226
    .line 227
    move/from16 v19, v17

    .line 228
    .line 229
    const-wide/16 v16, 0x0

    .line 230
    .line 231
    move-object/from16 v20, v18

    .line 232
    .line 233
    const/16 v18, 0x0

    .line 234
    .line 235
    move/from16 v21, v19

    .line 236
    .line 237
    const/16 v19, 0x0

    .line 238
    .line 239
    move-object/from16 v24, v20

    .line 240
    .line 241
    const/16 v20, 0x0

    .line 242
    .line 243
    move/from16 v26, v21

    .line 244
    .line 245
    const/16 v21, 0x0

    .line 246
    .line 247
    move/from16 v27, v26

    .line 248
    .line 249
    const/16 v26, 0x0

    .line 250
    .line 251
    move/from16 v29, v27

    .line 252
    .line 253
    const v27, 0x1fffa

    .line 254
    .line 255
    .line 256
    move-object/from16 v1, v24

    .line 257
    .line 258
    move-object/from16 v24, v2

    .line 259
    .line 260
    move-object v2, v1

    .line 261
    move/from16 v1, v29

    .line 262
    .line 263
    invoke-static/range {v3 .. v27}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 264
    .line 265
    .line 266
    move v7, v1

    .line 267
    move-object v3, v2

    .line 268
    move-object/from16 v2, v24

    .line 269
    .line 270
    goto :goto_3

    .line 271
    :cond_4
    move-object v1, v3

    .line 272
    move-object v3, v2

    .line 273
    move-object v2, v1

    .line 274
    move v1, v7

    .line 275
    invoke-virtual {v3, v1}, Lz0/q;->Y(Z)V

    .line 276
    .line 277
    .line 278
    const v4, -0x2dfb1b7d

    .line 279
    .line 280
    .line 281
    invoke-virtual {v3, v4}, Lz0/q;->P(I)V

    .line 282
    .line 283
    .line 284
    iget-object v4, v0, LSa/d0;->c:Ljava/lang/String;

    .line 285
    .line 286
    iget-object v5, v0, LSa/d0;->d:Ljava/lang/String;

    .line 287
    .line 288
    filled-new-array {v4, v5}, [Ljava/lang/String;

    .line 289
    .line 290
    .line 291
    move-result-object v4

    .line 292
    invoke-static {v4}, Lbi/n;->P([Ljava/lang/Object;)Ljava/util/List;

    .line 293
    .line 294
    .line 295
    move-result-object v4

    .line 296
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 297
    .line 298
    .line 299
    move-result-object v28

    .line 300
    :goto_4
    invoke-interface/range {v28 .. v28}, Ljava/util/Iterator;->hasNext()Z

    .line 301
    .line 302
    .line 303
    move-result v4

    .line 304
    if-eqz v4, :cond_5

    .line 305
    .line 306
    invoke-interface/range {v28 .. v28}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 307
    .line 308
    .line 309
    move-result-object v4

    .line 310
    check-cast v4, Ljava/lang/String;

    .line 311
    .line 312
    const v5, 0x7f0705a7

    .line 313
    .line 314
    .line 315
    invoke-static {v3, v5}, LE1/M;->f(Lz0/n;I)F

    .line 316
    .line 317
    .line 318
    move-result v5

    .line 319
    invoke-static {v2, v5}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 320
    .line 321
    .line 322
    move-result-object v5

    .line 323
    invoke-static {v5, v3}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 324
    .line 325
    .line 326
    sget-object v5, LRb/n;->e:Lz0/E1;

    .line 327
    .line 328
    invoke-virtual {v3, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 329
    .line 330
    .line 331
    move-result-object v5

    .line 332
    check-cast v5, Lbc/g;

    .line 333
    .line 334
    iget-object v5, v5, Lbc/g;->w:Lg8/a;

    .line 335
    .line 336
    invoke-virtual {v5, v3}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 337
    .line 338
    .line 339
    move-result-object v23

    .line 340
    sget-object v5, LRb/n;->d:Lz0/E1;

    .line 341
    .line 342
    invoke-virtual {v3, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 343
    .line 344
    .line 345
    move-result-object v5

    .line 346
    check-cast v5, Lbc/a;

    .line 347
    .line 348
    iget-wide v5, v5, Lbc/a;->A:J

    .line 349
    .line 350
    const/16 v22, 0x0

    .line 351
    .line 352
    const/16 v25, 0x0

    .line 353
    .line 354
    move-object/from16 v24, v3

    .line 355
    .line 356
    move-object v3, v4

    .line 357
    const/4 v4, 0x0

    .line 358
    const-wide/16 v7, 0x0

    .line 359
    .line 360
    const/4 v9, 0x0

    .line 361
    const/4 v10, 0x0

    .line 362
    const/4 v11, 0x0

    .line 363
    const-wide/16 v12, 0x0

    .line 364
    .line 365
    const/4 v14, 0x0

    .line 366
    const/4 v15, 0x0

    .line 367
    const-wide/16 v16, 0x0

    .line 368
    .line 369
    const/16 v18, 0x0

    .line 370
    .line 371
    const/16 v19, 0x0

    .line 372
    .line 373
    const/16 v20, 0x0

    .line 374
    .line 375
    const/16 v21, 0x0

    .line 376
    .line 377
    const/16 v26, 0x0

    .line 378
    .line 379
    const v27, 0x1fffa

    .line 380
    .line 381
    .line 382
    invoke-static/range {v3 .. v27}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 383
    .line 384
    .line 385
    move-object/from16 v3, v24

    .line 386
    .line 387
    goto :goto_4

    .line 388
    :cond_5
    invoke-virtual {v3, v1}, Lz0/q;->Y(Z)V

    .line 389
    .line 390
    .line 391
    const/4 v1, 0x1

    .line 392
    invoke-virtual {v3, v1}, Lz0/q;->Y(Z)V

    .line 393
    .line 394
    .line 395
    :goto_5
    invoke-virtual {v3}, Lz0/q;->a0()Lz0/S0;

    .line 396
    .line 397
    .line 398
    move-result-object v1

    .line 399
    if-eqz v1, :cond_6

    .line 400
    .line 401
    new-instance v2, Lcom/apple/android/music/settings2/fragment/a;

    .line 402
    .line 403
    move/from16 v3, p2

    .line 404
    .line 405
    invoke-direct {v2, v0, v3}, Lcom/apple/android/music/settings2/fragment/a;-><init>(LSa/d0;I)V

    .line 406
    .line 407
    .line 408
    iput-object v2, v1, Lz0/S0;->d:Loi/p;

    .line 409
    .line 410
    :cond_6
    return-void
.end method
