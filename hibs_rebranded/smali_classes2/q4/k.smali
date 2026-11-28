.class public Lq4/k;
.super Lb9/z;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lq4/k$b;
    }
.end annotation


# instance fields
.field public final a:Lb9/z;

.field public final b:Lq4/k$b;


# direct methods
.method public constructor <init>(Lb9/z;Lq4/k$b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lb9/z;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lq4/k;->a:Lb9/z;

    .line 5
    .line 6
    iput-object p2, p0, Lq4/k;->b:Lq4/k$b;

    .line 7
    .line 8
    return-void
.end method

.method public static synthetic c(Lq4/k;)Lq4/k$b;
    .locals 0

    .line 1
    iget-object p0, p0, Lq4/k;->b:Lq4/k$b;

    .line 2
    .line 3
    return-object p0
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
    iget-object v0, p0, Lq4/k;->a:Lb9/z;

    .line 2
    .line 3
    invoke-virtual {v0}, Lb9/z;->contentLength()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public contentType()Lb9/u;
    .locals 1

    .line 1
    iget-object v0, p0, Lq4/k;->a:Lb9/z;

    .line 2
    .line 3
    invoke-virtual {v0}, Lb9/z;->contentType()Lb9/u;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final e(Lokio/Sink;)Lokio/Sink;
    .locals 1

    .line 1
    new-instance v0, Lq4/k$a;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lq4/k$a;-><init>(Lq4/k;Lokio/Sink;)V

    .line 4
    .line 5
    .line 6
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
    invoke-virtual {p0, p1}, Lq4/k;->e(Lokio/Sink;)Lokio/Sink;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-static {p1}, Lokio/Okio;->buffer(Lokio/Sink;)Lokio/BufferedSink;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iget-object v0, p0, Lq4/k;->a:Lb9/z;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Lb9/z;->writeTo(Lokio/BufferedSink;)V

    .line 12
    .line 13
    .line 14
    invoke-interface {p1}, Lokio/BufferedSink;->flush()V

    .line 15
    .line 16
    .line 17
    return-void
.end method
