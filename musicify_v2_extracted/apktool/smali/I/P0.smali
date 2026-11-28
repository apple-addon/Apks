.class public final LI/P0;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:LI/H0;

.field public static final b:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LI/H0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LI/H0;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LI/P0;->a:LI/H0;

    .line 8
    .line 9
    sget-object v0, Lai/m;->NONE:Lai/m;

    .line 10
    .line 11
    new-instance v1, LI/I0;

    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    invoke-direct {v1, v2}, LI/I0;-><init>(I)V

    .line 15
    .line 16
    .line 17
    invoke-static {v0, v1}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sput-object v0, LI/P0;->b:Ljava/lang/Object;

    .line 22
    .line 23
    return-void
.end method

.method public static final a(LI/C0;LI/C0$d;Ljava/lang/Object;Ljava/lang/Object;LI/E;Lz0/n;I)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<S:",
            "Ljava/lang/Object;",
            "T:",
            "Ljava/lang/Object;",
            "V:",
            "LI/s;",
            ">(",
            "LI/C0<",
            "TS;>;",
            "LI/C0<",
            "TS;>.d<TT;TV;>;TT;TT;",
            "LI/E<",
            "TT;>;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    const v0, 0x33ae021d

    .line 2
    .line 3
    .line 4
    invoke-interface {p5, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object p5

    .line 8
    and-int/lit8 v0, p6, 0x6

    .line 9
    .line 10
    if-nez v0, :cond_1

    .line 11
    .line 12
    invoke-virtual {p5, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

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
    or-int/2addr v0, p6

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    move v0, p6

    .line 24
    :goto_1
    and-int/lit8 v1, p6, 0x30

    .line 25
    .line 26
    if-nez v1, :cond_3

    .line 27
    .line 28
    invoke-virtual {p5, p1}, Lz0/q;->O(Ljava/lang/Object;)Z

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
    and-int/lit16 v1, p6, 0x180

    .line 41
    .line 42
    if-nez v1, :cond_6

    .line 43
    .line 44
    and-int/lit16 v1, p6, 0x200

    .line 45
    .line 46
    if-nez v1, :cond_4

    .line 47
    .line 48
    invoke-virtual {p5, p2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v1

    .line 52
    goto :goto_3

    .line 53
    :cond_4
    invoke-virtual {p5, p2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    :goto_3
    if-eqz v1, :cond_5

    .line 58
    .line 59
    const/16 v1, 0x100

    .line 60
    .line 61
    goto :goto_4

    .line 62
    :cond_5
    const/16 v1, 0x80

    .line 63
    .line 64
    :goto_4
    or-int/2addr v0, v1

    .line 65
    :cond_6
    and-int/lit16 v1, p6, 0xc00

    .line 66
    .line 67
    if-nez v1, :cond_9

    .line 68
    .line 69
    and-int/lit16 v1, p6, 0x1000

    .line 70
    .line 71
    if-nez v1, :cond_7

    .line 72
    .line 73
    invoke-virtual {p5, p3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    goto :goto_5

    .line 78
    :cond_7
    invoke-virtual {p5, p3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    move-result v1

    .line 82
    :goto_5
    if-eqz v1, :cond_8

    .line 83
    .line 84
    const/16 v1, 0x800

    .line 85
    .line 86
    goto :goto_6

    .line 87
    :cond_8
    const/16 v1, 0x400

    .line 88
    .line 89
    :goto_6
    or-int/2addr v0, v1

    .line 90
    :cond_9
    and-int/lit16 v1, p6, 0x6000

    .line 91
    .line 92
    if-nez v1, :cond_c

    .line 93
    .line 94
    const v1, 0x8000

    .line 95
    .line 96
    .line 97
    and-int/2addr v1, p6

    .line 98
    if-nez v1, :cond_a

    .line 99
    .line 100
    invoke-virtual {p5, p4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    move-result v1

    .line 104
    goto :goto_7

    .line 105
    :cond_a
    invoke-virtual {p5, p4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    move-result v1

    .line 109
    :goto_7
    if-eqz v1, :cond_b

    .line 110
    .line 111
    const/16 v1, 0x4000

    .line 112
    .line 113
    goto :goto_8

    .line 114
    :cond_b
    const/16 v1, 0x2000

    .line 115
    .line 116
    :goto_8
    or-int/2addr v0, v1

    .line 117
    :cond_c
    and-int/lit16 v1, v0, 0x2493

    .line 118
    .line 119
    const/16 v2, 0x2492

    .line 120
    .line 121
    const/4 v3, 0x1

    .line 122
    if-eq v1, v2, :cond_d

    .line 123
    .line 124
    move v1, v3

    .line 125
    goto :goto_9

    .line 126
    :cond_d
    const/4 v1, 0x0

    .line 127
    :goto_9
    and-int/2addr v0, v3

    .line 128
    invoke-virtual {p5, v0, v1}, Lz0/q;->s(IZ)Z

    .line 129
    .line 130
    .line 131
    move-result v0

    .line 132
    if-eqz v0, :cond_f

    .line 133
    .line 134
    invoke-virtual {p0}, LI/C0;->f()Z

    .line 135
    .line 136
    .line 137
    move-result v0

    .line 138
    if-eqz v0, :cond_e

    .line 139
    .line 140
    invoke-virtual {p1, p2, p3, p4}, LI/C0$d;->h(Ljava/lang/Object;Ljava/lang/Object;LI/E;)V

    .line 141
    .line 142
    .line 143
    goto :goto_a

    .line 144
    :cond_e
    invoke-virtual {p1, p3, p4}, LI/C0$d;->j(Ljava/lang/Object;LI/E;)V

    .line 145
    .line 146
    .line 147
    goto :goto_a

    .line 148
    :cond_f
    invoke-virtual {p5}, Lz0/q;->I()V

    .line 149
    .line 150
    .line 151
    :goto_a
    invoke-virtual {p5}, Lz0/q;->a0()Lz0/S0;

    .line 152
    .line 153
    .line 154
    move-result-object p5

    .line 155
    if-eqz p5, :cond_10

    .line 156
    .line 157
    new-instance v0, LI/K0;

    .line 158
    .line 159
    move-object v1, p0

    .line 160
    move-object v2, p1

    .line 161
    move-object v3, p2

    .line 162
    move-object v4, p3

    .line 163
    move-object v5, p4

    .line 164
    move v6, p6

    .line 165
    invoke-direct/range {v0 .. v6}, LI/K0;-><init>(LI/C0;LI/C0$d;Ljava/lang/Object;Ljava/lang/Object;LI/E;I)V

    .line 166
    .line 167
    .line 168
    iput-object v0, p5, Lz0/S0;->d:Loi/p;

    .line 169
    .line 170
    :cond_10
    return-void
.end method

.method public static final b(LI/C0;LI/T0;Ljava/lang/String;Lz0/n;II)LI/C0$a;
    .locals 6

    .line 1
    and-int/lit8 p5, p5, 0x2

    .line 2
    .line 3
    if-eqz p5, :cond_0

    .line 4
    .line 5
    const-string p2, "DeferredAnimation"

    .line 6
    .line 7
    :cond_0
    and-int/lit8 p5, p4, 0xe

    .line 8
    .line 9
    xor-int/lit8 p5, p5, 0x6

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    const/4 v1, 0x0

    .line 13
    const/4 v2, 0x4

    .line 14
    if-le p5, v2, :cond_1

    .line 15
    .line 16
    invoke-interface {p3, p0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    if-nez v3, :cond_2

    .line 21
    .line 22
    :cond_1
    and-int/lit8 v3, p4, 0x6

    .line 23
    .line 24
    if-ne v3, v2, :cond_3

    .line 25
    .line 26
    :cond_2
    move v3, v0

    .line 27
    goto :goto_0

    .line 28
    :cond_3
    move v3, v1

    .line 29
    :goto_0
    invoke-interface {p3}, Lz0/n;->A()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v4

    .line 33
    sget-object v5, Lz0/n$a;->a:Lz0/n$a$a;

    .line 34
    .line 35
    if-nez v3, :cond_4

    .line 36
    .line 37
    if-ne v4, v5, :cond_5

    .line 38
    .line 39
    :cond_4
    new-instance v4, LI/C0$a;

    .line 40
    .line 41
    invoke-direct {v4, p0, p1, p2}, LI/C0$a;-><init>(LI/C0;LI/T0;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    invoke-interface {p3, v4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    :cond_5
    check-cast v4, LI/C0$a;

    .line 48
    .line 49
    if-le p5, v2, :cond_6

    .line 50
    .line 51
    invoke-interface {p3, p0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result p1

    .line 55
    if-nez p1, :cond_8

    .line 56
    .line 57
    :cond_6
    and-int/lit8 p1, p4, 0x6

    .line 58
    .line 59
    if-ne p1, v2, :cond_7

    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_7
    move v0, v1

    .line 63
    :cond_8
    :goto_1
    invoke-interface {p3, v4}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result p1

    .line 67
    or-int/2addr p1, v0

    .line 68
    invoke-interface {p3}, Lz0/n;->A()Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object p2

    .line 72
    if-nez p1, :cond_9

    .line 73
    .line 74
    if-ne p2, v5, :cond_a

    .line 75
    .line 76
    :cond_9
    new-instance p2, LI/G0;

    .line 77
    .line 78
    const/4 p1, 0x0

    .line 79
    invoke-direct {p2, p0, p1, v4}, LI/G0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    invoke-interface {p3, p2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    :cond_a
    check-cast p2, Loi/l;

    .line 86
    .line 87
    invoke-static {v4, p2, p3}, Lz0/V;->c(Ljava/lang/Object;Loi/l;Lz0/n;)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {p0}, LI/C0;->f()Z

    .line 91
    .line 92
    .line 93
    move-result p0

    .line 94
    if-eqz p0, :cond_b

    .line 95
    .line 96
    iget-object p0, v4, LI/C0$a;->b:Lz0/C0;

    .line 97
    .line 98
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object p0

    .line 102
    check-cast p0, LI/C0$a$a;

    .line 103
    .line 104
    if-eqz p0, :cond_b

    .line 105
    .line 106
    iget-object p1, p0, LI/C0$a$a;->c:Lkotlin/jvm/internal/n;

    .line 107
    .line 108
    iget-object p2, v4, LI/C0$a;->c:LI/C0;

    .line 109
    .line 110
    invoke-virtual {p2}, LI/C0;->e()LI/C0$b;

    .line 111
    .line 112
    .line 113
    move-result-object p3

    .line 114
    invoke-interface {p3}, LI/C0$b;->e()Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object p3

    .line 118
    invoke-interface {p1, p3}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    iget-object p3, p0, LI/C0$a$a;->c:Lkotlin/jvm/internal/n;

    .line 123
    .line 124
    invoke-virtual {p2}, LI/C0;->e()LI/C0$b;

    .line 125
    .line 126
    .line 127
    move-result-object p4

    .line 128
    invoke-interface {p4}, LI/C0$b;->b()Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object p4

    .line 132
    invoke-interface {p3, p4}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    move-result-object p3

    .line 136
    iget-object p4, p0, LI/C0$a$a;->b:Lkotlin/jvm/internal/n;

    .line 137
    .line 138
    invoke-virtual {p2}, LI/C0;->e()LI/C0$b;

    .line 139
    .line 140
    .line 141
    move-result-object p2

    .line 142
    invoke-interface {p4, p2}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    move-result-object p2

    .line 146
    check-cast p2, LI/E;

    .line 147
    .line 148
    iget-object p0, p0, LI/C0$a$a;->a:LI/C0$d;

    .line 149
    .line 150
    invoke-virtual {p0, p1, p3, p2}, LI/C0$d;->h(Ljava/lang/Object;Ljava/lang/Object;LI/E;)V

    .line 151
    .line 152
    .line 153
    :cond_b
    return-object v4
.end method

.method public static final c(LI/C0;Ljava/lang/Object;Ljava/lang/Object;LI/E;LI/S0;Lz0/n;I)LI/C0$d;
    .locals 5

    .line 1
    invoke-interface {p5, p0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result p6

    .line 5
    invoke-interface {p5}, Lz0/n;->A()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 10
    .line 11
    if-nez p6, :cond_0

    .line 12
    .line 13
    if-ne v0, v1, :cond_2

    .line 14
    .line 15
    :cond_0
    invoke-static {}, LM0/g$a;->a()LM0/g;

    .line 16
    .line 17
    .line 18
    move-result-object p6

    .line 19
    if-eqz p6, :cond_1

    .line 20
    .line 21
    invoke-virtual {p6}, LM0/g;->e()Loi/l;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    :goto_0
    move-object v2, v0

    .line 26
    goto :goto_1

    .line 27
    :cond_1
    const/4 v0, 0x0

    .line 28
    goto :goto_0

    .line 29
    :goto_1
    invoke-static {p6}, LM0/g$a;->b(LM0/g;)LM0/g;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    :try_start_0
    new-instance v0, LI/C0$d;

    .line 34
    .line 35
    invoke-interface {p4}, LI/S0;->a()Loi/l;

    .line 36
    .line 37
    .line 38
    move-result-object v4

    .line 39
    invoke-interface {v4, p2}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v4

    .line 43
    check-cast v4, LI/s;

    .line 44
    .line 45
    invoke-virtual {v4}, LI/s;->d()V

    .line 46
    .line 47
    .line 48
    invoke-direct {v0, p0, p1, v4, p4}, LI/C0$d;-><init>(LI/C0;Ljava/lang/Object;LI/s;LI/S0;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 49
    .line 50
    .line 51
    invoke-static {p6, v3, v2}, LM0/g$a;->d(LM0/g;LM0/g;Loi/l;)V

    .line 52
    .line 53
    .line 54
    invoke-interface {p5, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    :cond_2
    check-cast v0, LI/C0$d;

    .line 58
    .line 59
    const/4 p6, 0x0

    .line 60
    move-object p4, p3

    .line 61
    move-object p3, p2

    .line 62
    move-object p2, p1

    .line 63
    move-object p1, v0

    .line 64
    invoke-static/range {p0 .. p6}, LI/P0;->a(LI/C0;LI/C0$d;Ljava/lang/Object;Ljava/lang/Object;LI/E;Lz0/n;I)V

    .line 65
    .line 66
    .line 67
    invoke-interface {p5, p0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result p2

    .line 71
    invoke-interface {p5, p1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result p3

    .line 75
    or-int/2addr p2, p3

    .line 76
    invoke-interface {p5}, Lz0/n;->A()Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object p3

    .line 80
    if-nez p2, :cond_3

    .line 81
    .line 82
    if-ne p3, v1, :cond_4

    .line 83
    .line 84
    :cond_3
    new-instance p3, LD1/h;

    .line 85
    .line 86
    const/4 p2, 0x1

    .line 87
    invoke-direct {p3, p0, p2, p1}, LD1/h;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    invoke-interface {p5, p3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 91
    .line 92
    .line 93
    :cond_4
    check-cast p3, Loi/l;

    .line 94
    .line 95
    invoke-static {p1, p3, p5}, Lz0/V;->c(Ljava/lang/Object;Loi/l;Lz0/n;)V

    .line 96
    .line 97
    .line 98
    return-object p1

    .line 99
    :catchall_0
    move-exception v0

    .line 100
    move-object p0, v0

    .line 101
    invoke-static {p6, v3, v2}, LM0/g$a;->d(LM0/g;LM0/g;Loi/l;)V

    .line 102
    .line 103
    .line 104
    throw p0
.end method

.method public static final d(LI/b0;Ljava/lang/String;Lz0/n;I)LI/C0;
    .locals 6

    .line 1
    and-int/lit8 v0, p3, 0xe

    .line 2
    .line 3
    xor-int/lit8 v0, v0, 0x6

    .line 4
    .line 5
    const/4 v1, 0x4

    .line 6
    const/4 v2, 0x0

    .line 7
    if-le v0, v1, :cond_0

    .line 8
    .line 9
    invoke-interface {p2, p0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_1

    .line 14
    .line 15
    :cond_0
    and-int/lit8 p3, p3, 0x6

    .line 16
    .line 17
    if-ne p3, v1, :cond_2

    .line 18
    .line 19
    :cond_1
    const/4 p3, 0x1

    .line 20
    goto :goto_0

    .line 21
    :cond_2
    move p3, v2

    .line 22
    :goto_0
    invoke-interface {p2}, Lz0/n;->A()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 27
    .line 28
    const/4 v3, 0x0

    .line 29
    if-nez p3, :cond_3

    .line 30
    .line 31
    if-ne v0, v1, :cond_5

    .line 32
    .line 33
    :cond_3
    invoke-static {}, LM0/g$a;->a()LM0/g;

    .line 34
    .line 35
    .line 36
    move-result-object p3

    .line 37
    if-eqz p3, :cond_4

    .line 38
    .line 39
    invoke-virtual {p3}, LM0/g;->e()Loi/l;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    goto :goto_1

    .line 44
    :cond_4
    move-object v0, v3

    .line 45
    :goto_1
    invoke-static {p3}, LM0/g$a;->b(LM0/g;)LM0/g;

    .line 46
    .line 47
    .line 48
    move-result-object v4

    .line 49
    :try_start_0
    new-instance v5, LI/C0;

    .line 50
    .line 51
    invoke-direct {v5, p0, v3, p1}, LI/C0;-><init>(LI/b0;LI/C0;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 52
    .line 53
    .line 54
    invoke-static {p3, v4, v0}, LM0/g$a;->d(LM0/g;LM0/g;Loi/l;)V

    .line 55
    .line 56
    .line 57
    invoke-interface {p2, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    move-object v0, v5

    .line 61
    :cond_5
    check-cast v0, LI/C0;

    .line 62
    .line 63
    const p1, -0x50e46740

    .line 64
    .line 65
    .line 66
    invoke-interface {p2, p1}, Lz0/n;->P(I)V

    .line 67
    .line 68
    .line 69
    iget-object p0, p0, LI/b0;->c:Lz0/C0;

    .line 70
    .line 71
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    invoke-virtual {v0, p0, p2, v2}, LI/C0;->a(Ljava/lang/Object;Lz0/n;I)V

    .line 76
    .line 77
    .line 78
    invoke-interface {p2}, Lz0/n;->J()V

    .line 79
    .line 80
    .line 81
    invoke-interface {p2, v0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result p0

    .line 85
    invoke-interface {p2}, Lz0/n;->A()Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    if-nez p0, :cond_6

    .line 90
    .line 91
    if-ne p1, v1, :cond_7

    .line 92
    .line 93
    :cond_6
    new-instance p1, LI/E0;

    .line 94
    .line 95
    const/4 p0, 0x0

    .line 96
    invoke-direct {p1, v0, p0}, LI/E0;-><init>(Ljava/lang/Object;I)V

    .line 97
    .line 98
    .line 99
    invoke-interface {p2, p1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 100
    .line 101
    .line 102
    :cond_7
    check-cast p1, Loi/l;

    .line 103
    .line 104
    invoke-static {v0, p1, p2}, Lz0/V;->c(Ljava/lang/Object;Loi/l;Lz0/n;)V

    .line 105
    .line 106
    .line 107
    return-object v0

    .line 108
    :catchall_0
    move-exception p0

    .line 109
    invoke-static {p3, v4, v0}, LM0/g$a;->d(LM0/g;LM0/g;Loi/l;)V

    .line 110
    .line 111
    .line 112
    throw p0
.end method

.method public static final e(Ljava/lang/Object;Ljava/lang/String;Lz0/n;II)LI/C0;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;",
            "Ljava/lang/String;",
            "Lz0/n;",
            "II)",
            "LI/C0<",
            "TT;>;"
        }
    .end annotation

    .line 1
    and-int/lit8 p4, p4, 0x2

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p4, :cond_0

    .line 5
    .line 6
    move-object p1, v0

    .line 7
    :cond_0
    invoke-interface {p2}, Lz0/n;->A()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p4

    .line 11
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 12
    .line 13
    if-ne p4, v1, :cond_1

    .line 14
    .line 15
    new-instance p4, LI/C0;

    .line 16
    .line 17
    new-instance v2, LI/b0;

    .line 18
    .line 19
    invoke-direct {v2, p0}, LI/b0;-><init>(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    invoke-direct {p4, v2, v0, p1}, LI/C0;-><init>(LI/b0;LI/C0;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    invoke-interface {p2, p4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    :cond_1
    check-cast p4, LI/C0;

    .line 29
    .line 30
    and-int/lit8 p1, p3, 0x8

    .line 31
    .line 32
    or-int/lit8 p1, p1, 0x30

    .line 33
    .line 34
    and-int/lit8 p3, p3, 0xe

    .line 35
    .line 36
    or-int/2addr p1, p3

    .line 37
    invoke-virtual {p4, p0, p2, p1}, LI/C0;->a(Ljava/lang/Object;Lz0/n;I)V

    .line 38
    .line 39
    .line 40
    invoke-interface {p2}, Lz0/n;->A()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    if-ne p0, v1, :cond_2

    .line 45
    .line 46
    new-instance p0, LD1/g;

    .line 47
    .line 48
    const/4 p1, 0x1

    .line 49
    invoke-direct {p0, p4, p1}, LD1/g;-><init>(Ljava/lang/Object;I)V

    .line 50
    .line 51
    .line 52
    invoke-interface {p2, p0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    :cond_2
    check-cast p0, Loi/l;

    .line 56
    .line 57
    invoke-static {p4, p0, p2}, Lz0/V;->c(Ljava/lang/Object;Loi/l;Lz0/n;)V

    .line 58
    .line 59
    .line 60
    return-object p4
.end method
