.class public final Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponseKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u001a1\u0010\u0006\u001a\u00020\u0002\"\n\u0008\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u00022\u000c\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u0003H\u0080\u0008\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u0006\u0010\u0007\"\u001a\u0010\t\u001a\u00020\u00088\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\t\u0010\n\u001a\u0004\u0008\u000b\u0010\u000c\u0082\u0002\u0007\n\u0005\u0008\u009920\u0001\u00a8\u0006\r"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;",
        "T",
        "Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Result;",
        "Lkotlin/Function0;",
        "",
        "lazyMessage",
        "requireSuccessfulCommerceResponse",
        "(Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Result;Loi/a;)Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Result;",
        "Lgk/c;",
        "commerceJson",
        "Lgk/c;",
        "getCommerceJson",
        "()Lgk/c;",
        "AMSKit_fullRelease"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field private static final commerceJson:Lgk/c;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LBc/d;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-direct {v0, v1}, LBc/d;-><init>(I)V

    .line 5
    .line 6
    .line 7
    invoke-static {v0}, Lgk/s;->a(Loi/l;)Lgk/r;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sput-object v0, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponseKt;->commerceJson:Lgk/c;

    .line 12
    .line 13
    return-void
.end method

.method public static synthetic a(Lgk/g;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponseKt;->commerceJson$lambda$0(Lgk/g;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final commerceJson$lambda$0(Lgk/g;)Lkotlin/Unit;
    .locals 1

    .line 1
    const-string v0, "$this$Json"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lgk/g;->c:Z

    .line 8
    .line 9
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    .line 11
    return-object p0
.end method

.method public static final getCommerceJson()Lgk/c;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponseKt;->commerceJson:Lgk/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final requireSuccessfulCommerceResponse(Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Result;Loi/a;)Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Result;
    .locals 20
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;",
            ">(",
            "Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Result;",
            "Loi/a<",
            "Ljava/lang/String;",
            ">;)",
            "Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Result;"
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    const-string v0, "<this>"

    .line 4
    .line 5
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string v0, "lazyMessage"

    .line 9
    .line 10
    move-object/from16 v2, p1

    .line 11
    .line 12
    invoke-static {v2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    sget-object v0, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;->Companion:Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse$Companion;

    .line 16
    .line 17
    invoke-virtual {v1}, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Result;->getHttpResponse()Lcom/apple/mediaservices/amskit/network/HTTPResponse;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    new-instance v4, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse$Companion$parseFromSuccessfulResponse$httpResponseBodyUserInfo$1;

    .line 22
    .line 23
    invoke-direct {v4, v3}, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse$Companion$parseFromSuccessfulResponse$httpResponseBodyUserInfo$1;-><init>(Lcom/apple/mediaservices/amskit/network/HTTPResponse;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v3}, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->successfulStatusCodeOrError$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/AMSException;

    .line 27
    .line 28
    .line 29
    move-result-object v10

    .line 30
    const/4 v0, 0x1

    .line 31
    const/4 v5, 0x0

    .line 32
    if-eqz v10, :cond_0

    .line 33
    .line 34
    sget-object v2, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 35
    .line 36
    new-instance v4, Ljava/lang/StringBuilder;

    .line 37
    .line 38
    const-string v6, "Response returned unsuccessful status code "

    .line 39
    .line 40
    invoke-direct {v4, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v3}, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->getStatusCode()I

    .line 44
    .line 45
    .line 46
    move-result v6

    .line 47
    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v6

    .line 54
    :try_start_0
    invoke-virtual {v3}, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->getDecodedObject()Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    invoke-interface {v3}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrThrow()Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    check-cast v3, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 63
    .line 64
    invoke-static {}, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponseKt;->getCommerceJson()Lgk/c;

    .line 65
    .line 66
    .line 67
    move-result-object v4

    .line 68
    invoke-static {v3, v5, v0, v5}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;->toJson$default(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Ljava/util/EnumSet;ILjava/lang/Object;)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    iget-object v0, v4, Lgk/c;->b:Lik/c;

    .line 72
    .line 73
    invoke-static {}, Lkotlin/jvm/internal/l;->l()V

    .line 74
    .line 75
    .line 76
    throw v5
    :try_end_0
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 77
    :goto_0
    move-object/from16 v16, v0

    .line 78
    .line 79
    goto :goto_1

    .line 80
    :catchall_0
    move-exception v0

    .line 81
    goto :goto_0

    .line 82
    :catch_0
    move-exception v0

    .line 83
    goto :goto_2

    .line 84
    :goto_1
    new-instance v11, Lcom/apple/mediaservices/amskit/AMSException;

    .line 85
    .line 86
    sget-object v12, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->jniError:Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;

    .line 87
    .line 88
    sget-object v13, Lcom/apple/mediaservices/amskit/AMSException$Category;->Jni:Lcom/apple/mediaservices/amskit/AMSException$Category;

    .line 89
    .line 90
    const/4 v15, 0x0

    .line 91
    const/16 v17, 0x0

    .line 92
    .line 93
    const-string v14, "unknown jni error"

    .line 94
    .line 95
    const/16 v18, 0x28

    .line 96
    .line 97
    const/16 v19, 0x0

    .line 98
    .line 99
    invoke-direct/range {v11 .. v19}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;Lcom/apple/mediaservices/amskit/AMSException$Category;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {v2, v11}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    goto :goto_3

    .line 107
    :goto_2
    invoke-virtual {v2, v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    :goto_3
    invoke-interface {v0}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrNull()Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    move-object v7, v0

    .line 116
    check-cast v7, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;

    .line 117
    .line 118
    new-instance v5, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceException;

    .line 119
    .line 120
    const/16 v11, 0xc

    .line 121
    .line 122
    const/4 v12, 0x0

    .line 123
    const/4 v8, 0x0

    .line 124
    const/4 v9, 0x0

    .line 125
    invoke-direct/range {v5 .. v12}, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceException;-><init>(Ljava/lang/String;Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;Lcom/apple/mediaservices/amskit/AMSErrorCode;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Ljava/lang/Throwable;ILkotlin/jvm/internal/g;)V

    .line 126
    .line 127
    .line 128
    invoke-virtual {v2, v5}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 129
    .line 130
    .line 131
    move-result-object v0

    .line 132
    goto/16 :goto_8

    .line 133
    .line 134
    :cond_0
    sget-object v6, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 135
    .line 136
    :try_start_1
    invoke-virtual {v3}, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->getDecodedObject()Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 137
    .line 138
    .line 139
    move-result-object v7

    .line 140
    invoke-interface {v7}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrThrow()Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object v7

    .line 144
    check-cast v7, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 145
    .line 146
    invoke-static {}, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponseKt;->getCommerceJson()Lgk/c;

    .line 147
    .line 148
    .line 149
    move-result-object v8

    .line 150
    invoke-static {v7, v5, v0, v5}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;->toJson$default(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Ljava/util/EnumSet;ILjava/lang/Object;)Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    iget-object v0, v8, Lgk/c;->b:Lik/c;

    .line 154
    .line 155
    invoke-static {}, Lkotlin/jvm/internal/l;->l()V

    .line 156
    .line 157
    .line 158
    throw v5
    :try_end_1
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 159
    :goto_4
    move-object v12, v0

    .line 160
    goto :goto_5

    .line 161
    :catchall_1
    move-exception v0

    .line 162
    goto :goto_4

    .line 163
    :catch_1
    move-exception v0

    .line 164
    goto :goto_6

    .line 165
    :goto_5
    new-instance v7, Lcom/apple/mediaservices/amskit/AMSException;

    .line 166
    .line 167
    sget-object v8, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->jniError:Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;

    .line 168
    .line 169
    sget-object v9, Lcom/apple/mediaservices/amskit/AMSException$Category;->Jni:Lcom/apple/mediaservices/amskit/AMSException$Category;

    .line 170
    .line 171
    const/4 v11, 0x0

    .line 172
    const/4 v13, 0x0

    .line 173
    const-string v10, "unknown jni error"

    .line 174
    .line 175
    const/16 v14, 0x28

    .line 176
    .line 177
    const/4 v15, 0x0

    .line 178
    invoke-direct/range {v7 .. v15}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;Lcom/apple/mediaservices/amskit/AMSException$Category;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    .line 179
    .line 180
    .line 181
    invoke-virtual {v6, v7}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 182
    .line 183
    .line 184
    move-result-object v0

    .line 185
    goto :goto_7

    .line 186
    :goto_6
    invoke-virtual {v6, v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 187
    .line 188
    .line 189
    move-result-object v0

    .line 190
    :goto_7
    instance-of v6, v0, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 191
    .line 192
    if-eqz v6, :cond_3

    .line 193
    .line 194
    check-cast v0, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 195
    .line 196
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;->getValue()Ljava/lang/Object;

    .line 197
    .line 198
    .line 199
    move-result-object v0

    .line 200
    move-object v8, v0

    .line 201
    check-cast v8, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;

    .line 202
    .line 203
    invoke-virtual {v8}, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;->hasError()Z

    .line 204
    .line 205
    .line 206
    move-result v0

    .line 207
    if-eqz v0, :cond_2

    .line 208
    .line 209
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 210
    .line 211
    new-instance v3, Ljava/lang/StringBuilder;

    .line 212
    .line 213
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 214
    .line 215
    .line 216
    invoke-interface {v2}, Loi/a;->invoke()Ljava/lang/Object;

    .line 217
    .line 218
    .line 219
    move-result-object v2

    .line 220
    check-cast v2, Ljava/lang/String;

    .line 221
    .line 222
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 223
    .line 224
    .line 225
    const-string v2, " failed "

    .line 226
    .line 227
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 228
    .line 229
    .line 230
    invoke-virtual {v8}, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;->getError()Ljava/lang/String;

    .line 231
    .line 232
    .line 233
    move-result-object v2

    .line 234
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 235
    .line 236
    .line 237
    const-string v2, "/["

    .line 238
    .line 239
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 240
    .line 241
    .line 242
    invoke-virtual {v8}, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;->getErrors()[Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceError;

    .line 243
    .line 244
    .line 245
    move-result-object v9

    .line 246
    if-eqz v9, :cond_1

    .line 247
    .line 248
    const/4 v12, 0x0

    .line 249
    const/4 v13, 0x0

    .line 250
    const/4 v10, 0x0

    .line 251
    const/4 v11, 0x0

    .line 252
    const/16 v14, 0x3f

    .line 253
    .line 254
    invoke-static/range {v9 .. v14}, Lbi/n;->b0([Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 255
    .line 256
    .line 257
    move-result-object v5

    .line 258
    :cond_1
    const/16 v2, 0x5d

    .line 259
    .line 260
    invoke-static {v3, v5, v2}, LH/a;->f(Ljava/lang/StringBuilder;Ljava/lang/String;C)Ljava/lang/String;

    .line 261
    .line 262
    .line 263
    move-result-object v7

    .line 264
    invoke-interface {v4}, Loi/a;->invoke()Ljava/lang/Object;

    .line 265
    .line 266
    .line 267
    move-result-object v2

    .line 268
    move-object v10, v2

    .line 269
    check-cast v10, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 270
    .line 271
    new-instance v6, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceException;

    .line 272
    .line 273
    const/4 v9, 0x0

    .line 274
    const/4 v11, 0x0

    .line 275
    const/16 v12, 0x14

    .line 276
    .line 277
    const/4 v13, 0x0

    .line 278
    invoke-direct/range {v6 .. v13}, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceException;-><init>(Ljava/lang/String;Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;Lcom/apple/mediaservices/amskit/AMSErrorCode;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Ljava/lang/Throwable;ILkotlin/jvm/internal/g;)V

    .line 279
    .line 280
    .line 281
    invoke-virtual {v0, v6}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 282
    .line 283
    .line 284
    move-result-object v0

    .line 285
    goto :goto_8

    .line 286
    :cond_2
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 287
    .line 288
    invoke-virtual {v0, v8}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->success(Ljava/lang/Object;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 289
    .line 290
    .line 291
    move-result-object v0

    .line 292
    goto :goto_8

    .line 293
    :cond_3
    instance-of v5, v0, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 294
    .line 295
    if-eqz v5, :cond_4

    .line 296
    .line 297
    check-cast v0, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 298
    .line 299
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;->getException()Lcom/apple/mediaservices/amskit/AMSException;

    .line 300
    .line 301
    .line 302
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 303
    .line 304
    new-instance v5, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceException;

    .line 305
    .line 306
    new-instance v6, Ljava/lang/StringBuilder;

    .line 307
    .line 308
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 309
    .line 310
    .line 311
    invoke-interface {v2}, Loi/a;->invoke()Ljava/lang/Object;

    .line 312
    .line 313
    .line 314
    move-result-object v2

    .line 315
    check-cast v2, Ljava/lang/String;

    .line 316
    .line 317
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 318
    .line 319
    .line 320
    const-string v2, " json parse failed. HTTP status code = "

    .line 321
    .line 322
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 323
    .line 324
    .line 325
    invoke-virtual {v3}, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->getStatusCode()I

    .line 326
    .line 327
    .line 328
    move-result v2

    .line 329
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 330
    .line 331
    .line 332
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 333
    .line 334
    .line 335
    move-result-object v6

    .line 336
    invoke-interface {v4}, Loi/a;->invoke()Ljava/lang/Object;

    .line 337
    .line 338
    .line 339
    move-result-object v2

    .line 340
    move-object v9, v2

    .line 341
    check-cast v9, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 342
    .line 343
    const/4 v8, 0x0

    .line 344
    const/4 v10, 0x0

    .line 345
    const/4 v7, 0x0

    .line 346
    const/16 v11, 0x16

    .line 347
    .line 348
    const/4 v12, 0x0

    .line 349
    invoke-direct/range {v5 .. v12}, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceException;-><init>(Ljava/lang/String;Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;Lcom/apple/mediaservices/amskit/AMSErrorCode;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Ljava/lang/Throwable;ILkotlin/jvm/internal/g;)V

    .line 350
    .line 351
    .line 352
    invoke-virtual {v0, v5}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 353
    .line 354
    .line 355
    move-result-object v0

    .line 356
    :goto_8
    invoke-interface {v0}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrThrow()Ljava/lang/Object;

    .line 357
    .line 358
    .line 359
    return-object v1

    .line 360
    :cond_4
    new-instance v0, Lai/n;

    .line 361
    .line 362
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 363
    .line 364
    .line 365
    throw v0
.end method
