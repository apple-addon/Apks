.class public final Lru/rustore/sdk/pay/internal/s1;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroid/content/Context;

.field public final synthetic b:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Z)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/s1;->a:Landroid/content/Context;

    .line 2
    .line 3
    iput-boolean p2, p0, Lru/rustore/sdk/pay/internal/s1;->b:Z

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
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    check-cast p1, Lru/rustore/sdk/reactive/single/SingleEmitter;

    .line 2
    .line 3
    const-string v0, "emitter"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    :try_start_0
    sget-object v0, Lru/rustore/sdk/core/util/RuStoreUtils;->INSTANCE:Lru/rustore/sdk/core/util/RuStoreUtils;

    .line 9
    .line 10
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/s1;->a:Landroid/content/Context;

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Lru/rustore/sdk/core/util/RuStoreUtils;->isRuStoreInstalled(Landroid/content/Context;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    new-instance v0, Lru/rustore/sdk/core/exception/RuStoreNotInstalledException;

    .line 19
    .line 20
    invoke-direct {v0}, Lru/rustore/sdk/core/exception/RuStoreNotInstalledException;-><init>()V

    .line 21
    .line 22
    .line 23
    invoke-interface {p1, v0}, Lru/rustore/sdk/reactive/single/SingleEmitter;->error(Ljava/lang/Throwable;)V

    .line 24
    .line 25
    .line 26
    goto :goto_1

    .line 27
    :catchall_0
    move-exception v0

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    new-instance v0, Landroid/content/Intent;

    .line 30
    .line 31
    const-string v1, "ru.vk.store.provider.RuStorePaymentInfoProvider"

    .line 32
    .line 33
    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/s1;->a:Landroid/content/Context;

    .line 37
    .line 38
    invoke-virtual {v1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    const/4 v2, 0x0

    .line 43
    invoke-virtual {v1, v0, v2}, Landroid/content/pm/PackageManager;->queryIntentServices(Landroid/content/Intent;I)Ljava/util/List;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    invoke-static {v1}, Lru/rustore/sdk/core/util/CollectionExtKt;->findRuStoreServiceComponentName(Ljava/util/List;)Landroid/content/ComponentName;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    if-nez v1, :cond_1

    .line 52
    .line 53
    new-instance v0, Lru/rustore/sdk/core/exception/RuStoreOutdatedException;

    .line 54
    .line 55
    invoke-direct {v0}, Lru/rustore/sdk/core/exception/RuStoreOutdatedException;-><init>()V

    .line 56
    .line 57
    .line 58
    invoke-interface {p1, v0}, Lru/rustore/sdk/reactive/single/SingleEmitter;->error(Ljava/lang/Throwable;)V

    .line 59
    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_1
    invoke-virtual {v0, v1}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 63
    .line 64
    .line 65
    new-instance v1, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 66
    .line 67
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 68
    .line 69
    .line 70
    new-instance v2, Lru/rustore/sdk/pay/internal/v1;

    .line 71
    .line 72
    new-instance v3, Lru/rustore/sdk/pay/model/PackageName;

    .line 73
    .line 74
    iget-object v4, p0, Lru/rustore/sdk/pay/internal/s1;->a:Landroid/content/Context;

    .line 75
    .line 76
    invoke-virtual {v4}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v4

    .line 80
    invoke-direct {v3, v4}, Lru/rustore/sdk/pay/model/PackageName;-><init>(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    iget-boolean v4, p0, Lru/rustore/sdk/pay/internal/s1;->b:Z

    .line 84
    .line 85
    new-instance v5, Lru/rustore/sdk/pay/internal/p1;

    .line 86
    .line 87
    invoke-direct {v5, p1}, Lru/rustore/sdk/pay/internal/p1;-><init>(Lru/rustore/sdk/reactive/single/SingleEmitter;)V

    .line 88
    .line 89
    .line 90
    new-instance v6, Lru/rustore/sdk/pay/internal/q1;

    .line 91
    .line 92
    invoke-direct {v6, p1}, Lru/rustore/sdk/pay/internal/q1;-><init>(Lru/rustore/sdk/reactive/single/SingleEmitter;)V

    .line 93
    .line 94
    .line 95
    invoke-direct {v2, v3, v4, v5, v6}, Lru/rustore/sdk/pay/internal/v1;-><init>(Lru/rustore/sdk/pay/model/PackageName;ZLru/rustore/sdk/pay/internal/p1;Lru/rustore/sdk/pay/internal/q1;)V

    .line 96
    .line 97
    .line 98
    iput-object v2, v1, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 99
    .line 100
    new-instance v2, Lru/rustore/sdk/pay/internal/r1;

    .line 101
    .line 102
    iget-object v3, p0, Lru/rustore/sdk/pay/internal/s1;->a:Landroid/content/Context;

    .line 103
    .line 104
    invoke-direct {v2, v3, v1}, Lru/rustore/sdk/pay/internal/r1;-><init>(Landroid/content/Context;Lkotlin/jvm/internal/Ref$ObjectRef;)V

    .line 105
    .line 106
    .line 107
    invoke-interface {p1, v2}, Lru/rustore/sdk/reactive/single/SingleEmitter;->onFinish(Lkotlin/jvm/functions/Function0;)V

    .line 108
    .line 109
    .line 110
    iget-object v2, p0, Lru/rustore/sdk/pay/internal/s1;->a:Landroid/content/Context;

    .line 111
    .line 112
    iget-object v1, v1, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 113
    .line 114
    check-cast v1, Landroid/content/ServiceConnection;

    .line 115
    .line 116
    const/4 v3, 0x1

    .line 117
    invoke-virtual {v2, v0, v1, v3}, Landroid/content/Context;->bindService(Landroid/content/Intent;Landroid/content/ServiceConnection;I)Z

    .line 118
    .line 119
    .line 120
    move-result v0

    .line 121
    if-nez v0, :cond_2

    .line 122
    .line 123
    new-instance v0, Lru/rustore/sdk/core/exception/RuStoreOutdatedException;

    .line 124
    .line 125
    invoke-direct {v0}, Lru/rustore/sdk/core/exception/RuStoreOutdatedException;-><init>()V

    .line 126
    .line 127
    .line 128
    invoke-interface {p1, v0}, Lru/rustore/sdk/reactive/single/SingleEmitter;->error(Ljava/lang/Throwable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 129
    .line 130
    .line 131
    goto :goto_1

    .line 132
    :goto_0
    invoke-interface {p1, v0}, Lru/rustore/sdk/reactive/single/SingleEmitter;->error(Ljava/lang/Throwable;)V

    .line 133
    .line 134
    .line 135
    :cond_2
    :goto_1
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 136
    .line 137
    return-object p1
.end method
