.class public final Lcom/apple/android/music/room/PaginatedPathRoomFragment;
.super Lcom/apple/android/music/room/BaseMediaApiRoomFragment;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/apple/android/music/room/BaseMediaApiRoomFragment<",
        "Lkotlin/Unit;",
        "Lcom/airbnb/epoxy/paging/PagedListEpoxyController<",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        ">;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0007\u0018\u00002\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00040\u00030\u0001B\u0007\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "Lcom/apple/android/music/room/PaginatedPathRoomFragment;",
        "Lcom/apple/android/music/room/BaseMediaApiRoomFragment;",
        "",
        "Lcom/airbnb/epoxy/paging/PagedListEpoxyController;",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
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
.field public static final synthetic j:I


# instance fields
.field public g:Landroidx/paging/T;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/T<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation
.end field

.field public final h:Landroidx/lifecycle/d0;


# direct methods
.method public constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/apple/android/music/room/PaginatedPathRoomFragment$a;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/apple/android/music/room/PaginatedPathRoomFragment$a;-><init>(Lcom/apple/android/music/room/PaginatedPathRoomFragment;)V

    .line 7
    .line 8
    .line 9
    sget-object v1, Lai/m;->NONE:Lai/m;

    .line 10
    .line 11
    new-instance v2, Lcom/apple/android/music/room/PaginatedPathRoomFragment$b;

    .line 12
    .line 13
    invoke-direct {v2, v0}, Lcom/apple/android/music/room/PaginatedPathRoomFragment$b;-><init>(Lcom/apple/android/music/room/PaginatedPathRoomFragment$a;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v1, v2}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    sget-object v1, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 21
    .line 22
    const-class v2, Lcom/apple/android/music/room/viewmodel/PaginatedPathRoomViewModel;

    .line 23
    .line 24
    invoke-virtual {v1, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    new-instance v2, Lcom/apple/android/music/room/PaginatedPathRoomFragment$c;

    .line 29
    .line 30
    invoke-direct {v2, v0}, Lcom/apple/android/music/room/PaginatedPathRoomFragment$c;-><init>(Lai/k;)V

    .line 31
    .line 32
    .line 33
    new-instance v3, Lcom/apple/android/music/room/PaginatedPathRoomFragment$d;

    .line 34
    .line 35
    invoke-direct {v3, v0}, Lcom/apple/android/music/room/PaginatedPathRoomFragment$d;-><init>(Lai/k;)V

    .line 36
    .line 37
    .line 38
    new-instance v4, Lcom/apple/android/music/room/PaginatedPathRoomFragment$e;

    .line 39
    .line 40
    invoke-direct {v4, p0, v0}, Lcom/apple/android/music/room/PaginatedPathRoomFragment$e;-><init>(Lcom/apple/android/music/room/PaginatedPathRoomFragment;Lai/k;)V

    .line 41
    .line 42
    .line 43
    invoke-static {p0, v1, v2, v3, v4}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iput-object v0, p0, Lcom/apple/android/music/room/PaginatedPathRoomFragment;->h:Landroidx/lifecycle/d0;

    .line 48
    .line 49
    return-void
.end method


# virtual methods
.method public final B1()Lcom/apple/android/music/room/viewmodel/PaginatedPathRoomViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/room/PaginatedPathRoomFragment;->h:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/room/viewmodel/PaginatedPathRoomViewModel;

    .line 8
    .line 9
    return-object p0
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    const-string v0, "intent_key_content_type"

    .line 11
    .line 12
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 p1, 0x0

    .line 22
    :goto_0
    iput-object p1, p0, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;->d:Ljava/lang/Integer;

    .line 23
    .line 24
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    const/4 v0, 0x0

    .line 29
    if-eqz p1, :cond_1

    .line 30
    .line 31
    const-string v1, "intent_key_fragments_to_pop"

    .line 32
    .line 33
    invoke-virtual {p1, v1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    :cond_1
    iput v0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->numOfFragmentsToPop:I

    .line 38
    .line 39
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
    invoke-virtual {p0}, Lcom/apple/android/music/room/PaginatedPathRoomFragment;->B1()Lcom/apple/android/music/room/viewmodel/PaginatedPathRoomViewModel;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->isAddMusicMode()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    invoke-virtual {v0, v1}, Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;->setAddMusicMode(Z)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    const/4 v1, 0x1

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    const-string v2, "KEY_INCLUDE_RELATIONSHIPS"

    .line 25
    .line 26
    invoke-virtual {v0, v2}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-ne v0, v1, :cond_0

    .line 31
    .line 32
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    if-eqz v0, :cond_0

    .line 37
    .line 38
    invoke-virtual {v0, v2}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    if-ne v0, v1, :cond_0

    .line 43
    .line 44
    invoke-virtual {p0}, Lcom/apple/android/music/room/PaginatedPathRoomFragment;->B1()Lcom/apple/android/music/room/viewmodel/PaginatedPathRoomViewModel;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    sget-object v2, Lbi/y;->a:Lbi/y;

    .line 49
    .line 50
    invoke-virtual {v0, v2}, Lcom/apple/android/music/room/viewmodel/PaginatedPathRoomViewModel;->setPathQueryParams(Ljava/util/Map;)V

    .line 51
    .line 52
    .line 53
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;->d:Ljava/lang/Integer;

    .line 54
    .line 55
    if-nez v0, :cond_1

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_1
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    const/16 v2, 0x25

    .line 63
    .line 64
    if-ne v0, v2, :cond_2

    .line 65
    .line 66
    invoke-virtual {p0}, Lcom/apple/android/music/room/PaginatedPathRoomFragment;->B1()Lcom/apple/android/music/room/viewmodel/PaginatedPathRoomViewModel;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    invoke-virtual {p0}, Lcom/apple/android/music/room/PaginatedPathRoomFragment;->B1()Lcom/apple/android/music/room/viewmodel/PaginatedPathRoomViewModel;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    invoke-virtual {v2}, Lcom/apple/android/music/room/viewmodel/PaginatedPathRoomViewModel;->getPathQueryParams()Ljava/util/Map;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    invoke-static {v2}, Lbi/H;->B(Ljava/util/Map;)Ljava/util/LinkedHashMap;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    sget-object v3, Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;->Companion:Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel$a;

    .line 83
    .line 84
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 85
    .line 86
    .line 87
    invoke-static {}, Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;->access$getSOCIALPROFILE_ATTRIBUTES_QUERY_PARAMS$cp()Ljava/util/Map;

    .line 88
    .line 89
    .line 90
    move-result-object v3

    .line 91
    invoke-interface {v2, v3}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {v0, v2}, Lcom/apple/android/music/room/viewmodel/PaginatedPathRoomViewModel;->setPathQueryParams(Ljava/util/Map;)V

    .line 95
    .line 96
    .line 97
    :cond_2
    :goto_0
    iget-object v0, p0, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;->d:Ljava/lang/Integer;

    .line 98
    .line 99
    if-nez v0, :cond_3

    .line 100
    .line 101
    goto :goto_1

    .line 102
    :cond_3
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 103
    .line 104
    .line 105
    move-result v0

    .line 106
    if-ne v0, v1, :cond_4

    .line 107
    .line 108
    invoke-virtual {p0}, Lcom/apple/android/music/room/PaginatedPathRoomFragment;->B1()Lcom/apple/android/music/room/viewmodel/PaginatedPathRoomViewModel;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    invoke-virtual {p0}, Lcom/apple/android/music/room/PaginatedPathRoomFragment;->B1()Lcom/apple/android/music/room/viewmodel/PaginatedPathRoomViewModel;

    .line 113
    .line 114
    .line 115
    move-result-object v2

    .line 116
    invoke-virtual {v2}, Lcom/apple/android/music/room/viewmodel/PaginatedPathRoomViewModel;->getPathQueryParams()Ljava/util/Map;

    .line 117
    .line 118
    .line 119
    move-result-object v2

    .line 120
    invoke-static {v2}, Lbi/H;->B(Ljava/util/Map;)Ljava/util/LinkedHashMap;

    .line 121
    .line 122
    .line 123
    move-result-object v2

    .line 124
    sget-object v3, Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;->Companion:Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel$a;

    .line 125
    .line 126
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 127
    .line 128
    .line 129
    invoke-static {}, Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;->access$getSONG_ATTRIBUTES_QUERY_PARAMS$cp()Ljava/util/Map;

    .line 130
    .line 131
    .line 132
    move-result-object v3

    .line 133
    invoke-interface {v2, v3}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    .line 134
    .line 135
    .line 136
    invoke-virtual {v0, v2}, Lcom/apple/android/music/room/viewmodel/PaginatedPathRoomViewModel;->setPathQueryParams(Ljava/util/Map;)V

    .line 137
    .line 138
    .line 139
    :cond_4
    :goto_1
    invoke-virtual {p0}, Lcom/apple/android/music/room/PaginatedPathRoomFragment;->B1()Lcom/apple/android/music/room/viewmodel/PaginatedPathRoomViewModel;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 144
    .line 145
    .line 146
    move-result-object v2

    .line 147
    if-eqz v2, :cond_5

    .line 148
    .line 149
    const-string v3, "url"

    .line 150
    .line 151
    invoke-virtual {v2, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v2

    .line 155
    goto :goto_2

    .line 156
    :cond_5
    const/4 v2, 0x0

    .line 157
    :goto_2
    invoke-virtual {v0, v2}, Lcom/apple/android/music/room/viewmodel/PaginatedPathRoomViewModel;->setPath(Ljava/lang/String;)V

    .line 158
    .line 159
    .line 160
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 161
    .line 162
    .line 163
    move-result-object v2

    .line 164
    const/16 v3, 0xa

    .line 165
    .line 166
    if-eqz v2, :cond_6

    .line 167
    .line 168
    const-string v4, "KEY_PAGINATION_OFFSET"

    .line 169
    .line 170
    invoke-virtual {v2, v4, v3}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 171
    .line 172
    .line 173
    move-result v3

    .line 174
    :cond_6
    invoke-virtual {v0, v3}, Lcom/apple/android/music/room/viewmodel/PaginatedPathRoomViewModel;->setPaginationSize(I)V

    .line 175
    .line 176
    .line 177
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 178
    .line 179
    .line 180
    move-result-object v2

    .line 181
    const/4 v3, 0x0

    .line 182
    if-eqz v2, :cond_7

    .line 183
    .line 184
    const-string v4, "KEY_PAGINATION_CANVAS_PAGE"

    .line 185
    .line 186
    invoke-virtual {v2, v4}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 187
    .line 188
    .line 189
    move-result v2

    .line 190
    if-ne v2, v1, :cond_7

    .line 191
    .line 192
    goto :goto_3

    .line 193
    :cond_7
    move v1, v3

    .line 194
    :goto_3
    invoke-virtual {v0, v1}, Lcom/apple/android/music/room/viewmodel/PaginatedPathRoomViewModel;->setFromCanvasPage(Z)V

    .line 195
    .line 196
    .line 197
    invoke-super {p0, p1, p2, p3}, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;

    .line 198
    .line 199
    .line 200
    move-result-object p0

    .line 201
    return-object p0
.end method

.method public final onOptionsItemSelected(Landroid/view/MenuItem;)Z
    .locals 1

    .line 1
    const-string v0, "item"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->isAddMusicMode()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    invoke-interface {p1}, Landroid/view/MenuItem;->getItemId()I

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    const v0, 0x7f0a0772

    .line 17
    .line 18
    .line 19
    if-ne p1, v0, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->popUntilAddMusicFragment()V

    .line 22
    .line 23
    .line 24
    const/4 p0, 0x1

    .line 25
    return p0

    .line 26
    :cond_0
    const/4 p0, 0x0

    .line 27
    return p0

    .line 28
    :cond_1
    invoke-super {p0, p1}, Landroidx/fragment/app/o;->onOptionsItemSelected(Landroid/view/MenuItem;)Z

    .line 29
    .line 30
    .line 31
    move-result p0

    .line 32
    return p0
.end method

.method public final onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 3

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
    iget-object p1, p0, Lcom/apple/android/music/room/PaginatedPathRoomFragment;->g:Landroidx/paging/T;

    .line 10
    .line 11
    if-nez p1, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/room/PaginatedPathRoomFragment;->B1()Lcom/apple/android/music/room/viewmodel/PaginatedPathRoomViewModel;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p1}, Lcom/apple/android/music/room/viewmodel/PaginatedPathRoomViewModel;->loadInitial()Landroidx/lifecycle/H;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    new-instance v0, Lcom/apple/android/music/commerce/fragments/A;

    .line 26
    .line 27
    const/4 v1, 0x1

    .line 28
    invoke-direct {v0, p0, v1}, Lcom/apple/android/music/commerce/fragments/A;-><init>(Landroidx/fragment/app/o;I)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1, p2, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    iget-object p2, p0, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;->c:Lcom/airbnb/epoxy/r;

    .line 36
    .line 37
    check-cast p2, Lcom/airbnb/epoxy/paging/PagedListEpoxyController;

    .line 38
    .line 39
    if-eqz p2, :cond_1

    .line 40
    .line 41
    invoke-virtual {p2, p1}, Lcom/airbnb/epoxy/paging/PagedListEpoxyController;->submitList(Landroidx/paging/T;)V

    .line 42
    .line 43
    .line 44
    :cond_1
    :goto_0
    iget-object p1, p0, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;->c:Lcom/airbnb/epoxy/r;

    .line 45
    .line 46
    instance-of p2, p1, Lcom/apple/android/music/room/epoxy/PaginatedPathRoomEpoxyController;

    .line 47
    .line 48
    if-eqz p2, :cond_2

    .line 49
    .line 50
    check-cast p1, Lcom/apple/android/music/room/epoxy/PaginatedPathRoomEpoxyController;

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_2
    const/4 p1, 0x0

    .line 54
    :goto_1
    if-eqz p1, :cond_3

    .line 55
    .line 56
    invoke-virtual {p0}, Lcom/apple/android/music/room/PaginatedPathRoomFragment;->B1()Lcom/apple/android/music/room/viewmodel/PaginatedPathRoomViewModel;

    .line 57
    .line 58
    .line 59
    move-result-object p2

    .line 60
    invoke-virtual {p2}, Lcom/apple/android/music/room/viewmodel/PaginatedPathRoomViewModel;->getLoadedItemsResult()Landroidx/lifecycle/H;

    .line 61
    .line 62
    .line 63
    move-result-object p2

    .line 64
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    new-instance v1, Lcom/apple/android/music/common/G0;

    .line 69
    .line 70
    const/4 v2, 0x1

    .line 71
    invoke-direct {v1, p1, v2}, Lcom/apple/android/music/common/G0;-><init>(Ljava/lang/Object;I)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p2, v0, v1}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 75
    .line 76
    .line 77
    :cond_3
    iget-object p1, p0, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;->d:Ljava/lang/Integer;

    .line 78
    .line 79
    if-nez p1, :cond_4

    .line 80
    .line 81
    goto :goto_2

    .line 82
    :cond_4
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 83
    .line 84
    .line 85
    move-result p1

    .line 86
    const/4 p2, 0x1

    .line 87
    if-ne p1, p2, :cond_5

    .line 88
    .line 89
    invoke-virtual {p0}, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;->getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;

    .line 90
    .line 91
    .line 92
    move-result-object p0

    .line 93
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->getRecycledViewPool()Landroidx/recyclerview/widget/RecyclerView$t;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$t;->a()V

    .line 98
    .line 99
    .line 100
    :cond_5
    :goto_2
    return-void
.end method

.method public final r1(Ljava/lang/String;)Lcom/airbnb/epoxy/r;
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;->d:Ljava/lang/Integer;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    :goto_0
    const/4 v0, 0x1

    .line 14
    move v4, v0

    .line 15
    goto :goto_1

    .line 16
    :cond_1
    move v4, v1

    .line 17
    :goto_1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    if-eqz v0, :cond_2

    .line 22
    .line 23
    const-string v2, "intent_key_is_from_top_songs"

    .line 24
    .line 25
    invoke-virtual {v0, v2, v1}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    :cond_2
    move v5, v1

    .line 30
    new-instance v2, Lya/t;

    .line 31
    .line 32
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    const-string v0, "requireContext(...)"

    .line 37
    .line 38
    invoke-static {v3, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    new-instance v6, LXa/b;

    .line 42
    .line 43
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    const-string v7, "getViewLifecycleOwner(...)"

    .line 48
    .line 49
    invoke-static {v1, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p0}, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;->t1()Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;

    .line 53
    .line 54
    .line 55
    move-result-object v8

    .line 56
    invoke-direct {v6, v1, v8}, LXa/b;-><init>(Landroidx/lifecycle/C;Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;)V

    .line 57
    .line 58
    .line 59
    move-object v1, v7

    .line 60
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 61
    .line 62
    .line 63
    move-result-object v7

    .line 64
    invoke-static {v7, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getPlaylistSession()LJ9/a;

    .line 68
    .line 69
    .line 70
    move-result-object v8

    .line 71
    invoke-direct/range {v2 .. v8}, Lya/t;-><init>(Landroid/content/Context;ZZLXa/b;Landroidx/lifecycle/C;LJ9/a;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    if-eqz v1, :cond_3

    .line 79
    .line 80
    const-string v3, "profileViewRelationShipKey"

    .line 81
    .line 82
    invoke-virtual {v1, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    goto :goto_2

    .line 87
    :cond_3
    const/4 v1, 0x0

    .line 88
    :goto_2
    iput-object v1, v2, Lya/k;->g:Ljava/lang/String;

    .line 89
    .line 90
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    invoke-static {v1}, LBh/b;->e(Landroid/os/Bundle;)Z

    .line 95
    .line 96
    .line 97
    move-result v1

    .line 98
    iput-boolean v1, v2, Lya/k;->h:Z

    .line 99
    .line 100
    new-instance v1, Lcom/apple/android/music/room/epoxy/PaginatedPathRoomEpoxyController;

    .line 101
    .line 102
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 103
    .line 104
    .line 105
    move-result-object v3

    .line 106
    invoke-static {v3, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {p0}, Lcom/apple/android/music/room/PaginatedPathRoomFragment;->B1()Lcom/apple/android/music/room/viewmodel/PaginatedPathRoomViewModel;

    .line 110
    .line 111
    .line 112
    move-result-object p0

    .line 113
    invoke-direct {v1, v3, p0, v2, p1}, Lcom/apple/android/music/room/epoxy/PaginatedPathRoomEpoxyController;-><init>(Landroid/content/Context;Lcom/apple/android/music/room/viewmodel/PaginatedPathRoomViewModel;Lya/t;Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    return-object v1
.end method

.method public final reload()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/room/PaginatedPathRoomFragment;->g:Landroidx/paging/T;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Landroidx/paging/T;->f()Landroidx/paging/h;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0}, Landroidx/paging/h;->c()V

    .line 10
    .line 11
    .line 12
    :cond_0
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
    invoke-virtual {p0}, Lcom/apple/android/music/room/PaginatedPathRoomFragment;->reload()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final bridge synthetic u1()Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/room/PaginatedPathRoomFragment;->B1()Lcom/apple/android/music/room/viewmodel/PaginatedPathRoomViewModel;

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

.method public final z1(Ljava/lang/Object;Ljava/util/Map;)V
    .locals 0

    .line 1
    check-cast p1, Lkotlin/Unit;

    .line 2
    .line 3
    invoke-super {p0, p1, p2}, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;->z1(Ljava/lang/Object;Ljava/util/Map;)V

    .line 4
    .line 5
    .line 6
    if-eqz p2, :cond_1

    .line 7
    .line 8
    invoke-interface {p2}, Ljava/util/Map;->isEmpty()Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    if-nez p1, :cond_1

    .line 13
    .line 14
    iget-object p0, p0, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;->c:Lcom/airbnb/epoxy/r;

    .line 15
    .line 16
    instance-of p1, p0, Lcom/apple/android/music/room/epoxy/PaginatedPathRoomEpoxyController;

    .line 17
    .line 18
    if-eqz p1, :cond_0

    .line 19
    .line 20
    check-cast p0, Lcom/apple/android/music/room/epoxy/PaginatedPathRoomEpoxyController;

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 p0, 0x0

    .line 24
    :goto_0
    if-eqz p0, :cond_1

    .line 25
    .line 26
    invoke-virtual {p0, p2}, Lcom/apple/android/music/room/epoxy/PaginatedPathRoomEpoxyController;->setBadgingMap(Ljava/util/Map;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0}, Lcom/airbnb/epoxy/paging/PagedListEpoxyController;->requestForcedModelBuild()V

    .line 30
    .line 31
    .line 32
    new-instance p1, Lcom/apple/android/music/room/j;

    .line 33
    .line 34
    invoke-direct {p1, p0}, Lcom/apple/android/music/room/j;-><init>(Lcom/apple/android/music/room/epoxy/PaginatedPathRoomEpoxyController;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/r;->addModelBuildListener(Lcom/airbnb/epoxy/c0;)V

    .line 38
    .line 39
    .line 40
    :cond_1
    return-void
.end method
