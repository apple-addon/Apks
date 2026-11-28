.class public final synthetic LA3/b;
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
    iput p2, p0, LA3/b;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LA3/b;->b:Ljava/lang/Object;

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
    .locals 2

    .line 1
    iget-object v0, p0, LA3/b;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p0, p0, LA3/b;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    sget p0, Le/i;->V:I

    .line 9
    .line 10
    check-cast v0, Le/i;

    .line 11
    .line 12
    invoke-virtual {v0}, Landroid/app/Activity;->invalidateOptionsMenu()V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :pswitch_0
    check-cast v0, Lcom/google/android/material/timepicker/a;

    .line 17
    .line 18
    invoke-virtual {v0}, Lcom/google/android/material/timepicker/a;->q()V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :pswitch_1
    check-cast v0, Lcom/google/android/exoplayer2/audio/AudioRendererEventListener$EventDispatcher;

    .line 23
    .line 24
    invoke-static {v0}, Lcom/google/android/exoplayer2/audio/AudioRendererEventListener$EventDispatcher;->c(Lcom/google/android/exoplayer2/audio/AudioRendererEventListener$EventDispatcher;)V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :pswitch_2
    sget p0, Lcom/apple/android/music/search2/RecentlySearchedFragment;->m0:I

    .line 29
    .line 30
    check-cast v0, Lcom/apple/android/music/search2/RecentlySearchedFragment;

    .line 31
    .line 32
    sget-object p0, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 33
    .line 34
    const/4 p0, 0x0

    .line 35
    invoke-static {v0, p0}, Lcom/apple/android/music/metrics/c;->i(Ljava/lang/Object;Ljava/util/Map;)V

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :pswitch_3
    check-cast v0, LX3/e$a;

    .line 40
    .line 41
    iget-object p0, v0, LX3/e$a;->b:LX3/e;

    .line 42
    .line 43
    iget-object p0, p0, LX3/e;->h:LX3/J$a;

    .line 44
    .line 45
    invoke-interface {p0}, LX3/J$a;->d()V

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :pswitch_4
    check-cast v0, LQg/f;

    .line 50
    .line 51
    invoke-virtual {v0}, LQg/f;->a()V

    .line 52
    .line 53
    .line 54
    return-void

    .line 55
    :pswitch_5
    check-cast v0, LJ4/a3;

    .line 56
    .line 57
    invoke-virtual {v0}, LJ4/a3;->M()V

    .line 58
    .line 59
    .line 60
    return-void

    .line 61
    :pswitch_6
    check-cast v0, LA3/c$a;

    .line 62
    .line 63
    iget-object p0, v0, LA3/c$a;->c:LA3/c;

    .line 64
    .line 65
    iget-boolean p0, p0, LA3/c;->d:Z

    .line 66
    .line 67
    if-eqz p0, :cond_0

    .line 68
    .line 69
    iget-object p0, v0, LA3/c$a;->a:LA3/c$b;

    .line 70
    .line 71
    check-cast p0, Landroidx/media3/exoplayer/c$b;

    .line 72
    .line 73
    iget-object p0, p0, Landroidx/media3/exoplayer/c$b;->a:Landroidx/media3/exoplayer/c;

    .line 74
    .line 75
    const/4 v0, 0x0

    .line 76
    const/4 v1, 0x3

    .line 77
    invoke-virtual {p0, v0, v1}, Landroidx/media3/exoplayer/c;->J0(ZI)V

    .line 78
    .line 79
    .line 80
    :cond_0
    return-void

    .line 81
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
