.class public final Landroidx/media3/exoplayer/drm/k$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/media3/exoplayer/drm/k;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/drm/k;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# virtual methods
.method public final a(Lz3/r;)I
    .locals 0

    .line 1
    iget-object p0, p1, Lz3/r;->s:Lz3/p;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x1

    .line 6
    return p0

    .line 7
    :cond_0
    const/4 p0, 0x0

    .line 8
    return p0
.end method

.method public final b(Landroidx/media3/exoplayer/drm/j$a;Lz3/r;)Landroidx/media3/exoplayer/drm/f;
    .locals 1

    .line 1
    iget-object p0, p2, Lz3/r;->s:Lz3/p;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x0

    .line 6
    return-object p0

    .line 7
    :cond_0
    new-instance p0, Landroidx/media3/exoplayer/drm/o;

    .line 8
    .line 9
    new-instance p1, Landroidx/media3/exoplayer/drm/f$a;

    .line 10
    .line 11
    new-instance p2, Landroidx/media3/exoplayer/drm/z;

    .line 12
    .line 13
    invoke-direct {p2}, Ljava/lang/Exception;-><init>()V

    .line 14
    .line 15
    .line 16
    const/16 v0, 0x1771

    .line 17
    .line 18
    invoke-direct {p1, v0, p2}, Landroidx/media3/exoplayer/drm/f$a;-><init>(ILjava/lang/Throwable;)V

    .line 19
    .line 20
    .line 21
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/drm/o;-><init>(Landroidx/media3/exoplayer/drm/f$a;)V

    .line 22
    .line 23
    .line 24
    return-object p0
.end method

.method public final d(Landroid/os/Looper;LJ3/R0;)V
    .locals 0

    .line 1
    return-void
.end method
