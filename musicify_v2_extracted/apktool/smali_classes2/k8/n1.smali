.class public final Lk8/n1;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LSb/B3;Loi/l;Loi/a;FLz0/n;I)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LSb/B3<",
            "Lj8/C;",
            ">;",
            "Loi/l<",
            "-",
            "Lj8/C;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;F",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    const-string v0, "recentLocationsState"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "onUpdateSelection"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "clearRecentLocations"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const v0, -0x2e5a2026

    .line 17
    .line 18
    .line 19
    invoke-interface {p4, v0}, Lz0/n;->i(I)Lz0/q;

    .line 20
    .line 21
    .line 22
    move-result-object v6

    .line 23
    invoke-virtual {v6, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result p4

    .line 27
    if-eqz p4, :cond_0

    .line 28
    .line 29
    const/4 p4, 0x4

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const/4 p4, 0x2

    .line 32
    :goto_0
    or-int/2addr p4, p5

    .line 33
    invoke-virtual {v6, p1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_1

    .line 38
    .line 39
    const/16 v0, 0x20

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    const/16 v0, 0x10

    .line 43
    .line 44
    :goto_1
    or-int/2addr p4, v0

    .line 45
    invoke-virtual {v6, p2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-eqz v0, :cond_2

    .line 50
    .line 51
    const/16 v0, 0x100

    .line 52
    .line 53
    goto :goto_2

    .line 54
    :cond_2
    const/16 v0, 0x80

    .line 55
    .line 56
    :goto_2
    or-int/2addr p4, v0

    .line 57
    invoke-virtual {v6, p3}, Lz0/q;->d(F)Z

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    if-eqz v0, :cond_3

    .line 62
    .line 63
    const/16 v0, 0x800

    .line 64
    .line 65
    goto :goto_3

    .line 66
    :cond_3
    const/16 v0, 0x400

    .line 67
    .line 68
    :goto_3
    or-int/2addr p4, v0

    .line 69
    and-int/lit16 v0, p4, 0x493

    .line 70
    .line 71
    const/16 v1, 0x492

    .line 72
    .line 73
    if-ne v0, v1, :cond_6

    .line 74
    .line 75
    invoke-virtual {v6}, Lz0/q;->j()Z

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    if-nez v0, :cond_4

    .line 80
    .line 81
    goto :goto_4

    .line 82
    :cond_4
    invoke-virtual {v6}, Lz0/q;->I()V

    .line 83
    .line 84
    .line 85
    :cond_5
    move-object v2, p2

    .line 86
    goto :goto_5

    .line 87
    :cond_6
    :goto_4
    iget-object v0, p0, LSb/B3;->a:Ljava/util/List;

    .line 88
    .line 89
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 90
    .line 91
    .line 92
    move-result v0

    .line 93
    if-nez v0, :cond_5

    .line 94
    .line 95
    invoke-static {v6}, LK/i1;->b(Lz0/n;)LK/p1;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    invoke-static {p0}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    const v2, -0x7c7f482b

    .line 104
    .line 105
    .line 106
    invoke-virtual {v6, v2}, Lz0/q;->P(I)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {v6, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    move-result v2

    .line 113
    invoke-virtual {v6}, Lz0/q;->A()Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object v3

    .line 117
    if-nez v2, :cond_7

    .line 118
    .line 119
    sget-object v2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 120
    .line 121
    if-ne v3, v2, :cond_8

    .line 122
    .line 123
    :cond_7
    new-instance v3, Lk8/n1$a;

    .line 124
    .line 125
    const/4 v2, 0x0

    .line 126
    invoke-direct {v3, v0, v2}, Lk8/n1$a;-><init>(LK/p1;Lkotlin/coroutines/Continuation;)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {v6, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 130
    .line 131
    .line 132
    :cond_8
    check-cast v3, Loi/p;

    .line 133
    .line 134
    const/4 v2, 0x0

    .line 135
    invoke-virtual {v6, v2}, Lz0/q;->Y(Z)V

    .line 136
    .line 137
    .line 138
    invoke-static {v1, v3, v6}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 139
    .line 140
    .line 141
    const v1, 0x7f14085f

    .line 142
    .line 143
    .line 144
    invoke-static {v6, v1}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v1

    .line 148
    sget-object v2, LO0/i$a;->a:LO0/i$a;

    .line 149
    .line 150
    const/4 v3, 0x0

    .line 151
    const/4 v4, 0x1

    .line 152
    invoke-static {v2, v3, p3, v4}, LS/f1;->h(LO0/i;FFI)LO0/i;

    .line 153
    .line 154
    .line 155
    move-result-object v3

    .line 156
    sget v2, Lk8/o1;->a:F

    .line 157
    .line 158
    invoke-static {v2}, La0/h;->a(F)La0/g;

    .line 159
    .line 160
    .line 161
    move-result-object v5

    .line 162
    new-instance v2, Lk8/n1$b;

    .line 163
    .line 164
    invoke-direct {v2, v0, p0, p1}, Lk8/n1$b;-><init>(LK/p1;LSb/B3;Loi/l;)V

    .line 165
    .line 166
    .line 167
    const v0, 0xdb92828

    .line 168
    .line 169
    .line 170
    invoke-static {v0, v4, v2, v6}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 171
    .line 172
    .line 173
    move-result-object v4

    .line 174
    shr-int/lit8 p4, p4, 0x3

    .line 175
    .line 176
    and-int/lit8 p4, p4, 0x70

    .line 177
    .line 178
    or-int/lit16 v7, p4, 0xc00

    .line 179
    .line 180
    const/4 v8, 0x0

    .line 181
    move-object v2, p2

    .line 182
    invoke-static/range {v1 .. v8}, Lk8/y1;->a(Ljava/lang/String;Loi/a;LO0/i;LH0/h;La0/g;Lz0/n;II)V

    .line 183
    .line 184
    .line 185
    :goto_5
    invoke-virtual {v6}, Lz0/q;->a0()Lz0/S0;

    .line 186
    .line 187
    .line 188
    move-result-object v0

    .line 189
    if-eqz v0, :cond_9

    .line 190
    .line 191
    move-object p2, p1

    .line 192
    move-object p1, p0

    .line 193
    new-instance p0, Lk8/m1;

    .line 194
    .line 195
    move p4, p3

    .line 196
    move-object p3, v2

    .line 197
    invoke-direct/range {p0 .. p5}, Lk8/m1;-><init>(LSb/B3;Loi/l;Loi/a;FI)V

    .line 198
    .line 199
    .line 200
    iput-object p0, v0, Lz0/S0;->d:Loi/p;

    .line 201
    .line 202
    :cond_9
    return-void
.end method
