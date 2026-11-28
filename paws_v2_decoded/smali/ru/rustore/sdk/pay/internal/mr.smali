.class public final Lru/rustore/sdk/pay/internal/mr;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/ur;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/ur;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/mr;->a:Lru/rustore/sdk/pay/internal/ur;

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
    check-cast p1, Lru/rustore/sdk/pay/internal/rd;

    .line 2
    .line 3
    const-string v0, "productPurchase"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/mr;->a:Lru/rustore/sdk/pay/internal/ur;

    .line 9
    .line 10
    iget-object v1, p1, Lru/rustore/sdk/pay/internal/rd;->c:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 11
    .line 12
    iget-object v2, p1, Lru/rustore/sdk/pay/internal/rd;->d:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 13
    .line 14
    new-instance v3, Lru/rustore/sdk/pay/internal/ki$c;

    .line 15
    .line 16
    invoke-direct {v3, v1, v2}, Lru/rustore/sdk/pay/internal/ki$c;-><init>(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/InvoiceId;)V

    .line 17
    .line 18
    .line 19
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/ur;->b:Lru/rustore/sdk/pay/internal/mi;

    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    .line 23
    .line 24
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/mi;->a:Lru/rustore/sdk/pay/internal/li;

    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    .line 28
    .line 29
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/li;->a:Lru/rustore/sdk/reactive/subject/MutableSubject;

    .line 30
    .line 31
    invoke-virtual {v0, v3}, Lru/rustore/sdk/reactive/subject/MutableSubject;->emit(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/mr;->a:Lru/rustore/sdk/pay/internal/ur;

    .line 35
    .line 36
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/ur;->a:Lru/rustore/sdk/pay/internal/m7;

    .line 37
    .line 38
    iget-object v1, p1, Lru/rustore/sdk/pay/internal/rd;->c:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Lru/rustore/sdk/pay/internal/m7;->a(Lru/rustore/sdk/pay/model/PurchaseId;)Lru/rustore/sdk/reactive/single/Single;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    new-instance v1, Lru/rustore/sdk/pay/internal/lr;

    .line 45
    .line 46
    invoke-direct {v1, p1}, Lru/rustore/sdk/pay/internal/lr;-><init>(Lru/rustore/sdk/pay/internal/rd;)V

    .line 47
    .line 48
    .line 49
    invoke-static {v0, v1}, Lru/rustore/sdk/reactive/single/SingleMapKt;->map(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    return-object p1
.end method
