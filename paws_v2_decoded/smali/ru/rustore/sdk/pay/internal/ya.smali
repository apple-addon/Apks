.class public final Lru/rustore/sdk/pay/internal/ya;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/wa;

.field public final synthetic b:Lru/rustore/sdk/pay/model/PurchaseId;

.field public final synthetic c:Lru/rustore/sdk/pay/model/SdkTheme;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/wa;Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/SdkTheme;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/ya;->a:Lru/rustore/sdk/pay/internal/wa;

    .line 2
    .line 3
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/ya;->b:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 4
    .line 5
    iput-object p3, p0, Lru/rustore/sdk/pay/internal/ya;->c:Lru/rustore/sdk/pay/model/SdkTheme;

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    check-cast p1, Ljava/lang/String;

    .line 2
    .line 3
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/ya;->a:Lru/rustore/sdk/pay/internal/wa;

    .line 4
    .line 5
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/ya;->b:Lru/rustore/sdk/pay/model/PurchaseId;

    .line 6
    .line 7
    iget-object v2, p0, Lru/rustore/sdk/pay/internal/ya;->c:Lru/rustore/sdk/pay/model/SdkTheme;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    sget-object v3, Lru/rustore/sdk/reactive/single/Single;->Companion:Lru/rustore/sdk/reactive/single/Single$Companion;

    .line 13
    .line 14
    new-instance v4, Lru/rustore/sdk/pay/internal/xa;

    .line 15
    .line 16
    invoke-direct {v4, v1, v2, p1, v0}, Lru/rustore/sdk/pay/internal/xa;-><init>(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/SdkTheme;Ljava/lang/String;Lru/rustore/sdk/pay/internal/wa;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v3, v4}, Lru/rustore/sdk/reactive/single/Single$Companion;->from(Lkotlin/jvm/functions/Function0;)Lru/rustore/sdk/reactive/single/Single;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    sget-object v0, Lru/rustore/sdk/reactive/core/Dispatchers;->INSTANCE:Lru/rustore/sdk/reactive/core/Dispatchers;

    .line 24
    .line 25
    invoke-virtual {v0}, Lru/rustore/sdk/reactive/core/Dispatchers;->getIo()Lru/rustore/sdk/reactive/core/Dispatcher;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-static {p1, v0}, Lru/rustore/sdk/reactive/single/SingleSubscribeOnKt;->subscribeOn(Lru/rustore/sdk/reactive/single/Single;Lru/rustore/sdk/reactive/core/Dispatcher;)Lru/rustore/sdk/reactive/single/Single;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    return-object p1
.end method
