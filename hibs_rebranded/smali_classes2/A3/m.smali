.class public LA3/m;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/fasterxml/jackson/core/u;
.implements Ljava/io/Serializable;


# static fields
.field public static final f:LA3/g;

.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public final a:Ljava/lang/String;

.field public b:[B

.field public c:[B

.field public d:[C

.field public transient e:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    invoke-static {}, LA3/g;->h()LA3/g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sput-object v0, LA3/m;->f:LA3/g;

    .line 6
    .line 7
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    iput-object p1, p0, LA3/m;->a:Ljava/lang/String;

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 10
    .line 11
    const-string v0, "Null String illegal for SerializedString"

    .line 12
    .line 13
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    throw p1
.end method

.method private readObject(Ljava/io/ObjectInputStream;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ljava/io/ObjectInputStream;->readUTF()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, LA3/m;->e:Ljava/lang/String;

    .line 6
    .line 7
    return-void
.end method

.method private writeObject(Ljava/io/ObjectOutputStream;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LA3/m;->a:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/io/ObjectOutputStream;->writeUTF(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Ljava/io/OutputStream;)I
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LA3/m;->b:[B

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object v0, LA3/m;->f:LA3/g;

    .line 6
    .line 7
    iget-object v1, p0, LA3/m;->a:Ljava/lang/String;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, LA3/g;->l(Ljava/lang/String;)[B

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, LA3/m;->b:[B

    .line 14
    .line 15
    :cond_0
    array-length v1, v0

    .line 16
    const/4 v2, 0x0

    .line 17
    invoke-virtual {p1, v0, v2, v1}, Ljava/io/OutputStream;->write([BII)V

    .line 18
    .line 19
    .line 20
    return v1
.end method

.method public b([CI)I
    .locals 4

    .line 1
    iget-object v0, p0, LA3/m;->d:[C

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object v0, LA3/m;->f:LA3/g;

    .line 6
    .line 7
    iget-object v1, p0, LA3/m;->a:Ljava/lang/String;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, LA3/g;->k(Ljava/lang/String;)[C

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, LA3/m;->d:[C

    .line 14
    .line 15
    :cond_0
    array-length v1, v0

    .line 16
    add-int v2, p2, v1

    .line 17
    .line 18
    array-length v3, p1

    .line 19
    if-le v2, v3, :cond_1

    .line 20
    .line 21
    const/4 p1, -0x1

    .line 22
    return p1

    .line 23
    :cond_1
    const/4 v2, 0x0

    .line 24
    invoke-static {v0, v2, p1, p2, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 25
    .line 26
    .line 27
    return v1
.end method

.method public c(Ljava/io/OutputStream;)I
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LA3/m;->c:[B

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object v0, LA3/m;->f:LA3/g;

    .line 6
    .line 7
    iget-object v1, p0, LA3/m;->a:Ljava/lang/String;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, LA3/g;->g(Ljava/lang/String;)[B

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, LA3/m;->c:[B

    .line 14
    .line 15
    :cond_0
    array-length v1, v0

    .line 16
    const/4 v2, 0x0

    .line 17
    invoke-virtual {p1, v0, v2, v1}, Ljava/io/OutputStream;->write([BII)V

    .line 18
    .line 19
    .line 20
    return v1
.end method

.method public d(Ljava/nio/ByteBuffer;)I
    .locals 3

    .line 1
    iget-object v0, p0, LA3/m;->b:[B

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object v0, LA3/m;->f:LA3/g;

    .line 6
    .line 7
    iget-object v1, p0, LA3/m;->a:Ljava/lang/String;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, LA3/g;->l(Ljava/lang/String;)[B

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, LA3/m;->b:[B

    .line 14
    .line 15
    :cond_0
    array-length v1, v0

    .line 16
    invoke-virtual {p1}, Ljava/nio/Buffer;->remaining()I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-le v1, v2, :cond_1

    .line 21
    .line 22
    const/4 p1, -0x1

    .line 23
    return p1

    .line 24
    :cond_1
    const/4 v2, 0x0

    .line 25
    invoke-virtual {p1, v0, v2, v1}, Ljava/nio/ByteBuffer;->put([BII)Ljava/nio/ByteBuffer;

    .line 26
    .line 27
    .line 28
    return v1
.end method

.method public final e()I
    .locals 1

    .line 1
    iget-object v0, p0, LA3/m;->a:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    .line 1
    if-ne p1, p0, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    return p1

    .line 5
    :cond_0
    if-eqz p1, :cond_2

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    if-eq v0, v1, :cond_1

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_1
    check-cast p1, LA3/m;

    .line 19
    .line 20
    iget-object v0, p0, LA3/m;->a:Ljava/lang/String;

    .line 21
    .line 22
    iget-object p1, p1, LA3/m;->a:Ljava/lang/String;

    .line 23
    .line 24
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    return p1

    .line 29
    :cond_2
    :goto_0
    const/4 p1, 0x0

    .line 30
    return p1
.end method

.method public final f()[C
    .locals 2

    .line 1
    iget-object v0, p0, LA3/m;->d:[C

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object v0, LA3/m;->f:LA3/g;

    .line 6
    .line 7
    iget-object v1, p0, LA3/m;->a:Ljava/lang/String;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, LA3/g;->k(Ljava/lang/String;)[C

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, LA3/m;->d:[C

    .line 14
    .line 15
    :cond_0
    return-object v0
.end method

.method public final g()[B
    .locals 2

    .line 1
    iget-object v0, p0, LA3/m;->b:[B

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object v0, LA3/m;->f:LA3/g;

    .line 6
    .line 7
    iget-object v1, p0, LA3/m;->a:Ljava/lang/String;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, LA3/g;->l(Ljava/lang/String;)[B

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, LA3/m;->b:[B

    .line 14
    .line 15
    :cond_0
    return-object v0
.end method

.method public final getValue()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LA3/m;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public h([BI)I
    .locals 4

    .line 1
    iget-object v0, p0, LA3/m;->b:[B

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object v0, LA3/m;->f:LA3/g;

    .line 6
    .line 7
    iget-object v1, p0, LA3/m;->a:Ljava/lang/String;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, LA3/g;->l(Ljava/lang/String;)[B

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, LA3/m;->b:[B

    .line 14
    .line 15
    :cond_0
    array-length v1, v0

    .line 16
    add-int v2, p2, v1

    .line 17
    .line 18
    array-length v3, p1

    .line 19
    if-le v2, v3, :cond_1

    .line 20
    .line 21
    const/4 p1, -0x1

    .line 22
    return p1

    .line 23
    :cond_1
    const/4 v2, 0x0

    .line 24
    invoke-static {v0, v2, p1, p2, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 25
    .line 26
    .line 27
    return v1
.end method

.method public final hashCode()I
    .locals 1

    .line 1
    iget-object v0, p0, LA3/m;->a:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public i([CI)I
    .locals 4

    .line 1
    iget-object v0, p0, LA3/m;->a:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    add-int v2, p2, v1

    .line 8
    .line 9
    array-length v3, p1

    .line 10
    if-le v2, v3, :cond_0

    .line 11
    .line 12
    const/4 p1, -0x1

    .line 13
    return p1

    .line 14
    :cond_0
    const/4 v2, 0x0

    .line 15
    invoke-virtual {v0, v2, v1, p1, p2}, Ljava/lang/String;->getChars(II[CI)V

    .line 16
    .line 17
    .line 18
    return v1
.end method

.method public j([BI)I
    .locals 4

    .line 1
    iget-object v0, p0, LA3/m;->c:[B

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object v0, LA3/m;->f:LA3/g;

    .line 6
    .line 7
    iget-object v1, p0, LA3/m;->a:Ljava/lang/String;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, LA3/g;->g(Ljava/lang/String;)[B

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, LA3/m;->c:[B

    .line 14
    .line 15
    :cond_0
    array-length v1, v0

    .line 16
    add-int v2, p2, v1

    .line 17
    .line 18
    array-length v3, p1

    .line 19
    if-le v2, v3, :cond_1

    .line 20
    .line 21
    const/4 p1, -0x1

    .line 22
    return p1

    .line 23
    :cond_1
    const/4 v2, 0x0

    .line 24
    invoke-static {v0, v2, p1, p2, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 25
    .line 26
    .line 27
    return v1
.end method

.method public k(Ljava/nio/ByteBuffer;)I
    .locals 3

    .line 1
    iget-object v0, p0, LA3/m;->c:[B

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object v0, LA3/m;->f:LA3/g;

    .line 6
    .line 7
    iget-object v1, p0, LA3/m;->a:Ljava/lang/String;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, LA3/g;->g(Ljava/lang/String;)[B

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, LA3/m;->c:[B

    .line 14
    .line 15
    :cond_0
    array-length v1, v0

    .line 16
    invoke-virtual {p1}, Ljava/nio/Buffer;->remaining()I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-le v1, v2, :cond_1

    .line 21
    .line 22
    const/4 p1, -0x1

    .line 23
    return p1

    .line 24
    :cond_1
    const/4 v2, 0x0

    .line 25
    invoke-virtual {p1, v0, v2, v1}, Ljava/nio/ByteBuffer;->put([BII)Ljava/nio/ByteBuffer;

    .line 26
    .line 27
    .line 28
    return v1
.end method

.method public final l()[B
    .locals 2

    .line 1
    iget-object v0, p0, LA3/m;->c:[B

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object v0, LA3/m;->f:LA3/g;

    .line 6
    .line 7
    iget-object v1, p0, LA3/m;->a:Ljava/lang/String;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, LA3/g;->g(Ljava/lang/String;)[B

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, LA3/m;->c:[B

    .line 14
    .line 15
    :cond_0
    return-object v0
.end method

.method public readResolve()Ljava/lang/Object;
    .locals 2

    .line 1
    new-instance v0, LA3/m;

    .line 2
    .line 3
    iget-object v1, p0, LA3/m;->e:Ljava/lang/String;

    .line 4
    .line 5
    invoke-direct {v0, v1}, LA3/m;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LA3/m;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
