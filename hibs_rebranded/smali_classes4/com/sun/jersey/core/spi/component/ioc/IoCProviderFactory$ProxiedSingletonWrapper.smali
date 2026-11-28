.class Lcom/sun/jersey/core/spi/component/ioc/IoCProviderFactory$ProxiedSingletonWrapper;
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
    name = "ProxiedSingletonWrapper"
.end annotation


# instance fields
.field private final destroyable:Lcom/sun/jersey/core/spi/component/ProviderFactory$Destroyable;

.field private final proxy:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lcom/sun/jersey/core/spi/component/ioc/IoCProxiedComponentProvider;Lcom/sun/jersey/core/spi/component/ComponentProvider;Ljava/lang/Class;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    instance-of p3, p2, Lcom/sun/jersey/core/spi/component/ProviderFactory$Destroyable;

    .line 5
    .line 6
    if-eqz p3, :cond_0

    .line 7
    .line 8
    move-object p3, p2

    .line 9
    check-cast p3, Lcom/sun/jersey/core/spi/component/ProviderFactory$Destroyable;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p3, 0x0

    .line 13
    :goto_0
    iput-object p3, p0, Lcom/sun/jersey/core/spi/component/ioc/IoCProviderFactory$ProxiedSingletonWrapper;->destroyable:Lcom/sun/jersey/core/spi/component/ProviderFactory$Destroyable;

    .line 14
    .line 15
    invoke-interface {p2}, Lcom/sun/jersey/core/spi/component/ComponentProvider;->getInstance()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    invoke-interface {p1, p2}, Lcom/sun/jersey/core/spi/component/ioc/IoCProxiedComponentProvider;->proxy(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    iput-object p1, p0, Lcom/sun/jersey/core/spi/component/ioc/IoCProviderFactory$ProxiedSingletonWrapper;->proxy:Ljava/lang/Object;

    .line 24
    .line 25
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    .line 27
    .line 28
    move-result-object p3

    .line 29
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {p3, v0}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 34
    .line 35
    .line 36
    move-result p3

    .line 37
    if-eqz p3, :cond_1

    .line 38
    .line 39
    return-void

    .line 40
    :cond_1
    new-instance p3, Ljava/lang/IllegalStateException;

    .line 41
    .line 42
    new-instance v0, Ljava/lang/StringBuilder;

    .line 43
    .line 44
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 45
    .line 46
    .line 47
    const-string v1, "Proxied object class "

    .line 48
    .line 49
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    const-string p1, " is not assignable from object class "

    .line 60
    .line 61
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    invoke-direct {p3, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    throw p3
.end method


# virtual methods
.method public destroy()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/spi/component/ioc/IoCProviderFactory$ProxiedSingletonWrapper;->destroyable:Lcom/sun/jersey/core/spi/component/ProviderFactory$Destroyable;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lcom/sun/jersey/core/spi/component/ProviderFactory$Destroyable;->destroy()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public getInstance()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/spi/component/ioc/IoCProviderFactory$ProxiedSingletonWrapper;->proxy:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method
