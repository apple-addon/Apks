.class public Lcom/sun/jersey/core/impl/provider/entity/XMLRootObjectProvider;
.super Lcom/sun/jersey/core/provider/jaxb/AbstractJAXBProvider;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/sun/jersey/core/impl/provider/entity/XMLRootObjectProvider$General;,
        Lcom/sun/jersey/core/impl/provider/entity/XMLRootObjectProvider$Text;,
        Lcom/sun/jersey/core/impl/provider/entity/XMLRootObjectProvider$App;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/sun/jersey/core/provider/jaxb/AbstractJAXBProvider<",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# instance fields
.field private final spf:Lcom/sun/jersey/spi/inject/Injectable;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/sun/jersey/spi/inject/Injectable<",
            "Ljavax/xml/parsers/SAXParserFactory;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/sun/jersey/spi/inject/Injectable;Ljavax/ws/rs/ext/Providers;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/sun/jersey/spi/inject/Injectable<",
            "Ljavax/xml/parsers/SAXParserFactory;",
            ">;",
            "Ljavax/ws/rs/ext/Providers;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p2}, Lcom/sun/jersey/core/provider/jaxb/AbstractJAXBProvider;-><init>(Ljavax/ws/rs/ext/Providers;)V

    .line 2
    iput-object p1, p0, Lcom/sun/jersey/core/impl/provider/entity/XMLRootObjectProvider;->spf:Lcom/sun/jersey/spi/inject/Injectable;

    return-void
.end method

.method public constructor <init>(Lcom/sun/jersey/spi/inject/Injectable;Ljavax/ws/rs/ext/Providers;Ljavax/ws/rs/core/MediaType;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/sun/jersey/spi/inject/Injectable<",
            "Ljavax/xml/parsers/SAXParserFactory;",
            ">;",
            "Ljavax/ws/rs/ext/Providers;",
            "Ljavax/ws/rs/core/MediaType;",
            ")V"
        }
    .end annotation

    .line 3
    invoke-direct {p0, p2, p3}, Lcom/sun/jersey/core/provider/jaxb/AbstractJAXBProvider;-><init>(Ljavax/ws/rs/ext/Providers;Ljavax/ws/rs/core/MediaType;)V

    .line 4
    iput-object p1, p0, Lcom/sun/jersey/core/impl/provider/entity/XMLRootObjectProvider;->spf:Lcom/sun/jersey/spi/inject/Injectable;

    return-void
.end method


# virtual methods
.method public getStoredJAXBContext(Ljava/lang/Class;)Ljavax/xml/bind/JAXBContext;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/xml/bind/JAXBException;
        }
    .end annotation

    const/4 p1, 0x0

    return-object p1
.end method

.method public isReadable(Ljava/lang/Class;Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Ljavax/ws/rs/core/MediaType;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/reflect/Type;",
            "[",
            "Ljava/lang/annotation/Annotation;",
            "Ljavax/ws/rs/core/MediaType;",
            ")Z"
        }
    .end annotation

    .line 1
    :try_start_0
    const-class p2, Ljava/lang/Object;

    .line 2
    .line 3
    if-ne p2, p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, p4}, Lcom/sun/jersey/core/provider/jaxb/AbstractJAXBProvider;->isSupported(Ljavax/ws/rs/core/MediaType;)Z

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    if-eqz p2, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0, p1, p4}, Lcom/sun/jersey/core/provider/jaxb/AbstractJAXBProvider;->getUnmarshaller(Ljava/lang/Class;Ljavax/ws/rs/core/MediaType;)Ljavax/xml/bind/Unmarshaller;

    .line 12
    .line 13
    .line 14
    move-result-object p1
    :try_end_0
    .catch Ljavax/xml/bind/JAXBException; {:try_start_0 .. :try_end_0} :catch_0

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    const/4 p1, 0x1

    .line 18
    goto :goto_0

    .line 19
    :catch_0
    move-exception p2

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    const/4 p1, 0x0

    .line 22
    :goto_0
    return p1

    .line 23
    :goto_1
    new-instance p3, Ljava/lang/RuntimeException;

    .line 24
    .line 25
    invoke-static {p1}, Lcom/sun/jersey/impl/ImplMessages;->ERROR_UNMARSHALLING_JAXB(Ljava/lang/Object;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-direct {p3, p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 30
    .line 31
    .line 32
    throw p3
.end method

.method public isWriteable(Ljava/lang/Class;Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Ljavax/ws/rs/core/MediaType;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/reflect/Type;",
            "[",
            "Ljava/lang/annotation/Annotation;",
            "Ljavax/ws/rs/core/MediaType;",
            ")Z"
        }
    .end annotation

    const/4 p1, 0x0

    return p1
.end method

.method public readFrom(Ljava/lang/Class;Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Ljavax/ws/rs/core/MediaType;Ljavax/ws/rs/core/MultivaluedMap;Ljava/io/InputStream;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/reflect/Type;",
            "[",
            "Ljava/lang/annotation/Annotation;",
            "Ljavax/ws/rs/core/MediaType;",
            "Ljavax/ws/rs/core/MultivaluedMap<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Ljava/io/InputStream;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    :try_start_0
    invoke-virtual {p0, p1, p4}, Lcom/sun/jersey/core/provider/jaxb/AbstractJAXBProvider;->getUnmarshaller(Ljava/lang/Class;Ljavax/ws/rs/core/MediaType;)Ljavax/xml/bind/Unmarshaller;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object p2, p0, Lcom/sun/jersey/core/impl/provider/entity/XMLRootObjectProvider;->spf:Lcom/sun/jersey/spi/inject/Injectable;

    .line 6
    .line 7
    invoke-interface {p2}, Lcom/sun/jersey/spi/inject/Injectable;->getValue()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    check-cast p2, Ljavax/xml/parsers/SAXParserFactory;

    .line 12
    .line 13
    invoke-static {p2, p6}, Lcom/sun/jersey/core/provider/jaxb/AbstractJAXBProvider;->getSAXSource(Ljavax/xml/parsers/SAXParserFactory;Ljava/io/InputStream;)Ljavax/xml/transform/sax/SAXSource;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    invoke-interface {p1, p2}, Ljavax/xml/bind/Unmarshaller;->unmarshal(Ljavax/xml/transform/Source;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p1
    :try_end_0
    .catch Ljavax/xml/bind/UnmarshalException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljavax/xml/bind/JAXBException; {:try_start_0 .. :try_end_0} :catch_0

    .line 21
    return-object p1

    .line 22
    :catch_0
    move-exception p1

    .line 23
    goto :goto_0

    .line 24
    :catch_1
    move-exception p1

    .line 25
    goto :goto_1

    .line 26
    :goto_0
    new-instance p2, Ljavax/ws/rs/WebApplicationException;

    .line 27
    .line 28
    sget-object p3, Ljavax/ws/rs/core/Response$Status;->INTERNAL_SERVER_ERROR:Ljavax/ws/rs/core/Response$Status;

    .line 29
    .line 30
    invoke-direct {p2, p1, p3}, Ljavax/ws/rs/WebApplicationException;-><init>(Ljava/lang/Throwable;Ljavax/ws/rs/core/Response$Status;)V

    .line 31
    .line 32
    .line 33
    throw p2

    .line 34
    :goto_1
    new-instance p2, Ljavax/ws/rs/WebApplicationException;

    .line 35
    .line 36
    sget-object p3, Ljavax/ws/rs/core/Response$Status;->BAD_REQUEST:Ljavax/ws/rs/core/Response$Status;

    .line 37
    .line 38
    invoke-direct {p2, p1, p3}, Ljavax/ws/rs/WebApplicationException;-><init>(Ljava/lang/Throwable;Ljavax/ws/rs/core/Response$Status;)V

    .line 39
    .line 40
    .line 41
    throw p2
.end method

.method public writeTo(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Ljavax/ws/rs/core/MediaType;Ljavax/ws/rs/core/MultivaluedMap;Ljava/io/OutputStream;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/reflect/Type;",
            "[",
            "Ljava/lang/annotation/Annotation;",
            "Ljavax/ws/rs/core/MediaType;",
            "Ljavax/ws/rs/core/MultivaluedMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/io/OutputStream;",
            ")V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Ljavax/ws/rs/WebApplicationException;
        }
    .end annotation

    .line 1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 2
    .line 3
    invoke-direct {p1}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p1
.end method
