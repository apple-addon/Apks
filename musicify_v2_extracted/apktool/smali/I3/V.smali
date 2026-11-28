.class public final synthetic LI3/V;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroidx/media3/exoplayer/d;

.field public final synthetic b:I

.field public final synthetic c:Z


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/exoplayer/d;IZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LI3/V;->a:Landroidx/media3/exoplayer/d;

    .line 5
    .line 6
    iput p2, p0, LI3/V;->b:I

    .line 7
    .line 8
    iput-boolean p3, p0, LI3/V;->c:Z

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, LI3/V;->a:Landroidx/media3/exoplayer/d;

    .line 2
    .line 3
    iget-object v1, v0, Landroidx/media3/exoplayer/d;->a:[LI3/x0;

    .line 4
    .line 5
    iget v2, p0, LI3/V;->b:I

    .line 6
    .line 7
    aget-object v1, v1, v2

    .line 8
    .line 9
    iget-object v1, v1, LI3/x0;->a:Landroidx/media3/exoplayer/j;

    .line 10
    .line 11
    invoke-interface {v1}, Landroidx/media3/exoplayer/j;->getTrackType()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    iget-object v0, v0, Landroidx/media3/exoplayer/d;->Z:LJ3/a;

    .line 16
    .line 17
    iget-boolean p0, p0, LI3/V;->c:Z

    .line 18
    .line 19
    invoke-interface {v0, v2, v1, p0}, LJ3/a;->A(IIZ)V

    .line 20
    .line 21
    .line 22
    return-void
.end method
