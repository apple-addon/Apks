.class public Lo7/E;
.super Lcom/apple/android/music/common/t0;
.source "MusicApp"


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    const-string v0, "ctx"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/common/t0;-><init>(Landroid/content/Context;Lp7/a;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public static G0(Landroid/os/Bundle;)LF9/a;
    .locals 8

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p0, :cond_0

    .line 3
    .line 4
    const-string v1, "intent_key_library_downloaded_music"

    .line 5
    .line 6
    invoke-virtual {p0, v1}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move v1, v0

    .line 12
    :goto_0
    if-eqz p0, :cond_1

    .line 13
    .line 14
    const-string v2, "launchMode"

    .line 15
    .line 16
    invoke-virtual {p0, v2, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    goto :goto_1

    .line 21
    :cond_1
    move v2, v0

    .line 22
    :goto_1
    const/4 v3, 0x1

    .line 23
    if-ne v2, v3, :cond_2

    .line 24
    .line 25
    goto :goto_2

    .line 26
    :cond_2
    move v3, v0

    .line 27
    :goto_2
    if-eqz p0, :cond_3

    .line 28
    .line 29
    const-string v2, "intent_key_filter_by_entity"

    .line 30
    .line 31
    invoke-virtual {p0, v2}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    check-cast p0, LF9/a;

    .line 36
    .line 37
    goto :goto_3

    .line 38
    :cond_3
    const/4 p0, 0x0

    .line 39
    :goto_3
    if-eqz p0, :cond_4

    .line 40
    .line 41
    iget v0, p0, LF9/a;->b:I

    .line 42
    .line 43
    :cond_4
    const-wide/16 v4, 0x0

    .line 44
    .line 45
    if-eqz p0, :cond_5

    .line 46
    .line 47
    iget-wide v6, p0, LF9/a;->d:J

    .line 48
    .line 49
    goto :goto_4

    .line 50
    :cond_5
    move-wide v6, v4

    .line 51
    :goto_4
    new-instance p0, LF9/a$b;

    .line 52
    .line 53
    invoke-direct {p0}, LF9/a$b;-><init>()V

    .line 54
    .line 55
    .line 56
    iput-boolean v1, p0, LF9/a$b;->a:Z

    .line 57
    .line 58
    iput-boolean v3, p0, LF9/a$b;->e:Z

    .line 59
    .line 60
    if-lez v0, :cond_6

    .line 61
    .line 62
    cmp-long v1, v6, v4

    .line 63
    .line 64
    if-lez v1, :cond_6

    .line 65
    .line 66
    iput v0, p0, LF9/a$b;->b:I

    .line 67
    .line 68
    iput-wide v6, p0, LF9/a$b;->d:J

    .line 69
    .line 70
    :cond_6
    new-instance v0, LF9/a;

    .line 71
    .line 72
    invoke-direct {v0, p0}, LF9/a;-><init>(LF9/a$b;)V

    .line 73
    .line 74
    .line 75
    return-object v0
.end method


# virtual methods
.method public final F0(Lcom/apple/android/music/model/CollectionItemView;Z)V
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    invoke-static {v1}, Lgc/d;->f(Landroid/content/Context;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_1

    .line 20
    .line 21
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    .line 31
    .line 32
    invoke-static {p0}, Lgc/d;->i(Landroid/content/Context;)V

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    :cond_1
    if-eqz p2, :cond_2

    .line 37
    .line 38
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    invoke-static {p2, p1}, Lcom/apple/android/music/metrics/b;->r(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 43
    .line 44
    .line 45
    :cond_2
    check-cast p1, Lcom/apple/android/music/model/BaseContentItem;

    .line 46
    .line 47
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    invoke-static {p1, p0}, LF9/o;->a(Lcom/apple/android/music/model/BaseContentItem;Landroid/content/Context;)V

    .line 52
    .line 53
    .line 54
    return-void
.end method

.method public final H0(Lcom/apple/android/music/model/CollectionItemView;Z)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    if-eqz p2, :cond_1

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    const-string v0, "button"

    .line 11
    .line 12
    invoke-static {p2, p1, v0}, Lcom/apple/android/music/metrics/b;->z(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    const-string p2, "getContext(...)"

    .line 20
    .line 21
    invoke-static {p0, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    check-cast p1, Lcom/apple/android/music/model/BaseContentItem;

    .line 25
    .line 26
    const/16 p2, 0x1c

    .line 27
    .line 28
    const/4 v0, 0x0

    .line 29
    invoke-static {p0, p1, v0, p2}, Lcom/apple/android/music/download/controller/a;->d(Landroid/content/Context;Lcom/apple/android/music/model/BaseContentItem;ZI)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public final I0(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/os/Bundle;)V
    .locals 3

    .line 1
    const-string v0, "entity"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 13
    .line 14
    .line 15
    const-string v0, "launch_mode"

    .line 16
    .line 17
    const/4 v1, 0x0

    .line 18
    invoke-virtual {p2, v0, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 19
    .line 20
    .line 21
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    if-eqz v2, :cond_0

    .line 26
    .line 27
    check-cast v2, Lcom/apple/android/medialibrary/library/a;

    .line 28
    .line 29
    invoke-virtual {v2}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    move v2, v1

    .line 35
    :goto_0
    if-nez v2, :cond_1

    .line 36
    .line 37
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    invoke-static {p0}, Lcom/apple/android/music/common/r;->u0(Landroid/app/Activity;)V

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :cond_1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 52
    .line 53
    .line 54
    invoke-virtual {p2, v0, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 55
    .line 56
    .line 57
    instance-of v2, p1, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 58
    .line 59
    if-eqz v2, :cond_2

    .line 60
    .line 61
    sget-object v0, Lcom/apple/android/music/download/controller/a;->a:Lcom/apple/android/music/download/controller/a;

    .line 62
    .line 63
    move-object v2, p1

    .line 64
    check-cast v2, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 65
    .line 66
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 67
    .line 68
    .line 69
    invoke-static {v2}, Lcom/apple/android/music/download/controller/a;->o(Lcom/apple/android/music/mediaapi/models/Playlist;)Z

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    goto :goto_1

    .line 74
    :cond_2
    invoke-virtual {p2, v0, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 75
    .line 76
    .line 77
    move-result v0

    .line 78
    sget-object v2, Lcom/apple/android/music/download/controller/a;->a:Lcom/apple/android/music/download/controller/a;

    .line 79
    .line 80
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 81
    .line 82
    .line 83
    invoke-static {p1, v0}, Lcom/apple/android/music/download/controller/a;->j(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)Z

    .line 84
    .line 85
    .line 86
    move-result v0

    .line 87
    :goto_1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 94
    .line 95
    .line 96
    const/4 v2, 0x0

    .line 97
    if-eqz v0, :cond_3

    .line 98
    .line 99
    invoke-virtual {p1, p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    invoke-virtual {p0, v2, p1}, Lcom/apple/android/music/common/r;->t(Landroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 104
    .line 105
    .line 106
    return-void

    .line 107
    :cond_3
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 108
    .line 109
    .line 110
    move-result-object p2

    .line 111
    if-eqz p2, :cond_4

    .line 112
    .line 113
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getInMyLibrary()Z

    .line 114
    .line 115
    .line 116
    move-result p2

    .line 117
    goto :goto_2

    .line 118
    :cond_4
    move p2, v1

    .line 119
    :goto_2
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 126
    .line 127
    .line 128
    const/4 v0, 0x1

    .line 129
    if-eqz p2, :cond_5

    .line 130
    .line 131
    invoke-virtual {p1, v2, v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;

    .line 132
    .line 133
    .line 134
    move-result-object p1

    .line 135
    invoke-virtual {p0, p1, v0}, Lo7/E;->H0(Lcom/apple/android/music/model/CollectionItemView;Z)V

    .line 136
    .line 137
    .line 138
    return-void

    .line 139
    :cond_5
    invoke-virtual {p1, v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 140
    .line 141
    .line 142
    move-result-object p1

    .line 143
    invoke-virtual {p0, p1, v0}, Lo7/E;->F0(Lcom/apple/android/music/model/CollectionItemView;Z)V

    .line 144
    .line 145
    .line 146
    return-void
.end method

.method public final J0(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;Landroid/os/Bundle;)V
    .locals 19

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move-object/from16 v1, p3

    .line 4
    .line 5
    const-string v2, "item"

    .line 6
    .line 7
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    instance-of v2, v0, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 11
    .line 12
    invoke-virtual/range {p2 .. p2}, Landroid/view/View;->getId()I

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    const-string v4, "FavoriteSongs"

    .line 17
    .line 18
    const/4 v5, 0x0

    .line 19
    const v6, 0x7f0a01a8

    .line 20
    .line 21
    .line 22
    const-string v7, "playType"

    .line 23
    .line 24
    const-string v8, "kind"

    .line 25
    .line 26
    const-string v9, "getContext(...)"

    .line 27
    .line 28
    if-eq v3, v6, :cond_3

    .line 29
    .line 30
    invoke-virtual/range {p2 .. p2}, Landroid/view/View;->getId()I

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    const v6, 0x7f0a01ab

    .line 35
    .line 36
    .line 37
    if-eq v3, v6, :cond_3

    .line 38
    .line 39
    invoke-virtual/range {p2 .. p2}, Landroid/view/View;->getId()I

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    const v6, 0x7f0a01a9

    .line 44
    .line 45
    .line 46
    if-ne v3, v6, :cond_0

    .line 47
    .line 48
    goto/16 :goto_1

    .line 49
    .line 50
    :cond_0
    invoke-virtual/range {p2 .. p2}, Landroid/view/View;->getId()I

    .line 51
    .line 52
    .line 53
    move-result v3

    .line 54
    const v6, 0x7f0a01ad

    .line 55
    .line 56
    .line 57
    if-eq v3, v6, :cond_1

    .line 58
    .line 59
    invoke-virtual/range {p2 .. p2}, Landroid/view/View;->getId()I

    .line 60
    .line 61
    .line 62
    move-result v3

    .line 63
    const v6, 0x7f0a01af

    .line 64
    .line 65
    .line 66
    if-eq v3, v6, :cond_1

    .line 67
    .line 68
    invoke-virtual/range {p2 .. p2}, Landroid/view/View;->getId()I

    .line 69
    .line 70
    .line 71
    move-result v3

    .line 72
    const v6, 0x7f0a01ae

    .line 73
    .line 74
    .line 75
    if-ne v3, v6, :cond_5

    .line 76
    .line 77
    :cond_1
    invoke-virtual {v0, v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 78
    .line 79
    .line 80
    move-result-object v3

    .line 81
    invoke-static {v1}, Lo7/E;->G0(Landroid/os/Bundle;)LF9/a;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 86
    .line 87
    .line 88
    move-result-object v6

    .line 89
    invoke-static {v6, v9}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    invoke-static {v3, v1, v6, v2, v5}, Lcom/apple/android/music/player/L0;->K(Lcom/apple/android/music/model/CollectionItemView;LF9/a;Landroid/content/Context;ZLjava/lang/String;)V

    .line 93
    .line 94
    .line 95
    if-eqz v2, :cond_5

    .line 96
    .line 97
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 98
    .line 99
    .line 100
    move-result-object v10

    .line 101
    sget-object v1, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 102
    .line 103
    new-instance v1, Ljava/util/HashMap;

    .line 104
    .line 105
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 106
    .line 107
    .line 108
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 109
    .line 110
    .line 111
    move-result v3

    .line 112
    sget-object v5, LN8/c;->Companion:LN8/c$c;

    .line 113
    .line 114
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 115
    .line 116
    .line 117
    invoke-static {v3}, LN8/c$c;->a(I)Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v3

    .line 121
    invoke-virtual {v1, v8, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    const-string v3, "ShuffleAll"

    .line 125
    .line 126
    invoke-virtual {v1, v7, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    new-instance v15, Ljava/util/ArrayList;

    .line 130
    .line 131
    invoke-direct {v15}, Ljava/util/ArrayList;-><init>()V

    .line 132
    .line 133
    .line 134
    invoke-static {v0}, Lcom/apple/android/music/metrics/b;->o(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/util/HashMap;

    .line 135
    .line 136
    .line 137
    move-result-object v3

    .line 138
    invoke-virtual {v15, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 139
    .line 140
    .line 141
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v3

    .line 145
    if-eqz v2, :cond_2

    .line 146
    .line 147
    check-cast v0, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 148
    .line 149
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/Playlist;->isFavoritePlaylist()Z

    .line 150
    .line 151
    .line 152
    move-result v2

    .line 153
    if-eqz v2, :cond_2

    .line 154
    .line 155
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isPublic()Z

    .line 156
    .line 157
    .line 158
    move-result v0

    .line 159
    if-nez v0, :cond_2

    .line 160
    .line 161
    move-object v13, v4

    .line 162
    goto :goto_0

    .line 163
    :cond_2
    move-object v13, v3

    .line 164
    :goto_0
    sget-object v11, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->playlistDetail:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 165
    .line 166
    sget-object v12, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->PLAY:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 167
    .line 168
    const/4 v14, 0x0

    .line 169
    const/16 v17, 0x0

    .line 170
    .line 171
    const-string v18, "button"

    .line 172
    .line 173
    move-object/from16 v16, v1

    .line 174
    .line 175
    invoke-static/range {v10 .. v18}, Lcom/apple/android/music/metrics/b;->u(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V

    .line 176
    .line 177
    .line 178
    return-void

    .line 179
    :cond_3
    :goto_1
    invoke-virtual {v0, v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 180
    .line 181
    .line 182
    move-result-object v3

    .line 183
    invoke-static {v1}, Lo7/E;->G0(Landroid/os/Bundle;)LF9/a;

    .line 184
    .line 185
    .line 186
    move-result-object v1

    .line 187
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 188
    .line 189
    .line 190
    move-result-object v6

    .line 191
    invoke-static {v6, v9}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 192
    .line 193
    .line 194
    invoke-static {v3, v1, v6, v2, v5}, Lcom/apple/android/music/player/L0;->N(Lcom/apple/android/music/model/CollectionItemView;LF9/a;Landroid/content/Context;ZLjava/lang/String;)V

    .line 195
    .line 196
    .line 197
    if-eqz v2, :cond_5

    .line 198
    .line 199
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 200
    .line 201
    .line 202
    move-result-object v10

    .line 203
    sget-object v1, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 204
    .line 205
    new-instance v1, Ljava/util/HashMap;

    .line 206
    .line 207
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 208
    .line 209
    .line 210
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 211
    .line 212
    .line 213
    move-result v3

    .line 214
    sget-object v5, LN8/c;->Companion:LN8/c$c;

    .line 215
    .line 216
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 217
    .line 218
    .line 219
    invoke-static {v3}, LN8/c$c;->a(I)Ljava/lang/String;

    .line 220
    .line 221
    .line 222
    move-result-object v3

    .line 223
    invoke-virtual {v1, v8, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 224
    .line 225
    .line 226
    const-string v3, "all"

    .line 227
    .line 228
    invoke-virtual {v1, v7, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 229
    .line 230
    .line 231
    new-instance v15, Ljava/util/ArrayList;

    .line 232
    .line 233
    invoke-direct {v15}, Ljava/util/ArrayList;-><init>()V

    .line 234
    .line 235
    .line 236
    invoke-static {v0}, Lcom/apple/android/music/metrics/b;->o(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/util/HashMap;

    .line 237
    .line 238
    .line 239
    move-result-object v3

    .line 240
    invoke-virtual {v15, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 241
    .line 242
    .line 243
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 244
    .line 245
    .line 246
    move-result-object v3

    .line 247
    if-eqz v2, :cond_4

    .line 248
    .line 249
    check-cast v0, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 250
    .line 251
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/Playlist;->isFavoritePlaylist()Z

    .line 252
    .line 253
    .line 254
    move-result v2

    .line 255
    if-eqz v2, :cond_4

    .line 256
    .line 257
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isPublic()Z

    .line 258
    .line 259
    .line 260
    move-result v0

    .line 261
    if-nez v0, :cond_4

    .line 262
    .line 263
    move-object v13, v4

    .line 264
    goto :goto_2

    .line 265
    :cond_4
    move-object v13, v3

    .line 266
    :goto_2
    sget-object v11, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->playlistDetail:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 267
    .line 268
    sget-object v12, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->PLAY:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 269
    .line 270
    const/4 v14, 0x0

    .line 271
    const/16 v17, 0x0

    .line 272
    .line 273
    const-string v18, "button"

    .line 274
    .line 275
    move-object/from16 v16, v1

    .line 276
    .line 277
    invoke-static/range {v10 .. v18}, Lcom/apple/android/music/metrics/b;->u(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V

    .line 278
    .line 279
    .line 280
    :cond_5
    return-void
.end method

.method public final K0(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/os/Bundle;)V
    .locals 11

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getInMyLibrary()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move v0, v1

    .line 14
    :goto_0
    if-eqz v0, :cond_3

    .line 15
    .line 16
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    const-wide/16 v2, 0x0

    .line 21
    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 25
    .line 26
    .line 27
    move-result-wide v4

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    move-wide v4, v2

    .line 30
    :goto_1
    cmp-long v0, v4, v2

    .line 31
    .line 32
    if-nez v0, :cond_2

    .line 33
    .line 34
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {p1, p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    invoke-static {v0, v2}, Lcom/apple/android/music/metrics/b;->O(Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p1, p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    invoke-virtual {p0, p1, v1}, Lo7/E;->H0(Lcom/apple/android/music/model/CollectionItemView;Z)V

    .line 57
    .line 58
    .line 59
    return-void

    .line 60
    :cond_3
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    invoke-virtual {p1, p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    sget-object v3, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 69
    .line 70
    const-string v3, "addTo"

    .line 71
    .line 72
    const-string v4, "Library"

    .line 73
    .line 74
    invoke-static {v3, v4}, LJ3/B;->b(Ljava/lang/String;Ljava/lang/String;)Ljava/util/HashMap;

    .line 75
    .line 76
    .line 77
    move-result-object v8

    .line 78
    sget-object v3, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 79
    .line 80
    sget-object v4, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->ADD:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 81
    .line 82
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v5

    .line 86
    const/4 v9, 0x0

    .line 87
    const-string v10, "swipeMenu"

    .line 88
    .line 89
    const/4 v6, 0x0

    .line 90
    const/4 v7, 0x0

    .line 91
    invoke-static/range {v2 .. v10}, Lcom/apple/android/music/metrics/b;->u(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {p1, p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    invoke-virtual {p0, p1, v1}, Lo7/E;->F0(Lcom/apple/android/music/model/CollectionItemView;Z)V

    .line 99
    .line 100
    .line 101
    return-void
.end method

.method public final L0(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)V
    .locals 10

    .line 1
    const-string v4, "container"

    .line 2
    .line 3
    invoke-static {p1, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v4, "item"

    .line 7
    .line 8
    invoke-static {p2, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v4, "view"

    .line 12
    .line 13
    invoke-static {p3, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 17
    .line 18
    .line 19
    move-result v4

    .line 20
    const/4 v5, 0x1

    .line 21
    if-eq v4, v5, :cond_0

    .line 22
    .line 23
    const/4 v5, 0x2

    .line 24
    if-eq v4, v5, :cond_0

    .line 25
    .line 26
    const/16 v5, 0x24

    .line 27
    .line 28
    if-eq v4, v5, :cond_0

    .line 29
    .line 30
    invoke-virtual {p0, p2, p3, p4, p5}, Lcom/apple/android/music/common/t0;->j(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)V

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :cond_0
    invoke-virtual {p1, p5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-virtual {p2, p5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-static {p5}, Lo7/E;->G0(Landroid/os/Bundle;)LF9/a;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    const-string v4, "getContext(...)"

    .line 51
    .line 52
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    sget-object v4, Lcom/apple/android/music/player/L0;->a:Lcom/apple/android/music/player/L0;

    .line 56
    .line 57
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 58
    .line 59
    .line 60
    const/4 v9, 0x0

    .line 61
    const/4 v5, 0x0

    .line 62
    const/4 v6, 0x0

    .line 63
    const/4 v7, 0x0

    .line 64
    const/4 v8, 0x1

    .line 65
    move-object v4, v1

    .line 66
    move-object v1, v2

    .line 67
    move-object v2, v3

    .line 68
    move-object v3, v0

    .line 69
    move v0, p4

    .line 70
    invoke-static/range {v0 .. v9}, Lcom/apple/android/music/player/L0;->r(ILF9/a;Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;ZZZZ)V

    .line 71
    .line 72
    .line 73
    return-void
.end method

.method public final M0(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)Z
    .locals 3

    .line 1
    const-string v0, "container"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "item"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "view"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    new-instance p3, Lcom/apple/android/music/common/actionsheet/J$a;

    .line 17
    .line 18
    invoke-direct {p3}, Lcom/apple/android/music/common/actionsheet/J$a;-><init>()V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 28
    .line 29
    .line 30
    move-result-wide v0

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const-wide/16 v0, -0x1

    .line 33
    .line 34
    :goto_0
    iput-wide v0, p3, Lcom/apple/android/music/common/actionsheet/J$a;->a:J

    .line 35
    .line 36
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    iput-object v0, p3, Lcom/apple/android/music/common/actionsheet/J$a;->b:Ljava/lang/String;

    .line 41
    .line 42
    const/4 v0, 0x0

    .line 43
    invoke-virtual {p1, v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    instance-of v1, v0, Lcom/apple/android/music/model/Playlist;

    .line 48
    .line 49
    const/4 v2, 0x0

    .line 50
    if-eqz v1, :cond_2

    .line 51
    .line 52
    check-cast v0, Lcom/apple/android/music/model/Playlist;

    .line 53
    .line 54
    invoke-virtual {v0}, Lcom/apple/android/music/model/PlaylistCollectionItem;->isSmart()Z

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    if-nez v1, :cond_2

    .line 59
    .line 60
    invoke-virtual {v0}, Lcom/apple/android/music/model/PlaylistCollectionItem;->isFolder()Z

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    if-nez v1, :cond_2

    .line 65
    .line 66
    invoke-virtual {v0}, Lcom/apple/android/music/model/PlaylistCollectionItem;->isSmartGenius()Z

    .line 67
    .line 68
    .line 69
    move-result v1

    .line 70
    if-nez v1, :cond_2

    .line 71
    .line 72
    invoke-virtual {v0}, Lcom/apple/android/music/model/PlaylistCollectionItem;->isOwner()Z

    .line 73
    .line 74
    .line 75
    move-result v1

    .line 76
    if-nez v1, :cond_1

    .line 77
    .line 78
    invoke-virtual {v0}, Lcom/apple/android/music/model/PlaylistCollectionItem;->isCollaborative()Z

    .line 79
    .line 80
    .line 81
    move-result v1

    .line 82
    if-eqz v1, :cond_2

    .line 83
    .line 84
    :cond_1
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->isEditable()Z

    .line 85
    .line 86
    .line 87
    move-result v0

    .line 88
    if-eqz v0, :cond_2

    .line 89
    .line 90
    const/4 v0, 0x1

    .line 91
    goto :goto_1

    .line 92
    :cond_2
    move v0, v2

    .line 93
    :goto_1
    iput-boolean v0, p3, Lcom/apple/android/music/common/actionsheet/J$a;->d:Z

    .line 94
    .line 95
    instance-of v0, p1, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 96
    .line 97
    if-eqz v0, :cond_3

    .line 98
    .line 99
    check-cast p1, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 100
    .line 101
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/Playlist;->isFavoritePlaylist()Z

    .line 102
    .line 103
    .line 104
    move-result p1

    .line 105
    goto :goto_2

    .line 106
    :cond_3
    move p1, v2

    .line 107
    :goto_2
    iput-boolean p1, p3, Lcom/apple/android/music/common/actionsheet/J$a;->c:Z

    .line 108
    .line 109
    iput p4, p3, Lcom/apple/android/music/common/actionsheet/J$a;->e:I

    .line 110
    .line 111
    invoke-virtual {p3}, Lcom/apple/android/music/common/actionsheet/J$a;->a()Lcom/apple/android/music/common/actionsheet/J;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    if-nez p5, :cond_4

    .line 116
    .line 117
    new-instance p5, Landroid/os/Bundle;

    .line 118
    .line 119
    invoke-direct {p5}, Landroid/os/Bundle;-><init>()V

    .line 120
    .line 121
    .line 122
    :cond_4
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 123
    .line 124
    .line 125
    move-result-object p3

    .line 126
    instance-of p3, p3, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 127
    .line 128
    if-eqz p3, :cond_5

    .line 129
    .line 130
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 131
    .line 132
    .line 133
    move-result-object p3

    .line 134
    const-string v0, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes"

    .line 135
    .line 136
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    check-cast p3, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 140
    .line 141
    invoke-virtual {p3}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->getArtistId()Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object p3

    .line 145
    const-string v0, "KEY_ARTIST_ID"

    .line 146
    .line 147
    invoke-virtual {p5, v0, p3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 148
    .line 149
    .line 150
    :cond_5
    invoke-virtual {p2, p5, v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;

    .line 151
    .line 152
    .line 153
    move-result-object p2

    .line 154
    invoke-virtual {p0, p2, p4, p1}, Lcom/apple/android/music/common/r;->b0(Lcom/apple/android/music/model/CollectionItemView;ILcom/apple/android/music/common/actionsheet/J;)Z

    .line 155
    .line 156
    .line 157
    move-result p0

    .line 158
    return p0
.end method

.method public final N0(Ljava/lang/String;Ljava/lang/String;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/apple/android/music/utils/f1;->j(Landroid/content/Context;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const-string v1, "notes_dialog"

    .line 10
    .line 11
    const-string v2, ""

    .line 12
    .line 13
    if-eqz v0, :cond_2

    .line 14
    .line 15
    sget v0, Lcom/apple/android/music/collection/mediaapi/fragment/E;->a:I

    .line 16
    .line 17
    if-nez p1, :cond_0

    .line 18
    .line 19
    move-object p1, v2

    .line 20
    :cond_0
    if-nez p2, :cond_1

    .line 21
    .line 22
    move-object p2, v2

    .line 23
    :cond_1
    new-instance v0, Landroid/os/Bundle;

    .line 24
    .line 25
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 26
    .line 27
    .line 28
    sget-object v2, Lcom/apple/android/music/collection/mediaapi/fragment/F;->s:Lcom/apple/android/music/collection/mediaapi/fragment/F$a;

    .line 29
    .line 30
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    .line 32
    .line 33
    sget-object v2, Lcom/apple/android/music/collection/mediaapi/fragment/F$a;->b:Ljava/lang/String;

    .line 34
    .line 35
    invoke-virtual {v0, v2, p2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    sget-object p2, Lcom/apple/android/music/collection/mediaapi/fragment/F$a;->c:Ljava/lang/String;

    .line 39
    .line 40
    invoke-virtual {v0, p2, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/fragment/E;

    .line 44
    .line 45
    invoke-direct {p1}, Lcom/apple/android/music/collection/mediaapi/fragment/E;-><init>()V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p1, v0}, Landroidx/fragment/app/o;->setArguments(Landroid/os/Bundle;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    invoke-virtual {p0}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    invoke-virtual {p1, p0, v1}, Landroidx/fragment/app/DialogFragment;->show(Landroidx/fragment/app/G;Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    return-void

    .line 63
    :cond_2
    sget v0, Lcom/apple/android/music/collection/mediaapi/fragment/CollectionNotesBottomSheetFragment;->b:I

    .line 64
    .line 65
    if-nez p1, :cond_3

    .line 66
    .line 67
    move-object p1, v2

    .line 68
    :cond_3
    if-nez p2, :cond_4

    .line 69
    .line 70
    move-object p2, v2

    .line 71
    :cond_4
    new-instance v0, Landroid/os/Bundle;

    .line 72
    .line 73
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 74
    .line 75
    .line 76
    sget-object v2, Lcom/apple/android/music/collection/mediaapi/fragment/F;->s:Lcom/apple/android/music/collection/mediaapi/fragment/F$a;

    .line 77
    .line 78
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 79
    .line 80
    .line 81
    sget-object v2, Lcom/apple/android/music/collection/mediaapi/fragment/F$a;->c:Ljava/lang/String;

    .line 82
    .line 83
    invoke-virtual {v0, v2, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    sget-object p1, Lcom/apple/android/music/collection/mediaapi/fragment/F$a;->b:Ljava/lang/String;

    .line 87
    .line 88
    invoke-virtual {v0, p1, p2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/fragment/CollectionNotesBottomSheetFragment;

    .line 92
    .line 93
    invoke-direct {p1}, Lcom/apple/android/music/collection/mediaapi/fragment/CollectionNotesBottomSheetFragment;-><init>()V

    .line 94
    .line 95
    .line 96
    invoke-virtual {p1, v0}, Landroidx/fragment/app/o;->setArguments(Landroid/os/Bundle;)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 100
    .line 101
    .line 102
    move-result-object p0

    .line 103
    invoke-virtual {p0}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 104
    .line 105
    .line 106
    move-result-object p0

    .line 107
    invoke-virtual {p1, p0, v1}, Landroidx/fragment/app/DialogFragment;->show(Landroidx/fragment/app/G;Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    return-void
.end method

.method public final Q()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method
