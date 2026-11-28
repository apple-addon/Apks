.class final Lru/rustore/sdk/install/identifier/internal/data/RemoteInstallIdentifierRepository$get$2;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lru/rustore/sdk/install/identifier/internal/data/RemoteInstallIdentifierRepository;->get()Lru/rustore/sdk/reactive/single/Single;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic B:Lru/rustore/sdk/install/identifier/internal/data/RemoteInstallIdentifierRepository;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/install/identifier/internal/data/RemoteInstallIdentifierRepository;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/install/identifier/internal/data/RemoteInstallIdentifierRepository$get$2;->B:Lru/rustore/sdk/install/identifier/internal/data/RemoteInstallIdentifierRepository;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/String;

    invoke-virtual {p0, p1}, Lru/rustore/sdk/install/identifier/internal/data/RemoteInstallIdentifierRepository$get$2;->invoke(Ljava/lang/String;)Lru/rustore/sdk/install/identifier/internal/domain/RemoteInstallIdentifier;

    move-result-object p1

    return-object p1
.end method

.method public final invoke(Ljava/lang/String;)Lru/rustore/sdk/install/identifier/internal/domain/RemoteInstallIdentifier;
    .locals 1

    const-string v0, "data"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lru/rustore/sdk/install/identifier/internal/data/RemoteInstallIdentifierRepository$get$2;->B:Lru/rustore/sdk/install/identifier/internal/data/RemoteInstallIdentifierRepository;

    .line 3
    iget-object v0, v0, Lru/rustore/sdk/install/identifier/internal/data/RemoteInstallIdentifierRepository;->B:Lru/rustore/sdk/install/identifier/internal/data/RemoteInstallIdentifierMapper;

    .line 4
    invoke-virtual {v0, p1}, Lru/rustore/sdk/install/identifier/internal/data/RemoteInstallIdentifierMapper;->mapToModel(Ljava/lang/String;)Lru/rustore/sdk/install/identifier/internal/domain/RemoteInstallIdentifier;

    move-result-object p1

    return-object p1
.end method
