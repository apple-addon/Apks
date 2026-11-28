.class public final synthetic Landroidx/media3/exoplayer/drm/h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroidx/media3/exoplayer/drm/j$a;

.field public final synthetic b:Landroidx/media3/exoplayer/drm/j;

.field public final synthetic c:Landroidx/media3/exoplayer/drm/v;


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/exoplayer/drm/j$a;Landroidx/media3/exoplayer/drm/j;Landroidx/media3/exoplayer/drm/v;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/drm/h;->a:Landroidx/media3/exoplayer/drm/j$a;

    .line 5
    .line 6
    iput-object p2, p0, Landroidx/media3/exoplayer/drm/h;->b:Landroidx/media3/exoplayer/drm/j;

    .line 7
    .line 8
    iput-object p3, p0, Landroidx/media3/exoplayer/drm/h;->c:Landroidx/media3/exoplayer/drm/v;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/drm/h;->a:Landroidx/media3/exoplayer/drm/j$a;

    .line 2
    .line 3
    iget v1, v0, Landroidx/media3/exoplayer/drm/j$a;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Landroidx/media3/exoplayer/drm/h;->b:Landroidx/media3/exoplayer/drm/j;

    .line 6
    .line 7
    iget-object v0, v0, Landroidx/media3/exoplayer/drm/j$a;->b:LR3/v$b;

    .line 8
    .line 9
    invoke-interface {v2, v1, v0}, Landroidx/media3/exoplayer/drm/j;->onDrmKeysLoaded(ILR3/v$b;)V

    .line 10
    .line 11
    .line 12
    iget-object p0, p0, Landroidx/media3/exoplayer/drm/h;->c:Landroidx/media3/exoplayer/drm/v;

    .line 13
    .line 14
    invoke-interface {v2, v1, v0, p0}, Landroidx/media3/exoplayer/drm/j;->onDrmKeysLoaded(ILR3/v$b;Landroidx/media3/exoplayer/drm/v;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method
