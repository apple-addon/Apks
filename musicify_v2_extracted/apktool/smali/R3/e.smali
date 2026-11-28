.class public final LR3/e;
.super LR3/V;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LR3/e$a;,
        LR3/e$c;,
        LR3/e$b;
    }
.end annotation


# instance fields
.field public final l:J

.field public final m:J

.field public final n:Z

.field public final o:Z

.field public final p:Z

.field public final q:Z

.field public final r:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "LR3/d;",
            ">;"
        }
    .end annotation
.end field

.field public final s:Lz3/M$d;

.field public t:LR3/e$b;

.field public u:LR3/e$c;

.field public v:J

.field public w:J


# direct methods
.method public constructor <init>(LR3/e$a;)V
    .locals 2

    .line 1
    iget-object v0, p1, LR3/e$a;->a:LR3/v;

    .line 2
    .line 3
    invoke-direct {p0, v0}, LR3/V;-><init>(LR3/v;)V

    .line 4
    .line 5
    .line 6
    iget-wide v0, p1, LR3/e$a;->b:J

    .line 7
    .line 8
    iput-wide v0, p0, LR3/e;->l:J

    .line 9
    .line 10
    iget-wide v0, p1, LR3/e$a;->c:J

    .line 11
    .line 12
    iput-wide v0, p0, LR3/e;->m:J

    .line 13
    .line 14
    iget-boolean v0, p1, LR3/e$a;->d:Z

    .line 15
    .line 16
    iput-boolean v0, p0, LR3/e;->n:Z

    .line 17
    .line 18
    iget-boolean v0, p1, LR3/e$a;->e:Z

    .line 19
    .line 20
    iput-boolean v0, p0, LR3/e;->o:Z

    .line 21
    .line 22
    iget-boolean v0, p1, LR3/e$a;->f:Z

    .line 23
    .line 24
    iput-boolean v0, p0, LR3/e;->p:Z

    .line 25
    .line 26
    iget-boolean p1, p1, LR3/e$a;->g:Z

    .line 27
    .line 28
    iput-boolean p1, p0, LR3/e;->q:Z

    .line 29
    .line 30
    new-instance p1, Ljava/util/ArrayList;

    .line 31
    .line 32
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 33
    .line 34
    .line 35
    iput-object p1, p0, LR3/e;->r:Ljava/util/ArrayList;

    .line 36
    .line 37
    new-instance p1, Lz3/M$d;

    .line 38
    .line 39
    invoke-direct {p1}, Lz3/M$d;-><init>()V

    .line 40
    .line 41
    .line 42
    iput-object p1, p0, LR3/e;->s:Lz3/M$d;

    .line 43
    .line 44
    return-void
.end method


# virtual methods
.method public final A(Lz3/M;)V
    .locals 1

    .line 1
    iget-object v0, p0, LR3/e;->u:LR3/e$c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-virtual {p0, p1}, LR3/e;->D(Lz3/M;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final D(Lz3/M;)V
    .locals 17

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    const/4 v2, 0x0

    .line 4
    iget-object v0, v1, LR3/e;->s:Lz3/M$d;

    .line 5
    .line 6
    move-object/from16 v4, p1

    .line 7
    .line 8
    invoke-virtual {v4, v2, v0}, Lz3/M;->n(ILz3/M$d;)V

    .line 9
    .line 10
    .line 11
    iget-wide v5, v0, Lz3/M$d;->q:J

    .line 12
    .line 13
    iget-object v3, v1, LR3/e;->t:LR3/e$b;

    .line 14
    .line 15
    iget-object v10, v1, LR3/e;->r:Ljava/util/ArrayList;

    .line 16
    .line 17
    iget-wide v7, v1, LR3/e;->m:J

    .line 18
    .line 19
    const-wide/high16 v11, -0x8000000000000000L

    .line 20
    .line 21
    if-eqz v3, :cond_2

    .line 22
    .line 23
    invoke-virtual {v10}, Ljava/util/ArrayList;->isEmpty()Z

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    if-nez v3, :cond_2

    .line 28
    .line 29
    iget-boolean v3, v1, LR3/e;->o:Z

    .line 30
    .line 31
    if-eqz v3, :cond_0

    .line 32
    .line 33
    goto :goto_2

    .line 34
    :cond_0
    iget-wide v13, v1, LR3/e;->v:J

    .line 35
    .line 36
    sub-long/2addr v13, v5

    .line 37
    cmp-long v0, v7, v11

    .line 38
    .line 39
    if-nez v0, :cond_1

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    iget-wide v7, v1, LR3/e;->w:J

    .line 43
    .line 44
    sub-long v11, v7, v5

    .line 45
    .line 46
    :goto_0
    move-wide v7, v11

    .line 47
    :goto_1
    move-wide v5, v13

    .line 48
    goto :goto_7

    .line 49
    :cond_2
    :goto_2
    iget-boolean v3, v1, LR3/e;->p:Z

    .line 50
    .line 51
    iget-wide v13, v1, LR3/e;->l:J

    .line 52
    .line 53
    if-eqz v3, :cond_3

    .line 54
    .line 55
    iget-wide v2, v0, Lz3/M$d;->m:J

    .line 56
    .line 57
    add-long/2addr v13, v2

    .line 58
    add-long/2addr v2, v7

    .line 59
    :goto_3
    move-wide v15, v11

    .line 60
    goto :goto_4

    .line 61
    :cond_3
    move-wide v2, v7

    .line 62
    goto :goto_3

    .line 63
    :goto_4
    add-long v11, v5, v13

    .line 64
    .line 65
    iput-wide v11, v1, LR3/e;->v:J

    .line 66
    .line 67
    cmp-long v0, v7, v15

    .line 68
    .line 69
    if-nez v0, :cond_4

    .line 70
    .line 71
    move-wide v11, v15

    .line 72
    goto :goto_5

    .line 73
    :cond_4
    add-long v11, v5, v2

    .line 74
    .line 75
    :goto_5
    iput-wide v11, v1, LR3/e;->w:J

    .line 76
    .line 77
    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    .line 78
    .line 79
    .line 80
    move-result v0

    .line 81
    const/4 v5, 0x0

    .line 82
    :goto_6
    if-ge v5, v0, :cond_5

    .line 83
    .line 84
    invoke-virtual {v10, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v6

    .line 88
    check-cast v6, LR3/d;

    .line 89
    .line 90
    iget-wide v7, v1, LR3/e;->v:J

    .line 91
    .line 92
    iget-wide v11, v1, LR3/e;->w:J

    .line 93
    .line 94
    iput-wide v7, v6, LR3/d;->f:J

    .line 95
    .line 96
    iput-wide v11, v6, LR3/d;->g:J

    .line 97
    .line 98
    add-int/lit8 v5, v5, 0x1

    .line 99
    .line 100
    goto :goto_6

    .line 101
    :cond_5
    move-wide v7, v2

    .line 102
    goto :goto_1

    .line 103
    :goto_7
    :try_start_0
    new-instance v3, LR3/e$b;

    .line 104
    .line 105
    iget-boolean v9, v1, LR3/e;->q:Z

    .line 106
    .line 107
    invoke-direct/range {v3 .. v9}, LR3/e$b;-><init>(Lz3/M;JJZ)V

    .line 108
    .line 109
    .line 110
    iput-object v3, v1, LR3/e;->t:LR3/e$b;
    :try_end_0
    .catch LR3/e$c; {:try_start_0 .. :try_end_0} :catch_0

    .line 111
    .line 112
    invoke-virtual {v1, v3}, LR3/a;->s(Lz3/M;)V

    .line 113
    .line 114
    .line 115
    return-void

    .line 116
    :catch_0
    move-exception v0

    .line 117
    iput-object v0, v1, LR3/e;->u:LR3/e$c;

    .line 118
    .line 119
    const/4 v2, 0x0

    .line 120
    :goto_8
    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    .line 121
    .line 122
    .line 123
    move-result v0

    .line 124
    if-ge v2, v0, :cond_6

    .line 125
    .line 126
    invoke-virtual {v10, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    check-cast v0, LR3/d;

    .line 131
    .line 132
    iget-object v3, v1, LR3/e;->u:LR3/e$c;

    .line 133
    .line 134
    iput-object v3, v0, LR3/d;->h:LR3/e$c;

    .line 135
    .line 136
    add-int/lit8 v2, v2, 0x1

    .line 137
    .line 138
    goto :goto_8

    .line 139
    :cond_6
    return-void
.end method

.method public final g(Lz3/w;)Z
    .locals 2

    .line 1
    iget-object p0, p0, LR3/V;->k:LR3/v;

    .line 2
    .line 3
    invoke-interface {p0}, LR3/v;->b()Lz3/w;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v0, v0, Lz3/w;->e:Lz3/w$d;

    .line 8
    .line 9
    iget-object v1, p1, Lz3/w;->e:Lz3/w$d;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lz3/w$c;->equals(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-interface {p0, p1}, LR3/v;->g(Lz3/w;)Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    if-eqz p0, :cond_0

    .line 22
    .line 23
    const/4 p0, 0x1

    .line 24
    return p0

    .line 25
    :cond_0
    const/4 p0, 0x0

    .line 26
    return p0
.end method

.method public final h(LR3/v$b;LV3/b;J)LR3/u;
    .locals 7

    .line 1
    new-instance v0, LR3/d;

    .line 2
    .line 3
    iget-object v1, p0, LR3/V;->k:LR3/v;

    .line 4
    .line 5
    invoke-interface {v1, p1, p2, p3, p4}, LR3/v;->h(LR3/v$b;LV3/b;J)LR3/u;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-wide v3, p0, LR3/e;->v:J

    .line 10
    .line 11
    iget-wide v5, p0, LR3/e;->w:J

    .line 12
    .line 13
    iget-boolean v2, p0, LR3/e;->n:Z

    .line 14
    .line 15
    invoke-direct/range {v0 .. v6}, LR3/d;-><init>(LR3/u;ZJJ)V

    .line 16
    .line 17
    .line 18
    iget-object p0, p0, LR3/e;->r:Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    return-object v0
.end method

.method public final j(LR3/u;)V
    .locals 2

    .line 1
    iget-object v0, p0, LR3/e;->r:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    invoke-static {v1}, LF3/m;->y(Z)V

    .line 8
    .line 9
    .line 10
    check-cast p1, LR3/d;

    .line 11
    .line 12
    iget-object p1, p1, LR3/d;->a:LR3/u;

    .line 13
    .line 14
    iget-object v1, p0, LR3/V;->k:LR3/v;

    .line 15
    .line 16
    invoke-interface {v1, p1}, LR3/v;->j(LR3/u;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    if-eqz p1, :cond_0

    .line 24
    .line 25
    iget-boolean p1, p0, LR3/e;->o:Z

    .line 26
    .line 27
    if-nez p1, :cond_0

    .line 28
    .line 29
    iget-object p1, p0, LR3/e;->t:LR3/e$b;

    .line 30
    .line 31
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    .line 33
    .line 34
    iget-object p1, p1, LR3/o;->e:Lz3/M;

    .line 35
    .line 36
    invoke-virtual {p0, p1}, LR3/e;->D(Lz3/M;)V

    .line 37
    .line 38
    .line 39
    :cond_0
    return-void
.end method

.method public final maybeThrowSourceInfoRefreshError()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LR3/e;->u:LR3/e$c;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-super {p0}, LR3/g;->maybeThrowSourceInfoRefreshError()V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    throw v0
.end method

.method public final t()V
    .locals 1

    .line 1
    invoke-super {p0}, LR3/g;->t()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, LR3/e;->u:LR3/e$c;

    .line 6
    .line 7
    iput-object v0, p0, LR3/e;->t:LR3/e$b;

    .line 8
    .line 9
    return-void
.end method
