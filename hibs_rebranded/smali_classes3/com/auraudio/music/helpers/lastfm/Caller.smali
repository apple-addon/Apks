.class public Lcom/auraudio/music/helpers/lastfm/Caller;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final DEFAULT_API_ROOT:Ljava/lang/String; = "http://ws.audioscrobbler.com/2.0/"

.field private static final PARAM_API_KEY:Ljava/lang/String; = "api_key"

.field private static final instance:Lcom/auraudio/music/helpers/lastfm/Caller;


# instance fields
.field private final apiRootUrl:Ljava/lang/String;

.field private lastResult:Lcom/auraudio/music/helpers/lastfm/Result;

.field private final userAgent:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/helpers/lastfm/Caller;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/helpers/lastfm/Caller;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/auraudio/music/helpers/lastfm/Caller;->instance:Lcom/auraudio/music/helpers/lastfm/Caller;

    .line 7
    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "http://ws.audioscrobbler.com/2.0/"

    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/helpers/lastfm/Caller;->apiRootUrl:Ljava/lang/String;

    .line 7
    .line 8
    const-string v0, "Apollo"

    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/helpers/lastfm/Caller;->userAgent:Ljava/lang/String;

    .line 11
    .line 12
    return-void
.end method

.method private varargs buildPostBody(Ljava/lang/String;Ljava/util/Map;[Ljava/lang/String;)Ljava/lang/String;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;[",
            "Ljava/lang/String;",
            ")",
            "Ljava/lang/String;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const/16 v1, 0x64

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 6
    .line 7
    .line 8
    const-string v1, "method="

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const/16 p1, 0x26

    .line 17
    .line 18
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-interface {p2}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    invoke-interface {p2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    :cond_0
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    const/16 v2, 0x3d

    .line 34
    .line 35
    if-eqz v1, :cond_2

    .line 36
    .line 37
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    check-cast v1, Ljava/util/Map$Entry;

    .line 42
    .line 43
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    check-cast v3, Ljava/lang/String;

    .line 48
    .line 49
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    check-cast v1, Ljava/lang/String;

    .line 60
    .line 61
    invoke-static {v1}, Lcom/auraudio/music/tools/StringUtilities;->encode(Ljava/lang/String;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 69
    .line 70
    .line 71
    move-result v1

    .line 72
    if-nez v1, :cond_1

    .line 73
    .line 74
    array-length v1, p3

    .line 75
    if-lez v1, :cond_0

    .line 76
    .line 77
    :cond_1
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_2
    array-length p2, p3

    .line 82
    const/4 v1, 0x0

    .line 83
    const/4 v3, 0x0

    .line 84
    :goto_1
    if-ge v1, p2, :cond_6

    .line 85
    .line 86
    aget-object v4, p3, v1

    .line 87
    .line 88
    rem-int/lit8 v5, v3, 0x2

    .line 89
    .line 90
    if-nez v5, :cond_3

    .line 91
    .line 92
    goto :goto_2

    .line 93
    :cond_3
    invoke-static {v4}, Lcom/auraudio/music/tools/StringUtilities;->encode(Ljava/lang/String;)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v4

    .line 97
    :goto_2
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    add-int/lit8 v3, v3, 0x1

    .line 101
    .line 102
    array-length v4, p3

    .line 103
    if-eq v3, v4, :cond_5

    .line 104
    .line 105
    rem-int/lit8 v4, v3, 0x2

    .line 106
    .line 107
    if-nez v4, :cond_4

    .line 108
    .line 109
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 110
    .line 111
    .line 112
    goto :goto_3

    .line 113
    :cond_4
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    :cond_5
    :goto_3
    add-int/lit8 v1, v1, 0x1

    .line 117
    .line 118
    goto :goto_1

    .line 119
    :cond_6
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    return-object p1
.end method

.method private call(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/auraudio/music/helpers/lastfm/Session;)Lcom/auraudio/music/helpers/lastfm/Result;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Lcom/auraudio/music/helpers/lastfm/Session;",
            ")",
            "Lcom/auraudio/music/helpers/lastfm/Result;"
        }
    .end annotation

    .line 5
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0, p3}, Ljava/util/HashMap;-><init>(Ljava/util/Map;)V

    .line 6
    const-string p3, "api_key"

    invoke-interface {v0, p3, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    if-eqz p4, :cond_0

    .line 7
    const-string p2, "sk"

    invoke-virtual {p4}, Lcom/auraudio/music/helpers/lastfm/Session;->getKey()Ljava/lang/String;

    move-result-object p3

    invoke-interface {v0, p2, p3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    :cond_0
    :try_start_0
    invoke-direct {p0, p1, v0}, Lcom/auraudio/music/helpers/lastfm/Caller;->openPostConnection(Ljava/lang/String;Ljava/util/Map;)Ljava/net/HttpURLConnection;

    move-result-object p1

    .line 9
    invoke-direct {p0, p1}, Lcom/auraudio/music/helpers/lastfm/Caller;->getInputStreamFromConnection(Ljava/net/HttpURLConnection;)Ljava/io/InputStream;

    move-result-object p2

    if-nez p2, :cond_1

    .line 10
    invoke-virtual {p1}, Ljava/net/HttpURLConnection;->getResponseCode()I

    move-result p2

    .line 11
    invoke-virtual {p1}, Ljava/net/HttpURLConnection;->getResponseMessage()Ljava/lang/String;

    move-result-object p1

    .line 12
    invoke-static {p2, p1}, Lcom/auraudio/music/helpers/lastfm/Result;->createHttpErrorResult(ILjava/lang/String;)Lcom/auraudio/music/helpers/lastfm/Result;

    move-result-object p1

    iput-object p1, p0, Lcom/auraudio/music/helpers/lastfm/Caller;->lastResult:Lcom/auraudio/music/helpers/lastfm/Result;
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p1

    :catch_0
    move-exception p1

    goto :goto_2

    .line 13
    :cond_1
    :try_start_1
    invoke-direct {p0, p2}, Lcom/auraudio/music/helpers/lastfm/Caller;->createResultFromInputStream(Ljava/io/InputStream;)Lcom/auraudio/music/helpers/lastfm/Result;

    move-result-object p1

    .line 14
    iput-object p1, p0, Lcom/auraudio/music/helpers/lastfm/Caller;->lastResult:Lcom/auraudio/music/helpers/lastfm/Result;
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_2
    .catch Lorg/xml/sax/SAXException; {:try_start_1 .. :try_end_1} :catch_1

    return-object p1

    :catch_1
    move-exception p1

    goto :goto_0

    :catch_2
    move-exception p1

    goto :goto_1

    .line 15
    :goto_0
    new-instance p2, Ljava/lang/RuntimeException;

    invoke-direct {p2, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    throw p2

    .line 16
    :goto_1
    new-instance p2, Ljava/lang/RuntimeException;

    invoke-direct {p2, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    throw p2

    .line 17
    :goto_2
    new-instance p2, Ljava/lang/RuntimeException;

    invoke-direct {p2, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    throw p2
.end method

.method private createResultFromInputStream(Ljava/io/InputStream;)Lcom/auraudio/music/helpers/lastfm/Result;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;,
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/helpers/lastfm/Caller;->newDocumentBuilder()Ljavax/xml/parsers/DocumentBuilder;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lorg/xml/sax/InputSource;

    .line 6
    .line 7
    new-instance v2, Ljava/io/InputStreamReader;

    .line 8
    .line 9
    const-string v3, "UTF-8"

    .line 10
    .line 11
    invoke-direct {v2, p1, v3}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-direct {v1, v2}, Lorg/xml/sax/InputSource;-><init>(Ljava/io/Reader;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljavax/xml/parsers/DocumentBuilder;->parse(Lorg/xml/sax/InputSource;)Lorg/w3c/dom/Document;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-interface {p1}, Lorg/w3c/dom/Document;->getDocumentElement()Lorg/w3c/dom/Element;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    const-string v1, "status"

    .line 26
    .line 27
    invoke-interface {v0, v1}, Lorg/w3c/dom/Element;->getAttribute(Ljava/lang/String;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    const-string v2, "ok"

    .line 32
    .line 33
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    if-eqz v1, :cond_0

    .line 38
    .line 39
    sget-object v1, Lcom/auraudio/music/helpers/lastfm/Result$Status;->OK:Lcom/auraudio/music/helpers/lastfm/Result$Status;

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    sget-object v1, Lcom/auraudio/music/helpers/lastfm/Result$Status;->FAILED:Lcom/auraudio/music/helpers/lastfm/Result$Status;

    .line 43
    .line 44
    :goto_0
    sget-object v2, Lcom/auraudio/music/helpers/lastfm/Result$Status;->FAILED:Lcom/auraudio/music/helpers/lastfm/Result$Status;

    .line 45
    .line 46
    if-ne v1, v2, :cond_1

    .line 47
    .line 48
    const-string p1, "error"

    .line 49
    .line 50
    invoke-interface {v0, p1}, Lorg/w3c/dom/Element;->getElementsByTagName(Ljava/lang/String;)Lorg/w3c/dom/NodeList;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    const/4 v0, 0x0

    .line 55
    invoke-interface {p1, v0}, Lorg/w3c/dom/NodeList;->item(I)Lorg/w3c/dom/Node;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    check-cast p1, Lorg/w3c/dom/Element;

    .line 60
    .line 61
    const-string v0, "code"

    .line 62
    .line 63
    invoke-interface {p1, v0}, Lorg/w3c/dom/Element;->getAttribute(Ljava/lang/String;)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 68
    .line 69
    .line 70
    move-result v0

    .line 71
    invoke-interface {p1}, Lorg/w3c/dom/Node;->getTextContent()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    invoke-static {v0, p1}, Lcom/auraudio/music/helpers/lastfm/Result;->createRestErrorResult(ILjava/lang/String;)Lcom/auraudio/music/helpers/lastfm/Result;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    return-object p1

    .line 80
    :cond_1
    invoke-static {p1}, Lcom/auraudio/music/helpers/lastfm/Result;->createOkResult(Lorg/w3c/dom/Document;)Lcom/auraudio/music/helpers/lastfm/Result;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    return-object p1
.end method

.method private getInputStreamFromConnection(Ljava/net/HttpURLConnection;)Ljava/io/InputStream;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ljava/net/HttpURLConnection;->getResponseCode()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/16 v1, 0x193

    .line 6
    .line 7
    if-eq v0, v1, :cond_2

    .line 8
    .line 9
    const/16 v1, 0x190

    .line 10
    .line 11
    if-ne v0, v1, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/16 v1, 0xc8

    .line 15
    .line 16
    if-ne v0, v1, :cond_1

    .line 17
    .line 18
    invoke-virtual {p1}, Ljava/net/URLConnection;->getInputStream()Ljava/io/InputStream;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    return-object p1

    .line 23
    :cond_1
    const/4 p1, 0x0

    .line 24
    return-object p1

    .line 25
    :cond_2
    :goto_0
    invoke-virtual {p1}, Ljava/net/HttpURLConnection;->getErrorStream()Ljava/io/InputStream;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    return-object p1
.end method

.method public static getInstance()Lcom/auraudio/music/helpers/lastfm/Caller;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/helpers/lastfm/Caller;->instance:Lcom/auraudio/music/helpers/lastfm/Caller;

    .line 2
    .line 3
    return-object v0
.end method

.method private newDocumentBuilder()Ljavax/xml/parsers/DocumentBuilder;
    .locals 2

    .line 1
    :try_start_0
    invoke-static {}, Ljavax/xml/parsers/DocumentBuilderFactory;->newInstance()Ljavax/xml/parsers/DocumentBuilderFactory;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljavax/xml/parsers/DocumentBuilderFactory;->newDocumentBuilder()Ljavax/xml/parsers/DocumentBuilder;

    .line 6
    .line 7
    .line 8
    move-result-object v0
    :try_end_0
    .catch Ljavax/xml/parsers/ParserConfigurationException; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    return-object v0

    .line 10
    :catch_0
    move-exception v0

    .line 11
    new-instance v1, Ljava/lang/RuntimeException;

    .line 12
    .line 13
    invoke-direct {v1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 14
    .line 15
    .line 16
    throw v1
.end method

.method private openPostConnection(Ljava/lang/String;Ljava/util/Map;)Ljava/net/HttpURLConnection;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/net/HttpURLConnection;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "http://ws.audioscrobbler.com/2.0/"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/auraudio/music/helpers/lastfm/Caller;->openConnection(Ljava/lang/String;)Ljava/net/HttpURLConnection;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "POST"

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Ljava/net/HttpURLConnection;->setRequestMethod(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    invoke-virtual {v0, v1}, Ljava/net/URLConnection;->setDoOutput(Z)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v1}, Ljava/net/URLConnection;->setUseCaches(Z)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0}, Ljava/net/URLConnection;->getOutputStream()Ljava/io/OutputStream;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    new-instance v2, Ljava/io/BufferedWriter;

    .line 24
    .line 25
    new-instance v3, Ljava/io/OutputStreamWriter;

    .line 26
    .line 27
    invoke-direct {v3, v1}, Ljava/io/OutputStreamWriter;-><init>(Ljava/io/OutputStream;)V

    .line 28
    .line 29
    .line 30
    invoke-direct {v2, v3}, Ljava/io/BufferedWriter;-><init>(Ljava/io/Writer;)V

    .line 31
    .line 32
    .line 33
    const/4 v1, 0x0

    .line 34
    new-array v1, v1, [Ljava/lang/String;

    .line 35
    .line 36
    invoke-direct {p0, p1, p2, v1}, Lcom/auraudio/music/helpers/lastfm/Caller;->buildPostBody(Ljava/lang/String;Ljava/util/Map;[Ljava/lang/String;)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-virtual {v2, p1}, Ljava/io/Writer;->write(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v2}, Ljava/io/BufferedWriter;->close()V

    .line 44
    .line 45
    .line 46
    return-object v0
.end method


# virtual methods
.method public call(Ljava/lang/String;Lcom/auraudio/music/helpers/lastfm/Session;Ljava/util/Map;)Lcom/auraudio/music/helpers/lastfm/Result;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/helpers/lastfm/Session;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)",
            "Lcom/auraudio/music/helpers/lastfm/Result;"
        }
    .end annotation

    .line 4
    invoke-virtual {p2}, Lcom/auraudio/music/helpers/lastfm/Session;->getApiKey()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, p1, v0, p3, p2}, Lcom/auraudio/music/helpers/lastfm/Caller;->call(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/auraudio/music/helpers/lastfm/Session;)Lcom/auraudio/music/helpers/lastfm/Result;

    move-result-object p1

    return-object p1
.end method

.method public varargs call(Ljava/lang/String;Lcom/auraudio/music/helpers/lastfm/Session;[Ljava/lang/String;)Lcom/auraudio/music/helpers/lastfm/Result;
    .locals 1

    .line 3
    invoke-virtual {p2}, Lcom/auraudio/music/helpers/lastfm/Session;->getApiKey()Ljava/lang/String;

    move-result-object v0

    invoke-static {p3}, Lcom/auraudio/music/tools/StringUtilities;->map([Ljava/lang/String;)Ljava/util/Map;

    move-result-object p3

    invoke-direct {p0, p1, v0, p3, p2}, Lcom/auraudio/music/helpers/lastfm/Caller;->call(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/auraudio/music/helpers/lastfm/Session;)Lcom/auraudio/music/helpers/lastfm/Result;

    move-result-object p1

    return-object p1
.end method

.method public call(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)Lcom/auraudio/music/helpers/lastfm/Result;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)",
            "Lcom/auraudio/music/helpers/lastfm/Result;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/RuntimeException;
        }
    .end annotation

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, p3, v0}, Lcom/auraudio/music/helpers/lastfm/Caller;->call(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/auraudio/music/helpers/lastfm/Session;)Lcom/auraudio/music/helpers/lastfm/Result;

    move-result-object p1

    return-object p1
.end method

.method public varargs call(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)Lcom/auraudio/music/helpers/lastfm/Result;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/RuntimeException;
        }
    .end annotation

    .line 1
    invoke-static {p3}, Lcom/auraudio/music/tools/StringUtilities;->map([Ljava/lang/String;)Ljava/util/Map;

    move-result-object p3

    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/helpers/lastfm/Caller;->call(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)Lcom/auraudio/music/helpers/lastfm/Result;

    move-result-object p1

    return-object p1
.end method

.method public openConnection(Ljava/lang/String;)Ljava/net/HttpURLConnection;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/net/URL;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    check-cast p1, Ljava/net/HttpURLConnection;

    .line 11
    .line 12
    const-string v0, "User-Agent"

    .line 13
    .line 14
    const-string v1, "Apollo"

    .line 15
    .line 16
    invoke-virtual {p1, v0, v1}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    const/4 v0, 0x1

    .line 20
    invoke-virtual {p1, v0}, Ljava/net/URLConnection;->setUseCaches(Z)V

    .line 21
    .line 22
    .line 23
    return-object p1
.end method
