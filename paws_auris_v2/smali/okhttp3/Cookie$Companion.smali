.class public final Lokhttp3/Cookie$Companion;
.super Ljava/lang/Object;
.source "_"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lokhttp3/Cookie;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation


# direct methods
.method public constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static B(Ljava/lang/String;Ljava/lang/String;)Z
    .locals 2

    .line 1
    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    invoke-static {p0, p1}, Lkotlin/text/StringsKt;->К(Ljava/lang/String;Ljava/lang/String;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    sub-int/2addr v0, p1

    .line 24
    sub-int/2addr v0, v1

    .line 25
    invoke-virtual {p0, v0}, Ljava/lang/String;->charAt(I)C

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    const/16 v0, 0x2e

    .line 30
    .line 31
    if-ne p1, v0, :cond_1

    .line 32
    .line 33
    sget-object p1, Lׅ/rb2;->В:Lkotlin/text/Regex;

    .line 34
    .line 35
    sget-object p1, Lׅ/rb2;->В:Lkotlin/text/Regex;

    .line 36
    .line 37
    invoke-virtual {p1, p0}, Lkotlin/text/Regex;->matches(Ljava/lang/String;)Z

    .line 38
    .line 39
    .line 40
    move-result p0

    .line 41
    if-nez p0, :cond_1

    .line 42
    .line 43
    :goto_0
    return v1

    .line 44
    :cond_1
    const/4 p0, 0x0

    .line 45
    return p0
.end method

.method public static final synthetic access$domainMatch(Lokhttp3/Cookie$Companion;Ljava/lang/String;Ljava/lang/String;)Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-static {p1, p2}, Lokhttp3/Cookie$Companion;->B(Ljava/lang/String;Ljava/lang/String;)Z

    .line 5
    .line 6
    .line 7
    move-result p0

    .line 8
    return p0
.end method

.method public static final access$pathMatch(Lokhttp3/Cookie$Companion;Lokhttp3/HttpUrl;Ljava/lang/String;)Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Lokhttp3/HttpUrl;->encodedPath()Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    invoke-static {p0, p2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    invoke-static {p0, p2}, Lkotlin/text/StringsKt;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-eqz p1, :cond_2

    .line 20
    .line 21
    const-string p1, "/"

    .line 22
    .line 23
    invoke-static {p2, p1}, Lkotlin/text/StringsKt;->К(Ljava/lang/String;Ljava/lang/String;)Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-eqz p1, :cond_1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    invoke-virtual {p0, p1}, Ljava/lang/String;->charAt(I)C

    .line 35
    .line 36
    .line 37
    move-result p0

    .line 38
    const/16 p1, 0x2f

    .line 39
    .line 40
    if-ne p0, p1, :cond_2

    .line 41
    .line 42
    :goto_0
    const/4 p0, 0x1

    .line 43
    return p0

    .line 44
    :cond_2
    const/4 p0, 0x0

    .line 45
    return p0
.end method

.method public static А(ILjava/lang/String;)J
    .locals 13

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p1, v0, p0, v0}, Lokhttp3/Cookie$Companion;->В(Ljava/lang/String;IIZ)I

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    invoke-static {}, Lokhttp3/Cookie;->access$getTIME_PATTERN$cp()Ljava/util/regex/Pattern;

    .line 7
    .line 8
    .line 9
    move-result-object v2

    .line 10
    invoke-virtual {v2, p1}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    const/4 v3, -0x1

    .line 15
    const/4 v4, -0x1

    .line 16
    const/4 v5, -0x1

    .line 17
    const/4 v6, -0x1

    .line 18
    const/4 v7, -0x1

    .line 19
    const/4 v8, -0x1

    .line 20
    const/4 v9, -0x1

    .line 21
    :goto_0
    const/4 v10, 0x2

    .line 22
    const/4 v11, 0x1

    .line 23
    if-ge v1, p0, :cond_4

    .line 24
    .line 25
    add-int/lit8 v12, v1, 0x1

    .line 26
    .line 27
    invoke-static {p1, v12, p0, v11}, Lokhttp3/Cookie$Companion;->В(Ljava/lang/String;IIZ)I

    .line 28
    .line 29
    .line 30
    move-result v12

    .line 31
    invoke-virtual {v2, v1, v12}, Ljava/util/regex/Matcher;->region(II)Ljava/util/regex/Matcher;

    .line 32
    .line 33
    .line 34
    if-ne v5, v3, :cond_0

    .line 35
    .line 36
    invoke-static {}, Lokhttp3/Cookie;->access$getTIME_PATTERN$cp()Ljava/util/regex/Pattern;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-virtual {v2, v1}, Ljava/util/regex/Matcher;->usePattern(Ljava/util/regex/Pattern;)Ljava/util/regex/Matcher;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-virtual {v1}, Ljava/util/regex/Matcher;->matches()Z

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    if-eqz v1, :cond_0

    .line 49
    .line 50
    invoke-virtual {v2, v11}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 55
    .line 56
    .line 57
    move-result v5

    .line 58
    invoke-virtual {v2, v10}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 63
    .line 64
    .line 65
    move-result v8

    .line 66
    const/4 v1, 0x3

    .line 67
    invoke-virtual {v2, v1}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 72
    .line 73
    .line 74
    move-result v9

    .line 75
    goto :goto_1

    .line 76
    :cond_0
    if-ne v6, v3, :cond_1

    .line 77
    .line 78
    invoke-static {}, Lokhttp3/Cookie;->access$getDAY_OF_MONTH_PATTERN$cp()Ljava/util/regex/Pattern;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    invoke-virtual {v2, v1}, Ljava/util/regex/Matcher;->usePattern(Ljava/util/regex/Pattern;)Ljava/util/regex/Matcher;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    invoke-virtual {v1}, Ljava/util/regex/Matcher;->matches()Z

    .line 87
    .line 88
    .line 89
    move-result v1

    .line 90
    if-eqz v1, :cond_1

    .line 91
    .line 92
    invoke-virtual {v2, v11}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 97
    .line 98
    .line 99
    move-result v6

    .line 100
    goto :goto_1

    .line 101
    :cond_1
    if-ne v7, v3, :cond_2

    .line 102
    .line 103
    invoke-static {}, Lokhttp3/Cookie;->access$getMONTH_PATTERN$cp()Ljava/util/regex/Pattern;

    .line 104
    .line 105
    .line 106
    move-result-object v1

    .line 107
    invoke-virtual {v2, v1}, Ljava/util/regex/Matcher;->usePattern(Ljava/util/regex/Pattern;)Ljava/util/regex/Matcher;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    invoke-virtual {v1}, Ljava/util/regex/Matcher;->matches()Z

    .line 112
    .line 113
    .line 114
    move-result v1

    .line 115
    if-eqz v1, :cond_2

    .line 116
    .line 117
    invoke-virtual {v2, v11}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    sget-object v7, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 122
    .line 123
    invoke-virtual {v1, v7}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v1

    .line 127
    invoke-static {}, Lokhttp3/Cookie;->access$getMONTH_PATTERN$cp()Ljava/util/regex/Pattern;

    .line 128
    .line 129
    .line 130
    move-result-object v7

    .line 131
    invoke-virtual {v7}, Ljava/util/regex/Pattern;->pattern()Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v7

    .line 135
    const/4 v10, 0x6

    .line 136
    invoke-static {v7, v1, v0, v10}, Lkotlin/text/StringsKt;->р(Ljava/lang/CharSequence;Ljava/lang/String;II)I

    .line 137
    .line 138
    .line 139
    move-result v1

    .line 140
    div-int/lit8 v7, v1, 0x4

    .line 141
    .line 142
    goto :goto_1

    .line 143
    :cond_2
    if-ne v4, v3, :cond_3

    .line 144
    .line 145
    invoke-static {}, Lokhttp3/Cookie;->access$getYEAR_PATTERN$cp()Ljava/util/regex/Pattern;

    .line 146
    .line 147
    .line 148
    move-result-object v1

    .line 149
    invoke-virtual {v2, v1}, Ljava/util/regex/Matcher;->usePattern(Ljava/util/regex/Pattern;)Ljava/util/regex/Matcher;

    .line 150
    .line 151
    .line 152
    move-result-object v1

    .line 153
    invoke-virtual {v1}, Ljava/util/regex/Matcher;->matches()Z

    .line 154
    .line 155
    .line 156
    move-result v1

    .line 157
    if-eqz v1, :cond_3

    .line 158
    .line 159
    invoke-virtual {v2, v11}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v1

    .line 163
    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 164
    .line 165
    .line 166
    move-result v4

    .line 167
    :cond_3
    :goto_1
    add-int/lit8 v12, v12, 0x1

    .line 168
    .line 169
    invoke-static {p1, v12, p0, v0}, Lokhttp3/Cookie$Companion;->В(Ljava/lang/String;IIZ)I

    .line 170
    .line 171
    .line 172
    move-result v1

    .line 173
    goto/16 :goto_0

    .line 174
    .line 175
    :cond_4
    const/16 p0, 0x46

    .line 176
    .line 177
    if-gt p0, v4, :cond_5

    .line 178
    .line 179
    const/16 p1, 0x64

    .line 180
    .line 181
    if-ge v4, p1, :cond_5

    .line 182
    .line 183
    add-int/lit16 v4, v4, 0x76c

    .line 184
    .line 185
    :cond_5
    if-ltz v4, :cond_6

    .line 186
    .line 187
    if-ge v4, p0, :cond_6

    .line 188
    .line 189
    add-int/lit16 v4, v4, 0x7d0

    .line 190
    .line 191
    :cond_6
    const/16 p0, 0x641

    .line 192
    .line 193
    const-string p1, "Failed requirement."

    .line 194
    .line 195
    if-lt v4, p0, :cond_c

    .line 196
    .line 197
    if-eq v7, v3, :cond_b

    .line 198
    .line 199
    if-gt v11, v6, :cond_a

    .line 200
    .line 201
    const/16 p0, 0x20

    .line 202
    .line 203
    if-ge v6, p0, :cond_a

    .line 204
    .line 205
    if-ltz v5, :cond_9

    .line 206
    .line 207
    const/16 p0, 0x18

    .line 208
    .line 209
    if-ge v5, p0, :cond_9

    .line 210
    .line 211
    if-ltz v8, :cond_8

    .line 212
    .line 213
    const/16 p0, 0x3c

    .line 214
    .line 215
    if-ge v8, p0, :cond_8

    .line 216
    .line 217
    if-ltz v9, :cond_7

    .line 218
    .line 219
    if-ge v9, p0, :cond_7

    .line 220
    .line 221
    new-instance p0, Ljava/util/GregorianCalendar;

    .line 222
    .line 223
    sget-object p1, Lׅ/vb2;->В:Ljava/util/TimeZone;

    .line 224
    .line 225
    invoke-direct {p0, p1}, Ljava/util/GregorianCalendar;-><init>(Ljava/util/TimeZone;)V

    .line 226
    .line 227
    .line 228
    invoke-virtual {p0, v0}, Ljava/util/Calendar;->setLenient(Z)V

    .line 229
    .line 230
    .line 231
    invoke-virtual {p0, v11, v4}, Ljava/util/Calendar;->set(II)V

    .line 232
    .line 233
    .line 234
    sub-int/2addr v7, v11

    .line 235
    invoke-virtual {p0, v10, v7}, Ljava/util/Calendar;->set(II)V

    .line 236
    .line 237
    .line 238
    const/4 p1, 0x5

    .line 239
    invoke-virtual {p0, p1, v6}, Ljava/util/Calendar;->set(II)V

    .line 240
    .line 241
    .line 242
    const/16 p1, 0xb

    .line 243
    .line 244
    invoke-virtual {p0, p1, v5}, Ljava/util/Calendar;->set(II)V

    .line 245
    .line 246
    .line 247
    const/16 p1, 0xc

    .line 248
    .line 249
    invoke-virtual {p0, p1, v8}, Ljava/util/Calendar;->set(II)V

    .line 250
    .line 251
    .line 252
    const/16 p1, 0xd

    .line 253
    .line 254
    invoke-virtual {p0, p1, v9}, Ljava/util/Calendar;->set(II)V

    .line 255
    .line 256
    .line 257
    const/16 p1, 0xe

    .line 258
    .line 259
    invoke-virtual {p0, p1, v0}, Ljava/util/Calendar;->set(II)V

    .line 260
    .line 261
    .line 262
    invoke-virtual {p0}, Ljava/util/Calendar;->getTimeInMillis()J

    .line 263
    .line 264
    .line 265
    move-result-wide p0

    .line 266
    return-wide p0

    .line 267
    :cond_7
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 268
    .line 269
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 270
    .line 271
    .line 272
    throw p0

    .line 273
    :cond_8
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 274
    .line 275
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 276
    .line 277
    .line 278
    throw p0

    .line 279
    :cond_9
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 280
    .line 281
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 282
    .line 283
    .line 284
    throw p0

    .line 285
    :cond_a
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 286
    .line 287
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 288
    .line 289
    .line 290
    throw p0

    .line 291
    :cond_b
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 292
    .line 293
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 294
    .line 295
    .line 296
    throw p0

    .line 297
    :cond_c
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 298
    .line 299
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 300
    .line 301
    .line 302
    throw p0
.end method

.method public static В(Ljava/lang/String;IIZ)I
    .locals 4

    .line 1
    :goto_0
    if-ge p1, p2, :cond_7

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Ljava/lang/String;->charAt(I)C

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x20

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    if-ge v0, v1, :cond_0

    .line 11
    .line 12
    const/16 v1, 0x9

    .line 13
    .line 14
    if-ne v0, v1, :cond_5

    .line 15
    .line 16
    :cond_0
    const/16 v1, 0x7f

    .line 17
    .line 18
    if-ge v0, v1, :cond_5

    .line 19
    .line 20
    const/16 v1, 0x30

    .line 21
    .line 22
    const/16 v3, 0x3a

    .line 23
    .line 24
    if-gt v1, v0, :cond_1

    .line 25
    .line 26
    if-ge v0, v3, :cond_1

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_1
    const/16 v1, 0x61

    .line 30
    .line 31
    if-gt v1, v0, :cond_2

    .line 32
    .line 33
    const/16 v1, 0x7b

    .line 34
    .line 35
    if-ge v0, v1, :cond_2

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_2
    const/16 v1, 0x41

    .line 39
    .line 40
    if-gt v1, v0, :cond_3

    .line 41
    .line 42
    const/16 v1, 0x5b

    .line 43
    .line 44
    if-ge v0, v1, :cond_3

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_3
    if-ne v0, v3, :cond_4

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_4
    const/4 v0, 0x0

    .line 51
    goto :goto_2

    .line 52
    :cond_5
    :goto_1
    const/4 v0, 0x1

    .line 53
    :goto_2
    xor-int/lit8 v1, p3, 0x1

    .line 54
    .line 55
    if-ne v0, v1, :cond_6

    .line 56
    .line 57
    return p1

    .line 58
    :cond_6
    add-int/lit8 p1, p1, 0x1

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_7
    return p2
.end method


# virtual methods
.method public final parse(Lokhttp3/HttpUrl;Ljava/lang/String;)Lokhttp3/Cookie;
    .locals 2

    .line 1
    const-string v0, "url"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "setCookie"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 12
    .line 13
    .line 14
    move-result-wide v0

    .line 15
    invoke-virtual {p0, v0, v1, p1, p2}, Lokhttp3/Cookie$Companion;->parse$okhttp(JLokhttp3/HttpUrl;Ljava/lang/String;)Lokhttp3/Cookie;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

.method public final parse$okhttp(JLokhttp3/HttpUrl;Ljava/lang/String;)Lokhttp3/Cookie;
    .locals 34

    .line 1
    move-object/from16 v1, p4

    .line 2
    .line 3
    const-string v0, "url"

    .line 4
    .line 5
    move-object/from16 v2, p3

    .line 6
    .line 7
    invoke-static {v2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const-string v0, "setCookie"

    .line 11
    .line 12
    invoke-static {v1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    const/16 v3, 0x3b

    .line 16
    .line 17
    const/4 v4, 0x0

    .line 18
    const/4 v5, 0x6

    .line 19
    invoke-static {v1, v3, v4, v4, v5}, Lׅ/tb2;->X(Ljava/lang/String;CIII)I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    const/4 v6, 0x2

    .line 24
    const/16 v7, 0x3d

    .line 25
    .line 26
    invoke-static {v1, v7, v4, v0, v6}, Lׅ/tb2;->X(Ljava/lang/String;CIII)I

    .line 27
    .line 28
    .line 29
    move-result v6

    .line 30
    if-ne v6, v0, :cond_0

    .line 31
    .line 32
    :goto_0
    const/16 v18, 0x0

    .line 33
    .line 34
    goto/16 :goto_7

    .line 35
    .line 36
    :cond_0
    invoke-static {v1, v4, v6}, Lׅ/tb2;->у(Ljava/lang/String;II)I

    .line 37
    .line 38
    .line 39
    move-result v9

    .line 40
    invoke-static {v1, v9, v6}, Lׅ/tb2;->К(Ljava/lang/String;II)I

    .line 41
    .line 42
    .line 43
    move-result v10

    .line 44
    invoke-virtual {v1, v9, v10}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v12

    .line 48
    invoke-virtual {v12}, Ljava/lang/String;->length()I

    .line 49
    .line 50
    .line 51
    move-result v9

    .line 52
    if-nez v9, :cond_1

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_1
    invoke-static {v12}, Lׅ/tb2;->y(Ljava/lang/String;)I

    .line 56
    .line 57
    .line 58
    move-result v9

    .line 59
    const/4 v10, -0x1

    .line 60
    if-eq v9, v10, :cond_2

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_2
    const/4 v9, 0x1

    .line 64
    add-int/2addr v6, v9

    .line 65
    invoke-static {v1, v6, v0}, Lׅ/tb2;->у(Ljava/lang/String;II)I

    .line 66
    .line 67
    .line 68
    move-result v6

    .line 69
    invoke-static {v1, v6, v0}, Lׅ/tb2;->К(Ljava/lang/String;II)I

    .line 70
    .line 71
    .line 72
    move-result v11

    .line 73
    invoke-virtual {v1, v6, v11}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v13

    .line 77
    invoke-static {v13}, Lׅ/tb2;->y(Ljava/lang/String;)I

    .line 78
    .line 79
    .line 80
    move-result v6

    .line 81
    if-eq v6, v10, :cond_3

    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_3
    add-int/2addr v0, v9

    .line 85
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 86
    .line 87
    .line 88
    move-result v6

    .line 89
    const-wide v14, 0xe677d21fdbffL

    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    move-wide/from16 v24, v14

    .line 95
    .line 96
    const/4 v8, 0x0

    .line 97
    const/4 v9, 0x0

    .line 98
    const-wide/16 v16, -0x1

    .line 99
    .line 100
    const/16 v18, 0x0

    .line 101
    .line 102
    const/16 v20, 0x0

    .line 103
    .line 104
    const/16 v21, 0x1

    .line 105
    .line 106
    const/16 v22, 0x0

    .line 107
    .line 108
    const/16 v23, 0x0

    .line 109
    .line 110
    const/16 v26, 0x0

    .line 111
    .line 112
    :goto_1
    const-wide v27, 0x7fffffffffffffffL

    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    const-wide/high16 v29, -0x8000000000000000L

    .line 118
    .line 119
    if-ge v0, v6, :cond_11

    .line 120
    .line 121
    const-wide/16 v31, -0x1

    .line 122
    .line 123
    invoke-static {v1, v3, v0, v6}, Lׅ/tb2;->Х(Ljava/lang/String;CII)I

    .line 124
    .line 125
    .line 126
    move-result v10

    .line 127
    invoke-static {v1, v7, v0, v10}, Lׅ/tb2;->Х(Ljava/lang/String;CII)I

    .line 128
    .line 129
    .line 130
    move-result v11

    .line 131
    invoke-static {v1, v0, v11}, Lׅ/tb2;->у(Ljava/lang/String;II)I

    .line 132
    .line 133
    .line 134
    move-result v0

    .line 135
    invoke-static {v1, v0, v11}, Lׅ/tb2;->К(Ljava/lang/String;II)I

    .line 136
    .line 137
    .line 138
    move-result v3

    .line 139
    invoke-virtual {v1, v0, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    if-ge v11, v10, :cond_4

    .line 144
    .line 145
    add-int/lit8 v11, v11, 0x1

    .line 146
    .line 147
    invoke-static {v1, v11, v10}, Lׅ/tb2;->у(Ljava/lang/String;II)I

    .line 148
    .line 149
    .line 150
    move-result v3

    .line 151
    invoke-static {v1, v3, v10}, Lׅ/tb2;->К(Ljava/lang/String;II)I

    .line 152
    .line 153
    .line 154
    move-result v11

    .line 155
    invoke-virtual {v1, v3, v11}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object v3

    .line 159
    goto :goto_2

    .line 160
    :cond_4
    const-string v3, ""

    .line 161
    .line 162
    :goto_2
    const-string v11, "expires"

    .line 163
    .line 164
    invoke-static {v0, v11}, Lkotlin/text/StringsKt;->K(Ljava/lang/String;Ljava/lang/String;)Z

    .line 165
    .line 166
    .line 167
    move-result v11

    .line 168
    if-eqz v11, :cond_6

    .line 169
    .line 170
    :try_start_0
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 171
    .line 172
    .line 173
    move-result v0

    .line 174
    invoke-static {v0, v3}, Lokhttp3/Cookie$Companion;->А(ILjava/lang/String;)J

    .line 175
    .line 176
    .line 177
    move-result-wide v24
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_1

    .line 178
    :cond_5
    :goto_3
    const/16 v22, 0x1

    .line 179
    .line 180
    goto/16 :goto_4

    .line 181
    .line 182
    :cond_6
    const-string v11, "max-age"

    .line 183
    .line 184
    invoke-static {v0, v11}, Lkotlin/text/StringsKt;->K(Ljava/lang/String;Ljava/lang/String;)Z

    .line 185
    .line 186
    .line 187
    move-result v11

    .line 188
    if-eqz v11, :cond_9

    .line 189
    .line 190
    :try_start_1
    invoke-static {v3}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 191
    .line 192
    .line 193
    move-result-wide v16
    :try_end_1
    .catch Ljava/lang/NumberFormatException; {:try_start_1 .. :try_end_1} :catch_0

    .line 194
    const-wide/16 v27, 0x0

    .line 195
    .line 196
    cmp-long v0, v16, v27

    .line 197
    .line 198
    if-gtz v0, :cond_5

    .line 199
    .line 200
    move-wide/from16 v16, v29

    .line 201
    .line 202
    goto :goto_3

    .line 203
    :catch_0
    move-exception v0

    .line 204
    :try_start_2
    new-instance v11, Lkotlin/text/Regex;

    .line 205
    .line 206
    const-string v33, "-?\\d+"

    .line 207
    .line 208
    invoke-static/range {v33 .. v33}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 209
    .line 210
    .line 211
    move-result-object v7

    .line 212
    invoke-direct {v11, v7}, Lkotlin/text/Regex;-><init>(Ljava/util/regex/Pattern;)V

    .line 213
    .line 214
    .line 215
    invoke-virtual {v11, v3}, Lkotlin/text/Regex;->matches(Ljava/lang/String;)Z

    .line 216
    .line 217
    .line 218
    move-result v7

    .line 219
    if-eqz v7, :cond_8

    .line 220
    .line 221
    const-string v0, "-"

    .line 222
    .line 223
    invoke-static {v3, v0}, Lkotlin/text/StringsKt;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 224
    .line 225
    .line 226
    move-result v0

    .line 227
    if-eqz v0, :cond_7

    .line 228
    .line 229
    move-wide/from16 v27, v29

    .line 230
    .line 231
    :cond_7
    move-wide/from16 v16, v27

    .line 232
    .line 233
    goto :goto_3

    .line 234
    :cond_8
    throw v0
    :try_end_2
    .catch Ljava/lang/NumberFormatException; {:try_start_2 .. :try_end_2} :catch_1

    .line 235
    :cond_9
    const-string v7, "domain"

    .line 236
    .line 237
    invoke-static {v0, v7}, Lkotlin/text/StringsKt;->K(Ljava/lang/String;Ljava/lang/String;)Z

    .line 238
    .line 239
    .line 240
    move-result v7

    .line 241
    if-eqz v7, :cond_c

    .line 242
    .line 243
    :try_start_3
    const-string v0, "."

    .line 244
    .line 245
    invoke-static {v3, v0}, Lkotlin/text/StringsKt;->К(Ljava/lang/String;Ljava/lang/String;)Z

    .line 246
    .line 247
    .line 248
    move-result v7

    .line 249
    if-nez v7, :cond_b

    .line 250
    .line 251
    invoke-static {v3, v0}, Lkotlin/text/StringsKt;->С(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 252
    .line 253
    .line 254
    move-result-object v0

    .line 255
    invoke-static {v0}, Lׅ/rb2;->B(Ljava/lang/String;)Ljava/lang/String;

    .line 256
    .line 257
    .line 258
    move-result-object v0

    .line 259
    if-eqz v0, :cond_a

    .line 260
    .line 261
    move-object v8, v0

    .line 262
    const/16 v21, 0x0

    .line 263
    .line 264
    goto :goto_4

    .line 265
    :cond_a
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 266
    .line 267
    invoke-direct {v0}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 268
    .line 269
    .line 270
    throw v0

    .line 271
    :cond_b
    const-string v0, "Failed requirement."

    .line 272
    .line 273
    new-instance v3, Ljava/lang/IllegalArgumentException;

    .line 274
    .line 275
    invoke-direct {v3, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 276
    .line 277
    .line 278
    throw v3
    :try_end_3
    .catch Ljava/lang/IllegalArgumentException; {:try_start_3 .. :try_end_3} :catch_1

    .line 279
    :cond_c
    const-string v7, "path"

    .line 280
    .line 281
    invoke-static {v0, v7}, Lkotlin/text/StringsKt;->K(Ljava/lang/String;Ljava/lang/String;)Z

    .line 282
    .line 283
    .line 284
    move-result v7

    .line 285
    if-eqz v7, :cond_d

    .line 286
    .line 287
    move-object v9, v3

    .line 288
    goto :goto_4

    .line 289
    :cond_d
    const-string v7, "secure"

    .line 290
    .line 291
    invoke-static {v0, v7}, Lkotlin/text/StringsKt;->K(Ljava/lang/String;Ljava/lang/String;)Z

    .line 292
    .line 293
    .line 294
    move-result v7

    .line 295
    if-eqz v7, :cond_e

    .line 296
    .line 297
    const/16 v26, 0x1

    .line 298
    .line 299
    goto :goto_4

    .line 300
    :cond_e
    const-string v7, "httponly"

    .line 301
    .line 302
    invoke-static {v0, v7}, Lkotlin/text/StringsKt;->K(Ljava/lang/String;Ljava/lang/String;)Z

    .line 303
    .line 304
    .line 305
    move-result v7

    .line 306
    if-eqz v7, :cond_f

    .line 307
    .line 308
    const/16 v20, 0x1

    .line 309
    .line 310
    goto :goto_4

    .line 311
    :cond_f
    const-string v7, "samesite"

    .line 312
    .line 313
    invoke-static {v0, v7}, Lkotlin/text/StringsKt;->K(Ljava/lang/String;Ljava/lang/String;)Z

    .line 314
    .line 315
    .line 316
    move-result v0

    .line 317
    if-eqz v0, :cond_10

    .line 318
    .line 319
    move-object/from16 v23, v3

    .line 320
    .line 321
    :catch_1
    :cond_10
    :goto_4
    add-int/lit8 v0, v10, 0x1

    .line 322
    .line 323
    const/16 v3, 0x3b

    .line 324
    .line 325
    const/16 v7, 0x3d

    .line 326
    .line 327
    goto/16 :goto_1

    .line 328
    .line 329
    :cond_11
    const-wide/16 v31, -0x1

    .line 330
    .line 331
    cmp-long v0, v16, v29

    .line 332
    .line 333
    if-nez v0, :cond_12

    .line 334
    .line 335
    move-wide/from16 v14, v29

    .line 336
    .line 337
    goto :goto_5

    .line 338
    :cond_12
    cmp-long v0, v16, v31

    .line 339
    .line 340
    if-eqz v0, :cond_15

    .line 341
    .line 342
    const-wide v0, 0x20c49ba5e353f7L

    .line 343
    .line 344
    .line 345
    .line 346
    .line 347
    cmp-long v3, v16, v0

    .line 348
    .line 349
    if-gtz v3, :cond_13

    .line 350
    .line 351
    const/16 v0, 0x3e8

    .line 352
    .line 353
    int-to-long v0, v0

    .line 354
    mul-long v27, v16, v0

    .line 355
    .line 356
    :cond_13
    add-long v27, p1, v27

    .line 357
    .line 358
    cmp-long v0, v27, p1

    .line 359
    .line 360
    if-ltz v0, :cond_16

    .line 361
    .line 362
    cmp-long v0, v27, v14

    .line 363
    .line 364
    if-lez v0, :cond_14

    .line 365
    .line 366
    goto :goto_5

    .line 367
    :cond_14
    move-wide/from16 v14, v27

    .line 368
    .line 369
    goto :goto_5

    .line 370
    :cond_15
    move-wide/from16 v14, v24

    .line 371
    .line 372
    :cond_16
    :goto_5
    invoke-virtual {v2}, Lokhttp3/HttpUrl;->host()Ljava/lang/String;

    .line 373
    .line 374
    .line 375
    move-result-object v0

    .line 376
    if-nez v8, :cond_17

    .line 377
    .line 378
    move-object v8, v0

    .line 379
    goto :goto_6

    .line 380
    :cond_17
    invoke-static {v0, v8}, Lokhttp3/Cookie$Companion;->B(Ljava/lang/String;Ljava/lang/String;)Z

    .line 381
    .line 382
    .line 383
    move-result v1

    .line 384
    if-nez v1, :cond_18

    .line 385
    .line 386
    goto :goto_7

    .line 387
    :cond_18
    :goto_6
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 388
    .line 389
    .line 390
    move-result v0

    .line 391
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 392
    .line 393
    .line 394
    move-result v1

    .line 395
    if-eq v0, v1, :cond_19

    .line 396
    .line 397
    sget-object v0, Lׅ/w81;->A:Lׅ/w81;

    .line 398
    .line 399
    invoke-virtual {v0, v8}, Lׅ/w81;->В(Ljava/lang/String;)Ljava/lang/String;

    .line 400
    .line 401
    .line 402
    move-result-object v0

    .line 403
    if-nez v0, :cond_19

    .line 404
    .line 405
    :goto_7
    return-object v18

    .line 406
    :cond_19
    const-string v0, "/"

    .line 407
    .line 408
    if-eqz v9, :cond_1b

    .line 409
    .line 410
    invoke-static {v9, v0}, Lkotlin/text/StringsKt;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 411
    .line 412
    .line 413
    move-result v1

    .line 414
    if-nez v1, :cond_1a

    .line 415
    .line 416
    goto :goto_9

    .line 417
    :cond_1a
    :goto_8
    move-object/from16 v17, v9

    .line 418
    .line 419
    goto :goto_a

    .line 420
    :cond_1b
    :goto_9
    invoke-virtual {v2}, Lokhttp3/HttpUrl;->encodedPath()Ljava/lang/String;

    .line 421
    .line 422
    .line 423
    move-result-object v1

    .line 424
    const/16 v2, 0x2f

    .line 425
    .line 426
    invoke-static {v1, v2, v4, v5}, Lkotlin/text/StringsKt;->О(Ljava/lang/CharSequence;CII)I

    .line 427
    .line 428
    .line 429
    move-result v2

    .line 430
    if-eqz v2, :cond_1c

    .line 431
    .line 432
    invoke-virtual {v1, v4, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 433
    .line 434
    .line 435
    move-result-object v0

    .line 436
    :cond_1c
    move-object v9, v0

    .line 437
    goto :goto_8

    .line 438
    :goto_a
    new-instance v11, Lokhttp3/Cookie;

    .line 439
    .line 440
    move/from16 v19, v20

    .line 441
    .line 442
    move/from16 v20, v22

    .line 443
    .line 444
    move-object/from16 v22, v23

    .line 445
    .line 446
    const/16 v23, 0x0

    .line 447
    .line 448
    move-object/from16 v16, v8

    .line 449
    .line 450
    move/from16 v18, v26

    .line 451
    .line 452
    invoke-direct/range {v11 .. v23}, Lokhttp3/Cookie;-><init>(Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;ZZZZLjava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 453
    .line 454
    .line 455
    return-object v11
.end method

.method public final parseAll(Lokhttp3/HttpUrl;Lokhttp3/Headers;)Ljava/util/List;
    .locals 5

    .line 1
    const-string v0, "url"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "headers"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "Set-Cookie"

    .line 12
    .line 13
    invoke-virtual {p2, v0}, Lokhttp3/Headers;->values(Ljava/lang/String;)Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    const/4 v1, 0x0

    .line 22
    const/4 v2, 0x0

    .line 23
    move-object v3, v1

    .line 24
    :goto_0
    if-ge v2, v0, :cond_2

    .line 25
    .line 26
    invoke-interface {p2, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    check-cast v4, Ljava/lang/String;

    .line 31
    .line 32
    invoke-virtual {p0, p1, v4}, Lokhttp3/Cookie$Companion;->parse(Lokhttp3/HttpUrl;Ljava/lang/String;)Lokhttp3/Cookie;

    .line 33
    .line 34
    .line 35
    move-result-object v4

    .line 36
    if-nez v4, :cond_0

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_0
    if-nez v3, :cond_1

    .line 40
    .line 41
    new-instance v3, Ljava/util/ArrayList;

    .line 42
    .line 43
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 44
    .line 45
    .line 46
    :cond_1
    invoke-interface {v3, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_2
    if-eqz v3, :cond_3

    .line 53
    .line 54
    invoke-static {v3}, Lj$/util/DesugarCollections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    :cond_3
    if-nez v1, :cond_4

    .line 59
    .line 60
    sget-object p1, Lkotlin/collections/EmptyList;->INSTANCE:Lkotlin/collections/EmptyList;

    .line 61
    .line 62
    return-object p1

    .line 63
    :cond_4
    return-object v1
.end method
