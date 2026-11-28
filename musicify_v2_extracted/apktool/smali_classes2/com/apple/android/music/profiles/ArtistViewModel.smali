.class public final Lcom/apple/android/music/profiles/ArtistViewModel;
.super Lcom/apple/android/music/profiles/GenericProfileViewModel;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/profiles/ArtistViewModel$a;,
        Lcom/apple/android/music/profiles/ArtistViewModel$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010 \n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008\u0007\u0018\u0000 V2\u00020\u0001:\u0001WB)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\t\u0010\nJ$\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u000c\u001a\u00020\u000bH\u0082@\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0018\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u000bH\u0082@\u00a2\u0006\u0004\u0008\u0016\u0010\u0010J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u000eH\u0082@\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ$\u0010!\u001a\u0004\u0018\u00010 2\u0008\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0082@\u00a2\u0006\u0004\u0008!\u0010\"J\u0017\u0010$\u001a\u00020\u00152\u0006\u0010#\u001a\u00020\u0011H\u0002\u00a2\u0006\u0004\u0008$\u0010%J\u0019\u0010(\u001a\u00020\'2\u0008\u0010&\u001a\u0004\u0018\u00010\u0011H\u0002\u00a2\u0006\u0004\u0008(\u0010)J\u0017\u0010*\u001a\u00020\'2\u0006\u0010\u0014\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008*\u0010+J\u0017\u0010,\u001a\u00020\'2\u0006\u0010#\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u0008,\u0010)J\u001f\u0010/\u001a\u00020\'2\u0006\u0010.\u001a\u00020-2\u0006\u0010#\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u0008/\u00100J\u001d\u00103\u001a\u00020\'2\u0006\u00101\u001a\u00020\u000e2\u0006\u00102\u001a\u00020\u001e\u00a2\u0006\u0004\u00083\u00104J\u000f\u00105\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u00085\u00106J)\u0010=\u001a\u00020<2\u0006\u00107\u001a\u00020-2\u0006\u00109\u001a\u0002082\u0008\u0010;\u001a\u0004\u0018\u00010:H\u0016\u00a2\u0006\u0004\u0008=\u0010>J\u0011\u0010@\u001a\u0004\u0018\u00010?H\u0016\u00a2\u0006\u0004\u0008@\u0010AJ\u000f\u0010B\u001a\u00020\'H\u0014\u00a2\u0006\u0004\u0008B\u0010CR\u001a\u0010E\u001a\u0008\u0012\u0004\u0012\u00020\u000e0D8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008E\u0010FR\u001a\u0010G\u001a\u0008\u0012\u0004\u0012\u00020\u000e0D8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008G\u0010FR \u0010H\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008H\u0010IR \u0010J\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008J\u0010IR \u0010K\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008K\u0010IR\u0018\u0010M\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008M\u0010NR\u0018\u0010O\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008O\u0010NR\u0018\u0010P\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008P\u0010NR\u0018\u0010R\u001a\u0004\u0018\u00010Q8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008R\u0010SR\u0014\u0010T\u001a\u00020\u00178\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008T\u0010U\u00a8\u0006X"
    }
    d2 = {
        "Lcom/apple/android/music/profiles/ArtistViewModel;",
        "Lcom/apple/android/music/profiles/GenericProfileViewModel;",
        "Lcom/apple/android/music/viewmodel/a;",
        "activityLevelAttributesReaderInterface",
        "playerLevelAttributesReaderInterface",
        "Lcom/apple/android/music/library2/LibraryViewModel;",
        "libraryViewModel",
        "Lcom/apple/android/music/viewmodel/c;",
        "notifyActivityOfChanges",
        "<init>",
        "(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;)V",
        "Lcom/apple/android/music/profiles/GenericProfileViewModel$a;",
        "profileRequestType",
        "",
        "",
        "getQueryParams",
        "(Lcom/apple/android/music/profiles/GenericProfileViewModel$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "getQueryEntity",
        "()Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "requestProfileType",
        "Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;",
        "getQueryCmd",
        "LNj/D;",
        "getErrorHandler",
        "(Lcom/apple/android/music/profiles/GenericProfileViewModel$a;)LNj/D;",
        "getArtistID",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "LM6/d;",
        "itemInfo",
        "",
        "withQueryResults",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
        "queryLibraryEntityMetadata",
        "(LM6/d;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "mediaEntity",
        "queryCmdForArtistDetailPage",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;",
        "libraryArtistEntity",
        "",
        "mergeFavoriteAttributes",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V",
        "getPageResponse",
        "(Lcom/apple/android/music/profiles/GenericProfileViewModel$a;)V",
        "getArtistInFavorites",
        "Landroidx/lifecycle/C;",
        "lifecycle",
        "setArtistInFavorites",
        "(Landroidx/lifecycle/C;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V",
        "keyName",
        "isEnabled",
        "enableNewMusicNotifications",
        "(Ljava/lang/String;Z)V",
        "getPlayActivityFeatureName",
        "()Ljava/lang/String;",
        "viewLifecycleOwner",
        "Landroid/content/Context;",
        "context",
        "Lcom/apple/android/music/profiles/BaseProfileEpoxyController$b;",
        "controllerCallbacks",
        "Lcom/apple/android/music/profiles/BaseProfileEpoxyController;",
        "getEpoxyController",
        "(Landroidx/lifecycle/C;Landroid/content/Context;Lcom/apple/android/music/profiles/BaseProfileEpoxyController$b;)Lcom/apple/android/music/profiles/BaseProfileEpoxyController;",
        "LJ9/a;",
        "getPlaylistSession",
        "()LJ9/a;",
        "onCleared",
        "()V",
        "",
        "views",
        "Ljava/util/List;",
        "addedSongsLimitedViews",
        "artistParams",
        "Ljava/util/Map;",
        "addedSongsArtistParams",
        "defaultPlayableContentParams",
        "LNj/r0;",
        "artistPageRequestJob",
        "LNj/r0;",
        "isArtistFavoriteJob",
        "setFavoriteJob",
        "LAh/b;",
        "dispose",
        "LAh/b;",
        "artistDefaultPlayableErrorHandler",
        "LNj/D;",
        "Companion",
        "a",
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
.field public static final $stable:I = 0x8

.field public static final Companion:Lcom/apple/android/music/profiles/ArtistViewModel$a;

.field private static final TAG:Ljava/lang/String; = "ArtistViewModel"


# instance fields
.field private final addedSongsArtistParams:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final addedSongsLimitedViews:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final artistDefaultPlayableErrorHandler:LNj/D;

.field private artistPageRequestJob:LNj/r0;

.field private final artistParams:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final defaultPlayableContentParams:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private dispose:LAh/b;

.field private isArtistFavoriteJob:LNj/r0;

.field private setFavoriteJob:LNj/r0;

.field private final views:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/profiles/ArtistViewModel$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/profiles/ArtistViewModel;->Companion:Lcom/apple/android/music/profiles/ArtistViewModel$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;)V
    .locals 31

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const-string v1, "activityLevelAttributesReaderInterface"

    .line 4
    .line 5
    move-object/from16 v2, p1

    .line 6
    .line 7
    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const-string v1, "playerLevelAttributesReaderInterface"

    .line 11
    .line 12
    move-object/from16 v3, p2

    .line 13
    .line 14
    invoke-static {v3, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const-string v1, "notifyActivityOfChanges"

    .line 18
    .line 19
    move-object/from16 v4, p4

    .line 20
    .line 21
    invoke-static {v4, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    invoke-direct/range {p0 .. p4}, Lcom/apple/android/music/profiles/GenericProfileViewModel;-><init>(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;)V

    .line 25
    .line 26
    .line 27
    const-string v14, "appears-on-albums"

    .line 28
    .line 29
    const-string v15, "featured-release"

    .line 30
    .line 31
    const-string v2, "top-songs"

    .line 32
    .line 33
    const-string v3, "full-albums"

    .line 34
    .line 35
    const-string v4, "featured-albums"

    .line 36
    .line 37
    const-string v5, "top-music-videos"

    .line 38
    .line 39
    const-string v6, "featured-playlists"

    .line 40
    .line 41
    const-string v7, "latest-release"

    .line 42
    .line 43
    const-string v8, "singles"

    .line 44
    .line 45
    const-string v9, "live-albums"

    .line 46
    .line 47
    const-string v10, "compilation-albums"

    .line 48
    .line 49
    const-string v11, "more-to-hear"

    .line 50
    .line 51
    const-string v12, "more-to-see"

    .line 52
    .line 53
    const-string v13, "similar-artists"

    .line 54
    .line 55
    const-string v16, "radio-shows"

    .line 56
    .line 57
    const-string v17, "all-upcoming-concerts"

    .line 58
    .line 59
    filled-new-array/range {v2 .. v17}, [Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    invoke-static {v1}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    iput-object v1, v0, Lcom/apple/android/music/profiles/ArtistViewModel;->views:Ljava/util/List;

    .line 68
    .line 69
    const-string v8, "live-albums"

    .line 70
    .line 71
    const-string v9, "compilation-albums"

    .line 72
    .line 73
    const-string v2, "top-songs"

    .line 74
    .line 75
    const-string v3, "full-albums"

    .line 76
    .line 77
    const-string v4, "featured-albums"

    .line 78
    .line 79
    const-string v5, "featured-playlists"

    .line 80
    .line 81
    const-string v6, "latest-release"

    .line 82
    .line 83
    const-string v7, "singles"

    .line 84
    .line 85
    const-string v10, "appears-on-albums"

    .line 86
    .line 87
    const-string v11, "featured-release"

    .line 88
    .line 89
    filled-new-array/range {v2 .. v11}, [Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    invoke-static {v2}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 94
    .line 95
    .line 96
    move-result-object v2

    .line 97
    iput-object v2, v0, Lcom/apple/android/music/profiles/ArtistViewModel;->addedSongsLimitedViews:Ljava/util/List;

    .line 98
    .line 99
    const-string v5, "artistBio"

    .line 100
    .line 101
    const-string v6, "isGroup"

    .line 102
    .line 103
    const-string v3, "hero"

    .line 104
    .line 105
    const-string v4, "bornOrFormed"

    .line 106
    .line 107
    const-string v7, "editorialArtwork"

    .line 108
    .line 109
    const-string v8, "origin"

    .line 110
    .line 111
    filled-new-array/range {v3 .. v8}, [Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v3

    .line 115
    invoke-static {v3}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 116
    .line 117
    .line 118
    move-result-object v3

    .line 119
    move-object v4, v3

    .line 120
    check-cast v4, Ljava/lang/Iterable;

    .line 121
    .line 122
    const/4 v7, 0x0

    .line 123
    const/4 v8, 0x0

    .line 124
    const-string v5, ","

    .line 125
    .line 126
    const/4 v6, 0x0

    .line 127
    const/16 v9, 0x3e

    .line 128
    .line 129
    invoke-static/range {v4 .. v9}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v3

    .line 133
    new-instance v4, Lkotlin/Pair;

    .line 134
    .line 135
    const-string v5, "extend"

    .line 136
    .line 137
    invoke-direct {v4, v5, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 138
    .line 139
    .line 140
    new-instance v5, Lkotlin/Pair;

    .line 141
    .line 142
    const-string v3, "extend[artists]"

    .line 143
    .line 144
    const-string v6, "editorialVideo"

    .line 145
    .line 146
    invoke-direct {v5, v3, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 147
    .line 148
    .line 149
    new-instance v7, Lkotlin/Pair;

    .line 150
    .line 151
    const-string v8, "extend[albums]"

    .line 152
    .line 153
    invoke-direct {v7, v8, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 154
    .line 155
    .line 156
    move-object v8, v6

    .line 157
    move-object v6, v7

    .line 158
    new-instance v7, Lkotlin/Pair;

    .line 159
    .line 160
    const-string v9, "art[artists:url]"

    .line 161
    .line 162
    const-string v10, "c"

    .line 163
    .line 164
    invoke-direct {v7, v9, v10}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 165
    .line 166
    .line 167
    move-object v11, v1

    .line 168
    check-cast v11, Ljava/lang/Iterable;

    .line 169
    .line 170
    const/4 v14, 0x0

    .line 171
    const/4 v15, 0x0

    .line 172
    const-string v12, ","

    .line 173
    .line 174
    const/4 v13, 0x0

    .line 175
    const/16 v16, 0x3e

    .line 176
    .line 177
    invoke-static/range {v11 .. v16}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object v1

    .line 181
    move-object v11, v8

    .line 182
    new-instance v8, Lkotlin/Pair;

    .line 183
    .line 184
    const-string v12, "views"

    .line 185
    .line 186
    invoke-direct {v8, v12, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 187
    .line 188
    .line 189
    move-object v1, v9

    .line 190
    new-instance v9, Lkotlin/Pair;

    .line 191
    .line 192
    const-string v13, "limit[artists:view.top-songs]"

    .line 193
    .line 194
    const-string v14, "24"

    .line 195
    .line 196
    invoke-direct {v9, v13, v14}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 197
    .line 198
    .line 199
    move-object v15, v10

    .line 200
    new-instance v10, Lkotlin/Pair;

    .line 201
    .line 202
    move-object/from16 p1, v1

    .line 203
    .line 204
    const-string v1, "relate[songs]"

    .line 205
    .line 206
    move-object/from16 p2, v2

    .line 207
    .line 208
    const-string v2, "artists"

    .line 209
    .line 210
    invoke-direct {v10, v1, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 211
    .line 212
    .line 213
    move-object/from16 v16, v11

    .line 214
    .line 215
    new-instance v11, Lkotlin/Pair;

    .line 216
    .line 217
    move-object/from16 p3, v1

    .line 218
    .line 219
    const-string v1, "relate[music-videos]"

    .line 220
    .line 221
    invoke-direct {v11, v1, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 222
    .line 223
    .line 224
    move-object/from16 v17, v12

    .line 225
    .line 226
    new-instance v12, Lkotlin/Pair;

    .line 227
    .line 228
    move-object/from16 p4, v4

    .line 229
    .line 230
    const-string v4, "include[songs]"

    .line 231
    .line 232
    move-object/from16 v18, v1

    .line 233
    .line 234
    const-string v1, "albums"

    .line 235
    .line 236
    invoke-direct {v12, v4, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 237
    .line 238
    .line 239
    move-object v4, v13

    .line 240
    new-instance v13, Lkotlin/Pair;

    .line 241
    .line 242
    move-object/from16 v19, v1

    .line 243
    .line 244
    const-string v1, "omit[resource]"

    .line 245
    .line 246
    move-object/from16 v20, v3

    .line 247
    .line 248
    const-string v3, "autos"

    .line 249
    .line 250
    invoke-direct {v13, v1, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 251
    .line 252
    .line 253
    move-object/from16 v21, v4

    .line 254
    .line 255
    const-string v4, "venues"

    .line 256
    .line 257
    filled-new-array {v2, v4}, [Ljava/lang/String;

    .line 258
    .line 259
    .line 260
    move-result-object v4

    .line 261
    invoke-static {v4}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 262
    .line 263
    .line 264
    move-result-object v4

    .line 265
    move-object/from16 v22, v4

    .line 266
    .line 267
    check-cast v22, Ljava/lang/Iterable;

    .line 268
    .line 269
    const/16 v25, 0x0

    .line 270
    .line 271
    const/16 v26, 0x0

    .line 272
    .line 273
    const-string v23, ","

    .line 274
    .line 275
    const/16 v24, 0x0

    .line 276
    .line 277
    const/16 v27, 0x3e

    .line 278
    .line 279
    invoke-static/range {v22 .. v27}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 280
    .line 281
    .line 282
    move-result-object v4

    .line 283
    move-object/from16 v22, v14

    .line 284
    .line 285
    new-instance v14, Lkotlin/Pair;

    .line 286
    .line 287
    move-object/from16 v23, v5

    .line 288
    .line 289
    const-string v5, "include[concerts]"

    .line 290
    .line 291
    invoke-direct {v14, v5, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 292
    .line 293
    .line 294
    move-object v4, v15

    .line 295
    new-instance v15, Lkotlin/Pair;

    .line 296
    .line 297
    const-string v5, "extend[concerts]"

    .line 298
    .line 299
    move-object/from16 v24, v4

    .line 300
    .line 301
    const-string v4, "tickets"

    .line 302
    .line 303
    invoke-direct {v15, v5, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 304
    .line 305
    .line 306
    move-object v4, v3

    .line 307
    move-object/from16 v3, p1

    .line 308
    .line 309
    move-object/from16 p1, v4

    .line 310
    .line 311
    move-object/from16 v4, p4

    .line 312
    .line 313
    move-object/from16 v25, v1

    .line 314
    .line 315
    move-object/from16 p4, v2

    .line 316
    .line 317
    move-object/from16 v1, v16

    .line 318
    .line 319
    move-object/from16 v28, v17

    .line 320
    .line 321
    move-object/from16 v29, v21

    .line 322
    .line 323
    move-object/from16 v30, v22

    .line 324
    .line 325
    move-object/from16 v5, v23

    .line 326
    .line 327
    move-object/from16 v2, v24

    .line 328
    .line 329
    filled-new-array/range {v4 .. v15}, [Lkotlin/Pair;

    .line 330
    .line 331
    .line 332
    move-result-object v4

    .line 333
    invoke-static {v4}, Lbi/H;->t([Lkotlin/Pair;)Ljava/util/LinkedHashMap;

    .line 334
    .line 335
    .line 336
    move-result-object v4

    .line 337
    iput-object v4, v0, Lcom/apple/android/music/profiles/ArtistViewModel;->artistParams:Ljava/util/Map;

    .line 338
    .line 339
    new-instance v5, Lkotlin/Pair;

    .line 340
    .line 341
    move-object/from16 v4, v20

    .line 342
    .line 343
    invoke-direct {v5, v4, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 344
    .line 345
    .line 346
    new-instance v6, Lkotlin/Pair;

    .line 347
    .line 348
    invoke-direct {v6, v3, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 349
    .line 350
    .line 351
    move-object/from16 v7, p2

    .line 352
    .line 353
    check-cast v7, Ljava/lang/Iterable;

    .line 354
    .line 355
    const/4 v10, 0x0

    .line 356
    const/4 v11, 0x0

    .line 357
    const-string v8, ","

    .line 358
    .line 359
    const/4 v9, 0x0

    .line 360
    const/16 v12, 0x3e

    .line 361
    .line 362
    invoke-static/range {v7 .. v12}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 363
    .line 364
    .line 365
    move-result-object v1

    .line 366
    new-instance v7, Lkotlin/Pair;

    .line 367
    .line 368
    move-object/from16 v4, v28

    .line 369
    .line 370
    invoke-direct {v7, v4, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 371
    .line 372
    .line 373
    new-instance v8, Lkotlin/Pair;

    .line 374
    .line 375
    move-object/from16 v4, v29

    .line 376
    .line 377
    move-object/from16 v1, v30

    .line 378
    .line 379
    invoke-direct {v8, v4, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 380
    .line 381
    .line 382
    new-instance v9, Lkotlin/Pair;

    .line 383
    .line 384
    const-string v1, "limit[artists:view.nearby-upcoming-concerts]"

    .line 385
    .line 386
    const-string v4, "4"

    .line 387
    .line 388
    invoke-direct {v9, v1, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 389
    .line 390
    .line 391
    move-object/from16 v1, p4

    .line 392
    .line 393
    move-object/from16 v4, v19

    .line 394
    .line 395
    filled-new-array {v1, v4}, [Ljava/lang/String;

    .line 396
    .line 397
    .line 398
    move-result-object v4

    .line 399
    invoke-static {v4}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 400
    .line 401
    .line 402
    move-result-object v4

    .line 403
    move-object v10, v4

    .line 404
    check-cast v10, Ljava/lang/Iterable;

    .line 405
    .line 406
    const/4 v13, 0x0

    .line 407
    const/4 v14, 0x0

    .line 408
    const-string v11, ","

    .line 409
    .line 410
    const/4 v12, 0x0

    .line 411
    const/16 v15, 0x3e

    .line 412
    .line 413
    invoke-static/range {v10 .. v15}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 414
    .line 415
    .line 416
    move-result-object v4

    .line 417
    new-instance v10, Lkotlin/Pair;

    .line 418
    .line 419
    move-object/from16 v11, p3

    .line 420
    .line 421
    invoke-direct {v10, v11, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 422
    .line 423
    .line 424
    new-instance v11, Lkotlin/Pair;

    .line 425
    .line 426
    move-object/from16 v4, v18

    .line 427
    .line 428
    invoke-direct {v11, v4, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 429
    .line 430
    .line 431
    new-instance v12, Lkotlin/Pair;

    .line 432
    .line 433
    move-object/from16 v4, p1

    .line 434
    .line 435
    move-object/from16 v1, v25

    .line 436
    .line 437
    invoke-direct {v12, v1, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 438
    .line 439
    .line 440
    filled-new-array/range {v5 .. v12}, [Lkotlin/Pair;

    .line 441
    .line 442
    .line 443
    move-result-object v5

    .line 444
    invoke-static {v5}, Lbi/H;->t([Lkotlin/Pair;)Ljava/util/LinkedHashMap;

    .line 445
    .line 446
    .line 447
    move-result-object v5

    .line 448
    iput-object v5, v0, Lcom/apple/android/music/profiles/ArtistViewModel;->addedSongsArtistParams:Ljava/util/Map;

    .line 449
    .line 450
    new-instance v5, Lkotlin/Pair;

    .line 451
    .line 452
    invoke-direct {v5, v3, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 453
    .line 454
    .line 455
    new-instance v2, Lkotlin/Pair;

    .line 456
    .line 457
    const-string v3, "include"

    .line 458
    .line 459
    const-string v6, "default-playable-content"

    .line 460
    .line 461
    invoke-direct {v2, v3, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 462
    .line 463
    .line 464
    new-instance v3, Lkotlin/Pair;

    .line 465
    .line 466
    invoke-direct {v3, v1, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 467
    .line 468
    .line 469
    filled-new-array {v5, v2, v3}, [Lkotlin/Pair;

    .line 470
    .line 471
    .line 472
    move-result-object v1

    .line 473
    invoke-static {v1}, Lbi/H;->t([Lkotlin/Pair;)Ljava/util/LinkedHashMap;

    .line 474
    .line 475
    .line 476
    move-result-object v1

    .line 477
    iput-object v1, v0, Lcom/apple/android/music/profiles/ArtistViewModel;->defaultPlayableContentParams:Ljava/util/Map;

    .line 478
    .line 479
    new-instance v1, Lcom/apple/android/music/profiles/ArtistViewModel$l;

    .line 480
    .line 481
    invoke-direct {v1, v0}, Lcom/apple/android/music/profiles/ArtistViewModel$l;-><init>(Lcom/apple/android/music/profiles/ArtistViewModel;)V

    .line 482
    .line 483
    .line 484
    iput-object v1, v0, Lcom/apple/android/music/profiles/ArtistViewModel;->artistDefaultPlayableErrorHandler:LNj/D;

    .line 485
    .line 486
    return-void
.end method

.method public static final synthetic access$getArtistID(Lcom/apple/android/music/profiles/ArtistViewModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/profiles/ArtistViewModel;->getArtistID(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getQueryCmd(Lcom/apple/android/music/profiles/ArtistViewModel;Lcom/apple/android/music/profiles/GenericProfileViewModel$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/profiles/ArtistViewModel;->getQueryCmd(Lcom/apple/android/music/profiles/GenericProfileViewModel$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getQueryParams(Lcom/apple/android/music/profiles/ArtistViewModel;Lcom/apple/android/music/profiles/GenericProfileViewModel$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/profiles/ArtistViewModel;->getQueryParams(Lcom/apple/android/music/profiles/GenericProfileViewModel$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getTAG$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/profiles/ArtistViewModel;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$mergeFavoriteAttributes(Lcom/apple/android/music/profiles/ArtistViewModel;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/profiles/ArtistViewModel;->mergeFavoriteAttributes(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$queryCmdForArtistDetailPage(Lcom/apple/android/music/profiles/ArtistViewModel;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/profiles/ArtistViewModel;->queryCmdForArtistDetailPage(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$queryLibraryEntityMetadata(Lcom/apple/android/music/profiles/ArtistViewModel;LM6/d;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/profiles/ArtistViewModel;->queryLibraryEntityMetadata(LM6/d;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final getArtistID(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/profiles/ArtistViewModel$e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/apple/android/music/profiles/ArtistViewModel$e;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/profiles/ArtistViewModel$e;->c:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/profiles/ArtistViewModel$e;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/profiles/ArtistViewModel$e;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lcom/apple/android/music/profiles/ArtistViewModel$e;-><init>(Lcom/apple/android/music/profiles/ArtistViewModel;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lcom/apple/android/music/profiles/ArtistViewModel$e;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/profiles/ArtistViewModel$e;->c:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    const/4 v4, 0x0

    .line 33
    const/4 v5, 0x0

    .line 34
    if-eqz v2, :cond_2

    .line 35
    .line 36
    if-ne v2, v3, :cond_1

    .line 37
    .line 38
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_3

    .line 42
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    .line 46
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p0

    .line 50
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->getPersistentId()Ljava/lang/Long;

    .line 54
    .line 55
    .line 56
    new-instance p1, Lcom/apple/android/music/mediaapi/models/Artist;

    .line 57
    .line 58
    invoke-direct {p1}, Lcom/apple/android/music/mediaapi/models/Artist;-><init>()V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->getPersistentId()Ljava/lang/Long;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    if-eqz v2, :cond_a

    .line 66
    .line 67
    invoke-virtual {v2}, Ljava/lang/Number;->longValue()J

    .line 68
    .line 69
    .line 70
    move-result-wide v6

    .line 71
    invoke-virtual {p1, v6, v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setPersistentId(J)V

    .line 72
    .line 73
    .line 74
    sget-object v2, Lcom/apple/android/music/mediaapi/models/Type;->ARTISTS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 75
    .line 76
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    invoke-virtual {p1, v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setType(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    if-eqz v2, :cond_3

    .line 88
    .line 89
    check-cast v2, Lcom/apple/android/medialibrary/library/a;

    .line 90
    .line 91
    invoke-virtual {v2}, Lcom/apple/android/medialibrary/library/a;->r()Z

    .line 92
    .line 93
    .line 94
    move-result v2

    .line 95
    goto :goto_1

    .line 96
    :cond_3
    move v2, v5

    .line 97
    :goto_1
    if-eqz v2, :cond_a

    .line 98
    .line 99
    invoke-static {p1}, LC9/G;->u(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/util/ArrayList;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    if-eqz p1, :cond_4

    .line 104
    .line 105
    invoke-static {p1}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    check-cast p1, LM6/d;

    .line 110
    .line 111
    goto :goto_2

    .line 112
    :cond_4
    move-object p1, v4

    .line 113
    :goto_2
    iput v3, v0, Lcom/apple/android/music/profiles/ArtistViewModel$e;->c:I

    .line 114
    .line 115
    invoke-direct {p0, p1, v5, v0}, Lcom/apple/android/music/profiles/ArtistViewModel;->queryLibraryEntityMetadata(LM6/d;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    if-ne p1, v1, :cond_5

    .line 120
    .line 121
    return-object v1

    .line 122
    :cond_5
    :goto_3
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 123
    .line 124
    if-eqz p1, :cond_6

    .line 125
    .line 126
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 127
    .line 128
    .line 129
    move-result-object p0

    .line 130
    goto :goto_4

    .line 131
    :cond_6
    move-object p0, v4

    .line 132
    :goto_4
    if-eqz p0, :cond_9

    .line 133
    .line 134
    array-length p0, p0

    .line 135
    if-nez p0, :cond_7

    .line 136
    .line 137
    move p0, v3

    .line 138
    goto :goto_5

    .line 139
    :cond_7
    move p0, v5

    .line 140
    :goto_5
    if-eqz p0, :cond_8

    .line 141
    .line 142
    goto :goto_6

    .line 143
    :cond_8
    move v3, v5

    .line 144
    :cond_9
    :goto_6
    if-nez v3, :cond_a

    .line 145
    .line 146
    if-eqz p1, :cond_a

    .line 147
    .line 148
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 149
    .line 150
    .line 151
    move-result-object p0

    .line 152
    if-eqz p0, :cond_a

    .line 153
    .line 154
    aget-object p0, p0, v5

    .line 155
    .line 156
    if-eqz p0, :cond_a

    .line 157
    .line 158
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->catalogId()Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object p0

    .line 162
    return-object p0

    .line 163
    :cond_a
    return-object v4
.end method

.method private final getErrorHandler(Lcom/apple/android/music/profiles/GenericProfileViewModel$a;)LNj/D;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/profiles/ArtistViewModel$b;->a:[I

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    aget p1, v0, p1

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    if-eq p1, v0, :cond_2

    .line 11
    .line 12
    const/4 v0, 0x2

    .line 13
    if-eq p1, v0, :cond_1

    .line 14
    .line 15
    const/4 v0, 0x3

    .line 16
    if-ne p1, v0, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->getGenericProfileErrorHandler()LNj/D;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0

    .line 23
    :cond_0
    new-instance p0, Lai/n;

    .line 24
    .line 25
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 26
    .line 27
    .line 28
    throw p0

    .line 29
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/profiles/ArtistViewModel;->artistDefaultPlayableErrorHandler:LNj/D;

    .line 30
    .line 31
    return-object p0

    .line 32
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->getGenericProfileErrorHandler()LNj/D;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    return-object p0
.end method

.method private final getQueryCmd(Lcom/apple/android/music/profiles/GenericProfileViewModel$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/profiles/GenericProfileViewModel$a;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/apple/android/music/profiles/ArtistViewModel$h;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/android/music/profiles/ArtistViewModel$h;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/profiles/ArtistViewModel$h;->d:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/profiles/ArtistViewModel$h;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/profiles/ArtistViewModel$h;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/profiles/ArtistViewModel$h;-><init>(Lcom/apple/android/music/profiles/ArtistViewModel;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/apple/android/music/profiles/ArtistViewModel$h;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/profiles/ArtistViewModel$h;->d:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-object p0, v0, Lcom/apple/android/music/profiles/ArtistViewModel$h;->a:Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 37
    .line 38
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    .line 46
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p0

    .line 50
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    invoke-direct {p0}, Lcom/apple/android/music/profiles/ArtistViewModel;->getQueryEntity()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 54
    .line 55
    .line 56
    move-result-object p2

    .line 57
    new-instance v2, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 58
    .line 59
    invoke-direct {v2}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;-><init>()V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v2, p2}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->forEntity(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 63
    .line 64
    .line 65
    move-result-object p2

    .line 66
    iput-object p2, v0, Lcom/apple/android/music/profiles/ArtistViewModel$h;->a:Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 67
    .line 68
    iput v3, v0, Lcom/apple/android/music/profiles/ArtistViewModel$h;->d:I

    .line 69
    .line 70
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/profiles/ArtistViewModel;->getQueryParams(Lcom/apple/android/music/profiles/GenericProfileViewModel$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    if-ne p0, v1, :cond_3

    .line 75
    .line 76
    return-object v1

    .line 77
    :cond_3
    move-object v4, p2

    .line 78
    move-object p2, p0

    .line 79
    move-object p0, v4

    .line 80
    :goto_1
    check-cast p2, Ljava/util/Map;

    .line 81
    .line 82
    invoke-virtual {p0, p2}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withUrlQueryParams(Ljava/util/Map;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    new-instance p1, Ljava/lang/Integer;

    .line 87
    .line 88
    invoke-direct {p1, v3}, Ljava/lang/Integer;-><init>(I)V

    .line 89
    .line 90
    .line 91
    new-instance p2, Ljava/lang/Integer;

    .line 92
    .line 93
    const/4 v0, 0x2

    .line 94
    invoke-direct {p2, v0}, Ljava/lang/Integer;-><init>(I)V

    .line 95
    .line 96
    .line 97
    filled-new-array {p1, p2}, [Ljava/lang/Integer;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    invoke-static {p1}, Lbi/n;->q0([Ljava/lang/Object;)Ljava/util/Set;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withSources(Ljava/util/Set;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    new-instance p2, Ljava/lang/Integer;

    .line 110
    .line 111
    invoke-direct {p2, v3}, Ljava/lang/Integer;-><init>(I)V

    .line 112
    .line 113
    .line 114
    new-instance v1, Ljava/lang/Integer;

    .line 115
    .line 116
    invoke-direct {v1, v0}, Ljava/lang/Integer;-><init>(I)V

    .line 117
    .line 118
    .line 119
    new-instance v0, Ljava/lang/Integer;

    .line 120
    .line 121
    const/16 v2, 0x8

    .line 122
    .line 123
    invoke-direct {v0, v2}, Ljava/lang/Integer;-><init>(I)V

    .line 124
    .line 125
    .line 126
    filled-new-array {p2, v1, v0}, [Ljava/lang/Integer;

    .line 127
    .line 128
    .line 129
    move-result-object p2

    .line 130
    invoke-static {p2}, Lbi/n;->q0([Ljava/lang/Object;)Ljava/util/Set;

    .line 131
    .line 132
    .line 133
    move-result-object p2

    .line 134
    invoke-virtual {p1, p2}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withMergeStrategy(Ljava/util/Set;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 135
    .line 136
    .line 137
    return-object p0
.end method

.method private final getQueryEntity()Lcom/apple/android/music/mediaapi/models/MediaEntity;
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/models/Artist;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/mediaapi/models/Artist;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->getId()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {v0, p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setId(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    sget-object p0, Lcom/apple/android/music/mediaapi/models/Type;->ARTISTS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-virtual {v0, p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setType(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    return-object v0
.end method

.method private final getQueryParams(Lcom/apple/android/music/profiles/GenericProfileViewModel$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/profiles/GenericProfileViewModel$a;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/apple/android/music/profiles/ArtistViewModel$i;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/android/music/profiles/ArtistViewModel$i;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/profiles/ArtistViewModel$i;->e:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/profiles/ArtistViewModel$i;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/profiles/ArtistViewModel$i;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/profiles/ArtistViewModel$i;-><init>(Lcom/apple/android/music/profiles/ArtistViewModel;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/apple/android/music/profiles/ArtistViewModel$i;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/profiles/ArtistViewModel$i;->e:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-object p1, v0, Lcom/apple/android/music/profiles/ArtistViewModel$i;->b:Lcom/apple/android/music/profiles/GenericProfileViewModel$a;

    .line 37
    .line 38
    iget-object p0, v0, Lcom/apple/android/music/profiles/ArtistViewModel$i;->a:Lcom/apple/android/music/profiles/ArtistViewModel;

    .line 39
    .line 40
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 45
    .line 46
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 47
    .line 48
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    throw p0

    .line 52
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    iput-object p0, v0, Lcom/apple/android/music/profiles/ArtistViewModel$i;->a:Lcom/apple/android/music/profiles/ArtistViewModel;

    .line 56
    .line 57
    iput-object p1, v0, Lcom/apple/android/music/profiles/ArtistViewModel$i;->b:Lcom/apple/android/music/profiles/GenericProfileViewModel$a;

    .line 58
    .line 59
    iput v3, v0, Lcom/apple/android/music/profiles/ArtistViewModel$i;->e:I

    .line 60
    .line 61
    invoke-static {v0}, Lja/r;->a(Lgi/c;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object p2

    .line 65
    if-ne p2, v1, :cond_3

    .line 66
    .line 67
    return-object v1

    .line 68
    :cond_3
    :goto_1
    check-cast p2, Lj8/B;

    .line 69
    .line 70
    sget-object v0, Lcom/apple/android/music/profiles/ArtistViewModel$b;->a:[I

    .line 71
    .line 72
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 73
    .line 74
    .line 75
    move-result p1

    .line 76
    aget p1, v0, p1

    .line 77
    .line 78
    if-eq p1, v3, :cond_6

    .line 79
    .line 80
    const/4 p2, 0x2

    .line 81
    if-eq p1, p2, :cond_5

    .line 82
    .line 83
    const/4 p2, 0x3

    .line 84
    if-ne p1, p2, :cond_4

    .line 85
    .line 86
    iget-object p0, p0, Lcom/apple/android/music/profiles/ArtistViewModel;->addedSongsArtistParams:Ljava/util/Map;

    .line 87
    .line 88
    return-object p0

    .line 89
    :cond_4
    new-instance p0, Lai/n;

    .line 90
    .line 91
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 92
    .line 93
    .line 94
    throw p0

    .line 95
    :cond_5
    iget-object p0, p0, Lcom/apple/android/music/profiles/ArtistViewModel;->defaultPlayableContentParams:Ljava/util/Map;

    .line 96
    .line 97
    return-object p0

    .line 98
    :cond_6
    if-eqz p2, :cond_7

    .line 99
    .line 100
    invoke-static {p2}, Lj8/J;->f(Lj8/B;)Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    if-eqz p1, :cond_7

    .line 105
    .line 106
    iget-object p2, p0, Lcom/apple/android/music/profiles/ArtistViewModel;->views:Ljava/util/List;

    .line 107
    .line 108
    check-cast p2, Ljava/util/Collection;

    .line 109
    .line 110
    invoke-static {p2}, Lbi/v;->O0(Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    const-string p2, "nearby-upcoming-concerts"

    .line 115
    .line 116
    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    iget-object p2, p0, Lcom/apple/android/music/profiles/ArtistViewModel;->artistParams:Ljava/util/Map;

    .line 120
    .line 121
    const/4 v3, 0x0

    .line 122
    const/4 v4, 0x0

    .line 123
    const-string v1, ","

    .line 124
    .line 125
    const/4 v2, 0x0

    .line 126
    const/16 v5, 0x3e

    .line 127
    .line 128
    invoke-static/range {v0 .. v5}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v0

    .line 132
    const-string v1, "views"

    .line 133
    .line 134
    invoke-interface {p2, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    iget-object p2, p0, Lcom/apple/android/music/profiles/ArtistViewModel;->artistParams:Ljava/util/Map;

    .line 138
    .line 139
    const-string v0, "geoHashLocation"

    .line 140
    .line 141
    invoke-interface {p2, v0, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    :cond_7
    iget-object p0, p0, Lcom/apple/android/music/profiles/ArtistViewModel;->artistParams:Ljava/util/Map;

    .line 145
    .line 146
    return-object p0
.end method

.method private final mergeFavoriteAttributes(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 0

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    if-eqz p0, :cond_1

    .line 9
    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 p1, 0x0

    .line 18
    :goto_0
    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setLibraryAttributes(Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;)V

    .line 19
    .line 20
    .line 21
    :cond_1
    return-void
.end method

.method private final queryCmdForArtistDetailPage(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;
    .locals 1

    .line 1
    new-instance p0, Lcom/apple/android/music/mediaapi/models/Artist;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/mediaapi/models/Artist;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setId(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    sget-object p1, Lcom/apple/android/music/mediaapi/models/Type;->ARTISTS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 14
    .line 15
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setType(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    new-instance p1, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 23
    .line 24
    invoke-direct {p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;-><init>()V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1, p0}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->forEntity(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    new-instance p1, LN6/b$a;

    .line 32
    .line 33
    invoke-direct {p1}, LN6/b$a;-><init>()V

    .line 34
    .line 35
    .line 36
    new-instance v0, LN6/b;

    .line 37
    .line 38
    invoke-direct {v0, p1}, LN6/b;-><init>(LN6/b$a;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0, v0}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withMediaLibraryQueryParams(LN6/g;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    const/4 v0, 0x2

    .line 46
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    filled-new-array {v0}, [Ljava/lang/Integer;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-static {v0}, Lbi/L;->q([Ljava/lang/Object;)Ljava/util/LinkedHashSet;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    invoke-virtual {p1, v0}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withSources(Ljava/util/Set;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    const/4 v0, 0x1

    .line 63
    invoke-virtual {p1, v0}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withQueryOnlyEntityMetadata(Z)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    invoke-virtual {p1, v0}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withQueryResults(Z)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 68
    .line 69
    .line 70
    return-object p0
.end method

.method private final queryLibraryEntityMetadata(LM6/d;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM6/d;",
            "Z",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p3, Lcom/apple/android/music/profiles/ArtistViewModel$j;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Lcom/apple/android/music/profiles/ArtistViewModel$j;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/profiles/ArtistViewModel$j;->d:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/profiles/ArtistViewModel$j;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/profiles/ArtistViewModel$j;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, Lcom/apple/android/music/profiles/ArtistViewModel$j;-><init>(Lcom/apple/android/music/profiles/ArtistViewModel;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, Lcom/apple/android/music/profiles/ArtistViewModel$j;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, Lcom/apple/android/music/profiles/ArtistViewModel$j;->d:I

    .line 30
    .line 31
    const/4 v2, 0x0

    .line 32
    const/4 v3, 0x1

    .line 33
    if-eqz v1, :cond_2

    .line 34
    .line 35
    if-ne v1, v3, :cond_1

    .line 36
    .line 37
    iget-boolean p2, v0, Lcom/apple/android/music/profiles/ArtistViewModel$j;->a:Z

    .line 38
    .line 39
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 44
    .line 45
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 46
    .line 47
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    throw p0

    .line 51
    :cond_2
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    if-nez p0, :cond_3

    .line 62
    .line 63
    return-object v2

    .line 64
    :cond_3
    check-cast p0, Lcom/apple/android/medialibrary/library/a;

    .line 65
    .line 66
    invoke-virtual {p0, p1, v2}, Lcom/apple/android/medialibrary/library/a;->C(LM6/d;LN6/g;)Lzh/m;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    iput-boolean p2, v0, Lcom/apple/android/music/profiles/ArtistViewModel$j;->a:Z

    .line 71
    .line 72
    iput v3, v0, Lcom/apple/android/music/profiles/ArtistViewModel$j;->d:I

    .line 73
    .line 74
    invoke-static {p0, v0}, Lz9/j;->b(Lzh/m;Lgi/c;)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    if-ne p0, p3, :cond_4

    .line 79
    .line 80
    return-object p3

    .line 81
    :cond_4
    :goto_1
    const-string p1, "toSuspendable(...)"

    .line 82
    .line 83
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    check-cast p0, Lcom/apple/android/medialibrary/results/l;

    .line 87
    .line 88
    const/4 p1, 0x4

    .line 89
    invoke-static {p0, p2, v2, p1}, LC9/G;->p(Lcom/apple/android/medialibrary/results/l;ZLcom/apple/android/music/mediaapi/repository/MediaApiPage;I)Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 90
    .line 91
    .line 92
    move-result-object p0

    .line 93
    return-object p0
.end method


# virtual methods
.method public final enableNewMusicNotifications(Ljava/lang/String;Z)V
    .locals 2

    .line 1
    const-string v0, "keyName"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/profiles/ArtistViewModel;->dispose:LAh/b;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-interface {v0}, LAh/b;->e()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-nez v1, :cond_0

    .line 15
    .line 16
    invoke-interface {v0}, LAh/b;->dispose()V

    .line 17
    .line 18
    .line 19
    :cond_0
    invoke-static {p1, p2}, Lcom/apple/android/music/pushnotifications/PushNotificationsHandler;->setNotificationSettingsToServer(Ljava/lang/String;Z)Lzh/m;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    new-instance v1, Lcom/apple/android/music/profiles/ArtistViewModel$c;

    .line 24
    .line 25
    invoke-direct {v1, p1, p2}, Lcom/apple/android/music/profiles/ArtistViewModel$c;-><init>(Ljava/lang/String;Z)V

    .line 26
    .line 27
    .line 28
    new-instance p1, Lcom/apple/android/music/profiles/ArtistViewModel$d;

    .line 29
    .line 30
    invoke-direct {p1, p0}, Lcom/apple/android/music/profiles/ArtistViewModel$d;-><init>(Lcom/apple/android/music/profiles/ArtistViewModel;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, v1, p1}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    iput-object p1, p0, Lcom/apple/android/music/profiles/ArtistViewModel;->dispose:LAh/b;

    .line 38
    .line 39
    return-void
.end method

.method public getArtistInFavorites(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 3

    .line 1
    const-string v0, "mediaEntity"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/apple/android/music/profiles/ArtistViewModel;->isArtistFavoriteJob:LNj/r0;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-interface {v0}, LNj/r0;->isActive()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    const/4 v2, 0x1

    .line 22
    if-ne v0, v2, :cond_0

    .line 23
    .line 24
    iget-object v0, p0, Lcom/apple/android/music/profiles/ArtistViewModel;->isArtistFavoriteJob:LNj/r0;

    .line 25
    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    invoke-interface {v0, v1}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 29
    .line 30
    .line 31
    :cond_0
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    new-instance v2, Lcom/apple/android/music/profiles/ArtistViewModel$f;

    .line 36
    .line 37
    invoke-direct {v2, p1, p0, v1}, Lcom/apple/android/music/profiles/ArtistViewModel$f;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/profiles/ArtistViewModel;Lkotlin/coroutines/Continuation;)V

    .line 38
    .line 39
    .line 40
    const/4 p1, 0x3

    .line 41
    invoke-static {v0, v1, v1, v2, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    iput-object p1, p0, Lcom/apple/android/music/profiles/ArtistViewModel;->isArtistFavoriteJob:LNj/r0;

    .line 46
    .line 47
    return-void
.end method

.method public getEpoxyController(Landroidx/lifecycle/C;Landroid/content/Context;Lcom/apple/android/music/profiles/BaseProfileEpoxyController$b;)Lcom/apple/android/music/profiles/BaseProfileEpoxyController;
    .locals 1

    .line 1
    const-string v0, "viewLifecycleOwner"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "context"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Lcom/apple/android/music/profiles/ArtistEpoxyController;

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/ArtistViewModel;->getPlaylistSession()LJ9/a;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-direct {v0, p1, p2, p0, p3}, Lcom/apple/android/music/profiles/ArtistEpoxyController;-><init>(Landroidx/lifecycle/C;Landroid/content/Context;LJ9/a;Lcom/apple/android/music/profiles/BaseProfileEpoxyController$b;)V

    .line 18
    .line 19
    .line 20
    return-object v0
.end method

.method public getPageResponse(Lcom/apple/android/music/profiles/GenericProfileViewModel$a;)V
    .locals 4

    .line 1
    const-string v0, "requestProfileType"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/profiles/ArtistViewModel;->artistPageRequestJob:LNj/r0;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-interface {v0}, LNj/r0;->isActive()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const/4 v2, 0x1

    .line 16
    if-ne v0, v2, :cond_0

    .line 17
    .line 18
    iget-object v0, p0, Lcom/apple/android/music/profiles/ArtistViewModel;->artistPageRequestJob:LNj/r0;

    .line 19
    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    invoke-interface {v0, v1}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 23
    .line 24
    .line 25
    :cond_0
    invoke-direct {p0, p1}, Lcom/apple/android/music/profiles/ArtistViewModel;->getErrorHandler(Lcom/apple/android/music/profiles/GenericProfileViewModel$a;)LNj/D;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    sget-object v3, LNj/Y;->a:LXj/c;

    .line 34
    .line 35
    sget-object v3, LXj/b;->b:LXj/b;

    .line 36
    .line 37
    invoke-virtual {v3, v0}, Lei/a;->plus(Lei/e;)Lei/e;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    new-instance v3, Lcom/apple/android/music/profiles/ArtistViewModel$g;

    .line 42
    .line 43
    invoke-direct {v3, p0, p1, v1}, Lcom/apple/android/music/profiles/ArtistViewModel$g;-><init>(Lcom/apple/android/music/profiles/ArtistViewModel;Lcom/apple/android/music/profiles/GenericProfileViewModel$a;Lkotlin/coroutines/Continuation;)V

    .line 44
    .line 45
    .line 46
    const/4 p1, 0x2

    .line 47
    invoke-static {v2, v0, v1, v3, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    iput-object p1, p0, Lcom/apple/android/music/profiles/ArtistViewModel;->artistPageRequestJob:LNj/r0;

    .line 52
    .line 53
    return-void
.end method

.method public getPlayActivityFeatureName()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "artist_detail"

    .line 2
    .line 3
    return-object p0
.end method

.method public getPlaylistSession()LJ9/a;
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/BaseViewModel;->activityLevelAttributesReaderInterface:Lcom/apple/android/music/viewmodel/a;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const/16 v0, 0x20

    .line 6
    .line 7
    const-class v1, LJ9/a;

    .line 8
    .line 9
    invoke-interface {p0, v0, v1}, Lcom/apple/android/music/viewmodel/a;->getAttributeValue(ILjava/lang/Class;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    check-cast p0, LJ9/a;

    .line 14
    .line 15
    return-object p0

    .line 16
    :cond_0
    const/4 p0, 0x0

    .line 17
    return-object p0
.end method

.method public onCleared()V
    .locals 3

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->onCleared()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/profiles/ArtistViewModel;->artistPageRequestJob:LNj/r0;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    const/4 v2, 0x1

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-interface {v0}, LNj/r0;->isActive()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-ne v0, v2, :cond_0

    .line 15
    .line 16
    iget-object v0, p0, Lcom/apple/android/music/profiles/ArtistViewModel;->artistPageRequestJob:LNj/r0;

    .line 17
    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    invoke-interface {v0, v1}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/profiles/ArtistViewModel;->isArtistFavoriteJob:LNj/r0;

    .line 24
    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    invoke-interface {v0}, LNj/r0;->isActive()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-ne v0, v2, :cond_1

    .line 32
    .line 33
    iget-object v0, p0, Lcom/apple/android/music/profiles/ArtistViewModel;->isArtistFavoriteJob:LNj/r0;

    .line 34
    .line 35
    if-eqz v0, :cond_1

    .line 36
    .line 37
    invoke-interface {v0, v1}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 38
    .line 39
    .line 40
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/profiles/ArtistViewModel;->setFavoriteJob:LNj/r0;

    .line 41
    .line 42
    if-eqz v0, :cond_2

    .line 43
    .line 44
    invoke-interface {v0}, LNj/r0;->isActive()Z

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    if-ne v0, v2, :cond_2

    .line 49
    .line 50
    iget-object v0, p0, Lcom/apple/android/music/profiles/ArtistViewModel;->setFavoriteJob:LNj/r0;

    .line 51
    .line 52
    if-eqz v0, :cond_2

    .line 53
    .line 54
    invoke-interface {v0, v1}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 55
    .line 56
    .line 57
    :cond_2
    iget-object p0, p0, Lcom/apple/android/music/profiles/ArtistViewModel;->dispose:LAh/b;

    .line 58
    .line 59
    if-eqz p0, :cond_3

    .line 60
    .line 61
    invoke-interface {p0}, LAh/b;->e()Z

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    if-nez v0, :cond_3

    .line 66
    .line 67
    invoke-interface {p0}, LAh/b;->dispose()V

    .line 68
    .line 69
    .line 70
    :cond_3
    return-void
.end method

.method public setArtistInFavorites(Landroidx/lifecycle/C;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 2

    .line 1
    const-string v0, "lifecycle"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "mediaEntity"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    iget-object p1, p0, Lcom/apple/android/music/profiles/ArtistViewModel;->setFavoriteJob:LNj/r0;

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    invoke-interface {p1}, LNj/r0;->isActive()Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    const/4 v1, 0x1

    .line 24
    if-ne p1, v1, :cond_0

    .line 25
    .line 26
    iget-object p1, p0, Lcom/apple/android/music/profiles/ArtistViewModel;->setFavoriteJob:LNj/r0;

    .line 27
    .line 28
    if-eqz p1, :cond_0

    .line 29
    .line 30
    invoke-interface {p1, v0}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 31
    .line 32
    .line 33
    :cond_0
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    new-instance v1, Lcom/apple/android/music/profiles/ArtistViewModel$k;

    .line 38
    .line 39
    invoke-direct {v1, p2, p0, v0}, Lcom/apple/android/music/profiles/ArtistViewModel$k;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/profiles/ArtistViewModel;Lkotlin/coroutines/Continuation;)V

    .line 40
    .line 41
    .line 42
    const/4 p2, 0x3

    .line 43
    invoke-static {p1, v0, v0, v1, p2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    iput-object p1, p0, Lcom/apple/android/music/profiles/ArtistViewModel;->setFavoriteJob:LNj/r0;

    .line 48
    .line 49
    return-void
.end method
