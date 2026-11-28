.class public abstract LXb/M;
.super LXb/Y;
.source "SourceFile"


# static fields
.field public static final sb:I = 0x45

.field public static final tb:I = 0x33

.field public static final ub:I = 0x6


# instance fields
.field public rb:I


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, LXb/Y;-><init>()V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0x45

    .line 5
    .line 6
    iput v0, p0, LXb/Y;->C2:I

    .line 7
    .line 8
    const/16 v0, 0x33

    .line 9
    .line 10
    iput v0, p0, LXb/Y;->I2:I

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public y([BI)I
    .locals 7

    .line 1
    iget-byte v0, p0, LXb/y;->c:B

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/16 v2, -0x5f

    .line 5
    .line 6
    if-eq v0, v2, :cond_0

    .line 7
    .line 8
    add-int/lit8 v0, p2, 0x1

    .line 9
    .line 10
    iget-byte v3, p0, LXb/Y;->R8:B

    .line 11
    .line 12
    aput-byte v3, p1, p2

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    add-int/lit8 v0, p2, 0x1

    .line 16
    .line 17
    aput-byte v1, p1, p2

    .line 18
    .line 19
    :goto_0
    add-int/lit8 v3, v0, 0x1

    .line 20
    .line 21
    aput-byte v1, p1, v0

    .line 22
    .line 23
    add-int/lit8 v4, v0, 0x2

    .line 24
    .line 25
    aput-byte v1, p1, v3

    .line 26
    .line 27
    iget v3, p0, LXb/Y;->I4:I

    .line 28
    .line 29
    int-to-long v5, v3

    .line 30
    invoke-static {v5, v6, p1, v4}, LXb/y;->w(J[BI)V

    .line 31
    .line 32
    .line 33
    add-int/lit8 v3, v0, 0x6

    .line 34
    .line 35
    iget v4, p0, LXb/Y;->R4:I

    .line 36
    .line 37
    int-to-long v4, v4

    .line 38
    invoke-static {v4, v5, p1, v3}, LXb/y;->w(J[BI)V

    .line 39
    .line 40
    .line 41
    add-int/lit8 v3, v0, 0xa

    .line 42
    .line 43
    iget-byte v4, p0, LXb/y;->c:B

    .line 44
    .line 45
    if-eq v4, v2, :cond_1

    .line 46
    .line 47
    iget v4, p0, LXb/Y;->h5:I

    .line 48
    .line 49
    int-to-long v4, v4

    .line 50
    invoke-static {v4, v5, p1, v3}, LXb/y;->w(J[BI)V

    .line 51
    .line 52
    .line 53
    add-int/lit8 v3, v0, 0xe

    .line 54
    .line 55
    iget v4, p0, LXb/Y;->h6:I

    .line 56
    .line 57
    int-to-long v4, v4

    .line 58
    invoke-static {v4, v5, p1, v3}, LXb/y;->w(J[BI)V

    .line 59
    .line 60
    .line 61
    add-int/lit8 v3, v0, 0x12

    .line 62
    .line 63
    :cond_1
    iget v0, p0, LXb/Y;->V2:I

    .line 64
    .line 65
    int-to-long v4, v0

    .line 66
    invoke-static {v4, v5, p1, v3}, LXb/y;->w(J[BI)V

    .line 67
    .line 68
    .line 69
    add-int/lit8 v0, v3, 0x4

    .line 70
    .line 71
    iget v4, p0, LXb/Y;->V2:I

    .line 72
    .line 73
    if-nez v4, :cond_2

    .line 74
    .line 75
    const/4 v4, 0x0

    .line 76
    goto :goto_1

    .line 77
    :cond_2
    iget v4, p0, LXb/Y;->h3:I

    .line 78
    .line 79
    :goto_1
    int-to-long v4, v4

    .line 80
    invoke-static {v4, v5, p1, v0}, LXb/y;->w(J[BI)V

    .line 81
    .line 82
    .line 83
    add-int/lit8 v0, v3, 0x8

    .line 84
    .line 85
    iget-byte v4, p0, LXb/y;->c:B

    .line 86
    .line 87
    if-ne v4, v2, :cond_3

    .line 88
    .line 89
    iget v4, p0, LXb/Y;->q3:I

    .line 90
    .line 91
    int-to-long v4, v4

    .line 92
    invoke-static {v4, v5, p1, v0}, LXb/y;->w(J[BI)V

    .line 93
    .line 94
    .line 95
    add-int/lit8 v0, v3, 0xc

    .line 96
    .line 97
    :cond_3
    iget v3, p0, LXb/Y;->V3:I

    .line 98
    .line 99
    int-to-long v3, v3

    .line 100
    invoke-static {v3, v4, p1, v0}, LXb/y;->w(J[BI)V

    .line 101
    .line 102
    .line 103
    add-int/lit8 v3, v0, 0x4

    .line 104
    .line 105
    iget v4, p0, LXb/Y;->V3:I

    .line 106
    .line 107
    if-nez v4, :cond_4

    .line 108
    .line 109
    const/4 v4, 0x0

    .line 110
    goto :goto_2

    .line 111
    :cond_4
    iget v4, p0, LXb/Y;->b4:I

    .line 112
    .line 113
    :goto_2
    int-to-long v4, v4

    .line 114
    invoke-static {v4, v5, p1, v3}, LXb/y;->w(J[BI)V

    .line 115
    .line 116
    .line 117
    add-int/lit8 v3, v0, 0x8

    .line 118
    .line 119
    iget-byte v4, p0, LXb/y;->c:B

    .line 120
    .line 121
    if-ne v4, v2, :cond_5

    .line 122
    .line 123
    iget v2, p0, LXb/Y;->h4:I

    .line 124
    .line 125
    int-to-long v4, v2

    .line 126
    invoke-static {v4, v5, p1, v3}, LXb/y;->w(J[BI)V

    .line 127
    .line 128
    .line 129
    add-int/lit8 v2, v0, 0xc

    .line 130
    .line 131
    add-int/lit8 v0, v0, 0xd

    .line 132
    .line 133
    aput-byte v1, p1, v2

    .line 134
    .line 135
    goto :goto_3

    .line 136
    :cond_5
    add-int/lit8 v1, v0, 0x9

    .line 137
    .line 138
    iget v2, p0, LXb/Y;->Sa:I

    .line 139
    .line 140
    int-to-byte v2, v2

    .line 141
    aput-byte v2, p1, v3

    .line 142
    .line 143
    iget v2, p0, LXb/M;->rb:I

    .line 144
    .line 145
    int-to-long v2, v2

    .line 146
    invoke-static {v2, v3, p1, v1}, LXb/y;->v(J[BI)V

    .line 147
    .line 148
    .line 149
    add-int/lit8 v0, v0, 0xb

    .line 150
    .line 151
    invoke-virtual {p0, p1, v0}, LXb/Y;->J([BI)I

    .line 152
    .line 153
    .line 154
    move-result p1

    .line 155
    add-int/2addr v0, p1

    .line 156
    :goto_3
    sub-int/2addr v0, p2

    .line 157
    return v0
.end method
