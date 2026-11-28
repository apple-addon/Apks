.class public final Lru/rustore/sdk/install/identifier/internal/domain/UpdateInstallIdentifierUseCase;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final B:Lru/rustore/sdk/install/identifier/internal/data/RemoteInstallIdentifierRepository;

.field public final А:Lru/rustore/sdk/install/identifier/internal/data/CurrentVersionRepository;

.field public final В:Lru/rustore/sdk/install/identifier/internal/data/LocalInstallIdentifierRepository;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/install/identifier/internal/data/LocalInstallIdentifierRepository;Lru/rustore/sdk/install/identifier/internal/data/RemoteInstallIdentifierRepository;Lru/rustore/sdk/install/identifier/internal/data/CurrentVersionRepository;)V
    .locals 1

    .line 1
    const-string v0, "localInstallIdentifierRepository"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "remoteInstallIdentifierRepository"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "versionCodeRepository"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lru/rustore/sdk/install/identifier/internal/domain/UpdateInstallIdentifierUseCase;->В:Lru/rustore/sdk/install/identifier/internal/data/LocalInstallIdentifierRepository;

    .line 20
    .line 21
    iput-object p2, p0, Lru/rustore/sdk/install/identifier/internal/domain/UpdateInstallIdentifierUseCase;->B:Lru/rustore/sdk/install/identifier/internal/data/RemoteInstallIdentifierRepository;

    .line 22
    .line 23
    iput-object p3, p0, Lru/rustore/sdk/install/identifier/internal/domain/UpdateInstallIdentifierUseCase;->А:Lru/rustore/sdk/install/identifier/internal/data/CurrentVersionRepository;

    .line 24
    .line 25
    return-void
.end method

.method public static final synthetic access$getLocalInstallIdentifierRepository$p(Lru/rustore/sdk/install/identifier/internal/domain/UpdateInstallIdentifierUseCase;)Lru/rustore/sdk/install/identifier/internal/data/LocalInstallIdentifierRepository;
    .locals 0

    .line 1
    iget-object p0, p0, Lru/rustore/sdk/install/identifier/internal/domain/UpdateInstallIdentifierUseCase;->В:Lru/rustore/sdk/install/identifier/internal/data/LocalInstallIdentifierRepository;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final access$saveInstallIdentifier(Lru/rustore/sdk/install/identifier/internal/domain/UpdateInstallIdentifierUseCase;Lru/rustore/sdk/install/identifier/internal/domain/RemoteInstallIdentifier;)V
    .locals 5

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    new-instance v0, Lru/rustore/sdk/install/identifier/internal/domain/LocalInstallIdentifier;

    .line 5
    .line 6
    iget-object v1, p1, Lru/rustore/sdk/install/identifier/internal/domain/RemoteInstallIdentifier;->В:Ljava/lang/String;

    .line 7
    .line 8
    iget-object v2, p1, Lru/rustore/sdk/install/identifier/internal/domain/RemoteInstallIdentifier;->B:Lru/rustore/sdk/install/identifier/internal/domain/VersionCode;

    .line 9
    .line 10
    iget-wide v3, p1, Lru/rustore/sdk/install/identifier/internal/domain/RemoteInstallIdentifier;->А:J

    .line 11
    .line 12
    invoke-direct {v0, v1, v2, v3, v4}, Lru/rustore/sdk/install/identifier/internal/domain/LocalInstallIdentifier;-><init>(Ljava/lang/String;Lru/rustore/sdk/install/identifier/internal/domain/VersionCode;J)V

    .line 13
    .line 14
    .line 15
    iget-object p0, p0, Lru/rustore/sdk/install/identifier/internal/domain/UpdateInstallIdentifierUseCase;->В:Lru/rustore/sdk/install/identifier/internal/data/LocalInstallIdentifierRepository;

    .line 16
    .line 17
    invoke-virtual {p0, v0}, Lru/rustore/sdk/install/identifier/internal/data/LocalInstallIdentifierRepository;->set(Lru/rustore/sdk/install/identifier/internal/domain/LocalInstallIdentifier;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final invoke()Lru/rustore/sdk/reactive/single/Single;
    .locals 3

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/install/identifier/internal/domain/UpdateInstallIdentifierUseCase;->А:Lru/rustore/sdk/install/identifier/internal/data/CurrentVersionRepository;

    .line 2
    .line 3
    invoke-virtual {v0}, Lru/rustore/sdk/install/identifier/internal/data/CurrentVersionRepository;->get()Lru/rustore/sdk/install/identifier/internal/domain/VersionCode;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    sget-object v0, Lru/rustore/sdk/reactive/single/Single;->Companion:Lru/rustore/sdk/reactive/single/Single$Companion;

    .line 10
    .line 11
    sget-object v1, Lru/rustore/sdk/install/identifier/internal/domain/UpdateInstallIdentifierUseCase$invoke$currentVersionCode$1;->INSTANCE:Lru/rustore/sdk/install/identifier/internal/domain/UpdateInstallIdentifierUseCase$invoke$currentVersionCode$1;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Lru/rustore/sdk/reactive/single/Single$Companion;->from(Lkotlin/jvm/functions/Function0;)Lru/rustore/sdk/reactive/single/Single;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    return-object v0

    .line 18
    :cond_0
    iget-object v1, p0, Lru/rustore/sdk/install/identifier/internal/domain/UpdateInstallIdentifierUseCase;->B:Lru/rustore/sdk/install/identifier/internal/data/RemoteInstallIdentifierRepository;

    .line 19
    .line 20
    invoke-virtual {v1}, Lru/rustore/sdk/install/identifier/internal/data/RemoteInstallIdentifierRepository;->get()Lru/rustore/sdk/reactive/single/Single;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    new-instance v2, Lru/rustore/sdk/install/identifier/internal/domain/UpdateInstallIdentifierUseCase$invoke$1;

    .line 25
    .line 26
    invoke-direct {v2, p0, v0}, Lru/rustore/sdk/install/identifier/internal/domain/UpdateInstallIdentifierUseCase$invoke$1;-><init>(Lru/rustore/sdk/install/identifier/internal/domain/UpdateInstallIdentifierUseCase;Lru/rustore/sdk/install/identifier/internal/domain/VersionCode;)V

    .line 27
    .line 28
    .line 29
    invoke-static {v1, v2}, Lru/rustore/sdk/reactive/single/SingleMapKt;->map(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    return-object v0
.end method
