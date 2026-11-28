.class public final Lcom/apple/android/music/common/actionsheet/e;
.super Lcom/apple/android/music/common/r;
.source "MusicApp"


# static fields
.field public static final synthetic g0:I


# instance fields
.field public final T:Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;

.field public final U:Ljava/util/ArrayList;

.field public final V:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/common/actionsheet/A;",
            ">;"
        }
    .end annotation
.end field

.field public final W:Lcom/apple/android/music/model/CollectionItemView;

.field public final X:Lcom/apple/android/music/model/CollectionItemView;

.field public final Y:Lcom/apple/android/music/common/actionsheet/J;

.field public final Z:LZ6/f;

.field public final a0:Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;

.field public final b0:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

.field public final c0:Lcom/apple/android/music/common/ActivityViewModel;

.field public final d0:LN8/q;

.field public final e0:Lk7/e;

.field public final f0:LAh/a;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 22

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    const/4 v2, 0x0

    .line 66
    invoke-direct {v0, v1, v2}, Lcom/apple/android/music/common/r;-><init>(Landroid/content/Context;LZ6/f;)V

    .line 67
    sget-object v3, Lcom/apple/android/music/common/actionsheet/A;->ADD_TO_LIBRARY:Lcom/apple/android/music/common/actionsheet/A;

    sget-object v4, Lcom/apple/android/music/common/actionsheet/A;->DELETE_FROM_LIBRARY:Lcom/apple/android/music/common/actionsheet/A;

    sget-object v5, Lcom/apple/android/music/common/actionsheet/A;->REMOVE:Lcom/apple/android/music/common/actionsheet/A;

    sget-object v6, Lcom/apple/android/music/common/actionsheet/A;->DOWNLOAD:Lcom/apple/android/music/common/actionsheet/A;

    sget-object v7, Lcom/apple/android/music/common/actionsheet/A;->UNDO_FAVORITE_ITEM:Lcom/apple/android/music/common/actionsheet/A;

    sget-object v8, Lcom/apple/android/music/common/actionsheet/A;->FAVORITE_ITEM:Lcom/apple/android/music/common/actionsheet/A;

    sget-object v9, Lcom/apple/android/music/common/actionsheet/A;->SUGGEST_LESS:Lcom/apple/android/music/common/actionsheet/A;

    sget-object v10, Lcom/apple/android/music/common/actionsheet/A;->UNDO_SUGGEST_LESS:Lcom/apple/android/music/common/actionsheet/A;

    sget-object v11, Lcom/apple/android/music/common/actionsheet/A;->ADD_TO_PLAYLIST:Lcom/apple/android/music/common/actionsheet/A;

    sget-object v12, Lcom/apple/android/music/common/actionsheet/A;->PIN_ARTIST:Lcom/apple/android/music/common/actionsheet/A;

    sget-object v13, Lcom/apple/android/music/common/actionsheet/A;->PIN_PLAYLIST:Lcom/apple/android/music/common/actionsheet/A;

    sget-object v14, Lcom/apple/android/music/common/actionsheet/A;->PIN_ALBUM:Lcom/apple/android/music/common/actionsheet/A;

    sget-object v15, Lcom/apple/android/music/common/actionsheet/A;->PIN_SONG:Lcom/apple/android/music/common/actionsheet/A;

    sget-object v16, Lcom/apple/android/music/common/actionsheet/A;->PIN_VIDEO:Lcom/apple/android/music/common/actionsheet/A;

    sget-object v17, Lcom/apple/android/music/common/actionsheet/A;->UNPIN_ARTIST:Lcom/apple/android/music/common/actionsheet/A;

    sget-object v18, Lcom/apple/android/music/common/actionsheet/A;->UNPIN_PLAYLIST:Lcom/apple/android/music/common/actionsheet/A;

    sget-object v19, Lcom/apple/android/music/common/actionsheet/A;->UNPIN_ALBUM:Lcom/apple/android/music/common/actionsheet/A;

    sget-object v20, Lcom/apple/android/music/common/actionsheet/A;->UNPIN_SONG:Lcom/apple/android/music/common/actionsheet/A;

    sget-object v21, Lcom/apple/android/music/common/actionsheet/A;->UNPIN_VIDEO:Lcom/apple/android/music/common/actionsheet/A;

    filled-new-array/range {v3 .. v21}, [Lcom/apple/android/music/common/actionsheet/A;

    move-result-object v3

    invoke-static {v3}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v3

    iput-object v3, v0, Lcom/apple/android/music/common/actionsheet/e;->V:Ljava/util/List;

    .line 68
    new-instance v3, LAh/a;

    invoke-direct {v3}, LAh/a;-><init>()V

    iput-object v3, v0, Lcom/apple/android/music/common/actionsheet/e;->f0:LAh/a;

    .line 69
    iput-object v2, v0, Lcom/apple/android/music/common/actionsheet/e;->T:Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;

    .line 70
    new-instance v3, Ljava/util/ArrayList;

    const/4 v4, 0x0

    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    iput-object v3, v0, Lcom/apple/android/music/common/actionsheet/e;->U:Ljava/util/ArrayList;

    move-object/from16 v3, p2

    .line 71
    iput-object v3, v0, Lcom/apple/android/music/common/actionsheet/e;->W:Lcom/apple/android/music/model/CollectionItemView;

    .line 72
    iput-object v2, v0, Lcom/apple/android/music/common/actionsheet/e;->X:Lcom/apple/android/music/model/CollectionItemView;

    .line 73
    iput-object v2, v0, Lcom/apple/android/music/common/actionsheet/e;->Y:Lcom/apple/android/music/common/actionsheet/J;

    .line 74
    iput-object v2, v0, Lcom/apple/android/music/common/actionsheet/e;->Z:LZ6/f;

    .line 75
    move-object v2, v1

    check-cast v2, Lk/d;

    .line 76
    const-string v3, "owner"

    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 77
    invoke-interface {v2}, Landroidx/lifecycle/g0;->getViewModelStore()Landroidx/lifecycle/f0;

    move-result-object v3

    .line 78
    invoke-interface {v2}, Landroidx/lifecycle/q;->getDefaultViewModelProviderFactory()Landroidx/lifecycle/e0$c;

    move-result-object v4

    .line 79
    invoke-interface {v2}, Landroidx/lifecycle/q;->getDefaultViewModelCreationExtras()Ls3/a;

    move-result-object v2

    .line 80
    const-string v5, "factory"

    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v5, "defaultCreationExtras"

    invoke-static {v2, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 81
    new-instance v5, Lu3/d;

    invoke-direct {v5, v3, v4, v2}, Lu3/d;-><init>(Landroidx/lifecycle/f0;Landroidx/lifecycle/e0$c;Ls3/a;)V

    .line 82
    const-class v2, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    invoke-static {v2}, Lni/a;->k(Ljava/lang/Class;)Lvi/d;

    move-result-object v2

    .line 83
    invoke-interface {v2}, Lvi/d;->h()Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_3

    .line 84
    const-string v4, "androidx.lifecycle.ViewModelProvider.DefaultKey:"

    invoke-virtual {v4, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    .line 85
    invoke-virtual {v5, v3, v2}, Lu3/d;->a(Ljava/lang/String;Lvi/d;)Landroidx/lifecycle/b0;

    move-result-object v2

    .line 86
    check-cast v2, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    iput-object v2, v0, Lcom/apple/android/music/common/actionsheet/e;->b0:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    .line 87
    instance-of v2, v1, Lcom/apple/android/music/common/activity/TopNavigationActivity;

    if-eqz v2, :cond_1

    .line 88
    check-cast v1, Lcom/apple/android/music/common/activity/TopNavigationActivity;

    invoke-virtual {v1}, Lcom/apple/android/music/common/activity/TopNavigationActivity;->Y0()Lcom/apple/android/music/common/BaseActivityFragment;

    move-result-object v1

    if-eqz v1, :cond_0

    goto :goto_0

    .line 89
    :cond_0
    new-instance v1, LN8/b;

    .line 90
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 91
    :goto_0
    iput-object v1, v0, Lcom/apple/android/music/common/actionsheet/e;->d0:LN8/q;

    goto :goto_1

    .line 92
    :cond_1
    instance-of v2, v1, LN8/q;

    if-eqz v2, :cond_2

    .line 93
    check-cast v1, LN8/q;

    iput-object v1, v0, Lcom/apple/android/music/common/actionsheet/e;->d0:LN8/q;

    goto :goto_1

    .line 94
    :cond_2
    new-instance v1, LN8/b;

    .line 95
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 96
    iput-object v1, v0, Lcom/apple/android/music/common/actionsheet/e;->d0:LN8/q;

    .line 97
    :goto_1
    new-instance v1, LN8/d;

    invoke-direct {v1}, LN8/d;-><init>()V

    .line 98
    new-instance v1, Lk7/e;

    invoke-direct {v1}, Lk7/e;-><init>()V

    iput-object v1, v0, Lcom/apple/android/music/common/actionsheet/e;->e0:Lk7/e;

    return-void

    .line 99
    :cond_3
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Local and anonymous classes can not be ViewModels"

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public constructor <init>(Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;Ljava/util/ArrayList;Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/CollectionItemView;LZ6/f;LF9/a;ZLcom/apple/android/music/common/actionsheet/J;)V
    .locals 22

    move-object/from16 v0, p0

    .line 1
    invoke-virtual/range {p1 .. p1}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    move-result-object v1

    const/4 v2, 0x0

    .line 2
    invoke-direct {v0, v1, v2}, Lcom/apple/android/music/common/r;-><init>(Landroid/content/Context;LZ6/f;)V

    .line 3
    sget-object v3, Lcom/apple/android/music/common/actionsheet/A;->ADD_TO_LIBRARY:Lcom/apple/android/music/common/actionsheet/A;

    sget-object v4, Lcom/apple/android/music/common/actionsheet/A;->DELETE_FROM_LIBRARY:Lcom/apple/android/music/common/actionsheet/A;

    sget-object v5, Lcom/apple/android/music/common/actionsheet/A;->REMOVE:Lcom/apple/android/music/common/actionsheet/A;

    sget-object v6, Lcom/apple/android/music/common/actionsheet/A;->DOWNLOAD:Lcom/apple/android/music/common/actionsheet/A;

    sget-object v7, Lcom/apple/android/music/common/actionsheet/A;->UNDO_FAVORITE_ITEM:Lcom/apple/android/music/common/actionsheet/A;

    sget-object v8, Lcom/apple/android/music/common/actionsheet/A;->FAVORITE_ITEM:Lcom/apple/android/music/common/actionsheet/A;

    sget-object v9, Lcom/apple/android/music/common/actionsheet/A;->SUGGEST_LESS:Lcom/apple/android/music/common/actionsheet/A;

    sget-object v10, Lcom/apple/android/music/common/actionsheet/A;->UNDO_SUGGEST_LESS:Lcom/apple/android/music/common/actionsheet/A;

    sget-object v11, Lcom/apple/android/music/common/actionsheet/A;->ADD_TO_PLAYLIST:Lcom/apple/android/music/common/actionsheet/A;

    sget-object v12, Lcom/apple/android/music/common/actionsheet/A;->PIN_ARTIST:Lcom/apple/android/music/common/actionsheet/A;

    sget-object v13, Lcom/apple/android/music/common/actionsheet/A;->PIN_PLAYLIST:Lcom/apple/android/music/common/actionsheet/A;

    sget-object v14, Lcom/apple/android/music/common/actionsheet/A;->PIN_ALBUM:Lcom/apple/android/music/common/actionsheet/A;

    sget-object v15, Lcom/apple/android/music/common/actionsheet/A;->PIN_SONG:Lcom/apple/android/music/common/actionsheet/A;

    sget-object v16, Lcom/apple/android/music/common/actionsheet/A;->PIN_VIDEO:Lcom/apple/android/music/common/actionsheet/A;

    sget-object v17, Lcom/apple/android/music/common/actionsheet/A;->UNPIN_ARTIST:Lcom/apple/android/music/common/actionsheet/A;

    sget-object v18, Lcom/apple/android/music/common/actionsheet/A;->UNPIN_PLAYLIST:Lcom/apple/android/music/common/actionsheet/A;

    sget-object v19, Lcom/apple/android/music/common/actionsheet/A;->UNPIN_ALBUM:Lcom/apple/android/music/common/actionsheet/A;

    sget-object v20, Lcom/apple/android/music/common/actionsheet/A;->UNPIN_SONG:Lcom/apple/android/music/common/actionsheet/A;

    sget-object v21, Lcom/apple/android/music/common/actionsheet/A;->UNPIN_VIDEO:Lcom/apple/android/music/common/actionsheet/A;

    filled-new-array/range {v3 .. v21}, [Lcom/apple/android/music/common/actionsheet/A;

    move-result-object v1

    invoke-static {v1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    iput-object v1, v0, Lcom/apple/android/music/common/actionsheet/e;->V:Ljava/util/List;

    .line 4
    new-instance v1, LAh/a;

    invoke-direct {v1}, LAh/a;-><init>()V

    iput-object v1, v0, Lcom/apple/android/music/common/actionsheet/e;->f0:LAh/a;

    move-object/from16 v2, p1

    .line 5
    iput-object v2, v0, Lcom/apple/android/music/common/actionsheet/e;->T:Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;

    move-object/from16 v3, p2

    .line 6
    iput-object v3, v0, Lcom/apple/android/music/common/actionsheet/e;->U:Ljava/util/ArrayList;

    move-object/from16 v3, p3

    .line 7
    iput-object v3, v0, Lcom/apple/android/music/common/actionsheet/e;->W:Lcom/apple/android/music/model/CollectionItemView;

    move-object/from16 v3, p4

    .line 8
    iput-object v3, v0, Lcom/apple/android/music/common/actionsheet/e;->X:Lcom/apple/android/music/model/CollectionItemView;

    move-object/from16 v3, p8

    .line 9
    iput-object v3, v0, Lcom/apple/android/music/common/actionsheet/e;->Y:Lcom/apple/android/music/common/actionsheet/J;

    move-object/from16 v3, p5

    .line 10
    iput-object v3, v0, Lcom/apple/android/music/common/actionsheet/e;->Z:LZ6/f;

    move-object/from16 v3, p6

    .line 11
    iput-object v3, v0, Lcom/apple/android/music/common/r;->x:LF9/a;

    move/from16 v3, p7

    .line 12
    iput-boolean v3, v0, Lcom/apple/android/music/common/r;->H:Z

    .line 13
    invoke-virtual {v2}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    move-result-object v3

    check-cast v3, Lk/d;

    .line 14
    const-string v4, "owner"

    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    invoke-virtual {v3}, Le/i;->getViewModelStore()Landroidx/lifecycle/f0;

    move-result-object v5

    .line 16
    invoke-virtual {v3}, Le/i;->getDefaultViewModelProviderFactory()Landroidx/lifecycle/e0$c;

    move-result-object v6

    .line 17
    invoke-virtual {v3}, Le/i;->getDefaultViewModelCreationExtras()Ls3/a;

    move-result-object v3

    .line 18
    const-string v7, "factory"

    .line 19
    invoke-static {v6, v7, v5, v6, v3}, LC3/k;->c(Landroidx/lifecycle/e0$c;Ljava/lang/String;Landroidx/lifecycle/f0;Landroidx/lifecycle/e0$c;Ls3/a;)Lu3/d;

    move-result-object v3

    .line 20
    const-class v5, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    invoke-static {v5}, Lni/a;->k(Ljava/lang/Class;)Lvi/d;

    move-result-object v5

    .line 21
    invoke-interface {v5}, Lvi/d;->h()Ljava/lang/String;

    move-result-object v6

    .line 22
    const-string v8, "Local and anonymous classes can not be ViewModels"

    if-eqz v6, :cond_6

    .line 23
    const-string v9, "androidx.lifecycle.ViewModelProvider.DefaultKey:"

    invoke-virtual {v9, v6}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    .line 24
    invoke-virtual {v3, v6, v5}, Lu3/d;->a(Ljava/lang/String;Lvi/d;)Landroidx/lifecycle/b0;

    move-result-object v3

    .line 25
    check-cast v3, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    iput-object v3, v0, Lcom/apple/android/music/common/actionsheet/e;->b0:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    .line 26
    invoke-virtual {v2}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    move-result-object v3

    check-cast v3, Lk/d;

    .line 27
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    invoke-virtual {v3}, Le/i;->getViewModelStore()Landroidx/lifecycle/f0;

    move-result-object v5

    .line 29
    invoke-virtual {v3}, Le/i;->getDefaultViewModelProviderFactory()Landroidx/lifecycle/e0$c;

    move-result-object v6

    .line 30
    invoke-virtual {v3}, Le/i;->getDefaultViewModelCreationExtras()Ls3/a;

    move-result-object v3

    .line 31
    invoke-static {v6, v7, v5, v6, v3}, LC3/k;->c(Landroidx/lifecycle/e0$c;Ljava/lang/String;Landroidx/lifecycle/f0;Landroidx/lifecycle/e0$c;Ls3/a;)Lu3/d;

    move-result-object v3

    .line 32
    const-class v5, Lcom/apple/android/music/common/ActivityViewModel;

    invoke-static {v5}, Lni/a;->k(Ljava/lang/Class;)Lvi/d;

    move-result-object v5

    .line 33
    invoke-interface {v5}, Lvi/d;->h()Ljava/lang/String;

    move-result-object v6

    if-eqz v6, :cond_5

    .line 34
    invoke-virtual {v9, v6}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    .line 35
    invoke-virtual {v3, v6, v5}, Lu3/d;->a(Ljava/lang/String;Lvi/d;)Landroidx/lifecycle/b0;

    move-result-object v3

    .line 36
    check-cast v3, Lcom/apple/android/music/common/ActivityViewModel;

    iput-object v3, v0, Lcom/apple/android/music/common/actionsheet/e;->c0:Lcom/apple/android/music/common/ActivityViewModel;

    .line 37
    invoke-virtual {v2}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    move-result-object v3

    check-cast v3, Lk/d;

    .line 38
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    invoke-virtual {v3}, Le/i;->getViewModelStore()Landroidx/lifecycle/f0;

    move-result-object v4

    .line 40
    invoke-virtual {v3}, Le/i;->getDefaultViewModelProviderFactory()Landroidx/lifecycle/e0$c;

    move-result-object v5

    .line 41
    invoke-virtual {v3}, Le/i;->getDefaultViewModelCreationExtras()Ls3/a;

    move-result-object v3

    .line 42
    invoke-static {v5, v7, v4, v5, v3}, LC3/k;->c(Landroidx/lifecycle/e0$c;Ljava/lang/String;Landroidx/lifecycle/f0;Landroidx/lifecycle/e0$c;Ls3/a;)Lu3/d;

    move-result-object v3

    .line 43
    const-class v4, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;

    invoke-static {v4}, Lni/a;->k(Ljava/lang/Class;)Lvi/d;

    move-result-object v4

    .line 44
    invoke-interface {v4}, Lvi/d;->h()Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_4

    .line 45
    invoke-virtual {v9, v5}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    .line 46
    invoke-virtual {v3, v5, v4}, Lu3/d;->a(Ljava/lang/String;Lvi/d;)Landroidx/lifecycle/b0;

    move-result-object v3

    .line 47
    check-cast v3, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;

    iput-object v3, v0, Lcom/apple/android/music/common/actionsheet/e;->a0:Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;

    .line 48
    invoke-virtual {v2}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    move-result-object v3

    instance-of v3, v3, Lcom/apple/android/music/common/activity/TopNavigationActivity;

    if-eqz v3, :cond_1

    .line 49
    invoke-virtual {v2}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    move-result-object v3

    check-cast v3, Lcom/apple/android/music/common/activity/TopNavigationActivity;

    invoke-virtual {v3}, Lcom/apple/android/music/common/activity/TopNavigationActivity;->Y0()Lcom/apple/android/music/common/BaseActivityFragment;

    move-result-object v3

    if-eqz v3, :cond_0

    goto :goto_0

    .line 50
    :cond_0
    new-instance v3, LN8/b;

    .line 51
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 52
    :goto_0
    iput-object v3, v0, Lcom/apple/android/music/common/actionsheet/e;->d0:LN8/q;

    goto :goto_1

    .line 53
    :cond_1
    invoke-virtual {v2}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    move-result-object v3

    instance-of v3, v3, LN8/q;

    if-eqz v3, :cond_2

    .line 54
    invoke-virtual {v2}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    move-result-object v3

    check-cast v3, LN8/q;

    iput-object v3, v0, Lcom/apple/android/music/common/actionsheet/e;->d0:LN8/q;

    goto :goto_1

    .line 55
    :cond_2
    new-instance v3, LN8/b;

    .line 56
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 57
    iput-object v3, v0, Lcom/apple/android/music/common/actionsheet/e;->d0:LN8/q;

    .line 58
    :goto_1
    new-instance v3, LN8/d;

    invoke-direct {v3}, LN8/d;-><init>()V

    .line 59
    new-instance v3, Lk7/e;

    invoke-direct {v3}, Lk7/e;-><init>()V

    iput-object v3, v0, Lcom/apple/android/music/common/actionsheet/e;->e0:Lk7/e;

    .line 60
    invoke-virtual {v2}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    move-result-object v0

    instance-of v0, v0, Lcom/apple/android/music/common/activity/TopNavigationActivity;

    if-eqz v0, :cond_3

    .line 61
    invoke-virtual {v2}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    move-result-object v0

    check-cast v0, Lcom/apple/android/music/common/activity/TopNavigationActivity;

    invoke-virtual {v0}, Lcom/apple/android/music/common/activity/TopNavigationActivity;->Y0()Lcom/apple/android/music/common/BaseActivityFragment;

    move-result-object v0

    if-eqz v0, :cond_3

    .line 62
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getLifecycle()Landroidx/lifecycle/u;

    move-result-object v2

    new-instance v3, Lcom/apple/android/music/common/f;

    sget-object v4, Landroidx/lifecycle/u$b;->DESTROYED:Landroidx/lifecycle/u$b;

    invoke-direct {v3, v0, v4, v1}, Lcom/apple/android/music/common/f;-><init>(Landroidx/lifecycle/C;Landroidx/lifecycle/u$b;LAh/a;)V

    invoke-virtual {v2, v3}, Landroidx/lifecycle/u;->a(Landroidx/lifecycle/B;)V

    :cond_3
    return-void

    .line 63
    :cond_4
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-direct {v0, v8}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 64
    :cond_5
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-direct {v0, v8}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 65
    :cond_6
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-direct {v0, v8}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static C0(Lcom/apple/android/music/common/actionsheet/J;Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/BaseContentItem;Z)V
    .locals 6

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 5
    .line 6
    .line 7
    const v1, 0x7f140425

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    sget-object v2, Lcom/apple/android/music/commerce/fragments/b$e;->VERTICAL:Lcom/apple/android/music/commerce/fragments/b$e;

    .line 15
    .line 16
    new-instance v3, Lcom/apple/android/music/commerce/fragments/b$d;

    .line 17
    .line 18
    const v4, 0x7f140439

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v4

    .line 25
    new-instance v5, Lcom/apple/android/music/common/actionsheet/e$b;

    .line 26
    .line 27
    invoke-direct {v5, p0, p1, p2, p3}, Lcom/apple/android/music/common/actionsheet/e$b;-><init>(Lcom/apple/android/music/common/actionsheet/J;Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/BaseContentItem;Z)V

    .line 28
    .line 29
    .line 30
    invoke-direct {v3, v4, v5}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    new-instance p0, Lcom/apple/android/music/commerce/fragments/b$d;

    .line 37
    .line 38
    const p2, 0x7f140295

    .line 39
    .line 40
    .line 41
    invoke-virtual {p1, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    const/4 p3, 0x0

    .line 46
    invoke-direct {p0, p2, p3}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 47
    .line 48
    .line 49
    invoke-static {v0, p0}, LI6/P;->d(Ljava/util/ArrayList;Lcom/apple/android/music/commerce/fragments/b$d;)Lcom/apple/android/music/commerce/fragments/b$c;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    iput-object v1, p0, Lcom/apple/android/music/commerce/fragments/b$c;->b:Ljava/lang/String;

    .line 54
    .line 55
    iput-object v0, p0, Lcom/apple/android/music/commerce/fragments/b$c;->c:Ljava/util/ArrayList;

    .line 56
    .line 57
    const/4 p2, 0x1

    .line 58
    iput-boolean p2, p0, Lcom/apple/android/music/commerce/fragments/b$c;->d:Z

    .line 59
    .line 60
    if-eqz v2, :cond_0

    .line 61
    .line 62
    iput-object v2, p0, Lcom/apple/android/music/commerce/fragments/b$c;->f:Lcom/apple/android/music/commerce/fragments/b$e;

    .line 63
    .line 64
    :cond_0
    invoke-virtual {p1, p0}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->l0(Lcom/apple/android/music/commerce/fragments/b$c;)V

    .line 65
    .line 66
    .line 67
    return-void
.end method

.method public static w0(Lcom/apple/android/music/common/actionsheet/e;Lcom/apple/android/medialibrary/library/MediaLibrary$b;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Lja/Y;->q(Lcom/apple/android/medialibrary/library/MediaLibrary$b;)V

    .line 5
    .line 6
    .line 7
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    if-nez p0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    check-cast p0, Lcom/apple/android/medialibrary/library/a;

    .line 15
    .line 16
    iget-object v0, p0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 17
    .line 18
    sget-object v1, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->INITIALIZED:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 19
    .line 20
    if-ne v0, v1, :cond_1

    .line 21
    .line 22
    invoke-virtual {p0, p1}, Lcom/apple/android/medialibrary/library/a;->I(Lcom/apple/android/medialibrary/library/MediaLibrary$b;)Lzh/m;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    new-instance p1, LH/a;

    .line 27
    .line 28
    const/4 v0, 0x6

    .line 29
    invoke-direct {p1, v0}, LH/a;-><init>(I)V

    .line 30
    .line 31
    .line 32
    new-instance v0, Lcom/apple/android/music/common/D0;

    .line 33
    .line 34
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0}, Lcom/apple/android/music/common/D0;->a()Lcom/apple/android/music/common/D0$a;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {p0, p1, v0}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 42
    .line 43
    .line 44
    :cond_1
    :goto_0
    return-void
.end method

.method public static x0(I)Ljava/util/HashMap;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, LN8/c;->Companion:LN8/c$c;

    .line 7
    .line 8
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    invoke-static {p0}, LN8/c$c;->a(I)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    const-string v1, "kind"

    .line 16
    .line 17
    invoke-virtual {v0, v1, p0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    new-instance p0, Ljava/util/HashMap;

    .line 21
    .line 22
    invoke-direct {p0}, Ljava/util/HashMap;-><init>()V

    .line 23
    .line 24
    .line 25
    const-string v1, "actionDetails"

    .line 26
    .line 27
    invoke-virtual {p0, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    return-object p0
.end method

.method public static y0(Lcom/apple/android/music/model/CollectionItemView;)Ljava/util/ArrayList;
    .locals 3

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    return-object p0

    .line 5
    :cond_0
    new-instance v0, Ljava/util/HashMap;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 8
    .line 9
    .line 10
    const-string v1, "id"

    .line 11
    .line 12
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    const-string v2, "locationPosition"

    .line 25
    .line 26
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    const-string v1, "locationType"

    .line 30
    .line 31
    const-string v2, "Shelf"

    .line 32
    .line 33
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    const-string v1, "name"

    .line 37
    .line 38
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 46
    .line 47
    .line 48
    move-result p0

    .line 49
    sget-object v1, LN8/c;->Companion:LN8/c$c;

    .line 50
    .line 51
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 52
    .line 53
    .line 54
    invoke-static {p0}, LN8/c$c;->a(I)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    const-string v1, "kind"

    .line 59
    .line 60
    invoke-virtual {v0, v1, p0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    new-instance p0, Ljava/util/ArrayList;

    .line 64
    .line 65
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    return-object p0
.end method


# virtual methods
.method public final A0(Landroid/view/View;Lcom/apple/android/music/model/CollectionItemView;Ljava/lang/Boolean;)V
    .locals 9

    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "intent_destination_id"

    .line 7
    .line 8
    const v2, 0x7f0a0944

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 12
    .line 13
    .line 14
    invoke-static {v0}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt;->b(Landroid/os/Bundle;)V

    .line 15
    .line 16
    .line 17
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    const-string v3, "songId"

    .line 22
    .line 23
    const-string v4, "connect_post_id"

    .line 24
    .line 25
    const/4 v5, 0x1

    .line 26
    const-string v6, "concern_type"

    .line 27
    .line 28
    if-eq v2, v5, :cond_5

    .line 29
    .line 30
    const/4 p0, 0x4

    .line 31
    if-eq v2, p0, :cond_4

    .line 32
    .line 33
    const/4 p0, 0x6

    .line 34
    if-eq v2, p0, :cond_2

    .line 35
    .line 36
    const/16 p0, 0x25

    .line 37
    .line 38
    if-eq v2, p0, :cond_1

    .line 39
    .line 40
    const/16 p0, 0x37

    .line 41
    .line 42
    if-ne v2, p0, :cond_0

    .line 43
    .line 44
    sget-object p0, Ll8/a;->CONCERN_TYPE_QUERY_CONTEXT:Ll8/a;

    .line 45
    .line 46
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    invoke-virtual {v0, v6, p0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    const-string p0, "intent_key_report_a_concern_item"

    .line 54
    .line 55
    invoke-virtual {v0, p0, p2}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 56
    .line 57
    .line 58
    goto/16 :goto_2

    .line 59
    .line 60
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 61
    .line 62
    new-instance p1, Ljava/lang/StringBuilder;

    .line 63
    .line 64
    const-string p3, "Source item content type not recognized: "

    .line 65
    .line 66
    invoke-direct {p1, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 70
    .line 71
    .line 72
    move-result p2

    .line 73
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    throw p0

    .line 84
    :cond_1
    sget-object p0, Ll8/a;->CONCERN_TYPE_PROFILE:Ll8/a;

    .line 85
    .line 86
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    invoke-virtual {v0, v6, p0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    invoke-virtual {v0, v4, p0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    goto/16 :goto_2

    .line 101
    .line 102
    :cond_2
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 103
    .line 104
    .line 105
    move-result p0

    .line 106
    if-eqz p0, :cond_c

    .line 107
    .line 108
    sget-object p0, Ll8/a;->CONCERN_TYPE_CREDIT_ARTIST:Ll8/a;

    .line 109
    .line 110
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object p0

    .line 114
    invoke-virtual {v0, v6, p0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    instance-of p0, p2, Lcom/apple/android/music/model/ArtistCollectionItem;

    .line 118
    .line 119
    if-eqz p0, :cond_3

    .line 120
    .line 121
    move-object p0, p2

    .line 122
    check-cast p0, Lcom/apple/android/music/model/ArtistCollectionItem;

    .line 123
    .line 124
    invoke-virtual {p0}, Lcom/apple/android/music/model/ArtistCollectionItem;->getCreditSongId()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object p0

    .line 128
    invoke-virtual {v0, v3, p0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 129
    .line 130
    .line 131
    :cond_3
    const-string p0, "artistId"

    .line 132
    .line 133
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object p2

    .line 137
    invoke-virtual {v0, p0, p2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    goto/16 :goto_2

    .line 141
    .line 142
    :cond_4
    sget-object p0, Ll8/a;->CONCERN_TYPE_SHARED_PLAYLIST:Ll8/a;

    .line 143
    .line 144
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object p0

    .line 148
    invoke-virtual {v0, v6, p0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 149
    .line 150
    .line 151
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object p0

    .line 155
    invoke-virtual {v0, v4, p0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    goto/16 :goto_2

    .line 159
    .line 160
    :cond_5
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 161
    .line 162
    .line 163
    move-result p3

    .line 164
    if-eqz p3, :cond_6

    .line 165
    .line 166
    sget-object p0, Ll8/a;->CONCERN_TYPE_CREDITS:Ll8/a;

    .line 167
    .line 168
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object p0

    .line 172
    invoke-virtual {v0, v6, p0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 173
    .line 174
    .line 175
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object p0

    .line 179
    invoke-virtual {v0, v3, p0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 180
    .line 181
    .line 182
    goto/16 :goto_2

    .line 183
    .line 184
    :cond_6
    sget-object p3, Ll8/a;->CONCERN_TYPE_LYRICS:Ll8/a;

    .line 185
    .line 186
    invoke-virtual {p3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object p3

    .line 190
    invoke-virtual {v0, v6, p3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 191
    .line 192
    .line 193
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 194
    .line 195
    .line 196
    move-result-object p3

    .line 197
    invoke-virtual {v0, v4, p3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 198
    .line 199
    .line 200
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 201
    .line 202
    .line 203
    move-result-object p0

    .line 204
    instance-of p3, p0, Lcom/apple/android/music/common/activity/TopNavigationActivity;

    .line 205
    .line 206
    const-string v2, "Local and anonymous classes can not be ViewModels"

    .line 207
    .line 208
    const-string v3, "androidx.lifecycle.ViewModelProvider.DefaultKey:"

    .line 209
    .line 210
    const-string v4, "factory"

    .line 211
    .line 212
    const-string v5, "owner"

    .line 213
    .line 214
    if-eqz p3, :cond_8

    .line 215
    .line 216
    move-object p3, p0

    .line 217
    check-cast p3, Lcom/apple/android/music/common/activity/TopNavigationActivity;

    .line 218
    .line 219
    invoke-virtual {p3}, Lcom/apple/android/music/common/activity/TopNavigationActivity;->Z0()Lcom/apple/android/music/common/BaseActivityFragment;

    .line 220
    .line 221
    .line 222
    move-result-object p3

    .line 223
    instance-of v6, p3, Lcom/apple/android/music/lyrics/StaticLyricsFragment;

    .line 224
    .line 225
    if-eqz v6, :cond_8

    .line 226
    .line 227
    invoke-static {p3, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 228
    .line 229
    .line 230
    invoke-interface {p3}, Landroidx/lifecycle/g0;->getViewModelStore()Landroidx/lifecycle/f0;

    .line 231
    .line 232
    .line 233
    move-result-object v6

    .line 234
    invoke-interface {p3}, Landroidx/lifecycle/q;->getDefaultViewModelProviderFactory()Landroidx/lifecycle/e0$c;

    .line 235
    .line 236
    .line 237
    move-result-object v7

    .line 238
    invoke-interface {p3}, Landroidx/lifecycle/q;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 239
    .line 240
    .line 241
    move-result-object p3

    .line 242
    const-string v8, "store"

    .line 243
    .line 244
    invoke-static {v6, v8}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 245
    .line 246
    .line 247
    invoke-static {v7, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 248
    .line 249
    .line 250
    const-string v8, "defaultCreationExtras"

    .line 251
    .line 252
    invoke-static {p3, v8, v6, v7, p3}, LB3/b;->b(Ls3/a;Ljava/lang/String;Landroidx/lifecycle/f0;Landroidx/lifecycle/e0$c;Ls3/a;)Lu3/d;

    .line 253
    .line 254
    .line 255
    move-result-object p3

    .line 256
    const-class v6, Lcom/apple/android/music/lyrics/StaticLyricsViewModel;

    .line 257
    .line 258
    invoke-static {v6}, Lni/a;->k(Ljava/lang/Class;)Lvi/d;

    .line 259
    .line 260
    .line 261
    move-result-object v6

    .line 262
    invoke-interface {v6}, Lvi/d;->h()Ljava/lang/String;

    .line 263
    .line 264
    .line 265
    move-result-object v7

    .line 266
    if-eqz v7, :cond_7

    .line 267
    .line 268
    invoke-virtual {v3, v7}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 269
    .line 270
    .line 271
    move-result-object v7

    .line 272
    invoke-virtual {p3, v7, v6}, Lu3/d;->a(Ljava/lang/String;Lvi/d;)Landroidx/lifecycle/b0;

    .line 273
    .line 274
    .line 275
    move-result-object p3

    .line 276
    check-cast p3, Lcom/apple/android/music/lyrics/StaticLyricsViewModel;

    .line 277
    .line 278
    invoke-virtual {p3}, Lcom/apple/android/music/lyrics/StaticLyricsViewModel;->getLyricsId()Ljava/lang/String;

    .line 279
    .line 280
    .line 281
    move-result-object p3

    .line 282
    goto :goto_0

    .line 283
    :cond_7
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 284
    .line 285
    invoke-direct {p0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 286
    .line 287
    .line 288
    throw p0

    .line 289
    :cond_8
    const/4 p3, 0x0

    .line 290
    :goto_0
    if-nez p3, :cond_a

    .line 291
    .line 292
    invoke-static {p0, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 293
    .line 294
    .line 295
    invoke-virtual {p0}, Le/i;->getViewModelStore()Landroidx/lifecycle/f0;

    .line 296
    .line 297
    .line 298
    move-result-object p3

    .line 299
    invoke-virtual {p0}, Le/i;->getDefaultViewModelProviderFactory()Landroidx/lifecycle/e0$c;

    .line 300
    .line 301
    .line 302
    move-result-object v5

    .line 303
    invoke-virtual {p0}, Le/i;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 304
    .line 305
    .line 306
    move-result-object p0

    .line 307
    invoke-static {v5, v4, p3, v5, p0}, LC3/k;->c(Landroidx/lifecycle/e0$c;Ljava/lang/String;Landroidx/lifecycle/f0;Landroidx/lifecycle/e0$c;Ls3/a;)Lu3/d;

    .line 308
    .line 309
    .line 310
    move-result-object p0

    .line 311
    const-class p3, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    .line 312
    .line 313
    invoke-static {p3}, Lni/a;->k(Ljava/lang/Class;)Lvi/d;

    .line 314
    .line 315
    .line 316
    move-result-object p3

    .line 317
    invoke-interface {p3}, Lvi/d;->h()Ljava/lang/String;

    .line 318
    .line 319
    .line 320
    move-result-object v4

    .line 321
    if-eqz v4, :cond_9

    .line 322
    .line 323
    invoke-virtual {v3, v4}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 324
    .line 325
    .line 326
    move-result-object v2

    .line 327
    invoke-virtual {p0, v2, p3}, Lu3/d;->a(Ljava/lang/String;Lvi/d;)Landroidx/lifecycle/b0;

    .line 328
    .line 329
    .line 330
    move-result-object p0

    .line 331
    check-cast p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    .line 332
    .line 333
    invoke-virtual {p0}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->getCurrentLyricsId()Ljava/lang/String;

    .line 334
    .line 335
    .line 336
    move-result-object p3

    .line 337
    goto :goto_1

    .line 338
    :cond_9
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 339
    .line 340
    invoke-direct {p0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 341
    .line 342
    .line 343
    throw p0

    .line 344
    :cond_a
    :goto_1
    if-eqz p3, :cond_b

    .line 345
    .line 346
    const-string p0, "lyricsVersion"

    .line 347
    .line 348
    invoke-virtual {v0, p0, p3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 349
    .line 350
    .line 351
    goto :goto_2

    .line 352
    :cond_b
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 353
    .line 354
    .line 355
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 356
    .line 357
    .line 358
    new-instance p0, Ljava/lang/Throwable;

    .line 359
    .line 360
    invoke-direct {p0}, Ljava/lang/Throwable;-><init>()V

    .line 361
    .line 362
    .line 363
    invoke-virtual {p0}, Ljava/lang/Throwable;->fillInStackTrace()Ljava/lang/Throwable;

    .line 364
    .line 365
    .line 366
    :cond_c
    :goto_2
    const p0, 0x7f0a02f3

    .line 367
    .line 368
    .line 369
    invoke-virtual {v0, v1, p0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 370
    .line 371
    .line 372
    move-result p0

    .line 373
    invoke-static {p1, p0, v0}, LM9/p;->o(Landroid/view/View;ILandroid/os/Bundle;)V

    .line 374
    .line 375
    .line 376
    return-void
.end method

.method public final B0(Landroid/os/Bundle;)V
    .locals 11

    .line 1
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    invoke-static {v1}, Lgc/d;->f(Landroid/content/Context;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_2

    .line 17
    .line 18
    iget-object v0, p0, Lcom/apple/android/music/common/actionsheet/e;->b0:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    .line 19
    .line 20
    sget-object v1, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$d;->LAUNCHING:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$d;

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->notifyShareLyricsLifetime(Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$d;)V

    .line 23
    .line 24
    .line 25
    iget-object v0, p0, Lcom/apple/android/music/common/actionsheet/e;->W:Lcom/apple/android/music/model/CollectionItemView;

    .line 26
    .line 27
    instance-of v1, v0, Lcom/apple/android/music/model/BaseCollectionItemView;

    .line 28
    .line 29
    if-eqz v1, :cond_0

    .line 30
    .line 31
    move-object v1, v0

    .line 32
    check-cast v1, Lcom/apple/android/music/model/BaseCollectionItemView;

    .line 33
    .line 34
    invoke-virtual {v1}, Lcom/apple/android/music/model/BaseCollectionItemView;->clone()Lcom/apple/android/music/model/CollectionItemView;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    instance-of v2, v1, Lcom/apple/android/music/model/BaseContentItem;

    .line 39
    .line 40
    if-eqz v2, :cond_0

    .line 41
    .line 42
    move-object v2, v1

    .line 43
    check-cast v2, Lcom/apple/android/music/model/BaseContentItem;

    .line 44
    .line 45
    const/4 v3, 0x0

    .line 46
    iput-object v3, v2, Lcom/apple/android/music/model/BaseContentItem;->artwork:Lcom/apple/android/music/model/Artwork;

    .line 47
    .line 48
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    invoke-interface {v1, v2}, Lcom/apple/android/music/model/CollectionItemView;->setImageUrl(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_0
    move-object v1, v0

    .line 57
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    const/4 v3, -0x1

    .line 62
    invoke-virtual {p0, v2, v1, v3, p1}, Lcom/apple/android/music/common/r;->k0(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;ILandroid/os/Bundle;)V

    .line 63
    .line 64
    .line 65
    instance-of p1, v2, Lcom/apple/android/music/common/activity/PlayerActivity;

    .line 66
    .line 67
    if-eqz p1, :cond_1

    .line 68
    .line 69
    check-cast v2, Lcom/apple/android/music/common/activity/PlayerActivity;

    .line 70
    .line 71
    invoke-virtual {v2}, Lcom/apple/android/music/common/activity/PlayerActivity;->d1()LN8/e;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    if-eqz p1, :cond_1

    .line 76
    .line 77
    const-string p1, "sourceItem"

    .line 78
    .line 79
    invoke-static {v0, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    sget-object v3, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 87
    .line 88
    sget-object v4, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->SHARE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 89
    .line 90
    const/4 p1, 0x0

    .line 91
    invoke-virtual {p0, p1, v1}, Lcom/apple/android/music/common/r;->L(ILcom/apple/android/music/model/CollectionItemView;)Ljava/util/ArrayList;

    .line 92
    .line 93
    .line 94
    move-result-object v7

    .line 95
    const/4 v6, 0x0

    .line 96
    const/4 v8, 0x0

    .line 97
    const-string v5, "ShareLyrics"

    .line 98
    .line 99
    const/4 v9, 0x0

    .line 100
    const-string v10, "contextualAction"

    .line 101
    .line 102
    invoke-static/range {v2 .. v10}, Lcom/apple/android/music/metrics/b;->u(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    :cond_1
    return-void

    .line 106
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 107
    .line 108
    .line 109
    move-result-object p0

    .line 110
    new-instance p1, Lcom/apple/android/music/commerce/fragments/b$c;

    .line 111
    .line 112
    invoke-direct {p1}, Lcom/apple/android/music/commerce/fragments/b$c;-><init>()V

    .line 113
    .line 114
    .line 115
    const v0, 0x7f14078d

    .line 116
    .line 117
    .line 118
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    iput-object v0, p1, Lcom/apple/android/music/commerce/fragments/b$c;->a:Ljava/lang/String;

    .line 123
    .line 124
    const v0, 0x7f14078c

    .line 125
    .line 126
    .line 127
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    iput-object v0, p1, Lcom/apple/android/music/commerce/fragments/b$c;->b:Ljava/lang/String;

    .line 132
    .line 133
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->l0(Lcom/apple/android/music/commerce/fragments/b$c;)V

    .line 134
    .line 135
    .line 136
    return-void
.end method

.method public final D(ILandroid/view/View;Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/CollectionItemView;)LM9/s$a;
    .locals 6

    .line 1
    const/4 v4, 0x0

    .line 2
    move-object v0, p0

    .line 3
    move v2, p1

    .line 4
    move-object v5, p2

    .line 5
    move-object v1, p3

    .line 6
    move-object v3, p4

    .line 7
    invoke-virtual/range {v0 .. v5}, Lcom/apple/android/music/common/r;->G(Lcom/apple/android/music/common/activity/BaseActivity;ILcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;Landroid/view/View;)LM9/s$a;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    const/16 p2, 0x25

    .line 16
    .line 17
    if-ne p1, p2, :cond_0

    .line 18
    .line 19
    iget-object p1, p0, LM9/s$a;->a:Landroid/os/Bundle;

    .line 20
    .line 21
    const-string p2, "key_profile_id"

    .line 22
    .line 23
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p3

    .line 27
    invoke-virtual {p1, p2, p3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    const-string p2, "titleOfPage"

    .line 31
    .line 32
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p3

    .line 36
    invoke-virtual {p1, p2, p3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    :cond_0
    return-object p0
.end method

.method public final b(Landroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 6

    .line 1
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    const/16 v2, 0xe

    .line 7
    .line 8
    const/4 v3, 0x2

    .line 9
    iget-object v4, p0, Lcom/apple/android/music/common/actionsheet/e;->T:Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;

    .line 10
    .line 11
    if-eq v0, v1, :cond_1

    .line 12
    .line 13
    if-eq v0, v3, :cond_1

    .line 14
    .line 15
    const/4 v1, 0x3

    .line 16
    if-eq v0, v1, :cond_0

    .line 17
    .line 18
    const/4 v1, 0x4

    .line 19
    if-eq v0, v1, :cond_0

    .line 20
    .line 21
    const/4 v1, 0x5

    .line 22
    if-eq v0, v1, :cond_0

    .line 23
    .line 24
    if-eq v0, v2, :cond_1

    .line 25
    .line 26
    const/16 v1, 0x2a

    .line 27
    .line 28
    if-eq v0, v1, :cond_1

    .line 29
    .line 30
    const/4 v0, 0x0

    .line 31
    invoke-virtual {p0, p2, p1, v0}, Lcom/apple/android/music/common/r;->c0(Lcom/apple/android/music/model/CollectionItemView;Landroid/view/View;Ljava/lang/Integer;)V

    .line 32
    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/common/r;->x:LF9/a;

    .line 36
    .line 37
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    invoke-static {p1, p0, p2}, Lcom/apple/android/music/player/L0;->q(LF9/a;Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v4}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    if-eqz p0, :cond_4

    .line 49
    .line 50
    invoke-virtual {v4}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    check-cast p0, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 55
    .line 56
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/BaseActivity;->O0()V

    .line 57
    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_1
    const/4 p1, 0x0

    .line 61
    iget-object v0, p0, Lcom/apple/android/music/common/actionsheet/e;->W:Lcom/apple/android/music/model/CollectionItemView;

    .line 62
    .line 63
    iget-object v1, p0, Lcom/apple/android/music/common/actionsheet/e;->Z:LZ6/f;

    .line 64
    .line 65
    if-eqz v1, :cond_2

    .line 66
    .line 67
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 68
    .line 69
    .line 70
    move-result-object v5

    .line 71
    new-array p1, p1, [Landroid/util/Pair;

    .line 72
    .line 73
    invoke-static {v1, v0, v5, p1}, Lcom/apple/android/music/player/L0;->w(LZ6/f;Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/common/activity/BaseActivity;[Landroid/util/Pair;)V

    .line 74
    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    new-array p1, p1, [Landroid/util/Pair;

    .line 82
    .line 83
    invoke-static {v0, v1, p1}, Lcom/apple/android/music/player/L0;->u(Lcom/apple/android/music/model/CollectionItemView;Landroid/content/Context;[Landroid/util/Pair;)V

    .line 84
    .line 85
    .line 86
    :goto_0
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 87
    .line 88
    .line 89
    move-result p1

    .line 90
    if-eq p1, v3, :cond_3

    .line 91
    .line 92
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 93
    .line 94
    .line 95
    move-result p1

    .line 96
    if-ne p1, v2, :cond_4

    .line 97
    .line 98
    :cond_3
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 99
    .line 100
    .line 101
    invoke-static {p2}, Lcom/apple/android/music/common/r;->h0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 102
    .line 103
    .line 104
    :cond_4
    :goto_1
    if-eqz v4, :cond_5

    .line 105
    .line 106
    invoke-static {v4}, Lcom/apple/android/music/utils/ExtensionsKt;->w(Landroidx/fragment/app/DialogFragment;)V

    .line 107
    .line 108
    .line 109
    :cond_5
    return-void
.end method

.method public final s(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final x(Landroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 4

    .line 1
    invoke-static {p2}, LB3/h;->i(Lcom/apple/android/music/model/CollectionItemView;)Lcom/apple/android/music/model/BaseContentItem;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-virtual {p0, v0, p1, p2}, Lcom/apple/android/music/common/actionsheet/e;->z(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    invoke-static {p2, v0}, Lcom/apple/android/music/common/r;->R(Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 17
    .line 18
    .line 19
    move-result p2

    .line 20
    if-nez p2, :cond_5

    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    invoke-static {p2}, Lcom/apple/android/music/common/r;->P(Lcom/apple/android/music/common/activity/BaseActivity;)V

    .line 27
    .line 28
    .line 29
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 30
    .line 31
    .line 32
    move-result p2

    .line 33
    const/4 v1, 0x6

    .line 34
    const v2, 0x7f0a02f3

    .line 35
    .line 36
    .line 37
    if-ne p2, v1, :cond_1

    .line 38
    .line 39
    const p2, 0x7f0a0108

    .line 40
    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_1
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 44
    .line 45
    .line 46
    move-result p2

    .line 47
    const/16 v1, 0xb

    .line 48
    .line 49
    const v3, 0x7f0a02cc

    .line 50
    .line 51
    .line 52
    if-ne p2, v1, :cond_2

    .line 53
    .line 54
    :goto_0
    move p2, v3

    .line 55
    goto :goto_1

    .line 56
    :cond_2
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 57
    .line 58
    .line 59
    move-result p2

    .line 60
    const/16 v1, 0xc

    .line 61
    .line 62
    if-ne p2, v1, :cond_3

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_3
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 66
    .line 67
    .line 68
    move-result p2

    .line 69
    const/16 v1, 0x25

    .line 70
    .line 71
    if-ne p2, v1, :cond_4

    .line 72
    .line 73
    const p2, 0x7f0a0096

    .line 74
    .line 75
    .line 76
    goto :goto_1

    .line 77
    :cond_4
    move p2, v2

    .line 78
    :goto_1
    if-eq p2, v2, :cond_5

    .line 79
    .line 80
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    invoke-virtual {p0, p2, p1, v1, v0}, Lcom/apple/android/music/common/actionsheet/e;->D(ILandroid/view/View;Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/CollectionItemView;)LM9/s$a;

    .line 85
    .line 86
    .line 87
    move-result-object p2

    .line 88
    invoke-static {p1, p2}, Lcom/apple/android/music/common/r;->V(Landroid/view/View;LM9/s$a;)V

    .line 89
    .line 90
    .line 91
    :cond_5
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/e;->T:Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;

    .line 92
    .line 93
    if-eqz p0, :cond_6

    .line 94
    .line 95
    invoke-static {p0}, Lcom/apple/android/music/utils/ExtensionsKt;->w(Landroidx/fragment/app/DialogFragment;)V

    .line 96
    .line 97
    .line 98
    :cond_6
    return-void
.end method

.method public final z(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 35

    move-object/from16 v0, p0

    move/from16 v4, p1

    move-object/from16 v1, p2

    move-object/from16 v2, p3

    .line 1
    const-string v5, "adamId"

    const/4 v6, 0x2

    const/4 v7, 0x0

    const/16 v8, 0x3a

    const/16 v9, 0x39

    const/16 v10, 0x38

    const/16 v11, 0x37

    iget-object v12, v0, Lcom/apple/android/music/common/actionsheet/e;->T:Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;

    const-string v13, "intent_destination_id"

    const/4 v15, 0x1

    iget-object v3, v0, Lcom/apple/android/music/common/actionsheet/e;->W:Lcom/apple/android/music/model/CollectionItemView;

    if-nez v4, :cond_9

    .line 2
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    move-result v14

    if-eq v14, v11, :cond_9

    .line 3
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    move-result v14

    if-eq v14, v10, :cond_9

    .line 4
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    move-result v14

    if-eq v14, v9, :cond_9

    .line 5
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    move-result v14

    if-eq v14, v8, :cond_9

    .line 6
    invoke-interface {v2}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    move-result v3

    if-eq v3, v15, :cond_7

    .line 7
    invoke-interface {v2}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    move-result v3

    const/16 v8, 0x24

    if-ne v3, v8, :cond_0

    goto/16 :goto_3

    .line 8
    :cond_0
    invoke-interface {v2}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    move-result v3

    const/16 v8, 0x21

    if-ne v3, v8, :cond_2

    invoke-interface {v2}, Lcom/apple/android/music/model/CollectionItemView;->getUrl()Ljava/lang/String;

    move-result-object v3

    if-nez v3, :cond_2

    .line 9
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    move-result-object v3

    .line 10
    invoke-virtual {v0, v2, v3, v7, v1}, Lcom/apple/android/music/common/r;->g0(Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/common/activity/BaseActivity;ZLandroid/view/View;)V

    :cond_1
    :goto_0
    move-object/from16 v25, v12

    goto/16 :goto_16

    .line 11
    :cond_2
    invoke-interface {v2}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    move-result v3

    const/16 v7, 0x1a

    if-ne v3, v7, :cond_3

    invoke-interface {v2}, Lcom/apple/android/music/model/CollectionItemView;->getUrl()Ljava/lang/String;

    move-result-object v3

    if-nez v3, :cond_3

    .line 12
    check-cast v2, Lcom/apple/android/music/model/BaseShow;

    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    move-result-object v3

    invoke-virtual {v0, v2, v3, v1}, Lcom/apple/android/music/common/r;->f0(Lcom/apple/android/music/model/BaseShow;Lcom/apple/android/music/common/activity/BaseActivity;Landroid/view/View;)V

    goto :goto_0

    .line 13
    :cond_3
    invoke-interface {v2}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    move-result v3

    if-eq v3, v6, :cond_5

    .line 14
    invoke-interface {v2}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    move-result v3

    const/16 v6, 0xe

    if-ne v3, v6, :cond_4

    goto :goto_1

    :cond_4
    const/4 v3, 0x0

    .line 15
    invoke-virtual {v0, v2, v1, v4, v3}, Lcom/apple/android/music/common/r;->a0(Lcom/apple/android/music/model/CollectionItemView;Landroid/view/View;ILcom/apple/android/music/common/actionsheet/J;)V

    goto :goto_0

    .line 16
    :cond_5
    :goto_1
    invoke-interface {v2}, Lcom/apple/android/music/model/CollectionItemView;->getCollectionId()Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_1

    .line 17
    invoke-interface {v2}, Lcom/apple/android/music/model/CollectionItemView;->getCollectionId()Ljava/lang/String;

    move-result-object v3

    const-string v4, "0"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_1

    .line 18
    new-instance v3, Landroid/os/Bundle;

    invoke-direct {v3}, Landroid/os/Bundle;-><init>()V

    .line 19
    iget-object v0, v0, Lcom/apple/android/music/common/r;->b:LJ9/a;

    if-eqz v0, :cond_6

    invoke-static {v1}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt;->d(Landroid/view/View;)Z

    move-result v0

    if-eqz v0, :cond_6

    const v0, 0x7f0a0059

    goto :goto_2

    :cond_6
    const v0, 0x7f0a0058

    .line 20
    :goto_2
    invoke-virtual {v3, v13, v0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 21
    invoke-interface {v2}, Lcom/apple/android/music/model/CollectionItemView;->getCollectionId()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v3, v5, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const v0, 0x7f0a02f3

    .line 22
    invoke-virtual {v3, v13, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    move-result v0

    .line 23
    invoke-static {v1, v0, v3}, LM9/p;->o(Landroid/view/View;ILandroid/os/Bundle;)V

    goto :goto_0

    .line 24
    :cond_7
    :goto_3
    check-cast v2, Lcom/apple/android/music/model/PlaybackItem;

    .line 25
    new-instance v3, Lcom/apple/android/music/model/AlbumCollectionItem;

    invoke-direct {v3}, Lcom/apple/android/music/model/AlbumCollectionItem;-><init>()V

    .line 26
    invoke-interface {v2}, Lcom/apple/android/music/model/CollectionItemView;->getCollectionId()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v3, v5}, Lcom/apple/android/music/model/BaseContentItem;->setId(Ljava/lang/String;)V

    .line 27
    invoke-interface {v2}, Lcom/apple/android/music/model/CollectionItemView;->getUrl()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v3, v5}, Lcom/apple/android/music/model/AlbumCollectionItem;->setUrl(Ljava/lang/String;)V

    .line 28
    invoke-interface {v2}, Lcom/apple/android/music/model/CollectionItemView;->isInLibrary()Z

    move-result v5

    invoke-virtual {v3, v5}, Lcom/apple/android/music/model/BaseContentItem;->setInLibrary(Z)V

    .line 29
    invoke-interface {v2}, Lcom/apple/android/music/model/CollectionItemView;->isInLibrary()Z

    move-result v5

    if-eqz v5, :cond_8

    .line 30
    invoke-interface {v2}, Lcom/apple/android/music/model/CollectionItemView;->getCollectionPersistentId()J

    move-result-wide v5

    invoke-virtual {v3, v5, v6}, Lcom/apple/android/music/model/BaseContentItem;->setPersistentId(J)V

    :cond_8
    const/4 v2, 0x0

    .line 31
    invoke-virtual {v0, v3, v1, v4, v2}, Lcom/apple/android/music/common/r;->a0(Lcom/apple/android/music/model/CollectionItemView;Landroid/view/View;ILcom/apple/android/music/common/actionsheet/J;)V

    goto/16 :goto_0

    .line 32
    :cond_9
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    move-result v14

    move/from16 v18, v15

    iget-object v15, v0, Lcom/apple/android/music/common/actionsheet/e;->U:Ljava/util/ArrayList;

    if-eq v14, v11, :cond_b

    .line 33
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    move-result v11

    if-eq v11, v10, :cond_b

    .line 34
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    move-result v10

    if-eq v10, v9, :cond_b

    .line 35
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    move-result v9

    if-ne v9, v8, :cond_a

    goto :goto_4

    :cond_a
    add-int/lit8 v8, v4, -0x1

    .line 36
    invoke-virtual {v15, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lcom/apple/android/music/common/actionsheet/C;

    goto :goto_5

    .line 37
    :cond_b
    :goto_4
    invoke-virtual {v15, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lcom/apple/android/music/common/actionsheet/C;

    .line 38
    :goto_5
    iget-object v9, v0, Lcom/apple/android/music/common/actionsheet/e;->V:Ljava/util/List;

    invoke-interface {v9, v8}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_e

    .line 39
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    move-result-object v9

    if-nez v9, :cond_c

    move v9, v7

    goto :goto_6

    .line 40
    :cond_c
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    move-result-object v9

    check-cast v9, Lcom/apple/android/medialibrary/library/a;

    invoke-virtual {v9}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    move-result v9

    :goto_6
    if-nez v9, :cond_e

    if-eqz v12, :cond_d

    .line 41
    invoke-virtual {v12}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    move-result-object v0

    goto :goto_7

    :cond_d
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    move-result-object v0

    :goto_7
    invoke-static {v0}, Lcom/apple/android/music/common/r;->u0(Landroid/app/Activity;)V

    return-void

    .line 42
    :cond_e
    instance-of v9, v2, Lcom/apple/android/music/model/CommonHeaderCollectionItem;

    if-eqz v9, :cond_f

    move-object v9, v2

    check-cast v9, Lcom/apple/android/music/model/CommonHeaderCollectionItem;

    .line 43
    invoke-virtual {v9}, Lcom/apple/android/music/model/CommonHeaderCollectionItem;->isEnabled()Z

    move-result v9

    if-nez v9, :cond_f

    goto/16 :goto_17

    .line 44
    :cond_f
    instance-of v9, v8, Lcom/apple/android/music/common/actionsheet/A;

    const-string v10, "android.intent.action.VIEW"

    const-string v11, "context"

    iget-object v14, v0, Lcom/apple/android/music/common/actionsheet/e;->d0:LN8/q;

    if-eqz v9, :cond_2d

    check-cast v8, Lcom/apple/android/music/common/actionsheet/A;

    .line 45
    sget-object v9, Lcom/apple/android/music/common/actionsheet/e$a;->a:[I

    invoke-virtual {v8}, Ljava/lang/Enum;->ordinal()I

    move-result v15

    aget v9, v9, v15

    const-string v15, "kind"

    const-string v6, "contextualAction"

    const-string v7, "mediaentity_container"

    move/from16 v24, v9

    iget-object v9, v0, Lcom/apple/android/music/common/actionsheet/e;->Y:Lcom/apple/android/music/common/actionsheet/J;

    move-object/from16 v25, v12

    const/16 v26, 0x3

    iget-object v12, v0, Lcom/apple/android/music/common/actionsheet/e;->X:Lcom/apple/android/music/model/CollectionItemView;

    packed-switch v24, :pswitch_data_0

    goto/16 :goto_16

    .line 46
    :pswitch_0
    instance-of v2, v3, Lcom/apple/android/music/model/Concert;

    if-eqz v2, :cond_2f

    check-cast v3, Lcom/apple/android/music/model/Concert;

    .line 47
    invoke-virtual {v3}, Lcom/apple/android/music/model/Concert;->getArtist()Lcom/apple/android/music/model/CollectionItemView;

    move-result-object v2

    const v3, 0x7f0a0788

    .line 48
    sget-object v5, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    invoke-virtual {v1, v3, v5}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    const v3, 0x7f0a0781

    .line 49
    invoke-virtual {v1, v3, v6}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    const/4 v3, 0x0

    .line 50
    invoke-virtual {v0, v2, v1, v4, v3}, Lcom/apple/android/music/common/r;->a0(Lcom/apple/android/music/model/CollectionItemView;Landroid/view/View;ILcom/apple/android/music/common/actionsheet/J;)V

    goto/16 :goto_16

    .line 51
    :pswitch_1
    instance-of v1, v3, Lcom/apple/android/music/model/Concert;

    if-eqz v1, :cond_2f

    check-cast v3, Lcom/apple/android/music/model/Concert;

    .line 52
    invoke-virtual {v3}, Lcom/apple/android/music/model/Concert;->getArtistStation()Lcom/apple/android/music/model/CollectionItemView;

    move-result-object v1

    if-eqz v1, :cond_10

    .line 53
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    move-result-object v2

    sget-object v3, Lcom/apple/android/music/player/L0;->a:Lcom/apple/android/music/player/L0;

    invoke-static {v2, v11}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v3, 0x0

    .line 54
    invoke-static {v2, v1, v3}, Lcom/apple/android/music/player/L0;->G(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Z)V

    .line 55
    sget-object v5, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    sget-object v6, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->PLAY:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 56
    invoke-interface {v1}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    move-result-object v7

    .line 57
    invoke-interface {v1}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    move-result v2

    .line 58
    new-instance v3, Ljava/util/HashMap;

    invoke-direct {v3}, Ljava/util/HashMap;-><init>()V

    .line 59
    sget-object v4, LN8/c;->Companion:LN8/c$c;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v2}, LN8/c$c;->a(I)Ljava/lang/String;

    move-result-object v2

    .line 60
    invoke-virtual {v3, v15, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    new-instance v10, Ljava/util/HashMap;

    invoke-direct {v10}, Ljava/util/HashMap;-><init>()V

    .line 62
    const-string v2, "actionDetails"

    invoke-virtual {v10, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 63
    invoke-interface {v1}, Lcom/apple/android/music/model/CollectionItemView;->getRecommendationId()Ljava/lang/String;

    move-result-object v1

    .line 64
    const-string v2, "data.reco.dataSetId"

    .line 65
    invoke-static {v2, v1}, LJ3/B;->b(Ljava/lang/String;Ljava/lang/String;)Ljava/util/HashMap;

    move-result-object v13

    const/4 v8, 0x0

    const/4 v9, 0x0

    .line 66
    iget-object v4, v0, Lcom/apple/android/music/common/actionsheet/e;->d0:LN8/q;

    const/4 v11, 0x0

    const-string v12, "contextualAction"

    invoke-static/range {v4 .. v13}, Lcom/apple/android/music/metrics/c;->g(LN8/q;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V

    goto/16 :goto_16

    .line 67
    :cond_10
    invoke-virtual {v3}, Lcom/apple/android/music/model/BaseContentItem;->getArtistId()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_2f

    .line 68
    sget-object v1, Lj8/w;->a:Lj8/w;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 69
    const-string v1, "metricProvider"

    invoke-static {v14, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 70
    sget-object v1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    move-result-object v1

    .line 71
    sget-object v2, Lj8/w;->b:LUj/d;

    sget-object v3, LNj/Y;->a:LXj/c;

    .line 72
    sget-object v3, LXj/b;->b:LXj/b;

    .line 73
    new-instance v4, Lj8/v;

    const/4 v5, 0x0

    invoke-direct {v4, v0, v1, v14, v5}, Lj8/v;-><init>(Ljava/lang/String;Landroid/content/Context;LN8/q;Lkotlin/coroutines/Continuation;)V

    const/4 v0, 0x2

    invoke-static {v2, v3, v5, v4, v0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    goto/16 :goto_16

    .line 74
    :pswitch_2
    instance-of v1, v3, Lcom/apple/android/music/model/Concert;

    if-eqz v1, :cond_2f

    check-cast v3, Lcom/apple/android/music/model/Concert;

    .line 75
    invoke-virtual {v3}, Lcom/apple/android/music/model/Concert;->getStartDateTime()Ljava/time/LocalDateTime;

    move-result-object v1

    if-eqz v1, :cond_13

    .line 76
    invoke-virtual {v3}, Lcom/apple/android/music/model/Concert;->getEndDateTime()Ljava/time/LocalDateTime;

    move-result-object v1

    if-eqz v1, :cond_13

    .line 77
    invoke-virtual {v3}, Lcom/apple/android/music/model/Concert;->getZoneId()Ljava/time/ZoneId;

    move-result-object v1

    if-eqz v1, :cond_13

    .line 78
    invoke-virtual {v3}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_11

    .line 79
    invoke-virtual {v3}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    move-result-object v1

    :goto_8
    move-object v5, v1

    goto :goto_9

    .line 80
    :cond_11
    invoke-virtual {v3}, Lcom/apple/android/music/model/Concert;->getArtist()Lcom/apple/android/music/model/CollectionItemView;

    move-result-object v1

    if-eqz v1, :cond_12

    .line 81
    invoke-virtual {v3}, Lcom/apple/android/music/model/Concert;->getArtist()Lcom/apple/android/music/model/CollectionItemView;

    move-result-object v1

    invoke-interface {v1}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    move-result-object v1

    goto :goto_8

    :cond_12
    const/4 v5, 0x0

    .line 82
    :goto_9
    sget-object v1, Lj8/w;->a:Lj8/w;

    .line 83
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    move-result-object v4

    .line 84
    invoke-virtual {v3}, Lcom/apple/android/music/model/Concert;->getStartDateTime()Ljava/time/LocalDateTime;

    move-result-object v6

    .line 85
    invoke-virtual {v3}, Lcom/apple/android/music/model/Concert;->getEndDateTime()Ljava/time/LocalDateTime;

    move-result-object v7

    .line 86
    invoke-virtual {v3}, Lcom/apple/android/music/model/Concert;->getZoneId()Ljava/time/ZoneId;

    move-result-object v8

    .line 87
    invoke-virtual {v3}, Lcom/apple/android/music/model/Concert;->getVenueName()Ljava/lang/String;

    move-result-object v9

    .line 88
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static/range {v4 .. v9}, Lj8/w;->a(Landroid/content/Context;Ljava/lang/String;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;Ljava/time/ZoneId;Ljava/lang/String;)V

    .line 89
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    move-result-object v15

    sget-object v16, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    sget-object v17, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->NAVIGATE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 90
    invoke-interface {v14}, LN8/q;->getMetricPageContext()Ljava/lang/String;

    move-result-object v22

    const/16 v19, 0x0

    .line 91
    const-string v23, "contextualAction"

    const-string v18, "AddToCalendar"

    const/16 v20, 0x0

    const/16 v21, 0x0

    invoke-static/range {v15 .. v23}, Lcom/apple/android/music/metrics/b;->u(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V

    goto/16 :goto_16

    .line 92
    :cond_13
    invoke-virtual {v3}, Lcom/apple/android/music/model/Concert;->getStartDateTime()Ljava/time/LocalDateTime;

    move-result-object v0

    if-nez v0, :cond_14

    .line 93
    const-string v0, "Add to Calendar fails due to missing data! start time is null;"

    goto :goto_a

    .line 94
    :cond_14
    const-string v0, "Add to Calendar fails due to missing data! "

    .line 95
    :goto_a
    invoke-virtual {v3}, Lcom/apple/android/music/model/Concert;->getEndDateTime()Ljava/time/LocalDateTime;

    move-result-object v1

    if-nez v1, :cond_15

    .line 96
    const-string v1, "end time is null;"

    invoke-virtual {v0, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 97
    :cond_15
    invoke-virtual {v3}, Lcom/apple/android/music/model/Concert;->getZoneId()Ljava/time/ZoneId;

    goto/16 :goto_16

    .line 98
    :pswitch_3
    instance-of v1, v3, Lcom/apple/android/music/model/Concert;

    if-eqz v1, :cond_2f

    check-cast v3, Lcom/apple/android/music/model/Concert;

    .line 99
    invoke-virtual {v3}, Lcom/apple/android/music/model/Concert;->getTickets()[Lcom/apple/android/music/model/Ticket;

    move-result-object v1

    if-eqz v1, :cond_2f

    .line 100
    array-length v2, v1

    if-nez v2, :cond_16

    goto/16 :goto_16

    .line 101
    :cond_16
    array-length v2, v1

    move/from16 v3, v18

    if-le v2, v3, :cond_17

    .line 102
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    move-result-object v1

    .line 103
    new-instance v2, Lcom/apple/android/music/common/actionsheet/j;

    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    move-result-object v3

    const v5, 0x7f14036c

    invoke-virtual {v3, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v3

    .line 104
    invoke-direct {v2, v3}, Lcom/apple/android/music/model/CommonHeaderCollectionItem;-><init>(Ljava/lang/String;)V

    .line 105
    iget-object v3, v0, Lcom/apple/android/music/common/actionsheet/e;->W:Lcom/apple/android/music/model/CollectionItemView;

    const/4 v5, 0x0

    invoke-virtual/range {v0 .. v5}, Lcom/apple/android/music/common/r;->s0(Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/CollectionItemView;ILcom/apple/android/music/common/actionsheet/J;)V

    .line 106
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    move-result-object v0

    sget-object v1, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    sget-object v2, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->ACTION_SHEET:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 107
    const-string v3, "provider"

    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "targetType"

    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "actionType"

    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v8, 0x0

    const/4 v9, 0x0

    const-string v3, "GetTickets"

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/16 v10, 0x3f0

    invoke-static/range {v0 .. v10}, Lcom/apple/android/music/metrics/c;->h(LN8/q;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;I)V

    goto/16 :goto_16

    :cond_17
    const/16 v20, 0x0

    .line 108
    aget-object v2, v1, v20

    invoke-virtual {v2}, Lcom/apple/android/music/model/Ticket;->getUrl()Ljava/lang/String;

    move-result-object v30

    if-eqz v30, :cond_2f

    .line 109
    sget-object v2, Lj8/w;->a:Lj8/w;

    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    move-result-object v3

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v3, v11}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 110
    new-instance v2, Landroid/content/Intent;

    .line 111
    invoke-static/range {v30 .. v30}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v4

    .line 112
    invoke-direct {v2, v10, v4}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 113
    invoke-virtual {v3, v2}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->startActivity(Landroid/content/Intent;)V

    .line 114
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    move-result-object v26

    sget-object v27, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    sget-object v28, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->NAVIGATE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    const/16 v20, 0x0

    aget-object v0, v1, v20

    .line 115
    invoke-virtual {v0}, Lcom/apple/android/music/model/Ticket;->getVendor()Ljava/lang/String;

    move-result-object v29

    .line 116
    invoke-interface {v14}, LN8/q;->getMetricPageContext()Ljava/lang/String;

    move-result-object v33

    const/16 v32, 0x0

    .line 117
    const-string v34, "contextualAction"

    const/16 v31, 0x0

    invoke-static/range {v26 .. v34}, Lcom/apple/android/music/metrics/b;->u(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V

    goto/16 :goto_16

    .line 118
    :pswitch_4
    instance-of v1, v3, Lcom/apple/android/music/model/Concert;

    if-eqz v1, :cond_2f

    check-cast v3, Lcom/apple/android/music/model/Concert;

    .line 119
    invoke-virtual {v3}, Lcom/apple/android/music/model/Concert;->getShareUrl()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_2f

    .line 120
    sget-object v1, Lcom/apple/android/music/common/E0;->a:Lcom/apple/android/music/common/E0;

    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    move-result-object v2

    invoke-virtual {v3}, Lcom/apple/android/music/model/Concert;->getShareUrl()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v2, v4, v5}, Lcom/apple/android/music/common/E0;->b(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    .line 121
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    move-result-object v15

    sget-object v16, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    sget-object v17, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->SHARE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 122
    invoke-virtual {v3}, Lcom/apple/android/music/model/BaseContentItem;->getArtistId()Ljava/lang/String;

    move-result-object v18

    .line 123
    invoke-interface {v14}, LN8/q;->getMetricPageContext()Ljava/lang/String;

    move-result-object v22

    const/16 v19, 0x0

    .line 124
    const-string v23, "contextualAction"

    const/16 v20, 0x0

    const/16 v21, 0x0

    invoke-static/range {v15 .. v23}, Lcom/apple/android/music/metrics/b;->u(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V

    goto/16 :goto_16

    .line 125
    :pswitch_5
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    move-result-object v5

    move-object v6, v3

    check-cast v6, Lcom/apple/android/music/model/BaseContentItem;

    iget-object v4, v0, Lcom/apple/android/music/common/actionsheet/e;->a0:Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;

    const/4 v8, 0x3

    const/4 v9, 0x0

    const/4 v7, 0x0

    invoke-virtual/range {v4 .. v9}, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;->setPinLibraryItemStatus(Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/BaseContentItem;IILF9/o$b;)V

    .line 126
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    move-result-object v15

    sget-object v16, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    sget-object v17, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->UNPIN:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 127
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    move-result-object v18

    .line 128
    invoke-static {v3}, Lcom/apple/android/music/common/actionsheet/e;->y0(Lcom/apple/android/music/model/CollectionItemView;)Ljava/util/ArrayList;

    move-result-object v20

    .line 129
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    move-result v0

    invoke-static {v0}, Lcom/apple/android/music/common/actionsheet/e;->x0(I)Ljava/util/HashMap;

    move-result-object v21

    .line 130
    invoke-interface {v14}, LN8/q;->getMetricPageContext()Ljava/lang/String;

    move-result-object v22

    const-string v23, "contextualAction"

    const/16 v19, 0x0

    .line 131
    invoke-static/range {v15 .. v23}, Lcom/apple/android/music/metrics/b;->u(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V

    goto/16 :goto_16

    .line 132
    :pswitch_6
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    move-result-object v5

    move-object v6, v3

    check-cast v6, Lcom/apple/android/music/model/BaseContentItem;

    new-instance v9, Lcom/apple/android/music/common/actionsheet/i;

    invoke-direct {v9, v0}, Lcom/apple/android/music/common/actionsheet/i;-><init>(Lcom/apple/android/music/common/actionsheet/e;)V

    const/4 v8, 0x1

    iget-object v4, v0, Lcom/apple/android/music/common/actionsheet/e;->a0:Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;

    const/4 v7, 0x3

    invoke-virtual/range {v4 .. v9}, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;->setPinLibraryItemStatus(Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/BaseContentItem;IILF9/o$b;)V

    .line 133
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    move-result-object v15

    sget-object v16, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    sget-object v17, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->PIN:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 134
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    move-result-object v18

    .line 135
    invoke-static {v3}, Lcom/apple/android/music/common/actionsheet/e;->y0(Lcom/apple/android/music/model/CollectionItemView;)Ljava/util/ArrayList;

    move-result-object v20

    .line 136
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    move-result v0

    invoke-static {v0}, Lcom/apple/android/music/common/actionsheet/e;->x0(I)Ljava/util/HashMap;

    move-result-object v21

    .line 137
    invoke-interface {v14}, LN8/q;->getMetricPageContext()Ljava/lang/String;

    move-result-object v22

    const-string v23, "contextualAction"

    const/16 v19, 0x0

    .line 138
    invoke-static/range {v15 .. v23}, Lcom/apple/android/music/metrics/b;->u(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V

    goto/16 :goto_16

    .line 139
    :pswitch_7
    new-instance v1, LP9/e;

    sget-object v2, Lcom/apple/android/music/viewmodel/g;->LIBRARY_EDIT_PINS:Lcom/apple/android/music/viewmodel/g;

    invoke-direct {v1, v2}, LP9/e;-><init>(Lcom/apple/android/music/viewmodel/g;)V

    invoke-static {v1}, LP9/f;->a(Lcom/apple/android/music/viewmodel/f;)V

    .line 140
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    move-result-object v3

    sget-object v4, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    sget-object v5, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->EDIT_PINS:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 141
    invoke-interface {v14}, LN8/q;->getMetricPageContext()Ljava/lang/String;

    move-result-object v10

    const/4 v7, 0x0

    .line 142
    const-string v11, "contextualAction"

    const-string v6, "EditLibraryPins"

    const/4 v8, 0x0

    const/4 v9, 0x0

    invoke-static/range {v3 .. v11}, Lcom/apple/android/music/metrics/b;->u(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V

    goto/16 :goto_16

    .line 143
    :pswitch_8
    new-instance v0, LP9/e;

    sget-object v1, Lcom/apple/android/music/viewmodel/g;->LIBRARY_EDIT_CATEGORIES:Lcom/apple/android/music/viewmodel/g;

    invoke-direct {v0, v1}, LP9/e;-><init>(Lcom/apple/android/music/viewmodel/g;)V

    invoke-static {v0}, LP9/f;->a(Lcom/apple/android/music/viewmodel/f;)V

    goto/16 :goto_16

    .line 144
    :pswitch_9
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {v0, v1, v3, v2}, Lcom/apple/android/music/common/actionsheet/e;->A0(Landroid/view/View;Lcom/apple/android/music/model/CollectionItemView;Ljava/lang/Boolean;)V

    goto/16 :goto_16

    .line 145
    :pswitch_a
    new-instance v1, Landroid/os/Bundle;

    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 146
    const-string v3, "medialibrary_pid"

    invoke-interface {v2}, Lcom/apple/android/music/model/CollectionItemView;->getPersistentId()J

    move-result-wide v4

    invoke-virtual {v1, v3, v4, v5}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 147
    iget-object v0, v0, Lcom/apple/android/music/common/actionsheet/e;->c0:Lcom/apple/android/music/common/ActivityViewModel;

    if-eqz v0, :cond_2f

    const/16 v2, 0x50

    .line 148
    invoke-virtual {v0, v2, v1}, Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModel;->notifyEvent(ILjava/lang/Object;)V

    goto/16 :goto_16

    :pswitch_b
    const/4 v2, 0x0

    .line 149
    invoke-virtual {v0, v3, v1, v4, v2}, Lcom/apple/android/music/common/r;->a0(Lcom/apple/android/music/model/CollectionItemView;Landroid/view/View;ILcom/apple/android/music/common/actionsheet/J;)V

    goto/16 :goto_16

    :pswitch_c
    const v2, 0x7f0a0a14

    .line 150
    invoke-static {v2, v13}, LF9/f;->b(ILjava/lang/String;)Landroid/os/Bundle;

    move-result-object v2

    .line 151
    instance-of v4, v3, Lcom/apple/android/music/model/PlaybackItem;

    if-eqz v4, :cond_18

    .line 152
    move-object v4, v3

    check-cast v4, Lcom/apple/android/music/model/PlaybackItem;

    invoke-interface {v4}, Lcom/apple/android/music/model/PlaybackItem;->getSubscriptionStoreId()Ljava/lang/String;

    move-result-object v4

    goto :goto_b

    .line 153
    :cond_18
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    move-result-object v4

    .line 154
    :goto_b
    invoke-virtual {v2, v5, v4}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const v4, 0x7f0a02f3

    .line 155
    invoke-virtual {v2, v13, v4}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    move-result v4

    .line 156
    invoke-static {v1, v4, v2}, LM9/p;->o(Landroid/view/View;ILandroid/os/Bundle;)V

    .line 157
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    move-result-object v5

    sget-object v6, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    sget-object v7, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->CREDITS:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 158
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    move-result-object v8

    .line 159
    invoke-interface {v14}, LN8/q;->getMetricPageContext()Ljava/lang/String;

    move-result-object v12

    const/4 v9, 0x0

    .line 160
    const-string v13, "contextualAction"

    const/4 v10, 0x0

    const/4 v11, 0x0

    invoke-static/range {v5 .. v13}, Lcom/apple/android/music/metrics/b;->u(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V

    .line 161
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    move-result-object v0

    invoke-static {v0}, Lcom/apple/android/music/common/r;->P(Lcom/apple/android/music/common/activity/BaseActivity;)V

    goto/16 :goto_16

    .line 162
    :pswitch_d
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    move-result-object v0

    invoke-static {v3}, LC9/e;->i(Lcom/apple/android/music/model/CollectionItemView;)Lcom/apple/android/music/mediaapi/models/MediaEntity;

    move-result-object v1

    .line 163
    invoke-static {v0, v1, v6}, Lcom/apple/android/music/metrics/b;->S(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;)V

    .line 164
    check-cast v3, Lcom/apple/android/music/model/BaseContentItem;

    const/4 v1, 0x1

    invoke-static {v1}, Lcom/apple/android/medialibrary/library/MediaLibrary$f;->a(I)Lcom/apple/android/medialibrary/library/MediaLibrary$f;

    move-result-object v0

    .line 165
    invoke-static {v3, v0, v1, v1}, LF9/o;->v(Lcom/apple/android/music/model/BaseContentItem;Lcom/apple/android/medialibrary/library/MediaLibrary$f;IZ)V

    goto/16 :goto_16

    :pswitch_e
    move/from16 v1, v18

    .line 166
    check-cast v3, Lcom/apple/android/music/model/BaseContentItem;

    invoke-static {v1}, Lcom/apple/android/medialibrary/library/MediaLibrary$f;->a(I)Lcom/apple/android/medialibrary/library/MediaLibrary$f;

    move-result-object v0

    const/4 v2, 0x0

    invoke-static {v3, v0, v1, v2}, LF9/o;->v(Lcom/apple/android/music/model/BaseContentItem;Lcom/apple/android/medialibrary/library/MediaLibrary$f;IZ)V

    goto/16 :goto_16

    :pswitch_f
    move/from16 v1, v18

    .line 167
    check-cast v3, Lcom/apple/android/music/model/BaseContentItem;

    invoke-static/range {v26 .. v26}, Lcom/apple/android/medialibrary/library/MediaLibrary$f;->a(I)Lcom/apple/android/medialibrary/library/MediaLibrary$f;

    move-result-object v0

    move/from16 v2, v26

    .line 168
    invoke-static {v3, v0, v2, v1}, LF9/o;->v(Lcom/apple/android/music/model/BaseContentItem;Lcom/apple/android/medialibrary/library/MediaLibrary$f;IZ)V

    goto/16 :goto_16

    :pswitch_10
    move/from16 v1, v18

    .line 169
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    move-result-object v0

    invoke-static {v3}, LC9/e;->i(Lcom/apple/android/music/model/CollectionItemView;)Lcom/apple/android/music/mediaapi/models/MediaEntity;

    move-result-object v2

    .line 170
    invoke-static {v0, v2, v6}, Lcom/apple/android/music/metrics/b;->A(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;)V

    .line 171
    check-cast v3, Lcom/apple/android/music/model/BaseContentItem;

    const/4 v0, 0x2

    invoke-static {v0}, Lcom/apple/android/medialibrary/library/MediaLibrary$f;->a(I)Lcom/apple/android/medialibrary/library/MediaLibrary$f;

    move-result-object v2

    .line 172
    invoke-static {v3, v2, v0, v1}, LF9/o;->v(Lcom/apple/android/music/model/BaseContentItem;Lcom/apple/android/medialibrary/library/MediaLibrary$f;IZ)V

    goto/16 :goto_16

    .line 173
    :pswitch_11
    :try_start_0
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 174
    invoke-interface {v12}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    invoke-interface {v12}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 175
    invoke-static {v3}, LC9/e;->i(Lcom/apple/android/music/model/CollectionItemView;)Lcom/apple/android/music/mediaapi/models/MediaEntity;

    move-result-object v1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 176
    :try_start_1
    invoke-static {v12}, LC9/e;->i(Lcom/apple/android/music/model/CollectionItemView;)Lcom/apple/android/music/mediaapi/models/MediaEntity;

    move-result-object v2
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_c

    :catch_0
    const/4 v1, 0x0

    :catch_1
    const/4 v2, 0x0

    .line 177
    :goto_c
    new-instance v4, Lcom/apple/android/music/common/actionsheet/d0;

    invoke-direct {v4}, Lcom/apple/android/music/common/actionsheet/d0;-><init>()V

    .line 178
    new-instance v5, Landroid/os/Bundle;

    invoke-direct {v5}, Landroid/os/Bundle;-><init>()V

    .line 179
    const-string v6, "mediaentity_item"

    invoke-virtual {v5, v6, v1}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 180
    invoke-virtual {v5, v7, v2}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 181
    invoke-virtual {v4, v5}, Landroidx/fragment/app/o;->setArguments(Landroid/os/Bundle;)V

    .line 182
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->I()Lcom/apple/android/music/common/activity/BaseActivity;

    move-result-object v1

    invoke-virtual {v1}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    move-result-object v1

    const-string v2, "SleepTimerSheet"

    invoke-virtual {v4, v1, v2}, Landroidx/fragment/app/DialogFragment;->show(Landroidx/fragment/app/G;Ljava/lang/String;)V

    .line 183
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    move-result-object v5

    sget-object v6, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    sget-object v7, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->SLEEPTIMER:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 184
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    move-result-object v8

    .line 185
    invoke-interface {v14}, LN8/q;->getMetricPageContext()Ljava/lang/String;

    move-result-object v12

    const/4 v9, 0x0

    .line 186
    const-string v13, "contextualAction"

    const/4 v10, 0x0

    const/4 v11, 0x0

    invoke-static/range {v5 .. v13}, Lcom/apple/android/music/metrics/b;->u(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V

    goto/16 :goto_16

    .line 187
    :pswitch_12
    invoke-static {v3}, LC9/e;->i(Lcom/apple/android/music/model/CollectionItemView;)Lcom/apple/android/music/mediaapi/models/MediaEntity;

    move-result-object v1

    .line 188
    new-instance v2, Lcom/apple/android/music/common/actionsheet/M;

    invoke-direct {v2}, Lcom/apple/android/music/common/actionsheet/M;-><init>()V

    .line 189
    new-instance v3, Landroid/os/Bundle;

    invoke-direct {v3}, Landroid/os/Bundle;-><init>()V

    .line 190
    invoke-virtual {v3, v7, v1}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 191
    invoke-virtual {v2, v3}, Landroidx/fragment/app/o;->setArguments(Landroid/os/Bundle;)V

    .line 192
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->I()Lcom/apple/android/music/common/activity/BaseActivity;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    move-result-object v0

    const-class v1, Lcom/apple/android/music/common/actionsheet/M;

    invoke-virtual {v1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v2, v0, v1}, Landroidx/fragment/app/DialogFragment;->show(Landroidx/fragment/app/G;Ljava/lang/String;)V

    goto/16 :goto_16

    .line 193
    :pswitch_13
    new-instance v2, Landroid/os/Bundle;

    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 194
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    move-result-object v4

    invoke-virtual {v4}, Lk/d;->getResources()Landroid/content/res/Resources;

    move-result-object v4

    const v5, 0x7f05000f

    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getBoolean(I)Z

    move-result v4

    if-nez v4, :cond_19

    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->isEditable()Z

    move-result v4

    if-eqz v4, :cond_1a

    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->isSmartGenius()Z

    move-result v4

    if-nez v4, :cond_1a

    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->isSmart()Z

    move-result v4

    if-nez v4, :cond_1a

    :cond_19
    const/4 v5, 0x1

    goto :goto_d

    .line 195
    :cond_1a
    sget-object v4, Lcom/apple/android/music/utils/w0;->COVER_ONLY:Lcom/apple/android/music/utils/w0;

    invoke-static {v2, v4}, Lcom/apple/android/music/utils/ExtensionsKt;->k(Landroid/os/Bundle;Lcom/apple/android/music/utils/w0;)V

    .line 196
    const-string v4, "intent_key_edit_title"

    const/4 v5, 0x1

    invoke-virtual {v2, v4, v5}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    goto :goto_e

    .line 197
    :goto_d
    sget-object v4, Lcom/apple/android/music/utils/w0;->EXISTING_PLAYLIST:Lcom/apple/android/music/utils/w0;

    invoke-static {v2, v4}, Lcom/apple/android/music/utils/ExtensionsKt;->k(Landroid/os/Bundle;Lcom/apple/android/music/utils/w0;)V

    .line 198
    :goto_e
    invoke-static {v2}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt;->b(Landroid/os/Bundle;)V

    .line 199
    const-string v4, "intent_key_edit_playlist_item"

    invoke-virtual {v2, v4, v3}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 200
    const-string v6, "launchMode"

    invoke-virtual {v2, v6, v5}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 201
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getPersistentId()J

    move-result-wide v5

    const-string v7, "intent_key_edit_playlist_item_id"

    invoke-virtual {v2, v7, v5, v6}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 202
    invoke-virtual {v2, v4, v3}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 203
    instance-of v4, v3, Lcom/apple/android/music/model/Playlist;

    if-eqz v4, :cond_1b

    .line 204
    move-object v4, v3

    check-cast v4, Lcom/apple/android/music/model/Playlist;

    invoke-virtual {v4}, Lcom/apple/android/music/model/PlaylistCollectionItem;->isCollaborative()Z

    move-result v4

    const-string v5, "intent_key_is_editing_collaboration_playlist"

    invoke-virtual {v2, v5, v4}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 205
    :cond_1b
    const-string v4, "artworks_url"

    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrls()[Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v2, v4, v5}, Landroid/os/BaseBundle;->putStringArray(Ljava/lang/String;[Ljava/lang/String;)V

    .line 206
    const-string v4, "artwork_url"

    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v4, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 207
    const-string v3, "intent_key_add_item_to_playlist_in_mode"

    iget-boolean v0, v0, Lcom/apple/android/music/common/r;->H:Z

    invoke-virtual {v2, v3, v0}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    const v0, 0x7f0a02f3

    .line 208
    invoke-virtual {v2, v13, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    move-result v0

    .line 209
    invoke-static {v1, v0, v2}, LM9/p;->o(Landroid/view/View;ILandroid/os/Bundle;)V

    goto/16 :goto_16

    .line 210
    :pswitch_14
    sget-object v1, LXa/c$b;->unhide:LXa/c$b;

    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    invoke-virtual {v0, v3, v1, v4}, Lcom/apple/android/music/common/r;->t0(Lcom/apple/android/music/model/CollectionItemView;LXa/c$b;I)V

    goto/16 :goto_16

    .line 211
    :pswitch_15
    sget-object v1, LXa/c$b;->hide:LXa/c$b;

    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    invoke-virtual {v0, v3, v1, v4}, Lcom/apple/android/music/common/r;->t0(Lcom/apple/android/music/model/CollectionItemView;LXa/c$b;I)V

    goto/16 :goto_16

    .line 212
    :pswitch_16
    invoke-virtual {v0, v4, v1, v3}, Lcom/apple/android/music/common/r;->y(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    goto/16 :goto_16

    .line 213
    :pswitch_17
    invoke-virtual {v0, v4, v1, v3}, Lcom/apple/android/music/common/r;->y(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    goto/16 :goto_16

    .line 214
    :pswitch_18
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    move-result-object v1

    check-cast v3, Lcom/apple/android/music/model/BaseContentItem;

    .line 215
    new-instance v2, Ljava/util/ArrayList;

    const/4 v4, 0x3

    invoke-direct {v2, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 216
    sget-object v4, Lcom/apple/android/music/commerce/fragments/b$e;->VERTICAL:Lcom/apple/android/music/commerce/fragments/b$e;

    .line 217
    invoke-virtual {v3}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    move-result-object v5

    filled-new-array {v5}, [Ljava/lang/Object;

    move-result-object v5

    const v6, 0x7f140882

    invoke-virtual {v1, v6, v5}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v5

    const v6, 0x7f140881

    .line 218
    invoke-virtual {v1, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v6

    .line 219
    new-instance v7, Lcom/apple/android/music/commerce/fragments/b$d;

    const v8, 0x7f140161

    invoke-virtual {v1, v8}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v8

    new-instance v9, Lcom/apple/android/music/common/actionsheet/m;

    invoke-direct {v9, v0, v3}, Lcom/apple/android/music/common/actionsheet/m;-><init>(Lcom/apple/android/music/common/actionsheet/e;Lcom/apple/android/music/model/BaseContentItem;)V

    invoke-direct {v7, v8, v9}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    invoke-virtual {v2, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 220
    new-instance v7, Lcom/apple/android/music/commerce/fragments/b$d;

    const v8, 0x7f140160

    invoke-virtual {v1, v8}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v8

    new-instance v9, Lcom/apple/android/music/common/actionsheet/n;

    invoke-direct {v9, v0, v3}, Lcom/apple/android/music/common/actionsheet/n;-><init>(Lcom/apple/android/music/common/actionsheet/e;Lcom/apple/android/music/model/BaseContentItem;)V

    invoke-direct {v7, v8, v9}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    invoke-virtual {v2, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 221
    new-instance v0, Lcom/apple/android/music/commerce/fragments/b$d;

    const v3, 0x7f140295

    invoke-virtual {v1, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v3

    const/4 v7, 0x0

    invoke-direct {v0, v3, v7}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 222
    invoke-static {v2, v0}, LI6/P;->d(Ljava/util/ArrayList;Lcom/apple/android/music/commerce/fragments/b$d;)Lcom/apple/android/music/commerce/fragments/b$c;

    move-result-object v0

    .line 223
    iput-object v5, v0, Lcom/apple/android/music/commerce/fragments/b$c;->a:Ljava/lang/String;

    .line 224
    iput-object v6, v0, Lcom/apple/android/music/commerce/fragments/b$c;->b:Ljava/lang/String;

    .line 225
    iput-object v2, v0, Lcom/apple/android/music/commerce/fragments/b$c;->c:Ljava/util/ArrayList;

    const/4 v3, 0x1

    .line 226
    iput-boolean v3, v0, Lcom/apple/android/music/commerce/fragments/b$c;->d:Z

    if-eqz v4, :cond_1c

    .line 227
    iput-object v4, v0, Lcom/apple/android/music/commerce/fragments/b$c;->f:Lcom/apple/android/music/commerce/fragments/b$e;

    .line 228
    :cond_1c
    invoke-virtual {v1, v0}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->l0(Lcom/apple/android/music/commerce/fragments/b$c;)V

    goto/16 :goto_16

    .line 229
    :pswitch_19
    invoke-virtual {v0, v4, v1, v3}, Lcom/apple/android/music/common/r;->y(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    goto/16 :goto_16

    .line 230
    :pswitch_1a
    invoke-virtual {v0, v4, v1, v3}, Lcom/apple/android/music/common/r;->y(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    goto/16 :goto_16

    .line 231
    :pswitch_1b
    invoke-virtual {v0, v4, v1, v3}, Lcom/apple/android/music/common/r;->y(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    goto/16 :goto_16

    .line 232
    :pswitch_1c
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    move-result-object v1

    check-cast v3, Lcom/apple/android/music/model/BaseContentItem;

    .line 233
    new-instance v2, Ljava/util/ArrayList;

    const/4 v5, 0x3

    invoke-direct {v2, v5}, Ljava/util/ArrayList;-><init>(I)V

    .line 234
    sget-object v5, Lcom/apple/android/music/commerce/fragments/b$e;->HORIZONTAL:Lcom/apple/android/music/commerce/fragments/b$e;

    .line 235
    invoke-virtual {v3}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    move-result-object v6

    filled-new-array {v6}, [Ljava/lang/Object;

    move-result-object v6

    const v7, 0x7f14026c

    invoke-virtual {v1, v7, v6}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v6

    const v7, 0x7f14026b

    .line 236
    invoke-virtual {v1, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v7

    .line 237
    new-instance v8, Lcom/apple/android/music/commerce/fragments/b$d;

    const v9, 0x7f140295

    invoke-virtual {v1, v9}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v9

    const/4 v10, 0x0

    invoke-direct {v8, v9, v10}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    invoke-virtual {v2, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 238
    new-instance v8, Lcom/apple/android/music/commerce/fragments/b$d;

    const v9, 0x7f14026a

    invoke-virtual {v1, v9}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v9

    new-instance v10, Lcom/apple/android/music/common/actionsheet/l;

    invoke-direct {v10, v0, v3, v4}, Lcom/apple/android/music/common/actionsheet/l;-><init>(Lcom/apple/android/music/common/actionsheet/e;Lcom/apple/android/music/model/BaseContentItem;I)V

    invoke-direct {v8, v9, v10}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    const v0, 0x7f0600bf

    .line 239
    invoke-virtual {v1, v0}, Landroid/content/Context;->getColor(I)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    .line 240
    iput-object v0, v8, Lcom/apple/android/music/commerce/fragments/b$d;->c:Ljava/lang/Integer;

    .line 241
    invoke-static {v2, v8}, LI6/P;->d(Ljava/util/ArrayList;Lcom/apple/android/music/commerce/fragments/b$d;)Lcom/apple/android/music/commerce/fragments/b$c;

    move-result-object v0

    .line 242
    iput-object v6, v0, Lcom/apple/android/music/commerce/fragments/b$c;->a:Ljava/lang/String;

    .line 243
    iput-object v7, v0, Lcom/apple/android/music/commerce/fragments/b$c;->b:Ljava/lang/String;

    .line 244
    iput-object v2, v0, Lcom/apple/android/music/commerce/fragments/b$c;->c:Ljava/util/ArrayList;

    const/4 v3, 0x1

    .line 245
    iput-boolean v3, v0, Lcom/apple/android/music/commerce/fragments/b$c;->d:Z

    if-eqz v5, :cond_1d

    .line 246
    iput-object v5, v0, Lcom/apple/android/music/commerce/fragments/b$c;->f:Lcom/apple/android/music/commerce/fragments/b$e;

    .line 247
    :cond_1d
    invoke-virtual {v1, v0}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->l0(Lcom/apple/android/music/commerce/fragments/b$c;)V

    goto/16 :goto_16

    :pswitch_1d
    const/16 v20, 0x0

    .line 248
    invoke-static/range {v20 .. v20}, Lja/i0;->n(Z)V

    .line 249
    invoke-static {}, Lja/i0;->f()Z

    move-result v0

    if-nez v0, :cond_2f

    .line 250
    invoke-static {}, Lja/i0;->l()V

    goto/16 :goto_16

    .line 251
    :pswitch_1e
    invoke-static/range {v18 .. v18}, Lja/i0;->n(Z)V

    .line 252
    invoke-static {}, Lja/i0;->f()Z

    move-result v0

    if-nez v0, :cond_2f

    .line 253
    invoke-static {}, Lja/i0;->l()V

    goto/16 :goto_16

    :pswitch_1f
    const/16 v20, 0x0

    .line 254
    invoke-static/range {v20 .. v20}, Lja/i0;->m(Z)V

    .line 255
    invoke-static {}, Lja/i0;->f()Z

    move-result v0

    if-nez v0, :cond_2f

    .line 256
    invoke-static {}, Lja/i0;->l()V

    goto/16 :goto_16

    :pswitch_20
    move/from16 v1, v18

    .line 257
    invoke-static {v1}, Lja/i0;->m(Z)V

    .line 258
    invoke-static {}, Lja/i0;->f()Z

    move-result v0

    if-nez v0, :cond_2f

    .line 259
    invoke-static {}, Lja/i0;->l()V

    goto/16 :goto_16

    :pswitch_21
    const/4 v14, 0x0

    goto :goto_f

    :pswitch_22
    move/from16 v1, v18

    .line 260
    new-instance v14, Landroid/os/Bundle;

    invoke-direct {v14}, Landroid/os/Bundle;-><init>()V

    .line 261
    const-string v2, "BUNDLE_LYRICS_LOAD_REQUESTED"

    invoke-virtual {v14, v2, v1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 262
    :goto_f
    invoke-virtual {v0, v14}, Lcom/apple/android/music/common/actionsheet/e;->B0(Landroid/os/Bundle;)V

    goto/16 :goto_16

    .line 263
    :pswitch_23
    instance-of v1, v3, Lcom/apple/android/music/model/AlbumCollectionItem;

    if-eqz v1, :cond_1e

    .line 264
    check-cast v3, Lcom/apple/android/music/model/AlbumCollectionItem;

    invoke-virtual {v3}, Lcom/apple/android/music/model/AlbumCollectionItem;->getClassicalUrl()Ljava/lang/String;

    move-result-object v14

    goto :goto_10

    .line 265
    :cond_1e
    instance-of v1, v3, Lcom/apple/android/music/model/ArtistCollectionItem;

    if-eqz v1, :cond_1f

    .line 266
    check-cast v3, Lcom/apple/android/music/model/ArtistCollectionItem;

    invoke-virtual {v3}, Lcom/apple/android/music/model/ArtistCollectionItem;->getClassicalUrl()Ljava/lang/String;

    move-result-object v14

    goto :goto_10

    :cond_1f
    const/4 v14, 0x0

    .line 267
    :goto_10
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    move-result-object v1

    if-eqz v14, :cond_2f

    if-eqz v1, :cond_2f

    .line 268
    iget-object v0, v0, Lcom/apple/android/music/common/actionsheet/e;->e0:Lk7/e;

    sget-object v2, Lk7/c;->CONTEXTUAL_MENU_ITEM:Lk7/c;

    invoke-virtual {v0, v1, v14, v2}, Lk7/e;->e(Landroid/content/Context;Ljava/lang/String;Lk7/c;)V

    goto/16 :goto_16

    .line 269
    :pswitch_24
    iget-object v5, v9, Lcom/apple/android/music/common/actionsheet/J;->h:Ljava/io/Serializable;

    if-eqz v5, :cond_2f

    .line 270
    new-instance v6, Landroid/os/Bundle;

    invoke-direct {v6}, Landroid/os/Bundle;-><init>()V

    const v7, 0x7f0a071e

    .line 271
    invoke-virtual {v6, v13, v7}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 272
    const-string v7, "key_multiply_radio_upcoming_shows"

    invoke-virtual {v6, v7, v5}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 273
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    move-result-object v5

    const-string v7, "key_multiply_radio_station_id"

    invoke-virtual {v6, v7, v5}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 274
    const-string v5, "titleOfPage"

    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v6, v5, v7}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 275
    const-string v5, "key_id"

    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v6, v5, v7}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const v5, 0x7f0a02f3

    .line 276
    invoke-virtual {v6, v13, v5}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    move-result v5

    .line 277
    invoke-static {v1, v5, v6}, LM9/p;->o(Landroid/view/View;ILandroid/os/Bundle;)V

    .line 278
    new-instance v13, Ljava/util/HashMap;

    invoke-direct {v13}, Ljava/util/HashMap;-><init>()V

    .line 279
    const-string v1, "station"

    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v13, v1, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 280
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    move-result-object v7

    sget-object v8, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    sget-object v9, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->NAVIGATE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 281
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getUrl()Ljava/lang/String;

    move-result-object v11

    .line 282
    invoke-virtual {v0, v4, v2}, Lcom/apple/android/music/common/r;->L(ILcom/apple/android/music/model/CollectionItemView;)Ljava/util/ArrayList;

    move-result-object v12

    .line 283
    const-string v10, "fullSchedule"

    invoke-static/range {v7 .. v13}, Lcom/apple/android/music/metrics/b;->t(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)V

    goto/16 :goto_16

    .line 284
    :pswitch_25
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    move-result v1

    const/16 v4, 0x9

    if-ne v1, v4, :cond_20

    .line 285
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    move-result-object v1

    invoke-interface {v2}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    move-result-object v2

    const/4 v5, 0x0

    .line 286
    invoke-virtual {v0, v1, v3, v2, v5}, Lcom/apple/android/music/common/r;->j0(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;Ljava/lang/String;)V

    goto/16 :goto_16

    :cond_20
    const/4 v5, 0x0

    if-eqz v12, :cond_2f

    .line 287
    invoke-interface {v12}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    move-result v1

    if-ne v1, v4, :cond_2f

    .line 288
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    move-result-object v1

    invoke-interface {v2}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    move-result-object v2

    .line 289
    invoke-virtual {v0, v1, v12, v2, v5}, Lcom/apple/android/music/common/r;->j0(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;Ljava/lang/String;)V

    goto/16 :goto_16

    :pswitch_26
    const/4 v5, 0x0

    .line 290
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    move-result-object v1

    invoke-interface {v2}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    move-result-object v2

    .line 291
    invoke-virtual {v0, v1, v3, v2, v5}, Lcom/apple/android/music/common/r;->j0(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;Ljava/lang/String;)V

    goto/16 :goto_16

    .line 292
    :pswitch_27
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v0, v1, v3, v2}, Lcom/apple/android/music/common/actionsheet/e;->A0(Landroid/view/View;Lcom/apple/android/music/model/CollectionItemView;Ljava/lang/Boolean;)V

    .line 293
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    move-result-object v4

    sget-object v5, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    sget-object v6, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->REPORTCONCERNS:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 294
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    move-result-object v7

    .line 295
    invoke-interface {v14}, LN8/q;->getMetricPageContext()Ljava/lang/String;

    move-result-object v11

    const/4 v8, 0x0

    .line 296
    const-string v12, "contextualAction"

    const/4 v9, 0x0

    const/4 v10, 0x0

    invoke-static/range {v4 .. v12}, Lcom/apple/android/music/metrics/b;->u(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V

    goto/16 :goto_16

    .line 297
    :pswitch_28
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {v0, v1, v3, v2}, Lcom/apple/android/music/common/actionsheet/e;->A0(Landroid/view/View;Lcom/apple/android/music/model/CollectionItemView;Ljava/lang/Boolean;)V

    .line 298
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    move-result-object v4

    sget-object v5, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    sget-object v6, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->REPORTCONCERNS:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 299
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    move-result-object v7

    .line 300
    invoke-interface {v14}, LN8/q;->getMetricPageContext()Ljava/lang/String;

    move-result-object v11

    const/4 v8, 0x0

    .line 301
    const-string v12, "contextualAction"

    const/4 v9, 0x0

    const/4 v10, 0x0

    invoke-static/range {v4 .. v12}, Lcom/apple/android/music/metrics/b;->u(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V

    goto/16 :goto_16

    :pswitch_29
    if-eqz v9, :cond_21

    .line 302
    iget-object v1, v9, Lcom/apple/android/music/common/actionsheet/J;->f:Ljava/lang/String;

    if-eqz v1, :cond_21

    goto :goto_11

    :cond_21
    const/4 v1, 0x0

    .line 303
    :goto_11
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    move-result-object v26

    sget-object v2, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 304
    new-instance v2, Ljava/util/HashMap;

    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 305
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    move-result v4

    .line 306
    sget-object v5, LN8/c;->Companion:LN8/c$c;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v4}, LN8/c$c;->a(I)Ljava/lang/String;

    move-result-object v4

    .line 307
    invoke-virtual {v2, v15, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    if-nez v1, :cond_22

    .line 308
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    move-result-object v1

    :cond_22
    move-object/from16 v29, v1

    .line 309
    sget-object v27, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    sget-object v28, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->ADD:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v33, 0x0

    const-string v34, "contextualAction"

    move-object/from16 v32, v2

    invoke-static/range {v26 .. v34}, Lcom/apple/android/music/metrics/b;->u(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V

    .line 310
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    move-result-object v1

    iget-object v0, v0, Lcom/apple/android/music/common/r;->x:LF9/a;

    sget-object v2, Lcom/apple/android/music/player/L0;->a:Lcom/apple/android/music/player/L0;

    invoke-static {v1, v11}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v2, 0x2

    const/4 v5, 0x0

    .line 311
    invoke-static {v3, v1, v0, v2, v5}, Lcom/apple/android/music/player/L0;->C(Lcom/apple/android/music/model/CollectionItemView;Landroid/content/Context;LF9/a;ILcom/apple/android/music/player/a1;)V

    goto/16 :goto_16

    .line 312
    :pswitch_2a
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    move-result-object v6

    sget-object v1, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 313
    new-instance v12, Ljava/util/HashMap;

    invoke-direct {v12}, Ljava/util/HashMap;-><init>()V

    .line 314
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    move-result v1

    .line 315
    sget-object v2, LN8/c;->Companion:LN8/c$c;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v1}, LN8/c$c;->a(I)Ljava/lang/String;

    move-result-object v1

    .line 316
    invoke-virtual {v12, v15, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 317
    sget-object v7, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    sget-object v8, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->SELECT:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    move-result-object v9

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v13, 0x0

    const-string v14, "contextualAction"

    invoke-static/range {v6 .. v14}, Lcom/apple/android/music/metrics/b;->u(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V

    .line 318
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    move-result-object v1

    iget-object v0, v0, Lcom/apple/android/music/common/r;->x:LF9/a;

    invoke-static {v0, v1, v3}, Lcom/apple/android/music/player/L0;->b(LF9/a;Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;)V

    goto/16 :goto_16

    .line 319
    :pswitch_2b
    instance-of v1, v3, Lcom/apple/android/music/model/BaseContentItem;

    if-eqz v1, :cond_2f

    .line 320
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    move-result-object v1

    invoke-static {v1, v3, v6}, Lcom/apple/android/music/metrics/b;->z(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;)V

    .line 321
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    move-result-object v0

    check-cast v3, Lcom/apple/android/music/model/BaseContentItem;

    sget-object v1, Lcom/apple/android/music/download/controller/a;->a:Lcom/apple/android/music/download/controller/a;

    invoke-static {v0, v11}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 v1, 0x1c

    const/4 v2, 0x0

    invoke-static {v0, v3, v2, v1}, Lcom/apple/android/music/download/controller/a;->d(Landroid/content/Context;Lcom/apple/android/music/model/BaseContentItem;ZI)V

    goto/16 :goto_16

    .line 322
    :pswitch_2c
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    move-result-object v1

    if-eqz v1, :cond_2f

    instance-of v1, v3, Lcom/apple/android/music/model/BaseContentItem;

    if-eqz v1, :cond_2f

    .line 323
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->isDownloaded()Z

    move-result v1

    if-eqz v1, :cond_24

    .line 324
    sget-object v1, Lcom/apple/android/music/settings/services/MediaTransferService;->f:Lcom/apple/android/music/settings/services/MediaTransferService$b;

    .line 325
    sget-object v2, Lcom/apple/android/music/settings/services/MediaTransferService$b;->ONGOING:Lcom/apple/android/music/settings/services/MediaTransferService$b;

    if-ne v1, v2, :cond_24

    .line 326
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    move-result-object v1

    new-instance v2, Lcom/apple/android/music/commerce/fragments/b$c;

    invoke-direct {v2}, Lcom/apple/android/music/commerce/fragments/b$c;-><init>()V

    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    move-result-object v3

    invoke-virtual {v3}, Lk/d;->getResources()Landroid/content/res/Resources;

    move-result-object v3

    const v4, 0x7f140702

    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v3

    .line 327
    iput-object v3, v2, Lcom/apple/android/music/commerce/fragments/b$c;->a:Ljava/lang/String;

    .line 328
    sget-object v3, Lcom/apple/android/music/settings/services/MediaTransferService;->e:Lcom/apple/android/music/download/g;

    .line 329
    sget-object v4, Lcom/apple/android/music/download/g;->SDCARD:Lcom/apple/android/music/download/g;

    if-ne v3, v4, :cond_23

    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    move-result-object v0

    invoke-virtual {v0}, Lk/d;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const v3, 0x7f140700

    invoke-virtual {v0, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    goto :goto_12

    .line 330
    :cond_23
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    move-result-object v0

    invoke-virtual {v0}, Lk/d;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const v3, 0x7f1406fe

    invoke-virtual {v0, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    .line 331
    :goto_12
    iput-object v0, v2, Lcom/apple/android/music/commerce/fragments/b$c;->b:Ljava/lang/String;

    .line 332
    invoke-virtual {v1, v2}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->l0(Lcom/apple/android/music/commerce/fragments/b$c;)V

    goto/16 :goto_16

    :cond_24
    if-eqz v9, :cond_2f

    .line 333
    iget-wide v0, v9, Lcom/apple/android/music/common/actionsheet/J;->b:J

    const-wide/16 v4, -0x1

    cmp-long v2, v0, v4

    if-eqz v2, :cond_2f

    .line 334
    check-cast v3, Lcom/apple/android/music/model/BaseContentItem;

    .line 335
    invoke-static {v3}, LF9/o;->s(Lcom/apple/android/music/model/BaseContentItem;)Z

    move-result v2

    if-nez v2, :cond_25

    goto/16 :goto_16

    .line 336
    :cond_25
    new-instance v2, LD9/i;

    iget-object v4, v9, Lcom/apple/android/music/common/actionsheet/J;->a:Ljava/lang/String;

    invoke-direct {v2, v4, v0, v1, v3}, LD9/i;-><init>(Ljava/lang/String;JLcom/apple/android/music/model/BaseContentItem;)V

    .line 337
    iget v0, v9, Lcom/apple/android/music/common/actionsheet/J;->e:I

    iput v0, v2, LD9/q;->f:I

    .line 338
    invoke-virtual {v2}, LD9/e;->d()V

    goto/16 :goto_16

    :pswitch_2d
    move/from16 v1, v18

    const/4 v2, 0x0

    .line 339
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    move-result-object v4

    if-eqz v4, :cond_2f

    instance-of v4, v3, Lcom/apple/android/music/model/BaseContentItem;

    if-eqz v4, :cond_2f

    .line 340
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->isDownloaded()Z

    move-result v4

    if-eqz v4, :cond_27

    .line 341
    sget-object v4, Lcom/apple/android/music/settings/services/MediaTransferService;->f:Lcom/apple/android/music/settings/services/MediaTransferService$b;

    .line 342
    sget-object v5, Lcom/apple/android/music/settings/services/MediaTransferService$b;->ONGOING:Lcom/apple/android/music/settings/services/MediaTransferService$b;

    if-ne v4, v5, :cond_27

    .line 343
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    move-result-object v1

    new-instance v2, Lcom/apple/android/music/commerce/fragments/b$c;

    invoke-direct {v2}, Lcom/apple/android/music/commerce/fragments/b$c;-><init>()V

    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    move-result-object v3

    invoke-virtual {v3}, Lk/d;->getResources()Landroid/content/res/Resources;

    move-result-object v3

    const v4, 0x7f140702

    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v3

    .line 344
    iput-object v3, v2, Lcom/apple/android/music/commerce/fragments/b$c;->a:Ljava/lang/String;

    .line 345
    sget-object v3, Lcom/apple/android/music/settings/services/MediaTransferService;->e:Lcom/apple/android/music/download/g;

    .line 346
    sget-object v4, Lcom/apple/android/music/download/g;->SDCARD:Lcom/apple/android/music/download/g;

    if-ne v3, v4, :cond_26

    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    move-result-object v0

    invoke-virtual {v0}, Lk/d;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const v3, 0x7f140700

    invoke-virtual {v0, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    goto :goto_13

    .line 347
    :cond_26
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    move-result-object v0

    invoke-virtual {v0}, Lk/d;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const v3, 0x7f1406fe

    invoke-virtual {v0, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    .line 348
    :goto_13
    iput-object v0, v2, Lcom/apple/android/music/commerce/fragments/b$c;->b:Ljava/lang/String;

    .line 349
    invoke-virtual {v1, v2}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->l0(Lcom/apple/android/music/commerce/fragments/b$c;)V

    goto/16 :goto_16

    .line 350
    :cond_27
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->isInLibrary()Z

    move-result v4

    if-nez v4, :cond_28

    .line 351
    check-cast v3, Lcom/apple/android/music/model/BaseContentItem;

    iget-boolean v0, v0, Lcom/apple/android/music/common/r;->H:Z

    invoke-static {v3, v0}, LF9/o;->z(Lcom/apple/android/music/model/BaseContentItem;Z)V

    goto/16 :goto_16

    .line 352
    :cond_28
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    move-result-object v4

    move-object v5, v3

    check-cast v5, Lcom/apple/android/music/model/BaseContentItem;

    iget-boolean v6, v0, Lcom/apple/android/music/common/r;->H:Z

    sget-object v3, Lcom/apple/android/music/common/actionsheet/A;->DELETE_FROM_LIBRARY:Lcom/apple/android/music/common/actionsheet/A;

    if-ne v8, v3, :cond_29

    move v9, v1

    goto :goto_14

    :cond_29
    move v9, v2

    :goto_14
    iget-object v7, v0, Lcom/apple/android/music/common/actionsheet/e;->Y:Lcom/apple/android/music/common/actionsheet/J;

    const/4 v8, 0x0

    invoke-static/range {v4 .. v9}, Lcom/apple/android/music/common/actionsheet/s;->e(Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/BaseContentItem;ZLcom/apple/android/music/common/actionsheet/J;ZZ)V

    goto/16 :goto_16

    .line 353
    :pswitch_2e
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    move-result-object v0

    invoke-static {v0, v3}, Lcom/apple/android/music/player/L0;->n(Landroid/app/Activity;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 354
    invoke-virtual/range {v25 .. v25}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    move-result-object v0

    instance-of v0, v0, Lcom/apple/android/music/common/activity/BaseActivity;

    if-eqz v0, :cond_2f

    .line 355
    invoke-virtual/range {v25 .. v25}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    move-result-object v0

    check-cast v0, Lcom/apple/android/music/common/activity/BaseActivity;

    invoke-virtual {v0}, Lcom/apple/android/music/common/activity/BaseActivity;->O0()V

    goto/16 :goto_16

    .line 356
    :pswitch_2f
    sget-object v2, Lja/L0;->a:Lja/L0;

    invoke-static {}, Lja/L0;->a()Lja/E0;

    move-result-object v2

    sget-object v3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    sget-object v4, Lja/L0;->l:LO2/e$a;

    invoke-virtual {v2, v4, v3}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    .line 357
    invoke-static {}, Lja/Y;->g()Z

    move-result v3

    if-nez v2, :cond_2a

    if-eqz v3, :cond_2a

    .line 358
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 359
    new-instance v3, Lcom/apple/android/music/commerce/fragments/b$d;

    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    move-result-object v5

    const v6, 0x7f140212

    invoke-virtual {v5, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v5

    new-instance v6, Lcom/apple/android/music/common/actionsheet/f;

    invoke-direct {v6, v0, v1}, Lcom/apple/android/music/common/actionsheet/f;-><init>(Lcom/apple/android/music/common/actionsheet/e;Landroid/view/View;)V

    invoke-direct {v3, v5, v6}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 360
    new-instance v3, Lcom/apple/android/music/commerce/fragments/b$d;

    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    move-result-object v5

    const v6, 0x7f140211

    invoke-virtual {v5, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v5

    new-instance v6, Lcom/apple/android/music/common/actionsheet/g;

    invoke-direct {v6, v0, v1}, Lcom/apple/android/music/common/actionsheet/g;-><init>(Lcom/apple/android/music/common/actionsheet/e;Landroid/view/View;)V

    invoke-direct {v3, v5, v6}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 361
    invoke-static {v2, v3}, LI6/P;->d(Ljava/util/ArrayList;Lcom/apple/android/music/commerce/fragments/b$d;)Lcom/apple/android/music/commerce/fragments/b$c;

    move-result-object v1

    .line 362
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    move-result-object v3

    const v5, 0x7f140214

    invoke-virtual {v3, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v3

    .line 363
    iput-object v3, v1, Lcom/apple/android/music/commerce/fragments/b$c;->a:Ljava/lang/String;

    .line 364
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    move-result-object v3

    const v5, 0x7f140213

    invoke-virtual {v3, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v3

    .line 365
    iput-object v3, v1, Lcom/apple/android/music/commerce/fragments/b$c;->b:Ljava/lang/String;

    .line 366
    iput-object v2, v1, Lcom/apple/android/music/commerce/fragments/b$c;->c:Ljava/util/ArrayList;

    .line 367
    new-instance v2, Lcom/apple/android/music/common/actionsheet/h;

    invoke-direct {v2, v0}, Lcom/apple/android/music/common/actionsheet/h;-><init>(Lcom/apple/android/music/common/actionsheet/e;)V

    .line 368
    iput-object v2, v1, Lcom/apple/android/music/commerce/fragments/b$c;->e:Landroid/content/DialogInterface$OnDismissListener;

    .line 369
    invoke-static {v1}, Lcom/apple/android/music/commerce/fragments/b;->e1(Lcom/apple/android/music/commerce/fragments/b$c;)Lcom/apple/android/music/commerce/fragments/b;

    move-result-object v1

    .line 370
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    move-result-object v0

    const-string v2, "b"

    invoke-virtual {v1, v0, v2}, Lcom/apple/android/music/commerce/fragments/b;->show(Landroidx/fragment/app/G;Ljava/lang/String;)V

    .line 371
    invoke-static {}, Lja/L0;->a()Lja/E0;

    move-result-object v0

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v0, v4, v1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    goto/16 :goto_16

    :cond_2a
    if-eqz v2, :cond_2f

    .line 372
    invoke-virtual {v0, v1}, Lcom/apple/android/music/common/actionsheet/e;->z0(Landroid/view/View;)V

    .line 373
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    move-result-object v0

    invoke-static {v0}, Lcom/apple/android/music/common/r;->P(Lcom/apple/android/music/common/activity/BaseActivity;)V

    goto/16 :goto_16

    .line 374
    :pswitch_30
    invoke-static {}, Lgc/d;->d()Lgc/d;

    move-result-object v1

    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    move-result-object v2

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v2}, Lgc/d;->f(Landroid/content/Context;)Z

    move-result v1

    if-nez v1, :cond_2c

    if-eqz v25, :cond_2b

    .line 375
    invoke-static/range {v25 .. v25}, Lcom/apple/android/music/utils/ExtensionsKt;->w(Landroidx/fragment/app/DialogFragment;)V

    .line 376
    :cond_2b
    invoke-static {}, Lgc/d;->d()Lgc/d;

    move-result-object v1

    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    move-result-object v0

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0}, Lgc/d;->i(Landroid/content/Context;)V

    goto/16 :goto_16

    .line 377
    :cond_2c
    instance-of v1, v3, Lcom/apple/android/music/model/BaseContentItem;

    if-eqz v1, :cond_2f

    .line 378
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    move-result-object v4

    sget-object v1, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 379
    sget-object v5, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->menuItem:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    sget-object v6, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->ADD:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    sget-object v1, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionDetail;->ADD_TO_LIBRARY:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionDetail;

    invoke-virtual {v1}, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionDetail;->getDetailName()Ljava/lang/String;

    move-result-object v7

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v8, 0x0

    invoke-static/range {v4 .. v10}, Lcom/apple/android/music/metrics/b;->t(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)V

    .line 380
    check-cast v3, Lcom/apple/android/music/model/BaseContentItem;

    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    move-result-object v0

    invoke-static {v3, v0}, LF9/o;->a(Lcom/apple/android/music/model/BaseContentItem;Landroid/content/Context;)V

    goto :goto_16

    :cond_2d
    move-object/from16 v25, v12

    const/4 v5, 0x0

    .line 381
    instance-of v1, v8, Lcom/apple/android/music/common/actionsheet/D;

    if-eqz v1, :cond_2f

    check-cast v8, Lcom/apple/android/music/common/actionsheet/D;

    .line 382
    iget-object v1, v8, Lcom/apple/android/music/common/actionsheet/D;->a:Lcom/apple/android/music/model/CollectionItemView;

    .line 383
    instance-of v2, v1, Lcom/apple/android/music/model/Concert;

    if-eqz v2, :cond_2e

    check-cast v1, Lcom/apple/android/music/model/Concert;

    invoke-virtual {v1}, Lcom/apple/android/music/model/Concert;->getTickets()[Lcom/apple/android/music/model/Ticket;

    move-result-object v1

    if-eqz v1, :cond_2e

    iget v2, v8, Lcom/apple/android/music/common/actionsheet/D;->b:I

    invoke-static {v2, v1}, Lbi/n;->W(I[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/apple/android/music/model/Ticket;

    goto :goto_15

    :cond_2e
    move-object v1, v5

    :goto_15
    if-eqz v1, :cond_2f

    .line 384
    invoke-virtual {v1}, Lcom/apple/android/music/model/Ticket;->getUrl()Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_2f

    .line 385
    sget-object v2, Lj8/w;->a:Lj8/w;

    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    move-result-object v3

    invoke-virtual {v1}, Lcom/apple/android/music/model/Ticket;->getUrl()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v3, v11}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "url"

    invoke-static {v4, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 386
    new-instance v2, Landroid/content/Intent;

    .line 387
    invoke-static {v4}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v4

    .line 388
    invoke-direct {v2, v10, v4}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 389
    invoke-virtual {v3, v2}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->startActivity(Landroid/content/Intent;)V

    .line 390
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    move-result-object v15

    sget-object v16, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    sget-object v17, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->NAVIGATE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 391
    invoke-virtual {v1}, Lcom/apple/android/music/model/Ticket;->getVendor()Ljava/lang/String;

    move-result-object v18

    .line 392
    invoke-virtual {v1}, Lcom/apple/android/music/model/Ticket;->getUrl()Ljava/lang/String;

    move-result-object v19

    .line 393
    invoke-interface {v14}, LN8/q;->getMetricPageContext()Ljava/lang/String;

    move-result-object v22

    const/16 v21, 0x0

    .line 394
    const-string v23, "contextualAction"

    const/16 v20, 0x0

    invoke-static/range {v15 .. v23}, Lcom/apple/android/music/metrics/b;->u(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V

    :cond_2f
    :goto_16
    if-eqz v25, :cond_30

    .line 395
    invoke-static/range {v25 .. v25}, Lcom/apple/android/music/utils/ExtensionsKt;->w(Landroidx/fragment/app/DialogFragment;)V

    :cond_30
    :goto_17
    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_30
        :pswitch_2f
        :pswitch_2e
        :pswitch_2d
        :pswitch_2d
        :pswitch_2d
        :pswitch_2c
        :pswitch_2b
        :pswitch_2a
        :pswitch_29
        :pswitch_28
        :pswitch_28
        :pswitch_28
        :pswitch_27
        :pswitch_27
        :pswitch_26
        :pswitch_26
        :pswitch_26
        :pswitch_26
        :pswitch_26
        :pswitch_26
        :pswitch_26
        :pswitch_26
        :pswitch_26
        :pswitch_26
        :pswitch_26
        :pswitch_26
        :pswitch_26
        :pswitch_26
        :pswitch_25
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_20
        :pswitch_1f
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_6
        :pswitch_6
        :pswitch_6
        :pswitch_6
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final z0(Landroid/view/View;)V
    .locals 12

    .line 1
    invoke-static {}, LF9/o;->t()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    iget-object p1, p0, Lcom/apple/android/music/common/actionsheet/e;->T:Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;

    .line 8
    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p1}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    :goto_0
    invoke-static {p0}, Lcom/apple/android/music/common/r;->u0(Landroid/app/Activity;)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :cond_1
    new-instance v0, Landroid/os/Bundle;

    .line 25
    .line 26
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 27
    .line 28
    .line 29
    const-string v1, "intent_destination_id"

    .line 30
    .line 31
    const v2, 0x7f0a008b

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 35
    .line 36
    .line 37
    invoke-static {v0}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt;->b(Landroid/os/Bundle;)V

    .line 38
    .line 39
    .line 40
    sget-object v1, Lcom/apple/android/music/library/model/LibrarySections;->PLAYLISTS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 41
    .line 42
    invoke-virtual {v1}, Lcom/apple/android/music/library/model/LibrarySections;->getPosition()I

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    const-string v3, "intent_key_library_detail_pagetype_position"

    .line 47
    .line 48
    invoke-virtual {v0, v3, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 49
    .line 50
    .line 51
    const-string v1, "intent_key_add_item_to_playlist"

    .line 52
    .line 53
    iget-object v3, p0, Lcom/apple/android/music/common/actionsheet/e;->W:Lcom/apple/android/music/model/CollectionItemView;

    .line 54
    .line 55
    invoke-virtual {v0, v1, v3}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 56
    .line 57
    .line 58
    const-string v1, "startEnterTransition"

    .line 59
    .line 60
    const v4, 0x7f010014

    .line 61
    .line 62
    .line 63
    invoke-virtual {v0, v1, v4}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 64
    .line 65
    .line 66
    const-string v1, "startExitTransition"

    .line 67
    .line 68
    const v4, 0x7f01000e

    .line 69
    .line 70
    .line 71
    invoke-virtual {v0, v1, v4}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 72
    .line 73
    .line 74
    const-string v1, "finishEnterTransition"

    .line 75
    .line 76
    invoke-virtual {v0, v1, v4}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 77
    .line 78
    .line 79
    const-string v1, "finishExitTransition"

    .line 80
    .line 81
    const v4, 0x7f01000f

    .line 82
    .line 83
    .line 84
    invoke-virtual {v0, v1, v4}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 85
    .line 86
    .line 87
    const-string v1, "intent_key_add_item_to_playlist_in_mode"

    .line 88
    .line 89
    iget-boolean v4, p0, Lcom/apple/android/music/common/r;->H:Z

    .line 90
    .line 91
    invoke-virtual {v0, v1, v4}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 92
    .line 93
    .line 94
    const-string v1, "intent_key_filter_by_entity"

    .line 95
    .line 96
    iget-object v4, p0, Lcom/apple/android/music/common/r;->x:LF9/a;

    .line 97
    .line 98
    invoke-virtual {v0, v1, v4}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 99
    .line 100
    .line 101
    const-string v1, "intent_key_fragments_to_pop"

    .line 102
    .line 103
    const/4 v4, 0x1

    .line 104
    invoke-virtual {v0, v1, v4}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 108
    .line 109
    .line 110
    move-result-object v5

    .line 111
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v8

    .line 115
    sget-object p0, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionDetail;->ADD_TO_PLAYLIST:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionDetail;

    .line 116
    .line 117
    invoke-virtual {p0}, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionDetail;->getActionDetail()Ljava/util/HashMap;

    .line 118
    .line 119
    .line 120
    move-result-object v11

    .line 121
    sget-object p0, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 122
    .line 123
    sget-object v6, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 124
    .line 125
    sget-object v7, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->SELECT:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 126
    .line 127
    const/4 v9, 0x0

    .line 128
    const/4 v10, 0x0

    .line 129
    invoke-static/range {v5 .. v11}, Lcom/apple/android/music/metrics/b;->t(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)V

    .line 130
    .line 131
    .line 132
    invoke-static {p1, v2, v0}, LM9/p;->o(Landroid/view/View;ILandroid/os/Bundle;)V

    .line 133
    .line 134
    .line 135
    return-void
.end method
