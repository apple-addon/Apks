.class final Lcom/sun/jersey/api/client/filter/LoggingFilter$LoggingOutputStream;
.super Ljava/io/OutputStream;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/sun/jersey/api/client/filter/LoggingFilter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "LoggingOutputStream"
.end annotation


# instance fields
.field private final b:Ljava/lang/StringBuilder;

.field private final baos:Ljava/io/ByteArrayOutputStream;

.field private final out:Ljava/io/OutputStream;

.field final synthetic this$0:Lcom/sun/jersey/api/client/filter/LoggingFilter;


# direct methods
.method public constructor <init>(Lcom/sun/jersey/api/client/filter/LoggingFilter;Ljava/io/OutputStream;Ljava/lang/StringBuilder;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/sun/jersey/api/client/filter/LoggingFilter$LoggingOutputStream;->this$0:Lcom/sun/jersey/api/client/filter/LoggingFilter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/io/OutputStream;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance p1, Ljava/io/ByteArrayOutputStream;

    .line 7
    .line 8
    invoke-direct {p1}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lcom/sun/jersey/api/client/filter/LoggingFilter$LoggingOutputStream;->baos:Ljava/io/ByteArrayOutputStream;

    .line 12
    .line 13
    iput-object p2, p0, Lcom/sun/jersey/api/client/filter/LoggingFilter$LoggingOutputStream;->out:Ljava/io/OutputStream;

    .line 14
    .line 15
    iput-object p3, p0, Lcom/sun/jersey/api/client/filter/LoggingFilter$LoggingOutputStream;->b:Ljava/lang/StringBuilder;

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public close()V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/api/client/filter/LoggingFilter$LoggingOutputStream;->this$0:Lcom/sun/jersey/api/client/filter/LoggingFilter;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/sun/jersey/api/client/filter/LoggingFilter$LoggingOutputStream;->b:Ljava/lang/StringBuilder;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/sun/jersey/api/client/filter/LoggingFilter$LoggingOutputStream;->baos:Ljava/io/ByteArrayOutputStream;

    .line 6
    .line 7
    invoke-virtual {v2}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-static {v0, v1, v2}, Lcom/sun/jersey/api/client/filter/LoggingFilter;->access$000(Lcom/sun/jersey/api/client/filter/LoggingFilter;Ljava/lang/StringBuilder;[B)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/sun/jersey/api/client/filter/LoggingFilter$LoggingOutputStream;->this$0:Lcom/sun/jersey/api/client/filter/LoggingFilter;

    .line 15
    .line 16
    iget-object v1, p0, Lcom/sun/jersey/api/client/filter/LoggingFilter$LoggingOutputStream;->b:Ljava/lang/StringBuilder;

    .line 17
    .line 18
    invoke-static {v0, v1}, Lcom/sun/jersey/api/client/filter/LoggingFilter;->access$100(Lcom/sun/jersey/api/client/filter/LoggingFilter;Ljava/lang/StringBuilder;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/sun/jersey/api/client/filter/LoggingFilter$LoggingOutputStream;->out:Ljava/io/OutputStream;

    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/io/OutputStream;->close()V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public write(I)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 5
    iget-object v0, p0, Lcom/sun/jersey/api/client/filter/LoggingFilter$LoggingOutputStream;->baos:Ljava/io/ByteArrayOutputStream;

    invoke-virtual {v0, p1}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 6
    iget-object v0, p0, Lcom/sun/jersey/api/client/filter/LoggingFilter$LoggingOutputStream;->out:Ljava/io/OutputStream;

    invoke-virtual {v0, p1}, Ljava/io/OutputStream;->write(I)V

    return-void
.end method

.method public write([B)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/api/client/filter/LoggingFilter$LoggingOutputStream;->baos:Ljava/io/ByteArrayOutputStream;

    invoke-virtual {v0, p1}, Ljava/io/OutputStream;->write([B)V

    .line 2
    iget-object v0, p0, Lcom/sun/jersey/api/client/filter/LoggingFilter$LoggingOutputStream;->out:Ljava/io/OutputStream;

    invoke-virtual {v0, p1}, Ljava/io/OutputStream;->write([B)V

    return-void
.end method

.method public write([BII)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 3
    iget-object v0, p0, Lcom/sun/jersey/api/client/filter/LoggingFilter$LoggingOutputStream;->baos:Ljava/io/ByteArrayOutputStream;

    invoke-virtual {v0, p1, p2, p3}, Ljava/io/ByteArrayOutputStream;->write([BII)V

    .line 4
    iget-object v0, p0, Lcom/sun/jersey/api/client/filter/LoggingFilter$LoggingOutputStream;->out:Ljava/io/OutputStream;

    invoke-virtual {v0, p1, p2, p3}, Ljava/io/OutputStream;->write([BII)V

    return-void
.end method
