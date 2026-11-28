.class public final synthetic LJ4/L;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LC3/w$a;
.implements LPd/b$a;
.implements LDh/f;
.implements Lh/b;
.implements Lcom/apple/android/music/player/PlayerTransitionImageView$b;
.implements LDh/e;
.implements Lcom/google/android/exoplayer2/scheduler/RequirementsWatcher$Listener;


# instance fields
.field public final synthetic a:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LJ4/L;->a:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lv6/a;

    .line 2
    .line 3
    check-cast p2, Lv6/a;

    .line 4
    .line 5
    check-cast p3, Lv6/a;

    .line 6
    .line 7
    check-cast p4, Lv6/a;

    .line 8
    .line 9
    iget-object p0, p0, LJ4/L;->a:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast p0, LO7/g;

    .line 12
    .line 13
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    iget-object p0, p1, Lv6/a;->a:Ljava/util/HashMap;

    .line 17
    .line 18
    invoke-virtual {p0}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-interface {p0}, Ljava/util/Set;->size()I

    .line 23
    .line 24
    .line 25
    iget-object p0, p1, Lv6/a;->a:Ljava/util/HashMap;

    .line 26
    .line 27
    invoke-virtual {p0}, Ljava/util/HashMap;->size()I

    .line 28
    .line 29
    .line 30
    iget-object p0, p2, Lv6/a;->a:Ljava/util/HashMap;

    .line 31
    .line 32
    invoke-virtual {p0}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    invoke-interface {p0}, Ljava/util/Set;->size()I

    .line 37
    .line 38
    .line 39
    iget-object p0, p2, Lv6/a;->a:Ljava/util/HashMap;

    .line 40
    .line 41
    invoke-virtual {p0}, Ljava/util/HashMap;->size()I

    .line 42
    .line 43
    .line 44
    iget-object p0, p3, Lv6/a;->a:Ljava/util/HashMap;

    .line 45
    .line 46
    invoke-virtual {p0}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    invoke-interface {p0}, Ljava/util/Set;->size()I

    .line 51
    .line 52
    .line 53
    iget-object p0, p3, Lv6/a;->a:Ljava/util/HashMap;

    .line 54
    .line 55
    invoke-virtual {p0}, Ljava/util/HashMap;->size()I

    .line 56
    .line 57
    .line 58
    iget-object p0, p4, Lv6/a;->a:Ljava/util/HashMap;

    .line 59
    .line 60
    invoke-virtual {p0}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    invoke-interface {p0}, Ljava/util/Set;->size()I

    .line 65
    .line 66
    .line 67
    iget-object p0, p4, Lv6/a;->a:Ljava/util/HashMap;

    .line 68
    .line 69
    invoke-virtual {p0}, Ljava/util/HashMap;->size()I

    .line 70
    .line 71
    .line 72
    new-instance p0, Ljava/util/LinkedList;

    .line 73
    .line 74
    invoke-direct {p0}, Ljava/util/LinkedList;-><init>()V

    .line 75
    .line 76
    .line 77
    invoke-static {p1}, LO7/g;->a(Lv6/a;)Ljava/util/LinkedList;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    invoke-virtual {p0, p1}, Ljava/util/LinkedList;->addAll(Ljava/util/Collection;)Z

    .line 82
    .line 83
    .line 84
    invoke-static {p2}, LO7/g;->a(Lv6/a;)Ljava/util/LinkedList;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    invoke-virtual {p0, p1}, Ljava/util/LinkedList;->addAll(Ljava/util/Collection;)Z

    .line 89
    .line 90
    .line 91
    invoke-static {p3}, LO7/g;->a(Lv6/a;)Ljava/util/LinkedList;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    invoke-virtual {p0, p1}, Ljava/util/LinkedList;->addAll(Ljava/util/Collection;)Z

    .line 96
    .line 97
    .line 98
    invoke-static {p4}, LO7/g;->a(Lv6/a;)Ljava/util/LinkedList;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    invoke-virtual {p0, p1}, Ljava/util/LinkedList;->addAll(Ljava/util/Collection;)Z

    .line 103
    .line 104
    .line 105
    return-object p0
.end method

.method public accept(Ljava/lang/Object;)V
    .locals 2

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    :cond_0
    const/4 v0, 0x1

    .line 9
    const/4 v1, 0x0

    .line 10
    iget-object p0, p0, LJ4/L;->a:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast p0, Lcom/apple/android/music/settings/fragment/NotificationsSettingsFragment;

    .line 13
    .line 14
    invoke-virtual {p0, v0, v1, v1, v1}, Lcom/apple/android/music/settings/fragment/NotificationsSettingsFragment;->f1(ZLcom/apple/android/music/model/PushNotificationSetting;Lcom/apple/android/music/model/PushNotificationSetting;Lcom/apple/android/music/model/PushNotificationSetting;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/fragment/a;->onResponseError(Ljava/lang/Throwable;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public c(Ljava/lang/Object;)V
    .locals 2

    .line 1
    check-cast p1, Lh/a;

    .line 2
    .line 3
    const-string v0, "result"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget v0, p1, Lh/a;->a:I

    .line 9
    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    goto :goto_1

    .line 13
    :cond_0
    const/4 v1, -0x1

    .line 14
    if-ne v0, v1, :cond_2

    .line 15
    .line 16
    iget-object p1, p1, Lh/a;->b:Landroid/content/Intent;

    .line 17
    .line 18
    if-eqz p1, :cond_1

    .line 19
    .line 20
    const-string v0, "auth_params"

    .line 21
    .line 22
    invoke-virtual {p1, v0}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    const/4 p1, 0x0

    .line 28
    :goto_0
    iget-object p0, p0, LJ4/L;->a:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast p0, Lcom/apple/android/music/mli/MLIFragment;

    .line 31
    .line 32
    invoke-virtual {p0}, Lcom/apple/android/music/mli/MLIFragment;->d1()Lcom/apple/android/music/mli/MLIViewModel;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    invoke-virtual {p0, p1}, Lcom/apple/android/music/mli/MLIViewModel;->setServiceAuthParams(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    :cond_2
    :goto_1
    return-void
.end method

.method public d()Ljava/lang/Object;
    .locals 4

    .line 1
    iget-object p0, p0, LJ4/L;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, LNd/o;

    .line 4
    .line 5
    iget-object v0, p0, LNd/o;->b:LOd/d;

    .line 6
    .line 7
    invoke-interface {v0}, LOd/d;->I()Ljava/lang/Iterable;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    check-cast v1, LHd/u;

    .line 26
    .line 27
    iget-object v2, p0, LNd/o;->c:LNd/q;

    .line 28
    .line 29
    const/4 v3, 0x1

    .line 30
    invoke-interface {v2, v1, v3}, LNd/q;->b(LHd/u;I)V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const/4 p0, 0x0

    .line 35
    return-object p0
.end method

.method public f(Landroid/graphics/Bitmap;)V
    .locals 2

    .line 1
    sget-object v0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->t0:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz p1, :cond_2

    .line 4
    .line 5
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_2

    .line 10
    .line 11
    iget-object p0, p0, LJ4/L;->a:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;

    .line 14
    .line 15
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 16
    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getArtworkBGColor()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-static {v0}, Lcom/apple/android/music/utils/F;->o(Ljava/lang/String;)I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    const/4 v1, -0x1

    .line 28
    if-ne v0, v1, :cond_1

    .line 29
    .line 30
    const/4 v0, 0x0

    .line 31
    invoke-virtual {p1, v0, v0}, Landroid/graphics/Bitmap;->getPixel(II)I

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 36
    .line 37
    if-eqz v0, :cond_0

    .line 38
    .line 39
    new-instance v1, Lcom/apple/android/music/player/fragment/u0;

    .line 40
    .line 41
    invoke-direct {v1, p0, p1}, Lcom/apple/android/music/player/fragment/u0;-><init>(Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;I)V

    .line 42
    .line 43
    .line 44
    iget-object p1, v0, Lq8/la;->g0:Lcom/google/android/material/card/MaterialCardView;

    .line 45
    .line 46
    invoke-virtual {p1, v1}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_0
    const-string p0, "songViewBinding"

    .line 51
    .line 52
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    const/4 p0, 0x0

    .line 56
    throw p0

    .line 57
    :cond_1
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/m;->g1()V

    .line 58
    .line 59
    .line 60
    :cond_2
    return-void
.end method

.method public invoke(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lz3/F$c;

    .line 2
    .line 3
    iget-object p0, p0, LJ4/L;->a:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p0, LJ4/e1;

    .line 6
    .line 7
    iget-object p0, p0, LJ4/e1;->z:Lz3/F$a;

    .line 8
    .line 9
    invoke-interface {p1, p0}, Lz3/F$c;->onAvailableCommandsChanged(Lz3/F$a;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public onRequirementsStateChanged(Lcom/google/android/exoplayer2/scheduler/RequirementsWatcher;I)V
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/L;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, Lcom/google/android/exoplayer2/offline/DownloadManager;

    .line 4
    .line 5
    invoke-static {p0, p1, p2}, Lcom/google/android/exoplayer2/offline/DownloadManager;->b(Lcom/google/android/exoplayer2/offline/DownloadManager;Lcom/google/android/exoplayer2/scheduler/RequirementsWatcher;I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
