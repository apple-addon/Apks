.class public final synthetic LX3/B;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LX3/B;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LX3/B;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LX3/B;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, LX3/B;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, LX3/B;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, LX3/B;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast v1, Lcom/google/android/exoplayer2/video/VideoRendererEventListener$EventDispatcher;

    .line 11
    .line 12
    check-cast v0, Lcom/google/android/exoplayer2/decoder/DecoderCounters;

    .line 13
    .line 14
    invoke-static {v1, v0}, Lcom/google/android/exoplayer2/video/VideoRendererEventListener$EventDispatcher;->a(Lcom/google/android/exoplayer2/video/VideoRendererEventListener$EventDispatcher;Lcom/google/android/exoplayer2/decoder/DecoderCounters;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :pswitch_0
    check-cast v1, Landroidx/media3/exoplayer/drm/j$a;

    .line 19
    .line 20
    iget p0, v1, Landroidx/media3/exoplayer/drm/j$a;->a:I

    .line 21
    .line 22
    iget-object v1, v1, Landroidx/media3/exoplayer/drm/j$a;->b:LR3/v$b;

    .line 23
    .line 24
    check-cast v0, Landroidx/media3/exoplayer/drm/j;

    .line 25
    .line 26
    invoke-interface {v0, p0, v1}, Landroidx/media3/exoplayer/drm/j;->onDrmSessionReleased(ILR3/v$b;)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :pswitch_1
    check-cast v1, LX3/I;

    .line 31
    .line 32
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    .line 34
    .line 35
    sget p0, LC3/d0;->a:I

    .line 36
    .line 37
    check-cast v0, Ljava/lang/Exception;

    .line 38
    .line 39
    iget-object p0, v1, LX3/I;->b:Landroidx/media3/exoplayer/c$b;

    .line 40
    .line 41
    iget-object p0, p0, Landroidx/media3/exoplayer/c$b;->a:Landroidx/media3/exoplayer/c;

    .line 42
    .line 43
    iget-object p0, p0, Landroidx/media3/exoplayer/c;->s:LJ3/a;

    .line 44
    .line 45
    invoke-interface {p0, v0}, LJ3/a;->q(Ljava/lang/Exception;)V

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
