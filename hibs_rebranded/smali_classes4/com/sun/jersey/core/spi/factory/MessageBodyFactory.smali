.class public Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/sun/jersey/spi/MessageBodyWorkers;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/sun/jersey/core/spi/factory/MessageBodyFactory$DistanceComparator;,
        Lcom/sun/jersey/core/spi/factory/MessageBodyFactory$MessageBodyWriterPair;
    }
.end annotation


# static fields
.field static final MEDIA_TYPE_COMPARATOR:Lcom/sun/jersey/core/util/KeyComparator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/sun/jersey/core/util/KeyComparator<",
            "Ljavax/ws/rs/core/MediaType;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private customReaderProviders:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljavax/ws/rs/core/MediaType;",
            "Ljava/util/List<",
            "Ljavax/ws/rs/ext/MessageBodyReader;",
            ">;>;"
        }
    .end annotation
.end field

.field private customWriterListProviders:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/sun/jersey/core/spi/factory/MessageBodyFactory$MessageBodyWriterPair;",
            ">;"
        }
    .end annotation
.end field

.field private customWriterProviders:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljavax/ws/rs/core/MediaType;",
            "Ljava/util/List<",
            "Ljavax/ws/rs/ext/MessageBodyWriter;",
            ">;>;"
        }
    .end annotation
.end field

.field private final deprecatedProviderPrecedence:Z

.field private final providerServices:Lcom/sun/jersey/core/spi/component/ProviderServices;

.field private readerProviders:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljavax/ws/rs/core/MediaType;",
            "Ljava/util/List<",
            "Ljavax/ws/rs/ext/MessageBodyReader;",
            ">;>;"
        }
    .end annotation
.end field

.field private writerListProviders:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/sun/jersey/core/spi/factory/MessageBodyFactory$MessageBodyWriterPair;",
            ">;"
        }
    .end annotation
.end field

.field private writerProviders:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljavax/ws/rs/core/MediaType;",
            "Ljava/util/List<",
            "Ljavax/ws/rs/ext/MessageBodyWriter;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory$1;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory$1;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->MEDIA_TYPE_COMPARATOR:Lcom/sun/jersey/core/util/KeyComparator;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Lcom/sun/jersey/core/spi/component/ProviderServices;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->providerServices:Lcom/sun/jersey/core/spi/component/ProviderServices;

    .line 5
    .line 6
    iput-boolean p2, p0, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->deprecatedProviderPrecedence:Z

    .line 7
    .line 8
    return-void
.end method

.method private _getMessageBodyReader(Ljava/lang/Class;Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Ljavax/ws/rs/core/MediaType;Ljava/util/Map;)Ljavax/ws/rs/ext/MessageBodyReader;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;",
            "Ljava/lang/reflect/Type;",
            "[",
            "Ljava/lang/annotation/Annotation;",
            "Ljavax/ws/rs/core/MediaType;",
            "Ljava/util/Map<",
            "Ljavax/ws/rs/core/MediaType;",
            "Ljava/util/List<",
            "Ljavax/ws/rs/ext/MessageBodyReader;",
            ">;>;)",
            "Ljavax/ws/rs/ext/MessageBodyReader<",
            "TT;>;"
        }
    .end annotation

    if-eqz p4, :cond_0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    move-object v5, p4

    move-object v6, p5

    .line 1
    invoke-direct/range {v0 .. v6}, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->_getMessageBodyReader(Ljava/lang/Class;Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Ljavax/ws/rs/core/MediaType;Ljavax/ws/rs/core/MediaType;Ljava/util/Map;)Ljavax/ws/rs/ext/MessageBodyReader;

    move-result-object v0

    if-nez v0, :cond_1

    .line 2
    invoke-static {p4}, Lcom/sun/jersey/core/header/MediaTypes;->getTypeWildCart(Ljavax/ws/rs/core/MediaType;)Ljavax/ws/rs/core/MediaType;

    move-result-object v6

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    move-object v7, p5

    invoke-direct/range {v1 .. v7}, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->_getMessageBodyReader(Ljava/lang/Class;Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Ljavax/ws/rs/core/MediaType;Ljavax/ws/rs/core/MediaType;Ljava/util/Map;)Ljavax/ws/rs/ext/MessageBodyReader;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :cond_1
    :goto_0
    if-nez v0, :cond_2

    .line 3
    sget-object v6, Lcom/sun/jersey/core/header/MediaTypes;->GENERAL_MEDIA_TYPE:Ljavax/ws/rs/core/MediaType;

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    move-object v7, p5

    invoke-direct/range {v1 .. v7}, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->_getMessageBodyReader(Ljava/lang/Class;Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Ljavax/ws/rs/core/MediaType;Ljavax/ws/rs/core/MediaType;Ljava/util/Map;)Ljavax/ws/rs/ext/MessageBodyReader;

    move-result-object v0

    :cond_2
    return-object v0
.end method

.method private _getMessageBodyReader(Ljava/lang/Class;Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Ljavax/ws/rs/core/MediaType;Ljavax/ws/rs/core/MediaType;)Ljavax/ws/rs/ext/MessageBodyReader;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;",
            "Ljava/lang/reflect/Type;",
            "[",
            "Ljava/lang/annotation/Annotation;",
            "Ljavax/ws/rs/core/MediaType;",
            "Ljavax/ws/rs/core/MediaType;",
            ")",
            "Ljavax/ws/rs/ext/MessageBodyReader<",
            "TT;>;"
        }
    .end annotation

    .line 4
    iget-object v0, p0, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->customReaderProviders:Ljava/util/Map;

    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_0

    .line 5
    iget-object v7, p0, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->customReaderProviders:Ljava/util/Map;

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    move-object v6, p5

    invoke-direct/range {v1 .. v7}, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->_getMessageBodyReader(Ljava/lang/Class;Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Ljavax/ws/rs/core/MediaType;Ljavax/ws/rs/core/MediaType;Ljava/util/Map;)Ljavax/ws/rs/ext/MessageBodyReader;

    move-result-object v0

    if-eqz v0, :cond_0

    return-object v0

    .line 6
    :cond_0
    iget-object v7, p0, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->readerProviders:Ljava/util/Map;

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    move-object v6, p5

    invoke-direct/range {v1 .. v7}, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->_getMessageBodyReader(Ljava/lang/Class;Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Ljavax/ws/rs/core/MediaType;Ljavax/ws/rs/core/MediaType;Ljava/util/Map;)Ljavax/ws/rs/ext/MessageBodyReader;

    move-result-object p1

    return-object p1
.end method

.method private _getMessageBodyReader(Ljava/lang/Class;Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Ljavax/ws/rs/core/MediaType;Ljavax/ws/rs/core/MediaType;Ljava/util/Map;)Ljavax/ws/rs/ext/MessageBodyReader;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;",
            "Ljava/lang/reflect/Type;",
            "[",
            "Ljava/lang/annotation/Annotation;",
            "Ljavax/ws/rs/core/MediaType;",
            "Ljavax/ws/rs/core/MediaType;",
            "Ljava/util/Map<",
            "Ljavax/ws/rs/core/MediaType;",
            "Ljava/util/List<",
            "Ljavax/ws/rs/ext/MessageBodyReader;",
            ">;>;)",
            "Ljavax/ws/rs/ext/MessageBodyReader<",
            "TT;>;"
        }
    .end annotation

    .line 7
    invoke-interface {p6, p5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p5

    check-cast p5, Ljava/util/List;

    const/4 p6, 0x0

    if-nez p5, :cond_0

    return-object p6

    .line 8
    :cond_0
    invoke-interface {p5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p5

    :cond_1
    invoke-interface {p5}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-interface {p5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljavax/ws/rs/ext/MessageBodyReader;

    .line 9
    invoke-interface {v0, p1, p2, p3, p4}, Ljavax/ws/rs/ext/MessageBodyReader;->isReadable(Ljava/lang/Class;Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Ljavax/ws/rs/core/MediaType;)Z

    move-result v1

    if-eqz v1, :cond_1

    return-object v0

    :cond_2
    return-object p6
.end method

.method private _getMessageBodyWriter(Ljava/lang/Class;Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Ljavax/ws/rs/core/MediaType;Ljava/util/Map;)Ljavax/ws/rs/ext/MessageBodyWriter;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;",
            "Ljava/lang/reflect/Type;",
            "[",
            "Ljava/lang/annotation/Annotation;",
            "Ljavax/ws/rs/core/MediaType;",
            "Ljava/util/Map<",
            "Ljavax/ws/rs/core/MediaType;",
            "Ljava/util/List<",
            "Ljavax/ws/rs/ext/MessageBodyWriter;",
            ">;>;)",
            "Ljavax/ws/rs/ext/MessageBodyWriter<",
            "TT;>;"
        }
    .end annotation

    if-eqz p4, :cond_0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    move-object v5, p4

    move-object v6, p5

    .line 1
    invoke-direct/range {v0 .. v6}, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->_getMessageBodyWriter(Ljava/lang/Class;Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Ljavax/ws/rs/core/MediaType;Ljavax/ws/rs/core/MediaType;Ljava/util/Map;)Ljavax/ws/rs/ext/MessageBodyWriter;

    move-result-object v0

    if-nez v0, :cond_1

    .line 2
    invoke-static {p4}, Lcom/sun/jersey/core/header/MediaTypes;->getTypeWildCart(Ljavax/ws/rs/core/MediaType;)Ljavax/ws/rs/core/MediaType;

    move-result-object v6

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    move-object v7, p5

    invoke-direct/range {v1 .. v7}, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->_getMessageBodyWriter(Ljava/lang/Class;Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Ljavax/ws/rs/core/MediaType;Ljavax/ws/rs/core/MediaType;Ljava/util/Map;)Ljavax/ws/rs/ext/MessageBodyWriter;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :cond_1
    :goto_0
    if-nez v0, :cond_2

    .line 3
    sget-object v6, Lcom/sun/jersey/core/header/MediaTypes;->GENERAL_MEDIA_TYPE:Ljavax/ws/rs/core/MediaType;

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    move-object v7, p5

    invoke-direct/range {v1 .. v7}, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->_getMessageBodyWriter(Ljava/lang/Class;Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Ljavax/ws/rs/core/MediaType;Ljavax/ws/rs/core/MediaType;Ljava/util/Map;)Ljavax/ws/rs/ext/MessageBodyWriter;

    move-result-object v0

    :cond_2
    return-object v0
.end method

.method private _getMessageBodyWriter(Ljava/lang/Class;Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Ljavax/ws/rs/core/MediaType;Ljavax/ws/rs/core/MediaType;Ljava/util/Map;)Ljavax/ws/rs/ext/MessageBodyWriter;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;",
            "Ljava/lang/reflect/Type;",
            "[",
            "Ljava/lang/annotation/Annotation;",
            "Ljavax/ws/rs/core/MediaType;",
            "Ljavax/ws/rs/core/MediaType;",
            "Ljava/util/Map<",
            "Ljavax/ws/rs/core/MediaType;",
            "Ljava/util/List<",
            "Ljavax/ws/rs/ext/MessageBodyWriter;",
            ">;>;)",
            "Ljavax/ws/rs/ext/MessageBodyWriter<",
            "TT;>;"
        }
    .end annotation

    .line 4
    invoke-interface {p6, p5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p5

    check-cast p5, Ljava/util/List;

    const/4 p6, 0x0

    if-nez p5, :cond_0

    return-object p6

    .line 5
    :cond_0
    invoke-interface {p5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p5

    :cond_1
    invoke-interface {p5}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-interface {p5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljavax/ws/rs/ext/MessageBodyWriter;

    .line 6
    invoke-interface {v0, p1, p2, p3, p4}, Ljavax/ws/rs/ext/MessageBodyWriter;->isWriteable(Ljava/lang/Class;Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Ljavax/ws/rs/core/MediaType;)Z

    move-result v1

    if-eqz v1, :cond_1

    return-object v0

    :cond_2
    return-object p6
.end method

.method private getClassCapability(Ljava/util/Map;Ljava/lang/Object;Ljavax/ws/rs/core/MediaType;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/Map<",
            "Ljavax/ws/rs/core/MediaType;",
            "Ljava/util/List<",
            "TT;>;>;TT;",
            "Ljavax/ws/rs/core/MediaType;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-interface {p1, p3}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Ljava/util/ArrayList;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-interface {p1, p3, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    :cond_0
    invoke-interface {p1, p3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    check-cast p1, Ljava/util/List;

    .line 20
    .line 21
    invoke-interface {p1, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method private getCompatibleReadersWritersList(Ljavax/ws/rs/core/MediaType;Ljava/util/Map;Ljava/util/Map;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljavax/ws/rs/core/MediaType;",
            "Ljava/util/Map<",
            "Ljavax/ws/rs/core/MediaType;",
            "Ljava/util/List<",
            "TT;>;>;",
            "Ljava/util/Map<",
            "Ljavax/ws/rs/core/MediaType;",
            "Ljava/util/List<",
            "TT;>;>;)V"
        }
    .end annotation

    .line 1
    invoke-interface {p2, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    check-cast p2, Ljava/util/List;

    .line 6
    .line 7
    if-eqz p2, :cond_0

    .line 8
    .line 9
    invoke-static {p2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    invoke-interface {p3, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method private getCompatibleReadersWritersMap(Ljavax/ws/rs/core/MediaType;Ljava/util/Map;Ljava/util/Map;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljavax/ws/rs/core/MediaType;",
            "Ljava/util/Map<",
            "Ljavax/ws/rs/core/MediaType;",
            "Ljava/util/List<",
            "TT;>;>;",
            "Ljava/util/Map<",
            "Ljavax/ws/rs/core/MediaType;",
            "Ljava/util/List<",
            "TT;>;>;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ljavax/ws/rs/core/MediaType;->isWildcardType()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-direct {p0, p1, p2, p3}, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->getCompatibleReadersWritersList(Ljavax/ws/rs/core/MediaType;Ljava/util/Map;Ljava/util/Map;)V

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    invoke-virtual {p1}, Ljavax/ws/rs/core/MediaType;->isWildcardSubtype()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    invoke-direct {p0, p1, p2, p3}, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->getCompatibleReadersWritersList(Ljavax/ws/rs/core/MediaType;Ljava/util/Map;Ljava/util/Map;)V

    .line 18
    .line 19
    .line 20
    sget-object p1, Lcom/sun/jersey/core/header/MediaTypes;->GENERAL_MEDIA_TYPE:Ljavax/ws/rs/core/MediaType;

    .line 21
    .line 22
    invoke-direct {p0, p1, p2, p3}, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->getCompatibleReadersWritersList(Ljavax/ws/rs/core/MediaType;Ljava/util/Map;Ljava/util/Map;)V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    invoke-direct {p0, p1, p2, p3}, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->getCompatibleReadersWritersList(Ljavax/ws/rs/core/MediaType;Ljava/util/Map;Ljava/util/Map;)V

    .line 27
    .line 28
    .line 29
    invoke-static {p1}, Lcom/sun/jersey/core/header/MediaTypes;->getTypeWildCart(Ljavax/ws/rs/core/MediaType;)Ljavax/ws/rs/core/MediaType;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-direct {p0, p1, p2, p3}, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->getCompatibleReadersWritersList(Ljavax/ws/rs/core/MediaType;Ljava/util/Map;Ljava/util/Map;)V

    .line 34
    .line 35
    .line 36
    sget-object p1, Lcom/sun/jersey/core/header/MediaTypes;->GENERAL_MEDIA_TYPE:Ljavax/ws/rs/core/MediaType;

    .line 37
    .line 38
    invoke-direct {p0, p1, p2, p3}, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->getCompatibleReadersWritersList(Ljavax/ws/rs/core/MediaType;Ljava/util/Map;Ljava/util/Map;)V

    .line 39
    .line 40
    .line 41
    :goto_0
    return-void
.end method

.method private initReaders()V
    .locals 3

    .line 1
    new-instance v0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;

    sget-object v1, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->MEDIA_TYPE_COMPARATOR:Lcom/sun/jersey/core/util/KeyComparator;

    invoke-direct {v0, v1}, Lcom/sun/jersey/core/util/KeyComparatorHashMap;-><init>(Lcom/sun/jersey/core/util/KeyComparator;)V

    iput-object v0, p0, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->customReaderProviders:Ljava/util/Map;

    .line 2
    new-instance v0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;

    invoke-direct {v0, v1}, Lcom/sun/jersey/core/util/KeyComparatorHashMap;-><init>(Lcom/sun/jersey/core/util/KeyComparator;)V

    iput-object v0, p0, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->readerProviders:Ljava/util/Map;

    .line 3
    iget-boolean v1, p0, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->deprecatedProviderPrecedence:Z

    const-class v2, Ljavax/ws/rs/ext/MessageBodyReader;

    if-eqz v1, :cond_0

    .line 4
    iget-object v1, p0, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->providerServices:Lcom/sun/jersey/core/spi/component/ProviderServices;

    invoke-virtual {v1, v2}, Lcom/sun/jersey/core/spi/component/ProviderServices;->getProvidersAndServices(Ljava/lang/Class;)Ljava/util/Set;

    move-result-object v1

    invoke-direct {p0, v0, v1}, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->initReaders(Ljava/util/Map;Ljava/util/Set;)V

    goto :goto_0

    .line 5
    :cond_0
    iget-object v0, p0, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->customReaderProviders:Ljava/util/Map;

    iget-object v1, p0, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->providerServices:Lcom/sun/jersey/core/spi/component/ProviderServices;

    invoke-virtual {v1, v2}, Lcom/sun/jersey/core/spi/component/ProviderServices;->getProviders(Ljava/lang/Class;)Ljava/util/Set;

    move-result-object v1

    invoke-direct {p0, v0, v1}, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->initReaders(Ljava/util/Map;Ljava/util/Set;)V

    .line 6
    iget-object v0, p0, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->readerProviders:Ljava/util/Map;

    iget-object v1, p0, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->providerServices:Lcom/sun/jersey/core/spi/component/ProviderServices;

    invoke-virtual {v1, v2}, Lcom/sun/jersey/core/spi/component/ProviderServices;->getServices(Ljava/lang/Class;)Ljava/util/Set;

    move-result-object v1

    invoke-direct {p0, v0, v1}, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->initReaders(Ljava/util/Map;Ljava/util/Set;)V

    :goto_0
    return-void
.end method

.method private initReaders(Ljava/util/Map;Ljava/util/Set;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljavax/ws/rs/core/MediaType;",
            "Ljava/util/List<",
            "Ljavax/ws/rs/ext/MessageBodyReader;",
            ">;>;",
            "Ljava/util/Set<",
            "Ljavax/ws/rs/ext/MessageBodyReader;",
            ">;)V"
        }
    .end annotation

    .line 7
    invoke-interface {p2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :cond_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljavax/ws/rs/ext/MessageBodyReader;

    .line 8
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    const-class v2, Ljavax/ws/rs/Consumes;

    invoke-virtual {v1, v2}, Ljava/lang/Class;->getAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    move-result-object v1

    check-cast v1, Ljavax/ws/rs/Consumes;

    invoke-static {v1}, Lcom/sun/jersey/core/header/MediaTypes;->createMediaTypes(Ljavax/ws/rs/Consumes;)Ljava/util/List;

    move-result-object v1

    .line 9
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljavax/ws/rs/core/MediaType;

    .line 10
    invoke-direct {p0, p1, v0, v2}, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->getClassCapability(Ljava/util/Map;Ljava/lang/Object;Ljavax/ws/rs/core/MediaType;)V

    goto :goto_0

    .line 11
    :cond_1
    new-instance p2, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory$DistanceComparator;

    const-class v0, Ljavax/ws/rs/ext/MessageBodyReader;

    invoke-direct {p2, v0}, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory$DistanceComparator;-><init>(Ljava/lang/Class;)V

    .line 12
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map$Entry;

    .line 13
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    invoke-static {v0, p2}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    goto :goto_1

    :cond_2
    return-void
.end method

.method private initWriters()V
    .locals 4

    .line 1
    new-instance v0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;

    sget-object v1, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->MEDIA_TYPE_COMPARATOR:Lcom/sun/jersey/core/util/KeyComparator;

    invoke-direct {v0, v1}, Lcom/sun/jersey/core/util/KeyComparatorHashMap;-><init>(Lcom/sun/jersey/core/util/KeyComparator;)V

    iput-object v0, p0, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->customWriterProviders:Ljava/util/Map;

    .line 2
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->customWriterListProviders:Ljava/util/List;

    .line 3
    new-instance v0, Lcom/sun/jersey/core/util/KeyComparatorHashMap;

    invoke-direct {v0, v1}, Lcom/sun/jersey/core/util/KeyComparatorHashMap;-><init>(Lcom/sun/jersey/core/util/KeyComparator;)V

    iput-object v0, p0, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->writerProviders:Ljava/util/Map;

    .line 4
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->writerListProviders:Ljava/util/List;

    .line 5
    iget-boolean v1, p0, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->deprecatedProviderPrecedence:Z

    const-class v2, Ljavax/ws/rs/ext/MessageBodyWriter;

    if-eqz v1, :cond_0

    .line 6
    iget-object v1, p0, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->writerProviders:Ljava/util/Map;

    iget-object v3, p0, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->providerServices:Lcom/sun/jersey/core/spi/component/ProviderServices;

    invoke-virtual {v3, v2}, Lcom/sun/jersey/core/spi/component/ProviderServices;->getProvidersAndServices(Ljava/lang/Class;)Ljava/util/Set;

    move-result-object v2

    invoke-direct {p0, v1, v0, v2}, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->initWriters(Ljava/util/Map;Ljava/util/List;Ljava/util/Set;)V

    goto :goto_0

    .line 7
    :cond_0
    iget-object v0, p0, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->customWriterProviders:Ljava/util/Map;

    iget-object v1, p0, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->customWriterListProviders:Ljava/util/List;

    iget-object v3, p0, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->providerServices:Lcom/sun/jersey/core/spi/component/ProviderServices;

    invoke-virtual {v3, v2}, Lcom/sun/jersey/core/spi/component/ProviderServices;->getProviders(Ljava/lang/Class;)Ljava/util/Set;

    move-result-object v3

    invoke-direct {p0, v0, v1, v3}, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->initWriters(Ljava/util/Map;Ljava/util/List;Ljava/util/Set;)V

    .line 8
    iget-object v0, p0, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->writerProviders:Ljava/util/Map;

    iget-object v1, p0, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->writerListProviders:Ljava/util/List;

    iget-object v3, p0, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->providerServices:Lcom/sun/jersey/core/spi/component/ProviderServices;

    invoke-virtual {v3, v2}, Lcom/sun/jersey/core/spi/component/ProviderServices;->getServices(Ljava/lang/Class;)Ljava/util/Set;

    move-result-object v2

    invoke-direct {p0, v0, v1, v2}, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->initWriters(Ljava/util/Map;Ljava/util/List;Ljava/util/Set;)V

    :goto_0
    return-void
.end method

.method private initWriters(Ljava/util/Map;Ljava/util/List;Ljava/util/Set;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljavax/ws/rs/core/MediaType;",
            "Ljava/util/List<",
            "Ljavax/ws/rs/ext/MessageBodyWriter;",
            ">;>;",
            "Ljava/util/List<",
            "Lcom/sun/jersey/core/spi/factory/MessageBodyFactory$MessageBodyWriterPair;",
            ">;",
            "Ljava/util/Set<",
            "Ljavax/ws/rs/ext/MessageBodyWriter;",
            ">;)V"
        }
    .end annotation

    .line 9
    invoke-interface {p3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p3

    :goto_0
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljavax/ws/rs/ext/MessageBodyWriter;

    .line 10
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    const-class v2, Ljavax/ws/rs/Produces;

    invoke-virtual {v1, v2}, Ljava/lang/Class;->getAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    move-result-object v1

    check-cast v1, Ljavax/ws/rs/Produces;

    invoke-static {v1}, Lcom/sun/jersey/core/header/MediaTypes;->createMediaTypes(Ljavax/ws/rs/Produces;)Ljava/util/List;

    move-result-object v1

    .line 11
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljavax/ws/rs/core/MediaType;

    .line 12
    invoke-direct {p0, p1, v0, v3}, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->getClassCapability(Ljava/util/Map;Ljava/lang/Object;Ljavax/ws/rs/core/MediaType;)V

    goto :goto_1

    .line 13
    :cond_0
    new-instance v2, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory$MessageBodyWriterPair;

    invoke-direct {v2, v0, v1}, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory$MessageBodyWriterPair;-><init>(Ljavax/ws/rs/ext/MessageBodyWriter;Ljava/util/List;)V

    invoke-interface {p2, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 14
    :cond_1
    new-instance p3, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory$DistanceComparator;

    const-class v0, Ljavax/ws/rs/ext/MessageBodyWriter;

    invoke-direct {p3, v0}, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory$DistanceComparator;-><init>(Ljava/lang/Class;)V

    .line 15
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map$Entry;

    .line 16
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    invoke-static {v0, p3}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    goto :goto_2

    .line 17
    :cond_2
    new-instance p1, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory$2;

    invoke-direct {p1, p0, p3}, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory$2;-><init>(Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;Lcom/sun/jersey/core/spi/factory/MessageBodyFactory$DistanceComparator;)V

    invoke-static {p2, p1}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    return-void
.end method

.method private toString(Ljava/util/Map;)Ljava/lang/String;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/Map<",
            "Ljavax/ws/rs/core/MediaType;",
            "Ljava/util/List<",
            "TT;>;>;)",
            "Ljava/lang/String;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/io/StringWriter;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/io/StringWriter;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Ljava/io/PrintWriter;

    .line 7
    .line 8
    invoke-direct {v1, v0}, Ljava/io/PrintWriter;-><init>(Ljava/io/Writer;)V

    .line 9
    .line 10
    .line 11
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    :cond_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    if-eqz v2, :cond_1

    .line 24
    .line 25
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    check-cast v2, Ljava/util/Map$Entry;

    .line 30
    .line 31
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    check-cast v3, Ljavax/ws/rs/core/MediaType;

    .line 36
    .line 37
    invoke-virtual {v3}, Ljavax/ws/rs/core/MediaType;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    invoke-virtual {v1, v3}, Ljava/io/PrintWriter;->append(Ljava/lang/CharSequence;)Ljava/io/PrintWriter;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    const-string v4, " ->"

    .line 46
    .line 47
    invoke-virtual {v3, v4}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    check-cast v2, Ljava/util/List;

    .line 55
    .line 56
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 61
    .line 62
    .line 63
    move-result v3

    .line 64
    if-eqz v3, :cond_0

    .line 65
    .line 66
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v3

    .line 70
    const-string v4, "  "

    .line 71
    .line 72
    invoke-virtual {v1, v4}, Ljava/io/PrintWriter;->append(Ljava/lang/CharSequence;)Ljava/io/PrintWriter;

    .line 73
    .line 74
    .line 75
    move-result-object v4

    .line 76
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 77
    .line 78
    .line 79
    move-result-object v3

    .line 80
    invoke-virtual {v3}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v3

    .line 84
    invoke-virtual {v4, v3}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    goto :goto_0

    .line 88
    :cond_1
    invoke-virtual {v1}, Ljava/io/PrintWriter;->flush()V

    .line 89
    .line 90
    .line 91
    invoke-virtual {v0}, Ljava/io/StringWriter;->toString()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    return-object p1
.end method


# virtual methods
.method public getMessageBodyReader(Ljava/lang/Class;Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Ljavax/ws/rs/core/MediaType;)Ljavax/ws/rs/ext/MessageBodyReader;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;",
            "Ljava/lang/reflect/Type;",
            "[",
            "Ljava/lang/annotation/Annotation;",
            "Ljavax/ws/rs/core/MediaType;",
            ")",
            "Ljavax/ws/rs/ext/MessageBodyReader<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->customReaderProviders:Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v6, p0, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->customReaderProviders:Ljava/util/Map;

    .line 10
    .line 11
    move-object v1, p0

    .line 12
    move-object v2, p1

    .line 13
    move-object v3, p2

    .line 14
    move-object v4, p3

    .line 15
    move-object v5, p4

    .line 16
    invoke-direct/range {v1 .. v6}, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->_getMessageBodyReader(Ljava/lang/Class;Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Ljavax/ws/rs/core/MediaType;Ljava/util/Map;)Ljavax/ws/rs/ext/MessageBodyReader;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    return-object v0

    .line 23
    :cond_0
    iget-object v6, p0, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->readerProviders:Ljava/util/Map;

    .line 24
    .line 25
    move-object v1, p0

    .line 26
    move-object v2, p1

    .line 27
    move-object v3, p2

    .line 28
    move-object v4, p3

    .line 29
    move-object v5, p4

    .line 30
    invoke-direct/range {v1 .. v6}, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->_getMessageBodyReader(Ljava/lang/Class;Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Ljavax/ws/rs/core/MediaType;Ljava/util/Map;)Ljavax/ws/rs/ext/MessageBodyReader;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    return-object p1
.end method

.method public getMessageBodyWriter(Ljava/lang/Class;Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Ljavax/ws/rs/core/MediaType;)Ljavax/ws/rs/ext/MessageBodyWriter;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;",
            "Ljava/lang/reflect/Type;",
            "[",
            "Ljava/lang/annotation/Annotation;",
            "Ljavax/ws/rs/core/MediaType;",
            ")",
            "Ljavax/ws/rs/ext/MessageBodyWriter<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->customWriterProviders:Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v6, p0, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->customWriterProviders:Ljava/util/Map;

    .line 10
    .line 11
    move-object v1, p0

    .line 12
    move-object v2, p1

    .line 13
    move-object v3, p2

    .line 14
    move-object v4, p3

    .line 15
    move-object v5, p4

    .line 16
    invoke-direct/range {v1 .. v6}, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->_getMessageBodyWriter(Ljava/lang/Class;Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Ljavax/ws/rs/core/MediaType;Ljava/util/Map;)Ljavax/ws/rs/ext/MessageBodyWriter;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    return-object v0

    .line 23
    :cond_0
    iget-object v6, p0, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->writerProviders:Ljava/util/Map;

    .line 24
    .line 25
    move-object v1, p0

    .line 26
    move-object v2, p1

    .line 27
    move-object v3, p2

    .line 28
    move-object v4, p3

    .line 29
    move-object v5, p4

    .line 30
    invoke-direct/range {v1 .. v6}, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->_getMessageBodyWriter(Ljava/lang/Class;Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Ljavax/ws/rs/core/MediaType;Ljava/util/Map;)Ljavax/ws/rs/ext/MessageBodyWriter;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    return-object p1
.end method

.method public getMessageBodyWriterMediaType(Ljava/lang/Class;Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Ljava/util/List;)Ljavax/ws/rs/core/MediaType;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;",
            "Ljava/lang/reflect/Type;",
            "[",
            "Ljava/lang/annotation/Annotation;",
            "Ljava/util/List<",
            "Ljavax/ws/rs/core/MediaType;",
            ">;)",
            "Ljavax/ws/rs/core/MediaType;"
        }
    .end annotation

    .line 1
    invoke-interface {p4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 2
    .line 3
    .line 4
    move-result-object p4

    .line 5
    :cond_0
    invoke-interface {p4}, Ljava/util/Iterator;->hasNext()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_6

    .line 10
    .line 11
    invoke-interface {p4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Ljavax/ws/rs/core/MediaType;

    .line 16
    .line 17
    iget-object v1, p0, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->customWriterListProviders:Ljava/util/List;

    .line 18
    .line 19
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    :cond_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-eqz v2, :cond_3

    .line 28
    .line 29
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    check-cast v2, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory$MessageBodyWriterPair;

    .line 34
    .line 35
    iget-object v3, v2, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory$MessageBodyWriterPair;->types:Ljava/util/List;

    .line 36
    .line 37
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    :cond_2
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 42
    .line 43
    .line 44
    move-result v4

    .line 45
    if-eqz v4, :cond_1

    .line 46
    .line 47
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    check-cast v4, Ljavax/ws/rs/core/MediaType;

    .line 52
    .line 53
    invoke-virtual {v4, v0}, Ljavax/ws/rs/core/MediaType;->isCompatible(Ljavax/ws/rs/core/MediaType;)Z

    .line 54
    .line 55
    .line 56
    move-result v5

    .line 57
    if-eqz v5, :cond_2

    .line 58
    .line 59
    iget-object v5, v2, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory$MessageBodyWriterPair;->mbw:Ljavax/ws/rs/ext/MessageBodyWriter;

    .line 60
    .line 61
    invoke-interface {v5, p1, p2, p3, v0}, Ljavax/ws/rs/ext/MessageBodyWriter;->isWriteable(Ljava/lang/Class;Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Ljavax/ws/rs/core/MediaType;)Z

    .line 62
    .line 63
    .line 64
    move-result v5

    .line 65
    if-eqz v5, :cond_2

    .line 66
    .line 67
    invoke-static {v4, v0}, Lcom/sun/jersey/core/header/MediaTypes;->mostSpecific(Ljavax/ws/rs/core/MediaType;Ljavax/ws/rs/core/MediaType;)Ljavax/ws/rs/core/MediaType;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    return-object p1

    .line 72
    :cond_3
    iget-object v1, p0, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->writerListProviders:Ljava/util/List;

    .line 73
    .line 74
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    :cond_4
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 79
    .line 80
    .line 81
    move-result v2

    .line 82
    if-eqz v2, :cond_0

    .line 83
    .line 84
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v2

    .line 88
    check-cast v2, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory$MessageBodyWriterPair;

    .line 89
    .line 90
    iget-object v3, v2, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory$MessageBodyWriterPair;->types:Ljava/util/List;

    .line 91
    .line 92
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 93
    .line 94
    .line 95
    move-result-object v3

    .line 96
    :cond_5
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 97
    .line 98
    .line 99
    move-result v4

    .line 100
    if-eqz v4, :cond_4

    .line 101
    .line 102
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object v4

    .line 106
    check-cast v4, Ljavax/ws/rs/core/MediaType;

    .line 107
    .line 108
    invoke-virtual {v4, v0}, Ljavax/ws/rs/core/MediaType;->isCompatible(Ljavax/ws/rs/core/MediaType;)Z

    .line 109
    .line 110
    .line 111
    move-result v5

    .line 112
    if-eqz v5, :cond_5

    .line 113
    .line 114
    iget-object v5, v2, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory$MessageBodyWriterPair;->mbw:Ljavax/ws/rs/ext/MessageBodyWriter;

    .line 115
    .line 116
    invoke-interface {v5, p1, p2, p3, v0}, Ljavax/ws/rs/ext/MessageBodyWriter;->isWriteable(Ljava/lang/Class;Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Ljavax/ws/rs/core/MediaType;)Z

    .line 117
    .line 118
    .line 119
    move-result v5

    .line 120
    if-eqz v5, :cond_5

    .line 121
    .line 122
    invoke-static {v4, v0}, Lcom/sun/jersey/core/header/MediaTypes;->mostSpecific(Ljavax/ws/rs/core/MediaType;Ljavax/ws/rs/core/MediaType;)Ljavax/ws/rs/core/MediaType;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    return-object p1

    .line 127
    :cond_6
    const/4 p1, 0x0

    .line 128
    return-object p1
.end method

.method public getMessageBodyWriterMediaTypes(Ljava/lang/Class;Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;)Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;",
            "Ljava/lang/reflect/Type;",
            "[",
            "Ljava/lang/annotation/Annotation;",
            ")",
            "Ljava/util/List<",
            "Ljavax/ws/rs/core/MediaType;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->customWriterListProviders:Ljava/util/List;

    .line 7
    .line 8
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    if-eqz v2, :cond_1

    .line 17
    .line 18
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    check-cast v2, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory$MessageBodyWriterPair;

    .line 23
    .line 24
    iget-object v3, v2, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory$MessageBodyWriterPair;->mbw:Ljavax/ws/rs/ext/MessageBodyWriter;

    .line 25
    .line 26
    sget-object v4, Ljavax/ws/rs/core/MediaType;->APPLICATION_OCTET_STREAM_TYPE:Ljavax/ws/rs/core/MediaType;

    .line 27
    .line 28
    invoke-interface {v3, p1, p2, p3, v4}, Ljavax/ws/rs/ext/MessageBodyWriter;->isWriteable(Ljava/lang/Class;Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Ljavax/ws/rs/core/MediaType;)Z

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    if-eqz v3, :cond_0

    .line 33
    .line 34
    iget-object v2, v2, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory$MessageBodyWriterPair;->types:Ljava/util/List;

    .line 35
    .line 36
    invoke-interface {v0, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    iget-object v1, p0, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->writerListProviders:Ljava/util/List;

    .line 41
    .line 42
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    :cond_2
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    if-eqz v2, :cond_3

    .line 51
    .line 52
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    check-cast v2, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory$MessageBodyWriterPair;

    .line 57
    .line 58
    iget-object v3, v2, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory$MessageBodyWriterPair;->mbw:Ljavax/ws/rs/ext/MessageBodyWriter;

    .line 59
    .line 60
    sget-object v4, Ljavax/ws/rs/core/MediaType;->APPLICATION_OCTET_STREAM_TYPE:Ljavax/ws/rs/core/MediaType;

    .line 61
    .line 62
    invoke-interface {v3, p1, p2, p3, v4}, Ljavax/ws/rs/ext/MessageBodyWriter;->isWriteable(Ljava/lang/Class;Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Ljavax/ws/rs/core/MediaType;)Z

    .line 63
    .line 64
    .line 65
    move-result v3

    .line 66
    if-eqz v3, :cond_2

    .line 67
    .line 68
    iget-object v2, v2, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory$MessageBodyWriterPair;->types:Ljava/util/List;

    .line 69
    .line 70
    invoke-interface {v0, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 71
    .line 72
    .line 73
    goto :goto_1

    .line 74
    :cond_3
    sget-object p1, Lcom/sun/jersey/core/header/MediaTypes;->MEDIA_TYPE_COMPARATOR:Ljava/util/Comparator;

    .line 75
    .line 76
    invoke-static {v0, p1}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 77
    .line 78
    .line 79
    return-object v0
.end method

.method public getReaders(Ljavax/ws/rs/core/MediaType;)Ljava/util/Map;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljavax/ws/rs/core/MediaType;",
            ")",
            "Ljava/util/Map<",
            "Ljavax/ws/rs/core/MediaType;",
            "Ljava/util/List<",
            "Ljavax/ws/rs/ext/MessageBodyReader;",
            ">;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap;

    .line 2
    .line 3
    sget-object v1, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->MEDIA_TYPE_COMPARATOR:Lcom/sun/jersey/core/util/KeyComparator;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap;-><init>(Lcom/sun/jersey/core/util/KeyComparator;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->customReaderProviders:Ljava/util/Map;

    .line 9
    .line 10
    invoke-interface {v1}, Ljava/util/Map;->isEmpty()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-nez v1, :cond_0

    .line 15
    .line 16
    iget-object v1, p0, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->customReaderProviders:Ljava/util/Map;

    .line 17
    .line 18
    invoke-direct {p0, p1, v1, v0}, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->getCompatibleReadersWritersMap(Ljavax/ws/rs/core/MediaType;Ljava/util/Map;Ljava/util/Map;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    iget-object v1, p0, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->readerProviders:Ljava/util/Map;

    .line 22
    .line 23
    invoke-direct {p0, p1, v1, v0}, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->getCompatibleReadersWritersMap(Ljavax/ws/rs/core/MediaType;Ljava/util/Map;Ljava/util/Map;)V

    .line 24
    .line 25
    .line 26
    return-object v0
.end method

.method public getWriters(Ljavax/ws/rs/core/MediaType;)Ljava/util/Map;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljavax/ws/rs/core/MediaType;",
            ")",
            "Ljava/util/Map<",
            "Ljavax/ws/rs/core/MediaType;",
            "Ljava/util/List<",
            "Ljavax/ws/rs/ext/MessageBodyWriter;",
            ">;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap;

    .line 2
    .line 3
    sget-object v1, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->MEDIA_TYPE_COMPARATOR:Lcom/sun/jersey/core/util/KeyComparator;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lcom/sun/jersey/core/util/KeyComparatorLinkedHashMap;-><init>(Lcom/sun/jersey/core/util/KeyComparator;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->customWriterProviders:Ljava/util/Map;

    .line 9
    .line 10
    invoke-interface {v1}, Ljava/util/Map;->isEmpty()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-nez v1, :cond_0

    .line 15
    .line 16
    iget-object v1, p0, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->customWriterProviders:Ljava/util/Map;

    .line 17
    .line 18
    invoke-direct {p0, p1, v1, v0}, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->getCompatibleReadersWritersMap(Ljavax/ws/rs/core/MediaType;Ljava/util/Map;Ljava/util/Map;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    iget-object v1, p0, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->writerProviders:Ljava/util/Map;

    .line 22
    .line 23
    invoke-direct {p0, p1, v1, v0}, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->getCompatibleReadersWritersMap(Ljavax/ws/rs/core/MediaType;Ljava/util/Map;Ljava/util/Map;)V

    .line 24
    .line 25
    .line 26
    return-object v0
.end method

.method public init()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->initReaders()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->initWriters()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public readersToString(Ljava/util/Map;)Ljava/lang/String;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljavax/ws/rs/core/MediaType;",
            "Ljava/util/List<",
            "Ljavax/ws/rs/ext/MessageBodyReader;",
            ">;>;)",
            "Ljava/lang/String;"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->toString(Ljava/util/Map;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public writersToString(Ljava/util/Map;)Ljava/lang/String;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljavax/ws/rs/core/MediaType;",
            "Ljava/util/List<",
            "Ljavax/ws/rs/ext/MessageBodyWriter;",
            ">;>;)",
            "Ljava/lang/String;"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->toString(Ljava/util/Map;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method
