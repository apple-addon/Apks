.class public final Lg0/h;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;LH0/h;Lz0/n;I)V
    .locals 3

    .line 1
    const v0, 0x7b14daa1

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
    invoke-virtual {p2, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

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
    if-eq v1, v2, :cond_4

    .line 45
    .line 46
    const/4 v1, 0x1

    .line 47
    goto :goto_3

    .line 48
    :cond_4
    const/4 v1, 0x0

    .line 49
    :goto_3
    and-int/lit8 v2, v0, 0x1

    .line 50
    .line 51
    invoke-virtual {p2, v2, v1}, Lz0/q;->s(IZ)Z

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    if-eqz v1, :cond_5

    .line 56
    .line 57
    and-int/lit8 v1, v0, 0xe

    .line 58
    .line 59
    or-int/lit8 v1, v1, 0x30

    .line 60
    .line 61
    shl-int/lit8 v0, v0, 0x3

    .line 62
    .line 63
    and-int/lit16 v0, v0, 0x380

    .line 64
    .line 65
    or-int/2addr v0, v1

    .line 66
    invoke-static {p0, p1, p2, v0}, Lg0/h;->b(LO0/i;LH0/h;Lz0/n;I)V

    .line 67
    .line 68
    .line 69
    goto :goto_4

    .line 70
    :cond_5
    invoke-virtual {p2}, Lz0/q;->I()V

    .line 71
    .line 72
    .line 73
    :goto_4
    invoke-virtual {p2}, Lz0/q;->a0()Lz0/S0;

    .line 74
    .line 75
    .line 76
    move-result-object p2

    .line 77
    if-eqz p2, :cond_6

    .line 78
    .line 79
    new-instance v0, LK/N;

    .line 80
    .line 81
    const/4 v1, 0x1

    .line 82
    invoke-direct {v0, p0, p1, p3, v1}, LK/N;-><init>(LO0/i;Lai/f;II)V

    .line 83
    .line 84
    .line 85
    iput-object v0, p2, Lz0/S0;->d:Loi/p;

    .line 86
    .line 87
    :cond_6
    return-void
.end method

.method public static final b(LO0/i;LH0/h;Lz0/n;I)V
    .locals 6

    .line 1
    const v0, 0x2e032b74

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
    invoke-virtual {p2, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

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
    const/4 v2, 0x0

    .line 27
    if-nez v1, :cond_3

    .line 28
    .line 29
    invoke-virtual {p2, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-eqz v1, :cond_2

    .line 34
    .line 35
    const/16 v1, 0x20

    .line 36
    .line 37
    goto :goto_2

    .line 38
    :cond_2
    const/16 v1, 0x10

    .line 39
    .line 40
    :goto_2
    or-int/2addr v0, v1

    .line 41
    :cond_3
    and-int/lit16 v1, p3, 0x180

    .line 42
    .line 43
    if-nez v1, :cond_5

    .line 44
    .line 45
    invoke-virtual {p2, p1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    if-eqz v1, :cond_4

    .line 50
    .line 51
    const/16 v1, 0x100

    .line 52
    .line 53
    goto :goto_3

    .line 54
    :cond_4
    const/16 v1, 0x80

    .line 55
    .line 56
    :goto_3
    or-int/2addr v0, v1

    .line 57
    :cond_5
    and-int/lit16 v1, v0, 0x93

    .line 58
    .line 59
    const/4 v3, 0x1

    .line 60
    const/16 v4, 0x92

    .line 61
    .line 62
    const/4 v5, 0x0

    .line 63
    if-eq v1, v4, :cond_6

    .line 64
    .line 65
    move v1, v3

    .line 66
    goto :goto_4

    .line 67
    :cond_6
    move v1, v5

    .line 68
    :goto_4
    and-int/2addr v0, v3

    .line 69
    invoke-virtual {p2, v0, v1}, Lz0/q;->s(IZ)Z

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    if-eqz v0, :cond_9

    .line 74
    .line 75
    invoke-virtual {p2}, Lz0/q;->A()Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 80
    .line 81
    if-ne v0, v1, :cond_7

    .line 82
    .line 83
    sget-object v0, Lz0/v0;->a:Lz0/v0;

    .line 84
    .line 85
    new-instance v4, Lz0/C0;

    .line 86
    .line 87
    invoke-direct {v4, v2, v0}, Lz0/s1;-><init>(Ljava/lang/Object;Lz0/t1;)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {p2, v4}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 91
    .line 92
    .line 93
    move-object v0, v4

    .line 94
    :cond_7
    check-cast v0, Lz0/t0;

    .line 95
    .line 96
    invoke-virtual {p2}, Lz0/q;->A()Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v2

    .line 100
    if-ne v2, v1, :cond_8

    .line 101
    .line 102
    new-instance v2, Lg0/d;

    .line 103
    .line 104
    const/4 v1, 0x0

    .line 105
    invoke-direct {v2, v0, v1}, Lg0/d;-><init>(Lz0/t0;I)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {p2, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 109
    .line 110
    .line 111
    :cond_8
    check-cast v2, Loi/a;

    .line 112
    .line 113
    invoke-static {v2, p2, v5}, Lg0/h;->c(Loi/a;Lz0/n;I)Lg0/b;

    .line 114
    .line 115
    .line 116
    move-result-object v1

    .line 117
    sget-object v2, Li0/j;->b:Lz0/T;

    .line 118
    .line 119
    invoke-virtual {v2, v1}, Lz0/T;->b(Ljava/lang/Object;)Lz0/P0;

    .line 120
    .line 121
    .line 122
    move-result-object v1

    .line 123
    new-instance v2, Lg0/e;

    .line 124
    .line 125
    invoke-direct {v2, p0, v0, p1}, Lg0/e;-><init>(LO0/i;Lz0/t0;LH0/h;)V

    .line 126
    .line 127
    .line 128
    const v0, -0x115affcc

    .line 129
    .line 130
    .line 131
    invoke-static {v0, v3, v2, p2}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    const/16 v2, 0x38

    .line 136
    .line 137
    invoke-static {v1, v0, p2, v2}, Lz0/F;->a(Lz0/P0;Loi/p;Lz0/n;I)V

    .line 138
    .line 139
    .line 140
    goto :goto_5

    .line 141
    :cond_9
    invoke-virtual {p2}, Lz0/q;->I()V

    .line 142
    .line 143
    .line 144
    :goto_5
    invoke-virtual {p2}, Lz0/q;->a0()Lz0/S0;

    .line 145
    .line 146
    .line 147
    move-result-object p2

    .line 148
    if-eqz p2, :cond_a

    .line 149
    .line 150
    new-instance v0, Lg0/f;

    .line 151
    .line 152
    invoke-direct {v0, p0, p1, p3}, Lg0/f;-><init>(LO0/i;LH0/h;I)V

    .line 153
    .line 154
    .line 155
    iput-object v0, p2, Lz0/S0;->d:Loi/p;

    .line 156
    .line 157
    :cond_a
    return-void
.end method

.method public static final c(Loi/a;Lz0/n;I)Lg0/b;
    .locals 3

    .line 1
    sget-object p2, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->f:Lz0/E1;

    .line 2
    .line 3
    invoke-interface {p1, p2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    check-cast p2, Landroid/view/View;

    .line 8
    .line 9
    invoke-interface {p1, p2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    sget-object v2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 18
    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    if-ne v1, v2, :cond_1

    .line 22
    .line 23
    :cond_0
    new-instance v1, Lg0/b;

    .line 24
    .line 25
    const/4 v0, 0x0

    .line 26
    invoke-direct {v1, p2, v0, p0}, Lg0/b;-><init>(Landroid/view/View;Loi/l;Loi/a;)V

    .line 27
    .line 28
    .line 29
    invoke-interface {p1, v1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    :cond_1
    check-cast v1, Lg0/b;

    .line 33
    .line 34
    invoke-interface {p1, v1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result p0

    .line 38
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    if-nez p0, :cond_2

    .line 43
    .line 44
    if-ne p2, v2, :cond_3

    .line 45
    .line 46
    :cond_2
    new-instance p2, LCk/k0;

    .line 47
    .line 48
    const/4 p0, 0x6

    .line 49
    invoke-direct {p2, v1, p0}, LCk/k0;-><init>(Ljava/lang/Object;I)V

    .line 50
    .line 51
    .line 52
    invoke-interface {p1, p2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    :cond_3
    check-cast p2, Loi/l;

    .line 56
    .line 57
    invoke-static {v1, p2, p1}, Lz0/V;->c(Ljava/lang/Object;Loi/l;Lz0/n;)V

    .line 58
    .line 59
    .line 60
    return-object v1
.end method
