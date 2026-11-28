.class public final Lcom/apple/android/music/library3/v0;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/library3/v0$g;
    }
.end annotation


# direct methods
.method public static final a(LO0/i;Lz0/n;I)V
    .locals 8

    .line 1
    const-string v0, "modifier"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const v0, -0x6f6b3c15

    .line 7
    .line 8
    .line 9
    invoke-interface {p1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 10
    .line 11
    .line 12
    move-result-object v5

    .line 13
    invoke-virtual {v5, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    const/4 v0, 0x2

    .line 18
    if-eqz p1, :cond_0

    .line 19
    .line 20
    const/4 p1, 0x4

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    move p1, v0

    .line 23
    :goto_0
    or-int/2addr p1, p2

    .line 24
    const/4 v1, 0x3

    .line 25
    and-int/2addr p1, v1

    .line 26
    if-ne p1, v0, :cond_2

    .line 27
    .line 28
    invoke-virtual {v5}, Lz0/q;->j()Z

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    if-nez p1, :cond_1

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_1
    invoke-virtual {v5}, Lz0/q;->I()V

    .line 36
    .line 37
    .line 38
    goto :goto_2

    .line 39
    :cond_2
    :goto_1
    const p1, 0x7f080857

    .line 40
    .line 41
    .line 42
    const/16 v0, 0x36

    .line 43
    .line 44
    invoke-static {p1, v5, v0}, Lu1/f;->b(ILz0/n;I)Lb1/d;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    const/4 v0, 0x0

    .line 49
    invoke-static {p0, v0, v1}, LS/f1;->w(LO0/i;LO0/e;I)LO0/i;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    const v1, 0x7f0705ef

    .line 54
    .line 55
    .line 56
    invoke-static {v5, v1}, LE1/M;->f(Lz0/n;I)F

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    const v2, 0x7f0705f2

    .line 61
    .line 62
    .line 63
    invoke-static {v5, v2}, LE1/M;->f(Lz0/n;I)F

    .line 64
    .line 65
    .line 66
    move-result v2

    .line 67
    invoke-static {v0, v1, v2}, LS/O0;->g(LO0/i;FF)LO0/i;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    const v0, 0x7f140231

    .line 72
    .line 73
    .line 74
    invoke-static {v5, v0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    const v0, 0x7f0603e5

    .line 79
    .line 80
    .line 81
    invoke-static {v5, v0}, Lu1/a;->a(Lz0/n;I)J

    .line 82
    .line 83
    .line 84
    move-result-wide v0

    .line 85
    new-instance v4, LV0/r;

    .line 86
    .line 87
    const/4 v6, 0x5

    .line 88
    invoke-direct {v4, v0, v1, v6}, LV0/r;-><init>(JI)V

    .line 89
    .line 90
    .line 91
    const/4 v6, 0x0

    .line 92
    const/16 v7, 0x38

    .line 93
    .line 94
    move-object v1, p1

    .line 95
    invoke-static/range {v1 .. v7}, LK/A0;->b(Lb1/d;Ljava/lang/String;LO0/i;LV0/r;Lz0/n;II)V

    .line 96
    .line 97
    .line 98
    :goto_2
    invoke-virtual {v5}, Lz0/q;->a0()Lz0/S0;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    if-eqz p1, :cond_3

    .line 103
    .line 104
    new-instance v0, Lcom/apple/android/music/library3/O;

    .line 105
    .line 106
    const/4 v1, 0x0

    .line 107
    invoke-direct {v0, p2, v1, p0}, Lcom/apple/android/music/library3/O;-><init>(IILjava/lang/Object;)V

    .line 108
    .line 109
    .line 110
    iput-object v0, p1, Lz0/S0;->d:Loi/p;

    .line 111
    .line 112
    :cond_3
    return-void
.end method

.method public static final b(LQ7/e;LU5/x;Lcom/apple/android/music/collection/mediaapi/fragment/U0;LX/g;Lz0/n;I)V
    .locals 7

    .line 1
    const v0, -0x138f6d7c

    .line 2
    .line 3
    .line 4
    invoke-interface {p4, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object p4

    .line 8
    invoke-virtual {p4, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const/4 v1, 0x2

    .line 13
    const/4 v2, 0x4

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    move v0, v2

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move v0, v1

    .line 19
    :goto_0
    or-int/2addr v0, p5

    .line 20
    invoke-virtual {p4, p1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    if-eqz v3, :cond_1

    .line 25
    .line 26
    const/16 v3, 0x20

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_1
    const/16 v3, 0x10

    .line 30
    .line 31
    :goto_1
    or-int/2addr v0, v3

    .line 32
    invoke-virtual {p4, p2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    if-eqz v3, :cond_2

    .line 37
    .line 38
    const/16 v3, 0x100

    .line 39
    .line 40
    goto :goto_2

    .line 41
    :cond_2
    const/16 v3, 0x80

    .line 42
    .line 43
    :goto_2
    or-int/2addr v0, v3

    .line 44
    invoke-virtual {p4, p3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    if-eqz v3, :cond_3

    .line 49
    .line 50
    const/16 v3, 0x800

    .line 51
    .line 52
    goto :goto_3

    .line 53
    :cond_3
    const/16 v3, 0x400

    .line 54
    .line 55
    :goto_3
    or-int/2addr v0, v3

    .line 56
    and-int/lit16 v3, v0, 0x493

    .line 57
    .line 58
    const/16 v4, 0x492

    .line 59
    .line 60
    if-ne v3, v4, :cond_5

    .line 61
    .line 62
    invoke-virtual {p4}, Lz0/q;->j()Z

    .line 63
    .line 64
    .line 65
    move-result v3

    .line 66
    if-nez v3, :cond_4

    .line 67
    .line 68
    goto :goto_4

    .line 69
    :cond_4
    invoke-virtual {p4}, Lz0/q;->I()V

    .line 70
    .line 71
    .line 72
    goto/16 :goto_9

    .line 73
    .line 74
    :cond_5
    :goto_4
    const v3, -0x5d242cbc

    .line 75
    .line 76
    .line 77
    invoke-virtual {p4, v3}, Lz0/q;->P(I)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {p4}, Lz0/q;->A()Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v3

    .line 84
    sget-object v4, Lz0/n$a;->a:Lz0/n$a$a;

    .line 85
    .line 86
    const/4 v5, 0x0

    .line 87
    if-ne v3, v4, :cond_7

    .line 88
    .line 89
    const-class v3, Lcom/apple/android/music/library3/W;

    .line 90
    .line 91
    invoke-virtual {v3}, Ljava/lang/Class;->getEnclosingMethod()Ljava/lang/reflect/Method;

    .line 92
    .line 93
    .line 94
    move-result-object v3

    .line 95
    if-eqz v3, :cond_6

    .line 96
    .line 97
    invoke-virtual {v3}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v3

    .line 101
    goto :goto_5

    .line 102
    :cond_6
    move-object v3, v5

    .line 103
    :goto_5
    invoke-virtual {p4, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 104
    .line 105
    .line 106
    :cond_7
    check-cast v3, Ljava/lang/String;

    .line 107
    .line 108
    const/4 v3, 0x0

    .line 109
    invoke-virtual {p4, v3}, Lz0/q;->Y(Z)V

    .line 110
    .line 111
    .line 112
    if-eqz p0, :cond_8

    .line 113
    .line 114
    iget-object v4, p0, LQ7/e;->a:LQ7/e$a;

    .line 115
    .line 116
    goto :goto_6

    .line 117
    :cond_8
    move-object v4, v5

    .line 118
    :goto_6
    invoke-static {v4}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    if-eqz p0, :cond_9

    .line 122
    .line 123
    iget-object v4, p0, LQ7/e;->a:LQ7/e$a;

    .line 124
    .line 125
    goto :goto_7

    .line 126
    :cond_9
    move-object v4, v5

    .line 127
    :goto_7
    if-nez v4, :cond_a

    .line 128
    .line 129
    const/4 v4, -0x1

    .line 130
    goto :goto_8

    .line 131
    :cond_a
    sget-object v6, Lcom/apple/android/music/library3/v0$g;->a:[I

    .line 132
    .line 133
    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    .line 134
    .line 135
    .line 136
    move-result v4

    .line 137
    aget v4, v6, v4

    .line 138
    .line 139
    :goto_8
    const/4 v6, 0x1

    .line 140
    if-eq v4, v6, :cond_f

    .line 141
    .line 142
    if-eq v4, v1, :cond_e

    .line 143
    .line 144
    const/4 v1, 0x3

    .line 145
    if-eq v4, v1, :cond_d

    .line 146
    .line 147
    if-eq v4, v2, :cond_c

    .line 148
    .line 149
    const v0, -0x47524002

    .line 150
    .line 151
    .line 152
    invoke-virtual {p4, v0}, Lz0/q;->P(I)V

    .line 153
    .line 154
    .line 155
    invoke-virtual {p4, v3}, Lz0/q;->Y(Z)V

    .line 156
    .line 157
    .line 158
    if-eqz p0, :cond_b

    .line 159
    .line 160
    iget-object v5, p0, LQ7/e;->a:LQ7/e$a;

    .line 161
    .line 162
    :cond_b
    invoke-static {v5}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    goto :goto_9

    .line 166
    :cond_c
    const v2, -0x4755c7bb

    .line 167
    .line 168
    .line 169
    invoke-virtual {p4, v2}, Lz0/q;->P(I)V

    .line 170
    .line 171
    .line 172
    and-int/lit8 v2, v0, 0x7e

    .line 173
    .line 174
    shr-int/2addr v0, v1

    .line 175
    and-int/lit16 v0, v0, 0x380

    .line 176
    .line 177
    or-int/2addr v0, v2

    .line 178
    invoke-static {p0, p1, p3, p4, v0}, Lcom/apple/android/music/library3/v0;->d(LQ7/e;LU5/x;LX/g;Lz0/n;I)V

    .line 179
    .line 180
    .line 181
    invoke-virtual {p4, v3}, Lz0/q;->Y(Z)V

    .line 182
    .line 183
    .line 184
    goto :goto_9

    .line 185
    :cond_d
    const v1, -0x4757f846

    .line 186
    .line 187
    .line 188
    invoke-virtual {p4, v1}, Lz0/q;->P(I)V

    .line 189
    .line 190
    .line 191
    and-int/lit8 v0, v0, 0xe

    .line 192
    .line 193
    invoke-static {p0, p4, v0}, Lcom/apple/android/music/library3/v0;->i(LQ7/e;Lz0/n;I)V

    .line 194
    .line 195
    .line 196
    invoke-virtual {p4, v3}, Lz0/q;->Y(Z)V

    .line 197
    .line 198
    .line 199
    goto :goto_9

    .line 200
    :cond_e
    const v1, -0x475a47f0

    .line 201
    .line 202
    .line 203
    invoke-virtual {p4, v1}, Lz0/q;->P(I)V

    .line 204
    .line 205
    .line 206
    and-int/lit8 v0, v0, 0xe

    .line 207
    .line 208
    invoke-static {p0, p4, v0}, Lcom/apple/android/music/library3/v0;->j(LQ7/e;Lz0/n;I)V

    .line 209
    .line 210
    .line 211
    invoke-virtual {p4, v3}, Lz0/q;->Y(Z)V

    .line 212
    .line 213
    .line 214
    goto :goto_9

    .line 215
    :cond_f
    const v1, -0x475e01ea

    .line 216
    .line 217
    .line 218
    invoke-virtual {p4, v1}, Lz0/q;->P(I)V

    .line 219
    .line 220
    .line 221
    and-int/lit16 v0, v0, 0x3fe

    .line 222
    .line 223
    invoke-static {p0, p1, p2, p4, v0}, Lcom/apple/android/music/library3/v0;->e(LQ7/e;LU5/x;Lcom/apple/android/music/collection/mediaapi/fragment/U0;Lz0/n;I)V

    .line 224
    .line 225
    .line 226
    invoke-virtual {p4, v3}, Lz0/q;->Y(Z)V

    .line 227
    .line 228
    .line 229
    :goto_9
    invoke-virtual {p4}, Lz0/q;->a0()Lz0/S0;

    .line 230
    .line 231
    .line 232
    move-result-object p4

    .line 233
    if-eqz p4, :cond_10

    .line 234
    .line 235
    new-instance v0, Lcom/apple/android/music/library3/J;

    .line 236
    .line 237
    const/4 v6, 0x0

    .line 238
    move-object v1, p0

    .line 239
    move-object v2, p1

    .line 240
    move-object v3, p2

    .line 241
    move-object v4, p3

    .line 242
    move v5, p5

    .line 243
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/library3/J;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Loi/a;II)V

    .line 244
    .line 245
    .line 246
    iput-object v0, p4, Lz0/S0;->d:Loi/p;

    .line 247
    .line 248
    :cond_10
    return-void
.end method

.method public static final c(Lcom/apple/android/music/library2/a;LF7/c;LI/A0;Lz0/n;I)V
    .locals 10

    .line 1
    const v0, 0x37980351

    .line 2
    .line 3
    .line 4
    invoke-interface {p3, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object v5

    .line 8
    invoke-virtual {v5, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result p3

    .line 12
    if-eqz p3, :cond_0

    .line 13
    .line 14
    const/4 p3, 0x4

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p3, 0x2

    .line 17
    :goto_0
    or-int/2addr p3, p4

    .line 18
    invoke-virtual {v5, p1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    const/16 v0, 0x20

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_1
    const/16 v0, 0x10

    .line 28
    .line 29
    :goto_1
    or-int/2addr p3, v0

    .line 30
    invoke-virtual {v5, p2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_2

    .line 35
    .line 36
    const/16 v0, 0x100

    .line 37
    .line 38
    goto :goto_2

    .line 39
    :cond_2
    const/16 v0, 0x80

    .line 40
    .line 41
    :goto_2
    or-int/2addr p3, v0

    .line 42
    and-int/lit16 p3, p3, 0x93

    .line 43
    .line 44
    const/16 v0, 0x92

    .line 45
    .line 46
    if-ne p3, v0, :cond_4

    .line 47
    .line 48
    invoke-virtual {v5}, Lz0/q;->j()Z

    .line 49
    .line 50
    .line 51
    move-result p3

    .line 52
    if-nez p3, :cond_3

    .line 53
    .line 54
    goto :goto_3

    .line 55
    :cond_3
    invoke-virtual {v5}, Lz0/q;->I()V

    .line 56
    .line 57
    .line 58
    goto :goto_4

    .line 59
    :cond_4
    :goto_3
    sget-object p3, LO0/i$a;->a:LO0/i$a;

    .line 60
    .line 61
    const v0, 0x7f07013a

    .line 62
    .line 63
    .line 64
    invoke-static {v5, v0}, LE1/M;->f(Lz0/n;I)F

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    const/4 v1, 0x0

    .line 69
    const/4 v8, 0x1

    .line 70
    invoke-static {p3, v1, v0, v8}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 71
    .line 72
    .line 73
    move-result-object p3

    .line 74
    sget-object v0, LRb/n;->d:Lz0/E1;

    .line 75
    .line 76
    invoke-virtual {v5, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    check-cast v1, Lbc/a;

    .line 81
    .line 82
    iget-wide v1, v1, Lbc/a;->q:J

    .line 83
    .line 84
    invoke-virtual {v5, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    check-cast v0, Lbc/a;

    .line 89
    .line 90
    iget-wide v3, v0, Lbc/a;->q:J

    .line 91
    .line 92
    const/4 v6, 0x0

    .line 93
    const/16 v7, 0xc

    .line 94
    .line 95
    invoke-static/range {v1 .. v7}, Lw0/O;->a(JJLz0/n;II)Lw0/N;

    .line 96
    .line 97
    .line 98
    move-result-object v3

    .line 99
    sget-object v0, LRb/n;->f:Lz0/E1;

    .line 100
    .line 101
    invoke-virtual {v5, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    check-cast v0, Lbc/f;

    .line 106
    .line 107
    iget-object v2, v0, Lbc/f;->h:La0/g;

    .line 108
    .line 109
    new-instance v0, Lcom/apple/android/music/library3/X;

    .line 110
    .line 111
    invoke-direct {v0, p1, p2, p0}, Lcom/apple/android/music/library3/X;-><init>(LF7/c;LI/A0;Lcom/apple/android/music/library2/a;)V

    .line 112
    .line 113
    .line 114
    const v1, -0x422099e1

    .line 115
    .line 116
    .line 117
    invoke-static {v1, v8, v0, v5}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 118
    .line 119
    .line 120
    move-result-object v6

    .line 121
    const/4 v4, 0x0

    .line 122
    move-object v7, v5

    .line 123
    const/4 v5, 0x0

    .line 124
    const/high16 v8, 0x30000

    .line 125
    .line 126
    const/16 v9, 0x18

    .line 127
    .line 128
    move-object v1, p3

    .line 129
    invoke-static/range {v1 .. v9}, Lw0/T;->a(LO0/i;LV0/f0;Lw0/N;Lw0/P;LK/M;LH0/h;Lz0/n;II)V

    .line 130
    .line 131
    .line 132
    move-object v5, v7

    .line 133
    :goto_4
    invoke-virtual {v5}, Lz0/q;->a0()Lz0/S0;

    .line 134
    .line 135
    .line 136
    move-result-object p3

    .line 137
    if-eqz p3, :cond_5

    .line 138
    .line 139
    new-instance v0, Lcom/apple/android/music/library3/I;

    .line 140
    .line 141
    invoke-direct {v0, p0, p1, p2, p4}, Lcom/apple/android/music/library3/I;-><init>(Lcom/apple/android/music/library2/a;LF7/c;LI/A0;I)V

    .line 142
    .line 143
    .line 144
    iput-object v0, p3, Lz0/S0;->d:Loi/p;

    .line 145
    .line 146
    :cond_5
    return-void
.end method

.method public static final d(LQ7/e;LU5/x;LX/g;Lz0/n;I)V
    .locals 10

    .line 1
    const v0, -0x6f463367

    .line 2
    .line 3
    .line 4
    invoke-interface {p3, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object v5

    .line 8
    invoke-virtual {v5, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result p3

    .line 12
    if-eqz p3, :cond_0

    .line 13
    .line 14
    const/4 p3, 0x4

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p3, 0x2

    .line 17
    :goto_0
    or-int/2addr p3, p4

    .line 18
    invoke-virtual {v5, p1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    const/16 v0, 0x20

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_1
    const/16 v0, 0x10

    .line 28
    .line 29
    :goto_1
    or-int/2addr p3, v0

    .line 30
    and-int/lit16 v0, p4, 0x180

    .line 31
    .line 32
    if-nez v0, :cond_3

    .line 33
    .line 34
    invoke-virtual {v5, p2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-eqz v0, :cond_2

    .line 39
    .line 40
    const/16 v0, 0x100

    .line 41
    .line 42
    goto :goto_2

    .line 43
    :cond_2
    const/16 v0, 0x80

    .line 44
    .line 45
    :goto_2
    or-int/2addr p3, v0

    .line 46
    :cond_3
    and-int/lit16 p3, p3, 0x93

    .line 47
    .line 48
    const/16 v0, 0x92

    .line 49
    .line 50
    if-ne p3, v0, :cond_5

    .line 51
    .line 52
    invoke-virtual {v5}, Lz0/q;->j()Z

    .line 53
    .line 54
    .line 55
    move-result p3

    .line 56
    if-nez p3, :cond_4

    .line 57
    .line 58
    goto :goto_3

    .line 59
    :cond_4
    invoke-virtual {v5}, Lz0/q;->I()V

    .line 60
    .line 61
    .line 62
    goto :goto_4

    .line 63
    :cond_5
    :goto_3
    sget-object p3, LO0/i$a;->a:LO0/i$a;

    .line 64
    .line 65
    const/4 v0, 0x0

    .line 66
    const/4 v1, 0x3

    .line 67
    invoke-static {p3, v0, v1}, LS/f1;->v(LO0/i;LO0/e$b;I)LO0/i;

    .line 68
    .line 69
    .line 70
    move-result-object p3

    .line 71
    sget-object v0, LRb/n;->f:Lz0/E1;

    .line 72
    .line 73
    invoke-virtual {v5, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    check-cast v0, Lbc/f;

    .line 78
    .line 79
    iget-object v0, v0, Lbc/f;->h:La0/g;

    .line 80
    .line 81
    invoke-static {p3, v0}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    .line 82
    .line 83
    .line 84
    move-result-object p3

    .line 85
    const/4 v0, 0x0

    .line 86
    int-to-float v0, v0

    .line 87
    const/16 v1, 0x3e

    .line 88
    .line 89
    invoke-static {v0, v1}, Lw0/O;->b(FI)Lw0/P;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    const v1, 0x7f06001b

    .line 94
    .line 95
    .line 96
    move v3, v1

    .line 97
    invoke-static {v5, v3}, Lu1/a;->a(Lz0/n;I)J

    .line 98
    .line 99
    .line 100
    move-result-wide v1

    .line 101
    invoke-static {v5, v3}, Lu1/a;->a(Lz0/n;I)J

    .line 102
    .line 103
    .line 104
    move-result-wide v3

    .line 105
    const/4 v6, 0x0

    .line 106
    const/16 v7, 0xc

    .line 107
    .line 108
    invoke-static/range {v1 .. v7}, Lw0/O;->a(JJLz0/n;II)Lw0/N;

    .line 109
    .line 110
    .line 111
    move-result-object v3

    .line 112
    new-instance v1, Lcom/apple/android/music/library3/i0;

    .line 113
    .line 114
    invoke-direct {v1, p0, p2, p1}, Lcom/apple/android/music/library3/i0;-><init>(LQ7/e;LX/g;LU5/x;)V

    .line 115
    .line 116
    .line 117
    const v2, -0x5d4c4c19

    .line 118
    .line 119
    .line 120
    const/4 v4, 0x1

    .line 121
    invoke-static {v2, v4, v1, v5}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 122
    .line 123
    .line 124
    move-result-object v6

    .line 125
    const/4 v2, 0x0

    .line 126
    move-object v7, v5

    .line 127
    const/4 v5, 0x0

    .line 128
    const/high16 v8, 0x30000

    .line 129
    .line 130
    const/16 v9, 0x12

    .line 131
    .line 132
    move-object v1, p3

    .line 133
    move-object v4, v0

    .line 134
    invoke-static/range {v1 .. v9}, Lw0/T;->a(LO0/i;LV0/f0;Lw0/N;Lw0/P;LK/M;LH0/h;Lz0/n;II)V

    .line 135
    .line 136
    .line 137
    move-object v5, v7

    .line 138
    :goto_4
    invoke-virtual {v5}, Lz0/q;->a0()Lz0/S0;

    .line 139
    .line 140
    .line 141
    move-result-object p3

    .line 142
    if-eqz p3, :cond_6

    .line 143
    .line 144
    new-instance v0, Lcom/apple/android/music/library3/S;

    .line 145
    .line 146
    const/4 v5, 0x0

    .line 147
    move-object v1, p0

    .line 148
    move-object v2, p1

    .line 149
    move-object v3, p2

    .line 150
    move v4, p4

    .line 151
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/library3/S;-><init>(Ljava/lang/Object;Lai/f;Loi/a;II)V

    .line 152
    .line 153
    .line 154
    iput-object v0, p3, Lz0/S0;->d:Loi/p;

    .line 155
    .line 156
    :cond_6
    return-void
.end method

.method public static final e(LQ7/e;LU5/x;Lcom/apple/android/music/collection/mediaapi/fragment/U0;Lz0/n;I)V
    .locals 10

    .line 1
    const v0, -0x4e592216

    .line 2
    .line 3
    .line 4
    invoke-interface {p3, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object v5

    .line 8
    invoke-virtual {v5, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result p3

    .line 12
    if-eqz p3, :cond_0

    .line 13
    .line 14
    const/4 p3, 0x4

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p3, 0x2

    .line 17
    :goto_0
    or-int/2addr p3, p4

    .line 18
    invoke-virtual {v5, p1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    const/16 v0, 0x20

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_1
    const/16 v0, 0x10

    .line 28
    .line 29
    :goto_1
    or-int/2addr p3, v0

    .line 30
    invoke-virtual {v5, p2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_2

    .line 35
    .line 36
    const/16 v0, 0x100

    .line 37
    .line 38
    goto :goto_2

    .line 39
    :cond_2
    const/16 v0, 0x80

    .line 40
    .line 41
    :goto_2
    or-int/2addr p3, v0

    .line 42
    and-int/lit16 p3, p3, 0x93

    .line 43
    .line 44
    const/16 v0, 0x92

    .line 45
    .line 46
    if-ne p3, v0, :cond_4

    .line 47
    .line 48
    invoke-virtual {v5}, Lz0/q;->j()Z

    .line 49
    .line 50
    .line 51
    move-result p3

    .line 52
    if-nez p3, :cond_3

    .line 53
    .line 54
    goto :goto_3

    .line 55
    :cond_3
    invoke-virtual {v5}, Lz0/q;->I()V

    .line 56
    .line 57
    .line 58
    goto :goto_4

    .line 59
    :cond_4
    :goto_3
    sget-object p3, LO0/i$a;->a:LO0/i$a;

    .line 60
    .line 61
    const/4 v0, 0x0

    .line 62
    const/4 v1, 0x3

    .line 63
    invoke-static {p3, v0, v1}, LS/f1;->v(LO0/i;LO0/e$b;I)LO0/i;

    .line 64
    .line 65
    .line 66
    move-result-object p3

    .line 67
    sget-object v0, LRb/n;->f:Lz0/E1;

    .line 68
    .line 69
    invoke-virtual {v5, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    check-cast v0, Lbc/f;

    .line 74
    .line 75
    iget-object v0, v0, Lbc/f;->h:La0/g;

    .line 76
    .line 77
    invoke-static {p3, v0}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    .line 78
    .line 79
    .line 80
    move-result-object p3

    .line 81
    const/4 v0, 0x0

    .line 82
    int-to-float v0, v0

    .line 83
    const/16 v1, 0x3e

    .line 84
    .line 85
    invoke-static {v0, v1}, Lw0/O;->b(FI)Lw0/P;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    const v1, 0x7f06001b

    .line 90
    .line 91
    .line 92
    move v3, v1

    .line 93
    invoke-static {v5, v3}, Lu1/a;->a(Lz0/n;I)J

    .line 94
    .line 95
    .line 96
    move-result-wide v1

    .line 97
    invoke-static {v5, v3}, Lu1/a;->a(Lz0/n;I)J

    .line 98
    .line 99
    .line 100
    move-result-wide v3

    .line 101
    const/4 v6, 0x0

    .line 102
    const/16 v7, 0xc

    .line 103
    .line 104
    invoke-static/range {v1 .. v7}, Lw0/O;->a(JJLz0/n;II)Lw0/N;

    .line 105
    .line 106
    .line 107
    move-result-object v3

    .line 108
    new-instance v1, Lcom/apple/android/music/library3/u0;

    .line 109
    .line 110
    invoke-direct {v1, p1, p0, p2}, Lcom/apple/android/music/library3/u0;-><init>(LU5/x;LQ7/e;Lcom/apple/android/music/collection/mediaapi/fragment/U0;)V

    .line 111
    .line 112
    .line 113
    const v2, -0x65ccf424

    .line 114
    .line 115
    .line 116
    const/4 v4, 0x1

    .line 117
    invoke-static {v2, v4, v1, v5}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 118
    .line 119
    .line 120
    move-result-object v6

    .line 121
    const/4 v2, 0x0

    .line 122
    move-object v7, v5

    .line 123
    const/4 v5, 0x0

    .line 124
    const/high16 v8, 0x30000

    .line 125
    .line 126
    const/16 v9, 0x12

    .line 127
    .line 128
    move-object v1, p3

    .line 129
    move-object v4, v0

    .line 130
    invoke-static/range {v1 .. v9}, Lw0/T;->a(LO0/i;LV0/f0;Lw0/N;Lw0/P;LK/M;LH0/h;Lz0/n;II)V

    .line 131
    .line 132
    .line 133
    move-object v5, v7

    .line 134
    :goto_4
    invoke-virtual {v5}, Lz0/q;->a0()Lz0/S0;

    .line 135
    .line 136
    .line 137
    move-result-object p3

    .line 138
    if-eqz p3, :cond_5

    .line 139
    .line 140
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/fragment/K0;

    .line 141
    .line 142
    invoke-direct {v0, p0, p1, p2, p4}, Lcom/apple/android/music/collection/mediaapi/fragment/K0;-><init>(LQ7/e;LU5/x;Lcom/apple/android/music/collection/mediaapi/fragment/U0;I)V

    .line 143
    .line 144
    .line 145
    iput-object v0, p3, Lz0/S0;->d:Loi/p;

    .line 146
    .line 147
    :cond_5
    return-void
.end method

.method public static final f(LCk/q;Lcom/apple/android/music/library/model/LibrarySections;Lcom/apple/android/music/library/model/LibraryState;Loi/a;Lz0/n;I)V
    .locals 75
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LCk/q;",
            "Lcom/apple/android/music/library/model/LibrarySections;",
            "Lcom/apple/android/music/library/model/LibraryState;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    move-object/from16 v2, p1

    .line 2
    .line 3
    move-object/from16 v3, p2

    .line 4
    .line 5
    move-object/from16 v4, p3

    .line 6
    .line 7
    move/from16 v5, p5

    .line 8
    .line 9
    const/16 v0, 0x30

    .line 10
    .line 11
    const v6, -0x17d10d54

    .line 12
    .line 13
    .line 14
    move-object/from16 v7, p4

    .line 15
    .line 16
    invoke-interface {v7, v6}, Lz0/n;->i(I)Lz0/q;

    .line 17
    .line 18
    .line 19
    move-result-object v11

    .line 20
    const/4 v6, 0x6

    .line 21
    and-int/lit8 v7, v5, 0x6

    .line 22
    .line 23
    if-nez v7, :cond_1

    .line 24
    .line 25
    move-object/from16 v7, p0

    .line 26
    .line 27
    invoke-virtual {v11, v7}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v9

    .line 31
    if-eqz v9, :cond_0

    .line 32
    .line 33
    const/4 v9, 0x4

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    const/4 v9, 0x2

    .line 36
    :goto_0
    or-int/2addr v9, v5

    .line 37
    goto :goto_1

    .line 38
    :cond_1
    move-object/from16 v7, p0

    .line 39
    .line 40
    move v9, v5

    .line 41
    :goto_1
    and-int/lit8 v10, v5, 0x30

    .line 42
    .line 43
    if-nez v10, :cond_3

    .line 44
    .line 45
    invoke-virtual {v11, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v10

    .line 49
    if-eqz v10, :cond_2

    .line 50
    .line 51
    const/16 v10, 0x20

    .line 52
    .line 53
    goto :goto_2

    .line 54
    :cond_2
    const/16 v10, 0x10

    .line 55
    .line 56
    :goto_2
    or-int/2addr v9, v10

    .line 57
    :cond_3
    and-int/lit16 v10, v5, 0x180

    .line 58
    .line 59
    if-nez v10, :cond_5

    .line 60
    .line 61
    invoke-virtual {v11, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v10

    .line 65
    if-eqz v10, :cond_4

    .line 66
    .line 67
    const/16 v10, 0x100

    .line 68
    .line 69
    goto :goto_3

    .line 70
    :cond_4
    const/16 v10, 0x80

    .line 71
    .line 72
    :goto_3
    or-int/2addr v9, v10

    .line 73
    :cond_5
    and-int/lit16 v10, v5, 0xc00

    .line 74
    .line 75
    if-nez v10, :cond_7

    .line 76
    .line 77
    invoke-virtual {v11, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    move-result v10

    .line 81
    if-eqz v10, :cond_6

    .line 82
    .line 83
    const/16 v10, 0x800

    .line 84
    .line 85
    goto :goto_4

    .line 86
    :cond_6
    const/16 v10, 0x400

    .line 87
    .line 88
    :goto_4
    or-int/2addr v9, v10

    .line 89
    :cond_7
    and-int/lit16 v10, v9, 0x493

    .line 90
    .line 91
    const/16 v8, 0x492

    .line 92
    .line 93
    if-ne v10, v8, :cond_9

    .line 94
    .line 95
    invoke-virtual {v11}, Lz0/q;->j()Z

    .line 96
    .line 97
    .line 98
    move-result v8

    .line 99
    if-nez v8, :cond_8

    .line 100
    .line 101
    goto :goto_5

    .line 102
    :cond_8
    invoke-virtual {v11}, Lz0/q;->I()V

    .line 103
    .line 104
    .line 105
    move-object v5, v2

    .line 106
    move-object v6, v3

    .line 107
    goto/16 :goto_29

    .line 108
    .line 109
    :cond_9
    :goto_5
    const v8, 0x37881de3

    .line 110
    .line 111
    .line 112
    invoke-virtual {v11, v8}, Lz0/q;->P(I)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object v8

    .line 119
    sget-object v10, Lz0/n$a;->a:Lz0/n$a$a;

    .line 120
    .line 121
    if-ne v8, v10, :cond_a

    .line 122
    .line 123
    invoke-virtual {v2}, Lcom/apple/android/music/library/model/LibrarySections;->isEnabled()Z

    .line 124
    .line 125
    .line 126
    move-result v8

    .line 127
    invoke-static {v8}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 128
    .line 129
    .line 130
    move-result-object v8

    .line 131
    invoke-static {v8}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 132
    .line 133
    .line 134
    move-result-object v8

    .line 135
    invoke-virtual {v11, v8}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 136
    .line 137
    .line 138
    :cond_a
    check-cast v8, Lz0/t0;

    .line 139
    .line 140
    const/4 v6, 0x0

    .line 141
    invoke-virtual {v11, v6}, Lz0/q;->Y(Z)V

    .line 142
    .line 143
    .line 144
    const v15, -0x14ee182a

    .line 145
    .line 146
    .line 147
    invoke-virtual {v11, v15}, Lz0/q;->P(I)V

    .line 148
    .line 149
    .line 150
    sget-object v15, Lf/g;->a:Lz0/J;

    .line 151
    .line 152
    invoke-virtual {v11, v15}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    move-result-object v15

    .line 156
    check-cast v15, Landroid/app/Activity;

    .line 157
    .line 158
    instance-of v1, v15, Le/i;

    .line 159
    .line 160
    move-object/from16 v18, v15

    .line 161
    .line 162
    if-eqz v1, :cond_30

    .line 163
    .line 164
    move-object/from16 v1, v18

    .line 165
    .line 166
    check-cast v1, Landroidx/lifecycle/g0;

    .line 167
    .line 168
    instance-of v15, v1, Landroidx/lifecycle/q;

    .line 169
    .line 170
    if-eqz v15, :cond_b

    .line 171
    .line 172
    move-object v15, v1

    .line 173
    check-cast v15, Landroidx/lifecycle/q;

    .line 174
    .line 175
    invoke-interface {v15}, Landroidx/lifecycle/q;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 176
    .line 177
    .line 178
    move-result-object v15

    .line 179
    goto :goto_6

    .line 180
    :cond_b
    sget-object v15, Ls3/a$a;->b:Ls3/a$a;

    .line 181
    .line 182
    :goto_6
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 183
    .line 184
    const-class v14, Lcom/apple/android/music/library2/LibraryViewModel;

    .line 185
    .line 186
    invoke-virtual {v0, v14}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 187
    .line 188
    .line 189
    move-result-object v0

    .line 190
    invoke-static {v0, v1, v15, v11}, Lt3/b;->a(Lvi/d;Landroidx/lifecycle/g0;Ls3/a;Lz0/n;)Landroidx/lifecycle/b0;

    .line 191
    .line 192
    .line 193
    move-result-object v0

    .line 194
    invoke-virtual {v11, v6}, Lz0/q;->Y(Z)V

    .line 195
    .line 196
    .line 197
    check-cast v0, Lcom/apple/android/music/library2/LibraryViewModel;

    .line 198
    .line 199
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 200
    .line 201
    sget-object v15, LS/e;->c:LS/e$l;

    .line 202
    .line 203
    sget-object v14, LO0/c$a;->m:LO0/e$a;

    .line 204
    .line 205
    invoke-static {v15, v14, v11, v6}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 206
    .line 207
    .line 208
    move-result-object v12

    .line 209
    iget-wide v6, v11, Lz0/q;->T:J

    .line 210
    .line 211
    invoke-static {v6, v7}, Ljava/lang/Long;->hashCode(J)I

    .line 212
    .line 213
    .line 214
    move-result v6

    .line 215
    invoke-virtual {v11}, Lz0/q;->T()Lz0/J0;

    .line 216
    .line 217
    .line 218
    move-result-object v7

    .line 219
    invoke-static {v1, v11}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 220
    .line 221
    .line 222
    move-result-object v13

    .line 223
    sget-object v18, Lo1/g;->I:Lo1/g$a;

    .line 224
    .line 225
    invoke-virtual/range {v18 .. v18}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 226
    .line 227
    .line 228
    move-object/from16 v18, v14

    .line 229
    .line 230
    sget-object v14, Lo1/g$a;->b:Lo1/E$a;

    .line 231
    .line 232
    invoke-virtual {v11}, Lz0/q;->G()V

    .line 233
    .line 234
    .line 235
    move-object/from16 v33, v0

    .line 236
    .line 237
    iget-boolean v0, v11, Lz0/q;->S:Z

    .line 238
    .line 239
    if-eqz v0, :cond_c

    .line 240
    .line 241
    invoke-virtual {v11, v14}, Lz0/q;->H(Loi/a;)V

    .line 242
    .line 243
    .line 244
    goto :goto_7

    .line 245
    :cond_c
    invoke-virtual {v11}, Lz0/q;->r()V

    .line 246
    .line 247
    .line 248
    :goto_7
    sget-object v0, Lo1/g$a;->f:Lo1/g$a$c;

    .line 249
    .line 250
    invoke-static {v12, v0, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 251
    .line 252
    .line 253
    sget-object v12, Lo1/g$a;->e:Lo1/g$a$e;

    .line 254
    .line 255
    invoke-static {v7, v12, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 256
    .line 257
    .line 258
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 259
    .line 260
    .line 261
    move-result-object v6

    .line 262
    sget-object v7, Lo1/g$a;->g:Lo1/g$a$b;

    .line 263
    .line 264
    invoke-static {v11, v6, v7}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 265
    .line 266
    .line 267
    sget-object v6, Lo1/g$a;->h:Lo1/g$a$a;

    .line 268
    .line 269
    invoke-static {v11, v6}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 270
    .line 271
    .line 272
    move-object/from16 v23, v1

    .line 273
    .line 274
    sget-object v1, Lo1/g$a;->d:Lo1/g$a$d;

    .line 275
    .line 276
    invoke-static {v13, v1, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 277
    .line 278
    .line 279
    const v13, -0x620f8d2d

    .line 280
    .line 281
    .line 282
    invoke-virtual {v11, v13}, Lz0/q;->P(I)V

    .line 283
    .line 284
    .line 285
    and-int/lit16 v13, v9, 0x380

    .line 286
    .line 287
    const/16 v5, 0x100

    .line 288
    .line 289
    if-ne v13, v5, :cond_d

    .line 290
    .line 291
    const/4 v5, 0x1

    .line 292
    goto :goto_8

    .line 293
    :cond_d
    const/4 v5, 0x0

    .line 294
    :goto_8
    and-int/lit8 v13, v9, 0x70

    .line 295
    .line 296
    move/from16 v22, v5

    .line 297
    .line 298
    const/16 v5, 0x20

    .line 299
    .line 300
    if-ne v13, v5, :cond_e

    .line 301
    .line 302
    const/4 v5, 0x1

    .line 303
    goto :goto_9

    .line 304
    :cond_e
    const/4 v5, 0x0

    .line 305
    :goto_9
    or-int v5, v22, v5

    .line 306
    .line 307
    and-int/lit16 v9, v9, 0x1c00

    .line 308
    .line 309
    move/from16 v22, v5

    .line 310
    .line 311
    const/16 v5, 0x800

    .line 312
    .line 313
    if-ne v9, v5, :cond_f

    .line 314
    .line 315
    const/4 v5, 0x1

    .line 316
    goto :goto_a

    .line 317
    :cond_f
    const/4 v5, 0x0

    .line 318
    :goto_a
    or-int v5, v22, v5

    .line 319
    .line 320
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 321
    .line 322
    .line 323
    move-result-object v9

    .line 324
    if-nez v5, :cond_10

    .line 325
    .line 326
    if-ne v9, v10, :cond_11

    .line 327
    .line 328
    :cond_10
    new-instance v9, Lcom/apple/android/music/library3/P;

    .line 329
    .line 330
    invoke-direct {v9, v3, v2, v4, v8}, Lcom/apple/android/music/library3/P;-><init>(Lcom/apple/android/music/library/model/LibraryState;Lcom/apple/android/music/library/model/LibrarySections;Loi/a;Lz0/t0;)V

    .line 331
    .line 332
    .line 333
    invoke-virtual {v11, v9}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 334
    .line 335
    .line 336
    :cond_11
    move-object/from16 v26, v9

    .line 337
    .line 338
    check-cast v26, Loi/a;

    .line 339
    .line 340
    const/4 v5, 0x0

    .line 341
    invoke-virtual {v11, v5}, Lz0/q;->Y(Z)V

    .line 342
    .line 343
    .line 344
    const/16 v24, 0x0

    .line 345
    .line 346
    const/16 v25, 0x0

    .line 347
    .line 348
    move-object/from16 v22, v23

    .line 349
    .line 350
    const/16 v23, 0x0

    .line 351
    .line 352
    const/16 v27, 0xf

    .line 353
    .line 354
    invoke-static/range {v22 .. v27}, LK/U;->c(LO0/i;ZLjava/lang/String;Lw1/l;Loi/a;I)LO0/i;

    .line 355
    .line 356
    .line 357
    move-result-object v5

    .line 358
    move-object/from16 v9, v22

    .line 359
    .line 360
    sget-object v4, LO0/c$a;->k:LO0/e$b;

    .line 361
    .line 362
    move-object/from16 v21, v15

    .line 363
    .line 364
    sget-object v15, LS/e;->a:LS/e$k;

    .line 365
    .line 366
    move-object/from16 v22, v8

    .line 367
    .line 368
    const/16 v2, 0x30

    .line 369
    .line 370
    invoke-static {v15, v4, v11, v2}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 371
    .line 372
    .line 373
    move-result-object v8

    .line 374
    move-object/from16 v23, v9

    .line 375
    .line 376
    move-object v2, v10

    .line 377
    iget-wide v9, v11, Lz0/q;->T:J

    .line 378
    .line 379
    invoke-static {v9, v10}, Ljava/lang/Long;->hashCode(J)I

    .line 380
    .line 381
    .line 382
    move-result v9

    .line 383
    invoke-virtual {v11}, Lz0/q;->T()Lz0/J0;

    .line 384
    .line 385
    .line 386
    move-result-object v10

    .line 387
    invoke-static {v5, v11}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 388
    .line 389
    .line 390
    move-result-object v5

    .line 391
    invoke-virtual {v11}, Lz0/q;->G()V

    .line 392
    .line 393
    .line 394
    move-object/from16 v24, v2

    .line 395
    .line 396
    iget-boolean v2, v11, Lz0/q;->S:Z

    .line 397
    .line 398
    if-eqz v2, :cond_12

    .line 399
    .line 400
    invoke-virtual {v11, v14}, Lz0/q;->H(Loi/a;)V

    .line 401
    .line 402
    .line 403
    goto :goto_b

    .line 404
    :cond_12
    invoke-virtual {v11}, Lz0/q;->r()V

    .line 405
    .line 406
    .line 407
    :goto_b
    invoke-static {v8, v0, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 408
    .line 409
    .line 410
    invoke-static {v10, v12, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 411
    .line 412
    .line 413
    invoke-static {v9, v11, v7, v11, v6}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 414
    .line 415
    .line 416
    invoke-static {v5, v1, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 417
    .line 418
    .line 419
    const v2, -0xd9da47c

    .line 420
    .line 421
    .line 422
    invoke-virtual {v11, v2}, Lz0/q;->P(I)V

    .line 423
    .line 424
    .line 425
    sget-object v2, Lcom/apple/android/music/library/model/LibraryState;->LIBRARY_EDIT_CATEGORIES:Lcom/apple/android/music/library/model/LibraryState;

    .line 426
    .line 427
    if-ne v3, v2, :cond_22

    .line 428
    .line 429
    invoke-interface/range {v22 .. v22}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 430
    .line 431
    .line 432
    move-result-object v5

    .line 433
    check-cast v5, Ljava/lang/Boolean;

    .line 434
    .line 435
    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 436
    .line 437
    .line 438
    move-result v5

    .line 439
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/library/model/LibrarySections;->getTitleResourceId()I

    .line 440
    .line 441
    .line 442
    move-result v8

    .line 443
    invoke-static {v11, v8}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 444
    .line 445
    .line 446
    move-result-object v8

    .line 447
    new-instance v9, Ljava/lang/StringBuilder;

    .line 448
    .line 449
    const-string v10, "library_edit_categories-"

    .line 450
    .line 451
    invoke-direct {v9, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 452
    .line 453
    .line 454
    invoke-virtual {v9, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 455
    .line 456
    .line 457
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 458
    .line 459
    .line 460
    move-result-object v8

    .line 461
    move-object/from16 v9, v23

    .line 462
    .line 463
    invoke-static {v9, v8, v11}, Lcom/apple/android/music/utils/ExtensionsKt;->b(LO0/i;Ljava/lang/String;Lz0/n;)LO0/i;

    .line 464
    .line 465
    .line 466
    move-result-object v8

    .line 467
    sget v10, Lw0/W;->a:F

    .line 468
    .line 469
    sget-object v10, LRb/n;->d:Lz0/E1;

    .line 470
    .line 471
    invoke-virtual {v11, v10}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 472
    .line 473
    .line 474
    move-result-object v23

    .line 475
    move/from16 v25, v5

    .line 476
    .line 477
    move-object/from16 v5, v23

    .line 478
    .line 479
    check-cast v5, Lbc/a;

    .line 480
    .line 481
    move-object/from16 v23, v7

    .line 482
    .line 483
    move-object/from16 v26, v8

    .line 484
    .line 485
    iget-wide v7, v5, Lbc/a;->z:J

    .line 486
    .line 487
    invoke-virtual {v11, v10}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 488
    .line 489
    .line 490
    move-result-object v5

    .line 491
    check-cast v5, Lbc/a;

    .line 492
    .line 493
    move-wide/from16 v29, v7

    .line 494
    .line 495
    iget-wide v7, v5, Lbc/a;->z:J

    .line 496
    .line 497
    invoke-virtual {v11, v10}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 498
    .line 499
    .line 500
    move-result-object v5

    .line 501
    check-cast v5, Lbc/a;

    .line 502
    .line 503
    move-wide/from16 v34, v7

    .line 504
    .line 505
    iget-wide v7, v5, Lbc/a;->p:J

    .line 506
    .line 507
    sget-wide v36, LV0/y;->i:J

    .line 508
    .line 509
    sget-object v5, Lw0/q0;->a:Lz0/E1;

    .line 510
    .line 511
    invoke-virtual {v11, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 512
    .line 513
    .line 514
    move-result-object v5

    .line 515
    check-cast v5, Lw0/o0;

    .line 516
    .line 517
    invoke-static {v5}, Lw0/W;->a(Lw0/o0;)Lw0/V;

    .line 518
    .line 519
    .line 520
    move-result-object v5

    .line 521
    sget-wide v38, LV0/y;->h:J

    .line 522
    .line 523
    const-wide/16 v40, 0x10

    .line 524
    .line 525
    cmp-long v10, v7, v40

    .line 526
    .line 527
    if-eqz v10, :cond_13

    .line 528
    .line 529
    :goto_c
    move-wide/from16 v43, v7

    .line 530
    .line 531
    goto :goto_d

    .line 532
    :cond_13
    iget-wide v7, v5, Lw0/V;->a:J

    .line 533
    .line 534
    goto :goto_c

    .line 535
    :goto_d
    cmp-long v7, v38, v40

    .line 536
    .line 537
    if-eqz v7, :cond_14

    .line 538
    .line 539
    move v10, v7

    .line 540
    move-wide/from16 v45, v38

    .line 541
    .line 542
    goto :goto_e

    .line 543
    :cond_14
    move v10, v7

    .line 544
    iget-wide v7, v5, Lw0/V;->b:J

    .line 545
    .line 546
    move-wide/from16 v45, v7

    .line 547
    .line 548
    :goto_e
    cmp-long v7, v29, v40

    .line 549
    .line 550
    if-eqz v7, :cond_15

    .line 551
    .line 552
    move/from16 v27, v7

    .line 553
    .line 554
    move-wide/from16 v47, v29

    .line 555
    .line 556
    goto :goto_f

    .line 557
    :cond_15
    move/from16 v27, v7

    .line 558
    .line 559
    iget-wide v7, v5, Lw0/V;->c:J

    .line 560
    .line 561
    move-wide/from16 v47, v7

    .line 562
    .line 563
    :goto_f
    if-eqz v10, :cond_16

    .line 564
    .line 565
    move-wide/from16 v49, v38

    .line 566
    .line 567
    goto :goto_10

    .line 568
    :cond_16
    iget-wide v7, v5, Lw0/V;->d:J

    .line 569
    .line 570
    move-wide/from16 v49, v7

    .line 571
    .line 572
    :goto_10
    cmp-long v7, v36, v40

    .line 573
    .line 574
    if-eqz v7, :cond_17

    .line 575
    .line 576
    move/from16 v31, v7

    .line 577
    .line 578
    move-wide/from16 v51, v36

    .line 579
    .line 580
    goto :goto_11

    .line 581
    :cond_17
    move/from16 v31, v7

    .line 582
    .line 583
    iget-wide v7, v5, Lw0/V;->e:J

    .line 584
    .line 585
    move-wide/from16 v51, v7

    .line 586
    .line 587
    :goto_11
    if-eqz v10, :cond_18

    .line 588
    .line 589
    move-wide/from16 v53, v38

    .line 590
    .line 591
    goto :goto_12

    .line 592
    :cond_18
    iget-wide v7, v5, Lw0/V;->f:J

    .line 593
    .line 594
    move-wide/from16 v53, v7

    .line 595
    .line 596
    :goto_12
    if-eqz v31, :cond_19

    .line 597
    .line 598
    move-wide/from16 v55, v36

    .line 599
    .line 600
    goto :goto_13

    .line 601
    :cond_19
    iget-wide v7, v5, Lw0/V;->g:J

    .line 602
    .line 603
    move-wide/from16 v55, v7

    .line 604
    .line 605
    :goto_13
    if-eqz v27, :cond_1a

    .line 606
    .line 607
    move-wide/from16 v57, v29

    .line 608
    .line 609
    goto :goto_14

    .line 610
    :cond_1a
    iget-wide v7, v5, Lw0/V;->h:J

    .line 611
    .line 612
    move-wide/from16 v57, v7

    .line 613
    .line 614
    :goto_14
    cmp-long v7, v34, v40

    .line 615
    .line 616
    if-eqz v7, :cond_1b

    .line 617
    .line 618
    move-wide/from16 v59, v34

    .line 619
    .line 620
    goto :goto_15

    .line 621
    :cond_1b
    iget-wide v7, v5, Lw0/V;->i:J

    .line 622
    .line 623
    move-wide/from16 v59, v7

    .line 624
    .line 625
    :goto_15
    if-eqz v31, :cond_1c

    .line 626
    .line 627
    move-wide/from16 v61, v36

    .line 628
    .line 629
    goto :goto_16

    .line 630
    :cond_1c
    iget-wide v7, v5, Lw0/V;->j:J

    .line 631
    .line 632
    move-wide/from16 v61, v7

    .line 633
    .line 634
    :goto_16
    if-eqz v31, :cond_1d

    .line 635
    .line 636
    move-wide/from16 v63, v36

    .line 637
    .line 638
    goto :goto_17

    .line 639
    :cond_1d
    iget-wide v7, v5, Lw0/V;->k:J

    .line 640
    .line 641
    move-wide/from16 v63, v7

    .line 642
    .line 643
    :goto_17
    if-eqz v31, :cond_1e

    .line 644
    .line 645
    move-wide/from16 v65, v36

    .line 646
    .line 647
    goto :goto_18

    .line 648
    :cond_1e
    iget-wide v7, v5, Lw0/V;->l:J

    .line 649
    .line 650
    move-wide/from16 v65, v7

    .line 651
    .line 652
    :goto_18
    new-instance v42, Lw0/V;

    .line 653
    .line 654
    invoke-direct/range {v42 .. v66}, Lw0/V;-><init>(JJJJJJJJJJJJ)V

    .line 655
    .line 656
    .line 657
    const v5, -0xd9d7de0

    .line 658
    .line 659
    .line 660
    invoke-virtual {v11, v5}, Lz0/q;->P(I)V

    .line 661
    .line 662
    .line 663
    const/16 v5, 0x20

    .line 664
    .line 665
    if-ne v13, v5, :cond_1f

    .line 666
    .line 667
    const/4 v5, 0x1

    .line 668
    goto :goto_19

    .line 669
    :cond_1f
    const/4 v5, 0x0

    .line 670
    :goto_19
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 671
    .line 672
    .line 673
    move-result-object v7

    .line 674
    if-nez v5, :cond_21

    .line 675
    .line 676
    move-object/from16 v5, v24

    .line 677
    .line 678
    if-ne v7, v5, :cond_20

    .line 679
    .line 680
    goto :goto_1a

    .line 681
    :cond_20
    move-object/from16 v8, p1

    .line 682
    .line 683
    goto :goto_1b

    .line 684
    :cond_21
    move-object/from16 v5, v24

    .line 685
    .line 686
    :goto_1a
    new-instance v7, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/d;

    .line 687
    .line 688
    move-object/from16 v8, p1

    .line 689
    .line 690
    move-object/from16 v10, v22

    .line 691
    .line 692
    const/4 v13, 0x1

    .line 693
    invoke-direct {v7, v8, v13, v10}, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/d;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 694
    .line 695
    .line 696
    invoke-virtual {v11, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 697
    .line 698
    .line 699
    :goto_1b
    check-cast v7, Loi/l;

    .line 700
    .line 701
    const/4 v10, 0x0

    .line 702
    invoke-virtual {v11, v10}, Lz0/q;->Y(Z)V

    .line 703
    .line 704
    .line 705
    move-object v13, v14

    .line 706
    const/16 v14, 0x28

    .line 707
    .line 708
    move/from16 v32, v10

    .line 709
    .line 710
    const/4 v10, 0x0

    .line 711
    move-object/from16 v22, v13

    .line 712
    .line 713
    const/4 v13, 0x0

    .line 714
    move-object/from16 p4, v2

    .line 715
    .line 716
    move-object/from16 v67, v5

    .line 717
    .line 718
    move-object v5, v8

    .line 719
    move-object/from16 v68, v9

    .line 720
    .line 721
    move-object/from16 v71, v12

    .line 722
    .line 723
    move-object/from16 v69, v18

    .line 724
    .line 725
    move-object/from16 v70, v22

    .line 726
    .line 727
    move-object/from16 v72, v23

    .line 728
    .line 729
    move-object/from16 v9, v26

    .line 730
    .line 731
    move/from16 v2, v32

    .line 732
    .line 733
    move-object v8, v7

    .line 734
    move-object v12, v11

    .line 735
    move/from16 v7, v25

    .line 736
    .line 737
    move-object/from16 v11, v42

    .line 738
    .line 739
    invoke-static/range {v7 .. v14}, Lw0/c0;->a(ZLoi/l;LO0/i;ZLw0/V;Lz0/n;II)V

    .line 740
    .line 741
    .line 742
    move-object v11, v12

    .line 743
    goto :goto_1c

    .line 744
    :cond_22
    move-object/from16 v5, p1

    .line 745
    .line 746
    move-object/from16 p4, v2

    .line 747
    .line 748
    move-object/from16 v72, v7

    .line 749
    .line 750
    move-object/from16 v71, v12

    .line 751
    .line 752
    move-object/from16 v70, v14

    .line 753
    .line 754
    move-object/from16 v69, v18

    .line 755
    .line 756
    move-object/from16 v68, v23

    .line 757
    .line 758
    move-object/from16 v67, v24

    .line 759
    .line 760
    const/4 v2, 0x0

    .line 761
    :goto_1c
    invoke-virtual {v11, v2}, Lz0/q;->Y(Z)V

    .line 762
    .line 763
    .line 764
    const v7, -0xd9d2050

    .line 765
    .line 766
    .line 767
    invoke-virtual {v11, v7}, Lz0/q;->P(I)V

    .line 768
    .line 769
    .line 770
    sget-object v7, Lcom/apple/android/music/library/model/LibrarySections;->CURRENTLY_DOWNLOADING:Lcom/apple/android/music/library/model/LibrarySections;

    .line 771
    .line 772
    if-ne v5, v7, :cond_23

    .line 773
    .line 774
    sget-object v8, Lcom/apple/android/music/library/model/LibraryState;->DOWNLOADED_MUSIC:Lcom/apple/android/music/library/model/LibraryState;

    .line 775
    .line 776
    if-ne v3, v8, :cond_23

    .line 777
    .line 778
    invoke-virtual/range {v33 .. v33}, Lcom/apple/android/music/library2/LibraryViewModel;->getRemainingDownloadsCount()I

    .line 779
    .line 780
    .line 781
    move-result v8

    .line 782
    if-lez v8, :cond_23

    .line 783
    .line 784
    const-string v8, "pulseTransition"

    .line 785
    .line 786
    invoke-static {v8, v11, v2}, LI/V;->c(Ljava/lang/String;Lz0/n;I)LI/O;

    .line 787
    .line 788
    .line 789
    move-result-object v8

    .line 790
    sget-object v9, LI/D;->c:LI/w;

    .line 791
    .line 792
    const/16 v10, 0x3e8

    .line 793
    .line 794
    const/4 v12, 0x2

    .line 795
    invoke-static {v10, v2, v9, v12}, LI/m;->f(IILI/B;I)LI/R0;

    .line 796
    .line 797
    .line 798
    move-result-object v9

    .line 799
    sget-object v2, LI/h0;->Reverse:LI/h0;

    .line 800
    .line 801
    const/4 v10, 0x4

    .line 802
    invoke-static {v9, v2, v10}, LI/m;->a(LI/A;LI/h0;I)LI/M;

    .line 803
    .line 804
    .line 805
    move-result-object v10

    .line 806
    const/high16 v9, 0x3f800000    # 1.0f

    .line 807
    .line 808
    move-object v12, v11

    .line 809
    const-string v11, "pulseAlphaAnimation"

    .line 810
    .line 811
    move-object v2, v7

    .line 812
    move-object v7, v8

    .line 813
    const v8, 0x3e99999a    # 0.3f

    .line 814
    .line 815
    .line 816
    const/16 v13, 0x71b8

    .line 817
    .line 818
    const/4 v14, 0x0

    .line 819
    invoke-static/range {v7 .. v14}, LI/V;->a(LI/O;FFLI/M;Ljava/lang/String;Lz0/n;II)LI/O$a;

    .line 820
    .line 821
    .line 822
    move-result-object v7

    .line 823
    move-object v11, v12

    .line 824
    iget-object v7, v7, LI/O$a;->d:Lz0/C0;

    .line 825
    .line 826
    invoke-virtual {v7}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 827
    .line 828
    .line 829
    move-result-object v7

    .line 830
    check-cast v7, Ljava/lang/Number;

    .line 831
    .line 832
    invoke-virtual {v7}, Ljava/lang/Number;->floatValue()F

    .line 833
    .line 834
    .line 835
    move-result v7

    .line 836
    move-object/from16 v14, v68

    .line 837
    .line 838
    invoke-static {v14, v7}, LR6/b;->d(LO0/i;F)LO0/i;

    .line 839
    .line 840
    .line 841
    move-result-object v7

    .line 842
    move-object v9, v7

    .line 843
    :goto_1d
    const/4 v10, 0x0

    .line 844
    goto :goto_1e

    .line 845
    :cond_23
    move-object v2, v7

    .line 846
    move-object/from16 v14, v68

    .line 847
    .line 848
    move-object v9, v14

    .line 849
    goto :goto_1d

    .line 850
    :goto_1e
    invoke-virtual {v11, v10}, Lz0/q;->Y(Z)V

    .line 851
    .line 852
    .line 853
    invoke-virtual {v5}, Lcom/apple/android/music/library/model/LibrarySections;->getIconResource()I

    .line 854
    .line 855
    .line 856
    move-result v7

    .line 857
    const/4 v8, 0x6

    .line 858
    invoke-static {v7, v11, v8}, Lu1/f;->b(ILz0/n;I)Lb1/d;

    .line 859
    .line 860
    .line 861
    move-result-object v7

    .line 862
    sget-object v8, LRb/n;->d:Lz0/E1;

    .line 863
    .line 864
    invoke-virtual {v11, v8}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 865
    .line 866
    .line 867
    move-result-object v10

    .line 868
    check-cast v10, Lbc/a;

    .line 869
    .line 870
    iget-wide v12, v10, Lbc/a;->z:J

    .line 871
    .line 872
    new-instance v10, LV0/r;

    .line 873
    .line 874
    move-object/from16 v16, v8

    .line 875
    .line 876
    const/4 v8, 0x5

    .line 877
    invoke-direct {v10, v12, v13, v8}, LV0/r;-><init>(JI)V

    .line 878
    .line 879
    .line 880
    const/16 v13, 0x30

    .line 881
    .line 882
    move v12, v8

    .line 883
    const/4 v8, 0x0

    .line 884
    move/from16 v17, v12

    .line 885
    .line 886
    const/16 v12, 0xc30

    .line 887
    .line 888
    move-object/from16 v34, v2

    .line 889
    .line 890
    move-object/from16 v2, v16

    .line 891
    .line 892
    move/from16 v3, v17

    .line 893
    .line 894
    invoke-static/range {v7 .. v13}, LK/A0;->b(Lb1/d;Ljava/lang/String;LO0/i;LV0/r;Lz0/n;II)V

    .line 895
    .line 896
    .line 897
    const v7, 0x7f0701f1

    .line 898
    .line 899
    .line 900
    invoke-static {v11, v7}, LE1/M;->f(Lz0/n;I)F

    .line 901
    .line 902
    .line 903
    move-result v7

    .line 904
    invoke-static {v14, v7}, LS/f1;->s(LO0/i;F)LO0/i;

    .line 905
    .line 906
    .line 907
    move-result-object v7

    .line 908
    invoke-static {v7, v11}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 909
    .line 910
    .line 911
    const/high16 v7, 0x3f800000    # 1.0f

    .line 912
    .line 913
    float-to-double v8, v7

    .line 914
    const-wide/16 v12, 0x0

    .line 915
    .line 916
    cmpl-double v8, v8, v12

    .line 917
    .line 918
    const-string v9, "invalid weight; must be greater than zero"

    .line 919
    .line 920
    if-lez v8, :cond_24

    .line 921
    .line 922
    goto :goto_1f

    .line 923
    :cond_24
    invoke-static {v9}, LT/a;->a(Ljava/lang/String;)V

    .line 924
    .line 925
    .line 926
    :goto_1f
    new-instance v8, LS/x0;

    .line 927
    .line 928
    const v10, 0x7f7fffff    # Float.MAX_VALUE

    .line 929
    .line 930
    .line 931
    cmpl-float v16, v7, v10

    .line 932
    .line 933
    if-lez v16, :cond_25

    .line 934
    .line 935
    move/from16 v16, v10

    .line 936
    .line 937
    :goto_20
    move-wide/from16 v17, v12

    .line 938
    .line 939
    const/4 v12, 0x1

    .line 940
    goto :goto_21

    .line 941
    :cond_25
    move/from16 v16, v10

    .line 942
    .line 943
    move v10, v7

    .line 944
    goto :goto_20

    .line 945
    :goto_21
    invoke-direct {v8, v10, v12}, LS/x0;-><init>(FZ)V

    .line 946
    .line 947
    .line 948
    move-object/from16 v12, v21

    .line 949
    .line 950
    move-object/from16 v13, v69

    .line 951
    .line 952
    const/4 v10, 0x0

    .line 953
    invoke-static {v12, v13, v11, v10}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 954
    .line 955
    .line 956
    move-result-object v12

    .line 957
    move-object v10, v4

    .line 958
    iget-wide v3, v11, Lz0/q;->T:J

    .line 959
    .line 960
    invoke-static {v3, v4}, Ljava/lang/Long;->hashCode(J)I

    .line 961
    .line 962
    .line 963
    move-result v3

    .line 964
    invoke-virtual {v11}, Lz0/q;->T()Lz0/J0;

    .line 965
    .line 966
    .line 967
    move-result-object v4

    .line 968
    invoke-static {v8, v11}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 969
    .line 970
    .line 971
    move-result-object v8

    .line 972
    invoke-virtual {v11}, Lz0/q;->G()V

    .line 973
    .line 974
    .line 975
    iget-boolean v13, v11, Lz0/q;->S:Z

    .line 976
    .line 977
    if-eqz v13, :cond_26

    .line 978
    .line 979
    move-object/from16 v13, v70

    .line 980
    .line 981
    invoke-virtual {v11, v13}, Lz0/q;->H(Loi/a;)V

    .line 982
    .line 983
    .line 984
    goto :goto_22

    .line 985
    :cond_26
    move-object/from16 v13, v70

    .line 986
    .line 987
    invoke-virtual {v11}, Lz0/q;->r()V

    .line 988
    .line 989
    .line 990
    :goto_22
    invoke-static {v12, v0, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 991
    .line 992
    .line 993
    move-object/from16 v12, v71

    .line 994
    .line 995
    invoke-static {v4, v12, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 996
    .line 997
    .line 998
    move-object/from16 v4, v72

    .line 999
    .line 1000
    invoke-static {v3, v11, v4, v11, v6}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 1001
    .line 1002
    .line 1003
    invoke-static {v8, v1, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 1004
    .line 1005
    .line 1006
    invoke-static {v14, v7}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 1007
    .line 1008
    .line 1009
    move-result-object v3

    .line 1010
    sget-object v8, LS/r0;->Min:LS/r0;

    .line 1011
    .line 1012
    invoke-static {v3, v8}, LS/q0;->a(LO0/i;LS/r0;)LO0/i;

    .line 1013
    .line 1014
    .line 1015
    move-result-object v3

    .line 1016
    const/16 v8, 0x30

    .line 1017
    .line 1018
    invoke-static {v15, v10, v11, v8}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 1019
    .line 1020
    .line 1021
    move-result-object v8

    .line 1022
    move-object v15, v8

    .line 1023
    iget-wide v7, v11, Lz0/q;->T:J

    .line 1024
    .line 1025
    invoke-static {v7, v8}, Ljava/lang/Long;->hashCode(J)I

    .line 1026
    .line 1027
    .line 1028
    move-result v7

    .line 1029
    invoke-virtual {v11}, Lz0/q;->T()Lz0/J0;

    .line 1030
    .line 1031
    .line 1032
    move-result-object v8

    .line 1033
    invoke-static {v3, v11}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 1034
    .line 1035
    .line 1036
    move-result-object v3

    .line 1037
    invoke-virtual {v11}, Lz0/q;->G()V

    .line 1038
    .line 1039
    .line 1040
    iget-boolean v10, v11, Lz0/q;->S:Z

    .line 1041
    .line 1042
    if-eqz v10, :cond_27

    .line 1043
    .line 1044
    invoke-virtual {v11, v13}, Lz0/q;->H(Loi/a;)V

    .line 1045
    .line 1046
    .line 1047
    goto :goto_23

    .line 1048
    :cond_27
    invoke-virtual {v11}, Lz0/q;->r()V

    .line 1049
    .line 1050
    .line 1051
    :goto_23
    invoke-static {v15, v0, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 1052
    .line 1053
    .line 1054
    invoke-static {v8, v12, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 1055
    .line 1056
    .line 1057
    invoke-static {v7, v11, v4, v11, v6}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 1058
    .line 1059
    .line 1060
    invoke-static {v3, v1, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 1061
    .line 1062
    .line 1063
    invoke-virtual {v5}, Lcom/apple/android/music/library/model/LibrarySections;->getTitleResourceId()I

    .line 1064
    .line 1065
    .line 1066
    move-result v0

    .line 1067
    invoke-static {v11, v0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 1068
    .line 1069
    .line 1070
    move-result-object v7

    .line 1071
    invoke-virtual {v11, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 1072
    .line 1073
    .line 1074
    move-result-object v0

    .line 1075
    check-cast v0, Lbc/a;

    .line 1076
    .line 1077
    iget-wide v0, v0, Lbc/a;->z:J

    .line 1078
    .line 1079
    sget-object v3, LRb/n;->e:Lz0/E1;

    .line 1080
    .line 1081
    invoke-virtual {v11, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 1082
    .line 1083
    .line 1084
    move-result-object v4

    .line 1085
    check-cast v4, Lbc/g;

    .line 1086
    .line 1087
    iget-object v4, v4, Lbc/g;->l:Lg8/a;

    .line 1088
    .line 1089
    invoke-virtual {v4, v11}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 1090
    .line 1091
    .line 1092
    move-result-object v27

    .line 1093
    invoke-virtual {v5}, Lcom/apple/android/music/library/model/LibrarySections;->getTitleResourceId()I

    .line 1094
    .line 1095
    .line 1096
    move-result v4

    .line 1097
    invoke-static {v11, v4}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 1098
    .line 1099
    .line 1100
    move-result-object v4

    .line 1101
    new-instance v6, Ljava/lang/StringBuilder;

    .line 1102
    .line 1103
    const-string v8, "library_categories-"

    .line 1104
    .line 1105
    invoke-direct {v6, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1106
    .line 1107
    .line 1108
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1109
    .line 1110
    .line 1111
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1112
    .line 1113
    .line 1114
    move-result-object v4

    .line 1115
    invoke-static {v14, v4, v11}, Lcom/apple/android/music/utils/ExtensionsKt;->b(LO0/i;Ljava/lang/String;Lz0/n;)LO0/i;

    .line 1116
    .line 1117
    .line 1118
    move-result-object v4

    .line 1119
    const v6, 0x7f0701e2

    .line 1120
    .line 1121
    .line 1122
    invoke-static {v11, v6}, LE1/M;->f(Lz0/n;I)F

    .line 1123
    .line 1124
    .line 1125
    move-result v6

    .line 1126
    const/4 v8, 0x0

    .line 1127
    const/4 v12, 0x1

    .line 1128
    invoke-static {v4, v8, v6, v12}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 1129
    .line 1130
    .line 1131
    move-result-object v4

    .line 1132
    const/high16 v10, 0x3f800000    # 1.0f

    .line 1133
    .line 1134
    float-to-double v12, v10

    .line 1135
    cmpl-double v6, v12, v17

    .line 1136
    .line 1137
    if-lez v6, :cond_28

    .line 1138
    .line 1139
    goto :goto_24

    .line 1140
    :cond_28
    invoke-static {v9}, LT/a;->a(Ljava/lang/String;)V

    .line 1141
    .line 1142
    .line 1143
    :goto_24
    new-instance v6, LS/x0;

    .line 1144
    .line 1145
    cmpl-float v8, v10, v16

    .line 1146
    .line 1147
    if-lez v8, :cond_29

    .line 1148
    .line 1149
    move/from16 v8, v16

    .line 1150
    .line 1151
    :goto_25
    const/4 v12, 0x1

    .line 1152
    goto :goto_26

    .line 1153
    :cond_29
    move v8, v10

    .line 1154
    goto :goto_25

    .line 1155
    :goto_26
    invoke-direct {v6, v8, v12}, LS/x0;-><init>(FZ)V

    .line 1156
    .line 1157
    .line 1158
    invoke-interface {v4, v6}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 1159
    .line 1160
    .line 1161
    move-result-object v8

    .line 1162
    new-instance v4, LK1/h;

    .line 1163
    .line 1164
    const/4 v12, 0x5

    .line 1165
    invoke-direct {v4, v12}, LK1/h;-><init>(I)V

    .line 1166
    .line 1167
    .line 1168
    const/16 v26, 0x0

    .line 1169
    .line 1170
    const/16 v29, 0x0

    .line 1171
    .line 1172
    move-object/from16 v28, v11

    .line 1173
    .line 1174
    const-wide/16 v11, 0x0

    .line 1175
    .line 1176
    const/4 v13, 0x0

    .line 1177
    move-object/from16 v22, v14

    .line 1178
    .line 1179
    const/4 v14, 0x0

    .line 1180
    const/4 v15, 0x0

    .line 1181
    const-wide/16 v16, 0x0

    .line 1182
    .line 1183
    const/16 v18, 0x0

    .line 1184
    .line 1185
    const-wide/16 v20, 0x0

    .line 1186
    .line 1187
    move-object/from16 v23, v22

    .line 1188
    .line 1189
    const/16 v22, 0x0

    .line 1190
    .line 1191
    move-object/from16 v9, v23

    .line 1192
    .line 1193
    const/16 v23, 0x0

    .line 1194
    .line 1195
    const/16 v24, 0x0

    .line 1196
    .line 1197
    const/16 v25, 0x0

    .line 1198
    .line 1199
    const/16 v30, 0x0

    .line 1200
    .line 1201
    const v31, 0x1fbf8

    .line 1202
    .line 1203
    .line 1204
    move-object/from16 v19, v4

    .line 1205
    .line 1206
    move v4, v10

    .line 1207
    move-wide/from16 v73, v0

    .line 1208
    .line 1209
    move-object v1, v9

    .line 1210
    move-wide/from16 v9, v73

    .line 1211
    .line 1212
    const/4 v0, 0x0

    .line 1213
    invoke-static/range {v7 .. v31}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 1214
    .line 1215
    .line 1216
    move-object/from16 v11, v28

    .line 1217
    .line 1218
    const v6, -0x24e4e3a4

    .line 1219
    .line 1220
    .line 1221
    invoke-virtual {v11, v6}, Lz0/q;->P(I)V

    .line 1222
    .line 1223
    .line 1224
    sget-object v6, Lcom/apple/android/music/library/model/LibrarySections;->DOWNLOADED:Lcom/apple/android/music/library/model/LibrarySections;

    .line 1225
    .line 1226
    if-ne v5, v6, :cond_2b

    .line 1227
    .line 1228
    move-object/from16 v6, p2

    .line 1229
    .line 1230
    move-object/from16 v7, p4

    .line 1231
    .line 1232
    if-eq v6, v7, :cond_2a

    .line 1233
    .line 1234
    invoke-virtual/range {v33 .. v33}, Lcom/apple/android/music/library2/LibraryViewModel;->isServiceDownloading()Z

    .line 1235
    .line 1236
    .line 1237
    move-result v8

    .line 1238
    if-eqz v8, :cond_2a

    .line 1239
    .line 1240
    const/high16 v8, 0x3f000000    # 0.5f

    .line 1241
    .line 1242
    invoke-static {v1, v8}, LS/f1;->c(LO0/i;F)LO0/i;

    .line 1243
    .line 1244
    .line 1245
    move-result-object v8

    .line 1246
    const/4 v10, 0x0

    .line 1247
    invoke-static {v8, v4, v10}, LS/J0;->a(LO0/i;FZ)LO0/i;

    .line 1248
    .line 1249
    .line 1250
    move-result-object v4

    .line 1251
    invoke-virtual {v11, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 1252
    .line 1253
    .line 1254
    move-result-object v8

    .line 1255
    check-cast v8, Lbc/a;

    .line 1256
    .line 1257
    iget-wide v8, v8, Lbc/a;->A:J

    .line 1258
    .line 1259
    invoke-virtual {v11, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 1260
    .line 1261
    .line 1262
    move-result-object v10

    .line 1263
    check-cast v10, Lbc/a;

    .line 1264
    .line 1265
    iget-wide v12, v10, Lbc/a;->E:J

    .line 1266
    .line 1267
    move-object/from16 v28, v11

    .line 1268
    .line 1269
    move-wide v11, v12

    .line 1270
    const/4 v13, 0x0

    .line 1271
    const/4 v14, 0x0

    .line 1272
    const/4 v10, 0x0

    .line 1273
    const/16 v16, 0x6

    .line 1274
    .line 1275
    const/16 v17, 0x34

    .line 1276
    .line 1277
    move-object v15, v7

    .line 1278
    move-object v7, v4

    .line 1279
    move-object v4, v15

    .line 1280
    move-object/from16 v15, v28

    .line 1281
    .line 1282
    invoke-static/range {v7 .. v17}, Lw0/w3;->a(LO0/i;JFJIFLz0/n;II)V

    .line 1283
    .line 1284
    .line 1285
    move-object v11, v15

    .line 1286
    :goto_27
    const/4 v10, 0x0

    .line 1287
    goto :goto_28

    .line 1288
    :cond_2a
    move-object v4, v7

    .line 1289
    goto :goto_27

    .line 1290
    :cond_2b
    move-object/from16 v6, p2

    .line 1291
    .line 1292
    move-object/from16 v4, p4

    .line 1293
    .line 1294
    goto :goto_27

    .line 1295
    :goto_28
    invoke-virtual {v11, v10}, Lz0/q;->Y(Z)V

    .line 1296
    .line 1297
    .line 1298
    const v7, -0x24e477a5

    .line 1299
    .line 1300
    .line 1301
    invoke-virtual {v11, v7}, Lz0/q;->P(I)V

    .line 1302
    .line 1303
    .line 1304
    move-object/from16 v7, v34

    .line 1305
    .line 1306
    if-ne v5, v7, :cond_2c

    .line 1307
    .line 1308
    sget-object v7, Lcom/apple/android/music/library/model/LibraryState;->DOWNLOADED_MUSIC:Lcom/apple/android/music/library/model/LibraryState;

    .line 1309
    .line 1310
    if-ne v6, v7, :cond_2c

    .line 1311
    .line 1312
    invoke-virtual/range {v33 .. v33}, Lcom/apple/android/music/library2/LibraryViewModel;->getRemainingDownloadsCount()I

    .line 1313
    .line 1314
    .line 1315
    move-result v7

    .line 1316
    if-lez v7, :cond_2c

    .line 1317
    .line 1318
    invoke-virtual/range {v33 .. v33}, Lcom/apple/android/music/library2/LibraryViewModel;->getRemainingDownloadsCount()I

    .line 1319
    .line 1320
    .line 1321
    move-result v7

    .line 1322
    invoke-static {v7}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 1323
    .line 1324
    .line 1325
    move-result-object v7

    .line 1326
    invoke-virtual {v11, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 1327
    .line 1328
    .line 1329
    move-result-object v2

    .line 1330
    check-cast v2, Lbc/a;

    .line 1331
    .line 1332
    iget-wide v9, v2, Lbc/a;->A:J

    .line 1333
    .line 1334
    invoke-virtual {v11, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 1335
    .line 1336
    .line 1337
    move-result-object v2

    .line 1338
    check-cast v2, Lbc/g;

    .line 1339
    .line 1340
    iget-object v2, v2, Lbc/g;->l:Lg8/a;

    .line 1341
    .line 1342
    invoke-virtual {v2, v11}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 1343
    .line 1344
    .line 1345
    move-result-object v27

    .line 1346
    const/16 v26, 0x0

    .line 1347
    .line 1348
    const/16 v29, 0x0

    .line 1349
    .line 1350
    const/4 v8, 0x0

    .line 1351
    move-object/from16 v28, v11

    .line 1352
    .line 1353
    const-wide/16 v11, 0x0

    .line 1354
    .line 1355
    const/4 v13, 0x0

    .line 1356
    const/4 v14, 0x0

    .line 1357
    const/4 v15, 0x0

    .line 1358
    const-wide/16 v16, 0x0

    .line 1359
    .line 1360
    const/16 v18, 0x0

    .line 1361
    .line 1362
    const/16 v19, 0x0

    .line 1363
    .line 1364
    const-wide/16 v20, 0x0

    .line 1365
    .line 1366
    const/16 v22, 0x0

    .line 1367
    .line 1368
    const/16 v23, 0x0

    .line 1369
    .line 1370
    const/16 v24, 0x0

    .line 1371
    .line 1372
    const/16 v25, 0x0

    .line 1373
    .line 1374
    const/16 v30, 0x0

    .line 1375
    .line 1376
    const v31, 0x1fffa

    .line 1377
    .line 1378
    .line 1379
    invoke-static/range {v7 .. v31}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 1380
    .line 1381
    .line 1382
    move-object/from16 v11, v28

    .line 1383
    .line 1384
    :cond_2c
    const/4 v10, 0x0

    .line 1385
    invoke-virtual {v11, v10}, Lz0/q;->Y(Z)V

    .line 1386
    .line 1387
    .line 1388
    const v2, -0x24e42960

    .line 1389
    .line 1390
    .line 1391
    invoke-virtual {v11, v2}, Lz0/q;->P(I)V

    .line 1392
    .line 1393
    .line 1394
    if-ne v6, v4, :cond_2e

    .line 1395
    .line 1396
    const v2, 0x7f0805f6

    .line 1397
    .line 1398
    .line 1399
    const/16 v3, 0x36

    .line 1400
    .line 1401
    invoke-static {v2, v11, v3}, Lu1/f;->b(ILz0/n;I)Lb1/d;

    .line 1402
    .line 1403
    .line 1404
    move-result-object v7

    .line 1405
    invoke-virtual {v5}, Lcom/apple/android/music/library/model/LibrarySections;->getTitleResourceId()I

    .line 1406
    .line 1407
    .line 1408
    move-result v2

    .line 1409
    invoke-static {v11, v2}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 1410
    .line 1411
    .line 1412
    move-result-object v2

    .line 1413
    filled-new-array {v2}, [Ljava/lang/Object;

    .line 1414
    .line 1415
    .line 1416
    move-result-object v2

    .line 1417
    const v3, 0x7f14023a

    .line 1418
    .line 1419
    .line 1420
    invoke-static {v3, v2, v11}, LO1/q;->r(I[Ljava/lang/Object;Lz0/n;)Ljava/lang/String;

    .line 1421
    .line 1422
    .line 1423
    move-result-object v8

    .line 1424
    const/16 v19, 0x0

    .line 1425
    .line 1426
    const/16 v20, 0x0

    .line 1427
    .line 1428
    const/16 v18, 0x0

    .line 1429
    .line 1430
    const/16 v21, 0x1f

    .line 1431
    .line 1432
    move-object/from16 v16, p0

    .line 1433
    .line 1434
    move-object/from16 v17, v1

    .line 1435
    .line 1436
    invoke-static/range {v16 .. v21}, LCk/q$a;->a(LCk/q;LO0/i;ZLoi/l;Loi/a;I)LO0/i;

    .line 1437
    .line 1438
    .line 1439
    move-result-object v1

    .line 1440
    const v2, -0x24e3d933

    .line 1441
    .line 1442
    .line 1443
    invoke-virtual {v11, v2}, Lz0/q;->P(I)V

    .line 1444
    .line 1445
    .line 1446
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 1447
    .line 1448
    .line 1449
    move-result-object v2

    .line 1450
    move-object/from16 v3, v67

    .line 1451
    .line 1452
    if-ne v2, v3, :cond_2d

    .line 1453
    .line 1454
    new-instance v2, LSb/O4;

    .line 1455
    .line 1456
    const/4 v12, 0x1

    .line 1457
    invoke-direct {v2, v12}, LSb/O4;-><init>(I)V

    .line 1458
    .line 1459
    .line 1460
    invoke-virtual {v11, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 1461
    .line 1462
    .line 1463
    :cond_2d
    check-cast v2, Loi/l;

    .line 1464
    .line 1465
    const/4 v10, 0x0

    .line 1466
    invoke-virtual {v11, v10}, Lz0/q;->Y(Z)V

    .line 1467
    .line 1468
    .line 1469
    invoke-static {v1, v2}, Lw1/v;->a(LO0/i;Loi/l;)LO0/i;

    .line 1470
    .line 1471
    .line 1472
    move-result-object v9

    .line 1473
    const v1, 0x7f06043b

    .line 1474
    .line 1475
    .line 1476
    invoke-static {v11, v1}, Lu1/a;->a(Lz0/n;I)J

    .line 1477
    .line 1478
    .line 1479
    move-result-wide v1

    .line 1480
    new-instance v10, LV0/r;

    .line 1481
    .line 1482
    const/4 v12, 0x5

    .line 1483
    invoke-direct {v10, v1, v2, v12}, LV0/r;-><init>(JI)V

    .line 1484
    .line 1485
    .line 1486
    const/16 v12, 0xc00

    .line 1487
    .line 1488
    const/16 v13, 0x30

    .line 1489
    .line 1490
    invoke-static/range {v7 .. v13}, LK/A0;->b(Lb1/d;Ljava/lang/String;LO0/i;LV0/r;Lz0/n;II)V

    .line 1491
    .line 1492
    .line 1493
    :cond_2e
    const/4 v10, 0x0

    .line 1494
    invoke-virtual {v11, v10}, Lz0/q;->Y(Z)V

    .line 1495
    .line 1496
    .line 1497
    const/4 v12, 0x1

    .line 1498
    invoke-virtual {v11, v12}, Lz0/q;->Y(Z)V

    .line 1499
    .line 1500
    .line 1501
    invoke-static {v0, v11, v10}, Lcom/apple/android/music/library3/v0;->h(LO0/i$a;Lz0/n;I)V

    .line 1502
    .line 1503
    .line 1504
    invoke-virtual {v11, v12}, Lz0/q;->Y(Z)V

    .line 1505
    .line 1506
    .line 1507
    invoke-virtual {v11, v12}, Lz0/q;->Y(Z)V

    .line 1508
    .line 1509
    .line 1510
    invoke-virtual {v11, v12}, Lz0/q;->Y(Z)V

    .line 1511
    .line 1512
    .line 1513
    :goto_29
    invoke-virtual {v11}, Lz0/q;->a0()Lz0/S0;

    .line 1514
    .line 1515
    .line 1516
    move-result-object v7

    .line 1517
    if-eqz v7, :cond_2f

    .line 1518
    .line 1519
    new-instance v0, Lcom/apple/android/music/library3/Q;

    .line 1520
    .line 1521
    move-object/from16 v1, p0

    .line 1522
    .line 1523
    move-object/from16 v4, p3

    .line 1524
    .line 1525
    move-object v2, v5

    .line 1526
    move-object v3, v6

    .line 1527
    move/from16 v5, p5

    .line 1528
    .line 1529
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/library3/Q;-><init>(LCk/q;Lcom/apple/android/music/library/model/LibrarySections;Lcom/apple/android/music/library/model/LibraryState;Loi/a;I)V

    .line 1530
    .line 1531
    .line 1532
    iput-object v0, v7, Lz0/S0;->d:Loi/p;

    .line 1533
    .line 1534
    :cond_2f
    return-void

    .line 1535
    :cond_30
    const/4 v0, 0x0

    .line 1536
    new-instance v1, Landroid/content/ActivityNotFoundException;

    .line 1537
    .line 1538
    if-eqz v18, :cond_31

    .line 1539
    .line 1540
    invoke-static/range {v18 .. v18}, LC3/b;->f(Ljava/lang/Object;)Ljava/lang/String;

    .line 1541
    .line 1542
    .line 1543
    move-result-object v15

    .line 1544
    goto :goto_2a

    .line 1545
    :cond_31
    move-object v15, v0

    .line 1546
    :goto_2a
    const-string v0, "Activity ("

    .line 1547
    .line 1548
    const-string v2, ") is not a ViewModelStoreOwner"

    .line 1549
    .line 1550
    invoke-static {v0, v15, v2}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 1551
    .line 1552
    .line 1553
    move-result-object v0

    .line 1554
    invoke-direct {v1, v0}, Landroid/content/ActivityNotFoundException;-><init>(Ljava/lang/String;)V

    .line 1555
    .line 1556
    .line 1557
    throw v1
.end method

.method public static final g(Lcom/apple/android/music/library3/H;Lz0/n;I)V
    .locals 13

    .line 1
    const v0, 0x4bbb8058    # 2.4576176E7f

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object v10

    .line 8
    invoke-virtual {v10, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    const/4 v0, 0x4

    .line 13
    const/4 v1, 0x2

    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    move p1, v0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move p1, v1

    .line 19
    :goto_0
    or-int/2addr p1, p2

    .line 20
    and-int/lit8 v2, p1, 0x3

    .line 21
    .line 22
    if-ne v2, v1, :cond_2

    .line 23
    .line 24
    invoke-virtual {v10}, Lz0/q;->j()Z

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    if-nez v2, :cond_1

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_1
    invoke-virtual {v10}, Lz0/q;->I()V

    .line 32
    .line 33
    .line 34
    goto/16 :goto_4

    .line 35
    .line 36
    :cond_2
    :goto_1
    const v2, 0x277197bc

    .line 37
    .line 38
    .line 39
    invoke-virtual {v10, v2}, Lz0/q;->P(I)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v10}, Lz0/q;->A()Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    sget-object v3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 47
    .line 48
    if-ne v2, v3, :cond_4

    .line 49
    .line 50
    const-class v2, Lcom/apple/android/music/library3/v0$d;

    .line 51
    .line 52
    invoke-virtual {v2}, Ljava/lang/Class;->getEnclosingMethod()Ljava/lang/reflect/Method;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    if-eqz v2, :cond_3

    .line 57
    .line 58
    invoke-virtual {v2}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    goto :goto_2

    .line 63
    :cond_3
    const/4 v2, 0x0

    .line 64
    :goto_2
    invoke-virtual {v10, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    :cond_4
    check-cast v2, Ljava/lang/String;

    .line 68
    .line 69
    const/4 v2, 0x0

    .line 70
    invoke-virtual {v10, v2}, Lz0/q;->Y(Z)V

    .line 71
    .line 72
    .line 73
    sget-object v4, LO0/i$a;->a:LO0/i$a;

    .line 74
    .line 75
    const/high16 v5, 0x3f800000    # 1.0f

    .line 76
    .line 77
    invoke-static {v4, v5}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 78
    .line 79
    .line 80
    move-result-object v4

    .line 81
    const v5, 0x7f060031

    .line 82
    .line 83
    .line 84
    invoke-static {v10, v5}, Lu1/a;->a(Lz0/n;I)J

    .line 85
    .line 86
    .line 87
    move-result-wide v5

    .line 88
    sget-object v7, LV0/a0;->a:LV0/a0$a;

    .line 89
    .line 90
    invoke-static {v4, v5, v6, v7}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 91
    .line 92
    .line 93
    move-result-object v4

    .line 94
    const v5, 0x7f0700e6

    .line 95
    .line 96
    .line 97
    invoke-static {v10, v5}, LE1/M;->f(Lz0/n;I)F

    .line 98
    .line 99
    .line 100
    move-result v5

    .line 101
    const/4 v6, 0x0

    .line 102
    invoke-static {v4, v5, v6, v1}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    sget-object v4, LS/e;->e:LS/e$c;

    .line 107
    .line 108
    const v5, 0x2771e327

    .line 109
    .line 110
    .line 111
    invoke-virtual {v10, v5}, Lz0/q;->P(I)V

    .line 112
    .line 113
    .line 114
    and-int/lit8 p1, p1, 0xe

    .line 115
    .line 116
    if-ne p1, v0, :cond_5

    .line 117
    .line 118
    const/4 p1, 0x1

    .line 119
    goto :goto_3

    .line 120
    :cond_5
    move p1, v2

    .line 121
    :goto_3
    invoke-virtual {v10}, Lz0/q;->A()Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    if-nez p1, :cond_6

    .line 126
    .line 127
    if-ne v0, v3, :cond_7

    .line 128
    .line 129
    :cond_6
    new-instance v0, LBa/X;

    .line 130
    .line 131
    const/4 p1, 0x5

    .line 132
    invoke-direct {v0, p0, p1}, LBa/X;-><init>(Ljava/lang/Object;I)V

    .line 133
    .line 134
    .line 135
    invoke-virtual {v10, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 136
    .line 137
    .line 138
    :cond_7
    move-object v9, v0

    .line 139
    check-cast v9, Loi/l;

    .line 140
    .line 141
    invoke-virtual {v10, v2}, Lz0/q;->Y(Z)V

    .line 142
    .line 143
    .line 144
    const/4 v7, 0x0

    .line 145
    const/4 v8, 0x0

    .line 146
    const/4 v2, 0x0

    .line 147
    const/4 v3, 0x0

    .line 148
    const/4 v5, 0x0

    .line 149
    const/4 v6, 0x0

    .line 150
    const/16 v11, 0x6000

    .line 151
    .line 152
    const/16 v12, 0x1ee

    .line 153
    .line 154
    invoke-static/range {v1 .. v12}, LU/c;->a(LO0/i;LU/L;LS/T0;LS/e$m;LO0/e$a;LO/C;ZLK/X0;Loi/l;Lz0/n;II)V

    .line 155
    .line 156
    .line 157
    :goto_4
    invoke-virtual {v10}, Lz0/q;->a0()Lz0/S0;

    .line 158
    .line 159
    .line 160
    move-result-object p1

    .line 161
    if-eqz p1, :cond_8

    .line 162
    .line 163
    new-instance v0, LGj/x;

    .line 164
    .line 165
    invoke-direct {v0, p0, p2}, LGj/x;-><init>(Lcom/apple/android/music/library3/H;I)V

    .line 166
    .line 167
    .line 168
    iput-object v0, p1, Lz0/S0;->d:Loi/p;

    .line 169
    .line 170
    :cond_8
    return-void
.end method

.method public static final h(LO0/i$a;Lz0/n;I)V
    .locals 8

    .line 1
    const v0, 0x62c401ff

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object v5

    .line 8
    or-int/lit8 p1, p2, 0x6

    .line 9
    .line 10
    and-int/lit8 p1, p1, 0x3

    .line 11
    .line 12
    const/4 v0, 0x2

    .line 13
    if-ne p1, v0, :cond_1

    .line 14
    .line 15
    invoke-virtual {v5}, Lz0/q;->j()Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-nez p1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-virtual {v5}, Lz0/q;->I()V

    .line 23
    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_1
    :goto_0
    sget-object p0, LO0/i$a;->a:LO0/i$a;

    .line 27
    .line 28
    const/high16 p1, 0x3f800000    # 1.0f

    .line 29
    .line 30
    invoke-static {p0, p1}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    const-wide/high16 v2, 0x3fe0000000000000L    # 0.5

    .line 35
    .line 36
    double-to-float v2, v2

    .line 37
    const p1, 0x7f06044c

    .line 38
    .line 39
    .line 40
    invoke-static {v5, p1}, Lu1/a;->a(Lz0/n;I)J

    .line 41
    .line 42
    .line 43
    move-result-wide v3

    .line 44
    const/16 v6, 0x30

    .line 45
    .line 46
    const/4 v7, 0x0

    .line 47
    invoke-static/range {v1 .. v7}, Lw0/C1;->a(LO0/i;FJLz0/n;II)V

    .line 48
    .line 49
    .line 50
    :goto_1
    invoke-virtual {v5}, Lz0/q;->a0()Lz0/S0;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    if-eqz p1, :cond_2

    .line 55
    .line 56
    new-instance v0, LSb/O2;

    .line 57
    .line 58
    const/4 v1, 0x1

    .line 59
    invoke-direct {v0, p2, v1, p0}, LSb/O2;-><init>(IILjava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    iput-object v0, p1, Lz0/S0;->d:Loi/p;

    .line 63
    .line 64
    :cond_2
    return-void
.end method

.method public static final i(LQ7/e;Lz0/n;I)V
    .locals 10

    .line 1
    const v0, -0xfcac603

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object v5

    .line 8
    invoke-virtual {v5, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    const/4 v0, 0x2

    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    const/4 p1, 0x4

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move p1, v0

    .line 18
    :goto_0
    or-int/2addr p1, p2

    .line 19
    and-int/lit8 p1, p1, 0x3

    .line 20
    .line 21
    if-ne p1, v0, :cond_2

    .line 22
    .line 23
    invoke-virtual {v5}, Lz0/q;->j()Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-nez p1, :cond_1

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_1
    invoke-virtual {v5}, Lz0/q;->I()V

    .line 31
    .line 32
    .line 33
    goto :goto_2

    .line 34
    :cond_2
    :goto_1
    sget-object p1, LO0/i$a;->a:LO0/i$a;

    .line 35
    .line 36
    sget-object v0, LRb/n;->f:Lz0/E1;

    .line 37
    .line 38
    invoke-virtual {v5, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    check-cast v0, Lbc/f;

    .line 43
    .line 44
    iget-object v0, v0, Lbc/f;->h:La0/g;

    .line 45
    .line 46
    invoke-static {p1, v0}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    const/4 v0, 0x0

    .line 51
    int-to-float v0, v0

    .line 52
    const/16 v1, 0x3e

    .line 53
    .line 54
    invoke-static {v0, v1}, Lw0/O;->b(FI)Lw0/P;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    const v1, 0x7f06001b

    .line 59
    .line 60
    .line 61
    move v3, v1

    .line 62
    invoke-static {v5, v3}, Lu1/a;->a(Lz0/n;I)J

    .line 63
    .line 64
    .line 65
    move-result-wide v1

    .line 66
    invoke-static {v5, v3}, Lu1/a;->a(Lz0/n;I)J

    .line 67
    .line 68
    .line 69
    move-result-wide v3

    .line 70
    const/4 v6, 0x0

    .line 71
    const/16 v7, 0xc

    .line 72
    .line 73
    invoke-static/range {v1 .. v7}, Lw0/O;->a(JJLz0/n;II)Lw0/N;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    new-instance v1, Lcom/apple/android/music/library3/v0$e;

    .line 78
    .line 79
    invoke-direct {v1, p0}, Lcom/apple/android/music/library3/v0$e;-><init>(LQ7/e;)V

    .line 80
    .line 81
    .line 82
    const v2, 0x409df26f

    .line 83
    .line 84
    .line 85
    const/4 v4, 0x1

    .line 86
    invoke-static {v2, v4, v1, v5}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 87
    .line 88
    .line 89
    move-result-object v6

    .line 90
    const/4 v2, 0x0

    .line 91
    move-object v7, v5

    .line 92
    const/4 v5, 0x0

    .line 93
    const/high16 v8, 0x30000

    .line 94
    .line 95
    const/16 v9, 0x12

    .line 96
    .line 97
    move-object v1, p1

    .line 98
    move-object v4, v0

    .line 99
    invoke-static/range {v1 .. v9}, Lw0/T;->a(LO0/i;LV0/f0;Lw0/N;Lw0/P;LK/M;LH0/h;Lz0/n;II)V

    .line 100
    .line 101
    .line 102
    move-object v5, v7

    .line 103
    :goto_2
    invoke-virtual {v5}, Lz0/q;->a0()Lz0/S0;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    if-eqz p1, :cond_3

    .line 108
    .line 109
    new-instance v0, Lcb/C0;

    .line 110
    .line 111
    const/4 v1, 0x1

    .line 112
    invoke-direct {v0, p2, v1, p0}, Lcb/C0;-><init>(IILjava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    iput-object v0, p1, Lz0/S0;->d:Loi/p;

    .line 116
    .line 117
    :cond_3
    return-void
.end method

.method public static final j(LQ7/e;Lz0/n;I)V
    .locals 10

    .line 1
    const v0, -0x777aecc4

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object v5

    .line 8
    invoke-virtual {v5, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    const/4 v0, 0x2

    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    const/4 p1, 0x4

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move p1, v0

    .line 18
    :goto_0
    or-int/2addr p1, p2

    .line 19
    const/4 v1, 0x3

    .line 20
    and-int/2addr p1, v1

    .line 21
    if-ne p1, v0, :cond_2

    .line 22
    .line 23
    invoke-virtual {v5}, Lz0/q;->j()Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-nez p1, :cond_1

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_1
    invoke-virtual {v5}, Lz0/q;->I()V

    .line 31
    .line 32
    .line 33
    goto :goto_2

    .line 34
    :cond_2
    :goto_1
    sget-object p1, LO0/i$a;->a:LO0/i$a;

    .line 35
    .line 36
    const/4 v0, 0x0

    .line 37
    invoke-static {p1, v0, v1}, LS/f1;->v(LO0/i;LO0/e$b;I)LO0/i;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    sget-object v0, LRb/n;->f:Lz0/E1;

    .line 42
    .line 43
    invoke-virtual {v5, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    check-cast v0, Lbc/f;

    .line 48
    .line 49
    iget-object v0, v0, Lbc/f;->h:La0/g;

    .line 50
    .line 51
    invoke-static {p1, v0}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    const/4 v0, 0x0

    .line 56
    int-to-float v0, v0

    .line 57
    const/16 v1, 0x3e

    .line 58
    .line 59
    invoke-static {v0, v1}, Lw0/O;->b(FI)Lw0/P;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    const v1, 0x7f06001b

    .line 64
    .line 65
    .line 66
    move v3, v1

    .line 67
    invoke-static {v5, v3}, Lu1/a;->a(Lz0/n;I)J

    .line 68
    .line 69
    .line 70
    move-result-wide v1

    .line 71
    invoke-static {v5, v3}, Lu1/a;->a(Lz0/n;I)J

    .line 72
    .line 73
    .line 74
    move-result-wide v3

    .line 75
    const/4 v6, 0x0

    .line 76
    const/16 v7, 0xc

    .line 77
    .line 78
    invoke-static/range {v1 .. v7}, Lw0/O;->a(JJLz0/n;II)Lw0/N;

    .line 79
    .line 80
    .line 81
    move-result-object v3

    .line 82
    new-instance v1, Lcom/apple/android/music/library3/v0$f;

    .line 83
    .line 84
    invoke-direct {v1, p0}, Lcom/apple/android/music/library3/v0$f;-><init>(LQ7/e;)V

    .line 85
    .line 86
    .line 87
    const v2, 0x253f652e

    .line 88
    .line 89
    .line 90
    const/4 v4, 0x1

    .line 91
    invoke-static {v2, v4, v1, v5}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 92
    .line 93
    .line 94
    move-result-object v6

    .line 95
    const/4 v2, 0x0

    .line 96
    move-object v7, v5

    .line 97
    const/4 v5, 0x0

    .line 98
    const/high16 v8, 0x30000

    .line 99
    .line 100
    const/16 v9, 0x12

    .line 101
    .line 102
    move-object v1, p1

    .line 103
    move-object v4, v0

    .line 104
    invoke-static/range {v1 .. v9}, Lw0/T;->a(LO0/i;LV0/f0;Lw0/N;Lw0/P;LK/M;LH0/h;Lz0/n;II)V

    .line 105
    .line 106
    .line 107
    move-object v5, v7

    .line 108
    :goto_2
    invoke-virtual {v5}, Lz0/q;->a0()Lz0/S0;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    if-eqz p1, :cond_3

    .line 113
    .line 114
    new-instance v0, Lcom/apple/android/music/library3/N;

    .line 115
    .line 116
    const/4 v1, 0x0

    .line 117
    invoke-direct {v0, p2, v1, p0}, Lcom/apple/android/music/library3/N;-><init>(IILjava/lang/Object;)V

    .line 118
    .line 119
    .line 120
    iput-object v0, p1, Lz0/S0;->d:Loi/p;

    .line 121
    .line 122
    :cond_3
    return-void
.end method

.method public static final k(Lcom/apple/android/music/mediaapi/models/MediaEntity;ILcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/library3/i;LSb/o;Lz0/n;I)V
    .locals 40

    move-object/from16 v1, p0

    move/from16 v7, p1

    move-object/from16 v3, p2

    move-object/from16 v8, p3

    move-object/from16 v9, p4

    move/from16 v10, p6

    const/4 v11, 0x1

    const v0, 0x47bd4ddd

    move-object/from16 v2, p5

    .line 1
    invoke-interface {v2, v0}, Lz0/n;->i(I)Lz0/q;

    move-result-object v12

    and-int/lit8 v0, v10, 0x6

    const/16 v21, 0x2

    if-nez v0, :cond_1

    invoke-virtual {v12, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    move/from16 v0, v21

    :goto_0
    or-int/2addr v0, v10

    goto :goto_1

    :cond_1
    move v0, v10

    :goto_1
    and-int/lit8 v2, v10, 0x30

    if-nez v2, :cond_3

    invoke-virtual {v12, v7}, Lz0/q;->e(I)Z

    move-result v2

    if-eqz v2, :cond_2

    const/16 v2, 0x20

    goto :goto_2

    :cond_2
    const/16 v2, 0x10

    :goto_2
    or-int/2addr v0, v2

    :cond_3
    and-int/lit16 v2, v10, 0x180

    if-nez v2, :cond_5

    invoke-virtual {v12, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_4

    const/16 v2, 0x100

    goto :goto_3

    :cond_4
    const/16 v2, 0x80

    :goto_3
    or-int/2addr v0, v2

    :cond_5
    and-int/lit16 v2, v10, 0xc00

    if-nez v2, :cond_7

    invoke-virtual {v12, v8}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_6

    const/16 v2, 0x800

    goto :goto_4

    :cond_6
    const/16 v2, 0x400

    :goto_4
    or-int/2addr v0, v2

    :cond_7
    and-int/lit16 v2, v10, 0x6000

    if-nez v2, :cond_9

    invoke-virtual {v12, v9}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_8

    const/16 v2, 0x4000

    goto :goto_5

    :cond_8
    const/16 v2, 0x2000

    :goto_5
    or-int/2addr v0, v2

    :cond_9
    and-int/lit16 v2, v0, 0x2493

    const/16 v4, 0x2492

    if-ne v2, v4, :cond_b

    invoke-virtual {v12}, Lz0/q;->j()Z

    move-result v2

    if-nez v2, :cond_a

    goto :goto_6

    .line 2
    :cond_a
    invoke-virtual {v12}, Lz0/q;->I()V

    move-object v6, v12

    goto/16 :goto_18

    :cond_b
    :goto_6
    const v2, 0x286cc1fd

    .line 3
    invoke-virtual {v12, v2}, Lz0/q;->P(I)V

    .line 4
    invoke-virtual {v12}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v2

    .line 5
    sget-object v4, Lz0/n$a;->a:Lz0/n$a$a;

    if-ne v2, v4, :cond_d

    .line 6
    const-class v2, Lcom/apple/android/music/library3/N0;

    invoke-virtual {v2}, Ljava/lang/Class;->getEnclosingMethod()Ljava/lang/reflect/Method;

    move-result-object v2

    if-eqz v2, :cond_c

    invoke-virtual {v2}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    move-result-object v2

    goto :goto_7

    :cond_c
    const/4 v2, 0x0

    .line 7
    :goto_7
    invoke-virtual {v12, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 8
    :cond_d
    check-cast v2, Ljava/lang/String;

    const/4 v6, 0x0

    .line 9
    invoke-virtual {v12, v6}, Lz0/q;->Y(Z)V

    .line 10
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getFetchableArtworkToken()Ljava/lang/String;

    move-result-object v14

    .line 11
    sget-object v16, Lcom/apple/android/music/common/N;->INSTANCE:Lcom/apple/android/music/common/N;

    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-object/from16 v16, v2

    invoke-static {v1}, Lcom/apple/android/music/common/N;->s(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    move-result-object v2

    .line 12
    sget-object v5, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 13
    invoke-virtual {v12, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v5

    .line 14
    check-cast v5, Landroid/content/Context;

    .line 15
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    move-result-object v18

    if-eqz v18, :cond_e

    invoke-virtual/range {v18 .. v18}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->isDownloaded()Z

    .line 16
    :cond_e
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    move-result-object v13

    const v15, 0x286ced32

    invoke-virtual {v12, v15}, Lz0/q;->P(I)V

    invoke-virtual {v12, v13}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v13

    invoke-virtual {v12, v14}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v15

    or-int/2addr v13, v15

    .line 17
    invoke-virtual {v12}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v15

    if-nez v13, :cond_f

    if-ne v15, v4, :cond_10

    .line 18
    :cond_f
    invoke-static {v2}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    move-result-object v15

    .line 19
    invoke-virtual {v12, v15}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 20
    :cond_10
    check-cast v15, Lz0/t0;

    .line 21
    invoke-virtual {v12, v6}, Lz0/q;->Y(Z)V

    .line 22
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    move-result-object v13

    if-eqz v13, :cond_11

    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getAllArtworkTokens()Ljava/util/Map;

    move-result-object v13

    if-eqz v13, :cond_11

    .line 23
    invoke-interface {v13}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v13

    goto :goto_8

    :cond_11
    const/4 v13, 0x0

    :goto_8
    const v6, 0x286d05d9

    invoke-virtual {v12, v6}, Lz0/q;->P(I)V

    if-nez v13, :cond_12

    const/4 v6, 0x0

    goto :goto_9

    .line 24
    :cond_12
    move-object/from16 v22, v13

    check-cast v22, Ljava/lang/Iterable;

    const v6, 0x286d099a

    .line 25
    invoke-virtual {v12, v6}, Lz0/q;->P(I)V

    .line 26
    invoke-virtual {v12}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v6

    if-ne v6, v4, :cond_13

    .line 27
    new-instance v6, LK/p;

    invoke-direct {v6, v11}, LK/p;-><init>(I)V

    .line 28
    invoke-virtual {v12, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 29
    :cond_13
    move-object/from16 v26, v6

    check-cast v26, Loi/l;

    const/4 v6, 0x0

    .line 30
    invoke-virtual {v12, v6}, Lz0/q;->Y(Z)V

    const/16 v24, 0x0

    const/16 v25, 0x0

    .line 31
    const-string v23, "\n"

    const/16 v27, 0x1e

    invoke-static/range {v22 .. v27}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 32
    :goto_9
    invoke-virtual {v12, v6}, Lz0/q;->Y(Z)V

    .line 33
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 34
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 35
    invoke-interface {v15}, Lz0/D1;->getValue()Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Ljava/lang/String;

    .line 36
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isUserCreatedPlaylist()Z

    move-result v13

    const v6, 0x286d66bd

    invoke-virtual {v12, v6}, Lz0/q;->P(I)V

    .line 37
    invoke-interface {v15}, Lz0/D1;->getValue()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    .line 38
    invoke-static {v6}, Li7/a;->k(Ljava/lang/String;)Z

    move-result v6

    if-nez v6, :cond_16

    .line 39
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    move-result-object v6

    const v11, 0x286d753f

    invoke-virtual {v12, v11}, Lz0/q;->P(I)V

    invoke-virtual {v12, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v11

    invoke-virtual {v12, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v20

    or-int v11, v11, v20

    invoke-virtual {v12, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v20

    or-int v11, v11, v20

    invoke-virtual {v12, v15}, Lz0/q;->O(Ljava/lang/Object;)Z

    move-result v20

    or-int v11, v11, v20

    invoke-virtual {v12, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v20

    or-int v11, v11, v20

    move/from16 v20, v0

    .line 40
    invoke-virtual {v12}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v0

    if-nez v11, :cond_15

    if-ne v0, v4, :cond_14

    goto :goto_a

    :cond_14
    move-object/from16 v37, v4

    move-object/from16 v39, v6

    move-object v5, v15

    move-object/from16 v38, v16

    move/from16 v15, v20

    const/4 v11, 0x0

    goto :goto_b

    .line 41
    :cond_15
    :goto_a
    new-instance v0, Lcom/apple/android/music/library3/L0;

    move-object v11, v6

    const/4 v6, 0x0

    move-object/from16 v37, v4

    move-object/from16 v39, v11

    move-object/from16 v38, v16

    const/4 v11, 0x0

    move-object v4, v3

    move-object v3, v5

    move-object v5, v15

    move/from16 v15, v20

    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/library3/L0;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Landroid/content/Context;Lcom/apple/android/music/library2/LibraryViewModel;Lz0/t0;Lkotlin/coroutines/Continuation;)V

    .line 42
    invoke-virtual {v12, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 43
    :goto_b
    check-cast v0, Loi/p;

    .line 44
    invoke-virtual {v12, v11}, Lz0/q;->Y(Z)V

    move-object/from16 v2, v39

    .line 45
    invoke-static {v2, v14, v0, v12}, Lz0/V;->f(Ljava/lang/Object;Ljava/lang/Object;Loi/p;Lz0/n;)V

    goto :goto_c

    :cond_16
    move-object/from16 v37, v4

    move-object v5, v15

    move-object/from16 v38, v16

    const/4 v11, 0x0

    move v15, v0

    .line 46
    :goto_c
    invoke-virtual {v12, v11}, Lz0/q;->Y(Z)V

    .line 47
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    const v2, 0x286e049e

    invoke-virtual {v12, v2}, Lz0/q;->P(I)V

    const v2, 0xe000

    and-int/2addr v2, v15

    const/16 v3, 0x4000

    if-ne v2, v3, :cond_17

    const/4 v6, 0x1

    goto :goto_d

    :cond_17
    move v6, v11

    :goto_d
    invoke-virtual {v12, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v2, v6

    and-int/lit8 v3, v15, 0x70

    const/16 v4, 0x20

    if-ne v3, v4, :cond_18

    const/4 v6, 0x1

    goto :goto_e

    :cond_18
    move v6, v11

    :goto_e
    or-int/2addr v2, v6

    .line 48
    invoke-virtual {v12}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v4

    if-nez v2, :cond_19

    move-object/from16 v2, v37

    if-ne v4, v2, :cond_1a

    goto :goto_f

    :cond_19
    move-object/from16 v2, v37

    .line 49
    :goto_f
    new-instance v4, Lcom/apple/android/music/library3/K;

    invoke-direct {v4, v9, v1, v7}, Lcom/apple/android/music/library3/K;-><init>(LSb/o;Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 50
    invoke-virtual {v12, v4}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 51
    :cond_1a
    check-cast v4, Loi/a;

    .line 52
    invoke-virtual {v12, v11}, Lz0/q;->Y(Z)V

    const v6, 0x286df93a

    .line 53
    invoke-virtual {v12, v6}, Lz0/q;->P(I)V

    and-int/lit16 v6, v15, 0x1c00

    const/16 v14, 0x800

    if-ne v6, v14, :cond_1b

    const/4 v6, 0x1

    goto :goto_10

    :cond_1b
    move v6, v11

    :goto_10
    invoke-virtual {v12, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    move-result v14

    or-int/2addr v6, v14

    const/16 v14, 0x20

    if-ne v3, v14, :cond_1c

    const/4 v3, 0x1

    goto :goto_11

    :cond_1c
    move v3, v11

    :goto_11
    or-int/2addr v3, v6

    .line 54
    invoke-virtual {v12}, Lz0/q;->A()Ljava/lang/Object;

    move-result-object v6

    if-nez v3, :cond_1d

    if-ne v6, v2, :cond_1e

    .line 55
    :cond_1d
    new-instance v6, Lcom/apple/android/music/library3/L;

    invoke-direct {v6, v8, v1, v7}, Lcom/apple/android/music/library3/L;-><init>(Lcom/apple/android/music/library3/i;Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 56
    invoke-virtual {v12, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 57
    :cond_1e
    check-cast v6, Loi/a;

    .line 58
    invoke-virtual {v12, v11}, Lz0/q;->Y(Z)V

    .line 59
    invoke-static {v0, v4, v6}, LK/U;->e(LO0/i;Loi/a;Loi/a;)LO0/i;

    move-result-object v2

    .line 60
    sget-object v3, LS/e;->c:LS/e$l;

    .line 61
    sget-object v4, LO0/c$a;->m:LO0/e$a;

    .line 62
    invoke-static {v3, v4, v12, v11}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    move-result-object v3

    .line 63
    iget-wide v14, v12, Lz0/q;->T:J

    .line 64
    invoke-static {v14, v15}, Ljava/lang/Long;->hashCode(J)I

    move-result v4

    .line 65
    invoke-virtual {v12}, Lz0/q;->T()Lz0/J0;

    move-result-object v6

    .line 66
    invoke-static {v2, v12}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    move-result-object v2

    .line 67
    sget-object v14, Lo1/g;->I:Lo1/g$a;

    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 68
    sget-object v14, Lo1/g$a;->b:Lo1/E$a;

    .line 69
    invoke-virtual {v12}, Lz0/q;->G()V

    .line 70
    iget-boolean v15, v12, Lz0/q;->S:Z

    if-eqz v15, :cond_1f

    .line 71
    invoke-virtual {v12, v14}, Lz0/q;->H(Loi/a;)V

    goto :goto_12

    .line 72
    :cond_1f
    invoke-virtual {v12}, Lz0/q;->r()V

    .line 73
    :goto_12
    sget-object v15, Lo1/g$a;->f:Lo1/g$a$c;

    .line 74
    invoke-static {v3, v15, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 75
    sget-object v3, Lo1/g$a;->e:Lo1/g$a$e;

    .line 76
    invoke-static {v6, v3, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 77
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    .line 78
    sget-object v6, Lo1/g$a;->g:Lo1/g$a$b;

    .line 79
    invoke-static {v12, v4, v6}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 80
    sget-object v4, Lo1/g$a;->h:Lo1/g$a$a;

    .line 81
    invoke-static {v12, v4}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 82
    sget-object v11, Lo1/g$a;->d:Lo1/g$a$d;

    .line 83
    invoke-static {v2, v11, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    const/high16 v2, 0x3f800000    # 1.0f

    const/4 v7, 0x0

    .line 84
    invoke-static {v0, v2, v7}, LS/J0;->a(LO0/i;FZ)LO0/i;

    move-result-object v2

    .line 85
    sget-object v8, LO0/c$a;->e:LO0/e;

    .line 86
    invoke-static {v8, v7}, LS/l;->d(LO0/c;Z)Lm1/a0;

    move-result-object v8

    .line 87
    iget-wide v9, v12, Lz0/q;->T:J

    .line 88
    invoke-static {v9, v10}, Ljava/lang/Long;->hashCode(J)I

    move-result v7

    .line 89
    invoke-virtual {v12}, Lz0/q;->T()Lz0/J0;

    move-result-object v9

    .line 90
    invoke-static {v2, v12}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    move-result-object v2

    .line 91
    invoke-virtual {v12}, Lz0/q;->G()V

    .line 92
    iget-boolean v10, v12, Lz0/q;->S:Z

    if-eqz v10, :cond_20

    .line 93
    invoke-virtual {v12, v14}, Lz0/q;->H(Loi/a;)V

    goto :goto_13

    .line 94
    :cond_20
    invoke-virtual {v12}, Lz0/q;->r()V

    .line 95
    :goto_13
    invoke-static {v8, v15, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 96
    invoke-static {v9, v3, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 97
    invoke-static {v7, v12, v6, v12, v4}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 98
    invoke-static {v2, v11, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 99
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageAspectRatio()F

    move-result v2

    const/4 v11, 0x0

    .line 100
    invoke-static {v0, v2, v11}, LS/J0;->a(LO0/i;FZ)LO0/i;

    move-result-object v2

    .line 101
    sget-object v3, LRb/n;->d:Lz0/E1;

    .line 102
    invoke-virtual {v12, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v4

    .line 103
    check-cast v4, Lbc/a;

    .line 104
    iget-wide v6, v4, Lbc/a;->W:J

    .line 105
    invoke-virtual {v12, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v4

    .line 106
    check-cast v4, Lbc/a;

    .line 107
    iget-wide v14, v4, Lbc/a;->W:J

    const/16 v17, 0x0

    const/16 v18, 0xc

    move-object/from16 v16, v12

    move v4, v13

    move-wide v12, v6

    .line 108
    invoke-static/range {v12 .. v18}, Lw0/O;->a(JJLz0/n;II)Lw0/N;

    move-result-object v14

    move-object/from16 v6, v16

    const v7, 0x7f0701d5

    .line 109
    invoke-static {v6, v7}, LE1/M;->f(Lz0/n;I)F

    move-result v7

    .line 110
    invoke-virtual {v6, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v8

    .line 111
    check-cast v8, Lbc/a;

    .line 112
    iget-wide v8, v8, Lbc/a;->P:J

    .line 113
    invoke-static {v8, v9, v7}, LBd/c;->b(JF)LK/M;

    move-result-object v16

    .line 114
    sget-object v7, LRb/n;->f:Lz0/E1;

    .line 115
    invoke-virtual {v6, v7}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v7

    .line 116
    check-cast v7, Lbc/f;

    .line 117
    iget-object v13, v7, Lbc/f;->g:La0/g;

    .line 118
    new-instance v7, Lcom/apple/android/music/library3/M0;

    move-object/from16 v8, v38

    invoke-direct {v7, v8, v1, v4, v5}, Lcom/apple/android/music/library3/M0;-><init>(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;ZLz0/t0;)V

    const v4, -0x5a6b4151

    const/4 v5, 0x1

    invoke-static {v4, v5, v7, v6}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    move-result-object v17

    const/16 v20, 0x8

    const/4 v15, 0x0

    const/high16 v19, 0x30000

    move-object v12, v2

    move-object/from16 v18, v6

    .line 119
    invoke-static/range {v12 .. v20}, Lw0/T;->a(LO0/i;LV0/f0;Lw0/N;Lw0/P;LK/M;LH0/h;Lz0/n;II)V

    .line 120
    invoke-virtual {v6, v5}, Lz0/q;->Y(Z)V

    const v2, 0x7f0705d0

    .line 121
    invoke-static {v6, v2}, LE1/M;->f(Lz0/n;I)F

    move-result v2

    invoke-static {v0, v2}, LS/f1;->f(LO0/i;F)LO0/i;

    move-result-object v2

    .line 122
    invoke-static {v2, v6}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 123
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    move-result-object v13

    .line 124
    invoke-static {v1}, Lcom/apple/android/music/collection/mediaapi/controller/b$c;->g(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    move-result v23

    .line 125
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    const v2, -0x4cd3f79d

    invoke-virtual {v6, v2}, Lz0/q;->P(I)V

    if-eqz v13, :cond_24

    .line 126
    invoke-static {v13}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    move-result v2

    if-eqz v2, :cond_21

    goto :goto_16

    .line 127
    :cond_21
    invoke-virtual {v6, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v2

    .line 128
    check-cast v2, Lbc/a;

    .line 129
    iget-wide v4, v2, Lbc/a;->z:J

    .line 130
    sget-object v2, LRb/n;->e:Lz0/E1;

    .line 131
    invoke-virtual {v6, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v2

    .line 132
    check-cast v2, Lbc/g;

    .line 133
    iget-object v2, v2, Lbc/g;->t:Lg8/a;

    .line 134
    invoke-virtual {v2, v6}, Lg8/a;->d(Lz0/n;)Lz1/X;

    move-result-object v14

    .line 135
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getSubtitle()Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_23

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v2

    if-nez v2, :cond_22

    goto :goto_14

    :cond_22
    const/4 v15, 0x1

    goto :goto_15

    :cond_23
    :goto_14
    move/from16 v15, v21

    .line 136
    :goto_15
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    move-result v24

    const/16 v25, 0x0

    const/16 v27, 0x0

    const/4 v12, 0x0

    const/16 v16, 0x0

    const-wide/16 v19, 0x0

    const-wide/16 v21, 0x0

    const/16 v28, 0x4d1

    move-wide/from16 v17, v4

    move-object/from16 v26, v6

    .line 137
    invoke-static/range {v12 .. v28}, LXb/f;->a(LO0/i;Ljava/lang/String;Lz1/X;IIJJJZZLK1/h;Lz0/n;II)V

    :cond_24
    :goto_16
    const/4 v11, 0x0

    .line 138
    invoke-virtual {v6, v11}, Lz0/q;->Y(Z)V

    .line 139
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getSubtitle()Ljava/lang/String;

    move-result-object v12

    const v2, -0x4cd3b5cb

    invoke-virtual {v6, v2}, Lz0/q;->P(I)V

    if-eqz v12, :cond_26

    .line 140
    invoke-virtual {v12}, Ljava/lang/String;->length()I

    move-result v2

    if-nez v2, :cond_25

    goto :goto_17

    .line 141
    :cond_25
    const-string v2, "recently_added_subtitle-"

    invoke-virtual {v2, v12}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v0, v2, v6}, Lcom/apple/android/music/utils/ExtensionsKt;->b(LO0/i;Ljava/lang/String;Lz0/n;)LO0/i;

    move-result-object v13

    .line 142
    invoke-virtual {v6, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v2

    .line 143
    check-cast v2, Lbc/a;

    .line 144
    iget-wide v14, v2, Lbc/a;->b:J

    .line 145
    sget-object v2, LRb/n;->e:Lz0/E1;

    .line 146
    invoke-virtual {v6, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    move-result-object v2

    .line 147
    check-cast v2, Lbc/g;

    .line 148
    iget-object v2, v2, Lbc/g;->t:Lg8/a;

    .line 149
    invoke-virtual {v2, v6}, Lg8/a;->d(Lz0/n;)Lz1/X;

    move-result-object v32

    const/16 v31, 0x0

    const/16 v34, 0x0

    const-wide/16 v16, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const-wide/16 v21, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const-wide/16 v25, 0x0

    const/16 v27, 0x2

    const/16 v28, 0x0

    const/16 v29, 0x1

    const/16 v30, 0x0

    const/16 v35, 0x6180

    const v36, 0x1aff8

    move-object/from16 v33, v6

    .line 150
    invoke-static/range {v12 .. v36}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    :cond_26
    :goto_17
    const/4 v11, 0x0

    .line 151
    invoke-virtual {v6, v11}, Lz0/q;->Y(Z)V

    const v2, 0x7f07050c

    .line 152
    invoke-static {v6, v2}, LE1/M;->f(Lz0/n;I)F

    move-result v2

    invoke-static {v0, v2}, LS/f1;->f(LO0/i;F)LO0/i;

    move-result-object v0

    invoke-static {v0, v6}, LE1/M;->c(LO0/i;Lz0/n;)V

    const/4 v5, 0x1

    .line 153
    invoke-virtual {v6, v5}, Lz0/q;->Y(Z)V

    .line 154
    :goto_18
    invoke-virtual {v6}, Lz0/q;->a0()Lz0/S0;

    move-result-object v7

    if-eqz v7, :cond_27

    new-instance v0, Lcom/apple/android/music/library3/M;

    move/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move/from16 v6, p6

    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/library3/M;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;ILcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/library3/i;LSb/o;I)V

    .line 155
    iput-object v0, v7, Lz0/S0;->d:Loi/p;

    :cond_27
    return-void
.end method

.method public static final l(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/library2/LibraryViewModel;Lgi/c;)Ljava/io/Serializable;
    .locals 9

    .line 1
    instance-of v0, p3, Lcom/apple/android/music/library3/d1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Lcom/apple/android/music/library3/d1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/library3/d1;->c:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/library3/d1;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/library3/d1;

    .line 21
    .line 22
    invoke-direct {v0, p3}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, Lcom/apple/android/music/library3/d1;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/library3/d1;->c:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-object p1, v0, Lcom/apple/android/music/library3/d1;->a:Lcom/apple/android/music/model/CollectionItemView;

    .line 37
    .line 38
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_4

    .line 42
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    .line 46
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p0

    .line 50
    :cond_2
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    instance-of p3, p0, Lcom/apple/android/music/mediaapi/models/Album;

    .line 54
    .line 55
    if-nez p3, :cond_3

    .line 56
    .line 57
    goto :goto_5

    .line 58
    :cond_3
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 59
    .line 60
    .line 61
    move-result-object p3

    .line 62
    instance-of v2, p3, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 63
    .line 64
    const/4 v4, 0x0

    .line 65
    if-eqz v2, :cond_4

    .line 66
    .line 67
    check-cast p3, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_4
    move-object p3, v4

    .line 71
    :goto_1
    const/4 v2, 0x6

    .line 72
    if-eqz p3, :cond_5

    .line 73
    .line 74
    invoke-virtual {p3}, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;->getAlbumMediaType()I

    .line 75
    .line 76
    .line 77
    move-result p3

    .line 78
    goto :goto_2

    .line 79
    :cond_5
    move p3, v2

    .line 80
    :goto_2
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 81
    .line 82
    .line 83
    move-result-object v5

    .line 84
    instance-of v6, v5, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 85
    .line 86
    if-eqz v6, :cond_6

    .line 87
    .line 88
    move-object v4, v5

    .line 89
    check-cast v4, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 90
    .line 91
    :cond_6
    const-wide/16 v5, 0x0

    .line 92
    .line 93
    if-eqz v4, :cond_7

    .line 94
    .line 95
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;->getRepresentativeItemPersistentId()J

    .line 96
    .line 97
    .line 98
    move-result-wide v7

    .line 99
    goto :goto_3

    .line 100
    :cond_7
    move-wide v7, v5

    .line 101
    :goto_3
    cmp-long v4, v7, v5

    .line 102
    .line 103
    if-lez v4, :cond_b

    .line 104
    .line 105
    if-ne p3, v2, :cond_8

    .line 106
    .line 107
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->catalogId()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object p3

    .line 111
    const-string v2, "0"

    .line 112
    .line 113
    invoke-static {p3, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 114
    .line 115
    .line 116
    move-result p3

    .line 117
    if-eqz p3, :cond_b

    .line 118
    .line 119
    :cond_8
    check-cast p0, Lcom/apple/android/music/mediaapi/models/Album;

    .line 120
    .line 121
    iput-object p1, v0, Lcom/apple/android/music/library3/d1;->a:Lcom/apple/android/music/model/CollectionItemView;

    .line 122
    .line 123
    iput v3, v0, Lcom/apple/android/music/library3/d1;->c:I

    .line 124
    .line 125
    invoke-virtual {p2, p0, v0}, Lcom/apple/android/music/library2/LibraryViewModel;->queryRepresentativeAlbumContent$app_fuseRelease(Lcom/apple/android/music/mediaapi/models/Album;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object p3

    .line 129
    if-ne p3, v1, :cond_9

    .line 130
    .line 131
    return-object v1

    .line 132
    :cond_9
    :goto_4
    check-cast p3, Lcom/apple/android/music/model/CollectionItemView;

    .line 133
    .line 134
    if-nez p3, :cond_a

    .line 135
    .line 136
    return-object p1

    .line 137
    :cond_a
    return-object p3

    .line 138
    :cond_b
    :goto_5
    return-object p1
.end method
