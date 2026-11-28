.class Lcom/sun/jersey/core/spi/component/ioc/IoCProviderFactory$InstantiatedSingleton;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/sun/jersey/core/spi/component/ComponentProvider;
.implements Lcom/sun/jersey/core/spi/component/ProviderFactory$Destroyable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/sun/jersey/core/spi/component/ioc/IoCProviderFactory;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "InstantiatedSingleton"
.end annotation


# instance fields
.field private final cd:Lcom/sun/jersey/core/spi/component/ComponentDestructor;

.field private final destroyable:Lcom/sun/jersey/core/spi/component/ioc/IoCDestroyable;

.field private final o:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lcom/sun/jersey/spi/inject/InjectableProviderContext;Lcom/sun/jersey/core/spi/component/ioc/IoCInstantiatedComponentProvider;Ljava/lang/Class;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    instance-of v0, p2, Lcom/sun/jersey/core/spi/component/ioc/IoCDestroyable;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    move-object v0, p2

    .line 10
    check-cast v0, Lcom/sun/jersey/core/spi/component/ioc/IoCDestroyable;

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move-object v0, v1

    .line 14
    :goto_0
    iput-object v0, p0, Lcom/sun/jersey/core/spi/component/ioc/IoCProviderFactory$InstantiatedSingleton;->destroyable:Lcom/sun/jersey/core/spi/component/ioc/IoCDestroyable;

    .line 15
    .line 16
    invoke-interface {p2}, Lcom/sun/jersey/core/spi/component/ComponentProvider;->getInstance()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    iput-object v2, p0, Lcom/sun/jersey/core/spi/component/ioc/IoCProviderFactory$InstantiatedSingleton;->o:Ljava/lang/Object;

    .line 21
    .line 22
    if-nez v0, :cond_1

    .line 23
    .line 24
    new-instance v1, Lcom/sun/jersey/core/spi/component/ComponentDestructor;

    .line 25
    .line 26
    invoke-direct {v1, p3}, Lcom/sun/jersey/core/spi/component/ComponentDestructor;-><init>(Ljava/lang/Class;)V

    .line 27
    .line 28
    .line 29
    :cond_1
    iput-object v1, p0, Lcom/sun/jersey/core/spi/component/ioc/IoCProviderFactory$InstantiatedSingleton;->cd:Lcom/sun/jersey/core/spi/component/ComponentDestructor;

    .line 30
    .line 31
    if-nez v0, :cond_2

    .line 32
    .line 33
    new-instance v0, Lcom/sun/jersey/core/spi/component/ComponentInjector;

    .line 34
    .line 35
    invoke-direct {v0, p1, p3}, Lcom/sun/jersey/core/spi/component/ComponentInjector;-><init>(Lcom/sun/jersey/spi/inject/InjectableProviderContext;Ljava/lang/Class;)V

    .line 36
    .line 37
    .line 38
    invoke-interface {p2, v2}, Lcom/sun/jersey/core/spi/component/ioc/IoCInstantiatedComponentProvider;->getInjectableInstance(Ljava/lang/Object;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-virtual {v0, p1}, Lcom/sun/jersey/core/spi/component/ComponentInjector;->inject(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    :cond_2
    return-void
.end method


# virtual methods
.method public destroy()V
    .locals 4

    .line 1
    const-string v0, "Unable to destroy resource"

    .line 2
    .line 3
    iget-object v1, p0, Lcom/sun/jersey/core/spi/component/ioc/IoCProviderFactory$InstantiatedSingleton;->destroyable:Lcom/sun/jersey/core/spi/component/ioc/IoCDestroyable;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/sun/jersey/core/spi/component/ioc/IoCProviderFactory$InstantiatedSingleton;->o:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-interface {v1, v0}, Lcom/sun/jersey/core/spi/component/ioc/IoCDestroyable;->destroy(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    goto :goto_3

    .line 13
    :cond_0
    :try_start_0
    iget-object v1, p0, Lcom/sun/jersey/core/spi/component/ioc/IoCProviderFactory$InstantiatedSingleton;->cd:Lcom/sun/jersey/core/spi/component/ComponentDestructor;

    .line 14
    .line 15
    iget-object v2, p0, Lcom/sun/jersey/core/spi/component/ioc/IoCProviderFactory$InstantiatedSingleton;->o:Ljava/lang/Object;

    .line 16
    .line 17
    invoke-virtual {v1, v2}, Lcom/sun/jersey/core/spi/component/ComponentDestructor;->destroy(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_0

    .line 18
    .line 19
    .line 20
    goto :goto_3

    .line 21
    :catch_0
    move-exception v1

    .line 22
    goto :goto_0

    .line 23
    :catch_1
    move-exception v1

    .line 24
    goto :goto_1

    .line 25
    :catch_2
    move-exception v1

    .line 26
    goto :goto_2

    .line 27
    :goto_0
    invoke-static {}, Lcom/sun/jersey/core/spi/component/ioc/IoCProviderFactory;->access$200()Ljava/util/logging/Logger;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    sget-object v3, Ljava/util/logging/Level;->SEVERE:Ljava/util/logging/Level;

    .line 32
    .line 33
    invoke-virtual {v2, v3, v0, v1}, Ljava/util/logging/Logger;->log(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 34
    .line 35
    .line 36
    goto :goto_3

    .line 37
    :goto_1
    invoke-static {}, Lcom/sun/jersey/core/spi/component/ioc/IoCProviderFactory;->access$100()Ljava/util/logging/Logger;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    sget-object v3, Ljava/util/logging/Level;->SEVERE:Ljava/util/logging/Level;

    .line 42
    .line 43
    invoke-virtual {v2, v3, v0, v1}, Ljava/util/logging/Logger;->log(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 44
    .line 45
    .line 46
    goto :goto_3

    .line 47
    :goto_2
    invoke-static {}, Lcom/sun/jersey/core/spi/component/ioc/IoCProviderFactory;->access$000()Ljava/util/logging/Logger;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    sget-object v3, Ljava/util/logging/Level;->SEVERE:Ljava/util/logging/Level;

    .line 52
    .line 53
    invoke-virtual {v2, v3, v0, v1}, Ljava/util/logging/Logger;->log(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 54
    .line 55
    .line 56
    :goto_3
    return-void
.end method

.method public getInstance()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/spi/component/ioc/IoCProviderFactory$InstantiatedSingleton;->o:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method
