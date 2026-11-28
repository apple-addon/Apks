.class public final Lm1/K0;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Lm1/K0$a;

.field public static final b:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lm1/K0$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lm1/K0;->a:Lm1/K0$a;

    .line 7
    .line 8
    new-instance v0, Ljava/lang/Object;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lm1/K0;->b:Ljava/lang/Object;

    .line 14
    .line 15
    return-void
.end method

.method public static final a(LO0/i;Loi/p;Lz0/n;II)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO0/i;",
            "Loi/p<",
            "-",
            "Lm1/N0;",
            "-",
            "LO1/a;",
            "+",
            "Lm1/b0;",
            ">;",
            "Lz0/n;",
            "II)V"
        }
    .end annotation

    .line 1
    const v0, -0x4d634bd0    # -1.824273E-8f

    .line 2
    .line 3
    .line 4
    invoke-interface {p2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object p2

    .line 8
    and-int/lit8 v0, p4, 0x1

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    or-int/lit8 v1, p3, 0x6

    .line 13
    .line 14
    goto :goto_1

    .line 15
    :cond_0
    and-int/lit8 v1, p3, 0x6

    .line 16
    .line 17
    if-nez v1, :cond_2

    .line 18
    .line 19
    invoke-virtual {p2, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_1

    .line 24
    .line 25
    const/4 v1, 0x4

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    const/4 v1, 0x2

    .line 28
    :goto_0
    or-int/2addr v1, p3

    .line 29
    goto :goto_1

    .line 30
    :cond_2
    move v1, p3

    .line 31
    :goto_1
    and-int/lit8 v2, p3, 0x30

    .line 32
    .line 33
    if-nez v2, :cond_4

    .line 34
    .line 35
    invoke-virtual {p2, p1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    if-eqz v2, :cond_3

    .line 40
    .line 41
    const/16 v2, 0x20

    .line 42
    .line 43
    goto :goto_2

    .line 44
    :cond_3
    const/16 v2, 0x10

    .line 45
    .line 46
    :goto_2
    or-int/2addr v1, v2

    .line 47
    :cond_4
    and-int/lit8 v2, v1, 0x13

    .line 48
    .line 49
    const/16 v3, 0x12

    .line 50
    .line 51
    if-eq v2, v3, :cond_5

    .line 52
    .line 53
    const/4 v2, 0x1

    .line 54
    goto :goto_3

    .line 55
    :cond_5
    const/4 v2, 0x0

    .line 56
    :goto_3
    and-int/lit8 v3, v1, 0x1

    .line 57
    .line 58
    invoke-virtual {p2, v3, v2}, Lz0/q;->s(IZ)Z

    .line 59
    .line 60
    .line 61
    move-result v2

    .line 62
    if-eqz v2, :cond_8

    .line 63
    .line 64
    if-eqz v0, :cond_6

    .line 65
    .line 66
    sget-object p0, LO0/i$a;->a:LO0/i$a;

    .line 67
    .line 68
    :cond_6
    invoke-virtual {p2}, Lz0/q;->A()Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    sget-object v2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 73
    .line 74
    if-ne v0, v2, :cond_7

    .line 75
    .line 76
    new-instance v0, Lm1/M0;

    .line 77
    .line 78
    invoke-direct {v0}, Lm1/M0;-><init>()V

    .line 79
    .line 80
    .line 81
    invoke-virtual {p2, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    :cond_7
    check-cast v0, Lm1/M0;

    .line 85
    .line 86
    shl-int/lit8 v1, v1, 0x3

    .line 87
    .line 88
    and-int/lit16 v1, v1, 0x3f0

    .line 89
    .line 90
    invoke-static {v0, p0, p1, p2, v1}, Lm1/K0;->b(Lm1/M0;LO0/i;Loi/p;Lz0/n;I)V

    .line 91
    .line 92
    .line 93
    goto :goto_4

    .line 94
    :cond_8
    invoke-virtual {p2}, Lz0/q;->I()V

    .line 95
    .line 96
    .line 97
    :goto_4
    invoke-virtual {p2}, Lz0/q;->a0()Lz0/S0;

    .line 98
    .line 99
    .line 100
    move-result-object p2

    .line 101
    if-eqz p2, :cond_9

    .line 102
    .line 103
    new-instance v0, Lm1/K0$b;

    .line 104
    .line 105
    invoke-direct {v0, p0, p1, p3, p4}, Lm1/K0$b;-><init>(LO0/i;Loi/p;II)V

    .line 106
    .line 107
    .line 108
    iput-object v0, p2, Lz0/S0;->d:Loi/p;

    .line 109
    .line 110
    :cond_9
    return-void
.end method

.method public static final b(Lm1/M0;LO0/i;Loi/p;Lz0/n;I)V
    .locals 8

    .line 1
    const/4 v0, 0x1

    .line 2
    const v1, -0x1e845847

    .line 3
    .line 4
    .line 5
    invoke-interface {p3, v1}, Lz0/n;->i(I)Lz0/q;

    .line 6
    .line 7
    .line 8
    move-result-object p3

    .line 9
    and-int/lit8 v1, p4, 0x6

    .line 10
    .line 11
    if-nez v1, :cond_1

    .line 12
    .line 13
    invoke-virtual {p3, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    const/4 v1, 0x4

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v1, 0x2

    .line 22
    :goto_0
    or-int/2addr v1, p4

    .line 23
    goto :goto_1

    .line 24
    :cond_1
    move v1, p4

    .line 25
    :goto_1
    and-int/lit8 v2, p4, 0x30

    .line 26
    .line 27
    if-nez v2, :cond_3

    .line 28
    .line 29
    invoke-virtual {p3, p1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-eqz v2, :cond_2

    .line 34
    .line 35
    const/16 v2, 0x20

    .line 36
    .line 37
    goto :goto_2

    .line 38
    :cond_2
    const/16 v2, 0x10

    .line 39
    .line 40
    :goto_2
    or-int/2addr v1, v2

    .line 41
    :cond_3
    and-int/lit16 v2, p4, 0x180

    .line 42
    .line 43
    if-nez v2, :cond_5

    .line 44
    .line 45
    invoke-virtual {p3, p2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    if-eqz v2, :cond_4

    .line 50
    .line 51
    const/16 v2, 0x100

    .line 52
    .line 53
    goto :goto_3

    .line 54
    :cond_4
    const/16 v2, 0x80

    .line 55
    .line 56
    :goto_3
    or-int/2addr v1, v2

    .line 57
    :cond_5
    and-int/lit16 v2, v1, 0x93

    .line 58
    .line 59
    const/16 v3, 0x92

    .line 60
    .line 61
    const/4 v4, 0x0

    .line 62
    if-eq v2, v3, :cond_6

    .line 63
    .line 64
    move v2, v0

    .line 65
    goto :goto_4

    .line 66
    :cond_6
    move v2, v4

    .line 67
    :goto_4
    and-int/2addr v1, v0

    .line 68
    invoke-virtual {p3, v1, v2}, Lz0/q;->s(IZ)Z

    .line 69
    .line 70
    .line 71
    move-result v1

    .line 72
    if-eqz v1, :cond_b

    .line 73
    .line 74
    iget-wide v1, p3, Lz0/q;->T:J

    .line 75
    .line 76
    invoke-static {v1, v2}, Ljava/lang/Long;->hashCode(J)I

    .line 77
    .line 78
    .line 79
    move-result v1

    .line 80
    invoke-virtual {p3}, Lz0/q;->L()Lz0/q$b;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    invoke-static {p1, p3}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 85
    .line 86
    .line 87
    move-result-object v3

    .line 88
    invoke-virtual {p3}, Lz0/q;->T()Lz0/J0;

    .line 89
    .line 90
    .line 91
    move-result-object v5

    .line 92
    sget-object v6, Lo1/E;->v0:Lo1/E$a;

    .line 93
    .line 94
    invoke-virtual {p3}, Lz0/q;->G()V

    .line 95
    .line 96
    .line 97
    iget-boolean v7, p3, Lz0/q;->S:Z

    .line 98
    .line 99
    if-eqz v7, :cond_7

    .line 100
    .line 101
    invoke-virtual {p3, v6}, Lz0/q;->H(Loi/a;)V

    .line 102
    .line 103
    .line 104
    goto :goto_5

    .line 105
    :cond_7
    invoke-virtual {p3}, Lz0/q;->r()V

    .line 106
    .line 107
    .line 108
    :goto_5
    iget-object v6, p0, Lm1/M0;->c:Lm1/M0$e;

    .line 109
    .line 110
    invoke-static {p0, v6, p3}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 111
    .line 112
    .line 113
    iget-object v6, p0, Lm1/M0;->d:Lm1/M0$c;

    .line 114
    .line 115
    invoke-static {v2, v6, p3}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 116
    .line 117
    .line 118
    iget-object v2, p0, Lm1/M0;->e:Lm1/M0$d;

    .line 119
    .line 120
    invoke-static {p2, v2, p3}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 121
    .line 122
    .line 123
    sget-object v2, Lo1/g;->I:Lo1/g$a;

    .line 124
    .line 125
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 126
    .line 127
    .line 128
    sget-object v2, Lo1/g$a;->e:Lo1/g$a$e;

    .line 129
    .line 130
    invoke-static {v5, v2, p3}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 131
    .line 132
    .line 133
    sget-object v2, Lo1/g$a;->h:Lo1/g$a$a;

    .line 134
    .line 135
    invoke-static {p3, v2}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 136
    .line 137
    .line 138
    sget-object v2, Lo1/g$a;->d:Lo1/g$a$d;

    .line 139
    .line 140
    invoke-static {v3, v2, p3}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 141
    .line 142
    .line 143
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 144
    .line 145
    .line 146
    move-result-object v1

    .line 147
    sget-object v2, Lo1/g$a;->g:Lo1/g$a$b;

    .line 148
    .line 149
    invoke-static {p3, v1, v2}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 150
    .line 151
    .line 152
    invoke-virtual {p3, v0}, Lz0/q;->Y(Z)V

    .line 153
    .line 154
    .line 155
    invoke-virtual {p3}, Lz0/q;->j()Z

    .line 156
    .line 157
    .line 158
    move-result v1

    .line 159
    if-nez v1, :cond_a

    .line 160
    .line 161
    const v1, -0x4b0e8d74

    .line 162
    .line 163
    .line 164
    invoke-virtual {p3, v1}, Lz0/q;->P(I)V

    .line 165
    .line 166
    .line 167
    invoke-virtual {p3, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 168
    .line 169
    .line 170
    move-result v1

    .line 171
    invoke-virtual {p3}, Lz0/q;->A()Ljava/lang/Object;

    .line 172
    .line 173
    .line 174
    move-result-object v2

    .line 175
    if-nez v1, :cond_8

    .line 176
    .line 177
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 178
    .line 179
    if-ne v2, v1, :cond_9

    .line 180
    .line 181
    :cond_8
    new-instance v2, Lbh/a;

    .line 182
    .line 183
    invoke-direct {v2, p0, v0}, Lbh/a;-><init>(Ljava/lang/Object;I)V

    .line 184
    .line 185
    .line 186
    invoke-virtual {p3, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 187
    .line 188
    .line 189
    :cond_9
    check-cast v2, Loi/a;

    .line 190
    .line 191
    sget-object v0, Lz0/V;->a:Lz0/S;

    .line 192
    .line 193
    invoke-virtual {p3, v2}, Lz0/q;->D(Loi/a;)V

    .line 194
    .line 195
    .line 196
    :goto_6
    invoke-virtual {p3, v4}, Lz0/q;->Y(Z)V

    .line 197
    .line 198
    .line 199
    goto :goto_7

    .line 200
    :cond_a
    const v0, -0x4b78b857

    .line 201
    .line 202
    .line 203
    invoke-virtual {p3, v0}, Lz0/q;->P(I)V

    .line 204
    .line 205
    .line 206
    goto :goto_6

    .line 207
    :cond_b
    invoke-virtual {p3}, Lz0/q;->I()V

    .line 208
    .line 209
    .line 210
    :goto_7
    invoke-virtual {p3}, Lz0/q;->a0()Lz0/S0;

    .line 211
    .line 212
    .line 213
    move-result-object p3

    .line 214
    if-eqz p3, :cond_c

    .line 215
    .line 216
    new-instance v0, Lm1/L0;

    .line 217
    .line 218
    invoke-direct {v0, p0, p1, p2, p4}, Lm1/L0;-><init>(Lm1/M0;LO0/i;Loi/p;I)V

    .line 219
    .line 220
    .line 221
    iput-object v0, p3, Lz0/S0;->d:Loi/p;

    .line 222
    .line 223
    :cond_c
    return-void
.end method
