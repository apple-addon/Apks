.class public final LHb/x;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(JLgi/c;)Ljava/lang/Object;
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ltb/g;
        }
    .end annotation

    .line 1
    instance-of v0, p2, LHb/w;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, LHb/w;

    .line 7
    .line 8
    iget v1, v0, LHb/w;->c:I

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
    iput v1, v0, LHb/w;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LHb/w;

    .line 21
    .line 22
    invoke-direct {v0, p2}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, LHb/w;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LHb/w;->c:I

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
    iget-object p0, v0, LHb/w;->a:Lcom/apple/android/music/storeapi/model/responses/SignOutStatus$Companion;

    .line 37
    .line 38
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto/16 :goto_4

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
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    sget-object p2, Lcom/apple/android/music/storeapi/model/responses/SignOutStatus;->Companion:Lcom/apple/android/music/storeapi/model/responses/SignOutStatus$Companion;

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
    const-string v4, "logout"

    .line 67
    .line 68
    iput-object v4, v2, Ltb/c$a;->a:Ljava/lang/String;

    .line 69
    .line 70
    const-string v4, "Content-Type"

    .line 71
    .line 72
    const-string v5, "application/json"

    .line 73
    .line 74
    invoke-virtual {v2, v4, v5}, Ltb/c$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    const/4 v4, 0x0

    .line 78
    :try_start_0
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 79
    .line 80
    .line 81
    move-result-object v5

    .line 82
    invoke-virtual {v5}, Llb/b;->h()Llb/b$b;

    .line 83
    .line 84
    .line 85
    move-result-object v5

    .line 86
    iget-object v5, v5, Llb/b$b;->c:Lcom/apple/android/music/foothill/impl/a;

    .line 87
    .line 88
    sget-object v6, Lcom/apple/android/music/foothill/javanative/ADIInterface;->a:Lcom/apple/android/music/foothill/javanative/ADIInterface$Companion;

    .line 89
    .line 90
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 91
    .line 92
    .line 93
    sget-wide v6, Lcom/apple/android/music/foothill/javanative/ADIInterface;->f:J

    .line 94
    .line 95
    invoke-virtual {v5, v6, v7}, Lcom/apple/android/music/foothill/impl/a;->a(J)LS8/a;

    .line 96
    .line 97
    .line 98
    move-result-object v5
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 99
    goto :goto_1

    .line 100
    :catch_0
    move-object v5, v4

    .line 101
    :goto_1
    invoke-static {v5}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    if-eqz v5, :cond_3

    .line 105
    .line 106
    iget-object v5, v5, LS8/a;->a:[B

    .line 107
    .line 108
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 109
    .line 110
    .line 111
    move-result-object v6

    .line 112
    invoke-virtual {v6}, Llb/b;->h()Llb/b$b;

    .line 113
    .line 114
    .line 115
    move-result-object v6

    .line 116
    iget-object v6, v6, Llb/b$b;->b:Lcom/apple/android/music/foothill/impl/e;

    .line 117
    .line 118
    sget-object v7, Lcom/apple/android/music/foothill/javanative/ADIInterface;->a:Lcom/apple/android/music/foothill/javanative/ADIInterface$Companion;

    .line 119
    .line 120
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 121
    .line 122
    .line 123
    sget-wide v7, Lcom/apple/android/music/foothill/javanative/ADIInterface;->h:J

    .line 124
    .line 125
    long-to-int v7, v7

    .line 126
    invoke-virtual {v6, p0, p1, v5, v7}, Lcom/apple/android/music/foothill/impl/e;->j(J[BI)[B

    .line 127
    .line 128
    .line 129
    move-result-object p0

    .line 130
    invoke-static {p0}, Lcom/apple/android/music/storeapi/bplist/e;->b([B)[B

    .line 131
    .line 132
    .line 133
    move-result-object p0

    .line 134
    invoke-static {p0}, LGj/w;->w([B)Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object p0

    .line 138
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 139
    .line 140
    .line 141
    move-result p1

    .line 142
    if-nez p1, :cond_4

    .line 143
    .line 144
    :cond_3
    move-object p0, v4

    .line 145
    :cond_4
    invoke-static {}, Lla/f0;->z()LP8/a;

    .line 146
    .line 147
    .line 148
    move-result-object p1

    .line 149
    invoke-virtual {p1}, LP8/a;->a()Lcom/apple/android/music/foothill/impl/d;

    .line 150
    .line 151
    .line 152
    move-result-object p1

    .line 153
    invoke-virtual {p1}, Lcom/apple/android/music/foothill/impl/d;->a()Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object p1

    .line 157
    new-instance v5, Lkotlin/Pair;

    .line 158
    .line 159
    const-string v6, "guid"

    .line 160
    .line 161
    invoke-direct {v5, v6, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 162
    .line 163
    .line 164
    if-nez p0, :cond_5

    .line 165
    .line 166
    const-string p0, ""

    .line 167
    .line 168
    :cond_5
    new-instance p1, Lkotlin/Pair;

    .line 169
    .line 170
    const-string v6, "sbsync"

    .line 171
    .line 172
    invoke-direct {p1, v6, p0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 173
    .line 174
    .line 175
    filled-new-array {v5, p1}, [Lkotlin/Pair;

    .line 176
    .line 177
    .line 178
    move-result-object p0

    .line 179
    invoke-static {p0}, Lbi/H;->t([Lkotlin/Pair;)Ljava/util/LinkedHashMap;

    .line 180
    .line 181
    .line 182
    move-result-object p0

    .line 183
    new-instance p1, Ljava/util/LinkedHashMap;

    .line 184
    .line 185
    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 186
    .line 187
    .line 188
    invoke-virtual {p0}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    .line 189
    .line 190
    .line 191
    move-result-object p0

    .line 192
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 193
    .line 194
    .line 195
    move-result-object p0

    .line 196
    :cond_6
    :goto_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 197
    .line 198
    .line 199
    move-result v5

    .line 200
    if-eqz v5, :cond_8

    .line 201
    .line 202
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 203
    .line 204
    .line 205
    move-result-object v5

    .line 206
    check-cast v5, Ljava/util/Map$Entry;

    .line 207
    .line 208
    invoke-interface {v5}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 209
    .line 210
    .line 211
    move-result-object v6

    .line 212
    instance-of v7, v6, Ljava/lang/String;

    .line 213
    .line 214
    if-eqz v7, :cond_7

    .line 215
    .line 216
    check-cast v6, Ljava/lang/String;

    .line 217
    .line 218
    goto :goto_3

    .line 219
    :cond_7
    move-object v6, v4

    .line 220
    :goto_3
    if-eqz v6, :cond_6

    .line 221
    .line 222
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 223
    .line 224
    .line 225
    move-result v6

    .line 226
    if-lez v6, :cond_6

    .line 227
    .line 228
    invoke-interface {v5}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 229
    .line 230
    .line 231
    move-result-object v6

    .line 232
    invoke-interface {v5}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 233
    .line 234
    .line 235
    move-result-object v5

    .line 236
    invoke-virtual {p1, v6, v5}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 237
    .line 238
    .line 239
    goto :goto_2

    .line 240
    :cond_8
    new-instance p0, Lcom/google/gson/Gson;

    .line 241
    .line 242
    invoke-direct {p0}, Lcom/google/gson/Gson;-><init>()V

    .line 243
    .line 244
    .line 245
    invoke-virtual {p0, p1}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    .line 246
    .line 247
    .line 248
    move-result-object p0

    .line 249
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 250
    .line 251
    .line 252
    sget-object p1, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 253
    .line 254
    const-string v4, "getBytes(...)"

    .line 255
    .line 256
    invoke-static {p0, p1, v4, v2}, LG4/c;->d(Ljava/lang/String;Ljava/nio/charset/Charset;Ljava/lang/String;Ltb/c$a;)Ltb/b;

    .line 257
    .line 258
    .line 259
    move-result-object p0

    .line 260
    iput-object p2, v0, LHb/w;->a:Lcom/apple/android/music/storeapi/model/responses/SignOutStatus$Companion;

    .line 261
    .line 262
    iput v3, v0, LHb/w;->c:I

    .line 263
    .line 264
    invoke-static {p0, v0}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 265
    .line 266
    .line 267
    move-result-object p0

    .line 268
    if-ne p0, v1, :cond_9

    .line 269
    .line 270
    return-object v1

    .line 271
    :cond_9
    move-object v9, p2

    .line 272
    move-object p2, p0

    .line 273
    move-object p0, v9

    .line 274
    :goto_4
    check-cast p2, Ltb/f;

    .line 275
    .line 276
    invoke-static {p2}, LH1/n;->i(Ltb/f;)V

    .line 277
    .line 278
    .line 279
    invoke-virtual {p0, p2}, Lcom/apple/android/music/storeapi/model/responses/SignOutStatus$Companion;->toSignOutStatus(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/SignOutStatus;

    .line 280
    .line 281
    .line 282
    move-result-object p0

    .line 283
    return-object p0
.end method
