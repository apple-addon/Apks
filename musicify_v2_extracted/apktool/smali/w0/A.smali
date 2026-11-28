.class public final Lw0/A;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Lw0/A;

.field public static final b:F

.field public static final c:F

.field public static final d:F

.field public static final e:F


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lw0/A;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lw0/A;->a:Lw0/A;

    .line 7
    .line 8
    sget-object v0, Ly0/L;->a:Ly0/m;

    .line 9
    .line 10
    sget v0, Ly0/L;->f:F

    .line 11
    .line 12
    sput v0, Lw0/A;->b:F

    .line 13
    .line 14
    const/16 v0, 0x38

    .line 15
    .line 16
    int-to-float v0, v0

    .line 17
    const/16 v1, 0x280

    .line 18
    .line 19
    int-to-float v1, v1

    .line 20
    sput v1, Lw0/A;->c:F

    .line 21
    .line 22
    sput v0, Lw0/A;->d:F

    .line 23
    .line 24
    const/16 v0, 0x7d

    .line 25
    .line 26
    int-to-float v0, v0

    .line 27
    sput v0, Lw0/A;->e:F

    .line 28
    .line 29
    return-void
.end method

.method public static b(Lz0/n;)J
    .locals 2

    .line 1
    sget-object v0, Ly0/I;->a:Ly0/m;

    .line 2
    .line 3
    invoke-static {v0, p0}, Lw0/q0;->e(Ly0/m;Lz0/n;)J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    const p0, 0x3ea3d70a    # 0.32f

    .line 8
    .line 9
    .line 10
    invoke-static {v0, v1, p0}, LV0/y;->b(JF)J

    .line 11
    .line 12
    .line 13
    move-result-wide v0

    .line 14
    return-wide v0
.end method


# virtual methods
.method public final a(LO0/i$a;FFLa0/a;JLz0/n;I)V
    .locals 22

    .line 1
    move/from16 v8, p8

    .line 2
    .line 3
    const v0, -0x515137eb

    .line 4
    .line 5
    .line 6
    move-object/from16 v1, p7

    .line 7
    .line 8
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    or-int/lit16 v1, v8, 0x25b6

    .line 13
    .line 14
    and-int/lit16 v2, v1, 0x2493

    .line 15
    .line 16
    const/16 v3, 0x2492

    .line 17
    .line 18
    const/4 v4, 0x0

    .line 19
    const/4 v5, 0x1

    .line 20
    if-eq v2, v3, :cond_0

    .line 21
    .line 22
    move v2, v5

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    move v2, v4

    .line 25
    :goto_0
    and-int/2addr v1, v5

    .line 26
    invoke-virtual {v0, v1, v2}, Lz0/q;->s(IZ)Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-eqz v1, :cond_5

    .line 31
    .line 32
    invoke-virtual {v0}, Lz0/q;->z0()V

    .line 33
    .line 34
    .line 35
    and-int/lit8 v1, v8, 0x1

    .line 36
    .line 37
    if-eqz v1, :cond_2

    .line 38
    .line 39
    invoke-virtual {v0}, Lz0/q;->g0()Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-eqz v1, :cond_1

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_1
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 47
    .line 48
    .line 49
    move-object/from16 v1, p1

    .line 50
    .line 51
    move/from16 v2, p2

    .line 52
    .line 53
    move/from16 v3, p3

    .line 54
    .line 55
    move-object/from16 v10, p4

    .line 56
    .line 57
    move-wide/from16 v11, p5

    .line 58
    .line 59
    goto :goto_2

    .line 60
    :cond_2
    :goto_1
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 61
    .line 62
    sget v2, Ly0/L;->e:F

    .line 63
    .line 64
    sget v3, Ly0/L;->d:F

    .line 65
    .line 66
    sget-object v6, Lw0/d4;->a:Lz0/E1;

    .line 67
    .line 68
    invoke-virtual {v0, v6}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v6

    .line 72
    check-cast v6, Lw0/c4;

    .line 73
    .line 74
    iget-object v6, v6, Lw0/c4;->e:La0/a;

    .line 75
    .line 76
    sget-object v7, Ly0/L;->c:Ly0/m;

    .line 77
    .line 78
    invoke-static {v7, v0}, Lw0/q0;->e(Ly0/m;Lz0/n;)J

    .line 79
    .line 80
    .line 81
    move-result-wide v9

    .line 82
    move-wide v11, v9

    .line 83
    move-object v10, v6

    .line 84
    :goto_2
    invoke-virtual {v0}, Lz0/q;->Z()V

    .line 85
    .line 86
    .line 87
    const v6, 0x7f14066a

    .line 88
    .line 89
    .line 90
    invoke-static {v0, v6}, LB3/h;->l(Lz0/n;I)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v6

    .line 94
    const/4 v7, 0x0

    .line 95
    sget v9, Lw0/k4;->a:F

    .line 96
    .line 97
    invoke-static {v1, v7, v9, v5}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 98
    .line 99
    .line 100
    move-result-object v7

    .line 101
    invoke-virtual {v0, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    move-result v9

    .line 105
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v13

    .line 109
    if-nez v9, :cond_3

    .line 110
    .line 111
    sget-object v9, Lz0/n$a;->a:Lz0/n$a$a;

    .line 112
    .line 113
    if-ne v13, v9, :cond_4

    .line 114
    .line 115
    :cond_3
    new-instance v13, LU5/p;

    .line 116
    .line 117
    const/4 v9, 0x2

    .line 118
    invoke-direct {v13, v6, v9}, LU5/p;-><init>(Ljava/lang/String;I)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {v0, v13}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 122
    .line 123
    .line 124
    :cond_4
    check-cast v13, Loi/l;

    .line 125
    .line 126
    invoke-static {v7, v4, v13}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    .line 127
    .line 128
    .line 129
    move-result-object v9

    .line 130
    new-instance v4, Lw0/z;

    .line 131
    .line 132
    invoke-direct {v4, v2, v3}, Lw0/z;-><init>(FF)V

    .line 133
    .line 134
    .line 135
    const v6, -0x3df6a050

    .line 136
    .line 137
    .line 138
    invoke-static {v6, v5, v4, v0}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 139
    .line 140
    .line 141
    move-result-object v18

    .line 142
    const/16 v16, 0x0

    .line 143
    .line 144
    const/16 v17, 0x0

    .line 145
    .line 146
    const-wide/16 v13, 0x0

    .line 147
    .line 148
    const/4 v15, 0x0

    .line 149
    const/high16 v20, 0xc00000

    .line 150
    .line 151
    const/16 v21, 0x78

    .line 152
    .line 153
    move-object/from16 v19, v0

    .line 154
    .line 155
    invoke-static/range {v9 .. v21}, Lw0/m5;->a(LO0/i;LV0/f0;JJFFLK/M;Loi/p;Lz0/n;II)V

    .line 156
    .line 157
    .line 158
    move v4, v3

    .line 159
    move-object v5, v10

    .line 160
    move-wide v6, v11

    .line 161
    move v3, v2

    .line 162
    move-object v2, v1

    .line 163
    goto :goto_3

    .line 164
    :cond_5
    move-object/from16 v19, v0

    .line 165
    .line 166
    invoke-virtual/range {v19 .. v19}, Lz0/q;->I()V

    .line 167
    .line 168
    .line 169
    move-object/from16 v2, p1

    .line 170
    .line 171
    move/from16 v3, p2

    .line 172
    .line 173
    move/from16 v4, p3

    .line 174
    .line 175
    move-object/from16 v5, p4

    .line 176
    .line 177
    move-wide/from16 v6, p5

    .line 178
    .line 179
    :goto_3
    invoke-virtual/range {v19 .. v19}, Lz0/q;->a0()Lz0/S0;

    .line 180
    .line 181
    .line 182
    move-result-object v9

    .line 183
    if-eqz v9, :cond_6

    .line 184
    .line 185
    new-instance v0, Lw0/y;

    .line 186
    .line 187
    move-object/from16 v1, p0

    .line 188
    .line 189
    invoke-direct/range {v0 .. v8}, Lw0/y;-><init>(Lw0/A;LO0/i$a;FFLa0/a;JI)V

    .line 190
    .line 191
    .line 192
    iput-object v0, v9, Lz0/S0;->d:Loi/p;

    .line 193
    .line 194
    :cond_6
    return-void
.end method
