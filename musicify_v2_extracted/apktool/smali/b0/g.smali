.class public final Lb0/g;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:F

.field public static final b:F


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const/16 v0, 0x19

    .line 2
    .line 3
    int-to-float v0, v0

    .line 4
    sput v0, Lb0/g;->a:F

    .line 5
    .line 6
    const/high16 v1, 0x40000000    # 2.0f

    .line 7
    .line 8
    mul-float/2addr v0, v1

    .line 9
    const v1, 0x401a827a

    .line 10
    .line 11
    .line 12
    div-float/2addr v0, v1

    .line 13
    sput v0, Lb0/g;->b:F

    .line 14
    .line 15
    return-void
.end method

.method public static final a(Lp0/r;LO0/i;JLz0/n;II)V
    .locals 8

    .line 1
    const v0, 0x69deb1cb

    .line 2
    .line 3
    .line 4
    invoke-interface {p4, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    const/4 v2, 0x4

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    move v1, v2

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v1, 0x2

    .line 18
    :goto_0
    or-int/2addr v1, p5

    .line 19
    invoke-virtual {v0, p1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    if-eqz v3, :cond_1

    .line 24
    .line 25
    const/16 v3, 0x20

    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_1
    const/16 v3, 0x10

    .line 29
    .line 30
    :goto_1
    or-int/2addr v1, v3

    .line 31
    and-int/lit16 v3, p5, 0x180

    .line 32
    .line 33
    if-nez v3, :cond_3

    .line 34
    .line 35
    and-int/lit8 v3, p6, 0x4

    .line 36
    .line 37
    if-nez v3, :cond_2

    .line 38
    .line 39
    invoke-virtual {v0, p2, p3}, Lz0/q;->f(J)Z

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    if-eqz v3, :cond_2

    .line 44
    .line 45
    const/16 v3, 0x100

    .line 46
    .line 47
    goto :goto_2

    .line 48
    :cond_2
    const/16 v3, 0x80

    .line 49
    .line 50
    :goto_2
    or-int/2addr v1, v3

    .line 51
    :cond_3
    and-int/lit16 v3, v1, 0x93

    .line 52
    .line 53
    const/16 v4, 0x92

    .line 54
    .line 55
    const/4 v6, 0x0

    .line 56
    const/4 v7, 0x1

    .line 57
    if-eq v3, v4, :cond_4

    .line 58
    .line 59
    move v3, v7

    .line 60
    goto :goto_3

    .line 61
    :cond_4
    move v3, v6

    .line 62
    :goto_3
    and-int/lit8 v4, v1, 0x1

    .line 63
    .line 64
    invoke-virtual {v0, v4, v3}, Lz0/q;->s(IZ)Z

    .line 65
    .line 66
    .line 67
    move-result v3

    .line 68
    if-eqz v3, :cond_b

    .line 69
    .line 70
    invoke-virtual {v0}, Lz0/q;->z0()V

    .line 71
    .line 72
    .line 73
    and-int/lit8 v3, p5, 0x1

    .line 74
    .line 75
    if-eqz v3, :cond_6

    .line 76
    .line 77
    invoke-virtual {v0}, Lz0/q;->g0()Z

    .line 78
    .line 79
    .line 80
    move-result v3

    .line 81
    if-eqz v3, :cond_5

    .line 82
    .line 83
    goto :goto_4

    .line 84
    :cond_5
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 85
    .line 86
    .line 87
    and-int/lit8 v3, p6, 0x4

    .line 88
    .line 89
    if-eqz v3, :cond_7

    .line 90
    .line 91
    and-int/lit16 v1, v1, -0x381

    .line 92
    .line 93
    goto :goto_5

    .line 94
    :cond_6
    :goto_4
    and-int/lit8 v3, p6, 0x4

    .line 95
    .line 96
    if-eqz v3, :cond_7

    .line 97
    .line 98
    and-int/lit16 v1, v1, -0x381

    .line 99
    .line 100
    const-wide p2, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    :cond_7
    :goto_5
    invoke-virtual {v0}, Lz0/q;->Z()V

    .line 106
    .line 107
    .line 108
    and-int/lit8 v1, v1, 0xe

    .line 109
    .line 110
    if-eq v1, v2, :cond_8

    .line 111
    .line 112
    move v2, v6

    .line 113
    goto :goto_6

    .line 114
    :cond_8
    move v2, v7

    .line 115
    :goto_6
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object v3

    .line 119
    if-nez v2, :cond_9

    .line 120
    .line 121
    sget-object v2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 122
    .line 123
    if-ne v3, v2, :cond_a

    .line 124
    .line 125
    :cond_9
    new-instance v3, LSb/F5;

    .line 126
    .line 127
    const/4 v2, 0x2

    .line 128
    invoke-direct {v3, p0, v2}, LSb/F5;-><init>(Ljava/lang/Object;I)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {v0, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 132
    .line 133
    .line 134
    :cond_a
    check-cast v3, Loi/l;

    .line 135
    .line 136
    invoke-static {p1, v6, v3}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    .line 137
    .line 138
    .line 139
    move-result-object v2

    .line 140
    sget-object v3, LO0/c$a;->b:LO0/e;

    .line 141
    .line 142
    new-instance v4, Lb0/b;

    .line 143
    .line 144
    invoke-direct {v4, p2, p3, v2}, Lb0/b;-><init>(JLO0/i;)V

    .line 145
    .line 146
    .line 147
    const v2, -0x628ed1fe

    .line 148
    .line 149
    .line 150
    invoke-static {v2, v7, v4, v0}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 151
    .line 152
    .line 153
    move-result-object v2

    .line 154
    or-int/lit16 v1, v1, 0x1b0

    .line 155
    .line 156
    invoke-static {p0, v3, v2, v0, v1}, Lp0/j;->a(Lp0/r;LO0/c;LH0/h;Lz0/n;I)V

    .line 157
    .line 158
    .line 159
    :goto_7
    move-wide v3, p2

    .line 160
    goto :goto_8

    .line 161
    :cond_b
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 162
    .line 163
    .line 164
    goto :goto_7

    .line 165
    :goto_8
    invoke-virtual {v0}, Lz0/q;->a0()Lz0/S0;

    .line 166
    .line 167
    .line 168
    move-result-object p2

    .line 169
    if-eqz p2, :cond_c

    .line 170
    .line 171
    new-instance v0, Lb0/c;

    .line 172
    .line 173
    move-object v1, p0

    .line 174
    move-object v2, p1

    .line 175
    move v5, p5

    .line 176
    move v6, p6

    .line 177
    invoke-direct/range {v0 .. v6}, Lb0/c;-><init>(Lp0/r;LO0/i;JII)V

    .line 178
    .line 179
    .line 180
    iput-object v0, p2, Lz0/S0;->d:Loi/p;

    .line 181
    .line 182
    :cond_c
    return-void
.end method

.method public static final b(LO0/i;Lz0/n;II)V
    .locals 5

    .line 1
    const v0, 0x29616e63

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    and-int/lit8 v0, p3, 0x1

    .line 9
    .line 10
    const/4 v1, 0x2

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    or-int/lit8 v2, p2, 0x6

    .line 14
    .line 15
    goto :goto_1

    .line 16
    :cond_0
    invoke-virtual {p1, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-eqz v2, :cond_1

    .line 21
    .line 22
    const/4 v2, 0x4

    .line 23
    goto :goto_0

    .line 24
    :cond_1
    move v2, v1

    .line 25
    :goto_0
    or-int/2addr v2, p2

    .line 26
    :goto_1
    and-int/lit8 v3, v2, 0x3

    .line 27
    .line 28
    const/4 v4, 0x1

    .line 29
    if-eq v3, v1, :cond_2

    .line 30
    .line 31
    move v1, v4

    .line 32
    goto :goto_2

    .line 33
    :cond_2
    const/4 v1, 0x0

    .line 34
    :goto_2
    and-int/2addr v2, v4

    .line 35
    invoke-virtual {p1, v2, v1}, Lz0/q;->s(IZ)Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-eqz v1, :cond_4

    .line 40
    .line 41
    if-eqz v0, :cond_3

    .line 42
    .line 43
    sget-object p0, LO0/i$a;->a:LO0/i$a;

    .line 44
    .line 45
    :cond_3
    sget v0, Lb0/g;->b:F

    .line 46
    .line 47
    sget v1, Lb0/g;->a:F

    .line 48
    .line 49
    invoke-static {p0, v0, v1}, LS/f1;->p(LO0/i;FF)LO0/i;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    new-instance v1, Lb0/e;

    .line 54
    .line 55
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 56
    .line 57
    .line 58
    sget-object v2, Lp1/G0;->a:Lp1/G0$a;

    .line 59
    .line 60
    invoke-static {v0, v2, v1}, LO0/h;->a(LO0/i;Lp1/G0$a;Loi/q;)LO0/i;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    invoke-static {v0, p1}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 65
    .line 66
    .line 67
    goto :goto_3

    .line 68
    :cond_4
    invoke-virtual {p1}, Lz0/q;->I()V

    .line 69
    .line 70
    .line 71
    :goto_3
    invoke-virtual {p1}, Lz0/q;->a0()Lz0/S0;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    if-eqz p1, :cond_5

    .line 76
    .line 77
    new-instance v0, Lb0/d;

    .line 78
    .line 79
    invoke-direct {v0, p2, p3, p0}, Lb0/d;-><init>(IILO0/i;)V

    .line 80
    .line 81
    .line 82
    iput-object v0, p1, Lz0/S0;->d:Loi/p;

    .line 83
    .line 84
    :cond_5
    return-void
.end method
