.class public final Lb9/z$b;
.super Lb9/z;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb9/z;->create(Lb9/u;[BII)Lb9/z;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lb9/u;

.field public final synthetic b:I

.field public final synthetic c:[B

.field public final synthetic d:I


# direct methods
.method public constructor <init>(Lb9/u;I[BI)V
    .locals 0

    .line 1
    iput-object p1, p0, Lb9/z$b;->a:Lb9/u;

    .line 2
    .line 3
    iput p2, p0, Lb9/z$b;->b:I

    .line 4
    .line 5
    iput-object p3, p0, Lb9/z$b;->c:[B

    .line 6
    .line 7
    iput p4, p0, Lb9/z$b;->d:I

    .line 8
    .line 9
    invoke-direct {p0}, Lb9/z;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public contentLength()J
    .locals 2

    .line 1
    iget v0, p0, Lb9/z$b;->b:I

    .line 2
    .line 3
    int-to-long v0, v0

    .line 4
    return-wide v0
.end method

.method public contentType()Lb9/u;
    .locals 1

    .line 1
    iget-object v0, p0, Lb9/z$b;->a:Lb9/u;

    .line 2
    .line 3
    return-object v0
.end method

.method public writeTo(Lokio/BufferedSink;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lb9/z$b;->c:[B

    .line 2
    .line 3
    iget v1, p0, Lb9/z$b;->d:I

    .line 4
    .line 5
    iget v2, p0, Lb9/z$b;->b:I

    .line 6
    .line 7
    invoke-interface {p1, v0, v1, v2}, Lokio/BufferedSink;->write([BII)Lokio/BufferedSink;

    .line 8
    .line 9
    .line 10
    return-void
.end method
