.class public final Lb0/Z;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Lm0/q;ZLH0/h;Lz0/n;I)V
    .locals 4

    .line 1
    const v0, -0x55fea7a6

    .line 2
    .line 3
    .line 4
    invoke-interface {p3, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object p3

    .line 8
    and-int/lit8 v0, p4, 0x6

    .line 9
    .line 10
    if-nez v0, :cond_1

    .line 11
    .line 12
    invoke-virtual {p3, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    const/4 v0, 0x4

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v0, 0x2

    .line 21
    :goto_0
    or-int/2addr v0, p4

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    move v0, p4

    .line 24
    :goto_1
    and-int/lit8 v1, p4, 0x30

    .line 25
    .line 26
    if-nez v1, :cond_3

    .line 27
    .line 28
    invoke-virtual {p3, p1}, Lz0/q;->c(Z)Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_2

    .line 33
    .line 34
    const/16 v1, 0x20

    .line 35
    .line 36
    goto :goto_2

    .line 37
    :cond_2
    const/16 v1, 0x10

    .line 38
    .line 39
    :goto_2
    or-int/2addr v0, v1

    .line 40
    :cond_3
    and-int/lit16 v1, p4, 0x180

    .line 41
    .line 42
    if-nez v1, :cond_5

    .line 43
    .line 44
    invoke-virtual {p3, p2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    if-eqz v1, :cond_4

    .line 49
    .line 50
    const/16 v1, 0x100

    .line 51
    .line 52
    goto :goto_3

    .line 53
    :cond_4
    const/16 v1, 0x80

    .line 54
    .line 55
    :goto_3
    or-int/2addr v0, v1

    .line 56
    :cond_5
    and-int/lit16 v1, v0, 0x93

    .line 57
    .line 58
    const/16 v2, 0x92

    .line 59
    .line 60
    const/4 v3, 0x0

    .line 61
    if-eq v1, v2, :cond_6

    .line 62
    .line 63
    const/4 v1, 0x1

    .line 64
    goto :goto_4

    .line 65
    :cond_6
    move v1, v3

    .line 66
    :goto_4
    and-int/lit8 v2, v0, 0x1

    .line 67
    .line 68
    invoke-virtual {p3, v2, v1}, Lz0/q;->s(IZ)Z

    .line 69
    .line 70
    .line 71
    move-result v1

    .line 72
    if-eqz v1, :cond_a

    .line 73
    .line 74
    const v1, -0x4d742d1b

    .line 75
    .line 76
    .line 77
    invoke-virtual {p3, v1}, Lz0/q;->P(I)V

    .line 78
    .line 79
    .line 80
    if-eqz p1, :cond_9

    .line 81
    .line 82
    const v1, -0x4d7380ab

    .line 83
    .line 84
    .line 85
    invoke-virtual {p3, v1}, Lz0/q;->P(I)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {p3, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 89
    .line 90
    .line 91
    move-result v1

    .line 92
    invoke-virtual {p3}, Lz0/q;->A()Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v2

    .line 96
    if-nez v1, :cond_7

    .line 97
    .line 98
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 99
    .line 100
    if-ne v2, v1, :cond_8

    .line 101
    .line 102
    :cond_7
    new-instance v2, Lb0/Y;

    .line 103
    .line 104
    const/4 v1, 0x0

    .line 105
    invoke-direct {v2, p0, v1}, Lb0/Y;-><init>(Lm0/q;Lkotlin/coroutines/Continuation;)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {p3, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 109
    .line 110
    .line 111
    :cond_8
    check-cast v2, Loi/p;

    .line 112
    .line 113
    invoke-static {v2}, Lh0/i;->a(Loi/p;)LO0/i;

    .line 114
    .line 115
    .line 116
    move-result-object v1

    .line 117
    invoke-virtual {p3, v3}, Lz0/q;->Y(Z)V

    .line 118
    .line 119
    .line 120
    goto :goto_5

    .line 121
    :cond_9
    const v1, -0x4d6aab00

    .line 122
    .line 123
    .line 124
    invoke-virtual {p3, v1}, Lz0/q;->P(I)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {p3, v3}, Lz0/q;->Y(Z)V

    .line 128
    .line 129
    .line 130
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 131
    .line 132
    :goto_5
    shr-int/lit8 v0, v0, 0x3

    .line 133
    .line 134
    and-int/lit8 v0, v0, 0x70

    .line 135
    .line 136
    invoke-static {v1, p2, p3, v0}, Lg0/u;->b(LO0/i;LH0/h;Lz0/n;I)V

    .line 137
    .line 138
    .line 139
    invoke-virtual {p3, v3}, Lz0/q;->Y(Z)V

    .line 140
    .line 141
    .line 142
    goto :goto_6

    .line 143
    :cond_a
    invoke-virtual {p3}, Lz0/q;->I()V

    .line 144
    .line 145
    .line 146
    :goto_6
    invoke-virtual {p3}, Lz0/q;->a0()Lz0/S0;

    .line 147
    .line 148
    .line 149
    move-result-object p3

    .line 150
    if-eqz p3, :cond_b

    .line 151
    .line 152
    new-instance v0, Lb0/W;

    .line 153
    .line 154
    invoke-direct {v0, p0, p1, p2, p4}, Lb0/W;-><init>(Lm0/q;ZLH0/h;I)V

    .line 155
    .line 156
    .line 157
    iput-object v0, p3, Lz0/S0;->d:Loi/p;

    .line 158
    .line 159
    :cond_b
    return-void
.end method

.method public static final b(Lp0/p0;LH0/h;Lz0/n;I)V
    .locals 8

    .line 1
    const v0, 0x5b67725a

    .line 2
    .line 3
    .line 4
    invoke-interface {p2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object p2

    .line 8
    and-int/lit8 v0, p3, 0x6

    .line 9
    .line 10
    if-nez v0, :cond_1

    .line 11
    .line 12
    invoke-virtual {p2, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    const/4 v0, 0x4

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v0, 0x2

    .line 21
    :goto_0
    or-int/2addr v0, p3

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    move v0, p3

    .line 24
    :goto_1
    and-int/lit8 v1, p3, 0x30

    .line 25
    .line 26
    if-nez v1, :cond_3

    .line 27
    .line 28
    invoke-virtual {p2, p1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_2

    .line 33
    .line 34
    const/16 v1, 0x20

    .line 35
    .line 36
    goto :goto_2

    .line 37
    :cond_2
    const/16 v1, 0x10

    .line 38
    .line 39
    :goto_2
    or-int/2addr v0, v1

    .line 40
    :cond_3
    and-int/lit8 v1, v0, 0x13

    .line 41
    .line 42
    const/16 v2, 0x12

    .line 43
    .line 44
    const/4 v3, 0x0

    .line 45
    if-eq v1, v2, :cond_4

    .line 46
    .line 47
    const/4 v1, 0x1

    .line 48
    goto :goto_3

    .line 49
    :cond_4
    move v1, v3

    .line 50
    :goto_3
    and-int/lit8 v2, v0, 0x1

    .line 51
    .line 52
    invoke-virtual {p2, v2, v1}, Lz0/q;->s(IZ)Z

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    if-eqz v1, :cond_6

    .line 57
    .line 58
    const v1, -0x34c94080

    .line 59
    .line 60
    .line 61
    invoke-virtual {p2, v1}, Lz0/q;->P(I)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p0}, Lp0/p0;->k()Z

    .line 65
    .line 66
    .line 67
    move-result v1

    .line 68
    if-nez v1, :cond_5

    .line 69
    .line 70
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 71
    .line 72
    goto :goto_4

    .line 73
    :cond_5
    new-instance v1, Lp0/h0;

    .line 74
    .line 75
    const/4 v2, 0x0

    .line 76
    invoke-direct {v1, p0, v2}, Lp0/h0;-><init>(Lp0/p0;Lkotlin/coroutines/Continuation;)V

    .line 77
    .line 78
    .line 79
    invoke-static {v1}, Lh0/i;->a(Loi/p;)LO0/i;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    iget-object v4, p0, Lp0/p0;->z:Lh0/q;

    .line 84
    .line 85
    new-instance v5, Lp0/i0;

    .line 86
    .line 87
    invoke-direct {v5, p0, v2}, Lp0/i0;-><init>(Lp0/p0;Lkotlin/coroutines/Continuation;)V

    .line 88
    .line 89
    .line 90
    new-instance v6, Lp0/j0;

    .line 91
    .line 92
    invoke-direct {v6, p0, v2}, Lp0/j0;-><init>(Lp0/p0;Lkotlin/coroutines/Continuation;)V

    .line 93
    .line 94
    .line 95
    new-instance v2, Lbb/a;

    .line 96
    .line 97
    const/4 v7, 0x5

    .line 98
    invoke-direct {v2, p0, v7}, Lbb/a;-><init>(Ljava/lang/Object;I)V

    .line 99
    .line 100
    .line 101
    invoke-static {v1, v4, v5, v6, v2}, Lh0/m;->a(LO0/i;Lh0/q;Lp0/i0;Lp0/j0;Lbb/a;)LO0/i;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    :goto_4
    and-int/lit8 v0, v0, 0x70

    .line 106
    .line 107
    invoke-static {v1, p1, p2, v0}, Lg0/u;->b(LO0/i;LH0/h;Lz0/n;I)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {p2, v3}, Lz0/q;->Y(Z)V

    .line 111
    .line 112
    .line 113
    goto :goto_5

    .line 114
    :cond_6
    invoke-virtual {p2}, Lz0/q;->I()V

    .line 115
    .line 116
    .line 117
    :goto_5
    invoke-virtual {p2}, Lz0/q;->a0()Lz0/S0;

    .line 118
    .line 119
    .line 120
    move-result-object p2

    .line 121
    if-eqz p2, :cond_7

    .line 122
    .line 123
    new-instance v0, Lb0/X;

    .line 124
    .line 125
    invoke-direct {v0, p0, p1, p3}, Lb0/X;-><init>(Lp0/p0;LH0/h;I)V

    .line 126
    .line 127
    .line 128
    iput-object v0, p2, Lz0/S0;->d:Loi/p;

    .line 129
    .line 130
    :cond_7
    return-void
.end method
