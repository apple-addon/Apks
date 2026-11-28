.class final Lcom/sun/jersey/core/spi/scanning/JarFileScanner$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/sun/jersey/core/util/Closing$Closure;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/sun/jersey/core/spi/scanning/JarFileScanner;->scan(Ljava/io/File;Ljava/lang/String;Lcom/sun/jersey/core/spi/scanning/ScannerListener;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = null
.end annotation


# instance fields
.field final synthetic val$parent:Ljava/lang/String;

.field final synthetic val$sl:Lcom/sun/jersey/core/spi/scanning/ScannerListener;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lcom/sun/jersey/core/spi/scanning/ScannerListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/sun/jersey/core/spi/scanning/JarFileScanner$1;->val$parent:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/sun/jersey/core/spi/scanning/JarFileScanner$1;->val$sl:Lcom/sun/jersey/core/spi/scanning/ScannerListener;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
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
    iget-object v0, p0, Lcom/sun/jersey/core/spi/scanning/JarFileScanner$1;->val$parent:Ljava/lang/String;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/sun/jersey/core/spi/scanning/JarFileScanner$1;->val$sl:Lcom/sun/jersey/core/spi/scanning/ScannerListener;

    .line 4
    .line 5
    invoke-static {p1, v0, v1}, Lcom/sun/jersey/core/spi/scanning/JarFileScanner;->scan(Ljava/io/InputStream;Ljava/lang/String;Lcom/sun/jersey/core/spi/scanning/ScannerListener;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
