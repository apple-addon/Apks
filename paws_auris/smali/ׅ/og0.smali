.class public final Lׅ/og0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Iterable;


# instance fields
.field public A:[I

.field public B:I

.field public H:I

.field public K:I

.field public P:Lׅ/lg0;

.field public X:[Ljava/lang/Object;

.field public p:Lׅ/ng0;

.field public x:Ljava/lang/Object;

.field public y:Z

.field public О:Lׅ/ng0;

.field public Р:I

.field public р:Lׅ/lg0;


# direct methods
.method public constructor <init>()V
    .locals 2

    const/16 v0, 0x33

    const/4 v1, 0x0

    .line 1
    invoke-direct {p0, v0, v1}, Lׅ/og0;-><init>(II)V

    return-void
.end method

.method public constructor <init>(II)V
    .locals 2

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const p2, 0x3f4ccccd    # 0.8f

    .line 3
    invoke-static {p1, p2}, Lׅ/jz0;->B(IF)I

    move-result p1

    int-to-float v0, p1

    mul-float v0, v0, p2

    float-to-int p2, v0

    .line 4
    iput p2, p0, Lׅ/og0;->K:I

    add-int/lit8 p2, p1, -0x1

    .line 5
    iput p2, p0, Lׅ/og0;->Р:I

    int-to-long v0, p2

    .line 6
    invoke-static {v0, v1}, Ljava/lang/Long;->numberOfLeadingZeros(J)I

    move-result p2

    iput p2, p0, Lׅ/og0;->H:I

    .line 7
    new-array p2, p1, [I

    iput-object p2, p0, Lׅ/og0;->A:[I

    .line 8
    new-array p1, p1, [Ljava/lang/Object;

    iput-object p1, p0, Lׅ/og0;->X:[Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final A(ILjava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    const/4 v0, 0x1

    .line 2
    if-nez p1, :cond_1

    .line 3
    .line 4
    iget-object p1, p0, Lׅ/og0;->x:Ljava/lang/Object;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/og0;->x:Ljava/lang/Object;

    .line 7
    .line 8
    iget-boolean p2, p0, Lׅ/og0;->y:Z

    .line 9
    .line 10
    if-nez p2, :cond_0

    .line 11
    .line 12
    iput-boolean v0, p0, Lׅ/og0;->y:Z

    .line 13
    .line 14
    iget p2, p0, Lׅ/og0;->B:I

    .line 15
    .line 16
    add-int/2addr p2, v0

    .line 17
    iput p2, p0, Lׅ/og0;->B:I

    .line 18
    .line 19
    :cond_0
    return-object p1

    .line 20
    :cond_1
    invoke-virtual {p0, p1}, Lׅ/og0;->А(I)I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-ltz v1, :cond_2

    .line 25
    .line 26
    iget-object p1, p0, Lׅ/og0;->X:[Ljava/lang/Object;

    .line 27
    .line 28
    aget-object v0, p1, v1

    .line 29
    .line 30
    aput-object p2, p1, v1

    .line 31
    .line 32
    return-object v0

    .line 33
    :cond_2
    add-int/2addr v1, v0

    .line 34
    neg-int v1, v1

    .line 35
    iget-object v2, p0, Lׅ/og0;->A:[I

    .line 36
    .line 37
    aput p1, v2, v1

    .line 38
    .line 39
    iget-object p1, p0, Lׅ/og0;->X:[Ljava/lang/Object;

    .line 40
    .line 41
    aput-object p2, p1, v1

    .line 42
    .line 43
    iget p1, p0, Lׅ/og0;->B:I

    .line 44
    .line 45
    add-int/2addr p1, v0

    .line 46
    iput p1, p0, Lׅ/og0;->B:I

    .line 47
    .line 48
    iget p2, p0, Lׅ/og0;->K:I

    .line 49
    .line 50
    if-lt p1, p2, :cond_5

    .line 51
    .line 52
    array-length p1, v2

    .line 53
    shl-int/2addr p1, v0

    .line 54
    array-length p2, v2

    .line 55
    int-to-float v0, p1

    .line 56
    const v1, 0x3f4ccccd    # 0.8f

    .line 57
    .line 58
    .line 59
    mul-float v0, v0, v1

    .line 60
    .line 61
    float-to-int v0, v0

    .line 62
    iput v0, p0, Lׅ/og0;->K:I

    .line 63
    .line 64
    add-int/lit8 v0, p1, -0x1

    .line 65
    .line 66
    iput v0, p0, Lׅ/og0;->Р:I

    .line 67
    .line 68
    int-to-long v0, v0

    .line 69
    invoke-static {v0, v1}, Ljava/lang/Long;->numberOfLeadingZeros(J)I

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    iput v0, p0, Lׅ/og0;->H:I

    .line 74
    .line 75
    iget-object v0, p0, Lׅ/og0;->A:[I

    .line 76
    .line 77
    iget-object v1, p0, Lׅ/og0;->X:[Ljava/lang/Object;

    .line 78
    .line 79
    new-array v2, p1, [I

    .line 80
    .line 81
    iput-object v2, p0, Lׅ/og0;->A:[I

    .line 82
    .line 83
    new-array p1, p1, [Ljava/lang/Object;

    .line 84
    .line 85
    iput-object p1, p0, Lׅ/og0;->X:[Ljava/lang/Object;

    .line 86
    .line 87
    iget p1, p0, Lׅ/og0;->B:I

    .line 88
    .line 89
    if-lez p1, :cond_5

    .line 90
    .line 91
    const/4 p1, 0x0

    .line 92
    :goto_0
    if-ge p1, p2, :cond_5

    .line 93
    .line 94
    aget v2, v0, p1

    .line 95
    .line 96
    if-eqz v2, :cond_4

    .line 97
    .line 98
    aget-object v3, v1, p1

    .line 99
    .line 100
    iget-object v4, p0, Lׅ/og0;->A:[I

    .line 101
    .line 102
    int-to-long v5, v2

    .line 103
    const-wide v7, -0x61c8864680b583ebL

    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
    mul-long v5, v5, v7

    .line 109
    .line 110
    iget v7, p0, Lׅ/og0;->H:I

    .line 111
    .line 112
    ushr-long/2addr v5, v7

    .line 113
    long-to-int v6, v5

    .line 114
    :goto_1
    aget v5, v4, v6

    .line 115
    .line 116
    if-nez v5, :cond_3

    .line 117
    .line 118
    aput v2, v4, v6

    .line 119
    .line 120
    iget-object v2, p0, Lׅ/og0;->X:[Ljava/lang/Object;

    .line 121
    .line 122
    aput-object v3, v2, v6

    .line 123
    .line 124
    goto :goto_2

    .line 125
    :cond_3
    add-int/lit8 v6, v6, 0x1

    .line 126
    .line 127
    iget v5, p0, Lׅ/og0;->Р:I

    .line 128
    .line 129
    and-int/2addr v6, v5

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

.method public final B(ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    iget-boolean p1, p0, Lׅ/og0;->y:Z

    .line 4
    .line 5
    if-eqz p1, :cond_1

    .line 6
    .line 7
    iget-object p1, p0, Lׅ/og0;->x:Ljava/lang/Object;

    .line 8
    .line 9
    return-object p1

    .line 10
    :cond_0
    invoke-virtual {p0, p1}, Lׅ/og0;->А(I)I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    if-ltz p1, :cond_1

    .line 15
    .line 16
    iget-object p2, p0, Lׅ/og0;->X:[Ljava/lang/Object;

    .line 17
    .line 18
    aget-object p1, p2, p1

    .line 19
    .line 20
    return-object p1

    .line 21
    :cond_1
    return-object p2
.end method

.method public final clear()V
    .locals 3

    .line 1
    iget v0, p0, Lׅ/og0;->B:I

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
    iput v0, p0, Lׅ/og0;->B:I

    .line 8
    .line 9
    iget-object v1, p0, Lׅ/og0;->A:[I

    .line 10
    .line 11
    invoke-static {v1, v0}, Ljava/util/Arrays;->fill([II)V

    .line 12
    .line 13
    .line 14
    iget-object v1, p0, Lׅ/og0;->X:[Ljava/lang/Object;

    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    invoke-static {v1, v2}, Ljava/util/Arrays;->fill([Ljava/lang/Object;Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    iput-object v2, p0, Lׅ/og0;->x:Ljava/lang/Object;

    .line 21
    .line 22
    iput-boolean v0, p0, Lׅ/og0;->y:Z

    .line 23
    .line 24
    return-void
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 7

    .line 1
    if-ne p1, p0, :cond_0

    .line 2
    .line 3
    goto :goto_2

    .line 4
    :cond_0
    instance-of v0, p1, Lׅ/og0;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    goto :goto_1

    .line 10
    :cond_1
    check-cast p1, Lׅ/og0;

    .line 11
    .line 12
    iget v0, p1, Lׅ/og0;->B:I

    .line 13
    .line 14
    iget v2, p0, Lׅ/og0;->B:I

    .line 15
    .line 16
    if-eq v0, v2, :cond_2

    .line 17
    .line 18
    goto :goto_1

    .line 19
    :cond_2
    iget-boolean v0, p1, Lׅ/og0;->y:Z

    .line 20
    .line 21
    iget-boolean v2, p0, Lׅ/og0;->y:Z

    .line 22
    .line 23
    if-eq v0, v2, :cond_3

    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_3
    if-eqz v2, :cond_5

    .line 27
    .line 28
    iget-object v0, p1, Lׅ/og0;->x:Ljava/lang/Object;

    .line 29
    .line 30
    if-nez v0, :cond_4

    .line 31
    .line 32
    iget-object v0, p0, Lׅ/og0;->x:Ljava/lang/Object;

    .line 33
    .line 34
    if-eqz v0, :cond_5

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_4
    iget-object v2, p0, Lׅ/og0;->x:Ljava/lang/Object;

    .line 38
    .line 39
    invoke-virtual {v0, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-nez v0, :cond_5

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_5
    iget-object v0, p0, Lׅ/og0;->A:[I

    .line 47
    .line 48
    iget-object v2, p0, Lׅ/og0;->X:[Ljava/lang/Object;

    .line 49
    .line 50
    array-length v3, v0

    .line 51
    const/4 v4, 0x0

    .line 52
    :goto_0
    if-ge v4, v3, :cond_8

    .line 53
    .line 54
    aget v5, v0, v4

    .line 55
    .line 56
    if-eqz v5, :cond_7

    .line 57
    .line 58
    aget-object v6, v2, v4

    .line 59
    .line 60
    if-nez v6, :cond_6

    .line 61
    .line 62
    sget-object v6, Lׅ/iz0;->p:Ljava/lang/Object;

    .line 63
    .line 64
    invoke-virtual {p1, v5, v6}, Lׅ/og0;->B(ILjava/lang/Object;)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v5

    .line 68
    if-eqz v5, :cond_7

    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_6
    invoke-virtual {p1, v5}, Lׅ/og0;->get(I)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v5

    .line 75
    invoke-virtual {v6, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result v5

    .line 79
    if-nez v5, :cond_7

    .line 80
    .line 81
    :goto_1
    return v1

    .line 82
    :cond_7
    add-int/lit8 v4, v4, 0x1

    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_8
    :goto_2
    const/4 p1, 0x1

    .line 86
    return p1
.end method

.method public final get(I)Ljava/lang/Object;
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    iget-boolean p1, p0, Lׅ/og0;->y:Z

    .line 4
    .line 5
    if-eqz p1, :cond_1

    .line 6
    .line 7
    iget-object p1, p0, Lׅ/og0;->x:Ljava/lang/Object;

    .line 8
    .line 9
    return-object p1

    .line 10
    :cond_0
    invoke-virtual {p0, p1}, Lׅ/og0;->А(I)I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    if-ltz p1, :cond_1

    .line 15
    .line 16
    iget-object v0, p0, Lׅ/og0;->X:[Ljava/lang/Object;

    .line 17
    .line 18
    aget-object p1, v0, p1

    .line 19
    .line 20
    return-object p1

    .line 21
    :cond_1
    const/4 p1, 0x0

    .line 22
    return-object p1
.end method

.method public final hashCode()I
    .locals 6

    .line 1
    iget v0, p0, Lׅ/og0;->B:I

    .line 2
    .line 3
    iget-boolean v1, p0, Lׅ/og0;->y:Z

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    iget-object v1, p0, Lׅ/og0;->x:Ljava/lang/Object;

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
    iget-object v1, p0, Lׅ/og0;->A:[I

    .line 17
    .line 18
    iget-object v2, p0, Lׅ/og0;->X:[Ljava/lang/Object;

    .line 19
    .line 20
    array-length v3, v1

    .line 21
    const/4 v4, 0x0

    .line 22
    :goto_0
    if-ge v4, v3, :cond_3

    .line 23
    .line 24
    aget v5, v1, v4

    .line 25
    .line 26
    if-eqz v5, :cond_2

    .line 27
    .line 28
    mul-int/lit8 v5, v5, 0x1f

    .line 29
    .line 30
    add-int/2addr v5, v0

    .line 31
    aget-object v0, v2, v4

    .line 32
    .line 33
    if-eqz v0, :cond_1

    .line 34
    .line 35
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    add-int/2addr v0, v5

    .line 40
    goto :goto_1

    .line 41
    :cond_1
    move v0, v5

    .line 42
    :cond_2
    :goto_1
    add-int/lit8 v4, v4, 0x1

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_3
    return v0
.end method

.method public final iterator()Ljava/util/Iterator;
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/og0;->P:Lׅ/lg0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lׅ/lg0;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lׅ/lg0;-><init>(Lׅ/og0;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lׅ/og0;->P:Lׅ/lg0;

    .line 11
    .line 12
    new-instance v0, Lׅ/lg0;

    .line 13
    .line 14
    invoke-direct {v0, p0}, Lׅ/lg0;-><init>(Lׅ/og0;)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lׅ/og0;->р:Lׅ/lg0;

    .line 18
    .line 19
    :cond_0
    iget-object v0, p0, Lׅ/og0;->P:Lׅ/lg0;

    .line 20
    .line 21
    iget-boolean v1, v0, Lׅ/mg0;->y:Z

    .line 22
    .line 23
    const/4 v2, 0x0

    .line 24
    const/4 v3, 0x1

    .line 25
    if-nez v1, :cond_1

    .line 26
    .line 27
    invoke-virtual {v0}, Lׅ/mg0;->А()V

    .line 28
    .line 29
    .line 30
    iget-object v0, p0, Lׅ/og0;->P:Lׅ/lg0;

    .line 31
    .line 32
    iput-boolean v3, v0, Lׅ/mg0;->y:Z

    .line 33
    .line 34
    iget-object v1, p0, Lׅ/og0;->р:Lׅ/lg0;

    .line 35
    .line 36
    iput-boolean v2, v1, Lׅ/mg0;->y:Z

    .line 37
    .line 38
    return-object v0

    .line 39
    :cond_1
    iget-object v0, p0, Lׅ/og0;->р:Lׅ/lg0;

    .line 40
    .line 41
    invoke-virtual {v0}, Lׅ/mg0;->А()V

    .line 42
    .line 43
    .line 44
    iget-object v0, p0, Lׅ/og0;->р:Lׅ/lg0;

    .line 45
    .line 46
    iput-boolean v3, v0, Lׅ/mg0;->y:Z

    .line 47
    .line 48
    iget-object v1, p0, Lׅ/og0;->P:Lׅ/lg0;

    .line 49
    .line 50
    iput-boolean v2, v1, Lׅ/mg0;->y:Z

    .line 51
    .line 52
    return-object v0
.end method

.method public final remove(I)Ljava/lang/Object;
    .locals 12

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    if-nez p1, :cond_1

    .line 4
    .line 5
    iget-boolean p1, p0, Lׅ/og0;->y:Z

    .line 6
    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iput-boolean v0, p0, Lׅ/og0;->y:Z

    .line 11
    .line 12
    iget-object p1, p0, Lׅ/og0;->x:Ljava/lang/Object;

    .line 13
    .line 14
    iput-object v1, p0, Lׅ/og0;->x:Ljava/lang/Object;

    .line 15
    .line 16
    iget v0, p0, Lׅ/og0;->B:I

    .line 17
    .line 18
    add-int/lit8 v0, v0, -0x1

    .line 19
    .line 20
    iput v0, p0, Lׅ/og0;->B:I

    .line 21
    .line 22
    return-object p1

    .line 23
    :cond_1
    invoke-virtual {p0, p1}, Lׅ/og0;->А(I)I

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-gez p1, :cond_2

    .line 28
    .line 29
    :goto_0
    return-object v1

    .line 30
    :cond_2
    iget-object v2, p0, Lׅ/og0;->A:[I

    .line 31
    .line 32
    iget-object v3, p0, Lׅ/og0;->X:[Ljava/lang/Object;

    .line 33
    .line 34
    aget-object v4, v3, p1

    .line 35
    .line 36
    iget v5, p0, Lׅ/og0;->Р:I

    .line 37
    .line 38
    add-int/lit8 v6, p1, 0x1

    .line 39
    .line 40
    :goto_1
    and-int/2addr v6, v5

    .line 41
    aget v7, v2, v6

    .line 42
    .line 43
    if-eqz v7, :cond_4

    .line 44
    .line 45
    int-to-long v8, v7

    .line 46
    const-wide v10, -0x61c8864680b583ebL

    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    mul-long v8, v8, v10

    .line 52
    .line 53
    iget v10, p0, Lׅ/og0;->H:I

    .line 54
    .line 55
    ushr-long/2addr v8, v10

    .line 56
    long-to-int v9, v8

    .line 57
    sub-int v8, v6, v9

    .line 58
    .line 59
    and-int/2addr v8, v5

    .line 60
    sub-int v9, p1, v9

    .line 61
    .line 62
    and-int/2addr v9, v5

    .line 63
    if-le v8, v9, :cond_3

    .line 64
    .line 65
    aput v7, v2, p1

    .line 66
    .line 67
    aget-object v7, v3, v6

    .line 68
    .line 69
    aput-object v7, v3, p1

    .line 70
    .line 71
    move p1, v6

    .line 72
    :cond_3
    add-int/lit8 v6, v6, 0x1

    .line 73
    .line 74
    goto :goto_1

    .line 75
    :cond_4
    aput v0, v2, p1

    .line 76
    .line 77
    aput-object v1, v3, p1

    .line 78
    .line 79
    iget p1, p0, Lׅ/og0;->B:I

    .line 80
    .line 81
    add-int/lit8 p1, p1, -0x1

    .line 82
    .line 83
    iput p1, p0, Lׅ/og0;->B:I

    .line 84
    .line 85
    return-object v4
.end method

.method public final toString()Ljava/lang/String;
    .locals 7

    .line 1
    iget v0, p0, Lׅ/og0;->B:I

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
    iget-object v1, p0, Lׅ/og0;->A:[I

    .line 21
    .line 22
    iget-object v2, p0, Lׅ/og0;->X:[Ljava/lang/Object;

    .line 23
    .line 24
    array-length v3, v1

    .line 25
    iget-boolean v4, p0, Lׅ/og0;->y:Z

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
    iget-object v4, p0, Lׅ/og0;->x:Ljava/lang/Object;

    .line 37
    .line 38
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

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
    aget-object v3, v2, v4

    .line 59
    .line 60
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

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
    aget-object v3, v2, v4

    .line 85
    .line 86
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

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
    iget-object v0, p0, Lׅ/og0;->A:[I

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
    iget v3, p0, Lׅ/og0;->H:I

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
    iget v1, p0, Lׅ/og0;->Р:I

    .line 29
    .line 30
    and-int/2addr v2, v1

    .line 31
    goto :goto_0
.end method

.method public final х()Lׅ/ng0;
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/og0;->p:Lׅ/ng0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lׅ/ng0;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lׅ/mg0;-><init>(Lׅ/og0;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lׅ/og0;->p:Lׅ/ng0;

    .line 11
    .line 12
    new-instance v0, Lׅ/ng0;

    .line 13
    .line 14
    invoke-direct {v0, p0}, Lׅ/mg0;-><init>(Lׅ/og0;)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lׅ/og0;->О:Lׅ/ng0;

    .line 18
    .line 19
    :cond_0
    iget-object v0, p0, Lׅ/og0;->p:Lׅ/ng0;

    .line 20
    .line 21
    iget-boolean v1, v0, Lׅ/mg0;->y:Z

    .line 22
    .line 23
    const/4 v2, 0x0

    .line 24
    const/4 v3, 0x1

    .line 25
    if-nez v1, :cond_1

    .line 26
    .line 27
    invoke-virtual {v0}, Lׅ/mg0;->А()V

    .line 28
    .line 29
    .line 30
    iget-object v0, p0, Lׅ/og0;->p:Lׅ/ng0;

    .line 31
    .line 32
    iput-boolean v3, v0, Lׅ/mg0;->y:Z

    .line 33
    .line 34
    iget-object v1, p0, Lׅ/og0;->О:Lׅ/ng0;

    .line 35
    .line 36
    iput-boolean v2, v1, Lׅ/mg0;->y:Z

    .line 37
    .line 38
    return-object v0

    .line 39
    :cond_1
    iget-object v0, p0, Lׅ/og0;->О:Lׅ/ng0;

    .line 40
    .line 41
    invoke-virtual {v0}, Lׅ/mg0;->А()V

    .line 42
    .line 43
    .line 44
    iget-object v0, p0, Lׅ/og0;->О:Lׅ/ng0;

    .line 45
    .line 46
    iput-boolean v3, v0, Lׅ/mg0;->y:Z

    .line 47
    .line 48
    iget-object v1, p0, Lׅ/og0;->p:Lׅ/ng0;

    .line 49
    .line 50
    iput-boolean v2, v1, Lׅ/mg0;->y:Z

    .line 51
    .line 52
    return-object v0
.end method
