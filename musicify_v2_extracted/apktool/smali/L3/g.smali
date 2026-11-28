.class public final LL3/g;
.super LS3/d;
.source "MusicApp"


# static fields
.field public static final M:Ljava/util/concurrent/atomic/AtomicInteger;


# instance fields
.field public final A:Z

.field public final B:Z

.field public C:LL3/h;

.field public D:LL3/m;

.field public E:I

.field public F:Z

.field public volatile G:Z

.field public H:Z

.field public I:LUf/l0;

.field public J:Z

.field public K:J

.field public L:Z

.field public final k:I

.field public final l:I

.field public final m:Landroid/net/Uri;

.field public final n:Z

.field public final o:I

.field public final p:LF3/f;

.field public final q:LF3/n;

.field public final r:LL3/h;

.field public final s:Z

.field public final t:Z

.field public final u:LC3/U;

.field public final v:LL3/d;

.field public final w:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lz3/r;",
            ">;"
        }
    .end annotation
.end field

.field public final x:Lz3/p;

.field public final y:Ln4/g;

.field public final z:LC3/K;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LL3/g;->M:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(LL3/d;LF3/f;LF3/n;Lz3/r;ZLF3/f;LF3/n;ZLandroid/net/Uri;Ljava/util/List;ILjava/lang/Object;JJJIZIZZLC3/U;Lz3/p;LL3/h;Ln4/g;LC3/K;ZZLJ3/R0;)V
    .locals 13

    move-object/from16 v0, p7

    move-object v1, p0

    move-object v2, p2

    move-object/from16 v3, p3

    move-object/from16 v4, p4

    move/from16 v5, p11

    move-object/from16 v6, p12

    move-wide/from16 v7, p13

    move-wide/from16 v9, p15

    move-wide/from16 v11, p17

    .line 1
    invoke-direct/range {v1 .. v12}, LS3/d;-><init>(LF3/f;LF3/n;Lz3/r;ILjava/lang/Object;JJJ)V

    move/from16 p2, p5

    .line 2
    iput-boolean p2, p0, LL3/g;->A:Z

    move/from16 p2, p19

    .line 3
    iput p2, p0, LL3/g;->o:I

    if-eqz p20, :cond_0

    sub-long v2, p15, p13

    goto :goto_0

    :cond_0
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 4
    :goto_0
    iput-wide v2, p0, LL3/g;->K:J

    move/from16 p2, p21

    .line 5
    iput p2, p0, LL3/g;->l:I

    .line 6
    iput-object v0, p0, LL3/g;->q:LF3/n;

    move-object/from16 p2, p6

    .line 7
    iput-object p2, p0, LL3/g;->p:LF3/f;

    if-eqz v0, :cond_1

    const/4 p2, 0x1

    goto :goto_1

    :cond_1
    const/4 p2, 0x0

    .line 8
    :goto_1
    iput-boolean p2, p0, LL3/g;->F:Z

    move/from16 p2, p8

    .line 9
    iput-boolean p2, p0, LL3/g;->B:Z

    move-object/from16 p2, p9

    .line 10
    iput-object p2, p0, LL3/g;->m:Landroid/net/Uri;

    move/from16 p2, p23

    .line 11
    iput-boolean p2, p0, LL3/g;->s:Z

    move-object/from16 p2, p24

    .line 12
    iput-object p2, p0, LL3/g;->u:LC3/U;

    move/from16 p2, p22

    .line 13
    iput-boolean p2, p0, LL3/g;->t:Z

    .line 14
    iput-object p1, p0, LL3/g;->v:LL3/d;

    move-object/from16 p1, p10

    .line 15
    iput-object p1, p0, LL3/g;->w:Ljava/util/List;

    move-object/from16 p1, p25

    .line 16
    iput-object p1, p0, LL3/g;->x:Lz3/p;

    move-object/from16 p1, p26

    .line 17
    iput-object p1, p0, LL3/g;->r:LL3/h;

    move-object/from16 p1, p27

    .line 18
    iput-object p1, p0, LL3/g;->y:Ln4/g;

    move-object/from16 p1, p28

    .line 19
    iput-object p1, p0, LL3/g;->z:LC3/K;

    move/from16 p1, p29

    .line 20
    iput-boolean p1, p0, LL3/g;->L:Z

    move/from16 p1, p30

    .line 21
    iput-boolean p1, p0, LL3/g;->n:Z

    .line 22
    sget-object p1, LUf/E;->b:LUf/E$b;

    .line 23
    sget-object p1, LUf/l0;->e:LUf/l0;

    .line 24
    iput-object p1, p0, LL3/g;->I:LUf/l0;

    .line 25
    sget-object p1, LL3/g;->M:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    move-result p1

    iput p1, p0, LL3/g;->k:I

    return-void
.end method


# virtual methods
.method public final a(LF3/f;LF3/n;ZZ)V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p3, :cond_1

    .line 3
    .line 4
    iget p3, p0, LL3/g;->E:I

    .line 5
    .line 6
    if-eqz p3, :cond_0

    .line 7
    .line 8
    const/4 p3, 0x1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move p3, v0

    .line 11
    :goto_0
    move v1, p3

    .line 12
    move-object p3, p2

    .line 13
    goto :goto_2

    .line 14
    :cond_1
    iget p3, p0, LL3/g;->E:I

    .line 15
    .line 16
    int-to-long v1, p3

    .line 17
    iget-wide v3, p2, LF3/n;->g:J

    .line 18
    .line 19
    const-wide/16 v5, -0x1

    .line 20
    .line 21
    cmp-long p3, v3, v5

    .line 22
    .line 23
    if-nez p3, :cond_2

    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_2
    sub-long v5, v3, v1

    .line 27
    .line 28
    :goto_1
    invoke-virtual {p2, v1, v2, v5, v6}, LF3/n;->b(JJ)LF3/n;

    .line 29
    .line 30
    .line 31
    move-result-object p3

    .line 32
    move v1, v0

    .line 33
    :goto_2
    :try_start_0
    invoke-virtual {p0, p1, p3, p4}, LL3/g;->d(LF3/f;LF3/n;Z)LZ3/j;

    .line 34
    .line 35
    .line 36
    move-result-object p3

    .line 37
    if-eqz v1, :cond_3

    .line 38
    .line 39
    iget p4, p0, LL3/g;->E:I

    .line 40
    .line 41
    invoke-virtual {p3, p4, v0}, LZ3/j;->h(IZ)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 42
    .line 43
    .line 44
    goto :goto_3

    .line 45
    :catchall_0
    move-exception p0

    .line 46
    goto :goto_8

    .line 47
    :cond_3
    :goto_3
    :try_start_1
    iget-boolean p4, p0, LL3/g;->G:Z

    .line 48
    .line 49
    if-nez p4, :cond_4

    .line 50
    .line 51
    iget-object p4, p0, LL3/g;->C:LL3/h;

    .line 52
    .line 53
    check-cast p4, LL3/b;

    .line 54
    .line 55
    sget-object v0, LL3/b;->f:LZ3/E;

    .line 56
    .line 57
    iget-object p4, p4, LL3/b;->a:LZ3/n;

    .line 58
    .line 59
    invoke-interface {p4, p3, v0}, LZ3/n;->c(LZ3/o;LZ3/E;)I

    .line 60
    .line 61
    .line 62
    move-result p4
    :try_end_1
    .catch Ljava/io/EOFException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 63
    if-nez p4, :cond_4

    .line 64
    .line 65
    goto :goto_3

    .line 66
    :catchall_1
    move-exception p4

    .line 67
    goto :goto_7

    .line 68
    :catch_0
    move-exception p4

    .line 69
    goto :goto_5

    .line 70
    :cond_4
    :try_start_2
    iget-wide p3, p3, LZ3/j;->d:J

    .line 71
    .line 72
    iget-wide v0, p2, LF3/n;->f:J

    .line 73
    .line 74
    :goto_4
    sub-long/2addr p3, v0

    .line 75
    long-to-int p2, p3

    .line 76
    iput p2, p0, LL3/g;->E:I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 77
    .line 78
    goto :goto_6

    .line 79
    :goto_5
    :try_start_3
    iget-object v0, p0, LS3/b;->d:Lz3/r;

    .line 80
    .line 81
    iget v0, v0, Lz3/r;->f:I

    .line 82
    .line 83
    and-int/lit16 v0, v0, 0x4000

    .line 84
    .line 85
    if-eqz v0, :cond_5

    .line 86
    .line 87
    iget-object p4, p0, LL3/g;->C:LL3/h;

    .line 88
    .line 89
    check-cast p4, LL3/b;

    .line 90
    .line 91
    iget-object p4, p4, LL3/b;->a:LZ3/n;

    .line 92
    .line 93
    const-wide/16 v0, 0x0

    .line 94
    .line 95
    invoke-interface {p4, v0, v1, v0, v1}, LZ3/n;->seek(JJ)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 96
    .line 97
    .line 98
    :try_start_4
    iget-wide p3, p3, LZ3/j;->d:J

    .line 99
    .line 100
    iget-wide v0, p2, LF3/n;->f:J
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 101
    .line 102
    goto :goto_4

    .line 103
    :goto_6
    invoke-static {p1}, LF3/m;->z(LF3/f;)V

    .line 104
    .line 105
    .line 106
    return-void

    .line 107
    :cond_5
    :try_start_5
    throw p4
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 108
    :goto_7
    :try_start_6
    iget-wide v0, p3, LZ3/j;->d:J

    .line 109
    .line 110
    iget-wide p2, p2, LF3/n;->f:J

    .line 111
    .line 112
    sub-long/2addr v0, p2

    .line 113
    long-to-int p2, v0

    .line 114
    iput p2, p0, LL3/g;->E:I

    .line 115
    .line 116
    throw p4
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 117
    :goto_8
    invoke-static {p1}, LF3/m;->z(LF3/f;)V

    .line 118
    .line 119
    .line 120
    throw p0
.end method

.method public final b(I)I
    .locals 1

    .line 1
    iget-boolean v0, p0, LL3/g;->L:Z

    .line 2
    .line 3
    xor-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    invoke-static {v0}, LF3/m;->y(Z)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, LL3/g;->I:LUf/l0;

    .line 9
    .line 10
    iget v0, p0, LUf/l0;->d:I

    .line 11
    .line 12
    if-lt p1, v0, :cond_0

    .line 13
    .line 14
    const/4 p0, 0x0

    .line 15
    return p0

    .line 16
    :cond_0
    invoke-virtual {p0, p1}, LUf/l0;->get(I)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    check-cast p0, Ljava/lang/Integer;

    .line 21
    .line 22
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 23
    .line 24
    .line 25
    move-result p0

    .line 26
    return p0
.end method

.method public final c()Z
    .locals 4

    .line 1
    iget-wide v0, p0, LL3/g;->K:J

    .line 2
    .line 3
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    cmp-long p0, v0, v2

    .line 9
    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    const/4 p0, 0x1

    .line 13
    return p0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    return p0
.end method

.method public final cancelLoad()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LL3/g;->G:Z

    .line 3
    .line 4
    return-void
.end method

.method public final d(LF3/f;LF3/n;Z)LZ3/j;
    .locals 37
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    const/16 v3, 0xa

    .line 6
    .line 7
    const/4 v5, 0x1

    .line 8
    invoke-interface/range {p1 .. p2}, LF3/f;->b(LF3/n;)J

    .line 9
    .line 10
    .line 11
    move-result-wide v10

    .line 12
    iget-wide v12, v0, LS3/b;->g:J

    .line 13
    .line 14
    iget-object v14, v0, LL3/g;->u:LC3/U;

    .line 15
    .line 16
    if-eqz p3, :cond_0

    .line 17
    .line 18
    :try_start_0
    iget-boolean v6, v0, LL3/g;->s:Z

    .line 19
    .line 20
    invoke-virtual {v14, v12, v13, v6}, LC3/U;->g(JZ)V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/util/concurrent/TimeoutException; {:try_start_0 .. :try_end_0} :catch_0

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :catch_0
    move-exception v0

    .line 25
    new-instance v1, Ljava/io/IOException;

    .line 26
    .line 27
    invoke-direct {v1, v0}, Ljava/io/IOException;-><init>(Ljava/lang/Throwable;)V

    .line 28
    .line 29
    .line 30
    throw v1

    .line 31
    :catch_1
    new-instance v0, Ljava/io/InterruptedIOException;

    .line 32
    .line 33
    invoke-direct {v0}, Ljava/io/InterruptedIOException;-><init>()V

    .line 34
    .line 35
    .line 36
    throw v0

    .line 37
    :cond_0
    :goto_0
    new-instance v6, LZ3/j;

    .line 38
    .line 39
    iget-wide v8, v1, LF3/n;->f:J

    .line 40
    .line 41
    move-object/from16 v7, p1

    .line 42
    .line 43
    invoke-direct/range {v6 .. v11}, LZ3/j;-><init>(LF3/f;JJ)V

    .line 44
    .line 45
    .line 46
    iget-object v7, v0, LL3/g;->C:LL3/h;

    .line 47
    .line 48
    const/4 v8, 0x0

    .line 49
    if-nez v7, :cond_30

    .line 50
    .line 51
    iget-object v7, v0, LL3/g;->z:LC3/K;

    .line 52
    .line 53
    iput v8, v6, LZ3/j;->f:I

    .line 54
    .line 55
    const/16 v10, 0x8

    .line 56
    .line 57
    :try_start_1
    invoke-virtual {v7, v3}, LC3/K;->K(I)V

    .line 58
    .line 59
    .line 60
    iget-object v11, v7, LC3/K;->a:[B

    .line 61
    .line 62
    invoke-virtual {v6, v11, v8, v3, v8}, LZ3/j;->peekFully([BIIZ)Z
    :try_end_1
    .catch Ljava/io/EOFException; {:try_start_1 .. :try_end_1} :catch_2

    .line 63
    .line 64
    .line 65
    invoke-virtual {v7}, LC3/K;->D()I

    .line 66
    .line 67
    .line 68
    move-result v11

    .line 69
    const/16 v17, 0x4

    .line 70
    .line 71
    const v2, 0x494433

    .line 72
    .line 73
    .line 74
    if-eq v11, v2, :cond_1

    .line 75
    .line 76
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    const-wide v18, -0x7fffffffffffffffL    # -4.9E-324

    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    goto/16 :goto_5

    .line 87
    .line 88
    :cond_1
    const/4 v2, 0x3

    .line 89
    invoke-virtual {v7, v2}, LC3/K;->O(I)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {v7}, LC3/K;->z()I

    .line 93
    .line 94
    .line 95
    move-result v2

    .line 96
    add-int/lit8 v11, v2, 0xa

    .line 97
    .line 98
    iget-object v9, v7, LC3/K;->a:[B

    .line 99
    .line 100
    const-wide v18, -0x7fffffffffffffffL    # -4.9E-324

    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    array-length v15, v9

    .line 106
    if-le v11, v15, :cond_2

    .line 107
    .line 108
    invoke-virtual {v7, v11}, LC3/K;->K(I)V

    .line 109
    .line 110
    .line 111
    iget-object v11, v7, LC3/K;->a:[B

    .line 112
    .line 113
    invoke-static {v9, v8, v11, v8, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 114
    .line 115
    .line 116
    :cond_2
    iget-object v9, v7, LC3/K;->a:[B

    .line 117
    .line 118
    invoke-virtual {v6, v9, v3, v2, v8}, LZ3/j;->peekFully([BIIZ)Z

    .line 119
    .line 120
    .line 121
    iget-object v3, v7, LC3/K;->a:[B

    .line 122
    .line 123
    iget-object v9, v0, LL3/g;->y:Ln4/g;

    .line 124
    .line 125
    invoke-virtual {v9, v2, v3}, Ln4/g;->h1(I[B)Lz3/z;

    .line 126
    .line 127
    .line 128
    move-result-object v2

    .line 129
    if-nez v2, :cond_3

    .line 130
    .line 131
    :goto_1
    move-wide/from16 v2, v18

    .line 132
    .line 133
    goto :goto_5

    .line 134
    :cond_3
    iget-object v2, v2, Lz3/z;->a:[Lz3/z$a;

    .line 135
    .line 136
    array-length v3, v2

    .line 137
    move v9, v8

    .line 138
    :goto_2
    if-ge v9, v3, :cond_6

    .line 139
    .line 140
    aget-object v11, v2, v9

    .line 141
    .line 142
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 143
    .line 144
    .line 145
    move-result-object v15

    .line 146
    const-class v4, Ln4/l;

    .line 147
    .line 148
    invoke-virtual {v4, v15}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 149
    .line 150
    .line 151
    move-result v15

    .line 152
    if-eqz v15, :cond_4

    .line 153
    .line 154
    invoke-virtual {v4, v11}, Ljava/lang/Class;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    move-result-object v4

    .line 158
    check-cast v4, Lz3/z$a;

    .line 159
    .line 160
    move-object v11, v4

    .line 161
    check-cast v11, Ln4/l;

    .line 162
    .line 163
    iget-object v11, v11, Ln4/l;->b:Ljava/lang/String;

    .line 164
    .line 165
    const-string v15, "com.apple.streaming.transportStreamTimestamp"

    .line 166
    .line 167
    invoke-virtual {v11, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 168
    .line 169
    .line 170
    move-result v11

    .line 171
    if-eqz v11, :cond_4

    .line 172
    .line 173
    goto :goto_3

    .line 174
    :cond_4
    const/4 v4, 0x0

    .line 175
    :goto_3
    if-eqz v4, :cond_5

    .line 176
    .line 177
    goto :goto_4

    .line 178
    :cond_5
    add-int/2addr v9, v5

    .line 179
    goto :goto_2

    .line 180
    :cond_6
    const/4 v4, 0x0

    .line 181
    :goto_4
    check-cast v4, Ln4/l;

    .line 182
    .line 183
    if-nez v4, :cond_7

    .line 184
    .line 185
    goto :goto_1

    .line 186
    :cond_7
    iget-object v2, v7, LC3/K;->a:[B

    .line 187
    .line 188
    iget-object v3, v4, Ln4/l;->c:[B

    .line 189
    .line 190
    invoke-static {v3, v8, v2, v8, v10}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 191
    .line 192
    .line 193
    invoke-virtual {v7, v8}, LC3/K;->N(I)V

    .line 194
    .line 195
    .line 196
    invoke-virtual {v7, v10}, LC3/K;->M(I)V

    .line 197
    .line 198
    .line 199
    invoke-virtual {v7}, LC3/K;->u()J

    .line 200
    .line 201
    .line 202
    move-result-wide v2

    .line 203
    const-wide v20, 0x1ffffffffL

    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    and-long v2, v2, v20

    .line 209
    .line 210
    goto :goto_5

    .line 211
    :catch_2
    const/16 v17, 0x4

    .line 212
    .line 213
    const-wide v18, -0x7fffffffffffffffL    # -4.9E-324

    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    goto :goto_1

    .line 219
    :goto_5
    iput v8, v6, LZ3/j;->f:I

    .line 220
    .line 221
    iget-object v7, v0, LL3/g;->r:LL3/h;

    .line 222
    .line 223
    if-eqz v7, :cond_11

    .line 224
    .line 225
    check-cast v7, LL3/b;

    .line 226
    .line 227
    iget-object v1, v7, LL3/b;->a:LZ3/n;

    .line 228
    .line 229
    invoke-interface {v1}, LZ3/n;->d()LZ3/n;

    .line 230
    .line 231
    .line 232
    move-result-object v4

    .line 233
    instance-of v9, v4, LG4/J;

    .line 234
    .line 235
    if-nez v9, :cond_9

    .line 236
    .line 237
    instance-of v4, v4, Lt4/d;

    .line 238
    .line 239
    if-eqz v4, :cond_8

    .line 240
    .line 241
    goto :goto_6

    .line 242
    :cond_8
    move v4, v8

    .line 243
    goto :goto_7

    .line 244
    :cond_9
    :goto_6
    move v4, v5

    .line 245
    :goto_7
    xor-int/2addr v4, v5

    .line 246
    invoke-static {v4}, LF3/m;->y(Z)V

    .line 247
    .line 248
    .line 249
    invoke-interface {v1}, LZ3/n;->d()LZ3/n;

    .line 250
    .line 251
    .line 252
    move-result-object v4

    .line 253
    if-ne v4, v1, :cond_a

    .line 254
    .line 255
    move v4, v5

    .line 256
    goto :goto_8

    .line 257
    :cond_a
    move v4, v8

    .line 258
    :goto_8
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 259
    .line 260
    .line 261
    move-result-object v9

    .line 262
    if-eqz v4, :cond_10

    .line 263
    .line 264
    instance-of v4, v1, LL3/q;

    .line 265
    .line 266
    if-eqz v4, :cond_b

    .line 267
    .line 268
    new-instance v1, LL3/q;

    .line 269
    .line 270
    iget-object v4, v7, LL3/b;->b:Lz3/r;

    .line 271
    .line 272
    iget-object v4, v4, Lz3/r;->d:Ljava/lang/String;

    .line 273
    .line 274
    iget-object v9, v7, LL3/b;->c:LC3/U;

    .line 275
    .line 276
    iget-object v15, v7, LL3/b;->d:Lw4/e;

    .line 277
    .line 278
    iget-boolean v10, v7, LL3/b;->e:Z

    .line 279
    .line 280
    invoke-direct {v1, v4, v9, v15, v10}, LL3/q;-><init>(Ljava/lang/String;LC3/U;Lw4/e;Z)V

    .line 281
    .line 282
    .line 283
    :goto_9
    move-object/from16 v23, v1

    .line 284
    .line 285
    goto :goto_a

    .line 286
    :cond_b
    instance-of v4, v1, LG4/g;

    .line 287
    .line 288
    if-eqz v4, :cond_c

    .line 289
    .line 290
    new-instance v1, LG4/g;

    .line 291
    .line 292
    invoke-direct {v1}, LG4/g;-><init>()V

    .line 293
    .line 294
    .line 295
    goto :goto_9

    .line 296
    :cond_c
    instance-of v4, v1, LG4/a;

    .line 297
    .line 298
    if-eqz v4, :cond_d

    .line 299
    .line 300
    new-instance v1, LG4/a;

    .line 301
    .line 302
    invoke-direct {v1}, LG4/a;-><init>()V

    .line 303
    .line 304
    .line 305
    goto :goto_9

    .line 306
    :cond_d
    instance-of v4, v1, LG4/d;

    .line 307
    .line 308
    if-eqz v4, :cond_e

    .line 309
    .line 310
    new-instance v1, LG4/d;

    .line 311
    .line 312
    invoke-direct {v1}, LG4/d;-><init>()V

    .line 313
    .line 314
    .line 315
    goto :goto_9

    .line 316
    :cond_e
    instance-of v4, v1, Ls4/d;

    .line 317
    .line 318
    if-eqz v4, :cond_f

    .line 319
    .line 320
    new-instance v1, Ls4/d;

    .line 321
    .line 322
    invoke-direct {v1}, Ls4/d;-><init>()V

    .line 323
    .line 324
    .line 325
    goto :goto_9

    .line 326
    :goto_a
    new-instance v22, LL3/b;

    .line 327
    .line 328
    iget-object v1, v7, LL3/b;->d:Lw4/e;

    .line 329
    .line 330
    iget-boolean v4, v7, LL3/b;->e:Z

    .line 331
    .line 332
    iget-object v9, v7, LL3/b;->b:Lz3/r;

    .line 333
    .line 334
    iget-object v7, v7, LL3/b;->c:LC3/U;

    .line 335
    .line 336
    move-object/from16 v26, v1

    .line 337
    .line 338
    move/from16 v27, v4

    .line 339
    .line 340
    move-object/from16 v25, v7

    .line 341
    .line 342
    move-object/from16 v24, v9

    .line 343
    .line 344
    invoke-direct/range {v22 .. v27}, LL3/b;-><init>(LZ3/n;Lz3/r;LC3/U;Lw4/e;Z)V

    .line 345
    .line 346
    .line 347
    move-wide/from16 v35, v12

    .line 348
    .line 349
    move v13, v8

    .line 350
    :goto_b
    move-object/from16 v1, v22

    .line 351
    .line 352
    goto/16 :goto_1d

    .line 353
    .line 354
    :cond_f
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 355
    .line 356
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 357
    .line 358
    .line 359
    move-result-object v1

    .line 360
    invoke-virtual {v1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 361
    .line 362
    .line 363
    move-result-object v1

    .line 364
    const-string v2, "Unexpected extractor type for recreation: "

    .line 365
    .line 366
    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 367
    .line 368
    .line 369
    move-result-object v1

    .line 370
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 371
    .line 372
    .line 373
    throw v0

    .line 374
    :cond_10
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 375
    .line 376
    filled-new-array {v9}, [Ljava/lang/Object;

    .line 377
    .line 378
    .line 379
    move-result-object v1

    .line 380
    const-string v2, "Can\'t recreate wrapped extractors. Outer type: %s"

    .line 381
    .line 382
    invoke-static {v2, v1}, LBd/c;->k(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 383
    .line 384
    .line 385
    move-result-object v1

    .line 386
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 387
    .line 388
    .line 389
    throw v0

    .line 390
    :cond_11
    invoke-interface/range {p1 .. p1}, LF3/f;->getResponseHeaders()Ljava/util/Map;

    .line 391
    .line 392
    .line 393
    move-result-object v7

    .line 394
    iget-object v9, v0, LL3/g;->v:LL3/d;

    .line 395
    .line 396
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 397
    .line 398
    .line 399
    iget-object v10, v0, LS3/b;->d:Lz3/r;

    .line 400
    .line 401
    iget-object v11, v10, Lz3/r;->o:Ljava/lang/String;

    .line 402
    .line 403
    invoke-static {v11}, LGj/a;->o(Ljava/lang/String;)I

    .line 404
    .line 405
    .line 406
    move-result v11

    .line 407
    const-string v15, "Content-Type"

    .line 408
    .line 409
    invoke-interface {v7, v15}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 410
    .line 411
    .line 412
    move-result-object v7

    .line 413
    check-cast v7, Ljava/util/List;

    .line 414
    .line 415
    if-eqz v7, :cond_13

    .line 416
    .line 417
    invoke-interface {v7}, Ljava/util/List;->isEmpty()Z

    .line 418
    .line 419
    .line 420
    move-result v15

    .line 421
    if-eqz v15, :cond_12

    .line 422
    .line 423
    goto :goto_c

    .line 424
    :cond_12
    invoke-interface {v7, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 425
    .line 426
    .line 427
    move-result-object v7

    .line 428
    check-cast v7, Ljava/lang/String;

    .line 429
    .line 430
    goto :goto_d

    .line 431
    :cond_13
    :goto_c
    const/4 v7, 0x0

    .line 432
    :goto_d
    invoke-static {v7}, LGj/a;->o(Ljava/lang/String;)I

    .line 433
    .line 434
    .line 435
    move-result v7

    .line 436
    iget-object v1, v1, LF3/n;->a:Landroid/net/Uri;

    .line 437
    .line 438
    invoke-static {v1}, LGj/a;->p(Landroid/net/Uri;)I

    .line 439
    .line 440
    .line 441
    move-result v1

    .line 442
    new-instance v15, Ljava/util/ArrayList;

    .line 443
    .line 444
    const/4 v4, 0x7

    .line 445
    invoke-direct {v15, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 446
    .line 447
    .line 448
    invoke-static {v11, v15}, LL3/d;->a(ILjava/util/ArrayList;)V

    .line 449
    .line 450
    .line 451
    invoke-static {v7, v15}, LL3/d;->a(ILjava/util/ArrayList;)V

    .line 452
    .line 453
    .line 454
    invoke-static {v1, v15}, LL3/d;->a(ILjava/util/ArrayList;)V

    .line 455
    .line 456
    .line 457
    sget-object v23, LL3/d;->d:[I

    .line 458
    .line 459
    move/from16 v28, v5

    .line 460
    .line 461
    move v5, v8

    .line 462
    :goto_e
    if-ge v5, v4, :cond_14

    .line 463
    .line 464
    aget v4, v23, v5

    .line 465
    .line 466
    invoke-static {v4, v15}, LL3/d;->a(ILjava/util/ArrayList;)V

    .line 467
    .line 468
    .line 469
    add-int/lit8 v5, v5, 0x1

    .line 470
    .line 471
    const/4 v4, 0x7

    .line 472
    goto :goto_e

    .line 473
    :cond_14
    iput v8, v6, LZ3/j;->f:I

    .line 474
    .line 475
    move v4, v8

    .line 476
    const/16 v23, 0x0

    .line 477
    .line 478
    :goto_f
    invoke-virtual {v15}, Ljava/util/ArrayList;->size()I

    .line 479
    .line 480
    .line 481
    move-result v5

    .line 482
    iget-object v8, v0, LL3/g;->u:LC3/U;

    .line 483
    .line 484
    if-ge v4, v5, :cond_28

    .line 485
    .line 486
    invoke-virtual {v15, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 487
    .line 488
    .line 489
    move-result-object v5

    .line 490
    check-cast v5, Ljava/lang/Integer;

    .line 491
    .line 492
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 493
    .line 494
    .line 495
    move-result v5

    .line 496
    move/from16 v24, v4

    .line 497
    .line 498
    if-eqz v5, :cond_24

    .line 499
    .line 500
    move/from16 v4, v28

    .line 501
    .line 502
    if-eq v5, v4, :cond_23

    .line 503
    .line 504
    const/4 v4, 0x2

    .line 505
    if-eq v5, v4, :cond_22

    .line 506
    .line 507
    const/4 v4, 0x7

    .line 508
    if-eq v5, v4, :cond_21

    .line 509
    .line 510
    sget-object v25, Lw4/n$a;->a:Lw4/n$a$a;

    .line 511
    .line 512
    iget-object v4, v0, LL3/g;->w:Ljava/util/List;

    .line 513
    .line 514
    move-object/from16 v26, v4

    .line 515
    .line 516
    const/16 v4, 0x8

    .line 517
    .line 518
    if-eq v5, v4, :cond_1c

    .line 519
    .line 520
    const/16 v4, 0xb

    .line 521
    .line 522
    if-eq v5, v4, :cond_16

    .line 523
    .line 524
    const/16 v4, 0xd

    .line 525
    .line 526
    if-eq v5, v4, :cond_15

    .line 527
    .line 528
    move-object v4, v8

    .line 529
    move-wide/from16 v35, v12

    .line 530
    .line 531
    move-object/from16 v27, v15

    .line 532
    .line 533
    const/4 v8, 0x0

    .line 534
    :goto_10
    const/16 v16, 0x2

    .line 535
    .line 536
    goto/16 :goto_1b

    .line 537
    .line 538
    :cond_15
    new-instance v4, LL3/q;

    .line 539
    .line 540
    move-wide/from16 v35, v12

    .line 541
    .line 542
    iget-object v12, v9, LL3/d;->a:Lw4/e;

    .line 543
    .line 544
    iget-boolean v13, v9, LL3/d;->b:Z

    .line 545
    .line 546
    move-object/from16 v27, v15

    .line 547
    .line 548
    iget-object v15, v10, Lz3/r;->d:Ljava/lang/String;

    .line 549
    .line 550
    invoke-direct {v4, v15, v8, v12, v13}, LL3/q;-><init>(Ljava/lang/String;LC3/U;Lw4/e;Z)V

    .line 551
    .line 552
    .line 553
    move-object/from16 v16, v8

    .line 554
    .line 555
    move-object v8, v4

    .line 556
    move-object/from16 v4, v16

    .line 557
    .line 558
    goto :goto_10

    .line 559
    :cond_16
    move-wide/from16 v35, v12

    .line 560
    .line 561
    move-object/from16 v27, v15

    .line 562
    .line 563
    iget-object v4, v9, LL3/d;->a:Lw4/e;

    .line 564
    .line 565
    iget-boolean v12, v9, LL3/d;->b:Z

    .line 566
    .line 567
    if-eqz v26, :cond_17

    .line 568
    .line 569
    const/16 v13, 0x30

    .line 570
    .line 571
    move v15, v13

    .line 572
    move-object/from16 v13, v26

    .line 573
    .line 574
    :goto_11
    move-object/from16 v29, v4

    .line 575
    .line 576
    goto :goto_12

    .line 577
    :cond_17
    new-instance v13, Lz3/r$a;

    .line 578
    .line 579
    invoke-direct {v13}, Lz3/r$a;-><init>()V

    .line 580
    .line 581
    .line 582
    const-string v15, "application/cea-608"

    .line 583
    .line 584
    invoke-static {v15}, Lz3/A;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 585
    .line 586
    .line 587
    move-result-object v15

    .line 588
    iput-object v15, v13, Lz3/r$a;->n:Ljava/lang/String;

    .line 589
    .line 590
    new-instance v15, Lz3/r;

    .line 591
    .line 592
    invoke-direct {v15, v13}, Lz3/r;-><init>(Lz3/r$a;)V

    .line 593
    .line 594
    .line 595
    invoke-static {v15}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 596
    .line 597
    .line 598
    move-result-object v13

    .line 599
    const/16 v15, 0x10

    .line 600
    .line 601
    goto :goto_11

    .line 602
    :goto_12
    iget-object v4, v10, Lz3/r;->k:Ljava/lang/String;

    .line 603
    .line 604
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 605
    .line 606
    .line 607
    move-result v26

    .line 608
    move-object/from16 v33, v8

    .line 609
    .line 610
    if-nez v26, :cond_1a

    .line 611
    .line 612
    const-string v8, "audio/mp4a-latm"

    .line 613
    .line 614
    invoke-static {v4, v8}, Lz3/A;->b(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 615
    .line 616
    .line 617
    move-result-object v8

    .line 618
    if-eqz v8, :cond_18

    .line 619
    .line 620
    goto :goto_13

    .line 621
    :cond_18
    const/16 v16, 0x2

    .line 622
    .line 623
    or-int/lit8 v15, v15, 0x2

    .line 624
    .line 625
    :goto_13
    const-string v8, "video/avc"

    .line 626
    .line 627
    invoke-static {v4, v8}, Lz3/A;->b(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 628
    .line 629
    .line 630
    move-result-object v4

    .line 631
    if-eqz v4, :cond_19

    .line 632
    .line 633
    goto :goto_14

    .line 634
    :cond_19
    or-int/lit8 v15, v15, 0x4

    .line 635
    .line 636
    :cond_1a
    :goto_14
    if-nez v12, :cond_1b

    .line 637
    .line 638
    move-object/from16 v32, v25

    .line 639
    .line 640
    :goto_15
    const/16 v28, 0x1

    .line 641
    .line 642
    goto :goto_16

    .line 643
    :cond_1b
    move-object/from16 v32, v29

    .line 644
    .line 645
    goto :goto_15

    .line 646
    :goto_16
    xor-int/lit8 v31, v12, 0x1

    .line 647
    .line 648
    new-instance v29, LG4/J;

    .line 649
    .line 650
    new-instance v4, LG4/i;

    .line 651
    .line 652
    invoke-direct {v4, v15, v13}, LG4/i;-><init>(ILjava/util/List;)V

    .line 653
    .line 654
    .line 655
    const/16 v30, 0x2

    .line 656
    .line 657
    move-object/from16 v34, v4

    .line 658
    .line 659
    invoke-direct/range {v29 .. v34}, LG4/J;-><init>(IILw4/n$a;LC3/U;LG4/i;)V

    .line 660
    .line 661
    .line 662
    move-object/from16 v4, v33

    .line 663
    .line 664
    move-object/from16 v8, v29

    .line 665
    .line 666
    goto/16 :goto_10

    .line 667
    .line 668
    :cond_1c
    move-object v4, v8

    .line 669
    move-wide/from16 v35, v12

    .line 670
    .line 671
    move-object/from16 v27, v15

    .line 672
    .line 673
    iget-object v8, v9, LL3/d;->a:Lw4/e;

    .line 674
    .line 675
    iget-boolean v12, v9, LL3/d;->b:Z

    .line 676
    .line 677
    iget v13, v9, LL3/d;->c:I

    .line 678
    .line 679
    if-nez v12, :cond_1d

    .line 680
    .line 681
    const/16 v8, 0x24

    .line 682
    .line 683
    move-object/from16 v12, v25

    .line 684
    .line 685
    goto :goto_17

    .line 686
    :cond_1d
    move-object v12, v8

    .line 687
    move/from16 v8, v17

    .line 688
    .line 689
    :goto_17
    sget-object v15, Lt4/d;->O:[B

    .line 690
    .line 691
    const/16 v28, 0x1

    .line 692
    .line 693
    and-int/lit8 v15, v13, 0x1

    .line 694
    .line 695
    if-eqz v15, :cond_1e

    .line 696
    .line 697
    const/16 v15, 0x40

    .line 698
    .line 699
    :goto_18
    const/16 v16, 0x2

    .line 700
    .line 701
    goto :goto_19

    .line 702
    :cond_1e
    const/4 v15, 0x0

    .line 703
    goto :goto_18

    .line 704
    :goto_19
    and-int/lit8 v13, v13, 0x2

    .line 705
    .line 706
    if-eqz v13, :cond_1f

    .line 707
    .line 708
    or-int/lit16 v15, v15, 0x80

    .line 709
    .line 710
    :cond_1f
    or-int/2addr v8, v15

    .line 711
    new-instance v13, Lt4/d;

    .line 712
    .line 713
    if-eqz v26, :cond_20

    .line 714
    .line 715
    move-object/from16 v15, v26

    .line 716
    .line 717
    goto :goto_1a

    .line 718
    :cond_20
    sget-object v15, LUf/l0;->e:LUf/l0;

    .line 719
    .line 720
    :goto_1a
    invoke-direct {v13, v12, v8, v4, v15}, Lt4/d;-><init>(Lw4/n$a;ILC3/U;Ljava/util/List;)V

    .line 721
    .line 722
    .line 723
    move-object v8, v13

    .line 724
    goto :goto_1b

    .line 725
    :cond_21
    move-object v4, v8

    .line 726
    move-wide/from16 v35, v12

    .line 727
    .line 728
    move-object/from16 v27, v15

    .line 729
    .line 730
    const/16 v16, 0x2

    .line 731
    .line 732
    new-instance v8, Ls4/d;

    .line 733
    .line 734
    const-wide/16 v12, 0x0

    .line 735
    .line 736
    invoke-direct {v8, v12, v13}, Ls4/d;-><init>(J)V

    .line 737
    .line 738
    .line 739
    goto :goto_1b

    .line 740
    :cond_22
    move/from16 v16, v4

    .line 741
    .line 742
    move-object v4, v8

    .line 743
    move-wide/from16 v35, v12

    .line 744
    .line 745
    move-object/from16 v27, v15

    .line 746
    .line 747
    new-instance v8, LG4/g;

    .line 748
    .line 749
    invoke-direct {v8}, LG4/g;-><init>()V

    .line 750
    .line 751
    .line 752
    goto :goto_1b

    .line 753
    :cond_23
    move-object v4, v8

    .line 754
    move-wide/from16 v35, v12

    .line 755
    .line 756
    move-object/from16 v27, v15

    .line 757
    .line 758
    const/16 v16, 0x2

    .line 759
    .line 760
    new-instance v8, LG4/d;

    .line 761
    .line 762
    invoke-direct {v8}, LG4/d;-><init>()V

    .line 763
    .line 764
    .line 765
    goto :goto_1b

    .line 766
    :cond_24
    move-object v4, v8

    .line 767
    move-wide/from16 v35, v12

    .line 768
    .line 769
    move-object/from16 v27, v15

    .line 770
    .line 771
    const/16 v16, 0x2

    .line 772
    .line 773
    new-instance v8, LG4/a;

    .line 774
    .line 775
    invoke-direct {v8}, LG4/a;-><init>()V

    .line 776
    .line 777
    .line 778
    :goto_1b
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 779
    .line 780
    .line 781
    :try_start_2
    invoke-interface {v8, v6}, LZ3/n;->b(LZ3/o;)Z

    .line 782
    .line 783
    .line 784
    move-result v12
    :try_end_2
    .catch Ljava/io/EOFException; {:try_start_2 .. :try_end_2} :catch_3
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 785
    const/4 v13, 0x0

    .line 786
    iput v13, v6, LZ3/j;->f:I

    .line 787
    .line 788
    goto :goto_1c

    .line 789
    :catchall_0
    move-exception v0

    .line 790
    const/4 v13, 0x0

    .line 791
    iput v13, v6, LZ3/j;->f:I

    .line 792
    .line 793
    throw v0

    .line 794
    :catch_3
    const/4 v13, 0x0

    .line 795
    iput v13, v6, LZ3/j;->f:I

    .line 796
    .line 797
    move v12, v13

    .line 798
    :goto_1c
    if-eqz v12, :cond_25

    .line 799
    .line 800
    new-instance v22, LL3/b;

    .line 801
    .line 802
    iget-object v1, v9, LL3/d;->a:Lw4/e;

    .line 803
    .line 804
    iget-boolean v5, v9, LL3/d;->b:Z

    .line 805
    .line 806
    move-object/from16 v26, v1

    .line 807
    .line 808
    move-object/from16 v25, v4

    .line 809
    .line 810
    move/from16 v27, v5

    .line 811
    .line 812
    move-object/from16 v23, v8

    .line 813
    .line 814
    move-object/from16 v24, v10

    .line 815
    .line 816
    invoke-direct/range {v22 .. v27}, LL3/b;-><init>(LZ3/n;Lz3/r;LC3/U;Lw4/e;Z)V

    .line 817
    .line 818
    .line 819
    goto/16 :goto_b

    .line 820
    .line 821
    :cond_25
    move-object v4, v10

    .line 822
    if-nez v23, :cond_27

    .line 823
    .line 824
    if-eq v5, v11, :cond_26

    .line 825
    .line 826
    if-eq v5, v7, :cond_26

    .line 827
    .line 828
    if-eq v5, v1, :cond_26

    .line 829
    .line 830
    const/16 v10, 0xb

    .line 831
    .line 832
    if-ne v5, v10, :cond_27

    .line 833
    .line 834
    :cond_26
    move-object/from16 v23, v8

    .line 835
    .line 836
    :cond_27
    const/16 v28, 0x1

    .line 837
    .line 838
    add-int/lit8 v5, v24, 0x1

    .line 839
    .line 840
    move-object v10, v4

    .line 841
    move v4, v5

    .line 842
    move v8, v13

    .line 843
    move-object/from16 v15, v27

    .line 844
    .line 845
    move-wide/from16 v12, v35

    .line 846
    .line 847
    const/16 v28, 0x1

    .line 848
    .line 849
    goto/16 :goto_f

    .line 850
    .line 851
    :cond_28
    move-object/from16 v33, v8

    .line 852
    .line 853
    move-object v4, v10

    .line 854
    move-wide/from16 v35, v12

    .line 855
    .line 856
    const/4 v13, 0x0

    .line 857
    new-instance v22, LL3/b;

    .line 858
    .line 859
    invoke-virtual/range {v23 .. v23}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 860
    .line 861
    .line 862
    iget-object v1, v9, LL3/d;->a:Lw4/e;

    .line 863
    .line 864
    iget-boolean v5, v9, LL3/d;->b:Z

    .line 865
    .line 866
    move-object/from16 v26, v1

    .line 867
    .line 868
    move-object/from16 v24, v4

    .line 869
    .line 870
    move/from16 v27, v5

    .line 871
    .line 872
    move-object/from16 v25, v33

    .line 873
    .line 874
    invoke-direct/range {v22 .. v27}, LL3/b;-><init>(LZ3/n;Lz3/r;LC3/U;Lw4/e;Z)V

    .line 875
    .line 876
    .line 877
    goto/16 :goto_b

    .line 878
    .line 879
    :goto_1d
    iput-object v1, v0, LL3/g;->C:LL3/h;

    .line 880
    .line 881
    iget-object v1, v1, LL3/b;->a:LZ3/n;

    .line 882
    .line 883
    invoke-interface {v1}, LZ3/n;->d()LZ3/n;

    .line 884
    .line 885
    .line 886
    move-result-object v1

    .line 887
    instance-of v4, v1, LG4/g;

    .line 888
    .line 889
    if-nez v4, :cond_2a

    .line 890
    .line 891
    instance-of v4, v1, LG4/a;

    .line 892
    .line 893
    if-nez v4, :cond_2a

    .line 894
    .line 895
    instance-of v4, v1, LG4/d;

    .line 896
    .line 897
    if-nez v4, :cond_2a

    .line 898
    .line 899
    instance-of v1, v1, Ls4/d;

    .line 900
    .line 901
    if-eqz v1, :cond_29

    .line 902
    .line 903
    goto :goto_1e

    .line 904
    :cond_29
    move v1, v13

    .line 905
    goto :goto_1f

    .line 906
    :cond_2a
    :goto_1e
    const/4 v1, 0x1

    .line 907
    :goto_1f
    if-eqz v1, :cond_2d

    .line 908
    .line 909
    iget-object v1, v0, LL3/g;->D:LL3/m;

    .line 910
    .line 911
    cmp-long v4, v2, v18

    .line 912
    .line 913
    if-eqz v4, :cond_2b

    .line 914
    .line 915
    invoke-virtual {v14, v2, v3}, LC3/U;->b(J)J

    .line 916
    .line 917
    .line 918
    move-result-wide v2

    .line 919
    goto :goto_20

    .line 920
    :cond_2b
    move-wide/from16 v2, v35

    .line 921
    .line 922
    :goto_20
    iget-wide v4, v1, LL3/m;->z0:J

    .line 923
    .line 924
    cmp-long v4, v4, v2

    .line 925
    .line 926
    if-eqz v4, :cond_2f

    .line 927
    .line 928
    iput-wide v2, v1, LL3/m;->z0:J

    .line 929
    .line 930
    iget-object v1, v1, LL3/m;->Y:[LL3/m$b;

    .line 931
    .line 932
    array-length v4, v1

    .line 933
    move v5, v13

    .line 934
    :goto_21
    if-ge v5, v4, :cond_2f

    .line 935
    .line 936
    aget-object v7, v1, v5

    .line 937
    .line 938
    iget-wide v8, v7, LR3/I;->H:J

    .line 939
    .line 940
    cmp-long v8, v8, v2

    .line 941
    .line 942
    if-eqz v8, :cond_2c

    .line 943
    .line 944
    iput-wide v2, v7, LR3/I;->H:J

    .line 945
    .line 946
    const/4 v8, 0x1

    .line 947
    iput-boolean v8, v7, LR3/I;->B:Z

    .line 948
    .line 949
    goto :goto_22

    .line 950
    :cond_2c
    const/4 v8, 0x1

    .line 951
    :goto_22
    add-int/2addr v5, v8

    .line 952
    goto :goto_21

    .line 953
    :cond_2d
    iget-object v1, v0, LL3/g;->D:LL3/m;

    .line 954
    .line 955
    iget-wide v2, v1, LL3/m;->z0:J

    .line 956
    .line 957
    const-wide/16 v4, 0x0

    .line 958
    .line 959
    cmp-long v2, v2, v4

    .line 960
    .line 961
    if-eqz v2, :cond_2f

    .line 962
    .line 963
    iput-wide v4, v1, LL3/m;->z0:J

    .line 964
    .line 965
    iget-object v1, v1, LL3/m;->Y:[LL3/m$b;

    .line 966
    .line 967
    array-length v2, v1

    .line 968
    move v3, v13

    .line 969
    :goto_23
    if-ge v3, v2, :cond_2f

    .line 970
    .line 971
    aget-object v7, v1, v3

    .line 972
    .line 973
    iget-wide v8, v7, LR3/I;->H:J

    .line 974
    .line 975
    cmp-long v8, v8, v4

    .line 976
    .line 977
    if-eqz v8, :cond_2e

    .line 978
    .line 979
    iput-wide v4, v7, LR3/I;->H:J

    .line 980
    .line 981
    const/4 v8, 0x1

    .line 982
    iput-boolean v8, v7, LR3/I;->B:Z

    .line 983
    .line 984
    goto :goto_24

    .line 985
    :cond_2e
    const/4 v8, 0x1

    .line 986
    :goto_24
    add-int/2addr v3, v8

    .line 987
    goto :goto_23

    .line 988
    :cond_2f
    iget-object v1, v0, LL3/g;->D:LL3/m;

    .line 989
    .line 990
    iget-object v1, v1, LL3/m;->a0:Ljava/util/HashSet;

    .line 991
    .line 992
    invoke-virtual {v1}, Ljava/util/HashSet;->clear()V

    .line 993
    .line 994
    .line 995
    iget-object v1, v0, LL3/g;->C:LL3/h;

    .line 996
    .line 997
    iget-object v2, v0, LL3/g;->D:LL3/m;

    .line 998
    .line 999
    check-cast v1, LL3/b;

    .line 1000
    .line 1001
    iget-object v1, v1, LL3/b;->a:LZ3/n;

    .line 1002
    .line 1003
    invoke-interface {v1, v2}, LZ3/n;->a(LZ3/p;)V

    .line 1004
    .line 1005
    .line 1006
    goto :goto_25

    .line 1007
    :cond_30
    move v13, v8

    .line 1008
    :goto_25
    iget-object v1, v0, LL3/g;->D:LL3/m;

    .line 1009
    .line 1010
    iget-object v2, v1, LL3/m;->A0:Lz3/p;

    .line 1011
    .line 1012
    iget-object v0, v0, LL3/g;->x:Lz3/p;

    .line 1013
    .line 1014
    invoke-static {v2, v0}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1015
    .line 1016
    .line 1017
    move-result v2

    .line 1018
    if-nez v2, :cond_32

    .line 1019
    .line 1020
    iput-object v0, v1, LL3/m;->A0:Lz3/p;

    .line 1021
    .line 1022
    move v8, v13

    .line 1023
    :goto_26
    iget-object v2, v1, LL3/m;->Y:[LL3/m$b;

    .line 1024
    .line 1025
    array-length v3, v2

    .line 1026
    if-ge v8, v3, :cond_32

    .line 1027
    .line 1028
    iget-object v3, v1, LL3/m;->r0:[Z

    .line 1029
    .line 1030
    aget-boolean v3, v3, v8

    .line 1031
    .line 1032
    if-eqz v3, :cond_31

    .line 1033
    .line 1034
    aget-object v2, v2, v8

    .line 1035
    .line 1036
    iput-object v0, v2, LL3/m$b;->K:Lz3/p;

    .line 1037
    .line 1038
    const/4 v4, 0x1

    .line 1039
    iput-boolean v4, v2, LR3/I;->B:Z

    .line 1040
    .line 1041
    goto :goto_27

    .line 1042
    :cond_31
    const/4 v4, 0x1

    .line 1043
    :goto_27
    add-int/2addr v8, v4

    .line 1044
    goto :goto_26

    .line 1045
    :cond_32
    return-object v6
.end method

.method public final load()V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LL3/g;->D:LL3/m;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LL3/g;->C:LL3/h;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    iget-object v0, p0, LL3/g;->r:LL3/h;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    check-cast v0, LL3/b;

    .line 16
    .line 17
    iget-object v0, v0, LL3/b;->a:LZ3/n;

    .line 18
    .line 19
    invoke-interface {v0}, LZ3/n;->d()LZ3/n;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    instance-of v2, v0, LG4/J;

    .line 24
    .line 25
    if-nez v2, :cond_0

    .line 26
    .line 27
    instance-of v0, v0, Lt4/d;

    .line 28
    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    :cond_0
    iget-object v0, p0, LL3/g;->r:LL3/h;

    .line 32
    .line 33
    iput-object v0, p0, LL3/g;->C:LL3/h;

    .line 34
    .line 35
    iput-boolean v1, p0, LL3/g;->F:Z

    .line 36
    .line 37
    :cond_1
    iget-boolean v0, p0, LL3/g;->F:Z

    .line 38
    .line 39
    if-nez v0, :cond_2

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_2
    iget-object v0, p0, LL3/g;->p:LF3/f;

    .line 43
    .line 44
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 45
    .line 46
    .line 47
    iget-object v2, p0, LL3/g;->q:LF3/n;

    .line 48
    .line 49
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 50
    .line 51
    .line 52
    iget-boolean v3, p0, LL3/g;->B:Z

    .line 53
    .line 54
    invoke-virtual {p0, v0, v2, v3, v1}, LL3/g;->a(LF3/f;LF3/n;ZZ)V

    .line 55
    .line 56
    .line 57
    iput v1, p0, LL3/g;->E:I

    .line 58
    .line 59
    iput-boolean v1, p0, LL3/g;->F:Z

    .line 60
    .line 61
    :goto_0
    iget-boolean v0, p0, LL3/g;->G:Z

    .line 62
    .line 63
    if-nez v0, :cond_4

    .line 64
    .line 65
    iget-boolean v0, p0, LL3/g;->t:Z

    .line 66
    .line 67
    const/4 v1, 0x1

    .line 68
    if-nez v0, :cond_3

    .line 69
    .line 70
    iget-boolean v0, p0, LL3/g;->A:Z

    .line 71
    .line 72
    iget-object v2, p0, LS3/b;->i:LF3/A;

    .line 73
    .line 74
    iget-object v3, p0, LS3/b;->b:LF3/n;

    .line 75
    .line 76
    invoke-virtual {p0, v2, v3, v0, v1}, LL3/g;->a(LF3/f;LF3/n;ZZ)V

    .line 77
    .line 78
    .line 79
    :cond_3
    iget-boolean v0, p0, LL3/g;->G:Z

    .line 80
    .line 81
    xor-int/2addr v0, v1

    .line 82
    iput-boolean v0, p0, LL3/g;->H:Z

    .line 83
    .line 84
    :cond_4
    return-void
.end method
