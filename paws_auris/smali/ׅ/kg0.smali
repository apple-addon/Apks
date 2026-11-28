.class public final Lׅ/kg0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Iterable;


# instance fields
.field public A:[I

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
.method public constructor <init>()V
    .locals 1

    const/16 v0, 0x33

    .line 1
    invoke-direct {p0, v0}, Lׅ/kg0;-><init>(I)V

    return-void
.end method

.method public constructor <init>(I)V
    .locals 2

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const v0, 0x3f4ccccd    # 0.8f

    .line 3
    invoke-static {p1, v0}, Lׅ/jz0;->B(IF)I

    move-result p1

    int-to-float v1, p1

    mul-float v1, v1, v0

    float-to-int v0, v1

    .line 4
    iput v0, p0, Lׅ/kg0;->K:I

    add-int/lit8 v0, p1, -0x1

    .line 5
    iput v0, p0, Lׅ/kg0;->Р:I

    int-to-long v0, v0

    .line 6
    invoke-static {v0, v1}, Ljava/lang/Long;->numberOfLeadingZeros(J)I

    move-result v0

    iput v0, p0, Lׅ/kg0;->H:I

    .line 7
    new-array v0, p1, [I

    iput-object v0, p0, Lׅ/kg0;->A:[I

    .line 8
    new-array p1, p1, [I

    iput-object p1, p0, Lׅ/kg0;->X:[I

    return-void
.end method


# virtual methods
.method public final A(II)V
    .locals 9

    .line 1
    const/4 v0, 0x1

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    iput p2, p0, Lׅ/kg0;->x:I

    .line 5
    .line 6
    iget-boolean p1, p0, Lׅ/kg0;->y:Z

    .line 7
    .line 8
    if-nez p1, :cond_4

    .line 9
    .line 10
    iput-boolean v0, p0, Lׅ/kg0;->y:Z

    .line 11
    .line 12
    iget p1, p0, Lׅ/kg0;->B:I

    .line 13
    .line 14
    add-int/2addr p1, v0

    .line 15
    iput p1, p0, Lׅ/kg0;->B:I

    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    invoke-virtual {p0, p1}, Lׅ/kg0;->А(I)I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-ltz v1, :cond_1

    .line 23
    .line 24
    iget-object p1, p0, Lׅ/kg0;->X:[I

    .line 25
    .line 26
    aput p2, p1, v1

    .line 27
    .line 28
    return-void

    .line 29
    :cond_1
    add-int/2addr v1, v0

    .line 30
    neg-int v1, v1

    .line 31
    iget-object v2, p0, Lׅ/kg0;->A:[I

    .line 32
    .line 33
    aput p1, v2, v1

    .line 34
    .line 35
    iget-object p1, p0, Lׅ/kg0;->X:[I

    .line 36
    .line 37
    aput p2, p1, v1

    .line 38
    .line 39
    iget p1, p0, Lׅ/kg0;->B:I

    .line 40
    .line 41
    add-int/2addr p1, v0

    .line 42
    iput p1, p0, Lׅ/kg0;->B:I

    .line 43
    .line 44
    iget p2, p0, Lׅ/kg0;->K:I

    .line 45
    .line 46
    if-lt p1, p2, :cond_4

    .line 47
    .line 48
    array-length p1, v2

    .line 49
    shl-int/2addr p1, v0

    .line 50
    array-length p2, v2

    .line 51
    int-to-float v0, p1

    .line 52
    const v1, 0x3f4ccccd    # 0.8f

    .line 53
    .line 54
    .line 55
    mul-float v0, v0, v1

    .line 56
    .line 57
    float-to-int v0, v0

    .line 58
    iput v0, p0, Lׅ/kg0;->K:I

    .line 59
    .line 60
    add-int/lit8 v0, p1, -0x1

    .line 61
    .line 62
    iput v0, p0, Lׅ/kg0;->Р:I

    .line 63
    .line 64
    int-to-long v0, v0

    .line 65
    invoke-static {v0, v1}, Ljava/lang/Long;->numberOfLeadingZeros(J)I

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    iput v0, p0, Lׅ/kg0;->H:I

    .line 70
    .line 71
    iget-object v0, p0, Lׅ/kg0;->A:[I

    .line 72
    .line 73
    iget-object v1, p0, Lׅ/kg0;->X:[I

    .line 74
    .line 75
    new-array v2, p1, [I

    .line 76
    .line 77
    iput-object v2, p0, Lׅ/kg0;->A:[I

    .line 78
    .line 79
    new-array p1, p1, [I

    .line 80
    .line 81
    iput-object p1, p0, Lׅ/kg0;->X:[I

    .line 82
    .line 83
    iget p1, p0, Lׅ/kg0;->B:I

    .line 84
    .line 85
    if-lez p1, :cond_4

    .line 86
    .line 87
    const/4 p1, 0x0

    .line 88
    :goto_0
    if-ge p1, p2, :cond_4

    .line 89
    .line 90
    aget v2, v0, p1

    .line 91
    .line 92
    if-eqz v2, :cond_3

    .line 93
    .line 94
    aget v3, v1, p1

    .line 95
    .line 96
    iget-object v4, p0, Lׅ/kg0;->A:[I

    .line 97
    .line 98
    int-to-long v5, v2

    .line 99
    const-wide v7, -0x61c8864680b583ebL

    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    mul-long v5, v5, v7

    .line 105
    .line 106
    iget v7, p0, Lׅ/kg0;->H:I

    .line 107
    .line 108
    ushr-long/2addr v5, v7

    .line 109
    long-to-int v6, v5

    .line 110
    :goto_1
    aget v5, v4, v6

    .line 111
    .line 112
    if-nez v5, :cond_2

    .line 113
    .line 114
    aput v2, v4, v6

    .line 115
    .line 116
    iget-object v2, p0, Lׅ/kg0;->X:[I

    .line 117
    .line 118
    aput v3, v2, v6

    .line 119
    .line 120
    goto :goto_2

    .line 121
    :cond_2
    add-int/lit8 v6, v6, 0x1

    .line 122
    .line 123
    iget v5, p0, Lׅ/kg0;->Р:I

    .line 124
    .line 125
    and-int/2addr v6, v5

    .line 126
    goto :goto_1

    .line 127
    :cond_3
    :goto_2
    add-int/lit8 p1, p1, 0x1

    .line 128
    .line 129
    goto :goto_0

    .line 130
    :cond_4
    return-void
.end method

.method public final B(II)I
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    iget-boolean p1, p0, Lׅ/kg0;->y:Z

    .line 4
    .line 5
    if-eqz p1, :cond_1

    .line 6
    .line 7
    iget p1, p0, Lׅ/kg0;->x:I

    .line 8
    .line 9
    return p1

    .line 10
    :cond_0
    invoke-virtual {p0, p1}, Lׅ/kg0;->А(I)I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    if-ltz p1, :cond_1

    .line 15
    .line 16
    iget-object p2, p0, Lׅ/kg0;->X:[I

    .line 17
    .line 18
    aget p1, p2, p1

    .line 19
    .line 20
    return p1

    .line 21
    :cond_1
    return p2
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 8

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p1, p0, :cond_0

    .line 3
    .line 4
    goto :goto_3

    .line 5
    :cond_0
    instance-of v1, p1, Lׅ/kg0;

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
    check-cast p1, Lׅ/kg0;

    .line 12
    .line 13
    iget v1, p1, Lׅ/kg0;->B:I

    .line 14
    .line 15
    iget v3, p0, Lׅ/kg0;->B:I

    .line 16
    .line 17
    if-eq v1, v3, :cond_2

    .line 18
    .line 19
    goto :goto_2

    .line 20
    :cond_2
    iget-boolean v1, p1, Lׅ/kg0;->y:Z

    .line 21
    .line 22
    iget-boolean v3, p0, Lׅ/kg0;->y:Z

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
    iget v1, p1, Lׅ/kg0;->x:I

    .line 30
    .line 31
    iget v3, p0, Lׅ/kg0;->x:I

    .line 32
    .line 33
    if-eq v1, v3, :cond_4

    .line 34
    .line 35
    goto :goto_2

    .line 36
    :cond_4
    iget-object v1, p0, Lׅ/kg0;->A:[I

    .line 37
    .line 38
    iget-object v3, p0, Lׅ/kg0;->X:[I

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
    aget v6, v1, v5

    .line 45
    .line 46
    if-eqz v6, :cond_8

    .line 47
    .line 48
    invoke-virtual {p1, v6, v2}, Lׅ/kg0;->B(II)I

    .line 49
    .line 50
    .line 51
    move-result v7

    .line 52
    if-nez v7, :cond_7

    .line 53
    .line 54
    if-nez v6, :cond_5

    .line 55
    .line 56
    iget-boolean v6, p1, Lׅ/kg0;->y:Z

    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_5
    invoke-virtual {p1, v6}, Lׅ/kg0;->А(I)I

    .line 60
    .line 61
    .line 62
    move-result v6

    .line 63
    if-ltz v6, :cond_6

    .line 64
    .line 65
    const/4 v6, 0x1

    .line 66
    goto :goto_1

    .line 67
    :cond_6
    const/4 v6, 0x0

    .line 68
    :goto_1
    if-nez v6, :cond_7

    .line 69
    .line 70
    goto :goto_2

    .line 71
    :cond_7
    aget v6, v3, v5

    .line 72
    .line 73
    if-eq v7, v6, :cond_8

    .line 74
    .line 75
    :goto_2
    return v2

    .line 76
    :cond_8
    add-int/lit8 v5, v5, 0x1

    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_9
    :goto_3
    return v0
.end method

.method public final hashCode()I
    .locals 7

    .line 1
    iget v0, p0, Lׅ/kg0;->B:I

    .line 2
    .line 3
    iget-boolean v1, p0, Lׅ/kg0;->y:Z

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    iget v1, p0, Lׅ/kg0;->x:I

    .line 8
    .line 9
    add-int/2addr v0, v1

    .line 10
    :cond_0
    iget-object v1, p0, Lׅ/kg0;->A:[I

    .line 11
    .line 12
    iget-object v2, p0, Lׅ/kg0;->X:[I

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
    aget v5, v1, v4

    .line 19
    .line 20
    if-eqz v5, :cond_1

    .line 21
    .line 22
    mul-int/lit8 v5, v5, 0x1f

    .line 23
    .line 24
    aget v6, v2, v4

    .line 25
    .line 26
    add-int/2addr v5, v6

    .line 27
    add-int/2addr v5, v0

    .line 28
    move v0, v5

    .line 29
    :cond_1
    add-int/lit8 v4, v4, 0x1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_2
    return v0
.end method

.method public final iterator()Ljava/util/Iterator;
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/kg0;->P:Lׅ/ig0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lׅ/ig0;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lׅ/ig0;-><init>(Lׅ/kg0;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lׅ/kg0;->P:Lׅ/ig0;

    .line 11
    .line 12
    new-instance v0, Lׅ/ig0;

    .line 13
    .line 14
    invoke-direct {v0, p0}, Lׅ/ig0;-><init>(Lׅ/kg0;)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lׅ/kg0;->р:Lׅ/ig0;

    .line 18
    .line 19
    :cond_0
    iget-object v0, p0, Lׅ/kg0;->P:Lׅ/ig0;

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
    iget-object v0, p0, Lׅ/kg0;->P:Lׅ/ig0;

    .line 31
    .line 32
    iput-boolean v3, v0, Lׅ/ig0;->y:Z

    .line 33
    .line 34
    iget-object v1, p0, Lׅ/kg0;->р:Lׅ/ig0;

    .line 35
    .line 36
    iput-boolean v2, v1, Lׅ/ig0;->y:Z

    .line 37
    .line 38
    return-object v0

    .line 39
    :cond_1
    iget-object v0, p0, Lׅ/kg0;->р:Lׅ/ig0;

    .line 40
    .line 41
    invoke-virtual {v0}, Lׅ/ig0;->А()V

    .line 42
    .line 43
    .line 44
    iget-object v0, p0, Lׅ/kg0;->р:Lׅ/ig0;

    .line 45
    .line 46
    iput-boolean v3, v0, Lׅ/ig0;->y:Z

    .line 47
    .line 48
    iget-object v1, p0, Lׅ/kg0;->P:Lׅ/ig0;

    .line 49
    .line 50
    iput-boolean v2, v1, Lׅ/ig0;->y:Z

    .line 51
    .line 52
    return-object v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 7

    .line 1
    iget v0, p0, Lׅ/kg0;->B:I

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
    iget-object v1, p0, Lׅ/kg0;->A:[I

    .line 21
    .line 22
    iget-object v2, p0, Lׅ/kg0;->X:[I

    .line 23
    .line 24
    array-length v3, v1

    .line 25
    iget-boolean v4, p0, Lׅ/kg0;->y:Z

    .line 26
    .line 27
    const/16 v5, 0x3d

    .line 28
    .line 29
    if-eqz v4, :cond_1

    .line 30
    .line 31
    const-string v4, "0="

    .line 32
    .line 33
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    iget v4, p0, Lׅ/kg0;->x:I

    .line 37
    .line 38
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    goto :goto_2

    .line 42
    :cond_1
    :goto_0
    add-int/lit8 v4, v3, -0x1

    .line 43
    .line 44
    if-lez v3, :cond_3

    .line 45
    .line 46
    aget v3, v1, v4

    .line 47
    .line 48
    if-nez v3, :cond_2

    .line 49
    .line 50
    move v3, v4

    .line 51
    goto :goto_0

    .line 52
    :cond_2
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    aget v3, v2, v4

    .line 59
    .line 60
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    :cond_3
    :goto_1
    move v3, v4

    .line 64
    :goto_2
    add-int/lit8 v4, v3, -0x1

    .line 65
    .line 66
    if-lez v3, :cond_5

    .line 67
    .line 68
    aget v3, v1, v4

    .line 69
    .line 70
    if-nez v3, :cond_4

    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_4
    const-string v6, ", "

    .line 74
    .line 75
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    aget v3, v2, v4

    .line 85
    .line 86
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_5
    const/16 v1, 0x5d

    .line 91
    .line 92
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    return-object v0
.end method

.method public final А(I)I
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/kg0;->A:[I

    .line 2
    .line 3
    int-to-long v1, p1

    .line 4
    const-wide v3, -0x61c8864680b583ebL

    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    mul-long v1, v1, v3

    .line 10
    .line 11
    iget v3, p0, Lׅ/kg0;->H:I

    .line 12
    .line 13
    ushr-long/2addr v1, v3

    .line 14
    long-to-int v2, v1

    .line 15
    :goto_0
    aget v1, v0, v2

    .line 16
    .line 17
    if-nez v1, :cond_0

    .line 18
    .line 19
    add-int/lit8 v2, v2, 0x1

    .line 20
    .line 21
    neg-int p1, v2

    .line 22
    return p1

    .line 23
    :cond_0
    if-ne v1, p1, :cond_1

    .line 24
    .line 25
    return v2

    .line 26
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 27
    .line 28
    iget v1, p0, Lׅ/kg0;->Р:I

    .line 29
    .line 30
    and-int/2addr v2, v1

    .line 31
    goto :goto_0
.end method
