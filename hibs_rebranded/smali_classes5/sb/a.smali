.class public abstract Lsb/a;
.super Lpb/c;
.source "SourceFile"

# interfaces
.implements Ljava/util/Enumeration;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lpb/c;",
        "Ljava/util/Enumeration<",
        "Lsb/a;",
        ">;"
    }
.end annotation


# static fields
.field public static final gb:I = 0x3d

.field public static final hb:I = 0x33

.field public static final ib:I = 0x1

.field public static final jb:I = 0x2

.field public static final kb:I = 0x4

.field public static final lb:I = 0xffff

.field public static final mb:B = 0x1t

.field public static final nb:B = 0x2t

.field public static final ob:B = 0x3t

.field public static final pb:B = 0x5t

.field public static final qb:B = 0x10t

.field public static final rb:B = 0x7t

.field public static final sb:B = 0x8t

.field public static final tb:B = 0x0t

.field public static final ub:B = 0x68t

.field public static final vb:B = -0x29t

.field public static final wb:B = 0x23t

.field public static final xb:B = 0x53t

.field public static final yb:B = 0x54t

.field public static final zb:B = 0x26t


# instance fields
.field public I4:I

.field public R4:I

.field public R8:I

.field public Sa:I

.field public Ta:I

.field public Ua:I

.field public V2:I

.field public V3:Z

.field public Va:I

.field public Wa:I

.field public Xa:I

.field public Ya:I

.field public Za:B

.field public ab:I

.field public b4:Z

.field public ba:I

.field public bb:I

.field public cb:B

.field public db:Ljava/lang/String;

.field public eb:I

.field public fb:[B

.field public h3:I

.field public h4:I

.field public h5:I

.field public h6:I

.field public q3:I


# direct methods
.method public constructor <init>(Ldb/i;BB)V
    .locals 1

    .line 1
    invoke-direct {p0, p1, p2}, Lpb/c;-><init>(Ldb/i;B)V

    .line 2
    .line 3
    .line 4
    const/4 p2, 0x0

    .line 5
    iput p2, p0, Lsb/a;->V2:I

    .line 6
    .line 7
    iput p2, p0, Lsb/a;->h3:I

    .line 8
    .line 9
    iput p2, p0, Lsb/a;->q3:I

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    iput-boolean v0, p0, Lsb/a;->V3:Z

    .line 13
    .line 14
    iput-boolean v0, p0, Lsb/a;->b4:Z

    .line 15
    .line 16
    iput p2, p0, Lsb/a;->ab:I

    .line 17
    .line 18
    iput v0, p0, Lsb/a;->bb:I

    .line 19
    .line 20
    const-string p2, ""

    .line 21
    .line 22
    iput-object p2, p0, Lsb/a;->db:Ljava/lang/String;

    .line 23
    .line 24
    iput-byte p3, p0, Lsb/a;->cb:B

    .line 25
    .line 26
    invoke-interface {p1}, Ldb/i;->g()I

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    add-int/lit16 p1, p1, -0x200

    .line 31
    .line 32
    iput p1, p0, Lsb/a;->Ya:I

    .line 33
    .line 34
    const/16 p1, 0x400

    .line 35
    .line 36
    iput p1, p0, Lsb/a;->Xa:I

    .line 37
    .line 38
    const/16 p1, 0x3d

    .line 39
    .line 40
    iput p1, p0, Lsb/a;->R4:I

    .line 41
    .line 42
    const/16 p1, 0x33

    .line 43
    .line 44
    iput p1, p0, Lsb/a;->h5:I

    .line 45
    .line 46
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
    .locals 6

    .line 1
    invoke-virtual {p0}, Lpb/c;->X()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/16 v1, 0x25

    .line 6
    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lpb/c;->B0()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, Lsb/a;->db:Ljava/lang/String;

    .line 16
    .line 17
    invoke-virtual {p0, v0, p1, p2}, Lpb/c;->W0(Ljava/lang/String;[BI)I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    add-int/2addr v0, p2

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    move v0, p2

    .line 24
    :goto_0
    iget v1, p0, Lsb/a;->h3:I

    .line 25
    .line 26
    add-int/2addr v0, v1

    .line 27
    iget v1, p0, Lsb/a;->h6:I

    .line 28
    .line 29
    if-lez v1, :cond_1

    .line 30
    .line 31
    iget-object v2, p0, Lsb/a;->fb:[B

    .line 32
    .line 33
    iget v3, p0, Lsb/a;->h4:I

    .line 34
    .line 35
    iget v4, p0, Lpb/c;->c:I

    .line 36
    .line 37
    iget v5, p0, Lsb/a;->R8:I

    .line 38
    .line 39
    add-int/2addr v4, v5

    .line 40
    invoke-static {v2, v3, p1, v4, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 41
    .line 42
    .line 43
    iget v1, p0, Lpb/c;->c:I

    .line 44
    .line 45
    iget v2, p0, Lsb/a;->R8:I

    .line 46
    .line 47
    add-int/2addr v1, v2

    .line 48
    iget v2, p0, Lsb/a;->h6:I

    .line 49
    .line 50
    add-int/2addr v1, v2

    .line 51
    iget v2, p0, Lsb/a;->q3:I

    .line 52
    .line 53
    add-int/2addr v1, v2

    .line 54
    invoke-static {v0, v1}, Ljava/lang/Math;->max(II)I

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    :cond_1
    iget v1, p0, Lsb/a;->Sa:I

    .line 59
    .line 60
    if-lez v1, :cond_2

    .line 61
    .line 62
    iget-object v2, p0, Lsb/a;->fb:[B

    .line 63
    .line 64
    iget v3, p0, Lsb/a;->I4:I

    .line 65
    .line 66
    iget v4, p0, Lpb/c;->c:I

    .line 67
    .line 68
    iget v5, p0, Lsb/a;->Ta:I

    .line 69
    .line 70
    add-int/2addr v4, v5

    .line 71
    invoke-static {v2, v3, p1, v4, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 72
    .line 73
    .line 74
    iget p1, p0, Lsb/a;->I4:I

    .line 75
    .line 76
    iget v1, p0, Lsb/a;->Sa:I

    .line 77
    .line 78
    add-int/2addr p1, v1

    .line 79
    iput p1, p0, Lsb/a;->I4:I

    .line 80
    .line 81
    iget p1, p0, Lpb/c;->c:I

    .line 82
    .line 83
    iget v2, p0, Lsb/a;->Ta:I

    .line 84
    .line 85
    add-int/2addr p1, v2

    .line 86
    add-int/2addr p1, v1

    .line 87
    invoke-static {v0, p1}, Ljava/lang/Math;->max(II)I

    .line 88
    .line 89
    .line 90
    move-result v0

    .line 91
    :cond_2
    sub-int/2addr v0, p2

    .line 92
    return v0
.end method

.method public V0([BI)I
    .locals 6

    .line 1
    iget v0, p0, Lsb/a;->Va:I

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
    iget v1, p0, Lsb/a;->Wa:I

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
    invoke-virtual {p0}, Lpb/c;->X()I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    const/4 v2, 0x0

    .line 22
    const/16 v3, 0x26

    .line 23
    .line 24
    if-eq v1, v3, :cond_0

    .line 25
    .line 26
    iget v1, p0, Lsb/a;->Xa:I

    .line 27
    .line 28
    int-to-long v4, v1

    .line 29
    invoke-static {v4, v5, p1, v0}, LFb/a;->f(J[BI)V

    .line 30
    .line 31
    .line 32
    add-int/lit8 v0, p2, 0x6

    .line 33
    .line 34
    iget v1, p0, Lsb/a;->Ya:I

    .line 35
    .line 36
    int-to-long v4, v1

    .line 37
    invoke-static {v4, v5, p1, v0}, LFb/a;->f(J[BI)V

    .line 38
    .line 39
    .line 40
    add-int/lit8 v0, p2, 0x8

    .line 41
    .line 42
    add-int/lit8 v1, p2, 0x9

    .line 43
    .line 44
    iget-byte v4, p0, Lsb/a;->Za:B

    .line 45
    .line 46
    aput-byte v4, p1, v0

    .line 47
    .line 48
    add-int/lit8 v0, p2, 0xa

    .line 49
    .line 50
    aput-byte v2, p1, v1

    .line 51
    .line 52
    iget v1, p0, Lsb/a;->V2:I

    .line 53
    .line 54
    int-to-long v4, v1

    .line 55
    invoke-static {v4, v5, p1, v0}, LFb/a;->f(J[BI)V

    .line 56
    .line 57
    .line 58
    add-int/lit8 v0, p2, 0xc

    .line 59
    .line 60
    iget v1, p0, Lsb/a;->ab:I

    .line 61
    .line 62
    int-to-long v4, v1

    .line 63
    invoke-static {v4, v5, p1, v0}, LFb/a;->g(J[BI)V

    .line 64
    .line 65
    .line 66
    add-int/lit8 v0, p2, 0x10

    .line 67
    .line 68
    add-int/lit8 v1, p2, 0x11

    .line 69
    .line 70
    aput-byte v2, p1, v0

    .line 71
    .line 72
    add-int/lit8 v0, p2, 0x12

    .line 73
    .line 74
    aput-byte v2, p1, v1

    .line 75
    .line 76
    :cond_0
    iget v1, p0, Lsb/a;->h6:I

    .line 77
    .line 78
    int-to-long v4, v1

    .line 79
    invoke-static {v4, v5, p1, v0}, LFb/a;->f(J[BI)V

    .line 80
    .line 81
    .line 82
    add-int/lit8 v1, v0, 0x2

    .line 83
    .line 84
    iget v4, p0, Lsb/a;->R8:I

    .line 85
    .line 86
    int-to-long v4, v4

    .line 87
    invoke-static {v4, v5, p1, v1}, LFb/a;->f(J[BI)V

    .line 88
    .line 89
    .line 90
    add-int/lit8 v1, v0, 0x4

    .line 91
    .line 92
    invoke-virtual {p0}, Lpb/c;->X()I

    .line 93
    .line 94
    .line 95
    move-result v4

    .line 96
    if-ne v4, v3, :cond_1

    .line 97
    .line 98
    iget v4, p0, Lsb/a;->ba:I

    .line 99
    .line 100
    int-to-long v4, v4

    .line 101
    invoke-static {v4, v5, p1, v1}, LFb/a;->f(J[BI)V

    .line 102
    .line 103
    .line 104
    add-int/lit8 v1, v0, 0x6

    .line 105
    .line 106
    :cond_1
    iget v0, p0, Lsb/a;->Sa:I

    .line 107
    .line 108
    int-to-long v4, v0

    .line 109
    invoke-static {v4, v5, p1, v1}, LFb/a;->f(J[BI)V

    .line 110
    .line 111
    .line 112
    add-int/lit8 v0, v1, 0x2

    .line 113
    .line 114
    iget v4, p0, Lsb/a;->Sa:I

    .line 115
    .line 116
    if-nez v4, :cond_2

    .line 117
    .line 118
    const/4 v4, 0x0

    .line 119
    goto :goto_0

    .line 120
    :cond_2
    iget v4, p0, Lsb/a;->Ta:I

    .line 121
    .line 122
    :goto_0
    int-to-long v4, v4

    .line 123
    invoke-static {v4, v5, p1, v0}, LFb/a;->f(J[BI)V

    .line 124
    .line 125
    .line 126
    add-int/lit8 v0, v1, 0x4

    .line 127
    .line 128
    invoke-virtual {p0}, Lpb/c;->X()I

    .line 129
    .line 130
    .line 131
    move-result v4

    .line 132
    if-ne v4, v3, :cond_3

    .line 133
    .line 134
    iget v2, p0, Lsb/a;->Ua:I

    .line 135
    .line 136
    int-to-long v2, v2

    .line 137
    invoke-static {v2, v3, p1, v0}, LFb/a;->f(J[BI)V

    .line 138
    .line 139
    .line 140
    add-int/lit8 v1, v1, 0x6

    .line 141
    .line 142
    goto :goto_1

    .line 143
    :cond_3
    add-int/lit8 v3, v1, 0x5

    .line 144
    .line 145
    iget v4, p0, Lsb/a;->bb:I

    .line 146
    .line 147
    int-to-byte v4, v4

    .line 148
    aput-byte v4, p1, v0

    .line 149
    .line 150
    add-int/lit8 v1, v1, 0x6

    .line 151
    .line 152
    aput-byte v2, p1, v3

    .line 153
    .line 154
    invoke-virtual {p0, p1, v1}, Lsb/a;->n1([BI)I

    .line 155
    .line 156
    .line 157
    move-result p1

    .line 158
    add-int/2addr v1, p1

    .line 159
    :goto_1
    sub-int/2addr v1, p2

    .line 160
    return v1
.end method

.method public Y0()I
    .locals 1

    .line 1
    const/4 v0, 0x4

    .line 2
    return v0
.end method

.method public final Z0()B
    .locals 1

    .line 1
    iget-byte v0, p0, Lsb/a;->cb:B

    .line 2
    .line 3
    return v0
.end method

.method public a1()Lsb/a;
    .locals 5

    .line 1
    iget-boolean v0, p0, Lsb/a;->b4:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_1

    .line 5
    .line 6
    iput-boolean v1, p0, Lsb/a;->b4:Z

    .line 7
    .line 8
    iget v0, p0, Lsb/a;->R4:I

    .line 9
    .line 10
    iget v2, p0, Lsb/a;->bb:I

    .line 11
    .line 12
    mul-int/lit8 v2, v2, 0x2

    .line 13
    .line 14
    add-int/2addr v0, v2

    .line 15
    add-int/lit8 v0, v0, 0x2

    .line 16
    .line 17
    iput v0, p0, Lsb/a;->R8:I

    .line 18
    .line 19
    invoke-virtual {p0}, Lpb/c;->X()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    const/16 v2, 0x25

    .line 24
    .line 25
    if-ne v0, v2, :cond_0

    .line 26
    .line 27
    invoke-virtual {p0}, Lpb/c;->B0()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-nez v0, :cond_0

    .line 32
    .line 33
    iget v0, p0, Lsb/a;->R8:I

    .line 34
    .line 35
    iget-object v2, p0, Lsb/a;->db:Ljava/lang/String;

    .line 36
    .line 37
    invoke-virtual {p0, v2, v0}, Lpb/c;->S0(Ljava/lang/String;I)I

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    add-int/2addr v0, v2

    .line 42
    iput v0, p0, Lsb/a;->R8:I

    .line 43
    .line 44
    :cond_0
    iget v0, p0, Lsb/a;->R8:I

    .line 45
    .line 46
    invoke-virtual {p0, v0}, Lsb/a;->b1(I)I

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    iput v0, p0, Lsb/a;->h3:I

    .line 51
    .line 52
    iget v2, p0, Lsb/a;->R8:I

    .line 53
    .line 54
    add-int/2addr v2, v0

    .line 55
    iput v2, p0, Lsb/a;->R8:I

    .line 56
    .line 57
    iget-object v0, p0, Lsb/a;->fb:[B

    .line 58
    .line 59
    iget v2, p0, Lsb/a;->h4:I

    .line 60
    .line 61
    invoke-virtual {p0, v0, v2}, Lsb/a;->m1([BI)I

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    iput v0, p0, Lsb/a;->Va:I

    .line 66
    .line 67
    iput v0, p0, Lsb/a;->I4:I

    .line 68
    .line 69
    iget v2, p0, Lsb/a;->eb:I

    .line 70
    .line 71
    iget v3, p0, Lsb/a;->R8:I

    .line 72
    .line 73
    sub-int/2addr v2, v3

    .line 74
    invoke-static {v0, v2}, Ljava/lang/Math;->min(II)I

    .line 75
    .line 76
    .line 77
    move-result v0

    .line 78
    iput v0, p0, Lsb/a;->h6:I

    .line 79
    .line 80
    sub-int/2addr v2, v0

    .line 81
    iget v3, p0, Lsb/a;->R8:I

    .line 82
    .line 83
    add-int/2addr v3, v0

    .line 84
    iput v3, p0, Lsb/a;->Ta:I

    .line 85
    .line 86
    invoke-virtual {p0, v3}, Lsb/a;->b1(I)I

    .line 87
    .line 88
    .line 89
    move-result v0

    .line 90
    iput v0, p0, Lsb/a;->q3:I

    .line 91
    .line 92
    iget v3, p0, Lsb/a;->Ta:I

    .line 93
    .line 94
    add-int/2addr v3, v0

    .line 95
    iput v3, p0, Lsb/a;->Ta:I

    .line 96
    .line 97
    iget-object v0, p0, Lsb/a;->fb:[B

    .line 98
    .line 99
    iget v3, p0, Lsb/a;->I4:I

    .line 100
    .line 101
    invoke-virtual {p0, v0, v3}, Lsb/a;->l1([BI)I

    .line 102
    .line 103
    .line 104
    move-result v0

    .line 105
    iput v0, p0, Lsb/a;->Wa:I

    .line 106
    .line 107
    invoke-static {v0, v2}, Ljava/lang/Math;->min(II)I

    .line 108
    .line 109
    .line 110
    move-result v0

    .line 111
    iput v0, p0, Lsb/a;->Sa:I

    .line 112
    .line 113
    goto :goto_1

    .line 114
    :cond_1
    invoke-virtual {p0}, Lpb/c;->X()I

    .line 115
    .line 116
    .line 117
    move-result v0

    .line 118
    const/16 v2, -0x60

    .line 119
    .line 120
    if-eq v0, v2, :cond_2

    .line 121
    .line 122
    const/16 v0, 0x26

    .line 123
    .line 124
    invoke-virtual {p0, v0}, Lpb/c;->h0(I)V

    .line 125
    .line 126
    .line 127
    goto :goto_0

    .line 128
    :cond_2
    const/16 v0, -0x5f

    .line 129
    .line 130
    invoke-virtual {p0, v0}, Lpb/c;->h0(I)V

    .line 131
    .line 132
    .line 133
    :goto_0
    const/16 v0, 0x33

    .line 134
    .line 135
    iput v0, p0, Lsb/a;->R8:I

    .line 136
    .line 137
    iget v2, p0, Lsb/a;->Va:I

    .line 138
    .line 139
    iget v3, p0, Lsb/a;->ba:I

    .line 140
    .line 141
    sub-int/2addr v2, v3

    .line 142
    if-lez v2, :cond_3

    .line 143
    .line 144
    invoke-virtual {p0, v0}, Lsb/a;->b1(I)I

    .line 145
    .line 146
    .line 147
    move-result v0

    .line 148
    iput v0, p0, Lsb/a;->h3:I

    .line 149
    .line 150
    iget v2, p0, Lsb/a;->R8:I

    .line 151
    .line 152
    add-int/2addr v2, v0

    .line 153
    iput v2, p0, Lsb/a;->R8:I

    .line 154
    .line 155
    :cond_3
    iget v0, p0, Lsb/a;->ba:I

    .line 156
    .line 157
    iget v2, p0, Lsb/a;->h6:I

    .line 158
    .line 159
    add-int/2addr v0, v2

    .line 160
    iput v0, p0, Lsb/a;->ba:I

    .line 161
    .line 162
    iget v2, p0, Lsb/a;->eb:I

    .line 163
    .line 164
    iget v3, p0, Lsb/a;->R8:I

    .line 165
    .line 166
    sub-int/2addr v2, v3

    .line 167
    iget v3, p0, Lsb/a;->h3:I

    .line 168
    .line 169
    sub-int/2addr v2, v3

    .line 170
    iget v3, p0, Lsb/a;->Va:I

    .line 171
    .line 172
    sub-int/2addr v3, v0

    .line 173
    invoke-static {v3, v2}, Ljava/lang/Math;->min(II)I

    .line 174
    .line 175
    .line 176
    move-result v0

    .line 177
    iput v0, p0, Lsb/a;->h6:I

    .line 178
    .line 179
    sub-int/2addr v2, v0

    .line 180
    iget v3, p0, Lsb/a;->R8:I

    .line 181
    .line 182
    add-int/2addr v3, v0

    .line 183
    iput v3, p0, Lsb/a;->Ta:I

    .line 184
    .line 185
    invoke-virtual {p0, v3}, Lsb/a;->b1(I)I

    .line 186
    .line 187
    .line 188
    move-result v0

    .line 189
    iput v0, p0, Lsb/a;->q3:I

    .line 190
    .line 191
    iget v3, p0, Lsb/a;->Ta:I

    .line 192
    .line 193
    add-int/2addr v3, v0

    .line 194
    iput v3, p0, Lsb/a;->Ta:I

    .line 195
    .line 196
    iget v3, p0, Lsb/a;->Ua:I

    .line 197
    .line 198
    iget v4, p0, Lsb/a;->Sa:I

    .line 199
    .line 200
    add-int/2addr v3, v4

    .line 201
    iput v3, p0, Lsb/a;->Ua:I

    .line 202
    .line 203
    sub-int/2addr v2, v0

    .line 204
    iget v0, p0, Lsb/a;->Wa:I

    .line 205
    .line 206
    sub-int/2addr v0, v3

    .line 207
    invoke-static {v0, v2}, Ljava/lang/Math;->min(II)I

    .line 208
    .line 209
    .line 210
    move-result v0

    .line 211
    iput v0, p0, Lsb/a;->Sa:I

    .line 212
    .line 213
    :goto_1
    iget v0, p0, Lsb/a;->ba:I

    .line 214
    .line 215
    iget v2, p0, Lsb/a;->h6:I

    .line 216
    .line 217
    add-int/2addr v0, v2

    .line 218
    iget v2, p0, Lsb/a;->Va:I

    .line 219
    .line 220
    if-lt v0, v2, :cond_4

    .line 221
    .line 222
    iget v0, p0, Lsb/a;->Ua:I

    .line 223
    .line 224
    iget v2, p0, Lsb/a;->Sa:I

    .line 225
    .line 226
    add-int/2addr v0, v2

    .line 227
    iget v2, p0, Lsb/a;->Wa:I

    .line 228
    .line 229
    if-lt v0, v2, :cond_4

    .line 230
    .line 231
    iput-boolean v1, p0, Lsb/a;->V3:Z

    .line 232
    .line 233
    :cond_4
    return-object p0
.end method

.method public b1(I)I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lsb/a;->Y0()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    rem-int/2addr p1, v0

    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    return p1

    .line 10
    :cond_0
    invoke-virtual {p0}, Lsb/a;->Y0()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    sub-int/2addr v0, p1

    .line 15
    return v0
.end method

.method public abstract c1([BII)I
.end method

.method public abstract d1([BII)I
.end method

.method public abstract e1([BII)I
.end method

.method public f1()[B
    .locals 2

    .line 1
    iget-object v0, p0, Lsb/a;->fb:[B

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iput-object v1, p0, Lsb/a;->fb:[B

    .line 5
    .line 6
    return-object v0
.end method

.method public g1(ILjava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lsb/a;->reset()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public h1([B)V
    .locals 0

    .line 1
    iput-object p1, p0, Lsb/a;->fb:[B

    .line 2
    .line 3
    return-void
.end method

.method public hasMoreElements()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lsb/a;->V3:Z

    .line 2
    .line 3
    return v0
.end method

.method public final i1(I)V
    .locals 0

    .line 1
    iput p1, p0, Lsb/a;->eb:I

    .line 2
    .line 3
    return-void
.end method

.method public final j1(I)V
    .locals 0

    .line 1
    iput p1, p0, Lsb/a;->Ya:I

    .line 2
    .line 3
    return-void
.end method

.method public final k1(B)V
    .locals 0

    .line 1
    iput-byte p1, p0, Lsb/a;->cb:B

    .line 2
    .line 3
    return-void
.end method

.method public abstract l1([BI)I
.end method

.method public abstract m1([BI)I
.end method

.method public abstract n1([BI)I
.end method

.method public bridge synthetic nextElement()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lsb/a;->a1()Lsb/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public reset()V
    .locals 1

    .line 1
    invoke-super {p0}, Lpb/c;->reset()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lsb/a;->V3:Z

    .line 6
    .line 7
    iput-boolean v0, p0, Lsb/a;->b4:Z

    .line 8
    .line 9
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 4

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
    invoke-super {p0}, Lpb/c;->toString()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    const-string v2, ",totalParameterCount="

    .line 16
    .line 17
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    iget v2, p0, Lsb/a;->Va:I

    .line 21
    .line 22
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    const-string v2, ",totalDataCount="

    .line 26
    .line 27
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    iget v2, p0, Lsb/a;->Wa:I

    .line 31
    .line 32
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    const-string v2, ",maxParameterCount="

    .line 36
    .line 37
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    iget v2, p0, Lsb/a;->Xa:I

    .line 41
    .line 42
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    const-string v2, ",maxDataCount="

    .line 46
    .line 47
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    iget v2, p0, Lsb/a;->Ya:I

    .line 51
    .line 52
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    const-string v2, ",maxSetupCount="

    .line 56
    .line 57
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    iget-byte v2, p0, Lsb/a;->Za:B

    .line 61
    .line 62
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    const-string v2, ",flags=0x"

    .line 66
    .line 67
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    iget v2, p0, Lsb/a;->V2:I

    .line 71
    .line 72
    const/4 v3, 0x2

    .line 73
    invoke-static {v2, v3}, LNb/e;->c(II)Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    const-string v2, ",timeout="

    .line 81
    .line 82
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    iget v2, p0, Lsb/a;->ab:I

    .line 86
    .line 87
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    const-string v2, ",parameterCount="

    .line 91
    .line 92
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    iget v2, p0, Lsb/a;->h6:I

    .line 96
    .line 97
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    const-string v2, ",parameterOffset="

    .line 101
    .line 102
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    iget v2, p0, Lsb/a;->R8:I

    .line 106
    .line 107
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    const-string v2, ",parameterDisplacement="

    .line 111
    .line 112
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 113
    .line 114
    .line 115
    iget v2, p0, Lsb/a;->ba:I

    .line 116
    .line 117
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    const-string v2, ",dataCount="

    .line 121
    .line 122
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 123
    .line 124
    .line 125
    iget v2, p0, Lsb/a;->Sa:I

    .line 126
    .line 127
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 128
    .line 129
    .line 130
    const-string v2, ",dataOffset="

    .line 131
    .line 132
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 133
    .line 134
    .line 135
    iget v2, p0, Lsb/a;->Ta:I

    .line 136
    .line 137
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 138
    .line 139
    .line 140
    const-string v2, ",dataDisplacement="

    .line 141
    .line 142
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 143
    .line 144
    .line 145
    iget v2, p0, Lsb/a;->Ua:I

    .line 146
    .line 147
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 148
    .line 149
    .line 150
    const-string v2, ",setupCount="

    .line 151
    .line 152
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 153
    .line 154
    .line 155
    iget v2, p0, Lsb/a;->bb:I

    .line 156
    .line 157
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 158
    .line 159
    .line 160
    const-string v2, ",pad="

    .line 161
    .line 162
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 163
    .line 164
    .line 165
    iget v2, p0, Lsb/a;->h3:I

    .line 166
    .line 167
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 168
    .line 169
    .line 170
    const-string v2, ",pad1="

    .line 171
    .line 172
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 173
    .line 174
    .line 175
    iget v2, p0, Lsb/a;->q3:I

    .line 176
    .line 177
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 178
    .line 179
    .line 180
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    move-result-object v1

    .line 184
    invoke-direct {v0, v1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    .line 185
    .line 186
    .line 187
    return-object v0
.end method
