.class Lcom/sun/jersey/api/client/AsyncWebResource$4;
.super Lcom/sun/jersey/client/impl/async/FutureClientResponseListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/sun/jersey/api/client/AsyncWebResource;->voidHandle(Lcom/sun/jersey/api/client/ClientRequest;)Ljava/util/concurrent/Future;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/sun/jersey/api/client/AsyncWebResource;

.field final synthetic val$request:Lcom/sun/jersey/api/client/ClientRequest;


# direct methods
.method public constructor <init>(Lcom/sun/jersey/api/client/AsyncWebResource;Lcom/sun/jersey/api/client/ClientRequest;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/sun/jersey/api/client/AsyncWebResource$4;->this$0:Lcom/sun/jersey/api/client/AsyncWebResource;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/sun/jersey/api/client/AsyncWebResource$4;->val$request:Lcom/sun/jersey/api/client/ClientRequest;

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/sun/jersey/client/impl/async/FutureClientResponseListener;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public get(Lcom/sun/jersey/api/client/ClientResponse;)Ljava/lang/Object;
    .locals 4

    .line 1
    invoke-virtual {p1}, Lcom/sun/jersey/api/client/ClientResponse;->getStatus()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/16 v1, 0x12c

    .line 6
    .line 7
    if-ge v0, v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/sun/jersey/api/client/ClientResponse;->close()V

    .line 10
    .line 11
    .line 12
    const/4 p1, 0x0

    .line 13
    return-object p1

    .line 14
    :cond_0
    new-instance v0, Lcom/sun/jersey/api/client/UniformInterfaceException;

    .line 15
    .line 16
    iget-object v1, p0, Lcom/sun/jersey/api/client/AsyncWebResource$4;->val$request:Lcom/sun/jersey/api/client/ClientRequest;

    .line 17
    .line 18
    const-string v2, "com.sun.jersey.client.property.bufferResponseEntityOnException"

    .line 19
    .line 20
    const/4 v3, 0x1

    .line 21
    invoke-virtual {v1, v2, v3}, Lcom/sun/jersey/api/client/ClientRequest;->getPropertyAsFeature(Ljava/lang/String;Z)Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    invoke-direct {v0, p1, v1}, Lcom/sun/jersey/api/client/UniformInterfaceException;-><init>(Lcom/sun/jersey/api/client/ClientResponse;Z)V

    .line 26
    .line 27
    .line 28
    throw v0
.end method
