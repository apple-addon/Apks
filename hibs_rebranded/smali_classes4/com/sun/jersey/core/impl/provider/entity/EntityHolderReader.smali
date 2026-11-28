.class public final Lcom/sun/jersey/core/impl/provider/entity/EntityHolderReader;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljavax/ws/rs/ext/MessageBodyReader;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljavax/ws/rs/ext/MessageBodyReader<",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# static fields
.field private static final LOGGER:Ljava/util/logging/Logger;


# instance fields
.field private final bodyWorker:Lcom/sun/jersey/spi/MessageBodyWorkers;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/sun/jersey/core/impl/provider/entity/EntityHolderReader;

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
    sput-object v0, Lcom/sun/jersey/core/impl/provider/entity/EntityHolderReader;->LOGGER:Ljava/util/logging/Logger;

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>(Lcom/sun/jersey/spi/MessageBodyWorkers;)V
    .locals 0
    .param p1    # Lcom/sun/jersey/spi/MessageBodyWorkers;
        .annotation runtime Ljavax/ws/rs/core/Context;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/sun/jersey/core/impl/provider/entity/EntityHolderReader;->bodyWorker:Lcom/sun/jersey/spi/MessageBodyWorkers;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public isReadable(Ljava/lang/Class;Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Ljavax/ws/rs/core/MediaType;)Z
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
    const-class p3, Lcom/sun/jersey/core/provider/EntityHolder;

    .line 2
    .line 3
    const/4 p4, 0x0

    .line 4
    if-eq p1, p3, :cond_0

    .line 5
    .line 6
    return p4

    .line 7
    :cond_0
    instance-of p1, p2, Ljava/lang/reflect/ParameterizedType;

    .line 8
    .line 9
    if-nez p1, :cond_1

    .line 10
    .line 11
    return p4

    .line 12
    :cond_1
    check-cast p2, Ljava/lang/reflect/ParameterizedType;

    .line 13
    .line 14
    invoke-interface {p2}, Ljava/lang/reflect/ParameterizedType;->getActualTypeArguments()[Ljava/lang/reflect/Type;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    aget-object p1, p1, p4

    .line 19
    .line 20
    instance-of p2, p1, Ljava/lang/Class;

    .line 21
    .line 22
    if-nez p2, :cond_3

    .line 23
    .line 24
    instance-of p1, p1, Ljava/lang/reflect/ParameterizedType;

    .line 25
    .line 26
    if-eqz p1, :cond_2

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_2
    return p4

    .line 30
    :cond_3
    :goto_0
    const/4 p1, 0x1

    .line 31
    return p1
.end method

.method public readFrom(Ljava/lang/Class;Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Ljavax/ws/rs/core/MediaType;Ljavax/ws/rs/core/MultivaluedMap;Ljava/io/InputStream;)Ljava/lang/Object;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/reflect/Type;",
            "[",
            "Ljava/lang/annotation/Annotation;",
            "Ljavax/ws/rs/core/MediaType;",
            "Ljavax/ws/rs/core/MultivaluedMap<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Ljava/io/InputStream;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p6}, Ljava/io/InputStream;->markSupported()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Ljava/io/BufferedInputStream;

    .line 8
    .line 9
    sget v1, Lcom/sun/jersey/core/util/ReaderWriter;->BUFFER_SIZE:I

    .line 10
    .line 11
    invoke-direct {v0, p6, v1}, Ljava/io/BufferedInputStream;-><init>(Ljava/io/InputStream;I)V

    .line 12
    .line 13
    .line 14
    move-object v8, v0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    move-object v8, p6

    .line 17
    :goto_0
    const/4 p6, 0x1

    .line 18
    invoke-virtual {v8, p6}, Ljava/io/InputStream;->mark(I)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v8}, Ljava/io/InputStream;->read()I

    .line 22
    .line 23
    .line 24
    move-result p6

    .line 25
    const/4 v0, -0x1

    .line 26
    if-ne p6, v0, :cond_1

    .line 27
    .line 28
    new-instance p1, Lcom/sun/jersey/core/provider/EntityHolder;

    .line 29
    .line 30
    invoke-direct {p1}, Lcom/sun/jersey/core/provider/EntityHolder;-><init>()V

    .line 31
    .line 32
    .line 33
    return-object p1

    .line 34
    :cond_1
    invoke-virtual {v8}, Ljava/io/InputStream;->reset()V

    .line 35
    .line 36
    .line 37
    check-cast p2, Ljava/lang/reflect/ParameterizedType;

    .line 38
    .line 39
    invoke-interface {p2}, Ljava/lang/reflect/ParameterizedType;->getActualTypeArguments()[Ljava/lang/reflect/Type;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    const/4 p6, 0x0

    .line 44
    aget-object p2, p2, p6

    .line 45
    .line 46
    instance-of p6, p2, Ljava/lang/Class;

    .line 47
    .line 48
    if-eqz p6, :cond_2

    .line 49
    .line 50
    move-object v0, p2

    .line 51
    check-cast v0, Ljava/lang/Class;

    .line 52
    .line 53
    :goto_1
    move-object v3, v0

    .line 54
    goto :goto_2

    .line 55
    :cond_2
    move-object v0, p2

    .line 56
    check-cast v0, Ljava/lang/reflect/ParameterizedType;

    .line 57
    .line 58
    invoke-interface {v0}, Ljava/lang/reflect/ParameterizedType;->getRawType()Ljava/lang/reflect/Type;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    check-cast v0, Ljava/lang/Class;

    .line 63
    .line 64
    goto :goto_1

    .line 65
    :goto_2
    if-eqz p6, :cond_3

    .line 66
    .line 67
    move-object v4, v3

    .line 68
    goto :goto_3

    .line 69
    :cond_3
    move-object v4, p2

    .line 70
    :goto_3
    iget-object p2, p0, Lcom/sun/jersey/core/impl/provider/entity/EntityHolderReader;->bodyWorker:Lcom/sun/jersey/spi/MessageBodyWorkers;

    .line 71
    .line 72
    invoke-interface {p2, v3, v4, p3, p4}, Lcom/sun/jersey/spi/MessageBodyWorkers;->getMessageBodyReader(Ljava/lang/Class;Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Ljavax/ws/rs/core/MediaType;)Ljavax/ws/rs/ext/MessageBodyReader;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    if-eqz v2, :cond_4

    .line 77
    .line 78
    move-object v5, p3

    .line 79
    move-object v6, p4

    .line 80
    move-object v7, p5

    .line 81
    invoke-interface/range {v2 .. v8}, Ljavax/ws/rs/ext/MessageBodyReader;->readFrom(Ljava/lang/Class;Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Ljavax/ws/rs/core/MediaType;Ljavax/ws/rs/core/MultivaluedMap;Ljava/io/InputStream;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    new-instance p2, Lcom/sun/jersey/core/provider/EntityHolder;

    .line 86
    .line 87
    invoke-direct {p2, p1}, Lcom/sun/jersey/core/provider/EntityHolder;-><init>(Ljava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    return-object p2

    .line 91
    :cond_4
    sget-object p2, Lcom/sun/jersey/core/impl/provider/entity/EntityHolderReader;->LOGGER:Ljava/util/logging/Logger;

    .line 92
    .line 93
    new-instance p3, Ljava/lang/StringBuilder;

    .line 94
    .line 95
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 96
    .line 97
    .line 98
    const-string p4, "A message body reader for the type, "

    .line 99
    .line 100
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    const-string p1, ", could not be found"

    .line 107
    .line 108
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    invoke-virtual {p2, p1}, Ljava/util/logging/Logger;->severe(Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    new-instance p1, Ljavax/ws/rs/WebApplicationException;

    .line 119
    .line 120
    invoke-direct {p1}, Ljavax/ws/rs/WebApplicationException;-><init>()V

    .line 121
    .line 122
    .line 123
    throw p1
.end method
