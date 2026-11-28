.class Lcom/sun/jersey/api/client/AsyncWebResource$2;
.super Lcom/sun/jersey/client/impl/async/FutureClientResponseListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/sun/jersey/api/client/AsyncWebResource;->handle(Lcom/sun/jersey/api/client/GenericType;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;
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

.field final synthetic val$gt:Lcom/sun/jersey/api/client/GenericType;

.field final synthetic val$request:Lcom/sun/jersey/api/client/ClientRequest;


# direct methods
.method public constructor <init>(Lcom/sun/jersey/api/client/AsyncWebResource;Lcom/sun/jersey/api/client/GenericType;Lcom/sun/jersey/api/client/ClientRequest;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/sun/jersey/api/client/AsyncWebResource$2;->this$0:Lcom/sun/jersey/api/client/AsyncWebResource;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/sun/jersey/api/client/AsyncWebResource$2;->val$gt:Lcom/sun/jersey/api/client/GenericType;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/sun/jersey/api/client/AsyncWebResource$2;->val$request:Lcom/sun/jersey/api/client/ClientRequest;

    .line 6
    .line 7
    invoke-direct {p0}, Lcom/sun/jersey/client/impl/async/FutureClientResponseListener;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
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
    iget-object v0, p0, Lcom/sun/jersey/api/client/AsyncWebResource$2;->val$gt:Lcom/sun/jersey/api/client/GenericType;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/sun/jersey/api/client/GenericType;->getRawClass()Ljava/lang/Class;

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
    iget-object v0, p0, Lcom/sun/jersey/api/client/AsyncWebResource$2;->val$gt:Lcom/sun/jersey/api/client/GenericType;

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/sun/jersey/api/client/GenericType;->getRawClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0, p1}, Ljava/lang/Class;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    return-object p1

    .line 22
    :cond_0
    invoke-virtual {p1}, Lcom/sun/jersey/api/client/ClientResponse;->getStatus()I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    const/16 v1, 0x12c

    .line 27
    .line 28
    if-ge v0, v1, :cond_1

    .line 29
    .line 30
    iget-object v0, p0, Lcom/sun/jersey/api/client/AsyncWebResource$2;->val$gt:Lcom/sun/jersey/api/client/GenericType;

    .line 31
    .line 32
    invoke-virtual {p1, v0}, Lcom/sun/jersey/api/client/ClientResponse;->getEntity(Lcom/sun/jersey/api/client/GenericType;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    return-object p1

    .line 37
    :cond_1
    new-instance v0, Lcom/sun/jersey/api/client/UniformInterfaceException;

    .line 38
    .line 39
    iget-object v1, p0, Lcom/sun/jersey/api/client/AsyncWebResource$2;->val$request:Lcom/sun/jersey/api/client/ClientRequest;

    .line 40
    .line 41
    const-string v2, "com.sun.jersey.client.property.bufferResponseEntityOnException"

    .line 42
    .line 43
    const/4 v3, 0x1

    .line 44
    invoke-virtual {v1, v2, v3}, Lcom/sun/jersey/api/client/ClientRequest;->getPropertyAsFeature(Ljava/lang/String;Z)Z

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    invoke-direct {v0, p1, v1}, Lcom/sun/jersey/api/client/UniformInterfaceException;-><init>(Lcom/sun/jersey/api/client/ClientResponse;Z)V

    .line 49
    .line 50
    .line 51
    throw v0
.end method
