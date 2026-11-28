.class public final LR3/e$b;
.super LR3/o;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LR3/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field public final f:J

.field public final g:J

.field public final h:J

.field public final i:Z


# direct methods
.method public constructor <init>(Lz3/M;JJZ)V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LR3/e$c;
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, LR3/o;-><init>(Lz3/M;)V

    .line 2
    .line 3
    .line 4
    const-wide/high16 v0, -0x8000000000000000L

    .line 5
    .line 6
    cmp-long v0, p4, v0

    .line 7
    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    cmp-long v1, p4, p2

    .line 11
    .line 12
    if-ltz v1, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    new-instance p0, LR3/e$c;

    .line 16
    .line 17
    const/4 p1, 0x2

    .line 18
    invoke-direct/range {p0 .. p5}, LR3/e$c;-><init>(IJJ)V

    .line 19
    .line 20
    .line 21
    throw p0

    .line 22
    :cond_1
    :goto_0
    invoke-virtual {p1}, Lz3/M;->h()I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    const/4 v2, 0x0

    .line 27
    const/4 v3, 0x1

    .line 28
    if-ne v1, v3, :cond_a

    .line 29
    .line 30
    new-instance v1, Lz3/M$d;

    .line 31
    .line 32
    invoke-direct {v1}, Lz3/M$d;-><init>()V

    .line 33
    .line 34
    .line 35
    const-wide/16 v4, 0x0

    .line 36
    .line 37
    invoke-virtual {p1, v2, v1, v4, v5}, Lz3/M;->m(ILz3/M$d;J)Lz3/M$d;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-static {v4, v5, p2, p3}, Ljava/lang/Math;->max(JJ)J

    .line 42
    .line 43
    .line 44
    move-result-wide p2

    .line 45
    if-nez p6, :cond_3

    .line 46
    .line 47
    iget-boolean p6, p1, Lz3/M$d;->l:Z

    .line 48
    .line 49
    if-nez p6, :cond_3

    .line 50
    .line 51
    cmp-long p6, p2, v4

    .line 52
    .line 53
    if-eqz p6, :cond_3

    .line 54
    .line 55
    iget-boolean p6, p1, Lz3/M$d;->i:Z

    .line 56
    .line 57
    if-eqz p6, :cond_2

    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_2
    new-instance p0, LR3/e$c;

    .line 61
    .line 62
    invoke-direct {p0, v3}, LR3/e$c;-><init>(I)V

    .line 63
    .line 64
    .line 65
    throw p0

    .line 66
    :cond_3
    :goto_1
    if-nez v0, :cond_4

    .line 67
    .line 68
    iget-wide p4, p1, Lz3/M$d;->n:J

    .line 69
    .line 70
    goto :goto_2

    .line 71
    :cond_4
    invoke-static {v4, v5, p4, p5}, Ljava/lang/Math;->max(JJ)J

    .line 72
    .line 73
    .line 74
    move-result-wide p4

    .line 75
    :goto_2
    iget-wide v0, p1, Lz3/M$d;->n:J

    .line 76
    .line 77
    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    cmp-long p6, v0, v4

    .line 83
    .line 84
    if-eqz p6, :cond_6

    .line 85
    .line 86
    cmp-long v6, p4, v0

    .line 87
    .line 88
    if-lez v6, :cond_5

    .line 89
    .line 90
    move-wide p4, v0

    .line 91
    :cond_5
    cmp-long v6, p2, p4

    .line 92
    .line 93
    if-lez v6, :cond_6

    .line 94
    .line 95
    move-wide p2, p4

    .line 96
    :cond_6
    iput-wide p2, p0, LR3/e$b;->f:J

    .line 97
    .line 98
    iput-wide p4, p0, LR3/e$b;->g:J

    .line 99
    .line 100
    cmp-long v6, p4, v4

    .line 101
    .line 102
    if-nez v6, :cond_7

    .line 103
    .line 104
    goto :goto_3

    .line 105
    :cond_7
    sub-long v4, p4, p2

    .line 106
    .line 107
    :goto_3
    iput-wide v4, p0, LR3/e$b;->h:J

    .line 108
    .line 109
    iget-boolean p1, p1, Lz3/M$d;->j:Z

    .line 110
    .line 111
    if-eqz p1, :cond_9

    .line 112
    .line 113
    if-eqz v6, :cond_8

    .line 114
    .line 115
    if-eqz p6, :cond_9

    .line 116
    .line 117
    cmp-long p1, p4, v0

    .line 118
    .line 119
    if-nez p1, :cond_9

    .line 120
    .line 121
    :cond_8
    move v2, v3

    .line 122
    :cond_9
    iput-boolean v2, p0, LR3/e$b;->i:Z

    .line 123
    .line 124
    return-void

    .line 125
    :cond_a
    new-instance p0, LR3/e$c;

    .line 126
    .line 127
    invoke-direct {p0, v2}, LR3/e$c;-><init>(I)V

    .line 128
    .line 129
    .line 130
    throw p0
.end method


# virtual methods
.method public final f(ILz3/M$b;Z)Lz3/M$b;
    .locals 10

    .line 1
    iget-object v2, p0, LR3/o;->e:Lz3/M;

    .line 2
    .line 3
    const/4 v3, 0x0

    .line 4
    invoke-virtual {v2, v3, p2, p3}, Lz3/M;->f(ILz3/M$b;Z)Lz3/M$b;

    .line 5
    .line 6
    .line 7
    iget-wide v2, p2, Lz3/M$b;->e:J

    .line 8
    .line 9
    iget-wide v4, p0, LR3/e$b;->f:J

    .line 10
    .line 11
    sub-long v6, v2, v4

    .line 12
    .line 13
    iget-wide v2, p0, LR3/e$b;->h:J

    .line 14
    .line 15
    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    cmp-long v0, v2, v4

    .line 21
    .line 22
    if-nez v0, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    sub-long v4, v2, v6

    .line 26
    .line 27
    :goto_0
    iget-object v0, p2, Lz3/M$b;->a:Ljava/lang/Object;

    .line 28
    .line 29
    iget-object v2, p2, Lz3/M$b;->b:Ljava/lang/Object;

    .line 30
    .line 31
    sget-object v8, Lz3/a;->f:Lz3/a;

    .line 32
    .line 33
    const/4 v9, 0x0

    .line 34
    const/4 v3, 0x0

    .line 35
    move-object v1, v0

    .line 36
    move-object v0, p2

    .line 37
    invoke-virtual/range {v0 .. v9}, Lz3/M$b;->i(Ljava/lang/Object;Ljava/lang/Object;IJJLz3/a;Z)V

    .line 38
    .line 39
    .line 40
    return-object p2
.end method

.method public final m(ILz3/M$d;J)Lz3/M$d;
    .locals 5

    .line 1
    const/4 p1, 0x0

    .line 2
    const-wide/16 p3, 0x0

    .line 3
    .line 4
    iget-object v0, p0, LR3/o;->e:Lz3/M;

    .line 5
    .line 6
    invoke-virtual {v0, p1, p2, p3, p4}, Lz3/M;->m(ILz3/M$d;J)Lz3/M$d;

    .line 7
    .line 8
    .line 9
    iget-wide p3, p2, Lz3/M$d;->q:J

    .line 10
    .line 11
    iget-wide v0, p0, LR3/e$b;->f:J

    .line 12
    .line 13
    add-long/2addr p3, v0

    .line 14
    iput-wide p3, p2, Lz3/M$d;->q:J

    .line 15
    .line 16
    iget-wide p3, p0, LR3/e$b;->h:J

    .line 17
    .line 18
    iput-wide p3, p2, Lz3/M$d;->n:J

    .line 19
    .line 20
    iget-boolean p1, p0, LR3/e$b;->i:Z

    .line 21
    .line 22
    iput-boolean p1, p2, Lz3/M$d;->j:Z

    .line 23
    .line 24
    iget-wide p3, p2, Lz3/M$d;->m:J

    .line 25
    .line 26
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    cmp-long p1, p3, v2

    .line 32
    .line 33
    if-eqz p1, :cond_1

    .line 34
    .line 35
    invoke-static {p3, p4, v0, v1}, Ljava/lang/Math;->max(JJ)J

    .line 36
    .line 37
    .line 38
    move-result-wide p3

    .line 39
    iput-wide p3, p2, Lz3/M$d;->m:J

    .line 40
    .line 41
    iget-wide p0, p0, LR3/e$b;->g:J

    .line 42
    .line 43
    cmp-long v4, p0, v2

    .line 44
    .line 45
    if-nez v4, :cond_0

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_0
    invoke-static {p3, p4, p0, p1}, Ljava/lang/Math;->min(JJ)J

    .line 49
    .line 50
    .line 51
    move-result-wide p3

    .line 52
    :goto_0
    sub-long/2addr p3, v0

    .line 53
    iput-wide p3, p2, Lz3/M$d;->m:J

    .line 54
    .line 55
    :cond_1
    invoke-static {v0, v1}, LC3/d0;->e0(J)J

    .line 56
    .line 57
    .line 58
    move-result-wide p0

    .line 59
    iget-wide p3, p2, Lz3/M$d;->f:J

    .line 60
    .line 61
    cmp-long v0, p3, v2

    .line 62
    .line 63
    if-eqz v0, :cond_2

    .line 64
    .line 65
    add-long/2addr p3, p0

    .line 66
    iput-wide p3, p2, Lz3/M$d;->f:J

    .line 67
    .line 68
    :cond_2
    iget-wide p3, p2, Lz3/M$d;->g:J

    .line 69
    .line 70
    cmp-long v0, p3, v2

    .line 71
    .line 72
    if-eqz v0, :cond_3

    .line 73
    .line 74
    add-long/2addr p3, p0

    .line 75
    iput-wide p3, p2, Lz3/M$d;->g:J

    .line 76
    .line 77
    :cond_3
    return-object p2
.end method
