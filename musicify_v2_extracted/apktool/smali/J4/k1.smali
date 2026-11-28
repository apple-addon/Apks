.class public final synthetic LJ4/k1;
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
    iput p2, p0, LJ4/k1;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LJ4/k1;->b:Ljava/lang/Object;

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
    .locals 5

    .line 1
    iget-object v0, p0, LJ4/k1;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p0, p0, LJ4/k1;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast v0, Lcom/google/android/material/search/e;

    .line 9
    .line 10
    const/4 p0, 0x1

    .line 11
    invoke-virtual {v0, p0}, Lcom/google/android/material/search/e;->d(Z)Landroid/animation/AnimatorSet;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    new-instance v1, Lcom/google/android/material/search/a;

    .line 16
    .line 17
    invoke-direct {v1, v0}, Lcom/google/android/material/search/a;-><init>(Lcom/google/android/material/search/e;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0, v1}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, Landroid/animation/AnimatorSet;->start()V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :pswitch_0
    sget p0, Lcom/apple/android/music/player/MediaPlaybackService;->U:I

    .line 28
    .line 29
    check-cast v0, Lcom/apple/android/music/player/MediaPlaybackService;

    .line 30
    .line 31
    invoke-virtual {v0}, Landroid/app/Service;->stopSelf()V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0}, Lcom/apple/android/music/player/MediaPlaybackService;->onDestroy()V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :pswitch_1
    new-instance p0, LK4/d;

    .line 39
    .line 40
    check-cast v0, LJ4/o1;

    .line 41
    .line 42
    iget-object v1, v0, LJ4/o1;->c:LJ4/w4;

    .line 43
    .line 44
    iget-object v1, v1, LJ4/w4;->a:LJ4/w4$a;

    .line 45
    .line 46
    invoke-interface {v1}, LJ4/w4$a;->A()Landroid/content/ComponentName;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    new-instance v2, LJ4/o1$a;

    .line 51
    .line 52
    invoke-direct {v2, v0}, LJ4/o1$a;-><init>(LJ4/o1;)V

    .line 53
    .line 54
    .line 55
    iget-object v3, v0, LJ4/o1;->b:LJ4/B;

    .line 56
    .line 57
    iget-object v3, v3, LJ4/B;->c:LJ4/B$b;

    .line 58
    .line 59
    invoke-interface {v3}, LJ4/B$b;->q0()Landroid/os/Bundle;

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    iget-object v4, v0, LJ4/o1;->a:Landroid/content/Context;

    .line 64
    .line 65
    invoke-direct {p0, v4, v1, v2, v3}, LK4/d;-><init>(Landroid/content/Context;Landroid/content/ComponentName;LJ4/o1$a;Landroid/os/Bundle;)V

    .line 66
    .line 67
    .line 68
    iput-object p0, v0, LJ4/o1;->j:LK4/d;

    .line 69
    .line 70
    const-string v0, "Connecting to a MediaBrowserService."

    .line 71
    .line 72
    invoke-static {v0}, LC3/x;->b(Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    iget-object p0, p0, LK4/d;->a:LK4/d$f;

    .line 76
    .line 77
    iget-object p0, p0, LK4/d$e;->b:Landroid/media/browse/MediaBrowser;

    .line 78
    .line 79
    invoke-virtual {p0}, Landroid/media/browse/MediaBrowser;->connect()V

    .line 80
    .line 81
    .line 82
    return-void

    .line 83
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
