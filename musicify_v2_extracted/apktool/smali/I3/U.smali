.class public final synthetic LI3/U;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroidx/media3/exoplayer/d;

.field public final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/exoplayer/d;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LI3/U;->a:Landroidx/media3/exoplayer/d;

    .line 5
    .line 6
    iput p2, p0, LI3/U;->b:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, LI3/U;->a:Landroidx/media3/exoplayer/d;

    .line 2
    .line 3
    iget-object v0, v0, Landroidx/media3/exoplayer/d;->Z:LJ3/a;

    .line 4
    .line 5
    iget p0, p0, LI3/U;->b:I

    .line 6
    .line 7
    invoke-interface {v0, p0}, LJ3/a;->t(I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
