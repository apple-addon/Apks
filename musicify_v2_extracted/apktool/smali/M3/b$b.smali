.class public final LM3/b$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LV3/j$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LM3/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LV3/j$a<",
        "LV3/k<",
        "LM3/g;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final a:Landroid/net/Uri;

.field public final b:Ljava/lang/String;

.field public final c:LV3/j;

.field public final d:LF3/f;

.field public e:LM3/d;

.field public f:J

.field public g:J

.field public h:J

.field public j:J

.field public k:Z

.field public l:Ljava/io/IOException;

.field public x:Z

.field public final synthetic y:LM3/b;


# direct methods
.method public constructor <init>(LM3/b;Landroid/net/Uri;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LM3/b$b;->y:LM3/b;

    .line 5
    .line 6
    iput-object p2, p0, LM3/b$b;->a:Landroid/net/Uri;

    .line 7
    .line 8
    iput-object p3, p0, LM3/b$b;->b:Ljava/lang/String;

    .line 9
    .line 10
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    new-instance p2, LV3/j;

    .line 14
    .line 15
    const-string p3, "DefaultHlsPlaylistTracker:MediaPlaylist"

    .line 16
    .line 17
    invoke-direct {p2, p3}, LV3/j;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    iput-object p2, p0, LM3/b$b;->c:LV3/j;

    .line 21
    .line 22
    iget-object p1, p1, LM3/b;->a:LL3/c;

    .line 23
    .line 24
    iget-object p1, p1, LL3/c;->a:LF3/f$a;

    .line 25
    .line 26
    invoke-interface {p1}, LF3/f$a;->createDataSource()LF3/f;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    iput-object p1, p0, LM3/b$b;->d:LF3/f;

    .line 31
    .line 32
    return-void
.end method


# virtual methods
.method public final a()Landroid/net/Uri;
    .locals 8

    .line 1
    iget-object v0, p0, LM3/b$b;->e:LM3/d;

    .line 2
    .line 3
    iget-object v1, p0, LM3/b$b;->a:Landroid/net/Uri;

    .line 4
    .line 5
    if-eqz v0, :cond_5

    .line 6
    .line 7
    iget-object v0, v0, LM3/d;->v:LM3/d$g;

    .line 8
    .line 9
    iget-wide v2, v0, LM3/d$g;->a:J

    .line 10
    .line 11
    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    cmp-long v2, v2, v4

    .line 17
    .line 18
    if-nez v2, :cond_0

    .line 19
    .line 20
    iget-boolean v0, v0, LM3/d$g;->e:Z

    .line 21
    .line 22
    if-nez v0, :cond_0

    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_0
    invoke-virtual {v1}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    iget-object v1, p0, LM3/b$b;->e:LM3/d;

    .line 30
    .line 31
    iget-object v2, v1, LM3/d;->v:LM3/d$g;

    .line 32
    .line 33
    iget-boolean v2, v2, LM3/d$g;->e:Z

    .line 34
    .line 35
    if-eqz v2, :cond_2

    .line 36
    .line 37
    iget-object v2, v1, LM3/d;->r:LUf/E;

    .line 38
    .line 39
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    int-to-long v2, v2

    .line 44
    iget-wide v6, v1, LM3/d;->k:J

    .line 45
    .line 46
    add-long/2addr v6, v2

    .line 47
    const-string v1, "_HLS_msn"

    .line 48
    .line 49
    invoke-static {v6, v7}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    invoke-virtual {v0, v1, v2}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 54
    .line 55
    .line 56
    iget-object v1, p0, LM3/b$b;->e:LM3/d;

    .line 57
    .line 58
    iget-wide v2, v1, LM3/d;->n:J

    .line 59
    .line 60
    cmp-long v2, v2, v4

    .line 61
    .line 62
    if-eqz v2, :cond_2

    .line 63
    .line 64
    iget-object v1, v1, LM3/d;->s:LUf/E;

    .line 65
    .line 66
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 67
    .line 68
    .line 69
    move-result v2

    .line 70
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 71
    .line 72
    .line 73
    move-result v3

    .line 74
    if-nez v3, :cond_1

    .line 75
    .line 76
    invoke-static {v1}, LRe/M;->d(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    check-cast v1, LM3/d$c;

    .line 81
    .line 82
    iget-boolean v1, v1, LM3/d$c;->y:Z

    .line 83
    .line 84
    if-eqz v1, :cond_1

    .line 85
    .line 86
    add-int/lit8 v2, v2, -0x1

    .line 87
    .line 88
    :cond_1
    const-string v1, "_HLS_part"

    .line 89
    .line 90
    invoke-static {v2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v2

    .line 94
    invoke-virtual {v0, v1, v2}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 95
    .line 96
    .line 97
    :cond_2
    iget-object p0, p0, LM3/b$b;->e:LM3/d;

    .line 98
    .line 99
    iget-object p0, p0, LM3/d;->v:LM3/d$g;

    .line 100
    .line 101
    iget-wide v1, p0, LM3/d$g;->a:J

    .line 102
    .line 103
    cmp-long v1, v1, v4

    .line 104
    .line 105
    if-eqz v1, :cond_4

    .line 106
    .line 107
    iget-boolean p0, p0, LM3/d$g;->b:Z

    .line 108
    .line 109
    if-eqz p0, :cond_3

    .line 110
    .line 111
    const-string p0, "v2"

    .line 112
    .line 113
    goto :goto_0

    .line 114
    :cond_3
    const-string p0, "YES"

    .line 115
    .line 116
    :goto_0
    const-string v1, "_HLS_skip"

    .line 117
    .line 118
    invoke-virtual {v0, v1, p0}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 119
    .line 120
    .line 121
    :cond_4
    invoke-virtual {v0}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 122
    .line 123
    .line 124
    move-result-object p0

    .line 125
    return-object p0

    .line 126
    :cond_5
    :goto_1
    return-object v1
.end method

.method public final b(Landroid/net/Uri;)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, LM3/b$b;->y:LM3/b;

    .line 4
    .line 5
    iget-object v2, v1, LM3/b;->b:LM3/i;

    .line 6
    .line 7
    iget-object v3, v1, LM3/b;->k:LM3/f;

    .line 8
    .line 9
    iget-object v4, v0, LM3/b$b;->e:LM3/d;

    .line 10
    .line 11
    invoke-interface {v2, v3, v4}, LM3/i;->a(LM3/f;LM3/d;)LV3/k$a;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    sget-object v15, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    .line 16
    .line 17
    const-string v3, "The uri must be set."

    .line 18
    .line 19
    move-object/from16 v4, p1

    .line 20
    .line 21
    invoke-static {v4, v3}, LF3/m;->u(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    new-instance v3, LF3/n;

    .line 25
    .line 26
    const/4 v13, 0x0

    .line 27
    const/4 v14, 0x1

    .line 28
    const-wide/16 v7, 0x0

    .line 29
    .line 30
    const/4 v5, 0x1

    .line 31
    const/4 v6, 0x0

    .line 32
    const-wide/16 v9, 0x0

    .line 33
    .line 34
    const-wide/16 v11, -0x1

    .line 35
    .line 36
    invoke-direct/range {v3 .. v15}, LF3/n;-><init>(Landroid/net/Uri;I[BJJJLjava/lang/String;ILjava/util/Map;)V

    .line 37
    .line 38
    .line 39
    new-instance v4, LV3/k;

    .line 40
    .line 41
    iget-object v5, v0, LM3/b$b;->d:LF3/f;

    .line 42
    .line 43
    invoke-direct {v4, v5, v3, v2}, LV3/k;-><init>(LF3/f;LF3/n;LV3/k$a;)V

    .line 44
    .line 45
    .line 46
    iget v2, v4, LV3/k;->c:I

    .line 47
    .line 48
    iget-object v1, v1, LM3/b;->c:LV3/h;

    .line 49
    .line 50
    invoke-virtual {v1, v2}, LV3/h;->getMinimumLoadableRetryCount(I)I

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    iget-object v2, v0, LM3/b$b;->c:LV3/j;

    .line 55
    .line 56
    invoke-virtual {v2, v4, v0, v1}, LV3/j;->d(LV3/j$d;LV3/j$a;I)V

    .line 57
    .line 58
    .line 59
    return-void
.end method

.method public final c(LV3/j$d;JJZ)V
    .locals 11

    .line 1
    check-cast p1, LV3/k;

    .line 2
    .line 3
    new-instance v0, LR3/q;

    .line 4
    .line 5
    iget-wide v1, p1, LV3/k;->a:J

    .line 6
    .line 7
    iget-object v1, p1, LV3/k;->d:LF3/A;

    .line 8
    .line 9
    iget-object v2, v1, LF3/A;->c:Landroid/net/Uri;

    .line 10
    .line 11
    iget-object v3, v1, LF3/A;->d:Ljava/util/Map;

    .line 12
    .line 13
    iget-wide v8, v1, LF3/A;->b:J

    .line 14
    .line 15
    iget-object v1, p1, LV3/k;->b:LF3/n;

    .line 16
    .line 17
    move-wide v4, p2

    .line 18
    move-wide v6, p4

    .line 19
    invoke-direct/range {v0 .. v9}, LR3/q;-><init>(LF3/n;Landroid/net/Uri;Ljava/util/Map;JJJ)V

    .line 20
    .line 21
    .line 22
    iget-object p0, p0, LM3/b$b;->y:LM3/b;

    .line 23
    .line 24
    iget-object p1, p0, LM3/b;->c:LV3/h;

    .line 25
    .line 26
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    .line 28
    .line 29
    iget-object p0, p0, LM3/b;->f:LR3/z$a;

    .line 30
    .line 31
    const-wide v7, -0x7fffffffffffffffL    # -4.9E-324

    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    const-wide v9, -0x7fffffffffffffffL    # -4.9E-324

    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    const/4 v2, 0x4

    .line 42
    const/4 v3, -0x1

    .line 43
    const/4 v4, 0x0

    .line 44
    const/4 v5, 0x0

    .line 45
    const/4 v6, 0x0

    .line 46
    move-object v1, v0

    .line 47
    move-object v0, p0

    .line 48
    invoke-virtual/range {v0 .. v10}, LR3/z$a;->b(LR3/q;IILz3/r;ILjava/lang/Object;JJ)V

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method public final d(Landroid/net/Uri;)V
    .locals 7

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    iput-wide v0, p0, LM3/b$b;->j:J

    .line 4
    .line 5
    iget-boolean v0, p0, LM3/b$b;->k:Z

    .line 6
    .line 7
    if-nez v0, :cond_2

    .line 8
    .line 9
    iget-object v0, p0, LM3/b$b;->c:LV3/j;

    .line 10
    .line 11
    invoke-virtual {v0}, LV3/j;->b()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-nez v1, :cond_2

    .line 16
    .line 17
    iget-object v0, v0, LV3/j;->c:Ljava/io/IOException;

    .line 18
    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 23
    .line 24
    .line 25
    move-result-wide v0

    .line 26
    iget-wide v2, p0, LM3/b$b;->h:J

    .line 27
    .line 28
    cmp-long v4, v0, v2

    .line 29
    .line 30
    if-gez v4, :cond_1

    .line 31
    .line 32
    const/4 v4, 0x1

    .line 33
    iput-boolean v4, p0, LM3/b$b;->k:Z

    .line 34
    .line 35
    iget-object v4, p0, LM3/b$b;->y:LM3/b;

    .line 36
    .line 37
    iget-object v4, v4, LM3/b;->h:Landroid/os/Handler;

    .line 38
    .line 39
    new-instance v5, LC3/X;

    .line 40
    .line 41
    const/4 v6, 0x1

    .line 42
    invoke-direct {v5, p0, v6, p1}, LC3/X;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    sub-long/2addr v2, v0

    .line 46
    invoke-virtual {v4, v5, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 47
    .line 48
    .line 49
    return-void

    .line 50
    :cond_1
    invoke-virtual {p0, p1}, LM3/b$b;->b(Landroid/net/Uri;)V

    .line 51
    .line 52
    .line 53
    :cond_2
    return-void
.end method

.method public final e(LV3/j$d;JJI)V
    .locals 16

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    check-cast v0, LV3/k;

    .line 4
    .line 5
    if-nez p6, :cond_0

    .line 6
    .line 7
    new-instance v1, LR3/q;

    .line 8
    .line 9
    iget-wide v2, v0, LV3/k;->a:J

    .line 10
    .line 11
    iget-object v2, v0, LV3/k;->b:LF3/n;

    .line 12
    .line 13
    move-wide/from16 v7, p2

    .line 14
    .line 15
    invoke-direct {v1, v2, v7, v8}, LR3/q;-><init>(LF3/n;J)V

    .line 16
    .line 17
    .line 18
    move-object v5, v1

    .line 19
    :goto_0
    move-object/from16 v1, p0

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_0
    move-wide/from16 v7, p2

    .line 23
    .line 24
    new-instance v3, LR3/q;

    .line 25
    .line 26
    iget-wide v1, v0, LV3/k;->a:J

    .line 27
    .line 28
    iget-object v1, v0, LV3/k;->d:LF3/A;

    .line 29
    .line 30
    iget-object v5, v1, LF3/A;->c:Landroid/net/Uri;

    .line 31
    .line 32
    iget-object v6, v1, LF3/A;->d:Ljava/util/Map;

    .line 33
    .line 34
    iget-wide v11, v1, LF3/A;->b:J

    .line 35
    .line 36
    iget-object v4, v0, LV3/k;->b:LF3/n;

    .line 37
    .line 38
    move-wide/from16 v9, p4

    .line 39
    .line 40
    invoke-direct/range {v3 .. v12}, LR3/q;-><init>(LF3/n;Landroid/net/Uri;Ljava/util/Map;JJJ)V

    .line 41
    .line 42
    .line 43
    move-object v5, v3

    .line 44
    goto :goto_0

    .line 45
    :goto_1
    iget-object v1, v1, LM3/b$b;->y:LM3/b;

    .line 46
    .line 47
    iget-object v4, v1, LM3/b;->f:LR3/z$a;

    .line 48
    .line 49
    iget v6, v0, LV3/k;->c:I

    .line 50
    .line 51
    const-wide v11, -0x7fffffffffffffffL    # -4.9E-324

    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    const-wide v13, -0x7fffffffffffffffL    # -4.9E-324

    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    const/4 v7, -0x1

    .line 62
    const/4 v8, 0x0

    .line 63
    const/4 v9, 0x0

    .line 64
    const/4 v10, 0x0

    .line 65
    move/from16 v15, p6

    .line 66
    .line 67
    invoke-virtual/range {v4 .. v15}, LR3/z$a;->e(LR3/q;IILz3/r;ILjava/lang/Object;JJI)V

    .line 68
    .line 69
    .line 70
    return-void
.end method

.method public final f(LV3/j$d;JJ)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, LV3/k;

    .line 6
    .line 7
    iget-object v2, v1, LV3/k;->f:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v2, LM3/g;

    .line 10
    .line 11
    new-instance v4, LR3/q;

    .line 12
    .line 13
    move-object v3, v4

    .line 14
    iget-object v4, v1, LV3/k;->b:LF3/n;

    .line 15
    .line 16
    iget-object v1, v1, LV3/k;->d:LF3/A;

    .line 17
    .line 18
    iget-object v5, v1, LF3/A;->c:Landroid/net/Uri;

    .line 19
    .line 20
    iget-object v6, v1, LF3/A;->d:Ljava/util/Map;

    .line 21
    .line 22
    iget-wide v11, v1, LF3/A;->b:J

    .line 23
    .line 24
    move-wide/from16 v7, p2

    .line 25
    .line 26
    move-wide/from16 v9, p4

    .line 27
    .line 28
    invoke-direct/range {v3 .. v12}, LR3/q;-><init>(LF3/n;Landroid/net/Uri;Ljava/util/Map;JJJ)V

    .line 29
    .line 30
    .line 31
    instance-of v1, v2, LM3/d;

    .line 32
    .line 33
    if-eqz v1, :cond_0

    .line 34
    .line 35
    check-cast v2, LM3/d;

    .line 36
    .line 37
    invoke-virtual {v0, v2, v3}, LM3/b$b;->g(LM3/d;LR3/q;)V

    .line 38
    .line 39
    .line 40
    iget-object v1, v0, LM3/b$b;->y:LM3/b;

    .line 41
    .line 42
    iget-object v1, v1, LM3/b;->f:LR3/z$a;

    .line 43
    .line 44
    const-wide v10, -0x7fffffffffffffffL    # -4.9E-324

    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    const-wide v12, -0x7fffffffffffffffL    # -4.9E-324

    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    const/4 v5, 0x4

    .line 55
    const/4 v6, -0x1

    .line 56
    const/4 v7, 0x0

    .line 57
    const/4 v8, 0x0

    .line 58
    const/4 v9, 0x0

    .line 59
    move-object v4, v3

    .line 60
    move-object v3, v1

    .line 61
    invoke-virtual/range {v3 .. v13}, LR3/z$a;->c(LR3/q;IILz3/r;ILjava/lang/Object;JJ)V

    .line 62
    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_0
    const-string v1, "Loaded playlist has unexpected type."

    .line 66
    .line 67
    invoke-static {v1}, Lz3/B;->b(Ljava/lang/String;)Lz3/B;

    .line 68
    .line 69
    .line 70
    move-result-object v14

    .line 71
    iput-object v14, v0, LM3/b$b;->l:Ljava/io/IOException;

    .line 72
    .line 73
    iget-object v1, v0, LM3/b$b;->y:LM3/b;

    .line 74
    .line 75
    iget-object v1, v1, LM3/b;->f:LR3/z$a;

    .line 76
    .line 77
    const-wide v10, -0x7fffffffffffffffL    # -4.9E-324

    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    const-wide v12, -0x7fffffffffffffffL    # -4.9E-324

    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    const/4 v5, 0x4

    .line 88
    const/4 v6, -0x1

    .line 89
    const/4 v7, 0x0

    .line 90
    const/4 v8, 0x0

    .line 91
    const/4 v9, 0x0

    .line 92
    const/4 v15, 0x1

    .line 93
    move-object v4, v3

    .line 94
    move-object v3, v1

    .line 95
    invoke-virtual/range {v3 .. v15}, LR3/z$a;->d(LR3/q;IILz3/r;ILjava/lang/Object;JJLjava/io/IOException;Z)V

    .line 96
    .line 97
    .line 98
    :goto_0
    iget-object v0, v0, LM3/b$b;->y:LM3/b;

    .line 99
    .line 100
    iget-object v0, v0, LM3/b;->c:LV3/h;

    .line 101
    .line 102
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 103
    .line 104
    .line 105
    return-void
.end method

.method public final g(LM3/d;LR3/q;)V
    .locals 70

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v0, LM3/b$b;->e:LM3/d;

    .line 6
    .line 7
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 8
    .line 9
    .line 10
    move-result-wide v3

    .line 11
    iput-wide v3, v0, LM3/b$b;->f:J

    .line 12
    .line 13
    iget-object v5, v0, LM3/b$b;->y:LM3/b;

    .line 14
    .line 15
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    if-eqz v2, :cond_6

    .line 19
    .line 20
    iget-wide v10, v1, LM3/d;->k:J

    .line 21
    .line 22
    iget-wide v12, v2, LM3/d;->k:J

    .line 23
    .line 24
    cmp-long v10, v10, v12

    .line 25
    .line 26
    if-lez v10, :cond_0

    .line 27
    .line 28
    goto/16 :goto_1

    .line 29
    .line 30
    :cond_0
    iget-boolean v11, v2, LM3/d;->o:Z

    .line 31
    .line 32
    iget-object v12, v2, LM3/d;->s:LUf/E;

    .line 33
    .line 34
    iget-object v13, v2, LM3/d;->r:LUf/E;

    .line 35
    .line 36
    iget-boolean v14, v1, LM3/d;->o:Z

    .line 37
    .line 38
    if-gez v10, :cond_1

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_1
    iget-object v10, v1, LM3/d;->r:LUf/E;

    .line 42
    .line 43
    invoke-interface {v10}, Ljava/util/List;->size()I

    .line 44
    .line 45
    .line 46
    move-result v10

    .line 47
    invoke-interface {v13}, Ljava/util/List;->size()I

    .line 48
    .line 49
    .line 50
    move-result v15

    .line 51
    sub-int/2addr v10, v15

    .line 52
    if-eqz v10, :cond_2

    .line 53
    .line 54
    if-lez v10, :cond_3

    .line 55
    .line 56
    goto/16 :goto_1

    .line 57
    .line 58
    :cond_2
    iget-object v10, v1, LM3/d;->s:LUf/E;

    .line 59
    .line 60
    invoke-interface {v10}, Ljava/util/List;->size()I

    .line 61
    .line 62
    .line 63
    move-result v10

    .line 64
    invoke-interface {v12}, Ljava/util/List;->size()I

    .line 65
    .line 66
    .line 67
    move-result v15

    .line 68
    if-gt v10, v15, :cond_7

    .line 69
    .line 70
    if-ne v10, v15, :cond_3

    .line 71
    .line 72
    if-eqz v14, :cond_3

    .line 73
    .line 74
    if-nez v11, :cond_3

    .line 75
    .line 76
    goto :goto_1

    .line 77
    :cond_3
    :goto_0
    if-eqz v14, :cond_4

    .line 78
    .line 79
    if-eqz v11, :cond_5

    .line 80
    .line 81
    :cond_4
    move-object v12, v2

    .line 82
    goto/16 :goto_b

    .line 83
    .line 84
    :cond_5
    move-object/from16 v35, v12

    .line 85
    .line 86
    new-instance v12, LM3/d;

    .line 87
    .line 88
    iget-object v10, v2, LM3/d;->x:LUf/E;

    .line 89
    .line 90
    iget-object v11, v2, LM3/d;->y:LM3/d$e;

    .line 91
    .line 92
    move-object/from16 v34, v13

    .line 93
    .line 94
    iget v13, v2, LM3/d;->d:I

    .line 95
    .line 96
    iget-object v14, v2, LM3/g;->a:Ljava/lang/String;

    .line 97
    .line 98
    iget-object v15, v2, LM3/g;->b:Ljava/util/List;

    .line 99
    .line 100
    iget-wide v8, v2, LM3/d;->e:J

    .line 101
    .line 102
    iget-boolean v6, v2, LM3/d;->g:Z

    .line 103
    .line 104
    move-wide/from16 v16, v8

    .line 105
    .line 106
    iget-wide v7, v2, LM3/d;->h:J

    .line 107
    .line 108
    iget-boolean v9, v2, LM3/d;->i:Z

    .line 109
    .line 110
    move/from16 v18, v6

    .line 111
    .line 112
    iget v6, v2, LM3/d;->j:I

    .line 113
    .line 114
    move/from16 v22, v6

    .line 115
    .line 116
    move-wide/from16 v19, v7

    .line 117
    .line 118
    iget-wide v6, v2, LM3/d;->k:J

    .line 119
    .line 120
    iget v8, v2, LM3/d;->l:I

    .line 121
    .line 122
    move-wide/from16 v23, v6

    .line 123
    .line 124
    iget-wide v6, v2, LM3/d;->m:J

    .line 125
    .line 126
    move-wide/from16 v26, v6

    .line 127
    .line 128
    iget-wide v6, v2, LM3/d;->n:J

    .line 129
    .line 130
    move-wide/from16 v28, v6

    .line 131
    .line 132
    iget-boolean v6, v2, LM3/g;->c:Z

    .line 133
    .line 134
    const/16 v31, 0x1

    .line 135
    .line 136
    iget-boolean v7, v2, LM3/d;->p:Z

    .line 137
    .line 138
    move/from16 v30, v6

    .line 139
    .line 140
    iget-object v6, v2, LM3/d;->q:Lz3/p;

    .line 141
    .line 142
    move-object/from16 v33, v6

    .line 143
    .line 144
    iget-object v6, v2, LM3/d;->v:LM3/d$g;

    .line 145
    .line 146
    move-object/from16 v36, v6

    .line 147
    .line 148
    iget-object v6, v2, LM3/d;->t:LUf/G;

    .line 149
    .line 150
    move-object/from16 v37, v6

    .line 151
    .line 152
    iget-object v6, v2, LM3/d;->w:LUf/E;

    .line 153
    .line 154
    move-object/from16 v38, v6

    .line 155
    .line 156
    move/from16 v32, v7

    .line 157
    .line 158
    move/from16 v25, v8

    .line 159
    .line 160
    move/from16 v21, v9

    .line 161
    .line 162
    move-object/from16 v39, v10

    .line 163
    .line 164
    move-object/from16 v40, v11

    .line 165
    .line 166
    invoke-direct/range {v12 .. v40}, LM3/d;-><init>(ILjava/lang/String;Ljava/util/List;JZJZIJIJJZZZLz3/p;Ljava/util/List;Ljava/util/List;LM3/d$g;Ljava/util/Map;Ljava/util/List;Ljava/util/List;LM3/d$e;)V

    .line 167
    .line 168
    .line 169
    goto/16 :goto_b

    .line 170
    .line 171
    :cond_6
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 172
    .line 173
    .line 174
    :cond_7
    :goto_1
    iget-boolean v6, v1, LM3/d;->p:Z

    .line 175
    .line 176
    iget-wide v7, v1, LM3/d;->k:J

    .line 177
    .line 178
    if-eqz v6, :cond_9

    .line 179
    .line 180
    iget-wide v9, v1, LM3/d;->h:J

    .line 181
    .line 182
    :goto_2
    move-wide/from16 v16, v7

    .line 183
    .line 184
    :cond_8
    :goto_3
    move-wide/from16 v48, v9

    .line 185
    .line 186
    goto :goto_6

    .line 187
    :cond_9
    iget-object v6, v5, LM3/b;->Q:LM3/d;

    .line 188
    .line 189
    if-eqz v6, :cond_a

    .line 190
    .line 191
    iget-wide v9, v6, LM3/d;->h:J

    .line 192
    .line 193
    goto :goto_4

    .line 194
    :cond_a
    const-wide/16 v9, 0x0

    .line 195
    .line 196
    :goto_4
    if-nez v2, :cond_b

    .line 197
    .line 198
    goto :goto_2

    .line 199
    :cond_b
    iget-object v6, v2, LM3/d;->r:LUf/E;

    .line 200
    .line 201
    invoke-interface {v6}, Ljava/util/List;->size()I

    .line 202
    .line 203
    .line 204
    move-result v11

    .line 205
    iget-wide v12, v2, LM3/d;->k:J

    .line 206
    .line 207
    sub-long v14, v7, v12

    .line 208
    .line 209
    long-to-int v14, v14

    .line 210
    invoke-interface {v6}, Ljava/util/List;->size()I

    .line 211
    .line 212
    .line 213
    move-result v15

    .line 214
    if-ge v14, v15, :cond_c

    .line 215
    .line 216
    invoke-interface {v6, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 217
    .line 218
    .line 219
    move-result-object v6

    .line 220
    check-cast v6, LM3/d$e;

    .line 221
    .line 222
    goto :goto_5

    .line 223
    :cond_c
    const/4 v6, 0x0

    .line 224
    :goto_5
    iget-wide v14, v2, LM3/d;->h:J

    .line 225
    .line 226
    if-eqz v6, :cond_d

    .line 227
    .line 228
    iget-wide v9, v6, LM3/d$f;->e:J

    .line 229
    .line 230
    add-long/2addr v9, v14

    .line 231
    goto :goto_2

    .line 232
    :cond_d
    move-wide/from16 v16, v7

    .line 233
    .line 234
    int-to-long v6, v11

    .line 235
    sub-long v11, v16, v12

    .line 236
    .line 237
    cmp-long v6, v6, v11

    .line 238
    .line 239
    if-nez v6, :cond_8

    .line 240
    .line 241
    iget-wide v6, v2, LM3/d;->u:J

    .line 242
    .line 243
    add-long v9, v14, v6

    .line 244
    .line 245
    goto :goto_3

    .line 246
    :goto_6
    iget-boolean v6, v1, LM3/d;->i:Z

    .line 247
    .line 248
    iget-object v7, v1, LM3/d;->r:LUf/E;

    .line 249
    .line 250
    if-eqz v6, :cond_e

    .line 251
    .line 252
    iget v6, v1, LM3/d;->j:I

    .line 253
    .line 254
    move/from16 v51, v6

    .line 255
    .line 256
    const/4 v8, 0x0

    .line 257
    goto :goto_a

    .line 258
    :cond_e
    iget-object v6, v5, LM3/b;->Q:LM3/d;

    .line 259
    .line 260
    if-eqz v6, :cond_f

    .line 261
    .line 262
    iget v6, v6, LM3/d;->j:I

    .line 263
    .line 264
    goto :goto_7

    .line 265
    :cond_f
    const/4 v6, 0x0

    .line 266
    :goto_7
    if-nez v2, :cond_11

    .line 267
    .line 268
    :cond_10
    const/4 v8, 0x0

    .line 269
    goto :goto_9

    .line 270
    :cond_11
    iget-wide v8, v2, LM3/d;->k:J

    .line 271
    .line 272
    sub-long v8, v16, v8

    .line 273
    .line 274
    long-to-int v8, v8

    .line 275
    iget-object v9, v2, LM3/d;->r:LUf/E;

    .line 276
    .line 277
    invoke-interface {v9}, Ljava/util/List;->size()I

    .line 278
    .line 279
    .line 280
    move-result v10

    .line 281
    if-ge v8, v10, :cond_12

    .line 282
    .line 283
    invoke-interface {v9, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 284
    .line 285
    .line 286
    move-result-object v8

    .line 287
    check-cast v8, LM3/d$e;

    .line 288
    .line 289
    goto :goto_8

    .line 290
    :cond_12
    const/4 v8, 0x0

    .line 291
    :goto_8
    if-eqz v8, :cond_10

    .line 292
    .line 293
    iget v6, v2, LM3/d;->j:I

    .line 294
    .line 295
    iget v8, v8, LM3/d$f;->d:I

    .line 296
    .line 297
    add-int/2addr v6, v8

    .line 298
    const/4 v8, 0x0

    .line 299
    invoke-interface {v7, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 300
    .line 301
    .line 302
    move-result-object v9

    .line 303
    check-cast v9, LM3/d$e;

    .line 304
    .line 305
    iget v9, v9, LM3/d$f;->d:I

    .line 306
    .line 307
    sub-int/2addr v6, v9

    .line 308
    :goto_9
    move/from16 v51, v6

    .line 309
    .line 310
    :goto_a
    new-instance v41, LM3/d;

    .line 311
    .line 312
    iget-object v6, v1, LM3/d;->x:LUf/E;

    .line 313
    .line 314
    iget-object v9, v1, LM3/d;->y:LM3/d$e;

    .line 315
    .line 316
    iget v10, v1, LM3/d;->d:I

    .line 317
    .line 318
    iget-object v11, v1, LM3/g;->a:Ljava/lang/String;

    .line 319
    .line 320
    iget-object v12, v1, LM3/g;->b:Ljava/util/List;

    .line 321
    .line 322
    iget-wide v13, v1, LM3/d;->e:J

    .line 323
    .line 324
    iget-boolean v15, v1, LM3/d;->g:Z

    .line 325
    .line 326
    const/16 v50, 0x1

    .line 327
    .line 328
    move-object/from16 v69, v9

    .line 329
    .line 330
    iget-wide v8, v1, LM3/d;->k:J

    .line 331
    .line 332
    move-object/from16 v68, v6

    .line 333
    .line 334
    iget v6, v1, LM3/d;->l:I

    .line 335
    .line 336
    move/from16 v54, v6

    .line 337
    .line 338
    move-object/from16 v63, v7

    .line 339
    .line 340
    iget-wide v6, v1, LM3/d;->m:J

    .line 341
    .line 342
    move-wide/from16 v55, v6

    .line 343
    .line 344
    iget-wide v6, v1, LM3/d;->n:J

    .line 345
    .line 346
    move-wide/from16 v57, v6

    .line 347
    .line 348
    iget-boolean v6, v1, LM3/g;->c:Z

    .line 349
    .line 350
    iget-boolean v7, v1, LM3/d;->o:Z

    .line 351
    .line 352
    move/from16 v59, v6

    .line 353
    .line 354
    iget-boolean v6, v1, LM3/d;->p:Z

    .line 355
    .line 356
    move/from16 v61, v6

    .line 357
    .line 358
    iget-object v6, v1, LM3/d;->q:Lz3/p;

    .line 359
    .line 360
    move-object/from16 v62, v6

    .line 361
    .line 362
    iget-object v6, v1, LM3/d;->s:LUf/E;

    .line 363
    .line 364
    move-object/from16 v64, v6

    .line 365
    .line 366
    iget-object v6, v1, LM3/d;->v:LM3/d$g;

    .line 367
    .line 368
    move-object/from16 v65, v6

    .line 369
    .line 370
    iget-object v6, v1, LM3/d;->t:LUf/G;

    .line 371
    .line 372
    move-object/from16 v66, v6

    .line 373
    .line 374
    iget-object v6, v1, LM3/d;->w:LUf/E;

    .line 375
    .line 376
    move-object/from16 v67, v6

    .line 377
    .line 378
    move/from16 v60, v7

    .line 379
    .line 380
    move-wide/from16 v52, v8

    .line 381
    .line 382
    move/from16 v42, v10

    .line 383
    .line 384
    move-object/from16 v43, v11

    .line 385
    .line 386
    move-object/from16 v44, v12

    .line 387
    .line 388
    move-wide/from16 v45, v13

    .line 389
    .line 390
    move/from16 v47, v15

    .line 391
    .line 392
    invoke-direct/range {v41 .. v69}, LM3/d;-><init>(ILjava/lang/String;Ljava/util/List;JZJZIJIJJZZZLz3/p;Ljava/util/List;Ljava/util/List;LM3/d$g;Ljava/util/Map;Ljava/util/List;Ljava/util/List;LM3/d$e;)V

    .line 393
    .line 394
    .line 395
    move-object/from16 v12, v41

    .line 396
    .line 397
    :goto_b
    iput-object v12, v0, LM3/b$b;->e:LM3/d;

    .line 398
    .line 399
    iget-object v6, v0, LM3/b$b;->a:Landroid/net/Uri;

    .line 400
    .line 401
    iget-object v7, v5, LM3/b;->e:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 402
    .line 403
    const/4 v8, 0x1

    .line 404
    iget-boolean v9, v12, LM3/d;->o:Z

    .line 405
    .line 406
    if-eq v12, v2, :cond_15

    .line 407
    .line 408
    const/4 v10, 0x0

    .line 409
    iput-object v10, v0, LM3/b$b;->l:Ljava/io/IOException;

    .line 410
    .line 411
    iput-wide v3, v0, LM3/b$b;->g:J

    .line 412
    .line 413
    iget-object v1, v5, LM3/b;->M:Landroid/net/Uri;

    .line 414
    .line 415
    invoke-virtual {v6, v1}, Landroid/net/Uri;->equals(Ljava/lang/Object;)Z

    .line 416
    .line 417
    .line 418
    move-result v1

    .line 419
    if-eqz v1, :cond_14

    .line 420
    .line 421
    iget-object v1, v5, LM3/b;->Q:LM3/d;

    .line 422
    .line 423
    if-nez v1, :cond_13

    .line 424
    .line 425
    xor-int/lit8 v1, v9, 0x1

    .line 426
    .line 427
    iput-boolean v1, v5, LM3/b;->T:Z

    .line 428
    .line 429
    iget-wide v8, v12, LM3/d;->h:J

    .line 430
    .line 431
    iput-wide v8, v5, LM3/b;->U:J

    .line 432
    .line 433
    :cond_13
    iput-object v12, v5, LM3/b;->Q:LM3/d;

    .line 434
    .line 435
    iget-object v1, v5, LM3/b;->j:Landroidx/media3/exoplayer/hls/HlsMediaSource;

    .line 436
    .line 437
    invoke-virtual {v1, v12}, Landroidx/media3/exoplayer/hls/HlsMediaSource;->v(LM3/d;)V

    .line 438
    .line 439
    .line 440
    :cond_14
    invoke-virtual {v7}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 441
    .line 442
    .line 443
    move-result-object v1

    .line 444
    :goto_c
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 445
    .line 446
    .line 447
    move-result v7

    .line 448
    if-eqz v7, :cond_18

    .line 449
    .line 450
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 451
    .line 452
    .line 453
    move-result-object v7

    .line 454
    check-cast v7, LM3/j;

    .line 455
    .line 456
    invoke-interface {v7}, LM3/j;->onPlaylistChanged()V

    .line 457
    .line 458
    .line 459
    goto :goto_c

    .line 460
    :cond_15
    const/4 v10, 0x0

    .line 461
    if-nez v9, :cond_18

    .line 462
    .line 463
    iget-object v9, v1, LM3/d;->r:LUf/E;

    .line 464
    .line 465
    invoke-interface {v9}, Ljava/util/List;->size()I

    .line 466
    .line 467
    .line 468
    move-result v9

    .line 469
    int-to-long v11, v9

    .line 470
    iget-wide v13, v1, LM3/d;->k:J

    .line 471
    .line 472
    add-long/2addr v13, v11

    .line 473
    iget-object v1, v0, LM3/b$b;->e:LM3/d;

    .line 474
    .line 475
    iget-wide v11, v1, LM3/d;->k:J

    .line 476
    .line 477
    cmp-long v9, v13, v11

    .line 478
    .line 479
    if-gez v9, :cond_16

    .line 480
    .line 481
    new-instance v1, LM3/k;

    .line 482
    .line 483
    invoke-direct {v1}, Ljava/io/IOException;-><init>()V

    .line 484
    .line 485
    .line 486
    move v9, v8

    .line 487
    goto :goto_e

    .line 488
    :cond_16
    iget-wide v11, v0, LM3/b$b;->g:J

    .line 489
    .line 490
    sub-long v11, v3, v11

    .line 491
    .line 492
    long-to-double v11, v11

    .line 493
    iget-wide v13, v1, LM3/d;->m:J

    .line 494
    .line 495
    invoke-static {v13, v14}, LC3/d0;->e0(J)J

    .line 496
    .line 497
    .line 498
    move-result-wide v13

    .line 499
    long-to-double v13, v13

    .line 500
    const-wide/high16 v15, 0x400c000000000000L    # 3.5

    .line 501
    .line 502
    mul-double/2addr v13, v15

    .line 503
    cmpl-double v1, v11, v13

    .line 504
    .line 505
    if-lez v1, :cond_17

    .line 506
    .line 507
    new-instance v1, LM3/l;

    .line 508
    .line 509
    invoke-direct {v1}, Ljava/io/IOException;-><init>()V

    .line 510
    .line 511
    .line 512
    :goto_d
    const/4 v9, 0x0

    .line 513
    goto :goto_e

    .line 514
    :cond_17
    move-object v1, v10

    .line 515
    goto :goto_d

    .line 516
    :goto_e
    if-eqz v1, :cond_18

    .line 517
    .line 518
    iput-object v1, v0, LM3/b$b;->l:Ljava/io/IOException;

    .line 519
    .line 520
    new-instance v10, LV3/i$c;

    .line 521
    .line 522
    invoke-direct {v10, v8, v1}, LV3/i$c;-><init>(ILjava/io/IOException;)V

    .line 523
    .line 524
    .line 525
    invoke-virtual {v7}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 526
    .line 527
    .line 528
    move-result-object v1

    .line 529
    :goto_f
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 530
    .line 531
    .line 532
    move-result v7

    .line 533
    if-eqz v7, :cond_18

    .line 534
    .line 535
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 536
    .line 537
    .line 538
    move-result-object v7

    .line 539
    check-cast v7, LM3/j;

    .line 540
    .line 541
    invoke-interface {v7, v6, v10, v9}, LM3/j;->b(Landroid/net/Uri;LV3/i$c;Z)Z

    .line 542
    .line 543
    .line 544
    goto :goto_f

    .line 545
    :cond_18
    iget-object v1, v0, LM3/b$b;->e:LM3/d;

    .line 546
    .line 547
    iget-object v7, v1, LM3/d;->v:LM3/d$g;

    .line 548
    .line 549
    iget-boolean v7, v7, LM3/d$g;->e:Z

    .line 550
    .line 551
    iget-wide v8, v1, LM3/d;->m:J

    .line 552
    .line 553
    const-wide/16 v10, 0x2

    .line 554
    .line 555
    if-nez v7, :cond_1a

    .line 556
    .line 557
    if-eq v1, v2, :cond_19

    .line 558
    .line 559
    goto :goto_10

    .line 560
    :cond_19
    div-long/2addr v8, v10

    .line 561
    goto :goto_10

    .line 562
    :cond_1a
    if-ne v1, v2, :cond_1c

    .line 563
    .line 564
    const-wide v12, -0x7fffffffffffffffL    # -4.9E-324

    .line 565
    .line 566
    .line 567
    .line 568
    .line 569
    iget-wide v1, v1, LM3/d;->n:J

    .line 570
    .line 571
    cmp-long v7, v1, v12

    .line 572
    .line 573
    if-eqz v7, :cond_1b

    .line 574
    .line 575
    div-long/2addr v1, v10

    .line 576
    move-wide v8, v1

    .line 577
    goto :goto_10

    .line 578
    :cond_1b
    div-long/2addr v8, v10

    .line 579
    goto :goto_10

    .line 580
    :cond_1c
    const-wide/16 v8, 0x0

    .line 581
    .line 582
    :goto_10
    invoke-static {v8, v9}, LC3/d0;->e0(J)J

    .line 583
    .line 584
    .line 585
    move-result-wide v1

    .line 586
    add-long/2addr v1, v3

    .line 587
    move-object/from16 v3, p2

    .line 588
    .line 589
    iget-wide v3, v3, LR3/q;->e:J

    .line 590
    .line 591
    sub-long/2addr v1, v3

    .line 592
    iput-wide v1, v0, LM3/b$b;->h:J

    .line 593
    .line 594
    iget-object v1, v0, LM3/b$b;->e:LM3/d;

    .line 595
    .line 596
    iget-boolean v1, v1, LM3/d;->o:Z

    .line 597
    .line 598
    if-nez v1, :cond_1e

    .line 599
    .line 600
    iget-object v1, v5, LM3/b;->M:Landroid/net/Uri;

    .line 601
    .line 602
    invoke-virtual {v6, v1}, Landroid/net/Uri;->equals(Ljava/lang/Object;)Z

    .line 603
    .line 604
    .line 605
    move-result v1

    .line 606
    if-nez v1, :cond_1d

    .line 607
    .line 608
    iget-boolean v1, v0, LM3/b$b;->x:Z

    .line 609
    .line 610
    if-eqz v1, :cond_1e

    .line 611
    .line 612
    :cond_1d
    invoke-virtual {v0}, LM3/b$b;->a()Landroid/net/Uri;

    .line 613
    .line 614
    .line 615
    move-result-object v1

    .line 616
    invoke-virtual {v0, v1}, LM3/b$b;->d(Landroid/net/Uri;)V

    .line 617
    .line 618
    .line 619
    :cond_1e
    return-void
.end method

.method public final j(LV3/j$d;JJLjava/io/IOException;I)LV3/j$b;
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v11, p6

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    move-object/from16 v2, p1

    .line 7
    .line 8
    check-cast v2, LV3/k;

    .line 9
    .line 10
    new-instance v12, LR3/q;

    .line 11
    .line 12
    iget-wide v3, v2, LV3/k;->a:J

    .line 13
    .line 14
    iget-object v3, v2, LV3/k;->d:LF3/A;

    .line 15
    .line 16
    iget-object v14, v3, LF3/A;->c:Landroid/net/Uri;

    .line 17
    .line 18
    iget-object v15, v3, LF3/A;->d:Ljava/util/Map;

    .line 19
    .line 20
    iget-wide v3, v3, LF3/A;->b:J

    .line 21
    .line 22
    iget-object v13, v2, LV3/k;->b:LF3/n;

    .line 23
    .line 24
    move-wide/from16 v16, p2

    .line 25
    .line 26
    move-wide/from16 v18, p4

    .line 27
    .line 28
    move-wide/from16 v20, v3

    .line 29
    .line 30
    invoke-direct/range {v12 .. v21}, LR3/q;-><init>(LF3/n;Landroid/net/Uri;Ljava/util/Map;JJJ)V

    .line 31
    .line 32
    .line 33
    const-string v3, "_HLS_msn"

    .line 34
    .line 35
    invoke-virtual {v14, v3}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    const/4 v4, 0x0

    .line 40
    move-object v5, v12

    .line 41
    const/4 v12, 0x1

    .line 42
    if-eqz v3, :cond_0

    .line 43
    .line 44
    move v3, v12

    .line 45
    goto :goto_0

    .line 46
    :cond_0
    move v3, v4

    .line 47
    :goto_0
    instance-of v6, v11, LM3/h$a;

    .line 48
    .line 49
    sget-object v13, LV3/j;->e:LV3/j$b;

    .line 50
    .line 51
    iget-object v7, v0, LM3/b$b;->a:Landroid/net/Uri;

    .line 52
    .line 53
    iget-object v8, v0, LM3/b$b;->y:LM3/b;

    .line 54
    .line 55
    iget v2, v2, LV3/k;->c:I

    .line 56
    .line 57
    if-nez v3, :cond_1

    .line 58
    .line 59
    if-eqz v6, :cond_4

    .line 60
    .line 61
    :cond_1
    instance-of v3, v11, LF3/w;

    .line 62
    .line 63
    if-eqz v3, :cond_2

    .line 64
    .line 65
    move-object v3, v11

    .line 66
    check-cast v3, LF3/w;

    .line 67
    .line 68
    iget v3, v3, LF3/w;->c:I

    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_2
    const v3, 0x7fffffff

    .line 72
    .line 73
    .line 74
    :goto_1
    if-nez v6, :cond_3

    .line 75
    .line 76
    const/16 v6, 0x190

    .line 77
    .line 78
    if-eq v3, v6, :cond_3

    .line 79
    .line 80
    const/16 v6, 0x1f7

    .line 81
    .line 82
    if-ne v3, v6, :cond_4

    .line 83
    .line 84
    :cond_3
    move-object v1, v5

    .line 85
    goto/16 :goto_7

    .line 86
    .line 87
    :cond_4
    new-instance v0, LV3/i$c;

    .line 88
    .line 89
    move/from16 v3, p7

    .line 90
    .line 91
    invoke-direct {v0, v3, v11}, LV3/i$c;-><init>(ILjava/io/IOException;)V

    .line 92
    .line 93
    .line 94
    iget-object v3, v8, LM3/b;->e:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 95
    .line 96
    invoke-virtual {v3}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 97
    .line 98
    .line 99
    move-result-object v3

    .line 100
    move v6, v4

    .line 101
    :goto_2
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 102
    .line 103
    .line 104
    move-result v9

    .line 105
    if-eqz v9, :cond_5

    .line 106
    .line 107
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v9

    .line 111
    check-cast v9, LM3/j;

    .line 112
    .line 113
    invoke-interface {v9, v7, v0, v4}, LM3/j;->b(Landroid/net/Uri;LV3/i$c;Z)Z

    .line 114
    .line 115
    .line 116
    move-result v9

    .line 117
    xor-int/2addr v9, v1

    .line 118
    or-int/2addr v6, v9

    .line 119
    goto :goto_2

    .line 120
    :cond_5
    iget-object v14, v8, LM3/b;->c:LV3/h;

    .line 121
    .line 122
    if-eqz v6, :cond_7

    .line 123
    .line 124
    invoke-virtual {v14, v0}, LV3/h;->a(LV3/i$c;)J

    .line 125
    .line 126
    .line 127
    move-result-wide v6

    .line 128
    const-wide v9, -0x7fffffffffffffffL    # -4.9E-324

    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    cmp-long v0, v6, v9

    .line 134
    .line 135
    if-eqz v0, :cond_6

    .line 136
    .line 137
    new-instance v0, LV3/j$b;

    .line 138
    .line 139
    invoke-direct {v0, v4, v6, v7}, LV3/j$b;-><init>(IJ)V

    .line 140
    .line 141
    .line 142
    :goto_3
    move-object v13, v0

    .line 143
    goto :goto_4

    .line 144
    :cond_6
    sget-object v0, LV3/j;->f:LV3/j$b;

    .line 145
    .line 146
    goto :goto_3

    .line 147
    :cond_7
    :goto_4
    iget v0, v13, LV3/j$b;->a:I

    .line 148
    .line 149
    if-eqz v0, :cond_9

    .line 150
    .line 151
    if-ne v0, v1, :cond_8

    .line 152
    .line 153
    goto :goto_5

    .line 154
    :cond_8
    move v15, v4

    .line 155
    goto :goto_6

    .line 156
    :cond_9
    :goto_5
    move v15, v1

    .line 157
    :goto_6
    xor-int/lit8 v12, v15, 0x1

    .line 158
    .line 159
    iget-object v0, v8, LM3/b;->f:LR3/z$a;

    .line 160
    .line 161
    const-wide v7, -0x7fffffffffffffffL    # -4.9E-324

    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    const-wide v9, -0x7fffffffffffffffL    # -4.9E-324

    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    const/4 v3, -0x1

    .line 172
    const/4 v4, 0x0

    .line 173
    move-object v1, v5

    .line 174
    const/4 v5, 0x0

    .line 175
    const/4 v6, 0x0

    .line 176
    invoke-virtual/range {v0 .. v12}, LR3/z$a;->d(LR3/q;IILz3/r;ILjava/lang/Object;JJLjava/io/IOException;Z)V

    .line 177
    .line 178
    .line 179
    if-nez v15, :cond_a

    .line 180
    .line 181
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 182
    .line 183
    .line 184
    :cond_a
    return-object v13

    .line 185
    :goto_7
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 186
    .line 187
    .line 188
    move-result-wide v3

    .line 189
    iput-wide v3, v0, LM3/b$b;->h:J

    .line 190
    .line 191
    invoke-virtual {v0, v7}, LM3/b$b;->d(Landroid/net/Uri;)V

    .line 192
    .line 193
    .line 194
    iget-object v0, v8, LM3/b;->f:LR3/z$a;

    .line 195
    .line 196
    sget v3, LC3/d0;->a:I

    .line 197
    .line 198
    const-wide v7, -0x7fffffffffffffffL    # -4.9E-324

    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    const-wide v9, -0x7fffffffffffffffL    # -4.9E-324

    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    const/4 v3, -0x1

    .line 209
    const/4 v4, 0x0

    .line 210
    const/4 v5, 0x0

    .line 211
    const/4 v6, 0x0

    .line 212
    move-object/from16 v11, p6

    .line 213
    .line 214
    invoke-virtual/range {v0 .. v12}, LR3/z$a;->d(LR3/q;IILz3/r;ILjava/lang/Object;JJLjava/io/IOException;Z)V

    .line 215
    .line 216
    .line 217
    return-object v13
.end method
