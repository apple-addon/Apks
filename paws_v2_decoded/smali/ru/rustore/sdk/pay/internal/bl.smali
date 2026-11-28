.class public final Lru/rustore/sdk/pay/internal/bl;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final a:Lru/rustore/sdk/pay/internal/uc;

.field public final b:Lru/rustore/sdk/pay/internal/x1;

.field public final c:Lru/rustore/sdk/pay/internal/n;

.field public final d:Lru/rustore/sdk/pay/internal/mi;

.field public final e:Lru/rustore/sdk/pay/internal/r9;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/uc;Lru/rustore/sdk/pay/internal/x1;Lru/rustore/sdk/pay/internal/n;Lru/rustore/sdk/pay/internal/mi;Lru/rustore/sdk/pay/internal/r9;)V
    .locals 1

    .line 1
    const-string v0, "paymentRepository"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "backUrlRepository"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "activePurchaseStateRepository"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "purchaseEventRepository"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "logger"

    .line 22
    .line 23
    invoke-static {p5, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 27
    .line 28
    .line 29
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/bl;->a:Lru/rustore/sdk/pay/internal/uc;

    .line 30
    .line 31
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/bl;->b:Lru/rustore/sdk/pay/internal/x1;

    .line 32
    .line 33
    iput-object p3, p0, Lru/rustore/sdk/pay/internal/bl;->c:Lru/rustore/sdk/pay/internal/n;

    .line 34
    .line 35
    iput-object p4, p0, Lru/rustore/sdk/pay/internal/bl;->d:Lru/rustore/sdk/pay/internal/mi;

    .line 36
    .line 37
    iput-object p5, p0, Lru/rustore/sdk/pay/internal/bl;->e:Lru/rustore/sdk/pay/internal/r9;

    .line 38
    .line 39
    return-void
.end method
