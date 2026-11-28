.class public final Lru/rustore/sdk/pay/internal/em;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/v72;


# instance fields
.field public final a:Lru/rustore/sdk/pay/model/PurchaseId;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/model/PurchaseId;)V
    .locals 1

    .line 1
    const-string v0, "purchaseId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/em;->a:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Class;)Lׅ/s72;
    .locals 1

    const-string v0, "modelClass"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    new-instance p1, Lru/rustore/sdk/pay/internal/dm;

    iget-object v0, p0, Lru/rustore/sdk/pay/internal/em;->a:Lru/rustore/sdk/pay/model/PurchaseId;

    invoke-direct {p1, v0}, Lru/rustore/sdk/pay/internal/dm;-><init>(Lru/rustore/sdk/pay/model/PurchaseId;)V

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
