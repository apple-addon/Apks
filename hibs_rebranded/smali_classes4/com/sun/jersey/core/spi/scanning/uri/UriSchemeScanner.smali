.class public interface abstract Lcom/sun/jersey/core/spi/scanning/uri/UriSchemeScanner;
.super Ljava/lang/Object;
.source "SourceFile"


# virtual methods
.method public abstract getSchemes()Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end method

.method public abstract scan(Ljava/net/URI;Lcom/sun/jersey/core/spi/scanning/ScannerListener;)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/sun/jersey/core/spi/scanning/ScannerException;
        }
    .end annotation
.end method
