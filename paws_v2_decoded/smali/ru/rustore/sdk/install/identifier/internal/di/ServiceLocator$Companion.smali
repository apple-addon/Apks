.class public final Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator$Companion;
.super Ljava/lang/Object;
.source "_"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator;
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


# virtual methods
.method public final getInstance()Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator;
    .locals 4

    .line 1
    sget-object v0, Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator;->Н:Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    new-instance v0, Lru/rustore/sdk/install/identifier/model/InstallIdentifierException$ClientNotCreated;

    .line 7
    .line 8
    const-string v1, "To get an instance of the InstallIdentifierClient, you must first call\n                   InstallIdentifierClientProvider.provide(context)"

    .line 9
    .line 10
    const/4 v2, 0x2

    .line 11
    const/4 v3, 0x0

    .line 12
    invoke-direct {v0, v1, v3, v2, v3}, Lru/rustore/sdk/install/identifier/model/InstallIdentifierException$ClientNotCreated;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 13
    .line 14
    .line 15
    throw v0
.end method
