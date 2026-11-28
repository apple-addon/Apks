.class final Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator$sharedPreferences$2;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic B:Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator$sharedPreferences$2;->B:Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final invoke()Landroid/content/SharedPreferences;
    .locals 3

    .line 2
    iget-object v0, p0, Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator$sharedPreferences$2;->B:Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator;

    .line 3
    iget-object v0, v0, Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator;->В:Landroid/content/Context;

    .line 4
    const-string v1, "InstallIdentifierPrefs"

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v0

    return-object v0
.end method

.method public final bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lru/rustore/sdk/install/identifier/internal/di/ServiceLocator$sharedPreferences$2;->invoke()Landroid/content/SharedPreferences;

    move-result-object v0

    return-object v0
.end method
