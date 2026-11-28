.class public LXb/E0;
.super LXb/Y;
.source "SourceFile"


# static fields
.field public static final vb:I = 0x101


# instance fields
.field public rb:I

.field public sb:I

.field public tb:J

.field public ub:J


# direct methods
.method public constructor <init>(IIJJ)V
    .locals 0

    .line 1
    invoke-direct {p0}, LXb/Y;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LXb/E0;->rb:I

    .line 5
    .line 6
    iput p2, p0, LXb/E0;->sb:I

    .line 7
    .line 8
    iput-wide p3, p0, LXb/E0;->tb:J

    .line 9
    .line 10
    iput-wide p5, p0, LXb/E0;->ub:J

    .line 11
    .line 12
    const/16 p1, 0x32

    .line 13
    .line 14
    iput-byte p1, p0, LXb/y;->c:B

    .line 15
    .line 16
    const/16 p1, 0x8

    .line 17
    .line 18
    iput-byte p1, p0, LXb/Y;->Ta:B

    .line 19
    .line 20
    const/4 p1, 0x6

    .line 21
    iput p1, p0, LXb/Y;->h5:I

    .line 22
    .line 23
    const/4 p1, 0x0

    .line 24
    iput p1, p0, LXb/Y;->h6:I

    .line 25
    .line 26
    iput-byte p1, p0, LXb/Y;->R8:B

    .line 27
    .line 28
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
    .locals 5

    .line 1
    iget-wide v0, p0, LXb/E0;->tb:J

    .line 2
    .line 3
    invoke-static {v0, v1, p1, p2}, LXb/y;->B(J[BI)V

    .line 4
    .line 5
    .line 6
    add-int/lit8 v0, p2, 0x8

    .line 7
    .line 8
    const-wide/16 v1, 0x0

    .line 9
    .line 10
    invoke-static {v1, v2, p1, v0}, LXb/y;->x(J[BI)V

    .line 11
    .line 12
    .line 13
    add-int/lit8 v0, p2, 0x10

    .line 14
    .line 15
    iget-wide v3, p0, LXb/E0;->ub:J

    .line 16
    .line 17
    invoke-static {v3, v4, p1, v0}, LXb/y;->B(J[BI)V

    .line 18
    .line 19
    .line 20
    add-int/lit8 v0, p2, 0x18

    .line 21
    .line 22
    invoke-static {v1, v2, p1, v0}, LXb/y;->x(J[BI)V

    .line 23
    .line 24
    .line 25
    add-int/lit8 v0, p2, 0x20

    .line 26
    .line 27
    iget v3, p0, LXb/E0;->sb:I

    .line 28
    .line 29
    or-int/lit16 v3, v3, 0x80

    .line 30
    .line 31
    int-to-long v3, v3

    .line 32
    invoke-static {v3, v4, p1, v0}, LXb/y;->v(J[BI)V

    .line 33
    .line 34
    .line 35
    add-int/lit8 v0, p2, 0x22

    .line 36
    .line 37
    invoke-static {v1, v2, p1, v0}, LXb/y;->x(J[BI)V

    .line 38
    .line 39
    .line 40
    add-int/lit8 p1, p2, 0x28

    .line 41
    .line 42
    sub-int/2addr p1, p2

    .line 43
    return p1
.end method

.method public I([BI)I
    .locals 3

    .line 1
    iget v0, p0, LXb/E0;->rb:I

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
    const-wide/16 v1, 0x101

    .line 10
    .line 11
    invoke-static {v1, v2, p1, v0}, LXb/y;->v(J[BI)V

    .line 12
    .line 13
    .line 14
    add-int/lit8 v0, p2, 0x4

    .line 15
    .line 16
    const-wide/16 v1, 0x0

    .line 17
    .line 18
    invoke-static {v1, v2, p1, v0}, LXb/y;->v(J[BI)V

    .line 19
    .line 20
    .line 21
    add-int/lit8 p1, p2, 0x6

    .line 22
    .line 23
    sub-int/2addr p1, p2

    .line 24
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
    const/4 p2, 0x0

    .line 8
    aput-byte p2, p1, v0

    .line 9
    .line 10
    const/4 p1, 0x2

    .line 11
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
    const-string v2, "Trans2SetFileInformation["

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
    const-string v2, ",fid="

    .line 21
    .line 22
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    iget v2, p0, LXb/E0;->rb:I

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
