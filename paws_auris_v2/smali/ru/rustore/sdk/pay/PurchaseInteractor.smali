.class public final Lru/rustore/sdk/pay/PurchaseInteractor;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final В:Lru/rustore/sdk/pay/internal/nf;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/nf;)V
    .locals 1

    .line 1
    const-string v0, "controller"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lru/rustore/sdk/pay/PurchaseInteractor;->В:Lru/rustore/sdk/pay/internal/nf;

    .line 10
    .line 11
    return-void
.end method

.method public static synthetic confirmTwoStepPurchase$default(Lru/rustore/sdk/pay/PurchaseInteractor;Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/DeveloperPayload;ILjava/lang/Object;)Lru/rustore/sdk/core/tasks/Task;
    .locals 0

    .line 1
    and-int/lit8 p3, p3, 0x2

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    const/4 p2, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2}, Lru/rustore/sdk/pay/PurchaseInteractor;->confirmTwoStepPurchase(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/DeveloperPayload;)Lru/rustore/sdk/core/tasks/Task;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static synthetic getPurchases$default(Lru/rustore/sdk/pay/PurchaseInteractor;Lru/rustore/sdk/pay/model/ProductType;Lru/rustore/sdk/pay/model/PurchaseStatus;Lru/rustore/sdk/pay/model/AcknowledgementState;ILjava/lang/Object;)Lru/rustore/sdk/core/tasks/Task;
    .locals 1

    .line 1
    and-int/lit8 p5, p4, 0x1

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p5, :cond_0

    .line 5
    .line 6
    move-object p1, v0

    .line 7
    :cond_0
    and-int/lit8 p5, p4, 0x2

    .line 8
    .line 9
    if-eqz p5, :cond_1

    .line 10
    .line 11
    move-object p2, v0

    .line 12
    :cond_1
    and-int/lit8 p4, p4, 0x4

    .line 13
    .line 14
    if-eqz p4, :cond_2

    .line 15
    .line 16
    move-object p3, v0

    .line 17
    :cond_2
    invoke-virtual {p0, p1, p2, p3}, Lru/rustore/sdk/pay/PurchaseInteractor;->getPurchases(Lru/rustore/sdk/pay/model/ProductType;Lru/rustore/sdk/pay/model/PurchaseStatus;Lru/rustore/sdk/pay/model/AcknowledgementState;)Lru/rustore/sdk/core/tasks/Task;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method

.method public static synthetic purchase$default(Lru/rustore/sdk/pay/PurchaseInteractor;Lru/rustore/sdk/pay/model/ProductPurchaseParams;Lru/rustore/sdk/pay/model/PreferredPurchaseType;Lru/rustore/sdk/pay/model/SdkTheme;Lru/rustore/sdk/pay/callback/PurchaseEventListener;ILjava/lang/Object;)Lru/rustore/sdk/core/tasks/Task;
    .locals 0

    .line 1
    and-int/lit8 p6, p5, 0x2

    .line 2
    .line 3
    if-eqz p6, :cond_0

    .line 4
    .line 5
    sget-object p2, Lru/rustore/sdk/pay/model/PreferredPurchaseType;->ONE_STEP:Lru/rustore/sdk/pay/model/PreferredPurchaseType;

    .line 6
    .line 7
    :cond_0
    and-int/lit8 p6, p5, 0x4

    .line 8
    .line 9
    if-eqz p6, :cond_1

    .line 10
    .line 11
    sget-object p3, Lru/rustore/sdk/pay/model/SdkTheme;->LIGHT:Lru/rustore/sdk/pay/model/SdkTheme;

    .line 12
    .line 13
    :cond_1
    and-int/lit8 p5, p5, 0x8

    .line 14
    .line 15
    if-eqz p5, :cond_2

    .line 16
    .line 17
    const/4 p4, 0x0

    .line 18
    :cond_2
    invoke-virtual {p0, p1, p2, p3, p4}, Lru/rustore/sdk/pay/PurchaseInteractor;->purchase(Lru/rustore/sdk/pay/model/ProductPurchaseParams;Lru/rustore/sdk/pay/model/PreferredPurchaseType;Lru/rustore/sdk/pay/model/SdkTheme;Lru/rustore/sdk/pay/callback/PurchaseEventListener;)Lru/rustore/sdk/core/tasks/Task;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method

.method public static synthetic purchaseTwoStep$default(Lru/rustore/sdk/pay/PurchaseInteractor;Lru/rustore/sdk/pay/model/ProductPurchaseParams;Lru/rustore/sdk/pay/model/SdkTheme;Lru/rustore/sdk/pay/callback/PurchaseEventListener;ILjava/lang/Object;)Lru/rustore/sdk/core/tasks/Task;
    .locals 0

    .line 1
    and-int/lit8 p5, p4, 0x2

    .line 2
    .line 3
    if-eqz p5, :cond_0

    .line 4
    .line 5
    sget-object p2, Lru/rustore/sdk/pay/model/SdkTheme;->LIGHT:Lru/rustore/sdk/pay/model/SdkTheme;

    .line 6
    .line 7
    :cond_0
    and-int/lit8 p4, p4, 0x4

    .line 8
    .line 9
    if-eqz p4, :cond_1

    .line 10
    .line 11
    const/4 p3, 0x0

    .line 12
    :cond_1
    invoke-virtual {p0, p1, p2, p3}, Lru/rustore/sdk/pay/PurchaseInteractor;->purchaseTwoStep(Lru/rustore/sdk/pay/model/ProductPurchaseParams;Lru/rustore/sdk/pay/model/SdkTheme;Lru/rustore/sdk/pay/callback/PurchaseEventListener;)Lru/rustore/sdk/core/tasks/Task;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public static synthetic updateAcknowledgementState$default(Lru/rustore/sdk/pay/PurchaseInteractor;Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/AcknowledgementState;Lru/rustore/sdk/pay/model/DeveloperPayload;ILjava/lang/Object;)Lru/rustore/sdk/core/tasks/Task;
    .locals 0

    .line 1
    and-int/lit8 p4, p4, 0x4

    .line 2
    .line 3
    if-eqz p4, :cond_0

    .line 4
    .line 5
    const/4 p3, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Lru/rustore/sdk/pay/PurchaseInteractor;->updateAcknowledgementState(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/AcknowledgementState;Lru/rustore/sdk/pay/model/DeveloperPayload;)Lru/rustore/sdk/core/tasks/Task;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method


# virtual methods
.method public final cancelTwoStepPurchase(Lru/rustore/sdk/pay/model/PurchaseId;)Lru/rustore/sdk/core/tasks/Task;
    .locals 10

    .line 1
    const-string v0, "purchaseId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lru/rustore/sdk/pay/PurchaseInteractor;->В:Lru/rustore/sdk/pay/internal/nf;

    .line 7
    .line 8
    iget-object v2, v1, Lru/rustore/sdk/pay/internal/nf;->n:Lru/rustore/sdk/pay/internal/qf;

    .line 9
    .line 10
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    new-instance v3, Lkotlin/collections/builders/MapBuilder;

    .line 14
    .line 15
    invoke-direct {v3}, Lkotlin/collections/builders/MapBuilder;-><init>()V

    .line 16
    .line 17
    .line 18
    new-instance v4, Lkotlin/collections/builders/MapBuilder;

    .line 19
    .line 20
    invoke-direct {v4}, Lkotlin/collections/builders/MapBuilder;-><init>()V

    .line 21
    .line 22
    .line 23
    iget-object v5, v2, Lru/rustore/sdk/pay/internal/qf;->a:Lru/rustore/sdk/pay/internal/g7;

    .line 24
    .line 25
    iget-object v5, v5, Lru/rustore/sdk/pay/internal/g7;->a:Lru/rustore/sdk/pay/internal/ho;

    .line 26
    .line 27
    invoke-virtual {v5}, Lru/rustore/sdk/pay/internal/ho;->a()Lru/rustore/sdk/pay/internal/co;

    .line 28
    .line 29
    .line 30
    move-result-object v5

    .line 31
    new-instance v6, Lkotlin/Pair;

    .line 32
    .line 33
    const-string v7, "sdkName"

    .line 34
    .line 35
    const-string v8, "ru.rustore.sdk:pay"

    .line 36
    .line 37
    invoke-direct {v6, v7, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    iget-object v5, v5, Lru/rustore/sdk/pay/internal/co;->a:Ljava/lang/String;

    .line 41
    .line 42
    new-instance v7, Lkotlin/Pair;

    .line 43
    .line 44
    const-string v8, "sdkType"

    .line 45
    .line 46
    invoke-direct {v7, v8, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    new-instance v5, Lkotlin/Pair;

    .line 50
    .line 51
    const-string v8, "sdkVersion"

    .line 52
    .line 53
    const-string v9, "11.1.0"

    .line 54
    .line 55
    invoke-direct {v5, v8, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    const/4 v8, 0x3

    .line 59
    new-array v8, v8, [Lkotlin/Pair;

    .line 60
    .line 61
    const/4 v9, 0x0

    .line 62
    aput-object v6, v8, v9

    .line 63
    .line 64
    const/4 v6, 0x1

    .line 65
    aput-object v7, v8, v6

    .line 66
    .line 67
    const/4 v7, 0x2

    .line 68
    aput-object v5, v8, v7

    .line 69
    .line 70
    invoke-static {v8}, Lkotlin/collections/MapsKt;->Х([Lkotlin/Pair;)Ljava/util/Map;

    .line 71
    .line 72
    .line 73
    move-result-object v5

    .line 74
    invoke-virtual {v4, v5}, Lkotlin/collections/builders/MapBuilder;->putAll(Ljava/util/Map;)V

    .line 75
    .line 76
    .line 77
    iget-object v5, v2, Lru/rustore/sdk/pay/internal/qf;->b:Lru/rustore/sdk/pay/internal/w7;

    .line 78
    .line 79
    invoke-virtual {v5}, Lru/rustore/sdk/pay/internal/w7;->a()Lru/rustore/sdk/pay/internal/nn;

    .line 80
    .line 81
    .line 82
    move-result-object v5

    .line 83
    iget-boolean v5, v5, Lru/rustore/sdk/pay/internal/nn;->a:Z

    .line 84
    .line 85
    if-ne v5, v6, :cond_0

    .line 86
    .line 87
    const-string v5, "1"

    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_0
    if-nez v5, :cond_1

    .line 91
    .line 92
    const-string v5, "0"

    .line 93
    .line 94
    :goto_0
    const-string v7, "sandbox"

    .line 95
    .line 96
    invoke-virtual {v4, v7, v5}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    iget-object v5, v2, Lru/rustore/sdk/pay/internal/qf;->d:Lru/rustore/sdk/pay/internal/tt;

    .line 100
    .line 101
    iget-object v5, v5, Lru/rustore/sdk/pay/internal/tt;->a:Lru/rustore/sdk/pay/internal/kp;

    .line 102
    .line 103
    iget-object v5, v5, Lru/rustore/sdk/pay/internal/kp;->c:Lru/rustore/sdk/pay/internal/q;

    .line 104
    .line 105
    iget-object v5, v5, Lru/rustore/sdk/pay/internal/q;->a:Ljava/util/concurrent/atomic/AtomicReference;

    .line 106
    .line 107
    invoke-virtual {v5}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v5

    .line 111
    check-cast v5, Lru/rustore/sdk/pay/internal/jp;

    .line 112
    .line 113
    instance-of v5, v5, Lru/rustore/sdk/pay/internal/jp$b;

    .line 114
    .line 115
    xor-int/2addr v5, v6

    .line 116
    invoke-static {v5}, Ljava/lang/String;->valueOf(Z)Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v5

    .line 120
    const-string v6, "without_rustore"

    .line 121
    .line 122
    invoke-virtual {v4, v6, v5}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    iget-object v5, v2, Lru/rustore/sdk/pay/internal/qf;->e:Landroid/content/Context;

    .line 126
    .line 127
    invoke-virtual {v5}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v5

    .line 131
    const-string v6, "package_name"

    .line 132
    .line 133
    invoke-virtual {v4, v6, v5}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    invoke-virtual {v4}, Lkotlin/collections/builders/MapBuilder;->build()Lkotlin/collections/builders/MapBuilder;

    .line 137
    .line 138
    .line 139
    move-result-object v4

    .line 140
    invoke-virtual {v3, v4}, Lkotlin/collections/builders/MapBuilder;->putAll(Ljava/util/Map;)V

    .line 141
    .line 142
    .line 143
    invoke-virtual {p1}, Lru/rustore/sdk/pay/model/PurchaseId;->getValue()Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v4

    .line 147
    invoke-virtual {v3, v0, v4}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    invoke-virtual {v3}, Lkotlin/collections/builders/MapBuilder;->build()Lkotlin/collections/builders/MapBuilder;

    .line 151
    .line 152
    .line 153
    move-result-object v0

    .line 154
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/qf;->c:Lru/rustore/sdk/pay/internal/v;

    .line 155
    .line 156
    const-string v3, "paySheet.purchaseProduct.cancelled"

    .line 157
    .line 158
    invoke-virtual {v2, v3, v0}, Lru/rustore/sdk/pay/internal/v;->a(Ljava/lang/String;Ljava/util/Map;)V

    .line 159
    .line 160
    .line 161
    iget-object v0, v1, Lru/rustore/sdk/pay/internal/nf;->g:Lru/rustore/sdk/pay/internal/d4;

    .line 162
    .line 163
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 164
    .line 165
    .line 166
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/d4;->a:Lru/rustore/sdk/pay/internal/ys;

    .line 167
    .line 168
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 169
    .line 170
    .line 171
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/ys;->a:Lru/rustore/sdk/pay/internal/ks;

    .line 172
    .line 173
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 174
    .line 175
    .line 176
    iget-object v2, v1, Lru/rustore/sdk/pay/internal/ks;->a:Lru/rustore/sdk/pay/internal/rs;

    .line 177
    .line 178
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 179
    .line 180
    .line 181
    sget-object v3, Lru/rustore/sdk/reactive/single/Single;->Companion:Lru/rustore/sdk/reactive/single/Single$Companion;

    .line 182
    .line 183
    new-instance v4, Lru/rustore/sdk/pay/internal/os;

    .line 184
    .line 185
    invoke-direct {v4, p1}, Lru/rustore/sdk/pay/internal/os;-><init>(Lru/rustore/sdk/pay/model/PurchaseId;)V

    .line 186
    .line 187
    .line 188
    invoke-virtual {v3, v4}, Lru/rustore/sdk/reactive/single/Single$Companion;->from(Lkotlin/jvm/functions/Function0;)Lru/rustore/sdk/reactive/single/Single;

    .line 189
    .line 190
    .line 191
    move-result-object v3

    .line 192
    sget-object v4, Lru/rustore/sdk/reactive/core/Dispatchers;->INSTANCE:Lru/rustore/sdk/reactive/core/Dispatchers;

    .line 193
    .line 194
    invoke-virtual {v4}, Lru/rustore/sdk/reactive/core/Dispatchers;->getIo()Lru/rustore/sdk/reactive/core/Dispatcher;

    .line 195
    .line 196
    .line 197
    move-result-object v4

    .line 198
    invoke-static {v3, v4}, Lru/rustore/sdk/reactive/single/SingleSubscribeOnKt;->subscribeOn(Lru/rustore/sdk/reactive/single/Single;Lru/rustore/sdk/reactive/core/Dispatcher;)Lru/rustore/sdk/reactive/single/Single;

    .line 199
    .line 200
    .line 201
    move-result-object v3

    .line 202
    new-instance v4, Lru/rustore/sdk/pay/internal/ls;

    .line 203
    .line 204
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/rs;->a:Lru/rustore/sdk/pay/internal/h1;

    .line 205
    .line 206
    invoke-direct {v4, v2}, Lru/rustore/sdk/pay/internal/ls;-><init>(Ljava/lang/Object;)V

    .line 207
    .line 208
    .line 209
    invoke-static {v3, v4}, Lru/rustore/sdk/reactive/single/SingleFlatMapKt;->flatMap(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 210
    .line 211
    .line 212
    move-result-object v2

    .line 213
    new-instance v3, Lru/rustore/sdk/pay/internal/hs;

    .line 214
    .line 215
    invoke-direct {v3, v1}, Lru/rustore/sdk/pay/internal/hs;-><init>(Lru/rustore/sdk/pay/internal/ks;)V

    .line 216
    .line 217
    .line 218
    invoke-static {v2, v3}, Lru/rustore/sdk/reactive/single/SingleMapKt;->map(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 219
    .line 220
    .line 221
    move-result-object v1

    .line 222
    sget-object v2, Lru/rustore/sdk/pay/internal/ss;->a:Lru/rustore/sdk/pay/internal/ss;

    .line 223
    .line 224
    invoke-static {v1, v2}, Lru/rustore/sdk/reactive/single/SingleMapKt;->map(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 225
    .line 226
    .line 227
    move-result-object v1

    .line 228
    new-instance v2, Lru/rustore/sdk/pay/internal/c4;

    .line 229
    .line 230
    invoke-direct {v2, p1, v0}, Lru/rustore/sdk/pay/internal/c4;-><init>(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/internal/d4;)V

    .line 231
    .line 232
    .line 233
    invoke-static {v1, v2}, Lru/rustore/sdk/reactive/single/SingleMapKt;->map(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 234
    .line 235
    .line 236
    move-result-object p1

    .line 237
    invoke-static {p1}, Lru/rustore/sdk/pay/internal/ql;->a(Lru/rustore/sdk/reactive/single/Single;)Lru/rustore/sdk/core/tasks/Task;

    .line 238
    .line 239
    .line 240
    move-result-object p1

    .line 241
    return-object p1

    .line 242
    :cond_1
    new-instance p1, Lׅ/zm;

    .line 243
    .line 244
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 245
    .line 246
    .line 247
    throw p1
.end method

.method public final confirmTwoStepPurchase(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/DeveloperPayload;)Lru/rustore/sdk/core/tasks/Task;
    .locals 10

    .line 1
    const-string v0, "purchaseId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lru/rustore/sdk/pay/PurchaseInteractor;->В:Lru/rustore/sdk/pay/internal/nf;

    .line 7
    .line 8
    iget-object v2, v1, Lru/rustore/sdk/pay/internal/nf;->n:Lru/rustore/sdk/pay/internal/qf;

    .line 9
    .line 10
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    new-instance v3, Lkotlin/collections/builders/MapBuilder;

    .line 14
    .line 15
    invoke-direct {v3}, Lkotlin/collections/builders/MapBuilder;-><init>()V

    .line 16
    .line 17
    .line 18
    new-instance v4, Lkotlin/collections/builders/MapBuilder;

    .line 19
    .line 20
    invoke-direct {v4}, Lkotlin/collections/builders/MapBuilder;-><init>()V

    .line 21
    .line 22
    .line 23
    iget-object v5, v2, Lru/rustore/sdk/pay/internal/qf;->a:Lru/rustore/sdk/pay/internal/g7;

    .line 24
    .line 25
    iget-object v5, v5, Lru/rustore/sdk/pay/internal/g7;->a:Lru/rustore/sdk/pay/internal/ho;

    .line 26
    .line 27
    invoke-virtual {v5}, Lru/rustore/sdk/pay/internal/ho;->a()Lru/rustore/sdk/pay/internal/co;

    .line 28
    .line 29
    .line 30
    move-result-object v5

    .line 31
    new-instance v6, Lkotlin/Pair;

    .line 32
    .line 33
    const-string v7, "sdkName"

    .line 34
    .line 35
    const-string v8, "ru.rustore.sdk:pay"

    .line 36
    .line 37
    invoke-direct {v6, v7, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    iget-object v5, v5, Lru/rustore/sdk/pay/internal/co;->a:Ljava/lang/String;

    .line 41
    .line 42
    new-instance v7, Lkotlin/Pair;

    .line 43
    .line 44
    const-string v8, "sdkType"

    .line 45
    .line 46
    invoke-direct {v7, v8, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    new-instance v5, Lkotlin/Pair;

    .line 50
    .line 51
    const-string v8, "sdkVersion"

    .line 52
    .line 53
    const-string v9, "11.1.0"

    .line 54
    .line 55
    invoke-direct {v5, v8, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    const/4 v8, 0x3

    .line 59
    new-array v8, v8, [Lkotlin/Pair;

    .line 60
    .line 61
    const/4 v9, 0x0

    .line 62
    aput-object v6, v8, v9

    .line 63
    .line 64
    const/4 v6, 0x1

    .line 65
    aput-object v7, v8, v6

    .line 66
    .line 67
    const/4 v7, 0x2

    .line 68
    aput-object v5, v8, v7

    .line 69
    .line 70
    invoke-static {v8}, Lkotlin/collections/MapsKt;->Х([Lkotlin/Pair;)Ljava/util/Map;

    .line 71
    .line 72
    .line 73
    move-result-object v5

    .line 74
    invoke-virtual {v4, v5}, Lkotlin/collections/builders/MapBuilder;->putAll(Ljava/util/Map;)V

    .line 75
    .line 76
    .line 77
    iget-object v5, v2, Lru/rustore/sdk/pay/internal/qf;->b:Lru/rustore/sdk/pay/internal/w7;

    .line 78
    .line 79
    invoke-virtual {v5}, Lru/rustore/sdk/pay/internal/w7;->a()Lru/rustore/sdk/pay/internal/nn;

    .line 80
    .line 81
    .line 82
    move-result-object v5

    .line 83
    iget-boolean v5, v5, Lru/rustore/sdk/pay/internal/nn;->a:Z

    .line 84
    .line 85
    if-ne v5, v6, :cond_0

    .line 86
    .line 87
    const-string v5, "1"

    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_0
    if-nez v5, :cond_1

    .line 91
    .line 92
    const-string v5, "0"

    .line 93
    .line 94
    :goto_0
    const-string v7, "sandbox"

    .line 95
    .line 96
    invoke-virtual {v4, v7, v5}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    iget-object v5, v2, Lru/rustore/sdk/pay/internal/qf;->d:Lru/rustore/sdk/pay/internal/tt;

    .line 100
    .line 101
    iget-object v5, v5, Lru/rustore/sdk/pay/internal/tt;->a:Lru/rustore/sdk/pay/internal/kp;

    .line 102
    .line 103
    iget-object v5, v5, Lru/rustore/sdk/pay/internal/kp;->c:Lru/rustore/sdk/pay/internal/q;

    .line 104
    .line 105
    iget-object v5, v5, Lru/rustore/sdk/pay/internal/q;->a:Ljava/util/concurrent/atomic/AtomicReference;

    .line 106
    .line 107
    invoke-virtual {v5}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v5

    .line 111
    check-cast v5, Lru/rustore/sdk/pay/internal/jp;

    .line 112
    .line 113
    instance-of v5, v5, Lru/rustore/sdk/pay/internal/jp$b;

    .line 114
    .line 115
    xor-int/2addr v5, v6

    .line 116
    invoke-static {v5}, Ljava/lang/String;->valueOf(Z)Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v5

    .line 120
    const-string v6, "without_rustore"

    .line 121
    .line 122
    invoke-virtual {v4, v6, v5}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    iget-object v5, v2, Lru/rustore/sdk/pay/internal/qf;->e:Landroid/content/Context;

    .line 126
    .line 127
    invoke-virtual {v5}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v5

    .line 131
    const-string v6, "package_name"

    .line 132
    .line 133
    invoke-virtual {v4, v6, v5}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    invoke-virtual {v4}, Lkotlin/collections/builders/MapBuilder;->build()Lkotlin/collections/builders/MapBuilder;

    .line 137
    .line 138
    .line 139
    move-result-object v4

    .line 140
    invoke-virtual {v3, v4}, Lkotlin/collections/builders/MapBuilder;->putAll(Ljava/util/Map;)V

    .line 141
    .line 142
    .line 143
    invoke-virtual {p1}, Lru/rustore/sdk/pay/model/PurchaseId;->getValue()Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v4

    .line 147
    invoke-virtual {v3, v0, v4}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    invoke-virtual {v3}, Lkotlin/collections/builders/MapBuilder;->build()Lkotlin/collections/builders/MapBuilder;

    .line 151
    .line 152
    .line 153
    move-result-object v0

    .line 154
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/qf;->c:Lru/rustore/sdk/pay/internal/v;

    .line 155
    .line 156
    const-string v3, "paySheet.purchaseProduct.confirmed"

    .line 157
    .line 158
    invoke-virtual {v2, v3, v0}, Lru/rustore/sdk/pay/internal/v;->a(Ljava/lang/String;Ljava/util/Map;)V

    .line 159
    .line 160
    .line 161
    iget-object v0, v1, Lru/rustore/sdk/pay/internal/nf;->f:Lru/rustore/sdk/pay/internal/j4;

    .line 162
    .line 163
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 164
    .line 165
    .line 166
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/j4;->a:Lru/rustore/sdk/pay/internal/ys;

    .line 167
    .line 168
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 169
    .line 170
    .line 171
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/ys;->a:Lru/rustore/sdk/pay/internal/ks;

    .line 172
    .line 173
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 174
    .line 175
    .line 176
    iget-object v2, v1, Lru/rustore/sdk/pay/internal/ks;->a:Lru/rustore/sdk/pay/internal/rs;

    .line 177
    .line 178
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 179
    .line 180
    .line 181
    sget-object v3, Lru/rustore/sdk/reactive/single/Single;->Companion:Lru/rustore/sdk/reactive/single/Single$Companion;

    .line 182
    .line 183
    new-instance v4, Lru/rustore/sdk/pay/internal/ps;

    .line 184
    .line 185
    invoke-direct {v4, p1, p2}, Lru/rustore/sdk/pay/internal/ps;-><init>(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/DeveloperPayload;)V

    .line 186
    .line 187
    .line 188
    invoke-virtual {v3, v4}, Lru/rustore/sdk/reactive/single/Single$Companion;->from(Lkotlin/jvm/functions/Function0;)Lru/rustore/sdk/reactive/single/Single;

    .line 189
    .line 190
    .line 191
    move-result-object p2

    .line 192
    sget-object v3, Lru/rustore/sdk/reactive/core/Dispatchers;->INSTANCE:Lru/rustore/sdk/reactive/core/Dispatchers;

    .line 193
    .line 194
    invoke-virtual {v3}, Lru/rustore/sdk/reactive/core/Dispatchers;->getIo()Lru/rustore/sdk/reactive/core/Dispatcher;

    .line 195
    .line 196
    .line 197
    move-result-object v3

    .line 198
    invoke-static {p2, v3}, Lru/rustore/sdk/reactive/single/SingleSubscribeOnKt;->subscribeOn(Lru/rustore/sdk/reactive/single/Single;Lru/rustore/sdk/reactive/core/Dispatcher;)Lru/rustore/sdk/reactive/single/Single;

    .line 199
    .line 200
    .line 201
    move-result-object p2

    .line 202
    new-instance v3, Lru/rustore/sdk/pay/internal/ms;

    .line 203
    .line 204
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/rs;->a:Lru/rustore/sdk/pay/internal/h1;

    .line 205
    .line 206
    invoke-direct {v3, v2}, Lru/rustore/sdk/pay/internal/ms;-><init>(Ljava/lang/Object;)V

    .line 207
    .line 208
    .line 209
    invoke-static {p2, v3}, Lru/rustore/sdk/reactive/single/SingleFlatMapKt;->flatMap(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 210
    .line 211
    .line 212
    move-result-object p2

    .line 213
    new-instance v2, Lru/rustore/sdk/pay/internal/is;

    .line 214
    .line 215
    invoke-direct {v2, v1}, Lru/rustore/sdk/pay/internal/is;-><init>(Lru/rustore/sdk/pay/internal/ks;)V

    .line 216
    .line 217
    .line 218
    invoke-static {p2, v2}, Lru/rustore/sdk/reactive/single/SingleMapKt;->map(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 219
    .line 220
    .line 221
    move-result-object p2

    .line 222
    sget-object v1, Lru/rustore/sdk/pay/internal/ts;->a:Lru/rustore/sdk/pay/internal/ts;

    .line 223
    .line 224
    invoke-static {p2, v1}, Lru/rustore/sdk/reactive/single/SingleMapKt;->map(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 225
    .line 226
    .line 227
    move-result-object p2

    .line 228
    new-instance v1, Lru/rustore/sdk/pay/internal/i4;

    .line 229
    .line 230
    invoke-direct {v1, p1, v0}, Lru/rustore/sdk/pay/internal/i4;-><init>(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/internal/j4;)V

    .line 231
    .line 232
    .line 233
    invoke-static {p2, v1}, Lru/rustore/sdk/reactive/single/SingleMapKt;->map(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 234
    .line 235
    .line 236
    move-result-object p1

    .line 237
    invoke-static {p1}, Lru/rustore/sdk/pay/internal/ql;->a(Lru/rustore/sdk/reactive/single/Single;)Lru/rustore/sdk/core/tasks/Task;

    .line 238
    .line 239
    .line 240
    move-result-object p1

    .line 241
    return-object p1

    .line 242
    :cond_1
    new-instance p1, Lׅ/zm;

    .line 243
    .line 244
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 245
    .line 246
    .line 247
    throw p1
.end method

.method public final getBillingSubscriptions()Lru/rustore/sdk/core/tasks/Task;
    .locals 5

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/PurchaseInteractor;->В:Lru/rustore/sdk/pay/internal/nf;

    .line 2
    .line 3
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/nf;->d:Lru/rustore/sdk/pay/internal/k3;

    .line 4
    .line 5
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/k3;->a:Lru/rustore/sdk/pay/internal/c3;

    .line 6
    .line 7
    iget-object v2, v1, Lru/rustore/sdk/pay/internal/c3;->a:Lru/rustore/sdk/pay/internal/h3;

    .line 8
    .line 9
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    sget-object v3, Lru/rustore/sdk/reactive/single/Single;->Companion:Lru/rustore/sdk/reactive/single/Single$Companion;

    .line 13
    .line 14
    sget-object v4, Lru/rustore/sdk/pay/internal/f3;->a:Lru/rustore/sdk/pay/internal/f3;

    .line 15
    .line 16
    invoke-virtual {v3, v4}, Lru/rustore/sdk/reactive/single/Single$Companion;->from(Lkotlin/jvm/functions/Function0;)Lru/rustore/sdk/reactive/single/Single;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    sget-object v4, Lru/rustore/sdk/reactive/core/Dispatchers;->INSTANCE:Lru/rustore/sdk/reactive/core/Dispatchers;

    .line 21
    .line 22
    invoke-virtual {v4}, Lru/rustore/sdk/reactive/core/Dispatchers;->getIo()Lru/rustore/sdk/reactive/core/Dispatcher;

    .line 23
    .line 24
    .line 25
    move-result-object v4

    .line 26
    invoke-static {v3, v4}, Lru/rustore/sdk/reactive/single/SingleSubscribeOnKt;->subscribeOn(Lru/rustore/sdk/reactive/single/Single;Lru/rustore/sdk/reactive/core/Dispatcher;)Lru/rustore/sdk/reactive/single/Single;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    new-instance v4, Lru/rustore/sdk/pay/internal/g3;

    .line 31
    .line 32
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/h3;->a:Lru/rustore/sdk/pay/internal/h1;

    .line 33
    .line 34
    invoke-direct {v4, v2}, Lru/rustore/sdk/pay/internal/g3;-><init>(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    invoke-static {v3, v4}, Lru/rustore/sdk/reactive/single/SingleFlatMapKt;->flatMap(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    new-instance v3, Lru/rustore/sdk/pay/internal/b3;

    .line 42
    .line 43
    invoke-direct {v3, v1}, Lru/rustore/sdk/pay/internal/b3;-><init>(Lru/rustore/sdk/pay/internal/c3;)V

    .line 44
    .line 45
    .line 46
    invoke-static {v2, v3}, Lru/rustore/sdk/reactive/single/SingleMapKt;->map(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    new-instance v2, Lru/rustore/sdk/pay/internal/j3;

    .line 51
    .line 52
    invoke-direct {v2, v0}, Lru/rustore/sdk/pay/internal/j3;-><init>(Lru/rustore/sdk/pay/internal/k3;)V

    .line 53
    .line 54
    .line 55
    invoke-static {v1, v2}, Lru/rustore/sdk/reactive/single/SingleMapKt;->map(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    invoke-static {v0}, Lru/rustore/sdk/pay/internal/ql;->a(Lru/rustore/sdk/reactive/single/Single;)Lru/rustore/sdk/core/tasks/Task;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    return-object v0
.end method

.method public final getPurchase(Lru/rustore/sdk/pay/model/PurchaseId;)Lru/rustore/sdk/core/tasks/Task;
    .locals 5

    .line 1
    const-string v0, "purchaseId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lru/rustore/sdk/pay/PurchaseInteractor;->В:Lru/rustore/sdk/pay/internal/nf;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/nf;->a:Lru/rustore/sdk/pay/internal/v7;

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/v7;->a:Lru/rustore/sdk/pay/internal/dj;

    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/dj;->a:Lru/rustore/sdk/pay/internal/hi;

    .line 22
    .line 23
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    .line 25
    .line 26
    iget-object v2, v1, Lru/rustore/sdk/pay/internal/hi;->a:Lru/rustore/sdk/pay/internal/ti;

    .line 27
    .line 28
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    .line 30
    .line 31
    sget-object v3, Lru/rustore/sdk/reactive/single/Single;->Companion:Lru/rustore/sdk/reactive/single/Single$Companion;

    .line 32
    .line 33
    new-instance v4, Lru/rustore/sdk/pay/internal/ni;

    .line 34
    .line 35
    invoke-direct {v4, p1}, Lru/rustore/sdk/pay/internal/ni;-><init>(Lru/rustore/sdk/pay/model/PurchaseId;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v3, v4}, Lru/rustore/sdk/reactive/single/Single$Companion;->from(Lkotlin/jvm/functions/Function0;)Lru/rustore/sdk/reactive/single/Single;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    sget-object v3, Lru/rustore/sdk/reactive/core/Dispatchers;->INSTANCE:Lru/rustore/sdk/reactive/core/Dispatchers;

    .line 43
    .line 44
    invoke-virtual {v3}, Lru/rustore/sdk/reactive/core/Dispatchers;->getIo()Lru/rustore/sdk/reactive/core/Dispatcher;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    invoke-static {p1, v3}, Lru/rustore/sdk/reactive/single/SingleSubscribeOnKt;->subscribeOn(Lru/rustore/sdk/reactive/single/Single;Lru/rustore/sdk/reactive/core/Dispatcher;)Lru/rustore/sdk/reactive/single/Single;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    new-instance v3, Lru/rustore/sdk/pay/internal/qi;

    .line 53
    .line 54
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/ti;->a:Lru/rustore/sdk/pay/internal/h1;

    .line 55
    .line 56
    invoke-direct {v3, v2}, Lru/rustore/sdk/pay/internal/qi;-><init>(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    invoke-static {p1, v3}, Lru/rustore/sdk/reactive/single/SingleFlatMapKt;->flatMap(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    new-instance v2, Lru/rustore/sdk/pay/internal/ei;

    .line 64
    .line 65
    invoke-direct {v2, v1}, Lru/rustore/sdk/pay/internal/ei;-><init>(Lru/rustore/sdk/pay/internal/hi;)V

    .line 66
    .line 67
    .line 68
    invoke-static {p1, v2}, Lru/rustore/sdk/reactive/single/SingleMapKt;->map(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    new-instance v1, Lru/rustore/sdk/pay/internal/bj;

    .line 73
    .line 74
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/dj;->b:Lru/rustore/sdk/pay/internal/yi;

    .line 75
    .line 76
    invoke-direct {v1, v0}, Lru/rustore/sdk/pay/internal/bj;-><init>(Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    invoke-static {p1, v1}, Lru/rustore/sdk/reactive/single/SingleMapKt;->map(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    invoke-static {p1}, Lru/rustore/sdk/pay/internal/ql;->a(Lru/rustore/sdk/reactive/single/Single;)Lru/rustore/sdk/core/tasks/Task;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    return-object p1
.end method

.method public final getPurchaseAvailability()Lru/rustore/sdk/core/tasks/Task;
    .locals 2

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/PurchaseInteractor;->В:Lru/rustore/sdk/pay/internal/nf;

    .line 2
    .line 3
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/nf;->e:Lru/rustore/sdk/pay/internal/q8;

    .line 4
    .line 5
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/q8;->a:Lru/rustore/sdk/pay/internal/kp;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    new-instance v1, Lru/rustore/sdk/pay/internal/sp;

    .line 11
    .line 12
    invoke-direct {v1, v0}, Lru/rustore/sdk/pay/internal/sp;-><init>(Lru/rustore/sdk/pay/internal/kp;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, v1}, Lru/rustore/sdk/pay/internal/kp;->a(Lkotlin/jvm/functions/Function0;)Lru/rustore/sdk/reactive/single/Single;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    sget-object v1, Lru/rustore/sdk/pay/internal/o8;->a:Lru/rustore/sdk/pay/internal/o8;

    .line 20
    .line 21
    invoke-static {v0, v1}, Lru/rustore/sdk/reactive/single/SingleMapKt;->map(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    sget-object v1, Lru/rustore/sdk/pay/internal/p8;->a:Lru/rustore/sdk/pay/internal/p8;

    .line 26
    .line 27
    invoke-static {v0, v1}, Lru/rustore/sdk/reactive/single/SingleOnErrorReturnKt;->onErrorReturn(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-static {v0}, Lru/rustore/sdk/pay/internal/ql;->a(Lru/rustore/sdk/reactive/single/Single;)Lru/rustore/sdk/core/tasks/Task;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    return-object v0
.end method

.method public final getPurchases(Lru/rustore/sdk/pay/model/ProductType;Lru/rustore/sdk/pay/model/PurchaseStatus;Lru/rustore/sdk/pay/model/AcknowledgementState;)Lru/rustore/sdk/core/tasks/Task;
    .locals 5

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/PurchaseInteractor;->В:Lru/rustore/sdk/pay/internal/nf;

    .line 2
    .line 3
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/nf;->b:Lru/rustore/sdk/pay/internal/dj;

    .line 4
    .line 5
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/dj;->a:Lru/rustore/sdk/pay/internal/hi;

    .line 6
    .line 7
    iget-object v2, v1, Lru/rustore/sdk/pay/internal/hi;->a:Lru/rustore/sdk/pay/internal/ti;

    .line 8
    .line 9
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    sget-object v3, Lru/rustore/sdk/reactive/single/Single;->Companion:Lru/rustore/sdk/reactive/single/Single$Companion;

    .line 13
    .line 14
    new-instance v4, Lru/rustore/sdk/pay/internal/oi;

    .line 15
    .line 16
    invoke-direct {v4, p1, p2, p3}, Lru/rustore/sdk/pay/internal/oi;-><init>(Lru/rustore/sdk/pay/model/ProductType;Lru/rustore/sdk/pay/model/PurchaseStatus;Lru/rustore/sdk/pay/model/AcknowledgementState;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v3, v4}, Lru/rustore/sdk/reactive/single/Single$Companion;->from(Lkotlin/jvm/functions/Function0;)Lru/rustore/sdk/reactive/single/Single;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    sget-object p2, Lru/rustore/sdk/reactive/core/Dispatchers;->INSTANCE:Lru/rustore/sdk/reactive/core/Dispatchers;

    .line 24
    .line 25
    invoke-virtual {p2}, Lru/rustore/sdk/reactive/core/Dispatchers;->getIo()Lru/rustore/sdk/reactive/core/Dispatcher;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    invoke-static {p1, p2}, Lru/rustore/sdk/reactive/single/SingleSubscribeOnKt;->subscribeOn(Lru/rustore/sdk/reactive/single/Single;Lru/rustore/sdk/reactive/core/Dispatcher;)Lru/rustore/sdk/reactive/single/Single;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    new-instance p2, Lru/rustore/sdk/pay/internal/ri;

    .line 34
    .line 35
    iget-object p3, v2, Lru/rustore/sdk/pay/internal/ti;->a:Lru/rustore/sdk/pay/internal/h1;

    .line 36
    .line 37
    invoke-direct {p2, p3}, Lru/rustore/sdk/pay/internal/ri;-><init>(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    invoke-static {p1, p2}, Lru/rustore/sdk/reactive/single/SingleFlatMapKt;->flatMap(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    new-instance p2, Lru/rustore/sdk/pay/internal/fi;

    .line 45
    .line 46
    invoke-direct {p2, v1}, Lru/rustore/sdk/pay/internal/fi;-><init>(Lru/rustore/sdk/pay/internal/hi;)V

    .line 47
    .line 48
    .line 49
    invoke-static {p1, p2}, Lru/rustore/sdk/reactive/single/SingleMapKt;->map(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    new-instance p2, Lru/rustore/sdk/pay/internal/cj;

    .line 54
    .line 55
    invoke-direct {p2, v0}, Lru/rustore/sdk/pay/internal/cj;-><init>(Lru/rustore/sdk/pay/internal/dj;)V

    .line 56
    .line 57
    .line 58
    invoke-static {p1, p2}, Lru/rustore/sdk/reactive/single/SingleMapKt;->map(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    invoke-static {p1}, Lru/rustore/sdk/pay/internal/ql;->a(Lru/rustore/sdk/reactive/single/Single;)Lru/rustore/sdk/core/tasks/Task;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    return-object p1
.end method

.method public final purchase(Lru/rustore/sdk/pay/model/ProductPurchaseParams;Lru/rustore/sdk/pay/model/PreferredPurchaseType;Lru/rustore/sdk/pay/model/SdkTheme;Lru/rustore/sdk/pay/callback/PurchaseEventListener;)Lru/rustore/sdk/core/tasks/Task;
    .locals 3

    .line 1
    const-string v0, "params"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "preferredPurchaseType"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "sdkTheme"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lru/rustore/sdk/pay/PurchaseInteractor;->В:Lru/rustore/sdk/pay/internal/nf;

    .line 17
    .line 18
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/nf;->q:Lru/rustore/sdk/pay/internal/x1;

    .line 19
    .line 20
    invoke-virtual {v1}, Lru/rustore/sdk/pay/internal/x1;->a()Lru/rustore/sdk/pay/model/Url;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    iget-object v2, v0, Lru/rustore/sdk/pay/internal/nf;->r:Lru/rustore/sdk/pay/internal/ut;

    .line 25
    .line 26
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1}, Lru/rustore/sdk/pay/model/Url;->getValue()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-static {v1}, Lkotlin/text/StringsKt;->r(Ljava/lang/String;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    sget-object v2, Lru/rustore/sdk/pay/internal/ut;->a:Lkotlin/text/Regex;

    .line 38
    .line 39
    invoke-virtual {v2, v1}, Lkotlin/text/Regex;->matches(Ljava/lang/String;)Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-nez v1, :cond_0

    .line 44
    .line 45
    sget-object p1, Lru/rustore/sdk/core/tasks/Task;->Companion:Lru/rustore/sdk/core/tasks/Task$Companion;

    .line 46
    .line 47
    sget-object p2, Lru/rustore/sdk/pay/internal/of;->a:Lru/rustore/sdk/pay/internal/of;

    .line 48
    .line 49
    invoke-virtual {p1, p2}, Lru/rustore/sdk/core/tasks/Task$Companion;->create(Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/core/tasks/Task;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    return-object p1

    .line 54
    :cond_0
    sget-object v1, Lru/rustore/sdk/pay/internal/nf$a;->a:[I

    .line 55
    .line 56
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 57
    .line 58
    .line 59
    move-result p2

    .line 60
    aget p2, v1, p2

    .line 61
    .line 62
    const/4 v1, 0x1

    .line 63
    if-eq p2, v1, :cond_2

    .line 64
    .line 65
    const/4 v1, 0x2

    .line 66
    if-ne p2, v1, :cond_1

    .line 67
    .line 68
    sget-object p2, Lru/rustore/sdk/pay/internal/p$a$b;->a:Lru/rustore/sdk/pay/internal/p$a$b;

    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_1
    new-instance p1, Lׅ/zm;

    .line 72
    .line 73
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 74
    .line 75
    .line 76
    throw p1

    .line 77
    :cond_2
    sget-object p2, Lru/rustore/sdk/pay/internal/p$a$a;->a:Lru/rustore/sdk/pay/internal/p$a$a;

    .line 78
    .line 79
    :goto_0
    invoke-virtual {v0, p1, p2, p3, p4}, Lru/rustore/sdk/pay/internal/nf;->a(Lru/rustore/sdk/pay/model/ProductPurchaseParams;Lru/rustore/sdk/pay/internal/p;Lru/rustore/sdk/pay/model/SdkTheme;Lru/rustore/sdk/pay/callback/PurchaseEventListener;)Lru/rustore/sdk/core/tasks/Task;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    return-object p1
.end method

.method public final purchaseTwoStep(Lru/rustore/sdk/pay/model/ProductPurchaseParams;Lru/rustore/sdk/pay/model/SdkTheme;Lru/rustore/sdk/pay/callback/PurchaseEventListener;)Lru/rustore/sdk/core/tasks/Task;
    .locals 3

    .line 1
    const-string v0, "params"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "sdkTheme"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lru/rustore/sdk/pay/PurchaseInteractor;->В:Lru/rustore/sdk/pay/internal/nf;

    .line 12
    .line 13
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/nf;->q:Lru/rustore/sdk/pay/internal/x1;

    .line 14
    .line 15
    invoke-virtual {v1}, Lru/rustore/sdk/pay/internal/x1;->a()Lru/rustore/sdk/pay/model/Url;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    iget-object v2, v0, Lru/rustore/sdk/pay/internal/nf;->r:Lru/rustore/sdk/pay/internal/ut;

    .line 20
    .line 21
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v1}, Lru/rustore/sdk/pay/model/Url;->getValue()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-static {v1}, Lkotlin/text/StringsKt;->r(Ljava/lang/String;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    sget-object v2, Lru/rustore/sdk/pay/internal/ut;->a:Lkotlin/text/Regex;

    .line 33
    .line 34
    invoke-virtual {v2, v1}, Lkotlin/text/Regex;->matches(Ljava/lang/String;)Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-nez v1, :cond_0

    .line 39
    .line 40
    sget-object p1, Lru/rustore/sdk/core/tasks/Task;->Companion:Lru/rustore/sdk/core/tasks/Task$Companion;

    .line 41
    .line 42
    sget-object p2, Lru/rustore/sdk/pay/internal/of;->a:Lru/rustore/sdk/pay/internal/of;

    .line 43
    .line 44
    invoke-virtual {p1, p2}, Lru/rustore/sdk/core/tasks/Task$Companion;->create(Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/core/tasks/Task;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    return-object p1

    .line 49
    :cond_0
    sget-object v1, Lru/rustore/sdk/pay/internal/o;->a:Lru/rustore/sdk/pay/internal/o;

    .line 50
    .line 51
    invoke-virtual {v0, p1, v1, p2, p3}, Lru/rustore/sdk/pay/internal/nf;->a(Lru/rustore/sdk/pay/model/ProductPurchaseParams;Lru/rustore/sdk/pay/internal/p;Lru/rustore/sdk/pay/model/SdkTheme;Lru/rustore/sdk/pay/callback/PurchaseEventListener;)Lru/rustore/sdk/core/tasks/Task;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    return-object p1
.end method

.method public final updateAcknowledgementState(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/AcknowledgementState;Lru/rustore/sdk/pay/model/DeveloperPayload;)Lru/rustore/sdk/core/tasks/Task;
    .locals 5

    .line 1
    const-string v0, "purchaseId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "state"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lru/rustore/sdk/pay/PurchaseInteractor;->В:Lru/rustore/sdk/pay/internal/nf;

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/nf;->c:Lru/rustore/sdk/pay/internal/b;

    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/b;->a:Lru/rustore/sdk/pay/internal/d;

    .line 22
    .line 23
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    .line 25
    .line 26
    iget-object v2, v1, Lru/rustore/sdk/pay/internal/d;->a:Lru/rustore/sdk/pay/internal/g;

    .line 27
    .line 28
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    .line 30
    .line 31
    sget-object v3, Lru/rustore/sdk/reactive/single/Single;->Companion:Lru/rustore/sdk/reactive/single/Single$Companion;

    .line 32
    .line 33
    new-instance v4, Lru/rustore/sdk/pay/internal/e;

    .line 34
    .line 35
    invoke-direct {v4, p1, v2, p2, p3}, Lru/rustore/sdk/pay/internal/e;-><init>(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/internal/g;Lru/rustore/sdk/pay/model/AcknowledgementState;Lru/rustore/sdk/pay/model/DeveloperPayload;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v3, v4}, Lru/rustore/sdk/reactive/single/Single$Companion;->from(Lkotlin/jvm/functions/Function0;)Lru/rustore/sdk/reactive/single/Single;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    sget-object p2, Lru/rustore/sdk/reactive/core/Dispatchers;->INSTANCE:Lru/rustore/sdk/reactive/core/Dispatchers;

    .line 43
    .line 44
    invoke-virtual {p2}, Lru/rustore/sdk/reactive/core/Dispatchers;->getIo()Lru/rustore/sdk/reactive/core/Dispatcher;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    invoke-static {p1, p2}, Lru/rustore/sdk/reactive/single/SingleSubscribeOnKt;->subscribeOn(Lru/rustore/sdk/reactive/single/Single;Lru/rustore/sdk/reactive/core/Dispatcher;)Lru/rustore/sdk/reactive/single/Single;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    new-instance p2, Lru/rustore/sdk/pay/internal/f;

    .line 53
    .line 54
    iget-object p3, v2, Lru/rustore/sdk/pay/internal/g;->a:Lru/rustore/sdk/pay/internal/h1;

    .line 55
    .line 56
    invoke-direct {p2, p3}, Lru/rustore/sdk/pay/internal/f;-><init>(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    invoke-static {p1, p2}, Lru/rustore/sdk/reactive/single/SingleFlatMapKt;->flatMap(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    new-instance p2, Lru/rustore/sdk/pay/internal/c;

    .line 64
    .line 65
    invoke-direct {p2, v1}, Lru/rustore/sdk/pay/internal/c;-><init>(Lru/rustore/sdk/pay/internal/d;)V

    .line 66
    .line 67
    .line 68
    invoke-static {p1, p2}, Lru/rustore/sdk/reactive/single/SingleMapKt;->map(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    new-instance p2, Lru/rustore/sdk/pay/internal/a;

    .line 73
    .line 74
    iget-object p3, v0, Lru/rustore/sdk/pay/internal/b;->b:Lru/rustore/sdk/pay/internal/h;

    .line 75
    .line 76
    invoke-direct {p2, p3}, Lru/rustore/sdk/pay/internal/a;-><init>(Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    invoke-static {p1, p2}, Lru/rustore/sdk/reactive/single/SingleMapKt;->map(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    invoke-static {p1}, Lru/rustore/sdk/pay/internal/ql;->a(Lru/rustore/sdk/reactive/single/Single;)Lru/rustore/sdk/core/tasks/Task;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    return-object p1
.end method
