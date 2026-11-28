.class public final LR3/g$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LR3/z;
.implements Landroidx/media3/exoplayer/drm/j;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LR3/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation


# instance fields
.field public final a:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation
.end field

.field public b:LR3/z$a;

.field public c:Landroidx/media3/exoplayer/drm/j$a;

.field public final synthetic d:LR3/g;


# direct methods
.method public constructor <init>(LR3/g;Ljava/lang/Object;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LR3/g$a;->d:LR3/g;

    .line 5
    .line 6
    new-instance v0, LR3/z$a;

    .line 7
    .line 8
    iget-object v1, p1, LR3/a;->c:LR3/z$a;

    .line 9
    .line 10
    iget-object v1, v1, LR3/z$a;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    const/4 v3, 0x0

    .line 14
    invoke-direct {v0, v1, v2, v3}, LR3/z$a;-><init>(Ljava/util/concurrent/CopyOnWriteArrayList;ILR3/v$b;)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, LR3/g$a;->b:LR3/z$a;

    .line 18
    .line 19
    new-instance v0, Landroidx/media3/exoplayer/drm/j$a;

    .line 20
    .line 21
    iget-object p1, p1, LR3/a;->d:Landroidx/media3/exoplayer/drm/j$a;

    .line 22
    .line 23
    iget-object p1, p1, Landroidx/media3/exoplayer/drm/j$a;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 24
    .line 25
    invoke-direct {v0, p1, v2, v3}, Landroidx/media3/exoplayer/drm/j$a;-><init>(Ljava/util/concurrent/CopyOnWriteArrayList;ILR3/v$b;)V

    .line 26
    .line 27
    .line 28
    iput-object v0, p0, LR3/g$a;->c:Landroidx/media3/exoplayer/drm/j$a;

    .line 29
    .line 30
    iput-object p2, p0, LR3/g$a;->a:Ljava/lang/Object;

    .line 31
    .line 32
    return-void
.end method


# virtual methods
.method public final D(ILR3/v$b;)Z
    .locals 3

    .line 1
    iget-object v0, p0, LR3/g$a;->a:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, LR3/g$a;->d:LR3/g;

    .line 4
    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    invoke-virtual {v1, v0, p2}, LR3/g;->u(Ljava/lang/Object;LR3/v$b;)LR3/v$b;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    if-nez p2, :cond_1

    .line 12
    .line 13
    const/4 p0, 0x0

    .line 14
    return p0

    .line 15
    :cond_0
    const/4 p2, 0x0

    .line 16
    :cond_1
    invoke-virtual {v1, v0, p1}, LR3/g;->w(Ljava/lang/Object;I)I

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    iget-object v0, p0, LR3/g$a;->b:LR3/z$a;

    .line 21
    .line 22
    iget v2, v0, LR3/z$a;->a:I

    .line 23
    .line 24
    if-ne v2, p1, :cond_2

    .line 25
    .line 26
    iget-object v0, v0, LR3/z$a;->b:LR3/v$b;

    .line 27
    .line 28
    invoke-static {v0, p2}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-nez v0, :cond_3

    .line 33
    .line 34
    :cond_2
    new-instance v0, LR3/z$a;

    .line 35
    .line 36
    iget-object v2, v1, LR3/a;->c:LR3/z$a;

    .line 37
    .line 38
    iget-object v2, v2, LR3/z$a;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 39
    .line 40
    invoke-direct {v0, v2, p1, p2}, LR3/z$a;-><init>(Ljava/util/concurrent/CopyOnWriteArrayList;ILR3/v$b;)V

    .line 41
    .line 42
    .line 43
    iput-object v0, p0, LR3/g$a;->b:LR3/z$a;

    .line 44
    .line 45
    :cond_3
    iget-object v0, p0, LR3/g$a;->c:Landroidx/media3/exoplayer/drm/j$a;

    .line 46
    .line 47
    iget v2, v0, Landroidx/media3/exoplayer/drm/j$a;->a:I

    .line 48
    .line 49
    if-ne v2, p1, :cond_4

    .line 50
    .line 51
    iget-object v0, v0, Landroidx/media3/exoplayer/drm/j$a;->b:LR3/v$b;

    .line 52
    .line 53
    invoke-static {v0, p2}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    if-nez v0, :cond_5

    .line 58
    .line 59
    :cond_4
    new-instance v0, Landroidx/media3/exoplayer/drm/j$a;

    .line 60
    .line 61
    iget-object v1, v1, LR3/a;->d:Landroidx/media3/exoplayer/drm/j$a;

    .line 62
    .line 63
    iget-object v1, v1, Landroidx/media3/exoplayer/drm/j$a;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 64
    .line 65
    invoke-direct {v0, v1, p1, p2}, Landroidx/media3/exoplayer/drm/j$a;-><init>(Ljava/util/concurrent/CopyOnWriteArrayList;ILR3/v$b;)V

    .line 66
    .line 67
    .line 68
    iput-object v0, p0, LR3/g$a;->c:Landroidx/media3/exoplayer/drm/j$a;

    .line 69
    .line 70
    :cond_5
    const/4 p0, 0x1

    .line 71
    return p0
.end method

.method public final E(LR3/t;LR3/v$b;)LR3/t;
    .locals 12

    .line 1
    iget-object p2, p0, LR3/g$a;->d:LR3/g;

    .line 2
    .line 3
    iget-object p0, p0, LR3/g$a;->a:Ljava/lang/Object;

    .line 4
    .line 5
    iget-wide v0, p1, LR3/t;->f:J

    .line 6
    .line 7
    invoke-virtual {p2, p0, v0, v1}, LR3/g;->v(Ljava/lang/Object;J)J

    .line 8
    .line 9
    .line 10
    move-result-wide v8

    .line 11
    iget-wide v2, p1, LR3/t;->g:J

    .line 12
    .line 13
    invoke-virtual {p2, p0, v2, v3}, LR3/g;->v(Ljava/lang/Object;J)J

    .line 14
    .line 15
    .line 16
    move-result-wide v10

    .line 17
    cmp-long p0, v8, v0

    .line 18
    .line 19
    if-nez p0, :cond_0

    .line 20
    .line 21
    cmp-long p0, v10, v2

    .line 22
    .line 23
    if-nez p0, :cond_0

    .line 24
    .line 25
    return-object p1

    .line 26
    :cond_0
    new-instance v2, LR3/t;

    .line 27
    .line 28
    iget v4, p1, LR3/t;->b:I

    .line 29
    .line 30
    iget-object v5, p1, LR3/t;->c:Lz3/r;

    .line 31
    .line 32
    iget v3, p1, LR3/t;->a:I

    .line 33
    .line 34
    iget v6, p1, LR3/t;->d:I

    .line 35
    .line 36
    iget-object v7, p1, LR3/t;->e:Ljava/lang/Object;

    .line 37
    .line 38
    invoke-direct/range {v2 .. v11}, LR3/t;-><init>(IILz3/r;ILjava/lang/Object;JJ)V

    .line 39
    .line 40
    .line 41
    return-object v2
.end method

.method public final i(ILR3/v$b;LR3/q;LR3/t;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LR3/g$a;->D(ILR3/v$b;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    iget-object p1, p0, LR3/g$a;->b:LR3/z$a;

    .line 8
    .line 9
    invoke-virtual {p0, p4, p2}, LR3/g$a;->E(LR3/t;LR3/v$b;)LR3/t;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    new-instance p2, LOd/l;

    .line 17
    .line 18
    invoke-direct {p2, p1, p3, p0}, LOd/l;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1, p2}, LR3/z$a;->a(LC3/o;)V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method public final j(ILR3/v$b;LR3/t;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LR3/g$a;->D(ILR3/v$b;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    iget-object p1, p0, LR3/g$a;->b:LR3/z$a;

    .line 8
    .line 9
    invoke-virtual {p0, p3, p2}, LR3/g$a;->E(LR3/t;LR3/v$b;)LR3/t;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    iget-object p2, p1, LR3/z$a;->b:LR3/v$b;

    .line 14
    .line 15
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    new-instance p3, LR3/y;

    .line 19
    .line 20
    invoke-direct {p3, p1, p2, p0}, LR3/y;-><init>(LR3/z$a;LR3/v$b;LR3/t;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1, p3}, LR3/z$a;->a(LC3/o;)V

    .line 24
    .line 25
    .line 26
    :cond_0
    return-void
.end method

.method public final l(ILR3/v$b;LR3/t;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LR3/g$a;->D(ILR3/v$b;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    iget-object p1, p0, LR3/g$a;->b:LR3/z$a;

    .line 8
    .line 9
    invoke-virtual {p0, p3, p2}, LR3/g$a;->E(LR3/t;LR3/v$b;)LR3/t;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    new-instance p2, LJ4/X0;

    .line 17
    .line 18
    const/4 p3, 0x1

    .line 19
    invoke-direct {p2, p1, p3, p0}, LJ4/X0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1, p2}, LR3/z$a;->a(LC3/o;)V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
.end method

.method public final m(ILR3/v$b;LR3/q;LR3/t;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LR3/g$a;->D(ILR3/v$b;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    iget-object p1, p0, LR3/g$a;->b:LR3/z$a;

    .line 8
    .line 9
    invoke-virtual {p0, p4, p2}, LR3/g$a;->E(LR3/t;LR3/v$b;)LR3/t;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    new-instance p2, LOd/k;

    .line 17
    .line 18
    const/4 p4, 0x1

    .line 19
    invoke-direct {p2, p1, p3, p0, p4}, LOd/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1, p2}, LR3/z$a;->a(LC3/o;)V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
.end method

.method public final onDrmKeysLoaded(ILR3/v$b;Landroidx/media3/exoplayer/drm/v;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LR3/g$a;->D(ILR3/v$b;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    iget-object p0, p0, LR3/g$a;->c:Landroidx/media3/exoplayer/drm/j$a;

    .line 8
    .line 9
    invoke-virtual {p0, p3}, Landroidx/media3/exoplayer/drm/j$a;->a(Landroidx/media3/exoplayer/drm/v;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public final onDrmKeysRestored(ILR3/v$b;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LR3/g$a;->D(ILR3/v$b;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    iget-object p0, p0, LR3/g$a;->c:Landroidx/media3/exoplayer/drm/j$a;

    .line 8
    .line 9
    invoke-virtual {p0}, Landroidx/media3/exoplayer/drm/j$a;->b()V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public final onDrmSessionAcquired(ILR3/v$b;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LR3/g$a;->D(ILR3/v$b;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    iget-object p0, p0, LR3/g$a;->c:Landroidx/media3/exoplayer/drm/j$a;

    .line 8
    .line 9
    invoke-virtual {p0, p3}, Landroidx/media3/exoplayer/drm/j$a;->c(I)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public final onDrmSessionManagerError(ILR3/v$b;Ljava/lang/Exception;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LR3/g$a;->D(ILR3/v$b;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    iget-object p0, p0, LR3/g$a;->c:Landroidx/media3/exoplayer/drm/j$a;

    .line 8
    .line 9
    invoke-virtual {p0, p3}, Landroidx/media3/exoplayer/drm/j$a;->d(Ljava/lang/Exception;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public final onDrmSessionReleased(ILR3/v$b;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LR3/g$a;->D(ILR3/v$b;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    iget-object p0, p0, LR3/g$a;->c:Landroidx/media3/exoplayer/drm/j$a;

    .line 8
    .line 9
    invoke-virtual {p0}, Landroidx/media3/exoplayer/drm/j$a;->e()V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public final u(ILR3/v$b;LR3/q;LR3/t;Ljava/io/IOException;Z)V
    .locals 6

    .line 1
    invoke-virtual {p0, p1, p2}, LR3/g$a;->D(ILR3/v$b;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    iget-object v1, p0, LR3/g$a;->b:LR3/z$a;

    .line 8
    .line 9
    invoke-virtual {p0, p4, p2}, LR3/g$a;->E(LR3/t;LR3/v$b;)LR3/t;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    new-instance v0, LR3/x;

    .line 17
    .line 18
    move-object v2, p3

    .line 19
    move-object v4, p5

    .line 20
    move v5, p6

    .line 21
    invoke-direct/range {v0 .. v5}, LR3/x;-><init>(LR3/z$a;LR3/q;LR3/t;Ljava/io/IOException;Z)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v1, v0}, LR3/z$a;->a(LC3/o;)V

    .line 25
    .line 26
    .line 27
    :cond_0
    return-void
.end method

.method public final y(ILR3/v$b;LR3/q;LR3/t;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LR3/g$a;->D(ILR3/v$b;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    iget-object p1, p0, LR3/g$a;->b:LR3/z$a;

    .line 8
    .line 9
    invoke-virtual {p0, p4, p2}, LR3/g$a;->E(LR3/t;LR3/v$b;)LR3/t;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    new-instance p2, LR3/w;

    .line 17
    .line 18
    invoke-direct {p2, p1, p3, p0, p5}, LR3/w;-><init>(LR3/z$a;LR3/q;LR3/t;I)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1, p2}, LR3/z$a;->a(LC3/o;)V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method
