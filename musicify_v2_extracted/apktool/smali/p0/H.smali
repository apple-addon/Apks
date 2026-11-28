.class public final Lp0/H;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Lp0/d0;Lp0/l;)Lp0/D;
    .locals 5

    .line 1
    invoke-virtual {p0}, Lp0/d0;->a()Lp0/n;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lp0/n;->CROSSED:Lp0/n;

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    const/4 v3, 0x0

    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    move v0, v2

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move v0, v3

    .line 14
    :goto_0
    new-instance v1, Lp0/D;

    .line 15
    .line 16
    iget-object p0, p0, Lp0/d0;->c:Lp0/B;

    .line 17
    .line 18
    invoke-static {p0, v0, v2, v2, p1}, Lp0/H;->c(Lp0/B;ZZILp0/l;)Lp0/D$a;

    .line 19
    .line 20
    .line 21
    move-result-object v4

    .line 22
    invoke-static {p0, v0, v3, v2, p1}, Lp0/H;->c(Lp0/B;ZZILp0/l;)Lp0/D$a;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    invoke-direct {v1, v4, p0, v0}, Lp0/D;-><init>(Lp0/D$a;Lp0/D$a;Z)V

    .line 27
    .line 28
    .line 29
    return-object v1
.end method

.method public static final b(Lp0/d0;Lp0/B;Lp0/D$a;)Lp0/D$a;
    .locals 10

    .line 1
    iget-boolean v0, p0, Lp0/d0;->a:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget v1, p1, Lp0/B;->a:I

    .line 6
    .line 7
    :goto_0
    move v4, v1

    .line 8
    goto :goto_1

    .line 9
    :cond_0
    iget v1, p1, Lp0/B;->b:I

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :goto_1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    sget-object v1, Lai/m;->NONE:Lai/m;

    .line 16
    .line 17
    new-instance v2, Lp0/F;

    .line 18
    .line 19
    invoke-direct {v2, p1, v4}, Lp0/F;-><init>(Lp0/B;I)V

    .line 20
    .line 21
    .line 22
    invoke-static {v1, v2}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 23
    .line 24
    .line 25
    move-result-object v7

    .line 26
    iget v8, p1, Lp0/B;->a:I

    .line 27
    .line 28
    iget v9, p1, Lp0/B;->b:I

    .line 29
    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    move v5, v9

    .line 33
    goto :goto_2

    .line 34
    :cond_1
    move v5, v8

    .line 35
    :goto_2
    new-instance v2, Lp0/G;

    .line 36
    .line 37
    move-object v6, p0

    .line 38
    move-object v3, p1

    .line 39
    invoke-direct/range {v2 .. v7}, Lp0/G;-><init>(Lp0/B;IILp0/d0;Lai/k;)V

    .line 40
    .line 41
    .line 42
    invoke-static {v1, v2}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    iget-wide v1, p2, Lp0/D$a;->c:J

    .line 47
    .line 48
    const-wide/16 v5, 0x1

    .line 49
    .line 50
    cmp-long p1, v5, v1

    .line 51
    .line 52
    if-eqz p1, :cond_2

    .line 53
    .line 54
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    check-cast p0, Lp0/D$a;

    .line 59
    .line 60
    return-object p0

    .line 61
    :cond_2
    iget p1, v3, Lp0/B;->c:I

    .line 62
    .line 63
    if-ne v4, p1, :cond_3

    .line 64
    .line 65
    return-object p2

    .line 66
    :cond_3
    iget-object v1, v3, Lp0/B;->d:Lz1/Q;

    .line 67
    .line 68
    iget-object v2, v1, Lz1/Q;->b:Lz1/s;

    .line 69
    .line 70
    invoke-virtual {v2, p1}, Lz1/s;->d(I)I

    .line 71
    .line 72
    .line 73
    move-result v2

    .line 74
    invoke-interface {v7}, Lai/k;->getValue()Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v5

    .line 78
    check-cast v5, Ljava/lang/Number;

    .line 79
    .line 80
    invoke-virtual {v5}, Ljava/lang/Number;->intValue()I

    .line 81
    .line 82
    .line 83
    move-result v5

    .line 84
    if-eq v5, v2, :cond_4

    .line 85
    .line 86
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    check-cast p0, Lp0/D$a;

    .line 91
    .line 92
    return-object p0

    .line 93
    :cond_4
    iget p2, p2, Lp0/D$a;->b:I

    .line 94
    .line 95
    invoke-virtual {v1, p2}, Lz1/Q;->k(I)J

    .line 96
    .line 97
    .line 98
    move-result-wide v1

    .line 99
    const/4 v5, -0x1

    .line 100
    if-ne p1, v5, :cond_5

    .line 101
    .line 102
    goto :goto_5

    .line 103
    :cond_5
    if-ne v4, p1, :cond_6

    .line 104
    .line 105
    goto :goto_7

    .line 106
    :cond_6
    if-ge v8, v9, :cond_7

    .line 107
    .line 108
    sget-object v5, Lp0/n;->NOT_CROSSED:Lp0/n;

    .line 109
    .line 110
    goto :goto_3

    .line 111
    :cond_7
    if-le v8, v9, :cond_8

    .line 112
    .line 113
    sget-object v5, Lp0/n;->CROSSED:Lp0/n;

    .line 114
    .line 115
    goto :goto_3

    .line 116
    :cond_8
    sget-object v5, Lp0/n;->COLLAPSED:Lp0/n;

    .line 117
    .line 118
    :goto_3
    sget-object v6, Lp0/n;->CROSSED:Lp0/n;

    .line 119
    .line 120
    if-ne v5, v6, :cond_9

    .line 121
    .line 122
    const/4 v5, 0x1

    .line 123
    goto :goto_4

    .line 124
    :cond_9
    const/4 v5, 0x0

    .line 125
    :goto_4
    xor-int/2addr v0, v5

    .line 126
    if-eqz v0, :cond_a

    .line 127
    .line 128
    if-ge v4, p1, :cond_d

    .line 129
    .line 130
    goto :goto_5

    .line 131
    :cond_a
    if-le v4, p1, :cond_d

    .line 132
    .line 133
    :goto_5
    sget p1, Lz1/W;->c:I

    .line 134
    .line 135
    const/16 p1, 0x20

    .line 136
    .line 137
    shr-long v5, v1, p1

    .line 138
    .line 139
    long-to-int p1, v5

    .line 140
    if-eq p2, p1, :cond_c

    .line 141
    .line 142
    const-wide v5, 0xffffffffL

    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    and-long v0, v1, v5

    .line 148
    .line 149
    long-to-int p1, v0

    .line 150
    if-ne p2, p1, :cond_b

    .line 151
    .line 152
    goto :goto_6

    .line 153
    :cond_b
    invoke-virtual {v3, v4}, Lp0/B;->a(I)Lp0/D$a;

    .line 154
    .line 155
    .line 156
    move-result-object p0

    .line 157
    return-object p0

    .line 158
    :cond_c
    :goto_6
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    move-result-object p0

    .line 162
    check-cast p0, Lp0/D$a;

    .line 163
    .line 164
    return-object p0

    .line 165
    :cond_d
    :goto_7
    invoke-virtual {v3, v4}, Lp0/B;->a(I)Lp0/D$a;

    .line 166
    .line 167
    .line 168
    move-result-object p0

    .line 169
    return-object p0
.end method

.method public static final c(Lp0/B;ZZILp0/l;)Lp0/D$a;
    .locals 2

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    iget v0, p0, Lp0/B;->a:I

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget v0, p0, Lp0/B;->b:I

    .line 7
    .line 8
    :goto_0
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    if-eq p3, v1, :cond_1

    .line 13
    .line 14
    invoke-virtual {p0, v0}, Lp0/B;->a(I)Lp0/D$a;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0

    .line 19
    :cond_1
    invoke-interface {p4, p0, v0}, Lp0/l;->a(Lp0/B;I)J

    .line 20
    .line 21
    .line 22
    move-result-wide p3

    .line 23
    xor-int/2addr p1, p2

    .line 24
    if-eqz p1, :cond_2

    .line 25
    .line 26
    sget p1, Lz1/W;->c:I

    .line 27
    .line 28
    const/16 p1, 0x20

    .line 29
    .line 30
    shr-long p1, p3, p1

    .line 31
    .line 32
    :goto_1
    long-to-int p1, p1

    .line 33
    goto :goto_2

    .line 34
    :cond_2
    sget p1, Lz1/W;->c:I

    .line 35
    .line 36
    const-wide p1, 0xffffffffL

    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    and-long/2addr p1, p3

    .line 42
    goto :goto_1

    .line 43
    :goto_2
    invoke-virtual {p0, p1}, Lp0/B;->a(I)Lp0/D$a;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    return-object p0
.end method

.method public static final d(Lp0/D$a;Lp0/B;I)Lp0/D$a;
    .locals 2

    .line 1
    iget-object p1, p1, Lp0/B;->d:Lz1/Q;

    .line 2
    .line 3
    invoke-virtual {p1, p2}, Lz1/Q;->a(I)LK1/g;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-wide v0, p0, Lp0/D$a;->c:J

    .line 8
    .line 9
    new-instance p0, Lp0/D$a;

    .line 10
    .line 11
    invoke-direct {p0, p1, p2, v0, v1}, Lp0/D$a;-><init>(LK1/g;IJ)V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method

.method public static final e(Lp0/D;Lp0/d0;)Lp0/D;
    .locals 9

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    iget-object v2, p1, Lp0/d0;->c:Lp0/B;

    .line 4
    .line 5
    if-nez p0, :cond_0

    .line 6
    .line 7
    :goto_0
    move v3, v1

    .line 8
    goto :goto_4

    .line 9
    :cond_0
    iget-object v3, p0, Lp0/D;->a:Lp0/D$a;

    .line 10
    .line 11
    iget-wide v4, v3, Lp0/D$a;->c:J

    .line 12
    .line 13
    iget-object v6, p0, Lp0/D;->b:Lp0/D$a;

    .line 14
    .line 15
    iget-wide v7, v6, Lp0/D$a;->c:J

    .line 16
    .line 17
    cmp-long v4, v4, v7

    .line 18
    .line 19
    if-nez v4, :cond_2

    .line 20
    .line 21
    iget v3, v3, Lp0/D$a;->b:I

    .line 22
    .line 23
    iget v4, v6, Lp0/D$a;->b:I

    .line 24
    .line 25
    if-ne v3, v4, :cond_1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    :goto_1
    move v3, v0

    .line 29
    goto :goto_4

    .line 30
    :cond_2
    iget-boolean v4, p0, Lp0/D;->c:Z

    .line 31
    .line 32
    if-eqz v4, :cond_3

    .line 33
    .line 34
    move-object v5, v3

    .line 35
    goto :goto_2

    .line 36
    :cond_3
    move-object v5, v6

    .line 37
    :goto_2
    iget v5, v5, Lp0/D$a;->b:I

    .line 38
    .line 39
    if-eqz v5, :cond_4

    .line 40
    .line 41
    :goto_3
    goto :goto_1

    .line 42
    :cond_4
    if-eqz v4, :cond_5

    .line 43
    .line 44
    move-object v3, v6

    .line 45
    :cond_5
    iget-object v4, v2, Lp0/B;->d:Lz1/Q;

    .line 46
    .line 47
    iget-object v4, v4, Lz1/Q;->a:Lz1/P;

    .line 48
    .line 49
    iget-object v4, v4, Lz1/P;->a:Lz1/c;

    .line 50
    .line 51
    iget-object v4, v4, Lz1/c;->b:Ljava/lang/String;

    .line 52
    .line 53
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 54
    .line 55
    .line 56
    move-result v4

    .line 57
    iget v3, v3, Lp0/D$a;->b:I

    .line 58
    .line 59
    if-eq v4, v3, :cond_6

    .line 60
    .line 61
    goto :goto_3

    .line 62
    :cond_6
    new-instance v3, Lkotlin/jvm/internal/B;

    .line 63
    .line 64
    invoke-direct {v3}, Lkotlin/jvm/internal/B;-><init>()V

    .line 65
    .line 66
    .line 67
    iput-boolean v1, v3, Lkotlin/jvm/internal/B;->a:Z

    .line 68
    .line 69
    goto :goto_0

    .line 70
    :goto_4
    if-nez v3, :cond_7

    .line 71
    .line 72
    goto/16 :goto_7

    .line 73
    .line 74
    :cond_7
    iget-object v3, v2, Lp0/B;->d:Lz1/Q;

    .line 75
    .line 76
    iget-object v3, v3, Lz1/Q;->a:Lz1/P;

    .line 77
    .line 78
    iget-object v3, v3, Lz1/P;->a:Lz1/c;

    .line 79
    .line 80
    iget-object v3, v3, Lz1/c;->b:Ljava/lang/String;

    .line 81
    .line 82
    iget-object v4, p1, Lp0/d0;->b:Lp0/D;

    .line 83
    .line 84
    if-eqz v4, :cond_11

    .line 85
    .line 86
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 87
    .line 88
    .line 89
    move-result v3

    .line 90
    if-nez v3, :cond_8

    .line 91
    .line 92
    move v3, v1

    .line 93
    goto :goto_5

    .line 94
    :cond_8
    move v3, v0

    .line 95
    :goto_5
    if-eqz v3, :cond_9

    .line 96
    .line 97
    goto/16 :goto_7

    .line 98
    .line 99
    :cond_9
    iget-object v3, v2, Lp0/B;->d:Lz1/Q;

    .line 100
    .line 101
    iget-object v3, v3, Lz1/Q;->a:Lz1/P;

    .line 102
    .line 103
    iget-object v3, v3, Lz1/P;->a:Lz1/c;

    .line 104
    .line 105
    iget-object v3, v3, Lz1/c;->b:Ljava/lang/String;

    .line 106
    .line 107
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 108
    .line 109
    .line 110
    move-result v5

    .line 111
    const/4 v6, 0x2

    .line 112
    const/4 v7, 0x0

    .line 113
    iget-boolean p1, p1, Lp0/d0;->a:Z

    .line 114
    .line 115
    iget v8, v2, Lp0/B;->a:I

    .line 116
    .line 117
    if-nez v8, :cond_b

    .line 118
    .line 119
    invoke-static {v0, v3}, LFi/i;->g(ILjava/lang/String;)I

    .line 120
    .line 121
    .line 122
    move-result v3

    .line 123
    if-eqz p1, :cond_a

    .line 124
    .line 125
    iget-object p1, p0, Lp0/D;->a:Lp0/D$a;

    .line 126
    .line 127
    invoke-static {p1, v2, v3}, Lp0/H;->d(Lp0/D$a;Lp0/B;I)Lp0/D$a;

    .line 128
    .line 129
    .line 130
    move-result-object p1

    .line 131
    invoke-static {p0, p1, v7, v1, v6}, Lp0/D;->a(Lp0/D;Lp0/D$a;Lp0/D$a;ZI)Lp0/D;

    .line 132
    .line 133
    .line 134
    move-result-object p0

    .line 135
    return-object p0

    .line 136
    :cond_a
    iget-object p1, p0, Lp0/D;->b:Lp0/D$a;

    .line 137
    .line 138
    invoke-static {p1, v2, v3}, Lp0/H;->d(Lp0/D$a;Lp0/B;I)Lp0/D$a;

    .line 139
    .line 140
    .line 141
    move-result-object p1

    .line 142
    invoke-static {p0, v7, p1, v0, v1}, Lp0/D;->a(Lp0/D;Lp0/D$a;Lp0/D$a;ZI)Lp0/D;

    .line 143
    .line 144
    .line 145
    move-result-object p0

    .line 146
    return-object p0

    .line 147
    :cond_b
    if-ne v8, v5, :cond_d

    .line 148
    .line 149
    invoke-static {v5, v3}, LFi/i;->h(ILjava/lang/String;)I

    .line 150
    .line 151
    .line 152
    move-result v3

    .line 153
    if-eqz p1, :cond_c

    .line 154
    .line 155
    iget-object p1, p0, Lp0/D;->a:Lp0/D$a;

    .line 156
    .line 157
    invoke-static {p1, v2, v3}, Lp0/H;->d(Lp0/D$a;Lp0/B;I)Lp0/D$a;

    .line 158
    .line 159
    .line 160
    move-result-object p1

    .line 161
    invoke-static {p0, p1, v7, v0, v6}, Lp0/D;->a(Lp0/D;Lp0/D$a;Lp0/D$a;ZI)Lp0/D;

    .line 162
    .line 163
    .line 164
    move-result-object p0

    .line 165
    return-object p0

    .line 166
    :cond_c
    iget-object p1, p0, Lp0/D;->b:Lp0/D$a;

    .line 167
    .line 168
    invoke-static {p1, v2, v3}, Lp0/H;->d(Lp0/D$a;Lp0/B;I)Lp0/D$a;

    .line 169
    .line 170
    .line 171
    move-result-object p1

    .line 172
    invoke-static {p0, v7, p1, v1, v1}, Lp0/D;->a(Lp0/D;Lp0/D$a;Lp0/D$a;ZI)Lp0/D;

    .line 173
    .line 174
    .line 175
    move-result-object p0

    .line 176
    return-object p0

    .line 177
    :cond_d
    if-eqz v4, :cond_e

    .line 178
    .line 179
    iget-boolean v4, v4, Lp0/D;->c:Z

    .line 180
    .line 181
    if-ne v4, v1, :cond_e

    .line 182
    .line 183
    move v0, v1

    .line 184
    :cond_e
    xor-int v4, p1, v0

    .line 185
    .line 186
    if-eqz v4, :cond_f

    .line 187
    .line 188
    invoke-static {v8, v3}, LFi/i;->h(ILjava/lang/String;)I

    .line 189
    .line 190
    .line 191
    move-result v3

    .line 192
    goto :goto_6

    .line 193
    :cond_f
    invoke-static {v8, v3}, LFi/i;->g(ILjava/lang/String;)I

    .line 194
    .line 195
    .line 196
    move-result v3

    .line 197
    :goto_6
    if-eqz p1, :cond_10

    .line 198
    .line 199
    iget-object p1, p0, Lp0/D;->a:Lp0/D$a;

    .line 200
    .line 201
    invoke-static {p1, v2, v3}, Lp0/H;->d(Lp0/D$a;Lp0/B;I)Lp0/D$a;

    .line 202
    .line 203
    .line 204
    move-result-object p1

    .line 205
    invoke-static {p0, p1, v7, v0, v6}, Lp0/D;->a(Lp0/D;Lp0/D$a;Lp0/D$a;ZI)Lp0/D;

    .line 206
    .line 207
    .line 208
    move-result-object p0

    .line 209
    return-object p0

    .line 210
    :cond_10
    iget-object p1, p0, Lp0/D;->b:Lp0/D$a;

    .line 211
    .line 212
    invoke-static {p1, v2, v3}, Lp0/H;->d(Lp0/D$a;Lp0/B;I)Lp0/D$a;

    .line 213
    .line 214
    .line 215
    move-result-object p1

    .line 216
    invoke-static {p0, v7, p1, v0, v1}, Lp0/D;->a(Lp0/D;Lp0/D$a;Lp0/D$a;ZI)Lp0/D;

    .line 217
    .line 218
    .line 219
    move-result-object p0

    .line 220
    :cond_11
    :goto_7
    return-object p0
.end method
