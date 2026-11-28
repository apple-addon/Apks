.class public final synthetic LJ4/N0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LC3/w$a;
.implements LZf/g;
.implements LJ4/i4$f;
.implements LW0/i;
.implements LDh/e;
.implements LDh/g;
.implements Lx2/q;
.implements Lcom/google/android/exoplayer2/util/Predicate;
.implements Lh/b;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LJ4/N0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LJ4/N0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public accept(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object p0, p0, LJ4/N0;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, Lcom/apple/android/music/AppleMusicApplication;

    .line 4
    .line 5
    check-cast p1, Ljava/lang/Throwable;

    .line 6
    .line 7
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 8
    .line 9
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    const/4 p1, 0x0

    .line 16
    iput-boolean p1, p0, Lcom/apple/android/music/AppleMusicApplication;->b:Z

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/apple/android/music/AppleMusicApplication;->d()V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public apply(Ljava/lang/Object;)LZf/q;
    .locals 4

    check-cast p1, LJ4/u;

    iget-object p0, p0, LJ4/N0;->b:Ljava/lang/Object;

    check-cast p0, LJ4/R1;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1
    const-string v0, "LibraryResult must not be null"

    invoke-static {p1, v0}, LF3/m;->u(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    new-instance v0, LZf/v;

    .line 3
    invoke-direct {v0}, LZf/b;-><init>()V

    .line 4
    iget v1, p1, LJ4/u;->a:I

    const/4 v2, 0x0

    if-nez v1, :cond_2

    iget-object p1, p1, LJ4/u;->c:Ljava/lang/Object;

    if-nez p1, :cond_0

    goto :goto_0

    .line 5
    :cond_0
    check-cast p1, Lz3/w;

    .line 6
    iget-object v1, p1, Lz3/w;->d:Lz3/y;

    .line 7
    iget-object v1, v1, Lz3/y;->k:[B

    if-nez v1, :cond_1

    .line 8
    invoke-static {p1, v2}, LJ4/t;->a(Lz3/w;Landroid/graphics/Bitmap;)LK4/d$h;

    move-result-object p0

    .line 9
    invoke-virtual {v0, p0}, LZf/b;->l(Ljava/lang/Object;)Z

    return-object v0

    .line 10
    :cond_1
    iget-object p0, p0, LJ4/R1;->x:LJ4/b2;

    iget-object p0, p0, LJ4/G2;->m:LC3/g;

    .line 11
    invoke-interface {p0, v1}, LC3/g;->c([B)LZf/q;

    move-result-object p0

    .line 12
    new-instance v1, LJ4/E1;

    const/4 v2, 0x0

    invoke-direct {v1, v0, v2, p0}, LJ4/E1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 13
    sget-object v2, LZf/h;->INSTANCE:LZf/h;

    .line 14
    invoke-virtual {v0, v1, v2}, LZf/b;->o(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 15
    new-instance v1, LJ4/F1;

    const/4 v3, 0x0

    invoke-direct {v1, p0, v0, p1, v3}, LJ4/F1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-interface {p0, v1, v2}, LZf/q;->o(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    return-object v0

    .line 16
    :cond_2
    :goto_0
    invoke-virtual {v0, v2}, LZf/b;->l(Ljava/lang/Object;)Z

    return-object v0
.end method

.method public apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iget v0, p0, LJ4/N0;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object p0, p0, LJ4/N0;->b:Ljava/lang/Object;

    check-cast p0, Lcom/apple/android/music/library/LibraryBaseViewModel;

    check-cast p1, Lcom/apple/android/medialibrary/results/SVMediaError;

    invoke-static {p0, p1}, Lcom/apple/android/music/library/LibraryBaseViewModel;->b(Lcom/apple/android/music/library/LibraryBaseViewModel;Lcom/apple/android/medialibrary/results/SVMediaError;)Lzh/q;

    move-result-object p0

    return-object p0

    :pswitch_0
    check-cast p1, Lcom/apple/android/music/common/O;

    iget-object p0, p0, LJ4/N0;->b:Ljava/lang/Object;

    check-cast p0, Lcom/apple/android/music/common/N;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    invoke-virtual {p1}, Lcom/apple/android/music/common/O;->h()Z

    .line 18
    invoke-virtual {p1}, Lcom/apple/android/music/common/O;->h()Z

    move-result p0

    if-eqz p0, :cond_0

    .line 19
    iget-object p0, p1, Lcom/apple/android/music/common/O;->d:Lcom/apple/android/music/model/CollectionItemView;

    const-string v0, "error url"

    iget-object v1, p1, Lcom/apple/android/music/common/O;->c:Lcom/apple/android/music/model/ArtworkVariantType;

    invoke-interface {p0, v0, v1}, Lcom/apple/android/music/model/CollectionItemView;->setImageUrl(Ljava/lang/String;Lcom/apple/android/music/model/ArtworkVariantType;)V

    .line 20
    invoke-virtual {p1}, LSh/b;->dispose()V

    :cond_0
    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x6
        :pswitch_0
    .end packed-switch
.end method

.method public c(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    iget-object p0, p0, LJ4/N0;->b:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast p0, Lcom/apple/android/music/pushnotifications/fragment/NotificationsUpsellFragment;

    .line 10
    .line 11
    invoke-static {p0, p1}, Lcom/apple/android/music/pushnotifications/fragment/NotificationsUpsellFragment;->u1(Lcom/apple/android/music/pushnotifications/fragment/NotificationsUpsellFragment;Z)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public evaluate(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/N0;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, Ljava/util/Set;

    .line 4
    .line 5
    check-cast p1, Lcom/google/android/exoplayer2/Format;

    .line 6
    .line 7
    invoke-static {p0, p1}, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->f(Ljava/util/Set;Lcom/google/android/exoplayer2/Format;)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public f(Landroid/view/View;Lx2/V;)Lx2/V;
    .locals 4

    .line 1
    iget-object p0, p0, LJ4/N0;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, Lcom/apple/android/music/common/activity/PlayerActivity;

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    iget-object v0, p2, Lx2/V;->a:Lx2/V$k;

    .line 9
    .line 10
    const/16 v1, 0x207

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Lx2/V$k;->g(I)Ln2/b;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    iget v2, v1, Ln2/b;->b:I

    .line 17
    .line 18
    iput v2, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->U0:I

    .line 19
    .line 20
    iget v1, v1, Ln2/b;->d:I

    .line 21
    .line 22
    iput v1, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->V0:I

    .line 23
    .line 24
    iget-object v1, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->W0:Landroidx/lifecycle/MutableLiveData;

    .line 25
    .line 26
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    invoke-virtual {v1, v2}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    iget-object v2, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->X0:Landroidx/lifecycle/MutableLiveData;

    .line 34
    .line 35
    iget v3, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->V0:I

    .line 36
    .line 37
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    invoke-virtual {v2, v3}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0}, Lx2/V$k;->f()Lx2/e;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    if-eqz v0, :cond_0

    .line 49
    .line 50
    iget-object v0, v0, Lx2/e;->a:Landroid/view/DisplayCutout;

    .line 51
    .line 52
    invoke-virtual {v0}, Landroid/view/DisplayCutout;->getSafeInsetTop()I

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    invoke-virtual {v1, v0}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    invoke-static {p1, p2}, Lx2/E;->g(Landroid/view/View;Lx2/V;)Lx2/V;

    .line 67
    .line 68
    .line 69
    return-object p2
.end method

.method public g(LJ4/G2;LJ4/q2$e;I)Ljava/lang/Object;
    .locals 0

    .line 1
    iget p3, p0, LJ4/N0;->a:I

    .line 2
    .line 3
    packed-switch p3, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LJ4/N0;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p0, Lz3/G;

    .line 9
    .line 10
    invoke-virtual {p1, p2}, LJ4/G2;->z(LJ4/q2$e;)LJ4/q2$e;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    iget-object p3, p1, LJ4/G2;->e:LJ4/q2$b;

    .line 15
    .line 16
    iget-object p1, p1, LJ4/G2;->k:LJ4/q2;

    .line 17
    .line 18
    invoke-interface {p3, p1, p2, p0}, LJ4/q2$b;->e(LJ4/q2;LJ4/q2$e;Lz3/G;)LZf/o;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0

    .line 23
    :pswitch_0
    iget-object p0, p0, LJ4/N0;->b:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast p0, Lz3/w;

    .line 26
    .line 27
    invoke-static {p0}, LUf/E;->E(Ljava/lang/Object;)LUf/l0;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    invoke-virtual {p1, p2, p0}, LJ4/G2;->r(LJ4/q2$e;LUf/l0;)LZf/q;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    return-object p0

    .line 36
    nop

    .line 37
    :pswitch_data_0
    .packed-switch 0x2
        :pswitch_0
    .end packed-switch
.end method

.method public h(D)D
    .locals 4

    .line 1
    iget-object p0, p0, LJ4/N0;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, LW0/p;

    .line 4
    .line 5
    iget-wide v0, p0, LW0/p;->e:D

    .line 6
    .line 7
    iget-wide v2, p0, LW0/p;->d:D

    .line 8
    .line 9
    mul-double/2addr v0, v2

    .line 10
    cmpl-double v0, p1, v0

    .line 11
    .line 12
    if-ltz v0, :cond_0

    .line 13
    .line 14
    const-wide/high16 v0, 0x3ff0000000000000L    # 1.0

    .line 15
    .line 16
    iget-wide v2, p0, LW0/p;->a:D

    .line 17
    .line 18
    div-double/2addr v0, v2

    .line 19
    invoke-static {p1, p2, v0, v1}, Ljava/lang/Math;->pow(DD)D

    .line 20
    .line 21
    .line 22
    move-result-wide p1

    .line 23
    iget-wide v0, p0, LW0/p;->c:D

    .line 24
    .line 25
    sub-double/2addr p1, v0

    .line 26
    iget-wide v0, p0, LW0/p;->b:D

    .line 27
    .line 28
    div-double/2addr p1, v0

    .line 29
    return-wide p1

    .line 30
    :cond_0
    div-double/2addr p1, v2

    .line 31
    return-wide p1
.end method

.method public invoke(Ljava/lang/Object;)V
    .locals 2

    .line 1
    check-cast p1, Lz3/F$c;

    .line 2
    .line 3
    iget-object p0, p0, LJ4/N0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p0, LJ4/m4;

    .line 6
    .line 7
    iget-wide v0, p0, LJ4/m4;->E:J

    .line 8
    .line 9
    invoke-interface {p1, v0, v1}, Lz3/F$c;->onMaxSeekToPreviousPositionChanged(J)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
