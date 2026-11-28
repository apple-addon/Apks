.class public Lcom/sun/jersey/api/client/RequestWriter;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/sun/jersey/api/client/RequestWriter$RequestEntityWriterImpl;,
        Lcom/sun/jersey/api/client/RequestWriter$RequestEntityWriter;,
        Lcom/sun/jersey/api/client/RequestWriter$RequestEntityWriterListener;
    }
.end annotation


# static fields
.field protected static final EMPTY_ANNOTATIONS:[Ljava/lang/annotation/Annotation;

.field private static final LOGGER:Ljava/util/logging/Logger;


# instance fields
.field private workers:Lcom/sun/jersey/spi/MessageBodyWorkers;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/sun/jersey/api/client/RequestWriter;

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
    sput-object v0, Lcom/sun/jersey/api/client/RequestWriter;->LOGGER:Ljava/util/logging/Logger;

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    new-array v0, v0, [Ljava/lang/annotation/Annotation;

    .line 15
    .line 16
    sput-object v0, Lcom/sun/jersey/api/client/RequestWriter;->EMPTY_ANNOTATIONS:[Ljava/lang/annotation/Annotation;

    .line 17
    .line 18
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Lcom/sun/jersey/spi/MessageBodyWorkers;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/sun/jersey/api/client/RequestWriter;->workers:Lcom/sun/jersey/spi/MessageBodyWorkers;

    return-void
.end method

.method public static synthetic access$000(Lcom/sun/jersey/api/client/RequestWriter;Ljava/lang/Class;Ljava/lang/reflect/Type;Ljavax/ws/rs/core/MultivaluedMap;)Ljavax/ws/rs/core/MediaType;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/sun/jersey/api/client/RequestWriter;->getMediaType(Ljava/lang/Class;Ljava/lang/reflect/Type;Ljavax/ws/rs/core/MultivaluedMap;)Ljavax/ws/rs/core/MediaType;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic access$100(Lcom/sun/jersey/api/client/RequestWriter;)Lcom/sun/jersey/spi/MessageBodyWorkers;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/sun/jersey/api/client/RequestWriter;->workers:Lcom/sun/jersey/spi/MessageBodyWorkers;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$200()Ljava/util/logging/Logger;
    .locals 1

    .line 1
    sget-object v0, Lcom/sun/jersey/api/client/RequestWriter;->LOGGER:Ljava/util/logging/Logger;

    .line 2
    .line 3
    return-object v0
.end method

.method private getMediaType(Ljava/lang/Class;Ljava/lang/reflect/Type;Ljavax/ws/rs/core/MultivaluedMap;)Ljavax/ws/rs/core/MediaType;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class;",
            "Ljava/lang/reflect/Type;",
            "Ljavax/ws/rs/core/MultivaluedMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)",
            "Ljavax/ws/rs/core/MediaType;"
        }
    .end annotation

    .line 1
    const-string v0, "Content-Type"

    invoke-interface {p3, v0}, Ljavax/ws/rs/core/MultivaluedMap;->getFirst(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    .line 2
    instance-of v2, v1, Ljavax/ws/rs/core/MediaType;

    if-eqz v2, :cond_0

    .line 3
    check-cast v1, Ljavax/ws/rs/core/MediaType;

    return-object v1

    :cond_0
    if-eqz v1, :cond_1

    .line 4
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Ljavax/ws/rs/core/MediaType;->valueOf(Ljava/lang/String;)Ljavax/ws/rs/core/MediaType;

    move-result-object p1

    return-object p1

    .line 5
    :cond_1
    iget-object v1, p0, Lcom/sun/jersey/api/client/RequestWriter;->workers:Lcom/sun/jersey/spi/MessageBodyWorkers;

    sget-object v2, Lcom/sun/jersey/api/client/RequestWriter;->EMPTY_ANNOTATIONS:[Ljava/lang/annotation/Annotation;

    invoke-interface {v1, p1, p2, v2}, Lcom/sun/jersey/spi/MessageBodyWorkers;->getMessageBodyWriterMediaTypes(Ljava/lang/Class;Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;)Ljava/util/List;

    move-result-object p1

    .line 6
    invoke-direct {p0, p1}, Lcom/sun/jersey/api/client/RequestWriter;->getMediaType(Ljava/util/List;)Ljavax/ws/rs/core/MediaType;

    move-result-object p1

    .line 7
    invoke-interface {p3, v0, p1}, Ljavax/ws/rs/core/MultivaluedMap;->putSingle(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object p1
.end method

.method private getMediaType(Ljava/util/List;)Ljavax/ws/rs/core/MediaType;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljavax/ws/rs/core/MediaType;",
            ">;)",
            "Ljavax/ws/rs/core/MediaType;"
        }
    .end annotation

    .line 8
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 9
    sget-object p1, Ljavax/ws/rs/core/MediaType;->APPLICATION_OCTET_STREAM_TYPE:Ljavax/ws/rs/core/MediaType;

    return-object p1

    :cond_0
    const/4 v0, 0x0

    .line 10
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljavax/ws/rs/core/MediaType;

    .line 11
    invoke-virtual {p1}, Ljavax/ws/rs/core/MediaType;->isWildcardType()Z

    move-result v0

    if-nez v0, :cond_1

    invoke-virtual {p1}, Ljavax/ws/rs/core/MediaType;->isWildcardSubtype()Z

    move-result v0

    if-eqz v0, :cond_2

    .line 12
    :cond_1
    sget-object p1, Ljavax/ws/rs/core/MediaType;->APPLICATION_OCTET_STREAM_TYPE:Ljavax/ws/rs/core/MediaType;

    :cond_2
    return-object p1
.end method


# virtual methods
.method public getMessageBodyWorkers()Lcom/sun/jersey/spi/MessageBodyWorkers;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/api/client/RequestWriter;->workers:Lcom/sun/jersey/spi/MessageBodyWorkers;

    .line 2
    .line 3
    return-object v0
.end method

.method public getRequestEntityWriter(Lcom/sun/jersey/api/client/ClientRequest;)Lcom/sun/jersey/api/client/RequestWriter$RequestEntityWriter;
    .locals 1

    .line 1
    new-instance v0, Lcom/sun/jersey/api/client/RequestWriter$RequestEntityWriterImpl;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/sun/jersey/api/client/RequestWriter$RequestEntityWriterImpl;-><init>(Lcom/sun/jersey/api/client/RequestWriter;Lcom/sun/jersey/api/client/ClientRequest;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public setMessageBodyWorkers(Lcom/sun/jersey/spi/MessageBodyWorkers;)V
    .locals 0
    .annotation runtime Ljavax/ws/rs/core/Context;
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/sun/jersey/api/client/RequestWriter;->workers:Lcom/sun/jersey/spi/MessageBodyWorkers;

    .line 2
    .line 3
    return-void
.end method

.method public writeRequestEntity(Lcom/sun/jersey/api/client/ClientRequest;Lcom/sun/jersey/api/client/RequestWriter$RequestEntityWriterListener;)V
    .locals 13
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/sun/jersey/api/client/ClientRequest;->getEntity()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    instance-of v1, v0, Ljavax/ws/rs/core/GenericEntity;

    .line 9
    .line 10
    if-eqz v1, :cond_1

    .line 11
    .line 12
    check-cast v0, Ljavax/ws/rs/core/GenericEntity;

    .line 13
    .line 14
    invoke-virtual {v0}, Ljavax/ws/rs/core/GenericEntity;->getType()Ljava/lang/reflect/Type;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0}, Ljavax/ws/rs/core/GenericEntity;->getEntity()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    goto :goto_0

    .line 23
    :cond_1
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    :goto_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    .line 29
    .line 30
    move-result-object v8

    .line 31
    invoke-virtual {p1}, Lcom/sun/jersey/api/client/ClientRequest;->getHeaders()Ljavax/ws/rs/core/MultivaluedMap;

    .line 32
    .line 33
    .line 34
    move-result-object v9

    .line 35
    invoke-direct {p0, v8, v1, v9}, Lcom/sun/jersey/api/client/RequestWriter;->getMediaType(Ljava/lang/Class;Ljava/lang/reflect/Type;Ljavax/ws/rs/core/MultivaluedMap;)Ljavax/ws/rs/core/MediaType;

    .line 36
    .line 37
    .line 38
    move-result-object v10

    .line 39
    iget-object v2, p0, Lcom/sun/jersey/api/client/RequestWriter;->workers:Lcom/sun/jersey/spi/MessageBodyWorkers;

    .line 40
    .line 41
    sget-object v11, Lcom/sun/jersey/api/client/RequestWriter;->EMPTY_ANNOTATIONS:[Ljava/lang/annotation/Annotation;

    .line 42
    .line 43
    invoke-interface {v2, v8, v1, v11, v10}, Lcom/sun/jersey/spi/MessageBodyWorkers;->getMessageBodyWriter(Ljava/lang/Class;Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Ljavax/ws/rs/core/MediaType;)Ljavax/ws/rs/ext/MessageBodyWriter;

    .line 44
    .line 45
    .line 46
    move-result-object v12

    .line 47
    if-eqz v12, :cond_3

    .line 48
    .line 49
    const-string v2, "Content-Encoding"

    .line 50
    .line 51
    invoke-interface {v9, v2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    if-eqz v2, :cond_2

    .line 56
    .line 57
    const-wide/16 v2, -0x1

    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_2
    move-object v2, v12

    .line 61
    move-object v3, v0

    .line 62
    move-object v4, v8

    .line 63
    move-object v5, v1

    .line 64
    move-object v6, v11

    .line 65
    move-object v7, v10

    .line 66
    invoke-interface/range {v2 .. v7}, Ljavax/ws/rs/ext/MessageBodyWriter;->getSize(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Ljavax/ws/rs/core/MediaType;)J

    .line 67
    .line 68
    .line 69
    move-result-wide v2

    .line 70
    :goto_1
    invoke-interface {p2, v2, v3}, Lcom/sun/jersey/api/client/RequestWriter$RequestEntityWriterListener;->onRequestEntitySize(J)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {p1}, Lcom/sun/jersey/api/client/ClientRequest;->getAdapter()Lcom/sun/jersey/api/client/ClientRequestAdapter;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    invoke-interface {p2}, Lcom/sun/jersey/api/client/RequestWriter$RequestEntityWriterListener;->onGetOutputStream()Ljava/io/OutputStream;

    .line 78
    .line 79
    .line 80
    move-result-object p2

    .line 81
    invoke-interface {v2, p1, p2}, Lcom/sun/jersey/api/client/ClientRequestAdapter;->adapt(Lcom/sun/jersey/api/client/ClientRequest;Ljava/io/OutputStream;)Ljava/io/OutputStream;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    move-object v2, v12

    .line 86
    move-object v3, v0

    .line 87
    move-object v4, v8

    .line 88
    move-object v5, v1

    .line 89
    move-object v6, v11

    .line 90
    move-object v7, v10

    .line 91
    move-object v8, v9

    .line 92
    move-object v9, p1

    .line 93
    :try_start_0
    invoke-interface/range {v2 .. v9}, Ljavax/ws/rs/ext/MessageBodyWriter;->writeTo(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Ljavax/ws/rs/core/MediaType;Ljavax/ws/rs/core/MultivaluedMap;Ljava/io/OutputStream;)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {p1}, Ljava/io/OutputStream;->flush()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 97
    .line 98
    .line 99
    invoke-virtual {p1}, Ljava/io/OutputStream;->close()V

    .line 100
    .line 101
    .line 102
    return-void

    .line 103
    :catch_0
    move-exception p2

    .line 104
    goto :goto_2

    .line 105
    :catch_1
    move-exception p2

    .line 106
    goto :goto_3

    .line 107
    :goto_2
    :try_start_1
    invoke-virtual {p1}, Ljava/io/OutputStream;->close()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_2

    .line 108
    .line 109
    .line 110
    :catch_2
    throw p2

    .line 111
    :goto_3
    :try_start_2
    invoke-virtual {p1}, Ljava/io/OutputStream;->close()V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_3

    .line 112
    .line 113
    .line 114
    :catch_3
    throw p2

    .line 115
    :cond_3
    new-instance p1, Lcom/sun/jersey/api/client/ClientHandlerException;

    .line 116
    .line 117
    new-instance p2, Ljava/lang/StringBuilder;

    .line 118
    .line 119
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 120
    .line 121
    .line 122
    const-string v1, "A message body writer for Java type, "

    .line 123
    .line 124
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 125
    .line 126
    .line 127
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 132
    .line 133
    .line 134
    const-string v0, ", and MIME media type, "

    .line 135
    .line 136
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 137
    .line 138
    .line 139
    invoke-virtual {p2, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 140
    .line 141
    .line 142
    const-string v0, ", was not found"

    .line 143
    .line 144
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 145
    .line 146
    .line 147
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object p2

    .line 151
    invoke-direct {p1, p2}, Lcom/sun/jersey/api/client/ClientHandlerException;-><init>(Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    throw p1
.end method
