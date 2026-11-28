.class public interface abstract Landroidx/media3/exoplayer/drm/k;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/drm/k$b;
    }
.end annotation


# static fields
.field public static final a:Landroidx/media3/exoplayer/drm/k$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Landroidx/media3/exoplayer/drm/k$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Landroidx/media3/exoplayer/drm/k;->a:Landroidx/media3/exoplayer/drm/k$a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public abstract a(Lz3/r;)I
.end method

.method public abstract b(Landroidx/media3/exoplayer/drm/j$a;Lz3/r;)Landroidx/media3/exoplayer/drm/f;
.end method

.method public c(Landroidx/media3/exoplayer/drm/j$a;Lz3/r;)Landroidx/media3/exoplayer/drm/k$b;
    .locals 0

    .line 1
    sget-object p0, Landroidx/media3/exoplayer/drm/k$b;->r:LJ3/G;

    .line 2
    .line 3
    return-object p0
.end method

.method public abstract d(Landroid/os/Looper;LJ3/R0;)V
.end method

.method public prepare()V
    .locals 0

    .line 1
    return-void
.end method

.method public release()V
    .locals 0

    .line 1
    return-void
.end method
