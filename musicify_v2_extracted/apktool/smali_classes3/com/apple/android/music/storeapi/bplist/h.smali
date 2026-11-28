.class public final Lcom/apple/android/music/storeapi/bplist/h;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/storeapi/bplist/h$a;
    }
.end annotation


# static fields
.field public static a:Ljavax/xml/parsers/SAXParserFactory;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "XmlPlistParser"

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/logging/Logger;->getLogger(Ljava/lang/String;)Ljava/util/logging/Logger;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static a(Ljava/io/InputStream;)Lcom/apple/android/music/storeapi/bplist/a;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/xml/parsers/ParserConfigurationException;,
            Lorg/xml/sax/SAXException;,
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/storeapi/bplist/h;->a:Ljavax/xml/parsers/SAXParserFactory;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Ljavax/xml/parsers/SAXParserFactory;->newInstance()Ljavax/xml/parsers/SAXParserFactory;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sput-object v0, Lcom/apple/android/music/storeapi/bplist/h;->a:Ljavax/xml/parsers/SAXParserFactory;

    .line 10
    .line 11
    :cond_0
    sget-object v0, Lcom/apple/android/music/storeapi/bplist/h;->a:Ljavax/xml/parsers/SAXParserFactory;

    .line 12
    .line 13
    invoke-virtual {v0}, Ljavax/xml/parsers/SAXParserFactory;->newSAXParser()Ljavax/xml/parsers/SAXParser;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    new-instance v1, Lcom/apple/android/music/storeapi/bplist/h$a;

    .line 18
    .line 19
    invoke-direct {v1}, Lorg/xml/sax/helpers/DefaultHandler;-><init>()V

    .line 20
    .line 21
    .line 22
    new-instance v2, Ljava/util/ArrayDeque;

    .line 23
    .line 24
    invoke-direct {v2}, Ljava/util/ArrayDeque;-><init>()V

    .line 25
    .line 26
    .line 27
    iput-object v2, v1, Lcom/apple/android/music/storeapi/bplist/h$a;->a:Ljava/util/ArrayDeque;

    .line 28
    .line 29
    new-instance v2, Ljava/util/ArrayDeque;

    .line 30
    .line 31
    invoke-direct {v2}, Ljava/util/ArrayDeque;-><init>()V

    .line 32
    .line 33
    .line 34
    iput-object v2, v1, Lcom/apple/android/music/storeapi/bplist/h$a;->b:Ljava/util/ArrayDeque;

    .line 35
    .line 36
    const/4 v2, 0x0

    .line 37
    iput-object v2, v1, Lcom/apple/android/music/storeapi/bplist/h$a;->c:Ljava/lang/String;

    .line 38
    .line 39
    iput-object v2, v1, Lcom/apple/android/music/storeapi/bplist/h$a;->d:Ljava/io/Serializable;

    .line 40
    .line 41
    iput-object v2, v1, Lcom/apple/android/music/storeapi/bplist/h$a;->e:Ljava/lang/StringBuilder;

    .line 42
    .line 43
    iput-object v2, v1, Lcom/apple/android/music/storeapi/bplist/h$a;->f:Lcom/apple/android/music/storeapi/bplist/a;

    .line 44
    .line 45
    invoke-virtual {v0, p0, v1}, Ljavax/xml/parsers/SAXParser;->parse(Ljava/io/InputStream;Lorg/xml/sax/helpers/DefaultHandler;)V

    .line 46
    .line 47
    .line 48
    iget-object p0, v1, Lcom/apple/android/music/storeapi/bplist/h$a;->f:Lcom/apple/android/music/storeapi/bplist/a;

    .line 49
    .line 50
    return-object p0
.end method
