.class public Lqb/o;
.super Lpb/a;
.source "SourceFile"


# static fields
.field public static final Ua:I = 0x1

.field public static final Va:I = 0x2

.field public static final Wa:I = 0x4

.field public static final Xa:I = 0x0

.field public static final Ya:I = 0x10

.field public static final Za:I = 0x20

.field public static final ab:I = 0x30

.field public static final bb:I = 0x40

.field public static final cb:I = 0x1000

.field public static final db:I = 0x4000

.field public static final eb:I = 0x10

.field public static final fb:I = 0x0

.field public static final gb:I = 0x1

.field public static final hb:I = 0x2


# instance fields
.field public R4:I

.field public R8:I

.field public Sa:I

.field public Ta:I

.field public ba:I

.field public h5:I

.field public h6:I


# direct methods
.method public constructor <init>(Ldb/i;Ljava/lang/String;IIIILpb/c;)V
    .locals 1

    .line 1
    const/16 v0, 0x2d

    .line 2
    .line 3
    invoke-direct {p0, p1, v0, p2, p7}, Lpb/a;-><init>(Ldb/i;BLjava/lang/String;Lpb/c;)V

    .line 4
    .line 5
    .line 6
    iput p6, p0, Lqb/o;->R8:I

    .line 7
    .line 8
    const/4 p1, 0x3

    .line 9
    and-int/lit8 p2, p3, 0x3

    .line 10
    .line 11
    iput p2, p0, Lqb/o;->h5:I

    .line 12
    .line 13
    const/4 p3, 0x2

    .line 14
    if-ne p2, p1, :cond_0

    .line 15
    .line 16
    iput p3, p0, Lqb/o;->h5:I

    .line 17
    .line 18
    :cond_0
    and-int/lit8 p1, p4, 0x1

    .line 19
    .line 20
    const/16 p2, 0x20

    .line 21
    .line 22
    const/16 p6, 0x40

    .line 23
    .line 24
    const/16 p7, 0x10

    .line 25
    .line 26
    if-eqz p1, :cond_1

    .line 27
    .line 28
    and-int/lit8 v0, p4, 0x2

    .line 29
    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    iget p1, p0, Lqb/o;->h5:I

    .line 33
    .line 34
    or-int/2addr p1, p6

    .line 35
    iput p1, p0, Lqb/o;->h5:I

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    if-nez p4, :cond_2

    .line 39
    .line 40
    iget p1, p0, Lqb/o;->h5:I

    .line 41
    .line 42
    or-int/2addr p1, p7

    .line 43
    iput p1, p0, Lqb/o;->h5:I

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_2
    and-int/2addr p4, p3

    .line 47
    if-nez p4, :cond_3

    .line 48
    .line 49
    iget p1, p0, Lqb/o;->h5:I

    .line 50
    .line 51
    or-int/2addr p1, p2

    .line 52
    iput p1, p0, Lqb/o;->h5:I

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_3
    if-nez p1, :cond_4

    .line 56
    .line 57
    iget p1, p0, Lqb/o;->h5:I

    .line 58
    .line 59
    or-int/lit8 p1, p1, 0x30

    .line 60
    .line 61
    iput p1, p0, Lqb/o;->h5:I

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_4
    iget p1, p0, Lqb/o;->h5:I

    .line 65
    .line 66
    or-int/2addr p1, p7

    .line 67
    iput p1, p0, Lqb/o;->h5:I

    .line 68
    .line 69
    :goto_0
    iget p1, p0, Lqb/o;->h5:I

    .line 70
    .line 71
    and-int/lit8 p1, p1, -0x2

    .line 72
    .line 73
    iput p1, p0, Lqb/o;->h5:I

    .line 74
    .line 75
    const/16 p1, 0x16

    .line 76
    .line 77
    iput p1, p0, Lqb/o;->h6:I

    .line 78
    .line 79
    and-int/lit8 p1, p5, 0x40

    .line 80
    .line 81
    if-ne p1, p6, :cond_6

    .line 82
    .line 83
    and-int/lit8 p1, p5, 0x10

    .line 84
    .line 85
    if-ne p1, p7, :cond_5

    .line 86
    .line 87
    const/16 p1, 0x12

    .line 88
    .line 89
    iput p1, p0, Lqb/o;->Sa:I

    .line 90
    .line 91
    goto :goto_1

    .line 92
    :cond_5
    iput p3, p0, Lqb/o;->Sa:I

    .line 93
    .line 94
    goto :goto_1

    .line 95
    :cond_6
    and-int/lit8 p1, p5, 0x10

    .line 96
    .line 97
    if-ne p1, p7, :cond_8

    .line 98
    .line 99
    and-int/lit8 p1, p5, 0x20

    .line 100
    .line 101
    if-ne p1, p2, :cond_7

    .line 102
    .line 103
    iput p7, p0, Lqb/o;->Sa:I

    .line 104
    .line 105
    goto :goto_1

    .line 106
    :cond_7
    const/16 p1, 0x11

    .line 107
    .line 108
    iput p1, p0, Lqb/o;->Sa:I

    .line 109
    .line 110
    goto :goto_1

    .line 111
    :cond_8
    const/4 p1, 0x1

    .line 112
    iput p1, p0, Lqb/o;->Sa:I

    .line 113
    .line 114
    :goto_1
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
    .locals 2

    .line 1
    invoke-virtual {p0}, Lpb/c;->C0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    add-int/lit8 v0, p2, 0x1

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    aput-byte v1, p1, p2

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move v0, p2

    .line 14
    :goto_0
    iget-object v1, p0, Lpb/c;->t:Ljava/lang/String;

    .line 15
    .line 16
    invoke-virtual {p0, v1, p1, v0}, Lpb/c;->W0(Ljava/lang/String;[BI)I

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    add-int/2addr v0, p1

    .line 21
    sub-int/2addr v0, p2

    .line 22
    return v0
.end method

.method public V0([BI)I
    .locals 4

    .line 1
    iget v0, p0, Lqb/o;->R4:I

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
    iget v1, p0, Lqb/o;->h5:I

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
    iget v1, p0, Lqb/o;->h6:I

    .line 18
    .line 19
    int-to-long v1, v1

    .line 20
    invoke-static {v1, v2, p1, v0}, LFb/a;->f(J[BI)V

    .line 21
    .line 22
    .line 23
    add-int/lit8 v0, p2, 0x6

    .line 24
    .line 25
    iget v1, p0, Lqb/o;->R8:I

    .line 26
    .line 27
    int-to-long v1, v1

    .line 28
    invoke-static {v1, v2, p1, v0}, LFb/a;->f(J[BI)V

    .line 29
    .line 30
    .line 31
    add-int/lit8 v0, p2, 0x8

    .line 32
    .line 33
    const/4 v1, 0x0

    .line 34
    iput v1, p0, Lqb/o;->ba:I

    .line 35
    .line 36
    int-to-long v2, v1

    .line 37
    invoke-static {v2, v3, p1, v0}, LFb/a;->g(J[BI)V

    .line 38
    .line 39
    .line 40
    add-int/lit8 v0, p2, 0xc

    .line 41
    .line 42
    iget v2, p0, Lqb/o;->Sa:I

    .line 43
    .line 44
    int-to-long v2, v2

    .line 45
    invoke-static {v2, v3, p1, v0}, LFb/a;->f(J[BI)V

    .line 46
    .line 47
    .line 48
    add-int/lit8 v0, p2, 0xe

    .line 49
    .line 50
    iget v2, p0, Lqb/o;->Ta:I

    .line 51
    .line 52
    int-to-long v2, v2

    .line 53
    invoke-static {v2, v3, p1, v0}, LFb/a;->g(J[BI)V

    .line 54
    .line 55
    .line 56
    add-int/lit8 v0, p2, 0x12

    .line 57
    .line 58
    const/4 v2, 0x0

    .line 59
    :goto_0
    const/16 v3, 0x8

    .line 60
    .line 61
    if-ge v2, v3, :cond_0

    .line 62
    .line 63
    add-int/lit8 v3, v0, 0x1

    .line 64
    .line 65
    aput-byte v1, p1, v0

    .line 66
    .line 67
    add-int/lit8 v2, v2, 0x1

    .line 68
    .line 69
    move v0, v3

    .line 70
    goto :goto_0

    .line 71
    :cond_0
    sub-int/2addr v0, p2

    .line 72
    return v0
.end method

.method public Z0(Ldb/i;B)I
    .locals 1

    .line 1
    const/16 v0, 0x2e

    .line 2
    .line 3
    if-ne p2, v0, :cond_0

    .line 4
    .line 5
    const-string p2, "OpenAndX.ReadAndX"

    .line 6
    .line 7
    invoke-interface {p1, p2}, Ldb/i;->v0(Ljava/lang/String;)I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    :goto_0
    return p1
.end method

.method public toString()Ljava/lang/String;
    .locals 6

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
    const-string v2, "SmbComOpenAndX["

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
    const-string v2, ",flags=0x"

    .line 21
    .line 22
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    iget v2, p0, Lqb/o;->R4:I

    .line 26
    .line 27
    const/4 v3, 0x2

    .line 28
    invoke-static {v2, v3}, LNb/e;->c(II)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    const-string v2, ",desiredAccess=0x"

    .line 36
    .line 37
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    iget v2, p0, Lqb/o;->h5:I

    .line 41
    .line 42
    const/4 v4, 0x4

    .line 43
    invoke-static {v2, v4}, LNb/e;->c(II)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    const-string v2, ",searchAttributes=0x"

    .line 51
    .line 52
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    iget v2, p0, Lqb/o;->h6:I

    .line 56
    .line 57
    invoke-static {v2, v4}, LNb/e;->c(II)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    const-string v2, ",fileAttributes=0x"

    .line 65
    .line 66
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    iget v2, p0, Lqb/o;->R8:I

    .line 70
    .line 71
    invoke-static {v2, v4}, LNb/e;->c(II)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    const-string v2, ",creationTime="

    .line 79
    .line 80
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    new-instance v2, Ljava/util/Date;

    .line 84
    .line 85
    iget v4, p0, Lqb/o;->ba:I

    .line 86
    .line 87
    int-to-long v4, v4

    .line 88
    invoke-direct {v2, v4, v5}, Ljava/util/Date;-><init>(J)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    const-string v2, ",openFunction=0x"

    .line 95
    .line 96
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    iget v2, p0, Lqb/o;->Sa:I

    .line 100
    .line 101
    invoke-static {v2, v3}, LNb/e;->c(II)Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v2

    .line 105
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    const-string v2, ",allocationSize="

    .line 109
    .line 110
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    iget v2, p0, Lqb/o;->Ta:I

    .line 114
    .line 115
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    const-string v2, ",fileName="

    .line 119
    .line 120
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 121
    .line 122
    .line 123
    iget-object v2, p0, Lpb/c;->t:Ljava/lang/String;

    .line 124
    .line 125
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    const-string v2, "]"

    .line 129
    .line 130
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 131
    .line 132
    .line 133
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v1

    .line 137
    invoke-direct {v0, v1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    return-object v0
.end method
