.class public final synthetic Lcom/apple/android/music/player/fragment/z0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Landroidx/databinding/ViewDataBinding;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Landroidx/databinding/ViewDataBinding;I)V
    .locals 0

    .line 1
    iput p4, p0, Lcom/apple/android/music/player/fragment/z0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/z0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, Lcom/apple/android/music/player/fragment/z0;->c:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p3, p0, Lcom/apple/android/music/player/fragment/z0;->d:Landroidx/databinding/ViewDataBinding;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/z0;->d:Landroidx/databinding/ViewDataBinding;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/z0;->c:Ljava/lang/Object;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/player/fragment/z0;->b:Ljava/lang/Object;

    .line 6
    .line 7
    iget p0, p0, Lcom/apple/android/music/player/fragment/z0;->a:I

    .line 8
    .line 9
    packed-switch p0, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    check-cast v2, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;

    .line 13
    .line 14
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->getSession()LJ9/a;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-interface {p0}, LJ9/a;->playlistPersistentID()J

    .line 19
    .line 20
    .line 21
    move-result-wide v3

    .line 22
    const-wide/16 v5, 0x0

    .line 23
    .line 24
    cmp-long p0, v3, v5

    .line 25
    .line 26
    const/4 v3, 0x0

    .line 27
    const/4 v4, 0x1

    .line 28
    if-nez p0, :cond_0

    .line 29
    .line 30
    move p0, v4

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    move p0, v3

    .line 33
    :goto_0
    invoke-static {v2}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->access$isEditTextFocused$p(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;)Z

    .line 34
    .line 35
    .line 36
    move-result v5

    .line 37
    if-eqz v5, :cond_1

    .line 38
    .line 39
    if-eqz p0, :cond_a

    .line 40
    .line 41
    :cond_1
    new-instance v5, Lkotlin/jvm/internal/D;

    .line 42
    .line 43
    invoke-direct {v5}, Lkotlin/jvm/internal/D;-><init>()V

    .line 44
    .line 45
    .line 46
    sget-object v6, Ln7/a$d;->FOUR_UP:Ln7/a$d;

    .line 47
    .line 48
    check-cast v1, Ln7/a$d;

    .line 49
    .line 50
    if-ne v1, v6, :cond_2

    .line 51
    .line 52
    invoke-static {}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->access$getTAG$cp()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    iput v4, v5, Lkotlin/jvm/internal/D;->a:I

    .line 56
    .line 57
    goto :goto_2

    .line 58
    :cond_2
    if-eqz p0, :cond_4

    .line 59
    .line 60
    invoke-static {v2}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->access$getCurrentGeneratedArt$p(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;)I

    .line 61
    .line 62
    .line 63
    move-result p0

    .line 64
    const/4 v1, -0x1

    .line 65
    if-ne p0, v1, :cond_3

    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_3
    invoke-static {v2}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->access$getCurrentGeneratedArt$p(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;)I

    .line 69
    .line 70
    .line 71
    move-result v4

    .line 72
    :goto_1
    iput v4, v5, Lkotlin/jvm/internal/D;->a:I

    .line 73
    .line 74
    invoke-static {}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->access$getTAG$cp()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    goto :goto_2

    .line 78
    :cond_4
    sget-object p0, Ln7/a$d;->GENERATED_ARTWORK:Ln7/a$d;

    .line 79
    .line 80
    if-ne v1, p0, :cond_6

    .line 81
    .line 82
    invoke-static {v2}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->access$getCurrentGeneratedArt$p(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;)I

    .line 83
    .line 84
    .line 85
    move-result p0

    .line 86
    if-eqz p0, :cond_6

    .line 87
    .line 88
    invoke-static {}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->access$getTAG$cp()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    invoke-static {v2}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->access$getCurrentGeneratedArt$p(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;)I

    .line 92
    .line 93
    .line 94
    invoke-static {v2}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->access$getViewModel$p(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;)Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 95
    .line 96
    .line 97
    move-result-object p0

    .line 98
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->getCoversList()Ljava/util/List;

    .line 99
    .line 100
    .line 101
    move-result-object p0

    .line 102
    if-eqz p0, :cond_5

    .line 103
    .line 104
    sget-object v1, Ln7/a;->a:Ln7/a;

    .line 105
    .line 106
    invoke-static {v2}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->access$getCurrentGeneratedArt$p(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;)I

    .line 107
    .line 108
    .line 109
    move-result v3

    .line 110
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 111
    .line 112
    .line 113
    invoke-static {v3, p0}, Ln7/a;->c(ILjava/util/List;)I

    .line 114
    .line 115
    .line 116
    move-result v3

    .line 117
    :cond_5
    iput v3, v5, Lkotlin/jvm/internal/D;->a:I

    .line 118
    .line 119
    goto :goto_2

    .line 120
    :cond_6
    sget-object p0, Ln7/a$d;->CUSTOM_ARTWORK:Ln7/a$d;

    .line 121
    .line 122
    if-ne v1, p0, :cond_7

    .line 123
    .line 124
    invoke-static {}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->access$getTAG$cp()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    iput v3, v5, Lkotlin/jvm/internal/D;->a:I

    .line 128
    .line 129
    :cond_7
    :goto_2
    invoke-static {v2}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->access$getCoverViewPager$p(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;)Landroidx/viewpager2/widget/ViewPager2;

    .line 130
    .line 131
    .line 132
    move-result-object p0

    .line 133
    const/4 v1, 0x0

    .line 134
    if-eqz p0, :cond_8

    .line 135
    .line 136
    invoke-virtual {p0}, Landroidx/viewpager2/widget/ViewPager2;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$f;

    .line 137
    .line 138
    .line 139
    move-result-object p0

    .line 140
    goto :goto_3

    .line 141
    :cond_8
    move-object p0, v1

    .line 142
    :goto_3
    instance-of v3, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$c;

    .line 143
    .line 144
    if-eqz v3, :cond_9

    .line 145
    .line 146
    move-object v1, p0

    .line 147
    check-cast v1, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$c;

    .line 148
    .line 149
    :cond_9
    if-eqz v1, :cond_a

    .line 150
    .line 151
    new-instance p0, Lcom/apple/android/music/collection/mediaapi/controller/e;

    .line 152
    .line 153
    check-cast v0, Lq8/l3;

    .line 154
    .line 155
    invoke-direct {p0, v1, v5, v2, v0}, Lcom/apple/android/music/collection/mediaapi/controller/e;-><init>(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$c;Lkotlin/jvm/internal/D;Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;Lq8/l3;)V

    .line 156
    .line 157
    .line 158
    invoke-virtual {v1, p0}, Landroidx/recyclerview/widget/RecyclerView$f;->t(Landroidx/recyclerview/widget/RecyclerView$h;)V

    .line 159
    .line 160
    .line 161
    :cond_a
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 162
    .line 163
    return-object p0

    .line 164
    :pswitch_0
    sget-object p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->t0:Ljava/lang/String;

    .line 165
    .line 166
    check-cast v2, Lkotlin/jvm/internal/B;

    .line 167
    .line 168
    iget-boolean p0, v2, Lkotlin/jvm/internal/B;->a:Z

    .line 169
    .line 170
    if-nez p0, :cond_b

    .line 171
    .line 172
    sget-object p0, Lj7/a;->BOUNDED_BOX:Lj7/a;

    .line 173
    .line 174
    const/16 v2, 0x12c

    .line 175
    .line 176
    const/16 v3, 0x190

    .line 177
    .line 178
    check-cast v1, Ljava/lang/String;

    .line 179
    .line 180
    invoke-static {v1, p0, v2, v3}, Li7/e;->k(Ljava/lang/String;Lj7/a;II)Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    check-cast v0, Lq8/Xf;

    .line 184
    .line 185
    if-eqz v0, :cond_b

    .line 186
    .line 187
    iget-object p0, v0, Lq8/Xf;->a0:Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 188
    .line 189
    if-eqz p0, :cond_b

    .line 190
    .line 191
    invoke-virtual {p0}, Lcom/apple/android/music/common/CustomImageView;->k()V

    .line 192
    .line 193
    .line 194
    :cond_b
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 195
    .line 196
    return-object p0

    .line 197
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
