.class public final synthetic LE1/V;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/util/concurrent/Executor;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LE1/V;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LE1/V;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final execute(Ljava/lang/Runnable;)V
    .locals 1

    .line 1
    iget v0, p0, LE1/V;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LE1/V;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p0, LJ4/D;

    .line 9
    .line 10
    iget-object p0, p0, LJ4/D;->h:Landroid/os/Handler;

    .line 11
    .line 12
    invoke-static {p0, p1}, LC3/d0;->S(Landroid/os/Handler;Ljava/lang/Runnable;)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :pswitch_0
    new-instance v0, LE1/W;

    .line 17
    .line 18
    invoke-direct {v0, p1}, LE1/W;-><init>(Ljava/lang/Runnable;)V

    .line 19
    .line 20
    .line 21
    iget-object p0, p0, LE1/V;->b:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast p0, Landroid/view/Choreographer;

    .line 24
    .line 25
    invoke-virtual {p0, v0}, Landroid/view/Choreographer;->postFrameCallback(Landroid/view/Choreographer$FrameCallback;)V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
