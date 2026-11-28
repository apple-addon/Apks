.class public Lcom/apple/android/music/library2/m;
.super Lcom/apple/android/music/common/t0;
.source "MusicApp"


# static fields
.field public static final synthetic b0:I


# instance fields
.field public final Z:Landroidx/lifecycle/C;

.field public final a0:Lcom/apple/android/music/library2/LibraryViewModel;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroidx/lifecycle/C;Lcom/apple/android/music/library2/LibraryViewModel;)V
    .locals 1

    .line 1
    const-string v0, "ctx"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "viewLifecycleOwner"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "viewModel"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/common/t0;-><init>(Landroid/content/Context;Lp7/a;)V

    .line 18
    .line 19
    .line 20
    iput-object p2, p0, Lcom/apple/android/music/library2/m;->Z:Landroidx/lifecycle/C;

    .line 21
    .line 22
    iput-object p3, p0, Lcom/apple/android/music/library2/m;->a0:Lcom/apple/android/music/library2/LibraryViewModel;

    .line 23
    .line 24
    return-void
.end method

.method public static F0(Lcom/apple/android/music/library2/m;Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;Z)Lkotlin/Unit;
    .locals 0

    .line 1
    if-nez p5, :cond_0

    .line 2
    .line 3
    invoke-super {p0, p1, p2, p3, p4}, Lcom/apple/android/music/common/t0;->j(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)V

    .line 4
    .line 5
    .line 6
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 7
    .line 8
    return-object p0
.end method

.method public static final synthetic G0(Lcom/apple/android/music/library2/m;Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Lcom/apple/android/music/common/t0;->q(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)Z

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final j(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)V
    .locals 12

    .line 1
    const-string v0, "item"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "view"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    move-object/from16 v5, p4

    .line 12
    .line 13
    invoke-virtual {p1, v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 18
    .line 19
    .line 20
    move-result v4

    .line 21
    const/16 v6, 0x1a

    .line 22
    .line 23
    if-ne v4, v6, :cond_0

    .line 24
    .line 25
    instance-of v4, v0, Lcom/apple/android/music/model/BaseShow;

    .line 26
    .line 27
    if-eqz v4, :cond_0

    .line 28
    .line 29
    check-cast v0, Lcom/apple/android/music/model/BaseShow;

    .line 30
    .line 31
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    invoke-virtual {p0, v0, v2, p2}, Lcom/apple/android/music/common/r;->f0(Lcom/apple/android/music/model/BaseShow;Lcom/apple/android/music/common/activity/BaseActivity;Landroid/view/View;)V

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 40
    .line 41
    .line 42
    move-result v4

    .line 43
    const/16 v6, 0x21

    .line 44
    .line 45
    const/4 v7, 0x0

    .line 46
    if-ne v4, v6, :cond_1

    .line 47
    .line 48
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    invoke-virtual {p0, v0, v2, v7, p2}, Lcom/apple/android/music/common/r;->g0(Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/common/activity/BaseActivity;ZLandroid/view/View;)V

    .line 53
    .line 54
    .line 55
    return-void

    .line 56
    :cond_1
    instance-of v0, p1, Lcom/apple/android/music/mediaapi/models/Album;

    .line 57
    .line 58
    if-eqz v0, :cond_9

    .line 59
    .line 60
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    instance-of v4, v0, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 65
    .line 66
    const/4 v6, 0x0

    .line 67
    if-eqz v4, :cond_2

    .line 68
    .line 69
    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_2
    move-object v0, v6

    .line 73
    :goto_0
    if-eqz v0, :cond_3

    .line 74
    .line 75
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;->getAlbumMediaType()I

    .line 76
    .line 77
    .line 78
    move-result v7

    .line 79
    :cond_3
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    instance-of v4, v0, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 84
    .line 85
    if-eqz v4, :cond_4

    .line 86
    .line 87
    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_4
    move-object v0, v6

    .line 91
    :goto_1
    const-wide/16 v8, 0x0

    .line 92
    .line 93
    if-eqz v0, :cond_5

    .line 94
    .line 95
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;->getRepresentativeItemPersistentId()J

    .line 96
    .line 97
    .line 98
    move-result-wide v10

    .line 99
    goto :goto_2

    .line 100
    :cond_5
    move-wide v10, v8

    .line 101
    :goto_2
    iget-object v0, p0, Lcom/apple/android/music/library2/m;->a0:Lcom/apple/android/music/library2/LibraryViewModel;

    .line 102
    .line 103
    invoke-virtual {v0}, Lcom/apple/android/music/library2/LibraryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    invoke-static {v0}, Lcom/apple/android/music/library/model/LibraryStateInterpretor;->generateState(Lcom/apple/android/music/library/model/LibraryState;)Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    invoke-virtual {v0}, Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;->isAddMusicMode()Z

    .line 112
    .line 113
    .line 114
    move-result v0

    .line 115
    if-eqz v0, :cond_6

    .line 116
    .line 117
    invoke-super/range {p0 .. p4}, Lcom/apple/android/music/common/t0;->j(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)V

    .line 118
    .line 119
    .line 120
    return-void

    .line 121
    :cond_6
    cmp-long v0, v10, v8

    .line 122
    .line 123
    if-lez v0, :cond_8

    .line 124
    .line 125
    const/4 v0, 0x4

    .line 126
    if-eq v7, v0, :cond_7

    .line 127
    .line 128
    const/4 v0, 0x1

    .line 129
    if-ne v7, v0, :cond_8

    .line 130
    .line 131
    :cond_7
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 132
    .line 133
    .line 134
    move-result-object v7

    .line 135
    const-string v0, "getContext(...)"

    .line 136
    .line 137
    invoke-static {v7, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    move-object v8, p1

    .line 141
    check-cast v8, Lcom/apple/android/music/mediaapi/models/Album;

    .line 142
    .line 143
    new-instance v0, Lcom/apple/android/music/library2/l;

    .line 144
    .line 145
    move-object v1, p0

    .line 146
    move-object v2, p1

    .line 147
    move-object v3, p2

    .line 148
    move v4, p3

    .line 149
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/library2/l;-><init>(Lcom/apple/android/music/library2/m;Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)V

    .line 150
    .line 151
    .line 152
    iget-object v2, p0, Lcom/apple/android/music/library2/m;->Z:Landroidx/lifecycle/C;

    .line 153
    .line 154
    invoke-static {v2}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 155
    .line 156
    .line 157
    move-result-object v9

    .line 158
    move-object v3, v0

    .line 159
    new-instance v0, Lcom/apple/android/music/library2/n;

    .line 160
    .line 161
    const/4 v5, 0x0

    .line 162
    move-object v1, p0

    .line 163
    move-object v4, v7

    .line 164
    move-object v2, v8

    .line 165
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/library2/n;-><init>(Lcom/apple/android/music/library2/m;Lcom/apple/android/music/mediaapi/models/Album;Lcom/apple/android/music/library2/l;Lcom/apple/android/music/common/activity/BaseActivity;Lkotlin/coroutines/Continuation;)V

    .line 166
    .line 167
    .line 168
    const/4 v1, 0x3

    .line 169
    invoke-static {v9, v6, v6, v0, v1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 170
    .line 171
    .line 172
    return-void

    .line 173
    :cond_8
    invoke-super/range {p0 .. p4}, Lcom/apple/android/music/common/t0;->j(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)V

    .line 174
    .line 175
    .line 176
    return-void

    .line 177
    :cond_9
    invoke-super/range {p0 .. p4}, Lcom/apple/android/music/common/t0;->j(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)V

    .line 178
    .line 179
    .line 180
    return-void
.end method

.method public final q(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)Z
    .locals 10

    .line 1
    const-string v0, "item"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "view"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    instance-of v0, p1, Lcom/apple/android/music/mediaapi/models/Album;

    .line 12
    .line 13
    if-eqz v0, :cond_6

    .line 14
    .line 15
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    instance-of v1, v0, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 20
    .line 21
    const/4 v2, 0x0

    .line 22
    if-eqz v1, :cond_0

    .line 23
    .line 24
    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    move-object v0, v2

    .line 28
    :goto_0
    if-eqz v0, :cond_1

    .line 29
    .line 30
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;->getAlbumMediaType()I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    const/4 v0, 0x0

    .line 36
    :goto_1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    instance-of v3, v1, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 41
    .line 42
    if-eqz v3, :cond_2

    .line 43
    .line 44
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 45
    .line 46
    goto :goto_2

    .line 47
    :cond_2
    move-object v1, v2

    .line 48
    :goto_2
    const-wide/16 v3, 0x0

    .line 49
    .line 50
    if-eqz v1, :cond_3

    .line 51
    .line 52
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;->getRepresentativeItemPersistentId()J

    .line 53
    .line 54
    .line 55
    move-result-wide v5

    .line 56
    goto :goto_3

    .line 57
    :cond_3
    move-wide v5, v3

    .line 58
    :goto_3
    cmp-long v1, v5, v3

    .line 59
    .line 60
    if-lez v1, :cond_4

    .line 61
    .line 62
    if-nez v0, :cond_5

    .line 63
    .line 64
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->catalogId()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    const-string v1, "0"

    .line 69
    .line 70
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    move-result v0

    .line 74
    if-eqz v0, :cond_4

    .line 75
    .line 76
    goto :goto_4

    .line 77
    :cond_4
    move-object v4, p0

    .line 78
    move-object v5, p1

    .line 79
    move-object v6, p2

    .line 80
    move v7, p3

    .line 81
    move-object v8, p4

    .line 82
    goto :goto_5

    .line 83
    :cond_5
    :goto_4
    iget-object v0, p0, Lcom/apple/android/music/library2/m;->Z:Landroidx/lifecycle/C;

    .line 84
    .line 85
    invoke-static {v0}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    new-instance v3, Lcom/apple/android/music/library2/m$a;

    .line 90
    .line 91
    const/4 v9, 0x0

    .line 92
    move-object v4, p0

    .line 93
    move-object v5, p1

    .line 94
    move-object v6, p2

    .line 95
    move v7, p3

    .line 96
    move-object v8, p4

    .line 97
    invoke-direct/range {v3 .. v9}, Lcom/apple/android/music/library2/m$a;-><init>(Lcom/apple/android/music/library2/m;Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;Lkotlin/coroutines/Continuation;)V

    .line 98
    .line 99
    .line 100
    const/4 p0, 0x3

    .line 101
    invoke-static {v0, v2, v2, v3, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 102
    .line 103
    .line 104
    const/4 p0, 0x1

    .line 105
    return p0

    .line 106
    :goto_5
    invoke-super {v4, v5, v6, v7, v8}, Lcom/apple/android/music/common/t0;->q(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)Z

    .line 107
    .line 108
    .line 109
    move-result p0

    .line 110
    return p0

    .line 111
    :cond_6
    move-object v4, p0

    .line 112
    move-object v5, p1

    .line 113
    move-object v6, p2

    .line 114
    move v7, p3

    .line 115
    move-object v8, p4

    .line 116
    invoke-super {v4, v5, v6, v7, v8}, Lcom/apple/android/music/common/t0;->q(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)Z

    .line 117
    .line 118
    .line 119
    move-result p0

    .line 120
    return p0
.end method
