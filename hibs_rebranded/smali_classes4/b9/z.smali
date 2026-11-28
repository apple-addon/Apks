.class public abstract Lb9/z;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static create(Lb9/u;Ljava/io/File;)Lb9/z;
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    new-instance v0, Lb9/z$c;

    invoke-direct {v0, p0, p1}, Lb9/z$c;-><init>(Lb9/u;Ljava/io/File;)V

    return-object v0

    .line 3
    :cond_0
    new-instance p0, Ljava/lang/NullPointerException;

    const-string p1, "content == null"

    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static create(Lb9/u;Ljava/lang/String;)Lb9/z;
    .locals 2

    .line 8
    sget-object v0, Lc9/j;->c:Ljava/nio/charset/Charset;

    if-eqz p0, :cond_1

    .line 9
    invoke-virtual {p0}, Lb9/u;->a()Ljava/nio/charset/Charset;

    move-result-object v1

    if-nez v1, :cond_0

    .line 10
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p0, "; charset=utf-8"

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lb9/u;->c(Ljava/lang/String;)Lb9/u;

    move-result-object p0

    goto :goto_0

    :cond_0
    move-object v0, v1

    .line 11
    :cond_1
    :goto_0
    invoke-virtual {p1, v0}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    move-result-object p1

    .line 12
    invoke-static {p0, p1}, Lb9/z;->create(Lb9/u;[B)Lb9/z;

    move-result-object p0

    return-object p0
.end method

.method public static create(Lb9/u;Lokio/ByteString;)Lb9/z;
    .locals 1

    .line 13
    new-instance v0, Lb9/z$a;

    invoke-direct {v0, p0, p1}, Lb9/z$a;-><init>(Lb9/u;Lokio/ByteString;)V

    return-object v0
.end method

.method public static create(Lb9/u;[B)Lb9/z;
    .locals 2

    .line 14
    array-length v0, p1

    const/4 v1, 0x0

    invoke-static {p0, p1, v1, v0}, Lb9/z;->create(Lb9/u;[BII)Lb9/z;

    move-result-object p0

    return-object p0
.end method

.method public static create(Lb9/u;[BII)Lb9/z;
    .locals 7

    .line 4
    if-eqz p1, :cond_0

    .line 5
    array-length v0, p1

    int-to-long v1, v0

    int-to-long v3, p2

    int-to-long v5, p3

    invoke-static/range {v1 .. v6}, Lc9/j;->a(JJJ)V

    .line 6
    new-instance v0, Lb9/z$b;

    invoke-direct {v0, p0, p3, p1, p2}, Lb9/z$b;-><init>(Lb9/u;I[BI)V

    return-object v0

    .line 7
    :cond_0
    new-instance p0, Ljava/lang/NullPointerException;

    const-string p1, "content == null"

    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p0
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
    const-wide/16 v0, -0x1

    .line 2
    .line 3
    return-wide v0
.end method

.method public abstract contentType()Lb9/u;
.end method

.method public abstract writeTo(Lokio/BufferedSink;)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method
