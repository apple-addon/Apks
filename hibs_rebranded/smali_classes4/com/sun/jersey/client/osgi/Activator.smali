.class public Lcom/sun/jersey/client/osgi/Activator;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lorg/osgi/framework/BundleActivator;


# static fields
.field private static final LOGGER:Ljava/util/logging/Logger;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/sun/jersey/client/osgi/Activator;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Ljava/util/logging/Logger;->getLogger(Ljava/lang/String;)Ljava/util/logging/Logger;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sput-object v0, Lcom/sun/jersey/client/osgi/Activator;->LOGGER:Ljava/util/logging/Logger;

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private getJerseyServerBundle(Lorg/osgi/framework/BundleContext;)Lorg/osgi/framework/Bundle;
    .locals 5

    .line 1
    invoke-interface {p1}, Lorg/osgi/framework/BundleContext;->getBundles()[Lorg/osgi/framework/Bundle;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    array-length v0, p1

    .line 6
    const/4 v1, 0x0

    .line 7
    :goto_0
    if-ge v1, v0, :cond_1

    .line 8
    .line 9
    aget-object v2, p1, v1

    .line 10
    .line 11
    invoke-interface {v2}, Lorg/osgi/framework/Bundle;->getSymbolicName()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    if-eqz v3, :cond_0

    .line 16
    .line 17
    const-string v4, "jersey-server"

    .line 18
    .line 19
    invoke-virtual {v3, v4}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    if-eqz v3, :cond_0

    .line 24
    .line 25
    return-object v2

    .line 26
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    const/4 p1, 0x0

    .line 30
    return-object p1
.end method


# virtual methods
.method public start(Lorg/osgi/framework/BundleContext;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lcom/sun/jersey/client/osgi/Activator;->getJerseyServerBundle(Lorg/osgi/framework/BundleContext;)Lorg/osgi/framework/Bundle;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    sget-object p1, Lcom/sun/jersey/client/osgi/Activator;->LOGGER:Ljava/util/logging/Logger;

    .line 8
    .line 9
    const-string v0, "jersey-client bundle registers JAX-RS RuntimeDelegate"

    .line 10
    .line 11
    invoke-virtual {p1, v0}, Ljava/util/logging/Logger;->config(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    new-instance p1, Lcom/sun/ws/rs/ext/RuntimeDelegateImpl;

    .line 15
    .line 16
    invoke-direct {p1}, Lcom/sun/ws/rs/ext/RuntimeDelegateImpl;-><init>()V

    .line 17
    .line 18
    .line 19
    invoke-static {p1}, Ljavax/ws/rs/ext/RuntimeDelegate;->setInstance(Ljavax/ws/rs/ext/RuntimeDelegate;)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-interface {p1}, Lorg/osgi/framework/Bundle;->start()V

    .line 24
    .line 25
    .line 26
    :goto_0
    return-void
.end method

.method public stop(Lorg/osgi/framework/BundleContext;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    return-void
.end method
