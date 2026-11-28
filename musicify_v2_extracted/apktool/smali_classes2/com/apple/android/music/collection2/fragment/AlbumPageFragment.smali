.class public final Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;
.super LYb/i;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$k;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0010\u0002\n\u0002\u0008\u0006\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u001e\u00b2\u0006\u000e\u0010\u0005\u001a\u0004\u0018\u00010\u00048\nX\u008a\u0084\u0002\u00b2\u0006\u0012\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u00068\nX\u008a\u0084\u0002\u00b2\u0006\u000e\u0010\n\u001a\u0004\u0018\u00010\t8\nX\u008a\u0084\u0002\u00b2\u0006\u000e\u0010\u000b\u001a\u0004\u0018\u00010\t8\nX\u008a\u0084\u0002\u00b2\u0006\u000e\u0010\r\u001a\u0004\u0018\u00010\u000c8\nX\u008a\u0084\u0002\u00b2\u0006\u000c\u0010\u000f\u001a\u00020\u000e8\nX\u008a\u0084\u0002\u00b2\u0006\u000c\u0010\u0011\u001a\u00020\u00108\nX\u008a\u0084\u0002\u00b2\u0006\u000c\u0010\u0013\u001a\u00020\u00128\nX\u008a\u0084\u0002\u00b2\u0006\u000c\u0010\u0015\u001a\u00020\u00148\nX\u008a\u0084\u0002\u00b2\u0006\u0018\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00180\u00168\nX\u008a\u0084\u0002\u00b2\u0006\u000c\u0010\u001a\u001a\u00020\u00148\nX\u008a\u0084\u0002\u00b2\u0006\u000c\u0010\u001b\u001a\u00020\u00148\nX\u008a\u0084\u0002\u00b2\u0006\u000e\u0010\u001c\u001a\u00020\u00148\n@\nX\u008a\u008e\u0002\u00b2\u0006\u000c\u0010\u001d\u001a\u00020\u00148\nX\u008a\u0084\u0002"
    }
    d2 = {
        "Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;",
        "LYb/i;",
        "<init>",
        "()V",
        "LA7/a;",
        "footerData",
        "",
        "LC7/a;",
        "sortedViews",
        "Lcom/apple/android/music/mediaapi/models/Album;",
        "album",
        "currentAlbum",
        "",
        "upsellBannerTitle",
        "Lcom/apple/android/music/collection/mediaapi/viewmodel/b;",
        "actionButtonState",
        "LB7/i;",
        "containerState",
        "LN8/q;",
        "currentMetricsProvider",
        "",
        "titleInImage",
        "Lkotlin/Function1;",
        "",
        "",
        "onAudioBadgeClick",
        "isExplicitContentAllowed",
        "isPageSettled",
        "alreadyRevealed",
        "showCompleteAlbumRowVisible",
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
.field public static final synthetic k:I


# instance fields
.field public final a:Landroidx/lifecycle/d0;

.field public final b:Lai/t;

.field public final c:LE7/i;

.field public final d:LE7/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LE7/a<",
            "Lcom/apple/android/music/mediaapi/models/Album;",
            ">;"
        }
    .end annotation
.end field

.field public final e:Lr7/e;

.field public f:LJh/b;

.field public g:Landroid/app/AlertDialog;

.field public final h:Lz0/C0;

.field public final j:Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$l;


# direct methods
.method public constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, LYb/i;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lb7/a;

    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    invoke-direct {v0, p0, v1}, Lb7/a;-><init>(Ljava/lang/Object;I)V

    .line 8
    .line 9
    .line 10
    new-instance v1, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$m;

    .line 11
    .line 12
    invoke-direct {v1, p0}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$m;-><init>(Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;)V

    .line 13
    .line 14
    .line 15
    sget-object v2, Lai/m;->NONE:Lai/m;

    .line 16
    .line 17
    new-instance v3, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$n;

    .line 18
    .line 19
    invoke-direct {v3, v1}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$n;-><init>(Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$m;)V

    .line 20
    .line 21
    .line 22
    invoke-static {v2, v3}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    sget-object v2, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 27
    .line 28
    const-class v3, Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;

    .line 29
    .line 30
    invoke-virtual {v2, v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    new-instance v3, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$o;

    .line 35
    .line 36
    invoke-direct {v3, v1}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$o;-><init>(Lai/k;)V

    .line 37
    .line 38
    .line 39
    new-instance v4, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$p;

    .line 40
    .line 41
    invoke-direct {v4, v1}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$p;-><init>(Lai/k;)V

    .line 42
    .line 43
    .line 44
    invoke-static {p0, v2, v3, v4, v0}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    iput-object v0, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->a:Landroidx/lifecycle/d0;

    .line 49
    .line 50
    new-instance v0, LCk/h0;

    .line 51
    .line 52
    const/4 v1, 0x5

    .line 53
    invoke-direct {v0, p0, v1}, LCk/h0;-><init>(Ljava/lang/Object;I)V

    .line 54
    .line 55
    .line 56
    invoke-static {v0}, Lai/l;->b(Loi/a;)Lai/t;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    iput-object v0, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->b:Lai/t;

    .line 61
    .line 62
    new-instance v0, LE7/i;

    .line 63
    .line 64
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 65
    .line 66
    .line 67
    iput-object v0, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->c:LE7/i;

    .line 68
    .line 69
    new-instance v0, LE7/a;

    .line 70
    .line 71
    new-instance v1, LQ9/f;

    .line 72
    .line 73
    const/4 v2, 0x3

    .line 74
    invoke-direct {v1, p0, v2}, LQ9/f;-><init>(Ljava/lang/Object;I)V

    .line 75
    .line 76
    .line 77
    new-instance v2, LSa/J;

    .line 78
    .line 79
    const/4 v3, 0x1

    .line 80
    invoke-direct {v2, p0, v3}, LSa/J;-><init>(Ljava/lang/Object;I)V

    .line 81
    .line 82
    .line 83
    new-instance v3, LO4/z;

    .line 84
    .line 85
    const/4 v4, 0x4

    .line 86
    invoke-direct {v3, p0, v4}, LO4/z;-><init>(Ljava/lang/Object;I)V

    .line 87
    .line 88
    .line 89
    invoke-direct {v0, v1, v2, v3}, LE7/a;-><init>(LQ9/f;LSa/J;LO4/z;)V

    .line 90
    .line 91
    .line 92
    iput-object v0, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->d:LE7/a;

    .line 93
    .line 94
    new-instance v0, Lr7/e;

    .line 95
    .line 96
    invoke-direct {v0}, LZb/f;-><init>()V

    .line 97
    .line 98
    .line 99
    iput-object v0, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->e:Lr7/e;

    .line 100
    .line 101
    const/4 v0, 0x0

    .line 102
    invoke-static {v0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    iput-object v0, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->h:Lz0/C0;

    .line 107
    .line 108
    new-instance v0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$l;

    .line 109
    .line 110
    invoke-direct {v0, p0}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$l;-><init>(Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;)V

    .line 111
    .line 112
    .line 113
    iput-object v0, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->j:Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$l;

    .line 114
    .line 115
    return-void
.end method


# virtual methods
.method public final A1(Ly7/H;Landroid/view/View;Lcom/apple/android/music/mediaapi/models/Album;)V
    .locals 21

    .line 1
    move-object/from16 v1, p1

    .line 2
    .line 3
    const/4 v2, 0x0

    .line 4
    instance-of v3, v1, Ly7/H$d;

    .line 5
    .line 6
    if-eqz v3, :cond_1

    .line 7
    .line 8
    check-cast v1, Ly7/H$d;

    .line 9
    .line 10
    iget-object v1, v1, Ly7/H$d;->a:LD7/s;

    .line 11
    .line 12
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->y1()Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-virtual {v2, v1}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->trackPositionOf(LD7/s;)Ljava/lang/Integer;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    if-eqz v1, :cond_e

    .line 21
    .line 22
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 23
    .line 24
    .line 25
    move-result v4

    .line 26
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->y1()Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v1, v4}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getItemAtPos(I)Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    if-nez v2, :cond_0

    .line 35
    .line 36
    goto/16 :goto_4

    .line 37
    .line 38
    :cond_0
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    if-eqz p2, :cond_e

    .line 42
    .line 43
    if-eqz p3, :cond_e

    .line 44
    .line 45
    move-object/from16 v3, p0

    .line 46
    .line 47
    invoke-virtual {v3}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->z1()Lo7/E;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-virtual {v3}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 52
    .line 53
    .line 54
    move-result-object v5

    .line 55
    move-object/from16 v3, p2

    .line 56
    .line 57
    move-object/from16 v1, p3

    .line 58
    .line 59
    invoke-virtual/range {v0 .. v5}, Lo7/E;->L0(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)V

    .line 60
    .line 61
    .line 62
    return-void

    .line 63
    :cond_1
    move-object/from16 v3, p0

    .line 64
    .line 65
    move-object/from16 v0, p2

    .line 66
    .line 67
    move-object/from16 v4, p3

    .line 68
    .line 69
    instance-of v5, v1, Ly7/H$b;

    .line 70
    .line 71
    if-eqz v5, :cond_b

    .line 72
    .line 73
    move-object v0, v1

    .line 74
    check-cast v0, Ly7/H$b;

    .line 75
    .line 76
    iget-object v0, v0, Ly7/H$b;->a:Ljava/util/List;

    .line 77
    .line 78
    if-eqz v4, :cond_e

    .line 79
    .line 80
    invoke-virtual {v3}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->y1()Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    invoke-virtual {v1}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->isAddMusicMode()LQj/x0;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    invoke-interface {v1}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    check-cast v1, Ljava/lang/Boolean;

    .line 93
    .line 94
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 95
    .line 96
    .line 97
    move-result v1

    .line 98
    if-eqz v1, :cond_2

    .line 99
    .line 100
    goto/16 :goto_4

    .line 101
    .line 102
    :cond_2
    invoke-virtual {v3}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->y1()Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    invoke-virtual {v1, v0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->tracksOfGroup(Ljava/util/List;)Ljava/util/List;

    .line 107
    .line 108
    .line 109
    move-result-object v1

    .line 110
    invoke-static {v1}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object v5

    .line 114
    check-cast v5, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 115
    .line 116
    if-eqz v5, :cond_3

    .line 117
    .line 118
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v6

    .line 122
    goto :goto_0

    .line 123
    :cond_3
    const/4 v6, 0x0

    .line 124
    :goto_0
    if-eqz v5, :cond_a

    .line 125
    .line 126
    if-nez v6, :cond_4

    .line 127
    .line 128
    goto/16 :goto_3

    .line 129
    .line 130
    :cond_4
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 131
    .line 132
    .line 133
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    invoke-virtual {v3}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->z1()Lo7/E;

    .line 137
    .line 138
    .line 139
    move-result-object v0

    .line 140
    invoke-virtual {v3}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 141
    .line 142
    .line 143
    move-result-object v5

    .line 144
    invoke-virtual {v3}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->y1()Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;

    .line 145
    .line 146
    .line 147
    move-result-object v3

    .line 148
    invoke-virtual {v3}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getLaunchMode()I

    .line 149
    .line 150
    .line 151
    move-result v3

    .line 152
    const/4 v6, 0x1

    .line 153
    if-ne v3, v6, :cond_5

    .line 154
    .line 155
    goto :goto_1

    .line 156
    :cond_5
    move v6, v2

    .line 157
    :goto_1
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 158
    .line 159
    .line 160
    invoke-virtual {v4, v5}, Lcom/apple/android/music/mediaapi/models/Album;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 161
    .line 162
    .line 163
    move-result-object v3

    .line 164
    if-nez v3, :cond_6

    .line 165
    .line 166
    goto/16 :goto_4

    .line 167
    .line 168
    :cond_6
    new-instance v7, Landroid/os/Bundle;

    .line 169
    .line 170
    if-nez v5, :cond_7

    .line 171
    .line 172
    sget-object v5, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 173
    .line 174
    :cond_7
    invoke-direct {v7, v5}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 175
    .line 176
    .line 177
    const-string v5, "adamId"

    .line 178
    .line 179
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object v8

    .line 183
    invoke-virtual {v7, v5, v8}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 184
    .line 185
    .line 186
    const-string v5, "KEY_COLLECTION_ID"

    .line 187
    .line 188
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->catalogId()Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object v8

    .line 192
    invoke-virtual {v7, v5, v8}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 193
    .line 194
    .line 195
    const-wide/16 v8, 0x0

    .line 196
    .line 197
    if-eqz v6, :cond_8

    .line 198
    .line 199
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getPersistentId()J

    .line 200
    .line 201
    .line 202
    move-result-wide v5

    .line 203
    goto :goto_2

    .line 204
    :cond_8
    move-wide v5, v8

    .line 205
    :goto_2
    const-string v10, "medialibrary_pid"

    .line 206
    .line 207
    invoke-virtual {v7, v10, v5, v6}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 208
    .line 209
    .line 210
    invoke-virtual {v7}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 211
    .line 212
    .line 213
    new-instance v11, Lp7/a;

    .line 214
    .line 215
    check-cast v1, Ljava/util/Collection;

    .line 216
    .line 217
    new-array v5, v2, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 218
    .line 219
    invoke-interface {v1, v5}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 220
    .line 221
    .line 222
    move-result-object v1

    .line 223
    check-cast v1, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 224
    .line 225
    invoke-direct {v11, v1, v7, v4}, Lp7/a;-><init>([Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/os/Bundle;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 226
    .line 227
    .line 228
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 229
    .line 230
    .line 231
    move-result-object v15

    .line 232
    const-string v0, "getContext(...)"

    .line 233
    .line 234
    invoke-static {v15, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 235
    .line 236
    .line 237
    sget-object v0, Lcom/apple/android/music/player/L0;->a:Lcom/apple/android/music/player/L0;

    .line 238
    .line 239
    invoke-virtual {v11}, Lp7/a;->getItemCount()I

    .line 240
    .line 241
    .line 242
    move-result v0

    .line 243
    if-nez v0, :cond_9

    .line 244
    .line 245
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 246
    .line 247
    .line 248
    return-void

    .line 249
    :cond_9
    invoke-virtual {v7, v10, v8, v9}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;J)J

    .line 250
    .line 251
    .line 252
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 253
    .line 254
    .line 255
    invoke-virtual {v11, v2}, Lp7/a;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 256
    .line 257
    .line 258
    move-result-object v12

    .line 259
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getRecommendationId()Ljava/lang/String;

    .line 260
    .line 261
    .line 262
    move-result-object v16

    .line 263
    new-array v0, v2, [Landroid/util/Pair;

    .line 264
    .line 265
    new-instance v1, Lcom/apple/android/music/player/K0;

    .line 266
    .line 267
    invoke-direct {v1, v15, v12, v3, v2}, Lcom/apple/android/music/player/K0;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 268
    .line 269
    .line 270
    const/4 v13, 0x0

    .line 271
    const/16 v20, 0x40

    .line 272
    .line 273
    const/4 v14, 0x1

    .line 274
    const/16 v17, 0x0

    .line 275
    .line 276
    move-object/from16 v18, v0

    .line 277
    .line 278
    move-object/from16 v19, v1

    .line 279
    .line 280
    invoke-static/range {v11 .. v20}, Lcom/apple/android/music/player/L0;->y(LZ6/f;Lcom/apple/android/music/model/CollectionItemView;ZZLandroid/content/Context;Ljava/lang/String;Ljava/util/List;[Landroid/util/Pair;Lcom/apple/android/music/player/K0;I)V

    .line 281
    .line 282
    .line 283
    return-void

    .line 284
    :cond_a
    :goto_3
    invoke-static {v0}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 285
    .line 286
    .line 287
    move-result-object v0

    .line 288
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 289
    .line 290
    .line 291
    return-void

    .line 292
    :cond_b
    instance-of v5, v1, Ly7/H$e;

    .line 293
    .line 294
    if-eqz v5, :cond_c

    .line 295
    .line 296
    check-cast v1, Ly7/H$e;

    .line 297
    .line 298
    iget-object v1, v1, Ly7/H$e;->a:LD7/s;

    .line 299
    .line 300
    invoke-virtual {v3, v1, v0, v4}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->B1(LD7/s;Landroid/view/View;Lcom/apple/android/music/mediaapi/models/Album;)V

    .line 301
    .line 302
    .line 303
    return-void

    .line 304
    :cond_c
    instance-of v5, v1, Ly7/H$a;

    .line 305
    .line 306
    if-eqz v5, :cond_d

    .line 307
    .line 308
    check-cast v1, Ly7/H$a;

    .line 309
    .line 310
    iget-object v1, v1, Ly7/H$a;->a:LD7/s;

    .line 311
    .line 312
    invoke-virtual {v3, v1, v0, v4}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->B1(LD7/s;Landroid/view/View;Lcom/apple/android/music/mediaapi/models/Album;)V

    .line 313
    .line 314
    .line 315
    return-void

    .line 316
    :cond_d
    instance-of v0, v1, Ly7/H$c;

    .line 317
    .line 318
    if-eqz v0, :cond_10

    .line 319
    .line 320
    invoke-virtual {v3}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 321
    .line 322
    .line 323
    move-result-object v0

    .line 324
    if-nez v0, :cond_f

    .line 325
    .line 326
    :cond_e
    :goto_4
    return-void

    .line 327
    :cond_f
    const-string v1, "intent_key_filter_by_entity"

    .line 328
    .line 329
    invoke-virtual {v0, v1}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 330
    .line 331
    .line 332
    const-string v1, "launchMode"

    .line 333
    .line 334
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 335
    .line 336
    .line 337
    const-string v1, "intent_key_library_downloaded_music"

    .line 338
    .line 339
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 340
    .line 341
    .line 342
    invoke-virtual {v3}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->y1()Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;

    .line 343
    .line 344
    .line 345
    move-result-object v1

    .line 346
    invoke-virtual {v1, v0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->withArguments(Landroid/os/Bundle;)V

    .line 347
    .line 348
    .line 349
    invoke-virtual {v3}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->y1()Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;

    .line 350
    .line 351
    .line 352
    move-result-object v0

    .line 353
    invoke-virtual {v0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->reloadData()V

    .line 354
    .line 355
    .line 356
    return-void

    .line 357
    :cond_10
    new-instance v0, Lai/n;

    .line 358
    .line 359
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 360
    .line 361
    .line 362
    throw v0
.end method

.method public final B1(LD7/s;Landroid/view/View;Lcom/apple/android/music/mediaapi/models/Album;)V
    .locals 6

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->y1()Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->trackPositionOf(LD7/s;)Ljava/lang/Integer;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result v4

    .line 15
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->y1()Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {p1, v4}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getItemAtPos(I)Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    if-eqz p2, :cond_0

    .line 24
    .line 25
    if-eqz p3, :cond_0

    .line 26
    .line 27
    if-eqz v2, :cond_0

    .line 28
    .line 29
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->z1()Lo7/E;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 34
    .line 35
    .line 36
    move-result-object v5

    .line 37
    move-object v3, p2

    .line 38
    move-object v1, p3

    .line 39
    invoke-virtual/range {v0 .. v5}, Lo7/E;->M0(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)Z

    .line 40
    .line 41
    .line 42
    :cond_0
    return-void
.end method

.method public final C1(Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 9

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isAdded()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    const v0, 0x7f1409a6

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v0}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const-string v1, "getString(...)"

    .line 16
    .line 17
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    if-eqz v2, :cond_1

    .line 25
    .line 26
    sget-object v1, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 27
    .line 28
    new-instance v8, Ljava/util/HashMap;

    .line 29
    .line 30
    invoke-direct {v8}, Ljava/util/HashMap;-><init>()V

    .line 31
    .line 32
    .line 33
    invoke-static {p1}, Lcom/apple/android/music/metrics/b;->q(Lcom/apple/android/music/model/CollectionItemView;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    const-string v3, "kind"

    .line 38
    .line 39
    invoke-virtual {v8, v3, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    sget-object v3, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 43
    .line 44
    sget-object v4, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->SHARE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 45
    .line 46
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v5

    .line 50
    const/4 v6, 0x0

    .line 51
    const/4 v7, 0x0

    .line 52
    invoke-static/range {v2 .. v8}, Lcom/apple/android/music/metrics/b;->t(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)V

    .line 53
    .line 54
    .line 55
    :cond_1
    new-instance v1, Lcom/apple/android/music/common/actionsheet/U;

    .line 56
    .line 57
    invoke-direct {v1}, Lcom/apple/android/music/common/actionsheet/U;-><init>()V

    .line 58
    .line 59
    .line 60
    new-instance v2, Landroid/os/Bundle;

    .line 61
    .line 62
    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 63
    .line 64
    .line 65
    const-string v3, "BUNDLE_KEY_ITEM"

    .line 66
    .line 67
    invoke-virtual {v2, v3, p1}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 68
    .line 69
    .line 70
    const-string p1, "BUNDLE_KEY_TITLE"

    .line 71
    .line 72
    invoke-virtual {v2, p1, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {v1, v2}, Landroidx/fragment/app/o;->setArguments(Landroid/os/Bundle;)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireActivity()Landroidx/fragment/app/t;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    invoke-virtual {p0}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    const-string p1, "ShareSheet"

    .line 87
    .line 88
    invoke-virtual {v1, p0, p1}, Landroidx/fragment/app/DialogFragment;->show(Landroidx/fragment/app/G;Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    return-void
.end method

.method public final PageContent(Lz0/n;I)V
    .locals 55

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    const v2, 0x78b465e3

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v2}, Lz0/n;->P(I)V

    .line 9
    .line 10
    .line 11
    sget-object v2, LRb/n;->i:Lz0/E1;

    .line 12
    .line 13
    invoke-interface {v0, v2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    move-object v10, v2

    .line 18
    check-cast v10, LN8/q;

    .line 19
    .line 20
    invoke-virtual {v1}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->y1()Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-virtual {v2}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getHeaderState()LB7/e;

    .line 25
    .line 26
    .line 27
    move-result-object v11

    .line 28
    iget-object v2, v11, LB7/e;->d:Lz0/C0;

    .line 29
    .line 30
    invoke-virtual {v2}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    check-cast v2, Lm7/f;

    .line 35
    .line 36
    invoke-virtual {v1}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->y1()Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    invoke-virtual {v3}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getFooterData()LQj/x0;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    invoke-static {v3, v0}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 45
    .line 46
    .line 47
    move-result-object v14

    .line 48
    invoke-virtual {v1}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->y1()Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    invoke-virtual {v3}, Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;->getSortedViews()LQj/x0;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    invoke-static {v3, v0}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 57
    .line 58
    .line 59
    move-result-object v15

    .line 60
    invoke-virtual {v1}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->y1()Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    invoke-virtual {v3}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getResult()Landroidx/lifecycle/H;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    invoke-static {v3, v0}, Lcom/apple/android/music/library3/librarypin/j;->g(Landroidx/lifecycle/H;Lz0/n;)Lz0/t0;

    .line 69
    .line 70
    .line 71
    move-result-object v3

    .line 72
    const v4, 0x5e295684

    .line 73
    .line 74
    .line 75
    invoke-interface {v0, v4}, Lz0/n;->P(I)V

    .line 76
    .line 77
    .line 78
    invoke-interface {v0}, Lz0/n;->A()Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v4

    .line 82
    sget-object v5, Lz0/n$a;->a:Lz0/n$a$a;

    .line 83
    .line 84
    if-ne v4, v5, :cond_0

    .line 85
    .line 86
    sget-object v4, Lz0/a1;->a:Lz0/a1;

    .line 87
    .line 88
    new-instance v6, Lb0/u0;

    .line 89
    .line 90
    const/4 v7, 0x1

    .line 91
    invoke-direct {v6, v3, v7}, Lb0/u0;-><init>(Lz0/t0;I)V

    .line 92
    .line 93
    .line 94
    invoke-static {v6, v4}, LC4/f;->g(Loi/a;Lz0/t1;)Lz0/M;

    .line 95
    .line 96
    .line 97
    move-result-object v4

    .line 98
    invoke-interface {v0, v4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    :cond_0
    check-cast v4, Lz0/D1;

    .line 102
    .line 103
    invoke-interface {v0}, Lz0/n;->J()V

    .line 104
    .line 105
    .line 106
    invoke-interface {v4}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v3

    .line 110
    check-cast v3, Lcom/apple/android/music/mediaapi/models/Album;

    .line 111
    .line 112
    const/4 v6, 0x0

    .line 113
    if-eqz v3, :cond_1

    .line 114
    .line 115
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v3

    .line 119
    goto :goto_0

    .line 120
    :cond_1
    move-object v3, v6

    .line 121
    :goto_0
    const/4 v7, 0x0

    .line 122
    const/4 v8, 0x1

    .line 123
    if-eqz v3, :cond_3

    .line 124
    .line 125
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 126
    .line 127
    .line 128
    move-result v3

    .line 129
    if-nez v3, :cond_2

    .line 130
    .line 131
    goto :goto_1

    .line 132
    :cond_2
    move v3, v7

    .line 133
    goto :goto_2

    .line 134
    :cond_3
    :goto_1
    move v3, v8

    .line 135
    :goto_2
    xor-int/2addr v3, v8

    .line 136
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 137
    .line 138
    .line 139
    move-result-object v9

    .line 140
    const v12, 0x5e296d21

    .line 141
    .line 142
    .line 143
    invoke-interface {v0, v12}, Lz0/n;->P(I)V

    .line 144
    .line 145
    .line 146
    invoke-interface {v0, v1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 147
    .line 148
    .line 149
    move-result v12

    .line 150
    invoke-interface {v0, v10}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 151
    .line 152
    .line 153
    move-result v13

    .line 154
    or-int/2addr v12, v13

    .line 155
    invoke-interface {v0}, Lz0/n;->A()Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    move-result-object v13

    .line 159
    if-nez v12, :cond_4

    .line 160
    .line 161
    if-ne v13, v5, :cond_5

    .line 162
    .line 163
    :cond_4
    new-instance v13, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$g;

    .line 164
    .line 165
    invoke-direct {v13, v1, v10, v6}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$g;-><init>(Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;LN8/q;Lkotlin/coroutines/Continuation;)V

    .line 166
    .line 167
    .line 168
    invoke-interface {v0, v13}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 169
    .line 170
    .line 171
    :cond_5
    check-cast v13, Loi/p;

    .line 172
    .line 173
    invoke-interface {v0}, Lz0/n;->J()V

    .line 174
    .line 175
    .line 176
    invoke-static {v9, v13, v0}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 177
    .line 178
    .line 179
    invoke-interface {v4}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    move-result-object v9

    .line 183
    check-cast v9, Lcom/apple/android/music/mediaapi/models/Album;

    .line 184
    .line 185
    invoke-static {v9, v0}, LC4/f;->j(Ljava/lang/Object;Lz0/n;)Lz0/t0;

    .line 186
    .line 187
    .line 188
    move-result-object v9

    .line 189
    const/4 v12, 0x3

    .line 190
    invoke-static {v7, v0, v12}, LU/O;->a(ILz0/n;I)LU/L;

    .line 191
    .line 192
    .line 193
    move-result-object v13

    .line 194
    const v7, 0x5e299021

    .line 195
    .line 196
    .line 197
    invoke-interface {v0, v7}, Lz0/n;->P(I)V

    .line 198
    .line 199
    .line 200
    invoke-interface {v0}, Lz0/n;->A()Ljava/lang/Object;

    .line 201
    .line 202
    .line 203
    move-result-object v7

    .line 204
    if-ne v7, v5, :cond_6

    .line 205
    .line 206
    new-instance v7, LXa/a;

    .line 207
    .line 208
    const/4 v12, 0x1

    .line 209
    invoke-direct {v7, v1, v12, v9}, LXa/a;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 210
    .line 211
    .line 212
    invoke-interface {v0, v7}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 213
    .line 214
    .line 215
    :cond_6
    check-cast v7, Loi/a;

    .line 216
    .line 217
    const v12, 0x5e2999c3

    .line 218
    .line 219
    .line 220
    invoke-static {v0, v12}, LA/b;->c(Lz0/n;I)Ljava/lang/Object;

    .line 221
    .line 222
    .line 223
    move-result-object v12

    .line 224
    if-ne v12, v5, :cond_7

    .line 225
    .line 226
    new-instance v12, LSb/G2;

    .line 227
    .line 228
    const/4 v8, 0x1

    .line 229
    invoke-direct {v12, v1, v8, v9}, LSb/G2;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 230
    .line 231
    .line 232
    invoke-interface {v0, v12}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 233
    .line 234
    .line 235
    :cond_7
    move-object v9, v12

    .line 236
    check-cast v9, Loi/a;

    .line 237
    .line 238
    invoke-interface {v0}, Lz0/n;->J()V

    .line 239
    .line 240
    .line 241
    const-string v8, "scheme"

    .line 242
    .line 243
    invoke-static {v2, v8}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 244
    .line 245
    .line 246
    const v8, 0xf8fdbb6

    .line 247
    .line 248
    .line 249
    invoke-interface {v0, v8}, Lz0/n;->P(I)V

    .line 250
    .line 251
    .line 252
    invoke-static {}, Lcom/apple/android/music/utils/ExtensionsKt;->o()Z

    .line 253
    .line 254
    .line 255
    move-result v8

    .line 256
    const v12, -0x727b113a

    .line 257
    .line 258
    .line 259
    invoke-interface {v0, v12}, Lz0/n;->P(I)V

    .line 260
    .line 261
    .line 262
    invoke-interface {v0, v2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 263
    .line 264
    .line 265
    move-result v12

    .line 266
    invoke-interface {v0, v8}, Lz0/n;->c(Z)Z

    .line 267
    .line 268
    .line 269
    move-result v8

    .line 270
    or-int/2addr v8, v12

    .line 271
    invoke-interface {v0}, Lz0/n;->A()Ljava/lang/Object;

    .line 272
    .line 273
    .line 274
    move-result-object v12

    .line 275
    if-nez v8, :cond_9

    .line 276
    .line 277
    if-ne v12, v5, :cond_8

    .line 278
    .line 279
    goto :goto_3

    .line 280
    :cond_8
    move-object/from16 v33, v2

    .line 281
    .line 282
    move/from16 v26, v3

    .line 283
    .line 284
    move-object/from16 v25, v4

    .line 285
    .line 286
    move-object/from16 v27, v7

    .line 287
    .line 288
    move-object/from16 v29, v9

    .line 289
    .line 290
    move-object/from16 v28, v10

    .line 291
    .line 292
    move-object/from16 v32, v13

    .line 293
    .line 294
    move-object/from16 v30, v14

    .line 295
    .line 296
    move-object/from16 v31, v15

    .line 297
    .line 298
    goto/16 :goto_4

    .line 299
    .line 300
    :cond_9
    :goto_3
    new-instance v16, LRb/d;

    .line 301
    .line 302
    invoke-virtual {v2}, Lm7/c;->d()Z

    .line 303
    .line 304
    .line 305
    move-result v17

    .line 306
    invoke-virtual {v2}, Lm7/f;->b()I

    .line 307
    .line 308
    .line 309
    move-result v8

    .line 310
    invoke-static {v8}, LF3/m;->c(I)J

    .line 311
    .line 312
    .line 313
    move-result-wide v18

    .line 314
    invoke-virtual {v2}, Lm7/c;->a()Lm7/d;

    .line 315
    .line 316
    .line 317
    move-result-object v20

    .line 318
    invoke-virtual {v2}, Lm7/c;->c()Lm7/d$a;

    .line 319
    .line 320
    .line 321
    move-result-object v21

    .line 322
    iget v8, v2, Lm7/f;->j:I

    .line 323
    .line 324
    invoke-static {v8}, LF3/m;->c(I)J

    .line 325
    .line 326
    .line 327
    move-result-wide v22

    .line 328
    invoke-virtual {v2}, Lm7/c;->a()Lm7/d;

    .line 329
    .line 330
    .line 331
    move-result-object v8

    .line 332
    invoke-virtual {v2}, Lm7/c;->c()Lm7/d$a;

    .line 333
    .line 334
    .line 335
    move-result-object v12

    .line 336
    iget v6, v8, Lm7/d;->a:I

    .line 337
    .line 338
    move/from16 v26, v3

    .line 339
    .line 340
    move-object/from16 v25, v4

    .line 341
    .line 342
    invoke-static {v6}, LF3/m;->c(I)J

    .line 343
    .line 344
    .line 345
    move-result-wide v3

    .line 346
    iget v6, v12, Lm7/d$a;->b:I

    .line 347
    .line 348
    move/from16 v24, v6

    .line 349
    .line 350
    move-object/from16 v27, v7

    .line 351
    .line 352
    invoke-static/range {v24 .. v24}, LF3/m;->c(I)J

    .line 353
    .line 354
    .line 355
    move-result-wide v6

    .line 356
    move-object/from16 v29, v9

    .line 357
    .line 358
    move-object/from16 v28, v10

    .line 359
    .line 360
    invoke-static/range {v24 .. v24}, LF3/m;->c(I)J

    .line 361
    .line 362
    .line 363
    move-result-wide v9

    .line 364
    move-object/from16 v30, v14

    .line 365
    .line 366
    iget v14, v12, Lm7/d$a;->c:I

    .line 367
    .line 368
    move/from16 v32, v14

    .line 369
    .line 370
    move-object/from16 v31, v15

    .line 371
    .line 372
    invoke-static/range {v32 .. v32}, LF3/m;->c(I)J

    .line 373
    .line 374
    .line 375
    move-result-wide v14

    .line 376
    move-object/from16 v33, v2

    .line 377
    .line 378
    invoke-static/range {v32 .. v32}, LF3/m;->c(I)J

    .line 379
    .line 380
    .line 381
    move-result-wide v1

    .line 382
    invoke-virtual/range {v33 .. v33}, Lm7/f;->b()I

    .line 383
    .line 384
    .line 385
    move-result v32

    .line 386
    invoke-static/range {v32 .. v32}, LF3/m;->c(I)J

    .line 387
    .line 388
    .line 389
    move-result-wide v35

    .line 390
    move-object/from16 v32, v13

    .line 391
    .line 392
    iget v13, v12, Lm7/d$a;->d:I

    .line 393
    .line 394
    invoke-static {v13}, LF3/m;->c(I)J

    .line 395
    .line 396
    .line 397
    move-result-wide v37

    .line 398
    iget v13, v12, Lm7/d$a;->e:I

    .line 399
    .line 400
    invoke-static {v13}, LF3/m;->c(I)J

    .line 401
    .line 402
    .line 403
    move-result-wide v39

    .line 404
    iget v12, v12, Lm7/d$a;->j:I

    .line 405
    .line 406
    invoke-static {v12}, LF3/m;->c(I)J

    .line 407
    .line 408
    .line 409
    move-result-wide v50

    .line 410
    new-instance v41, LSb/z5;

    .line 411
    .line 412
    new-instance v12, Lbc/s;

    .line 413
    .line 414
    invoke-direct {v12, v3, v4, v14, v15}, Lbc/s;-><init>(JJ)V

    .line 415
    .line 416
    .line 417
    new-instance v3, Lbc/s;

    .line 418
    .line 419
    invoke-direct {v3, v6, v7, v14, v15}, Lbc/s;-><init>(JJ)V

    .line 420
    .line 421
    .line 422
    new-instance v4, Lbc/s;

    .line 423
    .line 424
    invoke-direct {v4, v9, v10, v1, v2}, Lbc/s;-><init>(JJ)V

    .line 425
    .line 426
    .line 427
    new-instance v13, Lbc/s;

    .line 428
    .line 429
    invoke-direct {v13, v6, v7, v14, v15}, Lbc/s;-><init>(JJ)V

    .line 430
    .line 431
    .line 432
    new-instance v6, Lbc/s;

    .line 433
    .line 434
    invoke-direct {v6, v9, v10, v1, v2}, Lbc/s;-><init>(JJ)V

    .line 435
    .line 436
    .line 437
    new-instance v7, Lbc/s;

    .line 438
    .line 439
    invoke-direct {v7, v9, v10, v1, v2}, Lbc/s;-><init>(JJ)V

    .line 440
    .line 441
    .line 442
    new-instance v1, Lbc/s;

    .line 443
    .line 444
    invoke-static/range {v24 .. v24}, LF3/m;->c(I)J

    .line 445
    .line 446
    .line 447
    move-result-wide v9

    .line 448
    invoke-direct {v1, v9, v10, v14, v15}, Lbc/s;-><init>(JJ)V

    .line 449
    .line 450
    .line 451
    new-instance v49, Lbc/y;

    .line 452
    .line 453
    move-object/from16 v34, v49

    .line 454
    .line 455
    invoke-direct/range {v34 .. v40}, Lbc/y;-><init>(JJJ)V

    .line 456
    .line 457
    .line 458
    iget v2, v8, Lm7/d;->h:I

    .line 459
    .line 460
    invoke-static {v2}, LF3/m;->c(I)J

    .line 461
    .line 462
    .line 463
    move-result-wide v52

    .line 464
    move-object/from16 v48, v1

    .line 465
    .line 466
    move-object/from16 v43, v3

    .line 467
    .line 468
    move-object/from16 v44, v4

    .line 469
    .line 470
    move-object/from16 v46, v6

    .line 471
    .line 472
    move-object/from16 v47, v7

    .line 473
    .line 474
    move-object/from16 v42, v12

    .line 475
    .line 476
    move-object/from16 v45, v13

    .line 477
    .line 478
    invoke-direct/range {v41 .. v53}, LSb/z5;-><init>(Lbc/s;Lbc/s;Lbc/s;Lbc/s;Lbc/s;Lbc/s;Lbc/s;Lbc/y;JJ)V

    .line 479
    .line 480
    .line 481
    move-object/from16 v24, v41

    .line 482
    .line 483
    invoke-direct/range {v16 .. v24}, LRb/d;-><init>(ZJLm7/d;Lm7/d$a;JLSb/z5;)V

    .line 484
    .line 485
    .line 486
    move-object/from16 v12, v16

    .line 487
    .line 488
    invoke-interface {v0, v12}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 489
    .line 490
    .line 491
    :goto_4
    move-object v3, v12

    .line 492
    check-cast v3, LRb/d;

    .line 493
    .line 494
    invoke-interface {v0}, Lz0/n;->J()V

    .line 495
    .line 496
    .line 497
    invoke-interface {v0}, Lz0/n;->J()V

    .line 498
    .line 499
    .line 500
    invoke-static {v0}, LGj/f;->m(Lz0/n;)Lmh/w;

    .line 501
    .line 502
    .line 503
    move-result-object v2

    .line 504
    const v1, 0x5e29b3d7

    .line 505
    .line 506
    .line 507
    invoke-interface {v0, v1}, Lz0/n;->P(I)V

    .line 508
    .line 509
    .line 510
    move-object/from16 v1, p0

    .line 511
    .line 512
    invoke-interface {v0, v1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 513
    .line 514
    .line 515
    move-result v4

    .line 516
    move-object/from16 v6, v33

    .line 517
    .line 518
    invoke-interface {v0, v6}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 519
    .line 520
    .line 521
    move-result v7

    .line 522
    or-int/2addr v4, v7

    .line 523
    invoke-interface {v0}, Lz0/n;->A()Ljava/lang/Object;

    .line 524
    .line 525
    .line 526
    move-result-object v7

    .line 527
    if-nez v4, :cond_a

    .line 528
    .line 529
    if-ne v7, v5, :cond_b

    .line 530
    .line 531
    :cond_a
    new-instance v7, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$h;

    .line 532
    .line 533
    const/4 v4, 0x0

    .line 534
    invoke-direct {v7, v1, v6, v4}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$h;-><init>(Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;Lm7/f;Lkotlin/coroutines/Continuation;)V

    .line 535
    .line 536
    .line 537
    invoke-interface {v0, v7}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 538
    .line 539
    .line 540
    :cond_b
    check-cast v7, Loi/p;

    .line 541
    .line 542
    invoke-interface {v0}, Lz0/n;->J()V

    .line 543
    .line 544
    .line 545
    invoke-static {v6, v7, v0}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 546
    .line 547
    .line 548
    iget-object v4, v11, LB7/e;->b:Lz0/C0;

    .line 549
    .line 550
    invoke-virtual {v4}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 551
    .line 552
    .line 553
    move-result-object v4

    .line 554
    check-cast v4, Ljava/lang/Boolean;

    .line 555
    .line 556
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 557
    .line 558
    .line 559
    move-result v4

    .line 560
    const-string v6, "lazyListState"

    .line 561
    .line 562
    move-object/from16 v13, v32

    .line 563
    .line 564
    invoke-static {v13, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 565
    .line 566
    .line 567
    const v6, -0x7cdcb618

    .line 568
    .line 569
    .line 570
    invoke-interface {v0, v6}, Lz0/n;->P(I)V

    .line 571
    .line 572
    .line 573
    const v6, 0xd99bf23

    .line 574
    .line 575
    .line 576
    invoke-interface {v0, v6}, Lz0/n;->P(I)V

    .line 577
    .line 578
    .line 579
    invoke-interface {v0, v13}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 580
    .line 581
    .line 582
    move-result v6

    .line 583
    invoke-interface {v0, v4}, Lz0/n;->c(Z)Z

    .line 584
    .line 585
    .line 586
    move-result v7

    .line 587
    or-int/2addr v6, v7

    .line 588
    invoke-interface {v0}, Lz0/n;->A()Ljava/lang/Object;

    .line 589
    .line 590
    .line 591
    move-result-object v7

    .line 592
    if-nez v6, :cond_c

    .line 593
    .line 594
    if-ne v7, v5, :cond_d

    .line 595
    .line 596
    :cond_c
    new-instance v7, Lt7/e;

    .line 597
    .line 598
    invoke-direct {v7, v13, v4}, Lt7/e;-><init>(LU/L;Z)V

    .line 599
    .line 600
    .line 601
    invoke-interface {v0, v7}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 602
    .line 603
    .line 604
    :cond_d
    move-object v12, v7

    .line 605
    check-cast v12, Lt7/e;

    .line 606
    .line 607
    invoke-interface {v0}, Lz0/n;->J()V

    .line 608
    .line 609
    .line 610
    invoke-interface {v0}, Lz0/n;->J()V

    .line 611
    .line 612
    .line 613
    invoke-static {v0}, LRb/I;->a(Lz0/n;)Z

    .line 614
    .line 615
    .line 616
    move-result v6

    .line 617
    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 618
    .line 619
    .line 620
    move-result-object v7

    .line 621
    const v8, 0x5e29d78f

    .line 622
    .line 623
    .line 624
    invoke-interface {v0, v8}, Lz0/n;->P(I)V

    .line 625
    .line 626
    .line 627
    invoke-interface {v0, v1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 628
    .line 629
    .line 630
    move-result v8

    .line 631
    invoke-interface {v0, v6}, Lz0/n;->c(Z)Z

    .line 632
    .line 633
    .line 634
    move-result v9

    .line 635
    or-int/2addr v8, v9

    .line 636
    invoke-interface {v0}, Lz0/n;->A()Ljava/lang/Object;

    .line 637
    .line 638
    .line 639
    move-result-object v9

    .line 640
    if-nez v8, :cond_e

    .line 641
    .line 642
    if-ne v9, v5, :cond_f

    .line 643
    .line 644
    :cond_e
    new-instance v9, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$i;

    .line 645
    .line 646
    const/4 v8, 0x0

    .line 647
    invoke-direct {v9, v1, v6, v8}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$i;-><init>(Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;ZLkotlin/coroutines/Continuation;)V

    .line 648
    .line 649
    .line 650
    invoke-interface {v0, v9}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 651
    .line 652
    .line 653
    :cond_f
    check-cast v9, Loi/p;

    .line 654
    .line 655
    invoke-interface {v0}, Lz0/n;->J()V

    .line 656
    .line 657
    .line 658
    invoke-static {v7, v9, v0}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 659
    .line 660
    .line 661
    if-eqz v4, :cond_10

    .line 662
    .line 663
    if-nez v6, :cond_10

    .line 664
    .line 665
    sget-object v4, Ls7/a;->Overlay:Ls7/a;

    .line 666
    .line 667
    goto :goto_5

    .line 668
    :cond_10
    invoke-virtual {v1}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->y1()Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;

    .line 669
    .line 670
    .line 671
    move-result-object v4

    .line 672
    invoke-virtual {v4}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getAppBarLayoutStyle()Ls7/a;

    .line 673
    .line 674
    .line 675
    move-result-object v4

    .line 676
    :goto_5
    invoke-interface/range {v25 .. v25}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 677
    .line 678
    .line 679
    move-result-object v6

    .line 680
    check-cast v6, Lcom/apple/android/music/mediaapi/models/Album;

    .line 681
    .line 682
    const v7, 0x5e29f92c

    .line 683
    .line 684
    .line 685
    invoke-interface {v0, v7}, Lz0/n;->P(I)V

    .line 686
    .line 687
    .line 688
    invoke-interface {v0, v6}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 689
    .line 690
    .line 691
    move-result v6

    .line 692
    invoke-interface {v0}, Lz0/n;->A()Ljava/lang/Object;

    .line 693
    .line 694
    .line 695
    move-result-object v7

    .line 696
    if-nez v6, :cond_11

    .line 697
    .line 698
    if-ne v7, v5, :cond_12

    .line 699
    .line 700
    :cond_11
    invoke-virtual {v1}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->y1()Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;

    .line 701
    .line 702
    .line 703
    move-result-object v6

    .line 704
    invoke-virtual {v6}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getClassicalHelper()Lk7/d;

    .line 705
    .line 706
    .line 707
    move-result-object v6

    .line 708
    invoke-interface/range {v25 .. v25}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 709
    .line 710
    .line 711
    move-result-object v7

    .line 712
    check-cast v7, Lcom/apple/android/music/mediaapi/models/Album;

    .line 713
    .line 714
    invoke-interface {v6, v7}, Lk7/d;->c(Lcom/apple/android/music/mediaapi/models/Album;)Ljava/lang/String;

    .line 715
    .line 716
    .line 717
    move-result-object v7

    .line 718
    invoke-interface {v0, v7}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 719
    .line 720
    .line 721
    :cond_12
    move-object v6, v7

    .line 722
    check-cast v6, Ljava/lang/String;

    .line 723
    .line 724
    invoke-interface {v0}, Lz0/n;->J()V

    .line 725
    .line 726
    .line 727
    const v7, 0x5e2a0ca6

    .line 728
    .line 729
    .line 730
    invoke-interface {v0, v7}, Lz0/n;->P(I)V

    .line 731
    .line 732
    .line 733
    invoke-interface {v0, v1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 734
    .line 735
    .line 736
    move-result v7

    .line 737
    invoke-interface {v0}, Lz0/n;->A()Ljava/lang/Object;

    .line 738
    .line 739
    .line 740
    move-result-object v8

    .line 741
    if-nez v7, :cond_13

    .line 742
    .line 743
    if-ne v8, v5, :cond_14

    .line 744
    .line 745
    :cond_13
    new-instance v8, LCk/d0;

    .line 746
    .line 747
    const/4 v7, 0x4

    .line 748
    invoke-direct {v8, v1, v7}, LCk/d0;-><init>(Ljava/lang/Object;I)V

    .line 749
    .line 750
    .line 751
    invoke-interface {v0, v8}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 752
    .line 753
    .line 754
    :cond_14
    check-cast v8, Loi/a;

    .line 755
    .line 756
    invoke-interface {v0}, Lz0/n;->J()V

    .line 757
    .line 758
    .line 759
    const-string v7, "isOwed"

    .line 760
    .line 761
    invoke-static {v8, v7}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 762
    .line 763
    .line 764
    const v7, -0x2deb7e41

    .line 765
    .line 766
    .line 767
    invoke-interface {v0, v7}, Lz0/n;->P(I)V

    .line 768
    .line 769
    .line 770
    const v7, -0x7845a551

    .line 771
    .line 772
    .line 773
    invoke-interface {v0, v7}, Lz0/n;->P(I)V

    .line 774
    .line 775
    .line 776
    invoke-interface {v0}, Lz0/n;->A()Ljava/lang/Object;

    .line 777
    .line 778
    .line 779
    move-result-object v7

    .line 780
    if-ne v7, v5, :cond_15

    .line 781
    .line 782
    new-instance v7, Lk7/g;

    .line 783
    .line 784
    invoke-interface {v8}, Loi/a;->invoke()Ljava/lang/Object;

    .line 785
    .line 786
    .line 787
    move-result-object v5

    .line 788
    check-cast v5, Ljava/lang/Boolean;

    .line 789
    .line 790
    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 791
    .line 792
    .line 793
    move-result v5

    .line 794
    invoke-direct {v7, v5}, Lk7/g;-><init>(Z)V

    .line 795
    .line 796
    .line 797
    invoke-interface {v0, v7}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 798
    .line 799
    .line 800
    :cond_15
    move-object v8, v7

    .line 801
    check-cast v8, Lk7/g;

    .line 802
    .line 803
    invoke-interface {v0}, Lz0/n;->J()V

    .line 804
    .line 805
    .line 806
    invoke-interface {v0}, Lz0/n;->J()V

    .line 807
    .line 808
    .line 809
    sget-object v5, LRb/n;->l:Lz0/E1;

    .line 810
    .line 811
    invoke-virtual {v5, v3}, Lz0/E1;->b(Ljava/lang/Object;)Lz0/P0;

    .line 812
    .line 813
    .line 814
    move-result-object v5

    .line 815
    sget-object v7, LRb/n;->h:Lz0/E1;

    .line 816
    .line 817
    iget-object v9, v1, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->e:Lr7/e;

    .line 818
    .line 819
    invoke-virtual {v7, v9}, Lz0/E1;->b(Ljava/lang/Object;)Lz0/P0;

    .line 820
    .line 821
    .line 822
    move-result-object v7

    .line 823
    sget-object v9, LRb/n;->n:Lz0/E1;

    .line 824
    .line 825
    iget-object v10, v12, Lt7/e;->b:LSa/p;

    .line 826
    .line 827
    invoke-virtual {v9, v10}, Lz0/E1;->b(Ljava/lang/Object;)Lz0/P0;

    .line 828
    .line 829
    .line 830
    move-result-object v9

    .line 831
    filled-new-array {v5, v7, v9}, [Lz0/P0;

    .line 832
    .line 833
    .line 834
    move-result-object v5

    .line 835
    new-instance v0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$j;

    .line 836
    .line 837
    move-object/from16 v54, v5

    .line 838
    .line 839
    move/from16 v5, v26

    .line 840
    .line 841
    move-object/from16 v7, v27

    .line 842
    .line 843
    move-object/from16 v10, v28

    .line 844
    .line 845
    move-object/from16 v9, v29

    .line 846
    .line 847
    move-object/from16 v14, v30

    .line 848
    .line 849
    move-object/from16 v15, v31

    .line 850
    .line 851
    invoke-direct/range {v0 .. v15}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$j;-><init>(Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;Lmh/w;LRb/d;Ls7/a;ZLjava/lang/String;Loi/a;Lk7/g;Loi/a;LN8/q;LB7/e;Lt7/e;LU/L;Lz0/t0;Lz0/t0;)V

    .line 852
    .line 853
    .line 854
    const v1, -0x54ce26dd

    .line 855
    .line 856
    .line 857
    move-object/from16 v2, p1

    .line 858
    .line 859
    const/4 v3, 0x1

    .line 860
    invoke-static {v1, v3, v0, v2}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 861
    .line 862
    .line 863
    move-result-object v0

    .line 864
    const/16 v1, 0x38

    .line 865
    .line 866
    move-object/from16 v3, v54

    .line 867
    .line 868
    invoke-static {v3, v0, v2, v1}, Lz0/F;->b([Lz0/P0;Loi/p;Lz0/n;I)V

    .line 869
    .line 870
    .line 871
    invoke-interface {v2}, Lz0/n;->J()V

    .line 872
    .line 873
    .line 874
    return-void
.end method

.method public final getLockupFactory()LZb/g;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->e:Lr7/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMetricPageId()Ljava/lang/String;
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
    const-string v1, "launchMode"

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/4 v1, 0x1

    .line 14
    if-ne v0, v1, :cond_0

    .line 15
    .line 16
    const-string p0, "LibraryAlbum"

    .line 17
    .line 18
    return-object p0

    .line 19
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    if-eqz p0, :cond_1

    .line 24
    .line 25
    const-string v0, "adamId"

    .line 26
    .line 27
    invoke-virtual {p0, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    return-object p0

    .line 32
    :cond_1
    const/4 p0, 0x0

    .line 33
    return-object p0
.end method

.method public final getMetricPageType()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "Album"

    .line 2
    .line 3
    return-object p0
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

.method public final isMetricImpressionEnabled()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->y1()Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {p1, v0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->withArguments(Landroid/os/Bundle;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->y1()Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->isAddMusicMode()Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    invoke-virtual {p1, v0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->setAddMusicMode(Z)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->y1()Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->startLibraryStateMachine()V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public final onDestroy()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->f:LJh/b;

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
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onDestroy()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final onDestroyView()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->d:LE7/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, Lia/a;->f(Lia/a$a;)V

    .line 7
    .line 8
    .line 9
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget-object v1, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->j:Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$l;

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Llh/b;->e(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0, v1}, Llh/b;->l(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->g:Landroid/app/AlertDialog;

    .line 29
    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    invoke-virtual {v0}, Landroid/app/Dialog;->dismiss()V

    .line 33
    .line 34
    .line 35
    :cond_1
    const/4 v0, 0x0

    .line 36
    iput-object v0, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->g:Landroid/app/AlertDialog;

    .line 37
    .line 38
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onDestroyView()V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public final onNetworkConnectionStateChangeEvent()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onNetworkConnectionStateChangeEvent()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->y1()Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->onNetworkConnectionChanged()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final onResume()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onResume()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->y1()Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->onNetworkConnectionChanged()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final onSubscriptionStatusUpdateEvent(LI7/b;)V
    .locals 1

    .line 1
    const-string v0, "e"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onSubscriptionStatusUpdateEvent(LI7/b;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p1}, LI7/b;->b()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {p1}, LI7/b;->c()Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-eqz p1, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isAdded()Z

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    if-eqz p1, :cond_0

    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->y1()Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {p1}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->clearUpsellBanner()V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->y1()Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->reloadData()V

    .line 39
    .line 40
    .line 41
    :cond_0
    return-void
.end method

.method public final onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 2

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
    iget-object p1, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->d:LE7/a;

    .line 10
    .line 11
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    invoke-static {p1}, Lia/a;->a(Lia/a$a;)V

    .line 15
    .line 16
    .line 17
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    iget-object p2, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->j:Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$l;

    .line 22
    .line 23
    invoke-virtual {p1, p2}, Llh/b;->e(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-nez p1, :cond_0

    .line 28
    .line 29
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    const/4 v0, 0x1

    .line 34
    const/4 v1, 0x0

    .line 35
    invoke-virtual {p1, v1, p2, v0}, Llh/b;->j(ILjava/lang/Object;Z)V

    .line 36
    .line 37
    .line 38
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->y1()Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-virtual {p1}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getErrorLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 47
    .line 48
    .line 49
    move-result-object p2

    .line 50
    new-instance v0, LM0/s;

    .line 51
    .line 52
    const/4 v1, 0x6

    .line 53
    invoke-direct {v0, p0, v1}, LM0/s;-><init>(Ljava/lang/Object;I)V

    .line 54
    .line 55
    .line 56
    new-instance v1, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$sam$androidx_lifecycle_Observer$0;

    .line 57
    .line 58
    invoke-direct {v1, v0}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p1, p2, v1}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->y1()Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    invoke-virtual {p1}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getResult()Landroidx/lifecycle/H;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 73
    .line 74
    .line 75
    move-result-object p2

    .line 76
    new-instance v0, LY9/i;

    .line 77
    .line 78
    const/4 v1, 0x4

    .line 79
    invoke-direct {v0, p0, v1}, LY9/i;-><init>(Ljava/lang/Object;I)V

    .line 80
    .line 81
    .line 82
    new-instance p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$sam$androidx_lifecycle_Observer$0;

    .line 83
    .line 84
    invoke-direct {p0, v0}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p1, p2, p0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 88
    .line 89
    .line 90
    return-void
.end method

.method public final t1(LN8/d;Lcom/apple/android/music/mediaapi/models/Album;Lz0/n;I)V
    .locals 9

    .line 1
    const v1, 0x3f342753

    .line 2
    .line 3
    .line 4
    invoke-interface {p3, v1}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object v6

    .line 8
    invoke-virtual {v6, p1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    const/4 v1, 0x4

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v1, 0x2

    .line 17
    :goto_0
    or-int/2addr v1, p4

    .line 18
    invoke-virtual {v6, p2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    if-eqz v2, :cond_1

    .line 23
    .line 24
    const/16 v2, 0x20

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_1
    const/16 v2, 0x10

    .line 28
    .line 29
    :goto_1
    or-int/2addr v1, v2

    .line 30
    and-int/lit8 v2, v1, 0x13

    .line 31
    .line 32
    const/16 v3, 0x12

    .line 33
    .line 34
    if-ne v2, v3, :cond_3

    .line 35
    .line 36
    invoke-virtual {v6}, Lz0/q;->j()Z

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    if-nez v2, :cond_2

    .line 41
    .line 42
    goto :goto_2

    .line 43
    :cond_2
    invoke-virtual {v6}, Lz0/q;->I()V

    .line 44
    .line 45
    .line 46
    goto :goto_3

    .line 47
    :cond_3
    :goto_2
    if-eqz p2, :cond_9

    .line 48
    .line 49
    move v2, v1

    .line 50
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    if-nez v1, :cond_4

    .line 55
    .line 56
    goto :goto_4

    .line 57
    :cond_4
    const v3, -0xf53ef9f

    .line 58
    .line 59
    .line 60
    invoke-virtual {v6, v3}, Lz0/q;->P(I)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v6, p2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v3

    .line 67
    invoke-virtual {v6}, Lz0/q;->A()Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v4

    .line 71
    sget-object v5, Lz0/n$a;->a:Lz0/n$a$a;

    .line 72
    .line 73
    if-nez v3, :cond_5

    .line 74
    .line 75
    if-ne v4, v5, :cond_6

    .line 76
    .line 77
    :cond_5
    new-instance v4, LBa/M;

    .line 78
    .line 79
    const/4 v3, 0x4

    .line 80
    invoke-direct {v4, p2, v3}, LBa/M;-><init>(Ljava/lang/Object;I)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v6, v4}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    :cond_6
    move-object v3, v4

    .line 87
    check-cast v3, Loi/a;

    .line 88
    .line 89
    const/4 v4, 0x0

    .line 90
    invoke-virtual {v6, v4}, Lz0/q;->Y(Z)V

    .line 91
    .line 92
    .line 93
    const v7, -0xf53e59c

    .line 94
    .line 95
    .line 96
    invoke-virtual {v6, v7}, Lz0/q;->P(I)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {v6, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    move-result v7

    .line 103
    invoke-virtual {v6, p2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    move-result v8

    .line 107
    or-int/2addr v7, v8

    .line 108
    invoke-virtual {v6, p1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    move-result v8

    .line 112
    or-int/2addr v7, v8

    .line 113
    invoke-virtual {v6}, Lz0/q;->A()Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object v8

    .line 117
    if-nez v7, :cond_7

    .line 118
    .line 119
    if-ne v8, v5, :cond_8

    .line 120
    .line 121
    :cond_7
    new-instance v8, LSb/r4;

    .line 122
    .line 123
    const/4 v5, 0x1

    .line 124
    invoke-direct {v8, v1, p2, p1, v5}, LSb/r4;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {v6, v8}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 128
    .line 129
    .line 130
    :cond_8
    check-cast v8, Loi/a;

    .line 131
    .line 132
    invoke-virtual {v6, v4}, Lz0/q;->Y(Z)V

    .line 133
    .line 134
    .line 135
    and-int/lit8 v2, v2, 0xe

    .line 136
    .line 137
    or-int/lit16 v7, v2, 0x180

    .line 138
    .line 139
    const/4 v2, 0x0

    .line 140
    const/4 v5, 0x0

    .line 141
    move-object v4, v8

    .line 142
    const/16 v8, 0x20

    .line 143
    .line 144
    move-object v0, p1

    .line 145
    invoke-static/range {v0 .. v8}, LG/b;->b(LN8/d;Ljava/lang/String;Ljava/lang/Object;Loi/a;Loi/a;Loi/a;Lz0/n;II)V

    .line 146
    .line 147
    .line 148
    :goto_3
    invoke-virtual {v6}, Lz0/q;->a0()Lz0/S0;

    .line 149
    .line 150
    .line 151
    move-result-object v1

    .line 152
    if-eqz v1, :cond_a

    .line 153
    .line 154
    new-instance v2, Lcom/apple/android/music/collection2/fragment/f;

    .line 155
    .line 156
    invoke-direct {v2, p0, p1, p2, p4}, Lcom/apple/android/music/collection2/fragment/f;-><init>(Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;LN8/d;Lcom/apple/android/music/mediaapi/models/Album;I)V

    .line 157
    .line 158
    .line 159
    iput-object v2, v1, Lz0/S0;->d:Loi/p;

    .line 160
    .line 161
    return-void

    .line 162
    :cond_9
    :goto_4
    invoke-virtual {v6}, Lz0/q;->a0()Lz0/S0;

    .line 163
    .line 164
    .line 165
    move-result-object v6

    .line 166
    if-eqz v6, :cond_a

    .line 167
    .line 168
    new-instance v0, Lcom/apple/android/music/collection2/fragment/e;

    .line 169
    .line 170
    const/4 v5, 0x0

    .line 171
    move-object v1, p0

    .line 172
    move-object v2, p1

    .line 173
    move-object v3, p2

    .line 174
    move v4, p4

    .line 175
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/collection2/fragment/e;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;II)V

    .line 176
    .line 177
    .line 178
    iput-object v0, v6, Lz0/S0;->d:Loi/p;

    .line 179
    .line 180
    :cond_a
    return-void
.end method

.method public final u1(Lt7/e;Lz0/n;I)V
    .locals 5

    .line 1
    const v0, -0x107da603

    .line 2
    .line 3
    .line 4
    invoke-interface {p2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object p2

    .line 8
    and-int/lit8 v0, p3, 0x6

    .line 9
    .line 10
    const/4 v1, 0x4

    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    invoke-virtual {p2, p1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    move v0, v1

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v0, 0x2

    .line 22
    :goto_0
    or-int/2addr v0, p3

    .line 23
    goto :goto_1

    .line 24
    :cond_1
    move v0, p3

    .line 25
    :goto_1
    and-int/lit8 v2, p3, 0x30

    .line 26
    .line 27
    if-nez v2, :cond_3

    .line 28
    .line 29
    invoke-virtual {p2, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-eqz v2, :cond_2

    .line 34
    .line 35
    const/16 v2, 0x20

    .line 36
    .line 37
    goto :goto_2

    .line 38
    :cond_2
    const/16 v2, 0x10

    .line 39
    .line 40
    :goto_2
    or-int/2addr v0, v2

    .line 41
    :cond_3
    and-int/lit8 v2, v0, 0x13

    .line 42
    .line 43
    const/16 v3, 0x12

    .line 44
    .line 45
    if-ne v2, v3, :cond_5

    .line 46
    .line 47
    invoke-virtual {p2}, Lz0/q;->j()Z

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    if-nez v2, :cond_4

    .line 52
    .line 53
    goto :goto_3

    .line 54
    :cond_4
    invoke-virtual {p2}, Lz0/q;->I()V

    .line 55
    .line 56
    .line 57
    goto :goto_5

    .line 58
    :cond_5
    :goto_3
    iget-object v2, p1, Lt7/e;->c:Lz0/M;

    .line 59
    .line 60
    invoke-virtual {v2}, Lz0/M;->getValue()Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    check-cast v2, Ljava/lang/Boolean;

    .line 65
    .line 66
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 67
    .line 68
    .line 69
    const v3, 0x70a48633

    .line 70
    .line 71
    .line 72
    invoke-virtual {p2, v3}, Lz0/q;->P(I)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {p2, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result v3

    .line 79
    and-int/lit8 v0, v0, 0xe

    .line 80
    .line 81
    const/4 v4, 0x0

    .line 82
    if-ne v0, v1, :cond_6

    .line 83
    .line 84
    const/4 v0, 0x1

    .line 85
    goto :goto_4

    .line 86
    :cond_6
    move v0, v4

    .line 87
    :goto_4
    or-int/2addr v0, v3

    .line 88
    invoke-virtual {p2}, Lz0/q;->A()Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    if-nez v0, :cond_7

    .line 93
    .line 94
    sget-object v0, Lz0/n$a;->a:Lz0/n$a$a;

    .line 95
    .line 96
    if-ne v1, v0, :cond_8

    .line 97
    .line 98
    :cond_7
    new-instance v1, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$a;

    .line 99
    .line 100
    const/4 v0, 0x0

    .line 101
    invoke-direct {v1, p0, p1, v0}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$a;-><init>(Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;Lt7/e;Lkotlin/coroutines/Continuation;)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {p2, v1}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    :cond_8
    check-cast v1, Loi/p;

    .line 108
    .line 109
    invoke-virtual {p2, v4}, Lz0/q;->Y(Z)V

    .line 110
    .line 111
    .line 112
    invoke-static {v2, v1, p2}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 113
    .line 114
    .line 115
    :goto_5
    invoke-virtual {p2}, Lz0/q;->a0()Lz0/S0;

    .line 116
    .line 117
    .line 118
    move-result-object p2

    .line 119
    if-eqz p2, :cond_9

    .line 120
    .line 121
    new-instance v0, Lcom/apple/android/music/collection2/fragment/g;

    .line 122
    .line 123
    const/4 v1, 0x0

    .line 124
    invoke-direct {v0, p3, v1, p0, p1}, Lcom/apple/android/music/collection2/fragment/g;-><init>(IILjava/lang/Object;Ljava/lang/Object;)V

    .line 125
    .line 126
    .line 127
    iput-object v0, p2, Lz0/S0;->d:Loi/p;

    .line 128
    .line 129
    :cond_9
    return-void
.end method

.method public final v1(LU/L;LS/T0;LH0/h;LH0/h;Loi/p;Loi/l;Lz0/n;I)V
    .locals 29

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move/from16 v8, p8

    .line 4
    .line 5
    const v0, 0x587fb828

    .line 6
    .line 7
    .line 8
    move-object/from16 v2, p7

    .line 9
    .line 10
    invoke-interface {v2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    and-int/lit8 v2, v8, 0x6

    .line 15
    .line 16
    move-object/from16 v11, p1

    .line 17
    .line 18
    if-nez v2, :cond_1

    .line 19
    .line 20
    invoke-virtual {v0, v11}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_0

    .line 25
    .line 26
    const/4 v2, 0x4

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v2, 0x2

    .line 29
    :goto_0
    or-int/2addr v2, v8

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    move v2, v8

    .line 32
    :goto_1
    and-int/lit8 v3, v8, 0x30

    .line 33
    .line 34
    move-object/from16 v10, p2

    .line 35
    .line 36
    if-nez v3, :cond_3

    .line 37
    .line 38
    invoke-virtual {v0, v10}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    if-eqz v3, :cond_2

    .line 43
    .line 44
    const/16 v3, 0x20

    .line 45
    .line 46
    goto :goto_2

    .line 47
    :cond_2
    const/16 v3, 0x10

    .line 48
    .line 49
    :goto_2
    or-int/2addr v2, v3

    .line 50
    :cond_3
    and-int/lit16 v3, v8, 0x180

    .line 51
    .line 52
    move-object/from16 v4, p3

    .line 53
    .line 54
    if-nez v3, :cond_5

    .line 55
    .line 56
    invoke-virtual {v0, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v3

    .line 60
    if-eqz v3, :cond_4

    .line 61
    .line 62
    const/16 v3, 0x100

    .line 63
    .line 64
    goto :goto_3

    .line 65
    :cond_4
    const/16 v3, 0x80

    .line 66
    .line 67
    :goto_3
    or-int/2addr v2, v3

    .line 68
    :cond_5
    and-int/lit16 v3, v8, 0xc00

    .line 69
    .line 70
    move-object/from16 v5, p4

    .line 71
    .line 72
    if-nez v3, :cond_7

    .line 73
    .line 74
    invoke-virtual {v0, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v3

    .line 78
    if-eqz v3, :cond_6

    .line 79
    .line 80
    const/16 v3, 0x800

    .line 81
    .line 82
    goto :goto_4

    .line 83
    :cond_6
    const/16 v3, 0x400

    .line 84
    .line 85
    :goto_4
    or-int/2addr v2, v3

    .line 86
    :cond_7
    and-int/lit16 v3, v8, 0x6000

    .line 87
    .line 88
    move-object/from16 v6, p5

    .line 89
    .line 90
    if-nez v3, :cond_9

    .line 91
    .line 92
    invoke-virtual {v0, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    move-result v3

    .line 96
    if-eqz v3, :cond_8

    .line 97
    .line 98
    const/16 v3, 0x4000

    .line 99
    .line 100
    goto :goto_5

    .line 101
    :cond_8
    const/16 v3, 0x2000

    .line 102
    .line 103
    :goto_5
    or-int/2addr v2, v3

    .line 104
    :cond_9
    const/high16 v3, 0x30000

    .line 105
    .line 106
    and-int/2addr v3, v8

    .line 107
    move-object/from16 v7, p6

    .line 108
    .line 109
    if-nez v3, :cond_b

    .line 110
    .line 111
    invoke-virtual {v0, v7}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    move-result v3

    .line 115
    if-eqz v3, :cond_a

    .line 116
    .line 117
    const/high16 v3, 0x20000

    .line 118
    .line 119
    goto :goto_6

    .line 120
    :cond_a
    const/high16 v3, 0x10000

    .line 121
    .line 122
    :goto_6
    or-int/2addr v2, v3

    .line 123
    :cond_b
    const/high16 v3, 0x180000

    .line 124
    .line 125
    and-int/2addr v3, v8

    .line 126
    if-nez v3, :cond_d

    .line 127
    .line 128
    invoke-virtual {v0, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 129
    .line 130
    .line 131
    move-result v3

    .line 132
    if-eqz v3, :cond_c

    .line 133
    .line 134
    const/high16 v3, 0x100000

    .line 135
    .line 136
    goto :goto_7

    .line 137
    :cond_c
    const/high16 v3, 0x80000

    .line 138
    .line 139
    :goto_7
    or-int/2addr v2, v3

    .line 140
    :cond_d
    const v3, 0x92493

    .line 141
    .line 142
    .line 143
    and-int/2addr v3, v2

    .line 144
    const v9, 0x92492

    .line 145
    .line 146
    .line 147
    if-ne v3, v9, :cond_f

    .line 148
    .line 149
    invoke-virtual {v0}, Lz0/q;->j()Z

    .line 150
    .line 151
    .line 152
    move-result v3

    .line 153
    if-nez v3, :cond_e

    .line 154
    .line 155
    goto :goto_8

    .line 156
    :cond_e
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 157
    .line 158
    .line 159
    move-object/from16 v26, v0

    .line 160
    .line 161
    goto/16 :goto_e

    .line 162
    .line 163
    :cond_f
    :goto_8
    invoke-static {v0}, LRb/c;->b(Lz0/n;)LRb/d;

    .line 164
    .line 165
    .line 166
    move-result-object v3

    .line 167
    invoke-virtual {v1}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->y1()Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;

    .line 168
    .line 169
    .line 170
    move-result-object v9

    .line 171
    invoke-virtual {v9}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getTrackStates()LQj/x0;

    .line 172
    .line 173
    .line 174
    move-result-object v9

    .line 175
    invoke-static {v9, v0}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 176
    .line 177
    .line 178
    move-result-object v13

    .line 179
    invoke-virtual {v1}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->y1()Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;

    .line 180
    .line 181
    .line 182
    move-result-object v9

    .line 183
    invoke-virtual {v9}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getNowPlaying()LQj/x0;

    .line 184
    .line 185
    .line 186
    move-result-object v9

    .line 187
    invoke-static {v9, v0}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 188
    .line 189
    .line 190
    move-result-object v9

    .line 191
    invoke-virtual {v1}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->y1()Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;

    .line 192
    .line 193
    .line 194
    move-result-object v12

    .line 195
    invoke-virtual {v12}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getQueueCapabilityState()LQj/x0;

    .line 196
    .line 197
    .line 198
    move-result-object v12

    .line 199
    invoke-static {v12, v0}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 200
    .line 201
    .line 202
    move-result-object v12

    .line 203
    sget-object v14, Lja/L0;->o:Lai/t;

    .line 204
    .line 205
    invoke-virtual {v14}, Lai/t;->getValue()Ljava/lang/Object;

    .line 206
    .line 207
    .line 208
    move-result-object v14

    .line 209
    check-cast v14, LQj/x0;

    .line 210
    .line 211
    invoke-static {v14, v0}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 212
    .line 213
    .line 214
    move-result-object v14

    .line 215
    invoke-virtual {v1}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->y1()Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;

    .line 216
    .line 217
    .line 218
    move-result-object v15

    .line 219
    invoke-virtual {v15}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->isAddMusicMode()LQj/x0;

    .line 220
    .line 221
    .line 222
    move-result-object v15

    .line 223
    invoke-static {v15, v0}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 224
    .line 225
    .line 226
    move-result-object v15

    .line 227
    invoke-virtual {v1}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->y1()Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;

    .line 228
    .line 229
    .line 230
    move-result-object v16

    .line 231
    invoke-virtual/range {v16 .. v16}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getSelectedTrackIds()Landroidx/lifecycle/H;

    .line 232
    .line 233
    .line 234
    move-result-object v4

    .line 235
    sget-object v5, Lbi/z;->a:Lbi/z;

    .line 236
    .line 237
    const/16 v6, 0x30

    .line 238
    .line 239
    invoke-static {v4, v5, v0, v6}, Lcom/apple/android/music/library3/librarypin/j;->f(Landroidx/lifecycle/H;Ljava/lang/Object;Lz0/n;I)Lz0/t0;

    .line 240
    .line 241
    .line 242
    move-result-object v4

    .line 243
    move-object v5, v14

    .line 244
    new-instance v14, LD7/q;

    .line 245
    .line 246
    invoke-direct {v14, v9, v12}, LD7/q;-><init>(Lz0/t0;Lz0/t0;)V

    .line 247
    .line 248
    .line 249
    new-instance v9, LD7/r;

    .line 250
    .line 251
    invoke-direct {v9, v15, v4}, LD7/r;-><init>(Lz0/t0;Lz0/t0;)V

    .line 252
    .line 253
    .line 254
    const v4, 0x400ba1de

    .line 255
    .line 256
    .line 257
    invoke-virtual {v0, v4}, Lz0/q;->P(I)V

    .line 258
    .line 259
    .line 260
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 261
    .line 262
    .line 263
    move-result-object v4

    .line 264
    sget-object v12, Lz0/n$a;->a:Lz0/n$a$a;

    .line 265
    .line 266
    if-ne v4, v12, :cond_10

    .line 267
    .line 268
    new-instance v4, LGj/l;

    .line 269
    .line 270
    const/4 v15, 0x3

    .line 271
    invoke-direct {v4, v1, v15}, LGj/l;-><init>(Ljava/lang/Object;I)V

    .line 272
    .line 273
    .line 274
    invoke-virtual {v0, v4}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 275
    .line 276
    .line 277
    :cond_10
    move-object/from16 v18, v4

    .line 278
    .line 279
    check-cast v18, Loi/l;

    .line 280
    .line 281
    const/4 v4, 0x0

    .line 282
    const v15, 0x400bbfd1

    .line 283
    .line 284
    .line 285
    invoke-static {v15, v0, v4}, LJ3/C;->d(ILz0/q;Z)Ljava/lang/Object;

    .line 286
    .line 287
    .line 288
    move-result-object v15

    .line 289
    if-ne v15, v12, :cond_11

    .line 290
    .line 291
    new-instance v15, LBa/Z;

    .line 292
    .line 293
    invoke-direct {v15, v1}, LBa/Z;-><init>(Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;)V

    .line 294
    .line 295
    .line 296
    invoke-virtual {v0, v15}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 297
    .line 298
    .line 299
    :cond_11
    move-object/from16 v19, v15

    .line 300
    .line 301
    check-cast v19, Loi/p;

    .line 302
    .line 303
    const v15, 0x400bd3ef    # 2.1848104f

    .line 304
    .line 305
    .line 306
    invoke-static {v15, v0, v4}, LJ3/C;->d(ILz0/q;Z)Ljava/lang/Object;

    .line 307
    .line 308
    .line 309
    move-result-object v15

    .line 310
    if-ne v15, v12, :cond_12

    .line 311
    .line 312
    new-instance v15, Lcom/apple/android/music/collection2/fragment/i;

    .line 313
    .line 314
    invoke-direct {v15, v1}, Lcom/apple/android/music/collection2/fragment/i;-><init>(Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;)V

    .line 315
    .line 316
    .line 317
    invoke-virtual {v0, v15}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 318
    .line 319
    .line 320
    :cond_12
    move-object/from16 v20, v15

    .line 321
    .line 322
    check-cast v20, Loi/p;

    .line 323
    .line 324
    invoke-virtual {v0, v4}, Lz0/q;->Y(Z)V

    .line 325
    .line 326
    .line 327
    invoke-virtual {v1}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->y1()Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;

    .line 328
    .line 329
    .line 330
    move-result-object v15

    .line 331
    invoke-virtual {v15}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->isPageSettled()LQj/x0;

    .line 332
    .line 333
    .line 334
    move-result-object v15

    .line 335
    invoke-static {v15, v0}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 336
    .line 337
    .line 338
    move-result-object v15

    .line 339
    new-array v6, v4, [Ljava/lang/Object;

    .line 340
    .line 341
    const v4, 0x400bf00f

    .line 342
    .line 343
    .line 344
    invoke-virtual {v0, v4}, Lz0/q;->P(I)V

    .line 345
    .line 346
    .line 347
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 348
    .line 349
    .line 350
    move-result-object v4

    .line 351
    if-ne v4, v12, :cond_13

    .line 352
    .line 353
    new-instance v4, LY9/e;

    .line 354
    .line 355
    move-object/from16 v17, v5

    .line 356
    .line 357
    const/4 v5, 0x1

    .line 358
    invoke-direct {v4, v5}, LY9/e;-><init>(I)V

    .line 359
    .line 360
    .line 361
    invoke-virtual {v0, v4}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 362
    .line 363
    .line 364
    goto :goto_9

    .line 365
    :cond_13
    move-object/from16 v17, v5

    .line 366
    .line 367
    :goto_9
    check-cast v4, Loi/a;

    .line 368
    .line 369
    const/4 v5, 0x0

    .line 370
    invoke-virtual {v0, v5}, Lz0/q;->Y(Z)V

    .line 371
    .line 372
    .line 373
    const/16 v5, 0x30

    .line 374
    .line 375
    invoke-static {v6, v4, v0, v5}, LL0/d;->d([Ljava/lang/Object;Loi/a;Lz0/n;I)Ljava/lang/Object;

    .line 376
    .line 377
    .line 378
    move-result-object v4

    .line 379
    check-cast v4, Lz0/t0;

    .line 380
    .line 381
    invoke-virtual {v1}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->y1()Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;

    .line 382
    .line 383
    .line 384
    move-result-object v5

    .line 385
    invoke-virtual {v5}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getHighlightedTrackId()Ljava/lang/String;

    .line 386
    .line 387
    .line 388
    move-result-object v5

    .line 389
    if-eqz v5, :cond_14

    .line 390
    .line 391
    invoke-interface {v4}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 392
    .line 393
    .line 394
    move-result-object v21

    .line 395
    check-cast v21, Ljava/lang/Boolean;

    .line 396
    .line 397
    invoke-virtual/range {v21 .. v21}, Ljava/lang/Boolean;->booleanValue()Z

    .line 398
    .line 399
    .line 400
    move-result v21

    .line 401
    if-nez v21, :cond_14

    .line 402
    .line 403
    move-object/from16 v23, v5

    .line 404
    .line 405
    goto :goto_a

    .line 406
    :cond_14
    const/16 v23, 0x0

    .line 407
    .line 408
    :goto_a
    const v5, 0x400c0088

    .line 409
    .line 410
    .line 411
    invoke-virtual {v0, v5}, Lz0/q;->P(I)V

    .line 412
    .line 413
    .line 414
    const/16 v5, 0x36

    .line 415
    .line 416
    const/4 v6, 0x1

    .line 417
    if-nez v23, :cond_15

    .line 418
    .line 419
    const/4 v7, 0x0

    .line 420
    const/16 v22, 0x0

    .line 421
    .line 422
    goto :goto_b

    .line 423
    :cond_15
    sget-object v21, LSb/v;->a:LSb/v;

    .line 424
    .line 425
    invoke-virtual/range {v21 .. v21}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 426
    .line 427
    .line 428
    const/4 v7, 0x0

    .line 429
    invoke-static {v6, v0, v5, v7}, LSb/v;->g(ZLz0/n;II)LS/T0;

    .line 430
    .line 431
    .line 432
    move-result-object v8

    .line 433
    invoke-interface {v15}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 434
    .line 435
    .line 436
    move-result-object v7

    .line 437
    check-cast v7, Ljava/lang/Boolean;

    .line 438
    .line 439
    invoke-virtual {v7}, Ljava/lang/Boolean;->booleanValue()Z

    .line 440
    .line 441
    .line 442
    move-result v25

    .line 443
    const v7, -0x6fbeaed1

    .line 444
    .line 445
    .line 446
    invoke-virtual {v0, v7}, Lz0/q;->P(I)V

    .line 447
    .line 448
    .line 449
    invoke-virtual {v0, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 450
    .line 451
    .line 452
    move-result v7

    .line 453
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 454
    .line 455
    .line 456
    move-result-object v15

    .line 457
    if-nez v7, :cond_16

    .line 458
    .line 459
    if-ne v15, v12, :cond_17

    .line 460
    .line 461
    :cond_16
    new-instance v15, LSa/o;

    .line 462
    .line 463
    const/4 v7, 0x5

    .line 464
    invoke-direct {v15, v4, v7}, LSa/o;-><init>(Ljava/lang/Object;I)V

    .line 465
    .line 466
    .line 467
    invoke-virtual {v0, v15}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 468
    .line 469
    .line 470
    :cond_17
    move-object/from16 v26, v15

    .line 471
    .line 472
    check-cast v26, Loi/a;

    .line 473
    .line 474
    const/4 v7, 0x0

    .line 475
    invoke-virtual {v0, v7}, Lz0/q;->Y(Z)V

    .line 476
    .line 477
    .line 478
    const v7, -0x6fbea7f1

    .line 479
    .line 480
    .line 481
    invoke-virtual {v0, v7}, Lz0/q;->P(I)V

    .line 482
    .line 483
    .line 484
    invoke-virtual {v0, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 485
    .line 486
    .line 487
    move-result v7

    .line 488
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 489
    .line 490
    .line 491
    move-result-object v15

    .line 492
    if-nez v7, :cond_18

    .line 493
    .line 494
    if-ne v15, v12, :cond_19

    .line 495
    .line 496
    :cond_18
    new-instance v15, LSa/p;

    .line 497
    .line 498
    const/4 v7, 0x2

    .line 499
    invoke-direct {v15, v4, v7}, LSa/p;-><init>(Ljava/lang/Object;I)V

    .line 500
    .line 501
    .line 502
    invoke-virtual {v0, v15}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 503
    .line 504
    .line 505
    :cond_19
    move-object/from16 v27, v15

    .line 506
    .line 507
    check-cast v27, Loi/a;

    .line 508
    .line 509
    const/4 v7, 0x0

    .line 510
    invoke-virtual {v0, v7}, Lz0/q;->Y(Z)V

    .line 511
    .line 512
    .line 513
    new-instance v22, Lt7/i;

    .line 514
    .line 515
    iget v4, v8, LS/T0;->c:F

    .line 516
    .line 517
    move/from16 v24, v4

    .line 518
    .line 519
    invoke-direct/range {v22 .. v27}, Lt7/i;-><init>(Ljava/lang/String;FZLoi/a;Loi/a;)V

    .line 520
    .line 521
    .line 522
    :goto_b
    invoke-virtual {v0, v7}, Lz0/q;->Y(Z)V

    .line 523
    .line 524
    .line 525
    invoke-virtual {v1}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->y1()Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;

    .line 526
    .line 527
    .line 528
    move-result-object v4

    .line 529
    invoke-virtual {v4}, Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;->getShowCompleteAlbumRowVisible()LQj/x0;

    .line 530
    .line 531
    .line 532
    move-result-object v4

    .line 533
    invoke-static {v4, v0}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 534
    .line 535
    .line 536
    move-result-object v4

    .line 537
    invoke-virtual {v1}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->y1()Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;

    .line 538
    .line 539
    .line 540
    move-result-object v7

    .line 541
    invoke-virtual {v7}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getTrackListFlow()LQj/g;

    .line 542
    .line 543
    .line 544
    move-result-object v12

    .line 545
    invoke-interface/range {v17 .. v17}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 546
    .line 547
    .line 548
    move-result-object v7

    .line 549
    check-cast v7, Ljava/lang/Boolean;

    .line 550
    .line 551
    invoke-virtual {v7}, Ljava/lang/Boolean;->booleanValue()Z

    .line 552
    .line 553
    .line 554
    move-result v7

    .line 555
    const v8, 0x400ca0bc

    .line 556
    .line 557
    .line 558
    invoke-virtual {v0, v8}, Lz0/q;->P(I)V

    .line 559
    .line 560
    .line 561
    invoke-interface {v4}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 562
    .line 563
    .line 564
    move-result-object v4

    .line 565
    check-cast v4, Ljava/lang/Boolean;

    .line 566
    .line 567
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 568
    .line 569
    .line 570
    move-result v4

    .line 571
    if-eqz v4, :cond_1a

    .line 572
    .line 573
    new-instance v4, Lcom/apple/android/music/collection2/fragment/n;

    .line 574
    .line 575
    invoke-direct {v4, v3, v1}, Lcom/apple/android/music/collection2/fragment/n;-><init>(LRb/d;Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;)V

    .line 576
    .line 577
    .line 578
    const v3, 0x5e2c4396

    .line 579
    .line 580
    .line 581
    invoke-static {v3, v6, v4, v0}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 582
    .line 583
    .line 584
    move-result-object v6

    .line 585
    move-object/from16 v25, v6

    .line 586
    .line 587
    :goto_c
    const/4 v3, 0x0

    .line 588
    goto :goto_d

    .line 589
    :cond_1a
    const/16 v25, 0x0

    .line 590
    .line 591
    goto :goto_c

    .line 592
    :goto_d
    invoke-virtual {v0, v3}, Lz0/q;->Y(Z)V

    .line 593
    .line 594
    .line 595
    and-int/lit8 v3, v2, 0x70

    .line 596
    .line 597
    const/high16 v4, 0x30000000

    .line 598
    .line 599
    or-int/2addr v3, v4

    .line 600
    shl-int/lit8 v4, v2, 0x6

    .line 601
    .line 602
    and-int/lit16 v4, v4, 0x380

    .line 603
    .line 604
    or-int v27, v3, v4

    .line 605
    .line 606
    and-int/lit16 v3, v2, 0x380

    .line 607
    .line 608
    or-int/2addr v3, v5

    .line 609
    and-int/lit16 v4, v2, 0x1c00

    .line 610
    .line 611
    or-int/2addr v3, v4

    .line 612
    const v4, 0xe000

    .line 613
    .line 614
    .line 615
    and-int/2addr v4, v2

    .line 616
    or-int/2addr v3, v4

    .line 617
    const/high16 v4, 0x70000

    .line 618
    .line 619
    and-int/2addr v2, v4

    .line 620
    or-int v28, v3, v2

    .line 621
    .line 622
    move-object v15, v9

    .line 623
    const/4 v9, 0x0

    .line 624
    move-object/from16 v21, p3

    .line 625
    .line 626
    move-object/from16 v23, p5

    .line 627
    .line 628
    move-object/from16 v24, p6

    .line 629
    .line 630
    move-object/from16 v26, v0

    .line 631
    .line 632
    move/from16 v16, v7

    .line 633
    .line 634
    move-object/from16 v17, v22

    .line 635
    .line 636
    move-object/from16 v22, p4

    .line 637
    .line 638
    invoke-static/range {v9 .. v28}, Ly7/o;->b(LO0/i$a;LS/T0;LU/L;LQj/g;Lz0/t0;LD7/q;LD7/r;ZLt7/i;Loi/l;Loi/p;Loi/p;LH0/h;LH0/h;Loi/p;Loi/l;LH0/h;Lz0/n;II)V

    .line 639
    .line 640
    .line 641
    :goto_e
    invoke-virtual/range {v26 .. v26}, Lz0/q;->a0()Lz0/S0;

    .line 642
    .line 643
    .line 644
    move-result-object v9

    .line 645
    if-eqz v9, :cond_1b

    .line 646
    .line 647
    new-instance v0, Lcom/apple/android/music/collection2/fragment/j;

    .line 648
    .line 649
    move-object/from16 v2, p1

    .line 650
    .line 651
    move-object/from16 v3, p2

    .line 652
    .line 653
    move-object/from16 v4, p3

    .line 654
    .line 655
    move-object/from16 v5, p4

    .line 656
    .line 657
    move-object/from16 v6, p5

    .line 658
    .line 659
    move-object/from16 v7, p6

    .line 660
    .line 661
    move/from16 v8, p8

    .line 662
    .line 663
    invoke-direct/range {v0 .. v8}, Lcom/apple/android/music/collection2/fragment/j;-><init>(Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;LU/L;LS/T0;LH0/h;LH0/h;Loi/p;Loi/l;I)V

    .line 664
    .line 665
    .line 666
    iput-object v0, v9, Lz0/S0;->d:Loi/p;

    .line 667
    .line 668
    :cond_1b
    return-void
.end method

.method public final w1(LB7/e;LA7/a$a;Ljava/util/List;Lt7/e;LU/L;FLmh/w;Lz0/n;I)V
    .locals 68
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LB7/e;",
            "LA7/a$a;",
            "Ljava/util/List<",
            "LC7/a;",
            ">;",
            "Lt7/e;",
            "LU/L;",
            "F",
            "Lmh/w;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    move-object/from16 v6, p4

    .line 10
    .line 11
    move/from16 v4, p9

    .line 12
    .line 13
    const/16 v8, 0x30

    .line 14
    .line 15
    const v11, -0x1b16f46c

    .line 16
    .line 17
    .line 18
    move-object/from16 v12, p8

    .line 19
    .line 20
    invoke-interface {v12, v11}, Lz0/n;->i(I)Lz0/q;

    .line 21
    .line 22
    .line 23
    move-result-object v11

    .line 24
    and-int/lit8 v12, v4, 0x6

    .line 25
    .line 26
    if-nez v12, :cond_1

    .line 27
    .line 28
    invoke-virtual {v11, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v12

    .line 32
    if-eqz v12, :cond_0

    .line 33
    .line 34
    const/4 v12, 0x4

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const/4 v12, 0x2

    .line 37
    :goto_0
    or-int/2addr v12, v4

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    move v12, v4

    .line 40
    :goto_1
    and-int/lit8 v14, v4, 0x30

    .line 41
    .line 42
    if-nez v14, :cond_3

    .line 43
    .line 44
    invoke-virtual {v11, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v14

    .line 48
    if-eqz v14, :cond_2

    .line 49
    .line 50
    const/16 v14, 0x20

    .line 51
    .line 52
    goto :goto_2

    .line 53
    :cond_2
    const/16 v14, 0x10

    .line 54
    .line 55
    :goto_2
    or-int/2addr v12, v14

    .line 56
    :cond_3
    and-int/lit16 v14, v4, 0x180

    .line 57
    .line 58
    if-nez v14, :cond_5

    .line 59
    .line 60
    invoke-virtual {v11, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result v14

    .line 64
    if-eqz v14, :cond_4

    .line 65
    .line 66
    const/16 v14, 0x100

    .line 67
    .line 68
    goto :goto_3

    .line 69
    :cond_4
    const/16 v14, 0x80

    .line 70
    .line 71
    :goto_3
    or-int/2addr v12, v14

    .line 72
    :cond_5
    and-int/lit16 v14, v4, 0xc00

    .line 73
    .line 74
    if-nez v14, :cond_7

    .line 75
    .line 76
    invoke-virtual {v11, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    move-result v14

    .line 80
    if-eqz v14, :cond_6

    .line 81
    .line 82
    const/16 v14, 0x800

    .line 83
    .line 84
    goto :goto_4

    .line 85
    :cond_6
    const/16 v14, 0x400

    .line 86
    .line 87
    :goto_4
    or-int/2addr v12, v14

    .line 88
    :cond_7
    and-int/lit16 v14, v4, 0x6000

    .line 89
    .line 90
    if-nez v14, :cond_9

    .line 91
    .line 92
    move-object/from16 v14, p5

    .line 93
    .line 94
    invoke-virtual {v11, v14}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    move-result v17

    .line 98
    if-eqz v17, :cond_8

    .line 99
    .line 100
    const/16 v17, 0x4000

    .line 101
    .line 102
    goto :goto_5

    .line 103
    :cond_8
    const/16 v17, 0x2000

    .line 104
    .line 105
    :goto_5
    or-int v12, v12, v17

    .line 106
    .line 107
    goto :goto_6

    .line 108
    :cond_9
    move-object/from16 v14, p5

    .line 109
    .line 110
    :goto_6
    const/high16 v17, 0x30000

    .line 111
    .line 112
    and-int v17, v4, v17

    .line 113
    .line 114
    move/from16 v10, p6

    .line 115
    .line 116
    if-nez v17, :cond_b

    .line 117
    .line 118
    invoke-virtual {v11, v10}, Lz0/q;->d(F)Z

    .line 119
    .line 120
    .line 121
    move-result v17

    .line 122
    if-eqz v17, :cond_a

    .line 123
    .line 124
    const/high16 v17, 0x20000

    .line 125
    .line 126
    goto :goto_7

    .line 127
    :cond_a
    const/high16 v17, 0x10000

    .line 128
    .line 129
    :goto_7
    or-int v12, v12, v17

    .line 130
    .line 131
    :cond_b
    const/high16 v17, 0x180000

    .line 132
    .line 133
    and-int v17, v4, v17

    .line 134
    .line 135
    move-object/from16 v7, p7

    .line 136
    .line 137
    if-nez v17, :cond_d

    .line 138
    .line 139
    invoke-virtual {v11, v7}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 140
    .line 141
    .line 142
    move-result v18

    .line 143
    if-eqz v18, :cond_c

    .line 144
    .line 145
    const/high16 v18, 0x100000

    .line 146
    .line 147
    goto :goto_8

    .line 148
    :cond_c
    const/high16 v18, 0x80000

    .line 149
    .line 150
    :goto_8
    or-int v12, v12, v18

    .line 151
    .line 152
    :cond_d
    const/high16 v18, 0xc00000

    .line 153
    .line 154
    and-int v18, v4, v18

    .line 155
    .line 156
    if-nez v18, :cond_f

    .line 157
    .line 158
    invoke-virtual {v11, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 159
    .line 160
    .line 161
    move-result v18

    .line 162
    if-eqz v18, :cond_e

    .line 163
    .line 164
    const/high16 v18, 0x800000

    .line 165
    .line 166
    goto :goto_9

    .line 167
    :cond_e
    const/high16 v18, 0x400000

    .line 168
    .line 169
    :goto_9
    or-int v12, v12, v18

    .line 170
    .line 171
    :cond_f
    move/from16 v19, v12

    .line 172
    .line 173
    const v12, 0x492493

    .line 174
    .line 175
    .line 176
    and-int v12, v19, v12

    .line 177
    .line 178
    const v5, 0x492492

    .line 179
    .line 180
    .line 181
    if-ne v12, v5, :cond_11

    .line 182
    .line 183
    invoke-virtual {v11}, Lz0/q;->j()Z

    .line 184
    .line 185
    .line 186
    move-result v5

    .line 187
    if-nez v5, :cond_10

    .line 188
    .line 189
    goto :goto_a

    .line 190
    :cond_10
    invoke-virtual {v11}, Lz0/q;->I()V

    .line 191
    .line 192
    .line 193
    move-object v9, v2

    .line 194
    move-object v10, v3

    .line 195
    move-object v13, v11

    .line 196
    goto/16 :goto_25

    .line 197
    .line 198
    :cond_11
    :goto_a
    sget-object v5, LRb/n;->i:Lz0/E1;

    .line 199
    .line 200
    invoke-virtual {v11, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 201
    .line 202
    .line 203
    move-result-object v5

    .line 204
    check-cast v5, LN8/q;

    .line 205
    .line 206
    sget-object v12, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 207
    .line 208
    invoke-virtual {v11, v12}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 209
    .line 210
    .line 211
    move-result-object v12

    .line 212
    check-cast v12, Landroid/content/Context;

    .line 213
    .line 214
    invoke-static {v11}, LRb/c;->b(Lz0/n;)LRb/d;

    .line 215
    .line 216
    .line 217
    move-result-object v8

    .line 218
    iget-object v13, v1, LB7/e;->b:Lz0/C0;

    .line 219
    .line 220
    invoke-virtual {v13}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 221
    .line 222
    .line 223
    move-result-object v13

    .line 224
    check-cast v13, Ljava/lang/Boolean;

    .line 225
    .line 226
    invoke-virtual {v13}, Ljava/lang/Boolean;->booleanValue()Z

    .line 227
    .line 228
    .line 229
    move-result v21

    .line 230
    invoke-static {v11}, LRb/I;->a(Lz0/n;)Z

    .line 231
    .line 232
    .line 233
    move-result v22

    .line 234
    if-eqz v22, :cond_12

    .line 235
    .line 236
    const v13, 0x6526061f

    .line 237
    .line 238
    .line 239
    invoke-virtual {v11, v13}, Lz0/q;->P(I)V

    .line 240
    .line 241
    .line 242
    const v13, 0x14334410

    .line 243
    .line 244
    .line 245
    invoke-virtual {v11, v13}, Lz0/q;->P(I)V

    .line 246
    .line 247
    .line 248
    sget-object v28, Lv7/G;->Wide:Lv7/G;

    .line 249
    .line 250
    sget-object v30, LO0/c$a;->m:LO0/e$a;

    .line 251
    .line 252
    sget-object v31, LS/e;->a:LS/e$k;

    .line 253
    .line 254
    sget-object v13, LRb/n;->c:Lz0/E1;

    .line 255
    .line 256
    invoke-virtual {v11, v13}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 257
    .line 258
    .line 259
    move-result-object v13

    .line 260
    check-cast v13, Lbc/l;

    .line 261
    .line 262
    iget v13, v13, Lbc/l;->b:F

    .line 263
    .line 264
    const/16 v9, 0x2e

    .line 265
    .line 266
    int-to-float v9, v9

    .line 267
    const/16 v15, 0xa8

    .line 268
    .line 269
    int-to-float v15, v15

    .line 270
    sget-object v2, LRb/n;->e:Lz0/E1;

    .line 271
    .line 272
    invoke-virtual {v11, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 273
    .line 274
    .line 275
    move-result-object v29

    .line 276
    move-object/from16 v3, v29

    .line 277
    .line 278
    check-cast v3, Lbc/g;

    .line 279
    .line 280
    iget-object v3, v3, Lbc/g;->x:Lg8/a;

    .line 281
    .line 282
    invoke-virtual {v3, v11}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 283
    .line 284
    .line 285
    move-result-object v42

    .line 286
    const/16 v57, 0x0

    .line 287
    .line 288
    const v58, 0xff7fff

    .line 289
    .line 290
    .line 291
    const-wide/16 v43, 0x0

    .line 292
    .line 293
    const-wide/16 v45, 0x0

    .line 294
    .line 295
    const/16 v47, 0x0

    .line 296
    .line 297
    const/16 v48, 0x0

    .line 298
    .line 299
    const-wide/16 v49, 0x0

    .line 300
    .line 301
    const/16 v51, 0x0

    .line 302
    .line 303
    const/16 v52, 0x5

    .line 304
    .line 305
    const-wide/16 v53, 0x0

    .line 306
    .line 307
    const/16 v55, 0x0

    .line 308
    .line 309
    const/16 v56, 0x0

    .line 310
    .line 311
    invoke-static/range {v42 .. v58}, Lz1/X;->a(Lz1/X;JJLD1/p;LD1/f;JLV0/e0;IJLz1/D;LK1/f;II)Lz1/X;

    .line 312
    .line 313
    .line 314
    move-result-object v29

    .line 315
    new-instance v32, Lv7/H;

    .line 316
    .line 317
    const/16 v3, 0x10

    .line 318
    .line 319
    int-to-float v3, v3

    .line 320
    move/from16 v33, v3

    .line 321
    .line 322
    const/4 v3, 0x0

    .line 323
    int-to-float v4, v3

    .line 324
    move/from16 v34, v4

    .line 325
    .line 326
    const/4 v3, 0x4

    .line 327
    int-to-float v4, v3

    .line 328
    const/16 v3, 0x1b

    .line 329
    .line 330
    int-to-float v3, v3

    .line 331
    move/from16 v35, v34

    .line 332
    .line 333
    move/from16 v37, v34

    .line 334
    .line 335
    move/from16 v38, v3

    .line 336
    .line 337
    move/from16 v36, v4

    .line 338
    .line 339
    invoke-direct/range {v32 .. v38}, Lv7/H;-><init>(FFFFFF)V

    .line 340
    .line 341
    .line 342
    move/from16 v3, v34

    .line 343
    .line 344
    new-instance v4, Lv7/s;

    .line 345
    .line 346
    const/16 v7, 0x20

    .line 347
    .line 348
    int-to-float v7, v7

    .line 349
    move/from16 v33, v9

    .line 350
    .line 351
    const/16 v9, 0x12c

    .line 352
    .line 353
    int-to-float v9, v9

    .line 354
    move/from16 v25, v13

    .line 355
    .line 356
    const/16 v10, 0xe

    .line 357
    .line 358
    int-to-float v13, v10

    .line 359
    invoke-direct {v4, v7, v9, v13}, Lv7/s;-><init>(FFF)V

    .line 360
    .line 361
    .line 362
    new-instance v7, Lv7/t;

    .line 363
    .line 364
    const/16 v9, 0xc

    .line 365
    .line 366
    int-to-float v10, v9

    .line 367
    invoke-direct {v7, v13, v10}, Lv7/t;-><init>(FF)V

    .line 368
    .line 369
    .line 370
    new-instance v9, Lv7/u;

    .line 371
    .line 372
    const/4 v10, 0x1

    .line 373
    int-to-float v13, v10

    .line 374
    invoke-direct {v9, v13, v3}, Lv7/u;-><init>(FF)V

    .line 375
    .line 376
    .line 377
    new-instance v3, Lv7/J;

    .line 378
    .line 379
    invoke-virtual {v11, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 380
    .line 381
    .line 382
    move-result-object v10

    .line 383
    check-cast v10, Lbc/g;

    .line 384
    .line 385
    iget-object v10, v10, Lbc/g;->f:Lg8/a;

    .line 386
    .line 387
    invoke-virtual {v10, v11}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 388
    .line 389
    .line 390
    move-result-object v42

    .line 391
    const/16 v57, 0x0

    .line 392
    .line 393
    const v58, 0xff7fff

    .line 394
    .line 395
    .line 396
    const-wide/16 v43, 0x0

    .line 397
    .line 398
    const-wide/16 v45, 0x0

    .line 399
    .line 400
    const/16 v47, 0x0

    .line 401
    .line 402
    const/16 v48, 0x0

    .line 403
    .line 404
    const-wide/16 v49, 0x0

    .line 405
    .line 406
    const/16 v51, 0x0

    .line 407
    .line 408
    const/16 v52, 0x5

    .line 409
    .line 410
    const-wide/16 v53, 0x0

    .line 411
    .line 412
    const/16 v55, 0x0

    .line 413
    .line 414
    const/16 v56, 0x0

    .line 415
    .line 416
    invoke-static/range {v42 .. v58}, Lz1/X;->a(Lz1/X;JJLD1/p;LD1/f;JLV0/e0;IJLz1/D;LK1/f;II)Lz1/X;

    .line 417
    .line 418
    .line 419
    move-result-object v10

    .line 420
    invoke-direct {v3, v10}, Lv7/J;-><init>(Lz1/X;)V

    .line 421
    .line 422
    .line 423
    new-instance v10, Lv7/I;

    .line 424
    .line 425
    invoke-virtual {v11, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 426
    .line 427
    .line 428
    move-result-object v13

    .line 429
    check-cast v13, Lbc/g;

    .line 430
    .line 431
    iget-object v13, v13, Lbc/g;->c:Lg8/a;

    .line 432
    .line 433
    invoke-virtual {v11, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 434
    .line 435
    .line 436
    move-result-object v2

    .line 437
    check-cast v2, Lbc/g;

    .line 438
    .line 439
    iget-object v2, v2, Lbc/g;->e:Lg8/a;

    .line 440
    .line 441
    move-object/from16 v36, v3

    .line 442
    .line 443
    const/4 v3, 0x5

    .line 444
    invoke-direct {v10, v13, v2, v3}, Lv7/I;-><init>(Lg8/a;Lg8/a;I)V

    .line 445
    .line 446
    .line 447
    new-instance v27, Lv7/F;

    .line 448
    .line 449
    move-object/from16 v38, v4

    .line 450
    .line 451
    move-object/from16 v39, v7

    .line 452
    .line 453
    move-object/from16 v40, v9

    .line 454
    .line 455
    move-object/from16 v37, v10

    .line 456
    .line 457
    move/from16 v34, v15

    .line 458
    .line 459
    move-object/from16 v35, v32

    .line 460
    .line 461
    move/from16 v32, v25

    .line 462
    .line 463
    invoke-direct/range {v27 .. v40}, Lv7/F;-><init>(Lv7/G;Lz1/X;LO0/e$a;LS/e$e;FFFLv7/H;Lv7/J;Lv7/I;Lv7/s;Lv7/t;Lv7/u;)V

    .line 464
    .line 465
    .line 466
    const/4 v3, 0x0

    .line 467
    invoke-virtual {v11, v3}, Lz0/q;->Y(Z)V

    .line 468
    .line 469
    .line 470
    invoke-virtual {v11, v3}, Lz0/q;->Y(Z)V

    .line 471
    .line 472
    .line 473
    move-object/from16 v4, v27

    .line 474
    .line 475
    const/4 v2, 0x3

    .line 476
    goto/16 :goto_b

    .line 477
    .line 478
    :cond_12
    const v2, 0x6527025c

    .line 479
    .line 480
    .line 481
    invoke-virtual {v11, v2}, Lz0/q;->P(I)V

    .line 482
    .line 483
    .line 484
    const v2, -0x302dd7e4

    .line 485
    .line 486
    .line 487
    invoke-virtual {v11, v2}, Lz0/q;->P(I)V

    .line 488
    .line 489
    .line 490
    sget-object v43, Lv7/G;->Compact:Lv7/G;

    .line 491
    .line 492
    sget-object v45, LO0/c$a;->n:LO0/e$a;

    .line 493
    .line 494
    sget-object v46, LS/e;->e:LS/e$c;

    .line 495
    .line 496
    sget-object v2, LRb/n;->c:Lz0/E1;

    .line 497
    .line 498
    invoke-virtual {v11, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 499
    .line 500
    .line 501
    move-result-object v2

    .line 502
    check-cast v2, Lbc/l;

    .line 503
    .line 504
    iget v2, v2, Lbc/l;->b:F

    .line 505
    .line 506
    const/4 v3, 0x0

    .line 507
    int-to-float v4, v3

    .line 508
    sget-object v3, LRb/n;->e:Lz0/E1;

    .line 509
    .line 510
    invoke-virtual {v11, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 511
    .line 512
    .line 513
    move-result-object v7

    .line 514
    check-cast v7, Lbc/g;

    .line 515
    .line 516
    iget-object v7, v7, Lbc/g;->C:Lg8/a;

    .line 517
    .line 518
    invoke-virtual {v7, v11}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 519
    .line 520
    .line 521
    move-result-object v44

    .line 522
    new-instance v28, Lv7/H;

    .line 523
    .line 524
    const/16 v10, 0xe

    .line 525
    .line 526
    int-to-float v7, v10

    .line 527
    const/16 v9, 0x16

    .line 528
    .line 529
    int-to-float v9, v9

    .line 530
    const/4 v10, 0x3

    .line 531
    int-to-float v13, v10

    .line 532
    const/4 v10, 0x5

    .line 533
    int-to-float v15, v10

    .line 534
    const/16 v10, 0xf

    .line 535
    .line 536
    int-to-float v10, v10

    .line 537
    move/from16 v47, v2

    .line 538
    .line 539
    const/16 v2, 0x20

    .line 540
    .line 541
    int-to-float v2, v2

    .line 542
    move/from16 v34, v2

    .line 543
    .line 544
    move/from16 v29, v7

    .line 545
    .line 546
    move/from16 v30, v9

    .line 547
    .line 548
    move/from16 v33, v10

    .line 549
    .line 550
    move/from16 v31, v13

    .line 551
    .line 552
    move/from16 v32, v15

    .line 553
    .line 554
    invoke-direct/range {v28 .. v34}, Lv7/H;-><init>(FFFFFF)V

    .line 555
    .line 556
    .line 557
    move/from16 v2, v29

    .line 558
    .line 559
    new-instance v7, Lv7/s;

    .line 560
    .line 561
    const/16 v9, 0x44

    .line 562
    .line 563
    int-to-float v9, v9

    .line 564
    const/16 v10, 0x12c

    .line 565
    .line 566
    int-to-float v10, v10

    .line 567
    invoke-direct {v7, v9, v10, v2}, Lv7/s;-><init>(FFF)V

    .line 568
    .line 569
    .line 570
    new-instance v9, Lv7/t;

    .line 571
    .line 572
    const/16 v10, 0xc

    .line 573
    .line 574
    int-to-float v13, v10

    .line 575
    invoke-direct {v9, v2, v13}, Lv7/t;-><init>(FF)V

    .line 576
    .line 577
    .line 578
    new-instance v2, Lv7/u;

    .line 579
    .line 580
    const/4 v13, 0x1

    .line 581
    int-to-float v15, v13

    .line 582
    const/16 v13, 0x10

    .line 583
    .line 584
    int-to-float v13, v13

    .line 585
    invoke-direct {v2, v15, v13}, Lv7/u;-><init>(FF)V

    .line 586
    .line 587
    .line 588
    new-instance v13, Lv7/J;

    .line 589
    .line 590
    invoke-virtual {v11, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 591
    .line 592
    .line 593
    move-result-object v15

    .line 594
    check-cast v15, Lbc/g;

    .line 595
    .line 596
    iget-object v15, v15, Lbc/g;->f:Lg8/a;

    .line 597
    .line 598
    invoke-virtual {v15, v11}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 599
    .line 600
    .line 601
    move-result-object v48

    .line 602
    const/16 v63, 0x0

    .line 603
    .line 604
    const v64, 0xff7fff

    .line 605
    .line 606
    .line 607
    const-wide/16 v49, 0x0

    .line 608
    .line 609
    const-wide/16 v51, 0x0

    .line 610
    .line 611
    const/16 v53, 0x0

    .line 612
    .line 613
    const/16 v54, 0x0

    .line 614
    .line 615
    const-wide/16 v55, 0x0

    .line 616
    .line 617
    const/16 v57, 0x0

    .line 618
    .line 619
    const/16 v58, 0x3

    .line 620
    .line 621
    const-wide/16 v59, 0x0

    .line 622
    .line 623
    const/16 v61, 0x0

    .line 624
    .line 625
    const/16 v62, 0x0

    .line 626
    .line 627
    invoke-static/range {v48 .. v64}, Lz1/X;->a(Lz1/X;JJLD1/p;LD1/f;JLV0/e0;IJLz1/D;LK1/f;II)Lz1/X;

    .line 628
    .line 629
    .line 630
    move-result-object v15

    .line 631
    invoke-direct {v13, v15}, Lv7/J;-><init>(Lz1/X;)V

    .line 632
    .line 633
    .line 634
    new-instance v15, Lv7/I;

    .line 635
    .line 636
    invoke-virtual {v11, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 637
    .line 638
    .line 639
    move-result-object v20

    .line 640
    move-object/from16 v10, v20

    .line 641
    .line 642
    check-cast v10, Lbc/g;

    .line 643
    .line 644
    iget-object v10, v10, Lbc/g;->h:Lg8/a;

    .line 645
    .line 646
    invoke-virtual {v11, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 647
    .line 648
    .line 649
    move-result-object v3

    .line 650
    check-cast v3, Lbc/g;

    .line 651
    .line 652
    iget-object v3, v3, Lbc/g;->l:Lg8/a;

    .line 653
    .line 654
    move-object/from16 v55, v2

    .line 655
    .line 656
    const/4 v2, 0x3

    .line 657
    invoke-direct {v15, v10, v3, v2}, Lv7/I;-><init>(Lg8/a;Lg8/a;I)V

    .line 658
    .line 659
    .line 660
    new-instance v42, Lv7/F;

    .line 661
    .line 662
    move/from16 v49, v4

    .line 663
    .line 664
    move/from16 v48, v4

    .line 665
    .line 666
    move-object/from16 v53, v7

    .line 667
    .line 668
    move-object/from16 v54, v9

    .line 669
    .line 670
    move-object/from16 v51, v13

    .line 671
    .line 672
    move-object/from16 v52, v15

    .line 673
    .line 674
    move-object/from16 v50, v28

    .line 675
    .line 676
    invoke-direct/range {v42 .. v55}, Lv7/F;-><init>(Lv7/G;Lz1/X;LO0/e$a;LS/e$e;FFFLv7/H;Lv7/J;Lv7/I;Lv7/s;Lv7/t;Lv7/u;)V

    .line 677
    .line 678
    .line 679
    const/4 v3, 0x0

    .line 680
    invoke-virtual {v11, v3}, Lz0/q;->Y(Z)V

    .line 681
    .line 682
    .line 683
    invoke-virtual {v11, v3}, Lz0/q;->Y(Z)V

    .line 684
    .line 685
    .line 686
    move-object/from16 v4, v42

    .line 687
    .line 688
    :goto_b
    invoke-virtual {v0}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->y1()Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;

    .line 689
    .line 690
    .line 691
    move-result-object v3

    .line 692
    invoke-virtual {v3}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getUpsellBannerTitle()LQj/x0;

    .line 693
    .line 694
    .line 695
    move-result-object v3

    .line 696
    invoke-static {v3, v11}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 697
    .line 698
    .line 699
    move-result-object v3

    .line 700
    invoke-interface {v3}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 701
    .line 702
    .line 703
    move-result-object v7

    .line 704
    check-cast v7, Ljava/lang/String;

    .line 705
    .line 706
    if-eqz v7, :cond_14

    .line 707
    .line 708
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 709
    .line 710
    .line 711
    move-result v7

    .line 712
    if-nez v7, :cond_13

    .line 713
    .line 714
    goto :goto_c

    .line 715
    :cond_13
    if-nez v21, :cond_14

    .line 716
    .line 717
    const/4 v7, 0x1

    .line 718
    goto :goto_d

    .line 719
    :cond_14
    :goto_c
    const/4 v7, 0x0

    .line 720
    :goto_d
    invoke-virtual {v0}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->y1()Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;

    .line 721
    .line 722
    .line 723
    move-result-object v9

    .line 724
    invoke-virtual {v9}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getActionButtonState()LQj/x0;

    .line 725
    .line 726
    .line 727
    move-result-object v9

    .line 728
    invoke-static {v9, v11}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 729
    .line 730
    .line 731
    move-result-object v9

    .line 732
    invoke-virtual {v0}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->y1()Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;

    .line 733
    .line 734
    .line 735
    move-result-object v10

    .line 736
    invoke-virtual {v10}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getContainerState()LQj/x0;

    .line 737
    .line 738
    .line 739
    move-result-object v10

    .line 740
    invoke-static {v10, v11}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 741
    .line 742
    .line 743
    move-result-object v10

    .line 744
    invoke-static {v5, v11}, LC4/f;->j(Ljava/lang/Object;Lz0/n;)Lz0/t0;

    .line 745
    .line 746
    .line 747
    move-result-object v13

    .line 748
    const v15, 0x7f2294d5

    .line 749
    .line 750
    .line 751
    invoke-virtual {v11, v15}, Lz0/q;->P(I)V

    .line 752
    .line 753
    .line 754
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 755
    .line 756
    .line 757
    move-result-object v15

    .line 758
    sget-object v2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 759
    .line 760
    if-ne v15, v2, :cond_15

    .line 761
    .line 762
    new-instance v15, Lcom/apple/android/music/collection2/fragment/b;

    .line 763
    .line 764
    move-object/from16 p8, v3

    .line 765
    .line 766
    const/4 v3, 0x0

    .line 767
    invoke-direct {v15, v0, v3, v13}, Lcom/apple/android/music/collection2/fragment/b;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 768
    .line 769
    .line 770
    invoke-virtual {v11, v15}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 771
    .line 772
    .line 773
    goto :goto_e

    .line 774
    :cond_15
    move-object/from16 p8, v3

    .line 775
    .line 776
    const/4 v3, 0x0

    .line 777
    :goto_e
    move-object/from16 v30, v15

    .line 778
    .line 779
    check-cast v30, Loi/a;

    .line 780
    .line 781
    const v15, 0x7f229ff8

    .line 782
    .line 783
    .line 784
    invoke-static {v15, v11, v3}, LJ3/C;->d(ILz0/q;Z)Ljava/lang/Object;

    .line 785
    .line 786
    .line 787
    move-result-object v15

    .line 788
    if-ne v15, v2, :cond_16

    .line 789
    .line 790
    new-instance v15, LBa/u;

    .line 791
    .line 792
    const/4 v3, 0x2

    .line 793
    invoke-direct {v15, v0, v3, v13}, LBa/u;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 794
    .line 795
    .line 796
    invoke-virtual {v11, v15}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 797
    .line 798
    .line 799
    goto :goto_f

    .line 800
    :cond_16
    const/4 v3, 0x2

    .line 801
    :goto_f
    move-object/from16 v31, v15

    .line 802
    .line 803
    check-cast v31, Loi/a;

    .line 804
    .line 805
    const v13, 0x7f22aa66

    .line 806
    .line 807
    .line 808
    const/4 v15, 0x0

    .line 809
    invoke-static {v13, v11, v15}, LJ3/C;->d(ILz0/q;Z)Ljava/lang/Object;

    .line 810
    .line 811
    .line 812
    move-result-object v13

    .line 813
    if-ne v13, v2, :cond_17

    .line 814
    .line 815
    new-instance v13, LK/l1;

    .line 816
    .line 817
    invoke-direct {v13, v0, v3}, LK/l1;-><init>(Ljava/lang/Object;I)V

    .line 818
    .line 819
    .line 820
    invoke-virtual {v11, v13}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 821
    .line 822
    .line 823
    :cond_17
    move-object/from16 v32, v13

    .line 824
    .line 825
    check-cast v32, Loi/a;

    .line 826
    .line 827
    invoke-virtual {v11, v15}, Lz0/q;->Y(Z)V

    .line 828
    .line 829
    .line 830
    iget-object v13, v1, LB7/e;->a:Lz0/C0;

    .line 831
    .line 832
    invoke-virtual {v13}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 833
    .line 834
    .line 835
    move-result-object v13

    .line 836
    check-cast v13, LB7/d;

    .line 837
    .line 838
    const v15, 0x7f22bb40

    .line 839
    .line 840
    .line 841
    invoke-virtual {v11, v15}, Lz0/q;->P(I)V

    .line 842
    .line 843
    .line 844
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 845
    .line 846
    .line 847
    move-result-object v15

    .line 848
    if-ne v15, v2, :cond_18

    .line 849
    .line 850
    new-instance v15, LAa/e;

    .line 851
    .line 852
    const/4 v3, 0x4

    .line 853
    invoke-direct {v15, v1, v3}, LAa/e;-><init>(Ljava/lang/Object;I)V

    .line 854
    .line 855
    .line 856
    invoke-static {v15}, LC4/f;->f(Loi/a;)Lz0/M;

    .line 857
    .line 858
    .line 859
    move-result-object v15

    .line 860
    invoke-virtual {v11, v15}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 861
    .line 862
    .line 863
    :cond_18
    check-cast v15, Lz0/D1;

    .line 864
    .line 865
    const/4 v3, 0x0

    .line 866
    invoke-virtual {v11, v3}, Lz0/q;->Y(Z)V

    .line 867
    .line 868
    .line 869
    invoke-interface {v10}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 870
    .line 871
    .line 872
    move-result-object v3

    .line 873
    check-cast v3, LB7/i;

    .line 874
    .line 875
    iget-boolean v3, v3, LB7/i;->e:Z

    .line 876
    .line 877
    invoke-interface {v15}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 878
    .line 879
    .line 880
    move-result-object v20

    .line 881
    check-cast v20, Ljava/lang/Boolean;

    .line 882
    .line 883
    move/from16 v33, v7

    .line 884
    .line 885
    invoke-virtual/range {v20 .. v20}, Ljava/lang/Boolean;->booleanValue()Z

    .line 886
    .line 887
    .line 888
    move-result v7

    .line 889
    move-object/from16 v20, v9

    .line 890
    .line 891
    const v9, 0x7f22c66a

    .line 892
    .line 893
    .line 894
    invoke-virtual {v11, v9}, Lz0/q;->P(I)V

    .line 895
    .line 896
    .line 897
    invoke-virtual {v11, v13}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 898
    .line 899
    .line 900
    move-result v9

    .line 901
    invoke-virtual {v11, v3}, Lz0/q;->c(Z)Z

    .line 902
    .line 903
    .line 904
    move-result v3

    .line 905
    or-int/2addr v3, v9

    .line 906
    invoke-virtual {v11, v7}, Lz0/q;->c(Z)Z

    .line 907
    .line 908
    .line 909
    move-result v7

    .line 910
    or-int/2addr v3, v7

    .line 911
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 912
    .line 913
    .line 914
    move-result-object v7

    .line 915
    if-nez v3, :cond_19

    .line 916
    .line 917
    if-ne v7, v2, :cond_1f

    .line 918
    .line 919
    :cond_19
    invoke-interface {v10}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 920
    .line 921
    .line 922
    move-result-object v3

    .line 923
    check-cast v3, LB7/i;

    .line 924
    .line 925
    iget-boolean v3, v3, LB7/i;->e:Z

    .line 926
    .line 927
    invoke-interface {v15}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 928
    .line 929
    .line 930
    move-result-object v7

    .line 931
    check-cast v7, Ljava/lang/Boolean;

    .line 932
    .line 933
    invoke-virtual {v7}, Ljava/lang/Boolean;->booleanValue()Z

    .line 934
    .line 935
    .line 936
    move-result v39

    .line 937
    new-instance v34, LB7/f;

    .line 938
    .line 939
    const-string v7, ""

    .line 940
    .line 941
    if-eqz v13, :cond_1b

    .line 942
    .line 943
    invoke-interface {v13}, LB7/d;->getTitle()Ljava/lang/String;

    .line 944
    .line 945
    .line 946
    move-result-object v9

    .line 947
    if-nez v9, :cond_1a

    .line 948
    .line 949
    goto :goto_10

    .line 950
    :cond_1a
    move-object/from16 v35, v9

    .line 951
    .line 952
    goto :goto_11

    .line 953
    :cond_1b
    :goto_10
    move-object/from16 v35, v7

    .line 954
    .line 955
    :goto_11
    if-eqz v13, :cond_1d

    .line 956
    .line 957
    invoke-interface {v13}, LB7/d;->getSubtitle()Ljava/lang/String;

    .line 958
    .line 959
    .line 960
    move-result-object v9

    .line 961
    if-nez v9, :cond_1c

    .line 962
    .line 963
    goto :goto_12

    .line 964
    :cond_1c
    move-object/from16 v36, v9

    .line 965
    .line 966
    goto :goto_13

    .line 967
    :cond_1d
    :goto_12
    move-object/from16 v36, v7

    .line 968
    .line 969
    :goto_13
    if-eqz v13, :cond_1e

    .line 970
    .line 971
    invoke-interface {v13}, LB7/d;->isExplicit()Z

    .line 972
    .line 973
    .line 974
    move-result v7

    .line 975
    const/4 v10, 0x1

    .line 976
    if-ne v7, v10, :cond_1e

    .line 977
    .line 978
    move/from16 v37, v3

    .line 979
    .line 980
    const/16 v38, 0x1

    .line 981
    .line 982
    goto :goto_14

    .line 983
    :cond_1e
    move/from16 v37, v3

    .line 984
    .line 985
    const/16 v38, 0x0

    .line 986
    .line 987
    :goto_14
    invoke-direct/range {v34 .. v39}, LB7/f;-><init>(Ljava/lang/String;Ljava/lang/String;ZZZ)V

    .line 988
    .line 989
    .line 990
    move-object/from16 v7, v34

    .line 991
    .line 992
    invoke-virtual {v11, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 993
    .line 994
    .line 995
    :cond_1f
    check-cast v7, LB7/f;

    .line 996
    .line 997
    const v3, 0x7f22e93d

    .line 998
    .line 999
    .line 1000
    const/4 v15, 0x0

    .line 1001
    invoke-static {v3, v11, v15}, LJ3/C;->d(ILz0/q;Z)Ljava/lang/Object;

    .line 1002
    .line 1003
    .line 1004
    move-result-object v3

    .line 1005
    if-ne v3, v2, :cond_20

    .line 1006
    .line 1007
    new-instance v27, LB7/c;

    .line 1008
    .line 1009
    new-instance v3, LAa/f;

    .line 1010
    .line 1011
    const/4 v10, 0x5

    .line 1012
    invoke-direct {v3, v0, v10}, LAa/f;-><init>(Ljava/lang/Object;I)V

    .line 1013
    .line 1014
    .line 1015
    new-instance v9, Lcom/apple/android/music/collection2/fragment/c;

    .line 1016
    .line 1017
    invoke-direct {v9, v0, v15, v1}, Lcom/apple/android/music/collection2/fragment/c;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 1018
    .line 1019
    .line 1020
    move-object/from16 v28, v3

    .line 1021
    .line 1022
    move-object/from16 v29, v9

    .line 1023
    .line 1024
    invoke-direct/range {v27 .. v32}, LB7/c;-><init>(LAa/f;Lcom/apple/android/music/collection2/fragment/c;Loi/a;Loi/a;Loi/a;)V

    .line 1025
    .line 1026
    .line 1027
    move-object/from16 v3, v27

    .line 1028
    .line 1029
    invoke-virtual {v11, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 1030
    .line 1031
    .line 1032
    :cond_20
    check-cast v3, LB7/c;

    .line 1033
    .line 1034
    invoke-virtual {v11, v15}, Lz0/q;->Y(Z)V

    .line 1035
    .line 1036
    .line 1037
    instance-of v9, v13, LB7/d$a;

    .line 1038
    .line 1039
    const/16 v27, 0x0

    .line 1040
    .line 1041
    if-eqz v9, :cond_21

    .line 1042
    .line 1043
    move-object v9, v13

    .line 1044
    check-cast v9, LB7/d$a;

    .line 1045
    .line 1046
    goto :goto_15

    .line 1047
    :cond_21
    move-object/from16 v9, v27

    .line 1048
    .line 1049
    :goto_15
    if-eqz v9, :cond_22

    .line 1050
    .line 1051
    iget-boolean v10, v9, LB7/d$a;->e:Z

    .line 1052
    .line 1053
    const/4 v15, 0x1

    .line 1054
    if-ne v10, v15, :cond_22

    .line 1055
    .line 1056
    const v9, 0x7f236ccf

    .line 1057
    .line 1058
    .line 1059
    const v10, 0x7f140b85

    .line 1060
    .line 1061
    .line 1062
    const/4 v15, 0x0

    .line 1063
    invoke-static {v11, v9, v10, v11, v15}, LI/W;->c(Lz0/q;IILz0/q;Z)Ljava/lang/String;

    .line 1064
    .line 1065
    .line 1066
    move-result-object v9

    .line 1067
    goto :goto_18

    .line 1068
    :cond_22
    if-eqz v9, :cond_23

    .line 1069
    .line 1070
    iget-object v10, v9, LB7/d$a;->c:Ljava/lang/String;

    .line 1071
    .line 1072
    goto :goto_16

    .line 1073
    :cond_23
    move-object/from16 v10, v27

    .line 1074
    .line 1075
    :goto_16
    if-eqz v10, :cond_24

    .line 1076
    .line 1077
    iget-object v10, v9, LB7/d$a;->d:Ljava/lang/String;

    .line 1078
    .line 1079
    if-eqz v10, :cond_24

    .line 1080
    .line 1081
    const v10, 0x7f237e28

    .line 1082
    .line 1083
    .line 1084
    invoke-virtual {v11, v10}, Lz0/q;->P(I)V

    .line 1085
    .line 1086
    .line 1087
    iget-object v10, v9, LB7/d$a;->c:Ljava/lang/String;

    .line 1088
    .line 1089
    iget-object v9, v9, LB7/d$a;->d:Ljava/lang/String;

    .line 1090
    .line 1091
    filled-new-array {v10, v9}, [Ljava/lang/Object;

    .line 1092
    .line 1093
    .line 1094
    move-result-object v9

    .line 1095
    const v10, 0x7f140351

    .line 1096
    .line 1097
    .line 1098
    invoke-static {v10, v9, v11}, LO1/q;->r(I[Ljava/lang/Object;Lz0/n;)Ljava/lang/String;

    .line 1099
    .line 1100
    .line 1101
    move-result-object v9

    .line 1102
    const/4 v15, 0x0

    .line 1103
    invoke-virtual {v11, v15}, Lz0/q;->Y(Z)V

    .line 1104
    .line 1105
    .line 1106
    goto :goto_18

    .line 1107
    :cond_24
    if-eqz v9, :cond_25

    .line 1108
    .line 1109
    iget-object v10, v9, LB7/d$a;->c:Ljava/lang/String;

    .line 1110
    .line 1111
    goto :goto_17

    .line 1112
    :cond_25
    move-object/from16 v10, v27

    .line 1113
    .line 1114
    :goto_17
    if-eqz v10, :cond_26

    .line 1115
    .line 1116
    const v10, 0x7f23912d

    .line 1117
    .line 1118
    .line 1119
    invoke-virtual {v11, v10}, Lz0/q;->P(I)V

    .line 1120
    .line 1121
    .line 1122
    const/4 v15, 0x0

    .line 1123
    invoke-virtual {v11, v15}, Lz0/q;->Y(Z)V

    .line 1124
    .line 1125
    .line 1126
    iget-object v9, v9, LB7/d$a;->c:Ljava/lang/String;

    .line 1127
    .line 1128
    goto :goto_18

    .line 1129
    :cond_26
    const/4 v15, 0x0

    .line 1130
    const v10, 0x654f340f

    .line 1131
    .line 1132
    .line 1133
    invoke-virtual {v11, v10}, Lz0/q;->P(I)V

    .line 1134
    .line 1135
    .line 1136
    invoke-virtual {v11, v15}, Lz0/q;->Y(Z)V

    .line 1137
    .line 1138
    .line 1139
    if-eqz v9, :cond_27

    .line 1140
    .line 1141
    iget-object v9, v9, LB7/d$a;->d:Ljava/lang/String;

    .line 1142
    .line 1143
    goto :goto_18

    .line 1144
    :cond_27
    move-object/from16 v9, v27

    .line 1145
    .line 1146
    :goto_18
    if-eqz v13, :cond_28

    .line 1147
    .line 1148
    invoke-interface {v13}, LB7/d;->getAudioTraits()Ljava/lang/Integer;

    .line 1149
    .line 1150
    .line 1151
    move-result-object v10

    .line 1152
    goto :goto_19

    .line 1153
    :cond_28
    move-object/from16 v10, v27

    .line 1154
    .line 1155
    :goto_19
    const v15, 0x7f23a93c

    .line 1156
    .line 1157
    .line 1158
    invoke-virtual {v11, v15}, Lz0/q;->P(I)V

    .line 1159
    .line 1160
    .line 1161
    invoke-virtual {v11, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 1162
    .line 1163
    .line 1164
    move-result v15

    .line 1165
    invoke-virtual {v11, v12}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 1166
    .line 1167
    .line 1168
    move-result v17

    .line 1169
    or-int v15, v15, v17

    .line 1170
    .line 1171
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 1172
    .line 1173
    .line 1174
    move-result-object v1

    .line 1175
    if-nez v15, :cond_29

    .line 1176
    .line 1177
    if-ne v1, v2, :cond_2a

    .line 1178
    .line 1179
    :cond_29
    new-instance v1, LAa/i;

    .line 1180
    .line 1181
    const/4 v15, 0x4

    .line 1182
    invoke-direct {v1, v0, v15, v12}, LAa/i;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 1183
    .line 1184
    .line 1185
    invoke-virtual {v11, v1}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 1186
    .line 1187
    .line 1188
    :cond_2a
    check-cast v1, Loi/l;

    .line 1189
    .line 1190
    const/4 v15, 0x0

    .line 1191
    invoke-virtual {v11, v15}, Lz0/q;->Y(Z)V

    .line 1192
    .line 1193
    .line 1194
    invoke-static {v1, v11}, LC4/f;->j(Ljava/lang/Object;Lz0/n;)Lz0/t0;

    .line 1195
    .line 1196
    .line 1197
    move-result-object v1

    .line 1198
    new-instance v15, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$e;

    .line 1199
    .line 1200
    invoke-direct {v15, v9, v10, v4, v1}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$e;-><init>(Ljava/lang/String;Ljava/lang/Integer;Lv7/F;Lz0/t0;)V

    .line 1201
    .line 1202
    .line 1203
    const v1, 0x10f3e5c1

    .line 1204
    .line 1205
    .line 1206
    const/4 v10, 0x1

    .line 1207
    invoke-static {v1, v10, v15, v11}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 1208
    .line 1209
    .line 1210
    move-result-object v1

    .line 1211
    if-eqz v13, :cond_2b

    .line 1212
    .line 1213
    invoke-interface {v13}, LB7/d;->a()Ljava/lang/String;

    .line 1214
    .line 1215
    .line 1216
    move-result-object v9

    .line 1217
    goto :goto_1a

    .line 1218
    :cond_2b
    move-object/from16 v9, v27

    .line 1219
    .line 1220
    :goto_1a
    const v10, 0x7f242788

    .line 1221
    .line 1222
    .line 1223
    invoke-virtual {v11, v10}, Lz0/q;->P(I)V

    .line 1224
    .line 1225
    .line 1226
    if-nez v9, :cond_2c

    .line 1227
    .line 1228
    move-object/from16 v9, v27

    .line 1229
    .line 1230
    const/4 v15, 0x0

    .line 1231
    goto :goto_1b

    .line 1232
    :cond_2c
    sget-object v10, Lv7/E;->a:LO0/i;

    .line 1233
    .line 1234
    const v10, 0x5e554e06

    .line 1235
    .line 1236
    .line 1237
    invoke-virtual {v11, v10}, Lz0/q;->P(I)V

    .line 1238
    .line 1239
    .line 1240
    sget-object v10, LRb/n;->e:Lz0/E1;

    .line 1241
    .line 1242
    invoke-virtual {v11, v10}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 1243
    .line 1244
    .line 1245
    move-result-object v10

    .line 1246
    check-cast v10, Lbc/g;

    .line 1247
    .line 1248
    iget-object v10, v10, Lbc/g;->t:Lg8/a;

    .line 1249
    .line 1250
    invoke-static {v9, v10, v11}, Lg8/c;->b(Ljava/lang/String;Lg8/a;Lz0/n;)Lz1/c;

    .line 1251
    .line 1252
    .line 1253
    move-result-object v9

    .line 1254
    const/4 v15, 0x0

    .line 1255
    invoke-virtual {v11, v15}, Lz0/q;->Y(Z)V

    .line 1256
    .line 1257
    .line 1258
    :goto_1b
    invoke-virtual {v11, v15}, Lz0/q;->Y(Z)V

    .line 1259
    .line 1260
    .line 1261
    const v10, 0x7f243920    # 2.1829E38f

    .line 1262
    .line 1263
    .line 1264
    invoke-virtual {v11, v10}, Lz0/q;->P(I)V

    .line 1265
    .line 1266
    .line 1267
    if-nez v9, :cond_2d

    .line 1268
    .line 1269
    move-object/from16 v9, v27

    .line 1270
    .line 1271
    goto :goto_1c

    .line 1272
    :cond_2d
    new-instance v10, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$f;

    .line 1273
    .line 1274
    invoke-direct {v10, v9, v4, v3}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$f;-><init>(Lz1/c;Lv7/F;LB7/c;)V

    .line 1275
    .line 1276
    .line 1277
    const v9, -0x54fc0287

    .line 1278
    .line 1279
    .line 1280
    const/4 v15, 0x1

    .line 1281
    invoke-static {v9, v15, v10, v11}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 1282
    .line 1283
    .line 1284
    move-result-object v9

    .line 1285
    const/4 v15, 0x0

    .line 1286
    :goto_1c
    invoke-virtual {v11, v15}, Lz0/q;->Y(Z)V

    .line 1287
    .line 1288
    .line 1289
    shr-int/lit8 v10, v19, 0x9

    .line 1290
    .line 1291
    const/16 v23, 0xe

    .line 1292
    .line 1293
    and-int/lit8 v10, v10, 0xe

    .line 1294
    .line 1295
    shr-int/lit8 v15, v19, 0x12

    .line 1296
    .line 1297
    and-int/lit8 v15, v15, 0x70

    .line 1298
    .line 1299
    or-int/2addr v10, v15

    .line 1300
    invoke-virtual {v0, v6, v11, v10}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->u1(Lt7/e;Lz0/n;I)V

    .line 1301
    .line 1302
    .line 1303
    invoke-interface/range {p8 .. p8}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 1304
    .line 1305
    .line 1306
    move-result-object v10

    .line 1307
    check-cast v10, Ljava/lang/String;

    .line 1308
    .line 1309
    if-eqz v10, :cond_2e

    .line 1310
    .line 1311
    if-eqz v33, :cond_2e

    .line 1312
    .line 1313
    invoke-virtual {v10}, Ljava/lang/String;->length()I

    .line 1314
    .line 1315
    .line 1316
    move-result v15

    .line 1317
    if-lez v15, :cond_2e

    .line 1318
    .line 1319
    goto :goto_1d

    .line 1320
    :cond_2e
    move-object/from16 v10, v27

    .line 1321
    .line 1322
    :goto_1d
    const v15, 0x7f2474f9

    .line 1323
    .line 1324
    .line 1325
    invoke-virtual {v11, v15}, Lz0/q;->P(I)V

    .line 1326
    .line 1327
    .line 1328
    if-nez v10, :cond_2f

    .line 1329
    .line 1330
    move-object/from16 v26, v27

    .line 1331
    .line 1332
    const/4 v0, 0x1

    .line 1333
    :goto_1e
    const/4 v15, 0x0

    .line 1334
    goto :goto_1f

    .line 1335
    :cond_2f
    new-instance v15, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$d;

    .line 1336
    .line 1337
    invoke-direct {v15, v10, v8, v0, v5}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$d;-><init>(Ljava/lang/String;LRb/d;Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;LN8/q;)V

    .line 1338
    .line 1339
    .line 1340
    const v10, 0x775822fe

    .line 1341
    .line 1342
    .line 1343
    const/4 v0, 0x1

    .line 1344
    invoke-static {v10, v0, v15, v11}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 1345
    .line 1346
    .line 1347
    move-result-object v10

    .line 1348
    move-object/from16 v26, v10

    .line 1349
    .line 1350
    goto :goto_1e

    .line 1351
    :goto_1f
    invoke-virtual {v11, v15}, Lz0/q;->Y(Z)V

    .line 1352
    .line 1353
    .line 1354
    invoke-interface/range {p3 .. p3}, Ljava/util/List;->isEmpty()Z

    .line 1355
    .line 1356
    .line 1357
    move-result v10

    .line 1358
    if-eqz v10, :cond_30

    .line 1359
    .line 1360
    const v10, 0x657f0a26

    .line 1361
    .line 1362
    .line 1363
    invoke-virtual {v11, v10}, Lz0/q;->P(I)V

    .line 1364
    .line 1365
    .line 1366
    sget-object v10, LSb/v;->a:LSb/v;

    .line 1367
    .line 1368
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1369
    .line 1370
    .line 1371
    const/4 v10, 0x0

    .line 1372
    const/16 v15, 0x30

    .line 1373
    .line 1374
    invoke-static {v10, v11, v15, v0}, LSb/v;->d(FLz0/n;II)LS/T0;

    .line 1375
    .line 1376
    .line 1377
    move-result-object v10

    .line 1378
    const/4 v15, 0x0

    .line 1379
    const/16 v16, 0x0

    .line 1380
    .line 1381
    move-object/from16 v17, v13

    .line 1382
    .line 1383
    const/4 v13, 0x0

    .line 1384
    const/16 v18, 0xd

    .line 1385
    .line 1386
    move-object v14, v10

    .line 1387
    move v10, v0

    .line 1388
    move-object v0, v12

    .line 1389
    move-object v12, v14

    .line 1390
    move-object/from16 v14, v17

    .line 1391
    .line 1392
    move-object/from16 v17, v11

    .line 1393
    .line 1394
    move-object v11, v14

    .line 1395
    move/from16 v14, p6

    .line 1396
    .line 1397
    const/16 v24, 0x3

    .line 1398
    .line 1399
    invoke-static/range {v12 .. v18}, Lcom/apple/android/music/utils/ExtensionsKt;->e(LS/R0;FFFFLz0/n;I)LS/T0;

    .line 1400
    .line 1401
    .line 1402
    move-result-object v12

    .line 1403
    move-object/from16 v13, v17

    .line 1404
    .line 1405
    const/4 v14, 0x0

    .line 1406
    invoke-virtual {v13, v14}, Lz0/q;->Y(Z)V

    .line 1407
    .line 1408
    .line 1409
    move v10, v14

    .line 1410
    :goto_20
    move-object/from16 v18, v12

    .line 1411
    .line 1412
    move-object v12, v0

    .line 1413
    goto :goto_21

    .line 1414
    :cond_30
    move-object v10, v13

    .line 1415
    move-object v13, v11

    .line 1416
    move-object v11, v10

    .line 1417
    move v10, v0

    .line 1418
    move-object v0, v12

    .line 1419
    const/4 v14, 0x0

    .line 1420
    const/16 v24, 0x3

    .line 1421
    .line 1422
    const v12, 0x658072e3

    .line 1423
    .line 1424
    .line 1425
    invoke-virtual {v13, v12}, Lz0/q;->P(I)V

    .line 1426
    .line 1427
    .line 1428
    sget-object v12, LSb/v;->a:LSb/v;

    .line 1429
    .line 1430
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1431
    .line 1432
    .line 1433
    const/16 v15, 0x30

    .line 1434
    .line 1435
    invoke-static {v14, v13, v15, v10}, LSb/v;->g(ZLz0/n;II)LS/T0;

    .line 1436
    .line 1437
    .line 1438
    move-result-object v12

    .line 1439
    const/4 v15, 0x0

    .line 1440
    const/16 v16, 0x0

    .line 1441
    .line 1442
    move-object/from16 v17, v13

    .line 1443
    .line 1444
    const/4 v13, 0x0

    .line 1445
    const/16 v18, 0xd

    .line 1446
    .line 1447
    move v10, v14

    .line 1448
    move/from16 v14, p6

    .line 1449
    .line 1450
    invoke-static/range {v12 .. v18}, Lcom/apple/android/music/utils/ExtensionsKt;->e(LS/R0;FFFFLz0/n;I)LS/T0;

    .line 1451
    .line 1452
    .line 1453
    move-result-object v12

    .line 1454
    move-object/from16 v13, v17

    .line 1455
    .line 1456
    invoke-virtual {v13, v10}, Lz0/q;->Y(Z)V

    .line 1457
    .line 1458
    .line 1459
    goto :goto_20

    .line 1460
    :goto_21
    new-instance v0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$b;

    .line 1461
    .line 1462
    move/from16 v41, v10

    .line 1463
    .line 1464
    move-object v14, v12

    .line 1465
    move-object v12, v7

    .line 1466
    move-object v7, v9

    .line 1467
    iget-wide v9, v8, LRb/b;->b:J

    .line 1468
    .line 1469
    move-object/from16 v67, v2

    .line 1470
    .line 1471
    move-object/from16 v16, v8

    .line 1472
    .line 1473
    move-object v15, v11

    .line 1474
    move-object/from16 v65, v13

    .line 1475
    .line 1476
    move-object/from16 v66, v14

    .line 1477
    .line 1478
    move-object/from16 v14, v20

    .line 1479
    .line 1480
    move/from16 v17, v22

    .line 1481
    .line 1482
    const/16 v20, 0xc

    .line 1483
    .line 1484
    move-object/from16 v2, p0

    .line 1485
    .line 1486
    move-object/from16 v8, p7

    .line 1487
    .line 1488
    move-object v13, v1

    .line 1489
    move-object v11, v3

    .line 1490
    move-object v3, v5

    .line 1491
    move/from16 v5, v21

    .line 1492
    .line 1493
    move-object/from16 v1, p1

    .line 1494
    .line 1495
    invoke-direct/range {v0 .. v17}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$b;-><init>(LB7/e;Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;LN8/q;Lv7/F;ZLt7/e;LH0/h;Lmh/w;JLB7/c;LB7/f;LH0/h;Lz0/t0;LB7/d;LRb/d;Z)V

    .line 1496
    .line 1497
    .line 1498
    move-object v1, v2

    .line 1499
    move-object v2, v0

    .line 1500
    move-object v0, v1

    .line 1501
    move-object/from16 v1, v16

    .line 1502
    .line 1503
    const v3, 0x719d751f

    .line 1504
    .line 1505
    .line 1506
    move-object/from16 v13, v65

    .line 1507
    .line 1508
    const/4 v10, 0x1

    .line 1509
    invoke-static {v3, v10, v2, v13}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 1510
    .line 1511
    .line 1512
    move-result-object v2

    .line 1513
    const v3, 0x7f27903c

    .line 1514
    .line 1515
    .line 1516
    invoke-virtual {v13, v3}, Lz0/q;->P(I)V

    .line 1517
    .line 1518
    .line 1519
    move-object/from16 v9, p2

    .line 1520
    .line 1521
    if-nez v9, :cond_31

    .line 1522
    .line 1523
    move-object/from16 v3, v67

    .line 1524
    .line 1525
    const/4 v15, 0x0

    .line 1526
    :goto_22
    move-object/from16 v5, v27

    .line 1527
    .line 1528
    goto :goto_24

    .line 1529
    :cond_31
    const v3, -0xdae4631

    .line 1530
    .line 1531
    .line 1532
    invoke-virtual {v13, v3}, Lz0/q;->P(I)V

    .line 1533
    .line 1534
    .line 1535
    invoke-virtual {v13, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 1536
    .line 1537
    .line 1538
    move-result v3

    .line 1539
    invoke-virtual {v13, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 1540
    .line 1541
    .line 1542
    move-result v5

    .line 1543
    or-int/2addr v3, v5

    .line 1544
    invoke-virtual {v13, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 1545
    .line 1546
    .line 1547
    move-result v5

    .line 1548
    or-int/2addr v3, v5

    .line 1549
    move-object/from16 v12, v66

    .line 1550
    .line 1551
    invoke-virtual {v13, v12}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 1552
    .line 1553
    .line 1554
    move-result v5

    .line 1555
    or-int/2addr v3, v5

    .line 1556
    invoke-virtual {v13}, Lz0/q;->A()Ljava/lang/Object;

    .line 1557
    .line 1558
    .line 1559
    move-result-object v5

    .line 1560
    if-nez v3, :cond_32

    .line 1561
    .line 1562
    move-object/from16 v3, v67

    .line 1563
    .line 1564
    if-ne v5, v3, :cond_33

    .line 1565
    .line 1566
    goto :goto_23

    .line 1567
    :cond_32
    move-object/from16 v3, v67

    .line 1568
    .line 1569
    :goto_23
    new-instance v5, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$c;

    .line 1570
    .line 1571
    invoke-direct {v5, v1, v4, v9, v0}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$c;-><init>(LRb/d;Lv7/F;LA7/a$a;Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;)V

    .line 1572
    .line 1573
    .line 1574
    new-instance v1, LH0/h;

    .line 1575
    .line 1576
    const v4, 0x15a5af0c

    .line 1577
    .line 1578
    .line 1579
    invoke-direct {v1, v4, v5, v10}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 1580
    .line 1581
    .line 1582
    invoke-virtual {v13, v1}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 1583
    .line 1584
    .line 1585
    move-object v5, v1

    .line 1586
    :cond_33
    move-object/from16 v27, v5

    .line 1587
    .line 1588
    check-cast v27, Loi/p;

    .line 1589
    .line 1590
    const/4 v15, 0x0

    .line 1591
    invoke-virtual {v13, v15}, Lz0/q;->Y(Z)V

    .line 1592
    .line 1593
    .line 1594
    goto :goto_22

    .line 1595
    :goto_24
    invoke-virtual {v13, v15}, Lz0/q;->Y(Z)V

    .line 1596
    .line 1597
    .line 1598
    const v1, 0x7f28ef7b

    .line 1599
    .line 1600
    .line 1601
    invoke-virtual {v13, v1}, Lz0/q;->P(I)V

    .line 1602
    .line 1603
    .line 1604
    move-object/from16 v10, p3

    .line 1605
    .line 1606
    invoke-virtual {v13, v10}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 1607
    .line 1608
    .line 1609
    move-result v1

    .line 1610
    invoke-virtual {v13, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 1611
    .line 1612
    .line 1613
    move-result v4

    .line 1614
    or-int/2addr v1, v4

    .line 1615
    invoke-virtual {v13}, Lz0/q;->A()Ljava/lang/Object;

    .line 1616
    .line 1617
    .line 1618
    move-result-object v4

    .line 1619
    if-nez v1, :cond_34

    .line 1620
    .line 1621
    if-ne v4, v3, :cond_35

    .line 1622
    .line 1623
    :cond_34
    new-instance v4, LV/F;

    .line 1624
    .line 1625
    const/4 v3, 0x2

    .line 1626
    invoke-direct {v4, v10, v3, v0}, LV/F;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 1627
    .line 1628
    .line 1629
    invoke-virtual {v13, v4}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 1630
    .line 1631
    .line 1632
    :cond_35
    move-object v6, v4

    .line 1633
    check-cast v6, Loi/l;

    .line 1634
    .line 1635
    invoke-virtual {v13, v15}, Lz0/q;->Y(Z)V

    .line 1636
    .line 1637
    .line 1638
    shr-int/lit8 v1, v19, 0xc

    .line 1639
    .line 1640
    and-int/lit8 v1, v1, 0xe

    .line 1641
    .line 1642
    or-int/lit16 v1, v1, 0xc00

    .line 1643
    .line 1644
    const/high16 v3, 0x380000

    .line 1645
    .line 1646
    shr-int/lit8 v4, v19, 0x3

    .line 1647
    .line 1648
    and-int/2addr v3, v4

    .line 1649
    or-int v8, v1, v3

    .line 1650
    .line 1651
    move-object/from16 v1, p5

    .line 1652
    .line 1653
    move-object v4, v2

    .line 1654
    move-object v7, v13

    .line 1655
    move-object/from16 v2, v18

    .line 1656
    .line 1657
    move-object/from16 v3, v26

    .line 1658
    .line 1659
    invoke-virtual/range {v0 .. v8}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->v1(LU/L;LS/T0;LH0/h;LH0/h;Loi/p;Loi/l;Lz0/n;I)V

    .line 1660
    .line 1661
    .line 1662
    :goto_25
    invoke-virtual {v13}, Lz0/q;->a0()Lz0/S0;

    .line 1663
    .line 1664
    .line 1665
    move-result-object v11

    .line 1666
    if-eqz v11, :cond_36

    .line 1667
    .line 1668
    new-instance v0, Lcom/apple/android/music/collection2/fragment/d;

    .line 1669
    .line 1670
    move-object/from16 v1, p0

    .line 1671
    .line 1672
    move-object/from16 v2, p1

    .line 1673
    .line 1674
    move-object/from16 v5, p4

    .line 1675
    .line 1676
    move-object/from16 v6, p5

    .line 1677
    .line 1678
    move/from16 v7, p6

    .line 1679
    .line 1680
    move-object/from16 v8, p7

    .line 1681
    .line 1682
    move-object v3, v9

    .line 1683
    move-object v4, v10

    .line 1684
    move/from16 v9, p9

    .line 1685
    .line 1686
    invoke-direct/range {v0 .. v9}, Lcom/apple/android/music/collection2/fragment/d;-><init>(Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;LB7/e;LA7/a$a;Ljava/util/List;Lt7/e;LU/L;FLmh/w;I)V

    .line 1687
    .line 1688
    .line 1689
    iput-object v0, v11, Lz0/S0;->d:Loi/p;

    .line 1690
    .line 1691
    :cond_36
    return-void
.end method

.method public final x1(Lmh/w;LRb/d;Lz0/n;I)V
    .locals 6

    .line 1
    sget-object v0, LS/q;->a:LS/q;

    .line 2
    .line 3
    const v1, -0x788e08b6

    .line 4
    .line 5
    .line 6
    invoke-interface {p3, v1}, Lz0/n;->i(I)Lz0/q;

    .line 7
    .line 8
    .line 9
    move-result-object p3

    .line 10
    invoke-virtual {p3, p1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    const/16 v1, 0x20

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/16 v1, 0x10

    .line 20
    .line 21
    :goto_0
    or-int/2addr v1, p4

    .line 22
    invoke-virtual {p3, p2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    if-eqz v2, :cond_1

    .line 27
    .line 28
    const/16 v2, 0x100

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_1
    const/16 v2, 0x80

    .line 32
    .line 33
    :goto_1
    or-int/2addr v1, v2

    .line 34
    and-int/lit16 v1, v1, 0x93

    .line 35
    .line 36
    const/16 v2, 0x92

    .line 37
    .line 38
    if-ne v1, v2, :cond_3

    .line 39
    .line 40
    invoke-virtual {p3}, Lz0/q;->j()Z

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    if-nez v1, :cond_2

    .line 45
    .line 46
    goto :goto_2

    .line 47
    :cond_2
    invoke-virtual {p3}, Lz0/q;->I()V

    .line 48
    .line 49
    .line 50
    goto :goto_3

    .line 51
    :cond_3
    :goto_2
    invoke-virtual {v0}, LS/q;->b()LO0/i;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    sget-object v1, Lt7/d;->PageBackground:Lt7/d;

    .line 56
    .line 57
    invoke-static {v0, p1, v1}, LGj/r;->c(LO0/i;Lmh/w;Lt7/d;)LO0/i;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    iget-wide v1, p2, LRb/b;->b:J

    .line 62
    .line 63
    sget-object v3, LV0/a0;->a:LV0/a0$a;

    .line 64
    .line 65
    invoke-static {v0, v1, v2, v3}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    const/4 v1, 0x0

    .line 70
    invoke-static {v0, p3, v1}, LS/l;->a(LO0/i;Lz0/n;I)V

    .line 71
    .line 72
    .line 73
    :goto_3
    invoke-virtual {p3}, Lz0/q;->a0()Lz0/S0;

    .line 74
    .line 75
    .line 76
    move-result-object p3

    .line 77
    if-eqz p3, :cond_4

    .line 78
    .line 79
    new-instance v0, Lcom/apple/android/music/collection2/fragment/a;

    .line 80
    .line 81
    const/4 v5, 0x0

    .line 82
    move-object v1, p0

    .line 83
    move-object v2, p1

    .line 84
    move-object v3, p2

    .line 85
    move v4, p4

    .line 86
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/collection2/fragment/a;-><init>(Lcom/apple/android/music/common/fragment/a;Ljava/lang/Object;Ljava/lang/Object;II)V

    .line 87
    .line 88
    .line 89
    iput-object v0, p3, Lz0/S0;->d:Loi/p;

    .line 90
    .line 91
    :cond_4
    return-void
.end method

.method public final y1()Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->a:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;

    .line 8
    .line 9
    return-object p0
.end method

.method public final z1()Lo7/E;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->b:Lai/t;

    .line 2
    .line 3
    invoke-virtual {p0}, Lai/t;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lo7/E;

    .line 8
    .line 9
    return-object p0
.end method
