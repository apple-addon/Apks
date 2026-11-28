.class public final Lru/rustore/sdk/install/identifier/internal/data/RemoteInstallIdentifierDataSource;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final B:Landroid/content/Context;

.field public final В:Lru/rustore/sdk/install/identifier/internal/data/InstallIdentifierProvider;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/install/identifier/internal/data/InstallIdentifierProvider;Landroid/content/Context;)V
    .locals 1

    .line 1
    const-string v0, "installIdentifierProvider"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "context"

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
    iput-object p1, p0, Lru/rustore/sdk/install/identifier/internal/data/RemoteInstallIdentifierDataSource;->В:Lru/rustore/sdk/install/identifier/internal/data/InstallIdentifierProvider;

    .line 15
    .line 16
    iput-object p2, p0, Lru/rustore/sdk/install/identifier/internal/data/RemoteInstallIdentifierDataSource;->B:Landroid/content/Context;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final get()Lru/rustore/sdk/reactive/single/Single;
    .locals 2

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/install/identifier/internal/data/RemoteInstallIdentifierDataSource;->В:Lru/rustore/sdk/install/identifier/internal/data/InstallIdentifierProvider;

    .line 2
    .line 3
    iget-object v1, p0, Lru/rustore/sdk/install/identifier/internal/data/RemoteInstallIdentifierDataSource;->B:Landroid/content/Context;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lru/rustore/sdk/install/identifier/internal/data/InstallIdentifierProvider;->provide(Landroid/content/Context;)Lru/rustore/sdk/reactive/single/Single;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method
