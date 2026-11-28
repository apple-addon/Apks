.class public Lcom/sun/jersey/core/impl/provider/xml/XMLStreamReaderContextProvider;
.super Lcom/sun/jersey/core/impl/provider/xml/ThreadLocalSingletonContextProvider;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/sun/jersey/core/impl/provider/xml/ThreadLocalSingletonContextProvider<",
        "Ljavax/xml/stream/XMLInputFactory;",
        ">;"
    }
.end annotation


# instance fields
.field private final disableXmlSecurity:Z


# direct methods
.method public constructor <init>(Lcom/sun/jersey/core/util/FeaturesAndProperties;)V
    .locals 1
    .param p1    # Lcom/sun/jersey/core/util/FeaturesAndProperties;
        .annotation runtime Ljavax/ws/rs/core/Context;
        .end annotation
    .end param

    .line 1
    const-class v0, Ljavax/xml/stream/XMLInputFactory;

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
    iput-boolean p1, p0, Lcom/sun/jersey/core/impl/provider/xml/XMLStreamReaderContextProvider;->disableXmlSecurity:Z

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public bridge synthetic getInstance()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/sun/jersey/core/impl/provider/xml/XMLStreamReaderContextProvider;->getInstance()Ljavax/xml/stream/XMLInputFactory;

    move-result-object v0

    return-object v0
.end method

.method public getInstance()Ljavax/xml/stream/XMLInputFactory;
    .locals 3

    .line 2
    invoke-static {}, Ljavax/xml/stream/XMLInputFactory;->newInstance()Ljavax/xml/stream/XMLInputFactory;

    move-result-object v0

    .line 3
    iget-boolean v1, p0, Lcom/sun/jersey/core/impl/provider/xml/XMLStreamReaderContextProvider;->disableXmlSecurity:Z

    if-nez v1, :cond_0

    .line 4
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    const-string v2, "javax.xml.stream.isReplacingEntityReferences"

    invoke-virtual {v0, v2, v1}, Ljavax/xml/stream/XMLInputFactory;->setProperty(Ljava/lang/String;Ljava/lang/Object;)V

    :cond_0
    return-object v0
.end method
