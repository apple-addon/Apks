.class public final synthetic Landroidx/fragment/app/q;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lw2/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Landroidx/fragment/app/q;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Landroidx/fragment/app/q;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget v0, p0, Landroidx/fragment/app/q;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Landroidx/fragment/app/q;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p0, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 9
    .line 10
    check-cast p1, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 11
    .line 12
    invoke-static {p0, p1}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->f(Ljava/util/concurrent/atomic/AtomicInteger;Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :pswitch_0
    check-cast p1, Landroid/content/res/Configuration;

    .line 17
    .line 18
    iget-object p0, p0, Landroidx/fragment/app/q;->b:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast p0, Landroidx/fragment/app/t;

    .line 21
    .line 22
    iget-object p0, p0, Landroidx/fragment/app/t;->W:Landroidx/fragment/app/w;

    .line 23
    .line 24
    invoke-virtual {p0}, Landroidx/fragment/app/w;->a()V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    nop

    .line 29
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
