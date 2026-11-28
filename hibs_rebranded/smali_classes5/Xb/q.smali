.class public LXb/q;
.super LXb/M;
.source "SourceFile"


# instance fields
.field public vb:I

.field public wb:I


# direct methods
.method public constructor <init>(II)V
    .locals 0

    .line 1
    invoke-direct {p0}, LXb/M;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LXb/q;->vb:I

    .line 5
    .line 6
    iput p2, p0, LXb/q;->wb:I

    .line 7
    .line 8
    const/16 p1, -0x60

    .line 9
    .line 10
    iput-byte p1, p0, LXb/y;->c:B

    .line 11
    .line 12
    const/4 p1, 0x6

    .line 13
    iput p1, p0, LXb/M;->rb:I

    .line 14
    .line 15
    const/4 p1, 0x0

    .line 16
    iput p1, p0, LXb/Y;->Sa:I

    .line 17
    .line 18
    iput p1, p0, LXb/Y;->R4:I

    .line 19
    .line 20
    const/4 p2, 0x4

    .line 21
    iput p2, p0, LXb/Y;->h5:I

    .line 22
    .line 23
    const p2, 0x8000

    .line 24
    .line 25
    .line 26
    iput p2, p0, LXb/Y;->h6:I

    .line 27
    .line 28
    iput-byte p1, p0, LXb/Y;->R8:B

    .line 29
    .line 30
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
    .locals 3

    .line 1
    iget v0, p0, LXb/q;->vb:I

    .line 2
    .line 3
    int-to-long v0, v0

    .line 4
    invoke-static {v0, v1, p1, p2}, LXb/y;->v(J[BI)V

    .line 5
    .line 6
    .line 7
    add-int/lit8 v0, p2, 0x2

    .line 8
    .line 9
    add-int/lit8 v1, p2, 0x3

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    aput-byte v2, p1, v0

    .line 13
    .line 14
    add-int/lit8 v0, p2, 0x4

    .line 15
    .line 16
    aput-byte v2, p1, v1

    .line 17
    .line 18
    iget v1, p0, LXb/q;->wb:I

    .line 19
    .line 20
    int-to-long v1, v1

    .line 21
    invoke-static {v1, v2, p1, v0}, LXb/y;->w(J[BI)V

    .line 22
    .line 23
    .line 24
    add-int/lit8 p1, p2, 0x8

    .line 25
    .line 26
    sub-int/2addr p1, p2

    .line 27
    return p1
.end method

.method public J([BI)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public toString()Ljava/lang/String;
    .locals 4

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
    const-string v2, "NtTransQuerySecurityDesc["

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
    const-string v2, ",fid=0x"

    .line 21
    .line 22
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    iget v2, p0, LXb/q;->vb:I

    .line 26
    .line 27
    const/4 v3, 0x4

    .line 28
    invoke-static {v2, v3}, LYb/e;->d(II)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    const-string v2, ",securityInformation=0x"

    .line 36
    .line 37
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    iget v2, p0, LXb/q;->wb:I

    .line 41
    .line 42
    const/16 v3, 0x8

    .line 43
    .line 44
    invoke-static {v2, v3}, LYb/e;->d(II)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    const-string v2, "]"

    .line 52
    .line 53
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    invoke-direct {v0, v1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    return-object v0
.end method
