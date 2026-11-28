.class public Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;
.super Lcom/google/android/material/bottomsheet/c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment$a;
    }
.end annotation


# static fields
.field public static final synthetic y:I


# instance fields
.field public a:Lcom/apple/android/music/common/actionsheet/e;

.field public b:LZ6/b;

.field public c:Lcom/apple/android/music/common/r;

.field public d:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

.field public e:Lq8/g;

.field public f:Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;

.field public g:LJh/b;

.field public h:I

.field public j:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final k:Landroidx/lifecycle/K;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/K<",
            "-",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field

.field public final l:Landroidx/lifecycle/K;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/K<",
            "-",
            "Lkotlin/Pair<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;>;"
        }
    .end annotation
.end field

.field public final x:Landroidx/lifecycle/K;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/K<",
            "-",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/google/android/material/bottomsheet/c;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    iput v0, p0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->h:I

    .line 6
    .line 7
    new-instance v0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment$1;

    .line 8
    .line 9
    invoke-direct {v0, p0}, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment$1;-><init>(Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;)V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->k:Landroidx/lifecycle/K;

    .line 13
    .line 14
    new-instance v0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment$2;

    .line 15
    .line 16
    invoke-direct {v0, p0}, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment$2;-><init>(Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;)V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->l:Landroidx/lifecycle/K;

    .line 20
    .line 21
    new-instance v0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment$3;

    .line 22
    .line 23
    invoke-direct {v0, p0}, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment$3;-><init>(Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;)V

    .line 24
    .line 25
    .line 26
    iput-object v0, p0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->x:Landroidx/lifecycle/K;

    .line 27
    .line 28
    return-void
.end method

.method public static d1(Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment$a;)Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Landroid/os/Bundle;

    .line 7
    .line 8
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 9
    .line 10
    .line 11
    const-string v2, "item"

    .line 12
    .line 13
    iget-object v3, p0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment$a;->a:Lcom/apple/android/music/model/CollectionItemView;

    .line 14
    .line 15
    invoke-virtual {v1, v2, v3}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 16
    .line 17
    .line 18
    const-string v2, "containerItem"

    .line 19
    .line 20
    iget-object v3, p0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment$a;->e:Lcom/apple/android/music/model/CollectionItemView;

    .line 21
    .line 22
    invoke-virtual {v1, v2, v3}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 23
    .line 24
    .line 25
    const-string v2, "actionSheetCmd"

    .line 26
    .line 27
    iget-object v3, p0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment$a;->f:Lcom/apple/android/music/common/actionsheet/J;

    .line 28
    .line 29
    invoke-virtual {v1, v2, v3}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 30
    .line 31
    .line 32
    const-string v2, "datasource"

    .line 33
    .line 34
    const/4 v3, 0x0

    .line 35
    invoke-virtual {v1, v2, v3}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 36
    .line 37
    .line 38
    const-string v2, "showPlayButton"

    .line 39
    .line 40
    iget-boolean v3, p0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment$a;->b:Z

    .line 41
    .line 42
    invoke-virtual {v1, v2, v3}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 43
    .line 44
    .line 45
    const-string v2, "reLookupArtwork"

    .line 46
    .line 47
    iget-boolean v3, p0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment$a;->h:Z

    .line 48
    .line 49
    invoke-virtual {v1, v2, v3}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 50
    .line 51
    .line 52
    const-string v2, "show_library_mode"

    .line 53
    .line 54
    iget-boolean v3, p0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment$a;->g:Z

    .line 55
    .line 56
    invoke-virtual {v1, v2, v3}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 57
    .line 58
    .line 59
    const-string v2, "playbackIndex"

    .line 60
    .line 61
    const/4 v3, -0x1

    .line 62
    invoke-virtual {v1, v2, v3}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 63
    .line 64
    .line 65
    const-string v2, "userprofile"

    .line 66
    .line 67
    iget-boolean v3, p0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment$a;->d:Z

    .line 68
    .line 69
    invoke-virtual {v1, v2, v3}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 70
    .line 71
    .line 72
    const-string v2, "playMoreLikeThis"

    .line 73
    .line 74
    const/4 v3, 0x0

    .line 75
    invoke-virtual {v1, v2, v3}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 76
    .line 77
    .line 78
    const-string v2, "userprofile_item_hide"

    .line 79
    .line 80
    invoke-virtual {v1, v2, v3}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 81
    .line 82
    .line 83
    const-string v2, "show_edit_playlist"

    .line 84
    .line 85
    iget-boolean v3, p0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment$a;->i:Z

    .line 86
    .line 87
    invoke-virtual {v1, v2, v3}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 88
    .line 89
    .line 90
    const-string v2, "intent_key_filter_by_entity"

    .line 91
    .line 92
    iget-object v3, p0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment$a;->c:LF9/a;

    .line 93
    .line 94
    invoke-virtual {v1, v2, v3}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 95
    .line 96
    .line 97
    const-string v2, "is_song_credits"

    .line 98
    .line 99
    iget-boolean p0, p0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment$a;->j:Z

    .line 100
    .line 101
    invoke-virtual {v1, v2, p0}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {v0, v1}, Landroidx/fragment/app/o;->setArguments(Landroid/os/Bundle;)V

    .line 105
    .line 106
    .line 107
    return-object v0
.end method


# virtual methods
.method public dismiss()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->g:LJh/b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {v0}, LEh/b;->a(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-super {p0}, Lcom/google/android/material/bottomsheet/c;->dismiss()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public getTheme()I
    .locals 0

    .line 1
    const p0, 0x7f150171

    .line 2
    .line 3
    .line 4
    return p0
.end method

.method public onCreateDialog(Landroid/os/Bundle;)Landroid/app/Dialog;
    .locals 2

    .line 1
    new-instance p1, Lcom/apple/android/music/common/actionsheet/v;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->getTheme()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    invoke-direct {p1, v0, v1}, Lcom/apple/android/music/common/actionsheet/v;-><init>(Landroid/content/Context;I)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    const v1, 0x7f060032

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0, v1}, Landroid/content/res/Resources;->getColor(I)I

    .line 28
    .line 29
    .line 30
    move-result p0

    .line 31
    invoke-virtual {v0, p0}, Landroid/view/Window;->setNavigationBarColor(I)V

    .line 32
    .line 33
    .line 34
    :cond_0
    return-object p1
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 20

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v2, "showPlayButton"

    .line 8
    .line 9
    const/4 v9, 0x1

    .line 10
    invoke-virtual {v0, v2, v9}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    invoke-interface {v1}, Landroidx/lifecycle/g0;->getViewModelStore()Landroidx/lifecycle/f0;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-interface {v1}, Landroidx/lifecycle/q;->getDefaultViewModelProviderFactory()Landroidx/lifecycle/e0$c;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    invoke-interface {v1}, Landroidx/lifecycle/q;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 23
    .line 24
    .line 25
    move-result-object v4

    .line 26
    const-string v5, "store"

    .line 27
    .line 28
    invoke-static {v2, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const-string v5, "factory"

    .line 32
    .line 33
    invoke-static {v3, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    const-string v5, "defaultCreationExtras"

    .line 37
    .line 38
    invoke-static {v4, v5, v2, v3, v4}, LB3/b;->b(Ls3/a;Ljava/lang/String;Landroidx/lifecycle/f0;Landroidx/lifecycle/e0$c;Ls3/a;)Lu3/d;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    const-class v3, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;

    .line 43
    .line 44
    invoke-static {v3}, Lni/a;->k(Ljava/lang/Class;)Lvi/d;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    invoke-interface {v3}, Lvi/d;->h()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v4

    .line 52
    if-eqz v4, :cond_13

    .line 53
    .line 54
    const-string v5, "androidx.lifecycle.ViewModelProvider.DefaultKey:"

    .line 55
    .line 56
    invoke-virtual {v5, v4}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v4

    .line 60
    invoke-virtual {v2, v4, v3}, Lu3/d;->a(Ljava/lang/String;Lvi/d;)Landroidx/lifecycle/b0;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    check-cast v2, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;

    .line 65
    .line 66
    iput-object v2, v1, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->f:Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;

    .line 67
    .line 68
    new-instance v10, Lcom/apple/android/music/common/actionsheet/a;

    .line 69
    .line 70
    invoke-direct {v10, v0}, Lcom/apple/android/music/common/actionsheet/a;-><init>(Z)V

    .line 71
    .line 72
    .line 73
    const v0, 0x7f0d0020

    .line 74
    .line 75
    .line 76
    const/4 v11, 0x0

    .line 77
    move-object/from16 v2, p1

    .line 78
    .line 79
    move-object/from16 v3, p2

    .line 80
    .line 81
    invoke-static {v2, v0, v3, v11, v10}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    check-cast v0, Lq8/g;

    .line 86
    .line 87
    iput-object v0, v1, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->e:Lq8/g;

    .line 88
    .line 89
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    const-string v2, "item"

    .line 94
    .line 95
    invoke-virtual {v0, v2}, Landroid/os/Bundle;->getSerializable(Ljava/lang/String;)Ljava/io/Serializable;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    move-object v13, v0

    .line 100
    check-cast v13, Lcom/apple/android/music/model/CollectionItemView;

    .line 101
    .line 102
    instance-of v0, v13, Lcom/apple/android/music/model/AlbumCollectionItem;

    .line 103
    .line 104
    if-eqz v0, :cond_0

    .line 105
    .line 106
    move-object v0, v13

    .line 107
    check-cast v0, Lcom/apple/android/music/model/AlbumCollectionItem;

    .line 108
    .line 109
    invoke-virtual {v0}, Lcom/apple/android/music/model/AlbumCollectionItem;->getNonRepresentativeAlbumTitle()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v2

    .line 113
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 114
    .line 115
    .line 116
    move-result v2

    .line 117
    if-nez v2, :cond_0

    .line 118
    .line 119
    invoke-virtual {v0}, Lcom/apple/android/music/model/AlbumCollectionItem;->getNonRepresentativeAlbumTitle()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    invoke-interface {v13, v0}, Lcom/apple/android/music/model/CollectionItemView;->setTitle(Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    :cond_0
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    const-string v2, "containerItem"

    .line 131
    .line 132
    invoke-virtual {v0, v2}, Landroid/os/Bundle;->getSerializable(Ljava/lang/String;)Ljava/io/Serializable;

    .line 133
    .line 134
    .line 135
    move-result-object v0

    .line 136
    move-object v14, v0

    .line 137
    check-cast v14, Lcom/apple/android/music/model/CollectionItemView;

    .line 138
    .line 139
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    const-string v2, "actionSheetCmd"

    .line 144
    .line 145
    invoke-virtual {v0, v2}, Landroid/os/Bundle;->getSerializable(Ljava/lang/String;)Ljava/io/Serializable;

    .line 146
    .line 147
    .line 148
    move-result-object v0

    .line 149
    move-object/from16 v18, v0

    .line 150
    .line 151
    check-cast v18, Lcom/apple/android/music/common/actionsheet/J;

    .line 152
    .line 153
    invoke-static/range {v18 .. v18}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 157
    .line 158
    .line 159
    move-result-object v0

    .line 160
    const-string v2, "playMoreLikeThis"

    .line 161
    .line 162
    invoke-virtual {v0, v2}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 163
    .line 164
    .line 165
    move-result v0

    .line 166
    const/16 v3, 0x8

    .line 167
    .line 168
    if-eqz v0, :cond_2

    .line 169
    .line 170
    iget-object v0, v1, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->e:Lq8/g;

    .line 171
    .line 172
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 173
    .line 174
    .line 175
    move-result-object v4

    .line 176
    iget-object v5, v1, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->f:Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;

    .line 177
    .line 178
    invoke-virtual {v5}, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;->getDataSource()Lcom/apple/android/music/common/actionsheet/t;

    .line 179
    .line 180
    .line 181
    move-result-object v5

    .line 182
    if-nez v5, :cond_1

    .line 183
    .line 184
    iget-object v5, v1, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->f:Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;

    .line 185
    .line 186
    new-instance v6, LM7/b;

    .line 187
    .line 188
    sget-object v7, Lcom/apple/android/music/common/actionsheet/u;->b:Ljava/util/List;

    .line 189
    .line 190
    invoke-direct {v6, v4, v13, v7}, LM7/b;-><init>(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/util/List;)V

    .line 191
    .line 192
    .line 193
    invoke-virtual {v5, v6}, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;->setDataSource(Lcom/apple/android/music/common/actionsheet/t;)V

    .line 194
    .line 195
    .line 196
    :cond_1
    new-instance v5, Ljava/util/ArrayList;

    .line 197
    .line 198
    iget-object v6, v1, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->f:Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;

    .line 199
    .line 200
    invoke-virtual {v6}, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;->getDataSource()Lcom/apple/android/music/common/actionsheet/t;

    .line 201
    .line 202
    .line 203
    move-result-object v6

    .line 204
    iget-object v6, v6, Lcom/apple/android/music/common/actionsheet/t;->c:Ljava/util/List;

    .line 205
    .line 206
    invoke-interface {v6}, Ljava/util/List;->size()I

    .line 207
    .line 208
    .line 209
    move-result v6

    .line 210
    invoke-direct {v5, v6}, Ljava/util/ArrayList;-><init>(I)V

    .line 211
    .line 212
    .line 213
    iget-object v6, v1, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->f:Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;

    .line 214
    .line 215
    invoke-virtual {v6}, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;->getDataSource()Lcom/apple/android/music/common/actionsheet/t;

    .line 216
    .line 217
    .line 218
    move-result-object v6

    .line 219
    iget-object v6, v6, Lcom/apple/android/music/common/actionsheet/t;->c:Ljava/util/List;

    .line 220
    .line 221
    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 222
    .line 223
    .line 224
    new-instance v6, LM7/a;

    .line 225
    .line 226
    invoke-direct {v6, v1, v5, v13, v14}, LM7/a;-><init>(Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;Ljava/util/ArrayList;Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 227
    .line 228
    .line 229
    iget-object v5, v1, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->c:Lcom/apple/android/music/common/r;

    .line 230
    .line 231
    invoke-virtual {v6, v5}, Lcom/apple/android/music/common/r;->l(Lcom/apple/android/music/common/R0$a;)V

    .line 232
    .line 233
    .line 234
    new-instance v5, LZ6/b;

    .line 235
    .line 236
    iget-object v7, v1, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->f:Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;

    .line 237
    .line 238
    invoke-virtual {v7}, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;->getDataSource()Lcom/apple/android/music/common/actionsheet/t;

    .line 239
    .line 240
    .line 241
    move-result-object v7

    .line 242
    new-instance v8, LM7/c;

    .line 243
    .line 244
    invoke-direct {v8}, Lcom/apple/android/music/common/x;-><init>()V

    .line 245
    .line 246
    .line 247
    invoke-direct {v5, v4, v7, v8}, LZ6/b;-><init>(Landroid/content/Context;Lcom/apple/android/music/common/actionsheet/t;Lcom/apple/android/music/common/x;)V

    .line 248
    .line 249
    .line 250
    iput-object v5, v1, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->b:LZ6/b;

    .line 251
    .line 252
    iput-object v10, v5, LZ6/d;->l:Lq8/w0;

    .line 253
    .line 254
    invoke-virtual {v0, v6}, Lq8/g;->o0(Lcom/apple/android/music/common/R0;)V

    .line 255
    .line 256
    .line 257
    iget-object v4, v1, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->b:LZ6/b;

    .line 258
    .line 259
    invoke-virtual {v4, v6}, LZ6/d;->z(Lcom/apple/android/music/common/R0;)V

    .line 260
    .line 261
    .line 262
    iget-object v4, v0, Lq8/g;->d0:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 263
    .line 264
    iput-object v4, v1, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->d:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 265
    .line 266
    new-instance v5, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 267
    .line 268
    invoke-direct {v5, v9}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(I)V

    .line 269
    .line 270
    .line 271
    invoke-virtual {v4, v5}, Lcom/airbnb/epoxy/EpoxyRecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$n;)V

    .line 272
    .line 273
    .line 274
    iget-object v4, v1, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->d:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 275
    .line 276
    iget-object v5, v1, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->b:LZ6/b;

    .line 277
    .line 278
    invoke-virtual {v4, v5}, Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$f;)V

    .line 279
    .line 280
    .line 281
    iget-object v0, v0, Lq8/g;->X:Landroid/widget/LinearLayout;

    .line 282
    .line 283
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 284
    .line 285
    .line 286
    goto/16 :goto_8

    .line 287
    .line 288
    :cond_2
    iget-object v0, v1, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->e:Lq8/g;

    .line 289
    .line 290
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 291
    .line 292
    .line 293
    move-result-object v12

    .line 294
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 295
    .line 296
    .line 297
    move-result-object v4

    .line 298
    const-string v5, "userprofile"

    .line 299
    .line 300
    invoke-virtual {v4, v5}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 301
    .line 302
    .line 303
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 304
    .line 305
    .line 306
    move-result-object v4

    .line 307
    const-string v5, "userprofile_item_hide"

    .line 308
    .line 309
    invoke-virtual {v4, v5}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 310
    .line 311
    .line 312
    move-result v15

    .line 313
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 314
    .line 315
    .line 316
    move-result-object v4

    .line 317
    const-string v5, "datasource"

    .line 318
    .line 319
    invoke-virtual {v4, v5}, Landroid/os/Bundle;->getSerializable(Ljava/lang/String;)Ljava/io/Serializable;

    .line 320
    .line 321
    .line 322
    move-result-object v4

    .line 323
    move-object v5, v4

    .line 324
    check-cast v5, LZ6/f;

    .line 325
    .line 326
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 327
    .line 328
    .line 329
    move-result-object v4

    .line 330
    const-string v6, "intent_key_filter_by_entity"

    .line 331
    .line 332
    invoke-virtual {v4, v6}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 333
    .line 334
    .line 335
    move-result-object v4

    .line 336
    check-cast v4, LF9/a;

    .line 337
    .line 338
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 339
    .line 340
    .line 341
    move-result-object v6

    .line 342
    const-string v7, "playbackIndex"

    .line 343
    .line 344
    const/4 v8, -0x1

    .line 345
    invoke-virtual {v6, v7, v8}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 346
    .line 347
    .line 348
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 349
    .line 350
    .line 351
    move-result-object v6

    .line 352
    const-string v7, "show_library_mode"

    .line 353
    .line 354
    invoke-virtual {v6, v7, v11}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 355
    .line 356
    .line 357
    move-result v7

    .line 358
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 359
    .line 360
    .line 361
    move-result-object v6

    .line 362
    const-string v2, "show_edit_playlist"

    .line 363
    .line 364
    invoke-virtual {v6, v2, v11}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 365
    .line 366
    .line 367
    move-result v16

    .line 368
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 369
    .line 370
    .line 371
    move-result-object v2

    .line 372
    const-string v6, "is_song_credits"

    .line 373
    .line 374
    invoke-virtual {v2, v6, v11}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 375
    .line 376
    .line 377
    move-result v19

    .line 378
    if-nez v4, :cond_3

    .line 379
    .line 380
    sget-object v4, LF9/a;->h:LF9/a;

    .line 381
    .line 382
    :cond_3
    move-object v6, v4

    .line 383
    iget-object v2, v1, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->f:Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;

    .line 384
    .line 385
    if-eqz v2, :cond_4

    .line 386
    .line 387
    invoke-virtual {v2}, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;->getDataSource()Lcom/apple/android/music/common/actionsheet/t;

    .line 388
    .line 389
    .line 390
    move-result-object v2

    .line 391
    if-nez v2, :cond_4

    .line 392
    .line 393
    iget-object v2, v1, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->c:Lcom/apple/android/music/common/r;

    .line 394
    .line 395
    if-eqz v2, :cond_4

    .line 396
    .line 397
    move-object/from16 v17, v2

    .line 398
    .line 399
    :try_start_0
    invoke-static/range {v12 .. v19}, Lcom/apple/android/music/common/actionsheet/u;->h(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/CollectionItemView;ZZLcom/apple/android/music/common/R0$a;Lcom/apple/android/music/common/actionsheet/J;Z)Lcom/apple/android/music/common/actionsheet/t;

    .line 400
    .line 401
    .line 402
    move-result-object v2
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 403
    goto :goto_0

    .line 404
    :catch_0
    const/4 v2, 0x0

    .line 405
    :goto_0
    iget-object v4, v1, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->f:Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;

    .line 406
    .line 407
    invoke-virtual {v4, v2}, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;->setDataSource(Lcom/apple/android/music/common/actionsheet/t;)V

    .line 408
    .line 409
    .line 410
    if-eqz v2, :cond_4

    .line 411
    .line 412
    sget-object v4, Lcom/apple/android/music/common/actionsheet/A;->SLEEP_TIMER:Lcom/apple/android/music/common/actionsheet/A;

    .line 413
    .line 414
    iget-object v2, v2, Lcom/apple/android/music/common/actionsheet/t;->c:Ljava/util/List;

    .line 415
    .line 416
    invoke-interface {v2, v4}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 417
    .line 418
    .line 419
    move-result v15

    .line 420
    if-eqz v15, :cond_4

    .line 421
    .line 422
    invoke-interface {v2, v4}, Ljava/util/List;->indexOf(Ljava/lang/Object;)I

    .line 423
    .line 424
    .line 425
    move-result v2

    .line 426
    add-int/2addr v2, v9

    .line 427
    iput v2, v1, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->h:I

    .line 428
    .line 429
    sget-object v2, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 430
    .line 431
    invoke-static {v2}, Lcom/apple/android/music/playback/SleepTimer;->getInstance(Landroid/app/Application;)Lcom/apple/android/music/playback/SleepTimer;

    .line 432
    .line 433
    .line 434
    move-result-object v2

    .line 435
    invoke-virtual {v2}, Lcom/apple/android/music/playback/SleepTimer;->isSleepTimerSet()Z

    .line 436
    .line 437
    .line 438
    move-result v2

    .line 439
    if-eqz v2, :cond_4

    .line 440
    .line 441
    sget-object v2, Lcom/apple/android/music/playback/SleepTimer;->Companion:Lcom/apple/android/music/playback/SleepTimer$Companion;

    .line 442
    .line 443
    invoke-virtual {v2}, Lcom/apple/android/music/playback/SleepTimer$Companion;->getOnTickLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 444
    .line 445
    .line 446
    move-result-object v4

    .line 447
    iget-object v15, v1, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->k:Landroidx/lifecycle/K;

    .line 448
    .line 449
    invoke-virtual {v4, v1, v15}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 450
    .line 451
    .line 452
    invoke-virtual {v2}, Lcom/apple/android/music/playback/SleepTimer$Companion;->getOnPlayerQueueLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 453
    .line 454
    .line 455
    move-result-object v4

    .line 456
    iget-object v15, v1, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->l:Landroidx/lifecycle/K;

    .line 457
    .line 458
    invoke-virtual {v4, v1, v15}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 459
    .line 460
    .line 461
    invoke-virtual {v2}, Lcom/apple/android/music/playback/SleepTimer$Companion;->getOnFinishLiveData()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 462
    .line 463
    .line 464
    move-result-object v2

    .line 465
    iget-object v4, v1, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->x:Landroidx/lifecycle/K;

    .line 466
    .line 467
    invoke-virtual {v2, v1, v4}, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 468
    .line 469
    .line 470
    :cond_4
    iget-object v2, v1, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->f:Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;

    .line 471
    .line 472
    if-eqz v2, :cond_12

    .line 473
    .line 474
    invoke-virtual {v2}, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;->getDataSource()Lcom/apple/android/music/common/actionsheet/t;

    .line 475
    .line 476
    .line 477
    move-result-object v2

    .line 478
    if-eqz v2, :cond_12

    .line 479
    .line 480
    iget-object v2, v1, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->f:Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;

    .line 481
    .line 482
    invoke-virtual {v2}, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;->getDataSource()Lcom/apple/android/music/common/actionsheet/t;

    .line 483
    .line 484
    .line 485
    move-result-object v2

    .line 486
    iget-object v2, v2, Lcom/apple/android/music/common/actionsheet/t;->d:Ljava/util/List;

    .line 487
    .line 488
    if-eqz v2, :cond_5

    .line 489
    .line 490
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 491
    .line 492
    .line 493
    move-result v4

    .line 494
    move v15, v4

    .line 495
    goto :goto_1

    .line 496
    :cond_5
    move v15, v11

    .line 497
    :goto_1
    new-instance v4, Ljava/util/ArrayList;

    .line 498
    .line 499
    iget-object v3, v1, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->f:Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;

    .line 500
    .line 501
    invoke-virtual {v3}, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;->getDataSource()Lcom/apple/android/music/common/actionsheet/t;

    .line 502
    .line 503
    .line 504
    move-result-object v3

    .line 505
    iget-object v3, v3, Lcom/apple/android/music/common/actionsheet/t;->c:Ljava/util/List;

    .line 506
    .line 507
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 508
    .line 509
    .line 510
    move-result v3

    .line 511
    add-int/2addr v3, v15

    .line 512
    invoke-direct {v4, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 513
    .line 514
    .line 515
    iget-object v3, v1, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->f:Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;

    .line 516
    .line 517
    invoke-virtual {v3}, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;->getDataSource()Lcom/apple/android/music/common/actionsheet/t;

    .line 518
    .line 519
    .line 520
    move-result-object v3

    .line 521
    iget-object v3, v3, Lcom/apple/android/music/common/actionsheet/t;->c:Ljava/util/List;

    .line 522
    .line 523
    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 524
    .line 525
    .line 526
    if-eqz v2, :cond_6

    .line 527
    .line 528
    invoke-virtual {v4, v2}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 529
    .line 530
    .line 531
    :cond_6
    move-object v2, v0

    .line 532
    new-instance v0, Lcom/apple/android/music/common/actionsheet/e;

    .line 533
    .line 534
    move-object v3, v13

    .line 535
    move-object v13, v2

    .line 536
    move-object v2, v4

    .line 537
    move-object v4, v14

    .line 538
    move v14, v8

    .line 539
    move-object/from16 v8, v18

    .line 540
    .line 541
    invoke-direct/range {v0 .. v8}, Lcom/apple/android/music/common/actionsheet/e;-><init>(Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;Ljava/util/ArrayList;Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/CollectionItemView;LZ6/f;LF9/a;ZLcom/apple/android/music/common/actionsheet/J;)V

    .line 542
    .line 543
    .line 544
    iput-object v0, v1, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->a:Lcom/apple/android/music/common/actionsheet/e;

    .line 545
    .line 546
    iget-object v4, v1, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->c:Lcom/apple/android/music/common/r;

    .line 547
    .line 548
    invoke-virtual {v0, v4}, Lcom/apple/android/music/common/r;->l(Lcom/apple/android/music/common/R0$a;)V

    .line 549
    .line 550
    .line 551
    new-instance v0, LZ6/b;

    .line 552
    .line 553
    iget-object v4, v1, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->f:Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;

    .line 554
    .line 555
    invoke-virtual {v4}, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;->getDataSource()Lcom/apple/android/music/common/actionsheet/t;

    .line 556
    .line 557
    .line 558
    move-result-object v4

    .line 559
    new-instance v5, Lcom/apple/android/music/common/actionsheet/E;

    .line 560
    .line 561
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 562
    .line 563
    .line 564
    move-result v6

    .line 565
    invoke-direct {v5, v6}, Lcom/apple/android/music/common/actionsheet/E;-><init>(I)V

    .line 566
    .line 567
    .line 568
    invoke-direct {v0, v12, v4, v5}, LZ6/b;-><init>(Landroid/content/Context;Lcom/apple/android/music/common/actionsheet/t;Lcom/apple/android/music/common/x;)V

    .line 569
    .line 570
    .line 571
    iput-object v0, v1, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->b:LZ6/b;

    .line 572
    .line 573
    iput-object v10, v0, LZ6/d;->l:Lq8/w0;

    .line 574
    .line 575
    iget-object v0, v1, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->a:Lcom/apple/android/music/common/actionsheet/e;

    .line 576
    .line 577
    invoke-virtual {v13, v0}, Lq8/g;->o0(Lcom/apple/android/music/common/R0;)V

    .line 578
    .line 579
    .line 580
    iget-object v0, v1, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->b:LZ6/b;

    .line 581
    .line 582
    iget-object v4, v1, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->a:Lcom/apple/android/music/common/actionsheet/e;

    .line 583
    .line 584
    invoke-virtual {v0, v4}, LZ6/d;->z(Lcom/apple/android/music/common/R0;)V

    .line 585
    .line 586
    .line 587
    iget-object v0, v13, Lq8/g;->d0:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 588
    .line 589
    iput-object v0, v1, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->d:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 590
    .line 591
    new-instance v4, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 592
    .line 593
    invoke-direct {v4, v9}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(I)V

    .line 594
    .line 595
    .line 596
    invoke-virtual {v0, v4}, Lcom/airbnb/epoxy/EpoxyRecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$n;)V

    .line 597
    .line 598
    .line 599
    iget-object v0, v1, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->d:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 600
    .line 601
    iget-object v4, v1, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->b:LZ6/b;

    .line 602
    .line 603
    invoke-virtual {v0, v4}, Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$f;)V

    .line 604
    .line 605
    .line 606
    iget-object v0, v1, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->d:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 607
    .line 608
    new-instance v4, Lcom/apple/android/music/common/actionsheet/B;

    .line 609
    .line 610
    invoke-direct {v4, v12}, Lcom/apple/android/music/common/actionsheet/B;-><init>(Landroid/content/Context;)V

    .line 611
    .line 612
    .line 613
    invoke-virtual {v0, v4}, Landroidx/recyclerview/widget/RecyclerView;->g(Landroidx/recyclerview/widget/RecyclerView$m;)V

    .line 614
    .line 615
    .line 616
    if-nez v15, :cond_7

    .line 617
    .line 618
    const/16 v0, 0x8

    .line 619
    .line 620
    goto :goto_2

    .line 621
    :cond_7
    move v0, v11

    .line 622
    :goto_2
    iget-object v4, v13, Lq8/g;->X:Landroid/widget/LinearLayout;

    .line 623
    .line 624
    invoke-virtual {v4, v0}, Landroid/view/View;->setVisibility(I)V

    .line 625
    .line 626
    .line 627
    new-instance v0, LL8/c;

    .line 628
    .line 629
    invoke-virtual {v12}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 630
    .line 631
    .line 632
    move-result-object v4

    .line 633
    invoke-direct {v0, v4}, LL8/c;-><init>(Landroid/content/res/Resources;)V

    .line 634
    .line 635
    .line 636
    iget-object v4, v13, Lq8/g;->b0:Landroid/widget/ImageView;

    .line 637
    .line 638
    invoke-virtual {v4, v0}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 639
    .line 640
    .line 641
    move v0, v11

    .line 642
    :goto_3
    iget-object v4, v13, Lq8/g;->Y:Landroid/widget/LinearLayout;

    .line 643
    .line 644
    invoke-virtual {v4}, Landroid/view/ViewGroup;->getChildCount()I

    .line 645
    .line 646
    .line 647
    move-result v5

    .line 648
    if-ge v0, v5, :cond_8

    .line 649
    .line 650
    invoke-virtual {v4, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 651
    .line 652
    .line 653
    move-result-object v4

    .line 654
    check-cast v4, Landroid/widget/LinearLayout;

    .line 655
    .line 656
    invoke-virtual {v4, v9}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 657
    .line 658
    .line 659
    add-int/lit8 v0, v0, 0x1

    .line 660
    .line 661
    goto :goto_3

    .line 662
    :cond_8
    if-lez v15, :cond_b

    .line 663
    .line 664
    iget-object v0, v1, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->f:Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;

    .line 665
    .line 666
    invoke-virtual {v0}, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;->getDataSource()Lcom/apple/android/music/common/actionsheet/t;

    .line 667
    .line 668
    .line 669
    move-result-object v0

    .line 670
    iget-object v4, v0, Lcom/apple/android/music/common/actionsheet/t;->d:Ljava/util/List;

    .line 671
    .line 672
    if-nez v4, :cond_9

    .line 673
    .line 674
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 675
    .line 676
    goto :goto_5

    .line 677
    :cond_9
    new-instance v5, Ljava/util/ArrayList;

    .line 678
    .line 679
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 680
    .line 681
    .line 682
    move-result v6

    .line 683
    invoke-direct {v5, v6}, Ljava/util/ArrayList;-><init>(I)V

    .line 684
    .line 685
    .line 686
    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 687
    .line 688
    .line 689
    move-result-object v4

    .line 690
    :goto_4
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 691
    .line 692
    .line 693
    move-result v6

    .line 694
    if-eqz v6, :cond_a

    .line 695
    .line 696
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 697
    .line 698
    .line 699
    move-result-object v6

    .line 700
    check-cast v6, Lcom/apple/android/music/common/actionsheet/C;

    .line 701
    .line 702
    iget-object v7, v0, Lcom/apple/android/music/common/actionsheet/t;->a:Landroid/content/Context;

    .line 703
    .line 704
    iget-object v8, v0, Lcom/apple/android/music/common/actionsheet/t;->b:Lcom/apple/android/music/model/CollectionItemView;

    .line 705
    .line 706
    invoke-virtual {v0, v7, v6, v8}, Lcom/apple/android/music/common/actionsheet/t;->a(Landroid/content/Context;Lcom/apple/android/music/common/actionsheet/C;Lcom/apple/android/music/model/CollectionItemView;)Lcom/apple/android/music/model/CommonHeaderCollectionItem;

    .line 707
    .line 708
    .line 709
    move-result-object v6

    .line 710
    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 711
    .line 712
    .line 713
    goto :goto_4

    .line 714
    :cond_a
    move-object v0, v5

    .line 715
    :goto_5
    invoke-virtual {v13, v0}, Lq8/g;->p0(Ljava/util/List;)V

    .line 716
    .line 717
    .line 718
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 719
    .line 720
    .line 721
    move-result v0

    .line 722
    iget-object v2, v1, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->f:Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;

    .line 723
    .line 724
    invoke-virtual {v2}, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;->getDataSource()Lcom/apple/android/music/common/actionsheet/t;

    .line 725
    .line 726
    .line 727
    move-result-object v2

    .line 728
    iget-object v2, v2, Lcom/apple/android/music/common/actionsheet/t;->d:Ljava/util/List;

    .line 729
    .line 730
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 731
    .line 732
    .line 733
    move-result v2

    .line 734
    sub-int/2addr v0, v2

    .line 735
    add-int/2addr v0, v9

    .line 736
    invoke-virtual {v13, v0}, Lq8/g;->q0(I)V

    .line 737
    .line 738
    .line 739
    :cond_b
    iget-object v0, v13, Lq8/g;->Z:Lq8/Ld;

    .line 740
    .line 741
    iget-object v2, v0, Lq8/Ld;->X:Landroid/widget/LinearLayout;

    .line 742
    .line 743
    new-instance v4, Ljava/lang/StringBuilder;

    .line 744
    .line 745
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 746
    .line 747
    .line 748
    const v5, 0x7f140646

    .line 749
    .line 750
    .line 751
    invoke-virtual {v12, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 752
    .line 753
    .line 754
    move-result-object v6

    .line 755
    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 756
    .line 757
    .line 758
    const v6, 0x7f140b7f

    .line 759
    .line 760
    .line 761
    invoke-virtual {v12, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 762
    .line 763
    .line 764
    move-result-object v7

    .line 765
    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 766
    .line 767
    .line 768
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 769
    .line 770
    .line 771
    move-result-object v4

    .line 772
    invoke-virtual {v2, v4}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 773
    .line 774
    .line 775
    iget-object v2, v13, Lq8/g;->a0:Lq8/Ld;

    .line 776
    .line 777
    iget-object v4, v2, Lq8/Ld;->X:Landroid/widget/LinearLayout;

    .line 778
    .line 779
    new-instance v7, Ljava/lang/StringBuilder;

    .line 780
    .line 781
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 782
    .line 783
    .line 784
    const v8, 0x7f14046a

    .line 785
    .line 786
    .line 787
    invoke-virtual {v12, v8}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 788
    .line 789
    .line 790
    move-result-object v9

    .line 791
    invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 792
    .line 793
    .line 794
    invoke-virtual {v12, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 795
    .line 796
    .line 797
    move-result-object v6

    .line 798
    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 799
    .line 800
    .line 801
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 802
    .line 803
    .line 804
    move-result-object v6

    .line 805
    invoke-virtual {v4, v6}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 806
    .line 807
    .line 808
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getLikeState()I

    .line 809
    .line 810
    .line 811
    move-result v4

    .line 812
    const v6, 0x7f060081

    .line 813
    .line 814
    .line 815
    const/4 v7, 0x2

    .line 816
    const v9, 0x7f140910

    .line 817
    .line 818
    .line 819
    if-eq v4, v7, :cond_d

    .line 820
    .line 821
    const/4 v0, 0x3

    .line 822
    if-eq v4, v0, :cond_c

    .line 823
    .line 824
    goto :goto_6

    .line 825
    :cond_c
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 826
    .line 827
    .line 828
    move-result-object v0

    .line 829
    invoke-virtual {v0, v6}, Landroid/content/res/Resources;->getColor(I)I

    .line 830
    .line 831
    .line 832
    move-result v0

    .line 833
    iget-object v4, v2, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 834
    .line 835
    invoke-virtual {v4, v0}, Landroid/view/View;->setBackgroundColor(I)V

    .line 836
    .line 837
    .line 838
    iget-object v0, v2, Lq8/Ld;->Y:Lcom/apple/android/music/common/views/TintableImageView;

    .line 839
    .line 840
    invoke-virtual {v0, v14}, Lcom/apple/android/music/common/views/TintableImageView;->setTintColor(I)V

    .line 841
    .line 842
    .line 843
    iget-object v0, v2, Lq8/Ld;->Z:Lcom/apple/android/music/common/views/AutosizeTextView;

    .line 844
    .line 845
    invoke-virtual {v0, v14}, Landroid/widget/TextView;->setTextColor(I)V

    .line 846
    .line 847
    .line 848
    new-instance v0, Ljava/lang/StringBuilder;

    .line 849
    .line 850
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 851
    .line 852
    .line 853
    invoke-virtual {v12, v8}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 854
    .line 855
    .line 856
    move-result-object v4

    .line 857
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 858
    .line 859
    .line 860
    invoke-virtual {v12, v9}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 861
    .line 862
    .line 863
    move-result-object v4

    .line 864
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 865
    .line 866
    .line 867
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 868
    .line 869
    .line 870
    move-result-object v0

    .line 871
    iget-object v2, v2, Lq8/Ld;->X:Landroid/widget/LinearLayout;

    .line 872
    .line 873
    invoke-virtual {v2, v0}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 874
    .line 875
    .line 876
    goto :goto_6

    .line 877
    :cond_d
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 878
    .line 879
    .line 880
    move-result-object v2

    .line 881
    invoke-virtual {v2, v6}, Landroid/content/res/Resources;->getColor(I)I

    .line 882
    .line 883
    .line 884
    move-result v2

    .line 885
    iget-object v4, v0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 886
    .line 887
    invoke-virtual {v4, v2}, Landroid/view/View;->setBackgroundColor(I)V

    .line 888
    .line 889
    .line 890
    iget-object v2, v0, Lq8/Ld;->Y:Lcom/apple/android/music/common/views/TintableImageView;

    .line 891
    .line 892
    invoke-virtual {v2, v14}, Lcom/apple/android/music/common/views/TintableImageView;->setTintColor(I)V

    .line 893
    .line 894
    .line 895
    iget-object v2, v0, Lq8/Ld;->Z:Lcom/apple/android/music/common/views/AutosizeTextView;

    .line 896
    .line 897
    invoke-virtual {v2, v14}, Landroid/widget/TextView;->setTextColor(I)V

    .line 898
    .line 899
    .line 900
    new-instance v2, Ljava/lang/StringBuilder;

    .line 901
    .line 902
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 903
    .line 904
    .line 905
    invoke-virtual {v12, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 906
    .line 907
    .line 908
    move-result-object v4

    .line 909
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 910
    .line 911
    .line 912
    invoke-virtual {v12, v9}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 913
    .line 914
    .line 915
    move-result-object v4

    .line 916
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 917
    .line 918
    .line 919
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 920
    .line 921
    .line 922
    move-result-object v2

    .line 923
    iget-object v0, v0, Lq8/Ld;->X:Landroid/widget/LinearLayout;

    .line 924
    .line 925
    invoke-virtual {v0, v2}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 926
    .line 927
    .line 928
    :goto_6
    iget-object v0, v1, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->f:Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;

    .line 929
    .line 930
    invoke-virtual {v0}, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;->getDataSource()Lcom/apple/android/music/common/actionsheet/t;

    .line 931
    .line 932
    .line 933
    move-result-object v0

    .line 934
    iget-object v0, v0, Lcom/apple/android/music/common/actionsheet/t;->e:[Lcom/apple/android/music/common/actionsheet/A;

    .line 935
    .line 936
    if-eqz v0, :cond_12

    .line 937
    .line 938
    iget-object v0, v1, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->f:Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;

    .line 939
    .line 940
    invoke-virtual {v0}, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;->getDataSource()Lcom/apple/android/music/common/actionsheet/t;

    .line 941
    .line 942
    .line 943
    move-result-object v0

    .line 944
    iget-object v0, v0, Lcom/apple/android/music/common/actionsheet/t;->e:[Lcom/apple/android/music/common/actionsheet/A;

    .line 945
    .line 946
    array-length v2, v0

    .line 947
    move v4, v11

    .line 948
    :goto_7
    if-ge v4, v2, :cond_12

    .line 949
    .line 950
    aget-object v5, v0, v4

    .line 951
    .line 952
    iget-object v6, v1, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->f:Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;

    .line 953
    .line 954
    invoke-virtual {v6}, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;->getDataSource()Lcom/apple/android/music/common/actionsheet/t;

    .line 955
    .line 956
    .line 957
    move-result-object v6

    .line 958
    iget-object v6, v6, Lcom/apple/android/music/common/actionsheet/t;->c:Ljava/util/List;

    .line 959
    .line 960
    invoke-interface {v6, v5}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 961
    .line 962
    .line 963
    move-result v5

    .line 964
    if-eqz v5, :cond_11

    .line 965
    .line 966
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getShortUrl()Ljava/lang/String;

    .line 967
    .line 968
    .line 969
    move-result-object v5

    .line 970
    if-eqz v5, :cond_e

    .line 971
    .line 972
    invoke-virtual {v5}, Ljava/lang/String;->isEmpty()Z

    .line 973
    .line 974
    .line 975
    move-result v6

    .line 976
    if-eqz v6, :cond_f

    .line 977
    .line 978
    :cond_e
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getUrl()Ljava/lang/String;

    .line 979
    .line 980
    .line 981
    move-result-object v5

    .line 982
    :cond_f
    if-eqz v5, :cond_10

    .line 983
    .line 984
    invoke-virtual {v5}, Ljava/lang/String;->isEmpty()Z

    .line 985
    .line 986
    .line 987
    move-result v5

    .line 988
    if-eqz v5, :cond_11

    .line 989
    .line 990
    :cond_10
    invoke-static {v12, v3, v11}, LW7/c;->a(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Z)Lzh/g;

    .line 991
    .line 992
    .line 993
    move-result-object v0

    .line 994
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 995
    .line 996
    .line 997
    move-result-object v2

    .line 998
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 999
    .line 1000
    .line 1001
    new-instance v4, LJh/h;

    .line 1002
    .line 1003
    invoke-direct {v4, v0, v2}, LJh/h;-><init>(Lzh/g;Lzh/l;)V

    .line 1004
    .line 1005
    .line 1006
    new-instance v0, Lcom/apple/android/music/common/actionsheet/w;

    .line 1007
    .line 1008
    invoke-direct {v0, v1, v3, v12}, Lcom/apple/android/music/common/actionsheet/w;-><init>(Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;Lcom/apple/android/music/model/CollectionItemView;Landroid/content/Context;)V

    .line 1009
    .line 1010
    .line 1011
    new-instance v2, Lcom/apple/android/music/common/D0;

    .line 1012
    .line 1013
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 1014
    .line 1015
    .line 1016
    invoke-virtual {v2}, Lcom/apple/android/music/common/D0;->a()Lcom/apple/android/music/common/D0$a;

    .line 1017
    .line 1018
    .line 1019
    move-result-object v2

    .line 1020
    invoke-virtual {v4, v0, v2}, Lzh/g;->a(LDh/e;LDh/e;)LJh/b;

    .line 1021
    .line 1022
    .line 1023
    move-result-object v0

    .line 1024
    iput-object v0, v1, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->g:LJh/b;

    .line 1025
    .line 1026
    goto :goto_8

    .line 1027
    :cond_11
    add-int/lit8 v4, v4, 0x1

    .line 1028
    .line 1029
    goto :goto_7

    .line 1030
    :cond_12
    :goto_8
    iget-object v0, v1, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->e:Lq8/g;

    .line 1031
    .line 1032
    iget-object v0, v0, Lq8/g;->d0:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 1033
    .line 1034
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 1035
    .line 1036
    .line 1037
    move-result-object v2

    .line 1038
    const/4 v3, 0x0

    .line 1039
    invoke-static {v0, v2, v3, v11, v11}, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a;->b(Landroidx/recyclerview/widget/RecyclerView;Landroidx/lifecycle/C;Landroidx/lifecycle/H;ZZ)V

    .line 1040
    .line 1041
    .line 1042
    iget-object v0, v1, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->e:Lq8/g;

    .line 1043
    .line 1044
    iget-object v0, v0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 1045
    .line 1046
    return-object v0

    .line 1047
    :cond_13
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 1048
    .line 1049
    const-string v1, "Local and anonymous classes can not be ViewModels"

    .line 1050
    .line 1051
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 1052
    .line 1053
    .line 1054
    throw v0
.end method

.method public onDestroyView()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/DialogFragment;->onDestroyView()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->d:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 5
    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$f;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public final onResume()V
    .locals 3

    .line 1
    instance-of v0, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Lcom/apple/android/music/utils/f1;->j(Landroid/content/Context;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, Landroidx/fragment/app/DialogFragment;->getDialog()Landroid/app/Dialog;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    const v2, 0x7f07011d

    .line 28
    .line 29
    .line 30
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    invoke-virtual {v0}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    iget v2, v2, Landroid/view/WindowManager$LayoutParams;->height:I

    .line 39
    .line 40
    invoke-virtual {v0, v1, v2}, Landroid/view/Window;->setLayout(II)V

    .line 41
    .line 42
    .line 43
    const/16 v1, 0x11

    .line 44
    .line 45
    invoke-virtual {v0, v1}, Landroid/view/Window;->setGravity(I)V

    .line 46
    .line 47
    .line 48
    :cond_0
    invoke-super {p0}, Landroidx/fragment/app/o;->onResume()V

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method public onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Landroidx/fragment/app/o;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->f:Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;

    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;->getDataSource()Lcom/apple/android/music/common/actionsheet/t;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    if-nez p1, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/google/android/material/bottomsheet/c;->dismissAllowingStateLoss()V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method
