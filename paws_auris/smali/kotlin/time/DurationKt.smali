.class public abstract Lkotlin/time/DurationKt;
.super Ljava/lang/Object;
.source "_"


# direct methods
.method public static final access$durationOfMillis(J)J
    .locals 2

    .line 1
    sget v0, Lkotlin/time/Duration;->B:I

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    shl-long/2addr p0, v0

    .line 5
    const-wide/16 v0, 0x1

    .line 6
    .line 7
    add-long/2addr p0, v0

    .line 8
    sget v0, Lkotlin/time/DurationJvmKt;->В:I

    .line 9
    .line 10
    return-wide p0
.end method

.method public static final convertDurationUnitOverflow(JLkotlin/time/DurationUnit;Lkotlin/time/DurationUnit;)J
    .locals 1

    .line 1
    const-string v0, "sourceUnit"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "targetUnit"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p3}, Lkotlin/time/DurationUnit;->getTimeUnit$kotlin_stdlib()Ljava/util/concurrent/TimeUnit;

    .line 12
    .line 13
    .line 14
    move-result-object p3

    .line 15
    invoke-virtual {p2}, Lkotlin/time/DurationUnit;->getTimeUnit$kotlin_stdlib()Ljava/util/concurrent/TimeUnit;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    invoke-virtual {p3, p0, p1, p2}, Ljava/util/concurrent/TimeUnit;->convert(JLjava/util/concurrent/TimeUnit;)J

    .line 20
    .line 21
    .line 22
    move-result-wide p0

    .line 23
    return-wide p0
.end method

.method public static final toDuration(ILkotlin/time/DurationUnit;)J
    .locals 12

    .line 1
    const-string v0, "unit"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lkotlin/time/DurationUnit;->SECONDS:Lkotlin/time/DurationUnit;

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const/4 v1, 0x1

    .line 13
    if-gtz v0, :cond_0

    .line 14
    .line 15
    int-to-long v2, p0

    .line 16
    sget-object p0, Lkotlin/time/DurationUnit;->NANOSECONDS:Lkotlin/time/DurationUnit;

    .line 17
    .line 18
    invoke-static {v2, v3, p1, p0}, Lkotlin/time/DurationKt;->convertDurationUnitOverflow(JLkotlin/time/DurationUnit;Lkotlin/time/DurationUnit;)J

    .line 19
    .line 20
    .line 21
    move-result-wide p0

    .line 22
    sget v0, Lkotlin/time/Duration;->B:I

    .line 23
    .line 24
    shl-long/2addr p0, v1

    .line 25
    sget v0, Lkotlin/time/DurationJvmKt;->В:I

    .line 26
    .line 27
    return-wide p0

    .line 28
    :cond_0
    int-to-long v2, p0

    .line 29
    sget-object p0, Lkotlin/time/DurationUnit;->NANOSECONDS:Lkotlin/time/DurationUnit;

    .line 30
    .line 31
    const-wide v4, 0x3ffffffffffa14bfL    # 1.9999999999138678

    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    invoke-static {v4, v5, p0, p1}, Lkotlin/time/DurationKt;->convertDurationUnitOverflow(JLkotlin/time/DurationUnit;Lkotlin/time/DurationUnit;)J

    .line 37
    .line 38
    .line 39
    move-result-wide v4

    .line 40
    neg-long v6, v4

    .line 41
    cmp-long v0, v6, v2

    .line 42
    .line 43
    if-gtz v0, :cond_1

    .line 44
    .line 45
    cmp-long v0, v2, v4

    .line 46
    .line 47
    if-gtz v0, :cond_1

    .line 48
    .line 49
    invoke-static {v2, v3, p1, p0}, Lkotlin/time/DurationKt;->convertDurationUnitOverflow(JLkotlin/time/DurationUnit;Lkotlin/time/DurationUnit;)J

    .line 50
    .line 51
    .line 52
    move-result-wide p0

    .line 53
    sget v0, Lkotlin/time/Duration;->B:I

    .line 54
    .line 55
    shl-long/2addr p0, v1

    .line 56
    sget v0, Lkotlin/time/DurationJvmKt;->В:I

    .line 57
    .line 58
    return-wide p0

    .line 59
    :cond_1
    sget-object p0, Lkotlin/time/DurationUnit;->MILLISECONDS:Lkotlin/time/DurationUnit;

    .line 60
    .line 61
    invoke-virtual {p1, p0}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    const-wide/16 v4, 0x1

    .line 66
    .line 67
    const-wide v6, 0x3fffffffffffffffL    # 1.9999999999999998

    .line 68
    .line 69
    .line 70
    .line 71
    .line 72
    if-ltz v0, :cond_f

    .line 73
    .line 74
    invoke-static {v2, v3}, Ljava/lang/Long;->signum(J)I

    .line 75
    .line 76
    .line 77
    move-result p0

    .line 78
    int-to-long v8, p0

    .line 79
    const-wide v10, -0x7fffffffffffffffL    # -4.9E-324

    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    cmp-long p0, v2, v10

    .line 85
    .line 86
    if-gez p0, :cond_2

    .line 87
    .line 88
    move-wide v2, v10

    .line 89
    :cond_2
    invoke-static {v2, v3}, Ljava/lang/Math;->abs(J)J

    .line 90
    .line 91
    .line 92
    move-result-wide v2

    .line 93
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 94
    .line 95
    .line 96
    move-result p0

    .line 97
    const/4 v0, 0x2

    .line 98
    if-eq p0, v0, :cond_7

    .line 99
    .line 100
    const/4 v0, 0x3

    .line 101
    if-eq p0, v0, :cond_6

    .line 102
    .line 103
    const/4 v0, 0x4

    .line 104
    if-eq p0, v0, :cond_5

    .line 105
    .line 106
    const/4 v0, 0x5

    .line 107
    if-eq p0, v0, :cond_4

    .line 108
    .line 109
    const/4 v0, 0x6

    .line 110
    if-ne p0, v0, :cond_3

    .line 111
    .line 112
    const-wide/32 p0, 0x5265c00

    .line 113
    .line 114
    .line 115
    goto :goto_0

    .line 116
    :cond_3
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 117
    .line 118
    new-instance v0, Ljava/lang/StringBuilder;

    .line 119
    .line 120
    const-string v1, "Wrong unit for millisMultiplier: "

    .line 121
    .line 122
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object p1

    .line 132
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object p1

    .line 136
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    throw p0

    .line 140
    :cond_4
    const-wide/32 p0, 0x36ee80

    .line 141
    .line 142
    .line 143
    goto :goto_0

    .line 144
    :cond_5
    const-wide/32 p0, 0xea60

    .line 145
    .line 146
    .line 147
    goto :goto_0

    .line 148
    :cond_6
    const-wide/16 p0, 0x3e8

    .line 149
    .line 150
    goto :goto_0

    .line 151
    :cond_7
    move-wide p0, v4

    .line 152
    :goto_0
    const-wide/16 v10, 0x0

    .line 153
    .line 154
    cmp-long v0, v2, v10

    .line 155
    .line 156
    if-nez v0, :cond_8

    .line 157
    .line 158
    move-wide v6, v10

    .line 159
    goto :goto_1

    .line 160
    :cond_8
    cmp-long v0, v2, v4

    .line 161
    .line 162
    if-nez v0, :cond_a

    .line 163
    .line 164
    cmp-long v0, p0, v6

    .line 165
    .line 166
    if-lez v0, :cond_9

    .line 167
    .line 168
    goto :goto_1

    .line 169
    :cond_9
    move-wide v6, p0

    .line 170
    goto :goto_1

    .line 171
    :cond_a
    cmp-long v0, p0, v4

    .line 172
    .line 173
    if-nez v0, :cond_c

    .line 174
    .line 175
    cmp-long p0, v2, v6

    .line 176
    .line 177
    if-lez p0, :cond_b

    .line 178
    .line 179
    goto :goto_1

    .line 180
    :cond_b
    move-wide v6, v2

    .line 181
    goto :goto_1

    .line 182
    :cond_c
    invoke-static {v2, v3}, Ljava/lang/Long;->numberOfLeadingZeros(J)I

    .line 183
    .line 184
    .line 185
    move-result v0

    .line 186
    rsub-int v0, v0, 0x80

    .line 187
    .line 188
    invoke-static {p0, p1}, Ljava/lang/Long;->numberOfLeadingZeros(J)I

    .line 189
    .line 190
    .line 191
    move-result v10

    .line 192
    sub-int/2addr v0, v10

    .line 193
    const/16 v10, 0x3f

    .line 194
    .line 195
    if-ge v0, v10, :cond_d

    .line 196
    .line 197
    mul-long v6, v2, p0

    .line 198
    .line 199
    goto :goto_1

    .line 200
    :cond_d
    if-le v0, v10, :cond_e

    .line 201
    .line 202
    goto :goto_1

    .line 203
    :cond_e
    mul-long v2, v2, p0

    .line 204
    .line 205
    cmp-long p0, v2, v6

    .line 206
    .line 207
    if-lez p0, :cond_b

    .line 208
    .line 209
    :goto_1
    mul-long v8, v8, v6

    .line 210
    .line 211
    sget p0, Lkotlin/time/Duration;->B:I

    .line 212
    .line 213
    shl-long p0, v8, v1

    .line 214
    .line 215
    add-long/2addr p0, v4

    .line 216
    sget v0, Lkotlin/time/DurationJvmKt;->В:I

    .line 217
    .line 218
    return-wide p0

    .line 219
    :cond_f
    const-string v0, "targetUnit"

    .line 220
    .line 221
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 222
    .line 223
    .line 224
    invoke-virtual {p0}, Lkotlin/time/DurationUnit;->getTimeUnit$kotlin_stdlib()Ljava/util/concurrent/TimeUnit;

    .line 225
    .line 226
    .line 227
    move-result-object p0

    .line 228
    invoke-virtual {p1}, Lkotlin/time/DurationUnit;->getTimeUnit$kotlin_stdlib()Ljava/util/concurrent/TimeUnit;

    .line 229
    .line 230
    .line 231
    move-result-object p1

    .line 232
    invoke-virtual {p0, v2, v3, p1}, Ljava/util/concurrent/TimeUnit;->convert(JLjava/util/concurrent/TimeUnit;)J

    .line 233
    .line 234
    .line 235
    move-result-wide p0

    .line 236
    const-wide v2, -0x3fffffffffffffffL    # -2.0000000000000004

    .line 237
    .line 238
    .line 239
    .line 240
    .line 241
    cmp-long v0, p0, v2

    .line 242
    .line 243
    if-gez v0, :cond_10

    .line 244
    .line 245
    move-wide v6, v2

    .line 246
    goto :goto_2

    .line 247
    :cond_10
    cmp-long v0, p0, v6

    .line 248
    .line 249
    if-lez v0, :cond_11

    .line 250
    .line 251
    goto :goto_2

    .line 252
    :cond_11
    move-wide v6, p0

    .line 253
    :goto_2
    sget p0, Lkotlin/time/Duration;->B:I

    .line 254
    .line 255
    shl-long p0, v6, v1

    .line 256
    .line 257
    add-long/2addr p0, v4

    .line 258
    sget v0, Lkotlin/time/DurationJvmKt;->В:I

    .line 259
    .line 260
    return-wide p0
.end method
