.class public Lk9/l;
.super Ljava/io/OutputStream;
.source "SourceFile"


# instance fields
.field public a:I

.field public b:[B

.field public c:I


# direct methods
.method public constructor <init>(I)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/io/OutputStream;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lk9/l;->a:I

    .line 6
    .line 7
    const/16 v0, 0x2000

    .line 8
    .line 9
    new-array v0, v0, [B

    .line 10
    .line 11
    iput-object v0, p0, Lk9/l;->b:[B

    .line 12
    .line 13
    iput p1, p0, Lk9/l;->c:I

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public c()[B
    .locals 1

    .line 1
    iget-object v0, p0, Lk9/l;->b:[B

    .line 2
    .line 3
    return-object v0
.end method

.method public e()I
    .locals 1

    .line 1
    iget v0, p0, Lk9/l;->a:I

    .line 2
    .line 3
    return v0
.end method

.method public write(I)V
    .locals 5

    .line 16
    iget v0, p0, Lk9/l;->a:I

    add-int/lit8 v1, v0, 0x1

    .line 17
    iget-object v2, p0, Lk9/l;->b:[B

    if-eqz v2, :cond_2

    .line 18
    iget v3, p0, Lk9/l;->c:I

    if-le v1, v3, :cond_0

    if-ltz v3, :cond_0

    const/4 p1, 0x0

    .line 19
    iput-object p1, p0, Lk9/l;->b:[B

    goto :goto_0

    .line 20
    :cond_0
    array-length v3, v2

    if-le v1, v3, :cond_1

    .line 21
    array-length v0, v2

    shl-int/lit8 v0, v0, 0x1

    invoke-static {v0, v1}, Ljava/lang/Math;->max(II)I

    move-result v0

    new-array v0, v0, [B

    .line 22
    iget-object v2, p0, Lk9/l;->b:[B

    iget v3, p0, Lk9/l;->a:I

    const/4 v4, 0x0

    invoke-static {v2, v4, v0, v4, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 23
    iput-object v0, p0, Lk9/l;->b:[B

    .line 24
    iget v2, p0, Lk9/l;->a:I

    int-to-byte p1, p1

    aput-byte p1, v0, v2

    goto :goto_0

    :cond_1
    int-to-byte p1, p1

    .line 25
    aput-byte p1, v2, v0

    .line 26
    :cond_2
    :goto_0
    iput v1, p0, Lk9/l;->a:I

    return-void
.end method

.method public write([B)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 27
    array-length v0, p1

    const/4 v1, 0x0

    invoke-virtual {p0, p1, v1, v0}, Lk9/l;->write([BII)V

    return-void
.end method

.method public write([BII)V
    .locals 5

    .line 1
    if-ltz p2, :cond_4

    .line 2
    array-length v0, p1

    if-gt p2, v0, :cond_4

    if-ltz p3, :cond_4

    add-int v0, p2, p3

    .line 3
    array-length v1, p1

    if-gt v0, v1, :cond_4

    if-ltz v0, :cond_4

    if-nez p3, :cond_0

    return-void

    .line 4
    :cond_0
    iget v0, p0, Lk9/l;->a:I

    add-int v1, v0, p3

    .line 5
    iget-object v2, p0, Lk9/l;->b:[B

    if-eqz v2, :cond_3

    .line 6
    iget v3, p0, Lk9/l;->c:I

    if-le v1, v3, :cond_1

    if-ltz v3, :cond_1

    const/4 p1, 0x0

    .line 7
    iput-object p1, p0, Lk9/l;->b:[B

    goto :goto_0

    .line 8
    :cond_1
    array-length v3, v2

    if-le v1, v3, :cond_2

    .line 9
    array-length v0, v2

    shl-int/lit8 v0, v0, 0x1

    invoke-static {v0, v1}, Ljava/lang/Math;->max(II)I

    move-result v0

    new-array v0, v0, [B

    .line 10
    iget-object v2, p0, Lk9/l;->b:[B

    iget v3, p0, Lk9/l;->a:I

    const/4 v4, 0x0

    invoke-static {v2, v4, v0, v4, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 11
    iput-object v0, p0, Lk9/l;->b:[B

    .line 12
    iget v2, p0, Lk9/l;->a:I

    invoke-static {p1, p2, v0, v2, p3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    goto :goto_0

    .line 13
    :cond_2
    invoke-static {p1, p2, v2, v0, p3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 14
    :cond_3
    :goto_0
    iput v1, p0, Lk9/l;->a:I

    return-void

    .line 15
    :cond_4
    new-instance p1, Ljava/lang/IndexOutOfBoundsException;

    invoke-direct {p1}, Ljava/lang/IndexOutOfBoundsException;-><init>()V

    throw p1
.end method
