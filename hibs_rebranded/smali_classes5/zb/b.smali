.class public Lzb/b;
.super Lvb/d;
.source "SourceFile"


# instance fields
.field public C2:Ldb/k;

.field public I2:Ldb/k;

.field public V2:I

.field public final p2:[B

.field public q2:I

.field public x2:[B

.field public y2:I


# direct methods
.method public constructor <init>(Ldb/i;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lvb/d;-><init>(Ldb/i;)V

    const/4 p1, 0x0

    .line 2
    iput-object p1, p0, Lzb/b;->p2:[B

    return-void
.end method

.method public constructor <init>(Ldb/i;[B)V
    .locals 0

    .line 3
    invoke-direct {p0, p1}, Lvb/d;-><init>(Ldb/i;)V

    .line 4
    iput-object p2, p0, Lzb/b;->p2:[B

    return-void
.end method

.method public constructor <init>(Ldb/i;[BI)V
    .locals 0

    .line 5
    invoke-direct {p0, p1}, Lvb/d;-><init>(Ldb/i;)V

    .line 6
    iput-object p2, p0, Lzb/b;->p2:[B

    .line 7
    iput p3, p0, Lzb/b;->q2:I

    return-void
.end method


# virtual methods
.method public J0()Z
    .locals 3

    .line 1
    invoke-virtual {p0}, Lvb/b;->G0()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const v1, -0x3ffffff3    # -2.000003f

    .line 6
    .line 7
    .line 8
    if-eq v0, v1, :cond_2

    .line 9
    .line 10
    if-ne v0, v1, :cond_0

    .line 11
    .line 12
    iget v1, p0, Lzb/b;->q2:I

    .line 13
    .line 14
    const v2, 0x1440f2    # 1.860008E-39f

    .line 15
    .line 16
    .line 17
    if-eq v1, v2, :cond_2

    .line 18
    .line 19
    const v2, 0x1480f2

    .line 20
    .line 21
    .line 22
    if-eq v1, v2, :cond_2

    .line 23
    .line 24
    :cond_0
    const v1, -0x7ffffffb

    .line 25
    .line 26
    .line 27
    if-ne v0, v1, :cond_1

    .line 28
    .line 29
    iget v0, p0, Lzb/b;->q2:I

    .line 30
    .line 31
    const v1, 0x11c017

    .line 32
    .line 33
    .line 34
    if-eq v0, v1, :cond_2

    .line 35
    .line 36
    const v1, 0x11400c

    .line 37
    .line 38
    .line 39
    if-eq v0, v1, :cond_2

    .line 40
    .line 41
    const v1, 0x60194

    .line 42
    .line 43
    .line 44
    if-eq v0, v1, :cond_2

    .line 45
    .line 46
    :cond_1
    invoke-super {p0}, Lvb/b;->J0()Z

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    if-eqz v0, :cond_2

    .line 51
    .line 52
    const/4 v0, 0x1

    .line 53
    goto :goto_0

    .line 54
    :cond_2
    const/4 v0, 0x0

    .line 55
    :goto_0
    return v0
.end method

.method public M0([BI)I
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Llb/h;
        }
    .end annotation

    .line 1
    invoke-static {p1, p2}, LFb/a;->a([BI)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/16 v1, 0x9

    .line 6
    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    invoke-super {p0, p1, p2}, Lvb/b;->N0([BI)I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    return p1

    .line 14
    :cond_0
    const/16 v1, 0x31

    .line 15
    .line 16
    if-ne v0, v1, :cond_6

    .line 17
    .line 18
    add-int/lit8 v0, p2, 0x4

    .line 19
    .line 20
    invoke-static {p1, v0}, LFb/a;->b([BI)I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    iput v0, p0, Lzb/b;->q2:I

    .line 25
    .line 26
    add-int/lit8 v0, p2, 0x8

    .line 27
    .line 28
    const/16 v1, 0x10

    .line 29
    .line 30
    new-array v2, v1, [B

    .line 31
    .line 32
    iput-object v2, p0, Lzb/b;->x2:[B

    .line 33
    .line 34
    const/4 v3, 0x0

    .line 35
    invoke-static {p1, v0, v2, v3, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 36
    .line 37
    .line 38
    add-int/lit8 v0, p2, 0x18

    .line 39
    .line 40
    invoke-static {p1, v0}, LFb/a;->b([BI)I

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    invoke-virtual {p0}, Lvb/b;->A0()I

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    add-int/2addr v0, v1

    .line 49
    add-int/lit8 v1, p2, 0x1c

    .line 50
    .line 51
    invoke-static {p1, v1}, LFb/a;->b([BI)I

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    add-int/lit8 v2, p2, 0x20

    .line 56
    .line 57
    invoke-static {p1, v2}, LFb/a;->b([BI)I

    .line 58
    .line 59
    .line 60
    move-result v2

    .line 61
    invoke-virtual {p0}, Lvb/b;->A0()I

    .line 62
    .line 63
    .line 64
    move-result v4

    .line 65
    add-int/2addr v2, v4

    .line 66
    add-int/lit8 v4, p2, 0x24

    .line 67
    .line 68
    invoke-static {p1, v4}, LFb/a;->b([BI)I

    .line 69
    .line 70
    .line 71
    move-result v4

    .line 72
    add-int/lit8 v5, p2, 0x28

    .line 73
    .line 74
    invoke-static {p1, v5}, LFb/a;->b([BI)I

    .line 75
    .line 76
    .line 77
    move-result v5

    .line 78
    iput v5, p0, Lzb/b;->y2:I

    .line 79
    .line 80
    add-int/lit8 v5, p2, 0x30

    .line 81
    .line 82
    invoke-virtual {p0}, Lzb/b;->b1()Ldb/k;

    .line 83
    .line 84
    .line 85
    move-result-object v6

    .line 86
    iput-object v6, p0, Lzb/b;->I2:Ldb/k;

    .line 87
    .line 88
    iget-object v6, p0, Lzb/b;->p2:[B

    .line 89
    .line 90
    if-nez v6, :cond_1

    .line 91
    .line 92
    invoke-virtual {p0}, Lzb/b;->c1()Ldb/k;

    .line 93
    .line 94
    .line 95
    move-result-object v6

    .line 96
    goto :goto_0

    .line 97
    :cond_1
    const/4 v6, 0x0

    .line 98
    :goto_0
    iput-object v6, p0, Lzb/b;->C2:Ldb/k;

    .line 99
    .line 100
    iget-object v6, p0, Lzb/b;->I2:Ldb/k;

    .line 101
    .line 102
    if-eqz v6, :cond_2

    .line 103
    .line 104
    invoke-interface {v6, p1, v0, v1}, Ldb/k;->g([BII)I

    .line 105
    .line 106
    .line 107
    :cond_2
    add-int/2addr v0, v1

    .line 108
    invoke-static {v0, v5}, Ljava/lang/Math;->max(II)I

    .line 109
    .line 110
    .line 111
    move-result v0

    .line 112
    iget-object v1, p0, Lzb/b;->p2:[B

    .line 113
    .line 114
    if-eqz v1, :cond_4

    .line 115
    .line 116
    array-length v5, v1

    .line 117
    if-gt v4, v5, :cond_3

    .line 118
    .line 119
    invoke-static {p1, v2, v1, v3, v4}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 120
    .line 121
    .line 122
    goto :goto_1

    .line 123
    :cond_3
    new-instance p1, Llb/h;

    .line 124
    .line 125
    const-string p2, "Output length exceeds buffer size"

    .line 126
    .line 127
    invoke-direct {p1, p2}, Llb/h;-><init>(Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    throw p1

    .line 131
    :cond_4
    iget-object v1, p0, Lzb/b;->C2:Ldb/k;

    .line 132
    .line 133
    if-eqz v1, :cond_5

    .line 134
    .line 135
    invoke-interface {v1, p1, v2, v4}, Ldb/k;->g([BII)I

    .line 136
    .line 137
    .line 138
    :cond_5
    :goto_1
    iput v4, p0, Lzb/b;->V2:I

    .line 139
    .line 140
    add-int/2addr v2, v4

    .line 141
    invoke-static {v2, v0}, Ljava/lang/Math;->max(II)I

    .line 142
    .line 143
    .line 144
    move-result p1

    .line 145
    sub-int/2addr p1, p2

    .line 146
    return p1

    .line 147
    :cond_6
    new-instance p1, Llb/h;

    .line 148
    .line 149
    const-string p2, "Expected structureSize = 49"

    .line 150
    .line 151
    invoke-direct {p1, p2}, Llb/h;-><init>(Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    throw p1
.end method

.method public W0([BI)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public b1()Ldb/k;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public c1()Ldb/k;
    .locals 1

    .line 1
    iget v0, p0, Lzb/b;->q2:I

    .line 2
    .line 3
    sparse-switch v0, :sswitch_data_0

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    return-object v0

    .line 8
    :sswitch_0
    new-instance v0, Lzb/c;

    .line 9
    .line 10
    invoke-direct {v0}, Lzb/c;-><init>()V

    .line 11
    .line 12
    .line 13
    return-object v0

    .line 14
    :sswitch_1
    new-instance v0, Lzb/i;

    .line 15
    .line 16
    invoke-direct {v0}, Lzb/i;-><init>()V

    .line 17
    .line 18
    .line 19
    return-object v0

    .line 20
    :sswitch_2
    new-instance v0, Lzb/g;

    .line 21
    .line 22
    invoke-direct {v0}, Lzb/g;-><init>()V

    .line 23
    .line 24
    .line 25
    return-object v0

    .line 26
    :sswitch_3
    new-instance v0, Lzb/f;

    .line 27
    .line 28
    invoke-direct {v0}, Lzb/f;-><init>()V

    .line 29
    .line 30
    .line 31
    return-object v0

    .line 32
    :sswitch_4
    new-instance v0, Lmb/d;

    .line 33
    .line 34
    invoke-direct {v0}, Lmb/d;-><init>()V

    .line 35
    .line 36
    .line 37
    return-object v0

    .line 38
    nop

    .line 39
    :sswitch_data_0
    .sparse-switch
        0x60194 -> :sswitch_4
        0x11400c -> :sswitch_3
        0x140078 -> :sswitch_2
        0x140204 -> :sswitch_1
        0x1440f2 -> :sswitch_0
        0x1480f2 -> :sswitch_0
    .end sparse-switch
.end method

.method public d1()I
    .locals 1

    .line 1
    iget v0, p0, Lzb/b;->q2:I

    .line 2
    .line 3
    return v0
.end method

.method public e1()[B
    .locals 1

    .line 1
    iget-object v0, p0, Lzb/b;->x2:[B

    .line 2
    .line 3
    return-object v0
.end method

.method public f1()Ldb/k;
    .locals 1

    .line 1
    iget-object v0, p0, Lzb/b;->I2:Ldb/k;

    .line 2
    .line 3
    return-object v0
.end method

.method public g1()I
    .locals 1

    .line 1
    iget v0, p0, Lzb/b;->y2:I

    .line 2
    .line 3
    return v0
.end method

.method public h1()Ldb/k;
    .locals 1

    .line 1
    iget-object v0, p0, Lzb/b;->C2:Ldb/k;

    .line 2
    .line 3
    return-object v0
.end method

.method public i1(Ljava/lang/Class;)Ldb/k;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Ldb/k;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;)TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lzb/b;->h1()Ldb/k;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {p1, v1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    return-object v0

    .line 18
    :cond_0
    new-instance p1, LLb/O;

    .line 19
    .line 20
    new-instance v1, Ljava/lang/StringBuilder;

    .line 21
    .line 22
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 23
    .line 24
    .line 25
    const-string v2, "Incompatible response data "

    .line 26
    .line 27
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-direct {p1, v0}, LLb/O;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    throw p1

    .line 45
    :cond_1
    new-instance p1, LLb/O;

    .line 46
    .line 47
    const-string v0, "Failed to decode output data"

    .line 48
    .line 49
    invoke-direct {p1, v0}, LLb/O;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    throw p1
.end method

.method public j1()I
    .locals 1

    .line 1
    iget v0, p0, Lzb/b;->V2:I

    .line 2
    .line 3
    return v0
.end method
