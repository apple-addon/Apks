.class public Lcom/sun/jersey/core/spi/component/ioc/IoCProviderFactory;
.super Lcom/sun/jersey/core/spi/component/ProviderFactory;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/sun/jersey/core/spi/component/ioc/IoCProviderFactory$ProxiedSingletonWrapper;,
        Lcom/sun/jersey/core/spi/component/ioc/IoCProviderFactory$FullyManagedSingleton;,
        Lcom/sun/jersey/core/spi/component/ioc/IoCProviderFactory$ManagedSingleton;,
        Lcom/sun/jersey/core/spi/component/ioc/IoCProviderFactory$InstantiatedSingleton;
    }
.end annotation


# instance fields
.field private final factories:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/sun/jersey/core/spi/component/ioc/IoCComponentProviderFactory;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/sun/jersey/spi/inject/InjectableProviderContext;Lcom/sun/jersey/core/spi/component/ioc/IoCComponentProviderFactory;)V
    .locals 0

    .line 1
    invoke-static {p2}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p2

    invoke-direct {p0, p1, p2}, Lcom/sun/jersey/core/spi/component/ioc/IoCProviderFactory;-><init>(Lcom/sun/jersey/spi/inject/InjectableProviderContext;Ljava/util/List;)V

    return-void
.end method

.method public constructor <init>(Lcom/sun/jersey/spi/inject/InjectableProviderContext;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/sun/jersey/spi/inject/InjectableProviderContext;",
            "Ljava/util/List<",
            "Lcom/sun/jersey/core/spi/component/ioc/IoCComponentProviderFactory;",
            ">;)V"
        }
    .end annotation

    .line 2
    invoke-direct {p0, p1}, Lcom/sun/jersey/core/spi/component/ProviderFactory;-><init>(Lcom/sun/jersey/spi/inject/InjectableProviderContext;)V

    .line 3
    iput-object p2, p0, Lcom/sun/jersey/core/spi/component/ioc/IoCProviderFactory;->factories:Ljava/util/List;

    return-void
.end method

.method public static synthetic access$000()Ljava/util/logging/Logger;
    .locals 1

    .line 1
    sget-object v0, Lcom/sun/jersey/core/spi/component/ProviderFactory;->LOGGER:Ljava/util/logging/Logger;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic access$100()Ljava/util/logging/Logger;
    .locals 1

    .line 1
    sget-object v0, Lcom/sun/jersey/core/spi/component/ProviderFactory;->LOGGER:Ljava/util/logging/Logger;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic access$200()Ljava/util/logging/Logger;
    .locals 1

    .line 1
    sget-object v0, Lcom/sun/jersey/core/spi/component/ProviderFactory;->LOGGER:Ljava/util/logging/Logger;

    .line 2
    .line 3
    return-object v0
.end method

.method private wrap(Ljava/lang/Class;Lcom/sun/jersey/core/spi/component/ioc/IoCComponentProvider;)Lcom/sun/jersey/core/spi/component/ComponentProvider;
    .locals 2

    .line 1
    instance-of v0, p2, Lcom/sun/jersey/core/spi/component/ioc/IoCManagedComponentProvider;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    check-cast p2, Lcom/sun/jersey/core/spi/component/ioc/IoCManagedComponentProvider;

    .line 6
    .line 7
    invoke-interface {p2}, Lcom/sun/jersey/core/spi/component/ioc/IoCManagedComponentProvider;->getScope()Lcom/sun/jersey/core/spi/component/ComponentScope;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sget-object v1, Lcom/sun/jersey/core/spi/component/ComponentScope;->Singleton:Lcom/sun/jersey/core/spi/component/ComponentScope;

    .line 12
    .line 13
    if-ne v0, v1, :cond_0

    .line 14
    .line 15
    new-instance v0, Lcom/sun/jersey/core/spi/component/ioc/IoCProviderFactory$ManagedSingleton;

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/sun/jersey/core/spi/component/ProviderFactory;->getInjectableProviderContext()Lcom/sun/jersey/spi/inject/InjectableProviderContext;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-direct {v0, v1, p2, p1}, Lcom/sun/jersey/core/spi/component/ioc/IoCProviderFactory$ManagedSingleton;-><init>(Lcom/sun/jersey/spi/inject/InjectableProviderContext;Lcom/sun/jersey/core/spi/component/ioc/IoCInstantiatedComponentProvider;Ljava/lang/Class;)V

    .line 22
    .line 23
    .line 24
    return-object v0

    .line 25
    :cond_0
    new-instance p2, Ljava/lang/RuntimeException;

    .line 26
    .line 27
    new-instance v0, Ljava/lang/StringBuilder;

    .line 28
    .line 29
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 30
    .line 31
    .line 32
    const-string v1, "The scope of the component "

    .line 33
    .line 34
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    const-string p1, " must be a singleton"

    .line 41
    .line 42
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-direct {p2, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    throw p2

    .line 53
    :cond_1
    instance-of v0, p2, Lcom/sun/jersey/core/spi/component/ioc/IoCFullyManagedComponentProvider;

    .line 54
    .line 55
    if-eqz v0, :cond_2

    .line 56
    .line 57
    check-cast p2, Lcom/sun/jersey/core/spi/component/ioc/IoCFullyManagedComponentProvider;

    .line 58
    .line 59
    new-instance p1, Lcom/sun/jersey/core/spi/component/ioc/IoCProviderFactory$FullyManagedSingleton;

    .line 60
    .line 61
    invoke-interface {p2}, Lcom/sun/jersey/core/spi/component/ComponentProvider;->getInstance()Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object p2

    .line 65
    invoke-direct {p1, p2}, Lcom/sun/jersey/core/spi/component/ioc/IoCProviderFactory$FullyManagedSingleton;-><init>(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    return-object p1

    .line 69
    :cond_2
    instance-of v0, p2, Lcom/sun/jersey/core/spi/component/ioc/IoCInstantiatedComponentProvider;

    .line 70
    .line 71
    if-eqz v0, :cond_3

    .line 72
    .line 73
    check-cast p2, Lcom/sun/jersey/core/spi/component/ioc/IoCInstantiatedComponentProvider;

    .line 74
    .line 75
    new-instance v0, Lcom/sun/jersey/core/spi/component/ioc/IoCProviderFactory$InstantiatedSingleton;

    .line 76
    .line 77
    invoke-virtual {p0}, Lcom/sun/jersey/core/spi/component/ProviderFactory;->getInjectableProviderContext()Lcom/sun/jersey/spi/inject/InjectableProviderContext;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    invoke-direct {v0, v1, p2, p1}, Lcom/sun/jersey/core/spi/component/ioc/IoCProviderFactory$InstantiatedSingleton;-><init>(Lcom/sun/jersey/spi/inject/InjectableProviderContext;Lcom/sun/jersey/core/spi/component/ioc/IoCInstantiatedComponentProvider;Ljava/lang/Class;)V

    .line 82
    .line 83
    .line 84
    return-object v0

    .line 85
    :cond_3
    instance-of v0, p2, Lcom/sun/jersey/core/spi/component/ioc/IoCProxiedComponentProvider;

    .line 86
    .line 87
    if-eqz v0, :cond_5

    .line 88
    .line 89
    check-cast p2, Lcom/sun/jersey/core/spi/component/ioc/IoCProxiedComponentProvider;

    .line 90
    .line 91
    invoke-super {p0, p1}, Lcom/sun/jersey/core/spi/component/ProviderFactory;->_getComponentProvider(Ljava/lang/Class;)Lcom/sun/jersey/core/spi/component/ComponentProvider;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    if-nez v0, :cond_4

    .line 96
    .line 97
    const/4 p1, 0x0

    .line 98
    return-object p1

    .line 99
    :cond_4
    new-instance v1, Lcom/sun/jersey/core/spi/component/ioc/IoCProviderFactory$ProxiedSingletonWrapper;

    .line 100
    .line 101
    invoke-direct {v1, p2, v0, p1}, Lcom/sun/jersey/core/spi/component/ioc/IoCProviderFactory$ProxiedSingletonWrapper;-><init>(Lcom/sun/jersey/core/spi/component/ioc/IoCProxiedComponentProvider;Lcom/sun/jersey/core/spi/component/ComponentProvider;Ljava/lang/Class;)V

    .line 102
    .line 103
    .line 104
    return-object v1

    .line 105
    :cond_5
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 106
    .line 107
    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 108
    .line 109
    .line 110
    throw p1
.end method


# virtual methods
.method public _getComponentProvider(Ljava/lang/Class;)Lcom/sun/jersey/core/spi/component/ComponentProvider;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/spi/component/ioc/IoCProviderFactory;->factories:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    if-eqz v2, :cond_1

    .line 13
    .line 14
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    check-cast v1, Lcom/sun/jersey/core/spi/component/ioc/IoCComponentProviderFactory;

    .line 19
    .line 20
    invoke-interface {v1, p1}, Lcom/sun/jersey/core/spi/component/ioc/IoCComponentProviderFactory;->getComponentProvider(Ljava/lang/Class;)Lcom/sun/jersey/core/spi/component/ioc/IoCComponentProvider;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    if-eqz v1, :cond_0

    .line 25
    .line 26
    :cond_1
    if-nez v1, :cond_2

    .line 27
    .line 28
    invoke-super {p0, p1}, Lcom/sun/jersey/core/spi/component/ProviderFactory;->_getComponentProvider(Ljava/lang/Class;)Lcom/sun/jersey/core/spi/component/ComponentProvider;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    goto :goto_0

    .line 33
    :cond_2
    invoke-direct {p0, p1, v1}, Lcom/sun/jersey/core/spi/component/ioc/IoCProviderFactory;->wrap(Ljava/lang/Class;Lcom/sun/jersey/core/spi/component/ioc/IoCComponentProvider;)Lcom/sun/jersey/core/spi/component/ComponentProvider;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    :goto_0
    return-object p1
.end method
