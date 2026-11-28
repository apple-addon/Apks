.class public final Lru/rustore/sdk/pay/internal/va;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final a:Lru/rustore/sdk/pay/internal/zb;

.field public final b:Lru/rustore/sdk/pay/internal/r5;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/zb;Lru/rustore/sdk/pay/internal/r5;)V
    .locals 1

    .line 1
    const-string v0, "paymentMethodsDeserializer"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "discountDeserializer"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/va;->a:Lru/rustore/sdk/pay/internal/zb;

    .line 15
    .line 16
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/va;->b:Lru/rustore/sdk/pay/internal/r5;

    .line 17
    .line 18
    return-void
.end method
