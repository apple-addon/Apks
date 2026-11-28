.class public final synthetic LX3/D;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LX3/I;

.field public final synthetic b:I

.field public final synthetic c:J


# direct methods
.method public synthetic constructor <init>(IJLX3/I;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p4, p0, LX3/D;->a:LX3/I;

    .line 5
    .line 6
    iput p1, p0, LX3/D;->b:I

    .line 7
    .line 8
    iput-wide p2, p0, LX3/D;->c:J

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, LX3/D;->a:LX3/I;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    sget v1, LC3/d0;->a:I

    .line 7
    .line 8
    iget-object v0, v0, LX3/I;->b:Landroidx/media3/exoplayer/c$b;

    .line 9
    .line 10
    iget-object v0, v0, Landroidx/media3/exoplayer/c$b;->a:Landroidx/media3/exoplayer/c;

    .line 11
    .line 12
    iget-object v0, v0, Landroidx/media3/exoplayer/c;->s:LJ3/a;

    .line 13
    .line 14
    iget v1, p0, LX3/D;->b:I

    .line 15
    .line 16
    iget-wide v2, p0, LX3/D;->c:J

    .line 17
    .line 18
    invoke-interface {v0, v1, v2, v3}, LJ3/a;->onDroppedFrames(IJ)V

    .line 19
    .line 20
    .line 21
    return-void
.end method
