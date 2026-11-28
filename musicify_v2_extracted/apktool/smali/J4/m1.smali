.class public final synthetic LJ4/m1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LC3/w$a;
.implements LPd/b$a;
.implements Lcom/airbnb/epoxy/e0;
.implements LDh/e;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LJ4/m1;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LJ4/m1;->b:Ljava/lang/Object;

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
    .locals 2

    .line 1
    iget-object v0, p0, LJ4/m1;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p0, p0, LJ4/m1;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast v0, LDh/e;

    .line 9
    .line 10
    check-cast p1, Lcom/apple/android/medialibrary/results/l;

    .line 11
    .line 12
    invoke-static {v0, p1}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->h(LDh/e;Lcom/apple/android/medialibrary/results/l;)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :pswitch_0
    check-cast p1, Ljava/lang/Throwable;

    .line 17
    .line 18
    sget-object p0, Lcom/apple/android/music/library2/J;->t:Lcom/apple/android/music/library2/J$a;

    .line 19
    .line 20
    const-string p0, "updateLibraryResult"

    .line 21
    .line 22
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    new-instance p1, Ljava/lang/StringBuilder;

    .line 30
    .line 31
    const-string v1, "updateLibrary: "

    .line 32
    .line 33
    invoke-direct {p1, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    const/4 p1, 0x1

    .line 44
    const-string v1, "BaseVM"

    .line 45
    .line 46
    invoke-static {v1, p0, p1}, Ldc/c;->d(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 47
    .line 48
    .line 49
    check-cast v0, Lcom/apple/android/music/library2/J;

    .line 50
    .line 51
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 52
    .line 53
    .line 54
    const/4 p0, 0x0

    .line 55
    invoke-interface {v0, p0}, Lcom/apple/android/music/library2/J;->showLoader(Z)V

    .line 56
    .line 57
    .line 58
    invoke-interface {v0}, Lcom/apple/android/music/library2/J;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    invoke-virtual {p1, p0}, Lcom/apple/android/music/library2/LibraryViewModel;->updatePullToRefreshState(Z)V

    .line 63
    .line 64
    .line 65
    invoke-interface {v0}, Lcom/apple/android/music/library2/J;->getViewLifecycleOwnerLiveData()Landroidx/lifecycle/H;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    if-eqz p0, :cond_0

    .line 74
    .line 75
    sget-object p0, Lcom/apple/android/medialibrary/results/SVMediaError$a;->Unknown:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 76
    .line 77
    invoke-interface {v0, p0}, Lcom/apple/android/music/library2/J;->a1(Lcom/apple/android/medialibrary/results/SVMediaError$a;)V

    .line 78
    .line 79
    .line 80
    :cond_0
    return-void

    .line 81
    :pswitch_data_0
    .packed-switch 0x3
        :pswitch_0
    .end packed-switch
.end method

.method public d()Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/m1;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, LOd/c;

    .line 4
    .line 5
    invoke-interface {p0}, LOd/c;->c()LKd/a;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public i(Lcom/airbnb/epoxy/w;Ljava/lang/Object;Landroid/view/View;I)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/q0;

    .line 2
    .line 3
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 4
    .line 5
    iget-object p0, p0, LJ4/m1;->b:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p0, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;

    .line 8
    .line 9
    invoke-static {p0, p1, p2, p3, p4}, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->s(Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;Lcom/apple/android/music/q0;Lcom/airbnb/epoxy/l$a;Landroid/view/View;I)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public invoke(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lz3/F$c;

    .line 2
    .line 3
    iget-object p0, p0, LJ4/m1;->b:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p0, LJ4/o1$c;

    .line 6
    .line 7
    iget-object p0, p0, LJ4/o1$c;->a:LJ4/m4;

    .line 8
    .line 9
    iget p0, p0, LJ4/m4;->h:I

    .line 10
    .line 11
    invoke-interface {p1, p0}, Lz3/F$c;->onRepeatModeChanged(I)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
