.class Lcom/sun/jersey/api/client/Client$ComponentProcessorFactoryImpl;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/sun/jersey/core/spi/component/ioc/IoCComponentProcessorFactory;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/sun/jersey/api/client/Client;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "ComponentProcessorFactoryImpl"
.end annotation


# instance fields
.field private final injectableFactory:Lcom/sun/jersey/core/spi/factory/InjectableProviderFactory;

.field final synthetic this$0:Lcom/sun/jersey/api/client/Client;


# direct methods
.method public constructor <init>(Lcom/sun/jersey/api/client/Client;Lcom/sun/jersey/core/spi/factory/InjectableProviderFactory;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/sun/jersey/api/client/Client$ComponentProcessorFactoryImpl;->this$0:Lcom/sun/jersey/api/client/Client;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/sun/jersey/api/client/Client$ComponentProcessorFactoryImpl;->injectableFactory:Lcom/sun/jersey/core/spi/factory/InjectableProviderFactory;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public get(Ljava/lang/Class;Lcom/sun/jersey/core/spi/component/ComponentScope;)Lcom/sun/jersey/core/spi/component/ioc/IoCComponentProcessor;
    .locals 1

    .line 1
    new-instance p2, Lcom/sun/jersey/core/spi/component/ComponentInjector;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/sun/jersey/api/client/Client$ComponentProcessorFactoryImpl;->injectableFactory:Lcom/sun/jersey/core/spi/factory/InjectableProviderFactory;

    .line 4
    .line 5
    invoke-direct {p2, v0, p1}, Lcom/sun/jersey/core/spi/component/ComponentInjector;-><init>(Lcom/sun/jersey/spi/inject/InjectableProviderContext;Ljava/lang/Class;)V

    .line 6
    .line 7
    .line 8
    new-instance p1, Lcom/sun/jersey/api/client/Client$ComponentProcessorFactoryImpl$1;

    .line 9
    .line 10
    invoke-direct {p1, p0, p2}, Lcom/sun/jersey/api/client/Client$ComponentProcessorFactoryImpl$1;-><init>(Lcom/sun/jersey/api/client/Client$ComponentProcessorFactoryImpl;Lcom/sun/jersey/core/spi/component/ComponentInjector;)V

    .line 11
    .line 12
    .line 13
    return-object p1
.end method

.method public getScope(Ljava/lang/Class;)Lcom/sun/jersey/core/spi/component/ComponentScope;
    .locals 0

    .line 1
    sget-object p1, Lcom/sun/jersey/core/spi/component/ComponentScope;->Singleton:Lcom/sun/jersey/core/spi/component/ComponentScope;

    .line 2
    .line 3
    return-object p1
.end method
