.class public final Lcom/sun/jersey/core/spi/factory/ResponseBuilderImpl;
.super Ljavax/ws/rs/core/Response$ResponseBuilder;
.source "SourceFile"


# instance fields
.field private entity:Ljava/lang/Object;

.field private entityType:Ljava/lang/reflect/Type;

.field private headers:Lcom/sun/jersey/core/header/OutBoundHeaders;

.field private statusType:Ljavax/ws/rs/core/Response$StatusType;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljavax/ws/rs/core/Response$ResponseBuilder;-><init>()V

    .line 2
    sget-object v0, Ljavax/ws/rs/core/Response$Status;->NO_CONTENT:Ljavax/ws/rs/core/Response$Status;

    iput-object v0, p0, Lcom/sun/jersey/core/spi/factory/ResponseBuilderImpl;->statusType:Ljavax/ws/rs/core/Response$StatusType;

    return-void
.end method

.method private constructor <init>(Lcom/sun/jersey/core/spi/factory/ResponseBuilderImpl;)V
    .locals 2

    .line 3
    invoke-direct {p0}, Ljavax/ws/rs/core/Response$ResponseBuilder;-><init>()V

    .line 4
    sget-object v0, Ljavax/ws/rs/core/Response$Status;->NO_CONTENT:Ljavax/ws/rs/core/Response$Status;

    iput-object v0, p0, Lcom/sun/jersey/core/spi/factory/ResponseBuilderImpl;->statusType:Ljavax/ws/rs/core/Response$StatusType;

    .line 5
    iget-object v0, p1, Lcom/sun/jersey/core/spi/factory/ResponseBuilderImpl;->statusType:Ljavax/ws/rs/core/Response$StatusType;

    iput-object v0, p0, Lcom/sun/jersey/core/spi/factory/ResponseBuilderImpl;->statusType:Ljavax/ws/rs/core/Response$StatusType;

    .line 6
    iget-object v0, p1, Lcom/sun/jersey/core/spi/factory/ResponseBuilderImpl;->entity:Ljava/lang/Object;

    iput-object v0, p0, Lcom/sun/jersey/core/spi/factory/ResponseBuilderImpl;->entity:Ljava/lang/Object;

    .line 7
    iget-object v0, p1, Lcom/sun/jersey/core/spi/factory/ResponseBuilderImpl;->headers:Lcom/sun/jersey/core/header/OutBoundHeaders;

    if-eqz v0, :cond_0

    .line 8
    new-instance v0, Lcom/sun/jersey/core/header/OutBoundHeaders;

    iget-object v1, p1, Lcom/sun/jersey/core/spi/factory/ResponseBuilderImpl;->headers:Lcom/sun/jersey/core/header/OutBoundHeaders;

    invoke-direct {v0, v1}, Lcom/sun/jersey/core/header/OutBoundHeaders;-><init>(Lcom/sun/jersey/core/header/OutBoundHeaders;)V

    iput-object v0, p0, Lcom/sun/jersey/core/spi/factory/ResponseBuilderImpl;->headers:Lcom/sun/jersey/core/header/OutBoundHeaders;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lcom/sun/jersey/core/spi/factory/ResponseBuilderImpl;->headers:Lcom/sun/jersey/core/header/OutBoundHeaders;

    .line 10
    :goto_0
    iget-object p1, p1, Lcom/sun/jersey/core/spi/factory/ResponseBuilderImpl;->entityType:Ljava/lang/reflect/Type;

    iput-object p1, p0, Lcom/sun/jersey/core/spi/factory/ResponseBuilderImpl;->entityType:Ljava/lang/reflect/Type;

    return-void
.end method

.method private append(Ljava/lang/StringBuilder;ZLjava/lang/String;)V
    .locals 0

    .line 1
    if-eqz p2, :cond_1

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->length()I

    .line 4
    .line 5
    .line 6
    move-result p2

    .line 7
    if-lez p2, :cond_0

    .line 8
    .line 9
    const/16 p2, 0x2c

    .line 10
    .line 11
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    :cond_0
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    :cond_1
    return-void
.end method

.method private getHeaders()Lcom/sun/jersey/core/header/OutBoundHeaders;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/spi/factory/ResponseBuilderImpl;->headers:Lcom/sun/jersey/core/header/OutBoundHeaders;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/sun/jersey/core/header/OutBoundHeaders;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/sun/jersey/core/header/OutBoundHeaders;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/sun/jersey/core/spi/factory/ResponseBuilderImpl;->headers:Lcom/sun/jersey/core/header/OutBoundHeaders;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/sun/jersey/core/spi/factory/ResponseBuilderImpl;->headers:Lcom/sun/jersey/core/header/OutBoundHeaders;

    .line 13
    .line 14
    return-object v0
.end method

.method private reset()V
    .locals 1

    .line 1
    sget-object v0, Ljavax/ws/rs/core/Response$Status;->NO_CONTENT:Ljavax/ws/rs/core/Response$Status;

    .line 2
    .line 3
    iput-object v0, p0, Lcom/sun/jersey/core/spi/factory/ResponseBuilderImpl;->statusType:Ljavax/ws/rs/core/Response$StatusType;

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    iput-object v0, p0, Lcom/sun/jersey/core/spi/factory/ResponseBuilderImpl;->headers:Lcom/sun/jersey/core/header/OutBoundHeaders;

    .line 7
    .line 8
    iput-object v0, p0, Lcom/sun/jersey/core/spi/factory/ResponseBuilderImpl;->entity:Ljava/lang/Object;

    .line 9
    .line 10
    iput-object v0, p0, Lcom/sun/jersey/core/spi/factory/ResponseBuilderImpl;->entityType:Ljava/lang/reflect/Type;

    .line 11
    .line 12
    return-void
.end method

.method private vary(Ljava/lang/String;Ljava/lang/String;)Z
    .locals 0

    if-eqz p1, :cond_0

    .line 3
    invoke-virtual {p1, p2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result p1

    if-nez p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method private vary(Ljava/util/Locale;Ljava/util/Locale;)Z
    .locals 0

    if-eqz p1, :cond_0

    .line 2
    invoke-virtual {p1, p2}, Ljava/util/Locale;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method private vary(Ljavax/ws/rs/core/MediaType;Ljavax/ws/rs/core/MediaType;)Z
    .locals 0

    if-eqz p1, :cond_0

    .line 1
    invoke-virtual {p1, p2}, Ljavax/ws/rs/core/MediaType;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method


# virtual methods
.method public build()Ljavax/ws/rs/core/Response;
    .locals 5

    .line 1
    new-instance v0, Lcom/sun/jersey/core/spi/factory/ResponseImpl;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/sun/jersey/core/spi/factory/ResponseBuilderImpl;->statusType:Ljavax/ws/rs/core/Response$StatusType;

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/sun/jersey/core/spi/factory/ResponseBuilderImpl;->getHeaders()Lcom/sun/jersey/core/header/OutBoundHeaders;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    iget-object v3, p0, Lcom/sun/jersey/core/spi/factory/ResponseBuilderImpl;->entity:Ljava/lang/Object;

    .line 10
    .line 11
    iget-object v4, p0, Lcom/sun/jersey/core/spi/factory/ResponseBuilderImpl;->entityType:Ljava/lang/reflect/Type;

    .line 12
    .line 13
    invoke-direct {v0, v1, v2, v3, v4}, Lcom/sun/jersey/core/spi/factory/ResponseImpl;-><init>(Ljavax/ws/rs/core/Response$StatusType;Lcom/sun/jersey/core/header/OutBoundHeaders;Ljava/lang/Object;Ljava/lang/reflect/Type;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Lcom/sun/jersey/core/spi/factory/ResponseBuilderImpl;->reset()V

    .line 17
    .line 18
    .line 19
    return-object v0
.end method

.method public cacheControl(Ljavax/ws/rs/core/CacheControl;)Ljavax/ws/rs/core/Response$ResponseBuilder;
    .locals 1

    .line 1
    const-string v0, "Cache-Control"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, Lcom/sun/jersey/core/spi/factory/ResponseBuilderImpl;->headerSingle(Ljava/lang/String;Ljava/lang/Object;)Ljavax/ws/rs/core/Response$ResponseBuilder;

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public bridge synthetic clone()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/CloneNotSupportedException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/sun/jersey/core/spi/factory/ResponseBuilderImpl;->clone()Ljavax/ws/rs/core/Response$ResponseBuilder;

    move-result-object v0

    return-object v0
.end method

.method public clone()Ljavax/ws/rs/core/Response$ResponseBuilder;
    .locals 1

    .line 2
    new-instance v0, Lcom/sun/jersey/core/spi/factory/ResponseBuilderImpl;

    invoke-direct {v0, p0}, Lcom/sun/jersey/core/spi/factory/ResponseBuilderImpl;-><init>(Lcom/sun/jersey/core/spi/factory/ResponseBuilderImpl;)V

    return-object v0
.end method

.method public contentLocation(Ljava/net/URI;)Ljavax/ws/rs/core/Response$ResponseBuilder;
    .locals 1

    .line 1
    const-string v0, "Content-Location"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, Lcom/sun/jersey/core/spi/factory/ResponseBuilderImpl;->headerSingle(Ljava/lang/String;Ljava/lang/Object;)Ljavax/ws/rs/core/Response$ResponseBuilder;

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public varargs cookie([Ljavax/ws/rs/core/NewCookie;)Ljavax/ws/rs/core/Response$ResponseBuilder;
    .locals 4

    .line 1
    const-string v0, "Set-Cookie"

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    array-length v1, p1

    .line 6
    const/4 v2, 0x0

    .line 7
    :goto_0
    if-ge v2, v1, :cond_1

    .line 8
    .line 9
    aget-object v3, p1, v2

    .line 10
    .line 11
    invoke-virtual {p0, v0, v3}, Lcom/sun/jersey/core/spi/factory/ResponseBuilderImpl;->header(Ljava/lang/String;Ljava/lang/Object;)Ljavax/ws/rs/core/Response$ResponseBuilder;

    .line 12
    .line 13
    .line 14
    add-int/lit8 v2, v2, 0x1

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 p1, 0x0

    .line 18
    invoke-virtual {p0, v0, p1}, Lcom/sun/jersey/core/spi/factory/ResponseBuilderImpl;->header(Ljava/lang/String;Ljava/lang/Object;)Ljavax/ws/rs/core/Response$ResponseBuilder;

    .line 19
    .line 20
    .line 21
    :cond_1
    return-object p0
.end method

.method public encoding(Ljava/lang/String;)Ljavax/ws/rs/core/Response$ResponseBuilder;
    .locals 1

    .line 1
    const-string v0, "Content-Encoding"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, Lcom/sun/jersey/core/spi/factory/ResponseBuilderImpl;->headerSingle(Ljava/lang/String;Ljava/lang/Object;)Ljavax/ws/rs/core/Response$ResponseBuilder;

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public entity(Ljava/lang/Object;)Ljavax/ws/rs/core/Response$ResponseBuilder;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/sun/jersey/core/spi/factory/ResponseBuilderImpl;->entity:Ljava/lang/Object;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    :goto_0
    iput-object p1, p0, Lcom/sun/jersey/core/spi/factory/ResponseBuilderImpl;->entityType:Ljava/lang/reflect/Type;

    .line 12
    .line 13
    return-object p0
.end method

.method public entityWithType(Ljava/lang/Object;Ljava/lang/reflect/Type;)Ljavax/ws/rs/core/Response$ResponseBuilder;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/sun/jersey/core/spi/factory/ResponseBuilderImpl;->entity:Ljava/lang/Object;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/sun/jersey/core/spi/factory/ResponseBuilderImpl;->entityType:Ljava/lang/reflect/Type;

    .line 4
    .line 5
    return-object p0
.end method

.method public expires(Ljava/util/Date;)Ljavax/ws/rs/core/Response$ResponseBuilder;
    .locals 1

    .line 1
    const-string v0, "Expires"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, Lcom/sun/jersey/core/spi/factory/ResponseBuilderImpl;->headerSingle(Ljava/lang/String;Ljava/lang/Object;)Ljavax/ws/rs/core/Response$ResponseBuilder;

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public header(Ljava/lang/String;Ljava/lang/Object;)Ljavax/ws/rs/core/Response$ResponseBuilder;
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, p1, p2, v0}, Lcom/sun/jersey/core/spi/factory/ResponseBuilderImpl;->header(Ljava/lang/String;Ljava/lang/Object;Z)Ljavax/ws/rs/core/Response$ResponseBuilder;

    move-result-object p1

    return-object p1
.end method

.method public header(Ljava/lang/String;Ljava/lang/Object;Z)Ljavax/ws/rs/core/Response$ResponseBuilder;
    .locals 0

    if-eqz p2, :cond_1

    if-eqz p3, :cond_0

    .line 2
    invoke-direct {p0}, Lcom/sun/jersey/core/spi/factory/ResponseBuilderImpl;->getHeaders()Lcom/sun/jersey/core/header/OutBoundHeaders;

    move-result-object p3

    invoke-virtual {p3, p1, p2}, Lcom/sun/jersey/core/util/StringKeyIgnoreCaseMultivaluedMap;->putSingle(Ljava/lang/String;Ljava/lang/Object;)V

    goto :goto_0

    .line 3
    :cond_0
    invoke-direct {p0}, Lcom/sun/jersey/core/spi/factory/ResponseBuilderImpl;->getHeaders()Lcom/sun/jersey/core/header/OutBoundHeaders;

    move-result-object p3

    invoke-virtual {p3, p1, p2}, Lcom/sun/jersey/core/util/StringKeyIgnoreCaseMultivaluedMap;->add(Ljava/lang/String;Ljava/lang/Object;)V

    goto :goto_0

    .line 4
    :cond_1
    invoke-direct {p0}, Lcom/sun/jersey/core/spi/factory/ResponseBuilderImpl;->getHeaders()Lcom/sun/jersey/core/header/OutBoundHeaders;

    move-result-object p2

    invoke-virtual {p2, p1}, Lcom/sun/jersey/core/util/KeyComparatorHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    :goto_0
    return-object p0
.end method

.method public headerSingle(Ljava/lang/String;Ljava/lang/Object;)Ljavax/ws/rs/core/Response$ResponseBuilder;
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, p1, p2, v0}, Lcom/sun/jersey/core/spi/factory/ResponseBuilderImpl;->header(Ljava/lang/String;Ljava/lang/Object;Z)Ljavax/ws/rs/core/Response$ResponseBuilder;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public language(Ljava/lang/String;)Ljavax/ws/rs/core/Response$ResponseBuilder;
    .locals 1

    .line 1
    const-string v0, "Content-Language"

    invoke-virtual {p0, v0, p1}, Lcom/sun/jersey/core/spi/factory/ResponseBuilderImpl;->headerSingle(Ljava/lang/String;Ljava/lang/Object;)Ljavax/ws/rs/core/Response$ResponseBuilder;

    return-object p0
.end method

.method public language(Ljava/util/Locale;)Ljavax/ws/rs/core/Response$ResponseBuilder;
    .locals 1

    .line 2
    const-string v0, "Content-Language"

    invoke-virtual {p0, v0, p1}, Lcom/sun/jersey/core/spi/factory/ResponseBuilderImpl;->headerSingle(Ljava/lang/String;Ljava/lang/Object;)Ljavax/ws/rs/core/Response$ResponseBuilder;

    return-object p0
.end method

.method public lastModified(Ljava/util/Date;)Ljavax/ws/rs/core/Response$ResponseBuilder;
    .locals 1

    .line 1
    const-string v0, "Last-Modified"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, Lcom/sun/jersey/core/spi/factory/ResponseBuilderImpl;->headerSingle(Ljava/lang/String;Ljava/lang/Object;)Ljavax/ws/rs/core/Response$ResponseBuilder;

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public location(Ljava/net/URI;)Ljavax/ws/rs/core/Response$ResponseBuilder;
    .locals 1

    .line 1
    const-string v0, "Location"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, Lcom/sun/jersey/core/spi/factory/ResponseBuilderImpl;->headerSingle(Ljava/lang/String;Ljava/lang/Object;)Ljavax/ws/rs/core/Response$ResponseBuilder;

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public status(I)Ljavax/ws/rs/core/Response$ResponseBuilder;
    .locals 0

    .line 3
    invoke-static {p1}, Lcom/sun/jersey/core/spi/factory/ResponseImpl;->toStatusType(I)Ljavax/ws/rs/core/Response$StatusType;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/sun/jersey/core/spi/factory/ResponseBuilderImpl;->status(Ljavax/ws/rs/core/Response$StatusType;)Ljavax/ws/rs/core/Response$ResponseBuilder;

    move-result-object p1

    return-object p1
.end method

.method public status(Ljavax/ws/rs/core/Response$StatusType;)Ljavax/ws/rs/core/Response$ResponseBuilder;
    .locals 0

    if-eqz p1, :cond_0

    .line 1
    iput-object p1, p0, Lcom/sun/jersey/core/spi/factory/ResponseBuilderImpl;->statusType:Ljavax/ws/rs/core/Response$StatusType;

    return-object p0

    .line 2
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-direct {p1}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw p1
.end method

.method public tag(Ljava/lang/String;)Ljavax/ws/rs/core/Response$ResponseBuilder;
    .locals 1

    if-nez p1, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    .line 2
    :cond_0
    new-instance v0, Ljavax/ws/rs/core/EntityTag;

    invoke-direct {v0, p1}, Ljavax/ws/rs/core/EntityTag;-><init>(Ljava/lang/String;)V

    move-object p1, v0

    :goto_0
    invoke-virtual {p0, p1}, Lcom/sun/jersey/core/spi/factory/ResponseBuilderImpl;->tag(Ljavax/ws/rs/core/EntityTag;)Ljavax/ws/rs/core/Response$ResponseBuilder;

    move-result-object p1

    return-object p1
.end method

.method public tag(Ljavax/ws/rs/core/EntityTag;)Ljavax/ws/rs/core/Response$ResponseBuilder;
    .locals 1

    .line 1
    const-string v0, "ETag"

    invoke-virtual {p0, v0, p1}, Lcom/sun/jersey/core/spi/factory/ResponseBuilderImpl;->headerSingle(Ljava/lang/String;Ljava/lang/Object;)Ljavax/ws/rs/core/Response$ResponseBuilder;

    return-object p0
.end method

.method public type(Ljava/lang/String;)Ljavax/ws/rs/core/Response$ResponseBuilder;
    .locals 0

    if-nez p1, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    .line 2
    :cond_0
    invoke-static {p1}, Ljavax/ws/rs/core/MediaType;->valueOf(Ljava/lang/String;)Ljavax/ws/rs/core/MediaType;

    move-result-object p1

    :goto_0
    invoke-virtual {p0, p1}, Lcom/sun/jersey/core/spi/factory/ResponseBuilderImpl;->type(Ljavax/ws/rs/core/MediaType;)Ljavax/ws/rs/core/Response$ResponseBuilder;

    move-result-object p1

    return-object p1
.end method

.method public type(Ljavax/ws/rs/core/MediaType;)Ljavax/ws/rs/core/Response$ResponseBuilder;
    .locals 1

    .line 1
    const-string v0, "Content-Type"

    invoke-virtual {p0, v0, p1}, Lcom/sun/jersey/core/spi/factory/ResponseBuilderImpl;->headerSingle(Ljava/lang/String;Ljava/lang/Object;)Ljavax/ws/rs/core/Response$ResponseBuilder;

    return-object p0
.end method

.method public variant(Ljavax/ws/rs/core/Variant;)Ljavax/ws/rs/core/Response$ResponseBuilder;
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-virtual {p0, p1}, Lcom/sun/jersey/core/spi/factory/ResponseBuilderImpl;->type(Ljavax/ws/rs/core/MediaType;)Ljavax/ws/rs/core/Response$ResponseBuilder;

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p1}, Lcom/sun/jersey/core/spi/factory/ResponseBuilderImpl;->language(Ljava/lang/String;)Ljavax/ws/rs/core/Response$ResponseBuilder;

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, p1}, Lcom/sun/jersey/core/spi/factory/ResponseBuilderImpl;->encoding(Ljava/lang/String;)Ljavax/ws/rs/core/Response$ResponseBuilder;

    .line 11
    .line 12
    .line 13
    return-object p0

    .line 14
    :cond_0
    invoke-virtual {p1}, Ljavax/ws/rs/core/Variant;->getMediaType()Ljavax/ws/rs/core/MediaType;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {p0, v0}, Lcom/sun/jersey/core/spi/factory/ResponseBuilderImpl;->type(Ljavax/ws/rs/core/MediaType;)Ljavax/ws/rs/core/Response$ResponseBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1}, Ljavax/ws/rs/core/Variant;->getLanguage()Ljava/util/Locale;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {p0, v0}, Lcom/sun/jersey/core/spi/factory/ResponseBuilderImpl;->language(Ljava/util/Locale;)Ljavax/ws/rs/core/Response$ResponseBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1}, Ljavax/ws/rs/core/Variant;->getEncoding()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {p0, p1}, Lcom/sun/jersey/core/spi/factory/ResponseBuilderImpl;->encoding(Ljava/lang/String;)Ljavax/ws/rs/core/Response$ResponseBuilder;

    .line 33
    .line 34
    .line 35
    return-object p0
.end method

.method public variants(Ljava/util/List;)Ljavax/ws/rs/core/Response$ResponseBuilder;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljavax/ws/rs/core/Variant;",
            ">;)",
            "Ljavax/ws/rs/core/Response$ResponseBuilder;"
        }
    .end annotation

    .line 1
    const-string v0, "Vary"

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-virtual {p0, v0, p1}, Lcom/sun/jersey/core/spi/factory/ResponseBuilderImpl;->header(Ljava/lang/String;Ljava/lang/Object;)Ljavax/ws/rs/core/Response$ResponseBuilder;

    .line 7
    .line 8
    .line 9
    return-object p0

    .line 10
    :cond_0
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_1

    .line 15
    .line 16
    return-object p0

    .line 17
    :cond_1
    const/4 v1, 0x0

    .line 18
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    check-cast v2, Ljavax/ws/rs/core/Variant;

    .line 23
    .line 24
    invoke-virtual {v2}, Ljavax/ws/rs/core/Variant;->getMediaType()Ljavax/ws/rs/core/MediaType;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    check-cast v3, Ljavax/ws/rs/core/Variant;

    .line 33
    .line 34
    invoke-virtual {v3}, Ljavax/ws/rs/core/Variant;->getLanguage()Ljava/util/Locale;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v4

    .line 42
    check-cast v4, Ljavax/ws/rs/core/Variant;

    .line 43
    .line 44
    invoke-virtual {v4}, Ljavax/ws/rs/core/Variant;->getEncoding()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v4

    .line 48
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    const/4 v5, 0x0

    .line 53
    const/4 v6, 0x0

    .line 54
    const/4 v7, 0x0

    .line 55
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 56
    .line 57
    .line 58
    move-result v8

    .line 59
    if-eqz v8, :cond_5

    .line 60
    .line 61
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v8

    .line 65
    check-cast v8, Ljavax/ws/rs/core/Variant;

    .line 66
    .line 67
    const/4 v9, 0x1

    .line 68
    if-nez v5, :cond_2

    .line 69
    .line 70
    invoke-virtual {v8}, Ljavax/ws/rs/core/Variant;->getMediaType()Ljavax/ws/rs/core/MediaType;

    .line 71
    .line 72
    .line 73
    move-result-object v10

    .line 74
    invoke-direct {p0, v10, v2}, Lcom/sun/jersey/core/spi/factory/ResponseBuilderImpl;->vary(Ljavax/ws/rs/core/MediaType;Ljavax/ws/rs/core/MediaType;)Z

    .line 75
    .line 76
    .line 77
    move-result v10

    .line 78
    if-eqz v10, :cond_2

    .line 79
    .line 80
    const/4 v10, 0x1

    .line 81
    goto :goto_1

    .line 82
    :cond_2
    const/4 v10, 0x0

    .line 83
    :goto_1
    or-int/2addr v5, v10

    .line 84
    if-nez v6, :cond_3

    .line 85
    .line 86
    invoke-virtual {v8}, Ljavax/ws/rs/core/Variant;->getLanguage()Ljava/util/Locale;

    .line 87
    .line 88
    .line 89
    move-result-object v10

    .line 90
    invoke-direct {p0, v10, v3}, Lcom/sun/jersey/core/spi/factory/ResponseBuilderImpl;->vary(Ljava/util/Locale;Ljava/util/Locale;)Z

    .line 91
    .line 92
    .line 93
    move-result v10

    .line 94
    if-eqz v10, :cond_3

    .line 95
    .line 96
    const/4 v10, 0x1

    .line 97
    goto :goto_2

    .line 98
    :cond_3
    const/4 v10, 0x0

    .line 99
    :goto_2
    or-int/2addr v6, v10

    .line 100
    if-nez v7, :cond_4

    .line 101
    .line 102
    invoke-virtual {v8}, Ljavax/ws/rs/core/Variant;->getEncoding()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v8

    .line 106
    invoke-direct {p0, v8, v4}, Lcom/sun/jersey/core/spi/factory/ResponseBuilderImpl;->vary(Ljava/lang/String;Ljava/lang/String;)Z

    .line 107
    .line 108
    .line 109
    move-result v8

    .line 110
    if-eqz v8, :cond_4

    .line 111
    .line 112
    goto :goto_3

    .line 113
    :cond_4
    const/4 v9, 0x0

    .line 114
    :goto_3
    or-int/2addr v7, v9

    .line 115
    goto :goto_0

    .line 116
    :cond_5
    new-instance p1, Ljava/lang/StringBuilder;

    .line 117
    .line 118
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 119
    .line 120
    .line 121
    const-string v1, "Accept"

    .line 122
    .line 123
    invoke-direct {p0, p1, v5, v1}, Lcom/sun/jersey/core/spi/factory/ResponseBuilderImpl;->append(Ljava/lang/StringBuilder;ZLjava/lang/String;)V

    .line 124
    .line 125
    .line 126
    const-string v1, "Accept-Language"

    .line 127
    .line 128
    invoke-direct {p0, p1, v6, v1}, Lcom/sun/jersey/core/spi/factory/ResponseBuilderImpl;->append(Ljava/lang/StringBuilder;ZLjava/lang/String;)V

    .line 129
    .line 130
    .line 131
    const-string v1, "Accept-Encoding"

    .line 132
    .line 133
    invoke-direct {p0, p1, v7, v1}, Lcom/sun/jersey/core/spi/factory/ResponseBuilderImpl;->append(Ljava/lang/StringBuilder;ZLjava/lang/String;)V

    .line 134
    .line 135
    .line 136
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->length()I

    .line 137
    .line 138
    .line 139
    move-result v1

    .line 140
    if-lez v1, :cond_6

    .line 141
    .line 142
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object p1

    .line 146
    invoke-virtual {p0, v0, p1}, Lcom/sun/jersey/core/spi/factory/ResponseBuilderImpl;->header(Ljava/lang/String;Ljava/lang/Object;)Ljavax/ws/rs/core/Response$ResponseBuilder;

    .line 147
    .line 148
    .line 149
    :cond_6
    return-object p0
.end method
