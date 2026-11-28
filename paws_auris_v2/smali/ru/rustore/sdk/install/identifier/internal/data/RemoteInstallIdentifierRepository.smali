.class public final Lru/rustore/sdk/install/identifier/internal/data/RemoteInstallIdentifierRepository;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final B:Lru/rustore/sdk/install/identifier/internal/data/RemoteInstallIdentifierMapper;

.field public final В:Lru/rustore/sdk/install/identifier/internal/data/RemoteInstallIdentifierDataSource;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/install/identifier/internal/data/RemoteInstallIdentifierDataSource;Lru/rustore/sdk/install/identifier/internal/data/RemoteInstallIdentifierMapper;)V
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
    iput-object p1, p0, Lru/rustore/sdk/install/identifier/internal/data/RemoteInstallIdentifierRepository;->В:Lru/rustore/sdk/install/identifier/internal/data/RemoteInstallIdentifierDataSource;

    .line 15
    .line 16
    iput-object p2, p0, Lru/rustore/sdk/install/identifier/internal/data/RemoteInstallIdentifierRepository;->B:Lru/rustore/sdk/install/identifier/internal/data/RemoteInstallIdentifierMapper;

    .line 17
    .line 18
    return-void
.end method

.method public static final synthetic access$getMapper$p(Lru/rustore/sdk/install/identifier/internal/data/RemoteInstallIdentifierRepository;)Lru/rustore/sdk/install/identifier/internal/data/RemoteInstallIdentifierMapper;
    .locals 0

    .line 1
    iget-object p0, p0, Lru/rustore/sdk/install/identifier/internal/data/RemoteInstallIdentifierRepository;->B:Lru/rustore/sdk/install/identifier/internal/data/RemoteInstallIdentifierMapper;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final get()Lru/rustore/sdk/reactive/single/Single;
    .locals 2

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/install/identifier/internal/data/RemoteInstallIdentifierRepository;->В:Lru/rustore/sdk/install/identifier/internal/data/RemoteInstallIdentifierDataSource;

    .line 2
    .line 3
    invoke-virtual {v0}, Lru/rustore/sdk/install/identifier/internal/data/RemoteInstallIdentifierDataSource;->get()Lru/rustore/sdk/reactive/single/Single;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Lru/rustore/sdk/install/identifier/internal/data/RemoteInstallIdentifierRepository$get$1;->INSTANCE:Lru/rustore/sdk/install/identifier/internal/data/RemoteInstallIdentifierRepository$get$1;

    .line 8
    .line 9
    invoke-static {v0, v1}, Lru/rustore/sdk/reactive/single/SingleOnErrorReturnKt;->onErrorReturn(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    new-instance v1, Lru/rustore/sdk/install/identifier/internal/data/RemoteInstallIdentifierRepository$get$2;

    .line 14
    .line 15
    invoke-direct {v1, p0}, Lru/rustore/sdk/install/identifier/internal/data/RemoteInstallIdentifierRepository$get$2;-><init>(Lru/rustore/sdk/install/identifier/internal/data/RemoteInstallIdentifierRepository;)V

    .line 16
    .line 17
    .line 18
    invoke-static {v0, v1}, Lru/rustore/sdk/reactive/single/SingleMapKt;->map(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    return-object v0
.end method
