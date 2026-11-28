.class public interface abstract Lcom/hiby/music/sdk/SmartAv$SmartAvEventListener;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hiby/music/sdk/SmartAv;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "SmartAvEventListener"
.end annotation


# virtual methods
.method public abstract onData([BIIII)V
.end method

.method public abstract onError(I)V
.end method

.method public abstract onOutputChanged(II)V
.end method

.method public abstract onStreamEnd()V
.end method

.method public abstract onStreamStart(Ljava/lang/String;)V
.end method
