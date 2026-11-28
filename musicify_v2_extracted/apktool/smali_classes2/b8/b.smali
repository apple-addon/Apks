.class public final Lb8/b;
.super Landroid/os/Handler;
.source "MusicApp"


# instance fields
.field public final synthetic a:Lb8/c;


# direct methods
.method public constructor <init>(Lb8/c;Landroid/os/Looper;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lb8/b;->a:Lb8/c;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final handleMessage(Landroid/os/Message;)V
    .locals 4

    .line 1
    const-string v0, "msg"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget p1, p1, Landroid/os/Message;->what:I

    .line 7
    .line 8
    iget-object v0, p0, Lb8/b;->a:Lb8/c;

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    if-nez p1, :cond_1

    .line 14
    .line 15
    iget-object p1, v0, Lb8/c;->b:Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;

    .line 16
    .line 17
    invoke-virtual {p1}, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->getDuration()J

    .line 18
    .line 19
    .line 20
    move-result-wide v1

    .line 21
    long-to-float v1, v1

    .line 22
    iget-object v0, v0, Lb8/c;->a:Lb8/c$a;

    .line 23
    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    invoke-virtual {p1}, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->getCurrentPosition()J

    .line 27
    .line 28
    .line 29
    move-result-wide v2

    .line 30
    long-to-float v2, v2

    .line 31
    div-float/2addr v2, v1

    .line 32
    const/high16 v1, 0x42c80000    # 100.0f

    .line 33
    .line 34
    mul-float/2addr v2, v1

    .line 35
    invoke-interface {v0, v2}, Lb8/c$a;->a(F)V

    .line 36
    .line 37
    .line 38
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->isPlaying()Z

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    if-eqz p1, :cond_1

    .line 43
    .line 44
    const/4 p1, 0x0

    .line 45
    const-wide/16 v0, 0x7d0

    .line 46
    .line 47
    invoke-virtual {p0, p1, v0, v1}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 48
    .line 49
    .line 50
    :cond_1
    return-void
.end method
