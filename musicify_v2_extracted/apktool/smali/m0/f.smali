.class public final Lm0/f;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lm0/f$a;
    }
.end annotation


# direct methods
.method public static final a(Ll0/m1;Lm0/q;Ll0/l1;J)J
    .locals 10

    .line 1
    invoke-virtual {p1}, Lm0/q;->n()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    const-wide v2, 0x7fffffff7fffffffL

    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    and-long/2addr v2, v0

    .line 11
    const-wide v4, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    cmp-long v2, v2, v4

    .line 17
    .line 18
    if-nez v2, :cond_0

    .line 19
    .line 20
    goto/16 :goto_6

    .line 21
    .line 22
    :cond_0
    invoke-virtual {p0}, Ll0/m1;->d()Lk0/b;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    iget-object v2, v2, Lk0/b;->c:Ljava/lang/CharSequence;

    .line 27
    .line 28
    invoke-interface {v2}, Ljava/lang/CharSequence;->length()I

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    if-nez v2, :cond_1

    .line 33
    .line 34
    goto/16 :goto_6

    .line 35
    .line 36
    :cond_1
    invoke-virtual {p0}, Ll0/m1;->d()Lk0/b;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    iget-wide v2, p0, Lk0/b;->d:J

    .line 41
    .line 42
    invoke-virtual {p1}, Lm0/q;->l()Lb0/F0;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    const/4 p1, -0x1

    .line 47
    if-nez p0, :cond_2

    .line 48
    .line 49
    move p0, p1

    .line 50
    goto :goto_0

    .line 51
    :cond_2
    sget-object v6, Lm0/f$a;->a:[I

    .line 52
    .line 53
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 54
    .line 55
    .line 56
    move-result p0

    .line 57
    aget p0, v6, p0

    .line 58
    .line 59
    :goto_0
    if-eq p0, p1, :cond_d

    .line 60
    .line 61
    const/4 p1, 0x1

    .line 62
    const-wide v6, 0xffffffffL

    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    const/4 v8, 0x2

    .line 68
    const/16 v9, 0x20

    .line 69
    .line 70
    if-eq p0, p1, :cond_4

    .line 71
    .line 72
    if-eq p0, v8, :cond_4

    .line 73
    .line 74
    const/4 p1, 0x3

    .line 75
    if-ne p0, p1, :cond_3

    .line 76
    .line 77
    sget p0, Lz1/W;->c:I

    .line 78
    .line 79
    and-long p0, v2, v6

    .line 80
    .line 81
    :goto_1
    long-to-int p0, p0

    .line 82
    goto :goto_2

    .line 83
    :cond_3
    new-instance p0, Lai/n;

    .line 84
    .line 85
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 86
    .line 87
    .line 88
    throw p0

    .line 89
    :cond_4
    sget p0, Lz1/W;->c:I

    .line 90
    .line 91
    shr-long p0, v2, v9

    .line 92
    .line 93
    goto :goto_1

    .line 94
    :goto_2
    invoke-virtual {p2}, Ll0/l1;->c()Lz1/Q;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    if-nez p1, :cond_5

    .line 99
    .line 100
    goto/16 :goto_6

    .line 101
    .line 102
    :cond_5
    shr-long/2addr v0, v9

    .line 103
    long-to-int v0, v0

    .line 104
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 105
    .line 106
    .line 107
    move-result v0

    .line 108
    iget-object v1, p1, Lz1/Q;->b:Lz1/s;

    .line 109
    .line 110
    invoke-virtual {v1, p0}, Lz1/s;->d(I)I

    .line 111
    .line 112
    .line 113
    move-result p0

    .line 114
    invoke-virtual {p1, p0}, Lz1/Q;->f(I)F

    .line 115
    .line 116
    .line 117
    move-result v2

    .line 118
    invoke-virtual {p1, p0}, Lz1/Q;->g(I)F

    .line 119
    .line 120
    .line 121
    move-result p1

    .line 122
    invoke-static {v2, p1}, Ljava/lang/Math;->min(FF)F

    .line 123
    .line 124
    .line 125
    move-result v3

    .line 126
    invoke-static {v2, p1}, Ljava/lang/Math;->max(FF)F

    .line 127
    .line 128
    .line 129
    move-result p1

    .line 130
    invoke-static {v0, v3, p1}, Lui/j;->g(FFF)F

    .line 131
    .line 132
    .line 133
    move-result p1

    .line 134
    const-wide/16 v2, 0x0

    .line 135
    .line 136
    invoke-static {p3, p4, v2, v3}, LO1/l;->b(JJ)Z

    .line 137
    .line 138
    .line 139
    move-result v2

    .line 140
    if-nez v2, :cond_6

    .line 141
    .line 142
    sub-float/2addr v0, p1

    .line 143
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 144
    .line 145
    .line 146
    move-result v0

    .line 147
    shr-long/2addr p3, v9

    .line 148
    long-to-int p3, p3

    .line 149
    div-int/2addr p3, v8

    .line 150
    int-to-float p3, p3

    .line 151
    cmpl-float p3, v0, p3

    .line 152
    .line 153
    if-lez p3, :cond_6

    .line 154
    .line 155
    goto :goto_6

    .line 156
    :cond_6
    invoke-virtual {v1, p0}, Lz1/s;->f(I)F

    .line 157
    .line 158
    .line 159
    move-result p3

    .line 160
    invoke-virtual {v1, p0}, Lz1/s;->b(I)F

    .line 161
    .line 162
    .line 163
    move-result p0

    .line 164
    sub-float/2addr p0, p3

    .line 165
    int-to-float p4, v8

    .line 166
    div-float/2addr p0, p4

    .line 167
    add-float/2addr p0, p3

    .line 168
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 169
    .line 170
    .line 171
    move-result p1

    .line 172
    int-to-long p3, p1

    .line 173
    invoke-static {p0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 174
    .line 175
    .line 176
    move-result p0

    .line 177
    int-to-long p0, p0

    .line 178
    shl-long/2addr p3, v9

    .line 179
    and-long/2addr p0, v6

    .line 180
    or-long/2addr p0, p3

    .line 181
    invoke-virtual {p2}, Ll0/l1;->e()Lm1/A;

    .line 182
    .line 183
    .line 184
    move-result-object p3

    .line 185
    const/4 p4, 0x0

    .line 186
    if-eqz p3, :cond_8

    .line 187
    .line 188
    invoke-interface {p3}, Lm1/A;->b()Z

    .line 189
    .line 190
    .line 191
    move-result v0

    .line 192
    if-eqz v0, :cond_7

    .line 193
    .line 194
    goto :goto_3

    .line 195
    :cond_7
    move-object p3, p4

    .line 196
    :goto_3
    if-eqz p3, :cond_8

    .line 197
    .line 198
    invoke-static {p3}, Lp0/Y;->b(Lm1/A;)LU0/d;

    .line 199
    .line 200
    .line 201
    move-result-object p3

    .line 202
    invoke-static {p0, p1, p3}, Lcom/apple/android/music/library3/N0;->e(JLU0/d;)J

    .line 203
    .line 204
    .line 205
    move-result-wide p0

    .line 206
    :cond_8
    invoke-virtual {p2}, Ll0/l1;->e()Lm1/A;

    .line 207
    .line 208
    .line 209
    move-result-object p3

    .line 210
    if-eqz p3, :cond_c

    .line 211
    .line 212
    invoke-interface {p3}, Lm1/A;->b()Z

    .line 213
    .line 214
    .line 215
    move-result v0

    .line 216
    if-eqz v0, :cond_9

    .line 217
    .line 218
    goto :goto_4

    .line 219
    :cond_9
    move-object p3, p4

    .line 220
    :goto_4
    if-eqz p3, :cond_c

    .line 221
    .line 222
    iget-object p2, p2, Ll0/l1;->d:Lz0/C0;

    .line 223
    .line 224
    invoke-virtual {p2}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 225
    .line 226
    .line 227
    move-result-object p2

    .line 228
    check-cast p2, Lm1/A;

    .line 229
    .line 230
    if-eqz p2, :cond_b

    .line 231
    .line 232
    invoke-interface {p2}, Lm1/A;->b()Z

    .line 233
    .line 234
    .line 235
    move-result v0

    .line 236
    if-eqz v0, :cond_a

    .line 237
    .line 238
    goto :goto_5

    .line 239
    :cond_a
    move-object p2, p4

    .line 240
    :goto_5
    if-eqz p2, :cond_b

    .line 241
    .line 242
    invoke-interface {p2, p3, p0, p1}, Lm1/A;->q(Lm1/A;J)J

    .line 243
    .line 244
    .line 245
    move-result-wide p2

    .line 246
    new-instance p4, LU0/c;

    .line 247
    .line 248
    invoke-direct {p4, p2, p3}, LU0/c;-><init>(J)V

    .line 249
    .line 250
    .line 251
    :cond_b
    if-eqz p4, :cond_c

    .line 252
    .line 253
    iget-wide p0, p4, LU0/c;->a:J

    .line 254
    .line 255
    :cond_c
    return-wide p0

    .line 256
    :cond_d
    :goto_6
    return-wide v4
.end method
