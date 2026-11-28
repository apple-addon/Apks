.class public final LJ7/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/commerce/billing/network/CommerceApi;
.implements LG7/b$a;


# static fields
.field public static c:Z

.field public static d:LJ7/b;


# instance fields
.field public final a:Landroid/content/Context;

.field public b:Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ7/b;->a:Landroid/content/Context;

    .line 5
    .line 6
    return-void
.end method

.method public static b()J
    .locals 2

    .line 1
    invoke-static {}, LJ3/F;->b()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method


# virtual methods
.method public final a()Ljava/util/HashMap;
    .locals 5

    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {}, LJ7/b;->b()J

    .line 7
    .line 8
    .line 9
    move-result-wide v1

    .line 10
    const-string v3, "X-Dsid"

    .line 11
    .line 12
    invoke-static {v1, v2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v0, v3, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    iget-object v1, p0, LJ7/b;->b:Ljava/lang/String;

    .line 20
    .line 21
    if-nez v1, :cond_0

    .line 22
    .line 23
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 24
    .line 25
    .line 26
    invoke-static {}, Llb/a;->j()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    iput-object v1, p0, LJ7/b;->b:Ljava/lang/String;

    .line 31
    .line 32
    :cond_0
    iget-object p0, p0, LJ7/b;->b:Ljava/lang/String;

    .line 33
    .line 34
    if-eqz p0, :cond_1

    .line 35
    .line 36
    const-string v1, "User-Agent"

    .line 37
    .line 38
    invoke-virtual {v0, v1, p0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    :cond_1
    sget-boolean p0, LJ7/b;->c:Z

    .line 42
    .line 43
    const-string v1, "GooglePlay"

    .line 44
    .line 45
    const-string v2, "x-android-apple-music-source"

    .line 46
    .line 47
    if-eqz p0, :cond_2

    .line 48
    .line 49
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    :cond_2
    :try_start_0
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    invoke-virtual {p0}, Llb/b;->k()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 60
    goto :goto_0

    .line 61
    :catch_0
    move-exception p0

    .line 62
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    const/4 p0, 0x0

    .line 66
    :goto_0
    if-eqz p0, :cond_3

    .line 67
    .line 68
    const-string v3, "X-Apple-Store-Front"

    .line 69
    .line 70
    invoke-virtual {v0, v3, p0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    :cond_3
    sget-boolean p0, LJ7/b;->c:Z

    .line 74
    .line 75
    if-eqz p0, :cond_4

    .line 76
    .line 77
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    invoke-virtual {p0}, Llb/a;->b()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    const/4 p0, 0x1

    .line 85
    const-string v3, "Music"

    .line 86
    .line 87
    const-string v4, "music"

    .line 88
    .line 89
    invoke-static {v3, v4, p0}, LGj/A;->F(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 90
    .line 91
    .line 92
    move-result p0

    .line 93
    if-eqz p0, :cond_4

    .line 94
    .line 95
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    :cond_4
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    return-object v0
.end method

.method public final changeSku(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/commerce/model/CommerceBaseResponse;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p3, LJ7/b$a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, LJ7/b$a;

    .line 7
    .line 8
    iget v1, v0, LJ7/b$a;->d:I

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
    iput v1, v0, LJ7/b$a;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LJ7/b$a;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, LJ7/b$a;-><init>(LJ7/b;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, LJ7/b$a;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LJ7/b$a;->d:I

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
    iget-object p0, v0, LJ7/b$a;->a:Lcom/apple/android/music/commerce/model/CommerceBaseResponse$Companion;

    .line 37
    .line 38
    :try_start_0
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 39
    .line 40
    .line 41
    goto/16 :goto_2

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
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 55
    .line 56
    .line 57
    move-result-object p3

    .line 58
    invoke-virtual {p3}, Llb/b;->d()Lcom/apple/android/music/storeapi/stores/ConfigurationStore;

    .line 59
    .line 60
    .line 61
    move-result-object p3

    .line 62
    invoke-virtual {p3}, Lcom/apple/android/music/storeapi/stores/ConfigurationStore;->lastBagConfig()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 63
    .line 64
    .line 65
    move-result-object p3

    .line 66
    if-eqz p3, :cond_3

    .line 67
    .line 68
    invoke-virtual {p3}, Lcom/apple/android/music/storeapi/model/BagConfig;->getChangeSkuUrl()Landroid/net/Uri;

    .line 69
    .line 70
    .line 71
    move-result-object p3

    .line 72
    goto :goto_1

    .line 73
    :cond_3
    const/4 p3, 0x0

    .line 74
    :goto_1
    invoke-static {p3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p3

    .line 78
    invoke-static {}, LJ7/b;->b()J

    .line 79
    .line 80
    .line 81
    new-instance v2, Ljava/util/HashMap;

    .line 82
    .line 83
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 84
    .line 85
    .line 86
    iget-object v4, p0, LJ7/b;->a:Landroid/content/Context;

    .line 87
    .line 88
    invoke-virtual {v4}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v4

    .line 92
    const-string v5, "packageName"

    .line 93
    .line 94
    invoke-virtual {v2, v5, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    const-string v4, ""

    .line 98
    .line 99
    if-nez p1, :cond_4

    .line 100
    .line 101
    move-object p1, v4

    .line 102
    :cond_4
    const-string v5, "originalSkuId"

    .line 103
    .line 104
    invoke-virtual {v2, v5, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    if-nez p2, :cond_5

    .line 108
    .line 109
    move-object p2, v4

    .line 110
    :cond_5
    const-string p1, "newSkuId"

    .line 111
    .line 112
    invoke-virtual {v2, p1, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    :try_start_1
    sget-object p1, Lcom/apple/android/music/commerce/model/CommerceBaseResponse;->Companion:Lcom/apple/android/music/commerce/model/CommerceBaseResponse$Companion;

    .line 116
    .line 117
    new-instance p2, Ltb/c$a;

    .line 118
    .line 119
    invoke-direct {p2}, Ltb/c$a;-><init>()V

    .line 120
    .line 121
    .line 122
    invoke-virtual {p2, p3}, Ltb/c$a;->f(Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {p0}, LJ7/b;->a()Ljava/util/HashMap;

    .line 126
    .line 127
    .line 128
    move-result-object p0

    .line 129
    invoke-virtual {p2, p0}, Ltb/c$a;->d(Ljava/util/Map;)V

    .line 130
    .line 131
    .line 132
    const/4 p0, 0x0

    .line 133
    iput-boolean p0, p2, Ltb/c$a;->b:Z

    .line 134
    .line 135
    sget-object p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->POST:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 136
    .line 137
    invoke-virtual {p2, p0}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 138
    .line 139
    .line 140
    new-instance p0, Lcom/google/gson/Gson;

    .line 141
    .line 142
    invoke-direct {p0}, Lcom/google/gson/Gson;-><init>()V

    .line 143
    .line 144
    .line 145
    invoke-virtual {p0, v2}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object p0

    .line 149
    const-string p3, "toJson(...)"

    .line 150
    .line 151
    invoke-static {p0, p3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    sget-object p3, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 155
    .line 156
    invoke-virtual {p0, p3}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 157
    .line 158
    .line 159
    move-result-object p0

    .line 160
    const-string p3, "getBytes(...)"

    .line 161
    .line 162
    invoke-static {p0, p3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 163
    .line 164
    .line 165
    invoke-virtual {p2, p0}, Ltb/c$a;->b([B)V

    .line 166
    .line 167
    .line 168
    invoke-virtual {p2}, Ltb/c$a;->a()Ltb/b;

    .line 169
    .line 170
    .line 171
    move-result-object p0

    .line 172
    iput-object p1, v0, LJ7/b$a;->a:Lcom/apple/android/music/commerce/model/CommerceBaseResponse$Companion;

    .line 173
    .line 174
    iput v3, v0, LJ7/b$a;->d:I

    .line 175
    .line 176
    invoke-static {p0, v0}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 177
    .line 178
    .line 179
    move-result-object p3

    .line 180
    if-ne p3, v1, :cond_6

    .line 181
    .line 182
    return-object v1

    .line 183
    :cond_6
    move-object p0, p1

    .line 184
    :goto_2
    check-cast p3, Ltb/f;

    .line 185
    .line 186
    invoke-static {p3}, LH1/n;->i(Ltb/f;)V

    .line 187
    .line 188
    .line 189
    invoke-virtual {p0, p3}, Lcom/apple/android/music/commerce/model/CommerceBaseResponse$Companion;->toCommerceBaseResponse(Ltb/f;)Lcom/apple/android/music/commerce/model/CommerceBaseResponse;

    .line 190
    .line 191
    .line 192
    move-result-object p0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 193
    return-object p0

    .line 194
    :catch_0
    move-exception p0

    .line 195
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    new-instance p0, Lcom/apple/android/music/commerce/model/CommerceBaseResponse;

    .line 199
    .line 200
    invoke-direct {p0}, Lcom/apple/android/music/commerce/model/CommerceBaseResponse;-><init>()V

    .line 201
    .line 202
    .line 203
    new-instance p1, LJ7/c;

    .line 204
    .line 205
    const/16 p2, -0x3e8

    .line 206
    .line 207
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 208
    .line 209
    .line 210
    move-result-object p3

    .line 211
    invoke-static {p2}, LN5/b0;->m(I)Ljava/lang/String;

    .line 212
    .line 213
    .line 214
    move-result-object v0

    .line 215
    invoke-static {p2}, LN5/b0;->e(I)Ljava/lang/String;

    .line 216
    .line 217
    .line 218
    move-result-object p2

    .line 219
    const/4 v1, 0x5

    .line 220
    invoke-direct {p1, p3, v0, p2, v1}, LJ7/c;-><init>(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;I)V

    .line 221
    .line 222
    .line 223
    filled-new-array {p1}, [LJ7/c;

    .line 224
    .line 225
    .line 226
    move-result-object p1

    .line 227
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/model/CommerceBaseResponse;->setErrors([LJ7/c;)V

    .line 228
    .line 229
    .line 230
    return-object p0
.end method

.method public final getOffers(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/commerce/model/CommerceOffersResponse;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p1, LJ7/b$b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, LJ7/b$b;

    .line 7
    .line 8
    iget v1, v0, LJ7/b$b;->d:I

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
    iput v1, v0, LJ7/b$b;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LJ7/b$b;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, LJ7/b$b;-><init>(LJ7/b;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, LJ7/b$b;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LJ7/b$b;->d:I

    .line 30
    .line 31
    const/4 v3, 0x5

    .line 32
    const/16 v4, -0x3e8

    .line 33
    .line 34
    const/4 v5, 0x0

    .line 35
    const/4 v6, 0x1

    .line 36
    if-eqz v2, :cond_2

    .line 37
    .line 38
    if-ne v2, v6, :cond_1

    .line 39
    .line 40
    iget-object p0, v0, LJ7/b$b;->a:Lcom/apple/android/music/commerce/model/CommerceOffersResponse$Companion;

    .line 41
    .line 42
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 43
    .line 44
    .line 45
    goto :goto_2

    .line 46
    :catch_0
    move-exception p0

    .line 47
    goto/16 :goto_3

    .line 48
    .line 49
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 50
    .line 51
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 52
    .line 53
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw p0

    .line 57
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    invoke-virtual {p1}, Llb/b;->k()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    invoke-virtual {p1}, Llb/b;->d()Lcom/apple/android/music/storeapi/stores/ConfigurationStore;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/stores/ConfigurationStore;->lastBagConfig()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    if-eqz p1, :cond_3

    .line 80
    .line 81
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/BagConfig;->getMusicOffersUrl()Landroid/net/Uri;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    goto :goto_1

    .line 86
    :cond_3
    move-object p1, v5

    .line 87
    :goto_1
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    :try_start_1
    sget-object v2, Lcom/apple/android/music/commerce/model/CommerceOffersResponse;->Companion:Lcom/apple/android/music/commerce/model/CommerceOffersResponse$Companion;

    .line 92
    .line 93
    new-instance v7, Ltb/c$a;

    .line 94
    .line 95
    invoke-direct {v7}, Ltb/c$a;-><init>()V

    .line 96
    .line 97
    .line 98
    invoke-virtual {v7, p1}, Ltb/c$a;->f(Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {p0}, LJ7/b;->a()Ljava/util/HashMap;

    .line 102
    .line 103
    .line 104
    move-result-object p0

    .line 105
    invoke-virtual {v7, p0}, Ltb/c$a;->d(Ljava/util/Map;)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {v7}, Ltb/c$a;->a()Ltb/b;

    .line 109
    .line 110
    .line 111
    move-result-object p0

    .line 112
    iput-object v2, v0, LJ7/b$b;->a:Lcom/apple/android/music/commerce/model/CommerceOffersResponse$Companion;

    .line 113
    .line 114
    iput v6, v0, LJ7/b$b;->d:I

    .line 115
    .line 116
    invoke-static {p0, v0}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    if-ne p1, v1, :cond_4

    .line 121
    .line 122
    return-object v1

    .line 123
    :cond_4
    move-object p0, v2

    .line 124
    :goto_2
    check-cast p1, Ltb/f;

    .line 125
    .line 126
    invoke-static {p1}, LH1/n;->i(Ltb/f;)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/model/CommerceOffersResponse$Companion;->toCommerceOffersResponse(Ltb/f;)Lcom/apple/android/music/commerce/model/CommerceOffersResponse;

    .line 130
    .line 131
    .line 132
    move-result-object p0

    .line 133
    if-nez p0, :cond_5

    .line 134
    .line 135
    new-instance p0, Lcom/apple/android/music/commerce/model/CommerceOffersResponse;

    .line 136
    .line 137
    invoke-direct {p0}, Lcom/apple/android/music/commerce/model/CommerceOffersResponse;-><init>()V

    .line 138
    .line 139
    .line 140
    new-instance p1, LJ7/c;

    .line 141
    .line 142
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 143
    .line 144
    .line 145
    move-result-object v0

    .line 146
    invoke-static {v4}, LN5/b0;->m(I)Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v1

    .line 150
    invoke-static {v4}, LN5/b0;->e(I)Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v2

    .line 154
    invoke-direct {p1, v0, v1, v2, v3}, LJ7/c;-><init>(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;I)V

    .line 155
    .line 156
    .line 157
    filled-new-array {p1}, [LJ7/c;

    .line 158
    .line 159
    .line 160
    move-result-object p1

    .line 161
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/model/CommerceBaseResponse;->setErrors([LJ7/c;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 162
    .line 163
    .line 164
    :cond_5
    return-object p0

    .line 165
    :goto_3
    instance-of p1, p0, Ltb/g;

    .line 166
    .line 167
    if-eqz p1, :cond_6

    .line 168
    .line 169
    move-object v5, p0

    .line 170
    check-cast v5, Ltb/g;

    .line 171
    .line 172
    :cond_6
    if-eqz v5, :cond_7

    .line 173
    .line 174
    iget v4, v5, Ltb/g;->a:I

    .line 175
    .line 176
    :cond_7
    new-instance p0, Lcom/apple/android/music/commerce/model/CommerceOffersResponse;

    .line 177
    .line 178
    invoke-direct {p0}, Lcom/apple/android/music/commerce/model/CommerceOffersResponse;-><init>()V

    .line 179
    .line 180
    .line 181
    new-instance p1, LJ7/c;

    .line 182
    .line 183
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 184
    .line 185
    .line 186
    move-result-object v0

    .line 187
    invoke-static {v4}, LN5/b0;->m(I)Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object v1

    .line 191
    invoke-static {v4}, LN5/b0;->e(I)Ljava/lang/String;

    .line 192
    .line 193
    .line 194
    move-result-object v2

    .line 195
    invoke-direct {p1, v0, v1, v2, v3}, LJ7/c;-><init>(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;I)V

    .line 196
    .line 197
    .line 198
    filled-new-array {p1}, [LJ7/c;

    .line 199
    .line 200
    .line 201
    move-result-object p1

    .line 202
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/model/CommerceBaseResponse;->setErrors([LJ7/c;)V

    .line 203
    .line 204
    .line 205
    return-object p0
.end method

.method public final getRedeemCodeDetails(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Z",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p3, LJ7/b$c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, LJ7/b$c;

    .line 7
    .line 8
    iget v1, v0, LJ7/b$c;->d:I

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
    iput v1, v0, LJ7/b$c;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LJ7/b$c;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, LJ7/b$c;-><init>(LJ7/b;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, LJ7/b$c;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LJ7/b$c;->d:I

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
    iget-object p0, v0, LJ7/b$c;->a:Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse$Companion;

    .line 37
    .line 38
    :try_start_0
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 39
    .line 40
    .line 41
    goto :goto_2

    .line 42
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    .line 46
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p0

    .line 50
    :cond_2
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    if-eqz p2, :cond_3

    .line 54
    .line 55
    const-string p2, "PreRedeem"

    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_3
    const-string p2, "PostRedeem"

    .line 59
    .line 60
    :goto_1
    new-instance p3, Ljava/util/HashMap;

    .line 61
    .line 62
    invoke-direct {p3}, Ljava/util/HashMap;-><init>()V

    .line 63
    .line 64
    .line 65
    const-string v2, "code"

    .line 66
    .line 67
    invoke-virtual {p3, v2, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    const-string p1, "requestType"

    .line 71
    .line 72
    invoke-virtual {p3, p1, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    :try_start_1
    sget-object p1, Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;->Companion:Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse$Companion;

    .line 76
    .line 77
    new-instance p2, Ltb/c$a;

    .line 78
    .line 79
    invoke-direct {p2}, Ltb/c$a;-><init>()V

    .line 80
    .line 81
    .line 82
    const-string v2, "codeDetails"

    .line 83
    .line 84
    iput-object v2, p2, Ltb/c$a;->a:Ljava/lang/String;

    .line 85
    .line 86
    invoke-virtual {p0}, LJ7/b;->a()Ljava/util/HashMap;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    invoke-virtual {p2, p0}, Ltb/c$a;->d(Ljava/util/Map;)V

    .line 91
    .line 92
    .line 93
    const-string p0, "Content-Type"

    .line 94
    .line 95
    const-string v2, "application/json"

    .line 96
    .line 97
    invoke-virtual {p2, p0, v2}, Ltb/c$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    sget-object p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->POST:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 101
    .line 102
    invoke-virtual {p2, p0}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 103
    .line 104
    .line 105
    new-instance p0, Lcom/google/gson/Gson;

    .line 106
    .line 107
    invoke-direct {p0}, Lcom/google/gson/Gson;-><init>()V

    .line 108
    .line 109
    .line 110
    invoke-virtual {p0, p3}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object p0

    .line 114
    const-string p3, "toJson(...)"

    .line 115
    .line 116
    invoke-static {p0, p3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    sget-object p3, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 120
    .line 121
    invoke-virtual {p0, p3}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 122
    .line 123
    .line 124
    move-result-object p0

    .line 125
    const-string p3, "getBytes(...)"

    .line 126
    .line 127
    invoke-static {p0, p3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {p2, p0}, Ltb/c$a;->b([B)V

    .line 131
    .line 132
    .line 133
    invoke-virtual {p2}, Ltb/c$a;->a()Ltb/b;

    .line 134
    .line 135
    .line 136
    move-result-object p0

    .line 137
    iput-object p1, v0, LJ7/b$c;->a:Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse$Companion;

    .line 138
    .line 139
    iput v3, v0, LJ7/b$c;->d:I

    .line 140
    .line 141
    invoke-static {p0, v0}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object p3

    .line 145
    if-ne p3, v1, :cond_4

    .line 146
    .line 147
    return-object v1

    .line 148
    :cond_4
    move-object p0, p1

    .line 149
    :goto_2
    check-cast p3, Ltb/f;

    .line 150
    .line 151
    invoke-virtual {p0, p3}, Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse$Companion;->toRedeemCodeDetailsResponse(Ltb/f;)Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;

    .line 152
    .line 153
    .line 154
    move-result-object p0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 155
    return-object p0

    .line 156
    :catch_0
    new-instance p0, Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;

    .line 157
    .line 158
    invoke-direct {p0}, Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;-><init>()V

    .line 159
    .line 160
    .line 161
    new-instance p1, LJ7/c;

    .line 162
    .line 163
    const/16 p2, -0x3e8

    .line 164
    .line 165
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 166
    .line 167
    .line 168
    move-result-object p3

    .line 169
    invoke-static {p2}, LN5/b0;->m(I)Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object v0

    .line 173
    invoke-static {p2}, LN5/b0;->e(I)Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object p2

    .line 177
    const/4 v1, 0x5

    .line 178
    invoke-direct {p1, p3, v0, p2, v1}, LJ7/c;-><init>(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;I)V

    .line 179
    .line 180
    .line 181
    filled-new-array {p1}, [LJ7/c;

    .line 182
    .line 183
    .line 184
    move-result-object p1

    .line 185
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/model/CommerceBaseResponse;->setErrors([LJ7/c;)V

    .line 186
    .line 187
    .line 188
    return-object p0
.end method

.method public final getTpToken(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/commerce/model/TpTokenResponse;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p3, LJ7/b$d;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, LJ7/b$d;

    .line 7
    .line 8
    iget v1, v0, LJ7/b$d;->d:I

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
    iput v1, v0, LJ7/b$d;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LJ7/b$d;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, LJ7/b$d;-><init>(LJ7/b;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, LJ7/b$d;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LJ7/b$d;->d:I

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
    iget-object p0, v0, LJ7/b$d;->a:Lcom/apple/android/music/commerce/model/TpTokenResponse$Companion;

    .line 37
    .line 38
    :try_start_0
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    .line 46
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p0

    .line 50
    :cond_2
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    invoke-static {}, LJ7/b;->b()J

    .line 54
    .line 55
    .line 56
    new-instance p3, Ljava/util/HashMap;

    .line 57
    .line 58
    invoke-direct {p3}, Ljava/util/HashMap;-><init>()V

    .line 59
    .line 60
    .line 61
    const-string v2, "id"

    .line 62
    .line 63
    invoke-virtual {p3, v2, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    const-string p1, "sig"

    .line 67
    .line 68
    invoke-virtual {p3, p1, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    :try_start_1
    sget-object p1, Lcom/apple/android/music/commerce/model/TpTokenResponse;->Companion:Lcom/apple/android/music/commerce/model/TpTokenResponse$Companion;

    .line 72
    .line 73
    new-instance p2, Ltb/c$a;

    .line 74
    .line 75
    invoke-direct {p2}, Ltb/c$a;-><init>()V

    .line 76
    .line 77
    .line 78
    const-string v2, "tpToken"

    .line 79
    .line 80
    iput-object v2, p2, Ltb/c$a;->a:Ljava/lang/String;

    .line 81
    .line 82
    invoke-virtual {p0}, LJ7/b;->a()Ljava/util/HashMap;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    invoke-virtual {p2, p0}, Ltb/c$a;->d(Ljava/util/Map;)V

    .line 87
    .line 88
    .line 89
    sget-object p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->POST:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 90
    .line 91
    invoke-virtual {p2, p0}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 92
    .line 93
    .line 94
    new-instance p0, Lcom/google/gson/Gson;

    .line 95
    .line 96
    invoke-direct {p0}, Lcom/google/gson/Gson;-><init>()V

    .line 97
    .line 98
    .line 99
    invoke-virtual {p0, p3}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object p0

    .line 103
    const-string p3, "toJson(...)"

    .line 104
    .line 105
    invoke-static {p0, p3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    sget-object p3, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 109
    .line 110
    invoke-virtual {p0, p3}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 111
    .line 112
    .line 113
    move-result-object p0

    .line 114
    const-string p3, "getBytes(...)"

    .line 115
    .line 116
    invoke-static {p0, p3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {p2, p0}, Ltb/c$a;->b([B)V

    .line 120
    .line 121
    .line 122
    invoke-virtual {p2}, Ltb/c$a;->a()Ltb/b;

    .line 123
    .line 124
    .line 125
    move-result-object p0

    .line 126
    iput-object p1, v0, LJ7/b$d;->a:Lcom/apple/android/music/commerce/model/TpTokenResponse$Companion;

    .line 127
    .line 128
    iput v3, v0, LJ7/b$d;->d:I

    .line 129
    .line 130
    invoke-static {p0, v0}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object p3

    .line 134
    if-ne p3, v1, :cond_3

    .line 135
    .line 136
    return-object v1

    .line 137
    :cond_3
    move-object p0, p1

    .line 138
    :goto_1
    check-cast p3, Ltb/f;

    .line 139
    .line 140
    invoke-virtual {p0, p3}, Lcom/apple/android/music/commerce/model/TpTokenResponse$Companion;->toTpTokenResponse(Ltb/f;)Lcom/apple/android/music/commerce/model/TpTokenResponse;

    .line 141
    .line 142
    .line 143
    move-result-object p0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 144
    return-object p0

    .line 145
    :catch_0
    new-instance p0, Lcom/apple/android/music/commerce/model/TpTokenResponse;

    .line 146
    .line 147
    invoke-direct {p0}, Lcom/apple/android/music/commerce/model/TpTokenResponse;-><init>()V

    .line 148
    .line 149
    .line 150
    new-instance p1, LJ7/c;

    .line 151
    .line 152
    const/16 p2, -0x3e8

    .line 153
    .line 154
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 155
    .line 156
    .line 157
    move-result-object p3

    .line 158
    invoke-static {p2}, LN5/b0;->m(I)Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    invoke-static {p2}, LN5/b0;->e(I)Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object p2

    .line 166
    const/4 v1, 0x5

    .line 167
    invoke-direct {p1, p3, v0, p2, v1}, LJ7/c;-><init>(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;I)V

    .line 168
    .line 169
    .line 170
    filled-new-array {p1}, [LJ7/c;

    .line 171
    .line 172
    .line 173
    move-result-object p1

    .line 174
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/model/CommerceBaseResponse;->setErrors([LJ7/c;)V

    .line 175
    .line 176
    .line 177
    return-object p0
.end method

.method public final isUserRestrictedAccount(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/commerce/model/SecurityTypeResponse;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p1, LJ7/b$e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, LJ7/b$e;

    .line 7
    .line 8
    iget v1, v0, LJ7/b$e;->d:I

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
    iput v1, v0, LJ7/b$e;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LJ7/b$e;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, LJ7/b$e;-><init>(LJ7/b;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, LJ7/b$e;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LJ7/b$e;->d:I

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
    iget-object p0, v0, LJ7/b$e;->a:Lcom/apple/android/music/commerce/model/SecurityTypeResponse$Companion;

    .line 37
    .line 38
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    .line 46
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p0

    .line 50
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    :try_start_1
    sget-object p1, Lcom/apple/android/music/commerce/model/SecurityTypeResponse;->Companion:Lcom/apple/android/music/commerce/model/SecurityTypeResponse$Companion;

    .line 54
    .line 55
    new-instance v2, Ltb/c$a;

    .line 56
    .line 57
    invoke-direct {v2}, Ltb/c$a;-><init>()V

    .line 58
    .line 59
    .line 60
    const-string v4, "accountSecurityType"

    .line 61
    .line 62
    iput-object v4, v2, Ltb/c$a;->a:Ljava/lang/String;

    .line 63
    .line 64
    invoke-virtual {p0}, LJ7/b;->a()Ljava/util/HashMap;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    invoke-virtual {v2, p0}, Ltb/c$a;->d(Ljava/util/Map;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v2}, Ltb/c$a;->a()Ltb/b;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    iput-object p1, v0, LJ7/b$e;->a:Lcom/apple/android/music/commerce/model/SecurityTypeResponse$Companion;

    .line 76
    .line 77
    iput v3, v0, LJ7/b$e;->d:I

    .line 78
    .line 79
    invoke-static {p0, v0}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    if-ne p0, v1, :cond_3

    .line 84
    .line 85
    return-object v1

    .line 86
    :cond_3
    move-object v5, p1

    .line 87
    move-object p1, p0

    .line 88
    move-object p0, v5

    .line 89
    :goto_1
    check-cast p1, Ltb/f;

    .line 90
    .line 91
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/model/SecurityTypeResponse$Companion;->toSecurityTypeResponse(Ltb/f;)Lcom/apple/android/music/commerce/model/SecurityTypeResponse;

    .line 92
    .line 93
    .line 94
    move-result-object p0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 95
    return-object p0

    .line 96
    :catch_0
    move-exception p0

    .line 97
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    new-instance p0, Lcom/apple/android/music/commerce/model/SecurityTypeResponse;

    .line 101
    .line 102
    invoke-direct {p0}, Lcom/apple/android/music/commerce/model/SecurityTypeResponse;-><init>()V

    .line 103
    .line 104
    .line 105
    new-instance p1, LJ7/c;

    .line 106
    .line 107
    const/16 v0, -0x3e8

    .line 108
    .line 109
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    invoke-static {v0}, LN5/b0;->m(I)Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v2

    .line 117
    invoke-static {v0}, LN5/b0;->e(I)Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    const/4 v3, 0x5

    .line 122
    invoke-direct {p1, v1, v2, v0, v3}, LJ7/c;-><init>(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;I)V

    .line 123
    .line 124
    .line 125
    filled-new-array {p1}, [LJ7/c;

    .line 126
    .line 127
    .line 128
    move-result-object p1

    .line 129
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/model/CommerceBaseResponse;->setErrors([LJ7/c;)V

    .line 130
    .line 131
    .line 132
    return-object p0
.end method

.method public final redeemCodeSrv(Ljava/lang/String;Ljava/util/HashMap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/commerce/model/RedeemCodeSrvResponse;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of p1, p3, LJ7/b$f;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    move-object p1, p3

    .line 6
    check-cast p1, LJ7/b$f;

    .line 7
    .line 8
    iget v0, p1, LJ7/b$f;->d:I

    .line 9
    .line 10
    const/high16 v1, -0x80000000

    .line 11
    .line 12
    and-int v2, v0, v1

    .line 13
    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    sub-int/2addr v0, v1

    .line 17
    iput v0, p1, LJ7/b$f;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance p1, LJ7/b$f;

    .line 21
    .line 22
    invoke-direct {p1, p0, p3}, LJ7/b$f;-><init>(LJ7/b;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, p1, LJ7/b$f;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, p1, LJ7/b$f;->d:I

    .line 30
    .line 31
    const/4 v2, 0x5

    .line 32
    const/16 v3, -0x3e8

    .line 33
    .line 34
    const/4 v4, 0x1

    .line 35
    if-eqz v1, :cond_2

    .line 36
    .line 37
    if-ne v1, v4, :cond_1

    .line 38
    .line 39
    iget-object p0, p1, LJ7/b$f;->a:Lcom/apple/android/music/commerce/model/RedeemCodeSrvResponse$Companion;

    .line 40
    .line 41
    :try_start_0
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 42
    .line 43
    .line 44
    goto :goto_2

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
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 57
    .line 58
    .line 59
    move-result-object p3

    .line 60
    invoke-virtual {p3}, Llb/b;->d()Lcom/apple/android/music/storeapi/stores/ConfigurationStore;

    .line 61
    .line 62
    .line 63
    move-result-object p3

    .line 64
    invoke-virtual {p3}, Lcom/apple/android/music/storeapi/stores/ConfigurationStore;->lastBagConfig()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 65
    .line 66
    .line 67
    move-result-object p3

    .line 68
    if-eqz p3, :cond_3

    .line 69
    .line 70
    invoke-virtual {p3}, Lcom/apple/android/music/storeapi/model/BagConfig;->getRedeemCodeSrvUrl()Landroid/net/Uri;

    .line 71
    .line 72
    .line 73
    move-result-object p3

    .line 74
    if-eqz p3, :cond_3

    .line 75
    .line 76
    invoke-virtual {p3}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object p3

    .line 80
    goto :goto_1

    .line 81
    :cond_3
    const/4 p3, 0x0

    .line 82
    :goto_1
    if-eqz p3, :cond_5

    .line 83
    .line 84
    :try_start_1
    sget-object v1, Lcom/apple/android/music/commerce/model/RedeemCodeSrvResponse;->Companion:Lcom/apple/android/music/commerce/model/RedeemCodeSrvResponse$Companion;

    .line 85
    .line 86
    new-instance v5, Ltb/c$a;

    .line 87
    .line 88
    invoke-direct {v5}, Ltb/c$a;-><init>()V

    .line 89
    .line 90
    .line 91
    invoke-virtual {v5, p3}, Ltb/c$a;->f(Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {p0}, LJ7/b;->a()Ljava/util/HashMap;

    .line 95
    .line 96
    .line 97
    move-result-object p0

    .line 98
    invoke-virtual {v5, p0}, Ltb/c$a;->d(Ljava/util/Map;)V

    .line 99
    .line 100
    .line 101
    const-string p0, "Content-Type"

    .line 102
    .line 103
    const-string p3, "application/json"

    .line 104
    .line 105
    invoke-virtual {v5, p0, p3}, Ltb/c$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    sget-object p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->POST:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 109
    .line 110
    invoke-virtual {v5, p0}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 111
    .line 112
    .line 113
    new-instance p0, Lcom/google/gson/Gson;

    .line 114
    .line 115
    invoke-direct {p0}, Lcom/google/gson/Gson;-><init>()V

    .line 116
    .line 117
    .line 118
    invoke-virtual {p0, p2}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object p0

    .line 122
    const-string p2, "toJson(...)"

    .line 123
    .line 124
    invoke-static {p0, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    sget-object p2, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 128
    .line 129
    invoke-virtual {p0, p2}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 130
    .line 131
    .line 132
    move-result-object p0

    .line 133
    const-string p2, "getBytes(...)"

    .line 134
    .line 135
    invoke-static {p0, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 136
    .line 137
    .line 138
    invoke-virtual {v5, p0}, Ltb/c$a;->b([B)V

    .line 139
    .line 140
    .line 141
    invoke-virtual {v5}, Ltb/c$a;->a()Ltb/b;

    .line 142
    .line 143
    .line 144
    move-result-object p0

    .line 145
    iput-object v1, p1, LJ7/b$f;->a:Lcom/apple/android/music/commerce/model/RedeemCodeSrvResponse$Companion;

    .line 146
    .line 147
    iput v4, p1, LJ7/b$f;->d:I

    .line 148
    .line 149
    invoke-static {p0, p1}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 150
    .line 151
    .line 152
    move-result-object p3

    .line 153
    if-ne p3, v0, :cond_4

    .line 154
    .line 155
    return-object v0

    .line 156
    :cond_4
    move-object p0, v1

    .line 157
    :goto_2
    check-cast p3, Ltb/f;

    .line 158
    .line 159
    invoke-virtual {p0, p3}, Lcom/apple/android/music/commerce/model/RedeemCodeSrvResponse$Companion;->toRedeemCodeSrvResponse(Ltb/f;)Lcom/apple/android/music/commerce/model/RedeemCodeSrvResponse;

    .line 160
    .line 161
    .line 162
    move-result-object p0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 163
    return-object p0

    .line 164
    :catch_0
    new-instance p0, Lcom/apple/android/music/commerce/model/RedeemCodeSrvResponse;

    .line 165
    .line 166
    invoke-direct {p0}, Lcom/apple/android/music/commerce/model/RedeemCodeSrvResponse;-><init>()V

    .line 167
    .line 168
    .line 169
    new-instance p1, LJ7/c;

    .line 170
    .line 171
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 172
    .line 173
    .line 174
    move-result-object p2

    .line 175
    invoke-static {v3}, LN5/b0;->m(I)Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object p3

    .line 179
    invoke-static {v3}, LN5/b0;->e(I)Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object v0

    .line 183
    invoke-direct {p1, p2, p3, v0, v2}, LJ7/c;-><init>(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;I)V

    .line 184
    .line 185
    .line 186
    filled-new-array {p1}, [LJ7/c;

    .line 187
    .line 188
    .line 189
    move-result-object p1

    .line 190
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/model/CommerceBaseResponse;->setErrors([LJ7/c;)V

    .line 191
    .line 192
    .line 193
    return-object p0

    .line 194
    :cond_5
    new-instance p0, Lcom/apple/android/music/commerce/model/RedeemCodeSrvResponse;

    .line 195
    .line 196
    invoke-direct {p0}, Lcom/apple/android/music/commerce/model/RedeemCodeSrvResponse;-><init>()V

    .line 197
    .line 198
    .line 199
    new-instance p1, LJ7/c;

    .line 200
    .line 201
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 202
    .line 203
    .line 204
    move-result-object p2

    .line 205
    invoke-static {v3}, LN5/b0;->m(I)Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object p3

    .line 209
    invoke-static {v3}, LN5/b0;->e(I)Ljava/lang/String;

    .line 210
    .line 211
    .line 212
    move-result-object v0

    .line 213
    invoke-direct {p1, p2, p3, v0, v2}, LJ7/c;-><init>(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;I)V

    .line 214
    .line 215
    .line 216
    filled-new-array {p1}, [LJ7/c;

    .line 217
    .line 218
    .line 219
    move-result-object p1

    .line 220
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/model/CommerceBaseResponse;->setErrors([LJ7/c;)V

    .line 221
    .line 222
    .line 223
    return-object p0
.end method

.method public final redeemOffer(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/commerce/model/IAPRedeemCodeResponse;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, LJ7/b$g;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, LJ7/b$g;

    .line 7
    .line 8
    iget v1, v0, LJ7/b$g;->d:I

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
    iput v1, v0, LJ7/b$g;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LJ7/b$g;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, LJ7/b$g;-><init>(LJ7/b;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, LJ7/b$g;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LJ7/b$g;->d:I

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
    iget-object p0, v0, LJ7/b$g;->a:Lcom/apple/android/music/commerce/model/IAPRedeemCodeResponse$Companion;

    .line 37
    .line 38
    :try_start_0
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 39
    .line 40
    .line 41
    goto/16 :goto_2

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
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 55
    .line 56
    .line 57
    move-result-object p2

    .line 58
    invoke-virtual {p2}, Llb/b;->d()Lcom/apple/android/music/storeapi/stores/ConfigurationStore;

    .line 59
    .line 60
    .line 61
    move-result-object p2

    .line 62
    invoke-virtual {p2}, Lcom/apple/android/music/storeapi/stores/ConfigurationStore;->lastBagConfig()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 63
    .line 64
    .line 65
    move-result-object p2

    .line 66
    if-eqz p2, :cond_3

    .line 67
    .line 68
    invoke-virtual {p2}, Lcom/apple/android/music/storeapi/model/BagConfig;->getRedeemOfferUrl()Landroid/net/Uri;

    .line 69
    .line 70
    .line 71
    move-result-object p2

    .line 72
    goto :goto_1

    .line 73
    :cond_3
    const/4 p2, 0x0

    .line 74
    :goto_1
    invoke-static {p2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p2

    .line 78
    iget-object v2, p0, LJ7/b;->a:Landroid/content/Context;

    .line 79
    .line 80
    invoke-virtual {v2}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    new-instance v4, Ljava/util/HashMap;

    .line 84
    .line 85
    invoke-direct {v4}, Ljava/util/HashMap;-><init>()V

    .line 86
    .line 87
    .line 88
    const-string v5, "code"

    .line 89
    .line 90
    invoke-virtual {v4, v5, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    invoke-virtual {v2}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    if-nez p1, :cond_4

    .line 98
    .line 99
    const-string p1, ""

    .line 100
    .line 101
    :cond_4
    const-string v2, "packageName"

    .line 102
    .line 103
    invoke-virtual {v4, v2, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    :try_start_1
    sget-object p1, Lcom/apple/android/music/commerce/model/IAPRedeemCodeResponse;->Companion:Lcom/apple/android/music/commerce/model/IAPRedeemCodeResponse$Companion;

    .line 107
    .line 108
    new-instance v2, Ltb/c$a;

    .line 109
    .line 110
    invoke-direct {v2}, Ltb/c$a;-><init>()V

    .line 111
    .line 112
    .line 113
    invoke-virtual {v2, p2}, Ltb/c$a;->f(Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {p0}, LJ7/b;->a()Ljava/util/HashMap;

    .line 117
    .line 118
    .line 119
    move-result-object p0

    .line 120
    invoke-virtual {v2, p0}, Ltb/c$a;->d(Ljava/util/Map;)V

    .line 121
    .line 122
    .line 123
    const-string p0, "Content-Type"

    .line 124
    .line 125
    const-string p2, "application/json"

    .line 126
    .line 127
    invoke-virtual {v2, p0, p2}, Ltb/c$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    sget-object p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->POST:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 131
    .line 132
    invoke-virtual {v2, p0}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 133
    .line 134
    .line 135
    new-instance p0, Lcom/google/gson/Gson;

    .line 136
    .line 137
    invoke-direct {p0}, Lcom/google/gson/Gson;-><init>()V

    .line 138
    .line 139
    .line 140
    invoke-virtual {p0, v4}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object p0

    .line 144
    const-string p2, "toJson(...)"

    .line 145
    .line 146
    invoke-static {p0, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 147
    .line 148
    .line 149
    sget-object p2, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 150
    .line 151
    invoke-virtual {p0, p2}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 152
    .line 153
    .line 154
    move-result-object p0

    .line 155
    const-string p2, "getBytes(...)"

    .line 156
    .line 157
    invoke-static {p0, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 158
    .line 159
    .line 160
    invoke-virtual {v2, p0}, Ltb/c$a;->b([B)V

    .line 161
    .line 162
    .line 163
    invoke-virtual {v2}, Ltb/c$a;->a()Ltb/b;

    .line 164
    .line 165
    .line 166
    move-result-object p0

    .line 167
    iput-object p1, v0, LJ7/b$g;->a:Lcom/apple/android/music/commerce/model/IAPRedeemCodeResponse$Companion;

    .line 168
    .line 169
    iput v3, v0, LJ7/b$g;->d:I

    .line 170
    .line 171
    invoke-static {p0, v0}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 172
    .line 173
    .line 174
    move-result-object p2

    .line 175
    if-ne p2, v1, :cond_5

    .line 176
    .line 177
    return-object v1

    .line 178
    :cond_5
    move-object p0, p1

    .line 179
    :goto_2
    check-cast p2, Ltb/f;

    .line 180
    .line 181
    invoke-virtual {p0, p2}, Lcom/apple/android/music/commerce/model/IAPRedeemCodeResponse$Companion;->toRedeemCodeResponse(Ltb/f;)Lcom/apple/android/music/commerce/model/IAPRedeemCodeResponse;

    .line 182
    .line 183
    .line 184
    move-result-object p0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 185
    return-object p0

    .line 186
    :catch_0
    new-instance p0, Lcom/apple/android/music/commerce/model/IAPRedeemCodeResponse;

    .line 187
    .line 188
    invoke-direct {p0}, Lcom/apple/android/music/commerce/model/IAPRedeemCodeResponse;-><init>()V

    .line 189
    .line 190
    .line 191
    new-instance p1, LJ7/c;

    .line 192
    .line 193
    const/16 p2, -0x3e8

    .line 194
    .line 195
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 196
    .line 197
    .line 198
    move-result-object v0

    .line 199
    invoke-static {p2}, LN5/b0;->m(I)Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object v1

    .line 203
    invoke-static {p2}, LN5/b0;->e(I)Ljava/lang/String;

    .line 204
    .line 205
    .line 206
    move-result-object p2

    .line 207
    const/4 v2, 0x5

    .line 208
    invoke-direct {p1, v0, v1, p2, v2}, LJ7/c;-><init>(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;I)V

    .line 209
    .line 210
    .line 211
    filled-new-array {p1}, [LJ7/c;

    .line 212
    .line 213
    .line 214
    move-result-object p1

    .line 215
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/model/CommerceBaseResponse;->setErrors([LJ7/c;)V

    .line 216
    .line 217
    .line 218
    return-object p0
.end method

.method public final registerDeviceForOffers(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/commerce/model/DeviceOffersResponse;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p1, LJ7/b$h;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, LJ7/b$h;

    .line 7
    .line 8
    iget v1, v0, LJ7/b$h;->d:I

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
    iput v1, v0, LJ7/b$h;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LJ7/b$h;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, LJ7/b$h;-><init>(LJ7/b;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, LJ7/b$h;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LJ7/b$h;->d:I

    .line 30
    .line 31
    const/4 v3, 0x5

    .line 32
    const/16 v4, -0x3e8

    .line 33
    .line 34
    const/4 v5, 0x1

    .line 35
    if-eqz v2, :cond_2

    .line 36
    .line 37
    if-ne v2, v5, :cond_1

    .line 38
    .line 39
    iget-object p0, v0, LJ7/b$h;->a:Lcom/apple/android/music/commerce/model/DeviceOffersResponse$Companion;

    .line 40
    .line 41
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 42
    .line 43
    .line 44
    goto/16 :goto_2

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
    invoke-virtual {p1}, Llb/b;->d()Lcom/apple/android/music/storeapi/stores/ConfigurationStore;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/stores/ConfigurationStore;->lastBagConfig()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    if-eqz p1, :cond_3

    .line 70
    .line 71
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/BagConfig;->getDeviceOffers()Landroid/net/Uri;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    goto :goto_1

    .line 76
    :cond_3
    const/4 p1, 0x0

    .line 77
    :goto_1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    if-eqz p1, :cond_5

    .line 81
    .line 82
    new-instance v2, Ljava/util/HashMap;

    .line 83
    .line 84
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 85
    .line 86
    .line 87
    invoke-static {}, Lla/f0;->z()LP8/a;

    .line 88
    .line 89
    .line 90
    move-result-object v6

    .line 91
    invoke-virtual {v6}, LP8/a;->a()Lcom/apple/android/music/foothill/impl/d;

    .line 92
    .line 93
    .line 94
    move-result-object v6

    .line 95
    invoke-virtual {v6}, Lcom/apple/android/music/foothill/impl/d;->a()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v6

    .line 99
    const-string v7, "guid"

    .line 100
    .line 101
    invoke-virtual {v2, v7, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    new-instance v6, Lcom/apple/android/music/storeapi/bplist/a;

    .line 105
    .line 106
    invoke-direct {v6}, Lcom/apple/android/music/storeapi/bplist/a;-><init>()V

    .line 107
    .line 108
    .line 109
    invoke-virtual {v6, v2}, Lcom/apple/android/music/storeapi/bplist/a;->a(Ljava/lang/Object;)V

    .line 110
    .line 111
    .line 112
    invoke-static {v6}, Lcom/apple/android/music/storeapi/bplist/i;->a(Lcom/apple/android/music/storeapi/bplist/a;)Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v2

    .line 116
    :try_start_1
    sget-object v6, Lcom/apple/android/music/commerce/model/DeviceOffersResponse;->Companion:Lcom/apple/android/music/commerce/model/DeviceOffersResponse$Companion;

    .line 117
    .line 118
    new-instance v7, Ltb/c$a;

    .line 119
    .line 120
    invoke-direct {v7}, Ltb/c$a;-><init>()V

    .line 121
    .line 122
    .line 123
    sget-object v8, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->POST:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 124
    .line 125
    invoke-virtual {v7, v8}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 126
    .line 127
    .line 128
    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object p1

    .line 132
    const-string v9, "toString(...)"

    .line 133
    .line 134
    invoke-static {p1, v9}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {v7, p1}, Ltb/c$a;->f(Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {p0}, LJ7/b;->a()Ljava/util/HashMap;

    .line 141
    .line 142
    .line 143
    move-result-object p0

    .line 144
    invoke-virtual {v7, p0}, Ltb/c$a;->d(Ljava/util/Map;)V

    .line 145
    .line 146
    .line 147
    const-string p0, "Content-Type"

    .line 148
    .line 149
    const-string p1, "application/x-apple-plist"

    .line 150
    .line 151
    invoke-virtual {v7, p0, p1}, Ltb/c$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    const/4 p0, 0x0

    .line 155
    iput-boolean p0, v7, Ltb/c$a;->b:Z

    .line 156
    .line 157
    invoke-virtual {v7, v8}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 158
    .line 159
    .line 160
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 161
    .line 162
    .line 163
    sget-object p0, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 164
    .line 165
    invoke-virtual {v2, p0}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 166
    .line 167
    .line 168
    move-result-object p0

    .line 169
    const-string p1, "getBytes(...)"

    .line 170
    .line 171
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    invoke-virtual {v7, p0}, Ltb/c$a;->b([B)V

    .line 175
    .line 176
    .line 177
    invoke-virtual {v7}, Ltb/c$a;->a()Ltb/b;

    .line 178
    .line 179
    .line 180
    move-result-object p0

    .line 181
    iput-object v6, v0, LJ7/b$h;->a:Lcom/apple/android/music/commerce/model/DeviceOffersResponse$Companion;

    .line 182
    .line 183
    iput v5, v0, LJ7/b$h;->d:I

    .line 184
    .line 185
    invoke-static {p0, v0}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 186
    .line 187
    .line 188
    move-result-object p1

    .line 189
    if-ne p1, v1, :cond_4

    .line 190
    .line 191
    return-object v1

    .line 192
    :cond_4
    move-object p0, v6

    .line 193
    :goto_2
    check-cast p1, Ltb/f;

    .line 194
    .line 195
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/model/DeviceOffersResponse$Companion;->toDeviceOffersResponse(Ltb/f;)Lcom/apple/android/music/commerce/model/DeviceOffersResponse;

    .line 196
    .line 197
    .line 198
    move-result-object p0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 199
    return-object p0

    .line 200
    :catch_0
    new-instance p0, Lcom/apple/android/music/commerce/model/DeviceOffersResponse;

    .line 201
    .line 202
    invoke-direct {p0}, Lcom/apple/android/music/commerce/model/DeviceOffersResponse;-><init>()V

    .line 203
    .line 204
    .line 205
    new-instance p1, LJ7/c;

    .line 206
    .line 207
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 208
    .line 209
    .line 210
    move-result-object v0

    .line 211
    invoke-static {v4}, LN5/b0;->m(I)Ljava/lang/String;

    .line 212
    .line 213
    .line 214
    move-result-object v1

    .line 215
    invoke-static {v4}, LN5/b0;->e(I)Ljava/lang/String;

    .line 216
    .line 217
    .line 218
    move-result-object v2

    .line 219
    invoke-direct {p1, v0, v1, v2, v3}, LJ7/c;-><init>(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;I)V

    .line 220
    .line 221
    .line 222
    filled-new-array {p1}, [LJ7/c;

    .line 223
    .line 224
    .line 225
    move-result-object p1

    .line 226
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/model/CommerceBaseResponse;->setErrors([LJ7/c;)V

    .line 227
    .line 228
    .line 229
    return-object p0

    .line 230
    :cond_5
    new-instance p0, Lcom/apple/android/music/commerce/model/DeviceOffersResponse;

    .line 231
    .line 232
    invoke-direct {p0}, Lcom/apple/android/music/commerce/model/DeviceOffersResponse;-><init>()V

    .line 233
    .line 234
    .line 235
    new-instance p1, LJ7/c;

    .line 236
    .line 237
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 238
    .line 239
    .line 240
    move-result-object v0

    .line 241
    invoke-static {v4}, LN5/b0;->m(I)Ljava/lang/String;

    .line 242
    .line 243
    .line 244
    move-result-object v1

    .line 245
    invoke-static {v4}, LN5/b0;->e(I)Ljava/lang/String;

    .line 246
    .line 247
    .line 248
    move-result-object v2

    .line 249
    invoke-direct {p1, v0, v1, v2, v3}, LJ7/c;-><init>(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;I)V

    .line 250
    .line 251
    .line 252
    filled-new-array {p1}, [LJ7/c;

    .line 253
    .line 254
    .line 255
    move-result-object p1

    .line 256
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/model/CommerceBaseResponse;->setErrors([LJ7/c;)V

    .line 257
    .line 258
    .line 259
    return-object p0
.end method

.method public final responseFromException(Ljava/lang/Class;LJ7/a;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;",
            "LJ7/a;",
            ")TT;"
        }
    .end annotation

    .line 1
    const-string p0, "exception"

    .line 2
    .line 3
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    :try_start_0
    new-instance p0, Lcom/google/gson/JsonParser;

    .line 10
    .line 11
    invoke-direct {p0}, Lcom/google/gson/JsonParser;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {p0, p1}, Lcom/google/gson/JsonParser;->parse(Ljava/lang/String;)Lcom/google/gson/JsonElement;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-virtual {p0}, Lcom/google/gson/JsonElement;->getAsJsonObject()Lcom/google/gson/JsonObject;

    .line 23
    .line 24
    .line 25
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 26
    const-class p1, Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse;

    .line 27
    .line 28
    if-eqz p0, :cond_0

    .line 29
    .line 30
    :try_start_1
    const-string p2, "responseCode"

    .line 31
    .line 32
    const/4 v0, 0x0

    .line 33
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {p0, p2, v0}, Lcom/google/gson/JsonObject;->addProperty(Ljava/lang/String;Ljava/lang/Number;)V

    .line 38
    .line 39
    .line 40
    new-instance p2, Lcom/google/gson/Gson;

    .line 41
    .line 42
    invoke-direct {p2}, Lcom/google/gson/Gson;-><init>()V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p2, p0, p1}, Lcom/google/gson/Gson;->fromJson(Lcom/google/gson/JsonElement;Ljava/lang/Class;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    return-object p0

    .line 50
    :cond_0
    new-instance p0, Lcom/google/gson/Gson;

    .line 51
    .line 52
    invoke-direct {p0}, Lcom/google/gson/Gson;-><init>()V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p2

    .line 59
    invoke-virtual {p0, p2, p1}, Lcom/google/gson/Gson;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object p0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 63
    return-object p0

    .line 64
    :catch_0
    const/4 p0, 0x0

    .line 65
    return-object p0
.end method

.method public final shouldRetryApiCall(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/lang/Boolean;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, LJ7/b$i;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, LJ7/b$i;

    .line 7
    .line 8
    iget v1, v0, LJ7/b$i;->c:I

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
    iput v1, v0, LJ7/b$i;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LJ7/b$i;

    .line 21
    .line 22
    check-cast p2, Lgi/c;

    .line 23
    .line 24
    invoke-direct {v0, p0, p2}, LJ7/b$i;-><init>(LJ7/b;Lgi/c;)V

    .line 25
    .line 26
    .line 27
    :goto_0
    iget-object p0, v0, LJ7/b$i;->a:Ljava/lang/Object;

    .line 28
    .line 29
    sget-object p2, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 30
    .line 31
    iget v1, v0, LJ7/b$i;->c:I

    .line 32
    .line 33
    const/4 v2, 0x1

    .line 34
    if-eqz v1, :cond_2

    .line 35
    .line 36
    if-ne v1, v2, :cond_1

    .line 37
    .line 38
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_2

    .line 42
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    .line 46
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p0

    .line 50
    :cond_2
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    const/16 p0, 0x191

    .line 54
    .line 55
    if-eq p1, p0, :cond_4

    .line 56
    .line 57
    const/16 p0, 0x193

    .line 58
    .line 59
    const/4 p2, 0x0

    .line 60
    if-eq p1, p0, :cond_3

    .line 61
    .line 62
    const/16 p0, 0x1f7

    .line 63
    .line 64
    if-eq p1, p0, :cond_6

    .line 65
    .line 66
    :cond_3
    move v2, p2

    .line 67
    goto :goto_2

    .line 68
    :cond_4
    iput v2, v0, LJ7/b$i;->c:I

    .line 69
    .line 70
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    invoke-virtual {p0}, Llb/a;->e()Lnb/a;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    invoke-virtual {p0, v0}, Lnb/a;->e(Lgi/c;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    if-ne p0, p2, :cond_5

    .line 83
    .line 84
    goto :goto_1

    .line 85
    :cond_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 86
    .line 87
    :goto_1
    if-ne p0, p2, :cond_6

    .line 88
    .line 89
    return-object p2

    .line 90
    :cond_6
    :goto_2
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 91
    .line 92
    .line 93
    move-result-object p0

    .line 94
    return-object p0
.end method

.method public final updateToken(Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/commerce/billing/network/PriceInfo;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/commerce/billing/network/PriceInfo;",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/commerce/model/UpdateTokenResponse;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p5, LJ7/b$j;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p5

    .line 6
    check-cast v0, LJ7/b$j;

    .line 7
    .line 8
    iget v1, v0, LJ7/b$j;->d:I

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
    iput v1, v0, LJ7/b$j;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LJ7/b$j;

    .line 21
    .line 22
    invoke-direct {v0, p0, p5}, LJ7/b$j;-><init>(LJ7/b;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p5, v0, LJ7/b$j;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LJ7/b$j;->d:I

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
    iget-object p0, v0, LJ7/b$j;->a:Lcom/apple/android/music/commerce/model/UpdateTokenResponse$Companion;

    .line 37
    .line 38
    :try_start_0
    invoke-static {p5}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 39
    .line 40
    .line 41
    goto/16 :goto_2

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
    invoke-static {p5}, Lai/r;->b(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 55
    .line 56
    .line 57
    move-result-object p5

    .line 58
    invoke-virtual {p5}, Llb/b;->k()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    invoke-static {}, LJ7/b;->b()J

    .line 62
    .line 63
    .line 64
    iget-object p5, p0, LJ7/b;->a:Landroid/content/Context;

    .line 65
    .line 66
    invoke-virtual {p5}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    invoke-virtual {v2}, Llb/b;->d()Lcom/apple/android/music/storeapi/stores/ConfigurationStore;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    invoke-virtual {v2}, Lcom/apple/android/music/storeapi/stores/ConfigurationStore;->lastBagConfig()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    if-eqz v2, :cond_3

    .line 82
    .line 83
    invoke-virtual {v2}, Lcom/apple/android/music/storeapi/model/BagConfig;->getUpdateTokenUrl()Landroid/net/Uri;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    goto :goto_1

    .line 88
    :cond_3
    const/4 v2, 0x0

    .line 89
    :goto_1
    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    new-instance v4, Ljava/util/HashMap;

    .line 94
    .line 95
    invoke-direct {v4}, Ljava/util/HashMap;-><init>()V

    .line 96
    .line 97
    .line 98
    const-string v5, "packageName"

    .line 99
    .line 100
    invoke-virtual {p5}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object p5

    .line 104
    invoke-virtual {v4, v5, p5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    invoke-static {}, LJ7/b;->b()J

    .line 108
    .line 109
    .line 110
    move-result-wide v5

    .line 111
    invoke-static {v5, v6}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object p5

    .line 115
    const-string v5, "dsid"

    .line 116
    .line 117
    invoke-virtual {v4, v5, p5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    const-string p5, ""

    .line 121
    .line 122
    if-nez p1, :cond_4

    .line 123
    .line 124
    move-object p1, p5

    .line 125
    :cond_4
    const-string v5, "skuId"

    .line 126
    .line 127
    invoke-virtual {v4, v5, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    if-nez p2, :cond_5

    .line 131
    .line 132
    move-object p2, p5

    .line 133
    :cond_5
    const-string p1, "purchaseToken"

    .line 134
    .line 135
    invoke-virtual {v4, p1, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    new-instance p1, Ljava/util/HashMap;

    .line 139
    .line 140
    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 141
    .line 142
    .line 143
    if-eqz p3, :cond_6

    .line 144
    .line 145
    invoke-virtual {p3}, Lcom/apple/android/music/commerce/billing/network/PriceInfo;->getLocalizedPrice()Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object p2

    .line 149
    if-nez p2, :cond_7

    .line 150
    .line 151
    :cond_6
    move-object p2, p5

    .line 152
    :cond_7
    const-string v5, "localizedPrice"

    .line 153
    .line 154
    invoke-virtual {p1, v5, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    if-eqz p3, :cond_8

    .line 158
    .line 159
    invoke-virtual {p3}, Lcom/apple/android/music/commerce/billing/network/PriceInfo;->getPriceAmountMicros()Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object p2

    .line 163
    if-nez p2, :cond_9

    .line 164
    .line 165
    :cond_8
    move-object p2, p5

    .line 166
    :cond_9
    const-string v5, "priceAmountMicros"

    .line 167
    .line 168
    invoke-virtual {p1, v5, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    if-eqz p3, :cond_a

    .line 172
    .line 173
    invoke-virtual {p3}, Lcom/apple/android/music/commerce/billing/network/PriceInfo;->getPriceCurrencyCode()Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object p2

    .line 177
    if-nez p2, :cond_b

    .line 178
    .line 179
    :cond_a
    move-object p2, p5

    .line 180
    :cond_b
    const-string p3, "priceCurrencyCode"

    .line 181
    .line 182
    invoke-virtual {p1, p3, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 183
    .line 184
    .line 185
    const-string p2, "skuInfo"

    .line 186
    .line 187
    invoke-virtual {v4, p2, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 188
    .line 189
    .line 190
    new-instance p1, Ljava/util/HashMap;

    .line 191
    .line 192
    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 193
    .line 194
    .line 195
    if-nez p4, :cond_c

    .line 196
    .line 197
    move-object p4, p5

    .line 198
    :cond_c
    const-string p2, "marketplace"

    .line 199
    .line 200
    invoke-virtual {p1, p2, p4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 201
    .line 202
    .line 203
    invoke-static {}, Lla/f0;->z()LP8/a;

    .line 204
    .line 205
    .line 206
    move-result-object p2

    .line 207
    invoke-virtual {p2}, LP8/a;->a()Lcom/apple/android/music/foothill/impl/d;

    .line 208
    .line 209
    .line 210
    move-result-object p2

    .line 211
    invoke-virtual {p2}, Lcom/apple/android/music/foothill/impl/d;->a()Ljava/lang/String;

    .line 212
    .line 213
    .line 214
    move-result-object p2

    .line 215
    const-string p3, "deviceId"

    .line 216
    .line 217
    invoke-virtual {p1, p3, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 218
    .line 219
    .line 220
    const-string p2, "userInfo"

    .line 221
    .line 222
    invoke-virtual {v4, p2, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 223
    .line 224
    .line 225
    :try_start_1
    sget-object p1, Lcom/apple/android/music/commerce/model/UpdateTokenResponse;->Companion:Lcom/apple/android/music/commerce/model/UpdateTokenResponse$Companion;

    .line 226
    .line 227
    new-instance p2, Ltb/c$a;

    .line 228
    .line 229
    invoke-direct {p2}, Ltb/c$a;-><init>()V

    .line 230
    .line 231
    .line 232
    sget-object p3, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->POST:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 233
    .line 234
    invoke-virtual {p2, p3}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 235
    .line 236
    .line 237
    invoke-virtual {p2, v2}, Ltb/c$a;->f(Ljava/lang/String;)V

    .line 238
    .line 239
    .line 240
    invoke-virtual {p0}, LJ7/b;->a()Ljava/util/HashMap;

    .line 241
    .line 242
    .line 243
    move-result-object p0

    .line 244
    invoke-virtual {p2, p0}, Ltb/c$a;->d(Ljava/util/Map;)V

    .line 245
    .line 246
    .line 247
    const-string p0, "Content-Type"

    .line 248
    .line 249
    const-string p3, "application/json; charset=UTF-8"

    .line 250
    .line 251
    invoke-virtual {p2, p0, p3}, Ltb/c$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 252
    .line 253
    .line 254
    const/4 p0, 0x0

    .line 255
    iput-boolean p0, p2, Ltb/c$a;->b:Z

    .line 256
    .line 257
    new-instance p0, Lcom/google/gson/Gson;

    .line 258
    .line 259
    invoke-direct {p0}, Lcom/google/gson/Gson;-><init>()V

    .line 260
    .line 261
    .line 262
    invoke-virtual {p0, v4}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    .line 263
    .line 264
    .line 265
    move-result-object p0

    .line 266
    const-string p3, "toJson(...)"

    .line 267
    .line 268
    invoke-static {p0, p3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 269
    .line 270
    .line 271
    sget-object p3, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 272
    .line 273
    invoke-virtual {p0, p3}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 274
    .line 275
    .line 276
    move-result-object p0

    .line 277
    const-string p3, "getBytes(...)"

    .line 278
    .line 279
    invoke-static {p0, p3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 280
    .line 281
    .line 282
    invoke-virtual {p2, p0}, Ltb/c$a;->b([B)V

    .line 283
    .line 284
    .line 285
    invoke-virtual {p2}, Ltb/c$a;->a()Ltb/b;

    .line 286
    .line 287
    .line 288
    move-result-object p0

    .line 289
    iput-object p1, v0, LJ7/b$j;->a:Lcom/apple/android/music/commerce/model/UpdateTokenResponse$Companion;

    .line 290
    .line 291
    iput v3, v0, LJ7/b$j;->d:I

    .line 292
    .line 293
    invoke-static {p0, v0}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 294
    .line 295
    .line 296
    move-result-object p5

    .line 297
    if-ne p5, v1, :cond_d

    .line 298
    .line 299
    return-object v1

    .line 300
    :cond_d
    move-object p0, p1

    .line 301
    :goto_2
    check-cast p5, Ltb/f;

    .line 302
    .line 303
    invoke-virtual {p0, p5}, Lcom/apple/android/music/commerce/model/UpdateTokenResponse$Companion;->toUpdateTokenResponse(Ltb/f;)Lcom/apple/android/music/commerce/model/UpdateTokenResponse;

    .line 304
    .line 305
    .line 306
    move-result-object p0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 307
    return-object p0

    .line 308
    :catch_0
    move-exception p0

    .line 309
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 310
    .line 311
    .line 312
    new-instance p0, Lcom/apple/android/music/commerce/model/UpdateTokenResponse;

    .line 313
    .line 314
    invoke-direct {p0}, Lcom/apple/android/music/commerce/model/UpdateTokenResponse;-><init>()V

    .line 315
    .line 316
    .line 317
    new-instance p1, LJ7/c;

    .line 318
    .line 319
    const/16 p2, -0x3e8

    .line 320
    .line 321
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 322
    .line 323
    .line 324
    move-result-object p3

    .line 325
    invoke-static {p2}, LN5/b0;->m(I)Ljava/lang/String;

    .line 326
    .line 327
    .line 328
    move-result-object p4

    .line 329
    invoke-static {p2}, LN5/b0;->e(I)Ljava/lang/String;

    .line 330
    .line 331
    .line 332
    move-result-object p2

    .line 333
    const/4 p5, 0x5

    .line 334
    invoke-direct {p1, p3, p4, p2, p5}, LJ7/c;-><init>(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;I)V

    .line 335
    .line 336
    .line 337
    filled-new-array {p1}, [LJ7/c;

    .line 338
    .line 339
    .line 340
    move-result-object p1

    .line 341
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/model/CommerceBaseResponse;->setErrors([LJ7/c;)V

    .line 342
    .line 343
    .line 344
    return-object p0
.end method

.method public final updateUnidaysStatus(Ljava/util/HashMap;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/commerce/model/UpdateUnidaysStatusResponse;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of p1, p6, LJ7/b$k;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    move-object p1, p6

    .line 6
    check-cast p1, LJ7/b$k;

    .line 7
    .line 8
    iget p3, p1, LJ7/b$k;->d:I

    .line 9
    .line 10
    const/high16 v0, -0x80000000

    .line 11
    .line 12
    and-int v1, p3, v0

    .line 13
    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    sub-int/2addr p3, v0

    .line 17
    iput p3, p1, LJ7/b$k;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance p1, LJ7/b$k;

    .line 21
    .line 22
    invoke-direct {p1, p0, p6}, LJ7/b$k;-><init>(LJ7/b;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, p1, LJ7/b$k;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p6, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v0, p1, LJ7/b$k;->d:I

    .line 30
    .line 31
    const/4 v1, 0x1

    .line 32
    if-eqz v0, :cond_2

    .line 33
    .line 34
    if-ne v0, v1, :cond_1

    .line 35
    .line 36
    iget-object p0, p1, LJ7/b$k;->a:Lcom/apple/android/music/commerce/model/UpdateUnidaysStatusResponse$Companion;

    .line 37
    .line 38
    :try_start_0
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 39
    .line 40
    .line 41
    goto/16 :goto_1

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
    invoke-static {}, LJ7/b;->b()J

    .line 55
    .line 56
    .line 57
    new-instance p3, Ljava/util/HashMap;

    .line 58
    .line 59
    invoke-direct {p3}, Ljava/util/HashMap;-><init>()V

    .line 60
    .line 61
    .line 62
    iget-object v0, p0, LJ7/b;->a:Landroid/content/Context;

    .line 63
    .line 64
    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    const-string v2, "packageName"

    .line 69
    .line 70
    invoke-virtual {p3, v2, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    const-string v0, ""

    .line 74
    .line 75
    if-nez p2, :cond_3

    .line 76
    .line 77
    move-object p2, v0

    .line 78
    :cond_3
    const-string v2, "ud_s"

    .line 79
    .line 80
    invoke-virtual {p3, v2, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    if-nez p5, :cond_4

    .line 84
    .line 85
    move-object p5, v0

    .line 86
    :cond_4
    const-string p2, "actionType"

    .line 87
    .line 88
    invoke-virtual {p3, p2, p5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    if-nez p4, :cond_5

    .line 92
    .line 93
    move-object p4, v0

    .line 94
    :cond_5
    const-string p2, "ud_t"

    .line 95
    .line 96
    invoke-virtual {p3, p2, p4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    const-string p2, "X-Request-TimeStamp"

    .line 100
    .line 101
    new-instance p4, Ljava/text/SimpleDateFormat;

    .line 102
    .line 103
    const-string p5, "yyyy-MM-dd HH:mm:ss ZZZ"

    .line 104
    .line 105
    sget-object v0, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 106
    .line 107
    invoke-direct {p4, p5, v0}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    .line 108
    .line 109
    .line 110
    :try_start_1
    sget-object p5, Lcom/apple/android/music/commerce/model/UpdateUnidaysStatusResponse;->Companion:Lcom/apple/android/music/commerce/model/UpdateUnidaysStatusResponse$Companion;

    .line 111
    .line 112
    new-instance v0, Ltb/c$a;

    .line 113
    .line 114
    invoke-direct {v0}, Ltb/c$a;-><init>()V

    .line 115
    .line 116
    .line 117
    const-string v2, "updateUnidaysStatusSrv"

    .line 118
    .line 119
    iput-object v2, v0, Ltb/c$a;->a:Ljava/lang/String;

    .line 120
    .line 121
    invoke-virtual {p0}, LJ7/b;->a()Ljava/util/HashMap;

    .line 122
    .line 123
    .line 124
    move-result-object p0

    .line 125
    invoke-virtual {v0, p0}, Ltb/c$a;->d(Ljava/util/Map;)V

    .line 126
    .line 127
    .line 128
    const-string p0, "Content-Type"

    .line 129
    .line 130
    const-string v2, "application/json; charset=UTF-8"

    .line 131
    .line 132
    invoke-virtual {v0, p0, v2}, Ltb/c$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 133
    .line 134
    .line 135
    new-instance p0, Ljava/util/Date;

    .line 136
    .line 137
    invoke-direct {p0}, Ljava/util/Date;-><init>()V

    .line 138
    .line 139
    .line 140
    invoke-virtual {p4, p0}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object p0

    .line 144
    const-string p4, "format(...)"

    .line 145
    .line 146
    invoke-static {p0, p4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 147
    .line 148
    .line 149
    invoke-virtual {v0, p2, p0}, Ltb/c$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    const/4 p0, 0x0

    .line 153
    iput-boolean p0, v0, Ltb/c$a;->b:Z

    .line 154
    .line 155
    sget-object p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->POST:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 156
    .line 157
    invoke-virtual {v0, p0}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 158
    .line 159
    .line 160
    new-instance p0, Lcom/google/gson/GsonBuilder;

    .line 161
    .line 162
    invoke-direct {p0}, Lcom/google/gson/GsonBuilder;-><init>()V

    .line 163
    .line 164
    .line 165
    invoke-virtual {p0}, Lcom/google/gson/GsonBuilder;->disableHtmlEscaping()Lcom/google/gson/GsonBuilder;

    .line 166
    .line 167
    .line 168
    move-result-object p0

    .line 169
    invoke-virtual {p0}, Lcom/google/gson/GsonBuilder;->create()Lcom/google/gson/Gson;

    .line 170
    .line 171
    .line 172
    move-result-object p0

    .line 173
    invoke-virtual {p0, p3}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object p0

    .line 177
    const-string p2, "toJson(...)"

    .line 178
    .line 179
    invoke-static {p0, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 180
    .line 181
    .line 182
    sget-object p2, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 183
    .line 184
    invoke-virtual {p0, p2}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 185
    .line 186
    .line 187
    move-result-object p0

    .line 188
    const-string p2, "getBytes(...)"

    .line 189
    .line 190
    invoke-static {p0, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 191
    .line 192
    .line 193
    invoke-virtual {v0, p0}, Ltb/c$a;->b([B)V

    .line 194
    .line 195
    .line 196
    invoke-virtual {v0}, Ltb/c$a;->a()Ltb/b;

    .line 197
    .line 198
    .line 199
    move-result-object p0

    .line 200
    iput-object p5, p1, LJ7/b$k;->a:Lcom/apple/android/music/commerce/model/UpdateUnidaysStatusResponse$Companion;

    .line 201
    .line 202
    iput v1, p1, LJ7/b$k;->d:I

    .line 203
    .line 204
    invoke-static {p0, p1}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 205
    .line 206
    .line 207
    move-result-object p3

    .line 208
    if-ne p3, p6, :cond_6

    .line 209
    .line 210
    return-object p6

    .line 211
    :cond_6
    move-object p0, p5

    .line 212
    :goto_1
    check-cast p3, Ltb/f;

    .line 213
    .line 214
    invoke-static {p3}, LH1/n;->i(Ltb/f;)V

    .line 215
    .line 216
    .line 217
    invoke-virtual {p0, p3}, Lcom/apple/android/music/commerce/model/UpdateUnidaysStatusResponse$Companion;->toUpdateUnidaysStatusResponse(Ltb/f;)Lcom/apple/android/music/commerce/model/UpdateUnidaysStatusResponse;

    .line 218
    .line 219
    .line 220
    move-result-object p0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 221
    return-object p0

    .line 222
    :catch_0
    move-exception p0

    .line 223
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 224
    .line 225
    .line 226
    new-instance p0, Lcom/apple/android/music/commerce/model/UpdateUnidaysStatusResponse;

    .line 227
    .line 228
    invoke-direct {p0}, Lcom/apple/android/music/commerce/model/UpdateUnidaysStatusResponse;-><init>()V

    .line 229
    .line 230
    .line 231
    new-instance p1, LJ7/c;

    .line 232
    .line 233
    const/16 p2, -0x3e8

    .line 234
    .line 235
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 236
    .line 237
    .line 238
    move-result-object p3

    .line 239
    invoke-static {p2}, LN5/b0;->m(I)Ljava/lang/String;

    .line 240
    .line 241
    .line 242
    move-result-object p4

    .line 243
    invoke-static {p2}, LN5/b0;->e(I)Ljava/lang/String;

    .line 244
    .line 245
    .line 246
    move-result-object p2

    .line 247
    const/4 p5, 0x5

    .line 248
    invoke-direct {p1, p3, p4, p2, p5}, LJ7/c;-><init>(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;I)V

    .line 249
    .line 250
    .line 251
    filled-new-array {p1}, [LJ7/c;

    .line 252
    .line 253
    .line 254
    move-result-object p1

    .line 255
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/model/CommerceBaseResponse;->setErrors([LJ7/c;)V

    .line 256
    .line 257
    .line 258
    return-object p0
.end method

.method public final verifyEligibility(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "I",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/commerce/model/CommerceBaseResponse;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p7, LJ7/b$l;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p7

    .line 6
    check-cast v0, LJ7/b$l;

    .line 7
    .line 8
    iget v1, v0, LJ7/b$l;->d:I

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
    iput v1, v0, LJ7/b$l;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LJ7/b$l;

    .line 21
    .line 22
    invoke-direct {v0, p0, p7}, LJ7/b$l;-><init>(LJ7/b;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p7, v0, LJ7/b$l;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LJ7/b$l;->d:I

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
    iget-object p0, v0, LJ7/b$l;->a:Lcom/apple/android/music/commerce/model/CommerceBaseResponse$Companion;

    .line 38
    .line 39
    :try_start_0
    invoke-static {p7}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 40
    .line 41
    .line 42
    goto/16 :goto_3

    .line 43
    .line 44
    :catch_0
    move-exception p0

    .line 45
    goto/16 :goto_4

    .line 46
    .line 47
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 48
    .line 49
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 50
    .line 51
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    throw p0

    .line 55
    :cond_2
    invoke-static {p7}, Lai/r;->b(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    invoke-static {}, LJ7/b;->b()J

    .line 59
    .line 60
    .line 61
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 62
    .line 63
    .line 64
    move-result-object p7

    .line 65
    invoke-virtual {p7}, Llb/b;->d()Lcom/apple/android/music/storeapi/stores/ConfigurationStore;

    .line 66
    .line 67
    .line 68
    move-result-object p7

    .line 69
    invoke-virtual {p7}, Lcom/apple/android/music/storeapi/stores/ConfigurationStore;->lastBagConfig()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 70
    .line 71
    .line 72
    move-result-object p7

    .line 73
    if-eqz p7, :cond_3

    .line 74
    .line 75
    invoke-virtual {p7}, Lcom/apple/android/music/storeapi/model/BagConfig;->getVerifyEligibilityUrl()Landroid/net/Uri;

    .line 76
    .line 77
    .line 78
    move-result-object p7

    .line 79
    goto :goto_1

    .line 80
    :cond_3
    move-object p7, v4

    .line 81
    :goto_1
    invoke-static {p7}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p7

    .line 85
    new-instance v2, Ljava/util/HashMap;

    .line 86
    .line 87
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 88
    .line 89
    .line 90
    iget-object v5, p0, LJ7/b;->a:Landroid/content/Context;

    .line 91
    .line 92
    invoke-virtual {v5}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v5

    .line 96
    const-string v6, "packageName"

    .line 97
    .line 98
    invoke-virtual {v2, v6, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    const-string v5, ""

    .line 102
    .line 103
    if-nez p1, :cond_4

    .line 104
    .line 105
    move-object p1, v5

    .line 106
    :cond_4
    const-string v6, "skuId"

    .line 107
    .line 108
    invoke-virtual {v2, v6, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    const-string p1, "prorationMode"

    .line 112
    .line 113
    invoke-static {p2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object p2

    .line 117
    invoke-virtual {v2, p1, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    if-eqz p4, :cond_6

    .line 121
    .line 122
    invoke-virtual {p4}, Ljava/lang/String;->length()I

    .line 123
    .line 124
    .line 125
    move-result p1

    .line 126
    if-nez p1, :cond_5

    .line 127
    .line 128
    goto :goto_2

    .line 129
    :cond_5
    const-string p1, "externalOfferId"

    .line 130
    .line 131
    invoke-virtual {v2, p1, p4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    :cond_6
    :goto_2
    if-eqz p3, :cond_7

    .line 135
    .line 136
    const-string p1, "oldSkuPurchaseToken"

    .line 137
    .line 138
    invoke-virtual {v2, p1, p3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    :cond_7
    new-instance p1, Ljava/util/HashMap;

    .line 142
    .line 143
    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 144
    .line 145
    .line 146
    if-nez p5, :cond_8

    .line 147
    .line 148
    move-object p5, v5

    .line 149
    :cond_8
    const-string p2, "localizedPrice"

    .line 150
    .line 151
    invoke-virtual {p1, p2, p5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    const-string p2, "skuInfo"

    .line 155
    .line 156
    invoke-virtual {v2, p2, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    new-instance p1, Ljava/util/HashMap;

    .line 160
    .line 161
    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 162
    .line 163
    .line 164
    if-nez p6, :cond_9

    .line 165
    .line 166
    move-object p6, v5

    .line 167
    :cond_9
    const-string p2, "marketplace"

    .line 168
    .line 169
    invoke-virtual {p1, p2, p6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    invoke-static {}, Lla/f0;->z()LP8/a;

    .line 173
    .line 174
    .line 175
    move-result-object p2

    .line 176
    invoke-virtual {p2}, LP8/a;->a()Lcom/apple/android/music/foothill/impl/d;

    .line 177
    .line 178
    .line 179
    move-result-object p2

    .line 180
    invoke-virtual {p2}, Lcom/apple/android/music/foothill/impl/d;->a()Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    move-result-object p2

    .line 184
    const-string p3, "deviceId"

    .line 185
    .line 186
    invoke-virtual {p1, p3, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 187
    .line 188
    .line 189
    const-string p2, "userInfo"

    .line 190
    .line 191
    invoke-virtual {v2, p2, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 192
    .line 193
    .line 194
    :try_start_1
    sget-object p1, Lcom/apple/android/music/commerce/model/CommerceBaseResponse;->Companion:Lcom/apple/android/music/commerce/model/CommerceBaseResponse$Companion;

    .line 195
    .line 196
    new-instance p2, Ltb/c$a;

    .line 197
    .line 198
    invoke-direct {p2}, Ltb/c$a;-><init>()V

    .line 199
    .line 200
    .line 201
    sget-object p3, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->POST:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 202
    .line 203
    invoke-virtual {p2, p3}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 204
    .line 205
    .line 206
    invoke-virtual {p2, p7}, Ltb/c$a;->f(Ljava/lang/String;)V

    .line 207
    .line 208
    .line 209
    invoke-virtual {p0}, LJ7/b;->a()Ljava/util/HashMap;

    .line 210
    .line 211
    .line 212
    move-result-object p0

    .line 213
    invoke-virtual {p2, p0}, Ltb/c$a;->d(Ljava/util/Map;)V

    .line 214
    .line 215
    .line 216
    const-string p0, "Content-Type"

    .line 217
    .line 218
    const-string p3, "application/json; charset=UTF-8"

    .line 219
    .line 220
    invoke-virtual {p2, p0, p3}, Ltb/c$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 221
    .line 222
    .line 223
    const/4 p0, 0x0

    .line 224
    iput-boolean p0, p2, Ltb/c$a;->b:Z

    .line 225
    .line 226
    new-instance p0, Lcom/google/gson/Gson;

    .line 227
    .line 228
    invoke-direct {p0}, Lcom/google/gson/Gson;-><init>()V

    .line 229
    .line 230
    .line 231
    invoke-virtual {p0, v2}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    .line 232
    .line 233
    .line 234
    move-result-object p0

    .line 235
    const-string p3, "toJson(...)"

    .line 236
    .line 237
    invoke-static {p0, p3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 238
    .line 239
    .line 240
    sget-object p3, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 241
    .line 242
    invoke-virtual {p0, p3}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 243
    .line 244
    .line 245
    move-result-object p0

    .line 246
    const-string p3, "getBytes(...)"

    .line 247
    .line 248
    invoke-static {p0, p3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 249
    .line 250
    .line 251
    invoke-virtual {p2, p0}, Ltb/c$a;->b([B)V

    .line 252
    .line 253
    .line 254
    invoke-virtual {p2}, Ltb/c$a;->a()Ltb/b;

    .line 255
    .line 256
    .line 257
    move-result-object p0

    .line 258
    iput-object p1, v0, LJ7/b$l;->a:Lcom/apple/android/music/commerce/model/CommerceBaseResponse$Companion;

    .line 259
    .line 260
    iput v3, v0, LJ7/b$l;->d:I

    .line 261
    .line 262
    invoke-static {p0, v0}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 263
    .line 264
    .line 265
    move-result-object p7

    .line 266
    if-ne p7, v1, :cond_a

    .line 267
    .line 268
    return-object v1

    .line 269
    :cond_a
    move-object p0, p1

    .line 270
    :goto_3
    check-cast p7, Ltb/f;

    .line 271
    .line 272
    invoke-static {p7}, LH1/n;->i(Ltb/f;)V

    .line 273
    .line 274
    .line 275
    invoke-virtual {p0, p7}, Lcom/apple/android/music/commerce/model/CommerceBaseResponse$Companion;->toCommerceBaseResponse(Ltb/f;)Lcom/apple/android/music/commerce/model/CommerceBaseResponse;

    .line 276
    .line 277
    .line 278
    move-result-object p0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 279
    return-object p0

    .line 280
    :goto_4
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 281
    .line 282
    .line 283
    instance-of p1, p0, Ltb/g;

    .line 284
    .line 285
    if-eqz p1, :cond_b

    .line 286
    .line 287
    check-cast p0, Ltb/g;

    .line 288
    .line 289
    goto :goto_5

    .line 290
    :cond_b
    move-object p0, v4

    .line 291
    :goto_5
    if-eqz p0, :cond_c

    .line 292
    .line 293
    iget p1, p0, Ltb/g;->a:I

    .line 294
    .line 295
    goto :goto_6

    .line 296
    :cond_c
    const/16 p1, -0x3e8

    .line 297
    .line 298
    :goto_6
    if-eqz p0, :cond_d

    .line 299
    .line 300
    iget-object p0, p0, Ltb/g;->c:Ljava/lang/String;

    .line 301
    .line 302
    goto :goto_7

    .line 303
    :cond_d
    move-object p0, v4

    .line 304
    :goto_7
    if-eqz p0, :cond_f

    .line 305
    .line 306
    :try_start_2
    new-instance p2, Lcom/google/gson/Gson;

    .line 307
    .line 308
    invoke-direct {p2}, Lcom/google/gson/Gson;-><init>()V

    .line 309
    .line 310
    .line 311
    const-class p3, Lcom/apple/android/music/commerce/model/CommerceBaseResponse;

    .line 312
    .line 313
    invoke-virtual {p2, p0, p3}, Lcom/google/gson/Gson;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 314
    .line 315
    .line 316
    move-result-object p0

    .line 317
    check-cast p0, Lcom/apple/android/music/commerce/model/CommerceBaseResponse;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 318
    .line 319
    goto :goto_8

    .line 320
    :catchall_0
    move-exception p0

    .line 321
    invoke-static {p0}, Lai/r;->a(Ljava/lang/Throwable;)Lai/q$a;

    .line 322
    .line 323
    .line 324
    move-result-object p0

    .line 325
    :goto_8
    instance-of p2, p0, Lai/q$a;

    .line 326
    .line 327
    if-eqz p2, :cond_e

    .line 328
    .line 329
    goto :goto_9

    .line 330
    :cond_e
    move-object v4, p0

    .line 331
    :goto_9
    check-cast v4, Lcom/apple/android/music/commerce/model/CommerceBaseResponse;

    .line 332
    .line 333
    :cond_f
    if-nez v4, :cond_10

    .line 334
    .line 335
    new-instance v4, Lcom/apple/android/music/commerce/model/CommerceBaseResponse;

    .line 336
    .line 337
    invoke-direct {v4}, Lcom/apple/android/music/commerce/model/CommerceBaseResponse;-><init>()V

    .line 338
    .line 339
    .line 340
    new-instance p0, LJ7/c;

    .line 341
    .line 342
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 343
    .line 344
    .line 345
    move-result-object p2

    .line 346
    invoke-static {p1}, LN5/b0;->m(I)Ljava/lang/String;

    .line 347
    .line 348
    .line 349
    move-result-object p3

    .line 350
    invoke-static {p1}, LN5/b0;->e(I)Ljava/lang/String;

    .line 351
    .line 352
    .line 353
    move-result-object p1

    .line 354
    const/4 p4, 0x5

    .line 355
    invoke-direct {p0, p2, p3, p1, p4}, LJ7/c;-><init>(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;I)V

    .line 356
    .line 357
    .line 358
    filled-new-array {p0}, [LJ7/c;

    .line 359
    .line 360
    .line 361
    move-result-object p0

    .line 362
    invoke-virtual {v4, p0}, Lcom/apple/android/music/commerce/model/CommerceBaseResponse;->setErrors([LJ7/c;)V

    .line 363
    .line 364
    .line 365
    :cond_10
    return-object v4
.end method
