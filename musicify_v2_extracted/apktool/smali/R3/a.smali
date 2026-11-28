.class public abstract LR3/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LR3/v;


# instance fields
.field public final a:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "LR3/v$c;",
            ">;"
        }
    .end annotation
.end field

.field public final b:Ljava/util/HashSet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashSet<",
            "LR3/v$c;",
            ">;"
        }
    .end annotation
.end field

.field public final c:LR3/z$a;

.field public final d:Landroidx/media3/exoplayer/drm/j$a;

.field public e:Landroid/os/Looper;

.field public f:Lz3/M;

.field public g:LJ3/R0;


# direct methods
.method public constructor <init>()V
    .locals 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, LR3/a;->a:Ljava/util/ArrayList;

    .line 11
    .line 12
    new-instance v0, Ljava/util/HashSet;

    .line 13
    .line 14
    invoke-direct {v0, v1}, Ljava/util/HashSet;-><init>(I)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, LR3/a;->b:Ljava/util/HashSet;

    .line 18
    .line 19
    new-instance v0, LR3/z$a;

    .line 20
    .line 21
    new-instance v1, Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 22
    .line 23
    invoke-direct {v1}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    .line 24
    .line 25
    .line 26
    const/4 v2, 0x0

    .line 27
    const/4 v3, 0x0

    .line 28
    invoke-direct {v0, v1, v2, v3}, LR3/z$a;-><init>(Ljava/util/concurrent/CopyOnWriteArrayList;ILR3/v$b;)V

    .line 29
    .line 30
    .line 31
    iput-object v0, p0, LR3/a;->c:LR3/z$a;

    .line 32
    .line 33
    new-instance v0, Landroidx/media3/exoplayer/drm/j$a;

    .line 34
    .line 35
    invoke-direct {v0}, Landroidx/media3/exoplayer/drm/j$a;-><init>()V

    .line 36
    .line 37
    .line 38
    iput-object v0, p0, LR3/a;->d:Landroidx/media3/exoplayer/drm/j$a;

    .line 39
    .line 40
    return-void
.end method


# virtual methods
.method public final a(LR3/v$c;)V
    .locals 2

    .line 1
    iget-object v0, p0, LR3/a;->e:Landroid/os/Looper;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LR3/a;->b:Ljava/util/HashSet;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/util/HashSet;->isEmpty()Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    invoke-virtual {v0, p1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0}, LR3/a;->q()V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public final c(LR3/v$c;LF3/C;LJ3/R0;)V
    .locals 2

    .line 1
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, LR3/a;->e:Landroid/os/Looper;

    .line 6
    .line 7
    if-eqz v1, :cond_1

    .line 8
    .line 9
    if-ne v1, v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v1, 0x0

    .line 13
    goto :goto_1

    .line 14
    :cond_1
    :goto_0
    const/4 v1, 0x1

    .line 15
    :goto_1
    invoke-static {v1}, LF3/m;->n(Z)V

    .line 16
    .line 17
    .line 18
    iput-object p3, p0, LR3/a;->g:LJ3/R0;

    .line 19
    .line 20
    iget-object p3, p0, LR3/a;->f:Lz3/M;

    .line 21
    .line 22
    iget-object v1, p0, LR3/a;->a:Ljava/util/ArrayList;

    .line 23
    .line 24
    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    iget-object v1, p0, LR3/a;->e:Landroid/os/Looper;

    .line 28
    .line 29
    if-nez v1, :cond_2

    .line 30
    .line 31
    iput-object v0, p0, LR3/a;->e:Landroid/os/Looper;

    .line 32
    .line 33
    iget-object p3, p0, LR3/a;->b:Ljava/util/HashSet;

    .line 34
    .line 35
    invoke-virtual {p3, p1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0, p2}, LR3/a;->r(LF3/C;)V

    .line 39
    .line 40
    .line 41
    return-void

    .line 42
    :cond_2
    if-eqz p3, :cond_3

    .line 43
    .line 44
    invoke-virtual {p0, p1}, LR3/a;->a(LR3/v$c;)V

    .line 45
    .line 46
    .line 47
    invoke-interface {p1, p0, p3}, LR3/v$c;->a(LR3/a;Lz3/M;)V

    .line 48
    .line 49
    .line 50
    :cond_3
    return-void
.end method

.method public final d(LR3/v$c;)V
    .locals 1

    .line 1
    iget-object v0, p0, LR3/a;->a:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    const/4 p1, 0x0

    .line 13
    iput-object p1, p0, LR3/a;->e:Landroid/os/Looper;

    .line 14
    .line 15
    iput-object p1, p0, LR3/a;->f:Lz3/M;

    .line 16
    .line 17
    iput-object p1, p0, LR3/a;->g:LJ3/R0;

    .line 18
    .line 19
    iget-object p1, p0, LR3/a;->b:Ljava/util/HashSet;

    .line 20
    .line 21
    invoke-virtual {p1}, Ljava/util/HashSet;->clear()V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0}, LR3/a;->t()V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :cond_0
    invoke-virtual {p0, p1}, LR3/a;->m(LR3/v$c;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public final e(Landroid/os/Handler;Landroidx/media3/exoplayer/drm/j;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LR3/a;->d:Landroidx/media3/exoplayer/drm/j$a;

    .line 5
    .line 6
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    new-instance v0, Landroidx/media3/exoplayer/drm/j$a$a;

    .line 10
    .line 11
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, v0, Landroidx/media3/exoplayer/drm/j$a$a;->a:Landroid/os/Handler;

    .line 15
    .line 16
    iput-object p2, v0, Landroidx/media3/exoplayer/drm/j$a$a;->b:Landroidx/media3/exoplayer/drm/j;

    .line 17
    .line 18
    iget-object p0, p0, Landroidx/media3/exoplayer/drm/j$a;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 19
    .line 20
    invoke-virtual {p0, v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public final f(Landroidx/media3/exoplayer/drm/j;)V
    .locals 3

    .line 1
    iget-object p0, p0, LR3/a;->d:Landroidx/media3/exoplayer/drm/j$a;

    .line 2
    .line 3
    iget-object p0, p0, Landroidx/media3/exoplayer/drm/j$a;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Landroidx/media3/exoplayer/drm/j$a$a;

    .line 20
    .line 21
    iget-object v2, v1, Landroidx/media3/exoplayer/drm/j$a$a;->b:Landroidx/media3/exoplayer/drm/j;

    .line 22
    .line 23
    if-ne v2, p1, :cond_0

    .line 24
    .line 25
    invoke-virtual {p0, v1}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    return-void
.end method

.method public final m(LR3/v$c;)V
    .locals 2

    .line 1
    iget-object v0, p0, LR3/a;->b:Ljava/util/HashSet;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/HashSet;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    invoke-virtual {v0, p1}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/util/HashSet;->isEmpty()Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0}, LR3/a;->p()V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public final n(LR3/z;)V
    .locals 3

    .line 1
    iget-object p0, p0, LR3/a;->c:LR3/z$a;

    .line 2
    .line 3
    iget-object p0, p0, LR3/z$a;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    check-cast v1, LR3/z$a$a;

    .line 20
    .line 21
    iget-object v2, v1, LR3/z$a$a;->b:Ljava/lang/Object;

    .line 22
    .line 23
    if-ne v2, p1, :cond_0

    .line 24
    .line 25
    invoke-virtual {p0, v1}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    return-void
.end method

.method public final o(Landroid/os/Handler;LR3/z;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LR3/a;->c:LR3/z$a;

    .line 5
    .line 6
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    new-instance v0, LR3/z$a$a;

    .line 10
    .line 11
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, v0, LR3/z$a$a;->a:Landroid/os/Handler;

    .line 15
    .line 16
    iput-object p2, v0, LR3/z$a$a;->b:Ljava/lang/Object;

    .line 17
    .line 18
    iget-object p0, p0, LR3/z$a;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 19
    .line 20
    invoke-virtual {p0, v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public p()V
    .locals 0

    .line 1
    return-void
.end method

.method public q()V
    .locals 0

    .line 1
    return-void
.end method

.method public abstract r(LF3/C;)V
.end method

.method public final s(Lz3/M;)V
    .locals 2

    .line 1
    iput-object p1, p0, LR3/a;->f:Lz3/M;

    .line 2
    .line 3
    iget-object v0, p0, LR3/a;->a:Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    check-cast v1, LR3/v$c;

    .line 20
    .line 21
    invoke-interface {v1, p0, p1}, LR3/v$c;->a(LR3/a;Lz3/M;)V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    return-void
.end method

.method public abstract t()V
.end method
