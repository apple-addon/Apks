.class public final Lru/rustore/sdk/pay/internal/nl;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/v72;


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Lru/rustore/sdk/pay/model/PurchaseId;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lru/rustore/sdk/pay/model/PurchaseId;)V
    .locals 1

    .line 1
    const-string v0, "bindingId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "purchaseId"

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
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/nl;->a:Ljava/lang/String;

    .line 15
    .line 16
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/nl;->b:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Class;)Lׅ/s72;
    .locals 2

    const-string v0, "modelClass"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    new-instance p1, Lru/rustore/sdk/pay/internal/ml;

    iget-object v0, p0, Lru/rustore/sdk/pay/internal/nl;->a:Ljava/lang/String;

    iget-object v1, p0, Lru/rustore/sdk/pay/internal/nl;->b:Lru/rustore/sdk/pay/model/PurchaseId;

    invoke-direct {p1, v0, v1}, Lru/rustore/sdk/pay/internal/ml;-><init>(Ljava/lang/String;Lru/rustore/sdk/pay/model/PurchaseId;)V

    return-object p1
.end method

.method public final bridge synthetic create(Ljava/lang/Class;Lׅ/op;)Lׅ/s72;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lׅ/cz0;->В(Lׅ/v72;Ljava/lang/Class;Lׅ/op;)Lׅ/s72;

    move-result-object p1

    return-object p1
.end method

.method public final bridge synthetic create(Lkotlin/reflect/KClass;Lׅ/op;)Lׅ/s72;
    .locals 0

    .line 2
    invoke-static {p0, p1, p2}, Lׅ/cz0;->B(Lׅ/v72;Lkotlin/reflect/KClass;Lׅ/op;)Lׅ/s72;

    move-result-object p1

    return-object p1
.end method
