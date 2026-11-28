.class public final Lru/rustore/sdk/pay/internal/wg;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/dh;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/dh;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/wg;->a:Lru/rustore/sdk/pay/internal/dh;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, Lru/rustore/sdk/pay/internal/ca;

    .line 2
    .line 3
    const-string v0, "purchaseWithMobilePhone"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/wg;->a:Lru/rustore/sdk/pay/internal/dh;

    .line 9
    .line 10
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/dh;->c:Lru/rustore/sdk/pay/internal/gt;

    .line 11
    .line 12
    iget-object v1, p1, Lru/rustore/sdk/pay/internal/ca;->d:Lru/rustore/sdk/pay/model/PurchaseType;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lru/rustore/sdk/pay/internal/gt;->a(Lru/rustore/sdk/pay/model/PurchaseType;)V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/wg;->a:Lru/rustore/sdk/pay/internal/dh;

    .line 18
    .line 19
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/dh;->e:Lru/rustore/sdk/pay/internal/zp;

    .line 20
    .line 21
    sget-object v1, Lru/rustore/sdk/pay/internal/vc$b;->a:Lru/rustore/sdk/pay/internal/vc$b;

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Lru/rustore/sdk/pay/internal/zp;->a(Lru/rustore/sdk/pay/internal/vc;)V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/wg;->a:Lru/rustore/sdk/pay/internal/dh;

    .line 27
    .line 28
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/dh;->g:Lru/rustore/sdk/pay/internal/eh;

    .line 29
    .line 30
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/ca;->a:Lru/rustore/sdk/pay/model/Url;

    .line 31
    .line 32
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    .line 34
    .line 35
    const-string v1, "redirectUrl"

    .line 36
    .line 37
    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/eh;->a:Lru/rustore/sdk/pay/internal/an;

    .line 41
    .line 42
    invoke-virtual {v0, p1}, Lru/rustore/sdk/pay/internal/an;->a(Lru/rustore/sdk/pay/model/Url;)V

    .line 43
    .line 44
    .line 45
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 46
    .line 47
    return-object p1
.end method
