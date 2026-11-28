.class public LXb/o;
.super LXb/Z;
.source "SourceFile"


# instance fields
.field public Va:I

.field public Wa:I


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, LXb/Z;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public D([BII)I
    .locals 5

    .line 1
    const/4 p3, 0x0

    .line 2
    iput-boolean p3, p0, LXb/y;->p:Z

    .line 3
    .line 4
    iget v0, p0, LXb/Z;->R8:I

    .line 5
    .line 6
    new-array v0, v0, [LXb/r0;

    .line 7
    .line 8
    iput-object v0, p0, LXb/Z;->ba:[LXb/i;

    .line 9
    .line 10
    move v1, p2

    .line 11
    const/4 v0, 0x0

    .line 12
    :goto_0
    iget v2, p0, LXb/Z;->R8:I

    .line 13
    .line 14
    if-ge v0, v2, :cond_1

    .line 15
    .line 16
    iget-object v2, p0, LXb/Z;->ba:[LXb/i;

    .line 17
    .line 18
    new-instance v3, LXb/r0;

    .line 19
    .line 20
    invoke-direct {v3}, LXb/r0;-><init>()V

    .line 21
    .line 22
    .line 23
    aput-object v3, v2, v0

    .line 24
    .line 25
    const/16 v2, 0xd

    .line 26
    .line 27
    invoke-virtual {p0, p1, v1, v2, p3}, LXb/y;->n([BIIZ)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    iput-object v2, v3, LXb/r0;->a:Ljava/lang/String;

    .line 32
    .line 33
    add-int/lit8 v2, v1, 0xe

    .line 34
    .line 35
    invoke-static {p1, v2}, LXb/y;->g([BI)I

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    iput v2, v3, LXb/r0;->b:I

    .line 40
    .line 41
    add-int/lit8 v2, v1, 0x10

    .line 42
    .line 43
    invoke-static {p1, v2}, LXb/y;->h([BI)I

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    add-int/lit8 v1, v1, 0x14

    .line 48
    .line 49
    const v4, 0xffff

    .line 50
    .line 51
    .line 52
    and-int/2addr v2, v4

    .line 53
    iget v4, p0, LXb/o;->Va:I

    .line 54
    .line 55
    sub-int/2addr v2, v4

    .line 56
    add-int/2addr v2, p2

    .line 57
    const/16 v4, 0x80

    .line 58
    .line 59
    invoke-virtual {p0, p1, v2, v4, p3}, LXb/y;->n([BIIZ)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    iput-object v2, v3, LXb/r0;->c:Ljava/lang/String;

    .line 64
    .line 65
    sget v2, LYb/f;->b:I

    .line 66
    .line 67
    const/4 v4, 0x4

    .line 68
    if-lt v2, v4, :cond_0

    .line 69
    .line 70
    sget-object v2, LXb/y;->z:LYb/f;

    .line 71
    .line 72
    invoke-virtual {v2, v3}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_1
    sub-int/2addr v1, p2

    .line 79
    return v1
.end method

.method public E([BII)I
    .locals 0

    .line 1
    invoke-static {p1, p2}, LXb/y;->g([BI)I

    .line 2
    .line 3
    .line 4
    move-result p3

    .line 5
    iput p3, p0, LXb/Z;->h6:I

    .line 6
    .line 7
    add-int/lit8 p3, p2, 0x2

    .line 8
    .line 9
    invoke-static {p1, p3}, LXb/y;->g([BI)I

    .line 10
    .line 11
    .line 12
    move-result p3

    .line 13
    iput p3, p0, LXb/o;->Va:I

    .line 14
    .line 15
    add-int/lit8 p3, p2, 0x4

    .line 16
    .line 17
    invoke-static {p1, p3}, LXb/y;->g([BI)I

    .line 18
    .line 19
    .line 20
    move-result p3

    .line 21
    iput p3, p0, LXb/Z;->R8:I

    .line 22
    .line 23
    add-int/lit8 p3, p2, 0x6

    .line 24
    .line 25
    invoke-static {p1, p3}, LXb/y;->g([BI)I

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    iput p1, p0, LXb/o;->Wa:I

    .line 30
    .line 31
    add-int/lit8 p1, p2, 0x8

    .line 32
    .line 33
    sub-int/2addr p1, p2

    .line 34
    return p1
.end method

.method public F([BII)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public G([BI)I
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
    const-string v2, "NetShareEnumResponse["

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-super {p0}, LXb/Z;->toString()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const-string v2, ",status="

    .line 21
    .line 22
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    iget v2, p0, LXb/Z;->h6:I

    .line 26
    .line 27
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string v2, ",converter="

    .line 31
    .line 32
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    iget v2, p0, LXb/o;->Va:I

    .line 36
    .line 37
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    const-string v2, ",entriesReturned="

    .line 41
    .line 42
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    iget v2, p0, LXb/Z;->R8:I

    .line 46
    .line 47
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    const-string v2, ",totalAvailableEntries="

    .line 51
    .line 52
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    iget v2, p0, LXb/o;->Wa:I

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
