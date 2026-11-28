.class public final Lru/rustore/sdk/pay/internal/v1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/content/ServiceConnection;


# instance fields
.field public final a:Lru/rustore/sdk/pay/model/PackageName;

.field public final b:Z

.field public final c:Lru/rustore/sdk/pay/internal/p1;

.field public final d:Lru/rustore/sdk/pay/internal/q1;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/model/PackageName;ZLru/rustore/sdk/pay/internal/p1;Lru/rustore/sdk/pay/internal/q1;)V
    .locals 1

    .line 1
    const-string v0, "packageName"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "onSuccess"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "onError"

    .line 12
    .line 13
    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/v1;->a:Lru/rustore/sdk/pay/model/PackageName;

    .line 20
    .line 21
    iput-boolean p2, p0, Lru/rustore/sdk/pay/internal/v1;->b:Z

    .line 22
    .line 23
    iput-object p3, p0, Lru/rustore/sdk/pay/internal/v1;->c:Lru/rustore/sdk/pay/internal/p1;

    .line 24
    .line 25
    iput-object p4, p0, Lru/rustore/sdk/pay/internal/v1;->d:Lru/rustore/sdk/pay/internal/q1;

    .line 26
    .line 27
    return-void
.end method


# virtual methods
.method public final onBindingDied(Landroid/content/ComponentName;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/v1;->d:Lru/rustore/sdk/pay/internal/q1;

    .line 2
    .line 3
    new-instance v0, Ljava/lang/RuntimeException;

    .line 4
    .line 5
    const-string v1, "onBindingDied"

    .line 6
    .line 7
    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/q1;->a:Lru/rustore/sdk/reactive/single/SingleEmitter;

    .line 11
    .line 12
    invoke-interface {p1, v0}, Lru/rustore/sdk/reactive/single/SingleEmitter;->error(Ljava/lang/Throwable;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final onNullBinding(Landroid/content/ComponentName;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/v1;->d:Lru/rustore/sdk/pay/internal/q1;

    .line 2
    .line 3
    new-instance v0, Ljava/lang/RuntimeException;

    .line 4
    .line 5
    const-string v1, "onNullBinding"

    .line 6
    .line 7
    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/q1;->a:Lru/rustore/sdk/reactive/single/SingleEmitter;

    .line 11
    .line 12
    invoke-interface {p1, v0}, Lru/rustore/sdk/reactive/single/SingleEmitter;->error(Ljava/lang/Throwable;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final onServiceConnected(Landroid/content/ComponentName;Landroid/os/IBinder;)V
    .locals 2

    .line 1
    :try_start_0
    sget p1, Lׅ/zj1;->A:I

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
    const-string p1, "ru.vk.store.provider.RuStorePaymentInfoProvider"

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
    instance-of v0, p1, Lru/vk/store/provider/RuStorePaymentInfoProvider;

    .line 16
    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    check-cast p1, Lru/vk/store/provider/RuStorePaymentInfoProvider;

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    new-instance p1, Lׅ/yj1;

    .line 23
    .line 24
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 25
    .line 26
    .line 27
    iput-object p2, p1, Lׅ/yj1;->A:Landroid/os/IBinder;

    .line 28
    .line 29
    :goto_0
    new-instance p2, Lru/rustore/sdk/pay/internal/v1$a;

    .line 30
    .line 31
    invoke-direct {p2, p0}, Lru/rustore/sdk/pay/internal/v1$a;-><init>(Lru/rustore/sdk/pay/internal/v1;)V

    .line 32
    .line 33
    .line 34
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/v1;->a:Lru/rustore/sdk/pay/model/PackageName;

    .line 35
    .line 36
    invoke-virtual {v0}, Lru/rustore/sdk/pay/model/PackageName;->getValue()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    iget-boolean v1, p0, Lru/rustore/sdk/pay/internal/v1;->b:Z

    .line 41
    .line 42
    check-cast p1, Lׅ/yj1;

    .line 43
    .line 44
    invoke-virtual {p1, v0, v1, p2}, Lׅ/yj1;->О(Ljava/lang/String;ZLru/rustore/sdk/pay/internal/v1$a;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    :catchall_0
    move-exception p1

    .line 49
    iget-object p2, p0, Lru/rustore/sdk/pay/internal/v1;->d:Lru/rustore/sdk/pay/internal/q1;

    .line 50
    .line 51
    iget-object p2, p2, Lru/rustore/sdk/pay/internal/q1;->a:Lru/rustore/sdk/reactive/single/SingleEmitter;

    .line 52
    .line 53
    invoke-interface {p2, p1}, Lru/rustore/sdk/reactive/single/SingleEmitter;->error(Ljava/lang/Throwable;)V

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method public final onServiceDisconnected(Landroid/content/ComponentName;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/v1;->d:Lru/rustore/sdk/pay/internal/q1;

    .line 2
    .line 3
    new-instance v0, Ljava/lang/RuntimeException;

    .line 4
    .line 5
    const-string v1, "onServiceDisconnected"

    .line 6
    .line 7
    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/q1;->a:Lru/rustore/sdk/reactive/single/SingleEmitter;

    .line 11
    .line 12
    invoke-interface {p1, v0}, Lru/rustore/sdk/reactive/single/SingleEmitter;->error(Ljava/lang/Throwable;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
