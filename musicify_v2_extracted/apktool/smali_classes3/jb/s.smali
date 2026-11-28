.class public final Ljb/s;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-class v0, Ljb/s;

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iput-object v0, p0, Ljb/s;->a:Ljava/lang/String;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final a(Lgi/c;)Ljava/lang/Object;
    .locals 6

    .line 1
    instance-of v0, p1, Ljb/o;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Ljb/o;

    .line 7
    .line 8
    iget v1, v0, Ljb/o;->c:I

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
    iput v1, v0, Ljb/o;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Ljb/o;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Ljb/o;-><init>(Ljb/s;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Ljb/o;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Ljb/o;->c:I

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    const/4 v4, 0x2

    .line 33
    const/4 v5, 0x1

    .line 34
    if-eqz v2, :cond_3

    .line 35
    .line 36
    if-eq v2, v5, :cond_2

    .line 37
    .line 38
    if-ne v2, v4, :cond_1

    .line 39
    .line 40
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    goto :goto_3

    .line 44
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 45
    .line 46
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 47
    .line 48
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    throw p0

    .line 52
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    iput v5, v0, Ljb/o;->c:I

    .line 60
    .line 61
    invoke-virtual {p0, v0}, Ljb/s;->c(Lgi/c;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    if-ne p1, v1, :cond_4

    .line 66
    .line 67
    goto :goto_2

    .line 68
    :cond_4
    :goto_1
    check-cast p1, Ljava/lang/String;

    .line 69
    .line 70
    if-nez p1, :cond_5

    .line 71
    .line 72
    goto :goto_4

    .line 73
    :cond_5
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 74
    .line 75
    .line 76
    iput v4, v0, Ljb/o;->c:I

    .line 77
    .line 78
    new-instance p0, Lzb/r;

    .line 79
    .line 80
    invoke-direct {p0, p1, v3}, Lzb/r;-><init>(Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 81
    .line 82
    .line 83
    invoke-static {p0, v0}, LPb/e;->b(Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    if-ne p1, v1, :cond_6

    .line 88
    .line 89
    :goto_2
    return-object v1

    .line 90
    :cond_6
    :goto_3
    check-cast p1, Lcom/apple/android/music/storeapi/model/responses/UserToken;

    .line 91
    .line 92
    if-eqz p1, :cond_7

    .line 93
    .line 94
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/UserToken;->getMusic_token()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object p0

    .line 98
    return-object p0

    .line 99
    :cond_7
    :goto_4
    return-object v3
.end method

.method public final b(Lgi/c;)Ljava/lang/Object;
    .locals 5

    .line 1
    instance-of v0, p1, Ljb/p;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Ljb/p;

    .line 7
    .line 8
    iget v1, v0, Ljb/p;->d:I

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
    iput v1, v0, Ljb/p;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Ljb/p;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Ljb/p;-><init>(Ljb/s;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Ljb/p;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Ljb/p;->d:I

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_3

    .line 34
    .line 35
    if-eq v2, v4, :cond_2

    .line 36
    .line 37
    if-ne v2, v3, :cond_1

    .line 38
    .line 39
    iget-object p0, v0, Ljb/p;->a:Ljb/s;

    .line 40
    .line 41
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    goto :goto_3

    .line 45
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 46
    .line 47
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 48
    .line 49
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    throw p0

    .line 53
    :cond_2
    iget-object p0, v0, Ljb/p;->a:Ljb/s;

    .line 54
    .line 55
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    iput-object p0, v0, Ljb/p;->a:Ljb/s;

    .line 63
    .line 64
    iput v4, v0, Ljb/p;->d:I

    .line 65
    .line 66
    invoke-virtual {p0, v0}, Ljb/s;->c(Lgi/c;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    if-ne p1, v1, :cond_4

    .line 71
    .line 72
    goto :goto_2

    .line 73
    :cond_4
    :goto_1
    check-cast p1, Ljava/lang/String;

    .line 74
    .line 75
    if-nez p1, :cond_5

    .line 76
    .line 77
    const/4 p0, 0x0

    .line 78
    return-object p0

    .line 79
    :cond_5
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 80
    .line 81
    .line 82
    iput-object p0, v0, Ljb/p;->a:Ljb/s;

    .line 83
    .line 84
    iput v3, v0, Ljb/p;->d:I

    .line 85
    .line 86
    invoke-static {p1, v0}, Lzb/b;->a(Ljava/lang/String;Lgi/c;)Ljava/io/Serializable;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    if-ne p1, v1, :cond_6

    .line 91
    .line 92
    :goto_2
    return-object v1

    .line 93
    :cond_6
    :goto_3
    invoke-virtual {p0}, Ljb/s;->e()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    return-object p0
.end method

.method public final c(Lgi/c;)Ljava/lang/Object;
    .locals 12

    .line 1
    instance-of v0, p1, Ljb/q;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Ljb/q;

    .line 7
    .line 8
    iget v1, v0, Ljb/q;->e:I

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
    iput v1, v0, Ljb/q;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Ljb/q;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Ljb/q;-><init>(Ljb/s;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Ljb/q;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Ljb/q;->e:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    const/4 v4, 0x0

    .line 33
    if-eqz v2, :cond_2

    .line 34
    .line 35
    if-ne v2, v3, :cond_1

    .line 36
    .line 37
    iget-object p0, v0, Ljb/q;->b:Ljava/lang/String;

    .line 38
    .line 39
    iget-object v0, v0, Ljb/q;->a:Ljb/s;

    .line 40
    .line 41
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    goto/16 :goto_6

    .line 45
    .line 46
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 47
    .line 48
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 49
    .line 50
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    throw p0

    .line 54
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    invoke-virtual {p1}, Llb/b;->g()Lcom/apple/android/music/storeapi/stores/interfaces/EncryptedKeyStoreInterface;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    const-string v2, "jwt"

    .line 66
    .line 67
    invoke-interface {p1, v2}, Lcom/apple/android/music/storeapi/stores/interfaces/EncryptedKeyStoreInterface;->getKey(Ljava/lang/String;)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    if-eqz p1, :cond_3

    .line 72
    .line 73
    const-string v5, "."

    .line 74
    .line 75
    filled-new-array {v5}, [Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v5

    .line 79
    const/4 v6, 0x6

    .line 80
    invoke-static {p1, v5, v6}, LGj/A;->a0(Ljava/lang/CharSequence;[Ljava/lang/String;I)Ljava/util/List;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    invoke-static {v3, p1}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    check-cast p1, Ljava/lang/String;

    .line 89
    .line 90
    if-eqz p1, :cond_3

    .line 91
    .line 92
    sget-object v5, Lwk/i;->d:Lwk/i;

    .line 93
    .line 94
    invoke-static {p1}, Lwk/i$a;->a(Ljava/lang/String;)Lwk/i;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    goto :goto_1

    .line 99
    :cond_3
    move-object p1, v4

    .line 100
    :goto_1
    if-eqz p1, :cond_4

    .line 101
    .line 102
    new-instance v5, Lcom/google/gson/Gson;

    .line 103
    .line 104
    invoke-direct {v5}, Lcom/google/gson/Gson;-><init>()V

    .line 105
    .line 106
    .line 107
    invoke-virtual {p1}, Lwk/i;->A()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v6

    .line 111
    const-class v7, Ljava/util/Map;

    .line 112
    .line 113
    invoke-virtual {v5, v6, v7}, Lcom/google/gson/Gson;->fromJson(Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object v5

    .line 117
    const-string v6, "fromJson(...)"

    .line 118
    .line 119
    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    check-cast v5, Ljava/util/Map;

    .line 123
    .line 124
    const-string v6, "exp"

    .line 125
    .line 126
    invoke-interface {v5, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    move-result-object v5

    .line 130
    goto :goto_2

    .line 131
    :cond_4
    move-object v5, v4

    .line 132
    :goto_2
    instance-of v6, v5, Ljava/lang/Double;

    .line 133
    .line 134
    if-eqz v6, :cond_5

    .line 135
    .line 136
    move-object v6, v5

    .line 137
    check-cast v6, Ljava/lang/Double;

    .line 138
    .line 139
    goto :goto_3

    .line 140
    :cond_5
    move-object v6, v4

    .line 141
    :goto_3
    if-eqz v6, :cond_6

    .line 142
    .line 143
    invoke-virtual {v6}, Ljava/lang/Double;->doubleValue()D

    .line 144
    .line 145
    .line 146
    move-result-wide v6

    .line 147
    double-to-long v6, v6

    .line 148
    goto :goto_4

    .line 149
    :cond_6
    const-wide v6, 0x7fffffffffffffffL

    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    :goto_4
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 155
    .line 156
    .line 157
    move-result-wide v8

    .line 158
    const/16 v10, 0x3e8

    .line 159
    .line 160
    int-to-long v10, v10

    .line 161
    div-long/2addr v8, v10

    .line 162
    const/16 v10, 0xa

    .line 163
    .line 164
    int-to-long v10, v10

    .line 165
    add-long/2addr v8, v10

    .line 166
    cmp-long v6, v6, v8

    .line 167
    .line 168
    if-gez v6, :cond_7

    .line 169
    .line 170
    move v6, v3

    .line 171
    goto :goto_5

    .line 172
    :cond_7
    const/4 v6, 0x0

    .line 173
    :goto_5
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    invoke-static {v5}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 177
    .line 178
    .line 179
    if-eqz v6, :cond_8

    .line 180
    .line 181
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 182
    .line 183
    .line 184
    move-result-object p1

    .line 185
    invoke-virtual {p1}, Llb/b;->g()Lcom/apple/android/music/storeapi/stores/interfaces/EncryptedKeyStoreInterface;

    .line 186
    .line 187
    .line 188
    move-result-object p1

    .line 189
    invoke-interface {p1, v2}, Lcom/apple/android/music/storeapi/stores/interfaces/EncryptedKeyStoreInterface;->removeKey(Ljava/lang/String;)V

    .line 190
    .line 191
    .line 192
    :cond_8
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 193
    .line 194
    .line 195
    move-result-object p1

    .line 196
    invoke-virtual {p1}, Llb/b;->g()Lcom/apple/android/music/storeapi/stores/interfaces/EncryptedKeyStoreInterface;

    .line 197
    .line 198
    .line 199
    move-result-object p1

    .line 200
    invoke-interface {p1, v2}, Lcom/apple/android/music/storeapi/stores/interfaces/EncryptedKeyStoreInterface;->getKey(Ljava/lang/String;)Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object p1

    .line 204
    if-nez p1, :cond_b

    .line 205
    .line 206
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 207
    .line 208
    .line 209
    iput-object p0, v0, Ljb/q;->a:Ljb/s;

    .line 210
    .line 211
    iput-object v2, v0, Ljb/q;->b:Ljava/lang/String;

    .line 212
    .line 213
    iput v3, v0, Ljb/q;->e:I

    .line 214
    .line 215
    new-instance p1, Lzb/e;

    .line 216
    .line 217
    invoke-direct {p1, v3, v4}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 218
    .line 219
    .line 220
    invoke-static {p1, v0}, LPb/e;->b(Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 221
    .line 222
    .line 223
    move-result-object p1

    .line 224
    if-ne p1, v1, :cond_9

    .line 225
    .line 226
    return-object v1

    .line 227
    :cond_9
    move-object v0, p0

    .line 228
    move-object p0, v2

    .line 229
    :goto_6
    check-cast p1, Lcom/apple/android/music/storeapi/model/responses/DeveloperToken;

    .line 230
    .line 231
    if-eqz p1, :cond_a

    .line 232
    .line 233
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/DeveloperToken;->getToken()Ljava/lang/String;

    .line 234
    .line 235
    .line 236
    move-result-object p1

    .line 237
    if-eqz p1, :cond_a

    .line 238
    .line 239
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 240
    .line 241
    .line 242
    move-result-object v1

    .line 243
    invoke-virtual {v1}, Llb/b;->g()Lcom/apple/android/music/storeapi/stores/interfaces/EncryptedKeyStoreInterface;

    .line 244
    .line 245
    .line 246
    move-result-object v1

    .line 247
    invoke-interface {v1, p0, p1}, Lcom/apple/android/music/storeapi/stores/interfaces/EncryptedKeyStoreInterface;->setKey(Ljava/lang/String;Ljava/lang/String;)V

    .line 248
    .line 249
    .line 250
    move-object v4, p1

    .line 251
    :cond_a
    iget-object p0, v0, Ljb/s;->a:Ljava/lang/String;

    .line 252
    .line 253
    return-object v4

    .line 254
    :cond_b
    return-object p1
.end method

.method public final d(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 6

    .line 1
    const-string v0, "Music"

    .line 2
    .line 3
    instance-of v1, p1, Ljb/r;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    move-object v1, p1

    .line 8
    check-cast v1, Ljb/r;

    .line 9
    .line 10
    iget v2, v1, Ljb/r;->c:I

    .line 11
    .line 12
    const/high16 v3, -0x80000000

    .line 13
    .line 14
    and-int v4, v2, v3

    .line 15
    .line 16
    if-eqz v4, :cond_0

    .line 17
    .line 18
    sub-int/2addr v2, v3

    .line 19
    iput v2, v1, Ljb/r;->c:I

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    new-instance v1, Ljb/r;

    .line 23
    .line 24
    invoke-direct {v1, p0, p1}, Ljb/r;-><init>(Ljb/s;Lkotlin/coroutines/Continuation;)V

    .line 25
    .line 26
    .line 27
    :goto_0
    iget-object p1, v1, Ljb/r;->a:Ljava/lang/Object;

    .line 28
    .line 29
    sget-object v2, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 30
    .line 31
    iget v3, v1, Ljb/r;->c:I

    .line 32
    .line 33
    const/4 v4, 0x1

    .line 34
    const/4 v5, 0x2

    .line 35
    if-eqz v3, :cond_3

    .line 36
    .line 37
    if-eq v3, v4, :cond_2

    .line 38
    .line 39
    if-ne v3, v5, :cond_1

    .line 40
    .line 41
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 42
    .line 43
    .line 44
    goto :goto_3

    .line 45
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 46
    .line 47
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 48
    .line 49
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    throw p0

    .line 53
    :cond_2
    :try_start_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 54
    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    :try_start_2
    invoke-virtual {p0}, Ljb/s;->e()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    if-nez p1, :cond_7

    .line 65
    .line 66
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    invoke-virtual {p1}, Llb/a;->b()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    const-string p1, "music"

    .line 74
    .line 75
    invoke-static {v0, p1, v4}, LGj/A;->F(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 76
    .line 77
    .line 78
    move-result p1

    .line 79
    if-eqz p1, :cond_5

    .line 80
    .line 81
    iput v4, v1, Ljb/r;->c:I

    .line 82
    .line 83
    invoke-virtual {p0, v1}, Ljb/s;->a(Lgi/c;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    if-ne p1, v2, :cond_4

    .line 88
    .line 89
    goto :goto_2

    .line 90
    :cond_4
    :goto_1
    check-cast p1, Ljava/lang/String;

    .line 91
    .line 92
    return-object p1

    .line 93
    :cond_5
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    invoke-virtual {p1}, Llb/a;->b()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    const-string p1, "tv"

    .line 101
    .line 102
    invoke-static {v0, p1, v4}, LGj/A;->F(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 103
    .line 104
    .line 105
    move-result p1

    .line 106
    if-eqz p1, :cond_8

    .line 107
    .line 108
    iput v5, v1, Ljb/r;->c:I

    .line 109
    .line 110
    invoke-virtual {p0, v1}, Ljb/s;->b(Lgi/c;)Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    if-ne p1, v2, :cond_6

    .line 115
    .line 116
    :goto_2
    return-object v2

    .line 117
    :cond_6
    :goto_3
    check-cast p1, Ljava/lang/String;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 118
    .line 119
    :cond_7
    return-object p1

    .line 120
    :catch_0
    :cond_8
    const/4 p0, 0x0

    .line 121
    return-object p0
.end method

.method public final e()Ljava/lang/String;
    .locals 3

    .line 1
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Llb/b;->e()Lcom/apple/android/music/storeapi/stores/interfaces/CookieStoreInterface;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-interface {v0}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->dsid()J

    .line 18
    .line 19
    .line 20
    move-result-wide v0

    .line 21
    const-string v2, "media-user-token"

    .line 22
    .line 23
    invoke-interface {p0, v2, v0, v1}, Lcom/apple/android/music/storeapi/stores/interfaces/CookieStoreInterface;->findCookieByName(Ljava/lang/String;J)Lcom/apple/android/music/storeapi/model/Cookie;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    const/4 v0, 0x0

    .line 28
    if-eqz p0, :cond_0

    .line 29
    .line 30
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/Cookie;->expired()Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    const/4 v2, 0x1

    .line 35
    if-ne v1, v2, :cond_0

    .line 36
    .line 37
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/Cookie;->getExpiration()J

    .line 38
    .line 39
    .line 40
    return-object v0

    .line 41
    :cond_0
    if-eqz p0, :cond_1

    .line 42
    .line 43
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/Cookie;->getValue()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    return-object p0

    .line 48
    :cond_1
    return-object v0
.end method
