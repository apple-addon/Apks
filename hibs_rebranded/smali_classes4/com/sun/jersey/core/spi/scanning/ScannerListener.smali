.class public interface abstract Lcom/sun/jersey/core/spi/scanning/ScannerListener;
.super Ljava/lang/Object;
.source "SourceFile"


# virtual methods
.method public abstract onAccept(Ljava/lang/String;)Z
.end method

.method public abstract onProcess(Ljava/lang/String;Ljava/io/InputStream;)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method
