.class public final Lru/rustore/sdk/pay/internal/n2;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/p2;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/p2;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/n2;->a:Lru/rustore/sdk/pay/internal/p2;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/n2;->a:Lru/rustore/sdk/pay/internal/p2;

    .line 2
    .line 3
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/p2;->b:Lru/rustore/sdk/pay/internal/m8;

    .line 4
    .line 5
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/m8;->a:Lru/rustore/sdk/install/identifier/InstallIdentifierClient;

    .line 6
    .line 7
    invoke-virtual {v0}, Lru/rustore/sdk/install/identifier/InstallIdentifierClient;->getInstallationId()Lru/rustore/sdk/install/identifier/model/InstallationId;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    new-instance v1, Lkotlin/collections/builders/MapBuilder;

    .line 12
    .line 13
    invoke-direct {v1}, Lkotlin/collections/builders/MapBuilder;-><init>()V

    .line 14
    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    iget-object v0, v0, Lru/rustore/sdk/install/identifier/model/InstallationId;->В:Ljava/lang/String;

    .line 19
    .line 20
    const-string v2, "rustore-install-id"

    .line 21
    .line 22
    invoke-virtual {v1, v2, v0}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    :cond_0
    invoke-virtual {v1}, Lkotlin/collections/builders/MapBuilder;->build()Lkotlin/collections/builders/MapBuilder;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    new-instance v1, Lru/rustore/sdk/pay/internal/ym$a;

    .line 30
    .line 31
    const-string v2, "api/v1/bank"

    .line 32
    .line 33
    invoke-direct {v1, v2, v0}, Lru/rustore/sdk/pay/internal/ym$a;-><init>(Ljava/lang/String;Ljava/util/Map;)V

    .line 34
    .line 35
    .line 36
    return-object v1
.end method
