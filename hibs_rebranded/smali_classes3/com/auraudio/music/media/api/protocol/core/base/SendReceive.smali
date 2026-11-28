.class public interface abstract Lcom/auraudio/music/media/api/protocol/core/base/SendReceive;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<S::",
        "Lcom/auraudio/music/media/api/protocol/core/base/SendData;",
        "R::",
        "Lcom/auraudio/music/media/api/protocol/core/base/RecvData;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# virtual methods
.method public abstract getTimeout()J
.end method

.method public abstract isMyResponse(Lcom/auraudio/music/media/api/protocol/core/base/SendData;Lcom/auraudio/music/media/api/protocol/core/base/RecvData;)Z
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TS;TR;)Z"
        }
    .end annotation
.end method

.method public abstract newReceiver()Lcom/auraudio/music/media/api/protocol/core/base/DataReceiver;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/auraudio/music/media/api/protocol/core/base/DataReceiver<",
            "TR;>;"
        }
    .end annotation
.end method

.method public abstract onReceiveData(Lcom/auraudio/music/media/api/protocol/core/base/RecvData;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TR;)V"
        }
    .end annotation
.end method

.method public abstract rxSend(Lcom/auraudio/music/media/api/protocol/core/base/SendData;)Lja/B;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TS;)",
            "Lja/B<",
            "TR;>;"
        }
    .end annotation
.end method

.method public abstract rxSend(Lcom/auraudio/music/media/api/protocol/core/base/SendData;Ljava/lang/Class;)Lja/B;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:TR;>(TS;",
            "Ljava/lang/Class<",
            "TT;>;)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation
.end method

.method public abstract rxSendOnIo(Lcom/auraudio/music/media/api/protocol/core/base/SendData;)Lja/B;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TS;)",
            "Lja/B<",
            "TR;>;"
        }
    .end annotation
.end method

.method public abstract rxSendOnIo(Lcom/auraudio/music/media/api/protocol/core/base/SendData;Ljava/lang/Class;)Lja/B;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:TR;>(TS;",
            "Ljava/lang/Class<",
            "TT;>;)",
            "Lja/B<",
            "TT;>;"
        }
    .end annotation
.end method

.method public abstract send(Lcom/auraudio/music/media/api/protocol/core/base/SendData;Lcom/auraudio/music/media/api/protocol/core/base/Callback;)V
    .param p2    # Lcom/auraudio/music/media/api/protocol/core/base/Callback;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TS;",
            "Lcom/auraudio/music/media/api/protocol/core/base/Callback<",
            "TR;>;)V"
        }
    .end annotation
.end method

.method public abstract send(Lcom/auraudio/music/media/api/protocol/core/base/SendData;Ljava/lang/Class;Lcom/auraudio/music/media/api/protocol/core/base/Callback;)V
    .param p3    # Lcom/auraudio/music/media/api/protocol/core/base/Callback;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:TR;>(TS;",
            "Ljava/lang/Class<",
            "TT;>;",
            "Lcom/auraudio/music/media/api/protocol/core/base/Callback<",
            "TT;>;)V"
        }
    .end annotation
.end method

.method public abstract sendOnly(Lcom/auraudio/music/media/api/protocol/core/base/SendData;Lcom/auraudio/music/media/api/protocol/core/base/Callback;)V
    .param p2    # Lcom/auraudio/music/media/api/protocol/core/base/Callback;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TS;",
            "Lcom/auraudio/music/media/api/protocol/core/base/Callback<",
            "Ljava/lang/Void;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract setTimeout(J)V
.end method

.method public abstract syncSend(Lcom/auraudio/music/media/api/protocol/core/base/SendData;)Lcom/auraudio/music/media/api/protocol/core/base/RecvData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TS;)TR;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation
.end method

.method public abstract syncSendNoThrow(Lcom/auraudio/music/media/api/protocol/core/base/SendData;)Lcom/auraudio/music/media/api/protocol/core/base/RecvData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TS;)TR;"
        }
    .end annotation
.end method

.method public abstract syncSendOnly(Lcom/auraudio/music/media/api/protocol/core/base/SendData;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TS;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation
.end method

.method public abstract syncSendOnlyNoThrow(Lcom/auraudio/music/media/api/protocol/core/base/SendData;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TS;)V"
        }
    .end annotation
.end method
