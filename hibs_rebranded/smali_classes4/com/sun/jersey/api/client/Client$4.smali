.class Lcom/sun/jersey/api/client/Client$4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/sun/jersey/spi/inject/InjectableProvider;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/sun/jersey/api/client/Client;->init(Lcom/sun/jersey/api/client/ClientHandler;Lcom/sun/jersey/api/client/config/ClientConfig;Lcom/sun/jersey/core/spi/component/ioc/IoCComponentProviderFactory;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/sun/jersey/spi/inject/InjectableProvider<",
        "Ljavax/ws/rs/core/Context;",
        "Ljava/lang/reflect/Type;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/sun/jersey/api/client/Client;

.field final synthetic val$injectableFactory:Lcom/sun/jersey/core/spi/factory/InjectableProviderFactory;


# direct methods
.method public constructor <init>(Lcom/sun/jersey/api/client/Client;Lcom/sun/jersey/core/spi/factory/InjectableProviderFactory;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/sun/jersey/api/client/Client$4;->this$0:Lcom/sun/jersey/api/client/Client;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/sun/jersey/api/client/Client$4;->val$injectableFactory:Lcom/sun/jersey/core/spi/factory/InjectableProviderFactory;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public bridge synthetic getInjectable(Lcom/sun/jersey/core/spi/component/ComponentContext;Ljava/lang/annotation/Annotation;Ljava/lang/Object;)Lcom/sun/jersey/spi/inject/Injectable;
    .locals 0

    .line 1
    check-cast p2, Ljavax/ws/rs/core/Context;

    check-cast p3, Ljava/lang/reflect/Type;

    invoke-virtual {p0, p1, p2, p3}, Lcom/sun/jersey/api/client/Client$4;->getInjectable(Lcom/sun/jersey/core/spi/component/ComponentContext;Ljavax/ws/rs/core/Context;Ljava/lang/reflect/Type;)Lcom/sun/jersey/spi/inject/Injectable;

    move-result-object p1

    return-object p1
.end method

.method public getInjectable(Lcom/sun/jersey/core/spi/component/ComponentContext;Ljavax/ws/rs/core/Context;Ljava/lang/reflect/Type;)Lcom/sun/jersey/spi/inject/Injectable;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/sun/jersey/core/spi/component/ComponentContext;",
            "Ljavax/ws/rs/core/Context;",
            "Ljava/lang/reflect/Type;",
            ")",
            "Lcom/sun/jersey/spi/inject/Injectable<",
            "Lcom/sun/jersey/spi/inject/Injectable;",
            ">;"
        }
    .end annotation

    .line 2
    instance-of v0, p3, Ljava/lang/reflect/ParameterizedType;

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    .line 3
    check-cast p3, Ljava/lang/reflect/ParameterizedType;

    .line 4
    invoke-interface {p3}, Ljava/lang/reflect/ParameterizedType;->getRawType()Ljava/lang/reflect/Type;

    move-result-object v0

    const-class v2, Lcom/sun/jersey/spi/inject/Injectable;

    if-ne v0, v2, :cond_1

    .line 5
    invoke-interface {p3}, Ljava/lang/reflect/ParameterizedType;->getActualTypeArguments()[Ljava/lang/reflect/Type;

    move-result-object v0

    array-length v0, v0

    const/4 v2, 0x1

    if-ne v0, v2, :cond_1

    .line 6
    iget-object v3, p0, Lcom/sun/jersey/api/client/Client$4;->val$injectableFactory:Lcom/sun/jersey/core/spi/factory/InjectableProviderFactory;

    invoke-interface {p2}, Ljava/lang/annotation/Annotation;->annotationType()Ljava/lang/Class;

    move-result-object v4

    invoke-interface {p3}, Ljava/lang/reflect/ParameterizedType;->getActualTypeArguments()[Ljava/lang/reflect/Type;

    move-result-object p3

    const/4 v0, 0x0

    aget-object v7, p3, v0

    sget-object v8, Lcom/sun/jersey/core/spi/component/ComponentScope;->PERREQUEST_UNDEFINED_SINGLETON:Ljava/util/List;

    move-object v5, p1

    move-object v6, p2

    invoke-virtual/range {v3 .. v8}, Lcom/sun/jersey/core/spi/factory/InjectableProviderFactory;->getInjectable(Ljava/lang/Class;Lcom/sun/jersey/core/spi/component/ComponentContext;Ljava/lang/annotation/Annotation;Ljava/lang/Object;Ljava/util/List;)Lcom/sun/jersey/spi/inject/Injectable;

    move-result-object p1

    if-nez p1, :cond_0

    return-object v1

    .line 7
    :cond_0
    new-instance p2, Lcom/sun/jersey/api/client/Client$4$1;

    invoke-direct {p2, p0, p1}, Lcom/sun/jersey/api/client/Client$4$1;-><init>(Lcom/sun/jersey/api/client/Client$4;Lcom/sun/jersey/spi/inject/Injectable;)V

    return-object p2

    :cond_1
    return-object v1
.end method

.method public getScope()Lcom/sun/jersey/core/spi/component/ComponentScope;
    .locals 1

    .line 1
    sget-object v0, Lcom/sun/jersey/core/spi/component/ComponentScope;->Singleton:Lcom/sun/jersey/core/spi/component/ComponentScope;

    .line 2
    .line 3
    return-object v0
.end method
