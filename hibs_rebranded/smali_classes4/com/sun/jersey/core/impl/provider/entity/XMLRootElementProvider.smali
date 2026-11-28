.class public Lcom/sun/jersey/core/impl/provider/entity/XMLRootElementProvider;
.super Lcom/sun/jersey/core/provider/jaxb/AbstractRootElementProvider;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/sun/jersey/core/impl/provider/entity/XMLRootElementProvider$General;,
        Lcom/sun/jersey/core/impl/provider/entity/XMLRootElementProvider$Text;,
        Lcom/sun/jersey/core/impl/provider/entity/XMLRootElementProvider$App;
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
    invoke-direct {p0, p2}, Lcom/sun/jersey/core/provider/jaxb/AbstractRootElementProvider;-><init>(Ljavax/ws/rs/ext/Providers;)V

    .line 2
    iput-object p1, p0, Lcom/sun/jersey/core/impl/provider/entity/XMLRootElementProvider;->spf:Lcom/sun/jersey/spi/inject/Injectable;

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
    invoke-direct {p0, p2, p3}, Lcom/sun/jersey/core/provider/jaxb/AbstractRootElementProvider;-><init>(Ljavax/ws/rs/ext/Providers;Ljavax/ws/rs/core/MediaType;)V

    .line 4
    iput-object p1, p0, Lcom/sun/jersey/core/impl/provider/entity/XMLRootElementProvider;->spf:Lcom/sun/jersey/spi/inject/Injectable;

    return-void
.end method


# virtual methods
.method public readFrom(Ljava/lang/Class;Ljavax/ws/rs/core/MediaType;Ljavax/xml/bind/Unmarshaller;Ljava/io/InputStream;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "Ljava/lang/Object;",
            ">;",
            "Ljavax/ws/rs/core/MediaType;",
            "Ljavax/xml/bind/Unmarshaller;",
            "Ljava/io/InputStream;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/xml/bind/JAXBException;
        }
    .end annotation

    .line 1
    iget-object p2, p0, Lcom/sun/jersey/core/impl/provider/entity/XMLRootElementProvider;->spf:Lcom/sun/jersey/spi/inject/Injectable;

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
    const-class p4, Ljavax/xml/bind/annotation/XmlRootElement;

    .line 14
    .line 15
    invoke-virtual {p1, p4}, Ljava/lang/Class;->isAnnotationPresent(Ljava/lang/Class;)Z

    .line 16
    .line 17
    .line 18
    move-result p4

    .line 19
    if-eqz p4, :cond_0

    .line 20
    .line 21
    invoke-interface {p3, p2}, Ljavax/xml/bind/Unmarshaller;->unmarshal(Ljavax/xml/transform/Source;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    return-object p1

    .line 26
    :cond_0
    invoke-interface {p3, p2, p1}, Ljavax/xml/bind/Unmarshaller;->unmarshal(Ljavax/xml/transform/Source;Ljava/lang/Class;)Ljavax/xml/bind/JAXBElement;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {p1}, Ljavax/xml/bind/JAXBElement;->getValue()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    return-object p1
.end method
