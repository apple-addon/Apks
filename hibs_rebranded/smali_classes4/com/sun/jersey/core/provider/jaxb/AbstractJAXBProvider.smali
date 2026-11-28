.class public abstract Lcom/sun/jersey/core/provider/jaxb/AbstractJAXBProvider;
.super Lcom/sun/jersey/core/provider/AbstractMessageReaderWriterProvider;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/sun/jersey/core/provider/AbstractMessageReaderWriterProvider<",
        "TT;>;"
    }
.end annotation


# static fields
.field private static final jaxbContexts:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Class;",
            "Ljavax/xml/bind/JAXBContext;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private final fixedMediaType:Z

.field private formattedOutput:Z

.field private final mtContext:Ljavax/ws/rs/ext/ContextResolver;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljavax/ws/rs/ext/ContextResolver<",
            "Ljavax/xml/bind/JAXBContext;",
            ">;"
        }
    .end annotation
.end field

.field private final mtMarshaller:Ljavax/ws/rs/ext/ContextResolver;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljavax/ws/rs/ext/ContextResolver<",
            "Ljavax/xml/bind/Marshaller;",
            ">;"
        }
    .end annotation
.end field

.field private final mtUnmarshaller:Ljavax/ws/rs/ext/ContextResolver;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljavax/ws/rs/ext/ContextResolver<",
            "Ljavax/xml/bind/Unmarshaller;",
            ">;"
        }
    .end annotation
.end field

.field private final ps:Ljavax/ws/rs/ext/Providers;

.field private xmlRootElementProcessing:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ljava/util/WeakHashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/WeakHashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/sun/jersey/core/provider/jaxb/AbstractJAXBProvider;->jaxbContexts:Ljava/util/Map;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Ljavax/ws/rs/ext/Providers;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/sun/jersey/core/provider/jaxb/AbstractJAXBProvider;-><init>(Ljavax/ws/rs/ext/Providers;Ljavax/ws/rs/core/MediaType;)V

    return-void
.end method

.method public constructor <init>(Ljavax/ws/rs/ext/Providers;Ljavax/ws/rs/core/MediaType;)V
    .locals 1

    .line 2
    invoke-direct {p0}, Lcom/sun/jersey/core/provider/AbstractMessageReaderWriterProvider;-><init>()V

    const/4 v0, 0x0

    .line 3
    iput-boolean v0, p0, Lcom/sun/jersey/core/provider/jaxb/AbstractJAXBProvider;->formattedOutput:Z

    .line 4
    iput-boolean v0, p0, Lcom/sun/jersey/core/provider/jaxb/AbstractJAXBProvider;->xmlRootElementProcessing:Z

    .line 5
    iput-object p1, p0, Lcom/sun/jersey/core/provider/jaxb/AbstractJAXBProvider;->ps:Ljavax/ws/rs/ext/Providers;

    if-eqz p2, :cond_0

    const/4 v0, 0x1

    .line 6
    :cond_0
    iput-boolean v0, p0, Lcom/sun/jersey/core/provider/jaxb/AbstractJAXBProvider;->fixedMediaType:Z

    if-eqz v0, :cond_1

    .line 7
    const-class v0, Ljavax/xml/bind/JAXBContext;

    invoke-interface {p1, v0, p2}, Ljavax/ws/rs/ext/Providers;->getContextResolver(Ljava/lang/Class;Ljavax/ws/rs/core/MediaType;)Ljavax/ws/rs/ext/ContextResolver;

    move-result-object v0

    iput-object v0, p0, Lcom/sun/jersey/core/provider/jaxb/AbstractJAXBProvider;->mtContext:Ljavax/ws/rs/ext/ContextResolver;

    .line 8
    const-class v0, Ljavax/xml/bind/Unmarshaller;

    invoke-interface {p1, v0, p2}, Ljavax/ws/rs/ext/Providers;->getContextResolver(Ljava/lang/Class;Ljavax/ws/rs/core/MediaType;)Ljavax/ws/rs/ext/ContextResolver;

    move-result-object v0

    iput-object v0, p0, Lcom/sun/jersey/core/provider/jaxb/AbstractJAXBProvider;->mtUnmarshaller:Ljavax/ws/rs/ext/ContextResolver;

    .line 9
    const-class v0, Ljavax/xml/bind/Marshaller;

    invoke-interface {p1, v0, p2}, Ljavax/ws/rs/ext/Providers;->getContextResolver(Ljava/lang/Class;Ljavax/ws/rs/core/MediaType;)Ljavax/ws/rs/ext/ContextResolver;

    move-result-object p1

    iput-object p1, p0, Lcom/sun/jersey/core/provider/jaxb/AbstractJAXBProvider;->mtMarshaller:Ljavax/ws/rs/ext/ContextResolver;

    goto :goto_0

    :cond_1
    const/4 p1, 0x0

    .line 10
    iput-object p1, p0, Lcom/sun/jersey/core/provider/jaxb/AbstractJAXBProvider;->mtContext:Ljavax/ws/rs/ext/ContextResolver;

    .line 11
    iput-object p1, p0, Lcom/sun/jersey/core/provider/jaxb/AbstractJAXBProvider;->mtUnmarshaller:Ljavax/ws/rs/ext/ContextResolver;

    .line 12
    iput-object p1, p0, Lcom/sun/jersey/core/provider/jaxb/AbstractJAXBProvider;->mtMarshaller:Ljavax/ws/rs/ext/ContextResolver;

    :goto_0
    return-void
.end method

.method private getJAXBContext(Ljava/lang/Class;)Ljavax/xml/bind/JAXBContext;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/xml/bind/JAXBException;
        }
    .end annotation

    .line 4
    iget-object v0, p0, Lcom/sun/jersey/core/provider/jaxb/AbstractJAXBProvider;->mtContext:Ljavax/ws/rs/ext/ContextResolver;

    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0, p1}, Ljavax/ws/rs/ext/ContextResolver;->getContext(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljavax/xml/bind/JAXBContext;

    if-eqz v0, :cond_0

    return-object v0

    .line 6
    :cond_0
    invoke-virtual {p0, p1}, Lcom/sun/jersey/core/provider/jaxb/AbstractJAXBProvider;->getStoredJAXBContext(Ljava/lang/Class;)Ljavax/xml/bind/JAXBContext;

    move-result-object p1

    return-object p1
.end method

.method private getJAXBContext(Ljava/lang/Class;Ljavax/ws/rs/core/MediaType;)Ljavax/xml/bind/JAXBContext;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/xml/bind/JAXBException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/provider/jaxb/AbstractJAXBProvider;->ps:Ljavax/ws/rs/ext/Providers;

    const-class v1, Ljavax/xml/bind/JAXBContext;

    invoke-interface {v0, v1, p2}, Ljavax/ws/rs/ext/Providers;->getContextResolver(Ljava/lang/Class;Ljavax/ws/rs/core/MediaType;)Ljavax/ws/rs/ext/ContextResolver;

    move-result-object p2

    if-eqz p2, :cond_0

    .line 2
    invoke-interface {p2, p1}, Ljavax/ws/rs/ext/ContextResolver;->getContext(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljavax/xml/bind/JAXBContext;

    if-eqz p2, :cond_0

    return-object p2

    .line 3
    :cond_0
    invoke-virtual {p0, p1}, Lcom/sun/jersey/core/provider/jaxb/AbstractJAXBProvider;->getStoredJAXBContext(Ljava/lang/Class;)Ljavax/xml/bind/JAXBContext;

    move-result-object p1

    return-object p1
.end method

.method private getMarshaller(Ljava/lang/Class;)Ljavax/xml/bind/Marshaller;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/xml/bind/JAXBException;
        }
    .end annotation

    .line 8
    iget-object v0, p0, Lcom/sun/jersey/core/provider/jaxb/AbstractJAXBProvider;->mtMarshaller:Ljavax/ws/rs/ext/ContextResolver;

    if-eqz v0, :cond_0

    .line 9
    invoke-interface {v0, p1}, Ljavax/ws/rs/ext/ContextResolver;->getContext(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljavax/xml/bind/Marshaller;

    if-eqz v0, :cond_0

    return-object v0

    .line 10
    :cond_0
    invoke-direct {p0, p1}, Lcom/sun/jersey/core/provider/jaxb/AbstractJAXBProvider;->getJAXBContext(Ljava/lang/Class;)Ljavax/xml/bind/JAXBContext;

    move-result-object p1

    invoke-virtual {p1}, Ljavax/xml/bind/JAXBContext;->createMarshaller()Ljavax/xml/bind/Marshaller;

    move-result-object p1

    .line 11
    iget-boolean v0, p0, Lcom/sun/jersey/core/provider/jaxb/AbstractJAXBProvider;->formattedOutput:Z

    if-eqz v0, :cond_1

    .line 12
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    const-string v1, "jaxb.formatted.output"

    invoke-interface {p1, v1, v0}, Ljavax/xml/bind/Marshaller;->setProperty(Ljava/lang/String;Ljava/lang/Object;)V

    :cond_1
    return-object p1
.end method

.method public static getSAXSource(Ljavax/xml/parsers/SAXParserFactory;Ljava/io/InputStream;)Ljavax/xml/transform/sax/SAXSource;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/xml/bind/JAXBException;
        }
    .end annotation

    .line 1
    :try_start_0
    new-instance v0, Ljavax/xml/transform/sax/SAXSource;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljavax/xml/parsers/SAXParserFactory;->newSAXParser()Ljavax/xml/parsers/SAXParser;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, Ljavax/xml/parsers/SAXParser;->getXMLReader()Lorg/xml/sax/XMLReader;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    new-instance v1, Lorg/xml/sax/InputSource;

    .line 12
    .line 13
    invoke-direct {v1, p1}, Lorg/xml/sax/InputSource;-><init>(Ljava/io/InputStream;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {v0, p0, v1}, Ljavax/xml/transform/sax/SAXSource;-><init>(Lorg/xml/sax/XMLReader;Lorg/xml/sax/InputSource;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 17
    .line 18
    .line 19
    return-object v0

    .line 20
    :catch_0
    move-exception p0

    .line 21
    new-instance p1, Ljavax/xml/bind/JAXBException;

    .line 22
    .line 23
    const-string v0, "Error creating SAXSource"

    .line 24
    .line 25
    invoke-direct {p1, v0, p0}, Ljavax/xml/bind/JAXBException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 26
    .line 27
    .line 28
    throw p1
.end method

.method private getUnmarshaller(Ljava/lang/Class;)Ljavax/xml/bind/Unmarshaller;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/xml/bind/JAXBException;
        }
    .end annotation

    .line 6
    iget-object v0, p0, Lcom/sun/jersey/core/provider/jaxb/AbstractJAXBProvider;->mtUnmarshaller:Ljavax/ws/rs/ext/ContextResolver;

    if-eqz v0, :cond_0

    .line 7
    invoke-interface {v0, p1}, Ljavax/ws/rs/ext/ContextResolver;->getContext(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljavax/xml/bind/Unmarshaller;

    if-eqz v0, :cond_0

    return-object v0

    .line 8
    :cond_0
    invoke-direct {p0, p1}, Lcom/sun/jersey/core/provider/jaxb/AbstractJAXBProvider;->getJAXBContext(Ljava/lang/Class;)Ljavax/xml/bind/JAXBContext;

    move-result-object p1

    invoke-virtual {p1}, Ljavax/xml/bind/JAXBContext;->createUnmarshaller()Ljavax/xml/bind/Unmarshaller;

    move-result-object p1

    return-object p1
.end method


# virtual methods
.method public final getMarshaller(Ljava/lang/Class;Ljavax/ws/rs/core/MediaType;)Ljavax/xml/bind/Marshaller;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/xml/bind/JAXBException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/sun/jersey/core/provider/jaxb/AbstractJAXBProvider;->fixedMediaType:Z

    if-eqz v0, :cond_0

    .line 2
    invoke-direct {p0, p1}, Lcom/sun/jersey/core/provider/jaxb/AbstractJAXBProvider;->getMarshaller(Ljava/lang/Class;)Ljavax/xml/bind/Marshaller;

    move-result-object p1

    return-object p1

    .line 3
    :cond_0
    iget-object v0, p0, Lcom/sun/jersey/core/provider/jaxb/AbstractJAXBProvider;->ps:Ljavax/ws/rs/ext/Providers;

    const-class v1, Ljavax/xml/bind/Marshaller;

    invoke-interface {v0, v1, p2}, Ljavax/ws/rs/ext/Providers;->getContextResolver(Ljava/lang/Class;Ljavax/ws/rs/core/MediaType;)Ljavax/ws/rs/ext/ContextResolver;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 4
    invoke-interface {v0, p1}, Ljavax/ws/rs/ext/ContextResolver;->getContext(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljavax/xml/bind/Marshaller;

    if-eqz v0, :cond_1

    return-object v0

    .line 5
    :cond_1
    invoke-direct {p0, p1, p2}, Lcom/sun/jersey/core/provider/jaxb/AbstractJAXBProvider;->getJAXBContext(Ljava/lang/Class;Ljavax/ws/rs/core/MediaType;)Ljavax/xml/bind/JAXBContext;

    move-result-object p1

    invoke-virtual {p1}, Ljavax/xml/bind/JAXBContext;->createMarshaller()Ljavax/xml/bind/Marshaller;

    move-result-object p1

    .line 6
    iget-boolean p2, p0, Lcom/sun/jersey/core/provider/jaxb/AbstractJAXBProvider;->formattedOutput:Z

    if-eqz p2, :cond_2

    .line 7
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p2

    const-string v0, "jaxb.formatted.output"

    invoke-interface {p1, v0, p2}, Ljavax/xml/bind/Marshaller;->setProperty(Ljava/lang/String;Ljava/lang/Object;)V

    :cond_2
    return-object p1
.end method

.method public getStoredJAXBContext(Ljava/lang/Class;)Ljavax/xml/bind/JAXBContext;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/xml/bind/JAXBException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/sun/jersey/core/provider/jaxb/AbstractJAXBProvider;->jaxbContexts:Ljava/util/Map;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    check-cast v1, Ljavax/xml/bind/JAXBContext;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    new-array v1, v1, [Ljava/lang/Class;

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    aput-object p1, v1, v2

    .line 17
    .line 18
    invoke-static {v1}, Ljavax/xml/bind/JAXBContext;->newInstance([Ljava/lang/Class;)Ljavax/xml/bind/JAXBContext;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-interface {v0, p1, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :catchall_0
    move-exception p1

    .line 27
    goto :goto_1

    .line 28
    :cond_0
    :goto_0
    monitor-exit v0

    .line 29
    return-object v1

    .line 30
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 31
    throw p1
.end method

.method public final getUnmarshaller(Ljava/lang/Class;Ljavax/ws/rs/core/MediaType;)Ljavax/xml/bind/Unmarshaller;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/xml/bind/JAXBException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/sun/jersey/core/provider/jaxb/AbstractJAXBProvider;->fixedMediaType:Z

    if-eqz v0, :cond_0

    .line 2
    invoke-direct {p0, p1}, Lcom/sun/jersey/core/provider/jaxb/AbstractJAXBProvider;->getUnmarshaller(Ljava/lang/Class;)Ljavax/xml/bind/Unmarshaller;

    move-result-object p1

    return-object p1

    .line 3
    :cond_0
    iget-object v0, p0, Lcom/sun/jersey/core/provider/jaxb/AbstractJAXBProvider;->ps:Ljavax/ws/rs/ext/Providers;

    const-class v1, Ljavax/xml/bind/Unmarshaller;

    invoke-interface {v0, v1, p2}, Ljavax/ws/rs/ext/Providers;->getContextResolver(Ljava/lang/Class;Ljavax/ws/rs/core/MediaType;)Ljavax/ws/rs/ext/ContextResolver;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 4
    invoke-interface {v0, p1}, Ljavax/ws/rs/ext/ContextResolver;->getContext(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljavax/xml/bind/Unmarshaller;

    if-eqz v0, :cond_1

    return-object v0

    .line 5
    :cond_1
    invoke-direct {p0, p1, p2}, Lcom/sun/jersey/core/provider/jaxb/AbstractJAXBProvider;->getJAXBContext(Ljava/lang/Class;Ljavax/ws/rs/core/MediaType;)Ljavax/xml/bind/JAXBContext;

    move-result-object p1

    invoke-virtual {p1}, Ljavax/xml/bind/JAXBContext;->createUnmarshaller()Ljavax/xml/bind/Unmarshaller;

    move-result-object p1

    return-object p1
.end method

.method public isFormattedOutput()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/sun/jersey/core/provider/jaxb/AbstractJAXBProvider;->formattedOutput:Z

    .line 2
    .line 3
    return v0
.end method

.method public isSupported(Ljavax/ws/rs/core/MediaType;)Z
    .locals 0

    const/4 p1, 0x1

    return p1
.end method

.method public isXmlRootElementProcessing()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/sun/jersey/core/provider/jaxb/AbstractJAXBProvider;->xmlRootElementProcessing:Z

    .line 2
    .line 3
    return v0
.end method

.method public setConfiguration(Lcom/sun/jersey/core/util/FeaturesAndProperties;)V
    .locals 1
    .annotation runtime Ljavax/ws/rs/core/Context;
    .end annotation

    .line 1
    const-string v0, "com.sun.jersey.config.feature.Formatted"

    .line 2
    .line 3
    invoke-interface {p1, v0}, Lcom/sun/jersey/core/util/FeaturesAndProperties;->getFeature(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iput-boolean v0, p0, Lcom/sun/jersey/core/provider/jaxb/AbstractJAXBProvider;->formattedOutput:Z

    .line 8
    .line 9
    const-string v0, "com.sun.jersey.config.feature.XmlRootElementProcessing"

    .line 10
    .line 11
    invoke-interface {p1, v0}, Lcom/sun/jersey/core/util/FeaturesAndProperties;->getFeature(Ljava/lang/String;)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    iput-boolean p1, p0, Lcom/sun/jersey/core/provider/jaxb/AbstractJAXBProvider;->xmlRootElementProcessing:Z

    .line 16
    .line 17
    return-void
.end method

.method public setHeader(Ljavax/xml/bind/Marshaller;[Ljava/lang/annotation/Annotation;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/xml/bind/PropertyException;
        }
    .end annotation

    .line 1
    array-length v0, p2

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    if-ge v1, v0, :cond_1

    .line 4
    .line 5
    aget-object v2, p2, v1

    .line 6
    .line 7
    instance-of v3, v2, Lcom/sun/jersey/api/provider/jaxb/XmlHeader;

    .line 8
    .line 9
    if-eqz v3, :cond_0

    .line 10
    .line 11
    :try_start_0
    const-string p2, "com.sun.xml.bind.xmlHeaders"

    .line 12
    .line 13
    move-object v0, v2

    .line 14
    check-cast v0, Lcom/sun/jersey/api/provider/jaxb/XmlHeader;

    .line 15
    .line 16
    invoke-interface {v0}, Lcom/sun/jersey/api/provider/jaxb/XmlHeader;->value()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-interface {p1, p2, v0}, Ljavax/xml/bind/Marshaller;->setProperty(Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_0
    .catch Ljavax/xml/bind/PropertyException; {:try_start_0 .. :try_end_0} :catch_0

    .line 21
    .line 22
    .line 23
    goto :goto_1

    .line 24
    :catch_0
    :try_start_1
    const-string p2, "com.sun.xml.internal.bind.xmlHeaders"

    .line 25
    .line 26
    check-cast v2, Lcom/sun/jersey/api/provider/jaxb/XmlHeader;

    .line 27
    .line 28
    invoke-interface {v2}, Lcom/sun/jersey/api/provider/jaxb/XmlHeader;->value()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-interface {p1, p2, v0}, Ljavax/xml/bind/Marshaller;->setProperty(Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_1
    .catch Ljavax/xml/bind/PropertyException; {:try_start_1 .. :try_end_1} :catch_1

    .line 33
    .line 34
    .line 35
    goto :goto_1

    .line 36
    :catch_1
    const-class p1, Lcom/sun/jersey/core/provider/jaxb/AbstractJAXBProvider;

    .line 37
    .line 38
    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-static {p1}, Ljava/util/logging/Logger;->getLogger(Ljava/lang/String;)Ljava/util/logging/Logger;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    sget-object p2, Ljava/util/logging/Level;->WARNING:Ljava/util/logging/Level;

    .line 47
    .line 48
    const-string v0, "@XmlHeader annotation is not supported with this JAXB implementation. Please use JAXB RI if you need this feature."

    .line 49
    .line 50
    invoke-virtual {p1, p2, v0}, Ljava/util/logging/Logger;->log(Ljava/util/logging/Level;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    goto :goto_1

    .line 54
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_1
    :goto_1
    return-void
.end method
