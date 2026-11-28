.class public final LR3/N;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LR3/u;
.implements LV3/j$a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LR3/N$a;,
        LR3/N$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LR3/u;",
        "LV3/j$a<",
        "LR3/N$b;",
        ">;"
    }
.end annotation


# instance fields
.field public H:I

.field public final a:LF3/n;

.field public final b:LF3/f$a;

.field public final c:LF3/C;

.field public final d:LV3/i;

.field public final e:LR3/z$a;

.field public final f:LR3/T;

.field public final g:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "LR3/N$a;",
            ">;"
        }
    .end annotation
.end field

.field public final h:J

.field public final j:LV3/j;

.field public final k:Lz3/r;

.field public final l:Z

.field public x:Z

.field public y:[B


# direct methods
.method public constructor <init>(LF3/n;LF3/f$a;LF3/C;Lz3/r;JLV3/i;LR3/z$a;ZLW3/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LR3/N;->a:LF3/n;

    .line 5
    .line 6
    iput-object p2, p0, LR3/N;->b:LF3/f$a;

    .line 7
    .line 8
    iput-object p3, p0, LR3/N;->c:LF3/C;

    .line 9
    .line 10
    iput-object p4, p0, LR3/N;->k:Lz3/r;

    .line 11
    .line 12
    iput-wide p5, p0, LR3/N;->h:J

    .line 13
    .line 14
    iput-object p7, p0, LR3/N;->d:LV3/i;

    .line 15
    .line 16
    iput-object p8, p0, LR3/N;->e:LR3/z$a;

    .line 17
    .line 18
    iput-boolean p9, p0, LR3/N;->l:Z

    .line 19
    .line 20
    new-instance p1, LR3/T;

    .line 21
    .line 22
    new-instance p2, Lz3/N;

    .line 23
    .line 24
    filled-new-array {p4}, [Lz3/r;

    .line 25
    .line 26
    .line 27
    move-result-object p3

    .line 28
    const-string p4, ""

    .line 29
    .line 30
    invoke-direct {p2, p4, p3}, Lz3/N;-><init>(Ljava/lang/String;[Lz3/r;)V

    .line 31
    .line 32
    .line 33
    filled-new-array {p2}, [Lz3/N;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    invoke-direct {p1, p2}, LR3/T;-><init>([Lz3/N;)V

    .line 38
    .line 39
    .line 40
    iput-object p1, p0, LR3/N;->f:LR3/T;

    .line 41
    .line 42
    new-instance p1, Ljava/util/ArrayList;

    .line 43
    .line 44
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 45
    .line 46
    .line 47
    iput-object p1, p0, LR3/N;->g:Ljava/util/ArrayList;

    .line 48
    .line 49
    if-eqz p10, :cond_0

    .line 50
    .line 51
    new-instance p1, LV3/j;

    .line 52
    .line 53
    invoke-direct {p1, p10}, LV3/j;-><init>(LW3/a;)V

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_0
    new-instance p1, LV3/j;

    .line 58
    .line 59
    const-string p2, "SingleSampleMediaPeriod"

    .line 60
    .line 61
    invoke-direct {p1, p2}, LV3/j;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    :goto_0
    iput-object p1, p0, LR3/N;->j:LV3/j;

    .line 65
    .line 66
    return-void
.end method


# virtual methods
.method public final a(Landroidx/media3/exoplayer/f;)Z
    .locals 3

    .line 1
    iget-boolean p1, p0, LR3/N;->x:Z

    .line 2
    .line 3
    if-nez p1, :cond_2

    .line 4
    .line 5
    iget-object p1, p0, LR3/N;->j:LV3/j;

    .line 6
    .line 7
    invoke-virtual {p1}, LV3/j;->b()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_2

    .line 12
    .line 13
    iget-object v0, p1, LV3/j;->c:Ljava/io/IOException;

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    iget-object v0, p0, LR3/N;->b:LF3/f$a;

    .line 19
    .line 20
    invoke-interface {v0}, LF3/f$a;->createDataSource()LF3/f;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    iget-object v1, p0, LR3/N;->c:LF3/C;

    .line 25
    .line 26
    if-eqz v1, :cond_1

    .line 27
    .line 28
    invoke-interface {v0, v1}, LF3/f;->a(LF3/C;)V

    .line 29
    .line 30
    .line 31
    :cond_1
    new-instance v1, LR3/N$b;

    .line 32
    .line 33
    iget-object v2, p0, LR3/N;->a:LF3/n;

    .line 34
    .line 35
    invoke-direct {v1, v0, v2}, LR3/N$b;-><init>(LF3/f;LF3/n;)V

    .line 36
    .line 37
    .line 38
    iget-object v0, p0, LR3/N;->d:LV3/i;

    .line 39
    .line 40
    const/4 v2, 0x1

    .line 41
    invoke-interface {v0, v2}, LV3/i;->getMinimumLoadableRetryCount(I)I

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    invoke-virtual {p1, v1, p0, v0}, LV3/j;->d(LV3/j$d;LV3/j$a;I)V

    .line 46
    .line 47
    .line 48
    return v2

    .line 49
    :cond_2
    :goto_0
    const/4 p0, 0x0

    .line 50
    return p0
.end method

.method public final c(LV3/j$d;JJZ)V
    .locals 12

    .line 1
    check-cast p1, LR3/N$b;

    .line 2
    .line 3
    iget-object v0, p1, LR3/N$b;->b:LF3/A;

    .line 4
    .line 5
    new-instance v1, LR3/q;

    .line 6
    .line 7
    iget-object v3, v0, LF3/A;->c:Landroid/net/Uri;

    .line 8
    .line 9
    iget-object v4, v0, LF3/A;->d:Ljava/util/Map;

    .line 10
    .line 11
    iget-wide v9, v0, LF3/A;->b:J

    .line 12
    .line 13
    iget-object v2, p1, LR3/N$b;->a:LF3/n;

    .line 14
    .line 15
    move-wide v5, p2

    .line 16
    move-wide/from16 v7, p4

    .line 17
    .line 18
    invoke-direct/range {v1 .. v10}, LR3/q;-><init>(LF3/n;Landroid/net/Uri;Ljava/util/Map;JJJ)V

    .line 19
    .line 20
    .line 21
    iget-object p1, p0, LR3/N;->d:LV3/i;

    .line 22
    .line 23
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    .line 25
    .line 26
    move-object v2, v1

    .line 27
    iget-object v1, p0, LR3/N;->e:LR3/z$a;

    .line 28
    .line 29
    const-wide/16 v8, 0x0

    .line 30
    .line 31
    iget-wide v10, p0, LR3/N;->h:J

    .line 32
    .line 33
    const/4 v3, 0x1

    .line 34
    const/4 v4, -0x1

    .line 35
    const/4 v5, 0x0

    .line 36
    const/4 v6, 0x0

    .line 37
    const/4 v7, 0x0

    .line 38
    invoke-virtual/range {v1 .. v11}, LR3/z$a;->b(LR3/q;IILz3/r;ILjava/lang/Object;JJ)V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public final d(LR3/u$a;J)V
    .locals 0

    .line 1
    invoke-interface {p1, p0}, LR3/u$a;->b(LR3/u;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final discardBuffer(JZ)V
    .locals 0

    .line 1
    return-void
.end method

.method public final e(LV3/j$d;JJI)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, LR3/N$b;

    .line 6
    .line 7
    iget-object v2, v1, LR3/N$b;->b:LF3/A;

    .line 8
    .line 9
    if-nez p6, :cond_0

    .line 10
    .line 11
    new-instance v2, LR3/q;

    .line 12
    .line 13
    iget-object v1, v1, LR3/N$b;->a:LF3/n;

    .line 14
    .line 15
    move-wide/from16 v7, p2

    .line 16
    .line 17
    invoke-direct {v2, v1, v7, v8}, LR3/q;-><init>(LF3/n;J)V

    .line 18
    .line 19
    .line 20
    move-object v5, v2

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    move-wide/from16 v7, p2

    .line 23
    .line 24
    new-instance v3, LR3/q;

    .line 25
    .line 26
    iget-object v5, v2, LF3/A;->c:Landroid/net/Uri;

    .line 27
    .line 28
    iget-object v6, v2, LF3/A;->d:Ljava/util/Map;

    .line 29
    .line 30
    iget-wide v11, v2, LF3/A;->b:J

    .line 31
    .line 32
    iget-object v4, v1, LR3/N$b;->a:LF3/n;

    .line 33
    .line 34
    move-wide/from16 v9, p4

    .line 35
    .line 36
    invoke-direct/range {v3 .. v12}, LR3/q;-><init>(LF3/n;Landroid/net/Uri;Ljava/util/Map;JJJ)V

    .line 37
    .line 38
    .line 39
    move-object v5, v3

    .line 40
    :goto_0
    iget-object v4, v0, LR3/N;->e:LR3/z$a;

    .line 41
    .line 42
    const-wide/16 v11, 0x0

    .line 43
    .line 44
    iget-wide v13, v0, LR3/N;->h:J

    .line 45
    .line 46
    const/4 v6, 0x1

    .line 47
    const/4 v7, -0x1

    .line 48
    iget-object v8, v0, LR3/N;->k:Lz3/r;

    .line 49
    .line 50
    const/4 v9, 0x0

    .line 51
    const/4 v10, 0x0

    .line 52
    move/from16 v15, p6

    .line 53
    .line 54
    invoke-virtual/range {v4 .. v15}, LR3/z$a;->e(LR3/q;IILz3/r;ILjava/lang/Object;JJI)V

    .line 55
    .line 56
    .line 57
    return-void
.end method

.method public final f(LV3/j$d;JJ)V
    .locals 12

    .line 1
    check-cast p1, LR3/N$b;

    .line 2
    .line 3
    iget-object v0, p1, LR3/N$b;->b:LF3/A;

    .line 4
    .line 5
    iget-wide v0, v0, LF3/A;->b:J

    .line 6
    .line 7
    long-to-int v0, v0

    .line 8
    iput v0, p0, LR3/N;->H:I

    .line 9
    .line 10
    iget-object v0, p1, LR3/N$b;->c:[B

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, LR3/N;->y:[B

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    iput-boolean v0, p0, LR3/N;->x:Z

    .line 19
    .line 20
    new-instance v1, LR3/q;

    .line 21
    .line 22
    iget-object v0, p1, LR3/N$b;->b:LF3/A;

    .line 23
    .line 24
    iget-object v3, v0, LF3/A;->c:Landroid/net/Uri;

    .line 25
    .line 26
    iget-object v4, v0, LF3/A;->d:Ljava/util/Map;

    .line 27
    .line 28
    iget v0, p0, LR3/N;->H:I

    .line 29
    .line 30
    int-to-long v9, v0

    .line 31
    iget-object v2, p1, LR3/N$b;->a:LF3/n;

    .line 32
    .line 33
    move-wide v5, p2

    .line 34
    move-wide/from16 v7, p4

    .line 35
    .line 36
    invoke-direct/range {v1 .. v10}, LR3/q;-><init>(LF3/n;Landroid/net/Uri;Ljava/util/Map;JJJ)V

    .line 37
    .line 38
    .line 39
    iget-object p1, p0, LR3/N;->d:LV3/i;

    .line 40
    .line 41
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 42
    .line 43
    .line 44
    move-object v2, v1

    .line 45
    iget-object v1, p0, LR3/N;->e:LR3/z$a;

    .line 46
    .line 47
    const-wide/16 v8, 0x0

    .line 48
    .line 49
    iget-wide v10, p0, LR3/N;->h:J

    .line 50
    .line 51
    const/4 v3, 0x1

    .line 52
    const/4 v4, -0x1

    .line 53
    iget-object v5, p0, LR3/N;->k:Lz3/r;

    .line 54
    .line 55
    const/4 v6, 0x0

    .line 56
    const/4 v7, 0x0

    .line 57
    invoke-virtual/range {v1 .. v11}, LR3/z$a;->c(LR3/q;IILz3/r;ILjava/lang/Object;JJ)V

    .line 58
    .line 59
    .line 60
    return-void
.end method

.method public final g([LU3/q;[Z[LR3/J;[ZJ)J
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    array-length v1, p1

    .line 3
    if-ge v0, v1, :cond_3

    .line 4
    .line 5
    aget-object v1, p3, v0

    .line 6
    .line 7
    iget-object v2, p0, LR3/N;->g:Ljava/util/ArrayList;

    .line 8
    .line 9
    if-eqz v1, :cond_1

    .line 10
    .line 11
    aget-object v3, p1, v0

    .line 12
    .line 13
    if-eqz v3, :cond_0

    .line 14
    .line 15
    aget-boolean v3, p2, v0

    .line 16
    .line 17
    if-nez v3, :cond_1

    .line 18
    .line 19
    :cond_0
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    const/4 v1, 0x0

    .line 23
    aput-object v1, p3, v0

    .line 24
    .line 25
    :cond_1
    aget-object v1, p3, v0

    .line 26
    .line 27
    if-nez v1, :cond_2

    .line 28
    .line 29
    aget-object v1, p1, v0

    .line 30
    .line 31
    if-eqz v1, :cond_2

    .line 32
    .line 33
    new-instance v1, LR3/N$a;

    .line 34
    .line 35
    invoke-direct {v1, p0}, LR3/N$a;-><init>(LR3/N;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    aput-object v1, p3, v0

    .line 42
    .line 43
    const/4 v1, 0x1

    .line 44
    aput-boolean v1, p4, v0

    .line 45
    .line 46
    :cond_2
    add-int/lit8 v0, v0, 0x1

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_3
    return-wide p5
.end method

.method public final getBufferedPositionUs()J
    .locals 2

    .line 1
    iget-boolean p0, p0, LR3/N;->x:Z

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const-wide/high16 v0, -0x8000000000000000L

    .line 6
    .line 7
    return-wide v0

    .line 8
    :cond_0
    const-wide/16 v0, 0x0

    .line 9
    .line 10
    return-wide v0
.end method

.method public final getNextLoadPositionUs()J
    .locals 2

    .line 1
    iget-boolean v0, p0, LR3/N;->x:Z

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object p0, p0, LR3/N;->j:LV3/j;

    .line 6
    .line 7
    invoke-virtual {p0}, LV3/j;->b()Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const-wide/16 v0, 0x0

    .line 15
    .line 16
    return-wide v0

    .line 17
    :cond_1
    :goto_0
    const-wide/high16 v0, -0x8000000000000000L

    .line 18
    .line 19
    return-wide v0
.end method

.method public final getTrackGroups()LR3/T;
    .locals 0

    .line 1
    iget-object p0, p0, LR3/N;->f:LR3/T;

    .line 2
    .line 3
    return-object p0
.end method

.method public final i(JLI3/A0;)J
    .locals 0

    .line 1
    return-wide p1
.end method

.method public final isLoading()Z
    .locals 0

    .line 1
    iget-object p0, p0, LR3/N;->j:LV3/j;

    .line 2
    .line 3
    invoke-virtual {p0}, LV3/j;->b()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final j(LV3/j$d;JJLjava/io/IOException;I)LV3/j$b;
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v11, p6

    .line 4
    .line 5
    move/from16 v1, p7

    .line 6
    .line 7
    move-object/from16 v2, p1

    .line 8
    .line 9
    check-cast v2, LR3/N$b;

    .line 10
    .line 11
    iget-object v3, v2, LR3/N$b;->b:LF3/A;

    .line 12
    .line 13
    new-instance v12, LR3/q;

    .line 14
    .line 15
    iget-object v14, v3, LF3/A;->c:Landroid/net/Uri;

    .line 16
    .line 17
    iget-object v15, v3, LF3/A;->d:Ljava/util/Map;

    .line 18
    .line 19
    iget-wide v3, v3, LF3/A;->b:J

    .line 20
    .line 21
    iget-object v13, v2, LR3/N$b;->a:LF3/n;

    .line 22
    .line 23
    move-wide/from16 v16, p2

    .line 24
    .line 25
    move-wide/from16 v18, p4

    .line 26
    .line 27
    move-wide/from16 v20, v3

    .line 28
    .line 29
    invoke-direct/range {v12 .. v21}, LR3/q;-><init>(LF3/n;Landroid/net/Uri;Ljava/util/Map;JJJ)V

    .line 30
    .line 31
    .line 32
    iget-wide v2, v0, LR3/N;->h:J

    .line 33
    .line 34
    invoke-static {v2, v3}, LC3/d0;->e0(J)J

    .line 35
    .line 36
    .line 37
    new-instance v2, LV3/i$c;

    .line 38
    .line 39
    invoke-direct {v2, v1, v11}, LV3/i$c;-><init>(ILjava/io/IOException;)V

    .line 40
    .line 41
    .line 42
    iget-object v3, v0, LR3/N;->d:LV3/i;

    .line 43
    .line 44
    invoke-interface {v3, v2}, LV3/i;->a(LV3/i$c;)J

    .line 45
    .line 46
    .line 47
    move-result-wide v4

    .line 48
    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    cmp-long v2, v4, v6

    .line 54
    .line 55
    const/4 v6, 0x0

    .line 56
    const/4 v7, 0x1

    .line 57
    if-eqz v2, :cond_1

    .line 58
    .line 59
    invoke-interface {v3, v7}, LV3/i;->getMinimumLoadableRetryCount(I)I

    .line 60
    .line 61
    .line 62
    move-result v3

    .line 63
    if-lt v1, v3, :cond_0

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_0
    move v1, v6

    .line 67
    goto :goto_1

    .line 68
    :cond_1
    :goto_0
    move v1, v7

    .line 69
    :goto_1
    iget-boolean v3, v0, LR3/N;->l:Z

    .line 70
    .line 71
    if-eqz v3, :cond_2

    .line 72
    .line 73
    if-eqz v1, :cond_2

    .line 74
    .line 75
    const-string v1, "Loading failed, treating as end-of-stream."

    .line 76
    .line 77
    invoke-static {v1, v11}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 78
    .line 79
    .line 80
    iput-boolean v7, v0, LR3/N;->x:Z

    .line 81
    .line 82
    sget-object v1, LV3/j;->e:LV3/j$b;

    .line 83
    .line 84
    :goto_2
    move-object v13, v1

    .line 85
    goto :goto_3

    .line 86
    :cond_2
    if-eqz v2, :cond_3

    .line 87
    .line 88
    new-instance v1, LV3/j$b;

    .line 89
    .line 90
    invoke-direct {v1, v6, v4, v5}, LV3/j$b;-><init>(IJ)V

    .line 91
    .line 92
    .line 93
    goto :goto_2

    .line 94
    :cond_3
    sget-object v1, LV3/j;->f:LV3/j$b;

    .line 95
    .line 96
    goto :goto_2

    .line 97
    :goto_3
    iget v1, v13, LV3/j$b;->a:I

    .line 98
    .line 99
    if-eqz v1, :cond_4

    .line 100
    .line 101
    if-ne v1, v7, :cond_5

    .line 102
    .line 103
    :cond_4
    move v6, v7

    .line 104
    :cond_5
    xor-int/lit8 v1, v6, 0x1

    .line 105
    .line 106
    iget-object v2, v0, LR3/N;->e:LR3/z$a;

    .line 107
    .line 108
    const-wide/16 v7, 0x0

    .line 109
    .line 110
    iget-wide v9, v0, LR3/N;->h:J

    .line 111
    .line 112
    move-object v3, v2

    .line 113
    const/4 v2, 0x1

    .line 114
    move-object v4, v3

    .line 115
    const/4 v3, -0x1

    .line 116
    iget-object v0, v0, LR3/N;->k:Lz3/r;

    .line 117
    .line 118
    const/4 v5, 0x0

    .line 119
    const/4 v6, 0x0

    .line 120
    move-object/from16 v22, v4

    .line 121
    .line 122
    move-object v4, v0

    .line 123
    move-object/from16 v0, v22

    .line 124
    .line 125
    move-object/from16 v22, v12

    .line 126
    .line 127
    move v12, v1

    .line 128
    move-object/from16 v1, v22

    .line 129
    .line 130
    invoke-virtual/range {v0 .. v12}, LR3/z$a;->d(LR3/q;IILz3/r;ILjava/lang/Object;JJLjava/io/IOException;Z)V

    .line 131
    .line 132
    .line 133
    return-object v13
.end method

.method public final maybeThrowPrepareError()V
    .locals 0

    .line 1
    return-void
.end method

.method public final readDiscontinuity()J
    .locals 2

    .line 1
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    return-wide v0
.end method

.method public final reevaluateBuffer(J)V
    .locals 0

    .line 1
    return-void
.end method

.method public final seekToUs(J)J
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, LR3/N;->g:Ljava/util/ArrayList;

    .line 3
    .line 4
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 5
    .line 6
    .line 7
    move-result v2

    .line 8
    if-ge v0, v2, :cond_1

    .line 9
    .line 10
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    check-cast v1, LR3/N$a;

    .line 15
    .line 16
    iget v2, v1, LR3/N$a;->a:I

    .line 17
    .line 18
    const/4 v3, 0x2

    .line 19
    if-ne v2, v3, :cond_0

    .line 20
    .line 21
    const/4 v2, 0x1

    .line 22
    iput v2, v1, LR3/N$a;->a:I

    .line 23
    .line 24
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    return-wide p1
.end method
