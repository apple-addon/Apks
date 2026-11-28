.class public interface abstract Lcom/hierynomus/security/Mac;
.super Ljava/lang/Object;
.source "SourceFile"


# virtual methods
.method public abstract doFinal()[B
.end method

.method public abstract init([B)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/hierynomus/security/SecurityException;
        }
    .end annotation
.end method

.method public abstract reset()V
.end method

.method public abstract update(B)V
.end method

.method public abstract update([B)V
.end method

.method public abstract update([BII)V
.end method
