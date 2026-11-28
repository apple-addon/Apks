.class public final Lru/rustore/sdk/pay/internal/jl;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final a:Lru/rustore/sdk/pay/internal/uc;

.field public final b:Lru/rustore/sdk/pay/internal/n;

.field public final c:Lru/rustore/sdk/pay/internal/mi;

.field public final d:Lru/rustore/sdk/pay/internal/r9;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/uc;Lru/rustore/sdk/pay/internal/n;Lru/rustore/sdk/pay/internal/mi;Lru/rustore/sdk/pay/internal/r9;)V
    .locals 1

    .line 1
    const-string v0, "paymentRepository"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "activePurchaseStateRepository"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "purchaseEventRepository"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "logger"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 22
    .line 23
    .line 24
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/jl;->a:Lru/rustore/sdk/pay/internal/uc;

    .line 25
    .line 26
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/jl;->b:Lru/rustore/sdk/pay/internal/n;

    .line 27
    .line 28
    iput-object p3, p0, Lru/rustore/sdk/pay/internal/jl;->c:Lru/rustore/sdk/pay/internal/mi;

    .line 29
    .line 30
    iput-object p4, p0, Lru/rustore/sdk/pay/internal/jl;->d:Lru/rustore/sdk/pay/internal/r9;

    .line 31
    .line 32
    return-void
.end method
