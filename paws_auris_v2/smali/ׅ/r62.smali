.class public Lׅ/r62;
.super Lׅ/q62;
.source "_"


# instance fields
.field public final M:I

.field public final N:Lׅ/c4;

.field public final Q:I


# direct methods
.method public constructor <init>(ILׅ/xk;IIFLׅ/c4;II)V
    .locals 7

    .line 1
    const/4 v4, 0x0

    .line 2
    move-object v0, p0

    .line 3
    move v1, p1

    .line 4
    move-object v2, p2

    .line 5
    move v3, p3

    .line 6
    move v6, p4

    .line 7
    move v5, p5

    .line 8
    invoke-direct/range {v0 .. v6}, Lׅ/q62;-><init>(ILׅ/xk;IIFI)V

    .line 9
    .line 10
    .line 11
    iput p7, v0, Lׅ/r62;->M:I

    .line 12
    .line 13
    iput-object p6, v0, Lׅ/r62;->N:Lׅ/c4;

    .line 14
    .line 15
    iput p8, v0, Lׅ/r62;->Q:I

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final D(IZ[I)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p3

    .line 4
    .line 5
    iget-object v2, v0, Lׅ/k0;->O:Lׅ/xk;

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    invoke-virtual {v2, v0}, Lׅ/xk;->В(Lׅ/k0;)I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v2, 0x0

    .line 15
    :goto_0
    iget-object v4, v0, Lׅ/r62;->N:Lׅ/c4;

    .line 16
    .line 17
    if-eqz v4, :cond_1

    .line 18
    .line 19
    iget-object v4, v4, Lׅ/c4;->K:[Lׅ/jl0;

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_1
    const/4 v4, 0x0

    .line 23
    :goto_1
    iget v5, v0, Lׅ/k0;->О:I

    .line 24
    .line 25
    iget v6, v0, Lׅ/r62;->M:I

    .line 26
    .line 27
    sub-int v6, v5, v6

    .line 28
    .line 29
    iget v7, v0, Lׅ/k0;->p:I

    .line 30
    .line 31
    if-eqz p2, :cond_2

    .line 32
    .line 33
    goto :goto_2

    .line 34
    :cond_2
    const/4 v7, 0x0

    .line 35
    :goto_2
    array-length v8, v1

    .line 36
    const/4 v9, 0x0

    .line 37
    :goto_3
    if-ge v9, v8, :cond_a

    .line 38
    .line 39
    aget v10, v1, v9

    .line 40
    .line 41
    if-gez v10, :cond_3

    .line 42
    .line 43
    goto :goto_7

    .line 44
    :cond_3
    add-int/2addr v10, v7

    .line 45
    mul-int v11, v10, v5

    .line 46
    .line 47
    if-eqz v4, :cond_9

    .line 48
    .line 49
    array-length v12, v4

    .line 50
    if-nez v12, :cond_4

    .line 51
    .line 52
    goto :goto_5

    .line 53
    :cond_4
    array-length v12, v4

    .line 54
    add-int/lit8 v12, v12, -0x1

    .line 55
    .line 56
    const/4 v13, 0x0

    .line 57
    :cond_5
    :goto_4
    if-gt v13, v12, :cond_8

    .line 58
    .line 59
    sub-int v14, v12, v13

    .line 60
    .line 61
    div-int/lit8 v14, v14, 0x2

    .line 62
    .line 63
    add-int/2addr v14, v13

    .line 64
    aget-object v15, v4, v14

    .line 65
    .line 66
    iget v3, v15, Lׅ/jl0;->В:I

    .line 67
    .line 68
    if-ge v3, v10, :cond_6

    .line 69
    .line 70
    add-int/lit8 v13, v14, 0x1

    .line 71
    .line 72
    goto :goto_4

    .line 73
    :cond_6
    if-le v3, v10, :cond_7

    .line 74
    .line 75
    add-int/lit8 v12, v14, -0x1

    .line 76
    .line 77
    goto :goto_4

    .line 78
    :cond_7
    if-ne v3, v10, :cond_5

    .line 79
    .line 80
    iget v3, v15, Lׅ/jl0;->B:I

    .line 81
    .line 82
    add-int/lit8 v3, v3, -0x1

    .line 83
    .line 84
    goto :goto_6

    .line 85
    :cond_8
    array-length v3, v4

    .line 86
    add-int/lit8 v13, v13, -0x1

    .line 87
    .line 88
    if-ltz v13, :cond_9

    .line 89
    .line 90
    if-ge v13, v3, :cond_9

    .line 91
    .line 92
    aget-object v3, v4, v13

    .line 93
    .line 94
    iget v3, v3, Lׅ/jl0;->B:I

    .line 95
    .line 96
    goto :goto_6

    .line 97
    :cond_9
    :goto_5
    const/4 v3, 0x0

    .line 98
    :goto_6
    neg-int v10, v6

    .line 99
    mul-int v10, v10, v3

    .line 100
    .line 101
    add-int/2addr v10, v11

    .line 102
    add-int/2addr v10, v2

    .line 103
    aput v10, v1, v9

    .line 104
    .line 105
    :goto_7
    add-int/lit8 v9, v9, 0x1

    .line 106
    .line 107
    goto :goto_3

    .line 108
    :cond_a
    return-void
.end method

.method public final V(II)I
    .locals 0

    .line 1
    iget-object p2, p0, Lׅ/r62;->N:Lׅ/c4;

    .line 2
    .line 3
    if-eqz p2, :cond_2

    .line 4
    .line 5
    invoke-virtual {p2, p1}, Lׅ/c4;->o(I)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    const p2, 0x7f0d0141

    .line 10
    .line 11
    .line 12
    if-ne p1, p2, :cond_0

    .line 13
    .line 14
    iget p1, p0, Lׅ/r62;->M:I

    .line 15
    .line 16
    return p1

    .line 17
    :cond_0
    const p2, 0x7f0400d6

    .line 18
    .line 19
    .line 20
    if-eq p1, p2, :cond_1

    .line 21
    .line 22
    const p2, 0x7f0400cf

    .line 23
    .line 24
    .line 25
    if-ne p1, p2, :cond_2

    .line 26
    .line 27
    :cond_1
    iget p1, p0, Lׅ/r62;->Q:I

    .line 28
    .line 29
    return p1

    .line 30
    :cond_2
    iget p1, p0, Lׅ/k0;->О:I

    .line 31
    .line 32
    return p1
.end method
