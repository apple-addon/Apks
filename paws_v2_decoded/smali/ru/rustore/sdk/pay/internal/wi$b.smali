.class public final Lru/rustore/sdk/pay/internal/wi$b;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lru/rustore/sdk/pay/internal/wi;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lru/rustore/sdk/pay/internal/wi;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field public final a:Lru/rustore/sdk/pay/model/Url;

.field public final b:Lru/rustore/sdk/pay/model/Title;

.field public final c:Lru/rustore/sdk/pay/model/AmountLabel;

.field public final d:Lru/rustore/sdk/pay/model/SubscriptionPurchaseStatus;

.field public final e:Lru/rustore/sdk/pay/model/Quantity;

.field public final f:Lru/rustore/sdk/pay/model/Price;

.field public final g:Lru/rustore/sdk/pay/model/Price;

.field public final h:Ljava/util/ArrayList;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/model/Url;Lru/rustore/sdk/pay/model/Title;Lru/rustore/sdk/pay/model/AmountLabel;Lru/rustore/sdk/pay/model/SubscriptionPurchaseStatus;Lru/rustore/sdk/pay/model/Quantity;Lru/rustore/sdk/pay/model/Price;Lru/rustore/sdk/pay/model/Price;Ljava/util/ArrayList;)V
    .locals 1

    .line 1
    const-string v0, "icon"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "title"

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
    const-string v0, "status"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "quantity"

    .line 22
    .line 23
    invoke-static {p5, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string v0, "originalPrice"

    .line 27
    .line 28
    invoke-static {p6, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const-string v0, "totalPrice"

    .line 32
    .line 33
    invoke-static {p7, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    const-string v0, "subscriptionTariffs"

    .line 37
    .line 38
    invoke-static {p8, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 42
    .line 43
    .line 44
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/wi$b;->a:Lru/rustore/sdk/pay/model/Url;

    .line 45
    .line 46
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/wi$b;->b:Lru/rustore/sdk/pay/model/Title;

    .line 47
    .line 48
    iput-object p3, p0, Lru/rustore/sdk/pay/internal/wi$b;->c:Lru/rustore/sdk/pay/model/AmountLabel;

    .line 49
    .line 50
    iput-object p4, p0, Lru/rustore/sdk/pay/internal/wi$b;->d:Lru/rustore/sdk/pay/model/SubscriptionPurchaseStatus;

    .line 51
    .line 52
    iput-object p5, p0, Lru/rustore/sdk/pay/internal/wi$b;->e:Lru/rustore/sdk/pay/model/Quantity;

    .line 53
    .line 54
    iput-object p6, p0, Lru/rustore/sdk/pay/internal/wi$b;->f:Lru/rustore/sdk/pay/model/Price;

    .line 55
    .line 56
    iput-object p7, p0, Lru/rustore/sdk/pay/internal/wi$b;->g:Lru/rustore/sdk/pay/model/Price;

    .line 57
    .line 58
    iput-object p8, p0, Lru/rustore/sdk/pay/internal/wi$b;->h:Ljava/util/ArrayList;

    .line 59
    .line 60
    return-void
.end method


# virtual methods
.method public final a()Lru/rustore/sdk/pay/model/Price;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/wi$b;->g:Lru/rustore/sdk/pay/model/Price;

    .line 2
    .line 3
    return-object v0
.end method

.method public final b()Lru/rustore/sdk/pay/model/Price;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/wi$b;->f:Lru/rustore/sdk/pay/model/Price;

    .line 2
    .line 3
    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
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
    instance-of v1, p1, Lru/rustore/sdk/pay/internal/wi$b;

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
    check-cast p1, Lru/rustore/sdk/pay/internal/wi$b;

    .line 12
    .line 13
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/wi$b;->a:Lru/rustore/sdk/pay/model/Url;

    .line 14
    .line 15
    iget-object v3, p1, Lru/rustore/sdk/pay/internal/wi$b;->a:Lru/rustore/sdk/pay/model/Url;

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
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/wi$b;->b:Lru/rustore/sdk/pay/model/Title;

    .line 25
    .line 26
    iget-object v3, p1, Lru/rustore/sdk/pay/internal/wi$b;->b:Lru/rustore/sdk/pay/model/Title;

    .line 27
    .line 28
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-nez v1, :cond_3

    .line 33
    .line 34
    return v2

    .line 35
    :cond_3
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/wi$b;->c:Lru/rustore/sdk/pay/model/AmountLabel;

    .line 36
    .line 37
    iget-object v3, p1, Lru/rustore/sdk/pay/internal/wi$b;->c:Lru/rustore/sdk/pay/model/AmountLabel;

    .line 38
    .line 39
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-nez v1, :cond_4

    .line 44
    .line 45
    return v2

    .line 46
    :cond_4
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/wi$b;->d:Lru/rustore/sdk/pay/model/SubscriptionPurchaseStatus;

    .line 47
    .line 48
    iget-object v3, p1, Lru/rustore/sdk/pay/internal/wi$b;->d:Lru/rustore/sdk/pay/model/SubscriptionPurchaseStatus;

    .line 49
    .line 50
    if-eq v1, v3, :cond_5

    .line 51
    .line 52
    return v2

    .line 53
    :cond_5
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/wi$b;->e:Lru/rustore/sdk/pay/model/Quantity;

    .line 54
    .line 55
    iget-object v3, p1, Lru/rustore/sdk/pay/internal/wi$b;->e:Lru/rustore/sdk/pay/model/Quantity;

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
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/wi$b;->f:Lru/rustore/sdk/pay/model/Price;

    .line 65
    .line 66
    iget-object v3, p1, Lru/rustore/sdk/pay/internal/wi$b;->f:Lru/rustore/sdk/pay/model/Price;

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
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/wi$b;->g:Lru/rustore/sdk/pay/model/Price;

    .line 76
    .line 77
    iget-object v3, p1, Lru/rustore/sdk/pay/internal/wi$b;->g:Lru/rustore/sdk/pay/model/Price;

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
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/wi$b;->h:Ljava/util/ArrayList;

    .line 87
    .line 88
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/wi$b;->h:Ljava/util/ArrayList;

    .line 89
    .line 90
    invoke-static {v1, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result p1

    .line 94
    if-nez p1, :cond_9

    .line 95
    .line 96
    return v2

    .line 97
    :cond_9
    return v0
.end method

.method public final getAmountLabel()Lru/rustore/sdk/pay/model/AmountLabel;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/wi$b;->c:Lru/rustore/sdk/pay/model/AmountLabel;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getIcon()Lru/rustore/sdk/pay/model/Url;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/wi$b;->a:Lru/rustore/sdk/pay/model/Url;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getQuantity()Lru/rustore/sdk/pay/model/Quantity;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/wi$b;->e:Lru/rustore/sdk/pay/model/Quantity;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getTitle()Lru/rustore/sdk/pay/model/Title;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/wi$b;->b:Lru/rustore/sdk/pay/model/Title;

    .line 2
    .line 3
    return-object v0
.end method

.method public final hashCode()I
    .locals 2

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/wi$b;->a:Lru/rustore/sdk/pay/model/Url;

    .line 2
    .line 3
    invoke-virtual {v0}, Lru/rustore/sdk/pay/model/Url;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    mul-int/lit8 v0, v0, 0x1f

    .line 8
    .line 9
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/wi$b;->b:Lru/rustore/sdk/pay/model/Title;

    .line 10
    .line 11
    invoke-virtual {v1}, Lru/rustore/sdk/pay/model/Title;->hashCode()I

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
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/wi$b;->c:Lru/rustore/sdk/pay/model/AmountLabel;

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
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/wi$b;->d:Lru/rustore/sdk/pay/model/SubscriptionPurchaseStatus;

    .line 28
    .line 29
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    add-int/2addr v1, v0

    .line 34
    mul-int/lit8 v1, v1, 0x1f

    .line 35
    .line 36
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/wi$b;->e:Lru/rustore/sdk/pay/model/Quantity;

    .line 37
    .line 38
    invoke-virtual {v0}, Lru/rustore/sdk/pay/model/Quantity;->hashCode()I

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    add-int/2addr v0, v1

    .line 43
    mul-int/lit8 v0, v0, 0x1f

    .line 44
    .line 45
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/wi$b;->f:Lru/rustore/sdk/pay/model/Price;

    .line 46
    .line 47
    invoke-virtual {v1}, Lru/rustore/sdk/pay/model/Price;->hashCode()I

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    add-int/2addr v1, v0

    .line 52
    mul-int/lit8 v1, v1, 0x1f

    .line 53
    .line 54
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/wi$b;->g:Lru/rustore/sdk/pay/model/Price;

    .line 55
    .line 56
    invoke-virtual {v0}, Lru/rustore/sdk/pay/model/Price;->hashCode()I

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    add-int/2addr v0, v1

    .line 61
    mul-int/lit8 v0, v0, 0x1f

    .line 62
    .line 63
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/wi$b;->h:Ljava/util/ArrayList;

    .line 64
    .line 65
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 66
    .line 67
    .line 68
    move-result v1

    .line 69
    add-int/2addr v1, v0

    .line 70
    return v1
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "SubscriptionInfo(icon="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/wi$b;->a:Lru/rustore/sdk/pay/model/Url;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, ", title="

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/wi$b;->b:Lru/rustore/sdk/pay/model/Title;

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v1, ", amountLabel="

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/wi$b;->c:Lru/rustore/sdk/pay/model/AmountLabel;

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v1, ", status="

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/wi$b;->d:Lru/rustore/sdk/pay/model/SubscriptionPurchaseStatus;

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string v1, ", quantity="

    .line 44
    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/wi$b;->e:Lru/rustore/sdk/pay/model/Quantity;

    .line 49
    .line 50
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    const-string v1, ", originalPrice="

    .line 54
    .line 55
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/wi$b;->f:Lru/rustore/sdk/pay/model/Price;

    .line 59
    .line 60
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    const-string v1, ", totalPrice="

    .line 64
    .line 65
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/wi$b;->g:Lru/rustore/sdk/pay/model/Price;

    .line 69
    .line 70
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    const-string v1, ", subscriptionTariffs="

    .line 74
    .line 75
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/wi$b;->h:Ljava/util/ArrayList;

    .line 79
    .line 80
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    const/16 v1, 0x29

    .line 84
    .line 85
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    return-object v0
.end method
