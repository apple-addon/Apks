.class public Lcom/sun/jersey/core/impl/provider/xml/DocumentBuilderFactoryProvider;
.super Lcom/sun/jersey/core/impl/provider/xml/ThreadLocalSingletonContextProvider;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/sun/jersey/core/impl/provider/xml/ThreadLocalSingletonContextProvider<",
        "Ljavax/xml/parsers/DocumentBuilderFactory;",
        ">;"
    }
.end annotation


# static fields
.field private static final LOGGER:Ljava/util/logging/Logger;


# instance fields
.field private final disableXmlSecurity:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/sun/jersey/core/impl/provider/xml/DocumentBuilderFactoryProvider;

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
    sput-object v0, Lcom/sun/jersey/core/impl/provider/xml/DocumentBuilderFactoryProvider;->LOGGER:Ljava/util/logging/Logger;

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>(Lcom/sun/jersey/core/util/FeaturesAndProperties;)V
    .locals 1
    .param p1    # Lcom/sun/jersey/core/util/FeaturesAndProperties;
        .annotation runtime Ljavax/ws/rs/core/Context;
        .end annotation
    .end param

    .line 1
    const-class v0, Ljavax/xml/parsers/DocumentBuilderFactory;

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/sun/jersey/core/impl/provider/xml/ThreadLocalSingletonContextProvider;-><init>(Ljava/lang/Class;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "com.sun.jersey.config.feature.DisableXmlSecurity"

    .line 7
    .line 8
    invoke-interface {p1, v0}, Lcom/sun/jersey/core/util/FeaturesAndProperties;->getFeature(Ljava/lang/String;)Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    iput-boolean p1, p0, Lcom/sun/jersey/core/impl/provider/xml/DocumentBuilderFactoryProvider;->disableXmlSecurity:Z

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public bridge synthetic getInstance()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/sun/jersey/core/impl/provider/xml/DocumentBuilderFactoryProvider;->getInstance()Ljavax/xml/parsers/DocumentBuilderFactory;

    move-result-object v0

    return-object v0
.end method

.method public getInstance()Ljavax/xml/parsers/DocumentBuilderFactory;
    .locals 2

    .line 2
    invoke-static {}, Ljavax/xml/parsers/DocumentBuilderFactory;->newInstance()Ljavax/xml/parsers/DocumentBuilderFactory;

    move-result-object v0

    const/4 v1, 0x1

    .line 3
    invoke-virtual {v0, v1}, Ljavax/xml/parsers/DocumentBuilderFactory;->setNamespaceAware(Z)V

    .line 4
    iget-boolean v1, p0, Lcom/sun/jersey/core/impl/provider/xml/DocumentBuilderFactoryProvider;->disableXmlSecurity:Z

    if-nez v1, :cond_0

    const/4 v1, 0x0

    .line 5
    invoke-virtual {v0, v1}, Ljavax/xml/parsers/DocumentBuilderFactory;->setExpandEntityReferences(Z)V

    :cond_0
    return-object v0
.end method
