.class public final synthetic LX3/H;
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
    iput p2, p0, LX3/H;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LX3/H;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LX3/H;->c:Ljava/lang/Object;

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
    .locals 4

    .line 1
    iget v0, p0, LX3/H;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LX3/H;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, LY3/j;

    .line 9
    .line 10
    iget-object v1, v0, LY3/j;->g:Landroid/graphics/SurfaceTexture;

    .line 11
    .line 12
    iget-object v2, v0, LY3/j;->h:Landroid/view/Surface;

    .line 13
    .line 14
    new-instance v3, Landroid/view/Surface;

    .line 15
    .line 16
    iget-object p0, p0, LX3/H;->c:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast p0, Landroid/graphics/SurfaceTexture;

    .line 19
    .line 20
    invoke-direct {v3, p0}, Landroid/view/Surface;-><init>(Landroid/graphics/SurfaceTexture;)V

    .line 21
    .line 22
    .line 23
    iput-object p0, v0, LY3/j;->g:Landroid/graphics/SurfaceTexture;

    .line 24
    .line 25
    iput-object v3, v0, LY3/j;->h:Landroid/view/Surface;

    .line 26
    .line 27
    iget-object p0, v0, LY3/j;->a:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 28
    .line 29
    invoke-virtual {p0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_0

    .line 38
    .line 39
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    check-cast v0, LY3/j$b;

    .line 44
    .line 45
    invoke-interface {v0, v3}, LY3/j$b;->a(Landroid/view/Surface;)V

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_0
    if-eqz v1, :cond_1

    .line 50
    .line 51
    invoke-virtual {v1}, Landroid/graphics/SurfaceTexture;->release()V

    .line 52
    .line 53
    .line 54
    :cond_1
    if-eqz v2, :cond_2

    .line 55
    .line 56
    invoke-virtual {v2}, Landroid/view/Surface;->release()V

    .line 57
    .line 58
    .line 59
    :cond_2
    return-void

    .line 60
    :pswitch_0
    iget-object v0, p0, LX3/H;->b:Ljava/lang/Object;

    .line 61
    .line 62
    check-cast v0, LX3/I;

    .line 63
    .line 64
    iget-object p0, p0, LX3/H;->c:Ljava/lang/Object;

    .line 65
    .line 66
    check-cast p0, LI3/e;

    .line 67
    .line 68
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 69
    .line 70
    .line 71
    monitor-enter p0

    .line 72
    monitor-exit p0

    .line 73
    iget-object v0, v0, LX3/I;->b:Landroidx/media3/exoplayer/c$b;

    .line 74
    .line 75
    sget v1, LC3/d0;->a:I

    .line 76
    .line 77
    iget-object v0, v0, Landroidx/media3/exoplayer/c$b;->a:Landroidx/media3/exoplayer/c;

    .line 78
    .line 79
    iget-object v0, v0, Landroidx/media3/exoplayer/c;->s:LJ3/a;

    .line 80
    .line 81
    invoke-interface {v0, p0}, LJ3/a;->a(LI3/e;)V

    .line 82
    .line 83
    .line 84
    return-void

    .line 85
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
