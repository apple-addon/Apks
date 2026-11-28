.class public final Lru/rustore/sdk/pay/internal/oh;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/gh;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/gh;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/oh;->a:Lru/rustore/sdk/pay/internal/gh;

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
    .locals 4

    .line 1
    check-cast p1, Lru/rustore/sdk/pay/internal/v0;

    .line 2
    .line 3
    const-string v0, "applicationPurchase"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/oh;->a:Lru/rustore/sdk/pay/internal/gh;

    .line 9
    .line 10
    iget-object v1, p1, Lru/rustore/sdk/pay/internal/v0;->a:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 11
    .line 12
    iget-object v2, p1, Lru/rustore/sdk/pay/internal/v0;->b:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 13
    .line 14
    sget-object v3, Lru/rustore/sdk/pay/internal/gh;->h:Ljava/util/Set;

    .line 15
    .line 16
    new-instance v3, Lru/rustore/sdk/pay/internal/ki$c;

    .line 17
    .line 18
    invoke-direct {v3, v1, v2}, Lru/rustore/sdk/pay/internal/ki$c;-><init>(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/InvoiceId;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/gh;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 22
    .line 23
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->Y1:Lkotlin/Lazy;

    .line 24
    .line 25
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    check-cast v0, Lru/rustore/sdk/pay/internal/mi;

    .line 30
    .line 31
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    .line 33
    .line 34
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/mi;->a:Lru/rustore/sdk/pay/internal/li;

    .line 35
    .line 36
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 37
    .line 38
    .line 39
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/li;->a:Lru/rustore/sdk/reactive/subject/MutableSubject;

    .line 40
    .line 41
    invoke-virtual {v0, v3}, Lru/rustore/sdk/reactive/subject/MutableSubject;->emit(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/oh;->a:Lru/rustore/sdk/pay/internal/gh;

    .line 45
    .line 46
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/gh;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 47
    .line 48
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->R2:Lkotlin/Lazy;

    .line 49
    .line 50
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    check-cast v0, Lru/rustore/sdk/pay/internal/m7;

    .line 55
    .line 56
    iget-object v1, p1, Lru/rustore/sdk/pay/internal/v0;->a:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 57
    .line 58
    invoke-virtual {v0, v1}, Lru/rustore/sdk/pay/internal/m7;->a(Lru/rustore/sdk/pay/model/PurchaseId;)Lru/rustore/sdk/reactive/single/Single;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    new-instance v1, Lru/rustore/sdk/pay/internal/nh;

    .line 63
    .line 64
    invoke-direct {v1, p1}, Lru/rustore/sdk/pay/internal/nh;-><init>(Lru/rustore/sdk/pay/internal/v0;)V

    .line 65
    .line 66
    .line 67
    invoke-static {v0, v1}, Lru/rustore/sdk/reactive/single/SingleMapKt;->map(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    return-object p1
.end method
