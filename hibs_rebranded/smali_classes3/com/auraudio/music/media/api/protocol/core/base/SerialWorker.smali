.class public interface abstract Lcom/auraudio/music/media/api/protocol/core/base/SerialWorker;
.super Ljava/lang/Object;
.source "SourceFile"


# virtual methods
.method public abstract enableLog(ZZ)V
.end method

.method public abstract isLogRecv()Z
.end method

.method public abstract isLogSend()Z
.end method

.method public abstract release()V
.end method

.method public abstract sendBytes([BIILcom/auraudio/music/media/api/protocol/core/base/Callback;)V
    .param p4    # Lcom/auraudio/music/media/api/protocol/core/base/Callback;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([BII",
            "Lcom/auraudio/music/media/api/protocol/core/base/Callback<",
            "Ljava/lang/Void;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract sendBytes([BLcom/auraudio/music/media/api/protocol/core/base/Callback;)V
    .param p2    # Lcom/auraudio/music/media/api/protocol/core/base/Callback;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([B",
            "Lcom/auraudio/music/media/api/protocol/core/base/Callback<",
            "Ljava/lang/Void;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract syncSendBytes([B)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation
.end method

.method public abstract syncSendBytes([BII)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation
.end method

.method public abstract syncSendBytesNoThrow([B)V
.end method

.method public abstract syncSendBytesNoThrow([BII)V
.end method
