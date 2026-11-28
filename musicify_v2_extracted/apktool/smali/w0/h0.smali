.class public final Lw0/h0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LH/U;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    check-cast p1, LH/U;

    .line 2
    .line 3
    check-cast p2, Lz0/n;

    .line 4
    .line 5
    check-cast p3, Ljava/lang/Number;

    .line 6
    .line 7
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 8
    .line 9
    .line 10
    sget p0, Lw0/l0;->a:F

    .line 11
    .line 12
    const p0, -0x48a661ab

    .line 13
    .line 14
    .line 15
    invoke-interface {p2, p0}, Lz0/n;->P(I)V

    .line 16
    .line 17
    .line 18
    invoke-interface {p2}, Lz0/n;->J()V

    .line 19
    .line 20
    .line 21
    invoke-interface {p2}, Lz0/n;->A()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    sget-object p1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 26
    .line 27
    const/4 p3, 0x0

    .line 28
    if-ne p0, p1, :cond_0

    .line 29
    .line 30
    invoke-static {p3}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    invoke-interface {p2, p0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    :cond_0
    check-cast p0, Lz0/t0;

    .line 38
    .line 39
    sget-object p1, LO0/c$a;->e:LO0/e;

    .line 40
    .line 41
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    .line 42
    .line 43
    const/4 v1, 0x0

    .line 44
    invoke-static {p1, v1}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-interface {p2}, Lz0/n;->K()I

    .line 49
    .line 50
    .line 51
    move-result v2

    .line 52
    invoke-interface {p2}, Lz0/n;->q()Lz0/J0;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    invoke-static {v0, p2}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    sget-object v4, Lo1/g;->I:Lo1/g$a;

    .line 61
    .line 62
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 63
    .line 64
    .line 65
    sget-object v4, Lo1/g$a;->b:Lo1/E$a;

    .line 66
    .line 67
    invoke-interface {p2}, Lz0/n;->k()Lz0/c;

    .line 68
    .line 69
    .line 70
    move-result-object v5

    .line 71
    if-eqz v5, :cond_5

    .line 72
    .line 73
    invoke-interface {p2}, Lz0/n;->G()V

    .line 74
    .line 75
    .line 76
    invoke-interface {p2}, Lz0/n;->g()Z

    .line 77
    .line 78
    .line 79
    move-result p3

    .line 80
    if-eqz p3, :cond_1

    .line 81
    .line 82
    invoke-interface {p2, v4}, Lz0/n;->H(Loi/a;)V

    .line 83
    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_1
    invoke-interface {p2}, Lz0/n;->r()V

    .line 87
    .line 88
    .line 89
    :goto_0
    sget-object p3, Lo1/g$a;->f:Lo1/g$a$c;

    .line 90
    .line 91
    invoke-static {p1, p3, p2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 92
    .line 93
    .line 94
    sget-object p1, Lo1/g$a;->e:Lo1/g$a$e;

    .line 95
    .line 96
    invoke-static {v3, p1, p2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 97
    .line 98
    .line 99
    sget-object p1, Lo1/g$a;->g:Lo1/g$a$b;

    .line 100
    .line 101
    invoke-interface {p2}, Lz0/n;->g()Z

    .line 102
    .line 103
    .line 104
    move-result p3

    .line 105
    if-nez p3, :cond_2

    .line 106
    .line 107
    invoke-interface {p2}, Lz0/n;->A()Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object p3

    .line 111
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 112
    .line 113
    .line 114
    move-result-object v3

    .line 115
    invoke-static {p3, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    move-result p3

    .line 119
    if-nez p3, :cond_3

    .line 120
    .line 121
    :cond_2
    invoke-static {v2, p2, v2, p1}, LF9/f;->d(ILz0/n;ILo1/g$a$b;)V

    .line 122
    .line 123
    .line 124
    :cond_3
    sget-object p1, Lo1/g$a;->d:Lo1/g$a$d;

    .line 125
    .line 126
    invoke-static {v0, p1, p2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 127
    .line 128
    .line 129
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object p0

    .line 133
    check-cast p0, Loi/p;

    .line 134
    .line 135
    if-nez p0, :cond_4

    .line 136
    .line 137
    const p0, -0x7d46ab11

    .line 138
    .line 139
    .line 140
    invoke-interface {p2, p0}, Lz0/n;->P(I)V

    .line 141
    .line 142
    .line 143
    :goto_1
    invoke-interface {p2}, Lz0/n;->J()V

    .line 144
    .line 145
    .line 146
    goto :goto_2

    .line 147
    :cond_4
    const p1, -0x148eaaae

    .line 148
    .line 149
    .line 150
    invoke-interface {p2, p1}, Lz0/n;->P(I)V

    .line 151
    .line 152
    .line 153
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 154
    .line 155
    .line 156
    move-result-object p1

    .line 157
    invoke-interface {p0, p2, p1}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    goto :goto_1

    .line 161
    :goto_2
    invoke-interface {p2}, Lz0/n;->u()V

    .line 162
    .line 163
    .line 164
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 165
    .line 166
    return-object p0

    .line 167
    :cond_5
    invoke-static {}, LNj/K;->g()V

    .line 168
    .line 169
    .line 170
    throw p3
.end method
