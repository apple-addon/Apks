.class public Lqb/i;
.super Lpb/a;
.source "SourceFile"


# instance fields
.field public R4:I

.field public R8:J

.field public Sa:[Lqb/a;

.field public Ta:Z

.field public ba:[Lqb/a;

.field public h5:B

.field public h6:B


# direct methods
.method public constructor <init>(Ldb/i;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lpb/a;-><init>(Ldb/i;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public D0([BI)I
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Llb/h;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    move v2, p2

    .line 3
    const/4 v1, 0x0

    .line 4
    :goto_0
    iget-object v3, p0, Lqb/i;->Sa:[Lqb/a;

    .line 5
    .line 6
    array-length v4, v3

    .line 7
    if-ge v1, v4, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lqb/i;->d1()Lqb/a;

    .line 10
    .line 11
    .line 12
    move-result-object v4

    .line 13
    aput-object v4, v3, v1

    .line 14
    .line 15
    iget-object v3, p0, Lqb/i;->Sa:[Lqb/a;

    .line 16
    .line 17
    aget-object v3, v3, v1

    .line 18
    .line 19
    array-length v4, p1

    .line 20
    invoke-virtual {v3, p1, v2, v4}, Lqb/a;->g([BII)I

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    add-int/2addr v2, v3

    .line 25
    add-int/lit8 v1, v1, 0x1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    :goto_1
    iget-object v1, p0, Lqb/i;->ba:[Lqb/a;

    .line 29
    .line 30
    array-length v3, v1

    .line 31
    if-ge v0, v3, :cond_1

    .line 32
    .line 33
    invoke-virtual {p0}, Lqb/i;->d1()Lqb/a;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    aput-object v3, v1, v0

    .line 38
    .line 39
    iget-object v1, p0, Lqb/i;->ba:[Lqb/a;

    .line 40
    .line 41
    aget-object v1, v1, v0

    .line 42
    .line 43
    array-length v3, p1

    .line 44
    invoke-virtual {v1, p1, v2, v3}, Lqb/a;->g([BII)I

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    add-int/2addr v2, v1

    .line 49
    add-int/lit8 v0, v0, 0x1

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_1
    sub-int/2addr p2, v2

    .line 53
    return p2
.end method

.method public F0([BI)I
    .locals 2

    .line 1
    invoke-static {p1, p2}, LFb/a;->a([BI)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iput v0, p0, Lqb/i;->R4:I

    .line 6
    .line 7
    add-int/lit8 v0, p2, 0x2

    .line 8
    .line 9
    aget-byte v0, p1, v0

    .line 10
    .line 11
    iput-byte v0, p0, Lqb/i;->h5:B

    .line 12
    .line 13
    const/16 v1, 0x10

    .line 14
    .line 15
    and-int/2addr v0, v1

    .line 16
    if-ne v0, v1, :cond_0

    .line 17
    .line 18
    const/4 v0, 0x1

    .line 19
    iput-boolean v0, p0, Lqb/i;->Ta:Z

    .line 20
    .line 21
    :cond_0
    add-int/lit8 v0, p2, 0x3

    .line 22
    .line 23
    aget-byte v0, p1, v0

    .line 24
    .line 25
    iput-byte v0, p0, Lqb/i;->h6:B

    .line 26
    .line 27
    add-int/lit8 v0, p2, 0x4

    .line 28
    .line 29
    invoke-static {p1, v0}, LFb/a;->b([BI)I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    int-to-long v0, v0

    .line 34
    iput-wide v0, p0, Lqb/i;->R8:J

    .line 35
    .line 36
    add-int/lit8 v0, p2, 0x8

    .line 37
    .line 38
    invoke-static {p1, v0}, LFb/a;->a([BI)I

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    new-array v0, v0, [Lqb/a;

    .line 43
    .line 44
    iput-object v0, p0, Lqb/i;->Sa:[Lqb/a;

    .line 45
    .line 46
    add-int/lit8 v0, p2, 0xa

    .line 47
    .line 48
    invoke-static {p1, v0}, LFb/a;->a([BI)I

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    new-array p1, p1, [Lqb/a;

    .line 53
    .line 54
    iput-object p1, p0, Lqb/i;->ba:[Lqb/a;

    .line 55
    .line 56
    add-int/lit8 p1, p2, 0xc

    .line 57
    .line 58
    sub-int/2addr p2, p1

    .line 59
    return p2
.end method

.method public T0([BI)I
    .locals 6

    .line 1
    iget-object v0, p0, Lqb/i;->Sa:[Lqb/a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    array-length v2, v0

    .line 7
    move v4, p2

    .line 8
    const/4 v3, 0x0

    .line 9
    :goto_0
    if-ge v3, v2, :cond_1

    .line 10
    .line 11
    aget-object v5, v0, v3

    .line 12
    .line 13
    invoke-virtual {v5, p1, v4}, Lqb/a;->k([BI)I

    .line 14
    .line 15
    .line 16
    move-result v5

    .line 17
    add-int/2addr v4, v5

    .line 18
    add-int/lit8 v3, v3, 0x1

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move v4, p2

    .line 22
    :cond_1
    iget-object v0, p0, Lqb/i;->ba:[Lqb/a;

    .line 23
    .line 24
    if-eqz v0, :cond_2

    .line 25
    .line 26
    array-length v2, v0

    .line 27
    :goto_1
    if-ge v1, v2, :cond_2

    .line 28
    .line 29
    aget-object v3, v0, v1

    .line 30
    .line 31
    invoke-virtual {v3, p1, v4}, Lqb/a;->k([BI)I

    .line 32
    .line 33
    .line 34
    move-result v3

    .line 35
    add-int/2addr v4, v3

    .line 36
    add-int/lit8 v1, v1, 0x1

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_2
    sub-int/2addr p2, v4

    .line 40
    return p2
.end method

.method public V0([BI)I
    .locals 6

    .line 1
    iget v0, p0, Lqb/i;->R4:I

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
    iget-byte v1, p0, Lqb/i;->h5:B

    .line 10
    .line 11
    aput-byte v1, p1, v0

    .line 12
    .line 13
    add-int/lit8 v0, p2, 0x3

    .line 14
    .line 15
    iget-byte v1, p0, Lqb/i;->h6:B

    .line 16
    .line 17
    aput-byte v1, p1, v0

    .line 18
    .line 19
    add-int/lit8 v0, p2, 0x4

    .line 20
    .line 21
    iget-wide v1, p0, Lqb/i;->R8:J

    .line 22
    .line 23
    invoke-static {v1, v2, p1, v0}, LFb/a;->g(J[BI)V

    .line 24
    .line 25
    .line 26
    add-int/lit8 v0, p2, 0x8

    .line 27
    .line 28
    iget-object v1, p0, Lqb/i;->Sa:[Lqb/a;

    .line 29
    .line 30
    const-wide/16 v2, 0x0

    .line 31
    .line 32
    if-eqz v1, :cond_0

    .line 33
    .line 34
    array-length v1, v1

    .line 35
    int-to-long v4, v1

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    move-wide v4, v2

    .line 38
    :goto_0
    invoke-static {v4, v5, p1, v0}, LFb/a;->f(J[BI)V

    .line 39
    .line 40
    .line 41
    add-int/lit8 v0, p2, 0xa

    .line 42
    .line 43
    iget-object v1, p0, Lqb/i;->ba:[Lqb/a;

    .line 44
    .line 45
    if-eqz v1, :cond_1

    .line 46
    .line 47
    array-length v1, v1

    .line 48
    int-to-long v2, v1

    .line 49
    :cond_1
    invoke-static {v2, v3, p1, v0}, LFb/a;->f(J[BI)V

    .line 50
    .line 51
    .line 52
    add-int/lit8 p1, p2, 0xc

    .line 53
    .line 54
    sub-int/2addr p2, p1

    .line 55
    return p2
.end method

.method public final d1()Lqb/a;
    .locals 2

    .line 1
    new-instance v0, Lqb/a;

    .line 2
    .line 3
    iget-boolean v1, p0, Lqb/i;->Ta:Z

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lqb/a;-><init>(Z)V

    .line 6
    .line 7
    .line 8
    return-object v0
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
    const-string v2, "SmbComLockingAndX["

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-super {p0}, Lpb/a;->toString()Ljava/lang/String;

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
    iget v2, p0, Lqb/i;->R4:I

    .line 26
    .line 27
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string v2, ",typeOfLock="

    .line 31
    .line 32
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    iget-byte v2, p0, Lqb/i;->h5:B

    .line 36
    .line 37
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    const-string v2, ",newOplockLevel="

    .line 41
    .line 42
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    iget-byte v2, p0, Lqb/i;->h6:B

    .line 46
    .line 47
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    const-string v2, "]"

    .line 51
    .line 52
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    invoke-direct {v0, v1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    return-object v0
.end method
