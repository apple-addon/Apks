.class public abstract Ltb/g;
.super Lsb/a;
.source "SourceFile"


# static fields
.field public static final Bb:I = 0x47

.field public static final Cb:I = 0x33

.field public static final Db:I = 0x6

.field public static final Eb:I = 0x4


# instance fields
.field public final Ab:I


# direct methods
.method public constructor <init>(Ldb/i;I)V
    .locals 2

    .line 1
    const/16 v0, -0x60

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {p0, p1, v0, v1}, Lsb/a;-><init>(Ldb/i;BB)V

    .line 5
    .line 6
    .line 7
    iput p2, p0, Ltb/g;->Ab:I

    .line 8
    .line 9
    const/16 p1, 0x47

    .line 10
    .line 11
    iput p1, p0, Lsb/a;->R4:I

    .line 12
    .line 13
    const/16 p1, 0x33

    .line 14
    .line 15
    iput p1, p0, Lsb/a;->h5:I

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public V0([BI)I
    .locals 7

    .line 1
    invoke-virtual {p0}, Lpb/c;->X()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/16 v2, -0x5f

    .line 7
    .line 8
    if-eq v0, v2, :cond_0

    .line 9
    .line 10
    add-int/lit8 v0, p2, 0x1

    .line 11
    .line 12
    iget-byte v3, p0, Lsb/a;->Za:B

    .line 13
    .line 14
    aput-byte v3, p1, p2

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    add-int/lit8 v0, p2, 0x1

    .line 18
    .line 19
    aput-byte v1, p1, p2

    .line 20
    .line 21
    :goto_0
    add-int/lit8 v3, v0, 0x1

    .line 22
    .line 23
    aput-byte v1, p1, v0

    .line 24
    .line 25
    add-int/lit8 v4, v0, 0x2

    .line 26
    .line 27
    aput-byte v1, p1, v3

    .line 28
    .line 29
    iget v3, p0, Lsb/a;->Va:I

    .line 30
    .line 31
    int-to-long v5, v3

    .line 32
    invoke-static {v5, v6, p1, v4}, LFb/a;->g(J[BI)V

    .line 33
    .line 34
    .line 35
    add-int/lit8 v3, v0, 0x6

    .line 36
    .line 37
    iget v4, p0, Lsb/a;->Wa:I

    .line 38
    .line 39
    int-to-long v4, v4

    .line 40
    invoke-static {v4, v5, p1, v3}, LFb/a;->g(J[BI)V

    .line 41
    .line 42
    .line 43
    add-int/lit8 v3, v0, 0xa

    .line 44
    .line 45
    invoke-virtual {p0}, Lpb/c;->X()I

    .line 46
    .line 47
    .line 48
    move-result v4

    .line 49
    if-eq v4, v2, :cond_1

    .line 50
    .line 51
    iget v4, p0, Lsb/a;->Xa:I

    .line 52
    .line 53
    int-to-long v4, v4

    .line 54
    invoke-static {v4, v5, p1, v3}, LFb/a;->g(J[BI)V

    .line 55
    .line 56
    .line 57
    add-int/lit8 v3, v0, 0xe

    .line 58
    .line 59
    iget v4, p0, Lsb/a;->Ya:I

    .line 60
    .line 61
    int-to-long v4, v4

    .line 62
    invoke-static {v4, v5, p1, v3}, LFb/a;->g(J[BI)V

    .line 63
    .line 64
    .line 65
    add-int/lit8 v3, v0, 0x12

    .line 66
    .line 67
    :cond_1
    iget v0, p0, Lsb/a;->h6:I

    .line 68
    .line 69
    int-to-long v4, v0

    .line 70
    invoke-static {v4, v5, p1, v3}, LFb/a;->g(J[BI)V

    .line 71
    .line 72
    .line 73
    add-int/lit8 v0, v3, 0x4

    .line 74
    .line 75
    iget v4, p0, Lsb/a;->h6:I

    .line 76
    .line 77
    if-nez v4, :cond_2

    .line 78
    .line 79
    const/4 v4, 0x0

    .line 80
    goto :goto_1

    .line 81
    :cond_2
    iget v4, p0, Lsb/a;->R8:I

    .line 82
    .line 83
    :goto_1
    int-to-long v4, v4

    .line 84
    invoke-static {v4, v5, p1, v0}, LFb/a;->g(J[BI)V

    .line 85
    .line 86
    .line 87
    add-int/lit8 v0, v3, 0x8

    .line 88
    .line 89
    invoke-virtual {p0}, Lpb/c;->X()I

    .line 90
    .line 91
    .line 92
    move-result v4

    .line 93
    if-ne v4, v2, :cond_3

    .line 94
    .line 95
    iget v4, p0, Lsb/a;->ba:I

    .line 96
    .line 97
    int-to-long v4, v4

    .line 98
    invoke-static {v4, v5, p1, v0}, LFb/a;->g(J[BI)V

    .line 99
    .line 100
    .line 101
    add-int/lit8 v0, v3, 0xc

    .line 102
    .line 103
    :cond_3
    iget v3, p0, Lsb/a;->Sa:I

    .line 104
    .line 105
    int-to-long v3, v3

    .line 106
    invoke-static {v3, v4, p1, v0}, LFb/a;->g(J[BI)V

    .line 107
    .line 108
    .line 109
    add-int/lit8 v3, v0, 0x4

    .line 110
    .line 111
    iget v4, p0, Lsb/a;->Sa:I

    .line 112
    .line 113
    if-nez v4, :cond_4

    .line 114
    .line 115
    const/4 v4, 0x0

    .line 116
    goto :goto_2

    .line 117
    :cond_4
    iget v4, p0, Lsb/a;->Ta:I

    .line 118
    .line 119
    :goto_2
    int-to-long v4, v4

    .line 120
    invoke-static {v4, v5, p1, v3}, LFb/a;->g(J[BI)V

    .line 121
    .line 122
    .line 123
    add-int/lit8 v3, v0, 0x8

    .line 124
    .line 125
    invoke-virtual {p0}, Lpb/c;->X()I

    .line 126
    .line 127
    .line 128
    move-result v4

    .line 129
    if-ne v4, v2, :cond_5

    .line 130
    .line 131
    iget v2, p0, Lsb/a;->Ua:I

    .line 132
    .line 133
    int-to-long v4, v2

    .line 134
    invoke-static {v4, v5, p1, v3}, LFb/a;->g(J[BI)V

    .line 135
    .line 136
    .line 137
    add-int/lit8 v2, v0, 0xc

    .line 138
    .line 139
    add-int/lit8 v0, v0, 0xd

    .line 140
    .line 141
    aput-byte v1, p1, v2

    .line 142
    .line 143
    goto :goto_3

    .line 144
    :cond_5
    add-int/lit8 v1, v0, 0x9

    .line 145
    .line 146
    iget v2, p0, Lsb/a;->bb:I

    .line 147
    .line 148
    int-to-byte v2, v2

    .line 149
    aput-byte v2, p1, v3

    .line 150
    .line 151
    iget v2, p0, Ltb/g;->Ab:I

    .line 152
    .line 153
    int-to-long v2, v2

    .line 154
    invoke-static {v2, v3, p1, v1}, LFb/a;->f(J[BI)V

    .line 155
    .line 156
    .line 157
    add-int/lit8 v0, v0, 0xb

    .line 158
    .line 159
    invoke-virtual {p0, p1, v0}, Lsb/a;->n1([BI)I

    .line 160
    .line 161
    .line 162
    move-result p1

    .line 163
    add-int/2addr v0, p1

    .line 164
    :goto_3
    sub-int/2addr v0, p2

    .line 165
    return v0
.end method

.method public l0()Llb/c;
    .locals 4

    .line 1
    new-instance v0, Ltb/f;

    .line 2
    .line 3
    invoke-virtual {p0}, Lpb/c;->p0()Ldb/i;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {p0}, Lpb/c;->b()J

    .line 8
    .line 9
    .line 10
    move-result-wide v2

    .line 11
    long-to-int v3, v2

    .line 12
    invoke-direct {v0, v1, v3}, Ltb/f;-><init>(Ldb/i;I)V

    .line 13
    .line 14
    .line 15
    return-object v0
.end method
