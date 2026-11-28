.class public interface abstract Lcom/auraudio/music/media/api/protocol/core/command/send/SendCmd$CmdCallback;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/media/api/protocol/core/command/send/SendCmd;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "CmdCallback"
.end annotation


# virtual methods
.method public abstract onFailed(Ljava/lang/Throwable;)V
.end method

.method public abstract onSuccess(Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvCommand;)V
    .param p1    # Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvCommand;
        .annotation build Lf/Q;
        .end annotation
    .end param
.end method
