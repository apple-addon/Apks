.class public final LI/V;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LI/O;FFLI/M;Ljava/lang/String;Lz0/n;II)LI/O$a;
    .locals 9

    .line 1
    and-int/lit8 v1, p7, 0x8

    .line 2
    .line 3
    if-eqz v1, :cond_0

    .line 4
    .line 5
    const-string p4, "FloatAnimation"

    .line 6
    .line 7
    :cond_0
    move-object v5, p4

    .line 8
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    sget-object v3, LI/i1;->a:LI/T0;

    .line 17
    .line 18
    and-int/lit16 p1, p6, 0x3fe

    .line 19
    .line 20
    shl-int/lit8 p2, p6, 0x3

    .line 21
    .line 22
    const p4, 0x8000

    .line 23
    .line 24
    .line 25
    or-int/2addr p1, p4

    .line 26
    const/high16 p4, 0x70000

    .line 27
    .line 28
    and-int/2addr p2, p4

    .line 29
    or-int v7, p1, p2

    .line 30
    .line 31
    const/4 v8, 0x0

    .line 32
    move-object v0, p0

    .line 33
    move-object v4, p3

    .line 34
    move-object v6, p5

    .line 35
    invoke-static/range {v0 .. v8}, LI/V;->b(LI/O;Ljava/lang/Number;Ljava/lang/Number;LI/T0;LI/M;Ljava/lang/String;Lz0/n;II)LI/O$a;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    return-object p0
.end method

.method public static final b(LI/O;Ljava/lang/Number;Ljava/lang/Number;LI/T0;LI/M;Ljava/lang/String;Lz0/n;II)LI/O$a;
    .locals 7

    .line 1
    const/4 p5, 0x0

    .line 2
    invoke-interface {p6}, Lz0/n;->A()Ljava/lang/Object;

    .line 3
    .line 4
    .line 5
    move-result-object p8

    .line 6
    sget-object v0, Lz0/n$a;->a:Lz0/n$a$a;

    .line 7
    .line 8
    if-ne p8, v0, :cond_0

    .line 9
    .line 10
    new-instance v1, LI/O$a;

    .line 11
    .line 12
    move-object v2, p0

    .line 13
    move-object v3, p1

    .line 14
    move-object v4, p2

    .line 15
    move-object v5, p3

    .line 16
    move-object v6, p4

    .line 17
    invoke-direct/range {v1 .. v6}, LI/O$a;-><init>(LI/O;Ljava/lang/Number;Ljava/lang/Number;LI/T0;LI/M;)V

    .line 18
    .line 19
    .line 20
    invoke-interface {p6, v1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    move-object p8, v1

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    move-object v2, p0

    .line 26
    move-object v3, p1

    .line 27
    move-object v4, p2

    .line 28
    move-object v6, p4

    .line 29
    :goto_0
    check-cast p8, LI/O$a;

    .line 30
    .line 31
    and-int/lit8 p0, p7, 0x70

    .line 32
    .line 33
    xor-int/lit8 p0, p0, 0x30

    .line 34
    .line 35
    const/16 p1, 0x20

    .line 36
    .line 37
    const/4 p2, 0x1

    .line 38
    if-le p0, p1, :cond_1

    .line 39
    .line 40
    invoke-interface {p6, v3}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result p0

    .line 44
    if-nez p0, :cond_2

    .line 45
    .line 46
    :cond_1
    and-int/lit8 p0, p7, 0x30

    .line 47
    .line 48
    if-ne p0, p1, :cond_3

    .line 49
    .line 50
    :cond_2
    move p0, p2

    .line 51
    goto :goto_1

    .line 52
    :cond_3
    move p0, p5

    .line 53
    :goto_1
    and-int/lit16 p1, p7, 0x380

    .line 54
    .line 55
    xor-int/lit16 p1, p1, 0x180

    .line 56
    .line 57
    const/16 p3, 0x100

    .line 58
    .line 59
    if-le p1, p3, :cond_4

    .line 60
    .line 61
    invoke-interface {p6, v4}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result p1

    .line 65
    if-nez p1, :cond_5

    .line 66
    .line 67
    :cond_4
    and-int/lit16 p1, p7, 0x180

    .line 68
    .line 69
    if-ne p1, p3, :cond_6

    .line 70
    .line 71
    :cond_5
    move p1, p2

    .line 72
    goto :goto_2

    .line 73
    :cond_6
    move p1, p5

    .line 74
    :goto_2
    or-int/2addr p0, p1

    .line 75
    const p1, 0xe000

    .line 76
    .line 77
    .line 78
    and-int/2addr p1, p7

    .line 79
    xor-int/lit16 p1, p1, 0x6000

    .line 80
    .line 81
    const/16 p3, 0x4000

    .line 82
    .line 83
    if-le p1, p3, :cond_7

    .line 84
    .line 85
    invoke-interface {p6, v6}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    move-result p1

    .line 89
    if-nez p1, :cond_9

    .line 90
    .line 91
    :cond_7
    and-int/lit16 p1, p7, 0x6000

    .line 92
    .line 93
    if-ne p1, p3, :cond_8

    .line 94
    .line 95
    goto :goto_3

    .line 96
    :cond_8
    move p2, p5

    .line 97
    :cond_9
    :goto_3
    or-int/2addr p0, p2

    .line 98
    invoke-interface {p6}, Lz0/n;->A()Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    if-nez p0, :cond_a

    .line 103
    .line 104
    if-ne p1, v0, :cond_b

    .line 105
    .line 106
    :cond_a
    new-instance p1, LI/S;

    .line 107
    .line 108
    invoke-direct {p1, v3, p8, v4, v6}, LI/S;-><init>(Ljava/lang/Number;LI/O$a;Ljava/lang/Number;LI/M;)V

    .line 109
    .line 110
    .line 111
    invoke-interface {p6, p1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    :cond_b
    check-cast p1, Loi/a;

    .line 115
    .line 116
    sget-object p0, Lz0/V;->a:Lz0/S;

    .line 117
    .line 118
    invoke-interface {p6, p1}, Lz0/n;->D(Loi/a;)V

    .line 119
    .line 120
    .line 121
    invoke-interface {p6, v2}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 122
    .line 123
    .line 124
    move-result p0

    .line 125
    invoke-interface {p6}, Lz0/n;->A()Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object p1

    .line 129
    if-nez p0, :cond_c

    .line 130
    .line 131
    if-ne p1, v0, :cond_d

    .line 132
    .line 133
    :cond_c
    new-instance p1, LI/T;

    .line 134
    .line 135
    invoke-direct {p1, v2, p5, p8}, LI/T;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 136
    .line 137
    .line 138
    invoke-interface {p6, p1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 139
    .line 140
    .line 141
    :cond_d
    check-cast p1, Loi/l;

    .line 142
    .line 143
    invoke-static {p8, p1, p6}, Lz0/V;->c(Ljava/lang/Object;Loi/l;Lz0/n;)V

    .line 144
    .line 145
    .line 146
    return-object p8
.end method

.method public static final c(Ljava/lang/String;Lz0/n;I)LI/O;
    .locals 0

    .line 1
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    sget-object p2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 6
    .line 7
    if-ne p0, p2, :cond_0

    .line 8
    .line 9
    new-instance p0, LI/O;

    .line 10
    .line 11
    invoke-direct {p0}, LI/O;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-interface {p1, p0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    check-cast p0, LI/O;

    .line 18
    .line 19
    const/4 p2, 0x0

    .line 20
    invoke-virtual {p0, p1, p2}, LI/O;->a(Lz0/n;I)V

    .line 21
    .line 22
    .line 23
    return-object p0
.end method
