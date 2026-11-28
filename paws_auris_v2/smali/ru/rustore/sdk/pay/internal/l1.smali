.class public final Lru/rustore/sdk/pay/internal/l1;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/h1;

.field public final synthetic b:Lru/rustore/sdk/pay/internal/n9;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/h1;Lru/rustore/sdk/pay/internal/n9;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/l1;->a:Lru/rustore/sdk/pay/internal/h1;

    .line 2
    .line 3
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/l1;->b:Lru/rustore/sdk/pay/internal/n9;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/l1;->a:Lru/rustore/sdk/pay/internal/h1;

    .line 2
    .line 3
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/h1;->h:Lru/rustore/sdk/pay/internal/j9;

    .line 4
    .line 5
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/l1;->b:Lru/rustore/sdk/pay/internal/n9;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    invoke-static {v1}, Lru/rustore/sdk/pay/internal/j9;->a(Lru/rustore/sdk/pay/internal/n9;)Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaymentNetworkException;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    throw v0
.end method
