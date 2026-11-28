.class public final Lcom/apple/android/music/room/IdRoomFragment;
.super Lcom/apple/android/music/room/BaseMediaApiRoomFragment;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/room/IdRoomFragment$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/apple/android/music/room/BaseMediaApiRoomFragment<",
        "[",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController<",
        "[",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        ">;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0007\u0018\u00002$\u0012\u000c\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0012\u0012\u0010\u0012\u000c\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u00040\u0001:\u0001\u0007B\u0007\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0008"
    }
    d2 = {
        "Lcom/apple/android/music/room/IdRoomFragment;",
        "Lcom/apple/android/music/room/BaseMediaApiRoomFragment;",
        "",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController;",
        "<init>",
        "()V",
        "a",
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
.field public static final synthetic h:I


# instance fields
.field public final g:Landroidx/lifecycle/d0;


# direct methods
.method public constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LK/b;

    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    invoke-direct {v0, p0, v1}, LK/b;-><init>(Ljava/lang/Object;I)V

    .line 8
    .line 9
    .line 10
    new-instance v1, Lcom/apple/android/music/room/IdRoomFragment$b;

    .line 11
    .line 12
    invoke-direct {v1, p0}, Lcom/apple/android/music/room/IdRoomFragment$b;-><init>(Lcom/apple/android/music/room/IdRoomFragment;)V

    .line 13
    .line 14
    .line 15
    sget-object v2, Lai/m;->NONE:Lai/m;

    .line 16
    .line 17
    new-instance v3, Lcom/apple/android/music/room/IdRoomFragment$c;

    .line 18
    .line 19
    invoke-direct {v3, v1}, Lcom/apple/android/music/room/IdRoomFragment$c;-><init>(Lcom/apple/android/music/room/IdRoomFragment$b;)V

    .line 20
    .line 21
    .line 22
    invoke-static {v2, v3}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    sget-object v2, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 27
    .line 28
    const-class v3, Lcom/apple/android/music/room/viewmodel/IdRoomViewModel;

    .line 29
    .line 30
    invoke-virtual {v2, v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    new-instance v3, Lcom/apple/android/music/room/IdRoomFragment$d;

    .line 35
    .line 36
    invoke-direct {v3, v1}, Lcom/apple/android/music/room/IdRoomFragment$d;-><init>(Lai/k;)V

    .line 37
    .line 38
    .line 39
    new-instance v4, Lcom/apple/android/music/room/IdRoomFragment$e;

    .line 40
    .line 41
    invoke-direct {v4, v1}, Lcom/apple/android/music/room/IdRoomFragment$e;-><init>(Lai/k;)V

    .line 42
    .line 43
    .line 44
    invoke-static {p0, v2, v3, v4, v0}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    iput-object v0, p0, Lcom/apple/android/music/room/IdRoomFragment;->g:Landroidx/lifecycle/d0;

    .line 49
    .line 50
    return-void
.end method


# virtual methods
.method public final A1()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final B1()Lcom/apple/android/music/room/viewmodel/IdRoomViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/room/IdRoomFragment;->g:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/room/viewmodel/IdRoomViewModel;

    .line 8
    .line 9
    return-object p0
.end method

.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 11

    .line 1
    const-string v0, "inflater"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/room/IdRoomFragment;->B1()Lcom/apple/android/music/room/viewmodel/IdRoomViewModel;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    const-string v2, "item_id"

    .line 17
    .line 18
    invoke-virtual {v1, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 v1, 0x0

    .line 24
    :goto_0
    invoke-virtual {v0, v1}, Lcom/apple/android/music/room/viewmodel/IdRoomViewModel;->setId(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/apple/android/music/room/IdRoomFragment;->B1()Lcom/apple/android/music/room/viewmodel/IdRoomViewModel;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->isAddMusicMode()Z

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    invoke-virtual {v0, v1}, Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;->setAddMusicMode(Z)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0}, Lcom/apple/android/music/room/IdRoomFragment;->B1()Lcom/apple/android/music/room/viewmodel/IdRoomViewModel;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-virtual {v0}, Lcom/apple/android/music/room/viewmodel/IdRoomViewModel;->getId()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    if-eqz v0, :cond_1

    .line 47
    .line 48
    invoke-virtual {p0}, Lcom/apple/android/music/room/IdRoomFragment;->B1()Lcom/apple/android/music/room/viewmodel/IdRoomViewModel;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    new-instance v1, Lkotlin/Pair;

    .line 53
    .line 54
    const-string v2, "platform"

    .line 55
    .line 56
    const-string v3, "android"

    .line 57
    .line 58
    invoke-direct {v1, v2, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    new-instance v2, Lkotlin/Pair;

    .line 62
    .line 63
    const-string v3, "art[url]"

    .line 64
    .line 65
    const-string v4, "c,f"

    .line 66
    .line 67
    invoke-direct {v2, v3, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    new-instance v3, Lkotlin/Pair;

    .line 71
    .line 72
    const-string v4, "omit[resource:artists]"

    .line 73
    .line 74
    const-string v5, "relationships"

    .line 75
    .line 76
    invoke-direct {v3, v4, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    new-instance v4, Lkotlin/Pair;

    .line 80
    .line 81
    const-string v5, "extend[albums]"

    .line 82
    .line 83
    const-string v6, "artistUrl"

    .line 84
    .line 85
    invoke-direct {v4, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 86
    .line 87
    .line 88
    new-instance v5, Lkotlin/Pair;

    .line 89
    .line 90
    const-string v6, "fields[albums]"

    .line 91
    .line 92
    const-string v7, "artistName,artistUrl,artwork,contentRating,editorialArtwork,editorialVideo,editorialNotes,name,playParams,releaseDate,url,trackCount"

    .line 93
    .line 94
    invoke-direct {v5, v6, v7}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 95
    .line 96
    .line 97
    new-instance v6, Lkotlin/Pair;

    .line 98
    .line 99
    const-string v7, "include[albums]"

    .line 100
    .line 101
    const-string v8, "artists,composers"

    .line 102
    .line 103
    invoke-direct {v6, v7, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 104
    .line 105
    .line 106
    new-instance v7, Lkotlin/Pair;

    .line 107
    .line 108
    const-string v9, "include[songs]"

    .line 109
    .line 110
    invoke-direct {v7, v9, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 111
    .line 112
    .line 113
    new-instance v8, Lkotlin/Pair;

    .line 114
    .line 115
    const-string v9, "relate[songs]"

    .line 116
    .line 117
    const-string v10, "albums"

    .line 118
    .line 119
    invoke-direct {v8, v9, v10}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 120
    .line 121
    .line 122
    filled-new-array/range {v1 .. v8}, [Lkotlin/Pair;

    .line 123
    .line 124
    .line 125
    move-result-object v1

    .line 126
    invoke-static {v1}, Lbi/H;->s([Lkotlin/Pair;)Ljava/util/Map;

    .line 127
    .line 128
    .line 129
    move-result-object v1

    .line 130
    invoke-virtual {v0, v1}, Lcom/apple/android/music/room/viewmodel/IdRoomViewModel;->setPathQueryParams(Ljava/util/Map;)V

    .line 131
    .line 132
    .line 133
    :cond_1
    invoke-super {p0, p1, p2, p3}, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;

    .line 134
    .line 135
    .line 136
    move-result-object p0

    .line 137
    return-object p0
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
    invoke-super {p0, p1, p2}, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;->getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->getRecycledViewPool()Landroidx/recyclerview/widget/RecyclerView$t;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$t;->a()V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final r1(Ljava/lang/String;)Lcom/airbnb/epoxy/r;
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;->d:Ljava/lang/Integer;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    :goto_0
    const/4 v0, 0x1

    .line 13
    :goto_1
    move v3, v0

    .line 14
    goto :goto_2

    .line 15
    :cond_1
    const/4 v0, 0x0

    .line 16
    goto :goto_1

    .line 17
    :goto_2
    new-instance v1, Lya/t;

    .line 18
    .line 19
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    const-string v0, "requireContext(...)"

    .line 24
    .line 25
    invoke-static {v2, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    new-instance v5, LXa/b;

    .line 29
    .line 30
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 31
    .line 32
    .line 33
    move-result-object v4

    .line 34
    const-string v6, "getViewLifecycleOwner(...)"

    .line 35
    .line 36
    invoke-static {v4, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0}, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;->t1()Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;

    .line 40
    .line 41
    .line 42
    move-result-object v7

    .line 43
    invoke-direct {v5, v4, v7}, LXa/b;-><init>(Landroidx/lifecycle/C;Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;)V

    .line 44
    .line 45
    .line 46
    move-object v4, v6

    .line 47
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 48
    .line 49
    .line 50
    move-result-object v6

    .line 51
    invoke-static {v6, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getPlaylistSession()LJ9/a;

    .line 55
    .line 56
    .line 57
    move-result-object v7

    .line 58
    const/4 v4, 0x0

    .line 59
    invoke-direct/range {v1 .. v7}, Lya/t;-><init>(Landroid/content/Context;ZZLXa/b;Landroidx/lifecycle/C;LJ9/a;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    if-eqz v2, :cond_2

    .line 67
    .line 68
    const-string v3, "profileViewRelationShipKey"

    .line 69
    .line 70
    invoke-virtual {v2, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    goto :goto_3

    .line 75
    :cond_2
    const/4 v2, 0x0

    .line 76
    :goto_3
    iput-object v2, v1, Lya/k;->g:Ljava/lang/String;

    .line 77
    .line 78
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    invoke-static {v2}, LBh/b;->e(Landroid/os/Bundle;)Z

    .line 83
    .line 84
    .line 85
    move-result v2

    .line 86
    iput-boolean v2, v1, Lya/k;->h:Z

    .line 87
    .line 88
    new-instance v2, Lcom/apple/android/music/room/epoxy/IdRoomEpoxyController;

    .line 89
    .line 90
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 91
    .line 92
    .line 93
    move-result-object v3

    .line 94
    invoke-static {v3, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {p0}, Lcom/apple/android/music/room/IdRoomFragment;->B1()Lcom/apple/android/music/room/viewmodel/IdRoomViewModel;

    .line 98
    .line 99
    .line 100
    move-result-object p0

    .line 101
    invoke-direct {v2, v3, p0, v1, p1}, Lcom/apple/android/music/room/epoxy/IdRoomEpoxyController;-><init>(Landroid/content/Context;Lcom/apple/android/music/room/viewmodel/IdRoomViewModel;Lya/t;Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    return-object v2
.end method

.method public final bridge synthetic u1()Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/room/IdRoomFragment;->B1()Lcom/apple/android/music/room/viewmodel/IdRoomViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final w1()I
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;->d:Ljava/lang/Integer;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    const/16 v2, 0x9

    .line 11
    .line 12
    if-ne v1, v2, :cond_1

    .line 13
    .line 14
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    const v0, 0x7f0b006b

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0, v0}, Landroid/content/res/Resources;->getInteger(I)I

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    return p0

    .line 30
    :cond_1
    :goto_0
    if-nez v0, :cond_2

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_2
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    const/4 v1, 0x1

    .line 38
    if-ne v0, v1, :cond_3

    .line 39
    .line 40
    return v1

    .line 41
    :cond_3
    :goto_1
    invoke-super {p0}, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;->w1()I

    .line 42
    .line 43
    .line 44
    move-result p0

    .line 45
    return p0
.end method
