.class public final synthetic LJ4/S;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LC3/w$a;
.implements LJ4/z1$a;
.implements Lpg/d;
.implements LW0/i;
.implements LVe/g;
.implements LDh/h;
.implements LDh/g;
.implements Lcom/airbnb/epoxy/e0;
.implements LDh/e;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILandroid/app/PendingIntent;)V
    .locals 0

    .line 1
    const/4 p1, 0x2

    iput p1, p0, LJ4/S;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LJ4/S;->b:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p2, p0, LJ4/S;->a:I

    iput-object p1, p0, LJ4/S;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public accept(Ljava/lang/Object;)V
    .locals 4

    .line 1
    check-cast p1, Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    sget-object v0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->t0:Ljava/lang/String;

    .line 4
    .line 5
    const-string v0, "collectionItemView"

    .line 6
    .line 7
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iget-object p0, p0, LJ4/S;->b:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;

    .line 13
    .line 14
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 15
    .line 16
    if-eqz v0, :cond_4

    .line 17
    .line 18
    invoke-interface {v0}, Lcom/apple/android/music/model/PlaybackItem;->getPersistentId()J

    .line 19
    .line 20
    .line 21
    move-result-wide v0

    .line 22
    const-wide/16 v2, 0x0

    .line 23
    .line 24
    cmp-long v0, v0, v2

    .line 25
    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 29
    .line 30
    invoke-interface {v0}, Lcom/apple/android/music/model/PlaybackItem;->getPersistentId()J

    .line 31
    .line 32
    .line 33
    move-result-wide v0

    .line 34
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getPersistentId()J

    .line 35
    .line 36
    .line 37
    move-result-wide v2

    .line 38
    cmp-long v0, v0, v2

    .line 39
    .line 40
    if-eqz v0, :cond_1

    .line 41
    .line 42
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 43
    .line 44
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    if-eqz v0, :cond_4

    .line 49
    .line 50
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 51
    .line 52
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    if-eqz v0, :cond_4

    .line 65
    .line 66
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 67
    .line 68
    if-eqz v0, :cond_2

    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_2
    const/4 v0, 0x0

    .line 72
    :goto_0
    if-eqz v0, :cond_3

    .line 73
    .line 74
    check-cast p1, Lcom/apple/android/music/model/BaseContentItem;

    .line 75
    .line 76
    invoke-virtual {v0, p1}, Lcom/apple/android/music/model/BaseContentItem;->overwriteLibraryDataFrom(Lcom/apple/android/music/model/BaseContentItem;)V

    .line 77
    .line 78
    .line 79
    :cond_3
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 80
    .line 81
    const/high16 p1, -0x40800000    # -1.0f

    .line 82
    .line 83
    invoke-interface {p0, p1}, Lcom/apple/android/music/model/CollectionItemView;->setProgress(F)V

    .line 84
    .line 85
    .line 86
    :cond_4
    return-void
.end method

.method public apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, Lcom/apple/android/music/search/f$a;

    .line 2
    .line 3
    sget v0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->w0:I

    .line 4
    .line 5
    iget-object p0, p0, LJ4/S;->b:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;

    .line 8
    .line 9
    iget-object p1, p1, Lcom/apple/android/music/search/f$a;->a:Ljava/lang/String;

    .line 10
    .line 11
    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->n0:Ljava/lang/String;

    .line 22
    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-lez v0, :cond_1

    .line 30
    .line 31
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->U:LZ6/d;

    .line 32
    .line 33
    if-eqz v0, :cond_0

    .line 34
    .line 35
    const/4 v1, 0x0

    .line 36
    iput v1, v0, LZ6/d;->j:I

    .line 37
    .line 38
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 39
    .line 40
    const/4 v1, 0x1

    .line 41
    invoke-virtual {v0, v1}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->setForceReloadData(Z)V

    .line 42
    .line 43
    .line 44
    :cond_1
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->n0:Ljava/lang/String;

    .line 45
    .line 46
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 47
    .line 48
    invoke-virtual {p0, p1}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->setSearchWordFilter(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    sget-object p0, LKh/i;->a:LKh/i;

    .line 52
    .line 53
    return-object p0
.end method

.method public c(Lpg/v;)Ljava/lang/Object;
    .locals 6

    .line 1
    new-instance v0, LNg/e;

    .line 2
    .line 3
    const-class v1, Landroid/content/Context;

    .line 4
    .line 5
    invoke-virtual {p1, v1}, Lpg/v;->a(Ljava/lang/Class;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    check-cast v1, Landroid/content/Context;

    .line 10
    .line 11
    const-class v2, Lkg/f;

    .line 12
    .line 13
    invoke-virtual {p1, v2}, Lpg/v;->a(Ljava/lang/Class;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    check-cast v2, Lkg/f;

    .line 18
    .line 19
    invoke-virtual {v2}, Lkg/f;->d()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    const-class v3, LNg/f;

    .line 24
    .line 25
    invoke-static {v3}, Lpg/u;->a(Ljava/lang/Class;)Lpg/u;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    invoke-virtual {p1, v3}, Lpg/v;->c(Lpg/u;)Ljava/util/Set;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    const-class v4, LXg/g;

    .line 34
    .line 35
    invoke-virtual {p1, v4}, Lpg/v;->f(Ljava/lang/Class;)LPg/b;

    .line 36
    .line 37
    .line 38
    move-result-object v4

    .line 39
    iget-object p0, p0, LJ4/S;->b:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast p0, Lpg/u;

    .line 42
    .line 43
    invoke-virtual {p1, p0}, Lpg/v;->e(Lpg/u;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    move-object v5, p0

    .line 48
    check-cast v5, Ljava/util/concurrent/Executor;

    .line 49
    .line 50
    invoke-direct/range {v0 .. v5}, LNg/e;-><init>(Landroid/content/Context;Ljava/lang/String;Ljava/util/Set;LPg/b;Ljava/util/concurrent/Executor;)V

    .line 51
    .line 52
    .line 53
    return-object v0
.end method

.method public f(LJ4/e1;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, LJ4/e1;->k()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    iget-object v0, p1, LJ4/e1;->r:Landroid/app/PendingIntent;

    .line 8
    .line 9
    iget-object p0, p0, LJ4/S;->b:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast p0, Landroid/app/PendingIntent;

    .line 12
    .line 13
    invoke-static {v0, p0}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    goto :goto_1

    .line 20
    :cond_0
    iput-object p0, p1, LJ4/e1;->r:Landroid/app/PendingIntent;

    .line 21
    .line 22
    invoke-virtual {p1}, LJ4/e1;->t0()LJ4/B;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    .line 28
    .line 29
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    iget-object v0, p0, LJ4/B;->e:Landroid/os/Handler;

    .line 34
    .line 35
    invoke-virtual {v0}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    if-ne p1, v0, :cond_1

    .line 40
    .line 41
    const/4 p1, 0x1

    .line 42
    goto :goto_0

    .line 43
    :cond_1
    const/4 p1, 0x0

    .line 44
    :goto_0
    invoke-static {p1}, LF3/m;->y(Z)V

    .line 45
    .line 46
    .line 47
    iget-object p0, p0, LJ4/B;->d:LJ4/B$a;

    .line 48
    .line 49
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 50
    .line 51
    .line 52
    :cond_2
    :goto_1
    return-void
.end method

.method public h(D)D
    .locals 1

    .line 1
    sget-object v0, LW0/e;->a:[F

    .line 2
    .line 3
    iget-object p0, p0, LJ4/S;->b:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p0, LW0/p;

    .line 6
    .line 7
    invoke-static {p0, p1, p2}, LW0/e;->c(LW0/p;D)D

    .line 8
    .line 9
    .line 10
    move-result-wide p0

    .line 11
    return-wide p0
.end method

.method public i(Lcom/airbnb/epoxy/w;Ljava/lang/Object;Landroid/view/View;I)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/k0;

    .line 2
    .line 3
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 4
    .line 5
    iget-object p0, p0, LJ4/S;->b:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p0, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;

    .line 8
    .line 9
    invoke-static {p0, p1, p2, p3, p4}, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->l(Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;Lcom/apple/android/music/k0;Lcom/airbnb/epoxy/l$a;Landroid/view/View;I)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public invoke(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget v0, p0, LJ4/S;->a:I

    .line 2
    .line 3
    check-cast p1, Lz3/F$c;

    .line 4
    .line 5
    packed-switch v0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, LJ4/S;->b:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast p0, LJ4/m4;

    .line 11
    .line 12
    iget v0, p0, LJ4/m4;->t:I

    .line 13
    .line 14
    iget-boolean p0, p0, LJ4/m4;->u:Z

    .line 15
    .line 16
    invoke-interface {p1, v0, p0}, Lz3/F$c;->onDeviceVolumeChanged(IZ)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :pswitch_0
    iget-object p0, p0, LJ4/S;->b:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast p0, Lz3/y;

    .line 23
    .line 24
    invoke-interface {p1, p0}, Lz3/F$c;->onPlaylistMetadataChanged(Lz3/y;)V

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

.method public onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/S;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, LM0/s;

    .line 4
    .line 5
    invoke-virtual {p0, p1}, LM0/s;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public test(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    check-cast p1, Ljava/util/List;

    .line 2
    .line 3
    iget-object p0, p0, LJ4/S;->b:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p0, Lcom/apple/android/music/common/N;

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    xor-int/lit8 v0, p0, 0x1

    .line 15
    .line 16
    if-nez p0, :cond_0

    .line 17
    .line 18
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 19
    .line 20
    .line 21
    :cond_0
    return v0
.end method
