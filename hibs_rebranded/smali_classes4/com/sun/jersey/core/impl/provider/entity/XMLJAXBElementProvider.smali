.class public Lcom/sun/jersey/core/impl/provider/entity/XMLJAXBElementProvider;
.super Lcom/sun/jersey/core/provider/jaxb/AbstractJAXBElementProvider;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/sun/jersey/core/impl/provider/entity/XMLJAXBElementProvider$General;,
        Lcom/sun/jersey/core/impl/provider/entity/XMLJAXBElementProvider$Text;,
        Lcom/sun/jersey/core/impl/provider/entity/XMLJAXBElementProvider$App;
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
    invoke-direct {p0, p2}, Lcom/sun/jersey/core/provider/jaxb/AbstractJAXBElementProvider;-><init>(Ljavax/ws/rs/ext/Providers;)V

    .line 2
    iput-object p1, p0, Lcom/sun/jersey/core/impl/provider/entity/XMLJAXBElementProvider;->spf:Lcom/sun/jersey/spi/inject/Injectable;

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
    invoke-direct {p0, p2, p3}, Lcom/sun/jersey/core/provider/jaxb/AbstractJAXBElementProvider;-><init>(Ljavax/ws/rs/ext/Providers;Ljavax/ws/rs/core/MediaType;)V

    .line 4
    iput-object p1, p0, Lcom/sun/jersey/core/impl/provider/entity/XMLJAXBElementProvider;->spf:Lcom/sun/jersey/spi/inject/Injectable;

    return-void
.end method


# virtual methods
.method public final readFrom(Ljava/lang/Class;Ljavax/ws/rs/core/MediaType;Ljavax/xml/bind/Unmarshaller;Ljava/io/InputStream;)Ljavax/xml/bind/JAXBElement;
    .locals 0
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

    .line 1
    iget-object p2, p0, Lcom/sun/jersey/core/impl/provider/entity/XMLJAXBElementProvider;->spf:Lcom/sun/jersey/spi/inject/Injectable;

    .line 2
    .line 3
    invoke-interface {p2}, Lcom/sun/jersey/spi/inject/Injectable;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    check-cast p2, Ljavax/xml/parsers/SAXParserFactory;

    .line 8
    .line 9
    invoke-static {p2, p4}, Lcom/sun/jersey/core/provider/jaxb/AbstractJAXBProvider;->getSAXSource(Ljavax/xml/parsers/SAXParserFactory;Ljava/io/InputStream;)Ljavax/xml/transform/sax/SAXSource;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    invoke-interface {p3, p2, p1}, Ljavax/xml/bind/Unmarshaller;->unmarshal(Ljavax/xml/transform/Source;Ljava/lang/Class;)Ljavax/xml/bind/JAXBElement;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method public final writeTo(Ljavax/xml/bind/JAXBElement;Ljavax/ws/rs/core/MediaType;Ljava/nio/charset/Charset;Ljavax/xml/bind/Marshaller;Ljava/io/OutputStream;)V
    .locals 0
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

    .line 1
    invoke-interface {p4, p1, p5}, Ljavax/xml/bind/Marshaller;->marshal(Ljava/lang/Object;Ljava/io/OutputStream;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method
