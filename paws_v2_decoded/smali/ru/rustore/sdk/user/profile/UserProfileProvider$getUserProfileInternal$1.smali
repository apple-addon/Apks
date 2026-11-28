.class final Lru/rustore/sdk/user/profile/UserProfileProvider$getUserProfileInternal$1;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic A:Ljava/lang/String;

.field public final synthetic B:Lru/rustore/sdk/user/profile/UserProfileProvider;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/user/profile/UserProfileProvider;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/user/profile/UserProfileProvider$getUserProfileInternal$1;->B:Lru/rustore/sdk/user/profile/UserProfileProvider;

    .line 2
    .line 3
    iput-object p2, p0, Lru/rustore/sdk/user/profile/UserProfileProvider$getUserProfileInternal$1;->A:Ljava/lang/String;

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

    invoke-virtual {p0, p1}, Lru/rustore/sdk/user/profile/UserProfileProvider$getUserProfileInternal$1;->invoke(Lru/rustore/sdk/reactive/single/SingleEmitter;)V

    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object p1
.end method

.method public final invoke(Lru/rustore/sdk/reactive/single/SingleEmitter;)V
    .locals 8

    const-string v0, "emitter"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    sget-object v0, Lru/rustore/sdk/core/util/RuStoreUtils;->INSTANCE:Lru/rustore/sdk/core/util/RuStoreUtils;

    .line 3
    iget-object v1, p0, Lru/rustore/sdk/user/profile/UserProfileProvider$getUserProfileInternal$1;->B:Lru/rustore/sdk/user/profile/UserProfileProvider;

    iget-object v2, v1, Lru/rustore/sdk/user/profile/UserProfileProvider;->В:Landroid/content/Context;

    .line 4
    invoke-virtual {v0, v2}, Lru/rustore/sdk/core/util/RuStoreUtils;->isRuStoreInstalled(Landroid/content/Context;)Z

    move-result v0

    if-nez v0, :cond_0

    .line 5
    new-instance v0, Lru/rustore/sdk/core/exception/RuStoreNotInstalledException;

    invoke-direct {v0}, Lru/rustore/sdk/core/exception/RuStoreNotInstalledException;-><init>()V

    invoke-interface {p1, v0}, Lru/rustore/sdk/reactive/single/SingleEmitter;->error(Ljava/lang/Throwable;)V

    return-void

    .line 6
    :cond_0
    new-instance v0, Landroid/content/Intent;

    const-string v3, "ru.vk.store.provider.user.RemoteUserProfileProvider"

    invoke-direct {v0, v3}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 7
    invoke-virtual {v2}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v3

    const/4 v4, 0x0

    invoke-virtual {v3, v0, v4}, Landroid/content/pm/PackageManager;->queryIntentServices(Landroid/content/Intent;I)Ljava/util/List;

    move-result-object v3

    .line 8
    invoke-static {v3}, Lru/rustore/sdk/core/util/CollectionExtKt;->findRuStoreServiceComponentName(Ljava/util/List;)Landroid/content/ComponentName;

    move-result-object v3

    if-nez v3, :cond_1

    .line 9
    new-instance v0, Lru/rustore/sdk/core/exception/RuStoreOutdatedException;

    invoke-direct {v0}, Lru/rustore/sdk/core/exception/RuStoreOutdatedException;-><init>()V

    invoke-interface {p1, v0}, Lru/rustore/sdk/reactive/single/SingleEmitter;->error(Ljava/lang/Throwable;)V

    return-void

    .line 10
    :cond_1
    invoke-virtual {v0, v3}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 11
    new-instance v3, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 12
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 13
    new-instance v4, Lru/rustore/sdk/user/profile/UserProfileProviderServiceConnection;

    .line 14
    new-instance v5, Lru/rustore/sdk/user/profile/UserProfileProvider$getUserProfileInternal$1$1;

    invoke-direct {v5, p1}, Lru/rustore/sdk/user/profile/UserProfileProvider$getUserProfileInternal$1$1;-><init>(Lru/rustore/sdk/reactive/single/SingleEmitter;)V

    .line 15
    new-instance v6, Lru/rustore/sdk/user/profile/UserProfileProvider$getUserProfileInternal$1$2;

    invoke-direct {v6, p1}, Lru/rustore/sdk/user/profile/UserProfileProvider$getUserProfileInternal$1$2;-><init>(Lru/rustore/sdk/reactive/single/SingleEmitter;)V

    .line 16
    iget-object v7, p0, Lru/rustore/sdk/user/profile/UserProfileProvider$getUserProfileInternal$1;->A:Ljava/lang/String;

    invoke-direct {v4, v7, v5, v6}, Lru/rustore/sdk/user/profile/UserProfileProviderServiceConnection;-><init>(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    iput-object v4, v3, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 17
    new-instance v4, Lru/rustore/sdk/user/profile/UserProfileProvider$getUserProfileInternal$1$3;

    invoke-direct {v4, v1, v3}, Lru/rustore/sdk/user/profile/UserProfileProvider$getUserProfileInternal$1$3;-><init>(Lru/rustore/sdk/user/profile/UserProfileProvider;Lkotlin/jvm/internal/Ref$ObjectRef;)V

    invoke-interface {p1, v4}, Lru/rustore/sdk/reactive/single/SingleEmitter;->onFinish(Lkotlin/jvm/functions/Function0;)V

    .line 18
    iget-object v1, v3, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    check-cast v1, Landroid/content/ServiceConnection;

    const/4 v3, 0x1

    invoke-virtual {v2, v0, v1, v3}, Landroid/content/Context;->bindService(Landroid/content/Intent;Landroid/content/ServiceConnection;I)Z

    move-result v0

    if-nez v0, :cond_2

    .line 19
    new-instance v0, Lru/rustore/sdk/core/exception/RuStoreOutdatedException;

    invoke-direct {v0}, Lru/rustore/sdk/core/exception/RuStoreOutdatedException;-><init>()V

    invoke-interface {p1, v0}, Lru/rustore/sdk/reactive/single/SingleEmitter;->error(Ljava/lang/Throwable;)V

    :cond_2
    return-void
.end method
