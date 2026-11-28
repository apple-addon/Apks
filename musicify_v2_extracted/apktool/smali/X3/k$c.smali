.class public final LX3/k$c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LX3/J;
.implements LX3/k$d;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LX3/k;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "c"
.end annotation


# instance fields
.field public final a:I

.field public b:LUf/E;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LUf/E<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public c:Lz3/r;

.field public d:J

.field public e:J

.field public f:I

.field public g:LX3/J$a;

.field public h:Ljava/util/concurrent/Executor;

.field public i:Z

.field public final synthetic j:LX3/k;


# direct methods
.method public constructor <init>(LX3/k;Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LX3/k$c;->j:LX3/k;

    .line 5
    .line 6
    invoke-static {p2}, LC3/d0;->J(Landroid/content/Context;)Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    const/4 p1, 0x1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 p1, 0x5

    .line 15
    :goto_0
    iput p1, p0, LX3/k$c;->a:I

    .line 16
    .line 17
    sget-object p1, LUf/E;->b:LUf/E$b;

    .line 18
    .line 19
    sget-object p1, LUf/l0;->e:LUf/l0;

    .line 20
    .line 21
    iput-object p1, p0, LX3/k$c;->b:LUf/E;

    .line 22
    .line 23
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    iput-wide p1, p0, LX3/k$c;->e:J

    .line 29
    .line 30
    sget-object p1, LX3/J$a;->a:LX3/J$a$a;

    .line 31
    .line 32
    iput-object p1, p0, LX3/k$c;->g:LX3/J$a;

    .line 33
    .line 34
    sget-object p1, LX3/k;->u:LX3/b;

    .line 35
    .line 36
    iput-object p1, p0, LX3/k$c;->h:Ljava/util/concurrent/Executor;

    .line 37
    .line 38
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 3

    .line 1
    iget-object v0, p0, LX3/k$c;->g:LX3/J$a;

    .line 2
    .line 3
    iget-object p0, p0, LX3/k$c;->h:Ljava/util/concurrent/Executor;

    .line 4
    .line 5
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    new-instance v1, LJ4/Z0;

    .line 9
    .line 10
    const/4 v2, 0x2

    .line 11
    invoke-direct {v1, v0, v2}, LJ4/Z0;-><init>(Ljava/lang/Object;I)V

    .line 12
    .line 13
    .line 14
    invoke-interface {p0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final b()V
    .locals 1

    .line 1
    iget-boolean v0, p0, LX3/k$c;->i:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object p0, p0, LX3/k$c;->j:LX3/k;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-static {p0, v0}, LX3/k;->a(LX3/k;Z)V

    .line 10
    .line 11
    .line 12
    const/4 p0, 0x0

    .line 13
    throw p0
.end method

.method public final c()Landroid/view/Surface;
    .locals 0

    .line 1
    iget-boolean p0, p0, LX3/k$c;->i:Z

    .line 2
    .line 3
    invoke-static {p0}, LF3/m;->y(Z)V

    .line 4
    .line 5
    .line 6
    const/4 p0, 0x0

    .line 7
    throw p0
.end method

.method public final d()V
    .locals 3

    .line 1
    iget-object v0, p0, LX3/k$c;->g:LX3/J$a;

    .line 2
    .line 3
    iget-object p0, p0, LX3/k$c;->h:Ljava/util/concurrent/Executor;

    .line 4
    .line 5
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    new-instance v1, LJ4/Y0;

    .line 9
    .line 10
    const/4 v2, 0x1

    .line 11
    invoke-direct {v1, v0, v2}, LJ4/Y0;-><init>(Ljava/lang/Object;I)V

    .line 12
    .line 13
    .line 14
    invoke-interface {p0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final e(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, LX3/k$c;->d:J

    .line 2
    .line 3
    return-void
.end method

.method public final f()V
    .locals 4

    .line 1
    iget-wide v0, p0, LX3/k$c;->e:J

    .line 2
    .line 3
    iget-object p0, p0, LX3/k$c;->j:LX3/k;

    .line 4
    .line 5
    iget-wide v2, p0, LX3/k;->q:J

    .line 6
    .line 7
    cmp-long v0, v2, v0

    .line 8
    .line 9
    if-ltz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, LX3/k;->e:LX3/e;

    .line 12
    .line 13
    invoke-virtual {v0}, LX3/e;->f()V

    .line 14
    .line 15
    .line 16
    const/4 v0, 0x1

    .line 17
    iput-boolean v0, p0, LX3/k;->r:Z

    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public final g(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LX3/k$c;->b:LUf/E;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LUf/E;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-static {p1}, LUf/E;->y(Ljava/util/Collection;)LUf/E;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    iput-object p1, p0, LX3/k$c;->b:LUf/E;

    .line 15
    .line 16
    iget-object p1, p0, LX3/k$c;->c:Lz3/r;

    .line 17
    .line 18
    if-eqz p1, :cond_1

    .line 19
    .line 20
    invoke-virtual {p0, p1}, LX3/k$c;->w(Lz3/r;)V

    .line 21
    .line 22
    .line 23
    :cond_1
    :goto_0
    return-void
.end method

.method public final h(Z)Z
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    iget-boolean p1, p0, LX3/k$c;->i:Z

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    move p1, v1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move p1, v0

    .line 12
    :goto_0
    iget-object p0, p0, LX3/k$c;->j:LX3/k;

    .line 13
    .line 14
    if-eqz p1, :cond_1

    .line 15
    .line 16
    iget p1, p0, LX3/k;->o:I

    .line 17
    .line 18
    if-nez p1, :cond_1

    .line 19
    .line 20
    move v0, v1

    .line 21
    :cond_1
    iget-object p0, p0, LX3/k;->e:LX3/e;

    .line 22
    .line 23
    iget-object p0, p0, LX3/e;->a:LX3/o;

    .line 24
    .line 25
    invoke-virtual {p0, v0}, LX3/o;->b(Z)Z

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    return p0
.end method

.method public final i()V
    .locals 11

    .line 1
    iget-object p0, p0, LX3/k$c;->j:LX3/k;

    .line 2
    .line 3
    iget-object v0, p0, LX3/k;->j:LC3/T;

    .line 4
    .line 5
    invoke-virtual {v0}, LC3/T;->h()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    iget-object v1, p0, LX3/k;->e:LX3/e;

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v1}, LX3/e;->i()V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    new-instance v0, LC3/T;

    .line 18
    .line 19
    invoke-direct {v0}, LC3/T;-><init>()V

    .line 20
    .line 21
    .line 22
    const/4 v2, 0x1

    .line 23
    move v3, v2

    .line 24
    :goto_0
    iget-object v4, p0, LX3/k;->j:LC3/T;

    .line 25
    .line 26
    invoke-virtual {v4}, LC3/T;->h()I

    .line 27
    .line 28
    .line 29
    move-result v4

    .line 30
    if-lez v4, :cond_4

    .line 31
    .line 32
    iget-object v4, p0, LX3/k;->j:LC3/T;

    .line 33
    .line 34
    invoke-virtual {v4}, LC3/T;->e()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v4

    .line 38
    check-cast v4, LX3/k$g;

    .line 39
    .line 40
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 41
    .line 42
    .line 43
    if-eqz v3, :cond_3

    .line 44
    .line 45
    iget v3, v4, LX3/k$g;->b:I

    .line 46
    .line 47
    if-eqz v3, :cond_2

    .line 48
    .line 49
    if-ne v3, v2, :cond_1

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_1
    invoke-virtual {v1}, LX3/e;->i()V

    .line 53
    .line 54
    .line 55
    goto :goto_2

    .line 56
    :cond_2
    :goto_1
    new-instance v5, LX3/k$g;

    .line 57
    .line 58
    iget-wide v9, v4, LX3/k$g;->c:J

    .line 59
    .line 60
    iget-wide v6, v4, LX3/k$g;->a:J

    .line 61
    .line 62
    const/4 v8, 0x0

    .line 63
    invoke-direct/range {v5 .. v10}, LX3/k$g;-><init>(JIJ)V

    .line 64
    .line 65
    .line 66
    move-object v4, v5

    .line 67
    :goto_2
    const/4 v3, 0x0

    .line 68
    :cond_3
    iget-wide v5, v4, LX3/k$g;->c:J

    .line 69
    .line 70
    invoke-virtual {v0, v5, v6, v4}, LC3/T;->a(JLjava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_4
    iput-object v0, p0, LX3/k;->j:LC3/T;

    .line 75
    .line 76
    return-void
.end method

.method public final isEnded()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LX3/k$c;->i:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, LX3/k$c;->j:LX3/k;

    .line 6
    .line 7
    iget v0, p0, LX3/k;->o:I

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-boolean v0, p0, LX3/k;->r:Z

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-object p0, p0, LX3/k;->e:LX3/e;

    .line 16
    .line 17
    invoke-virtual {p0}, LX3/e;->isEnded()Z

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

.method public final isInitialized()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LX3/k$c;->i:Z

    .line 2
    .line 3
    return p0
.end method

.method public final j(F)V
    .locals 1

    .line 1
    iget-object p0, p0, LX3/k$c;->j:LX3/k;

    .line 2
    .line 3
    iget-object v0, p0, LX3/k;->i:LX3/p;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, LX3/p;->c(F)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, LX3/k;->e:LX3/e;

    .line 9
    .line 10
    invoke-virtual {p0, p1}, LX3/e;->j(F)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final k(Lz3/r;JILjava/util/List;)V
    .locals 6

    .line 1
    iget-boolean v0, p0, LX3/k$c;->i:Z

    .line 2
    .line 3
    invoke-static {v0}, LF3/m;->y(Z)V

    .line 4
    .line 5
    .line 6
    invoke-static {p5}, LUf/E;->y(Ljava/util/Collection;)LUf/E;

    .line 7
    .line 8
    .line 9
    move-result-object p5

    .line 10
    iput-object p5, p0, LX3/k$c;->b:LUf/E;

    .line 11
    .line 12
    const/4 p5, 0x1

    .line 13
    iput-object p1, p0, LX3/k$c;->c:Lz3/r;

    .line 14
    .line 15
    iget-object v0, p0, LX3/k$c;->j:LX3/k;

    .line 16
    .line 17
    const/4 v1, 0x0

    .line 18
    iput-boolean v1, v0, LX3/k;->r:Z

    .line 19
    .line 20
    invoke-virtual {p0, p1}, LX3/k$c;->w(Lz3/r;)V

    .line 21
    .line 22
    .line 23
    iget-wide v2, p0, LX3/k$c;->e:J

    .line 24
    .line 25
    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    cmp-long p1, v2, v4

    .line 31
    .line 32
    if-nez p1, :cond_0

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    move p5, v1

    .line 36
    :goto_0
    iget-boolean p1, v0, LX3/k;->d:Z

    .line 37
    .line 38
    if-nez p1, :cond_2

    .line 39
    .line 40
    if-eqz p5, :cond_1

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_1
    return-void

    .line 44
    :cond_2
    :goto_1
    if-eqz p5, :cond_3

    .line 45
    .line 46
    const-wide/high16 v1, -0x4000000000000000L    # -2.0

    .line 47
    .line 48
    goto :goto_2

    .line 49
    :cond_3
    const-wide/16 v4, 0x1

    .line 50
    .line 51
    add-long v1, v2, v4

    .line 52
    .line 53
    :goto_2
    iget-object v0, v0, LX3/k;->j:LC3/T;

    .line 54
    .line 55
    move-object p1, p0

    .line 56
    new-instance p0, LX3/k$g;

    .line 57
    .line 58
    iget-wide v3, p1, LX3/k$c;->d:J

    .line 59
    .line 60
    add-long p1, p2, v3

    .line 61
    .line 62
    move p3, p4

    .line 63
    move-wide p4, v1

    .line 64
    invoke-direct/range {p0 .. p5}, LX3/k$g;-><init>(JIJ)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v0, p4, p5, p0}, LC3/T;->a(JLjava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    return-void
.end method

.method public final l()V
    .locals 1

    .line 1
    iget-object p0, p0, LX3/k$c;->j:LX3/k;

    .line 2
    .line 3
    iget-boolean v0, p0, LX3/k;->d:Z

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object p0, p0, LX3/k;->e:LX3/e;

    .line 8
    .line 9
    invoke-virtual {p0}, LX3/e;->l()V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public final m()V
    .locals 1

    .line 1
    iget-object p0, p0, LX3/k$c;->j:LX3/k;

    .line 2
    .line 3
    iget-boolean v0, p0, LX3/k;->d:Z

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object p0, p0, LX3/k;->e:LX3/e;

    .line 8
    .line 9
    invoke-virtual {p0}, LX3/e;->m()V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public final n(I)V
    .locals 0

    .line 1
    iget-object p0, p0, LX3/k$c;->j:LX3/k;

    .line 2
    .line 3
    iget-object p0, p0, LX3/k;->e:LX3/e;

    .line 4
    .line 5
    invoke-virtual {p0, p1}, LX3/e;->n(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final o()V
    .locals 3

    .line 1
    iget-object p0, p0, LX3/k$c;->j:LX3/k;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    sget-object v0, LC3/L;->c:LC3/L;

    .line 7
    .line 8
    iget v1, v0, LC3/L;->a:I

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    iget v0, v0, LC3/L;->b:I

    .line 12
    .line 13
    invoke-virtual {p0, v2, v1, v0}, LX3/k;->b(Landroid/view/Surface;II)V

    .line 14
    .line 15
    .line 16
    iput-object v2, p0, LX3/k;->n:Landroid/util/Pair;

    .line 17
    .line 18
    return-void
.end method

.method public final onVideoSizeChanged(Lz3/W;)V
    .locals 3

    .line 1
    iget-object v0, p0, LX3/k$c;->g:LX3/J$a;

    .line 2
    .line 3
    iget-object p0, p0, LX3/k$c;->h:Ljava/util/concurrent/Executor;

    .line 4
    .line 5
    new-instance v1, LX3/l;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, v0, v2, p1}, LX3/l;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    invoke-interface {p0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final p(Landroid/view/Surface;LC3/L;)V
    .locals 1

    .line 1
    iget-object p0, p0, LX3/k$c;->j:LX3/k;

    .line 2
    .line 3
    iget-object v0, p0, LX3/k;->n:Landroid/util/Pair;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, v0, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v0, Landroid/view/Surface;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    iget-object v0, p0, LX3/k;->n:Landroid/util/Pair;

    .line 18
    .line 19
    iget-object v0, v0, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v0, LC3/L;

    .line 22
    .line 23
    invoke-virtual {v0, p2}, LC3/L;->equals(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_0

    .line 28
    .line 29
    return-void

    .line 30
    :cond_0
    invoke-static {p1, p2}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    iput-object v0, p0, LX3/k;->n:Landroid/util/Pair;

    .line 35
    .line 36
    iget v0, p2, LC3/L;->a:I

    .line 37
    .line 38
    iget p2, p2, LC3/L;->b:I

    .line 39
    .line 40
    invoke-virtual {p0, p1, v0, p2}, LX3/k;->b(Landroid/view/Surface;II)V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public final q(Z)V
    .locals 4

    .line 1
    iget-boolean v0, p0, LX3/k$c;->i:Z

    .line 2
    .line 3
    iget-object v1, p0, LX3/k$c;->j:LX3/k;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    iput-wide v2, p0, LX3/k$c;->e:J

    .line 13
    .line 14
    invoke-static {v1, p1}, LX3/k;->a(LX3/k;Z)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    const/4 p0, 0x0

    .line 19
    throw p0
.end method

.method public final r(JLX3/i$a;)Z
    .locals 8

    .line 1
    iget-boolean v0, p0, LX3/k$c;->i:Z

    .line 2
    .line 3
    invoke-static {v0}, LF3/m;->y(Z)V

    .line 4
    .line 5
    .line 6
    iget-wide v0, p0, LX3/k$c;->d:J

    .line 7
    .line 8
    add-long/2addr p1, v0

    .line 9
    iget-object v0, p0, LX3/k$c;->j:LX3/k;

    .line 10
    .line 11
    iget-object v1, v0, LX3/k;->i:LX3/p;

    .line 12
    .line 13
    iget-wide v2, v1, LX3/p;->a:J

    .line 14
    .line 15
    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    cmp-long v6, v2, v4

    .line 21
    .line 22
    if-nez v6, :cond_0

    .line 23
    .line 24
    move-wide p1, v4

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    iget-wide v6, v1, LX3/p;->b:J

    .line 27
    .line 28
    long-to-double v6, v6

    .line 29
    sub-long/2addr p1, v2

    .line 30
    long-to-double p1, p1

    .line 31
    iget-wide v1, v1, LX3/p;->c:D

    .line 32
    .line 33
    mul-double/2addr p1, v1

    .line 34
    add-double/2addr p1, v6

    .line 35
    double-to-long p1, p1

    .line 36
    :goto_0
    cmp-long v1, p1, v4

    .line 37
    .line 38
    const/4 v2, 0x1

    .line 39
    if-eqz v1, :cond_1

    .line 40
    .line 41
    iget-wide v6, v0, LX3/k;->h:J

    .line 42
    .line 43
    cmp-long v1, v6, v4

    .line 44
    .line 45
    if-eqz v1, :cond_1

    .line 46
    .line 47
    cmp-long p1, p1, v6

    .line 48
    .line 49
    if-gez p1, :cond_1

    .line 50
    .line 51
    iget p1, p0, LX3/k$c;->f:I

    .line 52
    .line 53
    const/4 p2, 0x2

    .line 54
    if-ge p1, p2, :cond_1

    .line 55
    .line 56
    add-int/2addr p1, v2

    .line 57
    iput p1, p0, LX3/k$c;->f:I

    .line 58
    .line 59
    invoke-virtual {p3}, LX3/i$a;->b()V

    .line 60
    .line 61
    .line 62
    return v2

    .line 63
    :cond_1
    iget p0, v0, LX3/k;->s:I

    .line 64
    .line 65
    const/4 p1, -0x1

    .line 66
    const/4 p2, 0x0

    .line 67
    if-eq p0, p1, :cond_3

    .line 68
    .line 69
    iget p1, v0, LX3/k;->t:I

    .line 70
    .line 71
    if-eq p0, p1, :cond_2

    .line 72
    .line 73
    goto :goto_1

    .line 74
    :cond_2
    const/4 p0, 0x0

    .line 75
    throw p0

    .line 76
    :cond_3
    :goto_1
    return p2
.end method

.method public final release()V
    .locals 2

    .line 1
    iget-object p0, p0, LX3/k$c;->j:LX3/k;

    .line 2
    .line 3
    iget v0, p0, LX3/k;->p:I

    .line 4
    .line 5
    const/4 v1, 0x2

    .line 6
    if-ne v0, v1, :cond_0

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    iget-object v0, p0, LX3/k;->l:LC3/t;

    .line 10
    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    invoke-interface {v0}, LC3/t;->b()V

    .line 14
    .line 15
    .line 16
    :cond_1
    const/4 v0, 0x0

    .line 17
    iput-object v0, p0, LX3/k;->n:Landroid/util/Pair;

    .line 18
    .line 19
    iput v1, p0, LX3/k;->p:I

    .line 20
    .line 21
    return-void
.end method

.method public final render(JJ)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LX3/J$c;
        }
    .end annotation

    .line 1
    iget-wide v0, p0, LX3/k$c;->d:J

    .line 2
    .line 3
    add-long/2addr p1, v0

    .line 4
    iget-object p0, p0, LX3/k$c;->j:LX3/k;

    .line 5
    .line 6
    iget-object p0, p0, LX3/k;->e:LX3/e;

    .line 7
    .line 8
    invoke-virtual {p0, p1, p2, p3, p4}, LX3/e;->render(JJ)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final s(LX3/h;LZf/h;)V
    .locals 0

    .line 1
    iput-object p1, p0, LX3/k$c;->g:LX3/J$a;

    .line 2
    .line 3
    iput-object p2, p0, LX3/k$c;->h:Ljava/util/concurrent/Executor;

    .line 4
    .line 5
    return-void
.end method

.method public final t(LX3/n;)V
    .locals 0

    .line 1
    iget-object p0, p0, LX3/k$c;->j:LX3/k;

    .line 2
    .line 3
    iput-object p1, p0, LX3/k;->m:LX3/n;

    .line 4
    .line 5
    iget-object p0, p0, LX3/k;->e:LX3/e;

    .line 6
    .line 7
    iput-object p1, p0, LX3/e;->j:LX3/n;

    .line 8
    .line 9
    return-void
.end method

.method public final u(Lz3/r;)Z
    .locals 18
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LX3/J$c;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-boolean v2, v0, LX3/k$c;->i:Z

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    xor-int/2addr v2, v3

    .line 9
    invoke-static {v2}, LF3/m;->y(Z)V

    .line 10
    .line 11
    .line 12
    const-string v2, "Color transfer "

    .line 13
    .line 14
    iget-object v0, v0, LX3/k$c;->j:LX3/k;

    .line 15
    .line 16
    iget v4, v0, LX3/k;->p:I

    .line 17
    .line 18
    const/4 v5, 0x0

    .line 19
    if-nez v4, :cond_0

    .line 20
    .line 21
    move v4, v3

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    move v4, v5

    .line 24
    :goto_0
    invoke-static {v4}, LF3/m;->y(Z)V

    .line 25
    .line 26
    .line 27
    iget-object v4, v1, Lz3/r;->E:Lz3/l;

    .line 28
    .line 29
    if-eqz v4, :cond_1

    .line 30
    .line 31
    invoke-virtual {v4}, Lz3/l;->d()Z

    .line 32
    .line 33
    .line 34
    move-result v6

    .line 35
    if-eqz v6, :cond_1

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_1
    sget-object v4, Lz3/l;->h:Lz3/l;

    .line 39
    .line 40
    :goto_1
    const-string v6, "EGL_EXT_gl_colorspace_bt2020_pq"

    .line 41
    .line 42
    const/16 v7, 0x21

    .line 43
    .line 44
    const/4 v8, 0x7

    .line 45
    iget v9, v4, Lz3/l;->c:I

    .line 46
    .line 47
    if-ne v9, v8, :cond_4

    .line 48
    .line 49
    :try_start_0
    sget v10, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 50
    .line 51
    const/16 v11, 0x22

    .line 52
    .line 53
    if-ge v10, v11, :cond_4

    .line 54
    .line 55
    if-lt v10, v7, :cond_2

    .line 56
    .line 57
    invoke-static {v6}, LC3/s;->c(Ljava/lang/String;)Z

    .line 58
    .line 59
    .line 60
    move-result v10

    .line 61
    if-eqz v10, :cond_2

    .line 62
    .line 63
    move v10, v3

    .line 64
    goto :goto_2

    .line 65
    :cond_2
    move v10, v5

    .line 66
    :goto_2
    if-nez v10, :cond_3

    .line 67
    .line 68
    goto :goto_3

    .line 69
    :cond_3
    iget v12, v4, Lz3/l;->a:I

    .line 70
    .line 71
    iget v13, v4, Lz3/l;->b:I

    .line 72
    .line 73
    iget-object v2, v4, Lz3/l;->d:[B

    .line 74
    .line 75
    iget v15, v4, Lz3/l;->e:I

    .line 76
    .line 77
    iget v3, v4, Lz3/l;->f:I

    .line 78
    .line 79
    new-instance v11, Lz3/l;

    .line 80
    .line 81
    const/4 v14, 0x6

    .line 82
    move-object/from16 v17, v2

    .line 83
    .line 84
    move/from16 v16, v3

    .line 85
    .line 86
    invoke-direct/range {v11 .. v17}, Lz3/l;-><init>(IIIII[B)V

    .line 87
    .line 88
    .line 89
    move-object v4, v11

    .line 90
    goto :goto_5

    .line 91
    :catch_0
    move-exception v0

    .line 92
    goto :goto_6

    .line 93
    :cond_4
    :goto_3
    const/4 v10, 0x6

    .line 94
    if-ne v9, v10, :cond_6

    .line 95
    .line 96
    sget v8, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 97
    .line 98
    if-lt v8, v7, :cond_5

    .line 99
    .line 100
    invoke-static {v6}, LC3/s;->c(Ljava/lang/String;)Z

    .line 101
    .line 102
    .line 103
    move-result v6

    .line 104
    if-eqz v6, :cond_5

    .line 105
    .line 106
    goto :goto_4

    .line 107
    :cond_5
    move v3, v5

    .line 108
    goto :goto_4

    .line 109
    :cond_6
    if-ne v9, v8, :cond_7

    .line 110
    .line 111
    const-string v3, "EGL_EXT_gl_colorspace_bt2020_hlg"

    .line 112
    .line 113
    invoke-static {v3}, LC3/s;->c(Ljava/lang/String;)Z

    .line 114
    .line 115
    .line 116
    move-result v3

    .line 117
    :cond_7
    :goto_4
    if-eqz v3, :cond_9

    .line 118
    .line 119
    const/4 v2, 0x2

    .line 120
    if-eq v9, v2, :cond_8

    .line 121
    .line 122
    const/16 v2, 0xa

    .line 123
    .line 124
    if-ne v9, v2, :cond_a

    .line 125
    .line 126
    :cond_8
    sget-object v4, Lz3/l;->h:Lz3/l;

    .line 127
    .line 128
    goto :goto_5

    .line 129
    :cond_9
    sget-object v3, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 130
    .line 131
    new-instance v3, Ljava/lang/StringBuilder;

    .line 132
    .line 133
    invoke-direct {v3, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    invoke-virtual {v3, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 137
    .line 138
    .line 139
    const-string v2, " is not supported. Falling back to OpenGl tone mapping."

    .line 140
    .line 141
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 142
    .line 143
    .line 144
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v2

    .line 148
    invoke-static {v2}, LC3/x;->g(Ljava/lang/String;)V

    .line 149
    .line 150
    .line 151
    sget-object v4, Lz3/l;->h:Lz3/l;
    :try_end_0
    .catch LC3/s$a; {:try_start_0 .. :try_end_0} :catch_0

    .line 152
    .line 153
    :cond_a
    :goto_5
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 154
    .line 155
    .line 156
    move-result-object v1

    .line 157
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 158
    .line 159
    .line 160
    iget-object v2, v0, LX3/k;->f:LC3/Q;

    .line 161
    .line 162
    const/4 v3, 0x0

    .line 163
    invoke-virtual {v2, v1, v3}, LC3/Q;->createHandler(Landroid/os/Looper;Landroid/os/Handler$Callback;)LC3/S;

    .line 164
    .line 165
    .line 166
    move-result-object v1

    .line 167
    iput-object v1, v0, LX3/k;->l:LC3/t;

    .line 168
    .line 169
    new-instance v2, LI3/T;

    .line 170
    .line 171
    invoke-direct {v2, v1}, LI3/T;-><init>(LC3/t;)V

    .line 172
    .line 173
    .line 174
    iget-object v1, v0, LX3/k;->b:LX3/k$f;

    .line 175
    .line 176
    iget-object v3, v0, LX3/k;->a:Landroid/content/Context;

    .line 177
    .line 178
    invoke-virtual {v1, v3, v4, v0, v2}, LX3/k$f;->a(Landroid/content/Context;Lz3/l;Lz3/V$b;LI3/T;)Lz3/V;

    .line 179
    .line 180
    .line 181
    move-result-object v0

    .line 182
    invoke-interface {v0}, Lz3/V;->f()V

    .line 183
    .line 184
    .line 185
    const/4 v0, 0x0

    .line 186
    throw v0

    .line 187
    :goto_6
    new-instance v2, LX3/J$c;

    .line 188
    .line 189
    invoke-direct {v2, v0, v1}, LX3/J$c;-><init>(Ljava/lang/Exception;Lz3/r;)V

    .line 190
    .line 191
    .line 192
    throw v2
.end method

.method public final v(Z)V
    .locals 1

    .line 1
    iget-object p0, p0, LX3/k$c;->j:LX3/k;

    .line 2
    .line 3
    iget-boolean v0, p0, LX3/k;->d:Z

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object p0, p0, LX3/k;->e:LX3/e;

    .line 8
    .line 9
    invoke-virtual {p0, p1}, LX3/e;->v(Z)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public final w(Lz3/r;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Lz3/r;->a()Lz3/r$a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    iget-object p1, p1, Lz3/r;->E:Lz3/l;

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1}, Lz3/l;->d()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    sget-object p1, Lz3/l;->h:Lz3/l;

    .line 17
    .line 18
    :goto_0
    iput-object p1, p0, Lz3/r$a;->D:Lz3/l;

    .line 19
    .line 20
    invoke-virtual {p0}, Lz3/r$a;->a()Lz3/r;

    .line 21
    .line 22
    .line 23
    const/4 p0, 0x0

    .line 24
    throw p0
.end method
