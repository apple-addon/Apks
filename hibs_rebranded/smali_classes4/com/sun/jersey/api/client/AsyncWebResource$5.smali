.class Lcom/sun/jersey/api/client/AsyncWebResource$5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Callable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/sun/jersey/api/client/AsyncWebResource;->handle(Lcom/sun/jersey/api/client/ClientRequest;Lcom/sun/jersey/api/client/async/FutureListener;)Ljava/util/concurrent/Future;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/concurrent/Callable<",
        "Lcom/sun/jersey/api/client/ClientResponse;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/sun/jersey/api/client/AsyncWebResource;

.field final synthetic val$request:Lcom/sun/jersey/api/client/ClientRequest;


# direct methods
.method public constructor <init>(Lcom/sun/jersey/api/client/AsyncWebResource;Lcom/sun/jersey/api/client/ClientRequest;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/sun/jersey/api/client/AsyncWebResource$5;->this$0:Lcom/sun/jersey/api/client/AsyncWebResource;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/sun/jersey/api/client/AsyncWebResource$5;->val$request:Lcom/sun/jersey/api/client/ClientRequest;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public call()Lcom/sun/jersey/api/client/ClientResponse;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 2
    iget-object v0, p0, Lcom/sun/jersey/api/client/AsyncWebResource$5;->this$0:Lcom/sun/jersey/api/client/AsyncWebResource;

    invoke-virtual {v0}, Lcom/sun/jersey/api/client/filter/Filterable;->getHeadHandler()Lcom/sun/jersey/api/client/ClientHandler;

    move-result-object v0

    iget-object v1, p0, Lcom/sun/jersey/api/client/AsyncWebResource$5;->val$request:Lcom/sun/jersey/api/client/ClientRequest;

    invoke-interface {v0, v1}, Lcom/sun/jersey/api/client/ClientHandler;->handle(Lcom/sun/jersey/api/client/ClientRequest;)Lcom/sun/jersey/api/client/ClientResponse;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic call()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/sun/jersey/api/client/AsyncWebResource$5;->call()Lcom/sun/jersey/api/client/ClientResponse;

    move-result-object v0

    return-object v0
.end method
