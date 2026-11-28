.class public final Lb9/z$a;
.super Lb9/z;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb9/z;->create(Lb9/u;Lokio/ByteString;)Lb9/z;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lb9/u;

.field public final synthetic b:Lokio/ByteString;


# direct methods
.method public constructor <init>(Lb9/u;Lokio/ByteString;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lb9/z$a;->a:Lb9/u;

    .line 2
    .line 3
    iput-object p2, p0, Lb9/z$a;->b:Lokio/ByteString;

    .line 4
    .line 5
    invoke-direct {p0}, Lb9/z;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public contentLength()J
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lb9/z$a;->b:Lokio/ByteString;

    .line 2
    .line 3
    invoke-virtual {v0}, Lokio/ByteString;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    int-to-long v0, v0

    .line 8
    return-wide v0
.end method

.method public contentType()Lb9/u;
    .locals 1

    .line 1
    iget-object v0, p0, Lb9/z$a;->a:Lb9/u;

    .line 2
    .line 3
    return-object v0
.end method

.method public writeTo(Lokio/BufferedSink;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lb9/z$a;->b:Lokio/ByteString;

    .line 2
    .line 3
    invoke-interface {p1, v0}, Lokio/BufferedSink;->write(Lokio/ByteString;)Lokio/BufferedSink;

    .line 4
    .line 5
    .line 6
    return-void
.end method
