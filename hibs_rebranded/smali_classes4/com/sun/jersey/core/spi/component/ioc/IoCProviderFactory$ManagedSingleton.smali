.class Lcom/sun/jersey/core/spi/component/ioc/IoCProviderFactory$ManagedSingleton;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/sun/jersey/core/spi/component/ComponentProvider;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/sun/jersey/core/spi/component/ioc/IoCProviderFactory;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "ManagedSingleton"
.end annotation


# instance fields
.field private final o:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lcom/sun/jersey/spi/inject/InjectableProviderContext;Lcom/sun/jersey/core/spi/component/ioc/IoCInstantiatedComponentProvider;Ljava/lang/Class;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/sun/jersey/core/spi/component/ComponentInjector;

    .line 5
    .line 6
    invoke-direct {v0, p1, p3}, Lcom/sun/jersey/core/spi/component/ComponentInjector;-><init>(Lcom/sun/jersey/spi/inject/InjectableProviderContext;Ljava/lang/Class;)V

    .line 7
    .line 8
    .line 9
    invoke-interface {p2}, Lcom/sun/jersey/core/spi/component/ComponentProvider;->getInstance()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iput-object p1, p0, Lcom/sun/jersey/core/spi/component/ioc/IoCProviderFactory$ManagedSingleton;->o:Ljava/lang/Object;

    .line 14
    .line 15
    invoke-interface {p2, p1}, Lcom/sun/jersey/core/spi/component/ioc/IoCInstantiatedComponentProvider;->getInjectableInstance(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {v0, p1}, Lcom/sun/jersey/core/spi/component/ComponentInjector;->inject(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public getInstance()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/spi/component/ioc/IoCProviderFactory$ManagedSingleton;->o:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method
