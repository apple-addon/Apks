.class public interface abstract Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/tempfiles/ITempFile;
.super Ljava/lang/Object;
.source "SourceFile"


# virtual methods
.method public abstract delete()V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation
.end method

.method public abstract getName()Ljava/lang/String;
.end method

.method public abstract open()Ljava/io/OutputStream;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation
.end method
