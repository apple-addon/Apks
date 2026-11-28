.class public final Lcom/sun/jersey/core/impl/provider/entity/DocumentProvider;
.super Lcom/sun/jersey/core/provider/AbstractMessageReaderWriterProvider;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/sun/jersey/core/provider/AbstractMessageReaderWriterProvider<",
        "Lorg/w3c/dom/Document;",
        ">;"
    }
.end annotation

.annotation runtime Ljavax/ws/rs/Consumes;
    value = {
        "application/xml",
        "text/xml",
        "*/*"
    }
.end annotation

.annotation runtime Ljavax/ws/rs/Produces;
    value = {
        "application/xml",
        "text/xml",
        "*/*"
    }
.end annotation


# instance fields
.field private final dbf:Lcom/sun/jersey/spi/inject/Injectable;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/sun/jersey/spi/inject/Injectable<",
            "Ljavax/xml/parsers/DocumentBuilderFactory;",
            ">;"
        }
    .end annotation
.end field

.field private final tf:Lcom/sun/jersey/spi/inject/Injectable;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/sun/jersey/spi/inject/Injectable<",
            "Ljavax/xml/transform/TransformerFactory;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/sun/jersey/spi/inject/Injectable;Lcom/sun/jersey/spi/inject/Injectable;)V
    .locals 0
    .param p1    # Lcom/sun/jersey/spi/inject/Injectable;
        .annotation runtime Ljavax/ws/rs/core/Context;
        .end annotation
    .end param
    .param p2    # Lcom/sun/jersey/spi/inject/Injectable;
        .annotation runtime Ljavax/ws/rs/core/Context;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/sun/jersey/spi/inject/Injectable<",
            "Ljavax/xml/parsers/DocumentBuilderFactory;",
            ">;",
            "Lcom/sun/jersey/spi/inject/Injectable<",
            "Ljavax/xml/transform/TransformerFactory;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/sun/jersey/core/provider/AbstractMessageReaderWriterProvider;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/sun/jersey/core/impl/provider/entity/DocumentProvider;->dbf:Lcom/sun/jersey/spi/inject/Injectable;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/sun/jersey/core/impl/provider/entity/DocumentProvider;->tf:Lcom/sun/jersey/spi/inject/Injectable;

    .line 7
    .line 8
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
    const-class p2, Lorg/w3c/dom/Document;

    .line 2
    .line 3
    if-ne p2, p1, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 p1, 0x0

    .line 8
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
    const-class p2, Lorg/w3c/dom/Document;

    .line 2
    .line 3
    invoke-virtual {p2, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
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
    invoke-virtual/range {p0 .. p6}, Lcom/sun/jersey/core/impl/provider/entity/DocumentProvider;->readFrom(Ljava/lang/Class;Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Ljavax/ws/rs/core/MediaType;Ljavax/ws/rs/core/MultivaluedMap;Ljava/io/InputStream;)Lorg/w3c/dom/Document;

    move-result-object p1

    return-object p1
.end method

.method public readFrom(Ljava/lang/Class;Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Ljavax/ws/rs/core/MediaType;Ljavax/ws/rs/core/MultivaluedMap;Ljava/io/InputStream;)Lorg/w3c/dom/Document;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "Lorg/w3c/dom/Document;",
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
            "Lorg/w3c/dom/Document;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 2
    :try_start_0
    iget-object p1, p0, Lcom/sun/jersey/core/impl/provider/entity/DocumentProvider;->dbf:Lcom/sun/jersey/spi/inject/Injectable;

    invoke-interface {p1}, Lcom/sun/jersey/spi/inject/Injectable;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljavax/xml/parsers/DocumentBuilderFactory;

    invoke-virtual {p1}, Ljavax/xml/parsers/DocumentBuilderFactory;->newDocumentBuilder()Ljavax/xml/parsers/DocumentBuilder;

    move-result-object p1

    invoke-virtual {p1, p6}, Ljavax/xml/parsers/DocumentBuilder;->parse(Ljava/io/InputStream;)Lorg/w3c/dom/Document;

    move-result-object p1
    :try_end_0
    .catch Lorg/xml/sax/SAXException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljavax/xml/parsers/ParserConfigurationException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p1

    :catch_0
    move-exception p1

    goto :goto_0

    :catch_1
    move-exception p1

    goto :goto_1

    .line 3
    :goto_0
    new-instance p2, Ljavax/ws/rs/WebApplicationException;

    sget-object p3, Ljavax/ws/rs/core/Response$Status;->INTERNAL_SERVER_ERROR:Ljavax/ws/rs/core/Response$Status;

    invoke-direct {p2, p1, p3}, Ljavax/ws/rs/WebApplicationException;-><init>(Ljava/lang/Throwable;Ljavax/ws/rs/core/Response$Status;)V

    throw p2

    .line 4
    :goto_1
    new-instance p2, Ljavax/ws/rs/WebApplicationException;

    sget-object p3, Ljavax/ws/rs/core/Response$Status;->BAD_REQUEST:Ljavax/ws/rs/core/Response$Status;

    invoke-direct {p2, p1, p3}, Ljavax/ws/rs/WebApplicationException;-><init>(Ljava/lang/Throwable;Ljavax/ws/rs/core/Response$Status;)V

    throw p2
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
    check-cast p1, Lorg/w3c/dom/Document;

    invoke-virtual/range {p0 .. p7}, Lcom/sun/jersey/core/impl/provider/entity/DocumentProvider;->writeTo(Lorg/w3c/dom/Document;Ljava/lang/Class;Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Ljavax/ws/rs/core/MediaType;Ljavax/ws/rs/core/MultivaluedMap;Ljava/io/OutputStream;)V

    return-void
.end method

.method public writeTo(Lorg/w3c/dom/Document;Ljava/lang/Class;Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Ljavax/ws/rs/core/MediaType;Ljavax/ws/rs/core/MultivaluedMap;Ljava/io/OutputStream;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/w3c/dom/Document;",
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
    new-instance p2, Ljavax/xml/transform/stream/StreamResult;

    invoke-direct {p2, p7}, Ljavax/xml/transform/stream/StreamResult;-><init>(Ljava/io/OutputStream;)V

    .line 3
    iget-object p3, p0, Lcom/sun/jersey/core/impl/provider/entity/DocumentProvider;->tf:Lcom/sun/jersey/spi/inject/Injectable;

    invoke-interface {p3}, Lcom/sun/jersey/spi/inject/Injectable;->getValue()Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Ljavax/xml/transform/TransformerFactory;

    invoke-virtual {p3}, Ljavax/xml/transform/TransformerFactory;->newTransformer()Ljavax/xml/transform/Transformer;

    move-result-object p3

    new-instance p4, Ljavax/xml/transform/dom/DOMSource;

    invoke-direct {p4, p1}, Ljavax/xml/transform/dom/DOMSource;-><init>(Lorg/w3c/dom/Node;)V

    invoke-virtual {p3, p4, p2}, Ljavax/xml/transform/Transformer;->transform(Ljavax/xml/transform/Source;Ljavax/xml/transform/Result;)V
    :try_end_0
    .catch Ljavax/xml/transform/TransformerException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p1

    .line 4
    new-instance p2, Ljavax/ws/rs/WebApplicationException;

    sget-object p3, Ljavax/ws/rs/core/Response$Status;->INTERNAL_SERVER_ERROR:Ljavax/ws/rs/core/Response$Status;

    invoke-direct {p2, p1, p3}, Ljavax/ws/rs/WebApplicationException;-><init>(Ljava/lang/Throwable;Ljavax/ws/rs/core/Response$Status;)V

    throw p2
.end method
