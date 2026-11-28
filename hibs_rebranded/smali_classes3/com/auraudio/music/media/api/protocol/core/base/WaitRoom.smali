.class public interface abstract Lcom/auraudio/music/media/api/protocol/core/base/WaitRoom;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# virtual methods
.method public abstract getResponse(J)Ljava/lang/Object;
.end method

.method public abstract notifyRunningReceive(Z)V
.end method

.method public abstract putResponse(Ljava/lang/Object;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation
.end method
