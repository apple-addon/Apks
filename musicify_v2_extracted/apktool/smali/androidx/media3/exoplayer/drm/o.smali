.class public final Landroidx/media3/exoplayer/drm/o;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/media3/exoplayer/drm/f;


# instance fields
.field public final a:Landroidx/media3/exoplayer/drm/f$a;


# direct methods
.method public constructor <init>(Landroidx/media3/exoplayer/drm/f$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/drm/o;->a:Landroidx/media3/exoplayer/drm/f$a;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a()Ljava/util/UUID;
    .locals 0

    .line 1
    sget-object p0, Lz3/k;->b:Ljava/util/UUID;

    .line 2
    .line 3
    return-object p0
.end method

.method public final b()LH3/b;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public final c(Landroidx/media3/exoplayer/drm/j$a;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final d(Landroidx/media3/exoplayer/drm/j$a;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final e(Ljava/lang/String;)Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final getError()Landroidx/media3/exoplayer/drm/f$a;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/drm/o;->a:Landroidx/media3/exoplayer/drm/f$a;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getState()I
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final playClearSamplesWithoutKeys()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method
