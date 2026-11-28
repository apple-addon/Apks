.class public final synthetic Lcom/apple/android/music/collection/mediaapi/fragment/e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/K;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/apple/android/music/common/BaseActivityFragment;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/common/BaseActivityFragment;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/e;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/e;->b:Lcom/apple/android/music/common/BaseActivityFragment;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onChanged(Ljava/lang/Object;)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/e;->b:Lcom/apple/android/music/common/BaseActivityFragment;

    .line 4
    .line 5
    iget p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/e;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast p1, Lcom/apple/android/music/library/model/LibraryState;

    .line 11
    .line 12
    sget p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->d0:I

    .line 13
    .line 14
    const-string p0, "newState"

    .line 15
    .line 16
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    sget-object p0, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment$a;->a:[I

    .line 20
    .line 21
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    aget p0, p0, v3

    .line 26
    .line 27
    check-cast v2, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;

    .line 28
    .line 29
    const-string v3, "binding"

    .line 30
    .line 31
    packed-switch p0, :pswitch_data_1

    .line 32
    .line 33
    .line 34
    new-instance p0, Lai/n;

    .line 35
    .line 36
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 37
    .line 38
    .line 39
    throw p0

    .line 40
    :pswitch_0
    iget-object p0, v2, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->x:Lq8/F4;

    .line 41
    .line 42
    if-eqz p0, :cond_1

    .line 43
    .line 44
    iget-object p0, p0, Lq8/F4;->a0:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    .line 45
    .line 46
    iget-boolean p1, p0, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->c:Z

    .line 47
    .line 48
    if-eqz p1, :cond_0

    .line 49
    .line 50
    invoke-virtual {v2}, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->z1()V

    .line 51
    .line 52
    .line 53
    :cond_0
    invoke-virtual {p0, v0}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setEnabled(Z)V

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_1
    invoke-static {v3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    throw v1

    .line 61
    :pswitch_1
    invoke-interface {v2, v0}, Lcom/apple/android/music/library2/J;->l(Z)V

    .line 62
    .line 63
    .line 64
    iget-object p0, v2, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->x:Lq8/F4;

    .line 65
    .line 66
    if-eqz p0, :cond_4

    .line 67
    .line 68
    iget-object p0, p0, Lq8/F4;->a0:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    .line 69
    .line 70
    iget-boolean v1, p0, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->c:Z

    .line 71
    .line 72
    if-eqz v1, :cond_2

    .line 73
    .line 74
    sget-object v1, Lcom/apple/android/music/library/model/LibraryState;->LIBRARY_EDIT_CATEGORIES:Lcom/apple/android/music/library/model/LibraryState;

    .line 75
    .line 76
    if-ne p1, v1, :cond_2

    .line 77
    .line 78
    invoke-virtual {v2}, Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;->z1()V

    .line 79
    .line 80
    .line 81
    :cond_2
    sget-object v1, Lcom/apple/android/music/library/model/LibraryState;->NORMAL:Lcom/apple/android/music/library/model/LibraryState;

    .line 82
    .line 83
    if-ne p1, v1, :cond_3

    .line 84
    .line 85
    const/4 v0, 0x1

    .line 86
    :cond_3
    invoke-virtual {p0, v0}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setEnabled(Z)V

    .line 87
    .line 88
    .line 89
    :goto_0
    return-void

    .line 90
    :cond_4
    invoke-static {v3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    throw v1

    .line 94
    :pswitch_2
    check-cast p1, Ljava/lang/Boolean;

    .line 95
    .line 96
    sget p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->w0:I

    .line 97
    .line 98
    check-cast v2, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;

    .line 99
    .line 100
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 101
    .line 102
    .line 103
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 104
    .line 105
    .line 106
    move-result p0

    .line 107
    if-eqz p0, :cond_5

    .line 108
    .line 109
    iget-object p0, v2, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 110
    .line 111
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->isArtistDetailPage()Z

    .line 112
    .line 113
    .line 114
    move-result p0

    .line 115
    if-eqz p0, :cond_5

    .line 116
    .line 117
    iget-object p0, v2, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->o0:Lq8/s8;

    .line 118
    .line 119
    iget-object p0, p0, Lq8/s8;->i0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 120
    .line 121
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/views/CustomTextView;->setEnabled(Z)V

    .line 122
    .line 123
    .line 124
    iget-object p0, v2, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->o0:Lq8/s8;

    .line 125
    .line 126
    iget-object p0, p0, Lq8/s8;->Y:Lcom/apple/android/music/common/CustomImageView;

    .line 127
    .line 128
    invoke-virtual {p0, v0}, Landroid/view/View;->setEnabled(Z)V

    .line 129
    .line 130
    .line 131
    :cond_5
    return-void

    .line 132
    :pswitch_3
    check-cast p1, Ljava/lang/Boolean;

    .line 133
    .line 134
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 135
    .line 136
    .line 137
    move-result p0

    .line 138
    check-cast v2, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;

    .line 139
    .line 140
    iget-object p1, v2, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->g:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 141
    .line 142
    const-string v0, "playlistPageController"

    .line 143
    .line 144
    if-eqz p1, :cond_7

    .line 145
    .line 146
    invoke-virtual {p1, p0}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->setLoadingMoreSearchResults(Z)V

    .line 147
    .line 148
    .line 149
    iget-object p0, v2, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->g:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 150
    .line 151
    if-eqz p0, :cond_6

    .line 152
    .line 153
    invoke-virtual {p0}, Lcom/airbnb/epoxy/r;->requestModelBuild()V

    .line 154
    .line 155
    .line 156
    return-void

    .line 157
    :cond_6
    invoke-static {v0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 158
    .line 159
    .line 160
    throw v1

    .line 161
    :cond_7
    invoke-static {v0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 162
    .line 163
    .line 164
    throw v1

    .line 165
    :pswitch_4
    check-cast v2, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;

    .line 166
    .line 167
    check-cast p1, Ljava/util/List;

    .line 168
    .line 169
    invoke-static {v2, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->u1(Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;Ljava/util/List;)V

    .line 170
    .line 171
    .line 172
    return-void

    .line 173
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
    .end packed-switch

    .line 174
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    :pswitch_data_1
    .packed-switch 0x1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method
