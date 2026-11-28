.class public LXb/m;
.super LXb/Z;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LXb/m$a;
    }
.end annotation


# instance fields
.field public Va:I

.field public Wa:I

.field public Xa:Ljava/lang/String;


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
    .locals 6

    .line 1
    iget p3, p0, LXb/Z;->R8:I

    .line 2
    .line 3
    new-array p3, p3, [LXb/m$a;

    .line 4
    .line 5
    iput-object p3, p0, LXb/Z;->ba:[LXb/i;

    .line 6
    .line 7
    const/4 p3, 0x0

    .line 8
    const/4 v0, 0x0

    .line 9
    move v2, p2

    .line 10
    move-object v3, p3

    .line 11
    const/4 v1, 0x0

    .line 12
    :goto_0
    iget v4, p0, LXb/Z;->R8:I

    .line 13
    .line 14
    if-ge v1, v4, :cond_1

    .line 15
    .line 16
    iget-object v3, p0, LXb/Z;->ba:[LXb/i;

    .line 17
    .line 18
    new-instance v4, LXb/m$a;

    .line 19
    .line 20
    invoke-direct {v4, p0}, LXb/m$a;-><init>(LXb/m;)V

    .line 21
    .line 22
    .line 23
    aput-object v4, v3, v1

    .line 24
    .line 25
    const/16 v3, 0x10

    .line 26
    .line 27
    invoke-virtual {p0, p1, v2, v3, v0}, LXb/y;->n([BIIZ)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    iput-object v3, v4, LXb/m$a;->a:Ljava/lang/String;

    .line 32
    .line 33
    add-int/lit8 v3, v2, 0x10

    .line 34
    .line 35
    add-int/lit8 v5, v2, 0x11

    .line 36
    .line 37
    aget-byte v3, p1, v3

    .line 38
    .line 39
    and-int/lit16 v3, v3, 0xff

    .line 40
    .line 41
    iput v3, v4, LXb/m$a;->b:I

    .line 42
    .line 43
    add-int/lit8 v3, v2, 0x12

    .line 44
    .line 45
    aget-byte v5, p1, v5

    .line 46
    .line 47
    and-int/lit16 v5, v5, 0xff

    .line 48
    .line 49
    iput v5, v4, LXb/m$a;->c:I

    .line 50
    .line 51
    invoke-static {p1, v3}, LXb/y;->h([BI)I

    .line 52
    .line 53
    .line 54
    move-result v3

    .line 55
    iput v3, v4, LXb/m$a;->d:I

    .line 56
    .line 57
    add-int/lit8 v3, v2, 0x16

    .line 58
    .line 59
    invoke-static {p1, v3}, LXb/y;->h([BI)I

    .line 60
    .line 61
    .line 62
    move-result v3

    .line 63
    add-int/lit8 v2, v2, 0x1a

    .line 64
    .line 65
    const v5, 0xffff

    .line 66
    .line 67
    .line 68
    and-int/2addr v3, v5

    .line 69
    iget v5, p0, LXb/m;->Va:I

    .line 70
    .line 71
    sub-int/2addr v3, v5

    .line 72
    add-int/2addr v3, p2

    .line 73
    const/16 v5, 0x30

    .line 74
    .line 75
    invoke-virtual {p0, p1, v3, v5, v0}, LXb/y;->n([BIIZ)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v3

    .line 79
    iput-object v3, v4, LXb/m$a;->e:Ljava/lang/String;

    .line 80
    .line 81
    sget v3, LYb/f;->b:I

    .line 82
    .line 83
    const/4 v5, 0x4

    .line 84
    if-lt v3, v5, :cond_0

    .line 85
    .line 86
    sget-object v3, LXb/y;->z:LYb/f;

    .line 87
    .line 88
    invoke-virtual {v3, v4}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 92
    .line 93
    move-object v3, v4

    .line 94
    goto :goto_0

    .line 95
    :cond_1
    if-nez v4, :cond_2

    .line 96
    .line 97
    goto :goto_1

    .line 98
    :cond_2
    iget-object p3, v3, LXb/m$a;->a:Ljava/lang/String;

    .line 99
    .line 100
    :goto_1
    iput-object p3, p0, LXb/m;->Xa:Ljava/lang/String;

    .line 101
    .line 102
    sub-int/2addr v2, p2

    .line 103
    return v2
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
    iput p3, p0, LXb/m;->Va:I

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
    iput p1, p0, LXb/m;->Wa:I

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
    const-string v2, "NetServerEnum2Response["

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
    iget v2, p0, LXb/m;->Va:I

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
    iget v2, p0, LXb/m;->Wa:I

    .line 56
    .line 57
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    const-string v2, ",lastName="

    .line 61
    .line 62
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    iget-object v2, p0, LXb/m;->Xa:Ljava/lang/String;

    .line 66
    .line 67
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    const-string v2, "]"

    .line 71
    .line 72
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    invoke-direct {v0, v1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    return-object v0
.end method
