.class public final LX/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lh1/a;


# instance fields
.field public final a:LX/d;

.field public final b:LO/D0;


# direct methods
.method public constructor <init>(LX/d;LO/D0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LX/a;->a:LX/d;

    .line 5
    .line 6
    iput-object p2, p0, LX/a;->b:LO/D0;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final V(IJ)J
    .locals 10

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p1, v0, :cond_5

    .line 3
    .line 4
    iget-object p1, p0, LX/a;->a:LX/d;

    .line 5
    .line 6
    invoke-virtual {p1}, LX/U;->m()F

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    float-to-double v0, v0

    .line 15
    const-wide v2, 0x3eb0c6f7a0b5ed8dL    # 1.0E-6

    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    cmpl-double v0, v0, v2

    .line 21
    .line 22
    if-lez v0, :cond_5

    .line 23
    .line 24
    sget-object v0, LO/D0;->Horizontal:LO/D0;

    .line 25
    .line 26
    iget-object p0, p0, LX/a;->b:LO/D0;

    .line 27
    .line 28
    const-wide v1, 0xffffffffL

    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    const/16 v3, 0x20

    .line 34
    .line 35
    if-ne p0, v0, :cond_0

    .line 36
    .line 37
    shr-long v4, p2, v3

    .line 38
    .line 39
    :goto_0
    long-to-int v4, v4

    .line 40
    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 41
    .line 42
    .line 43
    move-result v4

    .line 44
    goto :goto_1

    .line 45
    :cond_0
    and-long v4, p2, v1

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :goto_1
    invoke-static {v4}, Ljava/lang/Math;->abs(F)F

    .line 49
    .line 50
    .line 51
    move-result v4

    .line 52
    const/4 v5, 0x0

    .line 53
    cmpl-float v4, v4, v5

    .line 54
    .line 55
    if-lez v4, :cond_5

    .line 56
    .line 57
    invoke-virtual {p1}, LX/U;->m()F

    .line 58
    .line 59
    .line 60
    move-result v4

    .line 61
    invoke-virtual {p1}, LX/U;->p()I

    .line 62
    .line 63
    .line 64
    move-result v6

    .line 65
    int-to-float v6, v6

    .line 66
    mul-float/2addr v4, v6

    .line 67
    invoke-virtual {p1}, LX/U;->n()LX/B;

    .line 68
    .line 69
    .line 70
    move-result-object v6

    .line 71
    invoke-interface {v6}, LX/B;->h()I

    .line 72
    .line 73
    .line 74
    move-result v6

    .line 75
    invoke-virtual {p1}, LX/U;->n()LX/B;

    .line 76
    .line 77
    .line 78
    move-result-object v7

    .line 79
    invoke-interface {v7}, LX/B;->k()I

    .line 80
    .line 81
    .line 82
    move-result v7

    .line 83
    add-int/2addr v7, v6

    .line 84
    int-to-float v6, v7

    .line 85
    invoke-virtual {p1}, LX/U;->m()F

    .line 86
    .line 87
    .line 88
    move-result v7

    .line 89
    invoke-static {v7}, Ljava/lang/Math;->signum(F)F

    .line 90
    .line 91
    .line 92
    move-result v7

    .line 93
    neg-float v7, v7

    .line 94
    mul-float/2addr v6, v7

    .line 95
    add-float/2addr v6, v4

    .line 96
    invoke-virtual {p1}, LX/U;->m()F

    .line 97
    .line 98
    .line 99
    move-result v7

    .line 100
    cmpl-float v5, v7, v5

    .line 101
    .line 102
    if-lez v5, :cond_1

    .line 103
    .line 104
    move v9, v6

    .line 105
    move v6, v4

    .line 106
    move v4, v9

    .line 107
    :cond_1
    if-ne p0, v0, :cond_2

    .line 108
    .line 109
    shr-long v7, p2, v3

    .line 110
    .line 111
    :goto_2
    long-to-int v5, v7

    .line 112
    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 113
    .line 114
    .line 115
    move-result v5

    .line 116
    goto :goto_3

    .line 117
    :cond_2
    and-long v7, p2, v1

    .line 118
    .line 119
    goto :goto_2

    .line 120
    :goto_3
    invoke-static {v5, v4, v6}, Lui/j;->g(FFF)F

    .line 121
    .line 122
    .line 123
    move-result v4

    .line 124
    neg-float v4, v4

    .line 125
    iget-object p1, p1, LX/U;->k:LO/D;

    .line 126
    .line 127
    invoke-virtual {p1, v4}, LO/D;->e(F)F

    .line 128
    .line 129
    .line 130
    move-result p1

    .line 131
    neg-float p1, p1

    .line 132
    if-ne p0, v0, :cond_3

    .line 133
    .line 134
    move v0, p1

    .line 135
    goto :goto_4

    .line 136
    :cond_3
    shr-long v4, p2, v3

    .line 137
    .line 138
    long-to-int v0, v4

    .line 139
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 140
    .line 141
    .line 142
    move-result v0

    .line 143
    :goto_4
    sget-object v4, LO/D0;->Vertical:LO/D0;

    .line 144
    .line 145
    if-ne p0, v4, :cond_4

    .line 146
    .line 147
    goto :goto_5

    .line 148
    :cond_4
    and-long p0, p2, v1

    .line 149
    .line 150
    long-to-int p0, p0

    .line 151
    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 152
    .line 153
    .line 154
    move-result p1

    .line 155
    :goto_5
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 156
    .line 157
    .line 158
    move-result p0

    .line 159
    int-to-long p2, p0

    .line 160
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 161
    .line 162
    .line 163
    move-result p0

    .line 164
    int-to-long p0, p0

    .line 165
    shl-long/2addr p2, v3

    .line 166
    and-long/2addr p0, v1

    .line 167
    or-long/2addr p0, p2

    .line 168
    return-wide p0

    .line 169
    :cond_5
    const-wide/16 p0, 0x0

    .line 170
    .line 171
    return-wide p0
.end method

.method public final w0(IJJ)J
    .locals 0

    .line 1
    const/4 p2, 0x2

    .line 2
    if-ne p1, p2, :cond_2

    .line 3
    .line 4
    iget-object p0, p0, LX/a;->b:LO/D0;

    .line 5
    .line 6
    sget-object p1, LO/D0;->Horizontal:LO/D0;

    .line 7
    .line 8
    if-ne p0, p1, :cond_0

    .line 9
    .line 10
    const/16 p0, 0x20

    .line 11
    .line 12
    shr-long p0, p4, p0

    .line 13
    .line 14
    :goto_0
    long-to-int p0, p0

    .line 15
    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    goto :goto_1

    .line 20
    :cond_0
    const-wide p0, 0xffffffffL

    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    and-long/2addr p0, p4

    .line 26
    goto :goto_0

    .line 27
    :goto_1
    const/4 p1, 0x0

    .line 28
    cmpg-float p0, p0, p1

    .line 29
    .line 30
    if-nez p0, :cond_1

    .line 31
    .line 32
    goto :goto_2

    .line 33
    :cond_1
    new-instance p0, Ljava/util/concurrent/CancellationException;

    .line 34
    .line 35
    const-string p1, "Scroll cancelled"

    .line 36
    .line 37
    invoke-direct {p0, p1}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    throw p0

    .line 41
    :cond_2
    :goto_2
    const-wide/16 p0, 0x0

    .line 42
    .line 43
    return-wide p0
.end method

.method public final z(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJ",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LO1/s;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    sget-object p1, LO/D0;->Vertical:LO/D0;

    .line 2
    .line 3
    iget-object p0, p0, LX/a;->b:LO/D0;

    .line 4
    .line 5
    const/4 p2, 0x0

    .line 6
    if-ne p0, p1, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x2

    .line 9
    invoke-static {p2, p2, p0, p3, p4}, LO1/s;->a(FFIJ)J

    .line 10
    .line 11
    .line 12
    move-result-wide p0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 p0, 0x1

    .line 15
    invoke-static {p2, p2, p0, p3, p4}, LO1/s;->a(FFIJ)J

    .line 16
    .line 17
    .line 18
    move-result-wide p0

    .line 19
    :goto_0
    new-instance p2, LO1/s;

    .line 20
    .line 21
    invoke-direct {p2, p0, p1}, LO1/s;-><init>(J)V

    .line 22
    .line 23
    .line 24
    return-object p2
.end method
