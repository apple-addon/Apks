.class Lcom/sun/jersey/api/client/AsyncViewResource$2;
.super Ljava/util/concurrent/FutureTask;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/sun/jersey/api/client/AsyncViewResource;->handle(Lcom/sun/jersey/api/client/ClientRequest;Lcom/sun/jersey/api/client/async/FutureListener;)Ljava/util/concurrent/Future;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/util/concurrent/FutureTask<",
        "Lcom/sun/jersey/api/client/ClientResponse;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/sun/jersey/api/client/AsyncViewResource;

.field final synthetic val$l:Lcom/sun/jersey/api/client/async/FutureListener;


# direct methods
.method public constructor <init>(Lcom/sun/jersey/api/client/AsyncViewResource;Ljava/util/concurrent/Callable;Lcom/sun/jersey/api/client/async/FutureListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/sun/jersey/api/client/AsyncViewResource$2;->this$0:Lcom/sun/jersey/api/client/AsyncViewResource;

    .line 2
    .line 3
    iput-object p3, p0, Lcom/sun/jersey/api/client/AsyncViewResource$2;->val$l:Lcom/sun/jersey/api/client/async/FutureListener;

    .line 4
    .line 5
    invoke-direct {p0, p2}, Ljava/util/concurrent/FutureTask;-><init>(Ljava/util/concurrent/Callable;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public done()V
    .locals 4

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/sun/jersey/api/client/AsyncViewResource$2;->val$l:Lcom/sun/jersey/api/client/async/FutureListener;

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
    invoke-static {}, Lcom/sun/jersey/api/client/AsyncViewResource;->access$400()Ljava/util/logging/Logger;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    sget-object v2, Ljava/util/logging/Level;->SEVERE:Ljava/util/logging/Level;

    .line 13
    .line 14
    const-string v3, "Throwable caught on call to ClientResponseListener.onComplete"

    .line 15
    .line 16
    invoke-virtual {v1, v2, v3, v0}, Ljava/util/logging/Logger;->log(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 17
    .line 18
    .line 19
    :goto_0
    return-void
.end method
