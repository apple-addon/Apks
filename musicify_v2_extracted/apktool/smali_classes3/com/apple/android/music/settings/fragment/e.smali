.class public Lcom/apple/android/music/settings/fragment/e;
.super Lcom/apple/android/music/common/BaseActivityFragment;
.source "MusicApp"

# interfaces
.implements Lo/b$a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/settings/fragment/e$c;
    }
.end annotation

.annotation runtime Ljava/lang/Deprecated;
.end annotation


# static fields
.field public static final synthetic Q:I


# instance fields
.field public H:Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;

.field public L:Lcom/apple/android/music/settings/viewmodel/ManageDownloadedContentSessionViewModel;

.field public M:LHh/f;

.field public a:I

.field public b:J

.field public c:Ljava/lang/String;

.field public d:Lcom/apple/android/music/library/model/LibraryQueryHelper;

.field public e:Landroidx/recyclerview/widget/RecyclerView;

.field public f:LJa/a;

.field public g:LKa/c;

.field public h:Lcom/apple/android/music/common/views/Loader;

.field public j:Lo/b;

.field public k:Z

.field public l:Landroid/os/HandlerThread;

.field public x:Landroid/os/Handler;

.field public y:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/common/BaseActivityFragment;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/apple/android/music/settings/fragment/e;->a:I

    .line 6
    .line 7
    const-wide/16 v0, 0x0

    .line 8
    .line 9
    iput-wide v0, p0, Lcom/apple/android/music/settings/fragment/e;->b:J

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-object v0, p0, Lcom/apple/android/music/settings/fragment/e;->M:LHh/f;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final G(Lo/b;Landroidx/appcompat/view/menu/f;)Z
    .locals 0

    .line 1
    invoke-virtual {p1}, Lo/b;->f()Landroid/view/MenuInflater;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const p1, 0x7f0f0008

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, p1, p2}, Landroid/view/MenuInflater;->inflate(ILandroid/view/Menu;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x1

    .line 12
    return p0
.end method

.method public final M(Lo/b;)V
    .locals 1

    .line 1
    const/4 p1, 0x0

    .line 2
    iput-object p1, p0, Lcom/apple/android/music/settings/fragment/e;->j:Lo/b;

    .line 3
    .line 4
    iget-object p1, p0, Lcom/apple/android/music/settings/fragment/e;->H:Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;

    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-virtual {p1, v0}, Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;->setSelectedItemCount(I)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lcom/apple/android/music/settings/fragment/e;->f:LJa/a;

    .line 11
    .line 12
    iget-object p1, p1, LJa/a;->s:Ljava/util/HashSet;

    .line 13
    .line 14
    invoke-virtual {p1}, Ljava/util/HashSet;->clear()V

    .line 15
    .line 16
    .line 17
    iget-object p1, p0, Lcom/apple/android/music/settings/fragment/e;->e:Landroidx/recyclerview/widget/RecyclerView;

    .line 18
    .line 19
    new-instance v0, Lcom/apple/android/music/settings/fragment/e$b;

    .line 20
    .line 21
    invoke-direct {v0, p0}, Lcom/apple/android/music/settings/fragment/e$b;-><init>(Lcom/apple/android/music/settings/fragment/e;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public final getLoader()Lcom/apple/android/music/common/views/Loader;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings/fragment/e;->h:Lcom/apple/android/music/common/views/Loader;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getOptionsMenuLayout()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings/fragment/e;->H:Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;->isEditMode()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    const p0, 0x7f0f0017

    .line 10
    .line 11
    .line 12
    return p0

    .line 13
    :cond_0
    const p0, 0x7f0f000f

    .line 14
    .line 15
    .line 16
    return p0
.end method

.method public final onActivityResult(IILandroid/content/Intent;)V
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p1, v0, :cond_0

    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    if-ne p2, v0, :cond_0

    .line 6
    .line 7
    const-string v0, "result"

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-virtual {p3, v0, v1}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    iput-boolean v0, p0, Lcom/apple/android/music/settings/fragment/e;->k:Z

    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    iget-object v0, p0, Lcom/apple/android/music/settings/fragment/e;->g:LKa/c;

    .line 19
    .line 20
    invoke-virtual {v0}, LKa/c;->release()V

    .line 21
    .line 22
    .line 23
    new-instance v0, LKa/c;

    .line 24
    .line 25
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    iget v2, p0, Lcom/apple/android/music/settings/fragment/e;->a:I

    .line 30
    .line 31
    invoke-direct {v0, v1, v2}, LKa/c;-><init>(Landroid/content/Context;I)V

    .line 32
    .line 33
    .line 34
    iput-object v0, p0, Lcom/apple/android/music/settings/fragment/e;->g:LKa/c;

    .line 35
    .line 36
    invoke-virtual {p0}, Lcom/apple/android/music/settings/fragment/e;->v1()V

    .line 37
    .line 38
    .line 39
    :cond_0
    invoke-super {p0, p1, p2, p3}, Landroidx/fragment/app/o;->onActivityResult(IILandroid/content/Intent;)V

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method public final onBackPressed()Z
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/settings/fragment/e;->H:Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;->isEditMode()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    const/4 v2, 0x0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/settings/fragment/e;->H:Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;

    .line 12
    .line 13
    invoke-virtual {v0, v2}, Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;->setEditMode(Z)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/apple/android/music/settings/fragment/e;->f:LJa/a;

    .line 17
    .line 18
    iget-object v2, p0, Lcom/apple/android/music/settings/fragment/e;->H:Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;

    .line 19
    .line 20
    invoke-virtual {v2}, Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;->isEditMode()Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    invoke-virtual {v0, v2}, LZ6/d;->B(Z)V

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, Lcom/apple/android/music/settings/fragment/e;->f:LJa/a;

    .line 28
    .line 29
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$f;->g()V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    invoke-virtual {p0}, Landroid/app/Activity;->invalidateOptionsMenu()V

    .line 37
    .line 38
    .line 39
    return v1

    .line 40
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/settings/fragment/e;->h:Lcom/apple/android/music/common/views/Loader;

    .line 41
    .line 42
    invoke-virtual {v0}, Lcom/apple/android/music/common/views/Loader;->isShown()Z

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    if-eqz v0, :cond_1

    .line 47
    .line 48
    return v1

    .line 49
    :cond_1
    iget v0, p0, Lcom/apple/android/music/settings/fragment/e;->a:I

    .line 50
    .line 51
    if-eqz v0, :cond_2

    .line 52
    .line 53
    iget-boolean v0, p0, Lcom/apple/android/music/settings/fragment/e;->k:Z

    .line 54
    .line 55
    if-eqz v0, :cond_2

    .line 56
    .line 57
    iget-object v0, p0, Lcom/apple/android/music/settings/fragment/e;->L:Lcom/apple/android/music/settings/viewmodel/ManageDownloadedContentSessionViewModel;

    .line 58
    .line 59
    iget-object p0, p0, Lcom/apple/android/music/settings/fragment/e;->H:Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;

    .line 60
    .line 61
    iget-wide v3, p0, Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;->parentContentId:J

    .line 62
    .line 63
    invoke-virtual {v0, v3, v4}, Lcom/apple/android/music/settings/viewmodel/ManageDownloadedContentSessionViewModel;->addItemNeedRequery(J)V

    .line 64
    .line 65
    .line 66
    :cond_2
    return v2
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 5

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x1

    .line 5
    invoke-virtual {p0, p1}, Landroidx/fragment/app/o;->setHasOptionsMenu(Z)V

    .line 6
    .line 7
    .line 8
    invoke-interface {p0}, Landroidx/lifecycle/g0;->getViewModelStore()Landroidx/lifecycle/f0;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-interface {p0}, Landroidx/lifecycle/q;->getDefaultViewModelProviderFactory()Landroidx/lifecycle/e0$c;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-interface {p0}, Landroidx/lifecycle/q;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    const-string v2, "store"

    .line 21
    .line 22
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    const-string v2, "factory"

    .line 26
    .line 27
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    const-string v3, "defaultCreationExtras"

    .line 31
    .line 32
    invoke-static {v1, v3, p1, v0, v1}, LB3/b;->b(Ls3/a;Ljava/lang/String;Landroidx/lifecycle/f0;Landroidx/lifecycle/e0$c;Ls3/a;)Lu3/d;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    const-class v0, Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;

    .line 37
    .line 38
    invoke-static {v0}, Lni/a;->k(Ljava/lang/Class;)Lvi/d;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-interface {v0}, Lvi/d;->h()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    const-string v3, "Local and anonymous classes can not be ViewModels"

    .line 47
    .line 48
    if-eqz v1, :cond_1

    .line 49
    .line 50
    const-string v4, "androidx.lifecycle.ViewModelProvider.DefaultKey:"

    .line 51
    .line 52
    invoke-virtual {v4, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    invoke-virtual {p1, v1, v0}, Lu3/d;->a(Ljava/lang/String;Lvi/d;)Landroidx/lifecycle/b0;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    check-cast p1, Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;

    .line 61
    .line 62
    iput-object p1, p0, Lcom/apple/android/music/settings/fragment/e;->H:Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;

    .line 63
    .line 64
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    const-string v0, "owner"

    .line 69
    .line 70
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {p1}, Le/i;->getViewModelStore()Landroidx/lifecycle/f0;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    invoke-virtual {p1}, Le/i;->getDefaultViewModelProviderFactory()Landroidx/lifecycle/e0$c;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    invoke-virtual {p1}, Le/i;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    invoke-static {v1, v2, v0, v1, p1}, LC3/k;->c(Landroidx/lifecycle/e0$c;Ljava/lang/String;Landroidx/lifecycle/f0;Landroidx/lifecycle/e0$c;Ls3/a;)Lu3/d;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    const-class v0, Lcom/apple/android/music/settings/viewmodel/ManageDownloadedContentSessionViewModel;

    .line 90
    .line 91
    invoke-static {v0}, Lni/a;->k(Ljava/lang/Class;)Lvi/d;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    invoke-interface {v0}, Lvi/d;->h()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    if-eqz v1, :cond_0

    .line 100
    .line 101
    invoke-virtual {v4, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    invoke-virtual {p1, v1, v0}, Lu3/d;->a(Ljava/lang/String;Lvi/d;)Landroidx/lifecycle/b0;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    check-cast p1, Lcom/apple/android/music/settings/viewmodel/ManageDownloadedContentSessionViewModel;

    .line 110
    .line 111
    iput-object p1, p0, Lcom/apple/android/music/settings/fragment/e;->L:Lcom/apple/android/music/settings/viewmodel/ManageDownloadedContentSessionViewModel;

    .line 112
    .line 113
    iget-object p0, p0, Lcom/apple/android/music/settings/fragment/e;->H:Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;

    .line 114
    .line 115
    invoke-virtual {p1, p0}, Lcom/apple/android/music/settings/viewmodel/ManageDownloadedContentSessionViewModel;->tryStartSession(Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;)V

    .line 116
    .line 117
    .line 118
    return-void

    .line 119
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 120
    .line 121
    invoke-direct {p0, v3}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    throw p0

    .line 125
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 126
    .line 127
    invoke-direct {p0, v3}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    throw p0
.end method

.method public final onCreateOptionsMenu(Landroid/view/Menu;Landroid/view/MenuInflater;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v0, v0, Lcom/apple/android/music/settings/activity/ManageDownloadedContentActivity;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-super {p0, p1, p2}, Lcom/apple/android/music/common/BaseActivityFragment;->onCreateOptionsMenu(Landroid/view/Menu;Landroid/view/MenuInflater;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    const p2, 0x7f0a076e

    .line 13
    .line 14
    .line 15
    invoke-interface {p1, p2}, Landroid/view/Menu;->findItem(I)Landroid/view/MenuItem;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    if-eqz p1, :cond_1

    .line 20
    .line 21
    invoke-interface {p1}, Landroid/view/MenuItem;->getActionView()Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    if-eqz p2, :cond_1

    .line 26
    .line 27
    invoke-interface {p1}, Landroid/view/MenuItem;->getActionView()Landroid/view/View;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    new-instance p2, Lcom/apple/android/music/settings/fragment/e$a;

    .line 32
    .line 33
    invoke-direct {p2, p0}, Lcom/apple/android/music/settings/fragment/e$a;-><init>(Lcom/apple/android/music/settings/fragment/e;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 37
    .line 38
    .line 39
    :cond_1
    return-void
.end method

.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 10

    .line 1
    invoke-super {p0, p1, p2, p3}, Lcom/apple/android/music/common/BaseActivityFragment;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;

    .line 2
    .line 3
    .line 4
    const v0, 0x7f0d024a

    .line 5
    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-virtual {p1, v0, p2, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    const p2, 0x7f0a02b2

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    check-cast p2, Landroidx/recyclerview/widget/RecyclerView;

    .line 20
    .line 21
    iput-object p2, p0, Lcom/apple/android/music/settings/fragment/e;->e:Landroidx/recyclerview/widget/RecyclerView;

    .line 22
    .line 23
    new-instance p2, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 24
    .line 25
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 26
    .line 27
    .line 28
    const/4 v0, 0x1

    .line 29
    invoke-direct {p2, v0}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(I)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p2, v0}, Landroidx/recyclerview/widget/LinearLayoutManager;->v1(I)V

    .line 33
    .line 34
    .line 35
    iget-object v2, p0, Lcom/apple/android/music/settings/fragment/e;->e:Landroidx/recyclerview/widget/RecyclerView;

    .line 36
    .line 37
    invoke-virtual {v2, p2}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$n;)V

    .line 38
    .line 39
    .line 40
    const-string p2, "titleOfPage"

    .line 41
    .line 42
    const-string v2, "intent_key_content_type"

    .line 43
    .line 44
    const-wide/16 v3, 0x0

    .line 45
    .line 46
    const-string v5, "medialibrary_pid"

    .line 47
    .line 48
    const-string v6, "parent_pid"

    .line 49
    .line 50
    if-nez p3, :cond_0

    .line 51
    .line 52
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 53
    .line 54
    .line 55
    move-result-object p3

    .line 56
    if-eqz p3, :cond_1

    .line 57
    .line 58
    iget-object v7, p0, Lcom/apple/android/music/settings/fragment/e;->H:Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;

    .line 59
    .line 60
    invoke-virtual {p3, v6}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 61
    .line 62
    .line 63
    move-result-wide v8

    .line 64
    iput-wide v8, v7, Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;->parentContentId:J

    .line 65
    .line 66
    invoke-virtual {p3, v5, v3, v4}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;J)J

    .line 67
    .line 68
    .line 69
    move-result-wide v3

    .line 70
    iput-wide v3, p0, Lcom/apple/android/music/settings/fragment/e;->b:J

    .line 71
    .line 72
    invoke-virtual {p3, v2, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 73
    .line 74
    .line 75
    move-result v2

    .line 76
    iput v2, p0, Lcom/apple/android/music/settings/fragment/e;->a:I

    .line 77
    .line 78
    invoke-virtual {p3, p2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object p2

    .line 82
    iput-object p2, p0, Lcom/apple/android/music/settings/fragment/e;->c:Ljava/lang/String;

    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_0
    iget-object v7, p0, Lcom/apple/android/music/settings/fragment/e;->H:Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;

    .line 86
    .line 87
    invoke-virtual {p3, v6}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 88
    .line 89
    .line 90
    move-result-wide v8

    .line 91
    iput-wide v8, v7, Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;->parentContentId:J

    .line 92
    .line 93
    invoke-virtual {p3, v5, v3, v4}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;J)J

    .line 94
    .line 95
    .line 96
    move-result-wide v3

    .line 97
    iput-wide v3, p0, Lcom/apple/android/music/settings/fragment/e;->b:J

    .line 98
    .line 99
    invoke-virtual {p3, v2, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 100
    .line 101
    .line 102
    move-result v2

    .line 103
    iput v2, p0, Lcom/apple/android/music/settings/fragment/e;->a:I

    .line 104
    .line 105
    invoke-virtual {p3, p2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object p2

    .line 109
    iput-object p2, p0, Lcom/apple/android/music/settings/fragment/e;->c:Ljava/lang/String;

    .line 110
    .line 111
    const-string p2, "CHECKED_POSITIONS"

    .line 112
    .line 113
    invoke-virtual {p3, p2}, Landroid/os/Bundle;->getIntegerArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 114
    .line 115
    .line 116
    move-result-object p2

    .line 117
    iput-object p2, p0, Lcom/apple/android/music/settings/fragment/e;->y:Ljava/util/ArrayList;

    .line 118
    .line 119
    :cond_1
    :goto_0
    invoke-static {}, LF9/o;->t()Z

    .line 120
    .line 121
    .line 122
    move-result p2

    .line 123
    if-nez p2, :cond_2

    .line 124
    .line 125
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->finish()V

    .line 126
    .line 127
    .line 128
    return-object p1

    .line 129
    :cond_2
    const p2, 0x7f0a040b

    .line 130
    .line 131
    .line 132
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 133
    .line 134
    .line 135
    move-result-object p2

    .line 136
    check-cast p2, Lcom/apple/android/music/common/views/Loader;

    .line 137
    .line 138
    iput-object p2, p0, Lcom/apple/android/music/settings/fragment/e;->h:Lcom/apple/android/music/common/views/Loader;

    .line 139
    .line 140
    invoke-virtual {p2, v1}, Lcom/apple/android/music/common/views/Loader;->setBackgroundColor(I)V

    .line 141
    .line 142
    .line 143
    new-instance p2, Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 144
    .line 145
    invoke-direct {p2, v0, v1}, Lcom/apple/android/music/library/model/LibraryQueryHelper;-><init>(ZZ)V

    .line 146
    .line 147
    .line 148
    iput-object p2, p0, Lcom/apple/android/music/settings/fragment/e;->d:Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 149
    .line 150
    new-instance p2, LKa/c;

    .line 151
    .line 152
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 153
    .line 154
    .line 155
    move-result-object p3

    .line 156
    iget v0, p0, Lcom/apple/android/music/settings/fragment/e;->a:I

    .line 157
    .line 158
    invoke-direct {p2, p3, v0}, LKa/c;-><init>(Landroid/content/Context;I)V

    .line 159
    .line 160
    .line 161
    iput-object p2, p0, Lcom/apple/android/music/settings/fragment/e;->g:LKa/c;

    .line 162
    .line 163
    new-instance p2, Landroid/os/HandlerThread;

    .line 164
    .line 165
    const-string p3, "deleteLocalFiles"

    .line 166
    .line 167
    invoke-direct {p2, p3}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;)V

    .line 168
    .line 169
    .line 170
    iput-object p2, p0, Lcom/apple/android/music/settings/fragment/e;->l:Landroid/os/HandlerThread;

    .line 171
    .line 172
    invoke-virtual {p2}, Ljava/lang/Thread;->start()V

    .line 173
    .line 174
    .line 175
    new-instance p2, Landroid/os/Handler;

    .line 176
    .line 177
    iget-object p3, p0, Lcom/apple/android/music/settings/fragment/e;->l:Landroid/os/HandlerThread;

    .line 178
    .line 179
    invoke-virtual {p3}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    .line 180
    .line 181
    .line 182
    move-result-object p3

    .line 183
    invoke-direct {p2, p3}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 184
    .line 185
    .line 186
    iput-object p2, p0, Lcom/apple/android/music/settings/fragment/e;->x:Landroid/os/Handler;

    .line 187
    .line 188
    invoke-virtual {p0}, Lcom/apple/android/music/settings/fragment/e;->v1()V

    .line 189
    .line 190
    .line 191
    return-object p1
.end method

.method public final onDestroy()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onDestroy()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/settings/fragment/e;->M:LHh/f;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, LHh/f;->e()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    iget-object v0, p0, Lcom/apple/android/music/settings/fragment/e;->M:LHh/f;

    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    invoke-static {v0}, LEh/b;->a(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/settings/fragment/e;->g:LKa/c;

    .line 23
    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    invoke-virtual {v0}, LKa/c;->release()V

    .line 27
    .line 28
    .line 29
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/settings/fragment/e;->l:Landroid/os/HandlerThread;

    .line 30
    .line 31
    if-eqz v0, :cond_2

    .line 32
    .line 33
    invoke-virtual {v0}, Landroid/os/HandlerThread;->quit()Z

    .line 34
    .line 35
    .line 36
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/settings/fragment/e;->L:Lcom/apple/android/music/settings/viewmodel/ManageDownloadedContentSessionViewModel;

    .line 37
    .line 38
    iget-object p0, p0, Lcom/apple/android/music/settings/fragment/e;->H:Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;

    .line 39
    .line 40
    invoke-virtual {v0, p0}, Lcom/apple/android/music/settings/viewmodel/ManageDownloadedContentSessionViewModel;->tryEndSession(Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;)V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public final onHiddenChanged(Z)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onHiddenChanged(Z)V

    .line 2
    .line 3
    .line 4
    if-nez p1, :cond_0

    .line 5
    .line 6
    iget-object p1, p0, Lcom/apple/android/music/settings/fragment/e;->L:Lcom/apple/android/music/settings/viewmodel/ManageDownloadedContentSessionViewModel;

    .line 7
    .line 8
    iget-wide v0, p0, Lcom/apple/android/music/settings/fragment/e;->b:J

    .line 9
    .line 10
    invoke-virtual {p1, v0, v1}, Lcom/apple/android/music/settings/viewmodel/ManageDownloadedContentSessionViewModel;->itemNeedRequery(J)Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    iput-boolean p1, p0, Lcom/apple/android/music/settings/fragment/e;->k:Z

    .line 15
    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    iget-object p1, p0, Lcom/apple/android/music/settings/fragment/e;->L:Lcom/apple/android/music/settings/viewmodel/ManageDownloadedContentSessionViewModel;

    .line 19
    .line 20
    iget-wide v0, p0, Lcom/apple/android/music/settings/fragment/e;->b:J

    .line 21
    .line 22
    invoke-virtual {p1, v0, v1}, Lcom/apple/android/music/settings/viewmodel/ManageDownloadedContentSessionViewModel;->removeItemNeedRequery(J)V

    .line 23
    .line 24
    .line 25
    iget-object p1, p0, Lcom/apple/android/music/settings/fragment/e;->g:LKa/c;

    .line 26
    .line 27
    invoke-virtual {p1}, LKa/c;->release()V

    .line 28
    .line 29
    .line 30
    new-instance p1, LKa/c;

    .line 31
    .line 32
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    iget v1, p0, Lcom/apple/android/music/settings/fragment/e;->a:I

    .line 37
    .line 38
    invoke-direct {p1, v0, v1}, LKa/c;-><init>(Landroid/content/Context;I)V

    .line 39
    .line 40
    .line 41
    iput-object p1, p0, Lcom/apple/android/music/settings/fragment/e;->g:LKa/c;

    .line 42
    .line 43
    invoke-virtual {p0}, Lcom/apple/android/music/settings/fragment/e;->v1()V

    .line 44
    .line 45
    .line 46
    :cond_0
    return-void
.end method

.method public final onOptionsItemSelected(Landroid/view/MenuItem;)Z
    .locals 4

    .line 1
    invoke-interface {p1}, Landroid/view/MenuItem;->getItemId()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const v1, 0x7f0a076e

    .line 6
    .line 7
    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/apple/android/music/settings/fragment/e;->r1()V

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-interface {p1}, Landroid/view/MenuItem;->getItemId()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    const v1, 0x7f0a0774

    .line 19
    .line 20
    .line 21
    if-ne v0, v1, :cond_2

    .line 22
    .line 23
    iget-object v0, p0, Lcom/apple/android/music/settings/fragment/e;->H:Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;

    .line 24
    .line 25
    const/4 v1, 0x0

    .line 26
    invoke-virtual {v0, v1}, Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;->setEditMode(Z)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    instance-of v0, v0, Lcom/apple/android/music/settings/activity/ManageDownloadedContentActivity;

    .line 34
    .line 35
    if-eqz v0, :cond_1

    .line 36
    .line 37
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    check-cast v0, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 42
    .line 43
    invoke-virtual {v0}, Lk/d;->P()Lk/a;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    const v3, 0x7f140778

    .line 52
    .line 53
    .line 54
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    invoke-virtual {v0, v2}, Lk/a;->r(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/settings/fragment/e;->j:Lo/b;

    .line 62
    .line 63
    if-eqz v0, :cond_2

    .line 64
    .line 65
    iget-object v0, p0, Lcom/apple/android/music/settings/fragment/e;->H:Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;

    .line 66
    .line 67
    invoke-virtual {v0, v1}, Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;->setSelectAll(Z)V

    .line 68
    .line 69
    .line 70
    iget-object v0, p0, Lcom/apple/android/music/settings/fragment/e;->j:Lo/b;

    .line 71
    .line 72
    invoke-virtual {v0}, Lo/b;->c()V

    .line 73
    .line 74
    .line 75
    const/4 v0, 0x0

    .line 76
    iput-object v0, p0, Lcom/apple/android/music/settings/fragment/e;->j:Lo/b;

    .line 77
    .line 78
    :cond_2
    :goto_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    invoke-virtual {v0}, Landroid/app/Activity;->invalidateOptionsMenu()V

    .line 83
    .line 84
    .line 85
    iget-object v0, p0, Lcom/apple/android/music/settings/fragment/e;->f:LJa/a;

    .line 86
    .line 87
    if-eqz v0, :cond_3

    .line 88
    .line 89
    iget-object v1, p0, Lcom/apple/android/music/settings/fragment/e;->H:Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;

    .line 90
    .line 91
    invoke-virtual {v1}, Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;->isEditMode()Z

    .line 92
    .line 93
    .line 94
    move-result v1

    .line 95
    invoke-virtual {v0, v1}, LZ6/d;->B(Z)V

    .line 96
    .line 97
    .line 98
    :cond_3
    invoke-super {p0, p1}, Landroidx/fragment/app/o;->onOptionsItemSelected(Landroid/view/MenuItem;)Z

    .line 99
    .line 100
    .line 101
    move-result p0

    .line 102
    return p0
.end method

.method public final onPrepareOptionsMenu(Landroid/view/Menu;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/o;->onPrepareOptionsMenu(Landroid/view/Menu;)V

    .line 2
    .line 3
    .line 4
    const p0, 0x7f0a076e

    .line 5
    .line 6
    .line 7
    invoke-interface {p1, p0}, Landroid/view/Menu;->findItem(I)Landroid/view/MenuItem;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    invoke-interface {p0}, Landroid/view/MenuItem;->getActionView()Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    invoke-interface {p0}, Landroid/view/MenuItem;->getActionView()Landroid/view/View;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    check-cast p1, Lcom/apple/android/music/common/views/CustomTextView;

    .line 24
    .line 25
    invoke-interface {p0}, Landroid/view/MenuItem;->getTitle()Ljava/lang/CharSequence;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    invoke-virtual {p1, p0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 30
    .line 31
    .line 32
    :cond_0
    return-void
.end method

.method public final onSaveInstanceState(Landroid/os/Bundle;)V
    .locals 3

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onSaveInstanceState(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const-string v0, "medialibrary_pid"

    .line 5
    .line 6
    iget-wide v1, p0, Lcom/apple/android/music/settings/fragment/e;->b:J

    .line 7
    .line 8
    invoke-virtual {p1, v0, v1, v2}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 9
    .line 10
    .line 11
    const-string v0, "intent_key_content_type"

    .line 12
    .line 13
    iget v1, p0, Lcom/apple/android/music/settings/fragment/e;->a:I

    .line 14
    .line 15
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 16
    .line 17
    .line 18
    const-string v0, "titleOfPage"

    .line 19
    .line 20
    iget-object v1, p0, Lcom/apple/android/music/settings/fragment/e;->c:Ljava/lang/String;

    .line 21
    .line 22
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    iget-object v0, p0, Lcom/apple/android/music/settings/fragment/e;->f:LJa/a;

    .line 26
    .line 27
    if-eqz v0, :cond_0

    .line 28
    .line 29
    iget-object v0, v0, LJa/a;->s:Ljava/util/HashSet;

    .line 30
    .line 31
    if-eqz v0, :cond_0

    .line 32
    .line 33
    new-instance v0, Ljava/util/ArrayList;

    .line 34
    .line 35
    iget-object v1, p0, Lcom/apple/android/music/settings/fragment/e;->f:LJa/a;

    .line 36
    .line 37
    iget-object v1, v1, LJa/a;->s:Ljava/util/HashSet;

    .line 38
    .line 39
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 40
    .line 41
    .line 42
    const-string v1, "CHECKED_POSITIONS"

    .line 43
    .line 44
    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putIntegerArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 45
    .line 46
    .line 47
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/settings/fragment/e;->H:Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;

    .line 48
    .line 49
    iget-wide v0, p0, Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;->parentContentId:J

    .line 50
    .line 51
    const-string p0, "parent_pid"

    .line 52
    .line 53
    invoke-virtual {p1, p0, v0, v1}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method public final r1()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/settings/fragment/e;->H:Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;->setEditMode(Z)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    instance-of v0, v0, Lcom/apple/android/music/settings/activity/ManageDownloadedContentActivity;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 20
    .line 21
    invoke-virtual {v0}, Lk/d;->P()Lk/a;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    const v1, 0x7f140295

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    invoke-virtual {v0, p0}, Lk/a;->r(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    :cond_0
    return-void
.end method

.method public final s1(I)I
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings/fragment/e;->g:LKa/c;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/g;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_3

    .line 12
    .line 13
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    const/16 v0, 0x11

    .line 18
    .line 19
    if-eq p1, v0, :cond_3

    .line 20
    .line 21
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    const/4 v0, 0x1

    .line 26
    if-eq p1, v0, :cond_2

    .line 27
    .line 28
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    const/4 v1, 0x2

    .line 33
    if-eq p1, v1, :cond_2

    .line 34
    .line 35
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    const/16 v1, 0x1e

    .line 40
    .line 41
    if-eq p1, v1, :cond_2

    .line 42
    .line 43
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    const/16 v1, 0x1b

    .line 48
    .line 49
    if-ne p1, v1, :cond_0

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_0
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    const/4 v0, 0x6

    .line 57
    if-ne p1, v0, :cond_1

    .line 58
    .line 59
    check-cast p0, Lcom/apple/android/music/model/BaseContentItem;

    .line 60
    .line 61
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseContentItem;->getItemCount()I

    .line 62
    .line 63
    .line 64
    move-result p0

    .line 65
    return p0

    .line 66
    :cond_1
    check-cast p0, Lcom/apple/android/music/model/BaseContentItem;

    .line 67
    .line 68
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseContentItem;->getDownloadedItemCount()I

    .line 69
    .line 70
    .line 71
    move-result p0

    .line 72
    return p0

    .line 73
    :cond_2
    :goto_0
    return v0

    .line 74
    :cond_3
    const/4 p0, 0x0

    .line 75
    return p0
.end method

.method public final shouldNotify()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final t1()I
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    iget-object v2, p0, Lcom/apple/android/music/settings/fragment/e;->g:LKa/c;

    .line 4
    .line 5
    invoke-virtual {v2}, Lcom/apple/android/music/common/g;->getItemCount()I

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    if-ge v0, v2, :cond_1

    .line 10
    .line 11
    iget-object v2, p0, Lcom/apple/android/music/settings/fragment/e;->f:LJa/a;

    .line 12
    .line 13
    iget-object v2, v2, LJa/a;->s:Ljava/util/HashSet;

    .line 14
    .line 15
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    invoke-virtual {v2, v3}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    if-eqz v2, :cond_0

    .line 24
    .line 25
    invoke-virtual {p0, v0}, Lcom/apple/android/music/settings/fragment/e;->s1(I)I

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    add-int/2addr v2, v1

    .line 30
    move v1, v2

    .line 31
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    return v1
.end method

.method public final u1()V
    .locals 10

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/settings/fragment/e;->g:LKa/c;

    .line 2
    .line 3
    iget-object v1, v0, LKa/c;->f:LF/a;

    .line 4
    .line 5
    iget v2, v0, LKa/c;->e:I

    .line 6
    .line 7
    const/4 v3, 0x2

    .line 8
    const/4 v4, 0x4

    .line 9
    const/4 v5, 0x6

    .line 10
    const/4 v6, 0x5

    .line 11
    const/4 v7, 0x3

    .line 12
    const/4 v8, 0x1

    .line 13
    if-eq v2, v7, :cond_1

    .line 14
    .line 15
    if-eq v2, v6, :cond_1

    .line 16
    .line 17
    if-eq v2, v5, :cond_0

    .line 18
    .line 19
    invoke-virtual {v1}, LF/b0;->isEmpty()Z

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    if-nez v2, :cond_e

    .line 24
    .line 25
    iget v1, v1, LF/b0;->c:I

    .line 26
    .line 27
    if-ne v1, v4, :cond_e

    .line 28
    .line 29
    invoke-virtual {v0}, LKa/c;->r()Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_e

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    invoke-virtual {v1}, LF/b0;->isEmpty()Z

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    if-nez v2, :cond_e

    .line 41
    .line 42
    iget v1, v1, LF/b0;->c:I

    .line 43
    .line 44
    if-ne v1, v3, :cond_e

    .line 45
    .line 46
    invoke-virtual {v0}, LKa/c;->r()Z

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    if-eqz v0, :cond_e

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_1
    invoke-virtual {v1}, LF/b0;->isEmpty()Z

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    if-nez v2, :cond_e

    .line 58
    .line 59
    iget v1, v1, LF/b0;->c:I

    .line 60
    .line 61
    if-ne v1, v8, :cond_e

    .line 62
    .line 63
    invoke-virtual {v0}, LKa/c;->r()Z

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    if-eqz v0, :cond_e

    .line 68
    .line 69
    :goto_0
    const/4 v0, 0x0

    .line 70
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/fragment/a;->showLoader(Z)V

    .line 71
    .line 72
    .line 73
    iget-object v1, p0, Lcom/apple/android/music/settings/fragment/e;->g:LKa/c;

    .line 74
    .line 75
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 76
    .line 77
    .line 78
    new-instance v2, Ljava/util/ArrayList;

    .line 79
    .line 80
    invoke-direct {v2, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 81
    .line 82
    .line 83
    iget-object v4, v1, LKa/c;->f:LF/a;

    .line 84
    .line 85
    iget v9, v1, LKa/c;->e:I

    .line 86
    .line 87
    if-eqz v9, :cond_4

    .line 88
    .line 89
    if-eq v9, v7, :cond_3

    .line 90
    .line 91
    if-eq v9, v6, :cond_3

    .line 92
    .line 93
    if-eq v9, v5, :cond_2

    .line 94
    .line 95
    goto :goto_1

    .line 96
    :cond_2
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 97
    .line 98
    .line 99
    move-result-object v5

    .line 100
    invoke-virtual {v4, v5}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v5

    .line 104
    check-cast v5, Lcom/apple/android/music/common/w0;

    .line 105
    .line 106
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 107
    .line 108
    .line 109
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 110
    .line 111
    .line 112
    move-result-object v3

    .line 113
    invoke-virtual {v4, v3}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object v3

    .line 117
    check-cast v3, Lcom/apple/android/music/common/w0;

    .line 118
    .line 119
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    goto :goto_1

    .line 123
    :cond_3
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 124
    .line 125
    .line 126
    move-result-object v3

    .line 127
    invoke-virtual {v4, v3}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    move-result-object v3

    .line 131
    check-cast v3, Lcom/apple/android/music/common/w0;

    .line 132
    .line 133
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 134
    .line 135
    .line 136
    goto :goto_1

    .line 137
    :cond_4
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 138
    .line 139
    .line 140
    move-result-object v3

    .line 141
    invoke-virtual {v4, v3}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object v3

    .line 145
    check-cast v3, Lcom/apple/android/music/common/w0;

    .line 146
    .line 147
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 148
    .line 149
    .line 150
    const/16 v3, 0x1b

    .line 151
    .line 152
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 153
    .line 154
    .line 155
    move-result-object v3

    .line 156
    invoke-virtual {v4, v3}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    move-result-object v3

    .line 160
    check-cast v3, Lcom/apple/android/music/common/w0;

    .line 161
    .line 162
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 163
    .line 164
    .line 165
    const/16 v3, 0x1e

    .line 166
    .line 167
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 168
    .line 169
    .line 170
    move-result-object v3

    .line 171
    invoke-virtual {v4, v3}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 172
    .line 173
    .line 174
    move-result-object v3

    .line 175
    check-cast v3, Lcom/apple/android/music/common/w0;

    .line 176
    .line 177
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 178
    .line 179
    .line 180
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 181
    .line 182
    .line 183
    move-result-object v3

    .line 184
    invoke-virtual {v4, v3}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 185
    .line 186
    .line 187
    move-result-object v3

    .line 188
    check-cast v3, Lcom/apple/android/music/common/w0;

    .line 189
    .line 190
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 191
    .line 192
    .line 193
    :goto_1
    iput-object v2, v1, Lcom/apple/android/music/common/g;->c:Ljava/util/ArrayList;

    .line 194
    .line 195
    iget-object v1, p0, Lcom/apple/android/music/settings/fragment/e;->g:LKa/c;

    .line 196
    .line 197
    invoke-virtual {v1}, Lcom/apple/android/music/common/g;->getItemCount()I

    .line 198
    .line 199
    .line 200
    move-result v1

    .line 201
    if-nez v1, :cond_a

    .line 202
    .line 203
    iget-object v1, p0, Lcom/apple/android/music/settings/fragment/e;->H:Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;

    .line 204
    .line 205
    invoke-virtual {v1, v0}, Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;->setEditMode(Z)V

    .line 206
    .line 207
    .line 208
    iget-wide v1, p0, Lcom/apple/android/music/settings/fragment/e;->b:J

    .line 209
    .line 210
    const-wide/16 v3, 0x0

    .line 211
    .line 212
    cmp-long v1, v1, v3

    .line 213
    .line 214
    if-nez v1, :cond_6

    .line 215
    .line 216
    iget v1, p0, Lcom/apple/android/music/settings/fragment/e;->a:I

    .line 217
    .line 218
    if-eqz v1, :cond_5

    .line 219
    .line 220
    goto :goto_2

    .line 221
    :cond_5
    new-instance v0, Ljava/util/ArrayList;

    .line 222
    .line 223
    invoke-direct {v0, v8}, Ljava/util/ArrayList;-><init>(I)V

    .line 224
    .line 225
    .line 226
    new-instance v1, Lcom/apple/android/music/commerce/fragments/b$d;

    .line 227
    .line 228
    const v2, 0x7f1407a7

    .line 229
    .line 230
    .line 231
    invoke-virtual {p0, v2}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 232
    .line 233
    .line 234
    move-result-object v2

    .line 235
    new-instance v3, Lcom/apple/android/music/settings/fragment/j;

    .line 236
    .line 237
    invoke-direct {v3, p0}, Lcom/apple/android/music/settings/fragment/j;-><init>(Lcom/apple/android/music/settings/fragment/e;)V

    .line 238
    .line 239
    .line 240
    invoke-direct {v1, v2, v3}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 241
    .line 242
    .line 243
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 244
    .line 245
    .line 246
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 247
    .line 248
    .line 249
    move-result-object v1

    .line 250
    check-cast v1, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 251
    .line 252
    const v2, 0x7f140496

    .line 253
    .line 254
    .line 255
    invoke-virtual {p0, v2}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 256
    .line 257
    .line 258
    move-result-object v2

    .line 259
    const v3, 0x7f140495

    .line 260
    .line 261
    .line 262
    invoke-virtual {p0, v3}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 263
    .line 264
    .line 265
    move-result-object v3

    .line 266
    invoke-virtual {v1, v2, v0, v3}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->n0(Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;)V

    .line 267
    .line 268
    .line 269
    goto :goto_4

    .line 270
    :cond_6
    :goto_2
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 271
    .line 272
    .line 273
    move-result-object v1

    .line 274
    if-nez v1, :cond_7

    .line 275
    .line 276
    goto/16 :goto_6

    .line 277
    .line 278
    :cond_7
    invoke-virtual {v1}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 279
    .line 280
    .line 281
    move-result-object v2

    .line 282
    invoke-virtual {v2}, Landroidx/fragment/app/G;->Q()Z

    .line 283
    .line 284
    .line 285
    move-result v2

    .line 286
    if-eqz v2, :cond_8

    .line 287
    .line 288
    goto/16 :goto_6

    .line 289
    .line 290
    :cond_8
    new-instance v2, Landroid/content/Intent;

    .line 291
    .line 292
    invoke-direct {v2}, Landroid/content/Intent;-><init>()V

    .line 293
    .line 294
    .line 295
    iget v3, p0, Lcom/apple/android/music/settings/fragment/e;->a:I

    .line 296
    .line 297
    if-eqz v3, :cond_9

    .line 298
    .line 299
    iget-boolean v3, p0, Lcom/apple/android/music/settings/fragment/e;->k:Z

    .line 300
    .line 301
    if-eqz v3, :cond_9

    .line 302
    .line 303
    const-string v0, "result"

    .line 304
    .line 305
    invoke-virtual {v2, v0, v8}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 306
    .line 307
    .line 308
    const/4 v0, -0x1

    .line 309
    invoke-virtual {v1, v0, v2}, Landroid/app/Activity;->setResult(ILandroid/content/Intent;)V

    .line 310
    .line 311
    .line 312
    goto :goto_3

    .line 313
    :cond_9
    invoke-virtual {v1, v0, v2}, Landroid/app/Activity;->setResult(ILandroid/content/Intent;)V

    .line 314
    .line 315
    .line 316
    :goto_3
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 317
    .line 318
    .line 319
    move-result-object p0

    .line 320
    invoke-virtual {p0}, Le/i;->onBackPressed()V

    .line 321
    .line 322
    .line 323
    return-void

    .line 324
    :cond_a
    :goto_4
    iget-object v0, p0, Lcom/apple/android/music/settings/fragment/e;->f:LJa/a;

    .line 325
    .line 326
    if-nez v0, :cond_c

    .line 327
    .line 328
    new-instance v0, LRa/a;

    .line 329
    .line 330
    invoke-direct {v0}, Lcom/apple/android/music/common/x;-><init>()V

    .line 331
    .line 332
    .line 333
    new-instance v1, LJa/a;

    .line 334
    .line 335
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 336
    .line 337
    .line 338
    move-result-object v2

    .line 339
    iget-object v3, p0, Lcom/apple/android/music/settings/fragment/e;->g:LKa/c;

    .line 340
    .line 341
    const/4 v4, 0x0

    .line 342
    invoke-direct {v1, v2, v3, v0, v4}, LZ6/d;-><init>(Landroid/content/Context;LZ6/f;Lcom/apple/android/music/common/x;Lcom/apple/android/music/common/views/l0;)V

    .line 343
    .line 344
    .line 345
    new-instance v0, Ljava/util/HashSet;

    .line 346
    .line 347
    const/16 v2, 0xa

    .line 348
    .line 349
    invoke-direct {v0, v2}, Ljava/util/HashSet;-><init>(I)V

    .line 350
    .line 351
    .line 352
    iput-object v0, v1, LJa/a;->s:Ljava/util/HashSet;

    .line 353
    .line 354
    new-instance v0, Lq8/W2;

    .line 355
    .line 356
    invoke-direct {v0}, Lq8/W2;-><init>()V

    .line 357
    .line 358
    .line 359
    iput-object v0, v1, LJa/a;->t:Lq8/W2;

    .line 360
    .line 361
    iput-object v1, p0, Lcom/apple/android/music/settings/fragment/e;->f:LJa/a;

    .line 362
    .line 363
    new-instance v0, Lcom/apple/android/music/settings/fragment/e$c;

    .line 364
    .line 365
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 366
    .line 367
    .line 368
    move-result-object v1

    .line 369
    invoke-direct {v0, p0, v1}, Lcom/apple/android/music/settings/fragment/e$c;-><init>(Lcom/apple/android/music/settings/fragment/e;Landroid/content/Context;)V

    .line 370
    .line 371
    .line 372
    iget-object v1, p0, Lcom/apple/android/music/settings/fragment/e;->f:LJa/a;

    .line 373
    .line 374
    invoke-virtual {v1, v0}, LZ6/d;->z(Lcom/apple/android/music/common/R0;)V

    .line 375
    .line 376
    .line 377
    iget-object v0, p0, Lcom/apple/android/music/settings/fragment/e;->e:Landroidx/recyclerview/widget/RecyclerView;

    .line 378
    .line 379
    iget-object v1, p0, Lcom/apple/android/music/settings/fragment/e;->f:LJa/a;

    .line 380
    .line 381
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$f;)V

    .line 382
    .line 383
    .line 384
    iget-object v0, p0, Lcom/apple/android/music/settings/fragment/e;->f:LJa/a;

    .line 385
    .line 386
    iget-object v1, p0, Lcom/apple/android/music/settings/fragment/e;->g:LKa/c;

    .line 387
    .line 388
    invoke-virtual {v0, v1}, LZ6/d;->A(LZ6/f;)V

    .line 389
    .line 390
    .line 391
    iget-object v0, p0, Lcom/apple/android/music/settings/fragment/e;->y:Ljava/util/ArrayList;

    .line 392
    .line 393
    if-eqz v0, :cond_d

    .line 394
    .line 395
    iget-object v1, p0, Lcom/apple/android/music/settings/fragment/e;->f:LJa/a;

    .line 396
    .line 397
    iget-object v1, v1, LJa/a;->s:Ljava/util/HashSet;

    .line 398
    .line 399
    invoke-virtual {v1, v0}, Ljava/util/AbstractCollection;->addAll(Ljava/util/Collection;)Z

    .line 400
    .line 401
    .line 402
    iget-object v0, p0, Lcom/apple/android/music/settings/fragment/e;->y:Ljava/util/ArrayList;

    .line 403
    .line 404
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 405
    .line 406
    .line 407
    move-result v0

    .line 408
    if-nez v0, :cond_b

    .line 409
    .line 410
    invoke-virtual {p0}, Lcom/apple/android/music/settings/fragment/e;->t1()I

    .line 411
    .line 412
    .line 413
    move-result v0

    .line 414
    invoke-virtual {p0, v0}, Lcom/apple/android/music/settings/fragment/e;->w1(I)V

    .line 415
    .line 416
    .line 417
    :cond_b
    iput-object v4, p0, Lcom/apple/android/music/settings/fragment/e;->y:Ljava/util/ArrayList;

    .line 418
    .line 419
    goto :goto_5

    .line 420
    :cond_c
    iget-object v1, p0, Lcom/apple/android/music/settings/fragment/e;->g:LKa/c;

    .line 421
    .line 422
    invoke-virtual {v0, v1}, LZ6/d;->A(LZ6/f;)V

    .line 423
    .line 424
    .line 425
    iget-object v0, p0, Lcom/apple/android/music/settings/fragment/e;->f:LJa/a;

    .line 426
    .line 427
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$f;->g()V

    .line 428
    .line 429
    .line 430
    :cond_d
    :goto_5
    iget-object v0, p0, Lcom/apple/android/music/settings/fragment/e;->f:LJa/a;

    .line 431
    .line 432
    iget-object p0, p0, Lcom/apple/android/music/settings/fragment/e;->H:Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;

    .line 433
    .line 434
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;->isEditMode()Z

    .line 435
    .line 436
    .line 437
    move-result p0

    .line 438
    invoke-virtual {v0, p0}, LZ6/d;->B(Z)V

    .line 439
    .line 440
    .line 441
    :cond_e
    :goto_6
    return-void
.end method

.method public final v1()V
    .locals 4

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/settings/fragment/e;->b:J

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    cmp-long v2, v0, v2

    .line 6
    .line 7
    if-eqz v2, :cond_4

    .line 8
    .line 9
    iget v2, p0, Lcom/apple/android/music/settings/fragment/e;->a:I

    .line 10
    .line 11
    if-nez v2, :cond_0

    .line 12
    .line 13
    goto :goto_1

    .line 14
    :cond_0
    const/4 v3, 0x6

    .line 15
    if-ne v2, v3, :cond_1

    .line 16
    .line 17
    iget-object v2, p0, Lcom/apple/android/music/settings/fragment/e;->d:Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 18
    .line 19
    invoke-virtual {v2, v0, v1}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getArtistAlbums(J)Lzh/m;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v0, v1}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    new-instance v1, LJ4/o3;

    .line 32
    .line 33
    const/4 v2, 0x4

    .line 34
    invoke-direct {v1, p0, v2}, LJ4/o3;-><init>(Ljava/lang/Object;I)V

    .line 35
    .line 36
    .line 37
    new-instance v2, Lcom/apple/android/music/common/D0;

    .line 38
    .line 39
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v2}, Lcom/apple/android/music/common/D0;->a()Lcom/apple/android/music/common/D0$a;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    invoke-virtual {v0, v1, v2}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 47
    .line 48
    .line 49
    iget-wide v0, p0, Lcom/apple/android/music/settings/fragment/e;->b:J

    .line 50
    .line 51
    iget-object v2, p0, Lcom/apple/android/music/settings/fragment/e;->d:Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 52
    .line 53
    const/4 v3, 0x0

    .line 54
    invoke-virtual {v2, v0, v1, v3}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getMusicVideosForArtist(JZ)Lzh/m;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    invoke-virtual {v0, v1}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    new-instance v1, LD9/o;

    .line 67
    .line 68
    const/4 v2, 0x5

    .line 69
    invoke-direct {v1, p0, v2}, LD9/o;-><init>(Ljava/lang/Object;I)V

    .line 70
    .line 71
    .line 72
    new-instance p0, Lcom/apple/android/music/common/D0;

    .line 73
    .line 74
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 75
    .line 76
    .line 77
    invoke-virtual {p0}, Lcom/apple/android/music/common/D0;->a()Lcom/apple/android/music/common/D0$a;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    invoke-virtual {v0, v1, p0}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 82
    .line 83
    .line 84
    return-void

    .line 85
    :cond_1
    const/4 v3, 0x3

    .line 86
    if-eq v2, v3, :cond_3

    .line 87
    .line 88
    const/4 v3, 0x5

    .line 89
    if-ne v2, v3, :cond_2

    .line 90
    .line 91
    goto :goto_0

    .line 92
    :cond_2
    return-void

    .line 93
    :cond_3
    :goto_0
    iget-object v2, p0, Lcom/apple/android/music/settings/fragment/e;->d:Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 94
    .line 95
    invoke-virtual {v2, v0, v1}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getDownloadedSongsForAlbum(J)Lzh/m;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    invoke-virtual {v0, v1}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    new-instance v1, LJ4/G0;

    .line 108
    .line 109
    const/4 v2, 0x5

    .line 110
    invoke-direct {v1, p0, v2}, LJ4/G0;-><init>(Ljava/lang/Object;I)V

    .line 111
    .line 112
    .line 113
    new-instance p0, Lcom/apple/android/music/common/D0;

    .line 114
    .line 115
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 116
    .line 117
    .line 118
    invoke-virtual {p0}, Lcom/apple/android/music/common/D0;->a()Lcom/apple/android/music/common/D0$a;

    .line 119
    .line 120
    .line 121
    move-result-object p0

    .line 122
    invoke-virtual {v0, v1, p0}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 123
    .line 124
    .line 125
    return-void

    .line 126
    :cond_4
    :goto_1
    iget-object v0, p0, Lcom/apple/android/music/settings/fragment/e;->d:Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 127
    .line 128
    invoke-virtual {v0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getAllDownloadedEpisodes()Lzh/m;

    .line 129
    .line 130
    .line 131
    move-result-object v0

    .line 132
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 133
    .line 134
    .line 135
    move-result-object v1

    .line 136
    invoke-virtual {v0, v1}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 137
    .line 138
    .line 139
    move-result-object v0

    .line 140
    new-instance v1, LI3/W;

    .line 141
    .line 142
    const/4 v2, 0x5

    .line 143
    invoke-direct {v1, p0, v2}, LI3/W;-><init>(Ljava/lang/Object;I)V

    .line 144
    .line 145
    .line 146
    new-instance v2, Lcom/apple/android/music/common/D0;

    .line 147
    .line 148
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 149
    .line 150
    .line 151
    invoke-virtual {v2}, Lcom/apple/android/music/common/D0;->a()Lcom/apple/android/music/common/D0$a;

    .line 152
    .line 153
    .line 154
    move-result-object v2

    .line 155
    invoke-virtual {v0, v1, v2}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 156
    .line 157
    .line 158
    iget-object v0, p0, Lcom/apple/android/music/settings/fragment/e;->d:Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 159
    .line 160
    invoke-virtual {v0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getAllDownloadedMovies()Lzh/m;

    .line 161
    .line 162
    .line 163
    move-result-object v0

    .line 164
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 165
    .line 166
    .line 167
    move-result-object v1

    .line 168
    invoke-virtual {v0, v1}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 169
    .line 170
    .line 171
    move-result-object v0

    .line 172
    new-instance v1, LFd/b;

    .line 173
    .line 174
    const/4 v2, 0x7

    .line 175
    invoke-direct {v1, p0, v2}, LFd/b;-><init>(Ljava/lang/Object;I)V

    .line 176
    .line 177
    .line 178
    new-instance v2, Lcom/apple/android/music/common/D0;

    .line 179
    .line 180
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 181
    .line 182
    .line 183
    invoke-virtual {v2}, Lcom/apple/android/music/common/D0;->a()Lcom/apple/android/music/common/D0$a;

    .line 184
    .line 185
    .line 186
    move-result-object v2

    .line 187
    invoke-virtual {v0, v1, v2}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 188
    .line 189
    .line 190
    iget-object v0, p0, Lcom/apple/android/music/settings/fragment/e;->d:Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 191
    .line 192
    invoke-virtual {v0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getAllDownloadedSongsFileSize()Lzh/m;

    .line 193
    .line 194
    .line 195
    move-result-object v0

    .line 196
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 197
    .line 198
    .line 199
    move-result-object v1

    .line 200
    invoke-virtual {v0, v1}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 201
    .line 202
    .line 203
    move-result-object v0

    .line 204
    new-instance v1, LJ4/F0;

    .line 205
    .line 206
    invoke-direct {v1, p0}, LJ4/F0;-><init>(Ljava/lang/Object;)V

    .line 207
    .line 208
    .line 209
    new-instance v2, Lcom/apple/android/music/common/D0;

    .line 210
    .line 211
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 212
    .line 213
    .line 214
    invoke-virtual {v2}, Lcom/apple/android/music/common/D0;->a()Lcom/apple/android/music/common/D0$a;

    .line 215
    .line 216
    .line 217
    move-result-object v2

    .line 218
    invoke-virtual {v0, v1, v2}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 219
    .line 220
    .line 221
    move-result-object v0

    .line 222
    iput-object v0, p0, Lcom/apple/android/music/settings/fragment/e;->M:LHh/f;

    .line 223
    .line 224
    iget-object v0, p0, Lcom/apple/android/music/settings/fragment/e;->d:Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 225
    .line 226
    invoke-virtual {v0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getAllDownloadedArtists()Lzh/m;

    .line 227
    .line 228
    .line 229
    move-result-object v0

    .line 230
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 231
    .line 232
    .line 233
    move-result-object v1

    .line 234
    invoke-virtual {v0, v1}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 235
    .line 236
    .line 237
    move-result-object v0

    .line 238
    new-instance v1, LJ4/H0;

    .line 239
    .line 240
    invoke-direct {v1, p0}, LJ4/H0;-><init>(Ljava/lang/Object;)V

    .line 241
    .line 242
    .line 243
    new-instance p0, Lcom/apple/android/music/common/D0;

    .line 244
    .line 245
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 246
    .line 247
    .line 248
    invoke-virtual {p0}, Lcom/apple/android/music/common/D0;->a()Lcom/apple/android/music/common/D0$a;

    .line 249
    .line 250
    .line 251
    move-result-object p0

    .line 252
    invoke-virtual {v0, v1, p0}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 253
    .line 254
    .line 255
    return-void
.end method

.method public final w1(I)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/settings/fragment/e;->j:Lo/b;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 10
    .line 11
    invoke-virtual {v0}, Lk/d;->O()Lk/f;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0, p0}, Lk/f;->s(Lo/b$a;)Lo/b;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iput-object v0, p0, Lcom/apple/android/music/settings/fragment/e;->j:Lo/b;

    .line 20
    .line 21
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/settings/fragment/e;->H:Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;

    .line 22
    .line 23
    invoke-virtual {v0, p1}, Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;->setSelectedItemCount(I)V

    .line 24
    .line 25
    .line 26
    if-nez p1, :cond_1

    .line 27
    .line 28
    iget-object p1, p0, Lcom/apple/android/music/settings/fragment/e;->H:Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;

    .line 29
    .line 30
    const/4 v0, 0x0

    .line 31
    invoke-virtual {p1, v0}, Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;->setSelectAll(Z)V

    .line 32
    .line 33
    .line 34
    iget-object p0, p0, Lcom/apple/android/music/settings/fragment/e;->j:Lo/b;

    .line 35
    .line 36
    invoke-virtual {p0}, Lo/b;->c()V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :cond_1
    const/4 v0, 0x1

    .line 41
    if-ne p1, v0, :cond_2

    .line 42
    .line 43
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    const v0, 0x7f140801

    .line 48
    .line 49
    .line 50
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    goto :goto_0

    .line 55
    :cond_2
    const/4 v0, 0x2

    .line 56
    if-ne p1, v0, :cond_3

    .line 57
    .line 58
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    const v0, 0x7f140802

    .line 63
    .line 64
    .line 65
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    goto :goto_0

    .line 70
    :cond_3
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    filled-new-array {v1}, [Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    const v2, 0x7f120023

    .line 83
    .line 84
    .line 85
    invoke-virtual {v0, v2, p1, v1}, Landroid/content/res/Resources;->getQuantityString(II[Ljava/lang/Object;)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    :goto_0
    iget-object p0, p0, Lcom/apple/android/music/settings/fragment/e;->j:Lo/b;

    .line 90
    .line 91
    invoke-virtual {p0, p1}, Lo/b;->o(Ljava/lang/CharSequence;)V

    .line 92
    .line 93
    .line 94
    return-void
.end method

.method public final x(Lo/b;Landroidx/appcompat/view/menu/f;)Z
    .locals 0

    .line 1
    const p0, 0x7f0a0770

    .line 2
    .line 3
    .line 4
    invoke-virtual {p2, p0}, Landroidx/appcompat/view/menu/f;->findItem(I)Landroid/view/MenuItem;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    const/4 p1, 0x1

    .line 9
    invoke-interface {p0, p1}, Landroid/view/MenuItem;->setEnabled(Z)Landroid/view/MenuItem;

    .line 10
    .line 11
    .line 12
    return p1
.end method

.method public final z0(Lo/b;Landroid/view/MenuItem;)Z
    .locals 6

    .line 1
    invoke-interface {p2}, Landroid/view/MenuItem;->getItemId()I

    .line 2
    .line 3
    .line 4
    move-result p2

    .line 5
    const v0, 0x7f0a0770

    .line 6
    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    if-ne p2, v0, :cond_6

    .line 10
    .line 11
    const/4 p2, 0x1

    .line 12
    iput-boolean p2, p0, Lcom/apple/android/music/settings/fragment/e;->k:Z

    .line 13
    .line 14
    iget-object v0, p0, Lcom/apple/android/music/settings/fragment/e;->f:LJa/a;

    .line 15
    .line 16
    iget-object v0, v0, LJa/a;->s:Ljava/util/HashSet;

    .line 17
    .line 18
    iget-object v2, p0, Lcom/apple/android/music/settings/fragment/e;->H:Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;

    .line 19
    .line 20
    invoke-virtual {v2}, Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;->isSelectAll()Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    invoke-virtual {p0, p2}, Lcom/apple/android/music/common/fragment/a;->showLoader(Z)V

    .line 25
    .line 26
    .line 27
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    if-nez v3, :cond_0

    .line 32
    .line 33
    invoke-virtual {p0, v1}, Lcom/apple/android/music/common/fragment/a;->showLoader(Z)V

    .line 34
    .line 35
    .line 36
    goto/16 :goto_3

    .line 37
    .line 38
    :cond_0
    if-eqz v2, :cond_1

    .line 39
    .line 40
    check-cast v3, Lcom/apple/android/medialibrary/library/a;

    .line 41
    .line 42
    invoke-virtual {v3}, Lcom/apple/android/medialibrary/library/a;->W()Lzh/m;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    new-instance v1, Lcom/apple/android/music/settings/fragment/g;

    .line 47
    .line 48
    invoke-direct {v1, p0}, Lcom/apple/android/music/settings/fragment/g;-><init>(Lcom/apple/android/music/settings/fragment/e;)V

    .line 49
    .line 50
    .line 51
    new-instance v2, Lcom/apple/android/music/common/D0;

    .line 52
    .line 53
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v2}, Lcom/apple/android/music/common/D0;->a()Lcom/apple/android/music/common/D0$a;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    invoke-virtual {p0, v0, v1, v2}, Lcom/apple/android/music/common/fragment/a;->bindToUIAndSubscribeSingle(Lzh/m;LDh/e;LDh/e;)LAh/b;

    .line 61
    .line 62
    .line 63
    new-instance v0, LRe/p4;

    .line 64
    .line 65
    invoke-direct {v0, p0}, LRe/p4;-><init>(Lcom/apple/android/music/settings/fragment/e;)V

    .line 66
    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_1
    invoke-virtual {v0}, Ljava/util/HashSet;->toArray()[Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    new-instance v2, Ljava/util/ArrayList;

    .line 74
    .line 75
    array-length v1, v1

    .line 76
    invoke-direct {v2, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v0}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    :cond_2
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 84
    .line 85
    .line 86
    move-result v1

    .line 87
    if-eqz v1, :cond_3

    .line 88
    .line 89
    iget-object v1, p0, Lcom/apple/android/music/settings/fragment/e;->g:LKa/c;

    .line 90
    .line 91
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v4

    .line 95
    check-cast v4, Ljava/lang/Integer;

    .line 96
    .line 97
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 98
    .line 99
    .line 100
    move-result v4

    .line 101
    invoke-virtual {v1, v4}, Lcom/apple/android/music/common/g;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    invoke-interface {v1}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 106
    .line 107
    .line 108
    move-result v4

    .line 109
    if-eqz v4, :cond_2

    .line 110
    .line 111
    invoke-interface {v1}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 112
    .line 113
    .line 114
    move-result v4

    .line 115
    const/16 v5, 0x11

    .line 116
    .line 117
    if-eq v4, v5, :cond_2

    .line 118
    .line 119
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    goto :goto_0

    .line 123
    :cond_3
    check-cast v3, Lcom/apple/android/medialibrary/library/a;

    .line 124
    .line 125
    invoke-virtual {v3, v2}, Lcom/apple/android/medialibrary/library/a;->X(Ljava/util/ArrayList;)Lzh/m;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    new-instance v1, Lcom/apple/android/music/settings/fragment/h;

    .line 130
    .line 131
    invoke-direct {v1, p0}, Lcom/apple/android/music/settings/fragment/h;-><init>(Lcom/apple/android/music/settings/fragment/e;)V

    .line 132
    .line 133
    .line 134
    new-instance v3, Lcom/apple/android/music/common/D0;

    .line 135
    .line 136
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 137
    .line 138
    .line 139
    invoke-virtual {v3}, Lcom/apple/android/music/common/D0;->a()Lcom/apple/android/music/common/D0$a;

    .line 140
    .line 141
    .line 142
    move-result-object v3

    .line 143
    invoke-virtual {p0, v0, v1, v3}, Lcom/apple/android/music/common/fragment/a;->bindToUIAndSubscribeSingle(Lzh/m;LDh/e;LDh/e;)LAh/b;

    .line 144
    .line 145
    .line 146
    new-instance v0, Lcom/apple/android/music/settings/fragment/i;

    .line 147
    .line 148
    invoke-direct {v0, p0, v2}, Lcom/apple/android/music/settings/fragment/i;-><init>(Lcom/apple/android/music/settings/fragment/e;Ljava/util/ArrayList;)V

    .line 149
    .line 150
    .line 151
    :goto_1
    iget-object v1, p0, Lcom/apple/android/music/settings/fragment/e;->x:Landroid/os/Handler;

    .line 152
    .line 153
    invoke-virtual {v1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 154
    .line 155
    .line 156
    iget-object v0, p0, Lcom/apple/android/music/settings/fragment/e;->H:Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;

    .line 157
    .line 158
    invoke-virtual {v0}, Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;->getSelectedItemCount()I

    .line 159
    .line 160
    .line 161
    move-result v0

    .line 162
    if-ne v0, p2, :cond_4

    .line 163
    .line 164
    const v0, 0x7f140a53

    .line 165
    .line 166
    .line 167
    invoke-virtual {p0, v0}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object p0

    .line 171
    goto :goto_2

    .line 172
    :cond_4
    const/4 v1, 0x2

    .line 173
    if-ne v0, v1, :cond_5

    .line 174
    .line 175
    const v0, 0x7f140a58

    .line 176
    .line 177
    .line 178
    invoke-virtual {p0, v0}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    move-result-object p0

    .line 182
    goto :goto_2

    .line 183
    :cond_5
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 184
    .line 185
    .line 186
    move-result-object v0

    .line 187
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 188
    .line 189
    .line 190
    move-result-object v0

    .line 191
    iget-object v1, p0, Lcom/apple/android/music/settings/fragment/e;->H:Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;

    .line 192
    .line 193
    invoke-virtual {v1}, Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;->getSelectedItemCount()I

    .line 194
    .line 195
    .line 196
    move-result v1

    .line 197
    iget-object p0, p0, Lcom/apple/android/music/settings/fragment/e;->H:Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;

    .line 198
    .line 199
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/ManageDownloadedContentViewModel;->getSelectedItemCount()I

    .line 200
    .line 201
    .line 202
    move-result p0

    .line 203
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 204
    .line 205
    .line 206
    move-result-object p0

    .line 207
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 208
    .line 209
    .line 210
    move-result-object p0

    .line 211
    const v2, 0x7f12002f

    .line 212
    .line 213
    .line 214
    invoke-virtual {v0, v2, v1, p0}, Landroid/content/res/Resources;->getQuantityString(II[Ljava/lang/Object;)Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    move-result-object p0

    .line 218
    :goto_2
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 219
    .line 220
    .line 221
    move-result-object v0

    .line 222
    new-instance v1, Lcom/apple/android/music/events/SnackBarEvent;

    .line 223
    .line 224
    invoke-direct {v1, p0}, Lcom/apple/android/music/events/SnackBarEvent;-><init>(Ljava/lang/String;)V

    .line 225
    .line 226
    .line 227
    invoke-virtual {v0, v1}, Llh/b;->f(Ljava/lang/Object;)V

    .line 228
    .line 229
    .line 230
    :goto_3
    invoke-virtual {p1}, Lo/b;->c()V

    .line 231
    .line 232
    .line 233
    return p2

    .line 234
    :cond_6
    return v1
.end method
