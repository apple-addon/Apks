.class public final Lb9/z$c;
.super Lb9/z;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb9/z;->create(Lb9/u;Ljava/io/File;)Lb9/z;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lb9/u;

.field public final synthetic b:Ljava/io/File;


# direct methods
.method public constructor <init>(Lb9/u;Ljava/io/File;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lb9/z$c;->a:Lb9/u;

    .line 2
    .line 3
    iput-object p2, p0, Lb9/z$c;->b:Ljava/io/File;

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

    .line 1
    iget-object v0, p0, Lb9/z$c;->b:Ljava/io/File;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/io/File;->length()J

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
    iget-object v0, p0, Lb9/z$c;->a:Lb9/u;

    .line 2
    .line 3
    return-object v0
.end method

.method public writeTo(Lokio/BufferedSink;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    iget-object v1, p0, Lb9/z$c;->b:Ljava/io/File;

    .line 3
    .line 4
    invoke-static {v1}, Lokio/Okio;->source(Ljava/io/File;)Lokio/Source;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-interface {p1, v0}, Lokio/BufferedSink;->writeAll(Lokio/Source;)J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, Lc9/j;->c(Ljava/io/Closeable;)V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :catchall_0
    move-exception p1

    .line 16
    invoke-static {v0}, Lc9/j;->c(Ljava/io/Closeable;)V

    .line 17
    .line 18
    .line 19
    throw p1
.end method
