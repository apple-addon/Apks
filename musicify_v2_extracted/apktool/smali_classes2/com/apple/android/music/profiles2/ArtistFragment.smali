.class public final Lcom/apple/android/music/profiles2/ArtistFragment;
.super LYb/i;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "Lcom/apple/android/music/profiles2/ArtistFragment;",
        "LYb/i;",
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
.field public final a:Lai/t;

.field public final b:Landroidx/lifecycle/d0;

.field public final c:Lai/t;

.field public final d:Lai/t;

.field public final e:Lla/t1;


# direct methods
.method public constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, LYb/i;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LL0/m;

    .line 5
    .line 6
    const/4 v1, 0x4

    .line 7
    invoke-direct {v0, v1}, LL0/m;-><init>(I)V

    .line 8
    .line 9
    .line 10
    invoke-static {v0}, Lai/l;->b(Loi/a;)Lai/t;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iput-object v0, p0, Lcom/apple/android/music/profiles2/ArtistFragment;->a:Lai/t;

    .line 15
    .line 16
    new-instance v0, LCk/V;

    .line 17
    .line 18
    const/16 v1, 0x8

    .line 19
    .line 20
    invoke-direct {v0, p0, v1}, LCk/V;-><init>(Ljava/lang/Object;I)V

    .line 21
    .line 22
    .line 23
    new-instance v1, Lcom/apple/android/music/profiles2/ArtistFragment$f;

    .line 24
    .line 25
    invoke-direct {v1, p0}, Lcom/apple/android/music/profiles2/ArtistFragment$f;-><init>(Lcom/apple/android/music/profiles2/ArtistFragment;)V

    .line 26
    .line 27
    .line 28
    sget-object v2, Lai/m;->NONE:Lai/m;

    .line 29
    .line 30
    new-instance v3, Lcom/apple/android/music/profiles2/ArtistFragment$g;

    .line 31
    .line 32
    invoke-direct {v3, v1}, Lcom/apple/android/music/profiles2/ArtistFragment$g;-><init>(Lcom/apple/android/music/profiles2/ArtistFragment$f;)V

    .line 33
    .line 34
    .line 35
    invoke-static {v2, v3}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    sget-object v2, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 40
    .line 41
    const-class v3, Lcom/apple/android/music/profiles2/ArtistViewModel;

    .line 42
    .line 43
    invoke-virtual {v2, v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    new-instance v3, Lcom/apple/android/music/profiles2/ArtistFragment$h;

    .line 48
    .line 49
    invoke-direct {v3, v1}, Lcom/apple/android/music/profiles2/ArtistFragment$h;-><init>(Lai/k;)V

    .line 50
    .line 51
    .line 52
    new-instance v4, Lcom/apple/android/music/profiles2/ArtistFragment$i;

    .line 53
    .line 54
    invoke-direct {v4, v1}, Lcom/apple/android/music/profiles2/ArtistFragment$i;-><init>(Lai/k;)V

    .line 55
    .line 56
    .line 57
    invoke-static {p0, v2, v3, v4, v0}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    iput-object v0, p0, Lcom/apple/android/music/profiles2/ArtistFragment;->b:Landroidx/lifecycle/d0;

    .line 62
    .line 63
    new-instance v0, LSa/r;

    .line 64
    .line 65
    const/4 v1, 0x7

    .line 66
    invoke-direct {v0, p0, v1}, LSa/r;-><init>(Ljava/lang/Object;I)V

    .line 67
    .line 68
    .line 69
    invoke-static {v0}, Lai/l;->b(Loi/a;)Lai/t;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    iput-object v0, p0, Lcom/apple/android/music/profiles2/ArtistFragment;->c:Lai/t;

    .line 74
    .line 75
    new-instance v0, LSa/s;

    .line 76
    .line 77
    const/4 v1, 0x6

    .line 78
    invoke-direct {v0, p0, v1}, LSa/s;-><init>(Ljava/lang/Object;I)V

    .line 79
    .line 80
    .line 81
    invoke-static {v0}, Lai/l;->b(Loi/a;)Lai/t;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    iput-object v0, p0, Lcom/apple/android/music/profiles2/ArtistFragment;->d:Lai/t;

    .line 86
    .line 87
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->isTablet()Z

    .line 88
    .line 89
    .line 90
    move-result v0

    .line 91
    if-eqz v0, :cond_0

    .line 92
    .line 93
    new-instance v0, Lla/v1;

    .line 94
    .line 95
    const/4 v1, 0x0

    .line 96
    invoke-direct {v0, v1}, Lla/t1;-><init>(Z)V

    .line 97
    .line 98
    .line 99
    goto :goto_0

    .line 100
    :cond_0
    new-instance v0, Lla/t1;

    .line 101
    .line 102
    const/4 v1, 0x1

    .line 103
    invoke-direct {v0, v1}, Lla/t1;-><init>(Z)V

    .line 104
    .line 105
    .line 106
    :goto_0
    iput-object v0, p0, Lcom/apple/android/music/profiles2/ArtistFragment;->e:Lla/t1;

    .line 107
    .line 108
    return-void
.end method

.method public static t1(Lcom/apple/android/music/profiles2/ArtistFragment;)Lcom/apple/android/music/common/t0;
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getPlaylistSession()LJ9/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v1, "requireContext(...)"

    .line 13
    .line 14
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    new-instance v1, Lcom/apple/android/music/common/t0;

    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    invoke-direct {v1, v0, v2}, Lcom/apple/android/music/common/t0;-><init>(Landroid/content/Context;Lp7/a;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getPlaylistSession()LJ9/a;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    if-eqz v0, :cond_0

    .line 28
    .line 29
    iput-object v0, v1, Lcom/apple/android/music/common/r;->b:LJ9/a;

    .line 30
    .line 31
    :cond_0
    iget p0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->numOfFragmentsToPop:I

    .line 32
    .line 33
    iput p0, v1, Lcom/apple/android/music/common/r;->y:I

    .line 34
    .line 35
    return-object v1
.end method

.method public static w1(Ljava/lang/String;I)Ljava/util/Map;
    .locals 3

    .line 1
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, Lkotlin/Pair;

    .line 6
    .line 7
    const-string v1, "locationPosition"

    .line 8
    .line 9
    invoke-direct {v0, v1, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    new-instance p1, Lkotlin/Pair;

    .line 13
    .line 14
    const-string v1, "name"

    .line 15
    .line 16
    invoke-direct {p1, v1, p0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    new-instance p0, Lkotlin/Pair;

    .line 20
    .line 21
    const-string v1, "locationType"

    .line 22
    .line 23
    const-string v2, "shelf"

    .line 24
    .line 25
    invoke-direct {p0, v1, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    filled-new-array {v0, p1, p0}, [Lkotlin/Pair;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    invoke-static {p0}, Lbi/H;->s([Lkotlin/Pair;)Ljava/util/Map;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    return-object p0
.end method


# virtual methods
.method public final A1(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Relationship;Ljava/lang/String;Z)V
    .locals 8

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    if-eqz p1, :cond_3

    .line 9
    .line 10
    invoke-static {p1}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_1

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_1
    new-instance v4, Landroid/os/Bundle;

    .line 18
    .line 19
    invoke-direct {v4}, Landroid/os/Bundle;-><init>()V

    .line 20
    .line 21
    .line 22
    const-string v1, "intent_key_path"

    .line 23
    .line 24
    invoke-virtual {v4, v1, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    const-string v1, "url"

    .line 28
    .line 29
    invoke-virtual {v4, v1, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    const-string p1, "titleOfPage"

    .line 33
    .line 34
    invoke-virtual {v4, p1, p3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    if-eqz p1, :cond_2

    .line 42
    .line 43
    invoke-static {p1}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 48
    .line 49
    if-eqz p1, :cond_2

    .line 50
    .line 51
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 52
    .line 53
    .line 54
    move-result p1

    .line 55
    const-string p2, "intent_key_content_type"

    .line 56
    .line 57
    invoke-virtual {v4, p2, p1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 58
    .line 59
    .line 60
    :cond_2
    const-string p1, "albumsShowReleaseYear"

    .line 61
    .line 62
    invoke-virtual {v4, p1, p4}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 63
    .line 64
    .line 65
    invoke-static {p0, v4}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt;->f(Landroidx/fragment/app/o;Landroid/os/Bundle;)V

    .line 66
    .line 67
    .line 68
    invoke-static {p0}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    const/4 v5, 0x0

    .line 73
    const/4 v6, 0x0

    .line 74
    const v3, 0x7f0a0064

    .line 75
    .line 76
    .line 77
    const/16 v7, 0xc

    .line 78
    .line 79
    invoke-static/range {v2 .. v7}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {p0}, Lcom/apple/android/music/profiles2/ArtistFragment;->x1()Lcom/apple/android/music/common/t0;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    const/4 p1, 0x0

    .line 87
    const/4 p2, 0x0

    .line 88
    invoke-virtual {p0, p2, p1}, Lcom/apple/android/music/common/t0;->L(ILcom/apple/android/music/model/CollectionItemView;)Ljava/util/ArrayList;

    .line 89
    .line 90
    .line 91
    move-result-object p0

    .line 92
    const-string p2, "seeAll"

    .line 93
    .line 94
    invoke-static {v0, p1, p2, p0}, Lcom/apple/android/music/metrics/b;->K(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 95
    .line 96
    .line 97
    :cond_3
    :goto_0
    return-void
.end method

.method public final PageContent(Lz0/n;I)V
    .locals 28

    .line 1
    move-object/from16 v2, p0

    .line 2
    .line 3
    move-object/from16 v7, p1

    .line 4
    .line 5
    const v0, -0x20d8690b

    .line 6
    .line 7
    .line 8
    invoke-interface {v7, v0}, Lz0/n;->P(I)V

    .line 9
    .line 10
    .line 11
    const v0, -0x45b5b727

    .line 12
    .line 13
    .line 14
    invoke-interface {v7, v0}, Lz0/n;->P(I)V

    .line 15
    .line 16
    .line 17
    invoke-interface {v7}, Lz0/n;->A()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 22
    .line 23
    if-ne v0, v1, :cond_0

    .line 24
    .line 25
    new-instance v8, Lla/d;

    .line 26
    .line 27
    new-instance v9, LN5/B;

    .line 28
    .line 29
    const/16 v0, 0xc

    .line 30
    .line 31
    invoke-direct {v9, v2, v0}, LN5/B;-><init>(Ljava/lang/Object;I)V

    .line 32
    .line 33
    .line 34
    new-instance v10, LI/Q;

    .line 35
    .line 36
    invoke-direct {v10, v2, v0}, LI/Q;-><init>(Ljava/lang/Object;I)V

    .line 37
    .line 38
    .line 39
    new-instance v11, LBa/W;

    .line 40
    .line 41
    invoke-direct {v11, v2, v0}, LBa/W;-><init>(Ljava/lang/Object;I)V

    .line 42
    .line 43
    .line 44
    new-instance v12, LBa/X;

    .line 45
    .line 46
    const/16 v0, 0xa

    .line 47
    .line 48
    invoke-direct {v12, v2, v0}, LBa/X;-><init>(Ljava/lang/Object;I)V

    .line 49
    .line 50
    .line 51
    new-instance v13, LGj/l;

    .line 52
    .line 53
    const/16 v0, 0x9

    .line 54
    .line 55
    invoke-direct {v13, v2, v0}, LGj/l;-><init>(Ljava/lang/Object;I)V

    .line 56
    .line 57
    .line 58
    new-instance v14, LU5/V;

    .line 59
    .line 60
    const/4 v0, 0x7

    .line 61
    invoke-direct {v14, v2, v0}, LU5/V;-><init>(Ljava/lang/Object;I)V

    .line 62
    .line 63
    .line 64
    new-instance v15, Lla/a0;

    .line 65
    .line 66
    invoke-direct {v15, v2}, Lla/a0;-><init>(Lcom/apple/android/music/profiles2/ArtistFragment;)V

    .line 67
    .line 68
    .line 69
    new-instance v0, Lla/b0;

    .line 70
    .line 71
    invoke-direct {v0, v2}, Lla/b0;-><init>(Lcom/apple/android/music/profiles2/ArtistFragment;)V

    .line 72
    .line 73
    .line 74
    new-instance v1, Lla/c0;

    .line 75
    .line 76
    invoke-direct {v1, v2}, Lla/c0;-><init>(Lcom/apple/android/music/profiles2/ArtistFragment;)V

    .line 77
    .line 78
    .line 79
    new-instance v3, LSa/p;

    .line 80
    .line 81
    const/16 v4, 0x9

    .line 82
    .line 83
    invoke-direct {v3, v2, v4}, LSa/p;-><init>(Ljava/lang/Object;I)V

    .line 84
    .line 85
    .line 86
    new-instance v4, LK/F;

    .line 87
    .line 88
    const/16 v5, 0x8

    .line 89
    .line 90
    invoke-direct {v4, v2, v5}, LK/F;-><init>(Ljava/lang/Object;I)V

    .line 91
    .line 92
    .line 93
    new-instance v5, LO/l;

    .line 94
    .line 95
    const/4 v6, 0x6

    .line 96
    invoke-direct {v5, v2, v6}, LO/l;-><init>(Ljava/lang/Object;I)V

    .line 97
    .line 98
    .line 99
    new-instance v6, Lbi/d;

    .line 100
    .line 101
    move-object/from16 v16, v0

    .line 102
    .line 103
    const/4 v0, 0x7

    .line 104
    invoke-direct {v6, v2, v0}, Lbi/d;-><init>(Ljava/lang/Object;I)V

    .line 105
    .line 106
    .line 107
    new-instance v0, Lcom/apple/android/music/profiles2/ArtistFragment$a;

    .line 108
    .line 109
    move-object/from16 v20, v5

    .line 110
    .line 111
    const-string v5, "isAddMusicMode()Z"

    .line 112
    .line 113
    move-object/from16 v21, v6

    .line 114
    .line 115
    const/4 v6, 0x0

    .line 116
    move-object/from16 v17, v1

    .line 117
    .line 118
    const/4 v1, 0x0

    .line 119
    move-object/from16 v18, v3

    .line 120
    .line 121
    const-class v3, Lcom/apple/android/music/profiles2/ArtistFragment;

    .line 122
    .line 123
    move-object/from16 v19, v4

    .line 124
    .line 125
    const-string v4, "isAddMusicMode"

    .line 126
    .line 127
    invoke-direct/range {v0 .. v6}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 128
    .line 129
    .line 130
    move-object/from16 v22, v0

    .line 131
    .line 132
    new-instance v0, Lcom/apple/android/music/profiles2/ArtistFragment$b;

    .line 133
    .line 134
    const-string v5, "classicalUrl()Ljava/lang/String;"

    .line 135
    .line 136
    const/4 v6, 0x0

    .line 137
    const/4 v1, 0x0

    .line 138
    const-class v3, Lcom/apple/android/music/profiles2/ArtistFragment;

    .line 139
    .line 140
    const-string v4, "classicalUrl"

    .line 141
    .line 142
    move-object/from16 v2, p0

    .line 143
    .line 144
    invoke-direct/range {v0 .. v6}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 145
    .line 146
    .line 147
    move-object/from16 v23, v0

    .line 148
    .line 149
    new-instance v0, LCk/e0;

    .line 150
    .line 151
    const/16 v1, 0xa

    .line 152
    .line 153
    invoke-direct {v0, v2, v1}, LCk/e0;-><init>(Ljava/lang/Object;I)V

    .line 154
    .line 155
    .line 156
    new-instance v25, Lcom/apple/android/music/profiles2/ArtistFragment$c;

    .line 157
    .line 158
    const-string v5, "shouldShowClassicalTooltip()Z"

    .line 159
    .line 160
    const/4 v6, 0x0

    .line 161
    const/4 v1, 0x0

    .line 162
    const-class v3, Lcom/apple/android/music/profiles2/ArtistFragment;

    .line 163
    .line 164
    const-string v4, "shouldShowClassicalTooltip"

    .line 165
    .line 166
    move-object/from16 v24, v0

    .line 167
    .line 168
    move-object/from16 v0, v25

    .line 169
    .line 170
    invoke-direct/range {v0 .. v6}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 171
    .line 172
    .line 173
    new-instance v0, Lcom/apple/android/music/profiles2/ArtistFragment$d;

    .line 174
    .line 175
    const-string v5, "onClassicalTooltipShown()V"

    .line 176
    .line 177
    const/4 v6, 0x0

    .line 178
    const/4 v1, 0x0

    .line 179
    const-class v3, Lcom/apple/android/music/profiles2/ArtistFragment;

    .line 180
    .line 181
    const-string v4, "onClassicalTooltipShown"

    .line 182
    .line 183
    move-object/from16 v2, p0

    .line 184
    .line 185
    invoke-direct/range {v0 .. v6}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 186
    .line 187
    .line 188
    move-object/from16 v26, v0

    .line 189
    .line 190
    new-instance v0, Lcom/apple/android/music/profiles2/ArtistFragment$e;

    .line 191
    .line 192
    const-string v5, "onClassicalTooltipDismissed()V"

    .line 193
    .line 194
    const/4 v6, 0x0

    .line 195
    const/4 v1, 0x0

    .line 196
    const-class v3, Lcom/apple/android/music/profiles2/ArtistFragment;

    .line 197
    .line 198
    const-string v4, "onClassicalTooltipDismissed"

    .line 199
    .line 200
    move-object/from16 v2, p0

    .line 201
    .line 202
    invoke-direct/range {v0 .. v6}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 203
    .line 204
    .line 205
    move-object/from16 v27, v0

    .line 206
    .line 207
    invoke-direct/range {v8 .. v27}, Lla/d;-><init>(LN5/B;LI/Q;LBa/W;LBa/X;LGj/l;LU5/V;Lla/a0;Lla/b0;Lla/c0;LSa/p;LK/F;LO/l;Lbi/d;Lcom/apple/android/music/profiles2/ArtistFragment$a;Lcom/apple/android/music/profiles2/ArtistFragment$b;LCk/e0;Lcom/apple/android/music/profiles2/ArtistFragment$c;Lcom/apple/android/music/profiles2/ArtistFragment$d;Lcom/apple/android/music/profiles2/ArtistFragment$e;)V

    .line 208
    .line 209
    .line 210
    invoke-interface {v7, v8}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 211
    .line 212
    .line 213
    move-object v0, v8

    .line 214
    :cond_0
    move-object v3, v0

    .line 215
    check-cast v3, Lla/d;

    .line 216
    .line 217
    invoke-interface {v7}, Lz0/n;->J()V

    .line 218
    .line 219
    .line 220
    invoke-virtual {v2}, Lcom/apple/android/music/profiles2/ArtistFragment;->y1()Lcom/apple/android/music/profiles2/ArtistViewModel;

    .line 221
    .line 222
    .line 223
    move-result-object v0

    .line 224
    iget-object v1, v2, Lcom/apple/android/music/profiles2/ArtistFragment;->d:Lai/t;

    .line 225
    .line 226
    invoke-virtual {v1}, Lai/t;->getValue()Ljava/lang/Object;

    .line 227
    .line 228
    .line 229
    move-result-object v1

    .line 230
    check-cast v1, Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 231
    .line 232
    const/16 v6, 0xc00

    .line 233
    .line 234
    const/4 v4, 0x0

    .line 235
    iget-object v2, v2, Lcom/apple/android/music/profiles2/ArtistFragment;->e:Lla/t1;

    .line 236
    .line 237
    move-object v5, v7

    .line 238
    invoke-static/range {v0 .. v6}, Lla/I;->a(Lcom/apple/android/music/profiles2/ArtistViewModel;Lcom/apple/android/music/collection/mediaapi/controller/b;Lla/t1;Lla/d;LO0/i$a;Lz0/n;I)V

    .line 239
    .line 240
    .line 241
    invoke-interface/range {p1 .. p1}, Lz0/n;->J()V

    .line 242
    .line 243
    .line 244
    return-void
.end method

.method public final getLockupFactory()LZb/g;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/profiles2/ArtistFragment;->e:Lla/t1;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMetricPageId()Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/profiles2/ArtistFragment;->y1()Lcom/apple/android/music/profiles2/ArtistViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/profiles2/GenericProfileViewModel;->getId()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public final getMetricPageType()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "Artist"

    .line 2
    .line 3
    return-object p0
.end method

.method public final getOptionsMenuLayout()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-static {p0}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt;->c(Landroid/os/Bundle;)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    const/4 v0, 0x1

    .line 12
    if-ne p0, v0, :cond_0

    .line 13
    .line 14
    const/4 p0, 0x0

    .line 15
    return p0

    .line 16
    :cond_0
    const/high16 p0, 0x7f0f0000

    .line 17
    .line 18
    return p0
.end method

.method public final isAddMusicMode()Z
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->isAddMusicMode()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    invoke-static {p0}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt;->c(Landroid/os/Bundle;)Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    const/4 v0, 0x1

    .line 18
    if-ne p0, v0, :cond_0

    .line 19
    .line 20
    return v0

    .line 21
    :cond_0
    const/4 p0, 0x0

    .line 22
    return p0
.end method

.method public final isDarkTheme(Lz0/n;I)Z
    .locals 0

    .line 1
    const p0, 0xff67940

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, p0}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    invoke-interface {p1}, Lz0/n;->J()V

    .line 8
    .line 9
    .line 10
    const/4 p0, 0x1

    .line 11
    return p0
.end method

.method public final isMetricImpressionEnabled()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final onBottomSheetCollapsed()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onBottomSheetCollapsed()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/profiles2/ArtistFragment;->y1()Lcom/apple/android/music/profiles2/ArtistViewModel;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-virtual {p0, v0}, Lcom/apple/android/music/profiles2/ArtistViewModel;->setPlayerExpanded(Z)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final onBottomSheetExpanded()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onBottomSheetExpanded()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/profiles2/ArtistFragment;->y1()Lcom/apple/android/music/profiles2/ArtistViewModel;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    const/4 v0, 0x1

    .line 9
    invoke-virtual {p0, v0}, Lcom/apple/android/music/profiles2/ArtistViewModel;->setPlayerExpanded(Z)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final onBottomSheetSlide(F)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onBottomSheetSlide(F)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/profiles2/ArtistFragment;->y1()Lcom/apple/android/music/profiles2/ArtistViewModel;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    const/4 v0, 0x0

    .line 9
    cmpl-float p1, p1, v0

    .line 10
    .line 11
    if-lez p1, :cond_0

    .line 12
    .line 13
    const/4 p1, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 p1, 0x0

    .line 16
    :goto_0
    invoke-virtual {p0, p1}, Lcom/apple/android/music/profiles2/ArtistViewModel;->setPlayerExpanded(Z)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/profiles2/ArtistFragment;->y1()Lcom/apple/android/music/profiles2/ArtistViewModel;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-virtual {p1, p0}, Lcom/apple/android/music/profiles2/GenericProfileViewModel;->setArguments(Landroid/os/Bundle;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 1

    .line 1
    const-string v0, "inflater"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/profiles2/ArtistFragment;->y1()Lcom/apple/android/music/profiles2/ArtistViewModel;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Lcom/apple/android/music/profiles2/ArtistViewModel;->getPlayActivityFeatureName()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/BaseActivityFragment;->pushPlayActivityFeatureName(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-super {p0, p1, p2, p3}, LYb/f;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method

.method public final onHiddenChanged(Z)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onHiddenChanged(Z)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/profiles2/ArtistFragment;->y1()Lcom/apple/android/music/profiles2/ArtistViewModel;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/profiles2/ArtistViewModel;->setHostHidden(Z)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final onOptionsItemSelected(Landroid/view/MenuItem;)Z
    .locals 6

    .line 1
    const-string v0, "item"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Landroid/view/MenuItem;->getItemId()I

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/profiles2/ArtistFragment;->isAddMusicMode()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/4 v1, 0x1

    .line 14
    const/4 v2, 0x0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-interface {p1}, Landroid/view/MenuItem;->getItemId()I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    const v0, 0x7f0a0772

    .line 22
    .line 23
    .line 24
    if-ne p1, v0, :cond_4

    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->popUntilAddMusicFragment()V

    .line 27
    .line 28
    .line 29
    return v1

    .line 30
    :cond_0
    invoke-interface {p1}, Landroid/view/MenuItem;->getItemId()I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    const v3, 0x7f0a0081

    .line 35
    .line 36
    .line 37
    const/4 v4, 0x0

    .line 38
    if-eq v0, v3, :cond_5

    .line 39
    .line 40
    const v3, 0x7f0a09c8

    .line 41
    .line 42
    .line 43
    if-eq v0, v3, :cond_1

    .line 44
    .line 45
    invoke-super {p0, p1}, Landroidx/fragment/app/o;->onOptionsItemSelected(Landroid/view/MenuItem;)Z

    .line 46
    .line 47
    .line 48
    move-result p0

    .line 49
    return p0

    .line 50
    :cond_1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    if-nez p1, :cond_2

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/profiles2/ArtistFragment;->y1()Lcom/apple/android/music/profiles2/ArtistViewModel;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-virtual {v0}, Lcom/apple/android/music/profiles2/GenericProfileViewModel;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    if-eqz v0, :cond_4

    .line 66
    .line 67
    invoke-virtual {v0, v4, v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    if-nez v0, :cond_3

    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_3
    invoke-virtual {p0}, Lcom/apple/android/music/profiles2/ArtistFragment;->x1()Lcom/apple/android/music/common/t0;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    const v3, 0x7f1409a7

    .line 79
    .line 80
    .line 81
    invoke-virtual {p0, v3}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v3

    .line 89
    invoke-virtual {v2, p1, v0, p0, v3}, Lcom/apple/android/music/common/r;->j0(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    return v1

    .line 93
    :cond_4
    :goto_0
    return v2

    .line 94
    :cond_5
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    if-eqz p1, :cond_7

    .line 99
    .line 100
    sget-object v0, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 101
    .line 102
    sget-object v3, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->ACTION_SHEET:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 103
    .line 104
    invoke-virtual {p0}, Lcom/apple/android/music/profiles2/ArtistFragment;->y1()Lcom/apple/android/music/profiles2/ArtistViewModel;

    .line 105
    .line 106
    .line 107
    move-result-object v5

    .line 108
    invoke-virtual {v5}, Lcom/apple/android/music/profiles2/GenericProfileViewModel;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 109
    .line 110
    .line 111
    move-result-object v5

    .line 112
    if-eqz v5, :cond_6

    .line 113
    .line 114
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v5

    .line 118
    goto :goto_1

    .line 119
    :cond_6
    move-object v5, v4

    .line 120
    :goto_1
    invoke-static {p1, v0, v3, v5, v4}, Lcom/apple/android/music/metrics/b;->v(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 121
    .line 122
    .line 123
    :cond_7
    invoke-virtual {p0}, Lcom/apple/android/music/profiles2/ArtistFragment;->x1()Lcom/apple/android/music/common/t0;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    invoke-virtual {p0}, Lcom/apple/android/music/profiles2/ArtistFragment;->y1()Lcom/apple/android/music/profiles2/ArtistViewModel;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    invoke-virtual {v0}, Lcom/apple/android/music/profiles2/GenericProfileViewModel;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    if-eqz v0, :cond_8

    .line 136
    .line 137
    invoke-static {v0, v4, v1, v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView$default(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/os/Bundle;ILjava/lang/Object;)Lcom/apple/android/music/model/CollectionItemView;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    goto :goto_2

    .line 142
    :cond_8
    move-object v0, v4

    .line 143
    :goto_2
    invoke-virtual {p0}, Lcom/apple/android/music/profiles2/ArtistFragment;->v1()Landroid/view/View;

    .line 144
    .line 145
    .line 146
    invoke-virtual {p1, v0, v2, v4}, Lcom/apple/android/music/common/r;->b0(Lcom/apple/android/music/model/CollectionItemView;ILcom/apple/android/music/common/actionsheet/J;)Z

    .line 147
    .line 148
    .line 149
    return v1
.end method

.method public final onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 1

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
    invoke-virtual {p0}, Lcom/apple/android/music/profiles2/ArtistFragment;->y1()Lcom/apple/android/music/profiles2/ArtistViewModel;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    sget-object p1, Lcom/apple/android/music/profiles2/GenericProfileViewModel$a;->GENERIC_PROFILE:Lcom/apple/android/music/profiles2/GenericProfileViewModel$a;

    .line 14
    .line 15
    invoke-virtual {p0, p1}, Lcom/apple/android/music/profiles2/ArtistViewModel;->getPageResponse(Lcom/apple/android/music/profiles2/GenericProfileViewModel$a;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final reload()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/profiles2/ArtistFragment;->y1()Lcom/apple/android/music/profiles2/ArtistViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/profiles2/ArtistFragment;->isAddMusicMode()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-virtual {v0, v1}, Lcom/apple/android/music/profiles2/GenericProfileViewModel;->setAddMusicMode(Z)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/apple/android/music/profiles2/ArtistFragment;->y1()Lcom/apple/android/music/profiles2/ArtistViewModel;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-virtual {p0}, Lcom/apple/android/music/profiles2/GenericProfileViewModel;->reload()V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final u1()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/profiles2/ArtistFragment;->a:Lai/t;

    .line 9
    .line 10
    invoke-virtual {v0}, Lai/t;->getValue()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Lk7/d;

    .line 15
    .line 16
    invoke-interface {v0}, Lk7/d;->a()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_1

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/profiles2/ArtistFragment;->y1()Lcom/apple/android/music/profiles2/ArtistViewModel;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    invoke-virtual {p0}, Lcom/apple/android/music/profiles2/GenericProfileViewModel;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    if-eqz p0, :cond_2

    .line 32
    .line 33
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    if-eqz p0, :cond_2

    .line 38
    .line 39
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getClassicalUrl()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    return-object p0

    .line 44
    :cond_2
    :goto_0
    const/4 p0, 0x0

    .line 45
    return-object p0
.end method

.method public final v1()Landroid/view/View;
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireView()Landroid/view/View;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-string v0, "requireView(...)"

    .line 6
    .line 7
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    return-object p0
.end method

.method public final x1()Lcom/apple/android/music/common/t0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/profiles2/ArtistFragment;->c:Lai/t;

    .line 2
    .line 3
    invoke-virtual {p0}, Lai/t;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/common/t0;

    .line 8
    .line 9
    return-object p0
.end method

.method public final y1()Lcom/apple/android/music/profiles2/ArtistViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/profiles2/ArtistFragment;->b:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/profiles2/ArtistViewModel;

    .line 8
    .line 9
    return-object p0
.end method

.method public final z1(Ljava/lang/String;)V
    .locals 8

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->isFragmentFinishing()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    :goto_0
    return-void

    .line 15
    :cond_1
    new-instance v3, Landroid/os/Bundle;

    .line 16
    .line 17
    invoke-direct {v3}, Landroid/os/Bundle;-><init>()V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/apple/android/music/profiles2/ArtistFragment;->y1()Lcom/apple/android/music/profiles2/ArtistViewModel;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v1}, Lcom/apple/android/music/profiles2/GenericProfileViewModel;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    const/4 v7, 0x0

    .line 29
    if-eqz v1, :cond_2

    .line 30
    .line 31
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    goto :goto_1

    .line 36
    :cond_2
    move-object v1, v7

    .line 37
    :goto_1
    const-string v2, "adamId"

    .line 38
    .line 39
    invoke-virtual {v3, v2, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    invoke-static {p0, v3}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt;->f(Landroidx/fragment/app/o;Landroid/os/Bundle;)V

    .line 43
    .line 44
    .line 45
    invoke-static {p0}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    const/4 v4, 0x0

    .line 50
    const/4 v5, 0x0

    .line 51
    const v2, 0x7f0a0107

    .line 52
    .line 53
    .line 54
    const/16 v6, 0xc

    .line 55
    .line 56
    invoke-static/range {v1 .. v6}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0}, Lcom/apple/android/music/profiles2/ArtistFragment;->x1()Lcom/apple/android/music/common/t0;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    const/4 v1, 0x0

    .line 64
    invoke-virtual {p0, v1, v7}, Lcom/apple/android/music/common/t0;->L(ILcom/apple/android/music/model/CollectionItemView;)Ljava/util/ArrayList;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    invoke-static {v0, v7, p1, p0}, Lcom/apple/android/music/metrics/b;->K(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 69
    .line 70
    .line 71
    return-void
.end method
