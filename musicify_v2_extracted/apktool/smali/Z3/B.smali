.class public final LZ3/B;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:LC3/K;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LC3/K;

    .line 5
    .line 6
    const/16 v1, 0xa

    .line 7
    .line 8
    invoke-direct {v0, v1}, LC3/K;-><init>(I)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, LZ3/B;->a:LC3/K;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final a(LZ3/j;Ln4/g$a;I)Lz3/z;
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    move v2, v0

    .line 4
    :goto_0
    move v3, v0

    .line 5
    :cond_0
    rem-int/lit8 v4, v3, 0xa

    .line 6
    .line 7
    add-int/lit8 v5, v4, 0xa

    .line 8
    .line 9
    const/16 v6, 0xa

    .line 10
    .line 11
    iget-object v7, p0, LZ3/B;->a:LC3/K;

    .line 12
    .line 13
    if-nez v4, :cond_1

    .line 14
    .line 15
    if-eqz v3, :cond_1

    .line 16
    .line 17
    iget-object v8, v7, LC3/K;->a:[B

    .line 18
    .line 19
    const/16 v9, 0x9

    .line 20
    .line 21
    invoke-static {v8, v6, v8, v0, v9}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 22
    .line 23
    .line 24
    :cond_1
    if-nez v3, :cond_2

    .line 25
    .line 26
    move v8, v6

    .line 27
    goto :goto_1

    .line 28
    :cond_2
    const/4 v8, 0x1

    .line 29
    :goto_1
    :try_start_0
    iget-object v9, v7, LC3/K;->a:[B

    .line 30
    .line 31
    sub-int v10, v5, v8

    .line 32
    .line 33
    invoke-virtual {p1, v9, v10, v8, v0}, LZ3/j;->peekFully([BIIZ)Z
    :try_end_0
    .catch Ljava/io/EOFException; {:try_start_0 .. :try_end_0} :catch_0

    .line 34
    .line 35
    .line 36
    invoke-virtual {v7, v4}, LC3/K;->N(I)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v7, v5}, LC3/K;->M(I)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v7}, LC3/K;->a()I

    .line 43
    .line 44
    .line 45
    move-result v4

    .line 46
    const/4 v5, 0x3

    .line 47
    if-lt v4, v5, :cond_7

    .line 48
    .line 49
    invoke-virtual {v7}, LC3/K;->D()I

    .line 50
    .line 51
    .line 52
    move-result v4

    .line 53
    iget v8, v7, LC3/K;->b:I

    .line 54
    .line 55
    sub-int/2addr v8, v5

    .line 56
    iput v8, v7, LC3/K;->b:I

    .line 57
    .line 58
    const v5, 0x494433

    .line 59
    .line 60
    .line 61
    if-ne v4, v5, :cond_4

    .line 62
    .line 63
    const/4 v3, 0x6

    .line 64
    invoke-virtual {v7, v3}, LC3/K;->O(I)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v7}, LC3/K;->z()I

    .line 68
    .line 69
    .line 70
    move-result v3

    .line 71
    add-int/lit8 v4, v3, 0xa

    .line 72
    .line 73
    if-nez v1, :cond_3

    .line 74
    .line 75
    new-array v1, v4, [B

    .line 76
    .line 77
    iget-object v5, v7, LC3/K;->a:[B

    .line 78
    .line 79
    invoke-static {v5, v8, v1, v0, v6}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {p1, v1, v6, v3, v0}, LZ3/j;->peekFully([BIIZ)Z

    .line 83
    .line 84
    .line 85
    new-instance v3, Ln4/g;

    .line 86
    .line 87
    invoke-direct {v3, p2}, Ln4/g;-><init>(Ln4/g$a;)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {v3, v4, v1}, Ln4/g;->h1(I[B)Lz3/z;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    goto :goto_2

    .line 95
    :cond_3
    invoke-virtual {p1, v3, v0}, LZ3/j;->c(IZ)Z

    .line 96
    .line 97
    .line 98
    :goto_2
    add-int/2addr v2, v4

    .line 99
    goto :goto_0

    .line 100
    :cond_4
    invoke-virtual {v7}, LC3/K;->i()I

    .line 101
    .line 102
    .line 103
    move-result v4

    .line 104
    invoke-static {v4}, LZ3/D;->a(I)I

    .line 105
    .line 106
    .line 107
    move-result v4

    .line 108
    const/4 v5, -0x1

    .line 109
    if-eq v4, v5, :cond_5

    .line 110
    .line 111
    goto :goto_3

    .line 112
    :cond_5
    if-nez v3, :cond_6

    .line 113
    .line 114
    const/16 v4, 0x14

    .line 115
    .line 116
    invoke-virtual {v7, v4}, LC3/K;->c(I)V

    .line 117
    .line 118
    .line 119
    :cond_6
    add-int/lit8 v3, v3, 0x1

    .line 120
    .line 121
    if-le v3, p3, :cond_0

    .line 122
    .line 123
    goto :goto_3

    .line 124
    :cond_7
    new-instance p0, Ljava/lang/IndexOutOfBoundsException;

    .line 125
    .line 126
    new-instance p1, Ljava/lang/StringBuilder;

    .line 127
    .line 128
    const-string p2, "position="

    .line 129
    .line 130
    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    iget p2, v7, LC3/K;->b:I

    .line 134
    .line 135
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 136
    .line 137
    .line 138
    const-string p2, ", limit="

    .line 139
    .line 140
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    .line 143
    iget p2, v7, LC3/K;->c:I

    .line 144
    .line 145
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 146
    .line 147
    .line 148
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object p1

    .line 152
    invoke-direct {p0, p1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 153
    .line 154
    .line 155
    throw p0

    .line 156
    :catch_0
    :goto_3
    iput v0, p1, LZ3/j;->f:I

    .line 157
    .line 158
    invoke-virtual {p1, v2, v0}, LZ3/j;->c(IZ)Z

    .line 159
    .line 160
    .line 161
    return-object v1
.end method
