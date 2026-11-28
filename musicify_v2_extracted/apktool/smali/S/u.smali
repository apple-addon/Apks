.class public final LS/u;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;LO0/e;LH0/h;Lz0/n;II)V
    .locals 10

    .line 1
    const v0, 0x16a877ea

    .line 2
    .line 3
    .line 4
    invoke-interface {p3, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    and-int/lit8 v1, p5, 0x1

    .line 9
    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    or-int/lit8 v2, p4, 0x6

    .line 13
    .line 14
    goto :goto_1

    .line 15
    :cond_0
    and-int/lit8 v2, p4, 0x6

    .line 16
    .line 17
    if-nez v2, :cond_2

    .line 18
    .line 19
    invoke-virtual {v0, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    if-eqz v2, :cond_1

    .line 24
    .line 25
    const/4 v2, 0x4

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    const/4 v2, 0x2

    .line 28
    :goto_0
    or-int/2addr v2, p4

    .line 29
    goto :goto_1

    .line 30
    :cond_2
    move v2, p4

    .line 31
    :goto_1
    and-int/lit8 v3, p5, 0x2

    .line 32
    .line 33
    if-eqz v3, :cond_3

    .line 34
    .line 35
    or-int/lit8 v2, v2, 0x30

    .line 36
    .line 37
    goto :goto_3

    .line 38
    :cond_3
    and-int/lit8 v5, p4, 0x30

    .line 39
    .line 40
    if-nez v5, :cond_5

    .line 41
    .line 42
    invoke-virtual {v0, p1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v5

    .line 46
    if-eqz v5, :cond_4

    .line 47
    .line 48
    const/16 v5, 0x20

    .line 49
    .line 50
    goto :goto_2

    .line 51
    :cond_4
    const/16 v5, 0x10

    .line 52
    .line 53
    :goto_2
    or-int/2addr v2, v5

    .line 54
    :cond_5
    :goto_3
    or-int/lit16 v2, v2, 0x180

    .line 55
    .line 56
    and-int/lit16 v5, p4, 0xc00

    .line 57
    .line 58
    const/16 v6, 0x800

    .line 59
    .line 60
    if-nez v5, :cond_7

    .line 61
    .line 62
    invoke-virtual {v0, p2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v5

    .line 66
    if-eqz v5, :cond_6

    .line 67
    .line 68
    move v5, v6

    .line 69
    goto :goto_4

    .line 70
    :cond_6
    const/16 v5, 0x400

    .line 71
    .line 72
    :goto_4
    or-int/2addr v2, v5

    .line 73
    :cond_7
    and-int/lit16 v5, v2, 0x493

    .line 74
    .line 75
    const/16 v7, 0x492

    .line 76
    .line 77
    const/4 v8, 0x0

    .line 78
    const/4 v9, 0x1

    .line 79
    if-eq v5, v7, :cond_8

    .line 80
    .line 81
    move v5, v9

    .line 82
    goto :goto_5

    .line 83
    :cond_8
    move v5, v8

    .line 84
    :goto_5
    and-int/lit8 v7, v2, 0x1

    .line 85
    .line 86
    invoke-virtual {v0, v7, v5}, Lz0/q;->s(IZ)Z

    .line 87
    .line 88
    .line 89
    move-result v5

    .line 90
    if-eqz v5, :cond_e

    .line 91
    .line 92
    if-eqz v1, :cond_9

    .line 93
    .line 94
    sget-object p0, LO0/i$a;->a:LO0/i$a;

    .line 95
    .line 96
    :cond_9
    if-eqz v3, :cond_a

    .line 97
    .line 98
    sget-object p1, LO0/c$a;->a:LO0/e;

    .line 99
    .line 100
    :cond_a
    invoke-static {p1, v8}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    and-int/lit16 v3, v2, 0x1c00

    .line 105
    .line 106
    if-ne v3, v6, :cond_b

    .line 107
    .line 108
    goto :goto_6

    .line 109
    :cond_b
    move v9, v8

    .line 110
    :goto_6
    invoke-virtual {v0, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    move-result v3

    .line 114
    or-int/2addr v3, v9

    .line 115
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object v5

    .line 119
    if-nez v3, :cond_c

    .line 120
    .line 121
    sget-object v3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 122
    .line 123
    if-ne v5, v3, :cond_d

    .line 124
    .line 125
    :cond_c
    new-instance v5, LS/r;

    .line 126
    .line 127
    invoke-direct {v5, v1, p2}, LS/r;-><init>(Lm1/a0;LH0/h;)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {v0, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 131
    .line 132
    .line 133
    :cond_d
    check-cast v5, Loi/p;

    .line 134
    .line 135
    and-int/lit8 v1, v2, 0xe

    .line 136
    .line 137
    invoke-static {p0, v5, v0, v1, v8}, Lm1/K0;->a(LO0/i;Loi/p;Lz0/n;II)V

    .line 138
    .line 139
    .line 140
    :goto_7
    move-object v1, p0

    .line 141
    move-object v2, p1

    .line 142
    goto :goto_8

    .line 143
    :cond_e
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 144
    .line 145
    .line 146
    goto :goto_7

    .line 147
    :goto_8
    invoke-virtual {v0}, Lz0/q;->a0()Lz0/S0;

    .line 148
    .line 149
    .line 150
    move-result-object p0

    .line 151
    if-eqz p0, :cond_f

    .line 152
    .line 153
    new-instance v0, LS/s;

    .line 154
    .line 155
    move-object v3, p2

    .line 156
    move v4, p4

    .line 157
    move v5, p5

    .line 158
    invoke-direct/range {v0 .. v5}, LS/s;-><init>(LO0/i;LO0/e;LH0/h;II)V

    .line 159
    .line 160
    .line 161
    iput-object v0, p0, Lz0/S0;->d:Loi/p;

    .line 162
    .line 163
    :cond_f
    return-void
.end method
