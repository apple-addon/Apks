.class public final Lׅ/un0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Iterable;


# instance fields
.field public A:[J

.field public B:I

.field public H:I

.field public K:I

.field public P:Lׅ/ig0;

.field public X:[I

.field public x:I

.field public y:Z

.field public Р:I

.field public р:Lׅ/ig0;


# direct methods
.method public constructor <init>(I)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const v0, 0x3f4ccccd    # 0.8f

    .line 5
    .line 6
    .line 7
    invoke-static {p1, v0}, Lׅ/jz0;->B(IF)I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    int-to-float v1, p1

    .line 12
    mul-float v1, v1, v0

    .line 13
    .line 14
    float-to-int v0, v1

    .line 15
    iput v0, p0, Lׅ/un0;->K:I

    .line 16
    .line 17
    add-int/lit8 v0, p1, -0x1

    .line 18
    .line 19
    iput v0, p0, Lׅ/un0;->Р:I

    .line 20
    .line 21
    int-to-long v0, v0

    .line 22
    invoke-static {v0, v1}, Ljava/lang/Long;->numberOfLeadingZeros(J)I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    iput v0, p0, Lׅ/un0;->H:I

    .line 27
    .line 28
    new-array v0, p1, [J

    .line 29
    .line 30
    iput-object v0, p0, Lׅ/un0;->A:[J

    .line 31
    .line 32
    new-array p1, p1, [I

    .line 33
    .line 34
    iput-object p1, p0, Lׅ/un0;->X:[I

    .line 35
    .line 36
    return-void
.end method


# virtual methods
.method public final A(IJ)V
    .locals 11

    .line 1
    const/4 v0, 0x1

    .line 2
    const-wide/16 v1, 0x0

    .line 3
    .line 4
    cmp-long v3, p2, v1

    .line 5
    .line 6
    if-nez v3, :cond_0

    .line 7
    .line 8
    iput p1, p0, Lׅ/un0;->x:I

    .line 9
    .line 10
    iget-boolean p1, p0, Lׅ/un0;->y:Z

    .line 11
    .line 12
    if-nez p1, :cond_4

    .line 13
    .line 14
    iput-boolean v0, p0, Lׅ/un0;->y:Z

    .line 15
    .line 16
    iget p1, p0, Lׅ/un0;->B:I

    .line 17
    .line 18
    add-int/2addr p1, v0

    .line 19
    iput p1, p0, Lׅ/un0;->B:I

    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    invoke-virtual {p0, p2, p3}, Lׅ/un0;->А(J)I

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    if-ltz v3, :cond_1

    .line 27
    .line 28
    iget-object p2, p0, Lׅ/un0;->X:[I

    .line 29
    .line 30
    aput p1, p2, v3

    .line 31
    .line 32
    return-void

    .line 33
    :cond_1
    add-int/2addr v3, v0

    .line 34
    neg-int v3, v3

    .line 35
    iget-object v4, p0, Lׅ/un0;->A:[J

    .line 36
    .line 37
    aput-wide p2, v4, v3

    .line 38
    .line 39
    iget-object p2, p0, Lׅ/un0;->X:[I

    .line 40
    .line 41
    aput p1, p2, v3

    .line 42
    .line 43
    iget p1, p0, Lׅ/un0;->B:I

    .line 44
    .line 45
    add-int/2addr p1, v0

    .line 46
    iput p1, p0, Lׅ/un0;->B:I

    .line 47
    .line 48
    iget p2, p0, Lׅ/un0;->K:I

    .line 49
    .line 50
    if-lt p1, p2, :cond_4

    .line 51
    .line 52
    array-length p1, v4

    .line 53
    shl-int/2addr p1, v0

    .line 54
    array-length p2, v4

    .line 55
    int-to-float p3, p1

    .line 56
    const v0, 0x3f4ccccd    # 0.8f

    .line 57
    .line 58
    .line 59
    mul-float p3, p3, v0

    .line 60
    .line 61
    float-to-int p3, p3

    .line 62
    iput p3, p0, Lׅ/un0;->K:I

    .line 63
    .line 64
    add-int/lit8 p3, p1, -0x1

    .line 65
    .line 66
    iput p3, p0, Lׅ/un0;->Р:I

    .line 67
    .line 68
    int-to-long v3, p3

    .line 69
    invoke-static {v3, v4}, Ljava/lang/Long;->numberOfLeadingZeros(J)I

    .line 70
    .line 71
    .line 72
    move-result p3

    .line 73
    iput p3, p0, Lׅ/un0;->H:I

    .line 74
    .line 75
    iget-object p3, p0, Lׅ/un0;->A:[J

    .line 76
    .line 77
    iget-object v0, p0, Lׅ/un0;->X:[I

    .line 78
    .line 79
    new-array v3, p1, [J

    .line 80
    .line 81
    iput-object v3, p0, Lׅ/un0;->A:[J

    .line 82
    .line 83
    new-array p1, p1, [I

    .line 84
    .line 85
    iput-object p1, p0, Lׅ/un0;->X:[I

    .line 86
    .line 87
    iget p1, p0, Lׅ/un0;->B:I

    .line 88
    .line 89
    if-lez p1, :cond_4

    .line 90
    .line 91
    const/4 p1, 0x0

    .line 92
    :goto_0
    if-ge p1, p2, :cond_4

    .line 93
    .line 94
    aget-wide v3, p3, p1

    .line 95
    .line 96
    cmp-long v5, v3, v1

    .line 97
    .line 98
    if-eqz v5, :cond_3

    .line 99
    .line 100
    aget v5, v0, p1

    .line 101
    .line 102
    iget-object v6, p0, Lׅ/un0;->A:[J

    .line 103
    .line 104
    const/16 v7, 0x20

    .line 105
    .line 106
    ushr-long v7, v3, v7

    .line 107
    .line 108
    xor-long/2addr v7, v3

    .line 109
    const-wide v9, -0x61c8864680b583ebL

    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    mul-long v7, v7, v9

    .line 115
    .line 116
    iget v9, p0, Lׅ/un0;->H:I

    .line 117
    .line 118
    ushr-long/2addr v7, v9

    .line 119
    long-to-int v8, v7

    .line 120
    :goto_1
    aget-wide v9, v6, v8

    .line 121
    .line 122
    cmp-long v7, v9, v1

    .line 123
    .line 124
    if-nez v7, :cond_2

    .line 125
    .line 126
    aput-wide v3, v6, v8

    .line 127
    .line 128
    iget-object v3, p0, Lׅ/un0;->X:[I

    .line 129
    .line 130
    aput v5, v3, v8

    .line 131
    .line 132
    goto :goto_2

    .line 133
    :cond_2
    add-int/lit8 v8, v8, 0x1

    .line 134
    .line 135
    iget v7, p0, Lׅ/un0;->Р:I

    .line 136
    .line 137
    and-int/2addr v8, v7

    .line 138
    goto :goto_1

    .line 139
    :cond_3
    :goto_2
    add-int/lit8 p1, p1, 0x1

    .line 140
    .line 141
    goto :goto_0

    .line 142
    :cond_4
    return-void
.end method

.method public final B(IJ)I
    .locals 3

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    cmp-long v2, p2, v0

    .line 4
    .line 5
    if-nez v2, :cond_0

    .line 6
    .line 7
    iget-boolean p2, p0, Lׅ/un0;->y:Z

    .line 8
    .line 9
    if-eqz p2, :cond_1

    .line 10
    .line 11
    iget p1, p0, Lׅ/un0;->x:I

    .line 12
    .line 13
    return p1

    .line 14
    :cond_0
    invoke-virtual {p0, p2, p3}, Lׅ/un0;->А(J)I

    .line 15
    .line 16
    .line 17
    move-result p2

    .line 18
    if-ltz p2, :cond_1

    .line 19
    .line 20
    iget-object p1, p0, Lׅ/un0;->X:[I

    .line 21
    .line 22
    aget p1, p1, p2

    .line 23
    .line 24
    :cond_1
    return p1
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 11

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p1, p0, :cond_0

    .line 3
    .line 4
    goto :goto_3

    .line 5
    :cond_0
    instance-of v1, p1, Lׅ/un0;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    goto :goto_2

    .line 11
    :cond_1
    check-cast p1, Lׅ/un0;

    .line 12
    .line 13
    iget v1, p1, Lׅ/un0;->B:I

    .line 14
    .line 15
    iget v3, p0, Lׅ/un0;->B:I

    .line 16
    .line 17
    if-eq v1, v3, :cond_2

    .line 18
    .line 19
    goto :goto_2

    .line 20
    :cond_2
    iget-boolean v1, p1, Lׅ/un0;->y:Z

    .line 21
    .line 22
    iget-boolean v3, p0, Lׅ/un0;->y:Z

    .line 23
    .line 24
    if-eq v1, v3, :cond_3

    .line 25
    .line 26
    goto :goto_2

    .line 27
    :cond_3
    if-eqz v3, :cond_4

    .line 28
    .line 29
    iget v1, p1, Lׅ/un0;->x:I

    .line 30
    .line 31
    iget v3, p0, Lׅ/un0;->x:I

    .line 32
    .line 33
    if-eq v1, v3, :cond_4

    .line 34
    .line 35
    goto :goto_2

    .line 36
    :cond_4
    iget-object v1, p0, Lׅ/un0;->A:[J

    .line 37
    .line 38
    iget-object v3, p0, Lׅ/un0;->X:[I

    .line 39
    .line 40
    array-length v4, v1

    .line 41
    const/4 v5, 0x0

    .line 42
    :goto_0
    if-ge v5, v4, :cond_9

    .line 43
    .line 44
    aget-wide v6, v1, v5

    .line 45
    .line 46
    const-wide/16 v8, 0x0

    .line 47
    .line 48
    cmp-long v10, v6, v8

    .line 49
    .line 50
    if-eqz v10, :cond_8

    .line 51
    .line 52
    invoke-virtual {p1, v2, v6, v7}, Lׅ/un0;->B(IJ)I

    .line 53
    .line 54
    .line 55
    move-result v8

    .line 56
    if-nez v8, :cond_7

    .line 57
    .line 58
    if-nez v10, :cond_5

    .line 59
    .line 60
    iget-boolean v6, p1, Lׅ/un0;->y:Z

    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_5
    invoke-virtual {p1, v6, v7}, Lׅ/un0;->А(J)I

    .line 64
    .line 65
    .line 66
    move-result v6

    .line 67
    if-ltz v6, :cond_6

    .line 68
    .line 69
    const/4 v6, 0x1

    .line 70
    goto :goto_1

    .line 71
    :cond_6
    const/4 v6, 0x0

    .line 72
    :goto_1
    if-nez v6, :cond_7

    .line 73
    .line 74
    goto :goto_2

    .line 75
    :cond_7
    aget v6, v3, v5

    .line 76
    .line 77
    if-eq v8, v6, :cond_8

    .line 78
    .line 79
    :goto_2
    return v2

    .line 80
    :cond_8
    add-int/lit8 v5, v5, 0x1

    .line 81
    .line 82
    goto :goto_0

    .line 83
    :cond_9
    :goto_3
    return v0
.end method

.method public final hashCode()I
    .locals 11

    .line 1
    iget v0, p0, Lׅ/un0;->B:I

    .line 2
    .line 3
    iget-boolean v1, p0, Lׅ/un0;->y:Z

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    iget v1, p0, Lׅ/un0;->x:I

    .line 8
    .line 9
    add-int/2addr v0, v1

    .line 10
    :cond_0
    iget-object v1, p0, Lׅ/un0;->A:[J

    .line 11
    .line 12
    iget-object v2, p0, Lׅ/un0;->X:[I

    .line 13
    .line 14
    array-length v3, v1

    .line 15
    const/4 v4, 0x0

    .line 16
    :goto_0
    if-ge v4, v3, :cond_2

    .line 17
    .line 18
    aget-wide v5, v1, v4

    .line 19
    .line 20
    const-wide/16 v7, 0x0

    .line 21
    .line 22
    cmp-long v9, v5, v7

    .line 23
    .line 24
    if-eqz v9, :cond_1

    .line 25
    .line 26
    int-to-long v7, v0

    .line 27
    const-wide/16 v9, 0x1f

    .line 28
    .line 29
    mul-long v5, v5, v9

    .line 30
    .line 31
    aget v0, v2, v4

    .line 32
    .line 33
    int-to-long v9, v0

    .line 34
    add-long/2addr v5, v9

    .line 35
    add-long/2addr v5, v7

    .line 36
    long-to-int v0, v5

    .line 37
    :cond_1
    add-int/lit8 v4, v4, 0x1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_2
    return v0
.end method

.method public final iterator()Ljava/util/Iterator;
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/un0;->P:Lׅ/ig0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lׅ/ig0;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lׅ/ig0;-><init>(Lׅ/un0;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lׅ/un0;->P:Lׅ/ig0;

    .line 11
    .line 12
    new-instance v0, Lׅ/ig0;

    .line 13
    .line 14
    invoke-direct {v0, p0}, Lׅ/ig0;-><init>(Lׅ/un0;)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lׅ/un0;->р:Lׅ/ig0;

    .line 18
    .line 19
    :cond_0
    iget-object v0, p0, Lׅ/un0;->P:Lׅ/ig0;

    .line 20
    .line 21
    iget-boolean v1, v0, Lׅ/ig0;->y:Z

    .line 22
    .line 23
    const/4 v2, 0x0

    .line 24
    const/4 v3, 0x1

    .line 25
    if-nez v1, :cond_1

    .line 26
    .line 27
    invoke-virtual {v0}, Lׅ/ig0;->А()V

    .line 28
    .line 29
    .line 30
    iget-object v0, p0, Lׅ/un0;->P:Lׅ/ig0;

    .line 31
    .line 32
    iput-boolean v3, v0, Lׅ/ig0;->y:Z

    .line 33
    .line 34
    iget-object v1, p0, Lׅ/un0;->р:Lׅ/ig0;

    .line 35
    .line 36
    iput-boolean v2, v1, Lׅ/ig0;->y:Z

    .line 37
    .line 38
    return-object v0

    .line 39
    :cond_1
    iget-object v0, p0, Lׅ/un0;->р:Lׅ/ig0;

    .line 40
    .line 41
    invoke-virtual {v0}, Lׅ/ig0;->А()V

    .line 42
    .line 43
    .line 44
    iget-object v0, p0, Lׅ/un0;->р:Lׅ/ig0;

    .line 45
    .line 46
    iput-boolean v3, v0, Lׅ/ig0;->y:Z

    .line 47
    .line 48
    iget-object v1, p0, Lׅ/un0;->P:Lׅ/ig0;

    .line 49
    .line 50
    iput-boolean v2, v1, Lׅ/ig0;->y:Z

    .line 51
    .line 52
    return-object v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 10

    .line 1
    iget v0, p0, Lׅ/un0;->B:I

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
    iget-object v1, p0, Lׅ/un0;->A:[J

    .line 21
    .line 22
    iget-object v2, p0, Lׅ/un0;->X:[I

    .line 23
    .line 24
    array-length v3, v1

    .line 25
    iget-boolean v4, p0, Lׅ/un0;->y:Z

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
    iget v4, p0, Lׅ/un0;->x:I

    .line 39
    .line 40
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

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
    aget v3, v2, v4

    .line 63
    .line 64
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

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
    aget v3, v2, v4

    .line 91
    .line 92
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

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

.method public final А(J)I
    .locals 7

    .line 1
    iget-object v0, p0, Lׅ/un0;->A:[J

    .line 2
    .line 3
    const/16 v1, 0x20

    .line 4
    .line 5
    ushr-long v1, p1, v1

    .line 6
    .line 7
    xor-long/2addr v1, p1

    .line 8
    const-wide v3, -0x61c8864680b583ebL

    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    mul-long v1, v1, v3

    .line 14
    .line 15
    iget v3, p0, Lׅ/un0;->H:I

    .line 16
    .line 17
    ushr-long/2addr v1, v3

    .line 18
    long-to-int v2, v1

    .line 19
    :goto_0
    aget-wide v3, v0, v2

    .line 20
    .line 21
    const-wide/16 v5, 0x0

    .line 22
    .line 23
    cmp-long v1, v3, v5

    .line 24
    .line 25
    if-nez v1, :cond_0

    .line 26
    .line 27
    add-int/lit8 v2, v2, 0x1

    .line 28
    .line 29
    neg-int p1, v2

    .line 30
    return p1

    .line 31
    :cond_0
    cmp-long v1, v3, p1

    .line 32
    .line 33
    if-nez v1, :cond_1

    .line 34
    .line 35
    return v2

    .line 36
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 37
    .line 38
    iget v1, p0, Lׅ/un0;->Р:I

    .line 39
    .line 40
    and-int/2addr v2, v1

    .line 41
    goto :goto_0
.end method
