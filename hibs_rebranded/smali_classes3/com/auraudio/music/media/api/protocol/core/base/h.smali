.class public final synthetic Lcom/auraudio/music/media/api/protocol/core/base/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/media/api/protocol/core/base/SendReceiveWorker;

.field public final synthetic b:Lcom/auraudio/music/media/api/protocol/core/base/SendData;

.field public final synthetic c:J


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/media/api/protocol/core/base/SendReceiveWorker;Lcom/auraudio/music/media/api/protocol/core/base/SendData;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/media/api/protocol/core/base/h;->a:Lcom/auraudio/music/media/api/protocol/core/base/SendReceiveWorker;

    iput-object p2, p0, Lcom/auraudio/music/media/api/protocol/core/base/h;->b:Lcom/auraudio/music/media/api/protocol/core/base/SendData;

    iput-wide p3, p0, Lcom/auraudio/music/media/api/protocol/core/base/h;->c:J

    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/media/api/protocol/core/base/h;->a:Lcom/auraudio/music/media/api/protocol/core/base/SendReceiveWorker;

    iget-object v1, p0, Lcom/auraudio/music/media/api/protocol/core/base/h;->b:Lcom/auraudio/music/media/api/protocol/core/base/SendData;

    iget-wide v2, p0, Lcom/auraudio/music/media/api/protocol/core/base/h;->c:J

    invoke-static {v0, v1, v2, v3}, Lcom/auraudio/music/media/api/protocol/core/base/SendReceiveWorker;->j(Lcom/auraudio/music/media/api/protocol/core/base/SendReceiveWorker;Lcom/auraudio/music/media/api/protocol/core/base/SendData;J)Lcom/auraudio/music/media/api/protocol/core/base/RecvData;

    move-result-object v0

    return-object v0
.end method
