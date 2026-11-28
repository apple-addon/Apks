.class public final Lru/rustore/sdk/pay/internal/sj;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final a:Lru/rustore/sdk/pay/internal/oj;

.field public final b:Lru/rustore/sdk/pay/internal/ae;

.field public final c:Lru/rustore/sdk/pay/internal/f1;

.field public final d:Lru/rustore/sdk/pay/internal/xq;

.field public final e:Lru/rustore/sdk/pay/internal/r9;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/oj;Lru/rustore/sdk/pay/internal/ae;Lru/rustore/sdk/pay/internal/f1;Lru/rustore/sdk/pay/internal/xq;Lru/rustore/sdk/pay/internal/r9;)V
    .locals 1

    .line 1
    const-string v0, "dataSource"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "productPurchaseStatusMapper"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "applicationPurchaseStatusMapper"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "subscriptionPurchaseStatusMapper"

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
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/sj;->a:Lru/rustore/sdk/pay/internal/oj;

    .line 30
    .line 31
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/sj;->b:Lru/rustore/sdk/pay/internal/ae;

    .line 32
    .line 33
    iput-object p3, p0, Lru/rustore/sdk/pay/internal/sj;->c:Lru/rustore/sdk/pay/internal/f1;

    .line 34
    .line 35
    iput-object p4, p0, Lru/rustore/sdk/pay/internal/sj;->d:Lru/rustore/sdk/pay/internal/xq;

    .line 36
    .line 37
    iput-object p5, p0, Lru/rustore/sdk/pay/internal/sj;->e:Lru/rustore/sdk/pay/internal/r9;

    .line 38
    .line 39
    return-void
.end method
