.class public final Lru/rustore/sdk/install/identifier/InstallIdentifierClient;
.super Ljava/lang/Object;
.source "_"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lru/rustore/sdk/install/identifier/InstallIdentifierClient$Companion;
    }
.end annotation


# static fields
.field public static final Companion:Lru/rustore/sdk/install/identifier/InstallIdentifierClient$Companion;


# instance fields
.field public final В:Lru/rustore/sdk/install/identifier/internal/InstallIdentifierController;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lru/rustore/sdk/install/identifier/InstallIdentifierClient$Companion;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lru/rustore/sdk/install/identifier/InstallIdentifierClient;->Companion:Lru/rustore/sdk/install/identifier/InstallIdentifierClient$Companion;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Lru/rustore/sdk/install/identifier/internal/InstallIdentifierController;)V
    .locals 1

    .line 1
    const-string v0, "controller"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lru/rustore/sdk/install/identifier/InstallIdentifierClient;->В:Lru/rustore/sdk/install/identifier/internal/InstallIdentifierController;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final getInstallationId()Lru/rustore/sdk/install/identifier/model/InstallationId;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/install/identifier/InstallIdentifierClient;->В:Lru/rustore/sdk/install/identifier/internal/InstallIdentifierController;

    .line 2
    .line 3
    iget-object v0, v0, Lru/rustore/sdk/install/identifier/internal/InstallIdentifierController;->В:Lru/rustore/sdk/install/identifier/internal/domain/GetInstallationIdUseCase;

    .line 4
    .line 5
    invoke-virtual {v0}, Lru/rustore/sdk/install/identifier/internal/domain/GetInstallationIdUseCase;->invoke()Lru/rustore/sdk/install/identifier/model/InstallationId;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method
