.class public final Lru/rustore/sdk/pay/internal/ks;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final a:Lru/rustore/sdk/pay/internal/rs;

.field public final b:Lru/rustore/sdk/pay/internal/td;

.field public final c:Lru/rustore/sdk/pay/internal/vi;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/rs;Lru/rustore/sdk/pay/internal/td;Lru/rustore/sdk/pay/internal/vi;)V
    .locals 1

    .line 1
    const-string v0, "httpClient"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "productPurchaseDtoDeserializer"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "purchaseIdDtoDeserializer"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/ks;->a:Lru/rustore/sdk/pay/internal/rs;

    .line 20
    .line 21
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/ks;->b:Lru/rustore/sdk/pay/internal/td;

    .line 22
    .line 23
    iput-object p3, p0, Lru/rustore/sdk/pay/internal/ks;->c:Lru/rustore/sdk/pay/internal/vi;

    .line 24
    .line 25
    return-void
.end method
