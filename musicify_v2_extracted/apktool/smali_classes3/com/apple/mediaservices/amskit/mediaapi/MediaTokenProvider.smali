.class public final Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenProvider;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lai/d;
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0008\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J,\u0010\u0006\u001a\u00020\u00072\u0008\u0010\u0008\u001a\u0004\u0018\u00010\t2\u0008\u0010\n\u001a\u0004\u0018\u00010\t2\u0008\u0008\u0002\u0010\u000b\u001a\u00020\u000cH\u0086@\u00a2\u0006\u0002\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000e"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenProvider;",
        "",
        "amsKit",
        "Lcom/apple/mediaservices/amskit/AMSKit;",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/AMSKit;)V",
        "load",
        "Lcom/apple/mediaservices/amskit/mediaapi/MediaToken;",
        "profile",
        "",
        "profileVersion",
        "bundleInfo",
        "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;",
        "(Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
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


# instance fields
.field private final amsKit:Lcom/apple/mediaservices/amskit/AMSKit;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/AMSKit;)V
    .locals 1

    .line 1
    const-string v0, "amsKit"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenProvider;->amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

    .line 10
    .line 11
    return-void
.end method

.method public static synthetic load$default(Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenProvider;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/apple/mediaservices/amskit/AMSException;
        }
    .end annotation

    .line 1
    and-int/lit8 p5, p5, 0x4

    .line 2
    .line 3
    if-eqz p5, :cond_0

    .line 4
    .line 5
    iget-object p3, p0, Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenProvider;->amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

    .line 6
    .line 7
    invoke-virtual {p3}, Lcom/apple/mediaservices/amskit/AMSKit;->getBundleInfo()Lcom/apple/mediaservices/amskit/AndroidBundleInfo;

    .line 8
    .line 9
    .line 10
    move-result-object p3

    .line 11
    :cond_0
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenProvider;->load(Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method


# virtual methods
.method public final load(Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/mediaapi/MediaToken;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/apple/mediaservices/amskit/AMSException;
        }
    .end annotation

    .line 1
    instance-of v0, p4, Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenProvider$load$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p4

    .line 6
    check-cast v0, Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenProvider$load$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenProvider$load$1;->label:I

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
    iput v1, v0, Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenProvider$load$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenProvider$load$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p4}, Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenProvider$load$1;-><init>(Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenProvider;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p4, v0, Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenProvider$load$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenProvider$load$1;->label:I

    .line 30
    .line 31
    const/4 v3, 0x3

    .line 32
    const/4 v4, 0x2

    .line 33
    const/4 v5, 0x1

    .line 34
    const/4 v6, 0x0

    .line 35
    if-eqz v2, :cond_4

    .line 36
    .line 37
    if-eq v2, v5, :cond_3

    .line 38
    .line 39
    if-eq v2, v4, :cond_2

    .line 40
    .line 41
    if-ne v2, v3, :cond_1

    .line 42
    .line 43
    iget-object p0, v0, Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenProvider$load$1;->L$0:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/MediaToken;

    .line 46
    .line 47
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    goto/16 :goto_4

    .line 51
    .line 52
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 53
    .line 54
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 55
    .line 56
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    throw p0

    .line 60
    :cond_2
    iget-object p0, v0, Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenProvider$load$1;->L$1:Ljava/lang/Object;

    .line 61
    .line 62
    check-cast p0, Ljava/lang/AutoCloseable;

    .line 63
    .line 64
    iget-object p1, v0, Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenProvider$load$1;->L$0:Ljava/lang/Object;

    .line 65
    .line 66
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/BagService;

    .line 67
    .line 68
    :try_start_0
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 69
    .line 70
    .line 71
    goto/16 :goto_2

    .line 72
    .line 73
    :catchall_0
    move-exception v0

    .line 74
    move-object p1, v0

    .line 75
    goto/16 :goto_6

    .line 76
    .line 77
    :cond_3
    iget-object p0, v0, Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenProvider$load$1;->L$2:Ljava/lang/Object;

    .line 78
    .line 79
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/MediaTokenProvider;

    .line 80
    .line 81
    iget-object p1, v0, Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenProvider$load$1;->L$1:Ljava/lang/Object;

    .line 82
    .line 83
    check-cast p1, Ljava/lang/AutoCloseable;

    .line 84
    .line 85
    iget-object p2, v0, Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenProvider$load$1;->L$0:Ljava/lang/Object;

    .line 86
    .line 87
    check-cast p2, Lcom/apple/mediaservices/amskit/bindings/BagService;

    .line 88
    .line 89
    :try_start_1
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 90
    .line 91
    .line 92
    goto :goto_1

    .line 93
    :catchall_1
    move-exception v0

    .line 94
    move-object p0, v0

    .line 95
    goto/16 :goto_5

    .line 96
    .line 97
    :cond_4
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    iget-object p4, p0, Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenProvider;->amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

    .line 101
    .line 102
    invoke-virtual {p4}, Lcom/apple/mediaservices/amskit/AMSKit;->getSessionOrThrow()Lcom/apple/mediaservices/amskit/bindings/Session;

    .line 103
    .line 104
    .line 105
    move-result-object p4

    .line 106
    sget-object v2, Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;->Companion:Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$Companion;

    .line 107
    .line 108
    invoke-virtual {v2, p3}, Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$Companion;->invoke(Lcom/apple/mediaservices/amskit/AndroidBundleInfo;)Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;

    .line 109
    .line 110
    .line 111
    move-result-object v2

    .line 112
    new-instance v7, Lcom/apple/mediaservices/amskit/bindings/BagService;

    .line 113
    .line 114
    invoke-direct {v7, p4, p1, p2, v2}, Lcom/apple/mediaservices/amskit/bindings/BagService;-><init>(Lcom/apple/mediaservices/amskit/bindings/Session;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;)V

    .line 115
    .line 116
    .line 117
    invoke-static {p4, v7}, Lcom/apple/mediaservices/amskit/bindings/NetworkMediaTokenProvider;->make(Lcom/apple/mediaservices/amskit/bindings/Session;Lcom/apple/mediaservices/amskit/bindings/BagService;)Lcom/apple/mediaservices/amskit/bindings/MediaTokenProvider;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    :try_start_2
    new-instance p2, Lcom/apple/mediaservices/amskit/accounts/AccountProvider;

    .line 122
    .line 123
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenProvider;->amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

    .line 124
    .line 125
    invoke-direct {p2, p0}, Lcom/apple/mediaservices/amskit/accounts/AccountProvider;-><init>(Lcom/apple/mediaservices/amskit/AMSKit;)V

    .line 126
    .line 127
    .line 128
    invoke-interface {p3}, Lcom/apple/mediaservices/amskit/AndroidBundleInfo;->getIdentifier()Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object p0

    .line 132
    const-string p3, "getIdentifier(...)"

    .line 133
    .line 134
    invoke-static {p0, p3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    iput-object v7, v0, Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenProvider$load$1;->L$0:Ljava/lang/Object;

    .line 138
    .line 139
    iput-object p1, v0, Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenProvider$load$1;->L$1:Ljava/lang/Object;

    .line 140
    .line 141
    iput-object p1, v0, Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenProvider$load$1;->L$2:Ljava/lang/Object;

    .line 142
    .line 143
    iput v5, v0, Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenProvider$load$1;->label:I

    .line 144
    .line 145
    invoke-virtual {p2, p0, v0}, Lcom/apple/mediaservices/amskit/accounts/AccountProvider;->getLocalMediaAccount(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    move-result-object p4

    .line 149
    if-ne p4, v1, :cond_5

    .line 150
    .line 151
    goto :goto_3

    .line 152
    :cond_5
    move-object p0, p1

    .line 153
    move-object p2, v7

    .line 154
    :goto_1
    check-cast p4, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 155
    .line 156
    invoke-interface {p4}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrThrow()Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    move-result-object p3

    .line 160
    check-cast p3, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 161
    .line 162
    if-eqz p3, :cond_8

    .line 163
    .line 164
    invoke-virtual {p3}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;

    .line 165
    .line 166
    .line 167
    move-result-object p3

    .line 168
    invoke-virtual {p0, p3}, Lcom/apple/mediaservices/amskit/bindings/MediaTokenProvider;->load(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;)Lcom/apple/mediaservices/amskit/bindings/MediaTokenTask;

    .line 169
    .line 170
    .line 171
    move-result-object p3

    .line 172
    iput-object p2, v0, Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenProvider$load$1;->L$0:Ljava/lang/Object;

    .line 173
    .line 174
    iput-object p1, v0, Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenProvider$load$1;->L$1:Ljava/lang/Object;

    .line 175
    .line 176
    iput-object v6, v0, Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenProvider$load$1;->L$2:Ljava/lang/Object;

    .line 177
    .line 178
    iput v4, v0, Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenProvider$load$1;->label:I

    .line 179
    .line 180
    invoke-virtual {p3, p0, v0}, Lcom/apple/mediaservices/amskit/bindings/Task;->await(Lorg/bytedeco/javacpp/Pointer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    move-result-object p4
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 184
    if-ne p4, v1, :cond_6

    .line 185
    .line 186
    goto :goto_3

    .line 187
    :cond_6
    move-object p0, p1

    .line 188
    move-object p1, p2

    .line 189
    :goto_2
    :try_start_3
    check-cast p4, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 190
    .line 191
    invoke-interface {p4}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrThrow()Ljava/lang/Object;

    .line 192
    .line 193
    .line 194
    move-result-object p2

    .line 195
    check-cast p2, Lcom/apple/mediaservices/amskit/bindings/MediaToken;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 196
    .line 197
    invoke-static {p0, v6}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 198
    .line 199
    .line 200
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/bindings/MediaTokenRefreshProperties;->make(Lcom/apple/mediaservices/amskit/bindings/BagService;)Lcom/apple/mediaservices/amskit/bindings/MediaTokenRefreshPropertiesGuaranteedTask;

    .line 201
    .line 202
    .line 203
    move-result-object p0

    .line 204
    iput-object p2, v0, Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenProvider$load$1;->L$0:Ljava/lang/Object;

    .line 205
    .line 206
    iput-object v6, v0, Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenProvider$load$1;->L$1:Ljava/lang/Object;

    .line 207
    .line 208
    iput v3, v0, Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenProvider$load$1;->label:I

    .line 209
    .line 210
    invoke-virtual {p0, v6, v0}, Lcom/apple/mediaservices/amskit/bindings/GuaranteedTask;->await(Lorg/bytedeco/javacpp/Pointer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 211
    .line 212
    .line 213
    move-result-object p4

    .line 214
    if-ne p4, v1, :cond_7

    .line 215
    .line 216
    :goto_3
    return-object v1

    .line 217
    :cond_7
    move-object p0, p2

    .line 218
    :goto_4
    check-cast p4, Lcom/apple/mediaservices/amskit/bindings/MediaTokenRefreshProperties;

    .line 219
    .line 220
    new-instance p1, Lcom/apple/mediaservices/amskit/mediaapi/MediaToken;

    .line 221
    .line 222
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 223
    .line 224
    .line 225
    invoke-static {p4}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 226
    .line 227
    .line 228
    invoke-direct {p1, p0, p4}, Lcom/apple/mediaservices/amskit/mediaapi/MediaToken;-><init>(Lcom/apple/mediaservices/amskit/bindings/MediaToken;Lcom/apple/mediaservices/amskit/bindings/MediaTokenRefreshProperties;)V

    .line 229
    .line 230
    .line 231
    return-object p1

    .line 232
    :cond_8
    :try_start_4
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSException;

    .line 233
    .line 234
    sget-object v1, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->noAccount:Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;

    .line 235
    .line 236
    sget-object v2, Lcom/apple/mediaservices/amskit/AMSException$Category;->Accounts:Lcom/apple/mediaservices/amskit/AMSException$Category;

    .line 237
    .line 238
    const-string v3, "no account found"

    .line 239
    .line 240
    const/4 v5, 0x0

    .line 241
    const/4 v6, 0x0

    .line 242
    const/16 v7, 0x38

    .line 243
    .line 244
    const/4 v8, 0x0

    .line 245
    const/4 v4, 0x0

    .line 246
    invoke-direct/range {v0 .. v8}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;Lcom/apple/mediaservices/amskit/AMSException$Category;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    .line 247
    .line 248
    .line 249
    throw v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 250
    :goto_5
    move-object v9, p1

    .line 251
    move-object p1, p0

    .line 252
    move-object p0, v9

    .line 253
    :goto_6
    :try_start_5
    throw p1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 254
    :catchall_2
    move-exception v0

    .line 255
    move-object p2, v0

    .line 256
    invoke-static {p0, p1}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 257
    .line 258
    .line 259
    throw p2
.end method
