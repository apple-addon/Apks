.class public final Lzb/q;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ltb/g;
        }
    .end annotation

    .line 1
    new-instance v0, Lzb/o;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, p1, v1}, Lzb/o;-><init>(JLkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    invoke-static {v0, p2}, LPb/e;->b(Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static final b(JLcom/apple/android/music/storeapi/model/UserProfile;Lgi/c;)Ljava/lang/Object;
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ltb/g;
        }
    .end annotation

    .line 1
    instance-of v0, p3, Lzb/p;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Lzb/p;

    .line 7
    .line 8
    iget v1, v0, Lzb/p;->c:I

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
    iput v1, v0, Lzb/p;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lzb/p;

    .line 21
    .line 22
    invoke-direct {v0, p3}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, Lzb/p;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lzb/p;->c:I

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
    iget-object p0, v0, Lzb/p;->a:Lcom/apple/android/music/storeapi/model/UpdateProfileStatus$Companion;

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
    new-instance p3, Ljava/util/LinkedHashMap;

    .line 55
    .line 56
    invoke-direct {p3}, Ljava/util/LinkedHashMap;-><init>()V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p2}, Lcom/apple/android/music/storeapi/model/UserProfile;->getName()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    invoke-virtual {p2}, Lcom/apple/android/music/storeapi/model/UserProfile;->getName()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    if-eqz v2, :cond_3

    .line 67
    .line 68
    const-string v4, "name"

    .line 69
    .line 70
    invoke-interface {p3, v4, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    :cond_3
    invoke-virtual {p2}, Lcom/apple/android/music/storeapi/model/UserProfile;->getHandle()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    invoke-virtual {p2}, Lcom/apple/android/music/storeapi/model/UserProfile;->getHandle()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    if-eqz v2, :cond_4

    .line 81
    .line 82
    const-string v4, "handle"

    .line 83
    .line 84
    invoke-interface {p3, v4, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    :cond_4
    invoke-virtual {p2}, Lcom/apple/android/music/storeapi/model/UserProfile;->getProfileImage()Lcom/apple/android/music/storeapi/model/UserProfileImage;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    if-eqz v2, :cond_7

    .line 92
    .line 93
    invoke-virtual {v2}, Lcom/apple/android/music/storeapi/model/UserProfileImage;->key()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    invoke-virtual {v2}, Lcom/apple/android/music/storeapi/model/UserProfileImage;->getToken()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    invoke-virtual {v2}, Lcom/apple/android/music/storeapi/model/UserProfileImage;->getTokenType()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    invoke-virtual {v2}, Lcom/apple/android/music/storeapi/model/UserProfileImage;->getToken()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v4

    .line 106
    if-eqz v4, :cond_7

    .line 107
    .line 108
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 109
    .line 110
    .line 111
    move-result v4

    .line 112
    if-nez v4, :cond_5

    .line 113
    .line 114
    goto :goto_1

    .line 115
    :cond_5
    invoke-virtual {v2}, Lcom/apple/android/music/storeapi/model/UserProfileImage;->getTokenType()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v4

    .line 119
    if-eqz v4, :cond_7

    .line 120
    .line 121
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 122
    .line 123
    .line 124
    move-result v4

    .line 125
    if-nez v4, :cond_6

    .line 126
    .line 127
    goto :goto_1

    .line 128
    :cond_6
    invoke-virtual {v2}, Lcom/apple/android/music/storeapi/model/UserProfileImage;->getToken()Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v4

    .line 132
    new-instance v5, Lkotlin/Pair;

    .line 133
    .line 134
    const-string v6, "contentToken"

    .line 135
    .line 136
    invoke-direct {v5, v6, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 137
    .line 138
    .line 139
    invoke-virtual {v2}, Lcom/apple/android/music/storeapi/model/UserProfileImage;->getTokenType()Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v4

    .line 143
    new-instance v6, Lkotlin/Pair;

    .line 144
    .line 145
    const-string v7, "contentTokenType"

    .line 146
    .line 147
    invoke-direct {v6, v7, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 148
    .line 149
    .line 150
    filled-new-array {v5, v6}, [Lkotlin/Pair;

    .line 151
    .line 152
    .line 153
    move-result-object v4

    .line 154
    invoke-static {v4}, Lbi/H;->s([Lkotlin/Pair;)Ljava/util/Map;

    .line 155
    .line 156
    .line 157
    move-result-object v4

    .line 158
    invoke-virtual {v2}, Lcom/apple/android/music/storeapi/model/UserProfileImage;->key()Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object v2

    .line 162
    invoke-interface {p3, v2, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    :cond_7
    :goto_1
    invoke-virtual {p2}, Lcom/apple/android/music/storeapi/model/UserProfile;->getModifiedFlags()I

    .line 166
    .line 167
    .line 168
    move-result v2

    .line 169
    and-int/lit8 v4, v2, 0x2

    .line 170
    .line 171
    if-eqz v4, :cond_8

    .line 172
    .line 173
    invoke-virtual {p2}, Lcom/apple/android/music/storeapi/model/UserProfile;->isDiscoverableByContact()Z

    .line 174
    .line 175
    .line 176
    move-result v4

    .line 177
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 178
    .line 179
    .line 180
    move-result-object v4

    .line 181
    const-string v5, "isDiscoverableByContact"

    .line 182
    .line 183
    invoke-interface {p3, v5, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 184
    .line 185
    .line 186
    invoke-virtual {p2}, Lcom/apple/android/music/storeapi/model/UserProfile;->getDiscoverabilityConsentVersion()J

    .line 187
    .line 188
    .line 189
    move-result-wide v4

    .line 190
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 191
    .line 192
    .line 193
    move-result-object v4

    .line 194
    const-string v5, "discoverabilityConsentVersion"

    .line 195
    .line 196
    invoke-interface {p3, v5, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 197
    .line 198
    .line 199
    :cond_8
    and-int/lit8 v4, v2, 0x3

    .line 200
    .line 201
    if-eqz v4, :cond_9

    .line 202
    .line 203
    invoke-virtual {p2}, Lcom/apple/android/music/storeapi/model/UserProfile;->isContactsCheckAllowed()Z

    .line 204
    .line 205
    .line 206
    move-result v4

    .line 207
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 208
    .line 209
    .line 210
    move-result-object v4

    .line 211
    const-string v5, "isContactsCheckAllowed"

    .line 212
    .line 213
    invoke-interface {p3, v5, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 214
    .line 215
    .line 216
    :cond_9
    and-int/2addr v2, v3

    .line 217
    if-eqz v2, :cond_a

    .line 218
    .line 219
    invoke-virtual {p2}, Lcom/apple/android/music/storeapi/model/UserProfile;->isPrivate()Z

    .line 220
    .line 221
    .line 222
    move-result p2

    .line 223
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 224
    .line 225
    .line 226
    move-result-object p2

    .line 227
    const-string v2, "isPrivate"

    .line 228
    .line 229
    invoke-interface {p3, v2, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 230
    .line 231
    .line 232
    :cond_a
    invoke-interface {p3}, Ljava/util/Map;->isEmpty()Z

    .line 233
    .line 234
    .line 235
    move-result p2

    .line 236
    if-eqz p2, :cond_b

    .line 237
    .line 238
    const/4 p3, 0x0

    .line 239
    goto :goto_2

    .line 240
    :cond_b
    invoke-static {p0, p1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 241
    .line 242
    .line 243
    move-result-object p0

    .line 244
    new-instance p1, Lkotlin/Pair;

    .line 245
    .line 246
    const-string p2, "id"

    .line 247
    .line 248
    invoke-direct {p1, p2, p0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 249
    .line 250
    .line 251
    new-instance p0, Lkotlin/Pair;

    .line 252
    .line 253
    const-string p2, "type"

    .line 254
    .line 255
    const-string v2, "user"

    .line 256
    .line 257
    invoke-direct {p0, p2, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 258
    .line 259
    .line 260
    filled-new-array {p1, p0}, [Lkotlin/Pair;

    .line 261
    .line 262
    .line 263
    move-result-object p0

    .line 264
    invoke-static {p0}, Lbi/H;->s([Lkotlin/Pair;)Ljava/util/Map;

    .line 265
    .line 266
    .line 267
    move-result-object p0

    .line 268
    const-string p1, "owner"

    .line 269
    .line 270
    invoke-interface {p3, p1, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 271
    .line 272
    .line 273
    :goto_2
    if-eqz p3, :cond_d

    .line 274
    .line 275
    sget-object p0, Lcom/apple/android/music/storeapi/model/UpdateProfileStatus;->Companion:Lcom/apple/android/music/storeapi/model/UpdateProfileStatus$Companion;

    .line 276
    .line 277
    new-instance p1, Ltb/c$a;

    .line 278
    .line 279
    invoke-direct {p1}, Ltb/c$a;-><init>()V

    .line 280
    .line 281
    .line 282
    sget-object p2, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->POST:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 283
    .line 284
    invoke-virtual {p1, p2}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 285
    .line 286
    .line 287
    const-string p2, "musicCommon/updateProfile"

    .line 288
    .line 289
    iput-object p2, p1, Ltb/c$a;->a:Ljava/lang/String;

    .line 290
    .line 291
    new-instance p2, Lcom/google/gson/Gson;

    .line 292
    .line 293
    invoke-direct {p2}, Lcom/google/gson/Gson;-><init>()V

    .line 294
    .line 295
    .line 296
    invoke-virtual {p2, p3}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    .line 297
    .line 298
    .line 299
    move-result-object p2

    .line 300
    const-string p3, "toJson(...)"

    .line 301
    .line 302
    invoke-static {p2, p3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 303
    .line 304
    .line 305
    sget-object p3, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 306
    .line 307
    const-string v2, "getBytes(...)"

    .line 308
    .line 309
    invoke-static {p2, p3, v2, p1}, LG4/c;->d(Ljava/lang/String;Ljava/nio/charset/Charset;Ljava/lang/String;Ltb/c$a;)Ltb/b;

    .line 310
    .line 311
    .line 312
    move-result-object p1

    .line 313
    iput-object p0, v0, Lzb/p;->a:Lcom/apple/android/music/storeapi/model/UpdateProfileStatus$Companion;

    .line 314
    .line 315
    iput v3, v0, Lzb/p;->c:I

    .line 316
    .line 317
    invoke-static {p1, v0}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 318
    .line 319
    .line 320
    move-result-object p3

    .line 321
    if-ne p3, v1, :cond_c

    .line 322
    .line 323
    return-object v1

    .line 324
    :cond_c
    :goto_3
    check-cast p3, Ltb/f;

    .line 325
    .line 326
    invoke-virtual {p0, p3}, Lcom/apple/android/music/storeapi/model/UpdateProfileStatus$Companion;->toUpdateProfileStatus(Ltb/f;)Lcom/apple/android/music/storeapi/model/UpdateProfileStatus;

    .line 327
    .line 328
    .line 329
    move-result-object p0

    .line 330
    return-object p0

    .line 331
    :cond_d
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 332
    .line 333
    const-string p1, "Not enough information to compose an update profile request"

    .line 334
    .line 335
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 336
    .line 337
    .line 338
    throw p0
.end method
