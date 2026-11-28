.class public final Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$BagKeys;,
        Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$Options;,
        Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$PriceInfo;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u00c6\u0002\u0018\u00002\u00020\u0001:\u0003\u0016\u0017\u0018B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003JT\u0010\u0014\u001a\u0008\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000c2\u0014\u0008\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eH\u0086@\u00a2\u0006\u0004\u0008\u0014\u0010\u0015\u00a8\u0006\u0019"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask;",
        "",
        "<init>",
        "()V",
        "Landroid/content/Context;",
        "context",
        "Lcom/apple/mediaservices/amskit/AMSKit;",
        "amsKit",
        "Lcom/apple/mediaservices/amskit/bag/Bag;",
        "bag",
        "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
        "account",
        "Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$Options;",
        "options",
        "Lkotlin/Function1;",
        "Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$OptionsBuilder;",
        "",
        "configureHandler",
        "Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Result;",
        "perform",
        "(Landroid/content/Context;Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$Options;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "BagKeys",
        "PriceInfo",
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
.field public static final INSTANCE:Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask;->INSTANCE:Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask;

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
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask;->perform$lambda$0(Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$OptionsBuilder;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic perform$default(Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask;Landroid/content/Context;Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$Options;Loi/l;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    and-int/lit8 v0, p8, 0x20

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v0, LK/a0;

    .line 6
    .line 7
    const/16 v1, 0x9

    .line 8
    .line 9
    invoke-direct {v0, v1}, LK/a0;-><init>(I)V

    .line 10
    .line 11
    .line 12
    move-object v8, v0

    .line 13
    :goto_0
    move-object v2, p0

    .line 14
    move-object v3, p1

    .line 15
    move-object v4, p2

    .line 16
    move-object v5, p3

    .line 17
    move-object v6, p4

    .line 18
    move-object v7, p5

    .line 19
    move-object/from16 v9, p7

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_0
    move-object/from16 v8, p6

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :goto_1
    invoke-virtual/range {v2 .. v9}, Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask;->perform(Landroid/content/Context;Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$Options;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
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
.method public final perform(Landroid/content/Context;Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$Options;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 26
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lcom/apple/mediaservices/amskit/AMSKit;",
            "Lcom/apple/mediaservices/amskit/bag/Bag;",
            "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
            "Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$Options;",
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
    move-object/from16 v0, p2

    .line 2
    .line 3
    move-object/from16 v1, p3

    .line 4
    .line 5
    move-object/from16 v2, p7

    .line 6
    .line 7
    const-string v3, "update token failed json parse failed. HTTP status code = "

    .line 8
    .line 9
    const-string v4, "update token failed failed "

    .line 10
    .line 11
    const-string v5, "Response returned unsuccessful status code "

    .line 12
    .line 13
    instance-of v6, v2, Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$perform$1;

    .line 14
    .line 15
    if-eqz v6, :cond_0

    .line 16
    .line 17
    move-object v6, v2

    .line 18
    check-cast v6, Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$perform$1;

    .line 19
    .line 20
    iget v7, v6, Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$perform$1;->label:I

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
    iput v7, v6, Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$perform$1;->label:I

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    new-instance v6, Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$perform$1;

    .line 33
    .line 34
    move-object/from16 v7, p0

    .line 35
    .line 36
    invoke-direct {v6, v7, v2}, Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$perform$1;-><init>(Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask;Lkotlin/coroutines/Continuation;)V

    .line 37
    .line 38
    .line 39
    :goto_0
    iget-object v2, v6, Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$perform$1;->result:Ljava/lang/Object;

    .line 40
    .line 41
    sget-object v7, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 42
    .line 43
    iget v8, v6, Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$perform$1;->label:I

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
    iget-object v0, v6, Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$perform$1;->L$1:Ljava/lang/Object;

    .line 54
    .line 55
    check-cast v0, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 56
    .line 57
    iget-object v1, v6, Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$perform$1;->L$0:Ljava/lang/Object;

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
    move-object/from16 v25, v1

    .line 65
    .line 66
    move-object v1, v0

    .line 67
    move-object v0, v2

    .line 68
    move-object/from16 v2, v25

    .line 69
    .line 70
    goto/16 :goto_3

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
    iget-object v0, v6, Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$perform$1;->L$4:Ljava/lang/Object;

    .line 87
    .line 88
    check-cast v0, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 89
    .line 90
    iget-object v1, v6, Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$perform$1;->L$3:Ljava/lang/Object;

    .line 91
    .line 92
    check-cast v1, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 93
    .line 94
    iget-object v8, v6, Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$perform$1;->L$2:Ljava/lang/Object;

    .line 95
    .line 96
    check-cast v8, Loi/l;

    .line 97
    .line 98
    iget-object v12, v6, Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$perform$1;->L$1:Ljava/lang/Object;

    .line 99
    .line 100
    check-cast v12, Lcom/apple/mediaservices/amskit/bag/Bag;

    .line 101
    .line 102
    iget-object v13, v6, Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$perform$1;->L$0:Ljava/lang/Object;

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
    goto/16 :goto_1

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
    invoke-virtual/range {p4 .. p4}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getIdentity()Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;

    .line 117
    .line 118
    .line 119
    move-result-object v8

    .line 120
    invoke-virtual {v8}, Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;->getDsid-s-VKNKU()J

    .line 121
    .line 122
    .line 123
    move-result-wide v12

    .line 124
    const-string v8, "androidCommerceUrls/updateTokenUrl"

    .line 125
    .line 126
    invoke-interface {v1, v8}, Lcom/apple/mediaservices/amskit/bag/Bag;->urlForKey(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 127
    .line 128
    .line 129
    move-result-object v8

    .line 130
    invoke-interface {v8}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrThrow()Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object v8

    .line 134
    check-cast v8, Ljava/net/URL;

    .line 135
    .line 136
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/AMSKit;->getDeviceInfo()Lcom/apple/mediaservices/amskit/device/IDeviceInfo;

    .line 137
    .line 138
    .line 139
    move-result-object v14

    .line 140
    invoke-virtual {v14}, Lcom/apple/mediaservices/amskit/device/IDeviceInfo;->getDeviceId()Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v14

    .line 144
    sget-object v15, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options;->Companion:Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options$Companion;

    .line 145
    .line 146
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/AMSKit;->getBundleInfo()Lcom/apple/mediaservices/amskit/AndroidBundleInfo;

    .line 147
    .line 148
    .line 149
    move-result-object v15

    .line 150
    new-instance v9, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;

    .line 151
    .line 152
    invoke-direct {v9, v8, v1, v15}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;-><init>(Ljava/net/URL;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;)V

    .line 153
    .line 154
    .line 155
    move-object/from16 v8, p4

    .line 156
    .line 157
    invoke-virtual {v9, v8}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;->setAccount(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;)V

    .line 158
    .line 159
    .line 160
    sget-object v8, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;->Post:Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;

    .line 161
    .line 162
    invoke-virtual {v9, v8}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;->setMethod(Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;)V

    .line 163
    .line 164
    .line 165
    new-instance v8, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;

    .line 166
    .line 167
    invoke-direct {v8}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;-><init>()V

    .line 168
    .line 169
    .line 170
    const-string v15, "packageName"

    .line 171
    .line 172
    invoke-virtual/range {p1 .. p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object v11

    .line 176
    const-string v10, "getPackageName(...)"

    .line 177
    .line 178
    invoke-static {v11, v10}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 179
    .line 180
    .line 181
    invoke-virtual {v8, v15, v11}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 182
    .line 183
    .line 184
    const-string v10, "dsid"

    .line 185
    .line 186
    invoke-virtual {v8, v10, v12, v13}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;->put-2TYgG_w(Ljava/lang/String;J)V

    .line 187
    .line 188
    .line 189
    const-string v10, "skuId"

    .line 190
    .line 191
    invoke-virtual/range {p5 .. p5}, Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$Options;->getSku-XDnIXWU()Ljava/lang/String;

    .line 192
    .line 193
    .line 194
    move-result-object v11

    .line 195
    invoke-virtual {v8, v10, v11}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 196
    .line 197
    .line 198
    const-string v10, "purchaseToken"

    .line 199
    .line 200
    invoke-virtual/range {p5 .. p5}, Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$Options;->getPurchaseToken-Ec2khIQ()Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object v11

    .line 204
    invoke-virtual {v8, v10, v11}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 205
    .line 206
    .line 207
    const-string v10, "skuInfo"

    .line 208
    .line 209
    new-instance v11, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;

    .line 210
    .line 211
    invoke-direct {v11}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;-><init>()V

    .line 212
    .line 213
    .line 214
    const-string v12, "localizedPrice"

    .line 215
    .line 216
    invoke-virtual/range {p5 .. p5}, Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$Options;->getPriceInfo()Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$PriceInfo;

    .line 217
    .line 218
    .line 219
    move-result-object v13

    .line 220
    invoke-virtual {v13}, Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$PriceInfo;->getLocalizedPrice()Ljava/lang/String;

    .line 221
    .line 222
    .line 223
    move-result-object v13

    .line 224
    invoke-virtual {v11, v12, v13}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 225
    .line 226
    .line 227
    const-string v12, "priceAmountMicros"

    .line 228
    .line 229
    invoke-virtual/range {p5 .. p5}, Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$Options;->getPriceInfo()Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$PriceInfo;

    .line 230
    .line 231
    .line 232
    move-result-object v13

    .line 233
    invoke-virtual {v13}, Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$PriceInfo;->getPriceAmountMicros()Ljava/lang/String;

    .line 234
    .line 235
    .line 236
    move-result-object v13

    .line 237
    invoke-virtual {v11, v12, v13}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 238
    .line 239
    .line 240
    const-string v12, "priceCurrencyCode"

    .line 241
    .line 242
    invoke-virtual/range {p5 .. p5}, Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$Options;->getPriceInfo()Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$PriceInfo;

    .line 243
    .line 244
    .line 245
    move-result-object v13

    .line 246
    invoke-virtual {v13}, Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$PriceInfo;->getPriceCurrencyCode()Ljava/lang/String;

    .line 247
    .line 248
    .line 249
    move-result-object v13

    .line 250
    invoke-virtual {v11, v12, v13}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 251
    .line 252
    .line 253
    invoke-virtual {v11}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;->build()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 254
    .line 255
    .line 256
    move-result-object v11

    .line 257
    invoke-virtual {v8, v10, v11}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;->putByMove(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V

    .line 258
    .line 259
    .line 260
    const-string v10, "userInfo"

    .line 261
    .line 262
    new-instance v11, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;

    .line 263
    .line 264
    invoke-direct {v11}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;-><init>()V

    .line 265
    .line 266
    .line 267
    const-string v12, "marketplace"

    .line 268
    .line 269
    invoke-virtual/range {p5 .. p5}, Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$Options;->getMarketplace-njc2NuI()Ljava/lang/String;

    .line 270
    .line 271
    .line 272
    move-result-object v13

    .line 273
    invoke-virtual {v11, v12, v13}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 274
    .line 275
    .line 276
    const-string v12, "deviceId"

    .line 277
    .line 278
    invoke-virtual {v11, v12, v14}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 279
    .line 280
    .line 281
    invoke-virtual {v11}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;->build()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 282
    .line 283
    .line 284
    move-result-object v11

    .line 285
    invoke-virtual {v8, v10, v11}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;->putByMove(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V

    .line 286
    .line 287
    .line 288
    invoke-virtual {v8}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;->build()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 289
    .line 290
    .line 291
    move-result-object v8

    .line 292
    sget-object v10, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$Json;->INSTANCE:Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$Json;

    .line 293
    .line 294
    invoke-virtual {v9, v8, v10}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;->withBody(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$MapEncoding;)V

    .line 295
    .line 296
    .line 297
    invoke-virtual {v9}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;->build()Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options;

    .line 298
    .line 299
    .line 300
    move-result-object v8

    .line 301
    sget-object v9, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask;->INSTANCE:Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask;

    .line 302
    .line 303
    iput-object v0, v6, Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$perform$1;->L$0:Ljava/lang/Object;

    .line 304
    .line 305
    iput-object v1, v6, Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$perform$1;->L$1:Ljava/lang/Object;

    .line 306
    .line 307
    move-object/from16 v10, p6

    .line 308
    .line 309
    iput-object v10, v6, Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$perform$1;->L$2:Ljava/lang/Object;

    .line 310
    .line 311
    iput-object v2, v6, Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$perform$1;->L$3:Ljava/lang/Object;

    .line 312
    .line 313
    iput-object v2, v6, Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$perform$1;->L$4:Ljava/lang/Object;

    .line 314
    .line 315
    const/4 v11, 0x1

    .line 316
    iput v11, v6, Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$perform$1;->label:I

    .line 317
    .line 318
    invoke-virtual {v9, v0, v8, v6}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask;->perform(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 319
    .line 320
    .line 321
    move-result-object v8
    :try_end_2
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_2 .. :try_end_2} :catch_5
    .catchall {:try_start_2 .. :try_end_2} :catchall_5

    .line 322
    if-ne v8, v7, :cond_5

    .line 323
    .line 324
    goto :goto_2

    .line 325
    :cond_5
    move-object v13, v0

    .line 326
    move-object v12, v1

    .line 327
    move-object v0, v2

    .line 328
    move-object v1, v0

    .line 329
    move-object v2, v8

    .line 330
    move-object v8, v10

    .line 331
    :goto_1
    :try_start_3
    check-cast v2, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 332
    .line 333
    invoke-interface {v2}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrThrow()Ljava/lang/Object;

    .line 334
    .line 335
    .line 336
    move-result-object v2

    .line 337
    check-cast v2, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Result;

    .line 338
    .line 339
    sget-object v9, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options;->Companion:Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options$Companion;

    .line 340
    .line 341
    invoke-virtual {v13}, Lcom/apple/mediaservices/amskit/AMSKit;->getBundleInfo()Lcom/apple/mediaservices/amskit/AndroidBundleInfo;

    .line 342
    .line 343
    .line 344
    move-result-object v9

    .line 345
    new-instance v10, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$OptionsBuilder;

    .line 346
    .line 347
    invoke-direct {v10, v12, v9}, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$OptionsBuilder;-><init>(Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;)V

    .line 348
    .line 349
    .line 350
    invoke-interface {v8, v10}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 351
    .line 352
    .line 353
    invoke-virtual {v10}, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$OptionsBuilder;->build()Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options;

    .line 354
    .line 355
    .line 356
    move-result-object v8

    .line 357
    sget-object v9, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask;->INSTANCE:Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask;

    .line 358
    .line 359
    iput-object v1, v6, Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$perform$1;->L$0:Ljava/lang/Object;

    .line 360
    .line 361
    iput-object v0, v6, Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$perform$1;->L$1:Ljava/lang/Object;

    .line 362
    .line 363
    const/4 v10, 0x0

    .line 364
    iput-object v10, v6, Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$perform$1;->L$2:Ljava/lang/Object;

    .line 365
    .line 366
    iput-object v10, v6, Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$perform$1;->L$3:Ljava/lang/Object;

    .line 367
    .line 368
    iput-object v10, v6, Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$perform$1;->L$4:Ljava/lang/Object;

    .line 369
    .line 370
    const/4 v10, 0x2

    .line 371
    iput v10, v6, Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$perform$1;->label:I

    .line 372
    .line 373
    invoke-virtual {v9, v13, v2, v8, v6}, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask;->performForResult(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Result;Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 374
    .line 375
    .line 376
    move-result-object v2
    :try_end_3
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 377
    if-ne v2, v7, :cond_1

    .line 378
    .line 379
    :goto_2
    return-object v7

    .line 380
    :goto_3
    :try_start_4
    check-cast v0, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 381
    .line 382
    invoke-interface {v0}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrThrow()Ljava/lang/Object;

    .line 383
    .line 384
    .line 385
    move-result-object v0

    .line 386
    move-object v6, v0

    .line 387
    check-cast v6, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Result;

    .line 388
    .line 389
    sget-object v0, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;->Companion:Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse$Companion;

    .line 390
    .line 391
    invoke-virtual {v6}, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Result;->getHttpResponse()Lcom/apple/mediaservices/amskit/network/HTTPResponse;

    .line 392
    .line 393
    .line 394
    move-result-object v7

    .line 395
    new-instance v8, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse$Companion$parseFromSuccessfulResponse$httpResponseBodyUserInfo$1;

    .line 396
    .line 397
    invoke-direct {v8, v7}, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse$Companion$parseFromSuccessfulResponse$httpResponseBodyUserInfo$1;-><init>(Lcom/apple/mediaservices/amskit/network/HTTPResponse;)V

    .line 398
    .line 399
    .line 400
    invoke-virtual {v7}, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->successfulStatusCodeOrError$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/AMSException;

    .line 401
    .line 402
    .line 403
    move-result-object v22

    .line 404
    if-eqz v22, :cond_6

    .line 405
    .line 406
    sget-object v3, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 407
    .line 408
    new-instance v0, Ljava/lang/StringBuilder;

    .line 409
    .line 410
    invoke-direct {v0, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 411
    .line 412
    .line 413
    invoke-virtual {v7}, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->getStatusCode()I

    .line 414
    .line 415
    .line 416
    move-result v4

    .line 417
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 418
    .line 419
    .line 420
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 421
    .line 422
    .line 423
    move-result-object v18
    :try_end_4
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_4 .. :try_end_4} :catch_2
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 424
    :try_start_5
    invoke-virtual {v7}, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->getDecodedObject()Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 425
    .line 426
    .line 427
    move-result-object v0

    .line 428
    invoke-interface {v0}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrThrow()Ljava/lang/Object;

    .line 429
    .line 430
    .line 431
    move-result-object v0

    .line 432
    check-cast v0, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 433
    .line 434
    invoke-static {}, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponseKt;->getCommerceJson()Lgk/c;

    .line 435
    .line 436
    .line 437
    move-result-object v4

    .line 438
    const/4 v10, 0x0

    .line 439
    const/4 v11, 0x1

    .line 440
    invoke-static {v0, v10, v11, v10}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;->toJson$default(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Ljava/util/EnumSet;ILjava/lang/Object;)Ljava/lang/String;

    .line 441
    .line 442
    .line 443
    move-result-object v0

    .line 444
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 445
    .line 446
    .line 447
    sget-object v5, Lcom/apple/mediaservices/amskit/purchase/commerceapi/UpdateTokenResponse;->Companion:Lcom/apple/mediaservices/amskit/purchase/commerceapi/UpdateTokenResponse$Companion;

    .line 448
    .line 449
    invoke-virtual {v5}, Lcom/apple/mediaservices/amskit/purchase/commerceapi/UpdateTokenResponse$Companion;->serializer()Lbk/c;

    .line 450
    .line 451
    .line 452
    move-result-object v5

    .line 453
    invoke-virtual {v4, v5, v0}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 454
    .line 455
    .line 456
    move-result-object v0

    .line 457
    check-cast v0, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;

    .line 458
    .line 459
    invoke-virtual {v3, v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->success(Ljava/lang/Object;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 460
    .line 461
    .line 462
    move-result-object v0
    :try_end_5
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_5 .. :try_end_5} :catch_1
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 463
    goto :goto_6

    .line 464
    :catchall_1
    move-exception v0

    .line 465
    move-object v12, v0

    .line 466
    goto :goto_4

    .line 467
    :catch_1
    move-exception v0

    .line 468
    goto :goto_5

    .line 469
    :goto_4
    :try_start_6
    new-instance v7, Lcom/apple/mediaservices/amskit/AMSException;

    .line 470
    .line 471
    sget-object v8, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->jniError:Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;

    .line 472
    .line 473
    sget-object v9, Lcom/apple/mediaservices/amskit/AMSException$Category;->Jni:Lcom/apple/mediaservices/amskit/AMSException$Category;

    .line 474
    .line 475
    const-string v10, "unknown jni error"

    .line 476
    .line 477
    const/4 v11, 0x0

    .line 478
    const/4 v13, 0x0

    .line 479
    const/16 v14, 0x28

    .line 480
    .line 481
    const/4 v15, 0x0

    .line 482
    invoke-direct/range {v7 .. v15}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;Lcom/apple/mediaservices/amskit/AMSException$Category;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    .line 483
    .line 484
    .line 485
    invoke-virtual {v3, v7}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 486
    .line 487
    .line 488
    move-result-object v0

    .line 489
    goto :goto_6

    .line 490
    :catchall_2
    move-exception v0

    .line 491
    move-object v1, v2

    .line 492
    goto/16 :goto_d

    .line 493
    .line 494
    :catch_2
    move-exception v0

    .line 495
    move-object v1, v2

    .line 496
    goto/16 :goto_e

    .line 497
    .line 498
    :goto_5
    invoke-virtual {v3, v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 499
    .line 500
    .line 501
    move-result-object v0

    .line 502
    :goto_6
    invoke-interface {v0}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrNull()Ljava/lang/Object;

    .line 503
    .line 504
    .line 505
    move-result-object v0

    .line 506
    move-object/from16 v19, v0

    .line 507
    .line 508
    check-cast v19, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;

    .line 509
    .line 510
    new-instance v17, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceException;

    .line 511
    .line 512
    const/16 v23, 0xc

    .line 513
    .line 514
    const/16 v24, 0x0

    .line 515
    .line 516
    const/16 v20, 0x0

    .line 517
    .line 518
    const/16 v21, 0x0

    .line 519
    .line 520
    invoke-direct/range {v17 .. v24}, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceException;-><init>(Ljava/lang/String;Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;Lcom/apple/mediaservices/amskit/AMSErrorCode;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Ljava/lang/Throwable;ILkotlin/jvm/internal/g;)V

    .line 521
    .line 522
    .line 523
    move-object/from16 v0, v17

    .line 524
    .line 525
    invoke-virtual {v3, v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 526
    .line 527
    .line 528
    move-result-object v0

    .line 529
    goto/16 :goto_c

    .line 530
    .line 531
    :cond_6
    sget-object v5, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;
    :try_end_6
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_6 .. :try_end_6} :catch_2
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 532
    .line 533
    :try_start_7
    invoke-virtual {v7}, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->getDecodedObject()Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 534
    .line 535
    .line 536
    move-result-object v0

    .line 537
    invoke-interface {v0}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrThrow()Ljava/lang/Object;

    .line 538
    .line 539
    .line 540
    move-result-object v0

    .line 541
    check-cast v0, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 542
    .line 543
    invoke-static {}, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponseKt;->getCommerceJson()Lgk/c;

    .line 544
    .line 545
    .line 546
    move-result-object v9
    :try_end_7
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_7 .. :try_end_7} :catch_4
    .catchall {:try_start_7 .. :try_end_7} :catchall_4

    .line 547
    const/4 v10, 0x0

    .line 548
    const/4 v11, 0x1

    .line 549
    :try_start_8
    invoke-static {v0, v10, v11, v10}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;->toJson$default(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Ljava/util/EnumSet;ILjava/lang/Object;)Ljava/lang/String;

    .line 550
    .line 551
    .line 552
    move-result-object v0

    .line 553
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 554
    .line 555
    .line 556
    sget-object v11, Lcom/apple/mediaservices/amskit/purchase/commerceapi/UpdateTokenResponse;->Companion:Lcom/apple/mediaservices/amskit/purchase/commerceapi/UpdateTokenResponse$Companion;

    .line 557
    .line 558
    invoke-virtual {v11}, Lcom/apple/mediaservices/amskit/purchase/commerceapi/UpdateTokenResponse$Companion;->serializer()Lbk/c;

    .line 559
    .line 560
    .line 561
    move-result-object v11

    .line 562
    invoke-virtual {v9, v11, v0}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 563
    .line 564
    .line 565
    move-result-object v0

    .line 566
    check-cast v0, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;

    .line 567
    .line 568
    invoke-virtual {v5, v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->success(Ljava/lang/Object;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 569
    .line 570
    .line 571
    move-result-object v0
    :try_end_8
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_8 .. :try_end_8} :catch_3
    .catchall {:try_start_8 .. :try_end_8} :catchall_3

    .line 572
    goto :goto_a

    .line 573
    :catchall_3
    move-exception v0

    .line 574
    :goto_7
    move-object/from16 v16, v0

    .line 575
    .line 576
    goto :goto_8

    .line 577
    :catch_3
    move-exception v0

    .line 578
    goto :goto_9

    .line 579
    :catchall_4
    move-exception v0

    .line 580
    const/4 v10, 0x0

    .line 581
    goto :goto_7

    .line 582
    :catch_4
    move-exception v0

    .line 583
    const/4 v10, 0x0

    .line 584
    goto :goto_9

    .line 585
    :goto_8
    :try_start_9
    new-instance v11, Lcom/apple/mediaservices/amskit/AMSException;

    .line 586
    .line 587
    sget-object v12, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->jniError:Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;

    .line 588
    .line 589
    sget-object v13, Lcom/apple/mediaservices/amskit/AMSException$Category;->Jni:Lcom/apple/mediaservices/amskit/AMSException$Category;

    .line 590
    .line 591
    const-string v14, "unknown jni error"

    .line 592
    .line 593
    const/4 v15, 0x0

    .line 594
    const/16 v17, 0x0

    .line 595
    .line 596
    const/16 v18, 0x28

    .line 597
    .line 598
    const/16 v19, 0x0

    .line 599
    .line 600
    invoke-direct/range {v11 .. v19}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;Lcom/apple/mediaservices/amskit/AMSException$Category;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    .line 601
    .line 602
    .line 603
    invoke-virtual {v5, v11}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 604
    .line 605
    .line 606
    move-result-object v0

    .line 607
    goto :goto_a

    .line 608
    :goto_9
    invoke-virtual {v5, v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 609
    .line 610
    .line 611
    move-result-object v0

    .line 612
    :goto_a
    instance-of v5, v0, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 613
    .line 614
    if-eqz v5, :cond_9

    .line 615
    .line 616
    check-cast v0, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 617
    .line 618
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;->getValue()Ljava/lang/Object;

    .line 619
    .line 620
    .line 621
    move-result-object v0

    .line 622
    check-cast v0, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;

    .line 623
    .line 624
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;->hasError()Z

    .line 625
    .line 626
    .line 627
    move-result v3

    .line 628
    if-eqz v3, :cond_8

    .line 629
    .line 630
    sget-object v3, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 631
    .line 632
    new-instance v5, Ljava/lang/StringBuilder;

    .line 633
    .line 634
    invoke-direct {v5, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 635
    .line 636
    .line 637
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;->getError()Ljava/lang/String;

    .line 638
    .line 639
    .line 640
    move-result-object v4

    .line 641
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 642
    .line 643
    .line 644
    const-string v4, "/["

    .line 645
    .line 646
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 647
    .line 648
    .line 649
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;->getErrors()[Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceError;

    .line 650
    .line 651
    .line 652
    move-result-object v4

    .line 653
    if-eqz v4, :cond_7

    .line 654
    .line 655
    const/16 v7, 0x3f

    .line 656
    .line 657
    const/4 v9, 0x0

    .line 658
    const/4 v10, 0x0

    .line 659
    const/4 v11, 0x0

    .line 660
    const/4 v12, 0x0

    .line 661
    move-object/from16 p0, v4

    .line 662
    .line 663
    move/from16 p5, v7

    .line 664
    .line 665
    move-object/from16 p1, v9

    .line 666
    .line 667
    move-object/from16 p2, v10

    .line 668
    .line 669
    move-object/from16 p3, v11

    .line 670
    .line 671
    move-object/from16 p4, v12

    .line 672
    .line 673
    invoke-static/range {p0 .. p5}, Lbi/n;->b0([Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 674
    .line 675
    .line 676
    move-result-object v11

    .line 677
    goto :goto_b

    .line 678
    :cond_7
    move-object v11, v10

    .line 679
    :goto_b
    invoke-virtual {v5, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 680
    .line 681
    .line 682
    const/16 v4, 0x5d

    .line 683
    .line 684
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 685
    .line 686
    .line 687
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 688
    .line 689
    .line 690
    move-result-object v4

    .line 691
    invoke-interface {v8}, Loi/a;->invoke()Ljava/lang/Object;

    .line 692
    .line 693
    .line 694
    move-result-object v5

    .line 695
    check-cast v5, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 696
    .line 697
    new-instance v7, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceException;

    .line 698
    .line 699
    const/4 v8, 0x0

    .line 700
    const/4 v9, 0x0

    .line 701
    const/16 v10, 0x14

    .line 702
    .line 703
    const/4 v11, 0x0

    .line 704
    move-object/from16 p2, v0

    .line 705
    .line 706
    move-object/from16 p1, v4

    .line 707
    .line 708
    move-object/from16 p4, v5

    .line 709
    .line 710
    move-object/from16 p0, v7

    .line 711
    .line 712
    move-object/from16 p3, v8

    .line 713
    .line 714
    move-object/from16 p5, v9

    .line 715
    .line 716
    move/from16 p6, v10

    .line 717
    .line 718
    move-object/from16 p7, v11

    .line 719
    .line 720
    invoke-direct/range {p0 .. p7}, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceException;-><init>(Ljava/lang/String;Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;Lcom/apple/mediaservices/amskit/AMSErrorCode;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Ljava/lang/Throwable;ILkotlin/jvm/internal/g;)V

    .line 721
    .line 722
    .line 723
    move-object/from16 v0, p0

    .line 724
    .line 725
    invoke-virtual {v3, v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 726
    .line 727
    .line 728
    move-result-object v0

    .line 729
    goto :goto_c

    .line 730
    :cond_8
    sget-object v3, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 731
    .line 732
    invoke-virtual {v3, v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->success(Ljava/lang/Object;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 733
    .line 734
    .line 735
    move-result-object v0

    .line 736
    goto :goto_c

    .line 737
    :cond_9
    instance-of v4, v0, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 738
    .line 739
    if-eqz v4, :cond_a

    .line 740
    .line 741
    check-cast v0, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 742
    .line 743
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;->getException()Lcom/apple/mediaservices/amskit/AMSException;

    .line 744
    .line 745
    .line 746
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 747
    .line 748
    new-instance v4, Ljava/lang/StringBuilder;

    .line 749
    .line 750
    invoke-direct {v4, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 751
    .line 752
    .line 753
    invoke-virtual {v7}, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->getStatusCode()I

    .line 754
    .line 755
    .line 756
    move-result v3

    .line 757
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 758
    .line 759
    .line 760
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 761
    .line 762
    .line 763
    move-result-object v3

    .line 764
    invoke-interface {v8}, Loi/a;->invoke()Ljava/lang/Object;

    .line 765
    .line 766
    .line 767
    move-result-object v4

    .line 768
    check-cast v4, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 769
    .line 770
    new-instance v5, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceException;

    .line 771
    .line 772
    const/16 v7, 0x16

    .line 773
    .line 774
    const/4 v8, 0x0

    .line 775
    const/4 v9, 0x0

    .line 776
    const/4 v10, 0x0

    .line 777
    const/4 v11, 0x0

    .line 778
    move-object/from16 p1, v3

    .line 779
    .line 780
    move-object/from16 p4, v4

    .line 781
    .line 782
    move-object/from16 p0, v5

    .line 783
    .line 784
    move/from16 p6, v7

    .line 785
    .line 786
    move-object/from16 p7, v8

    .line 787
    .line 788
    move-object/from16 p2, v9

    .line 789
    .line 790
    move-object/from16 p3, v10

    .line 791
    .line 792
    move-object/from16 p5, v11

    .line 793
    .line 794
    invoke-direct/range {p0 .. p7}, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceException;-><init>(Ljava/lang/String;Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;Lcom/apple/mediaservices/amskit/AMSErrorCode;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Ljava/lang/Throwable;ILkotlin/jvm/internal/g;)V

    .line 795
    .line 796
    .line 797
    move-object/from16 v3, p0

    .line 798
    .line 799
    invoke-virtual {v0, v3}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 800
    .line 801
    .line 802
    move-result-object v0

    .line 803
    :goto_c
    invoke-interface {v0}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrThrow()Ljava/lang/Object;

    .line 804
    .line 805
    .line 806
    invoke-virtual {v1, v6}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->success(Ljava/lang/Object;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 807
    .line 808
    .line 809
    move-result-object v0

    .line 810
    goto :goto_12

    .line 811
    :cond_a
    new-instance v0, Lai/n;

    .line 812
    .line 813
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 814
    .line 815
    .line 816
    throw v0
    :try_end_9
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_9 .. :try_end_9} :catch_2
    .catchall {:try_start_9 .. :try_end_9} :catchall_2

    .line 817
    :goto_d
    move-object v8, v0

    .line 818
    move-object v2, v1

    .line 819
    goto :goto_10

    .line 820
    :goto_e
    move-object v2, v1

    .line 821
    goto :goto_11

    .line 822
    :catchall_5
    move-exception v0

    .line 823
    goto :goto_f

    .line 824
    :catch_5
    move-exception v0

    .line 825
    goto :goto_11

    .line 826
    :goto_f
    move-object v8, v0

    .line 827
    :goto_10
    new-instance v3, Lcom/apple/mediaservices/amskit/AMSException;

    .line 828
    .line 829
    sget-object v4, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->jniError:Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;

    .line 830
    .line 831
    sget-object v5, Lcom/apple/mediaservices/amskit/AMSException$Category;->Jni:Lcom/apple/mediaservices/amskit/AMSException$Category;

    .line 832
    .line 833
    const/4 v7, 0x0

    .line 834
    const/4 v9, 0x0

    .line 835
    const-string v6, "unknown jni error"

    .line 836
    .line 837
    const/16 v10, 0x28

    .line 838
    .line 839
    const/4 v11, 0x0

    .line 840
    invoke-direct/range {v3 .. v11}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;Lcom/apple/mediaservices/amskit/AMSException$Category;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    .line 841
    .line 842
    .line 843
    invoke-virtual {v2, v3}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 844
    .line 845
    .line 846
    move-result-object v0

    .line 847
    goto :goto_12

    .line 848
    :goto_11
    invoke-virtual {v2, v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 849
    .line 850
    .line 851
    move-result-object v0

    .line 852
    :goto_12
    return-object v0
.end method
