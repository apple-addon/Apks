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
    if-ltz v0, :cond_f

    .line 68
    .line 69
    invoke-static {v2, v3}, Ljava/lang/Long;->signum(J)I

    .line 70
    .line 71
    .line 72
    move-result p0

    .line 73
    int-to-long v6, p0

    .line 74
    const-wide v8, -0x7fffffffffffffffL    # -4.9E-324

    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    cmp-long p0, v2, v8

    .line 80
    .line 81
    if-gez p0, :cond_2

    .line 82
    .line 83
    move-wide v2, v8

    .line 84
    :cond_2
    invoke-static {v2, v3}, Ljava/lang/Math;->abs(J)J

    .line 85
    .line 86
    .line 87
    move-result-wide v2

    .line 88
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 89
    .line 90
    .line 91
    move-result p0

    .line 92
    const/4 v0, 0x2

    .line 93
    if-eq p0, v0, :cond_7

    .line 94
    .line 95
    const/4 v0, 0x3

    .line 96
    if-eq p0, v0, :cond_6

    .line 97
    .line 98
    const/4 v0, 0x4

    .line 99
    if-eq p0, v0, :cond_5

    .line 100
    .line 101
    const/4 v0, 0x5

    .line 102
    if-eq p0, v0, :cond_4

    .line 103
    .line 104
    const/4 v0, 0x6

    .line 105
    if-ne p0, v0, :cond_3

    .line 106
    .line 107
    const-wide/32 p0, 0x5265c00

    .line 108
    .line 109
    .line 110
    goto :goto_0

    .line 111
    :cond_3
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 112
    .line 113
    new-instance v0, Ljava/lang/StringBuilder;

    .line 114
    .line 115
    const-string v1, "Wrong unit for millisMultiplier: "

    .line 116
    .line 117
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 121
    .line 122
    .line 123
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object p1

    .line 131
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    throw p0

    .line 135
    :cond_4
    const-wide/32 p0, 0x36ee80

    .line 136
    .line 137
    .line 138
    goto :goto_0

    .line 139
    :cond_5
    const-wide/32 p0, 0xea60

    .line 140
    .line 141
    .line 142
    goto :goto_0

    .line 143
    :cond_6
    const-wide/16 p0, 0x3e8

    .line 144
    .line 145
    goto :goto_0

    .line 146
    :cond_7
    move-wide p0, v4

    .line 147
    :goto_0
    const-wide/16 v8, 0x0

    .line 148
    .line 149
    cmp-long v0, v2, v8

    .line 150
    .line 151
    if-nez v0, :cond_8

    .line 152
    .line 153
    :goto_1
    move-wide v2, v8

    .line 154
    goto :goto_3

    .line 155
    :cond_8
    const-wide v8, 0x3fffffffffffffffL    # 1.9999999999999998

    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    cmp-long v0, v2, v4

    .line 161
    .line 162
    if-nez v0, :cond_a

    .line 163
    .line 164
    cmp-long v0, p0, v8

    .line 165
    .line 166
    if-lez v0, :cond_9

    .line 167
    .line 168
    goto :goto_2

    .line 169
    :cond_9
    move-wide v2, p0

    .line 170
    goto :goto_3

    .line 171
    :cond_a
    cmp-long v0, p0, v4

    .line 172
    .line 173
    if-nez v0, :cond_b

    .line 174
    .line 175
    cmp-long p0, v2, v8

    .line 176
    .line 177
    if-lez p0, :cond_e

    .line 178
    .line 179
    goto :goto_2

    .line 180
    :cond_b
    invoke-static {v2, v3}, Ljava/lang/Long;->numberOfLeadingZeros(J)I

    .line 181
    .line 182
    .line 183
    move-result v0

    .line 184
    rsub-int v0, v0, 0x80

    .line 185
    .line 186
    invoke-static {p0, p1}, Ljava/lang/Long;->numberOfLeadingZeros(J)I

    .line 187
    .line 188
    .line 189
    move-result v10

    .line 190
    sub-int/2addr v0, v10

    .line 191
    const/16 v10, 0x3f

    .line 192
    .line 193
    if-ge v0, v10, :cond_c

    .line 194
    .line 195
    mul-long v2, v2, p0

    .line 196
    .line 197
    goto :goto_3

    .line 198
    :cond_c
    if-le v0, v10, :cond_d

    .line 199
    .line 200
    goto :goto_2

    .line 201
    :cond_d
    mul-long v2, v2, p0

    .line 202
    .line 203
    cmp-long p0, v2, v8

    .line 204
    .line 205
    if-lez p0, :cond_e

    .line 206
    .line 207
    :goto_2
    goto :goto_1

    .line 208
    :cond_e
    :goto_3
    mul-long v6, v6, v2

    .line 209
    .line 210
    sget p0, Lkotlin/time/Duration;->B:I

    .line 211
    .line 212
    shl-long p0, v6, v1

    .line 213
    .line 214
    add-long/2addr p0, v4

    .line 215
    sget v0, Lkotlin/time/DurationJvmKt;->В:I

    .line 216
    .line 217
    return-wide p0

    .line 218
    :cond_f
    const-string v0, "targetUnit"

    .line 219
    .line 220
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 221
    .line 222
    .line 223
    invoke-virtual {p0}, Lkotlin/time/DurationUnit;->getTimeUnit$kotlin_stdlib()Ljava/util/concurrent/TimeUnit;

    .line 224
    .line 225
    .line 226
    move-result-object p0

    .line 227
    invoke-virtual {p1}, Lkotlin/time/DurationUnit;->getTimeUnit$kotlin_stdlib()Ljava/util/concurrent/TimeUnit;

    .line 228
    .line 229
    .line 230
    move-result-object p1

    .line 231
    invoke-virtual {p0, v2, v3, p1}, Ljava/util/concurrent/TimeUnit;->convert(JLjava/util/concurrent/TimeUnit;)J

    .line 232
    .line 233
    .line 234
    move-result-wide v6

    .line 235
    const-wide v8, -0x3fffffffffffffffL    # -2.0000000000000004

    .line 236
    .line 237
    .line 238
    .line 239
    .line 240
    const-wide v10, 0x3fffffffffffffffL    # 1.9999999999999998

    .line 241
    .line 242
    .line 243
    .line 244
    .line 245
    invoke-static/range {v6 .. v11}, Lkotlin/text/CharsKt;->A(JJJ)J

    .line 246
    .line 247
    .line 248
    move-result-wide p0

    .line 249
    sget v0, Lkotlin/time/Duration;->B:I

    .line 250
    .line 251
    shl-long/2addr p0, v1

    .line 252
    add-long/2addr p0, v4

    .line 253
    sget v0, Lkotlin/time/DurationJvmKt;->В:I

    .line 254
    .line 255
    return-wide p0
.end method
