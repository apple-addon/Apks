.class public Lcom/sun/jersey/api/client/ClientResponse;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/sun/jersey/api/client/ClientResponse$Status;
    }
.end annotation


# static fields
.field private static final EMPTY_ANNOTATIONS:[Ljava/lang/annotation/Annotation;

.field private static final LOGGER:Ljava/util/logging/Logger;

.field protected static final dateDelegate:Ljavax/ws/rs/ext/RuntimeDelegate$HeaderDelegate;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljavax/ws/rs/ext/RuntimeDelegate$HeaderDelegate<",
            "Ljava/util/Date;",
            ">;"
        }
    .end annotation
.end field

.field protected static final entityTagDelegate:Ljavax/ws/rs/ext/RuntimeDelegate$HeaderDelegate;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljavax/ws/rs/ext/RuntimeDelegate$HeaderDelegate<",
            "Ljavax/ws/rs/core/EntityTag;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private entity:Ljava/io/InputStream;

.field private headers:Lcom/sun/jersey/core/header/InBoundHeaders;

.field private isEntityBuffered:Z

.field private properties:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field private status:I

.field private workers:Lcom/sun/jersey/spi/MessageBodyWorkers;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-class v0, Lcom/sun/jersey/api/client/ClientResponse;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Ljava/util/logging/Logger;->getLogger(Ljava/lang/String;)Ljava/util/logging/Logger;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sput-object v0, Lcom/sun/jersey/api/client/ClientResponse;->LOGGER:Ljava/util/logging/Logger;

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    new-array v0, v0, [Ljava/lang/annotation/Annotation;

    .line 15
    .line 16
    sput-object v0, Lcom/sun/jersey/api/client/ClientResponse;->EMPTY_ANNOTATIONS:[Ljava/lang/annotation/Annotation;

    .line 17
    .line 18
    invoke-static {}, Ljavax/ws/rs/ext/RuntimeDelegate;->getInstance()Ljavax/ws/rs/ext/RuntimeDelegate;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    const-class v1, Ljavax/ws/rs/core/EntityTag;

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Ljavax/ws/rs/ext/RuntimeDelegate;->createHeaderDelegate(Ljava/lang/Class;)Ljavax/ws/rs/ext/RuntimeDelegate$HeaderDelegate;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    sput-object v0, Lcom/sun/jersey/api/client/ClientResponse;->entityTagDelegate:Ljavax/ws/rs/ext/RuntimeDelegate$HeaderDelegate;

    .line 29
    .line 30
    invoke-static {}, Ljavax/ws/rs/ext/RuntimeDelegate;->getInstance()Ljavax/ws/rs/ext/RuntimeDelegate;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    const-class v1, Ljava/util/Date;

    .line 35
    .line 36
    invoke-virtual {v0, v1}, Ljavax/ws/rs/ext/RuntimeDelegate;->createHeaderDelegate(Ljava/lang/Class;)Ljavax/ws/rs/ext/RuntimeDelegate$HeaderDelegate;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    sput-object v0, Lcom/sun/jersey/api/client/ClientResponse;->dateDelegate:Ljavax/ws/rs/ext/RuntimeDelegate$HeaderDelegate;

    .line 41
    .line 42
    return-void
.end method

.method public constructor <init>(ILcom/sun/jersey/core/header/InBoundHeaders;Ljava/io/InputStream;Lcom/sun/jersey/spi/MessageBodyWorkers;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lcom/sun/jersey/api/client/ClientResponse;->status:I

    .line 5
    .line 6
    iput-object p2, p0, Lcom/sun/jersey/api/client/ClientResponse;->headers:Lcom/sun/jersey/core/header/InBoundHeaders;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/sun/jersey/api/client/ClientResponse;->entity:Ljava/io/InputStream;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/sun/jersey/api/client/ClientResponse;->workers:Lcom/sun/jersey/spi/MessageBodyWorkers;

    .line 11
    .line 12
    return-void
.end method

.method private getEntity(Ljava/lang/Class;Ljava/lang/reflect/Type;)Ljava/lang/Object;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;",
            "Ljava/lang/reflect/Type;",
            ")TT;"
        }
    .end annotation

    .line 3
    invoke-virtual {p0}, Lcom/sun/jersey/api/client/ClientResponse;->getStatus()I

    move-result v0

    const/16 v1, 0xcc

    if-eq v0, v1, :cond_4

    .line 4
    invoke-virtual {p0}, Lcom/sun/jersey/api/client/ClientResponse;->getType()Ljavax/ws/rs/core/MediaType;

    move-result-object v0

    if-nez v0, :cond_0

    .line 5
    sget-object v0, Ljavax/ws/rs/core/MediaType;->APPLICATION_OCTET_STREAM_TYPE:Ljavax/ws/rs/core/MediaType;

    :cond_0
    move-object v5, v0

    .line 6
    iget-object v0, p0, Lcom/sun/jersey/api/client/ClientResponse;->workers:Lcom/sun/jersey/spi/MessageBodyWorkers;

    sget-object v4, Lcom/sun/jersey/api/client/ClientResponse;->EMPTY_ANNOTATIONS:[Ljava/lang/annotation/Annotation;

    invoke-interface {v0, p1, p2, v4, v5}, Lcom/sun/jersey/spi/MessageBodyWorkers;->getMessageBodyReader(Ljava/lang/Class;Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Ljavax/ws/rs/core/MediaType;)Ljavax/ws/rs/ext/MessageBodyReader;

    move-result-object v0

    if-eqz v0, :cond_3

    .line 7
    :try_start_0
    iget-object v6, p0, Lcom/sun/jersey/api/client/ClientResponse;->headers:Lcom/sun/jersey/core/header/InBoundHeaders;

    iget-object v7, p0, Lcom/sun/jersey/api/client/ClientResponse;->entity:Ljava/io/InputStream;

    move-object v1, v0

    move-object v2, p1

    move-object v3, p2

    invoke-interface/range {v1 .. v7}, Ljavax/ws/rs/ext/MessageBodyReader;->readFrom(Ljava/lang/Class;Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Ljavax/ws/rs/core/MediaType;Ljavax/ws/rs/core/MultivaluedMap;Ljava/io/InputStream;)Ljava/lang/Object;

    move-result-object p1

    .line 8
    instance-of p2, v0, Lcom/sun/jersey/core/provider/CompletableReader;

    if-eqz p2, :cond_1

    .line 9
    check-cast v0, Lcom/sun/jersey/core/provider/CompletableReader;

    invoke-interface {v0, p1}, Lcom/sun/jersey/core/provider/CompletableReader;->complete(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    goto :goto_0

    :catch_0
    move-exception p1

    goto :goto_1

    .line 10
    :cond_1
    :goto_0
    instance-of p2, p1, Ljava/io/Closeable;

    if-nez p2, :cond_2

    .line 11
    invoke-virtual {p0}, Lcom/sun/jersey/api/client/ClientResponse;->close()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    :cond_2
    return-object p1

    .line 12
    :goto_1
    invoke-virtual {p0}, Lcom/sun/jersey/api/client/ClientResponse;->close()V

    .line 13
    new-instance p2, Lcom/sun/jersey/api/client/ClientHandlerException;

    invoke-direct {p2, p1}, Lcom/sun/jersey/api/client/ClientHandlerException;-><init>(Ljava/lang/Throwable;)V

    throw p2

    .line 14
    :cond_3
    invoke-virtual {p0}, Lcom/sun/jersey/api/client/ClientResponse;->close()V

    .line 15
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "A message body reader for Java class "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, ", and Java type "

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, ", and MIME media type "

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, " was not found"

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .line 16
    sget-object p2, Lcom/sun/jersey/api/client/ClientResponse;->LOGGER:Ljava/util/logging/Logger;

    invoke-virtual {p2, p1}, Ljava/util/logging/Logger;->severe(Ljava/lang/String;)V

    .line 17
    iget-object v0, p0, Lcom/sun/jersey/api/client/ClientResponse;->workers:Lcom/sun/jersey/spi/MessageBodyWorkers;

    invoke-interface {v0, v5}, Lcom/sun/jersey/spi/MessageBodyWorkers;->getReaders(Ljavax/ws/rs/core/MediaType;)Ljava/util/Map;

    move-result-object v0

    .line 18
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "The registered message body readers compatible with the MIME media type are:\n"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, p0, Lcom/sun/jersey/api/client/ClientResponse;->workers:Lcom/sun/jersey/spi/MessageBodyWorkers;

    invoke-interface {v2, v0}, Lcom/sun/jersey/spi/MessageBodyWorkers;->readersToString(Ljava/util/Map;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p2, v0}, Ljava/util/logging/Logger;->severe(Ljava/lang/String;)V

    .line 19
    new-instance p2, Lcom/sun/jersey/api/client/ClientHandlerException;

    invoke-direct {p2, p1}, Lcom/sun/jersey/api/client/ClientHandlerException;-><init>(Ljava/lang/String;)V

    throw p2

    .line 20
    :cond_4
    new-instance p1, Lcom/sun/jersey/api/client/UniformInterfaceException;

    invoke-direct {p1, p0}, Lcom/sun/jersey/api/client/UniformInterfaceException;-><init>(Lcom/sun/jersey/api/client/ClientResponse;)V

    throw p1
.end method


# virtual methods
.method public bufferEntity()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/sun/jersey/api/client/ClientHandlerException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/sun/jersey/api/client/ClientResponse;->isEntityBuffered:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v0, Ljava/io/ByteArrayOutputStream;

    .line 7
    .line 8
    invoke-direct {v0}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 9
    .line 10
    .line 11
    :try_start_0
    iget-object v1, p0, Lcom/sun/jersey/api/client/ClientResponse;->entity:Ljava/io/InputStream;

    .line 12
    .line 13
    invoke-static {v1, v0}, Lcom/sun/jersey/core/util/ReaderWriter;->writeTo(Ljava/io/InputStream;Ljava/io/OutputStream;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/sun/jersey/api/client/ClientResponse;->close()V

    .line 17
    .line 18
    .line 19
    new-instance v1, Ljava/io/ByteArrayInputStream;

    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-direct {v1, v0}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    .line 26
    .line 27
    .line 28
    iput-object v1, p0, Lcom/sun/jersey/api/client/ClientResponse;->entity:Ljava/io/InputStream;

    .line 29
    .line 30
    const/4 v0, 0x1

    .line 31
    iput-boolean v0, p0, Lcom/sun/jersey/api/client/ClientResponse;->isEntityBuffered:Z

    .line 32
    .line 33
    return-void

    .line 34
    :catchall_0
    move-exception v0

    .line 35
    goto :goto_0

    .line 36
    :catch_0
    move-exception v0

    .line 37
    :try_start_1
    new-instance v1, Lcom/sun/jersey/api/client/ClientHandlerException;

    .line 38
    .line 39
    invoke-direct {v1, v0}, Lcom/sun/jersey/api/client/ClientHandlerException;-><init>(Ljava/lang/Throwable;)V

    .line 40
    .line 41
    .line 42
    throw v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 43
    :goto_0
    invoke-virtual {p0}, Lcom/sun/jersey/api/client/ClientResponse;->close()V

    .line 44
    .line 45
    .line 46
    throw v0
.end method

.method public close()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/sun/jersey/api/client/ClientHandlerException;
        }
    .end annotation

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/sun/jersey/api/client/ClientResponse;->entity:Ljava/io/InputStream;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/io/InputStream;->close()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 4
    .line 5
    .line 6
    return-void

    .line 7
    :catch_0
    move-exception v0

    .line 8
    new-instance v1, Lcom/sun/jersey/api/client/ClientHandlerException;

    .line 9
    .line 10
    invoke-direct {v1, v0}, Lcom/sun/jersey/api/client/ClientHandlerException;-><init>(Ljava/lang/Throwable;)V

    .line 11
    .line 12
    .line 13
    throw v1
.end method

.method public getAllow()Ljava/util/Set;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/api/client/ClientResponse;->headers:Lcom/sun/jersey/core/header/InBoundHeaders;

    .line 2
    .line 3
    const-string v1, "Allow"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lcom/sun/jersey/core/util/StringKeyIgnoreCaseMultivaluedMap;->getFirst(Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Ljava/lang/String;

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    invoke-static {}, Ljava/util/Collections;->emptySet()Ljava/util/Set;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    return-object v0

    .line 18
    :cond_0
    new-instance v1, Ljava/util/HashSet;

    .line 19
    .line 20
    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    .line 21
    .line 22
    .line 23
    new-instance v2, Ljava/util/StringTokenizer;

    .line 24
    .line 25
    const-string v3, ","

    .line 26
    .line 27
    invoke-direct {v2, v0, v3}, Ljava/util/StringTokenizer;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    :cond_1
    :goto_0
    invoke-virtual {v2}, Ljava/util/StringTokenizer;->hasMoreTokens()Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_2

    .line 35
    .line 36
    invoke-virtual {v2}, Ljava/util/StringTokenizer;->nextToken()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    if-lez v3, :cond_1

    .line 49
    .line 50
    invoke-virtual {v0}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-interface {v1, v0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_2
    return-object v1
.end method

.method public getClient()Lcom/sun/jersey/api/client/Client;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/sun/jersey/api/client/ClientResponse;->getProperties()Ljava/util/Map;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-class v1, Lcom/sun/jersey/api/client/Client;

    .line 6
    .line 7
    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Lcom/sun/jersey/api/client/Client;

    .line 16
    .line 17
    return-object v0
.end method

.method public getClientResponseStatus()Lcom/sun/jersey/api/client/ClientResponse$Status;
    .locals 1

    .line 1
    iget v0, p0, Lcom/sun/jersey/api/client/ClientResponse;->status:I

    .line 2
    .line 3
    invoke-static {v0}, Lcom/sun/jersey/api/client/ClientResponse$Status;->fromStatusCode(I)Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getCookies()Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljavax/ws/rs/core/NewCookie;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/sun/jersey/api/client/ClientResponse;->getHeaders()Ljavax/ws/rs/core/MultivaluedMap;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "Set-Cookie"

    .line 6
    .line 7
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Ljava/util/List;

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    return-object v0

    .line 20
    :cond_0
    new-instance v1, Ljava/util/ArrayList;

    .line 21
    .line 22
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 23
    .line 24
    .line 25
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-eqz v2, :cond_1

    .line 34
    .line 35
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    check-cast v2, Ljava/lang/String;

    .line 40
    .line 41
    invoke-static {v2}, Ljavax/ws/rs/core/NewCookie;->valueOf(Ljava/lang/String;)Ljavax/ws/rs/core/NewCookie;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_1
    return-object v1
.end method

.method public getEntity(Lcom/sun/jersey/api/client/GenericType;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/sun/jersey/api/client/GenericType<",
            "TT;>;)TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/sun/jersey/api/client/ClientHandlerException;,
            Lcom/sun/jersey/api/client/UniformInterfaceException;
        }
    .end annotation

    .line 2
    invoke-virtual {p1}, Lcom/sun/jersey/api/client/GenericType;->getRawClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {p1}, Lcom/sun/jersey/api/client/GenericType;->getType()Ljava/lang/reflect/Type;

    move-result-object p1

    invoke-direct {p0, v0, p1}, Lcom/sun/jersey/api/client/ClientResponse;->getEntity(Ljava/lang/Class;Ljava/lang/reflect/Type;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public getEntity(Ljava/lang/Class;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;)TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/sun/jersey/api/client/ClientHandlerException;,
            Lcom/sun/jersey/api/client/UniformInterfaceException;
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p1}, Lcom/sun/jersey/api/client/ClientResponse;->getEntity(Ljava/lang/Class;Ljava/lang/reflect/Type;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public getEntityInputStream()Ljava/io/InputStream;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/api/client/ClientResponse;->entity:Ljava/io/InputStream;

    .line 2
    .line 3
    return-object v0
.end method

.method public getEntityTag()Ljavax/ws/rs/core/EntityTag;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/sun/jersey/api/client/ClientResponse;->getHeaders()Ljavax/ws/rs/core/MultivaluedMap;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "ETag"

    .line 6
    .line 7
    invoke-interface {v0, v1}, Ljavax/ws/rs/core/MultivaluedMap;->getFirst(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Ljava/lang/String;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    sget-object v1, Lcom/sun/jersey/api/client/ClientResponse;->entityTagDelegate:Ljavax/ws/rs/ext/RuntimeDelegate$HeaderDelegate;

    .line 16
    .line 17
    invoke-interface {v1, v0}, Ljavax/ws/rs/ext/RuntimeDelegate$HeaderDelegate;->fromString(Ljava/lang/String;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Ljavax/ws/rs/core/EntityTag;

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 v0, 0x0

    .line 25
    :goto_0
    return-object v0
.end method

.method public getHeaders()Ljavax/ws/rs/core/MultivaluedMap;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljavax/ws/rs/core/MultivaluedMap<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/api/client/ClientResponse;->headers:Lcom/sun/jersey/core/header/InBoundHeaders;

    .line 2
    .line 3
    return-object v0
.end method

.method public getLanguage()Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/sun/jersey/api/client/ClientResponse;->getHeaders()Ljavax/ws/rs/core/MultivaluedMap;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "Content-Language"

    .line 6
    .line 7
    invoke-interface {v0, v1}, Ljavax/ws/rs/core/MultivaluedMap;->getFirst(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Ljava/lang/String;

    .line 12
    .line 13
    return-object v0
.end method

.method public getLastModified()Ljava/util/Date;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/sun/jersey/api/client/ClientResponse;->getHeaders()Ljavax/ws/rs/core/MultivaluedMap;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "Last-Modified"

    .line 6
    .line 7
    invoke-interface {v0, v1}, Ljavax/ws/rs/core/MultivaluedMap;->getFirst(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Ljava/lang/String;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    sget-object v1, Lcom/sun/jersey/api/client/ClientResponse;->dateDelegate:Ljavax/ws/rs/ext/RuntimeDelegate$HeaderDelegate;

    .line 16
    .line 17
    invoke-interface {v1, v0}, Ljavax/ws/rs/ext/RuntimeDelegate$HeaderDelegate;->fromString(Ljava/lang/String;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Ljava/util/Date;

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 v0, 0x0

    .line 25
    :goto_0
    return-object v0
.end method

.method public getLength()I
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/sun/jersey/api/client/ClientResponse;->getHeaders()Ljavax/ws/rs/core/MultivaluedMap;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "Content-Length"

    .line 6
    .line 7
    invoke-interface {v0, v1}, Ljavax/ws/rs/core/MultivaluedMap;->getFirst(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Ljava/lang/String;

    .line 12
    .line 13
    const/4 v1, -0x1

    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    return v1

    .line 17
    :cond_0
    :try_start_0
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 18
    .line 19
    .line 20
    move-result v1
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 21
    :catch_0
    return v1
.end method

.method public getLinks()Lcom/sun/jersey/api/client/WebResourceLinkHeaders;
    .locals 3

    .line 1
    new-instance v0, Lcom/sun/jersey/api/client/WebResourceLinkHeaders;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/sun/jersey/api/client/ClientResponse;->getClient()Lcom/sun/jersey/api/client/Client;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {p0}, Lcom/sun/jersey/api/client/ClientResponse;->getHeaders()Ljavax/ws/rs/core/MultivaluedMap;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-direct {v0, v1, v2}, Lcom/sun/jersey/api/client/WebResourceLinkHeaders;-><init>(Lcom/sun/jersey/api/client/Client;Ljavax/ws/rs/core/MultivaluedMap;)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method

.method public getLocation()Ljava/net/URI;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/sun/jersey/api/client/ClientResponse;->getHeaders()Ljavax/ws/rs/core/MultivaluedMap;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "Location"

    .line 6
    .line 7
    invoke-interface {v0, v1}, Ljavax/ws/rs/core/MultivaluedMap;->getFirst(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Ljava/lang/String;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-static {v0}, Ljava/net/URI;->create(Ljava/lang/String;)Ljava/net/URI;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v0, 0x0

    .line 21
    :goto_0
    return-object v0
.end method

.method public getMetadata()Ljavax/ws/rs/core/MultivaluedMap;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljavax/ws/rs/core/MultivaluedMap<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/sun/jersey/api/client/ClientResponse;->getHeaders()Ljavax/ws/rs/core/MultivaluedMap;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public getProperties()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/api/client/ClientResponse;->properties:Ljava/util/Map;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    new-instance v0, Ljava/util/HashMap;

    .line 7
    .line 8
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lcom/sun/jersey/api/client/ClientResponse;->properties:Ljava/util/Map;

    .line 12
    .line 13
    return-object v0
.end method

.method public getResponseDate()Ljava/util/Date;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/sun/jersey/api/client/ClientResponse;->getHeaders()Ljavax/ws/rs/core/MultivaluedMap;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "Date"

    .line 6
    .line 7
    invoke-interface {v0, v1}, Ljavax/ws/rs/core/MultivaluedMap;->getFirst(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Ljava/lang/String;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    sget-object v1, Lcom/sun/jersey/api/client/ClientResponse;->dateDelegate:Ljavax/ws/rs/ext/RuntimeDelegate$HeaderDelegate;

    .line 16
    .line 17
    invoke-interface {v1, v0}, Ljavax/ws/rs/ext/RuntimeDelegate$HeaderDelegate;->fromString(Ljava/lang/String;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Ljava/util/Date;

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 v0, 0x0

    .line 25
    :goto_0
    return-object v0
.end method

.method public getResponseStatus()Ljavax/ws/rs/core/Response$Status;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget v0, p0, Lcom/sun/jersey/api/client/ClientResponse;->status:I

    .line 2
    .line 3
    invoke-static {v0}, Ljavax/ws/rs/core/Response$Status;->fromStatusCode(I)Ljavax/ws/rs/core/Response$Status;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getStatus()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/sun/jersey/api/client/ClientResponse;->status:I

    .line 2
    .line 3
    return v0
.end method

.method public getType()Ljavax/ws/rs/core/MediaType;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/sun/jersey/api/client/ClientResponse;->getHeaders()Ljavax/ws/rs/core/MultivaluedMap;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "Content-Type"

    .line 6
    .line 7
    invoke-interface {v0, v1}, Ljavax/ws/rs/core/MultivaluedMap;->getFirst(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Ljava/lang/String;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-static {v0}, Ljavax/ws/rs/core/MediaType;->valueOf(Ljava/lang/String;)Ljavax/ws/rs/core/MediaType;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v0, 0x0

    .line 21
    :goto_0
    return-object v0
.end method

.method public hasEntity()Z
    .locals 4

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/sun/jersey/api/client/ClientResponse;->entity:Ljava/io/InputStream;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/io/InputStream;->available()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    if-lez v0, :cond_0

    .line 9
    .line 10
    return v1

    .line 11
    :cond_0
    iget-object v0, p0, Lcom/sun/jersey/api/client/ClientResponse;->entity:Ljava/io/InputStream;

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/io/InputStream;->markSupported()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    const/4 v2, 0x0

    .line 18
    if-eqz v0, :cond_2

    .line 19
    .line 20
    iget-object v0, p0, Lcom/sun/jersey/api/client/ClientResponse;->entity:Ljava/io/InputStream;

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Ljava/io/InputStream;->mark(I)V

    .line 23
    .line 24
    .line 25
    iget-object v0, p0, Lcom/sun/jersey/api/client/ClientResponse;->entity:Ljava/io/InputStream;

    .line 26
    .line 27
    invoke-virtual {v0}, Ljava/io/InputStream;->read()I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    iget-object v3, p0, Lcom/sun/jersey/api/client/ClientResponse;->entity:Ljava/io/InputStream;

    .line 32
    .line 33
    invoke-virtual {v3}, Ljava/io/InputStream;->reset()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 34
    .line 35
    .line 36
    const/4 v3, -0x1

    .line 37
    if-eq v0, v3, :cond_1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    const/4 v1, 0x0

    .line 41
    :goto_0
    return v1

    .line 42
    :catch_0
    move-exception v0

    .line 43
    goto :goto_1

    .line 44
    :cond_2
    return v2

    .line 45
    :goto_1
    new-instance v1, Lcom/sun/jersey/api/client/ClientHandlerException;

    .line 46
    .line 47
    invoke-direct {v1, v0}, Lcom/sun/jersey/api/client/ClientHandlerException;-><init>(Ljava/lang/Throwable;)V

    .line 48
    .line 49
    .line 50
    throw v1
.end method

.method public setEntityInputStream(Ljava/io/InputStream;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/sun/jersey/api/client/ClientResponse;->isEntityBuffered:Z

    .line 3
    .line 4
    iput-object p1, p0, Lcom/sun/jersey/api/client/ClientResponse;->entity:Ljava/io/InputStream;

    .line 5
    .line 6
    return-void
.end method

.method public setResponseStatus(Ljavax/ws/rs/core/Response$StatusType;)V
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/sun/jersey/api/client/ClientResponse;->setStatus(Ljavax/ws/rs/core/Response$StatusType;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public setStatus(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/sun/jersey/api/client/ClientResponse;->status:I

    return-void
.end method

.method public setStatus(Ljavax/ws/rs/core/Response$StatusType;)V
    .locals 0

    .line 2
    invoke-interface {p1}, Ljavax/ws/rs/core/Response$StatusType;->getStatusCode()I

    move-result p1

    invoke-virtual {p0, p1}, Lcom/sun/jersey/api/client/ClientResponse;->setStatus(I)V

    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "Client response status: "

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget v1, p0, Lcom/sun/jersey/api/client/ClientResponse;->status:I

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    return-object v0
.end method
