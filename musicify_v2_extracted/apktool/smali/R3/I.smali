.class public LR3/I;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LZ3/M;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LR3/I$a;,
        LR3/I$b;,
        LR3/I$c;
    }
.end annotation


# instance fields
.field public A:Z

.field public B:Z

.field public C:Lz3/r;

.field public D:Lz3/r;

.field public E:J

.field public F:Z

.field public G:Z

.field public H:J

.field public I:Z

.field public final a:LR3/H;

.field public final b:LR3/I$a;

.field public final c:LR3/P;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LR3/P<",
            "LR3/I$b;",
            ">;"
        }
    .end annotation
.end field

.field public final d:Landroidx/media3/exoplayer/drm/k;

.field public final e:Landroidx/media3/exoplayer/drm/j$a;

.field public f:Ljava/lang/Object;

.field public g:Lz3/r;

.field public h:Landroidx/media3/exoplayer/drm/f;

.field public i:I

.field public j:[J

.field public k:[J

.field public l:[I

.field public m:[I

.field public n:[J

.field public o:[LZ3/M$a;

.field public p:I

.field public q:I

.field public r:I

.field public s:I

.field public t:J

.field public u:J

.field public v:J

.field public w:J

.field public x:I

.field public y:Z

.field public z:Z


# direct methods
.method public constructor <init>(LV3/b;Landroidx/media3/exoplayer/drm/k;Landroidx/media3/exoplayer/drm/j$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LR3/I;->d:Landroidx/media3/exoplayer/drm/k;

    .line 5
    .line 6
    iput-object p3, p0, LR3/I;->e:Landroidx/media3/exoplayer/drm/j$a;

    .line 7
    .line 8
    new-instance p2, LR3/H;

    .line 9
    .line 10
    invoke-direct {p2, p1}, LR3/H;-><init>(LV3/b;)V

    .line 11
    .line 12
    .line 13
    iput-object p2, p0, LR3/I;->a:LR3/H;

    .line 14
    .line 15
    new-instance p1, LR3/I$a;

    .line 16
    .line 17
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 18
    .line 19
    .line 20
    iput-object p1, p0, LR3/I;->b:LR3/I$a;

    .line 21
    .line 22
    const/16 p1, 0x3e8

    .line 23
    .line 24
    iput p1, p0, LR3/I;->i:I

    .line 25
    .line 26
    new-array p2, p1, [J

    .line 27
    .line 28
    iput-object p2, p0, LR3/I;->j:[J

    .line 29
    .line 30
    new-array p2, p1, [J

    .line 31
    .line 32
    iput-object p2, p0, LR3/I;->k:[J

    .line 33
    .line 34
    new-array p2, p1, [J

    .line 35
    .line 36
    iput-object p2, p0, LR3/I;->n:[J

    .line 37
    .line 38
    new-array p2, p1, [I

    .line 39
    .line 40
    iput-object p2, p0, LR3/I;->m:[I

    .line 41
    .line 42
    new-array p2, p1, [I

    .line 43
    .line 44
    iput-object p2, p0, LR3/I;->l:[I

    .line 45
    .line 46
    new-array p1, p1, [LZ3/M$a;

    .line 47
    .line 48
    iput-object p1, p0, LR3/I;->o:[LZ3/M$a;

    .line 49
    .line 50
    new-instance p1, LR3/P;

    .line 51
    .line 52
    new-instance p2, LJ3/E;

    .line 53
    .line 54
    const/4 p3, 0x1

    .line 55
    invoke-direct {p2, p3}, LJ3/E;-><init>(I)V

    .line 56
    .line 57
    .line 58
    invoke-direct {p1, p2}, LR3/P;-><init>(LJ3/E;)V

    .line 59
    .line 60
    .line 61
    iput-object p1, p0, LR3/I;->c:LR3/P;

    .line 62
    .line 63
    const-wide/high16 p1, -0x8000000000000000L

    .line 64
    .line 65
    iput-wide p1, p0, LR3/I;->t:J

    .line 66
    .line 67
    iput-wide p1, p0, LR3/I;->v:J

    .line 68
    .line 69
    iput-wide p1, p0, LR3/I;->w:J

    .line 70
    .line 71
    const/4 p3, 0x1

    .line 72
    iput-boolean p3, p0, LR3/I;->A:Z

    .line 73
    .line 74
    iput-boolean p3, p0, LR3/I;->z:Z

    .line 75
    .line 76
    iput-boolean p3, p0, LR3/I;->F:Z

    .line 77
    .line 78
    iput-wide p1, p0, LR3/I;->u:J

    .line 79
    .line 80
    const/4 p1, -0x1

    .line 81
    iput p1, p0, LR3/I;->x:I

    .line 82
    .line 83
    return-void
.end method


# virtual methods
.method public final declared-synchronized A(JZ)Z
    .locals 10

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    monitor-enter p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_5

    .line 3
    const/4 v0, 0x0

    .line 4
    :try_start_1
    iput v0, p0, LR3/I;->s:I

    .line 5
    .line 6
    iget-object v1, p0, LR3/I;->a:LR3/H;

    .line 7
    .line 8
    iget-object v2, v1, LR3/H;->d:LR3/H$a;

    .line 9
    .line 10
    iput-object v2, v1, LR3/H;->e:LR3/H$a;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_7

    .line 11
    .line 12
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_6

    .line 13
    :try_start_3
    invoke-virtual {p0, v0}, LR3/I;->q(I)I

    .line 14
    .line 15
    .line 16
    move-result v4

    .line 17
    iget-wide v1, p0, LR3/I;->u:J
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 18
    .line 19
    const-wide/high16 v5, -0x8000000000000000L

    .line 20
    .line 21
    cmp-long v3, v1, v5

    .line 22
    .line 23
    if-eqz v3, :cond_0

    .line 24
    .line 25
    :try_start_4
    iget-wide v5, p0, LR3/I;->w:J

    .line 26
    .line 27
    invoke-static {v5, v6, v1, v2}, Ljava/lang/Math;->min(JJ)J

    .line 28
    .line 29
    .line 30
    move-result-wide v1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 31
    goto :goto_0

    .line 32
    :catchall_0
    move-exception v0

    .line 33
    move-object p1, v0

    .line 34
    move-object v3, p0

    .line 35
    goto/16 :goto_7

    .line 36
    .line 37
    :cond_0
    :try_start_5
    iget-wide v1, p0, LR3/I;->w:J
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 38
    .line 39
    :goto_0
    :try_start_6
    iget v3, p0, LR3/I;->s:I
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_5

    .line 40
    .line 41
    :try_start_7
    iget v5, p0, LR3/I;->p:I
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_4

    .line 42
    .line 43
    const/4 v9, 0x1

    .line 44
    if-eq v3, v5, :cond_1

    .line 45
    .line 46
    move v6, v9

    .line 47
    goto :goto_1

    .line 48
    :cond_1
    move v6, v0

    .line 49
    :goto_1
    if-eqz v6, :cond_2

    .line 50
    .line 51
    :try_start_8
    iget-object v6, p0, LR3/I;->n:[J

    .line 52
    .line 53
    aget-wide v6, v6, v4

    .line 54
    .line 55
    cmp-long v6, p1, v6

    .line 56
    .line 57
    if-ltz v6, :cond_2

    .line 58
    .line 59
    cmp-long v1, p1, v1

    .line 60
    .line 61
    if-lez v1, :cond_3

    .line 62
    .line 63
    if-nez p3, :cond_3

    .line 64
    .line 65
    :cond_2
    move-object v3, p0

    .line 66
    goto :goto_5

    .line 67
    :cond_3
    iget-boolean v1, p0, LR3/I;->F:Z
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_3

    .line 68
    .line 69
    if-eqz v1, :cond_4

    .line 70
    .line 71
    sub-int/2addr v5, v3

    .line 72
    move-object v3, p0

    .line 73
    move-wide v6, p1

    .line 74
    move v8, p3

    .line 75
    :try_start_9
    invoke-virtual/range {v3 .. v8}, LR3/I;->l(IIJZ)I

    .line 76
    .line 77
    .line 78
    move-result p0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_1

    .line 79
    move-object p1, v3

    .line 80
    move-object v3, p1

    .line 81
    goto :goto_3

    .line 82
    :catchall_1
    move-exception v0

    .line 83
    move-object p1, v3

    .line 84
    :goto_2
    move-object p0, v0

    .line 85
    move-object p1, p0

    .line 86
    goto :goto_7

    .line 87
    :cond_4
    move-wide v6, p1

    .line 88
    move-object p1, p0

    .line 89
    sub-int/2addr v5, v3

    .line 90
    const/4 v8, 0x1

    .line 91
    move-object v3, p1

    .line 92
    :try_start_a
    invoke-virtual/range {v3 .. v8}, LR3/I;->m(IIJZ)I

    .line 93
    .line 94
    .line 95
    move-result p0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_2

    .line 96
    :goto_3
    const/4 p1, -0x1

    .line 97
    if-ne p0, p1, :cond_5

    .line 98
    .line 99
    monitor-exit v3

    .line 100
    return v0

    .line 101
    :cond_5
    :try_start_b
    iput-wide v6, v3, LR3/I;->t:J

    .line 102
    .line 103
    iget p1, v3, LR3/I;->s:I

    .line 104
    .line 105
    add-int/2addr p1, p0

    .line 106
    iput p1, v3, LR3/I;->s:I
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_2

    .line 107
    .line 108
    monitor-exit v3

    .line 109
    return v9

    .line 110
    :catchall_2
    move-exception v0

    .line 111
    :goto_4
    move-object p1, v0

    .line 112
    goto :goto_7

    .line 113
    :catchall_3
    move-exception v0

    .line 114
    move-object v3, p0

    .line 115
    goto :goto_4

    .line 116
    :goto_5
    monitor-exit v3

    .line 117
    return v0

    .line 118
    :catchall_4
    move-exception v0

    .line 119
    move-object v3, p0

    .line 120
    goto :goto_2

    .line 121
    :catchall_5
    move-exception v0

    .line 122
    move-object v3, p0

    .line 123
    goto :goto_2

    .line 124
    :catchall_6
    move-exception v0

    .line 125
    move-object v3, p0

    .line 126
    goto :goto_2

    .line 127
    :catchall_7
    move-exception v0

    .line 128
    move-object v3, p0

    .line 129
    :goto_6
    move-object p0, v0

    .line 130
    :try_start_c
    monitor-exit v3
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_9

    .line 131
    :try_start_d
    throw p0
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_8

    .line 132
    :catchall_8
    move-exception v0

    .line 133
    goto :goto_2

    .line 134
    :catchall_9
    move-exception v0

    .line 135
    goto :goto_6

    .line 136
    :goto_7
    :try_start_e
    monitor-exit v3
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_2

    .line 137
    throw p1
.end method

.method public final declared-synchronized B(J)V
    .locals 8

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, LR3/I;->u:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 3
    .line 4
    cmp-long v0, p1, v0

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    monitor-exit p0

    .line 9
    return-void

    .line 10
    :cond_0
    const-wide/high16 v0, -0x8000000000000000L

    .line 11
    .line 12
    cmp-long v0, p1, v0

    .line 13
    .line 14
    const/4 v1, -0x1

    .line 15
    if-nez v0, :cond_1

    .line 16
    .line 17
    :try_start_1
    iput v1, p0, LR3/I;->x:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 18
    .line 19
    monitor-exit p0

    .line 20
    return-void

    .line 21
    :catchall_0
    move-exception v0

    .line 22
    move-object p1, v0

    .line 23
    move-object v2, p0

    .line 24
    goto :goto_3

    .line 25
    :cond_1
    :try_start_2
    iget-wide v2, p0, LR3/I;->w:J

    .line 26
    .line 27
    cmp-long v0, p1, v2

    .line 28
    .line 29
    if-gtz v0, :cond_2

    .line 30
    .line 31
    iget v3, p0, LR3/I;->r:I

    .line 32
    .line 33
    iget v4, p0, LR3/I;->p:I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 34
    .line 35
    const/4 v7, 0x0

    .line 36
    move-object v2, p0

    .line 37
    move-wide v5, p1

    .line 38
    :try_start_3
    invoke-virtual/range {v2 .. v7}, LR3/I;->l(IIJZ)I

    .line 39
    .line 40
    .line 41
    move-result p0

    .line 42
    goto :goto_1

    .line 43
    :catchall_1
    move-exception v0

    .line 44
    :goto_0
    move-object p1, v0

    .line 45
    goto :goto_3

    .line 46
    :catchall_2
    move-exception v0

    .line 47
    move-object v2, p0

    .line 48
    goto :goto_0

    .line 49
    :cond_2
    move-object v2, p0

    .line 50
    move-wide v5, p1

    .line 51
    move p0, v1

    .line 52
    :goto_1
    if-ne p0, v1, :cond_3

    .line 53
    .line 54
    goto :goto_2

    .line 55
    :cond_3
    iget p1, v2, LR3/I;->q:I

    .line 56
    .line 57
    add-int v1, p1, p0

    .line 58
    .line 59
    :goto_2
    iput v1, v2, LR3/I;->x:I

    .line 60
    .line 61
    iput-wide v5, v2, LR3/I;->u:J
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 62
    .line 63
    monitor-exit v2

    .line 64
    return-void

    .line 65
    :goto_3
    :try_start_4
    monitor-exit v2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 66
    throw p1
.end method

.method public final declared-synchronized C(I)V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    if-ltz p1, :cond_0

    .line 3
    .line 4
    :try_start_0
    iget v0, p0, LR3/I;->s:I

    .line 5
    .line 6
    add-int/2addr v0, p1

    .line 7
    iget v1, p0, LR3/I;->p:I

    .line 8
    .line 9
    if-gt v0, v1, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    goto :goto_0

    .line 13
    :catchall_0
    move-exception p1

    .line 14
    goto :goto_1

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    :goto_0
    invoke-static {v0}, LF3/m;->n(Z)V

    .line 17
    .line 18
    .line 19
    iget v0, p0, LR3/I;->s:I

    .line 20
    .line 21
    add-int/2addr v0, p1

    .line 22
    iput v0, p0, LR3/I;->s:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    .line 24
    monitor-exit p0

    .line 25
    return-void

    .line 26
    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 27
    throw p1
.end method

.method public final c(Lz3/m;IZ)I
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object p0, p0, LR3/I;->a:LR3/H;

    .line 2
    .line 3
    invoke-virtual {p0, p2}, LR3/H;->b(I)I

    .line 4
    .line 5
    .line 6
    move-result p2

    .line 7
    iget-object v0, p0, LR3/H;->f:LR3/H$a;

    .line 8
    .line 9
    iget-object v1, v0, LR3/H$a;->c:LV3/a;

    .line 10
    .line 11
    iget-object v2, v1, LV3/a;->a:[B

    .line 12
    .line 13
    iget-wide v3, p0, LR3/H;->g:J

    .line 14
    .line 15
    iget-wide v5, v0, LR3/H$a;->a:J

    .line 16
    .line 17
    sub-long/2addr v3, v5

    .line 18
    long-to-int v0, v3

    .line 19
    iget v1, v1, LV3/a;->b:I

    .line 20
    .line 21
    add-int/2addr v0, v1

    .line 22
    invoke-interface {p1, v2, v0, p2}, Lz3/m;->read([BII)I

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    const/4 p2, -0x1

    .line 27
    if-ne p1, p2, :cond_1

    .line 28
    .line 29
    if-eqz p3, :cond_0

    .line 30
    .line 31
    return p2

    .line 32
    :cond_0
    new-instance p0, Ljava/io/EOFException;

    .line 33
    .line 34
    invoke-direct {p0}, Ljava/io/EOFException;-><init>()V

    .line 35
    .line 36
    .line 37
    throw p0

    .line 38
    :cond_1
    iget-wide p2, p0, LR3/H;->g:J

    .line 39
    .line 40
    int-to-long v0, p1

    .line 41
    add-long/2addr p2, v0

    .line 42
    iput-wide p2, p0, LR3/H;->g:J

    .line 43
    .line 44
    iget-object v0, p0, LR3/H;->f:LR3/H$a;

    .line 45
    .line 46
    iget-wide v1, v0, LR3/H$a;->b:J

    .line 47
    .line 48
    cmp-long p2, p2, v1

    .line 49
    .line 50
    if-nez p2, :cond_2

    .line 51
    .line 52
    iget-object p2, v0, LR3/H$a;->d:LR3/H$a;

    .line 53
    .line 54
    iput-object p2, p0, LR3/H;->f:LR3/H$a;

    .line 55
    .line 56
    :cond_2
    return p1
.end method

.method public final d(LC3/K;II)V
    .locals 8

    .line 1
    :cond_0
    :goto_0
    iget-object p3, p0, LR3/I;->a:LR3/H;

    .line 2
    .line 3
    if-lez p2, :cond_1

    .line 4
    .line 5
    invoke-virtual {p3, p2}, LR3/H;->b(I)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    iget-object v1, p3, LR3/H;->f:LR3/H$a;

    .line 10
    .line 11
    iget-object v2, v1, LR3/H$a;->c:LV3/a;

    .line 12
    .line 13
    iget-object v3, v2, LV3/a;->a:[B

    .line 14
    .line 15
    iget-wide v4, p3, LR3/H;->g:J

    .line 16
    .line 17
    iget-wide v6, v1, LR3/H$a;->a:J

    .line 18
    .line 19
    sub-long/2addr v4, v6

    .line 20
    long-to-int v1, v4

    .line 21
    iget v2, v2, LV3/a;->b:I

    .line 22
    .line 23
    add-int/2addr v1, v2

    .line 24
    invoke-virtual {p1, v3, v1, v0}, LC3/K;->k([BII)V

    .line 25
    .line 26
    .line 27
    sub-int/2addr p2, v0

    .line 28
    iget-wide v1, p3, LR3/H;->g:J

    .line 29
    .line 30
    int-to-long v3, v0

    .line 31
    add-long/2addr v1, v3

    .line 32
    iput-wide v1, p3, LR3/H;->g:J

    .line 33
    .line 34
    iget-object v0, p3, LR3/H;->f:LR3/H$a;

    .line 35
    .line 36
    iget-wide v3, v0, LR3/H$a;->b:J

    .line 37
    .line 38
    cmp-long v1, v1, v3

    .line 39
    .line 40
    if-nez v1, :cond_0

    .line 41
    .line 42
    iget-object v0, v0, LR3/H$a;->d:LR3/H$a;

    .line 43
    .line 44
    iput-object v0, p3, LR3/H;->f:LR3/H$a;

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_1
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 48
    .line 49
    .line 50
    return-void
.end method

.method public e(JIIILZ3/M$a;)V
    .locals 16

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move/from16 v0, p4

    .line 4
    .line 5
    iget-boolean v2, v1, LR3/I;->B:Z

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    iget-object v2, v1, LR3/I;->C:Lz3/r;

    .line 10
    .line 11
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v1, v2}, LR3/I;->f(Lz3/r;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    and-int/lit8 v2, p3, 0x1

    .line 18
    .line 19
    const/4 v3, 0x0

    .line 20
    const/4 v4, 0x1

    .line 21
    if-eqz v2, :cond_1

    .line 22
    .line 23
    move v5, v4

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    move v5, v3

    .line 26
    :goto_0
    iget-boolean v6, v1, LR3/I;->z:Z

    .line 27
    .line 28
    if-eqz v6, :cond_3

    .line 29
    .line 30
    if-nez v5, :cond_2

    .line 31
    .line 32
    goto/16 :goto_6

    .line 33
    .line 34
    :cond_2
    iput-boolean v3, v1, LR3/I;->z:Z

    .line 35
    .line 36
    :cond_3
    iget-wide v6, v1, LR3/I;->H:J

    .line 37
    .line 38
    add-long v6, p1, v6

    .line 39
    .line 40
    iget-boolean v8, v1, LR3/I;->F:Z

    .line 41
    .line 42
    if-eqz v8, :cond_6

    .line 43
    .line 44
    iget-wide v8, v1, LR3/I;->t:J

    .line 45
    .line 46
    cmp-long v8, v6, v8

    .line 47
    .line 48
    if-gez v8, :cond_4

    .line 49
    .line 50
    goto/16 :goto_6

    .line 51
    .line 52
    :cond_4
    if-nez v2, :cond_6

    .line 53
    .line 54
    iget-boolean v2, v1, LR3/I;->G:Z

    .line 55
    .line 56
    if-nez v2, :cond_5

    .line 57
    .line 58
    new-instance v2, Ljava/lang/StringBuilder;

    .line 59
    .line 60
    const-string v8, "Overriding unexpected non-sync sample for format: "

    .line 61
    .line 62
    invoke-direct {v2, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    iget-object v8, v1, LR3/I;->D:Lz3/r;

    .line 66
    .line 67
    invoke-virtual {v2, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    invoke-static {v2}, LC3/x;->g(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    iput-boolean v4, v1, LR3/I;->G:Z

    .line 78
    .line 79
    :cond_5
    or-int/lit8 v2, p3, 0x1

    .line 80
    .line 81
    goto :goto_1

    .line 82
    :cond_6
    move/from16 v2, p3

    .line 83
    .line 84
    :goto_1
    iget-boolean v8, v1, LR3/I;->I:Z

    .line 85
    .line 86
    const/4 v9, -0x1

    .line 87
    if-eqz v8, :cond_e

    .line 88
    .line 89
    if-eqz v5, :cond_d

    .line 90
    .line 91
    monitor-enter p0

    .line 92
    :try_start_0
    iget v5, v1, LR3/I;->p:I

    .line 93
    .line 94
    if-nez v5, :cond_8

    .line 95
    .line 96
    iget-wide v10, v1, LR3/I;->v:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 97
    .line 98
    cmp-long v5, v6, v10

    .line 99
    .line 100
    if-lez v5, :cond_7

    .line 101
    .line 102
    move v5, v4

    .line 103
    goto :goto_2

    .line 104
    :cond_7
    move v5, v3

    .line 105
    :goto_2
    monitor-exit p0

    .line 106
    goto :goto_4

    .line 107
    :catchall_0
    move-exception v0

    .line 108
    goto :goto_5

    .line 109
    :cond_8
    :try_start_1
    monitor-enter p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 110
    :try_start_2
    iget-wide v10, v1, LR3/I;->v:J

    .line 111
    .line 112
    iget v5, v1, LR3/I;->s:I

    .line 113
    .line 114
    invoke-virtual {v1, v5}, LR3/I;->o(I)J

    .line 115
    .line 116
    .line 117
    move-result-wide v12

    .line 118
    invoke-static {v10, v11, v12, v13}, Ljava/lang/Math;->max(JJ)J

    .line 119
    .line 120
    .line 121
    move-result-wide v10
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 122
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 123
    cmp-long v5, v10, v6

    .line 124
    .line 125
    if-ltz v5, :cond_9

    .line 126
    .line 127
    monitor-exit p0

    .line 128
    move v5, v3

    .line 129
    goto :goto_4

    .line 130
    :cond_9
    :try_start_4
    iget v5, v1, LR3/I;->p:I

    .line 131
    .line 132
    add-int/lit8 v8, v5, -0x1

    .line 133
    .line 134
    invoke-virtual {v1, v8}, LR3/I;->q(I)I

    .line 135
    .line 136
    .line 137
    move-result v8

    .line 138
    :cond_a
    :goto_3
    iget v10, v1, LR3/I;->s:I

    .line 139
    .line 140
    if-le v5, v10, :cond_b

    .line 141
    .line 142
    iget-object v10, v1, LR3/I;->n:[J

    .line 143
    .line 144
    aget-wide v10, v10, v8

    .line 145
    .line 146
    cmp-long v10, v10, v6

    .line 147
    .line 148
    if-ltz v10, :cond_b

    .line 149
    .line 150
    add-int/lit8 v5, v5, -0x1

    .line 151
    .line 152
    add-int/lit8 v8, v8, -0x1

    .line 153
    .line 154
    if-ne v8, v9, :cond_a

    .line 155
    .line 156
    iget v8, v1, LR3/I;->i:I

    .line 157
    .line 158
    sub-int/2addr v8, v4

    .line 159
    goto :goto_3

    .line 160
    :cond_b
    iget v8, v1, LR3/I;->q:I

    .line 161
    .line 162
    add-int/2addr v8, v5

    .line 163
    invoke-virtual {v1, v8}, LR3/I;->k(I)J
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 164
    .line 165
    .line 166
    monitor-exit p0

    .line 167
    move v5, v4

    .line 168
    :goto_4
    if-nez v5, :cond_c

    .line 169
    .line 170
    goto :goto_6

    .line 171
    :cond_c
    iput-boolean v3, v1, LR3/I;->I:Z

    .line 172
    .line 173
    goto :goto_7

    .line 174
    :catchall_1
    move-exception v0

    .line 175
    :try_start_5
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 176
    :try_start_6
    throw v0

    .line 177
    :goto_5
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 178
    throw v0

    .line 179
    :cond_d
    :goto_6
    return-void

    .line 180
    :cond_e
    :goto_7
    iget-object v5, v1, LR3/I;->a:LR3/H;

    .line 181
    .line 182
    iget-wide v10, v5, LR3/H;->g:J

    .line 183
    .line 184
    int-to-long v12, v0

    .line 185
    sub-long/2addr v10, v12

    .line 186
    move/from16 v5, p5

    .line 187
    .line 188
    int-to-long v12, v5

    .line 189
    sub-long/2addr v10, v12

    .line 190
    monitor-enter p0

    .line 191
    :try_start_7
    iget v5, v1, LR3/I;->p:I

    .line 192
    .line 193
    if-lez v5, :cond_10

    .line 194
    .line 195
    sub-int/2addr v5, v4

    .line 196
    invoke-virtual {v1, v5}, LR3/I;->q(I)I

    .line 197
    .line 198
    .line 199
    move-result v5

    .line 200
    iget-object v8, v1, LR3/I;->k:[J

    .line 201
    .line 202
    aget-wide v12, v8, v5

    .line 203
    .line 204
    iget-object v8, v1, LR3/I;->l:[I

    .line 205
    .line 206
    aget v5, v8, v5

    .line 207
    .line 208
    int-to-long v14, v5

    .line 209
    add-long/2addr v12, v14

    .line 210
    cmp-long v5, v12, v10

    .line 211
    .line 212
    if-gtz v5, :cond_f

    .line 213
    .line 214
    move v5, v4

    .line 215
    goto :goto_8

    .line 216
    :cond_f
    move v5, v3

    .line 217
    :goto_8
    invoke-static {v5}, LF3/m;->n(Z)V

    .line 218
    .line 219
    .line 220
    goto :goto_9

    .line 221
    :catchall_2
    move-exception v0

    .line 222
    goto/16 :goto_f

    .line 223
    .line 224
    :cond_10
    :goto_9
    const/high16 v5, 0x20000000

    .line 225
    .line 226
    and-int/2addr v5, v2

    .line 227
    if-eqz v5, :cond_11

    .line 228
    .line 229
    move v5, v4

    .line 230
    goto :goto_a

    .line 231
    :cond_11
    move v5, v3

    .line 232
    :goto_a
    iput-boolean v5, v1, LR3/I;->y:Z

    .line 233
    .line 234
    iget-wide v12, v1, LR3/I;->w:J

    .line 235
    .line 236
    invoke-static {v12, v13, v6, v7}, Ljava/lang/Math;->max(JJ)J

    .line 237
    .line 238
    .line 239
    move-result-wide v12

    .line 240
    iput-wide v12, v1, LR3/I;->w:J

    .line 241
    .line 242
    iget-wide v12, v1, LR3/I;->u:J

    .line 243
    .line 244
    const-wide/high16 v14, -0x8000000000000000L

    .line 245
    .line 246
    cmp-long v5, v12, v14

    .line 247
    .line 248
    if-eqz v5, :cond_12

    .line 249
    .line 250
    iget v5, v1, LR3/I;->x:I

    .line 251
    .line 252
    if-ne v5, v9, :cond_12

    .line 253
    .line 254
    cmp-long v5, v6, v12

    .line 255
    .line 256
    if-ltz v5, :cond_12

    .line 257
    .line 258
    iget v5, v1, LR3/I;->q:I

    .line 259
    .line 260
    iget v8, v1, LR3/I;->p:I

    .line 261
    .line 262
    add-int/2addr v5, v8

    .line 263
    iput v5, v1, LR3/I;->x:I

    .line 264
    .line 265
    :cond_12
    iget v5, v1, LR3/I;->p:I

    .line 266
    .line 267
    invoke-virtual {v1, v5}, LR3/I;->q(I)I

    .line 268
    .line 269
    .line 270
    move-result v5

    .line 271
    iget-object v8, v1, LR3/I;->n:[J

    .line 272
    .line 273
    aput-wide v6, v8, v5

    .line 274
    .line 275
    iget-object v6, v1, LR3/I;->k:[J

    .line 276
    .line 277
    aput-wide v10, v6, v5

    .line 278
    .line 279
    iget-object v6, v1, LR3/I;->l:[I

    .line 280
    .line 281
    aput v0, v6, v5

    .line 282
    .line 283
    iget-object v0, v1, LR3/I;->m:[I

    .line 284
    .line 285
    aput v2, v0, v5

    .line 286
    .line 287
    iget-object v0, v1, LR3/I;->o:[LZ3/M$a;

    .line 288
    .line 289
    aput-object p6, v0, v5

    .line 290
    .line 291
    iget-object v0, v1, LR3/I;->j:[J

    .line 292
    .line 293
    iget-wide v6, v1, LR3/I;->E:J

    .line 294
    .line 295
    aput-wide v6, v0, v5

    .line 296
    .line 297
    iget-object v0, v1, LR3/I;->c:LR3/P;

    .line 298
    .line 299
    iget-object v0, v0, LR3/P;->b:Landroid/util/SparseArray;

    .line 300
    .line 301
    invoke-virtual {v0}, Landroid/util/SparseArray;->size()I

    .line 302
    .line 303
    .line 304
    move-result v0

    .line 305
    if-nez v0, :cond_13

    .line 306
    .line 307
    move v0, v4

    .line 308
    goto :goto_b

    .line 309
    :cond_13
    move v0, v3

    .line 310
    :goto_b
    if-nez v0, :cond_14

    .line 311
    .line 312
    iget-object v0, v1, LR3/I;->c:LR3/P;

    .line 313
    .line 314
    iget-object v0, v0, LR3/P;->b:Landroid/util/SparseArray;

    .line 315
    .line 316
    invoke-virtual {v0}, Landroid/util/SparseArray;->size()I

    .line 317
    .line 318
    .line 319
    move-result v2

    .line 320
    sub-int/2addr v2, v4

    .line 321
    invoke-virtual {v0, v2}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 322
    .line 323
    .line 324
    move-result-object v0

    .line 325
    check-cast v0, LR3/I$b;

    .line 326
    .line 327
    iget-object v0, v0, LR3/I$b;->a:Lz3/r;

    .line 328
    .line 329
    iget-object v2, v1, LR3/I;->D:Lz3/r;

    .line 330
    .line 331
    invoke-virtual {v0, v2}, Lz3/r;->equals(Ljava/lang/Object;)Z

    .line 332
    .line 333
    .line 334
    move-result v0

    .line 335
    if-nez v0, :cond_1a

    .line 336
    .line 337
    :cond_14
    iget-object v0, v1, LR3/I;->D:Lz3/r;

    .line 338
    .line 339
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 340
    .line 341
    .line 342
    iget-object v2, v1, LR3/I;->d:Landroidx/media3/exoplayer/drm/k;

    .line 343
    .line 344
    if-eqz v2, :cond_15

    .line 345
    .line 346
    iget-object v5, v1, LR3/I;->e:Landroidx/media3/exoplayer/drm/j$a;

    .line 347
    .line 348
    invoke-interface {v2, v5, v0}, Landroidx/media3/exoplayer/drm/k;->c(Landroidx/media3/exoplayer/drm/j$a;Lz3/r;)Landroidx/media3/exoplayer/drm/k$b;

    .line 349
    .line 350
    .line 351
    move-result-object v2

    .line 352
    goto :goto_c

    .line 353
    :cond_15
    sget-object v2, Landroidx/media3/exoplayer/drm/k$b;->r:LJ3/G;

    .line 354
    .line 355
    :goto_c
    iget-object v5, v1, LR3/I;->c:LR3/P;

    .line 356
    .line 357
    iget v6, v1, LR3/I;->q:I

    .line 358
    .line 359
    iget v7, v1, LR3/I;->p:I

    .line 360
    .line 361
    add-int/2addr v6, v7

    .line 362
    new-instance v7, LR3/I$b;

    .line 363
    .line 364
    invoke-direct {v7, v0, v2}, LR3/I$b;-><init>(Lz3/r;Landroidx/media3/exoplayer/drm/k$b;)V

    .line 365
    .line 366
    .line 367
    iget v0, v5, LR3/P;->a:I

    .line 368
    .line 369
    iget-object v2, v5, LR3/P;->b:Landroid/util/SparseArray;

    .line 370
    .line 371
    if-ne v0, v9, :cond_17

    .line 372
    .line 373
    invoke-virtual {v2}, Landroid/util/SparseArray;->size()I

    .line 374
    .line 375
    .line 376
    move-result v0

    .line 377
    if-nez v0, :cond_16

    .line 378
    .line 379
    move v0, v4

    .line 380
    goto :goto_d

    .line 381
    :cond_16
    move v0, v3

    .line 382
    :goto_d
    invoke-static {v0}, LF3/m;->y(Z)V

    .line 383
    .line 384
    .line 385
    iput v3, v5, LR3/P;->a:I

    .line 386
    .line 387
    :cond_17
    invoke-virtual {v2}, Landroid/util/SparseArray;->size()I

    .line 388
    .line 389
    .line 390
    move-result v0

    .line 391
    if-lez v0, :cond_19

    .line 392
    .line 393
    invoke-virtual {v2}, Landroid/util/SparseArray;->size()I

    .line 394
    .line 395
    .line 396
    move-result v0

    .line 397
    sub-int/2addr v0, v4

    .line 398
    invoke-virtual {v2, v0}, Landroid/util/SparseArray;->keyAt(I)I

    .line 399
    .line 400
    .line 401
    move-result v0

    .line 402
    if-lt v6, v0, :cond_18

    .line 403
    .line 404
    move v8, v4

    .line 405
    goto :goto_e

    .line 406
    :cond_18
    move v8, v3

    .line 407
    :goto_e
    invoke-static {v8}, LF3/m;->n(Z)V

    .line 408
    .line 409
    .line 410
    if-ne v0, v6, :cond_19

    .line 411
    .line 412
    invoke-virtual {v2}, Landroid/util/SparseArray;->size()I

    .line 413
    .line 414
    .line 415
    move-result v0

    .line 416
    sub-int/2addr v0, v4

    .line 417
    invoke-virtual {v2, v0}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 418
    .line 419
    .line 420
    move-result-object v0

    .line 421
    iget-object v5, v5, LR3/P;->c:LJ3/E;

    .line 422
    .line 423
    invoke-virtual {v5, v0}, LJ3/E;->accept(Ljava/lang/Object;)V

    .line 424
    .line 425
    .line 426
    :cond_19
    invoke-virtual {v2, v6, v7}, Landroid/util/SparseArray;->append(ILjava/lang/Object;)V

    .line 427
    .line 428
    .line 429
    :cond_1a
    iget v0, v1, LR3/I;->p:I

    .line 430
    .line 431
    add-int/2addr v0, v4

    .line 432
    iput v0, v1, LR3/I;->p:I

    .line 433
    .line 434
    iget v2, v1, LR3/I;->i:I

    .line 435
    .line 436
    if-ne v0, v2, :cond_1b

    .line 437
    .line 438
    add-int/lit16 v0, v2, 0x3e8

    .line 439
    .line 440
    new-array v4, v0, [J

    .line 441
    .line 442
    new-array v5, v0, [J

    .line 443
    .line 444
    new-array v6, v0, [J

    .line 445
    .line 446
    new-array v7, v0, [I

    .line 447
    .line 448
    new-array v8, v0, [I

    .line 449
    .line 450
    new-array v9, v0, [LZ3/M$a;

    .line 451
    .line 452
    iget v10, v1, LR3/I;->r:I

    .line 453
    .line 454
    sub-int/2addr v2, v10

    .line 455
    iget-object v11, v1, LR3/I;->k:[J

    .line 456
    .line 457
    invoke-static {v11, v10, v5, v3, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 458
    .line 459
    .line 460
    iget-object v10, v1, LR3/I;->n:[J

    .line 461
    .line 462
    iget v11, v1, LR3/I;->r:I

    .line 463
    .line 464
    invoke-static {v10, v11, v6, v3, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 465
    .line 466
    .line 467
    iget-object v10, v1, LR3/I;->m:[I

    .line 468
    .line 469
    iget v11, v1, LR3/I;->r:I

    .line 470
    .line 471
    invoke-static {v10, v11, v7, v3, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 472
    .line 473
    .line 474
    iget-object v10, v1, LR3/I;->l:[I

    .line 475
    .line 476
    iget v11, v1, LR3/I;->r:I

    .line 477
    .line 478
    invoke-static {v10, v11, v8, v3, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 479
    .line 480
    .line 481
    iget-object v10, v1, LR3/I;->o:[LZ3/M$a;

    .line 482
    .line 483
    iget v11, v1, LR3/I;->r:I

    .line 484
    .line 485
    invoke-static {v10, v11, v9, v3, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 486
    .line 487
    .line 488
    iget-object v10, v1, LR3/I;->j:[J

    .line 489
    .line 490
    iget v11, v1, LR3/I;->r:I

    .line 491
    .line 492
    invoke-static {v10, v11, v4, v3, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 493
    .line 494
    .line 495
    iget v10, v1, LR3/I;->r:I

    .line 496
    .line 497
    iget-object v11, v1, LR3/I;->k:[J

    .line 498
    .line 499
    invoke-static {v11, v3, v5, v2, v10}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 500
    .line 501
    .line 502
    iget-object v11, v1, LR3/I;->n:[J

    .line 503
    .line 504
    invoke-static {v11, v3, v6, v2, v10}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 505
    .line 506
    .line 507
    iget-object v11, v1, LR3/I;->m:[I

    .line 508
    .line 509
    invoke-static {v11, v3, v7, v2, v10}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 510
    .line 511
    .line 512
    iget-object v11, v1, LR3/I;->l:[I

    .line 513
    .line 514
    invoke-static {v11, v3, v8, v2, v10}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 515
    .line 516
    .line 517
    iget-object v11, v1, LR3/I;->o:[LZ3/M$a;

    .line 518
    .line 519
    invoke-static {v11, v3, v9, v2, v10}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 520
    .line 521
    .line 522
    iget-object v11, v1, LR3/I;->j:[J

    .line 523
    .line 524
    invoke-static {v11, v3, v4, v2, v10}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 525
    .line 526
    .line 527
    iput-object v5, v1, LR3/I;->k:[J

    .line 528
    .line 529
    iput-object v6, v1, LR3/I;->n:[J

    .line 530
    .line 531
    iput-object v7, v1, LR3/I;->m:[I

    .line 532
    .line 533
    iput-object v8, v1, LR3/I;->l:[I

    .line 534
    .line 535
    iput-object v9, v1, LR3/I;->o:[LZ3/M$a;

    .line 536
    .line 537
    iput-object v4, v1, LR3/I;->j:[J

    .line 538
    .line 539
    iput v3, v1, LR3/I;->r:I

    .line 540
    .line 541
    iput v0, v1, LR3/I;->i:I
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    .line 542
    .line 543
    :cond_1b
    monitor-exit p0

    .line 544
    return-void

    .line 545
    :goto_f
    :try_start_8
    monitor-exit p0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    .line 546
    throw v0
.end method

.method public final f(Lz3/r;)V
    .locals 5

    .line 1
    invoke-virtual {p0, p1}, LR3/I;->n(Lz3/r;)Lz3/r;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    iput-boolean v1, p0, LR3/I;->B:Z

    .line 7
    .line 8
    iput-object p1, p0, LR3/I;->C:Lz3/r;

    .line 9
    .line 10
    const-string p1, "keeping accessibility channel "

    .line 11
    .line 12
    monitor-enter p0

    .line 13
    :try_start_0
    iput-boolean v1, p0, LR3/I;->A:Z

    .line 14
    .line 15
    iget-object v2, p0, LR3/I;->D:Lz3/r;

    .line 16
    .line 17
    invoke-static {v0, v2}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    if-eqz v2, :cond_0

    .line 22
    .line 23
    monitor-exit p0

    .line 24
    goto/16 :goto_3

    .line 25
    .line 26
    :cond_0
    :try_start_1
    iget-object v2, p0, LR3/I;->c:LR3/P;

    .line 27
    .line 28
    iget-object v2, v2, LR3/P;->b:Landroid/util/SparseArray;

    .line 29
    .line 30
    invoke-virtual {v2}, Landroid/util/SparseArray;->size()I

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    const/4 v3, 0x1

    .line 35
    if-nez v2, :cond_1

    .line 36
    .line 37
    move v2, v3

    .line 38
    goto :goto_0

    .line 39
    :cond_1
    move v2, v1

    .line 40
    :goto_0
    if-nez v2, :cond_2

    .line 41
    .line 42
    iget-object v2, p0, LR3/I;->c:LR3/P;

    .line 43
    .line 44
    iget-object v2, v2, LR3/P;->b:Landroid/util/SparseArray;

    .line 45
    .line 46
    invoke-virtual {v2}, Landroid/util/SparseArray;->size()I

    .line 47
    .line 48
    .line 49
    move-result v4

    .line 50
    sub-int/2addr v4, v3

    .line 51
    invoke-virtual {v2, v4}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    check-cast v2, LR3/I$b;

    .line 56
    .line 57
    iget-object v2, v2, LR3/I$b;->a:Lz3/r;

    .line 58
    .line 59
    invoke-virtual {v2, v0}, Lz3/r;->equals(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v2

    .line 63
    if-eqz v2, :cond_2

    .line 64
    .line 65
    iget-object p1, p0, LR3/I;->c:LR3/P;

    .line 66
    .line 67
    iget-object p1, p1, LR3/P;->b:Landroid/util/SparseArray;

    .line 68
    .line 69
    invoke-virtual {p1}, Landroid/util/SparseArray;->size()I

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    sub-int/2addr v0, v3

    .line 74
    invoke-virtual {p1, v0}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    check-cast p1, LR3/I$b;

    .line 79
    .line 80
    iget-object p1, p1, LR3/I$b;->a:Lz3/r;

    .line 81
    .line 82
    iput-object p1, p0, LR3/I;->D:Lz3/r;

    .line 83
    .line 84
    goto :goto_1

    .line 85
    :catchall_0
    move-exception p1

    .line 86
    goto :goto_4

    .line 87
    :cond_2
    iget v2, v0, Lz3/r;->L:I

    .line 88
    .line 89
    const/4 v4, -0x1

    .line 90
    if-ne v2, v4, :cond_3

    .line 91
    .line 92
    iget-object v2, p0, LR3/I;->D:Lz3/r;

    .line 93
    .line 94
    if-eqz v2, :cond_3

    .line 95
    .line 96
    iget v2, v2, Lz3/r;->L:I

    .line 97
    .line 98
    if-eq v2, v4, :cond_3

    .line 99
    .line 100
    new-instance v2, Ljava/lang/StringBuilder;

    .line 101
    .line 102
    invoke-direct {v2, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    iget-object p1, p0, LR3/I;->D:Lz3/r;

    .line 106
    .line 107
    iget p1, p1, Lz3/r;->L:I

    .line 108
    .line 109
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 110
    .line 111
    .line 112
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    invoke-static {p1}, LC3/x;->f(Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {v0}, Lz3/r;->a()Lz3/r$a;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    iget-object v0, p0, LR3/I;->D:Lz3/r;

    .line 124
    .line 125
    iget v0, v0, Lz3/r;->L:I

    .line 126
    .line 127
    iput v0, p1, Lz3/r$a;->K:I

    .line 128
    .line 129
    new-instance v0, Lz3/r;

    .line 130
    .line 131
    invoke-direct {v0, p1}, Lz3/r;-><init>(Lz3/r$a;)V

    .line 132
    .line 133
    .line 134
    :cond_3
    iput-object v0, p0, LR3/I;->D:Lz3/r;

    .line 135
    .line 136
    :goto_1
    iget-boolean p1, p0, LR3/I;->F:Z

    .line 137
    .line 138
    iget-object v0, p0, LR3/I;->D:Lz3/r;

    .line 139
    .line 140
    iget-object v2, v0, Lz3/r;->o:Ljava/lang/String;

    .line 141
    .line 142
    iget-object v0, v0, Lz3/r;->k:Ljava/lang/String;

    .line 143
    .line 144
    invoke-static {v2}, Lz3/A;->h(Ljava/lang/String;)I

    .line 145
    .line 146
    .line 147
    move-result v4

    .line 148
    if-ne v4, v3, :cond_4

    .line 149
    .line 150
    invoke-static {v2, v0}, Lz3/A;->a(Ljava/lang/String;Ljava/lang/String;)Z

    .line 151
    .line 152
    .line 153
    move-result v0

    .line 154
    if-eqz v0, :cond_4

    .line 155
    .line 156
    move v0, v3

    .line 157
    goto :goto_2

    .line 158
    :cond_4
    move v0, v1

    .line 159
    :goto_2
    and-int/2addr p1, v0

    .line 160
    iput-boolean p1, p0, LR3/I;->F:Z

    .line 161
    .line 162
    iput-boolean v1, p0, LR3/I;->G:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 163
    .line 164
    monitor-exit p0

    .line 165
    move v1, v3

    .line 166
    :goto_3
    iget-object p0, p0, LR3/I;->f:Ljava/lang/Object;

    .line 167
    .line 168
    if-eqz p0, :cond_5

    .line 169
    .line 170
    if-eqz v1, :cond_5

    .line 171
    .line 172
    invoke-interface {p0}, LR3/I$c;->k()V

    .line 173
    .line 174
    .line 175
    :cond_5
    return-void

    .line 176
    :goto_4
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 177
    throw p1
.end method

.method public final h(I)J
    .locals 6

    .line 1
    iget-wide v0, p0, LR3/I;->v:J

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LR3/I;->o(I)J

    .line 4
    .line 5
    .line 6
    move-result-wide v2

    .line 7
    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->max(JJ)J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    iput-wide v0, p0, LR3/I;->v:J

    .line 12
    .line 13
    iget v0, p0, LR3/I;->p:I

    .line 14
    .line 15
    sub-int/2addr v0, p1

    .line 16
    iput v0, p0, LR3/I;->p:I

    .line 17
    .line 18
    iget v0, p0, LR3/I;->q:I

    .line 19
    .line 20
    add-int/2addr v0, p1

    .line 21
    iput v0, p0, LR3/I;->q:I

    .line 22
    .line 23
    iget v1, p0, LR3/I;->r:I

    .line 24
    .line 25
    add-int/2addr v1, p1

    .line 26
    iput v1, p0, LR3/I;->r:I

    .line 27
    .line 28
    iget v2, p0, LR3/I;->i:I

    .line 29
    .line 30
    if-lt v1, v2, :cond_0

    .line 31
    .line 32
    sub-int/2addr v1, v2

    .line 33
    iput v1, p0, LR3/I;->r:I

    .line 34
    .line 35
    :cond_0
    iget v1, p0, LR3/I;->s:I

    .line 36
    .line 37
    sub-int/2addr v1, p1

    .line 38
    iput v1, p0, LR3/I;->s:I

    .line 39
    .line 40
    const/4 p1, 0x0

    .line 41
    if-gez v1, :cond_1

    .line 42
    .line 43
    iput p1, p0, LR3/I;->s:I

    .line 44
    .line 45
    :cond_1
    :goto_0
    iget-object v1, p0, LR3/I;->c:LR3/P;

    .line 46
    .line 47
    iget-object v2, v1, LR3/P;->b:Landroid/util/SparseArray;

    .line 48
    .line 49
    invoke-virtual {v2}, Landroid/util/SparseArray;->size()I

    .line 50
    .line 51
    .line 52
    move-result v3

    .line 53
    add-int/lit8 v3, v3, -0x1

    .line 54
    .line 55
    if-ge p1, v3, :cond_3

    .line 56
    .line 57
    add-int/lit8 v3, p1, 0x1

    .line 58
    .line 59
    invoke-virtual {v2, v3}, Landroid/util/SparseArray;->keyAt(I)I

    .line 60
    .line 61
    .line 62
    move-result v4

    .line 63
    if-lt v0, v4, :cond_3

    .line 64
    .line 65
    invoke-virtual {v2, p1}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v4

    .line 69
    iget-object v5, v1, LR3/P;->c:LJ3/E;

    .line 70
    .line 71
    invoke-virtual {v5, v4}, LJ3/E;->accept(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v2, p1}, Landroid/util/SparseArray;->removeAt(I)V

    .line 75
    .line 76
    .line 77
    iget p1, v1, LR3/P;->a:I

    .line 78
    .line 79
    if-lez p1, :cond_2

    .line 80
    .line 81
    add-int/lit8 p1, p1, -0x1

    .line 82
    .line 83
    iput p1, v1, LR3/P;->a:I

    .line 84
    .line 85
    :cond_2
    move p1, v3

    .line 86
    goto :goto_0

    .line 87
    :cond_3
    iget p1, p0, LR3/I;->p:I

    .line 88
    .line 89
    if-nez p1, :cond_5

    .line 90
    .line 91
    iget p1, p0, LR3/I;->r:I

    .line 92
    .line 93
    if-nez p1, :cond_4

    .line 94
    .line 95
    iget p1, p0, LR3/I;->i:I

    .line 96
    .line 97
    :cond_4
    add-int/lit8 p1, p1, -0x1

    .line 98
    .line 99
    iget-object v0, p0, LR3/I;->k:[J

    .line 100
    .line 101
    aget-wide v0, v0, p1

    .line 102
    .line 103
    iget-object p0, p0, LR3/I;->l:[I

    .line 104
    .line 105
    aget p0, p0, p1

    .line 106
    .line 107
    int-to-long p0, p0

    .line 108
    add-long/2addr v0, p0

    .line 109
    return-wide v0

    .line 110
    :cond_5
    iget-object p1, p0, LR3/I;->k:[J

    .line 111
    .line 112
    iget p0, p0, LR3/I;->r:I

    .line 113
    .line 114
    aget-wide p0, p1, p0

    .line 115
    .line 116
    return-wide p0
.end method

.method public final i(JZZ)V
    .locals 11

    .line 1
    iget-object v0, p0, LR3/I;->a:LR3/H;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget v1, p0, LR3/I;->p:I

    .line 5
    .line 6
    const-wide/16 v2, -0x1

    .line 7
    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    iget-object v4, p0, LR3/I;->n:[J

    .line 11
    .line 12
    iget v6, p0, LR3/I;->r:I

    .line 13
    .line 14
    aget-wide v4, v4, v6
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 15
    .line 16
    cmp-long v4, p1, v4

    .line 17
    .line 18
    if-gez v4, :cond_1

    .line 19
    .line 20
    :cond_0
    move-object v5, p0

    .line 21
    goto :goto_2

    .line 22
    :cond_1
    if-eqz p4, :cond_2

    .line 23
    .line 24
    :try_start_1
    iget p4, p0, LR3/I;->s:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 25
    .line 26
    if-eq p4, v1, :cond_2

    .line 27
    .line 28
    add-int/lit8 v1, p4, 0x1

    .line 29
    .line 30
    :cond_2
    move-object v5, p0

    .line 31
    move-wide v8, p1

    .line 32
    move v10, p3

    .line 33
    move v7, v1

    .line 34
    goto :goto_0

    .line 35
    :catchall_0
    move-exception v0

    .line 36
    move-object p1, v0

    .line 37
    move-object v5, p0

    .line 38
    goto :goto_4

    .line 39
    :goto_0
    :try_start_2
    invoke-virtual/range {v5 .. v10}, LR3/I;->m(IIJZ)I

    .line 40
    .line 41
    .line 42
    move-result p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 43
    const/4 p1, -0x1

    .line 44
    if-ne p0, p1, :cond_3

    .line 45
    .line 46
    monitor-exit v5

    .line 47
    goto :goto_3

    .line 48
    :cond_3
    :try_start_3
    invoke-virtual {v5, p0}, LR3/I;->h(I)J

    .line 49
    .line 50
    .line 51
    move-result-wide v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 52
    monitor-exit v5

    .line 53
    goto :goto_3

    .line 54
    :catchall_1
    move-exception v0

    .line 55
    :goto_1
    move-object p1, v0

    .line 56
    goto :goto_4

    .line 57
    :catchall_2
    move-exception v0

    .line 58
    move-object v5, p0

    .line 59
    goto :goto_1

    .line 60
    :goto_2
    monitor-exit v5

    .line 61
    :goto_3
    invoke-virtual {v0, v2, v3}, LR3/H;->a(J)V

    .line 62
    .line 63
    .line 64
    return-void

    .line 65
    :goto_4
    :try_start_4
    monitor-exit v5
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 66
    throw p1
.end method

.method public final j()V
    .locals 3

    .line 1
    iget-object v0, p0, LR3/I;->a:LR3/H;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget v1, p0, LR3/I;->p:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    monitor-exit p0

    .line 9
    const-wide/16 v1, -0x1

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    :try_start_1
    invoke-virtual {p0, v1}, LR3/I;->h(I)J

    .line 13
    .line 14
    .line 15
    move-result-wide v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 16
    monitor-exit p0

    .line 17
    :goto_0
    invoke-virtual {v0, v1, v2}, LR3/H;->a(J)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :catchall_0
    move-exception v0

    .line 22
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 23
    throw v0
.end method

.method public final k(I)J
    .locals 8

    .line 1
    iget v0, p0, LR3/I;->q:I

    .line 2
    .line 3
    iget v1, p0, LR3/I;->p:I

    .line 4
    .line 5
    add-int/2addr v0, v1

    .line 6
    sub-int/2addr v0, p1

    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x1

    .line 9
    if-ltz v0, :cond_0

    .line 10
    .line 11
    iget v4, p0, LR3/I;->s:I

    .line 12
    .line 13
    sub-int/2addr v1, v4

    .line 14
    if-gt v0, v1, :cond_0

    .line 15
    .line 16
    move v1, v3

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move v1, v2

    .line 19
    :goto_0
    invoke-static {v1}, LF3/m;->n(Z)V

    .line 20
    .line 21
    .line 22
    iget v1, p0, LR3/I;->p:I

    .line 23
    .line 24
    sub-int/2addr v1, v0

    .line 25
    iput v1, p0, LR3/I;->p:I

    .line 26
    .line 27
    iget-wide v4, p0, LR3/I;->v:J

    .line 28
    .line 29
    invoke-virtual {p0, v1}, LR3/I;->o(I)J

    .line 30
    .line 31
    .line 32
    move-result-wide v6

    .line 33
    invoke-static {v4, v5, v6, v7}, Ljava/lang/Math;->max(JJ)J

    .line 34
    .line 35
    .line 36
    move-result-wide v4

    .line 37
    iput-wide v4, p0, LR3/I;->w:J

    .line 38
    .line 39
    if-nez v0, :cond_1

    .line 40
    .line 41
    iget-boolean v0, p0, LR3/I;->y:Z

    .line 42
    .line 43
    if-eqz v0, :cond_1

    .line 44
    .line 45
    move v2, v3

    .line 46
    :cond_1
    iput-boolean v2, p0, LR3/I;->y:Z

    .line 47
    .line 48
    iget v0, p0, LR3/I;->x:I

    .line 49
    .line 50
    const/4 v1, -0x1

    .line 51
    if-eq v0, v1, :cond_2

    .line 52
    .line 53
    if-ge p1, v0, :cond_2

    .line 54
    .line 55
    iput v1, p0, LR3/I;->x:I

    .line 56
    .line 57
    :cond_2
    iget-object v0, p0, LR3/I;->c:LR3/P;

    .line 58
    .line 59
    iget-object v2, v0, LR3/P;->b:Landroid/util/SparseArray;

    .line 60
    .line 61
    invoke-virtual {v2}, Landroid/util/SparseArray;->size()I

    .line 62
    .line 63
    .line 64
    move-result v4

    .line 65
    sub-int/2addr v4, v3

    .line 66
    :goto_1
    if-ltz v4, :cond_3

    .line 67
    .line 68
    invoke-virtual {v2, v4}, Landroid/util/SparseArray;->keyAt(I)I

    .line 69
    .line 70
    .line 71
    move-result v5

    .line 72
    if-ge p1, v5, :cond_3

    .line 73
    .line 74
    invoke-virtual {v2, v4}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v5

    .line 78
    iget-object v6, v0, LR3/P;->c:LJ3/E;

    .line 79
    .line 80
    invoke-virtual {v6, v5}, LJ3/E;->accept(Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v2, v4}, Landroid/util/SparseArray;->removeAt(I)V

    .line 84
    .line 85
    .line 86
    add-int/lit8 v4, v4, -0x1

    .line 87
    .line 88
    goto :goto_1

    .line 89
    :cond_3
    invoke-virtual {v2}, Landroid/util/SparseArray;->size()I

    .line 90
    .line 91
    .line 92
    move-result p1

    .line 93
    if-lez p1, :cond_4

    .line 94
    .line 95
    iget p1, v0, LR3/P;->a:I

    .line 96
    .line 97
    invoke-virtual {v2}, Landroid/util/SparseArray;->size()I

    .line 98
    .line 99
    .line 100
    move-result v1

    .line 101
    sub-int/2addr v1, v3

    .line 102
    invoke-static {p1, v1}, Ljava/lang/Math;->min(II)I

    .line 103
    .line 104
    .line 105
    move-result v1

    .line 106
    :cond_4
    iput v1, v0, LR3/P;->a:I

    .line 107
    .line 108
    iget p1, p0, LR3/I;->p:I

    .line 109
    .line 110
    if-eqz p1, :cond_5

    .line 111
    .line 112
    sub-int/2addr p1, v3

    .line 113
    invoke-virtual {p0, p1}, LR3/I;->q(I)I

    .line 114
    .line 115
    .line 116
    move-result p1

    .line 117
    iget-object v0, p0, LR3/I;->k:[J

    .line 118
    .line 119
    aget-wide v0, v0, p1

    .line 120
    .line 121
    iget-object p0, p0, LR3/I;->l:[I

    .line 122
    .line 123
    aget p0, p0, p1

    .line 124
    .line 125
    int-to-long p0, p0

    .line 126
    add-long/2addr v0, p0

    .line 127
    return-wide v0

    .line 128
    :cond_5
    const-wide/16 p0, 0x0

    .line 129
    .line 130
    return-wide p0
.end method

.method public final l(IIJZ)I
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    if-ge v1, p2, :cond_2

    .line 4
    .line 5
    iget-object v2, p0, LR3/I;->n:[J

    .line 6
    .line 7
    aget-wide v2, v2, p1

    .line 8
    .line 9
    cmp-long v2, v2, p3

    .line 10
    .line 11
    if-ltz v2, :cond_0

    .line 12
    .line 13
    return v1

    .line 14
    :cond_0
    add-int/lit8 p1, p1, 0x1

    .line 15
    .line 16
    iget v2, p0, LR3/I;->i:I

    .line 17
    .line 18
    if-ne p1, v2, :cond_1

    .line 19
    .line 20
    move p1, v0

    .line 21
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_2
    if-eqz p5, :cond_3

    .line 25
    .line 26
    return p2

    .line 27
    :cond_3
    const/4 p0, -0x1

    .line 28
    return p0
.end method

.method public final m(IIJZ)I
    .locals 6

    .line 1
    const/4 v0, -0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    move v2, v1

    .line 4
    :goto_0
    if-ge v2, p2, :cond_4

    .line 5
    .line 6
    iget-object v3, p0, LR3/I;->n:[J

    .line 7
    .line 8
    aget-wide v3, v3, p1

    .line 9
    .line 10
    cmp-long v5, v3, p3

    .line 11
    .line 12
    if-gtz v5, :cond_4

    .line 13
    .line 14
    if-eqz p5, :cond_0

    .line 15
    .line 16
    iget-object v5, p0, LR3/I;->m:[I

    .line 17
    .line 18
    aget v5, v5, p1

    .line 19
    .line 20
    and-int/lit8 v5, v5, 0x1

    .line 21
    .line 22
    if-eqz v5, :cond_2

    .line 23
    .line 24
    :cond_0
    cmp-long v0, v3, p3

    .line 25
    .line 26
    if-nez v0, :cond_1

    .line 27
    .line 28
    return v2

    .line 29
    :cond_1
    move v0, v2

    .line 30
    :cond_2
    add-int/lit8 p1, p1, 0x1

    .line 31
    .line 32
    iget v3, p0, LR3/I;->i:I

    .line 33
    .line 34
    if-ne p1, v3, :cond_3

    .line 35
    .line 36
    move p1, v1

    .line 37
    :cond_3
    add-int/lit8 v2, v2, 0x1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_4
    return v0
.end method

.method public n(Lz3/r;)Lz3/r;
    .locals 4

    .line 1
    iget-wide v0, p0, LR3/I;->H:J

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    cmp-long v0, v0, v2

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-wide v0, p1, Lz3/r;->t:J

    .line 10
    .line 11
    const-wide v2, 0x7fffffffffffffffL

    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    cmp-long v0, v0, v2

    .line 17
    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    invoke-virtual {p1}, Lz3/r;->a()Lz3/r$a;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    iget-wide v1, p1, Lz3/r;->t:J

    .line 25
    .line 26
    iget-wide p0, p0, LR3/I;->H:J

    .line 27
    .line 28
    add-long/2addr v1, p0

    .line 29
    iput-wide v1, v0, Lz3/r$a;->s:J

    .line 30
    .line 31
    new-instance p0, Lz3/r;

    .line 32
    .line 33
    invoke-direct {p0, v0}, Lz3/r;-><init>(Lz3/r$a;)V

    .line 34
    .line 35
    .line 36
    return-object p0

    .line 37
    :cond_0
    return-object p1
.end method

.method public final o(I)J
    .locals 6

    .line 1
    const-wide/high16 v0, -0x8000000000000000L

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    return-wide v0

    .line 6
    :cond_0
    add-int/lit8 v2, p1, -0x1

    .line 7
    .line 8
    invoke-virtual {p0, v2}, LR3/I;->q(I)I

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    const/4 v3, 0x0

    .line 13
    :goto_0
    if-ge v3, p1, :cond_3

    .line 14
    .line 15
    iget-object v4, p0, LR3/I;->n:[J

    .line 16
    .line 17
    aget-wide v4, v4, v2

    .line 18
    .line 19
    invoke-static {v0, v1, v4, v5}, Ljava/lang/Math;->max(JJ)J

    .line 20
    .line 21
    .line 22
    move-result-wide v0

    .line 23
    iget-object v4, p0, LR3/I;->m:[I

    .line 24
    .line 25
    aget v4, v4, v2

    .line 26
    .line 27
    and-int/lit8 v4, v4, 0x1

    .line 28
    .line 29
    if-eqz v4, :cond_1

    .line 30
    .line 31
    return-wide v0

    .line 32
    :cond_1
    add-int/lit8 v2, v2, -0x1

    .line 33
    .line 34
    const/4 v4, -0x1

    .line 35
    if-ne v2, v4, :cond_2

    .line 36
    .line 37
    iget v2, p0, LR3/I;->i:I

    .line 38
    .line 39
    add-int/lit8 v2, v2, -0x1

    .line 40
    .line 41
    :cond_2
    add-int/lit8 v3, v3, 0x1

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_3
    return-wide v0
.end method

.method public final p()I
    .locals 1

    .line 1
    iget v0, p0, LR3/I;->q:I

    .line 2
    .line 3
    iget p0, p0, LR3/I;->s:I

    .line 4
    .line 5
    add-int/2addr v0, p0

    .line 6
    return v0
.end method

.method public final q(I)I
    .locals 1

    .line 1
    iget v0, p0, LR3/I;->r:I

    .line 2
    .line 3
    add-int/2addr v0, p1

    .line 4
    iget p0, p0, LR3/I;->i:I

    .line 5
    .line 6
    if-ge v0, p0, :cond_0

    .line 7
    .line 8
    return v0

    .line 9
    :cond_0
    sub-int/2addr v0, p0

    .line 10
    return v0
.end method

.method public final declared-synchronized r(JZ)I
    .locals 8

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget v0, p0, LR3/I;->s:I

    .line 3
    .line 4
    invoke-virtual {p0, v0}, LR3/I;->q(I)I

    .line 5
    .line 6
    .line 7
    move-result v2

    .line 8
    iget v0, p0, LR3/I;->s:I

    .line 9
    .line 10
    iget v1, p0, LR3/I;->p:I

    .line 11
    .line 12
    const/4 v7, 0x0

    .line 13
    if-eq v0, v1, :cond_0

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move v3, v7

    .line 18
    :goto_0
    if-eqz v3, :cond_1

    .line 19
    .line 20
    iget-object v3, p0, LR3/I;->n:[J

    .line 21
    .line 22
    aget-wide v3, v3, v2

    .line 23
    .line 24
    cmp-long v3, p1, v3

    .line 25
    .line 26
    if-gez v3, :cond_2

    .line 27
    .line 28
    :cond_1
    move-object v1, p0

    .line 29
    goto :goto_2

    .line 30
    :cond_2
    iget-wide v3, p0, LR3/I;->w:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 31
    .line 32
    cmp-long v3, p1, v3

    .line 33
    .line 34
    if-lez v3, :cond_3

    .line 35
    .line 36
    if-eqz p3, :cond_3

    .line 37
    .line 38
    sub-int/2addr v1, v0

    .line 39
    monitor-exit p0

    .line 40
    return v1

    .line 41
    :cond_3
    sub-int v3, v1, v0

    .line 42
    .line 43
    const/4 v6, 0x1

    .line 44
    move-object v1, p0

    .line 45
    move-wide v4, p1

    .line 46
    :try_start_1
    invoke-virtual/range {v1 .. v6}, LR3/I;->m(IIJZ)I

    .line 47
    .line 48
    .line 49
    move-result p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 50
    const/4 p1, -0x1

    .line 51
    if-ne p0, p1, :cond_4

    .line 52
    .line 53
    monitor-exit v1

    .line 54
    return v7

    .line 55
    :cond_4
    monitor-exit v1

    .line 56
    return p0

    .line 57
    :catchall_0
    move-exception v0

    .line 58
    :goto_1
    move-object p0, v0

    .line 59
    goto :goto_3

    .line 60
    :catchall_1
    move-exception v0

    .line 61
    move-object v1, p0

    .line 62
    goto :goto_1

    .line 63
    :goto_2
    monitor-exit v1

    .line 64
    return v7

    .line 65
    :goto_3
    :try_start_2
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 66
    throw p0
.end method

.method public final declared-synchronized s()Lz3/r;
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, LR3/I;->A:Z

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object v0, p0, LR3/I;->D:Lz3/r;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    .line 10
    :goto_0
    monitor-exit p0

    .line 11
    return-object v0

    .line 12
    :catchall_0
    move-exception v0

    .line 13
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 14
    throw v0
.end method

.method public final declared-synchronized t(Z)Z
    .locals 5

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0}, LR3/I;->p()I

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    iget v1, p0, LR3/I;->x:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    .line 8
    const/4 v2, -0x1

    .line 9
    const/4 v3, 0x1

    .line 10
    if-eq v1, v2, :cond_0

    .line 11
    .line 12
    if-lt v0, v1, :cond_0

    .line 13
    .line 14
    monitor-exit p0

    .line 15
    return v3

    .line 16
    :cond_0
    :try_start_1
    iget v1, p0, LR3/I;->s:I

    .line 17
    .line 18
    iget v2, p0, LR3/I;->p:I

    .line 19
    .line 20
    const/4 v4, 0x0

    .line 21
    if-eq v1, v2, :cond_1

    .line 22
    .line 23
    move v1, v3

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    move v1, v4

    .line 26
    :goto_0
    if-nez v1, :cond_4

    .line 27
    .line 28
    if-nez p1, :cond_3

    .line 29
    .line 30
    iget-boolean p1, p0, LR3/I;->y:Z

    .line 31
    .line 32
    if-nez p1, :cond_3

    .line 33
    .line 34
    iget-object p1, p0, LR3/I;->D:Lz3/r;

    .line 35
    .line 36
    if-eqz p1, :cond_2

    .line 37
    .line 38
    iget-object v0, p0, LR3/I;->g:Lz3/r;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 39
    .line 40
    if-eq p1, v0, :cond_2

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :catchall_0
    move-exception p1

    .line 44
    goto :goto_2

    .line 45
    :cond_2
    move v3, v4

    .line 46
    :cond_3
    :goto_1
    monitor-exit p0

    .line 47
    return v3

    .line 48
    :cond_4
    :try_start_2
    iget-object p1, p0, LR3/I;->c:LR3/P;

    .line 49
    .line 50
    invoke-virtual {p1, v0}, LR3/P;->a(I)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    check-cast p1, LR3/I$b;

    .line 55
    .line 56
    iget-object p1, p1, LR3/I$b;->a:Lz3/r;

    .line 57
    .line 58
    iget-object v0, p0, LR3/I;->g:Lz3/r;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 59
    .line 60
    if-eq p1, v0, :cond_5

    .line 61
    .line 62
    monitor-exit p0

    .line 63
    return v3

    .line 64
    :cond_5
    :try_start_3
    iget p1, p0, LR3/I;->s:I

    .line 65
    .line 66
    invoke-virtual {p0, p1}, LR3/I;->q(I)I

    .line 67
    .line 68
    .line 69
    move-result p1

    .line 70
    invoke-virtual {p0, p1}, LR3/I;->u(I)Z

    .line 71
    .line 72
    .line 73
    move-result p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 74
    monitor-exit p0

    .line 75
    return p1

    .line 76
    :goto_2
    :try_start_4
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 77
    throw p1
.end method

.method public final u(I)Z
    .locals 2

    .line 1
    iget-object v0, p0, LR3/I;->h:Landroidx/media3/exoplayer/drm/f;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-interface {v0}, Landroidx/media3/exoplayer/drm/f;->getState()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x4

    .line 10
    if-eq v0, v1, :cond_1

    .line 11
    .line 12
    iget-object v0, p0, LR3/I;->m:[I

    .line 13
    .line 14
    aget p1, v0, p1

    .line 15
    .line 16
    const/high16 v0, 0x40000000    # 2.0f

    .line 17
    .line 18
    and-int/2addr p1, v0

    .line 19
    if-nez p1, :cond_0

    .line 20
    .line 21
    iget-object p0, p0, LR3/I;->h:Landroidx/media3/exoplayer/drm/f;

    .line 22
    .line 23
    invoke-interface {p0}, Landroidx/media3/exoplayer/drm/f;->playClearSamplesWithoutKeys()Z

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    if-eqz p0, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 p0, 0x0

    .line 31
    return p0

    .line 32
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 33
    return p0
.end method

.method public final v(Lz3/r;LI3/b0;)V
    .locals 6

    .line 1
    iget-object v0, p0, LR3/I;->g:Lz3/r;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v1, 0x0

    .line 8
    :goto_0
    if-nez v0, :cond_1

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    goto :goto_1

    .line 12
    :cond_1
    iget-object v0, v0, Lz3/r;->s:Lz3/p;

    .line 13
    .line 14
    :goto_1
    iput-object p1, p0, LR3/I;->g:Lz3/r;

    .line 15
    .line 16
    iget-object v2, p1, Lz3/r;->s:Lz3/p;

    .line 17
    .line 18
    iget-object v3, p0, LR3/I;->d:Landroidx/media3/exoplayer/drm/k;

    .line 19
    .line 20
    if-eqz v3, :cond_2

    .line 21
    .line 22
    invoke-interface {v3, p1}, Landroidx/media3/exoplayer/drm/k;->a(Lz3/r;)I

    .line 23
    .line 24
    .line 25
    move-result v4

    .line 26
    invoke-virtual {p1}, Lz3/r;->a()Lz3/r$a;

    .line 27
    .line 28
    .line 29
    move-result-object v5

    .line 30
    iput v4, v5, Lz3/r$a;->O:I

    .line 31
    .line 32
    new-instance v4, Lz3/r;

    .line 33
    .line 34
    invoke-direct {v4, v5}, Lz3/r;-><init>(Lz3/r$a;)V

    .line 35
    .line 36
    .line 37
    goto :goto_2

    .line 38
    :cond_2
    move-object v4, p1

    .line 39
    :goto_2
    iput-object v4, p2, LI3/b0;->b:Ljava/lang/Object;

    .line 40
    .line 41
    iget-object v4, p0, LR3/I;->h:Landroidx/media3/exoplayer/drm/f;

    .line 42
    .line 43
    iput-object v4, p2, LI3/b0;->a:Ljava/lang/Object;

    .line 44
    .line 45
    if-nez v3, :cond_3

    .line 46
    .line 47
    goto :goto_3

    .line 48
    :cond_3
    if-nez v1, :cond_4

    .line 49
    .line 50
    invoke-static {v0, v2}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    if-eqz v0, :cond_4

    .line 55
    .line 56
    goto :goto_3

    .line 57
    :cond_4
    iget-object v0, p0, LR3/I;->h:Landroidx/media3/exoplayer/drm/f;

    .line 58
    .line 59
    iget-object v1, p0, LR3/I;->e:Landroidx/media3/exoplayer/drm/j$a;

    .line 60
    .line 61
    invoke-interface {v3, v1, p1}, Landroidx/media3/exoplayer/drm/k;->b(Landroidx/media3/exoplayer/drm/j$a;Lz3/r;)Landroidx/media3/exoplayer/drm/f;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    iput-object p1, p0, LR3/I;->h:Landroidx/media3/exoplayer/drm/f;

    .line 66
    .line 67
    iput-object p1, p2, LI3/b0;->a:Ljava/lang/Object;

    .line 68
    .line 69
    if-eqz v0, :cond_5

    .line 70
    .line 71
    invoke-interface {v0, v1}, Landroidx/media3/exoplayer/drm/f;->d(Landroidx/media3/exoplayer/drm/j$a;)V

    .line 72
    .line 73
    .line 74
    :cond_5
    :goto_3
    return-void
.end method

.method public final declared-synchronized w()J
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget v0, p0, LR3/I;->s:I

    .line 3
    .line 4
    invoke-virtual {p0, v0}, LR3/I;->q(I)I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    iget v1, p0, LR3/I;->s:I

    .line 9
    .line 10
    iget v2, p0, LR3/I;->p:I

    .line 11
    .line 12
    if-eq v1, v2, :cond_0

    .line 13
    .line 14
    const/4 v1, 0x1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v1, 0x0

    .line 17
    :goto_0
    if-eqz v1, :cond_1

    .line 18
    .line 19
    iget-object v1, p0, LR3/I;->j:[J

    .line 20
    .line 21
    aget-wide v0, v1, v0

    .line 22
    .line 23
    goto :goto_1

    .line 24
    :catchall_0
    move-exception v0

    .line 25
    goto :goto_2

    .line 26
    :cond_1
    iget-wide v0, p0, LR3/I;->E:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    .line 28
    :goto_1
    monitor-exit p0

    .line 29
    return-wide v0

    .line 30
    :goto_2
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 31
    throw v0
.end method

.method public final x(LI3/b0;LH3/f;IZ)I
    .locals 11

    .line 1
    and-int/lit8 v0, p3, 0x2

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    move v0, v2

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move v0, v1

    .line 10
    :goto_0
    iget-object v3, p0, LR3/I;->b:LR3/I$a;

    .line 11
    .line 12
    monitor-enter p0

    .line 13
    :try_start_0
    iput-boolean v1, p2, LH3/f;->e:Z

    .line 14
    .line 15
    invoke-virtual {p0}, LR3/I;->p()I

    .line 16
    .line 17
    .line 18
    move-result v4

    .line 19
    iget v5, p0, LR3/I;->x:I

    .line 20
    .line 21
    const/4 v6, -0x1

    .line 22
    if-eq v5, v6, :cond_1

    .line 23
    .line 24
    if-lt v4, v5, :cond_1

    .line 25
    .line 26
    move v5, v2

    .line 27
    goto :goto_1

    .line 28
    :cond_1
    move v5, v1

    .line 29
    :goto_1
    iget v6, p0, LR3/I;->s:I

    .line 30
    .line 31
    iget v7, p0, LR3/I;->p:I

    .line 32
    .line 33
    if-eq v6, v7, :cond_2

    .line 34
    .line 35
    move v6, v2

    .line 36
    goto :goto_2

    .line 37
    :cond_2
    move v6, v1

    .line 38
    :goto_2
    const/4 v7, -0x4

    .line 39
    const/4 v8, 0x4

    .line 40
    const/4 v9, -0x5

    .line 41
    const/4 v10, -0x3

    .line 42
    if-eqz v6, :cond_9

    .line 43
    .line 44
    if-eqz v5, :cond_3

    .line 45
    .line 46
    goto :goto_6

    .line 47
    :cond_3
    iget-object v5, p0, LR3/I;->c:LR3/P;

    .line 48
    .line 49
    invoke-virtual {v5, v4}, LR3/P;->a(I)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v4

    .line 53
    check-cast v4, LR3/I$b;

    .line 54
    .line 55
    iget-object v4, v4, LR3/I$b;->a:Lz3/r;

    .line 56
    .line 57
    if-nez v0, :cond_8

    .line 58
    .line 59
    iget-object v0, p0, LR3/I;->g:Lz3/r;

    .line 60
    .line 61
    if-eq v4, v0, :cond_4

    .line 62
    .line 63
    goto :goto_5

    .line 64
    :cond_4
    iget p1, p0, LR3/I;->s:I

    .line 65
    .line 66
    invoke-virtual {p0, p1}, LR3/I;->q(I)I

    .line 67
    .line 68
    .line 69
    move-result p1

    .line 70
    invoke-virtual {p0, p1}, LR3/I;->u(I)Z

    .line 71
    .line 72
    .line 73
    move-result v0

    .line 74
    if-nez v0, :cond_5

    .line 75
    .line 76
    iput-boolean v2, p2, LH3/f;->e:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 77
    .line 78
    monitor-exit p0

    .line 79
    :goto_3
    move v9, v10

    .line 80
    goto :goto_8

    .line 81
    :catchall_0
    move-exception p1

    .line 82
    goto/16 :goto_a

    .line 83
    .line 84
    :cond_5
    :try_start_1
    iget-object v0, p0, LR3/I;->m:[I

    .line 85
    .line 86
    aget v0, v0, p1

    .line 87
    .line 88
    iput v0, p2, LH3/a;->a:I

    .line 89
    .line 90
    iget v0, p0, LR3/I;->s:I

    .line 91
    .line 92
    iget v4, p0, LR3/I;->p:I

    .line 93
    .line 94
    sub-int/2addr v4, v2

    .line 95
    if-ne v0, v4, :cond_7

    .line 96
    .line 97
    if-nez p4, :cond_6

    .line 98
    .line 99
    iget-boolean p4, p0, LR3/I;->y:Z

    .line 100
    .line 101
    if-eqz p4, :cond_7

    .line 102
    .line 103
    :cond_6
    const/high16 p4, 0x20000000

    .line 104
    .line 105
    invoke-virtual {p2, p4}, LH3/a;->a(I)V

    .line 106
    .line 107
    .line 108
    :cond_7
    iget-object p4, p0, LR3/I;->n:[J

    .line 109
    .line 110
    aget-wide v4, p4, p1

    .line 111
    .line 112
    iput-wide v4, p2, LH3/f;->f:J

    .line 113
    .line 114
    iget-object p4, p0, LR3/I;->l:[I

    .line 115
    .line 116
    aget p4, p4, p1

    .line 117
    .line 118
    iput p4, v3, LR3/I$a;->a:I

    .line 119
    .line 120
    iget-object p4, p0, LR3/I;->k:[J

    .line 121
    .line 122
    aget-wide v4, p4, p1

    .line 123
    .line 124
    iput-wide v4, v3, LR3/I$a;->b:J

    .line 125
    .line 126
    iget-object p4, p0, LR3/I;->o:[LZ3/M$a;

    .line 127
    .line 128
    aget-object p1, p4, p1

    .line 129
    .line 130
    iput-object p1, v3, LR3/I$a;->c:LZ3/M$a;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 131
    .line 132
    monitor-exit p0

    .line 133
    :goto_4
    move v9, v7

    .line 134
    goto :goto_8

    .line 135
    :cond_8
    :goto_5
    :try_start_2
    invoke-virtual {p0, v4, p1}, LR3/I;->v(Lz3/r;LI3/b0;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 136
    .line 137
    .line 138
    monitor-exit p0

    .line 139
    goto :goto_8

    .line 140
    :cond_9
    :goto_6
    if-nez p4, :cond_d

    .line 141
    .line 142
    :try_start_3
    iget-boolean p4, p0, LR3/I;->y:Z

    .line 143
    .line 144
    if-nez p4, :cond_d

    .line 145
    .line 146
    if-eqz v5, :cond_a

    .line 147
    .line 148
    goto :goto_7

    .line 149
    :cond_a
    iget-object p4, p0, LR3/I;->D:Lz3/r;

    .line 150
    .line 151
    if-eqz p4, :cond_c

    .line 152
    .line 153
    if-nez v0, :cond_b

    .line 154
    .line 155
    iget-object v0, p0, LR3/I;->g:Lz3/r;

    .line 156
    .line 157
    if-eq p4, v0, :cond_c

    .line 158
    .line 159
    :cond_b
    invoke-virtual {p0, p4, p1}, LR3/I;->v(Lz3/r;LI3/b0;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 160
    .line 161
    .line 162
    monitor-exit p0

    .line 163
    goto :goto_8

    .line 164
    :cond_c
    monitor-exit p0

    .line 165
    goto :goto_3

    .line 166
    :cond_d
    :goto_7
    :try_start_4
    iput v8, p2, LH3/a;->a:I

    .line 167
    .line 168
    const-wide/high16 v3, -0x8000000000000000L

    .line 169
    .line 170
    iput-wide v3, p2, LH3/f;->f:J
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 171
    .line 172
    monitor-exit p0

    .line 173
    goto :goto_4

    .line 174
    :goto_8
    if-ne v9, v7, :cond_11

    .line 175
    .line 176
    invoke-virtual {p2, v8}, LH3/a;->e(I)Z

    .line 177
    .line 178
    .line 179
    move-result p1

    .line 180
    if-nez p1, :cond_11

    .line 181
    .line 182
    and-int/lit8 p1, p3, 0x1

    .line 183
    .line 184
    if-eqz p1, :cond_e

    .line 185
    .line 186
    move v1, v2

    .line 187
    :cond_e
    and-int/lit8 p1, p3, 0x4

    .line 188
    .line 189
    if-nez p1, :cond_10

    .line 190
    .line 191
    if-eqz v1, :cond_f

    .line 192
    .line 193
    iget-object p1, p0, LR3/I;->a:LR3/H;

    .line 194
    .line 195
    iget-object p3, p0, LR3/I;->b:LR3/I$a;

    .line 196
    .line 197
    iget-object p4, p1, LR3/H;->e:LR3/H$a;

    .line 198
    .line 199
    iget-object p1, p1, LR3/H;->c:LC3/K;

    .line 200
    .line 201
    invoke-static {p4, p2, p3, p1}, LR3/H;->e(LR3/H$a;LH3/f;LR3/I$a;LC3/K;)LR3/H$a;

    .line 202
    .line 203
    .line 204
    goto :goto_9

    .line 205
    :cond_f
    iget-object p1, p0, LR3/I;->a:LR3/H;

    .line 206
    .line 207
    iget-object p3, p0, LR3/I;->b:LR3/I$a;

    .line 208
    .line 209
    iget-object p4, p1, LR3/H;->e:LR3/H$a;

    .line 210
    .line 211
    iget-object v0, p1, LR3/H;->c:LC3/K;

    .line 212
    .line 213
    invoke-static {p4, p2, p3, v0}, LR3/H;->e(LR3/H$a;LH3/f;LR3/I$a;LC3/K;)LR3/H$a;

    .line 214
    .line 215
    .line 216
    move-result-object p2

    .line 217
    iput-object p2, p1, LR3/H;->e:LR3/H$a;

    .line 218
    .line 219
    :cond_10
    :goto_9
    if-nez v1, :cond_11

    .line 220
    .line 221
    iget p1, p0, LR3/I;->s:I

    .line 222
    .line 223
    add-int/2addr p1, v2

    .line 224
    iput p1, p0, LR3/I;->s:I

    .line 225
    .line 226
    :cond_11
    return v9

    .line 227
    :goto_a
    :try_start_5
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 228
    throw p1
.end method

.method public final y(Z)V
    .locals 11

    .line 1
    iget-object v0, p0, LR3/I;->a:LR3/H;

    .line 2
    .line 3
    iget-object v1, v0, LR3/H;->d:LR3/H$a;

    .line 4
    .line 5
    iget-object v2, v1, LR3/H$a;->c:LV3/a;

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    iget-object v4, v0, LR3/H;->a:LV3/b;

    .line 9
    .line 10
    if-nez v2, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-interface {v4, v1}, LV3/b;->b(LR3/H$a;)V

    .line 14
    .line 15
    .line 16
    iput-object v3, v1, LR3/H$a;->c:LV3/a;

    .line 17
    .line 18
    iput-object v3, v1, LR3/H$a;->d:LR3/H$a;

    .line 19
    .line 20
    :goto_0
    iget-object v1, v0, LR3/H;->d:LR3/H$a;

    .line 21
    .line 22
    iget-object v2, v1, LR3/H$a;->c:LV3/a;

    .line 23
    .line 24
    const/4 v5, 0x0

    .line 25
    const/4 v6, 0x1

    .line 26
    if-nez v2, :cond_1

    .line 27
    .line 28
    move v2, v6

    .line 29
    goto :goto_1

    .line 30
    :cond_1
    move v2, v5

    .line 31
    :goto_1
    invoke-static {v2}, LF3/m;->y(Z)V

    .line 32
    .line 33
    .line 34
    const-wide/16 v7, 0x0

    .line 35
    .line 36
    iput-wide v7, v1, LR3/H$a;->a:J

    .line 37
    .line 38
    iget v2, v0, LR3/H;->b:I

    .line 39
    .line 40
    int-to-long v9, v2

    .line 41
    iput-wide v9, v1, LR3/H$a;->b:J

    .line 42
    .line 43
    iget-object v1, v0, LR3/H;->d:LR3/H$a;

    .line 44
    .line 45
    iput-object v1, v0, LR3/H;->e:LR3/H$a;

    .line 46
    .line 47
    iput-object v1, v0, LR3/H;->f:LR3/H$a;

    .line 48
    .line 49
    iput-wide v7, v0, LR3/H;->g:J

    .line 50
    .line 51
    invoke-interface {v4}, LV3/b;->trim()V

    .line 52
    .line 53
    .line 54
    iput v5, p0, LR3/I;->p:I

    .line 55
    .line 56
    iput v5, p0, LR3/I;->q:I

    .line 57
    .line 58
    iput v5, p0, LR3/I;->r:I

    .line 59
    .line 60
    iput v5, p0, LR3/I;->s:I

    .line 61
    .line 62
    const/4 v0, -0x1

    .line 63
    iput v0, p0, LR3/I;->x:I

    .line 64
    .line 65
    iput-boolean v6, p0, LR3/I;->z:Z

    .line 66
    .line 67
    const-wide/high16 v1, -0x8000000000000000L

    .line 68
    .line 69
    iput-wide v1, p0, LR3/I;->t:J

    .line 70
    .line 71
    iput-wide v1, p0, LR3/I;->v:J

    .line 72
    .line 73
    iput-wide v1, p0, LR3/I;->w:J

    .line 74
    .line 75
    iput-boolean v5, p0, LR3/I;->y:Z

    .line 76
    .line 77
    :goto_2
    iget-object v1, p0, LR3/I;->c:LR3/P;

    .line 78
    .line 79
    iget-object v2, v1, LR3/P;->b:Landroid/util/SparseArray;

    .line 80
    .line 81
    invoke-virtual {v2}, Landroid/util/SparseArray;->size()I

    .line 82
    .line 83
    .line 84
    move-result v4

    .line 85
    if-ge v5, v4, :cond_2

    .line 86
    .line 87
    invoke-virtual {v2, v5}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    iget-object v1, v1, LR3/P;->c:LJ3/E;

    .line 92
    .line 93
    invoke-virtual {v1, v2}, LJ3/E;->accept(Ljava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    add-int/lit8 v5, v5, 0x1

    .line 97
    .line 98
    goto :goto_2

    .line 99
    :cond_2
    iput v0, v1, LR3/P;->a:I

    .line 100
    .line 101
    invoke-virtual {v2}, Landroid/util/SparseArray;->clear()V

    .line 102
    .line 103
    .line 104
    if-eqz p1, :cond_3

    .line 105
    .line 106
    iput-object v3, p0, LR3/I;->C:Lz3/r;

    .line 107
    .line 108
    iput-object v3, p0, LR3/I;->D:Lz3/r;

    .line 109
    .line 110
    iput-boolean v6, p0, LR3/I;->A:Z

    .line 111
    .line 112
    iput-boolean v6, p0, LR3/I;->F:Z

    .line 113
    .line 114
    :cond_3
    return-void
.end method

.method public final declared-synchronized z(I)Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    monitor-enter p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    const/4 v0, 0x0

    .line 4
    :try_start_1
    iput v0, p0, LR3/I;->s:I

    .line 5
    .line 6
    iget-object v1, p0, LR3/I;->a:LR3/H;

    .line 7
    .line 8
    iget-object v2, v1, LR3/H;->d:LR3/H$a;

    .line 9
    .line 10
    iput-object v2, v1, LR3/H;->e:LR3/H$a;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 11
    .line 12
    :try_start_2
    monitor-exit p0

    .line 13
    iget v1, p0, LR3/I;->q:I

    .line 14
    .line 15
    if-lt p1, v1, :cond_2

    .line 16
    .line 17
    iget v2, p0, LR3/I;->p:I

    .line 18
    .line 19
    add-int/2addr v2, v1

    .line 20
    if-le p1, v2, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    iget v2, p0, LR3/I;->x:I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 24
    .line 25
    const/4 v3, -0x1

    .line 26
    if-eq v2, v3, :cond_1

    .line 27
    .line 28
    if-lt p1, v2, :cond_1

    .line 29
    .line 30
    monitor-exit p0

    .line 31
    return v0

    .line 32
    :cond_1
    const-wide/high16 v2, -0x8000000000000000L

    .line 33
    .line 34
    :try_start_3
    iput-wide v2, p0, LR3/I;->t:J

    .line 35
    .line 36
    sub-int/2addr p1, v1

    .line 37
    iput p1, p0, LR3/I;->s:I
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 38
    .line 39
    monitor-exit p0

    .line 40
    const/4 p0, 0x1

    .line 41
    return p0

    .line 42
    :catchall_0
    move-exception p1

    .line 43
    goto :goto_1

    .line 44
    :cond_2
    :goto_0
    monitor-exit p0

    .line 45
    return v0

    .line 46
    :catchall_1
    move-exception p1

    .line 47
    :try_start_4
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 48
    :try_start_5
    throw p1

    .line 49
    :goto_1
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 50
    throw p1
.end method
