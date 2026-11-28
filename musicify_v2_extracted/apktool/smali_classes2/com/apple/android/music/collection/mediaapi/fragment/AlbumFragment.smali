.class public final Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;
.super Lcom/apple/android/music/common/BaseActivityFragment;
.source "MusicApp"

# interfaces
.implements Lia/a$a;


# annotations
.annotation runtime Lai/d;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0008\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u00a8\u0006\r\u00b2\u0006\u000e\u0010\u0006\u001a\u0004\u0018\u00010\u00058\nX\u008a\u0084\u0002\u00b2\u0006\u000e\u0010\u0006\u001a\u0004\u0018\u00010\u00058\nX\u008a\u0084\u0002\u00b2\u0006\u000c\u0010\u0008\u001a\u00020\u00078\nX\u008a\u0084\u0002\u00b2\u0006\u000c\u0010\t\u001a\u00020\u00078\nX\u008a\u0084\u0002\u00b2\u0006\u0012\u0010\u000c\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\n8\nX\u008a\u0084\u0002"
    }
    d2 = {
        "Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;",
        "Lcom/apple/android/music/common/BaseActivityFragment;",
        "Lia/a$a;",
        "<init>",
        "()V",
        "Lcom/apple/android/music/mediaapi/models/Album;",
        "album",
        "",
        "alwaysShowToolTips",
        "isTooltipDismissed",
        "",
        "LBa/C$d;",
        "accumulator",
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
.field public static final synthetic a0:I


# instance fields
.field public H:Lk7/e;

.field public L:LN8/q;

.field public M:Z

.field public Q:Landroid/os/Parcelable;

.field public final T:Landroidx/lifecycle/d0;

.field public final U:Landroidx/lifecycle/d0;

.field public final V:Lai/t;

.field public final W:Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment$e;

.field public final X:Lcom/apple/android/music/collection/mediaapi/fragment/i;

.field public final Y:Lcom/apple/android/music/collection/mediaapi/fragment/j;

.field public final Z:Lcom/apple/android/music/collection/mediaapi/fragment/k;

.field public a:Ljava/lang/String;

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

.field public c:Z

.field public d:Z

.field public e:Lq8/p0;

.field public f:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

.field public g:Lcom/apple/android/music/library/FastScroller;

.field public h:Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;

.field public j:Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment$c;

.field public k:Lcom/apple/android/music/collection/mediaapi/fragment/B;

.field public l:Lcom/apple/android/music/common/views/Loader;

.field public x:Lb8/c;

.field public y:Landroid/view/View;


# direct methods
.method public constructor <init>()V
    .locals 7

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/common/BaseActivityFragment;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment$f;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment$f;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;)V

    .line 7
    .line 8
    .line 9
    sget-object v1, Lai/m;->NONE:Lai/m;

    .line 10
    .line 11
    new-instance v2, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment$g;

    .line 12
    .line 13
    invoke-direct {v2, v0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment$g;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment$f;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v1, v2}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    sget-object v2, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 21
    .line 22
    const-class v3, Lcom/apple/android/music/common/BaseActivityFragmentViewModel;

    .line 23
    .line 24
    invoke-virtual {v2, v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    new-instance v4, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment$h;

    .line 29
    .line 30
    invoke-direct {v4, v0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment$h;-><init>(Lai/k;)V

    .line 31
    .line 32
    .line 33
    new-instance v5, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment$i;

    .line 34
    .line 35
    invoke-direct {v5, v0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment$i;-><init>(Lai/k;)V

    .line 36
    .line 37
    .line 38
    new-instance v6, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment$j;

    .line 39
    .line 40
    invoke-direct {v6, p0, v0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment$j;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;Lai/k;)V

    .line 41
    .line 42
    .line 43
    invoke-static {p0, v3, v4, v5, v6}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->T:Landroidx/lifecycle/d0;

    .line 48
    .line 49
    new-instance v0, LI/A0;

    .line 50
    .line 51
    const/4 v3, 0x5

    .line 52
    invoke-direct {v0, p0, v3}, LI/A0;-><init>(Ljava/lang/Object;I)V

    .line 53
    .line 54
    .line 55
    new-instance v3, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment$k;

    .line 56
    .line 57
    invoke-direct {v3, p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment$k;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;)V

    .line 58
    .line 59
    .line 60
    new-instance v4, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment$l;

    .line 61
    .line 62
    invoke-direct {v4, v3}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment$l;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment$k;)V

    .line 63
    .line 64
    .line 65
    invoke-static {v1, v4}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    const-class v3, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 70
    .line 71
    invoke-virtual {v2, v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    new-instance v3, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment$m;

    .line 76
    .line 77
    invoke-direct {v3, v1}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment$m;-><init>(Lai/k;)V

    .line 78
    .line 79
    .line 80
    new-instance v4, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment$n;

    .line 81
    .line 82
    invoke-direct {v4, v1}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment$n;-><init>(Lai/k;)V

    .line 83
    .line 84
    .line 85
    invoke-static {p0, v2, v3, v4, v0}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->U:Landroidx/lifecycle/d0;

    .line 90
    .line 91
    new-instance v0, LN0/i;

    .line 92
    .line 93
    const/4 v1, 0x1

    .line 94
    invoke-direct {v0, v1}, LN0/i;-><init>(I)V

    .line 95
    .line 96
    .line 97
    invoke-static {v0}, Lai/l;->b(Loi/a;)Lai/t;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->V:Lai/t;

    .line 102
    .line 103
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment$e;

    .line 104
    .line 105
    invoke-direct {v0, p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment$e;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;)V

    .line 106
    .line 107
    .line 108
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->W:Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment$e;

    .line 109
    .line 110
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/fragment/i;

    .line 111
    .line 112
    const/4 v1, 0x0

    .line 113
    invoke-direct {v0, p0, v1}, Lcom/apple/android/music/collection/mediaapi/fragment/i;-><init>(Ljava/lang/Object;I)V

    .line 114
    .line 115
    .line 116
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->X:Lcom/apple/android/music/collection/mediaapi/fragment/i;

    .line 117
    .line 118
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/fragment/j;

    .line 119
    .line 120
    invoke-direct {v0, p0, v1}, Lcom/apple/android/music/collection/mediaapi/fragment/j;-><init>(Ljava/lang/Object;I)V

    .line 121
    .line 122
    .line 123
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->Y:Lcom/apple/android/music/collection/mediaapi/fragment/j;

    .line 124
    .line 125
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/fragment/k;

    .line 126
    .line 127
    invoke-direct {v0, p0, v1}, Lcom/apple/android/music/collection/mediaapi/fragment/k;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;I)V

    .line 128
    .line 129
    .line 130
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->Z:Lcom/apple/android/music/collection/mediaapi/fragment/k;

    .line 131
    .line 132
    return-void
.end method

.method public static r1(Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;)Lic/a;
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

.method public static s1(Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;Lkotlin/Pair;)Lkotlin/Unit;
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 5
    .line 6
    .line 7
    move-result-object v2

    .line 8
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getLaunchMode()I

    .line 9
    .line 10
    .line 11
    iget-object v2, v0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->l:Lcom/apple/android/music/common/views/Loader;

    .line 12
    .line 13
    const/4 v3, 0x0

    .line 14
    const-string v4, "loaderView"

    .line 15
    .line 16
    if-eqz v2, :cond_4d

    .line 17
    .line 18
    invoke-virtual {v2}, Lcom/apple/android/music/common/views/Loader;->isShown()Z

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    if-eqz v2, :cond_1

    .line 23
    .line 24
    iget-object v2, v0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->l:Lcom/apple/android/music/common/views/Loader;

    .line 25
    .line 26
    if-eqz v2, :cond_0

    .line 27
    .line 28
    invoke-virtual {v2}, Lcom/apple/android/music/common/views/Loader;->b()V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    invoke-static {v4}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    throw v3

    .line 36
    :cond_1
    :goto_0
    iget-object v2, v0, Lcom/apple/android/music/common/BaseActivityFragment;->metricsPageRenderEvent:Lcom/apple/android/music/figarometrics/events/PageRenderEvent;

    .line 37
    .line 38
    if-eqz v2, :cond_2

    .line 39
    .line 40
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 41
    .line 42
    .line 43
    move-result-wide v4

    .line 44
    invoke-virtual {v2, v4, v5}, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->setPrimaryDataParseStartTime(J)V

    .line 45
    .line 46
    .line 47
    :cond_2
    iget-object v2, v0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->h:Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;

    .line 48
    .line 49
    const-string v4, "albumPageController"

    .line 50
    .line 51
    if-eqz v2, :cond_4c

    .line 52
    .line 53
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 54
    .line 55
    .line 56
    move-result-object v5

    .line 57
    invoke-virtual {v5}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getLaunchMode()I

    .line 58
    .line 59
    .line 60
    move-result v5

    .line 61
    invoke-virtual {v2, v5}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->setLaunchMode(I)V

    .line 62
    .line 63
    .line 64
    invoke-virtual/range {p1 .. p1}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    check-cast v2, Lcom/apple/android/music/mediaapi/models/Album;

    .line 69
    .line 70
    iget-boolean v5, v0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->M:Z

    .line 71
    .line 72
    if-eqz v5, :cond_3

    .line 73
    .line 74
    iget-boolean v5, v0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->c:Z

    .line 75
    .line 76
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 77
    .line 78
    .line 79
    move-result-object v5

    .line 80
    goto :goto_1

    .line 81
    :cond_3
    move-object v5, v3

    .line 82
    :goto_1
    iget-object v6, v0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->h:Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;

    .line 83
    .line 84
    if-eqz v6, :cond_4b

    .line 85
    .line 86
    invoke-virtual {v6}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->getAlbum()Lcom/apple/android/music/mediaapi/models/Album;

    .line 87
    .line 88
    .line 89
    move-result-object v6

    .line 90
    const/4 v7, 0x0

    .line 91
    if-eqz v6, :cond_4

    .line 92
    .line 93
    move v6, v1

    .line 94
    goto :goto_2

    .line 95
    :cond_4
    move v6, v7

    .line 96
    :goto_2
    if-eqz v6, :cond_5

    .line 97
    .line 98
    instance-of v6, v2, Lcom/apple/android/music/mediaapi/models/LibraryAlbum;

    .line 99
    .line 100
    if-eqz v6, :cond_5

    .line 101
    .line 102
    move v6, v1

    .line 103
    goto :goto_3

    .line 104
    :cond_5
    move v6, v7

    .line 105
    :goto_3
    if-eqz v2, :cond_b

    .line 106
    .line 107
    if-nez v6, :cond_b

    .line 108
    .line 109
    iget-boolean v8, v0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->c:Z

    .line 110
    .line 111
    if-nez v8, :cond_7

    .line 112
    .line 113
    iget-object v8, v0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->h:Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;

    .line 114
    .line 115
    if-eqz v8, :cond_6

    .line 116
    .line 117
    invoke-virtual {v8}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->getAlbumPresenter()Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 118
    .line 119
    .line 120
    move-result-object v8

    .line 121
    invoke-virtual {v8, v2}, Lcom/apple/android/music/collection/mediaapi/controller/b;->o(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 122
    .line 123
    .line 124
    move-result v8

    .line 125
    if-eqz v8, :cond_b

    .line 126
    .line 127
    goto :goto_4

    .line 128
    :cond_6
    invoke-static {v4}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 129
    .line 130
    .line 131
    throw v3

    .line 132
    :cond_7
    :goto_4
    iget-object v8, v0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->h:Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;

    .line 133
    .line 134
    if-eqz v8, :cond_a

    .line 135
    .line 136
    invoke-virtual {v8}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->getAlbumPresenter()Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 137
    .line 138
    .line 139
    move-result-object v8

    .line 140
    invoke-virtual {v8, v2}, Lcom/apple/android/music/collection/mediaapi/controller/b;->o(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 141
    .line 142
    .line 143
    move-result v8

    .line 144
    iput-boolean v8, v0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->c:Z

    .line 145
    .line 146
    sget-object v8, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->DETAIL_TALL:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

    .line 147
    .line 148
    invoke-virtual {v2, v8}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialVideoPreviewFrameArtwork(Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;)Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 149
    .line 150
    .line 151
    move-result-object v8

    .line 152
    if-eqz v8, :cond_8

    .line 153
    .line 154
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getBgColor()Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object v8

    .line 158
    if-nez v8, :cond_9

    .line 159
    .line 160
    :cond_8
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v8

    .line 164
    :cond_9
    invoke-static {v8}, Lcom/apple/android/music/utils/F;->o(Ljava/lang/String;)I

    .line 165
    .line 166
    .line 167
    move-result v8

    .line 168
    invoke-static {v8}, Lcom/apple/android/music/utils/F;->i(I)Z

    .line 169
    .line 170
    .line 171
    goto :goto_5

    .line 172
    :cond_a
    invoke-static {v4}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 173
    .line 174
    .line 175
    throw v3

    .line 176
    :cond_b
    :goto_5
    if-eqz v2, :cond_e

    .line 177
    .line 178
    if-nez v6, :cond_e

    .line 179
    .line 180
    iget-boolean v6, v0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->M:Z

    .line 181
    .line 182
    iget-object v8, v0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->h:Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;

    .line 183
    .line 184
    if-eqz v8, :cond_d

    .line 185
    .line 186
    invoke-virtual {v8}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->getAlbumPresenter()Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 187
    .line 188
    .line 189
    move-result-object v8

    .line 190
    iget-boolean v9, v0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->c:Z

    .line 191
    .line 192
    invoke-virtual {v8, v2, v9}, Lcom/apple/android/music/collection/mediaapi/controller/b;->a(Lcom/apple/android/music/mediaapi/models/MediaEntity;Z)Lm7/f;

    .line 193
    .line 194
    .line 195
    move-result-object v8

    .line 196
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 197
    .line 198
    .line 199
    move-result-object v9

    .line 200
    invoke-virtual {v9, v8}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->updateColorScheme(Lm7/f;)V

    .line 201
    .line 202
    .line 203
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 204
    .line 205
    .line 206
    move-result-object v8

    .line 207
    invoke-virtual {v8}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getColorScheme()Lm7/f;

    .line 208
    .line 209
    .line 210
    move-result-object v8

    .line 211
    if-nez v8, :cond_c

    .line 212
    .line 213
    sget v8, Lm7/f;->k:I

    .line 214
    .line 215
    invoke-static {}, Lm7/f$a;->d()Lm7/f;

    .line 216
    .line 217
    .line 218
    move-result-object v8

    .line 219
    :cond_c
    invoke-virtual {v0, v8, v6}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->u1(Lm7/f;Z)V

    .line 220
    .line 221
    .line 222
    goto :goto_6

    .line 223
    :cond_d
    invoke-static {v4}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 224
    .line 225
    .line 226
    throw v3

    .line 227
    :cond_e
    :goto_6
    iget-object v6, v0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->h:Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;

    .line 228
    .line 229
    if-eqz v6, :cond_4a

    .line 230
    .line 231
    invoke-virtual {v6}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->getAlbum()Lcom/apple/android/music/mediaapi/models/Album;

    .line 232
    .line 233
    .line 234
    move-result-object v6

    .line 235
    if-eqz v6, :cond_11

    .line 236
    .line 237
    invoke-virtual/range {p1 .. p1}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 238
    .line 239
    .line 240
    move-result-object v6

    .line 241
    check-cast v6, Lcom/apple/android/music/mediaapi/models/Album;

    .line 242
    .line 243
    instance-of v6, v6, Lcom/apple/android/music/mediaapi/models/LibraryAlbum;

    .line 244
    .line 245
    if-nez v6, :cond_12

    .line 246
    .line 247
    iget-object v6, v0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->h:Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;

    .line 248
    .line 249
    if-eqz v6, :cond_10

    .line 250
    .line 251
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 252
    .line 253
    .line 254
    move-result-object v8

    .line 255
    invoke-virtual {v8}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getPageResponse()Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 256
    .line 257
    .line 258
    move-result-object v8

    .line 259
    invoke-virtual {v6, v8}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->setPageData(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)V

    .line 260
    .line 261
    .line 262
    iget-object v6, v0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->h:Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;

    .line 263
    .line 264
    if-eqz v6, :cond_f

    .line 265
    .line 266
    invoke-virtual/range {p1 .. p1}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 267
    .line 268
    .line 269
    move-result-object v8

    .line 270
    invoke-virtual/range {p1 .. p1}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 271
    .line 272
    .line 273
    move-result-object v9

    .line 274
    invoke-virtual {v6, v8, v9}, Lcom/airbnb/epoxy/Typed2EpoxyController;->setData(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 275
    .line 276
    .line 277
    goto :goto_7

    .line 278
    :cond_f
    invoke-static {v4}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 279
    .line 280
    .line 281
    throw v3

    .line 282
    :cond_10
    invoke-static {v4}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 283
    .line 284
    .line 285
    throw v3

    .line 286
    :cond_11
    iget-object v6, v0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->h:Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;

    .line 287
    .line 288
    if-eqz v6, :cond_49

    .line 289
    .line 290
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 291
    .line 292
    .line 293
    move-result-object v8

    .line 294
    invoke-virtual {v8}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getPageResponse()Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 295
    .line 296
    .line 297
    move-result-object v8

    .line 298
    invoke-virtual {v6, v8}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->setPageData(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)V

    .line 299
    .line 300
    .line 301
    iget-object v6, v0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->h:Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;

    .line 302
    .line 303
    if-eqz v6, :cond_48

    .line 304
    .line 305
    invoke-virtual/range {p1 .. p1}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 306
    .line 307
    .line 308
    move-result-object v8

    .line 309
    invoke-virtual/range {p1 .. p1}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 310
    .line 311
    .line 312
    move-result-object v9

    .line 313
    invoke-virtual {v6, v8, v9}, Lcom/airbnb/epoxy/Typed2EpoxyController;->setData(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 314
    .line 315
    .line 316
    :cond_12
    :goto_7
    if-eqz v2, :cond_13

    .line 317
    .line 318
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 319
    .line 320
    .line 321
    :cond_13
    if-eqz v2, :cond_14

    .line 322
    .line 323
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 324
    .line 325
    .line 326
    :cond_14
    if-eqz v2, :cond_15

    .line 327
    .line 328
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 329
    .line 330
    .line 331
    :cond_15
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 332
    .line 333
    .line 334
    move-result-object v6

    .line 335
    invoke-virtual {v6}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getLaunchMode()I

    .line 336
    .line 337
    .line 338
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 339
    .line 340
    .line 341
    if-eqz v2, :cond_47

    .line 342
    .line 343
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 344
    .line 345
    .line 346
    move-result-object v6

    .line 347
    iput-object v6, v0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->a:Ljava/lang/String;

    .line 348
    .line 349
    iget-boolean v8, v0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->M:Z

    .line 350
    .line 351
    if-nez v8, :cond_1a

    .line 352
    .line 353
    iget-object v8, v0, Lcom/apple/android/music/common/BaseActivityFragment;->metricsPageRenderEvent:Lcom/apple/android/music/figarometrics/events/PageRenderEvent;

    .line 354
    .line 355
    if-eqz v8, :cond_16

    .line 356
    .line 357
    invoke-virtual {v8, v6}, Lcom/apple/android/music/figarometrics/events/Event;->updatePageId(Ljava/lang/String;)V

    .line 358
    .line 359
    .line 360
    :cond_16
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 361
    .line 362
    .line 363
    move-result-object v6

    .line 364
    if-eqz v6, :cond_17

    .line 365
    .line 366
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getName()Ljava/lang/String;

    .line 367
    .line 368
    .line 369
    move-result-object v6

    .line 370
    goto :goto_8

    .line 371
    :cond_17
    move-object v6, v3

    .line 372
    :goto_8
    if-eqz v6, :cond_18

    .line 373
    .line 374
    const-string v8, "content"

    .line 375
    .line 376
    invoke-static {v8, v6}, LJ3/B;->b(Ljava/lang/String;Ljava/lang/String;)Ljava/util/HashMap;

    .line 377
    .line 378
    .line 379
    move-result-object v6

    .line 380
    goto :goto_9

    .line 381
    :cond_18
    move-object v6, v3

    .line 382
    :goto_9
    iput-object v6, v0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->b:Ljava/util/HashMap;

    .line 383
    .line 384
    iget-object v8, v0, Lcom/apple/android/music/common/BaseActivityFragment;->metricsPageRenderEvent:Lcom/apple/android/music/figarometrics/events/PageRenderEvent;

    .line 385
    .line 386
    if-eqz v8, :cond_19

    .line 387
    .line 388
    invoke-virtual {v8, v6}, Lcom/apple/android/music/figarometrics/events/Event;->updatePageDetails(Ljava/util/HashMap;)V

    .line 389
    .line 390
    .line 391
    :cond_19
    sget-object v6, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 392
    .line 393
    invoke-static {v0, v3}, Lcom/apple/android/music/metrics/c;->i(Ljava/lang/Object;Ljava/util/Map;)V

    .line 394
    .line 395
    .line 396
    iput-boolean v1, v0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->M:Z

    .line 397
    .line 398
    :cond_1a
    iget-boolean v6, v0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->c:Z

    .line 399
    .line 400
    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 401
    .line 402
    .line 403
    move-result-object v6

    .line 404
    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 405
    .line 406
    .line 407
    move-result v6

    .line 408
    if-eqz v6, :cond_1b

    .line 409
    .line 410
    iget-boolean v6, v0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->d:Z

    .line 411
    .line 412
    if-nez v6, :cond_1c

    .line 413
    .line 414
    :cond_1b
    sget-object v6, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 415
    .line 416
    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 417
    .line 418
    .line 419
    move-result v5

    .line 420
    if-eqz v5, :cond_1d

    .line 421
    .line 422
    iget-boolean v5, v0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->c:Z

    .line 423
    .line 424
    if-eqz v5, :cond_1c

    .line 425
    .line 426
    goto :goto_a

    .line 427
    :cond_1c
    move v5, v7

    .line 428
    goto :goto_b

    .line 429
    :cond_1d
    :goto_a
    move v5, v1

    .line 430
    :goto_b
    const-string v6, "getViewLifecycleOwner(...)"

    .line 431
    .line 432
    if-eqz v5, :cond_2f

    .line 433
    .line 434
    iget-boolean v5, v0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->c:Z

    .line 435
    .line 436
    const-string v8, "recyclerView"

    .line 437
    .line 438
    if-eqz v5, :cond_1f

    .line 439
    .line 440
    iget-object v5, v0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->f:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 441
    .line 442
    if-eqz v5, :cond_1e

    .line 443
    .line 444
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 445
    .line 446
    .line 447
    move-result-object v8

    .line 448
    invoke-static {v8, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 449
    .line 450
    .line 451
    invoke-virtual {v0}, Lcom/apple/android/music/common/BaseActivityFragment;->getFloatingElementsViewModel()Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 452
    .line 453
    .line 454
    move-result-object v9

    .line 455
    invoke-virtual {v9}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->getContainerBottomGradientOverlayColor()Landroidx/lifecycle/H;

    .line 456
    .line 457
    .line 458
    move-result-object v9

    .line 459
    const/16 v10, 0x18

    .line 460
    .line 461
    invoke-static {v5, v8, v9, v7, v10}, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a;->c(Landroidx/recyclerview/widget/RecyclerView;Landroidx/lifecycle/C;Landroidx/lifecycle/H;ZI)V

    .line 462
    .line 463
    .line 464
    goto/16 :goto_16

    .line 465
    .line 466
    :cond_1e
    invoke-static {v8}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 467
    .line 468
    .line 469
    throw v3

    .line 470
    :cond_1f
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->isAddMusicMode()Z

    .line 471
    .line 472
    .line 473
    move-result v5

    .line 474
    if-nez v5, :cond_2e

    .line 475
    .line 476
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 477
    .line 478
    .line 479
    move-result-object v5

    .line 480
    if-eqz v5, :cond_2e

    .line 481
    .line 482
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 483
    .line 484
    .line 485
    move-result-object v5

    .line 486
    instance-of v9, v5, Lcom/apple/android/music/common/activity/TopNavigationActivity;

    .line 487
    .line 488
    if-eqz v9, :cond_20

    .line 489
    .line 490
    check-cast v5, Lcom/apple/android/music/common/activity/TopNavigationActivity;

    .line 491
    .line 492
    goto :goto_c

    .line 493
    :cond_20
    move-object v5, v3

    .line 494
    :goto_c
    if-eqz v5, :cond_2c

    .line 495
    .line 496
    const v9, 0x7f0a00a4

    .line 497
    .line 498
    .line 499
    invoke-virtual {v5, v9}, Lk/d;->findViewById(I)Landroid/view/View;

    .line 500
    .line 501
    .line 502
    move-result-object v10

    .line 503
    if-eqz v10, :cond_26

    .line 504
    .line 505
    invoke-virtual {v10}, Landroid/view/View;->getVisibility()I

    .line 506
    .line 507
    .line 508
    move-result v10

    .line 509
    if-nez v10, :cond_26

    .line 510
    .line 511
    invoke-virtual {v5, v9}, Lk/d;->findViewById(I)Landroid/view/View;

    .line 512
    .line 513
    .line 514
    move-result-object v5

    .line 515
    if-eqz v5, :cond_25

    .line 516
    .line 517
    invoke-virtual {v5}, Landroid/view/View;->getHeight()I

    .line 518
    .line 519
    .line 520
    move-result v9

    .line 521
    invoke-virtual {v5}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 522
    .line 523
    .line 524
    move-result-object v10

    .line 525
    instance-of v11, v10, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 526
    .line 527
    if-eqz v11, :cond_21

    .line 528
    .line 529
    check-cast v10, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 530
    .line 531
    goto :goto_d

    .line 532
    :cond_21
    move-object v10, v3

    .line 533
    :goto_d
    if-eqz v10, :cond_22

    .line 534
    .line 535
    iget v10, v10, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 536
    .line 537
    goto :goto_e

    .line 538
    :cond_22
    move v10, v7

    .line 539
    :goto_e
    add-int/2addr v9, v10

    .line 540
    invoke-virtual {v5}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 541
    .line 542
    .line 543
    move-result-object v5

    .line 544
    instance-of v10, v5, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 545
    .line 546
    if-eqz v10, :cond_23

    .line 547
    .line 548
    check-cast v5, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 549
    .line 550
    goto :goto_f

    .line 551
    :cond_23
    move-object v5, v3

    .line 552
    :goto_f
    if-eqz v5, :cond_24

    .line 553
    .line 554
    iget v5, v5, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 555
    .line 556
    goto :goto_10

    .line 557
    :cond_24
    move v5, v7

    .line 558
    :goto_10
    add-int/2addr v9, v5

    .line 559
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 560
    .line 561
    .line 562
    move-result-object v5

    .line 563
    goto :goto_15

    .line 564
    :cond_25
    move-object v5, v3

    .line 565
    goto :goto_15

    .line 566
    :cond_26
    const v9, 0x7f0a00a0

    .line 567
    .line 568
    .line 569
    invoke-virtual {v5, v9}, Lk/d;->findViewById(I)Landroid/view/View;

    .line 570
    .line 571
    .line 572
    move-result-object v10

    .line 573
    if-eqz v10, :cond_2b

    .line 574
    .line 575
    invoke-virtual {v10}, Landroid/view/View;->getVisibility()I

    .line 576
    .line 577
    .line 578
    move-result v10

    .line 579
    if-nez v10, :cond_2b

    .line 580
    .line 581
    invoke-virtual {v5, v9}, Lk/d;->findViewById(I)Landroid/view/View;

    .line 582
    .line 583
    .line 584
    move-result-object v5

    .line 585
    if-eqz v5, :cond_25

    .line 586
    .line 587
    invoke-virtual {v5}, Landroid/view/View;->getHeight()I

    .line 588
    .line 589
    .line 590
    move-result v9

    .line 591
    invoke-virtual {v5}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 592
    .line 593
    .line 594
    move-result-object v10

    .line 595
    instance-of v11, v10, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 596
    .line 597
    if-eqz v11, :cond_27

    .line 598
    .line 599
    check-cast v10, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 600
    .line 601
    goto :goto_11

    .line 602
    :cond_27
    move-object v10, v3

    .line 603
    :goto_11
    if-eqz v10, :cond_28

    .line 604
    .line 605
    iget v10, v10, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 606
    .line 607
    goto :goto_12

    .line 608
    :cond_28
    move v10, v7

    .line 609
    :goto_12
    add-int/2addr v9, v10

    .line 610
    invoke-virtual {v5}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 611
    .line 612
    .line 613
    move-result-object v5

    .line 614
    instance-of v10, v5, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 615
    .line 616
    if-eqz v10, :cond_29

    .line 617
    .line 618
    check-cast v5, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 619
    .line 620
    goto :goto_13

    .line 621
    :cond_29
    move-object v5, v3

    .line 622
    :goto_13
    if-eqz v5, :cond_2a

    .line 623
    .line 624
    iget v5, v5, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 625
    .line 626
    goto :goto_14

    .line 627
    :cond_2a
    move v5, v7

    .line 628
    :goto_14
    add-int/2addr v9, v5

    .line 629
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 630
    .line 631
    .line 632
    move-result-object v5

    .line 633
    goto :goto_15

    .line 634
    :cond_2b
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 635
    .line 636
    .line 637
    move-result-object v5

    .line 638
    :cond_2c
    :goto_15
    iget-object v5, v0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->f:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 639
    .line 640
    if-eqz v5, :cond_2d

    .line 641
    .line 642
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 643
    .line 644
    .line 645
    move-result-object v8

    .line 646
    invoke-static {v8, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 647
    .line 648
    .line 649
    invoke-virtual {v0}, Lcom/apple/android/music/common/BaseActivityFragment;->getFloatingElementsViewModel()Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 650
    .line 651
    .line 652
    move-result-object v9

    .line 653
    invoke-virtual {v9}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->getContainerBottomGradientOverlayColor()Landroidx/lifecycle/H;

    .line 654
    .line 655
    .line 656
    move-result-object v9

    .line 657
    invoke-static {v5, v8, v9, v1}, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a;->d(Landroidx/recyclerview/widget/RecyclerView;Landroidx/lifecycle/C;Landroidx/lifecycle/H;Z)V

    .line 658
    .line 659
    .line 660
    goto :goto_16

    .line 661
    :cond_2d
    invoke-static {v8}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 662
    .line 663
    .line 664
    throw v3

    .line 665
    :cond_2e
    :goto_16
    iput-boolean v1, v0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->d:Z

    .line 666
    .line 667
    :cond_2f
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 668
    .line 669
    .line 670
    move-result-object v5

    .line 671
    if-eqz v5, :cond_45

    .line 672
    .line 673
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 674
    .line 675
    .line 676
    move-result-object v5

    .line 677
    invoke-virtual {v5}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getLaunchMode()I

    .line 678
    .line 679
    .line 680
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 681
    .line 682
    .line 683
    move-result-object v5

    .line 684
    if-eqz v5, :cond_30

    .line 685
    .line 686
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getInMyLibrary()Z

    .line 687
    .line 688
    .line 689
    :cond_30
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 690
    .line 691
    .line 692
    move-result-object v5

    .line 693
    if-eqz v5, :cond_31

    .line 694
    .line 695
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->isDownloaded()Z

    .line 696
    .line 697
    .line 698
    :cond_31
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 699
    .line 700
    .line 701
    move-result-object v5

    .line 702
    invoke-virtual {v5}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getLaunchMode()I

    .line 703
    .line 704
    .line 705
    move-result v5

    .line 706
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 707
    .line 708
    .line 709
    move-result-object v8

    .line 710
    if-eqz v8, :cond_32

    .line 711
    .line 712
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getTrackCount()Ljava/lang/Integer;

    .line 713
    .line 714
    .line 715
    move-result-object v8

    .line 716
    if-eqz v8, :cond_32

    .line 717
    .line 718
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    .line 719
    .line 720
    .line 721
    move-result v8

    .line 722
    goto :goto_17

    .line 723
    :cond_32
    move v8, v7

    .line 724
    :goto_17
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getId()I

    .line 725
    .line 726
    .line 727
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 728
    .line 729
    .line 730
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 731
    .line 732
    .line 733
    move-result-object v9

    .line 734
    instance-of v10, v9, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 735
    .line 736
    if-eqz v10, :cond_33

    .line 737
    .line 738
    check-cast v9, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 739
    .line 740
    goto :goto_18

    .line 741
    :cond_33
    move-object v9, v3

    .line 742
    :goto_18
    if-eqz v9, :cond_34

    .line 743
    .line 744
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;->getLibraryItemCount()I

    .line 745
    .line 746
    .line 747
    move-result v9

    .line 748
    goto :goto_19

    .line 749
    :cond_34
    move v9, v7

    .line 750
    :goto_19
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 751
    .line 752
    .line 753
    move-result-object v10

    .line 754
    instance-of v11, v10, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 755
    .line 756
    if-eqz v11, :cond_35

    .line 757
    .line 758
    check-cast v10, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 759
    .line 760
    goto :goto_1a

    .line 761
    :cond_35
    move-object v10, v3

    .line 762
    :goto_1a
    if-eqz v10, :cond_36

    .line 763
    .line 764
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;->getDownloadedItemCount()I

    .line 765
    .line 766
    .line 767
    :cond_36
    if-ne v5, v1, :cond_37

    .line 768
    .line 769
    :goto_1b
    move v5, v1

    .line 770
    goto :goto_1c

    .line 771
    :cond_37
    if-lez v8, :cond_38

    .line 772
    .line 773
    if-lez v9, :cond_38

    .line 774
    .line 775
    if-ne v8, v9, :cond_38

    .line 776
    .line 777
    goto :goto_1b

    .line 778
    :cond_38
    move v5, v7

    .line 779
    :goto_1c
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getId()I

    .line 780
    .line 781
    .line 782
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 783
    .line 784
    .line 785
    move-result-object v8

    .line 786
    if-eqz v8, :cond_39

    .line 787
    .line 788
    invoke-virtual {v8, v5}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setInMyLibrary(Z)V

    .line 789
    .line 790
    .line 791
    :cond_39
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 792
    .line 793
    .line 794
    move-result-object v5

    .line 795
    invoke-virtual {v5}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getLaunchMode()I

    .line 796
    .line 797
    .line 798
    move-result v5

    .line 799
    invoke-static {v2, v5}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->x1(Lcom/apple/android/music/mediaapi/models/Album;I)Z

    .line 800
    .line 801
    .line 802
    move-result v5

    .line 803
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 804
    .line 805
    .line 806
    move-result-object v8

    .line 807
    if-eqz v8, :cond_3a

    .line 808
    .line 809
    invoke-virtual {v8, v5}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setDownloaded(Z)V

    .line 810
    .line 811
    .line 812
    :cond_3a
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 813
    .line 814
    .line 815
    move-result-object v5

    .line 816
    if-eqz v5, :cond_3b

    .line 817
    .line 818
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getActionButtonState()I

    .line 819
    .line 820
    .line 821
    move-result v5

    .line 822
    const/4 v8, 0x2

    .line 823
    if-ne v5, v8, :cond_3b

    .line 824
    .line 825
    move v5, v1

    .line 826
    goto :goto_1d

    .line 827
    :cond_3b
    move v5, v7

    .line 828
    :goto_1d
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->t1()V

    .line 829
    .line 830
    .line 831
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 832
    .line 833
    .line 834
    move-result-object v8

    .line 835
    invoke-virtual {v8}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getHighlightedTrackId()Ljava/lang/String;

    .line 836
    .line 837
    .line 838
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 839
    .line 840
    .line 841
    move-result-object v8

    .line 842
    invoke-virtual {v8}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getHighlightedTrackId()Ljava/lang/String;

    .line 843
    .line 844
    .line 845
    move-result-object v8

    .line 846
    if-eqz v8, :cond_44

    .line 847
    .line 848
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 849
    .line 850
    .line 851
    move-result-object v9

    .line 852
    if-eqz v9, :cond_43

    .line 853
    .line 854
    const-string v10, "tracks"

    .line 855
    .line 856
    invoke-interface {v9, v10}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 857
    .line 858
    .line 859
    move-result-object v9

    .line 860
    check-cast v9, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 861
    .line 862
    if-eqz v9, :cond_43

    .line 863
    .line 864
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 865
    .line 866
    .line 867
    move-result-object v9

    .line 868
    if-eqz v9, :cond_43

    .line 869
    .line 870
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getView()Landroid/view/View;

    .line 871
    .line 872
    .line 873
    move-result-object v10

    .line 874
    if-eqz v10, :cond_44

    .line 875
    .line 876
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 877
    .line 878
    .line 879
    move-result-object v10

    .line 880
    if-eqz v10, :cond_3c

    .line 881
    .line 882
    invoke-virtual {v10}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 883
    .line 884
    .line 885
    move-result-object v10

    .line 886
    if-eqz v10, :cond_3c

    .line 887
    .line 888
    invoke-virtual {v10}, Landroidx/fragment/app/G;->Q()Z

    .line 889
    .line 890
    .line 891
    move-result v10

    .line 892
    if-ne v10, v1, :cond_3c

    .line 893
    .line 894
    goto/16 :goto_21

    .line 895
    .line 896
    :cond_3c
    array-length v10, v9

    .line 897
    move v11, v7

    .line 898
    :goto_1e
    if-ge v11, v10, :cond_44

    .line 899
    .line 900
    aget-object v12, v9, v11

    .line 901
    .line 902
    invoke-virtual {v12}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 903
    .line 904
    .line 905
    invoke-virtual {v12}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 906
    .line 907
    .line 908
    invoke-virtual {v12}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 909
    .line 910
    .line 911
    invoke-virtual {v12}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 912
    .line 913
    .line 914
    move-result-object v13

    .line 915
    invoke-virtual {v8, v13}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 916
    .line 917
    .line 918
    move-result v13

    .line 919
    if-eqz v13, :cond_42

    .line 920
    .line 921
    iget-object v8, v0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->h:Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;

    .line 922
    .line 923
    if-eqz v8, :cond_41

    .line 924
    .line 925
    invoke-virtual {v8, v12}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->constructTrackItemId(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 926
    .line 927
    .line 928
    move-result-object v4

    .line 929
    new-instance v8, Lq7/c;

    .line 930
    .line 931
    invoke-direct {v8, v12}, Lq7/b;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 932
    .line 933
    .line 934
    invoke-virtual {v8, v4}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 935
    .line 936
    .line 937
    iget-wide v8, v8, Lcom/airbnb/epoxy/w;->a:J

    .line 938
    .line 939
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 940
    .line 941
    .line 942
    move-result-object v4

    .line 943
    invoke-virtual {v4}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->isPlayableOnLoad()Z

    .line 944
    .line 945
    .line 946
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 947
    .line 948
    .line 949
    move-result-object v4

    .line 950
    invoke-virtual {v4}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->isPlayableOnLoad()Z

    .line 951
    .line 952
    .line 953
    move-result v4

    .line 954
    if-eqz v4, :cond_40

    .line 955
    .line 956
    invoke-virtual {v12}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 957
    .line 958
    .line 959
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 960
    .line 961
    .line 962
    move-result-object v4

    .line 963
    instance-of v10, v4, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 964
    .line 965
    if-eqz v10, :cond_3d

    .line 966
    .line 967
    check-cast v4, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 968
    .line 969
    goto :goto_1f

    .line 970
    :cond_3d
    move-object v4, v3

    .line 971
    :goto_1f
    if-eqz v4, :cond_3e

    .line 972
    .line 973
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;->getLibraryItemCount()I

    .line 974
    .line 975
    .line 976
    :cond_3e
    invoke-virtual {v2, v3}, Lcom/apple/android/music/mediaapi/models/Album;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 977
    .line 978
    .line 979
    move-result-object v14

    .line 980
    invoke-virtual {v12, v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 981
    .line 982
    .line 983
    move-result-object v15

    .line 984
    new-instance v2, LF9/a$b;

    .line 985
    .line 986
    invoke-direct {v2}, LF9/a$b;-><init>()V

    .line 987
    .line 988
    .line 989
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 990
    .line 991
    .line 992
    move-result-object v4

    .line 993
    invoke-virtual {v4}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->isShowOfflineContentOnly()Z

    .line 994
    .line 995
    .line 996
    move-result v4

    .line 997
    iput-boolean v4, v2, LF9/a$b;->a:Z

    .line 998
    .line 999
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 1000
    .line 1001
    .line 1002
    move-result-object v4

    .line 1003
    invoke-virtual {v4}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getLaunchMode()I

    .line 1004
    .line 1005
    .line 1006
    move-result v4

    .line 1007
    if-ne v4, v1, :cond_3f

    .line 1008
    .line 1009
    move v4, v1

    .line 1010
    goto :goto_20

    .line 1011
    :cond_3f
    move v4, v7

    .line 1012
    :goto_20
    iput-boolean v4, v2, LF9/a$b;->e:Z

    .line 1013
    .line 1014
    new-instance v12, LF9/a;

    .line 1015
    .line 1016
    invoke-direct {v12, v2}, LF9/a;-><init>(LF9/a$b;)V

    .line 1017
    .line 1018
    .line 1019
    invoke-virtual {v0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 1020
    .line 1021
    .line 1022
    move-result-object v13

    .line 1023
    const-string v2, "requireContext(...)"

    .line 1024
    .line 1025
    invoke-static {v13, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1026
    .line 1027
    .line 1028
    sget-object v2, Lcom/apple/android/music/player/L0;->a:Lcom/apple/android/music/player/L0;

    .line 1029
    .line 1030
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1031
    .line 1032
    .line 1033
    const/16 v20, 0x0

    .line 1034
    .line 1035
    const/16 v16, 0x0

    .line 1036
    .line 1037
    const/16 v17, 0x0

    .line 1038
    .line 1039
    const/16 v18, 0x0

    .line 1040
    .line 1041
    const/16 v19, 0x1

    .line 1042
    .line 1043
    invoke-static/range {v11 .. v20}, Lcom/apple/android/music/player/L0;->r(ILF9/a;Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;ZZZZ)V

    .line 1044
    .line 1045
    .line 1046
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 1047
    .line 1048
    .line 1049
    move-result-object v2

    .line 1050
    invoke-virtual {v2, v7}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->setPlayableOnLoad(Z)V

    .line 1051
    .line 1052
    .line 1053
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 1054
    .line 1055
    .line 1056
    move-result-object v2

    .line 1057
    if-eqz v2, :cond_40

    .line 1058
    .line 1059
    const-string v4, "playableOnLoad"

    .line 1060
    .line 1061
    invoke-virtual {v2, v4, v7}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 1062
    .line 1063
    .line 1064
    :cond_40
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 1065
    .line 1066
    .line 1067
    move-result-object v2

    .line 1068
    invoke-static {v2, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1069
    .line 1070
    .line 1071
    invoke-static {v2}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 1072
    .line 1073
    .line 1074
    move-result-object v2

    .line 1075
    new-instance v4, Lcom/apple/android/music/collection/mediaapi/fragment/p;

    .line 1076
    .line 1077
    invoke-direct {v4, v8, v9, v0, v3}, Lcom/apple/android/music/collection/mediaapi/fragment/p;-><init>(JLcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;Lkotlin/coroutines/Continuation;)V

    .line 1078
    .line 1079
    .line 1080
    const/4 v6, 0x3

    .line 1081
    invoke-static {v2, v3, v3, v4, v6}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 1082
    .line 1083
    .line 1084
    move-result-object v2

    .line 1085
    new-instance v3, LSa/C;

    .line 1086
    .line 1087
    invoke-direct {v3, v1}, LSa/C;-><init>(I)V

    .line 1088
    .line 1089
    .line 1090
    invoke-virtual {v2, v3}, LNj/x0;->G(Loi/l;)LNj/a0;

    .line 1091
    .line 1092
    .line 1093
    goto :goto_21

    .line 1094
    :cond_41
    invoke-static {v4}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 1095
    .line 1096
    .line 1097
    throw v3

    .line 1098
    :cond_42
    add-int/2addr v11, v1

    .line 1099
    goto/16 :goto_1e

    .line 1100
    .line 1101
    :cond_43
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 1102
    .line 1103
    .line 1104
    :cond_44
    :goto_21
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->v1()V

    .line 1105
    .line 1106
    .line 1107
    if-nez v5, :cond_46

    .line 1108
    .line 1109
    invoke-virtual {v0}, Lcom/apple/android/music/common/BaseActivityFragment;->invalidateOptionsMenu()V

    .line 1110
    .line 1111
    .line 1112
    goto :goto_22

    .line 1113
    :cond_45
    invoke-virtual {v0}, Lcom/apple/android/music/common/fragment/a;->initLoadContent()Z

    .line 1114
    .line 1115
    .line 1116
    invoke-virtual {v0}, Lcom/apple/android/music/common/BaseActivityFragment;->invalidateOptionsMenu()V

    .line 1117
    .line 1118
    .line 1119
    :cond_46
    :goto_22
    iget-object v0, v0, Lcom/apple/android/music/common/BaseActivityFragment;->metricsPageRenderEvent:Lcom/apple/android/music/figarometrics/events/PageRenderEvent;

    .line 1120
    .line 1121
    if-eqz v0, :cond_47

    .line 1122
    .line 1123
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 1124
    .line 1125
    .line 1126
    move-result-wide v1

    .line 1127
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->setPrimaryDataParseEndTime(J)V

    .line 1128
    .line 1129
    .line 1130
    :cond_47
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1131
    .line 1132
    return-object v0

    .line 1133
    :cond_48
    invoke-static {v4}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 1134
    .line 1135
    .line 1136
    throw v3

    .line 1137
    :cond_49
    invoke-static {v4}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 1138
    .line 1139
    .line 1140
    throw v3

    .line 1141
    :cond_4a
    invoke-static {v4}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 1142
    .line 1143
    .line 1144
    throw v3

    .line 1145
    :cond_4b
    invoke-static {v4}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 1146
    .line 1147
    .line 1148
    throw v3

    .line 1149
    :cond_4c
    invoke-static {v4}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 1150
    .line 1151
    .line 1152
    throw v3

    .line 1153
    :cond_4d
    invoke-static {v4}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 1154
    .line 1155
    .line 1156
    throw v3
.end method

.method public static x1(Lcom/apple/android/music/mediaapi/models/Album;I)Z
    .locals 6

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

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
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getTrackCount()Ljava/lang/Integer;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move v0, v1

    .line 20
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    instance-of v3, v2, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 25
    .line 26
    const/4 v4, 0x0

    .line 27
    if-eqz v3, :cond_1

    .line 28
    .line 29
    check-cast v2, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_1
    move-object v2, v4

    .line 33
    :goto_1
    if-eqz v2, :cond_2

    .line 34
    .line 35
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;->getLibraryItemCount()I

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    goto :goto_2

    .line 40
    :cond_2
    move v2, v1

    .line 41
    :goto_2
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    instance-of v5, v3, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 46
    .line 47
    if-eqz v5, :cond_3

    .line 48
    .line 49
    check-cast v3, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 50
    .line 51
    goto :goto_3

    .line 52
    :cond_3
    move-object v3, v4

    .line 53
    :goto_3
    if-eqz v3, :cond_4

    .line 54
    .line 55
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;->getDownloadedItemCount()I

    .line 56
    .line 57
    .line 58
    move-result v3

    .line 59
    goto :goto_4

    .line 60
    :cond_4
    move v3, v1

    .line 61
    :goto_4
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    instance-of v5, p0, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 66
    .line 67
    if-eqz v5, :cond_5

    .line 68
    .line 69
    move-object v4, p0

    .line 70
    check-cast v4, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 71
    .line 72
    :cond_5
    if-eqz v4, :cond_6

    .line 73
    .line 74
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;->getAvailableItemCount()I

    .line 75
    .line 76
    .line 77
    move-result p0

    .line 78
    goto :goto_5

    .line 79
    :cond_6
    move p0, v1

    .line 80
    :goto_5
    const/4 v4, 0x1

    .line 81
    if-ne p1, v4, :cond_7

    .line 82
    .line 83
    if-lez v2, :cond_8

    .line 84
    .line 85
    if-lez v3, :cond_8

    .line 86
    .line 87
    if-lez p0, :cond_8

    .line 88
    .line 89
    if-ne p0, v3, :cond_8

    .line 90
    .line 91
    goto :goto_6

    .line 92
    :cond_7
    if-lez v0, :cond_8

    .line 93
    .line 94
    if-lez v3, :cond_8

    .line 95
    .line 96
    if-lez p0, :cond_8

    .line 97
    .line 98
    if-ne p0, v3, :cond_8

    .line 99
    .line 100
    :goto_6
    return v4

    .line 101
    :cond_8
    return v1
.end method


# virtual methods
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
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Album;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-virtual {v2}, Llb/a;->f()Lmb/a;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    check-cast v2, Lmb/b;

    .line 25
    .line 26
    invoke-virtual {v2, v0}, Lmb/b;->h(Landroid/content/Context;)Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-nez v0, :cond_2

    .line 31
    .line 32
    if-eqz v1, :cond_1

    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getLaunchMode()I

    .line 39
    .line 40
    .line 41
    move-result p0

    .line 42
    invoke-static {v1, p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->x1(Lcom/apple/android/music/mediaapi/models/Album;I)Z

    .line 43
    .line 44
    .line 45
    move-result p0

    .line 46
    if-eqz p0, :cond_1

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 50
    return p0

    .line 51
    :cond_2
    :goto_1
    const/4 p0, 0x1

    .line 52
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
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->getMetricPageId()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const-string p0, "Album_"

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
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->b:Ljava/util/HashMap;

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
    .locals 3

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
    const-string v1, "adamId"

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    :goto_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    if-eqz v1, :cond_1

    .line 20
    .line 21
    const-string v2, "launchMode"

    .line 22
    .line 23
    invoke-virtual {v1, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    goto :goto_1

    .line 28
    :cond_1
    const/4 v1, 0x0

    .line 29
    :goto_1
    const/4 v2, 0x1

    .line 30
    if-ne v1, v2, :cond_2

    .line 31
    .line 32
    const-string p0, "LibraryItem"

    .line 33
    .line 34
    return-object p0

    .line 35
    :cond_2
    if-nez v0, :cond_3

    .line 36
    .line 37
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->a:Ljava/lang/String;

    .line 38
    .line 39
    return-object p0

    .line 40
    :cond_3
    return-object v0
.end method

.method public final getMetricPageType()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "Album"

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMetricPageUrl()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, ""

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
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->f:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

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
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->V:Lai/t;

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
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    new-instance v2, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment$observeChangesForNavigationFragment$1;

    .line 13
    .line 14
    invoke-direct {v2, p0, v1}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment$observeChangesForNavigationFragment$1;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;Landroidx/lifecycle/C;)V

    .line 15
    .line 16
    .line 17
    const/16 p0, 0x3f

    .line 18
    .line 19
    invoke-interface {v0, p0, v2}, Lcom/apple/android/music/viewmodel/d;->observeEvent(ILcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method public final onActivityCreated(Landroid/os/Bundle;)V
    .locals 12
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    const/4 v0, 0x4

    .line 2
    invoke-super {p0, p1}, Landroidx/fragment/app/o;->onActivityCreated(Landroid/os/Bundle;)V

    .line 3
    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    sget v1, Lm7/f;->k:I

    .line 10
    .line 11
    invoke-static {}, Lm7/f$a;->d()Lm7/f;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {p1, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->updateColorScheme(Lm7/f;)V

    .line 16
    .line 17
    .line 18
    new-instance p1, Lb8/c;

    .line 19
    .line 20
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireActivity()Landroidx/fragment/app/t;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    const-string v2, "requireActivity(...)"

    .line 25
    .line 26
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    iget-object v3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->W:Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment$e;

    .line 30
    .line 31
    invoke-direct {p1, v1, v3}, Lb8/c;-><init>(Landroidx/fragment/app/t;Lb8/c$a;)V

    .line 32
    .line 33
    .line 34
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->x:Lb8/c;

    .line 35
    .line 36
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->isAddMusicMode()Z

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    invoke-virtual {p1, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->setAddMusicMode(Z)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 48
    .line 49
    .line 50
    move-result-object v5

    .line 51
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 52
    .line 53
    .line 54
    move-result-object v6

    .line 55
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->isAddMusicMode()Z

    .line 56
    .line 57
    .line 58
    move-result v7

    .line 59
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getPlaylistSession()LJ9/a;

    .line 64
    .line 65
    .line 66
    move-result-object v8

    .line 67
    iget-object v9, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->x:Lb8/c;

    .line 68
    .line 69
    const/4 p1, 0x0

    .line 70
    if-eqz v9, :cond_e

    .line 71
    .line 72
    new-instance v3, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment$c;

    .line 73
    .line 74
    move-object v4, p0

    .line 75
    invoke-direct/range {v3 .. v9}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment$c;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;Landroidx/lifecycle/C;ZLJ9/a;Lb8/c;)V

    .line 76
    .line 77
    .line 78
    iput-object v3, v4, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->j:Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment$c;

    .line 79
    .line 80
    new-instance v5, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;

    .line 81
    .line 82
    invoke-virtual {v4}, Landroidx/fragment/app/o;->requireActivity()Landroidx/fragment/app/t;

    .line 83
    .line 84
    .line 85
    move-result-object v6

    .line 86
    invoke-static {v6, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    iget-object v7, v4, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->j:Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment$c;

    .line 90
    .line 91
    if-eqz v7, :cond_d

    .line 92
    .line 93
    new-instance v8, Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 94
    .line 95
    invoke-virtual {v4}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    const-string v1, "requireContext(...)"

    .line 100
    .line 101
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {v4}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->isAddMusicMode()Z

    .line 105
    .line 106
    .line 107
    move-result v1

    .line 108
    invoke-virtual {v4}, Lcom/apple/android/music/common/BaseActivityFragment;->isDownloadedMusicMode()Z

    .line 109
    .line 110
    .line 111
    move-result v2

    .line 112
    invoke-virtual {v4}, Lcom/apple/android/music/common/BaseActivityFragment;->getPlaylistSession()LJ9/a;

    .line 113
    .line 114
    .line 115
    move-result-object v3

    .line 116
    if-eqz v3, :cond_0

    .line 117
    .line 118
    invoke-interface {v3}, LJ9/a;->C()Z

    .line 119
    .line 120
    .line 121
    move-result v3

    .line 122
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 123
    .line 124
    .line 125
    move-result-object v3

    .line 126
    goto :goto_0

    .line 127
    :cond_0
    move-object v3, p1

    .line 128
    :goto_0
    invoke-direct {v8, p0, v1, v2, v3}, Lcom/apple/android/music/collection/mediaapi/controller/b;-><init>(Landroid/content/Context;ZZLjava/lang/Boolean;)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {v4}, Lcom/apple/android/music/common/BaseActivityFragment;->getFloatingElementsViewModel()Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 132
    .line 133
    .line 134
    move-result-object v9

    .line 135
    invoke-virtual {v4}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 136
    .line 137
    .line 138
    move-result-object v10

    .line 139
    invoke-virtual {v4}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 140
    .line 141
    .line 142
    move-result-object v11

    .line 143
    const-string p0, "getViewLifecycleOwner(...)"

    .line 144
    .line 145
    invoke-static {v11, p0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    invoke-direct/range {v5 .. v11}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;-><init>(Le/i;Lo7/A;Lcom/apple/android/music/collection/mediaapi/controller/b;Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;Landroid/os/Bundle;Landroidx/lifecycle/C;)V

    .line 149
    .line 150
    .line 151
    iput-object v5, v4, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->h:Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;

    .line 152
    .line 153
    iget-object v1, v4, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->f:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 154
    .line 155
    const-string v2, "recyclerView"

    .line 156
    .line 157
    if-eqz v1, :cond_c

    .line 158
    .line 159
    invoke-virtual {v5}, Lcom/airbnb/epoxy/r;->getAdapter()Lcom/airbnb/epoxy/s;

    .line 160
    .line 161
    .line 162
    move-result-object v3

    .line 163
    invoke-virtual {v1, v3}, Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$f;)V

    .line 164
    .line 165
    .line 166
    invoke-virtual {v4}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->isAddMusicMode()Z

    .line 167
    .line 168
    .line 169
    move-result v1

    .line 170
    if-nez v1, :cond_3

    .line 171
    .line 172
    sget-object v1, LIa/d;->a:Landroid/graphics/drawable/Drawable;

    .line 173
    .line 174
    iget-object v1, v4, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->f:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 175
    .line 176
    if-eqz v1, :cond_2

    .line 177
    .line 178
    iget-object v2, v4, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->h:Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;

    .line 179
    .line 180
    if-eqz v2, :cond_1

    .line 181
    .line 182
    invoke-static {v1, v2}, LIa/d$a;->b(Landroidx/recyclerview/widget/RecyclerView;LHa/a;)V

    .line 183
    .line 184
    .line 185
    goto :goto_1

    .line 186
    :cond_1
    const-string p0, "albumPageController"

    .line 187
    .line 188
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 189
    .line 190
    .line 191
    throw p1

    .line 192
    :cond_2
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 193
    .line 194
    .line 195
    throw p1

    .line 196
    :cond_3
    :goto_1
    invoke-virtual {v4}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 197
    .line 198
    .line 199
    move-result-object v1

    .line 200
    const/4 v2, 0x0

    .line 201
    if-eqz v1, :cond_4

    .line 202
    .line 203
    const-string v3, "intent_key_fragments_to_pop"

    .line 204
    .line 205
    invoke-virtual {v1, v3, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 206
    .line 207
    .line 208
    move-result v2

    .line 209
    :cond_4
    iput v2, v4, Lcom/apple/android/music/common/BaseActivityFragment;->numOfFragmentsToPop:I

    .line 210
    .line 211
    invoke-virtual {v4}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 212
    .line 213
    .line 214
    move-result-object v1

    .line 215
    invoke-virtual {v4}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 216
    .line 217
    .line 218
    move-result-object v2

    .line 219
    invoke-virtual {v1, v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->withArguments(Landroid/os/Bundle;)V

    .line 220
    .line 221
    .line 222
    invoke-virtual {v4}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 223
    .line 224
    .line 225
    move-result-object v1

    .line 226
    instance-of v1, v1, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 227
    .line 228
    if-eqz v1, :cond_5

    .line 229
    .line 230
    new-instance v1, Ljava/lang/ref/WeakReference;

    .line 231
    .line 232
    invoke-virtual {v4}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 233
    .line 234
    .line 235
    move-result-object v2

    .line 236
    const-string v3, "null cannot be cast to non-null type com.apple.android.music.common.activity.BaseActivity"

    .line 237
    .line 238
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 239
    .line 240
    .line 241
    check-cast v2, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 242
    .line 243
    iget-object v2, v2, Lcom/apple/android/music/common/activity/BaseActivity;->q0:Lt8/e;

    .line 244
    .line 245
    invoke-direct {v1, v2}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 246
    .line 247
    .line 248
    :cond_5
    iget-object v1, v4, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->l:Lcom/apple/android/music/common/views/Loader;

    .line 249
    .line 250
    const-string v2, "loaderView"

    .line 251
    .line 252
    if-eqz v1, :cond_b

    .line 253
    .line 254
    invoke-virtual {v1}, Lcom/apple/android/music/common/views/Loader;->isShown()Z

    .line 255
    .line 256
    .line 257
    move-result v1

    .line 258
    if-nez v1, :cond_7

    .line 259
    .line 260
    iget-object v1, v4, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->l:Lcom/apple/android/music/common/views/Loader;

    .line 261
    .line 262
    if-eqz v1, :cond_6

    .line 263
    .line 264
    const/4 v2, 0x1

    .line 265
    invoke-virtual {v1, v2}, Lcom/apple/android/music/common/views/Loader;->e(Z)V

    .line 266
    .line 267
    .line 268
    goto :goto_2

    .line 269
    :cond_6
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 270
    .line 271
    .line 272
    throw p1

    .line 273
    :cond_7
    :goto_2
    invoke-virtual {v4}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 274
    .line 275
    .line 276
    move-result-object v1

    .line 277
    if-eqz v1, :cond_8

    .line 278
    .line 279
    const-string v2, "intent_destination_id"

    .line 280
    .line 281
    const v3, 0x7f0a02f3

    .line 282
    .line 283
    .line 284
    invoke-virtual {v1, v2, v3}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 285
    .line 286
    .line 287
    move-result v1

    .line 288
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 289
    .line 290
    .line 291
    move-result-object v1

    .line 292
    goto :goto_3

    .line 293
    :cond_8
    move-object v1, p1

    .line 294
    :goto_3
    if-nez v1, :cond_9

    .line 295
    .line 296
    goto :goto_4

    .line 297
    :cond_9
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 298
    .line 299
    .line 300
    move-result v1

    .line 301
    const v2, 0x7f0a0098

    .line 302
    .line 303
    .line 304
    if-ne v1, v2, :cond_a

    .line 305
    .line 306
    invoke-virtual {v4}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 307
    .line 308
    .line 309
    move-result-object v1

    .line 310
    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->loadAlbumBySong()Landroidx/lifecycle/H;

    .line 311
    .line 312
    .line 313
    move-result-object v1

    .line 314
    invoke-virtual {v4}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 315
    .line 316
    .line 317
    move-result-object v2

    .line 318
    new-instance v3, LSb/K1;

    .line 319
    .line 320
    const/4 v5, 0x2

    .line 321
    invoke-direct {v3, v4, v5}, LSb/K1;-><init>(Ljava/lang/Object;I)V

    .line 322
    .line 323
    .line 324
    new-instance v5, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment$sam$androidx_lifecycle_Observer$0;

    .line 325
    .line 326
    invoke-direct {v5, v3}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 327
    .line 328
    .line 329
    invoke-virtual {v1, v2, v5}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 330
    .line 331
    .line 332
    :cond_a
    :goto_4
    invoke-virtual {v4}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 333
    .line 334
    .line 335
    move-result-object v1

    .line 336
    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getSaveRecyclerViewStatusLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 337
    .line 338
    .line 339
    move-result-object v1

    .line 340
    invoke-virtual {v4}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 341
    .line 342
    .line 343
    move-result-object v2

    .line 344
    new-instance v3, LSb/F5;

    .line 345
    .line 346
    invoke-direct {v3, v4, v0}, LSb/F5;-><init>(Ljava/lang/Object;I)V

    .line 347
    .line 348
    .line 349
    new-instance v5, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment$sam$androidx_lifecycle_Observer$0;

    .line 350
    .line 351
    invoke-direct {v5, v3}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 352
    .line 353
    .line 354
    invoke-virtual {v1, v2, v5}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 355
    .line 356
    .line 357
    sget-object v1, Lja/c;->X:Lai/t;

    .line 358
    .line 359
    invoke-virtual {v1}, Lai/t;->getValue()Ljava/lang/Object;

    .line 360
    .line 361
    .line 362
    move-result-object v1

    .line 363
    check-cast v1, LQj/x0;

    .line 364
    .line 365
    const/4 v2, 0x3

    .line 366
    invoke-static {v1, p1, v2}, Landroidx/lifecycle/n;->b(LQj/g;Lei/e;I)Landroidx/lifecycle/CoroutineLiveData;

    .line 367
    .line 368
    .line 369
    move-result-object v1

    .line 370
    invoke-virtual {v4}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 371
    .line 372
    .line 373
    move-result-object v3

    .line 374
    iget-object v5, v4, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->Y:Lcom/apple/android/music/collection/mediaapi/fragment/j;

    .line 375
    .line 376
    invoke-virtual {v1, v3, v5}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 377
    .line 378
    .line 379
    invoke-virtual {v4}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 380
    .line 381
    .line 382
    move-result-object v1

    .line 383
    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getResult()Landroidx/lifecycle/H;

    .line 384
    .line 385
    .line 386
    move-result-object v1

    .line 387
    invoke-virtual {v4}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 388
    .line 389
    .line 390
    move-result-object v3

    .line 391
    new-instance v5, LZ/k;

    .line 392
    .line 393
    invoke-direct {v5, v4, v0}, LZ/k;-><init>(Ljava/lang/Object;I)V

    .line 394
    .line 395
    .line 396
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment$sam$androidx_lifecycle_Observer$0;

    .line 397
    .line 398
    invoke-direct {v0, v5}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 399
    .line 400
    .line 401
    invoke-virtual {v1, v3, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 402
    .line 403
    .line 404
    invoke-virtual {v4}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 405
    .line 406
    .line 407
    move-result-object v0

    .line 408
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getErrorLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 409
    .line 410
    .line 411
    move-result-object v0

    .line 412
    invoke-virtual {v4}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 413
    .line 414
    .line 415
    move-result-object v1

    .line 416
    iget-object v3, v4, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->X:Lcom/apple/android/music/collection/mediaapi/fragment/i;

    .line 417
    .line 418
    invoke-virtual {v0, v1, v3}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 419
    .line 420
    .line 421
    invoke-virtual {v4}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 422
    .line 423
    .line 424
    move-result-object v0

    .line 425
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getInvalidateOptionsMenuLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 426
    .line 427
    .line 428
    move-result-object v0

    .line 429
    invoke-virtual {v4}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 430
    .line 431
    .line 432
    move-result-object v1

    .line 433
    iget-object v3, v4, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->Z:Lcom/apple/android/music/collection/mediaapi/fragment/k;

    .line 434
    .line 435
    invoke-virtual {v0, v1, v3}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 436
    .line 437
    .line 438
    invoke-virtual {v4}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 439
    .line 440
    .line 441
    move-result-object v0

    .line 442
    invoke-static {v0, p0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 443
    .line 444
    .line 445
    invoke-static {v0}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 446
    .line 447
    .line 448
    move-result-object p0

    .line 449
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/fragment/l;

    .line 450
    .line 451
    invoke-direct {v0, v4, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/l;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;Lkotlin/coroutines/Continuation;)V

    .line 452
    .line 453
    .line 454
    invoke-static {p0, p1, p1, v0, v2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 455
    .line 456
    .line 457
    invoke-virtual {v4}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 458
    .line 459
    .line 460
    move-result-object p0

    .line 461
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->loadAlbumData()V

    .line 462
    .line 463
    .line 464
    return-void

    .line 465
    :cond_b
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 466
    .line 467
    .line 468
    throw p1

    .line 469
    :cond_c
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 470
    .line 471
    .line 472
    throw p1

    .line 473
    :cond_d
    const-string p0, "albumCallbacks"

    .line 474
    .line 475
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 476
    .line 477
    .line 478
    throw p1

    .line 479
    :cond_e
    const-string p0, "previewPlayer"

    .line 480
    .line 481
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 482
    .line 483
    .line 484
    throw p1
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
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->k:Lcom/apple/android/music/collection/mediaapi/fragment/B;

    .line 7
    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/B;->c(Lcom/apple/android/music/medialibrary/events/AddToLibraryFailedMLEvent;)V

    .line 11
    .line 12
    .line 13
    :cond_0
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
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->k:Lcom/apple/android/music/collection/mediaapi/fragment/B;

    .line 7
    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/B;->d(Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public final onBottomSheetCollapsed()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onBottomSheetCollapsed()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->h:Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;

    .line 5
    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->restartMotion()V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    const-string p0, "albumPageController"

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
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onBottomSheetExpanded()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->h:Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;

    .line 5
    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->pauseMotion()V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    const-string p0, "albumPageController"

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

.method public final onBrowserConnected(LJ4/x;)V
    .locals 1

    .line 1
    const-string v0, "mediaBrowser"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->v1()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 3

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-static {p0}, Lia/a;->a(Lia/a$a;)V

    .line 5
    .line 6
    .line 7
    new-instance v0, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;

    .line 8
    .line 9
    invoke-direct {v0, p0}, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;-><init>(LN8/q;)V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->metricsPageRenderEvent:Lcom/apple/android/music/figarometrics/events/PageRenderEvent;

    .line 13
    .line 14
    if-nez p1, :cond_0

    .line 15
    .line 16
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 17
    .line 18
    .line 19
    move-result-wide v1

    .line 20
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->setPageRequestTime(J)V

    .line 21
    .line 22
    .line 23
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->T:Landroidx/lifecycle/d0;

    .line 24
    .line 25
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    check-cast p0, Lcom/apple/android/music/common/BaseActivityFragmentViewModel;

    .line 30
    .line 31
    return-void
.end method

.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 5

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
    const-string p3, "album_detail"

    .line 10
    .line 11
    invoke-virtual {p0, p3}, Lcom/apple/android/music/common/BaseActivityFragment;->pushPlayActivityFeatureName(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    sget-object p3, Landroidx/databinding/g;->b:Lq8/W2;

    .line 15
    .line 16
    const v0, 0x7f0d0051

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
    check-cast p1, Lq8/p0;

    .line 25
    .line 26
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->e:Lq8/p0;

    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->isAddMusicMode()Z

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    const/4 p2, 0x1

    .line 33
    const/4 p3, 0x0

    .line 34
    const-string v0, "mBinding"

    .line 35
    .line 36
    if-nez p1, :cond_1

    .line 37
    .line 38
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->e:Lq8/p0;

    .line 39
    .line 40
    if-eqz p1, :cond_0

    .line 41
    .line 42
    sget-object v2, Lp1/i1$c;->a:Lp1/i1$c;

    .line 43
    .line 44
    iget-object p1, p1, Lq8/p0;->Z:Landroidx/compose/ui/platform/ComposeView;

    .line 45
    .line 46
    invoke-virtual {p1, v2}, Lp1/a;->setViewCompositionStrategy(Lp1/i1;)V

    .line 47
    .line 48
    .line 49
    new-instance v2, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment$d;

    .line 50
    .line 51
    invoke-direct {v2, p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment$d;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;)V

    .line 52
    .line 53
    .line 54
    new-instance v3, LH0/h;

    .line 55
    .line 56
    const v4, 0x1eee6e77

    .line 57
    .line 58
    .line 59
    invoke-direct {v3, v4, v2, p2}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p1, v3}, Landroidx/compose/ui/platform/ComposeView;->setContent(Loi/p;)V

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_0
    invoke-static {v0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    throw p3

    .line 70
    :cond_1
    :goto_0
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->e:Lq8/p0;

    .line 71
    .line 72
    if-eqz p1, :cond_f

    .line 73
    .line 74
    iget-object v2, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 75
    .line 76
    instance-of v3, v2, Landroid/view/ViewGroup;

    .line 77
    .line 78
    if-eqz v3, :cond_2

    .line 79
    .line 80
    check-cast v2, Landroid/view/ViewGroup;

    .line 81
    .line 82
    goto :goto_1

    .line 83
    :cond_2
    move-object v2, p3

    .line 84
    :goto_1
    iput-object v2, p0, Lcom/apple/android/music/common/fragment/a;->rootView:Landroid/view/ViewGroup;

    .line 85
    .line 86
    iget-object p1, p1, Lq8/p0;->c0:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 87
    .line 88
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->f:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 89
    .line 90
    invoke-virtual {p0, v1}, Lcom/apple/android/music/common/BaseActivityFragment;->setDisplayOfflineBanner(Z)V

    .line 91
    .line 92
    .line 93
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->e:Lq8/p0;

    .line 94
    .line 95
    if-eqz p1, :cond_e

    .line 96
    .line 97
    iget-object p1, p1, Lq8/p0;->Y:Lcom/apple/android/music/library/FastScroller;

    .line 98
    .line 99
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->g:Lcom/apple/android/music/library/FastScroller;

    .line 100
    .line 101
    const-string v2, "fastScroller"

    .line 102
    .line 103
    if-eqz p1, :cond_d

    .line 104
    .line 105
    iget-object v3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->f:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 106
    .line 107
    const-string v4, "recyclerView"

    .line 108
    .line 109
    if-eqz v3, :cond_c

    .line 110
    .line 111
    invoke-virtual {p1, v3}, Lcom/apple/android/music/library/FastScroller;->setRecyclerView(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 112
    .line 113
    .line 114
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->g:Lcom/apple/android/music/library/FastScroller;

    .line 115
    .line 116
    if-eqz p1, :cond_b

    .line 117
    .line 118
    invoke-virtual {p1, v1}, Landroid/view/View;->setActivated(Z)V

    .line 119
    .line 120
    .line 121
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->g:Lcom/apple/android/music/library/FastScroller;

    .line 122
    .line 123
    if-eqz p1, :cond_a

    .line 124
    .line 125
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->f:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 126
    .line 127
    if-eqz v1, :cond_9

    .line 128
    .line 129
    new-instance v3, Lcom/apple/android/music/library/FastScroller$d;

    .line 130
    .line 131
    invoke-direct {v3, v1, p1}, Lcom/apple/android/music/library/FastScroller$d;-><init>(Landroidx/recyclerview/widget/RecyclerView;Lcom/apple/android/music/library/FastScroller;)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 135
    .line 136
    .line 137
    move-result v1

    .line 138
    if-eqz v1, :cond_3

    .line 139
    .line 140
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 141
    .line 142
    .line 143
    move-result v1

    .line 144
    iput v1, v3, Lcom/apple/android/music/library/FastScroller$d;->c:I

    .line 145
    .line 146
    :cond_3
    invoke-virtual {p1, v3}, Lcom/apple/android/music/library/FastScroller;->setScrollListener(Lcom/apple/android/music/library/FastScroller$d;)V

    .line 147
    .line 148
    .line 149
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->f:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 150
    .line 151
    if-eqz p1, :cond_8

    .line 152
    .line 153
    new-instance v1, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 154
    .line 155
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 156
    .line 157
    .line 158
    invoke-direct {v1, p2}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(I)V

    .line 159
    .line 160
    .line 161
    invoke-virtual {p1, v1}, Lcom/airbnb/epoxy/EpoxyRecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$n;)V

    .line 162
    .line 163
    .line 164
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->e:Lq8/p0;

    .line 165
    .line 166
    if-eqz p1, :cond_7

    .line 167
    .line 168
    iget-object p2, p1, Lq8/p0;->a0:Lq8/Vf;

    .line 169
    .line 170
    iget-object p2, p2, Lq8/Vf;->X:Lcom/apple/android/music/common/views/Loader;

    .line 171
    .line 172
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->l:Lcom/apple/android/music/common/views/Loader;

    .line 173
    .line 174
    iget-object p1, p1, Lq8/p0;->b0:Lq8/T0;

    .line 175
    .line 176
    iget-object p1, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 177
    .line 178
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->y:Landroid/view/View;

    .line 179
    .line 180
    invoke-static {}, Lja/c;->c()Z

    .line 181
    .line 182
    .line 183
    move-result p1

    .line 184
    if-eqz p1, :cond_5

    .line 185
    .line 186
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->e:Lq8/p0;

    .line 187
    .line 188
    if-eqz p1, :cond_4

    .line 189
    .line 190
    iget-object p1, p1, Lq8/p0;->X:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 191
    .line 192
    const/16 p2, 0x8

    .line 193
    .line 194
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 195
    .line 196
    .line 197
    goto :goto_2

    .line 198
    :cond_4
    invoke-static {v0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 199
    .line 200
    .line 201
    throw p3

    .line 202
    :cond_5
    :goto_2
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->g:Lcom/apple/android/music/library/FastScroller;

    .line 203
    .line 204
    if-eqz p1, :cond_6

    .line 205
    .line 206
    invoke-virtual {p1}, Landroid/view/View;->bringToFront()V

    .line 207
    .line 208
    .line 209
    new-instance p1, Lk7/e;

    .line 210
    .line 211
    invoke-direct {p1}, Lk7/e;-><init>()V

    .line 212
    .line 213
    .line 214
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->H:Lk7/e;

    .line 215
    .line 216
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 217
    .line 218
    .line 219
    move-result-object p1

    .line 220
    invoke-static {p1}, Lcom/apple/android/music/metrics/b;->p(Ljava/lang/Object;)LN8/q;

    .line 221
    .line 222
    .line 223
    move-result-object p1

    .line 224
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->L:LN8/q;

    .line 225
    .line 226
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/fragment/B;

    .line 227
    .line 228
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 229
    .line 230
    .line 231
    move-result-object p2

    .line 232
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 233
    .line 234
    .line 235
    move-result-object p3

    .line 236
    invoke-static {p3}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 237
    .line 238
    .line 239
    move-result-object p3

    .line 240
    invoke-direct {p1, p2, p3}, Lcom/apple/android/music/collection/mediaapi/fragment/B;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/g;Lu3/a;)V

    .line 241
    .line 242
    .line 243
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->k:Lcom/apple/android/music/collection/mediaapi/fragment/B;

    .line 244
    .line 245
    iget-object p0, p0, Lcom/apple/android/music/common/fragment/a;->rootView:Landroid/view/ViewGroup;

    .line 246
    .line 247
    return-object p0

    .line 248
    :cond_6
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 249
    .line 250
    .line 251
    throw p3

    .line 252
    :cond_7
    invoke-static {v0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 253
    .line 254
    .line 255
    throw p3

    .line 256
    :cond_8
    invoke-static {v4}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 257
    .line 258
    .line 259
    throw p3

    .line 260
    :cond_9
    invoke-static {v4}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 261
    .line 262
    .line 263
    throw p3

    .line 264
    :cond_a
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 265
    .line 266
    .line 267
    throw p3

    .line 268
    :cond_b
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 269
    .line 270
    .line 271
    throw p3

    .line 272
    :cond_c
    invoke-static {v4}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 273
    .line 274
    .line 275
    throw p3

    .line 276
    :cond_d
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 277
    .line 278
    .line 279
    throw p3

    .line 280
    :cond_e
    invoke-static {v0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 281
    .line 282
    .line 283
    throw p3

    .line 284
    :cond_f
    invoke-static {v0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 285
    .line 286
    .line 287
    throw p3
.end method

.method public final onDestroy()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onDestroy()V

    .line 2
    .line 3
    .line 4
    invoke-static {p0}, Lia/a;->f(Lia/a$a;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final onDestroyView()V
    .locals 3

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onDestroyView()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->x:Lb8/c;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    iget-object v2, v0, Lb8/c;->b:Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;

    .line 10
    .line 11
    invoke-virtual {v2}, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->stop()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Lb8/c;->c()V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->x:Lb8/c;

    .line 18
    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    invoke-virtual {v0}, Lb8/c;->b()V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const-string p0, "previewPlayer"

    .line 26
    .line 27
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    throw v1

    .line 31
    :cond_1
    :goto_0
    sget v0, Lm7/f;->k:I

    .line 32
    .line 33
    invoke-static {}, Lm7/f$a;->d()Lm7/f;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    invoke-virtual {v2, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->updateColorScheme(Lm7/f;)V

    .line 42
    .line 43
    .line 44
    const/4 v0, 0x0

    .line 45
    iput-boolean v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->d:Z

    .line 46
    .line 47
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->h:Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;

    .line 48
    .line 49
    if-eqz p0, :cond_2

    .line 50
    .line 51
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->clear()V

    .line 52
    .line 53
    .line 54
    return-void

    .line 55
    :cond_2
    const-string p0, "albumPageController"

    .line 56
    .line 57
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    throw v1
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
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->k:Lcom/apple/android/music/collection/mediaapi/fragment/B;

    .line 10
    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/B;->c:Lcom/apple/android/music/collection/mediaapi/fragment/z;

    .line 14
    .line 15
    invoke-virtual {p1}, Lcom/apple/android/music/download/events/DownloadServiceProgressAvailableEvent;->a()LDh/b;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    if-eqz p1, :cond_0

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
    .locals 6

    .line 1
    const-string v0, "item"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Album;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Album;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Album;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    if-eqz v0, :cond_2

    .line 41
    .line 42
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 43
    .line 44
    .line 45
    :cond_2
    invoke-interface {p1}, Landroid/view/MenuItem;->getItemId()I

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    const/4 v1, 0x0

    .line 50
    const-string v2, "albumPageController"

    .line 51
    .line 52
    const/4 v3, 0x0

    .line 53
    const/4 v4, 0x1

    .line 54
    sparse-switch v0, :sswitch_data_0

    .line 55
    .line 56
    .line 57
    invoke-super {p0, p1}, Landroidx/fragment/app/o;->onOptionsItemSelected(Landroid/view/MenuItem;)Z

    .line 58
    .line 59
    .line 60
    move-result p0

    .line 61
    return p0

    .line 62
    :sswitch_0
    invoke-interface {p1}, Landroid/view/MenuItem;->isEnabled()Z

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    if-eqz v0, :cond_5

    .line 67
    .line 68
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Album;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    if-eqz v0, :cond_5

    .line 77
    .line 78
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Album;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    if-eqz p1, :cond_3

    .line 87
    .line 88
    invoke-virtual {p1, v1, v3}, Lcom/apple/android/music/mediaapi/models/Album;->toCollectionItemView(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    goto :goto_0

    .line 93
    :cond_3
    move-object p1, v1

    .line 94
    :goto_0
    if-eqz p1, :cond_13

    .line 95
    .line 96
    const v0, 0x7f1409a6

    .line 97
    .line 98
    .line 99
    invoke-virtual {p0, v0}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    const-string v3, "getString(...)"

    .line 104
    .line 105
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    iget-object v3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->h:Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;

    .line 109
    .line 110
    if-eqz v3, :cond_4

    .line 111
    .line 112
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 113
    .line 114
    .line 115
    move-result-object p0

    .line 116
    const-string v1, "requireContext(...)"

    .line 117
    .line 118
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {v3, p0, p1, v0}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->shareItem(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    return v4

    .line 125
    :cond_4
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    throw v1

    .line 129
    :cond_5
    invoke-super {p0, p1}, Landroidx/fragment/app/o;->onOptionsItemSelected(Landroid/view/MenuItem;)Z

    .line 130
    .line 131
    .line 132
    move-result p0

    .line 133
    return p0

    .line 134
    :sswitch_1
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->popUntilAddMusicFragment()V

    .line 135
    .line 136
    .line 137
    return v4

    .line 138
    :sswitch_2
    invoke-interface {p1}, Landroid/view/MenuItem;->isEnabled()Z

    .line 139
    .line 140
    .line 141
    move-result v0

    .line 142
    if-eqz v0, :cond_14

    .line 143
    .line 144
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 145
    .line 146
    .line 147
    move-result-object v0

    .line 148
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Album;

    .line 149
    .line 150
    .line 151
    move-result-object v0

    .line 152
    if-eqz v0, :cond_14

    .line 153
    .line 154
    iget-boolean v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->M:Z

    .line 155
    .line 156
    if-eqz v0, :cond_14

    .line 157
    .line 158
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 159
    .line 160
    .line 161
    move-result-object p1

    .line 162
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Album;

    .line 163
    .line 164
    .line 165
    move-result-object p1

    .line 166
    if-eqz p1, :cond_6

    .line 167
    .line 168
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 169
    .line 170
    .line 171
    move-result-object p1

    .line 172
    goto :goto_1

    .line 173
    :cond_6
    move-object p1, v1

    .line 174
    :goto_1
    instance-of v0, p1, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 175
    .line 176
    if-eqz v0, :cond_7

    .line 177
    .line 178
    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 179
    .line 180
    goto :goto_2

    .line 181
    :cond_7
    move-object p1, v1

    .line 182
    :goto_2
    if-eqz p1, :cond_9

    .line 183
    .line 184
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 185
    .line 186
    .line 187
    move-result-object v0

    .line 188
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getLaunchMode()I

    .line 189
    .line 190
    .line 191
    move-result v0

    .line 192
    if-ne v0, v4, :cond_8

    .line 193
    .line 194
    move v0, v4

    .line 195
    goto :goto_3

    .line 196
    :cond_8
    move v0, v3

    .line 197
    :goto_3
    invoke-virtual {p1, v0}, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;->setStrictLibraryInstance(Z)V

    .line 198
    .line 199
    .line 200
    :cond_9
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 201
    .line 202
    .line 203
    move-result-object p1

    .line 204
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Album;

    .line 205
    .line 206
    .line 207
    move-result-object p1

    .line 208
    if-eqz p1, :cond_a

    .line 209
    .line 210
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 211
    .line 212
    .line 213
    move-result-object p1

    .line 214
    goto :goto_4

    .line 215
    :cond_a
    move-object p1, v1

    .line 216
    :goto_4
    if-eqz p1, :cond_11

    .line 217
    .line 218
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 219
    .line 220
    .line 221
    move-result p1

    .line 222
    if-nez p1, :cond_b

    .line 223
    .line 224
    goto :goto_7

    .line 225
    :cond_b
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 226
    .line 227
    .line 228
    move-result-object p1

    .line 229
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Album;

    .line 230
    .line 231
    .line 232
    move-result-object p1

    .line 233
    if-eqz p1, :cond_c

    .line 234
    .line 235
    invoke-virtual {p1, v1, v3}, Lcom/apple/android/music/mediaapi/models/Album;->toCollectionItemView(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;

    .line 236
    .line 237
    .line 238
    move-result-object p1

    .line 239
    goto :goto_5

    .line 240
    :cond_c
    move-object p1, v1

    .line 241
    :goto_5
    new-instance v0, LF9/a$b;

    .line 242
    .line 243
    invoke-direct {v0}, LF9/a$b;-><init>()V

    .line 244
    .line 245
    .line 246
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 247
    .line 248
    .line 249
    move-result-object v5

    .line 250
    invoke-virtual {v5}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getLaunchMode()I

    .line 251
    .line 252
    .line 253
    move-result v5

    .line 254
    if-ne v5, v4, :cond_d

    .line 255
    .line 256
    move v5, v4

    .line 257
    goto :goto_6

    .line 258
    :cond_d
    move v5, v3

    .line 259
    :goto_6
    iput-boolean v5, v0, LF9/a$b;->e:Z

    .line 260
    .line 261
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 262
    .line 263
    .line 264
    move-result-object v5

    .line 265
    invoke-virtual {v5}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->isShowOfflineContentOnly()Z

    .line 266
    .line 267
    .line 268
    move-result v5

    .line 269
    iput-boolean v5, v0, LF9/a$b;->a:Z

    .line 270
    .line 271
    iget-object v5, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->h:Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;

    .line 272
    .line 273
    if-eqz v5, :cond_10

    .line 274
    .line 275
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 276
    .line 277
    .line 278
    move-result-object v1

    .line 279
    if-nez v1, :cond_e

    .line 280
    .line 281
    goto :goto_8

    .line 282
    :cond_e
    new-instance v2, LF9/a;

    .line 283
    .line 284
    invoke-direct {v2, v0}, LF9/a;-><init>(LF9/a$b;)V

    .line 285
    .line 286
    .line 287
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 288
    .line 289
    .line 290
    move-result-object p0

    .line 291
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getLaunchMode()I

    .line 292
    .line 293
    .line 294
    move-result p0

    .line 295
    if-ne p0, v4, :cond_f

    .line 296
    .line 297
    move v3, v4

    .line 298
    :cond_f
    invoke-virtual {v5, v1, p1, v2, v3}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->showActionSheet(Landroidx/fragment/app/t;Lcom/apple/android/music/model/CollectionItemView;LF9/a;Z)V

    .line 299
    .line 300
    .line 301
    return v4

    .line 302
    :cond_10
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 303
    .line 304
    .line 305
    throw v1

    .line 306
    :cond_11
    :goto_7
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 307
    .line 308
    .line 309
    move-result-object p0

    .line 310
    instance-of p1, p0, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 311
    .line 312
    if-eqz p1, :cond_12

    .line 313
    .line 314
    move-object v1, p0

    .line 315
    check-cast v1, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 316
    .line 317
    :cond_12
    if-eqz v1, :cond_13

    .line 318
    .line 319
    new-instance p0, Lcom/apple/android/music/commerce/fragments/b$c;

    .line 320
    .line 321
    invoke-direct {p0}, Lcom/apple/android/music/commerce/fragments/b$c;-><init>()V

    .line 322
    .line 323
    .line 324
    const p1, 0x7f14078d

    .line 325
    .line 326
    .line 327
    invoke-virtual {v1, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 328
    .line 329
    .line 330
    move-result-object p1

    .line 331
    iput-object p1, p0, Lcom/apple/android/music/commerce/fragments/b$c;->a:Ljava/lang/String;

    .line 332
    .line 333
    const p1, 0x7f14078c

    .line 334
    .line 335
    .line 336
    invoke-virtual {v1, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 337
    .line 338
    .line 339
    move-result-object p1

    .line 340
    iput-object p1, p0, Lcom/apple/android/music/commerce/fragments/b$c;->b:Ljava/lang/String;

    .line 341
    .line 342
    invoke-virtual {v1, p0}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->l0(Lcom/apple/android/music/commerce/fragments/b$c;)V

    .line 343
    .line 344
    .line 345
    :cond_13
    :goto_8
    return v4

    .line 346
    :cond_14
    invoke-super {p0, p1}, Landroidx/fragment/app/o;->onOptionsItemSelected(Landroid/view/MenuItem;)Z

    .line 347
    .line 348
    .line 349
    move-result p0

    .line 350
    return p0

    .line 351
    :sswitch_3
    invoke-super {p0, p1}, Landroidx/fragment/app/o;->onOptionsItemSelected(Landroid/view/MenuItem;)Z

    .line 352
    .line 353
    .line 354
    move-result p0

    .line 355
    return p0

    .line 356
    nop

    .line 357
    :sswitch_data_0
    .sparse-switch
        0x102002c -> :sswitch_3
        0x7f0a007d -> :sswitch_2
        0x7f0a0772 -> :sswitch_1
        0x7f0a09cb -> :sswitch_0
    .end sparse-switch
.end method

.method public final onPause()V
    .locals 3

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/o;->onPause()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->x:Lb8/c;

    .line 5
    .line 6
    if-eqz v0, :cond_3

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getItemPreviewed()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-eqz v0, :cond_3

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getItemPreviewed()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    if-eqz v0, :cond_0

    .line 33
    .line 34
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 35
    .line 36
    invoke-virtual {v0, v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setPreviewPlaying(Ljava/lang/Boolean;)V

    .line 37
    .line 38
    .line 39
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->x:Lb8/c;

    .line 40
    .line 41
    const/4 v1, 0x0

    .line 42
    if-eqz v0, :cond_2

    .line 43
    .line 44
    iget-object v2, v0, Lb8/c;->b:Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;

    .line 45
    .line 46
    invoke-virtual {v2}, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->stop()V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0}, Lb8/c;->c()V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->isAddMusicMode()Z

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    if-eqz v0, :cond_1

    .line 57
    .line 58
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getItemPreviewed()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    invoke-virtual {v0, v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->updateItemInViewModel(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 71
    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->updateCollectionPageExtraSection()V

    .line 79
    .line 80
    .line 81
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    invoke-virtual {p0, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->setItemPreviewed(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 86
    .line 87
    .line 88
    return-void

    .line 89
    :cond_2
    const-string p0, "previewPlayer"

    .line 90
    .line 91
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    throw v1

    .line 95
    :cond_3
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
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->k:Lcom/apple/android/music/collection/mediaapi/fragment/B;

    .line 7
    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/B;->e(Lcom/apple/android/music/medialibrary/events/RemoveFromLibraryFailedMLEvent;)V

    .line 11
    .line 12
    .line 13
    :cond_0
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
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->k:Lcom/apple/android/music/collection/mediaapi/fragment/B;

    .line 7
    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/B;->f(Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;)V

    .line 11
    .line 12
    .line 13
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
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->k:Lcom/apple/android/music/collection/mediaapi/fragment/B;

    .line 7
    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/B;->g(Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction$RemoveOfflineAvailableFailedMLEvent;)V

    .line 11
    .line 12
    .line 13
    :cond_0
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
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->k:Lcom/apple/android/music/collection/mediaapi/fragment/B;

    .line 7
    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/B;->h(Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public final onResume()V
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onResume()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Album;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getActionButtonState()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    const/4 v1, 0x2

    .line 25
    if-ne v0, v1, :cond_0

    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    const/4 v1, 0x0

    .line 32
    invoke-interface {v0, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->reloadData(Z)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->invalidateOptionsMenu()V

    .line 40
    .line 41
    .line 42
    :cond_0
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
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->k:Lcom/apple/android/music/collection/mediaapi/fragment/B;

    .line 7
    .line 8
    if-eqz p0, :cond_0

    .line 9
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
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/fragment/a;->onStart()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->k:Lcom/apple/android/music/collection/mediaapi/fragment/B;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iget-object v0, v0, Lcom/apple/android/music/collection/mediaapi/fragment/B;->c:Lcom/apple/android/music/collection/mediaapi/fragment/z;

    .line 9
    .line 10
    invoke-static {v0}, Lcom/apple/android/music/download/controller/a;->q(Lt8/c;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getInstance()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->areMusicVideosAllowed()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    iget-boolean v1, p0, Lcom/apple/android/music/common/BaseActivityFragment;->areMusicVideosAllowed:Z

    .line 22
    .line 23
    if-eq v0, v1, :cond_1

    .line 24
    .line 25
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getInstance()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->areMusicVideosAllowed()Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    iput-boolean v0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->areMusicVideosAllowed:Z

    .line 34
    .line 35
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    const/4 v1, 0x0

    .line 40
    invoke-interface {v0, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->reloadData(Z)V

    .line 41
    .line 42
    .line 43
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->t1()V

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public final onStop()V
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onStop()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->k:Lcom/apple/android/music/collection/mediaapi/fragment/B;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iget-object v0, v0, Lcom/apple/android/music/collection/mediaapi/fragment/B;->c:Lcom/apple/android/music/collection/mediaapi/fragment/z;

    .line 9
    .line 10
    invoke-static {v0}, Lcom/apple/android/music/download/controller/a;->u(Lt8/c;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->y1()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_2

    .line 18
    .line 19
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->g:Lcom/apple/android/music/library/FastScroller;

    .line 20
    .line 21
    if-eqz v0, :cond_2

    .line 22
    .line 23
    invoke-virtual {v0}, Lcom/apple/android/music/library/FastScroller;->getScrollListener()Lcom/apple/android/music/library/FastScroller$d;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    if-eqz v0, :cond_2

    .line 28
    .line 29
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->f:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 30
    .line 31
    if-eqz v1, :cond_1

    .line 32
    .line 33
    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/RecyclerView;->l0(Landroidx/recyclerview/widget/RecyclerView$s;)V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    const-string p0, "recyclerView"

    .line 38
    .line 39
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    const/4 p0, 0x0

    .line 43
    throw p0

    .line 44
    :cond_2
    :goto_0
    iget-object p0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->metricsPageRenderEvent:Lcom/apple/android/music/figarometrics/events/PageRenderEvent;

    .line 45
    .line 46
    if-eqz p0, :cond_3

    .line 47
    .line 48
    sget-object v0, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 49
    .line 50
    invoke-virtual {p0}, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->collectData()V

    .line 51
    .line 52
    .line 53
    invoke-static {}, Lcom/apple/android/music/metrics/f;->f()Lcom/apple/android/music/metrics/f;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-virtual {v0, p0}, LN8/j;->d(Lcom/apple/android/music/figarometrics/events/Event;)V

    .line 58
    .line 59
    .line 60
    :cond_3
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
    invoke-super {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onSubscriptionStatusUpdateEvent(LI7/b;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p1}, LI7/b;->b()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-virtual {p1}, LI7/b;->c()Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-eqz p1, :cond_1

    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    const/4 v0, 0x0

    .line 26
    invoke-virtual {p1, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->setUpsellBannerTitle(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->h:Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;

    .line 30
    .line 31
    if-eqz p1, :cond_0

    .line 32
    .line 33
    invoke-virtual {p1, v0}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->setUpsellBannerTitle(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->refreshViews()V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :cond_0
    const-string p0, "albumPageController"

    .line 41
    .line 42
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    throw v0

    .line 46
    :cond_1
    return-void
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
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-interface {v0, p1, p2}, Lcom/apple/android/music/common/I0$b;->onTitleViewScrolled(IF)V

    .line 8
    .line 9
    .line 10
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->y1()Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    if-eqz p1, :cond_6

    .line 15
    .line 16
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->g:Lcom/apple/android/music/library/FastScroller;

    .line 17
    .line 18
    const/4 v0, 0x0

    .line 19
    const-string v1, "fastScroller"

    .line 20
    .line 21
    if-eqz p1, :cond_5

    .line 22
    .line 23
    const/high16 v2, 0x3f800000    # 1.0f

    .line 24
    .line 25
    cmpl-float p2, p2, v2

    .line 26
    .line 27
    const/4 v2, 0x1

    .line 28
    const/4 v3, 0x0

    .line 29
    if-ltz p2, :cond_1

    .line 30
    .line 31
    move v4, v2

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    move v4, v3

    .line 34
    :goto_0
    invoke-virtual {p1, v4}, Landroid/view/View;->setActivated(Z)V

    .line 35
    .line 36
    .line 37
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->g:Lcom/apple/android/music/library/FastScroller;

    .line 38
    .line 39
    if-eqz p0, :cond_4

    .line 40
    .line 41
    if-ltz p2, :cond_2

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_2
    move v2, v3

    .line 45
    :goto_1
    if-eqz v2, :cond_3

    .line 46
    .line 47
    goto :goto_2

    .line 48
    :cond_3
    const/16 v3, 0x8

    .line 49
    .line 50
    :goto_2
    invoke-virtual {p0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 51
    .line 52
    .line 53
    return-void

    .line 54
    :cond_4
    invoke-static {v1}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    throw v0

    .line 58
    :cond_5
    invoke-static {v1}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    throw v0

    .line 62
    :cond_6
    return-void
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
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->k:Lcom/apple/android/music/collection/mediaapi/fragment/B;

    .line 7
    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/B;->i(Lcom/apple/android/music/medialibrary/events/UndoRemoveFromLibraryEvent;)V

    .line 11
    .line 12
    .line 13
    :cond_0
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
    invoke-static {}, Lja/c;->c()Z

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
    new-instance v0, LVb/B;

    .line 28
    .line 29
    const/4 v1, 0x3

    .line 30
    invoke-direct {v0, p0, v1}, LVb/B;-><init>(Ljava/lang/Object;I)V

    .line 31
    .line 32
    .line 33
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment$sam$androidx_lifecycle_Observer$0;

    .line 34
    .line 35
    invoke-direct {v1, v0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p1, p2, v1}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 39
    .line 40
    .line 41
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->e:Lq8/p0;

    .line 42
    .line 43
    if-eqz p1, :cond_0

    .line 44
    .line 45
    iget-object p1, p1, Lq8/p0;->b0:Lq8/T0;

    .line 46
    .line 47
    iget-object p1, p1, Lq8/T0;->Y:Landroid/widget/ImageView;

    .line 48
    .line 49
    new-instance p2, Lcom/apple/android/music/collection/mediaapi/fragment/h;

    .line 50
    .line 51
    invoke-direct {p2, p0}, Lcom/apple/android/music/collection/mediaapi/fragment/h;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    :cond_0
    const-string p0, "mBinding"

    .line 59
    .line 60
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    const/4 p0, 0x0

    .line 64
    throw p0

    .line 65
    :cond_1
    return-void
.end method

.method public final refreshAdapter(I)V
    .locals 1

    .line 1
    if-gez p1, :cond_1

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getSelectedItemIds()Ljava/util/Set;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-interface {p1}, Ljava/util/Set;->clear()V

    .line 12
    .line 13
    .line 14
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->h:Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;

    .line 15
    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Album;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getSelectedItemIds()Ljava/util/Set;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    invoke-virtual {p1, v0, p0}, Lcom/airbnb/epoxy/Typed2EpoxyController;->setData(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :cond_0
    const-string p0, "albumPageController"

    .line 39
    .line 40
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    const/4 p0, 0x0

    .line 44
    throw p0

    .line 45
    :cond_1
    return-void
.end method

.method public final refreshViews()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Album;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_2

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->hasValidAlbumData()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    const/4 v1, 0x0

    .line 20
    if-nez v0, :cond_0

    .line 21
    .line 22
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    .line 32
    .line 33
    invoke-static {v2}, Lgc/d;->f(Landroid/content/Context;)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_0

    .line 38
    .line 39
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    invoke-interface {p0, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->reloadData(Z)V

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->isExplicitAlbum()Z

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    if-eqz v0, :cond_1

    .line 56
    .line 57
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->isExplicitAlbum()Z

    .line 62
    .line 63
    .line 64
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    invoke-interface {p0, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->reloadData(Z)V

    .line 69
    .line 70
    .line 71
    return-void

    .line 72
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->refreshData()V

    .line 77
    .line 78
    .line 79
    :cond_2
    return-void
.end method

.method public final reload()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->initLoadContent()Z

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-interface {p0, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->reloadData(Z)V

    .line 10
    .line 11
    .line 12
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
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    const/4 p1, 0x0

    .line 11
    invoke-interface {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->reloadData(Z)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final t1()V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->y1()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->g:Lcom/apple/android/music/library/FastScroller;

    .line 8
    .line 9
    if-eqz v0, :cond_2

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/apple/android/music/library/FastScroller;->getScrollListener()Lcom/apple/android/music/library/FastScroller$d;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-eqz v0, :cond_2

    .line 16
    .line 17
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->f:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    const-string v3, "recyclerView"

    .line 21
    .line 22
    if-eqz v1, :cond_1

    .line 23
    .line 24
    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/RecyclerView;->l0(Landroidx/recyclerview/widget/RecyclerView$s;)V

    .line 25
    .line 26
    .line 27
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->f:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 28
    .line 29
    if-eqz p0, :cond_0

    .line 30
    .line 31
    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView;->j(Landroidx/recyclerview/widget/RecyclerView$s;)V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :cond_0
    invoke-static {v3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    throw v2

    .line 39
    :cond_1
    invoke-static {v3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    throw v2

    .line 43
    :cond_2
    return-void
.end method

.method public final u1(Lm7/f;Z)V
    .locals 6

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
    goto/16 :goto_3

    .line 8
    .line 9
    :cond_0
    invoke-virtual {p1}, Lm7/c;->a()Lm7/d;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->isAddMusicMode()Z

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    if-nez v2, :cond_c

    .line 18
    .line 19
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->e:Lq8/p0;

    .line 20
    .line 21
    const/4 v3, 0x0

    .line 22
    const-string v4, "mBinding"

    .line 23
    .line 24
    if-eqz v2, :cond_b

    .line 25
    .line 26
    iget-object v2, v2, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 27
    .line 28
    invoke-virtual {v2}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    instance-of v5, v2, Landroid/graphics/drawable/ColorDrawable;

    .line 33
    .line 34
    if-eqz v5, :cond_1

    .line 35
    .line 36
    check-cast v2, Landroid/graphics/drawable/ColorDrawable;

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    move-object v2, v3

    .line 40
    :goto_0
    if-eqz v2, :cond_2

    .line 41
    .line 42
    invoke-virtual {v2}, Landroid/graphics/drawable/ColorDrawable;->getColor()I

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    goto :goto_1

    .line 47
    :cond_2
    const v2, 0x7f060031

    .line 48
    .line 49
    .line 50
    invoke-virtual {v0, v2}, Landroid/content/Context;->getColor(I)I

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    :goto_1
    invoke-virtual {p1}, Lm7/f;->b()I

    .line 55
    .line 56
    .line 57
    move-result v2

    .line 58
    if-ne v0, v2, :cond_3

    .line 59
    .line 60
    sget v2, Lm7/f;->k:I

    .line 61
    .line 62
    invoke-static {}, Lm7/f$a;->d()Lm7/f;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    invoke-virtual {v2}, Lm7/f;->b()I

    .line 67
    .line 68
    .line 69
    move-result v2

    .line 70
    if-ne v0, v2, :cond_6

    .line 71
    .line 72
    :cond_3
    if-eqz p2, :cond_5

    .line 73
    .line 74
    sget-object p2, Lm7/c;->g:Lm7/c$a;

    .line 75
    .line 76
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->e:Lq8/p0;

    .line 77
    .line 78
    if-eqz v2, :cond_4

    .line 79
    .line 80
    iget-object v2, v2, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 81
    .line 82
    const-string v4, "getRoot(...)"

    .line 83
    .line 84
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p1}, Lm7/f;->b()I

    .line 88
    .line 89
    .line 90
    move-result v4

    .line 91
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 92
    .line 93
    .line 94
    invoke-static {v2, v0, v4}, Lm7/c$a;->a(Landroid/view/View;II)Landroid/animation/ValueAnimator;

    .line 95
    .line 96
    .line 97
    move-result-object p2

    .line 98
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment$b;

    .line 99
    .line 100
    invoke-direct {v0, p0, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment$b;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;Lm7/f;)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {p2, v0}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 104
    .line 105
    .line 106
    goto :goto_2

    .line 107
    :cond_4
    invoke-static {v4}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    throw v3

    .line 111
    :cond_5
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->e:Lq8/p0;

    .line 112
    .line 113
    if-eqz p2, :cond_a

    .line 114
    .line 115
    invoke-virtual {p1}, Lm7/f;->b()I

    .line 116
    .line 117
    .line 118
    move-result v0

    .line 119
    iget-object p2, p2, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 120
    .line 121
    invoke-virtual {p2, v0}, Landroid/view/View;->setBackgroundColor(I)V

    .line 122
    .line 123
    .line 124
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getFloatingElementsViewModel()Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 125
    .line 126
    .line 127
    move-result-object p2

    .line 128
    invoke-virtual {p2, p1}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->propagate(Lm7/c;)V

    .line 129
    .line 130
    .line 131
    :cond_6
    :goto_2
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->f:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 132
    .line 133
    if-eqz p1, :cond_9

    .line 134
    .line 135
    const/4 p2, 0x0

    .line 136
    invoke-virtual {p1, p2}, Landroid/view/View;->setBackgroundColor(I)V

    .line 137
    .line 138
    .line 139
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->g:Lcom/apple/android/music/library/FastScroller;

    .line 140
    .line 141
    if-eqz p0, :cond_8

    .line 142
    .line 143
    iget p1, v1, Lm7/d;->a:I

    .line 144
    .line 145
    invoke-virtual {p0}, Lcom/apple/android/music/library/FastScroller;->getBubble()Landroid/view/View;

    .line 146
    .line 147
    .line 148
    move-result-object p0

    .line 149
    if-eqz p0, :cond_c

    .line 150
    .line 151
    instance-of p2, p0, Landroid/widget/ImageView;

    .line 152
    .line 153
    if-eqz p2, :cond_7

    .line 154
    .line 155
    move-object v3, p0

    .line 156
    check-cast v3, Landroid/widget/ImageView;

    .line 157
    .line 158
    :cond_7
    if-eqz v3, :cond_c

    .line 159
    .line 160
    sget-object p0, Landroid/graphics/PorterDuff$Mode;->SRC_IN:Landroid/graphics/PorterDuff$Mode;

    .line 161
    .line 162
    invoke-virtual {v3, p1, p0}, Landroid/widget/ImageView;->setColorFilter(ILandroid/graphics/PorterDuff$Mode;)V

    .line 163
    .line 164
    .line 165
    return-void

    .line 166
    :cond_8
    const-string p0, "fastScroller"

    .line 167
    .line 168
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 169
    .line 170
    .line 171
    throw v3

    .line 172
    :cond_9
    const-string p0, "recyclerView"

    .line 173
    .line 174
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 175
    .line 176
    .line 177
    throw v3

    .line 178
    :cond_a
    invoke-static {v4}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 179
    .line 180
    .line 181
    throw v3

    .line 182
    :cond_b
    invoke-static {v4}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 183
    .line 184
    .line 185
    throw v3

    .line 186
    :cond_c
    :goto_3
    return-void
.end method

.method public final updateLikedState(Lcom/apple/android/music/medialibrary/events/ItemLoveSuccessMLEvent;)V
    .locals 1

    .line 1
    const-string v0, "event"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    const-string v0, "getLikeState(...)"

    .line 11
    .line 12
    iget-object p1, p1, Lcom/apple/android/music/medialibrary/events/ItemLoveSuccessMLEvent;->d:Lcom/apple/android/medialibrary/library/MediaLibrary$f;

    .line 13
    .line 14
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->updateLikeState(Lcom/apple/android/medialibrary/library/MediaLibrary$f;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final updatePlaybackState(I)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->updatePlaybackState(I)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getPlaybackStoreId()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v0, v1, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->updatePlaybackItemState(Ljava/lang/String;I)Z

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    if-eqz p1, :cond_0

    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->refreshData()V

    .line 27
    .line 28
    .line 29
    :cond_0
    return-void
.end method

.method public final updatePlaybackTrack(Ljava/lang/String;J)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getCurrentPlaybackId()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getPlaybackStoreId()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_1

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getPlaybackStoreId()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    const/4 v2, 0x2

    .line 32
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->updatePlaybackItemState(Ljava/lang/String;I)Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getCurrentPlaybackId()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    invoke-virtual {v1, v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->setPlaybackStoreId(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getCurrentPlaybackState()I

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    invoke-virtual {v1, p1, v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->updatePlaybackItemState(Ljava/lang/String;I)Z

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    if-nez v1, :cond_0

    .line 60
    .line 61
    if-eqz v0, :cond_1

    .line 62
    .line 63
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->refreshData()V

    .line 68
    .line 69
    .line 70
    :cond_1
    invoke-super {p0, p1, p2, p3}, Lcom/apple/android/music/common/BaseActivityFragment;->updatePlaybackTrack(Ljava/lang/String;J)V

    .line 71
    .line 72
    .line 73
    return-void
.end method

.method public final v1()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Album;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->isAutomaticPlay()Z

    .line 14
    .line 15
    .line 16
    sget-object v1, Lia/a;->a:Lia/a;

    .line 17
    .line 18
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    sget-object v2, Lia/a;->a:Lia/a;

    .line 22
    .line 23
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Album;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    if-eqz v0, :cond_3

    .line 35
    .line 36
    instance-of v2, v0, Lcom/apple/android/music/mediaapi/models/LibraryAlbum;

    .line 37
    .line 38
    if-nez v2, :cond_3

    .line 39
    .line 40
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->isAutomaticPlay()Z

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    if-eqz v2, :cond_3

    .line 49
    .line 50
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 51
    .line 52
    .line 53
    sget-object v1, Lia/a;->f:LJ4/x;

    .line 54
    .line 55
    if-eqz v1, :cond_3

    .line 56
    .line 57
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->h:Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;

    .line 58
    .line 59
    const/4 v2, 0x0

    .line 60
    if-eqz v1, :cond_2

    .line 61
    .line 62
    invoke-virtual {v1, v0}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->automaticPlay(Lcom/apple/android/music/mediaapi/models/Album;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    const/4 v1, 0x0

    .line 70
    invoke-virtual {v0, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->setAutomaticPlay(Z)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    instance-of v0, p0, Lcom/apple/android/music/common/activity/PlayerActivity;

    .line 78
    .line 79
    if-eqz v0, :cond_0

    .line 80
    .line 81
    move-object v2, p0

    .line 82
    check-cast v2, Lcom/apple/android/music/common/activity/PlayerActivity;

    .line 83
    .line 84
    :cond_0
    if-eqz v2, :cond_3

    .line 85
    .line 86
    invoke-virtual {v2}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    if-eqz p0, :cond_1

    .line 91
    .line 92
    const-string v0, "intent_key_automatic_play"

    .line 93
    .line 94
    invoke-virtual {p0, v0}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 95
    .line 96
    .line 97
    move-result v1

    .line 98
    if-eqz v1, :cond_1

    .line 99
    .line 100
    invoke-virtual {p0, v0}, Landroid/content/Intent;->removeExtra(Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    :cond_1
    iget-object p0, v2, Lcom/apple/android/music/common/activity/PlayerActivity;->m1:Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;

    .line 104
    .line 105
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 106
    .line 107
    const/16 v1, 0x1e

    .line 108
    .line 109
    invoke-virtual {p0, v1, v0}, Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModel;->setAttributeValue(ILjava/lang/Object;)V

    .line 110
    .line 111
    .line 112
    return-void

    .line 113
    :cond_2
    const-string p0, "albumPageController"

    .line 114
    .line 115
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    throw v2

    .line 119
    :cond_3
    return-void
.end method

.method public final w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->U:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 8
    .line 9
    return-object p0
.end method

.method public final y1()Z
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getIdsToIndex()Ljava/util/Map;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-interface {v0}, Ljava/util/Map;->size()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move v0, v1

    .line 18
    :goto_0
    const/16 v2, 0x19

    .line 19
    .line 20
    if-le v0, v2, :cond_1

    .line 21
    .line 22
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->f:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 23
    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->g:Lcom/apple/android/music/library/FastScroller;

    .line 27
    .line 28
    if-eqz p0, :cond_1

    .line 29
    .line 30
    const/4 p0, 0x1

    .line 31
    return p0

    .line 32
    :cond_1
    return v1
.end method
