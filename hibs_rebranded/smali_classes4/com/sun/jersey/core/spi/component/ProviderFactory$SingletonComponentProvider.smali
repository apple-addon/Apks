.class final Lcom/sun/jersey/core/spi/component/ProviderFactory$SingletonComponentProvider;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/sun/jersey/core/spi/component/ComponentProvider;
.implements Lcom/sun/jersey/core/spi/component/ProviderFactory$Destroyable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/sun/jersey/core/spi/component/ProviderFactory;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "SingletonComponentProvider"
.end annotation


# instance fields
.field private final cd:Lcom/sun/jersey/core/spi/component/ComponentDestructor;

.field private final ci:Lcom/sun/jersey/core/spi/component/ComponentInjector;

.field private final o:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lcom/sun/jersey/core/spi/component/ComponentInjector;Ljava/lang/Object;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/sun/jersey/core/spi/component/ComponentDestructor;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-direct {v0, v1}, Lcom/sun/jersey/core/spi/component/ComponentDestructor;-><init>(Ljava/lang/Class;)V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lcom/sun/jersey/core/spi/component/ProviderFactory$SingletonComponentProvider;->cd:Lcom/sun/jersey/core/spi/component/ComponentDestructor;

    .line 14
    .line 15
    iput-object p1, p0, Lcom/sun/jersey/core/spi/component/ProviderFactory$SingletonComponentProvider;->ci:Lcom/sun/jersey/core/spi/component/ComponentInjector;

    .line 16
    .line 17
    iput-object p2, p0, Lcom/sun/jersey/core/spi/component/ProviderFactory$SingletonComponentProvider;->o:Ljava/lang/Object;

    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public destroy()V
    .locals 4

    .line 1
    const-string v0, "Unable to destroy resource"

    .line 2
    .line 3
    :try_start_0
    iget-object v1, p0, Lcom/sun/jersey/core/spi/component/ProviderFactory$SingletonComponentProvider;->cd:Lcom/sun/jersey/core/spi/component/ComponentDestructor;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/sun/jersey/core/spi/component/ProviderFactory$SingletonComponentProvider;->o:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-virtual {v1, v2}, Lcom/sun/jersey/core/spi/component/ComponentDestructor;->destroy(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_0

    .line 8
    .line 9
    .line 10
    goto :goto_3

    .line 11
    :catch_0
    move-exception v1

    .line 12
    goto :goto_0

    .line 13
    :catch_1
    move-exception v1

    .line 14
    goto :goto_1

    .line 15
    :catch_2
    move-exception v1

    .line 16
    goto :goto_2

    .line 17
    :goto_0
    sget-object v2, Lcom/sun/jersey/core/spi/component/ProviderFactory;->LOGGER:Ljava/util/logging/Logger;

    .line 18
    .line 19
    sget-object v3, Ljava/util/logging/Level;->SEVERE:Ljava/util/logging/Level;

    .line 20
    .line 21
    invoke-virtual {v2, v3, v0, v1}, Ljava/util/logging/Logger;->log(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 22
    .line 23
    .line 24
    goto :goto_3

    .line 25
    :goto_1
    sget-object v2, Lcom/sun/jersey/core/spi/component/ProviderFactory;->LOGGER:Ljava/util/logging/Logger;

    .line 26
    .line 27
    sget-object v3, Ljava/util/logging/Level;->SEVERE:Ljava/util/logging/Level;

    .line 28
    .line 29
    invoke-virtual {v2, v3, v0, v1}, Ljava/util/logging/Logger;->log(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 30
    .line 31
    .line 32
    goto :goto_3

    .line 33
    :goto_2
    sget-object v2, Lcom/sun/jersey/core/spi/component/ProviderFactory;->LOGGER:Ljava/util/logging/Logger;

    .line 34
    .line 35
    sget-object v3, Ljava/util/logging/Level;->SEVERE:Ljava/util/logging/Level;

    .line 36
    .line 37
    invoke-virtual {v2, v3, v0, v1}, Ljava/util/logging/Logger;->log(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 38
    .line 39
    .line 40
    :goto_3
    return-void
.end method

.method public getInstance()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/spi/component/ProviderFactory$SingletonComponentProvider;->o:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public inject()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/spi/component/ProviderFactory$SingletonComponentProvider;->ci:Lcom/sun/jersey/core/spi/component/ComponentInjector;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/sun/jersey/core/spi/component/ProviderFactory$SingletonComponentProvider;->o:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lcom/sun/jersey/core/spi/component/ComponentInjector;->inject(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
