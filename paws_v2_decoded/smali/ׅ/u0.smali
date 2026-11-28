.class public final Lׅ/u0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/content/ServiceConnection;


# instance fields
.field public final synthetic B:Ljava/lang/Object;

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/u0;->В:I

    .line 2
    .line 3
    iput-object p2, p0, Lׅ/u0;->B:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method private final В(Landroid/content/ComponentName;)V
    .locals 0

    .line 1
    return-void
.end method


# virtual methods
.method public final onServiceConnected(Landroid/content/ComponentName;Landroid/os/IBinder;)V
    .locals 2

    .line 1
    iget p1, p0, Lׅ/u0;->В:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lׅ/u0;->B:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p1, Lׅ/c41;

    .line 9
    .line 10
    iget v0, p1, Lׅ/c41;->В:I

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    if-ne v0, v1, :cond_0

    .line 14
    .line 15
    const-string v0, "null cannot be cast to non-null type com.maxmpz.audioplayer.player.PSLocalBinder"

    .line 16
    .line 17
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    check-cast p2, Lׅ/g01;

    .line 21
    .line 22
    iget-object p2, p2, Lׅ/g01;->A:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 23
    .line 24
    if-eqz p2, :cond_0

    .line 25
    .line 26
    iput-object p2, p1, Lׅ/c41;->B:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 27
    .line 28
    iget p2, p1, Lׅ/c41;->В:I

    .line 29
    .line 30
    if-ne p2, v1, :cond_0

    .line 31
    .line 32
    const/4 p2, 0x2

    .line 33
    iput p2, p1, Lׅ/c41;->В:I

    .line 34
    .line 35
    invoke-virtual {p1}, Lׅ/c41;->А()V

    .line 36
    .line 37
    .line 38
    :cond_0
    return-void

    .line 39
    :pswitch_0
    iget-object p1, p0, Lׅ/u0;->B:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast p1, Lׅ/wz0;

    .line 42
    .line 43
    const/4 p2, 0x1

    .line 44
    invoke-virtual {p1, p2}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    :pswitch_1
    iget-object p1, p0, Lׅ/u0;->B:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast p1, Lׅ/v0;

    .line 51
    .line 52
    iget-object p1, p1, Lׅ/v0;->x:Landroid/os/Handler;

    .line 53
    .line 54
    if-eqz p1, :cond_1

    .line 55
    .line 56
    new-instance p2, Lׅ/Н;

    .line 57
    .line 58
    const/4 v0, 0x3

    .line 59
    invoke-direct {p2, v0, p0}, Lׅ/Н;-><init>(ILjava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p1, p2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 63
    .line 64
    .line 65
    :cond_1
    return-void

    .line 66
    nop

    .line 67
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final onServiceDisconnected(Landroid/content/ComponentName;)V
    .locals 1

    .line 1
    iget p1, p0, Lׅ/u0;->В:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lׅ/u0;->B:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p1, Lׅ/c41;

    .line 9
    .line 10
    invoke-virtual {p1}, Lׅ/c41;->B()V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :pswitch_0
    iget-object p1, p0, Lׅ/u0;->B:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast p1, Lׅ/wz0;

    .line 17
    .line 18
    const/4 v0, -0x1

    .line 19
    iput v0, p1, Lׅ/wz0;->А:I

    .line 20
    .line 21
    :pswitch_1
    return-void

    .line 22
    nop

    .line 23
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
