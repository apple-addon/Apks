.class public final Lru/rustore/sdk/core/config/RuStoreInternalConfig$Companion;
.super Ljava/lang/Object;
.source "_"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lru/rustore/sdk/core/config/RuStoreInternalConfig;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation


# direct methods
.method public constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic create$default(Lru/rustore/sdk/core/config/RuStoreInternalConfig$Companion;Ljava/util/Map;ILjava/lang/Object;)Lru/rustore/sdk/core/config/RuStoreInternalConfig;
    .locals 0

    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1}, Lru/rustore/sdk/core/config/RuStoreInternalConfig$Companion;->create(Ljava/util/Map;)Lru/rustore/sdk/core/config/RuStoreInternalConfig;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method


# virtual methods
.method public final create(Ljava/util/Map;)Lru/rustore/sdk/core/config/RuStoreInternalConfig;
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_1

    .line 3
    .line 4
    new-instance v1, Lru/rustore/sdk/core/config/RuStoreInternalConfig;

    .line 5
    .line 6
    sget-object v2, Lru/rustore/sdk/core/config/SdkType;->Companion:Lru/rustore/sdk/core/config/SdkType$Companion;

    .line 7
    .line 8
    invoke-virtual {v2, p1}, Lru/rustore/sdk/core/config/SdkType$Companion;->fromMap(Ljava/util/Map;)Lru/rustore/sdk/core/config/SdkType;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    if-nez p1, :cond_0

    .line 13
    .line 14
    sget-object p1, Lru/rustore/sdk/core/config/SdkType;->KOTLIN:Lru/rustore/sdk/core/config/SdkType;

    .line 15
    .line 16
    :cond_0
    invoke-direct {v1, p1, v0}, Lru/rustore/sdk/core/config/RuStoreInternalConfig;-><init>(Lru/rustore/sdk/core/config/SdkType;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 17
    .line 18
    .line 19
    return-object v1

    .line 20
    :cond_1
    new-instance p1, Lru/rustore/sdk/core/config/RuStoreInternalConfig;

    .line 21
    .line 22
    sget-object v1, Lru/rustore/sdk/core/config/SdkType;->KOTLIN:Lru/rustore/sdk/core/config/SdkType;

    .line 23
    .line 24
    invoke-direct {p1, v1, v0}, Lru/rustore/sdk/core/config/RuStoreInternalConfig;-><init>(Lru/rustore/sdk/core/config/SdkType;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 25
    .line 26
    .line 27
    return-object p1
.end method
