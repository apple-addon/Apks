.class public final Lru/rustore/sdk/install/identifier/internal/data/LocalInstallIdentifierRepository;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final B:Lru/rustore/sdk/install/identifier/internal/data/LocalInstallIdentifierMapper;

.field public final В:Lru/rustore/sdk/install/identifier/internal/data/LocalInstallIdentifierDataSource;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/install/identifier/internal/data/LocalInstallIdentifierDataSource;Lru/rustore/sdk/install/identifier/internal/data/LocalInstallIdentifierMapper;)V
    .locals 1

    .line 1
    const-string v0, "dataSource"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "mapper"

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
    iput-object p1, p0, Lru/rustore/sdk/install/identifier/internal/data/LocalInstallIdentifierRepository;->В:Lru/rustore/sdk/install/identifier/internal/data/LocalInstallIdentifierDataSource;

    .line 15
    .line 16
    iput-object p2, p0, Lru/rustore/sdk/install/identifier/internal/data/LocalInstallIdentifierRepository;->B:Lru/rustore/sdk/install/identifier/internal/data/LocalInstallIdentifierMapper;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final get()Lru/rustore/sdk/install/identifier/internal/domain/LocalInstallIdentifier;
    .locals 2

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/install/identifier/internal/data/LocalInstallIdentifierRepository;->В:Lru/rustore/sdk/install/identifier/internal/data/LocalInstallIdentifierDataSource;

    .line 2
    .line 3
    invoke-virtual {v0}, Lru/rustore/sdk/install/identifier/internal/data/LocalInstallIdentifierDataSource;->get()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v1, p0, Lru/rustore/sdk/install/identifier/internal/data/LocalInstallIdentifierRepository;->B:Lru/rustore/sdk/install/identifier/internal/data/LocalInstallIdentifierMapper;

    .line 10
    .line 11
    invoke-virtual {v1, v0}, Lru/rustore/sdk/install/identifier/internal/data/LocalInstallIdentifierMapper;->mapToModel(Ljava/lang/String;)Lru/rustore/sdk/install/identifier/internal/domain/LocalInstallIdentifier;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    return-object v0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    return-object v0
.end method

.method public final set(Lru/rustore/sdk/install/identifier/internal/domain/LocalInstallIdentifier;)V
    .locals 1

    .line 1
    const-string v0, "identifier"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lru/rustore/sdk/install/identifier/internal/data/LocalInstallIdentifierRepository;->B:Lru/rustore/sdk/install/identifier/internal/data/LocalInstallIdentifierMapper;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lru/rustore/sdk/install/identifier/internal/data/LocalInstallIdentifierMapper;->mapToDto(Lru/rustore/sdk/install/identifier/internal/domain/LocalInstallIdentifier;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iget-object v0, p0, Lru/rustore/sdk/install/identifier/internal/data/LocalInstallIdentifierRepository;->В:Lru/rustore/sdk/install/identifier/internal/data/LocalInstallIdentifierDataSource;

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Lru/rustore/sdk/install/identifier/internal/data/LocalInstallIdentifierDataSource;->set(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method
