.class public final Lru/rustore/sdk/pay/internal/ah;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/dh;

.field public final synthetic b:Lru/rustore/sdk/pay/model/ProductType;

.field public final synthetic c:Lru/rustore/sdk/pay/model/InvoiceId;

.field public final synthetic d:Lru/rustore/sdk/pay/model/PurchaseId;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/dh;Lru/rustore/sdk/pay/model/ProductType;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/PurchaseId;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/ah;->a:Lru/rustore/sdk/pay/internal/dh;

    .line 2
    .line 3
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/ah;->b:Lru/rustore/sdk/pay/model/ProductType;

    .line 4
    .line 5
    iput-object p3, p0, Lru/rustore/sdk/pay/internal/ah;->c:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 6
    .line 7
    iput-object p4, p0, Lru/rustore/sdk/pay/internal/ah;->d:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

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
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/ah;->a:Lru/rustore/sdk/pay/internal/dh;

    .line 9
    .line 10
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/dh;->h:Lru/rustore/sdk/pay/internal/sf;

    .line 11
    .line 12
    iget-object v1, p1, Lru/rustore/sdk/pay/internal/ca;->d:Lru/rustore/sdk/pay/model/PurchaseType;

    .line 13
    .line 14
    iget-object v2, p0, Lru/rustore/sdk/pay/internal/ah;->b:Lru/rustore/sdk/pay/model/ProductType;

    .line 15
    .line 16
    invoke-static {v2}, Lru/rustore/sdk/pay/internal/s;->a(Lru/rustore/sdk/pay/model/ProductType;)Lru/rustore/sdk/pay/internal/t;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    iget-object v3, p0, Lru/rustore/sdk/pay/internal/ah;->c:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 21
    .line 22
    iget-object v4, p0, Lru/rustore/sdk/pay/internal/ah;->d:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 23
    .line 24
    invoke-virtual {v0, v1, v2, v3, v4}, Lru/rustore/sdk/pay/internal/sf;->a(Lru/rustore/sdk/pay/model/PurchaseType;Lru/rustore/sdk/pay/internal/t;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/PurchaseId;)V

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/ah;->a:Lru/rustore/sdk/pay/internal/dh;

    .line 28
    .line 29
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/dh;->d:Lru/rustore/sdk/pay/internal/mt;

    .line 30
    .line 31
    iget-object v1, p1, Lru/rustore/sdk/pay/internal/ca;->d:Lru/rustore/sdk/pay/model/PurchaseType;

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Lru/rustore/sdk/pay/internal/mt;->a(Lru/rustore/sdk/pay/model/PurchaseType;)V

    .line 34
    .line 35
    .line 36
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/ah;->a:Lru/rustore/sdk/pay/internal/dh;

    .line 37
    .line 38
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/dh;->e:Lru/rustore/sdk/pay/internal/zp;

    .line 39
    .line 40
    sget-object v1, Lru/rustore/sdk/pay/internal/vc$b;->a:Lru/rustore/sdk/pay/internal/vc$b;

    .line 41
    .line 42
    invoke-virtual {v0, v1}, Lru/rustore/sdk/pay/internal/zp;->a(Lru/rustore/sdk/pay/internal/vc;)V

    .line 43
    .line 44
    .line 45
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/ah;->a:Lru/rustore/sdk/pay/internal/dh;

    .line 46
    .line 47
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/dh;->g:Lru/rustore/sdk/pay/internal/eh;

    .line 48
    .line 49
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/ca;->a:Lru/rustore/sdk/pay/model/Url;

    .line 50
    .line 51
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 52
    .line 53
    .line 54
    const-string v1, "redirectUrl"

    .line 55
    .line 56
    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/eh;->a:Lru/rustore/sdk/pay/internal/an;

    .line 60
    .line 61
    invoke-virtual {v0, p1}, Lru/rustore/sdk/pay/internal/an;->a(Lru/rustore/sdk/pay/model/Url;)V

    .line 62
    .line 63
    .line 64
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 65
    .line 66
    return-object p1
.end method
