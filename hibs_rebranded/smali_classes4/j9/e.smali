.class public Lj9/e;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:[B

.field public b:I

.field public c:I


# direct methods
.method public constructor <init>(I)V
    .locals 2

    .line 5
    new-array v0, p1, [B

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1, p1}, Lj9/e;-><init>([BII)V

    return-void
.end method

.method public constructor <init>([BII)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lj9/e;->a:[B

    .line 3
    iput p2, p0, Lj9/e;->b:I

    .line 4
    iput p3, p0, Lj9/e;->c:I

    return-void
.end method


# virtual methods
.method public a()[B
    .locals 1

    .line 1
    iget-object v0, p0, Lj9/e;->a:[B

    .line 2
    .line 3
    return-object v0
.end method

.method public b()I
    .locals 1

    .line 1
    iget v0, p0, Lj9/e;->c:I

    .line 2
    .line 3
    return v0
.end method

.method public c()[B
    .locals 5

    .line 1
    iget v0, p0, Lj9/e;->c:I

    .line 2
    .line 3
    new-array v1, v0, [B

    .line 4
    .line 5
    iget-object v2, p0, Lj9/e;->a:[B

    .line 6
    .line 7
    iget v3, p0, Lj9/e;->b:I

    .line 8
    .line 9
    const/4 v4, 0x0

    .line 10
    invoke-static {v2, v3, v1, v4, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 11
    .line 12
    .line 13
    return-object v1
.end method

.method public d()I
    .locals 1

    .line 1
    iget v0, p0, Lj9/e;->b:I

    .line 2
    .line 3
    return v0
.end method

.method public e(I)V
    .locals 3

    .line 1
    iget-object v0, p0, Lj9/e;->a:[B

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    add-int/2addr v1, p1

    .line 5
    new-array p1, v1, [B

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    array-length v2, v0

    .line 9
    invoke-static {v0, v1, p1, v1, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 10
    .line 11
    .line 12
    iput-object p1, p0, Lj9/e;->a:[B

    .line 13
    .line 14
    return-void
.end method

.method public f(I)V
    .locals 0

    .line 1
    iput p1, p0, Lj9/e;->c:I

    .line 2
    .line 3
    return-void
.end method

.method public g()Ljava/io/ByteArrayInputStream;
    .locals 4

    .line 1
    new-instance v0, Ljava/io/ByteArrayInputStream;

    .line 2
    .line 3
    iget-object v1, p0, Lj9/e;->a:[B

    .line 4
    .line 5
    iget v2, p0, Lj9/e;->b:I

    .line 6
    .line 7
    iget v3, p0, Lj9/e;->c:I

    .line 8
    .line 9
    invoke-direct {v0, v1, v2, v3}, Ljava/io/ByteArrayInputStream;-><init>([BII)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method
