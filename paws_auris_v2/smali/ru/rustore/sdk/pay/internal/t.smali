.class public final enum Lru/rustore/sdk/pay/internal/t;
.super Ljava/lang/Enum;
.source "_"


# static fields
.field public static final enum b:Lru/rustore/sdk/pay/internal/t;

.field public static final enum c:Lru/rustore/sdk/pay/internal/t;

.field public static final enum d:Lru/rustore/sdk/pay/internal/t;

.field public static final enum e:Lru/rustore/sdk/pay/internal/t;

.field public static final synthetic f:[Lru/rustore/sdk/pay/internal/t;


# instance fields
.field public final a:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 10

    .line 1
    new-instance v0, Lru/rustore/sdk/pay/internal/t;

    .line 2
    .line 3
    const-string v1, "CONSUMABLE_PRODUCT"

    .line 4
    .line 5
    const-string v2, "0"

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-direct {v0, v1, v2, v3}, Lru/rustore/sdk/pay/internal/t;-><init>(Ljava/lang/String;Ljava/lang/String;I)V

    .line 9
    .line 10
    .line 11
    sput-object v0, Lru/rustore/sdk/pay/internal/t;->b:Lru/rustore/sdk/pay/internal/t;

    .line 12
    .line 13
    new-instance v1, Lru/rustore/sdk/pay/internal/t;

    .line 14
    .line 15
    const-string v2, "NON_CONSUMABLE_PRODUCT"

    .line 16
    .line 17
    const-string v4, "4"

    .line 18
    .line 19
    const/4 v5, 0x1

    .line 20
    invoke-direct {v1, v2, v4, v5}, Lru/rustore/sdk/pay/internal/t;-><init>(Ljava/lang/String;Ljava/lang/String;I)V

    .line 21
    .line 22
    .line 23
    sput-object v1, Lru/rustore/sdk/pay/internal/t;->c:Lru/rustore/sdk/pay/internal/t;

    .line 24
    .line 25
    new-instance v2, Lru/rustore/sdk/pay/internal/t;

    .line 26
    .line 27
    const-string v4, "APPLICATION"

    .line 28
    .line 29
    const-string v6, "1"

    .line 30
    .line 31
    const/4 v7, 0x2

    .line 32
    invoke-direct {v2, v4, v6, v7}, Lru/rustore/sdk/pay/internal/t;-><init>(Ljava/lang/String;Ljava/lang/String;I)V

    .line 33
    .line 34
    .line 35
    sput-object v2, Lru/rustore/sdk/pay/internal/t;->d:Lru/rustore/sdk/pay/internal/t;

    .line 36
    .line 37
    new-instance v4, Lru/rustore/sdk/pay/internal/t;

    .line 38
    .line 39
    const-string v6, "SUBSCRIPTION"

    .line 40
    .line 41
    const-string v8, "3"

    .line 42
    .line 43
    const/4 v9, 0x3

    .line 44
    invoke-direct {v4, v6, v8, v9}, Lru/rustore/sdk/pay/internal/t;-><init>(Ljava/lang/String;Ljava/lang/String;I)V

    .line 45
    .line 46
    .line 47
    sput-object v4, Lru/rustore/sdk/pay/internal/t;->e:Lru/rustore/sdk/pay/internal/t;

    .line 48
    .line 49
    const/4 v6, 0x4

    .line 50
    new-array v6, v6, [Lru/rustore/sdk/pay/internal/t;

    .line 51
    .line 52
    aput-object v0, v6, v3

    .line 53
    .line 54
    aput-object v1, v6, v5

    .line 55
    .line 56
    aput-object v2, v6, v7

    .line 57
    .line 58
    aput-object v4, v6, v9

    .line 59
    .line 60
    sput-object v6, Lru/rustore/sdk/pay/internal/t;->f:[Lru/rustore/sdk/pay/internal/t;

    .line 61
    .line 62
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/t;->a:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lru/rustore/sdk/pay/internal/t;
    .locals 1

    .line 1
    const-class v0, Lru/rustore/sdk/pay/internal/t;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lru/rustore/sdk/pay/internal/t;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lru/rustore/sdk/pay/internal/t;
    .locals 1

    .line 1
    sget-object v0, Lru/rustore/sdk/pay/internal/t;->f:[Lru/rustore/sdk/pay/internal/t;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lru/rustore/sdk/pay/internal/t;

    .line 8
    .line 9
    return-object v0
.end method
