.class public Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;
.super Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/library2/J;


# annotations
.annotation runtime Lai/d;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/library2/LibraryRecyclerContentFragment$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0017\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u00a8\u0006\u0005"
    }
    d2 = {
        "Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;",
        "Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;",
        "Lcom/apple/android/music/library2/J;",
        "<init>",
        "()V",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final synthetic d0:I


# instance fields
.field public H:Lcom/airbnb/epoxy/r;

.field public final L:Landroidx/lifecycle/d0;

.field public final M:Landroidx/lifecycle/d0;

.field public final Q:Landroidx/lifecycle/d0;

.field public T:Lcom/apple/android/music/collection/mediaapi/fragment/e;

.field public U:Landroidx/lifecycle/m;

.field public V:Lcom/apple/android/music/collection/mediaapi/viewmodel/p;

.field public W:Lcom/apple/android/music/commerce/fragments/Y;

.field public X:Lcom/apple/android/music/library2/p;

.field public Y:Lcom/apple/android/music/collection/mediaapi/viewmodel/q;

.field public Z:LNj/J0;

.field public a0:LNj/J0;

.field public final b0:Lcom/apple/android/music/common/B;

.field public c0:LNj/J0;

.field public final f:Lai/t;

.field public g:LNj/r0;

.field public h:LNj/r0;

.field public j:LNj/r0;

.field public k:Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;

.field public l:Z

.field public x:Lq8/F4;

.field public y:Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;


# direct methods
.method public constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LSa/G;

    .line 5
    .line 6
    const/4 v1, 0x4

    .line 7
    invoke-direct {v0, v1}, LSa/G;-><init>(I)V

    .line 8
    .line 9
    .line 10
    invoke-static {v0}, Lai/l;->b(Loi/a;)Lai/t;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iput-object v0, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->f:Lai/t;

    .line 15
    .line 16
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 17
    .line 18
    const-class v1, Lcom/apple/android/music/common/ActivityViewModel;

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    new-instance v2, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment$d;

    .line 25
    .line 26
    invoke-direct {v2, p0}, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment$d;-><init>(Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;)V

    .line 27
    .line 28
    .line 29
    new-instance v3, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment$e;

    .line 30
    .line 31
    invoke-direct {v3, p0}, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment$e;-><init>(Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;)V

    .line 32
    .line 33
    .line 34
    new-instance v4, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment$f;

    .line 35
    .line 36
    invoke-direct {v4, p0}, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment$f;-><init>(Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;)V

    .line 37
    .line 38
    .line 39
    invoke-static {p0, v1, v2, v3, v4}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    iput-object v1, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->L:Landroidx/lifecycle/d0;

    .line 44
    .line 45
    const-class v1, Lcom/apple/android/music/common/banner/ActionBannerViewModel;

    .line 46
    .line 47
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    new-instance v2, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment$g;

    .line 52
    .line 53
    invoke-direct {v2, p0}, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment$g;-><init>(Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;)V

    .line 54
    .line 55
    .line 56
    new-instance v3, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment$h;

    .line 57
    .line 58
    invoke-direct {v3, p0}, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment$h;-><init>(Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;)V

    .line 59
    .line 60
    .line 61
    new-instance v4, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment$i;

    .line 62
    .line 63
    invoke-direct {v4, p0}, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment$i;-><init>(Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;)V

    .line 64
    .line 65
    .line 66
    invoke-static {p0, v1, v2, v3, v4}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    iput-object v1, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->M:Landroidx/lifecycle/d0;

    .line 71
    .line 72
    const-class v1, Lcom/apple/android/music/mli/MLIViewModel;

    .line 73
    .line 74
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    new-instance v1, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment$j;

    .line 79
    .line 80
    invoke-direct {v1, p0}, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment$j;-><init>(Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;)V

    .line 81
    .line 82
    .line 83
    new-instance v2, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment$k;

    .line 84
    .line 85
    invoke-direct {v2, p0}, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment$k;-><init>(Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;)V

    .line 86
    .line 87
    .line 88
    new-instance v3, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment$l;

    .line 89
    .line 90
    invoke-direct {v3, p0}, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment$l;-><init>(Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;)V

    .line 91
    .line 92
    .line 93
    invoke-static {p0, v0, v1, v2, v3}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    iput-object v0, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->Q:Landroidx/lifecycle/d0;

    .line 98
    .line 99
    new-instance v0, Lcom/apple/android/music/common/B;

    .line 100
    .line 101
    invoke-direct {v0}, Lcom/apple/android/music/common/B;-><init>()V

    .line 102
    .line 103
    .line 104
    iput-object v0, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->b0:Lcom/apple/android/music/common/B;

    .line 105
    .line 106
    return-void
.end method

.method public static v1(Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;Landroid/view/MenuItem;)Z
    .locals 1

    .line 1
    const-string v0, "menuItem"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Landroidx/fragment/app/o;->onOptionsItemSelected(Landroid/view/MenuItem;)Z

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    return p0
.end method

.method public static w1(Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;)Z
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onBackPressed()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method


# virtual methods
.method public final A1()V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->isFragmentFinishing()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->i0()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->a0:LNj/J0;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    new-instance v1, Ljava/util/concurrent/CancellationException;

    .line 16
    .line 17
    const-string v2, "Refreshing Library content; cancel the previous wait task"

    .line 18
    .line 19
    invoke-direct {v1, v2}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, v1}, LNj/x0;->Q(Ljava/util/concurrent/CancellationException;)V

    .line 23
    .line 24
    .line 25
    :cond_1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    const-string v1, "getViewLifecycleOwner(...)"

    .line 30
    .line 31
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-static {v0}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    new-instance v1, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment$m;

    .line 39
    .line 40
    const/4 v2, 0x2

    .line 41
    const/4 v3, 0x0

    .line 42
    invoke-direct {v1, v2, v3}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 43
    .line 44
    .line 45
    const/4 v2, 0x3

    .line 46
    invoke-static {v0, v3, v3, v1, v2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    new-instance v1, LVb/B;

    .line 51
    .line 52
    const/4 v2, 0x6

    .line 53
    invoke-direct {v1, p0, v2}, LVb/B;-><init>(Ljava/lang/Object;I)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v0, v1}, LNj/x0;->G(Loi/l;)LNj/a0;

    .line 57
    .line 58
    .line 59
    iput-object v0, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->a0:LNj/J0;

    .line 60
    .line 61
    return-void
.end method

.method public final F()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->h:LNj/r0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const-string v1, "Showing MediaLibrary content now. No longer need to observe initial library state for progress bars."

    .line 6
    .line 7
    invoke-static {v0, v1}, LJ3/I;->a(LNj/r0;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->invalidateOptionsMenu()V

    .line 11
    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/BaseActivityFragment;->setToolbarCollapseViewVisible(Z)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->removeErrorPage()V

    .line 18
    .line 19
    .line 20
    iget-object v1, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->H:Lcom/airbnb/epoxy/r;

    .line 21
    .line 22
    iget-object v2, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->y:Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;

    .line 23
    .line 24
    const/4 v3, 0x0

    .line 25
    const-string v4, "binding"

    .line 26
    .line 27
    if-eq v1, v2, :cond_3

    .line 28
    .line 29
    if-eqz v2, :cond_2

    .line 30
    .line 31
    iget-object v1, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->x:Lq8/F4;

    .line 32
    .line 33
    if-eqz v1, :cond_1

    .line 34
    .line 35
    iget-object v1, v1, Lq8/F4;->Z:Lcom/apple/android/music/common/recyclerview/ScrollInterceptingEpoxyRecyclerView;

    .line 36
    .line 37
    invoke-virtual {v1, v2}, Lcom/airbnb/epoxy/EpoxyRecyclerView;->setController(Lcom/airbnb/epoxy/r;)V

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_1
    invoke-static {v4}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    throw v3

    .line 45
    :cond_2
    :goto_0
    iget-object v1, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->y:Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;

    .line 46
    .line 47
    iput-object v1, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->H:Lcom/airbnb/epoxy/r;

    .line 48
    .line 49
    :cond_3
    iget-object v1, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->x:Lq8/F4;

    .line 50
    .line 51
    if-eqz v1, :cond_b

    .line 52
    .line 53
    iget-object v1, v1, Lq8/F4;->Z:Lcom/apple/android/music/common/recyclerview/ScrollInterceptingEpoxyRecyclerView;

    .line 54
    .line 55
    const/4 v2, 0x1

    .line 56
    invoke-virtual {v1, v2}, Landroid/view/View;->setOverScrollMode(I)V

    .line 57
    .line 58
    .line 59
    iget-object v1, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->Z:LNj/J0;

    .line 60
    .line 61
    if-nez v1, :cond_a

    .line 62
    .line 63
    invoke-virtual {p0, v2}, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->showLoader(Z)V

    .line 64
    .line 65
    .line 66
    iget-object v1, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->Z:LNj/J0;

    .line 67
    .line 68
    if-eqz v1, :cond_4

    .line 69
    .line 70
    new-instance v2, Ljava/util/concurrent/CancellationException;

    .line 71
    .line 72
    const-string v4, "Reloading Library content; cancel the previous wait task"

    .line 73
    .line 74
    invoke-direct {v2, v4}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v1, v2}, LNj/x0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 78
    .line 79
    .line 80
    :cond_4
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    const-string v2, "getViewLifecycleOwner(...)"

    .line 85
    .line 86
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    invoke-static {v1}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    new-instance v2, Lcom/apple/android/music/library2/r;

    .line 94
    .line 95
    const/4 v4, 0x2

    .line 96
    invoke-direct {v2, v4, v3}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 97
    .line 98
    .line 99
    const/4 v4, 0x3

    .line 100
    invoke-static {v1, v3, v3, v2, v4}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    new-instance v2, LU5/e;

    .line 105
    .line 106
    const/4 v3, 0x5

    .line 107
    invoke-direct {v2, p0, v3}, LU5/e;-><init>(Ljava/lang/Object;I)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {v1, v2}, LNj/x0;->G(Loi/l;)LNj/a0;

    .line 111
    .line 112
    .line 113
    iput-object v1, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->Z:LNj/J0;

    .line 114
    .line 115
    invoke-static {}, LA/b;->g()Z

    .line 116
    .line 117
    .line 118
    move-result v1

    .line 119
    if-eqz v1, :cond_a

    .line 120
    .line 121
    sget-object v1, LQb/a;->a:LQb/a;

    .line 122
    .line 123
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 124
    .line 125
    .line 126
    invoke-static {}, LQb/a;->h()Z

    .line 127
    .line 128
    .line 129
    move-result v1

    .line 130
    if-eqz v1, :cond_a

    .line 131
    .line 132
    invoke-interface {p0, v0}, Lcom/apple/android/music/library2/J;->l(Z)V

    .line 133
    .line 134
    .line 135
    iget-object v1, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->T:Lcom/apple/android/music/collection/mediaapi/fragment/e;

    .line 136
    .line 137
    if-eqz v1, :cond_5

    .line 138
    .line 139
    :try_start_0
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 140
    .line 141
    .line 142
    move-result-object v2

    .line 143
    invoke-virtual {v2}, Lcom/apple/android/music/library2/LibraryViewModel;->getLibraryStateLiveResult()Landroidx/lifecycle/H;

    .line 144
    .line 145
    .line 146
    move-result-object v2

    .line 147
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 148
    .line 149
    .line 150
    move-result-object v3

    .line 151
    invoke-virtual {v2, v3, v1}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 152
    .line 153
    .line 154
    goto :goto_1

    .line 155
    :catch_0
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 156
    .line 157
    .line 158
    move-result-object v2

    .line 159
    invoke-virtual {v2}, Lcom/apple/android/music/library2/LibraryViewModel;->getLibraryStateLiveResult()Landroidx/lifecycle/H;

    .line 160
    .line 161
    .line 162
    move-result-object v2

    .line 163
    invoke-virtual {v2, v1}, Landroidx/lifecycle/H;->removeObserver(Landroidx/lifecycle/K;)V

    .line 164
    .line 165
    .line 166
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 167
    .line 168
    .line 169
    move-result-object v2

    .line 170
    invoke-virtual {v2}, Lcom/apple/android/music/library2/LibraryViewModel;->getLibraryStateLiveResult()Landroidx/lifecycle/H;

    .line 171
    .line 172
    .line 173
    move-result-object v2

    .line 174
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 175
    .line 176
    .line 177
    move-result-object v3

    .line 178
    invoke-virtual {v2, v3, v1}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 179
    .line 180
    .line 181
    :cond_5
    :goto_1
    iget-object v1, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->U:Landroidx/lifecycle/m;

    .line 182
    .line 183
    if-eqz v1, :cond_6

    .line 184
    .line 185
    :try_start_1
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 186
    .line 187
    .line 188
    move-result-object v2

    .line 189
    invoke-virtual {v2}, Lcom/apple/android/music/library2/LibraryViewModel;->getHeadersLiveResult()Landroidx/lifecycle/H;

    .line 190
    .line 191
    .line 192
    move-result-object v2

    .line 193
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 194
    .line 195
    .line 196
    move-result-object v3

    .line 197
    invoke-virtual {v2, v3, v1}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V
    :try_end_1
    .catch Ljava/lang/IllegalArgumentException; {:try_start_1 .. :try_end_1} :catch_1

    .line 198
    .line 199
    .line 200
    goto :goto_2

    .line 201
    :catch_1
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 202
    .line 203
    .line 204
    move-result-object v2

    .line 205
    invoke-virtual {v2}, Lcom/apple/android/music/library2/LibraryViewModel;->getHeadersLiveResult()Landroidx/lifecycle/H;

    .line 206
    .line 207
    .line 208
    move-result-object v2

    .line 209
    invoke-virtual {v2, v1}, Landroidx/lifecycle/H;->removeObserver(Landroidx/lifecycle/K;)V

    .line 210
    .line 211
    .line 212
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 213
    .line 214
    .line 215
    move-result-object v2

    .line 216
    invoke-virtual {v2}, Lcom/apple/android/music/library2/LibraryViewModel;->getHeadersLiveResult()Landroidx/lifecycle/H;

    .line 217
    .line 218
    .line 219
    move-result-object v2

    .line 220
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 221
    .line 222
    .line 223
    move-result-object v3

    .line 224
    invoke-virtual {v2, v3, v1}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 225
    .line 226
    .line 227
    :cond_6
    :goto_2
    iget-object v1, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->V:Lcom/apple/android/music/collection/mediaapi/viewmodel/p;

    .line 228
    .line 229
    if-eqz v1, :cond_7

    .line 230
    .line 231
    :try_start_2
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 232
    .line 233
    .line 234
    move-result-object v2

    .line 235
    invoke-virtual {v2}, Lcom/apple/android/music/library2/LibraryViewModel;->getTitlesLiveResult()Landroidx/lifecycle/H;

    .line 236
    .line 237
    .line 238
    move-result-object v2

    .line 239
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 240
    .line 241
    .line 242
    move-result-object v3

    .line 243
    invoke-virtual {v2, v3, v1}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V
    :try_end_2
    .catch Ljava/lang/IllegalArgumentException; {:try_start_2 .. :try_end_2} :catch_2

    .line 244
    .line 245
    .line 246
    goto :goto_3

    .line 247
    :catch_2
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 248
    .line 249
    .line 250
    move-result-object v2

    .line 251
    invoke-virtual {v2}, Lcom/apple/android/music/library2/LibraryViewModel;->getTitlesLiveResult()Landroidx/lifecycle/H;

    .line 252
    .line 253
    .line 254
    move-result-object v2

    .line 255
    invoke-virtual {v2, v1}, Landroidx/lifecycle/H;->removeObserver(Landroidx/lifecycle/K;)V

    .line 256
    .line 257
    .line 258
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 259
    .line 260
    .line 261
    move-result-object v2

    .line 262
    invoke-virtual {v2}, Lcom/apple/android/music/library2/LibraryViewModel;->getTitlesLiveResult()Landroidx/lifecycle/H;

    .line 263
    .line 264
    .line 265
    move-result-object v2

    .line 266
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 267
    .line 268
    .line 269
    move-result-object v3

    .line 270
    invoke-virtual {v2, v3, v1}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 271
    .line 272
    .line 273
    :cond_7
    :goto_3
    iget-object v1, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->W:Lcom/apple/android/music/commerce/fragments/Y;

    .line 274
    .line 275
    if-eqz v1, :cond_8

    .line 276
    .line 277
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 278
    .line 279
    .line 280
    move-result-object v0

    .line 281
    invoke-virtual {v0}, Lcom/apple/android/music/library2/LibraryViewModel;->getRecentItemsLiveResult()Landroidx/lifecycle/H;

    .line 282
    .line 283
    .line 284
    move-result-object v0

    .line 285
    invoke-virtual {v0, v1}, Landroidx/lifecycle/H;->observeForever(Landroidx/lifecycle/K;)V

    .line 286
    .line 287
    .line 288
    goto :goto_4

    .line 289
    :cond_8
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->showLoader(Z)V

    .line 290
    .line 291
    .line 292
    :goto_4
    iget-object v0, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->X:Lcom/apple/android/music/library2/p;

    .line 293
    .line 294
    if-eqz v0, :cond_9

    .line 295
    .line 296
    :try_start_3
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 297
    .line 298
    .line 299
    move-result-object v1

    .line 300
    invoke-virtual {v1}, Lcom/apple/android/music/library2/LibraryViewModel;->getBannerProgressLiveResult()Landroidx/lifecycle/H;

    .line 301
    .line 302
    .line 303
    move-result-object v1

    .line 304
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 305
    .line 306
    .line 307
    move-result-object v2

    .line 308
    invoke-virtual {v1, v2, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V
    :try_end_3
    .catch Ljava/lang/IllegalArgumentException; {:try_start_3 .. :try_end_3} :catch_3

    .line 309
    .line 310
    .line 311
    goto :goto_5

    .line 312
    :catch_3
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 313
    .line 314
    .line 315
    move-result-object v1

    .line 316
    invoke-virtual {v1}, Lcom/apple/android/music/library2/LibraryViewModel;->getBannerProgressLiveResult()Landroidx/lifecycle/H;

    .line 317
    .line 318
    .line 319
    move-result-object v1

    .line 320
    invoke-virtual {v1, v0}, Landroidx/lifecycle/H;->removeObserver(Landroidx/lifecycle/K;)V

    .line 321
    .line 322
    .line 323
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 324
    .line 325
    .line 326
    move-result-object v1

    .line 327
    invoke-virtual {v1}, Lcom/apple/android/music/library2/LibraryViewModel;->getBannerProgressLiveResult()Landroidx/lifecycle/H;

    .line 328
    .line 329
    .line 330
    move-result-object v1

    .line 331
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 332
    .line 333
    .line 334
    move-result-object v2

    .line 335
    invoke-virtual {v1, v2, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 336
    .line 337
    .line 338
    :cond_9
    :goto_5
    iget-object v0, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->Y:Lcom/apple/android/music/collection/mediaapi/viewmodel/q;

    .line 339
    .line 340
    if-eqz v0, :cond_a

    .line 341
    .line 342
    :try_start_4
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->y1()Lcom/apple/android/music/common/banner/ActionBannerViewModel;

    .line 343
    .line 344
    .line 345
    move-result-object v1

    .line 346
    invoke-virtual {v1}, Lcom/apple/android/music/common/banner/ActionBannerViewModel;->getActionBannerLiveResult()Landroidx/lifecycle/H;

    .line 347
    .line 348
    .line 349
    move-result-object v1

    .line 350
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 351
    .line 352
    .line 353
    move-result-object v2

    .line 354
    invoke-virtual {v1, v2, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V
    :try_end_4
    .catch Ljava/lang/IllegalArgumentException; {:try_start_4 .. :try_end_4} :catch_4

    .line 355
    .line 356
    .line 357
    goto :goto_6

    .line 358
    :catch_4
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->y1()Lcom/apple/android/music/common/banner/ActionBannerViewModel;

    .line 359
    .line 360
    .line 361
    move-result-object v1

    .line 362
    invoke-virtual {v1}, Lcom/apple/android/music/common/banner/ActionBannerViewModel;->getActionBannerLiveResult()Landroidx/lifecycle/H;

    .line 363
    .line 364
    .line 365
    move-result-object v1

    .line 366
    invoke-virtual {v1, v0}, Landroidx/lifecycle/H;->removeObserver(Landroidx/lifecycle/K;)V

    .line 367
    .line 368
    .line 369
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->y1()Lcom/apple/android/music/common/banner/ActionBannerViewModel;

    .line 370
    .line 371
    .line 372
    move-result-object v1

    .line 373
    invoke-virtual {v1}, Lcom/apple/android/music/common/banner/ActionBannerViewModel;->getActionBannerLiveResult()Landroidx/lifecycle/H;

    .line 374
    .line 375
    .line 376
    move-result-object v1

    .line 377
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 378
    .line 379
    .line 380
    move-result-object p0

    .line 381
    invoke-virtual {v1, p0, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 382
    .line 383
    .line 384
    :cond_a
    :goto_6
    return-void

    .line 385
    :cond_b
    invoke-static {v4}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 386
    .line 387
    .line 388
    throw v3
.end method

.method public final H0()LNj/r0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->j:LNj/r0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final I()Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->k:Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;

    .line 2
    .line 3
    return-object p0
.end method

.method public final P0(LNj/r0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->h:LNj/r0;

    .line 2
    .line 3
    return-void
.end method

.method public final Q(LNj/r0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->g:LNj/r0;

    .line 2
    .line 3
    return-void
.end method

.method public final Q0()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->l:Z

    .line 3
    .line 4
    return-void
.end method

.method public final R0(LNj/J0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->c0:LNj/J0;

    .line 2
    .line 3
    return-void
.end method

.method public final S(Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->k:Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;

    .line 2
    .line 3
    return-void
.end method

.method public final V()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->H:Lcom/airbnb/epoxy/r;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->y:Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryViewModel;->getHeadersLiveResult()Landroidx/lifecycle/H;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-virtual {p0}, Landroidx/lifecycle/H;->hasActiveObservers()Z

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    if-eqz p0, :cond_0

    .line 20
    .line 21
    const/4 p0, 0x1

    .line 22
    return p0

    .line 23
    :cond_0
    const/4 p0, 0x0

    .line 24
    return p0
.end method

.method public final W(LNj/r0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->j:LNj/r0;

    .line 2
    .line 3
    return-void
.end method

.method public b0()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "LibraryRecyclerContentFragment"

    .line 2
    .line 3
    return-object p0
.end method

.method public final e0()Lcom/apple/android/music/common/views/Loader;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->x:Lq8/F4;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const-string v0, "initImportProgressLoader"

    .line 6
    .line 7
    iget-object p0, p0, Lq8/F4;->X:Lcom/apple/android/music/common/views/Loader;

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0

    .line 13
    :cond_0
    const-string p0, "binding"

    .line 14
    .line 15
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    const/4 p0, 0x0

    .line 19
    throw p0
.end method

.method public final getMetricPageContext()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "Library"

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMetricPageDetails()Ljava/util/HashMap;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, LQb/a;->a:LQb/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-static {}, LQb/a;->j()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->y1()Lcom/apple/android/music/common/banner/ActionBannerViewModel;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, Lcom/apple/android/music/common/banner/ActionBannerViewModel;->getActionBannerLiveResult()Landroidx/lifecycle/H;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->Q:Landroidx/lifecycle/d0;

    .line 27
    .line 28
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    check-cast p0, Lcom/apple/android/music/mli/MLIViewModel;

    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/apple/android/music/mli/MLIViewModel;->getProgressStatus()Lcom/apple/android/music/mli/n;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    invoke-virtual {p0}, Lcom/apple/android/music/mli/n;->a()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    new-instance v0, Lkotlin/Pair;

    .line 43
    .line 44
    const-string v1, "referralStatus"

    .line 45
    .line 46
    invoke-direct {v0, v1, p0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    filled-new-array {v0}, [Lkotlin/Pair;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    invoke-static {p0}, Lbi/H;->r([Lkotlin/Pair;)Ljava/util/HashMap;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    return-object p0

    .line 58
    :cond_0
    const/4 p0, 0x0

    .line 59
    return-object p0

    .line 60
    :cond_1
    new-instance p0, Lkotlin/Pair;

    .line 61
    .line 62
    const-string v0, "name"

    .line 63
    .line 64
    const-string v1, "upsell"

    .line 65
    .line 66
    invoke-direct {p0, v0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    filled-new-array {p0}, [Lkotlin/Pair;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    invoke-static {p0}, Lbi/H;->r([Lkotlin/Pair;)Ljava/util/HashMap;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    return-object p0
.end method

.method public final getMetricPageId()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "LibraryMenuSelection"

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMetricPageType()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "Library"

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMetricPageUrl()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public final getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->x:Lq8/F4;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const-string v0, "libraryRecycler"

    .line 6
    .line 7
    iget-object p0, p0, Lq8/F4;->Z:Lcom/apple/android/music/common/recyclerview/ScrollInterceptingEpoxyRecyclerView;

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0

    .line 13
    :cond_0
    const-string p0, "binding"

    .line 14
    .line 15
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    const/4 p0, 0x0

    .line 19
    throw p0
.end method

.method public final getRefUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->Q:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/mli/MLIViewModel;

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/mli/MLIViewModel;->getMetricsRefUrl()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public getTitleScrollListenerViewBundles()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lh8/a;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->f:Lai/t;

    .line 2
    .line 3
    invoke-virtual {p0}, Lai/t;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/util/List;

    .line 8
    .line 9
    return-object p0
.end method

.method public final m()LNj/r0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->h:LNj/r0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final n(Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)V
    .locals 1

    .line 1
    const-string v0, "event"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0, p1}, Lcom/apple/android/music/library2/J;->B(Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final observeChangesForNavigationFragment()V
    .locals 3

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->observeChangesForNavigationFragment()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->observeChangesFromActivity:Lcom/apple/android/music/viewmodel/d;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    new-instance v2, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment$observeChangesForNavigationFragment$1;

    .line 15
    .line 16
    invoke-direct {v2, p0, v1}, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment$observeChangesForNavigationFragment$1;-><init>(Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;Landroidx/lifecycle/C;)V

    .line 17
    .line 18
    .line 19
    const/16 p0, 0x3f

    .line 20
    .line 21
    invoke-interface {v0, p0, v2}, Lcom/apple/android/music/viewmodel/d;->observeEvent(ILcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;)V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method public final onAddToLibrarySuccessMLEvent(Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;)V
    .locals 0

    .line 1
    const-string p0, "event"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onBackPressed()Z
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/library2/q;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Lcom/apple/android/music/library2/q;-><init>(Ljava/lang/Object;I)V

    .line 5
    .line 6
    .line 7
    invoke-interface {p0, v0}, Lcom/apple/android/music/library2/J;->o0(Loi/a;)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public final onCollectionsDownloadedRefresh()V
    .locals 5

    .line 1
    new-instance v0, Lcom/apple/android/music/medialibrary/events/SetOfflineAvailableSuccessMLEvent;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x0

    .line 5
    const-wide/16 v3, -0x1

    .line 6
    .line 7
    invoke-direct {v0, v1, v3, v4, v2}, Lcom/apple/android/music/medialibrary/events/SetOfflineAvailableSuccessMLEvent;-><init>(IJLjava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->onSetOfflineAvailableSuccessMLEvent(Lcom/apple/android/music/medialibrary/events/SetOfflineAvailableSuccessMLEvent;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    iget-object v0, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->L:Landroidx/lifecycle/d0;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    check-cast v1, Lcom/apple/android/music/common/ActivityViewModel;

    .line 15
    .line 16
    invoke-virtual {v0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Lcom/apple/android/music/common/ActivityViewModel;

    .line 21
    .line 22
    invoke-virtual {p1, v1, v0}, Lcom/apple/android/music/library2/LibraryViewModel;->init(Lcom/apple/android/music/viewmodel/b;Lcom/apple/android/music/viewmodel/c;)Lcom/apple/android/music/library2/LibraryViewModel;

    .line 23
    .line 24
    .line 25
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/fragment/e;

    .line 26
    .line 27
    const/4 v0, 0x3

    .line 28
    invoke-direct {p1, p0, v0}, Lcom/apple/android/music/collection/mediaapi/fragment/e;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;I)V

    .line 29
    .line 30
    .line 31
    iput-object p1, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->T:Lcom/apple/android/music/collection/mediaapi/fragment/e;

    .line 32
    .line 33
    new-instance p1, Landroidx/lifecycle/m;

    .line 34
    .line 35
    const/4 v0, 0x1

    .line 36
    invoke-direct {p1, p0, v0}, Landroidx/lifecycle/m;-><init>(Ljava/lang/Object;I)V

    .line 37
    .line 38
    .line 39
    iput-object p1, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->U:Landroidx/lifecycle/m;

    .line 40
    .line 41
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/viewmodel/p;

    .line 42
    .line 43
    invoke-direct {p1, p0, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/p;-><init>(Ljava/lang/Object;I)V

    .line 44
    .line 45
    .line 46
    iput-object p1, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->V:Lcom/apple/android/music/collection/mediaapi/viewmodel/p;

    .line 47
    .line 48
    new-instance p1, Lcom/apple/android/music/commerce/fragments/Y;

    .line 49
    .line 50
    const/4 v0, 0x2

    .line 51
    invoke-direct {p1, p0, v0}, Lcom/apple/android/music/commerce/fragments/Y;-><init>(Landroidx/fragment/app/o;I)V

    .line 52
    .line 53
    .line 54
    iput-object p1, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->W:Lcom/apple/android/music/commerce/fragments/Y;

    .line 55
    .line 56
    new-instance p1, Lcom/apple/android/music/library2/p;

    .line 57
    .line 58
    invoke-direct {p1, p0}, Lcom/apple/android/music/library2/p;-><init>(Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;)V

    .line 59
    .line 60
    .line 61
    iput-object p1, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->X:Lcom/apple/android/music/library2/p;

    .line 62
    .line 63
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/viewmodel/q;

    .line 64
    .line 65
    const/4 v0, 0x1

    .line 66
    invoke-direct {p1, p0, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/q;-><init>(Ljava/lang/Object;I)V

    .line 67
    .line 68
    .line 69
    iput-object p1, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->Y:Lcom/apple/android/music/collection/mediaapi/viewmodel/q;

    .line 70
    .line 71
    return-void
.end method

.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 9

    .line 1
    const-string v0, "inflater"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2, p3}, Lcom/apple/android/music/common/BaseActivityFragment;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    const-string p3, "library"

    .line 10
    .line 11
    invoke-virtual {p0, p3}, Lcom/apple/android/music/common/BaseActivityFragment;->setPlayActivityFeatureName(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    sget-object p3, Landroidx/databinding/g;->b:Lq8/W2;

    .line 15
    .line 16
    const v0, 0x7f0d0245

    .line 17
    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    invoke-static {p1, v0, p2, v1, p3}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    check-cast p1, Lq8/F4;

    .line 25
    .line 26
    iput-object p1, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->x:Lq8/F4;

    .line 27
    .line 28
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getParentFragmentManager()Landroidx/fragment/app/G;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    const-string p2, "getParentFragmentManager(...)"

    .line 33
    .line 34
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->x1()Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    iget-object p2, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->x:Lq8/F4;

    .line 42
    .line 43
    const/4 p3, 0x0

    .line 44
    const-string v0, "binding"

    .line 45
    .line 46
    if-eqz p2, :cond_a

    .line 47
    .line 48
    iget-object p2, p2, Lq8/F4;->Z:Lcom/apple/android/music/common/recyclerview/ScrollInterceptingEpoxyRecyclerView;

    .line 49
    .line 50
    invoke-virtual {p2, p1}, Lcom/airbnb/epoxy/EpoxyRecyclerView;->setController(Lcom/airbnb/epoxy/r;)V

    .line 51
    .line 52
    .line 53
    iput-object p1, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->H:Lcom/airbnb/epoxy/r;

    .line 54
    .line 55
    new-instance p2, LF7/g;

    .line 56
    .line 57
    const/4 v2, 0x4

    .line 58
    invoke-direct {p2, p0, v2}, LF7/g;-><init>(Ljava/lang/Object;I)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p1, p2}, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->setRetryLibraryLoad(Loi/a;)V

    .line 62
    .line 63
    .line 64
    iput-object p1, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->y:Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;

    .line 65
    .line 66
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    invoke-static {p1}, Lcom/apple/android/music/utils/f1;->e(Landroid/content/Context;)I

    .line 71
    .line 72
    .line 73
    move-result p1

    .line 74
    iget-object p2, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->y:Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;

    .line 75
    .line 76
    if-eqz p2, :cond_0

    .line 77
    .line 78
    invoke-virtual {p2, p1}, Lcom/airbnb/epoxy/r;->setSpanCount(I)V

    .line 79
    .line 80
    .line 81
    :cond_0
    new-instance p2, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 82
    .line 83
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 84
    .line 85
    .line 86
    invoke-direct {p2, p1}, Landroidx/recyclerview/widget/GridLayoutManager;-><init>(I)V

    .line 87
    .line 88
    .line 89
    iget-object v2, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->y:Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;

    .line 90
    .line 91
    if-eqz v2, :cond_1

    .line 92
    .line 93
    invoke-virtual {v2}, Lcom/airbnb/epoxy/r;->getSpanSizeLookup()Landroidx/recyclerview/widget/GridLayoutManager$c;

    .line 94
    .line 95
    .line 96
    move-result-object v2

    .line 97
    goto :goto_0

    .line 98
    :cond_1
    move-object v2, p3

    .line 99
    :goto_0
    iput-object v2, p2, Landroidx/recyclerview/widget/GridLayoutManager;->n0:Landroidx/recyclerview/widget/GridLayoutManager$c;

    .line 100
    .line 101
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;

    .line 102
    .line 103
    .line 104
    move-result-object v2

    .line 105
    invoke-virtual {v2, p2}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$n;)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;

    .line 109
    .line 110
    .line 111
    move-result-object p2

    .line 112
    new-instance v2, Lcom/apple/android/music/common/F0;

    .line 113
    .line 114
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 115
    .line 116
    .line 117
    move-result-object v3

    .line 118
    invoke-direct {v2, v3, p1}, Lcom/apple/android/music/common/F0;-><init>(Landroid/content/Context;I)V

    .line 119
    .line 120
    .line 121
    iput-boolean v1, v2, Lcom/apple/android/music/common/F0;->j:Z

    .line 122
    .line 123
    new-instance v3, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment$c;

    .line 124
    .line 125
    invoke-direct {v3, p0, p1}, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment$c;-><init>(Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;I)V

    .line 126
    .line 127
    .line 128
    iput-object v3, v2, Lcom/apple/android/music/common/F0;->i:Lcom/apple/android/music/common/F0$d;

    .line 129
    .line 130
    new-instance p1, Ljava/util/HashSet;

    .line 131
    .line 132
    invoke-direct {p1}, Ljava/util/HashSet;-><init>()V

    .line 133
    .line 134
    .line 135
    iput-object p1, v2, Lcom/apple/android/music/common/F0;->g:Ljava/util/HashSet;

    .line 136
    .line 137
    invoke-virtual {p2, v2}, Landroidx/recyclerview/widget/RecyclerView;->g(Landroidx/recyclerview/widget/RecyclerView$m;)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 141
    .line 142
    .line 143
    move-result-object p1

    .line 144
    invoke-virtual {p1}, Lcom/apple/android/music/library2/LibraryViewModel;->getTitlesLiveResult()Landroidx/lifecycle/H;

    .line 145
    .line 146
    .line 147
    move-result-object p1

    .line 148
    invoke-virtual {p1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    move-result-object p1

    .line 152
    if-nez p1, :cond_2

    .line 153
    .line 154
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 155
    .line 156
    .line 157
    move-result-object p1

    .line 158
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 159
    .line 160
    .line 161
    move-result-object p2

    .line 162
    invoke-virtual {p2}, Lcom/apple/android/music/library2/LibraryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 163
    .line 164
    .line 165
    move-result-object p2

    .line 166
    invoke-static {p2}, Lcom/apple/android/music/library/model/LibraryStateInterpretor;->generateState(Lcom/apple/android/music/library/model/LibraryState;)Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;

    .line 167
    .line 168
    .line 169
    move-result-object p2

    .line 170
    const-string v2, "generateState(...)"

    .line 171
    .line 172
    invoke-static {p2, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 173
    .line 174
    .line 175
    invoke-virtual {p1, p2}, Lcom/apple/android/music/library2/LibraryViewModel;->notifyModeChanged(Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;)V

    .line 176
    .line 177
    .line 178
    :cond_2
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 179
    .line 180
    .line 181
    move-result-object p1

    .line 182
    if-nez p1, :cond_3

    .line 183
    .line 184
    new-instance p1, LI/q0;

    .line 185
    .line 186
    const/4 p2, 0x3

    .line 187
    invoke-direct {p1, p0, p2}, LI/q0;-><init>(Ljava/lang/Object;I)V

    .line 188
    .line 189
    .line 190
    invoke-interface {p0, p1}, Lcom/apple/android/music/library2/J;->b1(Loi/a;)V

    .line 191
    .line 192
    .line 193
    goto :goto_2

    .line 194
    :cond_3
    invoke-static {}, LF9/o;->t()Z

    .line 195
    .line 196
    .line 197
    move-result p1

    .line 198
    if-eqz p1, :cond_4

    .line 199
    .line 200
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->F()V

    .line 201
    .line 202
    .line 203
    goto :goto_1

    .line 204
    :cond_4
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->Z0()V

    .line 205
    .line 206
    .line 207
    :goto_1
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->u()V

    .line 208
    .line 209
    .line 210
    :goto_2
    iget-object p1, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->x:Lq8/F4;

    .line 211
    .line 212
    if-eqz p1, :cond_9

    .line 213
    .line 214
    new-instance p2, LG8/s;

    .line 215
    .line 216
    const/4 v2, 0x4

    .line 217
    invoke-direct {p2, p0, v2}, LG8/s;-><init>(Ljava/lang/Object;I)V

    .line 218
    .line 219
    .line 220
    iget-object p1, p1, Lq8/F4;->a0:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    .line 221
    .line 222
    invoke-virtual {p1, p2}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setOnRefreshListener(Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout$f;)V

    .line 223
    .line 224
    .line 225
    sget-object p1, Lcom/apple/android/music/utils/StoreListener;->i:Landroidx/lifecycle/MutableLiveData;

    .line 226
    .line 227
    if-eqz p1, :cond_5

    .line 228
    .line 229
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 230
    .line 231
    .line 232
    move-result-object p2

    .line 233
    new-instance v2, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment$setupListeners$3;

    .line 234
    .line 235
    invoke-direct {v2, p0}, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment$setupListeners$3;-><init>(Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;)V

    .line 236
    .line 237
    .line 238
    invoke-virtual {p1, p2, v2}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 239
    .line 240
    .line 241
    :cond_5
    iget-object v4, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->y:Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;

    .line 242
    .line 243
    if-eqz v4, :cond_7

    .line 244
    .line 245
    iget-object p1, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->x:Lq8/F4;

    .line 246
    .line 247
    if-eqz p1, :cond_6

    .line 248
    .line 249
    const/4 p2, 0x3

    .line 250
    invoke-static {p2, v1}, Landroidx/recyclerview/widget/p$d;->n(II)I

    .line 251
    .line 252
    .line 253
    move-result v6

    .line 254
    new-instance v8, Ljava/util/ArrayList;

    .line 255
    .line 256
    const/4 p2, 0x1

    .line 257
    invoke-direct {v8, p2}, Ljava/util/ArrayList;-><init>(I)V

    .line 258
    .line 259
    .line 260
    const-class v7, Lcom/apple/android/music/k0;

    .line 261
    .line 262
    invoke-virtual {v8, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 263
    .line 264
    .line 265
    new-instance v3, Lcom/airbnb/epoxy/F;

    .line 266
    .line 267
    iget-object v5, p1, Lq8/F4;->Z:Lcom/apple/android/music/common/recyclerview/ScrollInterceptingEpoxyRecyclerView;

    .line 268
    .line 269
    invoke-direct/range {v3 .. v8}, Lcom/airbnb/epoxy/F;-><init>(Lcom/airbnb/epoxy/r;Landroidx/recyclerview/widget/RecyclerView;ILjava/lang/Class;Ljava/util/ArrayList;)V

    .line 270
    .line 271
    .line 272
    new-instance p1, Lcom/apple/android/music/library2/s;

    .line 273
    .line 274
    invoke-direct {p1, p0, v4}, Lcom/apple/android/music/library2/s;-><init>(Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;)V

    .line 275
    .line 276
    .line 277
    invoke-virtual {v3, p1}, Lcom/airbnb/epoxy/F;->a(Lde/f;)Landroidx/recyclerview/widget/p;

    .line 278
    .line 279
    .line 280
    move-result-object p1

    .line 281
    invoke-virtual {v4, p1}, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->setItemTouchHelper(Landroidx/recyclerview/widget/p;)V

    .line 282
    .line 283
    .line 284
    goto :goto_3

    .line 285
    :cond_6
    invoke-static {v0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 286
    .line 287
    .line 288
    throw p3

    .line 289
    :cond_7
    :goto_3
    new-instance p1, LK/b0;

    .line 290
    .line 291
    const/4 p2, 0x6

    .line 292
    invoke-direct {p1, p0, p2}, LK/b0;-><init>(Ljava/lang/Object;I)V

    .line 293
    .line 294
    .line 295
    iget-object p2, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->b0:Lcom/apple/android/music/common/B;

    .line 296
    .line 297
    invoke-virtual {p2, p1}, Lcom/apple/android/music/common/B;->b(Loi/l;)V

    .line 298
    .line 299
    .line 300
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->x:Lq8/F4;

    .line 301
    .line 302
    if-eqz p0, :cond_8

    .line 303
    .line 304
    iget-object p0, p0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 305
    .line 306
    const-string p1, "getRoot(...)"

    .line 307
    .line 308
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 309
    .line 310
    .line 311
    return-object p0

    .line 312
    :cond_8
    invoke-static {v0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 313
    .line 314
    .line 315
    throw p3

    .line 316
    :cond_9
    invoke-static {v0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 317
    .line 318
    .line 319
    throw p3

    .line 320
    :cond_a
    invoke-static {v0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 321
    .line 322
    .line 323
    throw p3
.end method

.method public final onDestroyView()V
    .locals 4

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;->onDestroyView()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Lcom/apple/android/music/library2/LibraryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    sget-object v1, Lcom/apple/android/music/library/model/LibraryState;->LIBRARY_EDIT_CATEGORIES:Lcom/apple/android/music/library/model/LibraryState;

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    if-ne v0, v1, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    const/4 v1, 0x1

    .line 22
    invoke-static {v0, v2, v1, v2}, Lcom/apple/android/music/library2/LibraryViewModel;->commitChangesToLibrarySections$default(Lcom/apple/android/music/library2/LibraryViewModel;Ljava/util/List;ILjava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->g:LNj/r0;

    .line 26
    .line 27
    const-string v1, "fragment view destroyed"

    .line 28
    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    invoke-static {v0, v1}, LJ3/I;->a(LNj/r0;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    :cond_1
    iput-object v2, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->g:LNj/r0;

    .line 35
    .line 36
    iget-object v0, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->h:LNj/r0;

    .line 37
    .line 38
    if-eqz v0, :cond_2

    .line 39
    .line 40
    invoke-static {v0, v1}, LJ3/I;->a(LNj/r0;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    :cond_2
    iput-object v2, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->h:LNj/r0;

    .line 44
    .line 45
    iget-object v0, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->j:LNj/r0;

    .line 46
    .line 47
    if-eqz v0, :cond_3

    .line 48
    .line 49
    invoke-static {v0, v1}, LJ3/I;->a(LNj/r0;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    :cond_3
    iput-object v2, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->j:LNj/r0;

    .line 53
    .line 54
    iget-object v0, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->c0:LNj/J0;

    .line 55
    .line 56
    if-eqz v0, :cond_4

    .line 57
    .line 58
    new-instance v3, Ljava/util/concurrent/CancellationException;

    .line 59
    .line 60
    invoke-direct {v3, v1}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v0, v3}, LNj/x0;->Q(Ljava/util/concurrent/CancellationException;)V

    .line 64
    .line 65
    .line 66
    :cond_4
    iput-object v2, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->c0:LNj/J0;

    .line 67
    .line 68
    iget-object v0, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->W:Lcom/apple/android/music/commerce/fragments/Y;

    .line 69
    .line 70
    if-eqz v0, :cond_5

    .line 71
    .line 72
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    invoke-virtual {v1}, Lcom/apple/android/music/library2/LibraryViewModel;->getRecentItemsLiveResult()Landroidx/lifecycle/H;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    invoke-virtual {v1, v0}, Landroidx/lifecycle/H;->removeObserver(Landroidx/lifecycle/K;)V

    .line 81
    .line 82
    .line 83
    :cond_5
    iget-object v0, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->b0:Lcom/apple/android/music/common/B;

    .line 84
    .line 85
    invoke-virtual {v0}, Lcom/apple/android/music/common/B;->a()V

    .line 86
    .line 87
    .line 88
    iget-object v0, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->x:Lq8/F4;

    .line 89
    .line 90
    if-eqz v0, :cond_6

    .line 91
    .line 92
    iget-object v0, v0, Lq8/F4;->Z:Lcom/apple/android/music/common/recyclerview/ScrollInterceptingEpoxyRecyclerView;

    .line 93
    .line 94
    invoke-virtual {v0}, Lcom/airbnb/epoxy/EpoxyRecyclerView;->z0()V

    .line 95
    .line 96
    .line 97
    iput-object v2, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->H:Lcom/airbnb/epoxy/r;

    .line 98
    .line 99
    return-void

    .line 100
    :cond_6
    const-string p0, "binding"

    .line 101
    .line 102
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    throw v2
.end method

.method public final onFragmentChange(Z)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onFragmentChange(Z)V

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->reload()V

    .line 7
    .line 8
    .line 9
    :cond_0
    return-void
.end method

.method public final onFragmentHidden(Z)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;->onFragmentHidden(Z)V

    .line 2
    .line 3
    .line 4
    if-nez p1, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getParentFragmentManager()Landroidx/fragment/app/G;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    const-string p1, "getParentFragmentManager(...)"

    .line 11
    .line 12
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public final onOptionsItemSelected(Landroid/view/MenuItem;)Z
    .locals 2

    .line 1
    const-string v0, "item"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LSb/w;

    .line 7
    .line 8
    const/4 v1, 0x2

    .line 9
    invoke-direct {v0, p0, v1}, LSb/w;-><init>(Ljava/lang/Object;I)V

    .line 10
    .line 11
    .line 12
    invoke-interface {p0, p1, v0}, Lcom/apple/android/music/library2/J;->n0(Landroid/view/MenuItem;Loi/l;)Z

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    return p0
.end method

.method public final onPrepareOptionsMenu(Landroid/view/Menu;)V
    .locals 1

    .line 1
    const-string v0, "menu"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Landroidx/fragment/app/o;->onPrepareOptionsMenu(Landroid/view/Menu;)V

    .line 7
    .line 8
    .line 9
    const p0, 0x7f0a083b

    .line 10
    .line 11
    .line 12
    invoke-interface {p1, p0}, Landroid/view/Menu;->findItem(I)Landroid/view/MenuItem;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    sget-object p1, LQb/a;->a:LQb/a;

    .line 17
    .line 18
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    invoke-static {}, LQb/a;->h()Z

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    if-eqz p1, :cond_0

    .line 26
    .line 27
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    if-eqz p1, :cond_0

    .line 32
    .line 33
    check-cast p1, Lcom/apple/android/medialibrary/library/a;

    .line 34
    .line 35
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    const/4 v0, 0x1

    .line 40
    if-ne p1, v0, :cond_0

    .line 41
    .line 42
    if-eqz p0, :cond_1

    .line 43
    .line 44
    invoke-interface {p0, v0}, Landroid/view/MenuItem;->setVisible(Z)Landroid/view/MenuItem;

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    :cond_0
    if-eqz p0, :cond_1

    .line 49
    .line 50
    const/4 p1, 0x0

    .line 51
    invoke-interface {p0, p1}, Landroid/view/MenuItem;->setVisible(Z)Landroid/view/MenuItem;

    .line 52
    .line 53
    .line 54
    :cond_1
    return-void
.end method

.method public final onRemoveFromLibrarySuccessMLEvent(Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;)V
    .locals 0

    .line 1
    const-string p0, "event"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onRemoveOfflineAvailableSuccessMLEvent(Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;)V
    .locals 2

    .line 1
    const-string v0, "e"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    sget-object v0, Lcom/apple/android/music/library/model/LibraryState;->NORMAL:Lcom/apple/android/music/library/model/LibraryState;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    if-ne p1, v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {p1}, Lcom/apple/android/music/library2/LibraryViewModel;->getCurrentSectionHeaders()Ljava/util/List;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    if-eqz p1, :cond_0

    .line 24
    .line 25
    sget-object v0, Lcom/apple/android/music/library/model/LibrarySections;->DOWNLOADED:Lcom/apple/android/music/library/model/LibrarySections;

    .line 26
    .line 27
    invoke-interface {p1, v0}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    const/4 v0, 0x1

    .line 32
    if-ne p1, v0, :cond_0

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    move v0, v1

    .line 36
    :goto_0
    if-eqz v0, :cond_1

    .line 37
    .line 38
    invoke-interface {p0, v1}, Lcom/apple/android/music/library2/J;->l(Z)V

    .line 39
    .line 40
    .line 41
    :cond_1
    return-void
.end method

.method public onSetOfflineAvailableSuccessMLEvent(Lcom/apple/android/music/medialibrary/events/SetOfflineAvailableSuccessMLEvent;)V
    .locals 2

    .line 1
    const-string v0, "e"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    sget-object v0, Lcom/apple/android/music/library/model/LibraryState;->NORMAL:Lcom/apple/android/music/library/model/LibraryState;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    if-ne p1, v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {p1}, Lcom/apple/android/music/library2/LibraryViewModel;->getCurrentSectionHeaders()Ljava/util/List;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    if-eqz p1, :cond_0

    .line 24
    .line 25
    sget-object v0, Lcom/apple/android/music/library/model/LibrarySections;->DOWNLOADED:Lcom/apple/android/music/library/model/LibrarySections;

    .line 26
    .line 27
    invoke-interface {p1, v0}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    if-nez p1, :cond_0

    .line 32
    .line 33
    const/4 p1, 0x1

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    move p1, v1

    .line 36
    :goto_0
    if-eqz p1, :cond_1

    .line 37
    .line 38
    invoke-interface {p0, v1}, Lcom/apple/android/music/library2/J;->l(Z)V

    .line 39
    .line 40
    .line 41
    :cond_1
    return-void
.end method

.method public final onStop()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onStop()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->S(Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final onSubscriptionStatusUpdateEvent(LI7/b;)V
    .locals 1

    .line 1
    const-string v0, "e"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, LI7/b;->c()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p1}, LI7/b;->a()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->reload()V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    invoke-virtual {p1}, LI7/b;->d()Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-nez v0, :cond_2

    .line 27
    .line 28
    invoke-virtual {p1}, LI7/b;->a()Z

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    if-nez p1, :cond_1

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    return-void

    .line 36
    :cond_2
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->reload()V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public final onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 1

    .line 1
    const-string v0, "view"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2}, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->reload()V

    .line 10
    .line 11
    .line 12
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {p1}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-interface {p1}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->isLoggedIn()Z

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    if-eqz p1, :cond_0

    .line 25
    .line 26
    sget-object p1, LQb/a;->a:LQb/a;

    .line 27
    .line 28
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    .line 30
    .line 31
    invoke-static {}, LQb/a;->h()Z

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    if-eqz p1, :cond_0

    .line 36
    .line 37
    iget-object p1, p0, Lcom/apple/android/music/common/BaseActivityFragment;->pageUrl:Ljava/lang/String;

    .line 38
    .line 39
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onPageContentReady(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    :cond_0
    return-void
.end method

.method public final p0()LNj/r0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->g:LNj/r0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final refreshViews()V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->l:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    iput-boolean v0, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->l:Z

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    const-string v1, "LF_NetworkEvent"

    .line 10
    .line 11
    const-string v2, "recoverLibraryFromStateError: "

    .line 12
    .line 13
    invoke-static {v1, v2, v0}, Ldc/c;->d(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 14
    .line 15
    .line 16
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->B0()V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public final reload()V
    .locals 13

    .line 1
    invoke-static {}, LA/b;->g()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const-string v7, "binding"

    .line 6
    .line 7
    const/4 v8, 0x0

    .line 8
    if-eqz v0, :cond_2

    .line 9
    .line 10
    sget-object v0, LQb/a;->a:LQb/a;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    invoke-static {}, LQb/a;->h()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_2

    .line 20
    .line 21
    iget-object v0, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->H:Lcom/airbnb/epoxy/r;

    .line 22
    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    instance-of v0, v0, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;

    .line 26
    .line 27
    if-nez v0, :cond_1

    .line 28
    .line 29
    iget-object v0, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->x:Lq8/F4;

    .line 30
    .line 31
    if-eqz v0, :cond_0

    .line 32
    .line 33
    iget-object v0, v0, Lq8/F4;->Z:Lcom/apple/android/music/common/recyclerview/ScrollInterceptingEpoxyRecyclerView;

    .line 34
    .line 35
    invoke-virtual {v0}, Lcom/airbnb/epoxy/EpoxyRecyclerView;->z0()V

    .line 36
    .line 37
    .line 38
    iput-object v8, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->H:Lcom/airbnb/epoxy/r;

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    invoke-static {v7}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    throw v8

    .line 45
    :cond_1
    :goto_0
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    if-eqz v0, :cond_4

    .line 50
    .line 51
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 52
    .line 53
    iget-object v0, v0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 54
    .line 55
    const-string v1, "state(...)"

    .line 56
    .line 57
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    invoke-interface {p0, v0}, Lcom/apple/android/music/library2/J;->I0(Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;)Z

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    if-nez v0, :cond_4

    .line 65
    .line 66
    const/4 v0, 0x1

    .line 67
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->showLoader(Z)V

    .line 68
    .line 69
    .line 70
    return-void

    .line 71
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->x:Lq8/F4;

    .line 72
    .line 73
    if-eqz v0, :cond_6

    .line 74
    .line 75
    iget-object v0, v0, Lq8/F4;->a0:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    .line 76
    .line 77
    const/4 v1, 0x0

    .line 78
    invoke-virtual {v0, v1}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setRefreshing(Z)V

    .line 79
    .line 80
    .line 81
    iget-object v0, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->x:Lq8/F4;

    .line 82
    .line 83
    if-eqz v0, :cond_5

    .line 84
    .line 85
    iget-object v0, v0, Lq8/F4;->a0:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    .line 86
    .line 87
    invoke-virtual {v0, v1}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setEnabled(Z)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->removeErrorPage()V

    .line 91
    .line 92
    .line 93
    iget-object v0, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->H:Lcom/airbnb/epoxy/r;

    .line 94
    .line 95
    instance-of v0, v0, Lcom/apple/android/music/library2/LibraryUpsellEpoxyController;

    .line 96
    .line 97
    if-nez v0, :cond_4

    .line 98
    .line 99
    new-instance v9, Lcom/apple/android/music/library2/LibraryUpsellEpoxyController;

    .line 100
    .line 101
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 102
    .line 103
    .line 104
    move-result-object v10

    .line 105
    const-string v0, "requireContext(...)"

    .line 106
    .line 107
    invoke-static {v10, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    iget-object v0, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->L:Landroidx/lifecycle/d0;

    .line 111
    .line 112
    invoke-virtual {v0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    move-object v11, v0

    .line 117
    check-cast v11, Lcom/apple/android/music/common/ActivityViewModel;

    .line 118
    .line 119
    new-instance v0, Lcom/apple/android/music/library2/t;

    .line 120
    .line 121
    const-string v5, "canLoadContent()Z"

    .line 122
    .line 123
    const/4 v6, 0x0

    .line 124
    const/4 v1, 0x0

    .line 125
    const-class v3, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;

    .line 126
    .line 127
    const-string v4, "canLoadContent"

    .line 128
    .line 129
    move-object v2, p0

    .line 130
    invoke-direct/range {v0 .. v6}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 131
    .line 132
    .line 133
    move-object v12, v0

    .line 134
    new-instance v0, Lcom/apple/android/music/library2/u;

    .line 135
    .line 136
    const-string v5, "showNetworkErrorPage()V"

    .line 137
    .line 138
    const/4 v6, 0x0

    .line 139
    const/4 v1, 0x0

    .line 140
    const-class v3, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;

    .line 141
    .line 142
    const-string v4, "showNetworkErrorPage"

    .line 143
    .line 144
    move-object v2, p0

    .line 145
    invoke-direct/range {v0 .. v6}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 146
    .line 147
    .line 148
    invoke-direct {v9, v10, v11, v12, v0}, Lcom/apple/android/music/library2/LibraryUpsellEpoxyController;-><init>(Landroid/content/Context;Lcom/apple/android/music/viewmodel/c;Loi/a;Loi/a;)V

    .line 149
    .line 150
    .line 151
    iget-object v0, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->x:Lq8/F4;

    .line 152
    .line 153
    if-eqz v0, :cond_3

    .line 154
    .line 155
    iget-object v0, v0, Lq8/F4;->Z:Lcom/apple/android/music/common/recyclerview/ScrollInterceptingEpoxyRecyclerView;

    .line 156
    .line 157
    invoke-virtual {v0, v9}, Lcom/airbnb/epoxy/EpoxyRecyclerView;->setController(Lcom/airbnb/epoxy/r;)V

    .line 158
    .line 159
    .line 160
    invoke-virtual {v9}, Lcom/airbnb/epoxy/r;->requestModelBuild()V

    .line 161
    .line 162
    .line 163
    iput-object v9, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->H:Lcom/airbnb/epoxy/r;

    .line 164
    .line 165
    return-void

    .line 166
    :cond_3
    invoke-static {v7}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 167
    .line 168
    .line 169
    throw v8

    .line 170
    :cond_4
    return-void

    .line 171
    :cond_5
    invoke-static {v7}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    throw v8

    .line 175
    :cond_6
    invoke-static {v7}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 176
    .line 177
    .line 178
    throw v8
.end method

.method public final reloadFromFavoriteUpdateEvent(Lcom/apple/android/music/common/v0;)V
    .locals 1

    .line 1
    const-string v0, "newFavoriteStateItem"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->A1()V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p1}, Lcom/apple/android/music/library2/LibraryViewModel;->forceNextLibraryRecentsRequery()V

    .line 14
    .line 15
    .line 16
    const/4 p1, 0x0

    .line 17
    invoke-interface {p0, p1}, Lcom/apple/android/music/library2/J;->l(Z)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final shouldListenToDownloadState()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final showLoader(Z)V
    .locals 3

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->H:Lcom/airbnb/epoxy/r;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->y:Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;

    .line 6
    .line 7
    if-ne v0, v1, :cond_1

    .line 8
    .line 9
    if-eqz v1, :cond_1

    .line 10
    .line 11
    invoke-virtual {v1}, Lcom/airbnb/epoxy/r;->getAdapter()Lcom/airbnb/epoxy/s;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    iget v0, v0, Lcom/airbnb/epoxy/s;->l:I

    .line 18
    .line 19
    if-lez v0, :cond_1

    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->Z:LNj/J0;

    .line 23
    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    new-instance v1, Ljava/util/concurrent/CancellationException;

    .line 27
    .line 28
    const-string v2, "Loader is explicitly dismissed; cancel the Library page content wait task."

    .line 29
    .line 30
    invoke-direct {v1, v2}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, v1}, LNj/x0;->Q(Ljava/util/concurrent/CancellationException;)V

    .line 34
    .line 35
    .line 36
    :cond_1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;->showLoader(Z)V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public final u1()V
    .locals 0

    .line 1
    return-void
.end method

.method public x1()Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;
    .locals 6

    .line 1
    new-instance v0, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireActivity()Landroidx/fragment/app/t;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const-string v2, "requireActivity(...)"

    .line 8
    .line 9
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    const-string v3, "getViewLifecycleOwner(...)"

    .line 17
    .line 18
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->y1()Lcom/apple/android/music/common/banner/ActionBannerViewModel;

    .line 26
    .line 27
    .line 28
    move-result-object v4

    .line 29
    move-object v5, p0

    .line 30
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;-><init>(Le/i;Landroidx/lifecycle/C;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/common/banner/ActionBannerViewModel;LN8/q;)V

    .line 31
    .line 32
    .line 33
    return-object v0
.end method

.method public final y()LNj/r0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->c0:LNj/J0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final y1()Lcom/apple/android/music/common/banner/ActionBannerViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->M:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/common/banner/ActionBannerViewModel;

    .line 8
    .line 9
    return-object p0
.end method

.method public final z1()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->a0:LNj/J0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v1, Ljava/util/concurrent/CancellationException;

    .line 6
    .line 7
    const-string v2, "Refresh loading spinner is explicitly dismissed; cancel the Library page refresh wait task."

    .line 8
    .line 9
    invoke-direct {v1, v2}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, LNj/x0;->Q(Ljava/util/concurrent/CancellationException;)V

    .line 13
    .line 14
    .line 15
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->x:Lq8/F4;

    .line 16
    .line 17
    if-eqz p0, :cond_1

    .line 18
    .line 19
    iget-object p0, p0, Lq8/F4;->a0:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    invoke-virtual {p0, v0}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setRefreshing(Z)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_1
    const-string p0, "binding"

    .line 27
    .line 28
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const/4 p0, 0x0

    .line 32
    throw p0
.end method
