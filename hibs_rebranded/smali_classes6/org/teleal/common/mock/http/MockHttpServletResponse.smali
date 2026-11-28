.class public Lorg/teleal/common/mock/http/MockHttpServletResponse;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljavax/servlet/http/HttpServletResponse;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lorg/teleal/common/mock/http/MockHttpServletResponse$ResponsePrintWriter;,
        Lorg/teleal/common/mock/http/MockHttpServletResponse$ResponseServletOutputStream;
    }
.end annotation


# static fields
.field private static final CHARSET_PREFIX:Ljava/lang/String; = "charset="

.field public static final DEFAULT_SERVER_PORT:I = 0x50


# instance fields
.field private bufferSize:I

.field private characterEncoding:Ljava/lang/String;

.field private committed:Z

.field private final content:Ljava/io/ByteArrayOutputStream;

.field private contentLength:I

.field private contentType:Ljava/lang/String;

.field private final cookies:Ljava/util/List;

.field private forwardedUrl:Ljava/lang/String;

.field private final headers:Ljava/util/Map;

.field private includedUrl:Ljava/lang/String;

.field private locale:Ljava/util/Locale;

.field private final outputStream:Ljavax/servlet/ServletOutputStream;

.field private outputStreamAccessAllowed:Z

.field private redirectedUrl:Ljava/lang/String;

.field private status:I

.field private statusMessage:Ljava/lang/String;

.field private writer:Ljava/io/PrintWriter;

.field private writerAccessAllowed:Z


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lorg/teleal/common/mock/http/MockHttpServletResponse;->outputStreamAccessAllowed:Z

    .line 6
    .line 7
    iput-boolean v0, p0, Lorg/teleal/common/mock/http/MockHttpServletResponse;->writerAccessAllowed:Z

    .line 8
    .line 9
    const-string v0, "ISO-8859-1"

    .line 10
    .line 11
    iput-object v0, p0, Lorg/teleal/common/mock/http/MockHttpServletResponse;->characterEncoding:Ljava/lang/String;

    .line 12
    .line 13
    new-instance v0, Ljava/io/ByteArrayOutputStream;

    .line 14
    .line 15
    invoke-direct {v0}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, Lorg/teleal/common/mock/http/MockHttpServletResponse;->content:Ljava/io/ByteArrayOutputStream;

    .line 19
    .line 20
    new-instance v1, Lorg/teleal/common/mock/http/MockHttpServletResponse$ResponseServletOutputStream;

    .line 21
    .line 22
    invoke-direct {v1, p0, v0}, Lorg/teleal/common/mock/http/MockHttpServletResponse$ResponseServletOutputStream;-><init>(Lorg/teleal/common/mock/http/MockHttpServletResponse;Ljava/io/OutputStream;)V

    .line 23
    .line 24
    .line 25
    iput-object v1, p0, Lorg/teleal/common/mock/http/MockHttpServletResponse;->outputStream:Ljavax/servlet/ServletOutputStream;

    .line 26
    .line 27
    const/4 v0, 0x0

    .line 28
    iput v0, p0, Lorg/teleal/common/mock/http/MockHttpServletResponse;->contentLength:I

    .line 29
    .line 30
    const/16 v0, 0x1000

    .line 31
    .line 32
    iput v0, p0, Lorg/teleal/common/mock/http/MockHttpServletResponse;->bufferSize:I

    .line 33
    .line 34
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    iput-object v0, p0, Lorg/teleal/common/mock/http/MockHttpServletResponse;->locale:Ljava/util/Locale;

    .line 39
    .line 40
    new-instance v0, Ljava/util/ArrayList;

    .line 41
    .line 42
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 43
    .line 44
    .line 45
    iput-object v0, p0, Lorg/teleal/common/mock/http/MockHttpServletResponse;->cookies:Ljava/util/List;

    .line 46
    .line 47
    new-instance v0, Ljava/util/HashMap;

    .line 48
    .line 49
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 50
    .line 51
    .line 52
    iput-object v0, p0, Lorg/teleal/common/mock/http/MockHttpServletResponse;->headers:Ljava/util/Map;

    .line 53
    .line 54
    const/16 v0, 0xc8

    .line 55
    .line 56
    iput v0, p0, Lorg/teleal/common/mock/http/MockHttpServletResponse;->status:I

    .line 57
    .line 58
    return-void
.end method

.method public static synthetic access$000(Lorg/teleal/common/mock/http/MockHttpServletResponse;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lorg/teleal/common/mock/http/MockHttpServletResponse;->setCommittedIfBufferSizeExceeded()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private addHeaderValue(Ljava/lang/String;Ljava/lang/Object;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lorg/teleal/common/mock/http/MockHttpServletResponse;->doAddHeaderValue(Ljava/lang/String;Ljava/lang/Object;Z)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method private doAddHeaderValue(Ljava/lang/String;Ljava/lang/Object;Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lorg/teleal/common/mock/http/MockHttpServletResponse;->headers:Ljava/util/Map;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lorg/teleal/common/mock/http/HeaderValueHolder;->getByName(Ljava/util/Map;Ljava/lang/String;)Lorg/teleal/common/mock/http/HeaderValueHolder;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    new-instance v0, Lorg/teleal/common/mock/http/HeaderValueHolder;

    .line 10
    .line 11
    invoke-direct {v0}, Lorg/teleal/common/mock/http/HeaderValueHolder;-><init>()V

    .line 12
    .line 13
    .line 14
    iget-object v1, p0, Lorg/teleal/common/mock/http/MockHttpServletResponse;->headers:Ljava/util/Map;

    .line 15
    .line 16
    invoke-interface {v1, p1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    :cond_0
    if-eqz p3, :cond_1

    .line 20
    .line 21
    invoke-virtual {v0, p2}, Lorg/teleal/common/mock/http/HeaderValueHolder;->setValue(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    invoke-virtual {v0, p2}, Lorg/teleal/common/mock/http/HeaderValueHolder;->addValue(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    :goto_0
    return-void
.end method

.method private setCommittedIfBufferSizeExceeded()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lorg/teleal/common/mock/http/MockHttpServletResponse;->getBufferSize()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-lez v0, :cond_0

    .line 6
    .line 7
    iget-object v1, p0, Lorg/teleal/common/mock/http/MockHttpServletResponse;->content:Ljava/io/ByteArrayOutputStream;

    .line 8
    .line 9
    invoke-virtual {v1}, Ljava/io/ByteArrayOutputStream;->size()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-le v1, v0, :cond_0

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    invoke-virtual {p0, v0}, Lorg/teleal/common/mock/http/MockHttpServletResponse;->setCommitted(Z)V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method private setHeaderValue(Ljava/lang/String;Ljava/lang/Object;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lorg/teleal/common/mock/http/MockHttpServletResponse;->doAddHeaderValue(Ljava/lang/String;Ljava/lang/Object;Z)V

    .line 3
    .line 4
    .line 5
    return-void
.end method


# virtual methods
.method public addCookie(Ljavax/servlet/http/Cookie;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/teleal/common/mock/http/MockHttpServletResponse;->cookies:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public addDateHeader(Ljava/lang/String;J)V
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/Long;

    .line 2
    .line 3
    invoke-direct {v0, p2, p3}, Ljava/lang/Long;-><init>(J)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1, v0}, Lorg/teleal/common/mock/http/MockHttpServletResponse;->addHeaderValue(Ljava/lang/String;Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public addHeader(Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lorg/teleal/common/mock/http/MockHttpServletResponse;->addHeaderValue(Ljava/lang/String;Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public addIntHeader(Ljava/lang/String;I)V
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/Integer;

    .line 2
    .line 3
    invoke-direct {v0, p2}, Ljava/lang/Integer;-><init>(I)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1, v0}, Lorg/teleal/common/mock/http/MockHttpServletResponse;->addHeaderValue(Ljava/lang/String;Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public containsHeader(Ljava/lang/String;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/teleal/common/mock/http/MockHttpServletResponse;->headers:Ljava/util/Map;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lorg/teleal/common/mock/http/HeaderValueHolder;->getByName(Ljava/util/Map;Ljava/lang/String;)Lorg/teleal/common/mock/http/HeaderValueHolder;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 p1, 0x0

    .line 12
    :goto_0
    return p1
.end method

.method public encodeRedirectURL(Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lorg/teleal/common/mock/http/MockHttpServletResponse;->encodeURL(Ljava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public encodeRedirectUrl(Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lorg/teleal/common/mock/http/MockHttpServletResponse;->encodeRedirectURL(Ljava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public encodeURL(Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    return-object p1
.end method

.method public encodeUrl(Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lorg/teleal/common/mock/http/MockHttpServletResponse;->encodeURL(Ljava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public flushBuffer()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, Lorg/teleal/common/mock/http/MockHttpServletResponse;->setCommitted(Z)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public getBufferSize()I
    .locals 1

    .line 1
    iget v0, p0, Lorg/teleal/common/mock/http/MockHttpServletResponse;->bufferSize:I

    .line 2
    .line 3
    return v0
.end method

.method public getCharacterEncoding()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/teleal/common/mock/http/MockHttpServletResponse;->characterEncoding:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getContentAsByteArray()[B
    .locals 1

    .line 1
    invoke-virtual {p0}, Lorg/teleal/common/mock/http/MockHttpServletResponse;->flushBuffer()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lorg/teleal/common/mock/http/MockHttpServletResponse;->content:Ljava/io/ByteArrayOutputStream;

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public getContentAsString()Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lorg/teleal/common/mock/http/MockHttpServletResponse;->flushBuffer()V

    .line 2
    .line 3
    .line 4
    :try_start_0
    iget-object v0, p0, Lorg/teleal/common/mock/http/MockHttpServletResponse;->characterEncoding:Ljava/lang/String;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iget-object v1, p0, Lorg/teleal/common/mock/http/MockHttpServletResponse;->content:Ljava/io/ByteArrayOutputStream;

    .line 9
    .line 10
    invoke-virtual {v1, v0}, Ljava/io/ByteArrayOutputStream;->toString(Ljava/lang/String;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    goto :goto_0

    .line 15
    :catch_0
    move-exception v0

    .line 16
    goto :goto_1

    .line 17
    :cond_0
    iget-object v0, p0, Lorg/teleal/common/mock/http/MockHttpServletResponse;->content:Ljava/io/ByteArrayOutputStream;

    .line 18
    .line 19
    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->toString()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0
    :try_end_0
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_0 .. :try_end_0} :catch_0

    .line 23
    :goto_0
    return-object v0

    .line 24
    :goto_1
    new-instance v1, Ljava/lang/RuntimeException;

    .line 25
    .line 26
    invoke-direct {v1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 27
    .line 28
    .line 29
    throw v1
.end method

.method public getContentLength()I
    .locals 1

    .line 1
    iget v0, p0, Lorg/teleal/common/mock/http/MockHttpServletResponse;->contentLength:I

    .line 2
    .line 3
    return v0
.end method

.method public getContentType()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/teleal/common/mock/http/MockHttpServletResponse;->contentType:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getCookie(Ljava/lang/String;)Ljavax/servlet/http/Cookie;
    .locals 3

    .line 1
    iget-object v0, p0, Lorg/teleal/common/mock/http/MockHttpServletResponse;->cookies:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Ljavax/servlet/http/Cookie;

    .line 18
    .line 19
    invoke-virtual {v1}, Ljavax/servlet/http/Cookie;->getName()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-eqz v2, :cond_0

    .line 28
    .line 29
    return-object v1

    .line 30
    :cond_1
    const/4 p1, 0x0

    .line 31
    return-object p1
.end method

.method public getCookies()[Ljavax/servlet/http/Cookie;
    .locals 2

    .line 1
    iget-object v0, p0, Lorg/teleal/common/mock/http/MockHttpServletResponse;->cookies:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    new-array v1, v1, [Ljavax/servlet/http/Cookie;

    .line 8
    .line 9
    invoke-interface {v0, v1}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, [Ljavax/servlet/http/Cookie;

    .line 14
    .line 15
    return-object v0
.end method

.method public getForwardedUrl()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/teleal/common/mock/http/MockHttpServletResponse;->forwardedUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getHeader(Ljava/lang/String;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/teleal/common/mock/http/MockHttpServletResponse;->headers:Ljava/util/Map;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lorg/teleal/common/mock/http/HeaderValueHolder;->getByName(Ljava/util/Map;Ljava/lang/String;)Lorg/teleal/common/mock/http/HeaderValueHolder;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1}, Lorg/teleal/common/mock/http/HeaderValueHolder;->getValue()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 p1, 0x0

    .line 15
    :goto_0
    return-object p1
.end method

.method public getHeaderNames()Ljava/util/Set;
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/teleal/common/mock/http/MockHttpServletResponse;->headers:Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getHeaders(Ljava/lang/String;)Ljava/util/List;
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/teleal/common/mock/http/MockHttpServletResponse;->headers:Ljava/util/Map;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lorg/teleal/common/mock/http/HeaderValueHolder;->getByName(Ljava/util/Map;Ljava/lang/String;)Lorg/teleal/common/mock/http/HeaderValueHolder;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1}, Lorg/teleal/common/mock/http/HeaderValueHolder;->getValues()Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    sget-object p1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 15
    .line 16
    :goto_0
    return-object p1
.end method

.method public getIncludedUrl()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/teleal/common/mock/http/MockHttpServletResponse;->includedUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getLocale()Ljava/util/Locale;
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/teleal/common/mock/http/MockHttpServletResponse;->locale:Ljava/util/Locale;

    .line 2
    .line 3
    return-object v0
.end method

.method public getOutputStream()Ljavax/servlet/ServletOutputStream;
    .locals 2

    .line 1
    iget-boolean v0, p0, Lorg/teleal/common/mock/http/MockHttpServletResponse;->outputStreamAccessAllowed:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lorg/teleal/common/mock/http/MockHttpServletResponse;->outputStream:Ljavax/servlet/ServletOutputStream;

    .line 6
    .line 7
    return-object v0

    .line 8
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 9
    .line 10
    const-string v1, "OutputStream access not allowed"

    .line 11
    .line 12
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw v0
.end method

.method public getRedirectedUrl()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/teleal/common/mock/http/MockHttpServletResponse;->redirectedUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getStatus()I
    .locals 1

    .line 1
    iget v0, p0, Lorg/teleal/common/mock/http/MockHttpServletResponse;->status:I

    .line 2
    .line 3
    return v0
.end method

.method public getStatusMessage()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/teleal/common/mock/http/MockHttpServletResponse;->statusMessage:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getWriter()Ljava/io/PrintWriter;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/UnsupportedEncodingException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lorg/teleal/common/mock/http/MockHttpServletResponse;->writerAccessAllowed:Z

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    iget-object v0, p0, Lorg/teleal/common/mock/http/MockHttpServletResponse;->writer:Ljava/io/PrintWriter;

    .line 6
    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, Lorg/teleal/common/mock/http/MockHttpServletResponse;->characterEncoding:Ljava/lang/String;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    new-instance v0, Ljava/io/OutputStreamWriter;

    .line 14
    .line 15
    iget-object v1, p0, Lorg/teleal/common/mock/http/MockHttpServletResponse;->content:Ljava/io/ByteArrayOutputStream;

    .line 16
    .line 17
    iget-object v2, p0, Lorg/teleal/common/mock/http/MockHttpServletResponse;->characterEncoding:Ljava/lang/String;

    .line 18
    .line 19
    invoke-direct {v0, v1, v2}, Ljava/io/OutputStreamWriter;-><init>(Ljava/io/OutputStream;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    new-instance v0, Ljava/io/OutputStreamWriter;

    .line 24
    .line 25
    iget-object v1, p0, Lorg/teleal/common/mock/http/MockHttpServletResponse;->content:Ljava/io/ByteArrayOutputStream;

    .line 26
    .line 27
    invoke-direct {v0, v1}, Ljava/io/OutputStreamWriter;-><init>(Ljava/io/OutputStream;)V

    .line 28
    .line 29
    .line 30
    :goto_0
    new-instance v1, Lorg/teleal/common/mock/http/MockHttpServletResponse$ResponsePrintWriter;

    .line 31
    .line 32
    invoke-direct {v1, p0, v0}, Lorg/teleal/common/mock/http/MockHttpServletResponse$ResponsePrintWriter;-><init>(Lorg/teleal/common/mock/http/MockHttpServletResponse;Ljava/io/Writer;)V

    .line 33
    .line 34
    .line 35
    iput-object v1, p0, Lorg/teleal/common/mock/http/MockHttpServletResponse;->writer:Ljava/io/PrintWriter;

    .line 36
    .line 37
    :cond_1
    iget-object v0, p0, Lorg/teleal/common/mock/http/MockHttpServletResponse;->writer:Ljava/io/PrintWriter;

    .line 38
    .line 39
    return-object v0

    .line 40
    :cond_2
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 41
    .line 42
    const-string v1, "Writer access not allowed"

    .line 43
    .line 44
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw v0
.end method

.method public isCommitted()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lorg/teleal/common/mock/http/MockHttpServletResponse;->committed:Z

    .line 2
    .line 3
    return v0
.end method

.method public isOutputStreamAccessAllowed()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lorg/teleal/common/mock/http/MockHttpServletResponse;->outputStreamAccessAllowed:Z

    .line 2
    .line 3
    return v0
.end method

.method public isWriterAccessAllowed()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lorg/teleal/common/mock/http/MockHttpServletResponse;->writerAccessAllowed:Z

    .line 2
    .line 3
    return v0
.end method

.method public reset()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lorg/teleal/common/mock/http/MockHttpServletResponse;->resetBuffer()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lorg/teleal/common/mock/http/MockHttpServletResponse;->characterEncoding:Ljava/lang/String;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    iput v1, p0, Lorg/teleal/common/mock/http/MockHttpServletResponse;->contentLength:I

    .line 9
    .line 10
    iput-object v0, p0, Lorg/teleal/common/mock/http/MockHttpServletResponse;->contentType:Ljava/lang/String;

    .line 11
    .line 12
    iput-object v0, p0, Lorg/teleal/common/mock/http/MockHttpServletResponse;->locale:Ljava/util/Locale;

    .line 13
    .line 14
    iget-object v1, p0, Lorg/teleal/common/mock/http/MockHttpServletResponse;->cookies:Ljava/util/List;

    .line 15
    .line 16
    invoke-interface {v1}, Ljava/util/List;->clear()V

    .line 17
    .line 18
    .line 19
    iget-object v1, p0, Lorg/teleal/common/mock/http/MockHttpServletResponse;->headers:Ljava/util/Map;

    .line 20
    .line 21
    invoke-interface {v1}, Ljava/util/Map;->clear()V

    .line 22
    .line 23
    .line 24
    const/16 v1, 0xc8

    .line 25
    .line 26
    iput v1, p0, Lorg/teleal/common/mock/http/MockHttpServletResponse;->status:I

    .line 27
    .line 28
    iput-object v0, p0, Lorg/teleal/common/mock/http/MockHttpServletResponse;->statusMessage:Ljava/lang/String;

    .line 29
    .line 30
    return-void
.end method

.method public resetBuffer()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lorg/teleal/common/mock/http/MockHttpServletResponse;->isCommitted()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lorg/teleal/common/mock/http/MockHttpServletResponse;->content:Ljava/io/ByteArrayOutputStream;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->reset()V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 14
    .line 15
    const-string v1, "Cannot reset buffer - response is already committed"

    .line 16
    .line 17
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    throw v0
.end method

.method public sendError(I)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 6
    invoke-virtual {p0}, Lorg/teleal/common/mock/http/MockHttpServletResponse;->isCommitted()Z

    move-result v0

    if-nez v0, :cond_0

    .line 7
    iput p1, p0, Lorg/teleal/common/mock/http/MockHttpServletResponse;->status:I

    const/4 p1, 0x1

    .line 8
    invoke-virtual {p0, p1}, Lorg/teleal/common/mock/http/MockHttpServletResponse;->setCommitted(Z)V

    return-void

    .line 9
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Cannot set error status - response is already committed"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public sendError(ILjava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lorg/teleal/common/mock/http/MockHttpServletResponse;->isCommitted()Z

    move-result v0

    if-nez v0, :cond_0

    .line 2
    iput p1, p0, Lorg/teleal/common/mock/http/MockHttpServletResponse;->status:I

    .line 3
    iput-object p2, p0, Lorg/teleal/common/mock/http/MockHttpServletResponse;->statusMessage:Ljava/lang/String;

    const/4 p1, 0x1

    .line 4
    invoke-virtual {p0, p1}, Lorg/teleal/common/mock/http/MockHttpServletResponse;->setCommitted(Z)V

    return-void

    .line 5
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "Cannot set error status - response is already committed"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public sendRedirect(Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lorg/teleal/common/mock/http/MockHttpServletResponse;->isCommitted()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iput-object p1, p0, Lorg/teleal/common/mock/http/MockHttpServletResponse;->redirectedUrl:Ljava/lang/String;

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    invoke-virtual {p0, p1}, Lorg/teleal/common/mock/http/MockHttpServletResponse;->setCommitted(Z)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 15
    .line 16
    const-string v0, "Cannot send redirect - response is already committed"

    .line 17
    .line 18
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p1
.end method

.method public setBufferSize(I)V
    .locals 0

    .line 1
    iput p1, p0, Lorg/teleal/common/mock/http/MockHttpServletResponse;->bufferSize:I

    .line 2
    .line 3
    return-void
.end method

.method public setCharacterEncoding(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/teleal/common/mock/http/MockHttpServletResponse;->characterEncoding:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setCommitted(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lorg/teleal/common/mock/http/MockHttpServletResponse;->committed:Z

    .line 2
    .line 3
    return-void
.end method

.method public setContentLength(I)V
    .locals 0

    .line 1
    iput p1, p0, Lorg/teleal/common/mock/http/MockHttpServletResponse;->contentLength:I

    .line 2
    .line 3
    return-void
.end method

.method public setContentType(Ljava/lang/String;)V
    .locals 2

    .line 1
    iput-object p1, p0, Lorg/teleal/common/mock/http/MockHttpServletResponse;->contentType:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "charset="

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const/4 v1, -0x1

    .line 16
    if-eq v0, v1, :cond_0

    .line 17
    .line 18
    add-int/lit8 v0, v0, 0x8

    .line 19
    .line 20
    invoke-virtual {p1, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {p0, p1}, Lorg/teleal/common/mock/http/MockHttpServletResponse;->setCharacterEncoding(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    :cond_0
    return-void
.end method

.method public setDateHeader(Ljava/lang/String;J)V
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/Long;

    .line 2
    .line 3
    invoke-direct {v0, p2, p3}, Ljava/lang/Long;-><init>(J)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1, v0}, Lorg/teleal/common/mock/http/MockHttpServletResponse;->setHeaderValue(Ljava/lang/String;Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public setForwardedUrl(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/teleal/common/mock/http/MockHttpServletResponse;->forwardedUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setHeader(Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lorg/teleal/common/mock/http/MockHttpServletResponse;->setHeaderValue(Ljava/lang/String;Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public setIncludedUrl(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/teleal/common/mock/http/MockHttpServletResponse;->includedUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setIntHeader(Ljava/lang/String;I)V
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/Integer;

    .line 2
    .line 3
    invoke-direct {v0, p2}, Ljava/lang/Integer;-><init>(I)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1, v0}, Lorg/teleal/common/mock/http/MockHttpServletResponse;->setHeaderValue(Ljava/lang/String;Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public setLocale(Ljava/util/Locale;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/teleal/common/mock/http/MockHttpServletResponse;->locale:Ljava/util/Locale;

    .line 2
    .line 3
    return-void
.end method

.method public setOutputStreamAccessAllowed(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lorg/teleal/common/mock/http/MockHttpServletResponse;->outputStreamAccessAllowed:Z

    .line 2
    .line 3
    return-void
.end method

.method public setStatus(I)V
    .locals 0

    .line 1
    iput p1, p0, Lorg/teleal/common/mock/http/MockHttpServletResponse;->status:I

    return-void
.end method

.method public setStatus(ILjava/lang/String;)V
    .locals 0

    .line 2
    iput p1, p0, Lorg/teleal/common/mock/http/MockHttpServletResponse;->status:I

    .line 3
    iput-object p2, p0, Lorg/teleal/common/mock/http/MockHttpServletResponse;->statusMessage:Ljava/lang/String;

    return-void
.end method

.method public setWriterAccessAllowed(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lorg/teleal/common/mock/http/MockHttpServletResponse;->writerAccessAllowed:Z

    .line 2
    .line 3
    return-void
.end method
