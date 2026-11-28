.class Lcom/sun/jersey/api/client/AsyncViewResource$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Callable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/sun/jersey/api/client/AsyncViewResource;->handle(Lcom/sun/jersey/api/client/ClientRequest;Lcom/sun/jersey/api/client/async/FutureListener;)Ljava/util/concurrent/Future;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/sun/jersey/api/client/AsyncViewResource;

.field final synthetic val$request:Lcom/sun/jersey/api/client/ClientRequest;


# direct methods
.method public constructor <init>(Lcom/sun/jersey/api/client/AsyncViewResource;Lcom/sun/jersey/api/client/ClientRequest;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/sun/jersey/api/client/AsyncViewResource$1;->this$0:Lcom/sun/jersey/api/client/AsyncViewResource;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/sun/jersey/api/client/AsyncViewResource$1;->val$request:Lcom/sun/jersey/api/client/ClientRequest;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public call()Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/api/client/AsyncViewResource$1;->this$0:Lcom/sun/jersey/api/client/AsyncViewResource;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/sun/jersey/api/client/filter/Filterable;->getHeadHandler()Lcom/sun/jersey/api/client/ClientHandler;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/sun/jersey/api/client/AsyncViewResource$1;->val$request:Lcom/sun/jersey/api/client/ClientRequest;

    .line 8
    .line 9
    invoke-interface {v0, v1}, Lcom/sun/jersey/api/client/ClientHandler;->handle(Lcom/sun/jersey/api/client/ClientRequest;)Lcom/sun/jersey/api/client/ClientResponse;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method
