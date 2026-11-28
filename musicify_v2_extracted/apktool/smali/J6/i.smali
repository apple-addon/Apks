.class public final synthetic LJ6/i;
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
    iput p4, p0, LJ6/i;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LJ6/i;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, LJ6/i;->c:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p3, p0, LJ6/i;->d:Ljava/lang/Object;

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
    .locals 3

    .line 1
    iget v0, p0, LJ6/i;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LJ6/i;->c:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;

    .line 9
    .line 10
    iget-object v1, p0, LJ6/i;->d:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v1, Ljava/lang/Runnable;

    .line 13
    .line 14
    iget-object p0, p0, LJ6/i;->b:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast p0, Ljava/lang/String;

    .line 17
    .line 18
    invoke-static {p0, v0, v1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;->b(Ljava/lang/String;Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;Ljava/lang/Runnable;)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :pswitch_0
    iget-object v0, p0, LJ6/i;->b:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v0, LJ6/q;

    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    .line 28
    .line 29
    new-instance v1, LJ6/o;

    .line 30
    .line 31
    iget-object v2, p0, LJ6/i;->c:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast v2, Lcom/apple/android/medialibrary/results/l;

    .line 34
    .line 35
    iget-object p0, p0, LJ6/i;->d:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast p0, Lcom/apple/android/music/model/CollectionItemView;

    .line 38
    .line 39
    invoke-direct {v1, v0, v2, p0}, LJ6/o;-><init>(LJ6/q;Lcom/apple/android/medialibrary/results/l;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 40
    .line 41
    .line 42
    iget-object p0, v0, LJ6/q;->i:Ljava/util/concurrent/ExecutorService;

    .line 43
    .line 44
    invoke-interface {p0, v1}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    nop

    .line 49
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
