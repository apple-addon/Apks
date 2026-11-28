.class public abstract Lcom/apple/android/music/room/BaseMediaApiRoomFragment;
.super Lcom/apple/android/music/common/BaseActivityFragment;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/room/BaseMediaApiRoomFragment$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "U:",
        "Lcom/airbnb/epoxy/r;",
        ">",
        "Lcom/apple/android/music/common/BaseActivityFragment;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\'\u0018\u0000*\u0004\u0008\u0000\u0010\u0001*\u0008\u0008\u0001\u0010\u0003*\u00020\u00022\u00020\u0004B\u0007\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "Lcom/apple/android/music/room/BaseMediaApiRoomFragment;",
        "T",
        "Lcom/airbnb/epoxy/r;",
        "U",
        "Lcom/apple/android/music/common/BaseActivityFragment;",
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
.field public static final synthetic f:I


# instance fields
.field public final a:Landroidx/lifecycle/d0;

.field public b:Lq8/n4;

.field public c:Lcom/airbnb/epoxy/r;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TU;"
        }
    .end annotation
.end field

.field public d:Ljava/lang/Integer;

.field public e:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 4

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/common/BaseActivityFragment;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 5
    .line 6
    const-class v1, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    new-instance v1, Lcom/apple/android/music/room/BaseMediaApiRoomFragment$e;

    .line 13
    .line 14
    invoke-direct {v1, p0}, Lcom/apple/android/music/room/BaseMediaApiRoomFragment$e;-><init>(Lcom/apple/android/music/room/BaseMediaApiRoomFragment;)V

    .line 15
    .line 16
    .line 17
    new-instance v2, Lcom/apple/android/music/room/BaseMediaApiRoomFragment$f;

    .line 18
    .line 19
    invoke-direct {v2, p0}, Lcom/apple/android/music/room/BaseMediaApiRoomFragment$f;-><init>(Lcom/apple/android/music/room/BaseMediaApiRoomFragment;)V

    .line 20
    .line 21
    .line 22
    new-instance v3, Lcom/apple/android/music/room/BaseMediaApiRoomFragment$g;

    .line 23
    .line 24
    invoke-direct {v3, p0}, Lcom/apple/android/music/room/BaseMediaApiRoomFragment$g;-><init>(Lcom/apple/android/music/room/BaseMediaApiRoomFragment;)V

    .line 25
    .line 26
    .line 27
    invoke-static {p0, v0, v1, v2, v3}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iput-object v0, p0, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;->a:Landroidx/lifecycle/d0;

    .line 32
    .line 33
    return-void
.end method


# virtual methods
.method public A1()Z
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;->d:Ljava/lang/Integer;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    const/4 v0, 0x1

    .line 11
    if-ne p0, v0, :cond_1

    .line 12
    .line 13
    return v0

    .line 14
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 15
    return p0
.end method

.method public final adapterAllowsExternalRefresh()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final getMetricPageType()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "SeeAll"

    .line 2
    .line 3
    return-object p0
.end method

.method public final getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;->b:Lq8/n4;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const-string v0, "roomEpoxyRecycler"

    .line 6
    .line 7
    iget-object p0, p0, Lq8/n4;->a0:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0

    .line 13
    :cond_0
    const-string p0, "mBinding"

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

.method public final isMetricImpressionEnabled()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final onActivityCreated(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/o;->onActivityCreated(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_1

    .line 5
    .line 6
    const-string v0, "saved_state_view_holders"

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    iget-object p0, p0, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;->c:Lcom/airbnb/epoxy/r;

    .line 15
    .line 16
    if-eqz p0, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/r;->onRestoreInstanceState(Landroid/os/Bundle;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void

    .line 22
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;->u1()Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    iget-object p0, p0, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;->c:Lcom/airbnb/epoxy/r;

    .line 27
    .line 28
    invoke-virtual {p1, p0}, Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;->onRestoreInstanceState(Lcom/airbnb/epoxy/r;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public final onAttach(Landroid/content/Context;)V
    .locals 1

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Landroidx/fragment/app/o;->onAttach(Landroid/content/Context;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;->t1()Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    const/4 p1, 0x1

    .line 14
    invoke-virtual {p0, p1}, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;->reload(Z)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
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
    const-string p3, "room"

    .line 10
    .line 11
    invoke-virtual {p0, p3}, Lcom/apple/android/music/common/BaseActivityFragment;->pushPlayActivityFeatureName(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->isAddMusicMode()Z

    .line 15
    .line 16
    .line 17
    move-result p3

    .line 18
    const/4 v0, 0x0

    .line 19
    const/4 v1, 0x1

    .line 20
    if-eqz p3, :cond_0

    .line 21
    .line 22
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 23
    .line 24
    .line 25
    move-result-object p3

    .line 26
    if-eqz p3, :cond_0

    .line 27
    .line 28
    invoke-static {p3}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt;->c(Landroid/os/Bundle;)Z

    .line 29
    .line 30
    .line 31
    move-result p3

    .line 32
    if-ne p3, v1, :cond_0

    .line 33
    .line 34
    move p3, v1

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    move p3, v0

    .line 37
    :goto_0
    sget-object v2, Landroidx/databinding/g;->b:Lq8/W2;

    .line 38
    .line 39
    const v3, 0x7f0d0239

    .line 40
    .line 41
    .line 42
    invoke-static {p1, v3, p2, v0, v2}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    check-cast p1, Lq8/n4;

    .line 47
    .line 48
    iput-object p1, p0, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;->b:Lq8/n4;

    .line 49
    .line 50
    const/4 p2, 0x0

    .line 51
    const-string v2, "mBinding"

    .line 52
    .line 53
    if-eqz p1, :cond_8

    .line 54
    .line 55
    iget-object p1, p1, Lq8/n4;->Z:Landroidx/compose/ui/platform/ComposeView;

    .line 56
    .line 57
    if-eqz p3, :cond_1

    .line 58
    .line 59
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    const/16 v3, 0x8

    .line 63
    .line 64
    invoke-virtual {p1, v3}, Landroid/view/View;->setVisibility(I)V

    .line 65
    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_1
    sget-object v3, Lp1/i1$c;->a:Lp1/i1$c;

    .line 69
    .line 70
    invoke-virtual {p1, v3}, Lp1/a;->setViewCompositionStrategy(Lp1/i1;)V

    .line 71
    .line 72
    .line 73
    new-instance v3, Lcom/apple/android/music/room/BaseMediaApiRoomFragment$b;

    .line 74
    .line 75
    invoke-direct {v3, p0}, Lcom/apple/android/music/room/BaseMediaApiRoomFragment$b;-><init>(Lcom/apple/android/music/room/BaseMediaApiRoomFragment;)V

    .line 76
    .line 77
    .line 78
    new-instance v4, LH0/h;

    .line 79
    .line 80
    const v5, 0x67b0ea03

    .line 81
    .line 82
    .line 83
    invoke-direct {v4, v5, v3, v1}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {p1, v4}, Landroidx/compose/ui/platform/ComposeView;->setContent(Loi/p;)V

    .line 87
    .line 88
    .line 89
    :goto_1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    if-eqz p1, :cond_2

    .line 94
    .line 95
    const-string v3, "titleOfPage"

    .line 96
    .line 97
    invoke-virtual {p1, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    if-eqz p1, :cond_2

    .line 102
    .line 103
    if-nez p3, :cond_2

    .line 104
    .line 105
    goto :goto_2

    .line 106
    :cond_2
    move-object p1, p2

    .line 107
    :goto_2
    iput-object p1, p0, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;->e:Ljava/lang/String;

    .line 108
    .line 109
    invoke-virtual {p0, p1}, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;->r1(Ljava/lang/String;)Lcom/airbnb/epoxy/r;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    iget-object p3, p0, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;->b:Lq8/n4;

    .line 114
    .line 115
    if-eqz p3, :cond_7

    .line 116
    .line 117
    iget-object p3, p3, Lq8/n4;->a0:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 118
    .line 119
    invoke-virtual {p3, p1}, Lcom/airbnb/epoxy/EpoxyRecyclerView;->setController(Lcom/airbnb/epoxy/r;)V

    .line 120
    .line 121
    .line 122
    iput-object p1, p0, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;->c:Lcom/airbnb/epoxy/r;

    .line 123
    .line 124
    invoke-virtual {p0}, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;->w1()I

    .line 125
    .line 126
    .line 127
    move-result v4

    .line 128
    if-le v4, v1, :cond_5

    .line 129
    .line 130
    iget-object p1, p0, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;->c:Lcom/airbnb/epoxy/r;

    .line 131
    .line 132
    if-eqz p1, :cond_3

    .line 133
    .line 134
    invoke-virtual {p1, v4}, Lcom/airbnb/epoxy/r;->setSpanCount(I)V

    .line 135
    .line 136
    .line 137
    :cond_3
    new-instance p1, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 138
    .line 139
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 140
    .line 141
    .line 142
    invoke-direct {p1, v4}, Landroidx/recyclerview/widget/GridLayoutManager;-><init>(I)V

    .line 143
    .line 144
    .line 145
    iget-object p3, p0, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;->c:Lcom/airbnb/epoxy/r;

    .line 146
    .line 147
    if-eqz p3, :cond_4

    .line 148
    .line 149
    invoke-virtual {p3}, Lcom/airbnb/epoxy/r;->getSpanSizeLookup()Landroidx/recyclerview/widget/GridLayoutManager$c;

    .line 150
    .line 151
    .line 152
    move-result-object p3

    .line 153
    goto :goto_3

    .line 154
    :cond_4
    move-object p3, p2

    .line 155
    :goto_3
    iput-object p3, p1, Landroidx/recyclerview/widget/GridLayoutManager;->n0:Landroidx/recyclerview/widget/GridLayoutManager$c;

    .line 156
    .line 157
    invoke-virtual {p0}, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;->getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;

    .line 158
    .line 159
    .line 160
    move-result-object p3

    .line 161
    invoke-virtual {p3, p1}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$n;)V

    .line 162
    .line 163
    .line 164
    invoke-virtual {p0}, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;->getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;

    .line 165
    .line 166
    .line 167
    move-result-object p1

    .line 168
    invoke-virtual {p0}, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;->x1()I

    .line 169
    .line 170
    .line 171
    move-result v6

    .line 172
    invoke-virtual {p0}, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;->v1()I

    .line 173
    .line 174
    .line 175
    move-result v7

    .line 176
    invoke-virtual {p0}, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;->s1()I

    .line 177
    .line 178
    .line 179
    move-result v8

    .line 180
    new-instance v3, Lcom/apple/android/music/room/BaseMediaApiRoomFragment$c;

    .line 181
    .line 182
    move-object v5, p0

    .line 183
    invoke-direct/range {v3 .. v8}, Lcom/apple/android/music/room/BaseMediaApiRoomFragment$c;-><init>(ILcom/apple/android/music/room/BaseMediaApiRoomFragment;III)V

    .line 184
    .line 185
    .line 186
    invoke-virtual {p1, v3}, Landroidx/recyclerview/widget/RecyclerView;->g(Landroidx/recyclerview/widget/RecyclerView$m;)V

    .line 187
    .line 188
    .line 189
    goto :goto_4

    .line 190
    :cond_5
    move-object v5, p0

    .line 191
    invoke-virtual {v5}, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;->getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;

    .line 192
    .line 193
    .line 194
    move-result-object p0

    .line 195
    invoke-virtual {v5}, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;->x1()I

    .line 196
    .line 197
    .line 198
    move-result v6

    .line 199
    invoke-virtual {v5}, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;->v1()I

    .line 200
    .line 201
    .line 202
    move-result v7

    .line 203
    invoke-virtual {v5}, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;->s1()I

    .line 204
    .line 205
    .line 206
    move-result v8

    .line 207
    new-instance v3, Lcom/apple/android/music/room/BaseMediaApiRoomFragment$d;

    .line 208
    .line 209
    invoke-direct/range {v3 .. v8}, Lcom/apple/android/music/room/BaseMediaApiRoomFragment$d;-><init>(ILcom/apple/android/music/room/BaseMediaApiRoomFragment;III)V

    .line 210
    .line 211
    .line 212
    iput-boolean v0, v3, Lcom/apple/android/music/common/F0;->j:Z

    .line 213
    .line 214
    iput v0, v3, Lcom/apple/android/music/common/F0;->f:I

    .line 215
    .line 216
    invoke-virtual {p0, v3}, Landroidx/recyclerview/widget/RecyclerView;->g(Landroidx/recyclerview/widget/RecyclerView$m;)V

    .line 217
    .line 218
    .line 219
    :goto_4
    iget-object p0, v5, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;->b:Lq8/n4;

    .line 220
    .line 221
    if-eqz p0, :cond_6

    .line 222
    .line 223
    iget-object p0, p0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 224
    .line 225
    return-object p0

    .line 226
    :cond_6
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 227
    .line 228
    .line 229
    throw p2

    .line 230
    :cond_7
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 231
    .line 232
    .line 233
    throw p2

    .line 234
    :cond_8
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 235
    .line 236
    .line 237
    throw p2
.end method

.method public final onDestroyView()V
    .locals 3

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onDestroyView()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;->getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$n;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    instance-of v1, v0, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    check-cast v0, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move-object v0, v2

    .line 21
    :goto_0
    if-eqz v0, :cond_1

    .line 22
    .line 23
    iput-object v2, v0, Landroidx/recyclerview/widget/GridLayoutManager;->n0:Landroidx/recyclerview/widget/GridLayoutManager$c;

    .line 24
    .line 25
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;->b:Lq8/n4;

    .line 26
    .line 27
    if-eqz v0, :cond_2

    .line 28
    .line 29
    iget-object v0, v0, Lq8/n4;->a0:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 30
    .line 31
    invoke-virtual {v0}, Lcom/airbnb/epoxy/EpoxyRecyclerView;->z0()V

    .line 32
    .line 33
    .line 34
    iput-object v2, p0, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;->c:Lcom/airbnb/epoxy/r;

    .line 35
    .line 36
    return-void

    .line 37
    :cond_2
    const-string p0, "mBinding"

    .line 38
    .line 39
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    throw v2
.end method

.method public final onPause()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/o;->onPause()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;->u1()Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iget-object p0, p0, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;->c:Lcom/airbnb/epoxy/r;

    .line 9
    .line 10
    invoke-virtual {v0, p0}, Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;->onSaveInstanceState(Lcom/airbnb/epoxy/r;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final onSaveInstanceState(Landroid/os/Bundle;)V
    .locals 1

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
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->isCurrentNavigationDestination()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-object p0, p0, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;->c:Lcom/airbnb/epoxy/r;

    .line 16
    .line 17
    if-eqz p0, :cond_0

    .line 18
    .line 19
    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/r;->onSaveInstanceState(Landroid/os/Bundle;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method public onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 4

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
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->isAddMusicMode()Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    const/4 p2, 0x0

    .line 14
    const/4 v0, 0x1

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    if-eqz p1, :cond_0

    .line 22
    .line 23
    invoke-static {p1}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt;->c(Landroid/os/Bundle;)Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-ne p1, v0, :cond_0

    .line 28
    .line 29
    goto :goto_2

    .line 30
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;->b:Lq8/n4;

    .line 31
    .line 32
    if-eqz p1, :cond_4

    .line 33
    .line 34
    iget-object p1, p1, Lq8/n4;->a0:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 35
    .line 36
    const-string v1, "roomEpoxyRecycler"

    .line 37
    .line 38
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    const-string v2, "getViewLifecycleOwner(...)"

    .line 46
    .line 47
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getFloatingElementsViewModel()Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    invoke-virtual {v2}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->getContainerBottomGradientOverlayColor()Landroidx/lifecycle/H;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    invoke-virtual {p0}, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;->y1()Z

    .line 59
    .line 60
    .line 61
    move-result v3

    .line 62
    if-eqz v3, :cond_2

    .line 63
    .line 64
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->isTablet()Z

    .line 65
    .line 66
    .line 67
    move-result v3

    .line 68
    if-eqz v3, :cond_1

    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_1
    const/4 v3, 0x0

    .line 72
    goto :goto_1

    .line 73
    :cond_2
    :goto_0
    move v3, v0

    .line 74
    :goto_1
    invoke-static {p1, v1, v2, v3}, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a;->d(Landroidx/recyclerview/widget/RecyclerView;Landroidx/lifecycle/C;Landroidx/lifecycle/H;Z)V

    .line 75
    .line 76
    .line 77
    :goto_2
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->getLoader()Lcom/apple/android/music/common/views/Loader;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    invoke-virtual {p1, v0}, Lcom/apple/android/music/common/views/Loader;->e(Z)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {p0}, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;->u1()Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    invoke-virtual {p1}, Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;->load()Landroidx/lifecycle/H;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/fragment/c2;

    .line 97
    .line 98
    const/4 v2, 0x2

    .line 99
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/collection/mediaapi/fragment/c2;-><init>(Landroidx/fragment/app/o;I)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {p1, v0, v1}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {p0}, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;->t1()Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    invoke-virtual {p1}, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;->getSocialBadgingLiveResult()Landroidx/lifecycle/H;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/fragment/d2;

    .line 118
    .line 119
    const/4 v2, 0x1

    .line 120
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/collection/mediaapi/fragment/d2;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;I)V

    .line 121
    .line 122
    .line 123
    invoke-virtual {p1, v0, v1}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {p0}, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;->A1()Z

    .line 127
    .line 128
    .line 129
    move-result p1

    .line 130
    if-eqz p1, :cond_3

    .line 131
    .line 132
    sget-object p1, Lcom/apple/android/music/player/e;->g:LQj/l0;

    .line 133
    .line 134
    const/4 v0, 0x3

    .line 135
    invoke-static {p1, p2, v0}, Landroidx/lifecycle/n;->b(LQj/g;Lei/e;I)Landroidx/lifecycle/CoroutineLiveData;

    .line 136
    .line 137
    .line 138
    move-result-object p1

    .line 139
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 140
    .line 141
    .line 142
    move-result-object p2

    .line 143
    new-instance v0, LBa/W;

    .line 144
    .line 145
    const/4 v1, 0x7

    .line 146
    invoke-direct {v0, p0, v1}, LBa/W;-><init>(Ljava/lang/Object;I)V

    .line 147
    .line 148
    .line 149
    new-instance p0, Lcom/apple/android/music/room/BaseMediaApiRoomFragment$sam$androidx_lifecycle_Observer$0;

    .line 150
    .line 151
    invoke-direct {p0, v0}, Lcom/apple/android/music/room/BaseMediaApiRoomFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 152
    .line 153
    .line 154
    invoke-virtual {p1, p2, p0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 155
    .line 156
    .line 157
    :cond_3
    return-void

    .line 158
    :cond_4
    const-string p0, "mBinding"

    .line 159
    .line 160
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 161
    .line 162
    .line 163
    throw p2
.end method

.method public abstract r1(Ljava/lang/String;)Lcom/airbnb/epoxy/r;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")TU;"
        }
    .end annotation
.end method

.method public reload()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->getLoader()Lcom/apple/android/music/common/views/Loader;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-virtual {v0, v1}, Lcom/apple/android/music/common/views/Loader;->e(Z)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->removeErrorPage()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;->u1()Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;->reload()V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;->t1()Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    const/4 v0, 0x0

    .line 24
    invoke-virtual {p0, v0}, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;->reload(Z)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public reloadFromFavoriteUpdateEvent(Lcom/apple/android/music/common/v0;)V
    .locals 1

    .line 1
    const-string v0, "newFavoriteStateItem"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;->u1()Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p0}, Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;->reload()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final s1()I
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
    invoke-static {v0}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt;->c(Landroid/os/Bundle;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x1

    .line 12
    if-ne v0, v1, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    const v0, 0x7f070527

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, v0}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    return p0

    .line 26
    :cond_0
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 27
    .line 28
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-static {v0}, Lcom/apple/android/music/utils/f1;->j(Landroid/content/Context;)Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-eqz v0, :cond_1

    .line 37
    .line 38
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    const v0, 0x7f07013a

    .line 43
    .line 44
    .line 45
    invoke-virtual {p0, v0}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 46
    .line 47
    .line 48
    move-result p0

    .line 49
    return p0

    .line 50
    :cond_1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    const v0, 0x7f0700e6

    .line 55
    .line 56
    .line 57
    invoke-virtual {p0, v0}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 58
    .line 59
    .line 60
    move-result p0

    .line 61
    return p0
.end method

.method public final t1()Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;->a:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;

    .line 8
    .line 9
    return-object p0
.end method

.method public abstract u1()Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel<",
            "TT;>;"
        }
    .end annotation
.end method

.method public final v1()I
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const v1, 0x7f0700e6

    .line 6
    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-static {v0}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt;->c(Landroid/os/Bundle;)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    const/4 v2, 0x1

    .line 15
    if-ne v0, v2, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    invoke-virtual {p0, v1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    return p0

    .line 26
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-static {v0}, Lcom/apple/android/music/utils/f1;->j(Landroid/content/Context;)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    const v0, 0x7f0703f3

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0, v0}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 44
    .line 45
    .line 46
    move-result p0

    .line 47
    return p0

    .line 48
    :cond_1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    invoke-virtual {p0, v1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 53
    .line 54
    .line 55
    move-result p0

    .line 56
    return p0
.end method

.method public w1()I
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
    invoke-static {v0}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt;->c(Landroid/os/Bundle;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x1

    .line 12
    if-ne v0, v1, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    const v0, 0x7f0b0078

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, v0}, Landroid/content/res/Resources;->getInteger(I)I

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    return p0

    .line 26
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    invoke-static {p0}, Lcom/apple/android/music/utils/f1;->e(Landroid/content/Context;)I

    .line 31
    .line 32
    .line 33
    move-result p0

    .line 34
    return p0
.end method

.method public final x1()I
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-static {v0}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt;->c(Landroid/os/Bundle;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-ne v0, v1, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    const v2, 0x7f070527

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-static {v0}, Lcom/apple/android/music/utils/f1;->j(Landroid/content/Context;)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    const v2, 0x7f07013a

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    goto :goto_0

    .line 48
    :cond_1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    const v2, 0x7f0700e6

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    :goto_0
    iget-object v2, p0, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;->d:Ljava/lang/Integer;

    .line 60
    .line 61
    if-nez v2, :cond_2

    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_2
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 65
    .line 66
    .line 67
    move-result v2

    .line 68
    if-ne v2, v1, :cond_3

    .line 69
    .line 70
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    const v1, 0x7f070194

    .line 75
    .line 76
    .line 77
    invoke-virtual {p0, v1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 78
    .line 79
    .line 80
    move-result p0

    .line 81
    sub-int/2addr v0, p0

    .line 82
    :cond_3
    :goto_1
    return v0
.end method

.method public final y1()Z
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;->e:Ljava/lang/String;

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    if-eqz p0, :cond_1

    .line 5
    .line 6
    invoke-static {p0}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 p0, 0x0

    .line 14
    goto :goto_1

    .line 15
    :cond_1
    :goto_0
    move p0, v0

    .line 16
    :goto_1
    xor-int/2addr p0, v0

    .line 17
    return p0
.end method

.method public z1(Ljava/lang/Object;Ljava/util/Map;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/util/List<",
            "Lcom/apple/android/music/utils/t0<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/models/SocialProfile;",
            ">;>;>;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->removeErrorPage()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;->c:Lcom/airbnb/epoxy/r;

    .line 5
    .line 6
    instance-of v1, v0, Lcom/airbnb/epoxy/Typed2EpoxyController;

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    check-cast v0, Lcom/airbnb/epoxy/Typed2EpoxyController;

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    move-object v0, v2

    .line 15
    :goto_0
    if-eqz v0, :cond_1

    .line 16
    .line 17
    invoke-virtual {v0, p1, p2}, Lcom/airbnb/epoxy/Typed2EpoxyController;->setData(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    :cond_1
    instance-of p2, p1, Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 21
    .line 22
    if-eqz p2, :cond_2

    .line 23
    .line 24
    check-cast p1, Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_2
    move-object p1, v2

    .line 28
    :goto_1
    if-eqz p1, :cond_3

    .line 29
    .line 30
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    if-eqz p1, :cond_3

    .line 35
    .line 36
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getKind()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    :cond_3
    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    const-string p2, "concerts-for-you"

    .line 45
    .line 46
    invoke-virtual {p1, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    if-eqz p1, :cond_4

    .line 51
    .line 52
    new-instance p1, Lkotlin/Pair;

    .line 53
    .line 54
    const-string p2, "name"

    .line 55
    .line 56
    const-string v0, "seeAllConcertsForYou"

    .line 57
    .line 58
    invoke-direct {p1, p2, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    invoke-static {p1}, Lbi/G;->o(Lkotlin/Pair;)Ljava/util/Map;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->setPageEventExtraFields(Ljava/util/Map;)V

    .line 66
    .line 67
    .line 68
    :cond_4
    iget-object p1, p0, Lcom/apple/android/music/common/BaseActivityFragment;->pageUrl:Ljava/lang/String;

    .line 69
    .line 70
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onPageContentReady(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    return-void
.end method
