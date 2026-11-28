.class public final synthetic LK3/L;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LK3/L;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LK3/L;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget v0, p0, LK3/L;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LK3/L;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p0, Lcom/apple/android/music/player/MediaPlaybackService;

    .line 9
    .line 10
    iget-object v0, p0, Lcom/apple/android/music/player/MediaPlaybackService;->y:LJ4/A1$b;

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {v0}, LJ4/q2;->c()Lz3/F;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    invoke-interface {v0}, Lz3/F;->pause()V

    .line 21
    .line 22
    .line 23
    :cond_0
    invoke-virtual {p0}, Landroid/app/Service;->stopSelf()V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :pswitch_0
    iget-object p0, p0, LK3/L;->b:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast p0, LY3/j;

    .line 30
    .line 31
    iget-object v0, p0, LY3/j;->h:Landroid/view/Surface;

    .line 32
    .line 33
    if-eqz v0, :cond_1

    .line 34
    .line 35
    iget-object v1, p0, LY3/j;->a:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 36
    .line 37
    invoke-virtual {v1}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    if-eqz v2, :cond_1

    .line 46
    .line 47
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    check-cast v2, LY3/j$b;

    .line 52
    .line 53
    invoke-interface {v2}, LY3/j$b;->c()V

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_1
    iget-object v1, p0, LY3/j;->g:Landroid/graphics/SurfaceTexture;

    .line 58
    .line 59
    if-eqz v1, :cond_2

    .line 60
    .line 61
    invoke-virtual {v1}, Landroid/graphics/SurfaceTexture;->release()V

    .line 62
    .line 63
    .line 64
    :cond_2
    if-eqz v0, :cond_3

    .line 65
    .line 66
    invoke-virtual {v0}, Landroid/view/Surface;->release()V

    .line 67
    .line 68
    .line 69
    :cond_3
    const/4 v0, 0x0

    .line 70
    iput-object v0, p0, LY3/j;->g:Landroid/graphics/SurfaceTexture;

    .line 71
    .line 72
    iput-object v0, p0, LY3/j;->h:Landroid/view/Surface;

    .line 73
    .line 74
    return-void

    .line 75
    :pswitch_1
    iget-object p0, p0, LK3/L;->b:Ljava/lang/Object;

    .line 76
    .line 77
    check-cast p0, LK3/M;

    .line 78
    .line 79
    iget-wide v0, p0, LK3/M;->a0:J

    .line 80
    .line 81
    const-wide/32 v2, 0x493e0

    .line 82
    .line 83
    .line 84
    cmp-long v0, v0, v2

    .line 85
    .line 86
    if-ltz v0, :cond_4

    .line 87
    .line 88
    iget-object v0, p0, LK3/M;->n:LK3/Q$a;

    .line 89
    .line 90
    iget-object v0, v0, LK3/Q$a;->a:LK3/Q;

    .line 91
    .line 92
    const/4 v1, 0x1

    .line 93
    iput-boolean v1, v0, LK3/Q;->v1:Z

    .line 94
    .line 95
    const-wide/16 v0, 0x0

    .line 96
    .line 97
    iput-wide v0, p0, LK3/M;->a0:J

    .line 98
    .line 99
    :cond_4
    return-void

    .line 100
    nop

    .line 101
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
