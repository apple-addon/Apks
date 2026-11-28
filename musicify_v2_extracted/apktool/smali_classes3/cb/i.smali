.class public final Lcb/i;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Ljava/lang/String;Loi/a;Loi/l;Lz0/n;I)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/l<",
            "-",
            "Ljava/lang/String;",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    const-string v0, "onCancel"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "onDone"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const v0, -0x5d64e521

    .line 12
    .line 13
    .line 14
    invoke-interface {p3, v0}, Lz0/n;->i(I)Lz0/q;

    .line 15
    .line 16
    .line 17
    move-result-object v7

    .line 18
    invoke-virtual {v7, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result p3

    .line 22
    if-eqz p3, :cond_0

    .line 23
    .line 24
    const/4 p3, 0x4

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 p3, 0x2

    .line 27
    :goto_0
    or-int/2addr p3, p4

    .line 28
    invoke-virtual {v7, p1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_1

    .line 33
    .line 34
    const/16 v0, 0x20

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_1
    const/16 v0, 0x10

    .line 38
    .line 39
    :goto_1
    or-int/2addr p3, v0

    .line 40
    invoke-virtual {v7, p2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-eqz v0, :cond_2

    .line 45
    .line 46
    const/16 v0, 0x100

    .line 47
    .line 48
    goto :goto_2

    .line 49
    :cond_2
    const/16 v0, 0x80

    .line 50
    .line 51
    :goto_2
    or-int/2addr p3, v0

    .line 52
    and-int/lit16 v0, p3, 0x93

    .line 53
    .line 54
    const/16 v1, 0x92

    .line 55
    .line 56
    if-ne v0, v1, :cond_4

    .line 57
    .line 58
    invoke-virtual {v7}, Lz0/q;->j()Z

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    if-nez v0, :cond_3

    .line 63
    .line 64
    goto :goto_3

    .line 65
    :cond_3
    invoke-virtual {v7}, Lz0/q;->I()V

    .line 66
    .line 67
    .line 68
    move-object v1, p1

    .line 69
    goto :goto_4

    .line 70
    :cond_4
    :goto_3
    const v0, -0x7cf6715c

    .line 71
    .line 72
    .line 73
    invoke-virtual {v7, v0}, Lz0/q;->P(I)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v7}, Lz0/q;->A()Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 81
    .line 82
    if-ne v0, v1, :cond_5

    .line 83
    .line 84
    invoke-static {p0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    invoke-virtual {v7, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    :cond_5
    check-cast v0, Lz0/t0;

    .line 92
    .line 93
    const/4 v2, 0x0

    .line 94
    const v3, -0x7cf668bd

    .line 95
    .line 96
    .line 97
    invoke-static {v3, v7, v2}, LJ3/C;->d(ILz0/q;Z)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object v3

    .line 101
    if-ne v3, v1, :cond_6

    .line 102
    .line 103
    invoke-static {v7}, LJ3/j;->c(Lz0/q;)LQ/l;

    .line 104
    .line 105
    .line 106
    move-result-object v3

    .line 107
    :cond_6
    check-cast v3, LQ/k;

    .line 108
    .line 109
    invoke-virtual {v7, v2}, Lz0/q;->Y(Z)V

    .line 110
    .line 111
    .line 112
    move-object v1, v3

    .line 113
    new-instance v3, LS1/H;

    .line 114
    .line 115
    const/4 v4, 0x7

    .line 116
    invoke-direct {v3, v4, v2, v2}, LS1/H;-><init>(IZZ)V

    .line 117
    .line 118
    .line 119
    sget-object v4, Lcb/a;->a:LH0/h;

    .line 120
    .line 121
    new-instance v2, Lcb/i$a;

    .line 122
    .line 123
    invoke-direct {v2, v1, v0, p1, p2}, Lcb/i$a;-><init>(LQ/k;Lz0/t0;Loi/a;Loi/l;)V

    .line 124
    .line 125
    .line 126
    const v0, -0x1165110d

    .line 127
    .line 128
    .line 129
    const/4 v1, 0x1

    .line 130
    invoke-static {v0, v1, v2, v7}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 131
    .line 132
    .line 133
    move-result-object v6

    .line 134
    shr-int/lit8 p3, p3, 0x3

    .line 135
    .line 136
    and-int/lit8 p3, p3, 0xe

    .line 137
    .line 138
    const v0, 0x30d80

    .line 139
    .line 140
    .line 141
    or-int v8, p3, v0

    .line 142
    .line 143
    const/4 v2, 0x0

    .line 144
    const/4 v5, 0x0

    .line 145
    const/16 v9, 0x12

    .line 146
    .line 147
    move-object v1, p1

    .line 148
    invoke-static/range {v1 .. v9}, Lcom/apple/android/music/ui/modal/p;->b(Loi/a;LO0/i;LS1/H;LH0/h;LH0/h;LH0/h;Lz0/n;II)V

    .line 149
    .line 150
    .line 151
    :goto_4
    invoke-virtual {v7}, Lz0/q;->a0()Lz0/S0;

    .line 152
    .line 153
    .line 154
    move-result-object p1

    .line 155
    if-eqz p1, :cond_7

    .line 156
    .line 157
    new-instance p3, Lcb/g;

    .line 158
    .line 159
    invoke-direct {p3, p0, v1, p2, p4}, Lcb/g;-><init>(Ljava/lang/String;Loi/a;Loi/l;I)V

    .line 160
    .line 161
    .line 162
    iput-object p3, p1, Lz0/S0;->d:Loi/p;

    .line 163
    .line 164
    :cond_7
    return-void
.end method
