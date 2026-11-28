.class Lcom/sun/jersey/api/client/AsyncWebResource$3;
.super Lcom/sun/jersey/client/impl/async/FutureClientResponseListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/sun/jersey/api/client/AsyncWebResource;->handle(Lcom/sun/jersey/api/client/async/ITypeListener;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/sun/jersey/client/impl/async/FutureClientResponseListener<",
        "TT;>;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/sun/jersey/api/client/AsyncWebResource;

.field final synthetic val$l:Lcom/sun/jersey/api/client/async/ITypeListener;

.field final synthetic val$request:Lcom/sun/jersey/api/client/ClientRequest;


# direct methods
.method public constructor <init>(Lcom/sun/jersey/api/client/AsyncWebResource;Lcom/sun/jersey/api/client/async/ITypeListener;Lcom/sun/jersey/api/client/ClientRequest;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/sun/jersey/api/client/AsyncWebResource$3;->this$0:Lcom/sun/jersey/api/client/AsyncWebResource;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/sun/jersey/api/client/AsyncWebResource$3;->val$l:Lcom/sun/jersey/api/client/async/ITypeListener;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/sun/jersey/api/client/AsyncWebResource$3;->val$request:Lcom/sun/jersey/api/client/ClientRequest;

    .line 6
    .line 7
    invoke-direct {p0}, Lcom/sun/jersey/client/impl/async/FutureClientResponseListener;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public done()V
    .locals 4

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/sun/jersey/api/client/AsyncWebResource$3;->val$l:Lcom/sun/jersey/api/client/async/ITypeListener;

    .line 2
    .line 3
    invoke-interface {v0, p0}, Lcom/sun/jersey/api/client/async/FutureListener;->onComplete(Ljava/util/concurrent/Future;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    .line 5
    .line 6
    goto :goto_0

    .line 7
    :catchall_0
    move-exception v0

    .line 8
    invoke-static {}, Lcom/sun/jersey/api/client/AsyncWebResource;->access$600()Ljava/util/logging/Logger;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    sget-object v2, Ljava/util/logging/Level;->SEVERE:Ljava/util/logging/Level;

    .line 13
    .line 14
    const-string v3, "Throwable caught on call to ITypeListener.onComplete"

    .line 15
    .line 16
    invoke-virtual {v1, v2, v3, v0}, Ljava/util/logging/Logger;->log(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 17
    .line 18
    .line 19
    :goto_0
    return-void
.end method

.method public get(Lcom/sun/jersey/api/client/ClientResponse;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/sun/jersey/api/client/ClientResponse;",
            ")TT;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/api/client/AsyncWebResource$3;->val$l:Lcom/sun/jersey/api/client/async/ITypeListener;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/sun/jersey/api/client/async/ITypeListener;->getType()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-class v1, Lcom/sun/jersey/api/client/ClientResponse;

    .line 8
    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    return-object p1

    .line 12
    :cond_0
    invoke-virtual {p1}, Lcom/sun/jersey/api/client/ClientResponse;->getStatus()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    const/16 v1, 0x12c

    .line 17
    .line 18
    if-ge v0, v1, :cond_2

    .line 19
    .line 20
    iget-object v0, p0, Lcom/sun/jersey/api/client/AsyncWebResource$3;->val$l:Lcom/sun/jersey/api/client/async/ITypeListener;

    .line 21
    .line 22
    invoke-interface {v0}, Lcom/sun/jersey/api/client/async/ITypeListener;->getGenericType()Lcom/sun/jersey/api/client/GenericType;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    if-nez v0, :cond_1

    .line 27
    .line 28
    iget-object v0, p0, Lcom/sun/jersey/api/client/AsyncWebResource$3;->val$l:Lcom/sun/jersey/api/client/async/ITypeListener;

    .line 29
    .line 30
    invoke-interface {v0}, Lcom/sun/jersey/api/client/async/ITypeListener;->getType()Ljava/lang/Class;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {p1, v0}, Lcom/sun/jersey/api/client/ClientResponse;->getEntity(Ljava/lang/Class;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    return-object p1

    .line 39
    :cond_1
    iget-object v0, p0, Lcom/sun/jersey/api/client/AsyncWebResource$3;->val$l:Lcom/sun/jersey/api/client/async/ITypeListener;

    .line 40
    .line 41
    invoke-interface {v0}, Lcom/sun/jersey/api/client/async/ITypeListener;->getGenericType()Lcom/sun/jersey/api/client/GenericType;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {p1, v0}, Lcom/sun/jersey/api/client/ClientResponse;->getEntity(Lcom/sun/jersey/api/client/GenericType;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    return-object p1

    .line 50
    :cond_2
    new-instance v0, Lcom/sun/jersey/api/client/UniformInterfaceException;

    .line 51
    .line 52
    iget-object v1, p0, Lcom/sun/jersey/api/client/AsyncWebResource$3;->val$request:Lcom/sun/jersey/api/client/ClientRequest;

    .line 53
    .line 54
    const-string v2, "com.sun.jersey.client.property.bufferResponseEntityOnException"

    .line 55
    .line 56
    const/4 v3, 0x1

    .line 57
    invoke-virtual {v1, v2, v3}, Lcom/sun/jersey/api/client/ClientRequest;->getPropertyAsFeature(Ljava/lang/String;Z)Z

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    invoke-direct {v0, p1, v1}, Lcom/sun/jersey/api/client/UniformInterfaceException;-><init>(Lcom/sun/jersey/api/client/ClientResponse;Z)V

    .line 62
    .line 63
    .line 64
    throw v0
.end method
