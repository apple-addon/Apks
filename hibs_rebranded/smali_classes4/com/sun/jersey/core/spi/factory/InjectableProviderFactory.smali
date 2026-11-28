.class public Lcom/sun/jersey/core/spi/factory/InjectableProviderFactory;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/sun/jersey/spi/inject/InjectableProviderContext;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/sun/jersey/core/spi/factory/InjectableProviderFactory$MetaInjectableProvider;
    }
.end annotation


# instance fields
.field private final ipm:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Class<",
            "+",
            "Ljava/lang/annotation/Annotation;",
            ">;",
            "Ljava/util/LinkedList<",
            "Lcom/sun/jersey/core/spi/factory/InjectableProviderFactory$MetaInjectableProvider;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/HashMap;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/sun/jersey/core/spi/factory/InjectableProviderFactory;->ipm:Ljava/util/Map;

    .line 10
    .line 11
    return-void
.end method

.method private findInjectableProviders(Ljava/lang/Class;Ljava/lang/Class;Lcom/sun/jersey/core/spi/component/ComponentScope;)Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "+",
            "Ljava/lang/annotation/Annotation;",
            ">;",
            "Ljava/lang/Class<",
            "*>;",
            "Lcom/sun/jersey/core/spi/component/ComponentScope;",
            ")",
            "Ljava/util/List<",
            "Lcom/sun/jersey/core/spi/factory/InjectableProviderFactory$MetaInjectableProvider;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1}, Lcom/sun/jersey/core/spi/factory/InjectableProviderFactory;->getList(Ljava/lang/Class;)Ljava/util/LinkedList;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p1}, Ljava/util/AbstractCollection;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_1

    .line 19
    .line 20
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Lcom/sun/jersey/core/spi/factory/InjectableProviderFactory$MetaInjectableProvider;

    .line 25
    .line 26
    iget-object v2, v1, Lcom/sun/jersey/core/spi/factory/InjectableProviderFactory$MetaInjectableProvider;->ip:Lcom/sun/jersey/spi/inject/InjectableProvider;

    .line 27
    .line 28
    invoke-interface {v2}, Lcom/sun/jersey/spi/inject/InjectableProvider;->getScope()Lcom/sun/jersey/core/spi/component/ComponentScope;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    if-ne p3, v2, :cond_0

    .line 33
    .line 34
    iget-object v2, v1, Lcom/sun/jersey/core/spi/factory/InjectableProviderFactory$MetaInjectableProvider;->cc:Ljava/lang/Class;

    .line 35
    .line 36
    invoke-virtual {v2, p2}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    if-eqz v2, :cond_0

    .line 41
    .line 42
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    return-object v0
.end method

.method private getList(Ljava/lang/Class;)Ljava/util/LinkedList;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "+",
            "Ljava/lang/annotation/Annotation;",
            ">;)",
            "Ljava/util/LinkedList<",
            "Lcom/sun/jersey/core/spi/factory/InjectableProviderFactory$MetaInjectableProvider;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/spi/factory/InjectableProviderFactory;->ipm:Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/util/LinkedList;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    new-instance v0, Ljava/util/LinkedList;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/LinkedList;-><init>()V

    .line 14
    .line 15
    .line 16
    iget-object v1, p0, Lcom/sun/jersey/core/spi/factory/InjectableProviderFactory;->ipm:Ljava/util/Map;

    .line 17
    .line 18
    invoke-interface {v1, p1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    :cond_0
    return-object v0
.end method

.method private getMetaArguments(Ljava/lang/Class;)[Ljava/lang/reflect/Type;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "+",
            "Lcom/sun/jersey/spi/inject/InjectableProvider;",
            ">;)[",
            "Ljava/lang/reflect/Type;"
        }
    .end annotation

    .line 1
    move-object v0, p1

    .line 2
    :goto_0
    const-class v1, Ljava/lang/Object;

    .line 3
    .line 4
    if-eq v0, v1, :cond_3

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/lang/Class;->getGenericInterfaces()[Ljava/lang/reflect/Type;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    array-length v2, v1

    .line 11
    const/4 v3, 0x0

    .line 12
    const/4 v4, 0x0

    .line 13
    :goto_1
    if-ge v4, v2, :cond_2

    .line 14
    .line 15
    aget-object v5, v1, v4

    .line 16
    .line 17
    instance-of v6, v5, Ljava/lang/reflect/ParameterizedType;

    .line 18
    .line 19
    if-eqz v6, :cond_1

    .line 20
    .line 21
    check-cast v5, Ljava/lang/reflect/ParameterizedType;

    .line 22
    .line 23
    invoke-interface {v5}, Ljava/lang/reflect/ParameterizedType;->getRawType()Ljava/lang/reflect/Type;

    .line 24
    .line 25
    .line 26
    move-result-object v6

    .line 27
    const-class v7, Lcom/sun/jersey/spi/inject/InjectableProvider;

    .line 28
    .line 29
    if-ne v6, v7, :cond_1

    .line 30
    .line 31
    invoke-interface {v5}, Ljava/lang/reflect/ParameterizedType;->getActualTypeArguments()[Ljava/lang/reflect/Type;

    .line 32
    .line 33
    .line 34
    move-result-object v5

    .line 35
    const/4 v6, 0x0

    .line 36
    :goto_2
    array-length v7, v5

    .line 37
    if-ge v6, v7, :cond_0

    .line 38
    .line 39
    aget-object v7, v5, v6

    .line 40
    .line 41
    invoke-direct {p0, v7, p1, v0}, Lcom/sun/jersey/core/spi/factory/InjectableProviderFactory;->getResolvedType(Ljava/lang/reflect/Type;Ljava/lang/Class;Ljava/lang/Class;)Ljava/lang/reflect/Type;

    .line 42
    .line 43
    .line 44
    move-result-object v7

    .line 45
    aput-object v7, v5, v6

    .line 46
    .line 47
    add-int/lit8 v6, v6, 0x1

    .line 48
    .line 49
    goto :goto_2

    .line 50
    :cond_0
    aget-object v6, v5, v3

    .line 51
    .line 52
    instance-of v6, v6, Ljava/lang/Class;

    .line 53
    .line 54
    if-eqz v6, :cond_1

    .line 55
    .line 56
    const/4 v6, 0x1

    .line 57
    aget-object v6, v5, v6

    .line 58
    .line 59
    instance-of v6, v6, Ljava/lang/Class;

    .line 60
    .line 61
    if-eqz v6, :cond_1

    .line 62
    .line 63
    return-object v5

    .line 64
    :cond_1
    add-int/lit8 v4, v4, 0x1

    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_2
    invoke-virtual {v0}, Ljava/lang/Class;->getSuperclass()Ljava/lang/Class;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    goto :goto_0

    .line 72
    :cond_3
    const/4 p1, 0x0

    .line 73
    return-object p1
.end method

.method private getResolvedType(Ljava/lang/reflect/Type;Ljava/lang/Class;Ljava/lang/Class;)Ljava/lang/reflect/Type;
    .locals 1

    .line 1
    instance-of v0, p1, Ljava/lang/Class;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object p1

    .line 6
    :cond_0
    instance-of v0, p1, Ljava/lang/reflect/TypeVariable;

    .line 7
    .line 8
    if-eqz v0, :cond_2

    .line 9
    .line 10
    move-object v0, p1

    .line 11
    check-cast v0, Ljava/lang/reflect/TypeVariable;

    .line 12
    .line 13
    invoke-static {p2, p3, v0}, Lcom/sun/jersey/core/reflection/ReflectionHelper;->resolveTypeVariable(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/reflect/TypeVariable;)Lcom/sun/jersey/core/reflection/ReflectionHelper$ClassTypePair;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    if-eqz p2, :cond_1

    .line 18
    .line 19
    iget-object p1, p2, Lcom/sun/jersey/core/reflection/ReflectionHelper$ClassTypePair;->c:Ljava/lang/Class;

    .line 20
    .line 21
    :cond_1
    return-object p1

    .line 22
    :cond_2
    instance-of p2, p1, Ljava/lang/reflect/ParameterizedType;

    .line 23
    .line 24
    if-eqz p2, :cond_3

    .line 25
    .line 26
    check-cast p1, Ljava/lang/reflect/ParameterizedType;

    .line 27
    .line 28
    invoke-interface {p1}, Ljava/lang/reflect/ParameterizedType;->getRawType()Ljava/lang/reflect/Type;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    :cond_3
    return-object p1
.end method


# virtual methods
.method public final add(Lcom/sun/jersey/spi/inject/InjectableProvider;)V
    .locals 4

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, v0}, Lcom/sun/jersey/core/spi/factory/InjectableProviderFactory;->getMetaArguments(Ljava/lang/Class;)[Ljava/lang/reflect/Type;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    new-instance v1, Lcom/sun/jersey/core/spi/factory/InjectableProviderFactory$MetaInjectableProvider;

    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    aget-object v2, v0, v2

    .line 15
    .line 16
    check-cast v2, Ljava/lang/Class;

    .line 17
    .line 18
    const/4 v3, 0x1

    .line 19
    aget-object v0, v0, v3

    .line 20
    .line 21
    check-cast v0, Ljava/lang/Class;

    .line 22
    .line 23
    invoke-direct {v1, p1, v2, v0}, Lcom/sun/jersey/core/spi/factory/InjectableProviderFactory$MetaInjectableProvider;-><init>(Lcom/sun/jersey/spi/inject/InjectableProvider;Ljava/lang/Class;Ljava/lang/Class;)V

    .line 24
    .line 25
    .line 26
    iget-object p1, v1, Lcom/sun/jersey/core/spi/factory/InjectableProviderFactory$MetaInjectableProvider;->ac:Ljava/lang/Class;

    .line 27
    .line 28
    invoke-direct {p0, p1}, Lcom/sun/jersey/core/spi/factory/InjectableProviderFactory;->getList(Ljava/lang/Class;)Ljava/util/LinkedList;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {p1, v1}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    :cond_0
    return-void
.end method

.method public final configure(Lcom/sun/jersey/core/spi/component/ProviderServices;)V
    .locals 2

    .line 1
    new-instance v0, Lcom/sun/jersey/core/spi/factory/InjectableProviderFactory$1;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/sun/jersey/core/spi/factory/InjectableProviderFactory$1;-><init>(Lcom/sun/jersey/core/spi/factory/InjectableProviderFactory;)V

    .line 4
    .line 5
    .line 6
    const-class v1, Lcom/sun/jersey/spi/inject/InjectableProvider;

    .line 7
    .line 8
    invoke-virtual {p1, v1, v0}, Lcom/sun/jersey/core/spi/component/ProviderServices;->getProvidersAndServices(Ljava/lang/Class;Lcom/sun/jersey/core/spi/component/ProviderServices$ProviderListener;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final configureProviders(Lcom/sun/jersey/core/spi/component/ProviderServices;)V
    .locals 2

    .line 1
    new-instance v0, Lcom/sun/jersey/core/spi/factory/InjectableProviderFactory$2;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/sun/jersey/core/spi/factory/InjectableProviderFactory$2;-><init>(Lcom/sun/jersey/core/spi/factory/InjectableProviderFactory;)V

    .line 4
    .line 5
    .line 6
    const-class v1, Lcom/sun/jersey/spi/inject/InjectableProvider;

    .line 7
    .line 8
    invoke-virtual {p1, v1, v0}, Lcom/sun/jersey/core/spi/component/ProviderServices;->getProviders(Ljava/lang/Class;Lcom/sun/jersey/core/spi/component/ProviderServices$ProviderListener;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final getInjectable(Ljava/lang/Class;Lcom/sun/jersey/core/spi/component/ComponentContext;Ljava/lang/annotation/Annotation;Ljava/lang/Object;Lcom/sun/jersey/core/spi/component/ComponentScope;)Lcom/sun/jersey/spi/inject/Injectable;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<A::",
            "Ljava/lang/annotation/Annotation;",
            "C:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "+",
            "Ljava/lang/annotation/Annotation;",
            ">;",
            "Lcom/sun/jersey/core/spi/component/ComponentContext;",
            "TA;TC;",
            "Lcom/sun/jersey/core/spi/component/ComponentScope;",
            ")",
            "Lcom/sun/jersey/spi/inject/Injectable;"
        }
    .end annotation

    .line 1
    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-direct {p0, p1, v0, p5}, Lcom/sun/jersey/core/spi/factory/InjectableProviderFactory;->findInjectableProviders(Ljava/lang/Class;Ljava/lang/Class;Lcom/sun/jersey/core/spi/component/ComponentScope;)Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p5

    if-eqz p5, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p5

    check-cast p5, Lcom/sun/jersey/core/spi/factory/InjectableProviderFactory$MetaInjectableProvider;

    .line 2
    iget-object p5, p5, Lcom/sun/jersey/core/spi/factory/InjectableProviderFactory$MetaInjectableProvider;->ip:Lcom/sun/jersey/spi/inject/InjectableProvider;

    invoke-interface {p5, p2, p3, p4}, Lcom/sun/jersey/spi/inject/InjectableProvider;->getInjectable(Lcom/sun/jersey/core/spi/component/ComponentContext;Ljava/lang/annotation/Annotation;Ljava/lang/Object;)Lcom/sun/jersey/spi/inject/Injectable;

    move-result-object p5

    if-eqz p5, :cond_0

    return-object p5

    :cond_1
    const/4 p1, 0x0

    return-object p1
.end method

.method public final getInjectable(Ljava/lang/Class;Lcom/sun/jersey/core/spi/component/ComponentContext;Ljava/lang/annotation/Annotation;Ljava/lang/Object;Ljava/util/List;)Lcom/sun/jersey/spi/inject/Injectable;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<A::",
            "Ljava/lang/annotation/Annotation;",
            "C:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "+",
            "Ljava/lang/annotation/Annotation;",
            ">;",
            "Lcom/sun/jersey/core/spi/component/ComponentContext;",
            "TA;TC;",
            "Ljava/util/List<",
            "Lcom/sun/jersey/core/spi/component/ComponentScope;",
            ">;)",
            "Lcom/sun/jersey/spi/inject/Injectable;"
        }
    .end annotation

    .line 3
    invoke-interface {p5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p5

    :cond_0
    invoke-interface {p5}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    move-object v6, v0

    check-cast v6, Lcom/sun/jersey/core/spi/component/ComponentScope;

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    .line 4
    invoke-virtual/range {v1 .. v6}, Lcom/sun/jersey/core/spi/factory/InjectableProviderFactory;->getInjectable(Ljava/lang/Class;Lcom/sun/jersey/core/spi/component/ComponentContext;Ljava/lang/annotation/Annotation;Ljava/lang/Object;Lcom/sun/jersey/core/spi/component/ComponentScope;)Lcom/sun/jersey/spi/inject/Injectable;

    move-result-object v0

    if-eqz v0, :cond_0

    return-object v0

    :cond_1
    const/4 p1, 0x0

    return-object p1
.end method

.method public getInjectableWithScope(Ljava/lang/Class;Lcom/sun/jersey/core/spi/component/ComponentContext;Ljava/lang/annotation/Annotation;Ljava/lang/Object;Ljava/util/List;)Lcom/sun/jersey/spi/inject/InjectableProviderContext$InjectableScopePair;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<A::",
            "Ljava/lang/annotation/Annotation;",
            "C:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "+",
            "Ljava/lang/annotation/Annotation;",
            ">;",
            "Lcom/sun/jersey/core/spi/component/ComponentContext;",
            "TA;TC;",
            "Ljava/util/List<",
            "Lcom/sun/jersey/core/spi/component/ComponentScope;",
            ">;)",
            "Lcom/sun/jersey/spi/inject/InjectableProviderContext$InjectableScopePair;"
        }
    .end annotation

    .line 1
    invoke-interface {p5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 2
    .line 3
    .line 4
    move-result-object p5

    .line 5
    :cond_0
    invoke-interface {p5}, Ljava/util/Iterator;->hasNext()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    invoke-interface {p5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Lcom/sun/jersey/core/spi/component/ComponentScope;

    .line 16
    .line 17
    move-object v1, p0

    .line 18
    move-object v2, p1

    .line 19
    move-object v3, p2

    .line 20
    move-object v4, p3

    .line 21
    move-object v5, p4

    .line 22
    move-object v6, v0

    .line 23
    invoke-virtual/range {v1 .. v6}, Lcom/sun/jersey/core/spi/factory/InjectableProviderFactory;->getInjectable(Ljava/lang/Class;Lcom/sun/jersey/core/spi/component/ComponentContext;Ljava/lang/annotation/Annotation;Ljava/lang/Object;Lcom/sun/jersey/core/spi/component/ComponentScope;)Lcom/sun/jersey/spi/inject/Injectable;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    if-eqz v1, :cond_0

    .line 28
    .line 29
    new-instance p1, Lcom/sun/jersey/spi/inject/InjectableProviderContext$InjectableScopePair;

    .line 30
    .line 31
    invoke-direct {p1, v1, v0}, Lcom/sun/jersey/spi/inject/InjectableProviderContext$InjectableScopePair;-><init>(Lcom/sun/jersey/spi/inject/Injectable;Lcom/sun/jersey/core/spi/component/ComponentScope;)V

    .line 32
    .line 33
    .line 34
    return-object p1

    .line 35
    :cond_1
    const/4 p1, 0x0

    .line 36
    return-object p1
.end method

.method public isAnnotationRegistered(Ljava/lang/Class;Ljava/lang/Class;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "+",
            "Ljava/lang/annotation/Annotation;",
            ">;",
            "Ljava/lang/Class<",
            "*>;)Z"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lcom/sun/jersey/core/spi/factory/InjectableProviderFactory;->getList(Ljava/lang/Class;)Ljava/util/LinkedList;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Ljava/util/AbstractCollection;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    :cond_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Lcom/sun/jersey/core/spi/factory/InjectableProviderFactory$MetaInjectableProvider;

    .line 20
    .line 21
    iget-object v0, v0, Lcom/sun/jersey/core/spi/factory/InjectableProviderFactory$MetaInjectableProvider;->cc:Ljava/lang/Class;

    .line 22
    .line 23
    invoke-virtual {v0, p2}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_0

    .line 28
    .line 29
    const/4 p1, 0x1

    .line 30
    return p1

    .line 31
    :cond_1
    const/4 p1, 0x0

    .line 32
    return p1
.end method

.method public isInjectableProviderRegistered(Ljava/lang/Class;Ljava/lang/Class;Lcom/sun/jersey/core/spi/component/ComponentScope;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "+",
            "Ljava/lang/annotation/Annotation;",
            ">;",
            "Ljava/lang/Class<",
            "*>;",
            "Lcom/sun/jersey/core/spi/component/ComponentScope;",
            ")Z"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/sun/jersey/core/spi/factory/InjectableProviderFactory;->findInjectableProviders(Ljava/lang/Class;Ljava/lang/Class;Lcom/sun/jersey/core/spi/component/ComponentScope;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    xor-int/lit8 p1, p1, 0x1

    .line 10
    .line 11
    return p1
.end method

.method public final update(Lcom/sun/jersey/core/spi/factory/InjectableProviderFactory;)V
    .locals 2

    .line 1
    iget-object p1, p1, Lcom/sun/jersey/core/spi/factory/InjectableProviderFactory;->ipm:Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Ljava/util/Map$Entry;

    .line 22
    .line 23
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    check-cast v1, Ljava/lang/Class;

    .line 28
    .line 29
    invoke-direct {p0, v1}, Lcom/sun/jersey/core/spi/factory/InjectableProviderFactory;->getList(Ljava/lang/Class;)Ljava/util/LinkedList;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    check-cast v0, Ljava/util/Collection;

    .line 38
    .line 39
    invoke-virtual {v1, v0}, Ljava/util/LinkedList;->addAll(Ljava/util/Collection;)Z

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    return-void
.end method
