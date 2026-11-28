.class public LC7/a;
.super Ljava/io/InputStream;
.source "SourceFile"


# instance fields
.field public a:Lr7/G;


# direct methods
.method public constructor <init>(Lr7/G;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/io/InputStream;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LC7/a;->a:Lr7/G;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public read()I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LC7/a;->a:Lr7/G;

    invoke-virtual {v0}, Lr7/G;->P()I

    move-result v0

    if-gtz v0, :cond_0

    const/4 v0, -0x1

    return v0

    .line 2
    :cond_0
    iget-object v0, p0, LC7/a;->a:Lr7/G;

    invoke-virtual {v0}, Lr7/G;->h()B

    move-result v0

    and-int/lit16 v0, v0, 0xff

    return v0
.end method

.method public read([B)I
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 3
    array-length v0, p1

    const/4 v1, 0x0

    invoke-virtual {p0, p1, v1, v0}, LC7/a;->read([BII)I

    move-result p1

    return p1
.end method

.method public read([BII)I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 4
    iget-object v0, p0, LC7/a;->a:Lr7/G;

    invoke-virtual {v0}, Lr7/G;->P()I

    move-result v0

    if-gtz v0, :cond_0

    const/4 p1, -0x1

    return p1

    .line 5
    :cond_0
    iget-object v0, p0, LC7/a;->a:Lr7/G;

    invoke-virtual {v0}, Lr7/G;->P()I

    move-result v0

    invoke-static {p3, v0}, Ljava/lang/Math;->min(II)I

    move-result p3

    .line 6
    iget-object v0, p0, LC7/a;->a:Lr7/G;

    invoke-virtual {v0, p1, p2, p3}, Lr7/G;->m([BII)V

    return p3
.end method
