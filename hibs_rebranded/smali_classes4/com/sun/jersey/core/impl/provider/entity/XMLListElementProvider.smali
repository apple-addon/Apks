.class public Lcom/sun/jersey/core/impl/provider/entity/XMLListElementProvider;
.super Lcom/sun/jersey/core/provider/jaxb/AbstractListElementProvider;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/sun/jersey/core/impl/provider/entity/XMLListElementProvider$General;,
        Lcom/sun/jersey/core/impl/provider/entity/XMLListElementProvider$Text;,
        Lcom/sun/jersey/core/impl/provider/entity/XMLListElementProvider$App;
    }
.end annotation


# instance fields
.field private final xif:Lcom/sun/jersey/spi/inject/Injectable;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/sun/jersey/spi/inject/Injectable<",
            "Ljavax/xml/stream/XMLInputFactory;",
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
            "Ljavax/xml/stream/XMLInputFactory;",
            ">;",
            "Ljavax/ws/rs/ext/Providers;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p2}, Lcom/sun/jersey/core/provider/jaxb/AbstractListElementProvider;-><init>(Ljavax/ws/rs/ext/Providers;)V

    .line 2
    iput-object p1, p0, Lcom/sun/jersey/core/impl/provider/entity/XMLListElementProvider;->xif:Lcom/sun/jersey/spi/inject/Injectable;

    return-void
.end method

.method public constructor <init>(Lcom/sun/jersey/spi/inject/Injectable;Ljavax/ws/rs/ext/Providers;Ljavax/ws/rs/core/MediaType;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/sun/jersey/spi/inject/Injectable<",
            "Ljavax/xml/stream/XMLInputFactory;",
            ">;",
            "Ljavax/ws/rs/ext/Providers;",
            "Ljavax/ws/rs/core/MediaType;",
            ")V"
        }
    .end annotation

    .line 3
    invoke-direct {p0, p2, p3}, Lcom/sun/jersey/core/provider/jaxb/AbstractListElementProvider;-><init>(Ljavax/ws/rs/ext/Providers;Ljavax/ws/rs/core/MediaType;)V

    .line 4
    iput-object p1, p0, Lcom/sun/jersey/core/impl/provider/entity/XMLListElementProvider;->xif:Lcom/sun/jersey/spi/inject/Injectable;

    return-void
.end method


# virtual methods
.method public final getXMLStreamReader(Ljava/lang/Class;Ljavax/ws/rs/core/MediaType;Ljavax/xml/bind/Unmarshaller;Ljava/io/InputStream;)Ljavax/xml/stream/XMLStreamReader;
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
            "Ljavax/xml/stream/XMLStreamReader;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/xml/stream/XMLStreamException;
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lcom/sun/jersey/core/impl/provider/entity/XMLListElementProvider;->xif:Lcom/sun/jersey/spi/inject/Injectable;

    .line 2
    .line 3
    invoke-interface {p1}, Lcom/sun/jersey/spi/inject/Injectable;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Ljavax/xml/stream/XMLInputFactory;

    .line 8
    .line 9
    invoke-virtual {p1, p4}, Ljavax/xml/stream/XMLInputFactory;->createXMLStreamReader(Ljava/io/InputStream;)Ljavax/xml/stream/XMLStreamReader;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final writeList(Ljava/lang/Class;Ljava/util/Collection;Ljavax/ws/rs/core/MediaType;Ljava/nio/charset/Charset;Ljavax/xml/bind/Marshaller;Ljava/io/OutputStream;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/util/Collection<",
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
            Ljavax/xml/bind/JAXBException;,
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/sun/jersey/core/provider/jaxb/AbstractListElementProvider;->getRootElementName(Ljava/lang/Class;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p4}, Ljava/nio/charset/Charset;->name()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p3

    .line 9
    const-string p4, "<?xml version=\"1.0\" encoding=\"%s\" standalone=\"yes\"?>"

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    new-array v1, v0, [Ljava/lang/Object;

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    aput-object p3, v1, v2

    .line 16
    .line 17
    invoke-static {p4, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p4

    .line 21
    invoke-virtual {p4, p3}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    .line 22
    .line 23
    .line 24
    move-result-object p4

    .line 25
    invoke-virtual {p6, p4}, Ljava/io/OutputStream;->write([B)V

    .line 26
    .line 27
    .line 28
    const-string p4, "com.sun.xml.bind.xmlHeaders"

    .line 29
    .line 30
    :try_start_0
    invoke-interface {p5, p4}, Ljavax/xml/bind/Marshaller;->getProperty(Ljava/lang/String;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    check-cast v1, Ljava/lang/String;
    :try_end_0
    .catch Ljavax/xml/bind/PropertyException; {:try_start_0 .. :try_end_0} :catch_0

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :catch_0
    const-string p4, "com.sun.xml.internal.bind.xmlHeaders"

    .line 38
    .line 39
    :try_start_1
    invoke-interface {p5, p4}, Ljavax/xml/bind/Marshaller;->getProperty(Ljava/lang/String;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    check-cast v1, Ljava/lang/String;
    :try_end_1
    .catch Ljavax/xml/bind/PropertyException; {:try_start_1 .. :try_end_1} :catch_1

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :catch_1
    const-class v1, Lcom/sun/jersey/core/impl/provider/entity/XMLListElementProvider;

    .line 47
    .line 48
    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    invoke-static {v1}, Ljava/util/logging/Logger;->getLogger(Ljava/lang/String;)Ljava/util/logging/Logger;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    sget-object v3, Ljava/util/logging/Level;->WARNING:Ljava/util/logging/Level;

    .line 57
    .line 58
    const-string v4, "@XmlHeader annotation is not supported with this JAXB implementation. Please use JAXB RI if you need this feature."

    .line 59
    .line 60
    invoke-virtual {v1, v3, v4}, Ljava/util/logging/Logger;->log(Ljava/util/logging/Level;Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    const/4 v1, 0x0

    .line 64
    :goto_0
    if-eqz v1, :cond_0

    .line 65
    .line 66
    const-string v3, ""

    .line 67
    .line 68
    invoke-interface {p5, p4, v3}, Ljavax/xml/bind/Marshaller;->setProperty(Ljava/lang/String;Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v1, p3}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    .line 72
    .line 73
    .line 74
    move-result-object p4

    .line 75
    invoke-virtual {p6, p4}, Ljava/io/OutputStream;->write([B)V

    .line 76
    .line 77
    .line 78
    :cond_0
    const-string p4, "<%s>"

    .line 79
    .line 80
    new-array v1, v0, [Ljava/lang/Object;

    .line 81
    .line 82
    aput-object p1, v1, v2

    .line 83
    .line 84
    invoke-static {p4, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object p4

    .line 88
    invoke-virtual {p4, p3}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    .line 89
    .line 90
    .line 91
    move-result-object p4

    .line 92
    invoke-virtual {p6, p4}, Ljava/io/OutputStream;->write([B)V

    .line 93
    .line 94
    .line 95
    invoke-interface {p2}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 96
    .line 97
    .line 98
    move-result-object p2

    .line 99
    :goto_1
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 100
    .line 101
    .line 102
    move-result p4

    .line 103
    if-eqz p4, :cond_1

    .line 104
    .line 105
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object p4

    .line 109
    invoke-interface {p5, p4, p6}, Ljavax/xml/bind/Marshaller;->marshal(Ljava/lang/Object;Ljava/io/OutputStream;)V

    .line 110
    .line 111
    .line 112
    goto :goto_1

    .line 113
    :cond_1
    const-string p2, "</%s>"

    .line 114
    .line 115
    new-array p4, v0, [Ljava/lang/Object;

    .line 116
    .line 117
    aput-object p1, p4, v2

    .line 118
    .line 119
    invoke-static {p2, p4}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    invoke-virtual {p1, p3}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    invoke-virtual {p6, p1}, Ljava/io/OutputStream;->write([B)V

    .line 128
    .line 129
    .line 130
    return-void
.end method
