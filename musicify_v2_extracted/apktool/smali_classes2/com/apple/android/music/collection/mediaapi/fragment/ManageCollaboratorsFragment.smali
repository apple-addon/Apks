.class public final Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment;
.super Landroidx/fragment/app/DialogFragment;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment;",
        "Landroidx/fragment/app/DialogFragment;",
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


# instance fields
.field public a:Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;

.field public b:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

.field public final c:Landroidx/lifecycle/d0;

.field public d:Lcom/apple/android/music/common/views/Loader;


# direct methods
.method public constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, Landroidx/fragment/app/DialogFragment;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment$a;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment$a;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment;)V

    .line 7
    .line 8
    .line 9
    sget-object v1, Lai/m;->NONE:Lai/m;

    .line 10
    .line 11
    new-instance v2, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment$b;

    .line 12
    .line 13
    invoke-direct {v2, v0}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment$b;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment$a;)V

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
    new-instance v2, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment$c;

    .line 29
    .line 30
    invoke-direct {v2, v0}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment$c;-><init>(Lai/k;)V

    .line 31
    .line 32
    .line 33
    new-instance v3, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment$d;

    .line 34
    .line 35
    invoke-direct {v3, v0}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment$d;-><init>(Lai/k;)V

    .line 36
    .line 37
    .line 38
    new-instance v4, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment$e;

    .line 39
    .line 40
    invoke-direct {v4, p0, v0}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment$e;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment;Lai/k;)V

    .line 41
    .line 42
    .line 43
    invoke-static {p0, v1, v2, v3, v4}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment;->c:Landroidx/lifecycle/d0;

    .line 48
    .line 49
    return-void
.end method


# virtual methods
.method public final d1()Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment;->c:Landroidx/lifecycle/d0;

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

.method public final onCancel(Landroid/content/DialogInterface;)V
    .locals 1

    .line 1
    const-string v0, "dialog"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Landroidx/fragment/app/DialogFragment;->onCancel(Landroid/content/DialogInterface;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    instance-of p1, p0, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 14
    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    check-cast p0, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 p0, 0x0

    .line 21
    :goto_0
    if-eqz p0, :cond_1

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/BaseActivity;->O0()V

    .line 24
    .line 25
    .line 26
    :cond_1
    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/DialogFragment;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    const v0, 0x7f15001c

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, p1, v0}, Landroidx/fragment/app/DialogFragment;->setStyle(II)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 7

    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x1

    .line 3
    const/4 v2, 0x0

    .line 4
    const/4 v3, 0x4

    .line 5
    const-string v4, "inflater"

    .line 6
    .line 7
    invoke-static {p1, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-super {p0, p1, p2, p3}, Landroidx/fragment/app/o;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;

    .line 11
    .line 12
    .line 13
    sget-object p3, Landroidx/databinding/g;->b:Lq8/W2;

    .line 14
    .line 15
    const v4, 0x7f0d0249

    .line 16
    .line 17
    .line 18
    invoke-static {p1, v4, p2, v2, p3}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    const-string p2, "inflate(...)"

    .line 23
    .line 24
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    check-cast p1, Lq8/N4;

    .line 28
    .line 29
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment;->d1()Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 34
    .line 35
    .line 36
    move-result-object p3

    .line 37
    invoke-virtual {p2, p3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->parseArguments(Landroid/os/Bundle;)V

    .line 38
    .line 39
    .line 40
    iget-object p2, p1, Lq8/N4;->e0:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 41
    .line 42
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment;->b:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 43
    .line 44
    iget-object p2, p1, Lq8/N4;->b0:Lcom/apple/android/music/common/views/Loader;

    .line 45
    .line 46
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment;->d:Lcom/apple/android/music/common/views/Loader;

    .line 47
    .line 48
    new-instance p2, Lcom/apple/android/music/collection/mediaapi/fragment/U;

    .line 49
    .line 50
    invoke-direct {p2, p0, v2}, Lcom/apple/android/music/collection/mediaapi/fragment/U;-><init>(Landroidx/fragment/app/DialogFragment;I)V

    .line 51
    .line 52
    .line 53
    iget-object p3, p1, Lq8/N4;->Y:Landroid/widget/ImageView;

    .line 54
    .line 55
    invoke-virtual {p3, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 56
    .line 57
    .line 58
    new-instance p2, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;

    .line 59
    .line 60
    sget-object p3, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 61
    .line 62
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 63
    .line 64
    .line 65
    move-result-object p3

    .line 66
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment;->d1()Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 67
    .line 68
    .line 69
    move-result-object v4

    .line 70
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 71
    .line 72
    .line 73
    move-result-object v5

    .line 74
    const-string v6, "getViewLifecycleOwner(...)"

    .line 75
    .line 76
    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    invoke-direct {p2, p3, v4, v5}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;-><init>(Landroid/content/Context;Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;Landroidx/lifecycle/C;)V

    .line 80
    .line 81
    .line 82
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment;->a:Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;

    .line 83
    .line 84
    iget-object p3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment;->b:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 85
    .line 86
    if-eqz p3, :cond_0

    .line 87
    .line 88
    invoke-virtual {p3, p2}, Lcom/airbnb/epoxy/EpoxyRecyclerView;->setController(Lcom/airbnb/epoxy/r;)V

    .line 89
    .line 90
    .line 91
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment;->d1()Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 92
    .line 93
    .line 94
    move-result-object p2

    .line 95
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment;->d1()Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 96
    .line 97
    .line 98
    move-result-object p3

    .line 99
    invoke-virtual {p3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->isHost()Z

    .line 100
    .line 101
    .line 102
    move-result p3

    .line 103
    invoke-virtual {p2, p3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->queryPlaylistCollaborators(Z)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment;->d1()Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 107
    .line 108
    .line 109
    move-result-object p2

    .line 110
    invoke-virtual {p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->getManageCollabLiveData()Landroidx/lifecycle/H;

    .line 111
    .line 112
    .line 113
    move-result-object p2

    .line 114
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 115
    .line 116
    .line 117
    move-result-object p3

    .line 118
    new-instance v4, LW/n;

    .line 119
    .line 120
    const/4 v5, 0x5

    .line 121
    invoke-direct {v4, p0, v5}, LW/n;-><init>(Ljava/lang/Object;I)V

    .line 122
    .line 123
    .line 124
    new-instance v5, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment$sam$androidx_lifecycle_Observer$0;

    .line 125
    .line 126
    invoke-direct {v5, v4}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {p2, p3, v5}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 133
    .line 134
    .line 135
    move-result-object p2

    .line 136
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 137
    .line 138
    .line 139
    move-result-object p3

    .line 140
    new-instance v4, LG8/k;

    .line 141
    .line 142
    invoke-direct {v4, p0}, LG8/k;-><init>(Ljava/lang/Object;)V

    .line 143
    .line 144
    .line 145
    const-string v5, "refreshcollabkey"

    .line 146
    .line 147
    invoke-virtual {p2, v5, p3, v4}, Landroidx/fragment/app/G;->h0(Ljava/lang/String;Landroidx/lifecycle/C;Landroidx/fragment/app/M;)V

    .line 148
    .line 149
    .line 150
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment;->d1()Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 151
    .line 152
    .line 153
    move-result-object p2

    .line 154
    invoke-virtual {p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->getCollaboratorSelectedLiveData()Landroidx/lifecycle/H;

    .line 155
    .line 156
    .line 157
    move-result-object p2

    .line 158
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 159
    .line 160
    .line 161
    move-result-object p3

    .line 162
    new-instance v4, LCk/j0;

    .line 163
    .line 164
    invoke-direct {v4, p0, v1}, LCk/j0;-><init>(Ljava/lang/Object;I)V

    .line 165
    .line 166
    .line 167
    new-instance v5, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment$sam$androidx_lifecycle_Observer$0;

    .line 168
    .line 169
    invoke-direct {v5, v4}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 170
    .line 171
    .line 172
    invoke-virtual {p2, p3, v5}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 173
    .line 174
    .line 175
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment;->d1()Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 176
    .line 177
    .line 178
    move-result-object p2

    .line 179
    invoke-virtual {p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->getCollabActionsLiveData()Landroidx/lifecycle/H;

    .line 180
    .line 181
    .line 182
    move-result-object p2

    .line 183
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 184
    .line 185
    .line 186
    move-result-object p3

    .line 187
    new-instance v4, LCk/k0;

    .line 188
    .line 189
    const/4 v5, 0x3

    .line 190
    invoke-direct {v4, p0, v5}, LCk/k0;-><init>(Ljava/lang/Object;I)V

    .line 191
    .line 192
    .line 193
    new-instance v5, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment$sam$androidx_lifecycle_Observer$0;

    .line 194
    .line 195
    invoke-direct {v5, v4}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 196
    .line 197
    .line 198
    invoke-virtual {p2, p3, v5}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 199
    .line 200
    .line 201
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment;->d1()Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 202
    .line 203
    .line 204
    move-result-object p2

    .line 205
    invoke-virtual {p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->getEndCollabLiveData()Landroidx/lifecycle/H;

    .line 206
    .line 207
    .line 208
    move-result-object p2

    .line 209
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 210
    .line 211
    .line 212
    move-result-object p3

    .line 213
    new-instance v4, LCk/l0;

    .line 214
    .line 215
    invoke-direct {v4, p0, v0}, LCk/l0;-><init>(Ljava/lang/Object;I)V

    .line 216
    .line 217
    .line 218
    new-instance v5, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment$sam$androidx_lifecycle_Observer$0;

    .line 219
    .line 220
    invoke-direct {v5, v4}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 221
    .line 222
    .line 223
    invoke-virtual {p2, p3, v5}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 224
    .line 225
    .line 226
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment;->d1()Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 227
    .line 228
    .line 229
    move-result-object p2

    .line 230
    invoke-virtual {p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->getLeaveCollabLiveData()Landroidx/lifecycle/H;

    .line 231
    .line 232
    .line 233
    move-result-object p2

    .line 234
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 235
    .line 236
    .line 237
    move-result-object p3

    .line 238
    new-instance v4, LK/P;

    .line 239
    .line 240
    invoke-direct {v4, p0, v3}, LK/P;-><init>(Ljava/lang/Object;I)V

    .line 241
    .line 242
    .line 243
    new-instance v5, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment$sam$androidx_lifecycle_Observer$0;

    .line 244
    .line 245
    invoke-direct {v5, v4}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 246
    .line 247
    .line 248
    invoke-virtual {p2, p3, v5}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 249
    .line 250
    .line 251
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment;->d1()Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 252
    .line 253
    .line 254
    move-result-object p2

    .line 255
    invoke-virtual {p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->getSwipeCancelUIRefreshLiveData()Landroidx/lifecycle/H;

    .line 256
    .line 257
    .line 258
    move-result-object p2

    .line 259
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 260
    .line 261
    .line 262
    move-result-object p3

    .line 263
    new-instance v4, Lb9/a;

    .line 264
    .line 265
    invoke-direct {v4, p0, v1}, Lb9/a;-><init>(Ljava/lang/Object;I)V

    .line 266
    .line 267
    .line 268
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment$sam$androidx_lifecycle_Observer$0;

    .line 269
    .line 270
    invoke-direct {v1, v4}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 271
    .line 272
    .line 273
    invoke-virtual {p2, p3, v1}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 274
    .line 275
    .line 276
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment;->d1()Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 277
    .line 278
    .line 279
    move-result-object p2

    .line 280
    invoke-virtual {p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->getSwipeProceedUIRefreshLiveData()Landroidx/lifecycle/H;

    .line 281
    .line 282
    .line 283
    move-result-object p2

    .line 284
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 285
    .line 286
    .line 287
    move-result-object p3

    .line 288
    new-instance v1, LU5/e;

    .line 289
    .line 290
    invoke-direct {v1, p0, v0}, LU5/e;-><init>(Ljava/lang/Object;I)V

    .line 291
    .line 292
    .line 293
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment$sam$androidx_lifecycle_Observer$0;

    .line 294
    .line 295
    invoke-direct {v0, v1}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 296
    .line 297
    .line 298
    invoke-virtual {p2, p3, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 299
    .line 300
    .line 301
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment;->d1()Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 302
    .line 303
    .line 304
    move-result-object p2

    .line 305
    invoke-virtual {p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->getRemoveCollabLiveData()Landroidx/lifecycle/H;

    .line 306
    .line 307
    .line 308
    move-result-object p2

    .line 309
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 310
    .line 311
    .line 312
    move-result-object p3

    .line 313
    new-instance v0, LVb/B;

    .line 314
    .line 315
    invoke-direct {v0, p0, v3}, LVb/B;-><init>(Ljava/lang/Object;I)V

    .line 316
    .line 317
    .line 318
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment$sam$androidx_lifecycle_Observer$0;

    .line 319
    .line 320
    invoke-direct {v1, v0}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 321
    .line 322
    .line 323
    invoke-virtual {p2, p3, v1}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 324
    .line 325
    .line 326
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment;->b:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 327
    .line 328
    invoke-static {v2, v3}, Landroidx/recyclerview/widget/p$d;->n(II)I

    .line 329
    .line 330
    .line 331
    move-result p3

    .line 332
    const-class v0, Lcom/apple/android/music/v0;

    .line 333
    .line 334
    filled-new-array {v0}, [Ljava/lang/Class;

    .line 335
    .line 336
    .line 337
    move-result-object v0

    .line 338
    new-instance v1, Lcom/airbnb/epoxy/H;

    .line 339
    .line 340
    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 341
    .line 342
    .line 343
    move-result-object v0

    .line 344
    invoke-direct {v1, p2, p3, v0}, Lcom/airbnb/epoxy/H;-><init>(Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;ILjava/util/List;)V

    .line 345
    .line 346
    .line 347
    new-instance p3, Lcom/apple/android/music/collection/mediaapi/fragment/Y;

    .line 348
    .line 349
    invoke-direct {p3, p0}, Lcom/apple/android/music/collection/mediaapi/fragment/Y;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment;)V

    .line 350
    .line 351
    .line 352
    new-instance p0, Landroidx/recyclerview/widget/p;

    .line 353
    .line 354
    new-instance v0, Lcom/airbnb/epoxy/G;

    .line 355
    .line 356
    invoke-direct {v0, v1, p3}, Lcom/airbnb/epoxy/G;-><init>(Lcom/airbnb/epoxy/H;Lcom/apple/android/music/collection/mediaapi/fragment/Y;)V

    .line 357
    .line 358
    .line 359
    invoke-direct {p0, v0}, Landroidx/recyclerview/widget/p;-><init>(Landroidx/recyclerview/widget/p$d;)V

    .line 360
    .line 361
    .line 362
    invoke-virtual {p0, p2}, Landroidx/recyclerview/widget/p;->i(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 363
    .line 364
    .line 365
    iget-object p0, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 366
    .line 367
    const-string p1, "getRoot(...)"

    .line 368
    .line 369
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 370
    .line 371
    .line 372
    return-object p0
.end method

.method public final onDestroyView()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/DialogFragment;->onDestroyView()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment;->d1()Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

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
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment;->d1()Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->getResultBundle()Landroid/os/Bundle;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    const-string v1, "managecollabkey"

    .line 26
    .line 27
    invoke-static {v0, p0, v1}, Lk8/V;->d(Landroid/os/Bundle;Landroidx/fragment/app/o;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    :cond_0
    return-void
.end method

.method public final onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 2

    .line 1
    const-string p2, "view"

    .line 2
    .line 3
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 p2, -0x1

    .line 7
    :try_start_0
    invoke-virtual {p1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const v1, 0x7f0703c1

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    invoke-virtual {p1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    const v1, 0x7f0703c0

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1, v1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    invoke-virtual {p0}, Landroidx/fragment/app/DialogFragment;->getDialog()Landroid/app/Dialog;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    if-eqz v1, :cond_2

    .line 34
    .line 35
    invoke-virtual {v1}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    if-eqz v1, :cond_2

    .line 40
    .line 41
    if-nez v0, :cond_0

    .line 42
    .line 43
    move v0, p2

    .line 44
    :cond_0
    if-nez p1, :cond_1

    .line 45
    .line 46
    move p1, p2

    .line 47
    :cond_1
    invoke-virtual {v1, v0, p1}, Landroid/view/Window;->setLayout(II)V
    :try_end_0
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :catch_0
    invoke-virtual {p0}, Landroidx/fragment/app/DialogFragment;->getDialog()Landroid/app/Dialog;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    if-eqz p1, :cond_2

    .line 56
    .line 57
    invoke-virtual {p1}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    if-eqz p1, :cond_2

    .line 62
    .line 63
    invoke-virtual {p1, p2, p2}, Landroid/view/Window;->setLayout(II)V

    .line 64
    .line 65
    .line 66
    :cond_2
    :goto_0
    invoke-virtual {p0}, Landroidx/fragment/app/DialogFragment;->getDialog()Landroid/app/Dialog;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    if-eqz p1, :cond_3

    .line 71
    .line 72
    const/4 p2, 0x1

    .line 73
    invoke-virtual {p1, p2}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 74
    .line 75
    .line 76
    :cond_3
    invoke-virtual {p0}, Landroidx/fragment/app/DialogFragment;->getDialog()Landroid/app/Dialog;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    if-eqz p0, :cond_4

    .line 81
    .line 82
    invoke-virtual {p0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    if-eqz p0, :cond_4

    .line 87
    .line 88
    invoke-virtual {p0}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    .line 89
    .line 90
    .line 91
    move-result-object p0

    .line 92
    if-eqz p0, :cond_4

    .line 93
    .line 94
    const p1, 0x7f15001d

    .line 95
    .line 96
    .line 97
    iput p1, p0, Landroid/view/WindowManager$LayoutParams;->windowAnimations:I

    .line 98
    .line 99
    :cond_4
    return-void
.end method
