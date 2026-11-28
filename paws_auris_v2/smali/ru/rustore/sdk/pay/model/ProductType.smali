.class public final enum Lru/rustore/sdk/pay/model/ProductType;
.super Ljava/lang/Enum;
.source "_"


# static fields
.field private static final synthetic $VALUES:[Lru/rustore/sdk/pay/model/ProductType;

.field public static final enum CONSUMABLE_PRODUCT:Lru/rustore/sdk/pay/model/ProductType;

.field public static final enum NON_CONSUMABLE_PRODUCT:Lru/rustore/sdk/pay/model/ProductType;

.field public static final enum SUBSCRIPTION:Lru/rustore/sdk/pay/model/ProductType;


# direct methods
.method private static final synthetic $values()[Lru/rustore/sdk/pay/model/ProductType;
    .locals 3

    .line 1
    const/4 v0, 0x3

    .line 2
    new-array v0, v0, [Lru/rustore/sdk/pay/model/ProductType;

    .line 3
    .line 4
    sget-object v1, Lru/rustore/sdk/pay/model/ProductType;->NON_CONSUMABLE_PRODUCT:Lru/rustore/sdk/pay/model/ProductType;

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    aput-object v1, v0, v2

    .line 8
    .line 9
    sget-object v1, Lru/rustore/sdk/pay/model/ProductType;->CONSUMABLE_PRODUCT:Lru/rustore/sdk/pay/model/ProductType;

    .line 10
    .line 11
    const/4 v2, 0x1

    .line 12
    aput-object v1, v0, v2

    .line 13
    .line 14
    sget-object v1, Lru/rustore/sdk/pay/model/ProductType;->SUBSCRIPTION:Lru/rustore/sdk/pay/model/ProductType;

    .line 15
    .line 16
    const/4 v2, 0x2

    .line 17
    aput-object v1, v0, v2

    .line 18
    .line 19
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lru/rustore/sdk/pay/model/ProductType;

    .line 2
    .line 3
    const-string v1, "NON_CONSUMABLE_PRODUCT"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lru/rustore/sdk/pay/model/ProductType;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lru/rustore/sdk/pay/model/ProductType;->NON_CONSUMABLE_PRODUCT:Lru/rustore/sdk/pay/model/ProductType;

    .line 10
    .line 11
    new-instance v0, Lru/rustore/sdk/pay/model/ProductType;

    .line 12
    .line 13
    const-string v1, "CONSUMABLE_PRODUCT"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2}, Lru/rustore/sdk/pay/model/ProductType;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lru/rustore/sdk/pay/model/ProductType;->CONSUMABLE_PRODUCT:Lru/rustore/sdk/pay/model/ProductType;

    .line 20
    .line 21
    new-instance v0, Lru/rustore/sdk/pay/model/ProductType;

    .line 22
    .line 23
    const-string v1, "SUBSCRIPTION"

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2}, Lru/rustore/sdk/pay/model/ProductType;-><init>(Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    sput-object v0, Lru/rustore/sdk/pay/model/ProductType;->SUBSCRIPTION:Lru/rustore/sdk/pay/model/ProductType;

    .line 30
    .line 31
    invoke-static {}, Lru/rustore/sdk/pay/model/ProductType;->$values()[Lru/rustore/sdk/pay/model/ProductType;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    sput-object v0, Lru/rustore/sdk/pay/model/ProductType;->$VALUES:[Lru/rustore/sdk/pay/model/ProductType;

    .line 36
    .line 37
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lru/rustore/sdk/pay/model/ProductType;
    .locals 1

    .line 1
    const-class v0, Lru/rustore/sdk/pay/model/ProductType;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lru/rustore/sdk/pay/model/ProductType;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lru/rustore/sdk/pay/model/ProductType;
    .locals 1

    .line 1
    sget-object v0, Lru/rustore/sdk/pay/model/ProductType;->$VALUES:[Lru/rustore/sdk/pay/model/ProductType;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lru/rustore/sdk/pay/model/ProductType;

    .line 8
    .line 9
    return-object v0
.end method
