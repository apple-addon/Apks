.class public final Lׅ/en0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Iterable;


# instance fields
.field public A:[J

.field public B:I

.field public H:I

.field public K:I

.field public P:Lׅ/cn0;

.field public X:[Ljava/lang/Object;

.field public p:Lׅ/dn0;

.field public x:Ljava/lang/Object;

.field public y:Z

.field public О:Lׅ/dn0;

.field public Р:I

.field public р:Lׅ/cn0;


# direct methods
.method public constructor <init>(II)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const p2, 0x3f4ccccd    # 0.8f

    .line 5
    .line 6
    .line 7
    invoke-static {p1, p2}, Lׅ/dy0;->B(IF)I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    int-to-float v0, p1

    .line 12
    mul-float v0, v0, p2

    .line 13
    .line 14
    float-to-int p2, v0

    .line 15
    iput p2, p0, Lׅ/en0;->K:I

    .line 16
    .line 17
    add-int/lit8 p2, p1, -0x1

    .line 18
    .line 19
    iput p2, p0, Lׅ/en0;->Р:I

    .line 20
    .line 21
    int-to-long v0, p2

    .line 22
    invoke-static {v0, v1}, Ljava/lang/Long;->numberOfLeadingZeros(J)I

    .line 23
    .line 24
    .line 25
    move-result p2

    .line 26
    iput p2, p0, Lׅ/en0;->H:I

    .line 27
    .line 28
    new-array p2, p1, [J

    .line 29
    .line 30
    iput-object p2, p0, Lׅ/en0;->A:[J

    .line 31
    .line 32
    new-array p1, p1, [Ljava/lang/Object;

    .line 33
    .line 34
    iput-object p1, p0, Lׅ/en0;->X:[Ljava/lang/Object;

    .line 35
    .line 36
    return-void
.end method


# virtual methods
.method public final A(J)I
    .locals 7

    .line 1
    iget-object v0, p0, Lׅ/en0;->A:[J

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lׅ/en0;->х(J)I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    :goto_0
    aget-wide v2, v0, v1

    .line 8
    .line 9
    const-wide/16 v4, 0x0

    .line 10
    .line 11
    cmp-long v6, v2, v4

    .line 12
    .line 13
    if-nez v6, :cond_0

    .line 14
    .line 15
    add-int/lit8 v1, v1, 0x1

    .line 16
    .line 17
    neg-int p1, v1

    .line 18
    return p1

    .line 19
    :cond_0
    cmp-long v4, v2, p1

    .line 20
    .line 21
    if-nez v4, :cond_1

    .line 22
    .line 23
    return v1

    .line 24
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 25
    .line 26
    iget v2, p0, Lׅ/en0;->Р:I

    .line 27
    .line 28
    and-int/2addr v1, v2

    .line 29
    goto :goto_0
.end method

.method public final B(J)Ljava/lang/Object;
    .locals 3

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    cmp-long v2, p1, v0

    .line 4
    .line 5
    if-nez v2, :cond_0

    .line 6
    .line 7
    iget-boolean p1, p0, Lׅ/en0;->y:Z

    .line 8
    .line 9
    if-eqz p1, :cond_1

    .line 10
    .line 11
    iget-object p1, p0, Lׅ/en0;->x:Ljava/lang/Object;

    .line 12
    .line 13
    return-object p1

    .line 14
    :cond_0
    invoke-virtual {p0, p1, p2}, Lׅ/en0;->A(J)I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    if-ltz p1, :cond_1

    .line 19
    .line 20
    iget-object p2, p0, Lׅ/en0;->X:[Ljava/lang/Object;

    .line 21
    .line 22
    aget-object p1, p2, p1

    .line 23
    .line 24
    return-object p1

    .line 25
    :cond_1
    const/4 p1, 0x0

    .line 26
    return-object p1
.end method

.method public final X(J)Ljava/lang/Object;
    .locals 11

    .line 1
    const/4 v0, 0x0

    .line 2
    const-wide/16 v1, 0x0

    .line 3
    .line 4
    cmp-long v3, p1, v1

    .line 5
    .line 6
    if-nez v3, :cond_1

    .line 7
    .line 8
    iget-boolean p1, p0, Lׅ/en0;->y:Z

    .line 9
    .line 10
    if-nez p1, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 p1, 0x0

    .line 14
    iput-boolean p1, p0, Lׅ/en0;->y:Z

    .line 15
    .line 16
    iget-object p1, p0, Lׅ/en0;->x:Ljava/lang/Object;

    .line 17
    .line 18
    iput-object v0, p0, Lׅ/en0;->x:Ljava/lang/Object;

    .line 19
    .line 20
    iget p2, p0, Lׅ/en0;->B:I

    .line 21
    .line 22
    add-int/lit8 p2, p2, -0x1

    .line 23
    .line 24
    iput p2, p0, Lׅ/en0;->B:I

    .line 25
    .line 26
    return-object p1

    .line 27
    :cond_1
    invoke-virtual {p0, p1, p2}, Lׅ/en0;->A(J)I

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    if-gez p1, :cond_2

    .line 32
    .line 33
    :goto_0
    return-object v0

    .line 34
    :cond_2
    iget-object p2, p0, Lׅ/en0;->A:[J

    .line 35
    .line 36
    iget-object v3, p0, Lׅ/en0;->X:[Ljava/lang/Object;

    .line 37
    .line 38
    aget-object v4, v3, p1

    .line 39
    .line 40
    iget v5, p0, Lׅ/en0;->Р:I

    .line 41
    .line 42
    add-int/lit8 v6, p1, 0x1

    .line 43
    .line 44
    :goto_1
    and-int/2addr v6, v5

    .line 45
    aget-wide v7, p2, v6

    .line 46
    .line 47
    cmp-long v9, v7, v1

    .line 48
    .line 49
    if-eqz v9, :cond_4

    .line 50
    .line 51
    invoke-virtual {p0, v7, v8}, Lׅ/en0;->х(J)I

    .line 52
    .line 53
    .line 54
    move-result v9

    .line 55
    sub-int v10, v6, v9

    .line 56
    .line 57
    and-int/2addr v10, v5

    .line 58
    sub-int v9, p1, v9

    .line 59
    .line 60
    and-int/2addr v9, v5

    .line 61
    if-le v10, v9, :cond_3

    .line 62
    .line 63
    aput-wide v7, p2, p1

    .line 64
    .line 65
    aget-object v7, v3, v6

    .line 66
    .line 67
    aput-object v7, v3, p1

    .line 68
    .line 69
    move p1, v6

    .line 70
    :cond_3
    add-int/lit8 v6, v6, 0x1

    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_4
    aput-object v0, v3, p1

    .line 74
    .line 75
    aput-wide v1, p2, p1

    .line 76
    .line 77
    iget p1, p0, Lׅ/en0;->B:I

    .line 78
    .line 79
    add-int/lit8 p1, p1, -0x1

    .line 80
    .line 81
    iput p1, p0, Lׅ/en0;->B:I

    .line 82
    .line 83
    return-object v4
.end method

.method public final clear()V
    .locals 4

    .line 1
    iget v0, p0, Lׅ/en0;->B:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x0

    .line 7
    iput v0, p0, Lׅ/en0;->B:I

    .line 8
    .line 9
    iget-object v1, p0, Lׅ/en0;->A:[J

    .line 10
    .line 11
    const-wide/16 v2, 0x0

    .line 12
    .line 13
    invoke-static {v1, v2, v3}, Ljava/util/Arrays;->fill([JJ)V

    .line 14
    .line 15
    .line 16
    iget-object v1, p0, Lׅ/en0;->X:[Ljava/lang/Object;

    .line 17
    .line 18
    const/4 v2, 0x0

    .line 19
    invoke-static {v1, v2}, Ljava/util/Arrays;->fill([Ljava/lang/Object;Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    iput-object v2, p0, Lׅ/en0;->x:Ljava/lang/Object;

    .line 23
    .line 24
    iput-boolean v0, p0, Lׅ/en0;->y:Z

    .line 25
    .line 26
    return-void
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 10

    .line 1
    if-ne p1, p0, :cond_0

    .line 2
    .line 3
    goto/16 :goto_3

    .line 4
    .line 5
    :cond_0
    instance-of v0, p1, Lׅ/en0;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    if-nez v0, :cond_1

    .line 9
    .line 10
    goto :goto_2

    .line 11
    :cond_1
    check-cast p1, Lׅ/en0;

    .line 12
    .line 13
    iget v0, p1, Lׅ/en0;->B:I

    .line 14
    .line 15
    iget v2, p0, Lׅ/en0;->B:I

    .line 16
    .line 17
    if-eq v0, v2, :cond_2

    .line 18
    .line 19
    goto :goto_2

    .line 20
    :cond_2
    iget-boolean v0, p1, Lׅ/en0;->y:Z

    .line 21
    .line 22
    iget-boolean v2, p0, Lׅ/en0;->y:Z

    .line 23
    .line 24
    if-eq v0, v2, :cond_3

    .line 25
    .line 26
    goto :goto_2

    .line 27
    :cond_3
    if-eqz v2, :cond_5

    .line 28
    .line 29
    iget-object v0, p1, Lׅ/en0;->x:Ljava/lang/Object;

    .line 30
    .line 31
    if-nez v0, :cond_4

    .line 32
    .line 33
    iget-object v0, p0, Lׅ/en0;->x:Ljava/lang/Object;

    .line 34
    .line 35
    if-eqz v0, :cond_5

    .line 36
    .line 37
    goto :goto_2

    .line 38
    :cond_4
    iget-object v2, p0, Lׅ/en0;->x:Ljava/lang/Object;

    .line 39
    .line 40
    invoke-virtual {v0, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-nez v0, :cond_5

    .line 45
    .line 46
    goto :goto_2

    .line 47
    :cond_5
    iget-object v0, p0, Lׅ/en0;->A:[J

    .line 48
    .line 49
    iget-object v2, p0, Lׅ/en0;->X:[Ljava/lang/Object;

    .line 50
    .line 51
    array-length v3, v0

    .line 52
    const/4 v4, 0x0

    .line 53
    :goto_0
    if-ge v4, v3, :cond_a

    .line 54
    .line 55
    aget-wide v5, v0, v4

    .line 56
    .line 57
    const-wide/16 v7, 0x0

    .line 58
    .line 59
    cmp-long v9, v5, v7

    .line 60
    .line 61
    if-eqz v9, :cond_9

    .line 62
    .line 63
    aget-object v7, v2, v4

    .line 64
    .line 65
    if-nez v7, :cond_8

    .line 66
    .line 67
    if-nez v9, :cond_6

    .line 68
    .line 69
    iget-boolean v5, p1, Lׅ/en0;->y:Z

    .line 70
    .line 71
    if-eqz v5, :cond_7

    .line 72
    .line 73
    iget-object v5, p1, Lׅ/en0;->x:Ljava/lang/Object;

    .line 74
    .line 75
    goto :goto_1

    .line 76
    :cond_6
    invoke-virtual {p1, v5, v6}, Lׅ/en0;->A(J)I

    .line 77
    .line 78
    .line 79
    move-result v5

    .line 80
    if-ltz v5, :cond_7

    .line 81
    .line 82
    iget-object v6, p1, Lׅ/en0;->X:[Ljava/lang/Object;

    .line 83
    .line 84
    aget-object v5, v6, v5

    .line 85
    .line 86
    goto :goto_1

    .line 87
    :cond_7
    sget-object v5, Lׅ/cy0;->p:Ljava/lang/Object;

    .line 88
    .line 89
    :goto_1
    if-eqz v5, :cond_9

    .line 90
    .line 91
    goto :goto_2

    .line 92
    :cond_8
    invoke-virtual {p1, v5, v6}, Lׅ/en0;->B(J)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v5

    .line 96
    invoke-virtual {v7, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    move-result v5

    .line 100
    if-nez v5, :cond_9

    .line 101
    .line 102
    :goto_2
    return v1

    .line 103
    :cond_9
    add-int/lit8 v4, v4, 0x1

    .line 104
    .line 105
    goto :goto_0

    .line 106
    :cond_a
    :goto_3
    const/4 p1, 0x1

    .line 107
    return p1
.end method

.method public final hashCode()I
    .locals 11

    .line 1
    iget v0, p0, Lׅ/en0;->B:I

    .line 2
    .line 3
    iget-boolean v1, p0, Lׅ/en0;->y:Z

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    iget-object v1, p0, Lׅ/en0;->x:Ljava/lang/Object;

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    add-int/2addr v0, v1

    .line 16
    :cond_0
    iget-object v1, p0, Lׅ/en0;->A:[J

    .line 17
    .line 18
    iget-object v2, p0, Lׅ/en0;->X:[Ljava/lang/Object;

    .line 19
    .line 20
    array-length v3, v1

    .line 21
    const/4 v4, 0x0

    .line 22
    :goto_0
    if-ge v4, v3, :cond_2

    .line 23
    .line 24
    aget-wide v5, v1, v4

    .line 25
    .line 26
    const-wide/16 v7, 0x0

    .line 27
    .line 28
    cmp-long v9, v5, v7

    .line 29
    .line 30
    if-eqz v9, :cond_1

    .line 31
    .line 32
    int-to-long v7, v0

    .line 33
    const-wide/16 v9, 0x1f

    .line 34
    .line 35
    mul-long v5, v5, v9

    .line 36
    .line 37
    add-long/2addr v5, v7

    .line 38
    long-to-int v0, v5

    .line 39
    aget-object v5, v2, v4

    .line 40
    .line 41
    if-eqz v5, :cond_1

    .line 42
    .line 43
    invoke-virtual {v5}, Ljava/lang/Object;->hashCode()I

    .line 44
    .line 45
    .line 46
    move-result v5

    .line 47
    add-int/2addr v5, v0

    .line 48
    move v0, v5

    .line 49
    :cond_1
    add-int/lit8 v4, v4, 0x1

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_2
    return v0
.end method

.method public final iterator()Ljava/util/Iterator;
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/en0;->P:Lׅ/cn0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lׅ/cn0;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lׅ/cn0;-><init>(Lׅ/en0;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lׅ/en0;->P:Lׅ/cn0;

    .line 11
    .line 12
    new-instance v0, Lׅ/cn0;

    .line 13
    .line 14
    invoke-direct {v0, p0}, Lׅ/cn0;-><init>(Lׅ/en0;)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lׅ/en0;->р:Lׅ/cn0;

    .line 18
    .line 19
    :cond_0
    iget-object v0, p0, Lׅ/en0;->P:Lׅ/cn0;

    .line 20
    .line 21
    iget-boolean v1, v0, Lׅ/vf0;->y:Z

    .line 22
    .line 23
    const/4 v2, 0x0

    .line 24
    const/4 v3, 0x1

    .line 25
    if-nez v1, :cond_1

    .line 26
    .line 27
    invoke-virtual {v0}, Lׅ/vf0;->А()V

    .line 28
    .line 29
    .line 30
    iget-object v0, p0, Lׅ/en0;->P:Lׅ/cn0;

    .line 31
    .line 32
    iput-boolean v3, v0, Lׅ/vf0;->y:Z

    .line 33
    .line 34
    iget-object v1, p0, Lׅ/en0;->р:Lׅ/cn0;

    .line 35
    .line 36
    iput-boolean v2, v1, Lׅ/vf0;->y:Z

    .line 37
    .line 38
    return-object v0

    .line 39
    :cond_1
    iget-object v0, p0, Lׅ/en0;->р:Lׅ/cn0;

    .line 40
    .line 41
    invoke-virtual {v0}, Lׅ/vf0;->А()V

    .line 42
    .line 43
    .line 44
    iget-object v0, p0, Lׅ/en0;->р:Lׅ/cn0;

    .line 45
    .line 46
    iput-boolean v3, v0, Lׅ/vf0;->y:Z

    .line 47
    .line 48
    iget-object v1, p0, Lׅ/en0;->P:Lׅ/cn0;

    .line 49
    .line 50
    iput-boolean v2, v1, Lׅ/vf0;->y:Z

    .line 51
    .line 52
    return-object v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 10

    .line 1
    iget v0, p0, Lׅ/en0;->B:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const-string v0, "[]"

    .line 6
    .line 7
    return-object v0

    .line 8
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 9
    .line 10
    const/16 v1, 0x20

    .line 11
    .line 12
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 13
    .line 14
    .line 15
    const/16 v1, 0x5b

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    iget-object v1, p0, Lׅ/en0;->A:[J

    .line 21
    .line 22
    iget-object v2, p0, Lׅ/en0;->X:[Ljava/lang/Object;

    .line 23
    .line 24
    array-length v3, v1

    .line 25
    iget-boolean v4, p0, Lׅ/en0;->y:Z

    .line 26
    .line 27
    const/16 v5, 0x3d

    .line 28
    .line 29
    const-wide/16 v6, 0x0

    .line 30
    .line 31
    if-eqz v4, :cond_1

    .line 32
    .line 33
    const-string v4, "0="

    .line 34
    .line 35
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    iget-object v4, p0, Lׅ/en0;->x:Ljava/lang/Object;

    .line 39
    .line 40
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    goto :goto_2

    .line 44
    :cond_1
    :goto_0
    add-int/lit8 v4, v3, -0x1

    .line 45
    .line 46
    if-lez v3, :cond_3

    .line 47
    .line 48
    aget-wide v8, v1, v4

    .line 49
    .line 50
    cmp-long v3, v8, v6

    .line 51
    .line 52
    if-nez v3, :cond_2

    .line 53
    .line 54
    move v3, v4

    .line 55
    goto :goto_0

    .line 56
    :cond_2
    invoke-virtual {v0, v8, v9}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    aget-object v3, v2, v4

    .line 63
    .line 64
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    :cond_3
    :goto_1
    move v3, v4

    .line 68
    :goto_2
    add-int/lit8 v4, v3, -0x1

    .line 69
    .line 70
    if-lez v3, :cond_5

    .line 71
    .line 72
    aget-wide v8, v1, v4

    .line 73
    .line 74
    cmp-long v3, v8, v6

    .line 75
    .line 76
    if-nez v3, :cond_4

    .line 77
    .line 78
    goto :goto_1

    .line 79
    :cond_4
    const-string v3, ", "

    .line 80
    .line 81
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    invoke-virtual {v0, v8, v9}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    aget-object v3, v2, v4

    .line 91
    .line 92
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    goto :goto_1

    .line 96
    :cond_5
    const/16 v1, 0x5d

    .line 97
    .line 98
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    return-object v0
.end method

.method public final А()Lׅ/dn0;
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/en0;->p:Lׅ/dn0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lׅ/dn0;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lׅ/vf0;-><init>(Lׅ/en0;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lׅ/en0;->p:Lׅ/dn0;

    .line 11
    .line 12
    new-instance v0, Lׅ/dn0;

    .line 13
    .line 14
    invoke-direct {v0, p0}, Lׅ/vf0;-><init>(Lׅ/en0;)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lׅ/en0;->О:Lׅ/dn0;

    .line 18
    .line 19
    :cond_0
    iget-object v0, p0, Lׅ/en0;->p:Lׅ/dn0;

    .line 20
    .line 21
    iget-boolean v1, v0, Lׅ/vf0;->y:Z

    .line 22
    .line 23
    const/4 v2, 0x0

    .line 24
    const/4 v3, 0x1

    .line 25
    if-nez v1, :cond_1

    .line 26
    .line 27
    invoke-virtual {v0}, Lׅ/vf0;->А()V

    .line 28
    .line 29
    .line 30
    iget-object v0, p0, Lׅ/en0;->p:Lׅ/dn0;

    .line 31
    .line 32
    iput-boolean v3, v0, Lׅ/vf0;->y:Z

    .line 33
    .line 34
    iget-object v1, p0, Lׅ/en0;->О:Lׅ/dn0;

    .line 35
    .line 36
    iput-boolean v2, v1, Lׅ/vf0;->y:Z

    .line 37
    .line 38
    return-object v0

    .line 39
    :cond_1
    iget-object v0, p0, Lׅ/en0;->О:Lׅ/dn0;

    .line 40
    .line 41
    invoke-virtual {v0}, Lׅ/vf0;->А()V

    .line 42
    .line 43
    .line 44
    iget-object v0, p0, Lׅ/en0;->О:Lׅ/dn0;

    .line 45
    .line 46
    iput-boolean v3, v0, Lׅ/vf0;->y:Z

    .line 47
    .line 48
    iget-object v1, p0, Lׅ/en0;->p:Lׅ/dn0;

    .line 49
    .line 50
    iput-boolean v2, v1, Lׅ/vf0;->y:Z

    .line 51
    .line 52
    return-object v0
.end method

.method public final Х(JLjava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    const/4 v0, 0x1

    .line 2
    const-wide/16 v1, 0x0

    .line 3
    .line 4
    cmp-long v3, p1, v1

    .line 5
    .line 6
    if-nez v3, :cond_1

    .line 7
    .line 8
    iget-object p1, p0, Lׅ/en0;->x:Ljava/lang/Object;

    .line 9
    .line 10
    iput-object p3, p0, Lׅ/en0;->x:Ljava/lang/Object;

    .line 11
    .line 12
    iget-boolean p2, p0, Lׅ/en0;->y:Z

    .line 13
    .line 14
    if-nez p2, :cond_0

    .line 15
    .line 16
    iput-boolean v0, p0, Lׅ/en0;->y:Z

    .line 17
    .line 18
    iget p2, p0, Lׅ/en0;->B:I

    .line 19
    .line 20
    add-int/2addr p2, v0

    .line 21
    iput p2, p0, Lׅ/en0;->B:I

    .line 22
    .line 23
    :cond_0
    return-object p1

    .line 24
    :cond_1
    invoke-virtual {p0, p1, p2}, Lׅ/en0;->A(J)I

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    if-ltz v3, :cond_2

    .line 29
    .line 30
    iget-object p1, p0, Lׅ/en0;->X:[Ljava/lang/Object;

    .line 31
    .line 32
    aget-object p2, p1, v3

    .line 33
    .line 34
    aput-object p3, p1, v3

    .line 35
    .line 36
    return-object p2

    .line 37
    :cond_2
    add-int/2addr v3, v0

    .line 38
    neg-int v3, v3

    .line 39
    iget-object v4, p0, Lׅ/en0;->A:[J

    .line 40
    .line 41
    aput-wide p1, v4, v3

    .line 42
    .line 43
    iget-object p1, p0, Lׅ/en0;->X:[Ljava/lang/Object;

    .line 44
    .line 45
    aput-object p3, p1, v3

    .line 46
    .line 47
    iget p1, p0, Lׅ/en0;->B:I

    .line 48
    .line 49
    add-int/2addr p1, v0

    .line 50
    iput p1, p0, Lׅ/en0;->B:I

    .line 51
    .line 52
    iget p2, p0, Lׅ/en0;->K:I

    .line 53
    .line 54
    if-lt p1, p2, :cond_5

    .line 55
    .line 56
    array-length p1, v4

    .line 57
    shl-int/2addr p1, v0

    .line 58
    array-length p2, v4

    .line 59
    int-to-float p3, p1

    .line 60
    const v0, 0x3f4ccccd    # 0.8f

    .line 61
    .line 62
    .line 63
    mul-float p3, p3, v0

    .line 64
    .line 65
    float-to-int p3, p3

    .line 66
    iput p3, p0, Lׅ/en0;->K:I

    .line 67
    .line 68
    add-int/lit8 p3, p1, -0x1

    .line 69
    .line 70
    iput p3, p0, Lׅ/en0;->Р:I

    .line 71
    .line 72
    int-to-long v3, p3

    .line 73
    invoke-static {v3, v4}, Ljava/lang/Long;->numberOfLeadingZeros(J)I

    .line 74
    .line 75
    .line 76
    move-result p3

    .line 77
    iput p3, p0, Lׅ/en0;->H:I

    .line 78
    .line 79
    iget-object p3, p0, Lׅ/en0;->A:[J

    .line 80
    .line 81
    iget-object v0, p0, Lׅ/en0;->X:[Ljava/lang/Object;

    .line 82
    .line 83
    new-array v3, p1, [J

    .line 84
    .line 85
    iput-object v3, p0, Lׅ/en0;->A:[J

    .line 86
    .line 87
    new-array p1, p1, [Ljava/lang/Object;

    .line 88
    .line 89
    iput-object p1, p0, Lׅ/en0;->X:[Ljava/lang/Object;

    .line 90
    .line 91
    iget p1, p0, Lׅ/en0;->B:I

    .line 92
    .line 93
    if-lez p1, :cond_5

    .line 94
    .line 95
    const/4 p1, 0x0

    .line 96
    :goto_0
    if-ge p1, p2, :cond_5

    .line 97
    .line 98
    aget-wide v3, p3, p1

    .line 99
    .line 100
    cmp-long v5, v3, v1

    .line 101
    .line 102
    if-eqz v5, :cond_4

    .line 103
    .line 104
    aget-object v5, v0, p1

    .line 105
    .line 106
    iget-object v6, p0, Lׅ/en0;->A:[J

    .line 107
    .line 108
    invoke-virtual {p0, v3, v4}, Lׅ/en0;->х(J)I

    .line 109
    .line 110
    .line 111
    move-result v7

    .line 112
    :goto_1
    aget-wide v8, v6, v7

    .line 113
    .line 114
    cmp-long v10, v8, v1

    .line 115
    .line 116
    if-nez v10, :cond_3

    .line 117
    .line 118
    aput-wide v3, v6, v7

    .line 119
    .line 120
    iget-object v3, p0, Lׅ/en0;->X:[Ljava/lang/Object;

    .line 121
    .line 122
    aput-object v5, v3, v7

    .line 123
    .line 124
    goto :goto_2

    .line 125
    :cond_3
    add-int/lit8 v7, v7, 0x1

    .line 126
    .line 127
    iget v8, p0, Lׅ/en0;->Р:I

    .line 128
    .line 129
    and-int/2addr v7, v8

    .line 130
    goto :goto_1

    .line 131
    :cond_4
    :goto_2
    add-int/lit8 p1, p1, 0x1

    .line 132
    .line 133
    goto :goto_0

    .line 134
    :cond_5
    const/4 p1, 0x0

    .line 135
    return-object p1
.end method

.method public final х(J)I
    .locals 2

    .line 1
    const/16 v0, 0x20

    .line 2
    .line 3
    ushr-long v0, p1, v0

    .line 4
    .line 5
    xor-long/2addr p1, v0

    .line 6
    const-wide v0, -0x61c8864680b583ebL

    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    mul-long p1, p1, v0

    .line 12
    .line 13
    iget v0, p0, Lׅ/en0;->H:I

    .line 14
    .line 15
    ushr-long/2addr p1, v0

    .line 16
    long-to-int p2, p1

    .line 17
    return p2
.end method
