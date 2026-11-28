.class public final LHb/h;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Llb/b$a;Lgi/c;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ltb/g;
        }
    .end annotation

    .line 1
    instance-of v0, p1, LHb/f;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, LHb/f;

    .line 7
    .line 8
    iget v1, v0, LHb/f;->b:I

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
    iput v1, v0, LHb/f;->b:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LHb/f;

    .line 21
    .line 22
    invoke-direct {v0, p1}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, LHb/f;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LHb/f;->b:I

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
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    goto/16 :goto_4

    .line 40
    .line 41
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 42
    .line 43
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 44
    .line 45
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    throw p0

    .line 49
    :cond_2
    invoke-static {p1}, LG4/f;->b(Ljava/lang/Object;)Ltb/c$a;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    invoke-virtual {v2}, Llb/b;->k()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 62
    .line 63
    .line 64
    move-result v2

    .line 65
    if-nez v2, :cond_3

    .line 66
    .line 67
    sget-object v2, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->Head:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_3
    sget-object v2, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->GET:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 71
    .line 72
    :goto_1
    invoke-virtual {p1, v2}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 73
    .line 74
    .line 75
    const-string v2, "https://bag.itunes.apple.com/bag.xml"

    .line 76
    .line 77
    invoke-virtual {p1, v2}, Ltb/c$a;->f(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    const-string v2, "Accept"

    .line 81
    .line 82
    const-string v4, "application/json"

    .line 83
    .line 84
    invoke-virtual {p1, v2, v4}, Ltb/c$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    invoke-virtual {v2}, Llb/a;->m()Z

    .line 92
    .line 93
    .line 94
    move-result v2

    .line 95
    const-string v4, "Android"

    .line 96
    .line 97
    if-eqz v2, :cond_4

    .line 98
    .line 99
    const-string v2, "Automotive"

    .line 100
    .line 101
    goto :goto_2

    .line 102
    :cond_4
    move-object v2, v4

    .line 103
    :goto_2
    const-string v5, "deviceClass"

    .line 104
    .line 105
    invoke-virtual {p1, v5, v2}, Ltb/c$a;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    const-string v2, "format"

    .line 109
    .line 110
    const-string v5, "json"

    .line 111
    .line 112
    invoke-virtual {p1, v2, v5}, Ltb/c$a;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    const-string v2, "os"

    .line 116
    .line 117
    invoke-virtual {p1, v2, v4}, Ltb/c$a;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 121
    .line 122
    .line 123
    move-result-object v2

    .line 124
    invoke-virtual {v2}, Llb/a;->k()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    const-string v2, "1626"

    .line 128
    .line 129
    const-string v4, "osVersion"

    .line 130
    .line 131
    invoke-virtual {p1, v4, v2}, Ltb/c$a;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 135
    .line 136
    .line 137
    move-result-object v2

    .line 138
    invoke-virtual {v2}, Llb/a;->b()Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    const-string v2, "Music"

    .line 142
    .line 143
    const-string v4, "product"

    .line 144
    .line 145
    invoke-virtual {p1, v4, v2}, Ltb/c$a;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 149
    .line 150
    .line 151
    move-result-object v2

    .line 152
    iget-object v2, v2, Llb/a;->a:LCk/b0;

    .line 153
    .line 154
    const-string v4, "applicationConnector"

    .line 155
    .line 156
    const/4 v5, 0x0

    .line 157
    if-eqz v2, :cond_b

    .line 158
    .line 159
    const-string v2, "productVersion"

    .line 160
    .line 161
    const-string v6, "7.0.3"

    .line 162
    .line 163
    invoke-virtual {p1, v2, v6}, Ltb/c$a;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 164
    .line 165
    .line 166
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 167
    .line 168
    .line 169
    move-result-object v2

    .line 170
    iget-object v2, v2, Llb/a;->a:LCk/b0;

    .line 171
    .line 172
    if-eqz v2, :cond_a

    .line 173
    .line 174
    const-string v2, "AndroidMusic"

    .line 175
    .line 176
    const-string v6, "profile"

    .line 177
    .line 178
    invoke-virtual {p1, v6, v2}, Ltb/c$a;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 179
    .line 180
    .line 181
    const-string v2, "ix"

    .line 182
    .line 183
    const-string v6, "6"

    .line 184
    .line 185
    invoke-virtual {p1, v2, v6}, Ltb/c$a;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 186
    .line 187
    .line 188
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 189
    .line 190
    .line 191
    move-result-object v2

    .line 192
    iget-object v2, v2, Llb/a;->a:LCk/b0;

    .line 193
    .line 194
    if-eqz v2, :cond_9

    .line 195
    .line 196
    const-string v2, "1"

    .line 197
    .line 198
    const-string v4, "profileVersion"

    .line 199
    .line 200
    invoke-virtual {p1, v4, v2}, Ltb/c$a;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 201
    .line 202
    .line 203
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 204
    .line 205
    .line 206
    move-result-object v2

    .line 207
    invoke-virtual {v2}, Llb/b;->k()Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    move-result-object v2

    .line 211
    const-string v4, "storefront"

    .line 212
    .line 213
    invoke-static {p1, v4, v2}, Ltb/e;->a(Ltb/c$a;Ljava/lang/String;Ljava/lang/String;)V

    .line 214
    .line 215
    .line 216
    const/4 v2, 0x0

    .line 217
    iput-boolean v2, p1, Ltb/c$a;->b:Z

    .line 218
    .line 219
    iput-boolean v2, p1, Ltb/c$a;->c:Z

    .line 220
    .line 221
    iput-boolean v2, p1, Ltb/c$a;->d:Z

    .line 222
    .line 223
    sget-object v2, LHb/g;->a:LHb/g;

    .line 224
    .line 225
    const-string v4, "callback"

    .line 226
    .line 227
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 228
    .line 229
    .line 230
    iput-object v2, p1, Ltb/c$a;->h:Loi/q;

    .line 231
    .line 232
    iget-object v2, p1, Ltb/c$a;->j:Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 233
    .line 234
    invoke-virtual {v2, v3}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->enableCache(Z)Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 235
    .line 236
    .line 237
    sget-object v2, Llb/b$a;->IgnoresCache:Llb/b$a;

    .line 238
    .line 239
    if-ne p0, v2, :cond_5

    .line 240
    .line 241
    const-string p0, "no-cache"

    .line 242
    .line 243
    goto :goto_3

    .line 244
    :cond_5
    move-object p0, v5

    .line 245
    :goto_3
    if-eqz p0, :cond_7

    .line 246
    .line 247
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 248
    .line 249
    .line 250
    move-result v2

    .line 251
    if-lez v2, :cond_6

    .line 252
    .line 253
    move-object v5, p0

    .line 254
    :cond_6
    if-eqz v5, :cond_7

    .line 255
    .line 256
    const-string p0, "Cache-Control"

    .line 257
    .line 258
    invoke-virtual {p1, p0, v5}, Ltb/c$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 259
    .line 260
    .line 261
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 262
    .line 263
    :cond_7
    invoke-virtual {p1}, Ltb/c$a;->a()Ltb/b;

    .line 264
    .line 265
    .line 266
    move-result-object p0

    .line 267
    iput v3, v0, LHb/f;->b:I

    .line 268
    .line 269
    invoke-static {p0, v0}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 270
    .line 271
    .line 272
    move-result-object p1

    .line 273
    if-ne p1, v1, :cond_8

    .line 274
    .line 275
    return-object v1

    .line 276
    :cond_8
    :goto_4
    check-cast p1, Ltb/f;

    .line 277
    .line 278
    invoke-static {p1}, LH1/n;->i(Ltb/f;)V

    .line 279
    .line 280
    .line 281
    invoke-static {p1}, LHb/e;->a(Ltb/f;)Lcom/apple/android/music/storeapi/model/Bag;

    .line 282
    .line 283
    .line 284
    move-result-object p0

    .line 285
    return-object p0

    .line 286
    :cond_9
    invoke-static {v4}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 287
    .line 288
    .line 289
    throw v5

    .line 290
    :cond_a
    invoke-static {v4}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 291
    .line 292
    .line 293
    throw v5

    .line 294
    :cond_b
    invoke-static {v4}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 295
    .line 296
    .line 297
    throw v5
.end method
