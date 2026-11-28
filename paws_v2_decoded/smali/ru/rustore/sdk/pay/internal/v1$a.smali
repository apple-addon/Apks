.class public final Lru/rustore/sdk/pay/internal/v1$a;
.super Lׅ/bk1;
.source "_"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lru/rustore/sdk/pay/internal/v1;->onServiceConnected(Landroid/content/ComponentName;Landroid/os/IBinder;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/v1;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/v1;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/v1$a;->a:Lru/rustore/sdk/pay/internal/v1;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/os/Binder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string p1, "ru.vk.store.provider.RuStorePaymentInfoProviderCallback"

    .line 7
    .line 8
    invoke-virtual {p0, p0, p1}, Landroid/os/Binder;->attachInterface(Landroid/os/IInterface;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final onError(ILjava/lang/String;)V
    .locals 3

    .line 1
    const-string v0, "errorMessage"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/v1$a;->a:Lru/rustore/sdk/pay/internal/v1;

    .line 7
    .line 8
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/v1;->d:Lru/rustore/sdk/pay/internal/q1;

    .line 9
    .line 10
    const/16 v1, 0x3e9

    .line 11
    .line 12
    if-eq p1, v1, :cond_4

    .line 13
    .line 14
    const/16 v1, 0x3ec

    .line 15
    .line 16
    if-eq p1, v1, :cond_3

    .line 17
    .line 18
    const/16 v1, 0x3ed

    .line 19
    .line 20
    if-eq p1, v1, :cond_2

    .line 21
    .line 22
    new-instance p1, Lru/rustore/sdk/core/exception/RuStoreException;

    .line 23
    .line 24
    invoke-static {p2}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    const-string v2, "Unknown error"

    .line 29
    .line 30
    if-eqz v1, :cond_0

    .line 31
    .line 32
    goto :goto_2

    .line 33
    :cond_0
    :try_start_0
    new-instance v1, Lorg/json/JSONObject;

    .line 34
    .line 35
    invoke-direct {v1, p2}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    const-string p2, "message"

    .line 39
    .line 40
    invoke-virtual {v1, p2, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 44
    goto :goto_0

    .line 45
    :catchall_0
    move-exception p2

    .line 46
    invoke-static {p2}, Lkotlin/LazyKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 47
    .line 48
    .line 49
    move-result-object p2

    .line 50
    :goto_0
    instance-of v1, p2, Lkotlin/Result$Failure;

    .line 51
    .line 52
    if-eqz v1, :cond_1

    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_1
    move-object v2, p2

    .line 56
    :goto_1
    check-cast v2, Ljava/lang/String;

    .line 57
    .line 58
    :goto_2
    invoke-direct {p1, v2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    goto :goto_3

    .line 62
    :cond_2
    new-instance p1, Lru/rustore/sdk/core/exception/RuStoreApplicationBannedException;

    .line 63
    .line 64
    invoke-direct {p1}, Lru/rustore/sdk/core/exception/RuStoreApplicationBannedException;-><init>()V

    .line 65
    .line 66
    .line 67
    goto :goto_3

    .line 68
    :cond_3
    new-instance p1, Lru/rustore/sdk/core/exception/RuStoreUserBannedException;

    .line 69
    .line 70
    invoke-direct {p1}, Lru/rustore/sdk/core/exception/RuStoreUserBannedException;-><init>()V

    .line 71
    .line 72
    .line 73
    goto :goto_3

    .line 74
    :cond_4
    new-instance p1, Lru/rustore/sdk/core/exception/RuStoreUserUnauthorizedException;

    .line 75
    .line 76
    invoke-direct {p1}, Lru/rustore/sdk/core/exception/RuStoreUserUnauthorizedException;-><init>()V

    .line 77
    .line 78
    .line 79
    :goto_3
    iget-object p2, v0, Lru/rustore/sdk/pay/internal/q1;->a:Lru/rustore/sdk/reactive/single/SingleEmitter;

    .line 80
    .line 81
    invoke-interface {p2, p1}, Lru/rustore/sdk/reactive/single/SingleEmitter;->error(Ljava/lang/Throwable;)V

    .line 82
    .line 83
    .line 84
    return-void
.end method

.method public final onSuccess(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "paymentInfo"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/v1$a;->a:Lru/rustore/sdk/pay/internal/v1;

    .line 7
    .line 8
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/v1;->c:Lru/rustore/sdk/pay/internal/p1;

    .line 9
    .line 10
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/p1;->a:Lru/rustore/sdk/reactive/single/SingleEmitter;

    .line 11
    .line 12
    invoke-interface {v0, p1}, Lru/rustore/sdk/reactive/single/SingleEmitter;->success(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
