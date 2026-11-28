.class public final synthetic LI3/W;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LM0/e;
.implements Lcom/airbnb/epoxy/b0;
.implements LDh/e;
.implements LC3/o;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LI3/W;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LI3/W;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(F)F
    .locals 0

    .line 1
    iget-object p0, p0, LI3/W;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, LU1/G;

    .line 4
    .line 5
    iget-object p0, p0, LU1/G;->k:LO1/c;

    .line 6
    .line 7
    invoke-interface {p0}, LO1/c;->getDensity()F

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    mul-float/2addr p0, p1

    .line 12
    return p0
.end method

.method public accept(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget v0, p0, LI3/W;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lw4/c;

    .line 7
    .line 8
    iget-object p0, p0, LI3/W;->b:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast p0, LUf/E$a;

    .line 11
    .line 12
    invoke-virtual {p0, p1}, LUf/C$a;->c(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :pswitch_0
    check-cast p1, Lcom/apple/android/medialibrary/results/l;

    .line 17
    .line 18
    iget-object p0, p0, LI3/W;->b:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast p0, Lcom/apple/android/music/settings/fragment/e;

    .line 21
    .line 22
    iget-object v0, p0, Lcom/apple/android/music/settings/fragment/e;->g:LKa/c;

    .line 23
    .line 24
    const/16 v1, 0x1b

    .line 25
    .line 26
    invoke-virtual {v0, p1, v1}, LKa/c;->t(Lcom/apple/android/medialibrary/results/l;I)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0}, Lcom/apple/android/music/settings/fragment/e;->u1()V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :pswitch_1
    iget-object p0, p0, LI3/W;->b:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;

    .line 36
    .line 37
    check-cast p1, Lcom/apple/android/medialibrary/results/l;

    .line 38
    .line 39
    invoke-static {p0, p1}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->f(Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;Lcom/apple/android/medialibrary/results/l;)V

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :pswitch_data_0
    .packed-switch 0x4
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public dispose()V
    .locals 2

    .line 1
    iget-object p0, p0, LI3/W;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, LU5/i;

    .line 4
    .line 5
    sget-object v0, LM0/n;->c:Ljava/lang/Object;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    sget-object v1, LM0/n;->i:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v1, Ljava/lang/Iterable;

    .line 11
    .line 12
    check-cast v1, Ljava/util/List;

    .line 13
    .line 14
    invoke-static {v1, p0}, Lbi/v;->q0(Ljava/util/List;Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    sput-object p0, LM0/n;->i:Ljava/lang/Object;

    .line 19
    .line 20
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    .line 22
    monitor-exit v0

    .line 23
    invoke-static {}, LM0/n;->a()V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :catchall_0
    move-exception p0

    .line 28
    monitor-exit v0

    .line 29
    throw p0
.end method

.method public onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/k1;

    .line 2
    .line 3
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 4
    .line 5
    iget-object p0, p0, LI3/W;->b:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p0, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;

    .line 8
    .line 9
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->m(Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;Lcom/apple/android/music/k1;Lcom/airbnb/epoxy/l$a;I)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
