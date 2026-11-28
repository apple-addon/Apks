.class public final Lru/rustore/sdk/pay/internal/mt;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final a:Lru/rustore/sdk/pay/internal/zd;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/zd;)V
    .locals 1

    .line 1
    const-string v0, "repository"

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
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/mt;->a:Lru/rustore/sdk/pay/internal/zd;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a(Lru/rustore/sdk/pay/model/PurchaseType;)V
    .locals 3

    .line 1
    const-string v0, "purchaseType"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/mt;->a:Lru/rustore/sdk/pay/internal/zd;

    .line 7
    .line 8
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/zd;->b:Lru/rustore/sdk/pay/internal/a4;

    .line 9
    .line 10
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/a4;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    const/16 v2, 0x1ef

    .line 16
    .line 17
    invoke-static {v0, p1, v1, v2}, Lru/rustore/sdk/pay/internal/rd;->a(Lru/rustore/sdk/pay/internal/rd;Lru/rustore/sdk/pay/model/PurchaseType;Lru/rustore/sdk/pay/internal/wi$a;I)Lru/rustore/sdk/pay/internal/rd;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/mt;->a:Lru/rustore/sdk/pay/internal/zd;

    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    .line 25
    .line 26
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/zd;->b:Lru/rustore/sdk/pay/internal/a4;

    .line 27
    .line 28
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    .line 30
    .line 31
    iput-object p1, v0, Lru/rustore/sdk/pay/internal/a4;->a:Lru/rustore/sdk/pay/internal/rd;

    .line 32
    .line 33
    :cond_0
    return-void
.end method
