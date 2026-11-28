.class public final LG4/G$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LZ3/e$f;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LG4/G;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public final a:LC3/U;

.field public final b:LC3/K;

.field public final c:I


# direct methods
.method public constructor <init>(ILC3/U;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LG4/G$a;->c:I

    .line 5
    .line 6
    iput-object p2, p0, LG4/G$a;->a:LC3/U;

    .line 7
    .line 8
    new-instance p1, LC3/K;

    .line 9
    .line 10
    invoke-direct {p1}, LC3/K;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object p1, p0, LG4/G$a;->b:LC3/K;

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final a(LZ3/j;J)LZ3/e$e;
    .locals 18
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-wide v4, v1, LZ3/j;->d:J

    .line 6
    .line 7
    const v2, 0x1b8a0

    .line 8
    .line 9
    .line 10
    int-to-long v2, v2

    .line 11
    iget-wide v6, v1, LZ3/j;->c:J

    .line 12
    .line 13
    sub-long/2addr v6, v4

    .line 14
    invoke-static {v2, v3, v6, v7}, Ljava/lang/Math;->min(JJ)J

    .line 15
    .line 16
    .line 17
    move-result-wide v2

    .line 18
    long-to-int v2, v2

    .line 19
    iget-object v3, v0, LG4/G$a;->b:LC3/K;

    .line 20
    .line 21
    invoke-virtual {v3, v2}, LC3/K;->K(I)V

    .line 22
    .line 23
    .line 24
    iget-object v6, v3, LC3/K;->a:[B

    .line 25
    .line 26
    const/4 v7, 0x0

    .line 27
    invoke-virtual {v1, v6, v7, v2, v7}, LZ3/j;->peekFully([BIIZ)Z

    .line 28
    .line 29
    .line 30
    iget v1, v3, LC3/K;->c:I

    .line 31
    .line 32
    const-wide/16 v6, -0x1

    .line 33
    .line 34
    move-wide v10, v6

    .line 35
    const-wide v14, -0x7fffffffffffffffL    # -4.9E-324

    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    :goto_0
    invoke-virtual {v3}, LC3/K;->a()I

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    const/16 v12, 0xbc

    .line 45
    .line 46
    if-lt v2, v12, :cond_7

    .line 47
    .line 48
    iget-object v2, v3, LC3/K;->a:[B

    .line 49
    .line 50
    iget v12, v3, LC3/K;->b:I

    .line 51
    .line 52
    :goto_1
    if-ge v12, v1, :cond_0

    .line 53
    .line 54
    aget-byte v13, v2, v12

    .line 55
    .line 56
    const-wide v16, -0x7fffffffffffffffL    # -4.9E-324

    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    const/16 v8, 0x47

    .line 62
    .line 63
    if-eq v13, v8, :cond_1

    .line 64
    .line 65
    add-int/lit8 v12, v12, 0x1

    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_0
    const-wide v16, -0x7fffffffffffffffL    # -4.9E-324

    .line 69
    .line 70
    .line 71
    .line 72
    .line 73
    :cond_1
    add-int/lit16 v2, v12, 0xbc

    .line 74
    .line 75
    if-le v2, v1, :cond_2

    .line 76
    .line 77
    goto :goto_2

    .line 78
    :cond_2
    iget v6, v0, LG4/G$a;->c:I

    .line 79
    .line 80
    invoke-static {v3, v12, v6}, LG4/L;->e(LC3/K;II)J

    .line 81
    .line 82
    .line 83
    move-result-wide v6

    .line 84
    cmp-long v8, v6, v16

    .line 85
    .line 86
    if-eqz v8, :cond_6

    .line 87
    .line 88
    iget-object v8, v0, LG4/G$a;->a:LC3/U;

    .line 89
    .line 90
    invoke-virtual {v8, v6, v7}, LC3/U;->b(J)J

    .line 91
    .line 92
    .line 93
    move-result-wide v6

    .line 94
    cmp-long v8, v6, p2

    .line 95
    .line 96
    if-lez v8, :cond_4

    .line 97
    .line 98
    cmp-long v0, v14, v16

    .line 99
    .line 100
    if-nez v0, :cond_3

    .line 101
    .line 102
    new-instance v0, LZ3/e$e;

    .line 103
    .line 104
    const/4 v1, -0x1

    .line 105
    move-wide v2, v6

    .line 106
    invoke-direct/range {v0 .. v5}, LZ3/e$e;-><init>(IJJ)V

    .line 107
    .line 108
    .line 109
    return-object v0

    .line 110
    :cond_3
    add-long v16, v4, v10

    .line 111
    .line 112
    new-instance v12, LZ3/e$e;

    .line 113
    .line 114
    const/4 v13, 0x0

    .line 115
    const-wide v14, -0x7fffffffffffffffL    # -4.9E-324

    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    invoke-direct/range {v12 .. v17}, LZ3/e$e;-><init>(IJJ)V

    .line 121
    .line 122
    .line 123
    return-object v12

    .line 124
    :cond_4
    move-wide v14, v6

    .line 125
    const-wide/32 v6, 0x186a0

    .line 126
    .line 127
    .line 128
    add-long/2addr v6, v14

    .line 129
    cmp-long v6, v6, p2

    .line 130
    .line 131
    if-lez v6, :cond_5

    .line 132
    .line 133
    int-to-long v0, v12

    .line 134
    add-long v10, v4, v0

    .line 135
    .line 136
    new-instance v6, LZ3/e$e;

    .line 137
    .line 138
    const/4 v7, 0x0

    .line 139
    const-wide v8, -0x7fffffffffffffffL    # -4.9E-324

    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    invoke-direct/range {v6 .. v11}, LZ3/e$e;-><init>(IJJ)V

    .line 145
    .line 146
    .line 147
    return-object v6

    .line 148
    :cond_5
    int-to-long v6, v12

    .line 149
    move-wide v10, v6

    .line 150
    :cond_6
    invoke-virtual {v3, v2}, LC3/K;->N(I)V

    .line 151
    .line 152
    .line 153
    int-to-long v6, v2

    .line 154
    goto :goto_0

    .line 155
    :cond_7
    const-wide v16, -0x7fffffffffffffffL    # -4.9E-324

    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    :goto_2
    cmp-long v0, v14, v16

    .line 161
    .line 162
    if-eqz v0, :cond_8

    .line 163
    .line 164
    add-long v16, v4, v6

    .line 165
    .line 166
    new-instance v12, LZ3/e$e;

    .line 167
    .line 168
    const/4 v13, -0x2

    .line 169
    invoke-direct/range {v12 .. v17}, LZ3/e$e;-><init>(IJJ)V

    .line 170
    .line 171
    .line 172
    return-object v12

    .line 173
    :cond_8
    sget-object v0, LZ3/e$e;->d:LZ3/e$e;

    .line 174
    .line 175
    return-object v0
.end method

.method public final onSeekFinished()V
    .locals 2

    .line 1
    sget-object v0, LC3/d0;->f:[B

    .line 2
    .line 3
    iget-object p0, p0, LG4/G$a;->b:LC3/K;

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    array-length v1, v0

    .line 9
    invoke-virtual {p0, v0, v1}, LC3/K;->L([BI)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
