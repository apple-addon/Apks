.class public final Lru/rustore/sdk/pay/model/ProductPurchase;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lru/rustore/sdk/pay/model/Purchase;


# instance fields
.field private final acknowledgementState:Lru/rustore/sdk/pay/model/AcknowledgementState;

.field private final amountLabel:Lru/rustore/sdk/pay/model/AmountLabel;

.field private final currency:Lru/rustore/sdk/pay/model/Currency;

.field private final description:Lru/rustore/sdk/pay/model/Description;

.field private final developerPayload:Lru/rustore/sdk/pay/model/DeveloperPayload;

.field private final invoiceId:Lru/rustore/sdk/pay/model/InvoiceId;

.field private final orderId:Lru/rustore/sdk/pay/model/OrderId;

.field private final price:Lru/rustore/sdk/pay/model/Price;

.field private final productId:Lru/rustore/sdk/pay/model/ProductId;

.field private final productType:Lru/rustore/sdk/pay/model/ProductType;

.field private final purchaseId:Lru/rustore/sdk/pay/model/PurchaseId;

.field private final purchaseTime:Ljava/util/Date;

.field private final purchaseType:Lru/rustore/sdk/pay/model/PurchaseType;

.field private final quantity:Lru/rustore/sdk/pay/model/Quantity;

.field private final sandbox:Z

.field private final status:Lru/rustore/sdk/pay/model/ProductPurchaseStatus;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/OrderId;Lru/rustore/sdk/pay/model/PurchaseType;Lru/rustore/sdk/pay/model/ProductPurchaseStatus;Lru/rustore/sdk/pay/model/Description;Ljava/util/Date;Lru/rustore/sdk/pay/model/Price;Lru/rustore/sdk/pay/model/AmountLabel;Lru/rustore/sdk/pay/model/Currency;Lru/rustore/sdk/pay/model/DeveloperPayload;ZLru/rustore/sdk/pay/model/ProductId;Lru/rustore/sdk/pay/model/Quantity;Lru/rustore/sdk/pay/model/ProductType;Lru/rustore/sdk/pay/model/AcknowledgementState;)V
    .locals 10

    .line 1
    move-object v0, p5

    .line 2
    move-object/from16 v1, p6

    .line 3
    .line 4
    move-object/from16 v2, p8

    .line 5
    .line 6
    move-object/from16 v3, p9

    .line 7
    .line 8
    move-object/from16 v4, p10

    .line 9
    .line 10
    move-object/from16 v5, p13

    .line 11
    .line 12
    move-object/from16 v6, p14

    .line 13
    .line 14
    move-object/from16 v7, p15

    .line 15
    .line 16
    move-object/from16 v8, p16

    .line 17
    .line 18
    const-string v9, "purchaseId"

    .line 19
    .line 20
    invoke-static {p1, v9}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    const-string v9, "invoiceId"

    .line 24
    .line 25
    invoke-static {p2, v9}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    const-string v9, "purchaseType"

    .line 29
    .line 30
    invoke-static {p4, v9}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    const-string v9, "status"

    .line 34
    .line 35
    invoke-static {p5, v9}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    const-string v9, "description"

    .line 39
    .line 40
    invoke-static {v1, v9}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    const-string v9, "price"

    .line 44
    .line 45
    invoke-static {v2, v9}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    const-string v9, "amountLabel"

    .line 49
    .line 50
    invoke-static {v3, v9}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    const-string v9, "currency"

    .line 54
    .line 55
    invoke-static {v4, v9}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    const-string v9, "productId"

    .line 59
    .line 60
    invoke-static {v5, v9}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    const-string v9, "quantity"

    .line 64
    .line 65
    invoke-static {v6, v9}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    const-string v9, "productType"

    .line 69
    .line 70
    invoke-static {v7, v9}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    const-string v9, "acknowledgementState"

    .line 74
    .line 75
    invoke-static {v8, v9}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 79
    .line 80
    .line 81
    iput-object p1, p0, Lru/rustore/sdk/pay/model/ProductPurchase;->purchaseId:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 82
    .line 83
    iput-object p2, p0, Lru/rustore/sdk/pay/model/ProductPurchase;->invoiceId:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 84
    .line 85
    iput-object p3, p0, Lru/rustore/sdk/pay/model/ProductPurchase;->orderId:Lru/rustore/sdk/pay/model/OrderId;

    .line 86
    .line 87
    iput-object p4, p0, Lru/rustore/sdk/pay/model/ProductPurchase;->purchaseType:Lru/rustore/sdk/pay/model/PurchaseType;

    .line 88
    .line 89
    iput-object v0, p0, Lru/rustore/sdk/pay/model/ProductPurchase;->status:Lru/rustore/sdk/pay/model/ProductPurchaseStatus;

    .line 90
    .line 91
    iput-object v1, p0, Lru/rustore/sdk/pay/model/ProductPurchase;->description:Lru/rustore/sdk/pay/model/Description;

    .line 92
    .line 93
    move-object/from16 p1, p7

    .line 94
    .line 95
    iput-object p1, p0, Lru/rustore/sdk/pay/model/ProductPurchase;->purchaseTime:Ljava/util/Date;

    .line 96
    .line 97
    iput-object v2, p0, Lru/rustore/sdk/pay/model/ProductPurchase;->price:Lru/rustore/sdk/pay/model/Price;

    .line 98
    .line 99
    iput-object v3, p0, Lru/rustore/sdk/pay/model/ProductPurchase;->amountLabel:Lru/rustore/sdk/pay/model/AmountLabel;

    .line 100
    .line 101
    iput-object v4, p0, Lru/rustore/sdk/pay/model/ProductPurchase;->currency:Lru/rustore/sdk/pay/model/Currency;

    .line 102
    .line 103
    move-object/from16 p1, p11

    .line 104
    .line 105
    iput-object p1, p0, Lru/rustore/sdk/pay/model/ProductPurchase;->developerPayload:Lru/rustore/sdk/pay/model/DeveloperPayload;

    .line 106
    .line 107
    move/from16 p1, p12

    .line 108
    .line 109
    iput-boolean p1, p0, Lru/rustore/sdk/pay/model/ProductPurchase;->sandbox:Z

    .line 110
    .line 111
    iput-object v5, p0, Lru/rustore/sdk/pay/model/ProductPurchase;->productId:Lru/rustore/sdk/pay/model/ProductId;

    .line 112
    .line 113
    iput-object v6, p0, Lru/rustore/sdk/pay/model/ProductPurchase;->quantity:Lru/rustore/sdk/pay/model/Quantity;

    .line 114
    .line 115
    iput-object v7, p0, Lru/rustore/sdk/pay/model/ProductPurchase;->productType:Lru/rustore/sdk/pay/model/ProductType;

    .line 116
    .line 117
    iput-object v8, p0, Lru/rustore/sdk/pay/model/ProductPurchase;->acknowledgementState:Lru/rustore/sdk/pay/model/AcknowledgementState;

    .line 118
    .line 119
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
    instance-of v1, p1, Lru/rustore/sdk/pay/model/ProductPurchase;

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
    invoke-virtual {p0}, Lru/rustore/sdk/pay/model/ProductPurchase;->getPurchaseId()Lru/rustore/sdk/pay/model/PurchaseId;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    check-cast p1, Lru/rustore/sdk/pay/model/ProductPurchase;

    .line 16
    .line 17
    invoke-virtual {p1}, Lru/rustore/sdk/pay/model/ProductPurchase;->getPurchaseId()Lru/rustore/sdk/pay/model/PurchaseId;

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
    iget-object v1, p0, Lru/rustore/sdk/pay/model/ProductPurchase;->productId:Lru/rustore/sdk/pay/model/ProductId;

    .line 29
    .line 30
    iget-object v3, p1, Lru/rustore/sdk/pay/model/ProductPurchase;->productId:Lru/rustore/sdk/pay/model/ProductId;

    .line 31
    .line 32
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    if-nez v1, :cond_3

    .line 37
    .line 38
    return v2

    .line 39
    :cond_3
    invoke-virtual {p0}, Lru/rustore/sdk/pay/model/ProductPurchase;->getInvoiceId()Lru/rustore/sdk/pay/model/InvoiceId;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-virtual {p1}, Lru/rustore/sdk/pay/model/ProductPurchase;->getInvoiceId()Lru/rustore/sdk/pay/model/InvoiceId;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    if-nez v1, :cond_4

    .line 52
    .line 53
    return v2

    .line 54
    :cond_4
    invoke-virtual {p0}, Lru/rustore/sdk/pay/model/ProductPurchase;->getOrderId()Lru/rustore/sdk/pay/model/OrderId;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    invoke-virtual {p1}, Lru/rustore/sdk/pay/model/ProductPurchase;->getOrderId()Lru/rustore/sdk/pay/model/OrderId;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    if-nez v1, :cond_5

    .line 67
    .line 68
    return v2

    .line 69
    :cond_5
    invoke-virtual {p0}, Lru/rustore/sdk/pay/model/ProductPurchase;->getPurchaseType()Lru/rustore/sdk/pay/model/PurchaseType;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    invoke-virtual {p1}, Lru/rustore/sdk/pay/model/ProductPurchase;->getPurchaseType()Lru/rustore/sdk/pay/model/PurchaseType;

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
    invoke-virtual {p0}, Lru/rustore/sdk/pay/model/ProductPurchase;->getStatus()Lru/rustore/sdk/pay/model/ProductPurchaseStatus;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    invoke-virtual {p1}, Lru/rustore/sdk/pay/model/ProductPurchase;->getStatus()Lru/rustore/sdk/pay/model/ProductPurchaseStatus;

    .line 85
    .line 86
    .line 87
    move-result-object v3

    .line 88
    if-eq v1, v3, :cond_7

    .line 89
    .line 90
    return v2

    .line 91
    :cond_7
    iget-object v1, p0, Lru/rustore/sdk/pay/model/ProductPurchase;->productType:Lru/rustore/sdk/pay/model/ProductType;

    .line 92
    .line 93
    iget-object v3, p1, Lru/rustore/sdk/pay/model/ProductPurchase;->productType:Lru/rustore/sdk/pay/model/ProductType;

    .line 94
    .line 95
    if-eq v1, v3, :cond_8

    .line 96
    .line 97
    return v2

    .line 98
    :cond_8
    invoke-virtual {p0}, Lru/rustore/sdk/pay/model/ProductPurchase;->getDescription()Lru/rustore/sdk/pay/model/Description;

    .line 99
    .line 100
    .line 101
    move-result-object v1

    .line 102
    invoke-virtual {p1}, Lru/rustore/sdk/pay/model/ProductPurchase;->getDescription()Lru/rustore/sdk/pay/model/Description;

    .line 103
    .line 104
    .line 105
    move-result-object v3

    .line 106
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 107
    .line 108
    .line 109
    move-result v1

    .line 110
    if-nez v1, :cond_9

    .line 111
    .line 112
    return v2

    .line 113
    :cond_9
    invoke-virtual {p0}, Lru/rustore/sdk/pay/model/ProductPurchase;->getPurchaseTime()Ljava/util/Date;

    .line 114
    .line 115
    .line 116
    move-result-object v1

    .line 117
    const/4 v3, 0x0

    .line 118
    if-eqz v1, :cond_a

    .line 119
    .line 120
    invoke-virtual {v1}, Ljava/util/Date;->getTime()J

    .line 121
    .line 122
    .line 123
    move-result-wide v4

    .line 124
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    goto :goto_0

    .line 129
    :cond_a
    move-object v1, v3

    .line 130
    :goto_0
    invoke-virtual {p1}, Lru/rustore/sdk/pay/model/ProductPurchase;->getPurchaseTime()Ljava/util/Date;

    .line 131
    .line 132
    .line 133
    move-result-object v4

    .line 134
    if-eqz v4, :cond_b

    .line 135
    .line 136
    invoke-virtual {v4}, Ljava/util/Date;->getTime()J

    .line 137
    .line 138
    .line 139
    move-result-wide v3

    .line 140
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 141
    .line 142
    .line 143
    move-result-object v3

    .line 144
    :cond_b
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 145
    .line 146
    .line 147
    move-result v1

    .line 148
    if-nez v1, :cond_c

    .line 149
    .line 150
    return v2

    .line 151
    :cond_c
    invoke-virtual {p0}, Lru/rustore/sdk/pay/model/ProductPurchase;->getPrice()Lru/rustore/sdk/pay/model/Price;

    .line 152
    .line 153
    .line 154
    move-result-object v1

    .line 155
    invoke-virtual {p1}, Lru/rustore/sdk/pay/model/ProductPurchase;->getPrice()Lru/rustore/sdk/pay/model/Price;

    .line 156
    .line 157
    .line 158
    move-result-object v3

    .line 159
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 160
    .line 161
    .line 162
    move-result v1

    .line 163
    if-nez v1, :cond_d

    .line 164
    .line 165
    return v2

    .line 166
    :cond_d
    invoke-virtual {p0}, Lru/rustore/sdk/pay/model/ProductPurchase;->getAmountLabel()Lru/rustore/sdk/pay/model/AmountLabel;

    .line 167
    .line 168
    .line 169
    move-result-object v1

    .line 170
    invoke-virtual {p1}, Lru/rustore/sdk/pay/model/ProductPurchase;->getAmountLabel()Lru/rustore/sdk/pay/model/AmountLabel;

    .line 171
    .line 172
    .line 173
    move-result-object v3

    .line 174
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 175
    .line 176
    .line 177
    move-result v1

    .line 178
    if-nez v1, :cond_e

    .line 179
    .line 180
    return v2

    .line 181
    :cond_e
    invoke-virtual {p0}, Lru/rustore/sdk/pay/model/ProductPurchase;->getCurrency()Lru/rustore/sdk/pay/model/Currency;

    .line 182
    .line 183
    .line 184
    move-result-object v1

    .line 185
    invoke-virtual {p1}, Lru/rustore/sdk/pay/model/ProductPurchase;->getCurrency()Lru/rustore/sdk/pay/model/Currency;

    .line 186
    .line 187
    .line 188
    move-result-object v3

    .line 189
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 190
    .line 191
    .line 192
    move-result v1

    .line 193
    if-nez v1, :cond_f

    .line 194
    .line 195
    return v2

    .line 196
    :cond_f
    iget-object v1, p0, Lru/rustore/sdk/pay/model/ProductPurchase;->quantity:Lru/rustore/sdk/pay/model/Quantity;

    .line 197
    .line 198
    iget-object v3, p1, Lru/rustore/sdk/pay/model/ProductPurchase;->quantity:Lru/rustore/sdk/pay/model/Quantity;

    .line 199
    .line 200
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 201
    .line 202
    .line 203
    move-result v1

    .line 204
    if-nez v1, :cond_10

    .line 205
    .line 206
    return v2

    .line 207
    :cond_10
    invoke-virtual {p0}, Lru/rustore/sdk/pay/model/ProductPurchase;->getDeveloperPayload()Lru/rustore/sdk/pay/model/DeveloperPayload;

    .line 208
    .line 209
    .line 210
    move-result-object v1

    .line 211
    invoke-virtual {p1}, Lru/rustore/sdk/pay/model/ProductPurchase;->getDeveloperPayload()Lru/rustore/sdk/pay/model/DeveloperPayload;

    .line 212
    .line 213
    .line 214
    move-result-object v3

    .line 215
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 216
    .line 217
    .line 218
    move-result v1

    .line 219
    if-nez v1, :cond_11

    .line 220
    .line 221
    return v2

    .line 222
    :cond_11
    invoke-virtual {p0}, Lru/rustore/sdk/pay/model/ProductPurchase;->getSandbox()Z

    .line 223
    .line 224
    .line 225
    move-result v1

    .line 226
    invoke-virtual {p1}, Lru/rustore/sdk/pay/model/ProductPurchase;->getSandbox()Z

    .line 227
    .line 228
    .line 229
    move-result v3

    .line 230
    if-eq v1, v3, :cond_12

    .line 231
    .line 232
    return v2

    .line 233
    :cond_12
    iget-object v1, p0, Lru/rustore/sdk/pay/model/ProductPurchase;->acknowledgementState:Lru/rustore/sdk/pay/model/AcknowledgementState;

    .line 234
    .line 235
    iget-object p1, p1, Lru/rustore/sdk/pay/model/ProductPurchase;->acknowledgementState:Lru/rustore/sdk/pay/model/AcknowledgementState;

    .line 236
    .line 237
    if-eq v1, p1, :cond_13

    .line 238
    .line 239
    return v2

    .line 240
    :cond_13
    return v0
.end method

.method public final getAcknowledgementState()Lru/rustore/sdk/pay/model/AcknowledgementState;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/model/ProductPurchase;->acknowledgementState:Lru/rustore/sdk/pay/model/AcknowledgementState;

    .line 2
    .line 3
    return-object v0
.end method

.method public getAmountLabel()Lru/rustore/sdk/pay/model/AmountLabel;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/model/ProductPurchase;->amountLabel:Lru/rustore/sdk/pay/model/AmountLabel;

    .line 2
    .line 3
    return-object v0
.end method

.method public getCurrency()Lru/rustore/sdk/pay/model/Currency;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/model/ProductPurchase;->currency:Lru/rustore/sdk/pay/model/Currency;

    .line 2
    .line 3
    return-object v0
.end method

.method public getDescription()Lru/rustore/sdk/pay/model/Description;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/model/ProductPurchase;->description:Lru/rustore/sdk/pay/model/Description;

    .line 2
    .line 3
    return-object v0
.end method

.method public getDeveloperPayload()Lru/rustore/sdk/pay/model/DeveloperPayload;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/model/ProductPurchase;->developerPayload:Lru/rustore/sdk/pay/model/DeveloperPayload;

    .line 2
    .line 3
    return-object v0
.end method

.method public getInvoiceId()Lru/rustore/sdk/pay/model/InvoiceId;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/model/ProductPurchase;->invoiceId:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 2
    .line 3
    return-object v0
.end method

.method public getOrderId()Lru/rustore/sdk/pay/model/OrderId;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/model/ProductPurchase;->orderId:Lru/rustore/sdk/pay/model/OrderId;

    .line 2
    .line 3
    return-object v0
.end method

.method public getPrice()Lru/rustore/sdk/pay/model/Price;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/model/ProductPurchase;->price:Lru/rustore/sdk/pay/model/Price;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getProductId()Lru/rustore/sdk/pay/model/ProductId;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/model/ProductPurchase;->productId:Lru/rustore/sdk/pay/model/ProductId;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getProductType()Lru/rustore/sdk/pay/model/ProductType;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/model/ProductPurchase;->productType:Lru/rustore/sdk/pay/model/ProductType;

    .line 2
    .line 3
    return-object v0
.end method

.method public getPurchaseId()Lru/rustore/sdk/pay/model/PurchaseId;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/model/ProductPurchase;->purchaseId:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 2
    .line 3
    return-object v0
.end method

.method public getPurchaseTime()Ljava/util/Date;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/model/ProductPurchase;->purchaseTime:Ljava/util/Date;

    .line 2
    .line 3
    return-object v0
.end method

.method public getPurchaseType()Lru/rustore/sdk/pay/model/PurchaseType;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/model/ProductPurchase;->purchaseType:Lru/rustore/sdk/pay/model/PurchaseType;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getQuantity()Lru/rustore/sdk/pay/model/Quantity;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/model/ProductPurchase;->quantity:Lru/rustore/sdk/pay/model/Quantity;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSandbox()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lru/rustore/sdk/pay/model/ProductPurchase;->sandbox:Z

    .line 2
    .line 3
    return v0
.end method

.method public getStatus()Lru/rustore/sdk/pay/model/ProductPurchaseStatus;
    .locals 1

    .line 2
    iget-object v0, p0, Lru/rustore/sdk/pay/model/ProductPurchase;->status:Lru/rustore/sdk/pay/model/ProductPurchaseStatus;

    return-object v0
.end method

.method public bridge synthetic getStatus()Lru/rustore/sdk/pay/model/PurchaseStatus;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lru/rustore/sdk/pay/model/ProductPurchase;->getStatus()Lru/rustore/sdk/pay/model/ProductPurchaseStatus;

    move-result-object v0

    return-object v0
.end method

.method public hashCode()I
    .locals 3

    .line 1
    invoke-virtual {p0}, Lru/rustore/sdk/pay/model/ProductPurchase;->getPurchaseId()Lru/rustore/sdk/pay/model/PurchaseId;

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
    mul-int/lit8 v0, v0, 0x1f

    .line 10
    .line 11
    iget-object v1, p0, Lru/rustore/sdk/pay/model/ProductPurchase;->productId:Lru/rustore/sdk/pay/model/ProductId;

    .line 12
    .line 13
    invoke-virtual {v1}, Lru/rustore/sdk/pay/model/ProductId;->hashCode()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    add-int/2addr v1, v0

    .line 18
    mul-int/lit8 v1, v1, 0x1f

    .line 19
    .line 20
    invoke-virtual {p0}, Lru/rustore/sdk/pay/model/ProductPurchase;->getInvoiceId()Lru/rustore/sdk/pay/model/InvoiceId;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v0}, Lru/rustore/sdk/pay/model/InvoiceId;->hashCode()I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    add-int/2addr v0, v1

    .line 29
    mul-int/lit8 v0, v0, 0x1f

    .line 30
    .line 31
    invoke-virtual {p0}, Lru/rustore/sdk/pay/model/ProductPurchase;->getOrderId()Lru/rustore/sdk/pay/model/OrderId;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    const/4 v2, 0x0

    .line 36
    if-eqz v1, :cond_0

    .line 37
    .line 38
    invoke-virtual {v1}, Lru/rustore/sdk/pay/model/OrderId;->hashCode()I

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    goto :goto_0

    .line 43
    :cond_0
    const/4 v1, 0x0

    .line 44
    :goto_0
    add-int/2addr v0, v1

    .line 45
    mul-int/lit8 v0, v0, 0x1f

    .line 46
    .line 47
    invoke-virtual {p0}, Lru/rustore/sdk/pay/model/ProductPurchase;->getPurchaseType()Lru/rustore/sdk/pay/model/PurchaseType;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    add-int/2addr v1, v0

    .line 56
    mul-int/lit8 v1, v1, 0x1f

    .line 57
    .line 58
    iget-object v0, p0, Lru/rustore/sdk/pay/model/ProductPurchase;->productType:Lru/rustore/sdk/pay/model/ProductType;

    .line 59
    .line 60
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    add-int/2addr v0, v1

    .line 65
    mul-int/lit8 v0, v0, 0x1f

    .line 66
    .line 67
    invoke-virtual {p0}, Lru/rustore/sdk/pay/model/ProductPurchase;->getDescription()Lru/rustore/sdk/pay/model/Description;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    invoke-virtual {v1}, Lru/rustore/sdk/pay/model/Description;->hashCode()I

    .line 72
    .line 73
    .line 74
    move-result v1

    .line 75
    add-int/2addr v1, v0

    .line 76
    mul-int/lit8 v1, v1, 0x1f

    .line 77
    .line 78
    invoke-virtual {p0}, Lru/rustore/sdk/pay/model/ProductPurchase;->getPurchaseTime()Ljava/util/Date;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    if-eqz v0, :cond_1

    .line 83
    .line 84
    invoke-virtual {v0}, Ljava/util/Date;->hashCode()I

    .line 85
    .line 86
    .line 87
    move-result v0

    .line 88
    goto :goto_1

    .line 89
    :cond_1
    const/4 v0, 0x0

    .line 90
    :goto_1
    add-int/2addr v1, v0

    .line 91
    mul-int/lit8 v1, v1, 0x1f

    .line 92
    .line 93
    invoke-virtual {p0}, Lru/rustore/sdk/pay/model/ProductPurchase;->getPrice()Lru/rustore/sdk/pay/model/Price;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    invoke-virtual {v0}, Lru/rustore/sdk/pay/model/Price;->hashCode()I

    .line 98
    .line 99
    .line 100
    move-result v0

    .line 101
    add-int/2addr v0, v1

    .line 102
    mul-int/lit8 v0, v0, 0x1f

    .line 103
    .line 104
    invoke-virtual {p0}, Lru/rustore/sdk/pay/model/ProductPurchase;->getAmountLabel()Lru/rustore/sdk/pay/model/AmountLabel;

    .line 105
    .line 106
    .line 107
    move-result-object v1

    .line 108
    invoke-virtual {v1}, Lru/rustore/sdk/pay/model/AmountLabel;->hashCode()I

    .line 109
    .line 110
    .line 111
    move-result v1

    .line 112
    add-int/2addr v1, v0

    .line 113
    mul-int/lit8 v1, v1, 0x1f

    .line 114
    .line 115
    invoke-virtual {p0}, Lru/rustore/sdk/pay/model/ProductPurchase;->getCurrency()Lru/rustore/sdk/pay/model/Currency;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    invoke-virtual {v0}, Lru/rustore/sdk/pay/model/Currency;->hashCode()I

    .line 120
    .line 121
    .line 122
    move-result v0

    .line 123
    add-int/2addr v0, v1

    .line 124
    mul-int/lit8 v0, v0, 0x1f

    .line 125
    .line 126
    iget-object v1, p0, Lru/rustore/sdk/pay/model/ProductPurchase;->quantity:Lru/rustore/sdk/pay/model/Quantity;

    .line 127
    .line 128
    invoke-virtual {v1}, Lru/rustore/sdk/pay/model/Quantity;->hashCode()I

    .line 129
    .line 130
    .line 131
    move-result v1

    .line 132
    add-int/2addr v1, v0

    .line 133
    mul-int/lit8 v1, v1, 0x1f

    .line 134
    .line 135
    invoke-virtual {p0}, Lru/rustore/sdk/pay/model/ProductPurchase;->getStatus()Lru/rustore/sdk/pay/model/ProductPurchaseStatus;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 140
    .line 141
    .line 142
    move-result v0

    .line 143
    add-int/2addr v0, v1

    .line 144
    mul-int/lit8 v0, v0, 0x1f

    .line 145
    .line 146
    invoke-virtual {p0}, Lru/rustore/sdk/pay/model/ProductPurchase;->getDeveloperPayload()Lru/rustore/sdk/pay/model/DeveloperPayload;

    .line 147
    .line 148
    .line 149
    move-result-object v1

    .line 150
    if-eqz v1, :cond_2

    .line 151
    .line 152
    invoke-virtual {v1}, Lru/rustore/sdk/pay/model/DeveloperPayload;->hashCode()I

    .line 153
    .line 154
    .line 155
    move-result v2

    .line 156
    :cond_2
    add-int/2addr v0, v2

    .line 157
    mul-int/lit8 v0, v0, 0x1f

    .line 158
    .line 159
    invoke-virtual {p0}, Lru/rustore/sdk/pay/model/ProductPurchase;->getSandbox()Z

    .line 160
    .line 161
    .line 162
    move-result v1

    .line 163
    if-eqz v1, :cond_3

    .line 164
    .line 165
    const/16 v1, 0x4cf

    .line 166
    .line 167
    goto :goto_2

    .line 168
    :cond_3
    const/16 v1, 0x4d5

    .line 169
    .line 170
    :goto_2
    add-int/2addr v1, v0

    .line 171
    mul-int/lit8 v1, v1, 0x1f

    .line 172
    .line 173
    iget-object v0, p0, Lru/rustore/sdk/pay/model/ProductPurchase;->acknowledgementState:Lru/rustore/sdk/pay/model/AcknowledgementState;

    .line 174
    .line 175
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 176
    .line 177
    .line 178
    move-result v0

    .line 179
    add-int/2addr v0, v1

    .line 180
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 5

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "Purchase("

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
    invoke-virtual {p0}, Lru/rustore/sdk/pay/model/ProductPurchase;->getPurchaseId()Lru/rustore/sdk/pay/model/PurchaseId;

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
    const-string v3, "productId="

    .line 37
    .line 38
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    iget-object v3, p0, Lru/rustore/sdk/pay/model/ProductPurchase;->productId:Lru/rustore/sdk/pay/model/ProductId;

    .line 42
    .line 43
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    new-instance v1, Ljava/lang/StringBuilder;

    .line 57
    .line 58
    const-string v3, "invoiceId="

    .line 59
    .line 60
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p0}, Lru/rustore/sdk/pay/model/ProductPurchase;->getInvoiceId()Lru/rustore/sdk/pay/model/InvoiceId;

    .line 64
    .line 65
    .line 66
    move-result-object v3

    .line 67
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    new-instance v1, Ljava/lang/StringBuilder;

    .line 81
    .line 82
    const-string v3, "orderId="

    .line 83
    .line 84
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p0}, Lru/rustore/sdk/pay/model/ProductPurchase;->getOrderId()Lru/rustore/sdk/pay/model/OrderId;

    .line 88
    .line 89
    .line 90
    move-result-object v3

    .line 91
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    new-instance v1, Ljava/lang/StringBuilder;

    .line 105
    .line 106
    const-string v3, "purchaseType="

    .line 107
    .line 108
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {p0}, Lru/rustore/sdk/pay/model/ProductPurchase;->getPurchaseType()Lru/rustore/sdk/pay/model/PurchaseType;

    .line 112
    .line 113
    .line 114
    move-result-object v3

    .line 115
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v1

    .line 125
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    new-instance v1, Ljava/lang/StringBuilder;

    .line 129
    .line 130
    const-string v3, "productType="

    .line 131
    .line 132
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 133
    .line 134
    .line 135
    iget-object v3, p0, Lru/rustore/sdk/pay/model/ProductPurchase;->productType:Lru/rustore/sdk/pay/model/ProductType;

    .line 136
    .line 137
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 138
    .line 139
    .line 140
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    .line 143
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v1

    .line 147
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 148
    .line 149
    .line 150
    new-instance v1, Ljava/lang/StringBuilder;

    .line 151
    .line 152
    const-string v3, "description="

    .line 153
    .line 154
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 155
    .line 156
    .line 157
    invoke-virtual {p0}, Lru/rustore/sdk/pay/model/ProductPurchase;->getDescription()Lru/rustore/sdk/pay/model/Description;

    .line 158
    .line 159
    .line 160
    move-result-object v3

    .line 161
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 162
    .line 163
    .line 164
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 165
    .line 166
    .line 167
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object v1

    .line 171
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 172
    .line 173
    .line 174
    new-instance v1, Ljava/lang/StringBuilder;

    .line 175
    .line 176
    const-string v3, "purchaseTime="

    .line 177
    .line 178
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 179
    .line 180
    .line 181
    invoke-virtual {p0}, Lru/rustore/sdk/pay/model/ProductPurchase;->getPurchaseTime()Ljava/util/Date;

    .line 182
    .line 183
    .line 184
    move-result-object v3

    .line 185
    if-eqz v3, :cond_0

    .line 186
    .line 187
    invoke-virtual {v3}, Ljava/util/Date;->getTime()J

    .line 188
    .line 189
    .line 190
    move-result-wide v3

    .line 191
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 192
    .line 193
    .line 194
    move-result-object v3

    .line 195
    goto :goto_0

    .line 196
    :cond_0
    const/4 v3, 0x0

    .line 197
    :goto_0
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 198
    .line 199
    .line 200
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 201
    .line 202
    .line 203
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 204
    .line 205
    .line 206
    move-result-object v1

    .line 207
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 208
    .line 209
    .line 210
    new-instance v1, Ljava/lang/StringBuilder;

    .line 211
    .line 212
    const-string v3, "price="

    .line 213
    .line 214
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 215
    .line 216
    .line 217
    invoke-virtual {p0}, Lru/rustore/sdk/pay/model/ProductPurchase;->getPrice()Lru/rustore/sdk/pay/model/Price;

    .line 218
    .line 219
    .line 220
    move-result-object v3

    .line 221
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 222
    .line 223
    .line 224
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 225
    .line 226
    .line 227
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 228
    .line 229
    .line 230
    move-result-object v1

    .line 231
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 232
    .line 233
    .line 234
    new-instance v1, Ljava/lang/StringBuilder;

    .line 235
    .line 236
    const-string v3, "amountLabel="

    .line 237
    .line 238
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 239
    .line 240
    .line 241
    invoke-virtual {p0}, Lru/rustore/sdk/pay/model/ProductPurchase;->getAmountLabel()Lru/rustore/sdk/pay/model/AmountLabel;

    .line 242
    .line 243
    .line 244
    move-result-object v3

    .line 245
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 246
    .line 247
    .line 248
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 249
    .line 250
    .line 251
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 252
    .line 253
    .line 254
    move-result-object v1

    .line 255
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 256
    .line 257
    .line 258
    new-instance v1, Ljava/lang/StringBuilder;

    .line 259
    .line 260
    const-string v3, "currency="

    .line 261
    .line 262
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 263
    .line 264
    .line 265
    invoke-virtual {p0}, Lru/rustore/sdk/pay/model/ProductPurchase;->getCurrency()Lru/rustore/sdk/pay/model/Currency;

    .line 266
    .line 267
    .line 268
    move-result-object v3

    .line 269
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 270
    .line 271
    .line 272
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 273
    .line 274
    .line 275
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 276
    .line 277
    .line 278
    move-result-object v1

    .line 279
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 280
    .line 281
    .line 282
    new-instance v1, Ljava/lang/StringBuilder;

    .line 283
    .line 284
    const-string v3, "quantity="

    .line 285
    .line 286
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 287
    .line 288
    .line 289
    iget-object v3, p0, Lru/rustore/sdk/pay/model/ProductPurchase;->quantity:Lru/rustore/sdk/pay/model/Quantity;

    .line 290
    .line 291
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 292
    .line 293
    .line 294
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 295
    .line 296
    .line 297
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 298
    .line 299
    .line 300
    move-result-object v1

    .line 301
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 302
    .line 303
    .line 304
    new-instance v1, Ljava/lang/StringBuilder;

    .line 305
    .line 306
    const-string v3, "status="

    .line 307
    .line 308
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 309
    .line 310
    .line 311
    invoke-virtual {p0}, Lru/rustore/sdk/pay/model/ProductPurchase;->getStatus()Lru/rustore/sdk/pay/model/ProductPurchaseStatus;

    .line 312
    .line 313
    .line 314
    move-result-object v3

    .line 315
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 316
    .line 317
    .line 318
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 319
    .line 320
    .line 321
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 322
    .line 323
    .line 324
    move-result-object v1

    .line 325
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 326
    .line 327
    .line 328
    new-instance v1, Ljava/lang/StringBuilder;

    .line 329
    .line 330
    const-string v3, "developerPayload=\'"

    .line 331
    .line 332
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 333
    .line 334
    .line 335
    invoke-virtual {p0}, Lru/rustore/sdk/pay/model/ProductPurchase;->getDeveloperPayload()Lru/rustore/sdk/pay/model/DeveloperPayload;

    .line 336
    .line 337
    .line 338
    move-result-object v3

    .line 339
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 340
    .line 341
    .line 342
    const-string v3, "\', "

    .line 343
    .line 344
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 345
    .line 346
    .line 347
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 348
    .line 349
    .line 350
    move-result-object v1

    .line 351
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 352
    .line 353
    .line 354
    new-instance v1, Ljava/lang/StringBuilder;

    .line 355
    .line 356
    const-string v3, "sandbox="

    .line 357
    .line 358
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 359
    .line 360
    .line 361
    invoke-virtual {p0}, Lru/rustore/sdk/pay/model/ProductPurchase;->getSandbox()Z

    .line 362
    .line 363
    .line 364
    move-result v3

    .line 365
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 366
    .line 367
    .line 368
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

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
    const-string v2, "acknowledgementState="

    .line 381
    .line 382
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 383
    .line 384
    .line 385
    iget-object v2, p0, Lru/rustore/sdk/pay/model/ProductPurchase;->acknowledgementState:Lru/rustore/sdk/pay/model/AcknowledgementState;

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
