.class public final Landroidx/media3/exoplayer/drm/x$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/drm/x;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/drm/x$a$a;
    }
.end annotation


# instance fields
.field public final a:[B

.field public final b:LR3/q;

.field public final c:Landroidx/media3/exoplayer/drm/e;


# direct methods
.method public constructor <init>(Landroidx/media3/exoplayer/drm/x$a$a;)V
    .locals 1

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    iget-object v0, p1, Landroidx/media3/exoplayer/drm/x$a$a;->a:[B

    .line 7
    iput-object v0, p0, Landroidx/media3/exoplayer/drm/x$a;->a:[B

    .line 8
    iget-object v0, p1, Landroidx/media3/exoplayer/drm/x$a$a;->b:LR3/q;

    .line 9
    iput-object v0, p0, Landroidx/media3/exoplayer/drm/x$a;->b:LR3/q;

    .line 10
    iget-object p1, p1, Landroidx/media3/exoplayer/drm/x$a$a;->c:Landroidx/media3/exoplayer/drm/e;

    .line 11
    iput-object p1, p0, Landroidx/media3/exoplayer/drm/x$a;->c:Landroidx/media3/exoplayer/drm/e;

    return-void
.end method

.method public constructor <init>([B)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Landroidx/media3/exoplayer/drm/x$a;->a:[B

    const/4 p1, 0x0

    .line 3
    iput-object p1, p0, Landroidx/media3/exoplayer/drm/x$a;->b:LR3/q;

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/drm/x$a;->c:Landroidx/media3/exoplayer/drm/e;

    return-void
.end method
