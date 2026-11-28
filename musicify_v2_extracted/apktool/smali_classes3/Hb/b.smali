.class public final LHb/b;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Ljava/lang/String;Ljava/lang/String;ILgi/c;)Ljava/lang/Object;
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ltb/g;
        }
    .end annotation

    .line 1
    instance-of v0, p3, LHb/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, LHb/a;

    .line 7
    .line 8
    iget v1, v0, LHb/a;->c:I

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
    iput v1, v0, LHb/a;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LHb/a;

    .line 21
    .line 22
    invoke-direct {v0, p3}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, LHb/a;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LHb/a;->c:I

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
    iget-object p0, v0, LHb/a;->a:Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$Companion;

    .line 37
    .line 38
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto/16 :goto_3

    .line 42
    .line 43
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 44
    .line 45
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 46
    .line 47
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    throw p0

    .line 51
    :cond_2
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    sget-object p3, Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus;->Companion:Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$Companion;

    .line 55
    .line 56
    new-instance v2, Ltb/c$a;

    .line 57
    .line 58
    invoke-direct {v2}, Ltb/c$a;-><init>()V

    .line 59
    .line 60
    .line 61
    sget-object v4, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->POST:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 62
    .line 63
    invoke-virtual {v2, v4}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 64
    .line 65
    .line 66
    const-string v4, "authenticateAccount"

    .line 67
    .line 68
    iput-object v4, v2, Ltb/c$a;->a:Ljava/lang/String;

    .line 69
    .line 70
    const-string v4, "Content-Type"

    .line 71
    .line 72
    const-string v5, "application/x-apple-plist"

    .line 73
    .line 74
    invoke-virtual {v2, v4, v5}, Ltb/c$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    const-string v4, "Accept"

    .line 78
    .line 79
    const-string v5, "*/*"

    .line 80
    .line 81
    invoke-virtual {v2, v4, v5}, Ltb/c$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    invoke-static {p2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object p2

    .line 88
    new-instance v4, Lkotlin/Pair;

    .line 89
    .line 90
    const-string v5, "attempt"

    .line 91
    .line 92
    invoke-direct {v4, v5, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 93
    .line 94
    .line 95
    new-instance v5, Lkotlin/Pair;

    .line 96
    .line 97
    const-string p2, "password"

    .line 98
    .line 99
    invoke-direct {v5, p2, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 100
    .line 101
    .line 102
    new-instance v6, Lkotlin/Pair;

    .line 103
    .line 104
    const-string p1, "appleId"

    .line 105
    .line 106
    invoke-direct {v6, p1, p0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 107
    .line 108
    .line 109
    new-instance v7, Lkotlin/Pair;

    .line 110
    .line 111
    const-string p0, "rmp"

    .line 112
    .line 113
    const-string p1, "0"

    .line 114
    .line 115
    invoke-direct {v7, p0, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 116
    .line 117
    .line 118
    new-instance v8, Lkotlin/Pair;

    .line 119
    .line 120
    const-string p0, "createSession"

    .line 121
    .line 122
    const-string p1, "true"

    .line 123
    .line 124
    invoke-direct {v8, p0, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 125
    .line 126
    .line 127
    new-instance v9, Lkotlin/Pair;

    .line 128
    .line 129
    const-string p0, "why"

    .line 130
    .line 131
    const-string p1, "signIn"

    .line 132
    .line 133
    invoke-direct {v9, p0, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 134
    .line 135
    .line 136
    invoke-static {}, Lla/f0;->z()LP8/a;

    .line 137
    .line 138
    .line 139
    move-result-object p0

    .line 140
    invoke-virtual {p0}, LP8/a;->a()Lcom/apple/android/music/foothill/impl/d;

    .line 141
    .line 142
    .line 143
    move-result-object p0

    .line 144
    invoke-virtual {p0}, Lcom/apple/android/music/foothill/impl/d;->a()Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object p0

    .line 148
    new-instance v10, Lkotlin/Pair;

    .line 149
    .line 150
    const-string p1, "guid"

    .line 151
    .line 152
    invoke-direct {v10, p1, p0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 153
    .line 154
    .line 155
    filled-new-array/range {v4 .. v10}, [Lkotlin/Pair;

    .line 156
    .line 157
    .line 158
    move-result-object p0

    .line 159
    invoke-static {p0}, Lbi/H;->t([Lkotlin/Pair;)Ljava/util/LinkedHashMap;

    .line 160
    .line 161
    .line 162
    move-result-object p0

    .line 163
    new-instance p1, Ljava/util/LinkedHashMap;

    .line 164
    .line 165
    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 166
    .line 167
    .line 168
    invoke-virtual {p0}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    .line 169
    .line 170
    .line 171
    move-result-object p0

    .line 172
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 173
    .line 174
    .line 175
    move-result-object p0

    .line 176
    :cond_3
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 177
    .line 178
    .line 179
    move-result p2

    .line 180
    if-eqz p2, :cond_5

    .line 181
    .line 182
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 183
    .line 184
    .line 185
    move-result-object p2

    .line 186
    check-cast p2, Ljava/util/Map$Entry;

    .line 187
    .line 188
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    move-result-object v4

    .line 192
    instance-of v5, v4, Ljava/lang/String;

    .line 193
    .line 194
    if-eqz v5, :cond_4

    .line 195
    .line 196
    check-cast v4, Ljava/lang/String;

    .line 197
    .line 198
    goto :goto_2

    .line 199
    :cond_4
    const/4 v4, 0x0

    .line 200
    :goto_2
    if-eqz v4, :cond_3

    .line 201
    .line 202
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 203
    .line 204
    .line 205
    move-result v4

    .line 206
    if-lez v4, :cond_3

    .line 207
    .line 208
    invoke-interface {p2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 209
    .line 210
    .line 211
    move-result-object v4

    .line 212
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 213
    .line 214
    .line 215
    move-result-object p2

    .line 216
    invoke-virtual {p1, v4, p2}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 217
    .line 218
    .line 219
    goto :goto_1

    .line 220
    :cond_5
    new-instance p0, Lcom/apple/android/music/storeapi/bplist/a;

    .line 221
    .line 222
    invoke-direct {p0}, Lcom/apple/android/music/storeapi/bplist/a;-><init>()V

    .line 223
    .line 224
    .line 225
    invoke-virtual {p0, p1}, Lcom/apple/android/music/storeapi/bplist/a;->a(Ljava/lang/Object;)V

    .line 226
    .line 227
    .line 228
    invoke-static {p0}, Lcom/apple/android/music/storeapi/bplist/i;->a(Lcom/apple/android/music/storeapi/bplist/a;)Ljava/lang/String;

    .line 229
    .line 230
    .line 231
    move-result-object p0

    .line 232
    const-string p1, "serialize(...)"

    .line 233
    .line 234
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 235
    .line 236
    .line 237
    sget-object p1, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 238
    .line 239
    invoke-virtual {p0, p1}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 240
    .line 241
    .line 242
    move-result-object p0

    .line 243
    const-string p1, "getBytes(...)"

    .line 244
    .line 245
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 246
    .line 247
    .line 248
    invoke-virtual {v2, p0}, Ltb/c$a;->b([B)V

    .line 249
    .line 250
    .line 251
    iget-object p0, v2, Ltb/c$a;->j:Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 252
    .line 253
    const/4 p1, 0x0

    .line 254
    invoke-virtual {p0, p1}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->followRedirects(Z)Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 255
    .line 256
    .line 257
    invoke-virtual {v2}, Ltb/c$a;->a()Ltb/b;

    .line 258
    .line 259
    .line 260
    move-result-object p0

    .line 261
    iput-object p3, v0, LHb/a;->a:Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$Companion;

    .line 262
    .line 263
    iput v3, v0, LHb/a;->c:I

    .line 264
    .line 265
    invoke-static {p0, v0}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 266
    .line 267
    .line 268
    move-result-object p0

    .line 269
    if-ne p0, v1, :cond_6

    .line 270
    .line 271
    return-object v1

    .line 272
    :cond_6
    move-object v11, p3

    .line 273
    move-object p3, p0

    .line 274
    move-object p0, v11

    .line 275
    :goto_3
    check-cast p3, Ltb/f;

    .line 276
    .line 277
    invoke-virtual {p0, p3}, Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$Companion;->toAuthenticateStatus(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus;

    .line 278
    .line 279
    .line 280
    move-result-object p0

    .line 281
    return-object p0
.end method
