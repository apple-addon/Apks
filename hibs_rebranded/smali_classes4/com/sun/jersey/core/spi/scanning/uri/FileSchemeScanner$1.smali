.class Lcom/sun/jersey/core/spi/scanning/uri/FileSchemeScanner$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/sun/jersey/core/util/Closing$Closure;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/sun/jersey/core/spi/scanning/uri/FileSchemeScanner;->scanDirectory(Ljava/io/File;Lcom/sun/jersey/core/spi/scanning/ScannerListener;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/sun/jersey/core/spi/scanning/uri/FileSchemeScanner;

.field final synthetic val$cfl:Lcom/sun/jersey/core/spi/scanning/ScannerListener;

.field final synthetic val$child:Ljava/io/File;


# direct methods
.method public constructor <init>(Lcom/sun/jersey/core/spi/scanning/uri/FileSchemeScanner;Lcom/sun/jersey/core/spi/scanning/ScannerListener;Ljava/io/File;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/sun/jersey/core/spi/scanning/uri/FileSchemeScanner$1;->this$0:Lcom/sun/jersey/core/spi/scanning/uri/FileSchemeScanner;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/sun/jersey/core/spi/scanning/uri/FileSchemeScanner$1;->val$cfl:Lcom/sun/jersey/core/spi/scanning/ScannerListener;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/sun/jersey/core/spi/scanning/uri/FileSchemeScanner$1;->val$child:Ljava/io/File;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public f(Ljava/io/InputStream;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/spi/scanning/uri/FileSchemeScanner$1;->val$cfl:Lcom/sun/jersey/core/spi/scanning/ScannerListener;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/sun/jersey/core/spi/scanning/uri/FileSchemeScanner$1;->val$child:Ljava/io/File;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-interface {v0, v1, p1}, Lcom/sun/jersey/core/spi/scanning/ScannerListener;->onProcess(Ljava/lang/String;Ljava/io/InputStream;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
