.class public final Lcom/sun/jersey/api/client/AsyncWebResource$Builder;
.super Lcom/sun/jersey/api/client/PartialRequestBuilder;
.source "SourceFile"

# interfaces
.implements Lcom/sun/jersey/api/client/AsyncUniformInterface;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/sun/jersey/api/client/AsyncWebResource;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "Builder"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/sun/jersey/api/client/PartialRequestBuilder<",
        "Lcom/sun/jersey/api/client/AsyncWebResource$Builder;",
        ">;",
        "Lcom/sun/jersey/api/client/AsyncUniformInterface;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/sun/jersey/api/client/AsyncWebResource;


# direct methods
.method private constructor <init>(Lcom/sun/jersey/api/client/AsyncWebResource;)V
    .locals 0

    .line 2
    iput-object p1, p0, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;->this$0:Lcom/sun/jersey/api/client/AsyncWebResource;

    invoke-direct {p0}, Lcom/sun/jersey/api/client/PartialRequestBuilder;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/sun/jersey/api/client/AsyncWebResource;Lcom/sun/jersey/api/client/AsyncWebResource$1;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;-><init>(Lcom/sun/jersey/api/client/AsyncWebResource;)V

    return-void
.end method

.method private build(Ljava/lang/String;)Lcom/sun/jersey/api/client/ClientRequest;
    .locals 4

    .line 1
    new-instance v0, Lcom/sun/jersey/client/impl/ClientRequestImpl;

    iget-object v1, p0, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;->this$0:Lcom/sun/jersey/api/client/AsyncWebResource;

    invoke-static {v1}, Lcom/sun/jersey/api/client/AsyncWebResource;->access$100(Lcom/sun/jersey/api/client/AsyncWebResource;)Ljava/net/URI;

    move-result-object v1

    iget-object v2, p0, Lcom/sun/jersey/api/client/PartialRequestBuilder;->entity:Ljava/lang/Object;

    iget-object v3, p0, Lcom/sun/jersey/api/client/PartialRequestBuilder;->metadata:Ljavax/ws/rs/core/MultivaluedMap;

    invoke-direct {v0, v1, p1, v2, v3}, Lcom/sun/jersey/client/impl/ClientRequestImpl;-><init>(Ljava/net/URI;Ljava/lang/String;Ljava/lang/Object;Ljavax/ws/rs/core/MultivaluedMap;)V

    const/4 p1, 0x0

    .line 2
    iput-object p1, p0, Lcom/sun/jersey/api/client/PartialRequestBuilder;->entity:Ljava/lang/Object;

    .line 3
    iput-object p1, p0, Lcom/sun/jersey/api/client/PartialRequestBuilder;->metadata:Ljavax/ws/rs/core/MultivaluedMap;

    return-object v0
.end method

.method private build(Ljava/lang/String;Ljava/lang/Object;)Lcom/sun/jersey/api/client/ClientRequest;
    .locals 3

    .line 4
    new-instance v0, Lcom/sun/jersey/client/impl/ClientRequestImpl;

    iget-object v1, p0, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;->this$0:Lcom/sun/jersey/api/client/AsyncWebResource;

    invoke-static {v1}, Lcom/sun/jersey/api/client/AsyncWebResource;->access$100(Lcom/sun/jersey/api/client/AsyncWebResource;)Ljava/net/URI;

    move-result-object v1

    iget-object v2, p0, Lcom/sun/jersey/api/client/PartialRequestBuilder;->metadata:Ljavax/ws/rs/core/MultivaluedMap;

    invoke-direct {v0, v1, p1, p2, v2}, Lcom/sun/jersey/client/impl/ClientRequestImpl;-><init>(Ljava/net/URI;Ljava/lang/String;Ljava/lang/Object;Ljavax/ws/rs/core/MultivaluedMap;)V

    const/4 p1, 0x0

    .line 5
    iput-object p1, p0, Lcom/sun/jersey/api/client/PartialRequestBuilder;->entity:Ljava/lang/Object;

    .line 6
    iput-object p1, p0, Lcom/sun/jersey/api/client/PartialRequestBuilder;->metadata:Ljavax/ws/rs/core/MultivaluedMap;

    return-object v0
.end method


# virtual methods
.method public delete()Ljava/util/concurrent/Future;
    .locals 2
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
    iget-object v0, p0, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;->this$0:Lcom/sun/jersey/api/client/AsyncWebResource;

    const-string v1, "DELETE"

    invoke-direct {p0, v1}, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;->build(Ljava/lang/String;)Lcom/sun/jersey/api/client/ClientRequest;

    move-result-object v1

    invoke-static {v0, v1}, Lcom/sun/jersey/api/client/AsyncWebResource;->access$500(Lcom/sun/jersey/api/client/AsyncWebResource;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;

    move-result-object v0

    return-object v0
.end method

.method public delete(Lcom/sun/jersey/api/client/GenericType;)Ljava/util/concurrent/Future;
    .locals 2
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
    iget-object v0, p0, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;->this$0:Lcom/sun/jersey/api/client/AsyncWebResource;

    const-string v1, "DELETE"

    invoke-direct {p0, v1}, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;->build(Ljava/lang/String;)Lcom/sun/jersey/api/client/ClientRequest;

    move-result-object v1

    invoke-static {v0, p1, v1}, Lcom/sun/jersey/api/client/AsyncWebResource;->access$400(Lcom/sun/jersey/api/client/AsyncWebResource;Lcom/sun/jersey/api/client/GenericType;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;

    move-result-object p1

    return-object p1
.end method

.method public delete(Lcom/sun/jersey/api/client/GenericType;Ljava/lang/Object;)Ljava/util/concurrent/Future;
    .locals 2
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
    iget-object v0, p0, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;->this$0:Lcom/sun/jersey/api/client/AsyncWebResource;

    const-string v1, "DELETE"

    invoke-direct {p0, v1, p2}, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;->build(Ljava/lang/String;Ljava/lang/Object;)Lcom/sun/jersey/api/client/ClientRequest;

    move-result-object p2

    invoke-static {v0, p1, p2}, Lcom/sun/jersey/api/client/AsyncWebResource;->access$400(Lcom/sun/jersey/api/client/AsyncWebResource;Lcom/sun/jersey/api/client/GenericType;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;

    move-result-object p1

    return-object p1
.end method

.method public delete(Lcom/sun/jersey/api/client/async/ITypeListener;)Ljava/util/concurrent/Future;
    .locals 2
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
    iget-object v0, p0, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;->this$0:Lcom/sun/jersey/api/client/AsyncWebResource;

    const-string v1, "DELETE"

    invoke-direct {p0, v1}, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;->build(Ljava/lang/String;)Lcom/sun/jersey/api/client/ClientRequest;

    move-result-object v1

    invoke-static {v0, p1, v1}, Lcom/sun/jersey/api/client/AsyncWebResource;->access$300(Lcom/sun/jersey/api/client/AsyncWebResource;Lcom/sun/jersey/api/client/async/ITypeListener;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;

    move-result-object p1

    return-object p1
.end method

.method public delete(Lcom/sun/jersey/api/client/async/ITypeListener;Ljava/lang/Object;)Ljava/util/concurrent/Future;
    .locals 2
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
    iget-object v0, p0, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;->this$0:Lcom/sun/jersey/api/client/AsyncWebResource;

    const-string v1, "DELETE"

    invoke-direct {p0, v1, p2}, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;->build(Ljava/lang/String;Ljava/lang/Object;)Lcom/sun/jersey/api/client/ClientRequest;

    move-result-object p2

    invoke-static {v0, p1, p2}, Lcom/sun/jersey/api/client/AsyncWebResource;->access$300(Lcom/sun/jersey/api/client/AsyncWebResource;Lcom/sun/jersey/api/client/async/ITypeListener;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;

    move-result-object p1

    return-object p1
.end method

.method public delete(Ljava/lang/Class;)Ljava/util/concurrent/Future;
    .locals 2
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
    iget-object v0, p0, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;->this$0:Lcom/sun/jersey/api/client/AsyncWebResource;

    const-string v1, "DELETE"

    invoke-direct {p0, v1}, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;->build(Ljava/lang/String;)Lcom/sun/jersey/api/client/ClientRequest;

    move-result-object v1

    invoke-static {v0, p1, v1}, Lcom/sun/jersey/api/client/AsyncWebResource;->access$200(Lcom/sun/jersey/api/client/AsyncWebResource;Ljava/lang/Class;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;

    move-result-object p1

    return-object p1
.end method

.method public delete(Ljava/lang/Class;Ljava/lang/Object;)Ljava/util/concurrent/Future;
    .locals 2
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
    iget-object v0, p0, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;->this$0:Lcom/sun/jersey/api/client/AsyncWebResource;

    const-string v1, "DELETE"

    invoke-direct {p0, v1, p2}, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;->build(Ljava/lang/String;Ljava/lang/Object;)Lcom/sun/jersey/api/client/ClientRequest;

    move-result-object p2

    invoke-static {v0, p1, p2}, Lcom/sun/jersey/api/client/AsyncWebResource;->access$200(Lcom/sun/jersey/api/client/AsyncWebResource;Ljava/lang/Class;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;

    move-result-object p1

    return-object p1
.end method

.method public delete(Ljava/lang/Object;)Ljava/util/concurrent/Future;
    .locals 2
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
    iget-object v0, p0, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;->this$0:Lcom/sun/jersey/api/client/AsyncWebResource;

    const-string v1, "DELETE"

    invoke-direct {p0, v1, p1}, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;->build(Ljava/lang/String;Ljava/lang/Object;)Lcom/sun/jersey/api/client/ClientRequest;

    move-result-object p1

    invoke-static {v0, p1}, Lcom/sun/jersey/api/client/AsyncWebResource;->access$500(Lcom/sun/jersey/api/client/AsyncWebResource;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;

    move-result-object p1

    return-object p1
.end method

.method public get(Lcom/sun/jersey/api/client/GenericType;)Ljava/util/concurrent/Future;
    .locals 2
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
    iget-object v0, p0, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;->this$0:Lcom/sun/jersey/api/client/AsyncWebResource;

    const-string v1, "GET"

    invoke-direct {p0, v1}, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;->build(Ljava/lang/String;)Lcom/sun/jersey/api/client/ClientRequest;

    move-result-object v1

    invoke-static {v0, p1, v1}, Lcom/sun/jersey/api/client/AsyncWebResource;->access$400(Lcom/sun/jersey/api/client/AsyncWebResource;Lcom/sun/jersey/api/client/GenericType;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;

    move-result-object p1

    return-object p1
.end method

.method public get(Lcom/sun/jersey/api/client/async/ITypeListener;)Ljava/util/concurrent/Future;
    .locals 2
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
    iget-object v0, p0, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;->this$0:Lcom/sun/jersey/api/client/AsyncWebResource;

    const-string v1, "GET"

    invoke-direct {p0, v1}, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;->build(Ljava/lang/String;)Lcom/sun/jersey/api/client/ClientRequest;

    move-result-object v1

    invoke-static {v0, p1, v1}, Lcom/sun/jersey/api/client/AsyncWebResource;->access$300(Lcom/sun/jersey/api/client/AsyncWebResource;Lcom/sun/jersey/api/client/async/ITypeListener;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;

    move-result-object p1

    return-object p1
.end method

.method public get(Ljava/lang/Class;)Ljava/util/concurrent/Future;
    .locals 2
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
    iget-object v0, p0, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;->this$0:Lcom/sun/jersey/api/client/AsyncWebResource;

    const-string v1, "GET"

    invoke-direct {p0, v1}, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;->build(Ljava/lang/String;)Lcom/sun/jersey/api/client/ClientRequest;

    move-result-object v1

    invoke-static {v0, p1, v1}, Lcom/sun/jersey/api/client/AsyncWebResource;->access$200(Lcom/sun/jersey/api/client/AsyncWebResource;Ljava/lang/Class;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;

    move-result-object p1

    return-object p1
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
    iget-object v0, p0, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;->this$0:Lcom/sun/jersey/api/client/AsyncWebResource;

    const-string v1, "HEAD"

    invoke-direct {p0, v1}, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;->build(Ljava/lang/String;)Lcom/sun/jersey/api/client/ClientRequest;

    move-result-object v1

    const-class v2, Lcom/sun/jersey/api/client/ClientResponse;

    invoke-static {v0, v2, v1}, Lcom/sun/jersey/api/client/AsyncWebResource;->access$200(Lcom/sun/jersey/api/client/AsyncWebResource;Ljava/lang/Class;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;

    move-result-object v0

    return-object v0
.end method

.method public head(Lcom/sun/jersey/api/client/async/ITypeListener;)Ljava/util/concurrent/Future;
    .locals 2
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
    iget-object v0, p0, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;->this$0:Lcom/sun/jersey/api/client/AsyncWebResource;

    const-string v1, "HEAD"

    invoke-direct {p0, v1}, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;->build(Ljava/lang/String;)Lcom/sun/jersey/api/client/ClientRequest;

    move-result-object v1

    invoke-static {v0, p1, v1}, Lcom/sun/jersey/api/client/AsyncWebResource;->access$300(Lcom/sun/jersey/api/client/AsyncWebResource;Lcom/sun/jersey/api/client/async/ITypeListener;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;

    move-result-object p1

    return-object p1
.end method

.method public method(Ljava/lang/String;)Ljava/util/concurrent/Future;
    .locals 1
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
    iget-object v0, p0, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;->this$0:Lcom/sun/jersey/api/client/AsyncWebResource;

    invoke-direct {p0, p1}, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;->build(Ljava/lang/String;)Lcom/sun/jersey/api/client/ClientRequest;

    move-result-object p1

    invoke-static {v0, p1}, Lcom/sun/jersey/api/client/AsyncWebResource;->access$500(Lcom/sun/jersey/api/client/AsyncWebResource;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;

    move-result-object p1

    return-object p1
.end method

.method public method(Ljava/lang/String;Lcom/sun/jersey/api/client/GenericType;)Ljava/util/concurrent/Future;
    .locals 1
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
    iget-object v0, p0, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;->this$0:Lcom/sun/jersey/api/client/AsyncWebResource;

    invoke-direct {p0, p1}, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;->build(Ljava/lang/String;)Lcom/sun/jersey/api/client/ClientRequest;

    move-result-object p1

    invoke-static {v0, p2, p1}, Lcom/sun/jersey/api/client/AsyncWebResource;->access$400(Lcom/sun/jersey/api/client/AsyncWebResource;Lcom/sun/jersey/api/client/GenericType;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;

    move-result-object p1

    return-object p1
.end method

.method public method(Ljava/lang/String;Lcom/sun/jersey/api/client/GenericType;Ljava/lang/Object;)Ljava/util/concurrent/Future;
    .locals 1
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
    iget-object v0, p0, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;->this$0:Lcom/sun/jersey/api/client/AsyncWebResource;

    invoke-direct {p0, p1, p3}, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;->build(Ljava/lang/String;Ljava/lang/Object;)Lcom/sun/jersey/api/client/ClientRequest;

    move-result-object p1

    invoke-static {v0, p2, p1}, Lcom/sun/jersey/api/client/AsyncWebResource;->access$400(Lcom/sun/jersey/api/client/AsyncWebResource;Lcom/sun/jersey/api/client/GenericType;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;

    move-result-object p1

    return-object p1
.end method

.method public method(Ljava/lang/String;Lcom/sun/jersey/api/client/async/ITypeListener;)Ljava/util/concurrent/Future;
    .locals 1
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
    iget-object v0, p0, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;->this$0:Lcom/sun/jersey/api/client/AsyncWebResource;

    invoke-direct {p0, p1}, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;->build(Ljava/lang/String;)Lcom/sun/jersey/api/client/ClientRequest;

    move-result-object p1

    invoke-static {v0, p2, p1}, Lcom/sun/jersey/api/client/AsyncWebResource;->access$300(Lcom/sun/jersey/api/client/AsyncWebResource;Lcom/sun/jersey/api/client/async/ITypeListener;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;

    move-result-object p1

    return-object p1
.end method

.method public method(Ljava/lang/String;Lcom/sun/jersey/api/client/async/ITypeListener;Ljava/lang/Object;)Ljava/util/concurrent/Future;
    .locals 1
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
    iget-object v0, p0, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;->this$0:Lcom/sun/jersey/api/client/AsyncWebResource;

    invoke-direct {p0, p1, p3}, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;->build(Ljava/lang/String;Ljava/lang/Object;)Lcom/sun/jersey/api/client/ClientRequest;

    move-result-object p1

    invoke-static {v0, p2, p1}, Lcom/sun/jersey/api/client/AsyncWebResource;->access$300(Lcom/sun/jersey/api/client/AsyncWebResource;Lcom/sun/jersey/api/client/async/ITypeListener;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;

    move-result-object p1

    return-object p1
.end method

.method public method(Ljava/lang/String;Ljava/lang/Class;)Ljava/util/concurrent/Future;
    .locals 1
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
    iget-object v0, p0, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;->this$0:Lcom/sun/jersey/api/client/AsyncWebResource;

    invoke-direct {p0, p1}, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;->build(Ljava/lang/String;)Lcom/sun/jersey/api/client/ClientRequest;

    move-result-object p1

    invoke-static {v0, p2, p1}, Lcom/sun/jersey/api/client/AsyncWebResource;->access$200(Lcom/sun/jersey/api/client/AsyncWebResource;Ljava/lang/Class;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;

    move-result-object p1

    return-object p1
.end method

.method public method(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Object;)Ljava/util/concurrent/Future;
    .locals 1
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
    iget-object v0, p0, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;->this$0:Lcom/sun/jersey/api/client/AsyncWebResource;

    invoke-direct {p0, p1, p3}, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;->build(Ljava/lang/String;Ljava/lang/Object;)Lcom/sun/jersey/api/client/ClientRequest;

    move-result-object p1

    invoke-static {v0, p2, p1}, Lcom/sun/jersey/api/client/AsyncWebResource;->access$200(Lcom/sun/jersey/api/client/AsyncWebResource;Ljava/lang/Class;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;

    move-result-object p1

    return-object p1
.end method

.method public method(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/concurrent/Future;
    .locals 1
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
    iget-object v0, p0, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;->this$0:Lcom/sun/jersey/api/client/AsyncWebResource;

    invoke-direct {p0, p1, p2}, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;->build(Ljava/lang/String;Ljava/lang/Object;)Lcom/sun/jersey/api/client/ClientRequest;

    move-result-object p1

    invoke-static {v0, p1}, Lcom/sun/jersey/api/client/AsyncWebResource;->access$500(Lcom/sun/jersey/api/client/AsyncWebResource;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;

    move-result-object p1

    return-object p1
.end method

.method public options(Lcom/sun/jersey/api/client/GenericType;)Ljava/util/concurrent/Future;
    .locals 2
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
    iget-object v0, p0, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;->this$0:Lcom/sun/jersey/api/client/AsyncWebResource;

    const-string v1, "OPTIONS"

    invoke-direct {p0, v1}, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;->build(Ljava/lang/String;)Lcom/sun/jersey/api/client/ClientRequest;

    move-result-object v1

    invoke-static {v0, p1, v1}, Lcom/sun/jersey/api/client/AsyncWebResource;->access$400(Lcom/sun/jersey/api/client/AsyncWebResource;Lcom/sun/jersey/api/client/GenericType;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;

    move-result-object p1

    return-object p1
.end method

.method public options(Lcom/sun/jersey/api/client/async/ITypeListener;)Ljava/util/concurrent/Future;
    .locals 2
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
    iget-object v0, p0, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;->this$0:Lcom/sun/jersey/api/client/AsyncWebResource;

    const-string v1, "OPTIONS"

    invoke-direct {p0, v1}, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;->build(Ljava/lang/String;)Lcom/sun/jersey/api/client/ClientRequest;

    move-result-object v1

    invoke-static {v0, p1, v1}, Lcom/sun/jersey/api/client/AsyncWebResource;->access$300(Lcom/sun/jersey/api/client/AsyncWebResource;Lcom/sun/jersey/api/client/async/ITypeListener;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;

    move-result-object p1

    return-object p1
.end method

.method public options(Ljava/lang/Class;)Ljava/util/concurrent/Future;
    .locals 2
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
    iget-object v0, p0, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;->this$0:Lcom/sun/jersey/api/client/AsyncWebResource;

    const-string v1, "OPTIONS"

    invoke-direct {p0, v1}, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;->build(Ljava/lang/String;)Lcom/sun/jersey/api/client/ClientRequest;

    move-result-object v1

    invoke-static {v0, p1, v1}, Lcom/sun/jersey/api/client/AsyncWebResource;->access$200(Lcom/sun/jersey/api/client/AsyncWebResource;Ljava/lang/Class;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;

    move-result-object p1

    return-object p1
.end method

.method public post()Ljava/util/concurrent/Future;
    .locals 2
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
    iget-object v0, p0, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;->this$0:Lcom/sun/jersey/api/client/AsyncWebResource;

    const-string v1, "POST"

    invoke-direct {p0, v1}, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;->build(Ljava/lang/String;)Lcom/sun/jersey/api/client/ClientRequest;

    move-result-object v1

    invoke-static {v0, v1}, Lcom/sun/jersey/api/client/AsyncWebResource;->access$500(Lcom/sun/jersey/api/client/AsyncWebResource;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;

    move-result-object v0

    return-object v0
.end method

.method public post(Lcom/sun/jersey/api/client/GenericType;)Ljava/util/concurrent/Future;
    .locals 2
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
    iget-object v0, p0, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;->this$0:Lcom/sun/jersey/api/client/AsyncWebResource;

    const-string v1, "POST"

    invoke-direct {p0, v1}, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;->build(Ljava/lang/String;)Lcom/sun/jersey/api/client/ClientRequest;

    move-result-object v1

    invoke-static {v0, p1, v1}, Lcom/sun/jersey/api/client/AsyncWebResource;->access$400(Lcom/sun/jersey/api/client/AsyncWebResource;Lcom/sun/jersey/api/client/GenericType;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;

    move-result-object p1

    return-object p1
.end method

.method public post(Lcom/sun/jersey/api/client/GenericType;Ljava/lang/Object;)Ljava/util/concurrent/Future;
    .locals 2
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
    iget-object v0, p0, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;->this$0:Lcom/sun/jersey/api/client/AsyncWebResource;

    const-string v1, "POST"

    invoke-direct {p0, v1, p2}, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;->build(Ljava/lang/String;Ljava/lang/Object;)Lcom/sun/jersey/api/client/ClientRequest;

    move-result-object p2

    invoke-static {v0, p1, p2}, Lcom/sun/jersey/api/client/AsyncWebResource;->access$400(Lcom/sun/jersey/api/client/AsyncWebResource;Lcom/sun/jersey/api/client/GenericType;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;

    move-result-object p1

    return-object p1
.end method

.method public post(Lcom/sun/jersey/api/client/async/ITypeListener;)Ljava/util/concurrent/Future;
    .locals 2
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
    iget-object v0, p0, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;->this$0:Lcom/sun/jersey/api/client/AsyncWebResource;

    const-string v1, "POST"

    invoke-direct {p0, v1}, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;->build(Ljava/lang/String;)Lcom/sun/jersey/api/client/ClientRequest;

    move-result-object v1

    invoke-static {v0, p1, v1}, Lcom/sun/jersey/api/client/AsyncWebResource;->access$300(Lcom/sun/jersey/api/client/AsyncWebResource;Lcom/sun/jersey/api/client/async/ITypeListener;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;

    move-result-object p1

    return-object p1
.end method

.method public post(Lcom/sun/jersey/api/client/async/ITypeListener;Ljava/lang/Object;)Ljava/util/concurrent/Future;
    .locals 2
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
    iget-object v0, p0, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;->this$0:Lcom/sun/jersey/api/client/AsyncWebResource;

    const-string v1, "POST"

    invoke-direct {p0, v1, p2}, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;->build(Ljava/lang/String;Ljava/lang/Object;)Lcom/sun/jersey/api/client/ClientRequest;

    move-result-object p2

    invoke-static {v0, p1, p2}, Lcom/sun/jersey/api/client/AsyncWebResource;->access$300(Lcom/sun/jersey/api/client/AsyncWebResource;Lcom/sun/jersey/api/client/async/ITypeListener;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;

    move-result-object p1

    return-object p1
.end method

.method public post(Ljava/lang/Class;)Ljava/util/concurrent/Future;
    .locals 2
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
    iget-object v0, p0, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;->this$0:Lcom/sun/jersey/api/client/AsyncWebResource;

    const-string v1, "POST"

    invoke-direct {p0, v1}, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;->build(Ljava/lang/String;)Lcom/sun/jersey/api/client/ClientRequest;

    move-result-object v1

    invoke-static {v0, p1, v1}, Lcom/sun/jersey/api/client/AsyncWebResource;->access$200(Lcom/sun/jersey/api/client/AsyncWebResource;Ljava/lang/Class;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;

    move-result-object p1

    return-object p1
.end method

.method public post(Ljava/lang/Class;Ljava/lang/Object;)Ljava/util/concurrent/Future;
    .locals 2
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
    iget-object v0, p0, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;->this$0:Lcom/sun/jersey/api/client/AsyncWebResource;

    const-string v1, "POST"

    invoke-direct {p0, v1, p2}, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;->build(Ljava/lang/String;Ljava/lang/Object;)Lcom/sun/jersey/api/client/ClientRequest;

    move-result-object p2

    invoke-static {v0, p1, p2}, Lcom/sun/jersey/api/client/AsyncWebResource;->access$200(Lcom/sun/jersey/api/client/AsyncWebResource;Ljava/lang/Class;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;

    move-result-object p1

    return-object p1
.end method

.method public post(Ljava/lang/Object;)Ljava/util/concurrent/Future;
    .locals 2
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
    iget-object v0, p0, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;->this$0:Lcom/sun/jersey/api/client/AsyncWebResource;

    const-string v1, "POST"

    invoke-direct {p0, v1, p1}, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;->build(Ljava/lang/String;Ljava/lang/Object;)Lcom/sun/jersey/api/client/ClientRequest;

    move-result-object p1

    invoke-static {v0, p1}, Lcom/sun/jersey/api/client/AsyncWebResource;->access$500(Lcom/sun/jersey/api/client/AsyncWebResource;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;

    move-result-object p1

    return-object p1
.end method

.method public put()Ljava/util/concurrent/Future;
    .locals 2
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
    iget-object v0, p0, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;->this$0:Lcom/sun/jersey/api/client/AsyncWebResource;

    const-string v1, "PUT"

    invoke-direct {p0, v1}, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;->build(Ljava/lang/String;)Lcom/sun/jersey/api/client/ClientRequest;

    move-result-object v1

    invoke-static {v0, v1}, Lcom/sun/jersey/api/client/AsyncWebResource;->access$500(Lcom/sun/jersey/api/client/AsyncWebResource;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;

    move-result-object v0

    return-object v0
.end method

.method public put(Lcom/sun/jersey/api/client/GenericType;)Ljava/util/concurrent/Future;
    .locals 2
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
    iget-object v0, p0, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;->this$0:Lcom/sun/jersey/api/client/AsyncWebResource;

    const-string v1, "PUT"

    invoke-direct {p0, v1}, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;->build(Ljava/lang/String;)Lcom/sun/jersey/api/client/ClientRequest;

    move-result-object v1

    invoke-static {v0, p1, v1}, Lcom/sun/jersey/api/client/AsyncWebResource;->access$400(Lcom/sun/jersey/api/client/AsyncWebResource;Lcom/sun/jersey/api/client/GenericType;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;

    move-result-object p1

    return-object p1
.end method

.method public put(Lcom/sun/jersey/api/client/GenericType;Ljava/lang/Object;)Ljava/util/concurrent/Future;
    .locals 2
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
    iget-object v0, p0, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;->this$0:Lcom/sun/jersey/api/client/AsyncWebResource;

    const-string v1, "PUT"

    invoke-direct {p0, v1, p2}, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;->build(Ljava/lang/String;Ljava/lang/Object;)Lcom/sun/jersey/api/client/ClientRequest;

    move-result-object p2

    invoke-static {v0, p1, p2}, Lcom/sun/jersey/api/client/AsyncWebResource;->access$400(Lcom/sun/jersey/api/client/AsyncWebResource;Lcom/sun/jersey/api/client/GenericType;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;

    move-result-object p1

    return-object p1
.end method

.method public put(Lcom/sun/jersey/api/client/async/ITypeListener;)Ljava/util/concurrent/Future;
    .locals 2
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
    iget-object v0, p0, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;->this$0:Lcom/sun/jersey/api/client/AsyncWebResource;

    const-string v1, "PUT"

    invoke-direct {p0, v1}, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;->build(Ljava/lang/String;)Lcom/sun/jersey/api/client/ClientRequest;

    move-result-object v1

    invoke-static {v0, p1, v1}, Lcom/sun/jersey/api/client/AsyncWebResource;->access$300(Lcom/sun/jersey/api/client/AsyncWebResource;Lcom/sun/jersey/api/client/async/ITypeListener;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;

    move-result-object p1

    return-object p1
.end method

.method public put(Lcom/sun/jersey/api/client/async/ITypeListener;Ljava/lang/Object;)Ljava/util/concurrent/Future;
    .locals 2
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
    iget-object v0, p0, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;->this$0:Lcom/sun/jersey/api/client/AsyncWebResource;

    const-string v1, "PUT"

    invoke-direct {p0, v1, p2}, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;->build(Ljava/lang/String;Ljava/lang/Object;)Lcom/sun/jersey/api/client/ClientRequest;

    move-result-object p2

    invoke-static {v0, p1, p2}, Lcom/sun/jersey/api/client/AsyncWebResource;->access$300(Lcom/sun/jersey/api/client/AsyncWebResource;Lcom/sun/jersey/api/client/async/ITypeListener;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;

    move-result-object p1

    return-object p1
.end method

.method public put(Ljava/lang/Class;)Ljava/util/concurrent/Future;
    .locals 2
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
    iget-object v0, p0, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;->this$0:Lcom/sun/jersey/api/client/AsyncWebResource;

    const-string v1, "PUT"

    invoke-direct {p0, v1}, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;->build(Ljava/lang/String;)Lcom/sun/jersey/api/client/ClientRequest;

    move-result-object v1

    invoke-static {v0, p1, v1}, Lcom/sun/jersey/api/client/AsyncWebResource;->access$200(Lcom/sun/jersey/api/client/AsyncWebResource;Ljava/lang/Class;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;

    move-result-object p1

    return-object p1
.end method

.method public put(Ljava/lang/Class;Ljava/lang/Object;)Ljava/util/concurrent/Future;
    .locals 2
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
    iget-object v0, p0, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;->this$0:Lcom/sun/jersey/api/client/AsyncWebResource;

    const-string v1, "PUT"

    invoke-direct {p0, v1, p2}, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;->build(Ljava/lang/String;Ljava/lang/Object;)Lcom/sun/jersey/api/client/ClientRequest;

    move-result-object p2

    invoke-static {v0, p1, p2}, Lcom/sun/jersey/api/client/AsyncWebResource;->access$200(Lcom/sun/jersey/api/client/AsyncWebResource;Ljava/lang/Class;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;

    move-result-object p1

    return-object p1
.end method

.method public put(Ljava/lang/Object;)Ljava/util/concurrent/Future;
    .locals 2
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
    iget-object v0, p0, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;->this$0:Lcom/sun/jersey/api/client/AsyncWebResource;

    const-string v1, "PUT"

    invoke-direct {p0, v1, p1}, Lcom/sun/jersey/api/client/AsyncWebResource$Builder;->build(Ljava/lang/String;Ljava/lang/Object;)Lcom/sun/jersey/api/client/ClientRequest;

    move-result-object p1

    invoke-static {v0, p1}, Lcom/sun/jersey/api/client/AsyncWebResource;->access$500(Lcom/sun/jersey/api/client/AsyncWebResource;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;

    move-result-object p1

    return-object p1
.end method
