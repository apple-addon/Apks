.class public final Lru/rustore/sdk/pay/internal/od;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final a:Lru/rustore/sdk/pay/model/ConsoleApplicationId;

.field public final b:Lru/rustore/sdk/pay/internal/y9;

.field public final c:Lru/rustore/sdk/pay/internal/fd;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/model/ConsoleApplicationId;Lru/rustore/sdk/pay/internal/y9;Lru/rustore/sdk/pay/internal/fd;)V
    .locals 1

    .line 1
    const-string v0, "requestFactory"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "productCatalogGatewayHostProvider"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/od;->a:Lru/rustore/sdk/pay/model/ConsoleApplicationId;

    .line 15
    .line 16
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/od;->b:Lru/rustore/sdk/pay/internal/y9;

    .line 17
    .line 18
    iput-object p3, p0, Lru/rustore/sdk/pay/internal/od;->c:Lru/rustore/sdk/pay/internal/fd;

    .line 19
    .line 20
    return-void
.end method
