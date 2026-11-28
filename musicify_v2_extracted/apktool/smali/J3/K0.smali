.class public final synthetic LJ3/K0;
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
    iput p2, p0, LJ3/K0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LJ3/K0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LJ3/K0;->c:Ljava/lang/Object;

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
    iget v0, p0, LJ3/K0;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LJ3/K0;->c:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;

    .line 9
    .line 10
    iget-object v0, v0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->r0:Lq8/oa;

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    iget-object p0, p0, LJ3/K0;->b:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast p0, Lcom/apple/android/music/player/fragment/C;

    .line 17
    .line 18
    iget-object v0, v0, Lq8/oa;->c0:Landroidx/recyclerview/widget/RecyclerView;

    .line 19
    .line 20
    const/4 v1, 0x0

    .line 21
    invoke-virtual {p0, v0, v1, v1}, Lcom/apple/android/music/player/fragment/C;->c(Landroidx/recyclerview/widget/RecyclerView;II)V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :cond_0
    const-string p0, "queueSheetBinding"

    .line 26
    .line 27
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    const/4 p0, 0x0

    .line 31
    throw p0

    .line 32
    :pswitch_0
    iget-object v0, p0, LJ3/K0;->c:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast v0, Landroid/media/metrics/TrackChangeEvent;

    .line 35
    .line 36
    iget-object p0, p0, LJ3/K0;->b:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast p0, LJ3/O0;

    .line 39
    .line 40
    iget-object p0, p0, LJ3/O0;->d:Landroid/media/metrics/PlaybackSession;

    .line 41
    .line 42
    invoke-static {p0, v0}, LJ3/D0;->b(Landroid/media/metrics/PlaybackSession;Landroid/media/metrics/TrackChangeEvent;)V

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    nop

    .line 47
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
