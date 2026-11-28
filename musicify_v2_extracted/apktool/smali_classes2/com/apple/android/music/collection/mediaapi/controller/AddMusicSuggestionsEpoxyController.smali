.class public final Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;
.super Lcom/apple/android/music/common/recyclerview/Typed5EpoxyController;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController$a;,
        Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/apple/android/music/common/recyclerview/Typed5EpoxyController<",
        "Ljava/util/List<",
        "+",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        ">;",
        "Ljava/util/List<",
        "+",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        ">;",
        "Ljava/util/List<",
        "+",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        ">;",
        "Ljava/util/List<",
        "+",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        ">;",
        "LJ9/a;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0011\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0006\u0008\u0007\u0018\u0000 62B\u0012\u000c\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u000c\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u000c\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u000c\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0001:\u000278B\'\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000c\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\r\u0010\u000eJ7\u0010\u0016\u001a\u00020\u00152\u000c\u0010\u000f\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0008\u0010\u0014\u001a\u0004\u0018\u00010\u0004H\u0002\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J!\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u00032\u0008\u0010\u0014\u001a\u0004\u0018\u00010\u0004H\u0002\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0015H\u0002\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u001f\u0010!\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u0010H\u0002\u00a2\u0006\u0004\u0008!\u0010\"JY\u0010(\u001a\u00020\u00152\u000e\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u000e\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u000e\u0010%\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u000e\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0008\u0010\'\u001a\u0004\u0018\u00010\u0004H\u0014\u00a2\u0006\u0004\u0008(\u0010)R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0006\u0010*R\u0014\u0010\u0008\u001a\u00020\u00078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0008\u0010+R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\n\u0010,R\u0014\u0010\u000c\u001a\u00020\u000b8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010-R\u0018\u0010.\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008.\u0010/R\u0018\u00101\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00081\u00102R\u0014\u00104\u001a\u0002038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00084\u00105\u00a8\u00069"
    }
    d2 = {
        "Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;",
        "Lcom/apple/android/music/common/recyclerview/Typed5EpoxyController;",
        "",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "LJ9/a;",
        "Landroid/content/Context;",
        "mCtx",
        "Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;",
        "mViewModel",
        "Landroidx/lifecycle/C;",
        "viewLifecycleOwner",
        "Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController$a;",
        "viewCallback",
        "<init>",
        "(Landroid/content/Context;Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;Landroidx/lifecycle/C;Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController$a;)V",
        "items",
        "",
        "sectionTitle",
        "Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$SuggestedSongsSourceName;",
        "sectionId",
        "plEditSession",
        "",
        "buildTrackSwoosh",
        "(Ljava/util/List;Ljava/lang/String;Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$SuggestedSongsSourceName;LJ9/a;)V",
        "item",
        "",
        "isItemAvailable",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;LJ9/a;)Z",
        "addLibraryLinkItemView",
        "()V",
        "Lcom/apple/android/music/library/model/LibrarySections;",
        "section",
        "title",
        "addLibrarySectionsLinks",
        "(Lcom/apple/android/music/library/model/LibrarySections;Ljava/lang/String;)V",
        "suggestedSongs",
        "favoriteTracks",
        "recentlyPlayedTracks",
        "replayedTracks",
        "addMusicSession",
        "buildModels",
        "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;LJ9/a;)V",
        "Landroid/content/Context;",
        "Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;",
        "Landroidx/lifecycle/C;",
        "Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController$a;",
        "currentlyPreviewingSuggestedItem",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "LN8/d;",
        "impressionLogger",
        "LN8/d;",
        "",
        "peek",
        "I",
        "Companion",
        "b",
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

.field public static final Companion:Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController$b;

.field private static final TAG:Ljava/lang/String;

.field private static final TRACK_SWOOSH_COLUMNS_ON_SCREEN:I = 0x1

.field private static final TRACK_SWOOSH_ROWS_ON_SCREEN:I = 0x4


# instance fields
.field private currentlyPreviewingSuggestedItem:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field private impressionLogger:LN8/d;

.field private final mCtx:Landroid/content/Context;

.field private final mViewModel:Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

.field private final peek:I

.field private final viewCallback:Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController$a;

.field private final viewLifecycleOwner:Landroidx/lifecycle/C;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController$b;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;->Companion:Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController$b;

    .line 7
    .line 8
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 9
    .line 10
    const-class v1, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-interface {v0}, Lvi/d;->i()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    sput-object v0, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;->TAG:Ljava/lang/String;

    .line 21
    .line 22
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;Landroidx/lifecycle/C;Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController$a;)V
    .locals 2

    .line 1
    const-string v0, "mCtx"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "mViewModel"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "viewLifecycleOwner"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "viewCallback"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    const/4 v1, 0x3

    .line 23
    invoke-direct {p0, v0, v0, v1, v0}, Lcom/apple/android/music/common/recyclerview/Typed5EpoxyController;-><init>(Landroid/os/Handler;Landroid/os/Handler;ILkotlin/jvm/internal/g;)V

    .line 24
    .line 25
    .line 26
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;->mCtx:Landroid/content/Context;

    .line 27
    .line 28
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;->mViewModel:Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 29
    .line 30
    iput-object p3, p0, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;->viewLifecycleOwner:Landroidx/lifecycle/C;

    .line 31
    .line 32
    iput-object p4, p0, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;->viewCallback:Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController$a;

    .line 33
    .line 34
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    const p2, 0x7f07012e

    .line 39
    .line 40
    .line 41
    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    iput p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;->peek:I

    .line 46
    .line 47
    return-void
.end method

.method public static synthetic a(Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$SuggestedSongsSourceName;ILjava/lang/String;Landroid/widget/CompoundButton;Z)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p6}, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;->buildTrackSwoosh$lambda$15$lambda$14$lambda$13$lambda$11$lambda$9(Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$SuggestedSongsSourceName;ILjava/lang/String;Landroid/widget/CompoundButton;Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final addLibraryLinkItemView()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;->mViewModel:Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->isArtistSectionEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;->mViewModel:Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->isAlbumsSectionEmpty()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;->mViewModel:Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->isSongsSectionEmpty()Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;->mViewModel:Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 26
    .line 27
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->isPlaylistSectionEmpty()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_0

    .line 32
    .line 33
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;->mViewModel:Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 34
    .line 35
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->isRecentlyAddedSectionEmpty()Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-nez v0, :cond_1

    .line 40
    .line 41
    :cond_0
    new-instance v0, Lcom/apple/android/music/F0;

    .line 42
    .line 43
    invoke-direct {v0}, Lcom/apple/android/music/F0;-><init>()V

    .line 44
    .line 45
    .line 46
    const-string v1, "extra:header:library"

    .line 47
    .line 48
    invoke-virtual {v0, v1}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 49
    .line 50
    .line 51
    new-instance v1, Landroid/text/SpannableString;

    .line 52
    .line 53
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;->mCtx:Landroid/content/Context;

    .line 54
    .line 55
    const v3, 0x7f14092e

    .line 56
    .line 57
    .line 58
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    invoke-direct {v1, v2}, Landroid/text/SpannableString;-><init>(Ljava/lang/CharSequence;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v0, v1}, Lcom/apple/android/music/F0;->O(Landroid/text/SpannableString;)Lcom/apple/android/music/F0;

    .line 66
    .line 67
    .line 68
    const/4 v1, 0x0

    .line 69
    invoke-virtual {v0, v1}, Lcom/apple/android/music/F0;->N(Z)Lcom/apple/android/music/F0;

    .line 70
    .line 71
    .line 72
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;->mCtx:Landroid/content/Context;

    .line 73
    .line 74
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    const v2, 0x7f070527

    .line 79
    .line 80
    .line 81
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getDimension(I)F

    .line 82
    .line 83
    .line 84
    move-result v1

    .line 85
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 90
    .line 91
    .line 92
    iput-object v1, v0, Lcom/apple/android/music/F0;->M:Ljava/lang/Float;

    .line 93
    .line 94
    invoke-interface {p0, v0}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 95
    .line 96
    .line 97
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;->mViewModel:Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 98
    .line 99
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->isArtistSectionEmpty()Z

    .line 100
    .line 101
    .line 102
    move-result v0

    .line 103
    const-string v1, "getString(...)"

    .line 104
    .line 105
    if-nez v0, :cond_2

    .line 106
    .line 107
    sget-object v0, Lcom/apple/android/music/library/model/LibrarySections;->ARTISTS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 108
    .line 109
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;->mCtx:Landroid/content/Context;

    .line 110
    .line 111
    const v3, 0x7f14020f

    .line 112
    .line 113
    .line 114
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v2

    .line 118
    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    invoke-direct {p0, v0, v2}, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;->addLibrarySectionsLinks(Lcom/apple/android/music/library/model/LibrarySections;Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;->mViewModel:Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 125
    .line 126
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->isAlbumsSectionEmpty()Z

    .line 127
    .line 128
    .line 129
    move-result v0

    .line 130
    if-nez v0, :cond_3

    .line 131
    .line 132
    sget-object v0, Lcom/apple/android/music/library/model/LibrarySections;->ALBUMS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 133
    .line 134
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;->mCtx:Landroid/content/Context;

    .line 135
    .line 136
    const v3, 0x7f14018d

    .line 137
    .line 138
    .line 139
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v2

    .line 143
    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    invoke-direct {p0, v0, v2}, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;->addLibrarySectionsLinks(Lcom/apple/android/music/library/model/LibrarySections;Ljava/lang/String;)V

    .line 147
    .line 148
    .line 149
    :cond_3
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;->mViewModel:Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 150
    .line 151
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->isSongsSectionEmpty()Z

    .line 152
    .line 153
    .line 154
    move-result v0

    .line 155
    if-nez v0, :cond_4

    .line 156
    .line 157
    sget-object v0, Lcom/apple/android/music/library/model/LibrarySections;->SONGS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 158
    .line 159
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;->mCtx:Landroid/content/Context;

    .line 160
    .line 161
    const v3, 0x7f140ab4

    .line 162
    .line 163
    .line 164
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object v2

    .line 168
    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 169
    .line 170
    .line 171
    invoke-direct {p0, v0, v2}, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;->addLibrarySectionsLinks(Lcom/apple/android/music/library/model/LibrarySections;Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    :cond_4
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;->mViewModel:Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 175
    .line 176
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->isPlaylistSectionEmpty()Z

    .line 177
    .line 178
    .line 179
    move-result v0

    .line 180
    if-nez v0, :cond_5

    .line 181
    .line 182
    sget-object v0, Lcom/apple/android/music/library/model/LibrarySections;->PLAYLISTS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 183
    .line 184
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;->mCtx:Landroid/content/Context;

    .line 185
    .line 186
    const v3, 0x7f1407ee

    .line 187
    .line 188
    .line 189
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object v2

    .line 193
    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 194
    .line 195
    .line 196
    invoke-direct {p0, v0, v2}, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;->addLibrarySectionsLinks(Lcom/apple/android/music/library/model/LibrarySections;Ljava/lang/String;)V

    .line 197
    .line 198
    .line 199
    :cond_5
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;->mViewModel:Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 200
    .line 201
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->isRecentlyAddedSectionEmpty()Z

    .line 202
    .line 203
    .line 204
    move-result v0

    .line 205
    if-nez v0, :cond_6

    .line 206
    .line 207
    sget-object v0, Lcom/apple/android/music/library/model/LibrarySections;->RECENTLY_ADDED:Lcom/apple/android/music/library/model/LibrarySections;

    .line 208
    .line 209
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;->mCtx:Landroid/content/Context;

    .line 210
    .line 211
    const v3, 0x7f140861

    .line 212
    .line 213
    .line 214
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    move-result-object v2

    .line 218
    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 219
    .line 220
    .line 221
    invoke-direct {p0, v0, v2}, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;->addLibrarySectionsLinks(Lcom/apple/android/music/library/model/LibrarySections;Ljava/lang/String;)V

    .line 222
    .line 223
    .line 224
    :cond_6
    return-void
.end method

.method private final addLibrarySectionsLinks(Lcom/apple/android/music/library/model/LibrarySections;Ljava/lang/String;)V
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/android/music/k0;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/k0;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/apple/android/music/library/model/LibrarySections;->getPosition()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    invoke-virtual {p1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    new-instance v3, Ljava/lang/StringBuilder;

    .line 15
    .line 16
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    const-string v1, "-"

    .line 23
    .line 24
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {v0, v1}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 38
    .line 39
    .line 40
    iput-object p1, v0, Lcom/apple/android/music/k0;->l:Lcom/apple/android/music/library/model/LibrarySections;

    .line 41
    .line 42
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 43
    .line 44
    .line 45
    const/4 v1, 0x0

    .line 46
    iput-boolean v1, v0, Lcom/apple/android/music/k0;->y:Z

    .line 47
    .line 48
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;->mCtx:Landroid/content/Context;

    .line 49
    .line 50
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    const v2, 0x7f070527

    .line 55
    .line 56
    .line 57
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getDimension(I)F

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 66
    .line 67
    .line 68
    iput-object v1, v0, Lcom/apple/android/music/k0;->L:Ljava/lang/Float;

    .line 69
    .line 70
    new-instance v1, Lo7/d;

    .line 71
    .line 72
    invoke-direct {v1, p0, p1, p2}, Lo7/d;-><init>(Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;Lcom/apple/android/music/library/model/LibrarySections;Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 76
    .line 77
    .line 78
    new-instance p1, Lcom/airbnb/epoxy/q0;

    .line 79
    .line 80
    invoke-direct {p1, v1}, Lcom/airbnb/epoxy/q0;-><init>(Lcom/airbnb/epoxy/e0;)V

    .line 81
    .line 82
    .line 83
    iput-object p1, v0, Lcom/apple/android/music/k0;->M:Lcom/airbnb/epoxy/q0;

    .line 84
    .line 85
    invoke-interface {p0, v0}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 86
    .line 87
    .line 88
    return-void
.end method

.method private static final addLibrarySectionsLinks$lambda$20$lambda$19(Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;Lcom/apple/android/music/library/model/LibrarySections;Ljava/lang/String;Lcom/apple/android/music/k0;Lcom/airbnb/epoxy/l$a;Landroid/view/View;I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;->viewCallback:Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController$a;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/apple/android/music/library/model/LibrarySections;->getPosition()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    invoke-interface {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController$a;->navigateToUserLibrarySections(ILjava/lang/String;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public static synthetic b(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;->buildTrackSwoosh$lambda$15$lambda$14$lambda$13$lambda$11$lambda$8(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final buildTrackSwoosh(Ljava/util/List;Ljava/lang/String;Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$SuggestedSongsSourceName;LJ9/a;)V
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$SuggestedSongsSourceName;",
            "LJ9/a;",
            ")V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    invoke-virtual/range {p3 .. p3}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    sget-object v3, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 10
    .line 11
    invoke-virtual {v2, v3}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    const-string v3, "toLowerCase(...)"

    .line 16
    .line 17
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    const/4 v4, 0x1

    .line 25
    const/4 v5, 0x0

    .line 26
    if-lez v3, :cond_0

    .line 27
    .line 28
    new-instance v3, Ljava/lang/StringBuilder;

    .line 29
    .line 30
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v2, v5}, Ljava/lang/String;->charAt(I)C

    .line 34
    .line 35
    .line 36
    move-result v6

    .line 37
    invoke-static {v6}, LGj/a;->t(C)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v6

    .line 41
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v2, v4}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    const-string v6, "substring(...)"

    .line 49
    .line 50
    invoke-static {v2, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    :cond_0
    new-instance v3, Lcom/apple/android/music/F0;

    .line 61
    .line 62
    invoke-direct {v3}, Lcom/apple/android/music/F0;-><init>()V

    .line 63
    .line 64
    .line 65
    new-instance v6, Ljava/lang/StringBuilder;

    .line 66
    .line 67
    const-string v7, "extra:header:"

    .line 68
    .line 69
    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v6

    .line 79
    invoke-virtual {v3, v6}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 80
    .line 81
    .line 82
    new-instance v6, Landroid/text/SpannableString;

    .line 83
    .line 84
    invoke-direct {v6, v1}, Landroid/text/SpannableString;-><init>(Ljava/lang/CharSequence;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v3, v6}, Lcom/apple/android/music/F0;->O(Landroid/text/SpannableString;)Lcom/apple/android/music/F0;

    .line 88
    .line 89
    .line 90
    invoke-virtual {v3, v5}, Lcom/apple/android/music/F0;->N(Z)Lcom/apple/android/music/F0;

    .line 91
    .line 92
    .line 93
    iget-object v6, v0, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;->mCtx:Landroid/content/Context;

    .line 94
    .line 95
    invoke-virtual {v6}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 96
    .line 97
    .line 98
    move-result-object v6

    .line 99
    const v7, 0x7f070527

    .line 100
    .line 101
    .line 102
    invoke-virtual {v6, v7}, Landroid/content/res/Resources;->getDimension(I)F

    .line 103
    .line 104
    .line 105
    move-result v6

    .line 106
    invoke-static {v6}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 107
    .line 108
    .line 109
    move-result-object v6

    .line 110
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 111
    .line 112
    .line 113
    iput-object v6, v3, Lcom/apple/android/music/F0;->M:Ljava/lang/Float;

    .line 114
    .line 115
    invoke-interface {v0, v3}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 116
    .line 117
    .line 118
    new-instance v3, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController$c;

    .line 119
    .line 120
    invoke-direct {v3}, Lc8/a;-><init>()V

    .line 121
    .line 122
    .line 123
    new-instance v6, Ljava/lang/StringBuilder;

    .line 124
    .line 125
    const-string v8, "element:"

    .line 126
    .line 127
    invoke-direct {v6, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 131
    .line 132
    .line 133
    const-string v8, ":carousel"

    .line 134
    .line 135
    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 136
    .line 137
    .line 138
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v6

    .line 142
    invoke-virtual {v3, v6}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 143
    .line 144
    .line 145
    const/4 v6, 0x4

    .line 146
    invoke-virtual {v3, v6}, Lc8/a;->D(I)Lc8/a;

    .line 147
    .line 148
    .line 149
    const/high16 v6, 0x3f800000    # 1.0f

    .line 150
    .line 151
    invoke-virtual {v3, v6}, Lc8/a;->G(F)Lc8/a;

    .line 152
    .line 153
    .line 154
    iget-object v6, v0, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;->mCtx:Landroid/content/Context;

    .line 155
    .line 156
    invoke-virtual {v6}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 157
    .line 158
    .line 159
    move-result-object v6

    .line 160
    invoke-virtual {v6, v7}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 161
    .line 162
    .line 163
    move-result v6

    .line 164
    iget-object v7, v0, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;->mCtx:Landroid/content/Context;

    .line 165
    .line 166
    invoke-virtual {v7}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 167
    .line 168
    .line 169
    move-result-object v7

    .line 170
    const v8, 0x7f070194

    .line 171
    .line 172
    .line 173
    invoke-virtual {v7, v8}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 174
    .line 175
    .line 176
    move-result v7

    .line 177
    sub-int v9, v6, v7

    .line 178
    .line 179
    iget-object v8, v0, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;->mCtx:Landroid/content/Context;

    .line 180
    .line 181
    invoke-virtual {v8}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 182
    .line 183
    .line 184
    move-result-object v8

    .line 185
    const v10, 0x7f050016

    .line 186
    .line 187
    .line 188
    invoke-virtual {v8, v10}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 189
    .line 190
    .line 191
    move-result v8

    .line 192
    iget v10, v0, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;->peek:I

    .line 193
    .line 194
    add-int/2addr v10, v7

    .line 195
    invoke-virtual {v3, v10}, Lc8/a;->L(I)Lc8/a;

    .line 196
    .line 197
    .line 198
    move v7, v8

    .line 199
    new-instance v8, Lcom/airbnb/epoxy/Carousel$b;

    .line 200
    .line 201
    if-nez v7, :cond_1

    .line 202
    .line 203
    move v11, v6

    .line 204
    goto :goto_0

    .line 205
    :cond_1
    move v11, v9

    .line 206
    :goto_0
    iget-object v6, v0, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;->mCtx:Landroid/content/Context;

    .line 207
    .line 208
    invoke-virtual {v6}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 209
    .line 210
    .line 211
    move-result-object v6

    .line 212
    const v7, 0x7f070130

    .line 213
    .line 214
    .line 215
    invoke-virtual {v6, v7}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 216
    .line 217
    .line 218
    move-result v12

    .line 219
    const/4 v13, 0x0

    .line 220
    const/4 v10, 0x0

    .line 221
    invoke-direct/range {v8 .. v13}, Lcom/airbnb/epoxy/Carousel$b;-><init>(IIIII)V

    .line 222
    .line 223
    .line 224
    invoke-virtual {v3, v8}, Lc8/a;->K(Lcom/airbnb/epoxy/Carousel$b;)V

    .line 225
    .line 226
    .line 227
    new-instance v6, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController$d;

    .line 228
    .line 229
    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    .line 230
    .line 231
    .line 232
    invoke-virtual {v3, v6}, Lc8/a;->H(Lcom/airbnb/epoxy/b0;)Lc8/a;

    .line 233
    .line 234
    .line 235
    new-instance v6, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController$e;

    .line 236
    .line 237
    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    .line 238
    .line 239
    .line 240
    invoke-virtual {v3, v6}, Lc8/a;->J(Lcom/airbnb/epoxy/i0;)Lc8/a;

    .line 241
    .line 242
    .line 243
    move-object/from16 v6, p1

    .line 244
    .line 245
    check-cast v6, Ljava/util/Collection;

    .line 246
    .line 247
    new-array v7, v5, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 248
    .line 249
    invoke-interface {v6, v7}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 250
    .line 251
    .line 252
    move-result-object v6

    .line 253
    new-instance v7, Ljava/util/ArrayList;

    .line 254
    .line 255
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 256
    .line 257
    .line 258
    array-length v8, v6

    .line 259
    move v9, v5

    .line 260
    move v10, v9

    .line 261
    :goto_1
    if-ge v9, v8, :cond_e

    .line 262
    .line 263
    aget-object v11, v6, v9

    .line 264
    .line 265
    add-int/lit8 v12, v10, 0x1

    .line 266
    .line 267
    check-cast v11, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 268
    .line 269
    iget-object v13, v0, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;->viewLifecycleOwner:Landroidx/lifecycle/C;

    .line 270
    .line 271
    new-instance v14, Lq7/e;

    .line 272
    .line 273
    invoke-direct {v14, v11}, Lq7/d;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 274
    .line 275
    .line 276
    iput-object v13, v14, Lc8/h;->l:Landroidx/lifecycle/C;

    .line 277
    .line 278
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 279
    .line 280
    .line 281
    move-result-object v13

    .line 282
    new-instance v15, Ljava/lang/StringBuilder;

    .line 283
    .line 284
    invoke-direct {v15}, Ljava/lang/StringBuilder;-><init>()V

    .line 285
    .line 286
    .line 287
    invoke-virtual {v15, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 288
    .line 289
    .line 290
    invoke-virtual {v15, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 291
    .line 292
    .line 293
    invoke-virtual {v15, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 294
    .line 295
    .line 296
    invoke-virtual {v15}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 297
    .line 298
    .line 299
    move-result-object v10

    .line 300
    invoke-virtual {v14, v10}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 301
    .line 302
    .line 303
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 304
    .line 305
    .line 306
    move-result-object v10

    .line 307
    if-eqz v10, :cond_2

    .line 308
    .line 309
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getName()Ljava/lang/String;

    .line 310
    .line 311
    .line 312
    move-result-object v10

    .line 313
    if-eqz v10, :cond_2

    .line 314
    .line 315
    invoke-virtual {v14}, Lcom/airbnb/epoxy/w;->t()V

    .line 316
    .line 317
    .line 318
    iput-object v10, v14, Lq7/d;->M:Ljava/lang/String;

    .line 319
    .line 320
    :cond_2
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 321
    .line 322
    .line 323
    move-result-object v10

    .line 324
    if-eqz v10, :cond_3

    .line 325
    .line 326
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getArtistName()Ljava/lang/String;

    .line 327
    .line 328
    .line 329
    move-result-object v10

    .line 330
    if-eqz v10, :cond_3

    .line 331
    .line 332
    invoke-virtual {v14}, Lcom/airbnb/epoxy/w;->t()V

    .line 333
    .line 334
    .line 335
    iput-object v10, v14, Lq7/d;->Q:Ljava/lang/String;

    .line 336
    .line 337
    :cond_3
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 338
    .line 339
    .line 340
    move-result-object v10

    .line 341
    if-eqz v10, :cond_4

    .line 342
    .line 343
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getContentRating()Ljava/lang/String;

    .line 344
    .line 345
    .line 346
    move-result-object v10

    .line 347
    goto :goto_2

    .line 348
    :cond_4
    const/4 v10, 0x0

    .line 349
    :goto_2
    if-eqz v10, :cond_6

    .line 350
    .line 351
    invoke-virtual {v10}, Ljava/lang/String;->length()I

    .line 352
    .line 353
    .line 354
    move-result v10

    .line 355
    if-nez v10, :cond_5

    .line 356
    .line 357
    goto :goto_3

    .line 358
    :cond_5
    move v10, v5

    .line 359
    goto :goto_4

    .line 360
    :cond_6
    :goto_3
    move v10, v4

    .line 361
    :goto_4
    xor-int/2addr v10, v4

    .line 362
    invoke-virtual {v14}, Lcom/airbnb/epoxy/w;->t()V

    .line 363
    .line 364
    .line 365
    iput-boolean v10, v14, Lq7/d;->V:Z

    .line 366
    .line 367
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 368
    .line 369
    .line 370
    move-result-object v10

    .line 371
    if-eqz v10, :cond_7

    .line 372
    .line 373
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->isPlaying()Ljava/lang/Boolean;

    .line 374
    .line 375
    .line 376
    move-result-object v10

    .line 377
    if-eqz v10, :cond_7

    .line 378
    .line 379
    invoke-virtual {v10}, Ljava/lang/Boolean;->booleanValue()Z

    .line 380
    .line 381
    .line 382
    move-result v10

    .line 383
    invoke-virtual {v14}, Lcom/airbnb/epoxy/w;->t()V

    .line 384
    .line 385
    .line 386
    iput-boolean v10, v14, Lq7/d;->U:Z

    .line 387
    .line 388
    :cond_7
    invoke-virtual {v14}, Lcom/airbnb/epoxy/w;->t()V

    .line 389
    .line 390
    .line 391
    iput-boolean v4, v14, Lq7/d;->W:Z

    .line 392
    .line 393
    move-object/from16 v10, p4

    .line 394
    .line 395
    invoke-direct {v0, v11, v10}, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;->isItemAvailable(Lcom/apple/android/music/mediaapi/models/MediaEntity;LJ9/a;)Z

    .line 396
    .line 397
    .line 398
    move-result v13

    .line 399
    invoke-virtual {v14}, Lcom/airbnb/epoxy/w;->t()V

    .line 400
    .line 401
    .line 402
    iput-boolean v13, v14, Lq7/d;->Y:Z

    .line 403
    .line 404
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 405
    .line 406
    .line 407
    move-result-object v13

    .line 408
    if-eqz v13, :cond_8

    .line 409
    .line 410
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getDurationInMillis()Ljava/lang/Long;

    .line 411
    .line 412
    .line 413
    move-result-object v13

    .line 414
    if-eqz v13, :cond_8

    .line 415
    .line 416
    invoke-virtual {v13}, Ljava/lang/Number;->longValue()J

    .line 417
    .line 418
    .line 419
    move-result-wide v15

    .line 420
    invoke-static/range {v15 .. v16}, Lcom/apple/android/music/collection/mediaapi/controller/b$c;->d(J)Ljava/lang/String;

    .line 421
    .line 422
    .line 423
    move-result-object v13

    .line 424
    invoke-virtual {v14}, Lcom/airbnb/epoxy/w;->t()V

    .line 425
    .line 426
    .line 427
    iput-object v13, v14, Lq7/d;->T:Ljava/lang/String;

    .line 428
    .line 429
    :cond_8
    iget-object v13, v0, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;->viewCallback:Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController$a;

    .line 430
    .line 431
    invoke-interface {v13, v11}, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController$a;->isItemInSession(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/Boolean;

    .line 432
    .line 433
    .line 434
    move-result-object v13

    .line 435
    sget-object v15, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 436
    .line 437
    invoke-static {v13, v15}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 438
    .line 439
    .line 440
    move-result v13

    .line 441
    invoke-virtual {v14}, Lcom/airbnb/epoxy/w;->t()V

    .line 442
    .line 443
    .line 444
    iput-boolean v13, v14, Lq7/d;->X:Z

    .line 445
    .line 446
    const/16 v13, 0x64

    .line 447
    .line 448
    invoke-virtual {v14, v13}, Lq7/e;->R(I)Lq7/e;

    .line 449
    .line 450
    .line 451
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 452
    .line 453
    .line 454
    move-result-object v13

    .line 455
    if-eqz v13, :cond_9

    .line 456
    .line 457
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->isPreviewPlaying()Ljava/lang/Boolean;

    .line 458
    .line 459
    .line 460
    move-result-object v13

    .line 461
    invoke-static {v13, v15}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 462
    .line 463
    .line 464
    move-result v13

    .line 465
    goto :goto_5

    .line 466
    :cond_9
    move v13, v5

    .line 467
    :goto_5
    invoke-virtual {v14}, Lcom/airbnb/epoxy/w;->t()V

    .line 468
    .line 469
    .line 470
    iput-boolean v13, v14, Lq7/d;->d0:Z

    .line 471
    .line 472
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 473
    .line 474
    .line 475
    move-result-object v13

    .line 476
    if-eqz v13, :cond_a

    .line 477
    .line 478
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getPreviewProgress()Ljava/lang/Float;

    .line 479
    .line 480
    .line 481
    move-result-object v13

    .line 482
    if-eqz v13, :cond_a

    .line 483
    .line 484
    invoke-virtual {v13}, Ljava/lang/Number;->floatValue()F

    .line 485
    .line 486
    .line 487
    move-result v13

    .line 488
    invoke-virtual {v14}, Lcom/airbnb/epoxy/w;->t()V

    .line 489
    .line 490
    .line 491
    iput v13, v14, Lq7/d;->e0:F

    .line 492
    .line 493
    :cond_a
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 494
    .line 495
    .line 496
    move-result-object v13

    .line 497
    if-eqz v13, :cond_b

    .line 498
    .line 499
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->isDownloaded()Z

    .line 500
    .line 501
    .line 502
    move-result v13

    .line 503
    if-ne v13, v4, :cond_b

    .line 504
    .line 505
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 506
    .line 507
    .line 508
    move-result-object v13

    .line 509
    if-eqz v13, :cond_c

    .line 510
    .line 511
    const/4 v15, 0x0

    .line 512
    invoke-static {v15}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 513
    .line 514
    .line 515
    move-result-object v15

    .line 516
    invoke-virtual {v13, v15}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setDownloadProgress(Ljava/lang/Float;)V

    .line 517
    .line 518
    .line 519
    goto :goto_6

    .line 520
    :cond_b
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 521
    .line 522
    .line 523
    move-result-object v13

    .line 524
    if-eqz v13, :cond_c

    .line 525
    .line 526
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getDownloadProgress()Ljava/lang/Float;

    .line 527
    .line 528
    .line 529
    move-result-object v13

    .line 530
    if-eqz v13, :cond_c

    .line 531
    .line 532
    invoke-virtual {v13}, Ljava/lang/Number;->floatValue()F

    .line 533
    .line 534
    .line 535
    move-result v13

    .line 536
    invoke-virtual {v14}, Lcom/airbnb/epoxy/w;->t()V

    .line 537
    .line 538
    .line 539
    iput v13, v14, Lq7/d;->c0:F

    .line 540
    .line 541
    :cond_c
    :goto_6
    iget-object v13, v0, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;->mViewModel:Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 542
    .line 543
    invoke-virtual {v13}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getSuggestedSongsImpressionData()Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;

    .line 544
    .line 545
    .line 546
    move-result-object v13

    .line 547
    if-eqz v13, :cond_d

    .line 548
    .line 549
    invoke-virtual/range {p3 .. p3}, Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$SuggestedSongsSourceName;->getTitle()Ljava/lang/String;

    .line 550
    .line 551
    .line 552
    move-result-object v15

    .line 553
    invoke-virtual {v13, v11, v4, v5, v15}, Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;->addOfferedSuggestion(Lcom/apple/android/music/mediaapi/models/MediaEntity;ZZLjava/lang/String;)V

    .line 554
    .line 555
    .line 556
    :cond_d
    new-instance v13, Lo7/e;

    .line 557
    .line 558
    move-object/from16 v15, p3

    .line 559
    .line 560
    invoke-direct {v13, v0, v11, v15, v2}, Lo7/e;-><init>(Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$SuggestedSongsSourceName;Ljava/lang/String;)V

    .line 561
    .line 562
    .line 563
    invoke-virtual {v14}, Lcom/airbnb/epoxy/w;->t()V

    .line 564
    .line 565
    .line 566
    iput-object v13, v14, Lq7/e;->m0:Lcom/airbnb/epoxy/b0;

    .line 567
    .line 568
    new-instance v11, LH4/a;

    .line 569
    .line 570
    invoke-direct {v11}, Ljava/lang/Object;-><init>()V

    .line 571
    .line 572
    .line 573
    invoke-virtual {v14}, Lcom/airbnb/epoxy/w;->t()V

    .line 574
    .line 575
    .line 576
    iput-object v11, v14, Lq7/e;->n0:LH4/a;

    .line 577
    .line 578
    invoke-virtual {v7, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 579
    .line 580
    .line 581
    add-int/2addr v9, v4

    .line 582
    move v10, v12

    .line 583
    goto/16 :goto_1

    .line 584
    .line 585
    :cond_e
    invoke-virtual {v3, v7}, Lc8/a;->F(Ljava/util/ArrayList;)Lc8/a;

    .line 586
    .line 587
    .line 588
    invoke-interface {v0, v3}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 589
    .line 590
    .line 591
    return-void
.end method

.method private static final buildTrackSwoosh$lambda$15$lambda$14$lambda$13$lambda$11(Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$SuggestedSongsSourceName;Ljava/lang/String;Lq7/e;Lq7/d$a;I)V
    .locals 6

    .line 1
    invoke-virtual {p5}, Lq7/d$a;->k()Landroid/view/View;

    .line 2
    .line 3
    .line 4
    move-result-object p4

    .line 5
    invoke-virtual {p4}, Landroid/view/View;->getPaddingTop()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    invoke-virtual {p4}, Landroid/view/View;->getPaddingEnd()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    invoke-virtual {p4}, Landroid/view/View;->getPaddingBottom()I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    const/4 v3, 0x0

    .line 18
    invoke-virtual {p4, v3, v0, v1, v2}, Landroid/view/View;->setPaddingRelative(IIII)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p5}, Lq7/d$a;->i()Landroid/widget/ImageView;

    .line 22
    .line 23
    .line 24
    move-result-object p4

    .line 25
    new-instance v0, Lo7/a;

    .line 26
    .line 27
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p4, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p5}, Lq7/d$a;->d()Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 34
    .line 35
    .line 36
    move-result-object p4

    .line 37
    new-instance v0, Lo7/b;

    .line 38
    .line 39
    move-object v1, p0

    .line 40
    move-object v2, p1

    .line 41
    move-object v3, p2

    .line 42
    move-object v5, p3

    .line 43
    move v4, p6

    .line 44
    invoke-direct/range {v0 .. v5}, Lo7/b;-><init>(Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$SuggestedSongsSourceName;ILjava/lang/String;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p4, v0}, Lcom/apple/android/music/common/views/CustomCheckBox;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p5}, Lq7/d$a;->k()Landroid/view/View;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    new-instance p1, Lo7/c;

    .line 55
    .line 56
    invoke-direct {p1, v1, v2, v3, v5}, Lo7/c;-><init>(Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$SuggestedSongsSourceName;Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0, p1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 60
    .line 61
    .line 62
    return-void
.end method

.method private static final buildTrackSwoosh$lambda$15$lambda$14$lambda$13$lambda$11$lambda$10(Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$SuggestedSongsSourceName;Ljava/lang/String;Landroid/view/View;)V
    .locals 3

    .line 1
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 2
    .line 3
    .line 4
    move-result-object p4

    .line 5
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;->mCtx:Landroid/content/Context;

    .line 6
    .line 7
    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    invoke-static {v0}, Lgc/d;->f(Landroid/content/Context;)Z

    .line 11
    .line 12
    .line 13
    move-result p4

    .line 14
    const/4 v0, 0x0

    .line 15
    if-nez p4, :cond_3

    .line 16
    .line 17
    iget-object p3, p0, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;->viewCallback:Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController$a;

    .line 18
    .line 19
    invoke-interface {p3, p1, p2}, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController$a;->playPausePreview(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$SuggestedSongsSourceName;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    if-eqz p2, :cond_0

    .line 27
    .line 28
    sget-object p3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 29
    .line 30
    invoke-virtual {p2, p3}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setPreviewPlaying(Ljava/lang/Boolean;)V

    .line 31
    .line 32
    .line 33
    :cond_0
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;->currentlyPreviewingSuggestedItem:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 34
    .line 35
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    if-nez p1, :cond_2

    .line 40
    .line 41
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;->currentlyPreviewingSuggestedItem:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 42
    .line 43
    if-eqz p1, :cond_1

    .line 44
    .line 45
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    if-eqz p1, :cond_1

    .line 50
    .line 51
    sget-object p2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 52
    .line 53
    invoke-virtual {p1, p2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setPreviewPlaying(Ljava/lang/Boolean;)V

    .line 54
    .line 55
    .line 56
    :cond_1
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;->mCtx:Landroid/content/Context;

    .line 61
    .line 62
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 63
    .line 64
    .line 65
    invoke-static {p2}, Lgc/d;->i(Landroid/content/Context;)V

    .line 66
    .line 67
    .line 68
    :cond_2
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;->currentlyPreviewingSuggestedItem:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 69
    .line 70
    return-void

    .line 71
    :cond_3
    iget-object p4, p0, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;->currentlyPreviewingSuggestedItem:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 72
    .line 73
    invoke-static {p4, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result p4

    .line 77
    const/4 v1, 0x0

    .line 78
    if-nez p4, :cond_5

    .line 79
    .line 80
    iget-object p4, p0, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;->currentlyPreviewingSuggestedItem:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 81
    .line 82
    if-eqz p4, :cond_4

    .line 83
    .line 84
    invoke-virtual {p4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 85
    .line 86
    .line 87
    move-result-object p4

    .line 88
    if-eqz p4, :cond_4

    .line 89
    .line 90
    invoke-virtual {p4}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->isPreviewPlaying()Ljava/lang/Boolean;

    .line 91
    .line 92
    .line 93
    move-result-object p4

    .line 94
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 95
    .line 96
    invoke-static {p4, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    move-result p4

    .line 100
    goto :goto_0

    .line 101
    :cond_4
    move p4, v1

    .line 102
    :goto_0
    if-eqz p4, :cond_5

    .line 103
    .line 104
    iget-object p4, p0, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;->currentlyPreviewingSuggestedItem:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 105
    .line 106
    if-eqz p4, :cond_5

    .line 107
    .line 108
    invoke-virtual {p4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 109
    .line 110
    .line 111
    move-result-object p4

    .line 112
    if-eqz p4, :cond_5

    .line 113
    .line 114
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 115
    .line 116
    invoke-virtual {p4, v2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setPreviewPlaying(Ljava/lang/Boolean;)V

    .line 117
    .line 118
    .line 119
    :cond_5
    iget-object p4, p0, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;->viewCallback:Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController$a;

    .line 120
    .line 121
    invoke-interface {p4, p1, p2}, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController$a;->playPausePreview(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$SuggestedSongsSourceName;)V

    .line 122
    .line 123
    .line 124
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;->mCtx:Landroid/content/Context;

    .line 125
    .line 126
    const/4 p4, 0x1

    .line 127
    invoke-static {p1, v0, p4, v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView$default(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/os/Bundle;ILjava/lang/Object;)Lcom/apple/android/music/model/CollectionItemView;

    .line 128
    .line 129
    .line 130
    move-result-object p4

    .line 131
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 132
    .line 133
    .line 134
    move-result-object v2

    .line 135
    if-eqz v2, :cond_6

    .line 136
    .line 137
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->isPreviewPlaying()Ljava/lang/Boolean;

    .line 138
    .line 139
    .line 140
    move-result-object v1

    .line 141
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 142
    .line 143
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 144
    .line 145
    .line 146
    move-result v1

    .line 147
    :cond_6
    if-eqz v1, :cond_7

    .line 148
    .line 149
    sget-object v1, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->PREVIEW:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 150
    .line 151
    goto :goto_1

    .line 152
    :cond_7
    sget-object v1, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->PAUSE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 153
    .line 154
    :goto_1
    invoke-static {p2, p4, p3, v1, v0}, Lcom/apple/android/music/metrics/b;->R(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;)V

    .line 155
    .line 156
    .line 157
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;->currentlyPreviewingSuggestedItem:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 158
    .line 159
    return-void
.end method

.method private static final buildTrackSwoosh$lambda$15$lambda$14$lambda$13$lambda$11$lambda$8(Landroid/view/View;)V
    .locals 0

    .line 1
    return-void
.end method

.method private static final buildTrackSwoosh$lambda$15$lambda$14$lambda$13$lambda$11$lambda$9(Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$SuggestedSongsSourceName;ILjava/lang/String;Landroid/widget/CompoundButton;Z)V
    .locals 1

    .line 1
    const-string v0, "<unused var>"

    .line 2
    .line 3
    invoke-static {p5, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 p5, 0x1

    .line 7
    const/4 v0, 0x0

    .line 8
    if-eqz p6, :cond_0

    .line 9
    .line 10
    iget-object p6, p0, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;->viewCallback:Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController$a;

    .line 11
    .line 12
    invoke-interface {p6, p1, p2, p3}, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController$a;->addTrackToEditSession(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$SuggestedSongsSourceName;I)V

    .line 13
    .line 14
    .line 15
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;->mCtx:Landroid/content/Context;

    .line 16
    .line 17
    invoke-static {p1, v0, p5, v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView$default(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/os/Bundle;ILjava/lang/Object;)Lcom/apple/android/music/model/CollectionItemView;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    sget-object p3, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->ADD:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 22
    .line 23
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;->mViewModel:Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getPlaylistItemId()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    invoke-static {p2, p1, p4, p3, p0}, Lcom/apple/android/music/metrics/b;->R(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :cond_0
    iget-object p6, p0, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;->viewCallback:Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController$a;

    .line 34
    .line 35
    invoke-interface {p6, p1, p2, p3}, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController$a;->removeTrackFromEditSession(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$SuggestedSongsSourceName;I)V

    .line 36
    .line 37
    .line 38
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;->mCtx:Landroid/content/Context;

    .line 39
    .line 40
    invoke-static {p1, v0, p5, v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView$default(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/os/Bundle;ILjava/lang/Object;)Lcom/apple/android/music/model/CollectionItemView;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    sget-object p2, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->DELETE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 45
    .line 46
    invoke-static {p0, p1, p4, p2, v0}, Lcom/apple/android/music/metrics/b;->R(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    return-void
.end method

.method private static final buildTrackSwoosh$lambda$15$lambda$14$lambda$13$lambda$12(Lq7/e;Lq7/d$a;)V
    .locals 3

    .line 1
    invoke-virtual {p1}, Lq7/d$a;->k()Landroid/view/View;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    iget p1, p1, Lq7/d$a;->b:I

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    invoke-virtual {p0}, Landroid/view/View;->getPaddingEnd()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    invoke-virtual {p0, p1, v0, v1, v2}, Landroid/view/View;->setPaddingRelative(IIII)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public static synthetic c(Lq7/e;Lq7/d$a;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;->buildTrackSwoosh$lambda$15$lambda$14$lambda$13$lambda$12(Lq7/e;Lq7/d$a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic d(Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;Lcom/apple/android/music/library/model/LibrarySections;Ljava/lang/String;Lcom/apple/android/music/k0;Lcom/airbnb/epoxy/l$a;Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p6}, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;->addLibrarySectionsLinks$lambda$20$lambda$19(Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;Lcom/apple/android/music/library/model/LibrarySections;Ljava/lang/String;Lcom/apple/android/music/k0;Lcom/airbnb/epoxy/l$a;Landroid/view/View;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic e(Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$SuggestedSongsSourceName;Ljava/lang/String;Lq7/e;Lq7/d$a;I)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p6}, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;->buildTrackSwoosh$lambda$15$lambda$14$lambda$13$lambda$11(Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$SuggestedSongsSourceName;Ljava/lang/String;Lq7/e;Lq7/d$a;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic f(Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$SuggestedSongsSourceName;Ljava/lang/String;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;->buildTrackSwoosh$lambda$15$lambda$14$lambda$13$lambda$11$lambda$10(Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$SuggestedSongsSourceName;Ljava/lang/String;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final isItemAvailable(Lcom/apple/android/music/mediaapi/models/MediaEntity;LJ9/a;)Z
    .locals 2

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    instance-of v0, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move-object p0, v1

    .line 14
    :goto_0
    if-eqz p0, :cond_1

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->getEndPointType()Ljava/lang/Integer;

    .line 17
    .line 18
    .line 19
    :cond_1
    if-eqz p2, :cond_6

    .line 20
    .line 21
    invoke-interface {p2}, LJ9/a;->C()Z

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    const/4 p2, 0x1

    .line 26
    if-ne p0, p2, :cond_6

    .line 27
    .line 28
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isAvailable()Z

    .line 29
    .line 30
    .line 31
    move-result p0

    .line 32
    if-eqz p0, :cond_5

    .line 33
    .line 34
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    instance-of p1, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 39
    .line 40
    if-eqz p1, :cond_2

    .line 41
    .line 42
    move-object v1, p0

    .line 43
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 44
    .line 45
    :cond_2
    if-eqz v1, :cond_4

    .line 46
    .line 47
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->getEndPointType()Ljava/lang/Integer;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    if-nez p0, :cond_3

    .line 52
    .line 53
    goto :goto_1

    .line 54
    :cond_3
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 55
    .line 56
    .line 57
    move-result p0

    .line 58
    const/4 p1, 0x2

    .line 59
    if-ne p0, p1, :cond_4

    .line 60
    .line 61
    goto :goto_2

    .line 62
    :cond_4
    :goto_1
    return p2

    .line 63
    :cond_5
    :goto_2
    const/4 p0, 0x0

    .line 64
    return p0

    .line 65
    :cond_6
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isAvailable()Z

    .line 66
    .line 67
    .line 68
    move-result p0

    .line 69
    return p0
.end method


# virtual methods
.method public bridge synthetic buildModels(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/util/List;

    check-cast p2, Ljava/util/List;

    check-cast p3, Ljava/util/List;

    check-cast p4, Ljava/util/List;

    check-cast p5, LJ9/a;

    invoke-virtual/range {p0 .. p5}, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;->buildModels(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;LJ9/a;)V

    return-void
.end method

.method public buildModels(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;LJ9/a;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;",
            "LJ9/a;",
            ")V"
        }
    .end annotation

    .line 2
    invoke-direct {p0}, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;->addLibraryLinkItemView()V

    .line 3
    move-object v0, p1

    check-cast v0, Ljava/util/Collection;

    const-string v1, "getString(...)"

    if-eqz v0, :cond_1

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    .line 4
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;->mCtx:Landroid/content/Context;

    const v2, 0x7f140b11

    invoke-virtual {v0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v2, Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$SuggestedSongsSourceName;->SUGGESTED:Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$SuggestedSongsSourceName;

    invoke-direct {p0, p1, v0, v2, p5}, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;->buildTrackSwoosh(Ljava/util/List;Ljava/lang/String;Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$SuggestedSongsSourceName;LJ9/a;)V

    .line 5
    :cond_1
    :goto_0
    move-object p1, p2

    check-cast p1, Ljava/util/Collection;

    if-eqz p1, :cond_3

    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_2

    goto :goto_1

    .line 6
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;->mCtx:Landroid/content/Context;

    const v2, 0x7f140864

    invoke-virtual {v0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v2, Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$SuggestedSongsSourceName;->FAVORITED:Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$SuggestedSongsSourceName;

    invoke-direct {p0, p2, v0, v2, p5}, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;->buildTrackSwoosh(Ljava/util/List;Ljava/lang/String;Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$SuggestedSongsSourceName;LJ9/a;)V

    .line 7
    :cond_3
    :goto_1
    move-object p2, p4

    check-cast p2, Ljava/util/Collection;

    if-eqz p2, :cond_5

    invoke-interface {p2}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_4

    goto :goto_2

    .line 8
    :cond_4
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;->mCtx:Landroid/content/Context;

    const v2, 0x7f1408a8

    invoke-virtual {v0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v2, Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$SuggestedSongsSourceName;->REPLAY:Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$SuggestedSongsSourceName;

    invoke-direct {p0, p4, v0, v2, p5}, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;->buildTrackSwoosh(Ljava/util/List;Ljava/lang/String;Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$SuggestedSongsSourceName;LJ9/a;)V

    .line 9
    :cond_5
    :goto_2
    move-object p4, p3

    check-cast p4, Ljava/util/Collection;

    if-eqz p4, :cond_a

    invoke-interface {p4}, Ljava/util/Collection;->isEmpty()Z

    move-result p4

    if-eqz p4, :cond_6

    goto :goto_4

    :cond_6
    if-eqz p1, :cond_9

    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    move-result p1

    if-eqz p1, :cond_7

    goto :goto_3

    :cond_7
    if-eqz p2, :cond_9

    invoke-interface {p2}, Ljava/util/Collection;->isEmpty()Z

    move-result p1

    if-eqz p1, :cond_8

    goto :goto_3

    :cond_8
    return-void

    .line 10
    :cond_9
    :goto_3
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;->mCtx:Landroid/content/Context;

    const p2, 0x7f140865

    invoke-virtual {p1, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object p2, Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$SuggestedSongsSourceName;->RECENTLY_PLAYED:Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$SuggestedSongsSourceName;

    invoke-direct {p0, p3, p1, p2, p5}, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;->buildTrackSwoosh(Ljava/util/List;Ljava/lang/String;Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$SuggestedSongsSourceName;LJ9/a;)V

    :cond_a
    :goto_4
    return-void
.end method
