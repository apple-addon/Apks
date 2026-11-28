.class Lcom/sun/jersey/api/client/AsyncWebResource$1;
.super Lcom/sun/jersey/client/impl/async/FutureClientResponseListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/sun/jersey/api/client/AsyncWebResource;->handle(Ljava/lang/Class;Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;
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

.field final synthetic val$c:Ljava/lang/Class;

.field final synthetic val$request:Lcom/sun/jersey/api/client/ClientRequest;


# direct methods
.method public constructor <init>(Lcom/sun/jersey/api/client/AsyncWebResource;Ljava/lang/Class;Lcom/sun/jersey/api/client/ClientRequest;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/sun/jersey/api/client/AsyncWebResource$1;->this$0:Lcom/sun/jersey/api/client/AsyncWebResource;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/sun/jersey/api/client/AsyncWebResource$1;->val$c:Ljava/lang/Class;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/sun/jersey/api/client/AsyncWebResource$1;->val$request:Lcom/sun/jersey/api/client/ClientRequest;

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
    iget-object v0, p0, Lcom/sun/jersey/api/client/AsyncWebResource$1;->val$c:Ljava/lang/Class;

    .line 2
    .line 3
    const-class v1, Lcom/sun/jersey/api/client/ClientResponse;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Ljava/lang/Class;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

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
    if-ge v0, v1, :cond_1

    .line 19
    .line 20
    iget-object v0, p0, Lcom/sun/jersey/api/client/AsyncWebResource$1;->val$c:Ljava/lang/Class;

    .line 21
    .line 22
    invoke-virtual {p1, v0}, Lcom/sun/jersey/api/client/ClientResponse;->getEntity(Ljava/lang/Class;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    return-object p1

    .line 27
    :cond_1
    new-instance v0, Lcom/sun/jersey/api/client/UniformInterfaceException;

    .line 28
    .line 29
    iget-object v1, p0, Lcom/sun/jersey/api/client/AsyncWebResource$1;->val$request:Lcom/sun/jersey/api/client/ClientRequest;

    .line 30
    .line 31
    const-string v2, "com.sun.jersey.client.property.bufferResponseEntityOnException"

    .line 32
    .line 33
    const/4 v3, 0x1

    .line 34
    invoke-virtual {v1, v2, v3}, Lcom/sun/jersey/api/client/ClientRequest;->getPropertyAsFeature(Ljava/lang/String;Z)Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    invoke-direct {v0, p1, v1}, Lcom/sun/jersey/api/client/UniformInterfaceException;-><init>(Lcom/sun/jersey/api/client/ClientResponse;Z)V

    .line 39
    .line 40
    .line 41
    throw v0
.end method
