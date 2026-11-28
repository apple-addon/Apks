.class public Lqb/E;
.super Lpb/c;
.source "SourceFile"


# instance fields
.field public V2:I

.field public V3:I

.field public b4:I

.field public h3:I

.field public h4:[B

.field public q3:I


# direct methods
.method public constructor <init>(Ldb/i;)V
    .locals 1

    .line 1
    const/16 v0, 0xb

    .line 2
    invoke-direct {p0, p1, v0}, Lpb/c;-><init>(Ldb/i;B)V

    return-void
.end method

.method public constructor <init>(Ldb/i;III[BII)V
    .locals 1

    .line 3
    const/16 v0, 0xb

    .line 4
    invoke-direct {p0, p1, v0}, Lpb/c;-><init>(Ldb/i;B)V

    .line 5
    iput p2, p0, Lqb/E;->V2:I

    .line 6
    iput p7, p0, Lqb/E;->h3:I

    .line 7
    iput p3, p0, Lqb/E;->q3:I

    .line 8
    iput p4, p0, Lqb/E;->V3:I

    .line 9
    iput-object p5, p0, Lqb/E;->h4:[B

    .line 10
    iput p6, p0, Lqb/E;->b4:I

    return-void
.end method


# virtual methods
.method public D0([BI)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public F0([BI)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public T0([BI)I
    .locals 4

    .line 1
    add-int/lit8 v0, p2, 0x1

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    aput-byte v1, p1, p2

    .line 5
    .line 6
    iget v1, p0, Lqb/E;->h3:I

    .line 7
    .line 8
    int-to-long v1, v1

    .line 9
    invoke-static {v1, v2, p1, v0}, LFb/a;->f(J[BI)V

    .line 10
    .line 11
    .line 12
    add-int/lit8 v0, p2, 0x3

    .line 13
    .line 14
    iget-object v1, p0, Lqb/E;->h4:[B

    .line 15
    .line 16
    iget v2, p0, Lqb/E;->b4:I

    .line 17
    .line 18
    iget v3, p0, Lqb/E;->h3:I

    .line 19
    .line 20
    invoke-static {v1, v2, p1, v0, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 21
    .line 22
    .line 23
    iget p1, p0, Lqb/E;->h3:I

    .line 24
    .line 25
    add-int/2addr v0, p1

    .line 26
    sub-int/2addr v0, p2

    .line 27
    return v0
.end method

.method public V0([BI)I
    .locals 3

    .line 1
    iget v0, p0, Lqb/E;->V2:I

    .line 2
    .line 3
    int-to-long v0, v0

    .line 4
    invoke-static {v0, v1, p1, p2}, LFb/a;->f(J[BI)V

    .line 5
    .line 6
    .line 7
    add-int/lit8 v0, p2, 0x2

    .line 8
    .line 9
    iget v1, p0, Lqb/E;->h3:I

    .line 10
    .line 11
    int-to-long v1, v1

    .line 12
    invoke-static {v1, v2, p1, v0}, LFb/a;->f(J[BI)V

    .line 13
    .line 14
    .line 15
    add-int/lit8 v0, p2, 0x4

    .line 16
    .line 17
    iget v1, p0, Lqb/E;->q3:I

    .line 18
    .line 19
    int-to-long v1, v1

    .line 20
    invoke-static {v1, v2, p1, v0}, LFb/a;->g(J[BI)V

    .line 21
    .line 22
    .line 23
    add-int/lit8 v0, p2, 0x8

    .line 24
    .line 25
    iget v1, p0, Lqb/E;->V3:I

    .line 26
    .line 27
    int-to-long v1, v1

    .line 28
    invoke-static {v1, v2, p1, v0}, LFb/a;->f(J[BI)V

    .line 29
    .line 30
    .line 31
    add-int/lit8 p1, p2, 0xa

    .line 32
    .line 33
    sub-int/2addr p1, p2

    .line 34
    return p1
.end method

.method public final Y0(IJI[BII)V
    .locals 2

    .line 1
    iput p1, p0, Lqb/E;->V2:I

    .line 2
    .line 3
    const-wide v0, 0xffffffffL

    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    and-long p1, p2, v0

    .line 9
    .line 10
    long-to-int p2, p1

    .line 11
    iput p2, p0, Lqb/E;->q3:I

    .line 12
    .line 13
    iput p4, p0, Lqb/E;->V3:I

    .line 14
    .line 15
    iput-object p5, p0, Lqb/E;->h4:[B

    .line 16
    .line 17
    iput p6, p0, Lqb/E;->b4:I

    .line 18
    .line 19
    iput p7, p0, Lqb/E;->h3:I

    .line 20
    .line 21
    const/4 p1, 0x0

    .line 22
    iput-object p1, p0, Lpb/c;->u:Lpb/b;

    .line 23
    .line 24
    return-void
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
    const-string v2, "SmbComWrite["

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-super {p0}, Lpb/c;->toString()Ljava/lang/String;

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
    iget v2, p0, Lqb/E;->V2:I

    .line 26
    .line 27
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string v2, ",count="

    .line 31
    .line 32
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    iget v2, p0, Lqb/E;->h3:I

    .line 36
    .line 37
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    const-string v2, ",offset="

    .line 41
    .line 42
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    iget v2, p0, Lqb/E;->q3:I

    .line 46
    .line 47
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    const-string v2, ",remaining="

    .line 51
    .line 52
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    iget v2, p0, Lqb/E;->V3:I

    .line 56
    .line 57
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    const-string v2, "]"

    .line 61
    .line 62
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    invoke-direct {v0, v1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    return-object v0
.end method
