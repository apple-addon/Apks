.class public LXb/n;
.super LXb/Y;
.source "SourceFile"


# static fields
.field public static final rb:Ljava/lang/String; = "WrLeh\u0000B13BWz\u0000"


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, LXb/Y;-><init>()V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0x25

    .line 5
    .line 6
    iput-byte v0, p0, LXb/y;->c:B

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-byte v0, p0, LXb/Y;->Ta:B

    .line 10
    .line 11
    new-instance v1, Ljava/lang/String;

    .line 12
    .line 13
    const-string v2, "\\PIPE\\LANMAN"

    .line 14
    .line 15
    invoke-direct {v1, v2}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    iput-object v1, p0, LXb/Y;->Ua:Ljava/lang/String;

    .line 19
    .line 20
    const/16 v1, 0x8

    .line 21
    .line 22
    iput v1, p0, LXb/Y;->h5:I

    .line 23
    .line 24
    iput-byte v0, p0, LXb/Y;->R8:B

    .line 25
    .line 26
    iput v0, p0, LXb/Y;->Sa:I

    .line 27
    .line 28
    const/16 v0, 0x1388

    .line 29
    .line 30
    iput v0, p0, LXb/Y;->ba:I

    .line 31
    .line 32
    return-void
.end method


# virtual methods
.method public D([BII)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public E([BII)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public F([BII)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public H([BI)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public I([BI)I
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    const-string v1, "WrLeh\u0000B13BWz\u0000"

    .line 3
    .line 4
    const-string v2, "ASCII"

    .line 5
    .line 6
    invoke-virtual {v1, v2}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    .line 7
    .line 8
    .line 9
    move-result-object v1
    :try_end_0
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_0 .. :try_end_0} :catch_0

    .line 10
    const-wide/16 v2, 0x0

    .line 11
    .line 12
    invoke-static {v2, v3, p1, p2}, LXb/y;->v(J[BI)V

    .line 13
    .line 14
    .line 15
    add-int/lit8 v2, p2, 0x2

    .line 16
    .line 17
    array-length v3, v1

    .line 18
    invoke-static {v1, v0, p1, v2, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 19
    .line 20
    .line 21
    array-length v0, v1

    .line 22
    add-int/2addr v2, v0

    .line 23
    const-wide/16 v0, 0x1

    .line 24
    .line 25
    invoke-static {v0, v1, p1, v2}, LXb/y;->v(J[BI)V

    .line 26
    .line 27
    .line 28
    add-int/lit8 v0, v2, 0x2

    .line 29
    .line 30
    iget v1, p0, LXb/Y;->h6:I

    .line 31
    .line 32
    int-to-long v3, v1

    .line 33
    invoke-static {v3, v4, p1, v0}, LXb/y;->v(J[BI)V

    .line 34
    .line 35
    .line 36
    add-int/lit8 v2, v2, 0x4

    .line 37
    .line 38
    sub-int/2addr v2, p2

    .line 39
    return v2

    .line 40
    :catch_0
    return v0
.end method

.method public J([BI)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/String;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v2, "NetShareEnum["

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-super {p0}, LXb/Y;->toString()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const-string v2, "]"

    .line 21
    .line 22
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-direct {v0, v1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    return-object v0
.end method
