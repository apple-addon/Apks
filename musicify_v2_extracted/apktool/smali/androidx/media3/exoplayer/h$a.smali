.class public final Landroidx/media3/exoplayer/h$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LR3/z;
.implements Landroidx/media3/exoplayer/drm/j;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation


# instance fields
.field public final a:Landroidx/media3/exoplayer/h$c;

.field public final synthetic b:Landroidx/media3/exoplayer/h;


# direct methods
.method public constructor <init>(Landroidx/media3/exoplayer/h;Landroidx/media3/exoplayer/h$c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/h$a;->b:Landroidx/media3/exoplayer/h;

    .line 5
    .line 6
    iput-object p2, p0, Landroidx/media3/exoplayer/h$a;->a:Landroidx/media3/exoplayer/h$c;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final D(ILR3/v$b;)Landroid/util/Pair;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "LR3/v$b;",
            ")",
            "Landroid/util/Pair<",
            "Ljava/lang/Integer;",
            "LR3/v$b;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/h$a;->a:Landroidx/media3/exoplayer/h$c;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p2, :cond_3

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    :goto_0
    iget-object v2, p0, Landroidx/media3/exoplayer/h$c;->c:Ljava/util/ArrayList;

    .line 8
    .line 9
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    if-ge v1, v2, :cond_1

    .line 14
    .line 15
    iget-object v2, p0, Landroidx/media3/exoplayer/h$c;->c:Ljava/util/ArrayList;

    .line 16
    .line 17
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    check-cast v2, LR3/v$b;

    .line 22
    .line 23
    iget-wide v2, v2, LR3/v$b;->d:J

    .line 24
    .line 25
    iget-wide v4, p2, LR3/v$b;->d:J

    .line 26
    .line 27
    cmp-long v2, v2, v4

    .line 28
    .line 29
    if-nez v2, :cond_0

    .line 30
    .line 31
    iget-object v1, p0, Landroidx/media3/exoplayer/h$c;->b:Ljava/lang/Object;

    .line 32
    .line 33
    sget v2, LI3/a;->g:I

    .line 34
    .line 35
    iget-object v2, p2, LR3/v$b;->a:Ljava/lang/Object;

    .line 36
    .line 37
    invoke-static {v1, v2}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    invoke-virtual {p2, v1}, LR3/v$b;->a(Ljava/lang/Object;)LR3/v$b;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    goto :goto_1

    .line 46
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_1
    move-object p2, v0

    .line 50
    :goto_1
    if-nez p2, :cond_2

    .line 51
    .line 52
    return-object v0

    .line 53
    :cond_2
    move-object v0, p2

    .line 54
    :cond_3
    iget p0, p0, Landroidx/media3/exoplayer/h$c;->d:I

    .line 55
    .line 56
    add-int/2addr p1, p0

    .line 57
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    invoke-static {p0, v0}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    return-object p0
.end method

.method public final i(ILR3/v$b;LR3/q;LR3/t;)V
    .locals 1

    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/media3/exoplayer/h$a;->D(ILR3/v$b;)Landroid/util/Pair;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    iget-object p2, p0, Landroidx/media3/exoplayer/h$a;->b:Landroidx/media3/exoplayer/h;

    .line 8
    .line 9
    iget-object p2, p2, Landroidx/media3/exoplayer/h;->i:LC3/t;

    .line 10
    .line 11
    new-instance v0, LI3/k0;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1, p3, p4}, LI3/k0;-><init>(Landroidx/media3/exoplayer/h$a;Landroid/util/Pair;LR3/q;LR3/t;)V

    .line 14
    .line 15
    .line 16
    invoke-interface {p2, v0}, LC3/t;->post(Ljava/lang/Runnable;)Z

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public final j(ILR3/v$b;LR3/t;)V
    .locals 1

    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/media3/exoplayer/h$a;->D(ILR3/v$b;)Landroid/util/Pair;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    iget-object p2, p0, Landroidx/media3/exoplayer/h$a;->b:Landroidx/media3/exoplayer/h;

    .line 8
    .line 9
    iget-object p2, p2, Landroidx/media3/exoplayer/h;->i:LC3/t;

    .line 10
    .line 11
    new-instance v0, LI3/i0;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1, p3}, LI3/i0;-><init>(Landroidx/media3/exoplayer/h$a;Landroid/util/Pair;LR3/t;)V

    .line 14
    .line 15
    .line 16
    invoke-interface {p2, v0}, LC3/t;->post(Ljava/lang/Runnable;)Z

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public final l(ILR3/v$b;LR3/t;)V
    .locals 1

    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/media3/exoplayer/h$a;->D(ILR3/v$b;)Landroid/util/Pair;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    iget-object p2, p0, Landroidx/media3/exoplayer/h$a;->b:Landroidx/media3/exoplayer/h;

    .line 8
    .line 9
    iget-object p2, p2, Landroidx/media3/exoplayer/h;->i:LC3/t;

    .line 10
    .line 11
    new-instance v0, LI3/m0;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1, p3}, LI3/m0;-><init>(Landroidx/media3/exoplayer/h$a;Landroid/util/Pair;LR3/t;)V

    .line 14
    .line 15
    .line 16
    invoke-interface {p2, v0}, LC3/t;->post(Ljava/lang/Runnable;)Z

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public final m(ILR3/v$b;LR3/q;LR3/t;)V
    .locals 1

    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/media3/exoplayer/h$a;->D(ILR3/v$b;)Landroid/util/Pair;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    iget-object p2, p0, Landroidx/media3/exoplayer/h$a;->b:Landroidx/media3/exoplayer/h;

    .line 8
    .line 9
    iget-object p2, p2, Landroidx/media3/exoplayer/h;->i:LC3/t;

    .line 10
    .line 11
    new-instance v0, LI3/o0;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1, p3, p4}, LI3/o0;-><init>(Landroidx/media3/exoplayer/h$a;Landroid/util/Pair;LR3/q;LR3/t;)V

    .line 14
    .line 15
    .line 16
    invoke-interface {p2, v0}, LC3/t;->post(Ljava/lang/Runnable;)Z

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public final onDrmKeysLoaded(ILR3/v$b;Landroidx/media3/exoplayer/drm/v;)V
    .locals 1

    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/media3/exoplayer/h$a;->D(ILR3/v$b;)Landroid/util/Pair;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    iget-object p2, p0, Landroidx/media3/exoplayer/h$a;->b:Landroidx/media3/exoplayer/h;

    .line 8
    .line 9
    iget-object p2, p2, Landroidx/media3/exoplayer/h;->i:LC3/t;

    .line 10
    .line 11
    new-instance v0, LI3/j0;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1, p3}, LI3/j0;-><init>(Landroidx/media3/exoplayer/h$a;Landroid/util/Pair;Landroidx/media3/exoplayer/drm/v;)V

    .line 14
    .line 15
    .line 16
    invoke-interface {p2, v0}, LC3/t;->post(Ljava/lang/Runnable;)Z

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public final onDrmKeysRestored(ILR3/v$b;)V
    .locals 2

    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/media3/exoplayer/h$a;->D(ILR3/v$b;)Landroid/util/Pair;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    iget-object p2, p0, Landroidx/media3/exoplayer/h$a;->b:Landroidx/media3/exoplayer/h;

    .line 8
    .line 9
    iget-object p2, p2, Landroidx/media3/exoplayer/h;->i:LC3/t;

    .line 10
    .line 11
    new-instance v0, LI3/n0;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-direct {v0, p0, v1, p1}, LI3/n0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    invoke-interface {p2, v0}, LC3/t;->post(Ljava/lang/Runnable;)Z

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public final onDrmSessionAcquired(ILR3/v$b;I)V
    .locals 1

    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/media3/exoplayer/h$a;->D(ILR3/v$b;)Landroid/util/Pair;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    iget-object p2, p0, Landroidx/media3/exoplayer/h$a;->b:Landroidx/media3/exoplayer/h;

    .line 8
    .line 9
    iget-object p2, p2, Landroidx/media3/exoplayer/h;->i:LC3/t;

    .line 10
    .line 11
    new-instance v0, LI3/p0;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1, p3}, LI3/p0;-><init>(Landroidx/media3/exoplayer/h$a;Landroid/util/Pair;I)V

    .line 14
    .line 15
    .line 16
    invoke-interface {p2, v0}, LC3/t;->post(Ljava/lang/Runnable;)Z

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public final onDrmSessionManagerError(ILR3/v$b;Ljava/lang/Exception;)V
    .locals 1

    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/media3/exoplayer/h$a;->D(ILR3/v$b;)Landroid/util/Pair;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    iget-object p2, p0, Landroidx/media3/exoplayer/h$a;->b:Landroidx/media3/exoplayer/h;

    .line 8
    .line 9
    iget-object p2, p2, Landroidx/media3/exoplayer/h;->i:LC3/t;

    .line 10
    .line 11
    new-instance v0, LI3/l0;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1, p3}, LI3/l0;-><init>(Landroidx/media3/exoplayer/h$a;Landroid/util/Pair;Ljava/lang/Exception;)V

    .line 14
    .line 15
    .line 16
    invoke-interface {p2, v0}, LC3/t;->post(Ljava/lang/Runnable;)Z

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public final onDrmSessionReleased(ILR3/v$b;)V
    .locals 2

    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/media3/exoplayer/h$a;->D(ILR3/v$b;)Landroid/util/Pair;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    iget-object p2, p0, Landroidx/media3/exoplayer/h$a;->b:Landroidx/media3/exoplayer/h;

    .line 8
    .line 9
    iget-object p2, p2, Landroidx/media3/exoplayer/h;->i:LC3/t;

    .line 10
    .line 11
    new-instance v0, LC3/H;

    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    invoke-direct {v0, p0, v1, p1}, LC3/H;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    invoke-interface {p2, v0}, LC3/t;->post(Ljava/lang/Runnable;)Z

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public final u(ILR3/v$b;LR3/q;LR3/t;Ljava/io/IOException;Z)V
    .locals 8

    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/media3/exoplayer/h$a;->D(ILR3/v$b;)Landroid/util/Pair;

    .line 2
    .line 3
    .line 4
    move-result-object v2

    .line 5
    if-eqz v2, :cond_0

    .line 6
    .line 7
    iget-object p1, p0, Landroidx/media3/exoplayer/h$a;->b:Landroidx/media3/exoplayer/h;

    .line 8
    .line 9
    iget-object p1, p1, Landroidx/media3/exoplayer/h;->i:LC3/t;

    .line 10
    .line 11
    new-instance v0, LI3/r0;

    .line 12
    .line 13
    const/4 v7, 0x0

    .line 14
    move-object v1, p0

    .line 15
    move-object v3, p3

    .line 16
    move-object v4, p4

    .line 17
    move-object v5, p5

    .line 18
    move v6, p6

    .line 19
    invoke-direct/range {v0 .. v7}, LI3/r0;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/io/IOException;ZI)V

    .line 20
    .line 21
    .line 22
    invoke-interface {p1, v0}, LC3/t;->post(Ljava/lang/Runnable;)Z

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
.end method

.method public final y(ILR3/v$b;LR3/q;LR3/t;I)V
    .locals 1

    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/media3/exoplayer/h$a;->D(ILR3/v$b;)Landroid/util/Pair;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    iget-object p1, p0, Landroidx/media3/exoplayer/h$a;->b:Landroidx/media3/exoplayer/h;

    .line 8
    .line 9
    iget-object v0, p1, Landroidx/media3/exoplayer/h;->i:LC3/t;

    .line 10
    .line 11
    move-object p1, p0

    .line 12
    new-instance p0, LI3/q0;

    .line 13
    .line 14
    invoke-direct/range {p0 .. p5}, LI3/q0;-><init>(Landroidx/media3/exoplayer/h$a;Landroid/util/Pair;LR3/q;LR3/t;I)V

    .line 15
    .line 16
    .line 17
    invoke-interface {v0, p0}, LC3/t;->post(Ljava/lang/Runnable;)Z

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method
