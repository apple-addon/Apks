.class public final Lcom/apple/android/music/X0$a;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/X0;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;IZ)Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/NetworkResponseKotlin$NetworkResponseKotlinNative;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LNj/G;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/NetworkResponseKotlin$NetworkResponseKotlinNative;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.SSNetworkProvider$sendRequest$1"
    f = "SSNetworkProvider.kt"
    l = {
        0x3a
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;

.field public final synthetic c:Lcom/apple/android/music/X0;

.field public final synthetic d:Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;

.field public final synthetic e:Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;

.field public final synthetic f:Z

.field public final synthetic g:Ljava/lang/String;

.field public final synthetic h:I

.field public final synthetic j:Ljava/lang/String;

.field public final synthetic k:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;Lcom/apple/android/music/X0;Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;ZLjava/lang/String;ILjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;",
            "Lcom/apple/android/music/X0;",
            "Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;",
            "Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;",
            "Z",
            "Ljava/lang/String;",
            "I",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/X0$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/X0$a;->b:Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/X0$a;->c:Lcom/apple/android/music/X0;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/X0$a;->d:Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/android/music/X0$a;->e:Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;

    .line 8
    .line 9
    iput-boolean p5, p0, Lcom/apple/android/music/X0$a;->f:Z

    .line 10
    .line 11
    iput-object p6, p0, Lcom/apple/android/music/X0$a;->g:Ljava/lang/String;

    .line 12
    .line 13
    iput p7, p0, Lcom/apple/android/music/X0$a;->h:I

    .line 14
    .line 15
    iput-object p8, p0, Lcom/apple/android/music/X0$a;->j:Ljava/lang/String;

    .line 16
    .line 17
    iput-object p9, p0, Lcom/apple/android/music/X0$a;->k:Ljava/lang/String;

    .line 18
    .line 19
    const/4 p1, 0x2

    .line 20
    invoke-direct {p0, p1, p10}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/android/music/X0$a;

    .line 2
    .line 3
    iget-object v8, p0, Lcom/apple/android/music/X0$a;->j:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v9, p0, Lcom/apple/android/music/X0$a;->k:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/X0$a;->b:Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;

    .line 8
    .line 9
    iget-object v2, p0, Lcom/apple/android/music/X0$a;->c:Lcom/apple/android/music/X0;

    .line 10
    .line 11
    iget-object v3, p0, Lcom/apple/android/music/X0$a;->d:Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;

    .line 12
    .line 13
    iget-object v4, p0, Lcom/apple/android/music/X0$a;->e:Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;

    .line 14
    .line 15
    iget-boolean v5, p0, Lcom/apple/android/music/X0$a;->f:Z

    .line 16
    .line 17
    iget-object v6, p0, Lcom/apple/android/music/X0$a;->g:Ljava/lang/String;

    .line 18
    .line 19
    iget v7, p0, Lcom/apple/android/music/X0$a;->h:I

    .line 20
    .line 21
    move-object v10, p2

    .line 22
    invoke-direct/range {v0 .. v10}, Lcom/apple/android/music/X0$a;-><init>(Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;Lcom/apple/android/music/X0;Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;ZLjava/lang/String;ILjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/X0$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/X0$a;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/X0$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lcom/apple/android/music/X0$a;->b:Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;

    .line 4
    .line 5
    sget-object v2, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 6
    .line 7
    iget v3, v0, Lcom/apple/android/music/X0$a;->a:I

    .line 8
    .line 9
    iget-boolean v4, v0, Lcom/apple/android/music/X0$a;->f:Z

    .line 10
    .line 11
    const/4 v5, -0x1

    .line 12
    iget-object v6, v0, Lcom/apple/android/music/X0$a;->c:Lcom/apple/android/music/X0;

    .line 13
    .line 14
    const/4 v7, 0x0

    .line 15
    const/4 v8, 0x1

    .line 16
    if-eqz v3, :cond_1

    .line 17
    .line 18
    if-ne v3, v8, :cond_0

    .line 19
    .line 20
    :try_start_0
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 21
    .line 22
    .line 23
    move-object/from16 v0, p1

    .line 24
    .line 25
    goto/16 :goto_3

    .line 26
    .line 27
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 28
    .line 29
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 30
    .line 31
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    throw v0

    .line 35
    :cond_1
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    :try_start_1
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    if-eqz v3, :cond_2

    .line 43
    .line 44
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    invoke-virtual {v3}, Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;->toBytes()[B

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    if-eqz v3, :cond_2

    .line 53
    .line 54
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    invoke-virtual {v1}, Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;->toBytes()[B

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    goto :goto_0

    .line 63
    :cond_2
    new-array v1, v7, [B

    .line 64
    .line 65
    :goto_0
    iget-object v3, v0, Lcom/apple/android/music/X0$a;->d:Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;

    .line 66
    .line 67
    iget-object v9, v0, Lcom/apple/android/music/X0$a;->e:Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;

    .line 68
    .line 69
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 70
    .line 71
    .line 72
    new-instance v10, Ljava/util/LinkedHashMap;

    .line 73
    .line 74
    invoke-direct {v10}, Ljava/util/LinkedHashMap;-><init>()V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v3}, Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;->size()J

    .line 78
    .line 79
    .line 80
    move-result-wide v11

    .line 81
    const-wide/16 v13, 0x0

    .line 82
    .line 83
    :goto_1
    cmp-long v15, v13, v11

    .line 84
    .line 85
    if-gez v15, :cond_3

    .line 86
    .line 87
    invoke-virtual {v3, v13, v14}, Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;->get(J)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v15

    .line 91
    invoke-virtual {v9, v13, v14}, Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;->get(J)Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v7

    .line 95
    invoke-static {v15}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    invoke-static {v7}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    invoke-interface {v10, v15, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    const-wide/16 v16, 0x1

    .line 105
    .line 106
    add-long v13, v13, v16

    .line 107
    .line 108
    const/4 v7, 0x0

    .line 109
    goto :goto_1

    .line 110
    :cond_3
    new-instance v3, Ltb/c$a;

    .line 111
    .line 112
    invoke-direct {v3}, Ltb/c$a;-><init>()V

    .line 113
    .line 114
    .line 115
    iget-object v7, v3, Ltb/c$a;->j:Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 116
    .line 117
    iget-object v9, v0, Lcom/apple/android/music/X0$a;->g:Ljava/lang/String;

    .line 118
    .line 119
    iget v11, v0, Lcom/apple/android/music/X0$a;->h:I

    .line 120
    .line 121
    iget-object v12, v0, Lcom/apple/android/music/X0$a;->j:Ljava/lang/String;

    .line 122
    .line 123
    iget-object v13, v0, Lcom/apple/android/music/X0$a;->k:Ljava/lang/String;

    .line 124
    .line 125
    invoke-static {v6, v9}, Lcom/apple/android/music/X0;->c(Lcom/apple/android/music/X0;Ljava/lang/String;)Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 126
    .line 127
    .line 128
    move-result-object v9

    .line 129
    invoke-virtual {v3, v9}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {v12}, Ljava/lang/String;->length()I

    .line 133
    .line 134
    .line 135
    move-result v9

    .line 136
    if-lez v9, :cond_4

    .line 137
    .line 138
    iput-object v12, v3, Ltb/c$a;->a:Ljava/lang/String;

    .line 139
    .line 140
    goto :goto_2

    .line 141
    :cond_4
    invoke-virtual {v3, v13}, Ltb/c$a;->f(Ljava/lang/String;)V

    .line 142
    .line 143
    .line 144
    :goto_2
    invoke-virtual {v3, v10}, Ltb/c$a;->d(Ljava/util/Map;)V

    .line 145
    .line 146
    .line 147
    const-string v9, "X-Guid"

    .line 148
    .line 149
    invoke-static {}, Lla/f0;->z()LP8/a;

    .line 150
    .line 151
    .line 152
    move-result-object v10

    .line 153
    invoke-virtual {v10}, LP8/a;->a()Lcom/apple/android/music/foothill/impl/d;

    .line 154
    .line 155
    .line 156
    move-result-object v10

    .line 157
    invoke-virtual {v10}, Lcom/apple/android/music/foothill/impl/d;->a()Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object v10

    .line 161
    invoke-virtual {v3, v9, v10}, Ltb/c$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 162
    .line 163
    .line 164
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 165
    .line 166
    .line 167
    invoke-virtual {v3, v1}, Ltb/c$a;->b([B)V

    .line 168
    .line 169
    .line 170
    if-lez v11, :cond_5

    .line 171
    .line 172
    mul-int/lit16 v11, v11, 0x3e8

    .line 173
    .line 174
    invoke-virtual {v7, v11}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->setReadTimeout(I)Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 175
    .line 176
    .line 177
    :cond_5
    if-eqz v4, :cond_6

    .line 178
    .line 179
    invoke-virtual {v7}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->streamMode()Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 180
    .line 181
    .line 182
    :cond_6
    invoke-virtual {v3}, Ltb/c$a;->a()Ltb/b;

    .line 183
    .line 184
    .line 185
    move-result-object v1

    .line 186
    iput v8, v0, Lcom/apple/android/music/X0$a;->a:I

    .line 187
    .line 188
    invoke-static {v1, v0}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    move-result-object v0

    .line 192
    if-ne v0, v2, :cond_7

    .line 193
    .line 194
    return-object v2

    .line 195
    :cond_7
    :goto_3
    check-cast v0, Ltb/f;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 196
    .line 197
    goto :goto_4

    .line 198
    :catch_0
    iget-object v0, v6, Lcom/apple/android/music/X0;->a:Ljava/lang/String;

    .line 199
    .line 200
    new-instance v0, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 201
    .line 202
    invoke-direct {v0}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;-><init>()V

    .line 203
    .line 204
    .line 205
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->build()Lcom/apple/android/music/storeapi/modelprivate/Request;

    .line 206
    .line 207
    .line 208
    move-result-object v0

    .line 209
    new-instance v1, Lcom/apple/android/music/storeapi/modelprivate/Response;

    .line 210
    .line 211
    invoke-direct {v1}, Lcom/apple/android/music/storeapi/modelprivate/Response;-><init>()V

    .line 212
    .line 213
    .line 214
    invoke-virtual {v1, v5}, Lcom/apple/android/music/storeapi/modelprivate/Response;->setStatusCode(I)V

    .line 215
    .line 216
    .line 217
    new-instance v2, Ltb/f;

    .line 218
    .line 219
    invoke-direct {v2, v0, v1}, Ltb/f;-><init>(Lcom/apple/android/music/storeapi/modelprivate/Request;Lcom/apple/android/music/storeapi/modelprivate/Response;)V

    .line 220
    .line 221
    .line 222
    move-object v0, v2

    .line 223
    :goto_4
    iget-object v1, v0, Ltb/f;->b:Lcom/apple/android/music/storeapi/modelprivate/Response;

    .line 224
    .line 225
    invoke-virtual {v1}, Lcom/apple/android/music/storeapi/modelprivate/Response;->getStatusCode()I

    .line 226
    .line 227
    .line 228
    move-result v1

    .line 229
    iget-object v0, v0, Ltb/f;->b:Lcom/apple/android/music/storeapi/modelprivate/Response;

    .line 230
    .line 231
    if-ne v1, v5, :cond_8

    .line 232
    .line 233
    const/4 v1, 0x0

    .line 234
    new-array v2, v1, [B

    .line 235
    .line 236
    invoke-static {v2, v1, v8}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->create([BIZ)Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;

    .line 237
    .line 238
    .line 239
    move-result-object v1

    .line 240
    goto :goto_5

    .line 241
    :cond_8
    const/4 v1, 0x0

    .line 242
    if-eqz v4, :cond_9

    .line 243
    .line 244
    :try_start_2
    invoke-static {v6, v0}, Lcom/apple/android/music/X0;->b(Lcom/apple/android/music/X0;Lcom/apple/android/music/storeapi/modelprivate/Response;)Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;

    .line 245
    .line 246
    .line 247
    move-result-object v1
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    .line 248
    goto :goto_5

    .line 249
    :catch_1
    iget-object v2, v6, Lcom/apple/android/music/X0;->a:Ljava/lang/String;

    .line 250
    .line 251
    invoke-virtual {v0, v5}, Lcom/apple/android/music/storeapi/modelprivate/Response;->setStatusCode(I)V

    .line 252
    .line 253
    .line 254
    new-array v2, v1, [B

    .line 255
    .line 256
    invoke-static {v2, v1, v8}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->create([BIZ)Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;

    .line 257
    .line 258
    .line 259
    move-result-object v1

    .line 260
    goto :goto_5

    .line 261
    :cond_9
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/modelprivate/Response;->getBody()[B

    .line 262
    .line 263
    .line 264
    move-result-object v1

    .line 265
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/modelprivate/Response;->getBody()[B

    .line 266
    .line 267
    .line 268
    move-result-object v2

    .line 269
    array-length v2, v2

    .line 270
    invoke-static {v1, v2, v8}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->create([BIZ)Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;

    .line 271
    .line 272
    .line 273
    move-result-object v1

    .line 274
    :goto_5
    new-instance v2, Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/NetworkResponseKotlin$NetworkResponseKotlinNative;

    .line 275
    .line 276
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/modelprivate/Response;->getStatusCode()I

    .line 277
    .line 278
    .line 279
    move-result v3

    .line 280
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/modelprivate/Response;->getHeaders()Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 281
    .line 282
    .line 283
    move-result-object v0

    .line 284
    invoke-static {v0}, Lbi/H;->y(Ljava/lang/Iterable;)Ljava/util/Map;

    .line 285
    .line 286
    .line 287
    move-result-object v0

    .line 288
    invoke-direct {v2, v3, v1, v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/NetworkResponseKotlin$NetworkResponseKotlinNative;-><init>(ILcom/apple/android/mediaservices/javanative/common/Data$DataPtr;Ljava/util/Map;)V

    .line 289
    .line 290
    .line 291
    return-object v2
.end method
