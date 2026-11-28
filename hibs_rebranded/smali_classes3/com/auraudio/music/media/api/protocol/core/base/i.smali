.class public final synthetic Lcom/auraudio/music/media/api/protocol/core/base/i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/media/api/protocol/core/base/SendReceiveWorker;

.field public final synthetic b:Lcom/auraudio/music/media/api/protocol/core/base/SendData;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/media/api/protocol/core/base/SendReceiveWorker;Lcom/auraudio/music/media/api/protocol/core/base/SendData;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/media/api/protocol/core/base/i;->a:Lcom/auraudio/music/media/api/protocol/core/base/SendReceiveWorker;

    iput-object p2, p0, Lcom/auraudio/music/media/api/protocol/core/base/i;->b:Lcom/auraudio/music/media/api/protocol/core/base/SendData;

    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/media/api/protocol/core/base/i;->a:Lcom/auraudio/music/media/api/protocol/core/base/SendReceiveWorker;

    iget-object v1, p0, Lcom/auraudio/music/media/api/protocol/core/base/i;->b:Lcom/auraudio/music/media/api/protocol/core/base/SendData;

    invoke-static {v0, v1}, Lcom/auraudio/music/media/api/protocol/core/base/SendReceiveWorker;->h(Lcom/auraudio/music/media/api/protocol/core/base/SendReceiveWorker;Lcom/auraudio/music/media/api/protocol/core/base/SendData;)Lcom/auraudio/music/media/api/protocol/core/base/RecvData;

    move-result-object v0

    return-object v0
.end method
