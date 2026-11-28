.class public final Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsFragment;
.super Lcom/apple/android/music/common/BaseActivityFragment;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsFragment;",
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
.field public static final synthetic c:I


# instance fields
.field public a:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

.field public final b:Landroidx/lifecycle/d0;


# direct methods
.method public constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/common/BaseActivityFragment;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsFragment$b;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsFragment$b;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsFragment;)V

    .line 7
    .line 8
    .line 9
    sget-object v1, Lai/m;->NONE:Lai/m;

    .line 10
    .line 11
    new-instance v2, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsFragment$c;

    .line 12
    .line 13
    invoke-direct {v2, v0}, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsFragment$c;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsFragment$b;)V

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
    const-class v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 23
    .line 24
    invoke-virtual {v1, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    new-instance v2, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsFragment$d;

    .line 29
    .line 30
    invoke-direct {v2, v0}, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsFragment$d;-><init>(Lai/k;)V

    .line 31
    .line 32
    .line 33
    new-instance v3, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsFragment$e;

    .line 34
    .line 35
    invoke-direct {v3, v0}, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsFragment$e;-><init>(Lai/k;)V

    .line 36
    .line 37
    .line 38
    new-instance v4, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsFragment$f;

    .line 39
    .line 40
    invoke-direct {v4, p0, v0}, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsFragment$f;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsFragment;Lai/k;)V

    .line 41
    .line 42
    .line 43
    invoke-static {p0, v1, v2, v3, v4}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsFragment;->b:Landroidx/lifecycle/d0;

    .line 48
    .line 49
    return-void
.end method


# virtual methods
.method public final observeChangesForNavigationFragment()V
    .locals 0

    .line 1
    return-void
.end method

.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 4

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
    sget-object p3, Landroidx/databinding/g;->b:Lq8/W2;

    .line 10
    .line 11
    const v0, 0x7f0d0249

    .line 12
    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-static {p1, v0, p2, v1, p3}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    move-object p2, p1

    .line 20
    check-cast p2, Lq8/N4;

    .line 21
    .line 22
    iget-object p3, p2, Lq8/N4;->a0:Landroidx/compose/ui/platform/ComposeView;

    .line 23
    .line 24
    sget-object v0, Lp1/i1$c;->a:Lp1/i1$c;

    .line 25
    .line 26
    invoke-virtual {p3, v0}, Lp1/a;->setViewCompositionStrategy(Lp1/i1;)V

    .line 27
    .line 28
    .line 29
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsFragment$a;

    .line 30
    .line 31
    invoke-direct {v0, p2}, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsFragment$a;-><init>(Lq8/N4;)V

    .line 32
    .line 33
    .line 34
    new-instance p2, LH0/h;

    .line 35
    .line 36
    const v2, 0x541b4ac4

    .line 37
    .line 38
    .line 39
    const/4 v3, 0x1

    .line 40
    invoke-direct {p2, v2, v0, v3}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p3, p2}, Landroidx/compose/ui/platform/ComposeView;->setContent(Loi/p;)V

    .line 44
    .line 45
    .line 46
    const-string p2, "apply(...)"

    .line 47
    .line 48
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    check-cast p1, Lq8/N4;

    .line 52
    .line 53
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsFragment;->r1()Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 54
    .line 55
    .line 56
    move-result-object p2

    .line 57
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 58
    .line 59
    .line 60
    move-result-object p3

    .line 61
    invoke-virtual {p2, p3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->parseArguments(Landroid/os/Bundle;)V

    .line 62
    .line 63
    .line 64
    iget-object p2, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 65
    .line 66
    instance-of p3, p2, Landroid/view/ViewGroup;

    .line 67
    .line 68
    if-eqz p3, :cond_0

    .line 69
    .line 70
    check-cast p2, Landroid/view/ViewGroup;

    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_0
    const/4 p2, 0x0

    .line 74
    :goto_0
    iput-object p2, p0, Lcom/apple/android/music/common/fragment/a;->rootView:Landroid/view/ViewGroup;

    .line 75
    .line 76
    iget-object p2, p1, Lq8/N4;->Y:Landroid/widget/ImageView;

    .line 77
    .line 78
    const/16 p3, 0x8

    .line 79
    .line 80
    invoke-virtual {p2, p3}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 81
    .line 82
    .line 83
    iget-object p2, p1, Lq8/N4;->c0:Lcom/apple/android/music/common/views/AutosizeTextView;

    .line 84
    .line 85
    invoke-virtual {p2, p3}, Landroid/view/View;->setVisibility(I)V

    .line 86
    .line 87
    .line 88
    iget-object p1, p1, Lq8/N4;->e0:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 89
    .line 90
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsFragment;->a:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 91
    .line 92
    new-instance p2, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;

    .line 93
    .line 94
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 95
    .line 96
    .line 97
    move-result-object p3

    .line 98
    const-string v0, "requireContext(...)"

    .line 99
    .line 100
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsFragment;->r1()Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    invoke-direct {p2, p3, v0}, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsEpoxyController;-><init>(Landroid/content/Context;Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;)V

    .line 108
    .line 109
    .line 110
    iget-object p3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsFragment;->a:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 111
    .line 112
    if-eqz p3, :cond_1

    .line 113
    .line 114
    invoke-virtual {p3, p2}, Lcom/airbnb/epoxy/EpoxyRecyclerView;->setController(Lcom/airbnb/epoxy/r;)V

    .line 115
    .line 116
    .line 117
    :cond_1
    const-string p3, "recyclerView"

    .line 118
    .line 119
    invoke-static {p1, p3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 123
    .line 124
    .line 125
    move-result-object p3

    .line 126
    const-string v0, "getViewLifecycleOwner(...)"

    .line 127
    .line 128
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getFloatingElementsViewModel()Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    invoke-virtual {v0}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->getContainerBottomGradientOverlayColor()Landroidx/lifecycle/H;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsFragment;->r1()Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 140
    .line 141
    .line 142
    move-result-object v2

    .line 143
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->getPlaylistCollectionItemView()Lcom/apple/android/music/model/Playlist;

    .line 144
    .line 145
    .line 146
    move-result-object v2

    .line 147
    invoke-virtual {v2}, Lcom/apple/android/music/model/Playlist;->getTitle()Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v2

    .line 151
    if-eqz v2, :cond_3

    .line 152
    .line 153
    invoke-static {v2}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 154
    .line 155
    .line 156
    move-result v2

    .line 157
    if-eqz v2, :cond_2

    .line 158
    .line 159
    goto :goto_1

    .line 160
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->isTablet()Z

    .line 161
    .line 162
    .line 163
    move-result v2

    .line 164
    if-eqz v2, :cond_4

    .line 165
    .line 166
    :cond_3
    :goto_1
    move v1, v3

    .line 167
    :cond_4
    invoke-static {p1, p3, v0, v1}, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a;->d(Landroidx/recyclerview/widget/RecyclerView;Landroidx/lifecycle/C;Landroidx/lifecycle/H;Z)V

    .line 168
    .line 169
    .line 170
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsFragment;->r1()Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 171
    .line 172
    .line 173
    move-result-object p1

    .line 174
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->getCollaboratorsListReadOnly()V

    .line 175
    .line 176
    .line 177
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsFragment;->r1()Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 178
    .line 179
    .line 180
    move-result-object p1

    .line 181
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->getCollaboratorsListLiveData()Landroidx/lifecycle/H;

    .line 182
    .line 183
    .line 184
    move-result-object p1

    .line 185
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 186
    .line 187
    .line 188
    move-result-object p3

    .line 189
    new-instance v0, LAa/i;

    .line 190
    .line 191
    const/4 v1, 0x3

    .line 192
    invoke-direct {v0, p2, v1, p0}, LAa/i;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 193
    .line 194
    .line 195
    new-instance p2, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsFragment$sam$androidx_lifecycle_Observer$0;

    .line 196
    .line 197
    invoke-direct {p2, v0}, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 198
    .line 199
    .line 200
    invoke-virtual {p1, p3, p2}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 201
    .line 202
    .line 203
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsFragment;->r1()Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 204
    .line 205
    .line 206
    move-result-object p1

    .line 207
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->getCollabActionsLiveData()Landroidx/lifecycle/H;

    .line 208
    .line 209
    .line 210
    move-result-object p1

    .line 211
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 212
    .line 213
    .line 214
    move-result-object p2

    .line 215
    new-instance p3, LL0/g;

    .line 216
    .line 217
    const/4 v0, 0x3

    .line 218
    invoke-direct {p3, p0, v0}, LL0/g;-><init>(Ljava/lang/Object;I)V

    .line 219
    .line 220
    .line 221
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsFragment$sam$androidx_lifecycle_Observer$0;

    .line 222
    .line 223
    invoke-direct {v0, p3}, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 224
    .line 225
    .line 226
    invoke-virtual {p1, p2, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 227
    .line 228
    .line 229
    iget-object p0, p0, Lcom/apple/android/music/common/fragment/a;->rootView:Landroid/view/ViewGroup;

    .line 230
    .line 231
    return-object p0
.end method

.method public final onDestroy()V
    .locals 3

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onDestroy()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsFragment;->r1()Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->getResultBundle()Landroid/os/Bundle;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsFragment;->r1()Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->getResultBundle()Landroid/os/Bundle;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    const-string v1, "refreshcollabkey"

    .line 24
    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getParentFragmentManager()Landroidx/fragment/app/G;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsFragment;->r1()Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->getResultBundle()Landroid/os/Bundle;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0, v1, v2}, Landroidx/fragment/app/G;->g0(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 43
    .line 44
    .line 45
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getParentFragmentManager()Landroidx/fragment/app/G;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    iget-object p0, p0, Landroidx/fragment/app/G;->l:Ljava/util/Map;

    .line 50
    .line 51
    invoke-interface {p0, v1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    check-cast p0, Landroidx/fragment/app/G$o;

    .line 56
    .line 57
    if-eqz p0, :cond_1

    .line 58
    .line 59
    iget-object v0, p0, Landroidx/fragment/app/G$o;->a:Landroidx/lifecycle/u;

    .line 60
    .line 61
    iget-object p0, p0, Landroidx/fragment/app/G$o;->c:Landroidx/fragment/app/G$g;

    .line 62
    .line 63
    invoke-virtual {v0, p0}, Landroidx/lifecycle/u;->d(Landroidx/lifecycle/B;)V

    .line 64
    .line 65
    .line 66
    :cond_1
    const/4 p0, 0x2

    .line 67
    invoke-static {p0}, Landroidx/fragment/app/G;->M(I)Z

    .line 68
    .line 69
    .line 70
    return-void
.end method

.method public final r1()Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsFragment;->b:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 8
    .line 9
    return-object p0
.end method
