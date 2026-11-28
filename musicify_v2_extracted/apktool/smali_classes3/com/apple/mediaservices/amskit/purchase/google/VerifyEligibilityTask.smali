.class public final Lcom/apple/mediaservices/amskit/purchase/google/VerifyEligibilityTask;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/purchase/google/VerifyEligibilityTask$BagKeys;,
        Lcom/apple/mediaservices/amskit/purchase/google/VerifyEligibilityTask$Options;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u00c6\u0002\u0018\u00002\u00020\u0001:\u0002\u0016\u0017B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003JV\u0010\u0014\u001a\u0008\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0008\u0010\t\u001a\u0004\u0018\u00010\u00082\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000c2\u0014\u0008\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eH\u0086@\u00a2\u0006\u0004\u0008\u0014\u0010\u0015\u00a8\u0006\u0018"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/purchase/google/VerifyEligibilityTask;",
        "",
        "<init>",
        "()V",
        "Lcom/apple/mediaservices/amskit/AMSKit;",
        "amsKit",
        "Lcom/apple/mediaservices/amskit/bag/Bag;",
        "bag",
        "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
        "account",
        "Landroid/content/Context;",
        "context",
        "Lcom/apple/mediaservices/amskit/purchase/google/VerifyEligibilityTask$Options;",
        "options",
        "Lkotlin/Function1;",
        "Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$OptionsBuilder;",
        "",
        "configureHandler",
        "Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Result;",
        "perform",
        "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Landroid/content/Context;Lcom/apple/mediaservices/amskit/purchase/google/VerifyEligibilityTask$Options;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "BagKeys",
        "Options",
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


# static fields
.field public static final INSTANCE:Lcom/apple/mediaservices/amskit/purchase/google/VerifyEligibilityTask;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/purchase/google/VerifyEligibilityTask;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/mediaservices/amskit/purchase/google/VerifyEligibilityTask;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/mediaservices/amskit/purchase/google/VerifyEligibilityTask;->INSTANCE:Lcom/apple/mediaservices/amskit/purchase/google/VerifyEligibilityTask;

    .line 7
    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic a(Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$OptionsBuilder;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/purchase/google/VerifyEligibilityTask;->perform$lambda$0(Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$OptionsBuilder;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic perform$default(Lcom/apple/mediaservices/amskit/purchase/google/VerifyEligibilityTask;Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Landroid/content/Context;Lcom/apple/mediaservices/amskit/purchase/google/VerifyEligibilityTask$Options;Loi/l;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    and-int/lit8 v0, p8, 0x20

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v0, LEc/a;

    .line 6
    .line 7
    const/4 v1, 0x3

    .line 8
    invoke-direct {v0, v1}, LEc/a;-><init>(I)V

    .line 9
    .line 10
    .line 11
    move-object v8, v0

    .line 12
    :goto_0
    move-object v2, p0

    .line 13
    move-object v3, p1

    .line 14
    move-object v4, p2

    .line 15
    move-object v5, p3

    .line 16
    move-object v6, p4

    .line 17
    move-object v7, p5

    .line 18
    move-object/from16 v9, p7

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_0
    move-object/from16 v8, p6

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :goto_1
    invoke-virtual/range {v2 .. v9}, Lcom/apple/mediaservices/amskit/purchase/google/VerifyEligibilityTask;->perform(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Landroid/content/Context;Lcom/apple/mediaservices/amskit/purchase/google/VerifyEligibilityTask$Options;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0
.end method

.method private static final perform$lambda$0(Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$OptionsBuilder;)Lkotlin/Unit;
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 7
    .line 8
    return-object p0
.end method


# virtual methods
.method public final perform(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Landroid/content/Context;Lcom/apple/mediaservices/amskit/purchase/google/VerifyEligibilityTask$Options;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 27
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/AMSKit;",
            "Lcom/apple/mediaservices/amskit/bag/Bag;",
            "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
            "Landroid/content/Context;",
            "Lcom/apple/mediaservices/amskit/purchase/google/VerifyEligibilityTask$Options;",
            "Loi/l<",
            "-",
            "Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$OptionsBuilder;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Result;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    move-object/from16 v2, p7

    .line 6
    .line 7
    const-string v3, "Eligibility check json parse failed. HTTP status code = "

    .line 8
    .line 9
    const-string v4, "Eligibility check failed "

    .line 10
    .line 11
    const-string v5, "Response returned unsuccessful status code "

    .line 12
    .line 13
    instance-of v6, v2, Lcom/apple/mediaservices/amskit/purchase/google/VerifyEligibilityTask$perform$1;

    .line 14
    .line 15
    if-eqz v6, :cond_0

    .line 16
    .line 17
    move-object v6, v2

    .line 18
    check-cast v6, Lcom/apple/mediaservices/amskit/purchase/google/VerifyEligibilityTask$perform$1;

    .line 19
    .line 20
    iget v7, v6, Lcom/apple/mediaservices/amskit/purchase/google/VerifyEligibilityTask$perform$1;->label:I

    .line 21
    .line 22
    const/high16 v8, -0x80000000

    .line 23
    .line 24
    and-int v9, v7, v8

    .line 25
    .line 26
    if-eqz v9, :cond_0

    .line 27
    .line 28
    sub-int/2addr v7, v8

    .line 29
    iput v7, v6, Lcom/apple/mediaservices/amskit/purchase/google/VerifyEligibilityTask$perform$1;->label:I

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    new-instance v6, Lcom/apple/mediaservices/amskit/purchase/google/VerifyEligibilityTask$perform$1;

    .line 33
    .line 34
    move-object/from16 v7, p0

    .line 35
    .line 36
    invoke-direct {v6, v7, v2}, Lcom/apple/mediaservices/amskit/purchase/google/VerifyEligibilityTask$perform$1;-><init>(Lcom/apple/mediaservices/amskit/purchase/google/VerifyEligibilityTask;Lkotlin/coroutines/Continuation;)V

    .line 37
    .line 38
    .line 39
    :goto_0
    iget-object v2, v6, Lcom/apple/mediaservices/amskit/purchase/google/VerifyEligibilityTask$perform$1;->result:Ljava/lang/Object;

    .line 40
    .line 41
    sget-object v7, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 42
    .line 43
    iget v8, v6, Lcom/apple/mediaservices/amskit/purchase/google/VerifyEligibilityTask$perform$1;->label:I

    .line 44
    .line 45
    const/4 v9, 0x2

    .line 46
    const/4 v10, 0x1

    .line 47
    if-eqz v8, :cond_4

    .line 48
    .line 49
    if-eq v8, v10, :cond_3

    .line 50
    .line 51
    if-ne v8, v9, :cond_2

    .line 52
    .line 53
    iget-object v0, v6, Lcom/apple/mediaservices/amskit/purchase/google/VerifyEligibilityTask$perform$1;->L$1:Ljava/lang/Object;

    .line 54
    .line 55
    check-cast v0, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 56
    .line 57
    iget-object v1, v6, Lcom/apple/mediaservices/amskit/purchase/google/VerifyEligibilityTask$perform$1;->L$0:Ljava/lang/Object;

    .line 58
    .line 59
    check-cast v1, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 60
    .line 61
    :try_start_0
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 62
    .line 63
    .line 64
    :cond_1
    move-object/from16 v26, v1

    .line 65
    .line 66
    move-object v1, v0

    .line 67
    move-object v0, v2

    .line 68
    move-object/from16 v2, v26

    .line 69
    .line 70
    goto/16 :goto_4

    .line 71
    .line 72
    :catchall_0
    move-exception v0

    .line 73
    goto/16 :goto_d

    .line 74
    .line 75
    :catch_0
    move-exception v0

    .line 76
    goto/16 :goto_e

    .line 77
    .line 78
    :cond_2
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 79
    .line 80
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 81
    .line 82
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    throw v0

    .line 86
    :cond_3
    iget-object v0, v6, Lcom/apple/mediaservices/amskit/purchase/google/VerifyEligibilityTask$perform$1;->L$4:Ljava/lang/Object;

    .line 87
    .line 88
    check-cast v0, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 89
    .line 90
    iget-object v1, v6, Lcom/apple/mediaservices/amskit/purchase/google/VerifyEligibilityTask$perform$1;->L$3:Ljava/lang/Object;

    .line 91
    .line 92
    check-cast v1, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 93
    .line 94
    iget-object v8, v6, Lcom/apple/mediaservices/amskit/purchase/google/VerifyEligibilityTask$perform$1;->L$2:Ljava/lang/Object;

    .line 95
    .line 96
    check-cast v8, Loi/l;

    .line 97
    .line 98
    iget-object v12, v6, Lcom/apple/mediaservices/amskit/purchase/google/VerifyEligibilityTask$perform$1;->L$1:Ljava/lang/Object;

    .line 99
    .line 100
    check-cast v12, Lcom/apple/mediaservices/amskit/bag/Bag;

    .line 101
    .line 102
    iget-object v13, v6, Lcom/apple/mediaservices/amskit/purchase/google/VerifyEligibilityTask$perform$1;->L$0:Ljava/lang/Object;

    .line 103
    .line 104
    check-cast v13, Lcom/apple/mediaservices/amskit/AMSKit;

    .line 105
    .line 106
    :try_start_1
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 107
    .line 108
    .line 109
    goto/16 :goto_2

    .line 110
    .line 111
    :cond_4
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    sget-object v2, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 115
    .line 116
    :try_start_2
    const-string v8, "androidCommerceUrls/verifyEligibilityUrl"

    .line 117
    .line 118
    invoke-interface {v1, v8}, Lcom/apple/mediaservices/amskit/bag/Bag;->urlForKey(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 119
    .line 120
    .line 121
    move-result-object v8

    .line 122
    invoke-interface {v8}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrThrow()Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object v8

    .line 126
    check-cast v8, Ljava/net/URL;

    .line 127
    .line 128
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/AMSKit;->getDeviceInfo()Lcom/apple/mediaservices/amskit/device/IDeviceInfo;

    .line 129
    .line 130
    .line 131
    move-result-object v12

    .line 132
    invoke-virtual {v12}, Lcom/apple/mediaservices/amskit/device/IDeviceInfo;->getDeviceId()Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v12

    .line 136
    sget-object v13, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options;->Companion:Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options$Companion;

    .line 137
    .line 138
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/AMSKit;->getBundleInfo()Lcom/apple/mediaservices/amskit/AndroidBundleInfo;

    .line 139
    .line 140
    .line 141
    move-result-object v13

    .line 142
    new-instance v14, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;

    .line 143
    .line 144
    invoke-direct {v14, v8, v1, v13}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;-><init>(Ljava/net/URL;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;)V

    .line 145
    .line 146
    .line 147
    move-object/from16 v8, p3

    .line 148
    .line 149
    invoke-virtual {v14, v8}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;->setAccount(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;)V

    .line 150
    .line 151
    .line 152
    sget-object v8, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;->Post:Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;

    .line 153
    .line 154
    invoke-virtual {v14, v8}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;->setMethod(Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;)V

    .line 155
    .line 156
    .line 157
    new-instance v8, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;

    .line 158
    .line 159
    invoke-direct {v8}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;-><init>()V

    .line 160
    .line 161
    .line 162
    const-string v13, "packageName"

    .line 163
    .line 164
    invoke-virtual/range {p4 .. p4}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object v15

    .line 168
    const-string v9, "getPackageName(...)"

    .line 169
    .line 170
    invoke-static {v15, v9}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 171
    .line 172
    .line 173
    invoke-virtual {v8, v13, v15}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 174
    .line 175
    .line 176
    const-string v9, "skuId"

    .line 177
    .line 178
    invoke-virtual/range {p5 .. p5}, Lcom/apple/mediaservices/amskit/purchase/google/VerifyEligibilityTask$Options;->getSku-XDnIXWU()Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    move-result-object v13

    .line 182
    invoke-virtual {v8, v9, v13}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 183
    .line 184
    .line 185
    const-string v9, "prorationMode"

    .line 186
    .line 187
    invoke-virtual/range {p5 .. p5}, Lcom/apple/mediaservices/amskit/purchase/google/VerifyEligibilityTask$Options;->getProrationMode()I

    .line 188
    .line 189
    .line 190
    move-result v13

    .line 191
    invoke-static {v13}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 192
    .line 193
    .line 194
    move-result-object v13

    .line 195
    invoke-virtual {v8, v9, v13}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 196
    .line 197
    .line 198
    invoke-virtual/range {p5 .. p5}, Lcom/apple/mediaservices/amskit/purchase/google/VerifyEligibilityTask$Options;->getOfferTag-T_o1NVU()Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object v9

    .line 202
    if-eqz v9, :cond_5

    .line 203
    .line 204
    const-string v9, "externalOfferId"

    .line 205
    .line 206
    invoke-virtual/range {p5 .. p5}, Lcom/apple/mediaservices/amskit/purchase/google/VerifyEligibilityTask$Options;->getOfferTag-T_o1NVU()Ljava/lang/String;

    .line 207
    .line 208
    .line 209
    move-result-object v13

    .line 210
    invoke-virtual {v8, v9, v13}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 211
    .line 212
    .line 213
    goto :goto_1

    .line 214
    :catchall_1
    move-exception v0

    .line 215
    goto/16 :goto_f

    .line 216
    .line 217
    :catch_1
    move-exception v0

    .line 218
    goto/16 :goto_11

    .line 219
    .line 220
    :cond_5
    :goto_1
    const-string v9, "skuInfo"

    .line 221
    .line 222
    new-instance v13, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;

    .line 223
    .line 224
    invoke-direct {v13}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;-><init>()V

    .line 225
    .line 226
    .line 227
    const-string v15, "localizedPrice"

    .line 228
    .line 229
    invoke-virtual/range {p5 .. p5}, Lcom/apple/mediaservices/amskit/purchase/google/VerifyEligibilityTask$Options;->getLocalizedPrice()Ljava/lang/String;

    .line 230
    .line 231
    .line 232
    move-result-object v11

    .line 233
    invoke-virtual {v13, v15, v11}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 234
    .line 235
    .line 236
    invoke-virtual {v13}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;->build()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 237
    .line 238
    .line 239
    move-result-object v11

    .line 240
    invoke-virtual {v8, v9, v11}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;->putByMove(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V

    .line 241
    .line 242
    .line 243
    const-string v9, "userInfo"

    .line 244
    .line 245
    new-instance v11, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;

    .line 246
    .line 247
    invoke-direct {v11}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;-><init>()V

    .line 248
    .line 249
    .line 250
    const-string v13, "marketplace"

    .line 251
    .line 252
    invoke-virtual/range {p5 .. p5}, Lcom/apple/mediaservices/amskit/purchase/google/VerifyEligibilityTask$Options;->getMarketplace-njc2NuI()Ljava/lang/String;

    .line 253
    .line 254
    .line 255
    move-result-object v15

    .line 256
    invoke-virtual {v11, v13, v15}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 257
    .line 258
    .line 259
    const-string v13, "deviceId"

    .line 260
    .line 261
    invoke-virtual {v11, v13, v12}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 262
    .line 263
    .line 264
    invoke-virtual {v11}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;->build()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 265
    .line 266
    .line 267
    move-result-object v11

    .line 268
    invoke-virtual {v8, v9, v11}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;->putByMove(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V

    .line 269
    .line 270
    .line 271
    invoke-virtual {v8}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;->build()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 272
    .line 273
    .line 274
    move-result-object v8

    .line 275
    sget-object v9, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$Json;->INSTANCE:Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$Json;

    .line 276
    .line 277
    invoke-virtual {v14, v8, v9}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;->withBody(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$MapEncoding;)V

    .line 278
    .line 279
    .line 280
    invoke-virtual {v14}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;->build()Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options;

    .line 281
    .line 282
    .line 283
    move-result-object v8

    .line 284
    sget-object v9, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask;->INSTANCE:Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask;

    .line 285
    .line 286
    iput-object v0, v6, Lcom/apple/mediaservices/amskit/purchase/google/VerifyEligibilityTask$perform$1;->L$0:Ljava/lang/Object;

    .line 287
    .line 288
    iput-object v1, v6, Lcom/apple/mediaservices/amskit/purchase/google/VerifyEligibilityTask$perform$1;->L$1:Ljava/lang/Object;

    .line 289
    .line 290
    move-object/from16 v11, p6

    .line 291
    .line 292
    iput-object v11, v6, Lcom/apple/mediaservices/amskit/purchase/google/VerifyEligibilityTask$perform$1;->L$2:Ljava/lang/Object;

    .line 293
    .line 294
    iput-object v2, v6, Lcom/apple/mediaservices/amskit/purchase/google/VerifyEligibilityTask$perform$1;->L$3:Ljava/lang/Object;

    .line 295
    .line 296
    iput-object v2, v6, Lcom/apple/mediaservices/amskit/purchase/google/VerifyEligibilityTask$perform$1;->L$4:Ljava/lang/Object;

    .line 297
    .line 298
    iput v10, v6, Lcom/apple/mediaservices/amskit/purchase/google/VerifyEligibilityTask$perform$1;->label:I

    .line 299
    .line 300
    invoke-virtual {v9, v0, v8, v6}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask;->perform(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 301
    .line 302
    .line 303
    move-result-object v8
    :try_end_2
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 304
    if-ne v8, v7, :cond_6

    .line 305
    .line 306
    goto :goto_3

    .line 307
    :cond_6
    move-object v13, v0

    .line 308
    move-object v12, v1

    .line 309
    move-object v0, v2

    .line 310
    move-object v1, v0

    .line 311
    move-object v2, v8

    .line 312
    move-object v8, v11

    .line 313
    :goto_2
    :try_start_3
    check-cast v2, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 314
    .line 315
    invoke-interface {v2}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrThrow()Ljava/lang/Object;

    .line 316
    .line 317
    .line 318
    move-result-object v2

    .line 319
    check-cast v2, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Result;

    .line 320
    .line 321
    sget-object v9, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options;->Companion:Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options$Companion;

    .line 322
    .line 323
    invoke-virtual {v13}, Lcom/apple/mediaservices/amskit/AMSKit;->getBundleInfo()Lcom/apple/mediaservices/amskit/AndroidBundleInfo;

    .line 324
    .line 325
    .line 326
    move-result-object v9

    .line 327
    new-instance v11, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$OptionsBuilder;

    .line 328
    .line 329
    invoke-direct {v11, v12, v9}, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$OptionsBuilder;-><init>(Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;)V

    .line 330
    .line 331
    .line 332
    invoke-interface {v8, v11}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 333
    .line 334
    .line 335
    invoke-virtual {v11}, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$OptionsBuilder;->build()Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options;

    .line 336
    .line 337
    .line 338
    move-result-object v8

    .line 339
    sget-object v9, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask;->INSTANCE:Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask;

    .line 340
    .line 341
    iput-object v1, v6, Lcom/apple/mediaservices/amskit/purchase/google/VerifyEligibilityTask$perform$1;->L$0:Ljava/lang/Object;

    .line 342
    .line 343
    iput-object v0, v6, Lcom/apple/mediaservices/amskit/purchase/google/VerifyEligibilityTask$perform$1;->L$1:Ljava/lang/Object;

    .line 344
    .line 345
    const/4 v11, 0x0

    .line 346
    iput-object v11, v6, Lcom/apple/mediaservices/amskit/purchase/google/VerifyEligibilityTask$perform$1;->L$2:Ljava/lang/Object;

    .line 347
    .line 348
    iput-object v11, v6, Lcom/apple/mediaservices/amskit/purchase/google/VerifyEligibilityTask$perform$1;->L$3:Ljava/lang/Object;

    .line 349
    .line 350
    iput-object v11, v6, Lcom/apple/mediaservices/amskit/purchase/google/VerifyEligibilityTask$perform$1;->L$4:Ljava/lang/Object;

    .line 351
    .line 352
    const/4 v11, 0x2

    .line 353
    iput v11, v6, Lcom/apple/mediaservices/amskit/purchase/google/VerifyEligibilityTask$perform$1;->label:I

    .line 354
    .line 355
    invoke-virtual {v9, v13, v2, v8, v6}, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask;->performForResult(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Result;Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 356
    .line 357
    .line 358
    move-result-object v2
    :try_end_3
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 359
    if-ne v2, v7, :cond_1

    .line 360
    .line 361
    :goto_3
    return-object v7

    .line 362
    :goto_4
    :try_start_4
    check-cast v0, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 363
    .line 364
    invoke-interface {v0}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrThrow()Ljava/lang/Object;

    .line 365
    .line 366
    .line 367
    move-result-object v0

    .line 368
    move-object v6, v0

    .line 369
    check-cast v6, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Result;

    .line 370
    .line 371
    sget-object v0, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;->Companion:Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse$Companion;

    .line 372
    .line 373
    invoke-virtual {v6}, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Result;->getHttpResponse()Lcom/apple/mediaservices/amskit/network/HTTPResponse;

    .line 374
    .line 375
    .line 376
    move-result-object v7

    .line 377
    new-instance v8, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse$Companion$parseFromSuccessfulResponse$httpResponseBodyUserInfo$1;

    .line 378
    .line 379
    invoke-direct {v8, v7}, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse$Companion$parseFromSuccessfulResponse$httpResponseBodyUserInfo$1;-><init>(Lcom/apple/mediaservices/amskit/network/HTTPResponse;)V

    .line 380
    .line 381
    .line 382
    invoke-virtual {v7}, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->successfulStatusCodeOrError$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/AMSException;

    .line 383
    .line 384
    .line 385
    move-result-object v16

    .line 386
    if-eqz v16, :cond_7

    .line 387
    .line 388
    sget-object v3, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 389
    .line 390
    new-instance v0, Ljava/lang/StringBuilder;

    .line 391
    .line 392
    invoke-direct {v0, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 393
    .line 394
    .line 395
    invoke-virtual {v7}, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->getStatusCode()I

    .line 396
    .line 397
    .line 398
    move-result v4

    .line 399
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 400
    .line 401
    .line 402
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 403
    .line 404
    .line 405
    move-result-object v12
    :try_end_4
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_4 .. :try_end_4} :catch_3
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 406
    :try_start_5
    invoke-virtual {v7}, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->getDecodedObject()Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 407
    .line 408
    .line 409
    move-result-object v0

    .line 410
    invoke-interface {v0}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrThrow()Ljava/lang/Object;

    .line 411
    .line 412
    .line 413
    move-result-object v0

    .line 414
    check-cast v0, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 415
    .line 416
    invoke-static {}, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponseKt;->getCommerceJson()Lgk/c;

    .line 417
    .line 418
    .line 419
    move-result-object v4

    .line 420
    const/4 v11, 0x0

    .line 421
    invoke-static {v0, v11, v10, v11}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;->toJson$default(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Ljava/util/EnumSet;ILjava/lang/Object;)Ljava/lang/String;

    .line 422
    .line 423
    .line 424
    move-result-object v0

    .line 425
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 426
    .line 427
    .line 428
    sget-object v5, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;->Companion:Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse$Companion;

    .line 429
    .line 430
    invoke-virtual {v5}, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse$Companion;->serializer()Lbk/c;

    .line 431
    .line 432
    .line 433
    move-result-object v5

    .line 434
    invoke-virtual {v4, v5, v0}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 435
    .line 436
    .line 437
    move-result-object v0

    .line 438
    check-cast v0, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;

    .line 439
    .line 440
    invoke-virtual {v3, v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->success(Ljava/lang/Object;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 441
    .line 442
    .line 443
    move-result-object v0
    :try_end_5
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_5 .. :try_end_5} :catch_2
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 444
    goto :goto_7

    .line 445
    :catchall_2
    move-exception v0

    .line 446
    move-object/from16 v22, v0

    .line 447
    .line 448
    goto :goto_5

    .line 449
    :catch_2
    move-exception v0

    .line 450
    goto :goto_6

    .line 451
    :goto_5
    :try_start_6
    new-instance v17, Lcom/apple/mediaservices/amskit/AMSException;

    .line 452
    .line 453
    sget-object v18, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->jniError:Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;

    .line 454
    .line 455
    sget-object v19, Lcom/apple/mediaservices/amskit/AMSException$Category;->Jni:Lcom/apple/mediaservices/amskit/AMSException$Category;

    .line 456
    .line 457
    const-string v20, "unknown jni error"

    .line 458
    .line 459
    const/16 v21, 0x0

    .line 460
    .line 461
    const/16 v23, 0x0

    .line 462
    .line 463
    const/16 v24, 0x28

    .line 464
    .line 465
    const/16 v25, 0x0

    .line 466
    .line 467
    invoke-direct/range {v17 .. v25}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;Lcom/apple/mediaservices/amskit/AMSException$Category;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    .line 468
    .line 469
    .line 470
    move-object/from16 v0, v17

    .line 471
    .line 472
    invoke-virtual {v3, v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 473
    .line 474
    .line 475
    move-result-object v0

    .line 476
    goto :goto_7

    .line 477
    :catchall_3
    move-exception v0

    .line 478
    move-object v1, v2

    .line 479
    goto/16 :goto_d

    .line 480
    .line 481
    :catch_3
    move-exception v0

    .line 482
    move-object v1, v2

    .line 483
    goto/16 :goto_e

    .line 484
    .line 485
    :goto_6
    invoke-virtual {v3, v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 486
    .line 487
    .line 488
    move-result-object v0

    .line 489
    :goto_7
    invoke-interface {v0}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrNull()Ljava/lang/Object;

    .line 490
    .line 491
    .line 492
    move-result-object v0

    .line 493
    move-object v13, v0

    .line 494
    check-cast v13, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;

    .line 495
    .line 496
    new-instance v11, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceException;

    .line 497
    .line 498
    const/16 v17, 0xc

    .line 499
    .line 500
    const/16 v18, 0x0

    .line 501
    .line 502
    const/4 v14, 0x0

    .line 503
    const/4 v15, 0x0

    .line 504
    invoke-direct/range {v11 .. v18}, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceException;-><init>(Ljava/lang/String;Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;Lcom/apple/mediaservices/amskit/AMSErrorCode;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Ljava/lang/Throwable;ILkotlin/jvm/internal/g;)V

    .line 505
    .line 506
    .line 507
    invoke-virtual {v3, v11}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 508
    .line 509
    .line 510
    move-result-object v0

    .line 511
    goto/16 :goto_c

    .line 512
    .line 513
    :cond_7
    sget-object v5, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;
    :try_end_6
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_6 .. :try_end_6} :catch_3
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 514
    .line 515
    :try_start_7
    invoke-virtual {v7}, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->getDecodedObject()Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 516
    .line 517
    .line 518
    move-result-object v0

    .line 519
    invoke-interface {v0}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrThrow()Ljava/lang/Object;

    .line 520
    .line 521
    .line 522
    move-result-object v0

    .line 523
    check-cast v0, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 524
    .line 525
    invoke-static {}, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponseKt;->getCommerceJson()Lgk/c;

    .line 526
    .line 527
    .line 528
    move-result-object v9
    :try_end_7
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_7 .. :try_end_7} :catch_5
    .catchall {:try_start_7 .. :try_end_7} :catchall_5

    .line 529
    const/4 v11, 0x0

    .line 530
    :try_start_8
    invoke-static {v0, v11, v10, v11}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;->toJson$default(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Ljava/util/EnumSet;ILjava/lang/Object;)Ljava/lang/String;

    .line 531
    .line 532
    .line 533
    move-result-object v0

    .line 534
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 535
    .line 536
    .line 537
    sget-object v10, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;->Companion:Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse$Companion;

    .line 538
    .line 539
    invoke-virtual {v10}, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse$Companion;->serializer()Lbk/c;

    .line 540
    .line 541
    .line 542
    move-result-object v10

    .line 543
    invoke-virtual {v9, v10, v0}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 544
    .line 545
    .line 546
    move-result-object v0

    .line 547
    check-cast v0, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;

    .line 548
    .line 549
    invoke-virtual {v5, v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->success(Ljava/lang/Object;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 550
    .line 551
    .line 552
    move-result-object v0
    :try_end_8
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_8 .. :try_end_8} :catch_4
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 553
    goto :goto_b

    .line 554
    :catchall_4
    move-exception v0

    .line 555
    :goto_8
    move-object/from16 v17, v0

    .line 556
    .line 557
    goto :goto_9

    .line 558
    :catch_4
    move-exception v0

    .line 559
    goto :goto_a

    .line 560
    :catchall_5
    move-exception v0

    .line 561
    const/4 v11, 0x0

    .line 562
    goto :goto_8

    .line 563
    :catch_5
    move-exception v0

    .line 564
    const/4 v11, 0x0

    .line 565
    goto :goto_a

    .line 566
    :goto_9
    :try_start_9
    new-instance v12, Lcom/apple/mediaservices/amskit/AMSException;

    .line 567
    .line 568
    sget-object v13, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->jniError:Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;

    .line 569
    .line 570
    sget-object v14, Lcom/apple/mediaservices/amskit/AMSException$Category;->Jni:Lcom/apple/mediaservices/amskit/AMSException$Category;

    .line 571
    .line 572
    const-string v15, "unknown jni error"

    .line 573
    .line 574
    const/16 v16, 0x0

    .line 575
    .line 576
    const/16 v18, 0x0

    .line 577
    .line 578
    const/16 v19, 0x28

    .line 579
    .line 580
    const/16 v20, 0x0

    .line 581
    .line 582
    invoke-direct/range {v12 .. v20}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;Lcom/apple/mediaservices/amskit/AMSException$Category;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    .line 583
    .line 584
    .line 585
    invoke-virtual {v5, v12}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 586
    .line 587
    .line 588
    move-result-object v0

    .line 589
    goto :goto_b

    .line 590
    :goto_a
    invoke-virtual {v5, v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 591
    .line 592
    .line 593
    move-result-object v0

    .line 594
    :goto_b
    instance-of v5, v0, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 595
    .line 596
    if-eqz v5, :cond_a

    .line 597
    .line 598
    check-cast v0, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 599
    .line 600
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;->getValue()Ljava/lang/Object;

    .line 601
    .line 602
    .line 603
    move-result-object v0

    .line 604
    check-cast v0, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;

    .line 605
    .line 606
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;->hasError()Z

    .line 607
    .line 608
    .line 609
    move-result v3

    .line 610
    if-eqz v3, :cond_9

    .line 611
    .line 612
    sget-object v3, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 613
    .line 614
    new-instance v5, Ljava/lang/StringBuilder;

    .line 615
    .line 616
    invoke-direct {v5, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 617
    .line 618
    .line 619
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;->getError()Ljava/lang/String;

    .line 620
    .line 621
    .line 622
    move-result-object v4

    .line 623
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 624
    .line 625
    .line 626
    const-string v4, "/["

    .line 627
    .line 628
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 629
    .line 630
    .line 631
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;->getErrors()[Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceError;

    .line 632
    .line 633
    .line 634
    move-result-object v4

    .line 635
    if-eqz v4, :cond_8

    .line 636
    .line 637
    const/16 v7, 0x3f

    .line 638
    .line 639
    const/4 v9, 0x0

    .line 640
    const/4 v10, 0x0

    .line 641
    const/4 v11, 0x0

    .line 642
    const/4 v12, 0x0

    .line 643
    move-object/from16 p0, v4

    .line 644
    .line 645
    move/from16 p5, v7

    .line 646
    .line 647
    move-object/from16 p1, v9

    .line 648
    .line 649
    move-object/from16 p2, v10

    .line 650
    .line 651
    move-object/from16 p3, v11

    .line 652
    .line 653
    move-object/from16 p4, v12

    .line 654
    .line 655
    invoke-static/range {p0 .. p5}, Lbi/n;->b0([Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 656
    .line 657
    .line 658
    move-result-object v11

    .line 659
    :cond_8
    invoke-virtual {v5, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 660
    .line 661
    .line 662
    const/16 v4, 0x5d

    .line 663
    .line 664
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 665
    .line 666
    .line 667
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 668
    .line 669
    .line 670
    move-result-object v4

    .line 671
    invoke-interface {v8}, Loi/a;->invoke()Ljava/lang/Object;

    .line 672
    .line 673
    .line 674
    move-result-object v5

    .line 675
    check-cast v5, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 676
    .line 677
    new-instance v7, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceException;

    .line 678
    .line 679
    const/4 v8, 0x0

    .line 680
    const/4 v9, 0x0

    .line 681
    const/16 v10, 0x14

    .line 682
    .line 683
    const/4 v11, 0x0

    .line 684
    move-object/from16 p2, v0

    .line 685
    .line 686
    move-object/from16 p1, v4

    .line 687
    .line 688
    move-object/from16 p4, v5

    .line 689
    .line 690
    move-object/from16 p0, v7

    .line 691
    .line 692
    move-object/from16 p3, v8

    .line 693
    .line 694
    move-object/from16 p5, v9

    .line 695
    .line 696
    move/from16 p6, v10

    .line 697
    .line 698
    move-object/from16 p7, v11

    .line 699
    .line 700
    invoke-direct/range {p0 .. p7}, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceException;-><init>(Ljava/lang/String;Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;Lcom/apple/mediaservices/amskit/AMSErrorCode;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Ljava/lang/Throwable;ILkotlin/jvm/internal/g;)V

    .line 701
    .line 702
    .line 703
    move-object/from16 v0, p0

    .line 704
    .line 705
    invoke-virtual {v3, v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 706
    .line 707
    .line 708
    move-result-object v0

    .line 709
    goto :goto_c

    .line 710
    :cond_9
    sget-object v3, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 711
    .line 712
    invoke-virtual {v3, v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->success(Ljava/lang/Object;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 713
    .line 714
    .line 715
    move-result-object v0

    .line 716
    goto :goto_c

    .line 717
    :cond_a
    instance-of v4, v0, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 718
    .line 719
    if-eqz v4, :cond_b

    .line 720
    .line 721
    check-cast v0, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 722
    .line 723
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;->getException()Lcom/apple/mediaservices/amskit/AMSException;

    .line 724
    .line 725
    .line 726
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 727
    .line 728
    new-instance v4, Ljava/lang/StringBuilder;

    .line 729
    .line 730
    invoke-direct {v4, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 731
    .line 732
    .line 733
    invoke-virtual {v7}, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->getStatusCode()I

    .line 734
    .line 735
    .line 736
    move-result v3

    .line 737
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 738
    .line 739
    .line 740
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 741
    .line 742
    .line 743
    move-result-object v3

    .line 744
    invoke-interface {v8}, Loi/a;->invoke()Ljava/lang/Object;

    .line 745
    .line 746
    .line 747
    move-result-object v4

    .line 748
    check-cast v4, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 749
    .line 750
    new-instance v5, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceException;

    .line 751
    .line 752
    const/16 v7, 0x16

    .line 753
    .line 754
    const/4 v8, 0x0

    .line 755
    const/4 v9, 0x0

    .line 756
    const/4 v10, 0x0

    .line 757
    const/4 v11, 0x0

    .line 758
    move-object/from16 p1, v3

    .line 759
    .line 760
    move-object/from16 p4, v4

    .line 761
    .line 762
    move-object/from16 p0, v5

    .line 763
    .line 764
    move/from16 p6, v7

    .line 765
    .line 766
    move-object/from16 p7, v8

    .line 767
    .line 768
    move-object/from16 p2, v9

    .line 769
    .line 770
    move-object/from16 p3, v10

    .line 771
    .line 772
    move-object/from16 p5, v11

    .line 773
    .line 774
    invoke-direct/range {p0 .. p7}, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceException;-><init>(Ljava/lang/String;Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;Lcom/apple/mediaservices/amskit/AMSErrorCode;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Ljava/lang/Throwable;ILkotlin/jvm/internal/g;)V

    .line 775
    .line 776
    .line 777
    move-object/from16 v3, p0

    .line 778
    .line 779
    invoke-virtual {v0, v3}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 780
    .line 781
    .line 782
    move-result-object v0

    .line 783
    :goto_c
    invoke-interface {v0}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrThrow()Ljava/lang/Object;

    .line 784
    .line 785
    .line 786
    invoke-virtual {v1, v6}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->success(Ljava/lang/Object;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 787
    .line 788
    .line 789
    move-result-object v0

    .line 790
    goto :goto_12

    .line 791
    :cond_b
    new-instance v0, Lai/n;

    .line 792
    .line 793
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 794
    .line 795
    .line 796
    throw v0
    :try_end_9
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_9 .. :try_end_9} :catch_3
    .catchall {:try_start_9 .. :try_end_9} :catchall_3

    .line 797
    :goto_d
    move-object v8, v0

    .line 798
    move-object v2, v1

    .line 799
    goto :goto_10

    .line 800
    :goto_e
    move-object v2, v1

    .line 801
    goto :goto_11

    .line 802
    :goto_f
    move-object v8, v0

    .line 803
    :goto_10
    new-instance v3, Lcom/apple/mediaservices/amskit/AMSException;

    .line 804
    .line 805
    sget-object v4, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->jniError:Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;

    .line 806
    .line 807
    sget-object v5, Lcom/apple/mediaservices/amskit/AMSException$Category;->Jni:Lcom/apple/mediaservices/amskit/AMSException$Category;

    .line 808
    .line 809
    const/4 v7, 0x0

    .line 810
    const/4 v9, 0x0

    .line 811
    const-string v6, "unknown jni error"

    .line 812
    .line 813
    const/16 v10, 0x28

    .line 814
    .line 815
    const/4 v11, 0x0

    .line 816
    invoke-direct/range {v3 .. v11}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;Lcom/apple/mediaservices/amskit/AMSException$Category;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    .line 817
    .line 818
    .line 819
    invoke-virtual {v2, v3}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 820
    .line 821
    .line 822
    move-result-object v0

    .line 823
    goto :goto_12

    .line 824
    :goto_11
    invoke-virtual {v2, v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 825
    .line 826
    .line 827
    move-result-object v0

    .line 828
    :goto_12
    return-object v0
.end method
