.class public final synthetic LJ4/I2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p4, p0, LJ4/I2;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LJ4/I2;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, LJ4/I2;->c:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p3, p0, LJ4/I2;->d:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget v0, p0, LJ4/I2;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LJ4/I2;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lcom/google/android/exoplayer2/source/MediaSourceEventListener$EventDispatcher;

    .line 9
    .line 10
    iget-object v1, p0, LJ4/I2;->c:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v1, Lcom/google/android/exoplayer2/source/MediaSourceEventListener;

    .line 13
    .line 14
    iget-object p0, p0, LJ4/I2;->d:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast p0, Lcom/google/android/exoplayer2/source/MediaSource$MediaPeriodId;

    .line 17
    .line 18
    invoke-static {v0, v1, p0}, Lcom/google/android/exoplayer2/source/MediaSourceEventListener$EventDispatcher;->b(Lcom/google/android/exoplayer2/source/MediaSourceEventListener$EventDispatcher;Lcom/google/android/exoplayer2/source/MediaSourceEventListener;Lcom/google/android/exoplayer2/source/MediaSource$MediaPeriodId;)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :pswitch_0
    iget-object v0, p0, LJ4/I2;->b:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v0, LJ4/G2$b;

    .line 25
    .line 26
    iget-object v1, v0, LJ4/G2$b;->b:LJ4/G2;

    .line 27
    .line 28
    iget-object v2, p0, LJ4/I2;->c:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast v2, LJ4/q2$e;

    .line 31
    .line 32
    invoke-virtual {v1, v2}, LJ4/G2;->o(LJ4/q2$e;)Z

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    if-eqz v3, :cond_0

    .line 37
    .line 38
    iget-object p0, p0, LJ4/I2;->d:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast p0, Landroid/view/KeyEvent;

    .line 41
    .line 42
    const/4 v2, 0x0

    .line 43
    invoke-virtual {v1, p0, v2, v2}, LJ4/G2;->b(Landroid/view/KeyEvent;ZZ)Z

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_0
    iget-object p0, v2, LJ4/q2$e;->a:LK4/B$b;

    .line 48
    .line 49
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 50
    .line 51
    .line 52
    iget-object v1, v1, LJ4/G2;->h:LJ4/a3;

    .line 53
    .line 54
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 55
    .line 56
    .line 57
    new-instance v2, LG8/r;

    .line 58
    .line 59
    const/4 v3, 0x4

    .line 60
    invoke-direct {v2, v1, v3}, LG8/r;-><init>(Ljava/lang/Object;I)V

    .line 61
    .line 62
    .line 63
    const/4 v3, 0x1

    .line 64
    invoke-virtual {v1, v3, v2, p0, v3}, LJ4/a3;->F(ILJ4/a3$g;LK4/B$b;Z)V

    .line 65
    .line 66
    .line 67
    :goto_0
    const/4 p0, 0x0

    .line 68
    iput-object p0, v0, LJ4/G2$b;->a:LJ4/I2;

    .line 69
    .line 70
    return-void

    .line 71
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
