.class public LK/V;
.super LK/c;
.source "MusicApp"


# instance fields
.field public o0:Li1/x;


# direct methods
.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method


# virtual methods
.method public final D2(Landroid/view/KeyEvent;)Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final E2(Landroid/view/KeyEvent;)V
    .locals 0

    .line 1
    iget-object p0, p0, LK/c;->Y:Loi/a;

    .line 2
    .line 3
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final m1()V
    .locals 1

    .line 1
    invoke-super {p0}, LK/c;->m1()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LK/V;->o0:Li1/x;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, LK/V;->o0:Li1/x;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    invoke-virtual {p0, v0}, LK/c;->y2(Z)V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public final p0(Li1/o;Li1/p;J)V
    .locals 11

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, LK/c;->p0(Li1/o;Li1/p;J)V

    .line 2
    .line 3
    .line 4
    sget-object v0, Li1/p;->Main:Li1/p;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    const/4 v2, 0x0

    .line 8
    if-ne p2, v0, :cond_6

    .line 9
    .line 10
    iget-object p2, p0, LK/V;->o0:Li1/x;

    .line 11
    .line 12
    if-nez p2, :cond_0

    .line 13
    .line 14
    const/4 p2, 0x1

    .line 15
    invoke-static {p1, p2}, LO/n1;->f(Li1/o;Z)Z

    .line 16
    .line 17
    .line 18
    move-result p2

    .line 19
    if-eqz p2, :cond_8

    .line 20
    .line 21
    iget-object p1, p1, Li1/o;->a:Ljava/lang/Object;

    .line 22
    .line 23
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    check-cast p1, Li1/x;

    .line 28
    .line 29
    invoke-virtual {p1}, Li1/x;->a()V

    .line 30
    .line 31
    .line 32
    iput-object p1, p0, LK/V;->o0:Li1/x;

    .line 33
    .line 34
    iget-boolean p2, p0, LK/c;->X:Z

    .line 35
    .line 36
    if-eqz p2, :cond_8

    .line 37
    .line 38
    iget-wide p1, p1, Li1/x;->c:J

    .line 39
    .line 40
    invoke-virtual {p0, p1, p2, v2}, LK/c;->A2(JZ)V

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :cond_0
    iget-object v0, p1, Li1/o;->a:Ljava/lang/Object;

    .line 45
    .line 46
    move-object v3, v0

    .line 47
    check-cast v3, Ljava/util/Collection;

    .line 48
    .line 49
    invoke-interface {v3}, Ljava/util/Collection;->size()I

    .line 50
    .line 51
    .line 52
    move-result v3

    .line 53
    move v4, v2

    .line 54
    :goto_0
    iget-object v5, p1, Li1/o;->a:Ljava/lang/Object;

    .line 55
    .line 56
    if-ge v4, v3, :cond_4

    .line 57
    .line 58
    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v6

    .line 62
    check-cast v6, Li1/x;

    .line 63
    .line 64
    invoke-static {v6}, LOc/c;->f(Li1/x;)Z

    .line 65
    .line 66
    .line 67
    move-result v6

    .line 68
    if-nez v6, :cond_3

    .line 69
    .line 70
    sget-object p1, Lp1/o0;->s:Lz0/E1;

    .line 71
    .line 72
    invoke-static {p0, p1}, Lo1/i;->a(Lo1/h;Lz0/C;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    check-cast p1, Lp1/p1;

    .line 77
    .line 78
    invoke-interface {p1}, Lp1/p1;->e()J

    .line 79
    .line 80
    .line 81
    move-result-wide p1

    .line 82
    invoke-static {p0}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    iget-object v0, v0, Lo1/E;->b0:LO1/c;

    .line 87
    .line 88
    invoke-interface {v0, p1, p2}, LO1/c;->U1(J)J

    .line 89
    .line 90
    .line 91
    move-result-wide p1

    .line 92
    const/16 v0, 0x20

    .line 93
    .line 94
    shr-long v3, p1, v0

    .line 95
    .line 96
    long-to-int v3, v3

    .line 97
    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 98
    .line 99
    .line 100
    move-result v3

    .line 101
    shr-long v6, p3, v0

    .line 102
    .line 103
    long-to-int v4, v6

    .line 104
    int-to-float v4, v4

    .line 105
    sub-float/2addr v3, v4

    .line 106
    const/4 v4, 0x0

    .line 107
    invoke-static {v4, v3}, Ljava/lang/Math;->max(FF)F

    .line 108
    .line 109
    .line 110
    move-result v3

    .line 111
    const/high16 v6, 0x40000000    # 2.0f

    .line 112
    .line 113
    div-float/2addr v3, v6

    .line 114
    const-wide v7, 0xffffffffL

    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    and-long/2addr p1, v7

    .line 120
    long-to-int p1, p1

    .line 121
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 122
    .line 123
    .line 124
    move-result p1

    .line 125
    and-long v9, p3, v7

    .line 126
    .line 127
    long-to-int p2, v9

    .line 128
    int-to-float p2, p2

    .line 129
    sub-float/2addr p1, p2

    .line 130
    invoke-static {v4, p1}, Ljava/lang/Math;->max(FF)F

    .line 131
    .line 132
    .line 133
    move-result p1

    .line 134
    div-float/2addr p1, v6

    .line 135
    invoke-static {v3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 136
    .line 137
    .line 138
    move-result p2

    .line 139
    int-to-long v3, p2

    .line 140
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 141
    .line 142
    .line 143
    move-result p1

    .line 144
    int-to-long p1, p1

    .line 145
    shl-long/2addr v3, v0

    .line 146
    and-long/2addr p1, v7

    .line 147
    or-long/2addr p1, v3

    .line 148
    move-object v0, v5

    .line 149
    check-cast v0, Ljava/util/Collection;

    .line 150
    .line 151
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 152
    .line 153
    .line 154
    move-result v0

    .line 155
    move v3, v2

    .line 156
    :goto_1
    if-ge v3, v0, :cond_8

    .line 157
    .line 158
    invoke-interface {v5, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    move-result-object v4

    .line 162
    check-cast v4, Li1/x;

    .line 163
    .line 164
    invoke-virtual {v4}, Li1/x;->b()Z

    .line 165
    .line 166
    .line 167
    move-result v6

    .line 168
    if-nez v6, :cond_2

    .line 169
    .line 170
    invoke-static {v4, p3, p4, p1, p2}, LOc/c;->k(Li1/x;JJ)Z

    .line 171
    .line 172
    .line 173
    move-result v4

    .line 174
    if-eqz v4, :cond_1

    .line 175
    .line 176
    goto :goto_2

    .line 177
    :cond_1
    add-int/lit8 v3, v3, 0x1

    .line 178
    .line 179
    goto :goto_1

    .line 180
    :cond_2
    :goto_2
    iput-object v1, p0, LK/V;->o0:Li1/x;

    .line 181
    .line 182
    invoke-virtual {p0, v2}, LK/c;->y2(Z)V

    .line 183
    .line 184
    .line 185
    return-void

    .line 186
    :cond_3
    add-int/lit8 v4, v4, 0x1

    .line 187
    .line 188
    goto/16 :goto_0

    .line 189
    .line 190
    :cond_4
    invoke-interface {v5, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 191
    .line 192
    .line 193
    move-result-object p1

    .line 194
    check-cast p1, Li1/x;

    .line 195
    .line 196
    invoke-virtual {p1}, Li1/x;->a()V

    .line 197
    .line 198
    .line 199
    iget-boolean p1, p0, LK/c;->X:Z

    .line 200
    .line 201
    if-eqz p1, :cond_5

    .line 202
    .line 203
    iget-wide p1, p2, Li1/x;->c:J

    .line 204
    .line 205
    invoke-virtual {p0, p1, p2, v2}, LK/c;->z2(JZ)V

    .line 206
    .line 207
    .line 208
    iget-object p1, p0, LK/c;->Y:Loi/a;

    .line 209
    .line 210
    invoke-interface {p1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 211
    .line 212
    .line 213
    :cond_5
    iput-object v1, p0, LK/V;->o0:Li1/x;

    .line 214
    .line 215
    return-void

    .line 216
    :cond_6
    sget-object p3, Li1/p;->Final:Li1/p;

    .line 217
    .line 218
    if-ne p2, p3, :cond_8

    .line 219
    .line 220
    iget-object p2, p0, LK/V;->o0:Li1/x;

    .line 221
    .line 222
    if-eqz p2, :cond_8

    .line 223
    .line 224
    iget-object p1, p1, Li1/o;->a:Ljava/lang/Object;

    .line 225
    .line 226
    move-object p2, p1

    .line 227
    check-cast p2, Ljava/util/Collection;

    .line 228
    .line 229
    invoke-interface {p2}, Ljava/util/Collection;->size()I

    .line 230
    .line 231
    .line 232
    move-result p2

    .line 233
    move p3, v2

    .line 234
    :goto_3
    if-ge p3, p2, :cond_8

    .line 235
    .line 236
    invoke-interface {p1, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 237
    .line 238
    .line 239
    move-result-object p4

    .line 240
    check-cast p4, Li1/x;

    .line 241
    .line 242
    invoke-virtual {p4}, Li1/x;->b()Z

    .line 243
    .line 244
    .line 245
    move-result v0

    .line 246
    if-eqz v0, :cond_7

    .line 247
    .line 248
    iget-object v0, p0, LK/V;->o0:Li1/x;

    .line 249
    .line 250
    invoke-virtual {p4, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 251
    .line 252
    .line 253
    move-result p4

    .line 254
    if-nez p4, :cond_7

    .line 255
    .line 256
    iput-object v1, p0, LK/V;->o0:Li1/x;

    .line 257
    .line 258
    invoke-virtual {p0, v2}, LK/c;->y2(Z)V

    .line 259
    .line 260
    .line 261
    return-void

    .line 262
    :cond_7
    add-int/lit8 p3, p3, 0x1

    .line 263
    .line 264
    goto :goto_3

    .line 265
    :cond_8
    return-void
.end method

.method public final v2()Li1/T;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method
