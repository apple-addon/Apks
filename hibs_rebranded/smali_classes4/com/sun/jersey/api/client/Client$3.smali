.class Lcom/sun/jersey/api/client/Client$3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljavax/ws/rs/ext/Providers;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/sun/jersey/api/client/Client;->init(Lcom/sun/jersey/api/client/ClientHandler;Lcom/sun/jersey/api/client/config/ClientConfig;Lcom/sun/jersey/core/spi/component/ioc/IoCComponentProviderFactory;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/sun/jersey/api/client/Client;

.field final synthetic val$bodyContext:Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;

.field final synthetic val$crf:Lcom/sun/jersey/core/spi/factory/ContextResolverFactory;


# direct methods
.method public constructor <init>(Lcom/sun/jersey/api/client/Client;Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;Lcom/sun/jersey/core/spi/factory/ContextResolverFactory;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/sun/jersey/api/client/Client$3;->this$0:Lcom/sun/jersey/api/client/Client;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/sun/jersey/api/client/Client$3;->val$bodyContext:Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/sun/jersey/api/client/Client$3;->val$crf:Lcom/sun/jersey/core/spi/factory/ContextResolverFactory;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public getContextResolver(Ljava/lang/Class;Ljavax/ws/rs/core/MediaType;)Ljavax/ws/rs/ext/ContextResolver;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;",
            "Ljavax/ws/rs/core/MediaType;",
            ")",
            "Ljavax/ws/rs/ext/ContextResolver<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/api/client/Client$3;->val$crf:Lcom/sun/jersey/core/spi/factory/ContextResolverFactory;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/sun/jersey/core/spi/factory/ContextResolverFactory;->resolve(Ljava/lang/reflect/Type;Ljavax/ws/rs/core/MediaType;)Ljavax/ws/rs/ext/ContextResolver;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public getExceptionMapper(Ljava/lang/Class;)Ljavax/ws/rs/ext/ExceptionMapper;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Throwable;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;)",
            "Ljavax/ws/rs/ext/ExceptionMapper<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 2
    .line 3
    const-string v0, "This method is not supported on the client side"

    .line 4
    .line 5
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method

.method public getMessageBodyReader(Ljava/lang/Class;Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Ljavax/ws/rs/core/MediaType;)Ljavax/ws/rs/ext/MessageBodyReader;
    .locals 1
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
    iget-object v0, p0, Lcom/sun/jersey/api/client/Client$3;->val$bodyContext:Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3, p4}, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->getMessageBodyReader(Ljava/lang/Class;Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Ljavax/ws/rs/core/MediaType;)Ljavax/ws/rs/ext/MessageBodyReader;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public getMessageBodyWriter(Ljava/lang/Class;Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Ljavax/ws/rs/core/MediaType;)Ljavax/ws/rs/ext/MessageBodyWriter;
    .locals 1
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
    iget-object v0, p0, Lcom/sun/jersey/api/client/Client$3;->val$bodyContext:Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3, p4}, Lcom/sun/jersey/core/spi/factory/MessageBodyFactory;->getMessageBodyWriter(Ljava/lang/Class;Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Ljavax/ws/rs/core/MediaType;)Ljavax/ws/rs/ext/MessageBodyWriter;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
