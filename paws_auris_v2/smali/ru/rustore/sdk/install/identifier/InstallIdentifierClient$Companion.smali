.class public final Lru/rustore/sdk/install/identifier/InstallIdentifierClient$Companion;
.super Ljava/lang/Object;
.source "_"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lru/rustore/sdk/install/identifier/InstallIdentifierClient;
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
.method public final getInstance()Lru/rustore/sdk/install/identifier/InstallIdentifierClient;
    .locals 1

    .line 1
    sget-object v0, Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator;->Companion:Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator$Companion;

    .line 2
    .line 3
    invoke-virtual {v0}, Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator$Companion;->getInstance()Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator;->getInstallIdentifierClient$sdk_public_install_identifier_release()Lru/rustore/sdk/install/identifier/InstallIdentifierClient;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method
