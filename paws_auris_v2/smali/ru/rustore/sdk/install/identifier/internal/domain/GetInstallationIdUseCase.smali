.class public final Lru/rustore/sdk/install/identifier/internal/domain/GetInstallationIdUseCase;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final B:Lru/rustore/sdk/install/identifier/internal/data/CurrentVersionRepository;

.field public final В:Lru/rustore/sdk/install/identifier/internal/data/LocalInstallIdentifierRepository;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/install/identifier/internal/data/LocalInstallIdentifierRepository;Lru/rustore/sdk/install/identifier/internal/data/CurrentVersionRepository;)V
    .locals 1

    .line 1
    const-string v0, "localInstallIdentifierRepository"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "versionCodeRepository"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lru/rustore/sdk/install/identifier/internal/domain/GetInstallationIdUseCase;->В:Lru/rustore/sdk/install/identifier/internal/data/LocalInstallIdentifierRepository;

    .line 15
    .line 16
    iput-object p2, p0, Lru/rustore/sdk/install/identifier/internal/domain/GetInstallationIdUseCase;->B:Lru/rustore/sdk/install/identifier/internal/data/CurrentVersionRepository;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final invoke()Lru/rustore/sdk/install/identifier/model/InstallationId;
    .locals 3

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/install/identifier/internal/domain/GetInstallationIdUseCase;->В:Lru/rustore/sdk/install/identifier/internal/data/LocalInstallIdentifierRepository;

    .line 2
    .line 3
    invoke-virtual {v0}, Lru/rustore/sdk/install/identifier/internal/data/LocalInstallIdentifierRepository;->get()Lru/rustore/sdk/install/identifier/internal/domain/LocalInstallIdentifier;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lru/rustore/sdk/install/identifier/internal/domain/GetInstallationIdUseCase;->B:Lru/rustore/sdk/install/identifier/internal/data/CurrentVersionRepository;

    .line 8
    .line 9
    invoke-virtual {v1}, Lru/rustore/sdk/install/identifier/internal/data/CurrentVersionRepository;->get()Lru/rustore/sdk/install/identifier/internal/domain/VersionCode;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-object v2, v0, Lru/rustore/sdk/install/identifier/internal/domain/LocalInstallIdentifier;->B:Lru/rustore/sdk/install/identifier/internal/domain/VersionCode;

    .line 16
    .line 17
    invoke-static {v2, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    new-instance v1, Lru/rustore/sdk/install/identifier/model/InstallationId;

    .line 24
    .line 25
    iget-object v0, v0, Lru/rustore/sdk/install/identifier/internal/domain/LocalInstallIdentifier;->В:Ljava/lang/String;

    .line 26
    .line 27
    invoke-direct {v1, v0}, Lru/rustore/sdk/install/identifier/model/InstallationId;-><init>(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    return-object v1

    .line 31
    :cond_0
    const/4 v0, 0x0

    .line 32
    return-object v0
.end method
