.class public interface abstract Lcom/sun/jersey/spi/MessageBodyWorkers;
.super Ljava/lang/Object;
.source "SourceFile"


# virtual methods
.method public abstract getMessageBodyReader(Ljava/lang/Class;Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Ljavax/ws/rs/core/MediaType;)Ljavax/ws/rs/ext/MessageBodyReader;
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
.end method

.method public abstract getMessageBodyWriter(Ljava/lang/Class;Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Ljavax/ws/rs/core/MediaType;)Ljavax/ws/rs/ext/MessageBodyWriter;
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
.end method

.method public abstract getMessageBodyWriterMediaType(Ljava/lang/Class;Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Ljava/util/List;)Ljavax/ws/rs/core/MediaType;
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
.end method

.method public abstract getMessageBodyWriterMediaTypes(Ljava/lang/Class;Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;)Ljava/util/List;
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
.end method

.method public abstract getReaders(Ljavax/ws/rs/core/MediaType;)Ljava/util/Map;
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
.end method

.method public abstract getWriters(Ljavax/ws/rs/core/MediaType;)Ljava/util/Map;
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
.end method

.method public abstract readersToString(Ljava/util/Map;)Ljava/lang/String;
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
.end method

.method public abstract writersToString(Ljava/util/Map;)Ljava/lang/String;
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
.end method
