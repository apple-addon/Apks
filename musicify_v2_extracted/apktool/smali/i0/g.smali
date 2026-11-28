.class public final Li0/g;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;Lz0/T;LH0/h;Lz0/n;I)V
    .locals 6

    .line 1
    sget-object v0, Lg0/k;->a:LH0/h;

    .line 2
    .line 3
    const v1, -0x2a95dc91

    .line 4
    .line 5
    .line 6
    invoke-interface {p3, v1}, Lz0/n;->i(I)Lz0/q;

    .line 7
    .line 8
    .line 9
    move-result-object p3

    .line 10
    and-int/lit8 v1, p4, 0x6

    .line 11
    .line 12
    if-nez v1, :cond_1

    .line 13
    .line 14
    invoke-virtual {p3, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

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
    or-int/2addr v1, p4

    .line 24
    goto :goto_1

    .line 25
    :cond_1
    move v1, p4

    .line 26
    :goto_1
    and-int/lit8 v2, p4, 0x30

    .line 27
    .line 28
    if-nez v2, :cond_3

    .line 29
    .line 30
    invoke-virtual {p3, p1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-eqz v2, :cond_2

    .line 35
    .line 36
    const/16 v2, 0x20

    .line 37
    .line 38
    goto :goto_2

    .line 39
    :cond_2
    const/16 v2, 0x10

    .line 40
    .line 41
    :goto_2
    or-int/2addr v1, v2

    .line 42
    :cond_3
    and-int/lit16 v2, p4, 0x180

    .line 43
    .line 44
    if-nez v2, :cond_5

    .line 45
    .line 46
    invoke-virtual {p3, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    if-eqz v2, :cond_4

    .line 51
    .line 52
    const/16 v2, 0x100

    .line 53
    .line 54
    goto :goto_3

    .line 55
    :cond_4
    const/16 v2, 0x80

    .line 56
    .line 57
    :goto_3
    or-int/2addr v1, v2

    .line 58
    :cond_5
    and-int/lit16 v2, p4, 0xc00

    .line 59
    .line 60
    if-nez v2, :cond_7

    .line 61
    .line 62
    invoke-virtual {p3, p2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v2

    .line 66
    if-eqz v2, :cond_6

    .line 67
    .line 68
    const/16 v2, 0x800

    .line 69
    .line 70
    goto :goto_4

    .line 71
    :cond_6
    const/16 v2, 0x400

    .line 72
    .line 73
    :goto_4
    or-int/2addr v1, v2

    .line 74
    :cond_7
    and-int/lit16 v2, v1, 0x493

    .line 75
    .line 76
    const/16 v3, 0x492

    .line 77
    .line 78
    const/4 v4, 0x1

    .line 79
    if-eq v2, v3, :cond_8

    .line 80
    .line 81
    move v2, v4

    .line 82
    goto :goto_5

    .line 83
    :cond_8
    const/4 v2, 0x0

    .line 84
    :goto_5
    and-int/lit8 v3, v1, 0x1

    .line 85
    .line 86
    invoke-virtual {p3, v3, v2}, Lz0/q;->s(IZ)Z

    .line 87
    .line 88
    .line 89
    move-result v2

    .line 90
    if-eqz v2, :cond_a

    .line 91
    .line 92
    invoke-virtual {p3}, Lz0/q;->A()Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v2

    .line 96
    sget-object v3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 97
    .line 98
    if-ne v2, v3, :cond_9

    .line 99
    .line 100
    sget-object v2, Lz0/v0;->a:Lz0/v0;

    .line 101
    .line 102
    new-instance v3, Lz0/C0;

    .line 103
    .line 104
    const/4 v5, 0x0

    .line 105
    invoke-direct {v3, v5, v2}, Lz0/s1;-><init>(Ljava/lang/Object;Lz0/t1;)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {p3, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 109
    .line 110
    .line 111
    move-object v2, v3

    .line 112
    :cond_9
    check-cast v2, Lz0/t0;

    .line 113
    .line 114
    shr-int/lit8 v1, v1, 0x6

    .line 115
    .line 116
    and-int/lit8 v1, v1, 0xe

    .line 117
    .line 118
    invoke-static {v0, p3, v1}, Li0/g;->b(LH0/h;Lz0/n;I)Li0/c;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    invoke-virtual {p1, v0}, Lz0/T;->b(Ljava/lang/Object;)Lz0/P0;

    .line 123
    .line 124
    .line 125
    move-result-object v1

    .line 126
    new-instance v3, Li0/e;

    .line 127
    .line 128
    invoke-direct {v3, p0, v2, p2, v0}, Li0/e;-><init>(LO0/i;Lz0/t0;LH0/h;Li0/c;)V

    .line 129
    .line 130
    .line 131
    const v0, 0x1059082f

    .line 132
    .line 133
    .line 134
    invoke-static {v0, v4, v3, p3}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 135
    .line 136
    .line 137
    move-result-object v0

    .line 138
    const/16 v2, 0x38

    .line 139
    .line 140
    invoke-static {v1, v0, p3, v2}, Lz0/F;->a(Lz0/P0;Loi/p;Lz0/n;I)V

    .line 141
    .line 142
    .line 143
    goto :goto_6

    .line 144
    :cond_a
    invoke-virtual {p3}, Lz0/q;->I()V

    .line 145
    .line 146
    .line 147
    :goto_6
    invoke-virtual {p3}, Lz0/q;->a0()Lz0/S0;

    .line 148
    .line 149
    .line 150
    move-result-object p3

    .line 151
    if-eqz p3, :cond_b

    .line 152
    .line 153
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/fragment/N0;

    .line 154
    .line 155
    invoke-direct {v0, p0, p1, p2, p4}, Lcom/apple/android/music/collection/mediaapi/fragment/N0;-><init>(LO0/i;Lz0/T;LH0/h;I)V

    .line 156
    .line 157
    .line 158
    iput-object v0, p3, Lz0/S0;->d:Loi/p;

    .line 159
    .line 160
    :cond_b
    return-void
.end method

.method public static final b(LH0/h;Lz0/n;I)Li0/c;
    .locals 2

    .line 1
    and-int/lit8 v0, p2, 0xe

    .line 2
    .line 3
    xor-int/lit8 v0, v0, 0x6

    .line 4
    .line 5
    const/4 v1, 0x4

    .line 6
    if-le v0, v1, :cond_0

    .line 7
    .line 8
    invoke-interface {p1, p0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    :cond_0
    and-int/lit8 p2, p2, 0x6

    .line 15
    .line 16
    if-ne p2, v1, :cond_2

    .line 17
    .line 18
    :cond_1
    const/4 p2, 0x1

    .line 19
    goto :goto_0

    .line 20
    :cond_2
    const/4 p2, 0x0

    .line 21
    :goto_0
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 26
    .line 27
    if-nez p2, :cond_3

    .line 28
    .line 29
    if-ne v0, v1, :cond_4

    .line 30
    .line 31
    :cond_3
    new-instance v0, Li0/c;

    .line 32
    .line 33
    invoke-direct {v0, p0}, Li0/c;-><init>(LH0/h;)V

    .line 34
    .line 35
    .line 36
    invoke-interface {p1, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    :cond_4
    check-cast v0, Li0/c;

    .line 40
    .line 41
    invoke-interface {p1, v0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result p0

    .line 45
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object p2

    .line 49
    if-nez p0, :cond_5

    .line 50
    .line 51
    if-ne p2, v1, :cond_6

    .line 52
    .line 53
    :cond_5
    new-instance p2, LW/n;

    .line 54
    .line 55
    const/16 p0, 0xb

    .line 56
    .line 57
    invoke-direct {p2, v0, p0}, LW/n;-><init>(Ljava/lang/Object;I)V

    .line 58
    .line 59
    .line 60
    invoke-interface {p1, p2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    :cond_6
    check-cast p2, Loi/l;

    .line 64
    .line 65
    invoke-static {v0, p2, p1}, Lz0/V;->c(Ljava/lang/Object;Loi/l;Lz0/n;)V

    .line 66
    .line 67
    .line 68
    return-object v0
.end method
