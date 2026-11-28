.class public final Lׅ/u42;
.super Ljava/io/Reader;
.source "_"


# instance fields
.field public A:[C

.field public final B:Ljava/io/Reader;

.field public H:Z

.field public K:I

.field public final P:Ljava/lang/StringBuilder;

.field public X:I

.field public x:I

.field public y:I

.field public Р:Z


# direct methods
.method public constructor <init>(Ljava/io/Reader;[CLjava/lang/StringBuilder;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Ljava/io/Reader;-><init>(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    iput v0, p0, Lׅ/u42;->y:I

    .line 6
    .line 7
    iput v0, p0, Lׅ/u42;->K:I

    .line 8
    .line 9
    array-length v0, p2

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iput-object p1, p0, Lׅ/u42;->B:Ljava/io/Reader;

    .line 13
    .line 14
    iput-object p2, p0, Lׅ/u42;->A:[C

    .line 15
    .line 16
    iput-object p3, p0, Lׅ/u42;->P:Ljava/lang/StringBuilder;

    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 20
    .line 21
    invoke-direct {p1}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 22
    .line 23
    .line 24
    throw p1
.end method


# virtual methods
.method public final A()Ljava/lang/StringBuilder;
    .locals 9

    .line 1
    invoke-virtual {p0}, Lׅ/u42;->В()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lׅ/u42;->А()V

    .line 5
    .line 6
    .line 7
    iget v0, p0, Lׅ/u42;->X:I

    .line 8
    .line 9
    :goto_0
    iget v1, p0, Lׅ/u42;->x:I

    .line 10
    .line 11
    const/16 v2, 0xa

    .line 12
    .line 13
    const/4 v3, 0x0

    .line 14
    const/16 v4, 0xd

    .line 15
    .line 16
    const/4 v5, 0x1

    .line 17
    iget-object v6, p0, Lׅ/u42;->P:Ljava/lang/StringBuilder;

    .line 18
    .line 19
    if-ge v0, v1, :cond_4

    .line 20
    .line 21
    iget-object v1, p0, Lׅ/u42;->A:[C

    .line 22
    .line 23
    aget-char v1, v1, v0

    .line 24
    .line 25
    if-eq v1, v2, :cond_1

    .line 26
    .line 27
    if-ne v1, v4, :cond_0

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    :goto_1
    if-nez v6, :cond_2

    .line 34
    .line 35
    new-instance v6, Ljava/lang/StringBuilder;

    .line 36
    .line 37
    add-int/lit8 v2, v0, 0x50

    .line 38
    .line 39
    invoke-direct {v6, v2}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 40
    .line 41
    .line 42
    goto :goto_2

    .line 43
    :cond_2
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 44
    .line 45
    .line 46
    :goto_2
    iget-object v2, p0, Lׅ/u42;->A:[C

    .line 47
    .line 48
    iget v7, p0, Lׅ/u42;->X:I

    .line 49
    .line 50
    sub-int v8, v0, v7

    .line 51
    .line 52
    invoke-virtual {v6, v2, v7, v8}, Ljava/lang/StringBuilder;->append([CII)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    add-int/2addr v0, v5

    .line 56
    iput v0, p0, Lׅ/u42;->X:I

    .line 57
    .line 58
    if-ne v1, v4, :cond_3

    .line 59
    .line 60
    const/4 v3, 0x1

    .line 61
    :cond_3
    iput-boolean v3, p0, Lׅ/u42;->H:Z

    .line 62
    .line 63
    return-object v6

    .line 64
    :cond_4
    if-nez v6, :cond_5

    .line 65
    .line 66
    new-instance v6, Ljava/lang/StringBuilder;

    .line 67
    .line 68
    iget v0, p0, Lׅ/u42;->X:I

    .line 69
    .line 70
    sub-int/2addr v1, v0

    .line 71
    add-int/lit8 v1, v1, 0x50

    .line 72
    .line 73
    invoke-direct {v6, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 74
    .line 75
    .line 76
    goto :goto_3

    .line 77
    :cond_5
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 78
    .line 79
    .line 80
    :goto_3
    iget-object v0, p0, Lׅ/u42;->A:[C

    .line 81
    .line 82
    iget v1, p0, Lׅ/u42;->X:I

    .line 83
    .line 84
    iget v7, p0, Lׅ/u42;->x:I

    .line 85
    .line 86
    sub-int/2addr v7, v1

    .line 87
    invoke-virtual {v6, v0, v1, v7}, Ljava/lang/StringBuilder;->append([CII)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    :goto_4
    iget v0, p0, Lׅ/u42;->x:I

    .line 91
    .line 92
    iput v0, p0, Lׅ/u42;->X:I

    .line 93
    .line 94
    invoke-virtual {p0}, Lׅ/u42;->B()I

    .line 95
    .line 96
    .line 97
    move-result v0

    .line 98
    const/4 v1, -0x1

    .line 99
    if-ne v0, v1, :cond_7

    .line 100
    .line 101
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->length()I

    .line 102
    .line 103
    .line 104
    move-result v0

    .line 105
    if-lez v0, :cond_6

    .line 106
    .line 107
    return-object v6

    .line 108
    :cond_6
    const/4 v0, 0x0

    .line 109
    return-object v0

    .line 110
    :cond_7
    iget v0, p0, Lׅ/u42;->X:I

    .line 111
    .line 112
    :goto_5
    iget v1, p0, Lׅ/u42;->x:I

    .line 113
    .line 114
    if-ge v0, v1, :cond_b

    .line 115
    .line 116
    iget-object v1, p0, Lׅ/u42;->A:[C

    .line 117
    .line 118
    aget-char v7, v1, v0

    .line 119
    .line 120
    if-eq v7, v2, :cond_9

    .line 121
    .line 122
    if-ne v7, v4, :cond_8

    .line 123
    .line 124
    goto :goto_6

    .line 125
    :cond_8
    add-int/lit8 v0, v0, 0x1

    .line 126
    .line 127
    goto :goto_5

    .line 128
    :cond_9
    :goto_6
    iget v2, p0, Lׅ/u42;->X:I

    .line 129
    .line 130
    sub-int v8, v0, v2

    .line 131
    .line 132
    invoke-virtual {v6, v1, v2, v8}, Ljava/lang/StringBuilder;->append([CII)Ljava/lang/StringBuilder;

    .line 133
    .line 134
    .line 135
    add-int/2addr v0, v5

    .line 136
    iput v0, p0, Lׅ/u42;->X:I

    .line 137
    .line 138
    if-ne v7, v4, :cond_a

    .line 139
    .line 140
    const/4 v3, 0x1

    .line 141
    :cond_a
    iput-boolean v3, p0, Lׅ/u42;->H:Z

    .line 142
    .line 143
    return-object v6

    .line 144
    :cond_b
    iget-object v0, p0, Lׅ/u42;->A:[C

    .line 145
    .line 146
    iget v7, p0, Lׅ/u42;->X:I

    .line 147
    .line 148
    sub-int/2addr v1, v7

    .line 149
    invoke-virtual {v6, v0, v7, v1}, Ljava/lang/StringBuilder;->append([CII)Ljava/lang/StringBuilder;

    .line 150
    .line 151
    .line 152
    goto :goto_4
.end method

.method public final B()I
    .locals 7

    .line 1
    iget v0, p0, Lׅ/u42;->y:I

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/u42;->B:Ljava/io/Reader;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, -0x1

    .line 7
    if-eq v0, v3, :cond_5

    .line 8
    .line 9
    iget v4, p0, Lׅ/u42;->X:I

    .line 10
    .line 11
    sub-int/2addr v4, v0

    .line 12
    iget v5, p0, Lׅ/u42;->K:I

    .line 13
    .line 14
    if-lt v4, v5, :cond_0

    .line 15
    .line 16
    goto :goto_2

    .line 17
    :cond_0
    if-nez v0, :cond_2

    .line 18
    .line 19
    iget-object v4, p0, Lׅ/u42;->A:[C

    .line 20
    .line 21
    array-length v6, v4

    .line 22
    if-le v5, v6, :cond_2

    .line 23
    .line 24
    array-length v0, v4

    .line 25
    mul-int/lit8 v0, v0, 0x2

    .line 26
    .line 27
    if-le v0, v5, :cond_1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    move v5, v0

    .line 31
    :goto_0
    new-array v0, v5, [C

    .line 32
    .line 33
    array-length v5, v4

    .line 34
    invoke-static {v4, v2, v0, v2, v5}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 35
    .line 36
    .line 37
    iput-object v0, p0, Lׅ/u42;->A:[C

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_2
    if-lez v0, :cond_3

    .line 41
    .line 42
    iget-object v4, p0, Lׅ/u42;->A:[C

    .line 43
    .line 44
    array-length v5, v4

    .line 45
    sub-int/2addr v5, v0

    .line 46
    invoke-static {v4, v0, v4, v2, v5}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 47
    .line 48
    .line 49
    iget v0, p0, Lׅ/u42;->X:I

    .line 50
    .line 51
    iget v4, p0, Lׅ/u42;->y:I

    .line 52
    .line 53
    sub-int/2addr v0, v4

    .line 54
    iput v0, p0, Lׅ/u42;->X:I

    .line 55
    .line 56
    iget v0, p0, Lׅ/u42;->x:I

    .line 57
    .line 58
    sub-int/2addr v0, v4

    .line 59
    iput v0, p0, Lׅ/u42;->x:I

    .line 60
    .line 61
    iput v2, p0, Lׅ/u42;->y:I

    .line 62
    .line 63
    :cond_3
    :goto_1
    iget-object v0, p0, Lׅ/u42;->A:[C

    .line 64
    .line 65
    iget v2, p0, Lׅ/u42;->X:I

    .line 66
    .line 67
    array-length v4, v0

    .line 68
    sub-int/2addr v4, v2

    .line 69
    invoke-virtual {v1, v0, v2, v4}, Ljava/io/Reader;->read([CII)I

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    if-eq v0, v3, :cond_4

    .line 74
    .line 75
    iget v1, p0, Lׅ/u42;->x:I

    .line 76
    .line 77
    add-int/2addr v1, v0

    .line 78
    iput v1, p0, Lׅ/u42;->x:I

    .line 79
    .line 80
    :cond_4
    return v0

    .line 81
    :cond_5
    :goto_2
    iget-object v0, p0, Lׅ/u42;->A:[C

    .line 82
    .line 83
    array-length v4, v0

    .line 84
    invoke-virtual {v1, v0, v2, v4}, Ljava/io/Reader;->read([CII)I

    .line 85
    .line 86
    .line 87
    move-result v0

    .line 88
    if-lez v0, :cond_6

    .line 89
    .line 90
    iput v3, p0, Lׅ/u42;->y:I

    .line 91
    .line 92
    iput v2, p0, Lׅ/u42;->X:I

    .line 93
    .line 94
    iput v0, p0, Lׅ/u42;->x:I

    .line 95
    .line 96
    :cond_6
    return v0
.end method

.method public final close()V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/u42;->A:[C

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Lׅ/u42;->B:Ljava/io/Reader;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/io/Reader;->close()V

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-object v0, p0, Lׅ/u42;->A:[C

    .line 13
    .line 14
    return-void
.end method

.method public final mark(I)V
    .locals 2

    .line 1
    if-ltz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, Lׅ/u42;->В()V

    .line 4
    .line 5
    .line 6
    iput p1, p0, Lׅ/u42;->K:I

    .line 7
    .line 8
    iget p1, p0, Lׅ/u42;->X:I

    .line 9
    .line 10
    iput p1, p0, Lׅ/u42;->y:I

    .line 11
    .line 12
    iget-boolean p1, p0, Lׅ/u42;->H:Z

    .line 13
    .line 14
    iput-boolean p1, p0, Lׅ/u42;->Р:Z

    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 18
    .line 19
    const-string v1, "markLimit < 0:"

    .line 20
    .line 21
    invoke-static {p1, v1}, Lׅ/cz0;->Н(ILjava/lang/String;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    throw v0
.end method

.method public final markSupported()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public final read()I
    .locals 4

    .line 1
    invoke-virtual {p0}, Lׅ/u42;->В()V

    .line 2
    iget v0, p0, Lׅ/u42;->X:I

    iget v1, p0, Lׅ/u42;->x:I

    const/4 v2, -0x1

    if-lt v0, v1, :cond_1

    invoke-virtual {p0}, Lׅ/u42;->B()I

    move-result v0

    if-eq v0, v2, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, -0x1

    goto :goto_1

    .line 3
    :cond_1
    :goto_0
    iget-object v0, p0, Lׅ/u42;->A:[C

    iget v1, p0, Lׅ/u42;->X:I

    add-int/lit8 v3, v1, 0x1

    iput v3, p0, Lׅ/u42;->X:I

    aget-char v0, v0, v1

    .line 4
    :goto_1
    iget-boolean v1, p0, Lׅ/u42;->H:Z

    if-eqz v1, :cond_4

    const/16 v1, 0xa

    if-ne v0, v1, :cond_4

    .line 5
    iget v0, p0, Lׅ/u42;->X:I

    iget v1, p0, Lׅ/u42;->x:I

    if-lt v0, v1, :cond_2

    invoke-virtual {p0}, Lׅ/u42;->B()I

    move-result v0

    if-eq v0, v2, :cond_3

    .line 6
    :cond_2
    iget-object v0, p0, Lׅ/u42;->A:[C

    iget v1, p0, Lׅ/u42;->X:I

    add-int/lit8 v2, v1, 0x1

    iput v2, p0, Lׅ/u42;->X:I

    aget-char v2, v0, v1

    :cond_3
    move v0, v2

    :cond_4
    const/4 v1, 0x0

    .line 7
    iput-boolean v1, p0, Lׅ/u42;->H:Z

    return v0
.end method

.method public final read([CII)I
    .locals 5

    .line 8
    invoke-virtual {p0}, Lׅ/u42;->В()V

    .line 9
    array-length v0, p1

    or-int v1, p2, p3

    if-ltz v1, :cond_9

    if-gt p2, v0, :cond_9

    sub-int/2addr v0, p2

    if-lt v0, p3, :cond_9

    if-nez p3, :cond_0

    const/4 p1, 0x0

    return p1

    .line 10
    :cond_0
    invoke-virtual {p0}, Lׅ/u42;->А()V

    move v0, p3

    :cond_1
    const/4 v1, -0x1

    if-lez v0, :cond_7

    .line 11
    iget v2, p0, Lׅ/u42;->x:I

    iget v3, p0, Lׅ/u42;->X:I

    sub-int/2addr v2, v3

    if-lez v2, :cond_3

    if-lt v2, v0, :cond_2

    move v2, v0

    .line 12
    :cond_2
    iget-object v4, p0, Lׅ/u42;->A:[C

    invoke-static {v4, v3, p1, p2, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 13
    iget v3, p0, Lׅ/u42;->X:I

    add-int/2addr v3, v2

    iput v3, p0, Lׅ/u42;->X:I

    add-int/2addr p2, v2

    sub-int/2addr v0, v2

    :cond_3
    if-eqz v0, :cond_7

    .line 14
    iget-object v2, p0, Lׅ/u42;->B:Ljava/io/Reader;

    if-ge v0, p3, :cond_4

    invoke-virtual {v2}, Ljava/io/Reader;->ready()Z

    move-result v3

    if-nez v3, :cond_4

    goto :goto_0

    .line 15
    :cond_4
    iget v3, p0, Lׅ/u42;->y:I

    if-eq v3, v1, :cond_5

    iget v4, p0, Lׅ/u42;->X:I

    sub-int/2addr v4, v3

    iget v3, p0, Lׅ/u42;->K:I

    if-lt v4, v3, :cond_6

    :cond_5
    iget-object v3, p0, Lׅ/u42;->A:[C

    array-length v3, v3

    if-lt v0, v3, :cond_6

    .line 16
    invoke-virtual {v2, p1, p2, v0}, Ljava/io/Reader;->read([CII)I

    move-result p1

    if-lez p1, :cond_7

    sub-int/2addr v0, p1

    .line 17
    iput v1, p0, Lׅ/u42;->y:I

    goto :goto_0

    .line 18
    :cond_6
    invoke-virtual {p0}, Lׅ/u42;->B()I

    move-result v2

    if-ne v2, v1, :cond_1

    :cond_7
    :goto_0
    sub-int/2addr p3, v0

    if-lez p3, :cond_8

    return p3

    :cond_8
    return v1

    .line 19
    :cond_9
    new-instance p1, Ljava/lang/ArrayIndexOutOfBoundsException;

    invoke-direct {p1}, Ljava/lang/ArrayIndexOutOfBoundsException;-><init>()V

    throw p1
.end method

.method public final ready()Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Lׅ/u42;->В()V

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lׅ/u42;->x:I

    .line 5
    .line 6
    iget v1, p0, Lׅ/u42;->X:I

    .line 7
    .line 8
    sub-int/2addr v0, v1

    .line 9
    if-gtz v0, :cond_1

    .line 10
    .line 11
    iget-object v0, p0, Lׅ/u42;->B:Ljava/io/Reader;

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/io/Reader;->ready()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v0, 0x0

    .line 21
    return v0

    .line 22
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 23
    return v0
.end method

.method public final reset()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lׅ/u42;->В()V

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lׅ/u42;->y:I

    .line 5
    .line 6
    const/4 v1, -0x1

    .line 7
    if-eq v0, v1, :cond_0

    .line 8
    .line 9
    iput v0, p0, Lׅ/u42;->X:I

    .line 10
    .line 11
    iget-boolean v0, p0, Lׅ/u42;->Р:Z

    .line 12
    .line 13
    iput-boolean v0, p0, Lׅ/u42;->H:Z

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    new-instance v0, Ljava/io/IOException;

    .line 17
    .line 18
    const-string v1, "Invalid mark"

    .line 19
    .line 20
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw v0
.end method

.method public final skip(J)J
    .locals 9

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    cmp-long v2, p1, v0

    .line 4
    .line 5
    if-ltz v2, :cond_4

    .line 6
    .line 7
    invoke-virtual {p0}, Lׅ/u42;->В()V

    .line 8
    .line 9
    .line 10
    iget v0, p0, Lׅ/u42;->x:I

    .line 11
    .line 12
    iget v1, p0, Lׅ/u42;->X:I

    .line 13
    .line 14
    sub-int v2, v0, v1

    .line 15
    .line 16
    int-to-long v2, v2

    .line 17
    cmp-long v4, v2, p1

    .line 18
    .line 19
    if-ltz v4, :cond_0

    .line 20
    .line 21
    int-to-long v0, v1

    .line 22
    add-long/2addr v0, p1

    .line 23
    long-to-int v1, v0

    .line 24
    iput v1, p0, Lׅ/u42;->X:I

    .line 25
    .line 26
    return-wide p1

    .line 27
    :cond_0
    sub-int v1, v0, v1

    .line 28
    .line 29
    int-to-long v1, v1

    .line 30
    iput v0, p0, Lׅ/u42;->X:I

    .line 31
    .line 32
    :goto_0
    cmp-long v0, v1, p1

    .line 33
    .line 34
    if-gez v0, :cond_3

    .line 35
    .line 36
    invoke-virtual {p0}, Lׅ/u42;->B()I

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    const/4 v3, -0x1

    .line 41
    if-ne v0, v3, :cond_1

    .line 42
    .line 43
    return-wide v1

    .line 44
    :cond_1
    iget v0, p0, Lׅ/u42;->x:I

    .line 45
    .line 46
    iget v3, p0, Lׅ/u42;->X:I

    .line 47
    .line 48
    sub-int v4, v0, v3

    .line 49
    .line 50
    int-to-long v4, v4

    .line 51
    sub-long v6, p1, v1

    .line 52
    .line 53
    cmp-long v8, v4, v6

    .line 54
    .line 55
    if-ltz v8, :cond_2

    .line 56
    .line 57
    int-to-long v0, v3

    .line 58
    add-long/2addr v0, v6

    .line 59
    long-to-int v1, v0

    .line 60
    iput v1, p0, Lׅ/u42;->X:I

    .line 61
    .line 62
    return-wide p1

    .line 63
    :cond_2
    sub-int v3, v0, v3

    .line 64
    .line 65
    int-to-long v3, v3

    .line 66
    add-long/2addr v1, v3

    .line 67
    iput v0, p0, Lׅ/u42;->X:I

    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_3
    return-wide p1

    .line 71
    :cond_4
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 72
    .line 73
    const-string v1, "charCount < 0: "

    .line 74
    .line 75
    invoke-static {v1, p1, p2}, Lׅ/hw1;->К(Ljava/lang/String;J)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    throw v0
.end method

.method public final А()V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lׅ/u42;->H:Z

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    iget v0, p0, Lׅ/u42;->X:I

    .line 6
    .line 7
    iget v1, p0, Lׅ/u42;->x:I

    .line 8
    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lׅ/u42;->B()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const/4 v1, -0x1

    .line 16
    if-eq v0, v1, :cond_1

    .line 17
    .line 18
    :cond_0
    iget-object v0, p0, Lׅ/u42;->A:[C

    .line 19
    .line 20
    iget v1, p0, Lׅ/u42;->X:I

    .line 21
    .line 22
    aget-char v0, v0, v1

    .line 23
    .line 24
    const/16 v2, 0xa

    .line 25
    .line 26
    if-ne v0, v2, :cond_1

    .line 27
    .line 28
    add-int/lit8 v1, v1, 0x1

    .line 29
    .line 30
    iput v1, p0, Lׅ/u42;->X:I

    .line 31
    .line 32
    :cond_1
    const/4 v0, 0x0

    .line 33
    iput-boolean v0, p0, Lׅ/u42;->H:Z

    .line 34
    .line 35
    :cond_2
    return-void
.end method

.method public final В()V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/u42;->A:[C

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v0, Ljava/io/IOException;

    .line 7
    .line 8
    const-string v1, "BufferedReader is closed"

    .line 9
    .line 10
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw v0
.end method
