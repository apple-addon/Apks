.class public abstract Lcom/sun/jersey/core/provider/jaxb/AbstractJAXBElementProvider;
.super Lcom/sun/jersey/core/provider/jaxb/AbstractJAXBProvider;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/sun/jersey/core/provider/jaxb/AbstractJAXBProvider<",
        "Ljavax/xml/bind/JAXBElement<",
        "*>;>;"
    }
.end annotation


# direct methods
.method public constructor <init>(Ljavax/ws/rs/ext/Providers;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/sun/jersey/core/provider/jaxb/AbstractJAXBProvider;-><init>(Ljavax/ws/rs/ext/Providers;)V

    return-void
.end method

.method public constructor <init>(Ljavax/ws/rs/ext/Providers;Ljavax/ws/rs/core/MediaType;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1, p2}, Lcom/sun/jersey/core/provider/jaxb/AbstractJAXBProvider;-><init>(Ljavax/ws/rs/ext/Providers;Ljavax/ws/rs/core/MediaType;)V

    return-void
.end method


# virtual methods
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
    const-class p3, Ljavax/xml/bind/JAXBElement;

    .line 2
    .line 3
    if-ne p1, p3, :cond_0

    .line 4
    .line 5
    instance-of p1, p2, Ljava/lang/reflect/ParameterizedType;

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0, p4}, Lcom/sun/jersey/core/provider/jaxb/AbstractJAXBProvider;->isSupported(Ljavax/ws/rs/core/MediaType;)Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    const/4 p1, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 p1, 0x0

    .line 18
    :goto_0
    return p1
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

    .line 1
    const-class p2, Ljavax/xml/bind/JAXBElement;

    .line 2
    .line 3
    invoke-virtual {p2, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0, p4}, Lcom/sun/jersey/core/provider/jaxb/AbstractJAXBProvider;->isSupported(Ljavax/ws/rs/core/MediaType;)Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    const/4 p1, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 p1, 0x0

    .line 18
    :goto_0
    return p1
.end method

.method public bridge synthetic readFrom(Ljava/lang/Class;Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Ljavax/ws/rs/core/MediaType;Ljavax/ws/rs/core/MultivaluedMap;Ljava/io/InputStream;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Ljavax/ws/rs/WebApplicationException;
        }
    .end annotation

    .line 1
    invoke-virtual/range {p0 .. p6}, Lcom/sun/jersey/core/provider/jaxb/AbstractJAXBElementProvider;->readFrom(Ljava/lang/Class;Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Ljavax/ws/rs/core/MediaType;Ljavax/ws/rs/core/MultivaluedMap;Ljava/io/InputStream;)Ljavax/xml/bind/JAXBElement;

    move-result-object p1

    return-object p1
.end method

.method public final readFrom(Ljava/lang/Class;Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Ljavax/ws/rs/core/MediaType;Ljavax/ws/rs/core/MultivaluedMap;Ljava/io/InputStream;)Ljavax/xml/bind/JAXBElement;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "Ljavax/xml/bind/JAXBElement<",
            "*>;>;",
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
            "Ljavax/xml/bind/JAXBElement<",
            "*>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 2
    check-cast p2, Ljava/lang/reflect/ParameterizedType;

    .line 3
    invoke-interface {p2}, Ljava/lang/reflect/ParameterizedType;->getActualTypeArguments()[Ljava/lang/reflect/Type;

    move-result-object p1

    const/4 p2, 0x0

    aget-object p1, p1, p2

    check-cast p1, Ljava/lang/Class;

    .line 4
    :try_start_0
    invoke-virtual {p0, p1, p4}, Lcom/sun/jersey/core/provider/jaxb/AbstractJAXBProvider;->getUnmarshaller(Ljava/lang/Class;Ljavax/ws/rs/core/MediaType;)Ljavax/xml/bind/Unmarshaller;

    move-result-object p2

    invoke-virtual {p0, p1, p4, p2, p6}, Lcom/sun/jersey/core/provider/jaxb/AbstractJAXBElementProvider;->readFrom(Ljava/lang/Class;Ljavax/ws/rs/core/MediaType;Ljavax/xml/bind/Unmarshaller;Ljava/io/InputStream;)Ljavax/xml/bind/JAXBElement;

    move-result-object p1
    :try_end_0
    .catch Ljavax/xml/bind/UnmarshalException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljavax/xml/bind/JAXBException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p1

    :catch_0
    move-exception p1

    goto :goto_0

    :catch_1
    move-exception p1

    goto :goto_1

    .line 5
    :goto_0
    new-instance p2, Ljavax/ws/rs/WebApplicationException;

    sget-object p3, Ljavax/ws/rs/core/Response$Status;->INTERNAL_SERVER_ERROR:Ljavax/ws/rs/core/Response$Status;

    invoke-direct {p2, p1, p3}, Ljavax/ws/rs/WebApplicationException;-><init>(Ljava/lang/Throwable;Ljavax/ws/rs/core/Response$Status;)V

    throw p2

    .line 6
    :goto_1
    new-instance p2, Ljavax/ws/rs/WebApplicationException;

    sget-object p3, Ljavax/ws/rs/core/Response$Status;->BAD_REQUEST:Ljavax/ws/rs/core/Response$Status;

    invoke-direct {p2, p1, p3}, Ljavax/ws/rs/WebApplicationException;-><init>(Ljava/lang/Throwable;Ljavax/ws/rs/core/Response$Status;)V

    throw p2
.end method

.method public abstract readFrom(Ljava/lang/Class;Ljavax/ws/rs/core/MediaType;Ljavax/xml/bind/Unmarshaller;Ljava/io/InputStream;)Ljavax/xml/bind/JAXBElement;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "Ljavax/ws/rs/core/MediaType;",
            "Ljavax/xml/bind/Unmarshaller;",
            "Ljava/io/InputStream;",
            ")",
            "Ljavax/xml/bind/JAXBElement<",
            "*>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/xml/bind/JAXBException;
        }
    .end annotation
.end method

.method public bridge synthetic writeTo(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Ljavax/ws/rs/core/MediaType;Ljavax/ws/rs/core/MultivaluedMap;Ljava/io/OutputStream;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Ljavax/ws/rs/WebApplicationException;
        }
    .end annotation

    .line 1
    check-cast p1, Ljavax/xml/bind/JAXBElement;

    invoke-virtual/range {p0 .. p7}, Lcom/sun/jersey/core/provider/jaxb/AbstractJAXBElementProvider;->writeTo(Ljavax/xml/bind/JAXBElement;Ljava/lang/Class;Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Ljavax/ws/rs/core/MediaType;Ljavax/ws/rs/core/MultivaluedMap;Ljava/io/OutputStream;)V

    return-void
.end method

.method public final writeTo(Ljavax/xml/bind/JAXBElement;Ljava/lang/Class;Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Ljavax/ws/rs/core/MediaType;Ljavax/ws/rs/core/MultivaluedMap;Ljava/io/OutputStream;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljavax/xml/bind/JAXBElement<",
            "*>;",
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
            Ljava/io/IOException;
        }
    .end annotation

    .line 2
    :try_start_0
    invoke-virtual {p1}, Ljavax/xml/bind/JAXBElement;->getDeclaredType()Ljava/lang/Class;

    move-result-object p2

    invoke-virtual {p0, p2, p5}, Lcom/sun/jersey/core/provider/jaxb/AbstractJAXBProvider;->getMarshaller(Ljava/lang/Class;Ljavax/ws/rs/core/MediaType;)Ljavax/xml/bind/Marshaller;

    move-result-object v4

    .line 3
    invoke-static {p5}, Lcom/sun/jersey/core/provider/AbstractMessageReaderWriterProvider;->getCharset(Ljavax/ws/rs/core/MediaType;)Ljava/nio/charset/Charset;

    move-result-object v3

    .line 4
    sget-object p2, Lcom/sun/jersey/core/provider/AbstractMessageReaderWriterProvider;->UTF8:Ljava/nio/charset/Charset;

    if-eq v3, p2, :cond_0

    .line 5
    const-string p2, "jaxb.encoding"

    invoke-virtual {v3}, Ljava/nio/charset/Charset;->name()Ljava/lang/String;

    move-result-object p3

    invoke-interface {v4, p2, p3}, Ljavax/xml/bind/Marshaller;->setProperty(Ljava/lang/String;Ljava/lang/Object;)V

    goto :goto_0

    :catch_0
    move-exception p1

    goto :goto_1

    .line 6
    :cond_0
    :goto_0
    invoke-virtual {p0, v4, p4}, Lcom/sun/jersey/core/provider/jaxb/AbstractJAXBProvider;->setHeader(Ljavax/xml/bind/Marshaller;[Ljava/lang/annotation/Annotation;)V

    move-object v0, p0

    move-object v1, p1

    move-object v2, p5

    move-object v5, p7

    .line 7
    invoke-virtual/range {v0 .. v5}, Lcom/sun/jersey/core/provider/jaxb/AbstractJAXBElementProvider;->writeTo(Ljavax/xml/bind/JAXBElement;Ljavax/ws/rs/core/MediaType;Ljava/nio/charset/Charset;Ljavax/xml/bind/Marshaller;Ljava/io/OutputStream;)V
    :try_end_0
    .catch Ljavax/xml/bind/JAXBException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    .line 8
    :goto_1
    new-instance p2, Ljavax/ws/rs/WebApplicationException;

    sget-object p3, Ljavax/ws/rs/core/Response$Status;->INTERNAL_SERVER_ERROR:Ljavax/ws/rs/core/Response$Status;

    invoke-direct {p2, p1, p3}, Ljavax/ws/rs/WebApplicationException;-><init>(Ljava/lang/Throwable;Ljavax/ws/rs/core/Response$Status;)V

    throw p2
.end method

.method public abstract writeTo(Ljavax/xml/bind/JAXBElement;Ljavax/ws/rs/core/MediaType;Ljava/nio/charset/Charset;Ljavax/xml/bind/Marshaller;Ljava/io/OutputStream;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljavax/xml/bind/JAXBElement<",
            "*>;",
            "Ljavax/ws/rs/core/MediaType;",
            "Ljava/nio/charset/Charset;",
            "Ljavax/xml/bind/Marshaller;",
            "Ljava/io/OutputStream;",
            ")V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/xml/bind/JAXBException;
        }
    .end annotation
.end method
