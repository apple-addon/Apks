.class public final Landroidx/media3/exoplayer/drm/b$d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/media3/exoplayer/drm/k$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/drm/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "d"
.end annotation


# instance fields
.field public final a:Landroidx/media3/exoplayer/drm/j$a;

.field public b:Landroidx/media3/exoplayer/drm/f;

.field public c:Z

.field public final synthetic d:Landroidx/media3/exoplayer/drm/b;


# direct methods
.method public constructor <init>(Landroidx/media3/exoplayer/drm/b;Landroidx/media3/exoplayer/drm/j$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/drm/b$d;->d:Landroidx/media3/exoplayer/drm/b;

    .line 5
    .line 6
    iput-object p2, p0, Landroidx/media3/exoplayer/drm/b$d;->a:Landroidx/media3/exoplayer/drm/j$a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final release()V
    .locals 3

    .line 1
    const-string v0, "release()"

    .line 2
    .line 3
    invoke-static {v0}, LC3/x;->b(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Landroidx/media3/exoplayer/drm/b$d;->d:Landroidx/media3/exoplayer/drm/b;

    .line 7
    .line 8
    iget-object v0, v0, Landroidx/media3/exoplayer/drm/b;->u:Landroid/os/Handler;

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    new-instance v1, LR3/D;

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v1, p0, v2}, LR3/D;-><init>(Ljava/lang/Object;I)V

    .line 17
    .line 18
    .line 19
    invoke-static {v0, v1}, LC3/d0;->S(Landroid/os/Handler;Ljava/lang/Runnable;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method
