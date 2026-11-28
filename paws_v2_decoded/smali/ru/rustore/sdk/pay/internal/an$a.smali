.class public final Lru/rustore/sdk/pay/internal/an$a;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lru/rustore/sdk/pay/internal/an;->a(Lru/rustore/sdk/pay/model/PurchaseId;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/an;

.field public final synthetic b:Lru/rustore/sdk/pay/internal/l2;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/an;Lru/rustore/sdk/pay/internal/l2;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/an$a;->a:Lru/rustore/sdk/pay/internal/an;

    .line 2
    .line 3
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/an$a;->b:Lru/rustore/sdk/pay/internal/l2;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    check-cast p1, Lׅ/c70;

    .line 2
    .line 3
    const-string v0, "transaction"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/an$a;->a:Lru/rustore/sdk/pay/internal/an;

    .line 9
    .line 10
    invoke-static {v0, p1}, Lru/rustore/sdk/pay/internal/an;->a(Lru/rustore/sdk/pay/internal/an;Lׅ/c70;)V

    .line 11
    .line 12
    .line 13
    sget v0, Lru/rustore/sdk/pay/R$id;->sdk_pay_pay_container:I

    .line 14
    .line 15
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/an$a;->b:Lru/rustore/sdk/pay/internal/l2;

    .line 16
    .line 17
    const-string v2, "l2"

    .line 18
    .line 19
    const/4 v3, 0x1

    .line 20
    invoke-virtual {p1, v0, v1, v2, v3}, Lׅ/c70;->А(ILandroidx/fragment/app/B;Ljava/lang/String;I)V

    .line 21
    .line 22
    .line 23
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 24
    .line 25
    return-object p1
.end method
