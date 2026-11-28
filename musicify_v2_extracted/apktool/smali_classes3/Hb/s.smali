.class public final LHb/s;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Lwb/f;[B[BLgi/c;)Ljava/lang/Object;
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ltb/g;
        }
    .end annotation

    .line 1
    instance-of v0, p3, LHb/r;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, LHb/r;

    .line 7
    .line 8
    iget v1, v0, LHb/r;->c:I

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
    iput v1, v0, LHb/r;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LHb/r;

    .line 21
    .line 22
    invoke-direct {v0, p3}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, LHb/r;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LHb/r;->c:I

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
    iget-object p0, v0, LHb/r;->a:LHb/t$a;

    .line 37
    .line 38
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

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
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    sget-object p3, Lwb/f;->V1:Lwb/f;

    .line 55
    .line 56
    if-ne p0, p3, :cond_3

    .line 57
    .line 58
    const-string v2, "md-sync-machine"

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_3
    const-string v2, "amd-sync-machine"

    .line 62
    .line 63
    :goto_1
    sget-object v4, LHb/t;->a:LHb/t$a;

    .line 64
    .line 65
    new-instance v5, Ltb/c$a;

    .line 66
    .line 67
    invoke-direct {v5}, Ltb/c$a;-><init>()V

    .line 68
    .line 69
    .line 70
    sget-object v6, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->POST:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 71
    .line 72
    invoke-virtual {v5, v6}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 73
    .line 74
    .line 75
    iput-object v2, v5, Ltb/c$a;->a:Ljava/lang/String;

    .line 76
    .line 77
    const/4 v2, 0x0

    .line 78
    iput-boolean v2, v5, Ltb/c$a;->d:Z

    .line 79
    .line 80
    new-instance v2, LHb/q;

    .line 81
    .line 82
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 83
    .line 84
    .line 85
    iput-object v2, v5, Ltb/c$a;->h:Loi/q;

    .line 86
    .line 87
    const-string v2, "Content-Type"

    .line 88
    .line 89
    const-string v6, "application/x-apple-plist"

    .line 90
    .line 91
    invoke-virtual {v5, v2, v6}, Ltb/c$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    const-string v2, "anisetteVersion"

    .line 95
    .line 96
    invoke-static {p0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    const-string v2, "mid"

    .line 100
    .line 101
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    const-string v2, "srm"

    .line 105
    .line 106
    invoke-static {p2, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 110
    .line 111
    .line 112
    move-result-object v2

    .line 113
    invoke-virtual {v2}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 114
    .line 115
    .line 116
    move-result-object v2

    .line 117
    invoke-interface {v2}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->dsid()J

    .line 118
    .line 119
    .line 120
    move-result-wide v6

    .line 121
    new-instance v2, Ljava/util/LinkedHashMap;

    .line 122
    .line 123
    invoke-direct {v2}, Ljava/util/LinkedHashMap;-><init>()V

    .line 124
    .line 125
    .line 126
    if-ne p0, p3, :cond_4

    .line 127
    .line 128
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 129
    .line 130
    .line 131
    move-result-object p0

    .line 132
    const-string p3, "dsId"

    .line 133
    .line 134
    invoke-interface {v2, p3, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    :cond_4
    array-length p0, p1

    .line 138
    if-nez p0, :cond_5

    .line 139
    .line 140
    goto :goto_2

    .line 141
    :cond_5
    invoke-static {p1}, Lcom/apple/android/music/storeapi/bplist/e;->b([B)[B

    .line 142
    .line 143
    .line 144
    move-result-object p0

    .line 145
    invoke-static {p0}, LGj/w;->w([B)Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object p0

    .line 149
    const-string p1, "machineId"

    .line 150
    .line 151
    invoke-interface {v2, p1, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    :goto_2
    array-length p0, p2

    .line 155
    if-nez p0, :cond_6

    .line 156
    .line 157
    goto :goto_3

    .line 158
    :cond_6
    invoke-static {p2}, Lcom/apple/android/music/storeapi/bplist/e;->b([B)[B

    .line 159
    .line 160
    .line 161
    move-result-object p0

    .line 162
    invoke-static {p0}, LGj/w;->w([B)Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object p0

    .line 166
    const-string p1, "clientData"

    .line 167
    .line 168
    invoke-interface {v2, p1, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    :goto_3
    new-instance p0, Lcom/apple/android/music/storeapi/bplist/a;

    .line 172
    .line 173
    invoke-direct {p0}, Lcom/apple/android/music/storeapi/bplist/a;-><init>()V

    .line 174
    .line 175
    .line 176
    invoke-virtual {p0, v2}, Lcom/apple/android/music/storeapi/bplist/a;->a(Ljava/lang/Object;)V

    .line 177
    .line 178
    .line 179
    invoke-static {p0}, Lcom/apple/android/music/storeapi/bplist/i;->a(Lcom/apple/android/music/storeapi/bplist/a;)Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object p0

    .line 183
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 184
    .line 185
    .line 186
    sget-object p1, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 187
    .line 188
    const-string p2, "getBytes(...)"

    .line 189
    .line 190
    invoke-static {p0, p1, p2, v5}, LG4/c;->d(Ljava/lang/String;Ljava/nio/charset/Charset;Ljava/lang/String;Ltb/c$a;)Ltb/b;

    .line 191
    .line 192
    .line 193
    move-result-object p0

    .line 194
    iput-object v4, v0, LHb/r;->a:LHb/t$a;

    .line 195
    .line 196
    iput v3, v0, LHb/r;->c:I

    .line 197
    .line 198
    invoke-static {p0, v0}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 199
    .line 200
    .line 201
    move-result-object p3

    .line 202
    if-ne p3, v1, :cond_7

    .line 203
    .line 204
    return-object v1

    .line 205
    :cond_7
    move-object p0, v4

    .line 206
    :goto_4
    check-cast p3, Ltb/f;

    .line 207
    .line 208
    invoke-static {p3}, LH1/n;->i(Ltb/f;)V

    .line 209
    .line 210
    .line 211
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 212
    .line 213
    .line 214
    iget-object p0, p3, Ltb/f;->b:Lcom/apple/android/music/storeapi/modelprivate/Response;

    .line 215
    .line 216
    invoke-static {p0}, LPb/e;->d(Lcom/apple/android/music/storeapi/modelprivate/Response;)Ljava/util/Map;

    .line 217
    .line 218
    .line 219
    move-result-object p0

    .line 220
    new-instance p1, Lcom/google/gson/Gson;

    .line 221
    .line 222
    invoke-direct {p1}, Lcom/google/gson/Gson;-><init>()V

    .line 223
    .line 224
    .line 225
    invoke-virtual {p1, p0}, Lcom/google/gson/Gson;->toJsonTree(Ljava/lang/Object;)Lcom/google/gson/JsonElement;

    .line 226
    .line 227
    .line 228
    move-result-object p0

    .line 229
    new-instance p1, Lcom/google/gson/Gson;

    .line 230
    .line 231
    invoke-direct {p1}, Lcom/google/gson/Gson;-><init>()V

    .line 232
    .line 233
    .line 234
    const-class p2, LHb/t;

    .line 235
    .line 236
    invoke-virtual {p1, p0, p2}, Lcom/google/gson/Gson;->fromJson(Lcom/google/gson/JsonElement;Ljava/lang/Class;)Ljava/lang/Object;

    .line 237
    .line 238
    .line 239
    move-result-object p0

    .line 240
    const-string p1, "fromJson(...)"

    .line 241
    .line 242
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 243
    .line 244
    .line 245
    check-cast p0, LHb/t;

    .line 246
    .line 247
    return-object p0
.end method
