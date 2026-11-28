.class Lcom/sun/jersey/core/spi/scanning/uri/VfsSchemeScanner$1$1;
.super Ljava/io/FilterInputStream;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/sun/jersey/core/spi/scanning/uri/VfsSchemeScanner$1;->onProcess(Ljava/lang/String;Ljava/io/InputStream;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/sun/jersey/core/spi/scanning/uri/VfsSchemeScanner$1;


# direct methods
.method public constructor <init>(Lcom/sun/jersey/core/spi/scanning/uri/VfsSchemeScanner$1;Ljava/io/InputStream;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/sun/jersey/core/spi/scanning/uri/VfsSchemeScanner$1$1;->this$1:Lcom/sun/jersey/core/spi/scanning/uri/VfsSchemeScanner$1;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Ljava/io/FilterInputStream;-><init>(Ljava/io/InputStream;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public close()V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    return-void
.end method
