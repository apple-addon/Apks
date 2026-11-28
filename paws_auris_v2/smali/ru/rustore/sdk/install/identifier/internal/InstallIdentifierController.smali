.class public final Lru/rustore/sdk/install/identifier/internal/InstallIdentifierController;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final В:Lru/rustore/sdk/install/identifier/internal/domain/GetInstallationIdUseCase;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/install/identifier/internal/domain/UpdateInstallIdentifierUseCase;Lru/rustore/sdk/install/identifier/internal/domain/GetInstallationIdUseCase;)V
    .locals 2

    .line 1
    const-string v0, "updateInstallIdentifierUseCase"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "getInstallationIdUseCase"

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
    iput-object p2, p0, Lru/rustore/sdk/install/identifier/internal/InstallIdentifierController;->В:Lru/rustore/sdk/install/identifier/internal/domain/GetInstallationIdUseCase;

    .line 15
    .line 16
    invoke-virtual {p1}, Lru/rustore/sdk/install/identifier/internal/domain/UpdateInstallIdentifierUseCase;->invoke()Lru/rustore/sdk/reactive/single/Single;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    sget-object p2, Lru/rustore/sdk/reactive/core/Dispatchers;->INSTANCE:Lru/rustore/sdk/reactive/core/Dispatchers;

    .line 21
    .line 22
    invoke-virtual {p2}, Lru/rustore/sdk/reactive/core/Dispatchers;->getIo()Lru/rustore/sdk/reactive/core/Dispatcher;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    invoke-static {p1, p2}, Lru/rustore/sdk/reactive/single/SingleSubscribeOnKt;->subscribeOn(Lru/rustore/sdk/reactive/single/Single;Lru/rustore/sdk/reactive/core/Dispatcher;)Lru/rustore/sdk/reactive/single/Single;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    sget-object p2, Lru/rustore/sdk/install/identifier/internal/InstallIdentifierController$1;->INSTANCE:Lru/rustore/sdk/install/identifier/internal/InstallIdentifierController$1;

    .line 31
    .line 32
    invoke-static {p1, p2}, Lru/rustore/sdk/reactive/single/SingleOnErrorReturnKt;->onErrorReturn(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    sget-object p2, Lru/rustore/sdk/install/identifier/internal/InstallIdentifierController$2;->INSTANCE:Lru/rustore/sdk/install/identifier/internal/InstallIdentifierController$2;

    .line 37
    .line 38
    const/4 v0, 0x0

    .line 39
    const/4 v1, 0x1

    .line 40
    invoke-static {p1, v0, p2, v1, v0}, Lru/rustore/sdk/reactive/single/SingleSubscribeKt;->subscribe$default(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Lru/rustore/sdk/reactive/core/Disposable;

    .line 41
    .line 42
    .line 43
    return-void
.end method


# virtual methods
.method public final getInstallationId()Lru/rustore/sdk/install/identifier/model/InstallationId;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/install/identifier/internal/InstallIdentifierController;->В:Lru/rustore/sdk/install/identifier/internal/domain/GetInstallationIdUseCase;

    .line 2
    .line 3
    invoke-virtual {v0}, Lru/rustore/sdk/install/identifier/internal/domain/GetInstallationIdUseCase;->invoke()Lru/rustore/sdk/install/identifier/model/InstallationId;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
