.class public final Lru/rustore/sdk/pay/model/BillingSubscription;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lru/rustore/sdk/pay/model/Purchase;


# instance fields
.field private final amountLabel:Lru/rustore/sdk/pay/model/AmountLabel;

.field private final currency:Lru/rustore/sdk/pay/model/Currency;

.field private final description:Lru/rustore/sdk/pay/model/Description;

.field private final developerPayload:Lru/rustore/sdk/pay/model/DeveloperPayload;

.field private final expirationDate:Ljava/util/Date;

.field private final gracePeriodEnabled:Z

.field private final invoiceId:Lru/rustore/sdk/pay/model/InvoiceId;

.field private final orderId:Lru/rustore/sdk/pay/model/OrderId;

.field private final price:Lru/rustore/sdk/pay/model/Price;

.field private final productId:Lru/rustore/sdk/pay/model/ProductId;

.field private final purchaseId:Lru/rustore/sdk/pay/model/PurchaseId;

.field private final purchaseTime:Ljava/util/Date;

.field private final purchaseType:Lru/rustore/sdk/pay/model/PurchaseType;

.field private final sandbox:Z

.field private final status:Lru/rustore/sdk/pay/model/SubscriptionPurchaseStatus;

.field private final subscriptionToken:Lru/rustore/sdk/pay/model/SubscriptionToken;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/OrderId;Lru/rustore/sdk/pay/model/PurchaseType;Lru/rustore/sdk/pay/model/SubscriptionPurchaseStatus;Lru/rustore/sdk/pay/model/Description;Ljava/util/Date;Lru/rustore/sdk/pay/model/Price;Lru/rustore/sdk/pay/model/AmountLabel;Lru/rustore/sdk/pay/model/Currency;Lru/rustore/sdk/pay/model/DeveloperPayload;ZLru/rustore/sdk/pay/model/ProductId;Ljava/util/Date;ZLru/rustore/sdk/pay/model/SubscriptionToken;)V
    .locals 7

    .line 1
    move-object v0, p8

    .line 2
    move-object/from16 v1, p9

    .line 3
    .line 4
    move-object/from16 v2, p10

    .line 5
    .line 6
    move-object/from16 v3, p13

    .line 7
    .line 8
    move-object/from16 v4, p14

    .line 9
    .line 10
    move-object/from16 v5, p16

    .line 11
    .line 12
    const-string v6, "purchaseId"

    .line 13
    .line 14
    invoke-static {p1, v6}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const-string v6, "invoiceId"

    .line 18
    .line 19
    invoke-static {p2, v6}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const-string v6, "purchaseType"

    .line 23
    .line 24
    invoke-static {p4, v6}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    const-string v6, "status"

    .line 28
    .line 29
    invoke-static {p5, v6}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    const-string v6, "description"

    .line 33
    .line 34
    invoke-static {p6, v6}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    const-string v6, "price"

    .line 38
    .line 39
    invoke-static {p8, v6}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    const-string v6, "amountLabel"

    .line 43
    .line 44
    invoke-static {v1, v6}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    const-string v6, "currency"

    .line 48
    .line 49
    invoke-static {v2, v6}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    const-string v6, "productId"

    .line 53
    .line 54
    invoke-static {v3, v6}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    const-string v6, "expirationDate"

    .line 58
    .line 59
    invoke-static {v4, v6}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    const-string v6, "subscriptionToken"

    .line 63
    .line 64
    invoke-static {v5, v6}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 68
    .line 69
    .line 70
    iput-object p1, p0, Lru/rustore/sdk/pay/model/BillingSubscription;->purchaseId:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 71
    .line 72
    iput-object p2, p0, Lru/rustore/sdk/pay/model/BillingSubscription;->invoiceId:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 73
    .line 74
    iput-object p3, p0, Lru/rustore/sdk/pay/model/BillingSubscription;->orderId:Lru/rustore/sdk/pay/model/OrderId;

    .line 75
    .line 76
    iput-object p4, p0, Lru/rustore/sdk/pay/model/BillingSubscription;->purchaseType:Lru/rustore/sdk/pay/model/PurchaseType;

    .line 77
    .line 78
    iput-object p5, p0, Lru/rustore/sdk/pay/model/BillingSubscription;->status:Lru/rustore/sdk/pay/model/SubscriptionPurchaseStatus;

    .line 79
    .line 80
    iput-object p6, p0, Lru/rustore/sdk/pay/model/BillingSubscription;->description:Lru/rustore/sdk/pay/model/Description;

    .line 81
    .line 82
    move-object p1, p7

    .line 83
    iput-object p1, p0, Lru/rustore/sdk/pay/model/BillingSubscription;->purchaseTime:Ljava/util/Date;

    .line 84
    .line 85
    iput-object v0, p0, Lru/rustore/sdk/pay/model/BillingSubscription;->price:Lru/rustore/sdk/pay/model/Price;

    .line 86
    .line 87
    iput-object v1, p0, Lru/rustore/sdk/pay/model/BillingSubscription;->amountLabel:Lru/rustore/sdk/pay/model/AmountLabel;

    .line 88
    .line 89
    iput-object v2, p0, Lru/rustore/sdk/pay/model/BillingSubscription;->currency:Lru/rustore/sdk/pay/model/Currency;

    .line 90
    .line 91
    move-object/from16 p1, p11

    .line 92
    .line 93
    iput-object p1, p0, Lru/rustore/sdk/pay/model/BillingSubscription;->developerPayload:Lru/rustore/sdk/pay/model/DeveloperPayload;

    .line 94
    .line 95
    move/from16 p1, p12

    .line 96
    .line 97
    iput-boolean p1, p0, Lru/rustore/sdk/pay/model/BillingSubscription;->sandbox:Z

    .line 98
    .line 99
    iput-object v3, p0, Lru/rustore/sdk/pay/model/BillingSubscription;->productId:Lru/rustore/sdk/pay/model/ProductId;

    .line 100
    .line 101
    iput-object v4, p0, Lru/rustore/sdk/pay/model/BillingSubscription;->expirationDate:Ljava/util/Date;

    .line 102
    .line 103
    move/from16 p1, p15

    .line 104
    .line 105
    iput-boolean p1, p0, Lru/rustore/sdk/pay/model/BillingSubscription;->gracePeriodEnabled:Z

    .line 106
    .line 107
    iput-object v5, p0, Lru/rustore/sdk/pay/model/BillingSubscription;->subscriptionToken:Lru/rustore/sdk/pay/model/SubscriptionToken;

    .line 108
    .line 109
    return-void
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 6

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lru/rustore/sdk/pay/model/BillingSubscription;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    return v2

    .line 11
    :cond_1
    invoke-virtual {p0}, Lru/rustore/sdk/pay/model/BillingSubscription;->getPurchaseId()Lru/rustore/sdk/pay/model/PurchaseId;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    check-cast p1, Lru/rustore/sdk/pay/model/BillingSubscription;

    .line 16
    .line 17
    invoke-virtual {p1}, Lru/rustore/sdk/pay/model/BillingSubscription;->getPurchaseId()Lru/rustore/sdk/pay/model/PurchaseId;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-nez v1, :cond_2

    .line 26
    .line 27
    return v2

    .line 28
    :cond_2
    invoke-virtual {p0}, Lru/rustore/sdk/pay/model/BillingSubscription;->getInvoiceId()Lru/rustore/sdk/pay/model/InvoiceId;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-virtual {p1}, Lru/rustore/sdk/pay/model/BillingSubscription;->getInvoiceId()Lru/rustore/sdk/pay/model/InvoiceId;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    if-nez v1, :cond_3

    .line 41
    .line 42
    return v2

    .line 43
    :cond_3
    invoke-virtual {p0}, Lru/rustore/sdk/pay/model/BillingSubscription;->getOrderId()Lru/rustore/sdk/pay/model/OrderId;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    invoke-virtual {p1}, Lru/rustore/sdk/pay/model/BillingSubscription;->getOrderId()Lru/rustore/sdk/pay/model/OrderId;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    if-nez v1, :cond_4

    .line 56
    .line 57
    return v2

    .line 58
    :cond_4
    invoke-virtual {p0}, Lru/rustore/sdk/pay/model/BillingSubscription;->getPurchaseType()Lru/rustore/sdk/pay/model/PurchaseType;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    invoke-virtual {p1}, Lru/rustore/sdk/pay/model/BillingSubscription;->getPurchaseType()Lru/rustore/sdk/pay/model/PurchaseType;

    .line 63
    .line 64
    .line 65
    move-result-object v3

    .line 66
    if-eq v1, v3, :cond_5

    .line 67
    .line 68
    return v2

    .line 69
    :cond_5
    invoke-virtual {p0}, Lru/rustore/sdk/pay/model/BillingSubscription;->getStatus()Lru/rustore/sdk/pay/model/SubscriptionPurchaseStatus;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    invoke-virtual {p1}, Lru/rustore/sdk/pay/model/BillingSubscription;->getStatus()Lru/rustore/sdk/pay/model/SubscriptionPurchaseStatus;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    if-eq v1, v3, :cond_6

    .line 78
    .line 79
    return v2

    .line 80
    :cond_6
    invoke-virtual {p0}, Lru/rustore/sdk/pay/model/BillingSubscription;->getDescription()Lru/rustore/sdk/pay/model/Description;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    invoke-virtual {p1}, Lru/rustore/sdk/pay/model/BillingSubscription;->getDescription()Lru/rustore/sdk/pay/model/Description;

    .line 85
    .line 86
    .line 87
    move-result-object v3

    .line 88
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 89
    .line 90
    .line 91
    move-result v1

    .line 92
    if-nez v1, :cond_7

    .line 93
    .line 94
    return v2

    .line 95
    :cond_7
    invoke-virtual {p0}, Lru/rustore/sdk/pay/model/BillingSubscription;->getPurchaseTime()Ljava/util/Date;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    const/4 v3, 0x0

    .line 100
    if-eqz v1, :cond_8

    .line 101
    .line 102
    invoke-virtual {v1}, Ljava/util/Date;->getTime()J

    .line 103
    .line 104
    .line 105
    move-result-wide v4

    .line 106
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 107
    .line 108
    .line 109
    move-result-object v1

    .line 110
    goto :goto_0

    .line 111
    :cond_8
    move-object v1, v3

    .line 112
    :goto_0
    invoke-virtual {p1}, Lru/rustore/sdk/pay/model/BillingSubscription;->getPurchaseTime()Ljava/util/Date;

    .line 113
    .line 114
    .line 115
    move-result-object v4

    .line 116
    if-eqz v4, :cond_9

    .line 117
    .line 118
    invoke-virtual {v4}, Ljava/util/Date;->getTime()J

    .line 119
    .line 120
    .line 121
    move-result-wide v3

    .line 122
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 123
    .line 124
    .line 125
    move-result-object v3

    .line 126
    :cond_9
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 127
    .line 128
    .line 129
    move-result v1

    .line 130
    if-nez v1, :cond_a

    .line 131
    .line 132
    return v2

    .line 133
    :cond_a
    invoke-virtual {p0}, Lru/rustore/sdk/pay/model/BillingSubscription;->getPrice()Lru/rustore/sdk/pay/model/Price;

    .line 134
    .line 135
    .line 136
    move-result-object v1

    .line 137
    invoke-virtual {p1}, Lru/rustore/sdk/pay/model/BillingSubscription;->getPrice()Lru/rustore/sdk/pay/model/Price;

    .line 138
    .line 139
    .line 140
    move-result-object v3

    .line 141
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 142
    .line 143
    .line 144
    move-result v1

    .line 145
    if-nez v1, :cond_b

    .line 146
    .line 147
    return v2

    .line 148
    :cond_b
    invoke-virtual {p0}, Lru/rustore/sdk/pay/model/BillingSubscription;->getAmountLabel()Lru/rustore/sdk/pay/model/AmountLabel;

    .line 149
    .line 150
    .line 151
    move-result-object v1

    .line 152
    invoke-virtual {p1}, Lru/rustore/sdk/pay/model/BillingSubscription;->getAmountLabel()Lru/rustore/sdk/pay/model/AmountLabel;

    .line 153
    .line 154
    .line 155
    move-result-object v3

    .line 156
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 157
    .line 158
    .line 159
    move-result v1

    .line 160
    if-nez v1, :cond_c

    .line 161
    .line 162
    return v2

    .line 163
    :cond_c
    invoke-virtual {p0}, Lru/rustore/sdk/pay/model/BillingSubscription;->getCurrency()Lru/rustore/sdk/pay/model/Currency;

    .line 164
    .line 165
    .line 166
    move-result-object v1

    .line 167
    invoke-virtual {p1}, Lru/rustore/sdk/pay/model/BillingSubscription;->getCurrency()Lru/rustore/sdk/pay/model/Currency;

    .line 168
    .line 169
    .line 170
    move-result-object v3

    .line 171
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 172
    .line 173
    .line 174
    move-result v1

    .line 175
    if-nez v1, :cond_d

    .line 176
    .line 177
    return v2

    .line 178
    :cond_d
    invoke-virtual {p0}, Lru/rustore/sdk/pay/model/BillingSubscription;->getDeveloperPayload()Lru/rustore/sdk/pay/model/DeveloperPayload;

    .line 179
    .line 180
    .line 181
    move-result-object v1

    .line 182
    invoke-virtual {p1}, Lru/rustore/sdk/pay/model/BillingSubscription;->getDeveloperPayload()Lru/rustore/sdk/pay/model/DeveloperPayload;

    .line 183
    .line 184
    .line 185
    move-result-object v3

    .line 186
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 187
    .line 188
    .line 189
    move-result v1

    .line 190
    if-nez v1, :cond_e

    .line 191
    .line 192
    return v2

    .line 193
    :cond_e
    invoke-virtual {p0}, Lru/rustore/sdk/pay/model/BillingSubscription;->getSandbox()Z

    .line 194
    .line 195
    .line 196
    move-result v1

    .line 197
    invoke-virtual {p1}, Lru/rustore/sdk/pay/model/BillingSubscription;->getSandbox()Z

    .line 198
    .line 199
    .line 200
    move-result v3

    .line 201
    if-eq v1, v3, :cond_f

    .line 202
    .line 203
    return v2

    .line 204
    :cond_f
    iget-object v1, p0, Lru/rustore/sdk/pay/model/BillingSubscription;->productId:Lru/rustore/sdk/pay/model/ProductId;

    .line 205
    .line 206
    iget-object v3, p1, Lru/rustore/sdk/pay/model/BillingSubscription;->productId:Lru/rustore/sdk/pay/model/ProductId;

    .line 207
    .line 208
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 209
    .line 210
    .line 211
    move-result v1

    .line 212
    if-nez v1, :cond_10

    .line 213
    .line 214
    return v2

    .line 215
    :cond_10
    iget-object v1, p0, Lru/rustore/sdk/pay/model/BillingSubscription;->expirationDate:Ljava/util/Date;

    .line 216
    .line 217
    iget-object v3, p1, Lru/rustore/sdk/pay/model/BillingSubscription;->expirationDate:Ljava/util/Date;

    .line 218
    .line 219
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 220
    .line 221
    .line 222
    move-result v1

    .line 223
    if-nez v1, :cond_11

    .line 224
    .line 225
    return v2

    .line 226
    :cond_11
    iget-boolean v1, p0, Lru/rustore/sdk/pay/model/BillingSubscription;->gracePeriodEnabled:Z

    .line 227
    .line 228
    iget-boolean v3, p1, Lru/rustore/sdk/pay/model/BillingSubscription;->gracePeriodEnabled:Z

    .line 229
    .line 230
    if-eq v1, v3, :cond_12

    .line 231
    .line 232
    return v2

    .line 233
    :cond_12
    iget-object v1, p0, Lru/rustore/sdk/pay/model/BillingSubscription;->subscriptionToken:Lru/rustore/sdk/pay/model/SubscriptionToken;

    .line 234
    .line 235
    iget-object p1, p1, Lru/rustore/sdk/pay/model/BillingSubscription;->subscriptionToken:Lru/rustore/sdk/pay/model/SubscriptionToken;

    .line 236
    .line 237
    invoke-static {v1, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 238
    .line 239
    .line 240
    move-result p1

    .line 241
    if-nez p1, :cond_13

    .line 242
    .line 243
    return v2

    .line 244
    :cond_13
    return v0
.end method

.method public getAmountLabel()Lru/rustore/sdk/pay/model/AmountLabel;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/model/BillingSubscription;->amountLabel:Lru/rustore/sdk/pay/model/AmountLabel;

    .line 2
    .line 3
    return-object v0
.end method

.method public getCurrency()Lru/rustore/sdk/pay/model/Currency;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/model/BillingSubscription;->currency:Lru/rustore/sdk/pay/model/Currency;

    .line 2
    .line 3
    return-object v0
.end method

.method public getDescription()Lru/rustore/sdk/pay/model/Description;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/model/BillingSubscription;->description:Lru/rustore/sdk/pay/model/Description;

    .line 2
    .line 3
    return-object v0
.end method

.method public getDeveloperPayload()Lru/rustore/sdk/pay/model/DeveloperPayload;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/model/BillingSubscription;->developerPayload:Lru/rustore/sdk/pay/model/DeveloperPayload;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getExpirationDate()Ljava/util/Date;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/model/BillingSubscription;->expirationDate:Ljava/util/Date;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getGracePeriodEnabled()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lru/rustore/sdk/pay/model/BillingSubscription;->gracePeriodEnabled:Z

    .line 2
    .line 3
    return v0
.end method

.method public getInvoiceId()Lru/rustore/sdk/pay/model/InvoiceId;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/model/BillingSubscription;->invoiceId:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 2
    .line 3
    return-object v0
.end method

.method public getOrderId()Lru/rustore/sdk/pay/model/OrderId;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/model/BillingSubscription;->orderId:Lru/rustore/sdk/pay/model/OrderId;

    .line 2
    .line 3
    return-object v0
.end method

.method public getPrice()Lru/rustore/sdk/pay/model/Price;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/model/BillingSubscription;->price:Lru/rustore/sdk/pay/model/Price;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getProductId()Lru/rustore/sdk/pay/model/ProductId;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/model/BillingSubscription;->productId:Lru/rustore/sdk/pay/model/ProductId;

    .line 2
    .line 3
    return-object v0
.end method

.method public getPurchaseId()Lru/rustore/sdk/pay/model/PurchaseId;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/model/BillingSubscription;->purchaseId:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 2
    .line 3
    return-object v0
.end method

.method public getPurchaseTime()Ljava/util/Date;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/model/BillingSubscription;->purchaseTime:Ljava/util/Date;

    .line 2
    .line 3
    return-object v0
.end method

.method public getPurchaseType()Lru/rustore/sdk/pay/model/PurchaseType;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/model/BillingSubscription;->purchaseType:Lru/rustore/sdk/pay/model/PurchaseType;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSandbox()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lru/rustore/sdk/pay/model/BillingSubscription;->sandbox:Z

    .line 2
    .line 3
    return v0
.end method

.method public bridge synthetic getStatus()Lru/rustore/sdk/pay/model/PurchaseStatus;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lru/rustore/sdk/pay/model/BillingSubscription;->getStatus()Lru/rustore/sdk/pay/model/SubscriptionPurchaseStatus;

    move-result-object v0

    return-object v0
.end method

.method public getStatus()Lru/rustore/sdk/pay/model/SubscriptionPurchaseStatus;
    .locals 1

    .line 2
    iget-object v0, p0, Lru/rustore/sdk/pay/model/BillingSubscription;->status:Lru/rustore/sdk/pay/model/SubscriptionPurchaseStatus;

    return-object v0
.end method

.method public final getSubscriptionToken()Lru/rustore/sdk/pay/model/SubscriptionToken;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/model/BillingSubscription;->subscriptionToken:Lru/rustore/sdk/pay/model/SubscriptionToken;

    .line 2
    .line 3
    return-object v0
.end method

.method public hashCode()I
    .locals 4

    .line 1
    invoke-virtual {p0}, Lru/rustore/sdk/pay/model/BillingSubscription;->getPurchaseId()Lru/rustore/sdk/pay/model/PurchaseId;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lru/rustore/sdk/pay/model/PurchaseId;->hashCode()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/16 v1, 0x1f

    .line 10
    .line 11
    mul-int/lit8 v0, v0, 0x1f

    .line 12
    .line 13
    invoke-virtual {p0}, Lru/rustore/sdk/pay/model/BillingSubscription;->getInvoiceId()Lru/rustore/sdk/pay/model/InvoiceId;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v2}, Lru/rustore/sdk/pay/model/InvoiceId;->hashCode()I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    add-int/2addr v2, v0

    .line 22
    mul-int/lit8 v2, v2, 0x1f

    .line 23
    .line 24
    invoke-virtual {p0}, Lru/rustore/sdk/pay/model/BillingSubscription;->getOrderId()Lru/rustore/sdk/pay/model/OrderId;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    const/4 v3, 0x0

    .line 29
    if-eqz v0, :cond_0

    .line 30
    .line 31
    invoke-virtual {v0}, Lru/rustore/sdk/pay/model/OrderId;->hashCode()I

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const/4 v0, 0x0

    .line 37
    :goto_0
    add-int/2addr v2, v0

    .line 38
    mul-int/lit8 v2, v2, 0x1f

    .line 39
    .line 40
    invoke-virtual {p0}, Lru/rustore/sdk/pay/model/BillingSubscription;->getPurchaseType()Lru/rustore/sdk/pay/model/PurchaseType;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    add-int/2addr v0, v2

    .line 49
    mul-int/lit8 v0, v0, 0x1f

    .line 50
    .line 51
    invoke-virtual {p0}, Lru/rustore/sdk/pay/model/BillingSubscription;->getDescription()Lru/rustore/sdk/pay/model/Description;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    invoke-virtual {v2}, Lru/rustore/sdk/pay/model/Description;->hashCode()I

    .line 56
    .line 57
    .line 58
    move-result v2

    .line 59
    add-int/2addr v2, v0

    .line 60
    mul-int/lit8 v2, v2, 0x1f

    .line 61
    .line 62
    invoke-virtual {p0}, Lru/rustore/sdk/pay/model/BillingSubscription;->getPurchaseTime()Ljava/util/Date;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    if-eqz v0, :cond_1

    .line 67
    .line 68
    invoke-virtual {v0}, Ljava/util/Date;->hashCode()I

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    goto :goto_1

    .line 73
    :cond_1
    const/4 v0, 0x0

    .line 74
    :goto_1
    add-int/2addr v2, v0

    .line 75
    mul-int/lit8 v2, v2, 0x1f

    .line 76
    .line 77
    invoke-virtual {p0}, Lru/rustore/sdk/pay/model/BillingSubscription;->getPrice()Lru/rustore/sdk/pay/model/Price;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    invoke-virtual {v0}, Lru/rustore/sdk/pay/model/Price;->hashCode()I

    .line 82
    .line 83
    .line 84
    move-result v0

    .line 85
    add-int/2addr v0, v2

    .line 86
    mul-int/lit8 v0, v0, 0x1f

    .line 87
    .line 88
    invoke-virtual {p0}, Lru/rustore/sdk/pay/model/BillingSubscription;->getAmountLabel()Lru/rustore/sdk/pay/model/AmountLabel;

    .line 89
    .line 90
    .line 91
    move-result-object v2

    .line 92
    invoke-virtual {v2}, Lru/rustore/sdk/pay/model/AmountLabel;->hashCode()I

    .line 93
    .line 94
    .line 95
    move-result v2

    .line 96
    add-int/2addr v2, v0

    .line 97
    mul-int/lit8 v2, v2, 0x1f

    .line 98
    .line 99
    invoke-virtual {p0}, Lru/rustore/sdk/pay/model/BillingSubscription;->getCurrency()Lru/rustore/sdk/pay/model/Currency;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    invoke-virtual {v0}, Lru/rustore/sdk/pay/model/Currency;->hashCode()I

    .line 104
    .line 105
    .line 106
    move-result v0

    .line 107
    add-int/2addr v0, v2

    .line 108
    mul-int/lit8 v0, v0, 0x1f

    .line 109
    .line 110
    invoke-virtual {p0}, Lru/rustore/sdk/pay/model/BillingSubscription;->getStatus()Lru/rustore/sdk/pay/model/SubscriptionPurchaseStatus;

    .line 111
    .line 112
    .line 113
    move-result-object v2

    .line 114
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 115
    .line 116
    .line 117
    move-result v2

    .line 118
    add-int/2addr v2, v0

    .line 119
    mul-int/lit8 v2, v2, 0x1f

    .line 120
    .line 121
    invoke-virtual {p0}, Lru/rustore/sdk/pay/model/BillingSubscription;->getDeveloperPayload()Lru/rustore/sdk/pay/model/DeveloperPayload;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    if-eqz v0, :cond_2

    .line 126
    .line 127
    invoke-virtual {v0}, Lru/rustore/sdk/pay/model/DeveloperPayload;->hashCode()I

    .line 128
    .line 129
    .line 130
    move-result v3

    .line 131
    :cond_2
    add-int/2addr v2, v3

    .line 132
    mul-int/lit8 v2, v2, 0x1f

    .line 133
    .line 134
    invoke-virtual {p0}, Lru/rustore/sdk/pay/model/BillingSubscription;->getSandbox()Z

    .line 135
    .line 136
    .line 137
    move-result v0

    .line 138
    if-eqz v0, :cond_3

    .line 139
    .line 140
    const/16 v0, 0x4cf

    .line 141
    .line 142
    goto :goto_2

    .line 143
    :cond_3
    const/16 v0, 0x4d5

    .line 144
    .line 145
    :goto_2
    add-int/2addr v0, v2

    .line 146
    mul-int/lit8 v0, v0, 0x1f

    .line 147
    .line 148
    iget-object v2, p0, Lru/rustore/sdk/pay/model/BillingSubscription;->productId:Lru/rustore/sdk/pay/model/ProductId;

    .line 149
    .line 150
    invoke-virtual {v2}, Lru/rustore/sdk/pay/model/ProductId;->hashCode()I

    .line 151
    .line 152
    .line 153
    move-result v2

    .line 154
    add-int/2addr v2, v0

    .line 155
    mul-int/lit8 v2, v2, 0x1f

    .line 156
    .line 157
    iget-object v0, p0, Lru/rustore/sdk/pay/model/BillingSubscription;->expirationDate:Ljava/util/Date;

    .line 158
    .line 159
    invoke-virtual {v0}, Ljava/util/Date;->hashCode()I

    .line 160
    .line 161
    .line 162
    move-result v0

    .line 163
    add-int/2addr v0, v2

    .line 164
    mul-int/lit8 v0, v0, 0x1f

    .line 165
    .line 166
    iget-boolean v2, p0, Lru/rustore/sdk/pay/model/BillingSubscription;->gracePeriodEnabled:Z

    .line 167
    .line 168
    invoke-static {v2, v0, v1}, Lru/rustore/sdk/pay/internal/ip;->a(ZII)I

    .line 169
    .line 170
    .line 171
    move-result v0

    .line 172
    iget-object v1, p0, Lru/rustore/sdk/pay/model/BillingSubscription;->subscriptionToken:Lru/rustore/sdk/pay/model/SubscriptionToken;

    .line 173
    .line 174
    invoke-virtual {v1}, Lru/rustore/sdk/pay/model/SubscriptionToken;->hashCode()I

    .line 175
    .line 176
    .line 177
    move-result v1

    .line 178
    add-int/2addr v1, v0

    .line 179
    return v1
.end method

.method public toString()Ljava/lang/String;
    .locals 5

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "BillingSubscription("

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Ljava/lang/StringBuilder;

    .line 9
    .line 10
    const-string v2, "purchaseId="

    .line 11
    .line 12
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0}, Lru/rustore/sdk/pay/model/BillingSubscription;->getPurchaseId()Lru/rustore/sdk/pay/model/PurchaseId;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    const-string v2, ", "

    .line 23
    .line 24
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    new-instance v1, Ljava/lang/StringBuilder;

    .line 35
    .line 36
    const-string v3, "invoiceId="

    .line 37
    .line 38
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0}, Lru/rustore/sdk/pay/model/BillingSubscription;->getInvoiceId()Lru/rustore/sdk/pay/model/InvoiceId;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    new-instance v1, Ljava/lang/StringBuilder;

    .line 59
    .line 60
    const-string v3, "orderId="

    .line 61
    .line 62
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p0}, Lru/rustore/sdk/pay/model/BillingSubscription;->getOrderId()Lru/rustore/sdk/pay/model/OrderId;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    new-instance v1, Ljava/lang/StringBuilder;

    .line 83
    .line 84
    const-string v3, "purchaseType="

    .line 85
    .line 86
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {p0}, Lru/rustore/sdk/pay/model/BillingSubscription;->getPurchaseType()Lru/rustore/sdk/pay/model/PurchaseType;

    .line 90
    .line 91
    .line 92
    move-result-object v3

    .line 93
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    new-instance v1, Ljava/lang/StringBuilder;

    .line 107
    .line 108
    const-string v3, "description="

    .line 109
    .line 110
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    invoke-virtual {p0}, Lru/rustore/sdk/pay/model/BillingSubscription;->getDescription()Lru/rustore/sdk/pay/model/Description;

    .line 114
    .line 115
    .line 116
    move-result-object v3

    .line 117
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 121
    .line 122
    .line 123
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v1

    .line 127
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 128
    .line 129
    .line 130
    new-instance v1, Ljava/lang/StringBuilder;

    .line 131
    .line 132
    const-string v3, "purchaseTime="

    .line 133
    .line 134
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {p0}, Lru/rustore/sdk/pay/model/BillingSubscription;->getPurchaseTime()Ljava/util/Date;

    .line 138
    .line 139
    .line 140
    move-result-object v3

    .line 141
    if-eqz v3, :cond_0

    .line 142
    .line 143
    invoke-virtual {v3}, Ljava/util/Date;->getTime()J

    .line 144
    .line 145
    .line 146
    move-result-wide v3

    .line 147
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 148
    .line 149
    .line 150
    move-result-object v3

    .line 151
    goto :goto_0

    .line 152
    :cond_0
    const/4 v3, 0x0

    .line 153
    :goto_0
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 154
    .line 155
    .line 156
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 157
    .line 158
    .line 159
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v1

    .line 163
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 164
    .line 165
    .line 166
    new-instance v1, Ljava/lang/StringBuilder;

    .line 167
    .line 168
    const-string v3, "price="

    .line 169
    .line 170
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 171
    .line 172
    .line 173
    invoke-virtual {p0}, Lru/rustore/sdk/pay/model/BillingSubscription;->getPrice()Lru/rustore/sdk/pay/model/Price;

    .line 174
    .line 175
    .line 176
    move-result-object v3

    .line 177
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 178
    .line 179
    .line 180
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 181
    .line 182
    .line 183
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object v1

    .line 187
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 188
    .line 189
    .line 190
    new-instance v1, Ljava/lang/StringBuilder;

    .line 191
    .line 192
    const-string v3, "amountLabel="

    .line 193
    .line 194
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 195
    .line 196
    .line 197
    invoke-virtual {p0}, Lru/rustore/sdk/pay/model/BillingSubscription;->getAmountLabel()Lru/rustore/sdk/pay/model/AmountLabel;

    .line 198
    .line 199
    .line 200
    move-result-object v3

    .line 201
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 202
    .line 203
    .line 204
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 205
    .line 206
    .line 207
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    move-result-object v1

    .line 211
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 212
    .line 213
    .line 214
    new-instance v1, Ljava/lang/StringBuilder;

    .line 215
    .line 216
    const-string v3, "currency="

    .line 217
    .line 218
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 219
    .line 220
    .line 221
    invoke-virtual {p0}, Lru/rustore/sdk/pay/model/BillingSubscription;->getCurrency()Lru/rustore/sdk/pay/model/Currency;

    .line 222
    .line 223
    .line 224
    move-result-object v3

    .line 225
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 226
    .line 227
    .line 228
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 229
    .line 230
    .line 231
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 232
    .line 233
    .line 234
    move-result-object v1

    .line 235
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 236
    .line 237
    .line 238
    new-instance v1, Ljava/lang/StringBuilder;

    .line 239
    .line 240
    const-string v3, "status="

    .line 241
    .line 242
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 243
    .line 244
    .line 245
    invoke-virtual {p0}, Lru/rustore/sdk/pay/model/BillingSubscription;->getStatus()Lru/rustore/sdk/pay/model/SubscriptionPurchaseStatus;

    .line 246
    .line 247
    .line 248
    move-result-object v3

    .line 249
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 250
    .line 251
    .line 252
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 253
    .line 254
    .line 255
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 256
    .line 257
    .line 258
    move-result-object v1

    .line 259
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 260
    .line 261
    .line 262
    new-instance v1, Ljava/lang/StringBuilder;

    .line 263
    .line 264
    const-string v3, "developerPayload=\'"

    .line 265
    .line 266
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 267
    .line 268
    .line 269
    invoke-virtual {p0}, Lru/rustore/sdk/pay/model/BillingSubscription;->getDeveloperPayload()Lru/rustore/sdk/pay/model/DeveloperPayload;

    .line 270
    .line 271
    .line 272
    move-result-object v3

    .line 273
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 274
    .line 275
    .line 276
    const-string v3, "\', "

    .line 277
    .line 278
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 279
    .line 280
    .line 281
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 282
    .line 283
    .line 284
    move-result-object v1

    .line 285
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 286
    .line 287
    .line 288
    new-instance v1, Ljava/lang/StringBuilder;

    .line 289
    .line 290
    const-string v4, "sandbox="

    .line 291
    .line 292
    invoke-direct {v1, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 293
    .line 294
    .line 295
    invoke-virtual {p0}, Lru/rustore/sdk/pay/model/BillingSubscription;->getSandbox()Z

    .line 296
    .line 297
    .line 298
    move-result v4

    .line 299
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 300
    .line 301
    .line 302
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 303
    .line 304
    .line 305
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 306
    .line 307
    .line 308
    move-result-object v1

    .line 309
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 310
    .line 311
    .line 312
    new-instance v1, Ljava/lang/StringBuilder;

    .line 313
    .line 314
    const-string v4, "productId="

    .line 315
    .line 316
    invoke-direct {v1, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 317
    .line 318
    .line 319
    iget-object v4, p0, Lru/rustore/sdk/pay/model/BillingSubscription;->productId:Lru/rustore/sdk/pay/model/ProductId;

    .line 320
    .line 321
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 322
    .line 323
    .line 324
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 325
    .line 326
    .line 327
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 328
    .line 329
    .line 330
    move-result-object v1

    .line 331
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 332
    .line 333
    .line 334
    new-instance v1, Ljava/lang/StringBuilder;

    .line 335
    .line 336
    const-string v2, "expirationDate=\'"

    .line 337
    .line 338
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 339
    .line 340
    .line 341
    iget-object v2, p0, Lru/rustore/sdk/pay/model/BillingSubscription;->expirationDate:Ljava/util/Date;

    .line 342
    .line 343
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 344
    .line 345
    .line 346
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 347
    .line 348
    .line 349
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 350
    .line 351
    .line 352
    move-result-object v1

    .line 353
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 354
    .line 355
    .line 356
    new-instance v1, Ljava/lang/StringBuilder;

    .line 357
    .line 358
    const-string v2, "gracePeriodEnabled=\'"

    .line 359
    .line 360
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 361
    .line 362
    .line 363
    iget-boolean v2, p0, Lru/rustore/sdk/pay/model/BillingSubscription;->gracePeriodEnabled:Z

    .line 364
    .line 365
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 366
    .line 367
    .line 368
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 369
    .line 370
    .line 371
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 372
    .line 373
    .line 374
    move-result-object v1

    .line 375
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 376
    .line 377
    .line 378
    new-instance v1, Ljava/lang/StringBuilder;

    .line 379
    .line 380
    const-string v2, "subscriptionToken="

    .line 381
    .line 382
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 383
    .line 384
    .line 385
    iget-object v2, p0, Lru/rustore/sdk/pay/model/BillingSubscription;->subscriptionToken:Lru/rustore/sdk/pay/model/SubscriptionToken;

    .line 386
    .line 387
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 388
    .line 389
    .line 390
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 391
    .line 392
    .line 393
    move-result-object v1

    .line 394
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 395
    .line 396
    .line 397
    const-string v1, ")"

    .line 398
    .line 399
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 400
    .line 401
    .line 402
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 403
    .line 404
    .line 405
    move-result-object v0

    .line 406
    return-object v0
.end method
