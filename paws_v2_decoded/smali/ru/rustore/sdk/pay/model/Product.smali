.class public final Lru/rustore/sdk/pay/model/Product;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field private final amountLabel:Lru/rustore/sdk/pay/model/AmountLabel;

.field private final currency:Lru/rustore/sdk/pay/model/Currency;

.field private final description:Lru/rustore/sdk/pay/model/Description;

.field private final imageUrl:Lru/rustore/sdk/pay/model/Url;

.field private final price:Lru/rustore/sdk/pay/model/Price;

.field private final productId:Lru/rustore/sdk/pay/model/ProductId;

.field private final promoImageUrl:Lru/rustore/sdk/pay/model/Url;

.field private final subscriptionInfo:Lru/rustore/sdk/pay/model/SubscriptionInfo;

.field private final title:Lru/rustore/sdk/pay/model/Title;

.field private final type:Lru/rustore/sdk/pay/model/ProductType;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/model/ProductId;Lru/rustore/sdk/pay/model/ProductType;Lru/rustore/sdk/pay/model/AmountLabel;Lru/rustore/sdk/pay/model/Price;Lru/rustore/sdk/pay/model/Currency;Lru/rustore/sdk/pay/model/Url;Lru/rustore/sdk/pay/model/Url;Lru/rustore/sdk/pay/model/Title;Lru/rustore/sdk/pay/model/Description;Lru/rustore/sdk/pay/model/SubscriptionInfo;)V
    .locals 1

    .line 1
    const-string v0, "productId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "type"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "amountLabel"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "currency"

    .line 17
    .line 18
    invoke-static {p5, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "imageUrl"

    .line 22
    .line 23
    invoke-static {p6, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string v0, "title"

    .line 27
    .line 28
    invoke-static {p8, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 32
    .line 33
    .line 34
    iput-object p1, p0, Lru/rustore/sdk/pay/model/Product;->productId:Lru/rustore/sdk/pay/model/ProductId;

    .line 35
    .line 36
    iput-object p2, p0, Lru/rustore/sdk/pay/model/Product;->type:Lru/rustore/sdk/pay/model/ProductType;

    .line 37
    .line 38
    iput-object p3, p0, Lru/rustore/sdk/pay/model/Product;->amountLabel:Lru/rustore/sdk/pay/model/AmountLabel;

    .line 39
    .line 40
    iput-object p4, p0, Lru/rustore/sdk/pay/model/Product;->price:Lru/rustore/sdk/pay/model/Price;

    .line 41
    .line 42
    iput-object p5, p0, Lru/rustore/sdk/pay/model/Product;->currency:Lru/rustore/sdk/pay/model/Currency;

    .line 43
    .line 44
    iput-object p6, p0, Lru/rustore/sdk/pay/model/Product;->imageUrl:Lru/rustore/sdk/pay/model/Url;

    .line 45
    .line 46
    iput-object p7, p0, Lru/rustore/sdk/pay/model/Product;->promoImageUrl:Lru/rustore/sdk/pay/model/Url;

    .line 47
    .line 48
    iput-object p8, p0, Lru/rustore/sdk/pay/model/Product;->title:Lru/rustore/sdk/pay/model/Title;

    .line 49
    .line 50
    iput-object p9, p0, Lru/rustore/sdk/pay/model/Product;->description:Lru/rustore/sdk/pay/model/Description;

    .line 51
    .line 52
    iput-object p10, p0, Lru/rustore/sdk/pay/model/Product;->subscriptionInfo:Lru/rustore/sdk/pay/model/SubscriptionInfo;

    .line 53
    .line 54
    return-void
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lru/rustore/sdk/pay/model/Product;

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
    iget-object v1, p0, Lru/rustore/sdk/pay/model/Product;->productId:Lru/rustore/sdk/pay/model/ProductId;

    .line 12
    .line 13
    check-cast p1, Lru/rustore/sdk/pay/model/Product;

    .line 14
    .line 15
    iget-object v3, p1, Lru/rustore/sdk/pay/model/Product;->productId:Lru/rustore/sdk/pay/model/ProductId;

    .line 16
    .line 17
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_2

    .line 22
    .line 23
    return v2

    .line 24
    :cond_2
    iget-object v1, p0, Lru/rustore/sdk/pay/model/Product;->type:Lru/rustore/sdk/pay/model/ProductType;

    .line 25
    .line 26
    iget-object v3, p1, Lru/rustore/sdk/pay/model/Product;->type:Lru/rustore/sdk/pay/model/ProductType;

    .line 27
    .line 28
    if-eq v1, v3, :cond_3

    .line 29
    .line 30
    return v2

    .line 31
    :cond_3
    iget-object v1, p0, Lru/rustore/sdk/pay/model/Product;->amountLabel:Lru/rustore/sdk/pay/model/AmountLabel;

    .line 32
    .line 33
    iget-object v3, p1, Lru/rustore/sdk/pay/model/Product;->amountLabel:Lru/rustore/sdk/pay/model/AmountLabel;

    .line 34
    .line 35
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-nez v1, :cond_4

    .line 40
    .line 41
    return v2

    .line 42
    :cond_4
    iget-object v1, p0, Lru/rustore/sdk/pay/model/Product;->price:Lru/rustore/sdk/pay/model/Price;

    .line 43
    .line 44
    iget-object v3, p1, Lru/rustore/sdk/pay/model/Product;->price:Lru/rustore/sdk/pay/model/Price;

    .line 45
    .line 46
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    if-nez v1, :cond_5

    .line 51
    .line 52
    return v2

    .line 53
    :cond_5
    iget-object v1, p0, Lru/rustore/sdk/pay/model/Product;->currency:Lru/rustore/sdk/pay/model/Currency;

    .line 54
    .line 55
    iget-object v3, p1, Lru/rustore/sdk/pay/model/Product;->currency:Lru/rustore/sdk/pay/model/Currency;

    .line 56
    .line 57
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    if-nez v1, :cond_6

    .line 62
    .line 63
    return v2

    .line 64
    :cond_6
    iget-object v1, p0, Lru/rustore/sdk/pay/model/Product;->imageUrl:Lru/rustore/sdk/pay/model/Url;

    .line 65
    .line 66
    iget-object v3, p1, Lru/rustore/sdk/pay/model/Product;->imageUrl:Lru/rustore/sdk/pay/model/Url;

    .line 67
    .line 68
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result v1

    .line 72
    if-nez v1, :cond_7

    .line 73
    .line 74
    return v2

    .line 75
    :cond_7
    iget-object v1, p0, Lru/rustore/sdk/pay/model/Product;->promoImageUrl:Lru/rustore/sdk/pay/model/Url;

    .line 76
    .line 77
    iget-object v3, p1, Lru/rustore/sdk/pay/model/Product;->promoImageUrl:Lru/rustore/sdk/pay/model/Url;

    .line 78
    .line 79
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    move-result v1

    .line 83
    if-nez v1, :cond_8

    .line 84
    .line 85
    return v2

    .line 86
    :cond_8
    iget-object v1, p0, Lru/rustore/sdk/pay/model/Product;->title:Lru/rustore/sdk/pay/model/Title;

    .line 87
    .line 88
    iget-object v3, p1, Lru/rustore/sdk/pay/model/Product;->title:Lru/rustore/sdk/pay/model/Title;

    .line 89
    .line 90
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result v1

    .line 94
    if-nez v1, :cond_9

    .line 95
    .line 96
    return v2

    .line 97
    :cond_9
    iget-object v1, p0, Lru/rustore/sdk/pay/model/Product;->description:Lru/rustore/sdk/pay/model/Description;

    .line 98
    .line 99
    iget-object v3, p1, Lru/rustore/sdk/pay/model/Product;->description:Lru/rustore/sdk/pay/model/Description;

    .line 100
    .line 101
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    move-result v1

    .line 105
    if-nez v1, :cond_a

    .line 106
    .line 107
    return v2

    .line 108
    :cond_a
    iget-object v1, p0, Lru/rustore/sdk/pay/model/Product;->subscriptionInfo:Lru/rustore/sdk/pay/model/SubscriptionInfo;

    .line 109
    .line 110
    iget-object p1, p1, Lru/rustore/sdk/pay/model/Product;->subscriptionInfo:Lru/rustore/sdk/pay/model/SubscriptionInfo;

    .line 111
    .line 112
    invoke-static {v1, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 113
    .line 114
    .line 115
    move-result p1

    .line 116
    if-nez p1, :cond_b

    .line 117
    .line 118
    return v2

    .line 119
    :cond_b
    return v0
.end method

.method public final getAmountLabel()Lru/rustore/sdk/pay/model/AmountLabel;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/model/Product;->amountLabel:Lru/rustore/sdk/pay/model/AmountLabel;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getCurrency()Lru/rustore/sdk/pay/model/Currency;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/model/Product;->currency:Lru/rustore/sdk/pay/model/Currency;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getDescription()Lru/rustore/sdk/pay/model/Description;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/model/Product;->description:Lru/rustore/sdk/pay/model/Description;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getImageUrl()Lru/rustore/sdk/pay/model/Url;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/model/Product;->imageUrl:Lru/rustore/sdk/pay/model/Url;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getPrice()Lru/rustore/sdk/pay/model/Price;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/model/Product;->price:Lru/rustore/sdk/pay/model/Price;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getProductId()Lru/rustore/sdk/pay/model/ProductId;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/model/Product;->productId:Lru/rustore/sdk/pay/model/ProductId;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getPromoImageUrl()Lru/rustore/sdk/pay/model/Url;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/model/Product;->promoImageUrl:Lru/rustore/sdk/pay/model/Url;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getSubscriptionInfo()Lru/rustore/sdk/pay/model/SubscriptionInfo;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/model/Product;->subscriptionInfo:Lru/rustore/sdk/pay/model/SubscriptionInfo;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getTitle()Lru/rustore/sdk/pay/model/Title;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/model/Product;->title:Lru/rustore/sdk/pay/model/Title;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getType()Lru/rustore/sdk/pay/model/ProductType;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/model/Product;->type:Lru/rustore/sdk/pay/model/ProductType;

    .line 2
    .line 3
    return-object v0
.end method

.method public hashCode()I
    .locals 3

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/model/Product;->productId:Lru/rustore/sdk/pay/model/ProductId;

    .line 2
    .line 3
    invoke-virtual {v0}, Lru/rustore/sdk/pay/model/ProductId;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    mul-int/lit8 v0, v0, 0x1f

    .line 8
    .line 9
    iget-object v1, p0, Lru/rustore/sdk/pay/model/Product;->type:Lru/rustore/sdk/pay/model/ProductType;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    add-int/2addr v1, v0

    .line 16
    mul-int/lit8 v1, v1, 0x1f

    .line 17
    .line 18
    iget-object v0, p0, Lru/rustore/sdk/pay/model/Product;->amountLabel:Lru/rustore/sdk/pay/model/AmountLabel;

    .line 19
    .line 20
    invoke-virtual {v0}, Lru/rustore/sdk/pay/model/AmountLabel;->hashCode()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    add-int/2addr v0, v1

    .line 25
    mul-int/lit8 v0, v0, 0x1f

    .line 26
    .line 27
    iget-object v1, p0, Lru/rustore/sdk/pay/model/Product;->price:Lru/rustore/sdk/pay/model/Price;

    .line 28
    .line 29
    const/4 v2, 0x0

    .line 30
    if-eqz v1, :cond_0

    .line 31
    .line 32
    invoke-virtual {v1}, Lru/rustore/sdk/pay/model/Price;->hashCode()I

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    const/4 v1, 0x0

    .line 38
    :goto_0
    add-int/2addr v0, v1

    .line 39
    mul-int/lit8 v0, v0, 0x1f

    .line 40
    .line 41
    iget-object v1, p0, Lru/rustore/sdk/pay/model/Product;->currency:Lru/rustore/sdk/pay/model/Currency;

    .line 42
    .line 43
    invoke-virtual {v1}, Lru/rustore/sdk/pay/model/Currency;->hashCode()I

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    add-int/2addr v1, v0

    .line 48
    mul-int/lit8 v1, v1, 0x1f

    .line 49
    .line 50
    iget-object v0, p0, Lru/rustore/sdk/pay/model/Product;->imageUrl:Lru/rustore/sdk/pay/model/Url;

    .line 51
    .line 52
    invoke-virtual {v0}, Lru/rustore/sdk/pay/model/Url;->hashCode()I

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    add-int/2addr v0, v1

    .line 57
    mul-int/lit8 v0, v0, 0x1f

    .line 58
    .line 59
    iget-object v1, p0, Lru/rustore/sdk/pay/model/Product;->promoImageUrl:Lru/rustore/sdk/pay/model/Url;

    .line 60
    .line 61
    if-eqz v1, :cond_1

    .line 62
    .line 63
    invoke-virtual {v1}, Lru/rustore/sdk/pay/model/Url;->hashCode()I

    .line 64
    .line 65
    .line 66
    move-result v1

    .line 67
    goto :goto_1

    .line 68
    :cond_1
    const/4 v1, 0x0

    .line 69
    :goto_1
    add-int/2addr v0, v1

    .line 70
    mul-int/lit8 v0, v0, 0x1f

    .line 71
    .line 72
    iget-object v1, p0, Lru/rustore/sdk/pay/model/Product;->title:Lru/rustore/sdk/pay/model/Title;

    .line 73
    .line 74
    invoke-virtual {v1}, Lru/rustore/sdk/pay/model/Title;->hashCode()I

    .line 75
    .line 76
    .line 77
    move-result v1

    .line 78
    add-int/2addr v1, v0

    .line 79
    mul-int/lit8 v1, v1, 0x1f

    .line 80
    .line 81
    iget-object v0, p0, Lru/rustore/sdk/pay/model/Product;->description:Lru/rustore/sdk/pay/model/Description;

    .line 82
    .line 83
    if-eqz v0, :cond_2

    .line 84
    .line 85
    invoke-virtual {v0}, Lru/rustore/sdk/pay/model/Description;->hashCode()I

    .line 86
    .line 87
    .line 88
    move-result v0

    .line 89
    goto :goto_2

    .line 90
    :cond_2
    const/4 v0, 0x0

    .line 91
    :goto_2
    add-int/2addr v1, v0

    .line 92
    mul-int/lit8 v1, v1, 0x1f

    .line 93
    .line 94
    iget-object v0, p0, Lru/rustore/sdk/pay/model/Product;->subscriptionInfo:Lru/rustore/sdk/pay/model/SubscriptionInfo;

    .line 95
    .line 96
    if-eqz v0, :cond_3

    .line 97
    .line 98
    invoke-virtual {v0}, Lru/rustore/sdk/pay/model/SubscriptionInfo;->hashCode()I

    .line 99
    .line 100
    .line 101
    move-result v2

    .line 102
    :cond_3
    add-int/2addr v1, v2

    .line 103
    return v1
.end method

.method public toString()Ljava/lang/String;
    .locals 4

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "Product("

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Ljava/lang/StringBuilder;

    .line 9
    .line 10
    const-string v2, "productId="

    .line 11
    .line 12
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    iget-object v2, p0, Lru/rustore/sdk/pay/model/Product;->productId:Lru/rustore/sdk/pay/model/ProductId;

    .line 16
    .line 17
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const-string v2, ", "

    .line 21
    .line 22
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    new-instance v1, Ljava/lang/StringBuilder;

    .line 33
    .line 34
    const-string v3, "type="

    .line 35
    .line 36
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    iget-object v3, p0, Lru/rustore/sdk/pay/model/Product;->type:Lru/rustore/sdk/pay/model/ProductType;

    .line 40
    .line 41
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    new-instance v1, Ljava/lang/StringBuilder;

    .line 55
    .line 56
    const-string v3, "amountLabel="

    .line 57
    .line 58
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    iget-object v3, p0, Lru/rustore/sdk/pay/model/Product;->amountLabel:Lru/rustore/sdk/pay/model/AmountLabel;

    .line 62
    .line 63
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    new-instance v1, Ljava/lang/StringBuilder;

    .line 77
    .line 78
    const-string v3, "price="

    .line 79
    .line 80
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    iget-object v3, p0, Lru/rustore/sdk/pay/model/Product;->price:Lru/rustore/sdk/pay/model/Price;

    .line 84
    .line 85
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    new-instance v1, Ljava/lang/StringBuilder;

    .line 99
    .line 100
    const-string v3, "currency="

    .line 101
    .line 102
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    iget-object v3, p0, Lru/rustore/sdk/pay/model/Product;->currency:Lru/rustore/sdk/pay/model/Currency;

    .line 106
    .line 107
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v1

    .line 117
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    new-instance v1, Ljava/lang/StringBuilder;

    .line 121
    .line 122
    const-string v3, "imageUrl="

    .line 123
    .line 124
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    iget-object v3, p0, Lru/rustore/sdk/pay/model/Product;->imageUrl:Lru/rustore/sdk/pay/model/Url;

    .line 128
    .line 129
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 130
    .line 131
    .line 132
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 133
    .line 134
    .line 135
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v1

    .line 139
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 140
    .line 141
    .line 142
    new-instance v1, Ljava/lang/StringBuilder;

    .line 143
    .line 144
    const-string v3, "promoImageUrl="

    .line 145
    .line 146
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 147
    .line 148
    .line 149
    iget-object v3, p0, Lru/rustore/sdk/pay/model/Product;->promoImageUrl:Lru/rustore/sdk/pay/model/Url;

    .line 150
    .line 151
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 152
    .line 153
    .line 154
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 155
    .line 156
    .line 157
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object v1

    .line 161
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 162
    .line 163
    .line 164
    new-instance v1, Ljava/lang/StringBuilder;

    .line 165
    .line 166
    const-string v3, "title="

    .line 167
    .line 168
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 169
    .line 170
    .line 171
    iget-object v3, p0, Lru/rustore/sdk/pay/model/Product;->title:Lru/rustore/sdk/pay/model/Title;

    .line 172
    .line 173
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 174
    .line 175
    .line 176
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 177
    .line 178
    .line 179
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object v1

    .line 183
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 184
    .line 185
    .line 186
    new-instance v1, Ljava/lang/StringBuilder;

    .line 187
    .line 188
    const-string v2, "description=\'"

    .line 189
    .line 190
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 191
    .line 192
    .line 193
    iget-object v2, p0, Lru/rustore/sdk/pay/model/Product;->description:Lru/rustore/sdk/pay/model/Description;

    .line 194
    .line 195
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 196
    .line 197
    .line 198
    const-string v2, "\', "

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
    const-string v2, "subscriptionInfo="

    .line 213
    .line 214
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 215
    .line 216
    .line 217
    iget-object v2, p0, Lru/rustore/sdk/pay/model/Product;->subscriptionInfo:Lru/rustore/sdk/pay/model/SubscriptionInfo;

    .line 218
    .line 219
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 220
    .line 221
    .line 222
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 223
    .line 224
    .line 225
    move-result-object v1

    .line 226
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 227
    .line 228
    .line 229
    const-string v1, ")"

    .line 230
    .line 231
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 232
    .line 233
    .line 234
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 235
    .line 236
    .line 237
    move-result-object v0

    .line 238
    return-object v0
.end method
