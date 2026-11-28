.class public Lcom/sun/jersey/api/client/AsyncWebResource;
.super Lcom/sun/jersey/api/client/filter/Filterable;
.source "SourceFile"

# interfaces
.implements Lcom/sun/jersey/api/client/async/AsyncClientHandler;
.implements Lcom/sun/jersey/api/client/RequestBuilder;
.implements Lcom/sun/jersey/api/client/AsyncUniformInterface;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/sun/jersey/api/client/AsyncWebResource$Builder;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/sun/jersey/api/client/filter/Filterable;",
        "Lcom/sun/jersey/api/client/async/AsyncClientHandler;",
        "Lcom/sun/jersey/api/client/RequestBuilder<",
        "Lcom/sun/jersey/api/client/AsyncWebResource$Builder;",
        ">;",
        "Lcom/sun/jersey/api/client/AsyncUniformInterface;"
    }
.end annotation


# static fields
.field private static final LOGGER:Ljava/util/logging/Logger;


# instance fields
.field private final executorService:Ljava/util/concurrent/ExecutorService;

.field private properties:Lcom/sun/jersey/client/impl/CopyOnWriteHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/sun/jersey/client/impl/CopyOnWriteHashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field private final u:Ljava/net/URI;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/sun/jersey/api/client/AsyncWebResource;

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
    sput-object v0, Lcom/sun/jersey/api/client/AsyncWebResource;->LOGGER:Ljava/util/logging/Logger;

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>(Lcom/sun/jersey/api/client/AsyncWebResource;Ljavax/ws/rs/core/UriBuilder;)V
    .locals 0

    .line 5
    invoke-direct {p0, p1}, Lcom/sun/jersey/api/client/filter/Filterable;-><init>(Lcom/sun/jersey/api/client/filter/Filterable;)V

    .line 6
    iget-object p1, p1, Lcom/sun/jersey/api/client/AsyncWebResource;->executorService:Ljava/util/concurrent/ExecutorService;

    iput-object p1, p0, Lcom/sun/jersey/api/client/AsyncWebResource;->executorService:Ljava/util/concurrent/ExecutorService;

    const/4 p1, 0x0

    .line 7
    new-array p1, p1, [Ljava/lang/Object;

    invoke-virtual {p2, p1}, Ljavax/ws/rs/core/UriBuilder;->build([Ljava/lang/Object;)Ljava/net/URI;

    move-result-object p1

    iput-object p1, p0, Lcom/sun/jersey/api/client/AsyncWebResource;->u:Ljava/net/URI;

    return-void
.end method

.method public constructor <init>(Lcom/sun/jersey/api/client/Client;Lcom/sun/jersey/client/impl/CopyOnWriteHashMap;Ljava/net/URI;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/sun/jersey/api/client/Client;",
            "Lcom/sun/jersey/client/impl/CopyOnWriteHashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/net/URI;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lcom/sun/jersey/api/client/filter/Filterable;-><init>(Lcom/sun/jersey/api/client/ClientHandler;)V

    .line 2
    invoke-virtual {p1}, Lcom/sun/jersey/api/client/Client;->getExecutorService()Ljava/util/concurrent/ExecutorService;

    move-result-object p1

    iput-object p1, p0, Lcom/sun/jersey/api/client/AsyncWebResource;->executorService:Ljava/util/concurrent/ExecutorService;

    .line 3
    iput-object p3, p0, Lcom/sun/jersey/api/client/AsyncWebResource;->u:Ljava/net/URI;

    .line 4
    invoke-virtual {p2}, Lcom/sun/jersey/client/impl/CopyOnWriteHashMap;->clone()Lcom/sun/jersey/client/impl/CopyOnWriteHashMap;

    move-result-object p1

    iput-object p1, p0, Lcom/sun/jersey/api/client/AsyncWebResource;->properties:Lcom/sun/jersey/client/impl/CopyOnWriteHashMap;

    return-void
.end method

.method public static synthetic access$100(Lcom/sun/jersey/api/client/AsyncWebResource;)Ljava/net/URI;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/sun/jersey/api/client/AsyncWebResource;->u:Ljava/net/URI;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$200(Lcom/sun/jersey/api/client/AsyncWebResource;Ljava/lang/Class;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/sun/jersey/api/client/AsyncWebResource;->handle(Ljava/lang/Class;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic access$300(Lcom/sun/jersey/api/client/AsyncWebResource;Lcom/sun/jersey/api/client/async/ITypeListener;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/sun/jersey/api/client/AsyncWebResource;->handle(Lcom/sun/jersey/api/client/async/ITypeListener;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic access$400(Lcom/sun/jersey/api/client/AsyncWebResource;Lcom/sun/jersey/api/client/GenericType;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/sun/jersey/api/client/AsyncWebResource;->handle(Lcom/sun/jersey/api/client/GenericType;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic access$500(Lcom/sun/jersey/api/client/AsyncWebResource;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/sun/jersey/api/client/AsyncWebResource;->voidHandle(Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic access$600()Ljava/util/logging/Logger;
    .locals 1

    .line 1
    sget-object v0, Lcom/sun/jersey/api/client/AsyncWebResource;->LOGGER:Ljava/util/logging/Logger;

    .line 2
    .line 3
    return-object v0
.end method

.method private handle(Lcom/sun/jersey/api/client/GenericType;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/sun/jersey/api/client/GenericType<",
            "TT;>;",
            "Lcom/sun/jersey/api/client/ClientRequest;",
            ")",
            "Ljava/util/concurrent/Future<",
            "TT;>;"
        }
    .end annotation

    .line 4
    invoke-direct {p0, p2}, Lcom/sun/jersey/api/client/AsyncWebResource;->setProperties(Lcom/sun/jersey/api/client/ClientRequest;)V

    .line 5
    new-instance v0, Lcom/sun/jersey/api/client/AsyncWebResource$2;

    invoke-direct {v0, p0, p1, p2}, Lcom/sun/jersey/api/client/AsyncWebResource$2;-><init>(Lcom/sun/jersey/api/client/AsyncWebResource;Lcom/sun/jersey/api/client/GenericType;Lcom/sun/jersey/api/client/ClientRequest;)V

    .line 6
    invoke-virtual {p0, p2, v0}, Lcom/sun/jersey/api/client/AsyncWebResource;->handle(Lcom/sun/jersey/api/client/ClientRequest;Lcom/sun/jersey/api/client/async/FutureListener;)Ljava/util/concurrent/Future;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/sun/jersey/client/impl/async/FutureClientResponseListener;->setCancelableFuture(Ljava/util/concurrent/Future;)V

    return-object v0
.end method

.method private handle(Lcom/sun/jersey/api/client/async/ITypeListener;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/sun/jersey/api/client/async/ITypeListener<",
            "TT;>;",
            "Lcom/sun/jersey/api/client/ClientRequest;",
            ")",
            "Ljava/util/concurrent/Future<",
            "TT;>;"
        }
    .end annotation

    .line 7
    invoke-direct {p0, p2}, Lcom/sun/jersey/api/client/AsyncWebResource;->setProperties(Lcom/sun/jersey/api/client/ClientRequest;)V

    .line 8
    new-instance v0, Lcom/sun/jersey/api/client/AsyncWebResource$3;

    invoke-direct {v0, p0, p1, p2}, Lcom/sun/jersey/api/client/AsyncWebResource$3;-><init>(Lcom/sun/jersey/api/client/AsyncWebResource;Lcom/sun/jersey/api/client/async/ITypeListener;Lcom/sun/jersey/api/client/ClientRequest;)V

    .line 9
    invoke-virtual {p0, p2, v0}, Lcom/sun/jersey/api/client/AsyncWebResource;->handle(Lcom/sun/jersey/api/client/ClientRequest;Lcom/sun/jersey/api/client/async/FutureListener;)Ljava/util/concurrent/Future;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/sun/jersey/client/impl/async/FutureClientResponseListener;->setCancelableFuture(Ljava/util/concurrent/Future;)V

    return-object v0
.end method

.method private handle(Ljava/lang/Class;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;",
            "Lcom/sun/jersey/api/client/ClientRequest;",
            ")",
            "Ljava/util/concurrent/Future<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p2}, Lcom/sun/jersey/api/client/AsyncWebResource;->setProperties(Lcom/sun/jersey/api/client/ClientRequest;)V

    .line 2
    new-instance v0, Lcom/sun/jersey/api/client/AsyncWebResource$1;

    invoke-direct {v0, p0, p1, p2}, Lcom/sun/jersey/api/client/AsyncWebResource$1;-><init>(Lcom/sun/jersey/api/client/AsyncWebResource;Ljava/lang/Class;Lcom/sun/jersey/api/client/ClientRequest;)V

    .line 3
    invoke-virtual {p0, p2, v0}, Lcom/sun/jersey/api/client/AsyncWebResource;->handle(Lcom/sun/jersey/api/client/ClientRequest;Lcom/sun/jersey/api/client/async/FutureListener;)Ljava/util/concurrent/Future;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/sun/jersey/client/impl/async/FutureClientResponseListener;->setCancelableFuture(Ljava/util/concurrent/Future;)V

    return-object v0
.end method

.method private setProperties(Lcom/sun/jersey/api/client/ClientRequest;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/api/client/AsyncWebResource;->properties:Lcom/sun/jersey/client/impl/CopyOnWriteHashMap;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1, v0}, Lcom/sun/jersey/api/client/ClientRequest;->setProperties(Ljava/util/Map;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method private voidHandle(Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/sun/jersey/api/client/ClientRequest;",
            ")",
            "Ljava/util/concurrent/Future<",
            "*>;"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lcom/sun/jersey/api/client/AsyncWebResource;->setProperties(Lcom/sun/jersey/api/client/ClientRequest;)V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/sun/jersey/api/client/AsyncWebResource$4;

    .line 5
    .line 6
    invoke-direct {v0, p0, p1}, Lcom/sun/jersey/api/client/AsyncWebResource$4;-><init>(Lcom/sun/jersey/api/client/AsyncWebResource;Lcom/sun/jersey/api/client/ClientRequest;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0, p1, v0}, Lcom/sun/jersey/api/client/AsyncWebResource;->handle(Lcom/sun/jersey/api/client/ClientRequest;Lcom/sun/jersey/api/client/async/FutureListener;)Ljava/util/concurrent/Future;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {v0, p1}, Lcom/sun/jersey/client/impl/async/FutureClientResponseListener;->setCancelableFuture(Ljava/util/concurrent/Future;)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method


# virtual methods
.method public varargs accept([Ljava/lang/String;)Lcom/sun/jersey/api/client/AsyncWebResource$Builder;
    .locals 1

    .line 4
    invoke-virtual {p0}, Lcom/sun/jersey/api/client/AsyncWebResource;->getRequestBuilder()Lcom/sun/jersey/api/client/AsyncWebResource$Builder;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/sun/jersey/api/client/PartialRequestBuilder;->accept([Ljava/lang/String;)Lcom/sun/jersey/api/client/RequestBuilder;

    move-result-object p1

    check-cast p1, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;

    return-object p1
.end method

.method public varargs accept([Ljavax/ws/rs/core/MediaType;)Lcom/sun/jersey/api/client/AsyncWebResource$Builder;
    .locals 1

    .line 3
    invoke-virtual {p0}, Lcom/sun/jersey/api/client/AsyncWebResource;->getRequestBuilder()Lcom/sun/jersey/api/client/AsyncWebResource$Builder;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/sun/jersey/api/client/PartialRequestBuilder;->accept([Ljavax/ws/rs/core/MediaType;)Lcom/sun/jersey/api/client/RequestBuilder;

    move-result-object p1

    check-cast p1, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;

    return-object p1
.end method

.method public bridge synthetic accept([Ljava/lang/String;)Lcom/sun/jersey/api/client/RequestBuilder;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/sun/jersey/api/client/AsyncWebResource;->accept([Ljava/lang/String;)Lcom/sun/jersey/api/client/AsyncWebResource$Builder;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic accept([Ljavax/ws/rs/core/MediaType;)Lcom/sun/jersey/api/client/RequestBuilder;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/sun/jersey/api/client/AsyncWebResource;->accept([Ljavax/ws/rs/core/MediaType;)Lcom/sun/jersey/api/client/AsyncWebResource$Builder;

    move-result-object p1

    return-object p1
.end method

.method public varargs acceptLanguage([Ljava/lang/String;)Lcom/sun/jersey/api/client/AsyncWebResource$Builder;
    .locals 1

    .line 4
    invoke-virtual {p0}, Lcom/sun/jersey/api/client/AsyncWebResource;->getRequestBuilder()Lcom/sun/jersey/api/client/AsyncWebResource$Builder;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/sun/jersey/api/client/PartialRequestBuilder;->acceptLanguage([Ljava/lang/String;)Lcom/sun/jersey/api/client/RequestBuilder;

    move-result-object p1

    check-cast p1, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;

    return-object p1
.end method

.method public varargs acceptLanguage([Ljava/util/Locale;)Lcom/sun/jersey/api/client/AsyncWebResource$Builder;
    .locals 1

    .line 3
    invoke-virtual {p0}, Lcom/sun/jersey/api/client/AsyncWebResource;->getRequestBuilder()Lcom/sun/jersey/api/client/AsyncWebResource$Builder;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/sun/jersey/api/client/PartialRequestBuilder;->acceptLanguage([Ljava/util/Locale;)Lcom/sun/jersey/api/client/RequestBuilder;

    move-result-object p1

    check-cast p1, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;

    return-object p1
.end method

.method public bridge synthetic acceptLanguage([Ljava/lang/String;)Lcom/sun/jersey/api/client/RequestBuilder;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/sun/jersey/api/client/AsyncWebResource;->acceptLanguage([Ljava/lang/String;)Lcom/sun/jersey/api/client/AsyncWebResource$Builder;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic acceptLanguage([Ljava/util/Locale;)Lcom/sun/jersey/api/client/RequestBuilder;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/sun/jersey/api/client/AsyncWebResource;->acceptLanguage([Ljava/util/Locale;)Lcom/sun/jersey/api/client/AsyncWebResource$Builder;

    move-result-object p1

    return-object p1
.end method

.method public cookie(Ljavax/ws/rs/core/Cookie;)Lcom/sun/jersey/api/client/AsyncWebResource$Builder;
    .locals 1

    .line 2
    invoke-virtual {p0}, Lcom/sun/jersey/api/client/AsyncWebResource;->getRequestBuilder()Lcom/sun/jersey/api/client/AsyncWebResource$Builder;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/sun/jersey/api/client/PartialRequestBuilder;->cookie(Ljavax/ws/rs/core/Cookie;)Lcom/sun/jersey/api/client/RequestBuilder;

    move-result-object p1

    check-cast p1, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;

    return-object p1
.end method

.method public bridge synthetic cookie(Ljavax/ws/rs/core/Cookie;)Lcom/sun/jersey/api/client/RequestBuilder;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/sun/jersey/api/client/AsyncWebResource;->cookie(Ljavax/ws/rs/core/Cookie;)Lcom/sun/jersey/api/client/AsyncWebResource$Builder;

    move-result-object p1

    return-object p1
.end method

.method public delete()Ljava/util/concurrent/Future;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/concurrent/Future<",
            "*>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/sun/jersey/api/client/UniformInterfaceException;
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/sun/jersey/client/impl/ClientRequestImpl;

    invoke-virtual {p0}, Lcom/sun/jersey/api/client/AsyncWebResource;->getURI()Ljava/net/URI;

    move-result-object v1

    const-string v2, "DELETE"

    invoke-direct {v0, v1, v2}, Lcom/sun/jersey/client/impl/ClientRequestImpl;-><init>(Ljava/net/URI;Ljava/lang/String;)V

    invoke-direct {p0, v0}, Lcom/sun/jersey/api/client/AsyncWebResource;->voidHandle(Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;

    move-result-object v0

    return-object v0
.end method

.method public delete(Lcom/sun/jersey/api/client/GenericType;)Ljava/util/concurrent/Future;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/sun/jersey/api/client/GenericType<",
            "TT;>;)",
            "Ljava/util/concurrent/Future<",
            "TT;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/sun/jersey/api/client/UniformInterfaceException;
        }
    .end annotation

    .line 4
    new-instance v0, Lcom/sun/jersey/client/impl/ClientRequestImpl;

    invoke-virtual {p0}, Lcom/sun/jersey/api/client/AsyncWebResource;->getURI()Ljava/net/URI;

    move-result-object v1

    const-string v2, "DELETE"

    invoke-direct {v0, v1, v2}, Lcom/sun/jersey/client/impl/ClientRequestImpl;-><init>(Ljava/net/URI;Ljava/lang/String;)V

    invoke-direct {p0, p1, v0}, Lcom/sun/jersey/api/client/AsyncWebResource;->handle(Lcom/sun/jersey/api/client/GenericType;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;

    move-result-object p1

    return-object p1
.end method

.method public delete(Lcom/sun/jersey/api/client/GenericType;Ljava/lang/Object;)Ljava/util/concurrent/Future;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/sun/jersey/api/client/GenericType<",
            "TT;>;",
            "Ljava/lang/Object;",
            ")",
            "Ljava/util/concurrent/Future<",
            "TT;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/sun/jersey/api/client/UniformInterfaceException;
        }
    .end annotation

    .line 7
    new-instance v0, Lcom/sun/jersey/client/impl/ClientRequestImpl;

    invoke-virtual {p0}, Lcom/sun/jersey/api/client/AsyncWebResource;->getURI()Ljava/net/URI;

    move-result-object v1

    const-string v2, "DELETE"

    invoke-direct {v0, v1, v2, p2}, Lcom/sun/jersey/client/impl/ClientRequestImpl;-><init>(Ljava/net/URI;Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0, p1, v0}, Lcom/sun/jersey/api/client/AsyncWebResource;->handle(Lcom/sun/jersey/api/client/GenericType;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;

    move-result-object p1

    return-object p1
.end method

.method public delete(Lcom/sun/jersey/api/client/async/ITypeListener;)Ljava/util/concurrent/Future;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/sun/jersey/api/client/async/ITypeListener<",
            "TT;>;)",
            "Ljava/util/concurrent/Future<",
            "TT;>;"
        }
    .end annotation

    .line 5
    new-instance v0, Lcom/sun/jersey/client/impl/ClientRequestImpl;

    invoke-virtual {p0}, Lcom/sun/jersey/api/client/AsyncWebResource;->getURI()Ljava/net/URI;

    move-result-object v1

    const-string v2, "DELETE"

    invoke-direct {v0, v1, v2}, Lcom/sun/jersey/client/impl/ClientRequestImpl;-><init>(Ljava/net/URI;Ljava/lang/String;)V

    invoke-direct {p0, p1, v0}, Lcom/sun/jersey/api/client/AsyncWebResource;->handle(Lcom/sun/jersey/api/client/async/ITypeListener;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;

    move-result-object p1

    return-object p1
.end method

.method public delete(Lcom/sun/jersey/api/client/async/ITypeListener;Ljava/lang/Object;)Ljava/util/concurrent/Future;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/sun/jersey/api/client/async/ITypeListener<",
            "TT;>;",
            "Ljava/lang/Object;",
            ")",
            "Ljava/util/concurrent/Future<",
            "TT;>;"
        }
    .end annotation

    .line 8
    new-instance v0, Lcom/sun/jersey/client/impl/ClientRequestImpl;

    invoke-virtual {p0}, Lcom/sun/jersey/api/client/AsyncWebResource;->getURI()Ljava/net/URI;

    move-result-object v1

    const-string v2, "DELETE"

    invoke-direct {v0, v1, v2, p2}, Lcom/sun/jersey/client/impl/ClientRequestImpl;-><init>(Ljava/net/URI;Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0, p1, v0}, Lcom/sun/jersey/api/client/AsyncWebResource;->handle(Lcom/sun/jersey/api/client/async/ITypeListener;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;

    move-result-object p1

    return-object p1
.end method

.method public delete(Ljava/lang/Class;)Ljava/util/concurrent/Future;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;)",
            "Ljava/util/concurrent/Future<",
            "TT;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/sun/jersey/api/client/UniformInterfaceException;
        }
    .end annotation

    .line 3
    new-instance v0, Lcom/sun/jersey/client/impl/ClientRequestImpl;

    invoke-virtual {p0}, Lcom/sun/jersey/api/client/AsyncWebResource;->getURI()Ljava/net/URI;

    move-result-object v1

    const-string v2, "DELETE"

    invoke-direct {v0, v1, v2}, Lcom/sun/jersey/client/impl/ClientRequestImpl;-><init>(Ljava/net/URI;Ljava/lang/String;)V

    invoke-direct {p0, p1, v0}, Lcom/sun/jersey/api/client/AsyncWebResource;->handle(Ljava/lang/Class;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;

    move-result-object p1

    return-object p1
.end method

.method public delete(Ljava/lang/Class;Ljava/lang/Object;)Ljava/util/concurrent/Future;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;",
            "Ljava/lang/Object;",
            ")",
            "Ljava/util/concurrent/Future<",
            "TT;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/sun/jersey/api/client/UniformInterfaceException;
        }
    .end annotation

    .line 6
    new-instance v0, Lcom/sun/jersey/client/impl/ClientRequestImpl;

    invoke-virtual {p0}, Lcom/sun/jersey/api/client/AsyncWebResource;->getURI()Ljava/net/URI;

    move-result-object v1

    const-string v2, "DELETE"

    invoke-direct {v0, v1, v2, p2}, Lcom/sun/jersey/client/impl/ClientRequestImpl;-><init>(Ljava/net/URI;Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0, p1, v0}, Lcom/sun/jersey/api/client/AsyncWebResource;->handle(Ljava/lang/Class;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;

    move-result-object p1

    return-object p1
.end method

.method public delete(Ljava/lang/Object;)Ljava/util/concurrent/Future;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")",
            "Ljava/util/concurrent/Future<",
            "*>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/sun/jersey/api/client/UniformInterfaceException;
        }
    .end annotation

    .line 2
    new-instance v0, Lcom/sun/jersey/client/impl/ClientRequestImpl;

    invoke-virtual {p0}, Lcom/sun/jersey/api/client/AsyncWebResource;->getURI()Ljava/net/URI;

    move-result-object v1

    const-string v2, "DELETE"

    invoke-direct {v0, v1, v2, p1}, Lcom/sun/jersey/client/impl/ClientRequestImpl;-><init>(Ljava/net/URI;Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0, v0}, Lcom/sun/jersey/api/client/AsyncWebResource;->voidHandle(Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;

    move-result-object p1

    return-object p1
.end method

.method public entity(Ljava/lang/Object;)Lcom/sun/jersey/api/client/AsyncWebResource$Builder;
    .locals 1

    .line 4
    invoke-virtual {p0}, Lcom/sun/jersey/api/client/AsyncWebResource;->getRequestBuilder()Lcom/sun/jersey/api/client/AsyncWebResource$Builder;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/sun/jersey/api/client/PartialRequestBuilder;->entity(Ljava/lang/Object;)Lcom/sun/jersey/api/client/RequestBuilder;

    move-result-object p1

    check-cast p1, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;

    return-object p1
.end method

.method public entity(Ljava/lang/Object;Ljava/lang/String;)Lcom/sun/jersey/api/client/AsyncWebResource$Builder;
    .locals 1

    .line 6
    invoke-virtual {p0}, Lcom/sun/jersey/api/client/AsyncWebResource;->getRequestBuilder()Lcom/sun/jersey/api/client/AsyncWebResource$Builder;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, Lcom/sun/jersey/api/client/PartialRequestBuilder;->entity(Ljava/lang/Object;Ljava/lang/String;)Lcom/sun/jersey/api/client/RequestBuilder;

    move-result-object p1

    check-cast p1, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;

    return-object p1
.end method

.method public entity(Ljava/lang/Object;Ljavax/ws/rs/core/MediaType;)Lcom/sun/jersey/api/client/AsyncWebResource$Builder;
    .locals 1

    .line 5
    invoke-virtual {p0}, Lcom/sun/jersey/api/client/AsyncWebResource;->getRequestBuilder()Lcom/sun/jersey/api/client/AsyncWebResource$Builder;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, Lcom/sun/jersey/api/client/PartialRequestBuilder;->entity(Ljava/lang/Object;Ljavax/ws/rs/core/MediaType;)Lcom/sun/jersey/api/client/RequestBuilder;

    move-result-object p1

    check-cast p1, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;

    return-object p1
.end method

.method public bridge synthetic entity(Ljava/lang/Object;)Lcom/sun/jersey/api/client/RequestBuilder;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/sun/jersey/api/client/AsyncWebResource;->entity(Ljava/lang/Object;)Lcom/sun/jersey/api/client/AsyncWebResource$Builder;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic entity(Ljava/lang/Object;Ljava/lang/String;)Lcom/sun/jersey/api/client/RequestBuilder;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/sun/jersey/api/client/AsyncWebResource;->entity(Ljava/lang/Object;Ljava/lang/String;)Lcom/sun/jersey/api/client/AsyncWebResource$Builder;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic entity(Ljava/lang/Object;Ljavax/ws/rs/core/MediaType;)Lcom/sun/jersey/api/client/RequestBuilder;
    .locals 0

    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/sun/jersey/api/client/AsyncWebResource;->entity(Ljava/lang/Object;Ljavax/ws/rs/core/MediaType;)Lcom/sun/jersey/api/client/AsyncWebResource$Builder;

    move-result-object p1

    return-object p1
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    if-ne p0, p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    return p1

    .line 5
    :cond_0
    instance-of v0, p1, Lcom/sun/jersey/api/client/AsyncWebResource;

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    check-cast p1, Lcom/sun/jersey/api/client/AsyncWebResource;

    .line 10
    .line 11
    iget-object p1, p1, Lcom/sun/jersey/api/client/AsyncWebResource;->u:Ljava/net/URI;

    .line 12
    .line 13
    iget-object v0, p0, Lcom/sun/jersey/api/client/AsyncWebResource;->u:Ljava/net/URI;

    .line 14
    .line 15
    invoke-virtual {p1, v0}, Ljava/net/URI;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    return p1

    .line 20
    :cond_1
    const/4 p1, 0x0

    .line 21
    return p1
.end method

.method public get(Lcom/sun/jersey/api/client/GenericType;)Ljava/util/concurrent/Future;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/sun/jersey/api/client/GenericType<",
            "TT;>;)",
            "Ljava/util/concurrent/Future<",
            "TT;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/sun/jersey/api/client/UniformInterfaceException;
        }
    .end annotation

    .line 2
    new-instance v0, Lcom/sun/jersey/client/impl/ClientRequestImpl;

    invoke-virtual {p0}, Lcom/sun/jersey/api/client/AsyncWebResource;->getURI()Ljava/net/URI;

    move-result-object v1

    const-string v2, "GET"

    invoke-direct {v0, v1, v2}, Lcom/sun/jersey/client/impl/ClientRequestImpl;-><init>(Ljava/net/URI;Ljava/lang/String;)V

    invoke-direct {p0, p1, v0}, Lcom/sun/jersey/api/client/AsyncWebResource;->handle(Lcom/sun/jersey/api/client/GenericType;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;

    move-result-object p1

    return-object p1
.end method

.method public get(Lcom/sun/jersey/api/client/async/ITypeListener;)Ljava/util/concurrent/Future;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/sun/jersey/api/client/async/ITypeListener<",
            "TT;>;)",
            "Ljava/util/concurrent/Future<",
            "TT;>;"
        }
    .end annotation

    .line 3
    new-instance v0, Lcom/sun/jersey/client/impl/ClientRequestImpl;

    invoke-virtual {p0}, Lcom/sun/jersey/api/client/AsyncWebResource;->getURI()Ljava/net/URI;

    move-result-object v1

    const-string v2, "GET"

    invoke-direct {v0, v1, v2}, Lcom/sun/jersey/client/impl/ClientRequestImpl;-><init>(Ljava/net/URI;Ljava/lang/String;)V

    invoke-direct {p0, p1, v0}, Lcom/sun/jersey/api/client/AsyncWebResource;->handle(Lcom/sun/jersey/api/client/async/ITypeListener;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;

    move-result-object p1

    return-object p1
.end method

.method public get(Ljava/lang/Class;)Ljava/util/concurrent/Future;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;)",
            "Ljava/util/concurrent/Future<",
            "TT;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/sun/jersey/api/client/UniformInterfaceException;
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/sun/jersey/client/impl/ClientRequestImpl;

    invoke-virtual {p0}, Lcom/sun/jersey/api/client/AsyncWebResource;->getURI()Ljava/net/URI;

    move-result-object v1

    const-string v2, "GET"

    invoke-direct {v0, v1, v2}, Lcom/sun/jersey/client/impl/ClientRequestImpl;-><init>(Ljava/net/URI;Ljava/lang/String;)V

    invoke-direct {p0, p1, v0}, Lcom/sun/jersey/api/client/AsyncWebResource;->handle(Ljava/lang/Class;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;

    move-result-object p1

    return-object p1
.end method

.method public getBuilder()Ljavax/ws/rs/core/UriBuilder;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/api/client/AsyncWebResource;->u:Ljava/net/URI;

    .line 2
    .line 3
    invoke-static {v0}, Ljavax/ws/rs/core/UriBuilder;->fromUri(Ljava/net/URI;)Ljavax/ws/rs/core/UriBuilder;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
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
    iget-object v0, p0, Lcom/sun/jersey/api/client/AsyncWebResource;->properties:Lcom/sun/jersey/client/impl/CopyOnWriteHashMap;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/sun/jersey/client/impl/CopyOnWriteHashMap;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/sun/jersey/client/impl/CopyOnWriteHashMap;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/sun/jersey/api/client/AsyncWebResource;->properties:Lcom/sun/jersey/client/impl/CopyOnWriteHashMap;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/sun/jersey/api/client/AsyncWebResource;->properties:Lcom/sun/jersey/client/impl/CopyOnWriteHashMap;

    .line 13
    .line 14
    return-object v0
.end method

.method public getRequestBuilder()Lcom/sun/jersey/api/client/AsyncWebResource$Builder;
    .locals 2

    .line 1
    new-instance v0, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;-><init>(Lcom/sun/jersey/api/client/AsyncWebResource;Lcom/sun/jersey/api/client/AsyncWebResource$1;)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method

.method public getURI()Ljava/net/URI;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/api/client/AsyncWebResource;->u:Ljava/net/URI;

    .line 2
    .line 3
    return-object v0
.end method

.method public getUriBuilder()Ljavax/ws/rs/core/UriBuilder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/api/client/AsyncWebResource;->u:Ljava/net/URI;

    .line 2
    .line 3
    invoke-static {v0}, Ljavax/ws/rs/core/UriBuilder;->fromUri(Ljava/net/URI;)Ljavax/ws/rs/core/UriBuilder;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public handle(Lcom/sun/jersey/api/client/ClientRequest;Lcom/sun/jersey/api/client/async/FutureListener;)Ljava/util/concurrent/Future;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/sun/jersey/api/client/ClientRequest;",
            "Lcom/sun/jersey/api/client/async/FutureListener<",
            "Lcom/sun/jersey/api/client/ClientResponse;",
            ">;)",
            "Ljava/util/concurrent/Future<",
            "Lcom/sun/jersey/api/client/ClientResponse;",
            ">;"
        }
    .end annotation

    .line 10
    invoke-direct {p0, p1}, Lcom/sun/jersey/api/client/AsyncWebResource;->setProperties(Lcom/sun/jersey/api/client/ClientRequest;)V

    .line 11
    new-instance v0, Lcom/sun/jersey/api/client/AsyncWebResource$5;

    invoke-direct {v0, p0, p1}, Lcom/sun/jersey/api/client/AsyncWebResource$5;-><init>(Lcom/sun/jersey/api/client/AsyncWebResource;Lcom/sun/jersey/api/client/ClientRequest;)V

    .line 12
    new-instance p1, Lcom/sun/jersey/api/client/AsyncWebResource$6;

    invoke-direct {p1, p0, v0, p2}, Lcom/sun/jersey/api/client/AsyncWebResource$6;-><init>(Lcom/sun/jersey/api/client/AsyncWebResource;Ljava/util/concurrent/Callable;Lcom/sun/jersey/api/client/async/FutureListener;)V

    .line 13
    iget-object p2, p0, Lcom/sun/jersey/api/client/AsyncWebResource;->executorService:Ljava/util/concurrent/ExecutorService;

    invoke-interface {p2, p1}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    return-object p1
.end method

.method public hashCode()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/api/client/AsyncWebResource;->u:Ljava/net/URI;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/net/URI;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public head()Ljava/util/concurrent/Future;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/concurrent/Future<",
            "Lcom/sun/jersey/api/client/ClientResponse;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/sun/jersey/client/impl/ClientRequestImpl;

    invoke-virtual {p0}, Lcom/sun/jersey/api/client/AsyncWebResource;->getURI()Ljava/net/URI;

    move-result-object v1

    const-string v2, "HEAD"

    invoke-direct {v0, v1, v2}, Lcom/sun/jersey/client/impl/ClientRequestImpl;-><init>(Ljava/net/URI;Ljava/lang/String;)V

    const-class v1, Lcom/sun/jersey/api/client/ClientResponse;

    invoke-direct {p0, v1, v0}, Lcom/sun/jersey/api/client/AsyncWebResource;->handle(Ljava/lang/Class;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;

    move-result-object v0

    return-object v0
.end method

.method public head(Lcom/sun/jersey/api/client/async/ITypeListener;)Ljava/util/concurrent/Future;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/sun/jersey/api/client/async/ITypeListener<",
            "Lcom/sun/jersey/api/client/ClientResponse;",
            ">;)",
            "Ljava/util/concurrent/Future<",
            "Lcom/sun/jersey/api/client/ClientResponse;",
            ">;"
        }
    .end annotation

    .line 2
    new-instance v0, Lcom/sun/jersey/client/impl/ClientRequestImpl;

    invoke-virtual {p0}, Lcom/sun/jersey/api/client/AsyncWebResource;->getURI()Ljava/net/URI;

    move-result-object v1

    const-string v2, "HEAD"

    invoke-direct {v0, v1, v2}, Lcom/sun/jersey/client/impl/ClientRequestImpl;-><init>(Ljava/net/URI;Ljava/lang/String;)V

    invoke-direct {p0, p1, v0}, Lcom/sun/jersey/api/client/AsyncWebResource;->handle(Lcom/sun/jersey/api/client/async/ITypeListener;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;

    move-result-object p1

    return-object p1
.end method

.method public header(Ljava/lang/String;Ljava/lang/Object;)Lcom/sun/jersey/api/client/AsyncWebResource$Builder;
    .locals 1

    .line 2
    invoke-virtual {p0}, Lcom/sun/jersey/api/client/AsyncWebResource;->getRequestBuilder()Lcom/sun/jersey/api/client/AsyncWebResource$Builder;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, Lcom/sun/jersey/api/client/PartialRequestBuilder;->header(Ljava/lang/String;Ljava/lang/Object;)Lcom/sun/jersey/api/client/RequestBuilder;

    move-result-object p1

    check-cast p1, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;

    return-object p1
.end method

.method public bridge synthetic header(Ljava/lang/String;Ljava/lang/Object;)Lcom/sun/jersey/api/client/RequestBuilder;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/sun/jersey/api/client/AsyncWebResource;->header(Ljava/lang/String;Ljava/lang/Object;)Lcom/sun/jersey/api/client/AsyncWebResource$Builder;

    move-result-object p1

    return-object p1
.end method

.method public method(Ljava/lang/String;)Ljava/util/concurrent/Future;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/concurrent/Future<",
            "*>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/sun/jersey/api/client/UniformInterfaceException;
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/sun/jersey/client/impl/ClientRequestImpl;

    invoke-virtual {p0}, Lcom/sun/jersey/api/client/AsyncWebResource;->getURI()Ljava/net/URI;

    move-result-object v1

    invoke-direct {v0, v1, p1}, Lcom/sun/jersey/client/impl/ClientRequestImpl;-><init>(Ljava/net/URI;Ljava/lang/String;)V

    invoke-direct {p0, v0}, Lcom/sun/jersey/api/client/AsyncWebResource;->voidHandle(Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;

    move-result-object p1

    return-object p1
.end method

.method public method(Ljava/lang/String;Lcom/sun/jersey/api/client/GenericType;)Ljava/util/concurrent/Future;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/String;",
            "Lcom/sun/jersey/api/client/GenericType<",
            "TT;>;)",
            "Ljava/util/concurrent/Future<",
            "TT;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/sun/jersey/api/client/UniformInterfaceException;
        }
    .end annotation

    .line 4
    new-instance v0, Lcom/sun/jersey/client/impl/ClientRequestImpl;

    invoke-virtual {p0}, Lcom/sun/jersey/api/client/AsyncWebResource;->getURI()Ljava/net/URI;

    move-result-object v1

    invoke-direct {v0, v1, p1}, Lcom/sun/jersey/client/impl/ClientRequestImpl;-><init>(Ljava/net/URI;Ljava/lang/String;)V

    invoke-direct {p0, p2, v0}, Lcom/sun/jersey/api/client/AsyncWebResource;->handle(Lcom/sun/jersey/api/client/GenericType;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;

    move-result-object p1

    return-object p1
.end method

.method public method(Ljava/lang/String;Lcom/sun/jersey/api/client/GenericType;Ljava/lang/Object;)Ljava/util/concurrent/Future;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/String;",
            "Lcom/sun/jersey/api/client/GenericType<",
            "TT;>;",
            "Ljava/lang/Object;",
            ")",
            "Ljava/util/concurrent/Future<",
            "TT;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/sun/jersey/api/client/UniformInterfaceException;
        }
    .end annotation

    .line 7
    new-instance v0, Lcom/sun/jersey/client/impl/ClientRequestImpl;

    invoke-virtual {p0}, Lcom/sun/jersey/api/client/AsyncWebResource;->getURI()Ljava/net/URI;

    move-result-object v1

    invoke-direct {v0, v1, p1, p3}, Lcom/sun/jersey/client/impl/ClientRequestImpl;-><init>(Ljava/net/URI;Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0, p2, v0}, Lcom/sun/jersey/api/client/AsyncWebResource;->handle(Lcom/sun/jersey/api/client/GenericType;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;

    move-result-object p1

    return-object p1
.end method

.method public method(Ljava/lang/String;Lcom/sun/jersey/api/client/async/ITypeListener;)Ljava/util/concurrent/Future;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/String;",
            "Lcom/sun/jersey/api/client/async/ITypeListener<",
            "TT;>;)",
            "Ljava/util/concurrent/Future<",
            "TT;>;"
        }
    .end annotation

    .line 5
    new-instance v0, Lcom/sun/jersey/client/impl/ClientRequestImpl;

    invoke-virtual {p0}, Lcom/sun/jersey/api/client/AsyncWebResource;->getURI()Ljava/net/URI;

    move-result-object v1

    invoke-direct {v0, v1, p1}, Lcom/sun/jersey/client/impl/ClientRequestImpl;-><init>(Ljava/net/URI;Ljava/lang/String;)V

    invoke-direct {p0, p2, v0}, Lcom/sun/jersey/api/client/AsyncWebResource;->handle(Lcom/sun/jersey/api/client/async/ITypeListener;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;

    move-result-object p1

    return-object p1
.end method

.method public method(Ljava/lang/String;Lcom/sun/jersey/api/client/async/ITypeListener;Ljava/lang/Object;)Ljava/util/concurrent/Future;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/String;",
            "Lcom/sun/jersey/api/client/async/ITypeListener<",
            "TT;>;",
            "Ljava/lang/Object;",
            ")",
            "Ljava/util/concurrent/Future<",
            "TT;>;"
        }
    .end annotation

    .line 8
    new-instance v0, Lcom/sun/jersey/client/impl/ClientRequestImpl;

    invoke-virtual {p0}, Lcom/sun/jersey/api/client/AsyncWebResource;->getURI()Ljava/net/URI;

    move-result-object v1

    invoke-direct {v0, v1, p1, p3}, Lcom/sun/jersey/client/impl/ClientRequestImpl;-><init>(Ljava/net/URI;Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0, p2, v0}, Lcom/sun/jersey/api/client/AsyncWebResource;->handle(Lcom/sun/jersey/api/client/async/ITypeListener;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;

    move-result-object p1

    return-object p1
.end method

.method public method(Ljava/lang/String;Ljava/lang/Class;)Ljava/util/concurrent/Future;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/String;",
            "Ljava/lang/Class<",
            "TT;>;)",
            "Ljava/util/concurrent/Future<",
            "TT;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/sun/jersey/api/client/UniformInterfaceException;
        }
    .end annotation

    .line 3
    new-instance v0, Lcom/sun/jersey/client/impl/ClientRequestImpl;

    invoke-virtual {p0}, Lcom/sun/jersey/api/client/AsyncWebResource;->getURI()Ljava/net/URI;

    move-result-object v1

    invoke-direct {v0, v1, p1}, Lcom/sun/jersey/client/impl/ClientRequestImpl;-><init>(Ljava/net/URI;Ljava/lang/String;)V

    invoke-direct {p0, p2, v0}, Lcom/sun/jersey/api/client/AsyncWebResource;->handle(Ljava/lang/Class;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;

    move-result-object p1

    return-object p1
.end method

.method public method(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Object;)Ljava/util/concurrent/Future;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/String;",
            "Ljava/lang/Class<",
            "TT;>;",
            "Ljava/lang/Object;",
            ")",
            "Ljava/util/concurrent/Future<",
            "TT;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/sun/jersey/api/client/UniformInterfaceException;
        }
    .end annotation

    .line 6
    new-instance v0, Lcom/sun/jersey/client/impl/ClientRequestImpl;

    invoke-virtual {p0}, Lcom/sun/jersey/api/client/AsyncWebResource;->getURI()Ljava/net/URI;

    move-result-object v1

    invoke-direct {v0, v1, p1, p3}, Lcom/sun/jersey/client/impl/ClientRequestImpl;-><init>(Ljava/net/URI;Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0, p2, v0}, Lcom/sun/jersey/api/client/AsyncWebResource;->handle(Ljava/lang/Class;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;

    move-result-object p1

    return-object p1
.end method

.method public method(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/concurrent/Future;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ")",
            "Ljava/util/concurrent/Future<",
            "*>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/sun/jersey/api/client/UniformInterfaceException;
        }
    .end annotation

    .line 2
    new-instance v0, Lcom/sun/jersey/client/impl/ClientRequestImpl;

    invoke-virtual {p0}, Lcom/sun/jersey/api/client/AsyncWebResource;->getURI()Ljava/net/URI;

    move-result-object v1

    invoke-direct {v0, v1, p1, p2}, Lcom/sun/jersey/client/impl/ClientRequestImpl;-><init>(Ljava/net/URI;Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0, v0}, Lcom/sun/jersey/api/client/AsyncWebResource;->voidHandle(Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;

    move-result-object p1

    return-object p1
.end method

.method public options(Lcom/sun/jersey/api/client/GenericType;)Ljava/util/concurrent/Future;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/sun/jersey/api/client/GenericType<",
            "TT;>;)",
            "Ljava/util/concurrent/Future<",
            "TT;>;"
        }
    .end annotation

    .line 2
    new-instance v0, Lcom/sun/jersey/client/impl/ClientRequestImpl;

    invoke-virtual {p0}, Lcom/sun/jersey/api/client/AsyncWebResource;->getURI()Ljava/net/URI;

    move-result-object v1

    const-string v2, "OPTIONS"

    invoke-direct {v0, v1, v2}, Lcom/sun/jersey/client/impl/ClientRequestImpl;-><init>(Ljava/net/URI;Ljava/lang/String;)V

    invoke-direct {p0, p1, v0}, Lcom/sun/jersey/api/client/AsyncWebResource;->handle(Lcom/sun/jersey/api/client/GenericType;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;

    move-result-object p1

    return-object p1
.end method

.method public options(Lcom/sun/jersey/api/client/async/ITypeListener;)Ljava/util/concurrent/Future;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/sun/jersey/api/client/async/ITypeListener<",
            "TT;>;)",
            "Ljava/util/concurrent/Future<",
            "TT;>;"
        }
    .end annotation

    .line 3
    new-instance v0, Lcom/sun/jersey/client/impl/ClientRequestImpl;

    invoke-virtual {p0}, Lcom/sun/jersey/api/client/AsyncWebResource;->getURI()Ljava/net/URI;

    move-result-object v1

    const-string v2, "OPTIONS"

    invoke-direct {v0, v1, v2}, Lcom/sun/jersey/client/impl/ClientRequestImpl;-><init>(Ljava/net/URI;Ljava/lang/String;)V

    invoke-direct {p0, p1, v0}, Lcom/sun/jersey/api/client/AsyncWebResource;->handle(Lcom/sun/jersey/api/client/async/ITypeListener;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;

    move-result-object p1

    return-object p1
.end method

.method public options(Ljava/lang/Class;)Ljava/util/concurrent/Future;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;)",
            "Ljava/util/concurrent/Future<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/sun/jersey/client/impl/ClientRequestImpl;

    invoke-virtual {p0}, Lcom/sun/jersey/api/client/AsyncWebResource;->getURI()Ljava/net/URI;

    move-result-object v1

    const-string v2, "OPTIONS"

    invoke-direct {v0, v1, v2}, Lcom/sun/jersey/client/impl/ClientRequestImpl;-><init>(Ljava/net/URI;Ljava/lang/String;)V

    invoke-direct {p0, p1, v0}, Lcom/sun/jersey/api/client/AsyncWebResource;->handle(Ljava/lang/Class;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;

    move-result-object p1

    return-object p1
.end method

.method public path(Ljava/lang/String;)Lcom/sun/jersey/api/client/AsyncWebResource;
    .locals 2

    .line 1
    new-instance v0, Lcom/sun/jersey/api/client/AsyncWebResource;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/sun/jersey/api/client/AsyncWebResource;->getUriBuilder()Ljavax/ws/rs/core/UriBuilder;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1, p1}, Ljavax/ws/rs/core/UriBuilder;->path(Ljava/lang/String;)Ljavax/ws/rs/core/UriBuilder;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-direct {v0, p0, p1}, Lcom/sun/jersey/api/client/AsyncWebResource;-><init>(Lcom/sun/jersey/api/client/AsyncWebResource;Ljavax/ws/rs/core/UriBuilder;)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method

.method public post()Ljava/util/concurrent/Future;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/concurrent/Future<",
            "*>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/sun/jersey/api/client/UniformInterfaceException;
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/sun/jersey/client/impl/ClientRequestImpl;

    invoke-virtual {p0}, Lcom/sun/jersey/api/client/AsyncWebResource;->getURI()Ljava/net/URI;

    move-result-object v1

    const-string v2, "POST"

    invoke-direct {v0, v1, v2}, Lcom/sun/jersey/client/impl/ClientRequestImpl;-><init>(Ljava/net/URI;Ljava/lang/String;)V

    invoke-direct {p0, v0}, Lcom/sun/jersey/api/client/AsyncWebResource;->voidHandle(Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;

    move-result-object v0

    return-object v0
.end method

.method public post(Lcom/sun/jersey/api/client/GenericType;)Ljava/util/concurrent/Future;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/sun/jersey/api/client/GenericType<",
            "TT;>;)",
            "Ljava/util/concurrent/Future<",
            "TT;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/sun/jersey/api/client/UniformInterfaceException;
        }
    .end annotation

    .line 4
    new-instance v0, Lcom/sun/jersey/client/impl/ClientRequestImpl;

    invoke-virtual {p0}, Lcom/sun/jersey/api/client/AsyncWebResource;->getURI()Ljava/net/URI;

    move-result-object v1

    const-string v2, "POST"

    invoke-direct {v0, v1, v2}, Lcom/sun/jersey/client/impl/ClientRequestImpl;-><init>(Ljava/net/URI;Ljava/lang/String;)V

    invoke-direct {p0, p1, v0}, Lcom/sun/jersey/api/client/AsyncWebResource;->handle(Lcom/sun/jersey/api/client/GenericType;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;

    move-result-object p1

    return-object p1
.end method

.method public post(Lcom/sun/jersey/api/client/GenericType;Ljava/lang/Object;)Ljava/util/concurrent/Future;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/sun/jersey/api/client/GenericType<",
            "TT;>;",
            "Ljava/lang/Object;",
            ")",
            "Ljava/util/concurrent/Future<",
            "TT;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/sun/jersey/api/client/UniformInterfaceException;
        }
    .end annotation

    .line 7
    new-instance v0, Lcom/sun/jersey/client/impl/ClientRequestImpl;

    invoke-virtual {p0}, Lcom/sun/jersey/api/client/AsyncWebResource;->getURI()Ljava/net/URI;

    move-result-object v1

    const-string v2, "POST"

    invoke-direct {v0, v1, v2, p2}, Lcom/sun/jersey/client/impl/ClientRequestImpl;-><init>(Ljava/net/URI;Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0, p1, v0}, Lcom/sun/jersey/api/client/AsyncWebResource;->handle(Lcom/sun/jersey/api/client/GenericType;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;

    move-result-object p1

    return-object p1
.end method

.method public post(Lcom/sun/jersey/api/client/async/ITypeListener;)Ljava/util/concurrent/Future;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/sun/jersey/api/client/async/ITypeListener<",
            "TT;>;)",
            "Ljava/util/concurrent/Future<",
            "TT;>;"
        }
    .end annotation

    .line 5
    new-instance v0, Lcom/sun/jersey/client/impl/ClientRequestImpl;

    invoke-virtual {p0}, Lcom/sun/jersey/api/client/AsyncWebResource;->getURI()Ljava/net/URI;

    move-result-object v1

    const-string v2, "POST"

    invoke-direct {v0, v1, v2}, Lcom/sun/jersey/client/impl/ClientRequestImpl;-><init>(Ljava/net/URI;Ljava/lang/String;)V

    invoke-direct {p0, p1, v0}, Lcom/sun/jersey/api/client/AsyncWebResource;->handle(Lcom/sun/jersey/api/client/async/ITypeListener;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;

    move-result-object p1

    return-object p1
.end method

.method public post(Lcom/sun/jersey/api/client/async/ITypeListener;Ljava/lang/Object;)Ljava/util/concurrent/Future;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/sun/jersey/api/client/async/ITypeListener<",
            "TT;>;",
            "Ljava/lang/Object;",
            ")",
            "Ljava/util/concurrent/Future<",
            "TT;>;"
        }
    .end annotation

    .line 8
    new-instance v0, Lcom/sun/jersey/client/impl/ClientRequestImpl;

    invoke-virtual {p0}, Lcom/sun/jersey/api/client/AsyncWebResource;->getURI()Ljava/net/URI;

    move-result-object v1

    const-string v2, "POST"

    invoke-direct {v0, v1, v2, p2}, Lcom/sun/jersey/client/impl/ClientRequestImpl;-><init>(Ljava/net/URI;Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0, p1, v0}, Lcom/sun/jersey/api/client/AsyncWebResource;->handle(Lcom/sun/jersey/api/client/async/ITypeListener;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;

    move-result-object p1

    return-object p1
.end method

.method public post(Ljava/lang/Class;)Ljava/util/concurrent/Future;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;)",
            "Ljava/util/concurrent/Future<",
            "TT;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/sun/jersey/api/client/UniformInterfaceException;
        }
    .end annotation

    .line 3
    new-instance v0, Lcom/sun/jersey/client/impl/ClientRequestImpl;

    invoke-virtual {p0}, Lcom/sun/jersey/api/client/AsyncWebResource;->getURI()Ljava/net/URI;

    move-result-object v1

    const-string v2, "POST"

    invoke-direct {v0, v1, v2}, Lcom/sun/jersey/client/impl/ClientRequestImpl;-><init>(Ljava/net/URI;Ljava/lang/String;)V

    invoke-direct {p0, p1, v0}, Lcom/sun/jersey/api/client/AsyncWebResource;->handle(Ljava/lang/Class;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;

    move-result-object p1

    return-object p1
.end method

.method public post(Ljava/lang/Class;Ljava/lang/Object;)Ljava/util/concurrent/Future;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;",
            "Ljava/lang/Object;",
            ")",
            "Ljava/util/concurrent/Future<",
            "TT;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/sun/jersey/api/client/UniformInterfaceException;
        }
    .end annotation

    .line 6
    new-instance v0, Lcom/sun/jersey/client/impl/ClientRequestImpl;

    invoke-virtual {p0}, Lcom/sun/jersey/api/client/AsyncWebResource;->getURI()Ljava/net/URI;

    move-result-object v1

    const-string v2, "POST"

    invoke-direct {v0, v1, v2, p2}, Lcom/sun/jersey/client/impl/ClientRequestImpl;-><init>(Ljava/net/URI;Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0, p1, v0}, Lcom/sun/jersey/api/client/AsyncWebResource;->handle(Ljava/lang/Class;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;

    move-result-object p1

    return-object p1
.end method

.method public post(Ljava/lang/Object;)Ljava/util/concurrent/Future;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")",
            "Ljava/util/concurrent/Future<",
            "*>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/sun/jersey/api/client/UniformInterfaceException;
        }
    .end annotation

    .line 2
    new-instance v0, Lcom/sun/jersey/client/impl/ClientRequestImpl;

    invoke-virtual {p0}, Lcom/sun/jersey/api/client/AsyncWebResource;->getURI()Ljava/net/URI;

    move-result-object v1

    const-string v2, "POST"

    invoke-direct {v0, v1, v2, p1}, Lcom/sun/jersey/client/impl/ClientRequestImpl;-><init>(Ljava/net/URI;Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0, v0}, Lcom/sun/jersey/api/client/AsyncWebResource;->voidHandle(Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;

    move-result-object p1

    return-object p1
.end method

.method public put()Ljava/util/concurrent/Future;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/concurrent/Future<",
            "*>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/sun/jersey/api/client/UniformInterfaceException;
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/sun/jersey/client/impl/ClientRequestImpl;

    invoke-virtual {p0}, Lcom/sun/jersey/api/client/AsyncWebResource;->getURI()Ljava/net/URI;

    move-result-object v1

    const-string v2, "PUT"

    const/4 v3, 0x0

    invoke-direct {v0, v1, v2, v3}, Lcom/sun/jersey/client/impl/ClientRequestImpl;-><init>(Ljava/net/URI;Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0, v0}, Lcom/sun/jersey/api/client/AsyncWebResource;->voidHandle(Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;

    move-result-object v0

    return-object v0
.end method

.method public put(Lcom/sun/jersey/api/client/GenericType;)Ljava/util/concurrent/Future;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/sun/jersey/api/client/GenericType<",
            "TT;>;)",
            "Ljava/util/concurrent/Future<",
            "TT;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/sun/jersey/api/client/UniformInterfaceException;
        }
    .end annotation

    .line 4
    new-instance v0, Lcom/sun/jersey/client/impl/ClientRequestImpl;

    invoke-virtual {p0}, Lcom/sun/jersey/api/client/AsyncWebResource;->getURI()Ljava/net/URI;

    move-result-object v1

    const-string v2, "PUT"

    invoke-direct {v0, v1, v2}, Lcom/sun/jersey/client/impl/ClientRequestImpl;-><init>(Ljava/net/URI;Ljava/lang/String;)V

    invoke-direct {p0, p1, v0}, Lcom/sun/jersey/api/client/AsyncWebResource;->handle(Lcom/sun/jersey/api/client/GenericType;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;

    move-result-object p1

    return-object p1
.end method

.method public put(Lcom/sun/jersey/api/client/GenericType;Ljava/lang/Object;)Ljava/util/concurrent/Future;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/sun/jersey/api/client/GenericType<",
            "TT;>;",
            "Ljava/lang/Object;",
            ")",
            "Ljava/util/concurrent/Future<",
            "TT;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/sun/jersey/api/client/UniformInterfaceException;
        }
    .end annotation

    .line 7
    new-instance v0, Lcom/sun/jersey/client/impl/ClientRequestImpl;

    invoke-virtual {p0}, Lcom/sun/jersey/api/client/AsyncWebResource;->getURI()Ljava/net/URI;

    move-result-object v1

    const-string v2, "PUT"

    invoke-direct {v0, v1, v2, p2}, Lcom/sun/jersey/client/impl/ClientRequestImpl;-><init>(Ljava/net/URI;Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0, p1, v0}, Lcom/sun/jersey/api/client/AsyncWebResource;->handle(Lcom/sun/jersey/api/client/GenericType;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;

    move-result-object p1

    return-object p1
.end method

.method public put(Lcom/sun/jersey/api/client/async/ITypeListener;)Ljava/util/concurrent/Future;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/sun/jersey/api/client/async/ITypeListener<",
            "TT;>;)",
            "Ljava/util/concurrent/Future<",
            "TT;>;"
        }
    .end annotation

    .line 5
    new-instance v0, Lcom/sun/jersey/client/impl/ClientRequestImpl;

    invoke-virtual {p0}, Lcom/sun/jersey/api/client/AsyncWebResource;->getURI()Ljava/net/URI;

    move-result-object v1

    const-string v2, "PUT"

    invoke-direct {v0, v1, v2}, Lcom/sun/jersey/client/impl/ClientRequestImpl;-><init>(Ljava/net/URI;Ljava/lang/String;)V

    invoke-direct {p0, p1, v0}, Lcom/sun/jersey/api/client/AsyncWebResource;->handle(Lcom/sun/jersey/api/client/async/ITypeListener;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;

    move-result-object p1

    return-object p1
.end method

.method public put(Lcom/sun/jersey/api/client/async/ITypeListener;Ljava/lang/Object;)Ljava/util/concurrent/Future;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/sun/jersey/api/client/async/ITypeListener<",
            "TT;>;",
            "Ljava/lang/Object;",
            ")",
            "Ljava/util/concurrent/Future<",
            "TT;>;"
        }
    .end annotation

    .line 8
    new-instance v0, Lcom/sun/jersey/client/impl/ClientRequestImpl;

    invoke-virtual {p0}, Lcom/sun/jersey/api/client/AsyncWebResource;->getURI()Ljava/net/URI;

    move-result-object v1

    const-string v2, "PUT"

    invoke-direct {v0, v1, v2, p2}, Lcom/sun/jersey/client/impl/ClientRequestImpl;-><init>(Ljava/net/URI;Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0, p1, v0}, Lcom/sun/jersey/api/client/AsyncWebResource;->handle(Lcom/sun/jersey/api/client/async/ITypeListener;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;

    move-result-object p1

    return-object p1
.end method

.method public put(Ljava/lang/Class;)Ljava/util/concurrent/Future;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;)",
            "Ljava/util/concurrent/Future<",
            "TT;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/sun/jersey/api/client/UniformInterfaceException;
        }
    .end annotation

    .line 3
    new-instance v0, Lcom/sun/jersey/client/impl/ClientRequestImpl;

    invoke-virtual {p0}, Lcom/sun/jersey/api/client/AsyncWebResource;->getURI()Ljava/net/URI;

    move-result-object v1

    const-string v2, "PUT"

    invoke-direct {v0, v1, v2}, Lcom/sun/jersey/client/impl/ClientRequestImpl;-><init>(Ljava/net/URI;Ljava/lang/String;)V

    invoke-direct {p0, p1, v0}, Lcom/sun/jersey/api/client/AsyncWebResource;->handle(Ljava/lang/Class;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;

    move-result-object p1

    return-object p1
.end method

.method public put(Ljava/lang/Class;Ljava/lang/Object;)Ljava/util/concurrent/Future;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;",
            "Ljava/lang/Object;",
            ")",
            "Ljava/util/concurrent/Future<",
            "TT;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/sun/jersey/api/client/UniformInterfaceException;
        }
    .end annotation

    .line 6
    new-instance v0, Lcom/sun/jersey/client/impl/ClientRequestImpl;

    invoke-virtual {p0}, Lcom/sun/jersey/api/client/AsyncWebResource;->getURI()Ljava/net/URI;

    move-result-object v1

    const-string v2, "PUT"

    invoke-direct {v0, v1, v2, p2}, Lcom/sun/jersey/client/impl/ClientRequestImpl;-><init>(Ljava/net/URI;Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0, p1, v0}, Lcom/sun/jersey/api/client/AsyncWebResource;->handle(Ljava/lang/Class;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;

    move-result-object p1

    return-object p1
.end method

.method public put(Ljava/lang/Object;)Ljava/util/concurrent/Future;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")",
            "Ljava/util/concurrent/Future<",
            "*>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/sun/jersey/api/client/UniformInterfaceException;
        }
    .end annotation

    .line 2
    new-instance v0, Lcom/sun/jersey/client/impl/ClientRequestImpl;

    invoke-virtual {p0}, Lcom/sun/jersey/api/client/AsyncWebResource;->getURI()Ljava/net/URI;

    move-result-object v1

    const-string v2, "PUT"

    invoke-direct {v0, v1, v2, p1}, Lcom/sun/jersey/client/impl/ClientRequestImpl;-><init>(Ljava/net/URI;Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0, v0}, Lcom/sun/jersey/api/client/AsyncWebResource;->voidHandle(Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;

    move-result-object p1

    return-object p1
.end method

.method public queryParam(Ljava/lang/String;Ljava/lang/String;)Lcom/sun/jersey/api/client/AsyncWebResource;
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/sun/jersey/api/client/AsyncWebResource;->getUriBuilder()Ljavax/ws/rs/core/UriBuilder;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x1

    .line 6
    new-array v1, v1, [Ljava/lang/Object;

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    aput-object p2, v1, v2

    .line 10
    .line 11
    invoke-virtual {v0, p1, v1}, Ljavax/ws/rs/core/UriBuilder;->queryParam(Ljava/lang/String;[Ljava/lang/Object;)Ljavax/ws/rs/core/UriBuilder;

    .line 12
    .line 13
    .line 14
    new-instance p1, Lcom/sun/jersey/api/client/AsyncWebResource;

    .line 15
    .line 16
    invoke-direct {p1, p0, v0}, Lcom/sun/jersey/api/client/AsyncWebResource;-><init>(Lcom/sun/jersey/api/client/AsyncWebResource;Ljavax/ws/rs/core/UriBuilder;)V

    .line 17
    .line 18
    .line 19
    return-object p1
.end method

.method public queryParams(Ljavax/ws/rs/core/MultivaluedMap;)Lcom/sun/jersey/api/client/AsyncWebResource;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljavax/ws/rs/core/MultivaluedMap<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)",
            "Lcom/sun/jersey/api/client/AsyncWebResource;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/sun/jersey/api/client/AsyncWebResource;->getUriBuilder()Ljavax/ws/rs/core/UriBuilder;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    :cond_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_1

    .line 18
    .line 19
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    check-cast v1, Ljava/util/Map$Entry;

    .line 24
    .line 25
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    check-cast v2, Ljava/util/List;

    .line 30
    .line 31
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    if-eqz v3, :cond_0

    .line 40
    .line 41
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    check-cast v3, Ljava/lang/String;

    .line 46
    .line 47
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    check-cast v4, Ljava/lang/String;

    .line 52
    .line 53
    const/4 v5, 0x1

    .line 54
    new-array v5, v5, [Ljava/lang/Object;

    .line 55
    .line 56
    const/4 v6, 0x0

    .line 57
    aput-object v3, v5, v6

    .line 58
    .line 59
    invoke-virtual {v0, v4, v5}, Ljavax/ws/rs/core/UriBuilder;->queryParam(Ljava/lang/String;[Ljava/lang/Object;)Ljavax/ws/rs/core/UriBuilder;

    .line 60
    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_1
    new-instance p1, Lcom/sun/jersey/api/client/AsyncWebResource;

    .line 64
    .line 65
    invoke-direct {p1, p0, v0}, Lcom/sun/jersey/api/client/AsyncWebResource;-><init>(Lcom/sun/jersey/api/client/AsyncWebResource;Ljavax/ws/rs/core/UriBuilder;)V

    .line 66
    .line 67
    .line 68
    return-object p1
.end method

.method public setProperty(Ljava/lang/String;Ljava/lang/Object;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/sun/jersey/api/client/AsyncWebResource;->getProperties()Ljava/util/Map;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/api/client/AsyncWebResource;->u:Ljava/net/URI;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/net/URI;->toString()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public type(Ljava/lang/String;)Lcom/sun/jersey/api/client/AsyncWebResource$Builder;
    .locals 1

    .line 4
    invoke-virtual {p0}, Lcom/sun/jersey/api/client/AsyncWebResource;->getRequestBuilder()Lcom/sun/jersey/api/client/AsyncWebResource$Builder;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/sun/jersey/api/client/PartialRequestBuilder;->type(Ljava/lang/String;)Lcom/sun/jersey/api/client/RequestBuilder;

    move-result-object p1

    check-cast p1, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;

    return-object p1
.end method

.method public type(Ljavax/ws/rs/core/MediaType;)Lcom/sun/jersey/api/client/AsyncWebResource$Builder;
    .locals 1

    .line 3
    invoke-virtual {p0}, Lcom/sun/jersey/api/client/AsyncWebResource;->getRequestBuilder()Lcom/sun/jersey/api/client/AsyncWebResource$Builder;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/sun/jersey/api/client/PartialRequestBuilder;->type(Ljavax/ws/rs/core/MediaType;)Lcom/sun/jersey/api/client/RequestBuilder;

    move-result-object p1

    check-cast p1, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;

    return-object p1
.end method

.method public bridge synthetic type(Ljava/lang/String;)Lcom/sun/jersey/api/client/RequestBuilder;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/sun/jersey/api/client/AsyncWebResource;->type(Ljava/lang/String;)Lcom/sun/jersey/api/client/AsyncWebResource$Builder;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic type(Ljavax/ws/rs/core/MediaType;)Lcom/sun/jersey/api/client/RequestBuilder;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/sun/jersey/api/client/AsyncWebResource;->type(Ljavax/ws/rs/core/MediaType;)Lcom/sun/jersey/api/client/AsyncWebResource$Builder;

    move-result-object p1

    return-object p1
.end method

.method public uri(Ljava/net/URI;)Lcom/sun/jersey/api/client/AsyncWebResource;
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/sun/jersey/api/client/AsyncWebResource;->getUriBuilder()Ljavax/ws/rs/core/UriBuilder;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1}, Ljava/net/URI;->getRawPath()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-eqz v1, :cond_1

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-lez v2, :cond_1

    .line 16
    .line 17
    const-string v2, "/"

    .line 18
    .line 19
    invoke-virtual {v1, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    if-eqz v2, :cond_0

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljavax/ws/rs/core/UriBuilder;->replacePath(Ljava/lang/String;)Ljavax/ws/rs/core/UriBuilder;

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    invoke-virtual {v0, v1}, Ljavax/ws/rs/core/UriBuilder;->path(Ljava/lang/String;)Ljavax/ws/rs/core/UriBuilder;

    .line 30
    .line 31
    .line 32
    :cond_1
    :goto_0
    invoke-virtual {p1}, Ljava/net/URI;->getRawQuery()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    if-eqz p1, :cond_2

    .line 37
    .line 38
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    if-lez v1, :cond_2

    .line 43
    .line 44
    invoke-virtual {v0, p1}, Ljavax/ws/rs/core/UriBuilder;->replaceQuery(Ljava/lang/String;)Ljavax/ws/rs/core/UriBuilder;

    .line 45
    .line 46
    .line 47
    :cond_2
    new-instance p1, Lcom/sun/jersey/api/client/AsyncWebResource;

    .line 48
    .line 49
    invoke-direct {p1, p0, v0}, Lcom/sun/jersey/api/client/AsyncWebResource;-><init>(Lcom/sun/jersey/api/client/AsyncWebResource;Ljavax/ws/rs/core/UriBuilder;)V

    .line 50
    .line 51
    .line 52
    return-object p1
.end method
