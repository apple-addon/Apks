.class final Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator$updateInstallIdentifierUseCase$2;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic B:Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator$updateInstallIdentifierUseCase$2;->B:Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator;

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
.method public final bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator$updateInstallIdentifierUseCase$2;->invoke()Lru/rustore/sdk/install/identifier/internal/domain/UpdateInstallIdentifierUseCase;

    move-result-object v0

    return-object v0
.end method

.method public final invoke()Lru/rustore/sdk/install/identifier/internal/domain/UpdateInstallIdentifierUseCase;
    .locals 4

    .line 2
    new-instance v0, Lru/rustore/sdk/install/identifier/internal/domain/UpdateInstallIdentifierUseCase;

    .line 3
    iget-object v1, p0, Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator$updateInstallIdentifierUseCase$2;->B:Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator;

    invoke-static {v1}, Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator;->access$getLocalInstallIdentifierRepository(Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator;)Lru/rustore/sdk/install/identifier/internal/data/LocalInstallIdentifierRepository;

    move-result-object v2

    .line 4
    invoke-static {v1}, Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator;->access$getRemoteInstallIdentifierRepository(Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator;)Lru/rustore/sdk/install/identifier/internal/data/RemoteInstallIdentifierRepository;

    move-result-object v3

    .line 5
    invoke-static {v1}, Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator;->access$getCurrentVersionRepository(Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator;)Lru/rustore/sdk/install/identifier/internal/data/CurrentVersionRepository;

    move-result-object v1

    .line 6
    invoke-direct {v0, v2, v3, v1}, Lru/rustore/sdk/install/identifier/internal/domain/UpdateInstallIdentifierUseCase;-><init>(Lru/rustore/sdk/install/identifier/internal/data/LocalInstallIdentifierRepository;Lru/rustore/sdk/install/identifier/internal/data/RemoteInstallIdentifierRepository;Lru/rustore/sdk/install/identifier/internal/data/CurrentVersionRepository;)V

    return-object v0
.end method
