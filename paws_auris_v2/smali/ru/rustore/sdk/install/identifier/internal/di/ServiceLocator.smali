.class public final Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator;
.super Ljava/lang/Object;
.source "_"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator$Companion;,
        Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator$ServiceLocatorInstanceFactory;
    }
.end annotation


# static fields
.field public static final Companion:Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator$Companion;

.field public static volatile Н:Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator;


# instance fields
.field public final A:Lkotlin/Lazy;

.field public final B:Lkotlin/Lazy;

.field public final K:Lkotlin/Lazy;

.field public final X:Lkotlin/Lazy;

.field public final x:Lkotlin/Lazy;

.field public final y:Lkotlin/Lazy;

.field public final А:Lkotlin/Lazy;

.field public final В:Landroid/content/Context;

.field public final К:Lkotlin/Lazy;

.field public final Х:Lkotlin/Lazy;

.field public final у:Lkotlin/Lazy;

.field public final х:Lkotlin/Lazy;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator$Companion;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator;->Companion:Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator$Companion;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator;->В:Landroid/content/Context;

    .line 5
    .line 6
    new-instance p1, Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator$installIdentifierClient$2;

    .line 7
    .line 8
    invoke-direct {p1, p0}, Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator$installIdentifierClient$2;-><init>(Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator;)V

    .line 9
    .line 10
    .line 11
    invoke-static {p1}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iput-object p1, p0, Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator;->B:Lkotlin/Lazy;

    .line 16
    .line 17
    new-instance p1, Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator$installIdentifierController$2;

    .line 18
    .line 19
    invoke-direct {p1, p0}, Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator$installIdentifierController$2;-><init>(Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator;)V

    .line 20
    .line 21
    .line 22
    invoke-static {p1}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    iput-object p1, p0, Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator;->А:Lkotlin/Lazy;

    .line 27
    .line 28
    new-instance p1, Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator$sharedPreferences$2;

    .line 29
    .line 30
    invoke-direct {p1, p0}, Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator$sharedPreferences$2;-><init>(Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator;)V

    .line 31
    .line 32
    .line 33
    invoke-static {p1}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    iput-object p1, p0, Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator;->A:Lkotlin/Lazy;

    .line 38
    .line 39
    new-instance p1, Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator$localInstallIdentifierDataSource$2;

    .line 40
    .line 41
    invoke-direct {p1, p0}, Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator$localInstallIdentifierDataSource$2;-><init>(Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator;)V

    .line 42
    .line 43
    .line 44
    invoke-static {p1}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    iput-object p1, p0, Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator;->х:Lkotlin/Lazy;

    .line 49
    .line 50
    new-instance p1, Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator$localInstallIdentifierRepository$2;

    .line 51
    .line 52
    invoke-direct {p1, p0}, Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator$localInstallIdentifierRepository$2;-><init>(Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator;)V

    .line 53
    .line 54
    .line 55
    invoke-static {p1}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    iput-object p1, p0, Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator;->Х:Lkotlin/Lazy;

    .line 60
    .line 61
    sget-object p1, Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator$installIdentifierProvider$2;->INSTANCE:Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator$installIdentifierProvider$2;

    .line 62
    .line 63
    invoke-static {p1}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    iput-object p1, p0, Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator;->X:Lkotlin/Lazy;

    .line 68
    .line 69
    new-instance p1, Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator$remoteInstallIdentifierDataSource$2;

    .line 70
    .line 71
    invoke-direct {p1, p0}, Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator$remoteInstallIdentifierDataSource$2;-><init>(Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator;)V

    .line 72
    .line 73
    .line 74
    invoke-static {p1}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    iput-object p1, p0, Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator;->x:Lkotlin/Lazy;

    .line 79
    .line 80
    new-instance p1, Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator$remoteInstallIdentifierRepository$2;

    .line 81
    .line 82
    invoke-direct {p1, p0}, Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator$remoteInstallIdentifierRepository$2;-><init>(Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator;)V

    .line 83
    .line 84
    .line 85
    invoke-static {p1}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    iput-object p1, p0, Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator;->y:Lkotlin/Lazy;

    .line 90
    .line 91
    new-instance p1, Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator$currentVersionRepository$2;

    .line 92
    .line 93
    invoke-direct {p1, p0}, Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator$currentVersionRepository$2;-><init>(Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator;)V

    .line 94
    .line 95
    .line 96
    invoke-static {p1}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    iput-object p1, p0, Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator;->у:Lkotlin/Lazy;

    .line 101
    .line 102
    new-instance p1, Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator$updateInstallIdentifierUseCase$2;

    .line 103
    .line 104
    invoke-direct {p1, p0}, Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator$updateInstallIdentifierUseCase$2;-><init>(Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator;)V

    .line 105
    .line 106
    .line 107
    invoke-static {p1}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    iput-object p1, p0, Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator;->К:Lkotlin/Lazy;

    .line 112
    .line 113
    new-instance p1, Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator$getInstallationIdUseCase$2;

    .line 114
    .line 115
    invoke-direct {p1, p0}, Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator$getInstallationIdUseCase$2;-><init>(Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator;)V

    .line 116
    .line 117
    .line 118
    invoke-static {p1}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    iput-object p1, p0, Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator;->K:Lkotlin/Lazy;

    .line 123
    .line 124
    return-void
.end method

.method public static final synthetic access$getApplicationContext$p(Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator;->В:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final access$getCurrentVersionRepository(Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator;)Lru/rustore/sdk/install/identifier/internal/data/CurrentVersionRepository;
    .locals 0

    .line 1
    iget-object p0, p0, Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator;->у:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lru/rustore/sdk/install/identifier/internal/data/CurrentVersionRepository;

    .line 8
    .line 9
    return-object p0
.end method

.method public static final access$getGetInstallationIdUseCase(Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator;)Lru/rustore/sdk/install/identifier/internal/domain/GetInstallationIdUseCase;
    .locals 0

    .line 1
    iget-object p0, p0, Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator;->K:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lru/rustore/sdk/install/identifier/internal/domain/GetInstallationIdUseCase;

    .line 8
    .line 9
    return-object p0
.end method

.method public static final access$getInstallIdentifierController(Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator;)Lru/rustore/sdk/install/identifier/internal/InstallIdentifierController;
    .locals 0

    .line 1
    iget-object p0, p0, Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator;->А:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lru/rustore/sdk/install/identifier/internal/InstallIdentifierController;

    .line 8
    .line 9
    return-object p0
.end method

.method public static final access$getInstallIdentifierProvider(Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator;)Lru/rustore/sdk/install/identifier/internal/data/InstallIdentifierProvider;
    .locals 0

    .line 1
    iget-object p0, p0, Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator;->X:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lru/rustore/sdk/install/identifier/internal/data/InstallIdentifierProvider;

    .line 8
    .line 9
    return-object p0
.end method

.method public static final access$getLocalInstallIdentifierDataSource(Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator;)Lru/rustore/sdk/install/identifier/internal/data/LocalInstallIdentifierDataSource;
    .locals 0

    .line 1
    iget-object p0, p0, Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator;->х:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lru/rustore/sdk/install/identifier/internal/data/LocalInstallIdentifierDataSource;

    .line 8
    .line 9
    return-object p0
.end method

.method public static final access$getLocalInstallIdentifierRepository(Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator;)Lru/rustore/sdk/install/identifier/internal/data/LocalInstallIdentifierRepository;
    .locals 0

    .line 1
    iget-object p0, p0, Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator;->Х:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lru/rustore/sdk/install/identifier/internal/data/LocalInstallIdentifierRepository;

    .line 8
    .line 9
    return-object p0
.end method

.method public static final access$getRemoteInstallIdentifierDataSource(Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator;)Lru/rustore/sdk/install/identifier/internal/data/RemoteInstallIdentifierDataSource;
    .locals 0

    .line 1
    iget-object p0, p0, Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator;->x:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lru/rustore/sdk/install/identifier/internal/data/RemoteInstallIdentifierDataSource;

    .line 8
    .line 9
    return-object p0
.end method

.method public static final access$getRemoteInstallIdentifierRepository(Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator;)Lru/rustore/sdk/install/identifier/internal/data/RemoteInstallIdentifierRepository;
    .locals 0

    .line 1
    iget-object p0, p0, Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator;->y:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lru/rustore/sdk/install/identifier/internal/data/RemoteInstallIdentifierRepository;

    .line 8
    .line 9
    return-object p0
.end method

.method public static final access$getSharedPreferences(Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator;)Landroid/content/SharedPreferences;
    .locals 0

    .line 1
    iget-object p0, p0, Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator;->A:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Landroid/content/SharedPreferences;

    .line 8
    .line 9
    return-object p0
.end method

.method public static final access$getUpdateInstallIdentifierUseCase(Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator;)Lru/rustore/sdk/install/identifier/internal/domain/UpdateInstallIdentifierUseCase;
    .locals 0

    .line 1
    iget-object p0, p0, Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator;->К:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lru/rustore/sdk/install/identifier/internal/domain/UpdateInstallIdentifierUseCase;

    .line 8
    .line 9
    return-object p0
.end method

.method public static final synthetic access$get_instance$cp()Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator;
    .locals 1

    .line 1
    sget-object v0, Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator;->Н:Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$set_instance$cp(Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator;)V
    .locals 0

    .line 1
    sput-object p0, Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator;->Н:Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator;

    .line 2
    .line 3
    return-void
.end method


# virtual methods
.method public final getInstallIdentifierClient$sdk_public_install_identifier_release()Lru/rustore/sdk/install/identifier/InstallIdentifierClient;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator;->B:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lru/rustore/sdk/install/identifier/InstallIdentifierClient;

    .line 8
    .line 9
    return-object v0
.end method
