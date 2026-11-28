.class public final Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J*\u0010\t\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0008\"\n\u0008\u0000\u0010\u0005\u0018\u0001*\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0082\u0008\u00a2\u0006\u0004\u0008\t\u0010\nJ;\u0010\u0010\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0008\"\n\u0008\u0000\u0010\u0005\u0018\u0001*\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u000c\u0010\r\u001a\u0008\u0012\u0004\u0012\u00020\u000c0\u000bH\u0080\u0008\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0013\u0010\u0012\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u0011\u00a2\u0006\u0004\u0008\u0012\u0010\u0013\u0082\u0002\u0007\n\u0005\u0008\u009920\u0001\u00a8\u0006\u0014"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse$Companion;",
        "",
        "<init>",
        "()V",
        "Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;",
        "T",
        "Lcom/apple/mediaservices/amskit/network/HTTPResponse;",
        "response",
        "Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "parseJson",
        "(Lcom/apple/mediaservices/amskit/network/HTTPResponse;)Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "Lkotlin/Function0;",
        "",
        "lazyMessage",
        "parseFromSuccessfulResponse$AMSKit_fullRelease",
        "(Lcom/apple/mediaservices/amskit/network/HTTPResponse;Loi/a;)Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "parseFromSuccessfulResponse",
        "Lbk/c;",
        "serializer",
        "()Lbk/c;",
        "AMSKit_fullRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse$Companion;-><init>()V

    return-void
.end method

.method private final parseJson(Lcom/apple/mediaservices/amskit/network/HTTPResponse;)Lcom/apple/mediaservices/amskit/bindings/Expected;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;",
            ">(",
            "Lcom/apple/mediaservices/amskit/network/HTTPResponse;",
            ")",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "TT;>;"
        }
    .end annotation

    .line 1
    sget-object p0, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 2
    .line 3
    :try_start_0
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->getDecodedObject()Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {p1}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrThrow()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 12
    .line 13
    invoke-static {}, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponseKt;->getCommerceJson()Lgk/c;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const/4 v1, 0x1

    .line 18
    const/4 v2, 0x0

    .line 19
    invoke-static {p1, v2, v1, v2}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;->toJson$default(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Ljava/util/EnumSet;ILjava/lang/Object;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    iget-object p1, v0, Lgk/c;->b:Lik/c;

    .line 23
    .line 24
    invoke-static {}, Lkotlin/jvm/internal/l;->l()V

    .line 25
    .line 26
    .line 27
    throw v2
    :try_end_0
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    :goto_0
    move-object v5, p1

    .line 29
    goto :goto_1

    .line 30
    :catchall_0
    move-exception v0

    .line 31
    move-object p1, v0

    .line 32
    goto :goto_0

    .line 33
    :catch_0
    move-exception v0

    .line 34
    move-object p1, v0

    .line 35
    goto :goto_2

    .line 36
    :goto_1
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSException;

    .line 37
    .line 38
    sget-object v1, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->jniError:Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;

    .line 39
    .line 40
    sget-object v2, Lcom/apple/mediaservices/amskit/AMSException$Category;->Jni:Lcom/apple/mediaservices/amskit/AMSException$Category;

    .line 41
    .line 42
    const/4 v4, 0x0

    .line 43
    const/4 v6, 0x0

    .line 44
    const-string v3, "unknown jni error"

    .line 45
    .line 46
    const/16 v7, 0x28

    .line 47
    .line 48
    const/4 v8, 0x0

    .line 49
    invoke-direct/range {v0 .. v8}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;Lcom/apple/mediaservices/amskit/AMSException$Category;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    goto :goto_3

    .line 57
    :goto_2
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    :goto_3
    return-object p0
.end method


# virtual methods
.method public final parseFromSuccessfulResponse$AMSKit_fullRelease(Lcom/apple/mediaservices/amskit/network/HTTPResponse;Loi/a;)Lcom/apple/mediaservices/amskit/bindings/Expected;
    .locals 19
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;",
            ">(",
            "Lcom/apple/mediaservices/amskit/network/HTTPResponse;",
            "Loi/a<",
            "Ljava/lang/String;",
            ">;)",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "TT;>;"
        }
    .end annotation

    .line 1
    move-object/from16 v1, p1

    .line 2
    .line 3
    const-string v0, "response"

    .line 4
    .line 5
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string v0, "lazyMessage"

    .line 9
    .line 10
    move-object/from16 v2, p2

    .line 11
    .line 12
    invoke-static {v2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    new-instance v3, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse$Companion$parseFromSuccessfulResponse$httpResponseBodyUserInfo$1;

    .line 16
    .line 17
    invoke-direct {v3, v1}, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse$Companion$parseFromSuccessfulResponse$httpResponseBodyUserInfo$1;-><init>(Lcom/apple/mediaservices/amskit/network/HTTPResponse;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1}, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->successfulStatusCodeOrError$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/AMSException;

    .line 21
    .line 22
    .line 23
    move-result-object v9

    .line 24
    const/4 v0, 0x1

    .line 25
    const/4 v4, 0x0

    .line 26
    if-eqz v9, :cond_0

    .line 27
    .line 28
    sget-object v2, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 29
    .line 30
    new-instance v3, Ljava/lang/StringBuilder;

    .line 31
    .line 32
    const-string v5, "Response returned unsuccessful status code "

    .line 33
    .line 34
    invoke-direct {v3, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v1}, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->getStatusCode()I

    .line 38
    .line 39
    .line 40
    move-result v5

    .line 41
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v5

    .line 48
    sget-object v3, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;->Companion:Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse$Companion;

    .line 49
    .line 50
    :try_start_0
    invoke-virtual {v1}, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->getDecodedObject()Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    invoke-interface {v1}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrThrow()Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    check-cast v1, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 59
    .line 60
    invoke-static {}, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponseKt;->getCommerceJson()Lgk/c;

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    invoke-static {v1, v4, v0, v4}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;->toJson$default(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Ljava/util/EnumSet;ILjava/lang/Object;)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    iget-object v0, v3, Lgk/c;->b:Lik/c;

    .line 68
    .line 69
    invoke-static {}, Lkotlin/jvm/internal/l;->l()V

    .line 70
    .line 71
    .line 72
    throw v4
    :try_end_0
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 73
    :goto_0
    move-object v15, v0

    .line 74
    goto :goto_1

    .line 75
    :catchall_0
    move-exception v0

    .line 76
    goto :goto_0

    .line 77
    :catch_0
    move-exception v0

    .line 78
    goto :goto_2

    .line 79
    :goto_1
    new-instance v10, Lcom/apple/mediaservices/amskit/AMSException;

    .line 80
    .line 81
    sget-object v11, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->jniError:Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;

    .line 82
    .line 83
    sget-object v12, Lcom/apple/mediaservices/amskit/AMSException$Category;->Jni:Lcom/apple/mediaservices/amskit/AMSException$Category;

    .line 84
    .line 85
    const/4 v14, 0x0

    .line 86
    const/16 v16, 0x0

    .line 87
    .line 88
    const-string v13, "unknown jni error"

    .line 89
    .line 90
    const/16 v17, 0x28

    .line 91
    .line 92
    const/16 v18, 0x0

    .line 93
    .line 94
    invoke-direct/range {v10 .. v18}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;Lcom/apple/mediaservices/amskit/AMSException$Category;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {v2, v10}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    goto :goto_3

    .line 102
    :goto_2
    invoke-virtual {v2, v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    :goto_3
    invoke-interface {v0}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrNull()Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    move-object v6, v0

    .line 111
    check-cast v6, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;

    .line 112
    .line 113
    new-instance v4, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceException;

    .line 114
    .line 115
    const/16 v10, 0xc

    .line 116
    .line 117
    const/4 v11, 0x0

    .line 118
    const/4 v7, 0x0

    .line 119
    const/4 v8, 0x0

    .line 120
    invoke-direct/range {v4 .. v11}, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceException;-><init>(Ljava/lang/String;Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;Lcom/apple/mediaservices/amskit/AMSErrorCode;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Ljava/lang/Throwable;ILkotlin/jvm/internal/g;)V

    .line 121
    .line 122
    .line 123
    invoke-virtual {v2, v4}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    return-object v0

    .line 128
    :cond_0
    sget-object v5, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 129
    .line 130
    :try_start_1
    invoke-virtual {v1}, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->getDecodedObject()Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 131
    .line 132
    .line 133
    move-result-object v6

    .line 134
    invoke-interface {v6}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrThrow()Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object v6

    .line 138
    check-cast v6, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 139
    .line 140
    invoke-static {}, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponseKt;->getCommerceJson()Lgk/c;

    .line 141
    .line 142
    .line 143
    move-result-object v7

    .line 144
    invoke-static {v6, v4, v0, v4}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;->toJson$default(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Ljava/util/EnumSet;ILjava/lang/Object;)Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    iget-object v0, v7, Lgk/c;->b:Lik/c;

    .line 148
    .line 149
    invoke-static {}, Lkotlin/jvm/internal/l;->l()V

    .line 150
    .line 151
    .line 152
    throw v4
    :try_end_1
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 153
    :goto_4
    move-object v11, v0

    .line 154
    goto :goto_5

    .line 155
    :catchall_1
    move-exception v0

    .line 156
    goto :goto_4

    .line 157
    :catch_1
    move-exception v0

    .line 158
    goto :goto_6

    .line 159
    :goto_5
    new-instance v6, Lcom/apple/mediaservices/amskit/AMSException;

    .line 160
    .line 161
    sget-object v7, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->jniError:Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;

    .line 162
    .line 163
    sget-object v8, Lcom/apple/mediaservices/amskit/AMSException$Category;->Jni:Lcom/apple/mediaservices/amskit/AMSException$Category;

    .line 164
    .line 165
    const/4 v10, 0x0

    .line 166
    const/4 v12, 0x0

    .line 167
    const-string v9, "unknown jni error"

    .line 168
    .line 169
    const/16 v13, 0x28

    .line 170
    .line 171
    const/4 v14, 0x0

    .line 172
    invoke-direct/range {v6 .. v14}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;Lcom/apple/mediaservices/amskit/AMSException$Category;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    .line 173
    .line 174
    .line 175
    invoke-virtual {v5, v6}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 176
    .line 177
    .line 178
    move-result-object v0

    .line 179
    goto :goto_7

    .line 180
    :goto_6
    invoke-virtual {v5, v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 181
    .line 182
    .line 183
    move-result-object v0

    .line 184
    :goto_7
    instance-of v5, v0, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 185
    .line 186
    if-eqz v5, :cond_3

    .line 187
    .line 188
    check-cast v0, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 189
    .line 190
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;->getValue()Ljava/lang/Object;

    .line 191
    .line 192
    .line 193
    move-result-object v0

    .line 194
    move-object v7, v0

    .line 195
    check-cast v7, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;

    .line 196
    .line 197
    invoke-virtual {v7}, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;->hasError()Z

    .line 198
    .line 199
    .line 200
    move-result v0

    .line 201
    if-eqz v0, :cond_2

    .line 202
    .line 203
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 204
    .line 205
    new-instance v1, Ljava/lang/StringBuilder;

    .line 206
    .line 207
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 208
    .line 209
    .line 210
    invoke-interface {v2}, Loi/a;->invoke()Ljava/lang/Object;

    .line 211
    .line 212
    .line 213
    move-result-object v2

    .line 214
    check-cast v2, Ljava/lang/String;

    .line 215
    .line 216
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 217
    .line 218
    .line 219
    const-string v2, " failed "

    .line 220
    .line 221
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 222
    .line 223
    .line 224
    invoke-virtual {v7}, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;->getError()Ljava/lang/String;

    .line 225
    .line 226
    .line 227
    move-result-object v2

    .line 228
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 229
    .line 230
    .line 231
    const-string v2, "/["

    .line 232
    .line 233
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 234
    .line 235
    .line 236
    invoke-virtual {v7}, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;->getErrors()[Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceError;

    .line 237
    .line 238
    .line 239
    move-result-object v8

    .line 240
    if-eqz v8, :cond_1

    .line 241
    .line 242
    const/4 v11, 0x0

    .line 243
    const/4 v12, 0x0

    .line 244
    const/4 v9, 0x0

    .line 245
    const/4 v10, 0x0

    .line 246
    const/16 v13, 0x3f

    .line 247
    .line 248
    invoke-static/range {v8 .. v13}, Lbi/n;->b0([Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 249
    .line 250
    .line 251
    move-result-object v4

    .line 252
    :cond_1
    const/16 v2, 0x5d

    .line 253
    .line 254
    invoke-static {v1, v4, v2}, LH/a;->f(Ljava/lang/StringBuilder;Ljava/lang/String;C)Ljava/lang/String;

    .line 255
    .line 256
    .line 257
    move-result-object v6

    .line 258
    invoke-interface {v3}, Loi/a;->invoke()Ljava/lang/Object;

    .line 259
    .line 260
    .line 261
    move-result-object v1

    .line 262
    move-object v9, v1

    .line 263
    check-cast v9, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 264
    .line 265
    new-instance v5, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceException;

    .line 266
    .line 267
    const/4 v8, 0x0

    .line 268
    const/4 v10, 0x0

    .line 269
    const/16 v11, 0x14

    .line 270
    .line 271
    const/4 v12, 0x0

    .line 272
    invoke-direct/range {v5 .. v12}, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceException;-><init>(Ljava/lang/String;Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;Lcom/apple/mediaservices/amskit/AMSErrorCode;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Ljava/lang/Throwable;ILkotlin/jvm/internal/g;)V

    .line 273
    .line 274
    .line 275
    invoke-virtual {v0, v5}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 276
    .line 277
    .line 278
    move-result-object v0

    .line 279
    return-object v0

    .line 280
    :cond_2
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 281
    .line 282
    invoke-virtual {v0, v7}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->success(Ljava/lang/Object;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 283
    .line 284
    .line 285
    move-result-object v0

    .line 286
    return-object v0

    .line 287
    :cond_3
    instance-of v4, v0, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 288
    .line 289
    if-eqz v4, :cond_4

    .line 290
    .line 291
    check-cast v0, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 292
    .line 293
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;->getException()Lcom/apple/mediaservices/amskit/AMSException;

    .line 294
    .line 295
    .line 296
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 297
    .line 298
    new-instance v4, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceException;

    .line 299
    .line 300
    new-instance v5, Ljava/lang/StringBuilder;

    .line 301
    .line 302
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 303
    .line 304
    .line 305
    invoke-interface {v2}, Loi/a;->invoke()Ljava/lang/Object;

    .line 306
    .line 307
    .line 308
    move-result-object v2

    .line 309
    check-cast v2, Ljava/lang/String;

    .line 310
    .line 311
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 312
    .line 313
    .line 314
    const-string v2, " json parse failed. HTTP status code = "

    .line 315
    .line 316
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 317
    .line 318
    .line 319
    invoke-virtual {v1}, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->getStatusCode()I

    .line 320
    .line 321
    .line 322
    move-result v1

    .line 323
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 324
    .line 325
    .line 326
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 327
    .line 328
    .line 329
    move-result-object v5

    .line 330
    invoke-interface {v3}, Loi/a;->invoke()Ljava/lang/Object;

    .line 331
    .line 332
    .line 333
    move-result-object v1

    .line 334
    move-object v8, v1

    .line 335
    check-cast v8, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 336
    .line 337
    const/4 v7, 0x0

    .line 338
    const/4 v9, 0x0

    .line 339
    const/4 v6, 0x0

    .line 340
    const/16 v10, 0x16

    .line 341
    .line 342
    const/4 v11, 0x0

    .line 343
    invoke-direct/range {v4 .. v11}, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceException;-><init>(Ljava/lang/String;Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;Lcom/apple/mediaservices/amskit/AMSErrorCode;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Ljava/lang/Throwable;ILkotlin/jvm/internal/g;)V

    .line 344
    .line 345
    .line 346
    invoke-virtual {v0, v4}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 347
    .line 348
    .line 349
    move-result-object v0

    .line 350
    return-object v0

    .line 351
    :cond_4
    new-instance v0, Lai/n;

    .line 352
    .line 353
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 354
    .line 355
    .line 356
    throw v0
.end method

.method public final serializer()Lbk/c;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lbk/c<",
            "Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object p0, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse$$serializer;->INSTANCE:Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse$$serializer;

    .line 2
    .line 3
    return-object p0
.end method
