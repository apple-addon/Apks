.class final Lru/rustore/sdk/install/identifier/internal/data/InstallIdentifierProvider$retrieveInstallIdentifierInternal$2;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic A:Landroid/content/Context;

.field public final synthetic B:Lkotlin/jvm/functions/Function1;

.field public final synthetic X:Lkotlin/jvm/internal/Ref$ObjectRef;


# direct methods
.method public constructor <init>(Lkotlin/jvm/functions/Function1;Landroid/content/Context;Lkotlin/jvm/internal/Ref$ObjectRef;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/install/identifier/internal/data/InstallIdentifierProvider$retrieveInstallIdentifierInternal$2;->B:Lkotlin/jvm/functions/Function1;

    .line 2
    .line 3
    iput-object p2, p0, Lru/rustore/sdk/install/identifier/internal/data/InstallIdentifierProvider$retrieveInstallIdentifierInternal$2;->A:Landroid/content/Context;

    .line 4
    .line 5
    iput-object p3, p0, Lru/rustore/sdk/install/identifier/internal/data/InstallIdentifierProvider$retrieveInstallIdentifierInternal$2;->X:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    invoke-virtual {p0, p1}, Lru/rustore/sdk/install/identifier/internal/data/InstallIdentifierProvider$retrieveInstallIdentifierInternal$2;->invoke(Ljava/lang/Throwable;)V

    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object p1
.end method

.method public final invoke(Ljava/lang/Throwable;)V
    .locals 1

    const-string v0, "error"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lru/rustore/sdk/install/identifier/internal/data/InstallIdentifierProvider$retrieveInstallIdentifierInternal$2;->B:Lkotlin/jvm/functions/Function1;

    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 3
    iget-object p1, p0, Lru/rustore/sdk/install/identifier/internal/data/InstallIdentifierProvider$retrieveInstallIdentifierInternal$2;->X:Lkotlin/jvm/internal/Ref$ObjectRef;

    iget-object p1, p1, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    check-cast p1, Landroid/content/ServiceConnection;

    iget-object v0, p0, Lru/rustore/sdk/install/identifier/internal/data/InstallIdentifierProvider$retrieveInstallIdentifierInternal$2;->A:Landroid/content/Context;

    invoke-static {v0, p1}, Lru/rustore/sdk/core/util/ContextExtKt;->unbindServiceSafely(Landroid/content/Context;Landroid/content/ServiceConnection;)V

    return-void
.end method
