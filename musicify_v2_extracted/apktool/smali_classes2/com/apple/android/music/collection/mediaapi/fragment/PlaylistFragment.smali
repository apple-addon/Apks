.class public final Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;
.super Lcom/apple/android/music/common/BaseActivityFragment;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0008\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u00a8\u0006\u000c\u00b2\u0006\u000e\u0010\u0006\u001a\u0004\u0018\u00010\u00058\nX\u008a\u0084\u0002\u00b2\u0006\u000e\u0010\u0006\u001a\u0004\u0018\u00010\u00058\nX\u008a\u0084\u0002\u00b2\u0006\u0012\u0010\t\u001a\u0008\u0012\u0004\u0012\u00020\u00080\u00078\nX\u008a\u0084\u0002\u00b2\u0006\u000c\u0010\u000b\u001a\u00020\n8\nX\u008a\u0084\u0002"
    }
    d2 = {
        "Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;",
        "Lcom/apple/android/music/common/BaseActivityFragment;",
        "Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$b;",
        "<init>",
        "()V",
        "Lcom/apple/android/music/mediaapi/models/Playlist;",
        "playlist",
        "",
        "LBa/C$d;",
        "accumulator",
        "Lcom/apple/android/music/common/ActivityViewModel;",
        "activityVm",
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
.field public static final g0:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$a;


# instance fields
.field public H:Z

.field public L:Landroid/animation/ObjectAnimator;

.field public M:Z

.field public Q:LNj/J0;

.field public T:LNj/J0;

.field public U:LHh/i;

.field public final V:Landroid/os/Handler;

.field public final W:Lai/t;

.field public final X:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$m;

.field public final Y:Lcom/apple/android/music/collection/mediaapi/fragment/b;

.field public final Z:Lcom/apple/android/music/collection/mediaapi/fragment/c;

.field public a:Ljava/lang/String;

.field public final a0:Lcom/apple/android/music/collection/mediaapi/fragment/d;

.field public b:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final b0:Lcom/apple/android/music/collection/mediaapi/fragment/e;

.field public c:Landroid/view/View;

.field public final c0:LX8/u;

.field public d:Lq8/tb;

.field public final d0:Lai/t;

.field public e:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

.field public final e0:Lcom/apple/android/music/collection/mediaapi/fragment/E1;

.field public f:Lcom/apple/android/music/library/FastScroller;

.field public final f0:Lcom/apple/android/music/collection/mediaapi/fragment/L1;

.field public g:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

.field public h:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$e;

.field public final j:Lai/t;

.field public k:Z

.field public final l:Landroidx/lifecycle/d0;

.field public x:Lb8/c;

.field public y:Z


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$a;

    .line 2
    .line 3
    const-string v1, "paddingTop"

    .line 4
    .line 5
    sget-object v2, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 6
    .line 7
    invoke-direct {v0, v2, v1}, Landroid/util/Property;-><init>(Ljava/lang/Class;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->g0:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$a;

    .line 11
    .line 12
    return-void
.end method

.method public constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/common/BaseActivityFragment;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LO4/C;

    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    invoke-direct {v0, p0, v1}, LO4/C;-><init>(Ljava/lang/Object;I)V

    .line 8
    .line 9
    .line 10
    invoke-static {v0}, Lai/l;->b(Loi/a;)Lai/t;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->j:Lai/t;

    .line 15
    .line 16
    new-instance v0, LK/k1;

    .line 17
    .line 18
    const/4 v1, 0x2

    .line 19
    invoke-direct {v0, p0, v1}, LK/k1;-><init>(Ljava/lang/Object;I)V

    .line 20
    .line 21
    .line 22
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$n;

    .line 23
    .line 24
    invoke-direct {v1, p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$n;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;)V

    .line 25
    .line 26
    .line 27
    sget-object v2, Lai/m;->NONE:Lai/m;

    .line 28
    .line 29
    new-instance v3, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$o;

    .line 30
    .line 31
    invoke-direct {v3, v1}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$o;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$n;)V

    .line 32
    .line 33
    .line 34
    invoke-static {v2, v3}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    sget-object v2, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 39
    .line 40
    const-class v3, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 41
    .line 42
    invoke-virtual {v2, v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    new-instance v3, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$p;

    .line 47
    .line 48
    invoke-direct {v3, v1}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$p;-><init>(Lai/k;)V

    .line 49
    .line 50
    .line 51
    new-instance v4, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$q;

    .line 52
    .line 53
    invoke-direct {v4, v1}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$q;-><init>(Lai/k;)V

    .line 54
    .line 55
    .line 56
    invoke-static {p0, v2, v3, v4, v0}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->l:Landroidx/lifecycle/d0;

    .line 61
    .line 62
    new-instance v0, Landroid/os/Handler;

    .line 63
    .line 64
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 69
    .line 70
    .line 71
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->V:Landroid/os/Handler;

    .line 72
    .line 73
    new-instance v0, LSa/d;

    .line 74
    .line 75
    const/4 v1, 0x2

    .line 76
    invoke-direct {v0, v1}, LSa/d;-><init>(I)V

    .line 77
    .line 78
    .line 79
    invoke-static {v0}, Lai/l;->b(Loi/a;)Lai/t;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->W:Lai/t;

    .line 84
    .line 85
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$m;

    .line 86
    .line 87
    invoke-direct {v0, p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$m;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;)V

    .line 88
    .line 89
    .line 90
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->X:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$m;

    .line 91
    .line 92
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/fragment/b;

    .line 93
    .line 94
    const/4 v1, 0x1

    .line 95
    invoke-direct {v0, p0, v1}, Lcom/apple/android/music/collection/mediaapi/fragment/b;-><init>(Ljava/lang/Object;I)V

    .line 96
    .line 97
    .line 98
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->Y:Lcom/apple/android/music/collection/mediaapi/fragment/b;

    .line 99
    .line 100
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/fragment/c;

    .line 101
    .line 102
    invoke-direct {v0, p0, v1}, Lcom/apple/android/music/collection/mediaapi/fragment/c;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;I)V

    .line 103
    .line 104
    .line 105
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->Z:Lcom/apple/android/music/collection/mediaapi/fragment/c;

    .line 106
    .line 107
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/fragment/d;

    .line 108
    .line 109
    invoke-direct {v0, p0, v1}, Lcom/apple/android/music/collection/mediaapi/fragment/d;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;I)V

    .line 110
    .line 111
    .line 112
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->a0:Lcom/apple/android/music/collection/mediaapi/fragment/d;

    .line 113
    .line 114
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/fragment/e;

    .line 115
    .line 116
    invoke-direct {v0, p0, v1}, Lcom/apple/android/music/collection/mediaapi/fragment/e;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;I)V

    .line 117
    .line 118
    .line 119
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->b0:Lcom/apple/android/music/collection/mediaapi/fragment/e;

    .line 120
    .line 121
    new-instance v0, LX8/u;

    .line 122
    .line 123
    const/4 v1, 0x3

    .line 124
    invoke-direct {v0, p0, v1}, LX8/u;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;I)V

    .line 125
    .line 126
    .line 127
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->c0:LX8/u;

    .line 128
    .line 129
    new-instance v0, LCk/v0;

    .line 130
    .line 131
    const/4 v1, 0x7

    .line 132
    invoke-direct {v0, v1}, LCk/v0;-><init>(I)V

    .line 133
    .line 134
    .line 135
    invoke-static {v0}, Lai/l;->b(Loi/a;)Lai/t;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->d0:Lai/t;

    .line 140
    .line 141
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/fragment/E1;

    .line 142
    .line 143
    const/4 v1, 0x0

    .line 144
    invoke-direct {v0, p0, v1}, Lcom/apple/android/music/collection/mediaapi/fragment/E1;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;I)V

    .line 145
    .line 146
    .line 147
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->e0:Lcom/apple/android/music/collection/mediaapi/fragment/E1;

    .line 148
    .line 149
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/fragment/L1;

    .line 150
    .line 151
    invoke-direct {v0, p0}, Lcom/apple/android/music/collection/mediaapi/fragment/L1;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;)V

    .line 152
    .line 153
    .line 154
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->f0:Lcom/apple/android/music/collection/mediaapi/fragment/L1;

    .line 155
    .line 156
    return-void
.end method

.method public static N1(Lcom/google/android/material/appbar/AppBarLayout;Z)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getVisibility()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_3

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    instance-of v0, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$f;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    check-cast p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$f;

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move-object p0, v1

    .line 20
    :goto_0
    if-eqz p0, :cond_1

    .line 21
    .line 22
    iget-object p0, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout$f;->a:Landroidx/coordinatorlayout/widget/CoordinatorLayout$c;

    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_1
    move-object p0, v1

    .line 26
    :goto_1
    instance-of v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/ScrollConfigurableAppBarLayoutBehavior;

    .line 27
    .line 28
    if-eqz v0, :cond_2

    .line 29
    .line 30
    move-object v1, p0

    .line 31
    check-cast v1, Lcom/apple/android/music/collection/mediaapi/fragment/ScrollConfigurableAppBarLayoutBehavior;

    .line 32
    .line 33
    :cond_2
    if-eqz v1, :cond_3

    .line 34
    .line 35
    iput-boolean p1, v1, Lcom/apple/android/music/collection/mediaapi/fragment/ScrollConfigurableAppBarLayoutBehavior;->L:Z

    .line 36
    .line 37
    :cond_3
    return-void
.end method

.method public static r1(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)V
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const-string v2, "response"

    .line 6
    .line 7
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getFromCache()Ljava/lang/Boolean;

    .line 15
    .line 16
    .line 17
    if-eqz v2, :cond_0

    .line 18
    .line 19
    array-length v3, v2

    .line 20
    :cond_0
    if-eqz v2, :cond_5d

    .line 21
    .line 22
    array-length v4, v2

    .line 23
    if-nez v4, :cond_1

    .line 24
    .line 25
    goto/16 :goto_28

    .line 26
    .line 27
    :cond_1
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 28
    .line 29
    .line 30
    move-result-object v4

    .line 31
    const/4 v5, 0x0

    .line 32
    aget-object v2, v2, v5

    .line 33
    .line 34
    const-string v6, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Playlist"

    .line 35
    .line 36
    invoke-static {v2, v6}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    check-cast v2, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 40
    .line 41
    invoke-virtual {v4, v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->setData(Lcom/apple/android/music/mediaapi/models/Playlist;)V

    .line 42
    .line 43
    .line 44
    iget-object v2, v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->g:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 45
    .line 46
    const/4 v4, 0x0

    .line 47
    const-string v6, "playlistPageController"

    .line 48
    .line 49
    if-eqz v2, :cond_5c

    .line 50
    .line 51
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->getPlaylist()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    if-eqz v2, :cond_3

    .line 56
    .line 57
    iget-object v2, v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->g:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 58
    .line 59
    if-eqz v2, :cond_2

    .line 60
    .line 61
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->getPlaylist()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 66
    .line 67
    .line 68
    move-result-object v7

    .line 69
    invoke-virtual {v7}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 70
    .line 71
    .line 72
    move-result-object v7

    .line 73
    invoke-static {v2, v7}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result v2

    .line 77
    if-nez v2, :cond_3

    .line 78
    .line 79
    const/4 v2, 0x1

    .line 80
    goto :goto_0

    .line 81
    :cond_2
    invoke-static {v6}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    throw v4

    .line 85
    :cond_3
    move v2, v5

    .line 86
    :goto_0
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 87
    .line 88
    .line 89
    move-result-object v7

    .line 90
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 91
    .line 92
    .line 93
    move-result-object v8

    .line 94
    invoke-virtual {v8}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 95
    .line 96
    .line 97
    move-result-object v8

    .line 98
    const-string v9, "tracks"

    .line 99
    .line 100
    if-eqz v8, :cond_4

    .line 101
    .line 102
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 103
    .line 104
    .line 105
    move-result-object v8

    .line 106
    if-eqz v8, :cond_4

    .line 107
    .line 108
    invoke-interface {v8, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object v8

    .line 112
    check-cast v8, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 113
    .line 114
    if-eqz v8, :cond_4

    .line 115
    .line 116
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getIdsToIndex()Ljava/util/Map;

    .line 117
    .line 118
    .line 119
    move-result-object v8

    .line 120
    goto :goto_1

    .line 121
    :cond_4
    move-object v8, v4

    .line 122
    :goto_1
    invoke-virtual {v7, v8}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->setIdsToIndex(Ljava/util/Map;)V

    .line 123
    .line 124
    .line 125
    iget-object v7, v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->g:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 126
    .line 127
    if-eqz v7, :cond_5b

    .line 128
    .line 129
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 130
    .line 131
    .line 132
    move-result-object v8

    .line 133
    invoke-virtual {v8}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 134
    .line 135
    .line 136
    move-result-object v8

    .line 137
    invoke-virtual {v7, v8}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->setPlaylist(Lcom/apple/android/music/mediaapi/models/Playlist;)V

    .line 138
    .line 139
    .line 140
    iget-object v7, v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->g:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 141
    .line 142
    if-eqz v7, :cond_5a

    .line 143
    .line 144
    invoke-virtual {v7, v1}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->setPageData(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)V

    .line 145
    .line 146
    .line 147
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 148
    .line 149
    .line 150
    move-result-object v7

    .line 151
    if-eqz v7, :cond_6

    .line 152
    .line 153
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 154
    .line 155
    .line 156
    move-result-object v8

    .line 157
    invoke-virtual {v8}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 158
    .line 159
    .line 160
    move-result-object v8

    .line 161
    if-eqz v8, :cond_5

    .line 162
    .line 163
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 164
    .line 165
    .line 166
    move-result-object v8

    .line 167
    if-eqz v8, :cond_5

    .line 168
    .line 169
    invoke-virtual {v8}, Ljava/lang/Long;->longValue()J

    .line 170
    .line 171
    .line 172
    move-result-wide v10

    .line 173
    goto :goto_2

    .line 174
    :cond_5
    const-wide/16 v10, 0x0

    .line 175
    .line 176
    :goto_2
    const-string v8, "medialibrary_pid"

    .line 177
    .line 178
    invoke-virtual {v7, v8, v10, v11}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 179
    .line 180
    .line 181
    :cond_6
    iget-object v7, v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->g:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 182
    .line 183
    if-eqz v7, :cond_59

    .line 184
    .line 185
    invoke-virtual {v7}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->getPlaylist()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 186
    .line 187
    .line 188
    move-result-object v7

    .line 189
    if-eqz v7, :cond_7

    .line 190
    .line 191
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 192
    .line 193
    .line 194
    move-result-object v7

    .line 195
    goto :goto_3

    .line 196
    :cond_7
    move-object v7, v4

    .line 197
    :goto_3
    instance-of v8, v7, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 198
    .line 199
    if-eqz v8, :cond_8

    .line 200
    .line 201
    check-cast v7, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 202
    .line 203
    goto :goto_4

    .line 204
    :cond_8
    move-object v7, v4

    .line 205
    :goto_4
    if-eqz v7, :cond_9

    .line 206
    .line 207
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->getCloudVersionHash()Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    move-result-object v7

    .line 211
    goto :goto_5

    .line 212
    :cond_9
    move-object v7, v4

    .line 213
    :goto_5
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 214
    .line 215
    .line 216
    move-result-object v8

    .line 217
    if-eqz v8, :cond_b

    .line 218
    .line 219
    if-nez v7, :cond_a

    .line 220
    .line 221
    const-string v7, ""

    .line 222
    .line 223
    :cond_a
    const-string v10, "cloudVersionHash"

    .line 224
    .line 225
    invoke-virtual {v8, v10, v7}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 226
    .line 227
    .line 228
    :cond_b
    iget-object v7, v0, Lcom/apple/android/music/common/BaseActivityFragment;->metricsPageRenderEvent:Lcom/apple/android/music/figarometrics/events/PageRenderEvent;

    .line 229
    .line 230
    if-eqz v7, :cond_d

    .line 231
    .line 232
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getFromCache()Ljava/lang/Boolean;

    .line 233
    .line 234
    .line 235
    move-result-object v1

    .line 236
    if-eqz v1, :cond_c

    .line 237
    .line 238
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 239
    .line 240
    .line 241
    move-result v1

    .line 242
    goto :goto_6

    .line 243
    :cond_c
    move v1, v5

    .line 244
    :goto_6
    invoke-virtual {v7, v1}, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->setPrimaryDataResponseCached(Z)V

    .line 245
    .line 246
    .line 247
    :cond_d
    iget-object v1, v0, Lcom/apple/android/music/common/BaseActivityFragment;->metricsPageRenderEvent:Lcom/apple/android/music/figarometrics/events/PageRenderEvent;

    .line 248
    .line 249
    if-eqz v1, :cond_e

    .line 250
    .line 251
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 252
    .line 253
    .line 254
    move-result-wide v7

    .line 255
    invoke-virtual {v1, v7, v8}, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->setPrimaryDataParseEndTime(J)V

    .line 256
    .line 257
    .line 258
    :cond_e
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 259
    .line 260
    .line 261
    move-result-object v1

    .line 262
    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 263
    .line 264
    .line 265
    move-result-object v1

    .line 266
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 267
    .line 268
    .line 269
    move-result-object v7

    .line 270
    invoke-virtual {v7, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->isDownloadingCollection(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 271
    .line 272
    .line 273
    iget-boolean v7, v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->k:Z

    .line 274
    .line 275
    if-eqz v7, :cond_f

    .line 276
    .line 277
    iget-boolean v7, v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->y:Z

    .line 278
    .line 279
    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 280
    .line 281
    .line 282
    move-result-object v7

    .line 283
    goto :goto_7

    .line 284
    :cond_f
    move-object v7, v4

    .line 285
    :goto_7
    iget-boolean v8, v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->k:Z

    .line 286
    .line 287
    if-eqz v8, :cond_10

    .line 288
    .line 289
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->z1()Lm7/f;

    .line 290
    .line 291
    .line 292
    move-result-object v8

    .line 293
    goto :goto_8

    .line 294
    :cond_10
    move-object v8, v4

    .line 295
    :goto_8
    if-eqz v1, :cond_13

    .line 296
    .line 297
    iget-object v10, v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->g:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 298
    .line 299
    if-eqz v10, :cond_12

    .line 300
    .line 301
    invoke-virtual {v10}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->getPlaylistPresenter()Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 302
    .line 303
    .line 304
    move-result-object v10

    .line 305
    invoke-virtual {v10, v1}, Lcom/apple/android/music/collection/mediaapi/controller/b;->o(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 306
    .line 307
    .line 308
    move-result v10

    .line 309
    iput-boolean v10, v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->y:Z

    .line 310
    .line 311
    iget-object v10, v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->g:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 312
    .line 313
    if-eqz v10, :cond_11

    .line 314
    .line 315
    invoke-virtual {v10}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->getPlaylistPresenter()Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 316
    .line 317
    .line 318
    move-result-object v10

    .line 319
    iget-boolean v11, v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->y:Z

    .line 320
    .line 321
    invoke-virtual {v10, v1, v11}, Lcom/apple/android/music/collection/mediaapi/controller/b;->a(Lcom/apple/android/music/mediaapi/models/MediaEntity;Z)Lm7/f;

    .line 322
    .line 323
    .line 324
    move-result-object v10

    .line 325
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 326
    .line 327
    .line 328
    move-result-object v11

    .line 329
    invoke-virtual {v11, v10}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->updateColorScheme(Lm7/f;)V

    .line 330
    .line 331
    .line 332
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->z1()Lm7/f;

    .line 333
    .line 334
    .line 335
    move-result-object v10

    .line 336
    iget-boolean v11, v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->k:Z

    .line 337
    .line 338
    invoke-virtual {v0, v10, v11}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->v1(Lm7/f;Z)V

    .line 339
    .line 340
    .line 341
    goto :goto_9

    .line 342
    :cond_11
    invoke-static {v6}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 343
    .line 344
    .line 345
    throw v4

    .line 346
    :cond_12
    invoke-static {v6}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 347
    .line 348
    .line 349
    throw v4

    .line 350
    :cond_13
    :goto_9
    iget-boolean v10, v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->y:Z

    .line 351
    .line 352
    invoke-static {v10}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 353
    .line 354
    .line 355
    move-result-object v10

    .line 356
    invoke-static {v7, v10}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 357
    .line 358
    .line 359
    move-result v7

    .line 360
    if-eqz v8, :cond_14

    .line 361
    .line 362
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->z1()Lm7/f;

    .line 363
    .line 364
    .line 365
    move-result-object v10

    .line 366
    iget v11, v8, Lm7/c;->a:I

    .line 367
    .line 368
    iget v10, v10, Lm7/c;->a:I

    .line 369
    .line 370
    if-ne v11, v10, :cond_14

    .line 371
    .line 372
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->z1()Lm7/f;

    .line 373
    .line 374
    .line 375
    move-result-object v10

    .line 376
    iget-boolean v8, v8, Lm7/c;->c:Z

    .line 377
    .line 378
    iget-boolean v10, v10, Lm7/c;->c:Z

    .line 379
    .line 380
    if-ne v8, v10, :cond_14

    .line 381
    .line 382
    move v8, v5

    .line 383
    goto :goto_a

    .line 384
    :cond_14
    const/4 v8, 0x1

    .line 385
    :goto_a
    const-string v10, "recyclerView"

    .line 386
    .line 387
    const-string v11, "getViewLifecycleOwner(...)"

    .line 388
    .line 389
    if-nez v7, :cond_37

    .line 390
    .line 391
    iget-boolean v12, v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->y:Z

    .line 392
    .line 393
    iget-object v13, v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->d:Lq8/tb;

    .line 394
    .line 395
    const-string v14, "mBinding"

    .line 396
    .line 397
    if-eqz v13, :cond_36

    .line 398
    .line 399
    invoke-virtual {v13, v12}, Lq8/tb;->o0(Z)V

    .line 400
    .line 401
    .line 402
    const/16 v13, 0x18

    .line 403
    .line 404
    const/high16 v15, 0x3f800000    # 1.0f

    .line 405
    .line 406
    if-eqz v12, :cond_1e

    .line 407
    .line 408
    iget-object v12, v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->e:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 409
    .line 410
    if-eqz v12, :cond_1d

    .line 411
    .line 412
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 413
    .line 414
    .line 415
    move-result-object v3

    .line 416
    invoke-static {v3, v11}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 417
    .line 418
    .line 419
    invoke-virtual {v0}, Lcom/apple/android/music/common/BaseActivityFragment;->getFloatingElementsViewModel()Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 420
    .line 421
    .line 422
    move-result-object v16

    .line 423
    invoke-virtual/range {v16 .. v16}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->getContainerBottomGradientOverlayColor()Landroidx/lifecycle/H;

    .line 424
    .line 425
    .line 426
    move-result-object v4

    .line 427
    invoke-static {v12, v3, v4, v5, v13}, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a;->c(Landroidx/recyclerview/widget/RecyclerView;Landroidx/lifecycle/C;Landroidx/lifecycle/H;ZI)V

    .line 428
    .line 429
    .line 430
    iget-object v3, v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->d:Lq8/tb;

    .line 431
    .line 432
    if-eqz v3, :cond_1c

    .line 433
    .line 434
    iget-object v3, v3, Lq8/tb;->b0:Lcom/google/android/material/appbar/AppBarLayout;

    .line 435
    .line 436
    const/16 v4, 0x8

    .line 437
    .line 438
    invoke-virtual {v3, v4}, Lcom/google/android/material/appbar/AppBarLayout;->setVisibility(I)V

    .line 439
    .line 440
    .line 441
    iget-object v3, v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->d:Lq8/tb;

    .line 442
    .line 443
    if-eqz v3, :cond_1b

    .line 444
    .line 445
    iget-object v3, v3, Lq8/tb;->b0:Lcom/google/android/material/appbar/AppBarLayout;

    .line 446
    .line 447
    invoke-virtual {v3, v15}, Landroid/view/View;->setAlpha(F)V

    .line 448
    .line 449
    .line 450
    iget-object v3, v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->e:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 451
    .line 452
    if-eqz v3, :cond_1a

    .line 453
    .line 454
    invoke-virtual {v3}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 455
    .line 456
    .line 457
    move-result-object v3

    .line 458
    instance-of v4, v3, Landroidx/coordinatorlayout/widget/CoordinatorLayout$f;

    .line 459
    .line 460
    if-eqz v4, :cond_15

    .line 461
    .line 462
    check-cast v3, Landroidx/coordinatorlayout/widget/CoordinatorLayout$f;

    .line 463
    .line 464
    goto :goto_b

    .line 465
    :cond_15
    const/4 v3, 0x0

    .line 466
    :goto_b
    if-eqz v3, :cond_16

    .line 467
    .line 468
    const/4 v4, 0x0

    .line 469
    invoke-virtual {v3, v4}, Landroidx/coordinatorlayout/widget/CoordinatorLayout$f;->b(Landroidx/coordinatorlayout/widget/CoordinatorLayout$c;)V

    .line 470
    .line 471
    .line 472
    :cond_16
    iget-object v3, v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->d:Lq8/tb;

    .line 473
    .line 474
    if-eqz v3, :cond_19

    .line 475
    .line 476
    invoke-virtual {v3, v5}, Lq8/tb;->p0(I)V

    .line 477
    .line 478
    .line 479
    iget-object v3, v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->d:Lq8/tb;

    .line 480
    .line 481
    if-eqz v3, :cond_18

    .line 482
    .line 483
    iget-object v3, v3, Lq8/tb;->i0:Lq8/R1;

    .line 484
    .line 485
    iget-object v3, v3, Lq8/R1;->X:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 486
    .line 487
    const-string v4, "collectionSearchViewContent"

    .line 488
    .line 489
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 490
    .line 491
    .line 492
    invoke-virtual {v3}, Landroid/view/View;->isLaidOut()Z

    .line 493
    .line 494
    .line 495
    move-result v4

    .line 496
    if-eqz v4, :cond_17

    .line 497
    .line 498
    invoke-virtual {v3}, Landroid/view/View;->isLayoutRequested()Z

    .line 499
    .line 500
    .line 501
    move-result v4

    .line 502
    if-nez v4, :cond_17

    .line 503
    .line 504
    invoke-virtual {v3}, Landroid/view/View;->getHeight()I

    .line 505
    .line 506
    .line 507
    invoke-virtual {v3}, Landroid/view/View;->getHeight()I

    .line 508
    .line 509
    .line 510
    move-result v4

    .line 511
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 512
    .line 513
    .line 514
    move-result-object v4

    .line 515
    const v12, 0x7f0a0884

    .line 516
    .line 517
    .line 518
    invoke-virtual {v3, v12, v4}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 519
    .line 520
    .line 521
    goto :goto_c

    .line 522
    :cond_17
    new-instance v4, Lcom/apple/android/music/collection/mediaapi/fragment/W1;

    .line 523
    .line 524
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 525
    .line 526
    .line 527
    invoke-virtual {v3, v4}, Landroid/view/View;->addOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 528
    .line 529
    .line 530
    :goto_c
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->z1()Lm7/f;

    .line 531
    .line 532
    .line 533
    move-result-object v3

    .line 534
    invoke-virtual {v0, v3}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->w1(Lm7/f;)V

    .line 535
    .line 536
    .line 537
    goto/16 :goto_1b

    .line 538
    .line 539
    :cond_18
    invoke-static {v14}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 540
    .line 541
    .line 542
    const/16 v17, 0x0

    .line 543
    .line 544
    throw v17

    .line 545
    :cond_19
    const/16 v17, 0x0

    .line 546
    .line 547
    invoke-static {v14}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 548
    .line 549
    .line 550
    throw v17

    .line 551
    :cond_1a
    const/16 v17, 0x0

    .line 552
    .line 553
    invoke-static {v10}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 554
    .line 555
    .line 556
    throw v17

    .line 557
    :cond_1b
    const/16 v17, 0x0

    .line 558
    .line 559
    invoke-static {v14}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 560
    .line 561
    .line 562
    throw v17

    .line 563
    :cond_1c
    const/16 v17, 0x0

    .line 564
    .line 565
    invoke-static {v14}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 566
    .line 567
    .line 568
    throw v17

    .line 569
    :cond_1d
    move-object/from16 v17, v4

    .line 570
    .line 571
    invoke-static {v10}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 572
    .line 573
    .line 574
    throw v17

    .line 575
    :cond_1e
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->isAddMusicMode()Z

    .line 576
    .line 577
    .line 578
    move-result v3

    .line 579
    if-nez v3, :cond_32

    .line 580
    .line 581
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 582
    .line 583
    .line 584
    move-result-object v3

    .line 585
    if-eqz v3, :cond_30

    .line 586
    .line 587
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 588
    .line 589
    .line 590
    move-result-object v3

    .line 591
    instance-of v4, v3, Lcom/apple/android/music/common/activity/TopNavigationActivity;

    .line 592
    .line 593
    if-eqz v4, :cond_1f

    .line 594
    .line 595
    check-cast v3, Lcom/apple/android/music/common/activity/TopNavigationActivity;

    .line 596
    .line 597
    goto :goto_d

    .line 598
    :cond_1f
    const/4 v3, 0x0

    .line 599
    :goto_d
    if-eqz v3, :cond_2b

    .line 600
    .line 601
    const v4, 0x7f0a00a4

    .line 602
    .line 603
    .line 604
    invoke-virtual {v3, v4}, Lk/d;->findViewById(I)Landroid/view/View;

    .line 605
    .line 606
    .line 607
    move-result-object v12

    .line 608
    if-eqz v12, :cond_25

    .line 609
    .line 610
    invoke-virtual {v12}, Landroid/view/View;->getVisibility()I

    .line 611
    .line 612
    .line 613
    move-result v12

    .line 614
    if-nez v12, :cond_25

    .line 615
    .line 616
    invoke-virtual {v3, v4}, Lk/d;->findViewById(I)Landroid/view/View;

    .line 617
    .line 618
    .line 619
    move-result-object v3

    .line 620
    if-eqz v3, :cond_24

    .line 621
    .line 622
    invoke-virtual {v3}, Landroid/view/View;->getHeight()I

    .line 623
    .line 624
    .line 625
    move-result v4

    .line 626
    invoke-virtual {v3}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 627
    .line 628
    .line 629
    move-result-object v12

    .line 630
    instance-of v15, v12, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 631
    .line 632
    if-eqz v15, :cond_20

    .line 633
    .line 634
    check-cast v12, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 635
    .line 636
    goto :goto_e

    .line 637
    :cond_20
    const/4 v12, 0x0

    .line 638
    :goto_e
    if-eqz v12, :cond_21

    .line 639
    .line 640
    iget v12, v12, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 641
    .line 642
    goto :goto_f

    .line 643
    :cond_21
    move v12, v5

    .line 644
    :goto_f
    add-int/2addr v4, v12

    .line 645
    invoke-virtual {v3}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 646
    .line 647
    .line 648
    move-result-object v3

    .line 649
    instance-of v12, v3, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 650
    .line 651
    if-eqz v12, :cond_22

    .line 652
    .line 653
    check-cast v3, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 654
    .line 655
    goto :goto_10

    .line 656
    :cond_22
    const/4 v3, 0x0

    .line 657
    :goto_10
    if-eqz v3, :cond_23

    .line 658
    .line 659
    iget v3, v3, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 660
    .line 661
    goto :goto_11

    .line 662
    :cond_23
    move v3, v5

    .line 663
    :goto_11
    add-int/2addr v4, v3

    .line 664
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 665
    .line 666
    .line 667
    move-result-object v3

    .line 668
    goto :goto_16

    .line 669
    :cond_24
    const/4 v3, 0x0

    .line 670
    goto :goto_16

    .line 671
    :cond_25
    const v4, 0x7f0a00a0

    .line 672
    .line 673
    .line 674
    invoke-virtual {v3, v4}, Lk/d;->findViewById(I)Landroid/view/View;

    .line 675
    .line 676
    .line 677
    move-result-object v12

    .line 678
    if-eqz v12, :cond_2a

    .line 679
    .line 680
    invoke-virtual {v12}, Landroid/view/View;->getVisibility()I

    .line 681
    .line 682
    .line 683
    move-result v12

    .line 684
    if-nez v12, :cond_2a

    .line 685
    .line 686
    invoke-virtual {v3, v4}, Lk/d;->findViewById(I)Landroid/view/View;

    .line 687
    .line 688
    .line 689
    move-result-object v3

    .line 690
    if-eqz v3, :cond_24

    .line 691
    .line 692
    invoke-virtual {v3}, Landroid/view/View;->getHeight()I

    .line 693
    .line 694
    .line 695
    move-result v4

    .line 696
    invoke-virtual {v3}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 697
    .line 698
    .line 699
    move-result-object v12

    .line 700
    instance-of v15, v12, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 701
    .line 702
    if-eqz v15, :cond_26

    .line 703
    .line 704
    check-cast v12, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 705
    .line 706
    goto :goto_12

    .line 707
    :cond_26
    const/4 v12, 0x0

    .line 708
    :goto_12
    if-eqz v12, :cond_27

    .line 709
    .line 710
    iget v12, v12, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 711
    .line 712
    goto :goto_13

    .line 713
    :cond_27
    move v12, v5

    .line 714
    :goto_13
    add-int/2addr v4, v12

    .line 715
    invoke-virtual {v3}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 716
    .line 717
    .line 718
    move-result-object v3

    .line 719
    instance-of v12, v3, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 720
    .line 721
    if-eqz v12, :cond_28

    .line 722
    .line 723
    check-cast v3, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 724
    .line 725
    goto :goto_14

    .line 726
    :cond_28
    const/4 v3, 0x0

    .line 727
    :goto_14
    if-eqz v3, :cond_29

    .line 728
    .line 729
    iget v3, v3, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 730
    .line 731
    goto :goto_15

    .line 732
    :cond_29
    move v3, v5

    .line 733
    :goto_15
    add-int/2addr v4, v3

    .line 734
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 735
    .line 736
    .line 737
    move-result-object v3

    .line 738
    goto :goto_16

    .line 739
    :cond_2a
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 740
    .line 741
    .line 742
    move-result-object v3

    .line 743
    :goto_16
    if-eqz v3, :cond_2b

    .line 744
    .line 745
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 746
    .line 747
    .line 748
    move-result v3

    .line 749
    goto :goto_17

    .line 750
    :cond_2b
    move v3, v5

    .line 751
    :goto_17
    invoke-virtual {v0}, Lcom/apple/android/music/common/BaseActivityFragment;->getMainViewModel()Lcom/apple/android/music/common/MainActivityViewModel;

    .line 752
    .line 753
    .line 754
    move-result-object v4

    .line 755
    invoke-virtual {v4}, Lcom/apple/android/music/common/SystemBarsAwareViewModel;->getLiveStatusBarHeight()Landroidx/lifecycle/MutableLiveData;

    .line 756
    .line 757
    .line 758
    move-result-object v4

    .line 759
    invoke-virtual {v4}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 760
    .line 761
    .line 762
    move-result-object v4

    .line 763
    check-cast v4, Ljava/lang/Integer;

    .line 764
    .line 765
    if-eqz v4, :cond_2e

    .line 766
    .line 767
    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    .line 768
    .line 769
    .line 770
    move-result v4

    .line 771
    iget-object v12, v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->d:Lq8/tb;

    .line 772
    .line 773
    if-eqz v12, :cond_2d

    .line 774
    .line 775
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 776
    .line 777
    .line 778
    move-result-object v15

    .line 779
    invoke-static {v15}, Lcom/apple/android/music/utils/f1;->d(Landroid/content/Context;)I

    .line 780
    .line 781
    .line 782
    move-result v15

    .line 783
    add-int/2addr v15, v4

    .line 784
    add-int/2addr v15, v3

    .line 785
    invoke-virtual {v12, v15}, Lq8/tb;->p0(I)V

    .line 786
    .line 787
    .line 788
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 789
    .line 790
    .line 791
    move-result-object v3

    .line 792
    invoke-static {v3}, Lcom/apple/android/music/utils/f1;->d(Landroid/content/Context;)I

    .line 793
    .line 794
    .line 795
    iget-object v3, v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->d:Lq8/tb;

    .line 796
    .line 797
    if-eqz v3, :cond_2c

    .line 798
    .line 799
    goto :goto_18

    .line 800
    :cond_2c
    invoke-static {v14}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 801
    .line 802
    .line 803
    const/16 v17, 0x0

    .line 804
    .line 805
    throw v17

    .line 806
    :cond_2d
    const/16 v17, 0x0

    .line 807
    .line 808
    invoke-static {v14}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 809
    .line 810
    .line 811
    throw v17

    .line 812
    :cond_2e
    invoke-virtual {v0}, Lcom/apple/android/music/common/BaseActivityFragment;->getMainViewModel()Lcom/apple/android/music/common/MainActivityViewModel;

    .line 813
    .line 814
    .line 815
    move-result-object v4

    .line 816
    invoke-virtual {v4}, Lcom/apple/android/music/common/SystemBarsAwareViewModel;->getLiveStatusBarHeight()Landroidx/lifecycle/MutableLiveData;

    .line 817
    .line 818
    .line 819
    move-result-object v4

    .line 820
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 821
    .line 822
    .line 823
    move-result-object v12

    .line 824
    new-instance v15, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$setUberHeaderStyle$3$1;

    .line 825
    .line 826
    invoke-direct {v15, v0, v3}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$setUberHeaderStyle$3$1;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;I)V

    .line 827
    .line 828
    .line 829
    invoke-virtual {v4, v12, v15}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 830
    .line 831
    .line 832
    :goto_18
    iget-object v3, v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->e:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 833
    .line 834
    if-eqz v3, :cond_2f

    .line 835
    .line 836
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 837
    .line 838
    .line 839
    move-result-object v4

    .line 840
    invoke-static {v4, v11}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 841
    .line 842
    .line 843
    invoke-virtual {v0}, Lcom/apple/android/music/common/BaseActivityFragment;->getFloatingElementsViewModel()Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 844
    .line 845
    .line 846
    move-result-object v12

    .line 847
    invoke-virtual {v12}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->getContainerBottomGradientOverlayColor()Landroidx/lifecycle/H;

    .line 848
    .line 849
    .line 850
    move-result-object v12

    .line 851
    invoke-static {v3, v4, v12, v5, v13}, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a;->c(Landroidx/recyclerview/widget/RecyclerView;Landroidx/lifecycle/C;Landroidx/lifecycle/H;ZI)V

    .line 852
    .line 853
    .line 854
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->z1()Lm7/f;

    .line 855
    .line 856
    .line 857
    move-result-object v3

    .line 858
    invoke-virtual {v0, v3}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->w1(Lm7/f;)V

    .line 859
    .line 860
    .line 861
    goto :goto_19

    .line 862
    :cond_2f
    invoke-static {v10}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 863
    .line 864
    .line 865
    const/16 v17, 0x0

    .line 866
    .line 867
    throw v17

    .line 868
    :cond_30
    :goto_19
    iget-object v3, v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->d:Lq8/tb;

    .line 869
    .line 870
    if-eqz v3, :cond_35

    .line 871
    .line 872
    iget-object v3, v3, Lq8/tb;->b0:Lcom/google/android/material/appbar/AppBarLayout;

    .line 873
    .line 874
    invoke-virtual {v3, v5}, Lcom/google/android/material/appbar/AppBarLayout;->setVisibility(I)V

    .line 875
    .line 876
    .line 877
    iget-object v3, v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->d:Lq8/tb;

    .line 878
    .line 879
    if-eqz v3, :cond_34

    .line 880
    .line 881
    iget-object v3, v3, Lq8/tb;->b0:Lcom/google/android/material/appbar/AppBarLayout;

    .line 882
    .line 883
    const/high16 v4, 0x3f800000    # 1.0f

    .line 884
    .line 885
    invoke-virtual {v3, v4}, Landroid/view/View;->setAlpha(F)V

    .line 886
    .line 887
    .line 888
    iget-object v3, v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->e:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 889
    .line 890
    if-eqz v3, :cond_33

    .line 891
    .line 892
    invoke-virtual {v3}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 893
    .line 894
    .line 895
    move-result-object v3

    .line 896
    instance-of v4, v3, Landroidx/coordinatorlayout/widget/CoordinatorLayout$f;

    .line 897
    .line 898
    if-eqz v4, :cond_31

    .line 899
    .line 900
    check-cast v3, Landroidx/coordinatorlayout/widget/CoordinatorLayout$f;

    .line 901
    .line 902
    goto :goto_1a

    .line 903
    :cond_31
    const/4 v3, 0x0

    .line 904
    :goto_1a
    if-eqz v3, :cond_32

    .line 905
    .line 906
    new-instance v4, Lcom/google/android/material/appbar/AppBarLayout$ScrollingViewBehavior;

    .line 907
    .line 908
    invoke-direct {v4}, Lcom/google/android/material/appbar/AppBarLayout$ScrollingViewBehavior;-><init>()V

    .line 909
    .line 910
    .line 911
    invoke-virtual {v3, v4}, Landroidx/coordinatorlayout/widget/CoordinatorLayout$f;->b(Landroidx/coordinatorlayout/widget/CoordinatorLayout$c;)V

    .line 912
    .line 913
    .line 914
    :cond_32
    :goto_1b
    const/16 v17, 0x0

    .line 915
    .line 916
    goto :goto_1c

    .line 917
    :cond_33
    invoke-static {v10}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 918
    .line 919
    .line 920
    const/16 v17, 0x0

    .line 921
    .line 922
    throw v17

    .line 923
    :cond_34
    const/16 v17, 0x0

    .line 924
    .line 925
    invoke-static {v14}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 926
    .line 927
    .line 928
    throw v17

    .line 929
    :cond_35
    const/16 v17, 0x0

    .line 930
    .line 931
    invoke-static {v14}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 932
    .line 933
    .line 934
    throw v17

    .line 935
    :cond_36
    move-object/from16 v17, v4

    .line 936
    .line 937
    invoke-static {v14}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 938
    .line 939
    .line 940
    throw v17

    .line 941
    :cond_37
    :goto_1c
    iget-boolean v3, v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->k:Z

    .line 942
    .line 943
    if-nez v3, :cond_4e

    .line 944
    .line 945
    if-eqz v1, :cond_38

    .line 946
    .line 947
    sget-object v2, LW9/b;->a:Lcom/apple/android/music/playback/player/fastplayback/FastPlaybackCache;

    .line 948
    .line 949
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 950
    .line 951
    .line 952
    move-result-object v2

    .line 953
    invoke-static {v2, v11}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 954
    .line 955
    .line 956
    invoke-static {v2}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 957
    .line 958
    .line 959
    move-result-object v2

    .line 960
    invoke-static {v2, v1}, LW9/b;->b(LNj/G;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 961
    .line 962
    .line 963
    :cond_38
    if-eqz v1, :cond_39

    .line 964
    .line 965
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 966
    .line 967
    .line 968
    move-result-object v2

    .line 969
    goto :goto_1d

    .line 970
    :cond_39
    const/4 v2, 0x0

    .line 971
    :goto_1d
    iput-object v2, v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->a:Ljava/lang/String;

    .line 972
    .line 973
    iget-object v2, v0, Lcom/apple/android/music/common/BaseActivityFragment;->metricsPageRenderEvent:Lcom/apple/android/music/figarometrics/events/PageRenderEvent;

    .line 974
    .line 975
    if-eqz v2, :cond_3b

    .line 976
    .line 977
    if-eqz v1, :cond_3a

    .line 978
    .line 979
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 980
    .line 981
    .line 982
    move-result-object v3

    .line 983
    goto :goto_1e

    .line 984
    :cond_3a
    const/4 v3, 0x0

    .line 985
    :goto_1e
    invoke-virtual {v2, v3}, Lcom/apple/android/music/figarometrics/events/Event;->updatePageId(Ljava/lang/String;)V

    .line 986
    .line 987
    .line 988
    :cond_3b
    if-eqz v1, :cond_3c

    .line 989
    .line 990
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 991
    .line 992
    .line 993
    move-result-object v2

    .line 994
    if-eqz v2, :cond_3c

    .line 995
    .line 996
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getName()Ljava/lang/String;

    .line 997
    .line 998
    .line 999
    move-result-object v2

    .line 1000
    goto :goto_1f

    .line 1001
    :cond_3c
    const/4 v2, 0x0

    .line 1002
    :goto_1f
    if-eqz v2, :cond_3d

    .line 1003
    .line 1004
    const-string v3, "content"

    .line 1005
    .line 1006
    invoke-static {v3, v2}, LJ3/B;->b(Ljava/lang/String;Ljava/lang/String;)Ljava/util/HashMap;

    .line 1007
    .line 1008
    .line 1009
    move-result-object v2

    .line 1010
    goto :goto_20

    .line 1011
    :cond_3d
    const/4 v2, 0x0

    .line 1012
    :goto_20
    iput-object v2, v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->b:Ljava/util/HashMap;

    .line 1013
    .line 1014
    iget-object v3, v0, Lcom/apple/android/music/common/BaseActivityFragment;->metricsPageRenderEvent:Lcom/apple/android/music/figarometrics/events/PageRenderEvent;

    .line 1015
    .line 1016
    if-eqz v3, :cond_3e

    .line 1017
    .line 1018
    invoke-virtual {v3, v2}, Lcom/apple/android/music/figarometrics/events/Event;->updatePageDetails(Ljava/util/HashMap;)V

    .line 1019
    .line 1020
    .line 1021
    :cond_3e
    iget-object v2, v0, Lcom/apple/android/music/common/BaseActivityFragment;->metricsPageRenderEvent:Lcom/apple/android/music/figarometrics/events/PageRenderEvent;

    .line 1022
    .line 1023
    if-eqz v2, :cond_40

    .line 1024
    .line 1025
    if-eqz v1, :cond_3f

    .line 1026
    .line 1027
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 1028
    .line 1029
    .line 1030
    move-result-object v3

    .line 1031
    goto :goto_21

    .line 1032
    :cond_3f
    const/4 v3, 0x0

    .line 1033
    :goto_21
    new-instance v4, Ljava/lang/StringBuilder;

    .line 1034
    .line 1035
    const-string v7, "Playlist_"

    .line 1036
    .line 1037
    invoke-direct {v4, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1038
    .line 1039
    .line 1040
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1041
    .line 1042
    .line 1043
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1044
    .line 1045
    .line 1046
    move-result-object v3

    .line 1047
    invoke-virtual {v2, v3}, Lcom/apple/android/music/figarometrics/events/Event;->updatePage(Ljava/lang/String;)V

    .line 1048
    .line 1049
    .line 1050
    :cond_40
    sget-object v2, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 1051
    .line 1052
    const/4 v4, 0x0

    .line 1053
    invoke-static {v0, v4}, Lcom/apple/android/music/metrics/c;->i(Ljava/lang/Object;Ljava/util/Map;)V

    .line 1054
    .line 1055
    .line 1056
    iget-object v2, v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->g:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 1057
    .line 1058
    if-eqz v2, :cond_4d

    .line 1059
    .line 1060
    invoke-virtual {v2}, Lcom/airbnb/epoxy/r;->requestModelBuild()V

    .line 1061
    .line 1062
    .line 1063
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->E1()Z

    .line 1064
    .line 1065
    .line 1066
    move-result v2

    .line 1067
    if-eqz v2, :cond_45

    .line 1068
    .line 1069
    iget-object v2, v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->f:Lcom/apple/android/music/library/FastScroller;

    .line 1070
    .line 1071
    const-string v3, "fastScroller"

    .line 1072
    .line 1073
    if-eqz v2, :cond_44

    .line 1074
    .line 1075
    invoke-virtual {v2}, Lcom/apple/android/music/library/FastScroller;->getScrollListener()Lcom/apple/android/music/library/FastScroller$d;

    .line 1076
    .line 1077
    .line 1078
    move-result-object v2

    .line 1079
    if-eqz v2, :cond_43

    .line 1080
    .line 1081
    iget-object v2, v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->e:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 1082
    .line 1083
    if-eqz v2, :cond_42

    .line 1084
    .line 1085
    iget-object v4, v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->f:Lcom/apple/android/music/library/FastScroller;

    .line 1086
    .line 1087
    if-eqz v4, :cond_41

    .line 1088
    .line 1089
    invoke-virtual {v4}, Lcom/apple/android/music/library/FastScroller;->getScrollListener()Lcom/apple/android/music/library/FastScroller$d;

    .line 1090
    .line 1091
    .line 1092
    move-result-object v3

    .line 1093
    invoke-static {v3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 1094
    .line 1095
    .line 1096
    invoke-virtual {v2, v3}, Landroidx/recyclerview/widget/RecyclerView;->j(Landroidx/recyclerview/widget/RecyclerView$s;)V

    .line 1097
    .line 1098
    .line 1099
    goto :goto_22

    .line 1100
    :cond_41
    invoke-static {v3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 1101
    .line 1102
    .line 1103
    const/16 v17, 0x0

    .line 1104
    .line 1105
    throw v17

    .line 1106
    :cond_42
    const/16 v17, 0x0

    .line 1107
    .line 1108
    invoke-static {v10}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 1109
    .line 1110
    .line 1111
    throw v17

    .line 1112
    :cond_43
    const/16 v17, 0x0

    .line 1113
    .line 1114
    goto :goto_22

    .line 1115
    :cond_44
    const/16 v17, 0x0

    .line 1116
    .line 1117
    invoke-static {v3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 1118
    .line 1119
    .line 1120
    throw v17

    .line 1121
    :cond_45
    :goto_22
    if-eqz v1, :cond_46

    .line 1122
    .line 1123
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 1124
    .line 1125
    .line 1126
    move-result-object v2

    .line 1127
    goto :goto_23

    .line 1128
    :cond_46
    const/4 v2, 0x0

    .line 1129
    :goto_23
    if-eqz v2, :cond_49

    .line 1130
    .line 1131
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 1132
    .line 1133
    .line 1134
    move-result-object v2

    .line 1135
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 1136
    .line 1137
    .line 1138
    move-result-object v2

    .line 1139
    if-eqz v2, :cond_49

    .line 1140
    .line 1141
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 1142
    .line 1143
    .line 1144
    move-result-object v2

    .line 1145
    if-eqz v2, :cond_47

    .line 1146
    .line 1147
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 1148
    .line 1149
    .line 1150
    move-result-object v2

    .line 1151
    instance-of v2, v2, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 1152
    .line 1153
    if-eqz v2, :cond_47

    .line 1154
    .line 1155
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 1156
    .line 1157
    .line 1158
    move-result-object v2

    .line 1159
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->observeUserPlaylistUpdate()V

    .line 1160
    .line 1161
    .line 1162
    :cond_47
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 1163
    .line 1164
    .line 1165
    move-result-object v1

    .line 1166
    if-eqz v1, :cond_48

    .line 1167
    .line 1168
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->isSubscribed()Z

    .line 1169
    .line 1170
    .line 1171
    move-result v1

    .line 1172
    const/4 v2, 0x1

    .line 1173
    if-ne v1, v2, :cond_48

    .line 1174
    .line 1175
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 1176
    .line 1177
    .line 1178
    move-result-object v1

    .line 1179
    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->updatePlaylistIfNeeded()V

    .line 1180
    .line 1181
    .line 1182
    :cond_48
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 1183
    .line 1184
    .line 1185
    move-result-object v1

    .line 1186
    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->needSuggestedSongsPicker()Z

    .line 1187
    .line 1188
    .line 1189
    move-result v1

    .line 1190
    if-eqz v1, :cond_4a

    .line 1191
    .line 1192
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 1193
    .line 1194
    .line 1195
    move-result-object v1

    .line 1196
    invoke-virtual {v1, v5, v5}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getUserPlaylistSuggestions(ZZ)Landroidx/lifecycle/MutableLiveData;

    .line 1197
    .line 1198
    .line 1199
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 1200
    .line 1201
    .line 1202
    move-result-object v1

    .line 1203
    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getSuggestedTracksResult()Landroidx/lifecycle/H;

    .line 1204
    .line 1205
    .line 1206
    move-result-object v1

    .line 1207
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 1208
    .line 1209
    .line 1210
    move-result-object v2

    .line 1211
    iget-object v3, v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->a0:Lcom/apple/android/music/collection/mediaapi/fragment/d;

    .line 1212
    .line 1213
    invoke-virtual {v1, v2, v3}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 1214
    .line 1215
    .line 1216
    goto :goto_24

    .line 1217
    :cond_49
    invoke-virtual {v0}, Lcom/apple/android/music/common/fragment/a;->initLoadContent()Z

    .line 1218
    .line 1219
    .line 1220
    :cond_4a
    :goto_24
    iget-object v1, v0, Lcom/apple/android/music/common/BaseActivityFragment;->metricsPageRenderEvent:Lcom/apple/android/music/figarometrics/events/PageRenderEvent;

    .line 1221
    .line 1222
    if-eqz v1, :cond_4b

    .line 1223
    .line 1224
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 1225
    .line 1226
    .line 1227
    move-result-wide v2

    .line 1228
    invoke-virtual {v1, v2, v3}, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->setPrimaryDataParseEndTime(J)V

    .line 1229
    .line 1230
    .line 1231
    :cond_4b
    const/4 v2, 0x1

    .line 1232
    iput-boolean v2, v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->k:Z

    .line 1233
    .line 1234
    invoke-virtual {v0}, Lcom/apple/android/music/common/fragment/a;->getLoader()Lcom/apple/android/music/common/views/Loader;

    .line 1235
    .line 1236
    .line 1237
    move-result-object v1

    .line 1238
    invoke-virtual {v1}, Lcom/apple/android/music/common/views/Loader;->isShown()Z

    .line 1239
    .line 1240
    .line 1241
    move-result v1

    .line 1242
    if-eqz v1, :cond_4c

    .line 1243
    .line 1244
    invoke-virtual {v0}, Lcom/apple/android/music/common/fragment/a;->getLoader()Lcom/apple/android/music/common/views/Loader;

    .line 1245
    .line 1246
    .line 1247
    move-result-object v1

    .line 1248
    invoke-virtual {v1}, Lcom/apple/android/music/common/views/Loader;->b()V

    .line 1249
    .line 1250
    .line 1251
    :cond_4c
    invoke-virtual {v0}, Lcom/apple/android/music/common/BaseActivityFragment;->invalidateOptionsMenu()V

    .line 1252
    .line 1253
    .line 1254
    goto :goto_26

    .line 1255
    :cond_4d
    invoke-static {v6}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 1256
    .line 1257
    .line 1258
    const/16 v17, 0x0

    .line 1259
    .line 1260
    throw v17

    .line 1261
    :cond_4e
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 1262
    .line 1263
    .line 1264
    move-result-object v1

    .line 1265
    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getForceCacheReload()Z

    .line 1266
    .line 1267
    .line 1268
    move-result v1

    .line 1269
    if-eqz v1, :cond_50

    .line 1270
    .line 1271
    iget-object v1, v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->g:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 1272
    .line 1273
    if-eqz v1, :cond_4f

    .line 1274
    .line 1275
    invoke-virtual {v1}, Lcom/airbnb/epoxy/r;->requestModelBuild()V

    .line 1276
    .line 1277
    .line 1278
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 1279
    .line 1280
    .line 1281
    move-result-object v1

    .line 1282
    invoke-virtual {v1, v5}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->setForceCacheReload(Z)V

    .line 1283
    .line 1284
    .line 1285
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 1286
    .line 1287
    .line 1288
    move-result-object v1

    .line 1289
    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->invalidateOptionsMenu()V

    .line 1290
    .line 1291
    .line 1292
    goto :goto_26

    .line 1293
    :cond_4f
    invoke-static {v6}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 1294
    .line 1295
    .line 1296
    const/16 v17, 0x0

    .line 1297
    .line 1298
    throw v17

    .line 1299
    :cond_50
    if-nez v2, :cond_53

    .line 1300
    .line 1301
    if-nez v7, :cond_51

    .line 1302
    .line 1303
    goto :goto_25

    .line 1304
    :cond_51
    if-eqz v8, :cond_54

    .line 1305
    .line 1306
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->z1()Lm7/f;

    .line 1307
    .line 1308
    .line 1309
    iget-object v1, v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->g:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 1310
    .line 1311
    if-eqz v1, :cond_52

    .line 1312
    .line 1313
    invoke-virtual {v1}, Lcom/airbnb/epoxy/paging/PagedListEpoxyController;->requestForcedModelBuild()V

    .line 1314
    .line 1315
    .line 1316
    goto :goto_26

    .line 1317
    :cond_52
    invoke-static {v6}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 1318
    .line 1319
    .line 1320
    const/16 v17, 0x0

    .line 1321
    .line 1322
    throw v17

    .line 1323
    :cond_53
    :goto_25
    iget-object v1, v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->g:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 1324
    .line 1325
    if-eqz v1, :cond_58

    .line 1326
    .line 1327
    invoke-virtual {v1}, Lcom/airbnb/epoxy/r;->requestModelBuild()V

    .line 1328
    .line 1329
    .line 1330
    :cond_54
    :goto_26
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 1331
    .line 1332
    .line 1333
    move-result-object v1

    .line 1334
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 1335
    .line 1336
    .line 1337
    move-result-object v2

    .line 1338
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 1339
    .line 1340
    .line 1341
    move-result-object v2

    .line 1342
    if-eqz v2, :cond_55

    .line 1343
    .line 1344
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 1345
    .line 1346
    .line 1347
    move-result-object v2

    .line 1348
    if-eqz v2, :cond_55

    .line 1349
    .line 1350
    invoke-interface {v2, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1351
    .line 1352
    .line 1353
    move-result-object v2

    .line 1354
    check-cast v2, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 1355
    .line 1356
    if-eqz v2, :cond_55

    .line 1357
    .line 1358
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getIdsToIndex()Ljava/util/Map;

    .line 1359
    .line 1360
    .line 1361
    move-result-object v4

    .line 1362
    goto :goto_27

    .line 1363
    :cond_55
    const/4 v4, 0x0

    .line 1364
    :goto_27
    invoke-virtual {v1, v4}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->setIdsToIndex(Ljava/util/Map;)V

    .line 1365
    .line 1366
    .line 1367
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 1368
    .line 1369
    .line 1370
    move-result-object v1

    .line 1371
    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 1372
    .line 1373
    .line 1374
    move-result-object v1

    .line 1375
    if-eqz v1, :cond_56

    .line 1376
    .line 1377
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getViews()Ljava/util/Map;

    .line 1378
    .line 1379
    .line 1380
    move-result-object v1

    .line 1381
    if-eqz v1, :cond_56

    .line 1382
    .line 1383
    const-string v2, "collaborators"

    .line 1384
    .line 1385
    invoke-interface {v1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1386
    .line 1387
    .line 1388
    move-result-object v1

    .line 1389
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 1390
    .line 1391
    if-eqz v1, :cond_56

    .line 1392
    .line 1393
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 1394
    .line 1395
    .line 1396
    move-result-object v1

    .line 1397
    if-eqz v1, :cond_56

    .line 1398
    .line 1399
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getHasPendingCollaborators()Ljava/lang/Boolean;

    .line 1400
    .line 1401
    .line 1402
    move-result-object v1

    .line 1403
    if-eqz v1, :cond_56

    .line 1404
    .line 1405
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1406
    .line 1407
    .line 1408
    move-result v5

    .line 1409
    :cond_56
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 1410
    .line 1411
    .line 1412
    move-result-object v1

    .line 1413
    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getHasPendingInvitees()Z

    .line 1414
    .line 1415
    .line 1416
    move-result v1

    .line 1417
    if-eq v1, v5, :cond_57

    .line 1418
    .line 1419
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 1420
    .line 1421
    .line 1422
    move-result-object v1

    .line 1423
    invoke-virtual {v1, v5}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->setHasPendingInvitees(Z)V

    .line 1424
    .line 1425
    .line 1426
    invoke-virtual {v0}, Lcom/apple/android/music/common/BaseActivityFragment;->invalidateOptionsMenu()V

    .line 1427
    .line 1428
    .line 1429
    :cond_57
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 1430
    .line 1431
    .line 1432
    move-result-object v0

    .line 1433
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->onPageDataSourceInitiated()V

    .line 1434
    .line 1435
    .line 1436
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1437
    .line 1438
    return-void

    .line 1439
    :cond_58
    invoke-static {v6}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 1440
    .line 1441
    .line 1442
    const/16 v17, 0x0

    .line 1443
    .line 1444
    throw v17

    .line 1445
    :cond_59
    move-object/from16 v17, v4

    .line 1446
    .line 1447
    invoke-static {v6}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 1448
    .line 1449
    .line 1450
    throw v17

    .line 1451
    :cond_5a
    move-object/from16 v17, v4

    .line 1452
    .line 1453
    invoke-static {v6}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 1454
    .line 1455
    .line 1456
    throw v17

    .line 1457
    :cond_5b
    move-object/from16 v17, v4

    .line 1458
    .line 1459
    invoke-static {v6}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 1460
    .line 1461
    .line 1462
    throw v17

    .line 1463
    :cond_5c
    move-object/from16 v17, v4

    .line 1464
    .line 1465
    invoke-static {v6}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 1466
    .line 1467
    .line 1468
    throw v17

    .line 1469
    :cond_5d
    :goto_28
    invoke-virtual {v0}, Lcom/apple/android/music/common/fragment/a;->getLoader()Lcom/apple/android/music/common/views/Loader;

    .line 1470
    .line 1471
    .line 1472
    move-result-object v2

    .line 1473
    invoke-virtual {v2}, Lcom/apple/android/music/common/views/Loader;->isShown()Z

    .line 1474
    .line 1475
    .line 1476
    move-result v2

    .line 1477
    if-eqz v2, :cond_5e

    .line 1478
    .line 1479
    invoke-virtual {v0}, Lcom/apple/android/music/common/fragment/a;->getLoader()Lcom/apple/android/music/common/views/Loader;

    .line 1480
    .line 1481
    .line 1482
    move-result-object v2

    .line 1483
    invoke-virtual {v2}, Lcom/apple/android/music/common/views/Loader;->b()V

    .line 1484
    .line 1485
    .line 1486
    :cond_5e
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 1487
    .line 1488
    .line 1489
    move-result-object v2

    .line 1490
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getUrl()Ljava/lang/String;

    .line 1491
    .line 1492
    .line 1493
    move-result-object v2

    .line 1494
    invoke-static {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/UtilsKt;->b(Ljava/lang/String;)Z

    .line 1495
    .line 1496
    .line 1497
    move-result v2

    .line 1498
    if-eqz v2, :cond_5f

    .line 1499
    .line 1500
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 1501
    .line 1502
    .line 1503
    move-result-object v2

    .line 1504
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getSources()Ljava/util/Set;

    .line 1505
    .line 1506
    .line 1507
    move-result-object v1

    .line 1508
    invoke-virtual {v2, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->isPersonalMixError(Ljava/util/Set;)Z

    .line 1509
    .line 1510
    .line 1511
    move-result v1

    .line 1512
    if-eqz v1, :cond_5f

    .line 1513
    .line 1514
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 1515
    .line 1516
    .line 1517
    move-result-object v0

    .line 1518
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getErrorLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 1519
    .line 1520
    .line 1521
    move-result-object v0

    .line 1522
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/viewmodel/i;

    .line 1523
    .line 1524
    sget-object v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/h;->EMPTY_PERSONALMIX:Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

    .line 1525
    .line 1526
    invoke-direct {v1, v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/i;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/h;)V

    .line 1527
    .line 1528
    .line 1529
    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 1530
    .line 1531
    .line 1532
    new-instance v0, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 1533
    .line 1534
    invoke-direct {v0}, Lcom/apple/android/music/mediaapi/models/Playlist;-><init>()V

    .line 1535
    .line 1536
    .line 1537
    return-void

    .line 1538
    :cond_5f
    iget-boolean v1, v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->k:Z

    .line 1539
    .line 1540
    if-nez v1, :cond_60

    .line 1541
    .line 1542
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 1543
    .line 1544
    .line 1545
    move-result-object v1

    .line 1546
    const/4 v2, 0x1

    .line 1547
    invoke-virtual {v1, v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->setForceCacheReload(Z)V

    .line 1548
    .line 1549
    .line 1550
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 1551
    .line 1552
    .line 1553
    move-result-object v0

    .line 1554
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getErrorLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 1555
    .line 1556
    .line 1557
    move-result-object v0

    .line 1558
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/viewmodel/i;

    .line 1559
    .line 1560
    sget-object v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/h;->GENERIC_ERROR_WITH_RETRY:Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

    .line 1561
    .line 1562
    invoke-direct {v1, v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/i;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/h;)V

    .line 1563
    .line 1564
    .line 1565
    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 1566
    .line 1567
    .line 1568
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1569
    .line 1570
    return-void

    .line 1571
    :cond_60
    invoke-static {}, LC3/k;->e()V

    .line 1572
    .line 1573
    .line 1574
    return-void
.end method

.method public static s1(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;Landroidx/paging/T;)Lkotlin/Unit;
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->metricsPageRenderEvent:Lcom/apple/android/music/figarometrics/events/PageRenderEvent;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 6
    .line 7
    .line 8
    move-result-wide v1

    .line 9
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->setPrimaryDataParseStartTime(J)V

    .line 10
    .line 11
    .line 12
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->getLoader()Lcom/apple/android/music/common/views/Loader;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, Lcom/apple/android/music/common/views/Loader;->isShown()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->getLoader()Lcom/apple/android/music/common/views/Loader;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v0}, Lcom/apple/android/music/common/views/Loader;->b()V

    .line 27
    .line 28
    .line 29
    :cond_1
    if-eqz p1, :cond_a

    .line 30
    .line 31
    instance-of v0, p1, Landroidx/paging/q;

    .line 32
    .line 33
    if-nez v0, :cond_a

    .line 34
    .line 35
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    const/4 v1, 0x0

    .line 40
    if-eqz v0, :cond_2

    .line 41
    .line 42
    invoke-virtual {v0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    if-eqz v0, :cond_2

    .line 47
    .line 48
    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    goto :goto_0

    .line 53
    :cond_2
    move-object v0, v1

    .line 54
    :goto_0
    const/16 v2, 0x8

    .line 55
    .line 56
    if-eqz v0, :cond_4

    .line 57
    .line 58
    sget-object v3, Lx2/E;->a:Ljava/util/WeakHashMap;

    .line 59
    .line 60
    invoke-static {v0}, Lx2/E$e;->a(Landroid/view/View;)Lx2/V;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    if-nez v0, :cond_3

    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_3
    iget-object v0, v0, Lx2/V;->a:Lx2/V$k;

    .line 68
    .line 69
    invoke-virtual {v0, v2}, Lx2/V$k;->q(I)Z

    .line 70
    .line 71
    .line 72
    :cond_4
    :goto_1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->g:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 73
    .line 74
    const-string v3, "playlistPageController"

    .line 75
    .line 76
    if-eqz v0, :cond_9

    .line 77
    .line 78
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 79
    .line 80
    .line 81
    move-result-object v4

    .line 82
    if-eqz v4, :cond_5

    .line 83
    .line 84
    invoke-virtual {v4}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 85
    .line 86
    .line 87
    move-result-object v4

    .line 88
    if-eqz v4, :cond_5

    .line 89
    .line 90
    invoke-virtual {v4}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 91
    .line 92
    .line 93
    move-result-object v4

    .line 94
    goto :goto_2

    .line 95
    :cond_5
    move-object v4, v1

    .line 96
    :goto_2
    if-eqz v4, :cond_7

    .line 97
    .line 98
    sget-object v5, Lx2/E;->a:Ljava/util/WeakHashMap;

    .line 99
    .line 100
    invoke-static {v4}, Lx2/E$e;->a(Landroid/view/View;)Lx2/V;

    .line 101
    .line 102
    .line 103
    move-result-object v4

    .line 104
    if-nez v4, :cond_6

    .line 105
    .line 106
    goto :goto_3

    .line 107
    :cond_6
    iget-object v4, v4, Lx2/V;->a:Lx2/V$k;

    .line 108
    .line 109
    invoke-virtual {v4, v2}, Lx2/V$k;->g(I)Ln2/b;

    .line 110
    .line 111
    .line 112
    move-result-object v2

    .line 113
    iget v2, v2, Ln2/b;->d:I

    .line 114
    .line 115
    goto :goto_4

    .line 116
    :cond_7
    :goto_3
    const/4 v2, 0x0

    .line 117
    :goto_4
    invoke-virtual {v0, v2}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->setSoftKeyboardVisibleHeight(I)V

    .line 118
    .line 119
    .line 120
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->g:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 121
    .line 122
    if-eqz p0, :cond_8

    .line 123
    .line 124
    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/paging/PagedListEpoxyController;->submitList(Landroidx/paging/T;)V

    .line 125
    .line 126
    .line 127
    goto :goto_5

    .line 128
    :cond_8
    invoke-static {v3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 129
    .line 130
    .line 131
    throw v1

    .line 132
    :cond_9
    invoke-static {v3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 133
    .line 134
    .line 135
    throw v1

    .line 136
    :cond_a
    :goto_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 137
    .line 138
    return-object p0
.end method

.method public static t1(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;)Lic/a;
    .locals 2

    .line 1
    new-instance v0, Lic/a;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    iget-object p0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->metricsPageRenderEvent:Lcom/apple/android/music/figarometrics/events/PageRenderEvent;

    .line 8
    .line 9
    invoke-direct {v0, v1, p0}, Lic/a;-><init>(Landroidx/fragment/app/t;Lcom/apple/android/music/figarometrics/events/PageRenderEvent;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method


# virtual methods
.method public final A1()Lq8/R1;
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x0

    .line 10
    if-eqz v0, :cond_4

    .line 11
    .line 12
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->g:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 13
    .line 14
    if-eqz v0, :cond_3

    .line 15
    .line 16
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->getPlaylistPresenter()Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, v2}, Lcom/apple/android/music/collection/mediaapi/controller/b;->o(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    const-string v2, "mBinding"

    .line 36
    .line 37
    if-eqz v0, :cond_1

    .line 38
    .line 39
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->d:Lq8/tb;

    .line 40
    .line 41
    if-eqz p0, :cond_0

    .line 42
    .line 43
    iget-object p0, p0, Lq8/tb;->i0:Lq8/R1;

    .line 44
    .line 45
    return-object p0

    .line 46
    :cond_0
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw v1

    .line 50
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->d:Lq8/tb;

    .line 51
    .line 52
    if-eqz p0, :cond_2

    .line 53
    .line 54
    iget-object p0, p0, Lq8/tb;->e0:Lq8/R1;

    .line 55
    .line 56
    return-object p0

    .line 57
    :cond_2
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    throw v1

    .line 61
    :cond_3
    const-string p0, "playlistPageController"

    .line 62
    .line 63
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    throw v1

    .line 67
    :cond_4
    return-object v1
.end method

.method public final B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->l:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 8
    .line 9
    return-object p0
.end method

.method public final C1()V
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->c:Landroid/view/View;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const/16 v0, 0x8

    .line 6
    .line 7
    invoke-virtual {p0, v0}, Landroid/view/View;->setVisibility(I)V

    .line 8
    .line 9
    .line 10
    sget-object p0, Lja/T0;->a:Lja/T0;

    .line 11
    .line 12
    monitor-enter p0

    .line 13
    :try_start_0
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 14
    .line 15
    sput-object v0, Lja/T0;->r:Ljava/lang/Boolean;

    .line 16
    .line 17
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    .line 19
    monitor-exit p0

    .line 20
    invoke-static {}, Lja/T0;->e()Lja/E0;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    sget-object v1, Lja/T0;->e:LO2/e$a;

    .line 25
    .line 26
    invoke-virtual {p0, v1, v0}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :catchall_0
    move-exception v0

    .line 31
    monitor-exit p0

    .line 32
    throw v0

    .line 33
    :cond_0
    const-string p0, "collaborationToolbarTooltipViewLayout"

    .line 34
    .line 35
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    const/4 p0, 0x0

    .line 39
    throw p0
.end method

.method public final D1(Lq8/R1;)V
    .locals 9

    .line 1
    const/4 v0, 0x1

    .line 2
    iget-object v1, p1, Lq8/R1;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 3
    .line 4
    const/16 v2, 0x8

    .line 5
    .line 6
    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 7
    .line 8
    .line 9
    iget-object v1, p1, Lq8/R1;->b0:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v1, v2}, Landroidx/appcompat/widget/SearchView;->setIconifiedByDefault(Z)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1, v2}, Landroidx/appcompat/widget/SearchView;->setIconified(Z)V

    .line 19
    .line 20
    .line 21
    iget-object v3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->g:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 22
    .line 23
    const-string v4, "playlistPageController"

    .line 24
    .line 25
    const/4 v5, 0x0

    .line 26
    if-eqz v3, :cond_8

    .line 27
    .line 28
    invoke-virtual {v3, v0}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->setInSearchMode(Z)V

    .line 29
    .line 30
    .line 31
    iget-object v3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->g:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 32
    .line 33
    if-eqz v3, :cond_7

    .line 34
    .line 35
    invoke-virtual {v3}, Lcom/airbnb/epoxy/r;->requestModelBuild()V

    .line 36
    .line 37
    .line 38
    new-array v3, v0, [Landroid/view/View;

    .line 39
    .line 40
    aput-object v1, v3, v2

    .line 41
    .line 42
    invoke-static {v3}, Lbi/o;->v([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    move v4, v2

    .line 47
    :goto_0
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 48
    .line 49
    .line 50
    move-result v6

    .line 51
    if-ge v4, v6, :cond_5

    .line 52
    .line 53
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v6

    .line 57
    check-cast v6, Landroid/view/View;

    .line 58
    .line 59
    invoke-virtual {v6}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 60
    .line 61
    .line 62
    move-result-object v7

    .line 63
    instance-of v8, v7, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 64
    .line 65
    if-eqz v8, :cond_0

    .line 66
    .line 67
    check-cast v7, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_0
    move-object v7, v5

    .line 71
    :goto_1
    if-eqz v7, :cond_1

    .line 72
    .line 73
    invoke-virtual {v7, v2, v2, v2, v2}, Landroid/view/ViewGroup$MarginLayoutParams;->setMargins(IIII)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v6, v7}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 77
    .line 78
    .line 79
    :cond_1
    invoke-virtual {v6, v2, v2, v2, v2}, Landroid/view/View;->setPadding(IIII)V

    .line 80
    .line 81
    .line 82
    instance-of v7, v6, Landroid/view/ViewGroup;

    .line 83
    .line 84
    if-eqz v7, :cond_4

    .line 85
    .line 86
    check-cast v6, Landroid/view/ViewGroup;

    .line 87
    .line 88
    move v7, v2

    .line 89
    :goto_2
    invoke-virtual {v6}, Landroid/view/ViewGroup;->getChildCount()I

    .line 90
    .line 91
    .line 92
    move-result v8

    .line 93
    if-ge v7, v8, :cond_2

    .line 94
    .line 95
    move v8, v0

    .line 96
    goto :goto_3

    .line 97
    :cond_2
    move v8, v2

    .line 98
    :goto_3
    if-eqz v8, :cond_4

    .line 99
    .line 100
    add-int/lit8 v8, v7, 0x1

    .line 101
    .line 102
    invoke-virtual {v6, v7}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 103
    .line 104
    .line 105
    move-result-object v7

    .line 106
    if-eqz v7, :cond_3

    .line 107
    .line 108
    invoke-virtual {v3, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    move v7, v8

    .line 112
    goto :goto_2

    .line 113
    :cond_3
    new-instance p0, Ljava/lang/IndexOutOfBoundsException;

    .line 114
    .line 115
    invoke-direct {p0}, Ljava/lang/IndexOutOfBoundsException;-><init>()V

    .line 116
    .line 117
    .line 118
    throw p0

    .line 119
    :cond_4
    add-int/2addr v4, v0

    .line 120
    goto :goto_0

    .line 121
    :cond_5
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->z1()Lm7/f;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    invoke-virtual {p0, v0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->w1(Lm7/f;)V

    .line 126
    .line 127
    .line 128
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/fragment/K1;

    .line 129
    .line 130
    invoke-direct {v0, p1, v2, p0}, Lcom/apple/android/music/collection/mediaapi/fragment/K1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 131
    .line 132
    .line 133
    invoke-virtual {v1, v0}, Landroidx/appcompat/widget/SearchView;->setOnQueryTextFocusChangeListener(Landroid/view/View$OnFocusChangeListener;)V

    .line 134
    .line 135
    .line 136
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->U:LHh/i;

    .line 137
    .line 138
    if-eqz p1, :cond_6

    .line 139
    .line 140
    invoke-virtual {p1}, LHh/i;->e()Z

    .line 141
    .line 142
    .line 143
    move-result p1

    .line 144
    if-nez p1, :cond_6

    .line 145
    .line 146
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->U:LHh/i;

    .line 147
    .line 148
    if-eqz p1, :cond_6

    .line 149
    .line 150
    invoke-static {p1}, LEh/b;->a(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 151
    .line 152
    .line 153
    :cond_6
    invoke-static {v1}, Lcom/apple/android/music/search/f;->a(Landroidx/appcompat/widget/SearchView;)LXh/b;

    .line 154
    .line 155
    .line 156
    move-result-object p1

    .line 157
    sget-object v0, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 158
    .line 159
    invoke-virtual {p1}, Lzh/i;->n()LKh/r;

    .line 160
    .line 161
    .line 162
    move-result-object p1

    .line 163
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 164
    .line 165
    .line 166
    move-result-object v1

    .line 167
    invoke-virtual {p1, v1}, Lzh/i;->i(Lzh/l;)LKh/p;

    .line 168
    .line 169
    .line 170
    move-result-object p1

    .line 171
    const-wide/16 v1, 0xfa

    .line 172
    .line 173
    invoke-virtual {p1, v1, v2, v0}, Lzh/i;->e(JLjava/util/concurrent/TimeUnit;)LKh/c;

    .line 174
    .line 175
    .line 176
    move-result-object p1

    .line 177
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$d;

    .line 178
    .line 179
    invoke-direct {v0, p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$d;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;)V

    .line 180
    .line 181
    .line 182
    invoke-virtual {p1, v0}, Lzh/i;->m(LDh/g;)Lzh/i;

    .line 183
    .line 184
    .line 185
    move-result-object p1

    .line 186
    new-instance v0, LCg/a;

    .line 187
    .line 188
    const/4 v1, 0x5

    .line 189
    invoke-direct {v0, v1}, LCg/a;-><init>(I)V

    .line 190
    .line 191
    .line 192
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 193
    .line 194
    .line 195
    new-instance v1, LKh/q;

    .line 196
    .line 197
    invoke-direct {v1, p1, v0}, LKh/q;-><init>(Lzh/i;LDh/g;)V

    .line 198
    .line 199
    .line 200
    sget-object p1, LFh/a;->d:LFh/a$e;

    .line 201
    .line 202
    sget-object v0, LFh/a;->e:LFh/a$j;

    .line 203
    .line 204
    invoke-virtual {v1, p1, v0}, Lzh/i;->j(LDh/e;LDh/e;)LHh/i;

    .line 205
    .line 206
    .line 207
    move-result-object p1

    .line 208
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->U:LHh/i;

    .line 209
    .line 210
    return-void

    .line 211
    :cond_7
    invoke-static {v4}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 212
    .line 213
    .line 214
    throw v5

    .line 215
    :cond_8
    invoke-static {v4}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 216
    .line 217
    .line 218
    throw v5
.end method

.method public final E1()Z
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x0

    .line 10
    const/4 v2, 0x0

    .line 11
    if-eqz v0, :cond_5

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    move-object v0, v2

    .line 29
    :goto_0
    if-eqz v0, :cond_5

    .line 30
    .line 31
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    const-string v3, "tracks"

    .line 40
    .line 41
    if-eqz v0, :cond_1

    .line 42
    .line 43
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    if-eqz v0, :cond_1

    .line 48
    .line 49
    invoke-interface {v0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_1
    move-object v0, v2

    .line 57
    :goto_1
    if-eqz v0, :cond_5

    .line 58
    .line 59
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    if-eqz v0, :cond_2

    .line 68
    .line 69
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    if-eqz v0, :cond_2

    .line 74
    .line 75
    invoke-interface {v0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 80
    .line 81
    if-eqz v0, :cond_2

    .line 82
    .line 83
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    goto :goto_2

    .line 88
    :cond_2
    move-object v0, v2

    .line 89
    :goto_2
    if-eqz v0, :cond_5

    .line 90
    .line 91
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    if-eqz v0, :cond_3

    .line 100
    .line 101
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    if-eqz v0, :cond_3

    .line 106
    .line 107
    invoke-interface {v0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 112
    .line 113
    if-eqz v0, :cond_3

    .line 114
    .line 115
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    if-eqz v0, :cond_3

    .line 120
    .line 121
    array-length v0, v0

    .line 122
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    goto :goto_3

    .line 127
    :cond_3
    move-object v0, v2

    .line 128
    :goto_3
    if-eqz v0, :cond_5

    .line 129
    .line 130
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 135
    .line 136
    .line 137
    move-result-object v0

    .line 138
    if-eqz v0, :cond_4

    .line 139
    .line 140
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    if-eqz v0, :cond_4

    .line 145
    .line 146
    invoke-interface {v0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 151
    .line 152
    if-eqz v0, :cond_4

    .line 153
    .line 154
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 155
    .line 156
    .line 157
    move-result-object v0

    .line 158
    if-eqz v0, :cond_4

    .line 159
    .line 160
    array-length v0, v0

    .line 161
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 162
    .line 163
    .line 164
    move-result-object v0

    .line 165
    goto :goto_4

    .line 166
    :cond_4
    move-object v0, v2

    .line 167
    :goto_4
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 168
    .line 169
    .line 170
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 171
    .line 172
    .line 173
    move-result v0

    .line 174
    goto :goto_7

    .line 175
    :cond_5
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 176
    .line 177
    .line 178
    move-result-object v0

    .line 179
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getIdsToIndex()Ljava/util/Map;

    .line 180
    .line 181
    .line 182
    move-result-object v0

    .line 183
    if-eqz v0, :cond_8

    .line 184
    .line 185
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 186
    .line 187
    .line 188
    move-result-object v0

    .line 189
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getIdsToIndex()Ljava/util/Map;

    .line 190
    .line 191
    .line 192
    move-result-object v0

    .line 193
    if-eqz v0, :cond_6

    .line 194
    .line 195
    invoke-interface {v0}, Ljava/util/Map;->size()I

    .line 196
    .line 197
    .line 198
    move-result v0

    .line 199
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 200
    .line 201
    .line 202
    move-result-object v0

    .line 203
    goto :goto_5

    .line 204
    :cond_6
    move-object v0, v2

    .line 205
    :goto_5
    if-eqz v0, :cond_8

    .line 206
    .line 207
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 208
    .line 209
    .line 210
    move-result-object v0

    .line 211
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getIdsToIndex()Ljava/util/Map;

    .line 212
    .line 213
    .line 214
    move-result-object v0

    .line 215
    if-eqz v0, :cond_7

    .line 216
    .line 217
    invoke-interface {v0}, Ljava/util/Map;->size()I

    .line 218
    .line 219
    .line 220
    move-result v0

    .line 221
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 222
    .line 223
    .line 224
    move-result-object v0

    .line 225
    goto :goto_6

    .line 226
    :cond_7
    move-object v0, v2

    .line 227
    :goto_6
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 228
    .line 229
    .line 230
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 231
    .line 232
    .line 233
    move-result v0

    .line 234
    goto :goto_7

    .line 235
    :cond_8
    move v0, v1

    .line 236
    :goto_7
    const/16 v3, 0x19

    .line 237
    .line 238
    if-le v0, v3, :cond_b

    .line 239
    .line 240
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->e:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 241
    .line 242
    if-eqz v0, :cond_a

    .line 243
    .line 244
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->f:Lcom/apple/android/music/library/FastScroller;

    .line 245
    .line 246
    if-eqz p0, :cond_9

    .line 247
    .line 248
    const/4 p0, 0x1

    .line 249
    return p0

    .line 250
    :cond_9
    const-string p0, "fastScroller"

    .line 251
    .line 252
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 253
    .line 254
    .line 255
    throw v2

    .line 256
    :cond_a
    const-string p0, "recyclerView"

    .line 257
    .line 258
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 259
    .line 260
    .line 261
    throw v2

    .line 262
    :cond_b
    return v1
.end method

.method public final F1()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->g:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 2
    .line 3
    if-eqz p0, :cond_1

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->isHeaderExpanded()Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    if-nez p0, :cond_1

    .line 12
    .line 13
    const/4 p0, 0x1

    .line 14
    return p0

    .line 15
    :cond_0
    const-string p0, "playlistPageController"

    .line 16
    .line 17
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    const/4 p0, 0x0

    .line 21
    throw p0

    .line 22
    :cond_1
    const/4 p0, 0x0

    .line 23
    return p0
.end method

.method public final G1(Z)V
    .locals 10

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v0, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->withArguments(Landroid/os/Bundle;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getPlaylistLoadLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->Y:Lcom/apple/android/music/collection/mediaapi/fragment/b;

    .line 25
    .line 26
    invoke-virtual {v0, v1, v2}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->getLoader()Lcom/apple/android/music/common/views/Loader;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0}, Lcom/apple/android/music/common/views/Loader;->isShown()Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-nez v0, :cond_0

    .line 38
    .line 39
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->getLoader()Lcom/apple/android/music/common/views/Loader;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    const/4 v1, 0x1

    .line 44
    invoke-virtual {v0, v1}, Lcom/apple/android/music/common/views/Loader;->e(Z)V

    .line 45
    .line 46
    .line 47
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getResult()Landroidx/lifecycle/MediatorLiveData;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    new-instance v2, LSb/K1;

    .line 60
    .line 61
    const/4 v3, 0x4

    .line 62
    invoke-direct {v2, p0, v3}, LSb/K1;-><init>(Ljava/lang/Object;I)V

    .line 63
    .line 64
    .line 65
    new-instance v3, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$sam$androidx_lifecycle_Observer$0;

    .line 66
    .line 67
    invoke-direct {v3, v2}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v0, v1, v3}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getErrorLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->Z:Lcom/apple/android/music/collection/mediaapi/fragment/c;

    .line 86
    .line 87
    invoke-virtual {v0, v1, v2}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getInvalidateOptionMenuLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 99
    .line 100
    .line 101
    move-result-object v1

    .line 102
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->c0:LX8/u;

    .line 103
    .line 104
    invoke-virtual {v0, v1, v2}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getSearchBottomLoadingAnimationLiveData()Landroidx/lifecycle/MediatorLiveData;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 116
    .line 117
    .line 118
    move-result-object v1

    .line 119
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->b0:Lcom/apple/android/music/collection/mediaapi/fragment/e;

    .line 120
    .line 121
    invoke-virtual {v0, v1, v2}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 122
    .line 123
    .line 124
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->d0:Lai/t;

    .line 125
    .line 126
    invoke-virtual {v0}, Lai/t;->getValue()Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    check-cast v0, Landroidx/lifecycle/H;

    .line 131
    .line 132
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 133
    .line 134
    .line 135
    move-result-object v1

    .line 136
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->e0:Lcom/apple/android/music/collection/mediaapi/fragment/E1;

    .line 137
    .line 138
    invoke-virtual {v0, v1, v2}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 139
    .line 140
    .line 141
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getSearchResultsMediatorLiveData()Landroidx/lifecycle/MediatorLiveData;

    .line 146
    .line 147
    .line 148
    move-result-object v0

    .line 149
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 150
    .line 151
    .line 152
    move-result-object v1

    .line 153
    new-instance v2, LS/Z;

    .line 154
    .line 155
    const/4 v3, 0x3

    .line 156
    invoke-direct {v2, v3}, LS/Z;-><init>(I)V

    .line 157
    .line 158
    .line 159
    new-instance v3, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$sam$androidx_lifecycle_Observer$0;

    .line 160
    .line 161
    invoke-direct {v3, v2}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 162
    .line 163
    .line 164
    invoke-virtual {v0, v1, v3}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 165
    .line 166
    .line 167
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 168
    .line 169
    .line 170
    move-result-object v0

    .line 171
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getCollabUpsellLiveData()Landroidx/lifecycle/H;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 176
    .line 177
    .line 178
    move-result-object v1

    .line 179
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->f0:Lcom/apple/android/music/collection/mediaapi/fragment/L1;

    .line 180
    .line 181
    invoke-virtual {v0, v1, v2}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 182
    .line 183
    .line 184
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 185
    .line 186
    .line 187
    move-result-object v3

    .line 188
    const/4 v6, 0x0

    .line 189
    const/4 v7, 0x0

    .line 190
    const/4 v4, 0x0

    .line 191
    const/16 v8, 0xd

    .line 192
    .line 193
    const/4 v9, 0x0

    .line 194
    move v5, p1

    .line 195
    invoke-static/range {v3 .. v9}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getPlaylistData$default(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;ZZZZILjava/lang/Object;)V

    .line 196
    .line 197
    .line 198
    return-void
.end method

.method public final H1(Lcom/apple/android/music/collection/mediaapi/viewmodel/f;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getUrl()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getUrl()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    if-eqz v0, :cond_2

    .line 48
    .line 49
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 50
    .line 51
    .line 52
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->T:LNj/J0;

    .line 53
    .line 54
    const/4 v1, 0x0

    .line 55
    if-eqz v0, :cond_3

    .line 56
    .line 57
    invoke-virtual {v0, v1}, LNj/x0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 58
    .line 59
    .line 60
    :cond_3
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    const-string v2, "getViewLifecycleOwner(...)"

    .line 65
    .line 66
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    invoke-static {v0}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    new-instance v2, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$k;

    .line 74
    .line 75
    invoke-direct {v2, p0, p1, v1}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$k;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;Lcom/apple/android/music/collection/mediaapi/viewmodel/f;Lkotlin/coroutines/Continuation;)V

    .line 76
    .line 77
    .line 78
    const/4 p1, 0x3

    .line 79
    invoke-static {v0, v1, v1, v2, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->T:LNj/J0;

    .line 84
    .line 85
    return-void
.end method

.method public final I1()V
    .locals 9

    .line 1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 10
    .line 11
    .line 12
    :cond_0
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 19
    .line 20
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/library/a;->r()Z

    .line 21
    .line 22
    .line 23
    :cond_1
    invoke-static {}, LA/b;->g()Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_9

    .line 28
    .line 29
    sget-object v0, LQb/a;->a:LQb/a;

    .line 30
    .line 31
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    .line 33
    .line 34
    invoke-static {}, LQb/a;->h()Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-nez v0, :cond_2

    .line 39
    .line 40
    goto/16 :goto_2

    .line 41
    .line 42
    :cond_2
    invoke-static {}, LQb/a;->h()Z

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    const/4 v1, 0x1

    .line 47
    if-eqz v0, :cond_4

    .line 48
    .line 49
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    if-eqz v0, :cond_3

    .line 54
    .line 55
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 56
    .line 57
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    if-ne v0, v1, :cond_3

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_3
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/viewmodel/i;

    .line 69
    .line 70
    sget-object v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/h;->TRACKACTION_ML_NOT_READY:Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

    .line 71
    .line 72
    invoke-direct {v1, v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/i;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/h;)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {v0, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->postError(Lcom/apple/android/music/collection/mediaapi/viewmodel/i;)V

    .line 76
    .line 77
    .line 78
    goto :goto_3

    .line 79
    :cond_4
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    const/4 v2, 0x0

    .line 88
    if-eqz v0, :cond_5

    .line 89
    .line 90
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    goto :goto_1

    .line 95
    :cond_5
    move-object v0, v2

    .line 96
    :goto_1
    if-eqz v0, :cond_8

    .line 97
    .line 98
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    if-eqz v0, :cond_8

    .line 107
    .line 108
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/Playlist;->isCollaborated()Z

    .line 109
    .line 110
    .line 111
    move-result v0

    .line 112
    if-ne v0, v1, :cond_8

    .line 113
    .line 114
    new-instance v5, Landroid/os/Bundle;

    .line 115
    .line 116
    invoke-direct {v5}, Landroid/os/Bundle;-><init>()V

    .line 117
    .line 118
    .line 119
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    if-eqz v0, :cond_7

    .line 128
    .line 129
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    if-eqz v0, :cond_6

    .line 138
    .line 139
    const/4 v1, 0x0

    .line 140
    invoke-virtual {v0, v2, v1}, Lcom/apple/android/music/mediaapi/models/Playlist;->toCollectionItemView(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;

    .line 141
    .line 142
    .line 143
    move-result-object v2

    .line 144
    :cond_6
    const-string v0, "collection_item_view"

    .line 145
    .line 146
    invoke-virtual {v5, v0, v2}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 147
    .line 148
    .line 149
    :cond_7
    invoke-static {p0}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 150
    .line 151
    .line 152
    move-result-object v3

    .line 153
    const v4, 0x7f0a074c

    .line 154
    .line 155
    .line 156
    const/16 v8, 0xc

    .line 157
    .line 158
    const/4 v6, 0x0

    .line 159
    const/4 v7, 0x0

    .line 160
    invoke-static/range {v3 .. v8}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 161
    .line 162
    .line 163
    goto :goto_3

    .line 164
    :cond_8
    sget-object v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/f;->INVITATION_UPSELL:Lcom/apple/android/music/collection/mediaapi/viewmodel/f;

    .line 165
    .line 166
    invoke-virtual {p0, v0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->H1(Lcom/apple/android/music/collection/mediaapi/viewmodel/f;)V

    .line 167
    .line 168
    .line 169
    goto :goto_3

    .line 170
    :cond_9
    :goto_2
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 171
    .line 172
    .line 173
    move-result-object v0

    .line 174
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/viewmodel/i;

    .line 175
    .line 176
    sget-object v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/h;->TRACKACTION_SHOW_UPSELL:Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

    .line 177
    .line 178
    invoke-direct {v1, v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/i;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/h;)V

    .line 179
    .line 180
    .line 181
    invoke-virtual {v0, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->postError(Lcom/apple/android/music/collection/mediaapi/viewmodel/i;)V

    .line 182
    .line 183
    .line 184
    :goto_3
    invoke-static {}, Lja/T0;->c()Z

    .line 185
    .line 186
    .line 187
    move-result v0

    .line 188
    if-nez v0, :cond_a

    .line 189
    .line 190
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->C1()V

    .line 191
    .line 192
    .line 193
    :cond_a
    return-void
.end method

.method public final J1()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->isFragmentFinishing()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->refreshData()V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public final K1(JZ)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const-string v1, "medialibrary_pid"

    .line 8
    .line 9
    invoke-virtual {v0, v1, p1, p2}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 10
    .line 11
    .line 12
    const-string v1, "adamId"

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const-string v1, "url"

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const-string v1, "cloudUId"

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v0, 0x0

    .line 29
    :goto_0
    invoke-virtual {p0, v0}, Landroidx/fragment/app/o;->setArguments(Landroid/os/Bundle;)V

    .line 30
    .line 31
    .line 32
    if-nez p3, :cond_3

    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 35
    .line 36
    .line 37
    move-result-object p3

    .line 38
    invoke-virtual {p3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 39
    .line 40
    .line 41
    move-result-object p3

    .line 42
    if-eqz p3, :cond_2

    .line 43
    .line 44
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 45
    .line 46
    .line 47
    move-result-object p3

    .line 48
    invoke-virtual {p3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 49
    .line 50
    .line 51
    move-result-object p3

    .line 52
    if-eqz p3, :cond_3

    .line 53
    .line 54
    invoke-virtual {p3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 55
    .line 56
    .line 57
    move-result-object p3

    .line 58
    if-nez p3, :cond_1

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_1
    invoke-virtual {p3}, Ljava/lang/Long;->longValue()J

    .line 62
    .line 63
    .line 64
    move-result-wide v0

    .line 65
    cmp-long p1, p1, v0

    .line 66
    .line 67
    if-nez p1, :cond_3

    .line 68
    .line 69
    :cond_2
    return-void

    .line 70
    :cond_3
    :goto_1
    const/4 p1, 0x1

    .line 71
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->G1(Z)V

    .line 72
    .line 73
    .line 74
    return-void
.end method

.method public final L1()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->isFragmentFinishing()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    const/4 v0, 0x0

    .line 12
    invoke-interface {p0, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->reloadData(Z)V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public final M1()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->x:Lb8/c;

    .line 2
    .line 3
    if-eqz v0, :cond_3

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getItemPreviewed()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-eqz v0, :cond_3

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getItemPreviewed()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    if-eqz v0, :cond_0

    .line 30
    .line 31
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setPreviewPlaying(Ljava/lang/Boolean;)V

    .line 34
    .line 35
    .line 36
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->x:Lb8/c;

    .line 37
    .line 38
    const/4 v1, 0x0

    .line 39
    if-eqz v0, :cond_2

    .line 40
    .line 41
    iget-object v2, v0, Lb8/c;->b:Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;

    .line 42
    .line 43
    invoke-virtual {v2}, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->stop()V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0}, Lb8/c;->c()V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-virtual {v0, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->setItemPreviewed(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->isAddMusicMode()Z

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    if-eqz v0, :cond_1

    .line 61
    .line 62
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getItemPreviewed()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    invoke-virtual {v0, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->updateItemInViewModel(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 75
    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->updateCollectionPageExtraSection()V

    .line 83
    .line 84
    .line 85
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->refreshData()V

    .line 90
    .line 91
    .line 92
    return-void

    .line 93
    :cond_2
    const-string p0, "previewPlayer"

    .line 94
    .line 95
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    throw v1

    .line 99
    :cond_3
    return-void
.end method

.method public final O1()Z
    .locals 5

    .line 1
    invoke-static {}, Lja/T0;->c()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {}, LA/b;->g()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x0

    .line 10
    const/4 v3, 0x1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    sget-object v1, LQb/a;->a:LQb/a;

    .line 14
    .line 15
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    invoke-static {}, LQb/a;->j()Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_0

    .line 23
    .line 24
    move v1, v3

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    move v1, v2

    .line 27
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 28
    .line 29
    .line 30
    move-result-object v4

    .line 31
    invoke-virtual {v4}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getExistCollaborationPlaylists()Z

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    if-nez v0, :cond_1

    .line 36
    .line 37
    if-eqz v1, :cond_1

    .line 38
    .line 39
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->isAddMusicMode()Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-nez v0, :cond_1

    .line 44
    .line 45
    if-nez v4, :cond_1

    .line 46
    .line 47
    move v2, v3

    .line 48
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->isAddMusicMode()Z

    .line 49
    .line 50
    .line 51
    return v2
.end method

.method public final adapterAllowsExternalRefresh()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final canLoadContent()Z
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_1

    .line 8
    :cond_0
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->g:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 9
    .line 10
    if-nez v1, :cond_1

    .line 11
    .line 12
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, Llb/a;->f()Lmb/a;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    check-cast v0, Lmb/b;

    .line 25
    .line 26
    invoke-virtual {v0, p0}, Lmb/b;->h(Landroid/content/Context;)Z

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    return p0

    .line 31
    :cond_1
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v1}, Llb/a;->f()Lmb/a;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    check-cast v1, Lmb/b;

    .line 40
    .line 41
    invoke-virtual {v1, v0}, Lmb/b;->h(Landroid/content/Context;)Z

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    if-nez v0, :cond_8

    .line 46
    .line 47
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->g:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 48
    .line 49
    const/4 v1, 0x0

    .line 50
    const-string v2, "playlistPageController"

    .line 51
    .line 52
    if-eqz v0, :cond_7

    .line 53
    .line 54
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->getPlaylist()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    if-eqz v0, :cond_2

    .line 59
    .line 60
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    if-nez v0, :cond_4

    .line 65
    .line 66
    :cond_2
    new-instance v0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 67
    .line 68
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->g:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 69
    .line 70
    if-eqz p0, :cond_6

    .line 71
    .line 72
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->getPlaylist()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    if-eqz p0, :cond_3

    .line 77
    .line 78
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    if-eqz p0, :cond_3

    .line 83
    .line 84
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    .line 85
    .line 86
    .line 87
    move-result-wide v1

    .line 88
    goto :goto_0

    .line 89
    :cond_3
    const-wide/16 v1, 0x0

    .line 90
    .line 91
    :goto_0
    invoke-direct {v0, v1, v2}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;-><init>(J)V

    .line 92
    .line 93
    .line 94
    :cond_4
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->isDownloaded()Z

    .line 95
    .line 96
    .line 97
    move-result p0

    .line 98
    if-eqz p0, :cond_5

    .line 99
    .line 100
    goto :goto_2

    .line 101
    :cond_5
    :goto_1
    const/4 p0, 0x0

    .line 102
    return p0

    .line 103
    :cond_6
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    throw v1

    .line 107
    :cond_7
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    throw v1

    .line 111
    :cond_8
    :goto_2
    const/4 p0, 0x1

    .line 112
    return p0
.end method

.method public final getCallback()Lcom/apple/android/music/common/I0$b;
    .locals 0

    .line 1
    return-object p0
.end method

.method public final getMetricPage()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->getMetricPageId()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const-string p0, "Playlist_"

    .line 8
    .line 9
    invoke-virtual {p0, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getMetricPage()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method public final getMetricPageDetails()Ljava/util/HashMap;
    .locals 1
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
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->b:Ljava/util/HashMap;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getMetricPageDetails()Ljava/util/HashMap;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    return-object v0
.end method

.method public final getMetricPageId()Ljava/lang/String;
    .locals 6

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    const-string v2, "intent_key_favorite_songs_playlist"

    .line 9
    .line 10
    invoke-virtual {v0, v2, v1}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move v0, v1

    .line 16
    :goto_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getView()Landroid/view/View;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    const/4 v3, 0x1

    .line 21
    if-eqz v2, :cond_1

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    if-eqz v2, :cond_1

    .line 32
    .line 33
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    if-eqz v2, :cond_1

    .line 42
    .line 43
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    if-eqz v2, :cond_1

    .line 48
    .line 49
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->isPublic()Z

    .line 50
    .line 51
    .line 52
    move-result v2

    .line 53
    if-ne v2, v3, :cond_1

    .line 54
    .line 55
    move v2, v3

    .line 56
    goto :goto_1

    .line 57
    :cond_1
    move v2, v1

    .line 58
    :goto_1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 59
    .line 60
    .line 61
    move-result-object v4

    .line 62
    if-eqz v4, :cond_2

    .line 63
    .line 64
    const-string v5, "intent_key_is_playlist_public"

    .line 65
    .line 66
    invoke-virtual {v4, v5, v1}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 67
    .line 68
    .line 69
    move-result v4

    .line 70
    goto :goto_2

    .line 71
    :cond_2
    move v4, v1

    .line 72
    :goto_2
    or-int/2addr v2, v4

    .line 73
    const/4 v4, 0x0

    .line 74
    const-string v5, "adamId"

    .line 75
    .line 76
    if-eqz v0, :cond_6

    .line 77
    .line 78
    if-eqz v2, :cond_5

    .line 79
    .line 80
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    if-eqz v0, :cond_3

    .line 85
    .line 86
    invoke-virtual {v0, v5}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v4

    .line 90
    :cond_3
    if-nez v4, :cond_4

    .line 91
    .line 92
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->a:Ljava/lang/String;

    .line 93
    .line 94
    return-object p0

    .line 95
    :cond_4
    return-object v4

    .line 96
    :cond_5
    const-string p0, "FavoriteSongs"

    .line 97
    .line 98
    return-object p0

    .line 99
    :cond_6
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    if-eqz v0, :cond_7

    .line 104
    .line 105
    const-string v1, "launchMode"

    .line 106
    .line 107
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 108
    .line 109
    .line 110
    move-result v1

    .line 111
    :cond_7
    if-ne v1, v3, :cond_8

    .line 112
    .line 113
    const-string p0, "LibraryPlaylist"

    .line 114
    .line 115
    return-object p0

    .line 116
    :cond_8
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    if-eqz v0, :cond_9

    .line 121
    .line 122
    invoke-virtual {v0, v5}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v4

    .line 126
    :cond_9
    if-nez v4, :cond_a

    .line 127
    .line 128
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->a:Ljava/lang/String;

    .line 129
    .line 130
    return-object p0

    .line 131
    :cond_a
    return-object v4
.end method

.method public final getMetricPageType()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "Playlist"

    .line 2
    .line 3
    return-object p0
.end method

.method public final getOptionsMenuLayout()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-static {p0}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt;->c(Landroid/os/Bundle;)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    const/4 v0, 0x1

    .line 12
    if-ne p0, v0, :cond_0

    .line 13
    .line 14
    const/4 p0, 0x0

    .line 15
    return p0

    .line 16
    :cond_0
    const p0, 0x7f0f0001

    .line 17
    .line 18
    .line 19
    return p0
.end method

.method public final getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->e:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    const-string p0, "recyclerView"

    .line 7
    .line 8
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    throw p0
.end method

.method public final getTitleScrollListenerViewBundles()Ljava/util/List;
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
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->W:Lai/t;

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

.method public final isAddMusicMode()Z
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->isAddMusicMode()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    invoke-static {p0}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt;->c(Landroid/os/Bundle;)Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    const/4 v0, 0x1

    .line 18
    if-ne p0, v0, :cond_0

    .line 19
    .line 20
    return v0

    .line 21
    :cond_0
    const/4 p0, 0x0

    .line 22
    return p0
.end method

.method public final isMetricImpressionEnabled()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final k0()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getItemPreviewed()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_2

    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->x:Lb8/c;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    iget-object v2, v0, Lb8/c;->b:Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;

    .line 17
    .line 18
    invoke-virtual {v2}, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->stop()V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0}, Lb8/c;->c()V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getItemPreviewed()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    if-eqz v0, :cond_0

    .line 33
    .line 34
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    if-eqz v0, :cond_0

    .line 39
    .line 40
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 41
    .line 42
    invoke-virtual {v0, v2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setPreviewPlaying(Ljava/lang/Boolean;)V

    .line 43
    .line 44
    .line 45
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-virtual {v0, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->setItemPreviewed(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_1
    const-string p0, "previewPlayer"

    .line 54
    .line 55
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    throw v1

    .line 59
    :cond_2
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    const/4 v0, 0x0

    .line 64
    const/4 v1, 0x1

    .line 65
    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getUserPlaylistSuggestions(ZZ)Landroidx/lifecycle/MutableLiveData;

    .line 66
    .line 67
    .line 68
    return-void
.end method

.method public final observeChangesForNavigationFragment()V
    .locals 3

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->observeChangesForNavigationFragment()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getActivityLevelAttributesReaderInterface()Lcom/apple/android/music/viewmodel/a;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    instance-of v1, v0, Lcom/apple/android/music/viewmodel/d;

    .line 9
    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    check-cast v0, Lcom/apple/android/music/viewmodel/d;

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    :goto_0
    if-eqz v0, :cond_1

    .line 17
    .line 18
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    new-instance v2, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$observeChangesForNavigationFragment$1;

    .line 23
    .line 24
    invoke-direct {v2, p0, v1}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$observeChangesForNavigationFragment$1;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;Landroidx/lifecycle/C;)V

    .line 25
    .line 26
    .line 27
    const/16 v1, 0x38

    .line 28
    .line 29
    invoke-interface {v0, v1, v2}, Lcom/apple/android/music/viewmodel/d;->observeEvent(ILcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;)V

    .line 30
    .line 31
    .line 32
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->observeChangesFromActivity:Lcom/apple/android/music/viewmodel/d;

    .line 33
    .line 34
    if-eqz v0, :cond_2

    .line 35
    .line 36
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    new-instance v2, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$observeChangesForNavigationFragment$2;

    .line 41
    .line 42
    invoke-direct {v2, p0, v1}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$observeChangesForNavigationFragment$2;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;Landroidx/lifecycle/C;)V

    .line 43
    .line 44
    .line 45
    const/16 v1, 0x3f

    .line 46
    .line 47
    invoke-interface {v0, v1, v2}, Lcom/apple/android/music/viewmodel/d;->observeEvent(ILcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;)V

    .line 48
    .line 49
    .line 50
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->observeChangesFromActivity:Lcom/apple/android/music/viewmodel/d;

    .line 51
    .line 52
    if-eqz v0, :cond_3

    .line 53
    .line 54
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    new-instance v2, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$observeChangesForNavigationFragment$3;

    .line 59
    .line 60
    invoke-direct {v2, p0, v1}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$observeChangesForNavigationFragment$3;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;Landroidx/lifecycle/C;)V

    .line 61
    .line 62
    .line 63
    const/16 p0, 0x50

    .line 64
    .line 65
    invoke-interface {v0, p0, v2}, Lcom/apple/android/music/viewmodel/d;->observeEvent(ILcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;)V

    .line 66
    .line 67
    .line 68
    :cond_3
    return-void
.end method

.method public final onActivityCreated(Landroid/os/Bundle;)V
    .locals 11
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    invoke-super/range {p0 .. p1}, Landroidx/fragment/app/o;->onActivityCreated(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    sget v2, Lm7/f;->k:I

    .line 9
    .line 10
    invoke-static {}, Lm7/f$a;->d()Lm7/f;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    invoke-virtual {v0, v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->updateColorScheme(Lm7/f;)V

    .line 15
    .line 16
    .line 17
    new-instance v0, Lb8/c;

    .line 18
    .line 19
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireActivity()Landroidx/fragment/app/t;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    const-string v7, "requireActivity(...)"

    .line 24
    .line 25
    invoke-static {v2, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    iget-object v3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->X:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$m;

    .line 29
    .line 30
    invoke-direct {v0, v2, v3}, Lb8/c;-><init>(Landroidx/fragment/app/t;Lb8/c$a;)V

    .line 31
    .line 32
    .line 33
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->x:Lb8/c;

    .line 34
    .line 35
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->isAddMusicMode()Z

    .line 44
    .line 45
    .line 46
    move-result v4

    .line 47
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getPlaylistSession()LJ9/a;

    .line 52
    .line 53
    .line 54
    move-result-object v5

    .line 55
    iget-object v6, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->x:Lb8/c;

    .line 56
    .line 57
    const/4 v8, 0x0

    .line 58
    if-eqz v6, :cond_18

    .line 59
    .line 60
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$e;

    .line 61
    .line 62
    move-object v1, p0

    .line 63
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$e;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;Landroidx/lifecycle/C;ZLJ9/a;Lb8/c;)V

    .line 64
    .line 65
    .line 66
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->h:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$e;

    .line 67
    .line 68
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->d:Lq8/tb;

    .line 69
    .line 70
    const-string v9, "mBinding"

    .line 71
    .line 72
    if-eqz v2, :cond_17

    .line 73
    .line 74
    iget-object v3, v2, Lq8/tb;->e0:Lq8/R1;

    .line 75
    .line 76
    iget-object v3, v3, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 77
    .line 78
    iput-object v3, v0, Lo7/B;->f:Landroid/view/View;

    .line 79
    .line 80
    if-eqz v2, :cond_16

    .line 81
    .line 82
    iget-object v3, v2, Lq8/tb;->i0:Lq8/R1;

    .line 83
    .line 84
    iget-object v3, v3, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 85
    .line 86
    iput-object v3, v0, Lo7/B;->g:Landroid/view/View;

    .line 87
    .line 88
    if-eqz v2, :cond_15

    .line 89
    .line 90
    iget-object v2, v2, Lq8/tb;->f0:Landroidx/coordinatorlayout/widget/CoordinatorLayout;

    .line 91
    .line 92
    iput-object v2, v0, Lo7/B;->h:Landroid/view/View;

    .line 93
    .line 94
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 95
    .line 96
    .line 97
    move-result-object v2

    .line 98
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getSuggestionsDataImpressions()Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;

    .line 99
    .line 100
    .line 101
    move-result-object v2

    .line 102
    iput-object v2, v0, Lo7/B;->i:Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;

    .line 103
    .line 104
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getPlaylistSession()LJ9/a;

    .line 105
    .line 106
    .line 107
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 108
    .line 109
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireActivity()Landroidx/fragment/app/t;

    .line 110
    .line 111
    .line 112
    move-result-object v2

    .line 113
    invoke-static {v2, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    move-object v3, v2

    .line 117
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->h:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$e;

    .line 118
    .line 119
    if-eqz v2, :cond_14

    .line 120
    .line 121
    new-instance v4, Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 122
    .line 123
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 124
    .line 125
    .line 126
    move-result-object v5

    .line 127
    const-string v6, "requireContext(...)"

    .line 128
    .line 129
    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->isAddMusicMode()Z

    .line 133
    .line 134
    .line 135
    move-result v6

    .line 136
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->isDownloadedMusicMode()Z

    .line 137
    .line 138
    .line 139
    move-result v7

    .line 140
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getPlaylistSession()LJ9/a;

    .line 141
    .line 142
    .line 143
    move-result-object v10

    .line 144
    if-eqz v10, :cond_0

    .line 145
    .line 146
    invoke-interface {v10}, LJ9/a;->C()Z

    .line 147
    .line 148
    .line 149
    move-result v10

    .line 150
    invoke-static {v10}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 151
    .line 152
    .line 153
    move-result-object v10

    .line 154
    goto :goto_0

    .line 155
    :cond_0
    move-object v10, v8

    .line 156
    :goto_0
    invoke-direct {v4, v5, v6, v7, v10}, Lcom/apple/android/music/collection/mediaapi/controller/b;-><init>(Landroid/content/Context;ZZLjava/lang/Boolean;)V

    .line 157
    .line 158
    .line 159
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getFloatingElementsViewModel()Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 160
    .line 161
    .line 162
    move-result-object v5

    .line 163
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 164
    .line 165
    .line 166
    move-result-object v6

    .line 167
    move-object v1, v3

    .line 168
    move-object v3, p0

    .line 169
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;-><init>(Le/i;Lo7/A;Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$b;Lcom/apple/android/music/collection/mediaapi/controller/b;Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;Landroid/os/Bundle;)V

    .line 170
    .line 171
    .line 172
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->g:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 173
    .line 174
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 175
    .line 176
    .line 177
    move-result-object v0

    .line 178
    const/4 v2, 0x0

    .line 179
    if-eqz v0, :cond_1

    .line 180
    .line 181
    const-string v3, "intent_key_fragments_to_pop"

    .line 182
    .line 183
    invoke-virtual {v0, v3, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 184
    .line 185
    .line 186
    move-result v0

    .line 187
    goto :goto_1

    .line 188
    :cond_1
    move v0, v2

    .line 189
    :goto_1
    iput v0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->numOfFragmentsToPop:I

    .line 190
    .line 191
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->e:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 192
    .line 193
    const-string v3, "recyclerView"

    .line 194
    .line 195
    if-eqz v0, :cond_13

    .line 196
    .line 197
    iget-object v4, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->g:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 198
    .line 199
    const-string v5, "playlistPageController"

    .line 200
    .line 201
    if-eqz v4, :cond_12

    .line 202
    .line 203
    invoke-virtual {v4}, Lcom/airbnb/epoxy/r;->getAdapter()Lcom/airbnb/epoxy/s;

    .line 204
    .line 205
    .line 206
    move-result-object v4

    .line 207
    invoke-virtual {v0, v4}, Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$f;)V

    .line 208
    .line 209
    .line 210
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 211
    .line 212
    .line 213
    move-result-object v0

    .line 214
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->isAddMusicMode()Z

    .line 215
    .line 216
    .line 217
    move-result v4

    .line 218
    invoke-virtual {v0, v4}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->setAddMusicMode(Z)V

    .line 219
    .line 220
    .line 221
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->isAddMusicMode()Z

    .line 222
    .line 223
    .line 224
    move-result v0

    .line 225
    if-nez v0, :cond_f

    .line 226
    .line 227
    sget-object v0, LIa/d;->a:Landroid/graphics/drawable/Drawable;

    .line 228
    .line 229
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->e:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 230
    .line 231
    if-eqz v0, :cond_e

    .line 232
    .line 233
    iget-object v3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->g:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 234
    .line 235
    if-eqz v3, :cond_d

    .line 236
    .line 237
    invoke-static {v0, v3}, LIa/d$a;->b(Landroidx/recyclerview/widget/RecyclerView;LHa/a;)V

    .line 238
    .line 239
    .line 240
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->d:Lq8/tb;

    .line 241
    .line 242
    if-eqz v0, :cond_c

    .line 243
    .line 244
    iget-object v0, v0, Lq8/tb;->e0:Lq8/R1;

    .line 245
    .line 246
    iget-object v0, v0, Lq8/R1;->a0:Landroid/widget/FrameLayout;

    .line 247
    .line 248
    const-string v3, "maskingParent"

    .line 249
    .line 250
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 251
    .line 252
    .line 253
    invoke-virtual {v0}, Landroid/view/View;->isLaidOut()Z

    .line 254
    .line 255
    .line 256
    move-result v3

    .line 257
    if-eqz v3, :cond_8

    .line 258
    .line 259
    invoke-virtual {v0}, Landroid/view/View;->isLayoutRequested()Z

    .line 260
    .line 261
    .line 262
    move-result v3

    .line 263
    if-nez v3, :cond_8

    .line 264
    .line 265
    iget-object v3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->d:Lq8/tb;

    .line 266
    .line 267
    if-eqz v3, :cond_7

    .line 268
    .line 269
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 270
    .line 271
    .line 272
    move-result v4

    .line 273
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 274
    .line 275
    .line 276
    move-result-object v5

    .line 277
    instance-of v6, v5, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 278
    .line 279
    if-eqz v6, :cond_2

    .line 280
    .line 281
    check-cast v5, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 282
    .line 283
    goto :goto_2

    .line 284
    :cond_2
    move-object v5, v8

    .line 285
    :goto_2
    if-eqz v5, :cond_3

    .line 286
    .line 287
    iget v5, v5, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 288
    .line 289
    goto :goto_3

    .line 290
    :cond_3
    move v5, v2

    .line 291
    :goto_3
    add-int/2addr v4, v5

    .line 292
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 293
    .line 294
    .line 295
    move-result-object v0

    .line 296
    instance-of v5, v0, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 297
    .line 298
    if-eqz v5, :cond_4

    .line 299
    .line 300
    check-cast v0, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 301
    .line 302
    goto :goto_4

    .line 303
    :cond_4
    move-object v0, v8

    .line 304
    :goto_4
    if-eqz v0, :cond_5

    .line 305
    .line 306
    iget v0, v0, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 307
    .line 308
    goto :goto_5

    .line 309
    :cond_5
    move v0, v2

    .line 310
    :goto_5
    add-int/2addr v4, v0

    .line 311
    iget-object v0, v3, Lq8/tb;->a0:Lcom/google/android/material/appbar/CollapsingToolbarLayout;

    .line 312
    .line 313
    invoke-virtual {v0, v4}, Landroid/view/View;->setMinimumHeight(I)V

    .line 314
    .line 315
    .line 316
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->d:Lq8/tb;

    .line 317
    .line 318
    if-eqz v0, :cond_6

    .line 319
    .line 320
    iget-object v0, v0, Lq8/tb;->a0:Lcom/google/android/material/appbar/CollapsingToolbarLayout;

    .line 321
    .line 322
    invoke-virtual {v0}, Landroid/view/View;->getMinimumHeight()I

    .line 323
    .line 324
    .line 325
    goto :goto_6

    .line 326
    :cond_6
    invoke-static {v9}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 327
    .line 328
    .line 329
    throw v8

    .line 330
    :cond_7
    invoke-static {v9}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 331
    .line 332
    .line 333
    throw v8

    .line 334
    :cond_8
    new-instance v3, Lcom/apple/android/music/collection/mediaapi/fragment/O1;

    .line 335
    .line 336
    invoke-direct {v3, p0}, Lcom/apple/android/music/collection/mediaapi/fragment/O1;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;)V

    .line 337
    .line 338
    .line 339
    invoke-virtual {v0, v3}, Landroid/view/View;->addOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 340
    .line 341
    .line 342
    :goto_6
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->d:Lq8/tb;

    .line 343
    .line 344
    if-eqz v0, :cond_b

    .line 345
    .line 346
    const-string v3, "collapsingSearchAppBar"

    .line 347
    .line 348
    iget-object v0, v0, Lq8/tb;->b0:Lcom/google/android/material/appbar/AppBarLayout;

    .line 349
    .line 350
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 351
    .line 352
    .line 353
    invoke-static {v0, v2}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->N1(Lcom/google/android/material/appbar/AppBarLayout;Z)V

    .line 354
    .line 355
    .line 356
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 357
    .line 358
    .line 359
    move-result-object v0

    .line 360
    const-string v3, "getViewLifecycleOwner(...)"

    .line 361
    .line 362
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 363
    .line 364
    .line 365
    invoke-static {v0}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 366
    .line 367
    .line 368
    move-result-object v0

    .line 369
    new-instance v4, Lcom/apple/android/music/collection/mediaapi/fragment/P1;

    .line 370
    .line 371
    invoke-direct {v4, p0, v8}, Lcom/apple/android/music/collection/mediaapi/fragment/P1;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;Lkotlin/coroutines/Continuation;)V

    .line 372
    .line 373
    .line 374
    const/4 v5, 0x3

    .line 375
    invoke-static {v0, v8, v8, v4, v5}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 376
    .line 377
    .line 378
    move-result-object v0

    .line 379
    new-instance v4, Lbb/a;

    .line 380
    .line 381
    const/4 v6, 0x2

    .line 382
    invoke-direct {v4, p0, v6}, Lbb/a;-><init>(Ljava/lang/Object;I)V

    .line 383
    .line 384
    .line 385
    invoke-virtual {v0, v4}, LNj/x0;->G(Loi/l;)LNj/a0;

    .line 386
    .line 387
    .line 388
    if-eqz p1, :cond_9

    .line 389
    .line 390
    const-string v0, "IS_IN_SEARCH_FILTER_MODE"

    .line 391
    .line 392
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 393
    .line 394
    .line 395
    move-result v0

    .line 396
    goto :goto_7

    .line 397
    :cond_9
    move v0, v2

    .line 398
    :goto_7
    iget-boolean v4, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->M:Z

    .line 399
    .line 400
    if-nez v0, :cond_a

    .line 401
    .line 402
    if-eqz v4, :cond_f

    .line 403
    .line 404
    :cond_a
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 405
    .line 406
    .line 407
    move-result-object v0

    .line 408
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 409
    .line 410
    .line 411
    invoke-static {v0}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 412
    .line 413
    .line 414
    move-result-object v0

    .line 415
    new-instance v3, Lcom/apple/android/music/collection/mediaapi/fragment/R1;

    .line 416
    .line 417
    invoke-direct {v3, p0, v8}, Lcom/apple/android/music/collection/mediaapi/fragment/R1;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;Lkotlin/coroutines/Continuation;)V

    .line 418
    .line 419
    .line 420
    invoke-static {v0, v8, v8, v3, v5}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 421
    .line 422
    .line 423
    move-result-object v0

    .line 424
    new-instance v3, LK/a0;

    .line 425
    .line 426
    const/4 v4, 0x7

    .line 427
    invoke-direct {v3, v4}, LK/a0;-><init>(I)V

    .line 428
    .line 429
    .line 430
    invoke-virtual {v0, v3}, LNj/x0;->G(Loi/l;)LNj/a0;

    .line 431
    .line 432
    .line 433
    goto :goto_8

    .line 434
    :cond_b
    invoke-static {v9}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 435
    .line 436
    .line 437
    throw v8

    .line 438
    :cond_c
    invoke-static {v9}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 439
    .line 440
    .line 441
    throw v8

    .line 442
    :cond_d
    invoke-static {v5}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 443
    .line 444
    .line 445
    throw v8

    .line 446
    :cond_e
    invoke-static {v3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 447
    .line 448
    .line 449
    throw v8

    .line 450
    :cond_f
    :goto_8
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 451
    .line 452
    .line 453
    move-result-object v0

    .line 454
    instance-of v0, v0, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 455
    .line 456
    if-eqz v0, :cond_10

    .line 457
    .line 458
    new-instance v0, Ljava/lang/ref/WeakReference;

    .line 459
    .line 460
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 461
    .line 462
    .line 463
    move-result-object v3

    .line 464
    const-string v4, "null cannot be cast to non-null type com.apple.android.music.common.activity.BaseActivity"

    .line 465
    .line 466
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 467
    .line 468
    .line 469
    check-cast v3, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 470
    .line 471
    iget-object v3, v3, Lcom/apple/android/music/common/activity/BaseActivity;->q0:Lt8/e;

    .line 472
    .line 473
    invoke-direct {v0, v3}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 474
    .line 475
    .line 476
    :cond_10
    invoke-virtual {p0, v2}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->G1(Z)V

    .line 477
    .line 478
    .line 479
    invoke-static {}, Lja/T0;->c()Z

    .line 480
    .line 481
    .line 482
    move-result v0

    .line 483
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->isAddMusicMode()Z

    .line 484
    .line 485
    .line 486
    move-result v2

    .line 487
    if-nez v2, :cond_11

    .line 488
    .line 489
    if-nez v0, :cond_11

    .line 490
    .line 491
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 492
    .line 493
    .line 494
    move-result-object v0

    .line 495
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->checkForCollaborationPlaylistsInMediaLibrary()V

    .line 496
    .line 497
    .line 498
    :cond_11
    return-void

    .line 499
    :cond_12
    invoke-static {v5}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 500
    .line 501
    .line 502
    throw v8

    .line 503
    :cond_13
    invoke-static {v3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 504
    .line 505
    .line 506
    throw v8

    .line 507
    :cond_14
    const-string v0, "playlistCallback"

    .line 508
    .line 509
    invoke-static {v0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 510
    .line 511
    .line 512
    throw v8

    .line 513
    :cond_15
    invoke-static {v9}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 514
    .line 515
    .line 516
    throw v8

    .line 517
    :cond_16
    invoke-static {v9}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 518
    .line 519
    .line 520
    throw v8

    .line 521
    :cond_17
    invoke-static {v9}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 522
    .line 523
    .line 524
    throw v8

    .line 525
    :cond_18
    const-string v0, "previewPlayer"

    .line 526
    .line 527
    invoke-static {v0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 528
    .line 529
    .line 530
    throw v8
.end method

.method public final onAddToLibraryFailedMLEvent(Lcom/apple/android/music/medialibrary/events/AddToLibraryFailedMLEvent;)V
    .locals 1

    .line 1
    const-string v0, "e"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->y1()Lcom/apple/android/music/collection/mediaapi/fragment/B;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/B;->c(Lcom/apple/android/music/medialibrary/events/AddToLibraryFailedMLEvent;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final onAddToLibrarySuccessMLEvent(Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;)V
    .locals 1

    .line 1
    const-string v0, "e"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->y1()Lcom/apple/android/music/collection/mediaapi/fragment/B;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/B;->d(Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final onBackPressed()Z
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x2

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->A1()Lq8/R1;

    .line 6
    .line 7
    .line 8
    move-result-object v3

    .line 9
    const/4 v4, 0x0

    .line 10
    if-eqz v3, :cond_0

    .line 11
    .line 12
    iget-object v3, v3, Lq8/R1;->b0:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    const-string v5, ""

    .line 17
    .line 18
    invoke-virtual {v3, v5, v4}, Landroidx/appcompat/widget/SearchView;->s(Ljava/lang/CharSequence;Z)V

    .line 19
    .line 20
    .line 21
    :cond_0
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    invoke-virtual {v3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->resetPlaylistSearchMode()V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->J1()V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    invoke-virtual {v3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->needSuggestedSongsPicker()Z

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    if-eqz v3, :cond_1

    .line 40
    .line 41
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    invoke-virtual {v3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->saveSuggestedItemsImpressions()V

    .line 46
    .line 47
    .line 48
    :cond_1
    iget-object v3, v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->d:Lq8/tb;

    .line 49
    .line 50
    const/4 v5, 0x0

    .line 51
    const-string v6, "mBinding"

    .line 52
    .line 53
    if-eqz v3, :cond_2b

    .line 54
    .line 55
    iget-object v3, v3, Lq8/tb;->i0:Lq8/R1;

    .line 56
    .line 57
    iget-object v3, v3, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 58
    .line 59
    const-string v7, "getRoot(...)"

    .line 60
    .line 61
    invoke-static {v3, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    iget-object v7, v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->d:Lq8/tb;

    .line 65
    .line 66
    if-eqz v7, :cond_2a

    .line 67
    .line 68
    iget-object v7, v7, Lq8/tb;->i0:Lq8/R1;

    .line 69
    .line 70
    iget-object v7, v7, Lq8/R1;->X:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 71
    .line 72
    const-string v8, "collectionSearchViewContent"

    .line 73
    .line 74
    invoke-static {v7, v8}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    new-instance v8, Lkotlin/jvm/internal/F;

    .line 78
    .line 79
    invoke-direct {v8}, Lkotlin/jvm/internal/F;-><init>()V

    .line 80
    .line 81
    .line 82
    iget-object v9, v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->g:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 83
    .line 84
    const-string v10, "playlistPageController"

    .line 85
    .line 86
    if-eqz v9, :cond_29

    .line 87
    .line 88
    invoke-virtual {v9}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->isHeaderBound()Z

    .line 89
    .line 90
    .line 91
    move-result v9

    .line 92
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->F1()Z

    .line 93
    .line 94
    .line 95
    move-result v11

    .line 96
    invoke-virtual {v3}, Landroid/view/View;->getVisibility()I

    .line 97
    .line 98
    .line 99
    move-result v12

    .line 100
    const-string v13, "recyclerView"

    .line 101
    .line 102
    const/4 v14, 0x0

    .line 103
    if-nez v12, :cond_f

    .line 104
    .line 105
    invoke-virtual {v7}, Landroid/view/View;->getTranslationY()F

    .line 106
    .line 107
    .line 108
    move-result v12

    .line 109
    cmpg-float v12, v12, v14

    .line 110
    .line 111
    if-nez v12, :cond_f

    .line 112
    .line 113
    iget-object v12, v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->L:Landroid/animation/ObjectAnimator;

    .line 114
    .line 115
    if-eqz v12, :cond_2

    .line 116
    .line 117
    invoke-virtual {v12}, Landroid/animation/Animator;->isStarted()Z

    .line 118
    .line 119
    .line 120
    move-result v12

    .line 121
    if-ne v12, v1, :cond_2

    .line 122
    .line 123
    goto/16 :goto_5

    .line 124
    .line 125
    :cond_2
    const v12, 0x7f0a0884

    .line 126
    .line 127
    .line 128
    invoke-virtual {v7, v12}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object v7

    .line 132
    instance-of v12, v7, Ljava/lang/Integer;

    .line 133
    .line 134
    if-eqz v12, :cond_3

    .line 135
    .line 136
    check-cast v7, Ljava/lang/Integer;

    .line 137
    .line 138
    goto :goto_0

    .line 139
    :cond_3
    move-object v7, v5

    .line 140
    :goto_0
    if-eqz v7, :cond_5

    .line 141
    .line 142
    invoke-virtual {v7}, Ljava/lang/Number;->intValue()I

    .line 143
    .line 144
    .line 145
    move-result v7

    .line 146
    if-eqz v11, :cond_4

    .line 147
    .line 148
    if-nez v9, :cond_5

    .line 149
    .line 150
    :cond_4
    invoke-virtual {v0, v7, v4}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->u1(IZ)Landroid/animation/ObjectAnimator;

    .line 151
    .line 152
    .line 153
    move-result-object v7

    .line 154
    goto :goto_1

    .line 155
    :cond_5
    move-object v7, v5

    .line 156
    :goto_1
    if-eqz v11, :cond_c

    .line 157
    .line 158
    if-eqz v9, :cond_8

    .line 159
    .line 160
    new-instance v12, Landroidx/recyclerview/widget/t;

    .line 161
    .line 162
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 163
    .line 164
    .line 165
    move-result-object v14

    .line 166
    invoke-direct {v12, v14}, Landroidx/recyclerview/widget/t;-><init>(Landroid/content/Context;)V

    .line 167
    .line 168
    .line 169
    iput v4, v12, Landroidx/recyclerview/widget/RecyclerView$y;->a:I

    .line 170
    .line 171
    iget-object v14, v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->e:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 172
    .line 173
    if-eqz v14, :cond_7

    .line 174
    .line 175
    invoke-virtual {v14}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$n;

    .line 176
    .line 177
    .line 178
    move-result-object v14

    .line 179
    if-eqz v14, :cond_6

    .line 180
    .line 181
    invoke-virtual {v14, v12}, Landroidx/recyclerview/widget/RecyclerView$n;->S0(Landroidx/recyclerview/widget/RecyclerView$y;)V

    .line 182
    .line 183
    .line 184
    :cond_6
    invoke-virtual {v3, v4}, Landroid/view/View;->setBackgroundColor(I)V

    .line 185
    .line 186
    .line 187
    goto :goto_2

    .line 188
    :cond_7
    invoke-static {v13}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 189
    .line 190
    .line 191
    throw v5

    .line 192
    :cond_8
    :goto_2
    iget-object v15, v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->g:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 193
    .line 194
    if-eqz v15, :cond_b

    .line 195
    .line 196
    const-wide/16 v17, 0x0

    .line 197
    .line 198
    const/16 v19, 0x0

    .line 199
    .line 200
    const/16 v16, 0x1

    .line 201
    .line 202
    const/16 v20, 0x6

    .line 203
    .line 204
    const/16 v21, 0x0

    .line 205
    .line 206
    invoke-static/range {v15 .. v21}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->animateHeader$default(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;ZJLandroidx/databinding/ViewDataBinding;ILjava/lang/Object;)Landroid/animation/Animator;

    .line 207
    .line 208
    .line 209
    move-result-object v12

    .line 210
    new-instance v14, LQ9/f;

    .line 211
    .line 212
    invoke-direct {v14, v3, v2}, LQ9/f;-><init>(Ljava/lang/Object;I)V

    .line 213
    .line 214
    .line 215
    if-eqz v12, :cond_9

    .line 216
    .line 217
    new-instance v3, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$f;

    .line 218
    .line 219
    invoke-direct {v3, v14}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$f;-><init>(LQ9/f;)V

    .line 220
    .line 221
    .line 222
    invoke-virtual {v12, v3}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 223
    .line 224
    .line 225
    goto :goto_3

    .line 226
    :cond_9
    if-eqz v7, :cond_a

    .line 227
    .line 228
    new-instance v3, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$h;

    .line 229
    .line 230
    invoke-direct {v3, v14}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$h;-><init>(LQ9/f;)V

    .line 231
    .line 232
    .line 233
    invoke-virtual {v7, v3}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 234
    .line 235
    .line 236
    goto :goto_3

    .line 237
    :cond_a
    invoke-virtual {v14}, LQ9/f;->invoke()Ljava/lang/Object;

    .line 238
    .line 239
    .line 240
    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 241
    .line 242
    goto :goto_3

    .line 243
    :cond_b
    invoke-static {v10}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 244
    .line 245
    .line 246
    throw v5

    .line 247
    :cond_c
    :goto_3
    if-eqz v11, :cond_e

    .line 248
    .line 249
    iget-object v3, v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->d:Lq8/tb;

    .line 250
    .line 251
    if-eqz v3, :cond_d

    .line 252
    .line 253
    iget-object v3, v3, Lq8/tb;->i0:Lq8/R1;

    .line 254
    .line 255
    goto :goto_4

    .line 256
    :cond_d
    invoke-static {v6}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 257
    .line 258
    .line 259
    throw v5

    .line 260
    :cond_e
    move-object v3, v5

    .line 261
    :goto_4
    iput-object v3, v8, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 262
    .line 263
    goto :goto_6

    .line 264
    :cond_f
    :goto_5
    move-object v7, v5

    .line 265
    :goto_6
    iget-object v3, v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->d:Lq8/tb;

    .line 266
    .line 267
    if-eqz v3, :cond_28

    .line 268
    .line 269
    iget-object v3, v3, Lq8/tb;->b0:Lcom/google/android/material/appbar/AppBarLayout;

    .line 270
    .line 271
    const-string v12, "collapsingSearchAppBar"

    .line 272
    .line 273
    invoke-static {v3, v12}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 274
    .line 275
    .line 276
    invoke-virtual {v3}, Landroid/view/View;->getVisibility()I

    .line 277
    .line 278
    .line 279
    move-result v3

    .line 280
    if-nez v3, :cond_25

    .line 281
    .line 282
    iget-object v3, v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->d:Lq8/tb;

    .line 283
    .line 284
    if-eqz v3, :cond_24

    .line 285
    .line 286
    iget-object v3, v3, Lq8/tb;->b0:Lcom/google/android/material/appbar/AppBarLayout;

    .line 287
    .line 288
    invoke-static {v3, v12}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 289
    .line 290
    .line 291
    invoke-virtual {v3}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 292
    .line 293
    .line 294
    move-result-object v3

    .line 295
    instance-of v12, v3, Landroidx/coordinatorlayout/widget/CoordinatorLayout$f;

    .line 296
    .line 297
    if-eqz v12, :cond_10

    .line 298
    .line 299
    check-cast v3, Landroidx/coordinatorlayout/widget/CoordinatorLayout$f;

    .line 300
    .line 301
    goto :goto_7

    .line 302
    :cond_10
    move-object v3, v5

    .line 303
    :goto_7
    if-eqz v3, :cond_11

    .line 304
    .line 305
    iget-object v3, v3, Landroidx/coordinatorlayout/widget/CoordinatorLayout$f;->a:Landroidx/coordinatorlayout/widget/CoordinatorLayout$c;

    .line 306
    .line 307
    goto :goto_8

    .line 308
    :cond_11
    move-object v3, v5

    .line 309
    :goto_8
    instance-of v12, v3, Lcom/google/android/material/appbar/AppBarLayout$Behavior;

    .line 310
    .line 311
    if-eqz v12, :cond_12

    .line 312
    .line 313
    check-cast v3, Lcom/google/android/material/appbar/AppBarLayout$Behavior;

    .line 314
    .line 315
    goto :goto_9

    .line 316
    :cond_12
    move-object v3, v5

    .line 317
    :goto_9
    if-eqz v3, :cond_25

    .line 318
    .line 319
    invoke-virtual {v3}, LYe/f;->x()I

    .line 320
    .line 321
    .line 322
    move-result v3

    .line 323
    if-nez v3, :cond_25

    .line 324
    .line 325
    iget-object v3, v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->d:Lq8/tb;

    .line 326
    .line 327
    if-eqz v3, :cond_23

    .line 328
    .line 329
    iget-object v3, v3, Lq8/tb;->a0:Lcom/google/android/material/appbar/CollapsingToolbarLayout;

    .line 330
    .line 331
    const-string v12, "collapseLayout"

    .line 332
    .line 333
    invoke-static {v3, v12}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 334
    .line 335
    .line 336
    invoke-virtual {v3}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 337
    .line 338
    .line 339
    move-result-object v12

    .line 340
    if-eqz v12, :cond_22

    .line 341
    .line 342
    check-cast v12, Lcom/google/android/material/appbar/AppBarLayout$e;

    .line 343
    .line 344
    iget v14, v12, Lcom/google/android/material/appbar/AppBarLayout$e;->a:I

    .line 345
    .line 346
    and-int/lit8 v14, v14, -0x3

    .line 347
    .line 348
    iput v14, v12, Lcom/google/android/material/appbar/AppBarLayout$e;->a:I

    .line 349
    .line 350
    invoke-virtual {v3, v12}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 351
    .line 352
    .line 353
    if-eqz v11, :cond_13

    .line 354
    .line 355
    if-nez v9, :cond_15

    .line 356
    .line 357
    :cond_13
    iget-object v3, v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->d:Lq8/tb;

    .line 358
    .line 359
    if-eqz v3, :cond_21

    .line 360
    .line 361
    iget-object v3, v3, Lq8/tb;->b0:Lcom/google/android/material/appbar/AppBarLayout;

    .line 362
    .line 363
    invoke-virtual {v3, v4, v9, v1}, Lcom/google/android/material/appbar/AppBarLayout;->f(ZZZ)V

    .line 364
    .line 365
    .line 366
    iget-object v3, v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->U:LHh/i;

    .line 367
    .line 368
    if-eqz v3, :cond_15

    .line 369
    .line 370
    invoke-virtual {v3}, LHh/i;->e()Z

    .line 371
    .line 372
    .line 373
    move-result v3

    .line 374
    if-nez v3, :cond_15

    .line 375
    .line 376
    iget-object v3, v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->U:LHh/i;

    .line 377
    .line 378
    if-eqz v3, :cond_14

    .line 379
    .line 380
    invoke-static {v3}, LEh/b;->a(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 381
    .line 382
    .line 383
    :cond_14
    iput-object v5, v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->U:LHh/i;

    .line 384
    .line 385
    :cond_15
    if-eqz v11, :cond_1e

    .line 386
    .line 387
    if-eqz v9, :cond_17

    .line 388
    .line 389
    new-instance v3, Landroidx/recyclerview/widget/t;

    .line 390
    .line 391
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 392
    .line 393
    .line 394
    move-result-object v9

    .line 395
    invoke-direct {v3, v9}, Landroidx/recyclerview/widget/t;-><init>(Landroid/content/Context;)V

    .line 396
    .line 397
    .line 398
    iput v4, v3, Landroidx/recyclerview/widget/RecyclerView$y;->a:I

    .line 399
    .line 400
    iget-object v4, v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->e:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 401
    .line 402
    if-eqz v4, :cond_16

    .line 403
    .line 404
    invoke-virtual {v4}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$n;

    .line 405
    .line 406
    .line 407
    move-result-object v4

    .line 408
    if-eqz v4, :cond_18

    .line 409
    .line 410
    invoke-virtual {v4, v3}, Landroidx/recyclerview/widget/RecyclerView$n;->S0(Landroidx/recyclerview/widget/RecyclerView$y;)V

    .line 411
    .line 412
    .line 413
    goto :goto_a

    .line 414
    :cond_16
    invoke-static {v13}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 415
    .line 416
    .line 417
    throw v5

    .line 418
    :cond_17
    new-array v3, v2, [F

    .line 419
    .line 420
    fill-array-data v3, :array_0

    .line 421
    .line 422
    .line 423
    invoke-static {v3}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 424
    .line 425
    .line 426
    move-result-object v3

    .line 427
    const-wide/16 v12, 0xfa

    .line 428
    .line 429
    invoke-virtual {v3, v12, v13}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 430
    .line 431
    .line 432
    new-instance v4, Lo3/b;

    .line 433
    .line 434
    invoke-direct {v4}, Lo3/b;-><init>()V

    .line 435
    .line 436
    .line 437
    invoke-virtual {v3, v4}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 438
    .line 439
    .line 440
    new-instance v4, Lcom/apple/android/music/collection/mediaapi/fragment/F1;

    .line 441
    .line 442
    invoke-direct {v4, v0}, Lcom/apple/android/music/collection/mediaapi/fragment/F1;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;)V

    .line 443
    .line 444
    .line 445
    invoke-virtual {v3, v4}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 446
    .line 447
    .line 448
    new-instance v4, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$i;

    .line 449
    .line 450
    invoke-direct {v4, v0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$i;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;)V

    .line 451
    .line 452
    .line 453
    invoke-virtual {v3, v4}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 454
    .line 455
    .line 456
    invoke-virtual {v3}, Landroid/animation/ValueAnimator;->start()V

    .line 457
    .line 458
    .line 459
    :cond_18
    :goto_a
    iget-object v12, v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->g:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 460
    .line 461
    if-eqz v12, :cond_1d

    .line 462
    .line 463
    const-wide/16 v14, 0x0

    .line 464
    .line 465
    const/16 v16, 0x0

    .line 466
    .line 467
    const/4 v13, 0x1

    .line 468
    const/16 v17, 0x6

    .line 469
    .line 470
    const/16 v18, 0x0

    .line 471
    .line 472
    invoke-static/range {v12 .. v18}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->animateHeader$default(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;ZJLandroidx/databinding/ViewDataBinding;ILjava/lang/Object;)Landroid/animation/Animator;

    .line 473
    .line 474
    .line 475
    move-result-object v3

    .line 476
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 477
    .line 478
    .line 479
    move-result-object v4

    .line 480
    invoke-static {v4}, Lcom/apple/android/music/utils/f1;->d(Landroid/content/Context;)I

    .line 481
    .line 482
    .line 483
    move-result v4

    .line 484
    iget-object v9, v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->d:Lq8/tb;

    .line 485
    .line 486
    if-eqz v9, :cond_1c

    .line 487
    .line 488
    iget-object v9, v9, Lq8/tb;->e0:Lq8/R1;

    .line 489
    .line 490
    iget-object v9, v9, Lq8/R1;->X:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 491
    .line 492
    invoke-virtual {v9}, Landroid/view/View;->getHeight()I

    .line 493
    .line 494
    .line 495
    move-result v9

    .line 496
    sub-int v9, v4, v9

    .line 497
    .line 498
    div-int/2addr v9, v2

    .line 499
    iget-object v2, v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->d:Lq8/tb;

    .line 500
    .line 501
    if-eqz v2, :cond_1b

    .line 502
    .line 503
    iget-object v2, v2, Lq8/tb;->f0:Landroidx/coordinatorlayout/widget/CoordinatorLayout;

    .line 504
    .line 505
    invoke-virtual {v2}, Landroid/view/View;->getPaddingTop()I

    .line 506
    .line 507
    .line 508
    move-result v2

    .line 509
    add-int/2addr v4, v2

    .line 510
    sub-int/2addr v4, v9

    .line 511
    iget-object v9, v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->d:Lq8/tb;

    .line 512
    .line 513
    if-eqz v9, :cond_1a

    .line 514
    .line 515
    filled-new-array {v2, v4}, [I

    .line 516
    .line 517
    .line 518
    move-result-object v2

    .line 519
    iget-object v4, v9, Lq8/tb;->f0:Landroidx/coordinatorlayout/widget/CoordinatorLayout;

    .line 520
    .line 521
    sget-object v9, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->g0:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$a;

    .line 522
    .line 523
    invoke-static {v4, v9, v2}, Landroid/animation/ObjectAnimator;->ofInt(Ljava/lang/Object;Landroid/util/Property;[I)Landroid/animation/ObjectAnimator;

    .line 524
    .line 525
    .line 526
    move-result-object v2

    .line 527
    if-eqz v3, :cond_19

    .line 528
    .line 529
    invoke-virtual {v3}, Landroid/animation/Animator;->getDuration()J

    .line 530
    .line 531
    .line 532
    move-result-wide v3

    .line 533
    goto :goto_b

    .line 534
    :cond_19
    const-wide/16 v3, 0x0

    .line 535
    .line 536
    :goto_b
    invoke-virtual {v2, v3, v4}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 537
    .line 538
    .line 539
    sget-object v3, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->Companion:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$e;

    .line 540
    .line 541
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 542
    .line 543
    .line 544
    invoke-static {}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->access$getHEADER_ANIMATION_INTERPOLATOR$cp()Landroid/view/animation/PathInterpolator;

    .line 545
    .line 546
    .line 547
    move-result-object v3

    .line 548
    invoke-virtual {v2, v3}, Landroid/animation/Animator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 549
    .line 550
    .line 551
    new-instance v3, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$j;

    .line 552
    .line 553
    invoke-direct {v3, v0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$j;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;)V

    .line 554
    .line 555
    .line 556
    invoke-virtual {v2, v3}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 557
    .line 558
    .line 559
    invoke-virtual {v2}, Landroid/animation/ObjectAnimator;->start()V

    .line 560
    .line 561
    .line 562
    goto :goto_c

    .line 563
    :cond_1a
    invoke-static {v6}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 564
    .line 565
    .line 566
    throw v5

    .line 567
    :cond_1b
    invoke-static {v6}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 568
    .line 569
    .line 570
    throw v5

    .line 571
    :cond_1c
    invoke-static {v6}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 572
    .line 573
    .line 574
    throw v5

    .line 575
    :cond_1d
    invoke-static {v10}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 576
    .line 577
    .line 578
    throw v5

    .line 579
    :cond_1e
    :goto_c
    if-eqz v11, :cond_20

    .line 580
    .line 581
    iget-object v2, v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->d:Lq8/tb;

    .line 582
    .line 583
    if-eqz v2, :cond_1f

    .line 584
    .line 585
    iget-object v5, v2, Lq8/tb;->e0:Lq8/R1;

    .line 586
    .line 587
    goto :goto_d

    .line 588
    :cond_1f
    invoke-static {v6}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 589
    .line 590
    .line 591
    throw v5

    .line 592
    :cond_20
    :goto_d
    iput-object v5, v8, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 593
    .line 594
    goto :goto_e

    .line 595
    :cond_21
    invoke-static {v6}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 596
    .line 597
    .line 598
    throw v5

    .line 599
    :cond_22
    new-instance v0, Ljava/lang/NullPointerException;

    .line 600
    .line 601
    const-string v1, "null cannot be cast to non-null type com.google.android.material.appbar.AppBarLayout.LayoutParams"

    .line 602
    .line 603
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 604
    .line 605
    .line 606
    throw v0

    .line 607
    :cond_23
    invoke-static {v6}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 608
    .line 609
    .line 610
    throw v5

    .line 611
    :cond_24
    invoke-static {v6}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 612
    .line 613
    .line 614
    throw v5

    .line 615
    :cond_25
    :goto_e
    new-instance v2, Lb9/i;

    .line 616
    .line 617
    invoke-direct {v2, v8, v1, v0}, Lb9/i;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 618
    .line 619
    .line 620
    if-eqz v7, :cond_26

    .line 621
    .line 622
    new-instance v3, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$g;

    .line 623
    .line 624
    invoke-direct {v3, v2}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$g;-><init>(Lb9/i;)V

    .line 625
    .line 626
    .line 627
    invoke-virtual {v7, v3}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 628
    .line 629
    .line 630
    goto :goto_f

    .line 631
    :cond_26
    invoke-virtual {v2}, Lb9/i;->invoke()Ljava/lang/Object;

    .line 632
    .line 633
    .line 634
    :goto_f
    iget-object v2, v8, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 635
    .line 636
    if-nez v2, :cond_27

    .line 637
    .line 638
    invoke-super {v0}, Lcom/apple/android/music/common/BaseActivityFragment;->onBackPressed()Z

    .line 639
    .line 640
    .line 641
    move-result v0

    .line 642
    return v0

    .line 643
    :cond_27
    return v1

    .line 644
    :cond_28
    invoke-static {v6}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 645
    .line 646
    .line 647
    throw v5

    .line 648
    :cond_29
    invoke-static {v10}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 649
    .line 650
    .line 651
    throw v5

    .line 652
    :cond_2a
    invoke-static {v6}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 653
    .line 654
    .line 655
    throw v5

    .line 656
    :cond_2b
    invoke-static {v6}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 657
    .line 658
    .line 659
    throw v5

    .line 660
    nop

    .line 661
    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
.end method

.method public final onBottomSheetCollapsed()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onBottomSheetCollapsed()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->g:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 5
    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->restartMotion()V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    const-string p0, "playlistPageController"

    .line 13
    .line 14
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const/4 p0, 0x0

    .line 18
    throw p0
.end method

.method public final onBottomSheetExpanded()V
    .locals 3

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onBottomSheetExpanded()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->g:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    if-eqz v0, :cond_2

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->pauseMotion()V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->d:Lq8/tb;

    .line 13
    .line 14
    const-string v2, "mBinding"

    .line 15
    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    iget-object v0, v0, Lq8/tb;->e0:Lq8/R1;

    .line 19
    .line 20
    iget-object v0, v0, Lq8/R1;->b0:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 21
    .line 22
    invoke-virtual {v0}, Landroidx/appcompat/widget/SearchView;->clearFocus()V

    .line 23
    .line 24
    .line 25
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->d:Lq8/tb;

    .line 26
    .line 27
    if-eqz p0, :cond_0

    .line 28
    .line 29
    iget-object p0, p0, Lq8/tb;->i0:Lq8/R1;

    .line 30
    .line 31
    iget-object p0, p0, Lq8/R1;->b0:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 32
    .line 33
    invoke-virtual {p0}, Landroidx/appcompat/widget/SearchView;->clearFocus()V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :cond_0
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    throw v1

    .line 41
    :cond_1
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    throw v1

    .line 45
    :cond_2
    const-string p0, "playlistPageController"

    .line 46
    .line 47
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    throw v1
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;-><init>(LN8/q;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->metricsPageRenderEvent:Lcom/apple/android/music/figarometrics/events/PageRenderEvent;

    .line 10
    .line 11
    if-nez p1, :cond_0

    .line 12
    .line 13
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 14
    .line 15
    .line 16
    move-result-wide p0

    .line 17
    invoke-virtual {v0, p0, p1}, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->setPageRequestTime(J)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 6

    .line 1
    const/4 v0, 0x1

    .line 2
    const-string v1, "inflater"

    .line 3
    .line 4
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    invoke-super {p0, p1, p2, p3}, Lcom/apple/android/music/common/BaseActivityFragment;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;

    .line 8
    .line 9
    .line 10
    const-string p3, "playlist_detail"

    .line 11
    .line 12
    invoke-virtual {p0, p3}, Lcom/apple/android/music/common/BaseActivityFragment;->pushPlayActivityFeatureName(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    sget-object p3, Landroidx/databinding/g;->b:Lq8/W2;

    .line 16
    .line 17
    const v1, 0x7f0d04b2

    .line 18
    .line 19
    .line 20
    const/4 v2, 0x0

    .line 21
    invoke-static {p1, v1, p2, v2, p3}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    check-cast p1, Lq8/tb;

    .line 26
    .line 27
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->d:Lq8/tb;

    .line 28
    .line 29
    const/4 p2, 0x0

    .line 30
    const-string p3, "mBinding"

    .line 31
    .line 32
    if-eqz p1, :cond_18

    .line 33
    .line 34
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {p1, v1}, Landroidx/databinding/ViewDataBinding;->g0(Landroidx/lifecycle/C;)V

    .line 39
    .line 40
    .line 41
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->d:Lq8/tb;

    .line 42
    .line 43
    if-eqz p1, :cond_17

    .line 44
    .line 45
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getMainViewModel()Lcom/apple/android/music/common/MainActivityViewModel;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-virtual {v1}, Lcom/apple/android/music/common/SystemBarsAwareViewModel;->getLiveStatusBarHeight()Landroidx/lifecycle/MutableLiveData;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-virtual {p1, v1}, Lq8/tb;->q0(Landroidx/lifecycle/H;)V

    .line 54
    .line 55
    .line 56
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->d:Lq8/tb;

    .line 57
    .line 58
    if-eqz p1, :cond_16

    .line 59
    .line 60
    iget-object v1, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 61
    .line 62
    instance-of v3, v1, Landroid/view/ViewGroup;

    .line 63
    .line 64
    if-eqz v3, :cond_0

    .line 65
    .line 66
    check-cast v1, Landroid/view/ViewGroup;

    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_0
    move-object v1, p2

    .line 70
    :goto_0
    iput-object v1, p0, Lcom/apple/android/music/common/fragment/a;->rootView:Landroid/view/ViewGroup;

    .line 71
    .line 72
    iget-object p1, p1, Lq8/tb;->h0:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 73
    .line 74
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->e:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 75
    .line 76
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->isAddMusicMode()Z

    .line 77
    .line 78
    .line 79
    move-result p1

    .line 80
    if-nez p1, :cond_2

    .line 81
    .line 82
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->d:Lq8/tb;

    .line 83
    .line 84
    if-eqz p1, :cond_1

    .line 85
    .line 86
    sget-object v1, Lp1/i1$c;->a:Lp1/i1$c;

    .line 87
    .line 88
    iget-object p1, p1, Lq8/tb;->d0:Landroidx/compose/ui/platform/ComposeView;

    .line 89
    .line 90
    invoke-virtual {p1, v1}, Lp1/a;->setViewCompositionStrategy(Lp1/i1;)V

    .line 91
    .line 92
    .line 93
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$l;

    .line 94
    .line 95
    invoke-direct {v1, p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$l;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;)V

    .line 96
    .line 97
    .line 98
    new-instance v3, LH0/h;

    .line 99
    .line 100
    const v4, -0x2d2ba951

    .line 101
    .line 102
    .line 103
    invoke-direct {v3, v4, v1, v0}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {p1, v3}, Landroidx/compose/ui/platform/ComposeView;->setContent(Loi/p;)V

    .line 107
    .line 108
    .line 109
    goto :goto_1

    .line 110
    :cond_1
    invoke-static {p3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    throw p2

    .line 114
    :cond_2
    :goto_1
    invoke-virtual {p0, v2}, Lcom/apple/android/music/common/BaseActivityFragment;->setDisplayOfflineBanner(Z)V

    .line 115
    .line 116
    .line 117
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->d:Lq8/tb;

    .line 118
    .line 119
    if-eqz p1, :cond_15

    .line 120
    .line 121
    iget-object v1, p1, Lq8/tb;->Z:Lq8/T0;

    .line 122
    .line 123
    iget-object v1, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 124
    .line 125
    iput-object v1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->c:Landroid/view/View;

    .line 126
    .line 127
    iget-object p1, p1, Lq8/tb;->c0:Lcom/apple/android/music/library/FastScroller;

    .line 128
    .line 129
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->f:Lcom/apple/android/music/library/FastScroller;

    .line 130
    .line 131
    const-string v1, "fastScroller"

    .line 132
    .line 133
    if-eqz p1, :cond_14

    .line 134
    .line 135
    iget-object v3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->e:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 136
    .line 137
    const-string v4, "recyclerView"

    .line 138
    .line 139
    if-eqz v3, :cond_13

    .line 140
    .line 141
    invoke-virtual {p1, v3}, Lcom/apple/android/music/library/FastScroller;->setRecyclerView(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 142
    .line 143
    .line 144
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->f:Lcom/apple/android/music/library/FastScroller;

    .line 145
    .line 146
    if-eqz p1, :cond_12

    .line 147
    .line 148
    iget-object v3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->e:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 149
    .line 150
    if-eqz v3, :cond_11

    .line 151
    .line 152
    new-instance v5, Lcom/apple/android/music/library/FastScroller$d;

    .line 153
    .line 154
    invoke-direct {v5, v3, p1}, Lcom/apple/android/music/library/FastScroller$d;-><init>(Landroidx/recyclerview/widget/RecyclerView;Lcom/apple/android/music/library/FastScroller;)V

    .line 155
    .line 156
    .line 157
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 158
    .line 159
    .line 160
    move-result v3

    .line 161
    if-eqz v3, :cond_3

    .line 162
    .line 163
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 164
    .line 165
    .line 166
    move-result v3

    .line 167
    iput v3, v5, Lcom/apple/android/music/library/FastScroller$d;->c:I

    .line 168
    .line 169
    :cond_3
    invoke-virtual {p1, v5}, Lcom/apple/android/music/library/FastScroller;->setScrollListener(Lcom/apple/android/music/library/FastScroller$d;)V

    .line 170
    .line 171
    .line 172
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->isAddMusicMode()Z

    .line 173
    .line 174
    .line 175
    move-result p1

    .line 176
    if-nez p1, :cond_b

    .line 177
    .line 178
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->e:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 179
    .line 180
    if-eqz p1, :cond_a

    .line 181
    .line 182
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 183
    .line 184
    .line 185
    new-instance v2, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$setupSearchFilterListeners$1;

    .line 186
    .line 187
    invoke-direct {v2, p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$setupSearchFilterListeners$1;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;)V

    .line 188
    .line 189
    .line 190
    invoke-virtual {p1, v2}, Lcom/airbnb/epoxy/EpoxyRecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$n;)V

    .line 191
    .line 192
    .line 193
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->e:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 194
    .line 195
    if-eqz p1, :cond_9

    .line 196
    .line 197
    new-instance v2, Lcom/apple/android/music/collection/mediaapi/fragment/X1;

    .line 198
    .line 199
    invoke-direct {v2, p0}, Lcom/apple/android/music/collection/mediaapi/fragment/X1;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;)V

    .line 200
    .line 201
    .line 202
    invoke-virtual {p1, v2}, Landroidx/recyclerview/widget/RecyclerView;->j(Landroidx/recyclerview/widget/RecyclerView$s;)V

    .line 203
    .line 204
    .line 205
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->e:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 206
    .line 207
    if-eqz p1, :cond_8

    .line 208
    .line 209
    new-instance v2, Lcom/apple/android/music/collection/mediaapi/fragment/Y1;

    .line 210
    .line 211
    invoke-direct {v2, p0}, Lcom/apple/android/music/collection/mediaapi/fragment/Y1;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;)V

    .line 212
    .line 213
    .line 214
    invoke-virtual {p1, v2}, Landroidx/recyclerview/widget/RecyclerView;->setOnFlingListener(Landroidx/recyclerview/widget/RecyclerView$q;)V

    .line 215
    .line 216
    .line 217
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->e:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 218
    .line 219
    if-eqz p1, :cond_7

    .line 220
    .line 221
    new-instance v2, Lcom/apple/android/music/collection/mediaapi/fragment/Z1;

    .line 222
    .line 223
    invoke-direct {v2, p0}, Lcom/apple/android/music/collection/mediaapi/fragment/Z1;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;)V

    .line 224
    .line 225
    .line 226
    invoke-virtual {p1, v2}, Landroidx/recyclerview/widget/RecyclerView;->i(Landroidx/recyclerview/widget/RecyclerView$r;)V

    .line 227
    .line 228
    .line 229
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->d:Lq8/tb;

    .line 230
    .line 231
    if-eqz p1, :cond_6

    .line 232
    .line 233
    new-instance v2, Lcom/apple/android/music/collection/mediaapi/fragment/G1;

    .line 234
    .line 235
    invoke-direct {v2, p0}, Lcom/apple/android/music/collection/mediaapi/fragment/G1;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;)V

    .line 236
    .line 237
    .line 238
    iget-object p1, p1, Lq8/tb;->b0:Lcom/google/android/material/appbar/AppBarLayout;

    .line 239
    .line 240
    invoke-virtual {p1, v2}, Lcom/google/android/material/appbar/AppBarLayout;->a(Lcom/google/android/material/appbar/AppBarLayout$g;)V

    .line 241
    .line 242
    .line 243
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->d:Lq8/tb;

    .line 244
    .line 245
    if-eqz p1, :cond_5

    .line 246
    .line 247
    iget-object p1, p1, Lq8/tb;->e0:Lq8/R1;

    .line 248
    .line 249
    iget-object v2, p1, Lq8/R1;->Z:Landroid/widget/ImageView;

    .line 250
    .line 251
    new-instance v3, Lcom/apple/android/music/collection/mediaapi/fragment/H1;

    .line 252
    .line 253
    invoke-direct {v3, p0, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/H1;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;Lq8/R1;)V

    .line 254
    .line 255
    .line 256
    invoke-virtual {v2, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 257
    .line 258
    .line 259
    new-instance v2, LX8/F;

    .line 260
    .line 261
    invoke-direct {v2, p0, v0, p1}, LX8/F;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 262
    .line 263
    .line 264
    iget-object p1, p1, Lq8/R1;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 265
    .line 266
    invoke-virtual {p1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 267
    .line 268
    .line 269
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->d:Lq8/tb;

    .line 270
    .line 271
    if-eqz p1, :cond_4

    .line 272
    .line 273
    iget-object p1, p1, Lq8/tb;->i0:Lq8/R1;

    .line 274
    .line 275
    iget-object v2, p1, Lq8/R1;->Z:Landroid/widget/ImageView;

    .line 276
    .line 277
    new-instance v3, Lcom/apple/android/music/collection/mediaapi/fragment/I1;

    .line 278
    .line 279
    invoke-direct {v3, p0, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/I1;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;Lq8/R1;)V

    .line 280
    .line 281
    .line 282
    invoke-virtual {v2, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 283
    .line 284
    .line 285
    new-instance v2, Lbb/d;

    .line 286
    .line 287
    invoke-direct {v2, p0, v0}, Lbb/d;-><init>(Ljava/lang/Object;I)V

    .line 288
    .line 289
    .line 290
    iget-object p1, p1, Lq8/R1;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 291
    .line 292
    invoke-virtual {p1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 293
    .line 294
    .line 295
    goto :goto_2

    .line 296
    :cond_4
    invoke-static {p3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 297
    .line 298
    .line 299
    throw p2

    .line 300
    :cond_5
    invoke-static {p3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 301
    .line 302
    .line 303
    throw p2

    .line 304
    :cond_6
    invoke-static {p3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 305
    .line 306
    .line 307
    throw p2

    .line 308
    :cond_7
    invoke-static {v4}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 309
    .line 310
    .line 311
    throw p2

    .line 312
    :cond_8
    invoke-static {v4}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 313
    .line 314
    .line 315
    throw p2

    .line 316
    :cond_9
    invoke-static {v4}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 317
    .line 318
    .line 319
    throw p2

    .line 320
    :cond_a
    invoke-static {v4}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 321
    .line 322
    .line 323
    throw p2

    .line 324
    :cond_b
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->e:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 325
    .line 326
    if-eqz p1, :cond_10

    .line 327
    .line 328
    new-instance v3, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 329
    .line 330
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 331
    .line 332
    .line 333
    invoke-direct {v3, v0}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(I)V

    .line 334
    .line 335
    .line 336
    invoke-virtual {p1, v3}, Lcom/airbnb/epoxy/EpoxyRecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$n;)V

    .line 337
    .line 338
    .line 339
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->d:Lq8/tb;

    .line 340
    .line 341
    if-eqz p1, :cond_f

    .line 342
    .line 343
    iget-object p1, p1, Lq8/tb;->b0:Lcom/google/android/material/appbar/AppBarLayout;

    .line 344
    .line 345
    const-string v0, "collapsingSearchAppBar"

    .line 346
    .line 347
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 348
    .line 349
    .line 350
    invoke-static {p1, v2}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->N1(Lcom/google/android/material/appbar/AppBarLayout;Z)V

    .line 351
    .line 352
    .line 353
    :goto_2
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->d:Lq8/tb;

    .line 354
    .line 355
    if-eqz p1, :cond_e

    .line 356
    .line 357
    new-instance p3, LG4/A;

    .line 358
    .line 359
    const/4 v0, 0x6

    .line 360
    invoke-direct {p3, v0}, LG4/A;-><init>(I)V

    .line 361
    .line 362
    .line 363
    sget-object v0, Lx2/E;->a:Ljava/util/WeakHashMap;

    .line 364
    .line 365
    iget-object p1, p1, Lq8/tb;->a0:Lcom/google/android/material/appbar/CollapsingToolbarLayout;

    .line 366
    .line 367
    invoke-static {p1, p3}, Lx2/E$d;->m(Landroid/view/View;Lx2/q;)V

    .line 368
    .line 369
    .line 370
    new-instance p1, Lcom/airbnb/epoxy/M;

    .line 371
    .line 372
    invoke-direct {p1}, Lcom/airbnb/epoxy/M;-><init>()V

    .line 373
    .line 374
    .line 375
    iget-object p3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->f:Lcom/apple/android/music/library/FastScroller;

    .line 376
    .line 377
    if-eqz p3, :cond_d

    .line 378
    .line 379
    invoke-virtual {p3}, Landroid/view/View;->bringToFront()V

    .line 380
    .line 381
    .line 382
    iget-object p3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->e:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 383
    .line 384
    if-eqz p3, :cond_c

    .line 385
    .line 386
    invoke-virtual {p1, p3}, Lcom/airbnb/epoxy/M;->a(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 387
    .line 388
    .line 389
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getParentFragmentManager()Landroidx/fragment/app/G;

    .line 390
    .line 391
    .line 392
    move-result-object p1

    .line 393
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 394
    .line 395
    .line 396
    move-result-object p2

    .line 397
    new-instance p3, LG8/v;

    .line 398
    .line 399
    invoke-direct {p3, p0}, LG8/v;-><init>(Ljava/lang/Object;)V

    .line 400
    .line 401
    .line 402
    const-string v0, "managecollabkey"

    .line 403
    .line 404
    invoke-virtual {p1, v0, p2, p3}, Landroidx/fragment/app/G;->h0(Ljava/lang/String;Landroidx/lifecycle/C;Landroidx/fragment/app/M;)V

    .line 405
    .line 406
    .line 407
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 408
    .line 409
    .line 410
    move-result-object p1

    .line 411
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getPlClonedMutableLiveData()Landroidx/lifecycle/H;

    .line 412
    .line 413
    .line 414
    move-result-object p1

    .line 415
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 416
    .line 417
    .line 418
    move-result-object p2

    .line 419
    new-instance p3, LD0/g;

    .line 420
    .line 421
    const/4 v0, 0x3

    .line 422
    invoke-direct {p3, p0, v0}, LD0/g;-><init>(Ljava/lang/Object;I)V

    .line 423
    .line 424
    .line 425
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$sam$androidx_lifecycle_Observer$0;

    .line 426
    .line 427
    invoke-direct {v0, p3}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 428
    .line 429
    .line 430
    invoke-virtual {p1, p2, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 431
    .line 432
    .line 433
    iget-object p0, p0, Lcom/apple/android/music/common/fragment/a;->rootView:Landroid/view/ViewGroup;

    .line 434
    .line 435
    return-object p0

    .line 436
    :cond_c
    invoke-static {v4}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 437
    .line 438
    .line 439
    throw p2

    .line 440
    :cond_d
    invoke-static {v1}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 441
    .line 442
    .line 443
    throw p2

    .line 444
    :cond_e
    invoke-static {p3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 445
    .line 446
    .line 447
    throw p2

    .line 448
    :cond_f
    invoke-static {p3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 449
    .line 450
    .line 451
    throw p2

    .line 452
    :cond_10
    invoke-static {v4}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 453
    .line 454
    .line 455
    throw p2

    .line 456
    :cond_11
    invoke-static {v4}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 457
    .line 458
    .line 459
    throw p2

    .line 460
    :cond_12
    invoke-static {v1}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 461
    .line 462
    .line 463
    throw p2

    .line 464
    :cond_13
    invoke-static {v4}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 465
    .line 466
    .line 467
    throw p2

    .line 468
    :cond_14
    invoke-static {v1}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 469
    .line 470
    .line 471
    throw p2

    .line 472
    :cond_15
    invoke-static {p3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 473
    .line 474
    .line 475
    throw p2

    .line 476
    :cond_16
    invoke-static {p3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 477
    .line 478
    .line 479
    throw p2

    .line 480
    :cond_17
    invoke-static {p3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 481
    .line 482
    .line 483
    throw p2

    .line 484
    :cond_18
    invoke-static {p3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 485
    .line 486
    .line 487
    throw p2
.end method

.method public final onDestroyView()V
    .locals 3

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onDestroyView()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->k:Z

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->F1()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iput-boolean v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->M:Z

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sget v1, Lm7/f;->k:I

    .line 18
    .line 19
    invoke-static {}, Lm7/f$a;->d()Lm7/f;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v0, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->updateColorScheme(Lm7/f;)V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->U:LHh/i;

    .line 27
    .line 28
    const/4 v1, 0x0

    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    invoke-virtual {v0}, LHh/i;->e()Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-nez v0, :cond_1

    .line 36
    .line 37
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->U:LHh/i;

    .line 38
    .line 39
    if-eqz v0, :cond_0

    .line 40
    .line 41
    invoke-static {v0}, LEh/b;->a(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 42
    .line 43
    .line 44
    :cond_0
    iput-object v1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->U:LHh/i;

    .line 45
    .line 46
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->x:Lb8/c;

    .line 47
    .line 48
    if-eqz v0, :cond_3

    .line 49
    .line 50
    iget-object v2, v0, Lb8/c;->b:Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;

    .line 51
    .line 52
    invoke-virtual {v2}, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->stop()V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0}, Lb8/c;->c()V

    .line 56
    .line 57
    .line 58
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->x:Lb8/c;

    .line 59
    .line 60
    if-eqz p0, :cond_2

    .line 61
    .line 62
    invoke-virtual {p0}, Lb8/c;->b()V

    .line 63
    .line 64
    .line 65
    return-void

    .line 66
    :cond_2
    const-string p0, "previewPlayer"

    .line 67
    .line 68
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    throw v1

    .line 72
    :cond_3
    return-void
.end method

.method public final onDownloadServiceProgressAvailableEvent(Lcom/apple/android/music/download/events/DownloadServiceProgressAvailableEvent;)V
    .locals 1

    .line 1
    const-string v0, "event"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Lcom/apple/android/music/common/fragment/a;->onDownloadServiceProgressAvailableEvent(Lcom/apple/android/music/download/events/DownloadServiceProgressAvailableEvent;)V

    .line 7
    .line 8
    .line 9
    :try_start_0
    invoke-virtual {p1}, Lcom/apple/android/music/download/events/DownloadServiceProgressAvailableEvent;->a()LDh/b;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->y1()Lcom/apple/android/music/collection/mediaapi/fragment/B;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/B;->c:Lcom/apple/android/music/collection/mediaapi/fragment/z;

    .line 20
    .line 21
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 22
    .line 23
    invoke-interface {p1, v0, p0}, LDh/b;->a(Ljava/io/Serializable;Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :catch_0
    move-exception p0

    .line 28
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    :cond_0
    return-void
.end method

.method public final onOptionsItemSelected(Landroid/view/MenuItem;)Z
    .locals 10
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    const-string v0, "item"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Landroid/view/MenuItem;->getItemId()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const-string v1, "playlistPageController"

    .line 11
    .line 12
    const/4 v2, 0x1

    .line 13
    const/4 v3, 0x0

    .line 14
    sparse-switch v0, :sswitch_data_0

    .line 15
    .line 16
    .line 17
    invoke-interface {p1}, Landroid/view/MenuItem;->isEnabled()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    invoke-interface {p1}, Landroid/view/MenuItem;->getItemId()I

    .line 34
    .line 35
    .line 36
    iget-object v4, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->g:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 37
    .line 38
    if-eqz v4, :cond_0

    .line 39
    .line 40
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 45
    .line 46
    .line 47
    move-result-object v5

    .line 48
    invoke-interface {p1}, Landroid/view/MenuItem;->getItemId()I

    .line 49
    .line 50
    .line 51
    move-result v6

    .line 52
    const/4 v8, 0x4

    .line 53
    const/4 v9, 0x0

    .line 54
    const/4 v7, 0x0

    .line 55
    invoke-static/range {v4 .. v9}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->onOptionSelectedToolbar$default(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/Playlist;ILjava/lang/Integer;ILjava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    return v2

    .line 59
    :cond_0
    invoke-static {v1}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    throw v3

    .line 63
    :cond_1
    invoke-super {p0, p1}, Landroidx/fragment/app/o;->onOptionsItemSelected(Landroid/view/MenuItem;)Z

    .line 64
    .line 65
    .line 66
    move-result p0

    .line 67
    return p0

    .line 68
    :sswitch_0
    invoke-interface {p1}, Landroid/view/MenuItem;->isEnabled()Z

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    if-eqz v0, :cond_5

    .line 73
    .line 74
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    if-eqz v0, :cond_5

    .line 83
    .line 84
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    if-eqz p1, :cond_2

    .line 93
    .line 94
    const/4 v0, 0x0

    .line 95
    invoke-virtual {p1, v3, v0}, Lcom/apple/android/music/mediaapi/models/Playlist;->toCollectionItemView(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    goto :goto_0

    .line 100
    :cond_2
    move-object p1, v3

    .line 101
    :goto_0
    if-eqz p1, :cond_4

    .line 102
    .line 103
    const v0, 0x7f1409af

    .line 104
    .line 105
    .line 106
    invoke-virtual {p0, v0}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    const-string v4, "getString(...)"

    .line 111
    .line 112
    invoke-static {v0, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    iget-object v4, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->g:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 116
    .line 117
    if-eqz v4, :cond_3

    .line 118
    .line 119
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 120
    .line 121
    .line 122
    move-result-object p0

    .line 123
    const-string v1, "requireContext(...)"

    .line 124
    .line 125
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    invoke-virtual {v4, p0, p1, v0}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->shareItem(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;)V

    .line 129
    .line 130
    .line 131
    goto :goto_1

    .line 132
    :cond_3
    invoke-static {v1}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 133
    .line 134
    .line 135
    throw v3

    .line 136
    :cond_4
    :goto_1
    return v2

    .line 137
    :cond_5
    invoke-super {p0, p1}, Landroidx/fragment/app/o;->onOptionsItemSelected(Landroid/view/MenuItem;)Z

    .line 138
    .line 139
    .line 140
    move-result p0

    .line 141
    return p0

    .line 142
    :sswitch_1
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->popUntilAddMusicFragment()V

    .line 143
    .line 144
    .line 145
    return v2

    .line 146
    :sswitch_2
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->I1()V

    .line 147
    .line 148
    .line 149
    invoke-super {p0, p1}, Landroidx/fragment/app/o;->onOptionsItemSelected(Landroid/view/MenuItem;)Z

    .line 150
    .line 151
    .line 152
    move-result p0

    .line 153
    return p0

    .line 154
    :sswitch_3
    invoke-super {p0, p1}, Landroidx/fragment/app/o;->onOptionsItemSelected(Landroid/view/MenuItem;)Z

    .line 155
    .line 156
    .line 157
    move-result p0

    .line 158
    return p0

    .line 159
    :sswitch_data_0
    .sparse-switch
        0x102002c -> :sswitch_3
        0x7f0a076f -> :sswitch_2
        0x7f0a0772 -> :sswitch_1
        0x7f0a09cb -> :sswitch_0
    .end sparse-switch
.end method

.method public final onPause()V
    .locals 0

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/o;->onPause()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->M1()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final onRemoveFromLibraryFailedMLEvent(Lcom/apple/android/music/medialibrary/events/RemoveFromLibraryFailedMLEvent;)V
    .locals 1

    .line 1
    const-string v0, "e"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->y1()Lcom/apple/android/music/collection/mediaapi/fragment/B;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/B;->e(Lcom/apple/android/music/medialibrary/events/RemoveFromLibraryFailedMLEvent;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final onRemoveFromLibrarySuccessMLEvent(Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;)V
    .locals 1

    .line 1
    const-string v0, "e"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->y1()Lcom/apple/android/music/collection/mediaapi/fragment/B;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/B;->f(Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final onRemoveItemFromPlaylistSuccessMLEvent(Lcom/apple/android/music/medialibrary/events/RemoveFromPlaylistSuccessMLEvent;)V
    .locals 3

    .line 1
    const-string v0, "event"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->y1()Lcom/apple/android/music/collection/mediaapi/fragment/B;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    iget-object v0, p1, LE9/b;->a:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/B;->a:Lcom/apple/android/music/common/BaseViewModel;

    .line 16
    .line 17
    invoke-interface {v1, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->getItemById(Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    const/4 v2, 0x1

    .line 24
    invoke-interface {v1, v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->setShouldSyncPlaylistToCloud(Z)V

    .line 25
    .line 26
    .line 27
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/B;->a:Lcom/apple/android/music/common/BaseViewModel;

    .line 28
    .line 29
    iget p1, p1, Lcom/apple/android/music/medialibrary/events/RemoveFromPlaylistSuccessMLEvent;->d:I

    .line 30
    .line 31
    const/4 v2, 0x0

    .line 32
    invoke-interface {p0, v0, p1, v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->removeItemFromEntities(Lcom/apple/android/music/mediaapi/models/MediaEntity;IZ)V

    .line 33
    .line 34
    .line 35
    invoke-interface {v1, v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->reloadData(Z)V

    .line 36
    .line 37
    .line 38
    invoke-interface {v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->invalidateOptionsMenu()V

    .line 39
    .line 40
    .line 41
    :cond_0
    return-void
.end method

.method public final onRemoveOfflineAvailableFailedMLEvent(Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction$RemoveOfflineAvailableFailedMLEvent;)V
    .locals 1

    .line 1
    const-string v0, "e"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->y1()Lcom/apple/android/music/collection/mediaapi/fragment/B;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/B;->g(Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction$RemoveOfflineAvailableFailedMLEvent;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final onRemoveOfflineAvailableSuccessMLEvent(Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;)V
    .locals 1

    .line 1
    const-string v0, "e"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->y1()Lcom/apple/android/music/collection/mediaapi/fragment/B;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/B;->h(Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final onResume()V
    .locals 5

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onResume()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    const-string v1, "repo_cache_reload"

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    :goto_0
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->L1()V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->invalidateOptionsMenu()V

    .line 28
    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    if-eqz v0, :cond_2

    .line 40
    .line 41
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    if-eqz v0, :cond_2

    .line 46
    .line 47
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getActionButtonState()I

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    const/4 v1, 0x2

    .line 52
    if-ne v0, v1, :cond_2

    .line 53
    .line 54
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->L1()V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->invalidateOptionsMenu()V

    .line 62
    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->J1()V

    .line 66
    .line 67
    .line 68
    :goto_1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    if-eqz v0, :cond_3

    .line 73
    .line 74
    new-instance v1, Lcom/apple/android/music/common/activity/c;

    .line 75
    .line 76
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    const-string v3, "getViewLifecycleOwner(...)"

    .line 81
    .line 82
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    new-instance v3, LSb/p5;

    .line 86
    .line 87
    const/4 v4, 0x1

    .line 88
    invoke-direct {v3, p0, v4}, LSb/p5;-><init>(Ljava/lang/Object;I)V

    .line 89
    .line 90
    .line 91
    invoke-direct {v1, v2, v0, v3}, Lcom/apple/android/music/common/activity/c;-><init>(Landroidx/lifecycle/C;Landroidx/fragment/app/t;Loi/l;)V

    .line 92
    .line 93
    .line 94
    :cond_3
    return-void
.end method

.method public final onSaveInstanceState(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    const-string v0, "outState"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onSaveInstanceState(Landroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {v0}, Landroid/app/Activity;->isChangingConfigurations()Z

    .line 16
    .line 17
    .line 18
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getView()Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    const-string v1, "IS_IN_SEARCH_FILTER_MODE"

    .line 23
    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->F1()Z

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->F1()Z

    .line 30
    .line 31
    .line 32
    move-result p0

    .line 33
    invoke-virtual {p1, v1, p0}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :cond_1
    iget-boolean p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->M:Z

    .line 38
    .line 39
    if-eqz p0, :cond_2

    .line 40
    .line 41
    invoke-virtual {p1, v1, p0}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 42
    .line 43
    .line 44
    :cond_2
    return-void
.end method

.method public final onSetOfflineAvailableSuccessMLEvent(Lcom/apple/android/music/medialibrary/events/SetOfflineAvailableSuccessMLEvent;)V
    .locals 1

    .line 1
    const-string v0, "e"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->y1()Lcom/apple/android/music/collection/mediaapi/fragment/B;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/B;->a:Lcom/apple/android/music/common/BaseViewModel;

    .line 11
    .line 12
    iget-object p1, p1, LE9/b;->a:Ljava/lang/String;

    .line 13
    .line 14
    invoke-interface {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->isCurrentCollection(Ljava/lang/String;)Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    if-eqz p1, :cond_0

    .line 19
    .line 20
    const/4 p1, 0x0

    .line 21
    invoke-interface {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->reloadData(Z)V

    .line 22
    .line 23
    .line 24
    invoke-interface {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->invalidateOptionsMenu()V

    .line 25
    .line 26
    .line 27
    :cond_0
    return-void
.end method

.method public final onStart()V
    .locals 3

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/fragment/a;->onStart()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->y1()Lcom/apple/android/music/collection/mediaapi/fragment/B;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iget-object v0, v0, Lcom/apple/android/music/collection/mediaapi/fragment/B;->c:Lcom/apple/android/music/collection/mediaapi/fragment/z;

    .line 9
    .line 10
    invoke-static {v0}, Lcom/apple/android/music/download/controller/a;->q(Lt8/c;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->E1()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_3

    .line 18
    .line 19
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->f:Lcom/apple/android/music/library/FastScroller;

    .line 20
    .line 21
    const/4 v1, 0x0

    .line 22
    const-string v2, "fastScroller"

    .line 23
    .line 24
    if-eqz v0, :cond_2

    .line 25
    .line 26
    invoke-virtual {v0}, Lcom/apple/android/music/library/FastScroller;->getScrollListener()Lcom/apple/android/music/library/FastScroller$d;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    if-eqz v0, :cond_3

    .line 31
    .line 32
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->e:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 33
    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->f:Lcom/apple/android/music/library/FastScroller;

    .line 37
    .line 38
    if-eqz p0, :cond_0

    .line 39
    .line 40
    invoke-virtual {p0}, Lcom/apple/android/music/library/FastScroller;->getScrollListener()Lcom/apple/android/music/library/FastScroller$d;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0, p0}, Landroidx/recyclerview/widget/RecyclerView;->j(Landroidx/recyclerview/widget/RecyclerView$s;)V

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :cond_0
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    throw v1

    .line 55
    :cond_1
    const-string p0, "recyclerView"

    .line 56
    .line 57
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    throw v1

    .line 61
    :cond_2
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    throw v1

    .line 65
    :cond_3
    return-void
.end method

.method public final onStop()V
    .locals 4

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onStop()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->y1()Lcom/apple/android/music/collection/mediaapi/fragment/B;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iget-object v0, v0, Lcom/apple/android/music/collection/mediaapi/fragment/B;->c:Lcom/apple/android/music/collection/mediaapi/fragment/z;

    .line 9
    .line 10
    invoke-static {v0}, Lcom/apple/android/music/download/controller/a;->u(Lt8/c;)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->metricsPageRenderEvent:Lcom/apple/android/music/figarometrics/events/PageRenderEvent;

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    sget-object v1, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->collectData()V

    .line 20
    .line 21
    .line 22
    invoke-static {}, Lcom/apple/android/music/metrics/f;->f()Lcom/apple/android/music/metrics/f;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v1, v0}, LN8/j;->d(Lcom/apple/android/music/figarometrics/events/Event;)V

    .line 27
    .line 28
    .line 29
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->E1()Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    const/4 v1, 0x0

    .line 34
    if-eqz v0, :cond_4

    .line 35
    .line 36
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->f:Lcom/apple/android/music/library/FastScroller;

    .line 37
    .line 38
    const-string v2, "fastScroller"

    .line 39
    .line 40
    if-eqz v0, :cond_3

    .line 41
    .line 42
    invoke-virtual {v0}, Lcom/apple/android/music/library/FastScroller;->getScrollListener()Lcom/apple/android/music/library/FastScroller$d;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    if-eqz v0, :cond_4

    .line 47
    .line 48
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->e:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 49
    .line 50
    if-eqz v0, :cond_2

    .line 51
    .line 52
    iget-object v3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->f:Lcom/apple/android/music/library/FastScroller;

    .line 53
    .line 54
    if-eqz v3, :cond_1

    .line 55
    .line 56
    invoke-virtual {v3}, Lcom/apple/android/music/library/FastScroller;->getScrollListener()Lcom/apple/android/music/library/FastScroller$d;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v0, v2}, Landroidx/recyclerview/widget/RecyclerView;->l0(Landroidx/recyclerview/widget/RecyclerView$s;)V

    .line 64
    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_1
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    throw v1

    .line 71
    :cond_2
    const-string p0, "recyclerView"

    .line 72
    .line 73
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    throw v1

    .line 77
    :cond_3
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    throw v1

    .line 81
    :cond_4
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->syncPlaylistToCloud()V

    .line 86
    .line 87
    .line 88
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->d:Lq8/tb;

    .line 89
    .line 90
    const-string v2, "mBinding"

    .line 91
    .line 92
    if-eqz v0, :cond_6

    .line 93
    .line 94
    iget-object v0, v0, Lq8/tb;->e0:Lq8/R1;

    .line 95
    .line 96
    iget-object v0, v0, Lq8/R1;->b0:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 97
    .line 98
    invoke-virtual {v0}, Landroidx/appcompat/widget/SearchView;->clearFocus()V

    .line 99
    .line 100
    .line 101
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->d:Lq8/tb;

    .line 102
    .line 103
    if-eqz p0, :cond_5

    .line 104
    .line 105
    iget-object p0, p0, Lq8/tb;->i0:Lq8/R1;

    .line 106
    .line 107
    iget-object p0, p0, Lq8/R1;->b0:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 108
    .line 109
    invoke-virtual {p0}, Landroidx/appcompat/widget/SearchView;->clearFocus()V

    .line 110
    .line 111
    .line 112
    return-void

    .line 113
    :cond_5
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    throw v1

    .line 117
    :cond_6
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    throw v1
.end method

.method public final onTitleViewScrolled(IF)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->titleScrollCallback:Lcom/apple/android/music/common/I0$b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1, p2}, Lcom/apple/android/music/common/I0$b;->onTitleViewScrolled(IF)V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->d:Lq8/tb;

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    const-string v1, "mBinding"

    .line 12
    .line 13
    if-eqz p1, :cond_a

    .line 14
    .line 15
    iget-object p1, p1, Lq8/tb;->i0:Lq8/R1;

    .line 16
    .line 17
    iget-object p1, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 18
    .line 19
    const-string v2, "getRoot(...)"

    .line 20
    .line 21
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->d:Lq8/tb;

    .line 25
    .line 26
    if-eqz v2, :cond_9

    .line 27
    .line 28
    iget-object v1, v2, Lq8/tb;->i0:Lq8/R1;

    .line 29
    .line 30
    iget-object v1, v1, Lq8/R1;->X:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 31
    .line 32
    const-string v2, "collectionSearchViewContent"

    .line 33
    .line 34
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    const/4 v2, 0x1

    .line 42
    const/4 v3, 0x0

    .line 43
    if-nez p1, :cond_3

    .line 44
    .line 45
    const/4 p1, 0x0

    .line 46
    cmpl-float v4, p2, p1

    .line 47
    .line 48
    if-lez v4, :cond_3

    .line 49
    .line 50
    invoke-virtual {v1}, Landroid/view/View;->getTranslationY()F

    .line 51
    .line 52
    .line 53
    move-result v4

    .line 54
    cmpg-float p1, v4, p1

    .line 55
    .line 56
    if-nez p1, :cond_3

    .line 57
    .line 58
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->L:Landroid/animation/ObjectAnimator;

    .line 59
    .line 60
    if-eqz p1, :cond_1

    .line 61
    .line 62
    invoke-virtual {p1}, Landroid/animation/Animator;->isStarted()Z

    .line 63
    .line 64
    .line 65
    move-result p1

    .line 66
    if-ne p1, v2, :cond_1

    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->F1()Z

    .line 70
    .line 71
    .line 72
    move-result p1

    .line 73
    if-nez p1, :cond_3

    .line 74
    .line 75
    const p1, 0x7f0a0884

    .line 76
    .line 77
    .line 78
    invoke-virtual {v1, p1}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    instance-of v1, p1, Ljava/lang/Integer;

    .line 83
    .line 84
    if-eqz v1, :cond_2

    .line 85
    .line 86
    check-cast p1, Ljava/lang/Integer;

    .line 87
    .line 88
    goto :goto_0

    .line 89
    :cond_2
    move-object p1, v0

    .line 90
    :goto_0
    if-eqz p1, :cond_3

    .line 91
    .line 92
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 93
    .line 94
    .line 95
    move-result p1

    .line 96
    invoke-virtual {p0, p1, v3}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->u1(IZ)Landroid/animation/ObjectAnimator;

    .line 97
    .line 98
    .line 99
    :cond_3
    :goto_1
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->E1()Z

    .line 100
    .line 101
    .line 102
    move-result p1

    .line 103
    if-eqz p1, :cond_8

    .line 104
    .line 105
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->f:Lcom/apple/android/music/library/FastScroller;

    .line 106
    .line 107
    const-string v1, "fastScroller"

    .line 108
    .line 109
    if-eqz p1, :cond_7

    .line 110
    .line 111
    const/high16 v4, 0x3f800000    # 1.0f

    .line 112
    .line 113
    cmpl-float p2, p2, v4

    .line 114
    .line 115
    if-ltz p2, :cond_4

    .line 116
    .line 117
    goto :goto_2

    .line 118
    :cond_4
    move v2, v3

    .line 119
    :goto_2
    invoke-virtual {p1, v2}, Landroid/view/View;->setActivated(Z)V

    .line 120
    .line 121
    .line 122
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->f:Lcom/apple/android/music/library/FastScroller;

    .line 123
    .line 124
    if-eqz p0, :cond_6

    .line 125
    .line 126
    if-ltz p2, :cond_5

    .line 127
    .line 128
    goto :goto_3

    .line 129
    :cond_5
    const/16 v3, 0x8

    .line 130
    .line 131
    :goto_3
    invoke-virtual {p0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 132
    .line 133
    .line 134
    return-void

    .line 135
    :cond_6
    invoke-static {v1}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 136
    .line 137
    .line 138
    throw v0

    .line 139
    :cond_7
    invoke-static {v1}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    throw v0

    .line 143
    :cond_8
    return-void

    .line 144
    :cond_9
    invoke-static {v1}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 145
    .line 146
    .line 147
    throw v0

    .line 148
    :cond_a
    invoke-static {v1}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 149
    .line 150
    .line 151
    throw v0
.end method

.method public final onUndoRemoveFromLibraryEvent(Lcom/apple/android/music/medialibrary/events/UndoRemoveFromLibraryEvent;)V
    .locals 1

    .line 1
    const-string v0, "event"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->y1()Lcom/apple/android/music/collection/mediaapi/fragment/B;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/B;->i(Lcom/apple/android/music/medialibrary/events/UndoRemoveFromLibraryEvent;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 2

    .line 1
    const-string v0, "view"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2}, Lcom/apple/android/music/common/BaseActivityFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    invoke-static {}, Lja/T0;->c()Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    if-nez p1, :cond_1

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getMainViewModel()Lcom/apple/android/music/common/MainActivityViewModel;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {p1}, Lcom/apple/android/music/common/SystemBarsAwareViewModel;->getLiveStatusBarHeight()Landroidx/lifecycle/MutableLiveData;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    new-instance v0, LO/g1;

    .line 28
    .line 29
    const/4 v1, 0x3

    .line 30
    invoke-direct {v0, p0, v1}, LO/g1;-><init>(Ljava/lang/Object;I)V

    .line 31
    .line 32
    .line 33
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$sam$androidx_lifecycle_Observer$0;

    .line 34
    .line 35
    invoke-direct {v1, v0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p1, p2, v1}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 39
    .line 40
    .line 41
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->d:Lq8/tb;

    .line 42
    .line 43
    if-eqz p1, :cond_0

    .line 44
    .line 45
    iget-object p1, p1, Lq8/tb;->Z:Lq8/T0;

    .line 46
    .line 47
    iget-object p1, p1, Lq8/T0;->Y:Landroid/widget/ImageView;

    .line 48
    .line 49
    new-instance p2, LWa/c;

    .line 50
    .line 51
    const/4 v0, 0x1

    .line 52
    invoke-direct {p2, p0, v0}, LWa/c;-><init>(Ljava/lang/Object;I)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 56
    .line 57
    .line 58
    return-void

    .line 59
    :cond_0
    const-string p0, "mBinding"

    .line 60
    .line 61
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    const/4 p0, 0x0

    .line 65
    throw p0

    .line 66
    :cond_1
    return-void
.end method

.method public final refreshAdapter(I)V
    .locals 0

    .line 1
    if-gez p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getSelectedItemIds()Ljava/util/Set;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-interface {p1}, Ljava/util/Set;->clear()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->L1()V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public final refreshViews()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->J1()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final reload()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->initLoadContent()Z

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->L1()V

    .line 5
    .line 6
    .line 7
    return-void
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
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->L1()V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    if-eqz p0, :cond_0

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/Playlist;->isFavoritePlaylist()Z

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    const/4 v0, 0x1

    .line 24
    if-ne p0, v0, :cond_0

    .line 25
    .line 26
    iget p0, p1, Lcom/apple/android/music/common/v0;->b:I

    .line 27
    .line 28
    if-ne p0, v0, :cond_0

    .line 29
    .line 30
    sget-object p0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 31
    .line 32
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->c()Lcom/apple/android/music/AppleMusicApplication;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    sget-object p1, Lcom/apple/android/medialibrary/library/MediaLibrary$g;->UserInitiatedPoll:Lcom/apple/android/medialibrary/library/MediaLibrary$g;

    .line 37
    .line 38
    const/4 v0, 0x0

    .line 39
    invoke-virtual {p0, p1, v0, v0}, Lcom/apple/android/music/AppleMusicApplication;->l(Lcom/apple/android/medialibrary/library/MediaLibrary$g;LDh/e;LDh/e;)V

    .line 40
    .line 41
    .line 42
    :cond_0
    return-void
.end method

.method public final reloadViews()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->L1()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final startAddMusicMode()V
    .locals 7

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->syncPlaylistToCloud()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->M1()V

    .line 9
    .line 10
    .line 11
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 12
    .line 13
    const-class v1, Lcom/apple/android/music/common/ActivityViewModel;

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$r;

    .line 20
    .line 21
    invoke-direct {v1, p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$r;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;)V

    .line 22
    .line 23
    .line 24
    new-instance v2, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$s;

    .line 25
    .line 26
    invoke-direct {v2, p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$s;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;)V

    .line 27
    .line 28
    .line 29
    new-instance v3, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$t;

    .line 30
    .line 31
    invoke-direct {v3, p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$t;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;)V

    .line 32
    .line 33
    .line 34
    invoke-static {p0, v0, v1, v2, v3}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-virtual {v0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    check-cast v0, Lcom/apple/android/music/common/ActivityViewModel;

    .line 43
    .line 44
    invoke-virtual {v0}, Lcom/apple/android/music/common/ActivityViewModel;->initializeSubsessionTrackCount()V

    .line 45
    .line 46
    .line 47
    const/4 v0, 0x1

    .line 48
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/BaseActivityFragment;->setAddMusicMode(Z)V

    .line 49
    .line 50
    .line 51
    new-instance v3, Landroid/os/Bundle;

    .line 52
    .line 53
    invoke-direct {v3}, Landroid/os/Bundle;-><init>()V

    .line 54
    .line 55
    .line 56
    invoke-static {v3}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt;->b(Landroid/os/Bundle;)V

    .line 57
    .line 58
    .line 59
    const-string v1, "intent_start_navigation_tab"

    .line 60
    .line 61
    const v2, 0x7f0a0b03

    .line 62
    .line 63
    .line 64
    invoke-virtual {v3, v1, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    const-string v2, "intent_key_edit_playlist_item_id"

    .line 76
    .line 77
    if-eqz v1, :cond_0

    .line 78
    .line 79
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    if-eqz v1, :cond_0

    .line 88
    .line 89
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    if-eqz v1, :cond_0

    .line 94
    .line 95
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getInMyLibrary()Z

    .line 96
    .line 97
    .line 98
    move-result v1

    .line 99
    if-ne v1, v0, :cond_0

    .line 100
    .line 101
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    if-eqz v1, :cond_1

    .line 110
    .line 111
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 112
    .line 113
    .line 114
    move-result-object v1

    .line 115
    if-eqz v1, :cond_1

    .line 116
    .line 117
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getPersistentId()J

    .line 118
    .line 119
    .line 120
    move-result-wide v4

    .line 121
    invoke-virtual {v3, v2, v4, v5}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 122
    .line 123
    .line 124
    goto :goto_0

    .line 125
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 126
    .line 127
    .line 128
    move-result-object v1

    .line 129
    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getPersistentId()Ljava/lang/Long;

    .line 130
    .line 131
    .line 132
    move-result-object v1

    .line 133
    if-eqz v1, :cond_1

    .line 134
    .line 135
    invoke-virtual {v1}, Ljava/lang/Number;->longValue()J

    .line 136
    .line 137
    .line 138
    move-result-wide v4

    .line 139
    invoke-virtual {v3, v2, v4, v5}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 140
    .line 141
    .line 142
    :cond_1
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 143
    .line 144
    .line 145
    move-result-object v1

    .line 146
    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getSuggestionsDataImpressions()Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;

    .line 147
    .line 148
    .line 149
    move-result-object v1

    .line 150
    const-string v2, "intent_key_suggested_tracks_impressions"

    .line 151
    .line 152
    invoke-virtual {v3, v2, v1}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 153
    .line 154
    .line 155
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 156
    .line 157
    .line 158
    move-result-object v1

    .line 159
    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 160
    .line 161
    .line 162
    move-result-object v1

    .line 163
    if-eqz v1, :cond_4

    .line 164
    .line 165
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 166
    .line 167
    .line 168
    move-result-object v1

    .line 169
    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 170
    .line 171
    .line 172
    move-result-object v1

    .line 173
    const/4 v2, 0x0

    .line 174
    const/4 v4, 0x0

    .line 175
    if-eqz v1, :cond_2

    .line 176
    .line 177
    invoke-virtual {v1, v2, v4}, Lcom/apple/android/music/mediaapi/models/Playlist;->toCollectionItemView(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;

    .line 178
    .line 179
    .line 180
    move-result-object v2

    .line 181
    :cond_2
    const-string v1, "intent_key_edit_playlist_item"

    .line 182
    .line 183
    invoke-virtual {v3, v1, v2}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 184
    .line 185
    .line 186
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 187
    .line 188
    .line 189
    move-result-object v1

    .line 190
    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 191
    .line 192
    .line 193
    move-result-object v1

    .line 194
    if-eqz v1, :cond_3

    .line 195
    .line 196
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/Playlist;->isCollaborated()Z

    .line 197
    .line 198
    .line 199
    move-result v1

    .line 200
    if-ne v1, v0, :cond_3

    .line 201
    .line 202
    goto :goto_1

    .line 203
    :cond_3
    move v0, v4

    .line 204
    :goto_1
    const-string v1, "intent_key_is_editing_collaboration_playlist"

    .line 205
    .line 206
    invoke-virtual {v3, v1, v0}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 207
    .line 208
    .line 209
    :cond_4
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 210
    .line 211
    .line 212
    move-result-object v0

    .line 213
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getPlaylistSession()LJ9/a;

    .line 214
    .line 215
    .line 216
    move-result-object v0

    .line 217
    if-eqz v0, :cond_5

    .line 218
    .line 219
    invoke-interface {v0}, LJ9/a;->numOfItems()I

    .line 220
    .line 221
    .line 222
    move-result v0

    .line 223
    const-string v1, "intent_key_playlist_track_count"

    .line 224
    .line 225
    invoke-virtual {v3, v1, v0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 226
    .line 227
    .line 228
    :cond_5
    invoke-static {p0}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 229
    .line 230
    .line 231
    move-result-object v1

    .line 232
    const/4 v4, 0x0

    .line 233
    const/4 v5, 0x0

    .line 234
    const v2, 0x7f0a0057

    .line 235
    .line 236
    .line 237
    const/16 v6, 0xc

    .line 238
    .line 239
    invoke-static/range {v1 .. v6}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 240
    .line 241
    .line 242
    return-void
.end method

.method public final u1(IZ)Landroid/animation/ObjectAnimator;
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x2

    .line 4
    iget-object v3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->d:Lq8/tb;

    .line 5
    .line 6
    const-string v4, "mBinding"

    .line 7
    .line 8
    const/4 v5, 0x0

    .line 9
    if-eqz v3, :cond_3

    .line 10
    .line 11
    iget-object v3, v3, Lq8/tb;->i0:Lq8/R1;

    .line 12
    .line 13
    iget-object v3, v3, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 14
    .line 15
    const-string v6, "getRoot(...)"

    .line 16
    .line 17
    invoke-static {v3, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    iget-object v6, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->d:Lq8/tb;

    .line 21
    .line 22
    if-eqz v6, :cond_2

    .line 23
    .line 24
    iget-object v4, v6, Lq8/tb;->i0:Lq8/R1;

    .line 25
    .line 26
    iget-object v4, v4, Lq8/R1;->X:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 27
    .line 28
    const-string v6, "collectionSearchViewContent"

    .line 29
    .line 30
    invoke-static {v4, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    const/4 v6, 0x0

    .line 34
    if-eqz p2, :cond_0

    .line 35
    .line 36
    iget-boolean p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->y:Z

    .line 37
    .line 38
    if-eqz p2, :cond_0

    .line 39
    .line 40
    sget-object p2, Landroid/view/View;->TRANSLATION_Y:Landroid/util/Property;

    .line 41
    .line 42
    int-to-float p1, p1

    .line 43
    neg-float p1, p1

    .line 44
    new-array v2, v2, [F

    .line 45
    .line 46
    aput p1, v2, v1

    .line 47
    .line 48
    aput v6, v2, v0

    .line 49
    .line 50
    invoke-static {v4, p2, v2}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    .line 51
    .line 52
    .line 53
    move-result-object v5

    .line 54
    const-wide/16 p1, 0xfa

    .line 55
    .line 56
    invoke-virtual {v5, p1, p2}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 57
    .line 58
    .line 59
    new-instance p1, Landroid/view/animation/DecelerateInterpolator;

    .line 60
    .line 61
    invoke-direct {p1}, Landroid/view/animation/DecelerateInterpolator;-><init>()V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v5, p1}, Landroid/animation/Animator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 65
    .line 66
    .line 67
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/fragment/M1;

    .line 68
    .line 69
    invoke-direct {p1, v3, p0}, Lcom/apple/android/music/collection/mediaapi/fragment/M1;-><init>(Landroid/view/View;Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v5, p1}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {v5}, Landroid/animation/ObjectAnimator;->start()V

    .line 76
    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_0
    invoke-virtual {v3}, Landroid/view/View;->getVisibility()I

    .line 80
    .line 81
    .line 82
    move-result p2

    .line 83
    if-nez p2, :cond_1

    .line 84
    .line 85
    sget-object p2, Landroid/view/View;->TRANSLATION_Y:Landroid/util/Property;

    .line 86
    .line 87
    int-to-float p1, p1

    .line 88
    neg-float p1, p1

    .line 89
    new-array v2, v2, [F

    .line 90
    .line 91
    aput v6, v2, v1

    .line 92
    .line 93
    aput p1, v2, v0

    .line 94
    .line 95
    invoke-static {v4, p2, v2}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    .line 96
    .line 97
    .line 98
    move-result-object v5

    .line 99
    const-wide/16 p1, 0x96

    .line 100
    .line 101
    invoke-virtual {v5, p1, p2}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 102
    .line 103
    .line 104
    new-instance p1, Landroid/view/animation/AccelerateInterpolator;

    .line 105
    .line 106
    invoke-direct {p1}, Landroid/view/animation/AccelerateInterpolator;-><init>()V

    .line 107
    .line 108
    .line 109
    invoke-virtual {v5, p1}, Landroid/animation/Animator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 110
    .line 111
    .line 112
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/fragment/N1;

    .line 113
    .line 114
    invoke-direct {p1, v3, p0}, Lcom/apple/android/music/collection/mediaapi/fragment/N1;-><init>(Landroid/view/View;Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {v5, p1}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {v5}, Landroid/animation/ObjectAnimator;->start()V

    .line 121
    .line 122
    .line 123
    :cond_1
    :goto_0
    iput-object v5, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->L:Landroid/animation/ObjectAnimator;

    .line 124
    .line 125
    return-object v5

    .line 126
    :cond_2
    invoke-static {v4}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    throw v5

    .line 130
    :cond_3
    invoke-static {v4}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    throw v5
.end method

.method public final uncheckCheckboxItemAtPosition(Ljava/lang/String;I)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->isAddMusicMode()Z

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->isAddMusicMode()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_3

    .line 9
    .line 10
    const/4 v0, -0x1

    .line 11
    if-eq p2, v0, :cond_3

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0, p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getItemAtPos(I)Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    if-eqz v0, :cond_3

    .line 22
    .line 23
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-static {v1, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    if-eqz p1, :cond_3

    .line 32
    .line 33
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->g:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 34
    .line 35
    const/4 v1, 0x0

    .line 36
    const-string v2, "playlistPageController"

    .line 37
    .line 38
    if-eqz p1, :cond_2

    .line 39
    .line 40
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->getPlaylist()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    if-eqz p1, :cond_3

    .line 45
    .line 46
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->g:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 47
    .line 48
    if-eqz p1, :cond_1

    .line 49
    .line 50
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->getPlaylist()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    if-eqz p1, :cond_3

    .line 55
    .line 56
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->h:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$e;

    .line 57
    .line 58
    if-eqz p0, :cond_0

    .line 59
    .line 60
    invoke-virtual {p0, v0, p1, p2}, Lo7/B;->a(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 61
    .line 62
    .line 63
    return-void

    .line 64
    :cond_0
    const-string p0, "playlistCallback"

    .line 65
    .line 66
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    throw v1

    .line 70
    :cond_1
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    throw v1

    .line 74
    :cond_2
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    throw v1

    .line 78
    :cond_3
    return-void
.end method

.method public final updatePlaybackState(I)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->updatePlaybackState(I)V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    if-ne p1, v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->isPreviewPlaybackInProgress()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getItemPreviewed()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->h:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$e;

    .line 28
    .line 29
    if-eqz v1, :cond_0

    .line 30
    .line 31
    invoke-virtual {v1, v0}, Lo7/B;->k(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    const-string p0, "playlistCallback"

    .line 36
    .line 37
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    const/4 p0, 0x0

    .line 41
    throw p0

    .line 42
    :cond_1
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getPlaybackStoreId()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    invoke-virtual {v0, v1, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->updatePlaybackItemState(Ljava/lang/String;I)Z

    .line 55
    .line 56
    .line 57
    move-result p1

    .line 58
    if-eqz p1, :cond_2

    .line 59
    .line 60
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->J1()V

    .line 61
    .line 62
    .line 63
    :cond_2
    return-void
.end method

.method public final updatePlaybackTrack(Ljava/lang/String;J)V
    .locals 3

    .line 1
    if-eqz p1, :cond_4

    .line 2
    .line 3
    invoke-static {p1}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    long-to-int v0, p2

    .line 11
    const/4 v1, -0x1

    .line 12
    if-ne v0, v1, :cond_1

    .line 13
    .line 14
    return-void

    .line 15
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getCurrentPlaybackId()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getPlaybackStoreId()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-nez v0, :cond_3

    .line 32
    .line 33
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getCurrentPlaybackState()I

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getPlaybackStoreId()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    const/4 v2, 0x2

    .line 49
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->updatePlaybackItemState(Ljava/lang/String;I)Z

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getCurrentPlaybackId()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    invoke-virtual {v1, v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->setPlaybackStoreId(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getCurrentPlaybackState()I

    .line 69
    .line 70
    .line 71
    move-result v2

    .line 72
    invoke-virtual {v1, p1, v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->updatePlaybackItemState(Ljava/lang/String;I)Z

    .line 73
    .line 74
    .line 75
    move-result v1

    .line 76
    if-nez v1, :cond_2

    .line 77
    .line 78
    if-eqz v0, :cond_3

    .line 79
    .line 80
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->J1()V

    .line 81
    .line 82
    .line 83
    :cond_3
    invoke-super {p0, p1, p2, p3}, Lcom/apple/android/music/common/BaseActivityFragment;->updatePlaybackTrack(Ljava/lang/String;J)V

    .line 84
    .line 85
    .line 86
    :cond_4
    :goto_0
    return-void
.end method

.method public final v1(Lm7/f;Z)V
    .locals 6

    .line 1
    invoke-virtual {p1}, Lm7/c;->a()Lm7/d;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->isAddMusicMode()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_c

    .line 10
    .line 11
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->d:Lq8/tb;

    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    const-string v3, "mBinding"

    .line 15
    .line 16
    if-eqz v1, :cond_b

    .line 17
    .line 18
    iget-object v1, v1, Lq8/tb;->f0:Landroidx/coordinatorlayout/widget/CoordinatorLayout;

    .line 19
    .line 20
    invoke-virtual {v1}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    instance-of v4, v1, Landroid/graphics/drawable/ColorDrawable;

    .line 25
    .line 26
    if-eqz v4, :cond_0

    .line 27
    .line 28
    check-cast v1, Landroid/graphics/drawable/ColorDrawable;

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    move-object v1, v2

    .line 32
    :goto_0
    if-eqz v1, :cond_1

    .line 33
    .line 34
    invoke-virtual {v1}, Landroid/graphics/drawable/ColorDrawable;->getColor()I

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    const v4, 0x7f060031

    .line 44
    .line 45
    .line 46
    invoke-virtual {v1, v4}, Landroid/content/Context;->getColor(I)I

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    :goto_1
    invoke-virtual {p1}, Lm7/f;->b()I

    .line 51
    .line 52
    .line 53
    move-result v4

    .line 54
    if-ne v1, v4, :cond_2

    .line 55
    .line 56
    sget v4, Lm7/f;->k:I

    .line 57
    .line 58
    invoke-static {}, Lm7/f$a;->d()Lm7/f;

    .line 59
    .line 60
    .line 61
    move-result-object v4

    .line 62
    invoke-virtual {v4}, Lm7/f;->b()I

    .line 63
    .line 64
    .line 65
    move-result v4

    .line 66
    if-ne v1, v4, :cond_5

    .line 67
    .line 68
    :cond_2
    if-eqz p2, :cond_4

    .line 69
    .line 70
    sget-object p2, Lm7/c;->g:Lm7/c$a;

    .line 71
    .line 72
    iget-object v4, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->d:Lq8/tb;

    .line 73
    .line 74
    if-eqz v4, :cond_3

    .line 75
    .line 76
    iget-object v4, v4, Lq8/tb;->f0:Landroidx/coordinatorlayout/widget/CoordinatorLayout;

    .line 77
    .line 78
    const-string v5, "playlistFragmentContainer"

    .line 79
    .line 80
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {p1}, Lm7/f;->b()I

    .line 84
    .line 85
    .line 86
    move-result v5

    .line 87
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 88
    .line 89
    .line 90
    invoke-static {v4, v1, v5}, Lm7/c$a;->a(Landroid/view/View;II)Landroid/animation/ValueAnimator;

    .line 91
    .line 92
    .line 93
    move-result-object p2

    .line 94
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$c;

    .line 95
    .line 96
    invoke-direct {v1, p0, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$c;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;Lm7/f;)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {p2, v1}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 100
    .line 101
    .line 102
    goto :goto_2

    .line 103
    :cond_3
    invoke-static {v3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    throw v2

    .line 107
    :cond_4
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->d:Lq8/tb;

    .line 108
    .line 109
    if-eqz p2, :cond_a

    .line 110
    .line 111
    iget-object p2, p2, Lq8/tb;->f0:Landroidx/coordinatorlayout/widget/CoordinatorLayout;

    .line 112
    .line 113
    invoke-virtual {p1}, Lm7/f;->b()I

    .line 114
    .line 115
    .line 116
    move-result v1

    .line 117
    invoke-virtual {p2, v1}, Landroid/view/View;->setBackgroundColor(I)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getFloatingElementsViewModel()Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 121
    .line 122
    .line 123
    move-result-object p2

    .line 124
    invoke-virtual {p2, p1}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->propagate(Lm7/c;)V

    .line 125
    .line 126
    .line 127
    :cond_5
    :goto_2
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->e:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 128
    .line 129
    if-eqz p2, :cond_9

    .line 130
    .line 131
    const/4 v1, 0x0

    .line 132
    invoke-virtual {p2, v1}, Landroid/view/View;->setBackgroundColor(I)V

    .line 133
    .line 134
    .line 135
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->d:Lq8/tb;

    .line 136
    .line 137
    if-eqz p2, :cond_8

    .line 138
    .line 139
    iget-object p2, p2, Lq8/tb;->b0:Lcom/google/android/material/appbar/AppBarLayout;

    .line 140
    .line 141
    invoke-virtual {p2, v1}, Landroid/view/View;->setBackgroundColor(I)V

    .line 142
    .line 143
    .line 144
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->w1(Lm7/f;)V

    .line 145
    .line 146
    .line 147
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->f:Lcom/apple/android/music/library/FastScroller;

    .line 148
    .line 149
    if-eqz p0, :cond_7

    .line 150
    .line 151
    iget p1, v0, Lm7/d;->a:I

    .line 152
    .line 153
    invoke-virtual {p0}, Lcom/apple/android/music/library/FastScroller;->getBubble()Landroid/view/View;

    .line 154
    .line 155
    .line 156
    move-result-object p0

    .line 157
    if-eqz p0, :cond_c

    .line 158
    .line 159
    instance-of p2, p0, Landroid/widget/ImageView;

    .line 160
    .line 161
    if-eqz p2, :cond_6

    .line 162
    .line 163
    move-object v2, p0

    .line 164
    check-cast v2, Landroid/widget/ImageView;

    .line 165
    .line 166
    :cond_6
    if-eqz v2, :cond_c

    .line 167
    .line 168
    sget-object p0, Landroid/graphics/PorterDuff$Mode;->SRC_IN:Landroid/graphics/PorterDuff$Mode;

    .line 169
    .line 170
    invoke-virtual {v2, p1, p0}, Landroid/widget/ImageView;->setColorFilter(ILandroid/graphics/PorterDuff$Mode;)V

    .line 171
    .line 172
    .line 173
    return-void

    .line 174
    :cond_7
    const-string p0, "fastScroller"

    .line 175
    .line 176
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 177
    .line 178
    .line 179
    throw v2

    .line 180
    :cond_8
    invoke-static {v3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 181
    .line 182
    .line 183
    throw v2

    .line 184
    :cond_9
    const-string p0, "recyclerView"

    .line 185
    .line 186
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 187
    .line 188
    .line 189
    throw v2

    .line 190
    :cond_a
    invoke-static {v3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 191
    .line 192
    .line 193
    throw v2

    .line 194
    :cond_b
    invoke-static {v3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 195
    .line 196
    .line 197
    throw v2

    .line 198
    :cond_c
    return-void
.end method

.method public final w1(Lm7/f;)V
    .locals 13

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const v1, 0x7f0700d4

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getDimension(I)F

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    invoke-virtual {p1}, Lm7/c;->d()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    invoke-static {v1}, Lm7/f$b$a;->a(Z)Lm7/f$b;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    const/4 v2, 0x1

    .line 21
    int-to-float v3, v2

    .line 22
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 23
    .line 24
    .line 25
    move-result-object v4

    .line 26
    invoke-virtual {v4}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    iget v4, v4, Landroid/util/DisplayMetrics;->density:F

    .line 31
    .line 32
    mul-float/2addr v3, v4

    .line 33
    float-to-int v3, v3

    .line 34
    iget-object v4, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->g:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 35
    .line 36
    const/4 v5, 0x0

    .line 37
    if-eqz v4, :cond_d

    .line 38
    .line 39
    invoke-virtual {v4}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->isInSearchMode()Z

    .line 40
    .line 41
    .line 42
    move-result v4

    .line 43
    iget-object v6, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->d:Lq8/tb;

    .line 44
    .line 45
    const-string v7, "mBinding"

    .line 46
    .line 47
    if-eqz v6, :cond_c

    .line 48
    .line 49
    iget-object v6, v6, Lq8/tb;->e0:Lq8/R1;

    .line 50
    .line 51
    const-string v8, "nonUberSearchFilter"

    .line 52
    .line 53
    invoke-static {v6, v8}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    const/4 v8, 0x0

    .line 57
    invoke-virtual {p0, v6, p1, v4, v8}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->x1(Lq8/R1;Lm7/f;ZZ)V

    .line 58
    .line 59
    .line 60
    iget-object v6, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->d:Lq8/tb;

    .line 61
    .line 62
    if-eqz v6, :cond_b

    .line 63
    .line 64
    if-eqz v4, :cond_0

    .line 65
    .line 66
    invoke-virtual {p1}, Lm7/f;->b()I

    .line 67
    .line 68
    .line 69
    move-result v9

    .line 70
    goto :goto_0

    .line 71
    :cond_0
    move v9, v8

    .line 72
    :goto_0
    iget-object v6, v6, Lq8/tb;->b0:Lcom/google/android/material/appbar/AppBarLayout;

    .line 73
    .line 74
    invoke-virtual {v6, v9}, Landroid/view/View;->setBackgroundColor(I)V

    .line 75
    .line 76
    .line 77
    iget-object v6, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->d:Lq8/tb;

    .line 78
    .line 79
    if-eqz v6, :cond_a

    .line 80
    .line 81
    iget-object v6, v6, Lq8/tb;->e0:Lq8/R1;

    .line 82
    .line 83
    iget-object v6, v6, Lq8/R1;->X:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 84
    .line 85
    new-instance v9, Landroid/graphics/drawable/GradientDrawable;

    .line 86
    .line 87
    invoke-direct {v9}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    .line 88
    .line 89
    .line 90
    invoke-virtual {v9, v0}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    .line 91
    .line 92
    .line 93
    iget v10, v1, Lm7/f$b;->a:I

    .line 94
    .line 95
    invoke-virtual {v9, v10}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    .line 96
    .line 97
    .line 98
    iget v11, v1, Lm7/f$b;->b:I

    .line 99
    .line 100
    invoke-virtual {v9, v3, v11}, Landroid/graphics/drawable/GradientDrawable;->setStroke(II)V

    .line 101
    .line 102
    .line 103
    new-instance v12, Landroid/graphics/PorterDuffColorFilter;

    .line 104
    .line 105
    iget-object v1, v1, Lm7/f$b;->c:Landroid/graphics/PorterDuff$Mode;

    .line 106
    .line 107
    invoke-direct {v12, v10, v1}, Landroid/graphics/PorterDuffColorFilter;-><init>(ILandroid/graphics/PorterDuff$Mode;)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {v9, v12}, Landroid/graphics/drawable/GradientDrawable;->setColorFilter(Landroid/graphics/ColorFilter;)V

    .line 111
    .line 112
    .line 113
    invoke-virtual {v6, v9}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {v6, v2}, Landroid/view/View;->setClipToOutline(Z)V

    .line 117
    .line 118
    .line 119
    sget-object v9, Landroid/view/ViewOutlineProvider;->BACKGROUND:Landroid/view/ViewOutlineProvider;

    .line 120
    .line 121
    invoke-virtual {v6, v9}, Landroid/view/View;->setOutlineProvider(Landroid/view/ViewOutlineProvider;)V

    .line 122
    .line 123
    .line 124
    iget-object v6, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->d:Lq8/tb;

    .line 125
    .line 126
    if-eqz v6, :cond_9

    .line 127
    .line 128
    iget-object v6, v6, Lq8/tb;->i0:Lq8/R1;

    .line 129
    .line 130
    const-string v12, "uberSearchFilter"

    .line 131
    .line 132
    invoke-static {v6, v12}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 133
    .line 134
    .line 135
    invoke-virtual {p0, v6, p1, v4, v2}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->x1(Lq8/R1;Lm7/f;ZZ)V

    .line 136
    .line 137
    .line 138
    if-eqz v4, :cond_2

    .line 139
    .line 140
    iget-object v6, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->d:Lq8/tb;

    .line 141
    .line 142
    if-eqz v6, :cond_1

    .line 143
    .line 144
    iget-object v6, v6, Lq8/tb;->i0:Lq8/R1;

    .line 145
    .line 146
    iget-object v6, v6, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 147
    .line 148
    invoke-virtual {p1}, Lm7/f;->b()I

    .line 149
    .line 150
    .line 151
    move-result p1

    .line 152
    invoke-virtual {v6, p1}, Landroid/view/View;->setBackgroundColor(I)V

    .line 153
    .line 154
    .line 155
    goto :goto_1

    .line 156
    :cond_1
    invoke-static {v7}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 157
    .line 158
    .line 159
    throw v5

    .line 160
    :cond_2
    :goto_1
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->d:Lq8/tb;

    .line 161
    .line 162
    if-eqz p1, :cond_8

    .line 163
    .line 164
    iget-object p1, p1, Lq8/tb;->i0:Lq8/R1;

    .line 165
    .line 166
    iget-object p1, p1, Lq8/R1;->X:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 167
    .line 168
    invoke-virtual {p1}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 169
    .line 170
    .line 171
    move-result-object p1

    .line 172
    instance-of v6, p1, Landroid/graphics/drawable/GradientDrawable;

    .line 173
    .line 174
    if-eqz v6, :cond_3

    .line 175
    .line 176
    check-cast p1, Landroid/graphics/drawable/GradientDrawable;

    .line 177
    .line 178
    goto :goto_2

    .line 179
    :cond_3
    move-object p1, v5

    .line 180
    :goto_2
    if-nez p1, :cond_5

    .line 181
    .line 182
    new-instance p1, Landroid/graphics/drawable/GradientDrawable;

    .line 183
    .line 184
    invoke-direct {p1}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    .line 185
    .line 186
    .line 187
    invoke-virtual {p1, v0}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    .line 188
    .line 189
    .line 190
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->d:Lq8/tb;

    .line 191
    .line 192
    if-eqz v0, :cond_4

    .line 193
    .line 194
    iget-object v0, v0, Lq8/tb;->i0:Lq8/R1;

    .line 195
    .line 196
    iget-object v0, v0, Lq8/R1;->X:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 197
    .line 198
    invoke-virtual {v0, p1}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 199
    .line 200
    .line 201
    goto :goto_3

    .line 202
    :cond_4
    invoke-static {v7}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 203
    .line 204
    .line 205
    throw v5

    .line 206
    :cond_5
    :goto_3
    if-eqz v4, :cond_6

    .line 207
    .line 208
    invoke-virtual {p1, v10}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    .line 209
    .line 210
    .line 211
    invoke-virtual {p1, v3, v11}, Landroid/graphics/drawable/GradientDrawable;->setStroke(II)V

    .line 212
    .line 213
    .line 214
    new-instance v0, Landroid/graphics/PorterDuffColorFilter;

    .line 215
    .line 216
    invoke-direct {v0, v10, v1}, Landroid/graphics/PorterDuffColorFilter;-><init>(ILandroid/graphics/PorterDuff$Mode;)V

    .line 217
    .line 218
    .line 219
    invoke-virtual {p1, v0}, Landroid/graphics/drawable/GradientDrawable;->setColorFilter(Landroid/graphics/ColorFilter;)V

    .line 220
    .line 221
    .line 222
    goto :goto_4

    .line 223
    :cond_6
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 224
    .line 225
    .line 226
    move-result-object v0

    .line 227
    const v1, 0x7f060080

    .line 228
    .line 229
    .line 230
    invoke-virtual {v0, v1}, Landroid/content/Context;->getColor(I)I

    .line 231
    .line 232
    .line 233
    move-result v0

    .line 234
    invoke-virtual {p1, v0}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    .line 235
    .line 236
    .line 237
    invoke-virtual {p1, v8, v8}, Landroid/graphics/drawable/GradientDrawable;->setStroke(II)V

    .line 238
    .line 239
    .line 240
    invoke-virtual {p1, v5}, Landroid/graphics/drawable/GradientDrawable;->setColorFilter(Landroid/graphics/ColorFilter;)V

    .line 241
    .line 242
    .line 243
    :goto_4
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->d:Lq8/tb;

    .line 244
    .line 245
    if-eqz p0, :cond_7

    .line 246
    .line 247
    iget-object p0, p0, Lq8/tb;->i0:Lq8/R1;

    .line 248
    .line 249
    iget-object p0, p0, Lq8/R1;->X:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 250
    .line 251
    invoke-virtual {p0, v2}, Landroid/view/View;->setClipToOutline(Z)V

    .line 252
    .line 253
    .line 254
    invoke-virtual {p0, v9}, Landroid/view/View;->setOutlineProvider(Landroid/view/ViewOutlineProvider;)V

    .line 255
    .line 256
    .line 257
    return-void

    .line 258
    :cond_7
    invoke-static {v7}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 259
    .line 260
    .line 261
    throw v5

    .line 262
    :cond_8
    invoke-static {v7}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 263
    .line 264
    .line 265
    throw v5

    .line 266
    :cond_9
    invoke-static {v7}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 267
    .line 268
    .line 269
    throw v5

    .line 270
    :cond_a
    invoke-static {v7}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 271
    .line 272
    .line 273
    throw v5

    .line 274
    :cond_b
    invoke-static {v7}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 275
    .line 276
    .line 277
    throw v5

    .line 278
    :cond_c
    invoke-static {v7}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 279
    .line 280
    .line 281
    throw v5

    .line 282
    :cond_d
    const-string p0, "playlistPageController"

    .line 283
    .line 284
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 285
    .line 286
    .line 287
    throw v5
.end method

.method public final x1(Lq8/R1;Lm7/f;ZZ)V
    .locals 6

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-virtual {p2}, Lm7/f;->b()I

    .line 4
    .line 5
    .line 6
    move-result v2

    .line 7
    invoke-virtual {p2}, Lm7/c;->a()Lm7/d;

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    if-eqz p4, :cond_0

    .line 12
    .line 13
    if-nez p3, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    const p2, 0x7f060452

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0, p2}, Landroid/content/Context;->getColor(I)I

    .line 23
    .line 24
    .line 25
    move-result p0

    .line 26
    iget-object p2, p1, Lq8/R1;->Z:Landroid/widget/ImageView;

    .line 27
    .line 28
    invoke-static {p0}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 29
    .line 30
    .line 31
    move-result-object p3

    .line 32
    invoke-virtual {p2, p3}, Landroid/widget/ImageView;->setImageTintList(Landroid/content/res/ColorStateList;)V

    .line 33
    .line 34
    .line 35
    iget-object p2, p1, Lq8/R1;->Z:Landroid/widget/ImageView;

    .line 36
    .line 37
    sget-object p3, Landroid/graphics/PorterDuff$Mode;->SRC_IN:Landroid/graphics/PorterDuff$Mode;

    .line 38
    .line 39
    invoke-virtual {p2, p3}, Landroid/widget/ImageView;->setImageTintMode(Landroid/graphics/PorterDuff$Mode;)V

    .line 40
    .line 41
    .line 42
    iget-object p1, p1, Lq8/R1;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 43
    .line 44
    invoke-virtual {p1, p0}, Landroid/widget/TextView;->setHintTextColor(I)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p1, p0}, Landroid/widget/TextView;->setTextColor(I)V

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :cond_0
    iget p0, v3, Lm7/d;->f:I

    .line 52
    .line 53
    invoke-virtual {p2}, Lm7/c;->d()Z

    .line 54
    .line 55
    .line 56
    move-result p4

    .line 57
    invoke-static {v2, p0, p4}, Lcom/apple/android/music/utils/F;->a(IIZ)I

    .line 58
    .line 59
    .line 60
    move-result p0

    .line 61
    iget-object p4, p1, Lq8/R1;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 62
    .line 63
    invoke-virtual {p4, p0}, Landroid/widget/TextView;->setHintTextColor(I)V

    .line 64
    .line 65
    .line 66
    sget p4, Lm7/f;->k:I

    .line 67
    .line 68
    invoke-virtual {p2}, Lm7/c;->d()Z

    .line 69
    .line 70
    .line 71
    move-result p4

    .line 72
    iget-object v4, p1, Lq8/R1;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 73
    .line 74
    new-array v5, v0, [Landroid/widget/TextView;

    .line 75
    .line 76
    aput-object v4, v5, v1

    .line 77
    .line 78
    iget v4, v3, Lm7/d;->f:I

    .line 79
    .line 80
    invoke-static {v4, v2, p4}, Lcom/apple/android/music/utils/F;->a(IIZ)I

    .line 81
    .line 82
    .line 83
    move-result p4

    .line 84
    aget-object v4, v5, v1

    .line 85
    .line 86
    invoke-virtual {v4, p4}, Landroid/widget/TextView;->setTextColor(I)V

    .line 87
    .line 88
    .line 89
    iget p4, v3, Lm7/d;->c:I

    .line 90
    .line 91
    iget-object v3, p1, Lq8/R1;->Z:Landroid/widget/ImageView;

    .line 92
    .line 93
    if-eqz p3, :cond_3

    .line 94
    .line 95
    iget-object p1, p1, Lq8/R1;->b0:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 96
    .line 97
    const p3, 0x7f0a098a

    .line 98
    .line 99
    .line 100
    invoke-virtual {p1, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 101
    .line 102
    .line 103
    move-result-object p3

    .line 104
    check-cast p3, Landroid/widget/EditText;

    .line 105
    .line 106
    if-eqz p3, :cond_1

    .line 107
    .line 108
    const/4 v4, 0x2

    .line 109
    invoke-virtual {p3, v4}, Landroid/view/View;->setTextDirection(I)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {p3, v4}, Landroid/view/View;->setTextAlignment(I)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {p3, p0}, Landroid/widget/TextView;->setHintTextColor(I)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {p2}, Lm7/c;->d()Z

    .line 119
    .line 120
    .line 121
    move-result p0

    .line 122
    new-array v0, v0, [Landroid/widget/TextView;

    .line 123
    .line 124
    aput-object p3, v0, v1

    .line 125
    .line 126
    invoke-static {p4, v2, p0}, Lcom/apple/android/music/utils/F;->a(IIZ)I

    .line 127
    .line 128
    .line 129
    move-result p0

    .line 130
    aget-object p3, v0, v1

    .line 131
    .line 132
    invoke-virtual {p3, p0}, Landroid/widget/TextView;->setTextColor(I)V

    .line 133
    .line 134
    .line 135
    :cond_1
    const p0, 0x7f0a0974

    .line 136
    .line 137
    .line 138
    invoke-virtual {p1, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 139
    .line 140
    .line 141
    move-result-object p0

    .line 142
    check-cast p0, Landroid/widget/ImageView;

    .line 143
    .line 144
    if-eqz p0, :cond_2

    .line 145
    .line 146
    invoke-virtual {p2}, Lm7/c;->d()Z

    .line 147
    .line 148
    .line 149
    move-result p1

    .line 150
    filled-new-array {p0}, [Landroid/widget/ImageView;

    .line 151
    .line 152
    .line 153
    move-result-object p0

    .line 154
    invoke-static {p1, p4, v2, p0}, Lm7/f$a;->a(ZII[Landroid/widget/ImageView;)V

    .line 155
    .line 156
    .line 157
    :cond_2
    invoke-virtual {p2}, Lm7/c;->d()Z

    .line 158
    .line 159
    .line 160
    move-result p0

    .line 161
    filled-new-array {v3}, [Landroid/widget/ImageView;

    .line 162
    .line 163
    .line 164
    move-result-object p1

    .line 165
    invoke-static {p0, p4, v2, p1}, Lm7/f$a;->a(ZII[Landroid/widget/ImageView;)V

    .line 166
    .line 167
    .line 168
    return-void

    .line 169
    :cond_3
    invoke-virtual {p2}, Lm7/c;->d()Z

    .line 170
    .line 171
    .line 172
    move-result p0

    .line 173
    filled-new-array {v3}, [Landroid/widget/ImageView;

    .line 174
    .line 175
    .line 176
    move-result-object p1

    .line 177
    invoke-static {p0, p4, v2, p1}, Lm7/f$a;->a(ZII[Landroid/widget/ImageView;)V

    .line 178
    .line 179
    .line 180
    return-void
.end method

.method public final y1()Lcom/apple/android/music/collection/mediaapi/fragment/B;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->j:Lai/t;

    .line 2
    .line 3
    invoke-virtual {p0}, Lai/t;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/collection/mediaapi/fragment/B;

    .line 8
    .line 9
    return-object p0
.end method

.method public final z1()Lm7/f;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->B1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getColorScheme()Lm7/f;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    if-nez p0, :cond_0

    .line 10
    .line 11
    sget p0, Lm7/f;->k:I

    .line 12
    .line 13
    invoke-static {}, Lm7/f$a;->d()Lm7/f;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    :cond_0
    return-object p0
.end method
