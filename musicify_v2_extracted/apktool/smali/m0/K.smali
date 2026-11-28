.class public final Lm0/K;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lm0/K$a;
    }
.end annotation


# direct methods
.method public static final a(IILl0/m1;)J
    .locals 10

    .line 1
    const-wide v0, 0xffffffffL

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    const/16 v2, 0x20

    .line 7
    .line 8
    const/4 v3, -0x1

    .line 9
    if-ne p0, v3, :cond_0

    .line 10
    .line 11
    int-to-long p0, p1

    .line 12
    shl-long/2addr p0, v2

    .line 13
    int-to-long v2, v3

    .line 14
    and-long/2addr v0, v2

    .line 15
    or-long/2addr p0, v0

    .line 16
    return-wide p0

    .line 17
    :cond_0
    const/4 v4, 0x0

    .line 18
    const/4 v5, 0x1

    .line 19
    if-le p0, p1, :cond_1

    .line 20
    .line 21
    move p1, v5

    .line 22
    goto :goto_0

    .line 23
    :cond_1
    move p1, v4

    .line 24
    :goto_0
    iget-object v6, p2, Ll0/m1;->d:Lz0/M;

    .line 25
    .line 26
    if-eqz v6, :cond_2

    .line 27
    .line 28
    invoke-virtual {v6}, Lz0/M;->getValue()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v6

    .line 32
    check-cast v6, Ll0/m1$b;

    .line 33
    .line 34
    if-eqz v6, :cond_2

    .line 35
    .line 36
    iget-object v6, v6, Ll0/m1$b;->b:Ll0/D0;

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_2
    const/4 v6, 0x0

    .line 40
    :goto_1
    if-eqz v6, :cond_3

    .line 41
    .line 42
    invoke-virtual {v6, p0, v4}, Ll0/D0;->a(IZ)J

    .line 43
    .line 44
    .line 45
    move-result-wide v6

    .line 46
    goto :goto_2

    .line 47
    :cond_3
    invoke-static {p0, p0}, LNj/u0;->d(II)J

    .line 48
    .line 49
    .line 50
    move-result-wide v6

    .line 51
    :goto_2
    invoke-virtual {p2, v6, v7}, Ll0/m1;->f(J)J

    .line 52
    .line 53
    .line 54
    move-result-wide v8

    .line 55
    invoke-static {v6, v7}, Lz1/W;->d(J)Z

    .line 56
    .line 57
    .line 58
    move-result p2

    .line 59
    if-eqz p2, :cond_4

    .line 60
    .line 61
    invoke-static {v8, v9}, Lz1/W;->d(J)Z

    .line 62
    .line 63
    .line 64
    move-result p2

    .line 65
    if-eqz p2, :cond_4

    .line 66
    .line 67
    sget-object p2, Ll0/s0;->Untransformed:Ll0/s0;

    .line 68
    .line 69
    goto :goto_3

    .line 70
    :cond_4
    invoke-static {v6, v7}, Lz1/W;->d(J)Z

    .line 71
    .line 72
    .line 73
    move-result p2

    .line 74
    if-nez p2, :cond_5

    .line 75
    .line 76
    invoke-static {v8, v9}, Lz1/W;->d(J)Z

    .line 77
    .line 78
    .line 79
    move-result p2

    .line 80
    if-nez p2, :cond_5

    .line 81
    .line 82
    sget-object p2, Ll0/s0;->Replacement:Ll0/s0;

    .line 83
    .line 84
    goto :goto_3

    .line 85
    :cond_5
    invoke-static {v6, v7}, Lz1/W;->d(J)Z

    .line 86
    .line 87
    .line 88
    move-result p2

    .line 89
    if-eqz p2, :cond_6

    .line 90
    .line 91
    invoke-static {v8, v9}, Lz1/W;->d(J)Z

    .line 92
    .line 93
    .line 94
    move-result p2

    .line 95
    if-nez p2, :cond_6

    .line 96
    .line 97
    sget-object p2, Ll0/s0;->Insertion:Ll0/s0;

    .line 98
    .line 99
    goto :goto_3

    .line 100
    :cond_6
    sget-object p2, Ll0/s0;->Deletion:Ll0/s0;

    .line 101
    .line 102
    :goto_3
    sget-object v4, Lm0/K$a;->a:[I

    .line 103
    .line 104
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 105
    .line 106
    .line 107
    move-result p2

    .line 108
    aget p2, v4, p2

    .line 109
    .line 110
    if-eq p2, v5, :cond_e

    .line 111
    .line 112
    const/4 v4, 0x2

    .line 113
    if-eq p2, v4, :cond_d

    .line 114
    .line 115
    const/4 v3, 0x3

    .line 116
    if-eq p2, v3, :cond_b

    .line 117
    .line 118
    const/4 v3, 0x4

    .line 119
    if-ne p2, v3, :cond_a

    .line 120
    .line 121
    if-eqz p1, :cond_8

    .line 122
    .line 123
    shr-long p1, v8, v2

    .line 124
    .line 125
    long-to-int p1, p1

    .line 126
    if-ne p0, p1, :cond_7

    .line 127
    .line 128
    sget-object p1, Ll0/p1;->Start:Ll0/p1;

    .line 129
    .line 130
    invoke-static {p0, p1}, Lm0/b;->b(ILl0/p1;)J

    .line 131
    .line 132
    .line 133
    move-result-wide p0

    .line 134
    return-wide p0

    .line 135
    :cond_7
    and-long p0, v8, v0

    .line 136
    .line 137
    long-to-int p0, p0

    .line 138
    sget-object p1, Ll0/p1;->End:Ll0/p1;

    .line 139
    .line 140
    invoke-static {p0, p1}, Lm0/b;->b(ILl0/p1;)J

    .line 141
    .line 142
    .line 143
    move-result-wide p0

    .line 144
    return-wide p0

    .line 145
    :cond_8
    and-long p1, v8, v0

    .line 146
    .line 147
    long-to-int p1, p1

    .line 148
    if-ne p0, p1, :cond_9

    .line 149
    .line 150
    sget-object p1, Ll0/p1;->End:Ll0/p1;

    .line 151
    .line 152
    invoke-static {p0, p1}, Lm0/b;->b(ILl0/p1;)J

    .line 153
    .line 154
    .line 155
    move-result-wide p0

    .line 156
    return-wide p0

    .line 157
    :cond_9
    shr-long p0, v8, v2

    .line 158
    .line 159
    long-to-int p0, p0

    .line 160
    sget-object p1, Ll0/p1;->Start:Ll0/p1;

    .line 161
    .line 162
    invoke-static {p0, p1}, Lm0/b;->b(ILl0/p1;)J

    .line 163
    .line 164
    .line 165
    move-result-wide p0

    .line 166
    return-wide p0

    .line 167
    :cond_a
    new-instance p0, Lai/n;

    .line 168
    .line 169
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 170
    .line 171
    .line 172
    throw p0

    .line 173
    :cond_b
    if-eqz p1, :cond_c

    .line 174
    .line 175
    and-long p0, v8, v0

    .line 176
    .line 177
    long-to-int p0, p0

    .line 178
    sget-object p1, Ll0/p1;->Start:Ll0/p1;

    .line 179
    .line 180
    invoke-static {p0, p1}, Lm0/b;->b(ILl0/p1;)J

    .line 181
    .line 182
    .line 183
    move-result-wide p0

    .line 184
    return-wide p0

    .line 185
    :cond_c
    shr-long p0, v8, v2

    .line 186
    .line 187
    long-to-int p0, p0

    .line 188
    sget-object p1, Ll0/p1;->End:Ll0/p1;

    .line 189
    .line 190
    invoke-static {p0, p1}, Lm0/b;->b(ILl0/p1;)J

    .line 191
    .line 192
    .line 193
    move-result-wide p0

    .line 194
    return-wide p0

    .line 195
    :cond_d
    int-to-long p0, p0

    .line 196
    shl-long/2addr p0, v2

    .line 197
    int-to-long v2, v3

    .line 198
    and-long/2addr v0, v2

    .line 199
    or-long/2addr p0, v0

    .line 200
    return-wide p0

    .line 201
    :cond_e
    if-eqz p1, :cond_f

    .line 202
    .line 203
    sget-object p1, Ll0/p1;->Start:Ll0/p1;

    .line 204
    .line 205
    goto :goto_4

    .line 206
    :cond_f
    sget-object p1, Ll0/p1;->End:Ll0/p1;

    .line 207
    .line 208
    :goto_4
    invoke-static {p0, p1}, Lm0/b;->b(ILl0/p1;)J

    .line 209
    .line 210
    .line 211
    move-result-wide p0

    .line 212
    return-wide p0
.end method
