.class public Lcom/apple/android/music/library/fragments/LibraryActivityFragment;
.super Lcom/apple/android/music/common/BaseActivityFragment;
.source "MusicApp"


# annotations
.annotation runtime Ljava/lang/Deprecated;
.end annotation


# static fields
.field public static final synthetic j:I


# instance fields
.field public a:Z

.field public b:Z

.field public c:I

.field public d:Landroidx/databinding/ViewDataBinding;

.field public e:Z

.field public f:Lcom/apple/android/music/library/model/LibraryViewModel;

.field public g:Lcom/apple/android/music/library/fragments/d;

.field public h:LHh/i;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/common/BaseActivityFragment;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/apple/android/music/library/fragments/LibraryActivityFragment;->c:I

    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final autoPlayContent()V
    .locals 3

    .line 1
    invoke-static {}, LF9/o;->t()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    new-instance v0, LF9/a$b;

    .line 8
    .line 9
    invoke-direct {v0}, LF9/a$b;-><init>()V

    .line 10
    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    iput-boolean v1, v0, LF9/a$b;->e:Z

    .line 14
    .line 15
    iput v1, v0, LF9/a$b;->b:I

    .line 16
    .line 17
    const-wide/16 v1, 0x0

    .line 18
    .line 19
    iput-wide v1, v0, LF9/a$b;->d:J

    .line 20
    .line 21
    new-instance v1, LF9/a;

    .line 22
    .line 23
    invoke-direct {v1, v0}, LF9/a;-><init>(LF9/a$b;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    const/4 v0, 0x0

    .line 31
    invoke-static {v1, p0, v0}, Lcom/apple/android/music/player/L0;->L(LF9/a;Landroid/content/Context;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    :cond_0
    return-void
.end method

.method public final getMetricPageContext()Ljava/lang/String;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/figarometrics/events/Event$PageContext;->Library:Lcom/apple/android/music/figarometrics/events/Event$PageContext;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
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
    sget-object p0, LQb/a;->a:LQb/a;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-static {}, LQb/a;->j()Z

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    const/4 p0, 0x0

    .line 13
    return-object p0

    .line 14
    :cond_0
    new-instance p0, Ljava/util/HashMap;

    .line 15
    .line 16
    invoke-direct {p0}, Ljava/util/HashMap;-><init>()V

    .line 17
    .line 18
    .line 19
    sget-object v0, Lcom/apple/android/music/figarometrics/events/Event$PageDetails;->upsell:Lcom/apple/android/music/figarometrics/events/Event$PageDetails;

    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    const-string v1, "name"

    .line 26
    .line 27
    invoke-virtual {p0, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    return-object p0
.end method

.method public final getMetricPageId()Ljava/lang/String;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/figarometrics/events/Event$PageContext;->LibraryMenuSelection:Lcom/apple/android/music/figarometrics/events/Event$PageContext;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final getMetricPageType()Ljava/lang/String;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/figarometrics/events/Event$PageType;->Library:Lcom/apple/android/music/figarometrics/events/Event$PageType;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final getOptionsMenuLayout()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/apple/android/music/utils/f1;->j(Landroid/content/Context;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_2

    .line 10
    .line 11
    iget-boolean v0, p0, Lcom/apple/android/music/library/fragments/LibraryActivityFragment;->b:Z

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-static {v0}, Lcom/apple/android/music/utils/f1;->j(Landroid/content/Context;)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    iget-boolean p0, p0, Lcom/apple/android/music/library/fragments/LibraryActivityFragment;->b:Z

    .line 27
    .line 28
    if-eqz p0, :cond_1

    .line 29
    .line 30
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    if-eqz p0, :cond_1

    .line 35
    .line 36
    check-cast p0, Lcom/apple/android/medialibrary/library/a;

    .line 37
    .line 38
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->e0()Z

    .line 39
    .line 40
    .line 41
    move-result p0

    .line 42
    if-eqz p0, :cond_1

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    const/4 p0, 0x0

    .line 46
    return p0

    .line 47
    :cond_2
    :goto_0
    const p0, 0x7f0f000b

    .line 48
    .line 49
    .line 50
    return p0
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
    new-instance v1, Lcom/apple/android/music/library/fragments/LibraryActivityFragment$4;

    .line 7
    .line 8
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/library/fragments/LibraryActivityFragment$4;-><init>(Lcom/apple/android/music/library/fragments/LibraryActivityFragment;Landroidx/lifecycle/C;)V

    .line 13
    .line 14
    .line 15
    const/16 v2, 0x35

    .line 16
    .line 17
    invoke-interface {v0, v2, v1}, Lcom/apple/android/music/viewmodel/d;->observeEvent(ILcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;)V

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->observeChangesFromActivity:Lcom/apple/android/music/viewmodel/d;

    .line 21
    .line 22
    new-instance v1, Lcom/apple/android/music/library/fragments/LibraryActivityFragment$5;

    .line 23
    .line 24
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/library/fragments/LibraryActivityFragment$5;-><init>(Lcom/apple/android/music/library/fragments/LibraryActivityFragment;Landroidx/lifecycle/C;)V

    .line 29
    .line 30
    .line 31
    const/16 v2, 0x36

    .line 32
    .line 33
    invoke-interface {v0, v2, v1}, Lcom/apple/android/music/viewmodel/d;->observeEvent(ILcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;)V

    .line 34
    .line 35
    .line 36
    iget-object v0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->observeChangesFromActivity:Lcom/apple/android/music/viewmodel/d;

    .line 37
    .line 38
    new-instance v1, Lcom/apple/android/music/library/fragments/LibraryActivityFragment$6;

    .line 39
    .line 40
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/library/fragments/LibraryActivityFragment$6;-><init>(Lcom/apple/android/music/library/fragments/LibraryActivityFragment;Landroidx/lifecycle/C;)V

    .line 45
    .line 46
    .line 47
    const/16 p0, 0x37

    .line 48
    .line 49
    invoke-interface {v0, p0, v1}, Lcom/apple/android/music/viewmodel/d;->observeEvent(ILcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;)V

    .line 50
    .line 51
    .line 52
    return-void
.end method

.method public final onActivityResult(IILandroid/content/Intent;)V
    .locals 2

    .line 1
    const/16 v0, 0x1332

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    const/4 v0, -0x1

    .line 6
    if-ne p2, v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v1, "LibraryFragment"

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Landroidx/fragment/app/G;->E(Ljava/lang/String;)Landroidx/fragment/app/o;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Lcom/apple/android/music/library/fragments/LibraryFragment;

    .line 19
    .line 20
    :cond_0
    invoke-super {p0, p1, p2, p3}, Landroidx/fragment/app/o;->onActivityResult(IILandroid/content/Intent;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public final onAttach(Landroid/content/Context;)V
    .locals 3

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/o;->onAttach(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    sget-object p1, Lcom/apple/android/medialibrary/library/a;->F:LXh/c;

    .line 5
    .line 6
    new-instance v0, Lcom/apple/android/music/library/fragments/c;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lcom/apple/android/music/library/fragments/c;-><init>(Lcom/apple/android/music/library/fragments/LibraryActivityFragment;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    new-instance v1, LKh/o;

    .line 15
    .line 16
    invoke-direct {v1, p1, v0}, LKh/o;-><init>(Lzh/i;LDh/g;)V

    .line 17
    .line 18
    .line 19
    new-instance p1, LG4/A;

    .line 20
    .line 21
    const/4 v0, 0x7

    .line 22
    invoke-direct {p1, v0}, LG4/A;-><init>(I)V

    .line 23
    .line 24
    .line 25
    new-instance v0, LJ3/E;

    .line 26
    .line 27
    const/4 v2, 0x3

    .line 28
    invoke-direct {v0, v2}, LJ3/E;-><init>(I)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v1, p1, v0}, Lzh/i;->j(LDh/e;LDh/e;)LHh/i;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryActivityFragment;->h:LHh/i;

    .line 36
    .line 37
    return-void
.end method

.method public final onBackPressed()Z
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/apple/android/music/library/model/LibraryState;->LIBRARY_EDIT_CATEGORIES:Lcom/apple/android/music/library/model/LibraryState;

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    if-ne v0, v1, :cond_2

    .line 9
    .line 10
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-static {v0}, Lcom/apple/android/music/utils/f1;->j(Landroid/content/Context;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    const/4 v1, 0x0

    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    const-string v3, "G"

    .line 26
    .line 27
    invoke-virtual {v0, v3}, Landroidx/fragment/app/G;->E(Ljava/lang/String;)Landroidx/fragment/app/o;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    check-cast v0, Lcom/apple/android/music/library/fragments/G;

    .line 32
    .line 33
    invoke-virtual {v0}, Lcom/apple/android/music/library/fragments/G;->g1()V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {v0}, Landroidx/fragment/app/G;->Q()Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-eqz v0, :cond_0

    .line 45
    .line 46
    return v1

    .line 47
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-virtual {v0}, Landroidx/fragment/app/G;->U()Z

    .line 52
    .line 53
    .line 54
    :cond_1
    invoke-virtual {p0, v1}, Lcom/apple/android/music/common/BaseActivityFragment;->setIsShowLibrarySectionEditMode(Z)V

    .line 55
    .line 56
    .line 57
    return v2

    .line 58
    :cond_2
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    const-string v1, "LibraryFragment"

    .line 63
    .line 64
    invoke-virtual {v0, v1}, Landroidx/fragment/app/G;->E(Ljava/lang/String;)Landroidx/fragment/app/o;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    check-cast v0, Lcom/apple/android/music/library/fragments/LibraryFragment;

    .line 69
    .line 70
    if-eqz v0, :cond_5

    .line 71
    .line 72
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getPlaylistSession()LJ9/a;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    if-eqz v0, :cond_4

    .line 77
    .line 78
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    if-eqz v0, :cond_3

    .line 83
    .line 84
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getPlaylistSession()LJ9/a;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    if-eqz v0, :cond_3

    .line 89
    .line 90
    const/16 v0, 0x3e

    .line 91
    .line 92
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/BaseActivityFragment;->notifyActivityOfEvent(I)V

    .line 93
    .line 94
    .line 95
    :cond_3
    return v2

    .line 96
    :cond_4
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onBackPressed()Z

    .line 97
    .line 98
    .line 99
    move-result p0

    .line 100
    return p0

    .line 101
    :cond_5
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onBackPressed()Z

    .line 102
    .line 103
    .line 104
    move-result p0

    .line 105
    return p0
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 4

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const-string v0, "intent_key_playlist_track_count"

    .line 5
    .line 6
    const-string v1, "intent_key_library_edit_sections"

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p1, v1, v2}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    iput-boolean p1, p0, Lcom/apple/android/music/library/fragments/LibraryActivityFragment;->e:Z

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p1, v1, v2}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    iput-boolean p1, p0, Lcom/apple/android/music/library/fragments/LibraryActivityFragment;->e:Z

    .line 27
    .line 28
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {p1, v0, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    iput p1, p0, Lcom/apple/android/music/library/fragments/LibraryActivityFragment;->c:I

    .line 37
    .line 38
    :goto_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-virtual {p1, v0, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    iput p1, p0, Lcom/apple/android/music/library/fragments/LibraryActivityFragment;->c:I

    .line 50
    .line 51
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->isDownloadedMusicMode()Z

    .line 52
    .line 53
    .line 54
    move-result p1

    .line 55
    const/4 v0, 0x1

    .line 56
    if-nez p1, :cond_1

    .line 57
    .line 58
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 67
    .line 68
    .line 69
    invoke-static {v1}, Lgc/d;->f(Landroid/content/Context;)Z

    .line 70
    .line 71
    .line 72
    move-result p1

    .line 73
    if-nez p1, :cond_2

    .line 74
    .line 75
    :cond_1
    move v2, v0

    .line 76
    :cond_2
    iput-boolean v2, p0, Lcom/apple/android/music/library/fragments/LibraryActivityFragment;->a:Z

    .line 77
    .line 78
    sget-object p1, LQb/a;->a:LQb/a;

    .line 79
    .line 80
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 81
    .line 82
    .line 83
    invoke-static {}, LQb/a;->h()Z

    .line 84
    .line 85
    .line 86
    move-result p1

    .line 87
    iput-boolean p1, p0, Lcom/apple/android/music/library/fragments/LibraryActivityFragment;->b:Z

    .line 88
    .line 89
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    const-string v1, "owner"

    .line 94
    .line 95
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {p1}, Le/i;->getViewModelStore()Landroidx/lifecycle/f0;

    .line 99
    .line 100
    .line 101
    move-result-object v1

    .line 102
    invoke-virtual {p1}, Le/i;->getDefaultViewModelProviderFactory()Landroidx/lifecycle/e0$c;

    .line 103
    .line 104
    .line 105
    move-result-object v2

    .line 106
    invoke-virtual {p1}, Le/i;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    const-string v3, "factory"

    .line 111
    .line 112
    invoke-static {v2, v3, v1, v2, p1}, LC3/k;->c(Landroidx/lifecycle/e0$c;Ljava/lang/String;Landroidx/lifecycle/f0;Landroidx/lifecycle/e0$c;Ls3/a;)Lu3/d;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    const-class v1, Lcom/apple/android/music/library/model/LibraryViewModel;

    .line 117
    .line 118
    invoke-static {v1}, Lni/a;->k(Ljava/lang/Class;)Lvi/d;

    .line 119
    .line 120
    .line 121
    move-result-object v1

    .line 122
    invoke-interface {v1}, Lvi/d;->h()Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v2

    .line 126
    if-eqz v2, :cond_3

    .line 127
    .line 128
    const-string v3, "androidx.lifecycle.ViewModelProvider.DefaultKey:"

    .line 129
    .line 130
    invoke-virtual {v3, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v2

    .line 134
    invoke-virtual {p1, v2, v1}, Lu3/d;->a(Ljava/lang/String;Lvi/d;)Landroidx/lifecycle/b0;

    .line 135
    .line 136
    .line 137
    move-result-object p1

    .line 138
    check-cast p1, Lcom/apple/android/music/library/model/LibraryViewModel;

    .line 139
    .line 140
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryActivityFragment;->f:Lcom/apple/android/music/library/model/LibraryViewModel;

    .line 141
    .line 142
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 143
    .line 144
    .line 145
    move-result-object p0

    .line 146
    new-instance p1, Ljc/a;

    .line 147
    .line 148
    invoke-direct {p1}, Ljc/a;-><init>()V

    .line 149
    .line 150
    .line 151
    invoke-virtual {p0, p1, v0}, Landroidx/fragment/app/G;->Y(Landroidx/fragment/app/G$m;Z)V

    .line 152
    .line 153
    .line 154
    return-void

    .line 155
    :cond_3
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 156
    .line 157
    const-string p1, "Local and anonymous classes can not be ViewModels"

    .line 158
    .line 159
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 160
    .line 161
    .line 162
    throw p0
.end method

.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 4

    .line 1
    invoke-super {p0, p1, p2, p3}, Lcom/apple/android/music/common/BaseActivityFragment;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;

    .line 2
    .line 3
    .line 4
    iget-boolean p3, p0, Lcom/apple/android/music/library/fragments/LibraryActivityFragment;->a:Z

    .line 5
    .line 6
    if-eqz p3, :cond_0

    .line 7
    .line 8
    const-string p3, "downloaded_music"

    .line 9
    .line 10
    invoke-virtual {p0, p3}, Lcom/apple/android/music/common/BaseActivityFragment;->pushPlayActivityFeatureName(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const-string p3, "library"

    .line 15
    .line 16
    invoke-virtual {p0, p3}, Lcom/apple/android/music/common/BaseActivityFragment;->setPlayActivityFeatureName(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    :goto_0
    iget-object p3, p0, Lcom/apple/android/music/library/fragments/LibraryActivityFragment;->d:Landroidx/databinding/ViewDataBinding;

    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    if-nez p3, :cond_1

    .line 23
    .line 24
    sget-object p3, Landroidx/databinding/g;->b:Lq8/W2;

    .line 25
    .line 26
    const v1, 0x7f0d003e

    .line 27
    .line 28
    .line 29
    invoke-static {p1, v1, p2, v0, p3}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryActivityFragment;->d:Landroidx/databinding/ViewDataBinding;

    .line 34
    .line 35
    iget-object p1, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 36
    .line 37
    check-cast p1, Landroid/view/ViewGroup;

    .line 38
    .line 39
    iput-object p1, p0, Lcom/apple/android/music/common/fragment/a;->rootView:Landroid/view/ViewGroup;

    .line 40
    .line 41
    :cond_1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    const-string p2, "LibraryFragment"

    .line 46
    .line 47
    invoke-virtual {p1, p2}, Landroidx/fragment/app/G;->E(Ljava/lang/String;)Landroidx/fragment/app/o;

    .line 48
    .line 49
    .line 50
    move-result-object p3

    .line 51
    check-cast p3, Lcom/apple/android/music/library/fragments/LibraryFragment;

    .line 52
    .line 53
    if-nez p3, :cond_2

    .line 54
    .line 55
    new-instance p3, Lcom/apple/android/music/library/fragments/LibraryFragment;

    .line 56
    .line 57
    invoke-direct {p3}, Lcom/apple/android/music/library/fragments/LibraryFragment;-><init>()V

    .line 58
    .line 59
    .line 60
    :cond_2
    new-instance v1, Landroid/os/Bundle;

    .line 61
    .line 62
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 63
    .line 64
    .line 65
    const-string v2, "intent_key_library_downloaded_music"

    .line 66
    .line 67
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->isDownloadedMusicMode()Z

    .line 68
    .line 69
    .line 70
    move-result v3

    .line 71
    invoke-virtual {v1, v2, v3}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->isAddMusicToPlaylistMode()Z

    .line 75
    .line 76
    .line 77
    move-result v2

    .line 78
    if-eqz v2, :cond_3

    .line 79
    .line 80
    const-string v2, "intent_key_library_add_music"

    .line 81
    .line 82
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->isAddMusicToPlaylistMode()Z

    .line 83
    .line 84
    .line 85
    move-result v3

    .line 86
    invoke-virtual {v1, v2, v3}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 87
    .line 88
    .line 89
    const-string v2, "intent_key_playlist_track_count"

    .line 90
    .line 91
    iget v3, p0, Lcom/apple/android/music/library/fragments/LibraryActivityFragment;->c:I

    .line 92
    .line 93
    invoke-virtual {v1, v2, v3}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 94
    .line 95
    .line 96
    :cond_3
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 97
    .line 98
    .line 99
    move-result-object v2

    .line 100
    const-string v3, "intent_key_show_offline_banner"

    .line 101
    .line 102
    invoke-virtual {v2, v3, v0}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 103
    .line 104
    .line 105
    move-result v2

    .line 106
    invoke-virtual {v1, v3, v2}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 110
    .line 111
    .line 112
    move-result-object v2

    .line 113
    if-eqz v2, :cond_4

    .line 114
    .line 115
    const-string v3, "playActivityFeatureName"

    .line 116
    .line 117
    invoke-virtual {v2, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v2

    .line 121
    if-eqz v2, :cond_4

    .line 122
    .line 123
    invoke-virtual {v1, v3, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    :cond_4
    invoke-virtual {p3, v1}, Landroidx/fragment/app/o;->setArguments(Landroid/os/Bundle;)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {p3}, Landroidx/fragment/app/o;->isAdded()Z

    .line 130
    .line 131
    .line 132
    invoke-virtual {p3}, Landroidx/fragment/app/o;->isAdded()Z

    .line 133
    .line 134
    .line 135
    move-result v1

    .line 136
    const/4 v2, 0x1

    .line 137
    if-nez v1, :cond_5

    .line 138
    .line 139
    invoke-virtual {p1}, Landroidx/fragment/app/G;->Q()Z

    .line 140
    .line 141
    .line 142
    move-result v1

    .line 143
    if-nez v1, :cond_5

    .line 144
    .line 145
    new-instance v1, Landroidx/fragment/app/a;

    .line 146
    .line 147
    invoke-direct {v1, p1}, Landroidx/fragment/app/a;-><init>(Landroidx/fragment/app/G;)V

    .line 148
    .line 149
    .line 150
    const p1, 0x7f0a06d2

    .line 151
    .line 152
    .line 153
    invoke-virtual {v1, p1, p3, p2, v2}, Landroidx/fragment/app/a;->d(ILandroidx/fragment/app/o;Ljava/lang/String;I)V

    .line 154
    .line 155
    .line 156
    invoke-virtual {v1, v0}, Landroidx/fragment/app/a;->h(Z)I

    .line 157
    .line 158
    .line 159
    :cond_5
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->isAutoPlay()Z

    .line 160
    .line 161
    .line 162
    move-result p1

    .line 163
    if-eqz p1, :cond_6

    .line 164
    .line 165
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryActivityFragment;->autoPlayContent()V

    .line 166
    .line 167
    .line 168
    :cond_6
    invoke-static {}, LA/b;->g()Z

    .line 169
    .line 170
    .line 171
    move-result p1

    .line 172
    if-eqz p1, :cond_7

    .line 173
    .line 174
    iget-boolean p1, p0, Lcom/apple/android/music/library/fragments/LibraryActivityFragment;->b:Z

    .line 175
    .line 176
    if-eqz p1, :cond_7

    .line 177
    .line 178
    invoke-static {}, Lja/Y;->g()Z

    .line 179
    .line 180
    .line 181
    move-result p1

    .line 182
    if-eqz p1, :cond_7

    .line 183
    .line 184
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryActivityFragment;->s1()V

    .line 185
    .line 186
    .line 187
    :cond_7
    iget-boolean p1, p0, Lcom/apple/android/music/library/fragments/LibraryActivityFragment;->e:Z

    .line 188
    .line 189
    if-eqz p1, :cond_8

    .line 190
    .line 191
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 192
    .line 193
    .line 194
    move-result-object p1

    .line 195
    sget-object p2, Lcom/apple/android/music/library/model/LibraryState;->LIBRARY_EDIT_CATEGORIES:Lcom/apple/android/music/library/model/LibraryState;

    .line 196
    .line 197
    if-eq p1, p2, :cond_8

    .line 198
    .line 199
    iget-boolean p1, p0, Lcom/apple/android/music/library/fragments/LibraryActivityFragment;->b:Z

    .line 200
    .line 201
    if-eqz p1, :cond_8

    .line 202
    .line 203
    invoke-virtual {p0, v2}, Lcom/apple/android/music/common/BaseActivityFragment;->setIsShowLibrarySectionEditMode(Z)V

    .line 204
    .line 205
    .line 206
    :cond_8
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryActivityFragment;->f:Lcom/apple/android/music/library/model/LibraryViewModel;

    .line 207
    .line 208
    invoke-virtual {p1}, Lcom/apple/android/music/library/model/LibraryViewModel;->getLibraryStateLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 209
    .line 210
    .line 211
    move-result-object p1

    .line 212
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 213
    .line 214
    .line 215
    move-result-object p2

    .line 216
    new-instance p3, Lcom/apple/android/music/library/fragments/LibraryActivityFragment$1;

    .line 217
    .line 218
    invoke-direct {p3, p0}, Lcom/apple/android/music/library/fragments/LibraryActivityFragment$1;-><init>(Lcom/apple/android/music/library/fragments/LibraryActivityFragment;)V

    .line 219
    .line 220
    .line 221
    invoke-virtual {p1, p2, p3}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 222
    .line 223
    .line 224
    const-string p1, "Library"

    .line 225
    .line 226
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onPageContentReady(Ljava/lang/String;)V

    .line 227
    .line 228
    .line 229
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryActivityFragment;->d:Landroidx/databinding/ViewDataBinding;

    .line 230
    .line 231
    iget-object p0, p0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 232
    .line 233
    return-object p0
.end method

.method public final onDestroy()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryActivityFragment;->f:Lcom/apple/android/music/library/model/LibraryViewModel;

    .line 3
    .line 4
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onDestroy()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final onDestroyView()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/apple/android/music/common/fragment/a;->rootView:Landroid/view/ViewGroup;

    .line 3
    .line 4
    iput-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryActivityFragment;->d:Landroidx/databinding/ViewDataBinding;

    .line 5
    .line 6
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onDestroyView()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final onDetach()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/o;->onDetach()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryActivityFragment;->g:Lcom/apple/android/music/library/fragments/d;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, LSh/a;->dispose()V

    .line 9
    .line 10
    .line 11
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryActivityFragment;->h:LHh/i;

    .line 12
    .line 13
    if-eqz p0, :cond_1

    .line 14
    .line 15
    invoke-static {p0}, LEh/b;->a(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 16
    .line 17
    .line 18
    :cond_1
    return-void
.end method

.method public final onFragmentChange(Z)V
    .locals 3

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onFragmentChange(Z)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-static {v0}, Lcom/apple/android/music/utils/f1;->j(Landroid/content/Context;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iget-object v0, v0, Landroidx/fragment/app/G;->c:Landroidx/fragment/app/Q;

    .line 19
    .line 20
    invoke-virtual {v0}, Landroidx/fragment/app/Q;->f()Ljava/util/List;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_1

    .line 33
    .line 34
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    check-cast v1, Landroidx/fragment/app/o;

    .line 39
    .line 40
    instance-of v2, v1, Lcom/apple/android/music/library/fragments/LibraryFragment;

    .line 41
    .line 42
    if-eqz v2, :cond_0

    .line 43
    .line 44
    check-cast v1, Lcom/apple/android/music/library/fragments/LibraryFragment;

    .line 45
    .line 46
    invoke-virtual {v1}, Lcom/apple/android/music/library/fragments/LibraryFragment;->J1()V

    .line 47
    .line 48
    .line 49
    iget-object v0, v1, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->d:Lcom/apple/android/music/common/BaseActivityFragmentViewModel;

    .line 50
    .line 51
    invoke-virtual {v1}, Lcom/apple/android/music/library/fragments/LibraryFragment;->getCallback()Lcom/apple/android/music/common/I0$b;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    invoke-super {p0, v0, v1, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onFragmentChange(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/common/I0$b;Z)V

    .line 56
    .line 57
    .line 58
    :cond_1
    return-void
.end method

.method public final onOptionsItemSelected(Landroid/view/MenuItem;)Z
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v0, v0, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 15
    .line 16
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->d0()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move v0, v1

    .line 22
    :goto_0
    if-eqz v0, :cond_1

    .line 23
    .line 24
    invoke-super {p0, p1}, Landroidx/fragment/app/o;->onOptionsItemSelected(Landroid/view/MenuItem;)Z

    .line 25
    .line 26
    .line 27
    move-result p0

    .line 28
    return p0

    .line 29
    :cond_1
    invoke-interface {p1}, Landroid/view/MenuItem;->getItemId()I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    const v2, 0x102002c

    .line 34
    .line 35
    .line 36
    const/4 v3, 0x1

    .line 37
    if-eq v0, v2, :cond_3

    .line 38
    .line 39
    const v1, 0x7f0a0772

    .line 40
    .line 41
    .line 42
    if-eq v0, v1, :cond_2

    .line 43
    .line 44
    invoke-super {p0, p1}, Landroidx/fragment/app/o;->onOptionsItemSelected(Landroid/view/MenuItem;)Z

    .line 45
    .line 46
    .line 47
    move-result p0

    .line 48
    return p0

    .line 49
    :cond_2
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    if-eqz p1, :cond_6

    .line 54
    .line 55
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getPlaylistSession()LJ9/a;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    if-eqz p1, :cond_6

    .line 60
    .line 61
    const/16 p1, 0x3d

    .line 62
    .line 63
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->notifyActivityOfEvent(I)V

    .line 64
    .line 65
    .line 66
    return v3

    .line 67
    :cond_3
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getPlaylistSession()LJ9/a;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    if-eqz v0, :cond_5

    .line 72
    .line 73
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    if-eqz v0, :cond_4

    .line 78
    .line 79
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getPlaylistSession()LJ9/a;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    if-eqz v0, :cond_4

    .line 84
    .line 85
    const/16 v0, 0x3e

    .line 86
    .line 87
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/BaseActivityFragment;->notifyActivityOfEvent(I)V

    .line 88
    .line 89
    .line 90
    :cond_4
    move v1, v3

    .line 91
    :cond_5
    if-eqz v1, :cond_7

    .line 92
    .line 93
    :cond_6
    return v3

    .line 94
    :cond_7
    invoke-super {p0, p1}, Landroidx/fragment/app/o;->onOptionsItemSelected(Landroid/view/MenuItem;)Z

    .line 95
    .line 96
    .line 97
    move-result p0

    .line 98
    return p0
.end method

.method public final onResume()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onResume()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryActivityFragment;->s1()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final onSaveInstanceState(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onSaveInstanceState(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const-string v0, "intent_key_library_downloaded_music"

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->isDownloadedMusicMode()Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    sget-object v0, Lcom/apple/android/music/library/model/LibraryState;->LIBRARY_EDIT_CATEGORIES:Lcom/apple/android/music/library/model/LibraryState;

    .line 18
    .line 19
    if-ne p0, v0, :cond_0

    .line 20
    .line 21
    const/4 p0, 0x1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 p0, 0x0

    .line 24
    :goto_0
    const-string v0, "intent_key_library_edit_sections"

    .line 25
    .line 26
    invoke-virtual {p1, v0, p0}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public final onStart()V
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/fragment/a;->onStart()V

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, Lcom/apple/android/music/library/fragments/LibraryActivityFragment;->b:Z

    .line 5
    .line 6
    sget-object v1, LQb/a;->a:LQb/a;

    .line 7
    .line 8
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    invoke-static {}, LQb/a;->h()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eq v0, v1, :cond_0

    .line 16
    .line 17
    invoke-static {}, LQb/a;->h()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    iput-boolean v0, p0, Lcom/apple/android/music/library/fragments/LibraryActivityFragment;->b:Z

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->invalidateOptionsMenu()V

    .line 24
    .line 25
    .line 26
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->isDownloadedMusicMode()Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-nez v0, :cond_2

    .line 31
    .line 32
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 41
    .line 42
    .line 43
    invoke-static {v1}, Lgc/d;->f(Landroid/content/Context;)Z

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    if-nez v0, :cond_1

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    const/4 v0, 0x0

    .line 51
    goto :goto_1

    .line 52
    :cond_2
    :goto_0
    const/4 v0, 0x1

    .line 53
    :goto_1
    iput-boolean v0, p0, Lcom/apple/android/music/library/fragments/LibraryActivityFragment;->a:Z

    .line 54
    .line 55
    return-void
.end method

.method public final onSubscriptionStatusUpdateEvent(LI7/b;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onSubscriptionStatusUpdateEvent(LI7/b;)V

    .line 2
    .line 3
    .line 4
    iget-boolean p1, p0, Lcom/apple/android/music/library/fragments/LibraryActivityFragment;->b:Z

    .line 5
    .line 6
    sget-object v0, LQb/a;->a:LQb/a;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    invoke-static {}, LQb/a;->h()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eq p1, v0, :cond_0

    .line 16
    .line 17
    invoke-static {}, LQb/a;->h()Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    iput-boolean p1, p0, Lcom/apple/android/music/library/fragments/LibraryActivityFragment;->b:Z

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryActivityFragment;->s1()V

    .line 24
    .line 25
    .line 26
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->invalidateOptionsMenu()V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public final onViewStateRestored(Landroid/os/Bundle;)V
    .locals 6

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/o;->onViewStateRestored(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/apple/android/music/common/fragment/a;->rootView:Landroid/view/ViewGroup;

    .line 5
    .line 6
    const v0, 0x7f0a06d2

    .line 7
    .line 8
    .line 9
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    check-cast p1, Landroid/view/ViewGroup;

    .line 14
    .line 15
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getChildCount()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    const/4 v1, 0x1

    .line 20
    if-le v0, v1, :cond_4

    .line 21
    .line 22
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getChildCount()I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    sub-int/2addr v0, v1

    .line 27
    :goto_0
    if-ltz v0, :cond_4

    .line 28
    .line 29
    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    add-int/lit8 v2, v0, -0x1

    .line 34
    .line 35
    :goto_1
    if-ltz v2, :cond_3

    .line 36
    .line 37
    invoke-virtual {p1, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    invoke-virtual {v3}, Landroid/view/View;->getId()I

    .line 42
    .line 43
    .line 44
    move-result v4

    .line 45
    invoke-virtual {v1}, Landroid/view/View;->getId()I

    .line 46
    .line 47
    .line 48
    move-result v5

    .line 49
    if-ne v4, v5, :cond_2

    .line 50
    .line 51
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 52
    .line 53
    .line 54
    move-result-object v4

    .line 55
    invoke-virtual {v3}, Landroid/view/View;->getId()I

    .line 56
    .line 57
    .line 58
    move-result v5

    .line 59
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    const v4, 0x7f0a06d3

    .line 63
    .line 64
    .line 65
    invoke-virtual {v3, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 66
    .line 67
    .line 68
    move-result-object v4

    .line 69
    check-cast v4, Landroidx/recyclerview/widget/RecyclerView;

    .line 70
    .line 71
    const v5, 0x7f0a06da

    .line 72
    .line 73
    .line 74
    invoke-virtual {v3, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 75
    .line 76
    .line 77
    move-result-object v3

    .line 78
    check-cast v3, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    .line 79
    .line 80
    if-eqz v3, :cond_0

    .line 81
    .line 82
    iget-boolean v5, v3, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->c:Z

    .line 83
    .line 84
    if-eqz v5, :cond_0

    .line 85
    .line 86
    const/4 v5, 0x0

    .line 87
    invoke-virtual {v3, v5}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setRefreshing(Z)V

    .line 88
    .line 89
    .line 90
    :cond_0
    if-eqz v4, :cond_1

    .line 91
    .line 92
    const/4 v3, 0x0

    .line 93
    invoke-virtual {v4, v3}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$f;)V

    .line 94
    .line 95
    .line 96
    :cond_1
    invoke-virtual {p1, v2}, Landroid/view/ViewGroup;->removeViewAt(I)V

    .line 97
    .line 98
    .line 99
    add-int/lit8 v0, v0, -0x1

    .line 100
    .line 101
    :cond_2
    add-int/lit8 v2, v2, -0x1

    .line 102
    .line 103
    goto :goto_1

    .line 104
    :cond_3
    add-int/lit8 v0, v0, -0x1

    .line 105
    .line 106
    goto :goto_0

    .line 107
    :cond_4
    return-void
.end method

.method public final r1()Lkc/a;
    .locals 5

    .line 1
    new-instance v0, Lkc/a;

    .line 2
    .line 3
    invoke-direct {v0}, Lkc/a;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->isAddMusicToPlaylistMode()Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    const v2, 0x7f14092e

    .line 11
    .line 12
    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    const v1, 0x7f1407f4

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0, v1}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->isDownloadedMusicMode()Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_1

    .line 28
    .line 29
    const v1, 0x7f140487

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, v1}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    iget-boolean v1, p0, Lcom/apple/android/music/library/fragments/LibraryActivityFragment;->b:Z

    .line 38
    .line 39
    if-eqz v1, :cond_2

    .line 40
    .line 41
    invoke-virtual {p0, v2}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    goto :goto_0

    .line 46
    :cond_2
    const-string v1, ""

    .line 47
    .line 48
    :goto_0
    iput-object v1, v0, Lkc/a;->a:Ljava/lang/String;

    .line 49
    .line 50
    const/4 v1, 0x1

    .line 51
    iput-boolean v1, v0, Lkc/a;->e:Z

    .line 52
    .line 53
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->isDownloadedMusicMode()Z

    .line 54
    .line 55
    .line 56
    move-result v3

    .line 57
    iput-boolean v3, v0, Lkc/a;->f:Z

    .line 58
    .line 59
    iget-boolean v3, p0, Lcom/apple/android/music/library/fragments/LibraryActivityFragment;->b:Z

    .line 60
    .line 61
    if-eqz v3, :cond_3

    .line 62
    .line 63
    invoke-virtual {p0, v2}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    iput-object v2, v0, Lkc/a;->a:Ljava/lang/String;

    .line 68
    .line 69
    const v2, 0x7f1407a4

    .line 70
    .line 71
    .line 72
    invoke-virtual {p0, v2}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    iput-object v2, v0, Lkc/a;->b:Ljava/lang/String;

    .line 77
    .line 78
    iput-boolean v1, v0, Lkc/a;->c:Z

    .line 79
    .line 80
    :cond_3
    iget-boolean v2, p0, Lcom/apple/android/music/library/fragments/LibraryActivityFragment;->b:Z

    .line 81
    .line 82
    const/4 v3, 0x0

    .line 83
    if-eqz v2, :cond_6

    .line 84
    .line 85
    invoke-static {}, LF9/o;->t()Z

    .line 86
    .line 87
    .line 88
    move-result v2

    .line 89
    if-nez v2, :cond_4

    .line 90
    .line 91
    goto :goto_1

    .line 92
    :cond_4
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 93
    .line 94
    .line 95
    move-result-object v2

    .line 96
    sget-object v4, Lcom/apple/android/music/library/model/LibraryState;->LIBRARY_EDIT_CATEGORIES:Lcom/apple/android/music/library/model/LibraryState;

    .line 97
    .line 98
    if-ne v2, v4, :cond_5

    .line 99
    .line 100
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 101
    .line 102
    .line 103
    move-result-object v2

    .line 104
    invoke-static {v2}, Lcom/apple/android/music/utils/f1;->d(Landroid/content/Context;)I

    .line 105
    .line 106
    .line 107
    move-result v2

    .line 108
    iput v2, v0, Lkc/a;->g:I

    .line 109
    .line 110
    const v2, 0x7f1405d8

    .line 111
    .line 112
    .line 113
    invoke-virtual {p0, v2}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v2

    .line 117
    iput-object v2, v0, Lkc/a;->b:Ljava/lang/String;

    .line 118
    .line 119
    iput-boolean v1, v0, Lkc/a;->c:Z

    .line 120
    .line 121
    iput-boolean v3, v0, Lkc/a;->e:Z

    .line 122
    .line 123
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 124
    .line 125
    .line 126
    move-result-object v1

    .line 127
    const v2, 0x7f060081

    .line 128
    .line 129
    .line 130
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getColor(I)I

    .line 131
    .line 132
    .line 133
    move-result v1

    .line 134
    iput v1, v0, Lkc/a;->d:I

    .line 135
    .line 136
    goto :goto_2

    .line 137
    :cond_5
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 138
    .line 139
    .line 140
    move-result-object v2

    .line 141
    invoke-static {v2}, Lcom/apple/android/music/utils/f1;->d(Landroid/content/Context;)I

    .line 142
    .line 143
    .line 144
    move-result v2

    .line 145
    iput v2, v0, Lkc/a;->g:I

    .line 146
    .line 147
    iput-boolean v1, v0, Lkc/a;->c:Z

    .line 148
    .line 149
    iput-boolean v1, v0, Lkc/a;->e:Z

    .line 150
    .line 151
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 152
    .line 153
    .line 154
    move-result-object v1

    .line 155
    const v2, 0x7f06042c

    .line 156
    .line 157
    .line 158
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getColor(I)I

    .line 159
    .line 160
    .line 161
    move-result v1

    .line 162
    iput v1, v0, Lkc/a;->d:I

    .line 163
    .line 164
    invoke-static {}, Lja/Y;->f()Z

    .line 165
    .line 166
    .line 167
    move-result v1

    .line 168
    iput-boolean v1, v0, Lkc/a;->f:Z

    .line 169
    .line 170
    goto :goto_2

    .line 171
    :cond_6
    :goto_1
    iput-boolean v3, v0, Lkc/a;->c:Z

    .line 172
    .line 173
    iput-boolean v3, v0, Lkc/a;->e:Z

    .line 174
    .line 175
    :goto_2
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->isAddMusicToPlaylistMode()Z

    .line 176
    .line 177
    .line 178
    return-object v0
.end method

.method public final s1()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/apple/android/music/utils/f1;->j(Landroid/content/Context;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/BaseActivityFragment;->setToolbarCollapseViewVisible(Z)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryActivityFragment;->r1()Lkc/a;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/BaseActivityFragment;->initializeToolbarCollapseViewVisible(Lkc/a;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method public final scrollToTop()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->isDownloadedMusicMode()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, Lcom/apple/android/music/utils/f1;->j(Landroid/content/Context;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->isAddMusicToPlaylistMode()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_1

    .line 22
    .line 23
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    const-string v0, "LibraryFragment"

    .line 28
    .line 29
    invoke-virtual {p0, v0}, Landroidx/fragment/app/G;->E(Ljava/lang/String;)Landroidx/fragment/app/o;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    check-cast p0, Lcom/apple/android/music/library/fragments/LibraryFragment;

    .line 34
    .line 35
    if-eqz p0, :cond_1

    .line 36
    .line 37
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryFragment;->scrollToTop()V

    .line 38
    .line 39
    .line 40
    :cond_1
    return-void
.end method
