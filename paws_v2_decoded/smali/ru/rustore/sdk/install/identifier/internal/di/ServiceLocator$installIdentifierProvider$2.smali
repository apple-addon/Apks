.class final Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator$installIdentifierProvider$2;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# static fields
.field public static final INSTANCE:Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator$installIdentifierProvider$2;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator$installIdentifierProvider$2;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator$installIdentifierProvider$2;->INSTANCE:Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator$installIdentifierProvider$2;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    new-instance v0, Lru/rustore/sdk/install/identifier/internal/data/InstallIdentifierProvider;

    .line 2
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    return-object v0
.end method

.method public final invoke()Lru/rustore/sdk/install/identifier/internal/data/InstallIdentifierProvider;
    .locals 1

    .line 3
    new-instance v0, Lru/rustore/sdk/install/identifier/internal/data/InstallIdentifierProvider;

    .line 4
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    return-object v0
.end method
