.class public final LI/g;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:LI/l0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/l0<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x7

    .line 4
    invoke-static {v1, v1, v0, v2}, LI/m;->e(FFLjava/lang/Object;I)LI/l0;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    sput-object v0, LI/g;->a:LI/l0;

    .line 9
    .line 10
    sget-object v0, LI/x1;->a:Ljava/lang/Object;

    .line 11
    .line 12
    new-instance v0, LO1/f;

    .line 13
    .line 14
    const v1, 0x3ecccccd    # 0.4f

    .line 15
    .line 16
    .line 17
    invoke-direct {v0, v1}, LO1/f;-><init>(F)V

    .line 18
    .line 19
    .line 20
    const/high16 v0, 0x3f800000    # 1.0f

    .line 21
    .line 22
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 23
    .line 24
    .line 25
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 26
    .line 27
    .line 28
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 29
    .line 30
    .line 31
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public static final a(FLI/E;Ljava/lang/String;Lz0/n;II)Lz0/D1;
    .locals 8

    .line 1
    and-int/lit8 p5, p5, 0x4

    .line 2
    .line 3
    if-eqz p5, :cond_0

    .line 4
    .line 5
    const-string p2, "DpAnimation"

    .line 6
    .line 7
    :cond_0
    move-object v4, p2

    .line 8
    new-instance v0, LO1/f;

    .line 9
    .line 10
    invoke-direct {v0, p0}, LO1/f;-><init>(F)V

    .line 11
    .line 12
    .line 13
    sget-object v1, LI/i1;->c:LI/T0;

    .line 14
    .line 15
    shl-int/lit8 p0, p4, 0x3

    .line 16
    .line 17
    and-int/lit16 p0, p0, 0x380

    .line 18
    .line 19
    shl-int/lit8 p2, p4, 0x6

    .line 20
    .line 21
    const p4, 0xe000

    .line 22
    .line 23
    .line 24
    and-int/2addr p2, p4

    .line 25
    or-int v6, p0, p2

    .line 26
    .line 27
    const/16 v7, 0x8

    .line 28
    .line 29
    const/4 v3, 0x0

    .line 30
    move-object v2, p1

    .line 31
    move-object v5, p3

    .line 32
    invoke-static/range {v0 .. v7}, LI/g;->c(Ljava/lang/Object;LI/S0;LI/E;Ljava/lang/Float;Ljava/lang/String;Lz0/n;II)Lz0/D1;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    return-object p0
.end method

.method public static final b(FLI/E;Ljava/lang/String;Lz0/n;II)Lz0/D1;
    .locals 10

    .line 1
    and-int/lit8 v0, p5, 0x2

    .line 2
    .line 3
    sget-object v1, LI/g;->a:LI/l0;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    move-object p1, v1

    .line 8
    :cond_0
    and-int/lit8 p5, p5, 0x8

    .line 9
    .line 10
    if-eqz p5, :cond_1

    .line 11
    .line 12
    const-string p2, "FloatAnimation"

    .line 13
    .line 14
    :cond_1
    move-object v6, p2

    .line 15
    const p2, 0x3c23d70a    # 0.01f

    .line 16
    .line 17
    .line 18
    const/4 p5, 0x3

    .line 19
    if-ne p1, v1, :cond_7

    .line 20
    .line 21
    const p1, 0x44316d7f

    .line 22
    .line 23
    .line 24
    invoke-interface {p3, p1}, Lz0/n;->P(I)V

    .line 25
    .line 26
    .line 27
    and-int/lit16 p1, p4, 0x380

    .line 28
    .line 29
    xor-int/lit16 p1, p1, 0x180

    .line 30
    .line 31
    const/16 v0, 0x100

    .line 32
    .line 33
    if-le p1, v0, :cond_2

    .line 34
    .line 35
    invoke-interface {p3, p2}, Lz0/n;->d(F)Z

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    if-nez p1, :cond_3

    .line 40
    .line 41
    :cond_2
    and-int/lit16 p1, p4, 0x180

    .line 42
    .line 43
    if-ne p1, v0, :cond_4

    .line 44
    .line 45
    :cond_3
    const/4 p1, 0x1

    .line 46
    goto :goto_0

    .line 47
    :cond_4
    const/4 p1, 0x0

    .line 48
    :goto_0
    invoke-interface {p3}, Lz0/n;->A()Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    if-nez p1, :cond_5

    .line 53
    .line 54
    sget-object p1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 55
    .line 56
    if-ne v0, p1, :cond_6

    .line 57
    .line 58
    :cond_5
    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    const/4 v0, 0x0

    .line 63
    invoke-static {v0, v0, p1, p5}, LI/m;->e(FFLjava/lang/Object;I)LI/l0;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-interface {p3, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    :cond_6
    move-object p1, v0

    .line 71
    check-cast p1, LI/l0;

    .line 72
    .line 73
    invoke-interface {p3}, Lz0/n;->J()V

    .line 74
    .line 75
    .line 76
    :goto_1
    move-object v4, p1

    .line 77
    goto :goto_2

    .line 78
    :cond_7
    const v0, 0x44331ae5

    .line 79
    .line 80
    .line 81
    invoke-interface {p3, v0}, Lz0/n;->P(I)V

    .line 82
    .line 83
    .line 84
    invoke-interface {p3}, Lz0/n;->J()V

    .line 85
    .line 86
    .line 87
    goto :goto_1

    .line 88
    :goto_2
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 89
    .line 90
    .line 91
    move-result-object v2

    .line 92
    sget-object v3, LI/i1;->a:LI/T0;

    .line 93
    .line 94
    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 95
    .line 96
    .line 97
    move-result-object v5

    .line 98
    and-int/lit8 p0, p4, 0xe

    .line 99
    .line 100
    shl-int/lit8 p1, p4, 0x3

    .line 101
    .line 102
    and-int/lit16 p2, p1, 0x1c00

    .line 103
    .line 104
    or-int/2addr p0, p2

    .line 105
    const p2, 0xe000

    .line 106
    .line 107
    .line 108
    and-int/2addr p2, p1

    .line 109
    or-int/2addr p0, p2

    .line 110
    const/high16 p2, 0x70000

    .line 111
    .line 112
    and-int/2addr p1, p2

    .line 113
    or-int v8, p0, p1

    .line 114
    .line 115
    const/4 v9, 0x0

    .line 116
    move-object v7, p3

    .line 117
    invoke-static/range {v2 .. v9}, LI/g;->c(Ljava/lang/Object;LI/S0;LI/E;Ljava/lang/Float;Ljava/lang/String;Lz0/n;II)Lz0/D1;

    .line 118
    .line 119
    .line 120
    move-result-object p0

    .line 121
    return-object p0
.end method

.method public static final c(Ljava/lang/Object;LI/S0;LI/E;Ljava/lang/Float;Ljava/lang/String;Lz0/n;II)Lz0/D1;
    .locals 14

    .line 1
    move-object/from16 v0, p2

    .line 2
    .line 3
    move-object/from16 v1, p5

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    sget-object v3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 7
    .line 8
    and-int/lit8 v4, p7, 0x8

    .line 9
    .line 10
    const/4 v5, 0x0

    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    move-object v4, v5

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move-object/from16 v4, p3

    .line 16
    .line 17
    :goto_0
    invoke-interface {v1}, Lz0/n;->A()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v6

    .line 21
    if-ne v6, v3, :cond_1

    .line 22
    .line 23
    invoke-static {v5}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 24
    .line 25
    .line 26
    move-result-object v6

    .line 27
    invoke-interface {v1, v6}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    :cond_1
    check-cast v6, Lz0/t0;

    .line 31
    .line 32
    invoke-interface {v1}, Lz0/n;->A()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v7

    .line 36
    if-ne v7, v3, :cond_2

    .line 37
    .line 38
    new-instance v7, LI/c;

    .line 39
    .line 40
    invoke-direct {v7, p0, p1, v4}, LI/c;-><init>(Ljava/lang/Object;LI/S0;Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    invoke-interface {v1, v7}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    :cond_2
    move-object v10, v7

    .line 47
    check-cast v10, LI/c;

    .line 48
    .line 49
    invoke-static {v5, v1}, LC4/f;->j(Ljava/lang/Object;Lz0/n;)Lz0/t0;

    .line 50
    .line 51
    .line 52
    move-result-object v12

    .line 53
    if-eqz v4, :cond_3

    .line 54
    .line 55
    instance-of v7, v0, LI/l0;

    .line 56
    .line 57
    if-eqz v7, :cond_3

    .line 58
    .line 59
    move-object v7, v0

    .line 60
    check-cast v7, LI/l0;

    .line 61
    .line 62
    iget-object v8, v7, LI/l0;->c:Ljava/lang/Object;

    .line 63
    .line 64
    invoke-static {v8, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result v8

    .line 68
    if-nez v8, :cond_3

    .line 69
    .line 70
    new-instance v0, LI/l0;

    .line 71
    .line 72
    iget v8, v7, LI/l0;->a:F

    .line 73
    .line 74
    iget v7, v7, LI/l0;->b:F

    .line 75
    .line 76
    invoke-direct {v0, v8, v7, v4}, LI/l0;-><init>(FFLjava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    :cond_3
    invoke-static {v0, v1}, LC4/f;->j(Ljava/lang/Object;Lz0/n;)Lz0/t0;

    .line 80
    .line 81
    .line 82
    move-result-object v11

    .line 83
    invoke-interface {v1}, Lz0/n;->A()Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    const/4 v4, 0x6

    .line 88
    if-ne v0, v3, :cond_4

    .line 89
    .line 90
    const/4 v0, -0x1

    .line 91
    invoke-static {v0, v4, v5}, LPj/k;->a(IILPj/a;)LPj/c;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    invoke-interface {v1, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    :cond_4
    move-object v9, v0

    .line 99
    check-cast v9, LPj/h;

    .line 100
    .line 101
    invoke-interface {v1, v9}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    move-result v0

    .line 105
    and-int/lit8 v5, p6, 0xe

    .line 106
    .line 107
    xor-int/2addr v5, v4

    .line 108
    const/4 v7, 0x4

    .line 109
    if-le v5, v7, :cond_5

    .line 110
    .line 111
    invoke-interface {v1, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    move-result v5

    .line 115
    if-nez v5, :cond_6

    .line 116
    .line 117
    :cond_5
    and-int/lit8 v4, p6, 0x6

    .line 118
    .line 119
    if-ne v4, v7, :cond_7

    .line 120
    .line 121
    :cond_6
    move v4, v2

    .line 122
    goto :goto_1

    .line 123
    :cond_7
    const/4 v4, 0x0

    .line 124
    :goto_1
    or-int/2addr v0, v4

    .line 125
    invoke-interface {v1}, Lz0/n;->A()Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object v4

    .line 129
    if-nez v0, :cond_8

    .line 130
    .line 131
    if-ne v4, v3, :cond_9

    .line 132
    .line 133
    :cond_8
    new-instance v4, LGj/m;

    .line 134
    .line 135
    invoke-direct {v4, v9, v2, p0}, LGj/m;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 136
    .line 137
    .line 138
    invoke-interface {v1, v4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 139
    .line 140
    .line 141
    :cond_9
    check-cast v4, Loi/a;

    .line 142
    .line 143
    sget-object p0, Lz0/V;->a:Lz0/S;

    .line 144
    .line 145
    invoke-interface {v1, v4}, Lz0/n;->D(Loi/a;)V

    .line 146
    .line 147
    .line 148
    invoke-interface {v1, v9}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 149
    .line 150
    .line 151
    move-result p0

    .line 152
    invoke-interface {v1, v10}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 153
    .line 154
    .line 155
    move-result v0

    .line 156
    or-int/2addr p0, v0

    .line 157
    invoke-interface {v1, v11}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 158
    .line 159
    .line 160
    move-result v0

    .line 161
    or-int/2addr p0, v0

    .line 162
    invoke-interface {v1, v12}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 163
    .line 164
    .line 165
    move-result v0

    .line 166
    or-int/2addr p0, v0

    .line 167
    invoke-interface {v1}, Lz0/n;->A()Ljava/lang/Object;

    .line 168
    .line 169
    .line 170
    move-result-object v0

    .line 171
    if-nez p0, :cond_a

    .line 172
    .line 173
    if-ne v0, v3, :cond_b

    .line 174
    .line 175
    :cond_a
    new-instance v8, LI/f;

    .line 176
    .line 177
    const/4 v13, 0x0

    .line 178
    invoke-direct/range {v8 .. v13}, LI/f;-><init>(LPj/h;LI/c;Lz0/t0;Lz0/t0;Lkotlin/coroutines/Continuation;)V

    .line 179
    .line 180
    .line 181
    invoke-interface {v1, v8}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 182
    .line 183
    .line 184
    move-object v0, v8

    .line 185
    :cond_b
    check-cast v0, Loi/p;

    .line 186
    .line 187
    invoke-static {v9, v0, v1}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 188
    .line 189
    .line 190
    invoke-interface {v6}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 191
    .line 192
    .line 193
    move-result-object p0

    .line 194
    check-cast p0, Lz0/D1;

    .line 195
    .line 196
    if-nez p0, :cond_c

    .line 197
    .line 198
    iget-object p0, v10, LI/c;->c:LI/n;

    .line 199
    .line 200
    :cond_c
    return-object p0
.end method
