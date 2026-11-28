.class public interface abstract Lcom/hierynomus/smb/SMBHeader;
.super Ljava/lang/Object;
.source "SourceFile"


# virtual methods
.method public abstract readFrom(Lcom/hierynomus/protocol/commons/buffer/Buffer;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hierynomus/protocol/commons/buffer/Buffer<",
            "*>;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/hierynomus/protocol/commons/buffer/Buffer$BufferException;
        }
    .end annotation
.end method

.method public abstract writeTo(Lcom/hierynomus/smb/SMBBuffer;)V
.end method
