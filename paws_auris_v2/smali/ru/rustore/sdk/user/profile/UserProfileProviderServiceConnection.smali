.class public final Lru/rustore/sdk/user/profile/UserProfileProviderServiceConnection;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/content/ServiceConnection;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lru/rustore/sdk/user/profile/UserProfileProviderServiceConnection$Companion;
    }
.end annotation


# static fields
.field public static final USER_UNAUTHORIZED_ERROR_CODE:I = 0x3e9
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field


# instance fields
.field public final B:Lkotlin/jvm/functions/Function1;

.field public final А:Lkotlin/jvm/functions/Function1;

.field public final В:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V
    .locals 1

    .line 1
    const-string v0, "applicationId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "onSuccess"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "onError"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lru/rustore/sdk/user/profile/UserProfileProviderServiceConnection;->В:Ljava/lang/String;

    .line 20
    .line 21
    iput-object p2, p0, Lru/rustore/sdk/user/profile/UserProfileProviderServiceConnection;->B:Lkotlin/jvm/functions/Function1;

    .line 22
    .line 23
    iput-object p3, p0, Lru/rustore/sdk/user/profile/UserProfileProviderServiceConnection;->А:Lkotlin/jvm/functions/Function1;

    .line 24
    .line 25
    return-void
.end method

.method public static final access$createError(Lru/rustore/sdk/user/profile/UserProfileProviderServiceConnection;ILjava/lang/String;)Lru/rustore/sdk/core/exception/RuStoreException;
    .locals 0

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    const/16 p0, 0x3e9

    .line 5
    .line 6
    if-ne p1, p0, :cond_0

    .line 7
    .line 8
    new-instance p0, Lru/rustore/sdk/core/exception/RuStoreUserUnauthorizedException;

    .line 9
    .line 10
    invoke-direct {p0}, Lru/rustore/sdk/core/exception/RuStoreUserUnauthorizedException;-><init>()V

    .line 11
    .line 12
    .line 13
    return-object p0

    .line 14
    :cond_0
    new-instance p0, Lru/rustore/sdk/core/exception/RuStoreException;

    .line 15
    .line 16
    if-nez p2, :cond_1

    .line 17
    .line 18
    const-string p2, ""

    .line 19
    .line 20
    :cond_1
    invoke-direct {p0, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    return-object p0
.end method

.method public static final synthetic access$getOnError$p(Lru/rustore/sdk/user/profile/UserProfileProviderServiceConnection;)Lkotlin/jvm/functions/Function1;
    .locals 0

    .line 1
    iget-object p0, p0, Lru/rustore/sdk/user/profile/UserProfileProviderServiceConnection;->А:Lkotlin/jvm/functions/Function1;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getOnSuccess$p(Lru/rustore/sdk/user/profile/UserProfileProviderServiceConnection;)Lkotlin/jvm/functions/Function1;
    .locals 0

    .line 1
    iget-object p0, p0, Lru/rustore/sdk/user/profile/UserProfileProviderServiceConnection;->B:Lkotlin/jvm/functions/Function1;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final onBindingDied(Landroid/content/ComponentName;)V
    .locals 1

    .line 1
    new-instance p1, Lru/rustore/sdk/core/exception/RuStoreException;

    .line 2
    .line 3
    const-string v0, "onBindingDied"

    .line 4
    .line 5
    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lru/rustore/sdk/user/profile/UserProfileProviderServiceConnection;->А:Lkotlin/jvm/functions/Function1;

    .line 9
    .line 10
    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final onNullBinding(Landroid/content/ComponentName;)V
    .locals 1

    .line 1
    new-instance p1, Lru/rustore/sdk/core/exception/RuStoreException;

    .line 2
    .line 3
    const-string v0, "onNullBinding"

    .line 4
    .line 5
    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lru/rustore/sdk/user/profile/UserProfileProviderServiceConnection;->А:Lkotlin/jvm/functions/Function1;

    .line 9
    .line 10
    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final onServiceConnected(Landroid/content/ComponentName;Landroid/os/IBinder;)V
    .locals 1

    .line 1
    :try_start_0
    sget p1, Lׅ/m52;->A:I

    .line 2
    .line 3
    if-nez p2, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const-string p1, "ru.vk.store.provider.user.UserProfileProvider"

    .line 8
    .line 9
    invoke-interface {p2, p1}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    if-eqz p1, :cond_1

    .line 14
    .line 15
    instance-of v0, p1, Lׅ/n52;

    .line 16
    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    check-cast p1, Lׅ/n52;

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    new-instance p1, Lׅ/l52;

    .line 23
    .line 24
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 25
    .line 26
    .line 27
    iput-object p2, p1, Lׅ/l52;->A:Landroid/os/IBinder;

    .line 28
    .line 29
    :goto_0
    new-instance p2, Lru/rustore/sdk/user/profile/UserProfileProviderServiceConnection$onServiceConnected$callback$1;

    .line 30
    .line 31
    invoke-direct {p2, p0}, Lru/rustore/sdk/user/profile/UserProfileProviderServiceConnection$onServiceConnected$callback$1;-><init>(Lru/rustore/sdk/user/profile/UserProfileProviderServiceConnection;)V

    .line 32
    .line 33
    .line 34
    iget-object v0, p0, Lru/rustore/sdk/user/profile/UserProfileProviderServiceConnection;->В:Ljava/lang/String;

    .line 35
    .line 36
    check-cast p1, Lׅ/l52;

    .line 37
    .line 38
    invoke-virtual {p1, v0, p2}, Lׅ/l52;->О(Ljava/lang/String;Lru/rustore/sdk/user/profile/UserProfileProviderServiceConnection$onServiceConnected$callback$1;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 39
    .line 40
    .line 41
    return-void

    .line 42
    :catch_0
    move-exception p1

    .line 43
    new-instance p2, Lru/rustore/sdk/core/exception/RuStoreException;

    .line 44
    .line 45
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    if-nez p1, :cond_2

    .line 50
    .line 51
    const-string p1, ""

    .line 52
    .line 53
    :cond_2
    invoke-direct {p2, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    iget-object p1, p0, Lru/rustore/sdk/user/profile/UserProfileProviderServiceConnection;->А:Lkotlin/jvm/functions/Function1;

    .line 57
    .line 58
    invoke-interface {p1, p2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    return-void
.end method

.method public final onServiceDisconnected(Landroid/content/ComponentName;)V
    .locals 1

    .line 1
    new-instance p1, Lru/rustore/sdk/core/exception/RuStoreException;

    .line 2
    .line 3
    const-string v0, "onServiceDisconnected"

    .line 4
    .line 5
    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lru/rustore/sdk/user/profile/UserProfileProviderServiceConnection;->А:Lkotlin/jvm/functions/Function1;

    .line 9
    .line 10
    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    return-void
.end method
