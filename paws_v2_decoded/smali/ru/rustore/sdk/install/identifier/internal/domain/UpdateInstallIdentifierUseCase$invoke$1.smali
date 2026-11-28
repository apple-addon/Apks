.class final Lru/rustore/sdk/install/identifier/internal/domain/UpdateInstallIdentifierUseCase$invoke$1;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lru/rustore/sdk/install/identifier/internal/domain/UpdateInstallIdentifierUseCase;->invoke()Lru/rustore/sdk/reactive/single/Single;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic A:Lru/rustore/sdk/install/identifier/internal/domain/VersionCode;

.field public final synthetic B:Lru/rustore/sdk/install/identifier/internal/domain/UpdateInstallIdentifierUseCase;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/install/identifier/internal/domain/UpdateInstallIdentifierUseCase;Lru/rustore/sdk/install/identifier/internal/domain/VersionCode;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/install/identifier/internal/domain/UpdateInstallIdentifierUseCase$invoke$1;->B:Lru/rustore/sdk/install/identifier/internal/domain/UpdateInstallIdentifierUseCase;

    .line 2
    .line 3
    iput-object p2, p0, Lru/rustore/sdk/install/identifier/internal/domain/UpdateInstallIdentifierUseCase$invoke$1;->A:Lru/rustore/sdk/install/identifier/internal/domain/VersionCode;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lru/rustore/sdk/install/identifier/internal/domain/RemoteInstallIdentifier;

    invoke-virtual {p0, p1}, Lru/rustore/sdk/install/identifier/internal/domain/UpdateInstallIdentifierUseCase$invoke$1;->invoke(Lru/rustore/sdk/install/identifier/internal/domain/RemoteInstallIdentifier;)V

    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object p1
.end method

.method public final invoke(Lru/rustore/sdk/install/identifier/internal/domain/RemoteInstallIdentifier;)V
    .locals 10

    .line 2
    iget-object v0, p0, Lru/rustore/sdk/install/identifier/internal/domain/UpdateInstallIdentifierUseCase$invoke$1;->B:Lru/rustore/sdk/install/identifier/internal/domain/UpdateInstallIdentifierUseCase;

    iget-object v1, v0, Lru/rustore/sdk/install/identifier/internal/domain/UpdateInstallIdentifierUseCase;->В:Lru/rustore/sdk/install/identifier/internal/data/LocalInstallIdentifierRepository;

    .line 3
    invoke-virtual {v1}, Lru/rustore/sdk/install/identifier/internal/data/LocalInstallIdentifierRepository;->get()Lru/rustore/sdk/install/identifier/internal/domain/LocalInstallIdentifier;

    move-result-object v1

    const/4 v2, 0x0

    const/4 v3, 0x1

    iget-object v4, p0, Lru/rustore/sdk/install/identifier/internal/domain/UpdateInstallIdentifierUseCase$invoke$1;->A:Lru/rustore/sdk/install/identifier/internal/domain/VersionCode;

    if-nez v1, :cond_0

    if-eqz p1, :cond_0

    .line 4
    iget-object v5, p1, Lru/rustore/sdk/install/identifier/internal/domain/RemoteInstallIdentifier;->B:Lru/rustore/sdk/install/identifier/internal/domain/VersionCode;

    if-eqz v5, :cond_0

    .line 5
    iget-wide v6, v4, Lru/rustore/sdk/install/identifier/internal/domain/VersionCode;->В:J

    .line 6
    iget-wide v8, v5, Lru/rustore/sdk/install/identifier/internal/domain/VersionCode;->В:J

    cmp-long v5, v6, v8

    if-nez v5, :cond_0

    const/4 v5, 0x1

    goto :goto_0

    :cond_0
    const/4 v5, 0x0

    :goto_0
    if-eqz v1, :cond_1

    if-eqz p1, :cond_1

    .line 7
    iget-object v1, v1, Lru/rustore/sdk/install/identifier/internal/domain/LocalInstallIdentifier;->B:Lru/rustore/sdk/install/identifier/internal/domain/VersionCode;

    .line 8
    iget-wide v6, v1, Lru/rustore/sdk/install/identifier/internal/domain/VersionCode;->В:J

    .line 9
    iget-object v1, p1, Lru/rustore/sdk/install/identifier/internal/domain/RemoteInstallIdentifier;->B:Lru/rustore/sdk/install/identifier/internal/domain/VersionCode;

    .line 10
    iget-wide v8, v1, Lru/rustore/sdk/install/identifier/internal/domain/VersionCode;->В:J

    cmp-long v1, v6, v8

    if-gez v1, :cond_1

    .line 11
    iget-wide v6, v4, Lru/rustore/sdk/install/identifier/internal/domain/VersionCode;->В:J

    cmp-long v1, v6, v8

    if-nez v1, :cond_1

    const/4 v2, 0x1

    :cond_1
    if-nez v5, :cond_2

    if-eqz v2, :cond_3

    :cond_2
    if-eqz p1, :cond_3

    .line 12
    invoke-static {v0, p1}, Lru/rustore/sdk/install/identifier/internal/domain/UpdateInstallIdentifierUseCase;->access$saveInstallIdentifier(Lru/rustore/sdk/install/identifier/internal/domain/UpdateInstallIdentifierUseCase;Lru/rustore/sdk/install/identifier/internal/domain/RemoteInstallIdentifier;)V

    :cond_3
    return-void
.end method
