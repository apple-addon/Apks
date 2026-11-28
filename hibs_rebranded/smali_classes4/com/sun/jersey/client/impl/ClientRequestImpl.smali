.class public final Lcom/sun/jersey/client/impl/ClientRequestImpl;
.super Lcom/sun/jersey/api/client/ClientRequest;
.source "SourceFile"

# interfaces
.implements Lcom/sun/jersey/api/client/ClientRequestAdapter;


# instance fields
.field private adapter:Lcom/sun/jersey/api/client/ClientRequestAdapter;

.field private entity:Ljava/lang/Object;

.field private final metadata:Ljavax/ws/rs/core/MultivaluedMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljavax/ws/rs/core/MultivaluedMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field private method:Ljava/lang/String;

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

.field private uri:Ljava/net/URI;


# direct methods
.method public constructor <init>(Ljava/net/URI;Ljava/lang/String;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, p2, v0, v0}, Lcom/sun/jersey/client/impl/ClientRequestImpl;-><init>(Ljava/net/URI;Ljava/lang/String;Ljava/lang/Object;Ljavax/ws/rs/core/MultivaluedMap;)V

    return-void
.end method

.method public constructor <init>(Ljava/net/URI;Ljava/lang/String;Ljava/lang/Object;)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, p3, v0}, Lcom/sun/jersey/client/impl/ClientRequestImpl;-><init>(Ljava/net/URI;Ljava/lang/String;Ljava/lang/Object;Ljavax/ws/rs/core/MultivaluedMap;)V

    return-void
.end method

.method public constructor <init>(Ljava/net/URI;Ljava/lang/String;Ljava/lang/Object;Ljavax/ws/rs/core/MultivaluedMap;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/net/URI;",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            "Ljavax/ws/rs/core/MultivaluedMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 3
    invoke-direct {p0}, Lcom/sun/jersey/api/client/ClientRequest;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/sun/jersey/client/impl/ClientRequestImpl;->uri:Ljava/net/URI;

    .line 5
    iput-object p2, p0, Lcom/sun/jersey/client/impl/ClientRequestImpl;->method:Ljava/lang/String;

    .line 6
    iput-object p3, p0, Lcom/sun/jersey/client/impl/ClientRequestImpl;->entity:Ljava/lang/Object;

    if-eqz p4, :cond_0

    goto :goto_0

    .line 7
    :cond_0
    new-instance p4, Lcom/sun/jersey/core/header/OutBoundHeaders;

    invoke-direct {p4}, Lcom/sun/jersey/core/header/OutBoundHeaders;-><init>()V

    :goto_0
    iput-object p4, p0, Lcom/sun/jersey/client/impl/ClientRequestImpl;->metadata:Ljavax/ws/rs/core/MultivaluedMap;

    .line 8
    iput-object p0, p0, Lcom/sun/jersey/client/impl/ClientRequestImpl;->adapter:Lcom/sun/jersey/api/client/ClientRequestAdapter;

    return-void
.end method

.method private static clone(Ljavax/ws/rs/core/MultivaluedMap;)Ljavax/ws/rs/core/MultivaluedMap;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljavax/ws/rs/core/MultivaluedMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)",
            "Ljavax/ws/rs/core/MultivaluedMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 3
    new-instance v0, Lcom/sun/jersey/core/header/OutBoundHeaders;

    invoke-direct {v0}, Lcom/sun/jersey/core/header/OutBoundHeaders;-><init>()V

    .line 4
    invoke-interface {p0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object p0

    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map$Entry;

    .line 5
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v2

    new-instance v3, Ljava/util/ArrayList;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Collection;

    invoke-direct {v3, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    invoke-interface {v0, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_0
    return-object v0
.end method


# virtual methods
.method public adapt(Lcom/sun/jersey/api/client/ClientRequest;Ljava/io/OutputStream;)Ljava/io/OutputStream;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    return-object p2
.end method

.method public clone()Lcom/sun/jersey/api/client/ClientRequest;
    .locals 5

    .line 2
    new-instance v0, Lcom/sun/jersey/client/impl/ClientRequestImpl;

    iget-object v1, p0, Lcom/sun/jersey/client/impl/ClientRequestImpl;->uri:Ljava/net/URI;

    iget-object v2, p0, Lcom/sun/jersey/client/impl/ClientRequestImpl;->method:Ljava/lang/String;

    iget-object v3, p0, Lcom/sun/jersey/client/impl/ClientRequestImpl;->entity:Ljava/lang/Object;

    iget-object v4, p0, Lcom/sun/jersey/client/impl/ClientRequestImpl;->metadata:Ljavax/ws/rs/core/MultivaluedMap;

    invoke-static {v4}, Lcom/sun/jersey/client/impl/ClientRequestImpl;->clone(Ljavax/ws/rs/core/MultivaluedMap;)Ljavax/ws/rs/core/MultivaluedMap;

    move-result-object v4

    invoke-direct {v0, v1, v2, v3, v4}, Lcom/sun/jersey/client/impl/ClientRequestImpl;-><init>(Ljava/net/URI;Ljava/lang/String;Ljava/lang/Object;Ljavax/ws/rs/core/MultivaluedMap;)V

    return-object v0
.end method

.method public bridge synthetic clone()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/CloneNotSupportedException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/sun/jersey/client/impl/ClientRequestImpl;->clone()Lcom/sun/jersey/api/client/ClientRequest;

    move-result-object v0

    return-object v0
.end method

.method public getAdapter()Lcom/sun/jersey/api/client/ClientRequestAdapter;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/client/impl/ClientRequestImpl;->adapter:Lcom/sun/jersey/api/client/ClientRequestAdapter;

    .line 2
    .line 3
    return-object v0
.end method

.method public getEntity()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/client/impl/ClientRequestImpl;->entity:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public getHeaders()Ljavax/ws/rs/core/MultivaluedMap;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljavax/ws/rs/core/MultivaluedMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/client/impl/ClientRequestImpl;->metadata:Ljavax/ws/rs/core/MultivaluedMap;

    .line 2
    .line 3
    return-object v0
.end method

.method public getMetadata()Ljavax/ws/rs/core/MultivaluedMap;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljavax/ws/rs/core/MultivaluedMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/sun/jersey/client/impl/ClientRequestImpl;->getHeaders()Ljavax/ws/rs/core/MultivaluedMap;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public getMethod()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/client/impl/ClientRequestImpl;->method:Ljava/lang/String;

    .line 2
    .line 3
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
    iget-object v0, p0, Lcom/sun/jersey/client/impl/ClientRequestImpl;->properties:Ljava/util/Map;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/util/HashMap;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/sun/jersey/client/impl/ClientRequestImpl;->properties:Ljava/util/Map;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/sun/jersey/client/impl/ClientRequestImpl;->properties:Ljava/util/Map;

    .line 13
    .line 14
    return-object v0
.end method

.method public getURI()Ljava/net/URI;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/client/impl/ClientRequestImpl;->uri:Ljava/net/URI;

    .line 2
    .line 3
    return-object v0
.end method

.method public setAdapter(Lcom/sun/jersey/api/client/ClientRequestAdapter;)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    move-object p1, p0

    .line 5
    :goto_0
    iput-object p1, p0, Lcom/sun/jersey/client/impl/ClientRequestImpl;->adapter:Lcom/sun/jersey/api/client/ClientRequestAdapter;

    .line 6
    .line 7
    return-void
.end method

.method public setEntity(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/sun/jersey/client/impl/ClientRequestImpl;->entity:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public setMethod(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/sun/jersey/client/impl/ClientRequestImpl;->method:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setProperties(Ljava/util/Map;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/sun/jersey/client/impl/ClientRequestImpl;->properties:Ljava/util/Map;

    .line 2
    .line 3
    return-void
.end method

.method public setURI(Ljava/net/URI;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/sun/jersey/client/impl/ClientRequestImpl;->uri:Ljava/net/URI;

    .line 2
    .line 3
    return-void
.end method
