.class public final Lcom/sun/jersey/core/impl/provider/entity/SourceProvider$SourceWriter;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljavax/ws/rs/ext/MessageBodyWriter;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/sun/jersey/core/impl/provider/entity/SourceProvider;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "SourceWriter"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljavax/ws/rs/ext/MessageBodyWriter<",
        "Ljavax/xml/transform/Source;",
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
.field private final spf:Lcom/sun/jersey/spi/inject/Injectable;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/sun/jersey/spi/inject/Injectable<",
            "Ljavax/xml/parsers/SAXParserFactory;",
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
            "Ljavax/xml/parsers/SAXParserFactory;",
            ">;",
            "Lcom/sun/jersey/spi/inject/Injectable<",
            "Ljavax/xml/transform/TransformerFactory;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/sun/jersey/core/impl/provider/entity/SourceProvider$SourceWriter;->spf:Lcom/sun/jersey/spi/inject/Injectable;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/sun/jersey/core/impl/provider/entity/SourceProvider$SourceWriter;->tf:Lcom/sun/jersey/spi/inject/Injectable;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public bridge synthetic getSize(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Ljavax/ws/rs/core/MediaType;)J
    .locals 0

    .line 2
    check-cast p1, Ljavax/xml/transform/Source;

    invoke-virtual/range {p0 .. p5}, Lcom/sun/jersey/core/impl/provider/entity/SourceProvider$SourceWriter;->getSize(Ljavax/xml/transform/Source;Ljava/lang/Class;Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Ljavax/ws/rs/core/MediaType;)J

    move-result-wide p1

    return-wide p1
.end method

.method public getSize(Ljavax/xml/transform/Source;Ljava/lang/Class;Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Ljavax/ws/rs/core/MediaType;)J
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljavax/xml/transform/Source;",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/reflect/Type;",
            "[",
            "Ljava/lang/annotation/Annotation;",
            "Ljavax/ws/rs/core/MediaType;",
            ")J"
        }
    .end annotation

    .line 1
    const-wide/16 p1, -0x1

    return-wide p1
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
    const-class p2, Ljavax/xml/transform/Source;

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

.method public bridge synthetic writeTo(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Ljavax/ws/rs/core/MediaType;Ljavax/ws/rs/core/MultivaluedMap;Ljava/io/OutputStream;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Ljavax/ws/rs/WebApplicationException;
        }
    .end annotation

    .line 1
    check-cast p1, Ljavax/xml/transform/Source;

    invoke-virtual/range {p0 .. p7}, Lcom/sun/jersey/core/impl/provider/entity/SourceProvider$SourceWriter;->writeTo(Ljavax/xml/transform/Source;Ljava/lang/Class;Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Ljavax/ws/rs/core/MediaType;Ljavax/ws/rs/core/MultivaluedMap;Ljava/io/OutputStream;)V

    return-void
.end method

.method public writeTo(Ljavax/xml/transform/Source;Ljava/lang/Class;Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Ljavax/ws/rs/core/MediaType;Ljavax/ws/rs/core/MultivaluedMap;Ljava/io/OutputStream;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljavax/xml/transform/Source;",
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
    instance-of p2, p1, Ljavax/xml/transform/stream/StreamSource;

    if-eqz p2, :cond_0

    .line 3
    check-cast p1, Ljavax/xml/transform/stream/StreamSource;

    .line 4
    new-instance p2, Lorg/xml/sax/InputSource;

    invoke-virtual {p1}, Ljavax/xml/transform/stream/StreamSource;->getInputStream()Ljava/io/InputStream;

    move-result-object p1

    invoke-direct {p2, p1}, Lorg/xml/sax/InputSource;-><init>(Ljava/io/InputStream;)V

    .line 5
    new-instance p1, Ljavax/xml/transform/sax/SAXSource;

    iget-object p3, p0, Lcom/sun/jersey/core/impl/provider/entity/SourceProvider$SourceWriter;->spf:Lcom/sun/jersey/spi/inject/Injectable;

    invoke-interface {p3}, Lcom/sun/jersey/spi/inject/Injectable;->getValue()Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Ljavax/xml/parsers/SAXParserFactory;

    invoke-virtual {p3}, Ljavax/xml/parsers/SAXParserFactory;->newSAXParser()Ljavax/xml/parsers/SAXParser;

    move-result-object p3

    invoke-virtual {p3}, Ljavax/xml/parsers/SAXParser;->getXMLReader()Lorg/xml/sax/XMLReader;

    move-result-object p3

    invoke-direct {p1, p3, p2}, Ljavax/xml/transform/sax/SAXSource;-><init>(Lorg/xml/sax/XMLReader;Lorg/xml/sax/InputSource;)V

    goto :goto_0

    :catch_0
    move-exception p1

    goto :goto_1

    :catch_1
    move-exception p1

    goto :goto_2

    :catch_2
    move-exception p1

    goto :goto_3

    .line 6
    :cond_0
    :goto_0
    new-instance p2, Ljavax/xml/transform/stream/StreamResult;

    invoke-direct {p2, p7}, Ljavax/xml/transform/stream/StreamResult;-><init>(Ljava/io/OutputStream;)V

    .line 7
    iget-object p3, p0, Lcom/sun/jersey/core/impl/provider/entity/SourceProvider$SourceWriter;->tf:Lcom/sun/jersey/spi/inject/Injectable;

    invoke-interface {p3}, Lcom/sun/jersey/spi/inject/Injectable;->getValue()Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Ljavax/xml/transform/TransformerFactory;

    invoke-virtual {p3}, Ljavax/xml/transform/TransformerFactory;->newTransformer()Ljavax/xml/transform/Transformer;

    move-result-object p3

    invoke-virtual {p3, p1, p2}, Ljavax/xml/transform/Transformer;->transform(Ljavax/xml/transform/Source;Ljavax/xml/transform/Result;)V
    :try_end_0
    .catch Lorg/xml/sax/SAXException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljavax/xml/parsers/ParserConfigurationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljavax/xml/transform/TransformerException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    .line 8
    :goto_1
    new-instance p2, Ljavax/ws/rs/WebApplicationException;

    sget-object p3, Ljavax/ws/rs/core/Response$Status;->INTERNAL_SERVER_ERROR:Ljavax/ws/rs/core/Response$Status;

    invoke-direct {p2, p1, p3}, Ljavax/ws/rs/WebApplicationException;-><init>(Ljava/lang/Throwable;Ljavax/ws/rs/core/Response$Status;)V

    throw p2

    .line 9
    :goto_2
    new-instance p2, Ljavax/ws/rs/WebApplicationException;

    sget-object p3, Ljavax/ws/rs/core/Response$Status;->INTERNAL_SERVER_ERROR:Ljavax/ws/rs/core/Response$Status;

    invoke-direct {p2, p1, p3}, Ljavax/ws/rs/WebApplicationException;-><init>(Ljava/lang/Throwable;Ljavax/ws/rs/core/Response$Status;)V

    throw p2

    .line 10
    :goto_3
    new-instance p2, Ljavax/ws/rs/WebApplicationException;

    sget-object p3, Ljavax/ws/rs/core/Response$Status;->INTERNAL_SERVER_ERROR:Ljavax/ws/rs/core/Response$Status;

    invoke-direct {p2, p1, p3}, Ljavax/ws/rs/WebApplicationException;-><init>(Ljava/lang/Throwable;Ljavax/ws/rs/core/Response$Status;)V

    throw p2
.end method
