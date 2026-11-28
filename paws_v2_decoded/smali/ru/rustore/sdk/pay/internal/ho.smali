.class public final Lru/rustore/sdk/pay/internal/ho;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final a:Lru/rustore/sdk/pay/internal/qo;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/io;Lru/rustore/sdk/pay/internal/qo;Lru/rustore/sdk/pay/internal/ro;)V
    .locals 1

    .line 1
    const-string v0, "sdkNameDataSource"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "sdkTypeDataSource"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p1, "sdkVersionDataSource"

    .line 12
    .line 13
    invoke-static {p3, p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/ho;->a:Lru/rustore/sdk/pay/internal/qo;

    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public final a()Lru/rustore/sdk/pay/internal/co;
    .locals 3

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/ho;->a:Lru/rustore/sdk/pay/internal/qo;

    .line 2
    .line 3
    sget-object v1, Lru/rustore/sdk/core/config/RuStoreInternalConfig;->Companion:Lru/rustore/sdk/core/config/RuStoreInternalConfig$Companion;

    .line 4
    .line 5
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/qo;->a:Ljava/util/Map;

    .line 6
    .line 7
    invoke-virtual {v1, v0}, Lru/rustore/sdk/core/config/RuStoreInternalConfig$Companion;->create(Ljava/util/Map;)Lru/rustore/sdk/core/config/RuStoreInternalConfig;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object v0, v0, Lru/rustore/sdk/core/config/RuStoreInternalConfig;->В:Lru/rustore/sdk/core/config/SdkType;

    .line 12
    .line 13
    iget-object v0, v0, Lru/rustore/sdk/core/config/SdkType;->B:Ljava/lang/String;

    .line 14
    .line 15
    new-instance v1, Lru/rustore/sdk/pay/internal/co;

    .line 16
    .line 17
    const-string v2, "value"

    .line 18
    .line 19
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-direct {v1, v0}, Lru/rustore/sdk/pay/internal/co;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    return-object v1
.end method
