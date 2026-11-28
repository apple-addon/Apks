.class final Lru/rustore/sdk/install/identifier/internal/data/InstallIdentifierProvider$provide$1;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lru/rustore/sdk/install/identifier/internal/data/InstallIdentifierProvider;->provide(Landroid/content/Context;)Lru/rustore/sdk/reactive/single/Single;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic A:Landroid/content/Context;

.field public final synthetic B:Lru/rustore/sdk/install/identifier/internal/data/InstallIdentifierProvider;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/install/identifier/internal/data/InstallIdentifierProvider;Landroid/content/Context;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/install/identifier/internal/data/InstallIdentifierProvider$provide$1;->B:Lru/rustore/sdk/install/identifier/internal/data/InstallIdentifierProvider;

    .line 2
    .line 3
    iput-object p2, p0, Lru/rustore/sdk/install/identifier/internal/data/InstallIdentifierProvider$provide$1;->A:Landroid/content/Context;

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
    check-cast p1, Lru/rustore/sdk/reactive/single/SingleEmitter;

    invoke-virtual {p0, p1}, Lru/rustore/sdk/install/identifier/internal/data/InstallIdentifierProvider$provide$1;->invoke(Lru/rustore/sdk/reactive/single/SingleEmitter;)V

    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object p1
.end method

.method public final invoke(Lru/rustore/sdk/reactive/single/SingleEmitter;)V
    .locals 5

    const-string v0, "emitter"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    :try_start_0
    iget-object v0, p0, Lru/rustore/sdk/install/identifier/internal/data/InstallIdentifierProvider$provide$1;->B:Lru/rustore/sdk/install/identifier/internal/data/InstallIdentifierProvider;

    .line 3
    iget-object v1, p0, Lru/rustore/sdk/install/identifier/internal/data/InstallIdentifierProvider$provide$1;->A:Landroid/content/Context;

    .line 4
    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v2

    .line 5
    new-instance v3, Lru/rustore/sdk/install/identifier/internal/data/InstallIdentifierProvider$provide$1$1;

    invoke-direct {v3, p1}, Lru/rustore/sdk/install/identifier/internal/data/InstallIdentifierProvider$provide$1$1;-><init>(Lru/rustore/sdk/reactive/single/SingleEmitter;)V

    new-instance v4, Lru/rustore/sdk/install/identifier/internal/data/InstallIdentifierProvider$provide$1$2;

    invoke-direct {v4, p1}, Lru/rustore/sdk/install/identifier/internal/data/InstallIdentifierProvider$provide$1$2;-><init>(Lru/rustore/sdk/reactive/single/SingleEmitter;)V

    invoke-static {v0, v1, v2, v3, v4}, Lru/rustore/sdk/install/identifier/internal/data/InstallIdentifierProvider;->access$retrieveInstallIdentifierInternal(Lru/rustore/sdk/install/identifier/internal/data/InstallIdentifierProvider;Landroid/content/Context;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception v0

    .line 6
    invoke-interface {p1, v0}, Lru/rustore/sdk/reactive/single/SingleEmitter;->error(Ljava/lang/Throwable;)V

    return-void
.end method
