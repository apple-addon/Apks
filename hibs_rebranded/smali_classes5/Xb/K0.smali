.class public LXb/K0;
.super LXb/Y;
.source "SourceFile"


# instance fields
.field public rb:[B

.field public sb:I

.field public tb:I

.field public ub:I


# direct methods
.method public constructor <init>(I[BII)V
    .locals 0

    .line 1
    invoke-direct {p0}, LXb/Y;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LXb/K0;->sb:I

    .line 5
    .line 6
    iput-object p2, p0, LXb/K0;->rb:[B

    .line 7
    .line 8
    iput p3, p0, LXb/K0;->tb:I

    .line 9
    .line 10
    iput p4, p0, LXb/K0;->ub:I

    .line 11
    .line 12
    const/16 p1, 0x25

    .line 13
    .line 14
    iput-byte p1, p0, LXb/y;->c:B

    .line 15
    .line 16
    const/16 p1, 0x26

    .line 17
    .line 18
    iput-byte p1, p0, LXb/Y;->Ta:B

    .line 19
    .line 20
    const/4 p1, 0x0

    .line 21
    iput p1, p0, LXb/Y;->h5:I

    .line 22
    .line 23
    const p2, 0xffff

    .line 24
    .line 25
    .line 26
    iput p2, p0, LXb/Y;->h6:I

    .line 27
    .line 28
    iput-byte p1, p0, LXb/Y;->R8:B

    .line 29
    .line 30
    const/4 p1, 0x2

    .line 31
    iput p1, p0, LXb/Y;->Sa:I

    .line 32
    .line 33
    const-string p1, "\\PIPE\\"

    .line 34
    .line 35
    iput-object p1, p0, LXb/Y;->Ua:Ljava/lang/String;

    .line 36
    .line 37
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
    .locals 3

    .line 1
    array-length v0, p1

    .line 2
    sub-int/2addr v0, p2

    .line 3
    iget v1, p0, LXb/K0;->ub:I

    .line 4
    .line 5
    if-ge v0, v1, :cond_1

    .line 6
    .line 7
    sget p1, LYb/f;->b:I

    .line 8
    .line 9
    const/4 p2, 0x3

    .line 10
    if-lt p1, p2, :cond_0

    .line 11
    .line 12
    sget-object p1, LXb/y;->z:LYb/f;

    .line 13
    .line 14
    const-string p2, "TransTransactNamedPipe data too long for buffer"

    .line 15
    .line 16
    invoke-virtual {p1, p2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    const/4 p1, 0x0

    .line 20
    return p1

    .line 21
    :cond_1
    iget-object v0, p0, LXb/K0;->rb:[B

    .line 22
    .line 23
    iget v2, p0, LXb/K0;->tb:I

    .line 24
    .line 25
    invoke-static {v0, v2, p1, p2, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 26
    .line 27
    .line 28
    iget p1, p0, LXb/K0;->ub:I

    .line 29
    .line 30
    return p1
.end method

.method public I([BI)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public J([BI)I
    .locals 2

    .line 1
    add-int/lit8 v0, p2, 0x1

    .line 2
    .line 3
    iget-byte v1, p0, LXb/Y;->Ta:B

    .line 4
    .line 5
    aput-byte v1, p1, p2

    .line 6
    .line 7
    add-int/lit8 p2, p2, 0x2

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    aput-byte v1, p1, v0

    .line 11
    .line 12
    iget v0, p0, LXb/K0;->sb:I

    .line 13
    .line 14
    int-to-long v0, v0

    .line 15
    invoke-static {v0, v1, p1, p2}, LXb/y;->v(J[BI)V

    .line 16
    .line 17
    .line 18
    const/4 p1, 0x4

    .line 19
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
    const-string v2, "TransTransactNamedPipe["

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
    const-string v2, ",pipeFid="

    .line 21
    .line 22
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    iget v2, p0, LXb/K0;->sb:I

    .line 26
    .line 27
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string v2, "]"

    .line 31
    .line 32
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-direct {v0, v1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    return-object v0
.end method
