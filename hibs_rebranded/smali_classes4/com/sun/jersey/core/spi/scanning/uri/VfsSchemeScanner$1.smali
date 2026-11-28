.class Lcom/sun/jersey/core/spi/scanning/uri/VfsSchemeScanner$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/sun/jersey/core/spi/scanning/ScannerListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/sun/jersey/core/spi/scanning/uri/VfsSchemeScanner;->scan(Ljava/net/URI;Lcom/sun/jersey/core/spi/scanning/ScannerListener;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/sun/jersey/core/spi/scanning/uri/VfsSchemeScanner;

.field final synthetic val$path:Ljava/lang/String;

.field final synthetic val$sl:Lcom/sun/jersey/core/spi/scanning/ScannerListener;

.field final synthetic val$u:Ljava/net/URI;

.field final synthetic val$warName:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/sun/jersey/core/spi/scanning/uri/VfsSchemeScanner;Ljava/lang/String;Ljava/lang/String;Lcom/sun/jersey/core/spi/scanning/ScannerListener;Ljava/net/URI;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/sun/jersey/core/spi/scanning/uri/VfsSchemeScanner$1;->this$0:Lcom/sun/jersey/core/spi/scanning/uri/VfsSchemeScanner;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/sun/jersey/core/spi/scanning/uri/VfsSchemeScanner$1;->val$warName:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/sun/jersey/core/spi/scanning/uri/VfsSchemeScanner$1;->val$path:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/sun/jersey/core/spi/scanning/uri/VfsSchemeScanner$1;->val$sl:Lcom/sun/jersey/core/spi/scanning/ScannerListener;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/sun/jersey/core/spi/scanning/uri/VfsSchemeScanner$1;->val$u:Ljava/net/URI;

    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public onAccept(Ljava/lang/String;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/spi/scanning/uri/VfsSchemeScanner$1;->val$warName:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public onProcess(Ljava/lang/String;Ljava/io/InputStream;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance p1, Lcom/sun/jersey/core/spi/scanning/uri/VfsSchemeScanner$1$1;

    .line 2
    .line 3
    invoke-direct {p1, p0, p2}, Lcom/sun/jersey/core/spi/scanning/uri/VfsSchemeScanner$1$1;-><init>(Lcom/sun/jersey/core/spi/scanning/uri/VfsSchemeScanner$1;Ljava/io/InputStream;)V

    .line 4
    .line 5
    .line 6
    :try_start_0
    iget-object p2, p0, Lcom/sun/jersey/core/spi/scanning/uri/VfsSchemeScanner$1;->val$path:Ljava/lang/String;

    .line 7
    .line 8
    iget-object v0, p0, Lcom/sun/jersey/core/spi/scanning/uri/VfsSchemeScanner$1;->val$sl:Lcom/sun/jersey/core/spi/scanning/ScannerListener;

    .line 9
    .line 10
    invoke-static {p1, p2, v0}, Lcom/sun/jersey/core/spi/scanning/JarFileScanner;->scan(Ljava/io/InputStream;Ljava/lang/String;Lcom/sun/jersey/core/spi/scanning/ScannerListener;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :catch_0
    move-exception p1

    .line 15
    new-instance p2, Lcom/sun/jersey/core/spi/scanning/ScannerException;

    .line 16
    .line 17
    new-instance v0, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 20
    .line 21
    .line 22
    const-string v1, "IO error when scanning war "

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    iget-object v1, p0, Lcom/sun/jersey/core/spi/scanning/uri/VfsSchemeScanner$1;->val$u:Ljava/net/URI;

    .line 28
    .line 29
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-direct {p2, v0, p1}, Lcom/sun/jersey/core/spi/scanning/ScannerException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 37
    .line 38
    .line 39
    throw p2
.end method
