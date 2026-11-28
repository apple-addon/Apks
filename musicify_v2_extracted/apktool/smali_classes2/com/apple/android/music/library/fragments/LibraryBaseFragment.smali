.class public abstract Lcom/apple/android/music/library/fragments/LibraryBaseFragment;
.super Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/library/fragments/LibraryBaseFragment$b;
    }
.end annotation


# static fields
.field public static final synthetic Q:I


# instance fields
.field public H:Landroid/widget/FrameLayout;

.field public L:Landroid/view/View;

.field public M:Lcom/apple/android/music/library/LibraryBaseViewModel;

.field public x:Landroidx/databinding/ViewDataBinding;

.field public y:Lcom/apple/android/music/common/views/Loader;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public A1(Z)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    const/16 p1, 0x8

    .line 6
    .line 7
    :goto_0
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->y:Lcom/apple/android/music/common/views/Loader;

    .line 8
    .line 9
    if-eqz p0, :cond_1

    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/view/View;->getVisibility()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eq v0, p1, :cond_1

    .line 16
    .line 17
    invoke-virtual {p0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 18
    .line 19
    .line 20
    :cond_1
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 5

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-interface {p0}, Landroidx/lifecycle/g0;->getViewModelStore()Landroidx/lifecycle/f0;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    invoke-interface {p0}, Landroidx/lifecycle/q;->getDefaultViewModelProviderFactory()Landroidx/lifecycle/e0$c;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-interface {p0}, Landroidx/lifecycle/q;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    const-string v2, "store"

    .line 17
    .line 18
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v2, "factory"

    .line 22
    .line 23
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string v3, "defaultCreationExtras"

    .line 27
    .line 28
    invoke-static {v1, v3, p1, v0, v1}, LB3/b;->b(Ls3/a;Ljava/lang/String;Landroidx/lifecycle/f0;Landroidx/lifecycle/e0$c;Ls3/a;)Lu3/d;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->w1()Ljava/lang/Class;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-static {v0}, Lni/a;->k(Ljava/lang/Class;)Lvi/d;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-interface {v0}, Lvi/d;->h()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    const-string v3, "Local and anonymous classes can not be ViewModels"

    .line 45
    .line 46
    if-eqz v1, :cond_1

    .line 47
    .line 48
    const-string v4, "androidx.lifecycle.ViewModelProvider.DefaultKey:"

    .line 49
    .line 50
    invoke-virtual {v4, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    invoke-virtual {p1, v1, v0}, Lu3/d;->a(Ljava/lang/String;Lvi/d;)Landroidx/lifecycle/b0;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    check-cast p1, Lcom/apple/android/music/library/LibraryBaseViewModel;

    .line 59
    .line 60
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->M:Lcom/apple/android/music/library/LibraryBaseViewModel;

    .line 61
    .line 62
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    const-string v0, "owner"

    .line 67
    .line 68
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {p1}, Le/i;->getViewModelStore()Landroidx/lifecycle/f0;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    invoke-virtual {p1}, Le/i;->getDefaultViewModelProviderFactory()Landroidx/lifecycle/e0$c;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    invoke-virtual {p1}, Le/i;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    invoke-static {v1, v2, v0, v1, p1}, LC3/k;->c(Landroidx/lifecycle/e0$c;Ljava/lang/String;Landroidx/lifecycle/f0;Landroidx/lifecycle/e0$c;Ls3/a;)Lu3/d;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    const-class v0, Lcom/apple/android/music/common/ActivityViewModel;

    .line 88
    .line 89
    invoke-static {v0}, Lni/a;->k(Ljava/lang/Class;)Lvi/d;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    invoke-interface {v0}, Lvi/d;->h()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    if-eqz v1, :cond_0

    .line 98
    .line 99
    invoke-virtual {v4, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    invoke-virtual {p1, v1, v0}, Lu3/d;->a(Ljava/lang/String;Lvi/d;)Landroidx/lifecycle/b0;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    check-cast p1, Lcom/apple/android/music/common/ActivityViewModel;

    .line 108
    .line 109
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->M:Lcom/apple/android/music/library/LibraryBaseViewModel;

    .line 110
    .line 111
    iget-object v1, p0, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->a:Lcom/apple/android/music/common/ActivityViewModel;

    .line 112
    .line 113
    iget-object p0, p0, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->b:Lcom/apple/android/music/common/BaseActivityFragmentViewModel;

    .line 114
    .line 115
    invoke-virtual {v0, p1, v1, p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->init(Lcom/apple/android/music/viewmodel/b;Lcom/apple/android/music/viewmodel/c;Lcom/apple/android/music/viewmodel/b;)V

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

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 3

    .line 1
    invoke-super {p0, p1, p2, p3}, LYb/f;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->x1()I

    .line 5
    .line 6
    .line 7
    move-result p3

    .line 8
    sget-object v0, Landroidx/databinding/g;->b:Lq8/W2;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-static {p1, p3, p2, v1, v0}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    iput-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->x:Landroidx/databinding/ViewDataBinding;

    .line 16
    .line 17
    iget-object p2, p2, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 18
    .line 19
    const p3, 0x7f0a0903

    .line 20
    .line 21
    .line 22
    invoke-virtual {p2, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 23
    .line 24
    .line 25
    move-result-object p3

    .line 26
    check-cast p3, Lcom/apple/android/music/common/views/Loader;

    .line 27
    .line 28
    iput-object p3, p0, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->y:Lcom/apple/android/music/common/views/Loader;

    .line 29
    .line 30
    const p3, 0x7f0a03fe

    .line 31
    .line 32
    .line 33
    invoke-virtual {p2, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 34
    .line 35
    .line 36
    move-result-object p3

    .line 37
    check-cast p3, Landroid/widget/FrameLayout;

    .line 38
    .line 39
    iput-object p3, p0, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->H:Landroid/widget/FrameLayout;

    .line 40
    .line 41
    check-cast p2, Landroid/view/ViewGroup;

    .line 42
    .line 43
    iput-object p2, p0, Lcom/apple/android/music/common/fragment/a;->rootView:Landroid/view/ViewGroup;

    .line 44
    .line 45
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->y:Lcom/apple/android/music/common/views/Loader;

    .line 46
    .line 47
    sget-object p3, Lq8/G0;->a:Ljava/text/DateFormat;

    .line 48
    .line 49
    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 50
    .line 51
    .line 52
    move-result-object p3

    .line 53
    invoke-static {p3}, Lcom/apple/android/music/utils/f1;->j(Landroid/content/Context;)Z

    .line 54
    .line 55
    .line 56
    move-result p3

    .line 57
    if-eqz p3, :cond_0

    .line 58
    .line 59
    invoke-static {}, Lcom/apple/android/music/utils/f1;->g()Landroid/util/DisplayMetrics;

    .line 60
    .line 61
    .line 62
    move-result-object p3

    .line 63
    iget p3, p3, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 64
    .line 65
    div-int/lit8 p3, p3, 0x2

    .line 66
    .line 67
    invoke-virtual {p2, p3}, Lcom/apple/android/music/common/views/Loader;->setLoaderSize(I)V

    .line 68
    .line 69
    .line 70
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->y1()V

    .line 71
    .line 72
    .line 73
    const p2, 0x7f0d03f8

    .line 74
    .line 75
    .line 76
    const/4 p3, 0x0

    .line 77
    invoke-virtual {p1, p2, p3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->L:Landroid/view/View;

    .line 82
    .line 83
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->H:Landroid/widget/FrameLayout;

    .line 84
    .line 85
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 86
    .line 87
    .line 88
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->H:Landroid/widget/FrameLayout;

    .line 89
    .line 90
    invoke-virtual {p1}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 91
    .line 92
    .line 93
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->H:Landroid/widget/FrameLayout;

    .line 94
    .line 95
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->L:Landroid/view/View;

    .line 96
    .line 97
    invoke-virtual {p1, p2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 98
    .line 99
    .line 100
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->L:Landroid/view/View;

    .line 101
    .line 102
    const/4 p2, 0x1

    .line 103
    invoke-virtual {p1, p2}, Landroid/view/View;->setClickable(Z)V

    .line 104
    .line 105
    .line 106
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->L:Landroid/view/View;

    .line 107
    .line 108
    const p2, 0x7f0a0373

    .line 109
    .line 110
    .line 111
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    check-cast p1, Lcom/apple/android/music/common/views/CustomTextView;

    .line 116
    .line 117
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->L:Landroid/view/View;

    .line 118
    .line 119
    const p3, 0x7f0a0371

    .line 120
    .line 121
    .line 122
    invoke-virtual {p2, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 123
    .line 124
    .line 125
    move-result-object p2

    .line 126
    check-cast p2, Lcom/apple/android/music/common/views/CustomTextView;

    .line 127
    .line 128
    iget-object p3, p0, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->L:Landroid/view/View;

    .line 129
    .line 130
    const v0, 0x7f0a0370

    .line 131
    .line 132
    .line 133
    invoke-virtual {p3, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 134
    .line 135
    .line 136
    move-result-object p3

    .line 137
    check-cast p3, Lcom/apple/android/music/common/views/CustomTextButton;

    .line 138
    .line 139
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->M:Lcom/apple/android/music/library/LibraryBaseViewModel;

    .line 140
    .line 141
    invoke-virtual {v0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getLibraryProgressLoaderVisibileLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 146
    .line 147
    .line 148
    move-result-object v1

    .line 149
    new-instance v2, Lcom/apple/android/music/library/fragments/LibraryBaseFragment$1;

    .line 150
    .line 151
    invoke-direct {v2, p0}, Lcom/apple/android/music/library/fragments/LibraryBaseFragment$1;-><init>(Lcom/apple/android/music/library/fragments/LibraryBaseFragment;)V

    .line 152
    .line 153
    .line 154
    invoke-virtual {v0, v1, v2}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 155
    .line 156
    .line 157
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->M:Lcom/apple/android/music/library/LibraryBaseViewModel;

    .line 158
    .line 159
    invoke-virtual {v0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getLibraryProgressLoaderisIndeterminateLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 160
    .line 161
    .line 162
    move-result-object v0

    .line 163
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 164
    .line 165
    .line 166
    move-result-object v1

    .line 167
    new-instance v2, Lcom/apple/android/music/library/fragments/LibraryBaseFragment$2;

    .line 168
    .line 169
    invoke-direct {v2, p0}, Lcom/apple/android/music/library/fragments/LibraryBaseFragment$2;-><init>(Lcom/apple/android/music/library/fragments/LibraryBaseFragment;)V

    .line 170
    .line 171
    .line 172
    invoke-virtual {v0, v1, v2}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 173
    .line 174
    .line 175
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->M:Lcom/apple/android/music/library/LibraryBaseViewModel;

    .line 176
    .line 177
    invoke-virtual {v0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getLibraryProgressLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 178
    .line 179
    .line 180
    move-result-object v0

    .line 181
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 182
    .line 183
    .line 184
    move-result-object v1

    .line 185
    new-instance v2, Lcom/apple/android/music/library/fragments/LibraryBaseFragment$3;

    .line 186
    .line 187
    invoke-direct {v2, p0}, Lcom/apple/android/music/library/fragments/LibraryBaseFragment$3;-><init>(Lcom/apple/android/music/library/fragments/LibraryBaseFragment;)V

    .line 188
    .line 189
    .line 190
    invoke-virtual {v0, v1, v2}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 191
    .line 192
    .line 193
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->M:Lcom/apple/android/music/library/LibraryBaseViewModel;

    .line 194
    .line 195
    invoke-virtual {v0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getLibraryProgressTextLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 196
    .line 197
    .line 198
    move-result-object v0

    .line 199
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 200
    .line 201
    .line 202
    move-result-object v1

    .line 203
    new-instance v2, Lcom/apple/android/music/library/fragments/LibraryBaseFragment$4;

    .line 204
    .line 205
    invoke-direct {v2, p0}, Lcom/apple/android/music/library/fragments/LibraryBaseFragment$4;-><init>(Lcom/apple/android/music/library/fragments/LibraryBaseFragment;)V

    .line 206
    .line 207
    .line 208
    invoke-virtual {v0, v1, v2}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 209
    .line 210
    .line 211
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->M:Lcom/apple/android/music/library/LibraryBaseViewModel;

    .line 212
    .line 213
    invoke-virtual {v0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getShowErrorLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 214
    .line 215
    .line 216
    move-result-object v0

    .line 217
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 218
    .line 219
    .line 220
    move-result-object v1

    .line 221
    new-instance v2, Lcom/apple/android/music/library/fragments/LibraryBaseFragment$5;

    .line 222
    .line 223
    invoke-direct {v2, p0}, Lcom/apple/android/music/library/fragments/LibraryBaseFragment$5;-><init>(Lcom/apple/android/music/library/fragments/LibraryBaseFragment;)V

    .line 224
    .line 225
    .line 226
    invoke-virtual {v0, v1, v2}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 227
    .line 228
    .line 229
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->M:Lcom/apple/android/music/library/LibraryBaseViewModel;

    .line 230
    .line 231
    invoke-virtual {v0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getErrorTitleTextLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 232
    .line 233
    .line 234
    move-result-object v0

    .line 235
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 236
    .line 237
    .line 238
    move-result-object v1

    .line 239
    new-instance v2, Lcom/apple/android/music/library/fragments/LibraryBaseFragment$6;

    .line 240
    .line 241
    invoke-direct {v2, p0, p1}, Lcom/apple/android/music/library/fragments/LibraryBaseFragment$6;-><init>(Lcom/apple/android/music/library/fragments/LibraryBaseFragment;Lcom/apple/android/music/common/views/CustomTextView;)V

    .line 242
    .line 243
    .line 244
    invoke-virtual {v0, v1, v2}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 245
    .line 246
    .line 247
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->M:Lcom/apple/android/music/library/LibraryBaseViewModel;

    .line 248
    .line 249
    invoke-virtual {p1}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getErrorDescriptionTextLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 250
    .line 251
    .line 252
    move-result-object p1

    .line 253
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 254
    .line 255
    .line 256
    move-result-object v0

    .line 257
    new-instance v1, Lcom/apple/android/music/library/fragments/LibraryBaseFragment$7;

    .line 258
    .line 259
    invoke-direct {v1, p0, p2}, Lcom/apple/android/music/library/fragments/LibraryBaseFragment$7;-><init>(Lcom/apple/android/music/library/fragments/LibraryBaseFragment;Lcom/apple/android/music/common/views/CustomTextView;)V

    .line 260
    .line 261
    .line 262
    invoke-virtual {p1, v0, v1}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 263
    .line 264
    .line 265
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->M:Lcom/apple/android/music/library/LibraryBaseViewModel;

    .line 266
    .line 267
    invoke-virtual {p1}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getButtonVisibleLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 268
    .line 269
    .line 270
    move-result-object p1

    .line 271
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 272
    .line 273
    .line 274
    move-result-object p2

    .line 275
    new-instance v0, Lcom/apple/android/music/library/fragments/LibraryBaseFragment$8;

    .line 276
    .line 277
    invoke-direct {v0, p0, p3}, Lcom/apple/android/music/library/fragments/LibraryBaseFragment$8;-><init>(Lcom/apple/android/music/library/fragments/LibraryBaseFragment;Lcom/apple/android/music/common/views/CustomTextButton;)V

    .line 278
    .line 279
    .line 280
    invoke-virtual {p1, p2, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 281
    .line 282
    .line 283
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->M:Lcom/apple/android/music/library/LibraryBaseViewModel;

    .line 284
    .line 285
    invoke-virtual {p1}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getButtonTextLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 286
    .line 287
    .line 288
    move-result-object p1

    .line 289
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 290
    .line 291
    .line 292
    move-result-object p2

    .line 293
    new-instance v0, Lcom/apple/android/music/library/fragments/LibraryBaseFragment$9;

    .line 294
    .line 295
    invoke-direct {v0, p0, p3}, Lcom/apple/android/music/library/fragments/LibraryBaseFragment$9;-><init>(Lcom/apple/android/music/library/fragments/LibraryBaseFragment;Lcom/apple/android/music/common/views/CustomTextButton;)V

    .line 296
    .line 297
    .line 298
    invoke-virtual {p1, p2, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 299
    .line 300
    .line 301
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->M:Lcom/apple/android/music/library/LibraryBaseViewModel;

    .line 302
    .line 303
    invoke-virtual {p1}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getMediaLibraryInitializeTypeLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 304
    .line 305
    .line 306
    move-result-object p1

    .line 307
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 308
    .line 309
    .line 310
    move-result-object p2

    .line 311
    new-instance v0, Lcom/apple/android/music/library/fragments/LibraryBaseFragment$10;

    .line 312
    .line 313
    invoke-direct {v0, p0, p3}, Lcom/apple/android/music/library/fragments/LibraryBaseFragment$10;-><init>(Lcom/apple/android/music/library/fragments/LibraryBaseFragment;Lcom/apple/android/music/common/views/CustomTextButton;)V

    .line 314
    .line 315
    .line 316
    invoke-virtual {p1, p2, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 317
    .line 318
    .line 319
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->M:Lcom/apple/android/music/library/LibraryBaseViewModel;

    .line 320
    .line 321
    invoke-virtual {p1}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getUpdateToolBarView()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 322
    .line 323
    .line 324
    move-result-object p1

    .line 325
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 326
    .line 327
    .line 328
    move-result-object p2

    .line 329
    new-instance p3, Lcom/apple/android/music/library/fragments/LibraryBaseFragment$11;

    .line 330
    .line 331
    invoke-direct {p3, p0}, Lcom/apple/android/music/library/fragments/LibraryBaseFragment$11;-><init>(Lcom/apple/android/music/library/fragments/LibraryBaseFragment;)V

    .line 332
    .line 333
    .line 334
    invoke-virtual {p1, p2, p3}, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 335
    .line 336
    .line 337
    iget-object p0, p0, Lcom/apple/android/music/common/fragment/a;->rootView:Landroid/view/ViewGroup;

    .line 338
    .line 339
    return-object p0
.end method

.method public final onDestroy()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->M:Lcom/apple/android/music/library/LibraryBaseViewModel;

    .line 3
    .line 4
    invoke-super {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->onDestroy()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onDestroyView()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->H:Landroid/widget/FrameLayout;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->L:Landroid/view/View;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->H:Landroid/widget/FrameLayout;

    .line 16
    .line 17
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->L:Landroid/view/View;

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    const/4 v0, 0x0

    .line 23
    iput-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->H:Landroid/widget/FrameLayout;

    .line 24
    .line 25
    iput-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->y:Lcom/apple/android/music/common/views/Loader;

    .line 26
    .line 27
    iput-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->L:Landroid/view/View;

    .line 28
    .line 29
    iput-object v0, p0, Lcom/apple/android/music/common/fragment/a;->rootView:Landroid/view/ViewGroup;

    .line 30
    .line 31
    iput-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->x:Landroidx/databinding/ViewDataBinding;

    .line 32
    .line 33
    invoke-super {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->onDestroyView()V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public onEventMainThread(Lcom/apple/android/music/events/ConnectedToNetworkEvent;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->M:Lcom/apple/android/music/library/LibraryBaseViewModel;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/library/LibraryBaseViewModel;->onEventMainThread(Lcom/apple/android/music/events/ConnectedToNetworkEvent;)V

    return-void
.end method

.method public onEventMainThread(Lcom/apple/android/music/library/fragments/LibraryFragment$ReinitializeLibraryUpdateEvent;)V
    .locals 0

    .line 2
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->M:Lcom/apple/android/music/library/LibraryBaseViewModel;

    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->recoverLibraryFromStateError()V

    return-void
.end method

.method public onStart()V
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/fragment/a;->onStart()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-virtual {v0, v1, p0, v1}, Llh/b;->j(ILjava/lang/Object;Z)V

    .line 10
    .line 11
    .line 12
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->M:Lcom/apple/android/music/library/LibraryBaseViewModel;

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->onStart()V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public onStop()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->onStop()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0, p0}, Llh/b;->l(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->M:Lcom/apple/android/music/library/LibraryBaseViewModel;

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->onStop()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public w1()Ljava/lang/Class;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "+",
            "Lcom/apple/android/music/library/LibraryBaseViewModel;",
            ">;"
        }
    .end annotation

    .line 1
    const-class p0, Lcom/apple/android/music/library/LibraryBaseViewModelIMPL;

    .line 2
    .line 3
    return-object p0
.end method

.method public x1()I
    .locals 0

    .line 1
    const p0, 0x7f0d03f9

    .line 2
    .line 3
    .line 4
    return p0
.end method

.method public y1()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->M:Lcom/apple/android/music/library/LibraryBaseViewModel;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->hideProgressBars()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final z1()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_4

    .line 6
    .line 7
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 8
    .line 9
    iget-object v1, v0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 10
    .line 11
    sget-object v2, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->IDLE:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 12
    .line 13
    if-ne v1, v2, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    sget-object v2, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->ERROR:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 17
    .line 18
    if-ne v1, v2, :cond_3

    .line 19
    .line 20
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/library/a;->E()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-nez v1, :cond_3

    .line 25
    .line 26
    iget-object v0, v0, Lcom/apple/android/medialibrary/library/a;->k:Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 27
    .line 28
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    sget-object v2, Lcom/apple/android/medialibrary/results/SVMediaError$a;->CloudServiceSagaAddComputerError:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 33
    .line 34
    if-ne v1, v2, :cond_1

    .line 35
    .line 36
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->M:Lcom/apple/android/music/library/LibraryBaseViewModel;

    .line 37
    .line 38
    invoke-virtual {p0, v2}, Lcom/apple/android/music/library/LibraryBaseViewModel;->showErrorView(Lcom/apple/android/medialibrary/results/SVMediaError$a;)V

    .line 39
    .line 40
    .line 41
    return-void

    .line 42
    :cond_1
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    sget-object v1, Lcom/apple/android/medialibrary/results/SVMediaError$a;->DeviceOutOfMemory:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 47
    .line 48
    if-ne v0, v1, :cond_2

    .line 49
    .line 50
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->M:Lcom/apple/android/music/library/LibraryBaseViewModel;

    .line 51
    .line 52
    invoke-virtual {p0, v1}, Lcom/apple/android/music/library/LibraryBaseViewModel;->showErrorView(Lcom/apple/android/medialibrary/results/SVMediaError$a;)V

    .line 53
    .line 54
    .line 55
    return-void

    .line 56
    :cond_2
    const/4 v0, 0x0

    .line 57
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->M:Lcom/apple/android/music/library/LibraryBaseViewModel;

    .line 58
    .line 59
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->showErrorView(Z)V

    .line 60
    .line 61
    .line 62
    return-void

    .line 63
    :cond_3
    iget-object p0, v0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 64
    .line 65
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    return-void

    .line 69
    :cond_4
    :goto_0
    sget-object v0, Lcom/apple/android/medialibrary/results/SVMediaError$a;->CloudServiceSessionNotInitialized:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 70
    .line 71
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->M:Lcom/apple/android/music/library/LibraryBaseViewModel;

    .line 72
    .line 73
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->showErrorView(Lcom/apple/android/medialibrary/results/SVMediaError$a;)V

    .line 74
    .line 75
    .line 76
    return-void
.end method
